# archive_v2 — Güncel Yapısal ve Kaynak Denetimi

**Denetim tarihi:** 2026-12-25  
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
