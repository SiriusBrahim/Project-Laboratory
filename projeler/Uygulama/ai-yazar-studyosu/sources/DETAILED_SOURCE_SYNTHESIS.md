# AI Yazar Stüdyosu — Ayrıntılı Kaynak Sohbet Sentezi

## 1. Ürün vizyonu
Kullanıcı, tek bir metin üreticiden ziyade yazarlık sürecinin tüm aşamalarını yöneten profesyonel bir “atölye” istedi. İlk prototiplerden gelen güçlü özellikler birleştirilmeli; UI sadeleşirken yazı üretim parametreleri, hikâye mimarisi, gerilim/duygu/detay kontrolleri ve editoryal analiz kaybolmamalıdır.

## 2. İçerik türleri
Kaynak konuşmada açıkça sayılan türler:
- Roman üretimi
- Deneysel edebiyat
- Senaryo ve dramatik yapı
- Seri içerik üretimi
- Akademik metin üretimi

İlk prototiplerde modern şiir gibi ek seçenekler de görülür; ancak bu seçeneklerin nihai kapsamda sabitlenip sabitlenmediği açık değildir.

## 3. Uçtan uca yazım hattı
1. Kullanıcı ham fikir, prompt, mevcut metin veya PDF/TXT dosyası girer.
2. Proje DNA'sı oluşturulur; tür, ton, amaç, çekirdek fikir ve yapı tanımlanır.
3. Karakterler ve dünya/mekân gibi ayrı fikstürlerde veri geliştirilir.
4. Her fikstür kendi planını ve alt planlarını tutar.
5. AI metin üretir; çıktı analiz edilir ve editoryal öneriler sunulur.
6. Kullanıcı önerileri seçer; seçilen değişiklikler yeni revizyon/çıktı olarak kaydedilir.
7. Çıktı, bir sonraki fikstüre tekil veya toplu aktarılır.
8. Nihai metin proje bütünlüğü ve editoryal denetimden geçirilir.

## 4. Fikstür mimarisi ve kullanıcı tarafından belirtilen kurallar
- Sol tarafta thumb-index benzeri sabit bölüm navigasyonu.
- Fikstürler görsel ve işlevsel olarak birbirinden ayrılır; fakat aynı proje verisine bağlanır.
- Kaynakta adları açıkça görülen ilk alanlar: 01 Taslak, 02 Proje DNA, 03 Karakterler, 04 Dünya/Mekân. Sonraki fikstürlerin tam adları güncel kaynak ağacından doğrulanmalıdır.
- Her alt başlık için AI seçenekleri sunmalı; kullanıcı seçim yapabilmelidir.
- Her fikstürün AI sağlayıcısı bağımsız atanabilir/değiştirilebilir olmalıdır.
- Fikstürler arası veri akışına güvenilemediğinde manuel Güncelle/Refresh butonu bulunmalıdır.
- Düzenleme otomatik kaydedilmeli; geçmiş, geri alma ve ileri alma desteklenmelidir.
- Her fikstür kendi düzenleme/komut kayıtlarını ham taslaktan ayrı tutmalıdır.
- Bir ana taslak plan ve birden fazla alt taslak planı desteklenmelidir.
- Her plan için birden fazla revizyon ve birden fazla çıktı saklanmalıdır.
- Alt plan ile çıktı arasında izlenebilir eşleştirme olmalı; ana plan açıkça seçilmelidir.
- Çıktılar sonraki fikstüre tek tek veya toplu gönderilebilmelidir.

## 5. Uzun metin stratejisi
Kullanıcı, yapay zekâların roman gibi uzun metinleri tek seferde işlemekte ve tek parça çıktı üretmekte başarısız olabileceğini belirtti. Bu nedenle metin bölüm/sahne/parça düzeyinde ele alınmalı; plan ve çıktı eşleşmeleri kaybolmamalı; tüm parçalar için ortak ana plan seçilebilmelidir.

## 6. Sağlayıcı yönlendirme
- Birden fazla AI sağlayıcısı ve ücretsiz API anahtarı kullanımı araştırıldı.
- Hızlı ve düşük maliyetli işler daha hızlı tüketilebilen modellere; uzun/karmaşık işler daha güçlü modellere yönlendirilebilir.
- Bu yaklaşım fikstür bazında sağlayıcı/model seçimini gerektirir.
- Hata durumunda timeout, rate limit, kota takibi, retry ve fallback gerekir.
- Kullanıcı başlangıçta yalnızca kendisinin kullanacağını, ileride halka açılma ihtimalinin bulunduğunu belirtti.

## 7. Teknik prototip ve güvenlik
- Şubat 2026'da HTML/JS ve React prototipleri arasında özellik kıyaslamaları yapıldı.
- Mart 2026'da bir React/Firebase kodunun Kotlin Android dosyalarına dönüştürülmesi istendi.
- Haziran 2026'da Electron/Node uygulamasındaki server.js, electron/main.js, public/app.js ve package.json dosyaları incelendi. Localhost'a bağlama, açık CORS'u kaldırma, atomik JSON yazma, retry mantığı ve desktop start komutu üzerinde değişiklikler raporlandı.
- Aynı kaynak kod örneklerinden birinde Mistral anahtarı doğrudan HTML/JS içine yazılmıştı. Bu gizli değer arşive kopyalanmadı; geçerliyse iptal edilmesi gerekir.
- Haziran 8–10'da kullanıcı kodlama yerine önce iskelet ve pipeline mimarisini aşamalı kurmayı istedi.

## 8. Gelecek TTS kararı
TTS entegrasyonu sonraki aşamaya bırakılmakla birlikte Voice Passport için şu veri alanlarının korunması istendi: voice_provider_id, speaker/voice_id veya seed hash, SSML/prosody ayarları ve notlar.

## 9. Açık noktalar
- Güncel PyQt6 ai-yazar-unified çalışma ağacındaki fixture adları ve uygulama durumu repo üzerinden doğrulanmalıdır.
- Eski HTML/React/Electron/Kotlin örneklerinden hangilerinin yalnızca referans, hangilerinin taşınacak özellik olduğu belirlenmelidir.
- JSON/JSONL veri şeması, autosave, undo/redo, revision-output bağlantısı ve provider registry test edilmelidir.
- TTS Voice Passport tasarlanmış bir gereksinimdir; bu kaynaklar uygulanmış TTS entegrasyonunu kanıtlamaz.
