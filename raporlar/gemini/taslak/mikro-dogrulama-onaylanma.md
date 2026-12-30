# Ücretli Mikro-Doğrulama ('Onaylanma') Uygulaması — Gemini İnceleme Raporu

- **İnceleme Tarihi:** 21 Aralık 2026
- **Proje Adı:** Ücretli Mikro-Doğrulama ('Onaylanma') Uygulaması (`mikro-dogrulama-onaylanma`)
- **Kaynak README Yolu:** `projeler/taslak/mikro-dogrulama-onaylanma/README.md`
- **Önceki Baz Commit:** Bulunmuyor (İlk baz çizgisi incelemesi)
- **İncelenen Diff Kapsamı:** `.gemini-context/project-changes.patch` (Commit farkı bulunmamaktadır; ilk baz çizgisi değerlendirmesidir)
- **Bağlam Sınırı:** Yalnızca README, proje bağlamı ve diff dosyası incelenmiştir. Kod tabanı ve canlı web araması bu kapsamda yer almamaktadır; README dışındaki iddialar doğrulanmamış kabul edilmiştir.

### Önceki İncelemeden Devralınan Durum
Önceki Gemini raporu veya durum kaydı bulunmamaktadır. Bu çalışma, eserin ilk baz çizgisi (baseline) değerlendirmesidir.

---

## 1. Teknik Mimari
- **Belgelenen Mevcut Mimari:** README'de somut bir teknik mimari tanımı bulunmamaktadır. Proje şu an konsept aşamasındadır ve "mikro kademeli sosyal onay", "akran değerlendirmesi" ve "yapılandırılmış geri bildirim puanlaması" başlıklarından ibarettir.
- **Önerilen Bileşenler ve Sorumluluklar (Öneri):**
  - *Kimlik ve Profil Servisi:* Kullanıcı kayıt, kimlik doğrulama, sosyal profil ve itibar/güven skoru yönetimi.
  - *Mikro-Etkileşim ve Onay Motoru:* Ücretli/kademeli onay isteklerinin oluşturulması, hedef kitleye veya akran havuzuna dağıtılması.
  - *Yapılandırılmış Geri Bildirim Servisi:* Akran değerlendirmelerinin puanlanması, metin/kriter bazlı geri bildirimlerin toplanması ve işlenmesi.
  - *Ödeme ve Kredi/Cüzdan Altyapısı:* Mikro işlemler, bakiye yükleme, ücretli onay talepleri ve komisyon yönetimi.
- **Veri Akışı ve Veri Varlıklar (Öneri):**
  - *Veri Akışı:* Kullanıcı -> Bakiye Yükleme -> Onay Talebi Oluşturma -> Akran Havuzuna Dağıtım -> Yapılandırılmış Geri Bildirim ve Puanlama -> Onay Tamamlama ve Ödeme Transferi.
  - *Temel Varlıklar:* `User` (Kullanıcı), `VerificationRequest` (Onay Talebi), `Feedback` (Geri Bildirim), `Transaction` (İşlem/Cüzdan), `ReputationScore` (İtibar Skoru).
- **Riskler ve Değerlendirme:** Ölçeklenebilirlik (yüksek eşzamanlılıkta işlem tutarlılığı), güvenilirlik (sahte/spam onayların önlenmesi), güvenlik (ödeme ve veri gizliliği) ve gözlemlenebilirlik riskleri mevcuttur. Belgelenen gerçekler ile önerilen mimari bileşenler birbirinden kesin olarak ayrılmıştır; teknoloji seçimleri henüz doğrulanmamıştır.

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar
- **Değerlendirilen Kategoriler ve Öneriler (Öneri):**
  - *Backend Çatısı:* Node.js (Express / NestJS) veya Python (FastAPI). Hızlı geliştirme ve mikroservis uyumluluğu sağlar. Lisans: Açık kaynak (MIT). Entegrasyon riski: Düşük.
  - *Veritabanı Katmanı:* PostgreSQL (ilişkisel veri ve finansal işlemler için ACID uyumluluk) + Redis (önbellekleme ve anlık bildirim kuyrukları). Lisans: Açık kaynak. Entegrasyon riski: Düşük.
  - *Ödeme Altyapısı:* Stripe, Lemon Squeezy veya yerel ödeme ağ geçitleri (mikro işlemler için). Maliyet/Kota: İşlem başına komisyon oranları (% + sabit ücret). Entegrasyon riski: Orta (finansal regülasyonlar ve güvenlik standartları nedeniyle).
  - *Kimlik Doğrulama:* OAuth 2.0 / OpenID Connect. Lisans: Standart. Entegrasyon riski: Düşük.
- **Kısıtlar ve Notlar:** Güncel sürüm, fiyat ve kota detayları canlı web araması ile doğrulanmadığından kesin rakamlar verilmemiştir. İlk aşamada karmaşık blokzincir veya token tabanlı ekonomi modelleri yerine standart fiat mikro-işlem ve veritabanı modelleri tercih edilerek karmaşıklık minimize edilmelidir.

