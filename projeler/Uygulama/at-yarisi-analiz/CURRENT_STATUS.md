# At Yarışı Analiz Programı - Mevcut Durum

## Sohbetteki son durum

- Kullanıcının temel hedefi geçmiş yaklaşık 20 günlük (sonra daha geniş tarih aralığı da konuşulan) yarış verisini inceleyip bugünkü/gelecek yarış için kazanma olasılığı en yüksek atı tahmin etmektir.
- Veri kaynağı arayışı Liderform, GitHub'da bulunan bir TJK API projesi ve daha sonra TJK'nin resmi günlük sonuç sayfası arasında ilerlemiştir. Kaynak ve çıkarma yöntemi konuşma içinde değişmiştir; nihai çalışan kaynak doğrulanmış değildir.
- Kullanıcı yarış/at alanlarını genişletmek, aynı tarihte birden fazla hipodrom/koşu hiyerarşisini saklamak, veri eksikliği ve bütünlüğünü düzeltmek, yeni verileri yeniden baştan indirmeden güncellemek ve atın geçmiş yarışları üzerinden artımlı performans hafızası oluşturmak istemiştir.
- Kullanıcı bahis/ROI hedefi yerine tahmin odaklı sistemi açıkça tercih etmiş; daha sonra tahmin çıktısının çok sayıda hipodrom/koşu yerine yalnızca bir tahmin ve bir sürpriz at verdiğini bildirmiştir.
- Son mesajda CSV'yi inceleyip SQL yapısı çıkarılması istenmiş; ChatGPT ilişkisel şema taslağı vermiştir. Şemanın CSV'ye göre doğrulanması veya uygulanması teyit edilmemiştir.

## Uygulanmış olduğu doğrulanmayanlar

- Sohbette script adları ve terminal çıktıları görünür; kaynak dosyalar, veri tabanı ve çalıştırma ortamı bu proje klasöründe yoktur.
- 6.773 yarış, 420 at gibi rakamlar sohbet içinde bildirilen/çıktı olarak aktarılan değerlerdir; burada bağımsız olarak denetlenmemiştir.
- Model başarısı, günlük çalıştırma, veri bütünlüğü ve çoklu hipodrom tahmin kapsamı güncel doğrulanmış durum değildir.

## Belirtilmemiş / Açık soru

- Kullanılacak nihai ve izinli veri kaynağı; gerçek kapsama, güncelleme sıklığı ve alan kalitesi.
- CSV eki içeriği, son SQL taslağının gerçek veriyle uyumu ve uygulanıp uygulanmadığı.
- Projenin 2026-02-14 sonrasındaki durumu. Gemini kaynağı bulunmamaktadır.

## Birleşik Sohbet Analizi (ChatGPT Eklendi)

- Ham sohbet kaynakları: Gemini `0`, ChatGPT `1`.
- Güncel karar ve özelliklerin kanıtı: `TIMELINE_VE_KARARLAR.md`.
- Bu bölüm, ham sohbet metninin tarihli ve dosya seviyesindeki kanıtına dayanır; bu dosya tek başına yeni bilgi üretmez.
- Belirtilmemiş mimari, içerik veya yol haritası maddeleri uydurulmamalıdır.<!-- 2026-12-26 Dokuman guncelleme kaydı -->

## Dış Kaynak Güncellemesi (2026-12-26)

- Dış kaynak dosyası sayısı: **0**.
- Kaynaklar: `sources/external_sources/` altında tutulur.
- Birebir kaynak kopyası ve SHA-256 kaydı: `sources/EXTERNAL_SOURCES.md`.
- Kaynak dosyaları ham sohbetleri değiştirmez; doğrulanmış ve eklenmiş kaynaklar harici kanıt olarak değerlendirilir.
