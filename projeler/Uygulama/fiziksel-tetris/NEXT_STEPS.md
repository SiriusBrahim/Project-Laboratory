# Fiziksel Tetris / Pentomino + Soma Küpü — Sonraki Adımlar

Aşağıdaki sıra kaynaklardaki fikirlerden ve açık geometrik sorunlardan türetilmiştir; kullanıcı onayı olmadan ürün/üretim kararı sayılmaz.

## 1. Ana ürün kolunu seç
Fiziksel Tetris'in satır temizleme mekaniği ile Soma/Pentomino statik geometrik bulmacasını ayrı alternatifler olarak değerlendir. İlk prototip için hangisinin hedeflendiğini belirle.

## 2. Geometri şartnamesi hazırla
- Soma Küpü'nün 27 birim küp / 3×3×3 ilişkisini koru.
- Pentomino'nun 12×5=60 kareden oluşan klasik 2B yapısını açıkça tanımla.
- 2B parçaların 3B küp parçalarına dönüşmesi gerekiyorsa kalınlık ve birim hücreyi tanımla.
- Her hedef şeklin hacmini ve hangi parça alt kümesini kullanacağını yaz.
- Soma ve Pentomino parçalarının aynı fiziksel sette birlikte kullanılabilirliğini varsayma; hesapla.

## 3. Bir ilk görev seç ve çözülebilirliğini kanıtla
Parça koordinatlarını, izin verilen döndürme/yansıtma hareketlerini ve hedef hücreleri tanımla. Backtracking/exact-cover benzeri yerleşim aramasıyla en az bir çözüm bul; çözülemeyen görev kartını yayımlama.

## 4. Fiziksel standart belirle
Geometri doğrulandıktan sonra birim ölçü, kalınlık, tolerans, malzeme, renk, bağlantı ve üretim yöntemini seç. 2×2×2 cm, PLA, ahşap veya mıknatıs gibi önceki önerileri kullanıcı seçimi olmadan sabitleme.

## 5. Düşük maliyetli prototip üret
Önce tek görev için karton/LEGO/ahşap/3D baskı gibi seçeneklerden birini test et. Montaj, parça dayanımı, kullanım kolaylığı ve çözümün fiziksel uygulanabilirliğini kaydet.

## 6. Oyun kurallarını ve görev sistemini tamamla
Oyuncu sayısı, süre, kazanma koşulu, ipucu, zorluk derecesi, görev kartı biçimi ve genişleme setlerini belirle.

## 7. Fiziksel Tetris kolu devam ederse ayrı mekanik prototip yap
Satır temizleme ve parçanın kısmi ayrılması sorununu Soma/Pentomino tasarımından ayrı ele al. Mıknatıs, servo, sensör veya LED önerilerini ancak gereksinim ve güvenilirlik testi sonrasında karşılaştır.
