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
