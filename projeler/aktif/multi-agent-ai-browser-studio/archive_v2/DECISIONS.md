# AI Agent Browser Studio — Kararlar ve Karar Sınırları

## Kullanıcı tarafından ifade edilmiş gereksinimler

- Kullanıcının kendi web AI hesapları üzerinden, API anahtarı gerektirmeyen çalışma hedefi.
- Farklı AI sistemlerinin yanıtlarını birbirine aktararak tartışma ve karşılaştırma yapabilme.
- AI yanıtlarını yerel kod blokları/dosya iş akışına bağlama.
- Birden fazla AI ajanının ardışık rol paylaşımıyla planı geliştirmesi.
- Mimar → Denetçi → Başmühendis şeklinde üç aşamalı plan iyileştirme.
- Manuel ve otomatik yürütme seçenekleri.
- Ajan aşamalarının çıktılarını sürümlü dosyalar olarak saklama.
- Kod değişikliklerini kullanıcı onayıyla yerel dosyalara uygulama.

## Birleşik ürün kararı (30.12.2026)

AI Debate Hub ve AI Kodlama Tarayıcısı tek ürün olarak yönetilir:
1. **Debate modu:** AI'lar arası yanıt aktarımı, tartışma ve çapraz değerlendirme.
2. **Coding Studio modu:** Yerel dosya bağlamı, çok aşamalı ajan orkestrasyonu, plan sürümleme ve onaylı kod uygulama.

Eski proje adları ayrı ürün veya ayrı kanonik klasör olarak sürdürülmez.

## Ajan rolleri

1. **Mimar / Planlayıcı:** İlk proje planını oluşturur.
2. **Denetçi / Eleştirmen:** Eksik, hata, güvenlik ve iyileştirme alanlarını bulur.
3. **Başmühendis / Geliştirici:** Planı edge-case ve dosya ağacıyla olgunlaştırır.

Rol adları ve işlevleri kaynakta tartışılmıştır; sağlayıcı/model atamaları kesinleştirilmemiştir.

## Asistan önerisi; kullanıcı kararı değildir

- Electron, Tauri, React/Vanilla JS, WebContentsView, DOM gözlemi, MutationObserver, Turndown, clipboard ve belirli selector stratejileri teknik önerilerdir.
- Oturum çerezleri, User-Agent değişikliği veya web arayüzü otomasyonu uygulanmış/doğrulanmış değildir.
- Üç ayrı WebContentsView gibi belirli bir uygulama mimarisi onaylanmış nihai karar değildir.

## Açık kararlar

- Ürün masaüstü kabuğu mu, mevcut tarayıcıya eşlik eden uygulama mı olacak?
- Debate ve Coding Studio aynı konuşma/ajan oturumunu paylaşacak mı?
- Sağlayıcı adaptörleri ve kullanıcı oturumları nasıl yönetilecek?
- Yerel dosya izinleri, diff, geri alma, atomik yazma ve yedekleme modeli nasıl tasarlanacak?
- Manuel/otomatik modların güvenlik sınırları nasıl belirlenecek?
- Web hizmetlerinin kullanım koşulları ve otomasyon kısıtları nasıl karşılanacak?
