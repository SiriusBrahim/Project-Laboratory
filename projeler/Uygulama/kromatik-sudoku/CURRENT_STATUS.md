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


## 31.12.2026 — Kod eki ve görsel girdi provenansı

- 06.11.2026 tarihli Kod Hatası Düzeltme sohbetinin ChatGPT dışa aktarım metadata'sı iki eki gösterir: script2.py (3.699 B) ve numarali_piramit_TAM_OTURAN.png (200.264 B; 1014×1024).
- Görsel eki Library'de bulundu. Aynı boyutlu binary, GitHub'daki sources/external_sources/numarali_piramit_TAM_OTURAN-b406d75bfa332fcd.png dosyasıyla eşleşir; yerel SHA-256 cc4a1ba81959ae7f4007daf34a0f045d3bb2957eb427c810b57be631bcc29652 ve manifest SHA-256 değeri aynıdır.
- GitHub sources/script2.py sources/piramit_acinimi.png yolunu açıyor. Bu tam yol depoda yoktur; aynı kullanıcı mesajındaki gerçek görsel eki ise farklı adla external_sources/ altında bulunur. Ekli görsel zaten 1–405 numaralarını taşır; onu boş şablon olarak doğrudan kullanmak sayıların üst üste yazılmasına yol açabilir.
- Kodda KARE_GENISLIK = W * 0.366 kullanılır. Görsel W=1014 iken kod 371,124 px kare varsayar ve kareyi (321,438; 326,438) noktasından başlatır. Görseldeki merkez 9×9 matrisin beyaz hücre sınırları yaklaşık x=357–656 ve y=405–704 aralığında (300×300 px) ölçülür. Kodun ölçek/konum varsayımı görselle uyuşmaz.
- Sohbetteki script2.py attachment metadata boyutu 3.699 B, GitHub'daki sources/script2.py UTF-8 içerik boyutu 3.589 B'dir; iki binary'nin birebir aynı olduğu doğrulanmamıştır.
- Doğru, numaralandırılmamış temel görsel kesinleşmediğinden script değiştirilmedi ve runtime testi yapılmadı. Library'de ilişkili başka piramit çizimleri vardır, ancak hiçbiri bu kodun kesin girdisi olarak kanıtlanmamıştır.
