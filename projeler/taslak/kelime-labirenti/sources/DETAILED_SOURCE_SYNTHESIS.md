# Kelime Labirenti — Ayrıntılı Kaynak Sentezi

## Kaynak kapsamı

- 1 Gemini konuşmasının 09.04.2026 tarihli 3 turu.
- Kaynak kimliği: `https://gemini.google.com/app/c2769a1be369d57a`.
- Tam konuşma kaynak ZIP'teki `2026-03-19_oyuncu-lades-oyun.md` dosyasındadır; ham transkript GitHub'a kopyalanmamıştır.
- Bu proje klasöründe ham transkript kopyası yoktur; `gemini-source-segment-index.md` ilgili mesajları tarih aralığıyla gösterir.

## Kullanıcının geliştirdiği fikir

1. Dekalog afişini gördükten sonra kelime ve kare doldurma oyunu yapılıp yapılamayacağını sordu.
2. Tetris gibi yukarıdan harf düşürme fikrinin rastgelelik ve kelime kontrolü nedeniyle zor olabileceğini belirtti.
3. Bunun yerine ipuçlarıyla çözülen kelimelerin 2D grid kareleri üzerinde bir yol oluşturmasını önerdi. Yeni kelime, önceki kelimenin ilk/son harfine veya önceki kelimenin başka bir harfine bağlanarak yeni dal oluşturabilir. Soru sayısı arttıkça zorluk seviyesi yükselebilir.

## Asistan önerileri — karar değildir

Gemini; Tetris benzeri harf düşürme, hedefli sütuna bırakma, kelime paketi, oyuncunun grid üzerindeki harfleri çizerek seçmesi, yanlış cevapta yolun kapanması ve farklı görsel/teknik yaklaşımlar önerdi. Kullanıcı bu önerilerden birini kesinleştirmedi.

## Ayrı proje olmasının nedeni

Bu oyun, Mobil Lades'in iki oyunculu tuzak/unutkanlık mekanizmasından bağımsız bir kelime çözme ve prosedürel grid yolu fikridir. Aynı kaynak sohbetinde bulunması ürün sınırını birleştirmez.

## Açık kalanlar

Kelime giriş yöntemi, kelime havuzu, ipucu üretimi, grid/dallanma algoritması, yanlış cevap kuralları, puanlama, zorluk eğrisi, platform ve nihai oyun adı belirlenmemiştir.
