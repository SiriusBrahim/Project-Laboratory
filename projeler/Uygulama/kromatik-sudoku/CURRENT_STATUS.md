# Kromatik Sudoku — Güncel Durum

## Seçilen konsept
- Dört büyük üçgen yüz: A üstte; B alt-sol; C alt-sağ; D alt-orta.
- Her yüz 9 küçük üçgen hücre içerir.
- Tasarım hedefi 36 aktif benzersiz hücre ve pasif hücre olmamasıdır.
- Sayılar 1–9 aralığındadır.
- Tekrar yasağı tüm tahtaya global uygulanmaz; yüz/hat/bölge kısıtları üzerinden tanımlanmalıdır.
- Geliştirilmiş B konsepti seçilmiştir.

## Henüz kanıtlanmamış / çözülmemiş
- Dört yüzün hücre üyelikleri ile 36 benzersiz hücre sayısının topolojik olarak tutarlı olup olmadığı.
- Hücrelerin kesin koordinatları, ID'leri ve yönelimleri.
- Ortak kenarların ve komşuluk grafiğinin tam tanımı.
- H1 yatay, H2 sol çapraz, H3 sağ çapraz kısıt kümelerinin kesin hücre listeleri.
- Ortak hücrelerin her yüzün 1–9 sayı setiyle çelişmeden çalışması.
- Geçerli ve tekil çözüm üreten constraint solver.
- 2026-09 ve 2026-11 takip sohbetlerindeki değişikliklerin tam sentezi.

Geometri ve hücre üyelikleri makinece doğrulanabilir bir modelde tanımlanmadan puzzle generator veya tamamlanmış oyun durumu ilan edilmemelidir.
