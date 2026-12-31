# Android Icon Pack Oluşturucu

- **Tür:** Android launcher icon pack / görsel varlık paketi
- **Durum:** Konsept ve üretim iş akışı taslağı

## Amaç

Android cihazlarda kullanılabilecek, tutarlı bir ikon ailesi tasarlamak ve bunu desteklenen launcher'lara uygun paket olarak sunmak.

## Üretim Akışı

1. Görsel tema ve ikon metaforları belirlenir.
2. Grid, safe zone, stroke, köşe yarıçapı ve gölge kuralları tanımlanır.
3. Her uygulama için aynı optik ağırlıkta vektör ikonlar hazırlanır.
4. Adaptive icon foreground/background varyantları üretilir.
5. Önizleme sayfası ve launcher uyumluluk listesi oluşturulur.
6. Android icon pack uygulaması ve desteklenen launcher entegrasyonu hazırlanır.

## Teknik Kapsam

- SVG master dosyaları.
- PNG/WebP dışa aktarma presetleri.
- Icon pack metadata ve launcher uyumluluk yapılandırması.
- İkon adı, paket adı ve asset eşleştirme manifesti.
- Otomatik boyut/alpha/safe-zone doğrulama aracı.

## Kalite Ölçütleri

- Küçük boyutlarda tanınabilirlik.
- Tek aile içinde tutarlı çizgi kalınlığı ve optik merkez.
- Açık/koyu ve farklı duvar kâğıtlarında kontrast.
- Adaptive icon kırpma alanında önemli şekillerin kaybolmaması.
- Lisanslı/özgün kaynak varlık kullanımı.

## Archive v2 kaynak kaydı

Önceki tek sohbetlik proje özeti ve kaynak referansı [`sources/`](./sources/) altında; tarihsel kaynak indeksi [`sources/ARCHIVE_README.md`](./sources/ARCHIVE_README.md) dosyasında korunur. Bu kayıt güncel ikon ailesi üretim taslağını veya PR #2 Gemini değerlendirmesini değiştirmez.
