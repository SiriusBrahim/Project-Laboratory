# Cinethos — Proje Geçmişi

Bu tarihçe ChatGPT dışa aktarımında görülen proje konuşmalarına dayanır. Eski CineTrack adı ile yeni Cinethos adı aynı ürün ailesini ifade eder.

## Kronoloji

### 2026-10 — Öneri uygulaması, veri bütünlüğü ve yedekleme
- CineTrack kodu üzerinde inceleme ve modülerleştirme talep edildi.
- Tek kullanıcı kullanımında, mevcut deneyimi bozmadığı sürece auth/ağ refaktörlerinin ertelenmesi kararlaştırıldı.
- Yerel kullanıcı verisinin GitHub'dan indirilip GitHub'a yüklenmesi, gerçek çift yönlü senkronizasyon ve yerel/uzak veri sayılarının doğrulanması gündeme alındı.
- Veri kaybı riskleri, atomik JSON yazımı, bozuk dosya/yedek davranışı, dosya bazlı sync durumu ve hata sınıflandırması gibi konular için kapsamlı düzeltme spec'leri üretildi.
- Kaynak kod deposu ile kalıcı kullanıcı verisi deposunun ayrılması benimsendi. Boş veri deposunun main dalı bulunmaması ve fine-grained PAT Contents: Read and write yetkisi gibi kurulum sorunları kayda geçti.

### 2026-10 sonu — Zevk profili ve dışa aktarım
- Zevk profili için advanced derinlik ve hybrid kontrol yaklaşımı seçildi.
- Film/dizi kapsamı hibrit tutuldu; izleme geçmişinden otomatik profil oluşturulması ve her metriği etkileyen içeriklerin görülebilmesi istendi.
- IMDb + TMDB birlikte kullanımı araştırıldı. IMDb puanları ve ek içerik verileri hedeflendi; izinli/lisanslı erişim şartı benimsendi.
- Excel yedek tasarımında profil özeti ile İzlenen, İzlenecek, İzleniyor ve İlgilenmiyorum sekmeleri; poster, tür etiketi, ad ve yıl alanları kararlaştırıldı. Posterlerin hücreye sığmaması ve dosya boyutunun beklenenden küçük çıkması gibi uygulama sorunları raporlandı.

### 2026-11 — Ürün kimliği, tasarım ve denetim
- CineTrack için teknoloji hissi veren, Türkçe kökenli/uydurma premium marka adı arandı; ürün adı Cinethos olarak evrildi.
- Görsel tasarım iyileştirmeleri yapıldı; izleme listeleri büyüdüğünde profil avatarı içindeki listenin erişilebilir kalması istendi.
- Kod, mimari, güvenlik, UX ve yenilikçi özellikler açısından çok aşamalı denetimler ve tamamlanan/eksik işlere göre yenilenen planlar talep edildi.

### 2026-12 — Android Native ve proxy
- Android Native hattında TMDB anahtarını APK içine koyma seçeneği ile proxy altyapısı kurma seçeneği değerlendirildi.
- İlk etapta proxy altyapısının uygulamaya bağlanmadan kurulması kabul edildi.
- tmdb-proxy-service API-only servis iskeleti ve Vercel ortam değişkeni hazırlığı konuşuldu.
- 15 Aralık civarında Compose tabanlı profil ekranı örneği paylaşıldı. Bu örnek görsel tasarım prototipidir; örnek metrikler gerçek kullanıcı verisi değildir.
- 21 Aralık'ta dal konsolidasyonu ve proxy adımlarından sonra derleme başarısızlığı bildirildi. Bu dışa aktarımda hatanın sonradan giderildiğini kanıtlayan bir kullanıcı mesajı yoktur.

## Kaynak sınırı
Bu kayıt, sohbetlerdeki talepleri, kararları ve raporlanan sonuçları tarihsel olarak birleştirir. Konuşmada bir testin geçtiğinin bildirilmesi, güncel Cinethos deposunda aynı testin bugün de geçtiğini kanıtlamaz.
