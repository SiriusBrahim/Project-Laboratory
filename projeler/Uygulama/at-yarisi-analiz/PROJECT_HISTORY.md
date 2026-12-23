# At Yarışı Analiz Programı — Proje Geçmişi

## 12.02.2026 — Veri toplama ve tarihsel veri hedefi
İlk hedef 20 günlük geçmişken 200 güne genişletildi. Liderform'un dinamik JS sayfası için Playwright ve paralel browser denemeleri yapıldı; network interception ile Next.js JSON endpoint'i keşfedildi. Yarış metadata'sı ile sonuç/at detaylarının farklı servislerde olduğu, sonuç servisinin 401 döndürdüğü bildirildi.

## Veri toplama ve depolama
Token manager, same-origin çağrı, JSON scraper, günlük artımlı güncelleme ve veri temizleme scriptleri konuşuldu. SQLite, WAL, unique constraints, indeksler, hipodrom normalizasyonu ve son iki günü yeniden tarayan idempotent güncelleme yaklaşımı ele alındı. Kullanıcı bir doğrulama çıktısında 6.773 yarış, 774 tarih ve 9 hipodrom bildirdi; bu değerler kaynak sohbet çıktısıdır, mevcut DB'den tekrar doğrulanmış değildir.

## Feature engineering
At bazlı rolling form/hız/sınıf özellikleri, ardından race-relative strength, class shift, field-relative prior ve tempo uyumu geliştirildi. Kullanıcı 127.005 cache snapshot ve %100 coverage gibi çıktılar bildirdi; bunlar bağımsız tekrar çalıştırılmadı.

## Model hazırlığı
Feature materialization için her satırın bir atın yarış öncesi anındaki bilgisini temsil etmesi gerektiği vurgulandı. Aynı yarışın sonucu ve tahmin anında bilinmeyen alanların feature olarak kullanılmaması; zaman bazlı split ve leakage kontrolü gerektiği belirtildi.

## Canlı tahmin sorunu
Kullanıcı canlı veriyle uygulamayı test ederken 7 hipodrom ve hipodrom başına en az 8 koşu olmasına rağmen uygulamanın yalnızca bir tahmin ve bir sürpriz at döndürdüğünü bildirdi. Olası nedenler global LIMIT, yarış bazında partition/grouping, DISTINCT ve tarih/yarış filtresi olarak tartışıldı. Beklenen davranış her koşu için ayrı tahmin ve sürpriz seçimidir.

## SQL şeması talebi
Kullanıcı CSV dosyasından yeni SQL yapısı çıkarmak istedi. Sohbet yanıtı CSV'nin klasik kolonlu veri değil, yarış bloklarından oluşan rapor formatında olduğunu belirtti; hipodrom, yarış günü, koşu, at, koşu sonucu, bahis sonucu ve ikramiye dağılımını ayrı tablolara normalize etme önerildi. CSV'nin kendisi arşivde mevcut olmadığından nihai şema teyit edilememiştir.

## Kaynak
conversation_id: 698dc8e8-feb4-832f-ae94-5cf4ac78425c — 12.02.2026.
