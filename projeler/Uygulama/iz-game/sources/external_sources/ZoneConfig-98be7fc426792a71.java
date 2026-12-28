package com.iz.labirent;

import android.graphics.Color;

/**
 * Zone configuration defining wall colors, visibility percentages and breakable‑wall flag.
 */
public enum ZoneConfig {
    ZONE1(0xFF0E5D33, 0xFF163D5D, 100, false),
    ZONE2(0xFF0A5A3E, 0xFF1A4E63, 100, false),
    ZONE3(0xFF09475D, 0xFF174567, 100, false),
    ZONE4(0xFF082C55, 0xFF1D2F58, 90, false),
    ZONE5(0xFF0E2635, 0xFF181E32, 80, false),
    ZONE6(0xFF060B0E, 0xFF202122, 85, true);

    public final int wallLight;
    public final int wallDark;
    public final int visibilityPercent;
    public final boolean hasBreaker; // indicates if IzBreaker is available in this zone

    ZoneConfig(int light, int dark, int visibility, boolean breaker) {
        this.wallLight = light;
        this.wallDark = dark;
        this.visibilityPercent = visibility;
        this.hasBreaker = breaker;
    }
}
