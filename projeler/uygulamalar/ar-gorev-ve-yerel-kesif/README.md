# AR Destekli Görev ve Yerel Keşif Uygulaması

- **Tür:** Konum tabanlı görev, artırılmış gerçeklik ve yerel işletme ödül platformu
- **Durum:** Konsept / ürün taslağı
- **Platform:** Öncelikli mobil uygulama; AR harita ve konum servisleri

## Ürün Fikri

Kullanıcıların gerçek dünyada görevler tamamlayarak ilerleme kaydettiği; yerel işletmelerin bu görevleri indirim, avantaj veya deneyim ödülleriyle desteklediği bir keşif ve motivasyon uygulaması.

## Temel Deneyim

1. Kullanıcı yakındaki veya seçtiği bölgedeki görevleri harita üzerinden keşfeder.
2. AR destekli haritada motivasyon noktaları, görev işaretleri ve keşif hedefleri görünür.
3. Kullanıcı görevin koşullarını yerine getirir; konum, QR/NFC veya görev kanıtı gibi uygun doğrulama yöntemiyle tamamlamayı bildirir.
4. Tamamlanan görevler puan, rozet, seviye veya seri ilerlemesi sağlar.
5. İş ortağı yerel işletmeler, görev ödülü olarak indirim veya ayrıcalık tanımlar.
6. Kullanıcı ödülü işletmede doğrulanabilir tek kullanımlık kodla kullanır.

## Roller

- **Kullanıcı:** Görevleri keşfeder, tamamlar, ödül kazanır.
- **İşletme:** Görev/ödül tanımlar, kullanım koşulu ve stok sınırı belirler.
- **Platform yöneticisi:** İşletme doğrulaması, kötüye kullanım kontrolü ve görev moderasyonu yapar.

## Temel Modüller

- Harita ve AR görünümü.
- Görev kataloğu, görev adımları ve doğrulama.
- Puan, rozet, seviye ve günlük/haftalık hedefler.
- Yerel işletme profili ve ödül cüzdanı.
- Tek kullanımlık ödül kodu ve kullanım doğrulaması.
- Konum sahteciliği ve tekrar kullanım önleme.
- İşletme paneli ve kampanya analitiği.

## Güven ve Gizlilik

Konum verisi yalnızca görev deneyimi için gerekli olduğu ölçüde ve açık izinle işlenmeli. Sürekli arka plan konum takibi varsayılan olmamalı. AR/konum doğrulaması tek başına ödül güvenliği sayılmamalı; QR, kısa süreli token veya işletme onayıyla desteklenmeli.

## MVP Sınırı

İlk sürümde AR yerine harita üzerinde görev noktaları ve QR doğrulama ile pilot yapılabilir. İşletme ağı ve görev ekonomisi doğrulandıktan sonra AR katmanı eklenir.

## Açık Kararlar

- İlk pilot şehir ve işletme kategorisi.
- Görevlerin kullanıcı mı, işletme mi, platform mu tarafından üretileceği.
- Ödül finansmanı ve işletme komisyon modeli.
- Konum doğrulama ve kötüye kullanım risk modeli.
- AR altyapısı ve cihaz uyumluluğu.

## Archive v2 kaynak kaydı

AR Görev ve Yerel Ödül Uygulaması fikrinin özgün sohbet/karar arşivi [`sources/`](./sources/) altında; tarihsel kaynak indeksi [`sources/ARCHIVE_README.md`](./sources/ARCHIVE_README.md) dosyasında korunur. Bu arşiv mevcut ana dal ürün taslağının yerine geçmez.
