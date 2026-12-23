# Proje Geçmişi

## 25.01.2026 — İlk teknik inceleme
Kullanıcı Flask/Python tabanlı PDF→EPUB uygulamasını ve örnek dosyaları paylaştı. `app.py` içindeki PDF analiz, OCR fallback, metin temizleme, bölüm tespiti, EPUB üretimi ve job akışı ele alındı. EPUB görünümü profesyonel bulunmadı; özel `epub_builder.py` taslağı önerildi. Entegrasyon ve kalite testi doğrulanmadı.

## 25.01.2026 — PDF metnindeki bozulma ve çoklu dosya
Yan yana kitap sayfaları içeren PDF'lerde sayfa başlangıçlarında anlamsız karakterler bildirildi. Kısa paragraf birleştirme ve görünmez karakter temizleme önerileri sorunu çözmedi. Kök neden analizi yapılmadan yeni regex eklenmemesi gerektiği kaydedildi. Çoklu PDF için dosya bazlı metadata ve isteğe bağlı toplu uygulama önerildi; mevcut kodda alanların ortak kullanıldığı raporlandı.

## 23.12.2026 — Ayrıntılı kaynak arşivi
Kaynak sohbet arşivi, teknik akışa ek olarak `app.py` içindeki kapak kaydetme koşulunun erişilemez olduğunu ve EPUB builder taslağındaki kapak paketleme, XML/XHTML ve bölüm ayrıştırma eksiklerini kaydetti. Bunlar güncel kodda yeniden doğrulanması gereken kaynak bulgularıdır.

## Kaynak sınırı
Bu geçmiş, dışa aktarım sentezi ve kaynak sohbet arşivini birleştirir. Uygulamanın güncel deposu veya ekli PDF/EPUB dosyaları bu belgeyle yeniden denetlenmiş sayılmaz.
