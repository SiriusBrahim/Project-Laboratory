# PDF → EPUB Dönüştürücü — Proje Geçmişi

## Kaynak geçmişi

### 2026-01-25 — ChatGPT dışa aktarımındaki ilk kayıt
Mevcut proje arşivinde daha önce kaydedilmiş “Web Uygulaması Tavsiyeleri” sohbeti, PDF → EPUB projesinin başlangıç kaynaklarından biri olarak listelenmiştir. Bu kayıt yalnızca sohbet envanteridir; tam transkript değildir.

### 2026-12-23 — Ayrıntılı teknik devir arşivi
Kullanıcı, EPUB görünümünün profesyonelleştirilmesi, PDF sayfa başlangıçlarında anlamsız karakterler, çoklu PDF metadata yönetimi ve çok formatlı dönüştürme hedeflerini içeren 17 bölümlük kaynak arşivi sağlamıştır.

Bu kayıtta:
- `app.py` içeriğinden Flask endpoint'leri, PDF/OCR akışı, 500 karakter eşiği ve arka plan job/ZIP süreci aktarılmıştır.
- Özel `epub_builder.py` taslağının varlığı belirtilmiş; üretim ortamında entegre veya test edilmiş olmadığı özellikle kaydedilmiştir.
- Sayfa başlangıcındaki karakter hatası için iki önceki yaklaşımın sonuç vermediği bildirilmiştir.
- Her PDF için ayrı metadata ve isteğe bağlı toplu metadata önerilmiştir; uygulanmış özellik olarak kaydedilmemiştir.
- Normalize Document / HTML ara katmanı üzerinden çok formatlı dönüşüm mimarisi önerilmiştir; kesin kullanıcı kararı değildir.
- Mevcut uygulama dosyalarının tamamı ve yüklenmiş PDF/EPUB ikili içerikleri bu arşiv kapsamında yeniden doğrulanamamıştır.

## Kaynak sınırı
Bu tarihçe kaynak sohbet arşivlerine dayanır. Yerel çalışma ağacı, güncel kod deposu, dağıtım ve test sonuçları ayrıca doğrulanmadıkça tamamlanmış kabul edilmez.
