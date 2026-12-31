package com.iz.labirent;

import java.util.HashMap;
import java.util.Map;

public final class ZoneData {
    public static final int TOTAL_LEVELS = 48;

    private static final Map<Integer, LevelBlueprint> BLUEPRINTS = new HashMap<>();

    static {
        register(0, "Merkez Cekirdek", new String[]{
                "#########",
                "#   #   #",
                "# # # # #",
                "# #   # #",
                "### S   #",
                "# #   ###",
                "# # #   #",
                "#   ###E#",
                "#########"
        }, "Merkezde 4 ana kapi. Ilk cikis guneydoguya akar.");

        register(1, "Dort Yol", new String[]{
                "###########",
                "#    #    #",
                "# ## # ## #",
                "# #     # #",
                "# #     # #",
                "#    S    #",
                "###     ###",
                "#     #   #",
                "# ### ### #",
                "#       #E#",
                "###########"
        }, "Kavsak okuma. Yan yollar gorunur, cikis tek hatti takip eder.");

        register(2, "Kilitli Koridor", new String[]{
                "#############",
                "#     #     #",
                "# ### # ### #",
                "# #       # #",
                "# # ##### # #",
                "#   # S #   #",
                "#####   #####",
                "#     #     #",
                "# ### # ### #",
                "# #       # #",
                "# ##### ### #",
                "#          E#",
                "#############"
        }, "Uzun metrik rota. Donus noktalarinda karar netlesir.");

        register(3, "Labirent Esigi", new String[]{
                "###############",
                "#      #      #",
                "# #### # #### #",
                "# #         # #",
                "# # ###S### # #",
                "#   #     #   #",
                "### # ### # ###",
                "#   # # # #   #",
                "# ### # # ### #",
                "#       #    E#",
                "###############"
        }, "Merkezden cikan rota iki defa geri donus ister.");

        for (int i = 4; i < TOTAL_LEVELS; i++) {
            LevelBlueprint generated = buildGenerated(i);
            BLUEPRINTS.put(i, generated);
        }
    }

    private ZoneData() {
    }

    public static LevelBlueprint get(int index) {
        LevelBlueprint existing = BLUEPRINTS.get(index);
        if (existing != null) return existing;
        return new LevelBlueprint("Guvenli Gecit", new String[]{"#####", "#S E#", "#####"}, "Varsayilan harita.");
    }

    public static void register(int index, String name, String[] grid, String note) {
        BLUEPRINTS.put(index, new LevelBlueprint(name, grid, note));
    }

    private static LevelBlueprint buildGenerated(int index) {
        int zone = index / 8 + 1;
        int stage = index % 8 + 1;
        int size = 11 + zone * 2 + (stage / 3) * 2;
        if (size % 2 == 0) size++;
        int c = size / 2;
        char[][] grid = new char[size][size];
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) grid[y][x] = '#';
        }

        for (int i = 1; i < size - 1; i++) {
            grid[c][i] = ' ';
            grid[i][c] = ' ';
        }
        for (int ring = 2; ring < c; ring += 2) {
            int min = c - ring;
            int max = c + ring;
            for (int x = min; x <= max; x++) {
                grid[min][x] = ' ';
                grid[max][x] = ' ';
            }
            for (int y = min; y <= max; y++) {
                grid[y][min] = ' ';
                grid[y][max] = ' ';
            }
            grid[min][c + 1] = '#';
            grid[c - 1][max] = '#';
            grid[max][c - 1] = '#';
            grid[c + 1][min] = '#';
        }

        int side = index % 4;
        int ex = c;
        int ey = c;
        if (side == 0) ey = 0;
        else if (side == 1) ex = size - 1;
        else if (side == 2) ey = size - 1;
        else ex = 0;
        if (ex == 0 || ex == size - 1) {
            for (int x = Math.min(ex, c); x <= Math.max(ex, c); x++) grid[c][x] = ' ';
            ey = c;
        } else {
            for (int y = Math.min(ey, c); y <= Math.max(ey, c); y++) grid[y][c] = ' ';
            ex = c;
        }
        grid[c][c] = 'S';
        grid[ey][ex] = 'E';

        String[] rows = new String[size];
        for (int y = 0; y < size; y++) rows[y] = new String(grid[y]);
        return new LevelBlueprint("Merkez Kacis " + zone + "-" + stage, rows, "Merkezden 4 ana koridorlu halka labirent.");
    }

    public static final class LevelBlueprint {
        public final String name;
        public final String[] grid;
        public final String mechanicNote;

        public LevelBlueprint(String name, String[] grid, String mechanicNote) {
            this.name = name;
            this.grid = grid;
            this.mechanicNote = mechanicNote;
        }
    }
}
