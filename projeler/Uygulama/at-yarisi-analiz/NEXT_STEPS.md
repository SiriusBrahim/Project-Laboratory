# At Yarışı Analiz Programı — Sonraki Adımlar

## P0 — Canlı tahmin kapsamı hatası
1. Günün meeting/race listesini veri kaynağından çek; 7 hipodrom ve tüm koşuların race_id envanterini kaydet.
2. Her race_id için prediction row count ve at entry count ölç.
3. Global LIMIT/ORDER BY veya yanlış DISTINCT kullanımını kaldır; `ROW_NUMBER() OVER (PARTITION BY race_id ORDER BY model_prob DESC)` benzeri yarış bazlı seçim uygula.
4. Sürpriz seçimini de her race_id içinde value/surprise score'a göre yap.
5. API response cardinality test et: tahmin sayısı = kapsanan koşu sayısı; her koşuda seçilen at gerçekten o koşunun entry'si olmalı.
6. 7 hipodrom × 8+ koşu senaryosu için regression test ekle.

## P1 — Veri kalitesi
- Dead heat ile duplicate kayıtları ayır.
- Eksik finish_position kayıtlarını FINISHED/DNF/SCRATCHED/DNS/CANCELLED gibi statülere ayır.
- Hipodrom, yarış, at ve entry kimliklerinin tekilleştirilmesini doğrula.
- CSV rapor biçimini gerçek dosyayla incele; parser test fixture'ları oluştur ve normalize SQL şemasını gerçek alanlara göre kesinleştir.

## P2 — Model güvenilirliği
- Feature snapshot zamanını yarış start zamanından önceye sabitle.
- Sonuç alanlarının feature'a sızmasını engelleyen leakage testleri yaz.
- Rolling/relative/tempo coverage raporlarını yarış ve at bazında üret.
- Zaman bazlı backtest, calibration, ranking metrics ve çoklu gün testleri yap.

## Kabul ölçütleri
- Her günün her koşusu için ayrı tahmin ve sürpriz çıktısı.
- Kaynakta bulunan tüm yarışların ve atların kapsam raporu.
- Leakage-free snapshot ve zaman bazlı out-of-sample performans.
- CSV tabanlı SQL şemasının gerçek dosya üzerinde parser ve integrity testlerinden geçmesi.
