# Gemini + ChatGPT Birleşik Proje Dışa Aktarımı — Eşleştirme ve Güncelleme Raporu

**Kaynak:** Kullanıcının sağladığı `tum_projeler_tam_export.zip`
**Hedef:** Yalnızca `archive_v2` dalı

## Kaynak arşivinin kapsamı
ZIP ana indeksi:
- 83 proje/konu kümesi
- 623 ham sohbet: 524 Gemini, 99 ChatGPT
- 5.797 mesaj

83 kümenin tümü yazarlık/uygulama/fiziksel proje değildir. Genel konu koleksiyonları, tek seferlik sohbetler, marka çalışması ve iş fikirleri de bulunur.

## archive_v2 güncel proje yapısı

| Kategori | Proje klasörü |
|---|---:|
| Uygulama | 33 |
| Yazarlık | 21 |
| Fiziksel | 4 |
| **Toplam** | **58** |

## Son eklenen projeler ve eşleştirmeler
- `Diger/ai-debate-hub` → `Uygulama/ai-debate-hub`. 2026-10-21 tarihli Canvas oluşturma kaydı, aynı gün AI Debate Hub gereksinim konuşmasıyla eşleşti; toplam 2 Gemini sohbeti / 5 mesaj olarak güncellendi. Canvas içeriği dışa aktarımda yoktur.
- `Diger/bilimkurgu-evreni-gelistirme` → `Yazarlık/bilimkurgu-evreni-gelistirme`. 2026-03-20 tarihli iki Gemini sohbeti, teknolojik olarak ayrışmış iki topluluk fikrini ve AI kaynaklı çöküş temasını içerir.
- `Diger/kurumsal-uygulama-mimarisi` içindeki `Second Brain AI` kişisel operasyon merkezi fikri ayrı `Uygulama/second-brain-ai` projesine ayrıldı.
- Aynı 2026-04-25/26 Gemini sohbetinin kurumsal platform bölümü mevcut `Uygulama/sirius-enterprise-nexus` projesine eklendi. İki uygulama aynı ürün olarak birleştirilmedi.

## Diger koleksiyonlarının sınıflandırılması
35 `Diger` kümesinin çoğu genel bilgi/tek seferlik konu arşividir; yeni proje olarak dönüştürülmedi.
- Sağlıkla ilişkili kişisel içerikler proje arşivine aktarılmadı.
- KPSS tercih/akademik performans koleksiyonları kapsam dışıdır.
- `Diger/genel-ve-tek-seferlik` tekil sohbet koleksiyonudur, proje değildir.

## Kategori belirsizliği nedeniyle bekletilenler
- `Ust_Marka/sirius-brahim-kisisel-marka`: mevcut ana kategorilere zorla yerleştirilmedi.
- `Diger/turk-can`: ayrı proje olduğu doğrulanmadığından taşınmadı.

## Daha önceki eşleştirme kararları
- `Is_Fikirleri/havuzlu-kafe-tasarimi` → `Fiziksel/dogal-kafe-bahce-lezzet`.
- `Is_Fikirleri/podcast-projesi` → `Yazarlık/podcast-projesi`.
- `Uygulama/dort-islem-bulmaca-oyunu` → `Uygulama/matematik-islem-bulmacasi`.
- `Yazarlık/dunyanin-sonu-kisa-filmi` → `Yazarlık/men-rabbuke`.
- Şeytanın Laneti ve Şeytanın Gözyaşları ayrı tutuldu.
- Finans araştırma, TradingView screener ve algoritmik ticaret kullanıcı kararıyla tek proje çatısında birleştirildi.
- Kromatik Sudoku ve Triangle / Üçgen Oyunu ayrı tutuldu.
- AI Whispers ve YouTube Film Tanıtım Shorts ayrı tutuldu.

## Ham sohbet ve ek aktarım sınırı
Ham sohbet Markdown, ZIP, `conversations-000.json`, `conversations-001.json` ve ikili ekler bu dala yüklenmedi. Kaynak referansları, tam transkript ve ek dosya kopyası değildir.

