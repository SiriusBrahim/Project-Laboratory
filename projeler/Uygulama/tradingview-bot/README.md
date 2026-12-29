# Sirius AI Market Scanner / TradingView Bot

Doğal dilde piyasa tarama komutlarını doğrulanmış filtre planlarına dönüştüren; sonuçları kontrollü tarayıcı etkileşimi veya uygun veri sağlayıcısıyla toplayıp raporlayan kişisel piyasa araştırma aracı.

- Doğrudan ham kaynak: **2 sohbet / 20 mesaj**
- Gemini: 1 sohbet / 2 mesaj (04.06.2026)
- ChatGPT: 1 sohbet / 18 mesaj (04.06.2026)

## Temel akış

Komut → yapılandırılmış ScreenerPlan → whitelist/validasyon → risk kontrolü → provider/browser → sonuç doğrulama → export/rapor.

## Proje sınırı

- Bu proje Yatırım Araştırma Asistanı'nın doğrudan kaynak kümesinden ayrıdır. İki 04.06.2026 sohbeti yalnızca burada sayılır.
- Yatırım Araştırma Asistanı veri, temel/teknik analiz ve yatırım ufukları üzerine araştırma programıdır.
- TradingView Bot bir screener/browser asistanıdır; kaynaklarda otomatik al-sat, broker bağlantısı veya kendi başına sermaye yönetimi talebi yoktur.
- Algoritmik Ticaret Araştırma Sistemi ise strateji keşfi, backtest, risk kapıları ve kontrollü yürütme üzerine ayrı bir sistem taslağıdır.

## Güvenlik ve durum

Otomatik emir/broker entegrasyonu, CAPTCHA veya anti-bot aşma, proxy rotasyonu, agresif scraping ve lisanssız veri dağıtımı kapsam dışıdır. Repo/kod/build/E2E kanıtı ve çalışan otomasyon doğrulanmamıştır.

[Kaynak sentezi](sources/DETAILED_SOURCE_SYNTHESIS.md) · [Zaman çizelgesi](TIMELINE_VE_KARARLAR.md)
