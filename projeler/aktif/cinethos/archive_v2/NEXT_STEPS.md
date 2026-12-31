# Cinethos (CineTrack) / Film-Dizi Takip Uygulaması - Sonraki Adımlar

## Belge öncelikleri

1. İlgili ham sohbetlerdeki somut görevleri kaynak bazında doğrula.
2. Proje için yeni kararları ayrı bir kayıtla belgele.
3. Tamamlanmış üretim, test ve dağıtım kanıtlarını kaynaklarla eşleştir.

## Kabul ölçütü

- Yeni adım yalnızca sohbet geçmişi veya bağımsız doğrulanmış kanıtla desteklenmelidir.
- Riskler ve bilinmeyenler açıkça bırakılmalıdır.

## Birleşik Sohbet Analizi (ChatGPT Eklendi)

- Ham sohbet kaynakları: Gemini `22`, ChatGPT `10`.
- Güncel karar ve özelliklerin kanıtı: `TIMELINE_VE_KARARLAR.md`.
- Bu bölüm, ham sohbet metninin tarihli ve dosya seviyesindeki kanıtına dayanır; bu dosya tek başına yeni bilgi üretmez.
- Belirtilmemiş mimari, içerik veya yol haritası maddeleri uydurulmamalıdır.<!-- 2026-12-26 Dokuman guncelleme kaydı -->

## Dış Kaynak Güncellemesi (2026-12-26)

- Dış kaynak dosyası sayısı: **25**.
- Kaynaklar: `sources/external_sources/` altında tutulur.
- Birebir kaynak kopyası ve SHA-256 kaydı: `sources/EXTERNAL_SOURCES.md`.
- Kaynak dosyaları ham sohbetleri değiştirmez; doğrulanmış ve eklenmiş kaynaklar harici kanıt olarak değerlendirilir.


## 2026-12-31 — Kaynaklardan türetilen doğrulama öncelikleri

1. **Dal mutabakatı:** Kullanıcının korumak istediği Android/Web geliştirme dallarını güncel Cinethos deposundan doğrula; birleştirme öncesi kaynak/commit geçmişini koru ve dal silmeden önce kullanıcıya bildir.
2. **Android–Web paritesi:** Android Native ve HTML/Web sürümlerinin aynı ürün gereksinimlerini karşıladığını yol haritası, ekran ve davranış testleriyle karşılaştır.
3. **Veri kaynağı ve lisans:** Film/dizi metadata'sı için izinli API/lisans, TMDB/IMDb veri alanları, görsel kullanım koşulları ve güncelleme davranışını doğrula.
4. **Senkronizasyon:** Yerel ve uzak kayıt sayılarının mutabakatını, çift yönlü eşitleme, hata/tekrar deneme ve geri yükleme senaryolarını test et.
5. **Zevk profili ve öneriler:** İzleme geçmişi değiştiğinde profilin güncel kalmasını; film/dizi ayrımı, öneri filtreleri ve ilişki grafiğinin regresyon testleriyle doğrula.
6. **Kullanıcı arayüzü:** Profil istatistiklerinin gerçek veriye göre ölçeklenmesi ve mobil ekranlarda erişilebilirliği doğrula; tasarım inceleme puanını tamamlanma kanıtı sayma.
7. **Kanıt arşivi:** Her tamamlandı iddiasını ilgili commit, CI run, test çıktısı veya cihaz gözlemiyle eşleştir; eski sohbet raporlarını bağımsız test kanıtı gibi kullanma.

Bu maddeler, kaynaklarda görülen taleplerden çıkarılmış doğrulama noktalarıdır; mevcut repo veya CI üzerinde bu turda çalıştırılmış işler değildir.
