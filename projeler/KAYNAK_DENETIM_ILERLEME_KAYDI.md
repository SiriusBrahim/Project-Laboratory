# Kaynak Denetimi — İlerleme Kaydı

**Hedef depo:** `SiriusBrahim/Project-Laboratory`
**Hedef dal:** `archive_v2`
**Kapsam:** Gemini ve ChatGPT dışa aktarımlarındaki sohbetlerin kanonik proje klasörleriyle eşleştirilmesi; yanlış sınıflandırmaların düzeltilmesi; proje dışı/kararsız kayıtların gerekçeli biçimde işaretlenmesi.

## Çalışma kuralları
- Her tur başında hedef dal ve son durum yeniden kontrol edilir.
- Kaynak sohbet kimliği, tarih, mesaj sayısı ve kullanıcı tarafından verilmiş kararlar mümkün olduğunca ham dışa aktarım üzerinden doğrulanır.
- Asistan önerileri kullanıcı kararı veya uygulanmış özellik olarak kaydedilmez.
- Benzer konu başlığı tek başına aynı proje anlamına gelmez; proje sınırları kanıta göre korunur.
- Tek seferlik öğrenme, görsel üretim veya belirsiz talepler için yapay biçimde proje klasörü açılmaz.
- Ham sohbet JSON/ZIP/transkriptleri GitHub'a yüklenmez.
- Her güncellemeden sonra değişen dosya yeniden okunarak doğrulanır.

## Tur kayıtları

### 2026-12-30 — Uygulama kaynak eşleştirme ve sınır denetimleri

| Alan / proje | Kontrol | Sonuç |
|---|---|---|
| Testmatik | ChatGPT dışa aktarım kimliği, mesaj ve mapping sayısı; plan eki ile kullanıcı kararı ayrımı | 1 sohbet, 6 mesaj kaydı / 7 mapping düğümü. Mevcut klasör doğru; asistan planı kullanıcı kararı değil. |
| Sirius AI Haber | Radyo planı ve toplam kaynak envanteri | 14 doğrudan sohbet / 500 mesaj. Radyo planı planlama aşamasında; uygulama kanıtı değil. |
| Cinethos / CineTrack | 10 ChatGPT kaynağının kimlik ve mesaj kontrolü; komşu ürün sınırları | 10 ChatGPT sohbeti / 361 mesaj; toplam envanter 32 sohbet / 741 mesaj. Ayrı CineTrack klasörü açılmadı. |
| ApproveMe / Adım Ödüllü Uygulama | Eski belge karışıklığı ve doğrudan kaynak sınırı | Yürüyüş ödülü ApproveMe'den ayrıldı; ApproveMe 1 Gemini + 1 ChatGPT doğrudan sohbeti. Altı belge düzeltildi. |
| AI Debate Hub + AI Kodlama Tarayıcısı | Kullanıcı birleştirme kararı | AI Agent Browser Studio adı altında tek proje; kanonik toplamdan bir proje çıkarıldı. |
| Galeri oluşturma | Tekil etkileşimli SVG sohbeti | Kalıcı ürün değil; proje envanterine alınmadı. |
| HTML CSS Öğrenme | Öğrenme/araç arayışı | Ürün geliştirme sohbeti değil; proje envanterine alınmadı. |
| Korku teması uygulama | Hedef uygulama ve bağlam kontrolü | Tek kullanıcı mesajı; hedef belirsiz. Herhangi bir projeye atanmadı. |

### 2026-12-30 — Sonraki turda kontrol edilen kaynaklar

