# Yatırım Araştırma ve Algoritmik Ticaret Sistemi — Mevcut Durum

## Birleşik kaynak kapsamı

- Toplam: **9 sohbet / 52 mesaj**.
- Gemini: 7 sohbet / 32 mesaj.
- ChatGPT: 2 sohbet / 20 mesaj.
- Kaynak dönemleri: 25.03.2026–15.11.2026.

## Ürün katmanları

### 1. Araştırma ve analiz çekirdeği
BIST/varlık araştırması, modüler veri toplama, temel/teknik analiz, algoritmik puanlama ve 1–3 günlük, kısa, orta ve uzun vadeli değerlendirme/raporlama hedeflenir. AI destekli açıklama/stratejist özeti fikri kaynaklarda yer alır.

### 2. Screener ve browser katmanı
Doğal dil komutunun yapılandırılmış ScreenerPlan'a dönüştürülmesi; Pydantic modeller, filter manifest, plan validator, risk guard, provider abstraction, kontrollü Playwright/browser etkileşimi ve CSV/JSON/Markdown raporlama planlanmıştır. TradingView görsel araştırma katmanı ile lisanslı veri sağlayıcı ayrıştırılmalıdır.

### 3. Strateji araştırma ve yürütme kontrolü
Araştırma/akıl yürütme, canlı veri-yürütme ve yapım/denetim katmanlarının ayrılması; strateji hipotezleri, karşı argüman, backtest kalite kapıları, stres testleri, risk onayı ve paper-trading önerilmiştir. Sayısal eşikler asistan önerisidir; kullanıcı onayı veya doğrulanmış standart değildir.

## Doğrulanmış olmayanlar

- Çalışan birleşik uygulama veya entegre modül build'i.
- Güncel veri sağlayıcısı, API/borsa/broker lisansı ve veri kullanım koşulları.
- TradingView selector/browser kararlılığı, canlı tarama ve KPI ölçümü.
- Backtest veri kalitesi, lookahead/survivorship bias kontrolleri, slippage ve out-of-sample sonuçları.
- Paper-trading, risk onayı, broker entegrasyonu veya canlı emir yürütme.
- Eksik altı sayfalık teknik makalenin içeriği.

Arşiv plan ve gereksinimleri birleştirir; tamamlanmış uygulama iddiası taşımaz.
