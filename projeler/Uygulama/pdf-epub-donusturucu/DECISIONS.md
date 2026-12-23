# Kararlar ve Tasarım İlkeleri

## Kullanıcı gereksinimleri / bildirilen tercihler
- Ana senaryo PDF → EPUB dönüşümüdür.
- EPUB çıktısı profesyonel tipografi, doğru paragraf akışı ve semantik bölüm yapısı sunmalıdır.
- Yan yana iki sayfa içeren PDF'lerde sayfa başındaki bozuk karakterler görmezden gelinmemeli; kök neden bulunmalıdır.
- Çoklu PDF yüklemede her dosyanın başlık, yazar ve kapak bilgisi bağımsız yönetilebilmelidir.
- Yeni özelliklere geçmeden önce kritik karakter hatası çözülmelidir.
- Teknik çözüm, değiştirilecek dosya ve entegrasyon noktalarıyla uygulanabilir biçimde sunulmalıdır.

## Tasarım önerileri; uygulanmış karar sayılmaz
- Uzun OCR işlemleri için background job, job_id, polling ve download yaşam döngüsü.
- PDF analiz, OCR, metin temizleme ve EPUB üretimini ayrı modüllere ayırma.
- Flow-based semantik HTML, gerçek bölüm başlıkları ve bölüm başına XHTML.
- Normalize document/HTML ara katmanı üzerinden farklı giriş/çıkış formatları.
- EPUBCheck ve birden fazla okuyucuda doğrulama.

## Teknik bulgular
- Önceki iki genel temizleme yaklaşımı (kısa paragraf birleştirme; görünmez/kontrol karakteri temizliği) sorunu çözmemiştir.
- Kaynak `app.py` içindeki kapak kaydetme koşulu `cover_path = None` sonrasında `if cover_path and book_cover.filename` kontrolü yaptığı için çalışmaz. Bu bulgu kaynak arşivdeki kod parçasına dayanır; güncel sürümde tekrar kontrol edilmelidir.
- EPUB builder taslağının kapak dosyasını EPUB paketine kopyalaması ve OPF manifest/kapak metadata kaydı eksiktir.
- Taslakta XML escaping, XHTML geçerliliği, ilk başlık öncesi içerik ve gerçek bölüm navigasyonu sorunları vardır.

## Açık kararlar
- Spread tespiti: PDF tek geniş sayfa mı, yoksa iki ayrı sayfa mı içeriyor? Önce bu belirlenmelidir.
- Dosya bazlı metadata arayüzü ve isteğe bağlı toplu uygulama davranışı.
- EPUB 2.0 mı EPUB 3 mü hedeflenecek?
- DOCX/TXT/HTML/Markdown giriş ve PDF/DOCX/HTML/TXT çıkış kapsamı.
