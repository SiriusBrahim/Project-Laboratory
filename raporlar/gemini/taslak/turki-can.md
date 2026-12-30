# Türkî Can — Taslak Proje İnceleme Raporu

- **İnceleme Tarihi:** 30 Aralık 2026
- **Proje Adı:** Türkî Can (Dijital İllüstrasyon, Marka ve Beste Konsepti)
- **Kaynak README Yolu:** `projeler/taslak/turki-can/README.md`
- **Önceki Baz Commit:** Yok (İlk baz çizgisi incelemesi)
- **İncelenen Diff Kapsamı:** Bulunmuyor (İlk tarama)
- **Bağlam Sınırı:** İnceleme yalnızca `projeler/taslak/turki-can/README.md` dosyası ve `GEMINI.md` kuralları ile sınırlıdır. Kod tabanı, harici kaynaklar veya diğer proje dosyaları bu kapsamda incelenmemiştir.

### Önceki İncelemeden Devralınan Durum
Bu proje için daha önce yapılmış bir Gemini inceleme raporu veya durum kaydı (`raporlar/gemini/state/turki-can.json`) bulunmamaktadır. Bu rapor, projenin ilk baz çizgisi (baseline) incelemesini oluşturmaktadır.

---

## 1. Teknik Mimari

- **Belgelenen Mevcut Mimari:** 
  - `README.md` dosyasında teknik bir mimari, kod tabanı, veritabanı şeması veya altyapı bileşeni belgelenmemiştir. Proje tamamen bir konsept, kültürel kimlik ve yaratıcı tasarım taslağı aşamasındadır.
- **Önerilen Bileşenler ve Sorumlulukları:**
  - *Dijital Varlık Yönetimi (DAM) ve Medya Deposu:* İllüstrasyonlar, tipografik öğeler ve ses/beste dosyalarının versiyonlanarak saklandığı yapı.
  - *Marka Tasarım Sistemi (Design System):* Türkî motiflerden türetilen renk paletleri, tipografi kuralları ve görsel sembol dilinin tanımlandığı modüler şablon katmanı.
  - *Web / Sunum Arayüzü:* Konseptin, görsellerin ve işitsel demoların sergilendiği statik web portalı veya dijital galeri arayüzü.
- **Veri Akışı ve Temel Varlıklar:**
  - Kültürel motiflerin vektörel/dijital varlıklar olarak kaydedilmesi, beste ve ritim kayıtlarının ses formatlarında (WAV/MP3) metaveri ile ilişkilendirilmesi.
- **Risk Değerlendirmesi:**
  - *Ölçeklenebilirlik / Güvenilirlik / Güvenlik / Gözlemlenebilirlik:* Konsept aşamasında olduğu için teknik riskler henüz somutlaşmamıştır. Ancak yüksek çözünürlüklü dijital illüstrasyonlar ve ses dosyalarının depolanması ve web ortamında optimize sunumu ilerleyen aşamalarda performans ve bant genişliği riski oluşturabilir.
- **Etiketleme ve Gerekçelendirme:**
  - Konsept ve vizyon maddeleri *belgelenmiş gerçekler* (README verisi); mimari öneriler ise *AI önerileri* olarak ayrıştırılmıştır.

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar

- **Kategori Değerlendirmeleri:**
  - *Görsel ve Tasarım Araçları:* Figma (Tasarım sistemi ve tipografi kılavuzu), Vector/Raster editörleri (Illüstrasyon üretimi).
  - *Web Sunum Teknolojileri:* Astro veya Next.js (Statik site üretimi ve portfolyo sunumu için hafif ve performanslı çatı).
  - *Ses ve Müzik Üretim/Entegrasyon Araçları:* Web Audio API veya gömülü ses oynatıcı bileşenleri (beste ve ritim demoları için).
  - *Sürüm Kontrolü:* Git / GitHub (Konsept belgeleri, markdown manifestolar ve tasarım varlıklarının takibi için).
- **Maliyet, Lisans ve Entegrasyon Riskleri:**
  - Kullanılan açık kaynaklı kütüphaneler ve font/tipografi lisanslarının ticari/kültürel kullanım haklarının netleştirilmesi gerekir.
  - Güncel yazılım sürüm ve maliyet bilgileri canlı web araması yapılmadığı için doğrulanmamıştır; standart açık kaynak ekosistem varsayımlarına dayanmaktadır.
- **Erteleme Stratejisi:**
  - İlk aşamada karmaşık backend mimarileri veya veritabanı sistemleri yerine statik dokümantasyon ve medya barındırma altyapısı tercih edilerek gereksiz teknoloji şişirmesinden kaçınılmalıdır.

## 3. Özellik Listesi ve Geliştirme Yol Haritası

