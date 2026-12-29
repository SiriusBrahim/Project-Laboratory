# Dilekçe Stüdyosu AI — Kararlar ve Gereksinimler

## Kullanıcının açıkça belirttiği kararlar

1. **Kişisel kullanım:** Uygulamayı yalnızca proje sahibi kullanacaktır.
2. **Serbest olay anlatımı:** Operatör, başvuru sahibinin olayı kendi anlattığı biçimde girebilmelidir.
3. **AI ön analizi:** AI; dilekçe türü, konu, muhatap kurum ve talepleri olay metninden çıkarmalıdır.
4. **Önce taslak, sonra kimlik:** Önce olay analizi ve dilekçe taslağı hazırlanmalı; taslak beğenilirse dilekçe sahibinin bilgileri girilerek son belge kişiselleştirilmelidir.
5. **Mevcut özellikleri koruma:** Yeni akış eklenirken eski uygulamanın diğer işlevleri kaldırılmamalıdır.
6. **Mantık ve anlatım kontrolü:** AI, olay metnindeki çelişkileri, mantık hatalarını ve yanlış/eksik anlatımı tespit etmeye çalışmalıdır.
7. **Üslup:** Çıktı kısa, öz, sade ve resmî bir şahıs dilekçesi olmalıdır; gereksiz hukuk jargonu ve iddianame uzunluğu istenmemektedir.

## Asistan önerisi; kullanıcı kararı olarak sayılmaz

- Gemini 2.5 Flash kullanımı ve JSON biçiminde otomatik alan doldurma asistanın önerdiği teknik yaklaşımdır. Kaynakta gerçek uygulama kodunun doğrulandığına dair kanıt yoktur.
- Wizard ekranı, analiz butonu ve ayrıntıları sonradan açma gibi UI önerileri kullanıcı tarafından ayrı bir ürün kararı olarak tek tek onaylanmamıştır.

## Hukuki doğruluk ve güvenlik

- AI tarafından önerilen mahkeme/kurum, itiraz süresi, kanun maddesi, hukuki dayanak veya usul sonucu otomatik olarak doğru kabul edilmemelidir.
- Tarih/saat gibi olay çelişkileri kullanıcıya açık soru olarak gösterilmeli; AI, doğrulanmamış bilgiyi olguya dönüştürmemelidir.
- Nihai dilekçe kullanıcı kontrolünden geçmeden resmî belge olarak kullanılmamalıdır.
