package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch16 contains Batch 16 of official YKS/YDT past exam questions.
 * - Test 46: Questions 27 - 36 (2023-2025 YDT Anlamca En Yakın Cümle / Restatement IV)
 * - Test 47: Questions 37 - 45 & 1 (2025-2026 YDT Restatement V & 2018 YDT Durum / Situation I)
 * - Test 48: Questions 2 - 11 (2018-2020 YDT Verilen Durumda Söylenecek Söz / Situation II)
 */
object YksPastExamsBatch16 {

    private const val RESTATEMENT_PROMPT = "Verilen cümleye anlamca en yakın cümleyi bulunuz."
    private const val SITUATION_PROMPT = "Verilen durumda söylenmiş olabilecek sözü bulunuz."

    // --- TEST 46: 2023-2025 YDT Restatement IV (Sorular 27 - 36) ---
    val test46Questions: List<Grade8TestQuestion> = listOf(
        // Restatement 27: Isaac Newton Degree and Cambridge Plague (2023-YDT Soru 27)
        Grade8TestQuestion(
            id = "yks_p_t46_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 46 (2023-2025 YDT Restatement IV)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "No sooner had Isaac Newton received his university degree, in 1665, then the plague came, which forced everyone to leave Cambridge.\n\n27. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2023-YDT)",
            optionA = "As soon as Isaac Newton received his university degree in 1665, people had to abandon Cambridge because of the outbreak of the plague.",
            optionB = "Upon being forced to leave Cambridge due to the plague in 1665, Isaac Newton received his university degree.",
            optionC = "Before Isaac Newton finished university in 1665, the plague had broken out in Cambridge and made people leave the city.",
            optionD = "The plague forced everyone including Isaac Newton, who would soon receive his university degree, to leave Cambridge in 1665.",
            optionE = "It was 1665 when Isaac Newton had to leave Cambridge with his university degree since the plague afflicted everyone.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. 'No sooner had... than...' kalıbı 'yapar yapmaz / -mesiyle -mesi bir oldu' anlamında 'as soon as' ile eşdeğerdir. Isaac Newton 1665'te diplomasını alır almaz veba salgını yüzünden insanların Cambridge'i terk etmek zorunda kaldığı A seçeneğinde (\"As soon as Isaac Newton received his university degree in 1665, people had to abandon Cambridge because of the outbreak of the plague.\") tam olarak ifade edilmiştir.",
            illustrationEmoji = "🎓"
        ),

