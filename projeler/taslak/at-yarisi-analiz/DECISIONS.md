# At Yarışı Analiz Programı — Kararlar ve Kaynak Ayrımı

## Kullanıcının açıkça belirttiği hedef ve tercihler

- Geçmiş yarış verilerinden gelecekteki yarış için kazanma olasılığı en yüksek atı tahmin etmek.
- Yarış verisini tarih → hipodrom → koşu → at hiyerarşisiyle tutmak; aynı gün birden fazla hipodrom ve koşu olabileceğini hesaba katmak.
- Atın yaş, sıklet, jokey, derece, ganyan, AGF, start, fark, çıkış ve HP gibi geçmiş/yarış verilerini sonraki performans değerlendirmelerinde hafızada tutmak.
- Önceki yarıştan sonraki yarışa kadar geçen dinlenme/çalışma süresini performans bağlamına dahil etmek.
- Atları yalnızca mutlak ölçütlerle değil, aynı yarıştaki rakiplerine göre de değerlendirmek.
- 13.02.2026 10:02: **ROI ve bahis optimizasyonu değil, yalnızca tahmin odaklı sistem.** Sohbetteki önceki asistan ROI/EV önerileri bu kullanıcı tercihinin yerine geçmez.
- Yeni kayıt geldiğinde tüm veriyi baştan indirmek yerine son iki günden başlayarak güncellemek.
- Canlı tahmin çıktısında yalnızca günün global tek favorisi/sürprizi değil, her hipodromdaki her koşu için ayrı favori ve sürpriz sonucu beklemek.

## Asistan önerisi olup kullanıcı kararı olmayanlar

- Logistic Regression, XGBoost, LightGBM Ranker, belirli feature listeleri ve SQL tablo taslakları asistan önerileridir; kullanıcı bunların hepsini nihai mimari olarak seçmedi.
- CSV için önerilen ilişkisel SQL şeması, ek dosyanın gerçek kolonları görülmeden doğrulanmış kabul edilmez.

## Değişen / açık kalan tercihler

- Veri kaynağı Liderform, üçüncü taraf TJK API ve TJK resmi sonuç sayfası arasında değişmiştir; nihai ve kullanım koşulları doğrulanmış sağlayıcı belirlenmemiştir.
- İlk 20 gün hedefi, 200 gün ve daha geniş tarih aralıklarıyla genişlemiştir; nihai tarih kapsamı açık kalmıştır.
- Son iki günlük artımlı güncelleme isteği kullanıcı gereksinimidir; uygulandığına dair bağımsız kod/veritabanı kanıtı yoktur.
- Her yarış için ayrı tahmin sunumu istenmiştir; 14.02.2026'da raporlanan tek favori/tek sürpriz problemi çözülmemiştir.
