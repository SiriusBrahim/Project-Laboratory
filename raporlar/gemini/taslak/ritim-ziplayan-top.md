# Ritim-Zıplayan Top Müzik Üreticisi — Gemini Taslak Proje İnceleme Raporu

- **İnceleme Tarihi:** 22 Aralık 2026
- **Proje Adı:** Ritim-Zıplayan Top Müzik Üreticisi (`ritim-ziplayan-top`)
- **Kaynak README Yolu:** `projeler/taslak/ritim-ziplayan-top/README.md`
- **Önceki Baz Commit:** Yok (İlk Baz Çizgisi İncelemesi)
- **İncelenen Diff Kapsamı:** `.gemini-context/project-changes.patch` (Commit farkı bulunmamaktadır; saf README bazlı ilk inceleme.)
- **Bağlam Sınırı:** Tam README okundu; kod tabanı henüz mevcut değil (taslak aşamasında).

## Önceki İncelemeden Devralınan Durum
Bu proje için daha önceden üretilmiş bir Gemini raporu veya durum kaydı bulunmamaktadır. Bu rapor, projenin ilk baz çizgisi (baseline) değerlendirmesidir.

## 1. Teknik Mimari
- **Belgelenen Mevcut Mimari:** README'ye göre proje, özelleştirilebilir dinamik engellere çarpan fiziksel toplarla prosedürel müzik ve ritim üreten, fizik tabanlı interaktif bir ses oyuncağı olarak tanımlanmaktadır. Çarpışma ızgaraları üzerinde perde (pitch), tempo ve ritim haritalaması temel alınmaktadır. Şu an için çalışan kaynak kod bulunmamaktadır; mimari tamamen kavramsal taslak aşamasındadır.
- **Önerilen Bileşenler ve Sorumluluklar:**
  1. *Fizik Motoru (Physics Engine):* Topların hareketi, yerçekimi, elastikiyet ve çarpışma algoritmalarını (örn. Matter.js, Box2D veya p5.play) yönetmek.
  2. *Ses ve Sentez Motoru (Audio/Synthesis Engine):* Çarpışma olaylarını tetikleyerek MIDI veya Web Audio API tabanlı ses, nota ve ritim üretmek (örn. Tone.js).
  3. *Görsel Arayüz ve Izgara Yöneticisi (Grid & UI Manager):* Çarpışma ızgaralarının çizilmesi, engellerin konumlandırılması ve kullanıcı etkileşimlerinin (tıklama/sürükleme) yönetilmesi.
  4. *Prosedürel Müzik Mantığı (Procedural Sequencer):* Çarpışma verilerini müzikal ölçeklere (pentatonik, majör/minör vb.) kuantalayarak uyumlu melodi akışı sağlamak.
- **Veri Akışı ve Varlıklar:** Kullanıcı ızgara üzerine engel yerleştirir -> Toplar fizik motoru simülasyonunda hareket eder -> Çarpışma anında olay (collision event) tetiklenir -> Çarpışma koordinatı ve hızı müzik motoruna iletilir -> Nota/ses üretilerek hoparlörden çalınır.
- **Riskler:** Ölçeklenebilirlik ve performans (tarayıcı tabanlı fizik motoru + ses sentezi senkronizasyonu), ses gecikmesi (latency), mobil cihazlarda dokunmatik performans.
- **Teknoloji Seçimleri:** Tarayıcı tabanlı MVP için HTML5 Canvas/SVG + JavaScript (Tone.js / Matter.js) hafif ve erişilebilirdir.

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar
- **Web Audio API & Tone.js:** Prosedürel ses sentezi, örnekleme (sampling) ve zamanlama (scheduling) için endüstri standardı web kütüphanesi. Alternatif: Web MIDI API. Lisans: MIT / Ücretsiz. Entegrasyon riski: Düşük-Orta (tarayıcı ses izin politikaları gerektirir).
- **Matter.js / Planck.js:** 2D rigid body fizik motoru. Top ve engel çarpışma algoritmaları için. Alternatif: p5.play. Lisans: MIT. Entegrasyon riski: Düşük.
- **Vite + React / TypeScript:** Arayüz bileşenleri ve durum yönetimi için. Alternatif: Saf Vanilla JS (hafiftir ancak karmaşık UI için React/TypeScript önerilir). Lisans: MIT. Entegrasyon riski: Çok düşük.
- *Not:* Güncel sürüm ve maliyetler açık kaynak ve ücretsiz kütüphaneler (MIT) temel alınarak değerlendirilmiştir; herhangi bir ücretli API veya kota maliyeti bulunmamaktadır.

