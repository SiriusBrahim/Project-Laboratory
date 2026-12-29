# Sirius AI Haber — Ayrıntılı Kaynak Sentezi

## Kaynak kapsamı

- Doğrudan ürün kaynakları: **14 sohbet / 500 mesaj**.
- Gemini: 10 sohbet / 334 mesaj.
- ChatGPT: 4 sohbet / 166 mesaj.
- 06.04.2026 SIRIUSAI logo değerlendirmesi 1 sohbet / 6 mesajdır; uygulamaya açık bağ kurulmadığı için marka bağlamı adayı olarak ayrıca tutulur.

## Ürünün ilk tanımı

16.04.2026 tarihli 191 mesajlık Gemini sohbetinde kullanıcı Türkiye haberlerini RSS ile toplama, haberleri sosyal medya benzeri kart akışında gösterme ve özetleme fikrini geliştirdi. İlk fikirde AI tabanlı dedektif/olay analizi modülü de bulunuyordu. Bu, başlangıç vizyonudur; daha sonraki sadeleştirme kararıyla aynı güncel kapsamda tutulmamalıdır.

17.04.2026 tarihli 13 mesajlık sohbet RSS kaynaklarını listeleme ve feedparser ile başlık/link/özet verisini çekme konularını ele alır.

## Kapsam sadeleştirme ve bulut mimarisi

21.04.2026 tarihli ana sohbet içinde kullanıcı, mobil uygulamayı yalnızca haber akışı gösteren sade bir uygulama haline getirmek, dedektif ve diğer ikincil özellikleri kaldırmak, fakat küme mantığını korumak istediğini açıkça belirtti.

Önce haberlerin yerel cihazda çalışması konuşuldu. Ardından her kurulumun ortak ücretsiz bulut veritabanını beslemesi ve aynı havuzdaki haberleri okuması fikri geliştirildi; kullanıcı bu planı onayladı. Kullanıcı ayrıca geçmiş haberleri görüntülemek için bulut arşivinin korunmasını istedi. Dolayısıyla ürün sınırı yalnızca tamamen çevrimdışı/yerel bir okuyucu değil; cihaz cache'i ile ortak bulut haber havuzunun birlikte çalıştığı yapıdır.

## Kümeleme ve veri işleme

Nisan sonu–Mayıs ortası kaynakları Supabase/PostgreSQL veri katmanı, RSS kaynaklarının toplanması, haberlerin normalize edilmesi, duplicate kontrolü ve story cluster üretimi üzerinde yoğunlaşır. Mayıs 9–13 sohbetlerinde semantic key, entity/title benzerliği, zaman etkisi, lock, batch, retry ve dead-letter queue gibi ayrıntılar tartışılır.

13.05.2026 tarihinde kullanıcı, kota tüketmemek için o aşamadaki kümeleme kodunun yapay zekâ API çağrısı kullanmamasını istedi. Bu karar, deterministic/kurallı benzerlik yaklaşımını o an için tercih ettiğini gösterir; gelecekteki tüm haber özeti veya AI alanları için genel ve kalıcı yasak olarak yorumlanmamalıdır.

## Android istemci ve ek ürün fikirleri

- 15–20.05 kaynakları Kotlin/Jetpack Compose Android istemcisi, Supabase/PostgREST, Room cache, DataStore, WorkManager ve haber detayındaki AI analiz kartı gibi alanları kullanıcı tarafından raporlanan uygulama mimarisi olarak tarif eder. Bunlar güncel build'in bağımsız doğrulaması değildir.
- Google Play üzerinden destek/ödeme yaklaşımı ile Instagram/Facebook gibi senkron sosyal hesaplara otomatik haber gönderme fikirleri araştırılmıştır.
- 28.05.2026 tarihli iki kaynak, radyo/müzik ve reklamlı yayın fikrini uygulamaya sonradan içerik ekleyerek, uygulama güncellemesine ihtiyaç duymadan yönetme yönünde planlar. Bu işlev tamamlanmış sayılmaz.

## Kaynak sınırı ve marka bağı

2026-04-06 tarihli ChatGPT logo değerlendirmesi genel SIRIUSAI kelime markalı bir logo tasarımını ele alır. Sohbet haber uygulamasının adını, amacını veya logonun kesin kullanıldığı ürünü belirtmez. Bu nedenle ortak marka bağlamı olarak listelenir; doğrudan haber uygulaması kararı veya onaylı logo kanıtı kabul edilmez.

## Kanıt sınırı

Ham sohbetler geçmiş geliştirme isteklerini, kod önerilerini ve kullanıcının o tarihteki test sonuçlarını belgeler. Bunlar güncel Supabase, Android build, Play Store yayını, canlı haber toplayıcı veya clustering davranışını otomatik olarak kanıtlamaz. Güncel durum için son kaynak kodu, veritabanı yapısı ve test/log kanıtları gerekir.
