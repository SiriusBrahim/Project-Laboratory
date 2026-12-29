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
| Uygulama | 34 |
| Yazarlık | 21 |
| Fiziksel | 4 |
| **Toplam** | **59** |

## Son eklenen projeler ve eşleştirmeler
- `Diger/ai-debate-hub` → `Uygulama/ai-debate-hub`. 2026-10-21 tarihli Canvas oluşturma kaydı, aynı gün AI Debate Hub gereksinim konuşmasıyla (4 mesaj) eşleşti; toplam 2 Gemini sohbeti / 5 mesaj olarak güncellendi. Canvas içeriği dışa aktarımda yoktur.
- `Diger/bilimkurgu-evreni-gelistirme` → `Yazarlık/bilimkurgu-evreni-gelistirme`. 2026-03-20 tarihli iki Gemini sohbeti, teknolojik olarak ayrışmış iki topluluk fikrini ve AI kaynaklı çöküş temasını içerir.
- `Diger/kurumsal-uygulama-mimarisi` içindeki `Second Brain AI` kişisel operasyon merkezi fikri ayrı `Uygulama/second-brain-ai` projesine ayrıldı. Kullanıcı 2026-04-26 tarihinde fikrin daha sonra ele alınmak üzere korunmasını istedi.
- Aynı 2026-04-25/26 Gemini sohbetinin kurumsal platform bölümü mevcut `Uygulama/sirius-enterprise-nexus` projesine eklendi. İki uygulama aynı ürün olarak birleştirilmedi. SEN kaynak referansı 4 sohbet / 38 mesaj olarak güncellendi.

## Diger koleksiyonlarının sınıflandırılması
35 `Diger` kümesinin çoğu genel bilgi/tek seferlik konu arşividir; yeni proje olarak dönüştürülmedi. Bilim, din, felsefe, sağlık, donanım, sosyal iletişim ve yatırım konuları ayrı bir ana kategoriye zorla taşınmadı.
- `Diger/beslenme-ve-kilo-takibi` gibi sağlıkla ilişkili kişisel içerikler proje arşivine aktarılmadı.
- `Diger/kpss-tercih-listesi` ve `Diger/kpss-ve-akademik-performans-takibi` kapsam dışıdır.
- `Diger/genel-ve-tek-seferlik` tekil sohbet koleksiyonudur, proje değildir.

## Kategori belirsizliği nedeniyle bekletilenler
- `Ust_Marka/sirius-brahim-kisisel-marka`: kişisel marka/kimlik çalışması mevcut iki ana kategoriye zorla yerleştirilmedi.
- `Diger/turk-can`: anthem/album-cover tasarım kaydı; ayrı bir yazarlık veya uygulama projesi olduğu doğrulanmadığından taşınmadı.

## Daha önceki eşleştirme kararları
- `Is_Fikirleri/havuzlu-kafe-tasarimi` → `Fiziksel/dogal-kafe-bahce-lezzet`.
- `Is_Fikirleri/podcast-projesi` → `Yazarlık/podcast-projesi`.
- `Uygulama/dort-islem-bulmaca-oyunu` → `Uygulama/matematik-islem-bulmacasi`.
- `Yazarlık/dunyanin-sonu-kisa-filmi` → `Yazarlık/men-rabbuke`.
- Şeytanın Laneti ve Şeytanın Gözyaşları ayrı tutuldu.
- TradingView Bot, Yatırım Araştırma Asistanı ve Algoritmik Ticaret Araştırma Sistemi ilk arşiv sınıflandırmasında ayrı tutuldu; 29.12.2026 kullanıcı kararıyla tek bir proje çatısında birleştirildi.
- Kromatik Sudoku ve Triangle / Üçgen Oyunu ayrı tutuldu.
- AI Whispers ve YouTube Film Tanıtım Shorts ayrı tutuldu.

