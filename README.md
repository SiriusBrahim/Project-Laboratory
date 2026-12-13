# Proje Hub — Tüm Projeler ve Taslaklar Envanteri

Bu depo, yapımına başlanmış aktif/tamamlanmış projeler ile henüz başlanmamış taslak fikirlerin **Gemini** ve **ChatGPT** tarafından ortaklaşa okunup geliştirilebilmesi için oluşturulmuş tek doğruluk kaynağıdır.

## Klasör Yapısı

- `GEMINI.md` ve `AGENTS.md`: Her iki yapay zeka asistanının uyacağı ortak değerlendirme ve format kuralları.
- `.github/workflows/gemini-project-review.yml`: Gemini CLI'ın haftalık olarak taslak projeleri inceleyip Pull Request açmasını sağlayan GitHub Actions iş akışı.
- `projeler/aktif/`: Yapımına başlanmış, aktif geliştirilen veya tamamlanmış projeler (**17 proje**).
- `projeler/taslak/`: Henüz kodlamasına/üretimine başlanmamış konsept ve fikirler (**11 proje**).

## 1. Yapımına Başlanmış / Aktif ve Tamamlanmış Projeler

| Proje | Tür / Teknoloji | Durum | Klasör |
| :--- | :--- | :--- | :--- |
| **Cinethos (eski adıyla CineTrack) & CineBabylonTower** | Mobil Uygulama & Web Önizleme (Kotlin, Jetpack Compose, TypeScript/React, TMDB API) | Aktif Geliştirme | `projeler/aktif/cinethos/` |
| **PixelFang: Snake Maze (SnakeMaze2026Android)** | Android Mobil Oyun (TypeScript/Canvas + Android) | Aktif Geliştirme / Yayında | `projeler/aktif/pixelfang-snake-maze/` |
| **Vortex Drift (com.vortexdrift.game / Vortex Drift: 313)** | Android Mobil Oyun (Java / Android SDK) | Tamamlanmış | `projeler/aktif/vortex-drift/` |
| **İz Game (IZ: Labirentin İçinde)** | Android Mobil Oyun | Tamamlanmış | `projeler/aktif/iz-game/` |
| **Sirius AI Haber** | Web Servisi & Otomasyon Arka Ucu (Cloudflare Workers, D1) | Kurulu / Yayında | `projeler/aktif/sirius-ai-haber/` |
| **AI Yatırım Araştırma Asistanı (AI_Yatirim_Arastirma_Asistani_bist)** | Masaüstü Finansal Analiz Platformu (Python) | Kurulu / Aktif | `projeler/aktif/ai-yatirim-arastirma-bist/` |
| **Multi-Agent AI Browser Studio** | Masaüstü Stüdyo & Geliştirici Ortamı (Electron, WebView2 / PySide6) | Aktif Prototip | `projeler/aktif/multi-agent-ai-browser-studio/` |
| **Bir Yudum E-Mail Archiver & Hikaye İlham Motoru (ilham)** | Python IMAP Otomasyonu & Etkileşimli Dashboard | Tamamlanmış / Aktif | `projeler/aktif/hikaye-ilham-motoru/` |
| **Quillo** | Belge Okuma & Sesli Podcast Uygulaması | Aktif Prototip | `projeler/aktif/quillo/` |
| **Spotify & yt-dlp Arşivleme Pipeline'ı** | Python Veri Çekme & Medya Otomasyonu | Tamamlanmış | `projeler/aktif/spotify-ytdlp-arsiv/` |
| **Gölge Han: 313 (ve 313 Numaralı Oda Asistanı)** | Kitap El Yazması & AI Yazarlık Asistanı | Aktif / Yayına Hazırlık | `projeler/aktif/golge-han-313/` |
| **Narrative Studio Pro & AI Yazar Pipeline'ı** | Çok Ajanlı Kurgu Yazım Sistemi | Aktif Geliştirme | `projeler/aktif/narrative-studio-pro/` |
| **Terminal Tabanlı Flappy Bird (Sıçrayan Kuş)** | Python CLI Oyunu | Tamamlanmış | `projeler/aktif/sicrayan-kus-cli/` |
| **Geometrik Bulmaca Konsept Üreticileri** | Python (matplotlib) + Canva Tasarım Scriptleri | Aktif / Tamamlanmış | `projeler/aktif/geometrik-bulmaca-ureticisi/` |
| **Yolların Tozu & Bozkır Gırtlak Müziği Deneyleri** | Ses & Müzik Prodüksiyonu (Suno AI, BandLab) | Aktif / Üretim | `projeler/aktif/muzik-produksiyon/` |
| **Monero (XMR) Madencilik & Sistem Tanılama Kurulumu** | Sistem Entegrasyon Betikleri | Kurulu | `projeler/aktif/xmr-sistem-kurulumu/` |
| **SiriusAi Marka, Yıldız Logosu & UI Tasarım Sistemi** | Görsel Tasarım & UI Sistemi | Aktif | `projeler/aktif/siriusai-tasarim-sistemi/` |

