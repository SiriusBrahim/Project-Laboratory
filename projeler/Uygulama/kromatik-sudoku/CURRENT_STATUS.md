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


## 31.12.2026 — Library yardımcı üretici ve yeniden üretilebilir geometri testi

- Tam Library envanteri 3 sayfada 249 kayıt olarak tamamlandı; devam imleci kalmadı. Bu envanterde Kromatik Sudoku ile ilişkili script2.py (3.699 B; kullanıcı yüklemesi), numarali_piramit_TAM_OTURAN.png (200.264 B; kullanıcı yüklemesi), acilmis_piramit_uret.py (8.351 B; model tarafından oluşturulmuş) ve acilmis_piramit.png (303.281 B; model tarafından oluşturulmuş) bulundu.
- Library'deki script2.py dosyasının 110 CRLF satır sonu LF'ye normalize edildiğinde boyutu 3.589 B olur ve GitHub sources/script2.py blob SHA'sı c45a8b8fe2513b8d09f5ff1dceade424ae09ac61 ile birebir eşleşir. Önceki boyut farkı içerik farkı değil, satır sonu biçimidir.
- acilmis_piramit_uret.py, 1.024×1.024 tuvalde 300×300 px merkez kare (9×9; hücre kenarı yaklaşık 33,333 px) ve dört 81 hücreli üçgen yüz üretir. Kodun özgün NUMARALARI_GOSTER=True ayarıyla yeniden üretilen görüntü, Library acilmis_piramit.png ile byte düzeyinde aynı SHA-256 değerini verir: e382693b3d845e6d3fe01053278fb8aaa69ad8d9e43ea68b7fb0407be7e8c703.
- Üreticinin yalnızca çalışma kopyasında NUMARALARI_GOSTER=False yapılarak oluşturulan numarasız test şablonu 1.024×1.024, 66.367 B ve SHA-256 ba075f0a86d7a8b9318476e35789ca237d87c123bc30ad88c4e375f0d383fac2 değerindedir. Bu geçici test çıktısı Library'nin özgün dosyası değildir ve GitHub'a eklenmemiştir.
- script2.py, 1.024 px genişlikte W*0.366 = 374,784 px merkez kare ve sqrt(3)/2 satır yüksekliği varsayar. Üretici şablonunda merkez kare 300×300 px, hücre kenarı yaklaşık 33,333 px ve katman aralığı 33,333 px'dir. script2.py test şablonunda çalışıp 405 sayı yazdığını bildirse de görsel incelemede sayılar hücre merkezlerine oturmamıştır.
- Bu test yalnızca dosya üretimi ve yerleşim geometrisini kapsar. Nihai Sudoku topolojisi/kısıtları, uygulama entegrasyonu veya oynanabilirlik doğrulanmış değildir. Model tarafından oluşturulmuş Library artefaktları Takeout kullanıcı eki gibi sınıflandırılmamış ve GitHub'a aktarılmamıştır.
