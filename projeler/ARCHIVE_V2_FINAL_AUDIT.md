# archive_v2 — Güncel Yapısal ve Kaynak Denetimi

**Denetim tarihi:** 29.12.2026
**Hedef dal:** `archive_v2`

## 1. Kanonik proje envanteri

| Kategori | Proje sayısı |
|---|---:|
| Uygulama | 33 |
| Yazarlık | 21 |
| Fiziksel | 4 |
| **Toplam** | **58** |

Kategori indeksleri gerçek proje kökleriyle eşleşmelidir. Son kaynak ayrıştırmasında Mobil Lades'in aynı Gemini konuşmasındaki bağımsız kelime-grid fikri `Uygulama/kelime-labirenti` olarak ayrıldı.

## 2. Standart proje belge seti

Her proje kökünde bulunması gereken yedi belge:
- `README.md`
- `PROJECT_HISTORY.md`
- `CURRENT_STATUS.md`
- `DECISIONS.md`
- `NEXT_STEPS.md`
- `TIMELINE_VE_KARARLAR.md`
- `sources/DETAILED_SOURCE_SYNTHESIS.md`

Kelime Labirenti için yedi standart belge oluşturuldu. Kaynak segmenti, orijinal tam Gemini transkripti başka projede zaten korunduğu için tekrar yüklenmedi.

## 3. 29.12.2026 son kaynak karşılaştırması

- **Android Icon Pack:** 1 ChatGPT sohbeti / 2 mesaj. Mevcut belge seti ham kullanıcı talebini doğru yansıtıyor; yeni karar veya kapsam düzeltmesi gerekmedi.
- **AR Görev ve Yerel Ödül Uygulaması:** 1 ChatGPT sohbeti / 2 mesaj. Yerel işletme indirimleri, görev tamamlama ve AR motivasyon noktaları doğru eşlenmiş.
- **At Yarışı Analiz Programı:** 1 ChatGPT sohbeti. Kullanıcı yalnızca tahmin odaklı sistem istedi; ROI/bahis optimizasyonu hedef değil. Son iki günden artımlı güncelleme ve her hipodrom/koşu için ayrı tahmin beklentisi belgelendi. JSON ek metadata'sında iki `tjk_turkish_only.db` (77,615,104 byte) ve bir CSV (7,766 byte) kaydı bulundu; dosya baytları erişilebilir ZIP/repo içinde olmadığı için içerikleri incelenmedi.
- **Element Savaş Oyunu:** 1 Gemini + 1 ChatGPT sohbeti. ChatGPT JSON'unda 3 mesaj kaydı ve 2,775 byte Gemini tavsiye eki doğrulandı; sentezdeki kaynak sayısı ve ChatGPT indeksindeki mesaj sayısı düzeltildi. Ek bilimsel/kimyasal doğrulama değildir.
- **Mobil Lades / Kelime Labirenti:** 19.03.2026 Gemini konuşmasının ilk iki turu Lades'e; 09.04.2026 tarihli sonraki üç turu ayrı Kelime Labirenti fikrine aittir. ChatGPT Lades sohbeti Lades'e atanır. Orijinal Gemini transkripti tek kopya olarak korunur.

## 4. Kanıt ve güven sınırı

- Kaynak sohbet indeksleri tam transkript veya ek dosya kopyası değildir.
- Sohbetlerde raporlanan kod/komut/çıktılar, güncel kod veya çalışan uygulama kanıtı sayılmaz.
- At Yarışı DB/CSV eklerinin metadata'sı doğrulanmıştır; içerikleri doğrulanmamıştır.
- Element Savaş ekindeki kimya örnekleri oyun önerisidir; gerçek kimyasal doğruluk/güvenlik kanıtı değildir.
- Ham dışa aktarım ZIP/JSON dosyaları GitHub dalına eklenmemiştir. Kelime Labirenti için de ham transkript çoğaltılmamıştır.

## 5. Son doğrulama

- Proje ağacı doğrulama commit'i: `5fb34b9dda117f3541438fe0cb3fa404408c9922`.
- Recursive Git tree: **914 kayıt**, kesilme yok; son audit belgesi commit'i `1849a6b8418130ec0827860207ec175abde107cb` ile dosya içeriği güncellendi, proje yolları değişmedi.
- Kategori indeksi: Uygulama **33/33** gerçek proje köküyle birebir eşleşiyor.
- Standart yedi belge seti: **0/58 eksik**.
- Farklı proje kökleri arasında birebir aynı blob içeriği: **0**.
- Kelime Labirenti projesinde ham sohbet kopyası bulunmuyor; tam Gemini transkripti Mobil Lades klasöründe tek kopya olarak korunuyor.
- Hedef dal: `archive_v2`.
