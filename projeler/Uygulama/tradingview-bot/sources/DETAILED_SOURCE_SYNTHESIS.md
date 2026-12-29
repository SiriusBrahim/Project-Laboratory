# Ayrıntılı Kaynak Sentezi — Sirius AI Market Scanner

## Kaynak kapsamı

- 04.06.2026 — 2 benzersiz sohbet / 20 mesaj.
- Gemini 1 sohbet / 2 mesaj.
- ChatGPT 1 sohbet / 18 mesaj (conversation ID `6a21c418-71e0-8387-9fdd-3600a1b90cab`).

## Kullanıcı hedefi ve kronoloji

Kullanıcı bilgisayar tarayıcısını yazılı AI komutlarıyla kontrol ederek TradingView'de hisse arama/filtreleme yapmak istedi. İlk örneği geliştirme, başka AI tavsiyeleri ve dosyalarını birleştirme, çakışmalarda en iyi yaklaşımı seçme ve full sürüm iş planı hazırlama talepleri geldi.

## Mimari

Core: Pydantic modeller, rule-based + LLM command parser, filter manifest, plan validator, risk guard, assumptions/disclaimer. Market: provider base, TradingView visual provider, lisanslı provider, mock/CSV provider, ProviderRouter. Browser: Playwright agent, selectors, session manager, retry/backoff, resource management. Services: screener, table reader, CSV/JSON/Markdown export, report, scheduler, notifier. Interfaces: CLI, Streamlit, PySide6 desktop, FastAPI/web. Storage: exports, logs, runs, audit metadata.

## Güvenlik ve uyumluluk

Plan, TradingView otomatik veri toplama, screen scraping, data mining ve yeniden dağıtım sınırlamalarını vurgular. TradingView kontrollü görsel/manuel araştırma katmanı; lisanslı sağlayıcılar ana veri kaynağı olarak önerilir. Otomatik emir, broker entegrasyonu, CAPTCHA aşma, proxy rotasyonu, bot gizleme, agresif scraping ve ticari veri dağıtımı kapsam dışıdır. Bu, kaynak dokümanındaki yaklaşımın sentezidir; güncel hukuki görüş değildir.

## Proje sınırı

Yatırım Araştırma Asistanı'nın temel/teknik analiz modülleri ve Algoritmik Ticaret Araştırma Sistemi'nin strateji/backtest/yürütme katmanı ile kavramsal ortak noktalar vardır; fakat farklı kullanıcı hedefleri, kaynak sohbetleri ve ürün işlevleri bulunur. Bu iki projeye ait ham sohbetler TradingView Bot'un kaynak indeksine dahil değildir.

## Kalite/operasyon

Retry/backoff, kalıcı oturum, selector fallback, dinamik tablo kolonları, stale element sonrası tekrar okuma, satır limiti, export doğrulaması, failed-filter raporu ve audit log. Parser >%90, filtre başarısı >%85, tarama <30 sn, coverage >%80 KPI hedefleri olarak yazılmıştır; ölçüm sonucu değildir.

## Karar/öneri ayrımı

Playwright, typed plan, whitelist, validator, risk guard ve provider abstraction çekirdek tasarım tercihleridir. UI, scheduler, Telegram/e-posta, desktop ve API yol haritasıdır. Kaynaklarda çalışan uygulama veya test kanıtı yok.