- `Kotlin Android Uygulaması` (`69a7aa20-681c-832f-903f-0591aa4f2972`): React tabanlı Literary OS / AI Yazar Stüdyosu taslağının Kotlin Android dosya yapısına dönüştürülmesi istenmiş. İçerik, mevcut `Uygulama/ai-yazar-studyosu` ürün ailesiyle ilişkili; yeni bir uygulama projesi değil. Proje belgelerinde kaynak kimliği ve çapraz platform dönüşüm talebinin açıkça indekslenip indekslenmediği ayrıca kontrol edilecek.
- `Yapay Zeka Video Araçları` (`6791804f-4b6c-8011-b4c3-540f156f9893`): YouTube için film tanıtım Shorts videoları üretirken kullanılabilecek araçlar sorulmuş. Bu, araç tavsiyesi/üretim iş akışı sorusu; kendi başına yazılım ürünü geliştirme talebi değil.
- `Oyun fikri tasarımı` (`6ae3904a-1448-83eb-9d35-68e1e26aeb4d`): elementleri birleştirerek savaşma fikri. Önceki Element Savaş Oyunu kaydıyla aynı ürün fikri olarak eşleştirilmiş; ayrı proje açılmamalı. Önceki denetimde bu kaynak segmentinin doğrudan sayımda bulunup bulunmadığı ayrıca teyit edilecek.
- `triangle üçgen oyunu taslak` (`6af0c88e-10c8-83ed-885d-32ae4b9a1a23`): eşkenar üçgende içeri doğru paralel çizgi koordinatları üzerine matematik/algoritma sorusu. Mevcut `triangle-oyunu` ile aynı konu alanında; sohbetin yalnızca geometri hesabı içerdiği ve tam ürün gereksinimi olmadığı not edilmeli.
- `SEN Modüler Sistem Geliştirmesi` (`69ee7564-17e0-83eb-8e59-cbe2f246bc55`): Sirius Enterprise Nexus için modüler kurumsal sistem mimarisi; mevcut `sirius-enterprise-nexus` klasörüyle eşleşiyor.

## Güncel envanter kontrol noktası
- Son teyitli kanonik envanter: 32 uygulama + 21 yazarlık + 4 fiziksel = 57 proje.
- Bu turun başında `archive_v2` dalı mevcuttu; merkezi denetim dosyasında 13 bölüm vardı.
- Bu belge, her turun kontrol edilen kaynaklarını ve kararlarını izlemek için oluşturuldu. Merkezi `ARCHIVE_V2_FINAL_AUDIT.md` ise daha kapsamlı denetim sonuçlarının ana kaydı olmaya devam eder.


### 2026-12-30 — Uygulama kaynak indeksleri ikinci kontrol grubu

| Proje | Kontrol edilen kaynak | Sonuç |
|---|---|---|
| Kromatik Sudoku | `Kromatik Sudoku Tasarımı` ve aynı proje için kaynak indeksi | İndeks 4 sohbet / 104 mesaj gösteriyor; 05–06.06.2026, 15.08.2026, 25.09–22.10.2026 ve 06–07.11.2026 kayıtları mevcut. Bu turdaki kaynak kapsamı zaten indeksli. |
| Mobil Lades | `Mobil Lades Oyunu Tasarımı` | 19.03.2026 tarihli kaynak, 4 mesaj olarak indekslenmiş. |
| Antik Bilgi Ağı | `Antik Bilgi Ağı Tasarımı` ve `Antik Bilgi Ağı Fikri` | İki sohbet aynı proje altında indekslenmiş; ayrı proje açılmasına gerek yok. |
| At Yarışı Analiz Programı | Doğrudan ChatGPT kaynak indeksi | 12–14.02.2026 kaydı mevcut; 125 mesaj metadata / 122 indekslenmiş metin mesajı. İki DB eki ve CSV eki yalnızca metadata düzeyinde doğrulanmış; dosya baytları mevcut değil. |
| Yatırım Araştırma Asistanı | Doğrudan ChatGPT kaynak indeksi | 2 sohbet / 20 mesaj kayıtlı; TradingView Bot Geliştirme aynı birleşik proje ailesinde modül olarak korunuyor. |

Bu grupta yeni proje kökü açılmadı ve mevcut kaynak sayımları değiştirilmedi. At Yarışı eklerinin içerikleri doğrulanamadığı için dosya içeriği veya veri şeması hakkında çıkarım yapılmadı.

### 2026-12-30 — Fiziksel proje kaynak denetimi: Havuzlu Kafe / Doğal Kafe

