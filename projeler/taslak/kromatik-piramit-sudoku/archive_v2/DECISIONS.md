# Kromatik Sudoku — Kullanıcı Kararları ve Açık Konular

## Açık kullanıcı tercihleri
- Klasik Sudoku'dan farklı, piramit biçimli Kromatik Sudoku tasarlanacaktır.
- Tam sürüm tasarım dokümanı istenir; MVP veya geliştirme fazlarına bölünmüş yol haritası istenmez.
- Dört üçgen yan yüzlü kare tabanlı piramit hedeflenir; dört yüz eşit boyutlarda olmalıdır.
- Her üçgen yüz 9 büyük üçgene, her büyük üçgen 9 küçük hücreye ayrılmalıdır; son geometri talebi yüz başına 81 hücreye karşılık gelir.
- Kare taban 9×9 hücre olmalı; hücrelere kısa kodlar verilmelidir.
- Sayı aralığı 1–9 olarak ele alınmıştır; tekrar ve kısıtların nasıl işleyeceği çözülmelidir.

## Geometri evrimi / teyit
- 15.08.2026'da kullanıcı geliştirilmiş B çözümünü seçerek ayrıntılandırılmasını istedi; erken modelde yüz başına 9 hücre vardı.
- 25.09.2026'da her yüzün 9 büyük üçgene ve her büyük üçgenin 9 küçük hücreye bölünmesini istedi.
- 06.11.2026'da 405 hücrelik terminal özeti gösterildi; kullanıcı çıktıyı yetersiz buldu. Veri üretimi tamamlanmış sayılmaz.

## Ayrı proje kaynakları
- 10.11.2026 Gemini bilye-ritim → `mermer-ritim-oyunu`.
- 08.11.2026 ChatGPT eşkenar üçgende paralel çizgi hesabı → `triangle-oyunu`.

## Açık konular
Nihai hücre topolojisi; 36 hücreli erken modelden 81 hücre/yüz modeline geçişin kesin geometrisi; 1–9 sayıların yüz/katman/komşuluk kısıtları; geçerli bulmaca üretimi ve oyun veri modelinin doğrulanması.
