# Kromatik Piramit Sudoku — 405 Hücreli Geometri

- **Tür:** Python tabanlı geometrik model / 2D–3D bulmaca altyapısı
- **Durum:** Geometri spesifikasyonu tanımlandı; Sudoku kural sistemi ve oynanış henüz kesinleştirilmedi.
- **Geliştirme tercihi:** Önce sayısal geometri ve terminal çıktısı; PNG üretimi temel teslimat değildir.

## 1. Tahta Topolojisi

Model, merkezde bir kare yüz ve çevresinde dört üçgen yüzden oluşan beş yüzlü piramit açınımını kullanır. Her yüz 9×9 hücre içerir:

| Yüz | Hücre ID aralığı | Hücre sayısı |
|---|---:|---:|
| Merkez | 1–81 | 81 |
| Üst | 82–162 | 81 |
| Alt | 163–243 | 81 |
| Sol | 244–324 | 81 |
| Sağ | 325–405 | 81 |
| **Toplam** | **1–405** | **405** |

Hücre kimlikleri yüz aralıkları boyunca benzersiz ve sabittir. Hücre sıralaması, yüzün kendi 9×9 yerel koordinatlarıyla deterministik olarak eşleşmelidir.

## 2. Hücre Veri Sözleşmesi

Her hücre aşağıdaki alanları taşımalıdır:

- `id`: 1–405 aralığında benzersiz kimlik.
- `type`: hücre geometrisi/türü.
- `face`: `center`, `top`, `bottom`, `left`, `right`.
- `layer`: ilgili yüz üzerindeki katman/halkasal sıra.
- `position`: yüz içindeki satır-sütun veya yerel koordinat.
- `orientation`: hücrenin yüz ve komşuluk sistemine göre yönelimi.
- `center`: hücre merkezinin koordinatı.
- `vertices`: hücre köşe koordinatları.
- `color`: hücreye atanmış renk; makine tarafından işlenebilir RGB/hex biçimi.

Geometri modeli ile çizim/renderer katmanı ayrılmalıdır. Python terminal çıktısı hücre kimliği, yüz, katman, konum, yönelim, merkez, köşeler ve rengi denetlenebilir biçimde göstermelidir.

## 3. Uygulama Sırası

1. Beş yüzün koordinat sistemlerini ve yüzler arası dönüşüm matrislerini tanımla.
2. 405 hücreyi deterministik biçimde üret.
3. Her hücrenin merkezini ve köşe koordinatlarını hesapla.
4. Aynı yüz ve komşu yüzler arasındaki hücre komşuluklarını çıkar.
5. Geometri doğrulamalarını yaz: benzersiz ID, yüz başına 81 hücre, geçerli köşe sayısı, çakışma/boşluk kontrolleri.
6. Terminalde tablo/ASCII görünümü ve makine tarafından okunabilir JSON çıktısı üret.
7. Ancak geometri doğrulandıktan sonra Sudoku/renk kısıtlarını tanımla.

## 4. Henüz Karar Verilmemiş Kurallar

- Sayı havuzunun ve yüzler arası sayı tekrarının kesin kuralı.
- Satır, sütun, bölge ve yüzler arası komşuluk kısıtları.
- Renklerin yalnızca görsel katman mı yoksa çözüm kısıtı mı olduğu.
- Piramit katlanınca hangi hücrelerin fiziksel olarak komşu kabul edileceği.
- Bulmaca üretimi, çözüm doğrulama ve zorluk derecelendirme algoritmaları.

## 5. Önceki Tasarım Notu

Önceki taslakta geçen “her üçgen yüz 9 hücre” ve “1–27 sayı havuzu” yaklaşımı, 405 hücreli 5×81 geometriyle aynı spesifikasyon değildir. Bu eski fikir güncel geometriye otomatik olarak karıştırılmamalıdır; oyun kuralları ayrı bir karar kaydıyla kesinleştirilmelidir.

## 6. Kabul Kriterleri

- Toplam hücre sayısı tam olarak 405 olmalı.
- Her yüz tam olarak 81 hücre içermeli.
- ID aralıkları çakışmamalı ve eksiksiz 1–405 kümesini oluşturmalı.
- Her hücre zorunlu veri sözleşmesi alanlarını taşımalı.
- Aynı girdiden aynı geometri ve aynı hücre sıralaması üretilmeli.
- Geometri testi, renderer veya PNG üretimine ihtiyaç duymadan çalışmalı.

## Archive v2 kaynak kaydı

Sekiz sohbet / 178 mesajlık Gemini ve ChatGPT tasarım geçmişi [`sources/`](./sources/) altında; tarihsel kaynak indeksi [`sources/ARCHIVE_README.md`](./sources/ARCHIVE_README.md) dosyasında korunur. Bu kayıt, mevcut 405 hücreli geometri spesifikasyonunun, açık Sudoku kural kararlarının veya oynanabilirliğin yerine geçmez.
