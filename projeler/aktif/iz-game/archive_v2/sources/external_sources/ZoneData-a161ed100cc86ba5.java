package com.iz.labirent;

import java.util.HashMap;
import java.util.Map;

public final class ZoneData {
    public static final int TOTAL_LEVELS = 48;
    private static final Map<Integer, LevelBlueprint> BLUEPRINTS = new HashMap<>();

    static {
        // ZONE 1: UYANIS (0-7) - Temel hareket ve hub mantigi
        register(0, "Merkez Cekirdek", new String[]{
                "#########",
                "#   #   #",
                "# # # # #",
                "# #   # #",
                "### S ###",
                "# #   # #",
                "# # # # #",
                "#   #  E#",
                "#########"
        }, 0f, "Merkezdesin. 4 kapi var ama sadece biri cikisa gider.");

        register(1, "Dort Yol", new String[]{
                "###########",
                "#    #    #",
                "# ## # ## #",
                "# #     # #",
                "### ### ###",
                "#    S    #",
                "### ### ###",
                "# #     # #",
                "# ## # ## #",
                "#    #   E#",
                "###########"
        }, 0f, "Koridorlar uzadi. Yonunu sasmamaya basla.");

        register(2, "Kilitli Hub", new String[]{
                "#############",
                "#     #     #",
                "# ### # ### #",
                "# #       # #",
                "# # ##### # #",
                "# # #   # # #",
                "### # S # ###",
                "# # #   # # #",
                "# # ##### # #",
                "# #       # #",
                "# ### # ### #",
                "#     #    E#",
                "#############"
        }, 0f, "Merkez korunakli. Dis halkada tur atmalisin.");

        register(3, "Labirent Esigi", new String[]{
                "###############",
                "#      #      #",
                "# #### # #### #",
                "# #         # #",
                "# # ####### # #",
                "# # #     # # #",
                "### #  S  # ###",
                "# # #     # # #",
                "# # ####### # #",
                "# #         # #",
                "# #### # #### #",
                "#      #     E#",
                "###############"
        }, 0f, "Merkezden uzaklastikca duvarlar daraliyor.");

        register(4, "Cevre Yolu", new String[]{
                "###########",
                "#         #",
                "# ####### #",
                "# #     # #",
                "# #  S  # #",
                "# #     # #",
                "# ####### #",
                "#         #",
                "#######E###"
        }, 0f, "Cikis kuzeyde baslayip guneyde biten bir hat.");

        register(5, "Kritik Karar", new String[]{
                "#############",
                "#  #  #  #  #",
                "#           #",
                "### # # # ###",
                "#     S     #",
                "### # # # ###",
                "#           #",
                "#  #  #  # E#",
                "#############"
        }, 0f, "Cok fazla sutun var. Izini kaybetme.");

        register(6, "Spiral Merkez", new String[]{
                "###############",
                "#             #",
                "# ########### #",
                "# #         # #",
                "# # ####### # #",
                "# # #  S  # # #",
                "# # #     # # #",
                "# # ####### # #",
                "# #         # #",
                "# ########### #",
                "#            E#",
                "###############"
        }, 0f, "Ic ice gecmis halkalar. Maze Runner tarzi.");

        register(7, "Sinir Kapisi", new String[]{
                "###########",
                "#    #    #",
                "# ## # ## #",
                "#    S    #",
                "### # # ###",
                "#   # #   #",
                "### # # ###",
                "#       #E#",
                "###########"
        }, 0f, "Zone 2'ye gecis. Kapi mekanikleri basliyor.");

        // ZONE 2: MEKANIK (8-15) - Kapilar (B, O) ve Anahtarlar (b, o)
        register(8, "Mavi Mantik", new String[]{
                "#############",
                "#b    #     #",
                "### # # # ###",
                "#     S     #",
                "### # # # ###",
                "#     #    B#",
                "#     #    E#",
                "#############"
        }, 0f, "Mavi anahtari bul (b), kapiyi (B) ac.");

        register(9, "Turuncu Carki", new String[]{
                "#############",
                "#o    #     #",
                "### # # # ###",
                "#     S     #",
                "### # # # ###",
                "#     #    O#",
                "#     #    E#",
                "#############"
        }, 0f, "Turuncu anahtar (o) guneyde, kapi (O) cikista.");

        register(10, "Cift Kilit", new String[]{
                "###############",
                "#b    #      o#",
                "### # # # # ###",
                "#      S      #",
                "### # # # # ###",
                "#     #   B O #",
                "#     #     E #",
                "###############"
        }, 0f, "Hem mavi hem turuncu kapiyi acman gerek.");

        register(11, "Sistem Odasi", new String[]{
                "###########",
                "#b  # #  o#",
                "# # # # # #",
                "###  S  ###",
                "# #     # #",
                "# B  #  O #",
                "#    #   E#",
                "###########"
        }, 0f, "Merkeze donup kapilardan gecmelisin.");

        register(12, "Doner Mekanizma", new String[]{
                "#############",
                "#     #     #",
                "# ### # ### #",
                "# #       # #",
                "# #  S b  # #",
                "# #       # #",
                "### # B # ###",
                "#          E#",
                "#############"
        }, 0f, "Anahtar merkezin icinde sakli.");

        register(13, "Karmasik Bag", new String[]{
                "###############",
                "#o  #     #  b#",
                "### # ### # ###",
                "#     # #     #",
                "#  S  # #     #",
                "### # # # # ###",
                "#   B # O #  E#",
                "###############"
        }, 0f, "Ters yonlu anahtarlar.");

        register(14, "Zaman Ayari", new String[]{
                "###########",
                "#    #    #",
                "# ## # ## #",
                "#b   S    #",
                "### # # ###",
                "#   #o#   #",
                "### B O ###",
                "#        E#",
                "###########"
        }, 0f, "Hizli olmalisin.");

        register(15, "Sistem Devresi", new String[]{
                "###############",
                "#b           o#",
                "### ####### ###",
                "#      S      #",
                "### ####### ###",
                "#B           O#",
                "#######E#######"
        }, 0f, "Zone 3'e tam yetkiyle gecis.");

        // ZONE 3: BASINC (16-23) - Fading Walls (F) ve Hareketli Hissiyat
        register(16, "Soluk Hub", new String[]{
                "#########",
                "#   #   #",
                "# F F F #",
                "# F   F #",
                "### S ###",
                "# F   F #",
                "# F F F #",
                "#   #  E#",
                "#########"
        }, 0f, "Duvarlar soluk (F), bazilari gecilebilir.");

        register(17, "Basinc Odasi", new String[]{
                "###########",
                "#F   F   F#",
                "# ####### #",
                "#F   S   F#",
                "# ####### #",
                "#F   F   E#",
                "###########"
        }, 0f, "Daralan bir alan hissi.");

        register(18, "Dar Gecit", new String[]{
                "#############",
                "#F         F#",
                "# ######### #",
                "#F    S    F#",
                "# ######### #",
                "#F         E#",
                "#############"
        }, 0f, "F-duvarlari arasinda hizli kos.");

        register(19, "Kapanan Duvar", new String[]{
                "###############",
                "#F     F     F#",
                "# ### ### ### #",
                "#F     S     F#",
                "# ### ### ### #",
                "#F     F     E#",
                "###############"
        }, 0f, "Cikis her an kapanabilir gibi.");

        register(20, "Geri Sayim", new String[]{
                "###########",
                "#    #    #",
                "# FFFFFFF #",
                "# F  S  F #",
                "# FFFFFFF #",
                "#    #   E#",
                "###########"
        }, 0f, "Merkez bir hapishane.");

        register(21, "Cift Blok", new String[]{
                "#############",
                "#F    F    F#",
                "# F   F   F #",
                "#  F  S  F  #",
                "# F   F   F #",
                "#F    F    E#",
                "#############"
        }, 0f, "Katmanli soluk duvarlar.");

        register(22, "Mekanik Kafes", new String[]{
                "###############",
                "#F F F F F F F#",
                "#             #",
                "#F F F S F F F#",
                "#             #",
                "#F F F F F F E#",
                "###############"
        }, 0f, "Kafesin icinden cikis yolu.");

        register(23, "Dusus Boslugu", new String[]{
                "###########",
                "#    #    #",
                "# FFF S FFF #",
                "#    #    #",
                "### FFF ###",
                "#        E#",
                "###########"
        }, 0f, "Zone 4 gecisi.");

        // ZONE 4: ILLUZYON (24-31) - Shake (P), Freeze (Z), Ghost (G)
        register(24, "Sarsinti", new String[]{
                "#########",
                "#P  #   #",
                "# # # # #",
                "# # S # #",
                "### # ###",
                "#   #   #",
                "#   #  E#",
                "#########"
        }, 0f, "Sarsinti (P) mini mapi bozar.");

        register(25, "Donmus Zaman", new String[]{
                "###########",
                "#    #    #",
                "# Z  #    #",
                "#    S    #",
                "### # # ###",
                "#   # #   #",
                "### # # E #",
                "###########"
        }, 0f, "Donma (Z) izini dondurur.");

        register(26, "Hayalet Iz", new String[]{
                "#############",
                "#G    #     #",
                "# ### # ### #",
                "#     S     #",
                "### # # # ###",
                "#     #    E#",
                "#############"
        }, 0f, "Hayalet iz (G) seni yaniltabilir.");

        register(27, "Illuzyon Hub", new String[]{
                "###############",
                "#P     Z     G#",
                "# ########### #",
                "#      S      #",
                "# ########### #",
                "#            E#",
                "###############"
        }, 0f, "Tum bozulmalar burada.");

        register(28, "Sahte Kapilar", new String[]{
                "###########",
                "#P  # o #  #",
                "# #   O   # #",
                "###  S b  ###",
                "# #   B   # #",
                "#   #   #  E#",
                "###########"
        }, 0f, "Bozulmalar arasinda kilitleri ac.");

        register(29, "Parazit Yolu", new String[]{
                "#############",
                "#P P P P P P#",
                "#           #",
                "#  S        #",
                "#           #",
                "#P P P P P E#",
                "#############"
        }, 0f, "Ekran surekli titriyor.");

        register(30, "Zihin Karisikligi", new String[]{
                "###############",
                "#Z           G#",
                "#   #######   #",
                "#   #  S  #   #",
                "#   #######   #",
                "#P           E#",
                "###############"
        }, 0f, "Maze Runner finaline hazirlik.");

        register(31, "Frekans Merkezi", new String[]{
                "###########",
                "#    #    #",
                "# P Z G P #",
                "#    S    #",
                "# P G Z P #",
                "#    #   E#",
                "###########"
        }, 0f, "Zone 5'e gecis.");

        // ZONE 5: AV SAHASI (32-39) - Invisible (I), Anchor (C), Scan (Q)
        register(32, "Gorunmezlik", new String[]{
                "#########",
                "#I  #   #",
                "# # # # #",
                "# # S # #",
                "### # ###",
                "#   #   #",
                "#   #  E#",
                "#########"
        }, 0f, "Duvarlar gorunmez (I). Dokunarak bul.");

        register(33, "Tarama Hub", new String[]{
                "###########",
                "#I   Q   I#",
                "# ####### #",
                "#    S    #",
                "# ####### #",
                "#I   Q   E#",
                "###########"
        }, 0f, "Tarama (Q) anlik gorus saglar.");

        register(34, "Capa Noktasi", new String[]{
                "#############",
                "#C    #     #",
                "# ### # ### #",
                "#     S     #",
                "### # # # ###",
                "#C    #    E#",
                "#############"
        }, 0f, "Capa (C) kalici iz birakir.");

        register(35, "Sessiz Avci", new String[]{
                "###############",
                "#I  I  I  I  I#",
                "#             #",
                "#I  I  S  I  I#",
                "#             #",
                "#I  I  I  I  E#",
                "###############"
        }, 0f, "Gorus yok, sadece haptic.");

        register(36, "Kirik Blok", new String[]{
                "###########",
                "#I  # #  I#",
                "# # # # # #",
                "###  S  ###",
                "# #     # #",
                "# I  #  I #",
                "#    #   E#",
                "###########"
        }, 0f, "Gorunmez labirent.");

        register(37, "Capa Zinciri", new String[]{
                "#############",
                "#C    C    C#",
                "#           #",
                "#  S        #",
                "#           #",
                "#C    C    E#",
                "#############"
        }, 0f, "Capalari takip et.");

        register(38, "Av Sahasi", new String[]{
                "###############",
                "#I           I#",
                "#   #######   #",
                "#   #  S  #   #",
                "#   #######   #",
                "#I           E#",
                "###############"
        }, 0f, "Tehlikeli ve gorunmez.");

        register(39, "Kor Cekirdek", new String[]{
                "###########",
                "#I I I I I#",
                "#         #",
                "#    S    #",
                "#         #",
                "#I I I I E#",
                "###########"
        }, 0f, "Zone 6'ya mutlak gecis.");

        // ZONE 6: MUTLAK KOR (40-47) - Break (D), Heavy (K) ve Final
        register(40, "Izsiz Yol", new String[]{
                "#########",
                "#D  #   #",
                "# # # # #",
                "# # S # #",
                "### # ###",
                "#   #   #",
                "#   #  E#",
                "#########"
        }, 0f, "Iz bozucu (D) mini mapi kapatir.");

        register(41, "Agir Duvar", new String[]{
                "###########",
                "#K   K   K#",
                "# ####### #",
                "#K   S   K#",
                "# ####### #",
                "#K   K   E#",
                "###########"
        }, 0f, "Agir duvarlar (K) asilamaz.");

        register(42, "Karanlik Hub", new String[]{
                "#############",
                "#D    K    D#",
                "# ### # ### #",
                "#     S     #",
                "### # # # ###",
                "#D    K    E#",
                "#############"
        }, 0f, "Hicbir veri yok.");

        register(43, "Son Raylar", new String[]{
                "###############",
                "#D D D D D D D#",
                "#             #",
                "#D D D S D D D#",
                "#             #",
                "#D D D D D D E#",
                "###############"
        }, 0f, "Sadece sezgi.");

        register(44, "Izlerin Mezari", new String[]{
                "###########",
                "#D  # #  D#",
                "# # # # # #",
                "###  S  ###",
                "# #     # #",
                "# D  #  D #",
                "#    #   E#",
                "###########"
        }, 0f, "Gecmis siliniyor.");

        register(45, "Sifir Hatti", new String[]{
                "#############",
                "#K    K    K#",
                "#           #",
                "#  S        #",
                "#           #",
                "#K    K    E#",
                "#############"
        }, 0f, "Finalden onceki son duzluk.");

        register(46, "Merkez Kapisi", new String[]{
                "###############",
                "#D           D#",
                "#   #######   #",
                "#   #  S  #   #",
                "#   #######   #",
                "#D           E#",
                "###############"
        }, 0f, "Cikis kapisi gorundu.");

        register(47, "MUTLAK CIKIS", new String[]{
                "###############################",
                "#                             #",
                "  ##### ############### #####  ",
                "# #   # #      #      # #   # #",
                "# # # # #      #      # # # # #",
                "#   #   #      S      #   #   #",
                "##### ### #    E    # ### #####",
                "#         #         #         #",
                "###############################"
        }, 0f, "MEGALITH FINAL. Merkezden asagiya (E) in.");
    }

    private ZoneData() {
    }

    public static LevelBlueprint get(int index) {
        LevelBlueprint existing = BLUEPRINTS.get(index);
        if (existing != null) return existing;
        return new LevelBlueprint("Guvenli Gecit", new String[]{"#####", "#S E#", "#####"}, 0f, "Varsayilan harita.");
    }

    private static void register(int index, String name, String[] grid, float startAngle, String note) {
        BLUEPRINTS.put(index, new LevelBlueprint(name, grid, startAngle, note));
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
