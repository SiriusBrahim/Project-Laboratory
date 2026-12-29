# Sirius AI Haber Uygulaması - Sonraki Adımlar

## Belge öncelikleri

1. İlgili ham sohbetlerdeki somut görevleri kaynak bazında doğrula.
2. Proje için yeni kararları ayrı bir kayıtla belgele.
3. Tamamlanmış üretim, test ve dağıtım kanıtlarını kaynaklarla eşleştir.

## Kabul ölçütü

- Yeni adım yalnızca sohbet geçmişi veya bağımsız doğrulanmış kanıtla desteklenmelidir.
- Riskler ve bilinmeyenler açıkça bırakılmalıdır.

## Birleşik Sohbet Analizi (ChatGPT Eklendi)

- Ham sohbet kaynakları: Gemini `10`, ChatGPT `4`.
- Güncel karar ve özelliklerin kanıtı: `TIMELINE_VE_KARARLAR.md`.
- Bu bölüm, ham sohbet metninin tarihli ve dosya seviyesindeki kanıtına dayanır; bu dosya tek başına yeni bilgi üretmez.
- Belirtilmemiş mimari, içerik veya yol haritası maddeleri uydurulmamalıdır.<!-- 2026-12-26 Dokuman guncelleme kaydı -->

## Dış Kaynak Güncellemesi (2026-12-26)

- Dış kaynak dosyası sayısı: **40**.
- Kaynaklar: `sources/external_sources/` altında tutulur.
- Birebir kaynak kopyası ve SHA-256 kaydı: `sources/EXTERNAL_SOURCES.md`.
- Kaynak dosyaları ham sohbetleri değiştirmez; doğrulanmış ve eklenmiş kaynaklar harici kanıt olarak değerlendirilir.


## Ham kaynaklara göre öncelikli doğrulama alanları

1. Sade haber akışı + clustering kararının güncel Android istemci kapsamıyla hâlâ uyumlu olduğunu doğrula.
2. Ortak Supabase havuzuna birden fazla cihazın yazma/okuma davranışını, tekilleştirme ve geçmiş haber saklama kurallarıyla birlikte test et.
3. Kümeleme motorunun hangi sürümde harici AI kullanmadan çalışmasının istendiğini net tut; güncel kod ve loglarla kota tüketimi iddiasını doğrula.
4. Dedektif modülünün kaldırıldığını teyit et; eski başlangıç planındaki özelliği yeni sürüme geri taşımayı varsayma.
5. Radyo/müzik, sosyal medya otomasyonu ve Play Store destek fikrini çekirdek feed kapsamından ayrı planla.

Kaynak sayımı: 14 doğrudan sohbet / 500 mesaj; ek marka bağlamı adayı 1 sohbet / 6 mesaj.
