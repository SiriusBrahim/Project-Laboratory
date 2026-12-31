# Raporlar ve çalışma kayıtları

Bu klasör, otomasyonların ve proje denetimlerinin kalıcı çıktıları için tek standart köktür.

## Standart ağaç

- projeler/<slug>/gemini/rapor.md ve state.json
- projeler/<slug>/chatgpt/denetim.md
- projeler/<slug>/ortak-hafiza/ (özet, mimari, kararlar, sorunlar, son-inceleme ve durum)
- yazarlik/envanter.json
- yazarlik/durum/gemini.md ve chatgpt.md
- yazarlik/eserler/<slug>/gemini/rapor.md ve state.json
- yazarlik/eserler/<slug>/chatgpt/denetim.md
- yazarlik/gecmis/chatgpt/ (tarihsel yazarlık kayıtları)
- yazarlik/gecmis/gemini-durum-legacy.md (korunmuş eski durum kaydı; güncel dosya durum/gemini.md'dir)
- denetimler/portfoy/ (portföy ve genel denetimler)
- otomasyon/gemini-proje/ ve otomasyon/gemini-yazarlik/ (run.json ve dry-run/ çıktıları)

## Sahiplik ve yazma kuralları

- Gemini proje otomasyonu yalnızca projeler/<slug>/gemini/ altına yazar.
- ChatGPT proje denetimi yalnızca projeler/<slug>/chatgpt/ ve ortak-hafiza/ altına yazar.
- Gemini yazarlık otomasyonu yalnızca yazarlik/eserler/<slug>/gemini/ ve yazarlik/durum/gemini.md dosyasına yazar.
- ChatGPT yazarlık çalışmaları yalnızca kendi eser/denetim alanına ve yazarlik/durum/chatgpt.md dosyasına yazar.
- Her iki sistem diğerinin sahip olduğu dosyaları yalnızca okur.
- Otomasyon run kayıtları otomasyon/<workflow>/run.json konumunda üretilir ve Actions artifact'ine eklenir. Dry-run çıktıları aynı workflow klasörünün dry-run/ altındadır.
- Tarihsel kayıtlar silinmez; gecmis/ veya denetimler/ altına alınır.
- Yeni otomasyon çıktısı bu ağacın dışında kalıcı dosya üretmemelidir.