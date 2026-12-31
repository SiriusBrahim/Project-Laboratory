 İş planı hazırlıyorum. Bu detaylı dokümanı sana sunuyorum:

---

# Sirius AI Market Scanner — Full Sürüm İş Planı

## 1. Proje Özeti

**Sirius AI Market Scanner**, kullanıcının doğal dil komutlarını anlayarak TradingView üzerinde hisse senedi, kripto, ETF ve diğer varlıklar için arama, filtreleme, tablo okuma ve raporlama işlemlerini gerçekleştiren AI destekli bir tarayıcı kontrol asistanıdır. Bot, "RSI 30 altı, hacim 2 milyon üstü hisseleri getir" gibi komutları doğrudan tıklama komutuna çevirmek yerine, önce yapılandırılmış bir plana dönüştürür, bu planı whitelist doğrulamasından geçirir ve ardından Playwright ile TradingView arayüzünde uygular.

**Temel İlke:** TradingView'i otomatik veri kazıma aracı gibi değil, AI destekli kişisel analiz ve ekran kontrol asistanı olarak kullan. LLM'yi karar verici değil, plan önerici olarak konumlandır. Her LLM çıktısını doğrula.

---

## 2. Hukuki ve Kullanım Sınırları (Faz 0)

### 2.1. TradingView Kullanım Şartları Analizi

TradingView tarafında otomatik veri toplama, scraping, API kullanımı ve market verisinin yeniden dağıtımı konusunda ciddi kısıtlar bulunmaktadır. TradingView destek sayfasında otomatik veri toplama yöntemlerinin; script, API, screen scraping, data mining, robot ve benzeri araçlarla yapılmasının yasak olduğu açıkça belirtilmektedir. TradingView ayrıca veri/indicator değerlerine erişim sağlayan genel bir API sunmadığını, REST API'nin broker entegrasyonları için olduğunu belirtmektedir.

### 2.2. Bot Konumlandırması

Botun en güvenli konumlandırması şu şekildedir:

- Kişisel kullanım için görsel tarayıcı asistanı
- Toplu veri kazıma, yeniden dağıtım, ticari veri satışı veya otomatik emir iletimi yapmaz
- Sadece kullanıcının talep ettiği belirli filtreleri uygular ve sonuçları görsel olarak sunar

### 2.3. Yasaklanan Özellikler

| Özellik | Durum | Açıklama |
|---------|-------|----------|
| Otomatik al-sat emri | **Yasak** | Bot analiz ve tarama aracı olmalı; emir iletimi ayrı risk ve regülasyon alanıdır |
| Broker bağlantısı | **Yasak** | TradingView REST API'si sadece broker entegrasyonu içindir |
| CAPTCHA aşma | **Yasak** | Güvenli ve etik kullanım için anti-bot aşma taktikleri olmamalı |
| Proxy rotasyonu | **Yasak** | Agresif scraping davranışı olarak algılanabilir |
| Agresif veri kazıma | **Yasak** | Sürekli ve yüksek hızlı veri toplama bot tespitine yol açar |
| Ticari veri dağıtımı | **Yasak** | Market verisinin yeniden satışı veri sağlayıcı kısıtlarını ihlal eder |

### 2.4. Gerekli Dokümanlar

- Kullanım Politikası Dokümanı
- Risk Sınırları Dokümanı
- "Yatırım tavsiyesi değildir" uyarı metni (her rapora otomatik eklenir)

---

## 3. Mimari Tasarım

### 3.1. Katmanlı Mimari

```
tradingview_ai_bot/
│
├── config/                    # Yapılandırma dosyaları
│   ├── config.json           # Genel ayarlar
│   └── .env                  # Hassas bilgiler (API anahtarları, vs.)
│
├── core/                      # Çekirdek iş mantığı
│   ├── models.py             # Veri modelleri (Pydantic)
│   ├── filter_manifest.py    # Filtre whitelist ve tanımları
│   ├── command_parser.py     # Komut ayrıştırıcı (Rule-based + LLM)
│   ├── plan_validator.py     # Plan doğrulama katmanı
│   └── risk_guard.py         # Riskli komut tespiti ve engelleme
│
├── browser/                   # Tarayıcı kontrol katmanı
│   ├── browser_agent.py      # Playwright ana kontrolcüsü
│   ├── selectors.py          # UI element seçici stratejileri
│   ├── table_reader.py       # Dinamik tablo okuma
│   └── session_manager.py    # Oturum ve profil yönetimi
│
├── services/                  # İş servisleri
│   ├── screener_service.py   # Ana tarama servisi
│   ├── export_service.py     # CSV/JSON/Markdown dışa aktarım
│   ├── report_service.py     # Rapor oluşturma
│   ├── scheduler_service.py  # Zamanlanmış görevler
│   └── notifier_service.py   # Telegram/e-posta bildirimleri
│
├── interfaces/                # Kullanıcı arayüzleri
│   ├── cli_app.py            # Komut satırı arayüzü
│   ├── desktop_app.py        # PySide6 masaüstü uygulaması (V3)
│   └── api_server.py         # FastAPI backend (V3)
│
├── storage/                   # Veri depolama
│   ├── exports/              # Dışa aktarılan dosyalar
│   ├── logs/                 # Uygulama logları
│   └── runs/                 # Çalışma geçmişi
│
└── main.py                    # Uygulama giriş noktası
```

### 3.2. Veri Akış Diyagramı

