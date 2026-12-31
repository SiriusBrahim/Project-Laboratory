# PixelFang: Snake Maze — Ayrıntılı Kaynak Sentezi

## Kaynak kapsamı
- Gemini + ChatGPT toplamı: 9 sohbet / 195 mesaj (kaynak referans belgesindeki envanter).
- Doğrudan ChatGPT sohbetleri: 09.11.2026 "Oyun İnceleme Raporu" ve 29.11.2026 "Pixelfang geliştirme ve Android test kontrolü (10)".
- ChatGPT kaynak kimlikleri ve mesaj sayıları: `chatgpt-export-source-index.md`.
- Ham sohbet metinleri GitHub'a kopyalanmamıştır.

## 29.11.2026 — Kullanıcı tarafından tanımlanan yiyecek sistemi

Kullanıcı, yedi yiyecek türünün puan, boy, hız/özel etki, haritada kalma süresi ve görünme olasılığını tarif etti. Kullanıcının sonrasında "Tamam bu şekilde günceller misin oyunu" demesiyle sistemin uygulanması istendi.

| Tür | Puan | Boy | Etki | Haritada kalma |
|---|---:|---:|---|---:|
| Normal | +1 | +1 | Standart | Süresiz |
| Altın | +5 | +2 | Standart | 8 sn |
| Buz | +1 | +1 | Hız %25 azalır, 5 sn | 9 sn |
| Zehir | -1 | -3, minimum 3 | Hız %20 artar, 4 sn; engel gibi davranır | 12 sn |
| Hayalet | +2 | +1 | Engel ve kuyruk geçişi, 5 sn | 7 sn |
| Gizem | Altın/Buz/Zehir/Hayalet türlerinden birinin 2× etkisi | Seçilen etkinin 2× boy etkisi | Seçilen türe bağlı | 7 sn |
| Bonus | +10 | +1 | İkincil ekstra yem | 5 sn |

Kullanıcının görünme olasılıkları: Altın %18, Buz %15, Zehir %15, Hayalet %12, Gizem %10; Bonus 50 puandan sonra her 10 normal yem sayımında. Normal yem sabit ana yemdir. Sonraki asistan yanıtında oranlardan ziyade normal yem sayacına bağlı doğma aralıkları tanımlanmış ve kullanıcı bunu onaylamıştır; bu nedenle oran tablosu ile sayaç kuralları birbirine karıştırılmamalı, gerçek kod davranışı ayrıca kontrol edilmelidir.

## Doğma kuralları — kullanıcı onayı
- Normal özel yemler 5–10 normal yem aralığında çıkar.
- Gizem her 20 normal yem sayımında öncelik kazanır.
- Bonus, 50 puandan sonra her 10 normal yem sayımında bağımsız olarak çıkar.
- Gizem ve normal özel yem aynı anda doğmaya hak kazanırsa Gizem önce çıkar ve normal özel yem sayacı yeniden başlar.

## 01.12.2026 — Test ve açık sorunlar
Kullanıcı Modern tema sorunlarının ve Game Over ekranında donmanın devam ettiğini bildirdi. Teknik kalite ve güvenilirlik testleri istedi; son kullanıcı deneyimi yapılmadığını belirtti.

Önceki asistan mesajı 19 test dosyası / 165 test, TypeScript/ESLint, production build, Android debug APK ve imza doğrulamasının başarılı olduğunu; güvenlik denetiminin `cross-spawn` ve `glob` bağımlılıklarında bir kritik ve bir orta seviye bulgu nedeniyle başarısız olduğunu raporladı. Bu iddialar bu sentezde sohbet kaynaklı rapor olarak tutulur; CI run ve loglar yeniden incelenmeden bağımsız doğrulanmış sayılmaz.

## Kanıt sınırları
- Build/CI başarısı Modern tema ve Game Over davranışlarının çözüldüğünü kanıtlamaz.
- Kullanıcı bu iki sorunun sürdüğünü açıkça bildirdi; açık hata olarak kalırlar.
- Son kullanıcı UX testi yapılmadı.
- Güncel bağımlılık advisory durumu, gerçek CI sonucu, cihaz logları ve APK davranışı bu kaynak karşılaştırma turunda doğrulanmadı.
