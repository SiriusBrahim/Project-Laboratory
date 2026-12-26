# Değerlendirme Raporu: Antik Bağlam Ağı (GraphRAG Bilgi Grafiği)

- **İnceleme Tarihi:** 13 Aralık 2026
- **Proje Adı:** Antik Bağlam Ağı (GraphRAG Bilgi Grafiği)
- **Kaynak README Yolu:** `projeler/taslak/antik-baglam-agi/README.md`
- **Önceki Baz Commit:** Belirtilmemiş (İlk baz çizgisi / Taslak aşaması)
- **İncelenen Diff Kapsamı:** Commit farkı bulunmamaktadır (`.gemini-context/project-changes.patch` baz çizgisi durumundadır).
- **Bağlam Sınırı:** Yalnızca `projeler/taslak/antik-baglam-agi/` klasöründeki README dosyası, önceki Gemini raporu (`raporlar/gemini/taslak/antik-baglam-agi.md`) ve `.gemini-context/project-changes.patch` dosyası ile sınırlıdır. Başka hiçbir dosya, kod tabanı, harici PDF (`Antik-Bağlam-Ağı-Birleşik-Ana-Plan-Tüm-Önerilerin-Sentezi.pdf`) veya canlı web kaynağı bu kapsamda incelenmemiştir; bu nedenle README dışı hususlar doğrulanmamış kabul edilmiştir.

---

## Önceki İncelemeden Devralınan Durum
- **Önceki Doğrulanmış Bulgular:** Projenin 6 katmanlı mimari taslağı (Arşiv, Anlamlandırma, İlişki, Keşif, Doğrulama, Arayüz), temel tasarım ilkeleri ("sırları çözen kâhin" yerine kaynaklı keşif aracı, apofeni önleme kuralları) ve referans alınan projeler (EleutherIA, DeepMind Ithaca/Aeneas, FAIR Epigraphy) README belgesinden doğrulanmıştır.
- **Çözülenler:** Taslak projenin mimari vizyonu ve temel kavramsal çerçevesi netleştirilmiştir.
- **Devam Edenler:** Proje henüz yapım aşamasına geçmemiş olup taslak statüsündedir; kod tabanı veya POC (Kavram Kanıtı) bu kapsamda mevcut değildir.
- **Bu Çalışmada Özellikle Yeniden Ele Alınmayan Konular:** Google Drive üzerinde bulunduğu belirtilen birleştirilmiş ana plan PDF dokümanının içeriği, harici sistemlerin canlı API entegrasyon detayları ve ticari/mali bütçe planlamaları (canlı doğrulama yapılamadığı için kapsam dışı tutulmuştur).

---

## 1. Teknik Mimari

### Belgelenen Mevcut Mimari (README Verileri)
- **Sistem Amacı:** Antik eserleri, yazıtları, tabletleri, kutsal metinleri ve arkeogenetik verileri tek bir kanıt düzeyli keşif ağında birleştirmek.
- **6 Katmanlı Mimari Taslağı (Belgelenen):**
  1. **Arşiv Katmanı:** CDLI, ORACC, ETCSL, EDH/EDCS, PHI, Perseus, Hitit/Luvi/Urartu korpusları, Pleiades, Trismegistos, AADR (Archaeological Archaeogenetic Data Repository) gibi harici veri kaynakları ve veritabanları entegrasyonu.
  2. **Anlamlandırma Katmanı:** Varlık İsmi Tanıma (NER - Named Entity Recognition) ve çok dilli embedding (vektörleştirme) modelleri.
  3. **İlişki Katmanı:** CIDOC CRM (Cultural Heritage Reference Ontology) ve CRMtex standartları/ontolojileri ile entegrasyon.
  4. **Keşif Katmanı:** GraphRAG (Graph Retrieval-Augmented Generation) tabanlı bağlamsal keşif mekanizmaları.
  5. **Doğrulama Katmanı:** 5 seviyeli kanıt-yorum ayrımı mekanizması (hipotez ve veri manipülasyonunu engellemek amacıyla).
  6. **Arayüz Katmanı:** Cytoscape.js veya Sigma.js tabanlı ağ görselleştirme, harita entegrasyonu ve zaman çizelgesi (timeline) arayüz bileşenleri.
