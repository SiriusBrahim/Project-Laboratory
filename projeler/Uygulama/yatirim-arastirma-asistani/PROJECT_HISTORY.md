# Proje Geçmişi

## 07.04.2026 — Mevcut mimari değerlendirmesi
Kullanıcı bir yatırım araştırma asistanı geliştirdiğini belirtti. Sohbet yanıtı, mevcut Orchestrator'ı fiyat, temel veri, makro ve haber toplayan; teknik sinyal/sentiment üreten ve skor bazlı sıralama yapan bir omurga olarak değerlendirdi.

## Sohbette anılan fonksiyonlar
Data layer: `fetch_bulk_price_data`, `fetch_bulk_fundamental_data`, `fetch_macro_data`, `fetch_news_for_ticker`. Analysis layer: `analyze_bulk_data`, `generate_trading_signals`, sentiment scoring ve score-based ranking. `generate_ai_analysis()` rapor yazan katman olarak tanımlandı. Kod dışa aktarımda bulunmadığından bu, sohbet içi mimari tarifidir; bağımsız kod incelemesi değildir.

## Önerilen genişleme
Decision Engine + Conversational Layer; kullanıcı sorusuna göre bağlam toplama, gerekçeli açıklama, skor breakdown ve olay bazlı bildirimler.

## Kaynak
conversation_id: 69d4fdb5-d36c-832e-bca0-c026078e4ac9 (07.04.2026). Tek kısa sohbet; hedef kullanıcı türü ve ürün dağıtım modeli açık kalmıştır.
