# Sirius AI Haber Uygulaması — Mevcut Durum

## Kaynaklardan görülen durum

- Doğrudan ürün kapsamındaki sohbetler: **14 sohbet / 500 mesaj** (Gemini 10/334, ChatGPT 4/166).
- 06.04.2026 tarihli SIRIUSAI logo değerlendirmesi 1 sohbet / 6 mesajlık marka bağlamı adayıdır; doğrudan ürün kaynağı sayılmaz.
- Sohbetlerde raporlanan kodlama ve hata giderme adımları tarihsel kayıttır; güncel kod/build/canlı servis durumu bağımsız olarak doğrulanmış değildir.

## Öne çıkan kullanıcı talepleri

- Türkiye haber akışını RSS üzerinden toplama ve haber kaynaklarını yönetme.
- Supabase tabanlı veri katmanı, migration, haber işleme ve benzer haberleri cluster mantığıyla gruplama.
- Android uygulamasında AI haber analizi sunumu.
- Google Play üzerinden uygulamaya maddi destek/ödeme modeli araştırması.
- Reklamlı müzik ve AI sesli haber akışı için dinamik içerik planı.

## 28.05.2026 — Radyo özelliği planı (planlama aşaması)

ChatGPT sohbeti `6a18d43b-f050-83eb-aaf4-e8920bdd7357` — 1 kullanıcı mesajı, 8 asistan mesajı (9 mesaj kaydı / 10 mapping düğümü).

Kullanıcı, uygulamaya radyo özelliği eklemek için dört aşamalı bir iş planını geliştirmeyi istedi. Talep açıkça **plan hazırlama** aşamasındadır; kod yazma veya özelliği uygulama talimatı değildir.

Kullanıcının başlangıç planı:
1. Veri modeli, ses depolama ve playlist endpoint'i.
2. Uygulama içi oynatıcı, URL tabanlı sıralı/karışık oynatma ve arka planda çalma.
3. Reklam araya ekleme, reklam dinlenme analitiği ve içerik yönetim paneli.
4. AI TTS haber bülteni, çok kullanıcılı performans testi ve deployment.

## Açık / doğrulanmamış noktalar

- Radyo özelliğinin mevcut uygulama koduna eklendiği doğrulanmamıştır.
- Gerçek zamanlı eşzamanlı radyo ile cihazda playlist oynatan dinamik ses akışı arasında kullanıcı kararı kaydı yoktur.
- Depolama sağlayıcısı, playlist API sözleşmesi, ses motoru, reklam kuralları ve TTS sağlayıcısı kesinleştirilmemiştir.
- Telif, reklam mevzuatı, yayın lisansı, KVKK ve operasyon maliyetleri için hukuki/iş kararı kaydı bulunmamaktadır.
- Test, deployment veya canlı dinleyici kanıtı bu sohbet kaydında yoktur.

## Kaynak ve kanıt sınırı

Sohbetlerdeki teknik plan ve asistan tavsiyeleri mevcut ürün mimarisine uygulanmış özellikler olarak değerlendirilmemelidir. Özellikle önerilen teknoloji/servisler, kullanıcı tarafından ayrıca seçilmedikçe karar değildir.
