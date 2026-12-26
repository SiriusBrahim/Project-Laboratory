# İZ GAME — IZ: Sıfır Noktası — Birleşik Zaman Çizelgesi ve Karar Takibi

## Zaman çizelgesi

| Tarih | Kaynak | Sohbet referansı | Somut talep / çalışma |
|---|---|---|---|
| 2026-05-23 | ChatGPT | `chatgpt_2026-05-23_iz-game.md` | Önce planlama, sonra tam oyun tasarımı istendi; görsel olarak 2D fakat 3D hissi veren, labirent duvarlarının oyuncu bakışından görüldüğü tasarım tarif edildi. |
| 2026-05-23 | Gemini | `2026-05-23_case-string-maplayout.md` | Android labirent oyununun konsept planının geliştirilmesi ve ayrıntılandırılması. |
| 2026-05-25 | Gemini | `2026-05-25_string-register-zone.md` | Duvar sınırlarının belirginliği ve oyuncunun alan içinde sıkışmış hissetmemesi için görsel yönlendirme tartışması. |
| 2026-05-28 | Gemini | `2026-05-28_menu-sadece-geri.md` | Ana menüdeki sıkışıklık ve reklam alanı yerleşimi için analiz/öneri talebi; kullanıcı köklü değişiklik istemedi. |
| 2026-06-01 | Gemini | `2026-06-01_ekran-bonusanchors-sorunu.md` | Ekran görüntüsündeki labirent/bonus anchor sorununu teşhis etme ve çözüm önerisi talebi. |

## Kullanıcının belirgin tasarım kararları

- Oyun görünümü 2D labirent geometrisini 2.5D/önden bakış perspektifiyle sunmalıdır.
- Oyuncu ileri/geri hareket etmeli ve sağa/sola dönmelidir; yana kayma temel kontrol değildir.
- Ana oyun görünümünde duvarlar görünür olmalıdır.
- Mini map duvarları göstermemeli; oyuncunun yönünü ve yakın geçmişteki rota izini sınırlı biçimde göstermelidir.
- Görünmez duvarlar ve oyuncunun sürekli aynı küçük alana sıkışmış hissetmesi istenmeyen tasarım sonuçlarıdır.

## Açık doğrulamalar

- Güncel kaynak kod, oyun motoru, Android build ve cihaz testleri bu zaman çizelgesiyle doğrulanmaz.
- 2026-05-23 tarihli kaynakta anılan konsept/oyun tasarım ekleri ZIP dışa aktarımında bulunmamaktadır.

## Kaynak sınırı

Sohbet dosya adları ZIP içindeki kaynak kayıtlarına referanstır. Ham sohbet transkriptleri GitHub'a yüklenmemiştir.