## 2. Henüz Yapımına Başlanmamış Taslak ve Fikirler

| Proje | Tür / Alan | Klasör |
| :--- | :--- | :--- |
| **Antik Bağlam Ağı (GraphRAG Bilgi Grafiği)** | Araştırma & Bilgi Grafiği Platformu (Python, CIDOC CRM, Neo4j/RDF, Qdrant, GraphRAG) | `projeler/taslak/antik-baglam-agi/` |
| **Public Pulse (Celebrity Score)** | Mobil / Web Platformu (Kotlin / Jetpack Compose veya Web) | `projeler/taslak/public-pulse/` |
| **Ücretli Mikro-Doğrulama ('Onaylanma') Uygulaması** | Sosyal Psikoloji & Mikro-Etkileşim Uygulaması | `projeler/taslak/mikro-dogrulama-onaylanma/` |
| **Multi-Agent Telegram Kripto Piyasa İzleme Botu** | Çok Ajanlı Otomasyon & Telegram Botu | `projeler/taslak/telegram-kripto-izleme/` |
| **Hibrit ASO & Uygulama Market İstihbarat Platformu** | Analitik & Pazar İstihbaratı Platformu | `projeler/taslak/hibrit-aso-istihbarat/` |
| **Split-Screen Çoklu Yapay Zeka Tartışma ve Aktarım Konsolu** | Chrome Uzantısı / Web Konsolu | `projeler/taslak/split-screen-ai-konsolu/` |
| **Kromatik Piramit Sudoku** | 2D / 3D Geometrik Bulmaca Oyunu | `projeler/taslak/kromatik-piramit-sudoku/` |
| **Kimya / Simya Savaşçısı Oyunu** | Taktik & Savaş Oyunu | `projeler/taslak/kimya-simya-savascisi/` |
| **Ritim-Zıplayan Top Müzik Üreticisi** | Fizik Tabanlı İnteraktif Ses Oyuncağı | `projeler/taslak/ritim-ziplayan-top/` |
| **TÜRKÎ CAN** | Dijital İllüstrasyon, Marka & Beste Konsepti | `projeler/taslak/turki-can/` |
| **Sanal Android Test İş Akışları (Google Cloud DDP)** | Mobil Test & DevOps Otomasyonu | `projeler/taslak/sanal-android-test-ddp/` |
| **Bir Günlüğüne İnsan Olsaydın?** | Felsefi Bilimkurgu / Diyalog Temelli Hikâye | `projeler/taslak/bir-gunlugune-insan-olsaydin/` |

## Proje Detayları (Tam Liste)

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
- **Durum:** Kurulu / Yayında
- **Özet:** Otomatik haber toplama, kümeleme, çoklu LLM özetleme ve canlı radyo çalma listesi arka ucu.
- Çoklu LLM özetleme ve hikaye kümeleme (story clustering) boru hattı.
- Canlı dinamik sesli haber akışı / radyo çalma listesi ve dinamik reklam entegrasyonu.
- Altyapı Supabase'den Cloudflare Workers + Cloudflare D1 mimarisine taşındı.

