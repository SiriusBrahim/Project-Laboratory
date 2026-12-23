# Önerilen Sonraki Adımlar

Bu liste kaynak görüşmede kesinleştirilmiş kararları değil, geliştirme için önerilen çalışma sırasını gösterir.

1. **Ürün konsepti:** Keşif, fiziksel aktivite ve ödül motivasyonlarının önceliğini belirle.
2. **Görev sistemi:** Görev kategorilerini, sürelerini, zorluklarını ve tekrar kurallarını tanımla.
3. **Görev doğrulama:** GPS/geofence, QR, tek kullanımlık işletme kodu, AR doğrulaması ve sunucu kontrollerini görev türlerine göre değerlendir.
4. **Ödül ekonomisi:** Doğrudan indirim ile puan biriktirme modellerini karşılaştır; ödül maliyetini ve kullanım koşullarını tanımla.
5. **İşletme modeli:** İşletmelerin sağlayacağı faydayı, kampanya oluşturma sürecini ve indirim maliyetinin kime ait olacağını netleştir.
6. **AR deneyimi:** Klasik harita ve AR görünümünün ilişkisini, konum doğruluğunu ve AR kullanım sıklığını belirle.
7. **MVP kapsamı:** En küçük doğrulanabilir kullanıcı ve işletme akışını seç.
8. **Teknik mimari:** Platform, harita/AR altyapısı, backend, veri tabanı, kimlik doğrulama ve güvenlik kararlarını ancak ürün gereksinimleri netleşince ver.

Kullanıcı onayı olmadan bu önerileri kesin ürün kapsamına dönüştürme.

## MVP için kritik doğrulama kapıları

İlk MVP'de AR deneyimi, ödül ekonomisi ve işletme panelinin tamamını aynı anda kurmak yerine tek bir görev–doğrulama–ödül akışı seçilmelidir. Konum tek başına güvenilir görev kanıtı sayılmamalı; görev tipine göre QR/tek kullanımlık işletme kodu veya sunucu doğrulaması değerlendirilmeli. İndirim finansmanı, kullanım sınırı, iptal/iade ve kötüye kullanım kuralları prototip öncesinde tanımlanmalıdır.
