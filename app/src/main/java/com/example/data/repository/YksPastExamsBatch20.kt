package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch20 contains Batch 20 of official YKS/YDT past exam questions.
 * - Test 58: Questions 12 - 21 (2019-2021 YDT İngilizce - Türkçe Çeviri III)
 */
object YksPastExamsBatch20 {

    private const val TRANSLATION_EN_TR_PROMPT = "Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz."

    // --- TEST 58: 2019-2021 YDT İngilizce - Türkçe Çeviri III (Sorular 12 - 21) ---
    val test58Questions: List<Grade8TestQuestion> = listOf(
        // Translation 12: Aegean civilisation Crete island (2019-YDT Soru 12)
        Grade8TestQuestion(
            id = "yks_p_t58_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 58 (2019-2021 YDT İngilizce - Türkçe Çeviri III)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "The first civilisation in the Aegean world emerged with the settlement of people on the island of Crete in 6000 BCE, but the island reached the height of its power between the years of 2200 and 1450 BCE.\n\n12. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2019-YDT)",
            optionA = "Ege coğrafyasının ilk medeniyeti, MÖ 6000 yılında insanların Girit Adası’na yerleşmesiyle birlikte zenginleşmiş olsa da gücünün zirvesine ancak MÖ 2200 ve 1450 yılları arasında ulaşmıştır.",
            optionB = "İnsanlar, Girit Adası’na MÖ 6000 yılında yerleşmeye başladığında ada, hâlihazırda Ege coğrafyasının önemli bir medeniyetiydi ama gücünün zirvesine ulaşması MÖ 2200 ve 1450 yıllarını bulmuştu.",
            optionC = "Ege coğrafyasındaki ilk medeniyet, insanların MÖ 6000 yılında Girit Adası’na yerleşmesi ile ortaya çıkmış fakat ada, gücünün zirvesine MÖ 2200 ve 1450 yılları arasında ulaşmıştır.",
            optionD = "Dünyadaki ilk Ege medeniyeti MÖ 6000 yılında Girit Adası’na olan yerleşimle oluşmuştur ancak ada, en iyi zamanlarını MÖ 2200 ve 1450 yılları arasında yaşamıştır.",
            optionE = "Dünyadaki ilk Ege medeniyeti, insanların MÖ 6000 yılında Girit Adası’na yerleşmesinin ardından gelişmeye başlamıştır ancak MÖ 2200 ve 1450 yılları arası adanın gücünün en çok arttığı zamanlardır.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. İlk kısım: 'The first civilisation in the Aegean world emerged with the settlement of people on the island of Crete in 6000 BCE' (Ege coğrafyasındaki ilk medeniyet, insanların MÖ 6000 yılında Girit Adası’na yerleşmesi ile ortaya çıkmış). İkinci kısım: 'but the island reached the height of its power between the years of 2200 and 1450 BCE' (fakat ada, gücünün zirvesine MÖ 2200 ve 1450 yılları arasında ulaşmıştır). Birebir anlam ve bağlaç uyumu C seçeneğindedir.",
            illustrationEmoji = "🏛️"
        ),

        // Translation 13: Circle of friends greatest joys and dynamics (2020-YDT Soru 13)
        Grade8TestQuestion(
            id = "yks_p_t58_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 58 (2019-2021 YDT İngilizce - Türkçe Çeviri III)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Being part of a circle of friends is one of life’s greatest joys, but the dynamics of a group may sometimes be challenging.\n\n13. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2020-YDT)",
            optionA = "Bir arkadaş çevresinin parçası olmak hayattaki en büyük mutluluklardan biridir ancak bir grubun dinamiği bazen zorlayıcı olabilir.",
            optionB = "Arkadaşlardan oluşan bir çevrenin parçası olmak insanlara hayattaki en büyük mutluluklardan biriymiş gibi gelebilir ancak grup dinamiği bazen zorlayıcıdır.",
            optionC = "Bir grubun dinamiği bazen zorlayıcı olsa da bir arkadaş çevresinin parçası olmak hayattaki en büyük mutluluklardan biri olabilir.",
            optionD = "Hayattaki en büyük mutluluklardan biri, bir arkadaş çevresinin parçası olmaktır ama grup dinamiğini oluşturmak zorlayıcı olabilir.",
            optionE = "Bir grubun dinamiği her ne kadar bazen zorlayıcı olsa da bir arkadaş çevresinin parçası olmak insana hayattaki en büyük mutluluklardan birini verebilir.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Özne 'Being part of a circle of friends' (Bir arkadaş çevresinin parçası olmak), yüklem 'is one of life’s greatest joys' (hayattaki en büyük mutluluklardan biridir), bağlaç 'but' (ancak), devamındaki cümle ise 'the dynamics of a group may sometimes be challenging' (bir grubun dinamiği bazen zorlayıcı olabilir). A seçeneğinde tüm sözcükler ve yapılar birebir örtüşmektedir.",
            illustrationEmoji = "🤝"
        ),

