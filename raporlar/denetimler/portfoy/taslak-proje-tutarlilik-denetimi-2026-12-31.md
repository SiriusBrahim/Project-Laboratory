# Project-Laboratory Taslak Proje Kapsam, Karar ve Sonraki Adım Tutarlılığı Denetimi

**Tarih:** 2026-12-31  
**Denetlenen dal:** `main` / `ae5c7eace6326174dedd709734452661a40763d4`  
**Kapsam:** `projeler/taslak/` altındaki 34 proje kartı.  
**Denetim türü:** Proje README'leri, sınıflandırma, kullanıcı kararı/AI önerisi ayrımı, kaynak provenansı, kapsam sınırları ve sonraki adım tutarlılığı.

## 1. Kapsam ve yöntem

34 taslak proje README'sinin tamamı incelendi. Dört kayıt açıkça edebî eser niteliğinde olduğundan yazılım/ürün fizibilite denetiminin dışında tutuldu:

- Bir Günlüğüne İnsan Olsaydın?
- Cheri Cheri Lady
- Dünyanın Sonu
- Şeytanın Laneti

Böylece bu turdaki yazılım/ürün fikirlerinin kapsamı **30 proje** oldu. Edebî kayıtların klasörleri veya metinleri değiştirilmedi.

İnceleme; kök README içeriği, proje sınırı, kararların kullanıcıya mı asistana mı ait olduğu, kanıt/ek dosya durumu, açık sorular ve somut sonraki adım açısından yapıldı. Her projenin tüm tarihsel sohbetleri, tüm destekleyici belgeleri veya dış servisleri baştan sona yeniden denetlenmedi. Harici pazar araştırması, güncel API/lisans araştırması, prototip, build veya test yapılmadı.

## 2. Portföy görünümü

- Taslak klasörlerinde **34** proje kaydı var.
- Bunların **4'ü edebî eser**; yazılım/ürün denetimine dahil edilmedi.
- **30** kayıt yazılım, uygulama, oyun, otomasyon veya dijital ürün fikri niteliğinde.
- `raporlar/gemini/taslak/` altında 20 rapor dosyası var. Bunlardan üçü edebî eserlerle ilgili; dolayısıyla 30 yazılım/ürün taslağının **17'si** için Gemini raporu mevcut, **13'ü** için bu dizinde Gemini raporu yok.
- Gemini raporunun bulunması, içindeki önerilerin kullanıcı tarafından onaylandığı veya uygulandığı anlamına gelmez.
- Bu rapor yalnızca ChatGPT'nin kendi denetim kaydıdır; Gemini raporları ve Gemini durum dosyaları değiştirilmedi.

## 3. Proje bazında sınıflandırma

### 3.1 Ürün sınırı ve kullanıcı kararı görece net olanlar

