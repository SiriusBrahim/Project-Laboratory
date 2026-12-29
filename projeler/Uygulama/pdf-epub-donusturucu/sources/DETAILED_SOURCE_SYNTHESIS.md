# PDF–EPUB Dönüştürücü — Ayrıntılı Kaynak Sentezi

## Kaynak kapsamı

- **2 sohbet / 23 mesaj**.
- Gemini: 1 sohbet / 7 mesaj — `2026-01-25_text-image-sayfa.md`.
- ChatGPT: 1 sohbet / 16 mesaj — `chatgpt_2026-01-25_web-uygulamas-tavsiyeleri.md`, conversation ID `6976342f-6f94-8327-a98d-c8f1c5114afd`.

## Kullanıcı tarafından tanımlanan ürün

Mevcut basit PDF→EPUB web uygulamasını geliştirmek. Sohbetlerde OCR kalitesi, satır başında bozuk karakterler, sayfa numarası ve dipnotların ana metne karışması, kapak görselinin ayrıştırılması, farklı dosya türleri, çoklu PDF ve kitap metadata'sı, daha profesyonel EPUB çıktısı ve mobil yayınlama ele alınır.

## Öne çıkan sorunlar ve istekler

- OCR sonrasında satır sonu/satır başında anlamsız karakterler üretilmesi.
- Sayfa numarası, dipnot ve alt bilgilerin ana metin içine girmesi.
- Kitap kapağının EPUB'a alınmaması; kapak görseli ile normal kitap sayfası/görselinin ayrılması.
- PDF ve görsel formatlarının kullanıcı tarafından ayrı dönüşüm modları olarak seçilebilmesi.
- Birden fazla PDF yüklendiğinde kitap metadata'sının tek dosyaya mı, tüm dosyalara mı uygulanacağının açık olması.
- Daha profesyonel EPUB yapısı, bölümleme, CSS ve kapak işleme.

## Asistanın teknik önerileri — kabul/uygulama kanıtı değildir

Sohbetlerde OCR ön işleme, sayfa kırpma, satır temizleme, dosya bazlı metadata, EPUB üretici modülü, background job ve ilerleme takibi, web arayüzü iyileştirmeleri önerilmiştir. Bunlar kullanıcı tarafından uygulanmış nihai mimari veya test başarısı sayılmaz.

## Diğer projelerle sınır

- Outlook E-posta Arşivleme: e-posta gövdelerinin TXT/PDF olarak alınması ve ön işlenmesi.
- Kitap Parçaları Arşivi: PDF kitap parçalarının teknik ve anlamsal kimlikle kataloglanması ve keşfi.
- PDF–EPUB Dönüştürücü: PDF/görsel girdisini EPUB çıktısına dönüştürme.

Üçü de PDF/metin dosyalarıyla çalışır; ancak ayrı amaçları ve çıktıları vardır. Kaynaklarda aralarında otomatik entegrasyon veya tek bir ürün kimliği belirtilmemiştir.

## Kanıt sınırı

İki sohbet, kullanıcının bir web dönüştürücü geliştirdiği ve ekli kod/örnek dosyalar üzerinde çalıştığını söylediğini gösterir. İlgili ikili eklerin ham ZIP/JSON'daki varlığı ve içeriği her zaman korunmadığından, son çalışan uygulama, OCR doğruluğu, EPUB kalitesi, mobil dağıtım veya son düzeltmeler bağımsız olarak doğrulanmış değildir.
