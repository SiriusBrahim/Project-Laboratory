# Kromatik Piramit Sudoku

- **Tür:** 2D / 3D Geometrik Bulmaca Oyunu
- **Durum:** Taslak (Henüz yapımına başlanmadı)

## Özet

Kare taban ve 4 üçgen yüzden oluşan açılmış piramit tahtasında renk ve Sudoku mantığını birleştiren oyun.

## Mevcut Detaylar ve Fikir Notları

- Her üçgen yüz 9 üçgensel hücreye bölünür.
- 1–27 sayı havuzu ve renk kısıt kurallarıyla özgün uzamsal bulmaca mekaniği.

## 1. Teknik Mimari
- *Henüz değerlendirilmedi — AI incelemesi bekliyor.*

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar
- *Henüz değerlendirilmedi — AI incelemesi bekliyor.*

## 3. Özellik Listesi ve Geliştirme Yol Haritası
- *Henüz değerlendirilmedi — AI incelemesi bekliyor.*

## 4. Rakip Uygulamalar ve Benzer Projeler
- *Henüz değerlendirilmedi — AI incelemesi bekliyor.*

## 5. Eksik Noktalar ve Potansiyel Sorunlar
- *Henüz değerlendirilmedi — AI incelemesi bekliyor.*

## 6. Geliştirmeye Hazır mı? (Hazırlık Değerlendirmesi)
- **Durum:** Ön Araştırma Gerekli
- **Sonraki Somut Adım:** İlk teknik mimari ve rakip araştırmasını başlat.

## ChatGPT Görüşmelerinden Eklenen Alternatif Geometri Tasarımı

> Önemli: Bu bölüm, Gemini kaynak notundaki “her üçgen yüz 9 hücre / 1–27 havuzu” tarifinden daha ayrıntılı ve farklı bir geometri tarifidir. İki tasarım otomatik olarak birleştirilmemiştir; karar verilmesi gerekir.

- Terminal/Python tarafında PNG yerine sayısal geometri modeli oluşturulması istenmiştir.
- Toplam **405 hücre** tasarımı: merkez kare yüz 1–81; üst yüz 82–162; alt yüz 163–243; sol yüz 244–324; sağ yüz 325–405.
- Her hücre için `id`, `type`, `face`, `layer`, `position`, `orientation`, `center`, `vertices` ve `color_rgb` alanları düşünülmüştür.
- Yüz başına 9×9 hücre düzeni; tepe–taban halkaları, ışınlar ve sektörler üzerinden yüz geometrisinin tanımlanması hedeflenmiştir.
- Bu 405 hücreli model ile kaynak taslaktaki 1–27 sayı havuzu/üçgensel hücre kuralı aynı tasarımın kesinleşmiş parçaları değildir. Önce oyun tahtasının matematiksel topolojisi ve Sudoku kısıtları karara bağlanmalıdır.
