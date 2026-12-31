# Sirius AI Haber

- **Tür:** Web Servisi & Otomasyon Arka Ucu (Cloudflare Workers, D1)
- **Durum:** Kurulu / Yayında

## Özet

Otomatik haber toplama, kümeleme, çoklu LLM özetleme ve canlı radyo çalma listesi arka ucu.

## Bilinen Detaylar ve Notlar

- Çoklu LLM özetleme ve hikaye kümeleme (story clustering) boru hattı.
- Canlı dinamik sesli haber akışı / radyo çalma listesi ve dinamik reklam entegrasyonu.
- Altyapı Supabase'den Cloudflare Workers + Cloudflare D1 mimarisine taşındı.

## Açık İşler ve Sonraki Adımlar

- [ ] Güncel kod/durum taraması yap ve öncelikli açık maddeleri güncelle.


## İlişkili Alt Proje

- [Dinamik Radyo ve Sesli Yayın Modülü](./RADYO_OZELLIGI.md): haber kümeleme, editoryal sentez, TTS segmentleri, playlist, arka plan oynatma ve reklam akışı için ayrıntılı ürün/teknik plan.

## Archive v2 kaynak kaydı

Sirius AI Haber'in 14 sohbet / 500 mesajlık tarihsel ürün geçmişi ve kod/TXT kaynak snapshot'ları [`sources/`](./sources/) altında; tarihsel kaynak indeksi [`sources/ARCHIVE_README.md`](./sources/ARCHIVE_README.md) dosyasında korunur.

Public arşiv aktarım sınırı: 40 harici kaynak metadata kaydından 19 kod/TXT dosyası kopyalanmıştır; 18 ham haber CSV'si tam haber metinleri ve bazı haber kaynağı e-posta adresleri içerdiğinden public `main` dalına alınmamış, üç ZIP de mevcut yan dal Git ağacında bulunmadığından kopyalanmamıştır. Ayrıntı ve hash bilgileri arşiv manifestindedir.
