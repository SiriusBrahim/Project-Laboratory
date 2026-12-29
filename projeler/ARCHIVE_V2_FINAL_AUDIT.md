# archive_v2 — Güncel Yapısal ve Kaynak Denetimi

**Denetim tarihi:** 29.12.2026
**Hedef dal:** archive_v2

## 1. Kanonik proje envanteri

| Kategori | Proje sayısı |
|---|---:|
| Uygulama | 34 |
| Yazarlık | 21 |
| Fiziksel | 4 |
| **Toplam** | **59** |

Kategori README dosyaları gerçek klasör isimleriyle eşleştirilmiştir. Üç yeni Uygulama projesi, daha önce başka projelerin klasörlerinde birlikte tutulan farklı ürün fikirlerinin ayrıştırılmasıyla oluşturuldu: telefon karşılaştırma, yürüyüş ödülü ve Mermer Ritim Oyunu.

## 2. Standart proje belge seti

Her proje klasöründe bulunması gereken yedi belge:
- README.md
- PROJECT_HISTORY.md
- CURRENT_STATUS.md
- DECISIONS.md
- NEXT_STEPS.md
- TIMELINE_VE_KARARLAR.md
- sources/DETAILED_SOURCE_SYNTHESIS.md

Bu turda açılan üç yeni klasörün tamamında bu yedi belge oluşturuldu. Tüm 59 proje için son recursive tree doğrulaması yapılmalıdır; bu denetim sürümü, dosya yazma işlemlerinden sonra yapılan doğrulama ile birlikte okunmalıdır.

## 3. Bu turdaki yüksek güvenli kaynak ayrıştırmaları

- celebrity-score: 2026-08-10 telefon benzerlik sohbeti telefon-karsilastirma-uygulamasi klasörüne ayrıldı. Celebrity Score/PublicPulse kaynak kümesi 3 sohbete indirildi.
- onayla-beni: 2026-07-15 yürüyüş ödülü sohbeti adim-odullu-uygulama klasörüne ayrıldı. ApproveMe kaynak kümesi 2 sohbet olarak kaldı.
- kromatik-sudoku: 2026-11-10 bilye/ritim sohbeti mermer-ritim-oyunu klasörüne ayrıldı; 2026-11-08 Triangle kaydı yalnızca triangle-oyunu projesinde tutulacak şekilde Kromatik kaynak referansından çıkarıldı.
- sirius-enterprise-nexus: 2026-04-25 Gemini sohbetindeki kurumsal SEN ve kişisel Second Brain AI bölümleri birbirinden ayrıştırıldı; marka/logo çalışması teknik SEN kapsamından ayrıldı.
- sonsuz-merdiven: 13 Bulut zaman çizelgesinden 2026-03-20 Sonsuz Merdiven düşünce deneyi kaydı çıkarıldı; bu sohbet ayrı sonsuz-merdiven-dusunce-deneyi projesindedir.

## 4. Kaynak sayımı düzeltmeleri

- AI Yazar Stüdyosu: 30 sohbet / 548 mesaj (Gemini 23, ChatGPT 7).
- Cinethos: 32 sohbet (Gemini 22, ChatGPT 10).
- PixelFang: 9 sohbet / 195 mesaj (Gemini 7, ChatGPT 2). 2026-02-16 mobil bulmaca önerisi aynı 87 mesajlık geliştirme konuşmasının keşif başlangıcıdır; 2026-11-26 CineBabylonTower URL'si ayrı prototip bağlantısıdır ve PixelFang gereksinimi değildir.

## 5. İlişkili fakat ayrı tutulan iş akışları

- Yatırım Araştırma Asistanı, TradingView Bot ve Algoritmik Ticaret Araştırma Sistemi ayrı kaldı.
- Sirius Enterprise Nexus ve Second Brain AI ayrı kaldı.
- AI Yazar Stüdyosu, AI Whispers, Podcast ve YouTube Film Tanıtım Shorts farklı ürün/içerik türleri olarak korundu.
- Kromatik Sudoku, Triangle / Üçgen Oyunu ve Mermer Ritim Oyunu ayrı kaldı.
- Ayna Hikâyesi ile Tanrı ile Diyalog ham taslakları aynı bulutlar üzerindeki dev ayna ve Tanrı/Yaratıcı karşılaşmasını tarif eder. Tanrı ile Diyalog, Ayna Hikâyesi'nin erken çalışma adı/kurgusal sahne kaynağı olarak birleştirildi; eski belge seti Ayna altında tarihsel snapshot olarak korundu.
- Sirius Atlantis / Sirius Antika içindeki uzay/astronomi kaynaklarının Bilimkurgu Evreni Geliştirme ile tema yakınlığı, aynı eser olduklarını kanıtlamaz.

