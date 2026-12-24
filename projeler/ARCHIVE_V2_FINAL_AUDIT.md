# archive_v2 — Son Denetim Raporu

**Denetim tarihi:** 2026-12-24  
**Denetlenen dal:** `archive_v2`  
**Denetim öncesi HEAD:** `f18408291de5f294ee1637d42057aaf49267f1ad`

## 1. Yapısal doğrulama

- Git ağacı recursive olarak eksiksiz döndü (`truncated: false`).
- Denetim öncesi ağaçta 368 kayıt vardı.
- 39 proje klasörü doğrulandı: 24 `Uygulama`, 15 `Yazarlık`.
- Her proje klasöründe şu yedi standart dosyanın tamamı mevcut:
  - `README.md`
  - `PROJECT_HISTORY.md`
  - `CURRENT_STATUS.md`
  - `DECISIONS.md`
  - `NEXT_STEPS.md`
  - `sources/DETAILED_SOURCE_SYNTHESIS.md`
  - `sources/chatgpt-export-source-index.md`
- Proje kökü yalnızca `projeler/`; projeler `projeler/Uygulama/` veya `projeler/Yazarlık/` altında.
- İç içe `archive_v2` dizini, ham `conversations-000.json` / `conversations-001.json` dosyaları veya dosya yolu/uzantısında belirgin anahtar/secret dosyası tespit edilmedi.
- Kullanıcının hariç tuttuğu sekiz YouTube/Suno/şarkı sohbeti proje klasörlerine veya kaynak dosya yollarına eklenmemiş. Hariç tutma kayıtları merkezi manifestte denetim izi olarak tutuluyor.

## 2. Kaynak indeksinde düzeltilen hata

`projeler/Yazarlık/yanki-odasi/sources/chatgpt-export-source-index.md` içindeki “31.12.2025 Hikaye Geliştirme Tavsiyeleri” sohbet UUID'sinin bir karakter grubu hatalıydı. Merkezi kaynak manifestindeki kayıtla karşılaştırılarak `69554793-6d24-832e-9501-ca632de91477` olarak düzeltildi.

## 3. Kaynak ve kayıpsızlık sınırları

- Merkezi envanter, dışa aktarımın 173 sohbet içerdiğini; 71 önceki eşleşme, 4 çapraz bağlam kaydı, kullanıcı kararıyla eklenen 3 eşleştirme, hariç tutulan 8 sohbet ve ilk incelemede proje niteliği saptanmayan 87 sohbet şeklinde sınıflandırıldığını kaydediyor.
- GitHub'daki kaynak indeksleri ve ayrıntılı sentezler tam sohbet transkripti değildir. Tam mesaj gövdeleri orijinal dışa aktarım JSON dosyalarında kalır; bu iki JSON dosyası depoya yüklenmemiştir.
- Library'deki PDF, PNG, TXT ve görsel eklerin bir bölümü yalnızca kaynak indekslerinde kimlik/kapsam bilgisiyle kayıtlıdır; ikili dosyaların tümü `archive_v2` içine kopyalanmış değildir. Kaynak belgeleri bu sınırı belirtiyor.
- Bu nedenle arşiv, proje devri için yapılandırılmış dokümantasyon sağlar; ancak ham transkriptler ve tüm ikili ekler depoda bulunmadığından kendi başına tam, bağımsız bir kaynak paketi olarak nitelenemez.

## 4. İşlevsel doğrulama sınırı

Bu denetim GitHub dosya ağacı, belge varlığı, seçilmiş kaynak indeksleri ve commit geçmişi üzerindedir. Projelerin kodu, build'leri, APK'ları, canlı servisleri, veri kaynakları veya fiziksel prototipleri topluca çalıştırılmadı. Proje belgelerinde bu tür doğrulamalar yapılmış gibi kabul edilmemelidir.

## 5. Denetim sonucu

**Yapısal durum: geçti.** Standart belge seti ve hedef dal/kategori yapısı tamdır.  
**Kaynak izlenebilirliği: kısmi geçti.** Merkezi manifest ve kaynak indeksleri mevcuttur; bir UUID yazım hatası bu committe düzeltilmiştir.  
**Tam kaynak/ek bütünlüğü: kapsam dışı / tamamlanmamış.** Ham JSON'lar ve tüm ikili ekler GitHub'a yüklenmediği için kayıpsız, kendi kendine yeterli tam arşiv iddiası yapılmamaktadır.

Yalnızca `archive_v2` dalı hedeflenmiştir. Bu rapor, kod veya proje uygulaması doğrulaması değildir.
