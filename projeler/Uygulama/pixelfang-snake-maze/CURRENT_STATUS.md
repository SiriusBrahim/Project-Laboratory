# PixelFang: Snake Maze — Mevcut Durum

**Son kaynak karşılaştırması:** 29.12.2026  
**Doğrudan kaynak kapsamı:** 7 Gemini + 2 ChatGPT sohbeti / 9 sohbet, 195 mesaj (kaynak referansına göre).

## Ürün ve platform

- Android sürümü, Google Play hazırlığı ve PixelFang: Snake Maze markası kullanıcı tarafından seçildi.
- Web oyunu ve Android oyunu aynı oyun ailesinin geliştirme geçmişi olarak belgelenir; Android yayın hedefi ayrı belirtilmiştir.
- CineBabylonTower bağlantısı içeren 26.11 tarihli denetim istemi PixelFang'ı hedefler; CineBabylonTower ayrı 3D prototip olarak kalır.

## Son kullanıcı tarafından onaylanan yiyecek sistemi

| Tür | Puan | Boy | Yenince etkinin süresi | Haritada kalma |
|---|---:|---:|---|---:|
| Normal | +1 | +1 | Yok | Süresiz |
| Altın | +5 | +2 | Yok | 8 sn |
| Buz | +1 | +1 | Hız %25 azalır, 5 sn | 9 sn |
| Zehir | -1 | -3 (minimum boy 3) | Hız %20 artar, 4 sn; engel gibi davranır | 12 sn |
| Hayalet | +2 | +1 | Engel ve kuyruk geçişi, 5 sn | 7 sn |
| Gizem | Seçilen Altın/Buz/Zehir/Hayalet etkisinin 2 katı | Seçilen etkinin 2 katı | Seçilen etkiye bağlı | 7 sn |
| Bonus | +10 | +1 | İkincil ekstra yem | 5 sn |

### Onaylanan doğma kuralları

- Normal özel yemlerin doğma aralığı 5–10 normal yem.
- Gizem, her 20 normal yem sayımında öncelik kazanır.
- Bonus, 50 puandan sonra her 10 normal yem sayımında bağımsız olarak doğar.
- Gizem ve normal özel yem aynı anda hak kazanırsa Gizem önceliklidir; normal özel yem sayacı yeniden başlatılır.
- Haritada kalma süresi ile yenildikten sonra uygulanan etki süresi ayrı sayaçlardır.

## Son test / kalite durumu — 01.12.2026 kaynaklı

Kullanıcının son geri bildirimi:
- Modern tema sorunları devam ediyor.
- Game Over ekranında donma sorunu devam ediyor.
- Teknik kalite ve güvenilirlik testleri talep edildi.
- Son kullanıcı deneyimi (UX) henüz yapılmadı.

Önceki asistan mesajında 19 test dosyası / 165 test, TypeScript-ESLint ve üretim derlemesi, Android debug APK ve imza doğrulaması başarılı olarak raporlandı. Aynı mesajda güvenlik denetiminin bir kritik ve bir orta seviyeli bağımlılık açığı nedeniyle başarısız olduğu, `cross-spawn` ve `glob` paketlerinin işaretlendiği söylendi. Bunlar sohbet içinde raporlanmış sonuçlardır; bu arşiv turunda CI run ve loglar yeniden açılıp bağımsız doğrulanmadı.

**Önemli:** Önceki test raporları Game Over donmasını veya modern tema kusurlarını kapatmaz. Kullanıcının sonraki cihaz geri bildirimi bu iki sorunun sürdüğünü açıkça doğrular. Son kullanıcı UX testi yapılmış değildir.

## Açık işler

1. Modern temayı tüm ilgili ekranlarda ve yılan çiziminde tutarlı hâle getir; klasik temayı bozmadan cihazda doğrula.
2. Game Over donmasının kök nedenini log/thread/lifecycle kanıtlarıyla tespit et; yalnızca build başarısını çözüm kabul etme.
3. Teknik kalite ve güvenilirlik testlerini yeniden çalıştır; güvenlik taramasındaki bağımlılık bulgularını sürüm ve lockfile üzerinden doğrula.
4. Son kullanıcı UX testi henüz yapılmadı; teknik testlerden ayrı planlanmalı.
5. Gerçek cihaz testleriyle yiyecek doğma, etki ve despawn sayaçlarını doğrula.

## Kanıt sınırı

Sohbet içindeki test ve kod güncelleme iddiaları, güncel repo/CI logu veya cihaz testiyle eşleştirilmedikçe bağımsız doğrulanmış kabul edilmez. Son kullanıcı tarafından bildirilen devam eden sorunlar açık kalır.
