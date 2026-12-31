package com.iz.labirent;

import android.graphics.Color;

public final class LevelFactory {
    private static final String[][] NAMES = {
            {"Merkez Cekirdek", "Dort Yol", "Kilitli Koridor", "Labirent Esigi", "Halka", "Yan Kapilar", "Cikmaz Doku", "Giris Rotasi"},
            {"Mavi Hat", "Iki Yon", "Zincir Koridor", "Sessiz Hat", "Renkli Sapak", "Es Zaman", "Doner Halka", "Devre Yolu"},
            {"Basinc Hatti", "Agir Gecit", "Sikisan Zemin", "Dar Koridor", "Nefes Boslugu", "Geri Kapanis", "Cift Halka", "Mekanik Oda"},
            {"Soluk Hat", "Kopuk Kuyruk", "Donmus Iz", "Sessiz Oda", "Golgenin Gecidi", "Catisma Hatti", "Iz Bozucu", "Parazit Cekirdegi"},
            {"Beyaz Esik", "Nabiz", "Karanlik Nefes", "Sessiz Oda", "Kirik Blok", "Capa", "Kor Gecit", "Kor Cekirdek"},
            {"Donus", "Son Hazirlik", "Birlesen Rota", "Karma Koridor", "Izlerin Odasi", "Sifir Hatti", "Merkez Kapisi", "Rota Dogrulandi"}
    };

    private LevelFactory() {
    }

    public static Level create(int index) {
        if (index < 0 || index >= ZoneData.TOTAL_LEVELS) index = 0;
        int zone = index / 8 + 1;
        int stage = index % 8 + 1;
        ZoneTheme theme = ZoneTheme.fromLevelIndex(index);
        ZoneData.LevelBlueprint blueprint = ZoneData.get(index);
        ParsedGrid parsed = parse(blueprint.grid);
        int light = theme.wallLight();
        int dark = theme.wallDark();
        int floor = darken(theme.accentColor, 0.14f);
        int ceiling = darken(theme.accentColor, 0.08f);
        int target = 50 + zone * 18 + stage * 8;
        return new Level(index, zone, zone + "-" + stage, blueprint.name, parsed.map,
                parsed.startX, parsed.startY, parsed.exitX, parsed.exitY, 0f,
                light, dark, floor, ceiling, 9000L, target, theme.visibilityPercent, blueprint.mechanicNote);
    }

    public static String shortName(int index) {
        ZoneData.LevelBlueprint blueprint = ZoneData.get(index);
        if (blueprint != null) return blueprint.name;
        return NAMES[index / 8][index % 8];
    }

    public static int zoneColor(int zone) {
        return ZoneTheme.accentForZone(zone);
    }

    private static ParsedGrid parse(String[] raw) {
        int height = raw.length;
        int width = 0;
        for (String row : raw) width = Math.max(width, row.length());
        String[] map = new String[height];
        int sx = 1;
        int sy = 1;
        int ex = width - 2;
        int ey = height - 2;
        for (int y = 0; y < height; y++) {
            StringBuilder out = new StringBuilder();
            for (int x = 0; x < width; x++) {
                char cell = x < raw[y].length() ? raw[y].charAt(x) : '#';
                if (cell == 'S') {
                    sx = x;
                    sy = y;
                    cell = ' ';
                } else if (cell == 'E') {
                    ex = x;
                    ey = y;
                    cell = ' ';
                }
                out.append(cell == '#' ? '#' : ' ');
            }
            map[y] = out.toString();
        }
        return new ParsedGrid(map, sx, sy, ex, ey);
    }

    private static int darken(int color, float factor) {
        return Color.rgb((int) (Color.red(color) * factor), (int) (Color.green(color) * factor), (int) (Color.blue(color) * factor));
    }

    private static final class ParsedGrid {
        final String[] map;
        final int startX;
        final int startY;
        final int exitX;
        final int exitY;

        ParsedGrid(String[] map, int startX, int startY, int exitX, int exitY) {
            this.map = map;
            this.startX = startX;
            this.startY = startY;
            this.exitX = exitX;
            this.exitY = exitY;
        }
    }
}
