# Testmatik — Ayrıntılı Kaynak Sentezi

## Kaynak kapsamı

- Platform: ChatGPT
- Tarih: 24.05.2026
- Sohbet başlığı: Mobil uygulama Testmatik
- Conversation ID: `6a1349de-d7f8-83eb-ba21-70d37ff7f428`
- Kaynak dosyası: `conversations-001.json`
- Mesaj kayıtları: 6 (1 kullanıcı mesajı, 5 asistan mesajı); dışa aktarım mapping düğümleri: 7.
- Ek: `Soru-sınav.txt`, 6.265 byte, text/plain.

## Kullanıcının doğrudan tarif ettiği ürün

Kullanıcı yeni bir Android mobil uygulama geliştirdiğini, taslak planın ekranda olduğunu belirterek şu işlevleri tarif etti:
- Girişte seviye profili oluşturma.
- Seviye profiline göre sınav türüne (KPSS, LGS gibi) veya derse (matematik, Türkçe, edebiyat gibi) göre soru bankası seçimi.
- Süre ve soru sayısı kısıtı olmayan deneme/pratik modu.
- Süre ve soru sayısı kısıtı olan sınav modu.

## Ek dosyanın niteliği

`Soru-sınav.txt`, kullanıcı mesajına eklenmiş olsa da içeriği asistanın hazırladığı kapsamlı örnek uygulama planıdır. Ana sayfa, soru çözüm ekranı, sayısal/sözel yerleşim, çizim alanı, filtreleme ve istatistik yaklaşımı; Kotlin/Jetpack Compose, Room, veri modeli, aşamalı geliştirme, AI açıklama, video çözüm ve monetizasyon gibi öneriler içerir. Bunlar kullanıcı tarafından ayrıca onaylanmış kararlar değildir. Kaynak ekinin varlığı, önerilen teknolojilerin veya özelliklerin uygulandığını kanıtlamaz.

## Kaynakta bulunmayan / doğrulanamayan unsurlar

- Taslak plan ekran görüntüsü dışa aktarım JSON'unda bulunmuyor.
- Uygulama kaynak kodu, APK, test çıktısı veya yayın kanıtı bu sohbet kaydında yok.
- Soru bankalarının gerçek veri kaynağı, lisans durumu ve kapsamı belirlenmemiştir.
- Kullanıcının seviye profili oluşturma ifadesinin nasıl ölçüleceği açıklanmamıştır.

## Klasör eşleştirme sonucu

Kaynak doğrudan `Uygulama/testmatik/` projesine aittir. Başka bir uygulama fikriyle aynı ürün olduğuna dair kanıt bulunmadığından ayrı proje olarak korunur.
