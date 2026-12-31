# Proje Hub — Tüm Projeler ve Taslaklar Envanteri

Bu depo Projeler alanında konuşulan uygulama, oyun, otomasyon, fiziksel konseptler, iş fikirleri ve yazılı eser çalışmalarının merkezi envanteridir. Her proje kendi klasöründe bağımsız bir README/spec kaydıyla temsil edilir. Kaynak kodu başka GitHub depolarında bulunan projeler de burada proje kartına sahip olur; bu depo proje kataloğu ve karar hafızasıdır.

## Klasör Yapısı

- `GEMINI.md` ve `AGENTS.md`: Her iki yapay zeka asistanının uyacağı ortak değerlendirme ve format kuralları.
- `.github/workflows/gemini-project-review.yml`: Gemini API üzerinden günlük tek-proje incelemesi yapıp Pull Request açan GitHub Actions iş akışı.
- `projeler/uygulamalar/<slug>/`: Yazılım, ürün, oyun, otomasyon ve sistem projeleri (**48 proje**).
- `projeler/yazarlik/<slug>/`: Roman, hikâye, senaryo ve diğer edebî eser projeleri (**20 eser**).
- Gemini Project Review yalnızca `projeler/uygulamalar/*/README.md` dosyalarını tarar.
- Gemini Writing Review yalnızca `projeler/yazarlik/*/README.md` dosyalarını tarar; klasör konumu sınıflandırmanın tek kaynağıdır.
- `arsiv/kapsam-disi/Fiziksel/`: Fiziksel mekân, yapı, ürün ve mühendislik konseptleri (**4 proje**); otomatik keşif dışında.
- `arsiv/kapsam-disi/Is_Fikirleri/`: İş ve içerik fikirleri (**3 proje**); otomatik keşif dışında.
- Yeni uygulamalar `projeler/uygulamalar/<slug>/README.md`, yeni yazılı eserler `projeler/yazarlik/<slug>/README.md` olarak eklenir. Fiziksel projeler ve kapsam dışı iş fikirleri `arsiv/kapsam-disi/` altında tutulur.
- [Yan dal birleştirme takibi](docs/ARCHIVE_V2_MAIN_MERGE_PROGRESS.md): `archive_v2` dalındaki 58 proje için ad bazlı durum listesi.
- **Dünyanın Sonu:** Dinozor-UFO köken anlatısı ile kıyamet anlatısını birleştiren tek yazılı eser kaydı: `projeler/yazarlik/dunyanin-sonu/`.

## 1. Yapımına Başlanmış / Aktif ve Tamamlanmış Projeler