| Proje | README'de sağlam olan | Henüz netleşmeyen / sonraki karar |
|---|---|---|
| AR Destekli Görev ve Yerel Keşif | Kullanıcı, işletme ve platform yöneticisi rolleri; görev/ödül akışı; QR/NFC doğrulama; konum gizliliği; AR'sız harita+QR MVP sınırı tanımlı. | İlk pilot şehir/işletme kategorisi, ödül finansmanı, görev üretim yetkisi ve kötüye kullanım modeli. |
| Aritmetik Kutu Bulmacası | Çift haneli giriş sorunu için açık durum makinesi (`EMPTY → EDITING → SUBMITTED → CORRECT/INCORRECT`) ve doğrulama maddeleri var. | Puan/yanlış cevap/kilit davranışının hangi seçeneklerinin nihai kural olduğu ve ilk oynanabilir kapsam. |
| Kromatik Piramit Sudoku | 405 hücreli geometri, beş yüz için ID aralıkları, hücre veri sözleşmesi, deterministik üretim sırası ve açık kabul kriterleri var. | Sudoku/renk kısıtları, yüzler arası komşuluk ve sayı havuzu henüz kararlaştırılmamış. Geometri spesifikasyonu, oynanabilir Sudoku tamamlandı demek değildir. |
| Soru-Sınav ve Öğrenme Takip | Hedef kapsam, Compose/Room mimarisi, veri modeli, içerik/telif notu ve dört sonraki adım var. | İlk sınav grubu daraltılmalı; soru kaynakları/lisansları ve puanlama için test edilebilir kabul ölçütleri belirlenmeli. |
| Android Icon Pack Oluşturucu | Üretim sırası, SVG/PNG/WebP çıktıları, metadata ve kalite ölçütleri tanımlı. | İlk ikon ailesi/tema, desteklenecek launcher listesi ve teslimat boyutları belirlenmeli. |
| Kitap Parçaları Arşivi | LLM kullanmayan genel amaçlı PDF/metin motoru olarak açık ürün sınırı; Antik Bilgi Ağı'ndan ayrı olma kararı; kaynak/kanıt ayrımı ve destekleyici doküman listesi var. | İlk dosya türleri, dil kapsamı, arama kalitesi ölçümü ve LLM'siz yaklaşımın kabul testleri tanımlanmalı. |
| Adım Ödüllü Uygulama | “Yürüyüş Ödülü” ile aynı kanonik proje olduğu, ayrı bir ApproveMe fikri olmadığı açıkça yazılmış. | Ödül, finansman, doğrulama, sahtecilik, hedef pazar ve gelir modeli henüz açık. |
| Mobil Lades | Lades'e ait sohbet bölümü Kelime Labirenti'nden ayrılmış; asenkron/senkron/hibrit modelin henüz seçilmediği ve asistan önerilerinin karar olmadığı belirtilmiş. | Oynanışın temel tur/iddia modeli ve gerçek zamanlılık seçilmeli. |
| Kelime Labirenti | Çekirdek kullanıcı fikri ile Gemini'nin önerileri ayrılmış; adın geçici olduğu ve Lades'ten ayrı olduğu belirtilmiş. | Harf bağlantı/dallanma kuralları, seviye üretimi ve kelime paketlerinin kapsamı kullanıcı kararıyla netleştirilmeli. |
| At Yarışı Analiz Programı | Kullanıcının açık sınırı korunmuş: bahis/ROI optimizasyonu değil, yalnızca tahmin. Ek dosyaların binary içeriğinin erişilebilir olmadığı dürüstçe belirtilmiş. | Veri tabanı ve CSV baytları, veri kaynağı/lisansı, tahmin değerlendirme ölçütü ve gerçek model çıktıları yeniden doğrulanmalı. |
| Dilekçe Stüdyosu AI | Tek operatörlü kullanım, önce anonim/kişisel verisiz taslak sonra kişiselleştirme, mevcut özellikleri koruma ve resmî/özlü üslup ihtiyacı kaynak gereksinimi olarak ayrılmış. | Kaynakta anılan HTML prototip eki yok; kod ve API anahtarı yönetimi doğrulanmadan prototip/entegrasyon tamamlandı denemez. |
| PDF–EPUB Dönüştürücü | Gemini+ChatGPT kaynakları ve beş ek metadata kaydı belirtilmiş; 0 binary ekin doğrulanabildiği ve önerilerin karar olmadığı açık. | OCR, EPUB görüntüleme, metadata, kapak ve mobil yayınlama konularında hangi özelliklerin kullanıcı kararı olduğu `TIMELINE_VE_KARARLAR.md` üzerinden netleştirilmeli. |
| İkinci Beyin AI | Erken konsept olduğu, kullanıcı tarafından daha sonra dönülmek üzere saklandığı ve teknoloji yığınının onaylanmadığı belirtilmiş. | İlk kullanım senaryosu ve kişisel operasyon merkezi kapsamı daraltılmalı; haber/varlık bildirimi gibi modüllerin MVP'ye girip girmediği kararlaştırılmalı. |
| Sirius Enterprise Nexus | Kurumsal platform mimarisi, V1/V2/V3 ve bulut diyagramı konuşmaları kaynak kapsamı olarak yazılmış; gerçek deployment kanıtı olmadığı açık. | Kurumsal hedef kullanıcı, ilk modül, entegrasyon sınırı ve sürüm kabul kriterleri belirlenmeli. |
| Soru-Sınav Uygulaması | Soru tipi, veri modeli, offline davranış ve telif riski belirtilmiş. | İlk sınav grubunu ve içerik sağlayıcılarını seçmeden tüm eğitim seviyelerini kapsamak aşırı geniş. |

### 3.2 İlişkili ancak otomatik birleştirilmemesi gereken proje çiftleri

