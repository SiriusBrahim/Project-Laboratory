# Etkileşimli Web Uygulama Mimarisi

- **Durum:** Taslak / Referans Mimari
- **Kaynak Sohbet:** `proje - Etkileşimli Web Uygulama Geliş...`
- **Kategori:** Web Uygulama Mimarisi & UI/UX Sistemi

## Mimari Yaklaşım
- **Sıfır Maliyetli İzole Sandbox:** Sunucu maliyeti olmadan yerel/tarayıcı içinde çalışabilen dikey yerleşimli yerel seçenek motoru ve test ortamı.
- **Mobil Öncelikli Duyarlı Arayüz:** Masaüstü düzenini küçültmek yerine mobil ekranlar için özel tasarlanmış **Dinamik Kart Arayüzü (Dynamic Card Interface)** ve **Alt Dock Navigasyon (Bottom Dock Navigation)**.
- **Veri Katmanı:** Çevrimdışı çalışma, oturumlar arası durum kalıcılığı ve hızlı sorgulama için **SQLite** çekirdek veri katmanı.
- **Modüler React Yapısı:** Bileşen mantığı, deterministik puanlama/profil motoru, anlamsal keşif arayüzü ve yerel depolama yöneticilerinin ayrıştırılması (Cinethos ve benzeri projelerde uygulanan yapı).
