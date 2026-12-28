package com.iz.labirent;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayList;
import java.util.List;

public class IzGameView extends View {
    private enum Screen { MENU, LEVELS, PLAYING, COMPLETE, ARCHIVE, SETTINGS }

    private static final int TOTAL_LEVELS = 48;
    private static final float FOV = (float) Math.toRadians(62);
    private static final float TURN_STEP = (float) (Math.PI / 2.0);
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final SharedPreferences prefs;
    private final Vibrator vibrator;
    private ZoneTheme zoneTheme;
    private MiniMapOverlay miniMapOverlay;
    private final SoundManager soundManager;
    private List<TracePoint> trace = new ArrayList<>();
    private final List<FloatingText> floaters = new ArrayList<>();
    private final RectF tmp = new RectF();

    private Screen screen = Screen.MENU;
    private Level level;
    private int levelIndex;
    private float px, py, angle;
    private float lastW, lastH;
    private long lastFrameNs;
    private long levelStartMs;
    private long finalRevealUntilMs;
    private int turnCount, bumps;
    private boolean completedMain;
    private float fadePulse;
    private float cameraKick;
    private boolean lowMotion;
    private boolean haptic = true;
    private boolean sound = true;
    private long lastPressurePulseMs;

    public IzGameView(Context context) {
        super(context);
        setFocusable(true);
        setWillNotDraw(false);
        setBackgroundColor(Color.rgb(5, 7, 10));
        prefs = context.getSharedPreferences("iz_progress", Context.MODE_PRIVATE);
        vibrator = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
        soundManager = new SoundManager(context);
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
        cameraKick *= 0.88f;
        for (int i = floaters.size() - 1; i >= 0; i--) {
            FloatingText f = floaters.get(i);
            f.life -= dt;
            if (f.life <= 0) floaters.remove(i);
        }
        if (screen != Screen.PLAYING) return;

        applyZoneFeedback(now, dt);
        if (level != null && (int) px == level.exitX && (int) py == level.exitY) completeLevel();
    }

    private void startLevel(int idx) {
        levelIndex = Math.max(0, Math.min(TOTAL_LEVELS - 1, idx));
        level = LevelFactory.create(levelIndex);
        zoneTheme = ZoneTheme.fromLevelIndex(levelIndex);
        px = level.startX + 0.5f;
        py = level.startY + 0.5f;
        angle = level.startAngle;
        normalizeAngle();
        trace.clear();
        floaters.clear();
        miniMapOverlay = new MiniMapOverlay(trace, level, px, py, angle, System.currentTimeMillis());
        turnCount = bumps = 0;
        lastPressurePulseMs = 0;
        finalRevealUntilMs = 0;
        levelStartMs = System.currentTimeMillis();
        screen = Screen.PLAYING;
        addTrace(levelStartMs);
        ping(SoundManager.TONE_ACK, 55);
    }

    private void completeLevel() {
        if (screen == Screen.COMPLETE) return;
        screen = Screen.COMPLETE;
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
        ping(SoundManager.TONE_PROMPT, 110);
    }

    private long bestScore() {
        long time = (System.currentTimeMillis() - levelStartMs) / 1000;
        return time + bumps * 4L;
    }

