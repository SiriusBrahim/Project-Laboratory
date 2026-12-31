# Project-Laboratory Portföy Yapısı Denetimi
**Tarih:** 2026-12-31  
**Denetlenen dal/commit:** `main` / `8de83788c392ffa7ad7bf28fb5af7a2190fffe2c`  
**Denetim türü:** Salt okunur envanter, dosya ağacı, Markdown bağlantıları, kaynak manifestleri ve kategori tutarlılığı taraması.

## 1. Kapsam ve yöntem

Bu rapor Project-Laboratory deposunun proje kataloğu niteliğindeki dosyalarını değerlendirir. Ayrı kaynak kod depolarına erişilmedi; bu nedenle uygulamaların derlenebilirliği, çalışma zamanı veya cihaz testleri hakkında sonuç çıkarılmaz. Proje README'leri ve depo içindeki yerel belgeler incelendi. Eser metinleri değiştirilmedi.

Kontroller:
- GitHub recursive tree ve blob envanteri.
- Her bir kök proje klasöründeki README'nin varlığı, boş olmaması ve H1 başlığı.
- 76 proje README'si ile altı merkezi Markdown belgesindeki göreli bağlantılar.
- Harici kaynak manifestlerindeki hedef yolların mevcut Git ağacıyla karşılaştırılması.
- Kategori dizinleri, ana README ve ilerleme takip dosyasının karşılaştırılması.
- Açık PR'ların kapsamının ve çakışma risklerinin kaydı.

## 2. Envanter sonucu

| Kategori | Klasör | Kayıt |
|---|---|---:|
| Yazılı eserler — aktif | `eserler/aktif/` | 3 |
| Yazılı eserler — taslak | `eserler/taslak/` | 13 |
| Yazılım/ürün — aktif | `projeler/aktif/` | 19 |
| Yazılım/ürün — taslak | `projeler/taslak/` | 34 |
| Fiziksel projeler | `projeler/Fiziksel/` | 4 |
| İş fikirleri | `projeler/Is_Fikirleri/` | 3 |
| **Toplam** | | **76** |

- 76 proje klasörünün tamamında kök `README.md` mevcut.
- Denetlenen commit ağacında 1.039 Git tree kaydı ve 829 dosya blob'u var.
- Sıfır baytlık blob bulunmadı.
- `archive_v2/` arşiv klasörü 29 projede mevcut.
- `docs/ARCHIVE_V2_MAIN_MERGE_PROGRESS.md` dosyasında 58/58 aktarım tamamlanmış; açık checkbox yok.

## 3. Yapısal ve bağlantı kontrolleri

**Başarılı:**
- 76/76 proje README'si boş değil ve H1 başlığı içeriyor.
- 76 proje README'sindeki göreli Markdown bağlantıları kontrol edildi; mevcut olmayan dosyaya giden doğrulanmış bağlantı bulunmadı.
- `README.md`, `EK-PROJELER-INDEKS.md`, `KAYNAK_VE_DOGRULUK_NOTLARI.md`, `AGENTS.md`, `GEMINI.md` ve `KARARLAR.md` içindeki göreli bağlantılarda da bozuk hedef bulunmadı.
- Bir README'deki `archive_v2/` bağlantısı dosya değil klasör hedefidir; klasörün içeriği ve `README.md` dosyası mevcuttur. Bu nedenle bozuk bağlantı sayılmadı.

**Harici kaynak manifestleri:**
- 40 adet `EXTERNAL_SOURCES.md` bulundu.
- Beş manifestte `Destination` alanları mevcut depo yollarıyla uyuşmayan eski kök yolları gösteriyor:
  - Yankı Odası
  - AI Yatırım Araştırma Asistanı
  - Gölge Han: 313
  - Vortex Drift
  - Kromatik Piramit Sudoku
- Bu beş örnekte örneklenen dosyaların gerçek kopyaları yeni proje klasörlerinin `archive_v2/sources/external_sources/` altında bulundu. Bu bulgu dosya kaybı değil, taşınma sonrası manifest hedef yolu güncelleme/izleme borcudur. Tarihsel kaynak kayıtları sessizce değiştirilmedi.

## 4. Kategori ve indeks tutarlılığı

### 4.1 Doğru yerleşimler
- Podcast Projesi, YouTube Film Tanıtım Shorts ve AI Whispers `projeler/Is_Fikirleri/` altında.
- AI Whispers bir YouTube içerik kanalı olduğundan yazılı eserler koleksiyonuna taşınmamalı.
- Cheri Cheri Lady klasöründeki içerik şarkı denemesi değil, 1986'da geçen romantik kurgu çalışmasıdır. Spotify & yt-dlp ise medya metadata/arşivleme otomasyonudur. Bunlar tek seferlik Suno/şarkı/müzik denemeleriyle karıştırılmadı.
- Antik Bilgi Ağı ile Antik Bağlam Ağı README'leri aralarındaki ilişkiyi açıklıyor; aynı proje oldukları varsayılmamış.
- AI Yazar Stüdyosu, AI Yazar Unified ve Narrative Studio Pro ayrı uygulama/ürün hatları olarak tanımlanmış; README'lerde veri ve kod tabanlarının otomatik birleştirilmemesi gerektiği belirtilmiş.
- Spotify Playlist Scraper tarihsel fikri ile Spotify & yt-dlp pipeline'ı ilişkili fakat aynı ürün/kod tabanı olarak doğrulanmamış.

