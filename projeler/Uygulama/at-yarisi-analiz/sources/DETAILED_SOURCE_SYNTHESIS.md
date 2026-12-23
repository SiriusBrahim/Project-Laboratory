# Ayrıntılı Kaynak Sentezi — At Yarışı Analiz Programı

## Kaynak künyesi
- Tarih: 2026-02-12
- Kaynak: `conversations-000.json`
- Mesaj: 122
- conversation_id:
  - `698dc8e8-feb4-832f-ae94-5cf4ac78425c`

## Ürün hedefi ve kronoloji
12 Şubat 2026'da 20 günlük geçmişle başlayan hedef 200 güne genişledi. Liderform JS sayfasında Playwright ve beş paralel browser denendi; network interception ile Next.js JSON endpoint'i keşfedildi. Sonuç ayrıntılarının ayrı servis ve auth gerektirdiği görüldü. Token manager, same-origin çağrı, JSON scraper, günlük artımlı güncelleme, veri temizleme, rolling features, race-relative features ve prediction pipeline geliştirildi. Kullanıcı son olarak CSV'ye göre SQL şeması istedi.

## Teknik / tasarım sentezi
## Teknik keşif
Liderform /sonuclar sayfası dinamik JavaScript içerir. İlk Playwright yaklaşımından sonra Network Inspector ile Next.js buildId ve JSON endpoint'i bulundu. Yarış metadata'sı ile sonuç/at detayları farklı servis çağrılarındadır. Sonuç servisi 401 verdi; browser session cookie, XSRF ve Bearer token ilişkisi incelendi. Statik token yaklaşımı reddedildi; çalışma anında token yakalama/yenileme veya aynı-origin browser context kullanımı araştırıldı. Kullanılan/önerilen araçlar: network_inspector.py, critical_test.py, auth_inspector.py, token_manager.py, json_scraper.py, verify_data.py, inspect_raw_json.py, horse_details_scraper.py, test_same_origin_api.py, production_horse_scraper.py, daily_scraper.py, clean_dataset.py, feature_engineering_clean.py, add_race_relative_features.py, advanced_validation.py ve predict_next_race.py.

## Veri modeli ve kalite
Yarış listesi tek başına yeterli değil; koşu başına at kayıtları ve sonuç ayrıntıları gerekir. Alan listesinde tarih, saat, hipodrom, koşu no, pist/mesafe/sınıf; at kimliği/adı; derece, fark, ganyan, GP, HP, takı, start, jokey, kilo, yaş/renk/cinsiyet, antrenör/sahip, çıkış ve AGF yer aldı. SQLite, WAL, unique constraint, indeks, hipodrom normalizasyonu ve son iki günü yeniden tarayan artımlı güncelleme konuşuldu. Kullanıcı bir doğrulama çıktısında 6.773 yarış, 774 tarih, 9 hipodrom bildirdi; bu raporlanmış çıktı olup kaynak DB ile teyit edilmedi.

## Tahmin felsefesi ve model
Kullanıcı her atın yarış öncesi özelliklerinin ve yarış sonrası performansının kronolojik hafızada tutulmasını istedi. Bir sonraki yarışta aynı alanlar geçmiş yarışlarla kıyaslanmalı; değişim ve form eğilimi öğrenilmeli. İlk olarak bireysel rolling form/hız/sınıf özellikleri, sonra rakiplere göre relative strength, class shift, field-relative prior ve pace/tempo uyumu eklenecek. LightGBM ve pairwise ranking değerlendirildi. Feature materialization, prediction snapshot, target tanımı, race group ID ve zaman bazlı split kritik. Sonuç sonrası alanların feature'a sızması data leakage oluşturur.

## Test ve açık sorun
Canlı tahmin denemesinde 7 hipodrom ve her birinde çoklu koşu olmasına rağmen yalnızca bir normal ve bir sürpriz at çıktığı bildirildi. GROUP BY, race enumeration, tarih filtresi ve API response cardinality araştırılmalı. Sohbetin son talebi CSV'den yeni SQL şeması üretmekti; CSV bu dışa aktarımda mevcut değil.

## Mevcut kararların özeti
Önce atın kendi geçmiş performansı, sonra rakiplerine göre göreli performans. Tahmin anında mevcut olmayan sonuç alanları feature olamaz. Statik token saklanmaz. Artımlı/idempotent güncelleme, WAL, unique constraints, indeksler ve kalite kontrolleri gerekir. Ana hedef tahmin; kullanıcı ROI/bahis değil, tahmin odaklı sistem istedi. Zaman bazlı split ve leakage kontrolü zorunlu.

## Açık işler
Gerçek CSV/SQLite/kod dosyalarını al; şemayı gerçek kolonlara göre doğrula. Kaynak endpoint izin/auth durumunu test et. Tüm hipodrom ve koşuları kapsa. Prediction snapshot ve leakage testleri kur. Önce bireysel rolling features, sonra race-relative ranking. Zaman bazlı backtest, calibration ve çoklu koşu regression testleri üret.

## Kaynak sınırı
Bu belge, sohbet mesajlarının sentezidir; ham transkript veya uygulama kaynak kodu değildir. Görsel, ekli dosya, CSV, kod ve diğer ikili payload'lar JSON metin dökümünde eksik olabilir. Sohbet içinde bildirilen komut çıktıları bağımsız çalıştırma doğrulaması sayılmaz.