#### AI Yatırım Araştırma Asistanı (AI_Yatirim_Arastirma_Asistani_bist)
- **Tür:** Masaüstü Finansal Analiz Platformu (Python)
- **Durum:** Kurulu / Aktif
- **Özet:** Borsa İstanbul (BIST) hisseleri için yapay zeka destekli araştırma ve raporlama platformu.
- Random Forest tahmin modelleri ve MFI (Money Flow Index) analizi.
- RSI, MACD, Bollinger ve Supertrend teknik göstergeleri.
- Otomatik HTML portföy tanılama ve analiz raporları üretimi.

#### Multi-Agent AI Browser Studio
- **Tür:** Masaüstü Stüdyo & Geliştirici Ortamı (Electron, WebView2 / PySide6)
- **Durum:** Aktif Prototip
- **Özet:** API anahtarı gerektirmeden Gemini, Claude, ChatGPT ve DeepSeek web arayüzlerini çoklu ajan boru hattında çalıştıran stüdyo.
- Paralel AI kodlama ajanlarını canlı önizleme penceresiyle yan yana çalıştırma konsepti.
- Electron masaüstü stüdyosu ve web önizlemesi mevcut.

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

#### Spotify & yt-dlp Arşivleme Pipeline'ı
- **Tür:** Python Veri Çekme & Medya Otomasyonu
- **Durum:** Tamamlanmış
- **Özet:** Büyük Spotify çalma listelerinden (7.277 parça) metadata ve ses indiren toplu arşivleme aracı.
- Spotify API/web kazıma ile parça listesi çıkarımı.
- `yt-dlp` üzerinden ses kaynağı çözme, indirme takibi ve otomatik ID3 metadata etiketleme.

#### Gölge Han: 313 (ve 313 Numaralı Oda Asistanı)
- **Tür:** Kitap El Yazması & AI Yazarlık Asistanı
- **Durum:** Aktif / Yayına Hazırlık
- **Özet:** Doğaüstü gizem / psikolojik gerilim türünde Google Play Books için hazırlanan kitap ve özel geliştirme asistanı.
- Olay örgüsü yönetimi, karakter takibi ve yapay zeka destekli sahne görselleştirme/geliştirme araçları.
- Kapak tasarımı ve Google Play Books biçimlendirme süreci.

#### Narrative Studio Pro & AI Yazar Pipeline'ı
- **Tür:** Çok Ajanlı Kurgu Yazım Sistemi
- **Durum:** Aktif Geliştirme
- **Özet:** Psikolojik gerilim, bilimkurgu ve gizem türleri için çok aşamalı taslak ve bölüm üretim çerçevesi.
- Uzmanlaşmış ajan rolleri: Worldbuilder, Character Architect, Plot Auditor, Prose Stylist.
- Drive'daki `01.plan.json` / `02.plan.json` yapılandırılmış plan şemaları ve *Dünyanın Sonu / Yıldızların Laneti* bilimkurgu taslağı.

#### Terminal Tabanlı Flappy Bird (Sıçrayan Kuş)
- **Tür:** Python CLI Oyunu
- **Durum:** Tamamlanmış
- **Özet:** Hafif terminal ortamları için ASCII grafikler ve kare hızı yönetimli Flappy Bird uyarlaması.
- Python standart/hafif kütüphaneleriyle terminal içi gerçek zamanlı oyun döngüsü.

#### Geometrik Bulmaca Konsept Üreticileri
- **Tür:** Python (matplotlib) + Canva Tasarım Scriptleri
- **Durum:** Aktif / Tamamlanmış
- **Özet:** Prosedürel olarak uzamsal ızgara bulmacaları ve örüntü eşleştirme soruları üreten araçlar.
- `matplotlib` ile görsel bulmaca çıktıları oluşturup Canva iş akışına aktarma.

