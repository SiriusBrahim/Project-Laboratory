# Sirius AI Haber — Sonraki Adımlar

## Öncelik 1 — Supabase şema ve Edge Function bütünlüğü
1. Dashboard'dan gerçek tablo şemalarını yeniden çıkar; kodun beklediği kolon adları/tipleriyle birebir karşılaştır.
2. importance_score ve DLQ alanları için migration yazmadan önce mevcut kolonları doğrula; UUID alanlarını bigint'e dönüştürmeye çalışma.
3. Edge Function modüllerinin deploy paketine dahil edildiğini doğrula; import edilen dosyaları deploy sonrası smoke test et.
4. process_locks için atomik acquire, expiry, renewal ve release testleri yaz.
5. Batch 50 işleyicide idempotency, retry, DLQ ve kaldığı yerden devam testlerini yap.

## Öncelik 2 — Zero-downtime geçiş disiplini
1. Migration state machine ve sürüm kayıtlarını gerçek DB şemasıyla eşleştir.
2. Expand/dual-write/backfill/validate/dual-read/canary/switch-over/contract aşamalarını ayrı deploy ve kabul ölçütleriyle uygula.
3. Eski API sürümünü Android istemci geçişi tamamlanana kadar kapatma.
4. Her fazda rollback ve metrik/uyarı panosu bulundur.

## Öncelik 3 — Android haber deneyimi
1. Sirius AI Analizi kartının güncel Compose ekranını incele; başlık hiyerarşisi, güvenilirlik/çelişki ayrımı, kaynak atfı ve okunabilirliği iyileştir.
2. Offline cache sınırları, bookmark istisnası, bildirim filtreleri ve semantik arama için regresyon testleri ekle.
3. Reklam yerleşimlerinin haber okuma akışını bozmadığını ve slotların gereksiz yeniden yüklenmediğini doğrula.

## Öncelik 4 — Radyo planını ayrı faza al
1. Önce içerik veri modeli, depolama ve playlist API'si.
2. Sonra player ve background playback.
3. En son reklam araya ekleme, dinleme analitiği ve CMS.
4. Telif/lisans koşulları doğrulanmadan müzik içeriği yayınlama.

## Kabul ölçütü
Her DB/API fazı, mevcut Android sürümünü bozmadan paralel çalıştığı, veri tutarlılığı doğrulandığı ve rollback denenmiş olduğu kanıtlanmadan tamamlanmış sayılmamalıdır.