| Proje | Tür / Teknoloji | Durum | Klasör |
| :--- | :--- | :--- | :--- |
| **Cinethos (eski adıyla CineTrack) & CineBabylonTower** | Android / Web / TMDB / TypeScript / Kotlin | Aktif Geliştirme | `projeler/uygulamalar/cinethos/` |
| **PixelFang: Snake Maze** | Android / TypeScript / Canvas | Aktif Geliştirme | `projeler/uygulamalar/pixelfang-snake-maze/` |
| **Vortex Drift: 313** | Android / Java, ayrıca Godot portu | Tamamlanmış / Port ayrı | `projeler/uygulamalar/vortex-drift/` |
| **İZ: Labirentin İçinde** | Android / Java, raycasting | Tamamlanmış | `projeler/uygulamalar/iz-game/` |
| **Sirius AI Haber** | Android + haber/radyo backend planı | Aktif | `projeler/uygulamalar/sirius-ai-haber/` |
| **AI Yatırım Araştırma Asistanı (BIST)** | Python masaüstü finansal analiz | Aktif | `projeler/uygulamalar/ai-yatirim-arastirma-bist/` |
| **Multi-Agent AI Browser Studio** | Electron / React / Vite | Aktif Prototip | `projeler/uygulamalar/multi-agent-ai-browser-studio/` |
| **Bir Yudum / Hikâye İlham Motoru** | Python IMAP / Dashboard | Aktif / Tamamlanmış | `projeler/uygulamalar/hikaye-ilham-motoru/` |
| **Quillo** | Belge okuma / TTS / podcast | Aktif Prototip | `projeler/uygulamalar/quillo/` |
| **Narrative Studio Pro & AI Yazar Pipeline** | Çok ajanlı yazarlık sistemi | Aktif Geliştirme | `projeler/uygulamalar/narrative-studio-pro/` |
| **LiteraryOS / AI Yazar Stüdyosu** | Electron / React | Aktif | `projeler/uygulamalar/ai-yazar-studyosu-cift-yazar/` |
| **AI Yazar Unified** | Python / PyQt6 | İskelet-öncelikli geliştirme | `projeler/uygulamalar/ai-yazar-unified/` |
| **Public Pulse** | Android / Kotlin / Compose / Room | Aktif Prototip | `projeler/uygulamalar/public-pulse/` |
| **Geometrik Bulmaca Konsept Üreticileri** | Python / matplotlib / Canva | Aktif / Tamamlanmış | `projeler/uygulamalar/geometrik-bulmaca-ureticisi/` |
| **SiriusAi Marka ve UI Tasarım Sistemi** | Marka / SVG / UI tokens | Aktif | `projeler/uygulamalar/siriusai-tasarim-sistemi/` |
| **Spotify & yt-dlp Arşivleme Pipeline** | Python / metadata / medya otomasyonu | Tamamlanmış kaydı | `projeler/uygulamalar/spotify-ytdlp-arsiv/` |
| **Sıçrayan Kuş (Terminal Flappy Bird)** | Python CLI | Tamamlanmış kaydı | `projeler/uygulamalar/sicrayan-kus-cli/` |
| **Monero Sistem Tanılama Kurulumu** | XMRig / HWMonitor / betikler | Kurulu kaydı | `projeler/uygulamalar/xmr-sistem-kurulumu/` |
| **Gölge Han: 313** | Kitap el yazması & AI yazarlık asistanı | Aktif / Yayına Hazırlık | `projeler/yazarlik/golge-han-313/` |

## 2. Henüz Yapımına Başlanmamış Taslak ve Fikirler

| Proje | Tür / Alan | Klasör |
| :--- | :--- | :--- |
| **Antik Bağlam Ağı (GraphRAG)** | Araştırma / bilgi grafiği | `projeler/uygulamalar/antik-baglam-agi/` |
| **Antik Bilgi Ağı** | Antik eser/yazıt kaynak keşif fikri; Antik Bağlam Ağı ile ilişkili, ayrı kaynak kaydı | `projeler/uygulamalar/antik-bilgi-agi/` |
| **Ücretli Mikro-Doğrulama** | Sosyal psikoloji / mikro-etkileşim | `projeler/uygulamalar/mikro-dogrulama-onaylanma/` |
| **Multi-Agent Telegram Kripto İzleme** | Kripto piyasa otomasyonu | `projeler/uygulamalar/telegram-kripto-izleme/` |
| **Hibrit ASO İstihbarat Platformu** | Uygulama market analitiği | `projeler/uygulamalar/hibrit-aso-istihbarat/` |
| **Split-Screen AI Konsolu** | Çoklu LLM / tarayıcı konsolu | `projeler/uygulamalar/split-screen-ai-konsolu/` |
| **Kromatik Piramit Sudoku** | 405 hücreli geometrik bulmaca | `projeler/uygulamalar/kromatik-piramit-sudoku/` |
| **Kimya / Simya Savaşçısı** | Taktik / element tabanlı oyun | `projeler/uygulamalar/kimya-simya-savascisi/` |
| **İlham Uygulaması** | PDF/metin arşivinden ilham keşfi; mevcut kod doğrulanmadı | `projeler/uygulamalar/ilham-uygulamasi/` |
| **Ritim-Zıplayan Top** | Fizik tabanlı müzik oyuncağı | `projeler/uygulamalar/ritim-ziplayan-top/` |
| **Sanal Android Test İş Akışları** | Bulut mobil test / DevOps | `projeler/uygulamalar/sanal-android-test-ddp/` |
| **AR Görev ve Yerel Keşif** | AR / konum / yerel işletme ödülleri | `projeler/uygulamalar/ar-gorev-ve-yerel-kesif/` |
| **At Yarışı Analiz Programı** | Yarış performans analizi / tahmin sistemi | `projeler/uygulamalar/at-yarisi-analiz/` |
| **Soru-Sınav Uygulaması** | Android eğitim / soru bankası | `projeler/uygulamalar/soru-sinav-uygulamasi/` |
| **Aritmetik Kutu Bulmacası** | Matematik / puan tabanlı oyun | `projeler/uygulamalar/aritmetik-kutu-bulmaca/` |
| **Android Icon Pack** | Launcher ikon paketi / tasarım aracı | `projeler/uygulamalar/android-icon-pack/` |
| **Bir Günlüğüne İnsan Olsaydın?** | Felsefi bilimkurgu öyküsü | `projeler/yazarlik/bir-gunlugune-insan-olsaydin/` |

