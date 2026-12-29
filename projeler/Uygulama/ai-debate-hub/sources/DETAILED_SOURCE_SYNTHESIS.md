# AI Debate Hub — Ayrıntılı Kaynak Sentezi

## Kaynak kapsamı

- Gemini: **2 sohbet / 5 mesaj**.
- Ana sohbet: `2026-10-21_chatgpt-gemini-chrome.md` — 4 mesaj.
- Canvas kayıt sohbeti: `2026-10-21_debate-adli-gemini.md` — 1 mesaj.

## Kullanıcı tarafından tarif edilen ürün

Kullanıcı ChatGPT ve Gemini'yi API anahtarı gerektirmeden, kendi hesap oturumları üzerinden tek bir uygulamada kullanmak ister. İki AI bölünmüş ekranda görünür; birinin cevabı diğerine aktarılır ve iki AI kullanıcının başlattığı konu üzerinden karşılıklı cevap üretir.

İkinci kullanıcı mesajı, iki AI'ın birbirinin cevabını kullanıcı adına iletmesini talep eder. Üçüncü kullanıcı mesajı, otomatik aktarımın yanında manuel aktarım butonları ve kullanıcının araya girerek akışı yönetebilmesini açıkça ekler.

## Kaynak eşleştirmesi

21.10.2026 19:34:41 UTC zaman damgalı tek mesaj “AI Debate Hub adlı Gemini Canvas oluşturuldu” kaydı, aynı gün yaklaşık bir dakika önce devam eden ChatGPT/Gemini tartışma konsolu sohbetiyle ürün adı ve amaç bakımından eşleşir. Bu nedenle iki kaynak tek proje altında birleştirilmiştir.

## Asistanın teknik önerileri

Chrome Extension, tabs/scripting izinleri, content script, DOM alanlarına mesaj yazma ve cevapları otomatik alıp aktarma Gemini'nin önerileridir. Dışa aktarımda uzantının kaynak kodu, Canvas içeriği, test veya paketleme kanıtı bulunmaz.

## Açık noktalar ve riskler

- AI sitelerinin iframe/otomasyon kısıtlamaları ve DOM arayüzlerinin değişmesi.
- Çerez/oturum yönetiminin güvenliği ve kullanıcı verilerinin korunması.
- Otomatik aktarımın sonsuz döngüye girmemesi için azami tur ve durdurma kuralları.
- Kullanıcı araya girdiğinde mevcut turun nasıl bölüneceği.
- Mesaj aktarılmadan önce düzenleme ve denetleme.
- Çalışan Canvas/prototipin gerçek kapsamı.

## Kaynak sınırı

Canvas oluşturma kaydı, Canvas içeriğinin dışa aktarımda bulunduğu anlamına gelmez. Bu sentez 2 sohbet / 5 mesajı kapsar ve uygulama başarıyla tamamlandı iddiasında bulunmaz.
