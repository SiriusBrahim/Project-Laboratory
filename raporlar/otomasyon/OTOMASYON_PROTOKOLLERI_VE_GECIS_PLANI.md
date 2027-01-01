# Otomasyon Protokolleri ve Geçiş Planı

**Durum:** Tasarım kararı / uygulama öncesi plan  
**Tarih:** 2027-01-01  
**Kapsam:** Gemini Project Review, Gemini Writing Review, ChatGPT yazarlık iş akışı ve Automation Health Check

> Bu belge protokolleri ve geçiş sırasını kayıt altına alır. Plan bölümleri tarihsel tasarım kaydı olarak korunur. Kalıcı branch mimarisinin uygulanmış durumu bölüm 12'de özetlenir; proje raporları, state ve handoff dosyalarının mevcut geçmişi bu PR'da değiştirilmemiştir.

## 1. Mimari ilkeler

1. `main`, proje klasör yapısının, ortak kuralların ve workflow tanımlarının güncel doğruluk kaynağıdır.
2. Otomasyonların raporları, state kayıtları ve handoff dosyaları açıkça tanımlanmış sahiplik sınırlarında tutulur.
3. Bir otomasyon başka bir otomasyonun sahip olduğu dosyayı değiştirmez; yalnızca okur.
4. Otomasyon branch'leri `main` ile kontrollü ve kayıp oluşturmayan biçimde senkronize edilir.
5. Eski raporlar, state ve karar geçmişi yalnızca eski yolda kaldıkları için silinmez veya geçersiz sayılmaz.
6. `arsiv/kapsam-disi/` hiçbir proje otomasyonunun keşif kapsamına girmez.
7. Proje README'leri ve edebî kaynak metinler açık kullanıcı onayı olmadan değiştirilmez.
8. Bir otomasyonun başarılı workflow sonucu, doğru projeyi seçtiğini veya doğru state'i güncellediğini tek başına kanıtlamaz; içerik ve yol doğrulaması ayrıca yapılır.

## 2. Keşif kapsamları

### 2.1 Gemini Project Review

Tek keşif kaynağı:

```text
projeler/uygulamalar/*/README.md
```

- Yalnızca `projeler/uygulamalar/` altındaki doğrudan proje klasörleri taranır.
- Alt klasörlerdeki README'ler ayrı proje olarak keşfedilmez.
- `projeler/yazarlik/`, fiziksel projeler, iş fikirleri ve `arsiv/kapsam-disi/` kapsam dışıdır.
- Müzik/Suno dışlamaları yeni klasör mimarisinde gereksizdir. Kod ve yapılandırmadaki slug-prefix, README-marker ve benzeri özel müzik filtreleri kaldırılmalıdır; klasör konumu tek sınıflandırma ölçütü olmalıdır.
- Bu filtreler kaldırılırken keşif kökü genişletilmemelidir.

### 2.2 Gemini Writing Review

Tek keşif kaynağı:

```text
projeler/yazarlik/*/README.md
```

- Yalnızca `projeler/yazarlik/` altındaki doğrudan eser klasörleri taranır.
- `raporlar/yazarlik/envanter.json` yardımcı katalogdur; keşif veya sınıflandırma kaynağı değildir.
- Eski `projeler/aktif/` gibi yollar keşif kaynağı olarak kullanılmaz.
- Edebî eserler uygulama incelemesine ve kodlama otomasyonuna dahil edilmez.

## 3. Bağımsız proje seçim protokolleri

İki Gemini otomasyonu aynı seçim algoritmasını kullanır; ancak proje listeleri ve sayaçları tamamen bağımsızdır.

Önerilen dosyalar:

```text
config/project-selection/
├── gemini-project-review.txt
└── gemini-writing-review.txt
```

Her satır şu biçimdedir:

```text
<sayac>-<proje-slug>
```

Örnek:

```text
003-kromatik-piramit-sudoku
001-sirius-ai-haber
001-iz-game
```

Seçim algoritması:

1. Yalnızca ilgili otomasyonun dosyası okunur.
2. Kayıtların sayaçları sayısal olarak karşılaştırılır.
3. En düşük sayaca sahip geçerli proje seçilir.
4. Sayaç eşitse dosyada önce gelen kayıt seçilir.
5. Proje slug'ı, ilgili keşif kökünde tam olarak bir doğrudan README ile eşleşmelidir.
6. Geçersiz, silinmiş veya keşif kapsamı dışındaki kayıtlar seçilmez; durum sessizce başka bir slug'a eşlenmez.

