# Gemini + ChatGPT Birleşik Proje Dışa Aktarımı — Eşleştirme ve Güncelleme Raporu

**Kaynak:** Kullanıcının sağladığı tum_projeler_tam_export.zip  
**Hedef:** Yalnızca archive_v2 dalı

## Kaynak arşivinin kapsamı

ZIP ana indeksi şu büyüklükleri bildiriyor:
- **83** klasörlenmiş proje/konu kümesi
- **623** ham sohbet: 524 Gemini, 99 ChatGPT
- **5.797 mesaj**

Bu 83 klasörün tümü Yazarlık/Uygulama/Fiziksel proje değildir. Arşivde genel konu koleksiyonları, tek seferlik sohbetler, marka çalışması ve iş fikirleri de bulunur.

## archive_v2 güncel proje yapısı

| Kategori | Proje klasörü |
|---|---:|
| projeler/Uygulama | 30 |
| projeler/Yazarlık | 20 |
| projeler/Fiziksel | 4 |
| **Toplam** | **54** |

Toplam **49 proje klasörüne** sources/gemini-chatgpt-export-reference.md eklendi. Bu dosyalar kaynak sohbet adlarını, Gemini/ChatGPT sayımlarını, tarihleri, içerik kapsamını ve belirsizlikleri kaydeder. İlgili README dosyalarına bağlantı eklendi.

## Yeni açılan 14 proje klasörü

### Uygulama
- [Algoritmik Ticaret Araştırma Sistemi](Uygulama/algoritmik-ticaret-arastirma/README.md)
- [Kur’an Çeviri Uygulaması](Uygulama/kuran-ceviri-uygulamasi/README.md)
- [İlham Uygulaması](Uygulama/ilham-uygulamasi/README.md)
- [Outlook E-posta Arşivleme](Uygulama/outlook-eposta-arsivleme/README.md)
- [Spotify Playlist Scraper](Uygulama/spotify-playlist-scraper/README.md)
- [Etkileşimli Film Afişi Duvarı](Uygulama/web-uygulama-gelistirme/README.md)

### Yazarlık / içerik
- [AI Whispers](Yazarlık/ai-whispers/README.md)
- [Kötü Karakter Tasarımı](Yazarlık/kotu-karakter-tasarimi/README.md)
- [Sonsuz Merdiven Düşünce Deneyi](Yazarlık/sonsuz-merdiven-dusunce-deneyi/README.md)
- [Podcast Projesi](Yazarlık/podcast-projesi/README.md)
- [YouTube Film Tanıtım Shorts](Yazarlık/youtube-film-tanitim-shorts/README.md)

### Fiziksel
- [Soma / Pentomino Bulmacası](Fiziksel/soma-pentomino-bulmacasi/README.md)
- [Antarktika Keşif Karakolu](Fiziksel/antarktika-kesif-karakolu/README.md)
- [Katlanabilir Buggy](Fiziksel/katlanabilir-buggy/README.md)

## Mevcut klasörlere eşleştirme ve önemli ayrımlar

- ZIP Is_Fikirleri/havuzlu-kafe-tasarimi → mevcut [Doğal Kafe / Bahçe & Lezzet](Fiziksel/dogal-kafe-bahce-lezzet/README.md). Ham klasörde 6 dosya bulunmasına karşın ZIP README'si 5 yazıyordu; dosya bazlı sayım (Gemini 2, ChatGPT 4, 31 mesaj) esas alındı.
- ZIP Uygulama/dort-islem-bulmaca-oyunu → mevcut [Matematik İşlem Bulmacası](Uygulama/matematik-islem-bulmacasi/README.md). Aynı oyun gereksinimleri nedeniyle ikinci klasör açılmadı.
- ZIP Yazarlık/dunyanin-sonu-kisa-filmi → [Men Rabbüke](Yazarlık/men-rabbuke/README.md). Kabir sorgusu temalı kısa film, kıyamet/son dünya hikâyesinden ayrıldı.
- ZIP Yazarlık/seytanin-laneti içindeki 2025 “Şeytan” kitabı sohbeti ve 2026 “Şeytanın Gözyaşları” sohbeti, mevcut iki ayrı yazarlık klasörüne bölündü.
- ZIP Uygulama/algoritmik-ticaret-arastirma ayrı proje olarak tutuldu; TradingView Bot veya Yatırım Araştırma Asistanı ile aynı sistem olduğu varsayılmadı.
- ZIP Uygulama/yatirim-arastirma-asistani içindeki TradingView kaynakları ayrıca mevcut [TradingView Bot](Uygulama/tradingview-bot/README.md) klasörüne referanslandı.
- Antarktika Keşif Karakolu, Vortex Drift motosiklet oyunu klasöründen ayrılarak Fiziksel kategorisine alındı.
- ZIP Is_Fikirleri/podcast-projesi → Yazarlık kategorisinde [Podcast Projesi](Yazarlık/podcast-projesi/README.md).
- AI Whispers için yalnızca 2025-06-17 AI hikâye kanalı sohbeti alındı; 2026-10-06 YouTube nişleri sıralaması dahil edilmedi.
- “Gece Yarısı ve Neon Işıkları” müzikten esinlenen kurgu projesidir; şarkı sözü düzenleme/Suno arşivi değildir ve bu nedenle korundu.

