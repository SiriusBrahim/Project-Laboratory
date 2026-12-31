"""9x9 kare tabanli piramit acinimi: terminalde vektorel, ayrica PNG ciktisi.

- PNG uretimi icin harici kutuphane gerekmez; yalnizca standart kutuphane
  (zlib + struct) kullanilir.
- Terminal cizimi ANSI renk kodu KULLANMAZ: hucreler yalnizca cizgi olarak
  cizilir; her terminalde, IDE cikti penceresinde ve yonlendirilmis
  ciktilarda ayni gorunur.
- PNG ciktisi (PNG_KAYDET=True) yuksek cozunurluklu, kenarlari yumusatilmis
  (anti-aliased) ve SAYDAM zeminli (alfa kanalli RGBA) olarak kaydedilir;
  oyun motorunda sprite olarak dogrudan kullanilabilir. PNG_DOLGULU=True ise hucreler
  RENK_TOHUMU=21 dizisiyle ayni renklerle boyanir; False ise cizgisel
  siyah-beyaz cizilir.
- Oyun altyapisi icin 405 hucrenin koordinatlarini `hucreler` listesinde
  uretir.

Calistirma:
    python piramit.py

Baska bir Python dosyasindan kullanma:
    from piramit import hucreleri_olustur
    hucreler = hucreleri_olustur()
"""

from __future__ import annotations

import math
import os
import random
import shutil
import struct
import zlib
from typing import Iterable

# ------------------------------------------------------------
# AYARLAR
# ------------------------------------------------------------
N = 9
NUMARA_BASLANGICI = 1
ID_TABLOLARINI_GOSTER = False  # True: tum 405 ID'yi bolum bolum yazdirir
TERMINAL_GOSTER = True         # False: terminal onizlemesini atlar

# --- PNG ciktisi ---
PNG_KAYDET = True
PNG_DOSYA_ADI = "piramit_acinimi.png"  # Betigin yanina kaydedilir
PNG_OLCEK = 1200               # Kare goruntunun kenar uzunlugu (piksel)
PNG_DOLGULU = False            # True: hucreler renkli; False: cizgisel

# --- Renkler (yalnizca PNG_DOLGULU icin kullanilir) ---
RENK_TOHUMU = 21
ARKA_PLAN = (154, 151, 165)
KARE_RENK_1 = (245, 245, 245)
KENAR_RENGI = (45, 43, 52)
RENK_PALETI = [
    (12, 192, 223),   # turkuaz
    (0, 191, 99),     # yesil
    (126, 217, 87),   # acik yesil
    (193, 255, 114),  # limon yesili
    (255, 222, 89),   # sari
    (255, 145, 77),   # turuncu
    (255, 49, 49),    # kirmizi
    (226, 169, 241),  # pembe
    (94, 23, 235),    # mor
]

KOK3 = math.sqrt(3.0)
UCGEN_YUKSEKLIGI_BIRIM = KOK3 / 2.0


def ortalama(noktalar: Iterable[tuple[float, float]]) -> tuple[float, float]:
    noktalar = list(noktalar)
    return (
        sum(p[0] for p in noktalar) / len(noktalar),
        sum(p[1] for p in noktalar) / len(noktalar),
    )


def hucre_kaydi(
    hucre_id: int,
    tur: str,
    yuz: str,
    katman: int,
    sira: int,
    koseler: list[tuple[float, float]],
    yon: str,
) -> dict:
    merkez = ortalama(koseler)
    return {
        "id": hucre_id,
        "type": tur,                 # "square" veya "triangle"
        "face": yuz,                 # center, top, bottom, left, right
        "layer": katman,             # Karede satir; ucgende 1..N katmani
        "position": sira,            # Satir/katman icindeki sira
        "orientation": yon,          # kare, up veya down
        "center": {"x": merkez[0], "y": merkez[1]},
        "vertices": [{"x": x, "y": y} for x, y in koseler],
    }


