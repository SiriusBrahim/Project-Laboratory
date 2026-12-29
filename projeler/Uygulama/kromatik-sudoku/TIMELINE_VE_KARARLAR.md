---
kaynaklar: "Gemini ve ChatGPT"
proje: "kromatik-sudoku"
guncelleme_tarihi: "2026-12-29"
---

# Kromatik Sudoku — Zaman Çizelgesi ve Karar Takibi

| Tarih | Kaynak | Kullanıcı talebi / karar |
|---|---|---|
| 05–06.06.2026 | Gemini + ChatGPT | Klasik Sudoku'dan farklı piramit Kromatik Sudoku; tam sürüm tasarımı, MVP/faz planı olmadan. Üçgen hücreleri bölme, 1–9 sayı aralığı ve büyük üçgenlerde rakam tekrarı üzerinde çalışıldı. |
| 14.08.2026 | Gemini | Üç olası tahta tasarımı için konsept görsel/prompt alternatifleri: 9×9 yüzeye sarma, üçgen yüz hücreleri, taban+modifikatör. Bunlar alternatif önerilerdir. |
| 15.08.2026 | ChatGPT | Kullanıcı üç alternatiften geliştirilmiş B çözümünü seçip ayrıntılandırılmasını istedi; erken modelde yüz başına 9 üçgen hücre vardı. |
| 31.08.2026 | Gemini | Piramit açınımı ve üçgen yüzlerin bölünmesi üzerinde iterasyon; kullanıcı her üçgen kenarda tam 9 hücre olması gerektiğini tekrar tekrar düzeltti. |
| 25.09.2026 | Gemini + ChatGPT | Dört eşit üçgen yan yüz, 9×9 kare taban, her üçgen yüzde 9 büyük üçgen ve her büyük üçgende 9 küçük hücre talebi; kısa hücre kodları istendi. |
| 06–07.11.2026 | ChatGPT | Python ile hücre geometrisi/verisi üretimi denendi. Terminalde 81 kare + 4×81 üçgen = 405 hücre özeti çıktı; kullanıcı bu çıktının istediği sonucu vermediğini belirtti. |

## Kaynak toplamı
Gemini: 4 sohbet / 74 mesaj. ChatGPT: 4 sohbet / 104 mesaj. Toplam: 8 sohbet / 178 mesaj.

## Sınır notu
08.11.2026 Triangle koordinat hesabı ve 10.11.2026 bilye-ritim fikri Kromatik Sudoku'ya ait değildir; ayrı projelere bağlanmıştır. Geometri modeli ve Sudoku kısıtlarının son doğrulaması açık kalır.
