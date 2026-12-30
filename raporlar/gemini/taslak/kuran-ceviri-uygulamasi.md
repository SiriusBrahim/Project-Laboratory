# Taslak Proje İnceleme Raporu: Kur'an Çeviri Uygulaması

- **İnceleme Tarihi:** 16 Aralık 2026
- **Proje Adı:** Kur'an Çeviri Uygulaması (`kuran-ceviri-uygulamasi`)
- **Kaynak README Yolu:** `projeler/taslak/kuran-ceviri-uygulamasi/README.md`
- **Önceki Baz Commit:** Yok (İlk baz çizgisi incelemesi)
- **İncelenen Diff Kapsamı:** `.gemini-context/project-changes.patch` incelendi; commit farkı bulunmamakta olup ilk baz çizgisi değerlendirmesidir.
- **Bağlam Sınırı:** Yalnızca projenin `README.md` belgesi ve ilgili bağlam dosyaları taranmıştır. Repo genelindeki veya harici olası kod tabanı bu inceleme kapsamında taranmamış olup, kod tabanının mevcudiyeti bu inceleme sınırları dahilinde "doğrulanamadı" olarak işaretlenmiştir. Diff kesilmesi (`.gemini-context/project-diff-truncated.txt`) mevcut değildir.

### Önceki İncelemeden Devralınan Durum
Bu proje için depoda daha önce üretilmiş bir Gemini taslak raporu veya durum kaydı bulunmamaktadır. Dolayısıyla bu çalışma, projenin ilk bağımsız baz çizgisi teknik mimari ve fizibilite analizini oluşturmaktadır. Devralınan açık veya çözülmüş madde bulunmamaktadır.

---

## 1. Teknik Mimari

### Belgelenen Mevcut Mimari (Doğrulanan Kanıt)
Proje README belgesinde belgelenen mevcut mimari unsurlar şunlardır:
- **Konsept ve Rol:** Sabit tek bir meale bağımlılığı kaldıran; dosya tabanlı çalışan, kişisel ve yapay zekâ destekli bir Kur'an çeviri ve kök analiz uygulaması.
- **Kök Tabanlı Etimolojik Takip:** Arapça kelime köklerinin (özellikle sülasi ve rubai kökler) farklı ayetlerdeki kullanımlarını karşılaştırmalı olarak izleme kabiliyeti.
- **Bağlamsal LLM Çevirisi:** Kelime kökü verileri ile tarihsel ve metinsel bağlam verilerini harmanlayarak anlamsal katmanları kullanıcıya sunma.
- **Paralel Metin Korpusu Entegrasyonu:** *Antik Bağlam Ağı* araştırmalarıyla bağlantılı olarak, paralel kutsal metin ve tarihsel kaynak korpusları üzerinden çapraz anlamsal analiz desteği.
- **Doğrulanamayan Hususlar:** Programlama dili, veritabanı motoru, kullanıcı arayüzü tipi (CLI, masaüstü veya web), yerel/bulut LLM modeli ve dosya biçimleri README'de belirtilmemiştir (kod tabanı incelenmediği için uygulamanın mevcut teknik bileşenleri doğrulanamadı).

### Önerilen Bileşenler ve Sorumlulukları (Mimari Öneri)
Dosya tabanlı ve kişisel çalışma ilkelerine uygun olarak şu modüler mimari önerilmektedir:
1. **Korpus ve Kök Veri Katmanı (Local File Storage):**
   - *Sorumluluk:* Uthmani imlasına sahip Kur'an metnini, sülasi/rubai kök fihristini, kelime morfolojisini (lemmatizasyon, vezin, i'rab) ve çapraz referansları salt-okunur yerel dosyalarda (ör. SQLite, Parquet veya yapılandırılmış JSON) barındırmak.
2. **Etimolojik Sorgu ve İndeksleme Motoru (Morphological Index Engine):**
   - *Sorumluluk:* Belirli bir kök sorgulandığında, o kökten türeyen tüm kelimeleri, ayet adreslerini ve kullanım frekanslarını alt-milisaniye düzeyinde getiren ters indeks (inverted index) mekanizmasını yürütmek.
3. **Bağlamsal LLM ve RAG Orkestratörü (Contextual Translation Orchestrator):**
   - *Sorumluluk:* Seçilen ayet, kelime kök analizi, klasik sözlük girdileri (ör. Lane's Lexicon, Lisanü'l-Arab türevi açık kaynak veriler) ve ayet bağlamını bir araya getirerek yapılandırılmış istem (prompt) üretmek; LLM çıktısını katmanlı anlamsal analiz olarak işlemek.
