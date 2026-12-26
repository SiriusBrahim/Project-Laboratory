# Spotify Playlist Scraper — Zaman Çizelgesi ve Kararlar

## 2026-03-08 – 2026-03-11 — Playlist metadata ve medya işleme denemeleri
- Kaynaklar: `2026-03-08_gemini-kullanildi-uygulamalari.md`, `2026-03-08_spotify-sarki-yeni.md` (2 Gemini sohbeti, toplam 70 mesaj).
- Başlangıç kapsamı Spotify playlist metadata/bookmark ve JSON/Excel dışa aktarmaydı.
- API/Premium/Client ID tartışmalarından sonra embed/DOM/bookmarklet ve otomatik kaydırma yaklaşımları denendi.
- 7.277 şarkılık liste iddiası üzerinde tarama; kayıt sayısı farkları, boş başlık/sanatçı, duplicate ve JSON kaydetme sorunları ele alındı.
- Sonraki aşamada yt-dlp/FFmpeg ile medya indirme; Türkçe karakter, batch komutları, çalışma süresi, dosya yolları ve hata logları konuşuldu.

## Açık işler
Metadata toplama ile medya indirmeyi ayrı iş akışları olarak tanımla; güncel Spotify API/erişim koşullarını ve telif/lisans sınırlarını incele; sayım, duplicate ve export bütünlüğünü test et.

## Kanıt sınırı
Farklı sohbetlerdeki sayımlar ve başarı beyanları bağımsız dosya doğrulaması değildir.
