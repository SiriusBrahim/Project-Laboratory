# Vortex Drift 313 — Mevcut Durum

**Aşama:** Oyun tasarım dokümanı ve görsel konsept geliştirme. Çalışan oyun, kaynak kodu, Android build veya oynanabilir prototip bu arşivde doğrulanmadı.

## Ana oyun tasarım sohbeti (2026-05-23)
- 2D Android arcade / endless-flow oyunu olarak tarif edilmiştir.
- Temel vaat: güvenli sürüşten çok kontrollü risk alarak flow state oluşturmak.
- Ana döngü: run başlat → risk al → near miss → combo → hız/müzik/VFX yoğunluğu artışı → zincir bozulursa run biter.
- Faz/renk değişimi, ritim penceresi, enerji ve ileride Flow Director gibi sistemler tasarım katmanlarıdır.
- Ana menü için RUN BAŞLAT, GARAJ, LEADERBOARD, GÖREVLER, MAĞAZA ve AYARLAR başlıkları önerilmiştir.

## Ek araç konsepti sohbeti (2026-09-18)
Kullanıcı bir oyun için **üstten görünüşlü fütüristik motosiklet** tasarlanmasını istedi. Bu kaynak, Vortex Drift araç tasarımı için fikir girdisi olarak indekslenmiştir.
- Ekli 147764.jpg dosyası dışa aktarım kaydında 1080×2316 JPEG olarak listelenir.
- Görselin içeriği bu arşiv güncellemesinde incelenmedi.
- Motosikletin silueti, renkleri, malzemesi, motor/tekerlek düzeni, animasyonu, hitbox ölçüsü veya oyuna eklenip eklenmediği doğrulanmış değildir.

## Teknoloji ve uygulama durumu
Godot 4 + GDScript, Android portrait, 60 FPS, Android 8+, tek parmak/swipe/tap ve leaderboard entegrasyonları kaynakta önerilen seçeneklerdir; uygulanmış teknoloji veya test sonucu olarak kabul edilmemelidir. Menüde 3D hissi veren neon otoyol görseli, 3D oynanış kararı anlamına gelmez.

## Açık işler
- Güncel repo, build ve taslak PDF'leri karşılaştırılmalı.
- Core loop ve kontrol hissi oynanabilir prototiple doğrulanmalı.
- Motosiklet konsepti erişilebilir olduğunda incelenmeli; üstten görünüşte okunabilir siluet, yön, ölçek ve çarpışma alanı belirlenmeli.
- Araç görseli ile oyun içi kamera, hız, engel ölçeği ve hitbox arasında tutarlılık kurulmalı.
- Near-miss, combo, faz/renk ve zorluk eğrisi sayısallaştırılmalı.
- Menü akışı, kayıt, performans ve leaderboard kararları test edilmeli.

## Kanıt sınırı
İki kaynak sohbetin kapsamı farklıdır: Mayıs sohbeti oyun tasarımı/menü planını, Eylül sohbeti ise üstten görünüşlü motosiklet tasarımı talebini içerir. Eylül ek görseli burada görsel olarak incelenmedi; bu nedenle görünüş ayrıntıları hakkında çıkarım yapılmamıştır.
