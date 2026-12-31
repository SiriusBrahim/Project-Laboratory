# Vizyon — Kitap Parçaları Arşivi / PDF Bilgi Motoru

**Durum:** Uzun vadeli hedef mimari; henüz uygulanmış sistem değildir.  
**Onay:** Kullanıcı, 2026-12-30 tarihinde bu mimarinin proje vizyonu olarak kaydedilmesini istedi.

## 1. Ürün vizyonu

Genel amaçlı PDF ve metin koleksiyonlarını yapay zekâ/LLM kullanmadan işleyebilen; belgeleri sınıflandıran, aranabilir hâle getiren, kavram ve varlıkları belirleyen, kaynaklar arasında olası anlamsal ilişkileri keşfeden bir bilgi motoru geliştirmek.

Hedef yalnızca dosya depolamak değildir. Her belgeyi, bölümü, pasajı ve çıkarılan kavramı izlenebilir kimliklerle temsil ederek araştırma ve bilgi keşfini desteklemektir.

“AI seviyesinde sınıflandırma başarısı” uzun vadeli kalite hedefidir; bugünkü bir performans garantisi değildir. Başarı Precision, Recall, F1, Top-k retrieval doğruluğu, tutarlılık ve insan değerlendirmesiyle ölçülmelidir.

## 2. Hedef mimari

```mermaid
flowchart TD
    A["Genel Amaçlı PDF Bilgi Motoru"]
    B["Belge İşleme ve Metin Çıkarımı"]
    C["Anlamsal Analiz ve Sınıflandırma"]
    D["Kavram ve Varlık Çıkarımı"]
    E["İlişki ve Benzerlik Motoru"]
    F["Belge / Bölüm / Pasaj İndeksi"]
    A --> B
    B --> C
    C --> D
    C --> E
    D --> F
    E --> F
    F --> G["Alan-özel entegrasyonlar"]
    G --> H["Antik Bilgi Ağı"]
    H --> I["Antik kaynak arşivi"]
    H --> J["Tarihsel bilgi grafiği"]
    H --> K["Kanıt ve iddia denetimi"]
    H --> L["Araştırma ve hipotez laboratuvarı"]
```

### 2.1 Belge işleme

- PDF metin çıkarımı ve gerektiğinde OCR.
- Belge bütünlüğü, checksum, sayfa/bölüm/pasaj kimlikleri ve kaynak metaverisi.
- OCR güveni ve metin kalitesi gibi belirsizliklerin korunması.
- Orijinal belge ile normalize edilmiş metin arasında izlenebilir bağ.

### 2.2 Anlamsal analiz ve sınıflandırma

- TF-IDF, BM25, n-gram ve istatistiksel özellikler.
- Sözlükler, kontrollü terimler, ontolojiler ve eş anlamlı kümeleri.
- Uygun olduğunda konu modelleme ve geleneksel istatistiksel sınıflandırıcılar.
- Kullanıcı geri bildirimiyle etiketlerin iyileştirilmesi.
- Her sınıflandırma için gerekçe, güven skoru ve yöntem kaydı.

### 2.3 Kavram ve varlık çıkarımı

- Kişi, yer, kurum, eser, tarih, olay ve konu gibi alan-bağımsız varlık türleri.
- Alan-özel ontoloji ve sözlüklerin takılabilir olması.
- Otomatik çıkarım ile insan tarafından doğrulanan kayıtların ayrılması.

### 2.4 İlişki ve benzerlik motoru

- Belge, pasaj ve kavramlar arasında sözcüksel ve anlamsal yakınlık.
- Ortak varlık, atıf, konu ve bağlam temelli bağlantılar.
- Olası ilişkilerin kesin bilgi gibi sunulmaması.
- İlişkinin dayandığı pasajların, yöntemin ve güven düzeyinin saklanması.

### 2.5 İzlenebilir indeks

