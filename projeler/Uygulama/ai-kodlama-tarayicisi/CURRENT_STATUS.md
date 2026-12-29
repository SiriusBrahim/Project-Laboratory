# AI Kodlama Tarayıcısı — Mevcut Durum

**Aşama:** Kavramsal mimari / henüz doğrulanmış çalışan uygulama yok.

## Kullanıcı tarafından doğrulanan hedef

API anahtarı kullanmadan, ücretsiz web AI hizmetlerine kullanıcının kendi oturumuyla erişen ve bunları yerel kodlama ortamına bağlayan bir masaüstü çözümü istenmiştir. Ana işlev yalnızca sohbet etmek değil, AI çıktısını yerel proje dosyalarına kontrollü biçimde aktarabilmektir.

## Önerilen iş akışı

1. Kullanıcı proje fikrini veya görevi girer.
2. Ajan 1 (Mimar) ilk planı üretir; çıktı plan_v1.md olarak saklanır.
3. Ajan 2 (Denetçi) planı eksik, hata, güvenlik ve geliştirme açısından inceler; plan_v2.md üretir.
4. Ajan 3 (Başmühendis) planı son hâle getirir; plan_final.md üretir.
5. Manuel modda kullanıcı her adımda çıktıyı gözden geçirip düzenleyebilir; otomatik modda bir sonraki ajan devreye girer.
6. Kod blokları yerel dosyalarla eşleştirilir; değişiklikler diff/önizleme ve onay sonrasında uygulanır.

## Henüz doğrulanmayanlar

- Uygulamanın gerçek kaynak kodu veya derlenebilir prototipi.
- Electron/React veya başka bir framework seçimi.
- AI sitelerinin oturum/otomasyon uyumluluğu ve platform kullanım koşulları.
- Web arayüzünden DOM okuma/yazma yönteminin kararlılığı.
- Çoklu ajanlar arası çıktı biçimi, hata toparlama ve güvenli dosya yazımı.
- Planın Google AI Studio tarafından üretildiği belirtilse de planın kendisi ham dışa aktarımda bulunmamaktadır.

## İlişkili araştırma kaynakları

03.10.2026 yerel model arayışı ve 17.10.2026 OpenRouter/yerel kodlama AI araçları sohbetleri, benzer araç alanına dair keşif niteliğindedir. Kaynaklar AI Kodlama Tarayıcısı ile doğrudan devamlılığı kanıtlamaz; ana kaynak sayısına dahil edilmez.
