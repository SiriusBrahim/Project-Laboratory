package com.iz.labirent;

import android.graphics.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class LevelFactory {
    private static final String[][] NAMES = {
            {"Uyanis", "Ilk Adim", "Dongu", "Kapi", "Nefes", "Dugme", "Cikmaz", "Giris Sinavi"},
            {"Mavi", "Iki Renk", "Zincir", "Nefes", "Renk Tuzagi", "Es Zamanli", "Doner Renk", "Devre Labirenti"},
            {"Ilk Kayma", "Agir Kapi", "Basincli Zemin", "Dar Gecit", "Nefes", "Geri Kapanis", "Cift Kayma", "Mekanik Oda"},
            {"Soluk Hat", "Kopuk Kuyruk", "Donmus Iz", "Nefes", "Ghost Gecidi", "Tarama", "Iz Bozucu", "Parazit Cekirdegi"},
            {"Beyaz Esik", "Nabiz", "Nefes", "Sessiz Oda", "Kirik Blok", "Capa", "Kor Gecit", "Kor Cekirdek"},
            {"Donus", "Son Hazirlik", "Birlesen Renk", "Karma Koridor", "Izlerin Odasi", "Sifir Hatti", "Merkez Kapisi", "Rota Dogrulandi"}
    };

    private LevelFactory() {
    }

    public static Level create(int index) {
        int zone = index / 8 + 1;
        int stage = index % 8 + 1;
        int size = 13 + Math.min(8, zone + stage / 2);
        if (size % 2 == 0) size++;
        char[][] grid = carve(size, size, 9000 + index * 313);
        applyZoneFeatures(grid, zone, stage, index);
        grid[1][1] = ' ';
        grid[size - 2][size - 2] = 'E';
        String[] map = toStrings(grid);
        int light = wallLight(zone);
        int dark = darken(light, 0.58f);
        int floor = darken(zoneColor(zone), 0.16f);
        int ceil = darken(zoneColor(zone), 0.09f);
        long traceLife = Math.max(4800, 13200 - zone * 1050L - stage * 180L);
        int target = 90 + zone * 22 + stage * 12;
        return new Level(index, zone, zone + "-" + stage, NAMES[zone - 1][stage - 1], map,
                1, 1, size - 2, size - 2, 0f, light, dark, floor, ceil, traceLife, target);
    }

    public static String shortName(int index) {
        return NAMES[index / 8][index % 8];
    }

    public static int zoneColor(int zone) {
        switch (zone) {
            case 1: return Color.rgb(142, 219, 255);
            case 2: return Color.rgb(255, 174, 82);
            case 3: return Color.rgb(146, 230, 164);
            case 4: return Color.rgb(180, 126, 255);
            case 5: return Color.rgb(235, 240, 244);
            default: return Color.rgb(255, 218, 118);
        }
    }

    private static char[][] carve(int w, int h, int seed) {
        char[][] g = new char[h][w];
        for (int y = 0; y < h; y++) for (int x = 0; x < w; x++) g[y][x] = '#';
        Random r = new Random(seed);
        dfs(g, 1, 1, r);
        for (int y = 1; y < h - 1; y++) {
            for (int x = 1; x < w - 1; x++) {
                if (g[y][x] == '#' && r.nextFloat() < 0.08f) g[y][x] = ' ';
            }
        }
        g[h - 2][w - 2] = ' ';
        openPath(g, 1, 1, w - 2, h - 2);
        return g;
    }

    private static void dfs(char[][] g, int x, int y, Random r) {
        g[y][x] = ' ';
        int[][] dirs = {{2, 0}, {-2, 0}, {0, 2}, {0, -2}};
        for (int i = dirs.length - 1; i > 0; i--) {
            int j = r.nextInt(i + 1);
            int[] t = dirs[i];
            dirs[i] = dirs[j];
            dirs[j] = t;
        }
        for (int[] d : dirs) {
            int nx = x + d[0], ny = y + d[1];
            if (ny > 0 && ny < g.length - 1 && nx > 0 && nx < g[0].length - 1 && g[ny][nx] == '#') {
                g[y + d[1] / 2][x + d[0] / 2] = ' ';
                dfs(g, nx, ny, r);
            }
        }
    }

    private static void openPath(char[][] g, int sx, int sy, int ex, int ey) {
        int x = sx, y = sy;
        while (x != ex) {
            g[y][x] = ' ';
            x += x < ex ? 1 : -1;
        }
        while (y != ey) {
            g[y][x] = ' ';
            y += y < ey ? 1 : -1;
        }
        g[ey][ex] = 'E';
    }

    private static void applyZoneFeatures(char[][] g, int zone, int stage, int index) {
        Random r = new Random(700 + index * 41);
        List<int[]> empty = empties(g);
        if (zone >= 1 && stage >= 4) place(g, empty, 't', r);
        if (zone >= 2) {
            for (int i = 0; i < Math.min(3, stage); i++) placeWallGate(g, 'A', r);
            place(g, empty, 't', r);
        }
        if (zone >= 3) {
            for (int i = 0; i < stage / 2 + 1; i++) placeWallGate(g, 'm', r);
            for (int i = 0; i < 2; i++) place(g, empty, 'p', r);
        }
        if (zone >= 4) {
            for (int i = 0; i < stage + 1; i++) place(g, empty, i % 2 == 0 ? 'f' : 'x', r);
            for (int i = 0; i < 2; i++) place(g, empty, 'g', r);
        }
        if (zone >= 5) {
            for (int i = 0; i < stage + 2; i++) placeWallGate(g, i % 2 == 0 ? 'h' : 'i', r);
        }
        if (zone >= 6) {
            for (int i = 0; i < 3; i++) place(g, empty, 'g', r);
            for (int i = 0; i < 3; i++) placeWallGate(g, 'A', r);
            for (int i = 0; i < 2; i++) placeWallGate(g, 'h', r);
        }
        g[1][1] = ' ';
        g[g.length - 2][g[0].length - 2] = 'E';
    }

    private static List<int[]> empties(char[][] g) {
        List<int[]> out = new ArrayList<>();
        for (int y = 2; y < g.length - 2; y++) {
            for (int x = 2; x < g[y].length - 2; x++) if (g[y][x] == ' ') out.add(new int[]{x, y});
        }
        return out;
    }

    private static void place(char[][] g, List<int[]> empty, char ch, Random r) {
        if (empty.isEmpty()) return;
        int[] p = empty.get(r.nextInt(empty.size()));
        if ((p[0] == 1 && p[1] == 1) || (p[0] == g[0].length - 2 && p[1] == g.length - 2)) return;
        g[p[1]][p[0]] = ch;
    }

    private static void placeWallGate(char[][] g, char ch, Random r) {
        for (int tries = 0; tries < 90; tries++) {
            int x = 2 + r.nextInt(g[0].length - 4);
            int y = 2 + r.nextInt(g.length - 4);
            if (g[y][x] == '#' && ((g[y][x - 1] == ' ' && g[y][x + 1] == ' ') || (g[y - 1][x] == ' ' && g[y + 1][x] == ' '))) {
                g[y][x] = ch;
                return;
            }
        }
    }

    private static String[] toStrings(char[][] g) {
        String[] out = new String[g.length];
        for (int y = 0; y < g.length; y++) out[y] = new String(g[y]);
        return out;
    }

    private static int wallLight(int zone) {
        switch (zone) {
            case 1: return Color.rgb(124, 187, 215);
            case 2: return Color.rgb(222, 150, 72);
            case 3: return Color.rgb(96, 172, 118);
            case 4: return Color.rgb(130, 88, 196);
            case 5: return Color.rgb(198, 207, 214);
            default: return Color.rgb(218, 185, 92);
        }
    }

    private static int darken(int color, float factor) {
        return Color.rgb((int) (Color.red(color) * factor), (int) (Color.green(color) * factor), (int) (Color.blue(color) * factor));
    }
}
