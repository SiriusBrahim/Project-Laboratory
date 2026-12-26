# Sirius AI Haber — Birleşik Zaman Çizelgesi ve Karar Takibi

## Zaman çizelgesi

| Tarih | Kaynak | Sohbet referansı | Somut konu / çalışma |
|---|---|---|---|
| 2026-04-06 | ChatGPT | `chatgpt_2026-04-06_logo-degerlendirmesi.md` | SIRIUSAI logo varyantlarının okunabilirlik ve ölçeklenebilirlik açısından değerlendirilmesi. |
| 2026-04-16 | Gemini | `2026-04-16_supabase-text-const.md` | Türkiye'deki haber akışını RSS ile toplama fikri. |
| 2026-04-17 | Gemini | `2026-04-17_haber-github-veri.md` | TRT Haber, AA, Hürriyet gibi haber kurumlarının RSS kaynaklarını listeleme talebi. |
| 2026-05-03 | ChatGPT | `chatgpt_2026-05-03_plan-gelistirme-onerileri.md` | Supabase tabanlı modüler haber toplama planı, kategori ve son dakika etiketleri, kesintisiz faz geçişleri ve veritabanı migrasyonları. |
| 2026-05-04 | Gemini | `2026-05-04_adli-gemini-canvas.md` | Proje iş planı Canvas kaydı. |
| 2026-05-04 | Gemini | `2026-05-04_migration-text-default.md` | Birinci faz planını uygulayarak kod yazma isteği. |
| 2026-05-06 | Gemini | `2026-05-06_gemini-const-supabase.md` | Uygulama çalıştırılırken görülen uyarının çözümü. |
| 2026-05-07 | ChatGPT | `chatgpt_2026-05-07_yama-kodu-eklemek.md` | Edge Function yamaları, haber özetleme/işleme, Gemini/Mistral çağrı hataları, batch migration, story clustering, fingerprint, kilit, retry ve dead-letter akışları. |
| 2026-05-09 | Gemini | `2026-05-09_cluster-const-title.md` | Story cluster performansı, indeks ve process lock tablolarına yönelik SQL. |
| 2026-05-12–13 | Gemini | `2026-05-12_database-operations-adli.md`, `2026-05-13_database-operations-adli.md` | Database Operations Canvas ve veritabanı operasyonlarının ele alınması. |
| 2026-05-15 | Gemini | `2026-05-15_haber-sirius-google.md` | Google Play paketleri üzerinden uygulamaya maddi destek sağlama yolları. |
| 2026-05-20 | ChatGPT | `chatgpt_2026-05-20_sirius-ai-haber-yap-s.md` | Kotlin/Jetpack Compose Android istemcisi, haber detayındaki AI analiz paneli ve UI iyileştirmeleri. |
| 2026-05-28 | ChatGPT | `chatgpt_2026-05-28_radyo-ozelligi-plan.md` | Mevcut uygulamaya radyo/streaming özelliği eklemek için dört aşamalı planın genişletilmesi. |
| 2026-05-28 | Gemini | `2026-05-28_reklam-haber-muzik.md` | Uygulamada reklamlı müzik çalma ve içerikleri uygulama güncellemesi gerektirmeden yönetme fikri. |

## Mimari ve karar ayrımı

- Kaynaklar RSS toplama, Supabase/PostgREST, Edge Functions, haber kümelendirme, Android istemci ve radyo/müzik fikrini kapsar.
- Sohbetlerde raporlanan mimari ve testler, güncel üretim sisteminin bağımsız doğrulaması değildir.
- 2026-05-20 Android istemci sohbetinde Kotlin/Jetpack Compose ve yerel cache/iş kuyruğu davranışları anlatılmıştır; güncel repo/build ayrı denetlenmelidir.
- Radyo ve reklamlı müzik, haber çekirdeğinden ayrı bir özellik alanı olarak ele alınmalıdır.

## Eksik kaynaklar

- 2026-05-07 kod/patch ekleri ve 2026-05-20 ekran görüntüleri dışa aktarımda bulunmamaktadır.
- Google, Supabase ve diğer dış referansların güncel içerikleri bu arşiv dosyasına dahil değildir.

## Kaynak sınırı

Sohbet dosya adları ZIP içindeki kaynak kayıtlarına referanstır. Ham sohbet transkriptleri, kod/patch ekleri ve ekran görüntüleri GitHub'a yüklenmemiştir.
