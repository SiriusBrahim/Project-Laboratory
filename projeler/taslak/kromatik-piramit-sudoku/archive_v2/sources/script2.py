import os
from PIL import Image, ImageDraw, ImageFont

betik_dizini = os.path.dirname(os.path.abspath(__file__))
resim_yolu = os.path.join(betik_dizini, "piramit_acinimi.png")

img = Image.open(resim_yolu)
draw = ImageDraw.Draw(img)

W, H = img.size

# Font ayarı (Okunabilirlik için boyut 11)
try:
    font = ImageFont.truetype("arial.ttf", 11)
except:
    font = ImageFont.load_default()

# --- GÖRSELİN PİKSEL PARAMETRELERİ ---
# Ortadaki kare bloğunun kenarları (9 kat * 50px kuralına göre):
# Kare bloğu tuval genişliğinin ve yüksekliğinin tam ortasındadır.
KARE_GENISLIK = W * 0.366  # Görseldeki 9x9 kare matrisinin kapladığı alan oranı
kare_sol_x = (W - KARE_GENISLIK) / 2.0
kare_ust_y = (H - KARE_GENISLIK) / 2.0

hucre_a = KARE_GENISLIK / 9.0  # Bir küçük üçgen tabanı / kare boyutu
hucre_h = hucre_a * (3**0.5) / 2.0  # Bir küçük eşkenar üçgenin yüksekliği

sayi_sayac = 1


def sayi_yaz(x, y, metin):
    metin_str = str(metin)
    bbox = draw.textbbox((0, 0), metin_str, font=font)
    w_txt = bbox[2] - bbox[0]
    h_txt = bbox[3] - bbox[1]
    draw.text(
        (x - w_txt / 2, y - h_txt / 2), metin_str, fill="black", font=font
    )


# ==========================================
# 1. ORTADAKİ KARE MATRİS (1 - 81)
# ==========================================
for satir in range(9):
    for sutun in range(9):
        cx = kare_sol_x + (sutun + 0.5) * hucre_a
        cy = kare_ust_y + (satir + 0.5) * hucre_a
        sayi_yaz(cx, cy, sayi_sayac)
        sayi_sayac += 1

# ==========================================
# 2. ÜST ÜÇGEN KANAT (82 - 162)
# ==========================================
# Kat 1 (kareye en yakın, 17 üçgen) -> Kat 9 (tepe, 1 üçgen)
for kat in range(1, 10):
    # Katın dikey merkez Y koordinatı
    cy = kare_ust_y - (kat - 0.5) * hucre_h
    # Kat genişliğinde kaç adet üçgünlük hücre var (en alt katta 17 adım)
    adet = 19 - 2 * kat
    sol_x = (W / 2.0) - ((adet - 1) * hucre_a / 4.0)

    for i in range(adet):
        cx = sol_x + (i * hucre_a / 2.0)
        sayi_yaz(cx, cy, sayi_sayac)
        sayi_sayac += 1

# ==========================================
# 3. ALT ÜÇGEN KANAT (163 - 243)
# ==========================================
kare_alt_y = kare_ust_y + KARE_GENISLIK
for kat in range(1, 10):
    cy = kare_alt_y + (kat - 0.5) * hucre_h
    adet = 19 - 2 * kat
    sol_x = (W / 2.0) - ((adet - 1) * hucre_a / 4.0)

    for i in range(adet):
        cx = sol_x + (i * hucre_a / 2.0)
        sayi_yaz(cx, cy, sayi_sayac)
        sayi_sayac += 1

# ==========================================
# 4. SOL ÜÇGEN KANAT (244 - 324)
# ==========================================
for kat in range(1, 10):
    cx = kare_sol_x - (kat - 0.5) * hucre_h
    adet = 19 - 2 * kat
    ust_y = (H / 2.0) - ((adet - 1) * hucre_a / 4.0)

    for i in range(adet):
        cy = ust_y + (i * hucre_a / 2.0)
        sayi_yaz(cx, cy, sayi_sayac)
        sayi_sayac += 1

# ==========================================
# 5. SAĞ ÜÇGEN KANAT (325 - 405)
# ==========================================
kare_sag_x = kare_sol_x + KARE_GENISLIK
for kat in range(1, 10):
    cx = kare_sag_x + (kat - 0.5) * hucre_h
    adet = 19 - 2 * kat
    ust_y = (H / 2.0) - ((adet - 1) * hucre_a / 4.0)

    for i in range(adet):
        cy = ust_y + (i * hucre_a / 2.0)
        sayi_yaz(cx, cy, sayi_sayac)
        sayi_sayac += 1

# Çıktıyı kaydet
cikti_yolu = os.path.join(betik_dizini, "numarali_piramit_TAM_OTURAN.png")
img.save(cikti_yolu)
print(f"İşlem bitti! Toplam yerleştirilen sayı: {sayi_sayac - 1}")