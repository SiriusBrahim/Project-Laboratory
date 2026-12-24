# Ayrıntılı Kaynak Sentezi — KPSS Tercih Analizi ve Excel Otomasyonu

## 1. Amaç
Kullanıcı, KPSS merkezi yerleştirme kılavuzundaki çok sayıda kadro/pozisyon satırını kişisel uygunluk şartlarına göre elemek ve kalanları yerleşme ihtimali açısından sıralamak için Excel tabanlı, denetlenebilir bir sistem istedi. İlk istek yalnızca yapay zekâ promptu hazırlamaktı; süreç tüm tabloyu Excel'e aktarma ve dinamik filtreleme tasarımına dönüştü.

## 2. Mezuniyet filtresi
- İlk örnek kodlar 4503 (Kamu Yönetimi) ve 4001 (herhangi bir lisans) idi.
- Kullanıcı bu kodların kişiye özel olduğunu, genel promptta sabit olmaması gerektiğini belirtti.
- Kullanıcı bir veya daha fazla mezuniyet kodu seçebilmelidir.
- Seçilen kodların tamamı her NİT sütununda ayrı ayrı aranmalıdır.
- OR mantığı geçerlidir: herhangi bir NİT hücresinde seçili kodlardan en az biri varsa tam satır dahil edilmelidir.
- NİT sütunu sayısı 19 olarak görülmüş olsa da sabitlenmemelidir.
- Eşleşen satırların bütün sütunları ve orijinal hücreleri korunmalıdır.

## 3. Özel koşul filtresi
- Mezuniyet filtresinden geçen satırlardaki bütün nitelik kodları çıkarılmalı; mezuniyet kodları çıkarıldıktan sonra kalan kodlar özel koşuldur.
- Kod açıklamaları özel koşullar tablosundan; bu açıklamaların yönlendirdiği genel bilgi anlamları ilgili genel bilgiler tablosundan alınmalıdır.
- Cinsiyet kodları da özel koşuldur. Kullanıcı, 1101/1103 örneklerinin ayrı bir sınıfa ayrılmasına açıkça itiraz etti.
- Kullanıcı karşılamadığı koşulları işaretleyebilmeli; işaretlenen kodlardan herhangi biri herhangi bir NİT sütununda varsa satır nihai listeden çıkarılmalıdır.
- Kodlar tam eşleşmeyle kontrol edilmeli, NİT sayısı sabitlenmemelidir.

## 4. Beş sayfalı mimari
1. Özet ve Filtreleme Paneli: mezuniyet kodları çoklu seçim filtresi, özel koşul karşılamama işaretleri ve toplam/kalan/elenecek satır sayıları.
2. Tüm Kadrolar: kaynak PDF'deki bütün kadro ve pozisyon satırları; orijinal başlık, sütun sırası ve hücre verileri korunmuş sabit tablo.
3. Mezuniyet Filtresi Sonuçları: seçili mezuniyet kodlarından en az birini herhangi bir NİT sütununda içeren satırların tam kopyası.
4. Kalan Özel Koşul Kodları: Sayfa 3'teki satırlardan mezuniyet kodları çıkarıldıktan sonra kalan kodların açıklamaları, genel bilgi yönlendirmeleri ve kullanıcı işaretleri.
5. Nihai Tercih Listesi: karşılanmadığı işaretlenen özel koşullardan herhangi birini içeren satırların çıkarılmasıyla kalan tam satırlar.

Kullanıcı, özel koşul sayfasındaki “Hayır” seçiminin nihai listeyi etkilemediğini tespit etti ve formül düzeltmesi istedi. Ancak son formülün kesin olarak çalıştığına dair kaynak kanıtı yoktur.

