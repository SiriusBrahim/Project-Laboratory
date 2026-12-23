# At Yarışı Analiz Programı — Mevcut Durum

**Kaynakta bildirilen seviye:** İleri prototip / veri ve feature pipeline geliştirme aşaması. Güncel kod ve DB bağımsız doğrulanmadı.

## Kaynakta raporlanan bileşenler
- Liderform dinamik sayfasından yarış/at verisi çekme ve JSON endpoint kullanımı.
- Token/session yönetimi ve same-origin API çağrısı araştırması.
- SQLite veri tabanı, WAL, unique constraint, indeks ve artımlı güncelleme.
- Veri temizleme, at bazlı rolling feature'lar, yarışa göre normalize edilmiş relative feature'lar.
- Tahmin pipeline'ı ve doğrulama scriptleri.

## Açık kritik sorunlar
1. **Canlı sonuç kapsamı:** 7 hipodrom ve 8+ koşu/hipodrom olmasına rağmen yalnızca 1 normal tahmin + 1 sürpriz döndürülmesi. Serving sorgusu/aggregation global değil race_id bazında çalışmalıdır.
2. **Veri kalitesi:** Çoklu birincilik/dead heat ayrımı, 1.338 eksik finish_position ve race status sınıflaması.
3. **Feature coverage:** Tempo match score'un 0 at için hesaplandığı; relative feature coverage'ın %86 civarında kaldığı bildirilmiştir. Sonraki aşamada bazı düzeltmeler ve relative_speed_index hesaplaması raporlanmıştır.
4. **CSV/SQL:** Kullanıcının söz ettiği rapor biçimli CSV bu arşivde yoktur; önerilen normalize şema henüz CSV üzerinden doğrulanmış değildir.
5. **Model doğrulama:** Zaman bazlı backtest, calibration ve çoklu koşu regression testleri gereklidir.

## Durum dili
Sohbet içinde “başarılı” olarak raporlanan script/test sonuçları, kaynak kodu ve veri tabanı tekrar çalıştırılmadan üretim doğrulaması sayılmaz.
