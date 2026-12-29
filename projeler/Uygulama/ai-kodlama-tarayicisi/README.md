# AI Kodlama Tarayıcısı / Multi-Agent AI Browser Studio

- Kategori: Uygulama
- Aşama: Erken ürün konsepti ve teknik mimari tasarımı
- Ana kaynak: 1 Gemini sohbeti / 4 mesaj (16–18.11.2026)
- İlişkili araştırma: yerel AI/kodlama araçları üzerine 2 ayrı Gemini sohbeti; bu mesajlar doğrudan ürün gereksinimi sayılmaz.

## Amaç

Kullanıcının kendi bilgisayarındaki proje dosyalarıyla API anahtarı gerektirmeden, web hesapları üzerinden eriştiği farklı yapay zekâları çok aşamalı kodlama ve planlama ajanları olarak kullanabileceği masaüstü tarayıcı/çalışma ortamı.

## Kaynakta açıkça belirtilen gereksinimler

- API gerektirmeyen, kullanıcının kendi web hesaplarıyla çalışan AI arayüzleri.
- Yerel proje dosyaları ve kod bloklarıyla çalışma.
- Birden fazla AI ajanının sırayla aynı proje fikrini geliştirmesi.
- Rol tabanlı sıra: ilk planı hazırlayan mimar, planı eleştiren/denetleyen ajan, son hâle getiren başmühendis.
- Otomatik ve adım adım manuel çalışma modu.
- Plan sürümlerinin dosya olarak korunması; örneğin plan_v1, plan_v2 ve plan_final.
- Ajan çıktılarının kullanıcı onayıyla yerel dosyalara uygulanması.

## Mimari taslakta tartışılanlar

Gemini; Electron, WebContentsView, DOM gözlemi, MutationObserver, Markdown çıkarımı, yerel dosya/diff yönetimi ve retry/timeout gibi teknik yaklaşımlar önermiştir. Bunlar kullanıcı tarafından seçilmiş nihai teknoloji kararları değil, teknik tasarım önerileridir.

## İlişkili fakat ayrı proje

21.10.2026 tarihli AI Debate Hub, ChatGPT ve Gemini arasında karşılıklı tartışma/cevap aktarımı içindir. Bu proje ise kodlama iş akışı, yerel dosyalar ve çok aşamalı ajan orkestrasyonuna odaklanır. Benzer API'siz tarayıcı yaklaşımına rağmen iki ürün birleştirilmemiştir.

## Belgeler

- [Mevcut durum](CURRENT_STATUS.md)
- [Proje geçmişi](PROJECT_HISTORY.md)
- [Kararlar](DECISIONS.md)
- [Sonraki adımlar](NEXT_STEPS.md)
- [Zaman çizelgesi](TIMELINE_VE_KARARLAR.md)
- [Ayrıntılı kaynak sentezi](sources/DETAILED_SOURCE_SYNTHESIS.md)
- [Kaynak referansı](sources/gemini-chatgpt-export-reference.md)
