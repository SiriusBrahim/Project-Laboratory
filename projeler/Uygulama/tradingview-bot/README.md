# Sirius AI Market Scanner

TradingView veya izinli piyasa veri sağlayıcıları üzerinde doğal dilde tarama isteğini doğrulanabilir filtre planına dönüştürüp salt-okunur sonuçlar sunan araştırma asistanı.

## Ürün sınırı
Bu proje otomatik alım-satım botu değildir. Emir gönderme, hesap üzerinde işlem yapma veya CAPTCHA/anti-bot aşma kapsam dışıdır. Kullanıcı isteği → ScreenerPlan → validator → provider/browser taraması → tablo okuma → puanlama ve raporlama akışı hedeflenir.

## Mimari
Command Parser, ScreenerPlan schema, Filter Manifest whitelist, Plan Validator, Risk Guard, Playwright tabanlı Browser Agent, Provider abstraction, Table Reader, Scoring Engine, Report Service ve isteğe bağlı Scheduler/Watchlist/Notifications.

## Durum
04.06.2026 tarihli tek kaynak sohbet, ayrıntılı full ürün planı içerir. Bu arşivde çalışan repo, browser agent veya entegrasyon testi kanıtı yoktur. Planlanan fazlar tamamlanmış özellik değildir.

## Temel belgeler
PROJECT_HISTORY.md, CURRENT_STATUS.md, DECISIONS.md, NEXT_STEPS.md ve sources/DETAILED_SOURCE_SYNTHESIS.md.