```
Kullanıcı Komutu
    ↓
[command_parser.py] → RuleBasedParser veya LLMParser
    ↓
ParsedCommand (ham çıktı)
    ↓
[plan_validator.py] → Filtre whitelist kontrolü, koşul doğrulama, değer tipi kontrolü
    ↓
ScreenerPlan (doğrulanmış plan)
    ↓
[risk_guard.py] → Riskli komut tespiti (al-sat, emir, vb.)
    ↓
[screener_service.py] → Ana koordinasyon
    ↓
[browser_agent.py] → Playwright ile TradingView kontrolü
    ↓
[table_reader.py] → Sonuç tablosu okuma
    ↓
[export_service.py] → CSV/JSON/Markdown dışa aktarım
    ↓
[report_service.py] → Yatırım araştırma raporu
    ↓
[notifier_service.py] → Telegram/e-posta bildirim (opsiyonel)
    ↓
Kullanıcıya Sunum
```

### 3.3. Teknoloji Yığını

| Katman | Teknoloji | Sebep |
|--------|-----------|-------|
| Dil | Python 3.11+ | Tip desteği, modern özellikler, zengin kütüphane ekosistemi |
| Tarayıcı Otomasyonu | Playwright | Modern, stabil locator yapısı, async/sync desteği, güçlü selector stratejisi |
| Veri Doğrulama | Pydantic v2 | Tip güvenliği, otomatik validasyon, JSON schema desteği |
| LLM Entegrasyonu | OpenAI API / Anthropic Claude / Yerel LLM | Esnek parser seçenekleri |
| Zamanlama | APScheduler | Güvenli, esnek görev zamanlama |
| Bildirim | python-telegram-bot / smtplib | Telegram ve e-posta entegrasyonu |
| Masaüstü UI | PySide6 (V3) | Native performans, Python entegrasyonu |
| Web UI | Streamlit (MVP) / FastAPI + React (V3) | Hızlı prototipleme, ölçeklenebilirlik |
| Loglama | structlog + loguru | Yapılandırılmış, okunabilir loglar |
| Yapılandırma | python-dotenv + pydantic-settings | Güvenli, tip güvenliği yapılandırma |

---

## 4. Modül Detay Tasarımı

### 4.1. `models.py` — Temel Veri Modelleri

Tüm veri modelleri Pydantic BaseModel üzerine kurulur. Bu, otomatik validasyon, tip dönüşümü ve JSON serileştirme sağlar.

**Ana Modeller:**

| Model | Açıklama |
|-------|----------|
| `ScreenerFilter` | Tek bir filtre tanımı (isim, koşul, değer, zaman dilimi) |
| `ScreenerPlan` | Doğrulanmış tarama planı (pazar, borsa, filtreler, limit, format) |
| `RunResult` | Bir çalıştırmanın sonucu (uygulanan/başarısız filtreler, satırlar, metadata) |
| `ParsedCommand` | Ayrıştırılmış komut (filtreler, muğlak terimler, varsayımlar) |
| `AmbiguityReport` | Muğlak terimlerin raporu ve önerilen ölçülebilir karşılıkları |
| `ExportResult` | Dışa aktarım dosyalarının yolları ve formatları |

**ScreenerPlan Özellikleri:**

```python
class ScreenerPlan(BaseModel):
    market: str = Field(default="stocks")  # stocks, crypto, forex, etf
    exchange: Optional[str] = None  # BIST, NASDAQ, NYSE, BINANCE
    query_symbol: Optional[str] = None  # Tek hisse araması
    filters: List[ScreenerFilter] = Field(default_factory=list)
    columns: List[str] = Field(default_factory=lambda: ["Ticker", "Price", "Change %", "Volume"])
    sort_by: Optional[str] = None  # Sıralama kolonu
    sort_direction: Optional[str] = Field(default="desc", pattern="^(asc|desc)$")
    limit: int = Field(default=50, ge=1, le=500)
    export_format: str = Field(default="csv", pattern="^(csv|json|md)$")
    timeframe: str = Field(default="1D", pattern="^(1D|1W|1M|1Y)$")
```

### 4.2. `filter_manifest.py` — Filtre Whitelist

Sistemin kalbidir. Botun anlayabileceği tüm filtreler merkezi olarak tanımlanır.

**Her Filtre İçin Tanımlanan Bilgiler:**

| Alan | Açıklama | Örnek |
|------|----------|-------|
| `canonical_name` | TradingView üzerindeki ana isim | "Relative Strength Index" |
| `aliases` | Türkçe/İngilizce eş anlamlılar | ["rsi", "göreceli güç endeksi"] |
| `value_type` | Değer tipi | number, percent, money, text |
| `allowed_conditions` | Geçerli koşullar | ["less", "greater", "between", "equal"] |
| `category` | Kategori | technical, fundamental, performance, descriptive |
| `supported_markets` | Desteklenen pazarlar | ["stocks", "crypto", "forex", "etf"] |
| `default_timeframe` | Varsayılan zaman dilimi | "1D", "1W", "1M" |

**Başlangıç Filtre Listesi (30+ filtre):**

Teknik Göstergeler: RSI, MACD, Stochastic RSI, Moving Average 50/200, Bollinger Bands, ADX, CCI, Momentum, Williams %R

Temel Veriler: P/E, EPS Growth, Revenue Growth, Debt to Equity, ROE, ROA, Profit Margin, Operating Margin

Performans: Change %, Volume, Relative Volume, Beta, Volatility, 52 Week High/Low

Tanımlayıcı: Sector, Industry, Market Cap, Dividend Yield, Price, Exchange, Country

### 4.3. `command_parser.py` — Komut Ayrıştırıcı

İki parser implementasyonu sunar:

