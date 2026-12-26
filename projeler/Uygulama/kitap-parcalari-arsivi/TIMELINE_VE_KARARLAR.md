# Kitap Parçaları Arşivleme Uygulaması — Zaman Çizelgesi ve Kararlar

## 2026-10-23 — PDF kitap parçaları koleksiyonu
- Kaynak: conversation ID `6adbcbee-3564-83ed-b981-e7223a50cb79` (8 mesaj).
- Kullanıcı, e-posta arşivinden indirilen yaklaşık 1.000 PDF kitap parçasını tanımlamak ve aramak için uygulama istedi.
- Kapsam teknik PDF metadata'sından metnin anlamsal kimliğine genişletildi: tür, anlatım biçimi, bakış açısı, kişiler, yerler, olaylar, kavramlar ve temalar.
- Kullanıcı benzer parçalar, ortak kavramlar ve karşıt fikirleri keşfetme yaklaşımının CineTrack'e uyarlanmasını istedi. Film ilişkileri CineTrack'in ayrı özelliğidir; PDF arşivinin CineTrack'e taşınması değildir.

## Tasarım yönü
Python + PyQt6 yerel masaüstü, PDF ingestion/OCR, JSON kimlik kartları, vektör indeks, anlamsal arama ve ilişki grafiği önerildi. Bunlar mimari önerilerdir; kesin teknoloji kararı veya uygulanmış özellik kanıtı değildir.

## Açık işler
Metadata şemasını tanımla; PDF'leri read-only tarayıp checksum/duplicate/OCR ihtiyacını belirle; örnek dosyalarla extraction prototipi kur; LLM çıktısını şema ile doğrula; anlamsal arama ve ilişki grafiğini kanıtlarla test et.

## Sınırlar
PDF koleksiyonu sohbet içinde indekslenmedi; dosyalar ve çalışan prototip doğrulanmadı.
