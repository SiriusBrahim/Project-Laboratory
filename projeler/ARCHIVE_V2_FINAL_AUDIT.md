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

Bu turda açılan üç yeni klasörün tamamında bu yedi belge oluşturuldu. Tüm 61 proje için son recursive tree doğrulaması yapılmalıdır; bu denetim sürümü, dosya yazma işlemlerinden sonra yapılan doğrulama ile birlikte okunmalıdır.

## 3. Bu turdaki yüksek güvenli kaynak ayrıştırmaları

- celebrity-score: 2026-08-10 telefon benzerlik sohbeti telefon-karsilastirma-uygulamasi klasörüne ayrıldı. Celebrity Score/PublicPulse kaynak kümesi 3 sohbete indirildi.
- onayla-beni: 2026-07-15 yürüyüş ödülü sohbeti adim-odullu-uygulama klasörüne ayrıldı. ApproveMe kaynak kümesi 2 sohbet olarak kaldı.
- kromatik-sudoku: 2026-11-10 bilye/ritim sohbeti mermer-ritim-oyunu klasörüne ayrıldı; 2026-11-08 Triangle kaydı yalnızca triangle-oyunu projesinde tutulacak şekilde Kromatik kaynak referansından çıkarıldı.
- son-kitap: 2026-10-23 PDF kataloglama ve uygulama planı sohbetleri kitap-parcalari-arsivi uygulamasına taşındı. Son Kitap yazarlık/yayınlama kaydı 4 sohbete indirildi.
- sirius-enterprise-nexus: 2026-04-25 Gemini sohbetindeki kurumsal SEN ve kişisel Second Brain AI bölümleri birbirinden ayrıştırıldı; marka/logo çalışması teknik SEN kapsamından ayrıldı.
- sonsuz-merdiven: 13 Bulut zaman çizelgesinden 2026-03-20 Sonsuz Merdiven düşünce deneyi kaydı çıkarıldı; bu sohbet ayrı sonsuz-merdiven-dusunce-deneyi projesindedir.

## 4. Kaynak sayımı düzeltmeleri

- AI Yazar Stüdyosu: 30 sohbet / 548 mesaj (Gemini 23, ChatGPT 7).
- Cinethos: 32 sohbet (Gemini 22, ChatGPT 10).
- PixelFang: 9 sohbet / 195 mesaj (Gemini 7, ChatGPT 2). 2026-02-16 mobil bulmaca önerisi aynı 87 mesajlık geliştirme konuşmasının keşif başlangıcıdır; 2026-11-26 CineBabylonTower URL'si ayrı prototip bağlantısıdır ve PixelFang gereksinimi değildir.

## 5. İlişkili fakat ayrı tutulan iş akışları

- Outlook E-posta Arşivleme, PDF kitap parçalarını toplama/ön işleme hattı olarak kitap-parcalari-arsivi ile ilişkili olabilir; aynı uygulama oldukları kanıtlanmadı.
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

Kanonik envanter güncellendi: **Uygulama 36, Yazarlık 21, Fiziksel 4; toplam 61 proje**.


## 10. Son yapısal doğrulama — AI Writer sınır düzeltmesi sonrası

- Dal: `archive_v2`.
- Kanonik proje kökleri: Uygulama 36, Yazarlık 21, Fiziksel 4; toplam **61**.
- Recursive tree tam döndü; kesilme yok.
- Standart belge seti eksik proje kökü: **0 / 61**.
- AI Yazar Stüdyosu doğrudan kaynak: 24 sohbet / 528 mesaj (Gemini 17/268; ChatGPT 7/260).
- AI Debate Hub: 2 Gemini sohbeti / 5 mesaj.
- Dilekçe Stüdyosu AI: 1 Gemini sohbeti / 5 mesaj.
- AI Kodlama Tarayıcısı: 1 Gemini sohbeti / 4 mesaj; iki genel yerel model araştırması ilişkili fakat doğrudan olmayan bağlam olarak ayrı tutuldu.
- Ham ZIP/JSON sohbet dışa aktarımları GitHub dalında: **0**.
- Yeni iki kök için README, PROJECT_HISTORY, CURRENT_STATUS, DECISIONS, NEXT_STEPS, TIMELINE_VE_KARARLAR ve sources/DETAILED_SOURCE_SYNTHESIS belgeleri mevcut.


## 11. Haber ve film uygulamaları için ham kaynak denetimi — 29.12.2026

