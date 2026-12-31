# Testmatik — Mevcut Durum

## Doğrulanan kapsam

24.05.2026 tarihli tek ChatGPT sohbetinde kullanıcı, Android sınav/soru bankası uygulaması için şu çekirdeği tarif etti:
1. Kullanıcı girişte seviye profili oluşturur.
2. Soru bankaları sınav türüne (ör. KPSS, LGS) veya derse (ör. matematik, Türkçe, edebiyat) göre seçilir.
3. Deneme/pratik modu süre ve soru sayısı sınırı olmadan çalışır.
4. Sınav modu süre ve soru sayısı sınırı uygular.

## Kaynak sayımı ve dışa aktarım doğrulaması

- ChatGPT: 1 sohbet / 6 mesaj kaydı (1 kullanıcı, 5 asistan).
- Dışa aktarım mapping yapısı: 7 düğüm.
- Gemini: 0 sohbet.
- Conversation ID: `6a1349de-d7f8-83eb-ba21-70d37ff7f428`.
- Kaynak dosyası: `conversations-001.json`.
- Ek: `Soru-sınav.txt`, 6.265 byte; asistan tarafından üretilmiş örnek plan/tavsiye metni. Bu ek kullanıcı kararı değildir.

## Açık kalanlar

Profil seviyelerinin nasıl belirleneceği, soru bankası içerik/lisans kaynağı, soru türleri, cevap ve çözüm akışı, ilerleme kaydı, çevrimdışı çalışma, veri modeli, teknoloji seçimi, hesap/senkronizasyon ve gelir modeli kullanıcı tarafından kararlaştırılmamıştır. Taslak plan ekran görüntüsü dışa aktarımda yoktur. Kod, çalışan APK, test veya yayın kanıtı bulunmamaktadır.

## Denetim sonucu

Sohbetin ürün tanımı mevcut Testmatik klasörüyle eşleşmektedir. Bu kaynak başka bir uygulama klasörüne taşınmamalı; öneri eki içindeki asistan önerileri kullanıcı kararı gibi yükseltilmemelidir.
