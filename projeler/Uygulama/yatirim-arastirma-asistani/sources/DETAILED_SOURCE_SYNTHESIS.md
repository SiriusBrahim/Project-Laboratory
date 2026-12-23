# Ayrıntılı Kaynak Sentezi — Yatırım Araştırma Asistanı

## Kaynak künyesi
- Tarih: 2026-04-07
- Kaynak: `conversations-000.json`
- Mesaj: 2
- conversation_id:
  - `69d4fdb5-d36c-832e-bca0-c026078e4ac9`

## Ürün hedefi ve kronoloji
Kullanıcı yatırım araştırma asistanı geliştirdiğini belirtti. Yanıt mevcut Orchestrator'ı fiyat, temel veri, makro ve haber toplayan; teknik sinyal/sentiment üreten ve skor bazlı sıralama yapan bir omurga olarak değerlendirdi. generate_ai_analysis yalnızca rapor yazıyor; karar ve konuşma katmanı eksik görüldü.

## Teknik / tasarım sentezi
## Kaynakta görülen mevcut katmanlar
Data layer fonksiyonları: fetch_bulk_price_data, fetch_bulk_fundamental_data, fetch_macro_data, fetch_news_for_ticker. Analysis layer: analyze_bulk_data, generate_trading_signals, sentiment scoring ve score-based ranking. generate_ai_analysis() rapor yazıyor; ancak kullanıcıyla etkileşim kurmuyor ve karar motoru olarak görülmüyor. Kodun kendisi dışa aktarım metninde yok; bunlar sohbet yanıtında yapılan mimari gözlemlerdir.

## Önerilen eksik katman
Decision Engine + Conversational Layer. Kullanıcı “bu hisse neden düştü?” gibi soru sorabilmeli; agent ilgili fiyat, temel, makro, haber ve sinyal bağlamını toplayıp gerekçeli cevap üretmeli. Örnek InvestmentAgent, Orchestrator'dan top picks, signals, macro ve portfolio report alarak LLM context'i kurar; örnek kod öneridir, uygulanmış değildir.

## Explainability ve kullanıcı profili
Her varlık için toplam skor yanında teknik, temel, sentiment ve makro bileşenleri; RSI, değerleme ve haber akışı gibi gerekçe maddeleri gösterilmeli. Risk, vade, sektör tercihleri ve nakit oranı gibi kullanıcı profili alanları örnek olarak verildi; gerçek kullanıcı verisi değildir. Fiyat kırılımı, haber spike ve makro değişim gibi olaylarla reaktif bildirim önerildi. Sabit sentiment ağırlığının piyasa rejimine göre değişmesi fikri backtest edilmelidir.

## Sınırlama
Bu tek sohbetten ürünün repo eşlemesi, sağlayıcıları, test sonucu veya canlı portföy entegrasyonu çıkarılamaz. SaaS/kendi kullanım/otomatik işlem hedefi sorulmuş ancak yanıtlanmamıştır.

## Mevcut kararların özeti
Data pipeline ve scoring korunmalı. Decision Engine + Conversational Layer eklenmeli. Toplam skor teknik/temel/sentiment/makro katkılarına ayrılmalı. Kullanıcı risk, vade, sektör ve portföy bağlamı ancak kullanıcı kontrolüyle taşınmalı. Dinamik skor ağırlıkları backtest edilmeden üretime alınmamalı. Otomatik al/sat kararı yok.

## Açık işler
Repo ve Orchestrator'ı incele. Data contracts ve kaynak timestamp'lerini tanımla. Explainability breakdown oluştur. Salt-okunur InvestmentAgent context builder tasarla. Kullanıcı profilinin gizlilik ve onay modelini belirle. Rejim ağırlıklarını walk-forward backtest et. Olay bazlı bildirimleri test et.

## Kaynak sınırı
Bu belge, sohbet mesajlarının sentezidir; ham transkript veya uygulama kaynak kodu değildir. Görsel, ekli dosya, CSV, kod ve diğer ikili payload'lar JSON metin dökümünde eksik olabilir. Sohbet içinde bildirilen komut çıktıları bağımsız çalıştırma doğrulaması sayılmaz.
