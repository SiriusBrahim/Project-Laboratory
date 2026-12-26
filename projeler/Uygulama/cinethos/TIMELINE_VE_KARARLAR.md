# Cinethos (CineTrack) — Birleşik Zaman Çizelgesi ve Karar Takibi

## Zaman çizelgesi

| Tarih | Kaynak | Sohbet referansı | Somut konu / çalışma |
|---|---|---|---|
| 2025-10-30 | ChatGPT / Gemini | `chatgpt_2025-10-30_uygulama-gelistirme-s-ralamas.md`, `2025-10-30_film-temel-dizi.md` | Film/dizi takip uygulaması; katalog alanları, watchlist/watched akışı, profil top-10 ve izleme istatistikleri. |
| 2026-04-09 | Gemini | `2026-04-09_kullanici-link-uygulama.md` | İzlenen, izlenecek, izleniyor ve yarım bırakıldı durumlarıyla mobil film/dizi uygulaması kapsamı. |
| 2026-10-18–21 | Gemini | `2026-10-18_film-ekle-arama.md`, `2026-10-18_film-dizi-takip.md`, `2026-10-18_kullanici-html-cinetrack.md`, `2026-10-21_veri-cinetrack-film.md` | HTML görünüm prototipi, uygulama incelemesi ve film/dizi verisinin eklenmesi. |
| 2026-10-25–27 | ChatGPT | `chatgpt_2026-10-25_kisisel-oneri-algoritmas-1.md`, `chatgpt_2026-10-27_kisisel-oneri-algoritmas-2.md` | Kişisel öneri algoritması, iki yönlü veri senkronizasyonu, veri deposu ve IMDb için izinli/lisanslı erişim gereksinimi. |
| 2026-11-01 | ChatGPT / Gemini | `chatgpt_2026-11-01_zevk-profili-tasar-m.md`, `2026-11-01_cinetrack-zevk-profili.md`, `2026-11-01_kullanici-veri-kanit.md` | Advanced zevk profili, hybrid kontrol/kapsam, izleme geçmişinden otomatik profil ve metriklerin hangi içeriklerden etkilendiğinin kanıtlanması. |
| 2026-11-03–06 | Gemini | `2026-11-03_color-font-border.md`, `2026-11-03_kesfet-eklendi-ozel.md`, `2026-11-06_text-yeni-react.md` | HTML/CSS/JS arayüzü, keşfet alanı ve içerik eklendikçe zevk profilinin gereksiz yeniden hesaplama olmadan güncel tutulması. |
| 2026-11-04 | ChatGPT | `chatgpt_2026-11-04_gorsel-tasar-m-iyilestirme.md` | Görsel düzenleme kapsamı ve uzun izleme listelerinin avatar/profil alanında erişilebilirliği. |
| 2026-11-08–14 | ChatGPT / Gemini | `chatgpt_2026-11-08_uygulama-inceleme-raporu.md`, `chatgpt_2026-11-14_proje-denetimi.md`, `2026-11-14_const-number-this.md` | Teknik/UX denetimleri, öneri motoru, offline kurtarma, veri bütünlüğü, güvenlik ve açık işlerin yeniden planlanması. |
| 2026-11-22 | Gemini | `2026-11-22_asama-dogrudan-veri.md`, `2026-11-22_const-math-kule.md` | Geliştirme planı ve izlenen posterlerle Babil Kulesi benzeri görsel keşif fikri. |
| 2026-12-04–09 | Gemini | `2026-12-04_android-native-html.md`, `2026-12-09_android-test-native.md`, `2026-12-09_yedek-yeni-uygulamanin.md` | Android Native/HTML parity ve bağımsız kalite denetimi; yedek dosya farklarının incelenmesi. |
| 2026-12-12 | Gemini | `2026-12-12_cinethos-ekrani-konsepti.md`, `2026-12-12_cinethos-ekrani-konsepti_02.md`, `2026-12-12_modifier-color-import.md` | Marka stili/renk paleti ve alt navigasyon görsel düzeni. |
| 2026-12-14 | ChatGPT | `chatgpt_2026-12-14_android-native-2.md` | TMDB proxy, API secret ayrımı ve uygulamaya bağlamadan bağımsız proxy kurulumu; sonraki build hatası bildirimi. |
| 2026-12-15 | ChatGPT | `chatgpt_2026-12-15_tasar-m-onerileri-2.md` | Profil istatistiklerinin düzenlenmesi; grafiklerin gerçek veri maksimumuna göre ölçeklenmesi. |
| 2026-12-21 | ChatGPT | `chatgpt_2026-12-21_dallar-birlestirme.md` | Android geliştirme dallarının konsolidasyonu; silme öncesi güvenli aktarım/doğrulama isteği. |

## Kullanıcı kararları ve ürün ilkeleri

- Film/dizi kapsamı hybrid; “Sana Özel” film önerileri film-only sert filtresiyle korunmalıdır.
- Advanced zevk profili, izleme geçmişinden otomatik oluşmalı ve her metrik hangi izlenen/listelenen öğelerden etkilendiğini gösterebilmelidir.
- IMDb verisi için izinli API/lisanslı erişim tercih edilir; ücretsiz anahtar bulunmaması izinsiz scraping izni değildir.
- Görsel tasarım talebi yalnızca UI kapsamındaysa veri/hafıza davranışı değiştirilmemelidir.
- Web/TypeScript ve Android Native hatları ayrı bağlamlardır; parity ve proxy durumu ayrı doğrulanmalıdır.

## Ayrı tutulması gereken kaynak

2026-12-01 tarihli `2026-12-01_rgba-width-font.md` içinde geçen EKOK sorusu proje kronolojisine dahil edilmemiştir; konu dışı tekil içeriktir. 2026-12-12 marka/işletme stili sohbetleri Cinethos arayüz bağlamında gruplansa da bağımsız marka teslimatı kanıtı değildir.

## Eksik kanıtlar

Repo, dataset, workflow logları, tasarım ekleri ve proxy endpoint içeriklerinin bir bölümü ZIP'te yoktur. Sohbetlerde raporlanan build/denetim sonuçları bu belgeyle yeniden çalıştırılmış sayılmaz. Güncel repo/build/TMDB canlı veri durumu ayrıca doğrulanmalıdır.

## Kaynak sınırı

Sohbet dosya adları ZIP içindeki kaynak kayıtlarına referanstır. Ham sohbet transkriptleri, kod arşivleri, CI logları ve ekler GitHub'a yüklenmemiştir.