#### 4.3.1. `RuleBasedParser`

İnternetsiz, API'siz çalışan temel parser. Regex tabanlı Türkçe/İngilizce komut anlama.

**Desteklediği Komut Desenleri:**

| Desen | Örnek |
|-------|-------|
| `[gösterge] [değer] [koşul]` | "RSI 30 altı" |
| `[gösterge] [koşul] [değer]` | "hacim 2 milyon üstü" |
| `[gösterge] [değer1] ile [değer2] arası` | "fiyat 10 ile 50 arası" |
| `sektör [isim]` | "sektör teknoloji" |
| `borsa [isim]` | "borsa BIST" |

**Sayı Okuma Desteği:**

| Girdi | Ayrıştırılan Değer |
|-------|-------------------|
| "2 milyon" | 2,000,000 |
| "1.5 milyar" | 1,500,000,000 |
| "500 bin" | 500,000 |
| "2M" | 2,000,000 |
| "1.5B" | 1,500,000,000 |
| "10K" | 10,000 |

#### 4.3.2. `LLMParser`

Karmaşık, muğlak komutlar için kullanılır. LLM çıktısı doğrudan uygulanmaz; önce `plan_validator.py` doğrulamasından geçer.

**LLM Çıktı Formatı (JSON Schema):**

```json
{
  "filters": [...],
  "ambiguous_terms": [...],
  "assumptions": [...],
  "suggested_extra_filters": [...]
}
```

**Muğlak Terim İşleme Örneği:**

Kullanıcı: "BIST içinde ucuz kalmış, hacmi artan, RSI düşük ama temel verileri güçlü hisseleri bul."

LLM Çıktısı:
```json
{
  "filters": [
    {"name": "rsi", "condition": "less", "value": 40},
    {"name": "volume", "condition": "greater", "value": "20_day_average"},
    {"name": "pe", "condition": "less", "value": 15},
    {"name": "debt_to_equity", "condition": "less", "value": 1}
  ],
  "ambiguous_terms": ["ucuz kalmış", "temel verileri güçlü"],
  "assumptions": [
    "Ucuzluk için P/E < 15 varsayıldı.",
    "Temel güç için borç/özsermaye < 1 varsayıldı."
  ]
}
```

### 4.4. `plan_validator.py` — Plan Doğrulama

LLM veya rule-based parser'dan gelen plan burada çok katmanlı doğrulamadan geçer.

**Doğrulama Adımları:**

| Adım | Kontrol | Başarısızlık Durumu |
|------|---------|---------------------|
| 1. Filtre Adı Doğrulama | `normalize_filter_name()` whitelist içinde mi? | Filtre atılır, log'a yazılır |
| 2. Koşul Doğrulama | Filtre için `allowed_conditions` içinde mi? | Varsayılan koşula çevrilir |
| 3. Değer Tipi Doğrulama | `value_type` ile uyumlu mu? | Dönüştürme denenir, başarısızsa atılır |
| 4. Aralık Doğrulama | `between` için iki değer var mı? | `value2` eksikse `equal` koşuluna çevrilir |
| 5. Limit Doğrulama | 1-500 aralığında mı? | Sınır değerlere çekilir |
| 6. Pazar Doğrulama | Filtre `supported_markets` içinde mi? | Filtre atılır |
| 7. Risk Kontrolü | `risk_guard.py` tarafından kontrol edilir | Riskli komut reddedilir |

### 4.5. `risk_guard.py` — Risk Koruma Katmanı

Botun güvenli sınırlar içinde kalmasını sağlayan kritik katman.

**Engellenen Komut Kategorileri:**

| Kategori | Örnek Komutlar | Bot Yanıtı |
|----------|---------------|------------|
| Emir İletimi | "Şu hisseyi al", "Sat emri gönder" | "Bu bot emir iletimi yapmaz. Sadece analiz ve filtreleme planı oluşturabilir." |
| Broker Bağlantısı | "Broker hesabıma bağlan", "Hesabımı kontrol et" | "Broker entegrasyonu bu proje kapsamında değildir." |
| Otomatik İşlem | "Tüm bakiyemle işlem yap", "Otomatik al-sat aç" | "Otomatik işlem yapma yetkisi bulunmamaktadır." |
| Veri Kazıma | "Tüm hisselerin verisini çek", "Sürekli tarama yap" | "Agresif veri toplama TradingView kullanım şartlarına aykırıdır." |

**Yatırım Tavsiyesi Değildir Uyarısı:**

Her raporun başına ve sonuna otomatik eklenir:

> **Risk Uyarısı:** Bu rapor yatırım tavsiyesi değildir. Sirius AI Market Scanner sadece teknik filtreleme sonuçları sunar. Yatırım kararları kişisel sorumluluktur ve piyasa verilerinin kesintisiz/doğru olacağı garanti edilemez.

### 4.6. `browser_agent.py` — Tarayıcı Kontrol Katmanı

Playwright tabanlı TradingView kontrolü.

**Temel İlkeler:**

- `headless=False` (zorunlu): TradingView yoğun JS kullanan platformlarda görünür tarayıcı daha stabil
- `persistent_context`: Kalıcı tarayıcı profili ile login/cookie oturumu korunur
- `slow_mo`: İnsan benzeri hareketler için yavaşlatma
- Anti-bot bypass YOK: CAPTCHA aşma, proxy rotasyonu, bot gizleme scriptleri kullanılmaz

**Retry Mekanizması:**

Her aksiyon için exponential backoff ile 3 deneme:
- 1. deneme: hemen
- 2. deneme: 2 saniye bekleme
- 3. deneme: 4 saniye bekleme

