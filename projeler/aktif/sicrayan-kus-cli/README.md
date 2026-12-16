# Sıçrayan Kuş — Terminal Tabanlı Flappy Bird

- **Tür:** Python CLI oyunu
- **Durum:** Önceki proje envanterinde tamamlanmış olarak kayıtlı; kaynak kodun bu depoya aktarımı doğrulanmadı.
- **Platform:** ANSI destekli terminal

## Oyun Konsepti

Flappy Bird benzeri tek tuş/tek eylem döngüsünü terminal ASCII grafikleriyle sunan hafif oyun. Oyuncu kuşu zıplatarak engeller arasından geçirir; çarpışma oyunu bitirir ve skor hayatta kalınan engel sayısına göre artar.

## Temel Sistemler

- Terminal boyutuna uyarlanan oyun alanı ve ASCII sprite'ları.
- Sabit zaman adımı veya kare hızı denetimi.
- Tuş basışlarını oyun döngüsünü bloke etmeden okuma.
- Yerçekimi, zıplama itkisi ve boru/engel hareketi.
- Kuş–engel ve kuş–zemin çarpışma kontrolleri.
- Skor, en iyi skor ve yeniden başlatma akışı.
- Terminal boyutu değişikliği ve oyundan güvenli çıkışta terminal durumunu geri yükleme.

## Teknik Kabul Kriterleri

- Oyun döngüsü terminal girişini beklerken donmamalı.
- Farklı terminal boyutlarında oyun alanı sınır dışına taşmamalı.
- FPS değişse de fizik davranışı tutarlı kalmalı.
- Oyun kapanınca terminal echo/cursor ayarları eski hâline dönmeli.
- Rastgele engel üretimi çözülemez veya imkânsız aralıklar üretmemeli.

## Kaynak ve Çalıştırma Durumu

Bu kayıt proje envanterinden oluşturulmuştur. Kaynak kod, Python sürümü, bağımlılık dosyası ve test komutu henüz bu klasörde doğrulanmamıştır. Kaynak aktarımında bağımlılıksız çalıştırma hedeflenmeli; varsa platforma özel terminal kütüphaneleri belgelenmelidir.