## 29.12.2026 — ZIP içe aktarma sonrası kanonik eşleştirmeler
- `Uygulama/balikgozu-galeri` → `Uygulama/web-uygulama-gelistirme` (aynı 03.07.2026 Gemini kaydı).
- `Yazarlık/dunyanin-sonu-kisa-filmi` → `Yazarlık/men-rabbuke` (aynı 14.03.2026 ChatGPT kaydı).
- `Uygulama/fiziksel-tetris` → `Fiziksel/soma-pentomino-bulmacasi` (aynı ürün fikrinin evrimi).
Üç tekrar/alias klasörü kaldırıldı.

## 29.12.2026 — İkinci semantik kaynak sınırı denetimi
- Telefon benzerlik sohbeti `celebrity-score` klasöründen `telefon-karsilastirma-uygulamasi` projesine ayrıldı.
- Yürüyüş ödülü sohbeti `onayla-beni` klasöründen `adim-odullu-uygulama` projesine ayrıldı.
- Bilye/ritim sohbeti `kromatik-sudoku` klasöründen `mermer-ritim-oyunu` projesine ayrıldı; Triangle kaydı Kromatik kaynaklarından çıkarıldı.

## 29.12.2026 — Yazarlık ve uygulama kaynak sınırı düzeltmeleri
- Son Kitap distopyası, Sarı Romanı/Google Books yayınlama projesinden ayrıldı.
- Tanrı ile Diyalog, Ayna Hikâyesi'nin erken taslağı olarak tek kanonik kökte birleştirildi.
- PixelFang başlangıç telefon bulmaca sorusu aynı 87 mesajlık oyun geliştirme sohbetinin keşif başlangıcı olarak sınıflandırıldı.
- AI Yazar Stüdyosu grubundan Dilekçe Stüdyosu AI ve AI Kodlama Tarayıcısı ayrıldı; AI Debate Hub kaynakları birleştirildi. AI Yazar Stüdyosu doğrudan kapsamı, ChatGPT kaynak sayımı düzeltmesiyle 24 sohbet / 529 mesaj olarak güncellendi.
- Sirius AI Haber 14 sohbet / 500 mesaj; Cinethos 32 sohbet / 741 mesaj; PDF → EPUB 2 sohbet / 23 mesaj olarak doğrulandı.

## 29.12.2026 — Finans kaynak denetimi ve kullanıcı kararıyla birleştirme
- Yatırım Araştırma Asistanı 6 sohbet / 31 mesaj, TradingView 2 sohbet / 20 mesaj ve Algoritmik Ticaret 1 sohbet / 1 mesaj olarak kaynak sahipliği açısından doğrulandı.
- Kullanıcı kararıyla üçü `Uygulama/yatirim-arastirma-asistani` altında birleştirildi; eski modül belgeleri alt klasörlerde korundu.
- Birleşik kaynak toplamı 9 sohbet / 52 mesajdır.

## 29.12.2026 — Beş uygulama projesinin ham sohbetlerle karşılaştırılması

### Kaynakları doğrulanan, belge değişikliği gerektirmeyen projeler
- **Android Icon Pack:** 02.01.2025 ChatGPT kaydı `677681b8-fc74-8011-8f6b-c66860a863f6`; 2 mesaj. README, karar ve sentez yalnızca yöntem sorusu olduğunu doğru yansıtıyor.
- **AR Görev ve Yerel Ödül Uygulaması:** 29.01.2025 ChatGPT kaydı `679a88bd-b038-8011-8e63-222d015db07c`; 2 mesaj. Yerel işletme indirimleri, görev tamamlama ve AR motivasyon noktaları doğru eşlenmiş; hedef kullanıcı/şehir/ödül doğrulama yöntemi açık.