def ucgen_yuzu_hucreleri(
    yuz: str,
    baslangic: tuple[float, float],
    u: tuple[float, float],
    v: tuple[float, float],
    ilk_id: int,
) -> list[dict]:
    """Bir kenar yuzunu 9 katmanda toplam 81 eskenar ucgene boler.

    P(i,j) = baslangic + i*u + j*v.
    u ve v birim uzunluktadir; aralarindaki aci 60 veya 120 derecedir.
    Hucreler yalnizca i + j <= N bolgesini doldurur; bu yuzden her yuz,
    kenar uzunlugu N birim olan tek bir eskenar ucgendir.
    """
    ox, oy = baslangic
    ux, uy = u
    vx, vy = v

    def P(i: int, j: int) -> tuple[float, float]:
        return (ox + i * ux + j * vx, oy + i * uy + j * vy)

    sonuc: list[dict] = []
    hucre_id = ilk_id

    for katman in range(N):
        satirdaki_hucreler = []

        # Birinci yonelimdeki ucgenler
        for i in range(N - katman):
            poligon = [P(i, katman), P(i + 1, katman), P(i, katman + 1)]
            satirdaki_hucreler.append((ortalama(poligon), poligon, "up"))

        # Ters yonelimdeki ucgenler
        for i in range(N - katman - 1):
            poligon = [
                P(i + 1, katman),
                P(i, katman + 1),
                P(i + 1, katman + 1),
            ]
            satirdaki_hucreler.append((ortalama(poligon), poligon, "down"))

        # Taban kenari boyunca sirala: her katmanda 17, 15, ..., 1 hucre.
        satirdaki_hucreler.sort(
            key=lambda item: item[0][0] * ux + item[0][1] * uy
        )

        for sira, (_, poligon, yon) in enumerate(satirdaki_hucreler, start=1):
            sonuc.append(
                hucre_kaydi(
                    hucre_id, "triangle", yuz, katman + 1,
                    sira, poligon, yon
                )
            )
            hucre_id += 1

    return sonuc


def hucreleri_olustur() -> list[dict]:
    """405 hucrenin oyun tarafinda kullanilabilecek geometrisini dondurur.

    Koordinat sistemi:
      - Merkezdeki kare: x=0..9, y=0..9
      - x saga, y asagi dogru artar.
      - Her kucuk ucgenin kenari 1 birimdir.
    """
    hucreler: list[dict] = []
    hucre_id = NUMARA_BASLANGICI

    # 1) Merkezdeki 9x9 kare (1-81), satir satir.
    for satir in range(N):
        for sutun in range(N):
            x0, y0 = float(sutun), float(satir)
            koseler = [
                (x0, y0), (x0 + 1, y0),
                (x0 + 1, y0 + 1), (x0, y0 + 1),
            ]
            hucreler.append(
                hucre_kaydi(
                    hucre_id, "square", "center", satir + 1,
                    sutun + 1, koseler, "square"
                )
            )
            hucre_id += 1

    h = UCGEN_YUKSEKLIGI_BIRIM

    # 2-5) Kenar yuzleri: ust, alt, sol, sag (82-405).
    yuzler = (
        ("top",    (0.0, 0.0),       (1.0, 0.0), (0.5, -h)),
        ("bottom", (0.0, float(N)),  (1.0, 0.0), (0.5,  h)),
        ("left",   (0.0, 0.0),       (0.0, 1.0), (-h,   0.5)),
        ("right",  (float(N), 0.0),  (0.0, 1.0), ( h,   0.5)),
    )
    for yuz_adi, baslangic, u, v in yuzler:
        yuz = ucgen_yuzu_hucreleri(yuz_adi, baslangic, u, v, hucre_id)
        hucreler.extend(yuz)
        hucre_id += len(yuz)

    beklenen_toplam = 5 * N * N
    if len(hucreler) != beklenen_toplam:
        raise RuntimeError(f"{beklenen_toplam} hucre bekleniyordu, {len(hucreler)} olustu.")
    beklenen_idler = list(range(NUMARA_BASLANGICI, NUMARA_BASLANGICI + beklenen_toplam))
    if [h["id"] for h in hucreler] != beklenen_idler:
        raise RuntimeError("Hucre ID'leri sirali veya benzersiz degil.")

    return hucreler


