# Spotify Playlist Scraper — Mevcut Durum

## Kaynakta raporlananlar
- İlk hedef, Spotify playlist linkinden şarkı/sanatçı/album verilerini çekip yer işareti listesi oluşturmak ve JSON/Excel dışa aktarmaktı.
- API/Premium gereksinimi itirazından sonra embed sayfası ve tarayıcı DOM/bookmarklet üzerinden kaydırmalı liste tarama denendi.
- Kullanıcı 7.277 parçalık listede çeşitli denemelerde 26, 35, 0 veya 6.654 gibi farklı sonuçlar bildirdi; otomatik kaydırma, DOM yükleme, duplicate/JSON kayıt ve metadata boş gelmesi sorunları tekrarlandı.
- Sonraki aşamada yt-dlp/FFmpeg ile playlist'ten medya indirme yardımcı akışına geçildi. Kullanıcı bazı denemelerde 13, 124 ve 1.309 şarkı indirildiğini bildirdi; Türkçe karakter, batch komut satırı kaçışları, path ve eksik indirme nedenlerini loglama sorunları sürdü.

## Açık / doğrulanmamış noktalar
- Spotify API/embed/DOM erişiminin güncel davranışı ve kullanım şartları doğrulanmadı.
- 7.277/6.654/1.309 sayıları kullanıcı raporudur; arşivde gerçek dosya listesi veya checksum yoktur.
- Playlist bookmark uygulaması ile yt-dlp indirme aracı aynı ürün kapsamı olarak kesinleşmemiştir; iki ayrı iş akışı gibi ele alınmalıdır.
- İndirilen medya dosyaları bu arşivde bulunmaz.
