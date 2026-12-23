# Kararlar ve Tasarım İlkeleri

- PDF→EPUB temel senaryo; ileride ortak normalize belge modeliyle format çeşitlendirme fikri.
- OCR fallback, çift sayfa tespiti ve garbage-text algılama mevcut çekirdek yaklaşım olarak raporlandı.
- Uzun OCR/PDF işlemleri için background job, job_id, status polling ve download akışı önerildi.
- EPUB sayfa başlıklarıyla bölünmüş ham OCR dump olmamalı; flow-based semantik HTML, gerçek bölüm başlıkları ve bölüm başına XHTML hedeflenmeli.
- CSS ile paragraf girintisi, satır aralığı, serif fallback ve başlık hiyerarşisi tanımlanmalı.
- Tesseract/Poppler yolları config/environment üzerinden yönetilmeli.
- epub_builder.py taslağının uygulamaya entegre edildiği doğrulanmadı.

## Kanıt ayrımı
Kullanıcı gereksinimleri, asistan önerileri ve sohbet içinde bildirilen durumlar ayrıntılı sentezde ayrıştırılmıştır. Öneri, uygulanmış karar olarak yorumlanmamalıdır.
