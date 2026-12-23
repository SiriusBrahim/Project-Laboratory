# Pixelfang: Snake Maze — Sonraki Adımlar

## P0 — Game Over donmasının kök nedenini bul
1. Kullanıcının kullandığı Android cihaz/OS ve güncel APK commit'ini sabitle.
2. Game Over geçişinde main-thread frame time, JS event loop, kayıt/istatistik işlemleri ve Canvas yaşam döngüsünü ölç.
3. Donmayı tekrarlayan adımları kaydet; logcat ve performans trace al.
4. Kök neden kanıtlanmadan rastgele refaktör yapma; düzeltme sonrası aynı senaryoyu cihazda tekrarla.

## P0 — Modern tema
1. Kariyer ve Başarımlar ekranlarını modern tema tasarım sistemiyle uyumlu hâle getir.
2. Modern temada yılanın piksel tabanlı çizimini kaldırıp pürüzsüz çizim uygula.
3. Klasik temanın retro görünümünü koru.
4. Tüm ekranlarda tema geçişi ve tutarlılığı için görsel regresyon testi yap.

## P1 — Teknik kalite ve güvenilirlik
1. Güncel branch/commit'i doğrula.
2. cross-spawn ve glob güvenlik bulgularının halen mevcut olup olmadığını güncel lockfile üzerinden denetle.
3. Otomatik test, TypeScript/ESLint, üretim derlemesi, Android build ve dependency audit sonuçlarını yeniden çalıştır.
4. Kayıt v2, eski kayıt uyumluluğu, save/load ve uygulama arka plana geçiş senaryolarını test et.
5. Uzun oyun oturumlarında performans/bellek ölçümü yap.

## P1 — Cihaz test matrisi
Özel yem görünme sıklıkları ve süre sayaçları; Buz/Zehir hız etkileri; Hayalet kuyruk geçişi; Gizem'in dört etki seçimi; Bonus eşiği; farklı ekran oranları; safe-area; pause/resume ve ses yaşam döngüsü test edilmelidir.

## P2 — Son kullanıcı deneyimi
Kullanıcı tarafından henüz yapılmadı. Öğretici, oyun içi açıklamalar, zorluk dengesi, kariyer/başarım tutarlılığı ve menü kullanılabilirliği kullanıcı testiyle değerlendirilmelidir.

Her P0/P1 işi için commit, otomatik test sonucu ve gerçek Android cihaz doğrulaması kaydedilmeden tamamlandı işareti verilmemelidir.
