# Proje Sınırları ve Kaynak Tekrarı Denetimi

**Tarih:** 29.12.2026  
**Dal:** `archive_v2`  
**Kapsam:** ZIP içe aktarma sonrasındaki kanonik proje klasörleri, kaynak referansları, proje sınırları ve kategori indeksleri.

## 1. Sonuç

ZIP içe aktarma sonrasında oluşan üç klasörün ayrı projeler olmadığı kaynak kayıtlarıyla doğrulandı. İçerikleri mevcut kanonik klasörlere eşlendi; kaynak kaybı olmadan üç tekrar klasörü kaldırıldı.

| İçe aktarılan klasör | Kanonik hedef | Kanıt | İşlem |
|---|---|---|---|
| `Uygulama/balikgozu-galeri` | `Uygulama/web-uygulama-gelistirme` | Aynı 03.07.2026 tarihli Gemini kaydı: `2026-07-03_uygulama-veri-mobil.md`, 3 mesaj. İçerik “Etkileşimli Film Afişi Duvarı” projesidir; yeni klasörün README başlığı da yalnızca genel “Web Uygulama Geliştirme”dir. | Yinelenen klasör kaldırıldı; mevcut ayrıntılı film afişi duvarı klasörü korundu. |
| `Yazarlık/dunyanin-sonu-kisa-filmi` | `Yazarlık/men-rabbuke` | Aynı ChatGPT kaynağı: `chatgpt_2026-03-14_men-rabbuke-k-sa-film.md`, 14.03.2026, 4 mesaj. Konu kabir sorgusu ve “Men Rabbüke?” sorusuyla açılan kısa filmdir. | ZIP klasör adı takma ad olarak ele alındı; yinelenen klasör kaldırıldı, kanonik Men Rabbüke kaydı korundu. |
| `Uygulama/fiziksel-tetris` | `Fiziksel/soma-pentomino-bulmacasi` | Aynı proje geçmişi: 08.06.2025 fiziksel Tetris tasarımından Soma/Pentomino yönüne geçiş; 23.12.2026 ayrıntılı sohbet arşivi aynı fikri genişletiyor. İki klasör aynı ürün fikrini farklı evre ve kategorilerde temsil ediyordu. | 23.12.2026 ayrıntılı kaynak arşivi Fiziksel kanonik klasöre taşındı; eski Uygulama klasörü kaldırıldı. |

## 2. Kanonik proje sayıları

| Kategori | Proje sayısı |
|---|---:|
| Uygulama | 34 |
| Yazarlık | 21 |
| Fiziksel | 4 |
| **Toplam** | **59** |

Bu sayım proje alt klasörlerini esas alır; kategori `README.md` dosyaları proje sayısına dahil değildir.

## 3. Ayrı tutulması gereken benzer projeler

Aşağıdaki çiftler/ kümeler konu bakımından yakın olsa da farklı kullanıcı hedefi, kaynak kümesi veya ürün kimliği nedeniyle birleştirilmedi:

