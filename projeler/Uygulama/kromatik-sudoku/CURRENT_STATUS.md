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

## 2026-12-24 geometri kabul notu

Python terminalindeki son deneme yalnızca 81 taban karesi + dört yüzde 81 üçgen = 405 yüzey hücresi özetini ve hücre veri alanlarını yazdırdı. Kullanıcı bu çıktının istediği sonucu vermediğini açıkça belirtti. Bu nedenle 405 sayısı kabul edilmiş nihai oyun topolojisi veya tamamlanmış geometri değildir; geometri üreticisi hâlâ doğrulanmamış prototip aşamasındadır.
