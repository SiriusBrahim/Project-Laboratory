# Sirius AI Market Scanner — Zaman Çizelgesi ve Kararlar

## 2026-06-04 — Tarayıcı üzerinden AI destekli tarama
- Kaynak: `TradingView Bot Geliştirme`, conversation ID `6a21c418-71e0-8387-9fdd-3600a1b90cab` (9 mesaj; ilişkili iki plan belgesi).
- Kullanıcı, AI ile yazılı iletişim üzerinden tarayıcıyı kontrol edip TradingView'de hisse arama/filtreleme yapmak istedi.
- LLM çıktısını doğrudan Selenium aksiyonuna dönüştürmek temel mimari kusur olarak belirlendi.
- Playwright ve doğrulanmış plan akışı yönünde ilerlenerek parser, typed plan, validator, whitelist ve risk guard bileşenleri tasarlandı.
- Market provider abstraction, mock/CSV provider, raporlama, export, scheduler ve farklı arayüzler ürün planında yer aldı.

## Güvenlik ve uyumluluk sınırları
Kaynak plan TradingView şartları ve veri lisanslarını dikkate alır; kontrollü görsel/manuel araştırma ve lisanslı veri sağlayıcıları ayrıştırır. Otomatik emir, CAPTCHA aşma, proxy rotasyonu, bot gizleme ve agresif scraping kapsam dışı olarak yazılmıştır. Bu kayıt güncel hukuki görüş değildir.

## Açık işler
Provider seçimi, veri lisansı, parser/validator testleri, KPI ölçümü ve gerçek tarama doğrulaması yapılmalıdır. KPI değerleri hedef olarak yazılmıştır; ölçüm sonucu değildir.

## Proje ayrımı
TradingView Bot, Yatırım Araştırma Asistanı ve Algoritmik Ticaret Araştırma Sistemi ayrı proje kayıtlarıdır.
