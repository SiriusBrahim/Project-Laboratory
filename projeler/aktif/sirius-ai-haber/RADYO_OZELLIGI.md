# Sirius AI Haber — Dinamik Radyo ve Sesli Yayın Modülü

Bu belge, Sirius AI Haber ana projesi içindeki radyo özelliğine ait ayrı ürün/teknik alt proje kaydıdır.

- **Üst proje:** [Sirius AI Haber](./README.md)
- **Durum:** İş planı / entegrasyon taslağı; mevcut Android istemcide radyo arayüz bileşenleri bulunduğu biliniyor. Uçtan uca backend ve yayın akışı tamamlanmış kabul edilmez.
- **Android istemci:** Kotlin + Jetpack Compose; `RadioEdgeBar` ve ses arayüz bileşenleri.
- **Planlanan servis mimarisi:** Cloudflare Workers + D1; kaynak depo eşleştirmesi ayrıca doğrulanmalı.

## Ürün Amacı

Haberleri yalnızca okunabilir metin olarak sunmak yerine, güncel haber kümelerinden dinamik sesli yayın akışı üretmek. Kullanıcı haberleri dinleyebilir, radyo akışında gezinebilir ve uygulamanın diğer bölümlerini kullanırken oynatmayı sürdürebilir.

## Ana Bileşenler

1. **Haber toplama:** RSS ve izinli kaynaklardan başlık, içerik, yayın tarihi, kaynak ve URL toplama.
2. **Tekilleştirme:** Aynı olayı anlatan haberleri URL, metin benzerliği ve zaman penceresiyle kümelendirme.
3. **Editoryal sentez:** Birden fazla kaynağı karşılaştırıp kaynak atıflı, tekrarsız bir anlatım üretme.
4. **Ses metni hazırlama:** Haber metnini dinlemeye uygun cümlelere dönüştürme; sayı, özel isim ve kısaltma telaffuzlarını normalize etme.
5. **TTS üretimi:** Haber/segment seslerini sağlayıcı adaptörü üzerinden üretme ve cache'leme.
6. **Playlist / yayın planı:** Segmentleri önem, güncellik, süre ve kategoriye göre sıraya koyma.
7. **Oynatıcı:** Duraklat/devam, ileri/geri segment, oynatma kuyruğu, süre ve bağlantı durumunu gösterme.
8. **Reklam araları:** Yayın akışına kontrollü reklam slotları ekleme; reklamın haber içeriği gibi algılanmasını önleme.
9. **Gözlemlenebilirlik:** Kaynak, model, TTS, segment ve playback hatalarını korelasyon kimliğiyle izleme.

## Dinamik Playlist İlkeleri

- Her segmentin `story_id`, kaynak listesi, oluşturulma zamanı, içerik hash'i, ses varlığı, süre ve yayın durumu bulunmalı.
- Aynı haber kümesi kısa aralıkta tekrar tekrar yayınlanmamalı.
- Yeni haberler geldiğinde mevcut segmenti kesmek yerine güvenli playlist sınırında güncelleme yapılmalı.
- Kaynak doğrulaması olmayan iddialar kesin olgu gibi seslendirilmemeli.
- Yayın akışı çevrimdışı/servis hatasında son güvenilir cache'e düşebilmeli.

## Önerilen Veri Nesneleri

- `StoryCluster`: ortak olayı temsil eden haber kümesi.
- `SourceArticle`: kaynak haber metadata'sı ve URL'si.
- `AudioSegment`: TTS çıktısı, codec, süre, hash ve sağlayıcı metadata'sı.
- `PlaylistSnapshot`: belirli bir anda yayınlanacak segment sırası.
- `AdSlot`: reklam aralığı, süre, kampanya ve frekans sınırı.
- `PlaybackSession`: istemci oynatma durumu ve hata/telemetri kaydı.

## Aşamalandırılmış Uygulama

### Faz 1 — Sabit sesli haber
Tek haber kümesinden tek ses segmenti üret; oynat, cache'le ve tekrar dinlet.

### Faz 2 — Dinamik playlist
Birden fazla haber kümesini süre ve kategori kurallarıyla sırala; playlist snapshot ve devam etme davranışını kur.

### Faz 3 — Çoklu LLM editoryal denetim
Kaynak karşılaştırma, çelişki tespiti, tekrar kontrolü ve atıf metadata'sını ekle.

### Faz 4 — Sürekli yayın deneyimi
Arka plan playback, ses odağı, kesintiler, kulaklık/Bluetooth kontrolleri ve bağlantı değişimlerini ele al.

### Faz 5 — Reklam ve ölçümleme
Reklam slotu, frekans sınırı, kampanya raporu ve yayın analitiğini ekle.

## Android UX Gereksinimleri

- Mini player ve genişletilebilir radyo ekranı.
- Oynatma durumu, sıradaki segment ve yaklaşık kalan süre.
- Haber kaynağı ve yayın zamanı görünürlüğü.
- Arka planda oynatma, bildirim kontrolleri ve audio focus.
- Bağlantı kesildiğinde anlaşılır hata ve tekrar deneme.
- Kullanıcı başka ekrana geçtiğinde playback durumunun korunması.

## Güvenlik, Telif ve Doğruluk

- Kaynak metin ve ses üretiminde lisans/atıf şartları korunmalı.
- Haber özeti ile kaynak metin birbirinden ayrılmalı; sesli yayında kaynak adı ve bağlantısı erişilebilir olmalı.
- Reklam segmentleri açıkça reklam olarak işaretlenmeli.
- LLM/TTS sağlayıcı anahtarları yalnızca backend/secret yönetiminde tutulmalı.
- Haberlerin doğrulanma seviyesi ve kaynaklar arası çelişki görünür olmalı.

## Açık Teknik Kararlar

- Canlı radyo mu, playlist tabanlı podcast benzeri yayın mı, yoksa ikisinin hibriti mi?
- TTS sağlayıcıları ve ses pasaportu/voice consistency modeli.
- Ses dosyası codec'i, segment uzunluğu ve CDN/cache politikası.
- Playlist güncellemesinde kullanıcı dinleme konumunun korunması.
- Backend deposu, API sözleşmesi ve gerçek dağıtım adresi.
- Reklam servisinin sağlayıcısı ve kullanıcı deneyimi sınırları.

## Kabul Kriterleri

- Aynı story cluster duplicate segment üretmemeli.
- Bir segmentin kaynak listesi ve ses varlığı izlenebilir olmalı.
- Oynatma uygulama ekranları arasında ve arka planda kontrollü sürmeli.
- Servis/TTS hatasında playlist bozulmamalı.
- Reklam ve editoryal içerik kesin olarak ayrılmalı.
- Uçtan uca testler gerçek cihazda doğrulanmalı.
