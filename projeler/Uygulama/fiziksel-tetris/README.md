# Fiziksel Tetris ve Geometrik Zekâ Oyunu

Fiziksel Tetris fikrinden başlayıp Soma Küpü ve Pentomino temelli, görev kartlarıyla genişletilebilir fiziksel geometrik zekâ oyunu konseptine evrilen proje.

**Durum:** Fikir geliştirme ve konsept aşaması. Fiziksel prototip, CAD/STL modeli, yazılım veya doğrulanmış oyun kuralı bulunmuyor.

## Proje evrimi
1. **Fiziksel Tetris:** Satır temizleme ve parçaların kısmi olarak ayrılması mekanikleri fiziksel uygulamada sorun oluşturdu.
2. **Soma Küpü:** Hareketli mekanizma gerektirmeyen statik geometrik bulmaca alternatifi olarak değerlendirildi.
3. **Pentomino + Soma Küpü:** Kullanıcı iki sistemi birleştirme, küp oluşturma ve alternatif görev kartları geliştirme fikrini ortaya koydu.

## Ana konsept
- Soma Küpü: 7 parça, toplam 27 birim küp, 3×3×3 hedef.
- Pentomino: 12 parça, her biri 5 kare; toplam 60 birim kare.
- Alternatif geometrik hedefler ve görev kartları.
- Düşük mekanik karmaşıklık ve fiziksel üretilebilirlik.

## Kritik tasarım sorunu
Klasik Soma ve Pentomino aynı geometrik birim sistemine sahip değildir. Ortak parça standardı, kalınlık, bağlantı yöntemi ve hedef hacim tasarlanmadan bu iki sistemin tek oyunda birlikte çalıştığı varsayılamaz. Pentomino'dan küp oluşturma fikrinin matematiksel uygulanabilirliği henüz doğrulanmamıştır.

## Kaynaklar
- [Proje geçmişi](PROJECT_HISTORY.md)
- [Güncel durum](CURRENT_STATUS.md)
- [Kararlar ve belirsizlikler](DECISIONS.md)
- [Sonraki adımlar](NEXT_STEPS.md)
- [Pentomino + Soma Küpü kaynak sohbet arşivi](sources/2026-12-23-pentomino-soma-kupu-kaynak-sohbet-arsivi.md)
- [ChatGPT dışa aktarım kaynak envanteri](sources/chatgpt-export-source-index.md)

## Kaynak tarihleri ve kapsam
Depodaki ChatGPT dışa aktarım kaynak envanteri, Fiziksel Tetris Tasarımı başlıklı ilişkili bir sohbeti 08.06.2025 tarihine yerleştiriyor. Pentomino + Soma Küpü kaynak arşivinin kendi belge tarihi ise 23.12.2026 olarak verilmiştir. Bu iki tarih farklı kaynak kayıtlarını ifade eder; biri diğerinin yerine geçirilmemiştir.

Dışa aktarım envanteri tam transkript değildir. Tam kaynak mesajlar orijinal dışa aktarım JSON dosyalarında korunur; bu klasördeki tarihli kaynak arşivi ise 23.12.2026 tarihli fikir geliştirme kaydını içerir.

## Zaman çizelgesi

[Kaynaklara dayalı zaman çizelgesi ve karar takibi](TIMELINE_VE_KARARLAR.md).
