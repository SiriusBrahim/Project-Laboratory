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

## Prototip kabul sınırı
Henüz ölçülebilir prototip kabulü yoktur. İlk doğrulama; ana sahnede duvarların görünmesi, mini map'te hiçbir labirent geometrisinin çizilmemesi ve yalnızca yön oku + sınırlı geçmiş izinin gösterilmesi koşullarını birlikte karşılamalıdır. Bu üç davranış doğrulanmadan geniş hikâye/mekanik paketi tamamlanmış kabul edilmemelidir.

## 2026-12-24 kaynak kapsamı ve karar önceliği

Kaynak sohbet `6a11d089-5f2c-83eb-b00a-032cd5a6eec8` (2026-05-23) dışa aktarımında 51 metin içeren mesaj düğümüyle temsil edilir. İlk mesajda mevcut konsept dosyasına atıf vardır; dosyanın içeriği dışa aktarım metninde görünmediğinden bu ekin ayrıntıları doğrulanmış kabul edilmemelidir.

Bu denetimde karar önceliği yeniden netleştirildi: kullanıcının son düzeltmesi olan **ana sahnede görünür duvarlar, mini map'te duvar/harita geometrisi olmaması ve yalnızca kısa yön/geçmiş izi gösterilmesi** önceki “görünmez labirent” yaklaşımından üstündür. IZ: Sıfır Noktası anlatısı, Düzelticiler, hafıza enerjisi, yankı kopyaları ve çoklu finaller asistan önerisi statüsündedir.
