# Proje Sınırları ve Kaynak Tekrarı Denetimi

**Tarih:** 29.12.2026
**Dal:** `archive_v2`
**Kapsam:** Kanonik proje kökleri, ham kaynak eşleştirmeleri, proje sınırları, yinelenen içerik ve kategori indeksleri.

## 1. Sonuç

Ham sohbet ve kaynak kayıtlarının karşılaştırılması sonucunda alias/tekrar klasörleri kanonik projelere eşlendi; yüksek güvenli proje sınırı hataları ayrıştırıldı. Son turda Mobil Lades ile aynı Gemini konuşmasında yer alan bağımsız kelime-kare oyunu fikri ayrı proje köküne alındı.

## 2. Güncel kanonik proje sayıları

| Kategori | Proje sayısı |
|---|---:|
| Uygulama | 33 |
| Yazarlık | 21 |
| Fiziksel | 4 |
| **Toplam** | **58** |

Bu sayım gerçek proje köklerini esas alır; kategori README dosyaları sayılmaz.

## 3. Ayrı tutulması gereken benzer projeler

- **Dinozor-UFO romanı** (`Yazarlık/dunyanin-sonu`) ile **Men Rabbüke kısa filmi** (`Yazarlık/men-rabbuke`) farklı eserlerdir.
- **AI Yazar Stüdyosu** (`Uygulama/ai-yazar-studyosu`) ile **AI Whispers** (`Yazarlık/ai-whispers`) farklı ürünlerdir.
- **AI Whispers**, **YouTube Film Tanıtım Shorts** ve **Podcast Projesi** farklı formatlardır.
- **Yatırım Araştırma ve Algoritmik Ticaret Sistemi** tek kanonik ürün çatısıdır; TradingView screener ve algoritmik ticaret eski modül dokümanları alt klasörlerde korunur.
- **Sirius Enterprise Nexus** ile **Second Brain AI** farklı ürün hedefleridir.
- **Matematik İşlem Bulmacası**, **Triangle / Üçgen Oyunu**, **Kromatik Sudoku** ve **Mermer Ritim Oyunu** ayrı problem alanlarıdır.
- **Etkileşimli Film Afişi Duvarı** ile **Cinethos** ayrı tutulur; poster/TMDB tematik yakınlığı ürün birleşmesini kanıtlamaz.
- **Mobil Lades** ile **Kelime Labirenti** ayrı oyunlardır: biri iki oyunculu lades/pusu, diğeri ipuçlu kelime ve dallanan 2D grid bulmacasıdır. Aynı Gemini sohbetinde yer almaları tek ürün oldukları anlamına gelmez.
- **Gölge Han**, **Yankı Odası**, **Şeytanın Laneti** ve **Şeytanın Gözyaşları** ayrı yaratıcı eserlerdir.

## 4. Kaynak tekrar denetimi

- Önceki Git tree SHA taramasında farklı kanonik proje klasörleri arasında birebir aynı blob içeriği bulunmamıştı.
- Aynı sohbetin farklı proje kapsamlarına ayrıldığı durumlarda tam transkript kopyalanmadı; Kelime Labirenti yalnızca kaynak kimliği/tarih segmenti üzerinden Mobil Lades'teki tam transkripte bağlanır.
- Ham ZIP/JSON dışa aktarımları GitHub'a yüklenmedi.
- Bu denetim, kaynak dosyalarının varlığını ve proje eşlemesini inceler; kod/build/prototip doğrulaması değildir.

## 5. Son ham kaynak karşılaştırması — 29.12.2026

### Değişiklik gerektirmeyen eşleşmeler
- **Android Icon Pack:** 02.01.2025 ChatGPT, 1 sohbet / 2 mesaj. Tek yöntem sorusu; mevcut proje belgeleri doğru.
- **AR Görev ve Yerel Ödül Uygulaması:** 29.01.2025 ChatGPT, 1 sohbet / 2 mesaj. Yerel işletme indirimleri, görevler ve AR motivasyon noktaları doğru eşlenmiş.

