# Outlook E-posta Arşivleme ve Metin Madenciliği

Outlook e-postalarını seçili klasör/alt klasörlerden toplu dışa aktarma; kitap parçalarını PDF/metin olarak sınıflandırma ve kullanıcının kendi hikâyesiyle anlamsal eşleştirme iş akışı.

## Kaynakta görülen gelişim
- Yeni Outlook/Office COM uyumsuzluğu ve IMAP kimlik doğrulama sorunlarından sonra IMAP tabanlı indirme yöntemi kullanıldı.
- Kullanıcı 1.015 e-postanın dönüştürüldüğünü bildirdi.
- Sonraki aşamada PDF arşivini sınıflandırma, kendi hikâyesiyle benzer parçaları bulma, etkileşimli klasör seçimi ve canlı ilerleme dashboard'u talep edildi.

## İlişkili fakat ayrı proje
[Kitap Parçaları Arşivleme Uygulaması](../kitap-parcalari-arsivi/) PDF parçalarının teknik metadata ve anlamsal kimliğini çıkarmaya odaklanır. Outlook projesi veri alma/ön işleme koludur; aynı ürün oldukları kanıtlanmamıştır.

Gizli kimlik bilgileri, e-posta adresleri ve tenant/account tanımlayıcıları bu arşiv özetine kopyalanmamıştır.