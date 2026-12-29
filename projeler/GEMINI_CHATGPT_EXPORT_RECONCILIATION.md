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
| Uygulama | 36 |
| Yazarlık | 21 |
| Fiziksel | 4 |
| **Toplam** | **61** |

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
- TradingView Bot, Yatırım Araştırma Asistanı ve Algoritmik Ticaret Araştırma Sistemi ayrı tutuldu.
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
- 2026-10-23 PDF kitap parçası metadata ve uygulama planı sohbetleri Yazarlık/son-kitap yerine Uygulama/kitap-parcalari-arsivi altında toplandı.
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

Güncel kanonik envanter: **36 Uygulama, 21 Yazarlık, 4 Fiziksel; toplam 61 proje**.


## 29.12.2026 — Haber, film/dizi ve web uygulaması kaynak kapsamı doğrulaması

- **Sirius AI Haber:** Doğrudan ürün kaynakları 14 sohbet / 500 mesajdır (Gemini 10/334; ChatGPT 4/166). 06.04.2026 SIRIUSAI logo sohbeti 1/6 olası marka bağlamıdır; haber uygulamasına açık bağ kurulmadığı için doğrudan sayımdan çıkarılmıştır.
- **Cinethos / CineTrack:** Doğrudan kaynak toplamı 32 sohbet / 741 mesajdır (Gemini 22/380; ChatGPT 10/361). ChatGPT kaynak indeksinde 30.10.2025 “Uygulama geliştirme sıralaması” ilk ürün sohbeti olarak eklendi. 23.10.2026 “Uygulama Planı” tam sohbeti Kitap Parçaları Arşivi kaynağıdır; yalnızca seçili ilişki keşfi talebi CineTrack'e çapraz bağlamdır.
- **Etkileşimli Film Afişi Duvarı:** 03.07.2026 tarihli 3 mesajlık Gemini kaydı ayrı bir web/mobil poster duvarı konseptidir. Cinethos'un bir modülü olduğuna dair doğrudan kanıt olmadığından ayrı kök proje olarak korunur.
- **PDF → EPUB:** 25.01.2026 tarihli Gemini ve ChatGPT kaynakları PDF'den EPUB'a dönüştürme uygulamasını tanımlar; CineTrack veya poster duvarıyla aynı ürün değildir.

Bu denetim proje kök sayılarını değiştirmez: 36 Uygulama, 21 Yazarlık, 4 Fiziksel; toplam 61.


## 29.12.2026 — E-posta/PDF/kitap parçası uygulama zinciri kaynak denetimi

- **Outlook E-posta Arşivleme:** 10–11.10.2026 Gemini sohbeti (1 sohbet / 31 mesaj). Seçili e-postaları TXT olarak indirme, IMAP'e geçiş, kullanıcının 1.015 e-postanın dönüştüğünü bildirmesi, e-posta kitap parçalarının PDF olarak gruplandırılması ve hikâye-PDF ilham eşleştirme dashboard'u. 1.015 sayısı kullanıcı beyanıdır.
- **Kitap Parçaları Arşivleme:** 23.10.2026 tarihinde 3 sohbet / 18 mesaj (Gemini 1/2, ChatGPT 2/16). Kullanıcı, e-postasından PDF olarak indirdiği yaklaşık 1.000 kitap parçasına teknik metadata, anlamsal kimlik, doğal dilde arama ve ilişki keşfi ekleyen ayrı masaüstü uygulaması istemiştir.
- **PDF–EPUB Dönüştürücü:** 25–26.01.2026 tarihinde 2 sohbet / 23 mesaj (Gemini 1/7, ChatGPT 1/16). PDF veya görsel girdilerini OCR/kapak/metadata işleme üzerinden EPUB'a dönüştüren ayrı web ürünü.
- Sınır kararı: Outlook veri edinme/ön işleme hattıdır; Kitap Parçaları Arşivi PDF'lerin katalog ve semantik keşif ürünüdür. Outlook arşivi ikincisine kaynak sağlayabilir ancak otomatik entegrasyon kanıtlanmamıştır. PDF–EPUB ise dönüştürme çıktısı farklı olduğu için ayrı kalır.

Kanonik proje sayısı değişmez: **36 Uygulama, 21 Yazarlık, 4 Fiziksel; toplam 61**.


### Kitap Parçaları Arşivi — duplicate ChatGPT source ID correction

Önceki proje kaynak indeksinde 23.10.2026 ChatGPT kaydı hem `6adbcbee-3564-83ed-b981-e7223a50cb79` conversation ID hem de `chatgpt_2026-10-23_uygulama-plan.md` dosya adıyla iki satırda sayılmıştı. Ham JSON'da tek 8 mesajlık conversation kaydı bulunduğundan düzeltilmiş kapsam 2 benzersiz sohbet / 10 mesajdır (Gemini 1/2, ChatGPT 1/8). Merkezi ChatGPT source manifestindeki tek UUID ataması değişmez.
