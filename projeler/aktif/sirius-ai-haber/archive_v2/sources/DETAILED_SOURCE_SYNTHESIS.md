# Sirius AI Haber Uygulaması — Ayrıntılı Kaynak Sentezi

## Kaynak kapsamı

- Gemini: 10 doğrudan sohbet / 334 mesaj.
- ChatGPT: 4 doğrudan ürün sohbeti / 166 mesaj.
- Toplam: **14 doğrudan ürün sohbeti / 500 mesaj**.
- 06.04.2026 SIRIUSAI logo değerlendirmesi: 1 ChatGPT sohbeti / 6 mesaj; yalnızca marka bağlamı adayıdır, doğrudan ürün toplamına dahil değildir.

## Kaynaklanan kullanıcı taleplerinden örnekler

- Türkiye haber akışını RSS ile toplama ve haber kaynaklarını listeleme.
- Supabase veri katmanı, migration ve haber işleme süreçlerini geliştirme.
- Benzer haberleri cluster mantığıyla gruplama ve veritabanı operasyonlarını düzeltme.
- Android haber detayında AI analiz kartı tasarımını iyileştirme.
- Google Play üzerinden uygulamaya maddi destek/ödeme seçeneği araştırma.
- Dinamik reklamlı müzik ve AI sesli haber akışı fikri.

## 28.05.2026 — Radyo özelliği / dinamik ses akışı planı

**Kaynak:** ChatGPT, `Radyo Özelliği Planı`, Conversation ID `6a18d43b-f050-83eb-aaf4-e8920bdd7357`; 9 mesaj kaydı (1 kullanıcı, 8 asistan), 10 mapping düğümü.

Kullanıcı açıkça yalnızca iş planı hazırladığını belirtti ve uygulamaya radyo özelliği eklemek için dört aşamalı başlangıç planını geliştirmemi istedi.

### Kullanıcının başlangıç planı

1. **Altyapı ve veri modeli:** Müzik/reklam/AI haber varlıkları için ID, URL, tür, başlık, süre ve aktiflik alanları; Firebase Storage veya AWS S3 üzerinde ses dosyaları; playlist döndüren Python endpoint'i.
2. **UI ve ses motoru:** Uygulama içinde oynat/durdur, içerik adı ve ses seviyesi kontrolleri; URL tabanlı sıralı veya karışık oynatma; arka planda çalma.
3. **Reklam ve dinamik akış:** Müzik/reklam sıralama kuralı; reklamın tamamlanma/impression analitiği; uygulama güncellemesi gerektirmeden içerik yükleyip pasifleştiren web CMS.
4. **AI haber bülteni ve test:** Günün haberlerini TTS ile MP3'e dönüştürüp playlist'e ekleme; çok kullanıcılı streaming performans/stres testleri; deployment.

### Asistanın geliştirme önerileri — kullanıcı kararı değildir

- İlk sürüm için cihaz tarafında playlist oynatan dinamik sesli akış; gerçek zamanlı eşzamanlı internet radyosu ayrı bir model olarak ele alınmalı.
- Mevcut mimariye uyum için Supabase Storage/PostgreSQL/Edge Function veya mevcut backend değerlendirilebilir; Firebase/AWS eklenmesi zorunlu değildir.
- Android tarafında Media3 ExoPlayer ve MediaSessionService önerilmiştir.
- İçerik lisansı, müzik telifi, yayın mevzuatı, KVKK, reklam ölçümü ve operasyon maliyeti kod öncesinde değerlendirilmelidir.
- İlk dört haftalık taslak daha ayrıntılı sekiz fazlı/8–10 haftalık plan olarak genişletilmiştir.

Bu tavsiyeler konuşmada üretilmiş plan önerileridir; kullanıcının seçtiği nihai mimari, uygulanmış özellik veya onaylanmış yol haritası değildir.

## Diğer kaynak kümeleri

Sohbetlerde ayrıca RSS kaynakları, Supabase şeması ve migration'lar, haber işleme ve clustering, AI analiz kartı, Google Play destek/ödeme modeli gibi konular bulunur. Bunların tarihsel kaynak referansları `TIMELINE_VE_KARARLAR.md` ve ChatGPT/Gemini kaynak indekslerinde tutulur.

## Belirsizlikler ve kanıt sınırı

- Radyo özelliğinin kodlandığı, test edildiği veya canlıya alındığı doğrulanmamıştır.
- Canlı/senkron yayın ile cihaz tarafı playlist oynatma arasında kullanıcı kararı bulunmamaktadır.
- Depolama sağlayıcısı, player teknolojisi, reklam sıklığı, CMS ve TTS sağlayıcısı seçilmiş değildir.
- Sohbetlerde raporlanan önceki uygulama geliştirme adımları güncel build veya production kanıtı değildir.
- Belirtilmemiş teknik gereksinimler ve kararlar açık soru olarak bırakılmalıdır.
