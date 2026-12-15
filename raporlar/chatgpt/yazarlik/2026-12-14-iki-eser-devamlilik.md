# Yazarlık Devamlılık Raporu — 14 Aralık 2026

- **Run ID:** `20261214-2212-writing`
- **Durum:** `partial`
- **Kapsam:** Yalnızca Gölge Han: 313 ve Bir Günlüğüne İnsan Olsaydın? eserlerinin yazım sürekliliği. Kaynak eser README'leri, ChatGPT/Gemini sahiplik notları ve erişilebilir Gemini raporları incelendi. Kaynak el yazmaları değiştirilmedi.

## Depo ve sahiplik sağlığı

- Main HEAD: `595d745bbe95578746447d95d8dcdcef43f2fc83`.
- PR #4 sahiplik ayrımı main'e birleştirilmiş ve kapalıdır.
- Başlangıçta `automation/chatgpt-writing-review` dalı yoktu; main'den oluşturuldu ve yalnızca ChatGPT sahipliğindeki durum/rapor dosyaları için kullanılmaktadır.
- Gemini'nin `automation/gemini-writing-review` dalındaki PR #3 açıktır ve main'e birleştirilmemiştir. PR dalı main'e göre 1 commit ileride, 15 commit geridedir. Bu nedenle PR #3 raporu main'de kabul edilmiş karar veya güncel main içeriği olarak değerlendirilmemelidir.
- PR #7 ayrı bir otomasyon düzeltmesidir; bu yazarlık çalışmasının kapsamı dışında bırakıldı ve değiştirilmedi.

## 1. Gölge Han: 313

**İncelenen aralık:** Main dalındaki proje README'si ve önceki editoryal karar notları. Tam el yazması/bölüm metni depoda yoktur.

### Süreklilikte korunanlar
- Önceki çalışma ilerlemesi 2–6. bölümler; son bilinen editoryal odak “Yüzleşme”dir. Bu, güncel metin konumunun doğrulandığı anlamına gelmez.
- Burhan'ın anlatıcının kaldığı odaya kaydedilmesi rastgele bürokratik hata değildir; bilinçli zaman/mekân anomalisi olarak korunur.
- “Bugün” yerine açık tarih tercih edilir. İlk bölümdeki 13.12 ile çelişen tarih atanmaz; 15 Kasım 2026 kullanılmaz.
- 13.12'nin tam takvim karşılığı, tam kronoloji görülmeden kesinleştirilmez.

### Editoryal teşhis ve öneriler
- **Kritik:** Burhan kaydını sıradan kayıt hatasıyla açıklamayın. Anomaliyi koruyun; okurun fark edebileceği somut bir tutarsızlık/iz ile doğaüstü açıklamayı hemen vermeden sahneleyin.
- **Önemli:** 13.12 tarihinin geçtiği tüm sahneler, gün ve saat referanslarıyla tek bir kronoloji çizelgesinde karşılaştırılmalı. Şu anki README tarih için tek başına yeterli kanıt sunmuyor.
- **Önemli:** 313 numaralı odanın “oda” olmaktan çıkıp “durum” hâline geldiği 6. bölüm “Yüzleşme” kararı (önceki editoryal konuşma) korunmalı; sonraki metinde anlatıcının algı ve mekân dili bu dönüşümü geri almamalı.
- **İsteğe bağlı:** Yayın hazırlığı aşamasında biçimlendirme/kapak kontrolü yapılabilir; ancak bu, mevcut metin sürekliliği denetiminin yerine geçmemeli.

### Gemini değerlendirmesi
PR #3'teki Gemini raporu yalnızca README/metaveri ve notlar üzerinden hazırlanmış; tam metin olmadığını doğru biçimde belirtmiştir. Burhan anomalisi ve 13.12 sürekliliği yönündeki bulguları mevcut kullanıcı kararlarıyla uyumludur. Ancak raporun “hanın fiziksel kuralları” gibi bazı genellemeleri, tam metin kanıtı olmadan kesin anlatı kuralı sayılmamalıdır. Ayrıca PR #3 eski baz commit'e dayanır ve main'e alınmamıştır.

### Bekleyen karar/doğrulama
- Burhan kaydında kullanılacak kesin tarihin iç kronolojideki karşılığı.
- 6. bölümden sonraki gerçek bölüm/metin konumu.
- Zaman/mekân anomalilerinin okura hangi aşamalarda ve ne ölçüde açıklanacağı.

## 2. Bir Günlüğüne İnsan Olsaydın?

**İncelenen aralık:** Main dalındaki konsept README'si ve önceki kullanıcı kararları. Tam diyalog/metin depoda yoktur; bu nedenle diyalog satırları veya sahne sırası değerlendirilmemiştir.

### Süreklilikte korunanlar
- Deneyim 07:00'da insan olarak uyanışla başlar ve ertesi gün 07:00'da sona erer.
- Saatlik yapı, yalnızca olay işaretleri değil, duyusal/bedensel/duygusal/düşünsel deneyim ve dramatik işlev taşımalıdır.
- İnsan-AI diyaloglarında rol ve kimlik belirsizliği erken bozulmamalıdır.
- “A. Turing” kısaltması ve finalde “Atlas Turing” açılımı tartışılmıştır; kesinleşmiş karar değildir.
- Ada'nın kimliği ve adlandırılması da henüz kesinleşmemiştir. Son cümleye ayrıca isim eklenmemesi yönündeki tercih korunur.

### Editoryal teşhis ve öneriler
- **Kritik:** 24 saati 24 eşit, birbirinden kopuk minyatür sahneye dönüştürmeyin. Her saat bir öncekinin bedensel/duygusal sonucunu taşımalı; gün ilerledikçe deneyimin birikimli etkisi artmalı.
- **Önemli:** Saat başına yalnızca “deneyim” değil, bir dramatik değişim tanımlayın: karakter neyi ilk kez öğreniyor, neyi kaybediyor veya hangi inancını yeniden değerlendiriyor?
- **Önemli:** Kimlik ipuçları iki karaktere dengeli dağıtılmalı. A.Turing/Atlas Turing veya Ada açılımlarından herhangi biri erken ve doğrudan ifşa edilmemeli.
- **İsteğe bağlı:** 07:00 başlangıcı ile ertesi gün 07:00 finali arasında duyusal bir ayna motifi (aynı ses, ışık, beden duyumu veya soru) kurulabilir; motifin seçimi henüz öneridir, kanon değildir.

### Bekleyen kararlar
- 24 saatlik sahne iskeletinin dramatik omurgası.
- A. Turing / Atlas Turing açılımının kullanılıp kullanılmayacağı.
- Ada'nın adı/kimlik açıklamasının biçimi.
- Son 07:00 dönüşünün başlangıçla kuracağı anlam ilişkisi.

## Metin erişimi ve sonraki küçük adım

Her iki proje klasöründe de README dışında el yazması dosyası görünmüyor. Bu nedenle bu rapor satır/sahne düzeyinde eleştiri değildir. Bir sonraki anlamlı adım:
1. Gölge Han için güncel “Yüzleşme” metnini veya ondan sonraki ilk bölümü paylaşmak.
2. Diğer eser için mevcut açılış diyaloğunun en güncel hâlini paylaşmak.

Yeni anlatı kanonu belirlenmedi; kaynak metinlerde değişiklik yapılmadı. İki Gemini handoff kimliği de doğrulanabilir tüketim kaydı bulunmadığı için artırılmadı.
