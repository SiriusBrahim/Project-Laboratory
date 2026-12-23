# Sonraki Adımlar

1. Metadata şemasını teknik ve anlamsal katmanlara ayır; alan tipleri, zorunluluk ve confidence tanımla.
2. 1000 PDF için read-only tarama, checksum, OCR ihtiyacı ve duplicate tespiti yap.
3. Temsilî PDF'lerle extraction/metadata prototipi kur.
4. LLM analiz çıktısını JSON Schema ile doğrula; model/prompt/zaman/confidence kaydet.
5. Embedding/vektör arama ve ilişki grafiğini yerel veride test et.
6. Benzerlik, ortak kavram ve karşıt fikirleri açıklanabilir kanıtlarla göster.
7. Film ilişki motoru fikrini CineTrack belgelerinde ayrıca işle; burada cross-project referans tut.

## Veri koruma ve operasyon

8. Orijinal PDF'lere yazmayan, checksum tabanlı ve yeniden başlatılabilir ingestion kuyruğu kur.
9. OCR/çıkarım hatalarını dosya bazında raporla; kaynak sayfa numarası ve metin konumunu her anlamsal iddiaya bağla.
10. Yedekleme/geri yükleme, silme, telif/kişisel veri ve harici LLM sağlayıcısına aktarım kararlarını gerçek koleksiyon üzerinde çalışmadan önce yazılı hale getir.
