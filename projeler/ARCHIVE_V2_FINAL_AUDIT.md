# archive_v2 — Güncel Yapısal ve Kaynak Denetimi

**Denetim tarihi:** 2026-12-26  
**Denetlenen dal:** `archive_v2`  
**Kapsam:** Git ağacı, proje klasörleri, standart doküman seti, kaynak referansları ve ham sohbet aktarım sınırı.

## 1. Dal ve depo sınırları
- Yalnızca `archive_v2` hedeflenmiştir.
- Depo görünürlüğü public olduğundan ham sohbetler, ZIP ve JSON dışa aktarımları yüklenmemiştir.
- `main` dalına bu güncelleme kapsamında değişiklik yapılmamıştır.

## 2. Proje envanteri — doğrulanmış sayım
| Kategori | Proje klasörü |
|---|---:|
| `projeler/Uygulama` | 32 |
| `projeler/Yazarlık` | 21 |
| `projeler/Fiziksel` | 4 |
| **Toplam** | **57** |

## 3. Standart doküman kontrolü
57 proje klasörünün her birinde şu altı dosya mevcuttur:
- `README.md`
- `PROJECT_HISTORY.md`
- `CURRENT_STATUS.md`
- `DECISIONS.md`
- `NEXT_STEPS.md`
- `sources/DETAILED_SOURCE_SYNTHESIS.md`

57 projenin tamamında ayrıca `TIMELINE_VE_KARARLAR.md` bulunmaktadır. Zaman çizelgesi bulunan 14 önceki projeye ait README bağlantıları bu turda tamamlandı; üç yeni proje README'si de zaman çizelgesine bağlandı.

## 4. Kaynak kapsamı ve ham veri sınırı
Kaynak ZIP indeksi 83 proje/konu kümesi, 623 ham sohbet (524 Gemini, 99 ChatGPT) ve 5.797 mesaj bildirir. Bu klasörlerin tümü proje değildir; genel konu koleksiyonları ve tek seferlik sohbetler ayrıdır.
Ham sohbet Markdown, `conversations-000.json`, `conversations-001.json`, ZIP ve ikili ekler bu dala yüklenmemiştir.

## 5. Yeni proje eşleştirmeleri
- `Diger/ai-debate-hub` → `Uygulama/ai-debate-hub`: yalnızca Canvas oluşturma beyanı vardır; işlevler doğrulanmamıştır.
- `Diger/bilimkurgu-evreni-gelistirme` → `Yazarlık/bilimkurgu-evreni-gelistirme`: iki medeniyetli gelecek fikri; erken yaratıcı konsept.
- `Diger/kurumsal-uygulama-mimarisi` içindeki Second Brain AI önerisi → `Uygulama/second-brain-ai`.
- Aynı kaynak sohbetin kurumsal omurga bölümü, mevcut Sirius Enterprise Nexus projesine bağlandı. İki ürün birleştirilmedi. SEN kaynak referansı 4 sohbet / 38 mesaja güncellendi.

## 6. Sınıflandırma sınırları
- Genel konu kümeleri (bilim, din, felsefe, donanım, sağlık, yatırım ve genel/tek seferlik sohbetler) proje klasörlerine dönüştürülmedi.
- `Ust_Marka/sirius-brahim-kisisel-marka` mevcut iki ana kategoriye zorla yerleştirilmedi.
- `TÜRKÎ CAN` albüm kapağı tasarım kaydı için ayrı proje kategorisi/ürün kimliği doğrulanmadığından yeni klasör açılmadı.
- Hiçbir ham transkript veya ikili ek yüklenmedi.

## 7. Son Git ağacı doğrulaması
- Recursive tree: `truncated: false`.
- Proje klasörü: **57** (Uygulama 32, Yazarlık 21, Fiziksel 4).
- Zaman çizelgesi: **57**.
- Altı temel dosya seti eksik proje: **0**.
- `ham_sohbetler`, `conversations-000.json`, `conversations-001.json` yolları: **0**.
- Doğrulama öncesi commit: `fafaf9eb2ab962f00392639636c8c7fe49f0d46b`.
- Bu rapor güncellemesi öncesi branch HEAD: `f8de67c3bfe1a524ea42da37f35168998e7d9227`.

## 8. Denetim sınırları
Bu rapor belge ve Git ağacı denetimidir. Kod, build, deployment, canlı servis, güvenlik testi veya fiziksel prototip doğrulaması değildir.