| **Cheri Cheri Lady** | 1986 tek mekân aşk üçgeni | `projeler/yazarlik/cheri-cheri-lady/` |
| **Şeytanın Laneti** | Korku öyküsü / senaryo | `projeler/yazarlik/seytanin-laneti/` |
| **Etkileşimli Web Uygulama Mimarisi** | Web ürün mimarisi | `projeler/uygulamalar/etkilesimli-web-uygulama-mimarisi/` |
| **Etkileşimli Film Afişi Duvarı** | Film afişleri için interaktif web/mobil keşif ürünü | `projeler/uygulamalar/etkilesimli-film-afisi-duvari/` |
| **Sürdürülebilir Yürüyüş Uygulaması** | Sağlıklı yaşam / alışkanlık uygulaması | `projeler/uygulamalar/surdurulebilir-yuruyus-uygulamasi/` |
| **Kelime Labirenti** | İpucu ve harf bağlantılı 2D grid kelime bulmacası | `projeler/uygulamalar/kelime-labirenti/` |
| **Kitap Parçaları Arşivi** | LLM kullanmayan genel amaçlı PDF bilgi motoru | `projeler/uygulamalar/kitap-parcalari-arsivi/` |
| **Adım Ödüllü Uygulama (Yürüyüş Ödülü)** | Adıma bağlı ödül / iş modeli fikri | `projeler/uygulamalar/adim-odullu-uygulama/` |
| **Dilekçe Stüdyosu AI** | Yapay zekâ destekli dilekçe taslağı oluşturma | `projeler/uygulamalar/dilekce-studyosu-ai/` |
| **Kuran Çeviri Uygulaması** | Metin / çeviri / okuma uygulaması | `projeler/uygulamalar/kuran-ceviri-uygulamasi/` |
| **Mobil Lades** | İki kişilik geleneksel lades oyununun mobil uyarlaması | `projeler/uygulamalar/mobil-lades/` |
| **Triangle Üçgen Oyunu** | Geometrik / mantık oyunu | `projeler/uygulamalar/triangle-ucgen-oyunu/`

| **PDF → EPUB Dönüştürücü** | PDF/OCR/EPUB dönüştürme aracı | `projeler/uygulamalar/pdf-epub-donusturucu/` |
| **Second Brain AI** | Kişisel operasyon merkezi / görev, haber ve takip sistemi fikri | `projeler/uygulamalar/second-brain-ai/` |

| **Sirius Enterprise Nexus** | Kurumsal modüler sistem / entegrasyon mimarisi konsepti | `projeler/uygulamalar/sirius-enterprise-nexus/` |
| **Telefon Karşılaştırma** | Teknik özellik ve uygun fiyatlı alternatif keşfi | `projeler/uygulamalar/telefon-karsilastirma-uygulamasi/` |

## 3. Fiziksel Projeler

| Proje | Tür / Alan | Klasör |
| :--- | :--- | :--- |
| **Antarktika Keşif Karakolu (AKK)** | Fiziksel araştırma / yaşam altyapısı konsepti | `arsiv/kapsam-disi/Fiziksel/antarktika-kesif-karakolu/` |
| **Havuzlu Kafe Tasarımı** | Fiziksel mekân / yerleşim konsepti | `arsiv/kapsam-disi/Fiziksel/dogal-kafe-bahce-lezzet/` |
| **Katlanabilir Buggy Konsepti** | Fiziksel araç konsepti | `arsiv/kapsam-disi/Fiziksel/katlanabilir-buggy/` |
| **Soma / Pentomino Fiziksel Bulmacası** | Fiziksel bulmaca / ürün fikri | `arsiv/kapsam-disi/Fiziksel/soma-pentomino-bulmacasi/` |

