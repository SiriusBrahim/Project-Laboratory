# Sirius AI Haber — Mevcut Durum

## Android istemci (20 Mayıs 2026'da kullanıcı tarafından bildirilen)
- Kotlin + Jetpack Compose + Material 3; MVVM ağırlıklı mimari.
- Supabase/PostgREST veri kaynağı; Ktor/Supabase client.
- Room: cached_articles tablosunda en fazla 100 normal haber; 7 günden eski cache temizlenir. Bookmark kayıtları bu sınırdan muaftır.
- DataStore ayarlar; WorkManager periyodik bildirimler.
- mobile_news_feed_v1 haber akışı, sonsuz kaydırma, kategori/kaynak filtreleri, Supabase araması ve yerel semantik fallback.
- Benzer haberler cluster_id üzerinden getirilir.
- Haber görseli yoksa kaynak sayfasındaki Open Graph/Twitter image meta etiketleri aranır; bulunamazsa yerel Sirius fallback görseli gösterilir.
- Bildirim tercihleri aç/kapat, zaman aralığı, kaynak ve kategori filtrelerini içerir.
- AdMob banner ve native reklam alanları ile ödüllü destek akışı bildirildi. Billing iskeleti mevcut ancak ürün ID'leri aktif değil.
- Haber detayında yerel Sirius AI Analizi kartı; kısa bağlam, kaynak perspektifi, çelişki notu, güvenilirlik, tarihsel bağlam, dikkat edilmesi gerekenler ve tarafsız özet alanları bulunur.
- Ücretli harici AI çağrısı yapılmadığı bildirildi.

## Backend / Supabase
- Modüler Edge Function ve semantik migration planı oluşturuldu.
- Kullanıcı Supabase CLI/local kurulumunu yapamadığı için Dashboard üzerinden ilerlemek istedi.
- TypeScript modüllerinin deploy updates sırasında kaybolması ve şema uyuşmazlıkları yaşandı.
- İlk testler 500 hataları, eksik importance_score kolonu ve UUID/bigint uyuşmazlığı üretti.
- Daha sonraki testlerde 10 kaydın başarıyla işlendiği, failed=0 ve dlq=0 sonuçları paylaşıldı. Bu başarılı örnekler, tüm batch'lerin veya production sürecinin hatasız olduğunu kanıtlamaz.

## Planlanan ama uygulanmış olduğu doğrulanmayanlar
- Zero-downtime veritabanı migration state machine.
- RSS + web discovery global haber toplama kapsamı.
- Radyo oynatıcı, background playback, reklam araya ekleme, analytics ve CMS.
- Haber AI analiz kartının yeni görsel tasarımı: kullanıcı Kotlin kodu istedi; son ekranın üretimde olduğu doğrulanmıyor.

## Kritik doğrulama gereksinimleri
1. Canlı Supabase tablolarının gerçek kolon adları ve tipleri.
2. Edge Function deploy paketinde bütün import edilen .ts modüllerinin bulunması.
3. process_locks süresi ve kilit bırakma/yenileme davranışı.
4. migrated_to_semantic=false batch işleyicisinin idempotency, retry ve DLQ doğruluğu.
5. 10 kayıtlık testin ötesinde tekrar çalıştırma, kısmi hata ve çakışma testleri.
6. Android istemcinin production backend schema/API sürümüyle uyumu.

> Bu dosya, 20 Mayıs'ta kullanıcı tarafından bildirilen istemci özelliklerini ve Mayıs test konuşmalarını kaydeder; güncel canlı production doğrulaması değildir.
