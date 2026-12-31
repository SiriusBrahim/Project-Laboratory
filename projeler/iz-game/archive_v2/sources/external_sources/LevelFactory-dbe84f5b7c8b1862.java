package com.iz.labirent;

import android.graphics.Color;

public final class LevelFactory {
    private static final String[][] NAMES = {
            {"Merkez Çekirdek", "Dört Yol", "Kilitli Koridor", "Labirent Eşiği", "İlk Koridor", "Dört Yol 2", "Kör Kavşak", "Sınır Kapısı"},
            {"Mavi Koridor", "İki Yön", "Dişli Geçidi", "Hava Kilidi", "Tuzaklı Yol", "Eş Zamanlı", "Döner Duvar", "Sistem Devresi"},
            {"Ağır Kapı", "Basınç Odası", "Dar Geçit", "Kapanan Duvar", "Geri Sayım", "Çift Blok", "Mekanik Kafes", "Düşüş Boşluğu"},
            {"Soluk Hat", "Kopuk Kuyruk", "Donmuş İz", "İllüzyon Eşiği", "Ghost Geçidi", "Sahte Rota", "Parazit Odası", "Frekans Merkezi"},
            {"Beyaz Eşik", "Nabız Odası", "Sessiz Koridor", "Kırık Blok", "Çapa Noktası", "Görünmez Geçit", "Av Sahası", "Kör Çekirdek"},
            {"Dış Halka", "Son Hazırlık", "Birleşen Raylar", "Karma Koridor", "İzlerin Mezarı", "Sıfır Hattı", "Merkez Kapısı", "MUTLAK ÇIKIŞ"}
    };
    private static final String[][] ENGLISH_NAMES = {
            {"First Trace", "First Junction", "Closed Line", "Outer Threshold", "Long Trace", "Return Path", "Lost Direction", "System Gate"},
            {"Blue Logic", "Orange Gear", "Double Lock", "System Room", "Rotating Mechanism", "Complex Link", "Time Tuning", "System Circuit"},
            {"Pale Hub", "Pressure Room", "Narrow Passage", "Closing Wall", "Countdown", "Double Block", "Mechanical Cage", "Fall Void"},
            {"Tremor", "Frozen Time", "Ghost Trace", "Illusion Hub", "False Gates", "Parasite Path", "Mind Static", "Frequency Core"},
            {"Invisibility", "Scan Hub", "Anchor Point", "Silent Hunter", "Broken Block", "Anchor Chain", "Hunting Ground", "Blind Core"},
            {"Traceless Path", "Heavy Wall", "Dark Hub", "Final Rails", "Trace Grave", "Zero Line", "Center Gate", "ABSOLUTE EXIT"}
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
        int light = theme.wallLight(index);
        int dark = theme.wallDark(index);
        int floor = darken(theme.accentColor, 0.14f);
        int ceiling = darken(theme.accentColor, 0.08f);
        int target = 50 + zone * 18 + stage * 8;
        return new Level(index, zone, zone + "-" + stage, blueprint.name, parsed.map,
                parsed.startX, parsed.startY, parsed.exitX, parsed.exitY, blueprint.startAngle,
                light, dark, floor, ceiling, 9000L, target, theme.visibilityPercent, blueprint.mechanicNote);
    }

    public static String shortName(int index) {
        ZoneData.LevelBlueprint blueprint = ZoneData.get(index);
        if (blueprint != null) return blueprint.name;
        return NAMES[index / 8][index % 8];
    }

    public static String displayName(int index, boolean english) {
        if (english) return ENGLISH_NAMES[index / 8][index % 8];
        return shortName(index);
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
                boolean endpoint = false;
                if (cell == 'S') {
                    sx = x;
                    sy = y;
                    cell = ' ';
                    endpoint = true;
                } else if (cell == 'E') {
                    ex = x;
                    ey = y;
                    cell = ' ';
                    endpoint = true;
                }
                boolean edge = x == 0 || y == 0 || x == width - 1 || y == height - 1;
                if (edge && cell == ' ' && !endpoint) cell = '#';
                out.append(normalizeCell(cell));
            }
            map[y] = out.toString();
        }
        return new ParsedGrid(map, sx, sy, ex, ey);
    }

    private static char normalizeCell(char cell) {
        switch (cell) {
            case '#':
            case 'B':
            case 'O':
            case 'b':
            case 'o':
            case 'M':
            case 'R':
            case 'F':
            case 'I':
            case 'P':
            case 'Z':
            case 'Q':
            case 'C':
            case 'G':
            case 'D':
            case 'K':
                return cell;
            default:
                return ' ';
        }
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