Sayaç güncelleme zamanı henüz kesinleştirilmemiştir. Uygulama öncesinde şu seçenek karara bağlanmalıdır: sayaç yalnızca rapor doğrulanıp kalıcı olarak yayımlandığında mı artırılacak, yoksa başarılı inceleme tamamlandığında mı? Hata, kota aşımı, geçersiz çıktı ve inceleme atlama durumlarında sayacın artmaması önerilir. Bu güncelleme kuralı kullanıcı onayı olmadan varsayılan kabul edilmemelidir.

Yeni proje ekleme, silinen projeyi listeden çıkarma ve geçersiz listenin nasıl onarılacağı da uygulama öncesi test kapsamına alınmalıdır.

## 4. Otomasyon görevleri ve sahiplik

### 4.1 Gemini Project Review

- Günlük hedef zaman: 09:00 Türkiye saati.
- Tek çalıştırmada en fazla bir uygulama projesi seçilir.
- Model: `gemini-3.5-flash-lite`.
- En fazla bir `generateContent` REST isteği.
- Gemini CLI, agent loop, araç zinciri ve model fallback kullanılmaz.
- API anahtarı yalnızca `x-goog-api-key` header'ında taşınır; URL'ye veya loglara yazılmaz.
- HTTP 429 için retry yapılmaz; `last_status: quota_exceeded` kaydedilir.
- 5xx veya timeout için en fazla bir retry, 45 saniye bekledikten sonra yapılır.
- Bozuk JSON veya `MAX_TOKENS` durumunda rapor yayımlanmaz ve önceki state korunur.
- Anlamlı değişiklik yoksa API çağrısı yapılmaz; `force_review` bu kuralı geçersiz kılabilir.
- JSON response schema desteklenirse kullanılır; Markdown fallback kullanılırsa `output_mode: markdown_fallback` kaydedilir.
- Rapor ve state yalnızca çıktı doğrulaması başarılı olduktan sonra birlikte güncellenir.
- Kendi proje rapor/state alanına yazar; ChatGPT ve ortak-hafıza alanlarına yazmaz.

### 4.2 Gemini Writing Review

- Günlük hedef zaman: 23:30 Türkiye saati.
- Tek çalıştırmada en fazla bir eser seçilir.
- Aynı tek-istek, sabit model, anahtar gizliliği, hata sınıflandırması ve state koruma ilkeleri uygulanır.
- Yalnızca `projeler/yazarlik/*/README.md` kaynakları incelenir.
- ChatGPT'nin yazarlık durum dosyası okunabilir; Gemini bu dosyayı değiştiremez.
- Tüketilen ChatGPT handoff kimliği Gemini'nin kendi state'inde tutulur.
- Eser kaynak metni veya proje README'si değiştirilmez.
- Eser raporu ve Gemini state'i yalnızca Gemini'ye ait alana yazılır.

### 4.3 ChatGPT yazarlık iş akışı

Planlanan görev saatleri (Türkiye):

- 11:00: Gemini yazarlık raporunu bağımsız denetleme ve ortak hafızayı güncelleme.
- 19:00: Yalnızca onaylanmış geliştirme planlarını işleme alma.
- 22:00 (Pazartesi–Cuma): Eserleri yazım sürecinde geliştirme.

11:00 denetiminde ChatGPT; Gemini raporunun kaynaklarla uyumunu, kanıtlarını, önceki kararlarla tutarlılığını ve açık sorularını kontrol eder. Kendi rapor ve handoff alanlarına yazar; Gemini dosyalarını değiştirmez.

19:00 görevinde yalnızca `approved: true`, geçerli `plan_version` ve geçerli `source_handoff_id` taşıyan planlar işleme alınır. Onaylanmamış plan otomatik uygulanmaz.

ChatGPT'nin handoff kimliği kendi sahiplik dosyasında artırılır. Gemini bu kimliği tükettiğini kendi state'inde kaydeder; ChatGPT dosyasını temizlemez veya değiştirmez.

### 4.4 Automation Health Check

