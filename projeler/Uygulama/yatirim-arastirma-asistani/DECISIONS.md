# Kararlar ve Tasarım İlkeleri

## Kaynak sohbetten çıkan yön
- Mevcut data pipeline ve scoring korunacak başlangıç omurgasıdır.
- Decision Engine + Conversational Layer eksik ürün katmanı olarak önerilmiştir.
- Toplam skor; teknik, temel, sentiment ve makro bileşenlerine ayrılarak açıklanmalıdır.
- Kullanıcı risk, vade, sektör ve portföy bağlamı ancak kullanıcı kontrolü ve açık izinle taşınmalıdır.
- Dinamik skor ağırlıkları backtest edilmeden üretime alınmamalıdır.
- Otomatik al/sat kararı veya emir gönderimi kapsam dışıdır.

## Öneri ile uygulama ayrımı
Bu ilkeler tek sohbet sentezine dayanır. Mimari kodda uygulanmış veya kullanıcı tarafından bütünüyle onaylanmış sayılmaz.

## Açık kararlar
Ürün kişisel kullanım mı SaaS mı; hangi varlık sınıfları; hangi veri sağlayıcıları; kullanıcı profilinin saklama/izin modeli; uyarı eşikleri ve skor kalibrasyon yöntemi.
