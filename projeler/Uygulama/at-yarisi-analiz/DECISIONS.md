# At Yarışı Analiz Programı - Kararlar

## Kullanıcının açıkça belirttiği hedef ve tercihler

- Tahmin hedefi: geçmiş verilerden öğrenerek bugünkü/gelecekteki yarışta en yüksek kazanma olasılığına sahip atı belirlemek (2026-02-12 12:37).
- Bir günün verisinin hipodrom, koşu ve at katmanlarıyla ele alınması ve aynı tarihte birden fazla hipodrom/koşu olabileceğinin hesaba katılması (2026-02-12 19:24).
- Atın önceki yarış bilgilerinin sonraki yarışlarda performans değerlendirmesine katlanarak yansıması; kullanıcı yaş, sıklet, jokey, derece, ganyan, AGF, start, fark, çıkış ve HP gibi alanları örnekledi (2026-02-13 08:25–08:50).
- Yarış içindeki diğer atlara göre değerlendirme, önceki tamamlanan işlerden sonra ayrı katman olarak eklenmek üzere konuşuldu (2026-02-13 09:20–09:39).
- Kullanıcı ROI/bahis optimizasyonu değil, tahmin odaklı sistem istedi (2026-02-13 10:02).
- Yeni kayıtlar geldiğinde tüm veriyi yeniden kurmak yerine son iki günden başlayarak güncelleme isteği (2026-02-13 20:21).
- Son SQL yanıtında ChatGPT `race_days`, `races`, `race_purses`, `horses`, `race_results` ve `betting_results` tablolarını önerdi; bu, asistan önerisidir, uygulanmış şema kararı değildir.

## Değişen / açık kalan tercihler

- Veri kaynağı arayışı Liderform ve üçüncü taraf TJK API'sinden TJK resmi sonuç sayfasına yönelmiştir. Son seçim ve veri erişim koşulları doğrulanmış değildir.
- İlk hedef son 20 gün iken daha sonra 200 gün, 2024–2026 geçmişi ve başka tarih aralıkları konuşulmuştur. Nihai tarih kapsamı **Belirtilmemiş / Açık soru**.
- İlk aşamadaki indirme/scraper/model çalışmaları konuşmada raporlanır; mevcut kod/depo kanıtı değildir.

## Gemini / çapraz teyit

Bu klasörde tek ChatGPT sohbeti vardır; Gemini kaynağı veya bağımsız teyit yoktur.

## Birleşik Sohbet Analizi (ChatGPT Eklendi)

- Ham sohbet kaynakları: Gemini `0`, ChatGPT `1`.
- Güncel karar ve özelliklerin kanıtı: `TIMELINE_VE_KARARLAR.md`.
- Bu bölüm, ham sohbet metninin tarihli ve dosya seviyesindeki kanıtına dayanır; bu dosya tek başına yeni bilgi üretmez.
- Belirtilmemiş mimari, içerik veya yol haritası maddeleri uydurulmamalıdır.<!-- 2026-12-26 Dokuman guncelleme kaydı -->

## Dış Kaynak Güncellemesi (2026-12-26)

- Dış kaynak dosyası sayısı: **0**.
- Kaynaklar: `sources/external_sources/` altında tutulur.
- Birebir kaynak kopyası ve SHA-256 kaydı: `sources/EXTERNAL_SOURCES.md`.
- Kaynak dosyaları ham sohbetleri değiştirmez; doğrulanmış ve eklenmiş kaynaklar harici kanıt olarak değerlendirilir.