# ------------------------------------------------------------
# ORTAK CIZGI YARDIMCILARI
# ------------------------------------------------------------
def bresenham_noktalari(x0: int, y0: int, x1: int, y1: int) -> list[tuple[int, int]]:
    """Bresenham cizgi algoritmasi; cizgi uzerindeki pikselleri dondurur."""
    dx = abs(x1 - x0)
    sx = 1 if x0 < x1 else -1
    dy = -abs(y1 - y0)
    sy = 1 if y0 < y1 else -1
    hata = dx + dy
    noktalar: list[tuple[int, int]] = []
    while True:
        noktalar.append((x0, y0))
        if x0 == x1 and y0 == y1:
            break
        e2 = 2 * hata
        if e2 >= dy:
            hata += dy
            x0 += sx
        if e2 <= dx:
            hata += dx
            y0 += sy
    return noktalar


def _yuz_sinirlari() -> list[list[tuple[float, float]]]:
    """Merkez kare ve dort eskenar ucgenin dis sinirlari (mantik koordinat)."""
    h9 = N * UCGEN_YUKSEKLIGI_BIRIM
    return [
        # Merkez kare
        [(0.0, 0.0), (float(N), 0.0), (float(N), float(N)), (0.0, float(N))],
        # Ust ucgen
        [(0.0, 0.0), (float(N), 0.0), (N / 2.0, -h9)],
        # Alt ucgen
        [(0.0, float(N)), (float(N), float(N)), (N / 2.0, float(N) + h9)],
        # Sol ucgen
        [(0.0, 0.0), (0.0, float(N)), (-h9, N / 2.0)],
        # Sag ucgen
        [(float(N), 0.0), (float(N), float(N)), (float(N) + h9, N / 2.0)],
    ]


# ------------------------------------------------------------
# TERMINAL CIZIMI (RENK KODU ICERMEZ)
# ------------------------------------------------------------
def cizgi_ciz(raster, x0, y0, x1, y1):
    """Raster uzerine ince (1 piksel) cizgi cizer."""
    for px, py in bresenham_noktalari(x0, y0, x1, y1):
        if 0 <= py < len(raster) and 0 <= px < len(raster[0]):
            raster[py][px] = True


def kalin_cizgi(raster, x0, y0, x1, y1):
    """Raster uzerine kalin cizgi cizer (yuz sinirlari icin)."""
    for px, py in bresenham_noktalari(x0, y0, x1, y1):
        for cy in (-1, 0, 1):
            for cx in (-1, 0, 1):
                qx, qy = px + cx, py + cy
                if 0 <= qy < len(raster) and 0 <= qx < len(raster[0]):
                    raster[qy][qx] = True


def terminal_rasteri_olustur(hucreler: list[dict], genislik: int):
    """Tum acinimi yalnizca cizgilerden olusan bir rastera donusturur.

    Hucreler boyanmaz; her hucrenin kenari ince cizgiyle,
    yuz sinirlari kalin cizgiyle cizilir.
    """
    min_koor = -N * UCGEN_YUKSEKLIGI_BIRIM
    max_koor = N + N * UCGEN_YUKSEKLIGI_BIRIM
    aralik = max_koor - min_koor

    yukseklik = genislik
    bosluk = 2
    olcek = (genislik - 2 * bosluk - 1) / aralik

    def donustur(p):
        x, y = p
        px = round(bosluk + (x - min_koor) * olcek)
        py = round(bosluk + (y - min_koor) * olcek)
        return px, py

    raster = [[False for _ in range(genislik)] for _ in range(yukseklik)]

    # 1) Hucre kenarlari (ince cizgi).
    for hucre in hucreler:
        koseler = [
            donustur((nokta["x"], nokta["y"]))
            for nokta in hucre["vertices"]
        ]
        for i in range(len(koseler)):
            x0, y0 = koseler[i]
            x1, y1 = koseler[(i + 1) % len(koseler)]
            cizgi_ciz(raster, x0, y0, x1, y1)

    # 2) Yuz sinirlari (kalin cizgi).
    for poligon in _yuz_sinirlari():
        koseler = [donustur((x, y)) for x, y in poligon]
        for i in range(len(koseler)):
            x0, y0 = koseler[i]
            x1, y1 = koseler[(i + 1) % len(koseler)]
            kalin_cizgi(raster, x0, y0, x1, y1)

    return raster


