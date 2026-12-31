# ChatGPT Proje Denetimi ve İyileştirmeler

## Çalışma kaydı
- Run ID: 20261231-antik-baglam-agi-chatgpt-audit-01
- İnceleme tarihi: 2026-12-31 (UTC)
- Çalışma durumu: partial
- Ana dal commit'i: 79000177633190d97897f8bdedf520bf4627e696
- Gemini PR: #2 — automation/gemini-project-review
- Gemini PR head: 026de93ca9203ded01096d7cddaf7b732141b1d2
- Seçilen proje: Antik Bağlam Ağı (antik-baglam-agi)
- Seçim gerekçesi: Bu, ChatGPT tarafında henüz denetlenmemiş bir proje. Gemini state kaydında provider, source_readme_sha256 ve last_status alanları yok; dolayısıyla önceki durum kaydı yeni otomasyonun beklediği biçimde tam değil. Proje README'si 13 Aralık 2026 tarihli ilk import commit'inden beri değişmemiş görünüyor; yeniden Gemini çağrısı gerektiren bir kaynak değişikliği kanıtı yok. ChatGPT'nin ilk bağımsız incelemesi ve kayıt standardizasyonu için seçildi.

## İnceleme kapsamı ve kanıt sınırı
İncelenen dosyalar:
- AGENTS.md
- GEMINI.md
- KAYNAK_VE_DOGRULUK_NOTLARI.md
- projeler/antik-baglam-agi/README.md
- Gemini PR #2 dalındaki raporlar/projeler/antik-baglam-agi/gemini/rapor.md
- Gemini PR #2 dalındaki raporlar/projeler/antik-baglam-agi/gemini/state.json

README Git blob SHA: 30dfa05a39a776d6ba2900113e596f1b6dabe1ab.
Gemini raporu Git blob SHA: 9133877193d7cdef8447b0175c1acfa8f4182ef0.
Gemini state Git blob SHA: 699d575871da09c76aaeeebc7ac7ce9ec2784040.
README geçmişinde görünen tek değişiklik 13 Aralık 2026 tarihli ilk import kaydıdır. Tam proje ana planı olarak belirtilen Google Drive PDF'si bu incelemede erişilebilir değildi. Kaynak arşivlerin canlı API'leri, lisansları, güncel rakip özellikleri veya fiyatları için dış araştırma yapılmadı. Kaynak kod README'de proje henüz yapılmadığı için bu bir taslak/fizibilite denetimidir; build, test veya kod incelemesi yapılmadı.

Gemini raporu PR #2 içinde açık ve henüz main'e alınmamış bir öneri kaydıdır. İçindeki teknoloji önerileri, 35/100 hazırlık skoru ve CDLI tabanlı MVP önerisi kullanıcı tarafından onaylanmış karar veya uygulanmış proje durumu olarak kabul edilmemiştir.

## 1. Teknik Mimari

### README'de belgelenen yapı
Proje altı katmanlı bir keşif sistemi olarak tarif ediliyor:
1. Arşiv: CDLI, ORACC, ETCSL, EDH/EDCS, PHI, Perseus, Pleiades, Trismegistos ve diğer antik metin/arkeoloji kaynakları.
2. Anlamlandırma: çok dilli varlık tanıma ve embedding.
3. İlişki: CIDOC CRM ve CRMtex.
4. Keşif: GraphRAG.
5. Doğrulama: beş seviyeli kanıt-yorum ayrımı.
6. Arayüz: Cytoscape.js veya Sigma.js, harita ve zaman çizelgesi.

Temel ürün ilkesi, sistemi kaynaksız sonuç üreten bir kâhin gibi değil, kaynak gösterilebilir bir keşif aracı olarak tasarlamak; çeviri şeffaflığını ve apofeni riskini gözetmektir.

### Bağımsız değerlendirme
Katman ayrımı kavramsal olarak anlaşılır; ancak şu an bir veri mimarisinden çok bileşen listesi niteliğinde. Katmanlar arası veri sözleşmeleri, kanonik kayıt modeli, kimlik çözümleme, provenans zinciri, sürümleme ve hata/karantina davranışları tanımlanmamış.

CIDOC CRM ve CRMtex kültürel miras/metin kaynakları için önemli modelleme dayanakları olabilir. Buna karşılık arkeogenetik veriler, metin varyantları, kişi/yer kimlikleri ve modern araştırmacı yorumları aynı ontolojik düzlemde varsayılmamalı. Bunların ayrı veri kümeleri ve tipli bağlantılarla temsil edilmesi; ontoloji eşleştirmelerinin açıkça belgelenmesi önerilir. Bu bir mimari öneridir, mevcut karar değildir.

