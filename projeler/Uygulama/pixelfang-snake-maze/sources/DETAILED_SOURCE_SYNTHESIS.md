# PixelFang: Snake Maze — Ayrıntılı Kaynak Sentezi

## Kaynak kapsamı
- Toplam 9 sohbet / 195 mesaj: Gemini 7, ChatGPT 2.
- Gemini kaynakları gemini-chatgpt-export-reference.md; ChatGPT kaynakları chatgpt-export-source-index.md içindedir.

## Ürün çizgisi
Android SnakeMaze2026 oyununun 2026-02-16 tarihli başlangıcı, 2026-10/11 dönemindeki retro/neon tema ve Google Play hazırlığı, Android durum/CellSize/WebView görüşmeleri ile ChatGPT teknik denetim ve bug report analizi.

## 2026-02-16 erken keşif sohbetinin kapsamı
87 mesajlık Gemini konuşması telefona bulmaca oyunu tavsiyesi sorusuyla açılır. Kullanıcı hemen ardından popüler bulmaca oyunlarının tarzını araştırıp benzerlerinden esinlenen bir mobil oyun yapmak istediğini belirtir. Konuşma aynı oturumda pazar/mekanik araştırmasından mobil oyun geliştirme hattına ilerlediği için ilk telefon-puzzle sorusu bağımsız proje değildir; PixelFang'ın erken keşif/başlangıç bağlamıdır.

## CineBabylonTower bağlantısının doğru yorumu
2026-11-26 tarihli PixelFang denetim isteminin ilk satırında CineBabylonTower GitHub bağlantısı bulunur. Aynı istem PixelFang-Snake-Maze için kapsamlı denetim talep eder; Gemini yanıtı CineBabylonTower'ın ayrı bir 3D film afişi kulesi prototipi olduğunu ve inceleme kapsamının PixelFang olduğunu açıkça belirtir. Bu bağlantı yanlışlıkla eklenmiş/karıştırıcı referans olarak ele alınmalı; CineBabylonTower PixelFang'ın parçası veya gereksinimi sayılmamalıdır.

## İlişkili web sürümü
SnakeInfiniteMazeWeb ilişkili bir web kod tabanıdır; Android ve web sürümleri aynı çalışma ağacı veya aynı build olarak kabul edilmemelidir.

## Kanıt sınırı
165 otomatik test, debug APK ve bağımlılık denetimi hakkındaki bildirimler tarihsel sohbet çıktılarıdır. Bunlar bugünkü CI, gerçek cihaz UX veya mağaza sürümü doğrulaması değildir. Modern tema ve Game Over donması, mevcut arşivde ayrıca cihaz doğrulaması gerektiren konular olarak kalır.