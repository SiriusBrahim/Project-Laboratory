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

    public MiniMapOverlay(List<IzGameView.TracePoint> trace, Level level,
                         float playerX, float playerY, float playerAngle) {
        update(trace, level, playerX, playerY, playerAngle);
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
        float size = Math.min(viewWidth, viewHeight) * 0.24f;
        float x = viewWidth - size - 26, y = 24;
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
        paint.setColor(Color.argb(140, 8, 13, 18));
        c.drawRoundRect(x, y, x + size, y + size, 8, 8, paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(2);
        paint.setColor(Color.argb(200, 142, 219, 255));
        c.drawRoundRect(x, y, x + size, y + size, 8, 8, paint);
        paint.setStyle(Paint.Style.FILL);

        float scale = size / 9f;

        // TEST: Duvarları çiz (Geçici)
        if (level != null && level.map != null) {
            paint.setColor(Color.argb(60, 255, 255, 255)); // Yarı saydam beyaz duvarlar
            int range = 6; // Görünür alan menzili
            int px = (int) playerX;
            int py = (int) playerY;
            for (int gy = py - range; gy <= py + range; gy++) {
                for (int gx = px - range; gx <= px + range; gx++) {
                    char cell = level.at(gx, gy);
                    // Eğer duvar veya kapı ise çiz
                    if (cell == '#' || cell == 'B' || cell == 'O' || cell == 'M' || cell == 'F' || cell == 'I' || cell == 'K') {
                        float mx = x + size / 2f + (gx - playerX) * scale;
                        float my = y + size / 2f + (gy - playerY) * scale;
                        
                        // Minimap sınırları içinde mi?
                        if (mx >= x && mx + scale <= x + size && my >= y && my + scale <= y + size) {
                            c.drawRect(mx, my, mx + scale, my + scale, paint);
                        }
                    }
                }
            }
        }

        int traceLimit = trace.size();
        if (currentDistortion == DistortionType.FREEZE) {
            if (frozenTraceSize < 0) frozenTraceSize = trace.size();
            traceLimit = Math.min(trace.size(), frozenTraceSize);
        }

        // İz çizgisi (noktaları birleştir)
        if (traceLimit >= 2) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(2.5f);
            paint.setColor(Color.argb(160, 142, 219, 255));
            android.graphics.Path path = new android.graphics.Path();
            boolean first = true;
            for (int i = 0; i < traceLimit; i++) {
                IzGameView.TracePoint t = trace.get(i);
                if (currentDistortion == DistortionType.BREAK && i % 5 == 0 && !t.anchor) continue;
                float mx = x + size / 2f + (t.x - playerX) * scale;
                float my = y + size / 2f + (t.y - playerY) * scale;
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
            float mx = x + size / 2f + (t.x - playerX) * scale;
            float my = y + size / 2f + (t.y - playerY) * scale;
            if (mx < x + 5 || mx > x + size - 5 || my < y + 5 || my > y + size - 5) continue;

            // Alpha: yaşlanma YOK, sabit belirgin
            int alpha = t.anchor ? 255 : 230;
            if (currentDistortion == DistortionType.FADE) alpha = (int) (alpha * 0.55f);

            // Boyut: son nokta (kafa) daha büyük
            boolean isHead = (i == traceLimit - 1);
            float radius = t.anchor ? 5f : (isHead ? 4f : 2.8f);

            // Renk: anchor sarı, normal iz açık mavi, kafa parlak beyaz-mavi
            if (t.anchor) {
                paint.setColor(Color.argb(alpha, 255, 210, 110));
            } else if (isHead) {
                paint.setColor(Color.argb(alpha, 200, 245, 255));
            } else {
                paint.setColor(Color.argb(alpha, 142, 219, 255));
            }

            c.drawCircle(mx, my, radius, paint);

            // Kafa noktasına parlama efekti
            if (isHead && currentDistortion != DistortionType.FADE) {
                paint.setColor(Color.argb(80, 142, 219, 255));
                c.drawCircle(mx, my, radius + 3f, paint);
            }
        }

        // Oyuncu oku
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
