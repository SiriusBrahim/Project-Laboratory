# AI Yazar Stüdyosu / Literary OS — Mevcut Durum

## Kaynak kapsamı

- Doğrudan kaynak: **24 sohbet / 528 mesaj**.
- Gemini: 17 sohbet / 268 mesaj.
- ChatGPT: 7 sohbet / 260 mesaj.
- Dışa aktarım klasöründe aynı başlık altında yer almış 6 Gemini sohbeti başka proje veya genel keşif olarak yeniden sınıflandırıldı; bunlar bu proje sayımına dahil değildir.

## Ürün yönelimi

Kişisel AI yazarlık ve anlatı geliştirme atölyesi. Eski sürümlerdeki yazı analizi/üretim yeteneklerini, fikstür tabanlı bir pipeline, proje hafızası ve kontrollü veri akışı altında birleştirme isteği kaynaklarda açıkça görülür.

## Doğrudan kaynaklardan doğrulanan başlıklar

- Taslak girişi ve metin/dosya aktarımı.
- Metin, tür, tarz ve anlatım analizi; üretim ve revizyon aşamaları.
- Karakter DNA'sı, dünya/mekân, olay örgüsü, sahne ve prose fikstürleri.
- Sabit sol fikstür indeksi; sade ana pencere ve modüler alt alanlar.
- Fikstür verilerinin PipelineRegistry/tek kaynak yaklaşımıyla yönetilmesi.
- Geçmiş, sürüm, geri alma ve kontrollü fikstürler arası aktarım ihtiyaçları.
- Birden fazla AI sağlayıcısı/modelinin uygun aşamalarda kullanılmasına ilişkin araştırma.
- PDF, DOCX ve metin içe aktarma; görsel ilham ve TTS gibi yardımcı işlevlerin araştırılması.

## Prototipler ve doğrulama

Kaynaklar HTML/React, Electron/Node ve Kotlin Android denemeleri/portunu içerir. Haziran kaynaklarında PipelineRegistry, şema kararlılığı, geçmiş ve veri bütünlüğü konuları ayrıntılandırılmıştır. Bu belgeler kendi başına son sürümün derlendiğini veya tüm hedeflerin test edildiğini kanıtlamaz.

Dış kaynak Library ekleri (PDF/DOCX) kaynak indeksinde kayıtlıdır; GitHub'a binary olarak eklenmemiştir. Güncel repo/build/test durumu ayrıca kanıtlanmalıdır.

## Uzun vadeli özellik

Sesli çıktıların parça/sahne üretiminde karakter sesini tutarlı korumak amacıyla Ses Pasaportu / Voice Passport, gelecekteki özellik olarak korunur; mevcut kaynaklarda tamamlanmış özellik değildir.

## Yeniden sınıflandırılan sohbetler

- Dilekçe Stüdyosu AI — ayrı uygulama.
- AI Debate Hub — ayrı uygulama.
- AI Kodlama Tarayıcısı — ayrı uygulama.
- Kişisel dijital klon sohbet botu — erken keşif; ürün gereksinimi yetersiz.
- Ollama/OpenRouter yerel model sohbetleri — genel araç araştırması; doğrudan Literary OS gereksinimi değil.
