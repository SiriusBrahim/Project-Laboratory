# Ayrıntılı Kaynak Sentezi — Sirius AI Market Scanner

## Kaynaklar
2026-06-04 TradingView Bot Geliştirme, 6a21c418-71e0-8387-9fdd-3600a1b90cab, 9 mesaj; iki ilişkili full plan belgesi.

## Kullanıcı hedefi ve kronoloji
Bilgisayardaki tarayıcıyı AI ile yazılı iletişim üzerinden kontrol edip TradingView'de hisse arama/filtreleme yapmak. İlk örnekte LLM çıktısının doğrudan Selenium aksiyonuna dönüşmesi temel kusurdu. Kullanıcı başka AI önerilerini ve dosyaları birleştirmeyi istedi; Playwright ve doğrulanmış plan akışı benimsendi. Ardından full sürüm ürün planı talep edildi.

## Mimari
Core: Pydantic modeller, rule-based + LLM command parser, filter manifest, plan validator, risk guard, assumptions/disclaimer. Market: provider base, TradingView visual provider, lisanslı provider, mock/CSV provider, ProviderRouter. Browser: Playwright agent, selectors, session manager, retry/backoff, resource management. Services: screener, table reader, CSV/JSON/Markdown export, report, scheduler, notifier. Interfaces: CLI, Streamlit, PySide6 desktop, FastAPI/web. Storage: exports, logs, runs, audit metadata.

## Güvenlik ve uyumluluk
Plan, TradingView otomatik veri toplama, screen scraping, data mining ve yeniden dağıtım sınırlamalarını vurgular. TradingView kontrollü görsel/manuel araştırma katmanı; lisanslı sağlayıcılar ana veri kaynağı olarak önerilir. Otomatik emir, broker entegrasyonu, CAPTCHA aşma, proxy rotasyonu, bot gizleme, agresif scraping ve ticari veri dağıtımı kapsam dışıdır. Bu, kaynak dokümanındaki yaklaşımın sentezidir; güncel hukuki görüş değildir.

## Kalite/operasyon
Retry/backoff, kalıcı oturum, selector fallback, dinamik tablo kolonları, stale element sonrası tekrar okuma, satır limiti, export doğrulaması, failed-filter raporu ve audit log. Parser >%90, filtre başarısı >%85, tarama <30 sn, coverage >%80 KPI hedefleri olarak yazılmıştır; ölçüm sonucu değildir.

## Karar/öneri ayrımı
Playwright, typed plan, whitelist, validator, risk guard ve provider abstraction çekirdek tasarım tercihleridir. UI, scheduler, Telegram/e-posta, desktop ve API yol haritasıdır. Kaynaklarda çalışan uygulama veya test kanıtı yok.

## Kaynak sınırı
Bu belge sohbet ve ilişkilendirilmiş eklerin sentezidir; ham transkript değildir. Önerilen mimari/kod, bağımsız repo veya test kanıtı olmadan uygulanmış sayılmaz.
