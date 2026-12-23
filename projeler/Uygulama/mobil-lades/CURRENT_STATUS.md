# Güncel Durum

**Aşama:** Oyun konsepti ve önerilen mekanik tasarımı. Uygulama geliştirme doğrulanmadı.

## Kaynakta bulunan çekirdek
- İki oyunculu lades.
- Rakibi bir etkileşime yönlendirme ve “AKLIMDA” demeyi unutma üzerinden LADES iddiası.
- Geleneksel oyunda üç lades kazanma eşiği.
- Asistanın önerdiği asenkron ağırlıklı hibrit oyun yaklaşımı.

## Henüz doğrulanmayanlar
Backend, mobil istemci, eşleştirme, bildirim, olay kaydı, hile önleme, itiraz sistemi, mağaza yayını ve testler.

## Kritik tasarım boşlukları
Bir tuzağın geçerli sayılma koşulları, geçerlilik penceresi, oyuncunun farkındalık/itiraz hakkı, zaman damgası otoritesi, bağlantı kopması ve kötüye kullanım önlemleri.

## Adalet ve kötüye kullanım kapısı
Geçerli tuzak, olayın oyuncuya gösterildiği an, oyuncunun AKLIMDA beyanı ve LADES iddiası sunucu tarafında sıralı olaylar olarak tanımlanmamıştır. İstemci saati tek başına kanıt kabul edilmemeli; gecikmiş bildirim, çevrimdışı etkileşim ve yanlış/tekrarlı iddia için itiraz edilebilir karar akışı gereklidir. Bu kurallar belirlenmeden puan veya ödül sistemi güvenilir kabul edilemez.
