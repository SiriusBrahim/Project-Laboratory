# Kitap Parçaları Arşivi — Ayrıntılı Kaynak Sentezi

## 1. Kaynak kapsamı

- Doğrudan kaynaklar: **2 sohbet / 10 mesaj** (Gemini 1 / 2; ChatGPT 1 / 8).
- Sohbet başlığı: **Uygulama Planı**.
- Tarih: **2026-10-23**.
- Conversation ID: `6adbcbee-3564-83ed-b981-e7223a50cb79`.
- Kaynak dosyası: `conversations-001.json` (ham dışa aktarım; GitHub deposuna yüklenmedi).
- Mesaj dağılımı: 2 kullanıcı, 6 asistan.

Kullanıcının 2026-10-23 tarihli ilk talebi, farklı kitaplardan e-posta yoluyla edinilmiş yaklaşık 1.000 kısa metin parçasının PDF arşivini düzenlemek ve bunların teknik/içerik kimliklerini otomatik çıkaran basit bir program geliştirmekti. Kullanıcı, temel dosya ayrıntılarından sonra özellikle anlamsal ve içeriksel kimlik tasarımının derinleştirilmesini istedi.

### Gemini ilk kayıt — 2026-10-23

`2026-10-23_metin-metnin-teknik.md` adlı 2 mesajlık Gemini kaydı, PDF metin parçalarının teknik ve içeriksel özelliklerini tanıma fikrini başlatır. Bu kaynak, ChatGPT `Uygulama Planı` sohbetiyle aynı proje hattına aittir.

## 2. İlk kullanıcı ihtiyacı

Kaynak sohbetin desteklediği ihtiyaçlar:

- Yaklaşık 1.000 PDF metin parçasını tek bir aranabilir koleksiyonda düzenlemek.
- Dosya kimliğinin dosya adına bağımlı olmaması.
- Teknik metadata ile metnin anlamsal/içeriksel kimliğini ayırmak.
- Metin türü, konu, kavram, tema, üslup ve atmosfer gibi özellikleri yapılandırılmış biçimde saklamak.
- Metinler arasında benzerlik, ortak kavram ve karşıt fikir adaylarını keşfetmek.
- Kullanıcının doğal dilde tarif ettiği bir metni arşiv içinde bulabilmek.

PDF sayısı yaklaşık bir kullanıcı beyanıdır; kaynak koleksiyonun fiilî dosya sayımı bu sohbetle doğrulanmış değildir.

## 3. İlk konuşmada önerilen kimlik katmanları

2026-10-23 tarihli asistan planı, aşağıdaki alanları önerdi. Bunlar tarihsel tasarım önerileridir; bugünkü veri sözleşmesi veya kesin algoritma seçimi olarak yorumlanmamalıdır.

1. **Metin türü ve yapısı:** ana/alt tür, anlatım biçimi, bakış açısı, diyalog, iç monolog, alıntı ve dipnot gibi yapısal işaretler.
2. **Varlıklar ve kavramlar:** kişi/karakter, coğrafya, tarihsel olay/dönem, kurum/eser, soyut kavram ve temalar.
3. **Anlam ve düşünce haritası:** kısa özet, ana/ikincil fikir, tez, karşı çıkılan görüş, merkezî soru ve neden-sonuç ilişkileri.
4. **Üslup ve atmosfer:** ton, duygusal atmosfer, anlatım özellikleri ve dil düzeyi.
5. **Arama kimliği:** anahtar kelimeler, doğal dil arama ifadeleri ve kavram eş anlamlıları.
6. **Kanıt ve izlenebilirlik:** her etiket veya çıkarımın dayandığı sayfa/pasaj ve alıntı.
7. **İlişki adayları:** benzer metinler, ortak kavramlar ve karşıt fikirler.

İlk öneride LLM ile derin anlamsal analiz, embedding ve vektör arama da yer alıyordu. Bunlar asistanın 2026-10-23 tarihli önerileriydi. Kullanıcının 2026-12-30 tarihinde onayladığı AI/LLM'siz mimari yönü bu önerileri çekirdek çözüm olarak geçersiz kılar.

## 4. Güncel kullanıcı kararıyla sentezlenen mimari

2026-12-30 tarihinde kullanıcı, projeyi genel amaçlı ve bağımsız bir PDF/metin bilgi motoru olarak sürdürmeyi; çekirdek sınıflandırma, arama ve ilişki keşfini AI/LLM kullanmadan gerçekleştirmeyi onayladı.

Güncel mimari sınırları:

- **Belge işleme:** orijinal dosya, checksum, sürüm, PDF metadata, sayfa ve pasaj sınırları.
- **Metin çıkarımı:** dijital PDF ile taranmış PDF ayrımı; OCR gerekiyorsa kalite/güven bilgisinin korunması.
- **Metin kimliği:** kalıcı belge kimliği ve belge → sayfa → pasaj hiyerarşisi.
- **Anlamsal çekirdek:** sözcüksel/istatistiksel özellikler, kontrollü sözlükler ve ontolojiler; yöntem seçimi henüz yapılmadı.
- **Sınıflandırma:** metin türü, konu, tema ve anlatım özellikleri için açıklanabilir etiketler ve güven düzeyleri.
- **Kavram/varlık çıkarımı:** otomatik adayların insan tarafından doğrulanmış kayıtlardan ayrı tutulması.
- **İlişki keşfi:** benzerlik, ortak varlık/kavram, bağlam ve karşıt fikir adayları; her ilişkinin gerekçesi ve pasaj kanıtı saklanmalı.
- **Arama:** tam metin, sözcüksel/istatistiksel özellikler, kontrollü sözlük ve ontoloji tabanlı açıklanabilir arama kullanılmalıdır. LLM veya embedding modeliyle üretilen vektörler AI/LLM'siz çekirdek kapsamında değildir; böyle bir yaklaşım ancak kullanıcı kararı değiştirilirse ayrıca ele alınabilir.
- **Kalite ölçümü:** Precision, Recall, F1, Top-k, tutarlılık ve insan değerlendirmesi.

TF-IDF, BM25, n-gram, sözlük/ontoloji, konu modelleme ve geleneksel istatistiksel sınıflandırma olası yöntemlerdir. Bunlardan hiçbiri henüz kullanıcı tarafından kesin teknoloji olarak seçilmemiştir.

## 5. CineTrack'e ait çapraz bağlamın sınırı

Aynı 2026-10-23 sohbetinde kullanıcı, seçilen metinler arası ilişki keşfi fikrinin CineTrack film uygulamasına uyarlanmasını istedi. Bu istek; benzer filmler, ortak oyuncu/yönetmen, seri/evren, karşıt temalar ve kişisel izleme zevki bağlantılarıyla ilgiliydi. Bu bölüm PDF bilgi motorunun özelliği değildir; CineTrack/Cinethos projesiyle ilişkili çapraz bağlamdır. İki projenin veri modeli veya ürün kapsamı birleştirilmemelidir.

## 6. Kanıt ve güven sınırları

- İlk sohbetin LLM/embedding önerileri güncel kullanıcı kararının yerine geçmez.
- Otomatik etiket veya benzerlik, doğrulanmış gerçek ya da nedensel ilişki değildir.
- İlişkiler “aday” olarak tutulmalı; dayanak pasaj ve yöntem görünür olmalıdır.
- Çıkarılan metin, normalize edilmiş metin, otomatik sınıflandırma ve insan onayı ayrı veri katmanları olmalıdır.
- Proje için çalışan uygulama, OCR hattı, indeks, veri tabanı veya ölçülmüş performans kanıtı bulunmamaktadır.