## Ham sohbet ve ek aktarım sınırı
Ham sohbet Markdown, ZIP, `conversations-000.json`, `conversations-001.json` ve ikili ekler bu dala yüklenmedi. Depo public olduğu için kişisel yazışma ve olası gizli bilgi riski gözetildi.


## 29.12.2026 ZIP içe aktarma sonrası kanonik eşleştirmeler

- `Uygulama/balikgozu-galeri` klasörü, 2026-07-03 tarihli aynı Gemini sohbetini (3 mesaj; `2026-07-03_uygulama-veri-mobil.md`) temsil eden mevcut `Uygulama/web-uygulama-gelistirme` / “Etkileşimli Film Afişi Duvarı” kaydıyla eşleşir. Ayrı proje olarak tutulmadı.
- `Yazarlık/dunyanin-sonu-kisa-filmi` klasörü, aynı 2026-03-14 ChatGPT kaynağına (4 mesaj; `chatgpt_2026-03-14_men-rabbuke-k-sa-film.md`) dayalı mevcut `Yazarlık/men-rabbuke` projesinin ZIP klasör adıdır.
- `Uygulama/fiziksel-tetris` ayrı uygulama değildir; fiziksel Tetris'ten Soma/Pentomino bulmacasına evrilen aynı projenin önceki klasörüdür. Ayrıntılı 23.12.2026 kaynak arşivi `Fiziksel/soma-pentomino-bulmacasi/sources/` altına taşınmıştır.

Üç takma/tekrar klasörü kaldırıldı. Bu ilk normalizasyon aşamasında envanter 31 Uygulama, 21 Yazarlık ve 4 Fiziksel proje olmak üzere 56 klasördü; sonraki semantik ayrıştırmaların ardından güncel sayı 34 Uygulama, 21 Yazarlık ve 4 Fiziksel proje olmak üzere 59 klasördür.

## 29.12.2026 — İkinci semantik kaynak sınırı denetimi

- 2026-08-10 telefon benzerlik sohbeti celebrity-score klasöründen ayrılarak Uygulama/telefon-karsilastirma-uygulamasi projesine alındı.
- 2026-07-15 yürüyüş ödülü sohbeti onayla-beni klasöründen ayrılarak Uygulama/adim-odullu-uygulama projesine alındı.
- 2026-11-10 bilye/ritim sohbeti kromatik-sudoku klasöründen ayrılarak Uygulama/mermer-ritim-oyunu projesine alındı.
- 2026-11-08 Triangle kaydı Kromatik Sudoku'nun kaynak referansından çıkarıldı; kanonik kaynak triangle-oyunu klasöründedir.
- 13 Bulut zaman çizelgesindeki 2026-03-20 Sonsuz Merdiven düşünce deneyi kaydı çıkarıldı.

Güncel kanonik envanter: 34 Uygulama, 21 Yazarlık, 4 Fiziksel; toplam 59 proje. Ham sohbet transkriptleri depoya eklenmedi.

## 29.12.2026 — Ham transkriptle doğrulanan üçüncü sınır düzeltmesi

- `2026-02-12 Distopik Kitap Arşivi` (`698db6ea-fd74-8332-84a9-98a7498a36a7`, 4 mesaj) 2087 yılında kitapların yasaklandığı Mira merkezli kısa öykü **Son Kitap**'tır. Yeni kanonik klasör: `Yazarlık/son-kitap`.
- Önceki `Yazarlık/son-kitap` klasöründeki Sarı romanı/Google Books kaynakları `Yazarlık/sari-romani-yayinlama` olarak yeniden adlandırıldı. Bu klasörde 3 Gemini sohbeti / 81 mesaj bulunur.
- `Tanrı ile Diyalog` (`68402186-f284-8011-aab6-d8b01ba1e20c`) ve `Ayna Hikayesi` (`69ae3b41-2f38-832b-b72a-3b69b57fcb75`) aynı bulutlar üzerindeki ayna/Tanrı karşılaşmasını kurar. Tanrı ile Diyalog erken çalışma adı/ilk diyalog taslağı olarak kanonik `Yazarlık/ayna-hikayesi` köküne birleştirildi; eski belge seti nested tarihsel snapshot'ta saklandı. Özgürlük ve Sorumluluk tematik çapraz kaynak statüsündedir.
- PixelFang'ın 2026-02-16 tarihli ilk telefon bulmaca sorusu aynı 87 mesajlık mobil oyun geliştirme sohbetinin keşif başlangıcıdır; ayrı proje değildir.
- PixelFang 2026-11-26 denetim isteminde geçen CineBabylonTower URL'si ayrı 3D prototip bağlantısıdır; PixelFang'ın parçası değildir.
- Son Kitap taslağındaki sürdürülebilir enerji paragrafı kullanıcı tarafından öykü kanonu olarak onaylanmamıştır; açık kaynak anomalisi olarak kaydedilir.

