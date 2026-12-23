# Mevcut Durum — Kromatik Sudoku

## Kaynaklardaki tasarım varlıkları
- Full GDD: renk fazları, hayalet/zincir/çift tahta/ters dünya, zaman çarkı, ipuçları, modlar, başarımlar, leaderboard, ekonomi.
- 36 aktif hücreli mega üçgen: dört büyük üçgen × dokuz küçük hücre; A üst, B alt-sol, C alt-sağ, D alt-orta ters; pasif hücre yok; sayı havuzu 1–9.
- Açılmış 3D piramit: kare taban ve dört üçgen yüz; her yüzde ve tabanda 9×9 hücre; hücre ID'leri.
- Python terminal geometri üretimi ve hücre merkezi/vertices veri modeli denemesi.

## Ayrı topolojiler
36 hücreli oyun tahtası ile 405 yüzey hücreli açınım aynı model değil. Ortak kenar hücreleri, yüz üyelikleri ve benzersiz hücre sayısı netleştirilmeden birleştirilmemeli.

## Doğrulanmayanlar
Hücre koordinatları, kenar eşleşmeleri, adjacency/constraint grafiği, tekil çözüm üreten solver, oyun build'i ve testler doğrulanmadı.