## 3. Özellik Listesi ve Geliştirme Yol Haritası
- **MVP (Faz 1 - Temel Oynanış ve Ses):**
  - Teslim Çıktısı: 2D fizik alanında hareket eden top ve en az bir tip sabit engel; engele çarpınca basit nota sesi çıkması.
  - Kabul Kriteri: Top duvara/engele çarptığı anda gecikmesiz ses çalması ve konsolda çarpışma loglarının görülmesi.
- **Sonraki Fazlar (Faz 2 - Izgara, Perde ve Özelleştirme):**
  - Teslim Çıktısı: Çarpışma ızgarası, farklı engeller (zıplatıcı, hızlandırıcı, nota değiştirici) ve tempo ayarları.
  - Kabul Kriteri: Kullanıcının ızgaraya engel ekleyip çıkarabilmesi, farklı müzikal skalalar seçebilmesi.
- **İleri Seviye (Faz 3 - Kayıt, Paylaşım ve Gelişmiş Efektler):**
  - Teslim Çıktısı: Üretilen melodilerin MIDI/Audio olarak kaydedilmesi, preset paylaşımı, görsel efektler (partiküller).
- **En Küçük Anlamlı İlk Geliştirme Dilimi:** Matter.js tabanlı basit bir yerçekimi simülasyonu içinde hareket eden tek bir topun, sabit bir engele çarptığında Web Audio API ile nota çalması.

## 4. Rakip Uygulamalar ve Benzer Projeler
- **README Referansları:** README'de doğrudan belirli bir rakip adı geçmemektedir ("Fizik Tabanlı İnteraktif Ses Oyuncağı" genel kategorisindedir).
- **Benzer Pazar Örnekleri:** Incredibox, Tenori-on, MusiClock, Line Rider (ses modüllü türevleri).
- **Örtüşen ve Ayrışan Yönler:** Fizik tabanlı tesadüfi/prosedürel müzik üretimi sunması bakımından Incredibox ve deneysel ses oyuncaklarıyla benzerlik gösterir; ancak doğrudan top-engel fizik simülasyonuna dayalı olması özgündür.
- **Canlı Araştırma Durumu:** Canlı web araması yapılmamıştır; pazardaki güncel ticari uygulamaların fiyat veya lisans durumu doğrulanmamıştır.
- **İleride Doğrulanması Gereken Araştırma Soruları:** Benzer konseptli web oyunlarının kullanıcı etkileşim süreleri ve ses/fizik motoru optimizasyon yaklaşımları nelerdir?

## 5. Eksik Noktalar ve Potansiyel Sorunlar
- **Teknik ve UX Riskleri:**
  - *Ses Gecikmesi (Audio Latency):* Tarayıcılarda kullanıcı etkileşimi olmadan ses çalma kısıtlamaları (AudioContext autoplay politikası). (Olasılık: Yüksek, Etki: Yüksek | Azaltma: İlk kullanıcı etkileşimi/tıklama ile AudioContext başlatma).
  - *Fizik Çarpışma Hassasiyeti:* Yüksek hızlı toplarda çarpışmaların kaçırılması (tunneling effect). (Olasılık: Orta, Etki: Orta | Azaltma: Sabit zaman adımlı fizik döngüsü / sub-stepping).
- **Veri ve Lisans:** Telifsiz ses örnekleri (sample) kullanımı veya saf sentez (synthesizer oscillator) tercihi.
- **README Dışı Bilgiler:** Kod tabanı bulunmadığı için performans metrikleri ve somut mimari kararları doğrulanmamıştır.

## 6. Geliştirmeye Hazır mı? (Hazırlık Skoru)
- **Karar:** Ön Araştırma Gerekli
- **Hazırlık Skoru:** 45 / 100
- **Puanlama Ölçütleri:**
  - Kapsam Netliği: 60/100 (Konsept eğlenceli ve anlaşılır, ancak detaylı oyun mekaniği eksik)
  - Teknik Netlik: 40/100 (Fizik ve ses motoru seçimleri henüz koda dökülmedi)
  - Veri / Bağımlılıklar: 50/100 (Açık kaynak kütüphaneler uygun, ancak entegrasyon planı yok)
  - Uygulanabilirlik: 50/100 (Tarayıcılarda prototiplemeye son derece uygun)
- **Kararın Gerekçesi:** Proje henüz saf taslak aşamasındadır ve teknik mimari detayları netleştirilmemiştir.
- **En Küçük Anlamlı Sonraki Adım:** HTML5 Canvas üzerinde basit bir fizik motoru (Matter.js) ve Web Audio API entegrasyonunu içeren 50 satırlık bir Proof-of-Concept (PoC) prototip kodunun yazılması.
- **Beklenen Çıktı:** Çalıştırılabilir ilk interaktif ses-fizik prototipi ve teknik fizibilite onayı.
