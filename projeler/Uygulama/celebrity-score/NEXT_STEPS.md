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