## 6. Ham veri ve denetim sınırı

Ham sohbet Markdown transkriptleri, ZIP dışa aktarımları ve conversations-000/001 JSON dosyaları branch'e yüklenmedi. Dosya adı, conversation ID, kaynak indeksi veya özet tam ham transkript değildir. Bu çalışma doküman ve proje sınırı denetimidir; kod, build, canlı servis, lisans, güvenlik veya fiziksel prototip doğrulaması değildir.

## 7. Ham sohbetle doğrulanan son kaynak sınırları

- PixelFang 2026-02-16 sohbetindeki telefon bulmaca sorusu, aynı 87 mesajlık konuşmanın mobil oyun pazarını keşfetme başlangıcıdır; bağımsız uygulama değildir.
- PixelFang 2026-11-26 denetim istemindeki CineBabylonTower bağlantısı, aynı kaynak yanıtında ayrı 3D prototip olarak tanımlanmıştır; PixelFang incelemesinin kapsamı yalnızca PixelFang'dır.
- 2026-02-12 Son Kitap sohbeti, 2087 distopyası/Mira öyküsüdür; Sarı romanı ve Google Books yayınlama kayıtlarından ayrıdır.
- 2025 Tanrı ile Diyalog ve 2026 Ayna Hikâyesi kaynakları aynı bulut/ayna/Tanrı karşılaşmasının erken ve sonraki taslaklarıdır; tek Ayna kök projesinde birleştirilmiştir.


## 8. 29.12.2026 — Ham sohbetle proje sınırı doğrulaması

- **Second Brain AI / Sirius Enterprise Nexus:** Aynı 12 mesajlık Gemini sohbetinde ayrı kullanıcı hedefleri olarak geliştirildikleri doğrulandı. Second Brain kişisel operasyon merkezi olarak daha sonra ele alınmak üzere saklandı; SEN ise büyük firmalara yönelik kurumsal platform tasarımıdır. Ayrı proje kökleri korunur.
- **Bilimkurgu Evreni Geliştirme:** 20.03.2026 tarihli “Geleceğin Medeniyet Senaryoları” ChatGPT kaydı, aynı gün Gemini'de açılan iki medeniyetli gelecek sorusunun paralel kaydıdır. Kayıt Sirius Atlantis / Antika'dan buraya eşlendi. Güncel kaynak toplamı 3 sohbet / 8 mesajdır.
- **Sirius Atlantis / Sirius Antika:** 20.03.2026 paralel soru buradan çıkarılınca 8 sohbet / 45 mesaj kalır (Gemini 1/5; ChatGPT 7/40). 01.07.2026 tarihli roman serisi fikri bu projenin açık yaratıcı çekirdeğidir; diğer bilim/uzay sohbetleri referans statüsündedir.
- **Gaia / Kaan / Aylin adayı:** AI felaketi ve zombi dışı biyolojik etki sohbeti, Bilimkurgu Evreni içinde alternatif fikir olarak kaydedilir. Karakterler, adlar, mekanizma ve final Gemini tarafından önerilmiş, kullanıcı tarafından kesin kanon olarak onaylanmamıştır.

Bu güncelleme proje kök sayısını değiştirmez: Uygulama 34, Yazarlık 21, Fiziksel 4; toplam **59**.


## 9. AI Yazar Stüdyosu kaynak sınırı düzeltmesi — 29.12.2026

- AI Yazar Stüdyosu kaynak grubu 23 Gemini / 7 ChatGPT kaydı ile başlamıştı. Ham transkript incelemesi sonrası 6 Gemini sohbeti ayrıldı: 3 sohbet ayrı uygulamaya atandı (Dilekçe Stüdyosu AI, AI Debate Hub, AI Kodlama Tarayıcısı), 3 sohbet genel keşif olarak kapsam dışında bırakıldı.
- AI Yazar Stüdyosu güncel doğrudan kaynakları: **24 sohbet / 528 mesaj** (Gemini 17/268; ChatGPT 7/260).
- AI Debate Hub: **2 Gemini sohbeti / 5 mesaj**. 21 Ekim gereksinim konuşması, aynı günkü Canvas oluşturma kaydıyla eşlendi.
- Dilekçe Stüdyosu AI: **1 Gemini sohbeti / 5 mesaj**; yeni proje kökü.
- AI Kodlama Tarayıcısı: **1 Gemini sohbeti / 4 mesaj**; 16–18 Kasım çoklu ajan ve yerel kod iş akışı fikri; yeni proje kökü.
- Genel keşif: 1 Şubat kişisel klon chatbotu (4 mesaj), 3 Ekim yerel model arayışı (1 mesaj), 17 Ekim OpenRouter/yerel kodlama aracı (2 mesaj) proje kökü oluşturmadan kaynak dışı olarak kaydedildi.

