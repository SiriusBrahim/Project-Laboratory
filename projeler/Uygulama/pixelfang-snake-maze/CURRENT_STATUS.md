# Pixelfang: Snake Maze — Güncel Durum

## Son kaynak sohbetlerde bildirilen durum
- Android proje klasörü, ayrı Android CI ve Pixelfang marka/ikon/splash varlıklarının depoda bulunduğu önceki teknik incelemede raporlandı.
- Kayıt v2, BFS düzeltmesi ve reducer yan etkilerinin giderilmesi gibi teknik ilerlemeler raporlandı.
- 2026-11-29'da özel yem sistemi için kod değişiklikleri ve otomatik doğrulama başarıları bildirildi.
- Kullanıcı cihazında Game Over donma sorununun devam ettiğini bildirdi.
- Modern tema sorunları devam ediyor.
- Son kullanıcı deneyimi/UX değerlendirmesi yapılmadı.
- Kullanıcı, işaretlediği bazı sorunların cihaz testinde bulunmadığını; işaretlemediği sorunların ise devam ettiğini belirtti.

## Özel yem sistemi — kaynakta bildirilen hedef/uygulama
| Yem | Puan / boy | Yenince etki | Haritada kalma |
|---|---|---|---|
| Normal | +1 / +1 | Standart | Süresiz |
| Altın | +5 / +2 | Standart | 8 sn |
| Buz | +1 / +1 | %25 yavaşlama, 5 sn | 9 sn |
| Zehir | -1 / -3 (min. 3 boy) | %20 hızlanma, 4 sn | 12 sn |
| Hayalet | +2 / +1 | Kuyruk geçişi, 5 sn | 7 sn |
| Gizem | Seçilen özel etkinin iki katı | Seçilen etkinin süresi | 7 sn |
| Bonus | +10 / +1 | Ek puan | 50 puandan sonra her 10 normal yem sayımında, 5 sn |

Özel yemlerin sayaçları ve otomatik test sonuçları sohbet içinde raporlanmıştır; güncel kod üzerinde bu arşiv turunda yeniden çalıştırılmamıştır.

## Açık sorunlar
1. Modern tema: Kariyer/Başarımlar ekranları ve yılan çizimi modern tasarım diline tam taşınmamış.
2. Game Over: Kullanıcı cihazında donma devam ediyor.
3. Teknik kalite/güvenilirlik: Bağımlılık güvenlik denetiminde cross-spawn ve glob uyarıları/CI başarısızlığı raporlandı; güncel durum yeniden doğrulanmalı.
4. Android cihaz testleri: Özel yem sayaçları, süreli etkiler ve ekran oranları için test matrisi tamamlanmalı.
5. Son kullanıcı deneyimi: Kullanıcı tarafından henüz yapılmadığı belirtildi.

CI/test sonuçları tarihsel raporlardır; güncel branch üzerinde bugün de geçtikleri anlamına gelmez.
