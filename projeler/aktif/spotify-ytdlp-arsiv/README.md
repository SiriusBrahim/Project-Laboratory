# Spotify & yt-dlp Arşivleme Pipeline'ı

- **Tür:** Python veri toplama ve medya arşivleme otomasyonu
- **Durum:** Önceki envanterde tamamlanmış olarak kayıtlı; güncel çalıştırılabilir kaynak kodu bu merkezi depoda bulunmuyor.
- **Kapsam:** Büyük Spotify çalma listelerinin metadata envanterini çıkarma, eşleşen medya kaynaklarını çözümleme ve yerel arşivleme.

## Amaç

Spotify listelerindeki parçaları tek tek elle takip etmek yerine, toplu bir iş akışıyla metadata ve arşiv kayıtlarını düzenli biçimde elde etmek. Önceki proje notlarında 7.277 parçalık liste ölçeği belirtilmiştir; bu sayı tarihsel kapsam notudur, güncel Spotify hesabı verisi olarak değerlendirilmemelidir.

## Konuşmalardan Aktarılan Özellikler

- Spotify API ve/veya izinli web metadata kaynaklarından parça adı, sanatçı, albüm ve kimlik bilgilerini toplama.
- `yt-dlp` ile kaynak eşleştirme ve indirme kuyruğu.
- İndirme durumunu takip etme, tekrar denemeler ve hata raporu.
- ID3 metadata etiketleme ve dosya adı standardizasyonu.
- Tekrarlı kayıtları önlemek için Spotify track ID / normalize metadata tabanlı eşleştirme.
- İşlem günlüğü ve yarım kalan işten devam edebilme.

## Güvenlik ve Hukuki Sınırlar

- Spotify kimlik bilgileri ve çerezler repoya eklenmez.
- Telif hakkı ve platform kullanım koşulları gözetilir; araç yalnızca kullanıcının indirme/çoğaltma hakkına sahip olduğu içeriklerde kullanılmalıdır.
- Bu proje kaydı, Spotify'dan veya üçüncü taraflardan içerik indirme izni vermez.

## Yeniden Üretilebilirlik

Kaynak kodu bu proje klasörüne aktarılmadığı için kurulum komutu ve test durumu doğrulanmış değildir. Kaynak aktarılırken `pyproject.toml`, `.env.example`, sentetik fixture'lar, testler ve `.gitignore` eklenmelidir.

## Sonraki Adımlar

1. Eski kaynak klasörünü ve kullanılan Spotify API erişim yöntemini envanterle.
2. İndirme/metadata akışını ayrı modüllere böl.
3. Telif ve platform politikası kontrolünü README'de açık tut.
4. Dry-run modu, checksum ve idempotency testleri ekle.

## İlişkili tarihsel kaynak — Spotify Playlist Scraper

İki Gemini sohbetindeki “Spotify çalma listesini tarayıp verilerini çıkaracak bookmarks uygulaması” fikri [`sources/`](./sources/) altında; tarihsel kaynak indeksi [`sources/ARCHIVE_README.md`](./sources/ARCHIVE_README.md) dosyasında tutulur. Bu tarihsel fikir, mevcut Spotify & yt-dlp medya arşivleme pipeline'ıyla ilişkilidir; aynı ürün, aynı kod tabanı veya tamamlanmış scraper oldukları doğrulanmamıştır. İki kapsam otomatik olarak birleştirilmemiştir.
