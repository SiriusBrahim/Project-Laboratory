# PDF → EPUB Dönüştürücü

Python/Flask tabanlı, PDF dosyalarını EPUB'a dönüştürmeyi hedefleyen web uygulaması. Kaynak sohbetlerde PDF metin çıkarma, OCR fallback, HTML temizleme, bölüm tespiti, arka plan job yönetimi ve ZIP indirme akışı tanımlanmıştır.

## Proje kapsamı
- Mevcut ana kullanım: PDF → EPUB.
- Uzun vadeli hedef: ortak normalize belge modeli üzerinden birden fazla giriş/çıkış formatını desteklemek.
- Kalite hedefleri: profesyonel EPUB tipografisi, doğru bölüm/paragraf yapısı, Türkçe karakterler, OCR ve çoklu PDF desteği.

## Öncelikli açık sorun
Yan yana iki kitap sayfası içeren PDF'lerde EPUB çıktısında sayfa başlangıçlarında görülen anlamsız karakterlerin kaynağı henüz bulunmamıştır. Önceki iki genel metin temizleme denemesi sorunu çözmemiştir. Ham PDF metni, blok/koordinat verisi ve OCR çıktısı karşılaştırılmadan yeni temizleme kuralı eklenmemelidir.

## Kaynaklar
- [ChatGPT dışa aktarım kaynak envanteri](sources/chatgpt-export-source-index.md)
- [23.12.2026 ayrıntılı kaynak sohbet arşivi](sources/2026-12-23-pdf-epub-donusturucu-kaynak-sohbet-arsivi.md)

## Durum notu
Bu klasör proje arşividir; güncel kod deposu veya yerel çalışma ağacı bu işlem sırasında doğrulanmamıştır. Kaynak sohbetlerde mevcut olduğu belirtilen özellikler, güncel sürümde çalıştıkları anlamına gelmez.
