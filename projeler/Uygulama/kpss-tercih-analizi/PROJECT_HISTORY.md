# Proje Geçmişi

## 2026-12-17 — İlk filtreleme yaklaşımı
Kullanıcı, 50–55 sayfalık KPSS tercih kadro tablosundan kendisine uygun satırları yapay zekâ yardımıyla bulmak için prompt istedi. İlk kişisel örnekte 4503 (Kamu Yönetimi) ve 4001 (herhangi bir lisans) kodlarını verdi. Aramanın OR mantığıyla yapılması, bütün NİT sütunlarının ayrı ayrı taranması ve iki kodun aynı satırda bulunmasının şart koşulmaması gerektiğini belirtti. Daha sonra bu kodların kişiye özel olduğunu, genel promptta sabit yazılmayıp kullanıcının gireceği dinamik kod alanı bulunmasını istedi.

## 2026-12-17 — Prompttan Excel veri sistemine geçiş
Kullanıcı, yalnızca uygun satırların metin olarak listelenmesi yerine tüm kadro tablosunun Excel'e aktarılmasının ve filtrelerin kullanıcı tarafından uygulanmasının daha hızlı ve denetlenebilir olacağını söyledi. İlk filtre denemesinde 4503/4001 kodlarıyla 111 satır elde ettiğini bildirdi. Ardından tüm özel koşul kodlarının ayrı değerlendirilmesini ve karşılanmayan koşullara göre nihai listenin oluşturulmasını tarif etti.

## 2026-12-17 — Beş sayfalı çalışma kitabı
Kullanıcı beş sayfalı mimariyi belirledi:
1. Özet ve filtreleme paneli.
2. Bütün kadro/pozisyon satırlarının eksiksiz ve değişmez kaynak tablosu.
3. Seçilen mezuniyet kodlarıyla eşleşen tam satırlar.
4. Sayfa 3'te mezuniyet kodları çıkarıldıktan sonra kalan özel koşul kodları, açıklamaları, genel bilgi yönlendirmeleri ve kullanıcı işaretleri.
5. Kullanıcının karşılamadığı olarak işaretlediği özel koşullardan herhangi birini içeren satırların elenmesiyle oluşan nihai liste.

Cinsiyet kodlarının da özel koşul kapsamına girmesi gerektiğini kullanıcı özellikle düzeltti; ayrı bir sınıf olarak ele alınmamalı.

## 2026-12-17–18 — Excel/formül denemeleri
Kullanıcı, oluşturulan v2/v3 çalışma kitabını ve Google Sheets görünümünü inceledi. Özel koşullar sayfasında “Hayır” seçildiğinde nihai listenin değişmemesi sorunu görüldü. Formülün hangi sayfaya/hücreye yazılacağı, noktalı virgül ayırıcı kullanımı ve satır ekleme/otomatik tablo davranışları üzerinde çalışıldı.

## 2026-12-18 — Nihai liste ve sıralama
Kullanıcı, uygunluk filtrelerinden sonra 111 satırdan 100 satır kaldığını bildirdi. Şehir ve pozisyon türünün kendisi için öncelikli olmadığını, yerleşme ihtimali daha yüksek seçenekleri sıralamak istediğini belirtti. Geçmiş taban puanları araştırıldı. Tüketici Hakem Heyeti Raportörü için geçmiş taban puanı bulunamadığı durumda 80 puanın yalnızca deneme hesabında varsayılmasını istedi.

P1 hücresine kullanıcının KPSS puanını girip P sütununda yüzde üreten bir gösterge geliştirilmesi konuşuldu. Taban puan-kullanıcı puanı farkının işaretine göre farklı avantaj mantığı, Q sütununda fark, kontenjan ve tavan puanı etkileri tartışıldı. Kullanıcı P/Q/R sütunlarındaki mevcut verilerin korunmasını, yeni hesaplamaların boş sütunlarda denenmesini istedi.

## 2026-12-18 — İl/ilçe faktörü
Kullanıcı nüfus yoğunluğu ve tercih eğiliminin sıralamaya etkisini araştırmak istedi. İl E, ilçe F sütunlarında; MERKEZ, TÜM İLÇELER ve boş ilçe gibi değerler olduğu belirtildi. Tüm il-ilçe eşleşmelerinin çıkarılması, mevcut eşleşmelerin düşülmesi ve boş ilçe değerlerinin de kapsanması için formüller istendi. Karmaşık katsayı çalışması yerine daha basit yöntem tercih edildi.

## Kaynak sınırı
PDF/XLS/XLSX eklerinin sohbet exportunda bulunması, bu GitHub klasörüne binary olarak yüklendikleri anlamına gelmez. Güncel çalışma kitabı ve son formül durumu ayrıca doğrulanmalıdır.
