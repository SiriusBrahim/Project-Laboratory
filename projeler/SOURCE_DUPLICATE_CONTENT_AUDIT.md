# Kaynak Dosyalarında Birebir İçerik Tekrarı Denetimi

**Dal:** `archive_v2`  
**Denetim tarihi:** 2026-12-30  
**Yöntem:** Git tree blob SHA-1 eşitliği. Aynı SHA, Git nesnesi düzeyinde byte-identical içeriği gösterir.

Bu rapor, aynı içeriğin farklı dosya adları altında birden fazla kez saklandığı kaynak dosyalarını listeler. Aynı içerik tekrarının bulunması tek başına gereksiz kopya veya silinebilir dosya olduğu anlamına gelmez: hash-suffixed adlar farklı Takeout/Library kaynaklarını ve toplama bağlamlarını temsil edebilir. Bu nedenle hiçbir dosya otomatik silinmemiştir.

## Özet

- 14 birebir içerik grubu.
- 4 proje kökü: Cinethos (3), İZ Game (8), Kromatik Sudoku (1), Sirius AI Haber (2).
- Silinen dosya: **0**.
- Karar: kaynak kökeni ve arşiv manifesti eşleştirilmeden kopyalar korunur.

## Cinethos — 3 grup

| SHA-1 | Aynı içeriğe sahip dosyalar |
|---|---|
| `192ca5aec534dc11e968555535374026bfea81b2` | `CineTrack-0db7ea14fdb60473.html`; `CineTrack-57e45476fa7775a9.html` |
| `4a4af178378c669be68c75f1cd7fe374e70104b6` | `CineTrack-1e24a7d85c42c659.html`; `CineTrack-f6bfee698fbbfbdd.html`; `CineTrack-f8f8bd29b342883c.html` |
| `22109de621d13690fa8530ed46d1656eb8e2ca32` | `cinetrack-core-0db7ea14fdb60473.js`; `cinetrack-core-1e24a7d85c42c659.js`; `cinetrack-core-57e45476fa7775a9.js`; `cinetrack-core-cadb2c607d199002.js`; `cinetrack-core-f6bfee698fbbfbdd.js`; `cinetrack-core-f8f8bd29b342883c.js` |

**Yorum:** Dosya adlarındaki kaynak hash ekleri farklı kaynak/indirime işaret edebilir. EXTERNAL_SOURCES tablosu her kopyanın kaynak yolunu ve SHA-256 değerini koruduğundan, adları birleştirmek veya kopyaları silmek yerine bu provenance kayıtları tutulmalıdır.

## İZ Game — 8 grup

| SHA-1 | Aynı içeriğe sahip dosyalar |
|---|---|
| `e5a83f23678b289bed90f78103982c69dc4e038f` | `LevelFactory-2f4ffd43199852f8.java`; `LevelFactory-cf6085ac25b28100.java` |
| `211c3eebce1dc99da715d9534cf677499b25ddef` | `LevelFactory-3571606b9af84107.java`; `LevelFactory-dbe84f5b7c8b1862.java` |
| `089a5c39da8a432723585a37c01ec9f70e2552e4` | `MiniMapOverlay-2f4ffd43199852f8.java`; `MiniMapOverlay-cf6085ac25b28100.java`; `MiniMapOverlay-ff7d17e2f4699b93.java` |
| `38023de1929422e0a3ecb3a28a42f364897b2329` | `MusicManager-3571606b9af84107.java`; `MusicManager-dbe84f5b7c8b1862.java` |
| `247a811bb51685f0d7fdfbed0636cd68a8aac2ed` | `Screenshot_20260601_153747_Z Labi-59e0ad70901e5703.jpg`; `Screenshot_20260601_153747_Z Labi-8b313334fee33548.jpg` |
| `1e20ca4c0136028bd38561097138ca5b4b400bda` | `SoundManager-2f4ffd43199852f8.java`; `SoundManager-cf6085ac25b28100.java`; `SoundManager-e5163080362feaa1.java`; `SoundManager-ff7d17e2f4699b93.java` |
| `11904722798278f103c7cbc8c1edde47e04ba0cb` | `ZoneData-2f4ffd43199852f8.java`; `ZoneData-cf6085ac25b28100.java` |
| `0cc901cf214e319fef007d8ced0be1f19218e734` | `ZoneData-3571606b9af84107.java`; `ZoneData-dbe84f5b7c8b1862.java` |

**Yorum:** Dosyalar farklı IDE/Takeout kaynak adlarıyla tutulmuş. Aynı bayt içeriğine rağmen farklı kaynak yolları, farklı arşiv snapshot'ları veya dışa aktarma bağlamları olabilir. Kaynak manifesti doğrulanmadan kopyalar silinmez.

## Kromatik Sudoku — 1 grup

| SHA-1 | Aynı içeriğe sahip dosyalar |
|---|---|
| `b668c2e972de6c732eb119bab5feef32e16ff5cc` | `sources/Kromatik Sudoku_260605_193059.txt`; `sources/external_sources/Kromatik Sudoku_260605_193059-62c76e214876aab9.txt` |

**Yorum:** Kök `sources/` altındaki metin ile EXTERNAL_SOURCES manifestinde listelenen dış kaynak kopyası byte-identical. İkinci kopya dış kaynak provenansını koruduğu için şimdilik tutulur; tek kanonik kopya kararı daha sonra verilebilir.

## Sirius AI Haber — 2 grup

| SHA-1 | Aynı içeriğe sahip dosyalar |
|---|---|
| `f9c8c72b0f3148aa5448d2b101860dcb0ac897e6` | `mistral supabase-56b642f3e40948fe.txt`; `mistral supabase-6a5e123d20e6939a.txt` |
| `5a197a2e492fd42800df48650239f22b451087e8` | `summarized_news_rows (1)-d6e381a110d267a0.csv`; `summarized_news_rows (1)-dcfdaa78bc7e95ae.csv` |

**Yorum:** Aynı içerik farklı kaynak hash ekleriyle saklanmış. Her iki kaynak adı ve manifest kaydı korunur; içerik tekrarını kaldırmak için ayrı kullanıcı onayı veya provenance incelemesi gerekir.

## Sonraki doğrulama

1. Her kopyanın EXTERNAL_SOURCES kaydındaki özgün relative path, kaynak dosya hash'i ve varsa tarih/snapshot bilgisi karşılaştırılmalı.
2. Aynı SHA-1 grubundaki dosyaların farklı kaynak kayıtlarına ait olduğu doğrulanırsa kopyalar korunmalı ve bu durum açıkça belgelenmeli.
3. Aynı kaynak kaydının kazara iki kez kopyalandığı kanıtlanırsa tek kanonik dosya seçilebilir; silme öncesi Git geçmişi korunmalı.


## Manifest-only duplicate references — Sirius AI Haber

The Sirius AI Haber `sources/EXTERNAL_SOURCES.md` lists three ZIP entries:
- `SiriusAIHaber-7f1fc0e1250c57fc.zip`
- `SiriusAIHaber-d6e381a110d267a0.zip`
- `SiriusAIHaber-dcfdaa78bc7e95ae.zip`

All three manifest rows report 58,961,468 bytes and the same SHA-256 `49a0b69ad5aaa962b9526495d01aa9cf9e219a4342c5857c8bc060d1423a348e`. However, none of the three destination files exists in the current GitHub tree; only the manifest rows exist. These are **not** part of the 14 byte-identical groups measured from committed Git blobs. Their Library/source availability was not independently re-fetched in this pass. The manifest now marks them as pending/unuploaded rather than present files.
