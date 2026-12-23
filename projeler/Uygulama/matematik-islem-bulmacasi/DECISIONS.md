# Kararlar ve Gereksinimler

Bu belge, kullanıcı tarafından belirtilen gereksinimleri, asistan önerilerini ve açık kararları birbirinden ayırır.

## Kullanıcı tarafından belirlenmiş gereksinimler
| Alan | Gereksinim |
|---|---|
| Oyun türü | Kutucuk doldurma matematik bulmacası |
| İşlemler | Toplama, çıkarma, çarpma, bölme |
| Zorluk | Kolay, Orta, Zor |
| Doğru/yanlış puan | Kolay ±1; Orta ±2; Zor ±3 |
| Doğru durum | Yeşil kutucuk |
| Yanlış durum | Kırmızı kutucuk |
| Yanlış cevap geri bildirimi | Doğru cevap gösterilmeli |
| Cevap kilidi | Doğru veya yanlış cevaplanan kutucuk tekrar cevaplanamamalı |
| Çok haneli giriş | Giriş tamamlanmadan cevap kontrol edilmemeli |
| İlerleme | Acemi, Usta, Efsane; her kademede 10 alt seviye |
| Kademe eşikleri | Acemi 5, Usta 10, Efsane 25 doğru cevap / alt seviye |
| Geri bildirim | Doğru ve yanlış animasyonları |
| Yerleşim | Responsive; mobilde rahat kullanım |

## Önerilen teknik durum modeli
Kaynak raporda teknik öneri olarak yer alan durumlar:
- unanswered
- correct
- incorrect

Cevap kilidi yalnızca UI'da değil, oyun mantığı katmanında da uygulanmalıdır.

## Asistan önerileri
- Çok haneli giriş için Enter, onay butonu veya açıkça tanımlanmış başka bir tamamlama mekanizması.
- Puan ve ilerleme için örnek JavaScript veri yapıları.
- Geliştirme öncesinde kuralların, işlem üretiminin ve test senaryolarının netleştirilmesi.

Bu öneriler ayrıca kullanıcı onayı alınmadıkça kesin karar sayılmaz.

## Açık kararlar
- Nihai oyun/marka adı.
- Programlama dili, oyun motoru veya web teknolojisi.
- Izgara boyutları.
- İşlem üretim algoritması ve sayı aralıkları.
- Bölme işleminin tam/kalanlı olması; sıfıra bölme kontrolü.
- Negatif sonuçlara izin verilip verilmeyeceği.
- Tek haneli cevapların otomatik mi, onayla mı tamamlanacağı.
- Süreli/süresiz mod ve bitiş koşulu.
- Negatif toplam puan ve rekor sistemi.
- Başarı kademeleri arası geçiş ve sayaç davranışı.
- Başarı ilerlemesinin zorlukla ilişkisi.
- Veri saklama, çevrimdışı kullanım, ses efektleri, günlük görevler ve rozetler.
