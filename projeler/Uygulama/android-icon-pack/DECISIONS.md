# Kararlar ve Kaynak Ayrımı — Android Icon Pack

## Kullanıcının açıkça belirttiği proje amacı

- Android telefonlar için kendi özel icon pack paketini oluşturmak istemektedir.

Bu, kaynak sohbetteki tek kesin kullanıcı talebidir. Projenin tasarım dili, teknik mimarisi ve dağıtım modeli henüz kullanıcı tarafından seçilmemiştir.

## Asistan tarafından önerilenler — kesin karar değildir

- Android Studio kullanımı.
- PNG ikon kaynakları ve transparan arka plan.
- `appfilter.xml` ile uygulama-ikon eşleştirmeleri.
- Manifest ve drawable kaynak yapılandırması.
- Figma, Adobe Illustrator, Inkscape veya Canva ile tasarım.
- Nova Launcher, Apex Launcher ve Smart Launcher üzerinde test.
- APK, Google Play veya doğrudan paylaşım yoluyla dağıtım.
- İlk aşamada 10–20 ikonluk örnek paket hazırlanması.

## Kaynak raporda yer alan teknik örnekler

- LDPI 36×36, MDPI 48×48, HDPI 72×72, XHDPI 96×96, XXHDPI 144×144 ve XXXHDPI 192×192 piksel boyutları geleneksel Android yoğunluk örnekleri olarak verilmiştir.
- `appfilter.xml` için örnek bir `ComponentInfo` eşleştirmesi sunulmuştur.
- Modern Android gereksinimleri, adaptive icon yaklaşımı ve launcher standartlarının ayrıca doğrulanması gerektiği kaynak raporda not edilmiştir.

Bu teknik örnekler uygulanmış yapılandırma değildir.

## Açık kararlar

1. Proje/uygulama adı ve marka kimliği.
2. İkonların görsel dili: minimalist, 3D, neon, çizgisel veya başka bir yaklaşım.
3. Renk paleti, tema ve tipografi.
4. Tasarım aracı.
5. Hedef Android sürümleri.
6. Üretici varsayılan launcher'ları ve üçüncü taraf launcher'lar için destek kapsamı.
7. İkon kataloğu, arama ve eksik ikon yönetimi gibi arayüz özellikleri.
8. Desteklenecek uygulamalar ve paket kimlikleri.
9. Uygulama mimarisi ve kullanılacak launcher icon pack standardı.
10. Ücretsiz/ücretli model ve dağıtım kanalı.

## Koruma ilkesi

Kaynak sohbet arşivi `sources/` altında korunur. Asistan önerileri kullanıcı kararı gibi gösterilmez; yapılmamış tasarım, kodlama, test veya yayınlama işlemleri tamamlanmış sayılmaz.
