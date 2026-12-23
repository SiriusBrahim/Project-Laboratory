# Güncel Durum

**Kaynakta tarif edilen durum:** Veri toplama, analiz ve scoring omurgası mevcut olarak anlatılmıştır. Bu tarif kod deposundan bağımsız doğrulanmamıştır.

## Sohbette bildirilen mevcut katmanlar
- Fiyat, temel veri, makro veri ve haber toplama fonksiyonları.
- Toplu analiz, teknik sinyal üretimi, sentiment skoru ve sıralama.
- `generate_ai_analysis()` ile rapor üretimi.

## Eksik görülen katman
Kullanıcı sorularını yorumlayan, ilgili verileri toplayan ve gerekçeli yanıt oluşturan Decision Engine + Conversational Layer.

## Doğrulama sınırı
Tek sohbet dışında repo, test, sağlayıcı, canlı portföy veya dağıtım kanıtı yoktur. “Mevcut” olarak tarif edilen fonksiyonlar güncel kodda yeniden kontrol edilmelidir.

## Riskler
Kaynak timestamp/kalitesi, veri sağlayıcı lisansları, skor kalibrasyonu, look-ahead/survivorship bias, rejim değişiminde ağırlıkların bozulması ve kullanıcı profili gizliliği.
