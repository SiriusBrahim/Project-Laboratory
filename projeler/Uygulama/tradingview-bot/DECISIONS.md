# Kararlar ve Tasarım İlkeleri

## Kaynakta belirtilen tasarım kararları
- Browser otomasyonu için Playwright tercih edilmiştir.
- LLM doğrudan tıklama/eylem üretmez; typed ScreenerPlan oluşturur.
- Plan, Filter Manifest whitelist ve validator üzerinden geçmeden çalıştırılmaz.
- Risk Guard ve salt-okunur kullanım temel güvenlik sınırıdır.
- CAPTCHA veya anti-bot mekanizmalarını aşma yoktur.
- Provider abstraction, tablo okuyucu ve CSV/JSON dışa aktarımı mimariye dahildir.
- Otomatik emir verme kapsam dışıdır.

## Yol haritası; tamamlanmış karar/iş değildir
Scoring, reporting, scheduler, watchlist, notifications, CLI/Streamlit, desktop ve API/web paneli full ürün kapsamı olarak önerilmiştir.

## Açık kararlar
İzinli veri sağlayıcıları, TradingView şartlarına uygun otomasyon sınırı, kullanıcı onayı gerektiren eylemler, LLM sağlayıcı/fallback ve scheduler çalışma ortamı netleştirilmelidir.
