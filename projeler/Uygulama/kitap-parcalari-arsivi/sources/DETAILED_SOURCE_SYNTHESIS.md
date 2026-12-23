# Ayrıntılı Kaynak Sentezi — Kitap Parçaları Arşivleme Uygulaması

## Kaynak künyesi
- Tarih: 2026-10-23
- conversation_id: 6adbcbee-3564-83ed-b981-e7223a50cb79
- Mesaj sayısı: 8

## Ürün hedefi ve kronoloji
Kullanıcı e-posta arşivinden indirdiği yaklaşık 1000 PDF kitap parçasını tanımlamak ve aramak için program istedi. Önce teknik metadata alanları, ardından anlamsal kimlik, analiz motoru ve ilişki keşfi tasarlandı. Kullanıcı ilişki keşfi haritasının CineTrack'e uyarlanmasını ve ilgili CineTrack sohbetine aktarılmasını istedi.

## Kaynak sentezi
## Problem ve vizyon
Yaklaşık 1000 PDF kitap parçası, yalnızca dosya adıyla aranamayacak büyüklükte kişisel koleksiyondur. Amaç, her parçaya teknik metadata ve anlamsal kimlik vererek doğal dil sorgularıyla bulmayı sağlamaktır.

## Teknik metadata
Dosya adı/yolu, boyut, sayfa sayısı, karakter/kelime sayısı, PDF metadata (başlık/yazar/tarih/yazılım), metin tabanlı mı tarama mı olduğu ve OCR gereksinimi.

## Anlamsal kimlik katmanları
- Tür ve yapı: kurgu/kurgu dışı/şiir/tiyatro/mektup/deneme; alt tür; anlatım biçimi; bakış açısı; diyalog/iç monolog/dipnot.
- Varlıklar ve kavramlar: kişi/karakter, mekân, tarihsel olay, eser, düşünce akımı, soyut kavram ve temalar.
- Kavram ilişkileri: neden-sonuç, karşıtlık, etki, benzerlik.
- İlişki keşfi: seçilen metne benzeyen parçalar, ortak kavramlar ve karşıt fikir adayları.

## Önerilen mimari
Python + PyQt6 masaüstü arayüzü; PDF ingestion/OCR; analiz motoru; JSON kimlik kartları; vektör indeks; ilişki deposu; anlamsal arama ve filtreler. Yerel-first yaklaşım önerildi.

## CineTrack bağlantısı
Kullanıcı ilişki haritasının CineTrack'e uyarlanmasını istedi. Film tarafındaki uyarlama; merkez film, anlamsal benzer filmler, ortak oyuncu/yönetmen/ekip, aynı evren/seri, karşıt filmler ve kullanıcının izleme zevkine göre yeniden sıralama başlıklarını içerir. Bu, kitap arşivi uygulamasından ayrı bir CineTrack özelliğidir.

## Sınırlar
1000 PDF bu sohbetten çıkarılmış/indekslenmiş değildir. Şema ve mimari tasarım düzeyindedir; LLM sağlayıcısı, embedding modeli, vektör veritabanı, kesin veri modeli ve performans testleri belirlenmemiştir.

## Kararlar
- Hedef yalnızca PDF metadata'sı çıkarmak değil; metnin içeriğini, kavramlarını, atmosferini ve diğer metinlerle ilişkisini tanımlamak.
- Teknik alanlar: dosya adı/yolu, boyut, sayfa sayısı, karakter/kelime sayısı, PDF metadata, text-vs-scan/OCR gereksinimi.
- Anlamsal alanlar: tür/alt tür, anlatım biçimi, bakış açısı, kişiler/yerler/tarihsel olaylar, soyut kavramlar ve temalar.
- Python + PyQt6 masaüstü, yerel dosyalar, ileride vektör indeks ve LLM sağlayıcısı önerildi.
- İlişki keşfi benzer parçalar, ortak kavramlar ve karşıt fikir adaylarını bulmalı.
- CineTrack'e aktarım, film ilişkileri için ayrı uyarlamadır; kitap PDF arşivinin CineTrack'e taşınması değildir.

## Açık işler
1. Metadata şemasını teknik ve anlamsal katmanlara ayır; alan tipleri, zorunluluk ve confidence tanımla.
2. 1000 PDF için read-only tarama, checksum, OCR ihtiyacı ve duplicate tespiti yap.
3. Temsilî PDF'lerle extraction/metadata prototipi kur.
4. LLM analiz çıktısını JSON Schema ile doğrula; model/prompt/zaman/confidence kaydet.
5. Embedding/vektör arama ve ilişki grafiğini yerel veride test et.
6. Benzerlik, ortak kavram ve karşıt fikirleri açıklanabilir kanıtlarla göster.
7. Film ilişki motoru fikrini CineTrack belgelerinde ayrıca işle; burada cross-project referans tut.

## Kaynak sınırı
Bu belge, ChatGPT dışa aktarımındaki metin mesajlarının sentezidir; ham transkript veya uygulama kaynak kodu değildir. Ekli dosyaların ikili içeriği JSON metninde tam olarak bulunmayabilir.
