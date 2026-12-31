package com.iz.labirent;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import java.util.List;

/**
 * Placeholder implementation for mini‑map overlay with distortion effects.
 * Currently supports a simple draw call that mirrors the original mini‑map logic.
 * Future extensions can add visual distortions (fade, shake, break, freeze) based on game events.
 */
public class MiniMapOverlay {
    public enum DistortionType { NONE, FADE, SHAKE, BREAK, FREEZE }

    private DistortionType currentDistortion = DistortionType.NONE;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private List<IzGameView.TracePoint> trace;
    private Level level;
    private float playerX, playerY;
    private long nowMs;

    public MiniMapOverlay(List<IzGameView.TracePoint> trace, Level level,
                         float playerX, float playerY, long nowMs) {
        this.trace = trace;
        this.level = level;
        this.playerX = playerX;
        this.playerY = playerY;
        this.nowMs = nowMs;
    }

    public void setDistortion(DistortionType type) {
        this.currentDistortion = type;
    }

    /** Simple draw method mirroring existing mini‑map logic in IzGameView */
    public void draw(Canvas c, int viewWidth, int viewHeight) {
        float size = Math.min(viewWidth, viewHeight) * 0.24f;
        float x = viewWidth - size - 26, y = 24;
        paint.setColor(Color.argb(128, 8, 13, 18));
        c.drawRoundRect(x, y, x + size, y + size, 8, 8, paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2);
        paint.setColor(Color.argb(180, 142, 219, 255));
        c.drawRoundRect(x, y, x + size, y + size, 8, 8, paint);
        paint.setStyle(Paint.Style.FILL);
        long now = System.currentTimeMillis();
        float scale = size / 9f;
        for (int i = 0; i < trace.size(); i++) {
            IzGameView.TracePoint t = trace.get(i);
            float age = Math.min(1f, (now - t.time) / (level.traceLifeMs));
            if (age >= 1f && !t.anchor) continue;
            float mx = x + size / 2f + (t.x - playerX) * scale;
            float my = y + size / 2f + (t.y - playerY) * scale;
            if (mx < x + 5 || mx > x + size - 5 || my < y + 5 || my > y + size - 5) continue;
            int alpha = t.anchor ? 220 : (int) (210 * (1f - age));
            paint.setColor(t.anchor ? Color.argb(alpha, 255, 210, 110) : Color.argb(alpha, 230, 245, 255));
            c.drawCircle(mx, my, t.anchor ? 4.5f : 2.5f, paint);
        }
        // Arrow indicating player direction
        float cx = x + size / 2f, cy = y + size / 2f;
        float angle = level != null ? level.startAngle : 0f; // approximate
        android.graphics.Path arrow = new android.graphics.Path();
        arrow.moveTo(cx + (float) Math.cos(angle) * 13f, cy + (float) Math.sin(angle) * 13f);
        arrow.lineTo(cx + (float) Math.cos(angle + 2.4f) * 10f, cy + (float) Math.sin(angle + 2.4f) * 10f);
        arrow.lineTo(cx + (float) Math.cos(angle - 2.4f) * 10f, cy + (float) Math.sin(angle - 2.4f) * 10f);
        arrow.close();
        paint.setColor(Color.rgb(142, 219, 255));
        c.drawPath(arrow, paint);
        // Note: Distortion effects are not yet implemented; they will be added in future iterations.
    }
}
