# Görsel Ekleri — Aktarım Durumu

## Kaynak sohbet görselleri

Kaynak sohbetlerin dışa aktarım metadata'sında **7 image asset pointer** kaydı vardır. 31.12.2026 tarihli yeniden kontrolde Library görsel envanterinde üç eşleşen dosya bulundu; dosyalar yeniden materialize edildi, açıldı ve SHA-256 değerleri hesaplandı.

| Kaynak görsel | Kaynaktaki metadata ölçüsü | Gerçek dosya ölçüsü / türü | Byte | SHA-256 | Güncel durum |
|---|---:|---|---:|---|---|
| 120837.jpg | 1168×784 | 1536×1031 JPEG | 264.705 | dda44f89437f3f57c27369d52b6679fd67aeae228c734231d12f3c065a9d3dfc | Library'de bulundu, materialize edildi ve görsel olarak incelendi; GitHub'a yüklenmedi. |
| 120827.png | 513×275 | 1536×823 JPEG (uzantı PNG) | 144.337 | 4247aa4764ec6f9e90add708f3237647a40811852338843443e14ea8b8d4e6a1 | Library'de bulundu, materialize edildi ve görsel olarak incelendi; GitHub'a yüklenmedi. |
| 123384.png | 609×342 | 1536×863 JPEG (uzantı PNG) | 57.035 | 315f7992c0073515002a0cd229421d2de203004345f6791458badf65d635b29a | Library'de bulundu, materialize edildi ve görsel olarak incelendi; GitHub'a yüklenmedi. |
| Kaynak pointer — Kafe-Havuz Projesi Görselleştirmesi | 1524×2032 | Binary bulunamadı | — | — | Pointer çözümlenemedi. |
| Kaynak pointer — Konteyner Kafe Tasarımı | 1168×784 | Binary bulunamadı | — | — | Pointer çözümlenemedi. |
| Kaynak pointer — Konteyner Kafe Tasarımı | 1403×752 | Binary bulunamadı | — | — | Pointer çözümlenemedi. |
| Kaynak pointer — Kafe-Proje Çizimi Talebi | 513×275 | Binary bulunamadı | — | — | Pointer çözümlenemedi. |

**Görsel içerik kontrolü:** 120837.jpg, ölçü işaretleri taşıyan yukarıdan görünüşlü yerleşim çizimidir. 120827.png, kırmızı sınırla işaretlenmiş alanı gösteren uydu/arsa görüntüsüdür. 123384.png, kırmızı parsel sınırını ve kahverengi yol/yeşil çevre ayrımını gösteren çizimdir. Bu görsel incelemesi parsel ölçülerinin doğruluğunu, ölçeği, aplikasyonu, ruhsatı veya mimari uygulama projesini doğrulamaz.

**Aktarım durumu:** 3/7 sohbet görseli Library'den yeniden elde edildi; 4 pointer hâlâ çözümlenemedi. **0/7 sohbet görseli GitHub'a binary olarak aktarılmıştır.** Hash'ler bu turda materialize edilen dosyaların yerel baytlarından hesaplandı; GitHub'da karşılık binary bulunmadığı için GitHub dosyası karşılaştırması yapılamadı.

## Ayrı Library render'ı — sohbet eki sayılmaz

- Dosya: Simetrik Bahçeli Modern Ev Planı.png
- Library file ID: file_00000000226c81f4a7b04542863bfa57
- Ölçü/tür: 1531×1027 PNG
- Boyut: 3.201.232 byte
- SHA-256: ee94e3a95f7ad5a7e66cd90cf255ea643e178b3a6324831c9c6b496da141686a
- İçerik: simetrik bahçeli, üstten görünüşlü modern ev/konteyner yerleşim render'ı.
- **Durum:** Ayrı Library görseli olarak materialize edildi ve incelendi; yedi sohbet attachment'ından biri değildir, GitHub'a yüklenmedi.

## Kanıt sınırı

Bu belge görsellerin GitHub arşivinde bulunduğu veya ölçülendirme/uygulama doğrulamasından geçtiği anlamına gelmez. Dosyalar çalışma alanında yeniden elde edilmiş olsa da bu turda GitHub'a binary yüklemesi yapılmadı. Dört çözümlenemeyen pointer için görsel içeriği, ad veya hash uydurulmadı.