- Günlük hedef zaman: 10:00 Türkiye saati.
- `main` üzerinde çalışır.
- Salt-okunur olmalıdır; Gemini API çağrısı yapmaz, proje seçmez, rapor/state/handoff düzeltmez ve branch'e commit atmaz.
- Gemini Project Review, Gemini Writing Review ve erişilebilir ChatGPT otomasyon kanıtlarını denetler.
- Son workflow çalışmaları, sonuçlar, çalışma yaşı, ardışık hatalar, beklenen artifact'ler, rapor/state bütünlüğü, kaynak yolları, branch güncelliği ve handoff kimliklerini kontrol eder.
- ChatGPT işi GitHub Actions workflow'u yerine harici zamanlama/iş akışı üzerinden yürüyorsa Health Check yalnızca depoda mevcut ve doğrulanabilir handoff/çalışma kanıtlarını denetler; erişemediği dış çalışma durumunu doğrulanmış gibi raporlamaz.
- Sağlık kontrolü başarısızlığı otomatik onarım başlatmaz; bulguları GitHub Actions özeti ve çalışma kaydında raporlar.

## 5. Standart çıktı yolları ve dosya sahipliği

Mevcut `raporlar/README.md` standardı korunur.

Uygulama projeleri:

```text
raporlar/projeler/<slug>/
├── gemini/
│   ├── rapor.md
│   └── state.json
├── chatgpt/
│   └── denetim.md
└── ortak-hafiza/
```

Yazarlık eserleri:

```text
raporlar/yazarlik/
├── durum/
│   ├── gemini.md
│   └── chatgpt.md
├── eserler/<slug>/
│   ├── gemini/
│   │   ├── rapor.md
│   │   └── state.json
│   └── chatgpt/
│       └── denetim.md
└── gecmis/
```

Workflow çalışma kayıtları:

```text
raporlar/otomasyon/gemini-proje/
raporlar/otomasyon/gemini-yazarlik/
raporlar/otomasyon/health-check/
```

Kalıcı proje ilerleme belgelerinin yerine ikinci bir proje ilerleme günlüğü oluşturulmaz. Mevcut `CURRENT_STATUS.md`, `DECISIONS.md`, `NEXT_STEPS.md` ve benzeri kanonik proje belgeleri korunur. Rapor, state ve ortak hafıza birbirinin yerine kullanılmaz.

## 6. Branch ve çalışma kaynağı: doğrulanmış mevcut durum

Bu bölüm, 2027-01-01 tarihinde `main` üzerindeki workflow ve branch denetimine dayanır.

- Zamanlanmış Gemini workflow'ları `main` üzerindeki workflow tanımlarıyla tetiklenir.
- Workflow'lardaki `actions/checkout` adımları açık bir `ref` belirtmediğinden zamanlanmış çalışmada varsayılan branch'in (`main`) içeriğini checkout eder.
- Gemini workflow'ları kalıcı rapor/state geçmişini ilgili `automation/gemini-*-review` branch'inden fetch ederek çalışma ağacına geri yüklemeye çalışır.
- Başarılı çıktı daha sonra `peter-evans/create-pull-request` ile ilgili otomasyon branch'ine PR olarak gönderilir.
- Bu nedenle “workflow kendi branch'inde çalışıyor” ifadesi teknik olarak tam doğru değildir: workflow ve kod sürümü zamanlanmış çalışmada `main` kaynaklıdır; otomasyona ait kalıcı çıktı branch'i ise ayrı tutulur.
- Automation Health Check `main` üzerinde çalışır ve Gemini branch'lerinden state/artifact kanıtı alarak doğrulama yapar.

Branch karşılaştırmasında `automation/gemini-project-review` dalında `main)'de olmayan bir commit ve iki dosyalık benzersiz değişiklik bulundu. Bu içerik senkronizasyonda korunmalıdır. Diğer otomasyon branch'leri `main)'in gerisinde görünmektedir; yalnızca ahead/behind sayısına bakılarak silinmemeli veya üzerine yazılmamalıdır.

## 7. Eski çıktıların yeni yapıya geçirilmesi

Her iki Gemini otomasyonu için rapor, state, run kaydı ve eski yol referansları birlikte denetlenir.

1. Branch'lerdeki bütün otomasyona ait rapor ve state yolları envantere alınır.
2. Eski ve yeni proje slug'ları içerik, kaynak README ve karar geçmişi üzerinden eşleştirilir.
3. Aynı projenin eski ve yeni konumlarında farklı state varsa son geçerli inceleme, tüketilen handoff ve kaynak commit bilgileri karşılaştırılır.
4. Daha yeni veya kullanıcı tarafından onaylanmış kayıt korunur; eski kayıt yeni kaydın üzerine körlemesine yazılmaz.
5. Eski yolun varlığı tek başına yeni inceleme tetikleyicisi sayılmaz.
6. `last_reviewed_commit` ve `source_readme_sha256` yeni kaynak yolu ve commit geçmişiyle doğrulanmadan sıfırlanmaz.
7. Geçmiş raporlar silinmez; gerekiyorsa tarihsel kayıt olarak ayrılır ve aktif state'ten ayrıştırılır.
8. Eski klasörlerin veya artık geçersiz proje kimliklerinin otomatik keşfe girmesi engellenir.
9. State geri yükleme adımları yalnızca doğrulanmış, otomasyona ait ve güncel kaynakları kullanır; `main` üzerindeki daha yeni dosyaları eski branch içeriğiyle ezemez.
10. Her otomasyonun rapor/state dosyaları ayrı kalır.

