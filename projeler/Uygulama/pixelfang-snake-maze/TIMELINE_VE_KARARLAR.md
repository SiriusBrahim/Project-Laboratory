---
kaynaklar: "Gemini ve ChatGPT"
proje: "pixelfang-snake-maze"
guncelleme_tarihi: "2026-12-29"
---

# PixelFang: Snake Maze — Birleşik Zaman Çizelgesi ve Karar Takibi

## 1. Birleşik ilerleme zaman çizelgesi

| Tarih | Kaynak | Somut adım / karar |
|---|---|---|
| 2026-02-16 | Gemini | 87 mesajlık mobil oyun keşif konuşması; PixelFang'ın başlangıç aşaması, ayrı bir oyun projesi değil. |
| 2026-10-25 | Gemini | SnakeInfiniteMazeWeb oyununun teknik yapısının kodlama ajanına aktarılabilir biçimde açıklanması istendi. |
| 2026-11-09/10 | ChatGPT + Gemini | Android sürümünde devam etme ve PixelFang: Snake Maze adıyla markalama yönü seçildi; Google Play öncesi ikon ve oyun içi tasarım ele alındı. |
| 2026-11-26/27 | Gemini | Teknik denetim ve Android Bug Report adli inceleme istemleri; CineBabylonTower ayrı 3D prototip olarak sınırlandı. |
| 2026-11-29 | ChatGPT | Yiyecek türleri, puan/boy değerleri, geçici etkiler ve haritada kalma süreleri kullanıcı tarafından tanımlandı; kullanıcı oyunun bu şekilde güncellenmesini istedi. |
| 2026-11-29 | ChatGPT | Önceki yanıtta önerilen doğma kuralları kullanıcı tarafından "Tamam bu şekilde" ifadesiyle onaylandı: özel yem 5–10 normal yem aralığı; Gizem 20 normal yem sayımında öncelikli; Bonus 50 puan sonrası her 10 normal yem sayımında bağımsız. |
| 2026-12-01 | ChatGPT | Kullanıcı Modern tema ve Game Over donmasının sürdüğünü bildirdi; teknik kalite/güvenilirlik testlerini istedi; son kullanıcı UX yapılmadığını belirtti. |

## 2. Güncel karar ve durum
- Yiyecek sistemi değerleri ve doğma kuralları `DECISIONS.md` dosyasında tam tabloyla tutulur.
- Haritada kalma ve yenildikten sonraki etki süreleri ayrı mekanizmalardır.
- Modern tema ve Game Over donması çözülmüş değildir; kullanıcı 01.12.2026'da devam ettiğini bildirdi.
- Son kullanıcı UX testi yapılmamıştır.
- Sohbet içinde raporlanan otomatik test/build/güvenlik sonuçları bağımsız CI ve cihaz kanıtı gerektirir.

## 3. Açık çelişki / kanıt uyarısı
Önceki asistan mesajı teknik testlerin ve APK üretiminin başarılı olduğunu bildirmiştir; sonraki kullanıcı mesajı iki görünür sorunun devam ettiğini belirtir. Bu iki bilgi birbiriyle çelişmez: derleme ve otomatik testlerin geçmesi, Modern tema veya Game Over donmasının çözüldüğünü kanıtlamaz.

## 4. Kaynak sınırı
Doğrudan ChatGPT kaynakları `chatgpt-export-source-index.md` içinde listelenmiştir. Ham sohbet metni GitHub'a kopyalanmamıştır. CI bağlantıları ve bug report ekleri, dış kanıt olarak ayrıca açılıp doğrulanmadıkça sohbet içi referans olarak kalır.
