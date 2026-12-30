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
| 6 | [Doğal Kafe / Havuzlu Kafe](Fiziksel/dogal-kafe-bahce-lezzet/README.md) | 7 sohbet görseli ve ayrıca 1 Library render'ı | **3 sohbet görseli materialize edildi / GitHub'a aktarılmadı; 4 pointer çözümlenemedi.** Materialize edilen sohbet görselleri: `120837.jpg`, `120827.png`, `123384.png`. Ayrı Library render: `Simetrik Bahçeli Modern Ev Planı.png`; GitHub'a aktarılmadı. Durum ayrıntıları `sources/images/IMAGE_ASSETS_PENDING.md` içinde. | Üç dosyayı tekrar çalışma alanına alıp içerik/hash kontrolünden sonra yüklemek; dört pointer'ı özgün kaynak üzerinden yeniden çözmeyi denemek. Library render'ı ayrı kaynak olarak etiketlemek. |
| 7 | [Gölge Han: 313](Yazarlık/golge-han/README.md) | 4 görsel asset pointer'ı | **Pointer çözümlenemedi.** Kaynak sentezi dört görsel metadata kaydı olduğunu ve binary'lerin incelenmediğini bildirir. Projedeki beş PDF/EPUB harici dosyası ayrı olarak GitHub tree'de mevcut; bu dört görsel onlardan farklıdır. | Kaynak JSON/Library üzerinden pointer'ları çözmek; erişilebilen görselleri bağımsız dosya olarak kaydedip hash'lemek. |
| 8 | [Kromatik Sudoku](Uygulama/kromatik-sudoku/README.md) | `sources/script2.py` tarafından beklenen `sources/piramit_acinimi.png` | **Beklenen girdi yolu eksik.** Script göreli olarak tam bu adı açıyor; GitHub tree'de bu tam yolda dosya yok. `sources/external_sources/` altında `numarali_piramit_acinimi-bf41cdc9221acc87.png` var; bunun amaçlanan girdi olduğu kullanıcı/çalıştırma testiyle henüz doğrulanmadı. | Önce amaçlanan görseli teyit etmek; sonra scripti mevcut gerçek dosyaya yönlendirmek veya beklenen kopyayı doğru yere eklemek; scripti çalıştırıp çıktı doğrulamak. |
| 9 | [Yatırım Araştırma ve Algoritmik Ticaret Sistemi](Uygulama/yatirim-arastirma-asistani/README.md) | Algoritmik Ticaret sohbetinde atıf yapılan altı sayfalık teknik makale | **Kaynak ZIP'te yok.** README ve sentez makalenin ham ZIP içinde bulunmadığını söylüyor; GitHub tree/harici manifestte makale kaydı yok. | Özgün altı sayfalık makaleyi temin etmek; önerileri özgün belgeyle karşılaştırmak. Dosya adı/başlık tahmin edilmemeli. |

## Ayrı doğrulanmış dosyalar — bekleyenler ile karıştırılmamalı

- **Gölge Han:** Manifestte listelenen 3 PDF + 2 EPUB, GitHub tree'de beş dosya olarak bulunur ve ağaç boyutları manifest byte boyutlarıyla eşleşir. Bu turda dosyalar indirilip SHA-256 yeniden hesaplanmadı; bu nedenle manifest hash'leri kriptografik olarak yeniden doğrulanmış sayılmaz.
- **Kromatik Sudoku:** Manifestte listelenen yedi kaynak dosyasının tamamı GitHub tree'de yer alır. Ancak bu, `script2.py` tarafından beklenen farklı göreli yolun mevcut olduğu anlamına gelmez.
- **Yatırım Araştırma:** Mevcut `external_sources/` altında manifestte kayıtlı yedi binary dosya vardır. Eksik altı sayfalık teknik makale bu dosyalar arasında değildir.

## Kapsam ve güvenilirlik

Bu envanter, 31.12.2026 tarihinde bilinen açık ek/provenans kayıtlarını bir araya getirir; tüm 58 proje için her mesajdaki her attachment'ın eksiksiz bir yeniden taraması değildir. Kaynak sohbet metadata'sı veya pointer kimliği dosya içeriğinin varlığı, erişilebilirliği, doğruluğu ya da uygulamanın çalıştığı anlamına gelmez.

Dosya yeniden temin edilmeden binary, hash, şema, görsel kalite, yazılım çalıştırma veya yayın durumu hakkında doğrulanmış iddia eklenmemelidir.
