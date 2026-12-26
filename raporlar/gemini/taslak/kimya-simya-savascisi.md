# Kimya / Simya Savaşçısı Değerlendirme Raporu

- **İnceleme Tarihi:** 16 Aralık 2026
- **Proje Adı:** Kimya / Simya Savaşçısı (`kimya-simya-savascisi`)
- **Kaynak README Yolu:** `projeler/taslak/kimya-simya-savascisi/README.md`
- **Önceki Baz Commit:** Bulunmuyor (İlk baz çizgisi incelemesi)
- **İnceleme Diff Kapsamı:** Yok (`.gemini-context/project-changes.patch` bulunmuyor / ilk baz çizgisi)
- **Bağlam Sınırı:** Yalnızca belirtilen README dosyası ile sınırlıdır; kod tabanı, çalışan uygulama, test veya harici kaynak doğrulaması bulunmamaktadır.

## Önceki İncelemeden Devralınan Durum
Önceki bir Gemini raporu veya durum kaydı mevcut değildir (`raporlar/gemini/taslak/kimya-simya-savascisi.md` ve ilgili state dosyaları ilk kez oluşturulmaktadır). Bu rapor, projenin mevcut README tabanlı ilk baz çizgisi incelemesidir.

## 1. Teknik Mimari
- **Belgelenen Mevcut Mimari:** README düzeyinde henüz somut bir teknik mimari veya kod tabanı tanımlanmamıştır; proje saf konsept/fikir aşamasındadır ("Henüz değerlendirilmedi — AI incelemesi bekliyor"). Temel konsept olarak fiziksel ve kimyasal özelliklerin birleştirilmesi üzerine kuruludur.
- **Önerilen Bileşenler ve Sorumlulukları:**
  - *Oyun Çekirdeği (Game Engine / State Manager):* Taktiksel savaş döngüsünü, sıra tabanlı veya gerçek zamanlı akışı ve oyun durumunu yönetir.
  - *Element ve Füzyon Veritabanı (Element & Fusion Registry):* Kimyasal elementler, bileşik formülleri, tepkime kuralları ve karşı-element avantaj matrisini tutar.
  - *Savaş ve Tepkime Hesaplama Motoru (Combat & Reaction Calculator):* Füzyon mekanikleri sonucunda ortaya çıkan yeteneklerin hasar, buff/debuff ve durum etkilerini (örn. yanma, zehirlenme, donma) hesaplar.
  - *Arayüz / UI Modülü:* Oyuncunun elementleri seçtiği, birleştirdiği ve savaş alanını takip ettiği görsel katman.
