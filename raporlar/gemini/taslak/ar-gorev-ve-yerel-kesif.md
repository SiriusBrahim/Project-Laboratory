# AR Destekli Görev ve Yerel Keşif Uygulaması — Gemini İnceleme Raporu

- **İnceleme Tarihi:** 19 Aralık 2026
- **Proje Adı:** AR Destekli Görev ve Yerel Keşif Uygulaması (`ar-gorev-ve-yerel-kesif`)
- **Kaynak README Yolu:** `projeler/taslak/ar-gorev-ve-yerel-kesif/README.md`
- **Önceki Baz Commit:** Yok (İlk İnceleme)
- **İncelenen Diff Kapsamı:** Commit farkı yok (ilk baz çizgisi incelemesi)
- **Bağlam Sınırı:** Sadece proje README dosyası incelenmiştir. Kod tabanı, testler, canlı API'ler veya harici dosyalar bu inceleme kapsamına dahil değildir.

## Önceki İncelemeden Devralınan Durum
Bu proje ilk kez Gemini tarafından incelenmektedir; önceki Gemini raporu veya durum kaydı bulunmamaktadır.

---

## 1. Teknik Mimari

### Belgelenen Mevcut Mimari (README Verileri)
- **Platform:** Öncelikli mobil uygulama; harita servisleri ve artırılmış gerçeklik (AR) entegrasyonu.
- **Temel Roller:** Kullanıcı, İşletme ve Platform Yöneticisi.
- **Temel İş Akışı:** Harita üzerinden görev keşfi -> Koşul sağlama ve doğrulama (konum, QR/NFC, görev kanıtı) -> Ödül kazanımı (puan, rozet, indirim kuponu) -> İşletmede tek kullanımlık kodla harcama/onay.

### Önerilen Bileşenler ve Sorumlulukları (Öneri)
- **Mobil İstemci (Flutter / React Native):** Kullanıcı arayüzü, harita görünümü, AR katmanı ve yerel cüzdan yönetimi.
- **Konum ve Harita Servisi (Öneri - Mapbox / Google Maps SDK):** Coğrafi sorgular, rota çizimi ve geofencing (bölge sınırlaması) yönetimi.
- **Backend Servisi (Öneri - Node.js / Go / FastAPI):** Görev kataloğu, kullanıcı ilerleme motoru, işletme kampanya yönetimi ve API gateway.
- **Doğrulama ve Güvenlik Servisi:** QR/NFC token üretimi, tek kullanımlık kod doğrulama ve konum sahteciliği (GPS spoofing) kontrol mekanizmaları.
- **Veritabanı ve Önbellek (Öneri - PostgreSQL + Redis):** Kullanıcı profilleri, görevler, işletme stokları ve anlık ödül kodları için ilişkisel ve hızlı önbellek yönetimi.

### Veri Akışı ve Varlıklar
- **Temel Varlıklar:** `Kullanıcı`, `İşletme`, `Kampanya/Ödül`, `Görev`, `KullanıcıGörevİlerlemesi`, `TekKullanımlıkToken`.
- **Veri Akışı:** Kullanıcı konumu gönderilir -> Backend yakınındaki görevleri döner -> Kullanıcı koşulları sağladığını bildirir (konum/QR) -> Sistem doğrular -> Puan/Rozet tanımlanır ve işletme için benzersiz harcama kodu üretilir.

### Risk Değerlendirmesi
- **Güvenlik (Yüksek):** Konum sahteciliği (GPS spoofing) ile fiziksel olarak bulunulmayan yerlerden görev tamamlama riski.
- **Ölçeklenebilirlik (Orta):** Yoğun saatlerde anlık konum sorgularının veritabanı yükü.
- **Gözlemlenebilirlik (Orta):** İşletme doğrulama hatalarının ve kupon çakışmalarının takibi için detaylı loglama ihtiyacı.

---

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar

- **Mobil Çerçeve (Flutter / React Native):** Tek kod tabanıyla iOS ve Android desteği sağlar.
  - *Alternatif:* Native (Swift / Kotlin).
  - *Lisans/Maliyet:* Açık kaynak (MIT/Apache 2.0).
  - *Entegrasyon Riski:* Düşük-Orta (AR kütüphanelerinin native entegrasyonlarında ek efor gerekebilir).
- **Harita ve AR SDK (Mapbox Maps SDK / ARCore / ARKit):** Zengin harita görselleştirmesi ve AR marker yerleşimi.
  - *Alternatif:* Google Maps SDK.
  - *Lisans/Maliyet:* Kullanım kotasına bağlı ticari lisans/ücretlendirme modeli (Canlı maliyetler doğrulanmamıştır).
  - *Entegrasyon Riski:* Yüksek (Cihaz uyumluluğu ve batarya tüketimi).
- **Backend & API (Node.js / Express veya Python FastAPI):** Hızlı prototipleme ve JSON tabanlı REST/GraphQL API iletişimi.
  - *Alternatif:* Go (fiber/gin) yüksek performans için.
  - *Lisans/Maliyet:* Açık kaynak, ücretsiz.
  - *Entegrasyon Riski:* Düşük.
- **Güvenlik ve Token Üretimi (JWT / Kriptografik Rastgele Token):** İşletme ödül kodlarının güvenliği için süreli ve imzalı token yapısı.
  - *Alternatif:* Blokzincir tabanlı kuponlar (İlk aşama için aşırı karmaşık, önerilmez).
  - *Lisans/Maliyet:* Ücretsiz / Standart kütüphaneler.
  - *Entegrasyon Riski:* Düşük.

