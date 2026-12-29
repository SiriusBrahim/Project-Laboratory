# Kitap Parçaları Arşivleme Uygulaması

Yaklaşık 1.000 PDF kitap parçasına teknik ve anlamsal kimlik kazandırmayı; doğal dilde arama, ortak kavram, benzer metin ve karşıt fikir keşfini sağlamayı hedefleyen yerel-first metin arşivi.

- Kaynak: **2 sohbet / 10 mesaj** (Gemini 1/2 mesaj; ChatGPT 1/8 mesaj); tümü 2026-10-23.
- Aşama: Ürün gereksinimi ve mimari taslak.

## Kaynak temelli kapsam
Teknik metadata, anlamsal kimlik, analiz motoru, ilişki keşfi ve CineTrack'e uyarlanabilecek ayrı bir film ilişkileri fikri konuşulmuştur. Python + PyQt6 önerisi tasarım düzeyindedir; PDF koleksiyonunun işlendiği veya uygulamanın çalıştığı doğrulanmamıştır.

## İlişkili fakat ayrı iş akışları

- [Outlook E-posta Arşivleme](../outlook-eposta-arsivleme/) kullanıcının e-postalarından kitap parçalarını TXT/PDF olarak elde etme ve klasörleme/ön işleme hattıdır. 23.10.2026 tarihli bu uygulamanın başlangıç sohbeti, parçaların e-posta arşivinden geldiğini belirtir. Outlook arşivi olası veri kaynağıdır; bu uygulamanın modülü veya otomatik entegrasyonu olduğu kanıtlanmamıştır.
- [PDF–EPUB Dönüştürücü](../pdf-epub-donusturucu/) PDF/görsel dosyasından EPUB üretir; bu projenin metadata ve semantik keşif işlevleriyle aynı ürün değildir.
- CineTrack'e aktarım, film ilişkileri için ayrı uyarlamadır; kitap PDF arşivinin CineTrack'e taşınması değildir.
- Son Kitap / Sarı Romanı içindeki yazarlık/yayınlama çalışmaları ayrı tutulur.

## Belgeler
- PROJECT_HISTORY.md · CURRENT_STATUS.md · DECISIONS.md · NEXT_STEPS.md
- TIMELINE_VE_KARARLAR.md · sources/DETAILED_SOURCE_SYNTHESIS.md
- sources/chatgpt-export-source-index.md · sources/gemini-chatgpt-export-reference.md