- **Temel Tasarım İlkeleri (Belgelenen):** Sistemin bir "sırları çözen kâhin" (black-box oracle) gibi değil, tamamen kaynak gösterilebilir ve şeffaf bir keşif aracı olarak çalışması; çeviri şeffaflığı ve apofeni (anlamsız veriler arasında hayali ilişkiler kurma) önleme kuralları.
- **Harici Belge (Doğrulanamadı):** Google Drive üzerinde `Antik-Bağlam-Ağı-Birleşik-Ana-Plan-Tüm-Önerilerin-Sentezi.pdf` adında birleştirilmiş bir ana plan dokümanının bulunduğu belirtilmektedir (içeriği bu kapsamda doğrudan okunamamıştır).

### Öneriler ve Değerlendirme (Öneri ve Riskler)
- **Teknoloji Yığını Önerisi (Öneri):** Python tabanlı veri işleme hatları (Pandas, LangChain/LlamaIndex veya benzeri GraphRAG kütüphaneleri), Neo4j graf veritabanı, vektör veritabanı (Qdrant) ve modern bir web arayüzü çatısı ile Cytoscape.js/Sigma.js kombinasyonu uygundur.
- **Veri Akışı ve Entegrasyon Riskleri (Değerlendirme):** Farklı ve heterojen akademik arşivlerin (CDLI, ORACC, Perseus vb.) veri formatları büyük standartlaştırma zorlukları barındırmaktadır. CIDOC CRM ontolojisinin bu kadar geniş bir veri yelpazesine (metinler, arkeolojik buluntular, genetik veriler) uygulanması yüksek karmaşıklık yaratır.
- **Ölçeklenebilirlik ve Gözlemlenebilirlik (Değerlendirme):** Çok dilli embedding modelleri ve GraphRAG sorgularının maliyeti yüksektir. Doğrulama katmanının (5 seviyeli kanıt hiyerarşisi) deterministik kurallarla kodlanması, LLM tabanlı uydurma (hallucination) riskini minimuma indirmek zorundadır.

---

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar

- **GraphRAG ve Vektör Veritabanları (örn. Qdrant, Neo4j Graph Data Science):**
  - *Kullanım Amacı:* Metin korpusları ve ontolojik ilişkiler arasında semantik arama ve hibrit graf sorgulama.
  - *Alternatifler:* NetworkX (küçük ölçekli), RDF4J / Apache Jena.
  - *Lisans / Maliyet:* Açık kaynak çekirdekler (Neo4j Community/Enterprise, Qdrant Open Source) maliyet avantajı sağlar; ancak büyük ölçekli LLM token maliyetleri bütçe gerektirir.
  - *Entegrasyon Riski:* Yüksek. GraphRAG ile CIDOC CRM ontolojisinin senkronizasyonu özel mühendislik gerektirir.
- **CIDOC CRM / CRMtex Ontoloji Araçları (Protégé, RDF/OWL kütüphaneleri - örneğin RDFlib Python):**
  - *Kullanım Amacı:* Kültürel miras veri modellemesinin standartlara uygun yapılması.
  - *Alternatifler:* Dublin Core tabanlı hafif şemalar (yetersiz kalabilir).
  - *Lisans / Maliyet:* Tamamen açık kaynak ve ücretsiz standartlar.
  - *Entegrasyon Riski:* Orta-Yüksek (Akademik ontoloji uzmanlığı gerektirir).
- **Ağ Görselleştirme Kütüphaneleri (Cytoscape.js, Sigma.js / Graphology):**
  - *Kullanım Amacı:* Binlerce düğüm ve kenardan oluşan karmaşık antik ilişki ağlarının web tarayıcısında yüksek performansla render edilmesi.
  - *Alternatifler:* D3.js, ECharts.
  - *Lisans / Maliyet:* MIT / Açık kaynak, maliyetsiz.
  - *Entegrasyon Riski:* Düşük-Orta (Büyük veri kümelerinde performans optimizasyonu gerekir).
- **Not:** Güncel sürüm, API kotaları ve bulut maliyetleri canlı olarak doğrulanmamıştır; bu hususlar öneri niteliğindedir.