        // Translation 14: TV watching four hours major health issue (2020-YDT Soru 14)
        Grade8TestQuestion(
            id = "yks_p_t58_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 58 (2019-2021 YDT İngilizce - Türkçe Çeviri III)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "People who watch television more than four hours a day are twice as likely to have a major health issue compared with those who watch less.\n\n14. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2020-YDT)",
            optionA = "Günde dört saatten fazla televizyon izleyen insanların, daha az izleyenlerle karşılaştırıldığında ciddi bir sağlık problemi yaşaması iki kat daha olasıdır.",
            optionB = "Günde dört saatten fazla televizyon izleyenler, daha az izleyenlerle kıyaslandığında iki kat daha ciddi bir sağlık problemi yaşayabilirler.",
            optionC = "Günde dört saatten fazla televizyon izleyen insanların karşılaştıkları ciddi sağlık problemlerinin, daha az izleyen insanlarınkiyle kıyaslandığında iki kat daha fazla olması muhtemeldir.",
            optionD = "Daha az televizyon izleyen insanlarla karşılaştırıldığında günde dört saatten fazla televizyon izleyen insanların ciddi bir sağlık problemi yaşama olasılığının iki kat arttığı düşünülmektedir.",
            optionE = "Günde dört saat daha fazla televizyon izleyenlerde ciddi bir sağlık problemiyle karşılaşma olasılığı, daha az izleyen insanlarınkine göre iki kat fazladır.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. 'People who watch television more than four hours a day' (Günde dört saatten fazla televizyon izleyen insanların), 'compared with those who watch less' (daha az izleyenlerle karşılaştırıldığında), 'are twice as likely to have a major health issue' (ciddi bir sağlık problemi yaşaması iki kat daha olasıdır). 'twice as likely to...' yapısını en doğru aktaran seçenek A'dır.",
            illustrationEmoji = "📺"
        ),

        // Translation 15: Nervous system controls alive body activities (2020-YDT Soru 15)
        Grade8TestQuestion(
            id = "yks_p_t58_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 58 (2019-2021 YDT İngilizce - Türkçe Çeviri III)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "All the activities that keep the body alive are constantly controlled by the nervous system which works 24 hours a day, collecting information about how body parts are working.\n\n15. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2020-YDT)",
            optionA = "Sinir sistemi 24 saat çalışarak uzuvların nasıl çalıştığı hakkında bilgi toplar ve bedeni canlı tutan tüm aktiviteleri sürekli kontrol eder.",
            optionB = "Bedeni canlı tutan bütün aktiviteler, uzuvların nasıl çalıştığı hakkında bilgi toplayarak günde 24 saat çalışan sinir sistemi tarafından sürekli kontrol edilir.",
            optionC = "Bedeni canlı tutan tüm aktiviteler, sinir sisteminin uzuvların nasıl çalıştığı hakkında sürekli bilgi toplaması ve 24 saat çalışmasıyla kontrol edilir.",
            optionD = "24 saat boyunca çalışan sinir sisteminin uzuvların nasıl çalıştığı hakkında bilgi toplaması sayesinde bedeni canlı tutan bütün aktiviteler sürekli denetlenir.",
            optionE = "Bedenin canlı kalmasını sağlayan bütün aktiviteler, sinir sisteminin 24 saat çalışması ve uzuvların nasıl çalıştığı hakkında sürekli bilgi toplanması ile denetlenir.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Cümle pasif yapılıdır: Sözde özne 'All the activities that keep the body alive' (Bedeni canlı tutan bütün aktiviteler), yüklem 'are constantly controlled by...' (... tarafından sürekli kontrol edilir). 'the nervous system which works 24 hours a day, collecting information about how body parts are working' ifadesi 'uzuvların nasıl çalıştığı hakkında bilgi toplayarak günde 24 saat çalışan sinir sistemi' şeklinde B seçeneğinde verilmiştir.",
            illustrationEmoji = "⚡"
        ),

        // Translation 16: Indian ocean formed last 120 million years (2020-YDT Soru 16)
        Grade8TestQuestion(
            id = "yks_p_t58_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 58 (2019-2021 YDT İngilizce - Türkçe Çeviri III)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "The Indian Ocean formed over the period of the last 120 million years as the landmasses of India and Australia moved away from Africa.\n\n16. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2020-YDT)",
            optionA = "Hindistan ve Avustralya kara parçalarının Afrika’dan ayrılması son 120 milyon yıllık süre zarfında Hint Okyanusu’nu meydana getirmiştir.",
            optionB = "Hint Okyanusu, son 120 milyon yıllık süreçte Hindistan ve Avustralya kara parçalarının Afrika’dan ayrılmasıyla meydana gelmiştir.",
            optionC = "Son 120 milyon yılda oluşan Hint Okyanusu, Hindistan ve Avustralya kara parçalarının Afrika’dan ayrılmasıyla meydana gelmiştir.",
            optionD = "Hint Okyanusu, yaklaşık 120 milyon yıl önce Hindistan ve Avustralya kara parçaları Afrika’dan ayrıldığı için oluşmuştur.",
            optionE = "Hint Okyanusu’nun son 120 milyon yılda oluşmasına sebep olan olay, Hindistan ve Avustralya kara parçalarının Afrika’dan ayrılmasıdır.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Cümlenin öznesi 'The Indian Ocean' (Hint Okyanusu), zarf tümleci 'over the period of the last 120 million years' (son 120 milyon yıllık süreçte), yan cümlecik 'as the landmasses of India and Australia moved away from Africa' (Hindistan ve Avustralya kara parçalarının Afrika’dan ayrılmasıyla), ana fiil ise 'formed' (meydana gelmiştir / oluşmuştur). Doğru dizilim B seçeneğindedir.",
            illustrationEmoji = "🌊"
        ),

        // Translation 17: Feelings of isolation and loneliness emotional disorders (2020-YDT Soru 17)
        Grade8TestQuestion(
            id = "yks_p_t58_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 58 (2019-2021 YDT İngilizce - Türkçe Çeviri III)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Feelings of isolation and loneliness form the core of most emotional disorders, so we need others’ support not to experience these feelings.\n\n17. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2020-YDT)",
            optionA = "Birçok duygusal rahatsızlığın temelinde soyutlanma ve yalnızlık hisleri bulunmaktadır bu yüzden bu tür duygulara kapılmamak için başkalarının desteğine ihtiyaç duyarız.",
            optionB = "Birçok duygusal rahatsızlığın temelini oluşturan soyutlanma ve yalnızlık hislerini yaşamamak için başkalarının desteğine ihtiyacımız vardır.",
            optionC = "Soyutlanma ve yalnızlık hisleri pek çok duygusal rahatsızlığın temelinde yer alır bu nedenle bu hislerden etkilenmemek için ihtiyacımız olan şey, başkalarının desteğidir.",
            optionD = "Soyutlanma ve yalnızlık hisleri birçok duygusal rahatsızlığın temelini oluşturur dolayısıyla bu duyguları yaşamamak için başkalarının desteğine ihtiyaç duyarız.",
            optionE = "Soyutlanma ve yalnızlık hisleri pek çok duygusal rahatsızlığın temelinde yatmaktadır bu nedenle bu hisleri yaşamak istemiyorsak başkalarından destek alabiliriz.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. İlk cümle: 'Feelings of isolation and loneliness form the core of most emotional disorders' (Soyutlanma ve yalnızlık hisleri birçok duygusal rahatsızlığın temelini oluşturur). Sonuç bağlacı: 'so' (dolayısıyla / bu yüzden). İkinci cümle: 'we need others’ support not to experience these feelings' (bu duyguları yaşamamak için başkalarının desteğine ihtiyaç duyarız). D seçeneği birebir karşılıktır.",
            illustrationEmoji = "🫂"
        ),

        // Translation 18: Industrialised countries 1 ton garbage per family (2020-YDT Soru 18)
        Grade8TestQuestion(
            id = "yks_p_t58_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 58 (2019-2021 YDT İngilizce - Türkçe Çeviri III)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "In highly industrialised countries, where most people have a modern way of life, an average family throws away over 1 ton of garbage every year.\n\n18. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2020-YDT)",
            optionA = "Birçok insanın modern bir hayat tarzının olduğu büyük oranda sanayileşmiş ülkelerde, ortalama bir aile her yıl 1 tonun üzerinde çöp atmaktadır.",
            optionB = "Büyük oranda sanayileşmiş ülkelerde birçok insanın modern bir hayat tarzının olmasından dolayı, ortalama bir aile her yıl 1 tonun üzerinde çöp atmaktadır.",
            optionC = "Büyük oranda sanayileşmiş çoğu ülkede modern bir hayat tarzı olan ortalama bir aile her yıl 1 tonun üzerinde çöp atmaktadır.",
            optionD = "Büyük oranda sanayileşmiş ülkelerde ortalama bir aile, birçok insan gibi modern bir hayat tarzına sahiptir ve yılda 1 tonun üzerinde çöp atmaktadır.",
            optionE = "Ortalama bir ailenin modern bir hayat tarzı olduğu büyük oranda sanayileşmiş ülkelerde, her yıl 1 tonun üzerinde çöp atılmaktadır.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Yer belirten relative clause yapısı: 'In highly industrialised countries, where most people have a modern way of life' (Birçok insanın modern bir hayat tarzının olduğu büyük oranda sanayileşmiş ülkelerde). Ana cümle: 'an average family throws away over 1 ton of garbage every year' (ortalama bir aile her yıl 1 tonun üzerinde çöp atmaktadır). A seçeneği eksiksiz ve gramer açısından birebirdir.",
            illustrationEmoji = "🗑️"
        ),

        // Translation 19: Water transmits sounds fish senses (2021-YDT Soru 19)
        Grade8TestQuestion(
            id = "yks_p_t58_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 58 (2019-2021 YDT İngilizce - Türkçe Çeviri III)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Because water transmits sounds, disperses chemicals, and conducts electricity better than air, fish rely less on their vision and more on their hearing, taste and smell.\n\n19. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2021-YDT)",
            optionA = "Su sesleri iletmekte, kimyasalları dağıtmakta, ve elektriği iletmekte havadan daha iyi olmasına rağmen balıklar duyma, tat alma ve koku alma duyularından daha çok görme duyusuna güvenir.",
            optionB = "Hava ile karşılaştırıldığında su, sesleri daha iyi ilettiği, kimyasalları daha iyi dağıttığı ve elektriği daha iyi ilettiği için balıklar görme duyuları yerine duyma, tat alma ve koku alma duyularına güvenir.",
            optionC = "Su, sesleri iletmekte, kimyasalları dağıtmakta ve elektriği iletmekte havadan daha iyi olduğu için balıklar görme yetilerine daha az, duyma, tat alma ve koku alma duyularına ise daha çok güvenir.",
            optionD = "Su, balıkların görme duyularına daha az, duyma, tat alma ve koku alma duyularına daha çok güvendiği yerdir; çünkü sesleri iletmekte, kimyasalları dağıtmakta ve elektriği iletmekte havadan daha iyidir.",
            optionE = "Duyma, tat alma ve koku alma duyuları, görme duyularına göre daha gelişmiş olduğu için balıklar, havadan daha iyi bir şekilde sesleri ileten, kimyasalları dağıtan, elektriği ileten suya güvenir.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. 'Because water transmits sounds, disperses chemicals, and conducts electricity better than air' (Su, sesleri iletmekte, kimyasalları dağıtmakta ve elektriği iletmekte havadan daha iyi olduğu için). Ana cümle: 'fish rely less on their vision and more on their hearing, taste and smell' (balıklar görme yetilerine daha az, duyma, tat alma ve koku alma duyularına ise daha çok güvenir). Doğru gramer ve anlam C seçeneğindedir.",
            illustrationEmoji = "🐟"
        ),

        // Translation 20: Rapidly industrialising nations China job opportunities women (2021-YDT Soru 20)
        Grade8TestQuestion(
            id = "yks_p_t58_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 58 (2019-2021 YDT İngilizce - Türkçe Çeviri III)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "In the rapidly industrialising nations such as China, globalisation has opened up new job opportunities for women who previously were not able to obtain paid employment.\n\n20. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2021-YDT)",
            optionA = "Önceden ücretli iş bulamayan kadınlar küreselleşme sayesinde Çin gibi hızla sanayileşen ülkelerde yeni iş fırsatları elde edebilmişlerdir.",
            optionB = "Küreselleşme, Çin gibi hızla sanayileşen ülkelerde daha önceleri ücretli iş bulamayan kadınlar için yeni iş olanakları doğurmuştur.",
            optionC = "Çin gibi hızla sanayileşen ülkelerde eskiden iş bulamayan kadınlar, küreselleşmenin doğurduğu yeni iş olanakları sayesinde ücretli işler bulabilmektedir.",
            optionD = "Çin gibi hızla sanayileşen ülkelerde kadınlar önceden ücretli iş bulamazken küreselleşmeyle birlikte onlara yeni iş olanakları doğmuştur.",
            optionE = "Küreselleşme, Çin gibi hızla sanayileşen ülkelerde yeni iş fırsatları sunarak daha önceleri iş bulamayan kadınların ücretli işlerde çalışmalarını sağlamıştır.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Cümlenin öznesi 'globalisation' (Küreselleşme), yüklemi 'has opened up new job opportunities' (yeni iş olanakları doğurmuştur / açmıştır). 'In the rapidly industrialising nations such as China' (Çin gibi hızla sanayileşen ülkelerde), 'for women who previously were not able to obtain paid employment' (daha önceleri ücretli iş bulamayan kadınlar için). B seçeneği özne ve tümleç dizilimini kusursuz sağlar.",
            illustrationEmoji = "💼"
        ),

        // Translation 21: Istanbul bridge Europe Asia symbol meeting place (2021-YDT Soru 21)
        Grade8TestQuestion(
            id = "yks_p_t58_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 58 (2019-2021 YDT İngilizce - Türkçe Çeviri III)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "As the bridge between Europe and Asia, Istanbul is often described as a symbol of Turkey as a whole, a meeting place of different ideas and cultures.\n\n21. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2021-YDT)",
            optionA = "Avrupa ile Asya arasındaki köprü olarak İstanbul, çoğunlukla farklı fikirlerin ve kültürlerin bir buluşma noktası, Türkiye’nin tamamının bir sembolü olarak tanımlanır.",
            optionB = "İstanbul, Avrupa ile Asya arasında bir köprü olduğu kadar çoğunlukla Türkiye’nin tamamının bir sembolü, farklı fikirlerin ve kültürlerin de bir buluşma noktası olarak tanımlanır.",
            optionC = "Çoğunlukla farklı fikirlerin ve kültürlerin bir buluşma noktası, Türkiye’nin tamamının da bir sembolü olarak betimlenen İstanbul, Avrupa ile Asya arasındaki köprüdür.",
            optionD = "Çoğunlukla Türkiye’nin tamamının bir sembolü, farklı fikirlerle kültürlerin de bir buluşma noktası olarak tanımlanan İstanbul, Avrupa ile Asya arasındaki köprüdür.",
            optionE = "Türkiye’nin tamamının bir sembolü olarak betimlenen İstanbul, Avrupa ile Asya arasındaki köprü olduğundan çoğunlukla farklı fikirlerin ve kültürlerin de buluşma noktasıdır.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Cümle başındaki zarf 'As the bridge between Europe and Asia' (Avrupa ile Asya arasındaki köprü olarak), özne 'Istanbul' (İstanbul), pasif yüklem 'is often described as...' (çoğunlukla ... olarak tanımlanır). 'a symbol of Turkey as a whole, a meeting place of different ideas and cultures' (farklı fikirlerin ve kültürlerin bir buluşma noktası, Türkiye’nin tamamının bir sembolü). Birebir eşleşen seçenek A'dır.",
            illustrationEmoji = "🌉"
        )
    )

    // --- TEST 59: 2021-2023 YDT İngilizce - Türkçe Çeviri IV (Sorular 22 - 31) ---
    val test59Questions: List<Grade8TestQuestion> = listOf(
        // Translation 22: Africa global warming effects source (2021-YDT Soru 22)
        Grade8TestQuestion(
            id = "yks_p_t59_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 59 (2021-2023 YDT İngilizce - Türkçe Çeviri IV)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Despite contributing very little to the source of the problem, many countries in Africa are already experiencing effects of global warming.\n\n22. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2021-YDT)",
            optionA = "Afrika’daki pek çok ülke küresel ısınma problemini hâlihazırda yaşamasına rağmen bu problemin kaynağına çok az etkileri vardır.",
            optionB = "Problemin kaynağında çok az payları olmasına rağmen Afrika’daki pek çok ülke küresel ısınmanın etkilerini hâlihazırda yaşamaktadır.",
            optionC = "Küresel ısınmanın etkilerini uzun süredir yaşayan Afrika’daki pek çok ülkenin problemin kaynağında çok az payı vardır.",
            optionD = "Problemin oluşmasında çok az payları olsa da Afrika’daki ülkelerin çoğu küresel ısınmadan çoktan beri etkilenmektedir.",
            optionE = "Afrika’daki ülkelerin çoğu küresel ısınmanın etkilerini çoktan deneyimledikleri hâlde problemin oluşmasında katkıları çok azdır.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. 'Despite contributing very little to the source of the problem' (Problemin kaynağında çok az payları / katkıları olmasına rağmen), özne 'many countries in Africa' (Afrika’daki pek çok ülke), yüklem 'are already experiencing effects of global warming' (küresel ısınmanın etkilerini hâlihazırda yaşamaktadır). B seçeneği birebir ve eksiksiz karşılıktır.",
            illustrationEmoji = "🌍"
        ),

        // Translation 23: Humanism Renaissance programme of thought (2021-YDT Soru 23)
        Grade8TestQuestion(
            id = "yks_p_t59_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 59 (2021-2023 YDT İngilizce - Türkçe Çeviri IV)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Humanism, the most characteristic intellectual movement of the Renaissance, was an educational and cultural programme of thought based on the study of ancient Greek and Roman literature.\n\n23. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2021-YDT)",
            optionA = "Rönesans’ın en önemli entelektüel hareketlerinden biri olan Hümanizm, eğitsel ve kültürel bir düşünce sistemiydi; öyle ki antik Yunan ve Roma edebiyatlarının anlaşılmasına dayanıyordu.",
            optionB = "Rönesans’ın önde gelen entelektüel hareketlerinden biri olan ve antik Yunan ve Roma edebiyatlarının öğrenilmesine dayanan Hümanizm eğitsel ve kültürel bir düşünce sistemiydi.",
            optionC = "Rönesans’ın en belirgin entelektüel hareketi olan Hümanizm, antik Yunan ve Roma edebiyatlarının incelenmesine dayalı eğitsel ve kültürel bir düşünce sistemiydi.",
            optionD = "Hümanizm, Rönesans’ın en belirgin entelektüel hareketlerinden biri olmasının yanı sıra antik Yunan ve Roma edebiyatlarının incelenmesine dayalı eğitsel ve kültürel bir düşünce sistemiydi.",
            optionE = "Hümanizm, antik Yunan ve Roma edebiyatlarının incelenmesine dayalı eğitsel ve kültürel bir düşünce sistemiydi ve aynı zamanda Rönesans’ın en belirgin entelektüel hareketiydi.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Özne ve ara söz: 'Humanism, the most characteristic intellectual movement of the Renaissance' (Rönesans’ın en belirgin entelektüel hareketi olan Hümanizm). Yüklem ve tamlama: 'was an educational and cultural programme of thought based on the study of ancient Greek and Roman literature' (antik Yunan ve Roma edebiyatlarının incelenmesine dayalı eğitsel ve kültürel bir düşünce sistemiydi). C seçeneği tüm ögeleriyle tam uyumludur.",
            illustrationEmoji = "📜"
        ),

        // Translation 24: Nitrogen in air volcanic eruptions Earth formation (2021-YDT Soru 24)
        Grade8TestQuestion(
            id = "yks_p_t59_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 59 (2021-2023 YDT İngilizce - Türkçe Çeviri IV)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "The high percentage of nitrogen in the air is a result of volcanic eruptions during the formation of the Earth.\n\n24. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2021-YDT)",
            optionA = "Havada bulunan yüksek orandaki nitrojen Dünya’nın oluşumu esnasındaki volkanik patlamaların bir sonucudur.",
            optionB = "Dünya’nın oluşumu esnasında havada bulunan nitrojen, volkanik patlamaların yüksek oranda olmasının bir sonucudur.",
            optionC = "Volkanik patlamaların sonucunda havada yüksek miktarda nitrojenin ortaya çıkması Dünya’nın oluşumu sırasında gerçekleşmiştir.",
            optionD = "Nitrojenin havada yüksek miktarda bulunmasının bir sebebi de Dünya’nın oluşumu sırasında gerçekleşen volkanik patlamalardır.",
            optionE = "Nitrojenin havada yüksek oranda bulunmasının sebebi olan volkanik patlamalar, Dünya’nın oluşumu sırasında meydana gelmiştir.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Özne 'The high percentage of nitrogen in the air' (Havada bulunan yüksek orandaki nitrojen), yüklem 'is a result of volcanic eruptions during the formation of the Earth' (Dünya’nın oluşumu esnasındaki volkanik patlamaların bir sonucudur). A seçeneği özne ve yüklemi doğru biçimde aktarır.",
            illustrationEmoji = "🌋"
        ),

        // Translation 25: Tattooing 45000 years ago paleoanthropological evidence (2022-YDT Soru 25)
        Grade8TestQuestion(
            id = "yks_p_t59_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 59 (2021-2023 YDT İngilizce - Türkçe Çeviri IV)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Though the paleoanthropological evidence suggests that tattooing likely emerged around 45,000 years ago, we cannot know for certain how old it is.\n\n25. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2022-YDT)",
            optionA = "Paleoantropolojik kanıtlar yaklaşık 45.000 yıl önce ortaya çıkmış olabileceğini gösterse de dövmeciliğin ne kadar eski olduğunu kesin olarak bilemeyiz.",
            optionB = "Dövmeciliğin ne kadar eski olduğu kesin olarak bilinmiyor ancak paleoantropolojik kanıtlara göre 45.000 yıl önce ortaya çıkmış olduğu düşünülüyor.",
            optionC = "Dövmeciliğin ne kadar eski olduğunu bilemesek de paleoantropolojik kanıtlar 45.000 yıl önce ortaya çıktığını göstermektedir.",
            optionD = "Paleoantropolojik kanıtlara göre 45.000 yıl önce ortaya çıkmış gibi görünse de dövmeciliğin ne kadar eski olduğunu kesinlikle bilemeyiz.",
            optionE = "Dövmeciliğin ne kadar eski olduğunu kesin olarak bilemeyiz ancak paleoantropolojik kanıtlara göre yaklaşık 45.000 yıl önce ortaya çıkmış olabilir.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. 'Though the paleoanthropological evidence suggests that tattooing likely emerged around 45,000 years ago' (Paleoantropolojik kanıtlar yaklaşık 45.000 yıl önce ortaya çıkmış olabileceğini gösterse de), ana cümle 'we cannot know for certain how old it is' (dövmeciliğin ne kadar eski olduğunu kesin olarak bilemeyiz). A seçeneği yapıyı ve anlamı birebir yansıtır.",
            illustrationEmoji = "✒️"
        ),

        // Translation 26: Africa animals habitat decline farming (2022-YDT Soru 26)
        Grade8TestQuestion(
            id = "yks_p_t59_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 59 (2021-2023 YDT İngilizce - Türkçe Çeviri IV)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Africa has been home to many different kinds of animals, though their numbers dramatically declined in the 1900s because large areas of their habitats were taken over for farming.\n\n26. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2022-YDT)",
            optionA = "Afrika’nın ev sahipliği yaptığı birçok farklı hayvan türünün sayısı, 1900’lerde bu hayvanların yaşam alanlarının büyük bir kısmı çiftçilik için ele geçirildiğinden oldukça azalmıştır.",
            optionB = "Afrika birçok farklı hayvan türüne ev sahipliği yapmaktadır fakat 1900’lerde yaşam alanlarının büyük bir kısmının çiftçilik için kullanılması sayılarını oldukça düşürmüştür.",
            optionC = "Afrika birçok farklı hayvan türüne ev sahipliği yapmaktadır ancak yaşam alanlarının büyük bir bölümü çiftçilik için ele geçirildiğinden sayıları 1900’lerde büyük ölçüde azalmıştır.",
            optionD = "Birçok farklı hayvan türüne ev sahipliği yapan Afrika’da, yaşam alanlarının büyük bir bölümü çiftçiliğe ayrıldığından, 1900’lerden itibaren hayvanların sayısında büyük bir düşüş yaşanmıştır.",
            optionE = "Afrika birçok farklı hayvan türüne ev sahipliği yapmıştır ancak 1900’lerde yaşam alanlarının büyük bir kısmı çiftçilik için kullanılan hayvanların sayısında büyük bir azalma yaşanmıştır.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. 'Africa has been home to many different kinds of animals' (Afrika birçok farklı hayvan türüne ev sahipliği yapmaktadır), 'though' (ancak / fakat), 'because large areas of their habitats were taken over for farming' (yaşam alanlarının büyük bir bölümü çiftçilik için ele geçirildiğinden), 'their numbers dramatically declined in the 1900s' (sayıları 1900’lerde büyük ölçüde azalmıştır). C seçeneği tüm bu bağlaç ve çatı ögelerini doğru aktarır.",
            illustrationEmoji = "🐘"
        ),

        // Translation 27: Amsterdam canals city centre walks (2022-YDT Soru 27)
        Grade8TestQuestion(
            id = "yks_p_t59_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 59 (2021-2023 YDT İngilizce - Türkçe Çeviri IV)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "The canals making up the city centre in Amsterdam are not only easy to get around on foot they also offer one of the most lovely walks in all of Europe.\n\n27. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2022-YDT)",
            optionA = "Hem yürüyerek gezmek için elverişli olan hem de tüm Avrupa’da en güzel yürüyüşlerden birini yapma imkânı veren kanallar Amsterdam’ın şehir merkezini oluşturur.",
            optionB = "Tüm Avrupa’da en güzel yürüyüş imkânlarından birini sunan kanallar hem Amsterdam’ın şehir merkezini oluşturur hem de yürüyerek gezmek için elverişlidir.",
            optionC = "Avrupa’da en güzel yürüyüşlerden birinin yapılabildiği kanallar Amsterdam’ın şehir merkezini oluşturur ve yürüyerek gezmeye elverişlidir.",
            optionD = "Amsterdam şehir merkezi yürüyerek gezmek için elverişli olan kanallardan oluşur ve bu kanallarda aynı zamanda tüm Avrupa’da en güzel yürüyüşlerden biri yapılabilir.",
            optionE = "Amsterdam şehir merkezini oluşturan kanallar hem yürüyerek gezmek için elverişlidir hem de tüm Avrupa’da en güzel yürüyüşlerden birini yapma imkânı sunar.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Özne 'The canals making up the city centre in Amsterdam' (Amsterdam şehir merkezini oluşturan kanallar), yüklem kısmı 'are not only easy to get around on foot' (hem yürüyerek gezmek için elverişlidir) 'they also offer one of the most lovely walks in all of Europe' (hem de tüm Avrupa’da en güzel yürüyüşlerden birini yapma imkânı sunar). E seçeneği eksiksiz ve doğrudur.",
            illustrationEmoji = "🛶"
        ),

        // Translation 28: Bows and arrows cave paintings (2022-YDT Soru 28)
        Grade8TestQuestion(
            id = "yks_p_t59_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 59 (2021-2023 YDT İngilizce - Türkçe Çeviri IV)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Many bows and arrows were depicted in cave paintings from 30,000 BCE onward, but none of the originals has survived until today.\n\n28. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2022-YDT)",
            optionA = "M.Ö. 30.000 yılından itibaren mağara duvarlarına resmedilen birçok yay ve okun hiçbir örneği günümüze kadar ulaşmamıştır.",
            optionB = "M.Ö. 30.000 yılından itibaren birçok yay ve ok mağara duvarlarına resmedilmiş ancak hiçbirinin aslı günümüze dek ulaşmamıştır.",
            optionC = "Birçok yay ve ok M.Ö. 30.000 yılından itibaren mağara duvarlarına resmedilmiş olmasına rağmen günümüzde hiçbirinin aslı bulunmamaktadır.",
            optionD = "Hiçbirinin aslı günümüze kadar ulaşmayan birçok yay ve ok, M.Ö. 30.000 yılında mağara duvarlarına resmedilmiştir.",
            optionE = "Yaklaşık M.Ö. 30.000 yılında çok sayıda yay ve ok mağara duvarlarına resmedilmiş ama asılları bugüne kadar gelememiştir.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. 'Many bows and arrows were depicted in cave paintings from 30,000 BCE onward' (M.Ö. 30.000 yılından itibaren birçok yay ve ok mağara duvarlarına resmedilmiş), 'but' (ancak), 'none of the originals has survived until today' (hiçbirinin aslı günümüze dek ulaşmamıştır). B seçeneği iki bağımsız cümlenin yapısını tam korur.",
            illustrationEmoji = "🏹"
        ),

        // Translation 29: Scientists inanimate objects winds waves (2022-YDT Soru 29)
        Grade8TestQuestion(
            id = "yks_p_t59_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 59 (2021-2023 YDT İngilizce - Türkçe Çeviri IV)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Scientists are interested not only in the actions of human beings and animals, but also in the actions of inanimate objects such as winds and waves.\n\n29. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2022-YDT)",
            optionA = "İnsanların ve hayvanların hareketleriyle ilgilenen bilim insanları, aynı zamanda rüzgârlar ve dalgalar gibi cansız nesnelerin hareketleriyle de ilgilenirler.",
            optionB = "Sadece insanların ve hayvanların hareketleriyle yetinmeyen bilim insanları, rüzgârlar ve dalgalar gibi cansız nesnelerin hareketleriyle de ilgilenirler.",
            optionC = "Bilim insanları, yalnızca insanların ve hayvanların hareketleriyle değil, aynı zamanda rüzgârlar ve dalgalar gibi cansız nesnelerin hareketleriyle de ilgilenirler.",
            optionD = "Bilim insanları, sadece insanların ve hayvanların hareketleriyle ilgilenmekle kalmayıp rüzgârlar ve dalgalar gibi cansız nesnelerin hareketlerini de merak ederler.",
            optionE = "Bilim insanlarının ilgilendikleri şeyler sadece insanların ve hayvanların hareketleri değil, aynı zamanda rüzgârlar ve dalgalar gibi cansız nesnelerin de hareketleridir.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Özne 'Scientists' (Bilim insanları), 'not only ... but also ...' kalıbı 'yalnızca ... değil, aynı zamanda ... ile de ilgilenirler' şeklinde çevrilir. 'in the actions of human beings and animals' (insanların ve hayvanların hareketleriyle), 'in the actions of inanimate objects such as winds and waves' (rüzgârlar ve dalgalar gibi cansız nesnelerin hareketleriyle). C seçeneği birebir örtüşür.",
            illustrationEmoji = "🌊"
        ),

        // Translation 30: Ancient Egyptians gods animals powers (2022-YDT Soru 30)
        Grade8TestQuestion(
            id = "yks_p_t59_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 59 (2021-2023 YDT İngilizce - Türkçe Çeviri IV)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Ancient Egyptians worshipped hundreds of gods, many of whom were represented by animals, and each one of them was thought to have specific powers.\n\n30. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2022-YDT)",
            optionA = "Özel güçlere sahip olduğuna inanılan yüzlerce tanrının pek çoğu hayvanlarla simgelenirdi ve eski Mısırlılar bu tanrıların her birine taparlardı.",
            optionB = "Eski Mısırlılar, pek çoğu hayvanlarla simgelenen yüzlerce tanrıya taparlardı ve bu tanrıların her birinin özel güçlere sahip olduğuna inanılırdı.",
            optionC = "Eski Mısırlıların taptığı yüzlerce tanrının pek çoğu hayvanlarla simgelenirdi ve bu tanrıların her birinin özel güçlere sahip olduğuna inanılırdı.",
            optionD = "Eski Mısırlılar, her birinin özel güçlere sahip olduğuna inanılan yüzlerce tanrıya taparlardı ve bunların pek çoğu hayvanlarla simgelenirdi.",
            optionE = "Eski Mısırlılar, her birinin özel güçlere sahip olduğuna inanılan ve pek çoğu hayvanlarla simgelenen yüzlerce tanrıya taparlardı.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. 'Ancient Egyptians worshipped hundreds of gods, many of whom were represented by animals' (Eski Mısırlılar, pek çoğu hayvanlarla simgelenen yüzlerce tanrıya taparlardı), 'and each one of them was thought to have specific powers' (ve bu tanrıların her birinin özel güçlere sahip olduğuna inanılırdı). B seçeneği iki bağımsız cümleyi ve sıfat cümleciğini doğru aktarır.",
            illustrationEmoji = "🦅"
        ),

        // Translation 31: Honesty and humility ego weakness (2023-YDT Soru 31)
        Grade8TestQuestion(
            id = "yks_p_t59_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 59 (2021-2023 YDT İngilizce - Türkçe Çeviri IV)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Honesty and humility can help establish emotional connections with others, yet some people, to protect their ego, see these traits as weaknesses.\n\n31. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2023-YDT)",
            optionA = "Dürüstlük ve tevazu, başkalarıyla duygusal bağlar kurmayı sağlayan özelliklerdir ancak bazı insanlar egolarını koruma amacıyla bu özellikleri zayıflık olarak görür.",
            optionB = "Her ne kadar egolarını korumak isteyen bazı insanlar dürüstlük ve tevazuyu zayıflık olarak görse de bu özellikler başkalarıyla duygusal bağlar kurmayı sağlayabilir.",
            optionC = "Dürüstlük ve tevazu, başkalarıyla duygusal bağlar kurmayı sağlayabilse de bu özellikler bazı insanlar tarafından egolarını korumak için zayıflık olarak nitelendirilebilir.",
            optionD = "Bazı insanlar egolarını korumak için dürüstlük ve tevazuyu zayıflık olarak değerlendirir fakat bunlar, başkalarıyla duygusal bağlar kurmayı sağlayan özelliklerdir.",
            optionE = "Dürüstlük ve tevazu, başkalarıyla duygusal bağlar kurmayı sağlayabilir ancak bazı insanlar egolarını korumak için bu özellikleri zayıflık olarak görür.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. 'Honesty and humility can help establish emotional connections with others' (Dürüstlük ve tevazu, başkalarıyla duygusal bağlar kurmayı sağlayabilir), 'yet' (ancak / fakat), 'some people, to protect their ego, see these traits as weaknesses' (bazı insanlar egolarını korumak için bu özellikleri zayıflık olarak görür). E seçeneğinde modal ('can help' -> 'sağlayabilir') ve amaç ifadesi ('to protect' -> 'korumak için') birebir karşılanmıştır.",
            illustrationEmoji = "🕊️"
        )
    )

    // --- TEST 60: 2023-2024 YDT İngilizce - Türkçe Çeviri V (Sorular 32 - 41) ---
    val test60Questions: List<Grade8TestQuestion> = listOf(
        // Translation 32: France study relaxing music surgery anxiety sedative (2023-YDT Soru 32)
        Grade8TestQuestion(
            id = "yks_p_t60_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 60 (2023-2024 YDT İngilizce - Türkçe Çeviri V)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "A study carried out in France has shown that listening to relaxing music before surgery was more effective at reducing anxiety than taking a sedative medication.\n\n32. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2023-YDT)",
            optionA = "Ameliyattan önce rahatlatıcı müzik dinlemenin endişeyi azaltmada sakinleştirici ilaç kullanmaktan daha etkili olduğu Fransa’da yapılan bir araştırmayla gösterilmiştir.",
            optionB = "Fransa’da yapılan bir araştırmada, ameliyattan önce sakinleştirici ilaç kullanmak yerine rahatlatıcı müzik dinlemenin endişeyi azaltmada daha etkili olduğu görülmüştür.",
            optionC = "Sakinleştirici ilaç kullanmaktansa rahatlatıcı müzik dinlemenin ameliyattan önce endişeyi azaltmada daha etkili olduğu Fransa’da yapılan bir araştırmayla ortaya konmuştur.",
            optionD = "Fransa’da yapılan bir araştırma, ameliyattan önce rahatlatıcı müzik dinlemenin endişeyi azaltmada sakinleştirici ilaç kullanmaktan daha etkili olduğunu göstermiştir.",
            optionE = "Ameliyattan önce sakinleştirici ilaç kullanmanın endişeyi azaltmada rahatlatıcı müzik dinlemekten daha etkili olduğunu Fransa’da yapılan bir araştırma göstermiştir.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Cümlenin öznesi 'A study carried out in France' (Fransa’da yapılan bir araştırma), ana yüklemi 'has shown that...' (olduğunu göstermiştir). 'listening to relaxing music before surgery was more effective at reducing anxiety than taking a sedative medication' (ameliyattan önce rahatlatıcı müzik dinlemenin endişeyi azaltmada sakinleştirici ilaç kullanmaktan daha etkili olduğunu). D seçeneği etken yapıyı ve nesne cümleciğini kusursuz yansıtır.",
            illustrationEmoji = "🎵"
        ),

        // Translation 33: Greeks Earth sphere sky dome stars (2023-YDT Soru 33)
        Grade8TestQuestion(
            id = "yks_p_t60_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 60 (2023-2024 YDT İngilizce - Türkçe Çeviri V)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "The Greeks developed the notion that the Earth was a sphere on which humans lived, while the sky was a spherical dome that held the stars and rotated around the Earth.\n\n33. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2023-YDT)",
            optionA = "Yunanların geliştirdiği fikre göre, Dünya insanların üzerinde yaşadığı bir küre iken gökyüzü yıldızları tutan ve Dünya’nın etrafında dönen küresel bir kubbedir.",
            optionB = "Dünya’nın insanların üzerinde yaşadığı bir küre, gökyüzünün ise yıldızları tutan ve Dünya’nın etrafında dönen küresel bir kubbe olduğu fikri, Yunanlar tarafından geliştirilmiştir.",
            optionC = "Yunanlar tarafından geliştirilen fikir, Dünya’nın insanların üzerinde yaşadığı bir küre, gökyüzünün ise yıldızları tutan ve Dünya’nın etrafında dönen küresel bir kubbe olduğu yönündedir.",
            optionD = "Yunanlar, Dünya’nın insanların üzerinde yaşadığı bir küre, gökyüzünün ise yıldızları tutan ve Dünya’nın etrafında dönen küresel bir kubbe olduğu fikrini geliştirmişlerdi.",
            optionE = "Dünya’nın insanların üzerinde yaşadığı bir küre, gökyüzünün ise yıldızları tutarak Dünya’nın etrafında dönen küresel bir kubbe olduğu fikri Yunanlara aittir.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Özne: 'The Greeks' (Yunanlar). Yüklem: 'developed the notion that...' (olduğu fikrini geliştirmişlerdi). Nesne: 'the Earth was a sphere on which humans lived, while the sky was a spherical dome that held the stars and rotated around the Earth' (Dünya’nın insanların üzerinde yaşadığı bir küre, gökyüzünün ise yıldızları tutan ve Dünya’nın etrafında dönen küresel bir kubbe olduğu). D seçeneği etken çatı ve öge dizilimini tam verir.",
            illustrationEmoji = "🌍"
        ),

        // Translation 34: 2050 world population food pressing concern (2023-YDT Soru 34)
        Grade8TestQuestion(
            id = "yks_p_t60_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 60 (2023-2024 YDT İngilizce - Türkçe Çeviri V)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Since the estimated world population for 2050 is 9.7 billion, growing enough food to feed a rapidly increasing global population is already a pressing concern.\n\n34. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2023-YDT)",
            optionA = "2050 yılı için tahmin edilen dünya nüfusu 9,7 milyar olduğundan hızla artan küresel nüfusa yetecek kadar yiyecek üretilmesi hâlihazırda acilen ele alınması gereken bir meseledir.",
            optionB = "Dünya nüfusunun 2050 yılında 9,7 milyar olacağı tahmin edildiğinden hızla artan küresel nüfus için yeterli miktarda yiyecek üretmek hâlihazırda acil bir sorun haline gelmiştir.",
            optionC = "2050 yılında dünya nüfusunun tahminen 9,7 milyar olacak olması, hızla artan küresel nüfusa yetecek kadar yiyecek üretimini hâlihazırda önemli bir mesele hâline getirmiştir.",
            optionD = "Dünya nüfusu 2050 yılında tahminen 9,7 milyar olacaksa, hızla artan küresel nüfusa yeterli miktarda yiyecek üretilmesi konusu hâlihazırda acilen ele alınması gereken bir meseledir.",
            optionE = "Dünya nüfusunun 2050 yılında 9,7 milyar olacağı tahmin edilmiştir bu yüzden hızla artan küresel nüfus için yeterince yiyecek üretmek hâlihazırda acilen çözülmesi gereken bir sorundur.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. 'Since the estimated world population for 2050 is 9.7 billion' (-dığından sebep bildiren yan cümle: 2050 yılı için tahmin edilen dünya nüfusu 9,7 milyar olduğundan), 'growing enough food to feed a rapidly increasing global population' (hızla artan küresel nüfusa yetecek kadar yiyecek üretilmesi), 'is already a pressing concern' (hâlihazırda acilen ele alınması gereken bir meseledir). A seçeneği eksiksizdir.",
            illustrationEmoji = "🌾"
        ),

        // Translation 35: Animal rights movement 1970s food experiment (2023-YDT Soru 35)
        Grade8TestQuestion(
            id = "yks_p_t60_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 60 (2023-2024 YDT İngilizce - Türkçe Çeviri V)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "The animal rights movement, which emerged in the 1970s, seeks to end the use of animals as sources of food and experimental subjects.\n\n35. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2023-YDT)",
            optionA = "Hayvanların besin kaynağı ve denek olarak kullanılmasını önlemeyi amaçlayan hayvan hakları hareketi 1970’lerde ortaya çıkmıştır.",
            optionB = "1970’lerde ortaya çıkan hayvan hakları hareketinin amacı, hayvanların besin kaynağı ve denek olarak kullanılmasına engel olmaktır.",
            optionC = "1970’lerde ortaya çıkan hayvan hakları hareketi, hayvanların besin kaynağı ve denek olarak kullanımını sonlandırmaya çalışmaktadır.",
            optionD = "Hayvanların besin kaynağı ve denek olarak kullanımını sonlandırmaya çalışan hayvan hakları hareketinin ortaya çıkışı 1970’lere dayanmaktadır.",
            optionE = "1970’lerde ortaya çıkmasından itibaren hayvan hakları hareketi, hayvanların besin kaynağı ve denek olarak kullanılmasını engellemeye çalışmaktadır.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Özne: 'The animal rights movement, which emerged in the 1970s' (1970’lerde ortaya çıkan hayvan hakları hareketi). Yüklem: 'seeks to end...' (... sonlandırmaya çalışmaktadır). Nesne: 'the use of animals as sources of food and experimental subjects' (hayvanların besin kaynağı ve denek olarak kullanımını). C seçeneğinde tüm yapılar tam eşleşir.",
            illustrationEmoji = "🐾"
        ),

        // Translation 36: Digital camera quality pixels captured (2023-YDT Soru 36)
        Grade8TestQuestion(
            id = "yks_p_t60_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 60 (2023-2024 YDT İngilizce - Türkçe Çeviri V)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "There are different ways of identifying the quality of a digital camera, such as calculating the number of pixels captured in an image.\n\n36. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2023-YDT)",
            optionA = "Bir dijital kameranın yakaladığı görüntünün kalitesinin belirlenmesinde piksel sayısının hesaplanması gibi farklı yollar vardır.",
            optionB = "Dijital kameraların kalitesi, yakalanan görüntüdeki piksellerin sayısının hesaplanmasına göre farklı yollarla belirlenir.",
            optionC = "Bir dijital kameranın kalitesine göre yakalanan görüntüdeki piksellerin sayısını hesaplamanın farklı yolları vardır.",
            optionD = "Bir dijital kameranın kalitesini belirlemenin, yakalanan görüntüdeki piksellerin sayısının hesaplanması gibi farklı yolları vardır.",
            optionE = "Yakalanan görüntüdeki piksellerin sayısının hesaplanması gibi bir dijital kameranın kalitesini gösteren farklı yollar vardır.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. 'There are different ways of identifying the quality of a digital camera' (Bir dijital kameranın kalitesini belirlemenin farklı yolları vardır), 'such as calculating the number of pixels captured in an image' (yakalanan görüntüdeki piksellerin sayısının hesaplanması gibi). D seçeneği birebir yapı ve sözcük uyumu sunar.",
            illustrationEmoji = "📷"
        ),

        // Translation 37: Social media strangers lives better (2024-YDT Soru 37)
        Grade8TestQuestion(
            id = "yks_p_t60_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 60 (2023-2024 YDT İngilizce - Türkçe Çeviri V)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Scientific studies have shown that social media users who mostly follow strangers tend to feel that other people live better lives than they do.\n\n37. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2024-YDT)",
            optionA = "Bilimsel araştırmalar, diğer insanların kendilerinden daha iyi hayatlar yaşadığını hissetmeye yatkın olan sosyal medya kullanıcılarının çoğunlukla tanımadığı kişileri takip ettiğini göstermiştir.",
            optionB = "Bilimsel araştırmalar tarafından, tanımadığı birçok kişiyi takip eden sosyal medya kullanıcılarının diğer insanların hayatlarının kendilerininkinden daha iyi olduğunu hissetmeye yatkın olduğu gösterilmiştir.",
            optionC = "Bilimsel araştırmalar, çoğunlukla tanımadığı kişileri takip eden sosyal medya kullanıcılarının diğer insanların kendilerinden daha iyi hayatlar yaşadığını hissetmeye yatkın olduğunu göstermiştir.",
            optionD = "Çoğunlukla tanımadığı kişileri takip eden sosyal medya kullanıcılarının, diğer insanların kendilerinden daha iyi hayatlar yaşadığını hissetmeye yatkın olduğu bilimsel araştırmalarda gösterilmiştir.",
            optionE = "Bilimsel araştırmalar sayesinde, çoğunlukla tanımadığı kişileri takip eden sosyal medya kullanıcılarının, diğer insanların kendilerinden daha iyi hayatlar yaşadığını hissetmeye yatkın olduğu gösterilmiştir.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Özne: 'Scientific studies' (Bilimsel araştırmalar), Yüklem: 'have shown that...' (... göstermiştir). Nesne: 'social media users who mostly follow strangers tend to feel that other people live better lives than they do' (çoğunlukla tanımadığı kişileri takip eden sosyal medya kullanıcılarının diğer insanların kendilerinden daha iyi hayatlar yaşadığını hissetmeye yatkın olduğunu). C seçeneği ögelerin dizilimini ve bağımlılıklarını eksiksiz verir.",
            illustrationEmoji = "👥"
        ),

        // Translation 38: Humanism Italy 14th century dignity (2024-YDT Soru 38)
        Grade8TestQuestion(
            id = "yks_p_t60_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 60 (2023-2024 YDT İngilizce - Türkçe Çeviri V)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Humanism, which originated in Italy in the 14th century and rapidly spread throughout Europe in the following centuries, is a philosophical movement emphasising the dignity of the human being.\n\n38. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2024-YDT)",
            optionA = "İnsanoğlunun saygınlığını vurgulayan bir felsefi akım olan hümanizm, 14. yüzyılda İtalya’da ortaya çıkmış ve sonraki yüzyıllarda Avrupa’da hızla yayılmıştır.",
            optionB = "Hümanizm, insanoğlunun saygınlığını vurgulayan bir felsefi akım olarak 14. yüzyılda İtalya’da ortaya çıkıp sonraki yüzyıllarda Avrupa’da hızla yayılmıştır.",
            optionC = "14. yüzyılda İtalya’da ortaya çıkarak sonraki yüzyıllarda Avrupa’da hızla yayılan bir felsefi akım olan hümanizm, insanoğlunun saygınlığını vurgular.",
            optionD = "14. yüzyılda İtalya’da ortaya çıkan ve sonraki yüzyıllarda Avrupa’da hızla yayılan hümanizm, insanoğlunun saygınlığını vurgulayan felsefi bir akımdır.",
            optionE = "İnsanoğlunun saygınlığını vurgulayan hümanizm, 14. yüzyılda İtalya’da ortaya çıkan ve sonraki yüzyıllarda Avrupa’da hızla yayılan felsefi bir akımdır.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Özne: 'Humanism, which originated in Italy in the 14th century and rapidly spread throughout Europe in the following centuries' (14. yüzyılda İtalya’da ortaya çıkan ve sonraki yüzyıllarda Avrupa’da hızla yayılan hümanizm). Yüklem: 'is a philosophical movement emphasising the dignity of the human being' (insanoğlunun saygınlığını vurgulayan felsefi bir akımdır). D seçeneği birebir ve kusursuz bir aktarımdır.",
            illustrationEmoji = "🏛️"
        ),

        // Translation 39: Behaviourist theory decline Chomsky (2024-YDT Soru 39)
        Grade8TestQuestion(
            id = "yks_p_t60_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 60 (2023-2024 YDT İngilizce - Türkçe Çeviri V)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "The significance of the behaviourist theory began to decline after the renowned linguist Noam Chomsky demonstrated that the behaviourist model could not account for the process of language acquisition.\n\n39. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2024-YDT)",
            optionA = "Davranışçı kuramın öneminin azalması, ünlü dil bilimci Noam Chomsky’nin davranışçı modelin dil edinimi sürecini açıklayamayacağını iddia etmesinden sonra başlamıştır.",
            optionB = "Davranışçı modelin dil edinimi sürecini açıklayamayacağı ünlü dil bilimci Noam Chomsky tarafından ortaya koyulduktan sonra davranışçı kuramın önemi azalmaya başlamıştır.",
            optionC = "Ünlü dil bilimci Noam Chomsky, davranışçı modelin dil edinimi sürecini açıklayamayacağını ortaya koyarak davranışçı kuramın önemini azaltmaya başlamıştır.",
            optionD = "Davranışçı kuramın önemi, ünlü dil bilimci Noam Chomsky davranışçı modelin dil edinimi sürecini açıklayamayacağını ortaya koyduktan sonra azalmaya başlamıştır.",
            optionE = "Ünlü dil bilimci Noam Chomsky’nin davranışçı modelin dil edinimi sürecini açıklayamayacağını iddia etmesiyle davranışçı kuramın önemi azalmaya başlamıştır.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Cümlenin öznesi 'The significance of the behaviourist theory' (Davranışçı kuramın önemi), zaman cümleciği 'after the renowned linguist Noam Chomsky demonstrated that the behaviourist model could not account for the process of language acquisition' (ünlü dil bilimci Noam Chomsky davranışçı modelin dil edinimi sürecini açıklayamayacağını ortaya koyduktan sonra), yüklem 'began to decline' (azalmaya başlamıştır). Doğru dizilim D seçeneğindedir.",
            illustrationEmoji = "🗣️"
        ),

        // Translation 40: Criminal activities Internet scene of crime (2024-YDT Soru 40)
        Grade8TestQuestion(
            id = "yks_p_t60_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 60 (2023-2024 YDT İngilizce - Türkçe Çeviri V)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Criminal activities on the Internet differ from crimes committed in real life since the criminal is not physically present at the scene of the crime and may even be located in another country.\n\n40. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2024-YDT)",
            optionA = "İnternette suç teşkil eden faaliyetler, suçlunun fiziksel olarak suç mahallinde olmaması ve hatta başka bir ülkede bulunabilmesinden dolayı gerçek hayatta işlenen suçlara göre farklıdır.",
            optionB = "Suçlunun fiziksel olarak suç mahallinde olmaması ve hatta başka bir ülkede bulunabilmesi, internette suç teşkil eden faaliyetleri gerçek hayatta işlenen suçlardan farklılaştırır.",
            optionC = "İnternette suç teşkil eden faaliyetler, suçlu fiziksel olarak suç mahallinde olmadığı ve hatta başka bir ülkede bulunabileceği için gerçek hayatta işlenen suçlardan farklılık gösterir.",
            optionD = "İnternette suç teşkil eden faaliyetlerde suçlu fiziksel olarak suç mahallinde olmadığı ve hatta başka bir ülkede bulunabildiği için bu suçlar gerçek hayatta işlenen suçlardan farklıdır.",
            optionE = "İnternette suç teşkil eden faaliyetleri gerçek hayatta işlenen suçlardan farklı hâle getiren şey, suçlunun fiziksel olarak suç mahallinde olmaması ve hatta başka bir ülkede bulunabilmesidir.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Özne: 'Criminal activities on the Internet' (İnternette suç teşkil eden faaliyetler). Neden bildiren 'since' cümlesi: 'since the criminal is not physically present at the scene of the crime and may even be located in another country' (suçlu fiziksel olarak suç mahallinde olmadığı ve hatta başka bir ülkede bulunabileceği için). Yüklem ve tümleç: 'differ from crimes committed in real life' (gerçek hayatta işlenen suçlardan farklılık gösterir). C seçeneği ögeleri birebir yansıtır.",
            illustrationEmoji = "💻"
        ),

        // Translation 41: Great Barrier Reef coral bleaching El Nino (2024-YDT Soru 41)
        Grade8TestQuestion(
            id = "yks_p_t60_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 60 (2023-2024 YDT İngilizce - Türkçe Çeviri V)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Two-thirds of the coral in the northern parts of Australia’s Great Barrier Reef has disappeared over the past ten years as a result of bleaching caused by a surge in ocean temperatures, which is triggered by a climate phenomenon called El Niño.\n\n41. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2024-YDT)",
            optionA = "El Niño olarak adlandırılan bir iklim olayı tarafından tetiklenen okyanus sıcaklıklarındaki artış, Avustralya’nın Büyük Set Resifi’nin kuzey bölümlerindeki mercanların üçte ikisinin son on yıl içerisinde beyazlaşarak yok olmasına neden olmuştur.",
            optionB = "Okyanus sıcaklıklarındaki artışı tetikleyerek Avustralya’nın Büyük Set Resifi’nin kuzey bölümlerindeki mercanların üçte ikisinin son on yıl içerisinde beyazlaşma sonucunda yok olmasına neden olan iklim olayı El Niño olarak adlandırılır.",
            optionC = "Avustralya’nın Büyük Set Resifi’nin kuzey bölümlerindeki mercanların üçte ikisi, son on yıl içerisinde El Niño olarak adlandırılan bir iklim olayı tarafından tetiklenen okyanus sıcaklıklarındaki artışın neden olduğu beyazlaşma sonucunda yok olmuştur.",
            optionD = "Avustralya’nın Büyük Set Resifi’nin kuzey bölümlerindeki mercanların üçte ikisinin son on yıl içerisinde yok olma nedeni, El Niño olarak adlandırılan bir iklim olayı tarafından tetiklenen okyanus sıcaklıklarındaki artışın yol açtığı beyazlaşmadır.",
            optionE = "El Niño olarak adlandırılan bir iklim olayı tarafından tetiklenen okyanus sıcaklıklarındaki artış beyazlaşmaya yol açtığı için Avustralya’nın Büyük Set Resifi’nin kuzey bölümlerindeki mercanların üçte ikisi son on yıl içerisinde yok olmuştur.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Özne: 'Two-thirds of the coral in the northern parts of Australia’s Great Barrier Reef' (Avustralya’nın Büyük Set Resifi’nin kuzey bölümlerindeki mercanların üçte ikisi). Zaman zarfı: 'over the past ten years' (son on yıl içerisinde). Sebep/araç tamlaması: 'as a result of bleaching caused by a surge in ocean temperatures, which is triggered by a climate phenomenon called El Niño' (El Niño olarak adlandırılan bir iklim olayı tarafından tetiklenen okyanus sıcaklıklarındaki artışın neden olduğu beyazlaşma sonucunda). Yüklem: 'has disappeared' (yok olmuştur). C seçeneği öge dizilimiyle tam uyumludur.",
            illustrationEmoji = "🪸"
        )
    )
}

