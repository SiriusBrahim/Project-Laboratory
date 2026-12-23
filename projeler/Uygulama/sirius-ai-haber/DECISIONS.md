# Sirius AI Haber — Kararlar ve Sabit İlkeler

## Ürün mimarisi
- Android istemci Kotlin + Jetpack Compose + Material 3 ve MVVM yaklaşımındadır.
- Supabase/PostgREST backend; Room offline cache; DataStore ayarlar; WorkManager bildirim işleri.
- Backend haber toplama ve işleme fonksiyonları modüler olmalıdır.
- Android'in tükettiği API/tabloları fazlar arasında geriye dönük uyumlu tutulmalıdır.

## Haber toplama ve işleme
- RSS ve web discovery kaynakları normalize edilmiş ham kuyruğa yazılır.
- Aynı URL'nin tekrar eklenmesi veritabanı seviyesinde engellenmelidir (idempotency).
- Hata veren kaynak/işler retry/backoff ve DLQ ile izlenmelidir.
- Kategori değerleri serbest metin yerine kontrollü enum/lookup sözlüğü ile yönetilmelidir.
- Son dakika etiketi sürekli DB update ile kaldırılmamalı; breaking_until gibi zaman damgası üzerinden istemcide hesaplanmalıdır.
- Semantik migration için başlangıç filtresi migrated_to_semantic=false; varsayılan batch size 50.
- process_locks ile aynı migration işinin birden fazla instance tarafından eşzamanlı çalışması engellenmeli; istenen lock süresi 5 dakikadır.

## Zero-downtime migration
- Additive changes only: mevcut kolon/tabloyu ilk aşamada silme veya daraltma.
- API versioning: v1/v2/v3 paralel çalışabilmeli.
- Feature flags ile yeni davranış kontrollü açılmalı.
- Expand → dual write → backfill → validate → dual read/canary → switch-over → contract sırası izlenmeli.
- Constraint, veri backfill ve validation tamamlandıktan sonra eklenmeli.
- Her faz için rollback ve monitoring planı bulunmalı.
- Yeni alanlar Android istemcisinde başlangıçta nullable/optional olmalı.
- Supabase CLI kurulumu mümkün olmadığında Dashboard üzerinden yönetim kabul edilen çalışma yoludur.

## Radyo
- Radyo özelliği henüz plan olarak ele alınmıştır.
- Dinamik playlist, background playback, reklam araya ekleme, completion analytics ve CMS gereksinimleri korunmalıdır.
