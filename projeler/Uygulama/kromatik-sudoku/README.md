# Kromatik Sudoku
Piramit/üçgen geometriyi Sudoku sayıları, renk kuralları, hatlar ve bağlantı kısıtlarıyla birleştiren Android öncelikli geometrik bulmaca.

## Tasarım evrimi
İlk GDD 45 hücreli/9 katmanlı piramit; sonraki kullanıcı kararı 4 büyük üçgen × 9 küçük hücre = 36 hücreli mega üçgen; daha sonraki 2D açınım ise kare taban + dört üçgen yüz için 405 yüzey hücreli ayrı geometri modeli.

Bu üç topoloji birbirinin yerine geçmez. Nihai oyun tahtası seçilmeden solver/puzzle generator tamamlanmış sayılamaz.


## Birleşik Gemini + ChatGPT dışa aktarımı
- Kaynak sohbet: **10** (Gemini 5, ChatGPT 5); toplam **187 mesaj**.
- Kaynak dosya listesi ve erken tasarım evrimi: [Gemini + ChatGPT kaynak referansı](sources/gemini-chatgpt-export-reference.md).
- Dışa aktarım, Kromatik Sudoku'nun piramit/üçgen topoloji tartışmalarının yanında ritimle etkileşimli bilye oyunu fikrini de içeriyor. Bu erken fikir, ana Sudoku topolojisiyle otomatik olarak birleştirilmemiştir.