*Not: Güncel sürüm, fiyat ve kota limitleri (Mapbox, Google Maps vb.) canlı web araması yapılmadığı için doğrulanmamıştır.*

---

## 3. Özellik Listesi ve Geliştirme Yol Haritası

### Önceliklendirme
1. **MVP (Minimum Viable Product):**
   - Kullanıcı kayıt ve temel profil.
   - 2D Harita üzerinde görev noktalarını listeleme (AR hariç).
   - QR kod veya manuel konum onayıyla görev tamamlama.
   - Puan cüzdanı ve işletme indirim kodu oluşturma / işletme doğrulama ekranı.
2. **Sonraki Fazlar:**
   - AR destekli kamera görünümü ve 3D görev işaretleri.
   - Rozetler, seviye sistemi ve günlük/haftalık seri (streak) hedefleri.
   - İşletme kampanya yönetim paneli ve temel analitik.
3. **İleri Seviye:**
   - Yapay zekâ destekli kişiselleştirilmiş rota ve görev önerileri.
   - Gelişmiş anti-spoofing ve yapay zekâ tabanlı dolandırıcılık tespiti.

### Kabul Kriterleri ve Doğrulama
- **MVP Kabul Kriteri:** Kullanıcının harita üzerinden bir görevi seçebilmesi, QR okutarak görevi tamamlayabilmesi ve kazandığı kodu işletmede onaylatabilmesi.
- **Test Yaklaşımı:** Birim testleri (Jest/PyTest), uçtan uca (E2E) mobil testler ve konum/QR doğrulama senaryolarının simülasyonu.

---

## 4. Rakip Uygulamalar ve Benzer Projeler

### Referans Kategorileri (Benzer Ekosistemler)
- **Konum Tabanlı Oyunlaştırma (Örn: Pokémon GO, Ingress):** Gerçek dünya konumlarına dayalı görev ve keşif mekanikleri.
  - *Örtüşen Yön:* Harita üzerinde fiziksel konuma gitme zorunluluğu ve oyunlaştırma (puan/ödül).
  - *Ayrışan Yön:* Bu proje doğrudan yerel işletme ekonomisi ve indirim ekosistemine odaklanmaktadır; saf eğlence oyunundan ziyade ticari bir teşvik platformudur.
- **Foursquare / Swarm & Yerel Keşif Uygulamaları:** Mekan check-in'leri ve rozet sistemleri.
  - *Örtüşen Yön:* Yerel işletme keşfi ve check-in ödülleri.
  - *Ayrışan Yön:* Aktif görevler ve yapılandırılmış ödül/indirim akışları.

*Not: Canlı pazar araştırması yapılmadığı için mevcut rakiplerin güncel pazar payları ve özellikleri doğrulanmamıştır. Bu hususlar ileride pazara giriş analizinde doğrulanmalıdır.*

---

## 5. Eksik Noktalar ve Potansiyel Sorunlar

- **Konum Sahteciliği (GPS Spoofing):**
  - *Olasılık / Etki:* Yüksek / Yüksek.
  - *Azaltma Önerisi:* Sadece GPS yerine QR/NFC, Bluetooth Beacon veya işletme içi onay mekanizmalarıyla doğrulamayı zorunlu kılmak.
  - *Doğrulama İhtiyacı:* Anti-spoofing kütüphanelerinin test edilmesi.
- **Gizlilik ve KVKK / GDPR Uyumu:**
  - *Olasılık / Etki:* Orta / Yüksek.
  - *Azaltma Önerisi:* Arka plan konum takibini devre dışı bırakmak, açık rıza almak ve hassas konum verilerini saklamamak.
  - *Doğrulama İhtiyacı:* Hukuki uyumluluk kontrolü.
- **İşletme Sürdürülebilirliği ve Ödül Finansmanı:**
  - *Olasılık / Etki:* Yüksek / Yüksek.
  - *Azaltma Önerisi:* İşletmeler için düşük maliyetli pilot paketler sunmak ve komisyon/abonelik modelini netleştirmek.

---

## 6. Geliştirmeye Hazır mı? (Hazırlık Skoru)

- **Karar:** Ön Araştırma Gerekli (Kısmen Hazır)
- **Hazırlık Skoru:** **60 / 100**
  - *Kapsam Netliği (20/25):* Ürün fikri, roller ve temel akışlar net şekilde tanımlanmıştır.
  - *Teknik Netlik (15/25):* Mimari bileşenler özetlenmiş ancak teknoloji yığını seçimi ve AR altyapısı henüz somutlaştırılmamıştır.
  - *Veri ve Bağımlılıklar (10/25):* İşletme ağı, gelir modeli ve konum doğrulama detayları henüz belirsizdir.
  - *Uygulanabilirlik (15/25):* MVP kapsamı (AR yerine harita + QR) sayesinde teknik olarak geliştirilebilir durumdadır.
- **Kararın Nedeni:** Proje konseptüel olarak tutarlıdır; ancak teknik altyapı seçimleri, pilot bölge stratejisi ve gelir modeli netleştirilmeden doğrudan kodlamaya geçilmemelidir.
- **En Küçük Anlamlı Sonraki Adım:** MVP kapsamını netleştiren bir "Teknik Mimari ve Veritabanı Şeması" dokümanının hazırlanması ve ilk pilot işletme kategorisinin belirlenmesi.
