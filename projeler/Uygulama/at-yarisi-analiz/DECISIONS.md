# Kararlar ve Tasarım İlkeleri

Önce atın kendi geçmiş performansı, sonra rakiplerine göre göreli performans. Tahmin anında mevcut olmayan sonuç alanları feature olamaz. Statik token saklanmaz. Artımlı/idempotent güncelleme, WAL, unique constraints, indeksler ve kalite kontrolleri gerekir. Ana hedef tahmin; kullanıcı ROI/bahis değil, tahmin odaklı sistem istedi. Zaman bazlı split ve leakage kontrolü zorunlu.

## Kanıt seviyesi
Açık kullanıcı gereksinimleri, asistan önerileri ve sohbet içinde raporlanan testler kaynak sentezinde ayrı tutulmuştur. Öneriler kullanıcı tarafından onaylanmış/uygulanmış gibi yorumlanmamalıdır.
