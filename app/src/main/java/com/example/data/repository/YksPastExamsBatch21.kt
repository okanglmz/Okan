package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch21 contains Batch 21 of official YKS/YDT past exam questions.
 * - Test 61: Questions 42 - 51 (2024-2026 YDT İngilizce - Türkçe Çeviri VI)
 * - Test 62: Questions 52 - 54 & 1 - 7 (2026 YDT İngilizce - Türkçe Çeviri VII & 2018-2019 YDT Türkçe - İngilizce Çeviri I)
 */
object YksPastExamsBatch21 {

    private const val TRANSLATION_EN_TR_PROMPT = "Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz."
    private const val TRANSLATION_TR_EN_PROMPT = "Verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz."

    // --- TEST 61: 2024-2026 YDT İngilizce - Türkçe Çeviri VI (Sorular 42 - 51) ---
    val test61Questions: List<Grade8TestQuestion> = listOf(
        // Translation 42: Dictionaries list words alphabetical order (2024-YDT Soru 42)
        Grade8TestQuestion(
            id = "yks_p_t61_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 61 (2024-2026 YDT İngilizce - Türkçe Çeviri VI)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Dictionaries, which list the words in a language in alphabetical order, explain what they mean or provide their equivalents in a foreign language.\n\n42. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2024-YDT)",
            optionA = "Sözlükler, bir dilde yer alan sözcükleri alfabetik sırada listelemenin yanı sıra onların ne anlama geldiklerini açıklar veya yabancı bir dildeki karşılıklarını sunar.",
            optionB = "Sözlükler, bir dilde yer alan sözcükleri alfabetik sırada listeleyerek ya onların ne anlama geldiklerini açıklar ya da yabancı bir dildeki karşılıklarını sunar.",
            optionC = "Bir dilde yer alan sözcükleri alfabetik sırada listeleyen sözlükler, onların ne anlama geldiklerini açıklar veya yabancı bir dildeki karşılıklarını sunar.",
            optionD = "Bir dilde yer alan sözcüklerin ne anlama geldiklerini açıklayan veya yabancı bir dildeki karşılıklarını sunan sözlükler, bu sözcükleri alfabetik sırada listeler.",
            optionE = "Sözlükler, bir dilde yer alan sözcükleri alfabetik sırada listeler ve bu sözcüklerin ya ne anlama geldiklerini açıklar ya da yabancı bir dildeki karşılıklarını sunar.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Özne sıfat cümleciğiyle nitelenmiştir: 'Dictionaries, which list the words in a language in alphabetical order' (Bir dilde yer alan sözcükleri alfabetik sırada listeleyen sözlükler). Yüklemler ise 'explain what they mean or provide their equivalents in a foreign language' (onların ne anlama geldiklerini açıklar veya yabancı bir dildeki karşılıklarını sunar). C seçeneği ögelerin dizilişini birebir sağlar.",
            illustrationEmoji = "📖"
        ),

        // Translation 43: Tower of Pisa spiral stairs tilt (2025-YDT Soru 43)
        Grade8TestQuestion(
            id = "yks_p_t61_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 61 (2024-2026 YDT İngilizce - Türkçe Çeviri VI)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "While most of the tourists who climb the spiral stairs of the Tower of Pisa have a sense of imbalance due to the tilt of the tower, this leaning edifice offers them a unique experience.\n\n43. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2025-YDT)",
            optionA = "Pisa Kulesi’nin sarmal merdivenlerini tırmanan turistlerin çoğu kulenin eğikliğinden dolayı dengesizlik hissi yaşasa da bu eğik yapı onlara eşsiz bir deneyim sunmaktadır.",
            optionB = "Pisa Kulesi’nin sarmal merdivenlerini tırmanmak çoğu turiste kulenin eğikliğinden dolayı dengesizlik hissi yaşatsa da bu eğik yapı sayesinde onlara eşsiz bir deneyim sunulmaktadır.",
            optionC = "Pisa Kulesi’nin sarmal merdivenlerini tırmanan çoğu turistin kulenin eğikliğine bağlı olarak yaşadığı dengesizlik hissine rağmen bu eğik yapı onlara eşsiz bir deneyim sunmaktadır.",
            optionD = "Pisa Kulesi’nin sarmal merdivenlerini tırmanan çoğu turistin kulenin eğikliğinden dolayı dengesizlik hissi yaşamasına rağmen bu eğik yapının onlara sunduğu deneyim eşsizdir.",
            optionE = "Pisa Kulesi’nin sarmal merdivenlerini tırmanırken çoğu turist kulenin eğikliğine bağlı olarak dengesizlik hissi yaşasa da bu eğik yapı onlara eşsiz bir deneyim sunmaktadır.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. 'While most of the tourists who climb the spiral stairs of the Tower of Pisa have a sense of imbalance due to the tilt of the tower' (Pisa Kulesi’nin sarmal merdivenlerini tırmanan turistlerin çoğu kulenin eğikliğinden dolayı dengesizlik hissi yaşasa da), ana cümle 'this leaning edifice offers them a unique experience' (bu eğik yapı onlara eşsiz bir deneyim sunmaktadır). A seçeneği yapı ve sözcük seçiminde kusursuzdur.",
            illustrationEmoji = "🏛️"
        ),

