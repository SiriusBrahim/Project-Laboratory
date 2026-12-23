# At Yarışı Analiz Programı — Kararlar ve Tasarım İlkeleri

## Kullanıcı hedefleri
- Her atın yarış öncesi özellikleri ve yarış sonrası performansı kronolojik hafızada tutulmalıdır.
- Sonraki yarışta atın geçmişi, kendi form değişimi ve rakiplerine göre gücü kullanılmalıdır.
- Ana hedef tahmindir; kullanıcı ROI/bahis odaklı ürün istemediğini belirtti.
- Canlı uygulama, günün tüm hipodrom ve koşularını ayrı ayrı kapsamalıdır.
- CSV raporundan normalize SQL şeması çıkarılmalıdır.

## Kaynakta kabul edilen teknik ilkeler
- Tahmin anında mevcut olmayan sonuç alanları feature olamaz.
- Prediction snapshot, race group ID ve zaman bazlı split gereklidir.
- Static token saklanmamalı; session/token yönetimi çalışma anında ve güvenli olmalıdır.
- Artımlı güncelleme idempotent olmalı; SQLite WAL, unique constraints, indeks ve kalite kontrolleri kullanılmalıdır.
- Önce atın bireysel rolling özellikleri, sonra rakiplere göre relative feature'lar oluşturulmalıdır.
- Serving katmanı her race_id için tahmin üretmeli; gün genelinde tek bir global top-1/top-surprise sonucu döndürmemelidir.

## Veri modeli için öneri
Racetracks, race_days/meetings, races, horses, race_entries/results ve betting/payout tabloları ayrıştırılmalıdır. Bu şema, gerçek CSV ve mevcut SQL ile karşılaştırılmadan kesinleştirilmiş değildir.

## Açık kararlar
Hedeflerin kesin tanımı (win/place/rank), dead heat ve DNF/DNS/SCRATCHED statüleri, tahmin kapsamı, sürpriz skorunun tanımı, sağlayıcı kullanım koşulları ve CSV'nin gerçek alanları netleştirilmelidir.
