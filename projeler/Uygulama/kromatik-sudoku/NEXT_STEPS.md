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


## 31.12.2026 — Script girdisi ve geometri kontrolü (Library bulgularıyla güncellendi)

1. Library'de acilmis_piramit_uret.py adlı model-üretimi kaynak kodu ve onun ürettiği acilmis_piramit.png bulundu. Üretici, NUMARALARI_GOSTER=False ile ayrı bir çalışma kopyasında numarasız şablon oluşturabildi; bu dosya GitHub'a eklenmedi.
2. Üreticinin geometrisi: 1.024×1.024 tuval, 300×300 px merkez 9×9 kare, yaklaşık 33,333 px kare hücre ve her üçgen yüzde 81 hücre. 405 sayının üretici tarafından yerleştirilmesi tek başına oyunun nihai hücre topolojisini doğrulamaz; özellikle “9 büyük üçgen × 9 küçük hücre” gruplaması ayrıca tanımlanmalıdır.
3. Mevcut script2.py bu geometriyle uyumlu değildir. 1.024 px genişlikte W*0.366 374,784 px merkez kare üretir; şablondaki gerçek merkez kare 300×300 px'dir. sqrt(3)/2 tabanlı dikey aralık da üreticinin 33,333 px katman aralığıyla eşleşmez. Test çıktısı 405 sayı yazsa bile hücre merkezleri kaymıştır.
4. Uygulama yolunu seç: üreticiyi kanonik geometri kaynağı yapıp hücre kodları/yerleşimini ona göre tanımla veya script2.py koordinatlarını gerçek şablonun hücre poligonlarından yeniden hesapla. İki yaklaşımı karıştırma.
5. Kaynak görselin üzerine yazmadan yeni dosya üret. Kabul testleri: merkez karede 81, her yüzde 81 benzersiz hücre merkezi; toplam 405 benzersiz hücre; her sayı kendi hücre poligonu içinde; taşma/çakışma yok; 9 büyük üçgen × 9 küçük hücre topolojisi ayrıca kanıtlanmış.
6. Son olarak Sudoku kısıtlarını, hücre komşuluklarını ve oynanabilirliği ayrı test et. Sadece terminalde “405” yazması veya görsel üretim kodunun hatasız çalışması uygulama başarısı sayılmaz.


## 31.12.2026 — Yeni koordinat kodu adayının statüsü

Library'de bulunan `script2_duzeltilmis.py` (6.564 B; SHA-256 `ee29769a44c85e6906df487ffd36f7ef2487d7f48cd974c3e04ebf0a168ed092`) asistan üretimi bir adaydır; GitHub'daki kullanıcı kaynağı `script2.py` dosyasının yerine geçirilmiş değildir. Sözdizimi ve ideal yüz çokgenlerine göre 405 merkez koordinatı testi geçmiştir. Temiz `piramit_acinimi.png` girdi görseli bulunmadığı için gerçek görsel üzerinde runtime/overlay testi yapılmamıştır.

**Öncelik sırası:**
1. 1014×1024 referans geometriyle eşleşen gerçek, numarasız `piramit_acinimi.png` şablonunu kaynaklardan bul veya kullanıcıdan temin et.
2. Şablon üzerinde `script2_duzeltilmis.py` çıktısının her sayısını gerçek hücre poligonu içinde görsel olarak ve programatik olarak denetle; çakışma/taşma kontrolü yap.
3. 9 büyük üçgen × 9 küçük hücre gruplamasını bağımsız biçimde tanımla ve doğrula.
4. Ancak geometri/topoloji sabitlendikten sonra Sudoku kısıtları, komşuluklar ve oynanabilirlik testlerini kur.
