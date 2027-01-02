# Antik Bağlam Ağı — Bilinen Sorunlar ve Bulgular

| ID | Bulgu | Önem | Durum | Kanıt / Etki | Sonraki İş |
|---|---|---|---|---|---|
| AAG-01 | Beş seviyeli kanıt-yorum modelinin tanımı ve eşikleri yok. | Kritik | Açık | README ilkeyi anıyor; seviyelerin anlamı ve kabul/ret kuralları bulunmuyor. | Sınıfları ve kuralları kullanıcıyla netleştir. |
| AAG-02 | Veri kaynağı bazında lisans/API/atıf envanteri yok. | Kritik | Açık | Çok sayıda kaynak sayılmış; erişim ve yeniden kullanım koşulları doğrulanmamış. | Pilot kaynağı seçmeden hak/erişim doğrulaması yap. |
| AAG-03 | CIDOC CRM/CRMtex ile arkeogenetik ve heterojen veri türlerinin sınırı belirsiz. | Önemli | Açık | Tek ontolojik düzlemde modelleme riski var. | Alanlara göre veri kümeleri ve tipli eşlemeler tanımla. |
| AAG-04 | MVP kapsamı çok geniş. | Önemli | Açık | Çoklu arşiv, NER, embedding, GraphRAG, vektör DB ve arayüz aynı ilk kapsamda. | Tek korpus ve provenans gösteren dikey dilimle başla. |
| AAG-05 | Neo4j/RDF/Qdrant/GraphRAG seçimleri kanıtlanmamış. | Önemli | Açık | Performans, maliyet ve gereksinim karşılaştırması yok. | En basit mimariyi örnek veriyle kıyasla. |
| AAG-06 | Hedef kullanıcı ve kullanım senaryosu net değil. | Önemli | Açık | Akademik araştırmacı, epigraf, kurum veya genel kullanıcı önceliği belirtilmemiş. | İlk kullanıcı grubunu seç. |
| AAG-07 | Arkeogenetik veri için etik/yönetişim sınırları belgelenmemiş. | Önemli | Açık | Erişim, hassasiyet ve yeniden kullanım kuralları yok. | İlk sürüm kapsamını ve veri yönetişimini netleştir. |
| AAG-08 | Gemini state dosyasının gerekli yeni şema alanlarını taşımadığı yönündeki eski bulgu güncel değil. | Orta | Çözüldü | Main state dosyasında provider, source_readme_sha256, last_status, api_requests ve model_id mevcut. | Gemini sahipli state korunur; ChatGPT değiştirmez. |
| AAG-09 | ChatGPT ortak hafızası eski proje kaynak yollarını ve kanıt kimliklerini taşıyordu. | Önemli | Çözüldü | Bu çalışma kapsamında proje özeti ve son inceleme güncel README yolu/blob SHA ile eşitlendi. | Gelecek denetimlerde kaynak yolu ve kanıt SHA'larını birlikte güncelle. |
| AAG-10 | Gemini rapor metni güncel README konumunu ve güncel kaynak bazını yansıtmıyor. | Orta | Açık | Gemini raporundaki eski yol Gemini sahipliğindedir. | Gemini sonraki incelemesinde kendi raporunu güncellemeli; ChatGPT müdahale etmez. |

## Güncel Kanıt Sınırı
- Kaynak README: `projeler/uygulamalar/antik-baglam-agi/README.md`, Git blob `ee719718d4fb0e60c05723c3e84672c8f18a1b1d`.
- Gemini state main'de güncel tek-istek şemasını taşıyor; Gemini raporunun metin içindeki eski kaynak yolu ayrı bir güncellik sorunu.
- Kod/POC/build/test kanıtı yok; kod hatası veya performans kusuru iddia edilmiyor.
- Google Drive ana plan PDF'si ve canlı kaynak lisansları bu denetimde okunmadı/doğrulanmadı.