İlk sürümde GraphRAG, vektör veritabanı, tam ontoloji ve çok sayıda arşivin birlikte kurulması gerekmiyor. Önce tek bir korpus üzerinde kaynak kimliği, metin/nesne referansı, varlık ve ilişki kayıtlarını uçtan uca doğrulayan küçük bir dikey dilim seçilmelidir.

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar

README'de veya Gemini raporunda geçen teknoloji ve standartlar:
- Python: veri alımı ve işleme için aday.
- CIDOC CRM / CRMtex: kültürel miras ve metin ilişkilerinin modellenmesi için aday.
- RDF/OWL ve Neo4j: grafik temsili ve sorgulama için adaylar.
- Qdrant: anlamsal/vektör arama için aday.
- GraphRAG: grafik bağlamlı erişim ve yanıt üretimi için aday.
- Cytoscape.js / Sigma.js: ilişki ağlarının görselleştirilmesi için aday.

Bunların hiçbiri bu denetimde kesin teknoloji seçimi olarak onaylanmadı. Neo4j ile RDF depolama yaklaşımı, Qdrant'ın gerçekten gerekip gerekmediği ve GraphRAG'in klasik graf sorgularına karşı sağladığı ölçülebilir fayda, örnek veri üzerinde karşılaştırılmalıdır. Sürüm, lisans ve işletim maliyeti doğrulaması yapılmamıştır.

## 3. Özellik Listesi ve Geliştirme Yol Haritası

### Önerilen ilk dikey dilim
1. Tek bir arşiv/veri koleksiyonu seç.
2. Kaynak kullanım koşullarını ve erişim yöntemini yazılı olarak doğrula.
3. Küçük ve temsil edici bir örnek veri kümesi al.
4. Her kayıt için kaynak kimliği, kalıcı bağlantı, metin/nesne kimliği, tarih/yer belirsizliği ve dönüşüm geçmişini sakla.
5. Az sayıda varlık ve ilişki türü için açık bir şema oluştur.
6. İlişki kayıtlarının kaynak veriye kadar izlenebildiğini doğrula.
7. Ancak bu temel kanıt zinciri çalıştıktan sonra semantik arama veya GraphRAG ekle.

### Önerilen kabul ölçütleri
- Her gösterilen iddia, kaynak kaydına ve mümkünse metin/nesne içindeki konumuna kadar izlenebilmeli.
- Çeviri, transliterasyon, normalizasyon ve AI yorumu kaynak içeriğinden ayrı gösterilmeli.
- Bilinmeyen veya çelişkili veri zorla tek bir cevaba indirgenmemeli.
- Sistem doğrudan kanıt, kaynak yazarının yorumu ve model çıkarımını farklı türlerde sunmalı.
- Kullanıcı bir ilişkiyi kaynağına kadar geri izleyebilmeli; desteklenmeyen ilişki otomatik olarak gerçek kabul edilmemeli.

Bunlar ChatGPT'nin önerdiği kabul ölçütleridir; kullanıcı tarafından onaylanmış gereksinimler değildir.

## 4. Rakip Uygulamalar ve Benzer Projeler

Gemini raporu EleutherIA, DeepMind Ithaca/Aeneas ve FAIR Epigraphy adlarını referans olarak anıyor. Aynı rapor canlı araştırma yapmadığını ve güncel özellikleri/API durumlarını doğrulamadığını da belirtiyor. Bu nedenle bu projelerin güncel yetenekleri, lisansları veya rekabet konumu hakkında doğrulanmış kıyaslama yapılmış sayılmamalı.

Bir sonraki araştırma turunda karşılaştırma, marka listesi yerine somut yetenekler üzerinden yürütülmeli: kaynak provenansı, metin varyantları, tarih/yer belirsizliği, grafik sorgu, dışa aktarılabilir veri, lisans ve API kararlılığı.

## 5. Eksik Noktalar ve Potansiyel Sorunlar

