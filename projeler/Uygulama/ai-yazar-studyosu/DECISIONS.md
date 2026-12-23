# AI Yazar Stüdyosu — Kararlar ve Sabit İlkeler

## Ürün yaklaşımı
- Önce tam ve tutarlı iskelet mimarisi; kullanıcı istemedikçe erken MVP veya tüm uygulamayı tek seferde kodlama yok.
- Uygulama başlangıçta tek kullanıcı içindir. Çok kullanıcılı auth/üyelik katmanı şimdilik kapsam dışıdır; ileride halka açılma ihtimali not edilir.
- Sade UI, ayrıntılı üretim parametrelerini ortadan kaldırmamalıdır.
- Tür kapsamı: roman, deneysel edebiyat, senaryo/dramatik yapı, seri içerik ve akademik metin.

## Fikstür kuralları
1. Fikstürler solda thumb-index mantığıyla net biçimde ayrılır.
2. Bütün fikstürler aynı proje/taslak DNA'sından beslenir; ancak kendi alanları, planları ve kayıtları vardır.
3. Her alt başlıkta AI birden fazla seçenek sunar; kullanıcı seçenekleri seçebilir veya düzenleyebilir.
4. Her fikstür için AI sağlayıcısı/modeli bağımsız atanabilir ve değiştirilebilir.
5. Fikstürde güncelle/yenile aksiyonu bulunur; bir fikstürün verisi diğerine akmadığında manuel senkronizasyon yapılabilir.
6. Düzenlemeler otomatik kaydedilir; sürüm geçmişi ve geri alma/ileri alma gerekir.

## Üretim ve veri modeli
- Her fikstür kendi plan/komut kayıtlarını ana taslaktan ayrı tutar.
- Her fikstürde bir ana taslak plan ve birden fazla alt taslak planı bulunabilir.
- Her plan için birden fazla revizyon ve birden fazla çıktı saklanabilir.
- Alt plan ile çıktı eşleştirmesi korunmalı; hangi planın ana plan olduğu açıkça seçilebilmelidir.
- Çıktılar bir sonraki fikstüre tek tek veya toplu aktarılabilmelidir.
- Uzun roman/hikâye üretimi parçalara ayrılmalı; tek seferde aşırı uzun bağlam gönderilmemelidir.
- Her fikstürün üretim/çıktı verisi proje genelindeki ortak referansları (karakter, mekân, olay örgüsü) okuyabilmelidir.

## AI sağlayıcıları ve TTS
- Birden fazla sağlayıcı/API anahtarı kullanılabilir; hızlı ve düşük maliyetli işler ile uzun/karmaşık işler farklı modellere yönlendirilebilir.
- Fikstür bazında sağlayıcı seçimi yapılmalıdır; başarısız sağlayıcı için kontrollü fallback ve kota/hata görünürlüğü gerekir.
- TTS için gelecekte Voice Passport saklanmalıdır: voice_provider_id, speaker/voice_id veya seed hash, SSML/prosody ayarları ve notlar.

## Güvenlik
- API anahtarları kod içine gömülmemeli ve loglara yazılmamalıdır.
- Eski prototipte görülen sabit Mistral anahtarı halen kullanılıyorsa döndürülmelidir.
