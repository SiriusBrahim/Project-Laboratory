# Kromatik Sudoku — Birleşik Zaman Çizelgesi ve Karar Takibi

## Kromatik Sudoku kaynak kronolojisi

| Tarih | Kaynak | Sohbet referansı | Somut konu / karar |
|---|---|---|---|
| 2026-06-05 | ChatGPT | `chatgpt_2026-06-05_kromatik-sudoku-tasar-m.md` | Tam oyun tasarımı talebi; piramit/üçgen bölgeler, sayı sınırı ve büyük üçgenleri küçük hücrelere bölme geometrisi. |
| 2026-06-05 | Gemini | `2026-06-05_piramit-sudoku-full.md` | Klasik Sudoku'dan farklı, piramit biçimli Kromatik Sudoku için tam sürüm tasarımı. |
| 2026-08-14 | Gemini | `2026-08-14_pyramid-with-game.md` | 3D kare tabanlı piramit yüzeyine 9 bant ve hücrelerden oluşan ızgara sarma konsepti. |
| 2026-08-15 | ChatGPT | `chatgpt_2026-08-15_kromatik-sudoku-projesi.md` | Dört büyük üçgen yüzün her birinde dokuz küçük üçgen hücre ve toplam 36 aktif hücre yönelimi; yüz başına 1–9 değerleri ve geometri tabanlı kısıtlar. |
| 2026-08-31 | Gemini | `2026-08-31_ucgen-piramit-hayir.md` | Kullanıcının kendi çizdiği piramit/üçgen tasarımına isim araması. |
| 2026-09-25 | ChatGPT | `chatgpt_2026-09-25_piramit-sablonu-olusturma.md` | Dört üçgen yan yüz ve kare tabanlı piramit açınımı; hücre etiketleri ve eşkenar üçgen geometrisi üzerinde çalışma. |
| 2026-09-25 | Gemini | `2026-09-25_ucgen-kare-kucuk.md` | Dört üçgen yüzlü kare tabanlı piramidin 2D açınımı ve üçgen yüzlerin hücrelere bölünmesi. |
| 2026-11-06 | ChatGPT | `chatgpt_2026-11-06_kod-hatas-duzeltme.md` | Hücre merkezlerine sayı yerleştirme çıktısının düzeltilmesi; 9×9 merkez kare ve dört 81 hücreli üçgen yüzlü 405 hücrelik model talebi. |

## Geometri ve kapsam değişimi

Kaynaklarda birden fazla topoloji görülür: erken piramit/üçgen tasarımı, dört üçgen yüz × dokuz küçük hücre = 36 aktif hücre yönelimi ve daha sonraki kare merkez + dört 81 hücreli yüz = 405 hücre modeli. Bunlar birbirinin yerine geçmez. Nihai oyun tahtası ve kısıt sistemi açıkça seçilmeden solver/puzzle generator tamamlanmış sayılamaz.

## Ayrı tutulması gereken çapraz bağlamlar

- 2026-11-08 tarihli `chatgpt_2026-11-08_triangle-ucgen-oyunu-taslak.md` Triangle / Üçgen Oyunu geometrisiyle ilgilidir; Kromatik Sudoku karar kronolojisine dahil edilmemiştir.
- 2026-11-10 tarihli `2026-11-10_oyun-midi-bilyenin.md` ritimle etkileşimli bilye oyunu fikridir; Kromatik Sudoku'nun kanonik kapsamı sayılmamıştır.

## Eksik kaynaklar ve doğrulama

- İlk oyun görseli/plan dosyaları ve 2026-09-25 referans görseli ZIP dışa aktarımında bulunmamaktadır.
- 2026-11-06 tarihli görsel ek okunabilir kaynak olarak mevcut değildir.
- Bu zaman çizelgesi tasarım evrimini kaydeder; tek bir nihai geometriyi onaylamaz ve çalışan uygulama/solver kanıtı değildir.

## Kaynak sınırı

Sohbet dosya adları ZIP içindeki kaynak kayıtlarına referanstır. Ham sohbet transkriptleri ve eksik görsel ekler GitHub'a yüklenmemiştir.
