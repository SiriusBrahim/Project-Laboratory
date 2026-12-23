# Vortex Drift 313 — Sonraki Adımlar

## 1. Kaynak ve proje dosyalarını birleştir
- 2026-05-23 oyun tasarımı/menü sohbetini ana oyun planı olarak tut.
- 2026-09-18 üstten görünüşlü motosiklet talebini ayrı araç-konsept girdisi olarak koru.
- Diğer Vortex belgelerindeki skor/ekonomi ve araç sistemlerini tarih ve kaynaklarına göre eşleştir; farklı sürümleri tek tasarım gibi birleştirme.

## 2. Motosiklet konseptini doğrula
- 147764.jpg ekine erişildiğinde görseli gerçekten incele; yalnızca dosya adı ve çözünürlükten görünüş çıkarma.
- Üstten görünüşte aracın ileri yönünü, siluetini, gövde genişliğini ve ekran ölçeğini tanımla.
- Oyun kamerası ve engel boyutlarıyla uyumlu görsel ölçüler belirle.
- Görsel tasarım, animasyon kareleri ve çarpışma hitbox'ını ayrı varlıklar olarak tanımla.
- Neon renk paletiyle uyum önerisini kullanıcı onayına sun; renk ve malzeme kararlarını varsayma.

## 3. Oynanabilir çekirdek prototipi doğrula
- Run → risk → near miss → combo → hız/müzik/VFX artışı → run sonu döngüsünü prototiple.
- Tek parmak/swipe/tap kontrol seçeneklerini cihazda karşılaştır.
- Near-miss mesafesi, combo penceresi, faz/renk geçişi, enerji ve zorluk eğrisini sayısallaştır.
- 60 FPS hedefini gerçek Android cihazlarda ölç; Godot 4 önerisini mevcut repo/build ile doğrula.

## 4. Menü ve meta sistemler
RUN BAŞLAT, GARAJ, LEADERBOARD, GÖREVLER, MAĞAZA ve AYARLAR ekranlarının bilgi mimarisini ve navigasyonunu kesinleştir. Local save, leaderboard sağlayıcısı, görev yenileme ve mağaza ekonomisini kullanıcı kararıyla tanımla.

## 5. Kabul ve test ölçütleri
- Motosiklet farklı ekran oranlarında üstten görünüşte okunabilir.
- Görsel gövde ile hitbox arasında adil ve tutarlı ilişki var.
- Araç animasyonu, kamera ve hız efektleri oynanışı belirsizleştirmiyor.
- Near-miss ve combo tetiklemeleri tekrarlanabilir testlerle doğrulanıyor.
- Performans, kayıt ve leaderboard davranışları gerçek cihaz/build üzerinde test ediliyor.

## Çalışma sınırı
Kaynaklarda kod, build veya oynanabilir prototip kanıtı yoktur. Tasarım dokümanındaki öneriler uygulanmış özellik olarak sunulmamalıdır.
