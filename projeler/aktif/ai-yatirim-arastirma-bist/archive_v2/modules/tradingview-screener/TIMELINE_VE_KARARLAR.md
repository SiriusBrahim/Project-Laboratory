# Sirius AI Market Scanner — Zaman Çizelgesi ve Kararlar

## 2026-06-04 — Tarayıcı üzerinden AI destekli tarama

- Gemini: `https://gemini.google.com/app/56b76e5cc533947b`, 2 mesaj. Kullanıcı TradingView üzerinde arama/filtreleme yapacak tarayıcı botu için mevcut örnek kodun geliştirilmesini istedi.
- ChatGPT: conversation ID `6a21c418-71e0-8387-9fdd-3600a1b90cab`, 18 mesaj. Kullanıcı mevcut tasarımı, başka AI önerileri ve dosyaları birleştirmeyi; çakışan yerlerde en iyi yaklaşımı seçmeyi ve full sürüm iş planı hazırlamayı istedi.
- İlk Selenium taslağından sonra plan; LLM çıktısını doğrudan browser tıklamasına dönüştürmek yerine typed plan, whitelist, validator, risk guard ve provider abstraction katmanlarına geçti.

## Kaynak sahipliği

Bu iki sohbetin kanonik proje ataması yalnızca `Uygulama/tradingview-bot` klasörüdür. Eski ZIP'teki birleştirilmiş Yatırım Araştırma Asistanı klasörü tarihsel kaynak konumuydu; aynı konuşmalar Yatırım Asistanı'nın doğrudan kaynak sayımında artık yer almaz.

## Güvenlik ve uyumluluk sınırları

Kaynak plan TradingView şartları ve veri lisanslarını dikkate alır; kontrollü görsel/manuel araştırma ve lisanslı veri sağlayıcılarını ayırır. Otomatik emir, broker entegrasyonu, CAPTCHA aşma, proxy rotasyonu, bot gizleme, agresif scraping ve ticari veri dağıtımı kapsam dışıdır. Bu kayıt güncel hukuki görüş değildir.

## Açık işler

Provider seçimi, veri lisansı, parser/validator testleri, KPI ölçümü ve gerçek tarama doğrulaması yapılmalıdır. KPI değerleri hedef olarak yazılmıştır; ölçüm sonucu değildir.
