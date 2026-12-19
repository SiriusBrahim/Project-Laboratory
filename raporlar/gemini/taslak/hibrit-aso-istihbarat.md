# Hibrit ASO & Uygulama Market İstihbarat Platformu — Gemini İnceleme Raporu

- **İnceleme Tarihi:** 16 Aralık 2026
- **Proje Adı:** Hibrit ASO & Uygulama Market İstihbarat Platformu (`hibrit-aso-istihbarat`)
- **Kaynak README Yolu:** `projeler/taslak/hibrit-aso-istihbarat/README.md`
- **Önceki Baz Commit:** `fa9f043` (Import Gemini projects and merge ChatGPT context)
- **İncelenen Diff Kapsamı:** İlk baz çizgisi incelemesi (commit farkı ve kod tabanı bulunmamaktadır; yalnızca README incelenmiştir).
- **Bağlam Sınırı:** 50 KB sınır dahilindedir, kesinti yaşanmamıştır.

## Önceki İncelemeden Devralınan Durum
Önceki Gemini raporu ve durum kaydı bulunmamaktadır; bu çalışma projenin ilk baz çizgisi (baseline) incelemesidir. Kod tabanı henüz oluşturulmamıştır (`Taslak` aşaması).

## 1. Teknik Mimari
- **Belgelenen Mevcut Mimari:** README seviyesinde henüz somut bir mimari diyagramı, servis tanımı veya teknoloji yığını belgelenmemiştir (*"Henüz değerlendirilmedi — AI incelemesi bekliyor"*).
- **Önerilen Bileşenler ve Sorumlulukları:**
  - *Veri Toplama (Scraper/Collector) Servisi:* Google Play Store arama sonuçları, uygulama metadata'ları, anahtar kelime sıralamaları ve kullanıcı yorumlarını periyodik olarak çeken modül.
  - *Veri Saklama ve Analitik Katmanı:* Ham verilerin depolandığı ilişkisel (örn. PostgreSQL) ve zaman serisi / arama odaklı (örn. Elasticsearch / ClickHouse) veri tabanları.
  - *ASO Analiz Motoru:* Anahtar kelime zorluğu, hacim trendleri, metadata optimizasyon skorları ve rakip performans karşılaştırmalarını hesaplayan iş mantığı katmanı.
  - *Duygu Analizi (NLP) Modülü:* Rakip kullanıcı yorumlarını işleyerek duygu skoru (pozitif, nötr, negatif) ve konu kategorizasyonu (örn. bug'lar, özellik talepleri) çıkaran AI/ML servisi.
  - *Arayüz / Dashboard (Web Frontend):* Kullanıcıların metrikleri, anahtar kelime sıralamalarını ve raporları görselleştirdiği web paneli.
- **Veri Akışı ve Entegrasyon Noktaları:** Harici App Store / Play Store API'leri veya scraping altyapısından ham veri alımı $\rightarrow$ ETL ve temizleme boru hattı $\rightarrow$ Analitik işleme ve NLP duygu analizi $\rightarrow$ Veri tabanı kalıcılığı $\rightarrow$ REST/GraphQL API üzerinden Frontend gösterimi.
- **Risk Değerlendirmesi:**
  - *Ölçeklenebilirlik (Orta):* Çok sayıda anahtar kelime ve uygulamanın takibi yüksek veri hacmi doğurur.
  - *Güvenilirlik (Yüksek):* Play Store bot engellemeleri (Rate limiting / CAPTCHA) veri toplama sürekliliğini tehdit edebilir.
  - *Güvenlik ve Gizlilik (Düşük/Orta):* Kullanıcı verisi yerine pazar verisi işlendiğinden hassas veri riski düşüktür; ancak API anahtarları ve kimlik bilgileri güvenle saklanmalıdır.

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar
- **Veri Toplama ve Scraping:** Python tabanlı `BeautifulSoup`, `Selenium` veya `google-play-scraper` kütüphaneleri / resmi API alternatifleri (varsa).
  - *Alternatif / Risk:* Web scraping yöntemleri platform değişikliklerinden çabuk etkilenir; resmi veya yarı resmi API entegrasyonları tercih edilmelidir.
- **Doğal Dil İşleme (NLP) / Duygu Analizi:** Hugging Face Transformers (`transformers` kütüphanesi) veya hafif Türkçe duygu analizi modelleri (örn. BERTurk tabanlı modeller).
  - *Maliyet/Kota Etkisi:* Yerel barındırma açık kaynak modellerde API maliyetini sıfırlar; ancak GPU kaynak maliyeti doğurur.
- **Backend ve API:** Python (`FastAPI` veya `Django`) veya Node.js (`Express` / `NestJS`).
  - *Gerekçe:* Hızlı geliştirme, zengin kütüphane ekosistemi ve veri bilimi araçlarıyla kolay entegrasyon (özellikle Python için).
- **Veri Görselleştirme / Frontend:** React / Next.js veya Vue.js, Tailwind CSS, grafik kütüphaneleri (Chart.js / Recharts / D3.js).
- **Not:** Güncel sürüm, fiyat ve kotalar canlı web araştırması yapılmadığı için doğrulanmamıştır; açık kaynaklı ve ücretsiz katmanlar (Free Tier) ile başlanması önerilir.

## 3. Özellik Listesi ve Geliştirme Yol Haritası
- **Faz 1: MVP (Minimum Viable Product)**
  - *Teslim Çıktısı:* Temel anahtar kelime sıralama takibi ve tekil uygulama metadata performans analizi.
  - *Kabul Kriteri:* Kullanıcı belirlediği anahtar kelimeler için hedef uygulamanın Google Play'deki sıralamasını günlük olarak görebilmeli.
  - *Test / Doğrulama:* Birkaç test uygulaması ve anahtar kelime ile manuel doğrulama senaryoları.
- **Faz 2: İleri Düzey ASO ve Rakip Analizi**
  - *Teslim Çıktısı:* Rakip uygulama kıyaslama modülü ve metadata optimizasyon önerileri.
  - *Kabul Kriteri:* Rakip uygulamaların başlık/açıklama değişikliklerinin sıralamaya etkisinin raporlanması.
- **Faz 3: AI Destekli Kullanıcı Yorumu Duygu Analizi**
  - *Teslim Çıktısı:* Rakip yorumlarının duygu analizi ve kategorize edilmesi (sorunlar, övgüler).
  - *Kabul Kriteri:* Yorumların olumlu/olumsuz olarak sınıflandırılması ve anahtar şikayet başlıklarının listelenmesi.
- **En Küçük Anlamlı İlk Geliştirme Dilimi:** Google Play arama sonuçlarından seçilen anahtar kelimelere göre sıralama çeken temel Python betiği.

## 4. Rakip Uygulamalar ve Benzer Projeler
- **README Bağlamı:** README dosyasında spesifik rakip adı (örn. App Radar, Sensor Tower, Data.ai vb.) doğrudan geçmemektedir; genel anlamda "Google Play Store metriklerini, ASO anahtar kelime trendlerini ve rakip yorumlarını analiz eden sistem" olarak tanımlanmıştır.
- **Sektörel Benzerler (Genel Pazar Bilgisi):** Sensor Tower, App Radar, Mobile Action gibi küresel pazar istihbarat araçları.
- **Ayrışan Yönler:** Bu projenin "hibrit" yapısı (ASO + rakip yorumu duygu analizi odaklı yerli/özelleştirilmiş alternatif) potansiyel bir niş alan sunabilir.
- **Doğrulanmamış İddialar:** Canlı pazar araştırması yapılmadığından rakiplerin güncel fiyatlandırma ve özellik setleri doğrulanmamıştır; üstünlük iddiası bulunmamaktadır.
- **İleride Doğrulanması Gereken Araştırma Soruları:**
  - Mevcut küresel araçlara kıyasla maliyet ve kullanım kolaylığı avantajı sağlanabilecek mi?
  - Google Play Store veri politikaları ve rate limit kısıtlamaları altında sürdürülebilir veri toplama maliyeti nedir?

## 5. Eksik Noktalar ve Potansiyel Sorunlar
- **Teknik ve Veri Kalitesi (Olasılık: Yüksek, Etki: Yüksek):** Play Store arama sonuçlarının coğrafi konuma (lokasyon) ve kişiselleştirmeye göre değişmesi veri tutarlılığını etkileyebilir.
  - *Azaltma Önerisi:* Sabit proxy ve standart lokasyon parametreleri ile veri toplama.
- **Yasal ve Politik Riskler (Olasılık: Orta, Etki: Yüksek):** Web scraping ve mağaza verilerinin ticari kullanımı Google hizmet şartlarına (ToS) aykırı olabilir.
  - *Azaltma Önerisi:* Resmi API'ler veya yasal veri sağlayıcıları araştırılmalı; bot tespiti önlemlerine karşı kibar tarama (rate limiting) uygulanmalıdır.
- **Operasyonel Maliyet (Olasılık: Orta, Etki: Orta):** Sürekli çalışan scraper altyapısı ve proxy maliyetleri bütçeyi zorlayabilir.
- **Bilinmeyenler:** Hedef kitle (mobil uygulama geliştiriciler, pazarlamacılar veya ajanslar) netleştirilmemiştir.

## 6. Geliştirmeye Hazır mı? (Hazırlık Skoru)
- **Karar:** Ön Araştırma Gerekli
- **Hazırlık Skoru:** 40 / 100
- **Puanın Ölçütleri:**
  - *Kapsam (60/100):* Temel fikir (ASO + yorum analizi) tanımlı ancak detaylı ürün özellikleri eksik.
  - *Teknik Netlik (30/100):* Mimari, teknoloji yığını ve veri toplama yöntemi henüz belgelenmemiş.
  - *Veri ve Bağımlılıklar (30/100):* Google Play veri erişim yöntemi ve yasal/teknik fizibilite belirsiz.
  - *Uygulanabilirlik (50/100):* MVP adımları mantıklı ancak ilk kod/tasarım aşamasına geçilmeden önce araştırma şart.
- **Kararın Nedeni:** Proje henüz saf taslak aşamasındadır; kod veya mimari tasarımı bulunmamaktadır. Veri toplama stratejisinin netleştirilmesi gerekir.
- **Kararı Değiştirecek Eksik Kanıtlar:** Veri toplama mimarisi kararı, örnek bir scraper prototipi veya API entegrasyon planı.
- **En Küçük Anlamlı Sonraki Adım:** Google Play Store anahtar kelime sıralamalarını manuel veya basit bir Python kütüphanesiyle (`google-play-scraper`) çekmeyi denemek ve fizibilite raporu oluşturmak.
- **Beklenen Çıktı:** Çalışır durumda ilk veri çekme prototipi ve kütüphane seçimi.
- **Tamamlanma Ölçütü:** Belirlenen 3 anahtar kelime ile Play Store arama sonuçlarının başarıyla loglanması.
