# Ayrıntılı Kaynak Sentezi — Mobil Testmatik

## Kaynaklar
2026-05-24 Mobil uygulama Testmatik, 6a1349de-d7f8-83eb-ba21-70d37ff7f428, 3 mesaj; ek Soru-sınav.txt (6,265 byte).

## Kullanıcının gereksinimleri
Android uygulaması. İlk girişte seviye profili; KPSS/LGS gibi sınav veya Matematik/Türkçe/Edebiyat gibi ders seçimiyle soru bankası. Deneme modu süre ve soru adedi sınırı olmadan; sınav modu tanımlı süre ve soru sayısıyla çalışır.

## Ek taslağın içeriği
Ana sayfa, soru çözüm ekranı, dashboard, filtreleme, profil/ayarlar. Sayısal derslerde soru alanı yaklaşık %40, çizim/çözüm alanı yaklaşık %60; kalem, silgi, renk, zoom/pan. Sözel derslerde kompakt soru alanı, isteğe bağlı birden çok soru ve kısa not/altını çizme alanı. Kotlin + Jetpack Compose, UI/domain/data katmanları, Room, opsiyonel API ve gömülü JSON soru bankası önerilmiş. Örnek Soru ve ÇözümKaydı veri modelleri bulunur.

## Asistanın önerileri
Hedef sınav/tarih, günlük hedef, kısa seviye testi, konu yeterlilik analizi, Gelişim Modu, yanlışlarım/favoriler, günlük set, AI açıklama, video çözüm, TTS, Pomodoro, admin paneli ve AI soru üretimi. Bunlar öneridir; kullanıcı tarafından onaylanmış/uygulanmış kabul edilmemeli.

## Açık konular
Seviye nasıl ölçülecek ve güncellenecek? Soru içeriğini kim üretecek/doğrulayacak? Banka ve müfredat sürümlenecek mi? Çizimler nasıl saklanacak? Offline/senkronizasyon davranışı ne olacak? Kaynaklarda repo, build veya test kanıtı yok.

## Kaynak sınırı
Bu belge sohbet ve ilişkilendirilmiş eklerin sentezidir; ham transkript değildir. Önerilen mimari/kod, bağımsız repo veya test kanıtı olmadan uygulanmış sayılmaz.
