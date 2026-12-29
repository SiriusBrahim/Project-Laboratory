# Mevcut Durum — Sirius AI Market Scanner

## Kaynak kapsamı

- 04.06.2026: 2 doğrudan sohbet / 20 mesaj (Gemini 1/2; ChatGPT 1/18).
- ChatGPT konuşmasının dışa aktarım Markdown üstbilgisi 18 mesaj gösterir. JSON'da yalnızca görünür metin taşıyan düğümleri saymak bu toplamın yerine geçmez.

## Planlanan mimari

Python 3.11+, Pydantic v2, rule-based + LLM parser; ScreenerPlan/ScreenerFilter; Filter Manifest; Plan Validator; Risk Guard; ProviderRouter; TradingView visual, lisanslı, mock/CSV provider; Playwright browser session, selector fallback, retry/backoff; table reader; CSV/JSON/Markdown export; rapor, scheduler, notifier; CLI/Streamlit, PySide6 ve FastAPI/web arayüzleri.

## Risk sınırları

TradingView otomatik veri toplama/scraping ve yeniden dağıtım koşulları dikkatle ele alınmalıdır. TradingView kontrollü görsel araştırma katmanı; lisanslı veri sağlayıcılar ana veri kaynağı olarak önerilmiştir. Güncel şartlar ve lisanslar üretim öncesi yeniden incelenmelidir.

## Doğrulanmayanlar

Repo/kaynak kodu, selector başarısı, canlı tarama, KPI ölçümleri, build ve E2E test sonucu yoktur.