1. **Adım Ödüllü Uygulama ↔ Sürdürülebilir Yürüyüş Uygulaması:** Aynı alanı paylaşırlar ancak ayrı kaynak sohbetlerden gelirler. İlk kayıt genel adım ödülü/iş modeli araştırmasıdır; ikinci kayıt nakit dışı kapalı devre puan ekonomisi, B2B iş birlikleri ve anti-fraud yaklaşımı tarif eder. Aynı ürünün iki varyantı mı yoksa iki bağımsız ürün mü oldukları kullanıcı kararı olmadan birleştirilmemeli.
2. **AR Görev ve Yerel Keşif ↔ yürüyüş ödül projeleri:** Yerel işletme ödülü ve görev ekonomisi bakımından altyapı ortaklığı olabilir. AR görev projesi adım sayısını zorunlu kılmaz; yürüyüş projeleri ise adım ölçümü ve teşvik ekonomisine odaklanır. Ortak ödül/işletme altyapısı olasılığı, aynı ürün olduklarını kanıtlamaz.
3. **Antik Bilgi Ağı ↔ Antik Bağlam Ağı:** Konu yakınlığı var; Antik Bilgi Ağı yalnızca tarihsel kaynak arşivi olarak kısa tutulmuş, Antik Bağlam Ağı ise GraphRAG ve kanıt düzeyli keşif platformu taslağı. Kaynak kümeleri ayrı korunmalı; Antik Bilgi Ağı'nın bağımsız ürün mü yoksa tarihsel öncül mü olacağı netleştirilmeli.
4. **Kitap Parçaları Arşivi ↔ Antik Bilgi Ağı / Antik Bağlam Ağı:** Kitap Parçaları Arşivi genel amaçlı, LLM'siz PDF/metin işleme motorudur. Antik Bağlam Ağı tarihsel kaynak ve kanıt modeli olan ayrı uygulamadır. Olası entegrasyon, ürün birleştirme değildir.
5. **Triangle Üçgen Oyunu ↔ Kromatik Piramit Sudoku:** Triangle kaydı tetrahedron/dört üçgen yüzlü geometriyi; Kromatik Piramit Sudoku ise merkez kare + dört üçgen yüzden oluşan 405 hücreli beş yüzlü geometriyi tarif eder. Topoloji ve hücre kuralları aynı değildir; ortak geometri kodu kararı verilmeden birleştirilmemeli.
6. **Split-Screen AI Konsolu ↔ Multi-Agent AI Browser Studio:** İlk fikir iki veya daha fazla LLM'in aynı anda tartışması/eleştirmesi ve görev devridir. Aktif Browser Studio ise web tabanlı AI oturumlarını, Electron/WebView ve yerel proje dosyası iş akışını yönetir. İlişkili olabilirler ancak aynı ürün/kod tabanı oldukları doğrulanmadı.
7. **Etkileşimli Film Afişi Duvarı ↔ Cinethos:** TMDB ve poster kataloğu ortak alan; afiş duvarı bağımsız, görsel keşif odaklı web/mobil deneyim olarak tanımlanmış. README de ayrı proje sınırını açıkça belirtiyor.
8. **İlham Uygulaması ↔ Bir Yudum / Hikâye İlham Motoru:** Her ikisi PDF/metin arşivi ve ilham keşfi alanında. İlham Uygulaması README'si `6yildiz9-maker/ilham` kaynağını anıyor; API sorgusu yönlendirme (Moved Permanently) döndürdü ve yeni depo kimliği bu denetimde çözülemedi. Bu nedenle iki proje aynı kod tabanı olarak doğrulanmadı. Eski repo bağlantısı ve aktif proje ilişkisi ayrıca eşleştirilmeli.
9. **Second Brain AI ↔ Sirius Enterprise Nexus:** Aynı kaynak sohbetin ayrı bölümlerinden doğmuş; README'ler kişisel operasyon merkezi ile kurumsal platform mimarisini ayrı tutuyor. Bu ayrım korunmalı.
10. **Sirius Enterprise Nexus ↔ SiriusAi Marka/UI Tasarım Sistemi:** Kurumsal sistem mimarisi ile marka ve tasarım sistemi ayrı kapsamlar; mevcut sınır doğru.
11. **Telefon Karşılaştırma ↔ Public Pulse:** Telefon karşılaştırma cihaz özellikleri ve fiyat alternatiflerine odaklanır; Public Pulse kamu algısı/kişilik skorları ürünüdür. README'lerde ayrı oldukları belirtilmiş; birleştirme gerekmiyor.
12. **Ücretli Mikro-Doğrulama ↔ Adım Ödüllü Uygulama:** ApproveMe/Onayla Beni ayrı sosyal onay/geri bildirim ekonomisi fikridir; Adım Ödüllü Uygulama ile karıştırılmaması README'de doğru biçimde belirtilmiş.

