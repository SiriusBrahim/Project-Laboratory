# Proje Geçmişi — Sirius AI Market Scanner

## 2026-06-04 — Browser bot ve full ürün planı
Kullanıcı TradingView üzerinde doğal dil ile hisse arama/filtreleme yapabilen bilgisayar tarayıcı botu istedi. İlk inceleme, Selenium scriptinde LLM cevabının doğrudan tıklamaya çevrilmesini, filtre doğrulama, selector dayanıklılığı, log ve sonuç doğrulama eksiklerini belirtti.

Kullanıcı başka AI tavsiyeleri ve dosyaları birleştirmeyi, çakışmada en iyi yaklaşımı seçmeyi ve detaylı iş planı hazırlamayı istedi. Birleşik mimari Playwright, komut → doğrulanmış plan → browser aksiyonu → sonuç okuma akışına geçti.

Sonraki istek full sürüm planıydı. Plan; provider abstraction, lisanslı veri kaynakları, CLI/Streamlit, desktop/web/API, scheduler, watchlist, bildirim, raporlama, güvenlik ve KPI'ları kapsadı. Bunlar planlanan teslimatlardır; uygulanmış modüller değildir.
