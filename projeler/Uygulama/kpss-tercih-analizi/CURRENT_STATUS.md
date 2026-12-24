# Mevcut Durum

## Kaynaklardan doğrulanabilenler
- Proje, KPSS merkezi yerleştirme tercihleri için Excel/Google E-Tablolar tabanlı kişisel analiz otomasyonudur.
- Temel veri kaynakları ÖSYM kadro/pozisyon tablosu ve nitelik kodları/açıklamalarıdır.
- 4503 ve 4001, yalnızca ilk denemedeki kişisel örnek kodlardır; genel sistem kullanıcı tarafından girilecek değişken kodları desteklemelidir.
- Bütün NİT sütunları taranmalı, sütun adedi sabitlenmemeli ve mezuniyet filtresi OR mantığıyla çalışmalıdır.
- Mezuniyet kodları çıkarıldıktan sonra kalan nitelik kodları özel koşul olarak ele alınmalıdır. Cinsiyet kodları da özel koşuldur.
- Kullanıcı ilk denemede 111, daha sonraki uygunluk filtresinden sonra 100 satır kaldığını bildirmiştir.
- P1 kullanıcının puanını girdiği hücre, P sütunu yüzde/puanlama çıktısı olarak denenmiştir.
- İl E, ilçe F sütunlarıdır. P/Q/R sütunlarının mevcut verilerine dokunulmaması istenmiştir.

## Doğrulanmamış veya tarihsel kalanlar
- Çalışma kitabının güncel sürümü ve Google Sheets bağlantısının bugün erişilebilir/çalışır olduğu bu arşiv işlemi sırasında test edilmedi.
- “Hayır” seçiminin nihai listeden satır çıkarmaması sorununun sonradan kesin giderildiği kanıtlanmadı.
- 100 satırlık listenin bugünkü güncel tercih listesi olduğu varsayılmamalıdır.
- Tüketici Hakem Heyeti Raportörü için 80 puan kullanımı, yalnızca kullanıcının deneme hesabındaki varsayımıdır; resmî geçmiş taban puanı değildir.
- Geçmiş taban/tavan puanlarının ve yerleşme yüzdelerinin doğruluğu bağımsız veri/istatistik testiyle teyit edilmemiştir.
- İl/ilçe katsayı modelinin tamamlandığı veya tüm eşleşmelerin doğrulandığı kanıtlanmamıştır.

## Güvenli durum tanımı
Excel tabanlı filtreleme ve sıralama iş akışı tasarlanmış ve kullanıcı tarafından denenmiştir. Çalışma kitabının son formül durumunun hatasız olduğu veya yüzde çıktılarının gerçek yerleşme olasılığı verdiği iddia edilemez.