## 4. İş Fikirleri

| Proje | Tür / Alan | Klasör |
| :--- | :--- | :--- |
| **Podcast Projesi** | İçerik / iş fikri | `arsiv/kapsam-disi/Is_Fikirleri/podcast-projesi/` |
| **YouTube Film Tanıtım Shorts** | YouTube film tanıtım içerik fikri | `arsiv/kapsam-disi/Is_Fikirleri/youtube-film-tanitim-shorts/` |
| **AI Whispers / Yapay Zeka Fısıltıları** | Üç dakikalık AI hikâyeleri / YouTube içerik kanalı | `arsiv/kapsam-disi/Is_Fikirleri/ai-whispers/` |

## Proje Detayları (Uygulama, Oyun, Sistem ve Yaratıcı Projeler)

### Aktif ve Tamamlanmış Projeler

#### Cinethos (eski adıyla CineTrack) & CineBabylonTower
- **Tür:** Mobil Uygulama & Web Önizleme (Kotlin, Jetpack Compose, TypeScript/React, TMDB API)
- **Durum:** Aktif Geliştirme
- **Depo / Paket:** `6yildiz9-maker/cinetrack`, `SiriusBrahim/CineBabylonTower`
- **Özet:** Film ve dizi takip, keşif ve zevk profilleme platformu.
- Çok boyutlu zevk profili grafikleri (Spearman / Taste Archaeology) ve sıralı DVD rafları.
- 3D etkileşimli sarmal **CineBabylonTower** görsel keşif bileşeni.
- SQLite arşivleme + kalıcı geri yükleme günlüğü (Restore Journal), profil değiştirme yarış koşulu koruması, çevrimdışı kuyruk ve tipli API hata politikası.
- TVDB entegrasyonu kaldırıldı; mimari TMDB merkezli sadeleştirildi.
- Devam eden hedefler: Mobil-öncelikli yeni dashboard tasarımı, `App.tsx` ve çekirdek motorların tam modülerleştirilmesi, SQLite'ın ana veri kaynağına (Local-First) dönüştürülmesi ve Vercel preview dağıtımlarının düzeltilmesi.

#### PixelFang: Snake Maze (SnakeMaze2026Android)
- **Tür:** Android Mobil Oyun (TypeScript/Canvas + Android)
- **Durum:** Aktif Geliştirme / Yayında
- **Depo / Paket:** `SiriusBrahim/PixelFang-Snake-Maze`, `6yildiz9-maker/SnakeMaze2026Android` | Paket: `com.aiwhispers.snakemaze2026`
- **Özet:** Klasik ve Modern 2027 temalı, özel yem mekaniklerine sahip Android labirent-yılan oyunu.
- Özel yem türleri (altın, buz, zehir, gizemli yem), biyom mantığı ve labirent editörü.
- BFS erişilebilirlik kontrolü, Kayıt v2 sistemi (yem türü, mod, zorluk, süre) ve yerleşik adli hata/çökme tanılama günlüğü.
- Bilinen açık teknik konular: `SnakeCanvas.tsx` içinde `midY` koordinatında `fy` yerine `fx` kullanımı, yön zorunluluğunun `gameReducer.ts` içinde uygulanması, Android arka plan ses kilidi ve yatay safe-area düzenlemeleri, Android CI derleme akışı.

#### Vortex Drift (com.vortexdrift.game / Vortex Drift: 313)
- **Tür:** Android Mobil Oyun (Java / Android SDK)
- **Durum:** Tamamlanmış
- **Özet:** 16-bit PCM prosedürel ses sentezleyicili, 3 şeritli siberpunk ritim ve faz oyunu.
- Özel 16-bit PCM prosedürel ses sentezleyici motoru.
- Risk-ödül sıralama ekonomisi ve faz değiştirme mekaniği.
- Biyom sistemi ve düşük donanımlı Android cihazlar için performans optimizasyonu.

#### İz Game (IZ: Labirentin İçinde)
- **Tür:** Android Mobil Oyun
- **Durum:** Tamamlanmış
- **Özet:** 2D raycasting motoruyla 3D perspektif sunan labirent kaçış oyunu.
- 48 el yapımı labirent ve dinamik zorluk döngüleri.
- Kaybolmayı önleyen kalıcı ekmek kırıntısı (breadcrumb) iz bırakma mekaniği.