## Kullanıcı kapsamı nedeniyle dışarıda tutulanlar

- KPSS tercih/Excel projeleri.
- YouTube nişleri sıralaması. YouTube Film Tanıtım Shorts, YouTube nişleri sohbetinden ayrı tekil bir içerik fikri olduğu için korundu.
- Suno ve şarkı sözü düzenleme sohbetleri.
- Diger altındaki genel bilim, din, felsefe, sağlık, yatırım ve tek seferlik konu koleksiyonları bu güncellemede proje klasörlerine dönüştürülmedi. Bunlar ayrı bir araştırma/konu arşivi kategorisi olarak tanımlanmadı.
- Ust_Marka/sirius-brahim-kisisel-marka kişisel marka klasörü, mevcut üç kategoriye zorla yerleştirilmedi. Marka kategorisi bulunmadığından bu turda taşınmadı.

## Beş mevcut klasör için bu ZIP'te doğrudan eşleşme bulunamadı

- Uygulama/fiziksel-tetris
- Uygulama/kitap-parcalari-arsivi
- Uygulama/triangle-oyunu
- Yazarlık/cocuklarla-baris-mumkun-mu
- Yazarlık/tanri-ile-diyalog

Bunlar mevcut arşivde korunmuştur; bu ZIP'teki Diger koleksiyonlarından kesin kaynak eşleştirmesi yapılmadığı için zorla birleştirilmemiştir.

## Ham sohbetler ve ikili ekler — aktarım sınırı

- Kaynak ZIP'te mevcut proje klasörleriyle eşleşen **231 ham sohbet Markdown dosyası** (toplam **19.087.703 bayt**) tespit edildi. Bu sayım; YouTube nişleri sohbetini dışarıda bırakır, YouTube Film Tanıtım Shorts fikrini dahil eder ve ayrı eşleşmemiş TradingView Bot sohbetini kapsar.
- **Önemli güvenlik kapısı:** GitHub deposu şu anda **public**. Ham sohbetler kişisel yazışmalar ve olası gizli anahtar/kimlik bilgileri içerebileceğinden 231 dosyanın tamamını herkese açık dala aktarmadım. Toplu ham transkript aktarımı, depo private olduktan sonra veya kullanıcı herkese açık yayın riskini açıkça onayladıktan sonra yapılmalıdır.

- Bu güncellemede ham sohbet Markdown dosyaları ve ZIP'in tamamı GitHub'a kopyalanmadı. Her proje için kaynak dosya adları, sayımlar ve içerik özeti referans belgelerine işlendi; tam ham metinler kullanıcı tarafından sağlanan ZIP'te kalıyor.
- ZIP'te bulunan görsel/PDF/diğer ikili dosyalar da bu işlemde GitHub'a yüklenmedi. Daha önceki ChatGPT kaynak görsel/PDF denetimleri ve metadata kayıtları korunmuştur.
- Bu nedenle proje belgeleri çapraz kaynaklarla zenginleştirilmiştir; ancak GitHub deposu ZIP'in ham sohbet ve ek dosyalarının birebir kayıpsız kopyası değildir.

## Kalite ve karar ayrımı

- Asistan önerileri kullanıcı tarafından onaylanmış karar gibi yazılmadı.
- Eksik ekler, çözülemeyen kaynak eşleşmeleri ve uygulanmamış özellikler açıkça belirtildi.
- Aynı ZIP klasöründe bulunmak, ayrı fikirlerin tek ürün/kanon olduğunu kanıtlamaz.
- Canlı kod, build, deployment, mühendislik hesabı, test veya finansal performans kanıtı olmayan hiçbir çalışma tamamlanmış sayılmadı.


## 2026-12-26 — Birinci belge karşılaştırma grubu