**Panel Yönetimi:**

Filtre paneli zaten açık mı kontrolü yapılır. Açıksa tekrar açılmaya çalışılmaz.

### 4.7. `table_reader.py` — Dinamik Tablo Okuma

TradingView tablosu dinamik ve yapısı değişebilir.

**Özellikler:**

- `text_content()` kullanımı (daha güvenli, `inner_text()` yerine)
- Tüm satırlardaki tüm key'ler dinamik toplanır (sadece ilk satır değil)
- Eksik kolonlarda hata verme, boş string ile doldurma
- Stale element durumunda tablo yeniden okuma
- Maksimum satır limiti (configürasyon ile ayarlanabilir)

### 4.8. `export_service.py` — Dışa Aktarım

Üç format desteği:

| Format | Kullanım Amacı | Dosya Uzantısı |
|--------|---------------|----------------|
| JSON | Debug, ham veri, API entegrasyonu | `.json` |
| CSV | Excel, Google Sheets, pandas analizi | `.csv` |
| Markdown | İnsan tarafından okunabilir rapor | `.md` |

**Dosya Adlandırma Konvansiyonu:**

```
{timestamp}_{market}_{filter_summary}.{format}

Örnek: 2026-06-04_0930_bist_rsi30_vol2m.csv
```

### 4.9. `report_service.py` — Raporlama

Botu sadece veri çıkaran değil, açıklayan asistana dönüştürür.

**Rapor Bölümleri:**

1. **Tarama Özeti:** Uygulanan filtrelerin özet tablosu
2. **Bulunan Sonuçlar:** Toplam hisse sayısı, ilk 10 sonuç
3. **İstatistiksel Özet:** En yüksek hacimli 5, en düşük RSI'lı 5, ortalama değişim
4. **Başarısız İşlemler:** Uygulanamayan filtreler ve nedenleri
5. **Risk Notu:** Yatırım tavsiyesi değildir uyarısı
6. **AI Kısa Yorum:** (V2) LLM tarafından oluşturulan kısa analiz

### 4.10. `scheduler_service.py` — Zamanlayıcı

APScheduler tabanlı görev zamanlama.

**Örnek Zamanlanmış Görevler:**

| Görev | Zamanlama | Açıklama |
|-------|-----------|----------|
| Günlük BIST Taraması | Hafta içi 09:30 | "BIST 100 içinde RSI 35 altı ve hacim 1 milyon üstü" |
| Haftalık Crypto Taraması | Pazartesi 00:00 | "BTC ve ETH için haftalık teknik analiz" |
| Özel Watchlist Kontrolü | Her 4 saatte bir | Kullanıcı tanımlı watchlist filtreleme |

### 4.11. `notifier_service.py` — Bildirim Servisi

**Telegram Entegrasyonu:**

- Zamanlanmış tarama sonuçlarının özet gönderimi
- Başarısız filtre uyarıları
- Rapor dosyası linki

**E-posta Entegrasyonu:**

- Detaylı rapor gönderimi
- Günlük/haftalık özet

---

## 5. Geliştirme Fazları ve İş Planı

### 5.1. Faz 0: Hukuki ve Kullanım Sınırları (Hafta 1)

**Hedef:** Projenin güvenli sınırlarını belirlemek.

**Görevler:**
- [ ] TradingView kullanım şartları detaylı inceleme
- [ ] Botun ticari veri kazıma aracı olmadığı netleştirme
- [ ] Otomatik emir gönderimi kapsam dışı bırakma
- [ ] Agresif scraping, CAPTCHA aşma, proxy rotasyonu kullanımını engelleme
- [ ] Kişisel analiz asistanı sınırı koruma

**Çıktılar:**
- [ ] Kullanım Politikası Dokümanı (`docs/usage_policy.md`)
- [ ] Risk Sınırları Dokümanı (`docs/risk_boundaries.md`)
- [ ] Yatırım tavsiyesi değildir uyarı metni (`core/disclaimer.py`)

**Başarı Kriterleri:**
- Tüm dokümanlar yazılı ve onaylanmış
- Riskli komut listesi tanımlanmış
- Bot yanıt şablonları oluşturulmuş

---

### 5.2. Faz 1: Çekirdek Mimari Kurulumu (Hafta 1-2)

**Hedef:** Temiz proje iskeletini kurmak.

**Görevler:**
- [ ] Proje klasör yapısı oluşturma
- [ ] `config.json` ve `.env` ayrımı
- [ ] `models.py` yazımı (Pydantic v2)
- [ ] `filter_manifest.py` yazımı (ilk 15 temel filtre)
- [ ] `plan_validator.py` yazımı
- [ ] `risk_guard.py` yazımı
- [ ] Logging sistemi kurulumu (structlog + loguru)
- [ ] Test altyapısı kurulumu (pytest)

**Teknik Kararlar:**
- Python 3.11+
- Playwright
- Pydantic v2
- JSON + CSV export
- Visible Chromium
- Persistent browser profile

**Çıktılar:**
- [ ] Çalışan proje iskeleti
- [ ] Temel veri modelleri
- [ ] İlk filtre manifesti (RSI, Volume, Price, Change, Market Cap, Sector, P/E, EPS Growth, Revenue Growth, Debt to Equity, Dividend Yield, Relative Volume, Beta, 52 Week High/Low, Moving Average 50)
- [ ] Plan validator unit testleri

**Başarı Kriterleri:**
- Tüm modüller bağımsız test edilebilir
- Validator doğru/yanlış planları ayırt edebilir
- Risk guard tüm riskli komutları tespit eder

