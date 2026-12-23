# İZ GAME — Ayrıntılı Kaynak Sentezi

## Kaynak ve sınırlar
- Kaynak: 2026-05-23 “İZ GAME”, conversation ID `6a11d089-5f2c-83eb-b00a-032cd5a6eec8`.
- Dışa aktarımda 51 metin içeren mesaj düğümü bulundu. Sohbetin ilk mesajında mevcut konsept dosyasına referans var; dışa aktarımda dosya içeriği bu metin dökümünde görünmediğinden o ekin ayrıntıları doğrulanmış kaynak olarak kullanılmadı.
- Kullanıcı önce planlama istedi, sonra MVP istemediğini ve tam oyunun tasarlanmasını istedi.
- En son kullanıcı düzeltmesi, önceki konsept sapmalarını açıkça düzeltti ve nihai temel gereksinimdir.

## 1. Tasarımın evrimi
İlk konuşma, oyuncunun kendi izlerini navigasyon olarak kullandığı görünmez labirent fikri etrafında başladı. Asistan bunu psikolojik keşif, hafıza navigasyonu ve minimal bilimkurgu olarak genişletti; bilinç simülasyonu, silinen izler ve unutulmama mücadelesi gibi lore önerdi.

Kullanıcı MVP istemediğini belirterek tam ölçekli oyun tasarımını talep etti. Bunun ardından asistan beş ana akt + final; iz türleri, hafıza enerjisi, görsel bozulma, ses navigasyonu, isteğe bağlı düşmanlar, mobil kontroller ve premium model önerdi. Daha sonra gerçekçi 3D yerine 3D hissi tercih edildi; 2.5D raycast sunum ve retro teknikle modern psikolojik deneyim yaklaşımı konuşuldu.

## 2. IZ: Sıfır Noktası tasarım paketi (asistan önerisi)
Asistan yeni anlatı kimliği olarak “IZ: Sıfır Noktası” adını önerdi. Bu tasarımda:
- oyuncu bir hafıza/kimlik katmanında uyanır;
- izler yalnızca rota değil, düğüm, kesik, başkasına ait veya kalıcı veri türleridir;
- “Hatırla” ve “Unut” eylemleri izleri korur/siler;
- yankı kopyaları geçmiş hareketleri tekrarlar ve bulmacalara katılır;
- Düzelticiler izleri silen, kopyalayan, kilitleyen veya tanıklık eden tehditler olarak önerilir;
- altı hafıza katmanı/bölüm ve üç final (Silinme, Devam, Birleşme) önerilir.
Bunlar asistanın kapsamlı tasarım önerileridir; son kullanıcı düzeltmesiyle uyumları ayrıca seçilmelidir.

## 3. Kullanıcının belirleyici düzeltmesi
Kullanıcı, oyunun istediği gibi ilerlemediğini belirterek şu net modeli tarif etti:
- Duvarlar/engeller oyun ekranında görünür olmalı; gerçekçi duvar dokusu zorunlu değil, tek renk engel olabilir.
- Sağ üst mini map'te duvarlar görünmemeli.
- Mini map, oyuncunun gittiği yönleri kısa kuyruk iziyle göstermeli.
Asistan önceki yanlış yönü kabul etti ve bunu “görerek ilerlediğin, fakat haritasını ancak hareket ettikçe kısmen oluşturabildiğin 2.5D labirent” olarak yeniden ifade etti.

## 4. Son gereksinimin işlevsel yorumu
Ana sahne oyuncunun önündeki duvarları, koridorları ve engelleri gösterecek. Mini map ise topolojik labirent haritası değildir: duvar/kapı/çıkış geometrisi sunmaz; oyuncu yön oku ve sınırlı geçmiş hareket kuyruğunu gösterir. Kuyruğun uzunluğu ve ömrü henüz sayısallaştırılmamıştır.

## 5. Teknik/görsel tartışmalar
- 2D üstten planlı dünya + raycast/2.5D perspektif önerildi.
- Düşük FOV, ağır kamera dönüşü, fog, gradient sky, vignette ve hafif ghosting/chromatic aberration önerileri tartışıldı.
- Grid tabanlı ve serbest hareket seçenekleri karşılaştırıldı; serbest hareket + ağır momentum asistanın tercihi olarak sunuldu, kullanıcı kararı değildir.
- Mobilde sol hareket alanı, sağ kamera alanı ve alt orta aksiyon butonu tasarlandı; strafe olmaması önerildi.

## 6. Karar ve açık noktalar
Kesin kullanıcı gereksinimi görünür engeller + duvarsız mini map + kısa kuyruk izidir. Tam hikâye/aktlar, düşmanlar, hafıza mekaniği, final sistemi, oyun motoru, platform kapsamı, bölüm sayısı, hareket modeli ve gelir modeli henüz kesinleşmiş değildir. Kodlama veya build yapılmamıştır.

## 7. Devralacak geliştirici için kritik not
İlk prototipte yalnızca görsel/mini-map davranışını doğrula: görünür 2.5D duvarlar, mini map'te duvar çizilmemesi, yön oku ve zaman/uzunluk sınırlı kuyruk. Bu davranış doğrulanmadan lore veya karmaşık iz sistemini genişletme.
