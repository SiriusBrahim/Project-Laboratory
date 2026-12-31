# Cinethos (CineTrack) / Film-Dizi Takip Uygulaması - Kararlar

## Doğrulanmış kararlar

- Bu arşiv sohbetlerde açıkça ifade edilen kararları ve tercihleri kaydeder.
- Belirsiz veya varsayıma dayalı bilgiler proje kararına dönüştürülmemiştir.

## Belirtilmemiş / Açık soru

- Proje kapsamındaki açık kararlar, tamamlanmış bir karar olarak işaretlenmemiştir.
- Kararların güncel ürün davranışına göre yeniden teyit edilmesi gerekir.

## Birleşik Sohbet Analizi (ChatGPT Eklendi)

- Ham sohbet kaynakları: Gemini `22`, ChatGPT `10`.
- Güncel karar ve özelliklerin kanıtı: `TIMELINE_VE_KARARLAR.md`.
- Bu bölüm, ham sohbet metninin tarihli ve dosya seviyesindeki kanıtına dayanır; bu dosya tek başına yeni bilgi üretmez.
- Belirtilmemiş mimari, içerik veya yol haritası maddeleri uydurulmamalıdır.<!-- 2026-12-26 Dokuman guncelleme kaydı -->

## Dış Kaynak Güncellemesi (2026-12-26)

- Dış kaynak dosyası sayısı: **25**.
- Kaynaklar: `sources/external_sources/` altında tutulur.
- Birebir kaynak kopyası ve SHA-256 kaydı: `sources/EXTERNAL_SOURCES.md`.
- Kaynak dosyaları ham sohbetleri değiştirmez; doğrulanmış ve eklenmiş kaynaklar harici kanıt olarak değerlendirilir.


## 2026-12-31 — Kaynaklardan çıkarılan açık kullanıcı kararları

Aşağıdaki maddeler, timeline ve doğrudan kaynak indeksindeki kullanıcı taleplerine dayalıdır. Bunlar güncel kodun bu gereksinimleri karşıladığını tek başına kanıtlamaz.

### Ürün ve izleme akışı
- Film ve dizi kataloğunda yayın yılı, tür, oyuncular, puan ve görsel metadata'sı bulunması; arama/keşiften kişisel listeye ekleme ve izleme durumunu değiştirme temel ürün hedefidir (2025-10-30).
- İzleme durumları için izlenen, izlenecek, izliyorum ve yarım bırakılan içerik ayrımı istenmiştir (2026-04-09).
- Profilde en iyi 10 film/dizi, toplam izleme süresi, tür ve oyuncu istatistikleri gösterilmesi ilk gereksinimlerde yer alır (2025-10-30).

### Veri ve öneri sistemi
- IMDb verisi için izinsiz scraping varsayımı yerine izinli API/lisans yolu önceliklendirilmelidir (2026-10-25).
- Zevk profili derinliği Advanced, kontrol yaklaşımı Hybrid ve film/dizi kapsamı Hybrid olarak seçilmiştir; profilin mevcut izleme geçmişinden otomatik oluşması ve metriklerin hangi içeriklerden etkilendiğinin görülebilmesi istenmiştir (2026-11-01).
- İçerik eklendikçe profilin gereksiz tam yeniden hesaplama yapmadan güncel kalması için artımlı/etkin güncelleme yöntemleri araştırılmalıdır; seçilecek algoritma ve güncel uygulama davranışı ayrıca doğrulanmalıdır (2026-11-06).

### Android ve depo yönetimi
- Android Native sürümünün HTML/Web sürümüyle bağımsız denetlenmesi ve parite yol haritası üzerinden ilerlemesi istenmiştir (2026-12-04, 2026-12-09).
- Proxy'nin uygulamaya bağlanmadan bağımsız kurulması kullanıcı tarafından kabul edilmiştir; bu kabul, canlı proxy veya entegrasyonun başarıyla çalıştığını kanıtlamaz (2026-12-14).
- Profil ekranı istatistiklerinde beş sütun yerine dört sütun kullanılması, yinelenen tamamlanan metriğinin kaldırılması ve grafik çubuklarının gerçek verinin maksimumuna göre ölçeklenmesi istenmiştir (2026-12-15).
- Dallar birleştirilirken aktif çalışma dallarının korunması ve herhangi bir dal silinmeden önce kullanıcıya haber verilmesi istenmiştir (2026-12-21). Dal adları ve mevcut durum güncel GitHub kaynağından ayrıca doğrulanmalıdır.

## Karar olmayanlar / doğrulama sınırı

- Sohbetlerdeki asistan mimari önerileri, kod patch raporları, test sonuçları ve tasarım puanları güncel çalışan sistem kanıtı değildir.
- Kullanıcının talep ettiği özellikler, güncel uygulama dalında mevcut veya tamamlanmış sayılmadan önce kod/CI/cihaz kanıtıyla eşleştirilmelidir.
