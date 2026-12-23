# Ayrıntılı Kaynak Sentezi — Vortex Drift 313

## Kaynak künyesi
- Tarih: 2026-05-23
- conversation_id: 6a11852d-2920-83eb-814f-92e4b2f6e30b
- Mesaj sayısı: 9

## Ürün hedefi ve kronoloji
Kullanıcı taslak dosyalarının analiz edilmesini ve yalnızca yapım planı hazırlanmasını istedi. Oyun, kaçmaktan çok tehlikeye yaklaşarak flow state üretmek olarak tanımlandı. Sonraki istekler tamamlanmış oyunun menüsünün görsel planı ve ardından yazılı menü tasarımıydı. Ana menüde RUN BAŞLAT, GARAJ, LEADERBOARD, GÖREVLER, MAĞAZA ve AYARLAR; Vortex Score, global rank, combo rekoru ve günlük etkinlik alanı önerildi.

## Kaynak sentezi
## Oyun kimliği
Vortex Drift: 313, 2D neon-action / endless flow / hafif roguelite yönündedir. Ana vaadi riskli sürüş kararlarıyla flow state üretmektir. Güvenli oyun düşük skor üretirken near miss ve doğru faz kararları combo, hız, müzik ve görsel yoğunluğu artırır.

## Oynanış sistemleri
- Tek parmakla şerit değiştirme / swipe / tap.
- Near-miss algılama ve zincirleme combo.
- Faz/renk değişimi; doğru renkten geçiş ve yanlış renkle çarpışma riski.
- Müzik BPM'iyle ilişkili ritim pencereleri ve sweet spot ödülü.
- Enerji toplama/kaybetme, hız eğrisi ve engel paternleri.
- İleride biome varyasyonu ve Flow Director.

## Teknoloji önerisi
Godot 4 + GDScript; Android portrait; 60 FPS; local save; leaderboard için Google Play Games/Firebase seçenekleri önerildi. Bunlar öneridir, doğrulanmış uygulama durumu değildir.

## Menü
RUN BAŞLAT, GARAJ, LEADERBOARD, GÖREVLER, MAĞAZA, AYARLAR. Alt bilgi: VORTEX SCORE, GLOBAL RANK, COMBO RECORD ve günlük etkinlik. Arka plan: ileri akan neon otoyol, şehir silüeti, yağmur, BPM ile titreşen yol çizgileri; cyan/mor/kırmızı neon ve glitch UI.

## Sınırlar
Menünün 3D hissi oyunun 3D olduğu anlamına gelmez. Bu sohbet yalnızca plan ve menü tasarımıdır; kod üretimi talep edilmemiştir. Başka Vortex belgelerindeki puan harcama/garaj ekonomisi bu sohbetten ayrı doğrulanmalıdır.

## Kararlar
- Oyun tasarımı 2D Android arcade olarak tarif edildi; menüde 3D hisli neon otoyol atmosferi istenmesi tam 3D oynanış kararı değildir.
- Godot 4 + GDScript, Android 8+, dikey portrait, 60 FPS ve tek parmak/swipe/tap önerildi; uygulanmış karar olarak doğrulanmadı.
- Core loop: run → risk al → near miss → combo → hız/müzik/VFX artışı → zincir bozulursa run biter.
- Faz/renk sistemi, ritim penceresi, enerji, combo ve ileride Flow Director derinlik katmanlarıdır.

## Açık işler
1. Taslak PDF'leri ve güncel Android repo/build'i karşılaştır.
2. Core loop ve input hissi için oynanabilir prototipi doğrula.
3. Near-miss mesafesi, combo, faz değişimi ve zorluk eğrisi için sayısal tasarım çıkar.
4. Menü bilgi mimarisi ve navigasyon akışını kesinleştir.
5. Android performansı, ekran oranları, local save ve leaderboard kararlarını test et.
6. Diğer Vortex belgelerindeki skor-ekonomi mekaniklerini ayrı kaynak ve sürüm olarak eşleştir.

## Kaynak sınırı
Bu belge, ChatGPT dışa aktarımındaki metin mesajlarının sentezidir; ham transkript veya uygulama kaynak kodu değildir. Ekli dosyaların ikili içeriği JSON metninde tam olarak bulunmayabilir.
