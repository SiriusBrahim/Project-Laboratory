# Onayla Beni / ApproveMe — Ayrıntılı Kaynak Sentezi

## Kaynak
2026-10-12 — “Onayla Beni - Uygulama” — `6accbd9c-05f8-83eb-871e-32f30a16454d`. Dışa aktarımda 5 metin içeren mesaj düğümü bulundu: kullanıcı özeti ve iki aşamalı asistan strateji metinleri.

## 1. Kullanıcının ilk ürün fikri
ApproveMe/OnaylaBeni, insanların günlük hayatta yaşadıkları olayları, aldıkları kararları veya başardıkları şeyleri anlatıp kişiselleştirilmiş, mizahi, resmî veya övgü dolu bir onay/validation alacağı mobil uygulamadır. İlk slogan: “Her Şeyde Haklısın, Biz de Bunu Tescilliyoruz.” Mikro işlem/küçük ödemeli model düşünülmüştür.

İlk dört yapı taşı:
1. **Input:** Kullanıcı olayını metinle veya ses kaydıyla anlatır.
2. **Selection & Payment:** Onay modunu seçer ve kredi/ödeme işlemi yapar.
3. **AI Engine:** Anlatıyı analiz edip kişiye özel metin ve görsel/ses içeriği üretir.
4. **Output & Sharing:** Sonuç ekranda sunulur; imzalı/mühürlü kurgusal sertifika indirilir ve paylaşılır.

İlk kullanıcı yolculuğu; onboarding, olay anlatımı, stil seçimi, kredi kullanımı, kısa yükleme animasyonu ve sertifika/galeri/paylaşım aşamalarından oluşur. Kullanıcıya ilk ücretsiz kredi verilmesi ilk konseptte yer alır.

## 2. Asistanın ürün stratejisi
Asistan ürünü salt övgü botu yerine paylaşılabilir mikro-eğlence/kişisel tescil deneyimi olarak konumlandırdı. Dört değer alanı: kişisel onay, tescil deneyimi, paylaşılabilir mizah ve tekrar kullanım. Gerçek mahkeme, psikolojik danışman veya nesnel hakem olmadığı açıkça belirtilmelidir.

## 3. Önerilen onay modları
İki strateji yanıtında şu modlar önerildi:
- Büyük Haklılık Mahkemesi — ciddi/resmî karar parodisi.
- Ego Takviye Ünitesi — abartılı övgü ve unvan.
- Sarkazm Bakanlığı — bürokratik mizah ve iğneleme.
- İç Sesim Yanımda — sakin, samimi destek.
- Efsane Modu — destansı/fragman anlatımı.
İlk sürümde ilk üç mod önerildi. Bunlar asistan önerisidir; kullanıcı onayı olarak kaydedilmemelidir.

Sesli anlatımın ayrı bir onay modu yerine seçilen sonucun sunum yükseltmesi olması önerildi. Sinematik video/özel animasyonlar sonraki sürümlere bırakıldı.

## 4. Kişiye özel tescil ve çıktı
Sonuçta yalnızca jenerik övgü değil; kullanıcının anlattığı olayın ayrıntılarını kullanan karar metni, gerekçe, unvan/rozet, karar numarası ve görsel sertifika önerildi. Sertifika koleksiyonu ve geçmiş sonuç arşivi tekrar kullanım için önerildi.

## 5. AI üretim kalitesi
Önerilen hat:
- Girdi temizleme ve güvenlik kontrolü.
- Olayın özünü/duygusunu/kişisel ayrıntılarını çıkarma.
- Seçilen modun tonuna göre yapılandırılmış çıktı üretme.
- Tekrar, jeneriklik, çelişki ve uygunsuz içerik kontrolü.
- Sonucun sertifika şablonuna yerleştirilmesi.
Aynı olaydan alternatif metin/çıktı varyasyonları üretme fikri de sunuldu. Bunlar tasarım önerileridir; çalışan AI hattı değildir.

## 6. Teknik mimari ve kredi ekonomisi önerileri
- AI API anahtarı mobil istemcide tutulmamalı; güvenli sunucu katmanından çağrı yapılmalı.
- Kredi harcaması sunucu tarafında atomik ledger/işlemle yönetilmeli.
- Her istek idempotency/benzersiz işlem kimliği taşımalı; tekrar denemede çift tahsilat olmamalı.
- Üretim başarısızsa kredi güvenli biçimde iade edilmeli.
- AI'dan yapılandırılmış veri alınıp sertifika hazır şablonla PNG'ye dönüştürülmeli; her sertifika için pahalı görsel model çağrısı şart değil.
- İlk ticari model olarak tekli kredi ve paketler önerildi; abonelik tekrar kullanım verisi oluşana kadar ertelenmeli.
Firebase/Supabase gibi backend seçenekleri ve temel veri tabloları tartışıldı; nihai teknoloji kararı verilmedi.

## 7. Gizlilik, güven ve içerik sınırları
- Uygulama gerçek devlet kurumu/mahkeme izlenimi vermemeli; sertifika kurgusal olduğu anlaşılmalı.
- Her davranış otomatik olarak onaylanmamalı. Şiddet, tehdit, takip veya tehlikeli davranışlar övgüyle ödüllendirilmemeli.
- Ciddi psikolojik sıkıntıda doğrulanmamış korku/inançlar pekiştirilmemeli.
- Özel olay anlatıları hassas veri olabilir; gereksiz kişisel veri toplama, ham ses saklama ve reklam hedeflemesi sınırlandırılmalı.
- Veri saklama/silme, AI sağlayıcılarına aktarım ve KVKK yükümlülükleri tanımlanmalı.

## 8. Retention, metrikler ve yol haritası
Önerilen tekrar kullanım özellikleri: günlük mini ödüller, geçmiş sertifikalar, koleksiyonlar, unvanlar, haftalık özetler ve sınırlı davet bonusu. İlk test metrikleri arasında ilk oturumda üretimi tamamlama, paylaşım, ücretli dönüşüm, başarısız üretimde iade ve ilk hafta tekrar kullanım vardı. Sohbette verilen yüzdeler başlangıç hipotezi olarak sunuldu; sektör benchmark'ı değildir.

Önerilen aşamalar: konsept testi → çalışan MVP → kapalı test → sınırlı yayın → ölçüme dayalı büyüme/premium özellikler.

## 9. Açık kararlar
Marka adı/slogan, nihai modlar, ilk platform, backend/AI sağlayıcısı, fiyat, kredi paketleri, güvenlik sınıfları, saklama süresi ve lansman metrikleri kesinleştirilmedi. Kaynak sohbet herhangi bir uygulama geliştirme veya yayın kanıtı içermez.
