# Proje Geçmişi — Kromatik Sudoku

## 2026-06-05 — Full GDD ve ilk piramit
Kullanıcı MVP/faz yol haritası değil, full oyun tasarımı istedi. İlk GDD renk fazları, hayalet hücre, zincir, çift tahta, tersine dünya, zaman çarkı, ipuçları, oyun modları, başarımlar, liderlik, ekonomi ve üretim pipeline'ını içeriyordu. İlk geometri 45 hücreli, 9 katmanlı piramit ve beş mantık bölgesiydi. Kullanıcı 1–9 sayı havuzunu korumayı, tekrarları tüm tahta yerine tanımlı katman/hat/bölgelerde sınırlamayı tartıştı.

Kullanıcı büyük üçgenlerin birleşerek tek mega üçgen oluşturmasını istedi. Son tarif: altta üç büyük üçgen, üstte bir büyük üçgen; her biri 9 küçük üçgen hücre; toplam 36 aktif hücre. A üst, B alt-sol, C alt-sağ, D alt-orta ters yönlü. Pasif hücre fikrinden vazgeçildi.

## 2026-08-15 — Geliştirilmiş B
Kullanıcı A: 9×9'u piramit yüzeyine sarma, B: üçgen yüzler, C: taban + modifikatör seçeneklerini karşılaştırdı. Önceki 4 üçgenli plana en uygun Geliştirilmiş B seçilerek matematiğin geometri öncesinde kilitlenmesi istendi.

## 2026-09-25 — Açılmış piramit şablonu
Kullanıcı kare taban ve dört üçgen yüzlü piramidi 2D açınım halinde istedi. Her üçgen yüz 9×9 küçük üçgen, kare taban 9×9 kare; hücrelere kısa ID. Kenarların eşitliği ve her yüzün 9 büyük üçgen × 9 küçük hücre hiyerarşisi talep edildi.

## 2026-11-06 — Python hücre geometrisi
Kullanıcı hücre merkezlerine sayı yerleştiren kodda hata bildirdi. PNG export istemedi; oyun altyapısı için Python terminalinde geometriyi görmek istedi. Bir deneme 81 taban karesi + dört yüzde 81'er üçgen = 405 hücre özetledi; kullanıcı yalnız özet aldığını ve sonucu istemediği gibi bulduğunu belirtti.
