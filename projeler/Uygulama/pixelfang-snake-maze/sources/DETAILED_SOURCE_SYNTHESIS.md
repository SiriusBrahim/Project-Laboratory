# Pixelfang: Snake Maze — Ayrıntılı Kaynak Sentezi

## Kaynak kapsamı

İki doğrudan sohbet, 30 sayfalık teknik denetim PDF'i ve iki tema karşılaştırma görseli temel alınmıştır:
- 2026-11-09 — Oyun İnceleme Raporu — `6af200d2-d448-83eb-9af5-37d2f0db9ae1`
- 2026-11-29 — Pixelfang geliştirme ve Android test kontrolü (10) — `6b0c29bf-34c0-83ed-885a-f74dbf911c8f`

PDF, 1,232,758 byte ve 30 sayfadır. PR #7'yi, PR #5/#6'dan devralınan değişiklikleri, Android/CI/test durumunu, teknik borçları ve P0–P5 önceliklendirmesini inceler. İki PNG, klasik ve modern tema/oynanış ekranlarını karşılaştırır. Bu ikili kaynaklar Library'de doğrulandı; GitHub'a binary aktarılmadı.

## Ürün kimliği ve kapsam

- Kullanıcı oyunu Android sürümüyle sürdürmeye karar verdi ve marka adını **Pixelfang: Snake Maze** olarak belirledi.
- Önceki kaynak depo/adlandırma: `6yildiz9-maker/SnakeMaze2026Android`; teknik denetim PDF'i `SiriusBrahim/PixelFang-Snake-Maze` deposunu referans verir. Bu iki repo adı kaynaklarda geçer; güncel repo/CI durumu bu arşiv düzeltmesinde yeniden denetlenmedi.
- Android paket adı, ayrı Library proje envanterinde `com.aiwhispers.snakemaze2026` olarak geçer; paket bilgisinin güncel build ile doğrulanması gerekir.
- Ana marka **PIXELFANG**, alt başlık **SNAKE MAZE**. Görsel yön: koyu grafit/siyah zemin, parlak yeşil vurgu ve sarı/diş ayrıntısı; klasik retro yeşil LCD teması ile modern neon tema birlikte sunulur.
- Oyun kapsamı: yılan + labirent/engeller; Maze, Classic, Time Attack ve Survival modları; özel yemler; kariyer/rütbe/başarım; tema sistemi; harita/labirent üretimi ve Android dağıtımı.
- Kullanıcı, oyun adı yerleşimi ile ikon/logo tasarımının teknik iş planına eklenmesini istedi. İki Library görseli tema yönünü ve menü/oynanış ekranlarını belgelemektedir.

## Kullanıcı tarafından belirtilen UX sorunları ve istekler

1. Özel yemlerin yılanın geliş açısına göre davranması beğenildi; fakat yemin hangi yönde/etkide tetikleneceği görsel olarak açıkça belirtilmelidir.
2. Uygulama arka plana alındığında arka plan sesi çalmaya devam ediyordu; Android yaşam döngüsünde ses durdurma/devam ettirme yönetimi gerekir.
3. İpucu/bilgi kartı oyun alanındaki grid hücrelerini kapatıyordu. Kart yerine grid'in üstünde ince bir bilgi çubuğu gösterilmeli ve yaklaşık 5 saniye sonra kaybolmalıdır.
4. Skor alanı kamera çentiğinin altında kalıyordu; Android safe-area/insets dikkate alınmalıdır.
5. Kullanıcının son teyidinde Modern tema sorunları ve Game Over ekranında donma hâlâ sürüyordu. Son kullanıcı UX testi yapılmamıştı.

## Kullanıcının onayladığı yem tablosu

| Yem | Puan / boy | Hız / özel etki | Ekranda kalma | Görünme |
|---|---|---|---|---|
| Normal | +1 puan, +1 boy | Standart | Süresiz, yenene kadar | Sabit ana yem |
| Altın | +5 puan, +2 boy | Standart | 8 sn | Orta, %18 |
| Buz | +1 puan, +1 boy | Hız %25 düşer, 5 sn | 9 sn | Orta, %15 |
| Zehir | -1 puan, -3 boy (minimum 3 kalır) | Hız %20 artar, 4 sn; engel gibi davranır | 12 sn | Orta, %15 |
| Hayalet | +2 puan, +1 boy | 5 sn engel ve kuyruktan geçiş etkisi | 7 sn | Düşük-orta, %12 |
| Gizem | Altın/Buz/Zehir/Hayalet etkisinin 2 katı | Seçilen etkinin iki katı; ör. +10 puan veya +4 boy | 7 sn | Düşük, %10 |
| Bonus | +10 puan, +1 boy | İkincil ekstra yem | 5 sn | Çok düşük; 50 puandan sonra her 10 yemde bir |

Bu tablo kullanıcı tarafından “bu şekilde günceller misin” denilerek onaylanan tasarım girdisidir; kodda tüm etkilerin doğru uygulandığı anlamına gelmez. Gerçek oyun içi davranış ayrıca test edilmelidir.

## Teknik denetim kapsamı

