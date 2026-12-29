# İZ Game — Ayrıntılı Ham Kaynak Sentezi

## Kaynak envanteri

### Gemini — 4 sohbet / 32 mesaj
| Tarih | Ham dosya | Sohbet kimliği | Mesaj |
|---|---|---|---:|
| 23–25.05.2026 | `2026-05-23_case-string-maplayout.md` | `https://gemini.google.com/app/852b0cc8163fa46c` | 13 |
| 25–28.05.2026 | `2026-05-25_string-register-zone.md` | `https://gemini.google.com/app/c09ba52254c80978` | 15 |
| 28.05.2026 | `2026-05-28_menu-sadece-geri.md` | `https://gemini.google.com/app/a095e55b63281463` | 2 |
| 01.06.2026 | `2026-06-01_ekran-bonusanchors-sorunu.md` | `https://gemini.google.com/app/d07107dd7c0f8635` | 2 |

### ChatGPT — 1 sohbet / 100 mesaj
- Başlık: İZ GAME; tarih: 23–28.05.2026.
- Conversation ID: `6a11d089-5f2c-83eb-b00a-032cd5a6eec8`.
- 17 kullanıcı, 83 asistan mesajı; 51 mesaj düğümünde metin içeriği.

## Kullanıcının ürün tanımı ve karar evrimi
- Tam oyun tasarımı istenir; MVP/faz planı reddedilir. Oyun 2D dünya üzerinde raycasting benzeri 3D algısı vermelidir.
- Oyuncu labirenti içeriden görmeli; duvarların eni/boyu/sınırları seçilmelidir.
- İleri/geri hareket ve sağa/sola dönüş vardır; yana kayma ve çapraz yürüme istenmez. Kavşaklarda dört yön (ileri, geri, sağ, sol) bulunur.
- Mini map duvarları göstermemelidir. Oyuncunun arkasında maksimum 3–4 koridorluk, süreyle silinmeyen, yılan kuyruğu gibi kayan iz olmalıdır. Geri hareket de rotaya eklenir.
- Oyuncu merkezde başlar ve dışarı çıkmaya çalışır. Kullanıcı 48 büyük labirent ister; haritalar elle çizilmeli, otomatik üretilmemelidir.
- Sonraki sadeleştirme talebinde tarama/etkileşim işlevlerinin ve kod kalıntılarının kaldırılması, yalnızca labirentten kaçışa odaklanılması istenir.
- Menüde reklam alanıyla çakışmayan butonlar, ücretsiz çapa ve geliştiriciye destek seçenekleri, ölçülü reklam; ayarlarda +/− ve slider, sabit geri butonu istenir.

## İstek olarak kalanlar
Ana oyun sonrasında günlük geri dönüş döngüsü ve altı anonim/AI üretimi şarkı istekleri vardır; belirli tasarım seçimi, lisans, nihai ses dosyası ve entegrasyon kanıtı yoktur. İki ikon promptu marka/görsel isteğidir; oynanış kuralı değildir.

## Asistan önerileri karar değildir
Lore, düşman/varlık türleri, sahte izler, yükseltmeler, ses navigasyonu, FOV ve alternatif monetizasyon önerileri kullanıcı tarafından kabul edilmedikçe ürün kararı sayılmaz.

## Kanıt sınırı
ChatGPT JSON'unda Java dosyaları, harita dosyaları ve görsel/plan ekleri için metadata bulunur. Eklerin metadata'sı dosya içeriğinin doğrulanması değildir. Güncel APK/build/test ve 48 haritanın erişilebilirliği bağımsız olarak doğrulanmamıştır.
