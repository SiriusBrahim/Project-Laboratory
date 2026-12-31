# Açık Ek ve Kaynak Dosyaları — Merkezi Bekleyenler Envanteri

**Denetim dalı:** `archive_v2`  
**Son envanter tarihi:** 31.12.2026  
**Amaç:** Kaynak sohbetlerde anılan veya attachment/pointer metadata'sında görünen, fakat GitHub proje ağacında doğrulanmış dosya olarak bulunmayan ekleri tek yerde izlemek.

## Durum etiketleri

- **Metadata var / binary yok:** Dışa aktarımda dosya adı/kimliği/boyutu listeli; gerçek baytlar bu arşivde yok.
- **Pointer çözümlenemedi:** Asset pointer kaydı var; görsel/dosya baytlarına erişilemiyor.
- **Materialize edildi / GitHub'a aktarılmadı:** Çalışma oturumunda dosya okunabilir hâle getirilmiş, ancak GitHub tree'de commit edilmiş dosya yok.
- **Kaynakta anılıyor / kimliği belirsiz:** Sohbette veya sentezde ekten söz ediliyor; dosya adı/kimliği/içeriği doğrulanamıyor.
- **Beklenen girdi yolu eksik:** GitHub'daki kod belirli bir göreli dosya adı bekliyor; o tam yolda dosya bulunmuyor.
- **Kaynak ZIP'te yok:** İlgili kaynakta bulunması beklenen belge/dosya arşivde yok; adı veya içeriği tahmin edilmiyor.

## Açık kayıtlar

