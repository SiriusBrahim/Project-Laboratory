# Kaynak, Provenans ve Doğruluk Notları

Bu depo, Projeler alanındaki uygulama, oyun, otomasyon, yaratıcı üretim ve yazılı eser sohbetlerini; daha önce oluşturulmuş proje envanterini ve kullanıcı tarafından sağlanan proje dokümanlarını bir araya getiren merkezi proje kataloğudur.

## Kaynak Katmanları

- **Önceki proje envanteri:** İlk Proje Hub paketinde bulunan aktif/tamamlanmış ve taslak proje brief'leri.
- **Projeler alanındaki ChatGPT konuşmaları:** Kullanıcının ürün hedefleri, ekran/UX kararları, teknik mimari tercihleri, oyun mekanikleri, yazarlık sürekliliği ve daha sonraki düzeltmeleri.
- **Kullanıcı tarafından sağlanan proje dosyaları:** PDF, DOCX, TXT, HTML, tasarım ve teknik plan belgeleri. Dosya içeriği ilgili proje kaydına aktarılırken kaynak dosyanın kapsamı korunur.
- **GitHub kaynak depoları:** Projenin gerçekten kod deposuna sahip olduğunu doğrulamak için kullanılır. Ayrı kaynak deposu bulunması, Project-Laboratory kaydının gereksiz olduğu anlamına gelmez.
- **Proje hafızası ve önceki karar özetleri:** Sohbetin tam metnine erişilemeyen durumlarda yalnızca açıkça kaydedilmiş kararlar ve özellikler kullanılır.

## Klasör ve Durum Modeli

- `projeler/aktif/`: Geliştirilmeye başlanmış, çalışan prototipi/kaynak deposu bulunan, tamamlanmış veya aktif yaratıcı üretim olarak kaydedilmiş projeler.
- `projeler/taslak/`: Ürün fikri, teknik plan, oyun konsepti veya yazım projesi; uygulama/üretim tamamlanmış olarak sunulmaz.
- `eserler/aktif/` ve `eserler/taslak/`: Yazılı eserlerin ayrı koleksiyonu. Bu kayıtlar yazılım projesi değildir ancak Project-Laboratory kataloğunda kendi README dosyasına sahiptir.
- Bir proje klasörünün `aktif` altında bulunması, tüm özelliklerinin tamamlandığı anlamına gelmez. README içindeki durum açıklaması ve kanıt seviyesi esas alınmalıdır.

## Doğruluk Kuralları

1. Sohbette istenmiş bir özellik, kodda mevcutmuş gibi yazılmaz.
2. Kaynak deposu doğrulanmamışsa repository linki uydurulmaz.
3. Tamamlandı ifadesi yalnızca kullanıcı beyanı veya doğrulanmış kaynak/test kanıtı varsa kullanılır; tarihsel envanter etiketi ayrıca belirtilir.
4. Sohbetler arasında çelişki varsa eski bilgi sessizce silinmez; güncel karar ve tarih not edilir.
5. Teknik öneri, ürün kararı ve uygulanmış özellik ayrı ifadelerle yazılır.
6. Yazılı eserlerin tam metni, kullanıcı tarafından açıkça paylaşılmadıkça veya özel arşivden aktarımı istenmedikçe public depoya kopyalanmaz.
7. Özel veri, API anahtarı, parola, token, kişisel hesap verisi veya özel medya dosyası public depoya eklenmez.

## Bilinen Spesifikasyon Çelişkisi

Kromatik Piramit Sudoku için önceki taslakta 1–27 sayı havuzu ve üçgensel hücrelerden söz edilirken, sonraki konuşmalarda beş yüz üzerinde 405 hücreli geometri tanımlanmıştır. Güncel proje kaydı 405 hücreli geometriyi esas alır; eski oyun kuralı fikirleri ayrı ve doğrulanmamış tasarım notu olarak değerlendirilir.

## 16 Aralık 2026 Kapsam Güncellemesi

- `projeler/aktif/` altında 20 proje klasörü ve bunların her birinde README kaydı bulunur. Bunlardan Gölge Han yazılı eser/yardımcı yazarlık projesidir; diğer aktif kayıtlar uygulama, oyun, sistem veya yaratıcı üretim projeleridir.
- `projeler/taslak/` altında 22 proje taslağı vardır.
- `eserler/` altında 4 ayrı yazılı eser README kaydı vardır.
- Sirius AI Haber radyo özelliği ana projeden ayrı bir alt proje spesifikasyonuyla kaydedilmiştir.
- AR görev/yerel keşif, soru-sınav, aritmetik kutu bulmacası ve Android icon pack gibi önceki proje sohbetlerinde bulunan ancak envanterde eksik kalan fikirler ayrı taslak klasörlerine eklenmiştir.
- Spotify/yt-dlp arşivleme, Sıçrayan Kuş, müzik prodüksiyonu ve XMR sistem kurulumu gibi eski envanter kayıtları için de ayrı README dosyaları oluşturulmuştur.
- Bu sayılar, bu tarihte erişilebilen proje kayıtlarının sayısıdır; kullanıcının bütün geçmiş ChatGPT sohbetlerinin eksiksiz dışa aktarımı olduğu iddia edilmez.

## Public Depo Güvenliği

Bu depo herkese açıktır. API anahtarları, parolalar, erişim tokenları, kişisel finansal/sağlık bilgileri, kullanıcı profilleri ve özel hesap verileri buraya eklenmemelidir. Sırlar GitHub Actions Secrets içinde tutulmalıdır.
