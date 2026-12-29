# Outlook E-posta Arşivleme ve Metin Madenciliği

Outlook e-postalarını seçili klasör/alt klasörlerden toplu dışa aktarma; kitap parçalarını PDF/metin olarak sınıflandırma ve kullanıcının kendi hikâyesiyle anlamsal eşleştirme iş akışı.

## Kaynakta görülen gelişim
- Yeni Outlook/Office COM uyumsuzluğu ve IMAP kimlik doğrulama sorunlarından sonra IMAP tabanlı indirme yöntemi kullanıldı.
- Kullanıcı 1.015 e-postanın dönüştürüldüğünü bildirdi.
- Sonraki aşamada PDF arşivini sınıflandırma, kendi hikâyesiyle benzer parçaları bulma, etkileşimli klasör seçimi ve canlı ilerleme dashboard'u talep edildi.

## İlişkili fakat ayrı ürünler

- [Kitap Parçaları Arşivleme Uygulaması](../kitap-parcalari-arsivi/) 23.10.2026 tarihinde şekillenen, yaklaşık 1.000 PDF kitap parçasına teknik metadata ve anlamsal kimlik veren, doğal dilde arama/ilişki keşfi sunan ayrı katalog uygulamasıdır. Outlook projesi e-posta verisini edinme ve PDF/TXT ön işleme hattıdır; iki ürün iş akışı olarak bağlanabilir ama tek uygulama oldukları kanıtlanmamıştır.
- [PDF–EPUB Dönüştürücü](../pdf-epub-donusturucu/) PDF/görsel dosyasından e-kitap formatı üretmeye odaklanır. Outlook'un veri edinme hattı veya Kitap Parçaları Arşivi'nin semantik kataloğu değildir.

## Önerilen veri yaşam döngüsü (kanıtlanmış entegrasyon değildir)

Outlook e-postaları dışa aktarılır → kitap parçası PDF/TXT dosyaları elde edilir → Kitap Parçaları Arşivi bu dosyaları metadata/anlamsal kimlikle kataloğa alabilir. Bu ilişki kaynak amaçlarının uyumuna dayalıdır; otomatik entegrasyon veya ortak kod tabanı kanıtı değildir.

Gizli kimlik bilgileri, e-posta adresleri ve tenant/account tanımlayıcıları bu arşiv özetine kopyalanmamıştır.