# Ayrıntılı Kaynak Sentezi — Mobil Lades Oyunu

## Kaynak künyesi
- Tarih: 2026-03-19
- conversation_id: 69bc18ce-04e4-8330-8123-02a8b315960a
- Mesaj sayısı: 4

## Ürün hedefi ve kronoloji
Kullanıcı gerçek ladesin temel kuralını anlattı: bir taraf diğerine bir şey aldırmaya çalışır; alan kişi aklımda demezse karşı taraf lades diyerek puan alır; genellikle üç lades kazanır. Asistan gerçek zamanlı, asenkron ve AI rakipli modelleri sundu; ardından bunları LADES: Shadow Trap adlı hibrit öneride birleştirdi.

## Kaynak sentezi
## Oyun mekaniği
Gerçek ladesin dijital karşılığı, bir oyuncunun diğerinin dikkatini/alışkanlıklarını kullanarak etkileşime sokması ve rakibin AKLIMDA demeyi unutmasıdır. Üç model sunuldu: gerçek zamanlı eşzamanlı masa; asenkron/sıralı oyun; AI/bot rakip. Ardından hibrit asenkron model önerildi.

## LADES: Shadow Trap önerisi
- Arkadaş veya rastgele oyuncuyla eşleşme.
- Gizli tuzaklar ve boş/fake aksiyonlar.
- 24–48 saatlik oyun oturumu önerisi.
- Hediye, mesaj, sistem bildirimi, link ve sanal obje tuzakları.
- Gerçek tuzak/fake aksiyon belirsizliğiyle blöf.
- Popup/titreşim/karar anları ve mini oyunlar.
- 3 LADES kazanma hedefi.

## Tasarım ilkeleri
Dijital oyun gerçek hayattaki spontanlığı taklit ederken oyuncunun kontrolünü ve adil itiraz hakkını korumalıdır. AKLIMDA aksiyonu erişilebilir olmalı; zaman damgaları güvenilir olmalıdır. Ses/video, QR veya gerçek dünya etkileşimi fikir olarak geçti; MVP için kesinleşmedi.

## Açık konular
Hile önleme, olay doğrulama, tuzakların geçerlilik penceresi, bildirim izinleri, kötüye kullanım raporlama, matchmaking, ödül ekonomisi ve gerçek para kullanımı belirlenmemiştir.

## Kararlar
- Oyunun özü refleks testinden ziyade dalgınlık + psikolojik pusu + sosyal etkileşimdir.
- Asenkron ilerleyiş ana omurga; gerçek zamanlı mikro anlar ve mini oyunlar destek katmanı olabilir.
- Oyuncular gizli tuzaklar ve fake aksiyonlar seçer; hediye, mesaj, link, popup ve sanal obje etkileşimleri tuzak olabilir.
- AKLIMDA eylemi adil ve erişilebilir olmalı.
- 3 LADES kazanma eşiği korunur.
- Gerçek ödül/para yalnızca fikir olarak ve yasal çerçeve uyarısıyla anıldı.

## Açık işler
1. Gerçek lades kuralını dijital state machine'e dönüştür.
2. Tuzak, fake aksiyon, AKLIMDA ve LADES olayları için zaman damgalı kanıt modeli tasarla.
3. Asenkron tur süresi, bildirim ve çevrimdışı durumunu tanımla.
4. MVP'de arkadaş davetiyle iki oyunculu tek mod seç.
5. Hile, yanlış lades iddiası, itiraz ve bağlantı kopması kurallarını belirle.
6. Gerçek para/ödül düşünülürse hukuki ve mağaza politikası incelemesi yap.

## Kaynak sınırı
Bu belge, ChatGPT dışa aktarımındaki metin mesajlarının sentezidir; ham transkript veya uygulama kaynak kodu değildir. Ekli dosyaların ikili içeriği JSON metninde tam olarak bulunmayabilir.