## 3. Özellik Listesi ve Geliştirme Yol Haritası
- **Önceliklendirme:**
  - *MVP (Minimum Viable Product):*
    - Temel kullanıcı kaydı ve profil yönetimi.
    - Simüle edilmiş kredi/bakiye yükleme ve basit onay talebi oluşturma.
    - Akranlar arası yapılandırılmış metin geri bildirimi ve puanlama arayüzü.
    - *Kabul Kriteri:* Kullanıcının bakiye simülasyonu ile talep açabilmesi, başka bir kullanıcının bu talebe yapılandırılmış geri bildirim ve puan verebilmesi.
  - *Sonraki Fazlar (Phase 2):*
    - Gerçek ödeme ağ geçidi entegrasyonu (Stripe vb.).
    - Gelişmiş itibar ve güven skoru hesaplama algoritmaları.
    - Anti-fraud ve spam filtreleme mekanizmaları.
  - *İleri Seviye (Phase 3):*
    - Otomatik akran eşleştirme ve yapay zeka destekli ön değerlendirme.
    - Üçüncü taraf entegrasyonları ve API ekosistemi.
- **Bağımlılıklar ve Doğrulama:** Ödeme güvenliği testleri, akran değerlendirmelerinde tarafsızlık testleri, birim (unit) ve entegrasyon testleri.

## 4. Rakip Uygulamalar ve Benzer Projeler
- **Referans Durumu:** README'de özel bir rakip adı belirtilmemiştir. Proje "Sosyal Psikoloji & Mikro-Etkileşim Uygulaması" olarak konumlandırılmıştır.
- **Sınıflandırma ve Benzer Alanlar (Öneri):**
  - Profesyonel akran değerlendirme ve danışmanlık platformları.
  - Creator economy (yaratıcı ekonomisi) odaklı mikro bahşiş, geri bildirim ve onay platformları.
- **Pazar ve Rekabet Değerlendirmesi:** Canlı web araştırması yapılmadığı için güncel pazar durumu, rakip fiyatlandırma modelleri ve pazar payı doğrulanmamıştır; bu nedenle üstünlük iddiasında bulunulmamaktadır.
- **İleride Doğrulanması Gereken Araştırma Soruları:** Mikro onay pazarındaki yasal düzenlemeler, mikro işlem komisyonlarının yüksek işlem maliyetlerini karşılama sürdürülebilirliği ve kullanıcı edinme maliyetleri (CAC).

## 5. Eksik Noktalar ve Potansiyel Sorunlar
- **Risk Değerlendirmesi:**
  - *Teknik Risk (İşlem Tutarlılığı):* Eşzamanlı mikro işlem çakışmaları. (Olasılık: Orta, Etki: Yüksek | Azaltma: ACID uyumlu veritabanı ve işlem kuyrukları | Doğrulama: Yük ve concurrency testleri).
  - *Güvenlik ve Kötüye Kullanım (Spam/Sahte Onay):* Parçalı onay sisteminin manipüle edilmesi ve sahte itibar ticareti. (Olasılık: Yüksek, Etki: Yüksek | Azaltma: Algoritmik güven skorları ve denetim mekanizmaları | Doğrulama: Simülasyon testleri).
  - *Finansal Maliyet:* Mikro işlemlerin ödeme gateway komisyonları altında ezilmesi. (Olasılık: Yüksek, Etki: Orta | Azaltma: Paket kredi yükleme modelleri).
- **Bilinmeyenler:** Hedef kitle netliği, gelir modeli detayları, yasal ve etik uyumluluk gereksinimleri.
- README dışından doğrulanamayan hususlar kesin eksiklik olarak değil, konsept aşamasındaki açık sorular olarak ele alınmıştır.

## 6. Geliştirmeye Hazır mı? (Hazırlık Skoru)
- **Tek Karar:** Ön Araştırma Gerekli
- **Hazırlık Skoru:** 20 / 100
- **Puanın Ölçütleri:**
  - *Kapsam:* 25/100 (Kavramsal düzeyde, detaylı iş akışı ve ürün tanımı henüz yapılmamış)
  - *Teknik Netlik:* 15/100 (Mimari, teknoloji yığını ve veri modeli tanımlanmamış)
  - *Veri ve Bağımlılıklar:* 20/100 (Ödeme, regülasyon ve güvenlik bağımlılıkları belirsiz)
  - *Uygulanabilirlik:* 20/100 (MVP kapsamı ve gelir modeli doğrulanmamış)
- **Kararın Gerekçesi:** Proje henüz yalnızca fikir notu ve başlık seviyesindedir (`projeler/taslak/mikro-dogrulama-onaylanma/README.md`). Teknik mimari, iş modeli ve güvenlik/etik çerçeve netleştirilmeden kodlama aşamasına geçilemez.
- **En Küçük Anlamlı Sonraki Adım:** Projenin iş modelini, kullanıcı akışlarını (user flow) ve temel veri modelini içeren detaylı bir gereksinim dokümanı (`GELISTIRME_PLANI.md`) taslağının oluşturulması.
  - *Beklenen Çıktı:* Taslak gereksinim ve mimari dokümanı.
  - *Tamamlanma Ölçütü:* Temel akışların, gelir modelinin ve MVP kapsamının yazılı olarak netleştirilmesi.
