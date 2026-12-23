# AI Yazar Stüdyosu — Proje Geçmişi

## 2026-02-26 — Çok sürümlü AI yazar prototipleri
- Kullanıcı profesyonel bir AI yazar stüdyosu istedi; ilk HTML prototipleri Gemini ve Mistral gibi sağlayıcılarla çalışacak şekilde ele alındı.
- Kullanıcının kendi kullanımı için geliştirme yapıldığı netleşti; ilk aşamada çok kullanıcılı hesap/üyelik katmanı gereksiz görüldü.
- Birden fazla yapay zekâ tarafından üretilmiş farklı sürümler karşılaştırıldı; iyi özelliklerin birleştirilmesi istendi.
- UI sadeleştirilirken ayrıntılı yazı üretim menülerinin, hikâye mimarisinin, gerilim/duygu/detay parametrelerinin ve çıktı analizinin kaybolması kullanıcı tarafından geri bildirim konusu yapıldı.
- İstenen kapsam roman, deneysel edebiyat, senaryo/dramatik yapı, seri içerik ve akademik metin üretimine genişledi.
- Kullanıcı prompt/metin/dosya (PDF/TXT) girişinden üretim, analiz, revizyon ve çıktı aşamasına kadar eksiksiz bir iş akışı istedi.

## 2026-03-04 — Android port talebi
- React/Firebase tabanlı bir kodun Kotlin Android dosyalarına dönüştürülmesi istendi.
- Bu, Android port/alternatif prototip talebidir; sonraki yerel masaüstü mimarisinin Android'e geçtiğini tek başına kanıtlamaz.

## 2026-06-01 — Pipeline sentezi
- Kullanıcı birden fazla taslak sürümünü birleştirerek profesyonel bir atölye pipeline'ı oluşturulmasını istedi; açıkça kod yazılmamasını, önce mimari/pipeline tasarlanmasını belirtti.

## 2026-06-04 — Yerel uygulama incelemesi ve AI sağlayıcıları
- Paylaşılan programın teknik ve görsel açıdan incelenmesi istendi.
- Sohbet içindeki inceleme kaydında Electron/Node bileşenleri (server.js, electron/main.js, public/app.js, package.json) ele alındı; localhost bağlama, CORS, atomik JSON yazımı ve retry davranışında iyileştirmeler raporlandı.
- Ücretsiz API sağlayıcıları ve birden fazla anahtarı farklı görevlerde kullanma fikri konuşuldu.
- Prototip HTML kodunda bir Mistral API anahtarının sabit kodlandığı görüldü; bu değer bu arşive kopyalanmamıştır.

## 2026-06-08–10 — Fikstür mimarisi ve aşamalı iskelet
- Kullanıcı “önce iskelet” yaklaşımını ve parça parça ilerlemeyi açıkça istedi.
- 01 Taslak, 02 Proje DNA, 03 Karakterler ve 04 Dünya/Mekân gibi birbirinden ayrılmış fikstürler şekillendirildi.
- Fikstürlerin aynı proje verisinden beslenmesi, ancak kendi alt başlıkları ve düzenleme alanlarıyla ayrılması istendi.
- Her fikstürde AI önerileri seçenekli sunulmalı; kullanıcı seçebilmeli ve fikstürün AI sağlayıcısı bağımsız atanabilmelidir.
- Her fikstürde güncelleme/yenileme aksiyonu, otomatik kaydetme, geçmiş ve geri alma ihtiyacı tanımlandı.
- Her fikstür için ayrı düzenleme/komut dosyası; ana taslak plan ve alt taslak planlar; birden fazla revizyon ve çıktı; tekil veya toplu aktarım; alt plan-çıktı eşleştirmesi ve ana plan seçimi istendi.
- Romanın tek seferde AI'ya gönderilmesi yerine parçalara bölünmesi temel kullanım gerekçesi olarak açıklandı.

## Kaynak sınırı
Bu tarihçe farklı prototiplerin aynı ürün fikrinin evrimine katkısını gösterir; HTML, React, Electron, Kotlin ve yerel masaüstü uygulaması kodlarını tek sürüm olarak birleştirmez.
