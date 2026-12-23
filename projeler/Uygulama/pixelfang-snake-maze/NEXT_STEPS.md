# Pixelfang: Snake Maze — Sonraki Adımlar

P0: Game Over/restart yarışları ve eski timer/callback'leri çöz; bozuk kayıtları güvenli yükle; mod state'ini koru; reklam hatası oyun akışını kilitlemesin. P1: Modern temayı tüm ekranlarda tamamla; Android lifecycle/ses, safe-area, uzun oturum FPS/bellek/pil, BFS/harita testleri; cross-spawn ve glob güvenlik bulguları; imzalı AAB. P2: Yem tablosu-kod eşleşmesi, yön göstergesi, ipucu barı, HUD ve son kullanıcı deneyimi testi. Yeni özellikleri stabilizasyondan sonraya bırak.

## 2026-12-24 ek kabul kapıları

- `cross-spawn` ve `glob` güvenlik bulgularını güncel lockfile/CI ile yeniden kontrol et; uyumlu güvenli sürüme yükselt ve testleri yeniden çalıştır.
- Modern tema ve Game Over donması kullanıcı tarafından çözülmüş olarak doğrulanmadan kapatma.
- Teknik testlerin geçmesi, son kullanıcı UX testinin yapıldığı anlamına gelmez; gerçek cihazda görev bazlı UX kontrolü ayrı kabul kapısıdır.
