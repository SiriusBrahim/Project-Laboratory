# Ayrıntılı Kaynak Sentezi — PDF → EPUB Dönüştürücü

## Kaynak künyesi
- Tarih: 2026-01-25
- conversation_id: 6976342f-6f94-8327-a98d-c8f1c5114afd
- Mesaj sayısı: 16

## Ürün hedefi ve kronoloji
Kullanıcı PDF→EPUB web uygulamasını ve örnek PDF'i sundu. İlk değerlendirmede app.py'nin çok fazla sorumluluk taşıdığı; OCR fallback, PDF analiz, metin temizleme, EPUB üretimi ve UI'nin modülerleştirilmesi önerildi. Dönüştürülmüş EPUB'un amatör görünümü tartışıldı; sorun HTML→EPUB üretim katmanında teşhis edildi. Kullanıcı profesyonel EPUB üreten epub_builder.py taslağı istedi.

## Kaynak sentezi
## İlk değerlendirme
Sohbette app.py ve örnek PDF incelendiği belirtildi. Çekirdekte OCR fallback, çift sayfa tespiti, garbage-text algılama ve metin temizleme bulunduğu raporlandı; mevcut repo burada yeniden incelenmedi.

## Mimari öneriler
app.py yalnızca Flask routing/orchestration taşımalı. PDF analyzer, OCR engine, text cleaner ve epub builder ayrı servis modülleri olmalı. CPU-bound işler request'i bloke etmemeli; background job, job_id, status polling ve download endpoint'i önerildi. Logging kullanılmalı; Tesseract/Poppler yolları environment/config üzerinden gelmeli.

## EPUB yayıncılık kalitesi
Kullanıcı EPUB görünümünü profesyonel bulmadığını bildirdi. Sorun; sayfa başlıklarıyla bölünmüş ham OCR dump, CSS eksikliği, semantik bölüm yapısının olmaması ve tek XHTML dosyasına yığılma olarak teşhis edildi.
- Sayfa 1 vb. başlıklar kaldırılmalı.
- Bölüm başlıkları heuristik/regex ile tespit edilmeli; metin akış bazlı olmalı.
- Özel EPUB CSS: satır aralığı, paragraf girintisi, ilk paragraf, başlık boşlukları ve sayfa kırımları.
- Bölüm başına XHTML ve düzgün metadata.
- epub_builder.py taslağı bu ihtiyaçlara yanıt olarak hazırlandı; entegrasyon/test sonucu yok.

## UX önerileri
Hero + drag/drop upload; opsiyonel başlık/yazar/kapak; OCR dili ve çift sayfa ayarları; gerçek ilerleme; EPUB hazır ekranı, indirme ve tekrar dönüştürme; büyük PDF ve tahmini süre uyarısı.

## Kritik açık sorun
Yan yana iki kitap sayfası içeren PDF'lerin EPUB çıktısında sayfa başlarında anlamsız karakterler görülmesi, iki genel temizleme denemesine rağmen çözülmemiştir. Ham metin, koordinat/blok sırası ve OCR çıktısı karşılaştırılmadan yeni regex eklenmemelidir.

## Kaynak sınırı
Kaynak sohbette dosyaların incelendiği ve app.py içeriğine erişildiği belirtilir. epub_builder.py taslağının entegrasyonu veya üretilen EPUB'un kalite testleri doğrulanmamıştır. Proje klasöründeki 23.12.2026 tarihli ek kaynak arşivi daha geniş teknik notlar içerir.

## Kararlar
- PDF→EPUB temel senaryo; ileride ortak normalize belge modeliyle format çeşitlendirme fikri.
- OCR fallback, çift sayfa tespiti ve garbage-text algılama mevcut çekirdek yaklaşım olarak raporlandı.
- Uzun OCR/PDF işlemleri için background job, job_id, status polling ve download akışı önerildi.
- EPUB sayfa başlıklarıyla bölünmüş ham OCR dump olmamalı; flow-based semantik HTML, gerçek bölüm başlıkları ve bölüm başına XHTML hedeflenmeli.
- CSS ile paragraf girintisi, satır aralığı, serif fallback ve başlık hiyerarşisi tanımlanmalı.
- Tesseract/Poppler yolları config/environment üzerinden yönetilmeli.
- epub_builder.py taslağının uygulamaya entegre edildiği doğrulanmadı.

## Açık işler
1. Güncel app.py, epub_builder.py ve örnek PDF/EPUB dosyalarını aynı sürüm üzerinden al.
2. EPUBCheck ve birden fazla okuyucuda test et.
3. Yan yana iki sayfa içeren PDF'lerde ham metin, koordinat/blok sırası ve OCR çıktısını karşılaştır; anlamsız karakterlerin kök nedenini bul.
4. Sayfa başlıklarını kaldır; bölüm tespiti ve XHTML split seviyesini gerçek kitaplarda test et.
5. Background job, ilerleme, iptal, hata ve indirme yaşam döngüsünü uygula.
6. OCR dili, metadata, kapak, çoklu PDF ve dosya güvenliği testleri ekle.

## Kaynak sınırı
Bu belge, ChatGPT dışa aktarımındaki metin mesajlarının sentezidir; ham transkript veya uygulama kaynak kodu değildir. Ekli dosyaların ikili içeriği JSON metninde tam olarak bulunmayabilir.
