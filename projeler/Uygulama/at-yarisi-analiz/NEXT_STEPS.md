# At Yarışı Analiz Programı — Sonraki Doğrulama Adımları

1. **Ekleri geri edin:** `tjk_turkish_only.db` dosyasının iki sürümünü ve `14.02.2026-TampaBayDownsABD-GunlukYarisSonuclari-TR.csv` dosyasını gerçek baytlarıyla sağlayıp sürüm/hash ve kolon karşılaştırması yap.
2. **SQL şemasını doğrula:** Son CSV'nin gerçek kolonlarıyla önerilen tablo/ilişki taslağını eşleştir; taslağı uygulanmış şema sayma.
3. **Veri sağlayıcısını kesinleştir:** Resmi/izinli veri kaynağı, kullanım koşulları, tarih kapsamı ve veri alanlarının sürekliliğini doğrula.
4. **Serving katmanını incele:** Her hipodrom ve her koşu için ayrı favori ve sürpriz üretilmesini sağlayan yarış-bazlı gruplama/yanıt yapısını mevcut kodla test et.
5. **Artımlı güncellemeyi doğrula:** Son iki günlük güncellemenin eski kayıtları bozmadan yeni/yenilenmiş yarışları eklediğini DB üzerinde kontrol et.
6. **Veri kalitesi ve tahmin performansı:** Zaman bazlı ayrım, leakage kontrolleri, çoklu kazanan/eksik at/hipodrom normalizasyonu ve yarış başına tahmin kapsamı için tekrar üretilebilir testler yap.

Bu proje için kullanıcı hedefi tahmin kalitesidir; ROI veya bahis optimizasyonu arşivdeki kullanıcı talebi değildir. Maddeler doğrulama kontrol noktalarıdır, tamamlanmış görev veya taahhüt değildir.
