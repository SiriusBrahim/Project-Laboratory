# Dilekçe Stüdyosu AI — Ayrıntılı Kaynak Sentezi

## Kaynak

- Platform: Gemini.
- Sohbet: 2026-03-10_dilekce-yapay-olay.md.
- Gemini sohbet URL/ID: https://gemini.google.com/app/23c7e92b342d654d.
- Tarih aralığı: 2026-03-10 16:34:41–22:47:25 UTC.
- Toplam: **1 sohbet / 5 mesaj**.

## Ürün amacı

Kullanıcı, bir kişinin olayını serbestçe anlatmasıyla başlayan ve önce AI analizi, ardından taslak onayı, en son kişisel bilgilerle belge tamamlama adımlarından geçen, yalnızca kendisinin kullanacağı dilekçe üretim aracı istiyor.

## Ham kaynaktaki gelişim

1. İlk bölümde ekli HTML aracının mevcut işlevleri tartışılır. Gemini, süre hesabı, prompt üretimi, Speech-to-Text, LocalStorage ve diff görüntüleyici olduğunu söyler; bu özellikler kaynak dosya bulunmadığı için yalnızca asistanın beyanı olarak kaydedilir.
2. Trafik cezası itiraz örneğiyle AI'nin olay anlatımını yapılandırması tartışılır. Olay saati 14:30, tutanak saati 15:30 olarak verilmiştir. Bu çelişki kullanıcı girdisidir; sistemin bunu otomatik doğru biçimde çözmesi değil, fark edip kullanıcıdan doğrulama istemesi gerekir.
3. Kullanıcı uygulamanın yalnızca kendisi için kullanılacağını, dilekçe yazdıran kişinin anlatımından tür/konu/muhatap/taleplerin çıkarılmasını, ilk taslak beğenilirse kimlik bilgileriyle kişiselleştirilmesini istemiştir.
4. Kullanıcı gerçek AI entegrasyonu ve mantık hatalarını fark eden analiz talep etmiştir.
5. Son olarak kısa, daha öz, resmî ve şahıs dilekçesi üslubunu istemiş; uzun ve savcı iddianamesini andıran dilin önüne geçilmesini belirtmiştir.

## Eski özelliklerin korunması

Gemini'nin ilk değerlendirmesinde HTML dosyasında bulunduğu söylenen özellikler:
- Süre/son gün hesabı (resmî tatil ve hafta sonu kontrolü iddiası).
- AI prompt'u hazırlama.
- Sesli nottan metne dönüşüm.
- Tarayıcı LocalStorage ile profil/olay saklama.
- Metin farkı görüntüleme.

Bunlar kaynak koddaki doğrulanmış işlevler değildir. Mevcut prototip dosyası dışa aktarımda eksiktir.

## AI analizi için beklenen davranış

- Olayın kronolojik akışını çıkarmak.
- Çelişkileri ve eksik bilgileri olgu gibi düzeltmek yerine operatöre soru olarak sunmak.
- Dilekçe türü, konu, muhatap ve talepleri önermek.
- Kısa ve resmî ilk taslak oluşturmak.
- Operatör onayından sonra başvuru sahibi bilgilerini eklemek.

Gemini'nin JSON formu, buildAIParsingPrompt, Wizard ekranı ve Gemini 2.5 Flash entegrasyonu asistan önerileri/raporlarıdır; kullanıcı tarafından belirtilen hedef gereksinimi, tek başına bu belirli teknik tasarımları zorunlu kılmaz.

## Hukuki ve gizlilik sınırı

Olay örneğindeki hukukî sonuç, itiraz süresi ve muhatap mahkeme gibi çıkarımlar modelin yanıtında yer alır ancak bu arşivde hukukî doğrulukları onaylanmış değildir. Resmî mevzuat ve yetkili kaynaklardan ayrıca doğrulanmalıdır. Kullanıcı, aracı yalnızca kendisinin işleteceğini söylemiştir; buna rağmen başvuru sahibi verilerinin dış AI sağlayıcısına aktarımı ve yerel saklama politikası netleştirilmelidir.

## Kaynak sınırı

Ham sohbet Markdown dosyası ve ekli HTML dosyası GitHub'a aktarılmamıştır. Bu sentez tam transkript değildir; kaynak ZIP/JSON referansıdır.
