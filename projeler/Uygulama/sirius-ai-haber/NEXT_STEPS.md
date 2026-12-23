# Sirius AI Haber — Sonraki Adımlar

1. Güncel GitHub branch ve Android build'i doğrula; 2026-05-20 tarihli başarılı build beyanını güncel durumdan ayır.
2. Supabase schema, `mobile_news_feed_v1`, Edge Functions, veri ingestion/processing ve Android entegrasyonunu birlikte denetle.
3. Room cache politikası, bookmark istisnası, offline davranış ve bildirim zamanlamasını test et.
4. Native reklam yoğunluğu/yerleşimini Google Play ve AdMob politika gereksinimleriyle kontrol et.
5. KSP/Kotlin/AGP sürüm kombinasyonunu ve `android.disallowKotlinSourceSets=false` gereksinimini doğrula.
6. Öneriler arasından bir sonraki geliştirme işini seçmeden önce maliyet, veri doğruluğu ve kullanıcı değerini ölç.

## Teknik doğrulama ayrıntıları

7. Feed, arama, detay ve cluster ilişkileri için Supabase yanıt sözleşmelerini ve boş/hatalı veri davranışını doğrula.
8. AI analizindeki güvenilirlik/çelişki ifadelerinin kaynak gösterimi ve açıklanabilirlik ölçütlerini tanımla; yerel sezgisel sinyalleri doğrulanmış olgusal güven skoru gibi sunma.
9. Bildirim, reklam ve analiz telemetrisinde izin, veri minimizasyonu ve kullanıcı tercihleriyle uyumu denetle.
10. Radyo planı ile 2026-05-07 yamasını ilgili kaynak sohbetleri açılarak incele; uygulanma durumunu koddan doğrulamadan tamamlandı olarak işaretleme.

## 2026-12-24 ek doğrulama ve plan işleri

1. Supabase Edge Function deployment'larını, secret adlarını ve aktif Gemini model/API sürümünü güncel ortamda doğrula; tek HTTP 200 testi sürekli kota/erişim garantisi değildir.
2. Mistral processor ve ayrı Gemini summarizer akışlarında idempotency, retry, DLQ, quota/backoff ve summary tablosuna yazma davranışını gerçek test verisiyle doğrula.
3. Clustering için precision/recall örnek seti oluştur; yanlış merge ve yanlış split oranlarını ölçmeden threshold düşürme.
4. Türkçe entity normalizasyonunda suffix, stop-word ve alias sözlüklerini test et; özellikle ülke/kişi adlarının yanlış kırpılmadığını doğrula.
5. Planlanan zero-downtime geçiş için migration sırasını, v1/v2 sözleşmelerini, feature flag ve dual-write doğrulama/rollback ölçütlerini yazılı hale getir.
6. Radyo geliştirmesine başlamadan önce dinamik sesli akış ile canlı senkron radyo ayrımını kesinleştir; telif/lisans, TTS, storage/CDN, background playback ve reklam ölçüm kararlarını ver.
7. Radyo için ilk MVP'de tek cihaz playlist modeli seçilirse bunun canlı radyo olmadığı UI ve ürün tanımında açık olmalı.
