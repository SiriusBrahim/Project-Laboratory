# Kromatik Sudoku — Sonraki Adımlar

## Belge öncelikleri

1. İlgili ham sohbetlerdeki somut görevleri kaynak bazında doğrula.
2. Proje için yeni kararları ayrı bir kayıtla belgele.
3. Tamamlanmış üretim, test ve dağıtım kanıtlarını kaynaklarla eşleştir.

## Kabul ölçütü

- Yeni adım yalnızca sohbet geçmişi veya bağımsız doğrulanmış kanıtla desteklenmelidir.
- Riskler ve bilinmeyenler açıkça bırakılmalıdır.

## Birleşik Sohbet Analizi (ChatGPT Eklendi)

- Doğrudan ham sohbet kaynakları: Gemini `4` sohbet / `74` mesaj, ChatGPT `4` sohbet / `104` mesaj; toplam `8 sohbet / 178 mesaj`.
- Güncel karar ve özelliklerin kanıtı: `TIMELINE_VE_KARARLAR.md`.
- Bu bölüm, ham sohbet metninin tarihli ve dosya seviyesindeki kanıtına dayanır; bu dosya tek başına yeni bilgi üretmez.
- Belirtilmemiş mimari, içerik veya yol haritası maddeleri uydurulmamalıdır.<!-- 2026-12-26 Dokuman guncelleme kaydı -->

## Dış Kaynak Güncellemesi (2026-12-26)

- Dış kaynak dosyası sayısı: **7**.
- Kaynaklar: `sources/external_sources/` altında tutulur.
- Birebir kaynak kopyası ve SHA-256 kaydı: `sources/EXTERNAL_SOURCES.md`.
- Kaynak dosyaları ham sohbetleri değiştirmez; doğrulanmış ve eklenmiş kaynaklar harici kanıt olarak değerlendirilir.


## 2026-12-31 — Kaynak sahipliği düzeltmesi

10.11.2026 tarihli bilye/ritim sohbeti ayrı `mermer-ritim-oyunu` projesine aittir; Kromatik Sudoku kaynak toplamına dahil edilmez. Kanonik doğrudan kaynak sayımı Gemini 4/74 + ChatGPT 4/104 = 8 sohbet / 178 mesajdır.


## 31.12.2026 — Script girdisi ve geometri kontrolü

1. Doğru, numaralandırılmamış temel görseli belirle. 06.11.2026 sohbetinde ekli numarali_piramit_TAM_OTURAN.png zaten numaralandırılmıştır; boş şablon sayılmamalıdır.
2. script2.py içindeki piramit_acinimi.png yolunu, yalnızca seçilen gerçek şablonun doğrulanmış konumuna göre güncelle.
3. Merkez 9×9 karenin sınırlarını ve dört yüzün hücre merkezlerini görüntüden ölçerek hesapla; W*0.366 varsayımını kullanmadan önce yeniden türet.
4. Kaynak görselin üzerine yazmadan yeni bir çıktı üret; merkez kare ve her üçgen yüzde 81'er hücre olmak üzere 405 benzersiz konumu test et.
5. Sayıların hücre merkezine düşmesi, kesişme/taşma olmaması ve aynı hücreye iki sayı yazılmaması için görsel ve sayısal kontroller yap.
6. Kullanıcıya ait şablon ve beklenen çıktı doğrulanmadan scripti tamamlandı olarak işaretleme.
