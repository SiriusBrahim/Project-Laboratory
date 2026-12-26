# Soru-Sınav ve Öğrenme Takip Uygulaması — Gemini İnceleme Raporu

- **İnceleme Tarihi:** 25 Aralık 2026
- **Proje Adı:** Soru Sınav Uygulaması (Öğrenme Takip ve Soru Bankası)
- **Kaynak README Yolu:** `projeler/taslak/soru-sinav-uygulamasi/README.md`
- **Önceki Baz Commit:** Yok (İlk baz çizgisi incelemesi)
- **İncelenen Diff Kapsamı:** İlk inceleme; `.gemini-context/project-changes.patch` üzerinde commit farkı bulunmamaktadır.
- **Bağlam Sınırı:** İnceleme yalnızca yukarıda belirtilen README dosyası ile sınırlıdır; kod tabanı, testler ve harici veri kaynakları bu kapsamda incelenmemiştir. Önceki Gemini raporu veya durum kaydı mevcut değildir.

---

## 1. Teknik Mimari

### Belgelenen Mevcut Mimari (README Verileri)
- **Platform:** Android (Kotlin + Jetpack Compose)
- **UI Katmanı:** Jetpack Compose ekranları (Ana Sayfa, Soru, İstatistik, Konu Seçimi).
- **Domain Katmanı:** Soru yönetimi, cevap doğrulama, sınav oturumu ve ilerleme hesapları.
- **Data Katmanı:** Room yerel veritabanı; opsiyonel uzak API ve gömülü başlangıç soru bankası.
- **Test Kapsamı Önerisi:** Soru doğrulama, puanlama, süre ölçümü ve veri migration testleri.

### Önerilen Bileşenler ve Sorumlulukları (Öneri / Taslak)
- **UI (Presentation):** Kullanıcı etkileşimleri, soru ekranı akışları, kronometre/süre gösterimi, grafiksel istatistik arayüzleri.
- **Domain (Business Logic):** Soru havuzundan soru seçme algoritmaları, çoktan seçmeli/doğru-yanlış/sayısal giriş cevap doğrulama kuralları, sınav oturumu yönetimi (başlangıç, duraklatma, bitirme), net/puan hesaplama.
- **Data (Persistence & Sync):** Room veritabanı ile yerel çevrimdışı önbellekleme, başlangıç JSON/asset dosyalarından soru yükleme, uzak API ile senkronizasyon (opsiyonel).

### Veri Akışı ve Temel Varlıklar
- `ExamCategory` -> Sınav türü (YKS, KPSS, LGS, vb.)
- `Subject` / `Topic` -> Ders ve alt konular
- `Question` -> Soru içeriği, seçenekler, doğru cevap, açıklama, zorluk seviyesi
- `Attempt` -> Kullanıcının verdiği cevap, harcanan süre, sonuç (doğru/yanlış/boş), zaman damgası
- `StudySession` -> Çalışma oturumu başlangıç/bitiş zamanı ve hedefleri

### Risk Değerlendirmesi
- **Ölçeklenebilirlik:** Yerel Room veritabanında binlerce sorunun depolanması ve karmaşık sorguların çalıştırılması mobil cihazlarda performans optimizasyonu (indeksleme, sayfalama) gerektirir.
- **Güvenilirlik:** Sınav esnasında uygulamanın arka plana atılması veya kapanması durumunda oturum durumunun (`StudySession` / `Attempt`) kaybolmaması için robust yerel persistence (state persistence) şarttır.
- **Güvenlik ve Gizlilik:** Kullanıcı istatistikleri ve çalışma geçmişi yerel tutulduğu sürece yüksek güvenlik riski yoktur; uzak API senkronizasyonunda token tabanlı kimlik doğrulama gerekebilir.

---

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar

### Değerlendirilen Kategoriler ve Öneriler
1. **Yerel Veritabanı ve ORM (Room / SQLDelight)**
   - *Kullanım Amacı:* Çevrimdışı soru bankası ve sınav geçmişi saklama.
   - *Alternatif:* Realm / ObjectBox.
   - *Lisans / Maliyet:* Apache 2.0 (Açık kaynak, ücretsiz).
   - *Entegrasyon Riski:* Düşük; Android Jetpack standart bileşeni.
2. **UI Tasarım ve Grafik Kütüphaneleri (MPAndroidChart / Vico veya Compose Canvas)**
   - *Kullanım Amacı:* İstatistik ekranlarında gelişim grafikleri ve başarı oranlarının görselleştirilmesi.
   - *Alternatif:* Özel Jetpack Compose Canvas çizimleri.
   - *Lisans / Maliyet:* Apache 2.0 / MIT.
   - *Entegrasyon Riski:* Orta; Compose uyumluluğu dikkatle seçilmelidir (örn. Vico grafik kütüphanesi).
3. **Uzak Senkronizasyon (Retrofit / Ktor Client + Kotlin Serialization)**
   - *Kullanım Amacı:* Yeni soru paketlerini sunucudan çekme.
   - *Alternatif:* Firebase Firestore.
   - *Lisans / Maliyet:* Apache 2.0 / Ücretsiz (Sunucu maliyeti hariç).
   - *Entegrasyon Riski:* Düşük.

> *Not: Sürüm numaraları, güncel API kotaları ve fiyatlandırmalar canlı doğrulanmamıştır; ilk aşamada karmaşık bulut altyapıları yerine tamamen yerel (offline-first) mimari ile başlanması önerilir.*

---

## 3. Özellik Listesi ve Geliştirme Yol Haritası

