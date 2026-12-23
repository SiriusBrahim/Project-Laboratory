# AI Yazar Stüdyosu — Sonraki Adımlar

## 1. Güncel kaynak ağacını sabitle
- ai-yazar-unified deposunun güncel ana dalını, teknoloji yığınını ve giriş noktalarını doğrula.
- Eski HTML/React/Electron/Kotlin prototiplerini güncel PyQt6 çalışma ağacından ayır; yalnızca seçilen özellikleri taşı.
- Kodda gömülü API anahtarlarını tara; geçerli olabilecek anahtarları iptal/yenile.

## 2. Veri modelini ve iskeleti doğrula
- Proje, fixture, plan, subplan, revision, output, provider config ve history varlıklarının şemasını netleştir.
- JSON/JSONL autosave, atomik yazma, undo/redo ve crash recovery testlerini tanımla.
- 01 Taslak, 02 Proje DNA, 03 Karakterler, 04 Dünya/Mekân için mevcut iskeleti doğrula; 05–09 fixture adlarını tahmin etmeden kaynak dosyadan tamamla.

## 3. Pipeline
- Her fixture için input → plan → generation → revision(s) → output(s) akışını kur.
- Alt plan-output eşleştirmesi ve ana plan seçimini kalıcılaştır.
- Sonraki fixture'a tekil/toplu aktarım ve manuel refresh davranışını test et.
- Kullanıcının seçmediği AI önerilerini otomatik olarak kanonik proje verisine yazma.

## 4. AI yönlendirme
- Sağlayıcı/model ayarlarını fixture bazında tanımla.
- Hızlı görevler ve uzun metin görevleri için farklı yönlendirme politikaları kur.
- Timeout, rate-limit, kota, retry, fallback ve sağlayıcı hata raporlamasını test et.

## 5. TTS ve yayınlanabilir çıktı
- Voice Passport veri sözleşmesini tasarla; TTS entegrasyonunu kullanıcı istediği son aşamaya bırak.
- Dışa aktarma, belge sürümü ve yayın öncesi doğrulama akışını ayrıca tanımla.

## Kabul ölçütü
Her fixture için veri kaybı olmadan autosave/undo, tekrarlanabilir AI üretimi, plan-output eşleştirmesi ve kontrollü aktarım kanıtlanmadan fixture tamamlandı sayılmamalıdır.

## Voice Passport — ek gereksinim

- Karakter/ses fikstürü ve üretilen ses çıktısı arasında kalıcı Voice Passport bağlantısı kur.
- En az `voice_provider_id`, `voice_id` veya seed hash'i ve SSML/prosody ayarlarını sürümlü metadata olarak sakla.
- Aynı karakter yeniden seslendirildiğinde aynı ses kimliği ve prosody konfigürasyonunun kullanılmasını test et.
- Sağlayıcı veya model değiştiğinde eski ses pasaportunu sessizce ezme; yeni sürüm oluştur ve değişikliği görünür kıl.
- Bu alanların UI, JSON/JSONL şeması ve export/import akışındaki uygulanma durumu henüz doğrulanmadı.