### Kaynak kapsamı ve ek metadata'sı güncellenen projeler
- **At Yarışı Analiz Programı:** 1 ChatGPT sohbeti. Kullanıcının 13.02.2026 10:02 tarihli yalnızca tahmin odaklı sistem tercihi; son iki günden artımlı güncelleme isteği; her hipodrom/koşu için ayrı favori ve sürpriz beklentisi netleştirildi. JSON ek metadata'sında `tjk_turkish_only.db` (77,615,104 byte, iki ek kaydı) ve `14.02.2026-TampaBayDownsABD-GunlukYarisSonuclari-TR.csv` (7,766 byte) görüldü. Dosya baytları erişilebilir ZIP/repo içinde yok; içerikleri doğrulanmadı.
- **Element Savaş Oyunu:** 1 Gemini + 1 ChatGPT sohbeti. ChatGPT JSON'unda 3 message node ve 2,775 byte `Notes_261029_212803.txt` eki doğrulandı. Önceki sentezde tek ham kaynak dosyası sayılması ve kaynak indeksinde 2 mesaj yazılması düzeltildi. Ek, Gemini öneri metnidir; bağımsız sohbet veya kimyasal doğrulama değildir.

### Ayrı projeye ayrılan aynı sohbet içindeki ikinci oyun fikri
- **Mobil Lades:** 19.03.2026 Gemini konuşmasının ilk iki turu ve 19.03.2026 ChatGPT sohbeti Lades'e aittir. Kullanıcı nihai asenkron/senkron/hibrit modeli seçmedi.
- Aynı Gemini konuşmasının 09.04.2026 tarihli sonraki üç turu Dekalog afişi esinli kelime-kare ve dallanan 2D grid oyununu tarif eder. Bu, Lades'in özelliği değil ayrı bir oyun fikridir.
- **Kelime Labirenti** adıyla `Uygulama/kelime-labirenti` kökü açıldı. Orijinal tam Gemini transkripti Mobil Lades'te tek kopya olarak korunur; Kelime Labirenti klasöründe ham transkript kopyası oluşturulmadı.

Güncel kanonik sayım: **Uygulama 33, Yazarlık 21, Fiziksel 4; toplam 58 proje**.


## 29.12.2026 — Sonraki beş uygulama projesinin ham sohbet karşılaştırması

### İlham Uygulaması
- 11.10.2026 tarihli 1 Gemini sohbeti / 2 mesaj doğrulandı.
- Kullanıcı mevcut `6yildiz9-maker/ilham` deposunun ve yerel uygulama dosyasının incelenmesini istedi.
- Gemini yanıtındaki Tkinter, ThreadPoolExecutor, dahili web sunucusu, PDF/JSON ve semantik arama ayrıntıları asistan değerlendirmesidir. Yerel dosyanın baytları kaynak ZIP'te bulunmadığından bu ayrıntılar bağımsız doğrulanmış kod gerçekleri olarak kaydedilmedi.
- Kaynak indeksi platformu düzeltildi: doğrudan kaynak ChatGPT değil Gemini'dir.

### İZ Game
- 4 Gemini sohbeti / 32 mesaj ve 1 ChatGPT sohbeti / 100 mesaj doğrulandı; toplam 5 sohbet / 132 mesaj.
- Kullanıcının ana kararları: tam oyun (MVP/faz planı değil), 2D dünyada raycast 3D algısı, içeriden görünüm, ileri/geri ve sağ/sol hareket, yana/çapraz hareketin kaldırılması, duvarsız mini map üzerinde 3–4 koridorluk ve zamanla kaybolmayan kuyruk izi, merkezden dışarı kaçış, 48 elle çizilmiş harita, prosedürel üretim olmaması.
- Daha sonraki sadeleştirme isteği tarama/etkileşim mekaniklerinin kaldırılmasıdır. Menü/ayar ve ölçülü reklam talepleri karar belgesine işlendi.
- Günlük geri dönüş döngüsü ve altı AI/anonim şarkı istek olarak kaldı; tamamlanmış ürün kararı veya entegrasyon kanıtı yoktur.

### Kromatik Sudoku
- Doğrudan kaynak 8 sohbet / 178 mesajdır: Gemini 4/74, ChatGPT 4/104.
- Eski ZIP'te aynı klasörde duran 10.11.2026 bilye-ritim sohbeti Mermer Ritim Oyunu'na; 08.11.2026 üçgen koordinat sohbeti Triangle Oyunu'na aittir. İkisi Kromatik Sudoku sayımından çıkarıldı.
- 15.08.2026'da geliştirilen B çözümü (yüz başına 9 hücre) ile 25.09.2026'daki daha ince 9×9 hücre/yüz talebi farklı çözünürlüklerdir. 06.11.2026 terminal özetindeki 405 hücre çıktısı kullanıcı tarafından yetersiz bulunmuştur; uygulama doğrulaması değildir.