        // Translation 44: Occupational choice family expectations social conditions (2025-YDT Soru 44)
        Grade8TestQuestion(
            id = "yks_p_t61_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 61 (2024-2026 YDT İngilizce - Türkçe Çeviri VI)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "When individuals make an occupational choice, they take family expectations and social conditions into account besides their personal skills and desires.\n\n44. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2025-YDT)",
            optionA = "Bireylerin meslek seçimi yaparken göz önünde bulundurdukları şeyler, kişisel yetenekleri ve istekleriyle beraber aile beklentileri ve toplumsal koşullardır.",
            optionB = "Kişisel yetenekler ve isteklerle birlikte aile beklentileri ve toplumsal koşullar, meslek seçimi yaparken bireyler tarafından göz önünde bulundurulur.",
            optionC = "Bireyler meslek seçimi yaparken kişisel yetenekleri ve isteklerinin yanı sıra aile beklentileri ve toplumsal koşulları göz önünde bulundurur.",
            optionD = "Bireyler meslek seçimi yaparken kişisel yetenekleri ve isteklerinden ayrı olarak aile beklentileri ve toplumsal koşulları göz önünde bulundurabilir.",
            optionE = "Bireyler meslek seçimi yaparken aile beklentileri ve toplumsal koşullardan ziyade kişisel yeteneklerini ve isteklerini göz önünde bulundurur.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Zaman cümleciği: 'When individuals make an occupational choice' (Bireyler meslek seçimi yaparken). Ana cümle: 'they take family expectations and social conditions into account besides their personal skills and desires' (kişisel yetenekleri ve isteklerinin yanı sıra aile beklentileri ve toplumsal koşulları göz önünde bulundurur). 'besides' yapısını 'yanı sıra' olarak veren ve etken çatıyı koruyan seçenek C'dir.",
            illustrationEmoji = "💼"
        ),

        // Translation 45: Advertising goal positive attitude profits (2025-YDT Soru 45)
        Grade8TestQuestion(
            id = "yks_p_t61_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 61 (2024-2026 YDT İngilizce - Türkçe Çeviri VI)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "The main goal of advertising is to lead the target audience to adopt a positive attitude towards a particular product or service so that a company can make profits.\n\n45. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2025-YDT)",
            optionA = "Reklamcılığın temel amacı, hedef kitlenin belirli bir ürüne veya hizmete karşı olumlu bir tutum geliştirmesini sağlayıp bir şirkete kâr elde ettirebilmektir.",
            optionB = "Hedef kitlenin belirli bir ürüne veya hizmete karşı olumlu bir tutum geliştirmesini sağlamak ve bunun sonucunda bir şirkete kâr elde ettirebilmek, reklamcılığın temel amacıdır.",
            optionC = "Reklamcılığın temel amacı, bir şirketin kâr elde edebilmesi için hedef kitlenin belirli bir ürüne veya hizmete karşı olumlu bir tutum geliştirmesini sağlamaktır.",
            optionD = "Hedef kitlenin belirli bir ürüne veya hizmete karşı olumlu bir tutum geliştirmesini sağlayarak bir şirkete kâr elde ettirebilmek, reklamcılığın temel amacıdır.",
            optionE = "Reklamcılığın temel amacı, hedef kitlenin belirli bir ürüne veya hizmete karşı olumlu bir tutum geliştirmesi sayesinde bir şirketin kâr elde edebilmesini sağlamaktır.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Özne: 'The main goal of advertising' (Reklamcılığın temel amacı). Amaç cümlesi: 'so that a company can make profits' (bir şirketin kâr elde edebilmesi için). Yüklem tamlaması: 'is to lead the target audience to adopt a positive attitude towards a particular product or service' (hedef kitlenin belirli bir ürüne veya hizmete karşı olumlu bir tutum geliştirmesini sağlamaktır). C seçeneği ögeleri tam karşılar.",
            illustrationEmoji = "📢"
        ),

        // Translation 46: Infections spread in hospitals personnel patients (2025-YDT Soru 46)
        Grade8TestQuestion(
            id = "yks_p_t61_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 61 (2024-2026 YDT İngilizce - Türkçe Çeviri VI)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "The reason why infections spread quickly in hospitals is that the personnel and patients often move from room to room and transmit viruses and bacteria to each other in the process.\n\n46. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2025-YDT)",
            optionA = "Enfeksiyonlar hastanelerde hızlı bir şekilde yayılmaktadır çünkü görevliler ve hastalar sıklıkla odadan odaya hareket edip bu süreçte virüs ve bakterileri birbirlerine taşımaktadır.",
            optionB = "Enfeksiyonların hastanelerde hızlı bir şekilde yayılmasının sebebi, görevlilerin ve hastaların sıklıkla odadan odaya hareket etmeleri ve bu süreçte virüs ve bakterileri birbirlerine taşımalarıdır.",
            optionC = "Hastanelerde enfeksiyonların hızlı bir şekilde yayılmasına sebep olan şey, görevlilerin ve hastaların sıklıkla odadan odaya hareket ederek bu süreçte virüs ve bakterileri birbirlerine taşımalarıdır.",
            optionD = "Hastanelerde görevlilerin ve hastaların sıklıkla odadan odaya hareket etmeleri ve bu süreçte virüs ve bakterileri birbirlerine taşımaları, enfeksiyonların buralarda hızlı bir şekilde yayılmasına sebep olmaktadır.",
            optionE = "Enfeksiyonların hastanelerde hızlı bir şekilde yayılmasının sebebi, sıklıkla odadan odaya hareket eden görevlilerin ve hastaların bu süreçte virüs ve bakterileri birbirlerine taşımalarıdır.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Özne: 'The reason why infections spread quickly in hospitals' (Enfeksiyonların hastanelerde hızlı bir şekilde yayılmasının sebebi). Yüklem tümleci: 'is that the personnel and patients often move from room to room and transmit viruses and bacteria to each other in the process' (görevlilerin ve hastaların sıklıkla odadan odaya hareket etmeleri ve bu süreçte virüs ve bakterileri birbirlerine taşımalarıdır). B seçeneği 'The reason why ... is that ...' kalıbının doğrudan karşılığıdır.",
            illustrationEmoji = "🏥"
        ),

        // Translation 47: Assumptions without proof misunderstandings (2025-YDT Soru 47)
        Grade8TestQuestion(
            id = "yks_p_t61_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 61 (2024-2026 YDT İngilizce - Türkçe Çeviri VI)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Assumptions mean that we accept something as true although there is no proof; hence, our actions based on assumptions may sometimes cause misunderstandings.\n\n47. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2025-YDT)",
            optionA = "Varsayımlar, kanıt bulunmasa da bir şeyi doğru olarak kabul ettiğimiz anlamına geldiği için varsayımlara dayalı eylemlerimiz bazen yanlış anlaşılmalara yol açabilir.",
            optionB = "Varsayımlar, kanıt olmasa da bir şeyi doğru olarak kabul ettiğimiz anlamını taşır ve bundan dolayı varsayımlara dayalı eylemlerimiz bazen yanlış anlaşılmalarla sonuçlanabilir.",
            optionC = "Varsayımlar, kanıt olmasa da bir şeyi doğru olarak kabul ettiğimiz anlamına gelir; bu yüzden varsayımlara dayalı eylemlerimiz bazen yanlış anlaşılmalara yol açabilir.",
            optionD = "Varsayımlar, kanıt bulunmamasına rağmen bir şeyi doğru olarak kabul ettiğimiz anlamını taşır; bu sebeple yanlış anlaşılmalara yol açan eylemlerimiz bazen varsayımlara dayalı olabilir.",
            optionE = "Varsayımlar, kanıt olmasa bile bir şeyi doğru olarak kabul ettiğimiz anlamına gelir; dolayısıyla yanlış anlaşılmalarla sonuçlanan eylemlerimiz bazen varsayımlara dayalı olabilir.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. İlk bağımsız cümle: 'Assumptions mean that we accept something as true although there is no proof' (Varsayımlar, kanıt olmasa da bir şeyi doğru olarak kabul ettiğimiz anlamına gelir). Noktalı virgül ve bağlaç: '; hence,' (; bu yüzden). İkinci cümle: 'our actions based on assumptions may sometimes cause misunderstandings' (varsayımlara dayalı eylemlerimiz bazen yanlış anlaşılmalara yol açabilir). C seçeneği noktalama ve gramer uyumunu tam korur.",
            illustrationEmoji = "🤔"
        ),

        // Translation 48: Chemical fertilisers pesticides soil impervious fertility (2025-YDT Soru 48)
        Grade8TestQuestion(
            id = "yks_p_t61_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 61 (2024-2026 YDT İngilizce - Türkçe Çeviri VI)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Excessive use of chemical fertilisers and pesticides causes considerable harm to the environment, making the soil impervious and reducing fertility.\n\n48. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2025-YDT)",
            optionA = "Kimyasal gübrelerin ve tarım ilaçlarının aşırı kullanımı, toprağı su geçirmez hâle getirip verimliliği azalttığı için çevreye önemli ölçüde zarar verir.",
            optionB = "Toprağı su geçirmez hâle getirerek verimliliği azaltan kimyasal gübrelerin ve tarım ilaçlarının aşırı kullanımı, çevreye önemli ölçüde zarar verir.",
            optionC = "Çevreye önemli ölçüde zarar veren kimyasal gübreler ve tarım ilaçları, aşırı kullanıldıkları takdirde toprak su geçirmez hâle gelir ve verimlilik azalır.",
            optionD = "Aşırı kullanılan kimyasal gübreler ve tarım ilaçları, çevreye önemli ölçüde zarar verip toprağı su geçirmez hâle getirir ve verimliliği azaltır.",
            optionE = "Kimyasal gübrelerin ve tarım ilaçlarının aşırı kullanımı, toprağı su geçirmez hâle getirerek ve verimliliği azaltarak çevreye önemli ölçüde zarar verir.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Özne: 'Excessive use of chemical fertilisers and pesticides' (Kimyasal gübrelerin ve tarım ilaçlarının aşırı kullanımı). Tarz/sonuç bildiren ulaç yapısı: 'making the soil impervious and reducing fertility' (toprağı su geçirmez hâle getirerek ve verimliliği azaltarak). Yüklem ve tümleç: 'causes considerable harm to the environment' (çevreye önemli ölçüde zarar verir). E seçeneği bu yapıyı birebir karşılar.",
            illustrationEmoji = "🧪"
        ),

        // Translation 49: Large number speakers language differentiation impede communication (2026-YDT Soru 49)
        Grade8TestQuestion(
            id = "yks_p_t61_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 61 (2024-2026 YDT İngilizce - Türkçe Çeviri VI)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "As languages spoken by large numbers of people often display considerable degrees of differentiation, this may at times impede the effective communication between speakers of the same language living in different locations.\n\n49. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2026-YDT)",
            optionA = "Geniş kitlelerin konuştuğu diller genellikle önemli farklar gösterir, bu durumda aynı dilin farklı konumlarda yaşayan konuşurları arasındaki etkili iletişim bazen engellenebilir.",
            optionB = "Geniş kitleler tarafından konuşulan diller genellikle gözle görülür derecede farklılık gösterdiği için bu durum bazen aynı dilin farklı konumlarda yaşayan konuşurları arasındaki etkili iletişimi engelleyebilir.",
            optionC = "Aynı dilin farklı konumlarda yaşayan konuşurları arasındaki etkili iletişim, geniş kitlelerin konuştuğu dillerin gözle görülür şekilde farklılık göstermesi sebebiyle bazen sekteye uğrayabilir.",
            optionD = "Geniş kitleler tarafından konuşulan diller genellikle gözle görülür derecede farklılık gösterebildiği için bu durum bazen aynı dili konuşmalarına rağmen farklı yerlerde yaşayan insanlar arasındaki etkili iletişimi sekteye uğratır.",
            optionE = "Diller geniş kitleler tarafından konuşulduğunda genellikle gözle görülür şekilde farklılık gösterir ve böylece aynı dilin farklı konumlarda yaşayan konuşurları arasındaki etkili iletişim bazen engellenebilir.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Sebep cümlesi: 'As languages spoken by large numbers of people often display considerable degrees of differentiation' (Geniş kitleler tarafından konuşulan diller genellikle gözle görülür derecede farklılık gösterdiği için). Ana cümle: 'this may at times impede the effective communication between speakers of the same language living in different locations' (bu durum bazen aynı dilin farklı konumlarda yaşayan konuşurları arasındaki etkili iletişimi engelleyebilir). B seçeneği tam ve eksiksiz karşılıktır.",
            illustrationEmoji = "🗣️"
        ),

        // Translation 50: Mars proximity Earth Space Age mythology (2026-YDT Soru 50)
        Grade8TestQuestion(
            id = "yks_p_t61_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 61 (2024-2026 YDT İngilizce - Türkçe Çeviri VI)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "By virtue of its proximity to the Earth and the intriguing history of its astronomical observation, Mars has always held a special place in the science-fictional mythology of the Space Age.\n\n50. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2026-YDT)",
            optionA = "Dünya’ya yakın olması ve astronomik gözlem tarihinin merak uyandırması Mars’ın, Uzay Çağı’nın bilimkurgusal mitolojisinde her zaman özel bir yere sahip olmasına sebep olmuştur.",
            optionB = "Mars’ın Dünya’ya olan yakınlığı astronomik gözlem tarihi bakımından hep merak uyandırmıştır ve bu nedenle Uzay Çağı’nın bilimkurgusal mitolojisinde her zaman özel bir yere sahip olmuştur.",
            optionC = "Dünya’ya olan yakınlığı ve astronomik gözleminin merak uyandırıcı tarihi nedeniyle Mars, Uzay Çağı’nın bilimkurgusal mitolojisinde her zaman özel bir yere sahip olmuştur.",
            optionD = "Mars’ın Dünya’ya olan yakınlığı, onun astronomik gözlemini tarih boyunca merak uyandırıcı bir hâle getirmiş ve Mars, Uzay Çağı’na ait bilimkurgusal mitolojide hep özel bir yere sahip olmuştur.",
            optionE = "Mars, Uzay Çağı’nın bilimkurgusal mitolojisinde daima özel bir yere sahip olmuştur çünkü Dünya’ya olan yakınlığı Mars’ın astronomik açıdan gözlemlenmesini merak uyandırıcı bir hâle getirmiştir.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. 'By virtue of...' (... nedeniyle / sayesinde). 'By virtue of its proximity to the Earth and the intriguing history of its astronomical observation' (Dünya’ya olan yakınlığı ve astronomik gözleminin merak uyandırıcı tarihi nedeniyle). Ana cümle: 'Mars has always held a special place in the science-fictional mythology of the Space Age' (Mars, Uzay Çağı’nın bilimkurgusal mitolojisinde her zaman özel bir yere sahip olmuştur). C seçeneği ögelerin dizilimini ve anlamını eksiksiz yansıtır.",
            illustrationEmoji = "🪐"
        ),

        // Translation 51: Computers technological advances algorithm answer (2026-YDT Soru 51)
        Grade8TestQuestion(
            id = "yks_p_t61_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 61 (2024-2026 YDT İngilizce - Türkçe Çeviri VI)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Although computers grow powerful over time thanks to the technological advances, researchers agree that there are some problems that no algorithm can answer, no matter how developed they are.\n\n51. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2026-YDT)",
            optionA = "Bilgisayarlar teknolojik gelişmeler sayesinde zamanla güçlense de araştırmacılar, bilgisayarlar ne kadar gelişmiş olurlarsa olsun hiçbir algoritmanın cevaplayamayacağı bazı problemler olduğu konusunda hemfikirdir.",
            optionB = "Bilgisayarlar teknolojik gelişmeler sayesinde zamanla güçlenmektedir ancak araştırmacılar bilgisayarlar ne kadar gelişmiş olurlarsa olsun hâlâ bir algoritma tarafından cevaplanamayacak bazı problemler olacağı konusunda hemfikirdir.",
            optionC = "Araştırmacılar, bilgisayarların ne kadar güçlü olduğuna bakmaksızın hiçbir algoritmanın cevaplayamayacağı bazı problemler olduğu konusunda hemfikirdir ancak bilgisayarlar teknolojik gelişmelerle birlikte zamanla daha da güçlenmektedir.",
            optionD = "Araştırmacılar zamanla daha da güçlenen bilgisayarlara rağmen bazı problemlerin, bilgisayarların teknolojik gelişmeler sayesinde ne kadar gelişmiş olduklarına bakılmaksızın hiçbir algoritma tarafından cevaplanamayacağı konusunda hemfikirdir.",
            optionE = "Bilgisayarlar teknolojik gelişmelerle birlikte zamanla güçlense de araştırmacılar, bazı problemlerin bilgisayarların ne kadar gelişmiş olduğuna bakılmaksızın hiçbir algoritma tarafından cevaplanamayacağı konusunda hemfikirdir.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Zıtlık yan cümlesi: 'Although computers grow powerful over time thanks to the technological advances' (Bilgisayarlar teknolojik gelişmeler sayesinde zamanla güçlense de). Ana cümle ve nesnesi: 'researchers agree that there are some problems that no algorithm can answer, no matter how developed they are' (araştırmacılar, bilgisayarlar ne kadar gelişmiş olurlarsa olsun hiçbir algoritmanın cevaplayamayacağı bazı problemler olduğu konusunda hemfikirdir). A seçeneği 'no matter how' (ne kadar ... olursa olsun) yapısını ve cümlenin tüm ögelerini tam karşılar.",
            illustrationEmoji = "💻"
        )
    )

    // --- TEST 62: 2026 Çeviri VII & 2018-2019 Türkçe - İngilizce Çeviri I (Sorular 52 - 54 & 1 - 7) ---
    val test62Questions: List<Grade8TestQuestion> = listOf(
        // Translation 52: Yeomen farmers Scandinavian society public assembly (2026-YDT Soru 52)
        Grade8TestQuestion(
            id = "yks_p_t62_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 62 (2026 Çeviri VII & 2018-2019 Tr-Eng Çeviri I)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Farmers called yeomen, forming the basis of medieval Scandinavian society, made decisions affecting the community by meeting at regular intervals at a local public assembly, where the king attended as a guest.\n\n52. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2026-YDT)",
            optionA = "Kralın konuk olarak katıldığı yerel halk meclisinde düzenli olarak buluşup toplumu etkileyen kararlar aldıkları için yeomen adı verilen çiftçiler, Orta Çağ İskandinav toplumunun temelini oluştururdu.",
            optionB = "Orta Çağ İskandinav toplumunun temelini oluşturan yeomen adı verilen çiftçiler, kralın konuk olarak katıldığı yerel halk meclisinde düzenli aralıklarla buluşarak toplumu etkileyen kararlar alırdı.",
            optionC = "Orta Çağ İskandinav toplumunun temelini oluşturan yeomen adı verilen çiftçiler, kral konuk olduğunda düzenli aralıklarla yerel halk meclisinde buluşup toplumu etkileyen kararlar alırdı.",
            optionD = "Yeomen adı verilen çiftçilerin düzenli aralıklarla buluştuğu ve toplumu etkileyen kararlar verdiği Orta Çağ İskandinav toplumunun temelini oluşturan yerel halk meclisine kral konuk olarak katılırdı.",
            optionE = "Toplumu etkileyen kararlar verdikleri için Orta Çağ İskandinav toplumunun temelini oluşturan yeomen adı verilen çiftçiler, kralın konuk olarak katıldığı yerel halk meclisinde düzenli aralıklarla buluşurdu.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Özne: 'Farmers called yeomen, forming the basis of medieval Scandinavian society' (Orta Çağ İskandinav toplumunun temelini oluşturan yeomen adı verilen çiftçiler). Yüklem ve tümleçler: 'made decisions affecting the community by meeting at regular intervals at a local public assembly, where the king attended as a guest' (kralın konuk olarak katıldığı yerel halk meclisinde düzenli aralıklarla buluşarak toplumu etkileyen kararlar alırdı). B seçeneği birebir örtüşür.",
            illustrationEmoji = "🌾"
        ),

        // Translation 53: Sagas Viking warriors oral transmission 1200s (2026-YDT Soru 53)
        Grade8TestQuestion(
            id = "yks_p_t62_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 62 (2026 Çeviri VII & 2018-2019 Tr-Eng Çeviri I)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "As the sagas, narratives that describe the deeds of notable Viking warriors, were passed along orally and not written down until the 1200s, there are various versions of each popular saga.\n\n53. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2026-YDT)",
            optionA = "Sagalar ünlü Viking savaşçıların kahramanlıklarını sözlü olarak ileten hikâyelerdir ve 1200’lere kadar yazılmadıkları için her popüler saganın farklı uyarlamaları bulunmaktadır.",
            optionB = "Ünlü Viking savaşçıların kahramanlıklarını anlatan hikâyeler olan sagalar sözlü olarak iletildiği ve 1200’lere kadar yazılmadığı için her popüler saganın farklı uyarlamaları bulunmaktadır.",
            optionC = "Ünlü Viking savaşçıların kahramanlıklarını anlatan hikâyeler olan sagaların popüler olanları farklı uyarlamalara sahiptir çünkü 1200’lere kadar sözlü olarak iletilerek yazılmamışlardır.",
            optionD = "Ünlü Viking savaşçıların kahramanlıklarını anlatan hikâyeler olan sagalar, 1200’lere kadar yazılmayıp sözlü olarak iletildiği için her popüler saga farklı uyarlamalara sahiptir.",
            optionE = "Ünlü Viking savaşçıların kahramanlıklarını anlatan hikâyeler olan sagalar, 1200’lere kadar yazılmadığı için sözlü olarak iletilen farklı popüler uyarlamalara sahiptir.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Sebep yan cümleciği: 'As the sagas, narratives that describe the deeds of notable Viking warriors, were passed along orally and not written down until the 1200s' (Ünlü Viking savaşçıların kahramanlıklarını anlatan hikâyeler olan sagalar sözlü olarak iletildiği ve 1200’lere kadar yazılmadığı için). Ana cümle: 'there are various versions of each popular saga' (her popüler saganın farklı uyarlamaları bulunmaktadır). B seçeneği tüm ögeleriyle kusursuzdur.",
            illustrationEmoji = "⚔️"
        ),

        // Translation 54: Archaeologists Neolithic Anatolia farming herding settlements (2026-YDT Soru 54)
        Grade8TestQuestion(
            id = "yks_p_t62_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 62 (2026 Çeviri VII & 2018-2019 Tr-Eng Çeviri I)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Archaeologists have uncovered a number of settlements which had been established in Anatolia during the Neolithic period by people who obtained their food by farming and herding instead of hunting and gathering.\n\n54. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2026-YDT)",
            optionA = "Arkeologlar, Neolitik Dönem’de Anadolu’daki birçok yerleşim yerinin, yiyeceklerini avcılık ve toplayıcılık yerine tarım ve hayvancılıktan elde eden insanlar tarafından kurulduğunu ortaya çıkarmıştır.",
            optionB = "Arkeologların ortaya çıkardığı Neolitik Dönem’de Anadolu’da kurulmuş olan birçok yerleşim yeri, avcılık ve toplayıcılık yapmak yerine yiyeceklerini tarım ve hayvancılıktan elde eden insanlar tarafından kurulmuştur.",
            optionC = "Arkeologlar, avcılık ve toplayıcılık yapmak yerine yiyeceklerini tarım ve hayvancılıktan elde eden insanlar tarafından Neolitik Dönem’de Anadolu’da kurulmuş olan birçok yerleşim yerini ortaya çıkarmıştır.",
            optionD = "Arkeologların Anadolu’da keşfettiği Neolitik Dönem’e dayanan birçok yerleşim yeri, yiyeceklerini avcılık ve toplayıcılık yaparak değil tarım ve hayvancılık yaparak elde eden insanlar tarafından kurulmuştur.",
            optionE = "Arkeologlar, avcılık ve toplayıcılık yapmaktansa yiyeceklerini tarım ve hayvancılıktan elde eden insanların, Anadolu’daki birçok yerleşim yerini Neolitik Dönem’de kurduğunu ortaya çıkarmıştır.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Özne: 'Archaeologists' (Arkeologlar). Nesne: 'a number of settlements which had been established in Anatolia during the Neolithic period by people who obtained their food by farming and herding instead of hunting and gathering' (avcılık ve toplayıcılık yapmak yerine yiyeceklerini tarım ve hayvancılıktan elde eden insanlar tarafından Neolitik Dönem’de Anadolu’da kurulmuş olan birçok yerleşim yerini). Yüklem: 'have uncovered' (ortaya çıkarmıştır). C seçeneğinde nesne doğrudan aktarılmıştır.",
            illustrationEmoji = "🏺"
        ),

        // Translation TR-EN 1: Air pollution car exhausts household products (2018-YDT Soru 1)
        Grade8TestQuestion(
            id = "yks_p_t62_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 62 (2026 Çeviri VII & 2018-2019 Tr-Eng Çeviri I)",
            promptText = TRANSLATION_TR_EN_PROMPT,
            questionText = "Hava kirliliğini duyduğumuzda araba egzozlarını ve büyük fabrikaları düşünürüz, fakat hava kirliliğinin en büyük kaynağı saç spreyi ve şampuan gibi evde kullanılan ürünlerdir.\n\n1. Verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz: (2018-YDT)",
            optionA = "When we hear air pollution, we think of the exhausts from cars and large factories, but household items including hair spray and shampoo cause more air pollution.",
            optionB = "While we think that car exhausts and large factories are responsible for air pollution, hair spray, shampoo and other household items are the biggest sources of air pollution.",
            optionC = "When we hear air pollution, we think of car exhausts and large factories, but the biggest source of air pollution is household items such as hair spray and shampoo.",
            optionD = "Though household items such as hair spray and shampoo are the biggest causes of air pollution, we think of car exhausts and large factories when we hear the air pollution.",
            optionE = "Contrary to what we think when we hear air pollution, household items such as hair spray and shampoo generate more air pollution than the exhausts from cars and large factories.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. 'Hava kirliliğini duyduğumuzda araba egzozlarını ve büyük fabrikaları düşünürüz' -> 'When we hear air pollution, we think of car exhausts and large factories', 'fakat hava kirliliğinin en büyük kaynağı saç spreyi ve şampuan gibi evde kullanılan ürünlerdir' -> 'but the biggest source of air pollution is household items such as hair spray and shampoo'. C seçeneği cümlenin her iki kısmını da eksiksiz ve birebir karşılar.",
            illustrationEmoji = "💨"
        ),

        // Translation TR-EN 2: Dinosaurs birds similarities discoveries (2018-YDT Soru 2)
        Grade8TestQuestion(
            id = "yks_p_t62_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 62 (2026 Çeviri VII & 2018-2019 Tr-Eng Çeviri I)",
            promptText = TRANSLATION_TR_EN_PROMPT,
            questionText = "Dinozorlarla ilgili yapılan birçok güncel keşif, dinozorların kuşlarla paylaştığı benzerliklerin eskiden düşündüğümüzden çok daha fazla olduğunu vurgulamıştır.\n\n2. Verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz: (2018-YDT)",
            optionA = "Unlike what we once believed, dinosaurs have a lot more in common with birds, as emphasised by many recent discoveries.",
            optionB = "The shared similarities between dinosaurs and birds highlighted in recent discoveries are more than we thought in the past.",
            optionC = "According to several recent discoveries about dinosaurs, it is highlighted that the similarities they share with birds are much more than we once thought.",
            optionD = "Most latest discoveries have stressed that dinosaurs share many more similarities with birds than we believed in the past.",
            optionE = "Many recent discoveries made about dinosaurs have emphasised that the similarities they share with birds are much more than we once thought.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Özne: 'Dinozorlarla ilgili yapılan birçok güncel keşif' -> 'Many recent discoveries made about dinosaurs'. Yüklem: 'vurgulamıştır' -> 'have emphasised that...'. Nesne cümleciği: 'the similarities they share with birds are much more than we once thought' (dinozorların kuşlarla paylaştığı benzerliklerin eskiden düşündüğümüzden çok daha fazla olduğunu). Doğru dizilim E seçeneğindedir.",
            illustrationEmoji = "🦖"
        ),

        // Translation TR-EN 3: Earliest cities Eurasia Nile human life (2018-YDT Soru 3)
        Grade8TestQuestion(
            id = "yks_p_t62_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 62 (2026 Çeviri VII & 2018-2019 Tr-Eng Çeviri I)",
            promptText = TRANSLATION_TR_EN_PROMPT,
            questionText = "Avrasya’da ve Afrika’nın Nil bölgesinde ilk şehirlerin ortaya çıkması, insan hayatında hâlâ etkileri süren birçok değişikliğe sebep olmuştur.\n\n3. Verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz: (2018-YDT)",
            optionA = "The rise of the earliest cities in Eurasia and the Nile area of Africa is known to have introduced lots of changes in human life, the effects of which we still experience.",
            optionB = "The rise of the earliest cities in Eurasia and the Nile area of Africa led to many changes that still have effects on human life.",
            optionC = "The earliest cities emerged in Eurasia and the Nile area of Africa resulting in a number of changes that still continue to affect human life.",
            optionD = "Several changes that took place due to the rise of the earliest cities in Eurasia and the Nile area of Africa have continued to be experienced in human life today.",
            optionE = "Upon the emergence of the earliest cities in Eurasia and the Nile area of Africa, a number of changes were introduced into the lives of humans and their effects still continue today.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Özne: 'Avrasya’da ve Afrika’nın Nil bölgesinde ilk şehirlerin ortaya çıkması' -> 'The rise of the earliest cities in Eurasia and the Nile area of Africa'. Yüklem: 'sebep olmuştur' -> 'led to'. Nesne: 'many changes that still have effects on human life' (insan hayatında hâlâ etkileri süren birçok değişikliğe). B seçeneği tüm ögeleri tam karşılar.",
            illustrationEmoji = "🏙️"
        ),

        // Translation TR-EN 4: Jane Austen English writer novel modern character (2018-YDT Soru 4)
        Grade8TestQuestion(
            id = "yks_p_t62_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 62 (2026 Çeviri VII & 2018-2019 Tr-Eng Çeviri I)",
            promptText = TRANSLATION_TR_EN_PROMPT,
            questionText = "İngiliz yazar Jane Austen, gündelik hayattaki sıradan insanları ele alma şekliyle romana modern bir karakter kazandıran ilk yazardır.\n\n4. Verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz: (2018-YDT)",
            optionA = "Jane Austen, who was the first to give the novel its modern character through her treatment of ordinary people in everyday life, was an English writer.",
            optionB = "The English writer Jane Austen was the first writer to give the novel its modern character through her treatment of ordinary people in everyday life.",
            optionC = "Jane Austen, the first English writer, gave the novel its modern character through her treatment of ordinary people in everyday life.",
            optionD = "Jane Austen was the first English writer giving the modern novel its character by her treatment of ordinary people in everyday life.",
            optionE = "The novel got its first modern character from the English writer Jane Austen’s treatment of ordinary people in everyday life.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Özne: 'İngiliz yazar Jane Austen' -> 'The English writer Jane Austen'. Yüklem ve isim tamlaması: 'romana modern bir karakter kazandıran ilk yazardır' -> 'was the first writer to give the novel its modern character'. Zarf: 'gündelik hayattaki sıradan insanları ele alma şekliyle' -> 'through her treatment of ordinary people in everyday life'. B seçeneği eksiksiz ve doğrudur.",
            illustrationEmoji = "✍️"
        ),

        // Translation TR-EN 5: Money form of payment method of exchange (2018-YDT Soru 5)
        Grade8TestQuestion(
            id = "yks_p_t62_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 62 (2026 Çeviri VII & 2018-2019 Tr-Eng Çeviri I)",
            promptText = TRANSLATION_TR_EN_PROMPT,
            questionText = "Para, insanların sattığı eşyalar ya da yaptığı iş için ödeme yapmak amacıyla yaygın olarak kullanılan bir ödeme biçimi veya bir değiş tokuş yöntemidir.\n\n5. Verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz: (2018-YDT)",
            optionA = "Money is a form of payment or method of exchange that is widely used to pay for goods people sell or work that they do.",
            optionB = "Money, a form of payment or method of exchange, is widely used in order to pay for goods people sell or work that they do.",
            optionC = "In order to pay for goods people sell or work that they do, money is widely used as a form of payment or method of exchange.",
            optionD = "Being a form of payment or method of exchange, money is widely used to pay for goods people sell or work that they do.",
            optionE = "Money is widely used to pay for goods people sell or work that they do as it is a form of payment or method of exchange.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Özne: 'Para' -> 'Money'. Yüklem: 'bir ödeme biçimi veya bir değiş tokuş yöntemidir' -> 'is a form of payment or method of exchange'. Sıfat cümleciği: 'insanların sattığı eşyalar ya da yaptığı iş için ödeme yapmak amacıyla yaygın olarak kullanılan' -> 'that is widely used to pay for goods people sell or work that they do'. A seçeneği birebir yapıdadır.",
            illustrationEmoji = "💰"
        ),

        // Translation TR-EN 6: Food safety agencies cloned animals offspring (2018-YDT Soru 6)
        Grade8TestQuestion(
            id = "yks_p_t62_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 62 (2026 Çeviri VII & 2018-2019 Tr-Eng Çeviri I)",
            promptText = TRANSLATION_TR_EN_PROMPT,
            questionText = "Gıda güvenliği kuruluşları, klonlanan hayvanlar ve onların yavrularından elde edilen yiyeceklerin insan tüketimi için güvenli olup olmadığına dair hiçbir bilimsel gerekçe olmadığını beyan ettiler.\n\n6. Verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz: (2018-YDT)",
            optionA = "Food safety agencies have declared that they have not yet found any scientific reasons concerning the safe consumption of food from cloned animals and their offspring by humans.",
            optionB = "There are no scientific reasons whether people can safely consume food from cloned animals and their offspring, which has been declared by food safety agencies.",
            optionC = "There are no scientific reasons declared by food safety agencies as to whether food from cloned animals and their offspring is safe for human consumption.",
            optionD = "Food safety agencies have declared that whether food from cloned animals and their offspring is safe for human consumption cannot be explained with any scientific reasons.",
            optionE = "Food safety agencies have declared that there are no scientific reasons whether food from cloned animals and their offspring is safe for human consumption.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Özne: 'Gıda güvenliği kuruluşları' -> 'Food safety agencies'. Yüklem: 'beyan ettiler' -> 'have declared that...'. Nesne cümleciği: 'there are no scientific reasons whether food from cloned animals and their offspring is safe for human consumption' (klonlanan hayvanlar ve onların yavrularından elde edilen yiyeceklerin insan tüketimi için güvenli olup olmadığına dair hiçbir bilimsel gerekçe olmadığını). E seçeneği eksiksizdir.",
            illustrationEmoji = "🐑"
        ),

        // Translation TR-EN 7: Kidneys water consumption electrolytes cells (2019-YDT Soru 7)
        Grade8TestQuestion(
            id = "yks_p_t62_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 62 (2026 Çeviri VII & 2018-2019 Tr-Eng Çeviri I)",
            promptText = TRANSLATION_TR_EN_PROMPT,
            questionText = "Böbreklerimizin kaldırabileceğinden daha fazla su tüketirsek, kanımızdaki sodyum ve diğer elektrolitlerin yoğunluğu azalmaya başlar ve belirli bir noktadan sonra hücrelerimiz kontrolsüz bir şekilde su emer.\n\n7. Verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz: (2019-YDT)",
            optionA = "Even if more water than our kidneys can tolerate is consumed, the concentration of sodium and other electrolytes in our blood can begin to drop and beyond a certain point, our cells uncontrollably absorb this water.",
            optionB = "When we consume more water than our kidneys can tolerate, the concentration of sodium and other electrolytes in our blood drops and beyond a certain point, excessive water will be absorbed uncontrollably by our cells.",
            optionC = "Consuming more water than our kidneys can tolerate will decrease the concentration of sodium and other electrolytes in our blood and beyond a certain point, our cells will uncontrollably absorb water.",
            optionD = "If we consume more water than our kidneys can tolerate, the concentration of sodium and other electrolytes in our blood begins to drop and beyond a certain point, our cells uncontrollably absorb water.",
            optionE = "The concentration of sodium and other electrolytes in our blood begins to drop and beyond a certain point, our cells will uncontrollably absorb water when more water than our kidneys can tolerate is consumed.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Şart cümleciği: 'Böbreklerimizin kaldırabileceğinden daha fazla su tüketirsek' -> 'If we consume more water than our kidneys can tolerate'. Temel cümle: 'the concentration of sodium and other electrolytes in our blood begins to drop' (kanımızdaki sodyum ve diğer elektrolitlerin yoğunluğu azalmaya başlar) 'and beyond a certain point, our cells uncontrollably absorb water' (ve belirli bir noktadan sonra hücrelerimiz kontrolsüz bir şekilde su emer). D seçeneği tam ve eksiksiz çeviridir.",
            illustrationEmoji = "💧"
        )
    )
}