4. **Paralel Korpus Bağdaştırıcısı (Parallel Corpus Adapter):**
   - *Sorumluluk:* "Antik Bağlam Ağı" ve ilgili tarihsel korpus metinleriyle yerel dosya tabanlı arayüz kurarak kavramsal ve etimolojik benzerlikleri sorgulamak.
5. **Kullanıcı Etkileşim Katmanı (Local UI / Workspace):**
   - *Sorumluluk:* Kullanıcının ayetleri, kök ağaçlarını, paralel metinleri ve kişisel çeviri notlarını görüntülemesini, düzenlemesini ve yerel dosyalara kaydetmesini sağlayan hafif arayüz.

### Veri Akışı ve Entegrasyon Noktaları (Öneri)
- **Veri Akışı:**
  1. Kullanıcı hedef ayet veya Arapça kökü seçer.
  2. Etimolojik motor, kelimenin morfolojik çözümlemesini yapar; kök ile ilişkili tüm diğer ayetleri ve türev kalıplarını yerel fihristten çeker.
  3. Kullanıcı "Bağlamsal Çeviri" talebinde bulunduğunda RAG modülü devreye girer: Ayet bağlamı + kök bilgisi + sözlük karşılıkları LLM istemine enjekte edilir.
  4. LLM; harfiyen çeviri, etimolojik anlam katmanı ve tarihsel bağlam değerlendirmesini yapılandırılmış şema (JSON/Markdown) olarak döndürür.
  5. Kullanıcı kendi notlarını ve kişisel mealini yerel dosya sistemine (`.md` / SQLite) depolar.
- **Temel Veri Varlıkları:**
  - `Ayah` (Sure No, Ayet No, Uthmani Metin, Basitleştirilmiş Metin)
  - `Word` (Ayet Pozisyonu, Orijinal Kelime, Kök ID, Morfolojik Özellikler)
  - `Root` (Kök Tipi [sülasi/rubai], Harfler, Kök Anlamı, Türev Frekansı)
  - `ParallelCorpusEntry` (Metin ID, Korpus Kaynağı, İlgili Dönem, Anlamsal İlişki)
  - `UserTranslation` (Ayet ID, Kullanıcı Notu, LLM Anlam Katmanları, Güncelleme Zamanı)
- **Entegrasyon Noktaları:** Yerel dosya sistemi (JSON/SQLite), yerel LLM çalışma zamanı (Ollama API vb.) veya kullanıcının tanımladığı harici LLM sağlayıcısı API uç noktası.

### Ölçeklenebilirlik, Güvenilirlik, Güvenlik ve Gözlemlenebilirlik
- **Ölçeklenebilirlik:** Kur'an korpusu sabit büyüklüktedir (6.236 ayet, ~77.000 kelime). Bu sabit hacim, yerel dosya tabanlı (SQLite veya düz dosya) indeksleme ile bellek dostu ve aşırı hızlı bir çalışma ortamı sağlar.
- **Güvenilirlik:** LLM'lerin kutsal metinlerde halüsinasyon görme ve uydurma kök ilişkileri türetme riski yüksektir. Güvenilirlik, katı kural tabanlı morfolojik veritabanı doğrulaması ve kısıtlı RAG ile sağlanmalıdır.
- **Güvenlik:** Kişisel kullanımda harici API anahtarlarının düz metin dosyalarda saklanmaması, güvenli anahtarlık (keychain) veya ortam değişkeni üzerinden okunması şarttır.
- **Gözlemlenebilirlik:** Yapılan kök sorguları, LLM belirteç harcamaları ve model yanıt süreleri yerel bir denetim günlüğünde (audit log) izlenmelidir.

---

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar

