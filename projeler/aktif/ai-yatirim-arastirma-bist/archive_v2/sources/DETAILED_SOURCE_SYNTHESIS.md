# Birleşik Yatırım Araştırma ve Algoritmik Ticaret Sistemi — Kaynak Sentezi

## Kaynak kapsamı
- **9 benzersiz sohbet / 52 mesaj**.
- Gemini: 7 sohbet / 32 mesaj.
- ChatGPT: 2 sohbet / 20 mesaj.
- Kaynak kümeleri: Yatırım araştırma (6/31), TradingView screener (2/20), algoritmik ticaret (1/1).

## 1. Araştırma ve analiz çekirdeği
25.03–07.04.2026 kaynakları BIST/varlık araştırması, modüler veri toplama, temel ve teknik analiz, metrik bazlı puanlama, görselleştirme ve 1–3 günlük/kısa/orta/uzun vadeli raporlamayı tarif eder. AI destekli açıklama fikri vardır. Canvas/prototip içerikleri ve Orchestrator ham dışa aktarımda tam değildir; çalışan kod doğrulanmış değildir.

## 2. Doğal dil screener ve browser/provider katmanı
04.06.2026 Gemini/ChatGPT konuşmaları TradingView üzerinde arama/filtreleme yapacak tarayıcı asistanını tarif eder. Önerilen akış: doğal dil komutu → typed ScreenerPlan → filter manifest/whitelist → validator → risk guard → provider/browser → sonuç doğrulama → CSV/JSON/Markdown raporu. Pydantic, Playwright, ProviderRouter, selector fallback ve retry/backoff plan önerileridir; çalışan sistem kanıtı değildir.

TradingView şartları, otomatik veri toplama/scraping ve yeniden dağıtım koşulları ayrıca doğrulanmalıdır. Lisanslı veri sağlayıcısı ana veri kaynağı, TradingView ise izin verilen kontrollü görsel araştırma katmanı olarak düşünülmüştür. Otomatik emir, broker entegrasyonu, CAPTCHA aşma, proxy rotasyonu ve agresif scraping kapsam dışı bırakılmıştır.

## 3. Algoritmik strateji araştırması ve kontrollü yürütme
15.11.2026 Gemini sohbeti araştırma/akıl yürütme, canlı veri-yürütme ve yapım/denetim katmanlarının ayrılmasını önerir. Strateji hipotezi ve karşı argüman üretimi, backtest kalite kapıları, benchmark ve maliyet stres testi, insan/risk onayı ve paper-trading ele alınır. Sayısal eşikler asistan yanıtıdır; kullanıcı onayı veya bağımsız doğrulama değildir.

Atıf yapılan altı sayfalık teknik makale ham ZIP'te yoktur. Bu nedenle yanıtın makaleye sadakati doğrulanamamıştır.

## Birleşik mimari sentezi
- **Research Core:** enstrüman evreni, temel/teknik veri, scoring, yatırım ufukları ve raporlama.
- **Market Scanner:** doğal dil komutları, typed plan, whitelist/validator, provider router, browser adaptörü ve tarama çıktısı.
- **Strategy Lab:** hipotez/karşı tez, backtest, stres testi, maliyet/likidite modeli ve paper-trading.
- **Risk & Governance:** salt okunur araştırma ajanı, bağımsız risk kapıları, insan onayı ve ayrı yürütme yetkisi.
- **Shared Data Contracts:** enstrüman kimliği, zaman damgası, fiyat/veri kaynağı, sinyal, strateji ve audit metadata.

Bu birleşik mimari sentezleme önerisidir; kullanıcı tarafından henüz ayrıntılı teknik tasarım olarak onaylanmamıştır.

## Kaynak sınırı ve güvenilirlik
Önceki iki modülün tam dokümanları `modules/tradingview-screener/` ve `modules/algorithmic-trading/` altında korunur. Ham sohbetler GitHub'a eklenmez. Çalışan kod, lisans, build, backtest performansı, paper-trading veya canlı deployment doğrulanmış değildir.