| # | Proje | Bekleyen dosya / kanıt | Güncel kanıt durumu | Sonraki doğrulama adımı |
|---:|---|---|---|---|
| 1 | [PDF → EPUB Dönüştürücü](Uygulama/pdf-epub-donusturucu/README.md) | 2 `app.py` (40.540 B, 17.608 B), 2 `kitaptest.pdf` (her biri 283.360 B), 1 `deneme1.epub` (5.379 B) | **Metadata var / binary yok.** Beş attachment kaydı `sources/EXTERNAL_SOURCES.md` içinde. Bu adlarla GitHub binary'si yok; iki sürümün aynı/farklı içerik olduğu belirlenemedi. | Kullanıcıdan beş gerçek ek kaydının dosyalarını almak; SHA-256, kod çalıştırma, PDF inceleme ve EPUB validasyonunu ayrı ayrı yapmak. |
| 2 | [At Yarışı Analiz Programı](Uygulama/at-yarisi-analiz/README.md) | 2 `tjk_turkish_only.db` (77.615.104 B × 2), 1 `14.02.2026-TampaBayDownsABD-GunlukYarisSonuclari-TR.csv` (7.766 B) | **Metadata var / binary yok.** Üç ek olayı kaynak metadata'sında ve `sources/EXTERNAL_SOURCES.md` içinde. DB/CSV baytları yok. | İki DB sürümünü ve CSV'yi temin etmek; hash, şema, tablo/kolon ve CSV verisini incelemek. |
| 3 | [Dilekçe Stüdyosu AI](Uygulama/dilekce-studyosu-ai/README.md) | Sohbette anılan mevcut HTML/source prototipi | **Kaynakta anılıyor / kimliği belirsiz.** Dosya adı, attachment ID, boyut ve binary yok. | Özgün HTML/source dosyasını yeniden temin etmek; hash, API entegrasyonu, veri saklama ve çalışma davranışını incelemek. |
| 4 | [Antik Bilgi Ağı](Uygulama/antik-bilgi-agi/README.md) | Kullanıcının sözünü ettiği, dışa aktarım metninde içeriği görünmeyen ek | **Kaynakta anılıyor / kimliği belirsiz.** Dosya adı, ID, boyut ve içerik yok. | Kaynak ZIP/Library içindeki özgün eki bulmak veya kullanıcıdan yeniden almak; bulunamazsa bilinmeyen olarak tutmak. |
| 5 | [Sirius Atlantis / Sirius Antika](Yazarlık/sirius-atlantis-antika/README.md) | 29.05.2026 sohbetinde değerlendirilmek istenen başka AI yanıtı ekleri | **Kaynakta anılıyor / bulunamadı.** Kaynak README ekin arşivde olmadığını bildirir; dosya adı/ID/boyut yok. | Özgün ek yanıt dosyalarını temin etmek; bulunamazsa kayıt çözümlenmemiş olarak kalır. |
| 6 | [Doğal Kafe / Havuzlu Kafe](Fiziksel/dogal-kafe-bahce-lezzet/README.md) | 7 sohbet görseli ve ayrıca 1 Library render'ı | **91 öğelik Library görsel envanterinde pointer ID'leri birebir karşılaştırıldı: 3/7 sohbet görseli eşleşiyor ve önceki byte/hash kayıtlarıyla aynı; 4 pointer eşleşmiyor; 0/7 GitHub'a yüklü.** Ayrı Simetrik Bahçeli Modern Ev Planı.png sohbet eki değildir. | Dört çözümlenemeyen pointer için özgün binary'leri bul/temin et; üç doğrulanmış dosyayı istenirse orijinal baytlarıyla GitHub'a aktar. |
| 7 | [Gölge Han: 313](Yazarlık/golge-han/README.md) | 4 görsel asset pointer'ı | **91 öğelik Library görsel envanterinde dört kaynak pointer ID'sinin hiçbiri eşleşmedi.** Kaynak indeksi ölçü/boyut metadata'sını saklar; görsel binary bulunmadı. Beş PDF/EPUB ayrı kaynak dosyalarıdır ve GitHub tree'de mevcuttur. | Özgün sohbet eklerinin/asset pointer'larının erişilebilir kaynağını yeniden temin etmek; dört görsel dosya olarak gelmeden içerik/hash iddiası kurmamak. |
| 8 | [Kromatik Sudoku](Uygulama/kromatik-sudoku/README.md) | script2.py, numarali_piramit_TAM_OTURAN.png ve alternatif koordinat kodu adayı | **Kısmi ilerleme; gerçek temiz girdi görseli eksik.** Kullanıcı eki olan 1014×1024 numaralı görsel ile eski script2.py arasındaki boyut/koordinat uyuşmazlığı sürüyor. Library'de asistan üretimi script2_duzeltilmis.py (6.564 B; SHA-256 ee29769a...) bulundu; py_compile ve ideal yüz çokgenleri üzerinde 405 benzersiz merkez testi geçti. Kodun beklediği numarasız piramit_acinimi.png bulunmadığından gerçek görsel testi yapılmadı; kod GitHub'a kopyalanmadı. | Gerçek numarasız şablonu bul/temin et; aday koordinatlarını bu görselde doğrula; 9×9 üçgen gruplamasını ve Sudoku kurallarını bağımsız test et. |
| 9 | [Yatırım Araştırma ve Algoritmik Ticaret Sistemi](Uygulama/yatirim-arastirma-asistani/README.md) | Algoritmik Ticaret sohbetinde atıf yapılan altı sayfalık teknik makale | **Kaynak ZIP'te yok.** README ve sentez makalenin ham ZIP içinde bulunmadığını söylüyor; GitHub tree/harici manifestte makale kaydı yok. | Özgün altı sayfalık makaleyi temin etmek; önerileri özgün belgeyle karşılaştırmak. Dosya adı/başlık tahmin edilmemeli. |
| 10 | [AI Agent Browser Studio](Uygulama/ai-kodlama-tarayicisi/README.md) | Gemini Canvas, AI Studio planı ve Coding Studio kaynak kodu | **Kaynakta anılıyor / gerçek kod hâlâ yok.** Library'de ai_studio_code (1).txt (4.213 B; SHA-256 dcf17bc...) adlı, 33 satırlık Electron tabanlı mimari şema bulundu; çalıştırılabilir kaynak kodu değil. Başlık/dosya adı incelenen ChatGPT export konuşmalarında eşleşmediğinden bu projeye provenansı doğrulanamadı ve kaynak kodu olarak sayılmadı. | Canvas export'u, AI Studio planı ve gerçek uygulama dosyalarını kaynak sohbetten yeniden temin et; Library şemasını yalnızca provenansı ayrıca doğrulanırsa yardımcı referans say. |
| 11 | [İlham Uygulaması](Uygulama/ilham-uygulamasi/README.md) | Kullanıcının paylaştığını belirttiği yerel uygulama kodu | **Kaynakta anılıyor / binary yok.** 11.10.2026 Gemini kaynağı kullanıcının yerel uygulama dosyasını paylaştığını belirtir; ancak dosya ham ZIP'te ve GitHub proje klasöründe bulunmamaktadır. Dosya adı/ID/boyut doğrulanamadı. | Özgün yerel kod dosyasını yeniden temin etmek; SHA-256 hesaplamak ve Gemini'nin kod gözlemlerini gerçek kaynakla karşılaştırmak. |
| 12 | [Testmatik](Uygulama/testmatik/README.md) | Sohbette atıf yapılan taslak plan ekran görüntüsü | **Kaynakta anılıyor / export'ta yok.** Kaynak sentezi görselin dışa aktarım JSON'unda bulunmadığını belirtir; dosya adı/ID/boyut yok. sources/Soru-sınav.txt (6.265 B) GitHub'da vardır, ancak arşiv sentezine göre asistan üretimi örnek plandır; kullanıcı kaynak/nihai gereksinim değildir. | Özgün plan ekran görüntüsünü temin etmek; asistan örneği ile kullanıcının onayladığı gereksinimleri ayrı tutmak. |
| 13 | [Etkileşimli Film Afişi Duvarı / Web Uygulama Geliştirme](Uygulama/web-uygulama-gelistirme/README.md) | Kaynak fikirde atıf yapılan referans video | **Kaynakta anılıyor / export'ta yok.** README ve sentez, video içeriğinin dışa aktarımda bulunmadığını kaydeder; dosya adı/ID/boyut yok. | Özgün video kaynağını temin etmek; video olmadan efekt/etkileşim ayrıntısı uydurmamak. |