- `projeler/Fiziksel/dogal-kafe-bahce-lezzet/` kanonik klasörü ve sekiz temel belge kontrol edildi.
- README ve ChatGPT kaynak indeksi 1 Gemini + 4 ChatGPT sohbetini (toplam 5) gösteriyor; dört ChatGPT kaydı kaynak JSON'daki başlık ve ID'lerle eşleşiyor.
- Mayıs 2026'daki 1 dönüm havuzlu kafe, asimetrik parsel konteyner kafe ve ayrıntılı “Doğal Kafe - Bahçe & Lezzet” brief'i aynı proje ailesinin farklı iterasyonları olarak tutuldu.
- 23.09.2026 tarihli “Kafe Tasarımı” ayrı bir görsel düzenleme turu olarak indekste mevcut. 40×26 m dikdörtgen tanımı ile Mayıs ayındaki 40×26×11×19 m asimetrik parselin aynı saha olduğu varsayılmadı.
- Tespit edilen belge tutarsızlığı: `sources/DETAILED_SOURCE_SYNTHESIS.md` yalnızca tek ham sohbetten söz ediyor ve eski genel ifade dört ChatGPT kaynağını kapsamıyordu. Dosya, dört ChatGPT kaynağını ID ve kapsamlarıyla açıklayacak şekilde tamamlandı.
- Diğer temel belgelerde kaynak sayısı ve kaynak sınırı zaten tutarlıydı; bu nedenle README, kararlar, durum, geçmiş, sonraki adımlar ve zaman çizelgesi gereksiz yere değiştirilmedi.
- Yedi görsel pointer'ının erişim durumu indeks üzerinden korundu. Pointer'lar gerçek dosya varlığı olarak sunulmadı; GitHub'a ham JSON veya görsel binary yüklenmedi.
- Yeni proje açılmadı; fiziksel proje sayısı ve toplam envanter değiştirilmedi.

## Açık kontroller — sonraki tur
- Fiziksel proje ailesindeki diğer kaynakların (Antarktika Keşif Karakolu, Katlanabilir Buggy, Soma-Pentomino) ChatGPT/Gemini kaynak sınırlarını ve indeks tutarlılığını denetle.
- Sonrasında uygulama dışa aktarımında henüz incelenmemiş sohbet başlıklarına dön; mevcut kaynak sayımlarını yalnızca yeni kanıtla değiştir.

### 2026-12-30 — Fiziksel proje kaynak denetimi: AKK / Katlanabilir Buggy / Soma-Pentomino

| Proje | Ham dışa aktarım kontrolü | Sonuç / düzeltme |
|---|---|---|
| Antarktika Keşif Karakolu | ChatGPT başlığı: “Antarktika Araç Tasarımı”; ID `695fc116-6ea0-8326-a4d6-e2f3accbf545`; 2026-01-08; 17 mesaj kaydı (9 kullanıcı, 8 asistan). Gemini kaynağı ayrıca 6 mesaj. | Proje toplamı 2 sohbet / 23 mesaj olarak doğrulandı. ChatGPT kaynak indeksinde ID ve gerçek sohbet başlığı eksikti; indeks ve ayrıntılı sentez düzeltildi. ChatGPT indeksi Gemini kaynağını ayrı referans dosyasına yönlendiriyor. |
| Katlanabilir Buggy | ChatGPT başlığı: “Katlanabilir Araç Tasarımı”; ID `6aa1c49a-c5f4-83eb-8c3a-915b4812646e`; 2026-09-09; 8 mesaj kaydı (2 kullanıcı, 6 asistan). | Belgelerdeki 7 mesaj sayısı hatalıydı; README, sentez, proje geçmişi ve zaman çizelgesi 8 olarak düzeltildi ve sohbet ID'si eklendi. Referans video/görsel dışa aktarımda bulunmadığından mekanizma hakkında çıkarım yapılmadı. |
| Soma / Pentomino Fiziksel Bulmacası | ChatGPT başlığı: “Fiziksel Tetris Tasarımı”; ID `68458e6e-ae0c-8011-bbb8-b922564c613d`; 2025-06-08; 6 mesaj kaydı (3 kullanıcı, 3 asistan). | Mevcut 1 sohbet / 6 mesaj sayımı doğrulandı; ChatGPT kaynak indeksine gerçek başlık, ID ve rol dağılımı eklendi. Soma/Pentomino fikri ayrı bir fiziksel proje olarak tutuldu; başka matematik bulmacası sohbetiyle birleştirilmedi. |

- Kaynak kimlikleri ve mesaj sayıları iki ham ChatGPT JSON dışa aktarımından kontrol edildi.
- Antarktika sohbetindeki asistan/Grok kaynaklı teknik öneriler kullanıcı tarafından onaylanmış mühendislik kararları olarak değerlendirilmedi.
- Bu üç proje için yeni kök açılmadı; mevcut 4 fiziksel proje ve 57 toplam proje sayısı değişmedi.
- Ham JSON/ZIP/transkriptler GitHub'a yüklenmedi.
- Değiştirilen dosyalar güncel SHA'larıyla güncellendi; doğrulama okuması bu turdan sonra yapılacak.

