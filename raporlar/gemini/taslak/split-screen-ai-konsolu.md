# Split-Screen Çoklu Yapay Zeka Tartışma ve Aktarım Konsolu — Taslak İnceleme Raporu

- **İnceleme Tarihi:** 26 Aralık 2026
- **Proje Adı:** Split-Screen Çoklu Yapay Zeka Tartışma ve Aktarım Konsolu (`split-screen-ai-konsolu`)
- **Kaynak README Yolu:** `projeler/taslak/split-screen-ai-konsolu/README.md`
- **Önceki Baz Commit:** Yok (İlk baz çizgisi incelemesi)
- **İncelenen Diff Kapsamı:** Yok (`project-changes.patch` bazında değişiklik/commit farkı bulunmamaktadır)
- **Bağlam Sınırı:** Sadece README tabanlı konsept analizi; kod, script veya ikili varlıklar incelenmemiştir.

### Önceki İncelemeden Devralınan Durum
Bu çalışma, proje için gerçekleştirilen **ilk baz çizgisi incelemesidir**. Daha önceden üretilmiş bir Gemini raporu veya durum kaydı bulunmamaktadır. Dolayısıyla önceki dönemden devralınan doğrulanmış bulgu, çözülen veya devam eden madde yer almamaktadır; tüm analizler mevcut README içeriğindeki konsept ve işlevsellik tanımlarına dayanmaktadır.

## 1. Teknik Mimari
- **Belgelenen Mevcut Mimari:** Proje, tarayıcı ortamında (Chrome Uzantısı veya Web Konsolu) birden fazla yapay zeka modelinin (farklı sağlayıcılar veya API uç noktaları) eş zamanlı olarak konumlandırıldığı, bölünmüş ekran (split-screen) arayüzü üzerinden karşılıklı veri alışverişi, argüman üretimi, eleştiri ve görev devri (handoff) yapmasını öngören bir konsept mimaridir.
- **Önerilen Bileşenler ve Sorumlulukları:**
  - *Bölünmüş Ekran Arayüz Yöneticisi (Split-Screen UI Controller):* Ekranı dikey veya yatay olarak bağımsız panellere bölerek her panele farklı bir LLM oturumunun bağlanmasını ve eşzamanlı render edilmesini sağlayan frontend katmanı.
  - *Orkestrasyon ve Mesaj Yönlendirme Motoru (Orchestration & Routing Engine):* LLM'ler arası diakronik akışı yöneten, bir modelin çıktısını alıp diğer modele bağlam (context) olarak aktaran, otomatik tur (turn-taking) ve hakem (moderator) mekanizmalarını işleten çekirdek modül.
  - *API Entegrasyon ve Sağlayıcı Adaptörleri (Provider Adapters):* OpenAI, Anthropic, Google Gemini ve yerel LLM (Ollama vb.) API'leri ile standartlaştırılmış bir arayüz üzerinden iletişim kuran adaptör katmanı.
  - *Oturum ve Hafıza Yönetimi (Session & State Store):* Tartışma geçmişini, tur loglarını ve görev devri kararlarını yerel depolamada (`IndexedDB` veya `chrome.storage`) saklayan kalıcılık modülü.
- **Veri Akışı ve Entegrasyon Noktaları:** Kullanıcı ana promptu girer; Orkestrasyon Motoru promptu Model A'ya iletir. Model A'nın yanıtı yakalanarak Model B'nin panele giriş girdisi olarak formatlanır (eleştiri/geliştirme modu). Model B'nin çıktısı kullanıcıya ve/veya döngüsel olarak tekrar Model A'ya yönlendirilir.
- **Risk Değerlendirmesi:**
  - *Ölçeklenebilirlik & Performans:* Eşzamanlı birden fazla LLM API çağrısının tarayıcı performansına ve ağ bant genişliğine bindirdiği yük yüksek olabilir.
  - *Güvenilirlik & Senkronizasyon:* Asenkron API yanıt sürelerinin farklı olması durumunda tur atlama veya kilitlenme (race conditions) riskleri mevcuttur.
  - *Güvenlik & Gizlilik:* API anahtarlarının istemci tarafında güvenli saklanması ve CORS/kimlik doğrulama yönetimi kritik risk unsurudur.
- **Etiketleme:** Belgelenen tüm unsurlar konsept aşamasındadır; teknik altyapı kod tabanı üzerinden doğrulanmamıştır.

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar
- **Frontend Çatısı:**
  - *Araç/SDK:* React 18+ / TypeScript veya Svelte + Tailwind CSS.
  - *Amaç:* Yüksek performanslı, esnek ve dinamik bölünmüş pencere bileşenleri (Resizable panes) oluşturmak.
  - *Lisans/Maliyet:* MIT, ücretsiz.
  - *Entegrasyon Riski:* Düşük; modern web ekosisteminde standart.
- **Tarayıcı Uzantısı Altyapısı:**
  - *Araç/SDK:* WXT (Web Extension Tools) veya Plasmo Framework.
  - *Amaç:* Chrome/Firefox tarayıcı uzantısı olarak sorunsuz derleme, manifest v3 uyumluluğu ve arkaplan servis işçi yönetimi.
  - *Lisans/Maliyet:* MIT, ücretsiz.
  - *Entegrasyon Riski:* Manifest V3 kısıtlamaları (cross-origin fetch, service worker yaşam döngüsü) dikkat gerektirir.
