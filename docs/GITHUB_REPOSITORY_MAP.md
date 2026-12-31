# GitHub Repository Map — 21 Aralık 2026

Bu belge, proje envanterini bağlı GitHub hesabında görülen depolarla eşleştirir. **Kaynak kod deposu**, **merkezi proje dokümantasyonu**, **veri deposu** ve **yardımcı/deneysel depo** birbirinden ayrılır. Aynı ürün ailesindeki depolar otomatik olarak birleştirilmemelidir.

## 1. Ürün ve uygulama eşleştirmeleri

| Proje / ürün ailesi | Depo | Rol / sınır |
|---|---|---|
| **Cinethos (eski CineTrack)** | [SiriusBrahim/Cinethos](https://github.com/SiriusBrahim/Cinethos) | Ana web uygulaması (React/TypeScript/Express/PWA), varsayılan dal `master`. |
| Cinethos Android Native | [SiriusBrahim/Cinethos — ANDROID_NATIVE](https://github.com/SiriusBrahim/Cinethos/tree/ANDROID_NATIVE) | Kotlin + Jetpack Compose + Room yerel uygulama hattı. Native geliştirme bu dalda tutulmalı; `master` ile karıştırılmamalı. |
| CineBabylonTower | [SiriusBrahim/CineBabylonTower](https://github.com/SiriusBrahim/CineBabylonTower) | Bağımsız 3D poster-kule prototipi; Cinethos entegrasyonu ayrı bir karar/iştir. |
| Cinethos özel veri | [SiriusBrahim/cinetrack-private-data](https://github.com/SiriusBrahim/cinetrack-private-data) | **Private kalmalı.** Kullanıcı profilleri, katalog snapshot'ları ve kişisel veriler; herkese açık TMDB veri aynası olarak kullanılmamalı. |
| CineTrack Movie Guide | [SiriusBrahim/cinetrack-movie-guide](https://github.com/SiriusBrahim/cinetrack-movie-guide) | Private Lovable tabanlı eşlikçi web projesi. Depo ağacında `.env` dosyası görünüyor; görünürlük değiştirilmeden önce içeriği sır sızıntısı açısından denetlenmeli. |
| **PixelFang: Snake Maze** | [SiriusBrahim/PixelFang-Snake-Maze](https://github.com/SiriusBrahim/PixelFang-Snake-Maze) | Android/Capacitor ana uygulaması. |
| PixelFang PWA | [SiriusBrahim/SnakeMaze2026Web](https://github.com/SiriusBrahim/SnakeMaze2026Web) | Ayrı, reklamsız web/PWA dağıtımı. Android deposuyla aynı kaynak deposu değildir. |
| Snake Infinite Maze | [SiriusBrahim/SnakeInfiniteMazeWeb](https://github.com/SiriusBrahim/SnakeInfiniteMazeWeb) | Eski/ayrı sonsuz labirent web oyunu; PixelFang ile otomatik birleştirilmemeli. |
| **Vortex Drift 313** | [SiriusBrahim/VortexDrift313Android](https://github.com/SiriusBrahim/VortexDrift313Android) | Java/Android ana oyun deposu. |
| Vortex Drift Godot | [SiriusBrahim/VortexDrift313Godot](https://github.com/SiriusBrahim/VortexDrift313Godot) | Godot 4.x ile ayrı port/deney. Android ana projesinin yerine geçmez. |
| **İZ: Labirentin İçinde** | [SiriusBrahim/IZLabirentinIcindeAndroid](https://github.com/SiriusBrahim/IZLabirentinIcindeAndroid) | Android oyun kaynak deposu. |
| **Sirius AI Haber** | [SiriusBrahim/SiriusAIHaberAndroid](https://github.com/SiriusBrahim/SiriusAIHaberAndroid) | Kotlin Android istemcisi. |
| Sirius AI Haber ses varlıkları | [SiriusBrahim/sirius-radio-assets](https://github.com/SiriusBrahim/sirius-radio-assets) | Radyo/müzik ses dosyaları için yardımcı varlık deposu. |
| Sirius AI Haber backend | — | Proje envanterinde Cloudflare Workers + D1 olarak tanımlı; bağlı 17 depo içinde backend kaynağı kesin olarak eşleştirilemedi. Ayrı backend deposu bulunursa bu satır güncellenmeli. |
| **Public Pulse** | [SiriusBrahim/public-pulse](https://github.com/SiriusBrahim/public-pulse) | Kotlin/Jetpack Compose/Room ve Wikimedia REST kullanan Android prototipi. Merkezi envanterde artık taslak değil, aktif prototip olarak sınıflandırılır. |
| **Multi-Agent AI Browser Studio** | [SiriusBrahim/Sirius-AI](https://github.com/SiriusBrahim/Sirius-AI) | React/Vite web yüzeyi ve Electron masaüstü katmanı. Electron main/preload, WebContentsView, IPC, proje dosyası/yedekleme ve ajan etkileşim kodları depoda bulunur; tüm uçtan uca akışlar test edilmeden tamamlanmış sayılmamalı. |
| **Bir Yudum / Hikâye İlham Motoru** | [SiriusBrahim/ilham](https://github.com/SiriusBrahim/ilham) | Python + web dashboard kaynak deposu. **Private** görünürlük korunmalı; e-posta/PDF arşivleri ve kişisel kaynak verileri ayrıca korunmalı. |
| **AI Yazar Stüdyosu / LiteraryOS** | [SiriusBrahim/literaryos](https://github.com/SiriusBrahim/literaryos) | Electron + Express tabanlı masaüstü/yazım uygulaması. |
| AI Yazar Unified | Henüz eşleştirilmedi | Python + PyQt6 yerel uygulama hattı. LiteraryOS ile ilişkili ama ayrı kod tabanıdır; otomatik birleştirme yapılmamalı. Merkezi proje kaydı `projeler/uygulamalar/ai-yazar-unified/README.md`. |
| **Proje Hub** | [SiriusBrahim/Project-Laboratory](https://github.com/SiriusBrahim/Project-Laboratory) | Proje/eser envanteri, teknik brief'ler, kaynak notları ve otomasyonlar. Uygulamaların runtime kaynak kodu yerine geçmez. |

## 2. Merkezi envanterde dokümantasyonu bulunan, ayrı kaynak deposu eşleştirilemeyen işler

Aşağıdaki projelerin brief/README kayıtları `Project-Laboratory` içinde bulunur. Bağlı hesapta ayrı bir kaynak deposu doğrulanamadığı için bunlar **kod deposu varmış gibi gösterilmez**:

- AI Yatırım Araştırma Asistanı (BIST)
- Quillo
- Narrative Studio Pro & AI Yazar Pipeline'ı
- Geometrik Bulmaca Konsept Üreticileri
- SiriusAi marka / yıldız logosu / UI tasarım sistemi
- Antik Bağlam Ağı (GraphRAG)
- Ücretli Mikro-Doğrulama uygulaması
- Multi-Agent Telegram Kripto Piyasa İzleme Botu
- Hibrit ASO & Uygulama Market İstihbarat Platformu
- Split-Screen Çoklu Yapay Zekâ Tartışma Konsolu
- Kromatik Piramit Sudoku
- Kimya / Simya Savaşçısı
- Ritim-Zıplayan Top Müzik Üreticisi
- Sanal Android Test İş Akışları (Google Cloud DDP)

Bu kayıtlar GitHub'a **proje spesifikasyonu** olarak yüklenebilir durumdadır; kaynak kod, bağımlılık dosyaları, testler ve çalıştırma talimatları olmadan tamamlanmış uygulama olarak sunulmamalıdır.

## 3. Yazılı eserler

Uygulama kayıtları `projeler/uygulamalar/<slug>/`, yazılı eser kayıtları `projeler/yazarlik/<slug>/` altında tutulur. Klasör konumu sınıflandırmanın tek kaynağıdır; `raporlar/yazarlik/envanter.json` yardımcı katalogdur. Bu depoda bulunan README/continuity kayıtları tam roman veya senaryo metni değildir. Tam el yazmaları, ses dosyaları ve kişisel arşivler ayrıca mevcut ve doğrulanmış dosyalar olmadan yeniden oluşturulmamalı veya varsayılmamalıdır.

## 4. Yayınlama ve güvenlik kuralları

1. Private olarak işaretlenmiş `ilham`, `cinetrack-private-data` ve `cinetrack-movie-guide` depolarının görünürlüğü izinsiz değiştirilmez.
2. `.env`, API anahtarı, token, keystore, signing properties, kullanıcı profili, e-posta/PDF arşivi veya özel eser metni public depoya eklenmez.
3. TMDB verileri ve posterleri için lisans/atıf ve saklama sınırları korunur.
4. Uygulama kodu ile fikir/brief dokümantasyonu birbirine karıştırılmaz.
5. Her repo için README, kurulum, test, lisans, `.gitignore`, CI ve secret taraması ayrı kabul ölçütleridir.
6. Bu eşleştirme, 16 Aralık 2026 tarihinde bağlı GitHub hesabında görülen 17 depoya dayanır; başka GitHub hesaplarında veya erişilemeyen özel depolarda ek kaynak bulunabilir.


## 5. Güncel kaynak eşleştirmeleri — 21 Aralık 2026

### Cinethos kaynak deposu güncellemesi
- Ana depo adı/adresi: [SiriusBrahim/Cinethos](https://github.com/SiriusBrahim/Cinethos). Eski `6yildiz9-maker/cinetrack` adresi güncel kaynak depo olarak gösterilmemelidir.
- `master` dalı 21 Aralık'ta `196d493` commit'ine ulaştı; dal konsolidasyon raporu ve remediasyon planı bu dala eklendi.
- `ANDROID_NATIVE` dalı 21 Aralık'ta `efaa36d` commit'ine ulaştı.
- `tmdb-proxy-service/`, Android Native dalı içinde ayrı API-only Vercel servis köküdür; ayrı GitHub deposu değildir. Uygulama entegrasyonu tamamlanmış kabul edilmez.
- Vercel Preview ortamında `TMDB_API_KEY` Sensitive değişkeninin tanımlandığı bildirildi. Secret değeri bu envantere alınmaz.
- Son bilinen dağıtım denemesi `efaa36d` sonrasında `BUILDING` durumundaydı; başarılı canlı dağıtım ve endpoint doğrulaması henüz bu kayıtla kanıtlanmıyor.
- 21 Aralık dal temizliği ve kalan dalların kararları için Cinethos deposundaki `docs/audits/BRANCH_CONSOLIDATION_REPORT.md` ile `docs/DEVELOPMENT_REMEDIATION_PLAN.md` esas alınmalıdır.

### Senkronizasyon sınırı
Bu merkezi depo proje envanteri ve kaynak eşleştirmesi tutar. Kaynak uygulama kodu, kendi ana deposunda ve doğru dalında güncellenir; burada eski bir kopya oluşturulmaz. Konuşma/rapor özeti ile canlı kod doğrulaması birbirinden ayrı işaretlenir.
