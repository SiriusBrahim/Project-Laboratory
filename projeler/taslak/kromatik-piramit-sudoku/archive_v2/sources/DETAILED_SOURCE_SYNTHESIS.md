# Kromatik Sudoku — Ayrıntılı Ham Kaynak Sentezi

## Doğrudan kaynak envanteri

### Gemini — 4 sohbet / 74 mesaj
- 05–06.06.2026 — `2026-06-05_piramit-sudoku-full.md` — 7 mesaj — `https://gemini.google.com/app/723a6995419af0b7`.
- 14.08.2026 — `2026-08-14_pyramid-with-game.md` — 3 mesaj — `https://gemini.google.com/app/2985fd30d9a70214`.
- 31.08.2026 — `2026-08-31_ucgen-piramit-hayir.md` — 55 mesaj — `https://gemini.google.com/app/b7bd9e543677cb12`.
- 25.09.2026 — `2026-09-25_ucgen-kare-kucuk.md` — 9 mesaj — `https://gemini.google.com/app/a120f40537a5aa7a`.

### ChatGPT — 4 sohbet / 104 mesaj
- 05–06.06.2026 — Kromatik Sudoku Tasarımı — 37 mesaj — `6a22fc35-c550-83eb-b019-4e829e33a26f`.
- 15.08.2026 — Kromatik Sudoku Projesi — 15 mesaj — `6a7faced-88b0-83eb-9ae4-ab6a92103553`.
- 25.09–22.10.2026 — Piramit Şablonu Oluşturma — 14 mesaj — `6ab6d05d-4458-83eb-9ed9-83fb2e8c11b7`.
- 06–07.11.2026 — Kod Hatası Düzeltme — 38 mesaj — `6aee3f23-a4e8-83eb-852f-e5f6d37cdd72`.

## Kullanıcının doğrudan ifade ettiği tasarım kararları
- Klasik Sudoku'dan farklı piramit Kromatik Sudoku.
- Tam sürüm tasarımı; MVP/faz planı olmadan.
- Kare taban ve dört eşit üçgen yan yüz.
- 1–9 sayı aralığı ve büyük üçgen içindeki sayıların farklı olması.
- Hücrelerin üçgen yüzlerde sistematik bölünmesi ve kısa kodlarla adlandırılması.
- Sonraki geometri talebi: her yüz 9 büyük üçgene, her büyük üçgen 9 küçük hücreye ayrılmalı; taban 9×9 olmalı.

## Geometri evrimi ve çözülmemiş nokta
15.08.2026'da kullanıcı üç alternatiften geliştirilmiş B çözümünü seçti; bu erken açıklamada yüz başına 9 küçük üçgen hücre (36 yan hücre) vardı. 25.09.2026'da daha ince bölünme istendi: yüz başına 9 büyük üçgen ve her büyük üçgende 9 küçük hücre; taban 9×9. 06.11.2026 terminal denemesinde merkez kare 81, dört yüzün her biri 81, toplam 405 hücre özeti üretildi. Kullanıcı bu çıktının istediği sonucu vermediğini söyledi; dolayısıyla başarılı geometri/veri üretimi kanıtı değildir.

## Aynı ZIP klasöründe bulunup ayrı projelere ayrılan sohbetler
- 10.11.2026 Gemini `2026-11-10_oyun-midi-bilyenin.md` — 1 mesaj — bilye düşüşü ve ritim/müzik eşleştirme; ayrı `mermer-ritim-oyunu`.
- 08.11.2026 ChatGPT Triangle / Üçgen Oyunu — 8 mesaj — eşkenar üçgende paralel çizgi/koordinat hesabı; ayrı `triangle-oyunu`.

Bu iki kaynak Kromatik Sudoku'nun doğrudan kaynak sayısına dahil değildir. Aynı eski klasörde bulunmaları aynı ürün olduklarını kanıtlamaz. Ham sohbetlerde PDF, TXT, görsel ve Python eklerine referans vardır; tüm ekler GitHub'a kopyalanmamıştır.


## 2026-12-31 — Ek dosya provenansı ve çalıştırılabilirlik notu

- `sources/Kromatik Sudoku_260605_193059.txt` ile `sources/external_sources/Kromatik Sudoku_260605_193059-62c76e214876aab9.txt` GitHub'da aynı blob kimliğine sahiptir; içerikleri aynıdır. İki yol iki ayrı benzersiz ek olarak sayılmamalıdır.
- `sources/script2.py` proje ağacında bulunur ancak `sources/EXTERNAL_SOURCES.md` manifestinde listelenmemiştir. Bu dosyanın kaynak sohbet/ek ile provenansı ayrıca açıklığa kavuşturulmalıdır.
- `script2.py`, aynı dizinde `piramit_acinimi.png` dosyasını açmaya çalışır. Bu tam yolda dosya bulunmamaktadır; benzer isimli görsel `sources/external_sources/` altındadır ve farklı dosya adına sahiptir. Bu nedenle scriptin mevcut arşiv düzeninde çalıştığı varsayılamaz. Kod bu denetimde çalıştırılmamıştır.
- Manifestteki yedi harici kaynak kaydı, `sources/external_sources/` altındaki yedi dosyayla eşleşir. Bu sayım, manifest dışındaki `script2.py` ve kök dizindeki yinelenen TXT kopyasını içermez.
