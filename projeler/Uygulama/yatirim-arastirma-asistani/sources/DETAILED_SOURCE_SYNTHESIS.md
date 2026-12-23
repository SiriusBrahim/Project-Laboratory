# Ayrıntılı Kaynak Sentezi — Yatırım Araştırma Asistanı

## Kaynak
2026-04-07 Yatırım Araştırma Asistanı, 69d4fdb5-d36c-832e-bca0-c026078e4ac9, 2 mesaj.

## Kullanıcı talebi
Kullanıcı yalnızca yatırım araştırma asistanı geliştirdiğini belirtti. Asistan, Orchestrator kodunu incelediğini söyleyerek mimari değerlendirme yaptı; kod veya repo adresi dışa aktarımda görünmüyor.

## Sohbette rapor edilen mevcut katmanlar
Data: fetch_bulk_price_data, fetch_bulk_fundamental_data, fetch_macro_data, fetch_news_for_ticker. Analysis: analyze_bulk_data, generate_trading_signals, sentiment scoring, score-based ranking. AI: generate_ai_analysis() rapor yazıyor ancak kullanıcı etkileşimi/karar katmanı zayıf. Bunlar asistanın raporudur, bu arşiv çalışmasında bağımsız doğrulama yapılmadı.

## Önerilen intelligence katmanı
Decision Engine + Conversational Layer. Kullanıcı “Bu hisse neden düştü?” diye sorabilir; agent normalize fiyat/temel/makro/haber verisi ve sinyallerle kaynaklı cevap üretir. Örnek InvestmentAgent, top picks, signals, macro ve portfolio report bağlamını toplar; örnek kod taslaktır.

## Explainability ve kişiselleştirme
Toplam puan yanında teknik, temel, sentiment ve makro alt skorları; RSI, değerleme ve haber akışı gibi gerekçeler. Risk, vade, sektör ve nakit oranı örnek profil alanlarıdır; gerçek kullanıcı verisi değildir. Fiyat kırılımı/haber yoğunluğu/makro değişim için event-driven bildirim önerilmiştir. Sabit sentiment ağırlığının rejime göre değişmesi önerisi backtest edilmelidir.

## Açık sorular
Kişisel kullanım mı, SaaS mı, otomatik işlem mi? Veri kaynakları/lisanslar nedir? Portföy bağlamı nasıl saklanır? Agent araç izinleri nelerdir? Skor kalibrasyonu hangi benchmark ile ölçülür? Kaynaklarda yanıt yok.

## Kaynak sınırı
Bu belge sohbet ve ilişkilendirilmiş eklerin sentezidir; ham transkript değildir. Önerilen mimari/kod, bağımsız repo veya test kanıtı olmadan uygulanmış sayılmaz.
