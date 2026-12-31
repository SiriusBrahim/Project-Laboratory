# Antik Bağlam Ağı — Mimari Kaydı

## README'de Tanımlı Altı Katman
1. Arşiv: CDLI, ORACC, ETCSL, EDH/EDCS, PHI, Perseus, Pleiades, Trismegistos ve diğer kaynaklar.
2. Anlamlandırma: çok dilli NER ve embedding.
3. İlişki: CIDOC CRM ve CRMtex.
4. Keşif: GraphRAG.
5. Doğrulama: beş seviyeli kanıt-yorum ayrımı.
6. Arayüz: Cytoscape.js veya Sigma.js; harita ve zaman çizelgesi.

## Mimari Denetim
Bu katmanlar henüz uygulanmış mimari değil, README'de belgelenmiş kavramsal çerçevedir. API sözleşmeleri, veri şemaları, kimlik çözümleme, provenans, sürümleme ve hata/karantina davranışları tanımlanmamıştır.

## ChatGPT Önerileri — Karar Değil
- Tek pilot korpusla uçtan uca dikey dilim oluştur.
- Kaynak kaydı, belge/nesne kimliği, metin konumu, dönüşüm geçmişi, çeviri, yorum ve model çıkarımını ayrı alanlar olarak tut.
- CIDOC CRM/CRMtex'i tüm veri türleri için tek şema kabul etme; arkeogenetik ve diğer alanlarla eşlemeleri açık ve tipli ilişkilerle yap.
- Beş seviyeli kanıt modelini isim, tanım, kanıt eşiği, izin verilen çıkarım ve kullanıcı gösterimiyle biçimselleştir.
- GraphRAG ve vektör aramayı ilk günden zorunlu kılma; klasik graf sorguları ve tam metin aramasına karşı örnek veri üzerinde değerlendir.

## Açık Mimari Kararlar
- İlk pilot korpus ve onun veri formatı.
- Kanonik varlık/ilişki şeması ve ontoloji eşleme yöntemi.
- Provenans ve kanıt modelinin teknik gösterimi.
- Grafik, RDF ve vektör depolarının gerçekten gerekli olup olmadığı.
- Çok dilli metin, transliterasyon, varyant ve belirsizlik yönetimi.
