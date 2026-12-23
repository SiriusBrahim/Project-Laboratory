# Ayrıntılı Kaynak Sentezi — Mobil Testmatik

## Kaynak künyesi
- Tarih: 2026-05-24
- Kaynak: `conversations-001.json`
- Mesaj: 3
- conversation_id:
  - `6a1349de-d7f8-83eb-ba21-70d37ff7f428`

## Ürün hedefi ve kronoloji
Kullanıcı Android mobil uygulama taslağını sundu: başlangıçta seviye profili, KPSS/LGS gibi sınav türü veya Matematik/Türkçe/Edebiyat gibi ders bazlı bankalar; deneme ve sınav modları. Yanıt soru bankası, çözüm ekranı, sonuç analizi, veri modeli ve gelişim/tekrar döngüsünü detaylandırdı.

## Teknik / tasarım sentezi
## Ürün talebi
Android uygulaması; ilk girişte seviye profili oluşturulur. Kullanıcı sınav türüne (KPSS, LGS vb.) veya derse (Matematik, Türkçe, Edebiyat vb.) göre soru bankası seçer. Deneme modu süre/soru sayısı sınırı olmadan serbest çalışma sunar; sınav modu süre ve soru sayısıyla gerçek sınav simülasyonudur.

## Modlar ve öğrenme döngüsü
Yanıtta üçüncü mod olarak Gelişim Modu önerildi: zayıf konular, yanlışlar ve kişisel tekrar setleri. Her cevap sonrası konu yeterlilik profili güncellenir; ana ekranda günlük çalışma seti hazırlanabilir. Sonuç ekranı doğru/yanlış/boş/net, süre, ders/konu ve zorluk kırılımı verir. Favoriler, yanlışlarım, kaldığın yerden devam, günlük hedef ve akıllı tekrar önerileri de yer aldı.

## Veri modeli
Question: id, içerik, seçenekler, doğru cevap, çözüm, zorluk ve konu ilişkisi. StudySession: kullanıcı, mod (PRACTICE/EXAM/DEVELOPMENT), soru kimlikleri, süre sınırı, başlangıç/bitiş. AnswerRecord: oturum, soru, seçilen seçenek, doğruluk, süre ve işaretleme. Aynı soru birden fazla banka veya tekrar paketinde kullanılabileceği için soru-banka üyeliği ayrı ilişki olmalıdır.

## Teknoloji ve kapsam uyarısı
Kotlin/Compose ve Room önerildi. AI soru üretimi, video çözüm, sosyal sıralama, karmaşık formül editörü ve PDF export sonraya bırakılabilecek özellikler olarak listelendi. Kullanıcının ilk isteği ürün tasarımıdır; MVP/faz ayrımı yanıtın önerisidir, onaylanmış nihai karar değildir. Kaynak ekrandaki taslak görsel bu dışa aktarım metninde bulunmuyor.

## Mevcut kararların özeti
Soru bankası sınav/ders/konu/zorluk eksenlerinde filtrelenmeli. Deneme modu süre ve soru adedi sınırı olmadan çalışmalı; sınav modu sınırlandırılmış simülasyon. Gelişim modu zayıf konular ve yanlış tekrarına odaklanır. Soru kaydı ile banka/paket üyeliği ayrılmalı. Question, StudySession, AnswerRecord varlıkları önerildi. Seviye profili cevaplarla yaşayan profile dönüşmeli.

## Açık işler
Repo ve taslak görselleri incele. Profil ve seviye güncelleme algoritmasını tanımla. Soru/banka/konu ilişkilerini normalize et. Üç modun session state akışını çıkar. Sonuç metrikleri ve konu yeterlilik puanını tanımla. Yerel kayıt, çevrimdışı kullanım ve senkronizasyon kararlarını ver.

## Kaynak sınırı
Bu belge, sohbet mesajlarının sentezidir; ham transkript veya uygulama kaynak kodu değildir. Görsel, ekli dosya, CSV, kod ve diğer ikili payload'lar JSON metin dökümünde eksik olabilir. Sohbet içinde bildirilen komut çıktıları bağımsız çalıştırma doğrulaması sayılmaz.
