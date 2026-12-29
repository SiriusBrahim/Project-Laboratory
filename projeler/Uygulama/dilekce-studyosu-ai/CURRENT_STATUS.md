# Dilekçe Stüdyosu AI — Mevcut Durum

**Aşama:** Erken ürün tanımı ve mevcut HTML prototipi için iyileştirme isteği. Kodun son hâli doğrulanmış değildir.

## Doğrulanan kullanıcı amacı

Kullanıcı yalnızca kendisinin kullanacağı bir dilekçe hazırlama aracı istiyor. Dilekçe sahibi olayı kendi sözleriyle anlattığında yapay zekâ:
1. Olayı analiz etmeli; kronoloji, çelişkiler, eksik bilgiler ve anlatım sorunlarını işaretlemeli.
2. Dilekçe türünü, konuyu, muhatap kurumu ve talep/sonuç bölümünü önermeli.
3. Bu yapı üzerinden kısa bir ilk dilekçe taslağı oluşturmalı.
4. Taslak kullanıcı tarafından beğenilip onaylanırsa dilekçe sahibinin kişisel bilgileri girilerek son belgeyi kişiselleştirmeli.

Kullanıcı, mevcut uygulamadaki diğer işlevlerin korunmasını istedi.

## Kaynakta mevcut olduğu söylenen prototip özellikleri

Gemini'nin ilk yanıtı, ekli HTML dosyasında şu özellikleri gördüğünü belirtir: süre hesaplama, prompt hazırlama, konuşmayı yazıya çevirme, LocalStorage ile müvekkil/olay saklama ve metin farkı görüntüleme. Ekli dosya bu dışa aktarımda bulunmadığından özelliklerin kod düzeyinde çalışırlığı teyit edilmemiştir.

## Sonraki tasarım talepleri

- Kural tabanlı metin şablonundan öte, gerçek AI analizi ve mantık/olay tutarlılığı kontrolü.
- Kullanıcı son taslak üslubunu daha kısa, daha öz ve resmî şahıs dilekçesi olarak tanımladı; iddianame gibi uzun ve ağır bir dil istemedi.
- Gemini, 10.03.2026 tarihinde Gemini 2.5 Flash API entegrasyonu sunduğunu söyledi; API çağrısının, güvenli anahtar saklamanın ve çalışan dosyanın kanıtı mevcut değil.

## Açık / doğrulanmamış

- HTML prototipinin kendisi ve kaynak kodu.
- Gerçek API entegrasyonu, anahtar yönetimi, model yanıtlarının doğrulanması ve hata yönetimi.
- Üretilen dilekçenin hukuki doğruluğu ve güncel mevzuata uygunluğu.
- Sesli girişin, yerel kayıtların, süre hesaplamanın, PDF çıktısının ve diff ekranının fiilî testleri.
- Kısa dilekçe hedefi için uzunluk/üslup kabul ölçütleri.

Bu araç hukuki uzman değerlendirmesinin yerini almaz. Modelin kuruma, süreye, hukuki dayanağa ve usule ilişkin önerileri kullanıcı tarafından doğrulanmalıdır.
