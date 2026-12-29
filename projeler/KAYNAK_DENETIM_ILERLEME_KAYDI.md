# Kaynak Denetimi — İlerleme Kaydı

**Hedef depo:** `SiriusBrahim/Project-Laboratory`
**Hedef dal:** `archive_v2`
**Kapsam:** Gemini ve ChatGPT dışa aktarımlarındaki sohbetlerin kanonik proje klasörleriyle eşleştirilmesi; yanlış sınıflandırmaların düzeltilmesi; proje dışı/kararsız kayıtların gerekçeli biçimde işaretlenmesi.

## Çalışma kuralları
- Her tur başında hedef dal ve son durum yeniden kontrol edilir.
- Kaynak sohbet kimliği, tarih, mesaj sayısı ve kullanıcı tarafından verilmiş kararlar mümkün olduğunca ham dışa aktarım üzerinden doğrulanır.
- Asistan önerileri kullanıcı kararı veya uygulanmış özellik olarak kaydedilmez.
- Benzer konu başlığı tek başına aynı proje anlamına gelmez; proje sınırları kanıta göre korunur.
- Tek seferlik öğrenme, görsel üretim veya belirsiz talepler için yapay biçimde proje klasörü açılmaz.
- Ham sohbet JSON/ZIP/transkriptleri GitHub'a yüklenmez.
- Her güncellemeden sonra değişen dosya yeniden okunarak doğrulanır.

## Tur kayıtları

### 2026-12-30 — Uygulama kaynak eşleştirme ve sınır denetimleri

| Alan / proje | Kontrol | Sonuç |
|---|---|---|
| Testmatik | ChatGPT dışa aktarım kimliği, mesaj ve mapping sayısı; plan eki ile kullanıcı kararı ayrımı | 1 sohbet, 6 mesaj kaydı / 7 mapping düğümü. Mevcut klasör doğru; asistan planı kullanıcı kararı değil. |
| Sirius AI Haber | Radyo planı ve toplam kaynak envanteri | 14 doğrudan sohbet / 500 mesaj. Radyo planı planlama aşamasında; uygulama kanıtı değil. |
| Cinethos / CineTrack | 10 ChatGPT kaynağının kimlik ve mesaj kontrolü; komşu ürün sınırları | 10 ChatGPT sohbeti / 361 mesaj; toplam envanter 32 sohbet / 741 mesaj. Ayrı CineTrack klasörü açılmadı. |
| ApproveMe / Adım Ödüllü Uygulama | Eski belge karışıklığı ve doğrudan kaynak sınırı | Yürüyüş ödülü ApproveMe'den ayrıldı; ApproveMe 1 Gemini + 1 ChatGPT doğrudan sohbeti. Altı belge düzeltildi. |
| AI Debate Hub + AI Kodlama Tarayıcısı | Kullanıcı birleştirme kararı | AI Agent Browser Studio adı altında tek proje; kanonik toplamdan bir proje çıkarıldı. |
| Galeri oluşturma | Tekil etkileşimli SVG sohbeti | Kalıcı ürün değil; proje envanterine alınmadı. |
| HTML CSS Öğrenme | Öğrenme/araç arayışı | Ürün geliştirme sohbeti değil; proje envanterine alınmadı. |
| Korku teması uygulama | Hedef uygulama ve bağlam kontrolü | Tek kullanıcı mesajı; hedef belirsiz. Herhangi bir projeye atanmadı. |

### 2026-12-30 — Sonraki turda kontrol edilen kaynaklar