def terminalde_goster(raster):
    """Iki piksel satirini tek terminal satirinda yari blokla gosterir."""
    cikti = []
    yukseklik = len(raster)
    genislik = len(raster[0])

    for y in range(0, yukseklik, 2):
        ust_satir = raster[y]
        alt_satir = raster[y + 1] if y + 1 < yukseklik else [False] * genislik
        satir = []
        for x in range(genislik):
            ust = ust_satir[x]
            alt = alt_satir[x]
            if ust and alt:
                satir.append("█")
            elif ust:
                satir.append("▀")
            elif alt:
                satir.append("▄")
            else:
                satir.append(" ")
        cikti.append("".join(satir))

    print("\n".join(cikti))


# ------------------------------------------------------------
# PNG CIKTISI (SAF STANDART KUTUPHANE: zlib + struct)
# ------------------------------------------------------------
def _png_parca(tip: bytes, veri: bytes) -> bytes:
    """PNG parcasi (chunk): uzunluk + tip + veri + CRC32."""
    return (
        struct.pack(">I", len(veri))
        + tip
        + veri
        + struct.pack(">I", zlib.crc32(tip + veri) & 0xFFFFFFFF)
    )


def png_kaydet(yol: str, pikseller: list[bytearray], genislik: int, yukseklik: int):
    """RGBA (8 bit/kanal, saydam zemin) PNG dosyasi yazar. Harici kutuphane gerekmez."""
    ham = bytearray()
    for satir in pikseller:
        ham.append(0)            # satir filtresi: yok
        ham.extend(satir)
    sikistirilmis = zlib.compress(bytes(ham), 9)

    ihdr = struct.pack(">IIBBBBB", genislik, yukseklik, 8, 6, 0, 0, 0)  # 6 = RGBA
    with open(yol, "wb") as dosya:
        dosya.write(b"\x89PNG\r\n\x1a\n")
        dosya.write(_png_parca(b"IHDR", ihdr))
        dosya.write(_png_parca(b"IDAT", sikistirilmis))
        dosya.write(_png_parca(b"IEND", b""))


def poligon_doldur(pikseller: list[bytearray], poligon: list[tuple[float, float]], renk: tuple[int, int, int]):
    """Even-odd (cift-tek) kuraliyle poligon doldurur.

    poligon: [(x, y) float piksel koordinatlari].
    """
    yukseklik = len(pikseller)
    genislik = len(pikseller[0]) // 4
    ys = [p[1] for p in poligon]
    y_min = max(0, int(math.floor(min(ys))))
    y_max = min(yukseklik - 1, int(math.ceil(max(ys))))
    n = len(poligon)
    blok = bytes((renk[0], renk[1], renk[2], 255))

    for py in range(y_min, y_max + 1):
        y = py + 0.5
        kesisimler = []
        for i in range(n):
            x0, y0 = poligon[i]
            x1, y1 = poligon[(i + 1) % n]
            if (y0 <= y < y1) or (y1 <= y < y0):
                kesisimler.append(x0 + (y - y0) * (x1 - x0) / (y1 - y0))
        if not kesisimler:
            continue
        kesisimler.sort()
        satir = pikseller[py]
        for k in range(0, len(kesisimler) - 1, 2):
            xs = max(0, int(math.ceil(kesisimler[k] - 0.5)))
            xe = min(genislik - 1, int(math.floor(kesisimler[k + 1] - 0.5)))
            if xs <= xe:
                bas = xs * 4
                son = (xe + 1) * 4
                satir[bas:son] = blok * (xe - xs + 1)


