# Antik Bağlam Ağı — Bilinen Sorunlar ve Bulgular

| ID | Bulgu | Önem | Durum | Kanıt / Etki | Sonraki İş |
|---|---|---|---|---|---|
| AAG-01 | Beş seviyeli kanıt-yorum modelinin tanımı ve eşikleri yok. | Kritik | Yeni | README ilkeyi anıyor; seviyelerin anlamı ve kabul/ret kuralları bulunmuyor. Temel doğruluk vaadi ölçülemez. | Sınıfları ve kuralları kullanıcıyla netleştir. |
| AAG-02 | Veri kaynağı bazında lisans/API/atıf envanteri yok. | Kritik | Yeni | Çok sayıda kaynak sayılmış; erişim ve yeniden kullanım koşulları belgelenmemiş. | Pilot kaynağı seçmeden hak/erişim doğrulaması yap. |
| AAG-03 | CIDOC CRM/CRMtex ile arkeogenetik ve heterojen veri türlerinin sınırı belirsiz. | Önemli | Yeni | Tek bir ontolojik düzlemde veri modelleme riski var. | Alanlara göre veri setleri ve tipli eşlemeler tanımla. |
| AAG-04 | MVP kapsamı çok geniş. | Önemli | Yeni | Çoklu arşiv, NER, embedding, GraphRAG, vektör DB, tam ontoloji ve harita aynı çerçevede. | Tek korpus, az sayıda varlık/ilişki ve provenans gösteren dikey dilim. |
| AAG-05 | Neo4j/RDF/Qdrant/GraphRAG seçimleri kanıtlanmamış. | Önemli | Yeni | Performans, maliyet ve gereksinim karşılaştırması yok. | En basit mimariyi örnek veriyle kıyasla. |
| AAG-06 | Hedef kullanıcı ve kullanım senaryoları net değil. | Önemli | Yeni | Akademik araştırmacı, epigraf, kurum veya genel kullanıcı önceliği belirtilmemiş. | İlk kullanıcı grubunu seç. |
| AAG-07 | Arkeogenetik veri için etik/yönetişim sınırları belgelenmemiş. | Önemli | Yeni | Erişim, hassasiyet ve yeniden kullanım kuralları yok. | İlk sürüm kapsamını ve veri yönetişimini netleştir. |
| AAG-08 | Gemini state dosyası yeni şemanın bazı alanlarını taşımıyor. | Orta | Devam ediyor | State'te provider, source_readme_sha256 ve last_status yok. | Gemini sahibi kendi state günlüğünü sonraki çalışmada güncelleyebilir; ChatGPT müdahale etmez. |

## Kanıt Sınırı
- Proje README'si taslak durumunda.
- Kod/POC/test kanıtı yok; kod hatası veya performans kusuru iddia edilmedi.
- Gemini'nin açık PR raporu ayrı kanıt katmanıdır.
- Drive'daki ana plan PDF'si ve canlı kaynak lisansları bu denetimde okunmadı/doğrulanmadı.