#### Sirius AI Haber
- **Tür:** Web Servisi & Otomasyon Arka Ucu (Cloudflare Workers, D1)
- **Durum:** Android istemci deposu mevcut; backend/radyo servisinin ayrı kaynak deposu eşleştirmesi henüz doğrulanmadı.
- **Özet:** Otomatik haber toplama, kümeleme, çoklu LLM özetleme ve canlı radyo çalma listesi arka ucu.
- Çoklu LLM özetleme ve hikaye kümeleme (story clustering) boru hattı.
- Canlı dinamik sesli haber akışı / radyo çalma listesi ve dinamik reklam entegrasyonu.
- Altyapı Supabase'den Cloudflare Workers + Cloudflare D1 mimarisine taşındı.

#### Public Pulse (Celebrity Score)
- **Tür:** Android uygulaması (Kotlin, Jetpack Compose, Room, Wikimedia REST API)
- **Durum:** Aktif prototip; kaynak kodu [SiriusBrahim/public-pulse](https://github.com/SiriusBrahim/public-pulse) deposunda.
- Ana ekran, sıralamalar, karşılaştırma ve metodoloji sekmeleri; kişi detayları ve oy verme akışı.
- Yerel Room verisi, Türkçe Wikipedia özetleri ve Wikimedia aylık sayfa görüntülenme verileri.
- Beğenilebilirlik, popülerlik, kutuplaşma, momentum ve güven düzeyi gibi ayrı metrikler; metodoloji/itiraz şeffaflığı.

#### AI Yatırım Araştırma Asistanı (AI_Yatirim_Arastirma_Asistani_bist)
- **Tür:** Masaüstü Finansal Analiz Platformu (Python)
- **Durum:** Kurulu / Aktif
- **Özet:** Borsa İstanbul (BIST) hisseleri için yapay zeka destekli araştırma ve raporlama platformu.
- Random Forest tahmin modelleri ve MFI (Money Flow Index) analizi.
- RSI, MACD, Bollinger ve Supertrend teknik göstergeleri.
- Otomatik HTML portföy tanılama ve analiz raporları üretimi.

#### Multi-Agent AI Browser Studio
- **Tür:** Electron masaüstü stüdyosu + React/Vite web yüzeyi
- **Durum:** Aktif prototip; kaynak kodu mevcut, uçtan uca kabul denetimi ayrı yapılmalı.
- **Depo:** [SiriusBrahim/Sirius-AI](https://github.com/SiriusBrahim/Sirius-AI)
- Electron Main/Preload ve izin listeli IPC köprüsü, `WebContentsView` tabanlı ajan görünümleri, seçici yönetimi, prompt gönderme/yanıt çıkarma, yerel proje dosyası okuma-yazma, yedekleme ve checkpoint işlevleri için kod bulunur.
- Mimari belgeler ile gerçek kaynak kod arasında tarihsel tutarsızlıklar bulunduğundan, belgeler kaynak dosyalarla yeniden eşleştirilmelidir.

#### Bir Yudum E-Mail Archiver & Hikaye İlham Motoru (ilham)
- **Tür:** Python IMAP Otomasyonu & Etkileşimli Dashboard
- **Durum:** Tamamlanmış / Aktif
- **Özet:** 1.015 edebi bülten e-postasını arşivleyip yarım kalan hikayeler için tematik ilham eşleştirmesi yapan sistem.
- Python IMAP otomasyonu ile 1.015 edebi bülteni temizleyip yapılandırılmış JSON/HTML veritabanına aktarma.
- 1.000+ PDF arşivinden tematik rezonans ve yaratıcı kıvılcımlar çıkaran PDF-to-HTML Story Inspiration Matcher Dashboard.

#### Quillo
- **Tür:** Belge Okuma & Sesli Podcast Uygulaması
- **Durum:** Aktif Prototip
- **Özet:** Google Drive tabanlı belge okuma, sesli okuma ve iki sunuculu podcast üretimi altyapısı.
- Drive üzerindeki `Quillo` klasöründe indeksleme, okuma ilerlemesi (`progress.json`), metin içi asistan sohbeti (`assistant-chat.json`) ve sesli podcast (`podcast.json`, `podcast.mp3`, `sesli-okuma.m4a`) üretimi.



#### Narrative Studio Pro & AI Yazar Pipeline'ı
- **Tür:** Çok Ajanlı Kurgu Yazım Sistemi
- **Durum:** Aktif Geliştirme
- **Özet:** Psikolojik gerilim, bilimkurgu ve gizem türleri için çok aşamalı taslak ve bölüm üretim çerçevesi.
- Uzmanlaşmış ajan rolleri: Worldbuilder, Character Architect, Plot Auditor, Prose Stylist.
- Drive'daki `01.plan.json` / `02.plan.json` yapılandırılmış plan şemaları ve *Dünyanın Sonu / Yıldızların Laneti* bilimkurgu taslağı.


#### AI Yazar Stüdyosu: Çift Yazar Sistemi & LiteraryOS
- **Tür:** AI destekli masaüstü yazarlık ve editoryal çalışma alanı.
- **Durum:** Aktif; iki ayrı uygulama hattı vardır.
- **LiteraryOS:** Electron/React uygulaması, [SiriusBrahim/literaryos](https://github.com/SiriusBrahim/literaryos) deposunda.
- **AI Yazar Unified:** Python + PyQt6 yerel uygulaması; skeleton-first mimari, JSON/JSONL autosave, history/undo, fixture 01–09 ve fixture başına sağlayıcı seçimi. Ayrıntı: [ai-yazar-unified](./projeler/uygulamalar/ai-yazar-unified/README.md).
- Gelecekteki TTS için Voice Passport veri sözleşmesi: `voice_provider_id`, `speaker/voice_id` veya `seed_hash`, SSML/prosody ve `notes`. Bu, mevcut TTS entegrasyonunun tamamlandığı anlamına gelmez.

#### Geometrik Bulmaca Konsept Üreticileri
- **Tür:** Python (matplotlib) + Canva Tasarım Scriptleri
- **Durum:** Aktif / Tamamlanmış
- **Özet:** Prosedürel olarak uzamsal ızgara bulmacaları ve örüntü eşleştirme soruları üreten araçlar.
- `matplotlib` ile görsel bulmaca çıktıları oluşturup Canva iş akışına aktarma.


#### SiriusAi Marka, Yıldız Logosu & UI Tasarım Sistemi
- **Tür:** Görsel Tasarım & UI Sistemi
- **Durum:** Aktif
- **Özet:** Projeler genelinde kullanılacak koyu tema görsel kimlik ve bileşen sistemi.
- SVG vektör geometrik yıldız logosu.
- `#050507` ve `#0a0e1a` koyu tema paleti, glassmorphism kartlar ve yüzen kapsül alt navigasyon çubuğu.

### Uygulama, Oyun ve Yaratıcı Proje Taslakları

#### Antik Bağlam Ağı (GraphRAG Bilgi Grafiği)
- **Tür:** Araştırma & Bilgi Grafiği Platformu (Python, CIDOC CRM, Neo4j/RDF, Qdrant, GraphRAG)
- **Özet:** Antik eserleri, yazıtları, tabletleri, kutsal metinleri ve arkeogenetik verileri tek bir kanıt düzeyli keşif ağında birleştiren sistem.
- 6 katmanlı mimari: Arşiv (CDLI, ORACC, ETCSL, EDH/EDCS, PHI, Perseus, Hitit/Luvi/Urartu, Pleiades, Trismegistos, AADR), Anlamlandırma (NER, çok dilli embedding), İlişki (CIDOC CRM + CRMtex), Keşif (GraphRAG), Doğrulama (5 seviyeli kanıt-yorum ayrımı), Arayüz (Cytoscape.js/Sigma.js, harita, zaman çizelgesi).
- Temel ilke: 'Sırları çözen kâhin' değil kaynaklı keşif aracı; çeviri şeffaflığı ve apofeni önleme kuralları.
- Öncü referanslar: EleutherIA, DeepMind Ithaca/Aeneas, FAIR Epigraphy.
- Google Drive'da kapsamlı birleştirilmiş ana plan PDF'i (`Antik-Bağlam-Ağı-Birleşik-Ana-Plan-Tüm-Önerilerin-Sentezi.pdf`) hazır.

#### Public Pulse (Celebrity Score)
- **Tür:** Mobil / Web Platformu (Kotlin / Jetpack Compose veya Web)
- **Özet:** Wikipedia verileri ve sosyal trendlerle topluluk oylaması ve çok boyutlu şeffaf kamu algısı/popülerlik skoru sunan uygulama.
- Nosedive esintili çok boyutlu, şeffaf kamu algısı puanlama konsepti.
- Wikipedia ve sosyal eğilim verilerinden anlık trend ve duygu takibi.

#### Ücretli Mikro-Doğrulama ('Onaylanma') Uygulaması
- **Tür:** Sosyal Psikoloji & Mikro-Etkileşim Uygulaması
- **Özet:** Mikro kademeli sosyal onay, akran değerlendirmesi ve yapılandırılmış geri bildirim puanlaması sunan konsept.
- Mikro etkileşimler, ücretli/kademeli onay mekanikleri ve geri bildirim ekonomisi.

#### Multi-Agent Telegram Kripto Piyasa İzleme Botu
- **Tür:** Çok Ajanlı Otomasyon & Telegram Botu
- **Özet:** 4 uzman ajanlı iş akışıyla otomatik kripto piyasa istihbaratı ve risk uyarıları sunan bot mimarisi.
- 4 ajan: Scraper (veri toplama), Teknik Analist, Duygu Motoru (Sentiment), Sinyal Üreticisi.
- Otomatik risk uyarıları ve piyasa özeti iletimi.

#### Hibrit ASO & Uygulama Market İstihbarat Platformu
- **Tür:** Analitik & Pazar İstihbaratı Platformu
- **Özet:** Google Play Store metriklerini, ASO anahtar kelime trendlerini ve rakip yorumlarını analiz eden sistem.
- Anahtar kelime sıralama takibi, metadata performans analizi ve rakip kullanıcı yorumu duygu analizi.

#### Split-Screen Çoklu Yapay Zeka Tartışma ve Aktarım Konsolu
- **Tür:** Chrome Uzantısı / Web Konsolu
- **Özet:** İki veya daha fazla LLM'in aynı anda canlı tartışıp birbirinin çıktısını eleştirdiği ve görev devri yaptığı konsol.
- Bölünmüş ekran arayüzünde çoklu sağlayıcı orkestrasyonu ve özetleme.

#### Kromatik Piramit Sudoku
- **Tür:** 2D / 3D Geometrik Bulmaca Oyunu
- **Özet:** Kare taban ve 4 üçgen yüzden oluşan açılmış piramit tahtasında renk ve Sudoku mantığını birleştiren oyun.
- Merkez kare ve dört üçgen yüzden oluşan beş yüzün her biri 9×9 hücre içerir; toplam geometri 405 hücredir. Sudoku ve renk kısıtları ayrıca kararlaştırılacaktır.
- Önceki taslaktaki 1–27 sayı havuzu güncel 405 hücreli geometriyle uyumlu değildir; sayı ve renk kısıtları henüz kararlaştırılmamıştır.

#### Kimya / Simya Savaşçısı Oyunu
- **Tür:** Taktik & Savaş Oyunu
- **Özet:** Fiziksel ve kimyasal özellikleri birleştirerek yetenekler ve karşı-element stratejileri üretilen oyun konsepti.
- Elementel kimyasal tepkimeler, bileşik füzyon mekanikleri ve gerçek zamanlı/sıra tabanlı karşı-element stratejileri.

#### Ritim-Zıplayan Top Müzik Üreticisi
- **Tür:** Fizik Tabanlı İnteraktif Ses Oyuncağı
- **Özet:** Özelleştirilebilir dinamik engellere çarpan fiziksel toplarla prosedürel müzik ve ritim üreten uygulama.
- Çarpışma ızgaraları üzerinde perde, tempo ve ritim haritalaması.


#### Sanal Android Test İş Akışları (Google Cloud DDP)
- **Tür:** Mobil Test & DevOps Otomasyonu
- **Özet:** Bulut tabanlı uzak cihazlarda APK kurulum ve test süreçlerini otomatize eden iş akışı.
- Shizuku, FV File Explorer, Samsung Remote Test Lab ve Google Cloud Developer Device Platform (DDP) entegrasyonu.


## GitHub Depo Eşleştirmesi

Bağlı hesaptaki 17 deponun proje bazında rolü, gizlilik sınırları ve henüz eşleştirilemeyen kaynak depoları [docs/GITHUB_REPOSITORY_MAP.md](docs/GITHUB_REPOSITORY_MAP.md) içinde tutulur.

## Birleştirme ve Kaynak Notları

ChatGPT konuşmalarından gelen ek proje kararları ilgili proje README dosyalarına ayrı başlıklarla eklenmiştir. Kaynakların kapsamı, belirsizlikler ve çelişkilerin nasıl korunduğu için [`KAYNAK_VE_DOGRULUK_NOTLARI.md`](KAYNAK_VE_DOGRULUK_NOTLARI.md) dosyasına bakın. Bu depo public olduğundan gizli anahtar veya özel kişisel veri eklemeyin.


## Yazılı Eser Projeleri

- **Ayna Hikâyesi** — `projeler/yazarlik/ayna-hikayesi/README.md`. Aynadaki Tanrı/Yaratıcı diyaloğu; `Yansıma ve Yaratıcı` ile ilişkili fakat ayrı kanonik proje.
- **Bilimkurgu Evreni Geliştirme** — `projeler/yazarlik/bilimkurgu-evreni-gelistirme/README.md`. Aynı gelecekte farklı teknolojik düzeylerdeki iki toplum üzerine kurgu fikri.
- **Çocuklarla Barış Mümkün Mü?** — `projeler/yazarlik/cocuklarla-baris-mumkun-mu/README.md`. Uzaylılarla çatışma ve çocuklar üzerinden barış olasılığına odaklanan erken konsept.

Bu eserler uygulama/oyun portföyünden ayrı bir yazılı eser koleksiyonudur; yine de her biri bu depoda proje kaydı olarak tutulur. Ayrı yazarlık envanteri `raporlar/yazarlik/envanter.json` içinde tutulur. Aşağıdaki kayıtlar proje/özet/süreklilik dokümantasyonudur; tam el yazması veya senaryo metinlerinin depoda bulunduğu anlamına gelmez.

- **Gölge Han: 313** — `projeler/yazarlik/golge-han-313/README.md`. Kitap metni ve yazarlık asistanı kapsamı ayrı takip edilir.
- **Bir Günlüğüne İnsan Olsaydın?** — `projeler/yazarlik/bir-gunlugune-insan-olsaydin/README.md`.
- **Dünyanın Sonu** — `projeler/yazarlik/dunyanin-sonu/README.md`. Dinozor-UFO köken anlatısı ile kıyamet anlatısını, yazım kararı değişmediği takdirde ilerleyen bölümlerde birleştirmeyi hedefleyen tek eser kaydı.
- **Cheri Cheri Lady** — `projeler/yazarlik/cheri-cheri-lady/README.md`. 1986'da geçen Louie–Lara–Elias aşk üçgeni.
- **Şeytanın Laneti** — `projeler/yazarlik/seytanin-laneti/README.md`. Korku hikâyesi ve senaryo uyarlaması.
- **Yankı Odası: Altın Saat** — `projeler/yazarlik/yanki-odasi/README.md`. Kerem, Elif ve 04:17 zaman çapası.
- **Yansıma ve Yaratıcı** — `projeler/yazarlik/yansima-ve-yaratici/README.md`. Felsefi kurgu/inceleme taslağı.
- **Tanrıyı Kim Yarattı?** — `projeler/yazarlik/tanriyi-kim-yaratti/README.md`. Nedensellik ve döngüsel varoluş üzerine spekülatif çalışma.


Vortex Drift ve İz Game tamamlanmış oyunlar olarak mevcut proje klasörlerinde korunur; yazılı eser koleksiyonuna taşınmaz.

## Sabitlenen Sohbetlerden Aktarılan Ek Projeler

Projeler alanındaki sohbetlerden aktarılan uygulama, oyun, sistem, müzik ve yazılı eser projeleri için ayrıntılı kayıtlar [`EK-PROJELER-INDEKS.md`](EK-PROJELER-INDEKS.md) dosyasında listelenmiştir. Bu kayıtlar mevcut envanterle çakışmayacak ayrı klasörlere eklenmiştir; yazarlık otomasyonlarının kapsamı bu aktarımda değiştirilmemiştir.
