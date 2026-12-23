# Sirius AI Haber — Ayrıntılı Kaynak Sohbet Sentezi

## 1. Ürün mimarisi
20 Mayıs 2026'da kullanıcı mevcut Android uygulamasını şu şekilde tarif etti:
- Kotlin + Jetpack Compose, Material 3, MVVM ağırlıklı mimari.
- Supabase/PostgREST veri kaynağı, Ktor/Supabase client.
- Room yerel veritabanı, DataStore ayarlar, WorkManager arka plan bildirim işleri.
- mobile_news_feed_v1 üzerinden haber akışı; sonsuz kaydırma; kategori/kaynak filtreleri.
- Supabase araması ve yerel semantik fallback; detayların ID ile yüklenmesi; cluster_id ile benzer haberler.
- cached_articles içinde en fazla 100 normal haber; 7 günden eski cache temizliği; bookmark'ların bu sınırdan muaf olması; offline son cache gösterimi.
- Haber görseli doğrudan veya Open Graph/Twitter meta etiketlerinden URL ile alınır; Supabase'e görsel kopyası yüklenmez; yoksa yerel marka fallback kartı kullanılır.
- WorkManager bildirimleri kullanıcı zaman aralığı, kaynak ve kategori tercihlerine göre filtrelenir.
- AdMob banner/native/rewarded reklam akışları bildirilmiştir. Billing iskeleti vardır ancak ürün ID'leri aktif değildir.
- Haber detayında yerel Sirius AI Analizi kartı: kısa bağlam, kaynak perspektifi, çelişki notu, bilgi güvenilirliği, tarihsel bağlam, dikkat edilmesi gerekenler ve tarafsız özet.
- Ton/bias sinyali ve arama semantik genişletmesi yerel olarak çalışır; ücretli harici AI çağrısı yapılmadığı belirtilmiştir.
Bu bölüm, kullanıcının 20 Mayıs'taki beyanıdır; bağımsız kod denetimi değildir.

## 2. Supabase haber toplama ve işleme planı
3 Mayıs konuşmasında kullanıcı önce planlama istedi. Tasarlanan katmanlar:
- Collector: RSS ve web discovery kaynaklarından haber toplama.
- Processor: ham kayıt temizliği/normalizasyonu, AI özetleme ve sınıflandırma.
- Sync: Android istemciye artımlı senkronizasyon.
- raw_news_queue, summarized_news, job_queue, sync_tracking ve deleted_news_log gibi veri katmanları.
- URL idempotency, kaynak hata raporlama, exponential backoff, retry ve DLQ.
- Kategori yönetimi ve küresel önem skoru.
- Breaking news için breaking_until timestamp: etiket süresi istemcide kontrol edilir; süre dolunca DB'de sürekli update gerekmez.
- Yerel ve küresel RSS kaynakları, web discovery ve trend kaynakları planlandı. Kaynakların lisans/robots koşulları ayrıca gözetilmelidir.

## 3. Sıfır kesintili database geçişi
Kullanıcı üç fazlı backend gelişiminin Android uygulamasını kullanılamaz hâle getirmemesini istedi. Kararlar:
- Additive changes only; ilk aşamada eski kolonları silme/daraltma yok.
- v1/v2/v3 API sürümlerini paralel çalıştır.
- Feature flags ile yeni davranışları kontrollü aç.
- Yeni Android alanlarını başlangıçta nullable/optional tut.
- Expand → dual write → backfill → validate → dual read/canary → switch-over → contract.
- Backfill ve doğrulama bitmeden NOT NULL/constraint ekleme.
- Monitoring ve rollback her aşamada zorunlu.
- Migration state machine, migration log ve çok seviyeli rollback önerildi.
- Kullanıcı Supabase'i bilgisayarına kuramadığını belirtti; Dashboard üzerinden ilerlemek istendi.

## 4. Edge Function modülerleştirme ve semantik migration
7 Mayıs konuşmasında:
- Bir Edge Function içinde birden fazla .ts dosyasına bölünmüş modüler yapı istendi.
- Deploy updates sırasında types.ts ve diğer parçaların kaybolması sorun olarak raporlandı.
- Kullanıcı süreci sıfırdan ve çalışan yapıyı bozmadan kurmak istedi.
- İlk iş adımı: summarized_news tablosundan migrated_to_semantic=false kayıtlarını çekmek; varsayılan batch size 50.
- Aynı anda tek worker için process_locks tablosu ve 5 dakikalık lock expiry istendi.
- Semantik anahtar, entity alias normalizasyonu, stopword temizliği, benzerlik/Jaccard ve cluster eşleştirme kodları denendi.

## 5. Şema uyuşmazlıkları ve test sonuçları
Kaynak konuşmada görülen somut hatalar:
- summarized_news.importance_score kolonu yoktu.
- DLQ sorgusunda news_id alanı varsayıldı; paylaşılan şema id UUID, original_id UUID, source_url, source_name, title, content, image_url, error_message, retry_count, failed_at, status ve created_at alanlarını gösterdi.
- original_id alanını bigint kabul eden sorgu UUID tip uyuşmazlığı üretti.
- SQL parçalarının eksik/yanlış bağlamda çalıştırılması nedeniyle AND ve ALTER COLUMN sözdizimi hataları görüldü.
- Bir denemede 10 kayıt failed=10, dlq=10 oldu; sonraki denemelerde 10 kayıt processed, failed=0 ve dlq=0 olarak raporlandı. Bazı örneklerde matched/created değerleri 3/7 veya 3/5 gibi farklılaştı.
Bu testler belirli deneme sonuçlarıdır; üretim sisteminin genel doğruluğu olarak genellenmemelidir.

## 6. Radyo özelliği — plan, uygulama değil
28 Mayıs'ta kullanıcı yalnızca iş planı istediğini belirtti. Plan:
- Radyo içeriklerinin ID, URL, tür (müzik/reklam/AI haber), başlık, süre ve aktiflik durumunu tutan veri modeli.
- Storage ve GET playlist API.
- Oynat/durdur, parça adı ve ses seviyesi içeren player.
- Uygulama arka plandayken/ekran kapalıyken playback.
- Müzik sayısı veya süreye göre reklam araya ekleme.
- Reklam dinlenme/tamamlama analitiği.
- İçerik yükleme ve yönetimi için admin CMS.
Kaynak konuşma, bu özelliklerin uygulandığını değil planlandığını gösterir. Telif hakkı ve müzik lisansları ayrıca çözülmelidir.

## 7. Açık konular
1. Güncel Supabase schema dump ile Edge Function import/deploy bütünlüğü.
2. Semantik migration worker için 50 kayıtlık batch, 5 dakikalık lock, idempotency ve DLQ uçtan uca doğrulaması.
3. Android istemcinin gerçek production API sürümü ve DB migration uyumu.
4. AI analiz kartının son Compose tasarımı ve üretim ekranındaki durumu.
5. Radyo özelliğinin ürün kapsamına alınma ve lisans koşulları.

## 8. Kaynak sınırı
Bu sentez, source index'teki dört doğrudan konuşmanın okunabilen mesajlarına dayanır. Mayıs 20 Android mimarisi kullanıcı tarafından bildirilen durumdur; Supabase canlı şeması veya güncel APK üzerinde bağımsız doğrulama değildir.
