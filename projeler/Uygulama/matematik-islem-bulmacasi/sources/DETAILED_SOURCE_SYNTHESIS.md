# Ayrıntılı Kaynak Sentezi — Matematik İşlem Bulmacası

## Kaynak ve kapsam
- 2025-03-13 — Matematik Bulmaca Tasarımı — `67d2fce5-12a4-8011-a008-1cc1d2c60497` — conversations-000.json.
- Ayrıntılı kaynak: [2026-12-23-kaynak-sohbet-arsivi.md](2026-12-23-kaynak-sohbet-arsivi.md).
- Bu sentez, klasördeki kapsamlı kaynak arşivinde kaydedilen gereksinimleri düzenler; ham transkript veya çalışan yazılım değildir.

## Oyun fikri
Dört temel matematik işlemini kutucuk doldurma mekaniğiyle birleştiren, zorluk seçimi, puanlama ve kademeli ilerleme içeren mobil uyumlu bir matematik bulmacası.

## Kullanıcının belirttiği gereksinimler
- Toplama, çıkarma, çarpma ve bölme işlemleri.
- Kolay, Orta ve Zor zorluk seçimi.
- Doğru cevapta sırasıyla +1, +2, +3; yanlış cevapta -1, -2, -3 puan.
- Doğru kutucuk yeşil, yanlış kutucuk kırmızı olmalı.
- Yanlış cevapta doğru sonuç gösterilmeli.
- Doğru veya yanlış cevaplanan kutucuk kilitlenmeli; tekrar cevap kabul etmemeli.
- Çok haneli cevaplarda ilk rakam girildiğinde erken doğrulama yapılmamalı; giriş tamamlanınca kontrol edilmeli.
- Acemi, Usta ve Efsane ana kademeleri; her birinde 10 alt seviye.
- Acemi için alt seviye başına 5, Usta için 10, Efsane için 25 doğru cevap eşiği belirtilmiştir.
- Doğru/yanlış yanıt animasyonları ve responsive mobil arayüz istenmiştir.

## Asistanın tasarım katkısı
Gereksinimler tek bir oyun tasarım promptunda birleştirilmiştir. Ayrıca cevap durumları, puan fonksiyonu, ilerleme veri yapısı ve test senaryoları önerilmiştir. Bu algoritmalar kaynakta uygulanmış kod veya test sonucu değildir.

## Sayısal model
- 3 zorluk seviyesi ve 3 ana başarı kademesi.
- Her kademede 10 alt seviye; toplam 30 alt seviye.
- Alt seviye eşikleri sıralı ve birikimli varsayılırsa 50 + 100 + 250 = 400 doğru cevap gerekir. Bu toplam yalnızca varsayımsal hesaplamadır; kademeler arası geçiş, sayaç sıfırlama ve eşiklerin nasıl işletileceği kesinleştirilmemiştir.

## Açık tasarım kararları
- Bulmaca ızgarasının boyutu ve üretim algoritması.
- Zorluklara göre sayı aralıkları ve işlem karmaşıklığı.
- Bölme işleminde tam bölme/kalan, sıfıra bölme ve negatif sonuç kuralları.
- Tek haneli cevapların hangi olayla tamamlanacağı.
- Oyun bitiş koşulu, süreli/süresiz mod ve negatif toplam puan sınırı.
- Ana kademeler arası geçiş ve sayaç davranışı.
- Rekor, veri saklama, çevrimdışı çalışma, ses ve ödül/rozet sistemi.
- Programlama dili, oyun motoru ve görsel kimlik.

## Hata/gereksinim ayrımı
Kaynakta çift haneli girişin ilk rakamla yanlış sayılması ve doğru cevaplanan kutucuğun yeniden yanıtlanabilmesi sorunları belirtilmiştir. Bunlar kaynak sohbet sırasında bildirilen davranışlardır; mevcut bir uygulamanın bugün de aynı hataları taşıdığı veya düzeltilmiş olduğu sonucuna varılamaz. İstenen çözüm; giriş tamamlanınca doğrulama ve her cevap sonrası kutucuğun kalıcı kilitlenmesidir.

## Mevcut durum
Kaynak arşivinde kod, prototip, arayüz, test veya dağıtım kanıtı yoktur. Proje gereksinim tanımlama aşamasındadır.

## Devralma önceliği
Önce matematiksel soru üretim kuralları ve cevap girişinin tamamlanma davranışı kesinleştirilmeli; ardından puanlama, kilitleme ve ilerleme mantığı birim testleriyle doğrulanmalıdır. Görsel tasarım ve mobil uyumluluk bundan sonra uygulanabilir.