## Ayrı doğrulanmış dosyalar — bekleyenler ile karıştırılmamalı

- **Gölge Han:** Manifestte listelenen 3 PDF + 2 EPUB, GitHub tree'de beş dosya olarak bulunur ve ağaç boyutları manifest byte boyutlarıyla eşleşir. Bu turda dosyalar indirilip SHA-256 yeniden hesaplanmadı; bu nedenle manifest hash'leri kriptografik olarak yeniden doğrulanmış sayılmaz.
- **Kromatik Sudoku:** Manifestte listelenen yedi kaynak dosyasının tamamı GitHub tree'de yer alır. Ancak bu, `script2.py` tarafından beklenen farklı göreli yolun mevcut olduğu anlamına gelmez.
- **Yatırım Araştırma:** Mevcut `external_sources/` altında manifestte kayıtlı yedi binary dosya vardır. Eksik altı sayfalık teknik makale bu dosyalar arasında değildir.

## Kapsam ve güvenilirlik

Bu envanter, 31.12.2026 tarihinde bilinen açık ek/provenans kayıtlarını bir araya getirir; tüm 58 proje için her mesajdaki her attachment'ın eksiksiz bir yeniden taraması değildir. 31.12.2026 kaynak ZIP kontrolünde iki proje dışa aktarım ZIP'inin yalnızca Markdown (1.280 ve 1.290 dosya), ChatGPT konuşma ZIP'inin 2 JSON ve proje import ZIP'inin 33 Markdown + 1 YAML içerdiği doğrulandı; bu dört ZIP içinde binary/ek dosya türü yoktur. Kaynak sohbet metadata'sı veya pointer kimliği dosya içeriğinin varlığı, erişilebilirliği, doğruluğu ya da uygulamanın çalıştığı anlamına gelmez.

Dosya yeniden temin edilmeden binary, hash, şema, görsel kalite, yazılım çalıştırma veya yayın durumu hakkında doğrulanmış iddia eklenmemelidir.