| Teknoloji / Araç | Kullanım Amacı | Alternatifler | Lisans / Maliyet Etkisi | Entegrasyon Riski |
| :--- | :--- | :--- | :--- | :--- |
| **Camel Tools / PyArabic** | Arapça morfolojik analiz, hareke temizleme, kök ve lemmatizasyon ayrıştırması. | Stanford Stanza (Arabic), Khoja Stemmer | Açık kaynak (MIT / GPL). Lisans ve güncel sürüm doğrulanmadı. | Uthmani imlasındaki özel karakterler (vakıf işaretleri) kural tabanlı motorlarda ön işleme gerektirir. |
| **Quranic Arabic Corpus (Data)** | Doğrulanmış sülasi ve rubai kök fihristi, sözdizimsel (syntactic) ve morfolojik etiketleme verisi. | Tanzil.net veritabanı, Global Quran API | Akademik / Açık veri lisansı. Ticari/kapalı kullanım kısıtları doğrulanmadı. | Veri şemasının yerel dosya tabanlı yapıya dönüştürülmesi için ETL betiği gerekir. |
| **SQLite (FTS5 modülü ile)** | Dosya tabanlı, sıfır sunuculu metin ve kök arama motoru; kullanıcı notları saklama alanı. | DuckDB, Flat JSON / Parquet | Kamu Malı (Public Domain) / Tamamen ücretsiz. | Düşük risk; dosya taşınabilirliği ve çapraz platform desteği çok yüksektir. |
| **LiteLLM / Yerel REST İstemcisi** | Kullanıcının kendi tercih ettiği yerel (Ollama) veya bulut LLM sağlayıcılarına tek tip arayüzle bağlanması. | LangChain, LlamaIndex | Açık kaynak (MIT). Bulut sağlayıcıların güncel belirteç fiyatları doğrulanmadı. | Ağır framework bağımlılıkları sistemin dosya tabanlı hafif yapısını şişirebilir; sade bir istemci soyutlaması önerilir. |
| **Tauri veya Python CLI (Rich / Textual)** | Dosya tabanlı felsefeye uygun hafif yerel kullanıcı arayüzü veya masaüstü istemcisi. | Electron, Streamlit, Next.js (Local) | Açık kaynak (MIT / Apache 2.0). | Tauri Rust önkoşulu getirir; Python CLI ise son kullanıcı için daha az görsel zenginlik sunar. |

*Teknoloji Yığını Sadeleştirme Uyarısı:* Projenin ilk aşamasında harici vektör veritabanları (Pinecone, Qdrant, Milvus) ve ağır mikroservis mimarileri gereksiz bir karmaşıklık oluşturacaktır; bu tür araçlar ertelenmeli, yerel SQLite ve düz dosya mimarisiyle başlanmalıdır.

---

## 3. Özellik Listesi ve Geliştirme Yol Haritası

### MVP (Faz 1 - Dosya Tabanlı Kök ve Metin Gezgini)
- **Kapsam:**
  - Uthmani Mushaf metninin ve doğrulanmış sülasi/rubai kök tablosunun yerel dosya formatına (SQLite / JSON) aktarılması.
  - Kök bazlı arama mekanizması (kullanıcı harfleri girdiğinde ilgili ayetlerin anlık listelenmesi).
  - Terminal veya sade yerel arayüz üzerinden ayet ve kök bağlamı okuyucusu.
- **Teslim Çıktısı:** Yerel olarak çalışan, harici ağ bağlantısı gerektirmeyen kök-ayet eşleme CLI/masaüstü aracı.
- **Kabul Kriteri:** Girilen sülasi bir kökün geçtiği tüm ayetlerin morfolojik türevleriyle birlikte 100 ms altında listelenmesi; sıfır harici sunucu bağımlılığı.
- **Teknik Ön Koşullar ve Doğrulama:** Doğrulanmış Arapça korpus veri setinin elde edilmesi ve doğrulama birim testleri.

### Faz 2 (Bağlamsal LLM Çeviri Motoru)
- **Kapsam:**
  - Ayet metni, kök analizleri ve klasik sözlük verilerini birleştiren dinamik istem (prompt) şablonu motoru.
  - Kullanıcının yerel LLM (Ollama) veya API anahtarıyla bulut LLM entegrasyonu.
  - Çok katmanlı çeviri çıktısı: (1) Harfiyen kök meali, (2) Bağlamsal/tarihsel anlam, (3) Kişisel not alanı.
- **Teslim Çıktısı:** Yapılandırılmış LLM çeviri asistanı modülü ve yerel Markdown dışa aktarım desteği.
- **Kabul Kriteri:** Modelin ürettiği her anlamsal çıkarımın, tespit edilen kelime kökü ve sözlük karşılıklarıyla referanslandırılması.

