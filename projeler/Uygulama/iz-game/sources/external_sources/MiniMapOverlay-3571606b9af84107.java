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
    private int frozenTraceSize = -1;

    private boolean expanded = false;

    public MiniMapOverlay(List<IzGameView.TracePoint> trace, Level level,
                         float playerX, float playerY, float playerAngle) {
        update(trace, level, playerX, playerY, playerAngle);
    }

    public void setExpanded(boolean expanded) {
        this.expanded = expanded;
    }

    public void update(List<IzGameView.TracePoint> trace, Level level,
                       float playerX, float playerY, float playerAngle) {
        this.trace = trace;
        this.level = level;
        this.playerX = playerX;
        this.playerY = playerY;
        this.playerAngle = playerAngle;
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
        float size = Math.min(viewWidth, viewHeight) * (expanded ? 0.85f : 0.24f);
        float x = expanded ? (viewWidth - size) / 2f : viewWidth - size - 26;
        float y = expanded ? (viewHeight - size) / 2f : 24;
        
        float shakeX = 0f;
        float shakeY = 0f;
        if (currentDistortion == DistortionType.SHAKE) {
            long now = System.currentTimeMillis();
            shakeX = (float) Math.sin(now * 0.05f) * 3f;
            shakeY = (float) Math.cos(now * 0.045f) * 3f;
        }
        x += shakeX;
        y += shakeY;

        // Arka plan
        paint.setColor(Color.argb(expanded ? 210 : 140, 8, 13, 18));
        c.drawRoundRect(x, y, x + size, y + size, 12, 12, paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(expanded ? 3 : 2);
        paint.setColor(Color.argb(200, 142, 219, 255));
        c.drawRoundRect(x, y, x + size, y + size, 12, 12, paint);
        paint.setStyle(Paint.Style.FILL);

        if (level == null || level.map == null) return;

        // Scale calculation
        float scale;
        int mapW = level.map[0].length();
        int mapH = level.map.length;
        int maxDim = Math.max(mapW, mapH);
        
        if (expanded) {
            scale = (size - 40) / maxDim;
        } else {
            scale = size / 9f;
        }

        float offsetX = expanded ? (size - mapW * scale) / 2f : size / 2f - playerX * scale;
        float offsetY = expanded ? (size - mapH * scale) / 2f : size / 2f - playerY * scale;

        // Duvarları çiz
        paint.setColor(Color.argb(expanded ? 100 : 60, 255, 255, 255));
        for (int gy = 0; gy < mapH; gy++) {
            for (int gx = 0; gx < mapW; gx++) {
                char cell = level.at(gx, gy);
                if (cell == ' ') continue;
                
                if (cell == '#' || cell == 'B' || cell == 'O' || cell == 'M' || cell == 'F' || cell == 'I' || cell == 'K') {
                    float mx = x + offsetX + gx * scale;
                    float my = y + offsetY + gy * scale;
                    
                    if (mx >= x && mx + scale <= x + size && my >= y && my + scale <= y + size) {
                        c.drawRect(mx, my, mx + scale, my + scale, paint);
                    }
                }
            }
        }

        int traceLimit = trace.size();
        if (currentDistortion == DistortionType.FREEZE) {
            if (frozenTraceSize < 0) frozenTraceSize = trace.size();
            traceLimit = Math.min(trace.size(), frozenTraceSize);
        }

        // İz çizgisi
        if (traceLimit >= 2) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(expanded ? 3.5f : 2.5f);
            paint.setColor(Color.argb(160, 142, 219, 255));
            android.graphics.Path path = new android.graphics.Path();
            boolean first = true;
            for (int i = 0; i < traceLimit; i++) {
                IzGameView.TracePoint t = trace.get(i);
                if (currentDistortion == DistortionType.BREAK && i % 5 == 0 && !t.anchor) continue;
                float mx = x + offsetX + t.x * scale;
                float my = y + offsetY + t.y * scale;
                if (mx < x + 3 || mx > x + size - 3 || my < y + 3 || my > y + size - 3) continue;
                if (first) {
                    path.moveTo(mx, my);
                    first = false;
                } else {
                    path.lineTo(mx, my);
                }
            }
            c.drawPath(path, paint);
            paint.setStyle(Paint.Style.FILL);
        }

        // İz noktaları
        for (int i = 0; i < traceLimit; i++) {
            IzGameView.TracePoint t = trace.get(i);
            if (currentDistortion == DistortionType.BREAK && i % 5 == 0 && !t.anchor) continue;
            float mx = x + offsetX + t.x * scale;
            float my = y + offsetY + t.y * scale;
            if (mx < x + 5 || mx > x + size - 5 || my < y + 5 || my > y + size - 5) continue;

            int alpha = t.anchor ? 255 : 230;
            if (currentDistortion == DistortionType.FADE) alpha = (int) (alpha * 0.55f);

            boolean isHead = (i == traceLimit - 1);
            float radius = (t.anchor ? 5f : (isHead ? 4f : 2.8f)) * (expanded ? 1.5f : 1.0f);

            if (t.anchor) paint.setColor(Color.argb(alpha, 255, 210, 110));
            else if (isHead) paint.setColor(Color.argb(alpha, 200, 245, 255));
            else paint.setColor(Color.argb(alpha, 142, 219, 255));

            c.drawCircle(mx, my, radius, paint);
        }

        // Oyuncu oku
        float px = x + offsetX + playerX * scale;
        float py = y + offsetY + playerY * scale;
        if (px >= x && px <= x + size && py >= y && py <= y + size) {
            android.graphics.Path arrow = new android.graphics.Path();
            float arrowSize = expanded ? 18f : 13f;
            arrow.moveTo(px + (float) Math.cos(playerAngle) * arrowSize, py + (float) Math.sin(playerAngle) * arrowSize);
            arrow.lineTo(px + (float) Math.cos(playerAngle + 2.4f) * (arrowSize * 0.8f), py + (float) Math.sin(playerAngle + 2.4f) * (arrowSize * 0.8f));
            arrow.lineTo(px + (float) Math.cos(playerAngle - 2.4f) * (arrowSize * 0.8f), py + (float) Math.sin(playerAngle - 2.4f) * (arrowSize * 0.8f));
            arrow.close();
            paint.setColor(Color.rgb(142, 219, 255));
            c.drawPath(arrow, paint);
        }
    }
}