def _cizgi_isaretle(maske: list[bytearray], x0, y0, x1, y1, kalinlik: int):
    """Supersample maskesi uzerine verilen kalinlikta cizgi cizer."""
    yuk = len(maske)
    gen = len(maske[0])
    yarim = kalinlik // 2
    for px, py in bresenham_noktalari(x0, y0, x1, y1):
        for cy in range(-yarim, kalinlik - yarim):
            for cx in range(-yarim, kalinlik - yarim):
                qx, qy = px + cx, py + cy
                if 0 <= qx < gen and 0 <= qy < yuk:
                    maske[qy][qx] = 1


def png_rasteri(hucreler: list[dict], kenar: int, dolgulu: bool) -> list[bytearray]:
    """Acinimi RGB rastera cizer: (istenirse) renkli dolgu + yumusatilmis cizgiler.

    Kenarlar 2x ornekleme (supersampling) ile cizilir ve asagi orneklenerek
    yumusatilir (anti-aliasing).
    """
    min_koor = -N * UCGEN_YUKSEKLIGI_BIRIM
    max_koor = N + N * UCGEN_YUKSEKLIGI_BIRIM
    aralik = max_koor - min_koor
    bosluk = max(4, round(kenar * 0.02))
    olcek = (kenar - 2 * bosluk) / aralik

    def px(p):
        return (
            bosluk + (p[0] - min_koor) * olcek,
            bosluk + (p[1] - min_koor) * olcek,
        )

    # 1) Saydam zemin: tum pikseller (0, 0, 0, 0).
    pikseller = [bytearray(kenar * 4) for _ in range(kenar)]

    # 2) Hucre dolgulari (RENK_TOHUMU=21 dizisiyle, hucre id sirasinda).
    if dolgulu:
        rng = random.Random(RENK_TOHUMU)
        for hucre in hucreler:
            if hucre["type"] == "square":
                renk = (
                    KARE_RENK_1
                    if (hucre["layer"] + hucre["position"]) % 2 == 0
                    else ARKA_PLAN
                )
            else:
                renk = rng.choice(RENK_PALETI)
            poligon = [px((n["x"], n["y"])) for n in hucre["vertices"]]
            poligon_doldur(pikseller, poligon, renk)

    # 3) Kenar cizgileri: 2x supersample maskesi.
    S = 2
    ss_gen = kenar * S
    maske = [bytearray(ss_gen) for _ in range(ss_gen)]
    olcek_ss = olcek * S

    def px_ss(p):
        return (
            round(bosluk * S + (p[0] - min_koor) * olcek_ss),
            round(bosluk * S + (p[1] - min_koor) * olcek_ss),
        )

    # Hucre kenarlari (ince).
    for hucre in hucreler:
        koseler = [px_ss((n["x"], n["y"])) for n in hucre["vertices"]]
        adet = len(koseler)
        for i in range(adet):
            x0, y0 = koseler[i]
            x1, y1 = koseler[(i + 1) % adet]
            _cizgi_isaretle(maske, x0, y0, x1, y1, 2)

    # Yuz sinirlari (kalin).
    for poligon in _yuz_sinirlari():
        koseler = [px_ss(p) for p in poligon]
        adet = len(koseler)
        for i in range(adet):
            x0, y0 = koseler[i]
            x1, y1 = koseler[(i + 1) % adet]
            _cizgi_isaretle(maske, x0, y0, x1, y1, 6)

    # 4) Maskeyi asagi ornekle ve kenar rengini alfa kanaliyla karistir.
    for y in range(kenar):
        ust = maske[2 * y]
        alt = maske[2 * y + 1]
        satir = pikseller[y]
        for x in range(kenar):
            say = ust[2 * x] + ust[2 * x + 1] + alt[2 * x] + alt[2 * x + 1]
            if say == 0:
                continue
            alfa = say / 4.0
            i = x * 4
            mevcut_a = satir[i + 3] / 255.0
            yeni_a = alfa + mevcut_a * (1.0 - alfa)
            if yeni_a <= 0.0:
                continue
            for kanal in range(3):
                mevcut = satir[i + kanal] / 255.0
                cizgi = KENAR_RENGI[kanal] / 255.0
                yeni = (cizgi * alfa + mevcut * mevcut_a * (1.0 - alfa)) / yeni_a
                satir[i + kanal] = int(round(yeni * 255.0))
            satir[i + 3] = int(round(yeni_a * 255.0))

    return pikseller