- Sirius AI Haber doğrudan kapsamı 14 sohbet / 500 mesaj (Gemini 10/334; ChatGPT 4/166) olarak belgelendi. 06.04.2026 SIRIUSAI logo konuşması uygulamaya açıkça bağlanmadığı için 1 sohbet / 6 mesajlık ortak marka adayı statüsünde ve ürün sayımına dahil değil.
- Sirius AI Haber'de 21.04.2026 sadeleştirme kararı dedektif modülünü kaldırır, clustering mantığını korur; ortak bulut havuzu kullanıcı tarafından onaylanır. 13.05.2026'da o aşamadaki clustering kodunda kota tüketmemek için AI kullanılmaması istenir.
- Cinethos / CineTrack doğrudan kaynak toplamı 32 sohbet / 741 mesajdır. ChatGPT indeksine 30.10.2025 temel ürün gereksinim kaydı eklendi; 23.10.2026 PDF arşivi sohbeti tam kaynak olarak Cinethos'tan çıkarılıp yalnızca seçili pasaj düzeyinde çapraz bağlam olarak belirtildi.
- Etkileşimli Film Afişi Duvarı, 03.07.2026 tarihli üç mesajlık ayrı bir web/mobil konsepttir; poster görselleri ve TMDB teması nedeniyle Cinethos ile konu yakınlığı olsa da ürün birleşmesi için kanıt yoktur.
- PDF → EPUB dönüştürücü de ayrı bir ürün olarak kalır.

Bu denetim proje sayısını değiştirmez: Uygulama 36, Yazarlık 21, Fiziksel 4; toplam **61 proje**.


## 12. E-posta, PDF kataloğu ve EPUB dönüştürme sınırı — 29.12.2026

- Outlook E-posta Arşivleme: 1 Gemini sohbeti / 31 mesaj (10–11.10.2026). Kullanıcı 1.015 e-posta indirdiğini bildirmiştir; bu sayı tekrar sayılmadı. Hedef e-posta veri edinimi, TXT/PDF dışa aktarma ve ön işlemedir.
- Kitap Parçaları Arşivleme: **2 benzersiz sohbet / 10 mesaj** (23.10.2026; Gemini1/2, ChatGPT1/8). E-posta kaynaklı yaklaşık 1.000 PDF kitap parçasını teknik metadata, anlamsal kimlik, arama ve ilişki keşfiyle kataloglama hedefidir.
- PDF–EPUB Dönüştürücü: 2 sohbet / 23 mesaj (25–26.01.2026; Gemini1/7, ChatGPT1/16). PDF/görsel girdisini EPUB'a dönüştürme, OCR, kapak ve içerik kalitesi üzerine ayrı üründür.
- Karar: Outlook ile Kitap Parçaları Arşivi arasında veri kaynağı/ön işleme ilişkisi vardır; aynı ürün veya çalışan otomatik entegrasyon oldukları kanıtlanmamıştır. PDF–EPUB ayrı tutulur.

Bu kaynak sınırı düzeltmesi proje köklerini değiştirmez: **Uygulama 36, Yazarlık 21, Fiziksel 4; toplam 61**. PDF–EPUB ayrıntılı sentezindeki hatalı “1 ham sohbet” sayısı 2 sohbet / 23 mesaj olarak düzeltilmiştir.


## 13. Kitap Parçaları Arşivi duplicate source ID düzeltmesi — 29.12.2026

- ChatGPT `6adbcbee-3564-83ed-b981-e7223a50cb79` UUID'si ve `chatgpt_2026-10-23_uygulama-plan.md` aynı 8 mesajlık konuşmadır; iki sohbet olarak sayılmamalıdır.
- Kitap Parçaları Arşivi kaynak toplamı **2 benzersiz sohbet / 10 mesaj** (Gemini 1/2, ChatGPT 1/8) olarak düzeltildi.
- Kaynak projesi ve 61 proje kökünün sayısı değişmez.


## 14. Güncel kaynak ve yapısal doğrulama — 29.12.2026

- Dal: `archive_v2`.
- Recursive Git tree: 933 kayıt; sonuç kesilmedi.
- Kanonik kökler: Uygulama 36, Yazarlık 21, Fiziksel 4; toplam **61**.
- Kategori README indeksleri gerçek klasör adlarıyla birebir eşleşiyor: Uygulama 36/36, Yazarlık 21/21, Fiziksel 4/4.
- 61 proje için standart yedi belge setinde eksik: **0**.
- Kanonik proje klasörleri arasında aynı blob SHA'ya sahip birebir içerik grubu: **0**.
- GitHub dalında ham conversation ZIP/JSON export dosyası: **0**.
- Kitap Parçaları Arşivi'nin kaynak toplamı duplicate conversation ID kontrolünden sonra **2 sohbet / 10 mesaj** (Gemini 1/2, ChatGPT 1/8) olarak düzeltildi.
- Outlook E-posta Arşivleme (1 Gemini sohbeti / 31 mesaj), Kitap Parçaları Arşivi (2 sohbet / 10 mesaj) ve PDF–EPUB Dönüştürücü (2 sohbet / 23 mesaj) ayrı ürün hedefleri olarak belgelendi; olası veri yaşam döngüsü bağlantıları çapraz referanslandı, ürünler birleştirilmedi.

Bu doğrulama klasör/indeks ve kaynak belge tutarlılığı içindir; uygulama kodu, derleme, canlı servis, veri kaynağı erişimi veya ürün davranışının çalışma testi değildir.