### Kaynak/metadata düzeltmeleri
- **At Yarışı Analiz Programı:** 1 ChatGPT sohbeti; tahmin odaklı kullanıcı tercihi, artımlı güncelleme ve her yarış için ayrı tahmin gereksinimi belgelerde netleştirildi. JSON ek metadata'sında iki DB ek kaydı ve bir CSV eki var; ek baytları mevcut ZIP/repo içinde bulunmadığı için incelenemedi.
- **Element Savaş Oyunu:** 1 Gemini + 1 ChatGPT sohbeti; ChatGPT eki `Notes_261029_212803.txt` (2,775 byte) ile kaynak indeksindeki mesaj sayısı düzeltildi. Ek, Gemini öneri metnidir; kimyasal doğrulama değildir.
- **Mobil Lades:** Gemini konuşmasının ilk iki turu ve ChatGPT sohbeti Lades'e aittir; oynanış modu seçilmemiştir.
- **Kelime Labirenti:** Aynı Gemini konuşmasının 09.04.2026 tarihli sonraki üç turu ayrı oyun fikri olarak ayrıştırıldı. Tam Gemini transkripti Mobil Lades'te tek kopya olarak kalır; yeni proje klasöründe ham sohbet kopyası yoktur.

## 6. Denetim sınırı

Bu turda kaynak kimliği, transkript metni, JSON mesaj/ek metadata'sı, mevcut proje belgeleri ve proje sınırları karşılaştırıldı. At Yarışı eklerinin gerçek içeriği, kod, canlı servis, lisans, build, model performansı ve fiziksel prototip doğrulanmadı.


## 7. 29.12.2026 — Beş uygulama projesi kaynak sınırı denetimi

- **İlham Uygulaması:** 1 Gemini sohbeti / 2 mesaj. Kullanıcının talebi mevcut uygulamanın incelenmesidir. Yerel kod eki ZIP'te yoktur; Gemini'nin teknik gözlemleri yeniden doğrulanamamıştır.
- **İZ Game:** 4 Gemini / 32 mesaj + 1 ChatGPT / 100 mesaj. 2D + raycast 3D algısı, dört yönlü hareket, duvarsız mini map izi, merkezden dışarı kaçış, elle çizilecek 48 harita ve tarama/etkileşim işlevlerini kaldırma talepleri belgelendi.
- **Kromatik Sudoku:** 4 Gemini / 74 mesaj + 4 ChatGPT / 104 mesaj. 10.11.2026 bilye-ritim ve 08.11.2026 Triangle koordinat sohbetleri ayrı proje köklerine aittir; Kromatik sayımına dahil edilmez.
- **Kur’an Çeviri Uygulaması:** 1 Gemini sohbeti / 2 mesaj. Kişisel kullanım, çok anlamlı kelime eşlemesi, AI bağlam yardımı ve sure dosyasına otomatik kayıt talepleri doğrulandı.
- **Mermer Ritim Oyunu:** 1 Gemini sohbeti / 1 mesaj. Kromatik Sudoku'dan ayrı ürün sınırı ve Gemini sohbet kimliği eklendi.

Kromatik Sudoku'da 36 hücreli erken model ile daha sonra istenen 81 hücre/yüz modeli arasındaki geçiş ve 405 hücre terminal çıktısının doğruluğu açık konu olarak bırakıldı. Ham sohbet kopyaları çoğaltılmadı.

## 7. Sonraki uygulama kaynak sınırı kontrolü — 29.12.2026

- Testmatik'in ChatGPT kaynak indeksi 3 mesajdan 6 mesaj düğümüne düzeltildi; kullanıcı mesajı sayısı 1'dir. Asistan üretimi `Soru-sınav.txt` içeriği onaylanmış gereksinim olarak sınıflandırılmadı.
- PDF→EPUB ayrıntılı sentezi, 1 Gemini + 1 ChatGPT sohbeti ve ChatGPT'deki 16 mesaj düğümü/ek metadata'sını yansıtacak şekilde düzeltildi.
- PixelFang, Vortex Drift ve Triangle projelerinin mevcut kaynak indeksleri ham ChatGPT JSON'daki sohbet kimliği ve mesaj düğümü sayılarıyla kontrol edildi; bu turda proje sınırı değişikliği gerektiren yeni bir çakışma bulunmadı.
- ChatGPT başlığı `Web Uygulaması Tavsiyeleri` olan PDF→EPUB sohbeti, `Etkileşimli Film Afişi Duvarı` projesine ait değildir. İki uygulama farklı kaynak ve ürün hedefleriyle ayrı tutulmalıdır.
- Bu kontrol, kaynak indekslerini ve dışa aktarım metadata'sını doğrular; eksik PDF/EPUB/app dosyalarının çalışma davranışını veya projelerin güncel build durumunu doğrulamaz.

