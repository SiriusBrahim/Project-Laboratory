# Dilekçe Stüdyosu AI

- Kategori: Uygulama
- Aşama: Erken ürün fikri / mevcut HTML prototipinin kaynakta adı geçen fakat arşivde bulunmayan sürümü doğrulanamadı.
- Kaynak: 1 Gemini sohbeti / 5 mesaj (10.03.2026).

## Amaç

Tek operatör tarafından kullanılan, dilekçe yazdırmak isteyen kişinin olay anlatımını alıp yapay zekâ ile dilekçe türünü, konuyu, muhatap kurumu ve talepleri çıkartan; önce kısa bir taslak sunan; taslak onaylandıktan sonra dilekçe sahibinin kimlik/iletişim bilgileriyle kişiselleştiren özel kullanım uygulaması.

## Kaynakta belirtilen kullanıcı gereksinimleri

- Uygulama yalnızca kullanıcı tarafından işletilecek; dışarı açık müşteri hesabı veya çok kullanıcılı ürün istenmedi.
- Başlangıç girdisi, kişinin olayı anlattığı serbest metin veya sesli anlatım olmalıdır.
- Yapay zekâ dilekçe türü, konu, muhatap kurum ve talep edilen sonucu çıkarmalıdır.
- İlk taslak beğenilmeden kişisel bilgiler girilmemelidir; onaydan sonra taslak kişiselleştirilmelidir.
- Mevcut uygulamanın diğer özellikleri korunmalıdır.
- Yapay zekâ olay içindeki mantık ve anlatım çelişkilerini fark etmeli; kullanıcı son olarak daha kısa, daha öz ve resmî, vatandaş/şahıs dilekçesi üslubu istemiştir.

## Kanıt sınırı

Kaynak sohbet, kullanıcının mevcut bir HTML dosyası eklediğini ve Gemini'nin Gemini 2.5 Flash API entegrasyonu içeren güncelleme ürettiğini söyler; ancak ilgili HTML/source attachment ham dışa aktarımda bulunmadığından mevcut uygulama kodu, API anahtarının güvenli yönetimi veya gerçek entegrasyon doğrulanamaz. Bu arşiv bu nedenle çalışan ürün iddiasında bulunmaz.

## Belgeler

- [Mevcut durum](CURRENT_STATUS.md)
- [Proje geçmişi](PROJECT_HISTORY.md)
- [Kararlar](DECISIONS.md)
- [Sonraki adımlar](NEXT_STEPS.md)
- [Zaman çizelgesi](TIMELINE_VE_KARARLAR.md)
- [Ayrıntılı kaynak sentezi](sources/DETAILED_SOURCE_SYNTHESIS.md)
- [Kaynak referansı](sources/gemini-chatgpt-export-reference.md)
- [Ek/harici dosya manifesti](sources/EXTERNAL_SOURCES.md) — HTML eki kaynakta anılır, ancak binary dosya arşivde bulunmamaktadır.
