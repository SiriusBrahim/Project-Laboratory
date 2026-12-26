# İZ GAME — IZ: Sıfır Noktası

İZ GAME, oyuncunun fiziksel duvarları ve engelleri doğrudan gördüğü; fakat mini map üzerinde labirent geometrisini değil, yalnızca yakın geçmişte yürüdüğü yön/rota izini kısa bir kuyruk olarak gördüğü 2.5D labirent oyunudur. Sohbetin ilerleyen kısmında proje adı ve anlatı kimliği **IZ: Sıfır Noktası** olarak yeniden şekillendi.

## Tasarımın çekirdeği
- Dünya, 2D üstten planlı bir labirenttir; oyuncuya raycast/2.5D perspektifle önden bakış ve derinlik hissi verilir.
- Duvarlar/engeller ana oyun görünümünde görünür. Gerçekçi duvar dokusu zorunlu değildir; tek renk/geometrik engeller yeterlidir.
- Sağ üst mini map duvarları, kapıları veya çıkışı göstermez. Oyuncu yönünü ve kısa süre yaşayan, sınırlı uzunluktaki hareket kuyruğunu gösterir.
- Oyuncunun yönünü ve geçmiş hareketini anlaması, mini map'i tam haritaya çevirmeden desteklenir.
- Kullanıcının açık düzeltmesiyle görünmez duvarlar ve görünmez labirent fikri ana tasarımdan çıkarılmıştır.

## Kaynaklar
- [Kaynak indeksi](sources/chatgpt-export-source-index.md)
- [Ayrıntılı kaynak sentezi](sources/DETAILED_SOURCE_SYNTHESIS.md)
- [Birleşik zaman çizelgesi ve karar takibi](TIMELINE_VE_KARARLAR.md)
- [Proje geçmişi](PROJECT_HISTORY.md) · [Mevcut durum](CURRENT_STATUS.md) · [Kararlar](DECISIONS.md) · [Sonraki adımlar](NEXT_STEPS.md)

Kodlama henüz bu kaynak sohbette başlamamıştır. Güncel uygulama, motor, build veya yayın durumu doğrulanmamıştır.

## Gemini + ChatGPT dışa aktarımı
- Kaynak sohbet: **5** (Gemini 4, ChatGPT 1); **132 mesaj**.
- [Birleşik dışa aktarım kaynak referansı](sources/gemini-chatgpt-export-reference.md).
