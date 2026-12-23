# Sonraki Adımlar — Kromatik Sudoku

1. Nihai oyun tahtasının 36 hücreli model mi, 405 yüzey hücreli açınım mı olduğunu kararlaştır.
2. Hücre ID, koordinat, yön, yüz ve katman alanlarını tanımla.
3. Dört yüzün kenar eşleşmelerini ve kare taban bağlantılarını listele.
4. Benzersiz hücre sayısı ile yüz üyelik sayısını ayır; ortak hücre üyeliklerini modelle.
5. Yüz/hat/katman/bölge/renk constraint setlerini formalize et.
6. Solver ile tutarlılık, çözülebilirlik ve tekil çözüm testi yap.
7. Python geometri üreticisini terminal çıktısı ve görsel debug ile doğrula.
8. Sayı yerleşimi için merkez, yön, font bounds ve z-order testleri yaz.
9. Matematik kilitlendikten sonra oyun motoru/UI/puzzle generator entegrasyonuna geç.

## Geometri kabul kapısı — ek netleştirme

- 405 hücrelik terminal özeti başarılı/istenen çıktı olarak raporlanmamalı; kullanıcı bunu yetersiz buldu.
- Önce 36 aktif hücreli mega üçgen oyun modeli ile 405 yüzey elemanlı açılmış piramit modelinin farklı veri temsilleri olduğu korunmalı.
- Sonraki geometri denemesi, yalnızca hücre sayısını yazdırmak yerine kullanıcı tarafından istenen gerçek koordinat/yerleşim görünümünü terminalde doğrulamalı.
