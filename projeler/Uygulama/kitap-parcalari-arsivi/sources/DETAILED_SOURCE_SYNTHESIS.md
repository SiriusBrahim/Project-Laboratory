# Kitap Parçaları Arşivleme Uygulaması — Birleşik Kaynak Sentezi

## Kaynak kapsamı
- 2 sohbet: Gemini 1, ChatGPT 1; toplam **10 mesaj**. Tümü 2026-10-23 tarihlidir.
- Gemini: 2026-10-23_metin-metnin-teknik.md, 2 mesaj.
- ChatGPT: `chatgpt_2026-10-23_uygulama-plan.md`, conversation ID `6adbcbee-3564-83ed-b981-e7223a50cb79`, 8 mesaj. UUID ve dosya adı tek konuşmanın aynı kaydıdır.

## Problem ve vizyon
Kullanıcının e-posta arşivinden indirdiği PDF kitap parçalarını teknik metadata ve anlamsal kimlikle tanımlayıp doğal dil sorgularıyla aranabilir hâle getirmek.

## Teknik metadata
Dosya adı/yolu, boyut, sayfa sayısı, karakter/kelime sayısı, PDF metadata, metin tabanlı/tarama ayrımı ve OCR ihtiyacı.

## Anlamsal kimlik
Tür/alt tür, anlatım biçimi, kişiler, mekânlar, tarihsel olaylar, kavramlar ve temalar. İlişki keşfi benzer parçaları, ortak kavramları ve karşıt fikirleri açıklanabilir kanıtlarla göstermelidir.

## Önerilen mimari
Python + PyQt6 masaüstü arayüzü, read-only PDF ingestion, OCR/analiz motoru, JSON kimlik kartları, embedding/vektör indeks ve ilişki deposu. Bunlar tasarım önerileridir; kod veya gerçek PDF koleksiyonunda çalışma kanıtı değildir.

## Diğer projelerle ilişkiler
Outlook E-posta Arşivleme, e-posta kaynaklarını toplama ve PDF/metin üretme hattı olarak ilişkili olabilir; aynı ürün olduğu kanıtlanmamıştır. CineTrack ilişki haritası uyarlaması ayrı bir film projesi iş akışıdır.

## Outlook arşiviyle ham kaynak ilişkisi

Gemini'nin 23.10.2026 tarihli ilk kullanıcı mesajı, yaklaşık 1.000 farklı kitaptan kısa parçanın e-posta üzerinden alındığını ve PDF olarak indirildiğini açıkça belirtir. Bu bilgi, 10–11.10.2026 tarihli Outlook sohbetindeki 1.015 e-postayı indirme, e-posta gövdelerinden kitap parçalarını çıkarma ve PDF/klasör olarak işleme talebiyle tematik ve kronolojik açıdan güçlü şekilde örtüşür.

Kaynak eşleştirme kararı:
- Outlook E-posta Arşivleme: kaynak e-posta/veri edinme, TXT/PDF çıkarma ve ön işleme.
- Kitap Parçaları Arşivi: edinilmiş PDF parçalarını kataloglama, anlamsal kimlik, arama ve ilişki keşfi.

Bunlar farklı hedefleri olan iki uygulama/iş akışıdır. Birlikte kullanılabilecekleri makul görünür; ancak otomatik entegrasyon, ortak veritabanı veya aynı ürün oldukları kaynaklarda belirtilmemiştir.

PDF→EPUB Dönüştürücü ise başka bir çıktı hedefi olan dönüştürme aracıdır; bu projenin semantik kataloğuna birleştirilmemiştir.


## Kaynak sayımı düzeltmesi — 29.12.2026

İlk envanterde ChatGPT konuşmasının conversation ID'si ve dışa aktarım dosya adı ayrı sohbetler gibi iki satırda sayılmıştır. Ham JSON'da `6adbcbee-3564-83ed-b981-e7223a50cb79` tek kayıt olarak bulunur ve 8 mesaj içerir. Bu nedenle doğru kapsam: **Gemini 1 sohbet / 2 mesaj + ChatGPT 1 sohbet / 8 mesaj = 2 sohbet / 10 mesaj**.