def png_cikti_yolu() -> str:
    try:
        klasor = os.path.dirname(os.path.abspath(__file__))
    except NameError:
        klasor = os.getcwd()
    return os.path.join(klasor, PNG_DOSYA_ADI)


# ------------------------------------------------------------
# OZET / TABLO YARDIMCILARI
# ------------------------------------------------------------
def id_tablolarini_yaz(hucreler: list[dict]):
    bolumler = ["center", "top", "bottom", "left", "right"]
    adlar = {
        "center": "MERKEZ KARE",
        "top": "UST UCGEN",
        "bottom": "ALT UCGEN",
        "left": "SOL UCGEN",
        "right": "SAG UCGEN",
    }
    for bolum in bolumler:
        secilen = [h for h in hucreler if h["face"] == bolum]
        print(f"\n{adlar[bolum]} ({secilen[0]['id']}-{secilen[-1]['id']})")
        for katman in range(1, N + 1):
            ids = [str(h["id"]).rjust(3) for h in secilen if h["layer"] == katman]
            print(" ".join(ids))


def main():
    hucreler = hucreleri_olustur()

    # 1) PNG ciktisi
    if PNG_KAYDET:
        yol = png_cikti_yolu()
        pikseller = png_rasteri(hucreler, PNG_OLCEK, PNG_DOLGULU)
        png_kaydet(yol, pikseller, PNG_OLCEK, PNG_OLCEK)
        print(f"PNG kaydedildi: {yol} ({PNG_OLCEK}x{PNG_OLCEK} piksel, saydam zemin)")

    # 2) Terminal onizlemesi (vektorel, renksiz)
    if TERMINAL_GOSTER:
        terminal_genisligi = shutil.get_terminal_size((100, 40)).columns
        onizleme_genisligi = max(60, min(terminal_genisligi - 2, 120))
        print("\n9x9 KARE PIRAMIT ACINIMI | VEKTOREL TERMINAL ONIZLEMESI")
        print("Renk kodu kullanilmaz; her terminal ve IDE cikti penceresinde gorunur.\n")
        raster = terminal_rasteri_olustur(hucreler, onizleme_genisligi)
        terminalde_goster(raster)

    print("\nHUCRE OZETI")
    bolum_sayisi = N * N
    print(f"Merkez kare : {NUMARA_BASLANGICI}-{NUMARA_BASLANGICI + bolum_sayisi - 1} ({bolum_sayisi} kare)")
    bas = NUMARA_BASLANGICI + bolum_sayisi
    for ad, yuz_adi in (("Ust yuz", "top"), ("Alt yuz", "bottom"), ("Sol yuz", "left"), ("Sag yuz", "right")):
        bitis = bas + bolum_sayisi - 1
        print(f"{ad:<12}: {bas}-{bitis} ({bolum_sayisi} ucgen)")
        bas = bitis + 1
    print(f"Toplam      : {len(hucreler)} hucre")
    print("\nOyun verisi: `hucreler` listesinde her hucre icin id, type, face, layer, position, orientation, center ve vertices alanlari bulunur.")

    if ID_TABLOLARINI_GOSTER:
        id_tablolarini_yaz(hucreler)


if __name__ == "__main__":
    main()