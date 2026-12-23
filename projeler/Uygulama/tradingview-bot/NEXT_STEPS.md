# Sonraki Adımlar

1. Kaynak sohbetinde anılan ekli plan dosyalarını yeniden temin edip mevcut planla karşılaştır.
2. TradingView kullanım koşulları, otomasyon sınırları ve veri lisansını incele; izinli provider seçeneklerini belirle.
3. ScreenerPlan için typed schema, Filter Manifest ve validator testleri oluştur.
4. Risk Guard içinde salt-okunur eylem izin listesini uygula; emir/hesap işlemi yollarını dışla.
5. Playwright agent için gözlemlenebilirlik, timeout, retry, selector fallback ve kaynak kullanım limitlerini tanımla.
6. Table Reader ve CSV/JSON export için fixture tabanlı testler yaz.
7. Scoring ve raporlamayı ayrı modüller olarak doğrula.
8. Scheduler/notification eklenecekse idempotent job, retry ve hata kurtarma davranışını test et.

**Kabul ölçütü:** Kod, lisans/uyumluluk kontrolü ve otomasyon testleri kanıtlanmadan ürün çalışıyor veya tamamlandı olarak işaretlenmemelidir.
