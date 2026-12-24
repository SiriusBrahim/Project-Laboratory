# İZ GAME — Sonraki Adımlar

1. Ana oyun döngüsünü, görünür duvar + duvarsız mini map + kısa yön kuyruğu ilkelerine göre yeniden tanımla.
2. Mini map davranışını kesinleştir: iz uzunluğu, silinme süresi, dönüşlerde kuyruk şekli, oyuncu oku ve ekran konumu.
3. IZ: Sıfır Noktası anlatı/mekanik önerilerinden hangilerinin bu çekirdeğe hizmet ettiğini seç; uyumsuz olanları çıkar.
4. 2.5D/raycast sunumun teknik prototipini planla; motor kararı verilmeden teknoloji seçimini kesinleştirme.
5. Tam oyun tasarım belgesinde bölüm yapısı, bulmaca çeşitleri, düşman/tehdit, ilerleme, erişilebilirlik, mobil kontroller, ses ve gelir modelini tutarlılaştır.
6. Kodlamaya ancak kullanıcı tasarım kapsamını onayladıktan sonra geç.

## Tasarım doğrulama kapısı

7. Tek ekranlık gri-kutu prototipte görünür duvar, duvarsız mini map, oyuncu yön oku ve sınırlı iz kuyruğunu birlikte doğrula.
8. İz uzunluğu/silinme süresini kullanıcı testiyle belirle; mini map'in oyuncuya çıkış veya duvar konumu sızdırmadığını test et.
9. Kullanıcı onayı olmadan asistanın önerdiği Düzelticiler, yankı kopyaları, hafıza enerjisi ve finalleri kesin tasarım kararı olarak uygulama.

## 2026-12-24 kaynak denetimi — tasarım kilidi

1. İlk tasarım prototipinin kabul ölçütlerini yalnızca kullanıcının son düzeltmesine göre yaz: ana sahnede duvarlar görünür; mini map'te duvarlar ve labirent şekli görünmez; oyuncu oku ve kısa, geçici iz kuyruğu görünür.
2. Dışa aktarımda içeriği bulunmayan ilk konsept ekini erişilmiş gibi kullanma; dosya ayrıca temin edilirse ayrı kaynak olarak indeksle.
3. Anlatı ve mekanik önerilerini (Düzelticiler, yankı kopyaları, hafıza enerjisi, finaller) çekirdek labirent prototipinden ayrı tut; kullanıcı onayı olmadan tasarım kararı yapma.
