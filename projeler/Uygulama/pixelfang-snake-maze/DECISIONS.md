# PixelFang: Snake Maze — Kararlar

## Kullanıcı tarafından seçilen ürün yönü
- Android geliştirme ve Google Play yayın hedefi.
- Oyun adı/marka yönü: **PixelFang: Snake Maze**.
- Klasik ve Modern tema ayrımı korunacak; Modern temada retro piksel çizimi bulunmamalı, Klasik tema mevcut retro kimliğini korumalı.

## Yiyecek mekaniği — 29.11.2026
Kullanıcı tarafından önerilip ardından "Tamam bu şekilde günceller misin oyunu" denilerek uygulanması istenen değerler:

| Tür | Puan | Boy | Özel etki | Ekranda kalma |
|---|---:|---:|---|---:|
| Normal | +1 | +1 | Standart | Süresiz |
| Altın | +5 | +2 | Standart | 8 sn |
| Buz | +1 | +1 | Hız %25 düşer / 5 sn | 9 sn |
| Zehir | -1 | -3 (min. 3) | Hız %20 artar / 4 sn; engel gibi davranır | 12 sn |
| Hayalet | +2 | +1 | Engel ve kuyruk geçişi / 5 sn | 7 sn |
| Gizem | Altın/Buz/Zehir/Hayalet etkisinin 2 katı | Seçilen etkinin 2 katı | Seçilen türe bağlı | 7 sn |
| Bonus | +10 | +1 | İkincil ekstra yem | 5 sn |

Ek doğma kuralları: normal özel yem 5–10 normal yem aralığında; Gizem 20 normal yem sayımında öncelikli; Bonus 50 puandan sonra her 10 normal yem sayımında bağımsız. Gizem ile normal özel yem aynı anda hak kazanırsa Gizem önceliklidir ve normal özel yem sayacı yeniden başlatılır.

## Kullanıcı tarafından doğrulanan açık sorunlar — 01.12.2026
- Modern tema sorunları devam ediyor.
- Game Over ekranında donma sorunu devam ediyor.
- Teknik kalite ve güvenilirlik testleri talep edildi.
- Son kullanıcı deneyimi yapılmadı.

## Asistan tarafından raporlanan, bağımsız doğrulama gerektirenler
- 19 test dosyası / 165 test geçti; TypeScript/ESLint ve üretim build'i başarılı; Android debug APK üretildi ve imza doğrulandı.
- Güvenlik denetimi bir kritik ve bir orta seviye bağımlılık açığı nedeniyle başarısız; `cross-spawn` ve `glob` işaretlendi.
- Bu raporlar sohbet kaydıdır. Güncel CI çıktısı, bağımlılık ağacı ve cihaz davranışı yeniden doğrulanmadan sorun kapatma kanıtı sayılmaz.

## Karar olmayan öneriler
Sohbetlerdeki asistan tasarım ve mimari önerileri, kullanıcı açıkça onaylamadıkça ürün kararı değildir.
