# Pixelfang: Snake Maze — Kararlar ve Tasarım İlkeleri

## Kullanıcı tarafından belirlenen özel yem değerleri
- Normal: +1 puan, +1 boy; süresiz.
- Altın: +5 puan, +2 boy; 8 saniye ekranda.
- Buz: +1 puan, +1 boy; 5 saniye %25 yavaşlama; 9 saniye ekranda.
- Zehir: -1 puan, -3 boy (minimum uzunluk 3); 4 saniye %20 hızlanma; 12 saniye ekranda.
- Hayalet: +2 puan, +1 boy; 5 saniye kuyruk geçişi; 7 saniye ekranda.
- Gizem: Altın, Buz, Zehir veya Hayalet etkilerinden birini seçer; puan/boy etkisini iki kat uygular; 7 saniye ekranda.
- Bonus: +10 puan, +1 boy; 50 puandan sonra her 10 normal yem sayımında bağımsız ikincil yem; 5 saniye ekranda.

## Görünme sıklığı yaklaşımı
- Özel yem çıkış aralığı ile özel yem türünün seçilmesi ayrı mekaniklerdir.
- Normal özel yem türleri 5–10 normal yem aralığında ağırlıklı seçimle çıkar.
- Gizem, her 20 normal yem döngüsünde öncelikli çıkış hakkına sahiptir.
- Bonus, 50 puandan sonra her 10 normal yem sayımında bağımsızdır.
- Gizem ile başka özel yem aynı anda çıkmaya hak kazanırsa Gizem önceliklidir.

## Test ve durum ilkeleri
- Kullanıcının cihazında doğruladığı sorunlar ile asistanın otomatik test raporları ayrı kaydedilmelidir.
- Kullanıcı Game Over donmasının ve modern tema sorunlarının devam ettiğini bildirmiştir; bunlar kapalı sayılmamalıdır.
- Son kullanıcı deneyimi henüz yapılmamıştır.
- CI/test başarısı, gerçek cihazda hatasız çalışma kanıtı değildir.