### Faz 3 (Paralel Metin Korpusu ve Antik Bağlam Ağı)
- **Kapsam:**
  - *Antik Bağlam Ağı* veri modeliyle entegrasyon; paralel Sami dilleri (İbranice, Süryanice vb.) ve tarihsel kaynak korpuslarının eklenmesi.
  - Çapraz anlamsal kök karşılaştırması ve tarihsel bağlam haritalama desteği.
- **Teslim Çıktısı:** Karşılaştırmalı paralel metin görselleştirme ve kavramsal ilişki analitiği paneli.
- **Kabul Kriteri:** Seçilen bir kavramın Kur'an içindeki kullanımı ile paralel tarihsel korpustaki karşılıklarının eşzamanlı görüntülenebilmesi.

### En Küçük Anlamlı İlk Geliştirme Dilimi (Surgical Slice)
- Fatiha suresi ve Bakara suresinin ilk 10 ayetini içeren örnek bir JSON/SQLite dosyası hazırlamak; bu dosya üzerinden verilen bir kökün (ör. `k-t-b` veya `r-h-m`) geçtiği yerleri ekrana basan minimal bir Python betiği kodlamak.

---

## 4. Rakip Uygulamalar ve Benzer Projeler

### Belgelenen Referanslar (Kanıt)
- **Antik Bağlam Ağı:** README belgesinde rakip olarak değil; paralel kutsal metin ve tarihsel kaynak korpusları üzerinden çapraz anlamsal analiz desteği sağlayan, birlikte çalışılacak kardeş/kuramsal bir araştırma bileşeni olarak geçmektedir.

### Sektörel Benzerler ve Hipotezler (Doğrulanmamış Varsayımlar)
*Not: Bu incelemede canlı web araştırması yapılmamıştır; aşağıdaki referanslar alanın bilinen açık kaynak yaklaşımları olup güncel pazar/özellik durumları doğrulanmamıştır.*
- **The Quranic Arabic Corpus (Leeds Üniversitesi):**
  - *Örtüşen Yön:* Arapça dilbilgisi, sentaktik ağaçlandırma ve kök bazlı morfolojik çözümleme sunması.
  - *Ayrışan Yön:* Statik ve akademik bir web sitesi olması; kişiselleştirilmiş dosya tabanlı depolama, yerel çalışma veya dinamik LLM destekli bağlamsal meal üretimi içermemesi.
- **Açık Kaynak Meal Platformları (Quran.com, Kuranmeali.com vb.):**
  - *Örtüşen Yön:* Çoklu meal ve ayet okuma imkânı sunması.
  - *Ayrışan Yön:* Geleneksel sabit mealleri yan yana dizmesi; kullanıcının kök ve bağlam üzerinden yapay zekâ desteğiyle kendi anlamsal analizini ve kişisel mealini inşa etmesine odaklanmaması.

### İleride Doğrulanması Gereken Araştırma Soruları
1. Tanzil.net ve Quranic Arabic Corpus veri tabanlarının lisans koşulları, yerel dosya tabanlı bir uygulamada doğrudan dağıtılmaya uygun mudur?
2. Piyasada doğrudan Kur'an kök analizini LLM orkestrasyonuyla (RAG) birleştiren açık kaynaklı veya ticari masaüstü/mobil uygulamalar var mıdır?

---

## 5. Eksik Noktalar ve Potansiyel Sorunlar

