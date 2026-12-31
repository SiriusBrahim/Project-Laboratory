# Aritmetik Kutu Bulmaca — Gemini İnceleme Raporu

- **İnceleme Tarihi:** 20 December 2026
- **Proje Adı:** Aritmetik Kutu Bulmaca
- **Kaynak README Yolu:** `projeler/taslak/aritmetik-kutu-bulmaca/README.md`
- **Önceki Baz Commit:** Yok (İlk baz çizgisi / baseline incelemesi)
- **İncelenen Diff Kapsamı:** Bu çalıştırmada `.gemini-context/project-changes.patch` dosyasında bu projeye ait özel bir değişiklik bulunmamaktadır; doğrudan README.md baz alınarak ilk inceleme gerçekleştirilmiştir.
- **Bağlam Sınırı:** Yalnızca README.md belgelenen kuralları ve konsept notları incelenmiştir. Kaynak kod, test dosyaları veya altyapı kodları bu taslak kapsamına dahil değildir ve doğrulanmamıştır.
- **Önceki İncelemeden Devralınan Durum:** Bu proje için daha önce yapılmış bir Gemini inceleme raporu veya durum kaydı bulunmamaktadır. Bu rapor projenin ilk teknik ve mimari değerlendirme basamağıdır.

## 1. Teknik Mimari
- **Belgelenen Mevcut Mimari:** Proje şu an saf konsept ve oyun kuralı tanımlama aşamasındadır (`projeler/taslak/aritmetik-kutu-bulmaca/README.md`). Kod tabanı veya çalışan bir prototip henüz depoda mevcut değildir.
- **Önerilen Bileşenler ve Sorumlulukları:**
  - *Soru ve Bulmaca Üreteci (Puzzle Generator):* Zorluk seviyesi, aritmetik işlem türleri (+, -, *, /) ve hedef sayılara göre bulmaca grid yapısını ve cevap anahtarını üretir.
  - *Giriş ve Durum Makinesi Yöneticisi (Input & State Machine Manager):* `EMPTY → EDITING → SUBMITTED → CORRECT/INCORRECT → LOCKED/RETRY` akışını yönetir. Çift haneli sayılarda ilk hane girişinin erken değerlendirme yapmasını engeller (Enter, onay düğmesi veya giriş tamamlama tetikleyicisi bekler).
  - *Puanlama ve Seri Takip Modülü (Scoring & Streak Tracker):* Doğru cevaplarda puan artışı ve seri bonusu, yanlış cevaplarda puan düşüşü, negatif skor koruması ve kutu kilitleme/tekrar deneme kuralını uygular.
  - *Arayüz / Erişilebilirlik Katmanı (UI & Accessibility Layer):* Ekran içi sayısal tuş takımı ve fiziksel klavye girdisini destekleyen, mobil/web uyumlu grid yapısı sunar.
- **Veri Akışı ve Varlıklar:**
  - *Varlıklar:* `PuzzleSession`, `CellBox` (kutu durumu, hedef sayı, kullanıcı cevabı, kilit durumu), `ScoreState`, `AnswerKey`.
  - *Akış:* Kullanıcı hücre seçer → `EDITING` modunda tuş biriktirir → Onay/Enter ile `SUBMITTED` durumuna geçer → Doğruluk kontrolü yapılır (`CORRECT`/`INCORRECT`) → Puanlar güncellenir ve kutu `LOCKED` veya `RETRY` durumuna evrilir.
- **Riskler:**
  - *Ölçeklenebilirlik/Güvenilirlik:* Tarayıcı tabanlı istemci tarafında (Client-side) çalışan state yönetiminde race condition veya hızlı tuş basımlarında senkronizasyon hataları riski.
  - *Güvenlik/Gözlemlenebilirlik:* Taslak aşamasında kritik bir güvenlik veya sunucu tarafı veri sızıntısı riski bulunmamaktadır; ancak istemci tarafı mantık testlerinin otomasyona bağlanması gerekir.
- **Etiketleme:** Belgelenen tüm oynanış kuralları README doğrultusundadır; durum makinesi mimarisi ve bileşen önerileri AI önerisidir.

## 2. Yeni Teknolojiler ve Kullanılabilecek Araçlar
- **Teknoloji Kategorileri ve Değerlendirme:**
  - *İstemci Çatısı (Frontend Framework - React / Svelte / Vue):*
    - *Kullanım Amacı:* Reaktif grid arayüzü ve akıcı durum makinesi (State Machine) yönetimi.
    - *Alternatif:* Saf Vanilla JS (HTML5/CSS).
    - *Lisans / Maliyet:* Açık kaynak (MIT), maliyetsiz.
    - *Entegrasyon Riski:* Düşük.
  - *Durum Makinesi Kütüphanesi (XState veya hafif özel State Machine):*
    - *Kullanım Amacı:* `EMPTY → EDITING → SUBMITTED → CORRECT/INCORRECT → LOCKED/RETRY` geçişlerinin hatasız yönetilmesi.
    - *Alternatif:* Manuel `switch-case` tabanlı reaktif bayraklar.
    - *Lisans / Maliyet:* MIT, maliyetsiz.
    - *Entegrasyon Riski:* Orta (özel state machine yazmak daha sade tutulabilir).
  - *Birim Test Araçları (Vitest / Jest + Testing Library):*
    - *Kullanım Amacı:* Çift haneli sayı giriş kuralı ve durum makinesi geçişlerinin otomatik test edilmesi.
    - *Alternatif:* Manuel tarayıcı testi.
    - *Lisans / Maliyet:* MIT, maliyetsiz.
    - *Entegrasyon Riski:* Düşük.
