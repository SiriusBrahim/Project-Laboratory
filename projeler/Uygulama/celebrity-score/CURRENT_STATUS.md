# Celebrity Score / Public Pulse — Mevcut Durum

## Ham sohbetlerden görülen durum

- **2026-08-10:** Kullanıcı bir telefon seçilince benzer özellikli telefonları sıralayıp daha ucuz alternatif göstermeyi amaçlayan ayrı bir web/uygulama fikri sundu. Sonraki ünlü skor fikriyle bağlantı belirtilmedi.
- **2026-10-11:** Kullanıcı ünlülerin sevilirliği/popülerliğini puanlama fikrini sundu. Sonraki kullanıcı taslağı çok boyutlu skorlar, oylar, veri kaynakları, etik/hukuk ve aşamalı kapsam içeriyor. ChatGPT; %95 ağırlık toplamını ve tartışmalılığı cezaya dönüştürme yaklaşımını tutarsız bulup MVP'de genel bileşik puan yerine ayrı göstergeler önerdi. Bu öneri için kullanıcı onayı görünmüyor.
- **2026-10-17–19:** Aynı ham dosyada PublicPulse kod inceleme/iyileştirme notlarıyla birlikte CineTrack film-dizi katalog, kişisel izleme, proxy, öneri ve profil senkronizasyonu üzerine ayrı bir iş akışı da var. Projeler arası bağ belirsiz.
- 2026-10-18 arşivli kod inceleme metni, o tarihte bakılan bir PublicPulse kopyasında örnek profil/kullanıcı oylarının yerelde tutulduğunu ve Wikipedia ölçümlerinin sınırlı/periodik olduğunu rapor eder; bu güncel kod doğrulaması değildir.

## Bilinmeyenler

Ünlü puanlama için nihai formül, veri erişim koşulları, hukuk incelemesi ve lansman durumu karara bağlanmış görünmüyor. İncelenen kod deposunun mevcut hali, arşivdeki patch önerilerinin uygulanıp uygulanmadığı ve test/build sonucu doğrulanmamıştır. CineTrack'in aynı proje olup olmadığı da açık değildir.

## Birleşik Sohbet Analizi (ChatGPT Eklendi)

- Doğrudan ham sohbet kaynakları: Gemini `2`, ChatGPT `1` (toplam 3 sohbet).
- Güncel karar ve özelliklerin kanıtı: `TIMELINE_VE_KARARLAR.md`.
- Bu bölüm, ham sohbet metninin tarihli ve dosya seviyesindeki kanıtına dayanır; bu dosya tek başına yeni bilgi üretmez.
- Belirtilmemiş mimari, içerik veya yol haritası maddeleri uydurulmamalıdır.<!-- 2026-12-26 Dokuman guncelleme kaydı -->

## Dış Kaynak Güncellemesi (2026-12-26)

- Dış kaynak dosyası sayısı: **0**.
- Kaynaklar: `sources/external_sources/` altında tutulur.
- Birebir kaynak kopyası ve SHA-256 kaydı: `sources/EXTERNAL_SOURCES.md`.
- Kaynak dosyaları ham sohbetleri değiştirmez; doğrulanmış ve eklenmiş kaynaklar harici kanıt olarak değerlendirilir.

## 2026-12-29 kaynak ve kapsam düzeltmesi

Telefon karşılaştırma sohbeti bu projenin parçası değildir; ayrı telefon-karsilastirma-uygulamasi klasörüne eşlenir. Celebrity Score'un kaynak kümesi 2 Gemini + 1 ChatGPT sohbetidir. ChatGPT kaydı conversations-001.json içinde 6acbbb95-9b38-83eb-96d1-5cc33cb14d2e kimliğiyle doğrulandı (8 mesaj düğümü: 2 kullanıcı, 6 asistan). 17.10.2026 Gemini sohbeti PublicPulse ve CineTrack konularını birlikte içerir; CineTrack'in aynı ürün olduğu doğrulanmamıştır. Nihai puan formülü/MVP kararı seçilmemiştir.
