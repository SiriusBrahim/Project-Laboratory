# PDF → EPUB Dönüştürücü — Kararlar ve Tasarım Kayıtları

## Kullanıcı hedefleri ve tercihleri
- EPUB çıktısı profesyonel görünmeli; paragraf ve bölüm yapısı bozulmamalıdır.
- PDF kaynaklı anlamsız karakterlerin kök nedeni bulunmalıdır.
- Çoklu PDF yükleme desteklenmelidir.
- Her kitabın metadata bilgilerini bağımsız yönetebilmesi önemlidir.
- İleride farklı dosya türleri arasında dönüşüm desteklenmesi değerlendirilmelidir.
- Sorun çözülmeden yeni özelliklere geçilmemeli; öneriler uygulanabilir dosya/kod değişiklikleriyle açıklanmalıdır.

## Kaynak sohbette bildirilen teknik durum
- Kaynak `app.py` içinde metadata alanları ortaktır; birden fazla dosya için dosya bazlı metadata uygulanmıyor.
- Kapak kaydetme kodunda `cover_path` başlangıçta `None` olduğu hâlde `if cover_path and book_cover.filename` kontrolü yapıldığı için koşulun sağlanmadığı belirtilmiştir.
- Özel `epub_builder.py` bir taslaktır; entegre edilmiş veya üretim ortamında doğrulanmış değildir.

## Öneriler — kesinleşmiş kullanıcı kararı değildir
- Her PDF'nin varsayılan olarak ayrı kitap ve ayrı metadata kaydı olması.
- İsteğe bağlı toplu metadata uygulama seçeneği.
- Giriş → Extractor → Normalize Document → Formatter/Exporter mimarisi.
- İlk aşamada DOCX, TXT, HTML ve Markdown girişleri; EPUB, DOCX, PDF, HTML ve TXT çıktıları.
- MOBI/AZW3 desteğinin daha sonraki aşamaya bırakılması.

## Açık teknik kararlar
- PDF spread/yan yana sayfa algılamasının nasıl yapılacağı.
- PDF metin çıkarma ile OCR arasında hangi koşullarda seçim yapılacağı.
- Normalize belge modelinin veri şeması.
- EPUB 2 veya EPUB 3 hedefi ve okuyucu uyumluluk matrisi.
- Dosya başına metadata arayüzü ve toplu uygulama davranışı.
- Güvenli dosya adı, dosya türü doğrulaması ve çıktı adı çakışma politikası.

## Başarısız/sonuçsuz denemeler
- 1–3 karakterlik paragrafı sonraki paragrafla birleştirme yöntemi sorunu çözmemiştir.
- Paragraf başındaki görünmez Unicode/kontrol karakterlerini temizleme yönteminin başarılı olduğu doğrulanmamıştır.
Bu yöntemler doğrulanmış çözüm olarak tekrar uygulanmamalıdır.
