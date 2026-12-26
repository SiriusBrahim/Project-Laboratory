# Spotify Playlist Scraper / Bookmark ve Medya Dışa Aktarma Araçları

Spotify çalma listelerinden parça adı/sanatçı verisi çıkarmak, yer işareti oluşturmak ve dışa aktarmak için başlatılan; daha sonra tarayıcı otomasyonu ve yt-dlp tabanlı medya indirme denemelerine genişleyen araç çalışması.

## Kaynakta görülen ana aşamalar
- Spotify Web API ve Premium/Developer hesabı kısıtları üzerine tartışma.
- Public playlist embed/DOM tarama ve bookmarklet ile kaydırmalı listeleri okuma denemeleri.
- JSON/Excel dışa aktarma, duplicate/eksik kayıt ve liste sonuna kadar tarama sorunları.
- Daha sonra yt-dlp/FFmpeg ile indirme yardımcı akışı; Türkçe karakterli dosya adları, hata kaydı, mevcut dosyayı atlama ve indirme başarısı üzerinde yinelemeler.

## Belgeler
- [Mevcut durum](CURRENT_STATUS.md) · [Kararlar](DECISIONS.md) · [Sonraki adımlar](NEXT_STEPS.md)
- [Proje geçmişi](PROJECT_HISTORY.md) · [Kaynak sentezi](sources/DETAILED_SOURCE_SYNTHESIS.md)
- [Gemini + ChatGPT kaynak referansı](sources/gemini-chatgpt-export-reference.md)

**Kanıt sınırı:** Tarama/indirme sayıları sohbet içindeki kullanıcı bildirimleridir; güncel Spotify erişimi, yasal kullanım koşulları veya dosyaların doğruluğu bağımsız doğrulanmamıştır.

## Zaman çizelgesi

[Kaynaklara dayalı zaman çizelgesi ve karar takibi](TIMELINE_VE_KARARLAR.md).