- **Dinozor-UFO romanı** (`Yazarlık/dunyanin-sonu`) ile **Men Rabbüke kısa filmi** (`Yazarlık/men-rabbuke`): biri dinozorların yok oluşu ve UFO temalı roman fikri, diğeri kabir sorgusu temalı kısa film.
- **AI Yazar Stüdyosu** (`Uygulama/ai-yazar-studyosu`) ile **AI Whispers** (`Yazarlık/ai-whispers`): biri kişisel yazarlık/narrative uygulaması, diğeri yapay zekâ hikâyeleri için YouTube içerik kanalı.
- **AI Whispers**, **YouTube Film Tanıtım Shorts** ve **Podcast Projesi**: farklı format ve içerik konseptleri; ortak üretim araçları proje kimliğini birleştirmez.
- **Yatırım Araştırma Asistanı**, **TradingView Bot / Sirius AI Market Scanner** ve **Algoritmik Ticaret Araştırma Sistemi** ayrı ürün ve kaynak kümeleridir. `Yatırım Araştırma Asistanı/birlesik_kaynaklar/onceki-yatirim-arastirma-asistani` ve `yapay-zeka-botu` tarihsel snapshotları korunur; yinelenen `birlesik_kaynaklar/tradingview-bot` snapshotı kaldırılmış, kanonik TradingView kaynakları yalnızca `Uygulama/tradingview-bot/` altında bırakılmıştır.
- **Sirius Enterprise Nexus** ile **Second Brain AI**: kurumsal platform omurgası ve kişisel operasyon merkezi farklı ürünlerdir.
- **Matematik İşlem Bulmacası**, **Triangle / Üçgen Oyunu** ve **Kromatik Sudoku**: aritmetik bulmaca, üçgen koordinat geometrisi ve piramit/sudoku bulmacası olarak farklı problem alanlarıdır.
- **Vortex Drift: 313** ile eski el konsolu araba oyunu fikri: eski fikir, Vortex Drift klasöründe tarihsel başlangıç kolu olarak tutulur; ayrı bir proje klasörü açılmaz.
- **Etkileşimli Film Afişi Duvarı** (`Uygulama/web-uygulama-gelistirme`) ile **Cinethos**: afiş keşif deneyimi CineTrack/TMDB konusuna yakın olsa da kaynak sohbet bunun Cinethos'un parçası olduğunu kanıtlamaz; ayrı tutulur.
- **Gölge Han**, **Yankı Odası**, **Şeytanın Laneti** ve **Şeytanın Gözyaşları**: ayrı yaratıcı eser/kurgu çekirdekleri olarak korunur.

## 4. Kaynak tekrar denetimi

- Git tree blob SHA değerleri üzerinden farklı kanonik proje klasörleri arasında birebir aynı içeriğe sahip dosya taraması yapıldı; taramada ortak blob SHA'sına sahip çapraz proje dosyası bulunmadı.
- Bu, anlamsal tekrar olmadığı anlamına gelmez. Yukarıdaki üç tekrar, aynı kaynak sohbet kimliği/tarihi ve aynı proje bağlamı karşılaştırılarak saptandı.
- `physical-tetris` altındaki 23.12.2026 ayrıntılı sohbet arşivi silinmedi; `Fiziksel/soma-pentomino-bulmacasi/sources/` altına taşındı.
- Ham sohbet transkriptleri ve tam dışa aktarım JSON'ları GitHub'a yüklenmedi.

## 5. Kategori ve kapsam kararları

- Yeni kategori oluşturulmadı. Kişisel marka klasörü `Ust_Marka/sirius-brahim-kisisel-marka` mevcut kategori onayı olmadığı için içe aktarılmadı.
- Tek seferlik konu kümeleri proje olarak dönüştürülmedi.
- Bir projeye ait olduğu doğrulanmayan dış bağlantı, kod veya ek materyal başka bir klasöre taşınmadı.

## 6. Denetim sınırı

Bu çalışma Git klasör ağacı, proje dokümanları, kaynak kimlikleri ve arşiv kapsamı denetimidir. Kod, uygulama build'i, canlı servis, lisans veya fiziksel prototip doğrulaması değildir.

## 7. Semantik denetimin kapsamı

Git blob SHA karşılaştırması mevcut proje ağacındaki tüm dosyaları kapsar ve farklı proje klasörleri arasında birebir aynı içerik bulunmadığını gösterir. Anlamsal proje sınırı incelemesi ise özellikle aynı kaynak sohbet kimliği/tarihi, benzer klasör adı, önceki birleştirme kararı veya güçlü konu yakınlığı görülen yüksek riskli eşleşmelere odaklanmıştır. Bu çalışma 59 projenin her kaynak belgesini satır satır birbirine karşı kıyaslayan tam kapsamlı bir semantik benzerlik taraması değildir. Ham transkriptler dalda bulunmadığından, kaynak kimlikleri ve mevcut proje sentezleri dışındaki gizli/atlanmış mesaj bağlamı hakkında kesin hüküm verilmemiştir.


