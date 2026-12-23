# Kararlar ve Tasarım İlkeleri

## Kullanıcı tarafından tarif edilen gereksinimler
- Seviye profili başlangıç deneyiminin parçasıdır.
- Soru bankası sınav türüne veya derse göre seçilebilir.
- Deneme modu serbesttir; süre ve soru adedi sınırı yoktur.
- Sınav modu süre ve soru adediyle sınav simülasyonu yapar.

## Asistanın önerileri — onay durumu ayrıca teyit edilmeli
- Gelişim Modu zayıf konu ve yanlışlara odaklanır.
- Her cevap konu yeterlilik profilini güncelleyebilir.
- Sonuç ekranı doğru/yanlış/boş/net, süre, konu ve zorluk kırılımı sunabilir.
- Favoriler, yanlışlarım, günlük hedef ve akıllı tekrar eklenebilir.
- Kotlin/Compose ve Room kullanılabilir.

## Veri tasarımı önerisi
Question, StudySession ve AnswerRecord ayrıştırılmalı. Bir soru birden fazla banka/paket içinde bulunabileceği için soru ile banka üyeliği ayrı modellenmelidir.

## Açık kararlar
Soru sağlayıcısı/lisansı, sınav kapsamları, puan/net formülleri, profil algoritması, çevrimdışı veri ve senkronizasyon politikası, hesap gereksinimi.
