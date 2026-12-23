# Sonraki Adımlar

1. Gerçek repo ve Orchestrator kodunu inceleyerek sohbet içinde tarif edilen fonksiyonların varlığını/doğruluğunu kontrol et.
2. Her veri sağlayıcısı için data contract, timestamp, timezone, gecikme, eksik veri ve lisans bilgisini kaydet.
3. Skor üretimini teknik/temel/sentiment/makro bileşenlerine ayır; her katkının gerekçesini raporla.
4. Salt-okunur InvestmentAgent context builder tasarla; veri erişimini ve kullanıcı profilini açık izinle sınırla.
5. Kullanıcı risk/vade/sektör tercihlerinin saklama, güncelleme ve silme modelini tanımla.
6. Dinamik rejim ağırlıklarını walk-forward backtest ve out-of-sample test olmadan üretime alma.
7. Look-ahead bias, survivorship bias, veri boşluğu ve olay bildirimi için test senaryoları hazırla.
8. Ürün hedefini (kişisel kullanım/SaaS) ve otomatik işlem dışı sınırını ürün dokümanında sabitle.

**Kabul ölçütü:** Backtest kanıtı ve veri kalitesi ölçümü olmadan skorların öngörü gücü iddia edilmemelidir.
