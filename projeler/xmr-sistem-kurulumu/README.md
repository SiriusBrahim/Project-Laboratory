# Monero (XMR) Madencilik & Sistem Tanılama Kurulumu

- **Tür:** Yerel sistem kurulumu ve donanım tanılama otomasyonu
- **Durum:** Önceki envanterde kurulu olarak kayıtlı; güncel donanım/konfigürasyon doğrulaması yapılmadı.
- **Bileşenler:** XMRig, HWMonitor ve Windows batch/yardımcı betikleri

## Amaç

Kullanıcının kendi donanımında sistem kaynaklarını gözlemlemek, sıcaklık/yük değerlerini takip etmek ve yerel madencilik yazılımını kontrollü biçimde başlatıp durdurmaya yönelik yardımcı araçları düzenlemek.

## Kapsam

- Donanım/işletim sistemi ön kontrolü.
- CPU sıcaklığı, kullanım, frekans ve bellek durumunun gözlemlenmesi.
- XMRig başlatma/durdurma ve yapılandırma dosyası kontrolü.
- Log dosyalarının tarih damgasıyla saklanması.
- Hata durumunda güvenli durdurma ve kaynak kullanım sınırları.
- Başlatma betiklerinde açık yapılandırma ve kullanıcı onayı.

## Güvenlik

- Cüzdan adresi, havuz kimlik bilgileri, token ve kişisel makine bilgileri public repoya eklenmemelidir.
- Gizli değerler ortam değişkeni veya yerel config dosyasında tutulmalı; örnek config yalnızca placeholder içermelidir.
- Madencilik yazılımı kullanıcı bilgisi ve açık izni olmadan arka planda çalıştırılmamalıdır.

## Durum Notu

Bu kayıt, envanterde yer alan kurulum projesini temsil eder; güncel XMRig sürümü, donanım uyumluluğu, gerçek hash rate veya kârlılık iddiası içermez. Bu değerler ayrıca ve güncel ölçümle doğrulanmalıdır.
