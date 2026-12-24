# Sirius AI Haber — Ayrıntılı Kaynak Sentezi

## Kaynak kapsamı
Bu proje için manifestte dört sohbet listelenmiştir: 2026-05-03 plan geliştirme, 2026-05-07 yama kodu, 2026-05-20 teknik durum ve 2026-05-28 radyo planı. Bu batch'te 2026-05-20 tarihli `Sirius AI Haber Yapısı` sohbeti tam metin olarak işlendi. Diğer üç sohbetin ayrıntıları bu sentezde yeniden çıkarılmamış; manifestteki kayıtları korunmuştur.

## 2026-05-20 — Kullanıcı tarafından bildirilen teknik durum
### İstemci ve veri
- Kotlin + Jetpack Compose, Material 3, MVVM.
- Supabase/PostgREST; Ktor/Supabase client.
- Room yerel veritabanı, DataStore ayarlar, WorkManager arka plan işleri.
- `mobile_news_feed_v1` üzerinden haber feed'i; sonsuz kaydırma.
- Kategori/kaynak filtreleri; kategori filtresi sekme bazlı ve ana sayfaya sızmıyor.
- Arama Supabase araması + yerel semantik fallback; haber detayını ID ile sonradan yükleme; benzer haberleri `cluster_id` ile getirme.

### Offline/cache
- Normal haberler Room `cached_articles` tablosunda.
- Cache maksimum 100 haber; 7 günden eski haberler temizleniyor.
- Bookmark haberleri bu sınırdan muaf.
- İnternet yokken son cache gösterilebiliyor.

### Görsel/marka
- Haber görseli varsa doğrudan URL kullanımı.
- Görsel yoksa kaynak sayfada `og:image`, `og:image:url`, `twitter:image`, `twitter:image:src` aranması.
- Görseller Supabase'e yüklenmiyor; URL kullanılıyor.
- Görsel bulunamazsa yerel Sirius fallback kartı.
- Gerçek PNG logo splash, üst bar ve launcher/recents ikonunda; bildirim küçük ikonu tek renk vektör.

### Bildirim
- WorkManager periyodik haber bildirimi.
- Kullanıcı ayarları: aç/kapat, zaman aralığı, kaynak ve kategori seçimi.
- Bildirim geçmişi Room'da; okunmamış sayaç ve uygulama içi bildirim paneli.
- Kaynağa git aksiyonu ve Sirius simgesi.

### Gelir
- AdMob alt banner aktif.
- Ana sayfada her 5 haberde 1 native reklam alanı.
- Haber detayında 4 native slot (üst, başlık altı, AI analizi altı, özet sonrası).
- Native slot cache'leniyor, recomposition/kaydırmada tekrar tekrar yüklenmiyor.
- Ödüllü reklam ile geliştiriciye destek akışı.
- Google Play Billing iskeleti var; ürün ID'leri aktif değil, destek paketleri “yakında”.

### AI ve kullanıcı özellikleri
- Yerel Sirius AI Analizi kartı: kısa bağlam, kaynak perspektifi, çelişki notu, bilgi güvenilirliği, tarihsel bağlam, dikkat noktaları, tarafsız özet.
- Ton/bias sinyali basit yerel metin analiziyle.
- Semantik arama genişletmesi (ör. enflasyon → ekonomi/faiz/dolar).
- Kullanıcı beyanına göre ücretli harici AI çağrısı yapılmıyor.
- Bookmark, okunan haber takibi, paylaşım sayacı, koyu/açık tema, cache temizleme, hakkında/lisans/gizlilik ve bildirim tercihleri.

### Build ve uyarılar
Kullanıcı build'in başarılı olduğunu bildirdi. `android.disallowKotlinSourceSets=false` aktif kalmalı; kaldırılması mevcut KSP/AGP yapısında sorun çıkarabilir. Deneysel Gradle uyarısı, KSP/Kotlin sürüm uyumsuzluğu ve deprecated API uyarıları build'i o tarihte bozmuyordu.

## Asistanın önerileri (uygulanmış kabul edilmez)
- Çok kaynaklı olay karşılaştırması, çelişki analizi ve kaynak perspektifi.
- Güven skorunu kaynak geçmişi, içerik tutarlılığı, tek/çok kaynak ve diğer sinyallerle daha matematiksel kurma.
- Cluster tabanlı AI timeline.
- Paging 3 + RemoteMediator, domain/use-case katmanı, realtime/delta sync.
- Premium AI, günlük briefing, sponsorlu AI kartları, TTS, doomscroll azaltma ve kişiselleştirilmiş bildirim sıralaması.
- Uzun vadeli “AI destekli gerçeklik filtreleme sistemi” vizyonu.
Bunlar öneridir; kullanıcı tarafından onaylanmış geliştirme kararı veya mevcut özellik değildir.

