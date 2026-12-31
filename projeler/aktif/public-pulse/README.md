# Public Pulse (Celebrity Score)

- **Tür:** Android uygulaması (Kotlin, Jetpack Compose, Room, Wikimedia REST API)
- **Durum:** Aktif prototip — Android kaynak kodu ayrı depoda mevcut.
- **Kaynak depo:** https://github.com/SiriusBrahim/public-pulse

## Ürün Tanımı

Wikipedia sayfa görüntülenmeleri ve topluluk oylarını tek bir şeffaf kamu algısı modelinde birleştiren, ünlü/kişilik profillerini çok boyutlu metriklerle değerlendiren Android uygulaması.

## Kaynak Kodda Doğrulanan Yapı

- Jetpack Compose tabanlı Android uygulama kabuğu.
- Ana ekran, sıralamalar, karşılaştırma ve metodoloji sekmeleri; ayrıca kişi detay ekranı.
- Oy verme alt paneli, itiraz kaydı ve metodoloji/şeffaflık pencereleri.
- Room tabanlı yerel veri katmanı; kişi, oy ve tarama kayıtları.
- Türkçe Wikipedia özet/görsel verileri ve Wikimedia aylık sayfa görüntülenme API istemcisi.
- Hesaplanan boyutlar: beğenilebilirlik, popülerlik, kutuplaşma, momentum ve güven düzeyi.
- Devre kesici (circuit breaker), itiraz notu ve önceki dönem karşılaştırması gibi şeffaflık mekanikleri.

## Teknik Bilgiler

- Namespace: `com.example`
- Application ID: `com.aistudio.publicpulse.cqpzvy`
- Minimum SDK: 24
- Compile / Target SDK: 36
- Kotlin + Jetpack Compose + Room + KSP.
- Firebase, Google Services ve Secrets Gradle Plugin yapılandırmaları mevcut. Firebase servislerinin tümünün etkin olduğu varsayılmamalıdır.

## Geliştirme

Projeyi Android Studio'da kök klasörden açıp Gradle Sync çalıştırın. Depoda Gradle Wrapper dosyaları bulunmadığından komut satırı derlemesi için yerel Gradle kurulumu gerekir:

```bash
gradle :app:assembleDebug
gradle :app:testDebugUnitTest
```

## Güvenlik ve Yayınlama

- `.env`, `google-services.json`, imzalama anahtarları ve yerel servis kimlik bilgileri depoya eklenmemelidir.
- `.env.example` yalnızca değişken adları/örnek yapılandırma içindir; gerçek anahtarlar yerel veya CI secret alanlarında tutulmalıdır.
- Bu depo bir prototip kod tabanıdır; puanların bilimsel/nesnel gerçekler olduğu iddia edilmemelidir. Hesaplama metodolojisi kullanıcıya açıkça gösterilmelidir.

## Açık Doğrulamalar

- Temiz bir makinede Android Studio/Gradle Sync ve debug APK derlemesi.
- Unit ve instrumented testlerin gerçek sonuçları.
- Wikimedia API hata, kota, boş veri ve tarih aralığı davranışları.
- Oyların kalıcı saklanması, veri kaynağı güncelliği ve skor hesaplama testleri.
- Firebase/Google Services yapılandırmasının hangi özelliklerde gerçekten kullanıldığının doğrulanması.

## Archive v2 kaynak kaydı

Celebrity Score / Public Pulse fikir ve kaynak geçmişi [`sources/`](./sources/) altında; tarihsel kaynak indeksi [`sources/ARCHIVE_README.md`](./sources/ARCHIVE_README.md) dosyasında korunur. Bu kayıt mevcut Android prototipinin teknik durumunu veya PR #2/#18 kapsamını değiştirmez.
