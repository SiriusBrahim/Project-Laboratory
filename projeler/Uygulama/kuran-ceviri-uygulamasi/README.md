# Kur’an Çeviri Uygulaması

- Kaynak: 1 Gemini sohbeti / 2 mesaj — 21.07.2026
- Durum: Kişisel kullanım öncelikli çeviri/karar destek aracı fikri

## Kullanıcı tarafından tarif edilen kapsam
Arapça bilmeyen kullanıcının Kur’an ayetlerini kelime düzeyinde inceleyebilmesi için Arapça kelimeler ile birden fazla olası Türkçe anlamın eşleştirildiği sözlük havuzu; ayet/cümle geldiğinde her kelimenin olası anlamlarının seçilebilir gösterilmesi; bağlam ve sure bütünlüğüne göre uygun anlamı önerecek AI desteği.

İlk hedef kişisel kullanım ve konforlu çeviri akışıdır. Onaylanan ayet çevirileri ilgili surenin dosyasına otomatik kaydedilmeli; düzenleme yapıldığında aynı sure dosyası güncellenmelidir. Gelişmiş sürümü yayımlamak sonraki olasılık olarak ifade edilmiştir.

## Belgeler
- [Mevcut durum](CURRENT_STATUS.md) · [Kararlar](DECISIONS.md) · [Zaman çizelgesi](TIMELINE_VE_KARARLAR.md)
- [Ayrıntılı sentez](sources/DETAILED_SOURCE_SYNTHESIS.md) · [Gemini kaynak indeksi](sources/gemini-source-index.md)

## Açık sınırlar
Sözlük veri kaynağı, Arapça morfoloji çözümleme yöntemi, AI modeli, sure dosya biçimi, çeviri doğrulama/uzman incelemesi ve teknik yığın kararlaştırılmamıştır. Gemini'nin önerdiği JSON, SQLite/PostgreSQL, Streamlit, FastAPI veya belirli sözlükler kullanıcı kararı değildir.