Mevcut workflow'larda eski rapor/state yollarından branch'e geri yükleme ve yeni yollardaki dosyaları tekrar kopyalama adımları bulunmaktadır. Bunlar yeni seçim protokolüyle birlikte incelenmeli; artık gereksiz olan legacy restore kuralları kontrollü kaldırılmalıdır. Health Check'in de aynı eski yolları varsayan restore mantığı yeni standartla uyumlu hale getirilmelidir.

## 8. Automation Health Check için hedef kontroller

| Alan | Beklenen kontrol |
|---|---|
| Project Review keşfi | Yalnızca doğrudan uygulama README'leri |
| Writing Review keşfi | Yalnızca doğrudan yazarlık README'leri |
| Proje seçim dosyaları | İki ayrı dosya; yalnızca kendi türündeki slug'lar |
| Sayaç | Sayısal minimum ve eşitlikte dosya sırası |
| Eski yollar | Aktif keşif veya yanlış tetikleme kaynağı olmamalı |
| Rapor/state | Kanonik konum ve eşleşmiş rapor-state çifti |
| Branch senkronizasyonu | Ortak kod main ile uyumlu; özel çıktı geçmişi korunmuş |
| Gemini API | Model, istek sayısı ve hata politikası |
| Handoff | Kimlikler artan ve tüketim kaydı tutarlı |
| ChatGPT kanıtı | Erişilebilen çalışma/handoff kaydı; dış kaynaklar için açık sınırlama |
| Yetki | Health Check salt-okunur; onarım veya commit yok |

## 9. Uygulama ve doğrulama sırası

1. Güncel `main`, iki Gemini branch'i ve ChatGPT branch'i yeniden denetlenir.
2. Her workflow'un tetikleme ref'i, checkout ref'i, state restore kaynağı ve PR hedef branch'i doğrulanır.
3. Branch'lerdeki benzersiz rapor/state/commit içerikleri belirlenir ve korunacaklar listelenir.
4. Eski çıktı ve state envanteri hazırlanır; proje kimliği eşleştirmeleri doğrulanır.
5. İki bağımsız sayaç dosyasının biçimi ve sayaç artırma koşulu kesinleştirilir.
6. Project Review'daki eski müzik/Suno filtreleri ve artık gereksiz kapsam yapılandırması kaldırılır.
7. Writing Review'in doğrudan yazarlık klasörü keşfi ve eski yol geçişi sadeleştirilir.
8. İki Gemini otomasyonunun legacy restore ve çıktı üretim adımları yeni kanonik dizinlerle uyumlu hale getirilir.
9. ChatGPT handoff ve sahiplik sınırları doğrulanır.
10. Health Check'in eski restore mantığı ve denetim kapsamı güncellenir; salt-okunur kalması sağlanır.
11. Deterministik mock testleri, state/layout doğrulayıcıları ve yerel statik kontroller çalıştırılır.
12. Diff ve branch karşılaştırması denetlenir; state/rapor kaybı olmadığı kanıtlanır.
13. Yalnızca test amaçlı simülasyon yapılır; gerçek Gemini API çağrısı varsayılan olarak kullanılmaz.
14. Her otomasyon ayrı ayrı doğru projeyi seçme, doğru branch'e çıktı verme ve state'i koruma açısından doğrulanır.
15. Kullanıcının onayladığı tek PR üzerinden CI sonucu izlenir. CI başarılı olmadan dokümantasyonun uygulama sonrası doğrulaması tamamlanmış sayılmaz.

## 10. Simülasyon kabul kriterleri

