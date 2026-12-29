# Kromatik Sudoku — Mevcut Durum

## Kaynak kapsamı
- Gemini: 4 sohbet / 74 mesaj.
- ChatGPT: 4 sohbet / 104 mesaj.
- Toplam: 8 sohbet / 178 mesaj.

## Ham sohbetlerden doğrulanan tasarım yönü
- Dört üçgen yan yüz ve kare tabanlı piramit bulmaca tahtası istenir.
- Tam sürüm tasarımı istenir; MVP/faz planı istenmez.
- 1–9 sayı aralığı ve büyük üçgen içindeki sayıların farklı olması üzerinde durulur.
- Dört üçgen yüz eşit ölçülü olmalı; her yüz 9 büyük üçgene, her büyük üçgen 9 küçük hücreye bölünmeli; kare taban 9×9 olmalıdır.
- Hücreler kısa kodlarla adlandırılmalıdır.
- 06.11.2026'da 81 merkez kare + dört yüzün her birinde 81 hücre = 405 hücrelik terminal özeti gösterilmiştir; kullanıcı bu çıktının istediği sonucu vermediğini söylemiştir.

## Açık geometri konusu
15.08.2026'da geliştirilen B çözümünde yüz başına 9 üçgen hücre ve toplam 36 yan yüz hücresi anlatılır. 25.09.2026'da her yüz için 9×9 = 81 hücrelik daha ayrıntılı geometri istenir. Bu sonraki istek daha yeni ve ayrıntılıdır; ancak 06.11.2026 kod denemesi başarılı kabul edilmemiştir. Nihai topoloji ve Sudoku kısıtları kesinleşmiş/uygulanmış sayılmaz.

## Kaynak sınırı
10.11.2026 Gemini bilye-ritim sohbeti ve 08.11.2026 ChatGPT Triangle sohbeti ayrı projelere ayrılmıştır.