    private void applyZoneFeedback(long now, float dt) {
        if (level == null || zoneTheme == null) return;
        if (zoneTheme.hasClosingWalls) {
            cameraKick += (float) Math.sin(fadePulse * 7f) * dt * 0.035f;
        }
        if (zoneTheme.hasHapticGates && !canMoveRelative(0) && now - lastPressurePulseMs > 780) {
            pulse(level.zone >= 6 ? 18 : 9);
            lastPressurePulseMs = now;
        }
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

    private void normalizeAngle() {
        while (angle < 0) angle += Math.PI * 2;
        while (angle >= Math.PI * 2) angle -= Math.PI * 2;
    }

    private void turnGrid(int direction) {
        if (screen != Screen.PLAYING) return;
        angle += direction * TURN_STEP;
        normalizeAngle();
        angle = Math.round(angle / TURN_STEP) * TURN_STEP;
        normalizeAngle();
        turnCount++;
        cameraKick += lowMotion ? 0.03f : 0.12f;
        ping(SoundManager.TONE_BEEP2, 45);
        pulse(10);
    }

    private void stepGrid(int direction) {
        if (screen != Screen.PLAYING || level == null) return;
        angle = Math.round(angle / TURN_STEP) * TURN_STEP;
        normalizeAngle();
        int cx = (int) px;
        int cy = (int) py;
        int dx = dirX(angle) * direction;
        int dy = dirY(angle) * direction;
        int nx = cx + dx;
        int ny = cy + dy;
        if (level.isWalkable(nx, ny)) {
            px = nx + 0.5f;
            py = ny + 0.5f;
            addTrace(System.currentTimeMillis());
            ping(SoundManager.TONE_ACK, 35);
            if (nx == level.exitX && ny == level.exitY) completeLevel();
        } else {
            bump();
        }
    }

    private int dirX(float a) {
        int q = Math.round(a / TURN_STEP) & 3;
        if (q == 0) return 1;
        if (q == 2) return -1;
        return 0;
    }

    private int dirY(float a) {
        int q = Math.round(a / TURN_STEP) & 3;
        if (q == 1) return 1;
        if (q == 3) return -1;
        return 0;
    }

    private boolean canMoveRelative(int relativeQuarterTurns) {
        if (level == null) return false;
        float a = angle + relativeQuarterTurns * TURN_STEP;
        int cx = (int) px;
        int cy = (int) py;
        return level.isWalkable(cx + dirX(a), cy + dirY(a));
    }

    private int openDirectionCount() {
        if (level == null) return 0;
        int cx = (int) px;
        int cy = (int) py;
        int count = 0;
        if (level.isWalkable(cx + 1, cy)) count++;
        if (level.isWalkable(cx - 1, cy)) count++;
        if (level.isWalkable(cx, cy + 1)) count++;
        if (level.isWalkable(cx, cy - 1)) count++;
        return count;
    }

    private void drawGame(Canvas c) {
        int w = getWidth(), h = getHeight();
        p.setShader(new LinearGradient(0, 0, 0, h, Color.rgb(5, 7, 10), level.floorColor, Shader.TileMode.CLAMP));
        c.drawRect(0, 0, w, h, p);
        p.setShader(null);
        p.setColor(level.ceilingColor);
        c.drawRect(0, 0, w, h * 0.48f, p);
        drawRaycast(c, w, h);
        drawExitMarker(c, w, h);
        drawGhostAndMessages(c, w, h);
        if (System.currentTimeMillis() < finalRevealUntilMs) drawFinalReveal(c, w, h);
        drawHud(c, w, h);
    }

    private void drawRaycast(Canvas c, int w, int h) {
        int rays = Math.max(1, w);
        long now = System.currentTimeMillis();
        float kickOffset = (float) Math.sin(fadePulse * 5f) * cameraKick * 8f;
        for (int i = 0; i < rays; i++) {
            float rayA = angle - FOV / 2f + FOV * (i + 0.5f) / (float) rays;
            Hit hit = cast(rayA);
            float corrected = hit.dist * (float) Math.cos(rayA - angle);
            if (corrected < 0.1f) corrected = 0.1f;
            float wallH = Math.min(h * 1.55f, h / corrected);
            float midY = h * 0.5f + kickOffset;
            float y1 = midY - wallH * 0.5f;
            float y2 = midY + wallH * 0.5f;
            int base = hit.side ? zoneTheme.wallDark() : zoneTheme.wallLight();
            float visibility = visibilityFor(hit, corrected);
            int shadedBase = shade(base, corrected);
            int color = mix(Color.rgb(2, 4, 7), shadedBase, visibility);
            p.setColor(color);
            c.drawRect(i, y1, i + 1, y2, p);
        }
    }

    private float visibilityFor(Hit hit, float dist) {
        float zoneFade = level.visibilityPercent / 100f;
        float maxClearDist = 10.5f - (level.zone - 1) * 1.2f;
        float near = Math.max(0.08f, 1f - dist / maxClearDist);
        float depth = level.zone >= 3 ? Math.max(0.25f, 1f - dist * (0.04f + level.zone * 0.008f)) : 1f;
        float v = near * depth * zoneFade;
        float floor = level.zone <= 2 ? 0.14f : (level.zone >= 6 ? 0.08f : 0.04f);
        return Math.max(floor, Math.min(0.96f, v));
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
            if (ch == '#') {
                float fx = x - (float) Math.floor(x);
                float fy = y - (float) Math.floor(y);
                side = Math.min(fx, 1 - fx) < Math.min(fy, 1 - fy);
                break;
            }
            dist += 0.035f;
        }
        return new Hit(dist, ch, side);
    }