## 8. Kaynak indekslerinin doğrudan JSON karşılaştırması — 29.12.2026

- **Antik Bilgi Ağı:** conversations-001.json içinde iki ChatGPT konuşması doğrulandı: 6adcc7e8-b298-83eb-a842-a2fd49b1621a ve 6adcc834-c720-83ed-b687-7249fe74b501. Her biri 4 mesaj düğümü (1 kullanıcı, 3 asistan); Gemini kaydıyla birlikte toplam 3 sohbet / 10 mesaj. İki ChatGPT kaydı aynı proje fikrinin iterasyonlarıdır.
- **Celebrity Score / Public Pulse:** ChatGPT kaydı 6acbbb95-9b38-83eb-96d1-5cc33cb14d2e, conversations-001.json içinde doğrulandı; 8 mesaj düğümü (2 kullanıcı, 6 asistan). Kaynak indeksinde daha önce yazan conversations-000.json dosya adı yanlıştır; conversations-001.json olarak düzeltildi.
- Telefon benzerliği sohbeti Celebrity Score kapsamından ayrıdır ve telefon-karsilastirma-uygulamasi altında tutulur. 17.10.2026 PublicPulse Gemini transkriptindeki CineTrack pasajları da ayrı ürün sınırında kalır.
- Ham JSON ve Gemini transkriptleri GitHub'a yüklenmedi. Bu karşılaştırma Library'deki dışa aktarım JSON'u ve mevcut Gemini kaynak referanslarını kullandı.

## 9. 30.12.2026 — Adım ödülü, AI Debate Hub ve AI Kodlama Tarayıcısı eşleştirmesi

- **Adım Ödüllü Uygulama / Yürüyüş Ödülü:** Aynı ürün fikri ve aynı doğrudan kaynak kaydıdır. 15.07.2026 tarihli `2026-07-15_puan-sistemin-sadece.md` tek Gemini sohbeti olarak doğrulanan referanstır. İkinci bağımsız proje kökü veya ikinci kaynak sohbeti bulunmadı. Tek kanonik kök `Uygulama/adim-odullu-uygulama`; “Yürüyüş Ödülü” alternatif/eski addır.
- **ApproveMe / Onayla Beni:** 12.10.2026 tarihli kişiselleştirilmiş onay uygulaması ayrı üründür. 15.07.2026 yürüyüş ödülü kaydı eski ZIP klasörlemesinde `onayla-beni` altında görünse de tarih ve içerik bakımından ApproveMe kaynaklarından ayrıdır; kaynak eşlemesi düzeltildi.
- **AI Debate Hub:** 2 Gemini sohbeti / 5 mesaj. `2026-10-21_chatgpt-gemini-chrome.md` (4 mesaj) ve `2026-10-21_debate-adli-gemini.md` (1 mesaj). Önceki belgelerdeki tek sohbet sayımı ve ChatGPT indeks adı düzeltildi.
- **AI Kodlama Tarayıcısı:** 1 doğrudan Gemini sohbeti / 4 mesaj (16–18.11.2026). 03.10 yerel model ve 17.10 OpenRouter araştırmaları ilişkili keşif kaynaklarıdır; doğrudan gereksinim kaynağına dahil edilmez.
- **AI Debate Hub ile AI Kodlama Tarayıcısı ayrı kalır:** İlki AI'lar arası tartışma/yanıt aktarımı, ikincisi yerel kodlama dosyaları ve üç aşamalı ajan orkestrasyonudur. Web arayüzü/oturum yaklaşımındaki benzerlik birleşme gerekçesi değildir.
- Ham Gemini transkriptleri GitHub'a çoğaltılmadı; kaynak referansları ve sentez belgeleri güncellendi.