Kanonik envanter güncellendi: **Uygulama 34, Yazarlık 21, Fiziksel 4; toplam 59 proje**.


## 10. Son yapısal doğrulama — AI Writer sınır düzeltmesi sonrası

- Dal: `archive_v2`.
- Kanonik proje kökleri: Uygulama 34, Yazarlık 21, Fiziksel 4; toplam **59**.
- Recursive tree tam döndü; kesilme yok.
- Standart belge seti eksik proje kökü: **0 / 59**.
- AI Yazar Stüdyosu doğrudan kaynak: 24 sohbet / 528 mesaj (Gemini 17/268; ChatGPT 7/260).
- AI Debate Hub: 2 Gemini sohbeti / 5 mesaj.
- Dilekçe Stüdyosu AI: 1 Gemini sohbeti / 5 mesaj.
- AI Kodlama Tarayıcısı: 1 Gemini sohbeti / 4 mesaj; iki genel yerel model araştırması ilişkili fakat doğrudan olmayan bağlam olarak ayrı tutuldu.
- Ham ZIP/JSON sohbet dışa aktarımları GitHub dalında: **0**.
- Yeni iki kök için README, PROJECT_HISTORY, CURRENT_STATUS, DECISIONS, NEXT_STEPS, TIMELINE_VE_KARARLAR ve sources/DETAILED_SOURCE_SYNTHESIS belgeleri mevcut.


## 11. Haber ve film uygulamaları için ham kaynak denetimi — 29.12.2026

- Sirius AI Haber doğrudan kapsamı 14 sohbet / 500 mesaj (Gemini 10/334; ChatGPT 4/166) olarak belgelendi. 06.04.2026 SIRIUSAI logo konuşması uygulamaya açıkça bağlanmadığı için 1 sohbet / 6 mesajlık ortak marka adayı statüsünde ve ürün sayımına dahil değil.
- Sirius AI Haber'de 21.04.2026 sadeleştirme kararı dedektif modülünü kaldırır, clustering mantığını korur; ortak bulut havuzu kullanıcı tarafından onaylanır. 13.05.2026'da o aşamadaki clustering kodunda kota tüketmemek için AI kullanılmaması istenir.
- Etkileşimli Film Afişi Duvarı, 03.07.2026 tarihli üç mesajlık ayrı bir web/mobil konsepttir; poster görselleri ve TMDB teması nedeniyle Cinethos ile konu yakınlığı olsa da ürün birleşmesi için kanıt yoktur.
- PDF → EPUB dönüştürücü de ayrı bir ürün olarak kalır.

Bu denetim proje sayısını değiştirmez: Uygulama 34, Yazarlık 21, Fiziksel 4; toplam **59 proje**.


## 12. PDF → EPUB Dönüştürücü kaynak kapsamı — 29.12.2026

- 25–26.01.2026 tarihli 2 sohbet / 23 mesaj (Gemini 1/7; ChatGPT 1/16).
- PDF/görsel girdilerinden EPUB üretme; OCR, sayfa numarası/dipnot ayrıştırma, kapak ve metadata işleme ayrı ürün kapsamıdır.


## 14. Önceki yapısal doğrulama — silme öncesi

- Önceki recursive Git tree: 933 kayıt.
- Önceki kanonik kökler: Uygulama 36, Yazarlık 21, Fiziksel 4; toplam 61.


## 15. Kullanıcı talebiyle kaynak temizliği — 29.12.2026

- Kullanıcının belirttiği iki uygulama kökü Uygulama kategorisinden ve bunlara ait tüm dosyalarla birlikte kaldırıldı.
- Bu uygulamalara ait 3 ham sohbet / 41 mesaj kaynak indekslerinden, ham arşiv paketinden ve dışa aktarım JSON'undan çıkarıldı.
- Yazarlık kategorisindeki farklı eserleri temsil eden 4 sohbet / 85 mesaj korundu.
- CineTrack'in silinen kaynaklardan türeyen çapraz referansları kaldırıldı; doğrudan kaynakları ve bağımsız özellik kayıtları korundu.
- Ana yazarlık ZIP arşivindeki yinelenen ek dosyaları, kanonik proje klasörlerinde tutuldukları için arşiv kopyasından çıkarıldı.
- Güncel kanonik kökler: **Uygulama 34, Yazarlık 21, Fiziksel 4; toplam 59**.
- Güncel recursive tree: **912 kayıt**; kesilme yok.
- Kategori README indeksleri: Uygulama 34/34, Yazarlık 21/21, Fiziksel 4/4. Standart yedi belge setinde eksik: **0/59**.


## 16. Finans araştırma projeleri ham sohbet sahipliği denetimi — 29.12.2026