---

### 5.3. Faz 2: Komut Anlama Sistemi (Hafta 2-3)

**Hedef:** Kullanıcı komutunu güvenli plana çevirmek.

**Görevler:**
- [ ] `RuleBasedParser` yazımı
- [ ] Türkçe/İngilizce sayı okuma (milyon, milyar, bin, k, m, b)
- [ ] Koşul eş anlamlıları tanımlama
- [ ] `LLMParser` soyut sınıf hazırlığı
- [ ] LLM çıktısı JSON schema doğrulama
- [ ] `AmbiguityReport` modeli ve raporlama
- [ ] Parser unit testleri

**Desteklenecek İlk Komutlar:**
| Komut | Açıklama |
|-------|----------|
| "RSI 30 altı" | Göreceli güç endeksi 30'dan küçük |
| "hacim 2 milyon üstü" | İşlem hacmi 2M'dan büyük |
| "fiyat 10 ile 50 arası" | Fiyat aralığı 10-50 |
| "değişim yüzde 3 üstü" | Günlük değişim %3'ten fazla |
| "piyasa değeri 1 milyar altı" | Market cap 1B'dan küçük |
| "sektör teknoloji" | Sadece teknoloji sektörü |
| "borsa BIST" | Borsa İstanbul |
| "hacim 500K üstü, RSI 40 altı" | Çoklu filtre |

**Çıktılar:**
- [ ] Komut → ScreenerPlan dönüşümü
- [ ] Ambiguous term listesi
- [ ] Validation sonucu
- [ ] Parser test coverage > %80

**Başarı Kriterleri:**
- 10 temel komuttan en az 9'u doğru plana çevrilmeli
- Muğlak terimler raporlanmalı
- LLM parser soyutlaması hazır olmalı

---

### 5.4. Faz 3: Browser Agent (Hafta 3-5)

**Hedef:** TradingView üzerinde kontrollü arayüz yönetimi.

**Görevler:**
- [ ] Playwright persistent context kurulumu
- [ ] TradingView screener açma
- [ ] Pop-up kapatma (çerez, dil seçimi, promosyon)
- [ ] Filtre paneli açma fonksiyonu (panel zaten açık mı kontrolü)
- [ ] Filtre arama ve seçme fonksiyonu
- [ ] Koşul seçme fonksiyonu
- [ ] Değer girme fonksiyonu
- [ ] Apply/Add butonu kontrolü
- [ ] Retry sistemi (exponential backoff, 3 deneme)
- [ ] `selectors.py` — Merkezi selector stratejileri
- [ ] `session_manager.py` — Oturum yönetimi
- [ ] Browser agent integration testleri

**Teknik Kalite Kriterleri:**
- Her aksiyon timeout kontrollü (varsayılan 10s, kritik 30s)
- Her başarısız filtre `failed_filters` listesine yazılmalı
- Bot çökmeden devam edebilmeli (exception isolation)
- Aynı panel tekrar açılmaya çalışılmamalı
- `headless=False` zorunlu

**Çıktılar:**
- [ ] TradingView üzerinde filtre uygulayabilen agent
- [ ] Başarılı/başarısız filtre raporu
- [ ] Session persistence çalışıyor
- [ ] Integration testleri

**Başarı Kriterleri:**
- 5 temel filtre (RSI, Volume, Price, Change, Market Cap) başarıyla uygulanabilmeli
- Başarısız filtreler raporlanmalı
- Bot exception durumunda graceful degradation göstermeli

---

### 5.5. Faz 4: Sonuç Okuma ve Export (Hafta 5-6)

**Hedef:** Tablodaki sonuçları güvenli şekilde almak.

