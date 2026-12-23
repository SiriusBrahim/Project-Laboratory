# Ayrıntılı Kaynak Sentezi — Sirius AI Market Scanner

## Kaynak künyesi
- Tarih: 2026-06-04
- Kaynak: `conversations-001.json`
- Mesaj: 9
- conversation_id:
  - `6a21c418-71e0-8387-9fdd-3600a1b90cab`

## Ürün hedefi ve kronoloji
Kullanıcı TradingView'de arama/filtreleme yapan yazılı iletişimli browser botu istedi. Başka AI önerileri ve dosyalar birleştirildi; çakışmalarda en iyi yaklaşım seçilerek ayrıntılı plan istendi. Son ürün planı Sirius AI Market Scanner adıyla, MVP'den öte full ürün kapsamı şeklinde düzenlendi.

## Teknik / tasarım sentezi
## Ürün vizyonu
Kullanıcı doğal dilde örneğin RSI, hacim ve fiyat aralığına göre tarama ister. Sistem komutu yapılandırılmış ScreenerPlan'a dönüştürür; plan doğrulanır; browser/provider taraması yürür; sonuçlar okunur, puanlanır, CSV/JSON olarak dışa aktarılır ve raporlanır.

## Mimari
Command Parser; Plan Validator; Risk Guard; Filter Manifest; Browser Agent; Market Data Provider abstraction; Table Reader; Screener/Scoring Engine; Report Service; Scheduler, Watchlist ve bildirim. CLI/Streamlit, desktop arayüzü ve API/web paneli full ürün planında yer alır. Retry, resource management, selector fallback, tablo okuma sağlamlığı, CSV export ve LLM abstraction diğer önerilerle birleştirildi.

## Tasarım kararları
Playwright, Selenium yerine tercih edildi. LLM'nin ürettiği eylem doğrudan çalıştırılmaz; önce whitelist/typed plan doğrulanır. Headless varsayılanı kapalı önerildi; gözlemlenebilir browser akışı tercih edilir. Anti-bot/CAPTCHA aşma yoktur. TradingView'in şartları, otomasyon sınırları ve veri lisansı incelenmelidir. Plan otomatik emir gönderme yetkisi tanımlamaz.

## Full planın fazları
Uyumluluk ve sınırlar; domain model; manifest/validator; command parser; provider katmanı; TradingView visual provider; table reader/export; screener/scoring; reporting; CLI/Streamlit; scheduler/watchlist; desktop; API/web panel. Bunlar planlanan teslimatlar olup tamamlanmış iş olarak kaydedilmemelidir.

## Açık konular
Ekli dosyalar JSON metninde yer almayabilir; dosya bazlı birleştirme tekrar doğrulanmalı. TradingView DOM/selector değişimleri, izinli veri sağlayıcı, LLM maliyet/fallback, kullanıcı onayı gerektiren eylemler ve scheduler çalışma ortamı karara bağlanmalıdır.

## Mevcut kararların özeti
Playwright browser automation. LLM doğrudan tıklama üretmez; ScreenerPlan'a çevirir ve validator'dan geçirir. Filter Manifest whitelist. Risk Guard ve salt-okunur kullanım. CAPTCHA/anti-bot bypass yok. Provider abstraction, table reader, CSV/JSON export, scoring, reporting, scheduler, watchlist ve notification. Otomatik emir verme kapsam dışı.

## Açık işler
Repo ve ekli plan dosyalarını karşılaştır. TradingView kullanım koşulları ve veri lisansını incele. ScreenerPlan schema + manifest + validator uygula. Provider abstraction ve gözlemlenebilir Playwright agent kur. Table reader/export testleri yaz. Scheduler ve bildirimleri idempotent job olarak tasarla.

## Kaynak sınırı
Bu belge, sohbet mesajlarının sentezidir; ham transkript veya uygulama kaynak kodu değildir. Görsel, ekli dosya, CSV, kod ve diğer ikili payload'lar JSON metin dökümünde eksik olabilir. Sohbet içinde bildirilen komut çıktıları bağımsız çalıştırma doğrulaması sayılmaz.