## 9. İkinci semantik denetim — yüksek güvenli ayrıştırmalar

| Önceki klasör | Ayrılan kaynak | Kanonik proje | Neden |
|---|---|---|---|
| Uygulama/celebrity-score | 2026-08-10_telefon-benzerlik-veri.md | Uygulama/telefon-karsilastirma-uygulamasi | Telefon donanım/fiyat karşılaştırması, ünlü skorlamasından farklı kullanıcı hedefi. |
| Uygulama/onayla-beni | 2026-07-15_puan-sistemin-sadece.md | Uygulama/adim-odullu-uygulama | Yürüyüşe bağlı ödül/gelir modeli, kişiye özel onay hizmetinden ayrı. |
| Uygulama/kromatik-sudoku | 2026-11-10_oyun-midi-bilyenin.md | Uygulama/mermer-ritim-oyunu | Bilye ve müzik ritmi tabanlı oyun, piramit Sudoku'dan farklı. |

## 10. Diğer kaynak ve iş akışı sınırları

- Kromatik Sudoku referansındaki 2026-11-08 Triangle sohbeti triangle-oyunu klasöründe kanoniktir; Kromatik kaynak listesinden çıkarıldı.
- 13 Bulut zaman çizelgesindeki 2026-03-20 Sonsuz Merdiven düşünce deneyi kaydı yanlış klasördeydi; ayrı sonsuz-merdiven-dusunce-deneyi klasöründe tutulur.
- SEN/Second Brain AI ortak 2026-04-25 sohbetinin farklı bölümlerine dayanır; aynı kaynak ID'yi paylaşmaları aynı ürün oldukları anlamına gelmez.
- Ayna Hikâyesi ve Tanrı ile Diyalog aynı ayna/Tanrı karşılaşması çekirdeğini paylaşır; kaynak doğrulaması sonrasında tek Ayna Hikâyesi kök projesinde birleştirilmiştir. Önceki Tanrı belgeleri iç arşiv snapshot'ında korunur.
- Sirius Atlantis / Sirius Antika ile Bilimkurgu Evreni Geliştirme farklı yaratıcı çekirdeklerdir. 20.03.2026 tarihli ChatGPT “Geleceğin Medeniyet Senaryoları” kaydı, aynı gün Gemini'de sorulan iki medeniyetli gelecek sorusunun paralel kaydı olduğu için Bilimkurgu Evreni'ne eşlendi. 01.07.2026 Sirius Atlantis / Antika roman serisi sohbeti ayrı kalır.
- PixelFang sentezinde geçen telefon bulmaca önerisi ve CineBabylonTower ifadeleri ham transkript olmadığı için açık doğrulama adayıdır; gereksinim kabul edilmemelidir.

## 11. Güncel kanonik sayım

| Kategori | Sayı |
|---|---:|
| Uygulama | 34 |
| Yazarlık | 21 |
| Fiziksel | 4 |
| **Toplam** | **59** |

Semantik inceleme kaynak sentezi, README, proje geçmişi, kaynak indeksleri ve mevcut eşleme kayıtlarını karşılaştırır. Ham transkriptler branch'te bulunmadığından bütün içerikleri otomatik ve satır satır karşılaştırdığı iddia edilmez.

## 12. Ortak kaynak atfı olan ama aynı eser olduğu kanıtlanmayan yazarlık kayıtları

- Ayna Hikâyesi ve Tanrı ile Diyalog ayrı kök proje olarak tutulmuyor. 2025-06-04 Tanrı ile Diyalog sohbeti, 2026-03-09 Ayna Hikâyesi'nde yeniden kurulan aynı bulut/ayna/Tanrı karşılaşmasının erken taslağı olarak kabul edildi. Tanrı ile Diyalog belge seti Ayna Hikâyesi altında tarihsel snapshot olarak korundu.
- Sirius Atlantis / Sirius Antika içindeki astronomi ve uzay sohbetleri kullanıcı tarafından kurgu araştırma bağlamına bağlanmıştır; Bilimkurgu Evreni Geliştirme ile aynı eserin parçaları oldukları doğrulanmadı.


