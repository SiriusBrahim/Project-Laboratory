# Triangle / Üçgen Oyunu — Mevcut Durum

**Aşama:** Tek geometri problemi / teknik başlangıç fikri. Oyun mekaniği ve uygulama doğrulanmadı.

## Kullanıcı tarafından belirtilenler
- Şekil eşkenar üçgendir.
- Bir kenara paralel çizgiler çizilecektir.
- Verilen kenar uçları A=(0,0), B=(144.5,250.3) px.
- Yeni paralel çizgi üçgen içine doğru ilerledikçe kısalmalıdır.
- Eşkenar üçgenin 60° açıları daralma geometrisini belirler.
- Örnek aralık 32 birimdir.

## Geometri belirsizliği
Üçgenin üçüncü köşesi ve hangi kenarın hangi yönde içe kaydırıldığı kaynakta açıkça koordinatlandırılmamıştır. “32 birim aralık” ölçümünün kenara dik uzaklık mı olduğu da kesinleştirilmelidir.

## Kaynak hesapta tespit edilen sorun
Asistanın verdiği (18.48,32) ve (126.02,218.3) koordinatları, ilk kenara dik 32 px uzaklıktaki paralel çizginin kesişim noktaları değildir. Uygulamada kullanılmadan önce geometri yeniden türetilmeli ve test edilmelidir.
