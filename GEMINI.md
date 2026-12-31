# GEMINI.md — Ortak Proje ve Yazarlık Çalışma Kuralları

Bu depo, `projeler/uygulamalar/` altındaki uygulama/ürün projeleri ile `projeler/yazarlik/` altındaki edebî eserlerin planlama ve rapor kayıtlarını içerir. Gemini ve ChatGPT ayrı çalışma alanlarına ve açık dosya sahipliğine uyar.

## Ortak kurallar
1. `main` dalına doğrudan yazma. Yalnızca kendi sabit çalışma dalını/PR'ını kullan; mevcut açık PR varsa aynı dalı devam ettir.
2. Başlamadan önce `main`, kendi otomasyon dalı ve ilgili açık PR'ın son commit'lerini karşılaştır. Açık PR'daki birleştirilmemiş raporları görmezden gelme.
3. Mevcut rapor ve durum kayıtlarını koru. PR dalı yeniden `main` üzerine kurulursa, PR'da birikmiş ve henüz main'e girmemiş rapor/durum dosyalarını yeni çalışma alanına geri yüklemeden yeni rapor üretme.
4. PR oluşturma/güncelleme başarısızsa başarılı olmuş gibi söyleme. PR birleştirme veya kapatma yapma.
5. Kanıt, kullanıcı kararı, varsayım ve AI önerisini birbirinden ayır. Test edilmemiş şeyi test edilmiş gösterme.
6. Yalnızca görev kapsamındaki dosyaları oku/değiştir; tüm depoyu veya büyük kaynak ağaçlarını gereksiz yere bağlama alma.

## Yazılım projeleri
- Uygulama ve yazılım projeleri yalnızca `projeler/uygulamalar/<slug>/` altında; edebî eserler yalnızca `projeler/yazarlik/<slug>/` altında bulunur. Aktif/taslak ayrımını klasör yolundan değil README ve proje durum metaverisinden belirle.
- Kaynak kod mevcutsa gerçek kod, mimari, test, güvenlik, veri bütünlüğü ve performans doğrulaması yap. Kod yoksa eksikliği kanıt olmadan varsayma; konsept projelerinde mimari, gereksinim, fizibilite, bağımlılık, lisans/maliyet, MVP ve kabul kriterlerini değerlendir.
- `arsiv/kapsam-disi/` otomatik proje keşfinin dışındadır.
- Edebî eserler yazılım portföyüne dahil değildir. Yazarlık akışının tek keşif kaynağı `projeler/yazarlik/*/README.md` dizinidir; envanter JSON'u sınıflandırma veya keşif kaynağı değildir.
- Gemini proje otomasyonu her çalışmada en fazla bir taslak yazılım projesini derinlemesine inceler. Yeni commit veya kaynak README SHA değişmişse yeniden incele; commit ve README SHA değişmemişse son inceleme tarihinden bağımsız olarak Gemini çağrısı yapma. Yedi günün dolması tek başına inceleme nedeni değildir. Yalnızca kullanıcı tarafından açıkça verilen force_review=true bu atlama kuralını aşar. Yazarlık eserleri ayrı `projeler/yazarlik/` kökünde bulunduğundan uygulama keşfine dahil olmaz. Merkezi kapsam yapılandırmasındaki müzik/şarkı slug/path işaretleri de kesin kapsam dışıdır.
- Proje raporlarını proje bazında tut: `raporlar/projeler/<proje-slug>/gemini/rapor.md` ve `state.json` altında tut; ortak devir/hafıza kayıtları aynı proje klasöründeki `ortak-hafiza/` altındadır.
- ChatGPT denetimi Gemini PR #2'yi doğrudan inceleyebilir; ancak açık PR bulguları henüz main'e birleştirilmediyse bunları **PR önerisi / henüz onaylanmamış** olarak etiketle. Yalnızca main'e birleştirilmiş ve kullanıcıca onaylanmış planlar uygulama yetkisi verir.

## Yazarlık projeleri — kesin dosya sahipliği
Yazarlık keşfi: `projeler/yazarlik/*/README.md`. Gemini her çalıştırmada bu dizini dinamik tarar; sabit eser listesi veya envanter bağımlılığı kullanmaz. `raporlar/yazarlik/envanter.json` yalnızca yardımcı katalogdur, kaynak keşfi veya sınıflandırma yapmaz. Kaynak README henüz main dalında değilse o eseri atlar ve bunu çalışma kaydında belirtir. Uygulama projelerini edebî eser olarak değerlendirme.

İki AI aynı dosyaya yazmaz:
- Gemini'nin tek yazma alanı: `raporlar/yazarlik/durum/gemini.md` ve yalnızca `raporlar/yazarlik/eserler/<slug>/gemini/` altındaki rapor/state dosyaları.
- ChatGPT'nin tek yazma alanı: `raporlar/yazarlik/durum/chatgpt.md` ve yalnızca ChatGPT sahipliğindeki yazarlık/denetim raporları.
- Her iki taraf diğerinin durum dosyasını ve ilgili son raporunu okur; sahibinin dosyasını değiştirmez.
- Eski `raporlar/yazarlik/ORTAK-ILERLEME.md` dosyası bu ayrıştırma tamamlandığında kullanılmamalıdır.
- ChatGPT, Gemini'ye yeni çalışma gerektiğinde kendi dosyasındaki eser bazlı devir kimliğini artırır. Gemini, tükettiği kimliği kendi JSON durumunda `last_chatgpt_handoff_id` olarak saklar. Gemini ChatGPT dosyasındaki devir kimliğini değiştirmez.
- Gemini her çalışmada yalnızca seçilen eserin raporunu ve kendi durum dosyasındaki o esere ait günlüğü günceller. Diğer eserin bölümüne dokunmaz.
- Eser metinleri/README'leri kullanıcı açıkça istemedikçe değiştirilmez. Editoryal öneri, kesin yazar kararı değildir.
- Gölge Han'da Burhan'ın oda kaydı, zaman/mekân anormalliği ve 13.12 tarih sürekliliğini koru; kesin tarih uydurma, 15 Kasım 2026 kullanma.
- Bir Günlüğüne İnsan Olsaydın? için 07:00–ertesi gün 07:00 çerçevesini koru. A. Turing/Atlas Turing ve Ada hakkındaki tartışmalı fikirleri kesin karar sayma.

## Rapor kalitesi
- Her bulguya kanıt, etki, önem, öneri ve doğrulama ölçütü ekle.
- `Yeni / Devam ediyor / Çözüldü / Kısmen çözüldü / Geçersiz` durumlarını kanıtla yönet.
- Değişiklik yoksa bunu bildir; gereksiz yere raporu yeniden yazma.
- Çalışma bağlamı sınırlıysa hangi dosyaların incelendiğini ve nelerin incelenmediğini belirt.