## Risk notları
Asistan Supabase maliyetini, Compose recomposition yükünü ve reklam yerleşimlerinin politika/UX risklerini gündeme getirdi. Bu riskler için bu kaynak sohbetinde test veya çözüm uygulandığı doğrulanmadı.

## Sınırlar
Bu sentez, 2026-05-20 tarihli kullanıcı beyanını kaydeder. Güncel repository, backend, Supabase Edge Functions, build, mağaza yayını ve reklam politikası uygunluğu ayrıca doğrulanmalıdır.

## 2026-12-24 — Eksik üç kaynak sohbetin ayrıntılı sentezi

### 2026-05-03 — Plan Geliştirme Önerileri
Kullanıcı, kodlama değil planlama aşamasında Supabase üzerinde modüler haber toplama Edge Function'ları ve Android istemcinin kullanacağı son haber tablosunu tasarlamak istedi. Sohbet boyunca plan, tek bir RSS okuyucudan daha geniş bir haber işleme sistemine dönüştü.

**Kullanıcı tarafından plan kapsamına alınan alanlar**
- RSS kaynaklarının periyodik taranması, ham verinin normalize edilmesi ve kuyruk üzerinden işlenmesi.
- Haberlerin AI ile özetlenmesi, yinelenen içeriklerin ve aynı olaya ait haberlerin gruplanması.
- Kategori yönetimi, son dakika etiketi ve zamanla otomatik sona eren son dakika statüsü.
- Global kaynak ve arama/trend keşfi önerileri; bunlar plan önerisidir, kaynak entegrasyonu yapılmış olduğu anlamına gelmez.
- Fazlar arasında Android uygulamasının çalışmaya devam etmesi için geriye dönük uyumluluk ve sıfır kesintili veri tabanı geçişi.

**Asistan tarafından önerilen mimari sertleştirmeler — uygulama kararı/gerçekleşme kanıtı değildir**
- DB seviyesinde idempotency ve unique constraint: ham kaynak URL'si ve normalize/semantic hash için tekillik.
- SHA-256 content hash ile aynı içeriğe tekrar AI çağrısı yapılmasını önleyen cache.
- Birden çok kaynakla ilişkiyi JSONB içinde saklamak yerine `news_sources` gibi ilişkisel junction modeline ayırmak.
- Son dakika kararını yalnızca AI'ın boolean çıktısına bırakmamak; `importance_score` üretip backend'de eşik ve süre belirlemek.
- `breaking_until` timestamp'i ile süresi dolan breaking etiketini sürekli DB update yapmadan hesaplamak.
- Düşük öncelikli haberleri silmek yerine saklayıp feed'de göstermeme yaklaşımı.
- Faz geçişlerinde additive schema changes, nullable yeni alanlar, API v1/v2 paralelliği, feature flag, Expand → Migrate → Contract ve dual-write/shadow-write.
- Eski Android istemcilerin yeni backend alanları yüzünden kırılmaması için response geriye uyumluluğu.

### 2026-05-07 — Yama Kodu Eklemek
Kullanıcı, Supabase Edge Function içindeki AI sağlayıcı seçimi/retry akışına API key kontrolü eklemek ve ardından Gemini çağrısı hatalarını gidermek istedi.

**Kaynakta gözlenen test akışı**
- İlk processor testinde Mistral üzerinden 4 haber işlendi; Gemini-Ana için `models/gemini-1.5-flash` modelinin v1beta API'de bulunmadığı/çağrı metodunu desteklemediği hatası görüldü.
- Sonraki testte aynı model v1 API için de bulunamadı; Mistral bir öğeyi işlerken diğerleri Gemini nedeniyle retry kuyruğuna döndü.
- Kullanıcı iş akışını aksatmamak için Mistral'ın 10 haber özetlemesini ve Gemini özetleme için ayrı, sade bir fonksiyon kurulmasını istedi.
- İlk bağımsız Gemini testinde boş log çıktı; sonraki tanılamada API key'in mevcut olduğu fakat Gemini 2.0 Flash free-tier kotasının 0 olduğu için HTTP 429 / RESOURCE_EXHAUSTED alındığı görüldü.
- Kullanıcı model/limit ekranını paylaştıktan sonraki bir testte HTTP 200 ve kısa bir haber özeti döndü. Bu, tek test isteğinin başarılı olduğunu gösterir; kalıcı üretim entegrasyonu veya sürekli kota uygunluğu kanıtı değildir.

