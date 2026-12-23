# Ayrıntılı Kaynak Sentezi — Celebrity Score / Public Pulse

## Kaynak künyesi
- Tarih: 2026-10-11
- conversation_id: 6acbbb95-9b38-83eb-96d1-5cc33cb14d2e
- Mesaj sayısı: 8

## Ürün hedefi ve kronoloji
Kullanıcı Black Mirror/Nosedive esinli ünlü sevilirliği ve popülerliği puanlayan uygulama fikri sundu. Ayrıntılı ürün tarifinde skor boyutları, veri kaynakları, zaman ağırlığı, Nosedive mekanikleri, manipülasyon önlemleri, etik/hukuk ve üç fazlı yol haritası tanımlandı. Asistan, ağırlık toplamı ve tartışmalılık cezasındaki tutarsızlığı işaretleyip MVP'de tek genel puan yerine ayrı göstergeler önerdi.

## Kaynak sentezi
## Ürün vizyonu
Black Mirror Nosedive esinli, ancak tek bir insan değeri puanı üretmeyi reddeden; ünlülerin kamuoyu algısını çok boyutlu ve şeffaf ölçen platform. İlk aşama ünlüler; sonraki aşama Public Pulse ile gündem/topluluk analizine genişleme. Türkiye'den başlayıp küresel büyüme hedefi tarif edildi.

## Kullanıcı tarafından önerilen skor sistemi
Love / Sevilirlik %30; Popularity / Popülerlik %25; Respect / Saygınlık %20; Buzz / Gündem Etkisi %20; Polarization / Tartışmalılık gösterge/ceza; Momentum son 7/30 günlük değişim göstergesi. Dört ana ağırlığın toplamı %95; matematiksel tutarsızlık düzeltilmeden bileşik skor uygulanmamalı. Kategori normalizasyonu zorunlu.

## Veri kaynakları
Sosyal medya takipçi büyüme hızı ve etkileşim oranı; Google Trends; Wikipedia görüntülenmeleri; haber görünürlüğü ve NLP sentiment; Spotify/YouTube/box office; ödül/başarı kayıtları; topluluk 1–5 yıldız oyu ve “kişiyi ne kadar tanıyorsun?” sorusu. API, kullanım koşulları ve lisans ayrıca doğrulanmalı.

## İstatistiksel tasarım
Bileşenleri 0–100 normalize etme; sevilirlik için L=25(r̄−1); az oy sayısında Bayesian average/Wilson; zaman decay; confidence. Örnek zaman ağırlığı 7 gün %40, 30 gün %35, tarihsel %25; popülerlik için 30 gün, sevilirlik için 90 gün yarı ömür.

## Nosedive özellikleri
Canlı skor değişimi, volatilite, kullanıcı ağırlığı, rebound rozeti, haftalık yükselen/düşen listeleri, zaman makinesi ve topluluk içi yorum puanları.

## Şeffaflık ve kötüye kullanım
Her değişim için açıklama; genel formülün yayımlanması; bot/rate limit, hesap yaşı, brigading spike filtreleme, asgari oy eşiği ve yeni isimler için yükselen listesi. Negatif gündem popülerlikle karıştırılmamalı.

## Asistanın kritik revizyonu
Mevcut tarifte toplam ağırlık %95 ve Polarization'ın hem gösterge hem ceza olarak ele alınması çelişkili. Asistan MVP'de tek genel skor yerine Popülerlik, Sevilirlik, Tartışmalılık, momentum ve confidence ayrı gösterilsin; Saygınlık ve Buzz sonraki faza kalsın önerisini yaptı. Bu, kullanıcının nihai onayı değildir.

## Etik ve hukuki sınırlar
Skor kamuoyu algısı olarak etiketlenmeli; doğrulanmamış iddialar kaynak olmamalı. KVKK, kişilik hakları, hakaret/iftira, moderasyon, itiraz/düzeltme ve sponsorluk açıklaması tasarlanmalı. Kullanıcı tarifi 18 yaş altı ünlüleri skorlamama ve siyasetçileri ayrı tutma yaklaşımını içerir.

## MVP
Faz 1: 100 ünlü, Popülerlik/Sevilirlik/Tartışmalılık, confidence ve trend, haftalık güncelleme, metodoloji ekranı. Faz 2: sentiment, momentum, canlı bildirim, zaman makinesi, karşılaştırma. Faz 3: Public Pulse, gündem analizi, topluluk ve küresel genişleme.

## Kararlar
- Temel ilke: skor insanın değerini değil, belirli veri ve kullanıcı kitlesinin kamuoyu algısını ölçer.
- İlk ürün Celebrity Score; sonra Public Pulse ile gündem/topluluk genişlemesi. Türkiye başlangıç pazarı.
- Kullanıcı tarifindeki boyutlar: Love %30, Popularity %25, Respect %20, Buzz %20; Polarization gösterge/ceza, Momentum trend. Ağırlık toplamı %95 ve eksiktir.
- Kategori normalizasyonu: sporcu, oyuncu, şarkıcı kendi kategorisinde karşılaştırılmalı.
- Kaynaklar: sosyal medya etkileşim/büyüme, Trends, Wikipedia, haber sentiment, Spotify/YouTube/box office ve topluluk oyları.
- Sevilirlik 1–5 yıldız; düşük oy sayısına Bayesian/Wilson düzeltmesi; confidence gösterimi.
- Bot, brigading, az oy, eski olay etkisi ve popülerlik-negatif gündem karışması önlenmeli.
- Asistan önerisi: MVP'de tek genel puan üretme; Popülerlik, Sevilirlik, Tartışmalılık, momentum ve güveni ayrı göster. Saygınlık ve Buzz sonraki faza kalabilir.
- Etik: doğrulanmamış iddialardan skor türetme; itiraz/düzeltme, moderasyon, KVKK ve kişilik hakları; 18 yaş altı ve siyasetçiler için ayrı yaklaşım.

## Açık işler
1. Skor taksonomisini ve matematiğini kesinleştir; ağırlık toplamı ve polarization rolünü düzelt.
2. MVP için 100 ünlü ve 3 gösterge kapsamını onayla; kategorileri tanımla.
3. Veri kaynaklarının API/ToS/lisans, güncelleme sıklığı ve ölçüm tanımını çıkar.
4. Kullanıcı oylarında hesap güveni, rate limit, brigading ve bot tespitini tasarla.
5. Bayesian/Wilson düzeltme, time decay ve confidence hesaplarını simüle et.
6. Puan neden değişti ekranı ve itiraz sürecini tasarla.
7. KVKK, kişilik hakları ve moderasyon riskini hukuki incelemeye sun.

## Kaynak sınırı
Bu belge, ChatGPT dışa aktarımındaki metin mesajlarının sentezidir; ham transkript veya uygulama kaynak kodu değildir. Ekli dosyaların ikili içeriği JSON metninde tam olarak bulunmayabilir.
