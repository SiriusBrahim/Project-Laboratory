# Sirius AI Haber — Kararlar ve Teknik Kısıtlar

## Kullanıcı tarafından bildirilen mevcut teknik seçimler
- Android istemci Kotlin + Jetpack Compose + Material 3.
- Veri erişimi Supabase/PostgREST; Ktor/Supabase client.
- Yerel kalıcılık Room ve DataStore.
- Arka plan bildirim işleri WorkManager.
- Haber feed kaynağı `mobile_news_feed_v1`.
- Benzer haber ilişkisi `cluster_id` ile kuruluyor.
- Normal haber cache'i 100 kayıtla sınırlandırılıyor ve 7 günden eski kayıtlar temizleniyor; bookmark kayıtları bu sınırdan muaf.
- Görsel bulunamazsa yerel Sirius fallback kartı kullanılıyor.
- Bildirim filtreleri kullanıcı tercihleriyle kontrol ediliyor.
- `android.disallowKotlinSourceSets=false` mevcut build düzeni için korunmalı.

## Öneri olarak kalmış mimari geliştirmeler
2026-05-20 sohbetinde asistan; çok kaynaklı olay karşılaştırması, güven skorunun matematiksel tanımı, olay timeline'ı, Paging 3/RemoteMediator, domain/use-case katmanı, realtime/delta sync, premium AI, günlük briefing, TTS, kişiselleştirilmiş bildirim sıralaması ve sunucu tarafı embedding araması önerdi. Bunlar kullanıcı tarafından bu sohbette onaylanmış kararlar veya uygulanmış işler değildir.

## Ayrım
Kullanıcı beyanındaki “mevcut” özelliklerle asistanın gelecek önerileri birbirine karıştırılmamalıdır.