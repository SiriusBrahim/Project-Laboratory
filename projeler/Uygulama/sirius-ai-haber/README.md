# Sirius AI Haber

Kotlin + Jetpack Compose tabanlı Android haber uygulaması. Kaynak sohbetlerde bildirilen mimari; Supabase/PostgREST, Ktor/Supabase client, Room offline cache, DataStore, WorkManager, semantik arama, cluster tabanlı benzer haberler, Sirius AI Analizi, AdMob ve marka varlıklarını kapsar.

## 2026-05-20 bildirilen Android istemci durumu
- Material 3, MVVM ağırlıklı yapı.
- Supabase `mobile_news_feed_v1` akışı; sonsuz kaydırma; kategori/kaynak filtreleri; ID ile detay yükleme; `cluster_id` ile benzer haberler.
- Room `cached_articles`: normal haberlerde en fazla 100 kayıt ve 7 günden eski kayıtların temizliği; bookmark kayıtları bu sınırdan muaf.
- Görsel URL'si yoksa Open Graph/Twitter metadata'sından görsel bulma; bulunamazsa yerel Sirius fallback kartı.
- WorkManager bildirimleri; kullanıcı ayarlarına göre zaman, kaynak ve kategori filtresi; Room bildirim geçmişi ve okunmamış sayaç.
- AdMob alt banner, ana sayfada her 5 haberde bir native slot ve detayda dört native slot; slot cache davranışı bildirildi.
- Google Play Billing altyapı iskeleti var; ürün ID'leri etkin değil.
- Yerel Sirius AI Analizi ve aramada semantik genişletme; bu sohbette ücretli harici AI çağrısı yapılmadığı bildirildi.

## Daha önceki kaynaklar
2026-05-03 plan/öneriler, 2026-05-07 yama kodu, 2026-05-28 radyo özelliği planı ve 2026-05-20 teknik durum sohbetleri kaynak indeksinde listelenir.

## Kaynaklar
- [Kaynak indeksi](sources/chatgpt-export-source-index.md)
- [Ayrıntılı kaynak sentezi](sources/DETAILED_SOURCE_SYNTHESIS.md)
- [Birleşik zaman çizelgesi ve karar takibi](TIMELINE_VE_KARARLAR.md)
- [Proje geçmişi](PROJECT_HISTORY.md) · [Mevcut durum](CURRENT_STATUS.md) · [Kararlar](DECISIONS.md) · [Sonraki adımlar](NEXT_STEPS.md)

Bu özellik ve durumlar kullanıcı tarafından sohbet içinde bildirilen bilgilerdir; burada güncel repository/build doğrulaması yapılmamıştır.

## Birleşik Gemini + ChatGPT dışa aktarımı
- Kaynak sohbet: **15** (Gemini 10, ChatGPT 5); toplam **506 mesaj**.
- Kaynak kronolojisi ve ek kapsam: [Gemini + ChatGPT kaynak referansı](sources/gemini-chatgpt-export-reference.md).
- Gemini kayıtları RSS, Supabase veri/işleme akışı, clustering ve veritabanı operasyonlarını; ChatGPT kayıtları plan, yama, logo, Android durum ve radyo fikrini kapsar.
