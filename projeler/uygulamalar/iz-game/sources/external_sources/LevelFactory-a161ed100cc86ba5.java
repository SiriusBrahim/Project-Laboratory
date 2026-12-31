package com.iz.labirent;

import android.graphics.Color;

public final class LevelFactory {
    private static final String[][] NAMES = {
            {"Merkez Cekirdek", "Dort Yol", "Kilitli Koridor", "Labirent Esigi", "Ilk Koridor", "Dort Yol 2", "Kor Kavsak", "Sinir Kapisi"},
            {"Mavi Koridor", "Iki Yon", "Disli Gecidi", "Hava Kilidi", "Tuzakli Yol", "Es Zamanli", "Doner Duvar", "Sistem Devresi"},
            {"Agir Kapi", "Basinc Odasi", "Dar Gecit", "Kapanan Duvar", "Geri Sayim", "Cift Blok", "Mekanik Kafes", "Dusus Boslugu"},
            {"Soluk Hat", "Kopuk Kuyruk", "Donmus Iz", "Illuzyon Esigi", "Ghost Gecidi", "Sahte Rota", "Parazit Odasi", "Frekans Merkezi"},
            {"Beyaz Esik", "Nabiz Odasi", "Sessiz Koridor", "Kirik Blok", "Capa Noktasi", "Gorunmez Gecit", "Av Sahasi", "Kor Cekirdek"},
            {"Dis Halka", "Son Hazirlik", "Birlesen Raylar", "Karma Koridor", "Izlerin Mezari", "Sifir Hatti", "Merkez Kapisi", "MUTLAK CIKIS"}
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