- Yatırım Araştırma Asistanı: **6 sohbet / 31 mesaj** (Gemini 5/29; ChatGPT 1/2).
- TradingView Bot / Sirius AI Market Scanner: **2 sohbet / 20 mesaj** (Gemini 1/2; ChatGPT 1/18).
- Algoritmik Ticaret Araştırma Sistemi: **1 Gemini sohbeti / 1 mesaj**.
- 04.06.2026 tarihli TradingView Bot sohbetlerinin eski Yatırım Araştırma Asistanı ham sohbet dizinindeki yeri yanlış çift atamaya neden olmuştu; iki konuşma yalnızca TradingView Bot'a atandı.
- 17.03.2026 Polymarket/Claude video-bot sohbeti Yatırım Araştırma Asistanı için doğrudan gereksinim değildir; ayrı tarihsel çapraz bağlam olarak tutuldu.
- TradingView Bot ChatGPT transkriptinin `eslesmemis_7_sohbet` altındaki kopyası kanonik dosyanın birebir aynısıdır; ikinci konuşma değildir.
- Algoritmik Ticaret kaynağı `https://gemini.google.com/app/1761deb12bb6beaf`, diğer projelerin kaynak kimlikleriyle eşleşmez. Atıf yapılan altı sayfalık teknik makale ZIP'te yoktur.
- Üç projenin doğrudan kaynakları toplam **9 sohbet / 52 mesaj**; ortak kaynak ID veya aynı doğrudan ham sohbet kalmamıştır.


## 17. ZIP içe aktarma otomasyonunun geri getirdiği klasörlerin temizlenmesi — 29.12.2026

- 18:20 UTC civarında tamamlanan ZIP içe aktarma workflow çalışması, tarihsel arşivlerde kalan klasörlerden dört proje kökünü yeniden oluşturdu: iki kullanıcı tarafından silinmiş uygulama (`outlook-eposta-arsivleme`, `kitap-parcalari-arsivi`) ve daha önce birleştirilmiş/alias olarak kaldırılmış iki klasör (`balikgozu-galeri`, `dunyanin-sonu-kisa-filmi`).
- Bu dört kök ve TradingView Bot'un Yatırım Asistanı içindeki eski iç içe snapshotı tekrar kaldırıldı. Kanonik TradingView Bot kardeş proje klasörü korunur.
- ZIP import workflow'u otomatik push olayında artık çalışmayacak şekilde koruma aldı; yalnızca `workflow_dispatch` ile elle başlatıldığında çalışır. Elle içe aktarmada da yukarıdaki dört kök ve eski nested TradingView snapshotı açıkça atlanır.
- Güncel kanonik kökler: **Uygulama 34, Yazarlık 21, Fiziksel 4; toplam 59**.
- Güncel recursive Git tree: **903 kayıt**; kesilme yok.
- Kategori indeksleri: Uygulama 34/34, Yazarlık 21/21, Fiziksel 4/4. Standart yedi belge setinde eksik: **0/59**.
- Üç finans projesi kaynak ataması yeniden korunmuştur: Yatırım Araştırma Asistanı 6/31, TradingView Bot 2/20, Algoritmik Ticaret Araştırma Sistemi 1/1.


## 18. Kullanıcı kararıyla finans projelerinin birleştirilmesi — 29.12.2026

- **Tek kanonik proje:** `Uygulama/yatirim-arastirma-asistani` — Yatırım Araştırma ve Algoritmik Ticaret Sistemi.
- Eski TradingView Bot ve Algoritmik Ticaret Araştırma Sistemi kökleri kaldırıldı; dokümanları ana proje altında sırasıyla `modules/tradingview-screener/` ve `modules/algorithmic-trading/` konumlarına taşındı. Kaynak ekleri ve kod/plan belgeleri korundu.
- Birleşik kaynak: **9 sohbet / 52 mesaj** (Gemini 7/32; ChatGPT 2/20). Kaynak ID'leri tek ana proje kaynak indeksinde yer alır; modül indeksleri detaylı tarihsel iz olarak korunur.
- Uygulama kökü sayısı **32**, Yazarlık 21, Fiziksel 4; toplam **57**.
- Son recursive Git tree: **904 kayıt**; kesilme yok.
- Kategori indeksleri gerçek köklerle birebir eşleşir; standart yedi belge setinde eksik: **0/57**.
- Recursive tree: **904 kayıt** (903 önceki ağaçtan iki kök dizininin çıkarılması ve 21 dosyanın alt dizinlere taşınması nedeniyle tree kaydı net -3).
- Ham transkript, ZIP veya dışa aktarım JSON'u GitHub'a eklenmedi.
- Bu işlem dokümantasyon/ürün taksonomisi birleştirmesidir; kod modüllerinin gerçekten entegre edildiği anlamına gelmez.
