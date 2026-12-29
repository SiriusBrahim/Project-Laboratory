# AI Kodlama Tarayıcısı — Kararlar ve Karar Sınırları

## Kullanıcının açık gereksinimleri

- API anahtarı gerektirmeyen, kullanıcının kendi AI web hesapları üzerinden çalışan bir çözüm.
- AI yanıtlarını yerel kod blokları/dosya iş akışına bağlama.
- Birden fazla AI ajanının ardışık rol paylaşımıyla planı geliştirmesi.
- Manuel ve otomatik çalıştırma.
- Ajan aşamalarının çıktısını saklama ve gerektiğinde düzenleme.

## Kaynakta tanımlanan ajan rolleri

1. **Mimar / Planlayıcı:** İlk proje planını oluşturur.
2. **Denetçi / Eleştirmen:** İlk plandaki eksik, hata, güvenlik ve iyileştirme alanlarını bulur.
3. **Başmühendis / Geliştirici:** İkinci sürümü ileri seviye iyileştirmeler, edge-case ve dosya ağacıyla olgunlaştırır.

Bu rol adları örnek olarak konuşmada önerilmiştir; kullanıcı üç aşamalı işleyişi istemiştir, sağlayıcı/model atamaları kesinleştirilmemiştir.

## Asistan önerisi; kullanıcı kararı değildir

- Electron, React/Vanilla JS, WebContentsView, WebContentsView tabanlı üç ayrı oturum, Turndown, MutationObserver ve clipboard üzerinden yapıştırma gibi çözümler Gemini önerisidir.
- DOM otomasyonu, oturum çerezleri ve User-Agent değişikliği gibi ayrıntılar uygulanmış veya doğrulanmış değildir.
- Gemini'nin 5 teknik iyileştirme önerisi kullanıcı tarafından tek tek kabul edilmiş nihai mimari kararı sayılmaz.

## AI Debate Hub ile sınır

AI Debate Hub, iki AI'ın birbirine cevap aktardığı tartışma aracıdır. AI Kodlama Tarayıcısı ise yerel dosya sistemi, kod uygulama, plan sürümleri ve çok aşamalı geliştirme ajanlarına odaklanır. Aynı web-AI oturum yaklaşımı ortak olsa da farklı ürün hedefleridir.
