# AI Kodlama Tarayıcısı — Ayrıntılı Kaynak Sentezi

## Ana kaynak

- Platform: Gemini.
- Kaynak dosyası: 2026-11-16_yapay-plan-tarayici.md.
- Sohbet URL/ID: https://gemini.google.com/app/43af6e538a2d3bed.
- Tarih: 2026-11-16 – 2026-11-18.
- Toplam: **1 doğrudan sohbet / 4 mesaj**.

## Kullanıcı ihtiyacının ayrıntısı

Kullanıcı, ücretsiz web tabanlı AI hizmetlerini kendi oturumlarıyla ve API anahtarı kullanmadan kodlama yardımına bağlayan kişisel bir tarayıcı/masaüstü çalışma alanı istedi. Bunun içinde yerel proje dosyaları, kod editörü, AI yanıtlarından kod bloklarını yakalama ve seçili yerel dosyaya kontrollü uygulama fikri bulunur.

İkinci kullanıcı mesajı, basit bir AI panelinden çoklu ajan orkestrasyonuna geçişi açıkça tarif eder:
- İlk ajan ham proje fikrinden plan üretir.
- İkinci ajan plandaki eksik, hata ve geliştirmeleri bulur.
- Üçüncü ajan planı daha ileri bir seviyeye taşır.
- Adımlar manuel veya otomatik çalıştırılabilmelidir.

Sonraki kullanıcı mesajları, tam uygulama planını Google AI Studio ile oluşturma ve üretilen planı iyileştirme üzerinedir.

## Önerilen tasarım öğeleri

Gemini'nin konuşmada sunduğu mimari öneriler:
- Electron, Tauri veya Python + PySide6/PyQtWebEngine gibi masaüstü kabukları.
- Kalıcı kullanıcı oturumları ve birden fazla AI web görünümü.
- DOM gözlemcisiyle prompt gönderimi ve yanıtın tamamlandığını anlama.
- Kod bloğu çıkarımı, diff ve kullanıcı onaylı dosya yazımı.
- Üç rollü ajan hattı, manuel/otomatik mod, plan_v1/plan_v2/plan_final gibi sürümlü plan dosyaları.
- Retry/timeout, hata toparlama ve platforma özgü selector dosyaları.

Bunlar konuşmada tartışılan asistan tavsiyeleridir; kullanıcının nihai teknoloji seçimi veya tamamlanmış kodu değildir.

## Yakın fakat ayrı ürün

AI Debate Hub sohbeti, ChatGPT ve Gemini'nin kullanıcı adına birbirinin yanıtını aldığı bir tartışma konsolu ister. Buradaki proje kodlama planı ve yerel dosya uygulama aracıdır. İkisi oturum açılmış AI web sitelerini kullanma bakımından benzerdir; kullanıcı tarafından aynı uygulama olarak tanımlanmamıştır.

## İlişkili araştırma, ana sayıya dahil değil

- 2026-10-03_ollama-github-alan.md — 1 Gemini mesajı; bilgisayarda az yer kaplayan yerel AI model/çalıştırıcı araştırması.
- 2026-10-17_ucretsiz-ollama-openrouter.md — 2 Gemini mesajı; ücretsiz OpenRouter ve yerel kodlama AI aracı araştırması.

Bu kayıtlar ürünün doğrudan gereksinimlerini tanımlamaz ve bu sentezin ana sohbet sayısına dahil edilmez.

## Açık noktalar

Uygulamanın gerçek masaüstü kabuğu, model/sağlayıcı sayısı, web otomasyonu yöntemleri, ajan çıktısı formatı, güvenlik modeli ve test/dağıtım süreci belirlenmemiştir. AI Studio planı ve kodu kaynak dışa aktarımında yoktur.