## 16. Ham sohbetle doğrulanan kaynak sınırları ve birleştirmeler

### PixelFang
- 2026-02-16_android-this-private.md 87 mesajlık tek Gemini sohbetidir. İlk telefon bulmaca önerisi sorusunu hemen ardından mobil oyun pazar araştırması ve oyun geliştirme isteği izler; bu nedenle başlangıç sorusu aynı PixelFang köken sohbetinin keşif parçasıdır.
- 2026-11-26_android-oyun-mevcut.md dosyasındaki CineBabylonTower bağlantısı aynı Gemini yanıtında PixelFang dışı ayrı 3D film afişi kulesi prototipi olarak ayrıştırılır. PixelFang denetimi yalnızca PixelFang-Snake-Maze içindir.

### Son Kitap ve Sarı Romanı
- 2026-02-12 ChatGPT "Distopik Kitap Arşivi" sohbeti 2087 yılında kitapların yasaklandığı Mira merkezli kısa öykü taslağıdır.
- Önceki Yazarlık/son-kitap klasöründeki Sarı romanı ve Google Books kaynakları sari-romani-yayinlama olarak yeniden adlandırılmıştır; 3 Gemini sohbeti / 81 mesaj.
- Son Kitap distopyası Yazarlık/son-kitap altında ayrı kök proje olarak tutulur; 1 ChatGPT sohbeti / 4 mesaj.
- Son Kitap sohbetindeki sürdürülebilir enerji paragrafı anlatı dışı olabilecek kaynak anomalisi olarak işaretlenmiştir; kullanıcı onayı olmadan kanona alınmamıştır.

### Ayna Hikâyesi ve Tanrı ile Diyalog
- 2025-06-04 Tanrı ile Diyalog ve 2026-03-09 Ayna Hikâyesi sohbetleri aynı bulutlar üzerindeki dev ayna ve Tanrı/Yaratıcı karşılaşmasını kurar.
- Tanrı ile Diyalog ayrı kök proje olmaktan çıkarıldı ve Ayna Hikâyesi altında birleştirildi. Önceki kök klasörün sekiz belgesi birlesik_kaynaklar/onceki-tanri-ile-diyalog altında tarihsel snapshot olarak eksiksiz saklanır.
- Özgürlük ve Sorumluluk sohbeti tematik çapraz kaynak statüsündedir; aynı hikâyenin kesin sahnesi/kanonu olarak kabul edilmez.

Yazarlık kök proje sayısı 21 olarak kalır: eski Tanrı ile Diyalog kökü birleştirilmiş, ayrı Son Kitap öyküsü açılmıştır; Sarı Romanı klasörünün adı değiştirilmiştir.

## 17. Ham transkriptle doğrulanan proje sınırları — 29.12.2026

### Sirius Enterprise Nexus ve Second Brain AI

- Kaynak: aynı Gemini sohbeti `2026-04-25_veri-sistem-android.md`, 12 mesaj (25–26.04.2026).
- Sohbetin ilk kısmında Gemini, sesli görev/hatırlatıcı, içerik özeti, finansal takip ve odak modu içeren kişisel operasyon merkezi fikrini “Second Brain AI” adıyla önerir.
- Kullanıcı, “Son uygulama önerin hafızanda kalsın sonra döneriz” diyerek bu fikri ertelemeli biçimde saklamayı ister.
- Hemen ardından kullanıcı, büyük köklü firmalar için bir uygulama tasarlamaya geçer; konuşmanın devamı Sirius Enterprise Nexus kurumsal platform mimarisidir.
- Karar: Aynı kaynak sohbetten çıkmış olmaları tek ürün olduklarını göstermez. Kişisel operasyon merkezi ve kurumsal platform ayrı kök projelerde kalır. Asistanın önerdiği teknolojiler kullanıcı tarafından kesinleştirilmiş gereksinim sayılmaz.

### Geleceğin Medeniyet Senaryoları kaynağının yeniden eşlenmesi

