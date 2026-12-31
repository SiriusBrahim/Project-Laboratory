# Telegram Kripto Piyasa İzleme Botu — Taslak Proje İnceleme Raporu

- **İnceleme Tarihi:** 28 Aralık 2026
- **Proje Adı:** Telegram Kripto Piyasa İzleme Botu (`telegram-kripto-izleme`)
- **Kaynak README Yolu:** `projeler/taslak/telegram-kripto-izleme/README.md`
- **Önceki Baz Commit:** Bulunmuyor (İlk baz çizgisi incelemesi)
- **İncelenen Diff Kapsamı:** Commit farkı bulunmuyor (`.gemini-context/project-changes.patch` baz çizgisi notu içeriyor)
- **Bağlam Sınırı:** Yalnızca README dosyası ve proje taslak tanımı ile sınırlıdır (50 KB bağlam sınırı aşılmadı).

## Önceki İncelemeden Devralınan Durum
Bu proje için daha önce oluşturulmuş bir Gemini raporu veya durum kaydı (`raporlar/gemini/state/telegram-kripto-izleme.json`) mevcut değildir. Bu rapor, projenin ilk baz çizgisi (baseline) incelemesidir.

## 1. Teknik Mimari
- **Belgelenen Mevcut Mimari:** README dosyasında belirtildiğine göre proje, 4 uzman ajanlı bir iş akışıyla otomatik kripto piyasa istihbaratı ve risk uyarıları sunan bir bot mimarisi olarak tasarlanmıştır. Gerçek kaynak kodu henüz yazılmamıştır (taslak aşamasında).
- **Önerilen Bileşenler ve Sorumluluklar:**
  1. *Scraper (Veri Toplama Ajanı):* Çeşitli borsalardan, Telegram kanallarından, sosyal medyadan ve on-chain kaynaklardan ham verileri toplamakla sorumludur.
  2. *Teknik Analist Ajanı:* Toplanan fiyat, hacim ve teknik göstergeleri (RSI, MACD, hareketli ortalamalar vb.) analiz ederek formasyonları ve trend değişimlerini tespit eder.
  3. *Duygu Motoru (Sentiment Ajanı):* Haber akışları, sosyal medya paylaşımları ve topluluk mesajlarındaki duygu analizini (pozitif/nötr/negatif) gerçekleştirir.
  4. *Sinyal Üreticisi:* Önceki üç ajandan gelen verileri sentetik olarak değerlendirerek kullanıcılara Telegram üzerinden otomatik risk uyarıları ve piyasa özetleri iletir.
- **Veri Akışı ve Entegrasyon Noktaları:** Harici borsa API'leri (CoinGecko, Binance vb.), Telegram Bot API, veritabanı (Redis/PostgreSQL) ve yapay zeka LLM servisleri (OpenAI/Gemini API) arasında asenkron bir veri akışı öngörülmektedir.
- **Riskler:** Çok ajanlı mimarilerde ajanlar arası senkronizasyon maliyeti, API rate limit aşırılıkları, hatalı veri (hallucination) riski ve gerçek zamanlı işlem gecikmeleri (latency).
- **Etiketleme:** Belgelenen tüm mimari unsurlar şu an için **öneri / tasarım taslağı** niteliğindedir; kod tabanı üzerinden doğrulanmamıştır.

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar
- **SDK ve Kütüphaneler:** 
  - *Python Telegram Bot (PTB) veya Aiogram:* Asenkron Telegram bot entegrasyonu için.
  - *CCXT:* Kripto para borsaları ile standartlaştırılmış iletişim ve veri çekme için.
  - *LangChain / LlamaIndex / CrewAI:* Çok ajanlı (multi-agent) iş akışı ve ajan orkestrasyonu için.
  - *FastAPI & Celery/Redis:* Arka plan görev kuyrukları ve olası webhook/yönetim paneli entegrasyonları için.
- **Lisans, Erişim ve Maliyet Riskleri:** Harici LLM API maliyetleri (token tüketimi), premium borsa API kotaları ve Telegram bot hız sınırlamaları (rate limits).
- **Sürüm ve Fiyat Doğrulaması:** Canlı web araştırması yapılmadığı için kütüphane sürümleri ve API fiyatlandırmaları tahmini/varsayımsaldır; uygulama geliştirme aşamasında güncel versiyonlar doğrulanmalıdır.
- **Erteleme Önerisi:** İlk MVP aşamasında 4 ayrı karmaşık ajan yerine tekil bir bot mantığı ve temel kural tabanlı/LLM hibrit analiz motoru ile başlanması, çok ajanlı orkestrasyonun sonraki fazlara ertelenmesi önerilir.

