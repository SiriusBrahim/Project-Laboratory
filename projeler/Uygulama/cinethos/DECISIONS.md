# Cinethos — Kararlar ve Sabit İlkeler

## Ürün ve mimari
- Ürün adı CineTrack'ten Cinethos'a evrilmiştir.
- Ana kaynak deposu SiriusBrahim/Cinethos olarak kullanılmalıdır; eski 6yildiz9-maker/cinetrack deposu tarihsel bağlamdır.
- Uygulama tek kullanıcı tarafından kullanılmaktadır. Kullanıcı deneyimini etkilemeyen bir gereklilik yoksa auth/ağ refaktörü öncelik değildir.
- Modülerlik, performans ve mevcut veri davranışını korumak önceliklidir.
- Web/TypeScript ile Android Native/Compose işleri ayrı geliştirme hatları olarak belgelenmelidir.

## Veri ve yedekleme
- Kaynak kod deposu ile kalıcı kullanıcı verisi deposu ayrı tutulabilir.
- Yerel ve uzak veri miktarı yalnızca dosya sayısı ile değil, manifest/hash ve içerik bazlı doğrulama ile karşılaştırılmalıdır.
- Kısmi başarısızlıkta senkronizasyon kaldığı yerden devam edebilmelidir.
- Bozuk JSON, sağlıklı yedek dosyanın üzerine yazılmasına yol açmamalıdır; atomik yazım ve kurtarma akışı gerekir.
- Public veri deposu seçilirse kişisel izleme listesi/profil verilerinin herkese açık olacağı açıkça gösterilmelidir.
- Excel yedeği ayrı bir sunum/taşınabilirlik çıktısıdır; ana veri kaynağının yerini almaz.

## Öneri ve zevk profili
- Zevk profili derinliği advanced, kontrol yaklaşımı hybrid olarak seçildi.
- Film ve dizi kapsamı birlikte ele alınabilir; ancak içerik türü filtreleri veri havuzlarını yanlışlıkla birbirine karıştırmamalıdır.
- Otomatik profil mevcut izleme geçmişinden türetilmeli ve her metriğin hangi içeriklerden etkilendiği izlenebilir olmalıdır.
- IMDb verisi için izinli API veya lisanslı erişim önceliklidir. Ücretsiz anahtar bulunmaması izinsiz veri çekme yetkisi vermez.

## Görsel tasarım
- Kullanıcı açıkça yalnızca görsel tasarım dediğinde veri/hafıza/iş mantığı değiştirilmemelidir.
- Profilde liste büyümesi, kaydırma ve erişilebilirlik düşünülmelidir.
- Paylaşılan Compose ekranındaki persona/puan/istatistikler örnek veridir; gerçek profil sonucu olarak kaydedilmemelidir.
