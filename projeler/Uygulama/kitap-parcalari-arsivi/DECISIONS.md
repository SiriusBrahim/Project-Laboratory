# Kararlar ve Tasarım İlkeleri

- Hedef yalnızca PDF metadata'sı çıkarmak değil; metnin içeriğini, kavramlarını, atmosferini ve diğer metinlerle ilişkisini tanımlamak.
- Teknik alanlar: dosya adı/yolu, boyut, sayfa sayısı, karakter/kelime sayısı, PDF metadata, text-vs-scan/OCR gereksinimi.
- Anlamsal alanlar: tür/alt tür, anlatım biçimi, bakış açısı, kişiler/yerler/tarihsel olaylar, soyut kavramlar ve temalar.
- Python + PyQt6 masaüstü, yerel dosyalar, ileride vektör indeks ve LLM sağlayıcısı önerildi.
- İlişki keşfi benzer parçalar, ortak kavramlar ve karşıt fikir adaylarını bulmalı.
- CineTrack'e aktarım, film ilişkileri için ayrı uyarlamadır; kitap PDF arşivinin CineTrack'e taşınması değildir.

## Kanıt ayrımı
Kullanıcı gereksinimleri, asistan önerileri ve sohbet içinde bildirilen durumlar ayrıntılı sentezde ayrıştırılmıştır. Öneri, uygulanmış karar olarak yorumlanmamalıdır.


## Kaynak zinciri ve sınır — 29.12.2026

- Kullanıcı 23.10.2026 sohbetinin başında yaklaşık 1.000 kitap parçasını e-postasından PDF olarak indirdiğini belirtmiştir. Bu, Outlook E-posta Arşivleme çalışmasıyla veri kökeni düzeyinde ilişkiyi destekler.
- Outlook E-posta Arşivleme, e-postadan dosya çıkarma/ön işleme hattı olarak ayrı kalır.
- Kitap Parçaları Arşivi, elde edilmiş PDF parçalarına katalog, metadata, anlamsal kimlik ve keşif katmanı sunan ayrı uygulamadır.
- Outlook→Kitap Arşivi otomatik entegrasyonu veya ortak kod tabanı kaynakta belirtilmemiştir.
- PDF→EPUB, yalnızca dosya formatı ve içerik dönüşümüne odaklanan bağımsız araçtır.