Kanonik sayım: 34 Uygulama, 21 Yazarlık, 4 Fiziksel; toplam 59 kök proje.

## 29.12.2026 — AI Writer kaynak grubunun ayrıştırılması

Ham kaynak grubundaki AI Writer Studio klasörünün 23 Gemini sohbeti / 288 mesaj içeriği, konu ve kullanıcı hedefi bakımından yeniden incelendi. Altı sohbet Literary OS'un doğrudan gereksinim kaynağı olmadığı için ayrıldı:

- `2026-03-10_dilekce-yapay-olay.md` (1 sohbet / 5 mesaj) → yeni `Uygulama/dilekce-studyosu-ai` kökü.
- `2026-10-21_chatgpt-gemini-chrome.md` (1 sohbet / 4 mesaj) → mevcut `Uygulama/ai-debate-hub` köküne taşındı; aynı tarihli Canvas kayıt sohbetiyle eşleşir.
- `2026-11-16_yapay-plan-tarayici.md` (1 sohbet / 4 mesaj) → yeni `Uygulama/ai-kodlama-tarayicisi` kökü.
- `2026-02-01_whatsapp-google-eger.md` (1 sohbet / 4 mesaj) kişisel dijital klon chatbot keşfi olarak kapsam dışı bırakıldı; ayrı ürün gereksinimi oluşmadı.
- `2026-10-03_ollama-github-alan.md` (1 sohbet / 1 mesaj) ve `2026-10-17_ucretsiz-ollama-openrouter.md` (1 sohbet / 2 mesaj) genel yerel model/kodlama AI araştırması olarak işaretlendi; AI Kodlama Tarayıcısı için doğrudan gereksinim kaynağı sayılmadı.

Böylece AI Yazar Stüdyosu doğrudan kaynak toplamı 24 sohbet / 528 mesaj olarak düzeltildi: Gemini 17 sohbet / 268 mesaj, ChatGPT 7 sohbet / 260 mesaj. AI Debate Hub 2 sohbet / 5 mesaja ulaştı. Dilekçe Stüdyosu AI ve AI Kodlama Tarayıcısı ayrı erken aşama proje kökleri olarak açıldı.

Güncel kanonik envanter: **34 Uygulama, 21 Yazarlık, 4 Fiziksel; toplam 59 proje**.


## 29.12.2026 — Haber, film/dizi ve web uygulaması kaynak kapsamı doğrulaması

- **Sirius AI Haber:** Doğrudan ürün kaynakları 14 sohbet / 500 mesajdır (Gemini 10/334; ChatGPT 4/166). 06.04.2026 SIRIUSAI logo sohbeti 1/6 olası marka bağlamıdır; haber uygulamasına açık bağ kurulmadığı için doğrudan sayımdan çıkarılmıştır.
- **Cinethos / CineTrack:** Doğrudan kaynak toplamı 32 sohbet / 741 mesajdır (Gemini 22/380; ChatGPT 10/361). ChatGPT kaynak indeksinde 30.10.2025 “Uygulama geliştirme sıralaması” ilk ürün sohbeti olarak eklendi.
- **Etkileşimli Film Afişi Duvarı:** 03.07.2026 tarihli 3 mesajlık Gemini kaydı ayrı bir web/mobil poster duvarı konseptidir. Cinethos'un bir modülü olduğuna dair doğrudan kanıt olmadığından ayrı kök proje olarak korunur.
- **PDF → EPUB:** 25.01.2026 tarihli Gemini ve ChatGPT kaynakları PDF'den EPUB'a dönüştürme uygulamasını tanımlar; CineTrack veya poster duvarıyla aynı ürün değildir.

