# Fiziksel Tetris / Pentomino + Soma Küpü — Mevcut Durum

**Aşama:** Konsept ve geometrik uygulanabilirlik araştırması. Fiziksel prototip, CAD/STL, üretim veya oynanış testi doğrulanmadı.

## Projenin üç ayrı tasarım kolu
1. **Fiziksel Tetris:** Düşen çok hücreli parçaların fiziksel zeminde yerleştirilmesi ve tamamlanan satırların temizlenmesi fikri. Temel mühendislik sorunu, çok hücreli bir parçanın yalnızca satıra denk gelen bölümünün diğer bölümden fiziksel olarak ayrılmasıdır.
2. **Soma Küpü:** Daha düşük mekanik karmaşıklığa sahip statik geometrik bulmaca alternatifi. Klasik sette 7 parça, toplam 27 birim küp ve 3×3×3 hedef bulunur.
3. **Pentomino + Soma:** Kullanıcının daha sonra ortaya koyduğu iki sistemi birleştirme ve küp/alternatif şekiller için görev kartları geliştirme fikri. Bu fikir henüz matematiksel veya fiziksel olarak doğrulanmış değildir.

## Geometri ve ölçü sınırları
| Sistem | Parça yapısı | Toplam |
|---|---|---:|
| Klasik Soma Küpü | 1 üçlü + 6 dörtlü parça | 27 birim küp |
| Klasik Pentomino | 12 parça × 5 kare | 60 birim kare |

27 birim küp ile 60 birim kare farklı boyut ve geometri sistemleridir. Aynı fiziksel set içinde kullanılmaları için ortak birim, kalınlık, 2B/3B dönüşüm, bağlantı ve hedef hacim tanımlanmalıdır. “Pentomino parçalarından küp oluşturma” hedefinin hangi parçalarla ve hangi hacimde çözüleceği henüz belli değildir.

## Kullanıcı kaynaklı fikirler
- Fiziksel Tetris fikri ve satır temizleme mekanizmasının pratikliğine ilişkin sorgulama.
- Soma Küpü'nün daha kolay üretilebilir bir alternatif olarak değerlendirilmesi.
- Pentomino ile Soma Küpü'nü birleştirme fikri.
- Küp oluşturma ve alternatif şekiller için görev kartları düşüncesi.
- Fiziksel üretilebilirlik ve düşük mekanik karmaşıklık arayışı.

## Asistan önerileri — kesinleşmiş karar değildir
Mıknatıslı modüler kareler, servo/panel, kamera-sensör algılama, LED illüzyonu, 19 parçalı set, 2×2×2 cm birim, PLA/ahşap/LEGO/EVA üretimi, AR tanıma ve oyun modları yalnızca alternatiflerdir. Kullanıcı bunlardan birini seçmiş veya üretime onay vermiş sayılmaz.

## Açık kritik kararlar
- Fiziksel Tetris kolu devam edecek mi, yoksa Soma/Pentomino bulmacası ana ürün mü olacak?
- Pentomino 2B kalacak mı, 3B birim küplere mi dönüştürülecek?
- Parçalar ortak ölçü ve kalınlık standardına nasıl uyacak?
- Birleştirme/bağlantı yöntemi ne olacak?
- İlk görev ve hedef şekil ne olacak?
- Oyuncu sayısı, hedef kitle ve kazanma koşulu ne olacak?

## Doğrulama sınırı
Kaynak arşivleri fikir ve önerileri korur; geometrik çözüm, fiziksel üretim, maliyet, dayanıklılık ve oynanabilirlik testi yapılmış değildir. Görev kartı çözülebilirliği matematiksel yerleşim testiyle doğrulanmadan kabul edilmemelidir.
