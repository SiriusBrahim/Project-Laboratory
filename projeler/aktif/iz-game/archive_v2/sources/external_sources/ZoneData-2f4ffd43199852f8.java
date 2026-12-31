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
        }, 0f, "Merkezde 4 ana kapi. Sadece guneydogu acik. Ilk adim.");

        register(1, "Dort Yol", new String[]{
                "###########",
                "#    #    #",
                "# ## # ## #",
                "# #     # #",
                "# # ### # #",
                "#    S    #",
                "### # # ###",
                "#   # #   #",
                "# ### ### #",
                "#       #E#",
                "###########"
        }, 0f, "Kavsak okuma. 3 yanlis, 1 dogru. Temel karar mekanigi.");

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
        }, 0f, "Uzun metrik rota. Donus noktalarinda karar netlesir.");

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
        }, 0f, "Merkezden cikan rota iki defa geri donus ister.");

        register(4, "Ilk Koridor", new String[]{
                "###############",
                "#S            #",
                "# ########### #",
                "# #         # #",
                "# # ####### # #",
                "# # #     # # #",
                "# # # ### # # #",
                "# #   # #   # #",
                "# ##### ##### #",
                "#            E#",
                "###############"
        }, 0f, "Uzun tek hat. Sabir testi, hizli gecis cezalandirilmaz.");

        register(5, "Dort Yol 2", new String[]{
                "###########",
                "#S  #  #  #",
                "# #     # #",
                "# # #  # E#",
                "###########"
        }, (float) (Math.PI / 2), "Kisa hafiza testi. Dogru yol ortadan.");

        register(6, "Kor Kavsak", new String[]{
                "#############",
                "#S  #   #   #",
                "# # # # # # #",
                "#     #   #E#",
                "#############"
        }, (float) Math.PI, "Kor noktali kavsak. Geri donus mekanigi tanitilir.");

        register(7, "Sinir Kapisi", new String[]{
                "###############",
                "#S            #",
                "####### #######",
                "      #E#      ",
                "      ###      "
        }, 0f, "Escape Room gecisi. Duvar kayarak Zone 2'yi acar.");

        register(8, "Mavi Koridor", new String[]{
                "#############",
                "#S#         #",
                "# # ####### #",
                "#   #      E#",
                "##### #######"
        }, 0f, "Dar gecit. Duvar rengi mavi, sakinlestirici.");

        register(9, "Iki Yon", new String[]{
                "###############",
                "#S#  b  #     #",
                "#   ### # ### #",
                "###   # B #  E#",
                "###############"
        }, 0f, "Aynali simetri. Sag yol dogru, sol yol dongu tuzagi.");

        register(10, "Disli Gecidi", new String[]{
                "#################",
                "#S              #",
                "####### ####### #",
                "      # #     #E#",
                "      ###     ###"
        }, 0f, "Genis acili donus. Disli duvar yapisi.");

        register(11, "Hava Kilidi", new String[]{
                "###########",
                "#S        #",
                "### #######",
                "  # #      ",
                "  # #  ####",
                "  #   #  E#",
                "  #########"
        }, 0f, "Daralan koridor. Haptic darbe burada ilk kez aktif.");

        register(12, "Tuzakli Yol", new String[]{
                "###############",
                "#S            #",
                "# ####### ### #",
                "# #     # #  E#",
                "#   ###   #####",
                "#######        "
        }, 0f, "Gorunurde cikmaz, gizli gecit var.");

        register(13, "Es Zamanli", new String[]{
                "#############",
                "#S  # o #  E#",
                "# #   O   # #",
                "#   #   #   #",
                "#############"
        }, 0f, "X-pattern. Kosegen izlenim veren kare kararlar.");

        register(14, "Doner Duvar", new String[]{
                "#################",
                "#S              #",
                "####### #########",
                "      # #        ",
                "      # #  ######",
                "      #   #    E#",
                "      ##########"
        }, 0f, "Spiral sonu. Donusler ust uste biner.");

        register(15, "Sistem Devresi", new String[]{
                "###################",
                "#S  #     #     # #",
                "# # # ### # ### # #",
                "# #   #   #   #  E#",
                "###################"
        }, 0f, "Zone 3 kapisi. 3 paralel koridor, ortasi dogru.");

        register(16, "Agir Kapi", new String[]{
                "###################",
                "#S  #       #     #",
                "# # # ##### # ### #",
                "# #   #   #   #  E#",
                "###################"
        }, 0f, "Ilk basinc odasi. Gorunurluk yuzde 80, duvarlar soluk.");

        register(17, "Basinc Odasi", new String[]{
                "###################",
                "#S    #     #     #",
                "##### # ### # ### #",
                "#     #   #   #  E#",
                "###################"
        }, 0f, "Arkadan duvar kapanma simulasyonu baslar.");

        register(18, "Dar Gecit", new String[]{
                "###################",
                "#S  #   #   #     #",
                "# # #F# # # # ### #",
                "#   #   #   #   #E#",
                "###################"
        }, 0f, "1-blok genisliginde dar koridorlar.");

        register(19, "Kapanan Duvar", new String[]{
                "###################",
                "#S      #       # #",
                "####### # ##### # #",
                "#       #     #  E#",
                "###################"
        }, 0f, "Yanlis adimda geri itme. Zamana karsi yaris.");

        register(20, "Geri Sayim", new String[]{
                "###################",
                "#S  #  Q  #     # #",
                "# # ##### # ### # #",
                "# #     #   #   #E#",
                "###################"
        }, 0f, "Adim sayisi sinirli. Her kare kritik.");

        register(21, "Cift Blok", new String[]{
                "###################",
                "#S    #       #   #",
                "# ### # ##### # # #",
                "#   #   #   #   #E#",
                "###################"
        }, 0f, "Iki paralel blok mekanizmasi senkronize hareket eder.");

        register(22, "Mekanik Kafes", new String[]{
                "###################",
                "#S  #   #   #   # #",
                "# # # # # # # # # #",
                "#   #   #   #   #E#",
                "###################"
        }, 0f, "Kafes yapi. Sadece belirli kareler guvenli.");

        register(23, "Dusus Boslugu", new String[]{
                "###################",
                "#S                #",
                "####### ####### ###",
                "      # #     #  E#",
                "      ###     #####"
        }, (float) Math.PI, "Zone 4 gecisi. Asagi kapak acilir hissi.");

        register(24, "Soluk Hat", new String[]{
                "#####################",
                "#S  P #     #     #  #",
                "### # # # # # # # #  #",
                "#   #   #   #   #   E#",
                "#####################"
        }, 0f, "Ilk illuzyon. Duvarlar yuzde 55 soluk, hayalet izler.");

        register(25, "Kopuk Kuyruk", new String[]{
                "#####################",
                "#S      #     #     #",
                "####### # ### # ### #",
                "#     #   #   #    E#",
                "#####################"
        }, 0f, "Kuyruk efekti. Arkadaki duvarlar kaybolur.");

        register(26, "Donmus Iz", new String[]{
                "#####################",
                "#S Z#   #   #   #   #",
                "# # # # # # # # # # #",
                "#   #   #   #   #  E#",
                "#####################"
        }, 0f, "Oyuncu izi donar, haritada kalir.");

        register(27, "Illuzyon Esigi", new String[]{
                "#####################",
                "#S      #       #   #",
                "####### # ##### # # #",
                "#       #     #    E#",
                "#####################"
        }, 0f, "Sahte isaretler. Gercek cikis gizli.");

        register(28, "Ghost Gecidi", new String[]{
                "#####################",
                "#S  G #     #     # #",
                "# ### # ### # ### # #",
                "#   #   #   #   #  E#",
                "#####################"
        }, 0f, "Hayalet duvarlar. Gorunur ama gecilebilir hissi.");

        register(29, "Sahte Rota", new String[]{
                "#####################",
                "#S  #   #   #   #   #",
                "# # # # # # # # # # #",
                "#   #   #   #   #  E#",
                "#####################"
        }, 0f, "Simetrik labirent. Ayni odaya donme hissi.");

        register(30, "Parazit Odasi", new String[]{
                "#####################",
                "#S   P    #       # #",
                "######### # ##### # #",
                "#         #       #E#",
                "#####################"
        }, 0f, "Ekran paraziti. Harita anlik kaybolur.");

        register(31, "Frekans Merkezi", new String[]{
                "#####################",
                "#S  #     #     #   #",
                "# # # ### # ### # # #",
                "# #   #   #   #   #E#",
                "#####################"
        }, 0f, "Zone 5 gecisi. 4 yonlu ritim ezberi.");

        register(32, "Beyaz Esik", new String[]{
                "#######################",
                "#S        #       #   #",
                "######### # ##### # # #",
                "#         #       #  E#",
                "#######################"
        }, 0f, "Av sahasi baslangici. Duvarlar neredeyse gorunmez.");

        register(33, "Nabiz Odasi", new String[]{
                "#######################",
                "#S  #       #       # #",
                "# # # ##### # ##### # #",
                "#   #       #       #E#",
                "#######################"
        }, 0f, "Nabiz efekti. Duvarlar periyodik olarak gorunur.");

        register(34, "Sessiz Koridor", new String[]{
                "#######################",
                "#S          #       # #",
                "########### # ##### # #",
                "#           #       #E#",
                "#######################"
        }, 0f, "Ses yok. Sadece haptic ve gorsel.");

        register(35, "Kirik Blok", new String[]{
                "#######################",
                "#S    #     #     #   #",
                "# ### # ### # ### # # #",
                "#   #   #   #   #   #E#",
                "#######################"
        }, 0f, "Kirik duvarlar. Bazi duvarlar gecilebilir hissi.");

        register(36, "Capa Noktasi", new String[]{
                "#######################",
                "#S   C  #       #     #",
                "####### # ##### # ### #",
                "#       #       #    E#",
                "#######################"
        }, 0f, "Guvenli noktalar. Silicilerden kacis alanlari.");

        register(37, "Gorunmez Gecit", new String[]{
                "#######################",
                "#S  #   #   #   #   # #",
                "# # #I# # # # # # # # #",
                "#   #   #   #   #   #E#",
                "#######################"
        }, 0f, "Tamamen gorunmez koridorlar.");

        register(38, "Av Sahasi", new String[]{
                "#######################",
                "#S        #       #   #",
                "######### # ##### # # #",
                "#         #       #  E#",
                "#######################"
        }, 0f, "Siliciler aktif. Kacis odakli.");

        register(39, "Kor Cekirdek", new String[]{
                "#######################",
                "#S                  # #",
                "################### # #",
                "#                   #E#",
                "#######################"
        }, (float) (-Math.PI / 2), "Mutlak sessizlik. Zone 6'ya gecis.");

        register(40, "Dis Halka", new String[]{
                "###########################",
                "#S        #       #       #",
                "######### # ##### # ##### #",
                "#         #       #      E#",
                "###########################"
        }, 0f, "Ilk kor alan. Duvarlar yuzde 22, sadece haptic.");

        register(41, "Son Hazirlik", new String[]{
                "###########################",
                "#S  #       #       #     #",
                "# # # ##### # ##### # ### #",
                "#   #       #       #    E#",
                "###########################"
        }, 0f, "Haptic ritim ogretisi. Duvara carpma feedback verir.");

        register(42, "Birlesen Raylar", new String[]{
                "###########################",
                "#S    #     #     #     # #",
                "# ### # ### # ### # ### # #",
                "#   #   #   #   #   #   #E#",
                "###########################"
        }, 0f, "Raylar birlesir. Tek dogru yol var.");

        register(43, "Karma Koridor", new String[]{
                "###########################",
                "#S      #       #       # #",
                "####### # ##### # ##### # #",
                "#       #       #       #E#",
                "###########################"
        }, 0f, "Karmasik kavsak. Haptic navigasyon zorunlu.");

        register(44, "Izlerin Mezari", new String[]{
                "###########################",
                "#S D#   #   #   #   #   # #",
                "# # # # # # # # # # # # # #",
                "#   #   #   #   #   #   #E#",
                "###########################"
        }, 0f, "Tum izler kaybolur. Bellek yonlendirmesi.");

        register(45, "Sifir Hatti", new String[]{
                "###########################",
                "#S        #       #       #",
                "######### # ##### # ##### #",
                "#         #       #      E#",
                "###########################"
        }, 0f, "Son duz hat. Hizli haptic dizisi.");

        register(46, "Merkez Kapisi", new String[]{
                "###########################",
                "#S  #     #     #     #   #",
                "# # # ### # ### # ### # # #",
                "# #   #   #   #   #   #  E#",
                "###########################"
        }, 0f, "Anahtar oda. Tum halkalarin kilidi acilir.");

        register(47, "MUTLAK CIKIS", new String[]{
                "###############################",
                "#S                            #",
                "  ##### ############### #####  ",
                "# #   # #      #      # #   # #",
                "# # # # # ########### # # # # #",
                "#   #   # #    E    # #   #   #",
                "##### ### # ####### # ### #####",
                "#         #         #         #",
                "###############################"
        }, 0f, "Megalith finali. Tum duvarlar 3sn neon beyaz parlar.");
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
