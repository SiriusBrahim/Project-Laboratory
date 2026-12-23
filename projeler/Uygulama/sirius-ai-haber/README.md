# Sirius AI Haber

Kotlin + Jetpack Compose tabanlı haber uygulaması. Supabase/PostgREST veri kaynağı, haber toplama ve işleme Edge Functions hattı, Room offline cache, bildirimler, semantik arama ve yerel Sirius AI Analizi kartı konuşulmuştur. Radyo özelliği ise kaynaklarda planlama aşamasındadır.

## Android istemci — kaynaklarda bildirilen mimari
- Kotlin, Jetpack Compose, Material 3, MVVM.
- Supabase/PostgREST ve Ktor/Supabase client.
- Room cache, DataStore ayarları, WorkManager bildirim işleri.
- Sonsuz kaydırmalı haber akışı, kategori/kaynak filtreleri, semantik arama fallback'i ve cluster_id ile benzer haberler.
- AdMob reklamları; Google Play Billing iskeleti mevcut ancak ürün ID'leri aktif değil olarak bildirilmiştir.

## Backend planı
- Modüler Supabase Edge Functions: collector, processor, sync ve semantik işleme.
- RSS/web discovery, normalize edilmiş ham haber kuyruğu, AI özetleme, kategori/önem/son dakika sınıflandırması, haber kümeleri ve artımlı senkronizasyon.
- Veritabanı geçişlerinde zero-downtime ve rollback yaklaşımı zorunlu tasarım ilkesi olarak belirlendi.

## Arşiv belgeleri
- Proje geçmişi: PROJECT_HISTORY.md
- Mevcut durum: CURRENT_STATUS.md
- Kararlar: DECISIONS.md
- Sonraki adımlar: NEXT_STEPS.md
- Ayrıntılı kaynak sentezi: sources/DETAILED_SOURCE_SYNTHESIS.md
- Sohbet kaynak indeksi: sources/chatgpt-export-source-index.md

> Kaynak sohbetlerde bazı backend testleri başarılı raporlanmış olsa da tüm Edge Function'ların güncel production durumu ve Android ile tam entegrasyonu ayrıca doğrulanmalıdır.
