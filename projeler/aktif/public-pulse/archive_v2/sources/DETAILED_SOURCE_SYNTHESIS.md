# Celebrity Score / Public Pulse — Ayrıntılı Kaynak Sentezi

## Doğrudan kaynak kapsamı
- **3 sohbet:** 2 Gemini + 1 ChatGPT.
- 11.10.2026 — Gemini — 2026-10-11_skor-kullanici-sosyal.md: ünlülerin sevilirlik/popülerlik algısını ölçme fikri.
- 17.10.2026 — Gemini — 2026-10-17_main-public-pulse.md: PublicPulse uygulamasına ilişkin kodlama tavsiyesini uygulanabilir görevlere dönüştürme ve ürün/arayüz konuşmaları. Aynı transkriptte CineTrack konuları da bulunur; bunlar ayrı ürün bağlamı olarak işaretlenmiştir.
- 11.10.2026 — ChatGPT — **Skorlama Tavsiyeleri**, conversation ID 6acbbb95-9b38-83eb-96d1-5cc33cb14d2e: 8 mesaj düğümü (2 kullanıcı, 6 asistan), conversations-001.json içinde doğrulandı.

## Kullanıcı tarafından belirtilen ürün yönü
Black Mirror'ın *Nosedive* bölümünden esinlenen; ilk aşamada Türkiye'deki ünlüleri (oyuncu, şarkıcı, sporcu, fenomen) ele alan, ileride Public Pulse ile daha geniş gündem/topluluk özelliklerine açılabilecek sosyal eğlence platformu. Temel ilke, tek bir “insan değeri” puanı üretmek yerine kamu algısının farklı boyutlarını ve ölçüm belirsizliğini şeffaf göstermektir.

Kullanıcının sunduğu taslakta:
- Sevilirlik %30, popülerlik %25, saygınlık %20, gündem etkisi %20 ağırlıkları;
- Tartışmalılık/kutuplaşma için ayrı gösterge ve ceza tartışması; Momentum için trend göstergesi;
- kategori bazlı normalizasyon, 1–5 yıldız oylama ve tanıma düzeyi sorusu;
- sosyal medya büyüme/etkileşim, Google Trends, Wikipedia, haber, müzik/video ve gişe verileri gibi kaynak adayları;
- Bayesçi ortalama/Wilson, zaman ağırlığı/decay, güven düzeyi, manipülasyon önlemleri;
- itiraz/düzeltme, KVKK ve kişilik hakları gibi etik/hukuki ilkeler bulunur.
Bunlar kullanıcı taslağındaki hedef ve adaylardır; uygulanmış özellik veya doğrulanmış veri bağlantısı değildir.

## Asistan yanıtlarından ayrıştırılan öneriler
ChatGPT, ilk ağırlıkların toplamının %95 olmasını ve kutuplaşmanın bağımsız gösterge olarak tanımlanırken bileşik skordan ceza olarak çıkarılmasını tutarsızlık olarak işaretledi. MVP'de genel bileşik puan yerine sevilirlik, popülerlik ve kutuplaşmayı ayrı göstermeyi; zaman pencerelerinin çakışmasını önlemeyi önerdi. Kullanıcının bu önerileri kabul ettiği veya nihai formül olarak seçtiği kaynakta doğrulanmıyor.

## Ayrı tutulması gereken ürünler
- **Telefon Karşılaştırma:** 10.08.2026 tarihli Gemini sohbeti ayrı Uygulama/telefon-karsilastirma-uygulamasi projesine aittir; Celebrity Score kaynağı değildir.
- **CineTrack / Cinethos:** 17.10.2026 Gemini transkriptinde PublicPulse ile aynı dosyada görünen film-dizi takip, katalog, proxy ve öneri konuları ayrı ürün bağlamıdır. Aynı transkriptte bulunmaları ürünlerin birleştiğini kanıtlamaz.

## Açık kararlar ve doğrulama sınırı
Nihai skor formülü, MVP boyutları, veri sağlayıcılarının erişim/lisans koşulları, moderasyon/itiraz operasyonu, kullanıcı ağırlığı ve lansman kararı kesinleşmemiştir. Sohbette raporlanan kod gözlemleri güncel kod/build/test kanıtı sayılmaz. Ham Gemini/ChatGPT transkriptleri GitHub'a kopyalanmamıştır; bu belge kaynak sentezidir.
