# İZ GAME — Mevcut Durum

**Durum: Konsept/tasarım aşaması.** Kaynak sohbet yalnızca planlama ve tasarım konuşması içeriyor; kodlama, oyun motoru projesi, prototip, build, test veya mağaza yayını kanıtı yok.

## Son geçerli oyun modeli
- 2D planlı labirent, oyuncuya 2.5D/raycast perspektifinden sunulur.
- Duvarlar ve engeller ana ekranda görünür.
- Mini map'te labirent geometrisi/duvarlar görünmez.
- Mini map yalnızca oyuncu yönünü ve kısa, kuyruk benzeri geçmiş rota izini gösterir.
- İz kuyruğu kısa ve geçicidir; tam harita yerine geçmez.

## Açık belirsizlikler
- IZ: Sıfır Noktası'nın hikâyesel mekanikleri (Düzelticiler, hafıza yazma/silme, yankı kopyaları, çoklu finaller) ile daha yalın labirent/mini map talebinin nasıl birleştirileceği kesinleştirilmemiştir.
- Hedef platformlar, oyun motoru, bölüm sayısı, oyun süresi, fiyatlandırma ve teknik gereksinimler nihai olarak seçilmemiştir.
- Hareketin grid tabanlı mı serbest mi olacağı konuşulmuş; serbest hareket + ağır momentum asistan önerisi olarak kalmıştır.