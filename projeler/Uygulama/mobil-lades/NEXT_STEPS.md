# Sonraki Adımlar

1. Gerçek lades kuralını olay bazlı state machine olarak tanımla.
2. Tuzak oluşturma, tuzağın gösterilmesi, geçerli etkileşim, AKLIMDA ve LADES iddiası olaylarını modelle.
3. Her olay için sunucu otoritesinde timestamp, bütünlük ve denetlenebilir kanıt kaydı tasarla.
4. Geçerli tuzak, yanlış iddia, itiraz ve karar çözümleme kurallarını yaz.
5. İlk MVP için arkadaş davetiyle iki oyunculu tek asenkron mod seç; gerçek zamanlı ve AI rakibi sonraya bırakmayı değerlendir.
6. Bildirim izni, rahatsız etme sınırları, sessize alma ve kötüye kullanım raporlamasını tasarla.
7. Bağlantı kopması, saat farkı, gecikmiş bildirim ve çevrimdışı kullanım testlerini yaz.
8. Gerçek para/ödül düşünülürse yasal ve mağaza politikası incelemesi yap; bu inceleme olmadan ödül özelliği ekleme.

**Kabul ölçütü:** Oyun adaleti ve itiraz akışı yazılı olarak tanımlanmadan çok oyunculu geliştirmeye geçilmemelidir.

## MVP kabul testleri

9. Sunucu otoritesindeki olay sıralamasıyla geçerli tuzak, AKLIMDA ve LADES durumlarını deterministik olarak yeniden oynat.
10. Gecikmiş/çift bildirim, saat farkı, çevrimdışı istemci, tekrar gönderim ve yanlış LADES iddiası senaryolarını test et.
11. Oyuncu güvenliği için sessize alma, engelleme, raporlama ve itiraz çözümünü MVP kabul kriterine ekle.
