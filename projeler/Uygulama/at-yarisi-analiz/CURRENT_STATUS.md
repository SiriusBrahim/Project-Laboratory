# At Yarışı Analiz Programı — Mevcut Durum

## Ham sohbetten doğrulanan hedef ve kapsam

- Kullanıcı geçmiş yarış kayıtlarından öğrenerek bugünkü/gelecekteki yarışlarda kazanma olasılığı en yüksek atı tahmin etmek istedi.
- İlk 20 günlük veri hedefi daha sonra 200 güne, ardından 2024–2026 tarih aralığına uzanan veri denemelerine dönüştü; nihai tarih kapsamı belirlenmedi.
- Liderform, üçüncü taraf TJK API deposu ve TJK resmi yarış sonuçları sayfası konuşuldu. Nihai veri sağlayıcısı ve erişim yöntemi doğrulanmadı.
- Kullanıcı at ve yarış alanlarını genişletmek, atların yarış geçmişini kalıcı performans hafızası olarak kullanmak, son iki günden başlayarak artımlı güncelleme yapmak ve her yarış için ayrı tahmin sunmak istedi.
- Kullanıcı 13.02.2026 10:02'de bahis/ROI değil, yalnızca tahmin odaklı sistem istediğini açıkça belirtti.
- 14.02.2026 00:21'de canlı testte yalnızca bir tahmin ve bir sürpriz at döndüğünü; oysa birden fazla hipodrom ve çok sayıda koşu için ayrı sonuç beklediğini bildirdi. Bu hata çözülmüş olarak doğrulanmadı.
- 14.02.2026 19:05'te CSV'yi inceleyip SQL veri yapısı oluşturulmasını istedi.

## Dışa aktarım ek metadata'sı

ChatGPT JSON kaydında şu ekler bulunuyor:
- `tjk_turkish_only.db` — 77,615,104 byte; iki ayrı mesajda aynı dosya adı ve boyutla eklenmiş iki sürüm kaydı.
- `14.02.2026-TampaBayDownsABD-GunlukYarisSonuclari-TR.csv` — 7,766 byte; son CSV/SQL talebine eklenmiş.

Bu eklerin gerçek baytları erişilebilir ZIP içeriğinde veya GitHub proje klasöründe yoktur. Aynı dosya adı/boyutu, iki DB sürümünün byte-byte aynı olduğunu kanıtlamaz.

## Doğrulanmamış durum

- Sohbette 6.773 yarış, 774 tarih ve 9 hipodrom gibi veri tabanı çıktıları aktarılmıştır; mevcut veritabanı üzerinden bağımsız doğrulama yapılmadı.
- Script adları ve çalıştırma çıktıları sohbet içinde görünür; kaynak kodlar bu proje klasöründe bulunmuyor.
- Tahmin modeli, veri kalitesi, günlük scraper, artımlı güncelleme ve her koşu için sonuç üretme güncel/çalışır durumda kabul edilemez.
- CSV'ye göre SQL şemasının doğrulanması, gerçek CSV içeriği erişilebilir olmadığından yapılamadı.

## Kaynak sayımı

- 1 ChatGPT sohbeti; transcript metadata'sında 125 mesaj.
- Kaynak indeksi 122 metin mesajını sayar. JSON'da ayrıca boş ek taşıyıcı kaydı bulunduğundan JSON mapping düğüm sayısı farklıdır.
- Gemini doğrudan kaynak sohbeti yoktur.
