# archive_v2 — Güncel Yapısal ve Kaynak Denetimi

**Denetim tarihi:** 2026-12-26  
**Denetlenen dal:** `archive_v2`  
**Denetim öncesi commit:** `20c840706fa53599d4589c5667cc2d8e49481eb7`  
**Kapsam:** Git ağacı, proje klasörleri, standart doküman seti, kaynak referansları ve ham sohbet aktarım sınırı.

## 1. Dal ve depo sınırları

- Yalnızca `archive_v2` hedeflenmiştir.
- Denetlenen Git ağacının kökünde yalnızca `projeler/` dizini bulunur.
- İç içe `archive_v2/` dizini yoktur.
- Depo görünürlüğü denetim sırasında **public** olarak doğrulanmıştır.
- Kullanıcının son talimatı doğrultusunda ham sohbetler ve ZIP arşivi GitHub'a yüklenmemiştir.
- `main` dalına bu denetim kapsamında değişiklik yapılmamıştır.

## 2. Proje envanteri — doğrulanmış sayım

Recursive Git ağacı `truncated: false` ile eksiksiz döndü. Proje klasörleri, dosya yolları değil Git tree kayıtları esas alınarak sayıldı.

| Kategori | Proje klasörü |
|---|---:|
| `projeler/Uygulama` | 30 |
| `projeler/Yazarlık` | 20 |
| `projeler/Fiziksel` | 4 |
| **Toplam** | **54** |

Bu sayım, proje dizinlerinin doğrudan kategori altındaki Git tree kayıtlarına göre yapılmıştır; kategori `README.md` dosyaları proje klasörü sayılmamıştır.

## 3. Standart doküman kontrolü

54 proje klasörünün tamamında aşağıdaki altı temel dosya mevcuttur:

- `README.md`
- `PROJECT_HISTORY.md`
- `CURRENT_STATUS.md`
- `DECISIONS.md`
- `NEXT_STEPS.md`
- `sources/DETAILED_SOURCE_SYNTHESIS.md`

Kaynak referanslarının kapsama göre dağılımı:

- 49 proje klasöründe `sources/gemini-chatgpt-export-reference.md` bulunur.
- 40 proje klasöründe `sources/chatgpt-export-source-index.md` bulunur.
- ChatGPT kaynak indeksi bulunmayan 14 proje için bu dosya zorunlu kabul edilmemiştir; doğrudan ChatGPT dışa aktarımı eşleşmesi olmayan projelerde dosya varmış gibi gösterilmemiştir.

## 4. Kaynak kapsamı ve ham veri sınırı

Birleşik Gemini + ChatGPT ZIP dışa aktarım raporu şu kaynak kapsamını bildirir:

- 83 proje/konu kümesi
- 623 ham sohbet: 524 Gemini ve 99 ChatGPT
- 5.797 mesaj

ChatGPT'ye özgü iki dışa aktarım JSON dosyasının envanteri ayrıca 173 sohbet (100 + 73) olarak tutulur. Bu iki sayı farklı kaynak kümelerini ifade eder ve birbirinin yerine kullanılmamalıdır.

- Ham sohbet Markdown transkriptleri, `conversations-000.json`, `conversations-001.json` ve ZIP arşivinin kendisi bu dala yüklenmemiştir.
- Proje sentezleri, kaynak indeksleri ve eşleştirme belgeleri ham mesajların birebir kopyası değildir.
- Kaynak ZIP'te mevcut proje klasörleriyle eşleşen 231 ham sohbet Markdown dosyası (19.087.703 bayt) bulunduğu önceki eşleştirme raporunda kayıtlıdır; bunlar bu güncellemede de GitHub'a aktarılmamıştır.
- Görsel, PDF ve diğer ikili eklerin tamamı depoda bulunmaz. Kaynak indekslerinde belirtilmeleri, ikili içeriğin GitHub'a aktarıldığı anlamına gelmez.

Dolayısıyla bu depo, proje devri için yapılandırılmış dokümantasyon ve kaynak izlenebilirliği sağlar; ham transkriptler ve tüm ekler dahil tam, bağımsız bir kaynak kopyası değildir.

## 5. Denetim sonucu

