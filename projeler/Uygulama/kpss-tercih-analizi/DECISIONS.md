# Kararlar ve Kısıtlar

## Kullanıcı kararları
- Yapay zekâ bütün kadro/pozisyon verilerini Excel'e aktarmalı; kullanıcı filtreleri kendisi uygulayabilmelidir.
- Ana kaynak sayfası eksiksiz ve değişmez veri tablosu olmalıdır.
- NİT sütunlarının sayısı sabitlenmemeli; tüm NİT sütunları taranmalıdır.
- Mezuniyet nitelik kodları kullanıcı tarafından girilebilir/değiştirilebilir olmalıdır. 4503 ve 4001 yalnızca kişisel örneklerdir.
- Bir veya daha fazla mezuniyet kodu seçildiğinde OR mantığı kullanılmalı; herhangi bir NİT hücresinde seçili kodlardan en az biri varsa tam satır dahil edilmelidir.
- Eşleşen satırların tüm orijinal sütunları ve hücreleri korunmalıdır.
- Mezuniyet kodları çıkarıldıktan sonra kalan kodlar özel koşuldur.
- Özel koşulların anlamı ÖSYM özel koşullar tablosundan, yönlendirdiği genel bilgi anlamı ilgili genel bilgiler tablosundan alınmalıdır.
- Cinsiyet kodları da özel koşuldur; ayrı eleme sınıfına ayrılmamalıdır.
- Karşılanmadığı işaretlenen özel koşullardan herhangi birini içeren satır nihai listeden çıkarılmalıdır.
- Kullanıcı için şehir ve pozisyon türü öncelikli ayrım değildir; amaç yerleşme ihtimali yüksek seçenekleri sıralamaktır.
- P/Q/R sütunlarındaki mevcut veriler korunmalı, yeni denemeler boş sütunlarda yapılmalıdır.
- İl E, ilçe F sütunlarıdır. MERKEZ, TÜM İLÇELER ve boş ilçe değerleri ayrı ayrı ele alınmalıdır.

## Geçici varsayımlar
- Tüketici Hakem Heyeti Raportörü için 80 puan kullanımı, belirli bir hesaplama denemesi için seçilmiştir; resmî taban puan değildir.
- Yüzde çıktıları istatistiksel olarak doğrulanmış gerçek olasılık değildir; en fazla karşılaştırmalı sıralama göstergesi olabilir.
- Kontenjan, puan farkı ve coğrafi tercih etkisi ancak gerçek geçmiş verilerle kalibre edilirse güvenilir olur.

## Asistan önerileri
- Dinamik filtreler, yardımcı sütunlar ve kaynak/sonuç sayfalarının ayrılması.
- Ham başarı, net başarı, puan farkı ve tahmini katsayıların birbirinden ayrılması.
- İl/ilçe katsayısı için ayrı ve denetlenebilir yardımcı tablo kullanılması.
