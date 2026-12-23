# İZ GAME — Kararlar ve Tasarım İlkeleri

## Kullanıcının açık kararları
1. Önce planlama yapılacak; kodlama daha sonra.
2. MVP tasarımı değil, tam oyunun tasarımı hedefleniyor.
3. Gerçekçi 3D grafik şart değil; 3D hissi veren görsel sunum isteniyor.
4. Ana oyun görünümünde duvarlar/engeller görünür olmalı; tek renk engel olabilir.
5. Sağ üst mini map'te duvarlar görünmemeli.
6. Mini map oyuncunun gittiği yönleri kısa kuyruk iziyle göstermeli.

## Sonraki düzeltmeyle geçersiz kalan ilk varsayımlar
- Görünmez duvarlar ve görünmez labirent, kullanıcının istediği model değildir.
- Mini map'in harita geometrisini açması veya duvarları göstermesi istenmiyor.
- “Oyuncu haritanın kendisidir” şeklindeki ilk konsept, mini map ve görünür duvar gereksiniminin yerine geçemez.

## Asistan önerisi / henüz kesinleşmemiş
- IZ: Sıfır Noktası anlatısı; hafıza katmanları, Düzelticiler, yankı kopyaları, üç final.
- 2.5D raycast yaklaşımı.
- Serbest hareket ve ağır momentum.
- Beş aktlı yapı, iz türleri, hafıza enerjisi, düşman sistemi ve premium tek satın alma.
Bu maddeler kullanıcı tarafından ayrıca onaylanmadıkça öneri statüsündedir.