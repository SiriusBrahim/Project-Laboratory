# Onayla Beni / ApproveMe — Mevcut Durum

**Durum: Ürün fikri ve tasarım/strateji aşaması.** Kaynak sohbette uygulama kodu, backend, ödeme entegrasyonu, çalışan AI servisi, sertifika üretim motoru veya yayın kanıtı yok.

## Ürün akışı (önerilen)
1. Kullanıcı olayını metinle veya sesle anlatır.
2. Onay modu ve çıktı biçimini seçer.
3. AI olayı anladığını kısa bir ön izlemeyle gösterir.
4. Kredi/ödeme onayı alınır.
5. AI yapılandırılmış sonuç üretir.
6. Şablon motoru sertifika/PNG oluşturur.
7. Kullanıcı paylaşır veya arşivine kaydeder.

## Kaynaklarda önerilen modlar
Büyük Haklılık Mahkemesi, Ego Takviye Ünitesi, Sarkazm Bakanlığı, İç Sesim Yanımda, Efsane Modu. İlk sürüm için ilk üç mod önerilmiştir; bu öneri kesin kullanıcı kararı değildir.

## Önerilen teknik/iş modeli
Sunucu tarafı AI anahtarları ve kredi muhasebesi; idempotent işlem kimliği, başarısız üretimde kredi iadesi; yapılandırılmış AI çıktısından yerel/şablon tabanlı sertifika üretimi; tekli ve paket kredi satışı; aboneliği tekrar kullanım kanıtlanana kadar erteleme.

## Doğrulama sınırı
Teknoloji seçimi, mağaza fiyatları, gerçek AI maliyeti, dönüşüm oranı, retention ve KVKK uyumluluğu test edilmemiştir.

## Güvenlik ve güven sınırı
Ürünün mizahi onay üretmesi, kullanıcının anlattığı her davranışı onaylaması anlamına gelmemelidir. Şiddet, tehdit, takip, kendine/başkasına zarar veya ciddi kriz içeren girdiler için güvenli yanıt/ret yönlendirmesi gerekir. Sertifikalar açıkça kurgu/eğlence ürünü olarak işaretlenmeli; gerçek mahkeme, devlet kurumu veya profesyonel psikolojik değerlendirme izlenimi vermemelidir. Özel anlatıların saklanması ve AI sağlayıcısına aktarılması henüz karara bağlanmamıştır.

## 2026-12-24 kaynak denetimi — ürün kararlarının ayrımı

Kaynak sohbet `6accbd9c-05f8-83eb-871e-32f30a16454d` (2026-10-12) beş metin içeren mesaj düğümüyle temsil edilir. Kullanıcının çekirdek fikri; gündelik olay/karar/başarı anlatımından kişiselleştirilmiş mizahi veya övgülü çıktı ve paylaşılabilir sertifika üretimidir. İlk konseptte ücretsiz başlangıç kredisi ve mikro ödeme düşüncesi geçer; fiyat, kredi miktarı veya ticari modelin nihai kararı verilmiş değildir.

Beş onay modu, ilk sürümde üç mod, abonelikten kaçınma ve kredi muhasebesi gibi ayrıntılar asistanın ürün stratejisi önerileridir. Bunlar kullanıcı tarafından seçilmiş/uygulanmış özellikler olarak okunmamalıdır.
