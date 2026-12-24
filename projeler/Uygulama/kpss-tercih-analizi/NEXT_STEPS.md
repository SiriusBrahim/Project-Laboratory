# Sonraki Adımlar

1. Güncel XLSX/Google Sheets dosyasını açıp son sürümü, sayfa adlarını, sütunları ve formülleri doğrula. Sohbetlerde v2/v3 adları geçiyor; son sürüm yeniden teyit edilmeli.
2. Özel koşul filtresini test et: işaretlenen bir kodu içeren satır “karşılamıyorum” seçimiyle nihai listeden gerçekten çıkmalı. Hem pozitif hem negatif örneklerle dene.
3. Kaynak, mezuniyet sonuçları ve nihai liste arasında tercih kodu üzerinden satır sayısı/bütünlük kontrolü kur.
4. NİT hücrelerindeki kodları normalize et; tam eşleşme kullan ve kısmi eşleşmeleri engelle.
5. Geçmiş taban/tavan puanlarını kurum, pozisyon, il/ilçe ve yerleştirme dönemi bazında kaynak göstererek eşleştir.
6. Puanlama modelini yardımcı sütunlarda test et; yüzdeyi 0–100 aralığında tut. Farkın işaretine göre avantaj yönünü ve kontenjan etkisini açıkça modelle.
7. İl/ilçe katsayısını tahmin olarak etiketle. Nüfus tek başına tercih yoğunluğunun kanıtı değildir; MERKEZ, TÜM İLÇELER ve boş ilçe kayıtları için açık kurallar oluştur.
8. Güncel puan ve kişisel uygunluk koşullarıyla nihai listeyi yeniden üret.