**Haber clustering testleri**
- İlk örnek batch: 10 işlendi, 0 başarısız, 0 eşleşme, 10 yeni cluster.
- Sonraki debug batch: 10 işlendi, 0 başarısız, 3 eşleşme, 7 yeni cluster; DLQ 0.
- Eşleşmelerden bazıları makul bulundu; entity extraction tarafında Türkçe ek temizleme, genel/işlevsel kelimeleri stop-word listesine alma ve ABD/İran/Irak/İsrail/Lübnan gibi varlıklar için alias normalizasyonu önerildi.
- Benzerlik eşiğini aceleyle düşürmeme, önce gerçek max-score ve yanlış birleşme oranını ölçme önerildi.
- Bu testler örnek fonksiyon çıktılarıdır; canlı üretim verisinde uzun süreli doğruluk veya güncel deployment kanıtı değildir.

### 2026-05-28 — Radyo Özelliği Planı
Kullanıcı yalnızca iş planı oluşturmak istedi; kodlama veya entegrasyon talep etmedi. İlk taslak dört alan içeriyordu: içerik metadata'sı ve storage, playlist endpoint'i, player/background playback, reklam ekleme/analytics/CMS, TTS ile AI haber bülteni ve performans testi.

Asistan önemli bir ürün ayrımı yaptı: cihazda sırayla çalınan dinamik playlist, tüm dinleyicilerin aynı anda aynı yayını dinlediği canlı/senkron internet radyosu değildir. İlk sürüm için önerilen model, AI sesli haber bültenleri, telif riski olmayan jingle/geçiş sesleri ve reklam spotlarıyla çalışan kişisel bir **Sirius Sesli Akış** kanalıdır. Gerçek zamanlı ortak yayın daha sonraki ayrı mimari aşama olarak düşünülmelidir.

Açık kararlar: yayın modeli, müzik/jingle lisansları, TTS sağlayıcısı ve maliyeti, audio hosting/CDN, arka plan playback/lifecycle, reklam sıklığı ve ölçüm modeli, CMS yetkilendirmesi. Kaynak sohbet, radyo özelliğinin uygulandığını veya kullanıma açıldığını göstermez.


## 2026-12-24 — 2026-04-06 Logo değerlendirmesi (ilişkisi belirsiz marka kaynağı)

Kaynak sohbet 69d384e7-b2d0-8327-87cf-d0dc216e59a4, SIRIUSAI kelime markalı bir AI/teknoloji logosunun ilk değerlendirmesini ve ardından iki görsel güncellemesini içerir. Asistan geri bildirimleri; yıldız/geometrik sembol, devre/circuit detayları, AI harflerinin vurgusu, glow/kontrast, küçük ölçekte okunabilirlik ve primary/secondary/icon varyantları üzerinedir. Kullanıcı üç farklı görsel iterasyon sundu; ancak sohbet içinde nihai sürümün açıkça seçildiği veya logonun Sirius AI Haber Android uygulamasında kullanıldığı doğrulanmıyor.

**Arşiv kararı:** SIRIUSAI adı ve mevcut Sirius AI Haber projesi nedeniyle olası marka ilişkisi kaydedildi; kesin proje varlığı/uygulama logosu olarak kanonlaştırılmadı. Bu kaynaktaki öneriler tasarım değerlendirmesidir; kullanıcı tarafından onaylanmış kararlar gibi yorumlanmamalıdır.

**Görsel dosyası durumu:** Dışa aktarım JSON'unda üç görsel eki bulunur (her biri 1408×768; kaynak asset pointer kimlikleri: file_0000000030b8720a88809a9afff74f61, file_0000000089b47243a52c9b63c7bfc243, file_0000000095347246a2dd97dfb27794a0). Bu committe görsel dosyaları GitHub'a yüklenmedi; bu metinsel sentez görsellerin yerine geçmez. Kullanım/nihai seçim için orijinal dışa aktarım ekleri ayrıca açılmalıdır.
