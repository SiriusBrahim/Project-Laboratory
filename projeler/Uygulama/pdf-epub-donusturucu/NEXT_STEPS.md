# Sonraki Adımlar

## P0 — Satır başı karakter hatasının kök neden analizi
1. Güncel `app.py`, servis modülleri, örnek PDF ve hatalı EPUB'ı aynı sürümden edin.
2. Hatanın görüldüğü sayfa/sayfaları belirle; PDF'nin tek geniş spread mi yoksa iki ayrı sayfa mı olduğunu sapt.
3. Aynı sayfa için PyMuPDF `get_text("text")`, `get_text("blocks")`, `get_text("dict")` çıktıları ile OCR ham çıktısını ayrı ayrı kaydet.
4. Bozuk karakterlerin ilk kez hangi aşamada belirdiğini bul: PDF çıkarımı, OCR, normalizasyon veya EPUB/XHTML.
5. Yalnızca kanıtlanan kök nedene yönelik düzeltme yap; önceki iki başarısız genel temizleme yöntemini tekrarlama.
6. Aynı örnek PDF'yi yeniden dönüştürerek regresyon testi yap.

## P1 — EPUB üretim motoru
- Kapak dosyasını gerçekten kopyala; OPF manifest ve cover metadata kaydını ekle.
- XHTML/XML uyumluluğu ve metadata escaping uygula.
- Bölüm ayrıştırmada ilk başlık öncesindeki metni kaybetme.
- Gerçek bölüm adlarını navigasyona aktar.
- EPUBCheck ve en az iki farklı okuyucuda doğrula.

## P2 — Dosya ve metadata yönetimi
- Her PDF için bağımsız başlık, yazar, kapak ve diğer metadata alanları sağla.
- İsteğe bağlı toplu metadata uygulamasını ayrı kullanıcı eylemi yap.
- Güvenli dosya adı, benzersiz çıktı adı, uzantı/içerik doğrulaması ve hata raporlamasını test et.

## P3 — Genişleme
- Önce ortak normalize belge modelini tasarla.
- DOCX, TXT, HTML ve Markdown girişlerini; EPUB, DOCX, PDF, HTML ve TXT çıkışlarını ayrı kapsam maddeleri olarak planla.
- Bu yeni formatlara P0 ve P1 doğrulanmadan başlanmamalıdır.