        // Restatement 28: Population Growth and Machines Environment Impact (2023-YDT Soru 28)
        Grade8TestQuestion(
            id = "yks_p_t46_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 46 (2023-2025 YDT Restatement IV)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "With the huge growth in population and with the development of larger and more efficient machines, the ability of humans to influence their environment has increased enormously.\n\n28. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2023-YDT)",
            optionA = "Population of humans has grown immensely, which means both an increase in their ability to affect their environment considerably and also the development of bigger and more efficient machines.",
            optionB = "Due to the massive growth in population, much larger and more efficient machines have been developed and this has led humans to be able to influence their environment extensively.",
            optionC = "There has been a great increase in the ability of humans to have a huge impact on their nature as a massive growth in the population has helped them develop larger and more efficient machines.",
            optionD = "There has been a great deal of increase in humans’ capability to have an impact on their environment thanks to the massive population growth and the development of larger and more efficient machines.",
            optionE = "Humans have the capability to influence their nature greatly thanks to the development of larger and more efficient machines which are the products of the immensely growing population.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Cümlede nüfustaki büyük artış ve daha büyük, daha verimli makinelerin geliştirilmesi sayesinde insanların çevrelerini etkileme kabiliyetlerinin muazzam ölçüde arttığı belirtilir. D seçeneğindeki \"There has been a great deal of increase in humans’ capability to have an impact on their environment thanks to the massive population growth and the development of larger and more efficient machines.\" ifadesi bu anlamı eksiksiz şekilde karşılar.",
            illustrationEmoji = "🏭"
        ),

        // Restatement 29: Cloud Variations and Ten Basic Types (2023-YDT Soru 29)
        Grade8TestQuestion(
            id = "yks_p_t46_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 46 (2023-2025 YDT Restatement IV)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Although clouds vary enormously from day to day, they can all be identified as one of ten basic types.\n\n29. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2023-YDT)",
            optionA = "Even though they belong to one of ten simple types of clouds, cloud formations can dramatically change their shapes from day to day.",
            optionB = "Identifying clouds as one of ten basic varieties is due to the fact that they tend to vary quite a lot on a daily basis.",
            optionC = "Despite belonging to one of ten basic varieties of clouds, most clouds can change their shape quite a lot on a day to day basis.",
            optionD = "The fundamental variations of clouds on a day to day basis can be grouped into one of ten different cloud types.",
            optionE = "Despite differing immensely on a daily basis, clouds typically all belong to one of ten fundamental varieties.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Cümlede bulutların günden güne muazzam ölçüde farklılık göstermesine rağmen hepsinin on temel türden birine ait olarak sınıflandırılabileceği anlatılır. E seçeneğindeki \"Despite differing immensely on a daily basis, clouds typically all belong to one of ten fundamental varieties.\" cümlesi aynı zıtlığı ve temel anlamı korur.",
            illustrationEmoji = "☁️"
        ),

        // Restatement 30: Rome's Military Power and Invaders Fall (2023-YDT Soru 30)
        Grade8TestQuestion(
            id = "yks_p_t46_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 46 (2023-2025 YDT Restatement IV)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Rome’s military and administrative strength allowed it to endure several crises until, finally, waves of invaders brought about its fall.\n\n30. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2023-YDT)",
            optionA = "Rome could survive the attacks of invaders thanks to its powerful army and governmental system; however, several crises ultimately caused its fall.",
            optionB = "Although waves of invaders were able to make Rome surrender after several crises, they eventually failed to weaken Rome’s military and administrative powers.",
            optionC = "If it had not been for Rome’s military and administrative strength, it could not have survived even until the attack of invaders.",
            optionD = "Rome was able to handle many crises thanks to the power of its army and governmental system, yet it ultimately collapsed as a result of the attacks of the invaders.",
            optionE = "The invaders eventually succeeded to conquer Rome after some crises no matter how powerful its military and administration were.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Cümlede Roma'nın askeri ve idari gücü sayesinde pek çok krize göğüs gerdiği, ancak nihayetinde istilacıların saldırıları sonucu çöktüğü ifade edilir. D seçeneğindeki \"Rome was able to handle many crises thanks to the power of its army and governmental system, yet it ultimately collapsed as a result of the attacks of the invaders.\" cümlesi orijinal anlamla birebir örtüşür.",
            illustrationEmoji = "⚔️"
        ),

        // Restatement 31: Chemistry Technological Advances (2024-YDT Soru 31)
        Grade8TestQuestion(
            id = "yks_p_t46_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 46 (2023-2025 YDT Restatement IV)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Thanks to its contribution to many technological advances, chemistry has flourished as a remarkable branch of science since the early 19th century.\n\n31. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2024-YDT)",
            optionA = "It was not until the early 19th century that chemistry facilitated a wide range of technological advances and thus became an important scientific field.",
            optionB = "Chemistry has prospered as a prominent scientific field since the early 19th century, fostering a great number of technological advances.",
            optionC = "In the early 19th century, chemistry fostered some certain technological advances, and since then, it has evolved into a prominent scientific branch.",
            optionD = "It was the high number of technological advances it facilitated in the early 19th century that made chemistry an important scientific field.",
            optionE = "Chemistry is the most prominent scientific field that has fostered a large number of technological advances since the early 19th century.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Orijinal cümlede kimyanın 19. yüzyılın başlarından beri pek çok teknolojik ilerlemeyi destekleyerek önde gelen/dikkat çekici bir bilim dalı olarak geliştiği anlatılmaktadır. B seçeneğinde \"Chemistry has prospered as a prominent scientific field since the early 19th century, fostering a great number of technological advances.\" ifadesiyle tüm unsurlar tam olarak karşılanır.",
            illustrationEmoji = "🧪"
        ),

        // Restatement 32: Climate Change Floods Prevention (2024-YDT Soru 32)
        Grade8TestQuestion(
            id = "yks_p_t46_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 46 (2023-2025 YDT Restatement IV)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Climate change may make floods more severe in the future, but scientists remain uncertain about how to prevent them in an efficient way.\n\n32. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2024-YDT)",
            optionA = "Scientists think that it is not possible to foresee whether floods will be more destructive in the future due to climate change and they will require more effective prevention methods.",
            optionB = "There could be more devastating floods resulting from climate change in the future; however, scientists are still unclear about the ways to avoid them successfully.",
            optionC = "Climate change will create more devastating floods in the future, which has increased scientists’ concerns about developing strategies to prevent them successfully.",
            optionD = "Although scientists cannot decide on the best way to prevent floods, it is very likely that floods will be more destructive in the future, mostly because of climate change.",
            optionE = "Owing to climate change, floods are getting more devastating, so scientists argue whether their existing methods will be successful in preventing them in the future.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Cümlede iklim değişikliğinin gelecekte sellere daha yıkıcı boyutlar kazandırabileceği, ancak bilim insanlarının bunları başarılı biçimde nasıl önleyecekleri konusunda hala belirsizlik yaşadığı anlatılır. B seçeneğindeki \"There could be more devastating floods resulting from climate change in the future; however, scientists are still unclear about the ways to avoid them successfully.\" cümlesi tam bir eşanlamlılık taşır.",
            illustrationEmoji = "🌊"
        ),

        // Restatement 33: Elephants Sun Sensitivity and Mud Bathing (2024-YDT Soru 33)
        Grade8TestQuestion(
            id = "yks_p_t46_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 46 (2023-2025 YDT Restatement IV)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Elephants bathe and roll in the mud as a protective measure since, despite the thickness of their skin, they are sensitive to intense sun.\n\n33. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2024-YDT)",
            optionA = "When elephants bathe and roll in the mud, they can enhance the protection they get from their thick skin against their vulnerability to intense sun.",
            optionB = "Although elephants have thick skin, they are vulnerable to intense sun, and that is why they protect themselves by bathing and rolling in the mud.",
            optionC = "In spite of their sensitivity to intense sun, bathing and rolling in the mud, along with their thick skin, can protect elephants from the sun.",
            optionD = "Because elephants have thick skin, which is also protected through bathing and rolling in the mud, they can reduce their vulnerability to intense sun.",
            optionE = "Not only through their thick skin but also by bathing and rolling in the mud can elephants prevent themselves from developing sensitivity to intense sun.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Cümlede fillerin kalın derilerine rağmen yoğun güneşe karşı hassas oldukları ve bu yüzden çamurda banyo yaparak kendilerini korudukları ifade edilir. B seçeneğindeki \"Although elephants have thick skin, they are vulnerable to intense sun, and that is why they protect themselves by bathing and rolling in the mud.\" ifadesi tüm neden-sonuç ve zıtlık bağlarını kusursuz şekilde sunar.",
            illustrationEmoji = "🐘"
        ),

        // Restatement 34: Assessing Student Educational Achievement (2024-YDT Soru 34)
        Grade8TestQuestion(
            id = "yks_p_t46_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 46 (2023-2025 YDT Restatement IV)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "We cannot properly assess a student’s educational achievement unless we analyse the teaching methods and the learning environment.\n\n34. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2024-YDT)",
            optionA = "There seems to be no point in evaluating a student’s academic success without carefully analysing the teaching methods and the learning context.",
            optionB = "The instructional methods and the learning context are among the factors that enable us to accurately evaluate a student’s school success.",
            optionC = "It is not possible to accurately evaluate a student’s academic success if we do not analyse the instructional methods and the learning context.",
            optionD = "In order to evaluate a student’s school success accurately, we need to focus on the types of teaching methods used in the learning context.",
            optionE = "The careful evaluation of a student’s academic success can be carried out through examining the learning context where specific instructional methods are applied.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. 'Unless we analyse...' (analiz etmedikçe) ifadesi 'if we do not analyse...' (analiz etmezsek) ile; 'cannot properly assess' ifadesi ise 'it is not possible to accurately evaluate' ile karşılanmıştır. C seçeneği cümlenin mantıksal ve anlamsal yapısını tam olarak yansıtır.",
            illustrationEmoji = "📊"
        ),

        // Restatement 35: Hallucinations and External World (2024-YDT Soru 35)
        Grade8TestQuestion(
            id = "yks_p_t46_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 46 (2023-2025 YDT Restatement IV)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Hallucinations are sensations that appear real but are not evoked by anything in our external environment.\n\n35. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2024-YDT)",
            optionA = "Hallucinations are products of our minds that could be in close connection with the external world.",
            optionB = "While hallucinations seem to be actual perceptions, nothing in the external world triggers them.",
            optionC = "Hallucinations cannot be recalled by anything from the outside world and are absolutely imaginary.",
            optionD = "Anything in the outside world can give rise to hallucinations that might be perceived as real.",
            optionE = "Hallucinations are unreal perceptions that might be associated with our external environment.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Cümlede halüsinasyonların gerçek gibi görünen algılar olmasına karşın dış dünyadaki hiçbir şey tarafından tetiklenmediği belirtilir. B seçeneğinde \"While hallucinations seem to be actual perceptions, nothing in the external world triggers them.\" denilerek bu anlam birebir verilmiştir.",
            illustrationEmoji = "👁️"
        ),

        // Restatement 36: Language Learners Grammar and Conveyance of Meaning (2025-YDT Soru 36)
        Grade8TestQuestion(
            id = "yks_p_t46_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 46 (2023-2025 YDT Restatement IV)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "It is likely that language learners may not create grammatically correct sentences, but they can produce sentences that do not hinder the conveyance of meaning.\n\n36. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2025-YDT)",
            optionA = "While language learners can produce sentences that do not prevent the transmission of meaning, the sentences they formulate are not always grammatically correct.",
            optionB = "Unless language learners can form grammatically correct sentences, they will not be able to produce sentences that do not inhibit the transmission of meaning.",
            optionC = "The fact that language learners are able to form grammatically correct sentences does not necessarily mean that they are also able to produce sentences that do not obstruct the transfer of meaning.",
            optionD = "Although language learners might be unable to form grammatically correct sentences, they can construct sentences that do not hamper the transfer of meaning.",
            optionE = "Once language learners become able to formulate grammatically correct sentences, they can construct sentences that do not restrain the transfer of meaning.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Cümlede dil öğrenenlerin dil bilgisi açısından kusursuz cümleler kuramaması muhtemel olsa da, anlam aktarımını engellemeyen (hamper the transfer of meaning) cümleler kurabildikleri belirtilmektedir. D seçeneğindeki \"Although language learners might be unable to form grammatically correct sentences, they can construct sentences that do not hamper the transfer of meaning.\" cümlesi bu zıtlığı ve anlamı eksiksiz şekilde ifade eder.",
            illustrationEmoji = "🗣️"
        )
    )

    // --- TEST 47: 2025-2026 YDT Restatement V & 2018 YDT Situation I (Sorular 37 - 45 & 1) ---
    val test47Questions: List<Grade8TestQuestion> = listOf(
        // Restatement 37: Water resources in dry climates vs humid (2025-YDT Soru 37)
        Grade8TestQuestion(
            id = "yks_p_t47_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 47 (2025-2026 Restatement V & 2018 Durum I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Although the scarcity of water resources in dry climates makes them undesirable for settlement in modern times, dry climates were extremely favourable for early civilisations as waterborne diseases were common in humid regions.\n\n37. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2025-YDT)",
            optionA = "Due to the shortage of water resources, most people today prefer humid regions to reside rather than arid climates that were once seen as an advantage by ancient people to stay away from serious waterborne diseases.",
            optionB = "Arid climates, which were the main residential areas for ancient societies that sought to escape from waterborne diseases in humid regions, are not suitable alternatives for accommodation in the modern world because of insufficient water resources.",
            optionC = "Arid climates are not preferable for residence in the modern world due to the inadequacy of water resources; however, they were highly prized among ancient societies because waterborne diseases were frequently seen in humid regions.",
            optionD = "While ancient societies mostly lived in dry climates to avoid waterborne diseases that struck humid regions, modern people generally view the deficiency of water resources as a deterrent factor in their residential preferences.",
            optionE = "In order to avoid waterborne diseases that usually occurred in humid regions, ancient people deliberately chose dry climates for their residence, unlike modern people who regard the lack of water resources as a major problem.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Orijinal cümlede kurak iklimlerin su kıtlığı nedeniyle günümüzde yerleşim için tercih edilmediği, ancak erken medeniyetler için su kaynaklı hastalıkların nemli bölgelerde yaygın olması sebebiyle son derece elverişli olduğu ifade edilmektedir. C seçeneğindeki \"Arid climates are not preferable for residence in the modern world due to the inadequacy of water resources; however, they were highly prized among ancient societies because waterborne diseases were frequently seen in humid regions.\" cümlesi bu zıtlık ve gerekçeyi eksiksiz karşılar.",
            illustrationEmoji = "🏜️"
        ),

        // Restatement 38: Assyrians military power vs contribution to science (2025-YDT Soru 38)
        Grade8TestQuestion(
            id = "yks_p_t47_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 47 (2025-2026 Restatement V & 2018 Durum I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "While the Assyrians were renowned for their military power, their contribution to the advance of science was quite remarkable.\n\n38. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2025-YDT)",
            optionA = "The military strength of the Assyrians was vital to their prominence; however, it was their significant influence on the growth of science that rendered them more powerful.",
            optionB = "The military supremacy of the Assyrians was widely recognised, but they considerably boosted the development of science as well.",
            optionC = "The reputation of the Assyrians which was attained through their military strength was further promoted by their dedication to the improvement of science.",
            optionD = "Aside from their military supremacy, the fundamental role that the Assyrians played in the growth of science made them highly distinguished.",
            optionE = "The broad acceptance of the Assyrians’ military strength may have overshadowed the fact that they greatly facilitated the development of science.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Orijinal cümlede Asurluların askeri güçleriyle tanınmalarına rağmen (While the Assyrians were renowned for their military power), bilimin ilerlemesine yaptıkları katkının da oldukça kayda değer olduğu (their contribution to the advance of science was quite remarkable) vurgulanmaktadır. B seçeneğinde bu durum \"The military supremacy of the Assyrians was widely recognised, but they considerably boosted the development of science as well.\" şeklinde tam olarak aktarılmıştır.",
            illustrationEmoji = "🏛️"
        ),

        // Restatement 39: Fatty foods when losing weight & nutritious diet (2025-YDT Soru 39)
        Grade8TestQuestion(
            id = "yks_p_t47_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 47 (2025-2026 Restatement V & 2018 Durum I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "It may seem counterproductive to consume fatty foods if you are hoping to lose weight, but a nutritious diet includes fat.\n\n39. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2025-YDT)",
            optionA = "Stuffing yourself with fatty foods when you aspire to lose weight will probably work against your purpose since fat should not be integrated into a nutritious diet.",
            optionB = "Eating fatty foods when you intend to lose weight might feel like it could bring about an opposite effect, yet fat is part of a nutritious diet.",
            optionC = "Even if you have a nutritious diet which may consist of fat, you can still lose weight as long as you do not excessively consume fatty foods.",
            optionD = "It appears that you do not live on a nutritious diet if you wish to lose weight but binge on foods that contain too much fat.",
            optionE = "If you are longing to lose weight, consuming fatty foods will backfire because fat is thought to be inconvenient for maintaining a nutritious diet.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Kilo vermek isterken yağlı gıdalar tüketmek ters etki yapacakmış gibi görünse de (counterproductive / might feel like it could bring about an opposite effect), yağın besleyici bir diyetin parçası olduğu (yet fat is part of a nutritious diet) B seçeneğinde birebir ifade edilmiştir.",
            illustrationEmoji = "🥑"
        ),

        // Restatement 40: Oceans around Antarctica freezing cold hidden world (2025-YDT Soru 40)
        Grade8TestQuestion(
            id = "yks_p_t47_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 47 (2025-2026 Restatement V & 2018 Durum I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Despite being freezing cold and partly covered with ice, the oceans around Antarctica have a striking hidden world waiting for brave divers to explore.\n\n40. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2025-YDT)",
            optionA = "While they are extremely cold and partly covered with ice, there is a stunning hidden world beneath the oceans around Antarctica, which has the potential for being discovered by fearless divers.",
            optionB = "Only divers courageous enough to explore the oceans around Antarctica, which are terribly cold and partly covered with ice, can disclose the astounding hidden world beneath these oceans.",
            optionC = "Although the oceans around Antarctica are terribly cold and partly covered with ice, there are some fearless divers aiming to discover the astonishing hidden world beneath these oceans.",
            optionD = "The oceans around Antarctica, which are thought to have an amazing hidden world, can be discovered by courageous divers who can withstand extreme cold and move through the ice that partly covers the oceans.",
            optionE = "Since the oceans around Antarctica are extremely cold and partly covered with ice, it will take too much effort even for courageous divers to disclose the bewildering hidden world beneath these oceans.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Cümlede Antarktika etrafındaki okyanusların dondurucu soğuk ve kısmen buzla kaplı olmasına karşın, cesur dalgıçlar tarafından keşfedilmeyi bekleyen büyüleyici bir gizli dünyaya sahip olduğu ifade edilmektedir. A seçeneğindeki \"While they are extremely cold and partly covered with ice, there is a stunning hidden world beneath the oceans around Antarctica, which has the potential for being discovered by fearless divers.\" cümlesi bu anlamı eksiksiz şekilde korur.",
            illustrationEmoji = "❄️"
        ),

        // Restatement 41: Satellite data methane emissions underreporting (2026-YDT Soru 41)
        Grade8TestQuestion(
            id = "yks_p_t47_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 47 (2025-2026 Restatement V & 2018 Durum I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Recent satellite data has revealed that many countries have been massively underreporting their methane emissions, while the quantities of the gas being poured into the atmosphere have been increasing more sharply than ever.\n\n41. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2026-YDT)",
            optionA = "According to the latest satellite data, some nations have been completely failing to report their methane release levels, which is understood from the fact that the quantities of gas entering the atmosphere are escalating faster than ever.",
            optionB = "New satellite data indicates that numerous nations have been reporting their methane release significantly lower, though the volume released into the air has risen at an unprecedented rate.",
            optionC = "Satellite data has just shown that nations have been deliberately reporting their methane levels lower, which explains the unparalleled pace in the amount of gas that has been released into the air.",
            optionD = "Because the level of methane in the atmosphere is rising with greater intensity than ever recorded, it is revealed by the new satellite data that numerous nations have been misinforming the public about their methane release.",
            optionE = "Thanks to the latest satellite data about the actual volume of methane levels entering the air, it has been acknowledged that some nations have not reported their real methane emissions which is climbing more aggressively.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Orijinal cümlede son uydu verilerinin birçok ülkenin metan salınımlarını büyük ölçüde olduğundan az bildirdiğini (massively underreporting = reporting significantly lower), oysa atmosfere salınan gaz miktarının şimdiye kadarkinden daha keskin bir biçimde arttığını (increasing more sharply than ever = risen at an unprecedented rate) gösterdiği belirtilmektedir. B seçeneği bu karşılaştırmayı ve anlamı kusursuz yansıtır.",
            illustrationEmoji = "🛰️"
        ),

        // Restatement 42: Dinosaurs asteroid strike vs decline (2026-YDT Soru 42)
        Grade8TestQuestion(
            id = "yks_p_t47_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 47 (2025-2026 Restatement V & 2018 Durum I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Dinosaurs would not have become extinct had it not been for a massive asteroid strike, researchers have said, challenging the prevalent idea that their population was already in decline.\n\n42. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2026-YDT)",
            optionA = "Contrary to popular belief that dinosaur population was already declining, researchers have proved that their extinction was due to a huge asteroid strike.",
            optionB = "Researchers have disputed the widespread belief that dinosaur numbers were already shrinking by stating that without a massive asteroid strike, they would not have gone extinct.",
            optionC = "To oppose the long-standing idea that the number of dinosaurs was already shrinking, researchers have proposed the idea of an enormous asteroid strike that wiped out dinosaurs.",
            optionD = "Even before researchers indicated that if there had not been a huge asteroid strike, dinosaurs would have survived, the common opinion that they were already at the brink of extinction was already controversial.",
            optionE = "It is a popular belief that dinosaurs became extinct because of a massive asteroid strike; however, some researchers believe their numbers were actually already declining.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Araştırmacılar, devasa bir asteroit çarpması olmasaydı dinozorların soylarının tükenmeyeceğini belirterek (without a massive asteroid strike, they would not have gone extinct), nüfuslarının zaten düşüşte olduğuna yönelik yaygın kanıya meydan okumuş / karşı çıkmışlardır (disputed the widespread belief). Bu durum B seçeneğinde tam olarak karşılık bulur.",
            illustrationEmoji = "🦕"
        ),

        // Restatement 43: Insufficient sleep for adolescents studies (2026-YDT Soru 43)
        Grade8TestQuestion(
            id = "yks_p_t47_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 47 (2025-2026 Restatement V & 2018 Durum I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "The consequences of insufficient sleep for adolescents are difficult to characterise due to the limited number of scientific studies with this age range.\n\n43. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2026-YDT)",
            optionA = "While there is some research on puberty, the effects of inadequate sleep on the lives of adolescents are still vaguely described in scientific terms.",
            optionB = "The impact of inadequate sleep on adolescents cannot be described easily as the amount of scientific research on this age group is so small.",
            optionC = "Possible outcomes of inadequate sleep during adolescence is a formidable topic for today’s researchers given that studies on this topic remain fairly limited.",
            optionD = "As long as the implications of inadequate sleep during adolescence remain hard to recognise, it will be challenging for researchers to increase the number of scientific studies on this age group.",
            optionE = "Because it is almost impossible to fully capture how inadequate sleep affects adolescents, there must be more scientific research on this age group.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Cümlede bu yaş grubuna yönelik bilimsel çalışmaların azlığı nedeniyle (as the amount of scientific research on this age group is so small) yetersiz uykunun ergenler üzerindeki sonuçlarının kolayca tanımlanamayacağı / nitelendirilemeyeceği (cannot be described easily) belirtilmektedir. B seçeneği bu neden-sonuç ilişkisini eksiksiz aktarır.",
            illustrationEmoji = "😴"
        ),

        // Restatement 44: Ongoing revisions to copyright law (2026-YDT Soru 44)
        Grade8TestQuestion(
            id = "yks_p_t47_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 47 (2025-2026 Restatement V & 2018 Durum I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Although there are ongoing revisions to copyright law to safeguard the authors of books and other creative materials, these have not been fully successful.\n\n44. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2026-YDT)",
            optionA = "The authors of books and various creative products have failed to protect their materials; however, revisions are still being made regarding the copyright law.",
            optionB = "Revisions to the copyright law are being made currently, yet they all have fallen short of fully protecting the authors of books and various creative products.",
            optionC = "No matter the amount of revisions to the copyright law are being made to protect the authors of books and various creative products, these all have proven to be unsuccessful for them.",
            optionD = "Despite the efforts of the authors of books and various creative products, all the revisions on the copyright law have fallen short of protecting them.",
            optionE = "As it fails to protect the authors of books and various creative products, there should be radical revisions to the copyright law.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Telif hakkı yasasında yazarları ve yaratıcı içerikleri korumak adına revizyonlar sürdürülmesine rağmen (Revisions ... are being made currently), bunların tam anlamıyla koruma sağlamada yetersiz kaldığı / hedefe ulaşamadığı (have fallen short of fully protecting) B seçeneğinde tam bir anlam eşdeğerliğiyle ifade edilmiştir.",
            illustrationEmoji = "⚖️"
        ),

        // Restatement 45: Camouflage vs dazzle patterns (2026-YDT Soru 45)
        Grade8TestQuestion(
            id = "yks_p_t47_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 47 (2025-2026 Restatement V & 2018 Durum I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "While many animals use camouflage to blend into their environment in their quest for survival, others employ a very different technique known as ‘dazzle patterns’ to confuse their predators.\n\n45. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2026-YDT)",
            optionA = "Though numerous animals merge into their surroundings with the use of camouflage in pursuit of survival, others puzzle their predators with an unusual method called ‘dazzle patterns’.",
            optionB = "Although many animals take advantage of a distinct strategy named ‘dazzle patterns’ to trick their predators, some of them owe their lives to combining this technique with using camouflage in their environment.",
            optionC = "Certain animals hide themselves by utilising camouflage in their surroundings to survive, but others might use an unusual technique referred to as ‘dazzle patterns’ in an attempt to puzzle their predators.",
            optionD = "While using camouflage gives a number of animals a chance for survival by making them indistinguishable from their environment, others choose to trick their predators with a distinct approach called ‘dazzle patterns’.",
            optionE = "A few animals puzzle their predators with the use of a method known as ‘dazzle patterns’ unlike the majority whose survival depends on their ability to merge into their environment by using camouflage.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Birçok hayvanın hayatta kalma mücadelesinde çevreleriyle uyum sağlamak için kamuflaj kullanmasına karşın, diğer hayvanların avcılarının kafasını karıştırmak için 'şaşırtmaca desenleri' (dazzle patterns) olarak bilinen çok farklı bir yöntem kullandığı ifade edilmektedir. A seçeneğinde bu tezat \"Though numerous animals merge into their surroundings with the use of camouflage in pursuit of survival, others puzzle their predators with an unusual method called ‘dazzle patterns’.\" şeklinde eksiksiz verilmiştir.",
            illustrationEmoji = "🦓"
        ),

        // Situation 1: Friend arrives 20 minutes late, criticize (2018-YDT Soru 1)
        Grade8TestQuestion(
            id = "yks_p_t47_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 47 (2025-2026 Restatement V & 2018 Durum I)",
            promptText = SITUATION_PROMPT,
            questionText = "You and a friend are supposed to meet for dinner at a restaurant. Your friend arrives twenty minutes late and says it was because of the traffic, which is normal in your city. Frustrated, you want to criticise your friend for being late, so you say: ----\n\n1. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2018-YDT)",
            optionA = "I know. The traffic is always terrible around here, especially this time of day.",
            optionB = "If you had planned ahead and left home earlier you wouldn’t have been late.",
            optionC = "Next time why don’t you consider taking the metro? It isn’t affected by the traffic.",
            optionD = "I really wish more could be done to deal with the traffic problem in our city.",
            optionE = "It’s okay. The food here is usually not served in a timely manner, anyway.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Durumda arkadaşınız yirmi dakika geç gelip trafiği bahane etmiştir. Siz ise hayal kırıklığı ve öfke içinde (frustrated) onu geç kaldığı için eleştirmek (criticise) istiyorsunuz. B seçeneğindeki \"If you had planned ahead and left home earlier you wouldn’t have been late.\" (Önceden planlayıp evden daha erken çıksaydın geç kalmazdın) ifadesi doğrudan bir eleştiridir.",
            illustrationEmoji = "⏱️"
        )
    )

    // --- TEST 48: 2018-2020 YDT Verilen Durumda Söylenecek Söz / Situation II (Sorular 2 - 11) ---
    val test48Questions: List<Grade8TestQuestion> = listOf(
        // Situation 2: Meal dissatisfied, disagree politely (2018-YDT Soru 2)
        Grade8TestQuestion(
            id = "yks_p_t48_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 48 (2018-2020 YDT Durum / Situation II)",
            promptText = SITUATION_PROMPT,
            questionText = "You and your friends went out for dinner. Your friends all found their meals delicious but you were dissatisfied with yours. You disagree with them about the quality of the food, so you say politely: ----\n\n2. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2018-YDT)",
            optionA = "The food was terrible. I’m going to write a very negative review for this restaurant.",
            optionB = "This restaurant is very disappointing, especially the old decor and slow service.",
            optionC = "I’m glad you all enjoyed your meals, but I must say I was a bit disappointed with mine.",
            optionD = "It appears that none of us liked the food, let’s go somewhere else for good desserts.",
            optionE = "I’m really sorry, but I won’t be joining you in this restaurant again.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Arkadaşlarınız yemekleri çok lezzetli bulmuş ancak siz kendi yemeğinizden memnun kalmamışsınız. Onlarla yemeğin kalitesi konusunda kibarca hemfikir olmadığınızı (disagree politely) belirtmek istiyorsunuz. C seçeneğindeki \"I’m glad you all enjoyed your meals, but I must say I was a bit disappointed with mine.\" (Hepinizin yemeklerinizden keyif almasına sevindim ama kendi adıma biraz hayal kırıklığına uğradığımı söylemeliyim) hem nazik hem de fikrinizi açıkça belirten ifadedir.",
            illustrationEmoji = "🍽️"
        ),

        // Situation 3: Friend's mother in hospital, console & empathise (2018-YDT Soru 3)
        Grade8TestQuestion(
            id = "yks_p_t48_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 48 (2018-2020 YDT Durum / Situation II)",
            promptText = SITUATION_PROMPT,
            questionText = "Your friend’s mother is in the hospital and needs to have immediate surgery. Your friend is worried about her mother’s health. You try to empathise with her situation and console her by saying: ----\n\n3. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2018-YDT)",
            optionA = "Your mother’s surgery is a major one and the chances of a full recovery seem a bit low. Good luck to your mom.",
            optionB = "The doctors and nurses in this hospital are very well-trained. If I needed surgery, I guess I would also choose this hospital.",
            optionC = "Why don’t you take your mother to another doctor for a second opinion? This might help you feel much better and get rid of your doubts.",
            optionD = "I know it’s difficult when our loved ones are ill, but I’m sure the operation will go well and your mother will feel better in a very short time.",
            optionE = "Actually, my friend Jane’s mom had the same operation three times. But she still has a lot of pain, so I hope your mother’s will go better.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Arkadaşınızın annesi acil ameliyat olacak ve arkadaşınız endişelidir. Siz de onunla empati kurup (empathise) onu teselli etmek (console) istiyorsunuz. D seçeneğindeki \"I know it’s difficult when our loved ones are ill, but I’m sure the operation will go well and your mother will feel better in a very short time.\" cümlesi hem sevdiklerimiz hastalandığında bunun zor olduğunu anladığınızı belirterek empati kurar hem de operasyonun iyi geçeceğini söyleyerek teselli verir.",
            illustrationEmoji = "🏥"
        ),

        // Situation 4: Forgot best friend's birthday, sincerely apologise & make up (2018-YDT Soru 4)
        Grade8TestQuestion(
            id = "yks_p_t48_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 48 (2018-2020 YDT Durum / Situation II)",
            promptText = SITUATION_PROMPT,
            questionText = "You suddenly realise that you’ve completely forgotten that yesterday was your best friend’s birthday, because you’ve been so busy studying. You sincerely apologise to your friend and say you’ll make up to her for it: ----\n\n4. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2018-YDT)",
            optionA = "I’m so sorry I forgot about your birthday. I thought it was in summer.",
            optionB = "My heartfelt apologies for forgetting your birthday. Let me take you to dinner to celebrate.",
            optionC = "Sorry I forgot, but I don’t understand why some people are so obsessed with birthdays.",
            optionD = "Forgive me for not buying you a present you’d like. Let’s celebrate next year.",
            optionE = "I didn’t mean to forget your birthday, but I’ve just been so busy this week.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. En yakın arkadaşınızın doğum gününü unuttuğunuzu fark ediyorsunuz. İçtenlikle özür dilemek (sincerely apologise) ve bunu telafi edeceğinizi (make up to her for it) söylemek istiyorsunuz. B seçeneğinde \"My heartfelt apologies for forgetting your birthday. Let me take you to dinner to celebrate.\" (Doğum gününü unuttuğum için en içten özürlerimi sunarım. Kutlamak için seni yemeğe çıkarayım) diyerek hem içten bir özür dilemekte hem de yemeğe çıkararak telafi etmektedir.",
            illustrationEmoji = "🎂"
        ),

        // Situation 5: Lied to teacher about mother sick, ashamed, apologise (2018-YDT Soru 5)
        Grade8TestQuestion(
            id = "yks_p_t48_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 48 (2018-2020 YDT Durum / Situation II)",
            promptText = SITUATION_PROMPT,
            questionText = "You couldn’t hand in your assignment on time, so you lied to your teacher about your mother being sick in hospital. The next day, your teacher found out the truth, then she phoned your mother. You are ashamed of what you did, and you apologise to your teacher: ----\n\n5. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2018-YDT)",
            optionA = "It’s a shame my mother didn’t back me up. I won’t ever talk to her again.",
            optionB = "I regret lying to you, but that’s my habit, and I can’t help it. But why did you call my mother?",
            optionC = "Sorry, I shouldn’t have lied. The truth is I played computer games instead of doing the homework.",
            optionD = "Sorry, I should have told you the truth. But then, you would have been worried about my mother.",
            optionE = "I apologise to you for not handing in the assignment, but you had given us so little time to finish it.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Ödevi zamanında teslim edemeyip annenizin hastanede olduğu yalanını söylediniz, öğretmeniniz gerçeği öğrendi. Yaptığınızdan utanıyor (ashamed) ve öğretmeninizden dürüstçe özür diliyorsunuz (apologise). C seçeneğindeki \"Sorry, I shouldn’t have lied. The truth is I played computer games instead of doing the homework.\" ifadesi hatayı samimiyetle kabul edip özür dileyen tek seçenektir.",
            illustrationEmoji = "📚"
        ),

        // Situation 6: Concert invitation vs grandma shopping, tactfully decline (2019-YDT Soru 6)
        Grade8TestQuestion(
            id = "yks_p_t48_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 48 (2018-2020 YDT Durum / Situation II)",
            promptText = SITUATION_PROMPT,
            questionText = "Your friends have invited you to a concert; however, you have already made plans with your grandmother to go shopping for an upcoming special occasion. So, you tactfully decline their offer by saying: ----\n\n6. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2019-YDT)",
            optionA = "Sure, as soon as I finish shopping with my grandmother, I’ll be at the concert hall. See you all there!",
            optionB = "Thanks for the invitation guys, but I’ve promised my grandma that I’d help out with some shopping as we have a party coming up.",
            optionC = "I’d rather spend the day with my grandmother shopping than go see a concert with you. It just doesn’t sound fun to me.",
            optionD = "I’m afraid I’ll have to pass. I’ve promised my grandma that we’d hang out together and then see a concert.",
            optionE = "I can’t believe my favourite singer is in town. Can I also bring my grandma to the concert?",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Arkadaşlarınız konsere davet etti ama siz daha önceden büyükannenizle alışverişe gitmek için sözleştiniz. Tekliflerini nazikçe/incitmeden reddetmek (tactfully decline) istiyorsunuz. B seçeneğindeki \"Thanks for the invitation guys, but I’ve promised my grandma that I’d help out with some shopping as we have a party coming up.\" hem teşekkür eden hem de geçerli mazereti nazikçe sunan uygun ifadedir.",
            illustrationEmoji = "🎶"
        ),

        // Situation 7: Friend running marathon after illness, encourage (2019-YDT Soru 7)
        Grade8TestQuestion(
            id = "yks_p_t48_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 48 (2018-2020 YDT Durum / Situation II)",
            promptText = SITUATION_PROMPT,
            questionText = "Your friend is going to run in a marathon but is doubtful if she can complete the race because she has recently been ill. Now that she is feeling better, you want to encourage her before she runs the race, so you say: ----\n\n7. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2019-YDT)",
            optionA = "Good luck, running in a marathon is difficult and now it will be even more challenging.",
            optionB = "Is this a good idea? Some runners can become ill when running such a long distance.",
            optionC = "You’ve worked hard to be in this marathon, and I’m sure you’ll do great from start to finish.",
            optionD = "Why don’t you consider running in next year’s marathon, instead? I’m sure you can do it then.",
            optionE = "You don’t have the courage to run a marathon because you’re disadvantaged from the start.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Arkadaşınız yakın zamanda hastalık geçirdiği için maratonu tamamlayabileceğinden şüphe duyuyor. Siz onu yarış öncesinde cesaretlendirmek (encourage her) istiyorsunuz. C seçeneğindeki \"You’ve worked hard to be in this marathon, and I’m sure you’ll do great from start to finish.\" (Bu maratonda olmak için çok çalıştın ve baştan sona harika olacağına eminim) güçlü bir cesaretlendirme ve destek cümlesidir.",
            illustrationEmoji = "🏃‍♀️"
        ),

        // Situation 8: Friend asked to check project, lack time, without offending (2019-YDT Soru 8)
        Grade8TestQuestion(
            id = "yks_p_t48_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 48 (2018-2020 YDT Durum / Situation II)",
            promptText = SITUATION_PROMPT,
            questionText = "One of your friends has asked you to check his project work before submitting it, but because of your own commitments, you lack the time to do it. You want to let him know about the situation without offending him, so you say: ----\n\n8. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2019-YDT)",
            optionA = "I wish you had given it to me days before. How can you expect me to do it in such a short time? You know I’m busy.",
            optionB = "Why don’t you ask another friend for help? I wish I could help you, but I’m clueless about the content of the project.",
            optionC = "I really would like to help you but I’m really very busy. I wish I had enough time. I’m very sorry.",
            optionD = "I’m sorry, I suppose you’d better do it yourself, it’s your own responsibility. I can’t spare any time.",
            optionE = "Do you think it’d be better if you asked your teacher to change the deadline? Otherwise, it won’t be possible to finish it.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Arkadaşınız projesini kontrol etmenizi istedi ancak kendi işleriniz yüzünden vaktiniz yok. Onu kırmadan / gücendirmeden (without offending him) durumu bildirmek istiyorsunuz. C seçeneğindeki \"I really would like to help you but I’m really very busy. I wish I had enough time. I’m very sorry.\" ifadesi samimi, nazik ve kırıcı olmayan bir reddediştir.",
            illustrationEmoji = "📑"
        ),

        // Situation 9: Bump into woman carrying groceries, feel terrible (2019-YDT Soru 9)
        Grade8TestQuestion(
            id = "yks_p_t48_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 48 (2018-2020 YDT Durum / Situation II)",
            promptText = SITUATION_PROMPT,
            questionText = "You are walking on a crowded street when suddenly you bump into a woman carrying several grocery bags and cause her to drop her groceries all over the ground. You feel terrible for the accident and say to her: ----\n\n9. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2019-YDT)",
            optionA = "Hey lady! Watch where you’re going!",
            optionB = "Excuse me? Why would I help with those?",
            optionC = "Sorry, but that shop should offer higher quality grocery bags so accidents like this won’t happen.",
            optionD = "I guess if we were both paying attention this would have never happened.",
            optionE = "I’m so sorry! Here, let me help you with your things.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Kalabalık caddede yürürken alışveriş poşetleri taşıyan bir kadına çarpıp poşetleri yere düşürdünüz. Bu kaza için kendinizi berbat hissediyorsunuz (feel terrible). E seçeneğindeki \"I’m so sorry! Here, let me help you with your things.\" (Çok özür dilerim! Eşyalarınızı toplamanıza yardım edeyim) içten bir özür ve anında yardım teklifidir.",
            illustrationEmoji = "🛍️"
        ),

        // Situation 10: Overcharged on card, call restaurant, ask politely (2019-YDT Soru 10)
        Grade8TestQuestion(
            id = "yks_p_t48_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 48 (2018-2020 YDT Durum / Situation II)",
            promptText = SITUATION_PROMPT,
            questionText = "You go to a restaurant for lunch and pay with your credit card. When you check your bank statement later on, you realise the cashier has charged you more than your actual bill. So you call the restaurant and ask politely: ----\n\n10. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2019-YDT)",
            optionA = "Your waiter charged me more than the amount of my bill. Put yourself in my shoes, can you imagine my frustration?",
            optionB = "I’ve just realised that I paid more than the bill by mistake. Have you ever thought about firing your overcharging cashier?",
            optionC = "I think there’s been a mistake with my bill. Would it be possible to correct it and give me a refund?",
            optionD = "I’m busy with too many things at the moment and now look what you’ve made me deal with. Can you send my refund with one of your waiters?",
            optionE = "I don’t remember his name, but the waiter gave me the wrong bill. Can you check what’s going on?",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Restoranda kartınızdan faturanızdan fazla çekildiğini fark edip restorana telefon açıyorsunuz ve kibarca durumu soruyorsunuz (ask politely). C seçeneğindeki \"I think there’s been a mistake with my bill. Would it be possible to correct it and give me a refund?\" (Hesabımda bir hata olduğunu düşünüyorum. Düzeltip para iadesi yapmanız mümkün olabilir mi?) son derece kibar ve çözüm odaklı bir sorudur.",
            illustrationEmoji = "💳"
        ),

        // Situation 11: Son asks to go camping with Jason, firmly refuse (2020-YDT Soru 11)
        Grade8TestQuestion(
            id = "yks_p_t48_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 48 (2018-2020 YDT Durum / Situation II)",
            promptText = SITUATION_PROMPT,
            questionText = "Your teenage son asks for your permission to go on a five-day camping holiday with one of his friends, Jason. You think Jason has a bad influence on your son and a long holiday might make things even worse, so you firmly refuse to give permission: ----\n\n11. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2020-YDT)",
            optionA = "Sorry dear, but such a long trip would definitely be a disaster with Jason. So, we need to discuss it.",
            optionB = "You know I don’t like Jason, but he may be good fun on a trip.",
            optionC = "Do whatever you want, just try to be firm with Jason.",
            optionD = "There’s no way I’ll allow you to take that trip with Jason.",
            optionE = "If you obey my strict rules, I won’t stand in your way.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Genç oğlunuz Jason ile 5 günlük kampa gitmek için izin istiyor. Jason'ın kötü bir etkisi olduğunu düşünüyorsunuz ve kesin bir dille reddediyorsunuz (firmly refuse to give permission). D seçeneğindeki \"There’s no way I’ll allow you to take that trip with Jason.\" (Jason ile o geziye çıkmana hiçbir şekilde izin vermeyeceğim) kesin ve net bir ret ifadesidir.",
            illustrationEmoji = "⛺"
        )
    )
}
