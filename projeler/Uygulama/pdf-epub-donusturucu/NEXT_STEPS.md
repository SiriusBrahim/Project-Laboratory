# PDF → EPUB Dönüştürücü — Sonraki Adımlar

## Öncelik 1 — Sayfa başı karakter hatasının kök nedenini bul
1. Güncel `app.py`, `services/` ve `utils/` kaynaklarını edin ve sürümünü belirle.
2. `kitaptest.pdf` dosyasını yeniden aç; sorunlu sayfa(lar)ı kaydet.
3. Aynı sayfalar için `page.get_text("text")`, `page.get_text("blocks")` ve `page.get_text("dict")` çıktısını karşılaştır.
4. OCR engine'in ham çıktısını aynı sayfalarla karşılaştır.
5. PDF'nin tek geniş tarama mı yoksa ayrı iki sayfa mı olduğunu belirle; gerekiyorsa spread ayrımını değerlendir.
6. Bozulmanın extractor, OCR, normalizasyon veya EPUB/XHTML aşamalarından hangisinde oluştuğunu kanıtla.
7. Yalnızca doğrulanmış kök nedene yönelik düzeltme yap ve aynı örnekle regresyon testi uygula.

**Önemli:** Kısa paragraf birleştirme ve görünmez karakter temizleme denemeleri daha önce sonuç vermemiştir; ham veri analizi yapılmadan bunları yeniden deneme.

## Öncelik 2 — EPUB builder taslağını güvenli ve uyumlu hâle getir
- İlk `h1` öncesindeki içeriği koruyan bölüm ayrıştırma.
- XML/XHTML uyumluluğu ve metadata escaping.
- Kapak görselini EPUB'a kopyalama ve manifest/metadata kaydı.
- Gerçek bölüm adları ve navigasyon.
- EPUBCheck ve farklı okuyucularda test.

## Öncelik 3 — Dosya bazlı metadata
- Her PDF için başlık, yazar, kapak ve diğer metadata alanları.
- İsteğe bağlı toplu metadata uygulama.
- Kapak yükleme koşulundaki `cover_path` mantık hatasını düzeltme.
- Aynı başlıklı dosyalarda çıktı adı çakışmasını önleme.

## Öncelik 4 — Güvenlik ve operasyonel sağlamlık
- Güvenli dosya adı üretimi ve dosya türü doğrulaması.
- Parola korumalı PDF davranışını test etme.
- Hata raporlama ve logger kullanımını tutarlı hâle getirme.
- Geçici dosya temizliğini doğrulama.

## Öncelik 5 — Çok formatlı dönüşüm mimarisi
Önce PDF → EPUB kalitesi kararlı hâle getirilmeli. Sonrasında ortak normalize belge modeli ve ayrı input/output adaptörleri tasarlanmalı. DOCX, TXT, HTML ve Markdown girişleri; EPUB, DOCX, PDF, HTML ve TXT çıktıları öneri listesidir, kesin kapsam kararı değildir.