### Kur’an Çeviri Uygulaması
- 21.07.2026 tarihli 1 Gemini sohbeti / 2 mesaj doğrulandı; eşlenmiş ChatGPT sohbeti yoktur.
- Kullanıcı çok anlamlı Arapça kelimelerin Türkçe karşılıklarını seçilebilir gösteren, AI ile ayet/sure bağlamını değerlendiren kişisel kullanım aracı istedi. Onaylanan ayet çevirilerinin aktif sure dosyasına otomatik kaydı ve düzenlemelerin aynı dosyayı güncellemesi açık taleptir.
- Teknoloji yığını, sözlük kaynağı/lisansı, AI modeli ve çeviri kalite kontrolü kararlaştırılmamıştır. Gemini'nin teknik önerileri kullanıcı kararı olarak yazılmadı.

### Mermer Ritim Oyunu
- 10.11.2026 tarihli 1 Gemini mesajı ve sohbet kimliği kaynak referansına eklendi. Bilye düşüşünü ritimle eşleştirme fikri Kromatik Sudoku'dan bağımsızdır.

Bu beş projenin kaynak indeksleri ve temel belge setleri güncellendi. Ham ZIP/JSON ve özel sohbet transkriptleri GitHub'a yüklenmedi.


## 29.12.2026 — Sonraki uygulama kaynak karşılaştırması

### Testmatik — kaynak sayımı ve gereksinim ayrıntısı düzeltildi
- ChatGPT conversation_id `6a1349de-d7f8-83eb-ba21-70d37ff7f428`, 24.05.2026 tarihli tek sohbet.
- JSON'da 6 mesaj düğümü (1 kullanıcı mesajı) bulunuyor; önceki kaynak indeksindeki 3 mesaj sayısı 6 olarak düzeltildi.
- Kullanıcı çekirdeği: seviye profili; sınav türü veya ders bazlı soru bankası; limitsiz deneme/pratik modu; süre ve soru sayısı sınırları olan sınav modu.
- `Soru-sınav.txt` (6.265 byte) ek metadata'sı ve içeriği incelendi. Bu metin asistan tarafından hazırlanmış örnek plandır; içindeki Kotlin/Compose, Room, çizim, AI, istatistik ve monetizasyon önerileri kullanıcı kararı değildir.
- README, CURRENT_STATUS, DECISIONS, ayrıntılı sentez ve kaynak indeksi düzeltildi.

### PDF → EPUB — kaynak sentezi kapsamı düzeltildi
- ChatGPT `6976342f-6f94-8327-a98d-c8f1c5114afd`: 16 mesaj düğümü / 8 kullanıcı mesajı; Gemini 25.01.2026 kaynak segmentiyle birlikte 2 sohbet.
- ChatGPT ek metadata'sında iki `app.py`, iki `kitaptest.pdf` ve bir `deneme1.epub` kaydı yer alıyor.
- Kullanıcının EPUB görünümü ve satır başı karakter bozulması sorunlarını bildirdiği, `epub_builder.py` taslağına geçmeyi kabul ettiği doğrulandı. Çoklu dosya dönüştürme sorusu kesin karar olarak yazılmadı.
- Ayrıntılı kaynak sentezindeki hatalı "1 ham sohbet dosyası" ifadesi düzeltildi. Dosya eklerinin davranışı yeniden çalıştırılarak test edilmiş değildir.