- **LLM İletişim ve Akış Kütüphaneleri:**
  - *Araç/SDK:* Vercel AI SDK veya LangChain.js (hafifletilmiş istemci modülleri).
  - *Amaç:* Farklı AI sağlayıcılarının streaming (akışlı) yanıtlarını tek tip arayüzle yönetmek.
  - *Lisans/Maliyet:* MIT, ücretsiz.
  - *Entegrasyon Riski:* Büyük paket boyutları uzantı performansını etkileyebilir; hafif wrapper'lar tercih edilmelidir.
- **Doğrulama Notu:** Güncel sürüm ve kütüphane uyumlulukları canlı olarak doğrulanmamıştır.

## 3. Özellik Listesi ve Geliştirme Yol Haritası
- **Faz 1: MVP (Minimum Viable Product)**
  - *Teslim Çıktısı:* Temel 2'li bölünmüş ekran arayüzü, iki farklı API anahtarı (örn. OpenAI ve Gemini) girişi ve manuel mesaj iletim konsolu.
  - *Kabul Kriteri:* Kullanıcının aynı anda iki panele prompt gönderebilmesi ve yanıtları yan yana görebilmesi.
- **Faz 2: Sonraki Fazlar (Otomatik Tartışma ve Görev Devri)**
  - *Teslim Çıktısı:* LLM A'nın çıktısını LLM B'ye otomatik aktarma (handoff), tur tabanlı tartışma döngüsü ve moderatör özet paneli.
  - *Kabul Kriteri:* İki modelin en az 3 tur boyunca kullanıcı müdahalesi olmadan birbirine yanıt üretmesi ve ortak bir sentez raporu sunması.
- **Faz 3: İleri Seviye (Uzantı Entegrasyonu ve Hafıza)**
  - *Teslim Çıktısı:* Chrome uzantısı olarak paketleme, oturum kaydetme (`IndexedDB`), şablon prompt kütüphanesi.
  - *Kabul Kriteri:* Tarayıcı kapatılıp açıldığında eski tartışma oturumlarının tam olarak geri yüklenmesi.

## 4. Rakip Uygulamalar ve Benzer Projeler
- **Referans Kategorisi:** Çoklu LLM karşılaştırma araçları (ChatHub, Poe, Vercel Playground).
- **Örtüşen Yönler:** Aynı ekranda birden fazla yapay zeka modeline soru sorma ve yanıtları karşılaştırma.
- **Ayrışan Yönler:** ChatHub gibi araçlar genellikle statik karşılaştırma sunarken; bu konsol modellerin *birbiriyle canlı tartışmasını, birbirini eleştirmesini ve görev devri yapmasını (multi-agent debate & handoff)* hedefler.
- **Doğrulama Notu:** Canlı pazar araştırması yapılmamıştır; mevcut pazar bilgileri genel yazılım ekosistemindeki bilinen araçlara dayanmaktadır.
- **İleride Doğrulanması Gereken Araştırma Soruları:** Çoklu ajanlı diyaloglarda token maliyeti optimize edilebilir mi? Kullanıcı müdahalesi olmadan çalışan döngüler güvenlik açıklarına yol açar mı?

## 5. Eksik Noktalar ve Potansiyel Sorunlar
- **API Maliyeti ve Kota Riski:** Otomatik tartışma döngüleri (multi-turn loops) çok hızlı bir şekilde çok yüksek token tüketimine ve maliyete yol açabilir. (Olasılık: Yüksek, Etki: Yüksek | Azaltma: Maksimum tur sınırı ve token sayacı | Doğrulama: Token kullanım loglama modülü).
- **Sonsuz Döngü / Hallüsinasyon Kısır Döngüsü:** Modellerin birbirini onaylaması veya anlamsız bir tartışma döngüsüne girmesi. (Olasılık: Orta, Etki: Orta | Azaltma: Hakem (Moderator) LLM katmanı eklemek | Doğrulama: Tartışma yakınsama testleri).
- **Güvenlik ve API Anahtarı Sızıntısı:** İstemci tarafında depolanan API anahtarlarının güvenliği. (Olasılık: Orta, Etki: Yüksek | Azaltma: Şifrelenmiş local storage kullanımı | Doğrulama: Güvenlik denetimi).
- **Bilinmeyenler:** Sağlayıcı API rate-limit sınırlarının asenkron çağrılarda nasıl yönetileceği.

## 6. Geliştirmeye Hazır mı? (Hazırlık Skoru)
- **Karar:** Ön Araştırma Gerekli
- **Hazırlık Skoru:** 45 / 100
- **Puanın Gerekçesi:** Konsept son derece yenilikçi ve net bir probleme odaklanıyor; ancak teknik mimari detayları, API maliyet kontrol mekanizmaları ve güvenlik standartları henüz kod düzeyinde tasarlanmamıştır.
- **Kararın Nedeni:** Kod tabanı bulunmamakta ve mimari gereksinimler saf konsept aşamasındadır.
- **En Küçük Anlamlı Sonraki Adım:** Temel UI wireframe tasarımı ve iki farklı LLM API'sini (örn. OpenAI ve Anthropic SDK) tarayıcı içinde asenkron koşturan minik bir PoC (Proof of Concept) prototip kodunun yazılması.
- **Beklenen Çıktı:** Çalışır durumda basit bir split-screen API test betiği veya React bileşeni.
- **Tamamlanma Ölçütü:** İki farklı modelden gelen yanıtların aynı ekranda yan yana asenkron olarak görüntülenmesi.
