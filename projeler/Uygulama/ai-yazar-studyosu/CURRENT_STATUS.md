# AI Yazar Stüdyosu — Mevcut Durum

## Ürün durumu
- Ürün vizyonu ve fikstür/pipeline gereksinimleri ayrıntılı olarak tanımlanmıştır.
- Kaynak export'ta birden fazla HTML/React prototipi, Electron/Node masaüstü iskeleti ve Kotlin Android port talebi vardır.
- 2026-06-08 itibarıyla kullanıcı önce tüm sistemi değil, iskeleti parça parça şekillendirmek istedi.
- Kaynak export, tüm fikstürlerin çalışan ve bütünleşik bir uygulamada tamamlandığını kanıtlamaz.

## Güncel çalışma bağlamı
ChatGPT'nin mevcut proje bağlamında uygulama ai-yazar-unified adıyla yerel PyQt6 projesi olarak tanımlanmıştır; JSON/JSONL tabanlı kayıt, autosave, geçmiş/undo ve fixture-first iskelet yaklaşımı öne çıkar. Bu bilgi kaynak export'un Electron/Node prototipinden ayrıdır ve güncel depo/çalışma ağacı incelenerek doğrulanmalıdır.

## Güvenlik notu
2026-06-04 kaynak konuşmasında paylaşılan prototip HTML/JS kodunda Mistral API anahtarı sabit metin olarak yer alıyordu. Anahtarın halen geçerli olup olmadığı bilinmiyor. Geçerliyse iptal edilip yenilenmeli; anahtarlar kaynak koduna veya proje arşivine yazılmamalı, yerel secret/env yapılandırmasında tutulmalıdır.

## Doğrulanmamış noktalar
- Güncel PyQt6 çalışma ağacının tam fixture listesi ve her fixture'ın uygulama durumu.
- JSON/JSONL şemasının güncel sürümü ve migration davranışı.
- AI sağlayıcılarının gerçek API erişimi, kota ve fallback akışları.
- Autosave, undo/redo, revision-output ilişkilerinin test kapsamı.
- TTS modülünün ve Voice Passport kaydının uygulanma durumu.

## Proje sürekliliği notu — Voice Passport

Proje bağlamında kullanıcı tarafından korunması istenen TTS ses sürekliliği gereksinimi: karakter/ses çıktılarında sağlayıcı ve ses kimliği kaybolmamalı. Planlanan Voice Passport alanları `voice_provider_id`, `voice_id` veya seed hash'i ve SSML/prosody yapılandırmasını kapsar. Bu gereksinimin uygulandığına dair mevcut export kaynaklarında veya bu arşiv denetiminde kod kanıtı yoktur; uygulanmamış/ doğrulanmamış gereksinim olarak tutulmalıdır.
