# PixelFang: Snake Maze — Sonraki Adımlar

## Öncelik 1 — Kullanıcı tarafından doğrulanan açık hatalar
1. Modern tema kusurlarını ekran bazında yeniden üret; yılan çizimi, Kariyer ve Başarımlar dahil bütün ekranları kontrol et. Klasik temanın retro görünümünü koru.
2. Game Over donmasını yeniden üret ve kök neden analizi yap. Ana thread blokajı, WebView/renderer, lifecycle, oyun döngüsü ve state geçişleri log/trace ile ayrıştırılmalı.
3. Düzeltmeleri gerçek Android cihazda doğrula; yalnızca CI/build başarısı yeterli değildir.

## Öncelik 2 — Teknik kalite ve güvenilirlik
- Test suite kapsamını ve testlerin gerçekten hangi davranışları doğruladığını incele.
- Game Over, pause/resume, background/foreground, ekran dönüşü, uzun oyun oturumu ve hızlı tekrar başlatma senaryolarını test et.
- 29.11 tarihli konuşmada raporlanan `cross-spawn` ve `glob` güvenlik bulgularını güncel lockfile ve advisory verisiyle kontrol et; uyumluluk testi olmadan körlemesine yükseltme yapma.
- CI run bağlantıları ve logları sakla; test sayısını tek başına kalite kanıtı olarak kullanma.

## Öncelik 3 — Oynanış doğrulaması
- Normal özel yem doğma aralığı 5–10 normal yem.
- Gizem 20 normal yem döngüsünde öncelikli.
- Bonus 50 puan sonrası her 10 normal yem sayımında bağımsız.
- Yiyeceklerin ekranda kalma süresi ile yenildikten sonraki etki süresi ayrı.
- Buz/Zehir geçici hız etkilerinin üst üste binme ve süre bitişi davranışını doğrula.
- Zehir minimum uzunluğu 3'ün altına indirmemeli.
- Hayaletin 5 saniyelik kuyruk geçişi sırasında kendi üzerine binme/çarpışma kenar durumlarını test et.
- Gizem'in dört etkiyi iki kat uygulamasını test et.

## Öncelik 4 — Son kullanıcı deneyimi
- UX testi henüz yapılmadı. Teknik kalite testleri tamamlandıktan sonra ayrı kullanıcı testi yürütülmeli.
- Kullanıcı testi yapılmadan UX tamamlandı işaretlenmemeli.

## Kabul ölçütleri
- Modern tema ve Game Over sorunları kullanıcı cihazında tekrar üretilemez ve regresyon testiyle korunur.
- Güvenlik bulguları güncel raporla kapatılmış veya gerekçeli olarak kabul edilmiş olmalı.
- Yiyecek mekanikleri otomatik ve cihaz testleriyle doğrulanmalı.
- Son kullanıcı UX sonucu ayrı raporlanmalı.
