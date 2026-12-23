# PDF → EPUB Dönüştürücü — Mevcut Durum

**Arşiv durumu:** Kaynak sohbet ve teknik devir kaydı mevcut.  
**Uygulama durumu:** Güncel kod tabanı bu arşiv işleminde doğrulanmadı.

## Kaynak sohbette bildirilen mevcut altyapı
- Flask web uygulaması.
- PDF yükleme ve PyMuPDF ile metin çıkarma.
- Görüntü ağırlıklı/bozuk metin için OCR fallback.
- BeautifulSoup tabanlı HTML temizleme.
- Bölüm tespiti.
- Arka plan thread/job yönetimi.
- Birden fazla EPUB çıktısını ZIP olarak indirme.
- Kaynak `app.py` içinde 500 karakterlik OCR karar eşiği ve 5001 port bilgisi.

Bu özellikler kaynak `app.py` incelemesinden aktarılmıştır; güncel çalışma ağacında yeniden test edilmemiştir.

## Açık teknik sorunlar
1. Yan yana iki kitap sayfası içeren PDF'lerde sayfa başlarında anlamsız karakterler görülüyor. Kök neden doğrulanmadı.
2. Kısa paragraf birleştirme yaklaşımının sorunu çözmediği kullanıcı tarafından bildirilmiştir.
3. Görünmez Unicode/kontrol karakteri temizleme yaklaşımının başarılı olduğu doğrulanmamıştır.
4. Özel EPUB builder taslağında kapak dosyasının pakete eklenmesi, XML escaping, XHTML uyumluluğu, bölüm ayırma ve navigasyon konuları eksiktir.
5. Dosya bazlı metadata yönetimi mevcut `app.py` açıklamasında bulunmuyor.
6. Çok formatlı dönüşüm henüz mimari öneri aşamasındadır.

## Doğrulama sınırı
- `kitaptest.pdf` ve `deneme1.epub` bu arşiv işleminde yeniden açılamamıştır.
- OCR, text cleaner, chapter detector ve web arayüzü modüllerinin tam kaynakları doğrulanmamıştır.
- EPUBCheck veya gerçek okuyucu uyumluluk testi sonucu bulunmamaktadır.
- Bu nedenle builder'ın üretime hazır olduğu veya karakter sorununun çözüldüğü söylenemez.