### 4.2 Düzeltme gerektiren katalog tutarsızlıkları
1. Ana `README.md`, `Is_Fikirleri` için üç kayıt olduğunu söylüyor; ancak bölüm tablosunda yalnızca Podcast ve YouTube Film Tanıtım Shorts listelenmiş. **AI Whispers satırı eksik.**
2. Ana README `projeler/taslak/` için 35 proje taslağı bildiriyor; mevcut doğrudan proje klasörü ve README sayısı **34**. Sayım, kategori dizininin kendisini proje olarak saymamalı.
3. Ana README'nin Kromatik Piramit Sudoku ayrıntısında eski `1–27` sayı havuzu yer alıyor. `KAYNAK_VE_DOGRULUK_NOTLARI.md` güncel tasarım kaydının 405 hücreli geometri olduğunu belirtiyor. Ana README ayrıntısı güncel proje README'siyle eşleştirilmeli.
4. `KAYNAK_VE_DOGRULUK_NOTLARI.md` içindeki 16 Aralık 2026 envanter sayıları tarihsel bir kesit olarak kalabilir; ancak yeni 31 Aralık envanter özeti eklenmediği için güncel sayım kaynağı olarak kullanılmamalı.
5. Bir Günlüğüne İnsan Olsaydın, Dünyanın Sonu, Cheri Cheri Lady ve Şeytanın Laneti yazılı eser niteliğinde olmasına rağmen `projeler/` altında tutuluyor. Ana README bunları ayrıca “Ayrı Yazım Çalışmaları” olarak tanımlıyor. Bu, tarihsel yerleşim olabilir; `eserler/` altına taşınmaları otomatik yapılmadı. Kullanıcı kararı olmadan klasör taşınmamalı ve mevcut bağlantılar kırılmamalı.
6. Gölge Han: 313 hem kitap el yazması hem de yazarlık asistanı kapsamı taşıyan hibrit kayıt olarak tanımlanıyor. Mevcut klasör konumu korunmalı; yalnızca edebî eser sayımıyla otomatik taşınmamalı.

## 5. Açık PR ve sahiplik sınırları

Denetim anında açık olan PR'lar:
- #24 — Gemini health-check doğrulamaları.
- #18 — ChatGPT proje denetimi; Antik Bağlam Ağı özelinde.
- #16 ve #15 — Gemini yazarlık/proje inceleme otomasyonları.
- #14 — ChatGPT yazarlık durum ve devir kaydı.
- #3 ve #2 — Gemini yazarlık ve proje değerlendirme raporları.

Bu PR'lar denetim sırasında değiştirilmedi, birleştirilmedi veya kapatılmadı. #15 ve #16 ana `README.md` dosyasına da dokunduğu için katalog düzeltmeleri bu PR'ların sonucu görülmeden uygulanmamalı. #18'in proje bazlı Antik Bağlam Ağı değerlendirmesi bu genel yapısal raporla çakışmayacak şekilde ayrı bırakıldı.

## 6. Sonuç ve önerilen sıra

**Yapısal bütünlük:** İyi. Proje klasörlerinin tümünde README var; denetlenen yerel bağlantılarda gerçek kırık hedef bulunmadı; sıfır bayt dosya yok.

**Düzeltme kuyruğu:**
1. Açık #15/#16 PR'larının `README.md` değişiklikleri sonuçlandıktan sonra ana katalog sayıları ve AI Whispers satırını güncelle.
2. Kromatik Piramit Sudoku'nun ana README ayrıntısını güncel 405 hücreli tasarımla eşleştir.
3. Beş eski harici kaynak manifesti için eski hedef yolu ile güncel depo yolunu ayrı sütun/notla ilişkilendir; kaynak geçmişini silme.
4. Dört yazılı eser kaydının `projeler/` altında kalıp kalmayacağına ilişkin tek bir kategori kararı al; onay gelmeden taşıma yapma.
5. Sonraki denetim turunda proje bazlı içerik/teknik incelemeyi, mevcut Gemini ve ChatGPT PR'larıyla sahiplik çakışması yaratmadan sürdür.

Bu rapor bir yapısal envanter denetimidir; yazılı eserlerin edebî değerlendirmesi veya harici uygulama depolarının kod/test denetimi değildir.

## 7. Aktif proje kartlarının içerik metaverisi

`projeler/aktif/` altındaki 19 kök proje README'si ayrıca tarandı:
- 19/19 dosyada proje başlığı ve durum alanı mevcut.
- 18/19 dosyada açık bir `Tür` alanı var; AI Yazar Stüdyosu: Çift Yazar Sistemi README'sinde bu alan ayrı bir metaveri satırı olarak tanımlanmamış.
- 12/19 aktif proje README'sinde aynı genel açık iş maddesi bulunuyor: “Güncel kod/durum taraması yap ve öncelikli açık maddeleri güncelle.” Bu bir kod hatası değildir; aktif kartların teknik durumlarının kaynak depo/çalıştırma kanıtıyla güncellenmesi gerektiğini gösteren takip borcudur.
- Bu kartlardaki “Kurulu”, “Tamamlanmış”, “Yayında” gibi ifadeler tarihsel proje beyanı olarak okunmalı; Project-Laboratory deposunda kaynak kod veya test bulunmadığı durumlarda bağımsız doğrulama sayılmamalıdır.

Bu turda ayrı kaynak kod depolarında build/test çalıştırılmadı ve hiçbir proje durumu tamamlandı olarak yeniden etiketlenmedi.
