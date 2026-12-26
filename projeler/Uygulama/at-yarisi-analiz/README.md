# At Yarışı Analiz Programı

Geçmiş yarışlardan at bazlı kronolojik performans hafızası oluşturarak yaklaşan koşular için olasılık ve sıralama tahmini üretmeyi amaçlayan veri odaklı analiz sistemi.

## Ürün yaklaşımı
Önce her atın kendi geçmiş performansı ve form eğilimi; ardından aynı koşudaki rakiplere göre göreli gücü hesaplanır. Tahmin, yalnızca start anında bilinebilen veriyi kullanmalıdır. Kullanıcının açık hedefi bahis/ROI optimizasyonu değil, tahmin sistemidir.

## Kaynakta raporlanan teknik altyapı
Liderform verisi için Playwright/network inspection, JSON endpoint keşfi, token/session yönetimi, scraper, SQLite, günlük artımlı güncelleme, veri temizleme, rolling ve race-relative feature'lar, prediction pipeline ve doğrulama scriptleri konuşulmuştur. Bu kod/DB bu arşivde bağımsız incelenmemiştir.

## Kritik kalite kapıları
- Eksik/çift sonuç ve yarış kapsamı doğrulaması.
- Prediction snapshot ve leakage kontrolü.
- Tüm hipodrom/koşular için tahmin üretimi; global tekil sonuç döndürme hatasının giderilmesi.
- Zaman bazlı backtest, kalibrasyon ve yarış bazlı regression testleri.

Ayrıntı: PROJECT_HISTORY.md, CURRENT_STATUS.md, DECISIONS.md, NEXT_STEPS.md ve sources/DETAILED_SOURCE_SYNTHESIS.md.
- [Birleşik zaman çizelgesi ve karar takibi](TIMELINE_VE_KARARLAR.md).

## Gemini + ChatGPT dışa aktarımı
- Kaynak sohbet: **1** (Gemini 0, ChatGPT 1); **125 mesaj**.
- [Birleşik dışa aktarım kaynak referansı](sources/gemini-chatgpt-export-reference.md).
- ZIP bu proje için ek Gemini sohbeti göstermiyor; kaynak yalnızca tek ChatGPT konuşmasıdır.