---

## 3. Özellik Listesi ve Geliştirme Yol Haritası

### Fazlara Ayrılmış Geliştirme Yol Haritası
- **MVP (Minimum Viable Product) Kapsamı:**
  - Tek bir veri arşivinden (örneğin CDLI veya EDH) örnek veri setinin çekilmesi ve temizlenmesi.
  - Temel varlık tanıma (NER) ve CIDOC CRM tabanlı basit RDF/Graf modeli oluşturulması.
  - Neo4j üzerinde küçük ölçekli bir bilgi grafiği kurulması.
  - Cytoscape.js kullanılarak temel bir ağ görselleştirme arayüzünün sunulması.
  - *Kabul Kriteri:* Kullanıcının belirli bir antik yazıt veya nesne etrafındaki doğrudan ilişkili varlıkları görselleştirebilmesi ve kaynak referansını görebilmesi.
- **Sonraki Fazlar (Faz 2):**
  - Birden fazla arşivin (ORACC, Perseus, Pleiades) entegre edilmesi.
  - GraphRAG katmanının eklenmesi ve çok dilli embedding modellerinin devreye alınması.
  - 5 seviyeli kanıt-yorum ayrımı doğrulama mekanismesinin entegre edilmesi.
  - *Kabul Kriteri:* Doğal dilde sorulan karmaşık sorgulara, sistemin katı kanıt düzeyleriyle yanıt vermesi ve uydurma/apofeni uyarıları üretebilmesi.
- **İleri Seviye (Faz 3 ve Ötesi):**
  - Arkeogenetik verilerin (AADR) graf katmanına dahil edilmesi.
  - Zaman çizelgesi ve coğrafi harita entegrasyonu ile çok boyutlu keşif.
  - Akademik katkı ve kullanıcı düzeltme/katkı (crowdsourced peer-review) modülleri.

### Bağımlılıklar ve Test Yaklaşımı
- **Teknik Ön Koşullar:** Python 3.10+, Neo4j, Qdrant, LLM API'leri veya yerel açık kaynak LLM'ler.
- **Test ve Doğrulama Yaklaşımı:** Akademik veri tutarlılığı testleri, ontoloji validasyon testleri (SHACL şemaları ile) ve LLM çıktı doğrulama testleri.
- **En Küçük Anlamlı İlk Dilim:** Tek bir antik korpus verisinin parse edilip Neo4j üzerinde CIDOC CRM standartlarına uygun küçük bir graf oluşturulması ve web arayüzünde gösterilmesi.

---

## 4. Rakip Uygulamalar ve Benzer Projeler

- **README'de Belirtilen Referanslar:**
  - *EleutherIA*
  - *DeepMind Ithaca / Aeneas*
  - *FAIR Epigraphy*
- **Sınıflandırma ve Karşılaştırma (Öneri / Değerlendirme):**
  - **DeepMind Ithaca / Aeneas:** Antik Yunanca yazıtların coğrafi ve kronolojik konumlandırılması ile metin tamamlama konusunda yapay zeka modelleridir. Antik Bağlam Ağı ise sadece yazıtları değil; arkeogenetik verileri, tabletleri ve çoklu arşivleri **GraphRAG ve CIDOC CRM ontolojisi** altında birleştirmeyi hedefleyerek daha geniş bir ontolojik kapsam ve kanıt hiyerarşisi vadetmektedir.
  - **FAIR Epigraphy & EleutherIA:** Epigrafi verilerinin FAIR ilkelerine uygun paylaşımı ve açık arşiv araçlarıdır. Antik Bağlam Ağı bu projelerin verilerini tüketebilecek ve üst katmanda sentez yapabilecek bir üst yapı olarak konumlanmaktadır.
- **Doğrulama Notu:** Canlı internet araştırması yapılmadığı için rakiplerin güncel sürüm özellikleri, API kısıtları veya ticari durumları doğrulanmamıştır; bu hususlar README dışı bilgi niteliğinde olup varsayıma dayanmaktadır.
- **İleride Doğrulanması Gereken Araştırma Soruları:**
  - Ithaca ve benzeri araçların API veya açık kaynak kod tabanları entegre edilebilir mi?
  - CIDOC CRM ontolojisinin GraphRAG sistemleriyle performans uyumu literatürde nasıl çözülmüştür?

