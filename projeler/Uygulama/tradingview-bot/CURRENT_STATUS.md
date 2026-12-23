# Mevcut Durum — Sirius AI Market Scanner

## Planlanan mimari
Python 3.11+, Pydantic v2, Playwright; rule-based + LLM parser; ScreenerPlan/ScreenerFilter; Filter Manifest; Plan Validator; Risk Guard; ProviderRouter; TradingView visual, lisanslı, mock/CSV provider; browser session, selector fallback, retry/backoff; table reader; CSV/JSON/Markdown export; rapor, scheduler, notifier; CLI/Streamlit, PySide6 ve FastAPI/web arayüzleri.

## Risk sınırları
TradingView otomatik veri toplama/scraping ve yeniden dağıtım şartları plan dokümanında kısıtlı olarak ele alınır. TradingView kontrollü görsel araştırma katmanı olarak; lisanslı veri sağlayıcılar ana veri katmanı olarak önerilmiştir. Güncel şartlar ve lisanslar üretim öncesi yeniden incelenmelidir.

## Doğrulanmayanlar
Repo, çalışan kod, selector başarısı, canlı tarama, KPI ölçümleri, build ve E2E test sonucu yok.
