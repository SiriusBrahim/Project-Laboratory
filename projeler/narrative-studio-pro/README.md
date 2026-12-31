# Narrative Studio Pro & AI Yazar Pipeline'ı

- **Tür:** Çok Ajanlı Kurgu Yazım Sistemi
- **Durum:** Aktif Geliştirme

## Özet

Psikolojik gerilim, bilimkurgu ve gizem türleri için çok aşamalı taslak ve bölüm üretim çerçevesi.

## Bilinen Detaylar ve Notlar

- Uzmanlaşmış ajan rolleri: Worldbuilder, Character Architect, Plot Auditor, Prose Stylist.
- Drive'daki `01.plan.json` / `02.plan.json` yapılandırılmış plan şemaları ve *Dünyanın Sonu / Yıldızların Laneti* bilimkurgu taslağı.

## Açık İşler ve Sonraki Adımlar

- [ ] Güncel kod/durum taraması yap ve öncelikli açık maddeleri güncelle.

## ChatGPT Görüşmelerinden Eklenen Teknik Gereksinimler

> Kaynak: Önceki ChatGPT konuşmaları. Mevcut uygulama koduyla karşılaştırılmadan tamamlanmış özellik sayılmamalıdır.

- Özel yerel masaüstü yazım uygulaması; Python + PyQt6 ve JSON tabanlı veri saklama yaklaşımı.
- Önce iskelet ve parça parça planlama; ilk adımda nihai/MVP kodunu üretmek yerine aşamalı tasarım.
- Sol tarafta fixture/iş akışı dizini, sağ tarafta seçilen fixture ayrıntı formu; uzun metin ve görünür kod blokları yerine sade sekme/kartlar. Fixture bazında güncelleme.
- Her fixture için ayrı AI sağlayıcısı seçebilme; AI önerilerinin seçilebilir alt başlıklar altında sunulması.
- JSON planları, otomatik kaydetme, geçmiş/geri alma ve JSONL geçmiş kaydı.
- `pro tavs.txt` üzerinden tanımlanan 01 Taslak–09 Validation/Hard-Gate aşamaları. `PipelineItem` için `storage_key` biçimi: `<fixture_slug>.<code_slug>.<title_slug>`.
- Ses üretim aşaması karakter çıktılarıyla **Ses Pasaportu / Voice Passport** üzerinden bağlanmalı; ses tutarlılığı için karakter başına `voice_provider_id`, `speaker/voice_id` veya seed hash, temel SSML/prosody ayarları ve ses/duygu notları saklanmalı.
- Kullanıcının istediği editoryal değerlendirme doğrudan ve eleştirel olabilir; ancak açıkça istenmedikçe metni yalnızca kısaltmak hedeflenmemelidir.