| Risk Alanı | Risk Tanımı | Olasılık | Etki | Azaltma Önerisi | Doğrulama İhtiyacı |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Teknik / Veri** | Arapça imla varyasyonları ve Uthmani yazı karakterlerinin kural tabanlı kök motorlarında karakter uyuşmazlığı yaratması. | Yüksek | Yüksek | Metinleri normalize eden (diacritics stripping / normalization) ikili bir metin katmanı kurgulamak. | Açık kaynak morfoloji kütüphanelerinin Uthmani karakterlerle test edilmesi. |
| **Doğruluk / LLM** | LLM'in yetersiz bağlam nedeniyle dilde var olmayan kök türetimleri veya hatalı teolojik iddialar üretmesi (halüsinasyon). | Yüksek | Yüksek | LLM'i serbest üretimden men eden katı RAG şablonları uygulamak; klasik sözlük verilerini zorunlu bağlam olarak vermek. | Model çıktılarının akademik/klasik lügatlerle karşılaştırmalı doğruluk testleri. |
| **Lisans / Telif** | Çeviri, tefsir veya klasik sözlüklerin (örn. Lane's Lexicon) dijital veri formatlarının telif ve kullanım izinleri. | Orta | Orta | Kamu malı (Public Domain) olmuş kaynaklar ve CC lisanslı açık veri setleriyle çalışmak. | Kullanılacak sözlük ve korpus lisanslarının tek tek teyit edilmesi. |
| **Maliyet / UX** | Bulut LLM API kullanımında yoğun ayet analizlerinin kullanıcıya belirteç (token) maliyeti getirmesi; yerel modelin donanım zorluğu. | Yüksek | Orta | Kök sorgularını ve daha önce üretilen analizleri yerel diskte agresif biçimde önbelleğe almak (caching). | Ortalama bir ayet analizi için girdi/çıktı belirteç maliyetinin ölçülmesi. |

### Bilinmeyenler ve Yanıt Bekleyen Sorular
- Uygulamanın birincil hedef kullanıcı arayüzü nedir? (Komut satırı / CLI, yerel web arayüzü, masaüstü uygulaması?)
- "Dosya tabanlı" mimaride hedeflenen saklama standardı düz Markdown/JSON dosyaları mıdır, yoksa tek dosyada taşınabilir SQLite veritabanı mıdır?
- Paralel korpus için *Antik Bağlam Ağı* haricinde entegre edilmesi düşünülen belirli tarihsel metinler (İbranice Tevrat metinleri, Süryanice Peşitta, Erken Dönem Arapça şiir korpusu vb.) var mıdır?

---

## 6. Geliştirmeye Hazır mı? (Hazırlık Skoru)

### Karar
**Ön Araştırma Gerekli**

### Hazırlık Skoru: 42 / 100

#### Puan Kriterleri ve Gerekçeli Dağılım
- **Kapsam ve Vizyon Netliği (18 / 25):** Projenin amacı (sabit meallerden bağımsız, kök odaklı, LLM destekli kişisel analiz) özgün, net ve hedefe yöneliktir.
- **Teknik Mimari Netliği (10 / 25):** Dosya tabanlı çalışma prensibi belirtilmiş olsa da; programlama dili, veritabanı/dosya formatı, arayüz mimarisi ve LLM çalıştırma modeli dokümante edilmemiştir.
- **Veri ve Dış Bağımlılıklar (7 / 25):** Kullanılacak açık Kur'an mushafı, sülasi/rubai kök tablosu, morfolojik fihrist ve Antik Bağlam Ağı protokolleri henüz belirlenmemiştir.
- **Uygulanabilirlik ve Doğrulanabilirlik (7 / 25):** Kod tabanı bu aşamada incelenmemiştir (doğrulanamadı); test stratejisi, kabul kriterleri ve halüsinasyon doğrulama protokolü henüz oluşturulmamıştır.

### Kararın Gerekçesi ve Değiştirecek Eksik Kanıtlar
Kavramsal çerçeve oldukça değerli ve entelektüel derinliğe sahip olsa da; veri kaynağının nasıl temin edileceği, Uthmani metin morfolojisinin nasıl ayrıştırılacağı ve LLM halüsinasyon riskinin nasıl kısıtlanacağı netleştirilmeden doğrudan geliştirmeye geçilmesi yüksek oranda teknik tıkanma riski barındırmaktadır.
Bu kararı "Kısmen Hazır" veya "Hazır" seviyesine yükseltmek için:
1. Temel veri kaynağı ve kök fihristinin lisanslı/açık kaynaklı olarak netleştirilmesi,
2. Dosya tabanlı depolama şemasının (SQLite / JSON) belirlenmesi,
3. Hedef platform ve geliştirme ortamının kararlaştırılması gerekmektedir.

### En Küçük Anlamlı Sonraki Adım
- **Önerilen Görev:** Proje için bir `VERI_MIMARISI.md` taslağı hazırlanarak, Tanzil.net veya Quranic Arabic Corpus açık veri yapısından örnek bir Fatiha suresi kök fihristi çıkarılması ve veri şeması oluşturulması.
- **Beklenen Çıktı:** Tek bir sure için kelime-kök ilişkisini, sülasi/rubai kök tipini ve anlam karşılıklarını gösteren örnek bir yerel veri dosyası şeması.
- **Tamamlanma Ölçütü:** Kök sorgusunu doğrulayan örnek JSON/SQLite şemasının ve veri modelinin dokümante edilmesi.
