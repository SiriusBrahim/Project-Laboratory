# Cinethos / CineTrack — Ayrıntılı Kaynak Sohbet Sentezi

## 1. Projenin kimliği ve kapsamı
Sohbetlerde ürün önce CineTrack adıyla ele alınmış, daha sonra teknoloji hissi veren Türkçe/uydurma premium isim arayışı sonucunda Cinethos adına evrilmiştir. Temel ürün alanı film ve dizi keşfi, izleme takibi, kişisel zevk profili, öneri üretimi ve kullanıcının kendi verisini yedekleyebilmesidir. Proje tek kullanıcı için geliştirildiği için mimari kararlar öncelikle kişisel kullanımın güvenilirliği ve performansı üzerinden verilmiştir.

## 2. Gereksinimlerin gelişimi

### 2.1. Öneri ve kişisel profil
- Zevk profili için açık seçimler: derinlik = advanced; kontrol = hybrid; film/dizi kapsamı = hybrid.
- Profil, mevcut izleme geçmişinden otomatik oluşturulmalı.
- Her metrik için hangi film/dizi kayıtlarının o metriği etkilediği görülebilmeli. Bu, yalnızca bir skor göstermekten ziyade açıklanabilir profil yaklaşımıdır.
- Zevk profili, öneri algoritması ve ilişki keşif motoru birbirine bağlı ama ayrı sorumluluklar olarak ele alınmalıdır.
- Kullanıcı 27 Ekim'de zevk ve ilişki motorunun çalışmadığını ayrıca gündeme getirdi; sonrasında güncel sürümde çözüldüğü bu kaynak kümesinde kanıtlanmıyor.

### 2.2. Veri bütünlüğü ve GitHub yedekleme
- Kullanıcı yerel veriyi GitHub'dan indirebilmek ve GitHub'a yükleyebilmek; iki yönlü eşitlemenin gerçekten eşit olduğunu doğrulayabilmek istedi.
- Kaynak kod deposu ile kalıcı kullanıcı verisi deposunun ayrılması gündeme geldi.
- Kaynak sohbetlerde teşhis edilen sorunlar: boş veri deposunda henüz main dalı olmaması, fine-grained PAT'ın yeni depoyu kapsamaması veya Contents: Read and write yetkisinin eksik olması.
- Daha sonra verilen uygulama raporunda atomik JSON yazımı, bozuk dosyanın yedeği ezmesini önleme, UTF-8 bayt sınırı, derived profile hash, sync state (pending/syncing/succeeded/failed), kısmi hatada devam, 409 retry ve token maskeleme gibi iyileştirmelerin uygulandığı bildirildi.
- Aynı rapor, canlı GitHub push işleminin test sırasında yapılmadığını açıkça belirtiyordu. Bu nedenle test başarısı canlı uzak senkronizasyonun kanıtı değildir.

### 2.3. IMDb + TMDB
- Amaç IMDb puanlarını ve ek içerik verilerini TMDB ile birlikte kullanmaktı.
- Kullanıcı izinli API veya lisanslı erişimi öncelik olarak belirledi.
- IMDb'nin ücretsiz API anahtarı sunmadığı fark edildi. Kaynak sohbetlerde bu erişim problemini çözen doğrulanmış bir entegrasyon yöntemi yoktur.
- İzinsiz scraping veya erişim kısıtlarını aşma kararı alınmamıştır.

### 2.4. Excel yedek tasarımı
- İlk sekme profil özeti olmalı.
- Ayrı sekmeler: İzlenen, İzlenecek, İzleniyor, İlgilenmiyorum.
- Posterler solda; kart görünümü yaklaşık 6 satır x 4 sütun poster ızgarası olarak tarif edildi.
- İçerik satırında Film/Dizi etiketi, başlık ve yıl bulunmalı; başlık alanı uzun isimleri taşırmadan okunabilir kalmalı.
- Uygulama dosyası yaklaşık 20 MB iken ilk Excel çıktısının yaklaşık 10 KB olması, posterlerin hücreye sığmaması ve birkaç piksel genişliğinde görünmesi sorunları raporlandı. Sonraki mesajda dosyanın istenen şekilde oluştuğu, ancak poster boyutlarının hâlâ hatalı olduğu belirtildi. Tam son çözüm bu kaynak grubunda görünmüyor.

### 2.5. Tasarım ve marka
- Kullanıcı, liste sayısı arttığında profil avatarındaki içeriklerin alt satırlara erişilemez hâle gelmesini istemedi; kaydırılabilir/erişilebilir bir liste akışı talep etti.
- 4 Kasım'daki talep açıkça görünüm odaklıydı: hafıza ve gerçek işlev değil, yalnızca görsel tasarım.
- Marka hissi teknoloji, dil Türkçe, isim yapısı invented olarak belirlendi; Cinethos adı sonraki kaynaklarda ana marka olarak kullanıldı.

### 2.6. Android Native ve TMDB proxy
- 14 Aralık konuşmalarında TMDB API anahtarının APK içine konması ile proxy altyapısı arasında değerlendirme yapıldı.
- İlk aşamada proxy altyapısının kurulması, ancak uygulamaya henüz bağlanmaması kabul edildi.
- Sonraki adımlarda kullanıcı ortam değişkenini eklediğini ve devam ettiğini bildirdi; 21 Aralık'ta derlemenin başarısız olduğunu söyledi.
- Önceki merkezi depo güncellemesinde tmdb-proxy-service Vercel API-only servis iskeleti ve Preview ortamında TMDB_API_KEY Sensitive değişkeni bulunduğu rapor edilmişti. Son bilinen deployment BUILDING idi; READY veya gerçek TMDB yanıtı kanıtlanmış değildi.
- 15 Aralık'ta paylaşılan Compose profil ekranı kodu örnek/sample UI'dır. İçindeki persona, skorlar ve aylık izleme istatistikleri örnek veri olarak görülmelidir.