ZIP içindeki türetilmiş zaman çizelgesi/karar takip notları, ham sohbetler yüklenmeden dört mevcut uygulama projesine eklendi:
- Android Icon Pack — `Uygulama/android-icon-pack/TIMELINE_VE_KARARLAR.md`.
- Antik Bilgi Ağı — `Uygulama/antik-bilgi-agi/TIMELINE_VE_KARARLAR.md`.
- AR Görev Uygulaması — ZIP klasörü `ar-gorev-ve-yerel-odul-uygulamasi`, mevcut repo klasörü `Uygulama/ar-gorev-uygulamasi` ile eşleştirildi.
- At Yarışı Analiz Programı — ZIP klasörü `at-yarisi-analiz-programi`, mevcut repo klasörü `Uygulama/at-yarisi-analiz` ile eşleştirildi.

Her zaman çizelgesi yalnızca tarih, kaynak dosya adı, doğrulanabilen talep/karar ve açık noktaları taşır. Ham sohbet transkriptleri, ZIP ve ikili ekler GitHub'a aktarılmadı. Dört proje README'sine yeni belge bağlantısı eklendi. Mevcut ayrıntılı proje sentezleri, daha zayıf/genel ZIP metinleriyle değiştirilmedi.


## 2026-12-26 — İkinci belge karşılaştırma grubu

ZIP'teki kaynak sohbetlerden türetilen zaman çizelgesi ve karar takip kayıtları, eşleşmesi doğrulanan dört mevcut uygulama projesine eklendi:
- Celebrity Score / Public Pulse — telefon benzerliği sohbetinin aynı ürün olduğu varsayılmadan ayrı/çözümlenmemiş bağlam olarak işaretlendi.
- Matematik İşlem Bulmacası — ZIP'teki `dort-islem-bulmaca-oyunu` klasörü mevcut proje ile eşleştirildi; mükerrer klasör açılmadı.
- Element Birleştirme Savaş Oyunu — iki kaynak (Gemini ve ChatGPT) kronolojik olarak kaydedildi; eksik tavsiye eki açık bırakıldı.
- İZ GAME — beş kaynak sohbetin kronolojisi ve kullanıcının doğrudan belirttiği 2.5D/mini-map kontrolleri kaydedildi; eksik konsept ekleri not edildi.

Kromatik Sudoku zaman çizelgesindeki 2026-11-08 üçgen oyunu ve 2026-11-10 ritim/bilye sohbetleri başka proje bağlamlarıyla karışma riski taşıdığından bu gruba aktarılmadı; ayrı eşleştirme incelemesine bırakıldı. Ham sohbetler ve ikili ekler yüklenmedi.


## 2026-12-26 — Üçüncü belge karşılaştırma grubu

Dört uygulama projesine zaman çizelgesi/karar takip belgesi eklendi:
- Kromatik Sudoku — tasarım evrimi 45/36/405 hücreli farklı topolojiler olarak ayrı ayrı kaydedildi. Triangle / Üçgen Oyunu ve ritim-bilye sohbetleri Sudoku kapsamından ayrıldı.
- Pixelfang: Snake Maze — 2026-02–11 arası kaynaklar, marka seçimi, Android teknik denetimleri ve açık hata/test sınırları kronolojik olarak işlendi.
- Sirius AI Haber — RSS, Supabase, Edge Function, Android istemci, clustering ve radyo konuşmaları birleştirildi; sohbet içinde bildirilen teknik durumun güncel build kanıtı olmadığı korundu.
- Vortex Drift 313 — araba oyunu kökeni ve motosiklet görsel istekleri kaydedildi; Antarktika Keşif Karakolu araç fikri ayrı tutuldu.

Bu güncelleme yalnızca türetilmiş zaman çizelgelerini ve README bağlantılarını ekler. Ham sohbetler, kod ekleri, CI logları ve görseller GitHub'a aktarılmadı.


## 2026-12-26 — Dördüncü belge karşılaştırma grubu

Dört uygulama projesine kaynak kronolojisi/karar takip belgesi eklendi:
- Mobil Lades — Gemini ve ChatGPT kaynakları birleştirildi; asenkron/gerçek zamanlı model önerileri kesin ürün kararı olarak sunulmadı.
- Onayla Beni / ApproveMe — kişiselleştirilmiş onay ürünü ile 2026-07-15 yürüyüşe dayalı ödül fikri ayrı tutuldu; tek ürün oldukları varsayılmadı.
- PDF → EPUB Dönüştürücü — mevcut uygulama koduna ilişkin 2026-01-25 ChatGPT ve Gemini konuşmaları kaydedildi; dışa aktarımda bulunmayan ek dosya not edildi.
- Mobil Testmatik — seviye profili, soru bankası, deneme ve sınav modu gereksinimleri kaydedildi; ekran görüntüsü/teknoloji önerileri kanıt sınırıyla ayrıldı.

