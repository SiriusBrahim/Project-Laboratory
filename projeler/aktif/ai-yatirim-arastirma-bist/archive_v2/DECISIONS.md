# Birleşik Yatırım Araştırma ve Algoritmik Ticaret Sistemi — Kararlar

## Kullanıcı kararı

- 29.12.2026: Yatırım Araştırma Asistanı, TradingView Bot / Sirius AI Market Scanner ve Algoritmik Ticaret Araştırma Sistemi tek proje olarak geliştirilecektir.
- Önceki üç kök klasör bağımsız proje olarak tutulmayacak; tek kanonik kök `Uygulama/yatirim-arastirma-asistani` olacaktır.
- Önceki iki proje doküman seti silinmek yerine `modules/` altında modül arşivi olarak korunur. Kaynak sohbetleri tek birleşik ürünün kaynakları olarak sayılır.

## Birleşik mimari yönü

- Yatırım araştırma/temel-teknik analiz çekirdeği.
- Doğal dil screener ve kontrollü browser/provider katmanı.
- Strateji keşfi, backtest, risk kontrolü ve paper-trading katmanı.
- Araştırma ajanı ile veri toplama ve emir yürütme yetkileri ayrılmalıdır.
- Canlı işlem veya broker erişimi varsayılan özellik değildir; ayrı güvenlik, lisans ve kullanıcı onayı gerektirir.

## Öneri ile kullanıcı kararı ayrımı

Playwright, Pydantic, ProviderRouter, Sharpe/Profit Factor eşikleri, örneklem sayıları, belirli AI servisleri ve katman ayrımları kaynaklarda asistan tarafından önerilmiştir. Bunlar kullanıcı tarafından ayrıca onaylanmadıkça kesin teknoloji seçimi veya kabul kriteri sayılmaz.

## Açık doğrulamalar

Veri/broker sağlayıcıları ve lisansları, varlık evreni, strateji kapsamı, risk bütçesi, canlı işlem yetkisi, backtest metodolojisi ve eksik teknik makale doğrulanmalıdır.