---

## 5. Eksik Noktalar ve Potansiyel Sorunlar

| Risk / Eksiklik | Kategori | Olasılık | Etki | Azaltma Önerisi ve Doğrulama İhtiyacı |
| :--- | :--- | :--- | :--- | :--- |
| **Heterojen Arşiv Veri Kalitesi** | Veri Kalitesi | Yüksek | Yüksek | Arşivler arası standartlaştırma pipeline'ları kurulmalı; eksik veriler için esnek şemalar kullanılmalı. |
| **LLM "Hallucination" (Uydurma) ve Apofeni** | Güvenilirlik / Doğruluk | Yüksek | Yüksek | 5 seviyeli kanıt-yorum ayrımı ve katı LLM prompt/RAG kısıtları uygulanmalı; doğrulanmamış bağlantılar kullanıcıya açıkça uyarı olarak gösterilmeli. |
| **Ontoloji Karmaşıklığı (CIDOC CRM)** | Teknik Mimari | Yüksek | Orta | Tüm ontoloji tam kapsamlı uygulanmak yerine, MVP için çekirdek (core) sınıflar ve özelliklerle başlanmalı. |
| **Performans ve Sorgu Maliyeti** | Maliyet / Ölçek | Orta | Yüksek | GraphRAG sorgularında caching mekanizmaları ve yerel embedding modelleri kullanılmalı. |
| **Telif ve Veri Lisans Hakları** | Yasal / Lisans | Orta | Orta | Kullanılan harici arşivlerin veri kullanım lisansları ve API politikaları tek tek incelenmeli. |

- **Bilinmeyenler ve Kullanıcı Yanıtı Bekleyen Konular:**
  - Google Drive'daki ana plan PDF dokümanındaki detaylar README dışındadır ve koda aktarılmamıştır.
  - Projenin hedef kullanıcı kitlesi önceliklendirmesi netleştirilmelidir.
- **İncelenmeyen Alanlar:** Kod tabanı bulunmadığı için performans metrikleri, test sonuçları veya güvenlik açıkları bu kapsamda incelenmemiştir; "doğrulanamadı" olarak kabul edilmelidir.

---

## 6. Geliştirmeye Hazır mı? (Hazırlık Skoru)

- **Karar:** **Ön Araştırma Gerekli**
- **Hazırlık Skoru:** **35 / 100**
- **Skorun Ölçütleri ve Gerekçesi:**
  - *Kapsam ve Vizyon (20/20):* Projenin vizyonu, mimari katmanları ve temel ilkeleri (apofeni önleme, kanıt hiyerarşisi) README'de çok net tanımlanmıştır.
  - *Teknik Netlik (10/30):* Teknolojiler listelenmiştir ancak henüz veri modelleri, şema tasarımları veya POC (Kavram Kanıtı) kodu yazılmamıştır.
  - *Veri ve Bağımlılıklar (5/30):* Arşiv kaynakları sıralanmış ancak entegrasyon protokolleri, API erişimleri veya veri lisansları incelenmemiştir.
  - *Uygulanabilirlik (0/20):* Proje henüz tamamen taslak aşamasındadır; kod tabanı veya test altyapısı mevcut değildir.
- **Kararı Değiştirecek Eksik Kanıtlar:** Google Drive'daki ana plan dokümanının incelenmesi, örnek bir veri seti ile küçük bir Neo4j + CIDOC CRM denemesi (POC) yapılması.
- **En Küçük Anlamlı Sonraki Adım:** CDLI veya benzeri açık bir arşivden küçük bir veri örneği çekilerek, CIDOC CRM ontolojisine uygun basit bir Neo4j graf modeli tasarlanması ve bir python scripti ile test edilmesi.
- **Beklenen Çıktı:** İlk veri modeli şeması ve test grafiği raporu.
- **Tamamlanma Ölçütü:** Temel varlıklar arasındaki en az bir örnek ilişkinin graf veritabanında başarıyla sorgulanabilmesi.
