# Kararlar — Kromatik Sudoku

## Kullanıcı kararları
- Klasik kare Sudoku yerine piramit/üçgen geometri.
- 36 hücreli tasarımda dört büyük üçgen tek mega üçgen oluşturur; altta üç, üstte bir.
- Her büyük üçgen 9 küçük hücre; toplam 36 aktif hücre; pasif hücre yok.
- A üst, B alt-sol, C alt-sağ, D alt-orta ters yönlü.
- Sayı havuzu 1–9; tekrar kısıtları tüm tahta değil tanımlı yüz/hat/bölge bazında.
- Önce iş planı ve geometri; geometri kilitlenmeden kod/puzzle üretimi değil.
- Daha sonraki altyapı talebi: PNG yerine programatik hücre verisi ve Python terminal görünümü.

## Ayrı tasarım sürümleri
1. 45 hücreli 9 katmanlı ilk GDD.
2. 36 aktif hücreli dört üçgen mega üçgen.
3. 405 yüzey hücreli kare taban + dört üçgen yüz açınımı.

Bunlar aynı topoloji değildir. Nihai oyun modeli ve 2D/3D ilişki açık karara ihtiyaç duyar.
