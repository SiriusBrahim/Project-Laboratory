# Cinethos / CineTrack — ChatGPT Dışa Aktarım Kaynakları

Bu indeks doğrudan ilgili sohbetleri ve yalnızca bağlam sağlayan ortak sohbetleri ayırır. UUID'ler, yüklenen ChatGPT dışa aktarımındaki conversation_id alanlarıdır.

## Doğrudan proje sohbetleri

Dışa aktarım JSON'unda kimlik bazında doğrulanan mesaj kaydı sayıları aşağıda verilmiştir. Mapping düğümü sayısı, mesaj kaydı sayısından bir fazla olabilir.

- 2025-10-30 — Uygulama geliştirme sıralaması — 69039e07-5184-8328-9df0-1e1bd50c9e7b (CineTrack'in ilk temel gereksinimlerini tanımlar). — 2 mesaj
- 2026-10-25 — Kişisel öneri algoritması (1) — 6ade57be-da4c-83eb-99f5-dd10e90b2b9c — 40 mesaj
- 2026-10-27 — Kişisel öneri algoritması (2) — 6ae0b333-0528-83ed-b2b5-6947389f60d4 — 68 mesaj
- 2026-11-01 — Zevk Profili Tasarımı — 6ae74246-51e0-83eb-8152-7011ee5ad3b7 — 45 mesaj
- 2026-11-04 — Görsel Tasarım İyileştirme — 6aebbcd5-2efc-83eb-a759-1a7bc6bd0793 — 12 mesaj
- 2026-11-08 — Uygulama İnceleme Raporu — 6af0cf5c-761c-83ed-81be-864273a00453 — 30 mesaj
- 2026-11-14 — Proje Denetimi — 6af82eef-62f4-83ed-a17b-5034e9580eb0 — 51 mesaj
- 2026-12-14 — Android_Native (2) — 6b1fc683-3690-83eb-8944-cf47994a9068 — 97 mesaj
- 2026-12-15 — Tasarım Önerileri (2) — 6b217b34-ac50-83eb-b3da-99021917d44d — 7 mesaj

- 2026-12-21 — Dalları Birleştirme — 6b2934cd-f50c-83ed-bbea-28b850c74138 — 9 mesaj

**Doğrudan ChatGPT kaynak toplamı: 10 sohbet / 361 mesaj.**

## Ortak/çapraz bağlam
- 2026-12-21 — Otomasyonları Hatırlama — 6b298c02-3c00-83eb-a975-b456cc00063a (merkezi Project-Laboratory envanterine sohbetleri taşıma ve ChatGPT Projeler alanı ile GitHub klasörlerini ayırt etme üzerine genel arşiv/otomasyon sohbeti; Cinethos ürün kaynağı değildir.)
- 2026-10-23 — Uygulama Planı — 6adbcbee-3564-83ed-b981-e7223a50cb79 (ana konusu PDF kitap parçalarının metadata/arşivlenmesi uygulamasıdır; kullanıcı yalnızca seçili “İlişki keşfi” bölümünün CineTrack'e uyarlanmasını istedi. Tam sohbet Cinethos kaynağı değildir; yalnızca seçili pasaj çapraz bağlamdır.)
- 2026-12-14 — İki Eseri Yazımda Geliştir — 6b203f99-c358-83eb-9c1a-1e13cd7ee68e
- 2026-12-16 — Ücretsiz görev limitleri (10) — 6b21d6a8-1844-83ed-b183-77b7fd1e8cd5
- 2026-12-21 — Otomasyonları Hatırlama — 6b298c02-3c00-83eb-a975-b456cc00063a (Gemini Project Review / Writing Review otomasyonlarının hatırlanması ve ChatGPT Projelerinin Project-Laboratory ile eşleştirilmesi üzerine merkezi arşiv çapraz bağlamı; Cinethos ürün kaynağı değildir.)

## Kaynak notu
2026-10-23 tarihli Uygulama Planı sohbetinin ana konusu PDF metin parçalarının anlamsal arşivlenmesidir. Kullanıcı yalnızca ilişki keşfi haritasının CineTrack'e uyarlanmasını istemiştir. Bu nedenle sohbet Kitap Parçaları Arşivi projesinin kaynağıdır; yalnızca seçili pasaj Cinethos ile çapraz bağlamdır. CineTrack'in ilk doğrudan ChatGPT gereksinim kaynağı 2025-10-30 tarihli Uygulama geliştirme sıralaması sohbetidir.

Tam mesaj gövdeleri orijinal conversations-000.json ve conversations-001.json dosyalarındadır. Bu indeks transkriptin kendisi değildir.


## Library kaynak ekleri — teknik denetim PDF'leri

Aşağıdaki dört PDF, Cinethos'un web/Android sürümleri ve master dalı için üretilmiş bağımsız denetim/yol haritası kayıtlarıdır. Binary dosyalar Library'de doğrulandı ve bu turda materialize edilerek sayfa sayısı, boyut ve SHA-256 kontrolü yapıldı; hiçbiri GitHub'a binary olarak yüklenmedi.

- `Cinethos master — Teknik, Mimari ve Ürün Denetim Raporu (copy).PDF` — 20.11.2026; 15 sayfa; 813,483 byte; SHA-256 `ff74abbc3d8c2c49f63891985352cbddb4553f7f7226600aadcdf4b8a8c0cea6`; Library `libfile_610c1518bb6081919d1f78ad189f2770`.
- `Qwen ve mistral.pdf` — 21.11.2026 tarihli Cinethos master branch QA/algoritma/UI-UX değerlendirmesi; 91 sayfa; 9,815,227 byte; SHA-256 `66507568dca229dbe7518b04aaaeaa5cd25942a183e38ae48293e9c0bcfebdc6`; Library `libfile_3ef416a81e7081919f93a4dccd1d32ea`.
- `Cinethos — HTML → Android Native Bağımsız Denetim ve Nihai Yol Haritası.PDF` — 04.12.2026; 14 sayfa; 1,218,725 byte; SHA-256 `e4d305a3fdbb24a4240fc2b371e80055ad8615988e2fea031bbc3e4996b101ca`; Library `libfile_b563bea9fb8481919cf2a02b5786a602`.
- `Cinethos HTML–Android Çapraz Denetim Raporu (5 Aralık 2026).pdf` — 05.12.2026; 10 sayfa; 499,544 byte; SHA-256 `a72dd88462de711b38a613636d24181338709b7aed54f570e20232afc00bf57c`; Library `libfile_48576f67dad081919e94560d2f00cbe3`.


## Library görsel ekleri — arayüz ve senkronizasyon kanıtları

Beş ekran görüntüsü Library'den materialize edildi; gerçek boyut, format ve SHA-256 doğrulandı. Görsellerde kimlik doğrulama/ortam ayarı ekranları ve özel depo senkronizasyon hataları yer aldığından indeks bunları yalnızca işlevsel kapsamıyla tanımlar; gizli değerler veya hassas yapılandırma ayrıntıları aktarılmaz. Binary dosyalar GitHub'a yüklenmedi.

- `Ekran görüntüsü 2026-10-25 222510.png` — 661×526 PNG; 58,993 byte; SHA-256 `9b1d47f676d9c2811b26e12ae2b63919fd7578c21abf7fde552942d21ceb0f99`; Library `libfile_dc869751913c81919b83330cda2df891`; environment configuration UI.
- `Ekran görüntüsü 2026-10-27 172011.png` — 1183×713 PNG; 201,168 byte; SHA-256 `6426107345c320019532f9ba407a952f70a505b4409758cb646f8b171520f2f2`; Library `libfile_018477473790819189c8eabdb98d3dbc`; two-way sync failure and local/remote data counts.
- `Ekran görüntüsü 2026-10-27 183324.png` — 1444×883 PNG; 187,270 byte; SHA-256 `804b8e4c189448c01ab236f30415fef37fd7daa8003068ce3fb63734201a6a5f`; Library `libfile_57057302bd9881919190a9ddfe672a08`; GitHub Actions workflow run history.
- `Ekran görüntüsü 2026-10-28 182842.png` — 687×682 PNG; 135,518 byte; SHA-256 `86513401ead04e97b6665d3b777422c2b1ac4da9f0e2d3e328dd372528952587`; Library `libfile_91ac1b355498819199463a882dc72892`; sync authorization failure and privacy configuration warning.
- `Ekran görüntüsü 2026-10-28 194744.png` — 723×687 PNG; 130,781 byte; SHA-256 `291137162705ae1a826f4c0f0371f9ca80f604a3dcb3356e874ac1c8cd7a662b`; Library `libfile_17993529c51c81919c794e308f983751`; authentication failure and public/private sync permission explanation.
