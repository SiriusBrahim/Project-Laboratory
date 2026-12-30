# Kitap Parçaları Arşivi — Proje Geçmişi

## Kaynak ve kapsam kronolojisi

### 2026-10-23 — İlk PDF metin arşivi fikri

- Gemini kaydı: `2026-10-23_metin-metnin-teknik.md` — 2 mesaj.
- ChatGPT sohbeti: **Uygulama Planı**
- Conversation ID: `6adbcbee-3564-83ed-b981-e7223a50cb79`
- Kaynak: `conversations-001.json`
- Mesaj kaydı: 8 (2 kullanıcı, 6 asistan).
- Kullanıcı, farklı kitaplardan e-posta yoluyla edindiği yaklaşık 1.000 kısa metin parçasını PDF olarak indirdiğini ve bunların teknik/içerik kimliklerini otomatik çıkarmak için basit bir program istediğini belirtti.
- Öncelik, dosya metadata'sından öte anlamsal ve içeriksel kimlikti: metin türü/yapısı, varlık ve kavramlar, ana fikir, temalar, üslup/atmosfer ve metinler arası ilişki keşfi.
- İlk asistan planında LLM, embedding ve vektör arama gibi seçenekler önerildi. Bunlar o tarihte asistan önerisiydi; kullanıcı tarafından kesin teknoloji kararı olarak onaylanmış değildi.

### 2026-10-23 — CineTrack'e aktarılan çapraz fikir

Aynı sohbet içinde kullanıcı, “ilişki keşfi” fikrinin CineTrack'e uyarlanmasını istedi. Bu yan kol film/seri ilişki keşfi ve kişisel film zevkiyle bağlantılıdır; PDF arşivinin ürün kapsamı değildir. İlgili içerik CineTrack / Cinethos bağlamında çapraz kaynak olarak değerlendirilir, PDF motorunun doğrudan gereksinimi sayılmaz.

### 2026-12-30 — Bağımsız, AI/LLM'siz genel amaçlı motor vizyonu

- Kullanıcı, projeyi yaklaşık 1.000 PDF'lik kişisel koleksiyonun ötesinde genel amaçlı belge işleme ve bilgi keşfi uygulaması olarak geliştirmeyi onayladı.
- Temel ilke: sınıflandırma, arama ve ilişki keşfi çekirdeğinde üretken AI/LLM kullanmamak; açıklanabilir deterministik ve istatistiksel NLP yöntemleriyle yüksek başarı hedeflemek.
- Projenin Antik Bilgi Ağı'ndan bağımsız kalması; ileride ihtiyaç olursa ona alan-özel adaptör sağlaması kabul edildi.
- TF-IDF, BM25, n-gram, sözlük/ontoloji, istatistiksel sınıflandırma ve grafik algoritmaları teknik adaylardır; kesin seçim değildir.
- Bu güncel kullanıcı kararı, 2026-10-23 tarihli LLM/embedding önerilerinin yerine geçer.

Doğrudan dışa aktarım kaynak toplamı: Gemini 1 sohbet / 2 mesaj; ChatGPT 1 sohbet / 8 mesaj; toplam **2 sohbet / 10 mesaj**.

## Proje olgunluk durumu

Proje şu an vizyon, mimari ve kaynak sentezi aşamasındadır. Çalışan uygulama, kod tabanı, test kümesi, OCR hattı, indeks veya performans sonucu bu arşiv kaydından doğrulanmamıştır.
