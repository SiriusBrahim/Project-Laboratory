# AI Yazar Stüdyosu / Literary OS — Kararlar ve Karar Sınırları

## Kullanıcı kaynaklarında doğrulanan ürün yönelimi

- Farklı AI yazar prototiplerini tek bir profesyonel yazarlık atölyesi ve aşamalı pipeline altında birleştirmek.
- Ana bölümleri fikstürler/çalışma alanları olarak ayırmak; sol tarafta sabit thumb-index navigasyonuna yer vermek.
- Taslak, proje DNA, karakter, dünya/mekân, olay örgüsü, sahne, prose, revizyon ve çıktı aşamalarını yönetmek.
- Alt modüllerin aynı proje/draft bağlamıyla çalışmasını ve veri aktarımının kontrollü olmasını sağlamak.
- PipelineRegistry/tek kaynak, sabit şema, geçmiş ve geri alma gibi veri bütünlüğü konularını ele almak.
- Çoklu AI sağlayıcısı ve model kullanımı için aşama bazlı esneklik araştırmak.
- Voice Passport/Ses Pasaportu uzun vadeli ses üretim tutarlılığı gereksinimi olarak korunur.

## Teknoloji ve sürüm sınırı

HTML/React, Electron/Node ve Kotlin Android kayıtları farklı deneme/port aşamalarıdır. Hiçbirini mevcut tek ve doğrulanmış sürüm olarak tanımlama. Haziran kaynakları PyQt6/JSON gibi daha modüler yerel yaklaşımın şekillendiği bir tasarım safhasına işaret etse de güncel build/test kanıtı ayrıca gereklidir.

## Yeniden sınıflandırılan kaynaklar

- Dilekçe Stüdyosu AI ayrı üründür; kaynak klasörünün AI Yazar Stüdyosu altında bulunması proje bağı oluşturmaz.
- AI Debate Hub, API'siz ChatGPT/Gemini tartışma konsoludur; Literary OS'un modülü değildir.
- AI Kodlama Tarayıcısı yerel kod dosyası ve çoklu ajan planlama iş akışıdır; Literary OS yazarlık pipeline'ı değildir.
- Kişisel dijital klon sohbet botu fikri yalnızca ilk keşif düzeyinde kalmıştır.
- Ollama/OpenRouter sohbetleri genel araç/model araştırmasıdır; Literary OS'un ücretsiz sağlayıcı entegrasyonunu tek başına kanıtlamaz.

## Dış kaynaklar

Dış kaynak PDF/DOCX ve diğer dosya ekleri kaynak indekslerinde tanımlıdır; binary'ler Library'de korunur ve bu dalda gereksiz kopya oluşturulmaz.