| Kontrol | Sonuç |
|---|---|
| Hedef dal `archive_v2` | Geçti |
| Proje kategorileri ve toplam sayım | Geçti |
| 54/54 temel doküman seti | Geçti |
| Kaynak referanslarının kapsam ayrımı | Geçti |
| Ham sohbetlerin yüklenmemesi | Kullanıcı talimatına uygun |
| Tüm ham eklerin bağımsız kopyası | Kapsam dışı / mevcut değil |
| Kod, build, deployment veya fiziksel prototip doğrulaması | Bu denetimin kapsamı dışında |

Bu denetim belge ve Git ağacı doğrulamasıdır; projelerin uygulama kodunun, build'lerinin, canlı servislerinin veya fiziksel prototiplerinin çalıştığını kanıtlamaz.


## 6. Kaynak zaman çizelgeleri — 2026-12-26 güncellemesi

ZIP içindeki proje bazlı `TIMELINE_VE_KARARLAR.md` kaynakları karşılaştırıldı. Mevcut GitHub proje yapısıyla eşleşmesi doğrulanan **40 proje** için bu dosya oluşturuldu ve her ilgili README'ye bağlantı eklendi:

| Kategori | Zaman çizelgesi |
|---|---:|
| Uygulama | 20 |
| Yazarlık | 16 |
| Fiziksel | 4 |
| **Toplam** | **40** |

Eşleştirme sırasında aynı ZIP klasöründe bulunmanın aynı ürün/kanon anlamına gelmediği esas alındı. Özellikle AI Whispers / YouTube Nişleri, Kromatik Sudoku / Üçgen Oyunu, Şeytanın Laneti / Şeytanın Gözyaşları, Son Kitap / Kitap Parçaları Arşivi, Yatırım Araştırma Asistanı / TradingView Bot ve Dünyanın Sonu / Men Rabbüke ayrımları belgelendi.

Zaman çizelgeleri ham sohbet transkriptleri değildir; tarih, kaynak dosya adı, kullanıcı tarafından belirtilen kararlar, açık noktalar ve kaynak sınırlarını özetler. Ham sohbet Markdown, `conversations-000.json`, `conversations-001.json`, ZIP ve ikili ekler GitHub'a yüklenmedi.

## 7. Son doğrulama

- Denetim anındaki `archive_v2` HEAD: `f472364673dd62a19c577bce9bd4c4d8f9298de4`.
- Recursive Git tree eksiksiz döndü (`truncated: false`).
- 54 proje klasörünün 54'ünde altı temel belge seti mevcut.
- 40 zaman çizelgesi dosyası mevcut: 20 Uygulama, 16 Yazarlık, 4 Fiziksel.
- Git tree içinde `ham_sohbetler`, `conversations-000.json` veya `conversations-001.json` yolu bulunmadı.
- Depo görünürlüğü **public** olarak doğrulandı; bu nedenle ham transkript aktarımına başlanmadı.


## 8. Kaynak zaman çizelgeleri — ikinci tamamlama turu (2026-12-26)

Önceki 40 zaman çizelgesine ek olarak, zaman çizelgesi bulunmayan 14 proje için mevcut kaynak sentezleri ve manifest kayıtları incelenerek belge oluşturuldu.

| Kategori | Önceki | Bu tur | Güncel toplam |
|---|---:|---:|---:|
| Uygulama | 20 | 10 | 30 |
| Yazarlık | 16 | 4 | 20 |
| Fiziksel | 4 | 0 | 4 |
| **Toplam** | **40** | **14** | **54** |

Bu turdaki projeler: Algoritmik Ticaret Araştırma Sistemi, Fiziksel Tetris, İlham Uygulaması, Kitap Parçaları Arşivleme, Kur’an Çeviri Uygulaması, Outlook E-posta Arşivleme, Spotify Playlist Scraper, TradingView Bot, Triangle / Üçgen Oyunu, Etkileşimli Film Afişi Duvarı, Çocuklarla Barış Mümkün Mü?, Podcast Projesi, Sonsuz Merdiven ve Tanrı ile Diyalog.

Bazı kaynaklar yalnızca sohbet başlığı/manifest veya sentez düzeyindedir. Eksik içerik açıkça belirtilmiş, olay örgüsü veya teknik karar uydurulmamıştır. Asistan önerileri kullanıcı kararı olarak işaretlenmemiştir. Ham sohbetler, ZIP, JSON dışa aktarımları ve ikili ekler aktarılmamıştır.
