# Triangle Üçgen Oyunu

- **Durum:** Taslak / Tasarım & Geometri Prototipi
- **Kaynak Sohbet:** `proje - triangle üçgen oyunu`
- **İlişkili Proje:** `projeler/taslak/kromatik-piramit-sudoku/`
- **Kategori:** Bulmaca / Geometrik Oyun

## Oyun ve Geometri Mantığı
- **3B Dörtyüzlü (Tetrahedron) Yapısı:** 9x9 taban mantığı etrafında açılan 4 üçgen yan yüzeyli piramit düzeneğinin 2B düzlemdeki açık ağı.
- **Üçgen Hücreler ve Mini Piramitler:** Klasik kare Sudoku hücreleri yerine, 9'lu üçgen alt bölgelere (mini piramitlere) ayrılmış üçgen hücre yerleşimi.

## Görsel ve Üretim Standardı
- **Canva Prototipleme:** 9 katmanlı ana üçgen yüzlerde taban-yükseklik oranının senkronize edilmesi (15 birim yükseklik standardı).
- **Python (`matplotlib`) Çizim Hiyerarşisi:** Oynanabilirliği ve görsel ayrımı korumak için ana yüz/mini piramit sınırlarında kalın, iç üçgen hücre çizgilerinde ince çizgi ağırlığı kullanan otomatik şablon üretimi.