## 3. Sabit kullanıcı kararları
1. Tek kullanıcı kullanımını bozmayan bir sebep yoksa auth/ağ refaktörüne girme.
2. Modülerlik ve performans için gerekli değişiklikleri küçük, doğrulanabilir adımlarla yap.
3. Zevk profili advanced/hybrid olmalı ve metriklerin kaynakları açıklanabilmeli.
4. IMDb verisi yalnızca izinli/lisanslı yoldan alınmalı.
5. Görsel tasarım talebi açıkça appearance only ise iş mantığı ve veri davranışına dokunma.
6. Kaynak kod ve kullanıcı verisi yedeklerinin amaçları birbirine karıştırılmamalı.
7. Kullanıcıya public veri deposunun kişisel verileri herkese açacağı açıkça bildirilmeli.

## 4. Açık konular
- Proxy servis iskeletinin canlı dağıtımı ve Android entegrasyonu doğrulanmamıştır.
- Son derleme hatası çözülmüş görünmemektedir.
- İlişki keşif motorunun son durumu doğrulanmamıştır.
- Excel poster ölçüleri için son kabul testi eksiktir.
- GitHub sync için uygulama içindeki gerçek uzak uçtan uca doğrulama eksiktir.
- IMDb veri kaynağına erişim çözülmemiştir.

## 5. Kaynak ve güven düzeyi
Bu sentez, kaynak indeksinde UUID ile listelenen konuşmaların okunabilen metinlerine dayanır. Kod deposu ve ek dosyalar her konuşma için yeniden açılmadığından, uygulandı diye aktarılan bazı işler konuşma raporudur; bağımsız kod doğrulaması değildir.

## 2026-12-24 — Ek kaynak denetimi: Android Native, proxy ve dal konsolidasyonu

### 2026-11-14 — Proje Denetimi
Kullanıcı, CineTrack deposunun derinlemesine teknik ve UX denetimini istedi; sonraki iki turda güncel GitHub değişiklikleri önceki denetimle karşılaştırılarak tamamlanan, yarım kalan ve yeni önerilen işler ayrıştırıldı. Kaynakta bildirilen bir denetim noktasında 387/387 standart test, 362/362 taste testi ve 11/11 E2E testi başarılıydı; buna rağmen SQLite restore akışında rollback kayıtlarının süreç belleğinde tutulması ve önizleme-onay aralığında revision/hash doğrulamasının eksikliği P0 risk olarak kaldı. Bu sayılar 2026-11-14 tarihli denetim anına aittir; güncel CI sonucu değildir.

### 2026-12-14 — Android_Native (2)
Kullanıcı, TMDB API anahtarını geçici olarak Android build üzerinden kullanırken uygulamadan bağımsız bir proxy altyapısının da hazırlanmasını istedi. Kaynak konuşmada:
- Android doğrudan TMDB erişimi geçici çözüm olarak ele alındı; anahtarın APK'ya gömülmesinin çıkarılabilir olduğu açıklandı.
- Vercel üzerinde `tmdb-proxy-service` API-only altyapısı uygulamaya henüz bağlanmadan hazırlandı.
- GitHub Actions secret'ının proxy runtime secret'ına otomatik aktarılmadığı ayrıştırıldı.
- Vercel Preview yapılandırmasında `TMDB_API_KEY` değişkeninin `ANDROID_NATIVE` branch'i için tanımlı olduğu bildirildi.
- İlk deployment, Vercel Production Branch `master` üzerinden `tmdb-proxy-service` kök dizinini bulamadığı için başarısız oldu; çünkü klasörün yalnızca `ANDROID_NATIVE` dalında bulunduğu belirtildi.
- Ardından `ANDROID_NATIVE` dalındaki `efaa36d` commit'iyle yeni Preview deployment başlatıldı; son kaynak mesajındaki durum BUILDING idi. Başarılı deployment veya canlı TMDB yanıtı kanıtlanmadı.
- Kullanıcı, yapılan adımlardan sonra Android derlemesinin başarısız olduğunu bildirdi. Tam Gradle hata çıktısı bu kaynak kesitinde yer almıyor.

### 2026-12-21 — Dalları Birleştirme
Kullanıcı, Cinethos deposundaki 12 dalın uygun ana dallara aktarılmasını istedi. Asistanın son raporuna göre yalnızca `remediation/full-project-remediation` dalındaki iki dokümantasyon dosyası `master` dalına aktarıldı ve GitHub üzerinden doğrulandı:
- `docs/audits/BRANCH_CONSOLIDATION_REPORT.md`
- `docs/DEVELOPMENT_REMEDIATION_PLAN.md`

Kod içeren diğer dallar topluca birleştirilmedi. Bazı dallar test/build hataları veya mimari farklar nedeniyle korumaya alındı; bazıları için silinebilir önerisi verildi. Bu, kullanıcı tarafından dalların silindiği anlamına gelmez. Kullanıcıya bildirilen silme listesi ayrıca kontrol edilmeden dal silme işlemi yapılmış kabul edilmemelidir.

### Güncel yorum
Bu kaynaklar Cinethos'un web/TypeScript ve Android Native hatlarının birlikte yürüdüğünü, proxy servisinin uygulamaya bağlanmadan hazırlanmasının bilinçli bir ara karar olduğunu ve branch konsolidasyonunun yalnızca güvenli dokümantasyon aktarımıyla sınırlı kaldığını gösterir. Vercel Preview, Android build, TMDB canlı bağlantısı ve kalan branch'ler için güncel doğrulama gerekir.
