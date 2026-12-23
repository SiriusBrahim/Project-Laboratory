# Triangle / Üçgen Oyunu — Kararlar ve Tasarım İlkeleri

## Kullanıcı gereksinimleri
- Eşkenar üçgen geometrisi.
- Bir kenara paralel iç çizgiler.
- İçeri doğru gidildikçe çizginin iki uçtan kısalması.
- 60° iç açıların kesişim geometrisine dahil edilmesi.
- Koordinatların piksel/birim cinsinden hesaplanması.

## Kaynak varsayımları
İlk kenar A=(0,0), B=(144.5,250.3) olarak verilmiştir. Bu değerler yaklaşık 60° doğrultusuna ve yaklaşık 289 px kenar uzunluğuna karşılık gelir. Üçüncü köşe kaynakta açıkça verilmediğinden, (289,0) gibi bir köşe konumu yalnızca standart eşkenar üçgen varsayımıdır.

## Matematiksel kural
Paralel öteleme, kenarın yön vektörüne dik birim normal üzerinden yapılmalıdır. Sabit dik uzaklık d için çizgi, normal yönde d kadar taşınır; yeni uçlar üçgenin diğer iki kenarıyla kesişimden bulunur. Uçlara aynı x/y miktarını eklemek tek başına doğru yöntem değildir.

## Açık kararlar
Üçüncü köşenin koordinatı, üçgenin yönü, içeri doğru normalin işareti, ölçü birimi/ölçek ve her yeni çizgi için aralığın ölçüm başlangıcı.