- ChatGPT conversation ID: `69bd0c84-f270-8330-aaa2-976bbb4fa471`; 20.03.2026, 2 mesaj.
- Bu sohbetteki kullanıcı sorusu, aynı gün 08:44 UTC'de Gemini'de açılan `2026-03-20_teknoloji-gelismis-medeniyet.md` sohbetinin ilk kullanıcı sorusuyla aynı konuyu ve neredeyse aynı ifadeyi taşır.
- Önceki envanterde Sirius Atlantis / Sirius Antika altında yer alan bu kayıt, içerik eşleşmesi temelinde `Yazarlık/bilimkurgu-evreni-gelistirme` kaynaklarına taşınmıştır.
- Bilimkurgu Evreni kaynak sayımı bu eklemeyle 3 sohbet / 8 mesaj olur: Gemini 2/6, ChatGPT 1/2.
- Sirius Atlantis / Sirius Antika kaynak sayımı 8 sohbet / 45 mesaj olur: Gemini 1/5, ChatGPT 7/40.

### Gaia / AI felaketi — kanon sınırı

- Gemini `2026-03-20_yapay-gaia-kaan.md` sohbetinde kullanıcı, Terminatör benzeri AI felaketi üzerine düşünmüş ve zombi dönüşümünden farklı bir biyolojik etki fikrini sormuştur.
- Gaia, Kaan, Dr. Aylin, “Sıfır Protokolü: Algoritmik Veba”, “Sinyal Paraziti”, mekanizma ve final akışı Gemini'nin ürettiği önerilerdir. Kullanıcı bunları kesin eser adı, karakter veya kurgu kanonu olarak onaylamamıştır.
- Bu malzeme Bilimkurgu Evreni projesinde alternatif hikâye adayıdır; ana iki-medeniyet fikriyle aynı evrende olduğu henüz belli değildir.


## 18. AI Yazar Stüdyosu kaynak grubu — altı sohbetin yeniden sınıflandırılması

### Yeni ayrı projeler

- **Dilekçe Stüdyosu AI** — 10.03.2026 Gemini sohbeti, 5 mesaj. Kullanıcı, yalnızca kendisinin kullanacağı; serbest olay anlatımından dilekçe türü, konu, muhatap ve talepleri çıkaran; önce kısa taslak hazırlayıp onaydan sonra kişi bilgileriyle kişiselleştiren ayrı bir uygulama tarif etti. Literary OS ile ürün hedefi farklıdır.
- **AI Kodlama Tarayıcısı** — 16–18.11.2026 Gemini sohbeti, 4 mesaj. API anahtarı gerektirmeyen hesap tabanlı web AI oturumlarını yerel kod dosyalarına bağlayan, üç ajanlı planlama ve manuel/otomatik iş akışı içeren ayrı bir masaüstü/tarayıcı ürünü tarif edildi.

### Mevcut projeye yeniden atanan kaynak

- **AI Debate Hub** — 21.10.2026 Gemini sohbeti, 4 mesaj. ChatGPT ve Gemini'nin API'siz hesap oturumlarıyla aynı tartışmada karşılıklı cevap aktarması; bölünmüş ekran, otomatik/manüel aktarım ve kullanıcı müdahalesi istenir. Aynı gün yaklaşık bir dakika sonra verilen “AI Debate Hub adlı Gemini Canvas oluşturuldu” tek mesajlık kaydıyla ürün adı ve zaman açısından eşleşir. İki sohbet / 5 mesaj AI Debate Hub'a atanmıştır.

### Kapsam dışı genel keşif

- 01.02.2026 — kişisel dijital klon chatbot ve WhatsApp/Instagram sohbet dışa aktarma (4 mesaj): erken soru düzeyinde kalır; kalıcı ürün akışı/özelliği tanımlanmadığından yeni proje oluşturulmadı.
- 03.10.2026 — yerel AI modeli arayışı (1 mesaj) ve 17.10.2026 — OpenRouter/yerel kodlama AI araçları (2 mesaj): genel araç araştırmasıdır. AI Kodlama Tarayıcısı ile tematik yakınlık vardır, ancak doğrudan ürün gereksinimi veya açık devamlılık kanıtı yoktur.

