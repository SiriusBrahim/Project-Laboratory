# Cinethos — Sonraki Adımlar

## Öncelik 1 — Android Native derleme ve proxy
1. ANDROID_NATIVE dalındaki son commit'i doğrula.
2. Kullanıcının bildirdiği Gradle derleme hatasının tam çıktısını al; hata sınıfı belirlenmeden rastgele refaktör yapma.
3. tmdb-proxy-service için Vercel deployment durumunu ve endpoint yanıtını kontrol et.
4. Demo/stale proxy yanıtlarını gerçek TMDB yanıtlarından ayır; hata ve cache davranışını doğrula.
5. Proxy bağlantısını uygulamaya ancak ayrı onay ve test planıyla bağla.

## Öncelik 2 — Zevk/ilişki motoru
1. Güncel Sana Özel öneri üretimini ve zevk haritasını uçtan uca test et.
2. Film/dizi filtrelerinin kesin ayrımını regresyon testleriyle koru.
3. Profil metriklerinin kaynak içeriklerini kullanıcıya gösterecek açıklanabilirlik katmanını doğrula.
4. İlişki keşif motoru hatasının güncel kodda sürüp sürmediğini kontrol et.

## Öncelik 3 — Yedekleme ve Excel
1. Veri deposu için PAT izinleri, branch varlığı ve repo görünürlüğünü kontrol et.
2. Manifest/hash tabanlı gerçek çift yönlü senkronizasyonu uçtan uca dene.
3. Excel çıktısında gerçek poster dosyalarının boyutlarını, oranlarını ve hücreye yerleşimini doğrula.
4. Dört liste sekmesi ve profil özeti için örnek dosya üzerinde görsel regresyon testi yap.

## Öncelik 4 — IMDb ve marka
1. IMDb verisi için resmi/lisanslı erişim seçeneklerini doğrula; erişim yoksa kapsamı TMDB ile sınırla.
2. Cinethos marka adını ve görsel kimliğini tüm aktif Android/web yüzeylerinde tutarlılaştır.

## Kabul ölçütü
Her adımda kaynak depo, dal, commit, test komutu, test sonucu ve açık riskler kaydedilmeden iş tamamlandı olarak işaretlenmemelidir.

## 2026-12-24 ek doğrulama işleri

1. `ANDROID_NATIVE` dalındaki son commit'i ve başarısız Gradle build'in tam logunu al; hatayı yeniden üretmeden rastgele değişiklik yapma.
2. Vercel Preview deployment'ın BUILDING durumundan READY/ERROR sonucuna geçip geçmediğini kontrol et; doğru branch, root directory ve environment kapsamını doğrula.
3. Proxy endpoint'inden gerçek TMDB yanıtı al; demo/stale response ile canlı yanıtı ayır.
4. Proxy'yi Android istemciye bağlamadan önce API sözleşmesi, hata/timeout, cache ve secret yönetimi testlerini tamamla.
5. Dal konsolidasyon raporunu güncel branch listesiyle karşılaştır. Kullanıcıya yalnızca güvenle silinebileceği belirtilen dalları, son commit ve içerik kontrolünden sonra ayrı ayrı bildir; henüz silinmiş varsayma.
6. SQLite restore için kalıcı rollback/işlem günlüğü ve preview-confirm revision/hash kontrolünü P0 kabul et; eski CI test başarılarını bugünkü doğrulama yerine kullanma.