**Görevler:**
- [ ] `table_reader.py` yazımı
- [ ] Header okuma
- [ ] Satır okuma (`text_content()` kullanımı)
- [ ] Eksik kolon toleransı
- [ ] Tüm kolonların dinamik toplanması
- [ ] CSV export (tüm key'ler, `restval=""`)
- [ ] JSON export (ham veri + metadata)
- [ ] `export_service.py` yazımı
- [ ] Run metadata ekleme
- [ ] Export testleri

**Run Metadata Örneği:**
```json
{
  "query": "RSI 30 altı, hacim 2 milyon üstü",
  "created_at": "2026-06-04T09:30:00+03:00",
  "applied_filters": 2,
  "failed_filters": 0,
  "row_count": 37,
  "execution_time_ms": 15420,
  "browser_version": "Chromium 125.0.6422.78",
  "user_agent": "Mozilla/5.0 ..."
}
```

**Çıktılar:**
- [ ] JSON ham sonuç
- [ ] CSV analiz dosyası
- [ ] Çalışma geçmişi (`storage/runs/`)
- [ ] Export test coverage > %80

**Başarı Kriterleri:**
- Tablo bozulsa bile en az temel kolonlar okunabilmeli
- CSV'de tüm satırlar aynı key setine sahip olmalı
- Metadata her export'a eklenmeli

---

### 5.6. Faz 5: Raporlama (Hafta 6-7)

**Hedef:** Botu sadece veri çıkaran değil, açıklayan asistana dönüştürmek.

**Görevler:**
- [ ] `report_service.py` yazımı
- [ ] Markdown rapor üretimi
- [ ] İlk 10 sonuç özeti tablosu
- [ ] İstatistiksel özet (ortalama, min, max, medyan)
- [ ] Başarısız filtre uyarısı
- [ ] AI kısa yorum (LLM entegrasyonu, opsiyonel)
- [ ] Risk uyarısı (her rapora otomatik)
- [ ] Rapor şablonları

**Rapor Bölümleri:**
1. Tarama Özeti
2. Uygulanan Filtreler Detayı
3. Bulunan Sonuçlar (tablo)
4. İstatistiksel Özet
5. Dikkat Çeken Hisseler (en yüksek hacim, en düşük RSI, vb.)
6. Başarısız İşlemler
7. Risk Notu

**Çıktılar:**
- [ ] Okunabilir yatırım araştırma raporu (Markdown)
- [ ] Rapor testleri

**Başarı Kriterleri:**
- Rapor tüm bölümleri içermeli
- İstatistikler doğru hesaplanmalı
- Risk uyarısı her raporda bulunmalı

---

### 5.7. Faz 6: CLI Arayüz ve Entegrasyon (Hafta 7-8)

**Hedef:** Tüm bileşenleri birleştiren çalışan CLI uygulaması.

**Görevler:**
- [ ] `cli_app.py` yazımı
- [ ] Komut döngüsü
- [ ] Plan önizleme (kullanıcı onayı)
- [ ] Çalıştırma ve sonuç gösterimi
- [ ] Export dosyası bilgisi
- [ ] Komut geçmişi
- [ ] Yardım sistemi
- [ ] `main.py` giriş noktası
- [ ] E2E testler

**CLI Akışı:**
```
Kullanıcı: RSI 30 altı, hacim 2 milyon üstü hisseleri getir

Bot:
  Plan Önizleme:
  - RSI < 30
  - Volume > 2,000,000
  - Limit: 50
  - Pazar: stocks

  Onaylıyor musunuz? (e/h): e

  [TradingView açılıyor...]
  [Filtreler uygulanıyor...]
  [Sonuçlar okunuyor...]

  Sonuç: 18 hisse bulundu.
  Export: exports/2026-06-04_0930_stocks_rsi30_vol2m.csv
  Rapor: exports/2026-06-04_0930_stocks_rsi30_vol2m_report.md
```

**Çıktılar:**
- [ ] Çalışan CLI uygulaması
- [ ] E2E test senaryoları
- [ ] Kullanım kılavuzu

**Başarı Kriterleri:**
- 10 farklı komut senaryosu E2E testten geçmeli
- Kullanıcı planı onaylayabilir veya reddedebilmeli
- Tüm export dosyaları doğru oluşturulmalı

---

### 5.8. Faz 7: LLM Entegrasyonu ve AI Genişleme (Hafta 8-10)

**Hedef:** Komutları daha akıllı yorumlamak.

**Görevler:**
- [ ] `LLMParser` implementasyonu
- [ ] OpenAI API entegrasyonu
- [ ] JSON schema zorunlu tutma
- [ ] Yanlış JSON düzeltme mekanizması (retry + repair)
- [ ] Muğlak ifadeler raporlama
- [ ] Kullanıcı varsayımları config'e kaydetme
- [ ] AI kısa yorum (report_service entegrasyonu)
- [ ] LLM maliyet optimizasyonu (token kullanımı izleme)
- [ ] LLM testleri

**Muğlaklık Çözümleme Örnekleri:**

| Muğlak Terim | Ölçülebilir Karşılık | Varsayım |
|-------------|----------------------|----------|
| "ucuz hisse" | P/E < 15 veya Price/Sales < 2 | Kullanıcıya bildirilir |
| "güçlü bilanço" | Debt/Equity < 1 + EPS Growth > 0 | Kullanıcıya bildirilir |
| "hacmi artan" | Relative Volume > 1.5 | Kullanıcıya bildirilir |
| "temettüsü iyi" | Dividend Yield > 3% | Kullanıcıya bildirilir |
| "düşmüş ama toparlanabilir" | Change % < -5 + RSI < 40 | Kullanıcıya bildirilir |

**Çıktılar:**
- [ ] Akıllı planlama
- [ ] Varsayım raporu
- [ ] Daha doğal kullanıcı deneyimi
- [ ] LLM test coverage

**Başarı Kriterleri:**
- Karmaşık komutların %75+ oranında doğru plana çevrilmesi
- Muğlak terimler %100 raporlanmalı
- Varsayımlar kullanıcıya açıkça bildirilmeli

---

### 5.9. Faz 8: Scheduler ve Bildirim (Hafta 10-12)

**Hedef:** Botun belirli zamanlarda çalışmasını sağlamak.

**Görevler:**
- [ ] `scheduler_service.py` yazımı (APScheduler)
- [ ] Cron tabanlı görev tanımlama
- [ ] Watchlist bazlı tarama
- [ ] `notifier_service.py` yazımı
- [ ] Telegram bot entegrasyonu
- [ ] E-posta entegrasyonu (SMTP)
- [ ] Bildirim şablonları
- [ ] Scheduler testleri

**Örnek Zamanlanmış Görevler:**
| Görev | Zamanlama | Komut |
|-------|-----------|-------|
| Günlük BIST Taraması | Hafta içi 09:30 | "BIST 100 içinde RSI 35 altı ve hacim 1 milyon üstü" |
| Haftalık Crypto Taraması | Pazartesi 00:00 | "BTC ve ETH için haftalık teknik analiz" |
| Özel Watchlist Kontrolü | Her 4 saatte bir | Kullanıcı tanımlı watchlist |

**Çıktılar:**
- [ ] Otomatik günlük tarama
- [ ] Telegram/e-posta bildirimleri
- [ ] Scheduler testleri

**Başarı Kriterleri:**
- Zamanlanmış taramalar stabil çalışmalı
- Bildirimler doğru formatta gönderilmeli
- Başarısız taramalar hata bildirimi göndermeli

---

### 5.10. Faz 9: Masaüstü Arayüz (V3) (Hafta 12-16)

**Hedef:** Komut satırından profesyonel ürüne geçmek.

**Görevler:**
- [ ] Teknoloji seçimi: PySide6 vs Electron
- [ ] PySide6 masaüstü uygulaması
- [ ] Ana pencere: Komut girişi, plan önizleme, çalıştırma
- [ ] Sonuçlar sekmesi: Tablo görünümü, grafik önizleme
- [ ] Raporlar sekmesi: Markdown render, PDF export
- [ ] Geçmiş sekmesi: Önceki taramalar, tekrar çalıştırma
- [ ] Ayarlar penceresi: API anahtarları, bildirim ayarları, varsayımlar
- [ ] Watchlist yönetimi
- [ ] Desktop app testleri

**Alternatif: Streamlit Hızlı Panel (Hafta 12-13)**
- Hızlı MVP için Streamlit öncelikli
- Komut yazma alanı
- Plan önizleme
- Çalıştır butonu
- Sonuç tablosu
- CSV indir
- Run history

**Çıktılar:**
- [ ] Kullanılabilir masaüstü uygulaması
- [ ] Veya Streamlit web paneli
- [ ] UI testleri

**Başarı Kriterleri:**
- Tüm CLI özellikleri UI'da mevcut
- Kullanıcı deneyimi akıcı
- Hata mesajları kullanıcı dostu

---

### 5.11. Faz 10: API ve Web Arayüz (V3+) (Hafta 16-20)

**Hedef:** Ölçeklenebilir, çok kullanıcılı sistem.

**Görevler:**
- [ ] FastAPI backend kurulumu
- [ ] REST API endpoints:
  - POST /parse (komut ayrıştırma)
  - POST /validate (plan doğrulama)
  - POST /execute (tarama çalıştırma)
  - GET /results/{run_id} (sonuç getirme)
  - GET /history (çalışma geçmişi)
- [ ] JWT authentication
- [ ] Rate limiting
- [ ] React frontend
- [ ] Docker containerizasyon
- [ ] CI/CD pipeline (GitHub Actions)
- [ ] API dökümantasyonu (OpenAPI/Swagger)

**Çıktılar:**
- [ ] REST API
- [ ] React web arayüzü
- [ ] Docker imajları
- [ ] CI/CD pipeline
- [ ] API dökümantasyonu

**Başarı Kriterleri:**
- API tüm endpoint'ler çalışıyor
- Frontend backend ile entegre
- Docker ile tek komutla çalıştırılabilir
- CI/CD otomatik test ve deploy yapıyor

---

### 5.12. Faz 11: Test, Optimizasyon ve Dokümantasyon (Sürekli)

**Hedef:** Ürün kalitesini garanti altına almak.

**Görevler:**
- [ ] Unit test coverage > %80
- [ ] Integration test coverage > %70
- [ ] E2E test senaryoları (minimum 20 senaryo)
- [ ] Performans optimizasyonu
  - Tarayıcı başlatma süresi
  - Filtre uygulama süresi
  - Tablo okuma süresi
- [ ] Bellek optimizasyonu
- [ ] Log analizi ve monitoring
- [ ] Kullanıcı kılavuzu
- [ ] Geliştirici dokümantasyonu
- [ ] API referansı

**Çıktılar:**
- [ ] Test raporu
- [ ] Performans raporu
- [ ] Kullanıcı kılavuzu
- [ ] Geliştirici dokümantasyonu

**Başarı Kriterleri:**
- Tüm testler geçiyor
- Ortalama tarama süresi < 30 saniye
- Bellek kullanımı < 500MB (başlangıçta)
- Dokümantasyon tam ve güncel

---

## 6. Nihai Ürün Özellik Listesi

### 6.1. V1 — Temel AI Screener Bot (Faz 0-6)

| # | Özellik | Durum |
|---|---------|-------|
| 1 | Playwright tabanlı TradingView açma | ✅ |
| 2 | Kalıcı tarayıcı profili | ✅ |
| 3 | Rule-based Türkçe/İngilizce komut parser | ✅ |
| 4 | Filter manifest (15+ filtre) | ✅ |
| 5 | Plan validator | ✅ |
| 6 | Risk guard | ✅ |
| 7 | RSI, Volume, Price, Change, Market Cap filtreleri | ✅ |
| 8 | Filtre uygulama (retry ile) | ✅ |
| 9 | Tablo okuma (dinamik kolon) | ✅ |
| 10 | CSV + JSON export | ✅ |
| 11 | Markdown rapor | ✅ |
| 12 | Başarısız filtre raporu | ✅ |
| 13 | Log sistemi | ✅ |
| 14 | CLI arayüz | ✅ |
| 15 | Risk uyarısı | ✅ |

### 6.2. V2 — AI Komut Anlama + Scheduler (Faz 7-8)

| # | Özellik | Durum |
|---|---------|-------|
| 16 | LLMParser (OpenAI/Claude) | ✅ |
| 17 | Ambiguous term raporlama | ✅ |
| 18 | Plan doğrulama (JSON schema) | ✅ |
| 19 | Zamanlanmış tarama | ✅ |
| 20 | Watchlist desteği | ✅ |
| 21 | Telegram bildirimi | ✅ |
| 22 | E-posta bildirimi | ✅ |
| 23 | Run history | ✅ |
| 24 | AI kısa yorum | ✅ |

### 6.3. V3 — Araştırma Terminali (Faz 9-12)

| # | Özellik | Durum |
|---|---------|-------|
| 25 | Masaüstü uygulama (PySide6) | ✅ |
| 26 | Streamlit web paneli | ✅ |
| 27 | FastAPI backend | ✅ |
| 28 | React frontend | ✅ |
| 29 | JWT authentication | ✅ |
| 30 | Rate limiting | ✅ |
| 31 | Docker containerizasyon | ✅ |
| 32 | CI/CD pipeline | ✅ |
| 33 | PDF rapor export | ✅ |
| 34 | Portföy izleme | ✅ |
| 35 | Şirket karşılaştırma | ✅ |

---

## 7. Risk Yönetimi

### 7.1. Teknik Riskler

| Risk | Olasılık | Etki | Önlem |
|------|----------|------|-------|
| TradingView UI değişikliği | Yüksek | Yüksek | Defensive locator stratejisi, selector fallback, hızlı güncelleme süreci |
| Playwright/Chromium uyumsuzluğu | Orta | Yüksek | Versiyon kilitleme, test pipeline'ı |
| LLM API değişikliği/downtime | Orta | Orta | Rule-based parser fallback, API versiyon kilitleme |
| Büyük veri seti performansı | Düşük | Orta | Pagination, streaming, bellek optimizasyonu |
| Tarayıcı çökmesi | Düşük | Yüksek | Exception isolation, retry, session recovery |

### 7.2. İş ve Hukuki Riskler

| Risk | Olasılık | Etki | Önlem |
|------|----------|------|-------|
| TradingView hesap engelleme | Orta | Yüksek | Anti-bot bypass yok, yavaş hız, kişisel kullanım sınırı |
| Veri sağlayıcı kısıtları | Düşük | Yüksek | Veri yeniden dağıtımı yok, kişisel kullanım |
| LLM maliyet patlaması | Orta | Orta | Token limiti, caching, rule-based fallback |
| Kullanıcı beklentisi yönetimi | Yüksek | Orta | Açık dokümantasyon, "yatırım tavsiyesi değildir" uyarısı |

---

## 8. Kaynak ve Bütçe Planlaması

### 8.1. Geliştirici Kaynakları

| Rol | Süre | Görev |
|-----|------|-------|
| Backend Geliştirici | Tam zamanlı | Çekirdek mimari, parser, validator, browser agent |
| Frontend Geliştirici | Yarı zamanlı (Faz 9+) | PySide6 veya React UI |
| DevOps Mühendisi | Proje bazlı (Faz 10+) | Docker, CI/CD, deployment |
| QA Mühendisi | Yarı zamanlı (Faz 11) | Test senaryoları, otomasyon |

### 8.2. Harici Maliyetler

| Kaynak | Maliyet | Not |
|--------|---------|-----|
| OpenAI API | Kullanıma bağlı | ~$0.01-0.10 / komut (GPT-4) |
| Claude API | Kullanıma bağlı | Alternatif LLM |
| Telegram Bot | Ücretsiz | Bildirim servisi |
| E-posta SMTP | Ücretsiz (Gmail) veya ücretli (SendGrid) | Bildirim servisi |
| TradingView | Ücretsiz (temel) veya ücretli (pro) | Kişisel kullanım yeterli |

---

## 9. Başarı Kriterleri ve KPI'lar

### 9.1. Teknik KPI'lar

| Metrik | Hedef | Ölçüm |
|--------|-------|-------|
| Komut doğruluk oranı | > %90 | Rule-based parser testleri |
| Filtre uygulama başarı oranı | > %85 | Browser agent testleri |
| Ortalama tarama süresi | < 30 saniye | E2E testleri |
| Test coverage | > %80 | Unit + integration testleri |
| Uptime | > %99 | Scheduler monitoring |

### 9.2. Kullanıcı Deneyimi KPI'ları

| Metrik | Hedef | Ölçüm |
|--------|-------|-------|
| Kullanıcı komut anlama oranı | > %80 | Kullanıcı testleri |
| Rapor okunabilirliği | > 4/5 | Kullanıcı geri bildirimi |
| Hata mesajı anlaşılırlığı | > 4/5 | Kullanıcı geri bildirimi |

---

## 10. Sonuç ve Öneriler

Sirius AI Market Scanner, TradingView'i otomatik veri kazıma aracı gibi değil, AI destekli kişisel analiz ve ekran kontrol asistanı olarak kullanan, hukuki sınırlar içinde kalan, modüler ve genişletilebilir bir platformdur.

**Temel Prensipler:**
1. LLM'yi karar verici değil, plan önerici olarak konumlandır
2. Her LLM çıktısını doğrula
3. Al-sat emri, agresif scraping ve anti-bot aşma alanlarına girme
4. İleride gerçek ürünleşme istenirse, TradingView dışı lisanslı veri kaynaklarını ana veri katmanı yap

**İleriye Dönük Yol Haritası:**
- **Kısa vade (1-2 ay):** V1 CLI, temel filtreler, rule-based parser
- **Orta vade (2-3 ay):** V2 LLM entegrasyonu, scheduler, bildirim
- **Uzun vade (3-6 ay):** V3 Masaüstü/Web UI, API, çok kullanıcılı sistem

Bu plan, ekteki dosyalardaki tüm teknik detayları, mimari kararları ve genişleme alanlarını birleştirerek, hukuki uyumluluk ve etik kullanım sınırları içinde, adım adım ilerleyen bir yol haritası sunmaktadır.