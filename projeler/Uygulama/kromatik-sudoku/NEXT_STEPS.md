# Kromatik Sudoku — Sonraki Adımlar

1. 36 benzersiz hücreye kalıcı ID ver ve koordinat/yönelimlerini tanımla.
2. A/B/C/D yüzlerinin hücre üyeliklerini listele; hücre paylaşımı varsa bunu açıkça belirt.
3. Dört yüzün 9 hücreli yapısı ile toplam 36 benzersiz hücre hedefinin matematiksel tutarlılığını doğrula.
4. Ortak kenarları ve komşuluk grafiğini oluştur.
5. H1, H2, H3 ve renk/bölge kısıtlarının her biri için hücre kümelerini kesinleştir.
6. Her yüzün 1–9 sayı setinin ortak hücrelerde çelişmediğini doğrula.
7. Constraint solver ile en az bir geçerli çözüm ve mümkünse tekil çözüm kanıtı üret.
8. 2026-09-25 ve 2026-11-06 sohbetlerini tam metinden inceleyerek şablon ve hata düzeltme geçmişini güncelle.
9. Geometri/solver doğrulandıktan sonra final tasarım görseli ve mobil UX aşamasına geç.
