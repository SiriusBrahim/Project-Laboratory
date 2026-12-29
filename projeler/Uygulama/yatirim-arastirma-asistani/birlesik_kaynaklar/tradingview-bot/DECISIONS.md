# TradingView Screener Asistanı / Sirius AI Market Scanner — Kararlar

## Kullanıcının belirttiği noktalar
- Kullanıcı bilgisayardaki tarayıcıyı yazılı AI iletişimiyle TradingView’de arama ve filtreleme için kontrol eden bot istedi (2026-06-04; `2026-06-04_driver-tradingview-screener.md`, `chatgpt_2026-06-04_tradingview-bot-gelistirme.md`).
- Kullanıcı farklı AI önerilerini birleştirip çakışmada daha iyi olanı seçmeyi ve detaylı iş planını istedi (2026-06-04; `chatgpt_2026-06-04_tradingview-bot-gelistirme.md`).
- Kullanıcı full sürüm için iş planının yeniden hazırlanmasını istedi (2026-06-04; aynı dosya).
## Belgelenen tasarım değişikliği
- Gemini’nin erken Selenium taslağı otomasyon tespitinden kaçınma yaklaşımı da içeriyordu. Daha sonraki ChatGPT birleşik planı anti-bot/CAPTCHA aşma ve agresif scraping’i dışladı; kullanıcı çakışmaları en iyi yaklaşımla çözme isteği verdi (2026-06-04; her iki kaynak). Bu özet, aşma adımlarını çoğaltmaz.
- Selenium’dan Playwright’a geçiş ChatGPT önerisidir; açık kullanıcı kabulü/gerçek uygulama görünmüyor.
## Asistan önerileri
Parser/LLM, validator, filter manifest, Playwright, provider router, lisanslı veri, scheduler, raporlama ve UI önerileri iş planı taslağıdır; kod/deploy kararı sayılmaz.
## Gözden Geçirilmesi Gereken Eski Kararlar
Eski otomasyon-tespitinden kaçınma yaklaşımı, sonraki birleştirilmiş taslakta tersine çevrildi; bu görünür değişikliktir, sessiz kayıp değildir.

## Birleşik Sohbet Analizi (ChatGPT Eklendi)

- Ham sohbet kaynakları: Gemini `1`, ChatGPT `1`.
- Güncel karar ve özelliklerin kanıtı: `TIMELINE_VE_KARARLAR.md`.
- Bu bölüm, ham sohbet metninin tarihli ve dosya seviyesindeki kanıtına dayanır; bu dosya tek başına yeni bilgi üretmez.
- Belirtilmemiş mimari, içerik veya yol haritası maddeleri uydurulmamalıdır.