### 3.3 Arşiv/kanıt kaydı olup henüz bağımsız ürün tanımı olmayanlar

- **Antik Bilgi Ağı:** 14 satırlık README esasen tarihsel kaynak arşivi ve Antik Bağlam Ağı ile ilişki açıklaması. Ayrı hedef kullanıcı, özellik seti, karar veya sonraki teknik adım tanımlanmamış.
- **İlham Uygulaması:** Mevcut uygulamanın incelenmesi talebi. Kod eki dışa aktarımda ve GitHub proje ağacında yok; teknik özellikler Gemini yanıtından aktarılmış ve bağımsız doğrulanmadığı doğru biçimde belirtilmiş.
- **Etkileşimli Web Uygulama Mimarisi:** 12 satırlık referans mimari. Yerel sandbox, mobil UI, SQLite ve React modülerliği tanımlı; bağımsız ürün hedefi, sahiplik sınırı ve somut sonraki adım yok. Ayrı uygulama fikri mi yoksa diğer projeler için mimari referans mı olduğu kararlaştırılmalı.
- **Telefon Karşılaştırma:** Ürün amacı anlaşılır ancak katalog, fiyat verisi, güncelleme sıklığı, algoritma, platform ve API/lisans koşulları doğrulanmamış.
- **PDF–EPUB Dönüştürücü:** Kaynak konuşmalar ve ek metadata'sı var; ek dosya binary'leri yok. README'de standart Durum/Tür alanı ve tek cümlelik bir sonraki doğrulama adımı bulunmuyor.

## 4. Tekrarlanan şablon ve durum tutarsızlıkları

### 4.1 Sekiz README'de eski "AI incelemesi bekliyor" metni

Aşağıdaki sekiz proje README'si teknik mimari, araçlar, yol haritası, rakipler ve riskler gibi bölümlerde hâlâ `Henüz değerlendirilmedi — AI incelemesi bekliyor` ifadesini taşıyor:

- Antik Bağlam Ağı
- Hibrit ASO & Uygulama Market İstihbarat Platformu
- Kimya / Simya Savaşçısı
- Ücretli Mikro-Doğrulama
- Ritim-Zıplayan Top
- Sanal Android Test İş Akışları
- Split-Screen AI Konsolu
- Multi-Agent Telegram Kripto İzleme Botu

Bu sekiz projenin her biri için `raporlar/gemini/taslak/` altında Gemini rapor dosyası mevcut. Antik Bağlam Ağı için ayrıca ChatGPT'nin bağımsız inceleme kaydı `raporlar/chatgpt/son-denetim.md` içinde bulunuyor. Dolayısıyla README'deki "AI incelemesi bekliyor" ifadesi **rapor varlığı açısından eskimiş**; ancak rapor önerileri kullanıcı kararı veya onaylanmış proje planı değildir.

Güvenli düzeltme, bu metni otomatik olarak "değerlendirildi/onaylandı" yapmak değil; raporun varlığını ve önerilerin onay beklediğini ayıran bir durum notu kullanmaktır. Proje README'leri bu turda değiştirilmedi.

### 4.2 Kabul ölçütleri ve sonraki adım kalitesi

- Açık kabul kriterleri en net biçimde Kromatik Piramit Sudoku'da yazılmış.
- Aritmetik Kutu Bulmacası'nda test edilebilir doğrulama maddeleri ve durum makinesi var.
- Android Icon Pack'te görsel kalite ölçütleri mevcut.
- AR Görev, Soru-Sınav, Kitap Parçaları Arşivi ve Adım Ödüllü gibi kayıtlarda kapsam ve karar alanları var; ancak her biri için ölçülebilir ilk kabul ölçütü veya doğrulama planı eşit derecede net değil.
- Sekiz şablon README'sindeki "ilk teknik mimari ve rakip araştırmasını başlat" sonraki adımı proje bazında farklılaştırmıyor. Kaynak raporlar incelenmeden bu maddeler kullanıcı kararı gibi uygulanmamalı.
- Bazı proje kartları `Durum`, bazıları `Aşama`, bazıları bölüm içi durum açıklaması kullanıyor; PDF–EPUB gibi bazı kartlarda standart durum metaverisi yok. Ortak minimum alanlar (Tür/Kategori, Durum/Aşama, Kanıt sınırı, Sonraki somut adım) belirlenmesi yararlı olur.

## 5. Özel sınırlar ve riskler

