# Cinethos (eski adıyla CineTrack) & CineBabylonTower

- **Tür:** Mobil Uygulama & Web Önizleme (Kotlin, Jetpack Compose, TypeScript/React, TMDB API)
- **Durum:** Aktif Geliştirme
- **Depo / Paket:** `SiriusBrahim/Cinethos` (ana kaynak), `SiriusBrahim/CineBabylonTower` (bağımsız 3D bileşen prototipi)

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


## Kaynak Depo ve Güncel Teknik Durum — 21 Aralık 2026

- **Ana kaynak deposu:** [SiriusBrahim/Cinethos](https://github.com/SiriusBrahim/Cinethos). Eski `6yildiz9-maker/cinetrack` adresi güncel ana kaynak olarak kullanılmamalıdır.
- **Web/ana hat:** `master` dalı. 21 Aralık itibarıyla son doğrulanan commit: `196d493`; dal birleştirme denetim raporu ve geliştirme remediasyon planı master'a alınmıştır.
- **Android Native:** `ANDROID_NATIVE` dalı. 21 Aralık itibarıyla son doğrulanan commit: `efaa36d`.
- **TMDB proxy altyapısı:** Android Native dalında `tmdb-proxy-service/` altında bağımsız API-only Vercel servis iskeleti bulunur (`api/`, `src/`, `package.json`, `vercel.json`). Bu servis, uygulamanın içine henüz bağlanmış kabul edilmemelidir.
- **Proxy ortam değişkeni:** Vercel Preview ortamında `TMDB_API_KEY` değişkeninin Sensitive olarak tanımlandığı bildirilmiştir. Anahtarın kendisi hiçbir dokümana veya depoya yazılmamalıdır.
- **Dağıtım doğrulaması:** `efaa36d` sonrası Vercel dağıtımının son bilinen durumu `BUILDING` idi. Bu kayıt, dağıtımın başarıyla tamamlandığını kanıtlamaz; canlı endpoint ve gerçek TMDB yanıtı ayrıca doğrulanmalıdır.
- **Dal temizliği:** 21 Aralık'ta remediasyon dokümanları `master` dalına alındı. Dal kararlarının ayrıntısı kaynak depodaki `docs/audits/BRANCH_CONSOLIDATION_REPORT.md` ve `docs/DEVELOPMENT_REMEDIATION_PLAN.md` dosyalarındadır.

> Bu bölüm depo/commit ve konuşmada bildirilen işlem durumunu kaydeder. Proxy'nin canlı çalıştığı, Android uygulamasına bağlandığı veya tüm TMDB isteklerinin proxy üzerinden geçtiği anlamına gelmez.

## Archive v2 kaynak kaydı

CineTrack/Cinethos sohbet sentezleri, tarihsel kod/HTML/PDF ekleri ve kaynak eşlemesi [`sources/`](./sources/) altında, tarihsel kaynak indeksi [`sources/ARCHIVE_README.md`](./sources/ARCHIVE_README.md) dosyasında korunur. Bu kaynaklar mevcut [SiriusBrahim/Cinethos](https://github.com/SiriusBrahim/Cinethos) deposundaki kodun güncel derlenebilirliği veya dağıtım durumunun kanıtı değildir.