Bu denetim proje kök sayılarını değiştirmez: 34 Uygulama, 21 Yazarlık, 4 Fiziksel; toplam 59.


## 29.12.2026 — PDF → EPUB Dönüştürücü kaynak kapsamı

- Kaynaklar: 25–26.01.2026 tarihli iki sohbet / 23 mesaj (Gemini 1/7; ChatGPT 1/16).
- Ürün odağı, PDF veya görsel girdilerinden OCR, kapak ve metadata işlemleriyle EPUB çıktısı üretmektir.
- Konuşmalarda OCR hataları, satır başı bozuk karakterler, sayfa numarası/dipnot ayrıştırma, kapak tespiti, dosya türü seçimi, çoklu PDF metadata kapsamı ve mobil dağıtım ele alınmıştır.


## 29.12.2026 — Finans araştırma projeleri ham sohbet sahipliği denetimi

- **Yatırım Araştırma Asistanı:** Doğrudan 6 sohbet / 31 mesaj (Gemini 5/29; ChatGPT 1/2). 04.06.2026 TradingView Bot Gemini/ChatGPT sohbetleri doğrudan kaynak setinden çıkarıldı. 17.03.2026 Polymarket/Claude video-bot keşfi ayrı çapraz bağlamdır ve doğrudan sayılmaz.
- **TradingView Bot / Sirius AI Market Scanner:** Doğrudan 2 sohbet / 20 mesaj (Gemini 1/2; ChatGPT 1/18). İki 04.06.2026 sohbeti yalnızca bu projeye atanır.
- **Algoritmik Ticaret Araştırma Sistemi:** 15.11.2026 tarihli 1 Gemini sohbeti / 1 mesaj. Kaynak kimliği diğer iki projeyle eşleşmez. Kullanıcının atıf yaptığı altı sayfalık teknik makale ham ZIP'te bulunmadığından ek kaynak içeriği doğrulanamamıştır.
- Ham ZIP'te TradingView ChatGPT transkriptinin `eslesmemis_7_sohbet` altındaki kopyası kanonik proje klasöründeki dosyayla byte-for-byte aynı SHA-256'ya sahiptir; ikinci sohbet olarak sayılmadı.
- Sonuç: Üç projenin doğrudan kaynakları 9 sohbet / 52 mesajdır. Ortak conversation ID veya iki farklı projeye atanmış aynı doğrudan sohbet kalmamıştır. TradingView Bot'un iki sohbetinin Yatırım Araştırma Asistanı kaynak toplamında bulunması eski atama hatasıydı; düzeltildi.


## 29.12.2026 — Üç finans projesinin tek proje olarak birleştirilmesi

Yatırım Araştırma Asistanı, TradingView Bot / Sirius AI Market Scanner ve Algoritmik Ticaret Araştırma Sistemi kullanıcı kararıyla tek üründe birleştirildi. Kanonik kök `Uygulama/yatirim-arastirma-asistani`; eski TradingView ve Algoritmik Ticaret proje belgeleri `modules/tradingview-screener/` ve `modules/algorithmic-trading/` altında tutulur. Birleşik kaynak kapsamı 9 sohbet / 52 mesajdır (Gemini 7/32; ChatGPT 2/20). Önceki 21. bölümdeki kaynak sahipliği tablosu tarihsel denetimdir; üç ürünün ayrı geliştirilmesi yönünde güncel karar değildir.