30 sayfalık PDF'in denetim başlıkları:
- Kod mimarisi ve yazılım kalitesi; oyun mekaniği; modların oynanabilirliği ve mod state'i.
- Harita/labirent tasarımı ve BFS erişilebilirlik kontrolü.
- Grafik, animasyon, arayüz ve Android cihaz uyumluluğu.
- Ses, titreşim, arka plan/ön plan yaşam döngüsü.
- Kayıt, ilerleme, bozuk/eski kayıt verisi ve restart dayanıklılığı.
- Reklam, gelir modeli, güvenlik/gizlilik ve mağaza stratejisi.
- Test kapsamı, performans ve optimizasyon.

PDF'in PR #7 özel kontrol listesi; PR #5/#6 değişikliklerinin korunması, PR #7 düzeltmelerinin doğruluğu, Game Over donma/çökme, yeni oyun/retry, mod doğrulaması, bozuk kayıtlar, eski oturumdan gelen gecikmiş async işlemler, Android lifecycle/ses, Canvas performansı, klasik/modern tema tutarlılığı, APK imzalama, GitHub Actions secrets ve CI kanıtlarının sınırlarını kapsar.

## Test ve CI kanıtları — tarihsel, güncel değil

2026-11-29 kaynak sohbetinde 165 otomatik testin geçtiği; TypeScript/ESLint ve üretim derlemesinin başarılı olduğu; Android debug APK'nın oluşturulup imzasının doğrulandığı raporlandı. Ancak:
- Bu sonuçlar gerçek cihaz UX testinin yapıldığını kanıtlamaz.
- CI bütünüyle başarılı değildi: `cross-spawn` için kritik, `glob` için orta seviyeli bağımlılık açığı nedeniyle güvenlik denetimi başarısız olarak raporlandı.
- Kullanıcının aynı sohbetteki son bildirimi Modern tema sorunlarının ve Game Over ekranı donmasının devam ettiği; son kullanıcı deneyimi testinin yapılmadığı yönündeydi.
- Bu bulgular 2026-11-29 tarihli kaynak raporudur; güncel GitHub branch/CI sonucu değildir.

## Öncelikli teknik riskler

- **Game Over / restart:** Eski oyun oturumundan kalan timer, listener veya async callback yeni oturumu etkileyebilir. Oturum kimliği/generation kontrolü, iptal/cleanup ve hızlı tekrar başlatma testleri gerekir.
- **Mod state:** Menü, yeni oyun, devam etme ve restart yollarında modun tek güvenilir kaynaktan korunması gerekir.
- **Kayıt dayanıklılığı:** JSON şeması, eksik alanlar, yanlış tipler ve bozuk/eski kayıtlar doğrulanmalı; sessiz sıfırlama yerine kullanıcıya anlaşılır geri bildirim verilmelidir.
- **Android lifecycle/ses:** Uygulama arka plana geçerken ses, timer ve oyun state'i doğru yönetilmelidir.
- **Canvas/performance:** FPS, bellek, pil tüketimi ve çizim maliyeti gerçek cihazda ölçülmelidir.
- **Labirent/BFS:** Üretilen haritalarda erişilebilirlik otomatik ve görsel olarak doğrulanmalıdır.
- **Güvenlik:** `cross-spawn` ve `glob` bağımlılık açıkları tarihsel denetimde raporlanmıştır; güncel sürümler ve lockfile yeniden taranmalıdır.
- **Android imzalama:** Keystore ve GitHub Actions secrets doğru ayrılmalı; secret'lar repoya girmemelidir.
- **UX:** safe-area skor konumu, 5 saniyelik ipucu barı, özel yem yön göstergesi ve Modern tema tutarlılığı gerçek cihazda test edilmelidir.

## Önceliklendirme yaklaşımı

Kaynak PDF, işleri şu sırada ayırır:
- P0: Çökme, veri kaybı, oyun akışını bozan hatalar ve güvenlik.
- P1: Stabilizasyon, teknik borç, test eksikleri, Android güvenilirliği ve performans.
- P2: Mevcut oynanış, görsel tasarım ve UX iyileştirmeleri.
- P3: Yeni modlar, haritalar, görevler ve ilerleme sistemleri.
- P4: Farklılaştırıcı mekanikler, kişiselleştirme ve uzun vadeli oyuncu bağlılığı.
- P5: Google Play hazırlığı, gelir modeli, mağaza sunumu ve büyüme.

## Açık işler

1. Güncel repo ve CI yeniden kontrol edilmeden 2026-11-29 test sonuçları güncel kabul edilmemeli.
2. Game Over donması ve hızlı restart yarış koşulları P0 olarak tekrar üretilmeli ve kapatılmalı.
3. Modern tema sorunu gerçek Android cihazlarında doğrulanmalı.
4. Safe-area skor, ipucu barı ve özel yem yön göstergesi UX testinden geçirilmeli.
5. Android arka plan/ön plan ses ve timer davranışı doğrulanmalı.
6. Kayıt şeması, mod state ve BFS erişilebilirliği için test matrisi tamamlanmalı.
7. Bağımlılık güvenlik taraması güncel lockfile üzerinde yeniden çalıştırılmalı.
8. PDF ve iki tema PNG'si Library'de mevcut; GitHub'a binary olarak aktarılmadıkları için medya taşıma işi açık kalır.
