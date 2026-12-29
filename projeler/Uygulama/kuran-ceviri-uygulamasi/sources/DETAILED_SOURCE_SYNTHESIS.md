# Kur’an Çeviri Uygulaması — Ayrıntılı Kaynak Sentezi

## Kaynak kapsamı
- Platform: Gemini
- Tarih: 21.07.2026
- Kimlik: `https://gemini.google.com/app/cc8c4081f251930b`
- Ham dosya: `2026-07-21_kelime-arapca-yapay.md`
- ZIP metadata: 2 mesaj

## Kullanıcının tarif ettiği sistem
1. Kullanıcı Kur’an çevirisi yapmak istiyor ancak Arapça bilmediğini belirtiyor.
2. Arapça kelimelerin olası Türkçe anlamları önceden saklanmalı; bir kelime birden çok Türkçe anlamla eşleşebilmelidir.
3. Ayet/cümle geldiğinde kelimeler çözümlenmeli ve çok anlamlı kelimelerin karşılıkları seçilebilir gösterilmelidir.
4. AI, cümlenin gramer yapısı ve surenin bağlamını dikkate alarak uygun anlamı seçmeye yardımcı olmalıdır.
5. İlk ürün kişisel kullanım için konforlu bir çalışma aracı olmalıdır.
6. Onaylanan ayet çevirisi aktif sure dosyasına otomatik yazılmalı; değişiklikte aynı dosya güncellenmelidir.
7. Daha gelişmiş sürümü yayımlamak sonraki olasılık olarak kalır.

## Asistan önerileri — karar değildir
Gemini; kök/kalıp verisi, tokenization, Corpus Coranicum ve sözlük veri kümeleri, ayet karşılaştırması, Python backend, SQLite/PostgreSQL, React, Streamlit ve JSON dosya modeli önerir. Kullanıcı bunlardan birini kesinleştirmemiştir.

## Kanıt ve doğruluk sınırı
Bu tek fikir sohbetidir; uygulama kodu, veri seti, model, meal çıktısı veya doğrulanmış çeviri süreci içermez. Arapça morfoloji ve bağlam yorumunun doğruluğu, çeviri kalite ölçütleri ve uzman kontrolü tanımlanmamıştır.
