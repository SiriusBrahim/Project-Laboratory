package com.iz.labirent;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class IzGameView extends View {
    private enum Screen { MENU, LEVELS, PLAYING, COMPLETE, ARCHIVE, SETTINGS }

    private static final int TOTAL_LEVELS = 48;
    private static final float FOV = (float) Math.toRadians(62);
    private static final float MOVE_SPEED = 2.45f;
    private static final float BACK_SPEED = 1.55f;
    private static final float TURN_SPEED = 2.55f;
    private static final float COLLISION_RADIUS = 0.18f;

    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final SharedPreferences prefs;
    private final Vibrator vibrator;
    private final ToneGenerator tones;
    private final Random random = new Random(313);
    private final List<TracePoint> trace = new ArrayList<>();
    private final List<FloatingText> floaters = new ArrayList<>();
    private final RectF tmp = new RectF();

    private Screen screen = Screen.MENU;
    private Level level;
    private int levelIndex;
    private float px, py, angle;
    private float forwardAxis, turnAxis;
    private float lastW, lastH;
    private float joystickStartY;
    private boolean movingTouch;
    private boolean turningTouch;
    private int turnPointer = -1;
    private float lastTurnX;
    private long lastTapMs;
    private long lastFrameNs;
    private long levelStartMs;
    private long scanUntilMs;
    private long mapFreezeUntilMs;
    private long finalRevealUntilMs;
    private int scansUsed, wrongTurns, bumps, anchorsUsed;
    private boolean completedMain;
    private float fadePulse;
    private float cameraKick;
    private float scanCooldown;
    private boolean lowMotion;
    private boolean haptic = true;
    private boolean sound = true;

    public IzGameView(Context context) {
        super(context);
        setFocusable(true);
        prefs = context.getSharedPreferences("iz_progress", Context.MODE_PRIVATE);
        vibrator = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
        tones = new ToneGenerator(AudioManager.STREAM_MUSIC, 42);
        levelIndex = prefs.getInt("last_level", 0);
        completedMain = prefs.getBoolean("completed_main", false);
        lowMotion = prefs.getBoolean("low_motion", false);
        haptic = prefs.getBoolean("haptic", true);
        sound = prefs.getBoolean("sound", true);
    }

    public void resume() {
        lastFrameNs = System.nanoTime();
        invalidate();
    }

    public void pause() {
        prefs.edit().putInt("last_level", levelIndex).putBoolean("completed_main", completedMain)
                .putBoolean("low_motion", lowMotion).putBoolean("haptic", haptic).putBoolean("sound", sound).apply();
    }

    @Override
    protected void onDraw(Canvas c) {
        long nowNs = System.nanoTime();
        float dt = Math.min(0.05f, (nowNs - lastFrameNs) / 1_000_000_000f);
        lastFrameNs = nowNs;
        update(dt);

        lastW = getWidth();
        lastH = getHeight();
        if (screen == Screen.PLAYING || screen == Screen.COMPLETE) drawGame(c);
        if (screen == Screen.MENU) drawMenu(c);
        if (screen == Screen.LEVELS) drawLevels(c);
        if (screen == Screen.ARCHIVE) drawArchive(c);
        if (screen == Screen.SETTINGS) drawSettings(c);
        if (screen == Screen.COMPLETE) drawComplete(c);

        invalidate();
    }

    private void update(float dt) {
        long now = System.currentTimeMillis();
        fadePulse += dt;
        scanCooldown = Math.max(0, scanCooldown - dt);
        cameraKick *= 0.88f;
        for (int i = floaters.size() - 1; i >= 0; i--) {
            FloatingText f = floaters.get(i);
            f.life -= dt;
            if (f.life <= 0) floaters.remove(i);
        }
        if (screen != Screen.PLAYING) return;

        float speed = forwardAxis > 0 ? MOVE_SPEED : BACK_SPEED;
        float nx = px + (float) Math.cos(angle) * forwardAxis * speed * dt;
        float ny = py + (float) Math.sin(angle) * forwardAxis * speed * dt;
        if (forwardAxis != 0) {
            if (!blocked(nx, py)) px = nx; else bump();
            if (!blocked(px, ny)) py = ny; else bump();
        }
        if (Math.abs(turnAxis) > 0.01f) {
            angle += turnAxis * TURN_SPEED * dt;
        }
        normalizeAngle();
        if (forwardAxis != 0 && now > mapFreezeUntilMs) addTrace(now);
        checkTriggers(now);
        if (level != null && (int) px == level.exitX && (int) py == level.exitY) completeLevel();
    }

    private void startLevel(int idx) {
        levelIndex = Math.max(0, Math.min(TOTAL_LEVELS - 1, idx));
        level = LevelFactory.create(levelIndex);
        px = level.startX + 0.5f;
        py = level.startY + 0.5f;
        angle = level.startAngle;
        trace.clear();
        floaters.clear();
        scansUsed = wrongTurns = bumps = anchorsUsed = 0;
        forwardAxis = turnAxis = 0;
        scanUntilMs = mapFreezeUntilMs = finalRevealUntilMs = 0;
        scanCooldown = 0;
        levelStartMs = System.currentTimeMillis();
        screen = Screen.PLAYING;
        addTrace(levelStartMs);
        ping(ToneGenerator.TONE_PROP_ACK, 55);
    }

    private void completeLevel() {
        if (screen == Screen.COMPLETE) return;
        screen = Screen.COMPLETE;
        forwardAxis = turnAxis = 0;
        int unlocked = Math.max(prefs.getInt("unlocked", 1), levelIndex + 2);
        SharedPreferences.Editor e = prefs.edit();
        e.putInt("unlocked", Math.min(TOTAL_LEVELS, unlocked));
        e.putInt("last_level", Math.min(TOTAL_LEVELS - 1, levelIndex + 1));
        e.putLong("best_" + levelIndex, bestScore());
        if (levelIndex == TOTAL_LEVELS - 1) {
            completedMain = true;
            e.putBoolean("completed_main", true);
            finalRevealUntilMs = System.currentTimeMillis() + 3600;
        }
        e.apply();
        pulse(80);
        ping(ToneGenerator.TONE_PROP_PROMPT, 110);
    }

    private long bestScore() {
        long time = (System.currentTimeMillis() - levelStartMs) / 1000;
        return time + bumps * 4L + wrongTurns * 5L + scansUsed * 3L;
    }

    private void checkTriggers(long now) {
        char cell = level.at((int) px, (int) py);
        if (cell == 'f') mapFreezeUntilMs = Math.max(mapFreezeUntilMs, now + 850);
        if (cell == 'x' && now % 700 < 32) pulse(12);
        if (cell == 'g' && random.nextFloat() < 0.015f) floaters.add(new FloatingText("ghost trace", 1.2f));
    }

    private boolean blocked(float x, float y) {
        return solidAt(x - COLLISION_RADIUS, y - COLLISION_RADIUS)
                || solidAt(x + COLLISION_RADIUS, y - COLLISION_RADIUS)
                || solidAt(x - COLLISION_RADIUS, y + COLLISION_RADIUS)
                || solidAt(x + COLLISION_RADIUS, y + COLLISION_RADIUS);
    }

    private boolean solidAt(float x, float y) {
        char ch = level.at((int) x, (int) y);
        return ch == '#' || ch == 'A' || ch == 'B' || ch == 'C' || ch == 'm';
    }

    private void bump() {
        bumps++;
        cameraKick = Math.min(1f, cameraKick + 0.25f);
        pulse(18);
    }

    private void addTrace(long now) {
        if (!trace.isEmpty()) {
            TracePoint last = trace.get(trace.size() - 1);
            if (Math.hypot(last.x - px, last.y - py) < 0.12f) return;
        }
        trace.add(new TracePoint(px, py, now));
        int max = Math.max(18, 74 - level.zone * 8);
        while (trace.size() > max) trace.remove(0);
    }

    private void scan() {
        if (screen != Screen.PLAYING || scanCooldown > 0) return;
        scansUsed++;
        scanCooldown = Math.max(2.0f, 5.0f - level.zone * 0.22f);
        scanUntilMs = System.currentTimeMillis() + 1400;
        cameraKick += lowMotion ? 0.05f : 0.18f;
        floaters.add(new FloatingText("tarama darbesi", 1.1f));
        ping(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 90);
        pulse(45);
    }

    private void anchor() {
        if (screen != Screen.PLAYING || level.zone < 5 || anchorsUsed >= 2) return;
        anchorsUsed++;
        trace.add(new TracePoint(px, py, System.currentTimeMillis(), true));
        floaters.add(new FloatingText("capa izi", 1.1f));
        pulse(28);
    }

    private void turnAround() {
        if (screen != Screen.PLAYING) return;
        angle += Math.PI;
        wrongTurns++;
        cameraKick += lowMotion ? 0.08f : 0.35f;
        ping(ToneGenerator.TONE_PROP_BEEP2, 70);
        pulse(16);
        normalizeAngle();
    }

    private void normalizeAngle() {
        while (angle < 0) angle += Math.PI * 2;
        while (angle >= Math.PI * 2) angle -= Math.PI * 2;
    }

    private void drawGame(Canvas c) {
        int w = getWidth(), h = getHeight();
        p.setShader(new LinearGradient(0, 0, 0, h, Color.rgb(5, 7, 10), level.floorColor, Shader.TileMode.CLAMP));
        c.drawRect(0, 0, w, h, p);
        p.setShader(null);
        p.setColor(level.ceilingColor);
        c.drawRect(0, 0, w, h * 0.48f, p);
        drawRaycast(c, w, h);
        drawGhostAndMessages(c, w, h);
        if (System.currentTimeMillis() < finalRevealUntilMs) drawFinalReveal(c, w, h);
        drawHud(c, w, h);
    }

    private void drawRaycast(Canvas c, int w, int h) {
        int rays = Math.max(120, w / 5);
        float colW = w / (float) rays + 1f;
        long now = System.currentTimeMillis();
        boolean scan = now < scanUntilMs;
        for (int i = 0; i < rays; i++) {
            float rayA = angle - FOV / 2f + FOV * i / (float) (rays - 1);
            Hit hit = cast(rayA);
            float corrected = hit.dist * (float) Math.cos(rayA - angle);
            float wallH = Math.min(h * 1.55f, h / Math.max(0.14f, corrected));
            float y1 = h * 0.52f - wallH * 0.5f + (float) Math.sin(fadePulse * 5f) * cameraKick * 8f;
            float y2 = y1 + wallH;
            int base = hit.side ? level.wallDark : level.wallLight;
            float visibility = visibilityFor(hit, corrected, scan);
            int color = mix(Color.rgb(2, 4, 7), base, visibility);
            if (hit.ch == 'E') color = mix(color, Color.rgb(210, 245, 255), 0.45f);
            if (hit.ch == 't') color = mix(color, Color.rgb(255, 201, 102), 0.55f);
            p.setColor(color);
            c.drawRect(i * colW, y1, i * colW + colW, y2, p);
            if (scan && (level.zone >= 4 || hit.ch == 'h' || hit.ch == 'i')) {
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth(1.2f);
                p.setColor(Color.argb(165, 142, 219, 255));
                c.drawRect(i * colW, y1, i * colW + colW, y2, p);
                p.setStyle(Paint.Style.FILL);
            }
        }
    }

    private float visibilityFor(Hit hit, float dist, boolean scan) {
        float v = Math.max(0.18f, 1f - dist / (7.5f - level.zone * 0.4f));
        if (level.zone >= 3) v *= Math.max(0.35f, 1f - dist * 0.08f);
        if (level.zone >= 5 && (hit.ch == 'h' || hit.ch == 'i')) v = scan ? 0.88f : 0.04f;
        if (level.zone >= 6 && !scan) v *= 0.72f;
        return Math.max(0.02f, Math.min(1f, v));
    }

    private Hit cast(float a) {
        float dx = (float) Math.cos(a), dy = (float) Math.sin(a);
        float dist = 0.02f;
        char ch = ' ';
        boolean side = false;
        while (dist < 15f) {
            float x = px + dx * dist;
            float y = py + dy * dist;
            ch = level.at((int) x, (int) y);
            if (ch == '#' || ch == 'A' || ch == 'B' || ch == 'C' || ch == 'm' || ch == 'h' || ch == 'i' || ch == 't') {
                float fx = x - (float) Math.floor(x);
                float fy = y - (float) Math.floor(y);
                side = Math.min(fx, 1 - fx) < Math.min(fy, 1 - fy);
                break;
            }
            dist += 0.035f;
        }
        return new Hit(dist, ch, side);
    }

    private void drawHud(Canvas c, int w, int h) {
        drawMiniMap(c, w, h);
        drawControls(c, w, h);
        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(sp(15));
        p.setColor(Color.argb(210, 230, 245, 255));
        c.drawText(level.code + "  " + level.name, 26, 36, p);
        p.setTextSize(sp(12));
        c.drawText("Tarama: " + (scanCooldown <= 0 ? "hazir" : String.format(Locale.US, "%.1f", scanCooldown)), 26, 58, p);
    }

    private void drawMiniMap(Canvas c, int w, int h) {
        float size = Math.min(w, h) * 0.24f;
        float x = w - size - 26, y = 24;
        tmp.set(x, y, x + size, y + size);
        p.setColor(Color.argb(128, 8, 13, 18));
        c.drawRoundRect(tmp, 8, 8, p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(2);
        p.setColor(Color.argb(180, 142, 219, 255));
        c.drawRoundRect(tmp, 8, 8, p);
        p.setStyle(Paint.Style.FILL);
        long now = System.currentTimeMillis();
        float scale = size / 9f;
        for (int i = 0; i < trace.size(); i++) {
            TracePoint t = trace.get(i);
            float age = Math.min(1f, (now - t.time) / (level.traceLifeMs));
            if (age >= 1f && !t.anchor) continue;
            float mx = x + size / 2f + (t.x - px) * scale;
            float my = y + size / 2f + (t.y - py) * scale;
            if (mx < x + 5 || mx > x + size - 5 || my < y + 5 || my > y + size - 5) continue;
            int alpha = t.anchor ? 220 : (int) (210 * (1f - age));
            if (now < mapFreezeUntilMs && !t.anchor) alpha *= 0.55f;
            if (level.zone >= 4 && i % 7 == 0 && !t.anchor) continue;
            p.setColor(t.anchor ? Color.argb(alpha, 255, 210, 110) : Color.argb(alpha, 230, 245, 255));
            c.drawCircle(mx, my, t.anchor ? 4.5f : 2.5f, p);
        }
        Path arrow = new Path();
        float cx = x + size / 2f, cy = y + size / 2f;
        arrow.moveTo(cx + (float) Math.cos(angle) * 13f, cy + (float) Math.sin(angle) * 13f);
        arrow.lineTo(cx + (float) Math.cos(angle + 2.4f) * 10f, cy + (float) Math.sin(angle + 2.4f) * 10f);
        arrow.lineTo(cx + (float) Math.cos(angle - 2.4f) * 10f, cy + (float) Math.sin(angle - 2.4f) * 10f);
        arrow.close();
        p.setColor(Color.rgb(142, 219, 255));
        c.drawPath(arrow, p);
    }

    private void drawControls(Canvas c, int w, int h) {
        float r = Math.min(w, h) * 0.095f;
        p.setColor(Color.argb(80, 230, 245, 255));
        c.drawCircle(88, h - 92, r, p);
        p.setColor(Color.argb(160, 230, 245, 255));
        c.drawText("Ileri", 56, h - 112, labelPaint());
        c.drawText("Geri", 58, h - 65, labelPaint());
        button(c, w - 112, h - 88, 62, "Etkile");
        button(c, w - 218, h - 88, 62, "Tara");
        if (level != null && level.zone >= 5) button(c, w - 324, h - 88, 62, "Capa");
    }

    private Paint labelPaint() {
        p.setTextSize(sp(12));
        p.setTextAlign(Paint.Align.LEFT);
        p.setColor(Color.argb(200, 230, 245, 255));
        return p;
    }

    private void button(Canvas c, float x, float y, float r, String text) {
        p.setColor(Color.argb(96, 8, 13, 18));
        c.drawCircle(x, y, r, p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(2);
        p.setColor(Color.argb(170, 142, 219, 255));
        c.drawCircle(x, y, r, p);
        p.setStyle(Paint.Style.FILL);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(12));
        p.setColor(Color.rgb(230, 245, 255));
        c.drawText(text, x, y + 4, p);
    }

    private void drawGhostAndMessages(Canvas c, int w, int h) {
        if (level.zone >= 4) {
            p.setColor(Color.argb(50, 178, 118, 255));
            p.setStrokeWidth(3);
            for (int i = 0; i < 5; i++) {
                float yy = h * 0.62f + i * 18f + (float) Math.sin(fadePulse * 2 + i) * 5f;
                c.drawLine(w * 0.28f + i * 18f, yy, w * 0.44f + i * 24f, yy + 22, p);
            }
        }
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(14));
        for (int i = 0; i < floaters.size(); i++) {
            FloatingText f = floaters.get(i);
            p.setColor(Color.argb((int) (220 * f.life), 230, 245, 255));
            c.drawText(f.text, w / 2f, h * 0.28f - i * 24, p);
        }
    }

    private void drawMenu(Canvas c) {
        background(c);
        title(c, "IZ", "Labirentin Icinde");
        menuButton(c, "Devam Et", 0, true);
        menuButton(c, "Bolum Secimi", 1, true);
        menuButton(c, completedMain ? "Arsiv" : "Arsiv (final sonrasi)", 2, completedMain);
        menuButton(c, "Ayarlar", 3, true);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(13));
        p.setColor(Color.argb(190, 230, 245, 255));
        c.drawText("Mini map harita degildir; yalnizca izin kalir.", getWidth() / 2f, getHeight() - 38, p);
    }

    private void drawLevels(Canvas c) {
        background(c);
        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(sp(24));
        p.setColor(Color.WHITE);
        c.drawText("Ana Kayit: 48 Bolum", 32, 48, p);
        int unlocked = Math.max(1, prefs.getInt("unlocked", 1));
        float bw = (getWidth() - 88) / 8f;
        float bh = (getHeight() - 126) / 6f;
        for (int i = 0; i < TOTAL_LEVELS; i++) {
            int row = i / 8, col = i % 8;
            float x = 32 + col * bw, y = 76 + row * bh;
            tmp.set(x, y, x + bw - 8, y + bh - 8);
            boolean open = i < unlocked;
            p.setColor(open ? Color.argb(135, 25, 45, 58) : Color.argb(75, 12, 16, 20));
            c.drawRoundRect(tmp, 7, 7, p);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(2);
            p.setColor(open ? LevelFactory.zoneColor(i / 8 + 1) : Color.argb(90, 150, 160, 170));
            c.drawRoundRect(tmp, 7, 7, p);
            p.setStyle(Paint.Style.FILL);
            p.setTextAlign(Paint.Align.CENTER);
            p.setTextSize(sp(15));
            p.setColor(open ? Color.WHITE : Color.rgb(100, 110, 118));
            c.drawText((i / 8 + 1) + "-" + (i % 8 + 1), tmp.centerX(), tmp.centerY() - 4, p);
            p.setTextSize(sp(9));
            c.drawText(LevelFactory.shortName(i), tmp.centerX(), tmp.centerY() + 17, p);
        }
        footer(c, "Geri");
    }

    private void drawComplete(Canvas c) {
        float w = getWidth(), h = getHeight();
        p.setColor(Color.argb(210, 5, 7, 10));
        tmp.set(w * 0.27f, h * 0.18f, w * 0.73f, h * 0.82f);
        c.drawRoundRect(tmp, 8, 8, p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(2);
        p.setColor(Color.rgb(142, 219, 255));
        c.drawRoundRect(tmp, 8, 8, p);
        p.setStyle(Paint.Style.FILL);
        p.setTextAlign(Paint.Align.CENTER);
        p.setColor(Color.WHITE);
        p.setTextSize(sp(24));
        c.drawText(level.code + " tamamlandi", w / 2f, h * 0.28f, p);
        p.setTextSize(sp(15));
        long sec = (System.currentTimeMillis() - levelStartMs) / 1000;
        c.drawText("Sure: " + sec + " sn", w / 2f, h * 0.39f, p);
        c.drawText("Iz: " + grade(), w / 2f, h * 0.46f, p);
        c.drawText("Yanlis Donus: " + wrongTurns + "   Tarama: " + scansUsed + "   Carpma: " + bumps, w / 2f, h * 0.53f, p);
        c.drawText(levelIndex == TOTAL_LEVELS - 1 ? "Rota dogrulandi." : "Sonraki koridor hazir.", w / 2f, h * 0.62f, p);
        c.drawText("[Devam]     [Tekrar Oyna]     [Bolumler]", w / 2f, h * 0.74f, p);
    }

    private String grade() {
        long score = bestScore();
        if (score < level.targetSeconds * 0.9f) return "Net Iz";
        if (bumps <= 2 && wrongTurns <= 2) return "Kararli Rota";
        if (bumps <= 7) return "Titrek Rota";
        return "Kopuk Rota";
    }

    private void drawArchive(Canvas c) {
        background(c);
        p.setTextAlign(Paint.Align.LEFT);
        p.setColor(Color.WHITE);
        p.setTextSize(sp(25));
        c.drawText("IZ Arsivi", 34, 54, p);
        p.setTextSize(sp(15));
        int unlocked = Math.max(1, prefs.getInt("unlocked", 1));
        c.drawText("Ana Kayit: " + Math.min(TOTAL_LEVELS, unlocked - 1) + "/48", 42, 104, p);
        c.drawText("Kirik Kayitlar: Negatif, Dar Iz, Sessiz Hat, Yanki, Kor Cekirdek, Sifir Kaydi", 42, 142, p);
        c.drawText("Gunün Izi: tarih tabanli yerel labirent sistemi hazir.", 42, 180, p);
        c.drawText("Sinyal Gunlugu: final sonrasi spektrum toplama.", 42, 218, p);
        c.drawText("Iz Atolyesi: seed/kod ile labirent paylasimi icin ayrildi.", 42, 256, p);
        c.drawText("Bilinc Arsivi: LOG-7, LOG-12, LOG-0 kilitleri Kirik Kayitlar'a baglanir.", 42, 294, p);
        footer(c, "Geri");
    }

    private void drawSettings(Canvas c) {
        background(c);
        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(sp(25));
        p.setColor(Color.WHITE);
        c.drawText("Ayarlar", 34, 54, p);
        p.setTextSize(sp(17));
        c.drawText("Hareket efekti: " + (lowMotion ? "dusuk" : "standart"), 42, 116, p);
        c.drawText("Haptic: " + (haptic ? "acik" : "kapali"), 42, 164, p);
        c.drawText("Ses: " + (sound ? "acik" : "kapali"), 42, 212, p);
        c.drawText("Renk korlugu: renk + sembol dili seviye tasarimina islenir.", 42, 260, p);
        footer(c, "Geri");
    }

    private void drawFinalReveal(Canvas c, int w, int h) {
        float s = Math.min(w, h) * 0.55f;
        float x = (w - s) / 2f, y = (h - s) / 2f;
        p.setColor(Color.argb(235, 235, 245, 255));
        c.drawRect(0, 0, w, h, p);
        float cell = s / level.map.length;
        for (int yy = 0; yy < level.map.length; yy++) {
            for (int xx = 0; xx < level.map[yy].length(); xx++) {
                char ch = level.at(xx, yy);
                if (ch != ' ') {
                    p.setColor(ch == '#' ? Color.rgb(20, 35, 45) : LevelFactory.zoneColor(level.zone));
                    c.drawRect(x + xx * cell, y + yy * cell, x + (xx + 1) * cell, y + (yy + 1) * cell, p);
                }
            }
        }
        p.setColor(Color.rgb(5, 7, 10));
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(22));
        c.drawText("Rota dogrulandi", w / 2f, y - 18, p);
    }

    private void background(Canvas c) {
        int w = getWidth(), h = getHeight();
        p.setShader(new LinearGradient(0, 0, w, h, Color.rgb(5, 7, 10), Color.rgb(17, 28, 36), Shader.TileMode.CLAMP));
        c.drawRect(0, 0, w, h, p);
        p.setShader(null);
        p.setColor(Color.argb(28, 142, 219, 255));
        for (int i = 0; i < 12; i++) c.drawLine(i * w / 11f, 0, w - i * w / 12f, h, p);
    }

    private void title(Canvas c, String a, String b) {
        p.setTextAlign(Paint.Align.CENTER);
        p.setColor(Color.WHITE);
        p.setTextSize(sp(72));
        c.drawText(a, getWidth() / 2f, getHeight() * 0.23f, p);
        p.setTextSize(sp(20));
        p.setColor(Color.rgb(142, 219, 255));
        c.drawText(b, getWidth() / 2f, getHeight() * 0.30f, p);
    }

    private void menuButton(Canvas c, String text, int row, boolean enabled) {
        float w = getWidth(), h = getHeight();
        tmp.set(w * 0.36f, h * 0.40f + row * 58, w * 0.64f, h * 0.40f + row * 58 + 42);
        p.setColor(enabled ? Color.argb(130, 18, 34, 44) : Color.argb(80, 12, 14, 18));
        c.drawRoundRect(tmp, 7, 7, p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(2);
        p.setColor(enabled ? Color.rgb(142, 219, 255) : Color.rgb(82, 88, 94));
        c.drawRoundRect(tmp, 7, 7, p);
        p.setStyle(Paint.Style.FILL);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(15));
        p.setColor(enabled ? Color.WHITE : Color.rgb(120, 126, 132));
        c.drawText(text, tmp.centerX(), tmp.centerY() + 5, p);
    }

    private void footer(Canvas c, String text) {
        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(sp(14));
        p.setColor(Color.rgb(142, 219, 255));
        c.drawText(text, 32, getHeight() - 26, p);
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        float x = e.getX(), y = e.getY();
        if (e.getActionMasked() == MotionEvent.ACTION_DOWN) return down(x, y, e.getPointerId(0));
        if (e.getActionMasked() == MotionEvent.ACTION_POINTER_DOWN) {
            int i = e.getActionIndex();
            return down(e.getX(i), e.getY(i), e.getPointerId(i));
        }
        if (e.getActionMasked() == MotionEvent.ACTION_MOVE) {
            for (int i = 0; i < e.getPointerCount(); i++) move(e.getX(i), e.getY(i), e.getPointerId(i));
            return true;
        }
        if (e.getActionMasked() == MotionEvent.ACTION_UP || e.getActionMasked() == MotionEvent.ACTION_CANCEL) {
            forwardAxis = turnAxis = 0;
            movingTouch = turningTouch = false;
            turnPointer = -1;
            return true;
        }
        if (e.getActionMasked() == MotionEvent.ACTION_POINTER_UP && e.getPointerId(e.getActionIndex()) == turnPointer) {
            turningTouch = false;
            turnAxis = 0;
            turnPointer = -1;
        }
        return true;
    }

    private boolean down(float x, float y, int id) {
        if (screen == Screen.MENU) {
            int row = (int) ((y - getHeight() * 0.40f) / 58);
            if (x > getWidth() * 0.34f && x < getWidth() * 0.66f && row >= 0 && row <= 3) {
                if (row == 0) startLevel(Math.min(prefs.getInt("last_level", 0), Math.max(0, prefs.getInt("unlocked", 1) - 1)));
                if (row == 1) screen = Screen.LEVELS;
                if (row == 2 && completedMain) screen = Screen.ARCHIVE;
                if (row == 3) screen = Screen.SETTINGS;
                return true;
            }
        } else if (screen == Screen.LEVELS) {
            if (y > getHeight() - 58) { screen = Screen.MENU; return true; }
            int col = (int) ((x - 32) / ((getWidth() - 88) / 8f));
            int row = (int) ((y - 76) / ((getHeight() - 126) / 6f));
            int idx = row * 8 + col;
            if (idx >= 0 && idx < TOTAL_LEVELS && idx < Math.max(1, prefs.getInt("unlocked", 1))) startLevel(idx);
        } else if (screen == Screen.COMPLETE) {
            if (x < getWidth() * 0.45f) startLevel(Math.min(TOTAL_LEVELS - 1, levelIndex + 1));
            else if (x < getWidth() * 0.62f) startLevel(levelIndex);
            else screen = Screen.LEVELS;
        } else if (screen == Screen.ARCHIVE || screen == Screen.SETTINGS) {
            if (screen == Screen.SETTINGS) {
                if (y > 90 && y < 140) lowMotion = !lowMotion;
                else if (y > 140 && y < 190) haptic = !haptic;
                else if (y > 190 && y < 240) sound = !sound;
                else screen = Screen.MENU;
            } else screen = Screen.MENU;
        } else if (screen == Screen.PLAYING) {
            if (x < 190 && y > getHeight() - 190) {
                movingTouch = true;
                joystickStartY = y;
                forwardAxis = y < getHeight() - 92 ? 1 : -1;
                return true;
            }
            if (distance(x, y, getWidth() - 218, getHeight() - 88) < 78) { scan(); return true; }
            if (distance(x, y, getWidth() - 324, getHeight() - 88) < 78) { anchor(); return true; }
            if (distance(x, y, getWidth() - 112, getHeight() - 88) < 78) { interact(); return true; }
            if (x > getWidth() * 0.45f) {
                long now = System.currentTimeMillis();
                if (now - lastTapMs < 260) turnAround();
                lastTapMs = now;
                turningTouch = true;
                turnPointer = id;
                lastTurnX = x;
            }
        }
        return true;
    }

    private void move(float x, float y, int id) {
        if (movingTouch && x < 210) forwardAxis = y < joystickStartY ? 1 : -1;
        if (turningTouch && id == turnPointer) {
            float dx = x - lastTurnX;
            turnAxis = Math.max(-1.2f, Math.min(1.2f, dx / 90f));
            lastTurnX = x;
        }
    }

    private void interact() {
        int tx = (int) (px + Math.cos(angle) * 0.8f);
        int ty = (int) (py + Math.sin(angle) * 0.8f);
        char ch = level.at(tx, ty);
        if (ch == 't' || ch == 'A' || ch == 'B' || ch == 'C') {
            level.toggle(ch == 't' ? 'A' : ch);
            floaters.add(new FloatingText("devre degisti", 1.0f));
            ping(ToneGenerator.TONE_PROP_ACK, 55);
            pulse(26);
        } else {
            floaters.add(new FloatingText("yanit yok", 0.7f));
        }
    }

    private void ping(int tone, int ms) {
        if (sound) tones.startTone(tone, ms);
    }

    private void pulse(long ms) {
        if (!haptic || vibrator == null) return;
        if (Build.VERSION.SDK_INT >= 26) vibrator.vibrate(VibrationEffect.createOneShot(ms, 70));
        else vibrator.vibrate(ms);
    }

    private int mix(int a, int b, float t) {
        t = Math.max(0, Math.min(1, t));
        return Color.rgb((int) (Color.red(a) + (Color.red(b) - Color.red(a)) * t),
                (int) (Color.green(a) + (Color.green(b) - Color.green(a)) * t),
                (int) (Color.blue(a) + (Color.blue(b) - Color.blue(a)) * t));
    }

    private float distance(float ax, float ay, float bx, float by) {
        return (float) Math.hypot(ax - bx, ay - by);
    }

    private float sp(float v) {
        return v * getResources().getDisplayMetrics().scaledDensity;
    }

    private static class TracePoint {
        final float x, y;
        final long time;
        final boolean anchor;
        TracePoint(float x, float y, long time) { this(x, y, time, false); }
        TracePoint(float x, float y, long time, boolean anchor) { this.x = x; this.y = y; this.time = time; this.anchor = anchor; }
    }

    private static class Hit {
        final float dist;
        final char ch;
        final boolean side;
        Hit(float dist, char ch, boolean side) { this.dist = dist; this.ch = ch; this.side = side; }
    }

    private static class FloatingText {
        final String text;
        float life;
        FloatingText(String text, float life) { this.text = text; this.life = life; }
    }
}
