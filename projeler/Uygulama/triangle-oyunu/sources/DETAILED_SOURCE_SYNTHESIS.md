# Triangle / Üçgen Oyunu — Ayrıntılı Kaynak Sentezi

## Kaynak
- 2026-11-08 — triangle üçgen oyunu taslak — `6af0c88e-10c8-83ed-885d-32ae4b9a1a23`.

## Kullanıcının verdiği geometri
- Eşkenar üçgenin bir kenarı: A=(0,0), B=(144.5,250.3) px.
- Kenar uzunluğu: yaklaşık 289.016 px.
- Kenar yönü: yaklaşık 60°.
- İstenen: bu kenara paralel, üçgenin içine doğru ilerledikçe kısalan bir çizgi; kullanıcı 32 birim aralık belirtti.

## Önceki hesap hatasının düzeltilmesi
Önceki yanıtta verilen P=(18.48,32) ve Q=(126.02,218.3) koordinatları AB doğrusu üzerinde bulunur (yaklaşık olarak y=1.73183x koşulunu sağlar). Bu noktalar orijinal kenar üzerinde bir alt segment oluşturur; AB'den 32 px dik uzaklıkta yeni bir paralel doğru oluşturmaz. Dolayısıyla önceki koordinat çifti 32 px iç paralel çizgi için doğru değildir.

## 32 px dik uzaklık varsayımıyla doğru geometri
Kenar vektörü v=B-A=(144.5,250.3), uzunluğu L≈289.016 ve birim yön vektörü u≈(0.499972,0.866042)'dir. Birim normalin iki olası yönü vardır: n≈(0.866042,-0.499972) veya -n. Üçüncü köşe verilmediğinden üçgenin iç tarafı bu iki yönden hangisi olduğu belirlenemiyor.

| Üçüncü köşenin varsayılan yönü | İç normal | 32 px dik uzaklıktaki paralel parçanın uçları | Parça uzunluğu |
|---|---|---|---:|
| C≈(289.016,0) tarafı | n≈(0.866042,-0.499972) | P≈(36.950,0.001), Q≈(162.976,218.301) | 252.066 px |
| C≈(-144.516,250.291) tarafı | -n≈(-0.866042,0.499972) | P≈(-18.476,31.999), Q≈(107.550,250.299) | 252.066 px |

Bu uç noktalar, paralel doğrunun eşkenar üçgenin diğer iki kenarıyla kesiştiği noktalardır. Yaklaşık değerler kaynak koordinatlarının ondalık hassasiyetinden kaynaklanır. 32 px değeri kenara dik uzaklık değilse bu tablo kullanılmamalıdır.

## Açık kararlar ve sınırlar
- Kullanıcı üçüncü köşeyi/üçgenin yönelimini belirtmedi; iki olası iç taraf da mümkündür.
- “32 birim”in px cinsinden dik uzaklık olduğu asistan tarafından varsayılmıştır; kullanıcı bunu ayrıca doğrulamadı.
- Ürün türü, platform, çizim motoru, kod ve test durumu bilinmiyor.
- Geometri doğrulanmadan tek bir koordinat çifti nihai kabul edilmemelidir.
