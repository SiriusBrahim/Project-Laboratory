# Kararlar ve Tasarım İlkeleri

- Oyun tasarımı 2D Android arcade olarak tarif edildi; menüde 3D hisli neon otoyol atmosferi istenmesi tam 3D oynanış kararı değildir.
- Godot 4 + GDScript, Android 8+, dikey portrait, 60 FPS ve tek parmak/swipe/tap önerildi; uygulanmış karar olarak doğrulanmadı.
- Core loop: run → risk al → near miss → combo → hız/müzik/VFX artışı → zincir bozulursa run biter.
- Faz/renk sistemi, ritim penceresi, enerji, combo ve ileride Flow Director derinlik katmanlarıdır.

## Kanıt ayrımı
Kullanıcı gereksinimleri, asistan önerileri ve sohbet içinde bildirilen durumlar ayrıntılı sentezde ayrıştırılmıştır. Öneri, uygulanmış karar olarak yorumlanmamalıdır.