#### Yolların Tozu & Bozkır Gırtlak Müziği Deneyleri
- **Tür:** Ses & Müzik Prodüksiyonu (Suno AI, BandLab)
- **Durum:** Aktif / Üretim
- **Özet:** Anadolu Rock ve Türk/Orta Asya gırtlak müziğini klasik enstrümanlarla birleştiren özgün müzik çalışmaları.
- *Yolların Tozu*: Suno AI ile üretilip BandLab üzerinden işlenen Anadolu Rock parçası.
- Kargyraa, Khoomei, dombra ve kopuz unsurlarının klasik piyano ve çello düzenlemeleriyle harmanlanması.

#### Monero (XMR) Madencilik & Sistem Tanılama Kurulumu
- **Tür:** Sistem Entegrasyon Betikleri
- **Durum:** Kurulu
- **Özet:** XMRig, HWMonitor ve arka plan batch betikleriyle donanım profilleme ve yürütme sarmalayıcısı.
- Sıcaklık/donanım izleme ve arka plan çalışma betikleri.

#### SiriusAi Marka, Yıldız Logosu & UI Tasarım Sistemi
- **Tür:** Görsel Tasarım & UI Sistemi
- **Durum:** Aktif
- **Özet:** Projeler genelinde kullanılacak koyu tema görsel kimlik ve bileşen sistemi.
- SVG vektör geometrik yıldız logosu.
- `#050507` ve `#0a0e1a` koyu tema paleti, glassmorphism kartlar ve yüzen kapsül alt navigasyon çubuğu.

### Taslak ve Fikirler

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
- Her üçgen yüz 9 üçgensel hücreye bölünür.
- 1–27 sayı havuzu ve renk kısıt kurallarıyla özgün uzamsal bulmaca mekaniği.

#### Kimya / Simya Savaşçısı Oyunu
- **Tür:** Taktik & Savaş Oyunu
- **Özet:** Fiziksel ve kimyasal özellikleri birleştirerek yetenekler ve karşı-element stratejileri üretilen oyun konsepti.
- Elementel kimyasal tepkimeler, bileşik füzyon mekanikleri ve gerçek zamanlı/sıra tabanlı karşı-element stratejileri.

#### Ritim-Zıplayan Top Müzik Üreticisi
- **Tür:** Fizik Tabanlı İnteraktif Ses Oyuncağı
- **Özet:** Özelleştirilebilir dinamik engellere çarpan fiziksel toplarla prosedürel müzik ve ritim üreten uygulama.
- Çarpışma ızgaraları üzerinde perde, tempo ve ritim haritalaması.

#### TÜRKÎ CAN
- **Tür:** Dijital İllüstrasyon, Marka & Beste Konsepti
- **Özet:** Geleneksel Türk motiflerini karanlık bilimkurgu estetiğiyle birleştiren yaratıcı konsept.
- Görsel kimlik, illüstrasyon dili ve şarkı sözü/beste üretimi.

#### Sanal Android Test İş Akışları (Google Cloud DDP)
- **Tür:** Mobil Test & DevOps Otomasyonu
- **Özet:** Bulut tabanlı uzak cihazlarda APK kurulum ve test süreçlerini otomatize eden iş akışı.
- Shizuku, FV File Explorer, Samsung Remote Test Lab ve Google Cloud Developer Device Platform (DDP) entegrasyonu.


## Birleştirme ve Kaynak Notları

ChatGPT konuşmalarından gelen ek proje kararları ilgili proje README dosyalarına ayrı başlıklarla eklenmiştir. Kaynakların kapsamı, belirsizlikler ve çelişkilerin nasıl korunduğu için [`KAYNAK_VE_DOGRULUK_NOTLARI.md`](KAYNAK_VE_DOGRULUK_NOTLARI.md) dosyasına bakın. Bu depo public olduğundan gizli anahtar veya özel kişisel veri eklemeyin.
