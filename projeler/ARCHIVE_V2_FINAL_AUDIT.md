# archive_v2 — Güncel Yapısal ve Kaynak Denetimi

**Denetim tarihi:** 2026-12-29  
**Hedef dal:** `archive_v2`  
**Kapsam:** ZIP içe aktarma, kanonik proje klasörleri, kategori indeksleri, temel arşiv belgeleri ve kaynak sınırları.

## 1. Dal ve depo sınırları
- Bu işlem yalnızca `archive_v2` dalında yürütülmüştür.
- `main` ve diğer dallar hedeflenmemiştir.
- Ham sohbet dışa aktarımları, `conversations-000.json`, `conversations-001.json` ve ZIP dosyalarının ham sohbet içerikleri GitHub'a yüklenmemiştir.
- Proje kaynak arşivleri ve kullanıcı tarafından ayrıca sağlanan proje materyalleri ilgili proje klasörlerinde tutulur.

## 2. Kanonik proje envanteri

| Kategori | Proje klasörü |
|---|---:|
| `projeler/Uygulama` | 31 |
| `projeler/Yazarlık` | 21 |
| `projeler/Fiziksel` | 4 |
| **Toplam** | **56** |

Kategori ana sayfaları ve `projeler/README.md` bu sayılarla eşleştirilmiştir. Kategori `README.md` dosyaları proje klasörü olarak sayılmamıştır.

## 3. Arşiv içe aktarma ve normalizasyon
29.12.2026 ZIP içe aktarma raporunda ilk aktarım için 2 yeni klasör, 227 eklenen dosya, 301 güncellenen temel belge ve 32 korunarak atlanan ek dosya kaydedilmiştir. Sonraki proje sınırı denetiminde yeni klasörlerin ayrı proje olmadığı belirlenmiştir:
- `balikgozu-galeri` → `web-uygulama-gelistirme`
- `dunyanin-sonu-kisa-filmi` → `men-rabbuke`
- `fiziksel-tetris` → `Fiziksel/soma-pentomino-bulmacasi`

Üç tekrar klasörü kaldırılmış; 23.12.2026 ayrıntılı Soma/Pentomino kaynak arşivi kanonik Fiziksel klasöre taşınmıştır. Ayrıntılar: [Proje sınırları ve tekrar denetimi](PROJECT_BOUNDARY_AND_DUPLICATE_AUDIT_2026-12-29.md).

## 4. Standart belge seti
Her kanonik proje klasöründe şu temel belgeler bulunmalıdır:
- `README.md`
- `PROJECT_HISTORY.md`
- `CURRENT_STATUS.md`
- `DECISIONS.md`
- `NEXT_STEPS.md`
- `TIMELINE_VE_KARARLAR.md`
- `sources/DETAILED_SOURCE_SYNTHESIS.md`

Güncel recursive Git ağacı doğrulamasında bu yedi dosyanın 56 proje klasörünün tamamında bulunması beklenen kontrol maddesidir. Kaynak içeriğinin ham transkriptle aynı şey olmadığı, her proje sentezinde ayrıca belirtilmelidir.

## 5. Kaynak kapsamı ve ham veri sınırı
Kaynak ZIP indeksi daha önce 83 proje/konu kümesi, 623 ham sohbet (524 Gemini, 99 ChatGPT) ve 5.797 mesaj bildirir. Bu kümelerin tümü bağımsız proje değildir; genel konu koleksiyonları ve tek seferlik sohbetler ayrı tutulmuştur.

Ham sohbet Markdown transkriptleri ve JSON dışa aktarımları bu dala yüklenmemiştir. Dosya adı, konuşma kimliği ve mesaj sayısı referansları tam transkript yerine geçmez.

## 6. Proje sınırları
- Dinozor-UFO romanı ve Men Rabbüke kısa filmi ayrı tutulur.
- AI Yazar Stüdyosu, AI Whispers, Podcast ve YouTube Film Tanıtım Shorts farklı ürün/içerik fikirleridir.
- Yatırım Araştırma Asistanı, TradingView Bot ve Algoritmik Ticaret Araştırma Sistemi ayrı tutulur.
- Sirius Enterprise Nexus ve Second Brain AI ayrı tutulur.
- Matematik İşlem Bulmacası, Triangle Oyunu ve Kromatik Sudoku ayrı tutulur.
- Gölge Han, Yankı Odası, Şeytanın Laneti ve Şeytanın Gözyaşları ayrı eserler olarak korunur.
- Kişisel marka işi, yeni kategori onayı olmadığı için aktarılmamıştır.

## 7. Son denetim notu
Bu rapor yapısal ve dokümantasyon denetimidir. Kaynak kodun derlenebilirliği, uygulama testi, canlı servis, güvenlik, lisans, ticari fizibilite veya fiziksel üretim doğrulaması değildir.