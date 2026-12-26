# Gemini + ChatGPT Birleşik Proje Dışa Aktarımı — Eşleştirme ve Güncelleme Raporu

**Kaynak:** Kullanıcının sağladığı `tum_projeler_tam_export.zip`  
**Hedef:** Yalnızca `archive_v2` dalı

## Kaynak arşivinin kapsamı
ZIP ana indeksi:
- 83 proje/konu kümesi
- 623 ham sohbet: 524 Gemini, 99 ChatGPT
- 5.797 mesaj

83 kümenin tümü yazarlık/uygulama/fiziksel proje değildir. Genel konu koleksiyonları, tek seferlik sohbetler, marka çalışması ve iş fikirleri de bulunur.

## archive_v2 güncel proje yapısı
| Kategori | Proje klasörü |
|---|---:|
| Uygulama | 32 |
| Yazarlık | 21 |
| Fiziksel | 4 |
| **Toplam** | **57** |

## Son eklenen projeler ve eşleştirmeler
- `Diger/ai-debate-hub` → `Uygulama/ai-debate-hub`. Yalnızca 2026-10-21 Gemini Canvas oluşturma beyanı vardır; Canvas içeriği ve işlevleri dışa aktarımda yoktur.
- `Diger/bilimkurgu-evreni-gelistirme` → `Yazarlık/bilimkurgu-evreni-gelistirme`. 2026-03-20 tarihli iki Gemini sohbeti, teknolojik olarak ayrışmış iki topluluk fikrini ve AI kaynaklı çöküş temasını içerir.
- `Diger/kurumsal-uygulama-mimarisi` içindeki `Second Brain AI` kişisel operasyon merkezi fikri ayrı `Uygulama/second-brain-ai` projesine ayrıldı. Kullanıcı 2026-04-26 tarihinde fikrin daha sonra ele alınmak üzere korunmasını istedi.
- Aynı 2026-04-25/26 Gemini sohbetinin kurumsal platform bölümü mevcut `Uygulama/sirius-enterprise-nexus` projesine eklendi. İki uygulama aynı ürün olarak birleştirilmedi. SEN kaynak referansı 4 sohbet / 38 mesaj olarak güncellendi.

## Diger koleksiyonlarının sınıflandırılması
35 `Diger` kümesinin çoğu genel bilgi/tek seferlik konu arşividir; yeni proje olarak dönüştürülmedi. Bilim, din, felsefe, sağlık, donanım, sosyal iletişim ve yatırım konuları ayrı bir ana kategoriye zorla taşınmadı.
- `Diger/beslenme-ve-kilo-takibi` gibi sağlıkla ilişkili kişisel içerikler proje arşivine aktarılmadı.
- `Diger/kpss-tercih-listesi` ve `Diger/kpss-ve-akademik-performans-takibi` kapsam dışıdır.
- `Diger/genel-ve-tek-seferlik` tekil sohbet koleksiyonudur, proje değildir.

## Kategori belirsizliği nedeniyle bekletilenler
- `Ust_Marka/sirius-brahim-kisisel-marka`: kişisel marka/kimlik çalışması mevcut iki ana kategoriye zorla yerleştirilmedi.
- `Diger/turk-can`: anthem/album-cover tasarım kaydı; ayrı bir yazarlık veya uygulama projesi olduğu doğrulanmadığından taşınmadı.

## Daha önceki eşleştirme kararları
- `Is_Fikirleri/havuzlu-kafe-tasarimi` → `Fiziksel/dogal-kafe-bahce-lezzet`.
- `Is_Fikirleri/podcast-projesi` → `Yazarlık/podcast-projesi`.
- `Uygulama/dort-islem-bulmaca-oyunu` → `Uygulama/matematik-islem-bulmacasi`.
- `Yazarlık/dunyanin-sonu-kisa-filmi` → `Yazarlık/men-rabbuke`.
- Şeytanın Laneti ve Şeytanın Gözyaşları ayrı tutuldu.
- TradingView Bot, Yatırım Araştırma Asistanı ve Algoritmik Ticaret Araştırma Sistemi ayrı tutuldu.
- Kromatik Sudoku ve Triangle / Üçgen Oyunu ayrı tutuldu.
- AI Whispers ve YouTube Film Tanıtım Shorts ayrı tutuldu.

## Ham sohbet ve ek aktarım sınırı
Ham sohbet Markdown, ZIP, `conversations-000.json`, `conversations-001.json` ve ikili ekler bu dala yüklenmedi. Depo public olduğu için kişisel yazışma ve olası gizli bilgi riski gözetildi.
