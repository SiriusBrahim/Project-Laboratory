# AI Agent Browser Studio

- Eski adlar: AI Kodlama Tarayıcısı, AI Debate Hub
- Kategori: Uygulama
- Aşama: Erken ürün konsepti ve teknik mimari tasarımı
- Doğrudan kaynak: 3 Gemini sohbeti / 9 mesaj (21.10.2026 ve 16–18.11.2026)
- İlişkili keşif: 2 Gemini sohbeti / 3 mesaj (03.10 ve 17.10.2026); doğrudan gereksinim sayımına dahil değildir.

## Birleşik ürün amacı

Kullanıcının kendi web hesaplarıyla eriştiği farklı AI sistemlerini tek bir masaüstü/tarayıcı çalışma ortamında bir araya getirmek. Sistem hem AI'ların birbirlerinin yanıtlarını tartışıp değerlendirdiği bir AI Debate alanı hem de bu etkileşimi yerel proje dosyalarına ve çok aşamalı geliştirme sürecine bağlayan bir Coding Studio sunar.

İki çalışma modu:
1. **Debate modu:** Bir AI'ın yanıtını diğerine aktararak karşı görüş, eleştiri ve çapraz değerlendirme almak.
2. **Coding Studio modu:** Yerel proje dosyaları üzerinde görev yürütmek; Mimar → Denetçi → Başmühendis aşamalarında planı olgunlaştırmak, kod değişikliklerini diff/önizleme ve kullanıcı onayıyla uygulamak.

## Coding Studio için doğrulanmış kullanıcı gereksinimleri

- API anahtarı gerektirmeyen, kullanıcının kendi AI web hesaplarıyla çalışma hedefi.
- Yerel proje dosyaları ve kod bloklarıyla çalışma.
- Birden fazla AI ajanının sırayla aynı proje fikrini geliştirmesi.
- Mimar, Denetçi ve Başmühendis rollerinden oluşan üç aşamalı planlama hattı.
- Manuel ve otomatik çalışma seçenekleri.
- Plan sürümlerinin dosya olarak korunması (plan_v1, plan_v2, plan_final).
- AI çıktılarının kullanıcı onayıyla yerel dosyalara uygulanması.

## Mimari sınırı

Electron, WebContentsView, DOM gözlemi, MutationObserver, Markdown çıkarımı, retry/timeout ve benzeri teknikler konuşmalarda önerilmiştir; kesinleşmiş teknoloji kararları veya çalışan özellikler değildir. AI sağlayıcılarının web oturumlarını otomatikleştirmek platform kullanım koşulları, güvenlik ve kararlılık açısından ayrıca değerlendirilmelidir.

## Kaynak eşlemesi

- AI Debate: 21.10.2026 tarihli 2 Gemini sohbeti / 5 mesaj.
- Coding Studio: 16–18.11.2026 tarihli 1 Gemini sohbeti / 4 mesaj.
- İlişkili keşif: 03.10 yerel AI arayışı (1 mesaj) ve 17.10 OpenRouter/yerel kodlama araçları (2 mesaj); doğrudan ürün gereksinimi sayılmaz.

## Kanonik klasör ve eski adlar

Birleşik ürün ai-kodlama-tarayicisi klasöründe tutulur. AI Debate Hub ve AI Kodlama Tarayıcısı ayrı proje kökleri değil, birleşik ürünün eski adları/kaynak dönemleridir.

## Kanıt sınırı

Canvas'ın oluşturulmasına ilişkin sohbet kaydı vardır; güncel Canvas içeriği, AI Studio planı, uygulama kodu, derlenebilirlik, web otomasyonu, test veya dağıtım bağımsız olarak doğrulanmamıştır.


## Ek dosya ve Canvas provenansı

- [Ek/harici dosya manifesti](sources/EXTERNAL_SOURCES.md) — Gemini Canvas içeriği, AI Studio planı ve uygulama kaynak kodu bu arşiv kopyasında bulunmamaktadır.


### Library'de görülen benzer adlı not

31.12.2026 Library kontrolünde `ai_studio_code (1).txt` adlı 4.213 B'lık bir metin dosyası görüldü (SHA-256: `dcf17bc8045276f29d058a2199a349f344c8a8f2503621db05dc0698a159d3f1`; Library file ID: `file_000000007b0881f4ba117f3996b66ec5`). İçerik 33 satırlık bir **Multi-Agent AI Browser Studio (Electron)** mimari şemasıdır; çalıştırılabilir uygulama kaynak kodu değildir. Dosya adı ve ürün başlığı, incelenen `conversations-001` dışa aktarım dosyalarında bulunmadı. Bu nedenle dosyanın bu proje sohbetlerine ait olduğu doğrulanmamış, kaynak kodu veya Canvas export'u olarak sayılmamıştır. Gemini Canvas içeriği, AI Studio planı ve gerçek Coding Studio kodu hâlâ bekleyen artefaktlardır.