Ham sohbetler, ekran görüntüleri ve ekler yüklenmedi.


## 2026-12-26 — Beşinci belge karşılaştırma grubu (Yazarlık)

Beş yazarlık projesine ZIP kaynaklarından türetilmiş zaman çizelgesi/karar takip belgeleri eklendi:
- AI Whispers — yalnızca 2025-06-17 AI hikâye kanalı kaydı dahil edildi; 2026-10-06 YouTube Nişleri Sıralaması açıkça hariç tutuldu.
- Gece Yarısı ve Neon Işıkları — 1986, tek gece/tek diskotek, Elias–Lara–Louie ve müzikal esin kaynakları kaydedildi; ilk taslak nihai metin sayılmadı.
- Gölge Han / 313 — roman, Faz 5, kapak ve Kasım 2026 editoryal aşamaları kronolojik işlendi. 2026-12-28/29 tarihli gelecek kayıtları, denetim tarihi 2026-12-26 olduğundan doğrulama beklemek üzere dışarıda bırakıldı.
- Yankı Odası — 10 bölümlü Kerem/Elif anlatısı, editoryal aşamalar ve kullanıcının yeniden yazım yerine inceleme istemesi kaydedildi; Faz 5 notu Gölge Han ile karışmaması için buraya taşınmadı.
- YouTube Film Tanıtım Shorts — AI Whispers'tan ayrı içerik projesi olarak korundu.

Ham sohbet transkriptleri ve ek dosyalar yüklenmedi. Tüm README dosyalarına zaman çizelgesi bağlantısı eklendi.


## 2026-12-26 — Altıncı belge karşılaştırma grubu (Yazarlık)

Beş yazarlık projesine kaynak zaman çizelgesi eklendi; proje klasöründeki konu kümeleri otomatik biçimde tek kanon kabul edilmedi:
- Ayna Hikâyesi — yalnızca 2026-03-09 aynadaki yansıma/Tanrı hikâyesi sohbetleri dahil edildi; Matrix simülasyonu, Tanrı ile Diyalog ve yaratılış evreleri sohbetleri ayrıldı.
- Bir Günlüğüne İnsan Olsaydın? — yalnızca 2026-11-14 24 saatlik insan olma hikâyesi ve açılış metni dahil edildi; 2025 genel sohbetleri hariç tutuldu.
- Dünyanın Sonu — 2026-02/03 roman kaynakları ile 2026-12-22 sinematik video raporu ayrı format/versiyonlar olarak kaydedildi; aynı anlatı oldukları varsayılmadı.
- Son Kitap — 2087/Mira distopyası ana eser olarak ayrıştırıldı; Sarı/Emine, Google Books ve Kitap Parçaları Arşivi sohbetleri aynı eser olduğu doğrulanmadığından açık bırakıldı.
- Son Mesaj — 30 saniyelik video fikrinden öykü/roman taslağına gelişim kaydedildi; asistan taslakları nihai kullanıcı kararı sayılmadı.

Beş README dosyasına zaman çizelgesi bağlantısı eklendi. Ham sohbetler ve ek dosyalar yüklenmedi.


## 2026-12-26 — Yedinci belge karşılaştırma grubu (Yazarlık)

Beş yazarlık projesine zaman çizelgesi eklendi ve aynı klasörde duran farklı fikirler ayrıştırıldı:
- Kötü Karakter Tasarımı — yalnızca özgün kötü karakter yaratma fikri kaydedildi; belirli eser/evren uydurulmadı.
- Sirius Atlantis / Sirius Antika — doğrudan roman kaynağı 2026-07-01 konuşması olarak ayrıldı; genel astronomi/uzay ve komplo sohbetleri kanon kabul edilmedi.
- Sonsuz Merdiven Düşünce Deneyi — bağımsız düşünce deneyi olarak korundu; “Sonsuz Merdiven / 13 Bulut” ile bağlantı varsayılmadı.
- Şeytanın Laneti — 2025 korku kitabı fikri ayrı tutuldu.
- Şeytanın Gözyaşları — 2026 açılış cümlesinden gelişen farklı eser olarak ayrı zaman çizelgesi oluşturuldu.

Şeytanın Laneti ve Şeytanın Gözyaşları README'leri, kaynak sayımı ve proje ayrımı açısından hizalandı. Ham sohbetler ve ek dosyalar yüklenmedi.


