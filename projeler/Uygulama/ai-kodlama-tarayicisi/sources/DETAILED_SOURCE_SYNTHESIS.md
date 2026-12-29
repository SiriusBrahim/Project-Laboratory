# AI Agent Browser Studio — Ayrıntılı Kaynak Sentezi

## Doğrudan kaynak kapsamı

Birleşik ürünün iki eski proje kaynağı vardır:
- **AI Debate Hub:** 21.10.2026 tarihli 2 Gemini sohbeti / 5 mesaj.
  - 2026-10-21_chatgpt-gemini-chrome.md — 4 mesaj.
  - 2026-10-21_debate-adli-gemini.md — 1 mesaj.
- **AI Kodlama Tarayıcısı:** 16–18.11.2026 tarihli 1 Gemini sohbeti / 4 mesaj.
  - 2026-11-16_yapay-plan-tarayici.md — 4 mesaj.
- **Toplam: 3 doğrudan Gemini sohbeti / 9 mesaj.**

## Modül A — AI Debate

Kullanıcı, özellikle ChatGPT ve Gemini gibi farklı AI sistemlerinin yanıtlarını karşılıklı aktararak tartışma/karşılaştırma deneyimi oluşturma fikrini ele aldı. Chrome ve AI web arayüzlerinin birlikte kullanımı konuşma bağlamının parçasıdır. İkinci kayıt AI Debate Hub adlı Gemini Canvas oluşturma kaydıdır.

Kaynaklar:
- 2026-10-21_chatgpt-gemini-chrome.md — Gemini, 4 mesaj.
- 2026-10-21_debate-adli-gemini.md — Gemini, 1 mesaj.

## Modül B — Coding Studio ve çoklu ajan iş akışı

Kullanıcı, ücretsiz web tabanlı AI hizmetlerini kendi oturumlarıyla ve API anahtarı kullanmadan kodlama yardımına bağlayan kişisel bir tarayıcı/masaüstü çalışma alanı istedi. Yerel proje dosyaları, kod editörü, AI yanıtlarından kod bloklarını yakalama ve seçili yerel dosyaya kontrollü uygulama fikri bulunur.

Üç aşamalı ajan akışı:
1. İlk ajan ham proje fikrinden plan üretir.
2. İkinci ajan plandaki eksik, hata ve geliştirmeleri bulur.
3. Üçüncü ajan planı ileri seviyeye taşır.
4. Adımlar manuel veya otomatik çalıştırılabilir.
5. Plan sürümleri (plan_v1, plan_v2, plan_final) saklanır; kod değişiklikleri kullanıcı onayıyla uygulanır.

Ana kaynak: Gemini, 2026-11-16_yapay-plan-tarayici.md, 16–18.11.2026, 4 mesaj. Sohbet URL/ID: https://gemini.google.com/app/43af6e538a2d3bed.

## Birleşik ürün yorumu

İki fikir aynı ürün çatısı altında iki çalışma modu olarak yönetilir. Debate modu AI'lar arası eleştiri/yanıt döngüsünü sağlar; Coding Studio bu tür çoklu-AI etkileşimini proje planlama, kod inceleme ve yerel dosya değişikliklerine taşır. Ortak sağlayıcı/oturum katmanı ve modlar arası bağlam paylaşımı mantıklı bir birleşik ürün yönüdür; ancak bunların uygulama mimarisi henüz belirlenmemiştir.

## Teknik öneriler — kullanıcı kararı değildir

Gemini'nin önerileri arasında Electron, Tauri veya Python + PySide6/PyQtWebEngine; kalıcı web oturumları; DOM gözlemcisi; Markdown çıkarımı; kod bloğu yakalama; diff ve kullanıcı onaylı dosya yazımı; retry/timeout ve platforma özel selector katmanı bulunur. Bunlar nihai teknoloji seçimi veya tamamlanmış özellik değildir.

## İlişkili keşif; doğrudan kaynak sayısına dahil değil

- 2026-10-03_ollama-github-alan.md — 1 Gemini mesajı; yerel model/çalıştırma ortamı araştırması.
- 2026-10-17_ucretsiz-ollama-openrouter.md — 2 Gemini mesajı; ücretsiz OpenRouter ve yerel kodlama AI araçları.

Bu iki kayıt alan araştırmasıdır; birleşik ürünün doğrudan gereksinim kaynağı sayılmaz.

## Kanıt sınırı ve açık noktalar

Gemini Canvas'ın güncel içeriği, AI Studio tarafından üretilen plan ve uygulama kaynak kodları mevcut dışa aktarımda yoktur. Çalışan entegrasyon, otomasyon kararlılığı, platform uyumluluğu, build, test ve dağıtım doğrulanmamıştır. Web otomasyonunun hizmet koşulları ve oturum güvenliği ayrıca incelenmelidir.
