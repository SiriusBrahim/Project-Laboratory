package com.iz.labirent;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import java.util.List;

public class MiniMapOverlay {
    public enum DistortionType { NONE, FADE, SHAKE, BREAK, FREEZE }

    private DistortionType currentDistortion = DistortionType.NONE;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private List<IzGameView.TracePoint> trace;
    private Level level;
    private float playerX, playerY;
    private float playerAngle;
    private long nowMs;
    private int frozenTraceSize = -1;

    public MiniMapOverlay(List<IzGameView.TracePoint> trace, Level level,
                         float playerX, float playerY, float playerAngle, long nowMs) {
        update(trace, level, playerX, playerY, playerAngle, nowMs);
    }

    public void update(List<IzGameView.TracePoint> trace, Level level,
                       float playerX, float playerY, float playerAngle, long nowMs) {
        this.trace = trace;
        this.level = level;
        this.playerX = playerX;
        this.playerY = playerY;
        this.playerAngle = playerAngle;
        this.nowMs = nowMs;
    }

    public void setDistortion(DistortionType type) {
        if (type == DistortionType.FREEZE && currentDistortion != DistortionType.FREEZE) {
            frozenTraceSize = trace == null ? 0 : trace.size();
        } else if (type != DistortionType.FREEZE) {
            frozenTraceSize = -1;
        }
        this.currentDistortion = type;
    }

    public void draw(Canvas c, int viewWidth, int viewHeight) {
        float size = Math.min(viewWidth, viewHeight) * 0.24f;
        float x = viewWidth - size - 26, y = 24;
        float shakeX = 0f;
        float shakeY = 0f;
        if (currentDistortion == DistortionType.SHAKE) {
            shakeX = (float) Math.sin(nowMs * 0.05f) * 3f;
            shakeY = (float) Math.cos(nowMs * 0.045f) * 3f;
        }
        x += shakeX;
        y += shakeY;
        paint.setColor(Color.argb(128, 8, 13, 18));
        c.drawRoundRect(x, y, x + size, y + size, 8, 8, paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2);
        paint.setColor(Color.argb(180, 142, 219, 255));
        c.drawRoundRect(x, y, x + size, y + size, 8, 8, paint);
        paint.setStyle(Paint.Style.FILL);
        float scale = size / 9f;
        int traceLimit = trace.size();
        if (currentDistortion == DistortionType.FREEZE) {
            if (frozenTraceSize < 0) frozenTraceSize = trace.size();
            traceLimit = Math.min(trace.size(), frozenTraceSize);
        }
        for (int i = 0; i < traceLimit; i++) {
            IzGameView.TracePoint t = trace.get(i);
            float age = Math.min(1f, (nowMs - t.time) / (float) level.traceLifeMs);
            if (age >= 1f && !t.anchor) continue;
            if (currentDistortion == DistortionType.BREAK && i % 5 == 0 && !t.anchor) continue;
            float mx = x + size / 2f + (t.x - playerX) * scale;
            float my = y + size / 2f + (t.y - playerY) * scale;
            if (mx < x + 5 || mx > x + size - 5 || my < y + 5 || my > y + size - 5) continue;
            int alpha = t.anchor ? 220 : (int) (210 * (1f - age));
            if (currentDistortion == DistortionType.FADE) alpha *= 0.55f;
            paint.setColor(t.anchor ? Color.argb(alpha, 255, 210, 110) : Color.argb(alpha, 230, 245, 255));
            c.drawCircle(mx, my, t.anchor ? 4.5f : 2.5f, paint);
        }
        float cx = x + size / 2f, cy = y + size / 2f;
        android.graphics.Path arrow = new android.graphics.Path();
        arrow.moveTo(cx + (float) Math.cos(playerAngle) * 13f, cy + (float) Math.sin(playerAngle) * 13f);
        arrow.lineTo(cx + (float) Math.cos(playerAngle + 2.4f) * 10f, cy + (float) Math.sin(playerAngle + 2.4f) * 10f);
        arrow.lineTo(cx + (float) Math.cos(playerAngle - 2.4f) * 10f, cy + (float) Math.sin(playerAngle - 2.4f) * 10f);
        arrow.close();
        paint.setColor(Color.rgb(142, 219, 255));
        c.drawPath(arrow, paint);
    }
}
