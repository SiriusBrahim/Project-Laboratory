---
proje: "at-yarisi-analiz"
guncelleme_tarihi: "2026-12-29"
---

# At Yarışı Analiz Programı — Zaman Çizelgesi ve Karar Takibi

| Tarih | Kaynak | Olay / kullanıcı yönelimi |
|---|---|---|
| 2026-02-12 12:37 | ChatGPT | Geçmiş yarışları analiz ederek gelecek yarış için kazanma olasılığı en yüksek atı tahmin etme fikri. |
| 2026-02-12 | ChatGPT | Liderform, TJK API deposu ve TJK resmi sonuç sayfası; scraper ve veri kaynağı yöntemleri araştırıldı. |
| 2026-02-12 | ChatGPT | 20 günlük ilk hedef 200 günlük ve daha geniş tarihsel veri arayışına genişledi. |
| 2026-02-13 | ChatGPT | Atın geçmiş performansını saklama, yarışlar arası süreyi hesaba katma ve yarış içi göreli kıyas talepleri işlendi. |
| 2026-02-13 10:02 | ChatGPT | Kullanıcı ROI/bahis optimizasyonu yerine yalnızca tahmin odaklı sistem istedi. |
| 2026-02-13 20:21 | ChatGPT | Yeni veri geldiğinde tüm DB'yi baştan kurmak yerine son iki günden başlayarak güncelleme talebi. |
| 2026-02-14 00:21 | ChatGPT | Canlı testte tek favori ve tek sürpriz dönmesi bildirildi; kullanıcı her hipodrom/koşu için ayrı sonuç bekledi. Sorun çözümü doğrulanmadı. |
| 2026-02-14 19:05 | ChatGPT | CSV üzerinden yeni SQL yapısı tasarlanması istendi; CSV dışa aktarım metadata'sında mevcut, içeriği erişilebilir değil. |

## Ek dosya kayıtları

- `tjk_turkish_only.db`: 77,615,104 byte boyutunda iki ek kaydı.
- `14.02.2026-TampaBayDownsABD-GunlukYarisSonuclari-TR.csv`: 7,766 byte, son SQL talebine bağlı ek.
- Dosya baytları erişilebilir ham ZIP ve GitHub proje klasöründe bulunmadığı için bu denetimde okunmadı.

## Karar yaşam döngüsü

- Tahmin odağı: kullanıcı tarafından açıkça belirlendi; ROI/bahis önerileri ürün hedefi değil.
- Artımlı veri güncellemesi: kullanıcı gereksinimi; uygulanma durumu doğrulanmadı.
- Yarış bazlı tahmin sunumu: kullanıcı beklentisi; 14.02.2026'da bildirilen tek sonuç problemi açık kaldı.
- Veri kaynağı ve SQL şeması: nihai seçim/doğrulama yok.