### MVP (Minimum Viable Product) — Faz 1
- **Kapsam:** Android üzerinde yerel Room veritabanı ile temel soru çözme ve tek bir sınav kategorisi (örn. LGS veya YKS deneme).
- **Somut Teslim Çıktısı:** Soru listeleme, çoktan seçmeli cevap işaretleme, doğru/yanlış geri bildirimi ve basit oturum süresi tutma.
- **Kabul Kriteri:** Kullanıcı uygulama içinde soru çözebilmeli, cevap verebilmeli ve doğru cevap anında gösterilebilmelidir.

### Sonraki Fazlar — Faz 2
- **Kapsam:** Çoklu soru tipleri (doğru/yanlış, sayısal giriş), detaylı istatistikler ve grafikler, konu bazlı başarı takibi.
- **Somut Teslim Çıktısı:** İstatistik ekranı, konu bazlı başarı oranları, tekrar işaretlenen sorular listesi.
- **Kabul Kriteri:** Çözülen testlerin ardından doğru/yanlış oranlarının grafiksel olarak raporlanabilmesi.

### İleri Seviye — Faz 3
- **Kapsam:** Uzak API ile bulut senkronizasyonu, yeni soru paketleri indirme, kullanıcı hesap yönetimi.
- **Somut Teslim Çıktısı:** Bulut senkronizasyon modülü ve çoklu sınav kategorisi desteği.
- **Kabul Kriteri:** Çevrimiçi soru güncelleme ve veri yedekleme.

### Test ve Doğrulama Yaklaşımı
- **Birim Testleri (Unit Tests):** Puanlama mantığı, cevap doğrulama ve süre hesaplama fonksiyonları için JUnit + MockK.
- **UI Testleri:** Jetpack Compose UI testleri ile soru akışı ve navigasyon testleri.

---

## 4. Rakip Uygulamalar ve Benzer Projeler

### README Bağlamı ve Sınıflandırma
- README dosyasında spesifik ticari rakip adı (örn. Kunduz, Morpa Kampüs, vb.) geçmemektedir; proje genel bir kişisel sınav hazırlık ve soru bankası konsepti olarak tanımlanmıştır.
- **Örtüşen Yönler:** Standart mobil test çözme uygulamaları ile aynı veri modellerine (`ExamCategory`, `Question`, `Attempt`) sahiptir.
- **Ayrışan Yönler:** Tamamen çevrimdışı çalışabilme odaklı olması ve kullanıcıya kendi soru bankasını yerel olarak yönetme esnekliği sunması hedeflenmektedir.

### Canlı Araştırma Durumu
- Canlı web araştırması yapılmamıştır; güncel pazar payı, fiyatlandırma veya rakip özellik karşılaştırması yapılmamıştır.

### İleride Doğrulanması Gereken Araştırma Soruları
1. Piyasadaki popüler sınav hazırlık uygulamalarının çevrimdışı performans ve veri boyutu optimizasyonları nasıl yapılıyor?
2. Soru telif hakları ve lisanslama süreçleri açık kaynaklı bir soru bankası için nasıl yönetilebilir?

---

## 5. Eksik Noktalar ve Potansiyel Sorunlar

| Risk / Eksiklik | Kategori | Olasılık / Etki | Azaltma Önerisi | Doğrulama İhtiyacı |
| :--- | :--- | :--- | :--- | :--- |
| **Telif ve İçerik Hakları** | Lisans / Telif | Yüksek / Yüksek | Kullanıcıların kendi sorularını ekleyebileceği yapı veya açık lisanslı soru havuzları kullanılmalı. | Hukuki ve içerik kaynağı doğrulaması |
| **Büyük Soru Havuzu Performansı** | Teknik / Veri | Orta / Orta | Room veritabanında uygun indeksleme ve sayfalama (`Paging 3`) uygulanmalı. | Performans ve yük testleri |
| **Oturum Sürekliliği (State Preservation)** | UX / Teknik | Orta / Yüksek | Sınav esnasında ViewModel ve SavedStateHandle ile state yönetimi yapılmalı. | UI ve kesinti testleri |
| **Uzak API / Senkronizasyon Maliyeti** | Maliyet / Operasyon | Düşük / Orta | İlk aşamada bulut API ertelenmeli, tamamen yerel çalışmaya odaklanılmalı. | Mimari karar doğrulaması |

---

## 6. Geliştirmeye Hazır mı? (Hazırlık Skoru)

- **Karar:** Kısmen Hazır
- **Hazırlık Skoru:** **65 / 100**
- **Puan Ölçütleri:**
  - *Kapsam ve Hedef Netliği:* 20/25 (Amacı ve veri modeli taslağı net, ancak hedef sınav grubu geniş tutulmuş).
  - *Teknik Netlik:* 20/25 (Compose, Room, Kotlin mimarisi tanımlı, ancak detaylı akış şemaları eksik).
  - *Veri ve Bağımlılıklar:* 15/25 (Soru içeriği ve telif riskleri netleştirilmeli, başlangıç verisi (seed data) planı henüz yok).
  - *Uygulanabilirlik:* 10/25 (Android tarafında MVP prototipi için hemen kodlamaya başlanabilir).

### Kararın Gerekçesi
Projenin konsepti, veri modeli taslağı ve teknoloji yığını (Android/Compose/Room) net bir şekilde tanımlanmıştır. Ancak hedef sınav grubunun çok geniş tutulmuş olması ve soru içeriklerinin temini/telif hususlarının henüz çözülmemiş olması nedeniyle "Kısmen Hazır" durumdadır.

### En Küçük Anlamlı Sonraki Adım
1. Hedef sınav grubunun tek bir kategoriye (örneğin sadece LGS veya YKS Temel Matematik) daraltılması.
2. Room veritabanı şemasının (`Entity` ve `Dao` sınıfları) Kotlin ile taslak olarak yazılması.
3. Örnek 10 soruluk sentetik bir JSON fixture dosyası ile ilk birim testlerinin kurulması.