- En düşük sayaçlı proje seçilir.
- Eşit sayaçta dosyadaki ilk geçerli proje seçilir.
- İki otomasyonun sayaçları birbirini etkilemez.
- Proje keşfi yalnızca ilgili doğrudan klasör kökünü kullanır.
- Eski `projeler/aktif/` yolları keşfe girmez.
- Eski rapor yolu yeni kaynak değişikliği gibi algılanmaz.
- Taşınmış projede önceki state ve handoff geçmişi korunur.
- Başarısız, kota aşımı veya geçersiz çıktı durumunda state ve sayaç korunur.
- Başarılı incelemede yalnızca ilgili otomasyonun rapor/state alanı değişir.
- Gemini ve ChatGPT birbirlerinin sahiplik dosyalarına yazmaz.
- Health Check hiçbir dosyayı değiştirmez.
- Workflow'un çalıştığı kaynak ref ile çıktı PR'ının hedef branch'i birbirinden açıkça doğrulanır.

## 11. Açık kararlar

Uygulama başlamadan önce aşağıdaki konular netleştirilmelidir:

- Sayaç hangi kesin olaydan sonra artırılacak: doğrulanmış rapor yayımlanması mı, yoksa başarılı inceleme tamamlanması mı?
- Yeni eklenen proje seçim dosyasında yoksa otomasyon hata mı vermeli, yoksa kontrollü biçimde en sona mı eklemeli? Öneri: sessizce listeyi değiştirmemeli; eksik kayıt Health Check tarafından raporlanmalı.
- Sayaç dosyaları otomasyonun rapor/state branch'inde mi tutulacak, yoksa `main` üzerinde ortak mimari yapılandırması olarak mı yönetilecek? Sayaç geçmişinin otomasyonlara özel olması gerekir; ancak seçme işleminin aynı çalıştırma içinde yarış koşuluna girmemesi için yazma/commit sahipliği ayrıca tasarlanmalıdır.
- ChatGPT işlerinin gerçek tetikleme mekanizması ve doğrulanabilir çalışma kayıtları ayrıca denetlenmelidir.

Bu açık kararlar kesinleşmeden otomasyonlara sayaç dosyası veya yeni seçim davranışı uygulanmamalıdır.

## 12. Uygulanan kalıcı branch mimarisi (2027-01-01)

Aşağıdaki uygulama, mevcut seçim algoritmasını, API sözleşmesini ve tarihsel rapor/state geçmişini koruyarak workflow ve script dosyalarına uygulanmıştır.

- **Gemini Project Review:** `main` kaynak kodunu checkout eder, `automation/gemini-project-review` branch'inden yalnızca aktif projelere ait `raporlar/projeler/<slug>/gemini/rapor.md` ve `state.json` dosyalarını geri yükler, mevcut tek-istek inceleme mantığını çalıştırır ve yalnızca bu iki çıktıyı kalıcı branch'e force push olmadan commit ve push eder. `create-pull-request` adımı kaldırılmıştır.
- **Gemini Writing Review:** `main` kaynak kodunu checkout eder, `automation/gemini-writing-review` branch'inden yalnızca aktif eserlere ait `raporlar/yazarlik/eserler/<slug>/gemini/rapor.md` ve `state.json` dosyaları ile Gemini'ye ait `raporlar/yazarlik/durum/gemini.md` dosyasını geri yükler. ChatGPT durum dosyası yalnızca okunur. Çıktılar aynı kalıcı branch'e force push olmadan commit ve push edilir. Aktif eser olmayan tarihsel çıktılar `raporlar/yazarlik/gecmis/` altında branch'te korunur ve aktif yola geri yüklenmez.
- **Paylaşılan güvenli push yardımcısı:** `scripts/persist_automation_outputs.sh` yalnızca izin verilen sahiplik düzenine uyan dosyaları stage eder. Push reddedilirse yeni branch ucunu fetch eder, çıktıları yeni ucun üzerine yeniden uygular ve diğer commit'leri ezmeden tekrar dener; güvenli biçimde devam edilemezse açık hatayla durur.
- **Automation Health Check:** `main` çalışma ağacını değiştirmez. İki otomasyon branch'ini geçici dizinlere salt okunur kopyalar; layout, state, rapor/state eşleşmesi, aktif olmayan çıktı yolu, eski yol referansı, dosya sahipliği ve `main` ile kaynak kod senkronizasyonunu raporlar. Hiçbir sorunu otomatik düzeltmez, commit veya PR oluşturmaz.
- **Kaynak kod senkronizasyonu:** Otomasyon branch'lerindeki paylaşılan kaynak kodun `main` ile güncel tutulması bu PR'ın kapsamı dışındadır; bu sorumluluk ileride kurulacak ayrı senkronizasyon otomasyonuna aittir. Health Check mevcut farkı yalnızca uyarı olarak raporlar.