- **Önceliklendirme:**
  - **MVP (Minimum Viable Product):**
    - Marka adı, anlam çerçevesi ve anlatı manifestosunun son haline getirilmesi.
    - İlk temel görsel sembol setinin (ikon/motif) tasarlanması.
  - **Sonraki Fazlar (Phase 2):**
    - Dijital illüstrasyonlar için kapak ve afiş dilinin oluşturulması.
    - Geleneksel enstrüman tınılarıyla çağdaş düzenleme içeren ilk beste demosunun entegrasyonu.
  - **İleri Seviye (Phase 3):**
    - Görsel ve işitsel üretimler için kaynak, atıf ve kültürel bağlam notlarını içeren interaktif dijital arşiv portalı.
- **Teslim Çıktıları ve Kabul Kriterleri:**
    - *MVP Çıktısı:* `MANIFESTO.md` ve temel marka tasarım kılavuzu. Kabul kriteri: Paydaşlarca onaylanmış metin ve görsel dil.
- **Bağımlılıklar ve Doğrulama:**
    - Kültürel motiflerin doğruluğu için akademik/tarihsel kaynak taraması ön koşuldur.

## 4. Rakip Uygulamalar ve Benzer Projeler

- **Sınıflandırma ve Referanslar:**
  - README dosyasında doğrudan rakip veya spesifik benzer proje adı yer almamaktadır.
  - Etnik-çağdaş müzik projeleri, kültürel dijital arşiv girişimleri ve dijital illüstrasyon markaları genel bağlamda benzer kategoride değerlendirilebilir.
- **Örtüşen ve Ayrışan Yönler:**
  - *Örtüşen:* Geleneksel motiflerin dijital medya ile harmanlanması.
  - *Ayrışan:* Türkî kültür havzasından beslenen çoklu disiplinli (görsel + işitsel + marka) entegre konsept yapısı.
- **Doğrulama Durumu:**
  - Canlı pazar araştırması yapılmadığı için güncel rakip üstünlük iddialarında bulunulmamıştır.
- **İleride Doğrulanacak Araştırma Soruları:**
  - Benzer kültürel marka ve müzik konsepti projelerinin pazar konumlandırması ve hedef kitle erişim stratejileri nelerdir?

## 5. Eksik Noktalar ve Potansiyel Sorunlar

- **Risk Analizi:**
  - *Konsept Netliği (Olasılık: Yüksek, Etki: Yüksek):* Projenin bir müzik projesi mi, kültür markası mı yoksa çoklu medya serisi mi olacağı henüz "Açık Kararlar" başlığında netliğe kavuşturulmamıştır.
    - *Azaltma Önerisi:* Açık kararların somutlaştırılması ve vizyon önceliğinin belirlenmesi.
    - *Doğrulama İhtiyacı:* Yazar/kurucu kararı.
  - *Telif ve Kültürel Bağlam Doğruluğu (Olasılık: Orta, Etki: Yüksek):* Motiflerin ve geleneksel öğelerin kullanımında tarihsel/kültürel doğruluk.
    - *Azaltma Önerisi:* Kaynak ve atıf notlarının titizlikle tutulması (`KAYNAK_VE_DOGRULUK_NOTLARI.md` vb.).
- **Bilinmeyenler ve Harici Bağımlılıklar:**
  - Hangi tipografi ve alfabelerin kullanılacağı, ilk yayınlanacak eserin ne olacağı soruları yanıt beklemektedir.
  - README dışındaki kod veya varlıklar doğrulanmadığından eksiklikler varsayım olarak ele alınmıştır.

## 6. Geliştirmeye Hazır mı? (Hazırlık Skoru)

- **Karar:** Ön Araştırma Gerekli
- **Hazırlık Skoru:** 35 / 100
- **Puan Ölçütleri:**
  - *Kapsam (50/100):* Vizyon ve genel başlıklar tanımlı, ancak sınırlar geniş.
  - *Teknik Netlik (20/100):* Teknik mimari, kod veya altyapı spesifikasyonu henüz yok.
  - *Veri ve Bağımlılıklar (30/100):* Görsel ve işitsel varlık envanteri henüz oluşturulma aşamasında.
  - *Uygulanabilirlik (40/100):* Konsept uygulanabilir, ancak somut MVP adımları netleştirilmeli.
- **Kararın Gerekçesi:**
  - Proje henüz fikir ve konsept geliştirme aşamasında olduğundan, yazılım veya ürün geliştirme fazına geçmeden önce "Açık Kararlar" başlığındaki stratejik tercihlerin netleştirilmesi ve ön araştırma yapılması gerekmektedir.
- **En Küçük Anlamlı Sonraki Adım:**
  - "Açık Kararlar" bölümündeki soruların (projenin ana mecrası ve ilk yayın ürünü) netleştirilmesi ve temel marka manifestosunun kaleme alınması.