### AI Yazar Stüdyosu güncel kaynak sayımı

- Doğrudan kaynak: 24 sohbet / 528 mesaj.
- Gemini: 17 sohbet / 268 mesaj.
- ChatGPT: 7 sohbet / 260 mesaj.
- Önceki 23 Gemini sohbetinden altısı yeniden sınıflandırılmış; 17 doğrudan Gemini sohbeti kalmıştır.
- Eski proje kökü içindeki kaynak klasörlemesi ürün sınırı kanıtı olarak kabul edilmemiştir.

### İlişkili projeler ayrı kalır

AI Debate Hub, AI Kodlama Tarayıcısı ve AI Yazar Stüdyosu aynı kullanıcı oturumlarını/API'siz web AI erişimini kullanma yönünden benzer olabilir; ancak birincisi AI'lar arası tartışma, ikincisi yerel kod ve çoklu ajan yazılım geliştirme, üçüncüsü yazarlık pipeline'ıdır. Birbirlerine birleştirilmemiştir.


## 19. Sirius AI Haber, Cinethos ve ilgili web uygulaması kaynak sınırı — 29.12.2026

### Sirius AI Haber kaynak sayımı

- Ham Gemini sohbetleri: 10 sohbet / 334 mesaj.
- Doğrudan ChatGPT proje sohbetleri: 4 sohbet / 166 mesaj.
- Doğrudan ürün toplamı: **14 sohbet / 500 mesaj**.
- 06.04.2026 tarihli SIRIUSAI logo değerlendirmesi (ChatGPT, 6 mesaj) yalnızca olası marka bağlamı olarak tutulur. Sohbet, haber uygulamasının adını/ürününü açıkça belirtmediğinden doğrudan ürün sayımına eklenmez. Tüm kayıtlar birlikte listelenince 15 sohbet / 506 mesaj görünür.
- 21.04.2026 tarihli kullanıcı kararı: uygulamayı sade haber akışına indirgemek, dedektif/ikincil modülleri kaldırmak, clustering mantığını korumak. Aynı tarihte ortak bulut havuzu fikri onaylanmış; geçmiş haberleri bulutta saklama yönelimi belirtilmiştir.
- 13.05.2026 tarihinde kullanıcı, kota tüketmemek için o aşamadaki clustering kodunda harici AI kullanılmamasını istedi.
- 28.05.2026 radyo/müzik fikri planlama/gelecek özellik statüsündedir; ürün içinde tamamlandığı varsayılmamalıdır.

### Cinethos / CineTrack ChatGPT kaynak indeksi düzeltmesi

- Doğrudan ChatGPT kaynak kümesi: **10 sohbet / 361 mesaj**. 30.10.2025 tarihli “Uygulama geliştirme sıralaması” (2 mesaj) ilk film/dizi takip uygulaması gereksinimlerini tanımlar; eksik indeks satırı olarak eklendi.
- Cinethos toplamı değişmez: Gemini 22 sohbet / 380 mesaj; ChatGPT 10 sohbet / 361 mesaj; **32 sohbet / 741 mesaj**.

### Etkileşimli Film Afişi Duvarı ve Cinethos

- 03.07.2026 tarihli üç mesajlık Gemini sohbeti, lens/balık gözü efektli etkileşimli poster duvarı ve bunun mobil sürüme uyarlanması fikrini anlatır.
- Poster katalogu ve TMDB tematik yakınlığı olsa da sohbet bunu CineTrack'in bir ekranı/özelliği olarak tanımlamaz. Bu yüzden `Uygulama/web-uygulama-gelistirme` altında bağımsız konsept olarak kalır; Cinethos'a birleştirilmez.
- Benzer şekilde PDF→EPUB dönüştürücü ile Cinethos ortak “web app” kategorisinde olsa da birbirinden farklı ürün amaçlarıdır.


### Cinethos ile karışan genel arşiv otomasyonu sohbeti

