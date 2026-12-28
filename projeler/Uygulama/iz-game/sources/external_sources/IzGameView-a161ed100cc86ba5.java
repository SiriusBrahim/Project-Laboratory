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
    private static final int MAX_TRACE_LENGTH = 16; // ~4 koridorluk iz
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final SharedPreferences prefs;
    private final Vibrator vibrator;
    private ZoneTheme zoneTheme;
    private MiniMapOverlay miniMapOverlay;
    private final SoundManager soundManager;
    private final MusicManager musicManager = new MusicManager();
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
    private float menuPulse;
    private float menuRingRotation;
    private int menuSelectedRow = -1;
    private long menuEnterTimeMs;
    private long scanRevealUntilMs;
    private long lastStepMs;
    private MiniMapOverlay.DistortionType areaDistortion = MiniMapOverlay.DistortionType.NONE;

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
        if (screen == Screen.PLAYING && level != null) musicManager.start(level.zone);
        lastFrameNs = System.nanoTime();
        invalidate();
    }

    public void pause() {
        musicManager.stop();
        prefs.edit().putInt("last_level", levelIndex).putBoolean("completed_main", completedMain)
                .putBoolean("low_motion", lowMotion).putBoolean("haptic", haptic).putBoolean("sound", sound).apply();
    }

    @Override
    protected void onDraw(Canvas c) {
        p.setShader(null);
        p.setStyle(Paint.Style.FILL);
        p.setAlpha(255);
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
        miniMapOverlay = new MiniMapOverlay(trace, level, px, py, angle);
        turnCount = bumps = 0;
        lastPressurePulseMs = 0;
        scanRevealUntilMs = 0;
        areaDistortion = MiniMapOverlay.DistortionType.NONE;
        finalRevealUntilMs = 0;
        levelStartMs = System.currentTimeMillis();
        screen = Screen.PLAYING;
        addTrace();
        if (sound) musicManager.start(level.zone);
        ping(SoundManager.TONE_START, 80);
    }

    private void completeLevel() {
        if (screen == Screen.COMPLETE) return;
        musicManager.stop();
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
        ping(SoundManager.TONE_SUCCESS, 150);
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

    /**
     * YILAN KUYRUGU MANTIĞI:
     * - Her adımda yeni nokta ekle
     * - Eğer yeni pozisyon zaten izde varsa → o indeksten sonrasını sil (geri dönüş)
     * - Eğer yeni pozisyon yoksa ve max aşıldıysa → remove(0), add(new) (FIFO)
     * - Çok yakın noktaları atla (aynı grid hücresinde kalma durumu)
     */
    private void addTrace() {
        int cx = (int) px;
        int cy = (int) py;

        if (!trace.isEmpty()) {
            TracePoint last = trace.get(trace.size() - 1);
            if ((int) last.x == cx && (int) last.y == cy) return;
        }

        int existingIndex = findTraceIndex(cx, cy);
        if (existingIndex >= 0) {
            // Geri dönüyoruz: Bu noktadan sonrasını sil (çapalar hariç temizle)
            while (trace.size() > existingIndex + 1) {
                trace.remove(trace.size() - 1);
            }
            return;
        }

        // FIFO: Eğer yılan boyu aşıldıysa en eski "normal" noktayı sil (Çapalar kalıcı)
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
            lastStepMs = System.currentTimeMillis();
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
            floaters.add(new FloatingText("Mavi kapi acildi", 1.2f));
            ping(SoundManager.TONE_DOOR, 80);
            pulse(28);
        } else if (cell == 'o') {
            level.orangeDoorOpen = true;
            floaters.add(new FloatingText("Turuncu kapi acildi", 1.2f));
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
            floaters.add(new FloatingText("Tarama darbesi", 1.1f));
            ping(SoundManager.TONE_PROMPT, 90);
            pulse(55);
        } else if (cell == 'C') {
            // Son eklenen iz noktasini kalici Capa'ya donustur
            if (!trace.isEmpty()) {
                int lastIdx = trace.size() - 1;
                TracePoint last = trace.get(lastIdx);
                if ((int) last.x == (int) px && (int) last.y == (int) py) {
                    trace.set(lastIdx, new TracePoint(px, py, true));
                }
            }
            floaters.add(new FloatingText("Capa izi sabitlendi", 1.1f));
            ping(SoundManager.TONE_PROMPT, 60);
            pulse(40);
        } else if (cell == 'G') {
            areaDistortion = MiniMapOverlay.DistortionType.FADE;
            floaters.add(new FloatingText("Ghost trace", 1.1f));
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
        p.setColor(level.ceilingColor);
        c.drawRect(0, 0, w, h, p);
        drawRaycast(c, w, h);
        drawScanPulse(c, w, h);
        drawExitMarker(c, w, h);
        drawGhostAndMessages(c, w, h);
        if (System.currentTimeMillis() < finalRevealUntilMs) drawFinalReveal(c, w, h);
        drawHud(c, w, h);
    }

    private void drawRaycast(Canvas c, int w, int h) {
        int rays = Math.max(1, w);
        float midY = h * 0.5f;
        float kickOffset = (float) Math.sin(fadePulse * 5f) * cameraKick * 8f;
        float horizon = midY + kickOffset;

        for (int i = 0; i < rays; i++) {
            float rayA = angle - FOV / 2f + FOV * (i + 0.5f) / (float) rays;
            Hit hit = cast(rayA);
            float cosRay = (float) Math.cos(rayA - angle);
            float corrected = hit.dist * cosRay;
            if (corrected < 0.1f) corrected = 0.1f;

            float wallH = Math.min(h * 1.55f, h / corrected);
            float y1 = horizon - wallH * 0.5f;
            float y2 = horizon + wallH * 0.5f;

            // Perspective Floor with Kilim Pattern
            float raCos = (float) Math.cos(rayA);
            float raSin = (float) Math.sin(rayA);
            for (int y = (int) Math.max(y2, horizon); y < h; y += 8) {
                float dist = midY / (y - horizon) / cosRay;
                float wx = px + raCos * dist;
                float wy = py + raSin * dist;
                int fColor = getKilimColor(wx, wy);
                float fVis = 1.0f / (1.0f + dist * 0.12f);
                p.setColor(mix(Color.rgb(2, 4, 7), fColor, fVis));
                c.drawRect(i, y, i + 1, y + 8, p);
            }

            // Wall rendering
            int base = wallColorFor(hit.ch, hit.side);
            float visibility = visibilityFor(hit, corrected);
            if (hit.ch == 'I' && System.currentTimeMillis() > scanRevealUntilMs) visibility *= 0.08f;
            if (hit.ch == 'F') visibility *= 0.42f;
            if ((hit.ch == 'I' || hit.ch == 'F') && System.currentTimeMillis() <= scanRevealUntilMs) visibility = Math.max(visibility, 0.72f);

            int color = mix(Color.rgb(2, 4, 7), shade(base, corrected), visibility);
            p.setColor(color);
            c.drawRect(i, y1, i + 1, y2, p);

            // Escape Room Details
            if (visibility > 0.15f) {
                float boardH = wallH * 0.09f;
                float moldH = wallH * 0.05f;
                // Skirting board
                p.setColor(mix(color, Color.BLACK, 0.42f));
                c.drawRect(i, y2 - boardH, i + 1, y2, p);
                // Top molding
                p.setColor(mix(color, Color.BLACK, 0.28f));
                c.drawRect(i, y1, i + 1, y1 + moldH, p);
                // Vertical Wall Trim
                if ((hit.wallX * 2.0f) % 1.0f < 0.04f) {
                    p.setColor(mix(color, Color.BLACK, 0.25f));
                    c.drawRect(i, y1 + moldH, i + 1, y2 - boardH, p);
                }
                // Decorative Horizontal Lines
                p.setColor(mix(color, Color.BLACK, 0.18f));
                float h1 = y1 + wallH * 0.28f;
                float h2 = y1 + wallH * 0.62f;
                c.drawRect(i, h1, i + 1, h1 + 2, p);
                c.drawRect(i, h2, i + 1, h2 + 2, p);
            }

            if (System.currentTimeMillis() <= scanRevealUntilMs && (hit.ch == 'I' || hit.ch == 'F')) {
                p.setColor(Color.argb(120, 142, 219, 255));
                if (i % 8 == 0) c.drawLine(i, y1, i, y2, p);
            }
        }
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
        float floor = level.zone <= 2 ? 0.14f : (level.zone >= 6 ? 0.08f : 0.04f);
        return Math.max(floor, Math.min(0.96f, v));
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
        return new Hit(dist, ch, side, wallX);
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
            miniMapOverlay = new MiniMapOverlay(trace, level, px, py, angle);
        } else {
            miniMapOverlay.update(trace, level, px, py, angle);
        }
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
            boolean zoneOpen = (i * 8) < prefs.getInt("unlocked", 1);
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

        drawGlitchTitle(c, cx, cy, "IZ", now);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(16));
        p.setColor(Color.argb(180, 142, 219, 255));
        c.drawText("LABIRENTIN ICINDE", cx, cy + baseRadius * 0.6f + 24, p);

        int unlocked = Math.max(1, prefs.getInt("unlocked", 1));
        float progressWidth = w * 0.4f;
        float progressX = cx - progressWidth * 0.5f;
        float progressY = cy + baseRadius * 0.6f + 48;
        tmp.set(progressX, progressY, progressX + progressWidth, progressY + 4);
        p.setColor(Color.argb(80, 40, 50, 60));
        c.drawRoundRect(tmp, 2, 2, p);
        float fillWidth = progressWidth * (unlocked / 48f);
        p.setShader(new LinearGradient(progressX, 0, progressX + Math.max(1f, fillWidth), 0,
                ZoneTheme.AWAKENING.accentColor,
                ZoneTheme.values()[Math.min(5, (unlocked - 1) / 8)].accentColor,
                Shader.TileMode.CLAMP));
        tmp.set(progressX, progressY, progressX + fillWidth, progressY + 4);
        c.drawRoundRect(tmp, 2, 2, p);
        p.setShader(null);
        p.setTextSize(sp(11));
        p.setColor(Color.argb(160, 200, 210, 220));
        c.drawText(unlocked + "/48", cx, progressY + 18, p);

        String[] labels = {"DEVAM ET", "BOLUM SECIMI", "ARSIV", "AYARLAR"};
        boolean[] enabled = {
                prefs.getInt("last_level", 0) > 0 || prefs.getInt("unlocked", 1) > 1,
                true,
                completedMain,
                true
        };
        float btnYStart = h * 0.58f;
        float btnHeight = 56f;
        float btnSpacing = 72f;
        for (int i = 0; i < 4; i++) {
            float btnY = btnYStart + i * btnSpacing;
            boolean active = enabled[i];
            boolean hovered = menuSelectedRow == i;
            ZoneTheme btnTheme = ZoneTheme.fromLevelIndex(Math.max(0, prefs.getInt("last_level", 0)));
            int accent = active ? btnTheme.accentColor : Color.rgb(80, 85, 90);
            float btnWidth = w * 0.44f;
            float btnX = cx - btnWidth * 0.5f;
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
                c.drawText("48. bolum sonrasi acilir", btnX + 48, btnY + btnHeight * 0.5f + 22, p);
            }
        }

        float hintAlpha = 0.5f + 0.5f * (float) Math.sin(menuPulse * 0.8f);
        p.setTextAlign(Paint.Align.CENTER);
        p.setTextSize(sp(12));
        p.setColor(Color.argb((int) (hintAlpha * 180), 120, 135, 150));
        c.drawText("Tam kare ilerle  .  90 derece donus  .  Merkezden cikis", cx, h - 32, p);
    }

    private void drawMenuBackground(Canvas c, int w, int h, long now) {
        p.setStyle(Paint.Style.FILL);
        p.setAlpha(255);
        p.setShader(new LinearGradient(0, 0, 0, h, Color.rgb(7, 12, 18), Color.rgb(10, 22, 34), Shader.TileMode.CLAMP));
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
            p.setColor(Color.argb(120, 142, 219, 255));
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
                android.graphics.Path play = new android.graphics.Path();
                play.moveTo(x - 6, y - 8);
                play.lineTo(x + 8, y);
                play.lineTo(x - 6, y + 8);
                play.close();
                c.drawPath(play, p);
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

    private int getKilimColor(float x, float y) {
        float tx = x * 3.0f;
        float ty = y * 3.0f;
        int ix = (int) Math.floor(tx);
        int iy = (int) Math.floor(ty);
        float fx = tx - ix;
        float fy = ty - iy;

        int base = level.floorColor;
        float distToCenter = Math.abs(fx - 0.5f) + Math.abs(fy - 0.5f);
        
        // Border
        if (fx < 0.06f || fx > 0.94f || fy < 0.06f || fy > 0.94f) return Color.rgb(90, 25, 25);
        // Inner Border
        if ((fx > 0.12f && fx < 0.15f) || (fx > 0.85f && fx < 0.88f) || 
            (fy > 0.12f && fy < 0.15f) || (fy > 0.85f && fy < 0.88f)) return Color.rgb(170, 140, 30);
        
        // Central Diamond
        if (distToCenter < 0.35f) {
            if (distToCenter < 0.08f) return Color.rgb(210, 200, 170);
            return Color.rgb(35, 55, 100);
        }
        
        // Corner Motifs
        boolean corner = (Math.abs(fx - 0.25f) < 0.04f && Math.abs(fy - 0.25f) < 0.04f) ||
                         (Math.abs(fx - 0.75f) < 0.04f && Math.abs(fy - 0.25f) < 0.04f) ||
                         (Math.abs(fx - 0.25f) < 0.04f && Math.abs(fy - 0.75f) < 0.04f) ||
                         (Math.abs(fx - 0.75f) < 0.04f && Math.abs(fy - 0.75f) < 0.04f);
        if (corner) return Color.rgb(130, 50, 25);

        return (ix + iy) % 2 == 0 ? base : mix(base, Color.BLACK, 0.15f);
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
        if (e.getActionMasked() == MotionEvent.ACTION_MOVE && screen == Screen.MENU) {
            updateMenuHover(x, y);
            return true;
        }
        if (e.getActionMasked() == MotionEvent.ACTION_UP || e.getActionMasked() == MotionEvent.ACTION_CANCEL) {
            if (screen == Screen.MENU) menuSelectedRow = -1;
            return true;
        }
        return true;
    }

    private boolean down(float x, float y, int id) {
        if (screen == Screen.MENU) {
            int row = updateMenuHover(x, y);
            if (row >= 0 && row <= 3) {
                boolean continueEnabled = prefs.getInt("last_level", 0) > 0 || prefs.getInt("unlocked", 1) > 1;
                if (row == 0 && continueEnabled) {
                    startLevel(Math.min(prefs.getInt("last_level", 0), Math.max(0, prefs.getInt("unlocked", 1) - 1)));
                } else if (row == 1) {
                    screen = Screen.LEVELS;
                    ping(SoundManager.TONE_ACK, 40);
                } else if (row == 2 && completedMain) {
                    screen = Screen.ARCHIVE;
                    ping(SoundManager.TONE_ACK, 40);
                } else if (row == 3) {
                    screen = Screen.SETTINGS;
                    ping(SoundManager.TONE_ACK, 40);
                }
                return true;
            }
        } else if (screen == Screen.LEVELS) {
            if (y > getHeight() - 58) { 
                screen = Screen.MENU; 
                ping(SoundManager.TONE_MENU, 30);
                return true; 
            }
            int col = (int) ((x - 32) / ((getWidth() - 88) / 8f));
            int row = (int) ((y - 76) / ((getHeight() - 126) / 6f));
            int idx = row * 8 + col;
            if (idx >= 0 && idx < TOTAL_LEVELS && idx < Math.max(1, prefs.getInt("unlocked", 1))) {
                startLevel(idx);
            } else {
                ping(SoundManager.TONE_BREAK, 40);
            }
            return true;
        } else if (screen == Screen.COMPLETE) {
            if (x < getWidth() * 0.45f) startLevel(Math.min(TOTAL_LEVELS - 1, levelIndex + 1));
            else if (x < getWidth() * 0.62f) startLevel(levelIndex);
            else {
                screen = Screen.LEVELS;
                ping(SoundManager.TONE_ACK, 40);
            }
            return true;
        } else if (screen == Screen.ARCHIVE || screen == Screen.SETTINGS) {
            if (screen == Screen.SETTINGS) {
                if (y > 90 && y < 140) { lowMotion = !lowMotion; ping(SoundManager.TONE_ACK, 30); }
                else if (y > 140 && y < 190) { haptic = !haptic; ping(SoundManager.TONE_ACK, 30); }
                else if (y > 190 && y < 240) {
                    sound = !sound;
                    musicManager.setEnabled(sound);
                    if (sound && screen == Screen.PLAYING) musicManager.start(level.zone);
                    ping(SoundManager.TONE_ACK, 30);
                }
                else { screen = Screen.MENU; ping(SoundManager.TONE_MENU, 30); }
                return true;
            } else {
                screen = Screen.MENU; 
                ping(SoundManager.TONE_MENU, 30);
                return true;
            }
        }
else if (screen == Screen.PLAYING) {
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

    private int updateMenuHover(float x, float y) {
        float btnYStart = getHeight() * 0.58f;
        float btnSpacing = 72f;
        float btnHeight = 56f;
        float minX = getWidth() * 0.28f;
        float maxX = getWidth() * 0.72f;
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
        final float dist;
        final char ch;
        final boolean side;
        final float wallX;
        Hit(float dist, char ch, boolean side, float wallX) {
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
