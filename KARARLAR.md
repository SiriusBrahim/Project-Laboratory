# KARARLAR.md — Otomasyon sistemi

Bu dosya yalnızca karara bağlanmış ve kaynağı belirtilmiş kararları tutar. AI önerileri veya açık kullanıcı kararları onaylanmış karar gibi yazılmaz.

## Onaylanmış çalışma ilkeleri

| ID | Tarih | Karar | Kaynak / durum |
|---|---|---|---|
| AUTO-001 | 2026-12-13 | Gemini değerlendirme, ChatGPT denetim/iyileştirme, kullanıcı nihai karar ve uygulama yetkisi sahibidir. | Kullanıcının otomasyon iyileştirmelerini uygulama talebi; geçerli |
| AUTO-002 | 2026-12-13 | Gemini ve ChatGPT ayrı durum dosyalarına yazar; diğer tarafın sahiplik dosyasını değiştirmez. | Mevcut depo protokolü; geçerli |
| AUTO-003 | 2026-12-13 | PR'lar otomatik birleştirilmez veya kapatılmaz. | Kullanıcının açık çalışma sınırı; geçerli |
| AUTO-004 | 2026-12-13 | PR #2 ve #3 korunur; bu iyileştirme PR'ı bu PR'ları değiştirmez. | Mevcut kullanıcı talimatı; geçerli |
| AUTO-005 | 2026-12-13 | Duraklatılmış ChatGPT görevleri kullanıcı açıkça istemedikçe etkinleştirilmez. | Mevcut kullanıcı talimatı; geçerli |
| AUTO-006 | 2026-12-13 | Project-Laboratory dışındaki depolara açık depo + görev yetkisi olmadan erişilmez/yazılmaz. | AGENTS.md ve mevcut yetki sınırı; geçerli |
| AUTO-007 | 2026-12-13 | Eser bazlı devir numarası sistemi korunur; Gemini tüketim state'i kendi dosyasında tutulur. | Mevcut protokol ve değerlendirme; geçerli |

## Uygulama tercihleri — bu PR ile önerilen

| ID | Tarih | Tercih | Gerekçe |
|---|---|---|---|
| AUTO-101 | 2026-12-13 | Gemini proje taraması günlük 09.00 Türkiye saatine indirildi. | İkinci günlük Gemini çağrısının kota/çakışma maliyetini azaltmak |
| AUTO-102 | 2026-12-13 | Gemini yazarlık iki günlük döngüde 21.00'de kalır. | Proje taramasının ikinci 21.00 çalışması kaldırıldı |
| AUTO-103 | 2026-12-13 | Workflow'lar çalışma özeti ve 90 günlük run artifact'i üretir. | Çalışma sonucu ile schedule tanımını ayırmak |
| AUTO-104 | 2026-12-13 | Manuel workflow_dispatch için force_review girdisi eklenir. | API/PR yolunu elle sınayabilmek |

## Açık / uygulanmamış kararlar

- ChatGPT yazarlık görevinin sonraki çalışma tarihi 2026-12-21 görünmektedir; beklenen 2026-12-14 başlangıcıyla uyumsuzdur. Tekrarlayan görev aracının zamanlama kısıtları nedeniyle bu PR'da schedule değiştirilmemiştir. Kullanıcı onayı ve desteklenen esnek zamanlama seçeneği gerekir.
- GEMINI_API_KEY Secret'ının varlığı/geçerliliği ve gerçek run başarısı henüz kanıtlanmamıştır.
- Health-check Issue bildirimi PR merge edilip workflow çalıştırıldıktan sonra doğrulanmalıdır.
- Onaylı planlar için READY/ONAY dosyasının zorunlu şeması ayrıca belirlenmelidir; kodlama görevi duraklatılmıştır.
- Aylık maliyet/token metrikleri henüz otomatik toplanmamaktadır.