# OTOMASYON_REHBERI.md

> Sürüm: 1.7  
> Güncelleme: 2026-12-31  
> Kapsam: Project-Laboratory içindeki Gemini GitHub Actions ve ChatGPT görev otomasyonları.

## 1. Amaç ve mimari

Bu depo proje planlama, değerlendirme, yazarlık ve otomasyon koordinasyon alanıdır; ürünlerin tüm kaynak kod depoları değildir.

- Gemini: yazılım portföyü ve edebî eserler için bağımsız araştırma/değerlendirme üretir.
- ChatGPT: Gemini çıktılarını denetler, karşılaştırır, sürekliliği yönetir ve kullanıcı onaylı işleri yürütür.
- Kullanıcı: nihai karar, kapsam onayı, kaynak metin değişikliği, kodlama yetkisi ve PR birleştirme yetkisinin sahibidir.

Bir AI'nın diğer AI'yı onaylaması kullanıcı onayı değildir.

## 2. Otomasyon envanteri

| Otomasyon | Platform | Çalışma | Durum / yetki |
|---|---|---|---|
| Gemini proje değerlendirmesi | GitHub Actions | Günlük 09.00 Türkiye saati; README/workflow değişiminde PR tetiklemesi | Aktif workflow; API çağrısı yalnızca uygun yeni proje/değişiklik varsa |
| Gemini yazarlık değerlendirmesi | GitHub Actions | Günlük 23.30 Türkiye saati scheduler; uygun değişiklik veya tüketilmemiş devir varsa tek eser | Aktif workflow; no-change çalışmasında API çağrısı yapılmaz |
| Eserleri Yazımda Geliştir | ChatGPT | Hafta içi 22.00 hedefi; esnek zamanlama | Aktif; kaynak keşfi projeler/yazarlik/*/README.md |
| Gemini Raporunu Denetle ve Güncelle | ChatGPT | Günlük 11.00 hedefi; esnek zamanlama | Aktif; yalnızca uygulama projeleri, derin incelemede tek proje |
| Hazır Projeleri Kodla | ChatGPT | Günlük 19.00 hedefi; koşullu | Duraklatılmış; kullanıcı onayı + geçerli plan + güncel handoff olmadan kodlama yapmaz |
| Project-Laboratory Devir Merkezi | ChatGPT | Günlük 08.00 hedefi | Duraklatılmış; salt okunur devir kontrolü için ayrıca etkinleştirme gerekir |
| Haftalık CineTrack kod denetimi | ChatGPT | Haftalık | Duraklatılmış |
| Pixelfang geliştirme ve Android test kontrolü | ChatGPT | Çarşamba haftalık | Duraklatılmış |

Takvim kaydı, otomasyonun çalıştığını veya çıktı ürettiğini tek başına kanıtlamaz.


## 2.1 ChatGPT otomasyonlarının güncel görev sözleşmesi

ChatGPT tarafındaki görevler GitHub Actions workflow'u değildir; ChatGPT zamanlanmış görevleri olarak yönetilir. Görev promptları 2026-12-31 tarihinde mevcut depo yapısı ve sahiplik kurallarıyla uyumlu olacak şekilde güncellenmiştir. Prompt güncellemesi görevlerin etkinlik durumunu veya zamanlamasını değiştirmez.

- **Proje denetimi:** Yalnızca `projeler/uygulamalar/*/README.md` keşfeder. ChatGPT denetimi `raporlar/projeler/<slug>/chatgpt/denetim.md`, ortak hafıza `raporlar/projeler/<slug>/ortak-hafiza/` altındadır. Gemini rapor/state dosyaları salt okunur girdidir.
- **Yazarlık:** Yalnızca `projeler/yazarlik/*/README.md` keşfeder. `raporlar/yazarlik/envanter.json` yardımcı katalogdur; keşfi sınırlamaz. ChatGPT `raporlar/yazarlik/durum/chatgpt.md` ve eser bazlı `raporlar/yazarlik/eserler/<slug>/chatgpt/denetim.md` alanına yazar. Gemini'nin `durum/gemini.md` ve `gemini/` alanları değiştirilemez.
- **Kodlama:** `projeler/uygulamalar/` kapsamındadır ve duraklatılmıştır. Yalnızca kullanıcı onaylı, sürümü ve handoff'u eşleşen `onayli-planlar/<slug>.json` kaydıyla etkinleştirilebilir.
- **Devir Merkezi:** Duraklatılmıştır; eski otomasyonları veya dosya ilerlemelerini kendiliğinden devralmaz, görevleri kapatmaz ve yeni otomasyon oluşturmaz.

## 3. Çalışma sağlığı durumları

- success: Beklenen iş ve çıktı tamamlandı.
- no_change: Kontrol yapıldı; yeni işlem gerekmiyordu.
- waiting: Başka bir otomasyonun veya kullanıcının girdisi bekleniyor.
- partial: Analiz/rapor tamamlandı ancak yayımlama veya sonraki aşama tamamlanmadı.
- failed: Teknik hata nedeniyle iş tamamlanamadı.
- blocked: Yetki, onay, eksik kaynak veya güvenlik koşulu engel oluşturdu.

no_change başarısızlık değildir. success de PR'ın main'e birleştirildiği anlamına gelmez.

GitHub Actions workflow'ları çalışma özeti ve 90 gün saklanan automation-run.json artifact'i üretir. Artifact; run ID, attempt, tetikleyici, seçilen iş ve adım sonuçlarını kaydeder.

## 4. Gemini workflow takvimi ve güvenilirliği

- Gemini proje değerlendirmesi: her gün 06.00 UTC / 09.00 Türkiye saati.
- Gemini yazarlık değerlendirmesi: 18.00 UTC / 21.00 Türkiye saati; 2026-12-14 tarihinden itibaren iki günde bir tarih kapısı uygular.
- Proje değerlendirmesinin ikinci günlük çağrısı kaldırılmıştır; aynı Gemini API kotasına binen eşzamanlı yük azaltılır.
- Her workflow'da ayrı concurrency grubu ve 45 dakika zaman aşımı vardır.
- Manuel workflow_dispatch testinde force_review=true seçilirse tek bir iş normal değişiklik/devir veya yedi günlük seçim kapısının dışında yeniden değerlendirilebilir.
- GEMINI_API_KEY Secret'ının varlığı ve geçerliliği yalnızca gerçek workflow çalışmasıyla doğrulanabilir.
- Workflow token izinleri contents: write ve pull-requests: write ile sınırlıdır.

## 5. Yazarlık devir protokolü

- ChatGPT yalnızca raporlar/yazarlik/durum/chatgpt.md dosyasını ve kendi raporlarını yazar.
- Gemini yalnızca raporlar/yazarlik/durum/gemini.md, kendi raporlarını ve raporlar/yazarlik/eserler/<slug>/gemini/ JSON kayıtlarını yazar.
- Yazarlık otomasyonu yalnızca `projeler/yazarlik/*/README.md` dosyalarını keşfeder; `raporlar/yazarlik/envanter.json` yardımcı katalogdur, seçim kaynağı değildir.
- Tüm yazılı eserler fiziksel olarak `projeler/yazarlik/<slug>/` altında tutulur. Yeni eser eklemek için bu dizin altında README oluşturmak yeterlidir.
- Her eser ayrı handoff kimliği kullanır; slug doğrudan klasör adından alınır. Sabit eser listesi veya manifest bağımlılığı yoktur.
- ChatGPT yeni ve anlamlı Gemini işi olduğunda ilgili handoff sayısını artırır. Değişiklik yoksa artırmaz.
- Gemini tükettiği handoff kimliğini kendi JSON durumuna last_chatgpt_handoff_id olarak yazar.
- Gemini workflow'u ChatGPT'nin automation/chatgpt-writing-review dalı varsa güncel ChatGPT durum dosyasını yalnızca okuma bağlamı olarak alır; bu dosyayı kendi PR'ına eklemez.
- Kaynak eser README/el yazmaları kullanıcı açıkça istemedikçe değiştirilmez.


## 5.1 Proje keşif kapsamı

- Gemini Project Review yalnızca `projeler/uygulamalar/*/README.md` dosyalarını keşfeder; Gemini Writing Review yalnızca `projeler/yazarlik/*/README.md` dosyalarını keşfeder.
- Klasör konumu uygulama/yazarlık sınıflandırmasının tek kaynağıdır. Yazarlık envanteri uygulama keşfinden eleme veya yazarlık keşfi için kullanılmaz.
- `archive_v2`, `birlesik_kaynaklar` ve diğer iç içe tarihî kaynak kopyaları ayrı proje sayılmaz. `arsiv/kapsam-disi/` hiçbir otomasyon tarafından taranmaz.
- Müzik/Suno/şarkı üretim denemeleri merkezi kapsam filtreleriyle dışarıda tutulur.
- Her çalıştırmada en fazla bir uygun proje seçilir; tüm kapsamın taranması ardışık günlük/manuel çalıştırmalarla gerçekleşir. Yeni klasörler bir sonraki çalıştırmada otomatik keşfedilir.

## 6. PR, branch ve onay kuralları

- Branch veya PR oluşturmak için önceden açık kullanıcı onayı zorunludur; promptta eski bir branch/PR talimatının bulunması tek başına yetki vermez.
- Önceden yetkilendirilmiş, ChatGPT sahipliğinde açık bir PR varsa yalnızca aynı branch/PR devam ettirilir. Açık PR yoksa GitHub'a yazılmaz; yeni PR/branch için kullanıcı onayı beklenir.
- 2026-12-31 itibarıyla ChatGPT yazarlık PR #14 ve proje denetim PR #18 birleştirilmiştir; bunların güncel açık devam PR'ı yoktur. PR #51 ayrı bir rapor-düzeni PR'ıdır; ChatGPT görevlerinin otomatik hedefi değildir.
- Gemini PR'ları ve Gemini sahipli branch'leri ChatGPT tarafından değiştirilmez. PR birleştirme veya kapatma hiçbir otomasyonun yetkisi değildir.
- PR'daki öneri main'e alınmış karar sayılmaz.
- Kodlama için planın main'e alınması tek başına yeterli değildir: kullanıcı onayı, kapsam, depo/uygulama konumu, mimari, ilk iş dilimi ve kabul kriterleri açıkça doğrulanmalıdır.
- CineTrack, Cinethos ve Pixelfang gibi ayrı depolara otomatik erişim/yazma izni verilmez.

## 7. Durum dosyası asgari şeması

Yazarlık state JSON'ları: work_slug, last_reviewed_commit, source_readme_sha256, last_reviewed_at, last_successful_run, last_chatgpt_handoff_id, last_run_id, last_run_attempt, last_status.

Proje state JSON'ları: project_slug, last_reviewed_commit, source_report_sha256, last_reviewed_at, last_successful_run, last_run_id, last_run_attempt, last_status.

Git SHA depo baz çizgisini; SHA-256 incelenen kaynak içeriğini tanımlar. Bunlar birbirinin yerine geçmez.

## 8. Hata ve yeniden çalıştırma

1. Önce ilgili workflow run ve job loglarını ve 90 gün saklanan run artifact'ini incele.
2. Hata sınıfını belirle: Secret/API, kota, izin, YAML/shell, rapor doğrulama veya PR yazma.
3. Önceki başarılı PR/rapor/state dosyalarını silme veya resetleme.
4. Aynı run yeniden çalıştırılırsa aynı handoff ve rapor hedefi kullanılır; yeni handoff üretme.
5. Rapor üretildi ancak PR güncellenmediyse partial sayılır.
6. Health Check yalnızca son gerçek (pull_request dışı) çalışmanın artifact'ini ve Gemini sahipli state dizinlerini denetler. Sorun bulursa job summary üretir ve başarısız sonuç verir; GitHub Issue yazmaz.
7. Kota/429 hatasında otomatik retry yapılmaz. Başarısız çağrı, başarılı rapor/state gibi gösterilmez.

## 8.1 Tek-istek API ve Health Check sözleşmesi

- Her iki Gemini runner sabit `gemini-3.5-flash-lite` modelini kullanır ve bir inceleme denemesinde en fazla bir `generateContent` HTTP isteği gönderir. CLI/agent loop veya otomatik retry yoktur.
- Gerçek başarılı inceleme kaydında `api_requests=1`, `model_id=gemini-3.5-flash-lite`, `output_mode=responseSchema` ve boolean `context_truncated` bulunur.
- Değişiklik/devir yoksa API çağrısı yapılmaz; run kaydı `api_requests=0` ve açık `skipped_reason` veya `excluded_by` alanı taşır.
- Yazarlık workflow'u, runner'ın oluşturduğu `run.json` metriklerini workflow adım sonuçlarıyla birleştirir; mevcut API metriğini ezmez. Dry-run kaydı da aynı run artifact'ine taşınır.
- Proje artifact adları `gemini-project-run-<run_id>-<attempt>` veya `gemini-project-dry-run-<run_id>-<attempt>`; yazarlık artifact adları `gemini-writing-run-<run_id>-<attempt>` veya `gemini-writing-dry-run-<run_id>-<attempt>` biçimindedir.
- Health Check Gemini API'sini çağırmaz. Yalnızca Actions/Contents okuma izinleriyle Gemini branch'lerindeki state JSON dosyalarını ve son gerçek workflow run artifact kayıtlarını denetler.
- Güncel state kayıtlarında `last_status`, `api_requests` ve `model_id` birbirleriyle tutarlı olmalıdır. `success` tam bir istek; `skipped/no_change` sıfır istek gerektirir. Kota ve bilinmeyen hata durumları kontrolü başarısız kılar.
- Tek-istek metriği eklenmeden önce oluşturulmuş tarihî state JSON dosyaları değiştirilmez veya sahte değerlerle doldurulmaz; eksik metrikleri legacy uyarısı olarak raporlanır.
- Health Check'in indirdiği en son gerçek run artifact'i `api_requests` ve `model_id` taşımıyorsa eski artifact değiştirilmez; fakat güncel tek-istek sözleşmesi doğrulanamadığı için sağlık kontrolü başarısız olur. Böylece eski geçmiş korunurken yeni bir doğrulanabilir çalışma yapılması zorunlu kalır.
- Gerçek API dry-run için ilgili workflow_dispatch girdileri `dry_run=true` ve `force_review=true` olmalıdır. PR CI yalnızca deterministik testtir; gerçek API çağrısı kanıtı sayılmaz.


## 9. Duraklatılmış görevlerin yeniden başlatılması

Bir görev yalnızca kullanıcı açıkça istediğinde etkinleştirilir. Açmadan önce son çalışma, açık PR farkları, prompt, sahiplik kuralları, bağlantı ve yetkiler kontrol edilir.

Kodlama otomasyonu duraklatılmıştır. Yeniden etkinleştirilmesi ve her iş için main dalında `onayli-planlar/<project-slug>.json` kaydı gerekir. Kayıtta `project_slug`, `approval_status=approved`, `plan_version`, `source_handoff_id`, `user_approval_ref`, `approved_at`, `repository_full_name`, `target_path`, `approved_scope`, `architecture_ref`, `first_work_item` ve `acceptance_criteria` alanları bulunmalıdır. `source_handoff_id`, ilgili `raporlar/projeler/<slug>/ortak-hafiza/durum.json` içindeki güncel `PROJECT_HANDOFF_ID` ile eşleşmelidir. CineTrack/Pixelfang görevleri de bu belgeyle kendiliğinden etkinleşmez.

## 10. Maliyet ve kota

- Gemini proje taraması günde bire indirilmiştir.
- Yazarlık workflow'u iki günlük döngüsünü korur; her çalıştırmada `projeler/yazarlik/*/README.md` içinden tek eser seçer. Kaynak README henüz main'de değilse o eser atlanır.
- Yeni değişiklik veya tüketilmemiş devir yoksa Gemini çağrısı yapılmaz.
- Bir çalıştırmada en fazla bir proje veya bir edebî eser derinlemesine incelenir.
- Kota/429 hatası başarılı rapor üretimi gibi gösterilmez.
- Token/maliyet ölçümü henüz otomatik değildir; sonraki aşama olarak tutulur.

## 11. Değişiklik günlüğü

- 1.0 — 2026-12-13: İlk operasyon rehberi; sahiplik, devir, çalışma sağlığı, takvim, PR ve güvenlik ilkeleri bir araya getirildi.
- 1.1 — 2026-12-13: ChatGPT yazarlık ve proje denetimi hedef takvimleri netleştirildi; makinece okunabilir onay kaydı şeması eklendi.
- 1.2 — 2026-12-15: Yazarlık envanteri merkezi JSON manifestine taşındı; Gemini workflow sabit iki eser yerine manifesti tarayacak şekilde genişletildi.
- 1.3 — 2026-12-31: Tek-istek API metriği, legacy state koruması, run artifact doğrulaması ve salt okunur Health Check sözleşmesi belgelendi.
- 1.4 — 2026-12-31: Tarihî state kayıtları uyarı düzeyinde korunurken, güncel Health Check'in en son gerçek run artifact'inde eksik tek-istek metriğinin doğrulama hatası sayılması netleştirildi.
- 1.5 — 2026-12-31: Proje incelemesi aktif/taslak/fiziksel/iş fikri köklerine genişletildi; yazarlık akışı eserler aktif/taslak klasörlerini otomatik keşfedecek şekilde belgelendi. Arşiv kopyaları ve müzik denemeleri kapsam dışında tutuldu.
- 1.6 — 2026-12-31: Proje kaynakları `projeler/uygulamalar/` ve `projeler/yazarlik/` olarak ayrıldı; Gemini otomasyonlarının keşfi yalnızca kendi kaynak köklerinden yapılacak şekilde değiştirildi. Yazarlık envanteri sınıflandırma kaynağı olmaktan çıkarılıp yardımcı katalog olarak korundu.
- 1.7 — 2026-12-31: ChatGPT görev otomasyonlarının görev kökleri, canonical rapor/hafıza yolları ve güncel zamanlama/etkinlik durumları belgelendi; PR #14/#18 birleşmeleri, yeni branch/PR için ön onay kuralı ve kodlama için plan_version + source_handoff_id kapısı eklendi.
