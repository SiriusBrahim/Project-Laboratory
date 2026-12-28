package com.iz.labirent;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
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
    private enum Language { TR, EN }

    private static final int TOTAL_LEVELS = 48;
    private static final float FOV = (float) Math.toRadians(62);
    private static final float TURN_STEP = (float) (Math.PI / 2.0);
    private static final int MAX_TRACE_LENGTH = 16;
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final SharedPreferences prefs;
    private final Vibrator vibrator;
    private final AdsManager adsManager;
    private ZoneTheme zoneTheme;
    private MiniMapOverlay miniMapOverlay;
    private final SoundManager soundManager;
    private final MusicManager musicManager;
    private List<TracePoint> trace = new ArrayList<>();
    private final List<FloatingText> floaters = new ArrayList<>();
    private final RectF tmp = new RectF();
    private final RectF settingsBackBounds = new RectF();
    private final Path tmpPath = new Path();
    private LinearGradient ceilingGradient;
    private LinearGradient floorGradient;
    private LinearGradient menuGradient;
    private LinearGradient pageGradient;
    private RadialGradient atmosphereGradient;
    private final Hit rayHit = new Hit();
    private final Hit extendedHit = new Hit();
    private int shaderW = -1, shaderH = -1;

    private Screen screen = Screen.MENU;
    private long lastScreenChangeMs;
    private boolean isPlaying = false;

    private void setScreen(Screen s) {
        screen = s;
        if (s != Screen.PLAYING) pauseMenuOpen = false;
        lastScreenChangeMs = System.currentTimeMillis();
        adsManager.setBannerVisible(s == Screen.MENU);
    }

    private Level level;
    private int levelIndex;
    private float px, py, angle;
    private long lastFrameNs;
    private long levelStartMs;
    private long finalTimeSec;
    private long finalRevealUntilMs;
    private int turnCount, bumps;
    private boolean completedMain;
    private float fadePulse;
    private float cameraKick;
    private boolean lowMotion;
    private boolean haptic = true;
    private boolean sound = true;
    private boolean music = true;
    private float soundVolume = 0.80f;
    private float musicVolume = 0.80f;
    private Language language = Language.TR;
    private long lastPressurePulseMs;
    private float menuPulse;
    private float menuRingRotation;
    private int menuSelectedRow = -1;
    private long menuEnterTimeMs;
    private long scanRevealUntilMs;
    private MiniMapOverlay.DistortionType areaDistortion = MiniMapOverlay.DistortionType.NONE;

    private boolean miniMapExpanded = false;
    private int hintTextIndex = 0;
    private long hintCycleStartMs;
    private long hintCycleNumber = -1;
    private final java.util.Random random = new java.util.Random();
    private final StringBuilder hintBuilder = new StringBuilder();
    private int bonusAnchors;
    private long goldGlitchUntilMs;
    private int pendingCompleteAction = 0;
    private int activeVolumeSlider = 0;
    private boolean pauseMenuOpen = false;
    private int activePauseVolumeSlider = 0;

    public IzGameView(Context context, AdsManager adsManager) {
        super(context);
        this.adsManager = adsManager;
        setFocusable(true);
        setWillNotDraw(false);
        setBackgroundColor(Color.rgb(5, 7, 10));
        prefs = context.getSharedPreferences("iz_progress", Context.MODE_PRIVATE);
        vibrator = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
        soundManager = new SoundManager(context);
        musicManager = new MusicManager(context);
        levelIndex = prefs.getInt("last_level", 0);
        completedMain = prefs.getBoolean("completed_main", false);
        bonusAnchors = prefs.getInt("bonus_anchors", 0);
        lowMotion = prefs.getBoolean("low_motion", false);
        haptic = prefs.getBoolean("haptic", true);
        sound = prefs.getBoolean("sound", true);
        music = prefs.getBoolean("music", true);
        soundVolume = prefs.getFloat("sound_volume", 0.80f);
        musicVolume = prefs.getFloat("music_volume", 0.80f);
        language = "en".equals(prefs.getString("language", "tr")) ? Language.EN : Language.TR;
        soundManager.setVolume(sound ? soundVolume : 0f);
        musicManager.setEnabled(music);
        musicManager.setVolume(music ? musicVolume : 0f);
        if (music) musicManager.start(0);
    }

    public void resume() {
        isPlaying = true;
        if (music) {
            if (screen == Screen.PLAYING && level != null) musicManager.start(level.zone);
            else musicManager.start(0);
        }
        lastFrameNs = System.nanoTime();
        invalidate();
    }

    public void pause() {
        isPlaying = false;
        musicManager.stop();
        prefs.edit().putInt("last_level", levelIndex).putBoolean("completed_main", completedMain)
                .putBoolean("low_motion", lowMotion).putBoolean("haptic", haptic)
                .putBoolean("sound", sound).putBoolean("music", music)
                .putFloat("sound_volume", soundVolume).putFloat("music_volume", musicVolume)
                .putString("language", language == Language.EN ? "en" : "tr")
                .putInt("bonus_anchors", bonusAnchors).apply();
    }

    @Override
    protected void onDraw(Canvas c) {
        if (!isPlaying) return;
        p.setShader(null);
        p.setStyle(Paint.Style.FILL);
        p.setAlpha(255);
        long nowNs = System.nanoTime();
        float dt = Math.min(0.05f, (nowNs - lastFrameNs) / 1_000_000_000f);
        lastFrameNs = nowNs;
        update(dt);

        if (screen == Screen.PLAYING || screen == Screen.COMPLETE) drawGame(c);
        if (screen == Screen.MENU) drawMenu(c);
        if (screen == Screen.LEVELS) drawLevels(c);
        if (screen == Screen.ARCHIVE) drawArchive(c);
        if (screen == Screen.SETTINGS) drawSettings(c);
        if (screen == Screen.COMPLETE) drawComplete(c);

        if (isPlaying) invalidate();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        shaderW = -1;
        shaderH = -1;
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
        shaderW = -1;
        px = level.startX + 0.5f;
        py = level.startY + 0.5f;
        angle = level.startAngle;
        normalizeAngle();
        trace.clear();
        floaters.clear();
        miniMapOverlay = new MiniMapOverlay(trace, level, px, py, angle);
        turnCount = bumps = 0;
        lastPressurePulseMs = 0;
        scanRevealUntilMs = 0;
        areaDistortion = MiniMapOverlay.DistortionType.NONE;
        finalRevealUntilMs = 0;
        levelStartMs = System.currentTimeMillis();
        finalTimeSec = 0;
        setScreen(Screen.PLAYING);
        addTrace();
        if (music) musicManager.start(level.zone);
        ping(SoundManager.TONE_START, 80);
    }

    private void completeLevel() {
        if (screen == Screen.COMPLETE) return;
        if (music) musicManager.start(0);
        else musicManager.stop();
        
        finalTimeSec = (System.currentTimeMillis() - levelStartMs) / 1000;
        
        // Reklam Gösterimi (3 seviyede bir)
        adsManager.showInterstitialAfterComplete(levelIndex, finalTimeSec, () -> {
            setScreen(Screen.COMPLETE);
            int unlocked = Math.max(prefs.getInt("unlocked", 1), levelIndex + 2);
            SharedPreferences.Editor e = prefs.edit();
            e.putInt("unlocked", Math.min(TOTAL_LEVELS, unlocked));
            e.putInt("last_level", Math.min(TOTAL_LEVELS - 1, levelIndex + 1));
            e.putLong("best_" + levelIndex, finalTimeSec + bumps * 4L);
            if (levelIndex == TOTAL_LEVELS - 1) {
                completedMain = true;
                e.putBoolean("completed_main", true);
                finalRevealUntilMs = System.currentTimeMillis() + 3600;
            }
            e.apply();
            pulse(80);
            ping(SoundManager.TONE_SUCCESS, 150);
        });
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
        Hit forward = cast(angle);
        boolean hapticWall = forward.ch == 'I' || forward.ch == 'K' || forward.ch == 'B' || forward.ch == 'O';
        if ((zoneTheme.hasHapticGates || hapticWall) && forward.dist < 2.4f
                && now - lastPressurePulseMs > Math.max(260, (int) (forward.dist * 420))) {
            pulse(hapticWall ? 22 : (level.zone >= 6 ? 18 : 9));
            lastPressurePulseMs = now;
        }
    }

    private void bump() {
        bumps++;
        cameraKick = Math.min(1f, cameraKick + 0.25f);
        ping(SoundManager.TONE_BREAK, 40);
        pulse(18);
    }

    private void addTrace() {
        int cx = (int) px;
        int cy = (int) py;

        if (!trace.isEmpty()) {
            TracePoint last = trace.get(trace.size() - 1);
            if ((int) last.x == cx && (int) last.y == cy) return;
        }

        int existingIndex = findTraceIndex(cx, cy);
        if (existingIndex >= 0) {
            while (trace.size() > existingIndex + 1) {
                trace.remove(trace.size() - 1);
            }
            return;
        }

        int normalPointCount = 0;
        for (TracePoint tp : trace) if (!tp.anchor) normalPointCount++;

        if (normalPointCount >= MAX_TRACE_LENGTH) {
            for (int i = 0; i < trace.size(); i++) {
                if (!trace.get(i).anchor) {
                    trace.remove(i);
                    break;
                }
            }
        }

        trace.add(new TracePoint(px, py, false));
    }

    private int findTraceIndex(int gridX, int gridY) {
        for (int i = 0; i < trace.size(); i++) {
            TracePoint t = trace.get(i);
            if ((int) t.x == gridX && (int) t.y == gridY) {
                return i;
            }
        }
        return -1;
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
            addTrace();
            handleCell(level.at(nx, ny));
            ping(SoundManager.TONE_ACK, 35);
            if (nx == level.exitX && ny == level.exitY) completeLevel();
        } else {
            bump();
        }
    }

    private void handleCell(char cell) {
        areaDistortion = MiniMapOverlay.DistortionType.NONE;
        if (cell == 'b') {
            level.blueDoorOpen = true;
            floaters.add(new FloatingText(text("Mavi kapı açıldı", "Blue door opened"), 1.2f));
            ping(SoundManager.TONE_DOOR, 80);
            pulse(28);
        } else if (cell == 'o') {
            level.orangeDoorOpen = true;
            floaters.add(new FloatingText(text("Turuncu kapı açıldı", "Orange door opened"), 1.2f));
            ping(SoundManager.TONE_DOOR, 80);
            pulse(28);
        } else if (cell == 'P') {
            areaDistortion = MiniMapOverlay.DistortionType.SHAKE;
            ping(SoundManager.TONE_ALERT, 70);
        } else if (cell == 'Z') {
            areaDistortion = MiniMapOverlay.DistortionType.FREEZE;
            ping(SoundManager.TONE_ALERT, 70);
            pulse(40);
        } else if (cell == 'Q') {
            scanRevealUntilMs = System.currentTimeMillis() + 1800;
            floaters.add(new FloatingText(text("Tarama darbesi", "Scan pulse"), 1.1f));
            ping(SoundManager.TONE_PROMPT, 90);
            pulse(55);
        } else if (cell == 'C') {
            if (!trace.isEmpty()) {
                int lastIdx = trace.size() - 1;
                TracePoint last = trace.get(lastIdx);
                if ((int) last.x == (int) px && (int) last.y == (int) py) {
                    trace.set(lastIdx, new TracePoint(px, py, true));
                }
            }
            floaters.add(new FloatingText(text("Çapa izi sabitlendi", "Anchor trace locked"), 1.1f));
            ping(SoundManager.TONE_PROMPT, 60);
            pulse(40);
        } else if (cell == 'G') {
            areaDistortion = MiniMapOverlay.DistortionType.FADE;
            floaters.add(new FloatingText(text("Hayalet iz", "Ghost trace"), 1.1f));
            ping(SoundManager.TONE_ALERT, 50);
        } else if (cell == 'D') {
            areaDistortion = MiniMapOverlay.DistortionType.BREAK;
            ping(SoundManager.TONE_BREAK, 80);
            pulse(65);
        }
        if (level.blueDoorOpen && level.orangeDoorOpen) level.controlDoorOpen = true;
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
        ensureShaders(w, h);
        drawRaycast(c, w, h);
        drawAtmosphericEffects(c, w, h);
        drawScanPulse(c, w, h);
        drawExitMarker(c, w, h);
        drawGhostAndMessages(c, w, h);
        if (System.currentTimeMillis() < finalRevealUntilMs) drawFinalReveal(c, w, h);
        drawHud(c, w, h);
        if (pauseMenuOpen) drawPauseMenu(c, w, h);
    }

    private void drawAtmosphericEffects(Canvas c, int w, int h) {
        p.setShader(atmosphereGradient);
        c.drawRect(0, 0, w, h, p);
        p.setShader(null);

        p.setColor(Color.argb(18, 0, 0, 0));
        p.setStrokeWidth(sp(0.8f));
        for (int y = 0; y < h; y += (int)sp(3)) {
            c.drawLine(0, y, w, y, p);
        }
    }

    private void drawRaycast(Canvas c, int w, int h) {
        int rays = Math.max(1, w);
        float midY = h * 0.5f;
        float horizon = midY + kickOffset();

        // 1. Tavan (Ceiling)
        p.setShader(ceilingGradient);
        c.drawRect(0, 0, w, horizon, p);

        // 2. Zemin (Floor - Sade Halı Deseni)
        p.setShader(floorGradient);
        c.drawRect(0, horizon, w, h, p);
        p.setShader(null);
        
        // Subtle carpet grain (Noktasal doku)
        p.setColor(Color.argb(12, 255, 255, 255));
        for (int i = 0; i < 60; i++) {
            float noiseX = (float)((Math.sin(i * 1.4) * 0.5 + 0.5) * w);
            float noiseY = horizon + (float)((Math.cos(i * 2.1) * 0.5 + 0.5) * (h - horizon));
            c.drawRect(noiseX, noiseY, noiseX + sp(1), noiseY + sp(1), p);
        }

        for (int i = 0; i < rays; i++) {
            float rayA = angle - FOV / 2f + FOV * (i + 0.5f) / (float) rays;
            Hit hit = cast(rayA);
            float cosRay = (float) Math.cos(rayA - angle);
            float corrected = hit.dist * cosRay;
            if (corrected < 0.1f) corrected = 0.1f;

            float wallH = Math.min(h * 1.55f, h / corrected);
            float y1 = horizon - wallH * 0.5f;
            float y2 = horizon + wallH * 0.5f;

            int base = wallColorFor(hit.ch, hit.side);
            float visibility = visibilityFor(hit, corrected);
            if (hit.ch == 'I' && System.currentTimeMillis() > scanRevealUntilMs) visibility *= 0.08f;
            if (hit.ch == 'F') visibility *= 0.42f;
            if ((hit.ch == 'I' || hit.ch == 'F') && System.currentTimeMillis() <= scanRevealUntilMs) visibility = Math.max(visibility, 0.72f);

            int color = mix(Color.rgb(8, 12, 16), shade(base, corrected), visibility);
            p.setColor(color);
            c.drawRect(i, y1, i + 1, y2, p);

            // Minimalist Wall Details
            if (visibility > 0.15f) {
                // Sadece ince bir alt ve üst çizgi
                p.setColor(mix(color, Color.BLACK, 0.3f));
                c.drawRect(i, y2 - sp(2), i + 1, y2, p);
                c.drawRect(i, y1, i + 1, y1 + sp(2), p);
                if (i % 4 == 0) {
                    p.setColor(Color.argb(65, 142, 219, 255));
                    c.drawLine(i, y1, i, y2, p);
                }
            }

            if (System.currentTimeMillis() <= scanRevealUntilMs && (hit.ch == 'I' || hit.ch == 'F')) {
                p.setColor(Color.argb(120, 142, 219, 255));
                if (i % 8 == 0) c.drawLine(i, y1, i, y2, p);
            }
        }
    }

    private void ensureShaders(int w, int h) {
        if (shaderW == w && shaderH == h && ceilingGradient != null) return;
        shaderW = w;
        shaderH = h;
        float horizon = h * 0.5f;
        int ceiling = level == null ? Color.rgb(8, 12, 18) : mix(level.ceilingColor, Color.BLACK, 0.82f);
        int floor = level == null ? Color.rgb(8, 12, 18) : mix(level.floorColor, Color.BLACK, 0.90f);
        ceilingGradient = new LinearGradient(0, 0, 0, horizon, ceiling, Color.rgb(8, 12, 18), Shader.TileMode.CLAMP);
        floorGradient = new LinearGradient(0, horizon, 0, h, Color.rgb(6, 8, 12), floor, Shader.TileMode.CLAMP);
        menuGradient = new LinearGradient(0, 0, 0, h, Color.rgb(7, 12, 18), Color.rgb(10, 22, 34), Shader.TileMode.CLAMP);
        pageGradient = new LinearGradient(0, 0, w, h, Color.rgb(5, 7, 10), Color.rgb(17, 28, 36), Shader.TileMode.CLAMP);
        atmosphereGradient = new RadialGradient(w * 0.5f, h * 0.5f, w * 1.1f,
                new int[]{Color.TRANSPARENT, Color.argb(120, 0, 0, 0), Color.argb(210, 0, 2, 5)},
                new float[]{0f, 0.7f, 1f}, Shader.TileMode.CLAMP);
    }

    private int wallColorFor(char ch, boolean side) {
        if (ch == 'B') return Color.rgb(40, 90, 190);
        if (ch == 'O') return Color.rgb(210, 110, 42);
        if (ch == 'M') return Color.rgb(120, 105, 92);
        if (ch == 'F') return Color.rgb(160, 170, 175);
        if (ch == 'I') return Color.rgb(80, 120, 140);
        if (ch == 'K') return Color.rgb(190, 190, 220);
        return side ? zoneTheme.wallDark(levelIndex) : zoneTheme.wallLight(levelIndex);
    }

    private float visibilityFor(Hit hit, float dist) {
        float zoneFade = level.visibilityPercent / 100f;
        float maxClearDist = 10.5f - (level.zone - 1) * 1.2f;
        float near = Math.max(0.08f, 1f - dist / maxClearDist);
        float depth = level.zone >= 3 ? Math.max(0.25f, 1f - dist * (0.04f + level.zone * 0.008f)) : 1f;
        float v = near * depth * zoneFade;
        float floor = level.zone <= 2 ? 0.34f : (level.zone >= 6 ? 0.16f : 0.20f);
        return Math.max(floor, Math.min(1f, v + 0.18f));
    }

    private Hit cast(float a) {
        float dx = (float) Math.cos(a), dy = (float) Math.sin(a);
        float dist = 0.02f;
        char ch = ' ';
        boolean side = false;
        float wallX = 0;
        while (dist < 15f) {
            float x = px + dx * dist;
            float y = py + dy * dist;
            ch = level.at((int) x, (int) y);
            if (level.isSolidForRay(ch)) {
                float fx = x - (float) Math.floor(x);
                float fy = y - (float) Math.floor(y);
                if (Math.min(fx, 1 - fx) < Math.min(fy, 1 - fy)) {
                    side = true;
                    wallX = fx;
                } else {
                    side = false;
                    wallX = fy;
                }
                break;
            }
            dist += 0.035f;
        }
        rayHit.set(dist, ch, side, wallX);
        return rayHit;
    }

    private void drawScanPulse(Canvas c, int w, int h) {
        long now = System.currentTimeMillis();
        if (now > scanRevealUntilMs) return;
        float left = (scanRevealUntilMs - now) / 1800f;
        float radius = (1f - left) * Math.max(w, h) * 0.72f;
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(2f);
        p.setColor(Color.argb((int) (160 * left), 142, 219, 255));
        c.drawCircle(w * 0.5f, h * 0.5f, radius, p);
        p.setStrokeWidth(1f);
        for (int i = 0; i < 12; i++) {
            float a = (float) (i * Math.PI / 6 + menuRingRotation);
            c.drawLine(w * 0.5f, h * 0.5f,
                    w * 0.5f + (float) Math.cos(a) * radius,
                    h * 0.5f + (float) Math.sin(a) * radius, p);
        }
        p.setStyle(Paint.Style.FILL);
    }

    private void drawExitMarker(Canvas c, int w, int h) {
        if (level == null || zoneTheme == null) return;
        
        float ex = level.exitX + 0.5f;
        float ey = level.exitY + 0.5f;
        float vx = ex - px;
        float vy = ey - py;
        float dist = (float) Math.hypot(vx, vy);
        
        if (dist < 0.15f || dist > 35f) return;

        float targetAngle = (float) Math.atan2(vy, vx);
        float diff = angleDiff(targetAngle, angle);
        
        if (Math.abs(diff) > FOV * 0.9f) return;

        Hit hit = castExtended(targetAngle, 35f);
        if (hit.dist < dist - 0.2f) return; 

        float correctedDist = dist * (float) Math.cos(diff);
        if (correctedDist < 0.2f) correctedDist = 0.2f;
        
        float wallH = h / correctedDist;
        float markerH = wallH; 
        float markerW = markerH * 0.65f;
        
        float horizon = h * 0.5f + kickOffset();
        float sx = w * 0.5f + (diff / (FOV * 0.5f)) * (w * 0.5f);

        float intensity = (float) Math.pow(Math.max(0, 1.0f - (dist / 25.0f)), 2.5f); 
        if (intensity <= 0.01f) return;

        p.setAntiAlias(true);
        
        // Portal Surface (Flat white on the wall)
        tmp.set(sx - markerW * 0.5f, horizon - markerH * 0.5f, sx + markerW * 0.5f, horizon + markerH * 0.5f);
        p.setStyle(Paint.Style.FILL);
        p.setColor(Color.argb((int)(180 * intensity), 255, 255, 255));
        c.drawRect(tmp, p);

        // Subtle edge neon
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(sp(3f) / (correctedDist * 0.4f + 1f));
        p.setColor(Color.argb((int)(220 * intensity), 142, 219, 255));
        c.drawRect(tmp, p);

        // Very tight bloom
        p.setStyle(Paint.Style.FILL);
        p.setColor(Color.argb((int)(80 * intensity), 200, 230, 255));
        float bloom = markerW * 0.04f;
        tmp.inset(-bloom, -bloom);
        c.drawRect(tmp, p);

        if (dist < 1.4f) {
            float wash = 1.0f - Math.max(0, (dist - 0.2f) / 1.2f);
            p.setColor(Color.argb((int)(wash * wash * 255), 255, 255, 255));
            c.drawRect(0, 0, getWidth(), getHeight(), p);
        }

        p.setStyle(Paint.Style.FILL);
    }

    private Hit castExtended(float a, float maxDist) {
        float dx = (float) Math.cos(a);
        float dy = (float) Math.sin(a);
        float dist = 0;
        char ch = ' ';
        boolean side = false;
        float wallX = 0;
        while (dist < maxDist) {
            float x = px + dx * dist;
            float y = py + dy * dist;
            ch = level.at((int) x, (int) y);
            if (level.isSolidForRay(ch)) {
                float fx = x - (float) Math.floor(x);
                float fy = y - (float) Math.floor(y);
                if (Math.min(fx, 1 - fx) < Math.min(fy, 1 - fy)) {
                    side = true;
                    wallX = fx;
                } else {
                    side = false;
                    wallX = fy;
                }
                break;
            }
            dist += 0.05f;
        }
        extendedHit.set(dist, ch, side, wallX);
        return extendedHit;
    }

    private float kickOffset() {
        return (float) Math.sin(fadePulse * 5f) * cameraKick * 8f;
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
        c.drawText(level.code + "  " + levelName(levelIndex), 26, 36, p);

        long elapsed = (System.currentTimeMillis() - levelStartMs) / 1000;
        String timeStr = (elapsed / 60) + ":" + ((elapsed % 60) < 10 ? "0" : "") + (elapsed % 60);
        p.setTextAlign(Paint.Align.RIGHT);
        c.drawText(timeStr, w - dp(26f), 36, p);

        RectF menu = gameMenuRect();
        p.setColor(Color.argb(140, 8, 13, 18));
        c.drawRoundRect(menu, 6, 6, p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(2);
        p.setColor(Color.argb(180, 142, 219, 255));
        c.drawRoundRect(menu, 6, 6, p);
        p.setStyle(Paint.Style.FILL);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(12));
        p.setColor(Color.rgb(230, 245, 255));
        c.drawText(text("MENÜ", "MENU"), menu.centerX(), menu.centerY() + sp(5), p);
        drawRewardHudButtons(c, w, h);
    }

    private void drawRewardHudButtons(Canvas c, int w, int h) {
        float top = dp(58f);
        float size = dp(42f);
        drawHudIcon(c, w - dp(112f), top, size, "◉", Color.rgb(142, 219, 255));
        drawHudIcon(c, w - dp(166f), top, size, "⚓" + bonusAnchors, Color.rgb(255, 218, 92));
    }

    private void drawHudIcon(Canvas c, float x, float y, float size, String label, int color) {
        tmp.set(x, y, x + size, y + size);
        p.setColor(Color.argb(145, 8, 13, 18));
        c.drawRoundRect(tmp, dp(8), dp(8), p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(dp(2));
        p.setColor(color);
        c.drawRoundRect(tmp, dp(8), dp(8), p);
        p.setStyle(Paint.Style.FILL);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(14));
        p.setColor(Color.rgb(230, 245, 255));
        c.drawText(label, tmp.centerX(), tmp.centerY() + dp(5), p);
    }

    private void drawPauseMenu(Canvas c, int w, int h) {
        p.setStyle(Paint.Style.FILL);
        p.setColor(Color.argb(185, 0, 0, 0));
        c.drawRect(0, 0, w, h, p);

        RectF panel = pausePanelRect();
        p.setColor(Color.argb(235, 8, 13, 18));
        c.drawRoundRect(panel, 10f, 10f, p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(2.5f);
        p.setColor(Color.rgb(142, 219, 255));
        c.drawRoundRect(panel, 10f, 10f, p);
        p.setStyle(Paint.Style.FILL);

        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(sp(22));
        p.setColor(Color.WHITE);
        c.drawText(text("Oyun Menüsü", "Game Menu"), panel.left + 28f, panel.top + 46f, p);

        RectF close = pauseCloseRect();
        drawRectButton(c, close, "×", Color.rgb(255, 120, 120), sp(22));

        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(sp(16));
        p.setColor(Color.WHITE);
        c.drawText(text("Efekt sesi: ", "SFX volume: ") + percent(sound ? soundVolume : 0f), panel.left + 34f, pauseSoundLabelY(), p);
        drawPauseVolumeControl(c, pauseSoundBarY(), sound ? soundVolume : 0f, ZoneTheme.MECHANICAL.accentColor);

        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(sp(16));
        p.setColor(Color.WHITE);
        c.drawText(text("Müzik sesi: ", "Music volume: ") + percent(music ? musicVolume : 0f), panel.left + 34f, pauseMusicLabelY(), p);
        drawPauseVolumeControl(c, pauseMusicBarY(), music ? musicVolume : 0f, ZoneTheme.AWAKENING.accentColor);

        drawRectButton(c, pauseResumeRect(), text("Devam Et", "Resume"), Color.rgb(142, 219, 255), sp(16));
        drawRectButton(c, pauseMainMenuRect(), text("Ana Menü", "Main Menu"), Color.rgb(255, 218, 92), sp(16));
    }

    private void drawPauseVolumeControl(Canvas c, float y, float value, int color) {
        float button = pauseVolumeButtonSize();
        drawTinyButton(c, pauseMinusX(), y - button * 0.5f + 4f, button, "-", color);
        drawTinyButton(c, pausePlusX(), y - button * 0.5f + 4f, button, "+", color);
        tmp.set(pauseBarX(), y, pauseBarX() + pauseBarWidth(), y + 8f);
        p.setStyle(Paint.Style.FILL);
        p.setColor(Color.argb(80, 120, 135, 150));
        c.drawRoundRect(tmp, 4f, 4f, p);
        tmp.set(pauseBarX(), y, pauseBarX() + pauseBarWidth() * clamp01(value), y + 8f);
        p.setColor(color);
        c.drawRoundRect(tmp, 4f, 4f, p);
        p.setColor(Color.rgb(235, 248, 255));
        c.drawCircle(pauseBarX() + pauseBarWidth() * clamp01(value), y + 4f, 8f, p);
    }

    private void drawRectButton(Canvas c, RectF r, String label, int color, float textSize) {
        p.setStyle(Paint.Style.FILL);
        p.setColor(Color.argb(150, 8, 13, 18));
        c.drawRoundRect(r, 8f, 8f, p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(2f);
        p.setColor(color);
        c.drawRoundRect(r, 8f, 8f, p);
        p.setStyle(Paint.Style.FILL);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(textSize);
        p.setColor(Color.rgb(235, 248, 255));
        c.drawText(label, r.centerX(), r.centerY() + textSize * 0.34f, p);
    }

    private void drawMiniMap(Canvas c, int w, int h) {
        if (miniMapOverlay == null) {
            miniMapOverlay = new MiniMapOverlay(trace, level, px, py, angle);
        } else {
            miniMapOverlay.update(trace, level, px, py, angle);
        }
        miniMapOverlay.setExpanded(miniMapExpanded);
        miniMapOverlay.setDistortion(distortionForZone());
        miniMapOverlay.draw(c, w, h);
    }

    private MiniMapOverlay.DistortionType distortionForZone() {
        if (level == null) return MiniMapOverlay.DistortionType.NONE;
        if (areaDistortion != MiniMapOverlay.DistortionType.NONE) return areaDistortion;
        String note = level.mechanicNote == null ? "" : level.mechanicNote.toLowerCase();
        if (note.contains("donar") || note.contains("donmus")) return MiniMapOverlay.DistortionType.FREEZE;
        if (note.contains("kaybolur") || note.contains("parazit")) return MiniMapOverlay.DistortionType.BREAK;
        if (level.zone == 4) return MiniMapOverlay.DistortionType.SHAKE;
        if (level.zone == 5) return MiniMapOverlay.DistortionType.FADE;
        if (level.zone >= 6) return MiniMapOverlay.DistortionType.BREAK;
        return MiniMapOverlay.DistortionType.NONE;
    }

    private void drawControls(Canvas c, int w, int h) {
        float by = controlButtonY();
        float bw = controlButtonWidth();
        float bh = controlButtonHeight();
        controlButton(c, controlButtonX(0), by, bw, bh, text("GERİ", "BACK"));
        controlButton(c, controlButtonX(1), by, bw, bh, text("SOLA DÖN", "TURN L"));
        controlButton(c, controlButtonX(2), by, bw, bh, "180");
        controlButton(c, controlButtonX(3), by, bw, bh, text("SAĞA DÖN", "TURN R"));
        controlButton(c, controlButtonX(4), by, bw, bh, text("İLERİ", "FORWARD"));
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
            c.drawText(open >= 3 ? text("KAVŞAK", "JUNCTION") : text("DÖNÜŞ NOKTASI", "TURN POINT"), cx, cy - 72f, p);
        }

        hintChip(c, cx, cy - 42f, "ILERI", forward);
        hintChip(c, cx - 112f, cy + 6f, "SOL", left);
        hintChip(c, cx + 112f, cy + 6f, "SAG", right);
        if (back && open >= 3) hintChip(c, cx, cy + 54f, "GERI", true);
    }

    private void hintChip(Canvas c, float cx, float cy, String text, boolean active) {
        if (!active) return;
        float w = dp(92f);
        float h = dp(32f);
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
        long now = System.currentTimeMillis();
        if (menuEnterTimeMs == 0) menuEnterTimeMs = now;
        menuPulse += 0.016f;
        menuRingRotation += 0.003f;
        int w = getWidth();
        int h = getHeight();
        float cx = w * 0.5f;
        float cy = h * 0.28f;
        float baseRadius = Math.min(w, h) * 0.18f;

        drawMenuBackground(c, w, h, now);
        p.setShader(null);
        p.setStyle(Paint.Style.FILL);
        p.setAlpha(255);

        for (int i = 0; i < 6; i++) {
            ZoneTheme theme = ZoneTheme.values()[i];
            float radius = baseRadius * (0.4f + i * 0.15f);
            float alpha = 0.3f + 0.7f * (float) Math.sin(menuPulse * 0.7f + i * 1.2f);
            boolean zoneOpen = true; // Debug: Tüm bölümler açık
            p.setColor(zoneOpen
                    ? Color.argb((int) (alpha * 255), Color.red(theme.accentColor), Color.green(theme.accentColor), Color.blue(theme.accentColor))
                    : Color.argb((int) (alpha * 60), 80, 85, 90));
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(zoneOpen ? 3f : 1.5f);
            float startAngle = menuRingRotation + i * (float) (Math.PI / 3);
            float sweep = zoneOpen ? (float) (Math.PI * 1.8f) : (float) (Math.PI * 0.8f);
            c.drawArc(cx - radius, cy - radius, cx + radius, cy + radius,
                    (float) Math.toDegrees(startAngle), (float) Math.toDegrees(sweep), false, p);
        }
        p.setStyle(Paint.Style.FILL);

        drawGlitchTitle(c, cx, cy, "İZ", now);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(16));
        p.setColor(Color.argb(180, 142, 219, 255));
        c.drawText(text("LABİRENTİN İÇİNDE", "INSIDE THE MAZE"), cx, cy + baseRadius * 0.6f + 24, p);

        int unlocked = prefs.getInt("unlocked", 1);
        float progressWidth = w * 0.4f;
        float progressX = cx - progressWidth * 0.5f;
        float progressY = cy + baseRadius * 0.6f + 36;
        tmp.set(progressX, progressY, progressX + progressWidth, progressY + 4);
        p.setColor(Color.argb(80, 40, 50, 60));
        c.drawRoundRect(tmp, 2, 2, p);
        float fillWidth = progressWidth * (unlocked / 48f);
        p.setColor(ZoneTheme.values()[Math.min(5, Math.max(0, (unlocked - 1) / 8))].accentColor);
        tmp.set(progressX, progressY, progressX + fillWidth, progressY + 4);
        c.drawRoundRect(tmp, 2, 2, p);
        p.setTextSize(sp(11));
        p.setColor(Color.argb(160, 200, 210, 220));
        c.drawText(unlocked + "/48", cx, progressY + 18, p);

        String[] labels = {
                text("DEVAM ET", "CONTINUE"),
                text("BÖLÜM SEÇİMİ", "LEVEL SELECT"),
                text("ARŞİV", "ARCHIVE"),
                text("AYARLAR", "SETTINGS")
        };
        boolean[] enabled = {
                unlocked > 0,
                true,
                completedMain,
                true
        };
        float bannerSafeBottom = menuBannerSafeBottom();
        float separatorY = menuSeparatorY();
        float btnHeight = menuButtonHeight();
        float btnSpacing = menuButtonSpacing();
        float btnX = menuButtonX();
        float btnWidth = menuButtonWidth();
        float btnYStart = menuButtonYStart();
        for (int i = 0; i < 4; i++) {
            float btnY = btnYStart + i * btnSpacing;
            boolean active = enabled[i];
            boolean hovered = menuSelectedRow == i;
            ZoneTheme btnTheme = ZoneTheme.fromLevelIndex(Math.max(0, prefs.getInt("last_level", 0)));
            int accent = active ? btnTheme.accentColor : Color.rgb(80, 85, 90);
            if (active && (hovered || i == 0)) {
                float glowAlpha = 0.15f + 0.1f * (float) Math.sin(menuPulse * 2f + i);
                p.setColor(Color.argb((int) (glowAlpha * 255), Color.red(accent), Color.green(accent), Color.blue(accent)));
                c.drawRoundRect(btnX - 8, btnY - 8, btnX + btnWidth + 8, btnY + btnHeight + 8, 14, 14, p);
            }
            tmp.set(btnX, btnY, btnX + btnWidth, btnY + btnHeight);
            p.setColor(active ? Color.argb(hovered ? 200 : 160, 12, 22, 32) : Color.argb(100, 12, 14, 18));
            c.drawRoundRect(tmp, 10, 10, p);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(active ? 2.5f : 1.5f);
            int borderAlpha = active ? (int) (200 + 55 * Math.sin(menuPulse * 3f + i)) : 60;
            p.setColor(Color.argb(borderAlpha, Color.red(accent), Color.green(accent), Color.blue(accent)));
            c.drawRoundRect(tmp, 10, 10, p);
            p.setStyle(Paint.Style.FILL);
            drawMenuIcon(c, i, btnX + 20, btnY + btnHeight * 0.5f, active ? accent : Color.rgb(100, 105, 110));
            p.setTextAlign(Paint.Align.LEFT);
            p.setTextSize(sp(15));
            p.setColor(active ? Color.rgb(230, 245, 255) : Color.rgb(90, 95, 100));
            c.drawText(labels[i], btnX + 48, btnY + btnHeight * 0.5f + 6, p);
            if (i == 2 && !completedMain) {
                p.setTextSize(sp(10));
                p.setColor(Color.argb(120, 150, 160, 170));
                c.drawText(text("48. bölüm sonrası açılır", "Unlocks after level 48"), btnX + 48, btnY + btnHeight * 0.5f + 22, p);
            }
        }

        drawMenuMysteryHint(c, w, h, separatorY);
        drawMenuRewardButtons(c, w, h, bannerSafeBottom);
        drawGhostAndMessages(c, w, h);
        p.setColor(Color.rgb(80, 255, 140));
        p.setStrokeWidth(dp(1.5f));
        c.drawLine(0, separatorY, w, separatorY, p);
    }

    private void drawMenuMysteryHint(Canvas c, int w, int h, float separatorY) {
        String[][] hintPairs = {
                {"Yüzün kurtuluşa dönük, peki ya adımların?", "Your face is toward salvation, but what about your steps?"},
                {"Doğru rota, ilk nefeste gizli.", "The right path is hidden in the first breath."},
                {"Gözlerin zaten hedefte...", "Your eyes are already on the target..."},
                {"İlk bakış, son adımdır.", "The first look is the last step."},
                {"Labirent seni izliyor ve çıkışı gösteriyor.", "The maze watches you and shows the exit."},
                {"Karanlık seni doğru yöne fırlattı.", "The darkness threw you in the right direction."},
                {"İz bıraktığın her yer, aslında bir hafıza.", "Every place you leave a trace is actually a memory."},
                {"Duvarlar sadece zihninde yükselir.", "Walls only rise in your mind."}
        };

        if (hintCycleStartMs == 0) hintCycleStartMs = System.currentTimeMillis();
        long total = System.currentTimeMillis() - hintCycleStartMs;
        long cycleTime = 9000L; // Toplam döngü süresi
        long cycle = total / cycleTime;
        
        if (cycle != hintCycleNumber) {
            hintCycleNumber = cycle;
            hintTextIndex = (int) (new java.util.Random(cycle).nextInt(hintPairs.length));
        }

        long elapsed = total % cycleTime;
        if (elapsed > 7500L) return; // Döngü sonundaki boşluk

        float progress = elapsed / 7500f;
        float alpha = progress < 0.2f ? progress / 0.2f : (progress < 0.8f ? 1f : 1f - (progress - 0.8f) / 0.2f);
        
        String fullHint = language == Language.TR ? hintPairs[hintTextIndex][0] : hintPairs[hintTextIndex][1];
        
        // Gizemli "Decoding" efekti: İlk %20'lik kısımda karakterler rastgele değişir
        String displayHint = fullHint;
        if (progress < 0.15f) {
            hintBuilder.setLength(0);
            for (int i = 0; i < fullHint.length(); i++) {
                if (fullHint.charAt(i) == ' ') hintBuilder.append(' ');
                else hintBuilder.append((char) ('!' + random.nextInt(60)));
            }
            displayHint = hintBuilder.toString();
        }

        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(14.5f));
        p.setFakeBoldText(false);
        
        // Ana Metin Parlaması
        p.setColor(Color.argb((int) (alpha * 40), 140, 255, 200));
        c.drawText(displayHint, w * 0.5f + (float)Math.sin(total*0.01f)*1.5f, separatorY - dp(24), p);
        
        // Ana Metin
        p.setColor(Color.argb((int) (alpha * 200), 180, 255, 210));
        c.drawText(displayHint, w * 0.5f, separatorY - dp(24), p);
        
        // Nadir Glitch Çizgisi
        if (new java.util.Random().nextFloat() > 0.98f && alpha > 0.5f) {
            p.setColor(Color.argb(100, 0, 210, 255));
            float gx = w * 0.5f + (new java.util.Random().nextFloat() - 0.5f) * 200;
            c.drawRect(gx - 50, separatorY - dp(28), gx + 50, separatorY - dp(26), p);
        }
    }

    private void drawMenuRewardButtons(Canvas c, int w, int h, float bannerSafeBottom) {
        float rewardBoxW = menuRewardBoxW();
        float rewardBoxH = menuRewardBoxH();
        float rewardX = menuRewardX();
        float supportY = menuSupportY();
        drawSmallReward(c, rewardX + rewardBoxW / 2f, supportY + rewardBoxH / 2f,
                text("Destek Ol", "Support"), "☕", rewardBoxW, rewardBoxH);
        float anchorY = menuAnchorY();
        drawSmallReward(c, rewardX + rewardBoxW / 2f, anchorY + rewardBoxH / 2f,
                text("Ücretsiz Çapa", "Free Anchor"), "▶", rewardBoxW, rewardBoxH);
    }

    private void drawSmallReward(Canvas c, float cx, float cy, String label, String icon, float boxW, float boxH) {
        tmp.set(cx - boxW * 0.5f, cy - boxH * 0.5f, cx + boxW * 0.5f, cy + boxH * 0.5f);
        p.setColor(Color.argb(145, 8, 13, 18));
        c.drawRoundRect(tmp, dp(8), dp(8), p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(dp(2));
        p.setColor(Color.argb(220, 255, 218, 92));
        c.drawRoundRect(tmp, dp(8), dp(8), p);
        p.setStyle(Paint.Style.FILL);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(18));
        p.setColor(Color.rgb(255, 218, 92));
        c.drawText(icon, cx, cy - 5f, p);
        p.setTextSize(sp(11));
        p.setColor(Color.rgb(230, 245, 255));
        c.drawText(label, cx, cy + 17f, p);
    }

    private void drawMenuBackground(Canvas c, int w, int h, long now) {
        p.setStyle(Paint.Style.FILL);
        p.setAlpha(255);
        ensureShaders(w, h);
        p.setShader(menuGradient);
        c.drawRect(0, 0, w, h, p);
        p.setShader(null);
        p.setColor(Color.argb(35, 142, 219, 255));
        for (int i = 0; i < 16; i++) {
            float x1 = w * 0.5f;
            float y1 = h * 0.30f;
            float x2 = (i / 15f) * w;
            c.drawLine(x1, y1, x2, h, p);
        }
        for (int i = 0; i < 24; i++) {
            float sx = (i * 137.5f) % w;
            float sy = (i * 89.3f) % h;
            float twinkle = 0.3f + 0.7f * (float) Math.sin(now * 0.001f + i * 0.5f);
            float size = 1.5f + (float) Math.sin(i * 2.3f);
            p.setColor(Color.argb((int) (40 * twinkle), 142, 219, 255));
            c.drawCircle(sx, sy, size, p);
        }
        p.setColor(Color.argb(12, 40, 60, 80));
        for (int i = 0; i < 6; i++) {
            float y = h * 0.15f + i * h * 0.14f;
            c.drawLine(w * 0.1f, y, w * 0.9f, y + (float) (Math.sin(i) * 30), p);
        }
    }

    private void drawGlitchTitle(Canvas c, float cx, float cy, String text, long now) {
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(64));
        boolean glitchActive = (now % 3000) < 150;
        float seed = (now % 97) / 97f;
        float offsetX = glitchActive ? seed * 4f - 2f : 0f;
        float offsetY = glitchActive ? seed * 2f - 1f : 0f;
        p.setColor(Color.argb(60, 255, 80, 80));
        c.drawText(text, cx + offsetX + 3, cy + offsetY + 3, p);
        p.setColor(Color.rgb(230, 245, 255));
        c.drawText(text, cx + offsetX, cy + offsetY, p);
        if (glitchActive) {
            p.setColor(now < goldGlitchUntilMs ? Color.argb(150, 255, 218, 92) : Color.argb(120, 142, 219, 255));
            float lineY = cy - 20 + seed * 40;
            c.drawLine(cx - 40, lineY, cx + 40, lineY + seed * 6f - 3f, p);
        }
    }

    private void drawMenuIcon(Canvas c, int index, float x, float y, int color) {
        p.setColor(color);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(2);
        switch (index) {
            case 0:
                tmpPath.reset();
                tmpPath.moveTo(x - 6, y - 8);
                tmpPath.lineTo(x + 8, y);
                tmpPath.lineTo(x - 6, y + 8);
                tmpPath.close();
                c.drawPath(tmpPath, p);
                break;
            case 1:
                for (int row = 0; row < 2; row++) {
                    for (int col = 0; col < 3; col++) {
                        tmp.set(x - 8 + col * 6, y - 6 + row * 6, x - 4 + col * 6, y - 2 + row * 6);
                        c.drawRect(tmp, p);
                    }
                }
                break;
            case 2:
                c.drawRect(x - 7, y - 7, x + 7, y + 5, p);
                p.setStyle(Paint.Style.FILL);
                p.setColor(Color.argb(60, Color.red(color), Color.green(color), Color.blue(color)));
                c.drawRect(x - 3, y - 9, x + 3, y - 7, p);
                break;
            case 3:
                c.drawCircle(x, y, 7, p);
                p.setStyle(Paint.Style.FILL);
                p.setColor(Color.rgb(5, 7, 10));
                c.drawCircle(x, y, 3, p);
                break;
        }
        p.setStyle(Paint.Style.FILL);
    }

    private void drawLevels(Canvas c) {
        background(c);
        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(sp(24));
        p.setColor(Color.WHITE);
        c.drawText(text("Ana Kayıt: 48 Bölüm", "Main Record: 48 Levels"), 32, 48, p);
        int unlocked = prefs.getInt("unlocked", 1);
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
            c.drawText(levelName(i), tmp.centerX(), tmp.centerY() + 17, p);
            if (open && prefs.contains("best_" + i)) {
                p.setTextSize(sp(13));
                p.setColor(Color.rgb(255, 218, 92));
                c.drawText("★", tmp.right - 16, tmp.top + 18, p);
            } else if (!open) {
                p.setTextSize(sp(13));
                p.setColor(Color.rgb(120, 125, 130));
                c.drawText("🔒", tmp.right - 16, tmp.top + 18, p);
            }
        }
        drawLevelsBackButton(c);
    }

    private void drawLevelsBackButton(Canvas c) {
        drawRectButton(c, levelsBackRect(), text("Geri", "Back"), Color.rgb(142, 219, 255), sp(15));
    }

    private void drawArchive(Canvas c) {
        background(c);
        int w = getWidth(), h = getHeight();
        p.setTextAlign(Paint.Align.LEFT);
        p.setFakeBoldText(true);
        p.setColor(Color.rgb(80, 255, 140)); // Phosphor Green
        p.setTextSize(sp(28));
        c.drawText(text("ARŞİV TERMİNALİ", "ARCHIVE TERMINAL"), 48, 70, p);
        p.setFakeBoldText(false);
        
        // Header line
        p.setStrokeWidth(dp(2));
        c.drawLine(48, 85, w - 48, 85, p);

        int unlocked = prefs.getInt("unlocked", 1);
        p.setTextSize(sp(16));
        p.setColor(Color.WHITE);
        c.drawText(text("DURUM: ", "STATUS: ") + (unlocked >= TOTAL_LEVELS ? text("TAMAMLANDI", "COMPLETED") : text("AKTİF", "ACTIVE")), 52, 125, p);
        c.drawText(text("KAYITLAR: ", "RECORDS: ") + Math.min(TOTAL_LEVELS, unlocked - 1) + "/48", 52, 155, p);

        // Simulated log entries
        float logY = 210;
        p.setTextSize(sp(13));
        p.setColor(Color.argb(180, 200, 255, 220));
        
        drawLogEntry(c, 0, unlocked > 0, 210, text("> Sistem başlatıldı. Çekirdek erişimi kısıtlı.", "> System initialized. Core access restricted."));
        drawLogEntry(c, 1, unlocked > 0, 245, text("> İZ protokolü devreye alındı.", "> TRACE protocol engaged."));
        drawLogEntry(c, 2, unlocked > 8, 280, text("> 1. Bölge verileri senkronize edildi.", "> Zone 1 data synchronized."));
        drawLogEntry(c, 3, unlocked > 16, 315, text("> Basınç odası sızıntısı algılandı.", "> Pressure room leak detected."));
        drawLogEntry(c, 4, unlocked > 32, 350, text("> Hayalet sinyaller arşive eklendi.", "> Ghost signals added to archive."));
        drawLogEntry(c, 5, unlocked >= 48, 385, text("> MERKEZ KAÇIŞI DOĞRULANDI.", "> CENTER ESCAPE CONFIRMED."));

        // Decorative terminal elements
        p.setColor(Color.argb(30, 80, 255, 140));
        for (int i = 0; i < h; i += (int)dp(4)) {
            c.drawLine(0, i, w, i, p);
        }

        drawRectButton(c, levelsBackRect(), text("Geri", "Back"), Color.rgb(142, 219, 255), sp(15));
    }

    private void drawLogEntry(Canvas c, int i, boolean open, float y, String msg) {
        if (!open) {
            p.setColor(Color.argb(80, 150, 150, 150));
            c.drawText("> [LOCKED]", 60, y, p);
        } else {
            p.setColor(Color.argb(180, 200, 255, 220));
            c.drawText(msg, 60, y, p);
        }
    }

    private void drawSettings(Canvas c) {
        background(c);
        int w = getWidth(), h = getHeight();
        p.setTextAlign(Paint.Align.LEFT);
        p.setFakeBoldText(true);
        p.setColor(Color.rgb(142, 219, 255));
        p.setTextSize(settingsTitleSize());
        float margin = settingsContentLeft();
        c.drawText(text("SİSTEM YAPILANDIRMASI", "SYSTEM CONFIGURATION"), margin, h * 0.08f, p);
        p.setFakeBoldText(false);
        
        // Header line
        p.setStrokeWidth(dp(2));
        c.drawLine(margin, h * 0.1f, w - margin, h * 0.1f, p);

        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(settingsLabelSize());
        float labelX = settingsLabelX();
        drawOptionSelector(c, labelX, settingsMotionY(), text("Hareket Filtresi", "Motion Filter"),
                lowMotion ? text("AÇIK", "ON") : text("KAPALI", "OFF"),
                ZoneTheme.AWAKENING.accentColor);
        drawOptionSelector(c, labelX, settingsHapticY(), text("Dokunsal Geri Bildirim", "Haptic Feedback"), 
                haptic ? text("AKTİF", "ACTIVE") : text("DEVRE DIŞI", "DISABLED"), ZoneTheme.AWAKENING.accentColor);
        
        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(settingsLabelSize());
        p.setColor(Color.WHITE);
        c.drawText(text("Ses Efektleri: ", "Audio FX: ") + percent(sound ? soundVolume : 0f), labelX, settingsSoundLabelY(), p);
        drawVolumeControl(c, settingsSoundBarY(), sound ? soundVolume : 0f, ZoneTheme.MECHANICAL.accentColor);
        
        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(settingsLabelSize());
        p.setColor(Color.WHITE);
        c.drawText(text("Merkez Müziği: ", "Center Music: ") + percent(music ? musicVolume : 0f), labelX, settingsMusicLabelY(), p);
        drawVolumeControl(c, settingsMusicBarY(), music ? musicVolume : 0f, ZoneTheme.AWAKENING.accentColor);
        
        drawOptionSelector(c, labelX, settingsLanguageY(), text("Arayüz Dili", "Interface Lang"), language == Language.TR ? "TR" : "EN", ZoneTheme.PRESSURE.accentColor);

        drawSettingsBackButton(c);
    }

    private void drawVolumeControl(Canvas c, float y, float value, int color) {
        p.setStyle(Paint.Style.FILL);
        float minusX = settingsMinusX();
        float barX = settingsBarX();
        float barW = settingsBarWidth();
        float plusX = settingsPlusX();
        float button = settingsControlSize();
        float buttonY = y + dp(4) - button * 0.5f;
        drawTinyButton(c, minusX, buttonY, button, "-", color);
        drawTinyButton(c, plusX, buttonY, button, "+", color);
        tmp.set(barX, y, barX + barW, y + dp(8f));
        p.setStyle(Paint.Style.FILL);
        p.setColor(Color.argb(70, 120, 135, 150));
        c.drawRoundRect(tmp, dp(4), dp(4), p);
        tmp.set(barX, y, barX + barW * clamp01(value), y + dp(8f));
        p.setColor(color);
        c.drawRoundRect(tmp, dp(4), dp(4), p);
        float thumbX = barX + barW * clamp01(value);
        p.setColor(Color.rgb(235, 248, 255));
        c.drawCircle(thumbX, y + dp(4), dp(8), p);
    }

    private void drawOptionSelector(Canvas c, float x, float y, String label, String value, int color) {
        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(settingsLabelSize());
        p.setColor(Color.WHITE);
        c.drawText(label + ": ", x, y, p);
        float button = settingsControlSize();
        float leftX = settingsOptionLeftX();
        float valueX = settingsOptionValueX();
        float valueW = settingsOptionValueW();
        float rightX = settingsOptionRightX();
        float buttonY = y - button * 0.5f - dp(2);
        drawTinyButton(c, leftX, buttonY, button, "<", color);
        tmp.set(valueX, buttonY, valueX + valueW, buttonY + button);
        p.setColor(Color.argb(130, 8, 13, 18));
        c.drawRoundRect(tmp, dp(7), dp(7), p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(dp(2));
        p.setColor(color);
        c.drawRoundRect(tmp, dp(7), dp(7), p);
        p.setStyle(Paint.Style.FILL);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(settingsValueSize());
        p.setColor(Color.rgb(230, 245, 255));
        c.drawText(value, tmp.centerX(), tmp.centerY() + dp(5), p);
        drawTinyButton(c, rightX, buttonY, button, ">", color);
    }

    private void drawTinyButton(Canvas c, float x, float y, float size, String label, int color) {
        tmp.set(x, y, x + size, y + size);
        p.setStyle(Paint.Style.FILL);
        p.setColor(Color.argb(145, 8, 13, 18));
        c.drawRoundRect(tmp, 7f, 7f, p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(2f);
        p.setColor(color);
        c.drawRoundRect(tmp, 7f, 7f, p);
        p.setStyle(Paint.Style.FILL);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(settingsValueSize());
        p.setColor(Color.rgb(230, 245, 255));
        c.drawText(label, tmp.centerX(), tmp.centerY() + dp(5), p);
    }

    private void drawSettingsBackButton(Canvas c) {
        RectF back = settingsBackRect();
        p.setStyle(Paint.Style.FILL);
        p.setColor(Color.argb(150, 8, 13, 18));
        c.drawRoundRect(back, dp(8), dp(8), p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(dp(2));
        p.setColor(Color.rgb(142, 219, 255));
        c.drawRoundRect(back, dp(8), dp(8), p);
        p.setStyle(Paint.Style.FILL);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(15));
        p.setColor(Color.rgb(230, 245, 255));
        c.drawText(text("Geri", "Back"), back.centerX(), back.centerY() + dp(5), p);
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
        c.drawText(level.code + text(" tamamlandı", " complete"), w / 2f, h * 0.28f, p);
        p.setTextSize(sp(15));
        c.drawText(text("Süre: ", "Time: ") + finalTimeSec + text(" sn", " sec"), w / 2f, h * 0.39f, p);
        c.drawText(text("Dönüş sayısı: ", "Turns: ") + turnCount + text("   Çarpma: ", "   Bumps: ") + bumps, w / 2f, h * 0.50f, p);
        c.drawText(text("[Devam]     [Tekrar Oyna]     [Bölümler]", "[Continue]     [Replay]     [Levels]"), w / 2f, h * 0.70f, p);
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
        c.drawText(text("Rota doğrulandı", "Route confirmed"), w / 2f, y - 18, p);
    }

    private void background(Canvas c) {
        int w = getWidth();
        int h = getHeight();
        ensureShaders(w, h);
        p.setShader(pageGradient);
        c.drawRect(0, 0, w, h, p);
        p.setShader(null);
        p.setColor(Color.argb(28, 142, 219, 255));
        for (int i = 0; i < 12; i++) {
            c.drawLine(i * w / 11f, 0, w - i * w / 12f, h, p);
        }
    }

    private void footer(Canvas c, String text) {
        p.setTextAlign(Paint.Align.LEFT);
        p.setTextSize(sp(14));
        p.setColor(Color.rgb(142, 219, 255));
        c.drawText(text, 32, getHeight() - 26, p);
    }

    private void ping(int tone, int ms) {
        if (sound && soundVolume > 0f) soundManager.playTone(tone, ms);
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

    private String text(String tr, String en) {
        return language == Language.EN ? en : tr;
    }

    private String onOff(boolean value) {
        return value ? text("açık", "on") : text("kapalı", "off");
    }

    private String percent(float value) {
        return Math.round(Math.max(0f, Math.min(1f, value)) * 100f) + "%";
    }

    private String levelName(int index) {
        return LevelFactory.displayName(index, language == Language.EN);
    }

    private float adjustVolume(float current, float x) {
        float step = x < getWidth() * 0.5f ? -0.10f : 0.10f;
        return Math.max(0f, Math.min(1f, current + step));
    }

    private void handleSettingsDown(float x, float y) {
        if (isSettingsBack(x, y)) {
            setScreen(Screen.MENU);
            ping(SoundManager.TONE_MENU, 30);
            return;
        }
        if (isOptionButton(x, y, settingsMotionY())) {
            lowMotion = !lowMotion;
            ping(SoundManager.TONE_ACK, 30);
            return;
        }
        if (isOptionButton(x, y, settingsHapticY())) {
            haptic = !haptic;
            ping(SoundManager.TONE_ACK, 30);
            return;
        }
        if (handleVolumeTouch(1, x, y, settingsSoundBarY(), true)) return;
        if (handleVolumeTouch(2, x, y, settingsMusicBarY(), true)) return;
        if (isOptionButton(x, y, settingsLanguageY())) {
            language = language == Language.TR ? Language.EN : Language.TR;
            prefs.edit().putString("language", language == Language.EN ? "en" : "tr").apply();
            ping(SoundManager.TONE_ACK, 30);
            return;
        }
    }

    private void updateSettingsDrag(float x, float y) {
        if (activeVolumeSlider == 1) {
            setSoundVolume(volumeFromX(x));
        } else if (activeVolumeSlider == 2) {
            setMusicVolume(volumeFromX(x));
        } else if (isOnVolumeBar(x, y, settingsSoundBarY())) {
            activeVolumeSlider = 1;
            setSoundVolume(volumeFromX(x));
        } else if (isOnVolumeBar(x, y, settingsMusicBarY())) {
            activeVolumeSlider = 2;
            setMusicVolume(volumeFromX(x));
        }
    }

    private boolean handleVolumeTouch(int slider, float x, float y, float barY, boolean discrete) {
        float button = settingsControlSize();
        if (inside(x, y, settingsMinusX(), barY - button * 0.5f + dp(4), button, button)) {
            if (slider == 1) setSoundVolume(soundVolume - 0.10f);
            else setMusicVolume(musicVolume - 0.10f);
            ping(SoundManager.TONE_ACK, 30);
            return true;
        }
        if (inside(x, y, settingsPlusX(), barY - button * 0.5f + 4f, button, button)) {
            if (slider == 1) setSoundVolume(soundVolume + 0.10f);
            else setMusicVolume(musicVolume + 0.10f);
            ping(SoundManager.TONE_ACK, 30);
            return true;
        }
        if (isOnVolumeBar(x, y, barY)) {
            activeVolumeSlider = slider;
            if (slider == 1) setSoundVolume(volumeFromX(x));
            else setMusicVolume(volumeFromX(x));
            if (discrete) ping(SoundManager.TONE_ACK, 30);
            return true;
        }
        return false;
    }

    private void setSoundVolume(float value) {
        soundVolume = clamp01(value);
        sound = soundVolume > 0f;
        soundManager.setVolume(sound ? soundVolume : 0f);
    }

    private void setMusicVolume(float value) {
        musicVolume = clamp01(value);
        music = musicVolume > 0f;
        musicManager.setEnabled(music);
        musicManager.setVolume(music ? musicVolume : 0f);
        if (music) musicManager.start(0);
    }

    private float volumeFromX(float x) {
        return clamp01((x - settingsBarX()) / Math.max(1f, settingsBarWidth()));
    }

    private boolean isOnVolumeBar(float x, float y, float barY) {
        return x >= settingsBarX() && x <= settingsBarX() + settingsBarWidth()
                && y >= barY - dp(22) && y <= barY + dp(28);
    }

    private boolean isOptionButton(float x, float y, float centerY) {
        float size = settingsControlSize();
        float leftX = settingsOptionLeftX();
        float rightX = settingsOptionRightX();
        float top = centerY - size * 0.5f - dp(2);
        return inside(x, y, leftX, top, size, size) || inside(x, y, rightX, top, size, size);
    }

    private boolean isSettingsBack(float x, float y) {
        return inside(x, y, settingsBackX(), settingsBackY(), settingsBackW(), settingsBackH());
    }

    private RectF settingsBackRect() {
        settingsBackBounds.set(settingsBackX(), settingsBackY(), settingsBackX() + settingsBackW(), settingsBackY() + settingsBackH());
        return settingsBackBounds;
    }

    private float settingsBackX() {
        return settingsContentLeft();
    }

    private float settingsBackY() {
        return getHeight() - 68f;
    }

    private float settingsBackW() {
        return 110f;
    }

    private float settingsBackH() {
        return 42f;
    }

    private float settingsMinusX() {
        return settingsLabelX();
    }

    private float settingsBarX() {
        return settingsMinusX() + settingsControlSize() + 12f;
    }

    private float settingsBarWidth() {
        return Math.max(180f, Math.min(getWidth() * 0.30f, getWidth() * 0.48f - settingsBarX()));
    }

    private float settingsPlusX() {
        return settingsBarX() + settingsBarWidth() + 12f;
    }

    private float settingsControlSize() {
        return Math.max(38f, Math.min(48f, getHeight() * 0.052f));
    }

    private float settingsContentLeft() { return getWidth() * 0.05f; }
    private float settingsLabelX() { return settingsContentLeft() + 8f; }
    private float settingsTitleSize() { return Math.max(24f, Math.min(sp(28), getWidth() * 0.038f)); }
    private float settingsLabelSize() { return Math.max(18f, Math.min(sp(17), getWidth() * 0.020f)); }
    private float settingsValueSize() { return Math.max(15f, Math.min(sp(14), getWidth() * 0.017f)); }
    private float settingsOptionLeftX() { return getWidth() * 0.50f; }
    private float settingsOptionValueX() { return getWidth() * 0.60f; }
    private float settingsOptionValueW() { return Math.max(92f, getWidth() * 0.11f); }
    private float settingsOptionRightX() { return settingsOptionValueX() + settingsOptionValueW() + 20f; }

    private float menuBannerSafeBottom() {
        return getHeight() - dp(70f);
    }

    private float menuSeparatorY() {
        return menuBannerSafeBottom() - dp(8f);
    }

    private float menuButtonHeight() {
        return Math.max(42f, Math.min(56f, getHeight() * 0.058f));
    }

    private float menuButtonSpacing() {
        return menuButtonHeight() + 10f;
    }

    private float menuButtonX() {
        return getWidth() * 0.08f;
    }

    private float menuButtonWidth() {
        return getWidth() * 0.45f - menuButtonX();
    }

    private float menuButtonYStart() {
        return Math.max(getHeight() * 0.46f, menuSeparatorY() - 22f - (3f * menuButtonSpacing() + menuButtonHeight()));
    }

    private float menuRewardBoxW() {
        return Math.min(290f, getWidth() * 0.24f);
    }

    private float menuRewardBoxH() {
        return 50f;
    }

    private float menuRewardX() {
        return getWidth() * 0.70f;
    }

    private float menuSupportY() {
        return getHeight() * 0.66f - menuRewardBoxH() * 0.5f;
    }

    private float menuAnchorY() {
        return getHeight() * 0.56f - menuRewardBoxH() * 0.5f;
    }

    private RectF gameMenuRect() {
        tmp.set(26f, 52f, 126f, 90f);
        return tmp;
    }

    private RectF levelsBackRect() {
        settingsBackBounds.set(32f, getHeight() - 70f, 150f, getHeight() - 24f);
        return settingsBackBounds;
    }

    private RectF pausePanelRect() {
        float w = getWidth();
        float h = getHeight();
        float panelW = Math.min(w * 0.58f, 680f);
        float panelH = Math.min(h * 0.66f, 460f);
        float left = (w - panelW) * 0.5f;
        float top = (h - panelH) * 0.5f;
        settingsBackBounds.set(left, top, left + panelW, top + panelH);
        return settingsBackBounds;
    }

    private RectF pauseCloseRect() {
        RectF panel = pausePanelRect();
        tmp.set(panel.right - 58f, panel.top + 16f, panel.right - 18f, panel.top + 56f);
        return tmp;
    }

    private RectF pauseResumeRect() {
        RectF panel = pausePanelRect();
        float y = panel.bottom - 82f;
        tmp.set(panel.left + 34f, y, panel.left + panel.width() * 0.48f, y + 48f);
        return tmp;
    }

    private RectF pauseMainMenuRect() {
        RectF panel = pausePanelRect();
        float y = panel.bottom - 82f;
        tmp.set(panel.right - panel.width() * 0.48f, y, panel.right - 34f, y + 48f);
        return tmp;
    }

    private float pauseSoundLabelY() {
        return pausePanelRect().top + 106f;
    }

    private float pauseSoundBarY() {
        return pauseSoundLabelY() + 36f;
    }

    private float pauseMusicLabelY() {
        return pauseSoundBarY() + 78f;
    }

    private float pauseMusicBarY() {
        return pauseMusicLabelY() + 36f;
    }

    private float pauseVolumeButtonSize() {
        return 42f;
    }

    private float pauseMinusX() {
        return pausePanelRect().left + 34f;
    }

    private float pauseBarX() {
        return pausePanelRect().left + 96f;
    }

    private float pauseBarWidth() {
        return pausePanelRect().width() - 226f;
    }

    private float pausePlusX() {
        return pauseBarX() + pauseBarWidth() + 20f;
    }

    private float controlButtonGap() {
        return Math.max(10f, getWidth() * 0.007f);
    }

    private float controlButtonHeight() {
        return Math.max(54f, Math.min(82f, getHeight() * 0.12f));
    }

    private float controlButtonY() {
        return getHeight() - controlButtonHeight() - 18f;
    }

    private float controlButtonWidth() {
        return (getWidth() - controlButtonGap() * 6f) / 5f;
    }

    private float controlButtonX(int index) {
        float gap = controlButtonGap();
        return gap * (index + 1f) + controlButtonWidth() * index;
    }

    private float settingsMotionY() {
        return Math.max(118f, getHeight() * 0.17f);
    }

    private float settingsHapticY() {
        return settingsMotionY() + settingsRowGap();
    }

    private float settingsSoundLabelY() {
        return settingsMotionY() + settingsRowGap() * 2f;
    }

    private float settingsSoundBarY() {
        return settingsSoundLabelY() + 30f;
    }

    private float settingsMusicLabelY() {
        return settingsMotionY() + settingsRowGap() * 3f;
    }

    private float settingsMusicBarY() {
        return settingsMusicLabelY() + 30f;
    }

    private float settingsLanguageY() {
        return settingsMotionY() + settingsRowGap() * 4f;
    }

    private float settingsRowGap() {
        float available = Math.max(260f, settingsBackY() - 36f - settingsMotionY());
        return Math.max(58f, Math.min(78f, available / 4.2f));
    }

    private boolean inside(float x, float y, float left, float top, float width, float height) {
        return x >= left && x <= left + width && y >= top && y <= top + height;
    }

    private float clamp01(float value) {
        return Math.max(0f, Math.min(1f, value));
    }

    private void runCompleteAction() {
        if (pendingCompleteAction == 1) {
            startLevel(Math.min(TOTAL_LEVELS - 1, levelIndex + 1));
        } else if (pendingCompleteAction == 2) {
            startLevel(levelIndex);
        } else if (pendingCompleteAction == 3) {
            setScreen(Screen.LEVELS);
            ping(SoundManager.TONE_ACK, 40);
        }
        pendingCompleteAction = 0;
    }

    private boolean isMenuLeftReward(float x, float y) {
        return inside(x, y, menuRewardX(), menuAnchorY(), menuRewardBoxW(), menuRewardBoxH());
    }

    private boolean isMenuRightSupport(float x, float y) {
        return inside(x, y, menuRewardX(), menuSupportY(), menuRewardBoxW(), menuRewardBoxH());
    }

    private boolean isLevelsBack(float x, float y) {
        RectF r = levelsBackRect();
        return x >= r.left && x <= r.right && y >= r.top && y <= r.bottom;
    }

    private boolean isGameMenuButton(float x, float y) {
        RectF r = gameMenuRect();
        return x >= r.left && x <= r.right && y >= r.top && y <= r.bottom;
    }

    private void handlePauseDown(float x, float y) {
        if (rectContains(pauseCloseRect(), x, y) || rectContains(pauseResumeRect(), x, y)) {
            pauseMenuOpen = false;
            ping(SoundManager.TONE_MENU, 30);
            invalidate();
            return;
        }
        if (rectContains(pauseMainMenuRect(), x, y)) {
            pauseMenuOpen = false;
            setScreen(Screen.MENU);
            if (music) musicManager.start(0);
            else musicManager.stop();
            ping(SoundManager.TONE_MENU, 30);
            return;
        }
        if (handlePauseVolumeTouch(1, x, y, pauseSoundBarY(), true)) return;
        handlePauseVolumeTouch(2, x, y, pauseMusicBarY(), true);
    }

    private void updatePauseDrag(float x, float y) {
        if (activePauseVolumeSlider == 1) {
            setSoundVolume(pauseVolumeFromX(x));
        } else if (activePauseVolumeSlider == 2) {
            setMusicVolume(pauseVolumeFromX(x));
        } else if (isOnPauseVolumeBar(x, y, pauseSoundBarY())) {
            activePauseVolumeSlider = 1;
            setSoundVolume(pauseVolumeFromX(x));
        } else if (isOnPauseVolumeBar(x, y, pauseMusicBarY())) {
            activePauseVolumeSlider = 2;
            setMusicVolume(pauseVolumeFromX(x));
        }
    }

    private boolean handlePauseVolumeTouch(int slider, float x, float y, float barY, boolean discrete) {
        float button = pauseVolumeButtonSize();
        if (inside(x, y, pauseMinusX(), barY - button * 0.5f + 4f, button, button)) {
            if (slider == 1) setSoundVolume(soundVolume - 0.10f);
            else setMusicVolume(musicVolume - 0.10f);
            ping(SoundManager.TONE_ACK, 30);
            return true;
        }
        if (inside(x, y, pausePlusX(), barY - button * 0.5f + 4f, button, button)) {
            if (slider == 1) setSoundVolume(soundVolume + 0.10f);
            else setMusicVolume(musicVolume + 0.10f);
            ping(SoundManager.TONE_ACK, 30);
            return true;
        }
        if (isOnPauseVolumeBar(x, y, barY)) {
            activePauseVolumeSlider = slider;
            if (slider == 1) setSoundVolume(pauseVolumeFromX(x));
            else setMusicVolume(pauseVolumeFromX(x));
            if (discrete) ping(SoundManager.TONE_ACK, 30);
            return true;
        }
        return false;
    }

    private boolean isOnPauseVolumeBar(float x, float y, float barY) {
        return x >= pauseBarX() && x <= pauseBarX() + pauseBarWidth()
                && y >= barY - 22f && y <= barY + 28f;
    }

    private float pauseVolumeFromX(float x) {
        return clamp01((x - pauseBarX()) / Math.max(1f, pauseBarWidth()));
    }

    private boolean rectContains(RectF r, float x, float y) {
        return x >= r.left && x <= r.right && y >= r.top && y <= r.bottom;
    }

    private void addManualAnchor() {
        if (trace.isEmpty()) addTrace();
        int lastIdx = trace.size() - 1;
        trace.set(lastIdx, new TracePoint(px, py, true));
        floaters.add(new FloatingText(text("Çapa izi sabitlendi", "Anchor trace locked"), 1.4f));
        pulse(45);
    }

    private float sp(float v) {
        return v * getResources().getDisplayMetrics().scaledDensity;
    }

    private float dp(float v) {
        return v * getResources().getDisplayMetrics().density;
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        float x = e.getX(), y = e.getY();
        if (e.getActionMasked() == MotionEvent.ACTION_DOWN) return down(x, y, e.getPointerId(0));
        if (e.getActionMasked() == MotionEvent.ACTION_POINTER_DOWN) {
            int i = e.getActionIndex();
            return down(e.getX(i), e.getY(i), e.getPointerId(i));
        }
        if (e.getActionMasked() == MotionEvent.ACTION_MOVE && screen == Screen.SETTINGS) {
            updateSettingsDrag(x, y);
            return true;
        }
        if (e.getActionMasked() == MotionEvent.ACTION_MOVE && screen == Screen.PLAYING && pauseMenuOpen) {
            updatePauseDrag(x, y);
            return true;
        }
        if (e.getActionMasked() == MotionEvent.ACTION_MOVE && screen == Screen.MENU) {
            updateMenuHover(x, y);
            return true;
        }
        if (e.getActionMasked() == MotionEvent.ACTION_UP) {
            if (screen == Screen.MENU) menuSelectedRow = -1;
            activeVolumeSlider = 0;
            activePauseVolumeSlider = 0;
            return true;
        }
        if (e.getActionMasked() == MotionEvent.ACTION_CANCEL) {
            if (screen == Screen.MENU) menuSelectedRow = -1;
            activeVolumeSlider = 0;
            activePauseVolumeSlider = 0;
            return true;
        }
        return true;
    }

    private boolean down(float x, float y, int id) {
        if (System.currentTimeMillis() - lastScreenChangeMs < 250) return true;
        if (screen == Screen.MENU) {
            if (isMenuLeftReward(x, y)) {
                adsManager.showRewardedAnchor(() -> {
                    bonusAnchors += 2;
                    prefs.edit().putInt("bonus_anchors", bonusAnchors).apply();
                    floaters.add(new FloatingText(text("+2 Çapa Kazandın!", "+2 Anchors Gained!"), 1.6f));
                    ping(SoundManager.TONE_PROMPT, 100);
                    pulse(50);
                });
                return true;
            }
            if (isMenuRightSupport(x, y)) {
                adsManager.showRewardedSupport(() -> {
                    goldGlitchUntilMs = System.currentTimeMillis() + 30_000L;
                    floaters.add(new FloatingText(text("Desteğin için teşekkürler!", "Thank you for your support!"), 2.0f));
                    ping(SoundManager.TONE_SUCCESS, 120);
                });
                return true;
            }
            int row = updateMenuHover(x, y);
            if (row >= 0 && row <= 3) {
                boolean continueEnabled = prefs.getInt("unlocked", 1) > 0;
                if (row == 0 && continueEnabled) {
                    startLevel(Math.min(prefs.getInt("last_level", 0), Math.max(0, prefs.getInt("unlocked", 1) - 1)));
                } else if (row == 1) {
                    setScreen(Screen.LEVELS);
                    ping(SoundManager.TONE_ACK, 40);
                } else if (row == 2 && completedMain) {
                    setScreen(Screen.ARCHIVE);
                    ping(SoundManager.TONE_ACK, 40);
                } else if (row == 3) {
                    setScreen(Screen.SETTINGS);
                    ping(SoundManager.TONE_ACK, 40);
                }
                return true;
            }
        } else if (screen == Screen.LEVELS) {
            if (isLevelsBack(x, y)) {
                setScreen(Screen.MENU); 
                ping(SoundManager.TONE_MENU, 30);
                return true; 
            }
            int unlocked = prefs.getInt("unlocked", 1);
            int col = (int) ((x - 32) / ((getWidth() - 88) / 8f));
            int row = (int) ((y - 76) / ((getHeight() - 126) / 6f));
            int idx = row * 8 + col;
            if (idx >= 0 && idx < TOTAL_LEVELS) {
                if (idx < unlocked) {
                    startLevel(idx);
                } else {
                    ping(SoundManager.TONE_BREAK, 40);
                }
            }
            return true;
        } else if (screen == Screen.COMPLETE) {
            float w = getWidth();
            if (x < w * 0.38f) {
                pendingCompleteAction = 1;
                adsManager.showInterstitialAfterComplete(levelIndex, finalTimeSec, new Runnable() {
                    @Override public void run() { runCompleteAction(); }
                });
            } else if (x < w * 0.62f) {
                pendingCompleteAction = 2;
                runCompleteAction();
            } else {
                pendingCompleteAction = 3;
                runCompleteAction();
            }
            return true;
        } else if (screen == Screen.ARCHIVE || screen == Screen.SETTINGS) {
            if (screen == Screen.SETTINGS) {
                handleSettingsDown(x, y);
                return true;
            } else {
                setScreen(Screen.MENU);
                ping(SoundManager.TONE_MENU, 30);
                return true;
            }
        }
        else if (screen == Screen.PLAYING) {
            if (pauseMenuOpen) {
                handlePauseDown(x, y);
                return true;
            }
            if (x >= getWidth() - dp(112f) && x <= getWidth() - dp(70f) && y >= dp(58f) && y <= dp(100f)) {
                adsManager.showRewardedHint(new Runnable() {
                    @Override public void run() {
                        scanRevealUntilMs = System.currentTimeMillis() + 5000L;
                        floaters.add(new FloatingText(text("Harita 5 saniyeliğine açıldı", "Map revealed for 5 seconds"), 1.4f));
                    }
                });
                ping(SoundManager.TONE_PROMPT, 90);
                return true;
            }
            if (x >= getWidth() - dp(166f) && x <= getWidth() - dp(124f) && y >= dp(58f) && y <= dp(100f)) {
                if (bonusAnchors > 0) {
                    bonusAnchors--;
                    addManualAnchor();
                    prefs.edit().putInt("bonus_anchors", bonusAnchors).apply();
                    ping(SoundManager.TONE_PROMPT, 90);
                } else {
                    adsManager.showRewardedAnchor(new Runnable() {
                        @Override public void run() {
                            addManualAnchor();
                        }
                    });
                    ping(SoundManager.TONE_PROMPT, 90);
                }
                return true;
            }
            float mmSize = Math.min(getWidth(), getHeight()) * (miniMapExpanded ? 0.85f : 0.24f);
            float mmX = miniMapExpanded ? (getWidth() - mmSize) / 2f : getWidth() - mmSize - 26;
            float mmY = miniMapExpanded ? (getHeight() - mmSize) / 2f : 24;
            if (x >= mmX && x <= mmX + mmSize && y >= mmY && y <= mmY + mmSize) {
                miniMapExpanded = !miniMapExpanded;
                ping(SoundManager.TONE_BEEP2, 35);
                invalidate();
                return true;
            }

            if (isGameMenuButton(x, y)) {
                pauseMenuOpen = true;
                ping(SoundManager.TONE_MENU, 30);
                invalidate();
                return true;
            }
            float by = controlButtonY();
            float bh = controlButtonHeight();
            float bw = controlButtonWidth();
            if (y >= by && y <= by + bh) {
                if (x >= controlButtonX(0) && x <= controlButtonX(0) + bw) stepGrid(-1);
                else if (x >= controlButtonX(1) && x <= controlButtonX(1) + bw) turnGrid(-1);
                else if (x >= controlButtonX(2) && x <= controlButtonX(2) + bw) turnGrid(2);
                else if (x >= controlButtonX(3) && x <= controlButtonX(3) + bw) turnGrid(1);
                else if (x >= controlButtonX(4) && x <= controlButtonX(4) + bw) stepGrid(1);
            }
            return true;
        }
        return true;
    }

    private int updateMenuHover(float x, float y) {
        float btnHeight = menuButtonHeight();
        float btnSpacing = menuButtonSpacing();
        float btnYStart = menuButtonYStart();
        float minX = menuButtonX();
        float maxX = minX + menuButtonWidth();
        int prevRow = menuSelectedRow;
        menuSelectedRow = -1;
        for (int i = 0; i < 4; i++) {
            float btnY = btnYStart + i * btnSpacing;
            if (y > btnY && y < btnY + btnHeight && x > minX && x < maxX) {
                menuSelectedRow = i;
                if (menuSelectedRow != prevRow) {
                    ping(SoundManager.TONE_MENU, 25);
                }
                invalidate();
                return i;
            }
        }
        invalidate();
        return -1;
    }

    public static class TracePoint {
        final float x, y;
        final boolean anchor;
        TracePoint(float x, float y, boolean anchor) { this.x = x; this.y = y; this.anchor = anchor; }
    }

    private static class Hit {
        float dist;
        char ch;
        boolean side;
        float wallX;
        void set(float dist, char ch, boolean side, float wallX) {
            this.dist = dist;
            this.ch = ch;
            this.side = side;
            this.wallX = wallX;
        }
    }

    private static class FloatingText {
        final String text;
        float life;
        FloatingText(String text, float life) { this.text = text; this.life = life; }
    }
}
