# Cinethos (eski adı: CineTrack)

Film ve dizi keşfi, kişisel izleme profili ve öneri motoru odağındaki tek kullanıcılı uygulama. Proje zaman içinde CineTrack adından Cinethos markasına taşındı; web/TypeScript hattı ile Android Native/Jetpack Compose hattı ayrı geliştirme bağlamları olarak ele alınmalıdır.

## Ürün kapsamı
- TMDB tabanlı film ve dizi kataloğu, izleme listeleri ve kişiselleştirilmiş öneriler.
- Derin/advanced zevk profili; otomatik geçmiş analizi ve metriklerin hangi içeriklerden etkilendiğinin açıklanması.
- İlişki keşfi / zevk haritası ve öneri algoritması.
- Kullanıcı verisini kaynak kod deposundan ayrı bir GitHub veri deposuna yedekleme ve iki yönlü eşitleme.
- Excel dışa aktarımı: profil özeti ve izleme listeleri; posterli, sıralanabilir çalışma kitabı.
- Android Native sürümünde Compose tabanlı arayüz ve TMDB proxy altyapısı.

## Güncel kaynak deposu
- Ana depo: https://github.com/SiriusBrahim/Cinethos
- Eski 6yildiz9-maker/cinetrack adresi tarihsel kaynak/önceki kod deposudur; güncel ana depo olarak kullanılmamalıdır.
- Android Native geliştirme hattı ANDROID_NATIVE dalında yürütüldü. tmdb-proxy-service bu dal içinde ayrı API-only servis köküdür; ayrı GitHub deposu değildir.

## Önemli çalışma ilkeleri
- Uygulama öncelikle tek kullanıcı içindir. Kullanıcının kendi kullanımını bozmayan bir güvenlik/ağ değişikliği değilse gereksiz auth veya ağ mimarisi refaktörü yapılmamalıdır.
- Performans ve modülerlik önceliklidir.
- IMDb verisi için izinli API veya lisanslı erişim önceliklidir; ücretsiz anahtar yokluğu, izinsiz scraping için onay değildir.
- Görsel tasarım talebinde açıkça istendiğinde yalnızca görünüm değiştirilmeli; veri/hafıza davranışı değiştirilmemelidir.

## Arşiv belgeleri
- [Proje geçmişi](PROJECT_HISTORY.md)
- [Mevcut durum](CURRENT_STATUS.md)
- [Kararlar](DECISIONS.md)
- [Sonraki adımlar](NEXT_STEPS.md)
- [Ayrıntılı kaynak sentezi](sources/DETAILED_SOURCE_SYNTHESIS.md)
- [Sohbet kaynak indeksi](sources/chatgpt-export-source-index.md)
- [Birleşik zaman çizelgesi ve karar takibi](TIMELINE_VE_KARARLAR.md)

> Bu arşiv konuşma kayıtlarını ve kullanıcı kararlarını belgelendirir. Kodun güncel derlenebilirliği, canlı proxy durumu ve uzak veri eşitlemesi ayrıca doğrulanmalıdır.

## Birleşik Gemini + ChatGPT dışa aktarımı
- Kaynak sohbet: **32** (Gemini 22, ChatGPT 10); toplam **741 mesaj**.
- Kaynak kronolojisi, dosya adları ve ek kapsam: [Gemini + ChatGPT kaynak referansı](sources/gemini-chatgpt-export-reference.md).
- Gemini kaynakları ilk film/dizi takip prototipinden ürünün keşif, zevk profili ve Android/web geliştirme aşamalarına uzanır. Mevcut Cinethos adı, son kullanıcı tercihleri ve 2026-12-24 denetim notları korunmuştur.