## 2026-12-26 — Sekizinci belge karşılaştırma grubu (Fiziksel projeler)

Dört fiziksel proje kaydına kaynak zaman çizelgesi eklendi:
- Soma / Pentomino Bulmacası — Fiziksel Tetris'ten Soma/Pentomino fikrine yönelme ve açık oyun/üretim soruları kaydedildi.
- Antarktika Keşif Karakolu — 3–4 kişilik mobil araştırma karakolu konsepti ve mühendislik doğrulama eksikleri işlendi.
- Katlanabilir Buggy — tek kaynaklı fizibilite sorusu; AKK'den ayrı tutuldu.
- Doğal Kafe / Bahçe & Lezzet — 2026-05/09 tasarım konuşmaları birleştirildi; parsel ölçüsü çelişkisi ve eksik plan/görsel ekleri korundu.

Dört README'ye zaman çizelgesi bağlantısı eklendi. Ham sohbetler, CAD dosyaları, görseller ve diğer ikili ekler yüklenmedi.


## 2026-12-26 — Dokuzuncu belge karşılaştırma grubu (büyük uygulamalar)

Dört uygulama projesine zaman çizelgesi eklendi:
- AI Yazar Stüdyosu / Literary OS — Şubat–Kasım 2026 arasındaki prototip, pipeline, fikstür, çoklu sağlayıcı, masaüstü/Android ve API'siz tarayıcı aşamaları işlendi. Eski prototipler güncel PyQt6 çalışma bağlamından ayrıldı.
- Cinethos / CineTrack — 2025 ilk takip uygulaması fikrinden 2026 web, zevk profili, öneri motoru, veri senkronizasyonu, Android Native/TMDB proxy ve dal birleştirme aşamalarına kadar ana kilometre taşları işlendi. Konu dışı EKOK sohbeti çıkarıldı.
- Sirius Enterprise Nexus — SiriusAi marka/logo bağlamı ile 2026-04-26 kurumsal mimari konuşması ayrıştırıldı; çalışan platform/deployment kanıtı olmadığı belirtildi.
- Yatırım Araştırma Asistanı — 2026-03/04 doğrudan araştırma asistanı konuşmaları işlendi. TradingView Bot ve Algoritmik Ticaret Araştırma Sistemi ayrı projeler olarak korundu; aynı ürün sayılmadı.

Dört README'ye zaman çizelgesi bağlantısı eklendi. Ham sohbetler, kod arşivleri, API anahtarları, CI logları ve ekler yüklenmedi.


## 2026-12-26 — Onuncu belge karşılaştırma grubu

ZIP'teki `Yazarlık/dunyanin-sonu-kisa-filmi` kaynak klasörü, daha önce belirlenen eşleştirme doğrultusunda mevcut `Yazarlık/men-rabbuke` projesine bağlandı. 2026-03-14 kısa film storyboard/sahne akışı için zaman çizelgesi eklendi; kıyamet temalı `Dünyanın Sonu` romanıyla ayrı tutuldu. README bağlantısı eklendi. Ham sohbet ve storyboard/görsel ekleri yüklenmedi.


## 2026-12-26 — On birinci belge karşılaştırma grubu (eksik zaman çizelgeleri)

Önceki 40 zaman çizelgesine ek olarak 14 proje için kaynak sentezleri/manifest kayıtlarına dayalı zaman çizelgesi oluşturuldu:
- Uygulama: Algoritmik Ticaret Araştırma Sistemi, Fiziksel Tetris, İlham Uygulaması, Kitap Parçaları Arşivleme, Kur’an Çeviri Uygulaması, Outlook E-posta Arşivleme, Spotify Playlist Scraper, TradingView Bot, Triangle / Üçgen Oyunu, Etkileşimli Film Afişi Duvarı.
- Yazarlık: Çocuklarla Barış Mümkün Mü?, Podcast Projesi, Sonsuz Merdiven, Tanrı ile Diyalog.

Eksik transkript/manifest kayıtları tam sohbet incelenmiş gibi sunulmadı; kullanıcı kararı ile asistan önerileri ayrıldı. TradingView Bot / Yatırım Araştırma Asistanı / Algoritmik Ticaret ayrı tutuldu; Triangle / Üçgen Oyunu Kromatik Sudoku'dan ayrı korundu; iki Sonsuz Merdiven kaydının aynı eser olduğu varsayılmadı. Ham sohbetler, ZIP, JSON dışa aktarımları ve ikili ekler yüklenmedi.