| ID | Bulgu | Önem | Durum | Etki / gerekli doğrulama |
|---|---|---|---|---|
| AAG-01 | Beş seviyeli kanıt-yorum modelinin seviyeleri, geçiş kuralları ve kanıt eşiği tanımlı değil. | Kritik | Yeni | Ürünün doğruluk vaadi ölçülemez. Kanıt sınıfları ve geçersizleştirme kuralları şemaya dönüştürülmeli. |
| AAG-02 | Veri kaynağı bazında lisans, yeniden kullanım, atıf, API ve indirme koşulları envanteri yok. | Kritik | Yeni | Hakları doğrulanmayan kaynaklar veri alımına açılmamalı. |
| AAG-03 | CIDOC CRM/CRMtex ile arkeogenetik ve farklı veri türleri arasındaki model sınırı belirsiz. | Önemli | Yeni | Tipli veri kümeleri ve açık ontoloji eşleme kuralları tanımlanmalı. |
| AAG-04 | İlk MVP aynı anda çok fazla korpus, ontoloji, GraphRAG, vektör arama ve arayüz bileşenini kapsıyor. | Önemli | Yeni | Tek korpus ve uçtan uca provenans gösteren dar bir dikey dilimle başlanmalı. |
| AAG-05 | Neo4j, RDF/OWL, Qdrant ve GraphRAG birlikte anılıyor; seçim gerekçesi ve karşılaştırma ölçütü yok. | Önemli | Yeni | Örnek veriyle en basit çalışan mimari ölçülmeli; gereksiz bileşen eklenmemeli. |
| AAG-06 | Hedef kullanıcı grubu ve kullanım senaryoları net değil. | Önemli | Yeni | Akademisyen, epigraf, müze/araştırma kurumu veya genel meraklı kitlesinden ilk hedef seçilmeli. |
| AAG-07 | Arkeogenetik verilerin kullanımına yönelik etik, erişim, hassasiyet ve veri yönetişimi çerçevesi tanımlı değil. | Önemli | Yeni | Kaynak ve örnek veri seçimi öncesinde kullanım yetkisi, etik sınırlar ve gösterim düzeyi belirlenmeli. |
| AAG-08 | Gemini state kaydı provider, kaynak README özeti ve last_status alanlarını taşımıyor. | Orta | Devam ediyor | Önceki incelemenin teknik tamamlanma durumu yeni otomasyon şemasından kesin doğrulanamıyor. Gemini dosyasına ChatGPT müdahale etmeyecek. |

### Gemini raporundan devralınan bulgular
Gemini'nin heterojen arşiv kalitesi, LLM uydurması/apofeni, ontoloji karmaşıklığı, performans maliyeti ve lisans riskleri hakkındaki uyarıları genel olarak geçerli risk alanlarına işaret ediyor. ChatGPT bunları bağımsız değerlendirmede daha somut veri sözleşmesi, kaynak provenansı ve MVP sınırlarına dönüştürdü. Gemini'nin 35/100 skoru kendi ölçütlerine ait bir değerlendirmedir; ChatGPT bunu kullanıcı kararı veya ortak skor olarak benimsemiyor.

### Kullanıcı kararı bekleyenler
- İlk hedef kullanıcı kim olacak?
- İlk pilot için hangi tek arşiv/korpus seçilecek?
- Arkeogenetik veri ilk sürümde yer alacak mı, yoksa ayrı bir sonraki faza mı bırakılacak?
- Beş seviyeli kanıt-yorum sınıflandırmasının nihai anlamları ve gösterim dili ne olacak?
- Google Drive'daki birleşik ana plan PDF'si bu denetime dahil edilecek mi?

## 6. Geliştirmeye Hazır mı? (Hazırlık Değerlendirmesi)

**Durum: Taslak / Ön Araştırma Gerekli.**

Bu proje kodlamaya hazır olarak sınıflandırılmadı. Vizyon ve temel tasarım ilkeleri anlaşılır; fakat ilk veri kaynağı, veri lisansları, kanonik model, kanıt seviyeleri, kullanıcı profili ve dar MVP kabul ölçütleri kesinleşmiş değil. README'deki “henüz yapımına başlanmadı” durumu korunuyor. Kod, POC, build veya test kanıtı bulunmadığından bunlar tamamlanmış gösterilmedi.

### Sıradaki en küçük anlamlı adım
Önce ilk kullanıcı grubunu ve tek pilot veri kaynağını belirle. Ardından bu kaynağın erişim/lisans koşullarını ve küçük bir örnekte kaynak-provenans zincirini doğrula. Bu doğrulamalar olmadan GraphRAG/vektör veritabanı veya geniş ontoloji kapsamını kesinleştirme.

## PR ve dosya sahipliği
- ChatGPT yalnızca kendi denetim raporunu ve raporlar/projeler/antik-baglam-agi/ortak-hafiza/ altındaki ortak hafıza kayıtlarını oluşturdu.
- Gemini PR #2, Gemini raporları ve Gemini state dosyaları değiştirilmedi.
- Proje README'si ve kaynak içerikleri değiştirilmedi.
- Ana dala commit yapılmadı; bu çalışma ChatGPT'nin kendi PR dalında sunuluyor.