- `Kotlin Android Uygulaması` (`69a7aa20-681c-832f-903f-0591aa4f2972`): React tabanlı Literary OS / AI Yazar Stüdyosu taslağının Kotlin Android dosya yapısına dönüştürülmesi istenmiş. İçerik, mevcut `Uygulama/ai-yazar-studyosu` ürün ailesiyle ilişkili; yeni bir uygulama projesi değil. Proje belgelerinde kaynak kimliği ve çapraz platform dönüşüm talebinin açıkça indekslenip indekslenmediği ayrıca kontrol edilecek.
- `Yapay Zeka Video Araçları` (`6791804f-4b6c-8011-b4c3-540f156f9893`): YouTube için film tanıtım Shorts videoları üretirken kullanılabilecek araçlar sorulmuş. Bu, araç tavsiyesi/üretim iş akışı sorusu; kendi başına yazılım ürünü geliştirme talebi değil.
- `Oyun fikri tasarımı` (`6ae3904a-1448-83eb-9d35-68e1e26aeb4d`): elementleri birleştirerek savaşma fikri. Önceki Element Savaş Oyunu kaydıyla aynı ürün fikri olarak eşleştirilmiş; ayrı proje açılmamalı. Önceki denetimde bu kaynak segmentinin doğrudan sayımda bulunup bulunmadığı ayrıca teyit edilecek.
- `triangle üçgen oyunu taslak` (`6af0c88e-10c8-83ed-885d-32ae4b9a1a23`): eşkenar üçgende içeri doğru paralel çizgi koordinatları üzerine matematik/algoritma sorusu. Mevcut `triangle-oyunu` ile aynı konu alanında; sohbetin yalnızca geometri hesabı içerdiği ve tam ürün gereksinimi olmadığı not edilmeli.
- `SEN Modüler Sistem Geliştirmesi` (`69ee7564-17e0-83eb-8e59-cbe2f246bc55`): Sirius Enterprise Nexus için modüler kurumsal sistem mimarisi; mevcut `sirius-enterprise-nexus` klasörüyle eşleşiyor.

## Güncel envanter kontrol noktası
- Son teyitli kanonik envanter: 32 uygulama + 21 yazarlık + 4 fiziksel = 57 proje.
- Bu turun başında `archive_v2` dalı mevcuttu; merkezi denetim dosyasında 13 bölüm vardı.
- Bu belge, her turun kontrol edilen kaynaklarını ve kararlarını izlemek için oluşturuldu. Merkezi `ARCHIVE_V2_FINAL_AUDIT.md` ise daha kapsamlı denetim sonuçlarının ana kaydı olmaya devam eder.


### 2026-12-30 — Uygulama kaynak indeksleri ikinci kontrol grubu

| Proje | Kontrol edilen kaynak | Sonuç |
|---|---|---|
| Kromatik Sudoku | `Kromatik Sudoku Tasarımı` ve aynı proje için kaynak indeksi | İndeks 4 sohbet / 104 mesaj gösteriyor; 05–06.06.2026, 15.08.2026, 25.09–22.10.2026 ve 06–07.11.2026 kayıtları mevcut. Bu turdaki kaynak kapsamı zaten indeksli. |
| Mobil Lades | `Mobil Lades Oyunu Tasarımı` | 19.03.2026 tarihli kaynak, 4 mesaj olarak indekslenmiş. |
| Antik Bilgi Ağı | `Antik Bilgi Ağı Tasarımı` ve `Antik Bilgi Ağı Fikri` | İki sohbet aynı proje altında indekslenmiş; ayrı proje açılmasına gerek yok. |
| At Yarışı Analiz Programı | Doğrudan ChatGPT kaynak indeksi | 12–14.02.2026 kaydı mevcut; 125 mesaj metadata / 122 indekslenmiş metin mesajı. İki DB eki ve CSV eki yalnızca metadata düzeyinde doğrulanmış; dosya baytları mevcut değil. |
| Yatırım Araştırma Asistanı | Doğrudan ChatGPT kaynak indeksi | 2 sohbet / 20 mesaj kayıtlı; TradingView Bot Geliştirme aynı birleşik proje ailesinde modül olarak korunuyor. |

Bu grupta yeni proje kökü açılmadı ve mevcut kaynak sayımları değiştirilmedi. At Yarışı eklerinin içerikleri doğrulanamadığı için dosya içeriği veya veri şeması hakkında çıkarım yapılmadı.

## Açık kontroller — sonraki tur
- Uygulama dışa aktarımındaki henüz ayrıntılı sınır kontrolü yapılmamış oyun/araç sohbetlerini taramaya devam et.
- Fiziksel proje ailesindeki kafe/havuz ve konteyner kafe sohbetlerinin doğru kanonik klasör ve kaynak indekslerine dağıtıldığını kontrol et.
- Yeni kaynak bulunduğunda mevcut sayımlarla karşılaştır; aynı sohbeti veya eki ikinci kez sayma.