## Açık kontroller — sonraki tur
- Fiziksel proje grubunun kaynak denetimi tamamlandı.
- Uygulama dışa aktarımında henüz ayrıntılı olarak incelenmemiş sohbet başlıklarına dön; proje eşleşmelerini ve mevcut indeksleri kanıtla karşılaştır.


### 2026-12-30 — Uygulama dışa aktarımı: mevcut proje indekslerinin çapraz kontrolü

| Proje / kayıt | Ham dışa aktarım kontrolü | Sonuç |
|---|---|---|
| PDF → EPUB Dönüştürücü | `Web Uygulaması Tavsiyeleri` — ID `6976342f-6f94-8327-a98d-c8f1c5114afd`; 2026-01-25; 16 mesaj kaydı (8 kullanıcı, 8 asistan). Gemini tarafında 1 kaynak / 7 mesaj. | Mevcut kaynak sentezi, ChatGPT indeksi ve proje geçmişiyle uyumlu. Ek metadata'sı (iki app.py, PDF ve EPUB) kaynak sentezinde doğru sınırlandırılmış; dosyaların içeriğinin bağımsız test edildiği iddia edilmiyor. Çoklu dosya dönüşümü kullanıcı tarafından kesin karar olarak verilmemiş. Belge değişikliği gerekmedi. |
| Pixelfang: Snake Maze | `Oyun İnceleme Raporu` — 67 mesaj; `Pixelfang geliştirme ve Android test kontrolü (10)` — 24 mesaj. | Kaynak indeksi iki sohbeti toplam 91 ChatGPT mesaj kaydı olarak doğru listeliyor. Sentezde 9 sohbet / 195 toplam Gemini+ChatGPT envanteriyle uyumlu. Kullanıcının bildirdiği Modern tema ve Game Over sorunları açık hata olarak kalıyor; asistanın build/test beyanları bağımsız doğrulama sayılmıyor. |
| İZ GAME | `İZ GAME` — ID `6a11d089-5f2c-83eb-b00a-032cd5a6eec8`; 100 mesaj kaydı (17 kullanıcı, 83 asistan). | Ayrıntılı sentezdeki kimlik ve rol dağılımı ham JSON ile eşleşiyor. Önceki kapsamlı proje denetiminde 4 Gemini + 1 ChatGPT kaynak sayımı zaten işlenmiş; bu turda tekrar yazım yapılmadı. |
| KPSS tercih/Excel sohbet dizisi | 17–18.12.2026 tarihli dört `KPSS Promptu Hazırlama` sohbeti ve 16.12.2026 `Ücretsiz görev limitleri (10)` kaydı. | KPSS Tercih Analizi ve Excel Otomasyonu klasörü 24.12.2026 tarihinde kullanıcının talebiyle arşivden çıkarılmıştır. Bu sohbetler yeniden proje kaynağı olarak eklenmedi; silme denetim izi ve kullanıcı kapsam kararı korundu. `Ücretsiz görev limitleri` ise çapraz bağlam olarak kesin projeye atanmadı. |

- Bu çapraz kontrolde PDF→EPUB, Pixelfang ve İZ GAME belgelerinde yeni bir kaynak sayımı veya sınıflandırma hatası bulunmadı; mevcut dosyalar gereksiz yere değiştirilmedi.
- KPSS projesi kullanıcı talimatına uygun biçimde arşiv dışında bırakıldı.
- Yeni proje kökü açılmadı; kanonik proje envanteri değişmedi.
- Ham dışa aktarım JSON/ZIP/transkriptleri GitHub'a yüklenmedi.

## Açık kontroller — sonraki tur
- Uygulama kaynak manifestinde henüz doğrudan proje senteziyle karşılaştırılmamış kalan ChatGPT sohbetlerini ve çapraz bağlam kayıtlarını taramaya devam et.
- Özellikle uygulama adı taşımayan kısa teknik/iyileştirme sohbetlerini, yalnızca mesaj içeriği mevcut bir projeyle açık bağ kuruyorsa eşleştir; aksi durumda belirsiz olarak bırak.
