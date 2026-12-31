# AI Yazar Stüdyosu: Çift Yazar Sistemi & Literary OS

- **Durum:** Aktif / Geliştirme ve Mimari Evrimi
- **Kaynak Sohbetler:** `proje - ai yazar studio 1`, `proje - ai yazar studio 2`, `proje - AI Yazar Stüdyosu: Çift Yazar Sis...`
- **İlişkili Proje:** `projeler/uygulamalar/narrative-studio-pro/`
- **Google Drive Kaynakları:**
  - [LiteraryOS Klasörü](https://drive.google.com/drive/folders/1rmQb0nMjlk1jrdog8mtqaKIC1sFDdkT_)
  - [LITERARY OS SINGULARITY MASTER v13](https://docs.google.com/document/d/1lbbMfKhbKukunEFDvU28bECzmLqiZl10OOif2l_HJ6E/edit?usp=drivesdk&ouid=112994991724438787769)
  - [literary os (v6.2 React Prototipi)](https://docs.google.com/document/d/1Jv6qcmaU4R1xkTAkZ2Pylf8fLn78svN-hljoGukwHBU/edit?usp=drivesdk&ouid=112994991724438787769)

## Sistem Mimarisi
- **12 Aşamalı (Fixture 01–12) Üretim Hattı:** Hikâye DNA'sı, Karakter Sözleşmeleri, Evren Kuralları, Olay Örgüsü Mimarisi, Sahne Planlama, Çoklu Taslak Üretimi, Dinamik Yeniden Planlama ve Editoryal Tutarlılık Denetimi.
- **Çift Yazar Sistemi (Double Writer):** Yaratıcı taslak üretimini üstlenen yazar personası ile mantık, tempo, alt metin ve gerilim dengesini denetleyen editör personasının eşzamanlı ve proaktif iş birliği.
- **Çoklu Yapay Zekâ ve Yedekleme (Fallback):** Her aşama için bağımsız model seçimi (Gemini, Claude, Mistral, Qwen, yerel modeller) ve kota/API hatalarında otomatik yedek modele geçiş.
- **Veri Bütünlüğü:** Ana olay örgüsü planı ile üretilen taslakların katı izolasyonu, çift katmanlı geçmiş takibi ve spoiler/çelişki önleme duvarı (Plot Firewall).


## Güncel Uygulama Hatları — 16 Aralık 2026

Bu ürün ailesinde iki ayrı uygulama hattı birbirinden ayrılır:

1. **LiteraryOS:** Mevcut Electron/React masaüstü uygulaması; kaynak deposu [SiriusBrahim/literaryos](https://github.com/SiriusBrahim/literaryos). Bu depo kendi kurulum ve çalışma talimatlarını içerir.
2. **AI Yazar Unified:** Python + PyQt6 tabanlı yerel uygulama; ayrıntılı kayıt [ai-yazar-unified/README.md](../ai-yazar-unified/README.md) altında tutulur. Skeleton-first mimari, JSON/JSONL autosave, history/undo, fixture 01–09 ve fixture başına sağlayıcı seçimi hedeflenir.

Bu iki uygulama hattının veri şemaları, sağlayıcı adaptörleri ve UI katmanları ayrı tutulmalıdır. Kod aktarımı veya birleştirme kararı verilmeden önce ortak domain sözleşmesi ayrıca tanımlanmalıdır.

### TTS Ses Pasaportu

TTS aşaması için gelecekteki ses kimliği sözleşmesi:
- `voice_provider_id`
- `speaker/voice_id` veya `seed_hash`
- SSML / prosody ayarları
- `notes`

Bu alanlar planlanan veri sözleşmesidir; mevcut LiteraryOS sürümünde çalışır TTS entegrasyonu olduğu anlamına gelmez.

## Archive v2 kaynak kaydı

Önceki birleşik AI Yazar Stüdyosu kaynak grubu ve dış dosyaları [`sources/`](./sources/) altında, tarihsel kaynak indeksi [`sources/ARCHIVE_README.md`](./sources/ARCHIVE_README.md) dosyasında korunur. Bu kaynak paketi Dilekçe Stüdyosu, kodlama tarayıcısı ve yerel AI araştırmaları gibi yeniden ayrıştırılmış bağlamlar da içerir; güncel LiteraryOS / AI Yazar Unified kapsamının yerine geçmez.