    private void drawExitMarker(Canvas c, int w, int h) {
        if (level == null || zoneTheme == null) return;
        float ex = level.exitX + 0.5f;
        float ey = level.exitY + 0.5f;
        float vx = ex - px;
        float vy = ey - py;
        float dist = (float) Math.hypot(vx, vy);
        if (dist < 0.001f) return;

        float targetAngle = (float) Math.atan2(vy, vx);
        float diff = angleDiff(targetAngle, angle);
        if (Math.abs(diff) > FOV * 0.46f) return;

        Hit wall = cast(targetAngle);
        if (wall.dist + 0.25f < dist) return;

        float corrected = Math.max(0.35f, dist * (float) Math.cos(diff));
        float markerH = Math.min(h * 0.64f, (h / corrected) * 0.52f);
        float markerW = Math.max(8f, markerH * 0.22f);
        float sx = w * 0.5f + (diff / (FOV * 0.5f)) * w * 0.45f;
        float cy = h * 0.5f + (float) Math.sin(fadePulse * 3.2f) * 2f;
        tmp.set(sx - markerW * 0.5f, cy - markerH * 0.5f, sx + markerW * 0.5f, cy + markerH * 0.5f);
        int accent = zoneTheme.accentColor;
        p.setColor(Color.argb((int) (155 * (level.visibilityPercent / 100f)), Color.red(accent), Color.green(accent), Color.blue(accent)));
        c.drawRoundRect(tmp, 6, 6, p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(2f);
        p.setColor(Color.argb(160, 230, 245, 255));
        c.drawRoundRect(tmp, 6, 6, p);
        p.setStyle(Paint.Style.FILL);
    }

    private float angleDiff(float a, float b) {
        float d = a - b;
        while (d > Math.PI) d -= Math.PI * 2f;
        while (d < -Math.PI) d += Math.PI * 2f;
        return d;
    }

    private void drawHud(Canvas c, int w, int h) {
        drawMiniMap(c, w, h);
        drawJunctionHints(c, w, h);
        drawControls(c, w, h);
        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(sp(15));
        p.setColor(Color.argb(210, 230, 245, 255));
        c.drawText(level.code + "  " + level.name, 26, 36, p);
    }

    private void drawMiniMap(Canvas c, int w, int h) {
        if (miniMapOverlay == null) {
            miniMapOverlay = new MiniMapOverlay(trace, level, px, py, angle, System.currentTimeMillis());
        } else {
            miniMapOverlay.update(trace, level, px, py, angle, System.currentTimeMillis());
        }
        miniMapOverlay.setDistortion(distortionForZone());
        miniMapOverlay.draw(c, w, h);
    }

    private MiniMapOverlay.DistortionType distortionForZone() {
        if (level == null) return MiniMapOverlay.DistortionType.NONE;
        String note = level.mechanicNote == null ? "" : level.mechanicNote.toLowerCase();
        if (note.contains("donar") || note.contains("donmus")) return MiniMapOverlay.DistortionType.FREEZE;
        if (note.contains("kaybolur") || note.contains("parazit")) return MiniMapOverlay.DistortionType.BREAK;
        if (level.zone == 4) return MiniMapOverlay.DistortionType.SHAKE;
        if (level.zone == 5) return MiniMapOverlay.DistortionType.FADE;
        if (level.zone >= 6) return MiniMapOverlay.DistortionType.BREAK;
        return MiniMapOverlay.DistortionType.NONE;
    }

    private void drawControls(Canvas c, int w, int h) {
        float gap = 14f;
        float bh = Math.max(74f, h * 0.13f);
        float by = h - bh - 22f;
        float bw = (w - gap * 6f) / 5f;
        controlButton(c, gap, by, bw, bh, "GERI");
        controlButton(c, gap * 2f + bw, by, bw, bh, "SOLA DON");
        controlButton(c, gap * 3f + bw * 2f, by, bw, bh, "180");
        controlButton(c, gap * 4f + bw * 3f, by, bw, bh, "SAGA DON");
        controlButton(c, gap * 5f + bw * 4f, by, bw, bh, "ILERI");
    }

    private void controlButton(Canvas c, float x, float y, float w, float h, String text) {
        tmp.set(x, y, x + w, y + h);
        p.setColor(Color.argb(160, 8, 13, 18));
        c.drawRoundRect(tmp, 8, 8, p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(3);
        p.setColor(Color.argb(210, 142, 219, 255));
        c.drawRoundRect(tmp, 8, 8, p);
        p.setStyle(Paint.Style.FILL);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(text.length() > 7 ? 13 : 16));
        p.setColor(Color.rgb(230, 245, 255));
        c.drawText(text, tmp.centerX(), tmp.centerY() + 6f, p);
    }

    private void drawJunctionHints(Canvas c, int w, int h) {
        if (levelIndex > 2 || trace.size() > 8) return;
        boolean forward = canMoveRelative(0);
        boolean left = canMoveRelative(-1);
        boolean right = canMoveRelative(1);
        boolean back = canMoveRelative(2);
        int open = openDirectionCount();
        float cx = w * 0.5f;
        float cy = h * 0.56f;

        if (open >= 3 || left || right) {
            p.setTextAlign(Paint.Align.CENTER);
            p.setTextSize(sp(16));
            p.setColor(Color.argb(230, 230, 245, 255));
            c.drawText(open >= 3 ? "KAVSAK" : "DONUS NOKTASI", cx, cy - 72f, p);
        }

        hintChip(c, cx, cy - 42f, "ILERI", forward);
        hintChip(c, cx - 112f, cy + 6f, "SOL", left);
        hintChip(c, cx + 112f, cy + 6f, "SAG", right);
        if (back && open >= 3) hintChip(c, cx, cy + 54f, "GERI", true);
    }

    private void hintChip(Canvas c, float cx, float cy, String text, boolean active) {
        if (!active) return;
        float w = 92f;
        float h = 32f;
        tmp.set(cx - w / 2f, cy - h / 2f, cx + w / 2f, cy + h / 2f);
        p.setColor(Color.argb(145, 8, 13, 18));
        c.drawRoundRect(tmp, 8, 8, p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(2);
        p.setColor(Color.argb(220, 142, 219, 255));
        c.drawRoundRect(tmp, 8, 8, p);
        p.setStyle(Paint.Style.FILL);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(12));
        p.setColor(Color.rgb(230, 245, 255));
        c.drawText(text, cx, cy + 5f, p);
    }

    private void drawGhostAndMessages(Canvas c, int w, int h) {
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
        p.setTextAlign(Paint.Align.CENTER);
        p.setColor(Color.WHITE);
        p.setTextSize(sp(72));
        c.drawText("IZ", getWidth() / 2f, getHeight() * 0.23f, p);
        p.setTextSize(sp(20));
        p.setColor(Color.rgb(142, 219, 255));
        c.drawText("Labirentin Icinde", getWidth() / 2f, getHeight() * 0.30f, p);
        menuButton(c, "Devam Et", 0, true);
        menuButton(c, "Bolum Secimi", 1, true);
        menuButton(c, completedMain ? "Arsiv" : "Arsiv (final sonrasi)", 2, completedMain);
        menuButton(c, "Ayarlar", 3, true);
        p.setTextSize(sp(13));
        p.setColor(Color.argb(190, 230, 245, 255));
        c.drawText("Tam kare ilerle. 90 derece don. Merkezden cik.", getWidth() / 2f, getHeight() - 38, p);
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
            int row = i / 8;
            int col = i % 8;
            float x = 32 + col * bw;
            float y = 76 + row * bh;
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

    private void drawArchive(Canvas c) {
        background(c);
        p.setTextAlign(Paint.Align.LEFT);
        p.setColor(Color.WHITE);
        p.setTextSize(sp(25));
        c.drawText("IZ Arsivi", 34, 54, p);
        p.setTextSize(sp(15));
        int unlocked = Math.max(1, prefs.getInt("unlocked", 1));
        c.drawText("Ana Kayit: " + Math.min(TOTAL_LEVELS, unlocked - 1) + "/48", 42, 104, p);
        c.drawText("Merkezden kacis kayitlari burada tutulur.", 42, 150, p);
        c.drawText("Bu ekran simdilik yerel ilerleme arsivini tutar.", 42, 196, p);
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
        footer(c, "Geri");
    }

    private void drawComplete(Canvas c) {
        float w = getWidth();
        float h = getHeight();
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
        c.drawText("Donus sayisi: " + turnCount + "   Carpma: " + bumps, w / 2f, h * 0.50f, p);
        c.drawText("[Devam]     [Tekrar Oyna]     [Bolumler]", w / 2f, h * 0.70f, p);
    }

    private void drawFinalReveal(Canvas c, int w, int h) {
        if (level == null || level.map == null || level.map.length == 0) return;
        float s = Math.min(w, h) * 0.55f;
        float x = (w - s) / 2f;
        float y = (h - s) / 2f;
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
        int w = getWidth();
        int h = getHeight();
        p.setShader(new LinearGradient(0, 0, w, h, Color.rgb(5, 7, 10), Color.rgb(17, 28, 36), Shader.TileMode.CLAMP));
        c.drawRect(0, 0, w, h, p);
        p.setShader(null);
        p.setColor(Color.argb(28, 142, 219, 255));
        for (int i = 0; i < 12; i++) {
            c.drawLine(i * w / 11f, 0, w - i * w / 12f, h, p);
        }
    }

    private void menuButton(Canvas c, String text, int row, boolean enabled) {
        float w = getWidth();
        float h = getHeight();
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

    private void ping(int tone, int ms) {
        if (sound) soundManager.playTone(tone, ms);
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

    private int shade(int color, float dist) {
        float shadow = Math.max(0.14f, Math.min(1f, 1f - dist / 12f));
        return Color.rgb((int) (Color.red(color) * shadow),
                (int) (Color.green(color) * shadow),
                (int) (Color.blue(color) * shadow));
    }

    private float sp(float v) {
        return v * getResources().getDisplayMetrics().scaledDensity;
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        float x = e.getX(), y = e.getY();
        if (e.getActionMasked() == MotionEvent.ACTION_DOWN) return down(x, y, e.getPointerId(0));
        if (e.getActionMasked() == MotionEvent.ACTION_POINTER_DOWN) {
            int i = e.getActionIndex();
            return down(e.getX(i), e.getY(i), e.getPointerId(i));
        }
        if (e.getActionMasked() == MotionEvent.ACTION_UP || e.getActionMasked() == MotionEvent.ACTION_CANCEL) {
            return true;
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
            return true;
        } else if (screen == Screen.COMPLETE) {
            if (x < getWidth() * 0.45f) startLevel(Math.min(TOTAL_LEVELS - 1, levelIndex + 1));
            else if (x < getWidth() * 0.62f) startLevel(levelIndex);
            else screen = Screen.LEVELS;
            return true;
        } else if (screen == Screen.ARCHIVE || screen == Screen.SETTINGS) {
            if (screen == Screen.SETTINGS) {
                if (y > 90 && y < 140) lowMotion = !lowMotion;
                else if (y > 140 && y < 190) haptic = !haptic;
                else if (y > 190 && y < 240) sound = !sound;
                else screen = Screen.MENU;
                return true;
            } else {
                screen = Screen.MENU; return true;
            }
        } else if (screen == Screen.PLAYING) {
            float gap = 14f;
            float bh = Math.max(74f, getHeight() * 0.13f);
            float by = getHeight() - bh - 22f;
            float bw = (getWidth() - gap * 6f) / 5f;
            if (y >= by && y <= by + bh) {
                if (x >= gap && x <= gap + bw) stepGrid(-1);
                else if (x >= gap * 2f + bw && x <= gap * 2f + bw * 2f) turnGrid(-1);
                else if (x >= gap * 3f + bw * 2f && x <= gap * 3f + bw * 3f) turnGrid(2);
                else if (x >= gap * 4f + bw * 3f && x <= gap * 4f + bw * 4f) turnGrid(1);
                else if (x >= gap * 5f + bw * 4f && x <= gap * 5f + bw * 5f) stepGrid(1);
            }
            return true;
        }
        return true;
    }

    public static class TracePoint {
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
