# AI Yazar Stüdyosu — Literary Engine / ai-yazar-unified

Tek kullanıcılı, modüler bir yazarlık atölyesi. Amaç yalnızca metin üretmek değil; ilk fikir ve dosya girişinden proje DNA'sına, karakter/dünya tasarımına, bölüm bölüm üretime, editoryal analize, seçilebilir revizyonlara ve nihai çıktılara kadar tüm yazım sürecini tek proje altında yönetmektir.

## Ürün hedefi
- Roman, deneysel edebiyat, senaryo/dramatik yapı, seri içerik ve akademik metin üretimini desteklemek.
- Sade ama yüzeysel olmayan; solda ayrılmış thumb-index fikstürleri ve her aşamada ayrıntılı parametreler sunan arayüz.
- Aynı proje/taslak üzerinde çalışan, fakat kendi planı, revizyonu, çıktısı ve geçmişi ayrılmış fikstürler.
- Uzun metinleri parçalara bölerek üretmek ve sonraki fikstürlere kontrollü taşımak.
- Birden fazla AI sağlayıcısını görev türüne göre yönlendirmek; sağlayıcıyı fikstür bazında değiştirebilmek.

## Mimari bağlam
Dışa aktarımda HTML/JS ve React prototipleri, Electron/Node yerel uygulama kodu ve Kotlin Android portu talebi görülür. Güncel çalışma bağlamında ai-yazar-unified yerel PyQt6 uygulaması olarak ele alınmaktadır; bu güncel teknoloji durumu kaynak export içindeki eski prototiplerle karıştırılmamalı, repo incelenerek teyit edilmelidir.

## Arşiv belgeleri
- [Proje geçmişi](PROJECT_HISTORY.md)
- [Mevcut durum](CURRENT_STATUS.md)
- [Kararlar](DECISIONS.md)
- [Sonraki adımlar](NEXT_STEPS.md)
- [Ayrıntılı kaynak sentezi](sources/DETAILED_SOURCE_SYNTHESIS.md)
- [Sohbet kaynak indeksi](sources/chatgpt-export-source-index.md)
- [Birleşik zaman çizelgesi ve karar takibi](TIMELINE_VE_KARARLAR.md)

> Kaynak sohbetlerde paylaşılan kod örnekleri farklı prototip sürümlerine aittir; tek bir güncel uygulama kod tabanı gibi kabul edilmemelidir.

## Birleşik Gemini + ChatGPT dışa aktarımı
- Kaynak sohbet: **30** (Gemini 23, ChatGPT 7); toplam **548 mesaj**.
- Birleşik kaynak listesi ve kapsam notu: [Gemini + ChatGPT kaynak referansı](sources/gemini-chatgpt-export-reference.md).
- Bu dışa aktarımda kişisel sohbet botu, API gerektirmeyen tarayıcı üzerinden Gemini/ChatGPT kullanımı, kodlama tarayıcısı, Literary OS sürümleri, fikstür/pipeline tasarımı ve yerel/ücretsiz model seçenekleri de yer alıyor.
- Bu referans, mevcut PyQt6 çalışma bağlamını veya Voice Passport gereksinimini geriye dönük olarak değiştirmez; eski prototip ve fikirler ayrı tarihsel aşamalardır.