### Mevcut belgeleriyle eşleşen diğer projeler
- **PixelFang:** 7 Gemini + 2 ChatGPT sohbeti. ChatGPT kaynak indeksindeki 09.11.2026 (67 mesaj) ve 29.11.2026 (24 mesaj) kayıtları, JSON'daki 67 ve 24 mesaj düğümüyle eşleşiyor. 29.11 kaydındaki özel yem değerleri ve devam eden modern tema/Game Over sorunları mevcut zaman çizelgesinde doğru temsil edilmiş.
- **Vortex Drift: 313:** 2 Gemini + 2 ChatGPT sohbeti / 24 mesaj. 23.05.2026 Android oyun planı ve 18.09.2026 motosiklet görsel talebi mevcut kaynak indeksleriyle eşleşiyor; 10.05 Gemini araba oyunu fikrinin kullanıcı tarafından Vortex'in ilk fikri olarak bağlanması korunuyor.
- **Triangle / Üçgen Oyunu:** 08.11.2026 tarihli 1 ChatGPT sohbeti / 8 mesaj düğümü. Eşkenar üçgen geometrisi ve 32 birim aralık konuşması mevcut README kapsamıyla eşleşiyor; hesaplanan koordinatların dik öteleme olup olmadığı ayrıca doğrulanmalı.
- **Etkileşimli Film Afişi Duvarı:** `web-uygulama-gelistirme` klasörü PDF→EPUB değildir. ChatGPT başlığı `Web Uygulaması Tavsiyeleri` olan 25.01.2026 kaydı PDF→EPUB projesine aittir; iki ürün sınırı ayrı tutulmuştur.

Bu turda kanıtlanmış belge düzeltmeleri Testmatik ve PDF→EPUB sentezinde yapıldı. Diğer üç projenin kaynak sayımı ve temel kapsamı mevcut belgeleriyle tutarlı bulundu.


## 30.12.2026 — Kitap Parçaları Arşivi kaynak sınırı

- 23.10.2026 tarihli ChatGPT **Uygulama Planı** sohbeti (`6adbcbee-3564-83ed-b981-e7223a50cb79`, 8 mesaj / 2 kullanıcı + 6 asistan) yaklaşık 1.000 PDF metin parçasının teknik ve anlamsal kimliğini oluşturma fikrinin doğrudan kaynağıdır.
- Aynı sohbetteki CineTrack ilişki keşfi uyarlama talebi ayrı ürün bağlamıdır; PDF motoruna aktarılmamıştır.
- 30.12.2026 tarihinde kullanıcı, projeyi AI/LLM'siz genel amaçlı belge işleme ve bilgi keşfi motoru olarak bağımsız sürdürmeyi onayladı. İlk sohbetteki LLM/embedding önerileri tarihsel asistan önerileri olarak kalır; güncel mimari kararı değildir.


## 30.12.2026 — AI Yazar Stüdyosu kaynak indeksi düzeltmesi
- 2026-03-01 — ChatGPT **Profesyonel Versiyon Mimari** — `69a4a820-70b4-832f-8e31-6653275358eb` — 14 mesaj. Bu doğrudan proje kaynağı zaman çizelgesinde bulunmasına rağmen ChatGPT kaynak indeksinde eksikti; indekse eklendi.
- ChatGPT doğrudan kaynakları 7 sohbet / 261 mesajdır. Önceki birleşik referanstaki 260 mesaj ve 528 toplam, ChatGPT tarafında bir mesaj eksik sayılmıştır; Gemini tarafı 17 sohbet / 268 mesaj olarak referans belgesinden korunmuştur. Güncel birleşik toplam 24 sohbet / 529 mesajdır.


## 30.12.2026 — Son Kitap / Kitap Parçaları Arşivi kaynak sınırı düzeltmesi

- 2026-10-23 Gemini `2026-10-23_metin-metnin-teknik.md` (2 mesaj) ve aynı günkü ChatGPT `Uygulama Planı` (ID `6adbcbee-3564-83ed-b981-e7223a50cb79`, 8 mesaj) **Kitap Parçaları Arşivi / PDF Bilgi Motoru** projesinin doğrudan kaynaklarıdır; toplam 2 sohbet / 10 mesaj.
- Bu iki 2026-10-23 kaydı daha önce Son Kitap kaynak geçmişinde görünüyordu; Son Kitap'tan çıkarılarak PDF bilgi motoruna eşlendi.
- Son Kitap'ın doğrudan kaynağı yalnızca 2026-02-12 ChatGPT `Distopik Kitap Arşivi` sohbetidir (ID `698db6ea-fd74-8332-84a9-98a7498a36a7`, 4 mesaj).
- 2025-12/2026-01 tarihli üç Gemini kaydı Sarı Romanı / Google Books yayınlama projesinde kalır; Son Kitap'a dahil değildir.
