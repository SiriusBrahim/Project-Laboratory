# Cinethos (eski adıyla CineTrack) & CineBabylonTower

- **Tür:** Mobil Uygulama & Web Önizleme (Kotlin, Jetpack Compose, TypeScript/React, TMDB API)
- **Durum:** Aktif Geliştirme
- **Depo / Paket:** `6yildiz9-maker/cinetrack`, `SiriusBrahim/CineBabylonTower`

## Özet

Film ve dizi takip, keşif ve zevk profilleme platformu.

## Bilinen Detaylar ve Notlar

- Çok boyutlu zevk profili grafikleri (Spearman / Taste Archaeology) ve sıralı DVD rafları.
- 3D etkileşimli sarmal **CineBabylonTower** görsel keşif bileşeni.
- SQLite arşivleme + kalıcı geri yükleme günlüğü (Restore Journal), profil değiştirme yarış koşulu koruması, çevrimdışı kuyruk ve tipli API hata politikası.
- TVDB entegrasyonu kaldırıldı; mimari TMDB merkezli sadeleştirildi.
- Devam eden hedefler: Mobil-öncelikli yeni dashboard tasarımı, `App.tsx` ve çekirdek motorların tam modülerleştirilmesi, SQLite'ın ana veri kaynağına (Local-First) dönüştürülmesi ve Vercel preview dağıtımlarının düzeltilmesi.

## Açık İşler ve Sonraki Adımlar

- [ ] Güncel kod/durum taraması yap ve öncelikli açık maddeleri güncelle.

## ChatGPT Görüşmelerinden Eklenen Gereksinimler ve Kararlar

> Kaynak: Kullanıcının önceki ChatGPT proje konuşmaları. Bunlar geçmişte ifade edilmiş hedef ve kararları gösterir; kod deposunun bugünkü durumunu kanıtlamaz. Güncel uygulama taramasıyla doğrulanmalıdır.

### Ürün davranışı ve öneri motoru
- Kişisel film/dizi takip ve öneri deneyimi; listeler: **İzledim**, **İzleyeceğim**, **İzliyorum**, **İlgilenmiyorum/Gizle**.
- Favori oyuncular, öneri puanlamasında ve kullanıcı zevk profilinde etkili olmalıdır.
- “Sana Özel” hedefi 20 sonuçtur. “Sadece filmler” seçeneği TV içeriklerini kesin biçimde dışlamalı; TV içeriklerinin sıklığı film önerilerinin sayısını düşürmemelidir.
- “Önerileri güncelle” sonrasında kullanıcı tarafından listelenmemiş içerikler gereksiz yere tekrar gösterilmemelidir.
- Katalog önbelleği için yaklaşık 500 film + 500 dizi ölçeği konuşulmuştur; kalan kayıt sayısı yaklaşık 250/250 seviyesine yaklaşınca yenileme fikri belirtilmiştir. Bunlar hedef/önceki tasarım notlarıdır, kesin güncel limit değildir.
- İzleme geçmişinden otomatik profil çıkarımı; gelişmiş ve hibrit zevk profili; film/dizi kapsamı; metriklerin önerilere etkisini açıklayan arayüz istenmiştir.
- “Zevk Haritası / İlişki Keşif Motoru” için merkez profil etrafında izleme geçmişi ve öneri düğümleri; anlamsal, atmosfer, kavram, karşıtlık, kişi ve evren ilişkileri düşünülmüştür. Daha önce bu grafikte hata yaşandığı bildirilmiştir.

### Veri, yedekleme ve arayüz
- Tek kullanıcı kullanımı şimdilik kabul edilebilir; ağ/kimlik doğrulama mimarisi sırf genel mimari kaygıyla yeniden tasarlanmamalı, gerçek kullanıcı sorunları varsa ele alınmalıdır.
- Yerel veri ve yedekleme yaklaşımı önemlidir. Favori oyuncuların arayüzde görünmesine rağmen yedek veride eksik kalması daha önce rapor edilmiştir.
- Excel yedeği için özet + 4 sekme ve poster ızgarası fikri konuşulmuştur.
- Profil avatarı ve kaydırılabilir izleme listesi arayüz gereksinimleri arasında yer almıştır.
- IMDb verisi ekleme isteği dile getirilmiş, ancak API/lisans erişimi doğrulanmadan uygulanabilir kabul edilmemelidir; TMDB mevcut ana kaynaktır.

### Çalışma ilkeleri
- Modülerlik ve performans iyileştirmeleri tercih edilir; kullanıcı açıkça istemedikçe gereksiz ağ/kimlik doğrulama refaktörlerinden kaçınılmalıdır.
- Görsel tasarım çalışması için kullanıcı ayrıca yalnızca boş uygulama ve görünüm odaklı tasarım istediğini belirtmiştir; bu aşamada mevcut özelliklerin tümünü uygulamaya dönüştürmek yerine ekran mimarisi ve görsel dil ele alınmalıdır.
