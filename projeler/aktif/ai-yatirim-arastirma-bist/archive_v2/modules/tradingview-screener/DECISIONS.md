# Kararlar — Sirius AI Market Scanner

## Birleştirilmiş planın çekirdek kararları
- Selenium yerine Playwright.
- LLM doğrudan tıklama/aksiyon üretmez; yapılandırılmış plan üretir.
- Filter Manifest whitelist ve Plan Validator ile alan, koşul, tip, limit ve pazar doğrulaması.
- Risk Guard emir iletimi, broker, otomatik işlem, CAPTCHA bypass, proxy rotasyonu, agresif scraping ve ticari veri dağıtımını engeller.
- Provider abstraction ile TradingView'e bağımlılık azaltılır; lisanslı veri kaynakları ve mock provider desteklenir.
- Uygulanan/başarısız filtreler, varsayımlar ve kaynak metadata'sı raporlanır.

Desktop/web/API, scheduler, bildirim ve ileri AI yorumları full plan kapsamıdır; implementasyon değildir.
