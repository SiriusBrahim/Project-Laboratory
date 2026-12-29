# Kromatik Sudoku — Mevcut Durum

## Kaynaklardan doğrulanan çalışma
- 2026-06-05: Klasik Sudoku'dan farklı piramit tabanlı tam oyun tasarımı istendi.
- 2026-08-14 ve 2026-08-31: Kare tabanlı piramit, dört üçgen yüz ve görsel/topolojik yapı üzerine çalışıldı.
- 2026-09-25: Dört üçgen yüzlü kare tabanlı piramidin 2D açınımı ve hücre adlandırması talep edildi.
- 2026-11-06: Hücre merkezlerine sayı yerleştiren kod çıktısının geometriye uygun düzeltilmesi istendi.

## Kritik topoloji ayrımı
Kaynaklarda 36 etkin hücreli dört büyük üçgen yaklaşımı ile 9×9 merkez kare + dört 81 hücreli üçgen yüzden oluşan 405 hücreli açınım farklı tasarım denemeleridir. Aynı tahta topolojisiymiş gibi birleştirilmemelidir. 2026-12-24 kabul notuna göre son 405 hücre denemesi istenen sonucu vermemiştir; nihai tahta/solver doğrulanmış değildir.

## Sınır düzeltmesi
Bilye/ritim oyunu ve bağımsız üçgen koordinat deneyi bu projeden ayrılmıştır; ayrı klasörleri README'de bağlantılıdır.

Nihai hücre topolojisi, solver doğruluğu, son geometri, çalışan oyun kodu, build ve test durumu bağımsız olarak doğrulanmamıştır.