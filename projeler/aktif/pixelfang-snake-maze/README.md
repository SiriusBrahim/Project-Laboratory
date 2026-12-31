# PixelFang: Snake Maze (SnakeMaze2026Android)

- **Tür:** Android Mobil Oyun (TypeScript/Canvas + Android)
- **Durum:** Aktif Geliştirme / Yayında
- **Depo / Paket:** `SiriusBrahim/PixelFang-Snake-Maze`, `6yildiz9-maker/SnakeMaze2026Android` | Paket: `com.aiwhispers.snakemaze2026`

## Özet

Klasik ve Modern 2027 temalı, özel yem mekaniklerine sahip Android labirent-yılan oyunu.

## Bilinen Detaylar ve Notlar

- Özel yem türleri (altın, buz, zehir, gizemli yem), biyom mantığı ve labirent editörü.
- BFS erişilebilirlik kontrolü, Kayıt v2 sistemi (yem türü, mod, zorluk, süre) ve yerleşik adli hata/çökme tanılama günlüğü.
- Bilinen açık teknik konular: `SnakeCanvas.tsx` içinde `midY` koordinatında `fy` yerine `fx` kullanımı, yön zorunluluğunun `gameReducer.ts` içinde uygulanması, Android arka plan ses kilidi ve yatay safe-area düzenlemeleri, Android CI derleme akışı.

## Açık İşler ve Sonraki Adımlar

- [ ] Güncel kod/durum taraması yap ve öncelikli açık maddeleri güncelle.

## Archive v2 kaynak kaydı

Önceki Gemini/ChatGPT tasarım sohbetleri, altı harici kaynak kod snapshot'ı ve kaynak eşlemesi [`sources/`](./sources/) altında; tarihsel kaynak indeksi [`sources/ARCHIVE_README.md`](./sources/ARCHIVE_README.md) dosyasında korunur. Bu tarihsel belgeler mevcut PixelFang kaynak deposunun güncel build/CI durumunun yerine geçmez.