1. **At Yarışı Analiz:** Kullanıcının tahmin odaklı sınırı korunmalı; bahis/ROI optimizasyonu veya bahis ürünü varsayılmamalı. Veritabanı/CSV eklerinin metadata'sı var, binary içerikleri doğrulanmadı.
2. **Dilekçe Stüdyosu AI:** Kaynakta anılan HTML prototip dosyası bulunmadığından çalışan uygulama veya API entegrasyonu iddiası yok. Tek operatörlü kullanım, kaynak gereksinimidir.
3. **Soru-Sınav:** Soru metni ve görselleri için lisans/kaynak kaydı önemli bir ürün gereksinimi; geniş sınav kapsamına geçmeden ilk sınav grubu seçilmeli.
4. **Kur'an Çeviri Uygulaması:** Kök analizi, bağlamsal LLM çevirisi ve paralel korpus fikirleri tanımlı; ancak kaynak metin/meallerin kullanım koşulları, çeviri sürümleme ve insan doğrulaması README'de henüz somutlaştırılmamış. Bu denetim içerik/teolojik doğruluk değerlendirmesi değildir.
5. **Telegram Kripto İzleme:** Dört ajanlı piyasa analizi ve risk uyarısı fikri var; veri sağlayıcıları, gecikme, sinyal güvenilirliği ve kullanıcıya gösterilecek belirsizlik ölçütleri henüz README'de yok. Otomatik alım-satım kararı mevcut kapsam olarak varsayılmamalı.
6. **Ritim-Zıplayan Top:** Etkileşimli fizik tabanlı müzik/ritim uygulaması fikridir; tek seferlik Suno/şarkı sözü denemesi değildir. Proje olarak korunmalı. Kaynakta ayrı tutulan Mermer Ritim Oyunu ile mekanik eşitliği doğrulanmamış.
7. **AR Görev:** Konum ve ödül güvenliği için tek başına GPS/AR doğrulaması yeterli sayılmamalı; README'nin QR/NFC/tek kullanımlık token ve açık izin yaklaşımı korunmalı.

## 6. Önerilen karar ve iyileştirme sırası

1. **README durum metinleri:** Sekiz Gemini raporu bulunan projede "AI incelemesi bekliyor" placeholder'ını, rapor varlığı ile kullanıcı onayı arasındaki farkı gösterecek şekilde güncelle. Bu işlem kullanıcı onayı olmadan yapılmadı.
2. **Proje kimliği:** İlham Uygulaması ile Bir Yudum/Hikâye İlham Motoru; Adım Ödüllü ile Sürdürülebilir Yürüyüş; Split-Screen Konsol ile Multi-Agent Browser Studio arasındaki ilişkiyi kullanıcı kararıyla netleştir. Mevcut klasörleri birleştirme veya taşıma yapma.
3. **Arşiv mi ürün mü:** Antik Bilgi Ağı ve Etkileşimli Web Uygulama Mimarisi kayıtlarının bağımsız ürün mü, tarihsel arşiv/referans mı olduğu kararlaştırılmalı.
4. **Kabul kriterleri:** Kromatik, Aritmetik, AR Görev ve Soru-Sınav gibi daha olgun kayıtlarda ilk dikey dilim için ölçülebilir kabul kriterleri tamamlanmalı.
5. **Kanıt eksikleri:** Dilekçe Stüdyosu HTML eki, İlham Uygulaması kaynak deposu, At Yarışı DB/CSV ve PDF–EPUB ekleri erişilebilir hâle gelmeden bu projelerde kod/çalışma durumu doğrulanmış sayılmamalı.
6. **Öncelik seçimi:** Sekiz şablon projede aynı genel araştırma maddesi yerine, mevcut Gemini raporları kullanıcı kararlarından ayrılarak okunmalı; her proje için bir sonraki tek karar/deney seçilmeli.

## 7. Değişiklik ve test özeti

- 34 taslak proje README'si okundu; 4 edebî eser yazılım denetiminden hariç tutuldu.
- 30 yazılım/ürün taslağı kapsam, karar ve sonraki adım açısından sınıflandırıldı.
- Gemini raporları okuma/varlık kontrolü için sayıldı; Gemini raporlarının içeriği bu raporun kullanıcı kararı veya onaylı planı olarak benimsenmedi.
- Proje README'leri, kaynak metinler ve Gemini dosyaları değiştirilmedi.
- Build, test, kod çalıştırma veya dış pazar araştırması yapılmadı.
- Bu rapor öneri ve tutarlılık denetimidir; proje birleştirme, taşıma veya uygulamaya başlama onayı değildir.
