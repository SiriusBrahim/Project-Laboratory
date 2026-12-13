# GEMINI.md — Ortak Proje Değerlendirme ve Güncelleme Kuralları

Bu depo, kullanıcının aktif ve taslak projelerini tek bir merkezde toplar ve hem Gemini (GitHub Actions / CLI) hem de ChatGPT tarafından okunup geliştirilir.

## Çalışma Kuralları
1. **Doğrudan `main` dalına yazma:** Tüm güncellemeleri ayrı bir dalda yap ve **Pull Request (PR)** olarak aç.
2. **Mevcut detayları koru:** Proje dosyalarındaki kullanıcı notlarını, geçmiş kararları veya teknik gereksinimleri silme; yeni bulguları ilgili bölümlere ekle veya tarih damgasıyla güncelle.
3. **Kanıt ve belirsizlik ayrımı:** Doğrulanmamış varsayımları kesin gerçek gibi yazma; açık soruları ve riskleri ayrı işaretle.

## Taslak Projeler İçin Standart Değerlendirme Çerçevesi
`projeler/taslak/` altındaki her proje incelenirken şu 6 başlık güncellenmelidir:
1. **Teknik Mimari:** Önerilen teknoloji yığını, veri modeli ve ölçeklenebilirlik değerlendirmesi.
2. **Yeni Teknolojiler ve Araçlar:** Güncel SDK'lar, açık kaynak kütüphaneler ve maliyet/kota avantajları.
3. **Özellik Listesi ve Yol Haritası:** MVP kapsamı, fazlara ayrılmış geliştirme adımları.
4. **Rakip Uygulamalar ve Benzer Projeler:** Pazardaki mevcut örnekler ve farklılaşma fırsatları.
5. **Eksik Noktalar ve Potansiyel Sorunlar:** Teknik borç, yasal/lisans riskleri, UX veya API darboğazları.
6. **Geliştirmeye Hazır mı? (Hazırlık Skoru):** `Hazır / Kısmen Hazır / Ön Araştırma Gerekli` durumu ve bir sonraki somut adım.
