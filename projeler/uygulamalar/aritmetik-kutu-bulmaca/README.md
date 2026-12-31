# Aritmetik Kutu Bulmacası

- **Tür:** Matematik / mantık oyunu
- **Durum:** Oynanış kuralları tanımlanmış konsept; ürünleştirme taslağı

## Temel Oynanış

Oyuncu, toplama, çıkarma, çarpma ve bölme işlemlerini kullanarak kutucuklara hedef sayıları yerleştirir. Her doğru cevap puan kazandırır; yanlış cevap puan düşürür ve aynı kutuya tekrar cevap verme hakkı kurala göre kilitlenir.

## Kritik Girdi Kuralı

Çift haneli sayısal cevaplarda ilk hanenin girilmesi, cevabın erken değerlendirilmesine veya kutunun yanlış sayılmasına neden olmamalıdır. Cevap; Enter, onay düğmesi veya tanımlı giriş tamamlanma koşuluyla değerlendirilmelidir. Tek haneli/çift haneli cevaplar için açık giriş durum makinesi gerekir.

## Mekanikler

- İşlem türü ve zorluk seviyesine göre üretilen hedef kutular.
- Doğru cevapta puan artışı.
- Yanlış cevapta puan düşüşü ve tekrar deneme kuralı.
- Yanlış cevap verilen kutunun kilitlenmesi (kural tercihi olarak ayarlanabilir).
- Oyun süresi, seri doğru cevap ve skor özeti.
- Erişilebilir sayısal tuş takımı ve klavye girişi.

## Durum Makinesi

`EMPTY → EDITING → SUBMITTED → CORRECT/INCORRECT → LOCKED/RETRY`

Cevap `EDITING` durumundayken her tuş girişi biriktirilir; değerlendirme yalnızca `SUBMITTED` geçişinde yapılır. Böylece çift haneli sayılar ilk hanede erken yanlış sayılmaz.

## Doğrulama

- 2 haneli cevapların ilk hanesinde değerlendirme yapılmaması.
- Boş girişin cevap sayılmaması.
- Yanlış cevaptan sonra kilit kuralının tutarlı çalışması.
- Puanın negatif sınırı ve seri bonuslarının test edilmesi.
- Aynı sorunun tekrar üretilmesi ve cevap anahtarı tutarlılığı.

## İlgili tarihsel kaynak — Dört İşlem Bulmaca Oyunu

2025-03-13 tarihli iki mesajlık “Dört İşlem Bulmaca Oyunu” konuşma kaydı [`sources/`](./sources/) altında; tarihsel kaynak indeksi [`sources/ARCHIVE_README.md`](./sources/ARCHIVE_README.md) dosyasında korunur. Her iki fikir dört işlem etrafında olsa da kaynaklar ayrı sohbetlere aittir; arşivdeki puan/kademe istekleri mevcut Aritmetik Kutu'nun doğrulanmış gereksinimlerine otomatik olarak eklenmemiştir.
