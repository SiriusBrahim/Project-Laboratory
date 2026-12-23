# Sirius AI Haber — Proje Geçmişi

## 2026-05-03 — Supabase haber toplama ve işleme planı
- Kullanıcı kod yazımı değil, önce planlama istedi.
- Supabase üzerinde modüler haber toplama Edge Functions tasarlandı; sonuç tablosunun Android uygulamasında tüketilmesi hedeflendi.
- Haber collector, processor ve sync işlevleri; raw queue, summarized_news, job queue, sync tracking ve deleted-news kayıtları gibi veri katmanları konuşuldu.
- RSS ve web discovery, normalize etme, URL bazlı idempotency, retry/backoff, AI özetleme ve önem skoru eklendi.
- Kategori yönetimi ve breaking news için breaking_until zaman damgası önerildi.
- Üç fazlı geliştirme sırasında uygulamanın çalışır kalması için API versioning, feature flags, additive changes ve Expand → Migrate → Contract yaklaşımı istendi.
- Daha sonra dual write/read, backfill, validation, canary ve çok seviyeli rollback içeren daha sıkı migration stratejisi proje kaynağına eklendi.

## 2026-05-07 — Edge Function uygulama ve şema sorunları
- Supabase Dashboard üzerinden çalışma, local Supabase kurulumuna alternatif olarak ele alındı.
- Edge Function içinde birden fazla TypeScript modülü kullanma, deploy updates sırasında types.ts gibi dosyaların kaybolması ve modül dağıtımı sorunları yaşandı.
- Kullanıcı semantik migration için başlangıç adımını netleştirdi: summarized_news tablosunda migrated_to_semantic=false olan kayıtları batch halinde çekmek; varsayılan batch size 50.
- Tek instance çalışması için process_locks tablosunda 5 dakika geçerli kilit istendi.
- Kod ve tablo şeması arasında kolon/tip uyuşmazlıkları yaşandı: importance_score kolonu yoktu; DLQ tablosunda news_id değil id UUID ve original_id UUID bulunuyordu; bigint/UUID dönüşüm hataları da görüldü.
- İlk denemelerde 500 hataları ve DLQ kayıtları oluştu. Sonraki testlerde 10 kaydın işlendiği, 0 başarısız kayıt ve 0 DLQ ile sonuç alınan testler paylaşıldı; bazı denemelerde matched/created değerleri farklıydı.

## 2026-05-20 — Android uygulamanın bildirilen teknik durumu
- Kullanıcı Kotlin/Compose istemcisinin mevcut mimarisini ve özelliklerini ayrıntılı olarak paylaştı.
- Haber akışı, offline cache, görsel fallback, marka/splash, bildirim, reklam, AI analiz kartı ve semantik arama özellikleri tanımlandı.
- Haber detayındaki Sirius AI Analizi kartının amatör göründüğü belirtilerek daha profesyonel mobil tasarım ve Kotlin kodu istendi.

## 2026-05-28 — Sirius Radio planı
- Kullanıcı uygulamaya Radyo özelliği eklemeyi düşündüğünü, henüz yalnızca iş planı yaptığını açıkça belirtti.
- Dinamik playlist API'si, ses depolama, player, arka planda çalma, reklam araya ekleme, dinlenme analitiği ve admin CMS planlandı.
- Bu konuşma planlama aşamasıdır; radyo özelliğinin uygulandığını kanıtlamaz.

## Kaynak sınırı
Bu tarihçe, kullanıcı tarafından paylaşılan mevcut mimariyi ve konuşmalardaki test raporlarını kaydeder. Canlı Supabase şeması, production function sürümü ve Play Store dağıtımı ayrıca doğrulanmalıdır.