- **Veri Akışı ve Varlıklar:** Oyuncu girdisi -> Füzyon mekanizması sorgusu -> Tepkime doğrulama -> Hasar/etki hesaplama -> UI güncellemesi. Temel varlıklar: `Element`, `Bileşik`, `Tepkime Reçetesi`, `Birim/Karakter`, `Durum Etkisi`.
- **Riskler:** Karmaşık füzyon kombinasyonlarının performans maliyeti (ölçeklenebilirlik), istemci tarafı hilelere karşı veri doğrulama (güvenlik) ve oyun dengeleme zorlukları (güvenilirlik).
- **Etiketleme:** Önerilen bileşenler yapay zeka tarafından taslak seviyesinde kurgulanmıştır; belgelenen tek gerçek README'deki elementel füzyon konseptidir.

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar
- **Oyun Motoru / Çatısı:** Godot Engine (C# / GDScript) veya Unity (C#) ya da web tabanlı Phaser.js / Three.js. Amaç: 2D/3D taktiksel savaş ve efekt yönetimi. Alternatif: Saf TypeScript/Vanilla JS (hafif web MVP için). Lisans: Açık kaynak (Godot/Phaser) veya ticari lisans modelleri (Unity). Entegrasyon riski: Düşük-Orta.
- **Veri Yönetimi / Reçete Saklama:** JSON tabanlı element ve füzyon veri yapıları. Alternatif: SQLite (yerel oyunlar için) veya statik konfigürasyon dosyaları. Maliyet/kota etkisi: Yok.
- **Gereksiz Teknoloji Şişirmesinden Kaçınma:** İlk aşamada (MVP) karmaşık yapay zeka sunucuları veya ağır veritabanları yerine, statik JSON veri yapıları ve hafif bir oyun motoru (Godot veya Phaser) tercih edilmelidir. Güncel sürüm ve fiyatlandırmalar doğrulanmamıştır.

## 3. Özellik Listesi ve Geliştirme Yol Haritası
- **MVP (Minimum Viable Product):**
  - Temel element envanteri (örn. Hidrojen, Oksijen, Karbon, vb.)
  - Temel ikili füzyon mekaniği (örn. Su, Karbondioksit oluşturma)
  - Basit sıra tabanlı savaş döngüsü ve temel karşı-element avantajları.
  - *Kabul Kriteri:* Oyuncu en az 5 farklı temel elementten 3 temel bileşik üretebilmeli ve rakibe karşı element zayıflığıyla avantaj sağlayabilmelidir.
- **Sonraki Fazlar (Faz 2):**
  - Gelişmiş çoklu füzyon tepkimeleri (katalizörler, yan etkiler, sıcaklık/basınç faktörleri).
  - Özel yetenek ağaçları, karakter sınıfları ve görsel efektler.
- **İleri Seviye (Faz 3):**
  - Gerçek zamanlı taktik modu, çok oyunculu (PvP) maç yapısı ve dinamik laboratuvar ortamları.
- **Teknik Ön Koşullar ve Doğrulama:** Veri şeması tasarımı, füzyon hesaplama mantığı için birim testleri.

## 4. Rakip Uygulamalar ve Benzer Projeler
- **Referanslar / Benzer Konseptler:** Little Alchemy, Doodle God gibi simya/birleştirme oyunları ile taktiksel sıra tabanlı savaş oyunları (örn. element temelli RPG'ler - Divinity: Original Sin tarzı element kombinasyonları).
- **Örtüşen ve Ayrışan Yönler:** Little Alchemy yalnızca nesne birleştirmeye odaklanırken, bu proje taktiksel savaş ve kimyasal tepkime/karşı-element stratejisiyle birleştirmeyi hedefliyor. Doğrulanmamış üstünlük iddiası kurulmamıştır.
- **Canlı Araştırma Durumu:** Canlı web araştırması yapılmadığı için güncel pazar payı veya rakip fiyatlandırmaları doğrulanmamıştır; güncel rekabet/pazar sonucu çıkarılmamıştır.
- **İleride Doğrulanması Gereken Araştırma Soruları:** Oyuncuların kimya bilgilerini eğlenceli bulup bulmayacağı, karmaşık kimyasal formüllerin oyun akışını yavaşlatıp yavaşlatmayacağı.

## 5. Eksik Noktalar ve Potansiyel Sorunlar
- **Teknik ve Dengeleme Riskleri:** Karmaşık kimyasal tepkimelerin oyun dengesi (game balance) üzerindeki etkisi. (Olasılık: Yüksek, Etki: Yüksek | Azaltma: Oyun içi kimya kurallarının gerçekçilik ile oynanabilirlik arasında dengelenmesi | Doğrulama: Oyun testleri).
- **UX / Kullanıcı Deneyimi:** Kimya bilmeyen oyuncular için karmaşık gelebilecek arayüzler. (Olasılık: Orta, Etki: Yüksek | Azaltma: Sezgisel ipuçları ve rehberli eğitim modu | Doğrulama: Kullanıcı testleri).
- **Veri Kalitesi ve Bilimsel Doğruluk:** Kimyasal formüllerin hatalı veya yanıltıcı olması. (Olasılık: Orta, Etki: Orta | Azaltma: Eğitim amaçlı doğruluk notları eklenmesi | Doğrulama: Uzman incelemesi).
- **Bilinmeyenler:** Hedef platform (Mobil, PC, Web) ve monetizasyon modeli henüz belirtilmemiştir.
- **Not:** README dışından doğrulanamayan hususlar kesin eksiklik olarak değil, potansiyel risk alanı olarak ele alınmıştır.

## 6. Geliştirmeye Hazır mı? (Hazırlık Skoru)
- **Karar:** Ön Araştırma Gerekli
- **Hazırlık Skoru:** **35 / 100**
- **Puanın Ölçütleri:**
  - *Kapsam (40/100):* Konsept var ancak detaylı oyun tasarımı dokümanı (GDD) eksik.
  - *Teknik Netlik (30/100):* Mimari, motor ve teknoloji yığını henüz seçilmemiş.
  - *Veri / Bağımlılıklar (30/100):* Element ve füzyon kuralları henüz tanımlanmamış.
  - *Uygulanabilirlik (40/100):* MVP sınırları ve kabul kriterleri netleştirilmeli.
- **Kararın Nedeni:** Proje şu an saf taslak (idea) aşamasındadır. Kod tabanı veya somut GDD bulunmamaktadır.
- **En Küçük Anlamlı Sonraki Adım:** Temel element listesini, ilk 10-15 füzyon reçetesini ve hedef platformu tanımlayan bir Oyun Tasarım Dokümanı (GDD) taslağının hazırlanması.
- **Beklenen Çıktı:** GDD taslağı ve temel veri şeması.
- **Tamamlanma Ölçütü:** Temel kuralların ve MVP kapsamının dokümante edilmesi.
