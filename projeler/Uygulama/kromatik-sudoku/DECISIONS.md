# Kromatik Sudoku — Kararlar ve Tasarım İlkeleri

## Kullanıcı tarafından seçilen temel geometri
- Dört büyük üçgen yüz birleşerek tek mega üçgen oluşturur.
- A üstte yukarı bakan; B alt-sol yukarı bakan; C alt-sağ yukarı bakan; D alt-orta aşağı bakan yerleşimdedir.
- Her büyük yüz 9 küçük üçgen hücreden oluşur.
- Tasarım hedefi 36 aktif hücredir; pasif hücre yoktur.
- Sayı kümesi 1–9 olarak korunur.

## Kısıt yaklaşımı
- Tüm tahtada tek bir global tekrar yasağı uygulanmaz.
- Tekrar kısıtları yüz, hat ve bölge bazında tanımlanır.
- H1 yatay, H2 sol çapraz, H3 sağ çapraz hatları tasarım katmanlarıdır; kesin hücre üyelikleri henüz belirlenmemiştir.

## Sürüm ayrımı
45 hücreli/9 katmanlı ilk piramit tasarımı tarihsel varyanttır. Seçilen güncel konsept 36 hücreli geliştirilmiş B'dir.

## Kanıt ilkesi
Asistanın önerdiği renk/hat/solver ayrıntıları kullanıcı tarafından açıkça onaylanmış kararlarla karıştırılmamalıdır. Koordinat ve topoloji doğrulanmadan üretici/solver tamamlandı sayılmaz.
