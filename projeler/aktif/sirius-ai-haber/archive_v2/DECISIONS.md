# Sirius AI Haber Uygulaması — Kararlar ve Karar Sınırları

## Kaynaklarda açıkça görülen kullanıcı hedefleri

- Türkiye haber akışını RSS kaynakları üzerinden toplamak.
- Haber toplama, işleme ve benzer haberleri gruplama altyapısını geliştirmek.
- Android uygulamasında AI haber analizi sunmak.
- Uygulamaya maddi destek/ödeme seçeneği ekleme yollarını araştırmak.
- Reklamlı müzik ve AI sesli haber bülteni içeren dinamik ses/radyo özelliğini değerlendirmek.

## 28.05.2026 — Radyo özelliği için kullanıcı tarafından verilen başlangıç planı

Kullanıcı, kod uygulaması istemediğini ve o aşamada yalnızca iş planı hazırladığını açıkça belirtti. Verdiği dört fazlı taslak:
1. Müzik/reklam/AI haber varlıkları için veri tablosu, Storage ve playlist endpoint'i.
2. Uygulama içi player, URL üzerinden sıralı/karışık çalma ve arka plan oynatma.
3. Reklam araya ekleme algoritması, dinlenme/tamamlama analitiği ve web tabanlı CMS.
4. AI TTS haber bülteni üretimi, streaming performans/stres testi ve canlıya çıkış.

Bu dört faz, kullanıcının geliştirilmesini istediği başlangıç planıdır; seçilmiş teknik mimari veya tamamlanmış uygulama kararı değildir.

## Asistan önerileri — kullanıcı tarafından onaylandığı doğrulanmamış

- Gerçek canlı radyo yerine ilk sürümde dinamik sesli akış (cihaz tarafında playlist oynatma) ile başlamak.
- Firebase/AWS yerine mevcut Supabase Storage/PostgreSQL/Edge Function altyapısını değerlendirmek.
- Android tarafında Media3 ExoPlayer ve MediaSessionService kullanmak.
- Yayın modelini, lisansları, RTÜK/KVKK ve müzik teliflerini kodlamadan önce incelemek.
- İlk taslağı dört haftadan sekiz fazlı/8–10 haftalık yol haritasına genişletmek.

Bunlar konuşmada verilmiş teknik/ürün tavsiyeleridir. Kullanıcı tarafından ayrıca onaylandıkları veya uygulandıkları kanıtlanmadığından kesin karar olarak işaretlenmez.

## Henüz kararlaştırılmayanlar

- Ürünün gerçek zamanlı radyo mı, dinamik sesli akış mı, kişiselleştirilmiş audio feed mi olacağı.
- Ses depolama sağlayıcısı, endpoint sözleşmesi ve playlist üretim kuralları.
- Android player/background service tasarımı.
- Reklam sıklığı, frekans sınırı, ölçüm ve raporlama tanımları.
- CMS yetkilendirmesi ve içerik yayınlama akışı.
- TTS sağlayıcısı, ses kimliği, haber seçimi ve bülten zamanlaması.
- Telif/lisans, yayın mevzuatı, KVKK, maliyet ve gelir modeli.
- Test kapsamı ve canlıya çıkış kabul kriterleri.
