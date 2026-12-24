# Sirius AI Haber — Mevcut Durum

**Kaynak sohbetin 2026-05-20 tarihli kullanıcı beyanına göre:** Android istemci derlemesi başarılıydı. Bu bilgi o tarihteki kullanıcı raporudur; güncel build sonucu olarak yorumlanmamalıdır.

## Bildirilen uygulama bileşenleri
- Kotlin, Jetpack Compose, Material 3, MVVM.
- Supabase/PostgREST, `mobile_news_feed_v1`, Ktor/Supabase client.
- Room cache, DataStore ayarları, WorkManager bildirim işleri.
- Sonsuz akış, kategori/kaynak filtreleri, Supabase araması + yerel semantik fallback, cluster tabanlı benzer haberler.
- Haber görselleri için doğrudan URL, metadata extraction ve yerel fallback.
- Bookmark/okundu takibi, paylaşım sayacı, tema, cache temizleme, bilgi/lisans/gizlilik ekranları.
- Sirius AI Analizi: bağlam, kaynak perspektifi, çelişki, güvenilirlik, tarihsel bağlam, dikkat notları ve tarafsız özet.
- AdMob reklam alanları ve ödüllü destek akışı.
- Billing iskeleti var; ürün ID'leri etkin değil olarak bildirildi.

## Bilinen teknik notlar (2026-05-20 beyanı)
- `android.disallowKotlinSourceSets=false` kaldırılmamalı; mevcut KSP/AGP düzeninde sorun çıkarabileceği bildirildi.
- Deneysel Gradle uyarısı, KSP/Kotlin sürüm uyumsuzluk uyarısı ve deprecated API uyarıları mevcut; kullanıcı bunların build'i bozmadığını bildirdi.

## Doğrulama sınırı
Güncel kod, Supabase şeması/Edge Functions, reklam politikası uyumu, mağaza yayını, üretim metrikleri ve bugünkü build bu arşivleme sırasında bağımsız doğrulanmadı.

## Kaynak kapsamı ve güncellik
Kaynak manifestte 2026-05-03, 2026-05-07, 2026-05-20 ve 2026-05-28 tarihli dört sohbet listelenir. Ayrıntılı sentez bu grupta yalnızca 2026-05-20 teknik durum sohbetini tam olarak işler; diğer üç sohbetin ayrıntıları manifestteki kayıtlarıyla korunur, burada yeniden doğrulanmış sayılmaz. Bu nedenle radyo özelliği ve 2026-05-07 yamasının güncel koda uygulanmış olduğu varsayılmamalıdır.

## 2026-12-24 ek kaynak durumu

- Haber toplama/işleme, clustering, kategori, son dakika ve sıfır kesintili DB/API geçişi konuları ayrıntılı plan düzeyinde ele alındı; bu tasarım kararlarının tamamının Supabase'e uygulandığına dair kaynak kanıtı yok.
- Gemini entegrasyonunda ilk model çağrıları model adı/API sürümü uyumsuzluğu ve free-tier kotası 0 nedeniyle başarısız oldu. Sonraki tekil testte HTTP 200 ve özet metni döndü; bu, üretim seviyesinde sürekli erişim kanıtı değildir.
- Clustering testlerinde bir örnek batch 10/10 yeni cluster oluşturdu; sonraki debug batch 10/10 işledi, 3 eşleşme ve 7 yeni cluster verdi. Entity extraction ve eşleşme kalitesi hâlâ iyileştirme/ölçüm gerektiriyor.
- Radyo özelliği yalnızca planlama aşamasındadır. İlk önerilen ürün modeli canlı senkron yayın değil, dinamik playlist tabanlı sesli haber akışıdır.

Bu durum kaynak sohbetlerdeki test çıktıları ve plan önerilerinin özetidir; güncel Supabase deployment'ı veya Android build'i bu arşiv işleminde doğrulanmadı.


## 2026-12-24 — Marka varlığı kaynak notu
2026-04-06 tarihli Logo değerlendirmesi sohbetinde SIRIUSAI yazılı bir logo için üç görsel iterasyon değerlendirilmiştir. Bunun Sirius AI Haber uygulamasının markası olma ihtimali vardır, ancak kaynak sohbet doğrudan uygulama bağlantısını ve onaylanmış nihai sürümü kanıtlamaz. Mevcut uygulama logosu veya mağaza varlığıyla aynı olduğu varsayılmamalıdır. Üç görsel kaynak JSON eklerinde bulunur; bu arşiv commitinde GitHub'a aktarılmamıştır.
