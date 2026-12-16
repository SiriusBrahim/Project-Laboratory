# AI Yazar Unified — PyQt6 Yazarlık Çalışma Alanı

- **Tür:** Yerel masaüstü yazarlık ve editoryal üretim uygulaması
- **Teknoloji:** Python + PyQt6
- **Durum:** İskelet-öncelikli geliştirme; mevcut tasarım kararları ve veri sözleşmeleri kayıt altında.
- **İlişkili sistem:** [AI Yazar Stüdyosu: Çift Yazar Sistemi & LiteraryOS](../ai-yazar-studyosu-cift-yazar/README.md)

## Ürün Yaklaşımı

Bu uygulama, ilk çalışan MVP'ye acele etmek yerine önce bütün sistem iskeletini, aşama sözleşmelerini, veri akışını ve doğrulama sınırlarını kurmayı hedefler. LiteraryOS/Electron uygulamasıyla aynı ürün ailesindedir ancak ayrı bir PyQt6 uygulama hattıdır; iki kod tabanı otomatik olarak birleştirilmemelidir.

## Bilinen Mimari Kararlar

- JSON/JSONL tabanlı kalıcı kayıt ve otomatik kaydetme.
- Sürüm geçmişi, geri alma (undo) ve işlem kayıtlarının izlenebilirliği.
- Fixture 01–09 arası üretim/doğrulama aşamaları; aşamalar arası açık veri sözleşmeleri.
- Her fixture/aşama için bağımsız AI sağlayıcısı seçebilme.
- Skeleton-first yaklaşımı: önce bütün ekran/servis/veri sözleşmeleri ve hata durumları, sonra aşamalı işlev uygulaması.

## TTS — Ses Pasaportu (Voice Passport)

Gelecekteki metinden sese akışında ses kimliğinin üretimler arasında kaybolmaması için her proje/sahne veya ses profiliyle birlikte aşağıdaki bilgilerin saklanması planlanır:

- `voice_provider_id`
- `speaker/voice_id` veya `seed_hash`
- SSML / prosody ayarları
- Ses seçimi ve telaffuzla ilgili `notes`

Bu kayıt, belirli bir sağlayıcıya bağımlı olmadan ses kimliğini yeniden üretilebilir veya en azından izlenebilir kılmalıdır.

## GitHub'a Hazırlık Sınırları

- Bu klasör mimari/ürün kaydıdır; yerel kaynak kodunun bu depoya aktarıldığı anlamına gelmez.
- API anahtarları, kullanıcı yazıları, kişisel proje arşivleri ve gerçek üretim çıktıları kaynak depoya eklenmemelidir.
- Kaynak kodu aktarılmadan önce `pyproject.toml` veya `requirements.txt`, uygulama giriş noktası, test komutları, örnek `.env.example` ve veri klasörü dışlama kuralları hazırlanmalıdır.
- Test fixture'ları sentetik ve kişisel veri içermeyen örneklerden oluşturulmalıdır.

## Sonraki Teknik Aşamalar

1. Yerel kaynak klasörünün dosya envanterini çıkar.
2. PyQt6 UI, domain, pipeline, provider, persistence ve validation katmanlarını ayır.
3. JSON/JSONL şemalarını sürümle ve migration kurallarını tanımla.
4. Fixture 01–09 için giriş/çıkış sözleşmeleri ve deterministik testler ekle.
5. Autosave, history ve undo davranışlarını çökme/bozuk dosya senaryolarıyla doğrula.
6. Voice Passport veri modelini TTS entegrasyonundan bağımsız biçimde hazırla.
