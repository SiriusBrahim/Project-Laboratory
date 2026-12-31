# Soru-Sınav ve Öğrenme Takip Uygulaması

- **Tür:** Eğitim / soru bankası ve kişisel sınav hazırlık uygulaması
- **Durum:** Konsept ve teknik taslak
- **Platform:** Android (Kotlin + Jetpack Compose)

## Amaç

Farklı eğitim seviyeleri ve sınav türleri için soru çözme, süre takibi, konu/zorluk bazlı ilerleme ve kişisel çalışma istatistiklerini tek uygulamada toplamak.

## Hedeflenen Kapsam

- İlkokul, ortaokul, lise ve YKS/KPSS/ALES gibi sınav kategorileri.
- Konu, kazanım, soru tipi ve zorluk etiketleri.
- Çoktan seçmeli, doğru/yanlış, sayısal giriş ve formül destekli soru tipleri.
- Soru çözüm süresi, doğru/yanlış, boş bırakma ve tekrar işaretleme.
- Konu bazlı başarı, gelişim grafiği ve çalışma geçmişi.
- Çevrimdışı kullanılabilen yerel soru bankası.
- İsteğe bağlı uzak API ile yeni soru ve içerik senkronizasyonu.

## Önerilen Mimari

- **UI:** Compose ekranları (Ana Sayfa, Soru, İstatistik, Konu Seçimi).
- **Domain:** Soru yönetimi, cevap doğrulama, sınav oturumu ve ilerleme hesapları.
- **Data:** Room yerel veritabanı; opsiyonel uzak API ve gömülü başlangıç soru bankası.
- **Test:** Soru doğrulama, puanlama, süre ölçümü ve veri migration testleri.

## Veri Modeli Taslağı

- `ExamCategory`: sınav türü.
- `Subject` / `Topic`: ders ve konu.
- `Question`: içerik, seçenekler, doğru cevap, açıklama, zorluk.
- `Attempt`: kullanıcının cevabı, süre, sonuç ve zaman damgası.
- `StudySession`: oturum başlangıcı/bitişi ve hedefleri.

## İçerik ve Telif

Soru metinleri, görseller ve sınav materyalleri için kaynak/lisans bilgisi saklanmalı. Kaynağı belirsiz ücretli soru bankaları kopyalanmamalı.

## Sonraki Adımlar

1. Hedef sınav grubunu daralt.
2. Soru tipleri ve cevap doğrulama sözleşmesini tanımla.
3. Room şemasını ve offline davranışı belirle.
4. Sentetik soru fixture'larıyla puanlama ve istatistik testlerini kur.

## Archive v2 kaynak kaydı — Testmatik

[`sources/ARCHIVE_README.md`](./sources/ARCHIVE_README.md) ve aynı `sources/` klasöründeki kaynak dosyalarında 24.05.2026 tarihli altı mesajlık Testmatik sohbeti bulunur. Bu kaynak, ana proje taslağındaki genel soru bankası fikrine ilişkili dar bir kullanıcı gereksinimi sağlar. `Soru-sınav.txt` asistan tarafından üretilmiş örnek plandır; kullanıcı onaylı gereksinim değildir ve atıf yapılan ekran görüntüsü dışa aktarımda yoktur.