- **Güncellik Notu:** Sürüm ve kütüphane fiyatları/kotaları (MIT lisanslı açık kaynak ekosistem) ücretsiz ve yerel geliştirme için uygundur; canlı web doğrulaması yapılmamıştır.
- **Yığın Şişirmesi Uyarısı:** İlk aşamada karmaşık sunucu backend bileşenlerine veya ağır UI kütüphanelerine gerek yoktur; saf web teknolojileri ile MVP hedeflenmelidir.

## 3. Özellik Listesi ve Geliştirme Yol Haritası
- **Önceliklendirme:**
  - *Faz 1 (MVP - Minimum Viable Product):*
    - Teslim Çıktısı: Temel aritmetik işlem grid üretimi, tek/çift haneli sayı girişleri için doğru `EDITING → SUBMITTED` durum makinesi mantığı ve temel puanlama.
    - Kabul Kriteri: 2 haneli cevaplarda ilk hanenin girilmesiyle erken değerlendirme yapılmaması; Enter/Onay ile sonuçlandırılması.
    - Test Yaklaşımı: Durum makinesi birim testleri.
  - *Faz 2 (Sonraki Fazlar):*
    - Teslim Çıktısı: Yanlış cevap kutusu kilitleme (`LOCKED`) veya tekrar deneme (`RETRY`) kuralları, seri bonusları ve süre sayacı.
    - Kabul Kriteri: Yanlış cevapta kutunun kilitlenmesi ve skorun kurala uygun düşmesi.
  - *Faz 3 (İleri Seviye):*
    - Teslim Çıktısı: Erişilebilir ekran klavyesi, zorluk seviyeleri, ses efektleri ve detaylı skor özeti ekranı.
- **En Küçük Anlamlı İlk Geliştirme Dilimi:** Tek bir toplama/çıkarma grid hücresi için `EDITING` tuş biriktirme ve Enter ile onaylama mekanizmasının prototiplenmesi.

## 4. Rakip Uygulamalar ve Benzer Projeler
- **README Referansları Sınıflandırması:** README belgesinde doğrudan harici bir rakip veya kütüphane adı anılmamıştır; konsept özgün bir matematik/mantık bulmacası olarak tanımlanmıştır.
- **Pazar ve Rekabet Durumu:** Canlı pazar araştırması yapılmadığı için benzer matematik bulmaca oyunları (Math Crossword, KenKen, Sudoku türevleri) ile genel niteliksel karşılaştırma yapılabilir; ancak doğrulanmış pazar üstünlüğü iddiası kurulmamıştır.
- **İleride Doğrulanacak Araştırma Soruları:**
  - Mobil tarayıcılarda sanal klavye etkileşimi kullanıcı deneyimini nasıl etkiliyor?
  - Kilitlenme kuralı oyuncu motivasyonunu (frustration vs. challenge dengesi) nasıl şekillendiriyor?

## 5. Eksik Noktalar ve Potansiyel Sorunlar
- **Risk Matrisi:**
  - *UX / Girdi Hatası (Çift Hane):* Olasılık: Yüksek, Etki: Yüksek. Azaltma: Kesin durum makinesi (`EDITING` aşamasında otomatik değerlendirmeyi kapatma). Doğrulama: Otomatik birim testleri.
  - *Puan Sınırı ve Negatif Skor:* Olasılık: Orta, Etki: Düşük. Azaltma: Puanın 0'ın altına düşmesini engelleyen taban kuralı. Doğrulama: Sınır değer testleri.
  - *Kod Tabanı Yokluğu:* Olasılık: Yüksek, Etki: Orta. Azaltma: Taslak aşamasından kodlama aşamasına geçiş planı hazırlanması. Doğrulama: Kod iskeletinin oluşturulması.
- **Bilinmeyenler ve Harici Bağımlılıklar:** Harici API bağımlılığı yoktur; tamamen istemci tarafında (Client-side) çalışacak şekilde tasarlanabilir.

## 6. Geliştirmeye Hazır mı? (Hazırlık Skoru)
- **Karar:** Kısmen Hazır
- **Hazırlık Skoru:** 75 / 100
  - *Kapsam (20/25):* Oyun kuralları ve kritik girdi kuralı net olarak tanımlanmış.
  - *Teknik Netlik (18/25):* Durum makinesi (`EDITING` -> `SUBMITTED`) detaylandırılmış ancak henüz kod iskeletine dökülmemiş.
  - *Veri / Bağımlılıklar (20/25):* Harici bağımlılık yok, tamamen saf web teknolojileriyle gerçekleştirilebilir.
  - *Uygulanabilirlik (17/25):* İlk anlamlı geliştirme dilimi (MVP) için yeterli konsept temeli mevcut.
- **Gerekçe:** Oynanış mekanikleri ve kritik çift haneli girdi kuralı çok net tanımlanmış olmakla birlikte, henüz çalışma kodu, bileşen hiyerarşisi veya test paketi mevcut değildir.
- **En Küçük Anlamlı Sonraki Adım:** HTML/JS veya React tabanlı basit bir grid ve durum makinesi iskeletinin (`projeler/aktif/aritmetik-kutu-bulmaca/` altına taşıma ve kodlama) başlatılması.
- **Beklenen Çıktı ve Tamamlanma Ölçütü:** Temel 2x2 aritmetik grid üzerinde çift hane testinin başarıyla geçen birim testleri ile gösterilmesi.
