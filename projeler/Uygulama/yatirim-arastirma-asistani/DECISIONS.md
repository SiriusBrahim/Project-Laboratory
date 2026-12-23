# Kararlar ve Tasarım İlkeleri

Data pipeline ve scoring korunmalı. Decision Engine + Conversational Layer eklenmeli. Toplam skor teknik/temel/sentiment/makro katkılarına ayrılmalı. Kullanıcı risk, vade, sektör ve portföy bağlamı ancak kullanıcı kontrolüyle taşınmalı. Dinamik skor ağırlıkları backtest edilmeden üretime alınmamalı. Otomatik al/sat kararı yok.

## Kanıt seviyesi
Açık kullanıcı gereksinimleri, asistan önerileri ve sohbet içinde raporlanan testler kaynak sentezinde ayrı tutulmuştur. Öneriler kullanıcı tarafından onaylanmış/uygulanmış gibi yorumlanmamalıdır.
