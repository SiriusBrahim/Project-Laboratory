package com.iz.labirent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public final class ZoneData {
    public static final int TOTAL_LEVELS = 48;

    private static final String[][] NAMES = {
            {"İlk İz", "İlk Kavşak", "Kapalı Hat", "Dış Eşik", "Uzun İz", "Geri Dönüş", "Kayıp Yön", "Sistem Kapısı"},
            {"Mavi Mantık", "Turuncu Çarkı", "Çift Kilit", "Sistem Odası", "Döner Mekanizma", "Karmaşık Bağ", "Zaman Ayarı", "Sistem Devresi"},
            {"Soluk Hub", "Basınç Odası", "Dar Geçit", "Kapanan Duvar", "Geri Sayım", "Çift Blok", "Mekanik Kafes", "Düşüş Boşluğu"},
            {"Sarsıntı", "Donmuş Zaman", "Hayalet İz", "İllüzyon Hub", "Sahte Kapılar", "Parazit Yolu", "Zihin Karışıklığı", "Frekans Merkezi"},
            {"Görünmezlik", "Tarama Hub", "Çapa Noktası", "Sessiz Avcı", "Kırık Blok", "Çapa Zinciri", "Av Sahası", "Kör Çekirdek"},
            {"İzsiz Yol", "Ağır Duvar", "Karanlık Hub", "Son Raylar", "İzlerin Mezarı", "Sıfır Hattı", "Merkez Kapısı", "MUTLAK ÇIKIŞ"}
    };

    private static final Map<Integer, LevelBlueprint> BLUEPRINTS = new HashMap<>();

    static {
        for (int i = 0; i < TOTAL_LEVELS; i++) {
            int zone = i / 8 + 1;
            int stage = i % 8 + 1;
            BLUEPRINTS.put(i, buildMazeRunner(i, NAMES[zone - 1][stage - 1], zone, stage));
        }
    }

    private ZoneData() {
    }

    public static LevelBlueprint get(int index) {
        LevelBlueprint existing = BLUEPRINTS.get(index);
        if (existing != null) return existing;
        return buildMazeRunner(0, "İlk İz", 1, 1);
    }

    private static LevelBlueprint buildMazeRunner(int index, String name, int zone, int stage) {
        int size = 17 + (zone - 1) * 5 + stage;
        if (index == TOTAL_LEVELS - 1) size = 55;
        if (size % 2 == 0) size++;
        int c = size / 2;
        char[][] g = new char[size][size];
        for (int y = 0; y < size; y++) Arrays.fill(g[y], '#');

        Random rand = new Random(index * 777L + 12345L);

        // Standard Complex Maze Generation (Iterative DFS)
        generateIterativeDFS(g, c, c, size, rand);

        // Re-open Hub for the "Maze Runner" aesthetic
        for (int y = c - 1; y <= c + 1; y++) {
            for (int x = c - 1; x <= c + 1; x++) g[y][x] = ' ';
        }

        // Pick exit direction
        int exitDir = index % 4;
        int ex = c, ey = c;
        if (exitDir == 0) { ex = c; ey = 0; g[1][c] = ' '; }
        else if (exitDir == 1) { ex = size - 1; ey = c; g[c][size - 2] = ' '; }
        else if (exitDir == 2) { ex = c; ey = size - 1; g[size - 2][c] = ' '; }
        else { ex = 0; ey = c; g[c][1] = ' '; }

        addZoneMechanics(g, c, size, zone, stage, exitDir);
        g[c][c] = 'S';
        g[ey][ex] = 'E';

        String[] rows = new String[size];
        for (int y = 0; y < size; y++) rows[y] = new String(g[y]);
        return new LevelBlueprint(name, rows, startAngleFor(exitDir), noteFor(zone, stage, exitDir));
    }

    private static void generateIterativeDFS(char[][] g, int sx, int sy, int size, Random rand) {
        List<int[]> stack = new ArrayList<>();
        stack.add(new int[]{sx, sy});
        g[sy][sx] = ' ';

        int[][] dirs = {{0, -2}, {2, 0}, {0, 2}, {-2, 0}};

        while (!stack.isEmpty()) {
            int[] curr = stack.get(stack.size() - 1);
            int x = curr[0];
            int y = curr[1];

            List<Integer> indices = new ArrayList<>(Arrays.asList(0, 1, 2, 3));
            Collections.shuffle(indices, rand);

            boolean found = false;
            for (int i : indices) {
                int nx = x + dirs[i][0];
                int ny = y + dirs[i][1];

                if (nx > 0 && nx < size - 1 && ny > 0 && ny < size - 1 && g[ny][nx] == '#') {
                    g[ny][nx] = ' ';
                    g[y + dirs[i][1] / 2][x + dirs[i][0] / 2] = ' ';
                    stack.add(new int[]{nx, ny});
                    found = true;
                    break;
                }
            }
            if (!found) stack.remove(stack.size() - 1);
        }
    }

    private static void addZoneMechanics(char[][] g, int c, int size, int zone, int stage, int exitDir) {
        if (zone == 1) return;
        if (zone == 2) {
            place(g, c - 3, c - 3, 'b');
            place(g, c + 3, c + 3, 'B');
            if (stage >= 3) {
                place(g, c + 3, c - 3, 'o');
                place(g, c - 3, c + 3, 'O');
            }
        } else if (zone == 3) {
            sprinkleWalls(g, c, size, 'F', 5 + stage);
        } else if (zone == 4) {
            place(g, c - 3, c, 'P');
            place(g, c, c - 3, 'Z');
            place(g, c + 3, c, 'G');
            if (stage >= 5) place(g, c, c + 3, 'P');
        } else if (zone == 5) {
            sprinkleWalls(g, c, size, 'I', 4 + stage);
            place(g, c - 3, c - 3, 'Q');
            place(g, c + 3, c + 3, 'C');
        } else if (zone == 6) {
            place(g, c - 3, c, 'D');
            place(g, c + 3, c, 'D');
            sprinkleWalls(g, c, size, 'K', 3 + stage / 2);
        }
    }

    private static void sprinkleWalls(char[][] g, int c, int size, char ch, int count) {
        int placed = 0;
        Random rand = new Random(size * 123L);
        while (placed < count) {
            int rx = rand.nextInt(size - 2) + 1;
            int ry = rand.nextInt(size - 2) + 1;
            if (Math.abs(rx - c) <= 2 && Math.abs(ry - c) <= 2) continue;
            if (g[ry][rx] == '#') {
                g[ry][rx] = ch;
                placed++;
            }
            if (placed > 100) break; // Safety
        }
    }

    private static void place(char[][] g, int x, int y, char ch) {
        if (y > 0 && y < g.length - 1 && x > 0 && x < g[y].length - 1) g[y][x] = ch;
    }

    private static float startAngleFor(int exitDir) {
        if (exitDir == 0) return (float) (-Math.PI / 2);
        if (exitDir == 1) return 0f;
        if (exitDir == 2) return (float) (Math.PI / 2);
        return (float) Math.PI;
    }

    private static String noteFor(int zone, int stage, int exitDir) {
        String dir = exitDir == 0 ? "kuzey" : exitDir == 1 ? "doğu" : exitDir == 2 ? "güney" : "batı";
        return "Maze Runner tarzı merkez hub. 4 ana kapı dış halkalara açılır; çıkış " + dir + " çeperindedir. Zone " + zone + "-" + stage + " mekanikleri aktiftir.";
    }

    public static final class LevelBlueprint {
        public final String name;
        public final String[] grid;
        public final float startAngle;
        public final String mechanicNote;

        public LevelBlueprint(String name, String[] grid, float startAngle, String note) {
            this.name = name;
            this.grid = grid;
            this.startAngle = startAngle;
            this.mechanicNote = note;
        }
    }
}
