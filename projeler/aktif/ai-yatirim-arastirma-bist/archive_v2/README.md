# Yatırım Araştırma ve Algoritmik Ticaret Sistemi

Tek bir bütünleşik yatırım araştırma, piyasa tarama ve algoritmik strateji geliştirme projesi. Önceki üç proje artık bağımsız ürün değildir; tek ürünün birbirini tamamlayan modülleridir.

- Kategori: Uygulama
- Doğrudan ham kaynak: **9 sohbet / 52 mesaj**
- Gemini: 7 sohbet / 32 mesaj
- ChatGPT: 2 sohbet / 20 mesaj

## Birleşik ürün kapsamı

1. **Yatırım araştırma ve analiz:** BIST/varlık verisi toplama, temel ve teknik analiz, metrik bazlı puanlama, farklı yatırım ufukları için araştırma ve raporlama.
2. **Piyasa tarama ve etkileşim:** Doğal dil komutlarını doğrulanmış ScreenerPlan'lara çevirme; filtre manifesti, whitelist, validator, risk guard, provider router ve kontrollü TradingView/browser etkileşimi.
3. **Algoritmik strateji araştırma ve kontrollü yürütme:** Hipotez üretimi, karşı argüman incelemesi, backtest, maliyet/stres testleri, risk kapıları, paper-trading ve insan onayından sonra değerlendirilecek yürütme katmanı.

## Modül belgeleri

- [Yatırım araştırma çekirdeği](CURRENT_STATUS.md)
- [TradingView / doğal dil screener modülü](modules/tradingview-screener/README.md)
- [Algoritmik ticaret araştırma modülü](modules/algorithmic-trading/README.md)
- [Birleşik kaynak sentezi](sources/DETAILED_SOURCE_SYNTHESIS.md)

## Mimari ilke

Araştırma/analiz ajanı salt okunur ve öneri üretici katmanda kalır. Veri sağlayıcı, browser/screener, strateji test ortamı ve emir yürütme yetkileri ayrı sınırlar olarak tasarlanır. Canlı sermayeye erişim varsayılan değildir; lisans, risk limitleri, backtest ve paper-trading doğrulaması tamamlanmadan canlı işlem etkinleştirilmez.

## Kanıt ve durum sınırı

Arşivde üç önceki proje koluna ait planlar ve sohbet referansları bulunur. Bu, çalışan bütünleşik yazılım, canlı veri bağlantısı, broker entegrasyonu, doğrulanmış strateji performansı veya deployment bulunduğu anlamına gelmez. Algoritmik Ticaret kaynağında atıf yapılan altı sayfalık teknik makale ham ZIP'te bulunmamaktadır; ilgili plan Gemini yanıtından türetilmiştir.

## Kaynak sahipliği

Üç eski kaynak kümesi tek projeye birleştirilmiştir. Kaynak kimlikleri benzersiz olarak tek birleşik proje altında sayılır; önceki modül dizinleri tarihsel teknik kayıt olarak korunur.