## 3. Özellik Listesi ve Geliştirme Yol Haritası
- **MVP (Minimum Viable Product) Fazı:**
  - Temel Telegram Bot arayüzü (/start, /status, /fiyat komutları).
  - Tekil bir API üzerinden temel kripto veri çekme ve özetleme.
  - Basit eşik tabanlı fiyat/hacim alarmı.
- **Sonraki Fazlar (Faz 2):**
  - Çok ajanlı yapıya geçiş (Scraper ve Teknik Analist ajanlarının devreye alınması).
  - Duygu analizi (Sentiment) modülünün eklenmesi.
- **İleri Seviye (Faz 3):**
  - Gelişmiş sinyal üreticisi, portföy takibi, otomasyon kuralları ve özelleştirilebilir kullanıcı uyarıları.
- **Test ve Doğrulama Yaklaşımı:** Birim testleri (pytest), mock API testleri ve bot etkileşim senaryoları.
- **En Küçük Anlamlı İlk Geliştirme Dilimi:** Telegram bot iskeletinin kurulması ve örnek bir kripto çifti için anlık fiyat sorgulama özelliğinin çalıştırılması.

## 4. Rakip Uygulamalar ve Benzer Projeler
- **Referanslar:** Telegram ekosistemindeki mevcut kripto fiyat botları (CoinGecko Bot, Price Alerts botları, özel alpha sinyal kanalları).
- **Örtüşen ve Ayrışan Yönler:** Standart botlar genellikle statik komutlara yanıt verir veya basit fiyat alarmları kurar. Bu projenin iddiası ise *çok ajanlı otomasyon* (veri toplama, teknik analiz, duygu motoru ve sinyal üretimi) ile daha akıllı ve sentetik özetler sunmaktır.
- **Doğrulama Durumu:** Canlı pazar araştırması yapılmadığı için rakip botların güncel yetenekleri ve ticari modelleri doğrulanmamıştır; pazar üstünlüğü iddiası taşınmaz.
- **İleride Doğrulanacak Araştırma Soruları:** Mevcut Telegram kripto botlarının API maliyetleri, kullanıcı retention oranları ve yapay zeka destekli sinyal botlarının başarı oranları nedir?

## 5. Eksik Noktalar ve Potansiyel Sorunlar
- **Teknik ve Mimari Riskler:** Çok ajanlı yapının karmaşıklığı, asenkron hata yönetimi.
- **Veri Kalitesi ve Güvenilirlik:** Yanlış/manipüle edilmiş sosyal medya verilerinin duygu motorunu yanıltması.
- **Güvenlik ve Gizlilik:** Kullanıcı API anahtarlarının veya hassas verilerin saklanması gerekiyorsa güvenli depolama (environment variables / encrypted vault) zorunluluğu.
- **Maliyet Riski:** Sık aralıklarla çalışan ajanların yüksek LLM API maliyeti yaratması.
- **Doğrulama İhtiyacı:** README dışındaki tüm teknik detaylar taslak aşamasında olduğundan kod tabanıyla doğrulanamamıştır.

## 6. Geliştirmeye Hazır mı? (Hazırlık Skoru)
- **Karar:** Ön Araştırma Gerekli
- **Hazırlık Skoru:** 35 / 100
- **Puan Ölçütleri:**
  - *Kapsam (5/10):* Fikir ve 4 ajanlı konsept tanımlı ancak detaylı isterler eksik.
  - *Teknik Netlik (3/10):* Kod veya teknik tasarım belgesi henüz yok.
  - *Veri ve Bağımlılıklar (4/10):* Kullanılacak API'ler ve kütüphaneler belirlenmemiş.
  - *Uygulanabilirlik (5/10):* Konsept uygulanabilir ancak mimari sadeleştirilmeli.
- **Kararın Gerekçesi:** Proje henüz saf taslak aşamasındadır. Kaynak kod bulunmamakta ve mimari detaylar belirsizdir. MVP kapsamı netleştirilmeden doğrudan geliştirmeye geçilmesi yüksek karmaşıklık riski taşır.
- **En Küçük Anlamlı Sonraki Adım:** Mimari gereksinimlerin ve kullanılacak API/kütüphane yığınının netleştirildiği kısa bir Teknik Tasarım Belgesi (TEKNIK_MIMARI.md) hazırlanması.
