# At Yarışı Analiz Programı - Ayrıntılı Kaynak Sentezi

## Kaynak kapsamı

- Tek kaynak: `ham_sohbetler/chatgpt_2026-02-12_at-yar-s-analiz-program.md` (125 mesaj; 2026-02-12–2026-02-14).
- Ham transcript korunmuştur. Bu klasörde başka proje girdisi, çalıştırılabilir kod, CSV veya veritabanı yoktur.
- Gemini kaynağı bulunmamaktadır. Asistan mesajlarında Gemini önerilerinden söz edilmesi, Gemini sohbet kaynağı değildir.

## Sohbetten çıkan proje akışı

### Amaç ve veri kaynağı

Kullanıcı geçmiş yarışlardan öğrenerek gelecek yarış için kazanma olasılığı tahmini istemiştir. Önce Liderform sonuçları ve `bilaleren/tjk-api` GitHub projesi sorulmuş, sonra TJK resmi günlük yarış sonuçları sayfası değerlendirilmiştir. Sohbet boyunca Playwright, ağ/JSON endpoint'i, API çağrısı ve HTML tablo ayrıştırma yolları tartışılmıştır. Bunlar deneme ve öneri aşamalarını yansıtır; kalıcı nihai yöntem olarak doğrulanmamıştır.

### Veri modeli için istenen kapsam

Kullanıcı sonuç ekranındaki ADI, DERECE, FARK, GANYAN, GP, HP, TAKI, ST, JOKEY, KG, yaş/renk/cinsiyet, antrenör/sahip, G.Ç ve AGF gibi alanları istemiş; at detaylarını da eklemeyi sormuştur. Aynı tarihte birden fazla yarış yeri olabileceği için tarih → hipodrom → koşu → at yapısının hesaba katılmasını özellikle vurgulamıştır.

### Veri toplama ve kalite

Kullanıcı ilk tarama kodu ve beş paralel tarayıcıdan, ardından eksik kayıt ve alanlardan söz etmiş; JSON/API ve resmi TJK sayfası yaklaşımları değerlendirilmiştir. 2026-02-13'te kullanıcı verilerin indirildiğini söylemiş; daha sonra scraper, veri bütünlüğü ve temizlik konuları sürmüştür. Bu bildirimler, bugün klasörde var olan/verifiye edilmiş veritabanını kanıtlamaz.

### Tahmin yaklaşımı

Kullanıcı atın önceki yarışlardaki özellik ve performansının sonraki yarış analizinde korunmasını, yeni yarışlar geldikçe geçmişin genişlemesini istemiştir. Daha sonra yarıştaki diğer atlara göre performans kıyasını eklemek istemiştir. 2026-02-13 10:02'de ROI ve bahis yerine tahmin odağını açıkça tercih etmiştir. Sohbet içinde feature engineering, baseline model, leakage kontrolü ve doğrulama konuşulmuştur; ölçütler ve performans bu arşivden bağımsız doğrulanamaz.

### Son SQL yanıtı

2026-02-14 19:05 tarihli isteğe ChatGPT, yarış günü, koşu, ikramiye, at, sonuç ve bahis sonucu tablolarından oluşan ilişkisel taslak vermiş; doğrudan CSV'yi SQL'e aktarmak yerine blokları ayrıştırma önermiştir. Görüşmede CSV'nin kendisi bu arşiv klasöründe yoktur; şemanın CSV ile eşleşmesi ve uygulanması açık kalır.

## Belirsizlikler

- Nihai veri sağlayıcısı, kapsam ve kullanım koşulları.
- Gerçek veri tabanı ve kodun durumu; sohbet içi dosya adları veya araç çıktıları burada mevcut proje artefaktı değildir.
- Tahmin çıktısının her hipodrom/koşu için üretilmesi ve son bildirilen eksik tahmin probleminin çözümü.
- SQL taslağının CSV kolonlarıyla doğrulanması.
- Tek ChatGPT kaydı dışında Gemini veya sonraki bağımsız teyit bulunmadığından **AKTİF** / **SESSİZ KAYIP** durumu belirlenemez.<!-- 2026-12-26 Dokuman guncelleme kaydı -->

## Dış Kaynak Güncellemesi (2026-12-26)

- Dış kaynak dosyası sayısı: **0**.
- Kaynaklar: `sources/external_sources/` altında tutulur.
- Birebir kaynak kopyası ve SHA-256 kaydı: `sources/EXTERNAL_SOURCES.md`.
- Kaynak dosyaları ham sohbetleri değiştirmez; doğrulanmış ve eklenmiş kaynaklar harici kanıt olarak değerlendirilir.

## Güncel Harici Kaynak Durumu

- Doğrulanmış harici kaynak sayısı: 0.
- Dosya listesi ve SHA-256 değerleri: `EXTERNAL_SOURCES.md`.
- Bu kaynaklar sadece ham sohbet bağlamıyla eşleşen veya dosya adıyla doğrulanabilir örnekler olarak eklenmiştir.