- ChatGPT `Otomasyonları Hatırlama`, 21.12.2026, conversation ID `6b298c02-3c00-83eb-a975-b456cc00063a`.
- Ham kullanıcı mesajı, Gemini ve ChatGPT otomasyonlarıyla ilgili geçmişi sorar; ardından sohbetleri merkezi Project-Laboratory GitHub deposuna proje halinde aktararak mevcut kaynaklarla paralel kontrol etme talebine döner. Devamı ChatGPT Projeler alanı ve dışa aktarım yöntemini sorgular.
- Bu içerik Cinethos ürün işlevi/kararı değildir. Merkezi arşiv/otomasyon çapraz bağlamında tutulur; Cinethos doğrudan kaynak sayımına eklenmez.


## 20. PDF → EPUB Dönüştürücü kaynak sınırı — 29.12.2026

- Kaynaklar: 25–26.01.2026, iki sohbet / 23 mesaj (Gemini 1/7; ChatGPT 1/16).
- PDF veya görsel girdisinin OCR, kapak tespiti, metadata ve EPUB çıktı düzeniyle dönüştürülmesi üzerine ayrı bir üründür.
- Ürün odağı format dönüşümüdür.


## 21. Yatırım Araştırma Asistanı, TradingView Bot ve Algoritmik Ticaret kaynak sahipliği — 29.12.2026

### Kanonik doğrudan kaynak kapsamı

| Proje | Gemini | ChatGPT | Toplam | Kaynak sahibi |
|---|---:|---:|---:|---|
| Yatırım Araştırma Asistanı | 5 sohbet / 29 mesaj | 1 sohbet / 2 mesaj | **6 / 31** | `Uygulama/yatirim-arastirma-asistani` |
| TradingView Bot / Sirius AI Market Scanner | 1 sohbet / 2 mesaj | 1 sohbet / 18 mesaj | **2 / 20** | `Uygulama/tradingview-bot` |
| Algoritmik Ticaret Araştırma Sistemi | 1 sohbet / 1 mesaj | 0 | **1 / 1** | `Uygulama/algoritmik-ticaret-arastirma` |

### Bulunan yanlış atama ve düzeltme

- 04.06.2026 tarihli TradingView Bot Gemini sohbeti (`https://gemini.google.com/app/56b76e5cc533947b`, 2 mesaj) ile ChatGPT sohbeti (`6a21c418-71e0-8387-9fdd-3600a1b90cab`, 18 mesaj) ham ZIP'te Yatırım Araştırma Asistanı'nın `ham_sohbetler/` dizini içinde `birlesik_tradingview-bot__` önekiyle tutulmuştu.
- Bu klasör yerleşimi nedeniyle iki sohbet Yatırım Araştırma Asistanı'nın önceki 9 sohbet / 52 mesajlık toplamına katılmıştı. Ancak iki konuşmanın kullanıcı amacı TradingView screener'ını doğal dil ve tarayıcı üzerinden kontrol etmektir; kendi ayrı TradingView Bot projesi ve kaynak indeksleri vardır.
- Düzeltme: iki sohbet Yatırım Araştırma Asistanı'nın doğrudan kaynak toplamından çıkarıldı ve yalnızca TradingView Bot'a atandı. Yatırım Asistanı'nın doğrudan sayımı **6 sohbet / 31 mesaj** (Gemini 5/29; ChatGPT 1/2) oldu. TradingView Bot'un sayımı **2 sohbet / 20 mesaj** (Gemini 1/2; ChatGPT 1/18) olarak kesinleştirildi.
- TradingView ChatGPT ham Markdown dosyasının `eslesmemis_7_sohbet/2026-06-04_tradingview-bot-gelistirme.md` konumundaki ikinci kopyası, kanonik Yatırım klasöründeki dosyayla byte-for-byte aynıdır: 80,098 byte; SHA-256 `68d1527c96a4681e01cf9a632b74ff197144e541d4ae23b7e23f25816c737cc0`. Bu, ikinci sohbet değil, yinelenen dosya kopyasıdır.
- GitHub dalındaki eski iç içe `yatirim-arastirma-asistani/birlesik_kaynaklar/tradingview-bot/` belge snapshotı da ayrı bir proje/kaynak kümesi değildir. Kanonik TradingView Bot köküne yönlendirme notu bırakılarak yinelenen alt snapshot kaldırılmıştır.

