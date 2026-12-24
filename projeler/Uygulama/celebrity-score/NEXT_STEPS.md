# Sonraki Adımlar

1. Skor taksonomisini ve matematiğini kesinleştir; ağırlık toplamı ve polarization rolünü düzelt.
2. MVP için 100 ünlü ve 3 gösterge kapsamını onayla; kategorileri tanımla.
3. Veri kaynaklarının API/ToS/lisans, güncelleme sıklığı ve ölçüm tanımını çıkar.
4. Kullanıcı oylarında hesap güveni, rate limit, brigading ve bot tespitini tasarla.
5. Bayesian/Wilson düzeltme, time decay ve confidence hesaplarını simüle et.
6. Puan neden değişti ekranı ve itiraz sürecini tasarla.
7. KVKK, kişilik hakları ve moderasyon riskini hukuki incelemeye sun.

## MVP karar kapısı ve metodoloji yayınlama

Kodlamadan önce skor taksonomisi matematiksel olarak tutarlı hale getirilmeli: mevcut dört ağırlığın toplamı %95'tir ve Polarization'ın gösterge mi ceza mı olduğu belirsizdir. Tek bir toplam skor üretilecekse ağırlıklar ve ceza fonksiyonu açıkça tanımlanmalı; aksi halde ayrı metrikler gösterilmelidir. Her skor bileşeni için veri tanımı, kaynak lisansı/ToS, güncelleme sıklığı, normalizasyon, örneklem yanlılığı ve confidence yöntemi belgelenmeden canlı sıralama yayımlanmamalıdır.

## 2026-12-24 kaynak denetimi — metodoloji uygulama sırası

1. Önce Love/Popularity/Respect/Buzz ağırlıklarını matematiksel olarak tamamla veya bileşik puan yerine ayrı göstergeler yayımla; Polarization'ın rolünü tek anlamlı hale getir.
2. Kaynaklardaki 7 gün %40 / 30 gün %35 / tarihsel %25 ağırlığını ve yarı ömürleri yalnızca test edilecek örnek hipotezler olarak simüle et.
3. Her veri kaynağı için API/ToS/lisans, ölçüm tanımı, güncelleme sıklığı ve veri boşluğu davranışını belgeleyip doğrula.
4. Kategori normalizasyonu, bot/brigading tespiti, minimum oy eşiği, Bayesian/Wilson düzeltmesi ve confidence hesabını sentetik veriyle sınamadan gerçek sıralama yayımlama.
5. Puan değişim açıklaması, itiraz/düzeltme, moderasyon ve hukuki incelemeyi ilk kamuya açık sürümün yayın kapısına dahil et.