- Belge → bölüm → pasaj → kavram/varlık → ilişki zinciri.
- Her sonuç için kaynak belge ve tam pasaj konumuna geri dönüş.
- Tekrarlı belgeler, sürümler ve kaynak kökeninin takibi.

## 3. Antik Bilgi Ağı ile uzun vadeli entegrasyon

PDF Bilgi Motoru genel amaçlı ve bağımsız kalır. Antik Bilgi Ağı, motorun belge işleme, sınıflandırma, kavram/varlık çıkarımı ve ilişki keşfi yeteneklerini alan-özel bir adaptörle kullanabilir.

Antik Bilgi Ağı entegrasyonunda:
- Antik eserler, yazıtlar, el yazmaları ve akademik yayınlar kaynak olarak işlenir.
- Tanrı, hükümdar, kişi, uygarlık, yer, olay, eser ve kavram gibi tarihsel varlıklar alan ontolojisiyle temsil edilir.
- Tarihsel bilgi grafiği, kaynak ve pasaj referanslarını korur.
- İddia, doğrudan kaynak ifadesi, akademik yorum, hipotez ve spekülasyon ayrıştırılır.
- Araştırma/hipotez laboratuvarı, otomatik bulunan benzerlikleri doğrulanmış tarihsel veya nedensel bağ olarak kabul etmez.

Bu entegrasyon hedef mimaridir; iki projenin kod tabanlarının birleştirilmesi veya Antik Bilgi Ağı'nın PDF motoruna bağımlı hâle gelmesi kararlaştırılmamıştır.

## 4. Mimari ilkeler

1. **Bağımsız ürün sınırı:** Genel PDF motoru Antik Bilgi Ağı'ndan bağımsız geliştirilebilir ve kullanılabilir.
2. **AI/LLM'siz çekirdek:** Çekirdek sınıflandırma ve keşif akışı harici üretken AI hizmetine dayanmaz.
3. **Takılabilir alan modelleri:** Antik tarih gibi alanlar sözlük, ontoloji ve adaptör katmanıyla eklenir.
4. **Kaynak izlenebilirliği:** Her etiket ve ilişki, dayandığı belge/pasaja geri bağlanabilir.
5. **Belirsizlik disiplini:** Benzerlik, korelasyon ve otomatik çıkarım tarihsel kanıtla eşitlenmez.
6. **Ölçülebilir kalite:** Sınıflandırma ve arama başarısı etiketli test kümeleriyle ölçülür.
7. **Aşamalı geliştirme:** Önce güvenilir belge/pasaj altyapısı, sonra anlamsal motor, en son alan-özel entegrasyon.

## 5. Başarı ölçütleri

- Sınıflandırma: Precision, Recall, F1 ve sınıf bazlı hata analizi.
- Arama: Top-k retrieval doğruluğu, nDCG/MRR gibi sıralama ölçütleri.
- Tutarlılık: Benzer belgelerde etiket ve ilişki kararlılığı.
- İzlenebilirlik: Sonuçların kaynak pasajına geri götürülebilme oranı.
- İnsan değerlendirmesi: Uzman/kullanıcı doğruluğu ve fayda değerlendirmesi.
- Operasyon: Büyük koleksiyonlarda indeksleme süresi, bellek ve depolama maliyeti.

## 6. Kapsam dışı / yanlış yorumlanmaması gerekenler

- LLM veya üretken AI kullanımı çekirdek mimarinin parçası değildir.
- Otomatik benzerlik tespiti, tarihsel doğruluk kanıtı değildir.
- Antik Bilgi Ağı bu projenin ilk sürümünün zorunlu hedefi değildir.
- Bu belgede adı geçen algoritmalar başlangıç adaylarıdır; kesin teknoloji seçimi değildir.
- Vizyon belgesi, çalışan OCR, indeks, sınıflandırıcı veya bilgi grafiğinin mevcut olduğunu göstermez.