## 5. Veri ve dosya geçmişi
- Kullanıcı ilk etapta yanlış tablo yüklediğini, ardından orijinal tabloyu verdiğini belirtti.
- İlk filtre denemesinde tüm tabloya 4503/4001 filtreleri uygulanarak 111 satır elde ettiğini bildirdi.
- Sohbet eklerinde iki ÖSYM PDF'si ve KPSS_2026_2_Tercih_Otomasyonu-v3.xlsx dosyası metadata'sı bulunur.
- Bir Google Sheets dosyası üzerinden özel koşul sekmesi ve formül problemi tartışıldı.
- Kaynak eklerinin metadata'sı bu GitHub arşivine binary aktarım kanıtı değildir.

## 6. Tercih sıralaması ve puanlama
- Kullanıcı uygunluk filtrelerinden sonra 111 satırdan 100 satır kaldığını bildirdi.
- Şehir ve pozisyon türünü öncelikli ayrım saymadı; yerleşme ihtimali daha yüksek seçenekleri sıralamak istedi.
- P1'e kullanıcı puanı, P sütununa yüzde/puanlama çıktısı girmek üzere formül geliştirildi.
- Taban puanı olmayan Tüketici Hakem Heyeti Raportörü için geçmiş taban puanı bulunamadığı durumda 80 puan, yalnızca kullanıcının deneme hesabındaki varsayım olarak seçildi.
- Taban puan ile kullanıcı puanı farkının işaretine göre farklı avantaj mantığı istendi: taban puan kullanıcı puanından yüksekse fark küçüldükçe avantaj; kullanıcı puanı tabanı geçiyorsa fark büyüdükçe avantaj.
- Q sütununda farkı gösterme, kontenjan ve tavan puanlarını hesaba katma konuşuldu.
- Kullanıcı P/Q/R sütunlarını koruyup yeni modellemeyi boş sütunlarda denemek istedi.
- İl E, ilçe F sütunlarıdır. MERKEZ, TÜM İLÇELER ve boş ilçe değerleri ayrı kayıt türleridir.
- İl/ilçe nüfusu ve tercih yoğunluğu katsayısı konuşuldu; uzun yöntem yerine basit eşleşme/formül yaklaşımı arandı.
- Son sohbette otomatik sıra numarası formülü istendi; bütün formüllerin son durumda çalıştığı doğrulanmadı.

## 7. Açık riskler
- PDF/OCR aktarımında satır/sütun kayması ve eksik NİT verisi olabilir; tercih kodu ve satır sayısı üzerinden doğrulama gerekir.
- Nitelik kodları normalize edilip tam eşleşmeyle aranmalıdır.
- OR mezuniyet filtresi, özel koşul kodu çıkarımı ve “karşılamıyorum” seçiminin nihai listeden eleme yapması örneklerle test edilmelidir.
- Geçmiş puanlar kurum, pozisyon, il/ilçe ve yerleştirme dönemi eşleşmesiyle kullanılmalıdır.
- 80 puan varsayımı resmî taban puanı değildir.
- Yüzde çıktıları gerçek yerleşme olasılığı olarak sunulmamalıdır. Kontenjan, puan farkı ve nüfus tek başına istatistiksel olasılık oluşturmaz.
- Nüfus yoğunluğu tercih yoğunluğunun doğrudan ölçüsü değildir.

## 8. Kullanıcı kararı / asistan önerisi ayrımı
Kullanıcı kararları: dinamik kod seçimi, OR mantığı, tüm NİT sütunlarını tarama, eksiksiz satır aktarımı, beş sayfa mimarisi, cinsiyet kodlarının özel koşul sayılması, karşılanmayan koşullarla eleme, P/Q/R alanlarını koruma, il/ilçe E/F sütunları ve yerleşme ihtimaline göre sıralama.

Asistan önerileri veya doğrulanmamış tasarımlar: puanlama katsayıları, formül mimarileri, il/ilçe ağırlıkları ve olasılık ölçekleri. Bunlar istatistiksel olarak doğrulanmış nihai model sayılmamalıdır.