### Çapraz bağlam olarak tutulan sohbet

- 17.03.2026 Gemini `https://gemini.google.com/app/2199a7ff3ec5fe17`, 1 mesaj: videodaki Claude/Polymarket botu hakkındaki keşif sorusu. BIST odaklı Yatırım Araştırma Asistanı gereksinimi değildir; `birlesik_kaynaklar/yapay-zeka-botu` tarihsel bağlamı olarak korunur ve 6/31 doğrudan toplamına dahil edilmez.

### Algoritmik Ticaret Araştırma Sistemi

- Kaynak: 15.11.2026 Gemini `https://gemini.google.com/app/1761deb12bb6beaf`, 1 mesaj.
- Bu kaynak ID'si Yatırım Araştırma Asistanı'nın beş doğrudan Gemini kaydıyla veya TradingView Bot'un 04.06.2026 Gemini/ChatGPT kayıtlarıyla eşleşmez.
- Kullanıcının atıf yaptığı altı sayfalık teknik makale ham ZIP'te bulunmadığından, Gemini yanıtının bu makaleye ne ölçüde dayandığı doğrulanamaz. Yalnızca konuşma kaynağı doğrulanmıştır.
- Strateji keşfi, backtest, risk kapıları ve paper-trading odağı diğer iki projeden işlevsel olarak farklıdır. Kavramsal benzerlik kaynak tekrarına kanıt değildir.

### Denetim sonucu

- Üç projenin kanonik doğrudan kaynakları toplam **9 sohbet / 52 mesajdır**; ortak conversation ID veya aynı doğrudan kaynak sohbeti yoktur.
- Bulunan yanlış atama, TradingView Bot'un 04.06.2026 tarihli iki sohbetinin Yatırım Araştırma Asistanı altında da doğrudan kaynak sayılmasıydı. Bu atama düzeltildi.
- Aynı ChatGPT TradingView transkriptinin `eslesmemis_7_sohbet` içindeki ikinci dosyası bir dosya çoğaltmasıdır; sohbet sayısına eklenmez.
- Ürünlerin ortak finansal analiz, AI veya piyasa verisi kavramları kaynak/ürün birleştirmesi için yeterli kanıt değildir.


## 22. Üç finans projesinin kullanıcı kararıyla ürün birleştirmesi — 29.12.2026

- Kullanıcı, Yatırım Araştırma Asistanı, TradingView Bot / Sirius AI Market Scanner ve Algoritmik Ticaret Araştırma Sistemi'nin tek proje olarak geliştirilmesine karar verdi.
- Kanonik proje: `Uygulama/yatirim-arastirma-asistani`; görünen ürün adı **Yatırım Araştırma ve Algoritmik Ticaret Sistemi**.
- Birleşik modüller: (1) yatırım araştırma/temel-teknik analiz, (2) doğal dil TradingView screener/browser/provider, (3) strateji araştırma/backtest/risk/paper-trading.
- Önceki TradingView ve Algoritmik Ticaret doküman setleri `modules/tradingview-screener/` ve `modules/algorithmic-trading/` altında korunur; bağımsız proje kökü değildir.
- Birleşik doğrudan kaynak kapsamı **9 sohbet / 52 mesaj** (Gemini 7/32; ChatGPT 2/20). Üç kaynak kümesi arasında ortak sohbet kimliği bulunmadığı önceki ham kaynak denetiminde doğrulanmıştır.
- Bu bir ürün/roadmap birleştirmesidir; kod entegrasyonu veya çalışan tek sistem kanıtı değildir. Önceki denetimin 21. bölümü tarihsel kaynak sahipliği bulgusudur; ürün sınırı kararı bu bölümle güncellenmiştir.
