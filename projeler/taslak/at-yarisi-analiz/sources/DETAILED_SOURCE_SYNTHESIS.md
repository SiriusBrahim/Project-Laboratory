# At Yarışı Analiz Programı — Ayrıntılı Kaynak Sentezi

## Kaynak kapsamı

- Tek doğrudan kaynak: ZIP içindeki `ham_sohbetler/chatgpt_2026-02-12_at-yar-s-analiz-program.md`; ham transkript GitHub proje klasörüne kopyalanmamıştır.
- Kaynak: ChatGPT, conversation ID `698dc8e8-feb4-832f-ae94-5cf4ac78425c`.
- Tarih: 12.02.2026–14.02.2026.
- Transkript metadata'sı: 125 mesaj; kaynak indeksi 122 metin mesajı sayar.
- Gemini sohbeti yoktur. Sohbet içinde Gemini önerilerinden bahsedilmesi, ayrı Gemini kaynak kaydı değildir.

## Proje akışı

### 1. Amaç ve veri kapsamı

Kullanıcı geçmiş yarış verilerini çekip inceleyen ve bugünkü/gelecek yarışlarda en yüksek kazanma olasılıklı atı belirleyen bir analiz programı istedi. İlk hedef son 20 gündü; daha sonra 200 günlük veri, 2024–2026 tarih aralığı ve tarihsel veri erişimi denemeleri konuşuldu. Nihai tarih kapsamı karara bağlanmadı.

### 2. Veri kaynağı ve toplama

Önce Liderform sonuç sayfası, ardından GitHub'daki `bilaleren/tjk-api` projesi, sonra TJK resmi günlük yarış sonuç sayfası değerlendirildi. Playwright, sayfa DOM'u, ağ istekleri, JSON endpoint'leri, token/auth ve daha sonra JSON tabanlı scraper yaklaşımları konuşuldu. Veri kaynağı ve erişim yöntemi sohbet içinde değişti; güncel, izinli ve kalıcı çalışan bir kaynak doğrulanmadı.

### 3. Yarış ve at veri modeli

Kullanıcı yarış ekranındaki at adı, derece, fark, ganyan, GP, HP, takı, start, jokey, kilo, yaş/renk/cinsiyet, antrenör/sahip, çıkış ve AGF alanlarını istedi; at detaylarının da eklenmesini belirtti. Aynı tarihte çoklu hipodrom/koşu bulunabileceği için tarih → hipodrom → koşu → at hiyerarşisi önemlidir.

### 4. Atın performans hafızası

Kullanıcı aynı atın önceki yarışlardaki bilgilerini sonraki yarışlarda tekrar kullanmayı; değişen yaş, kilo, jokey, derece, oran/AGF, start, fark ve HP gibi alanları karşılaştırmayı; iki yarış arasındaki dinlenme/çalışma süresini hesaba katmayı istedi. Daha sonra aynı yarıştaki diğer atlarla göreli performans kıyasının eklenmesini talep etti.

### 5. Veri kalitesi ve modelleme denemeleri

Sohbette 6.773 yarış, 774 tarih ve 9 hipodrom gibi veritabanı çıktıları; scraper, veri temizliği, rolling features, race-relative features, QA ve feature materialization aşamaları raporlandı. Bu rakamlar ve komut çıktıları yalnızca konuşma içinde aktarılan kanıtlardır; mevcut DB veya kaynak kodla bağımsız doğrulanmadı.

### 6. Kullanıcının tahmin odağı kararı

13.02.2026 10:02'de kullanıcı, ROI/bahis değil yalnızca tahmin odaklı sistem istediğini açıkça belirtti. Bu nedenle önceki asistan mesajlarında geçen ROI, Kelly, value betting ve bahis optimizasyonu önerileri kullanıcı gereksinimi veya ürün hedefi sayılmaz. Tahmin kalitesi için zaman bazlı doğrulama ve veri sızıntısı denetimi konuşulmuş olsa da testler bağımsız doğrulanmadı.

### 7. Artımlı güncelleme ve canlı tahmin sunumu

Kullanıcı yeni kayıt geldiğinde tüm veri setini baştan kurmak yerine son iki günden başlayarak güncelleme istedi. 14.02.2026 00:21'de canlı testte uygulamanın yalnızca bir tahmin ve bir sürpriz at verdiğini, oysa birden fazla hipodrom ve her hipodromda çok sayıda koşu için ayrı sonuç beklediğini bildirdi. Asistan olası global sıralama/partition sorunlarını açıkladı; kullanıcı kodu paylaşmadığından çözüm doğrulanmadı.

### 8. Son CSV ve SQL isteği

14.02.2026 19:05'te kullanıcı bir CSV'yi inceleyip yeni SQL yapısı çıkarmayı istedi. ChatGPT yarış günü, koşu, at, sonuç ve bahis sonucu gibi tablolar içeren bir ilişkisel taslak önerdi. Bu şema asistan önerisidir; gerçek CSV kolonlarıyla eşleşmesi doğrulanmadı.

## Dışa aktarımda görünen ekler

ChatGPT JSON metadata'sı üç ek olayını gösterir:
- `tjk_turkish_only.db` — 77,615,104 byte; iki ayrı mesajda aynı isim ve boyutla eklenmiş iki kayıt.
- `14.02.2026-TampaBayDownsABD-GunlukYarisSonuclari-TR.csv` — 7,766 byte; son SQL isteğine eklenmiş CSV.

Eklerin gerçek baytları sağlanan ham ZIP içinde veya GitHub proje klasöründe bulunmadığından bu dosyalar okunamadı. Aynı ad ve boyut, iki DB sürümünün birebir aynı olduğunu kanıtlamaz.

## Açık doğrulama alanları

- Nihai ve izinli veri sağlayıcısı, erişim koşulları, tarih/hipodrom kapsamı.
- DB'nin gerçek şeması, veri bütünlüğü, kaynak kod ve günlük/artımlı scraper durumu.
- Her yarış için favori ve sürpriz döndüren tahmin serving akışı.
- Kullanıcının tahmin odaklı hedefiyle uyumlu model ölçütleri; ROI/bahis optimizasyonu değil.
- CSV kolonları ve önerilen SQL şeması eşleşmesi.
- 14.02.2026 sonrasındaki proje durumu.
