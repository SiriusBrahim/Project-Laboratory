# archive_v2 — Güncel Yapısal ve Kaynak Denetimi

**Denetim tarihi:** 2026-12-26  
**Denetlenen dal:** `archive_v2`  
**Kapsam:** Git ağacı, proje klasörleri, standart doküman seti, kaynak referansları ve ham sohbet aktarım sınırı.

## 1. Dal ve depo sınırları
- Yalnızca `archive_v2` hedeflenmiştir.
- Depo görünürlüğü public olduğundan ham sohbetler, ZIP ve JSON dışa aktarımları yüklenmemiştir.
- `main` dalına bu güncelleme kapsamında değişiklik yapılmamıştır.

## 2. Proje envanteri — güncel hedef sayım
| Kategori | Proje klasörü |
|---|---:|
| `projeler/Uygulama` | 32 |
| `projeler/Yazarlık` | 21 |
| `projeler/Fiziksel` | 4 |
| **Toplam** | **57** |

## 3. Standart doküman kontrolü
57 proje klasörünün her birinde şu altı dosya bulunmalıdır:
- `README.md`
- `PROJECT_HISTORY.md`
- `CURRENT_STATUS.md`
- `DECISIONS.md`
- `NEXT_STEPS.md`
- `sources/DETAILED_SOURCE_SYNTHESIS.md`

Bu güncellemede üç yeni proje için standart dosyalar oluşturuldu. Nihai Git tree doğrulaması aşağıda kayıt altına alınacaktır.

## 4. Kaynak kapsamı ve ham veri sınırı
Kaynak ZIP indeksi 83 proje/konu kümesi, 623 ham sohbet (524 Gemini, 99 ChatGPT) ve 5.797 mesaj bildirir. Bu klasörlerin tümü proje değildir; genel konu koleksiyonları ve tek seferlik sohbetler ayrıdır.
Ham sohbet Markdown, `conversations-000.json`, `conversations-001.json`, ZIP ve ikili ekler bu dala yüklenmemiştir.

## 5. Zaman çizelgeleri
Önceki 54 projede zaman çizelgesi oluşturulmuştu. Bu turda üç yeni proje için de `TIMELINE_VE_KARARLAR.md` eklendi. Hedef toplam 57'dir.

## 6. Yeni proje eşleştirmeleri
- `Diger/ai-debate-hub` → `Uygulama/ai-debate-hub`: yalnızca Canvas oluşturma beyanı vardır; işlevler doğrulanmamıştır.
- `Diger/bilimkurgu-evreni-gelistirme` → `Yazarlık/bilimkurgu-evreni-gelistirme`: iki medeniyetli gelecek fikri; erken yaratıcı konsept.
- `Diger/kurumsal-uygulama-mimarisi` içindeki Second Brain AI önerisi → `Uygulama/second-brain-ai`.
- Aynı kaynak sohbetin kurumsal omurga bölümü, mevcut Sirius Enterprise Nexus projesine bağlandı. İki ürün birleştirilmedi.

## 7. Sınırlar
- Genel konu kümeleri (bilim, din, felsefe, donanım, sağlık, yatırım ve genel/tek seferlik sohbetler) proje klasörlerine dönüştürülmedi.
- `Ust_Marka/sirius-brahim-kisisel-marka` mevcut iki ana kategoriye zorla yerleştirilmedi.
- `TÜRKÎ CAN` albüm kapağı tasarım kaydı için ayrı proje kategorisi/ürün kimliği doğrulanmadığından yeni klasör açılmadı.
- Hiçbir ham transkript veya ikili ek yüklenmedi.

## 8. Denetim sınırları
Bu rapor belge ve Git ağacı denetimidir. Kod, build, deployment, canlı servis, güvenlik testi veya fiziksel prototip doğrulaması değildir.
