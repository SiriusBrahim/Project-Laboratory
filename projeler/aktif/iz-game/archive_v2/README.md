# İZ Game — Labirent Oyunu

- Kaynak: 5 sohbet / 132 mesaj — Gemini 4/32, ChatGPT 1/100
- Dönem: 23.05.2026 – 01.06.2026
- Kategori: Uygulama / Android oyunu

## Kullanıcı tarafından tarif edilen çekirdek
- Tam oyun tasarımı istenir; MVP/faz/hafta planı istenmez.
- Oyun dünyası teknik olarak 2D olmalı, raycasting/perspektifle 3D koridor hissi vermelidir; gerçek 3D hedef değildir.
- Oyuncu labirenti içeriden görür; duvarların sınırları ve yönü okunur.
- İleri/geri hareket ve sağa/sola dönüş vardır; yana kayma ve çapraz ilerleme yoktur. Kavşakta en fazla dört yön seçeneği bulunur.
- Mini map duvarları göstermez; yakın geçmiş rotası 3–4 koridor uzunluğunda, süreyle silinmeyen ve yılan kuyruğu gibi kayan bir iz olarak gösterilir. Geri hareket de kuyruğa eklenir.
- Başlangıç merkezde, hedef dışarı kaçıştır. 48 bölüm elle tasarlanmalıdır; prosedürel üretim istenmez.
- Tarama/etkileşim işlevleri ve kalıntılarının kaldırılması, oyunun saf labirentten kaçışa odaklanması istenir.

## Belgeler
- [Mevcut durum](CURRENT_STATUS.md) · [Kararlar](DECISIONS.md) · [Zaman çizelgesi](TIMELINE_VE_KARARLAR.md)
- [Ayrıntılı sentez](sources/DETAILED_SOURCE_SYNTHESIS.md) · [Gemini kaynak indeksi](sources/gemini-source-index.md) · [ChatGPT kaynak indeksi](sources/chatgpt-export-source-index.md)

Ham sohbet ve ek metadata'sı karşılaştırılmıştır; transkript ve ek dosyalar GitHub'a kopyalanmamıştır. Güncel APK/build/test durumu ayrıca doğrulanmalıdır.

## Main branch arşiv aktarımı

Bu arşivdeki 65 harici kaynak kaydından 64 dosya ana dala kopyalandı. `Shadow Chase` MP3 dosyası, yeniden dağıtım lisansı/provenansı belirlenmediğinden public main'e alınmadı; özgün metadata ve hash bilgisi `sources/EXTERNAL_SOURCES.md` içinde korunur.
