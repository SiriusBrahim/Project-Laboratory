# Sirius AI Haber Uygulaması — Sonraki Adımlar

## Kaynak mutabakatı sonrası öncelikler

1. Mevcut Android kaynak kodu, Supabase şeması ve Edge Function'ları güncel depo üzerinden yeniden doğrula; sohbetlerdeki eski durum bildirimlerini canlı sistem gerçeği kabul etme.
2. Haber toplama, normalize etme, clustering, AI işleme ve cache akışlarının güncel test/build kanıtlarını kaydet.
3. AI haber analiz kartı ve istemci deneyimindeki son tasarım kararlarını gerçek uygulama ekranlarıyla eşleştir.

## Radyo özelliği — planlama için açık kararlar

Bu bölüm kodlama görevi değildir. 28.05.2026 kaynağında kullanıcı yalnızca iş planı geliştirilmesini istemiştir.

1. Yayın ürününü tanımla: playlist tabanlı dinamik sesli akış mı, gerçek zamanlı lineer radyo mı?
2. Müzik, jingle, sponsor reklamı ve AI haber bülteni içerik türlerini ve yayın önceliklerini kararlaştır.
3. Ses varlıkları için depolama sağlayıcısı, metadata şeması, playlist API sözleşmesi ve cache davranışını seç.
4. Android oynatıcı, arka plan playback, medya bildirimi, kulaklık/araç kontrolleri ve kesinti sonrası devam davranışını tasarla.
5. Reklam aralığı, frekans sınırı, tamamlanmış dinleme/impression tanımı, hata ve tekrar oynatma ölçümlerini tanımla.
6. CMS kullanıcı rolleri, içerik yükleme, zamanlama, yayından kaldırma ve denetim izini planla.
7. TTS sağlayıcısı, haber seçme kuralları, bülten sıklığı, ses kalitesi ve içerik düzeltme sürecini belirle.
8. Müzik ve haber kullanım hakları, reklam mevzuatı, yayın lisansı ve kişisel veri işleme gereksinimleri için uzman değerlendirmesi al.
9. Çok kullanıcılı streaming, ağ kesintisi, düşük bant genişliği, pil tüketimi ve cihaz uyumluluğu test kriterlerini belirle.
10. MVP kapsamı, operasyon maliyeti, gelir modeli ve canlıya çıkış kabul kriterlerini onayla.

## Kabul ölçütü

- Yeni teknik veya ürün kararı yalnızca kullanıcı onayı ya da doğrulanmış kaynakla karara dönüştürülmelidir.
- Asistanın önerdiği Supabase/Media3/dinamik akış mimarisi seçilmiş teknoloji olarak varsayılmamalıdır.
- Radyo özelliği için uygulama kodu, test veya deployment kanıtı henüz yoktur.
