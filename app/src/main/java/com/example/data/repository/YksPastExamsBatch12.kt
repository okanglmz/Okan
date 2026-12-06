package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch12 contains Batch 12 of official YKS/YDT past exam questions.
 * - Test 34: Questions 91 - 100 (2024-YDT Paragraf VII: Creativity Levels, King Arthur & Camelot, Ancient Pathogens, Peru Female Hunter)
 * - Test 35: Questions 100 - 109 (2024-2025 YDT Paragraf VIII: Andean Female Hunter, 19th-C. Paediatrics, Black Death & CCR5, Kieran Egan)
 */
object YksPastExamsBatch12 {

    private const val READING_PROMPT = "Aşağıdaki parçaya göre soruyu cevaplayınız."

    // --- TEST 34: 2024 YDT Paragraf VII (Sorular 91 - 100) ---
    val test34Questions: List<Grade8TestQuestion> = listOf(
        // Paragraf 1: Yaratıcılık Türleri (Big-C, Little-C, Mini-C) (2024-YDT Q91-93)
        Grade8TestQuestion(
            id = "yks_p_t34_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 34 (2024 YDT Paragraf VII)",
            promptText = READING_PROMPT,
            questionText = "The standard definition of creativity focuses on product: a creator is someone who produces something novel within a domain. This definition refers to the kind of domain-changing creativity, called Big-C creativity. Big-C creativity describes revolutionary contributions like Thomas Edison’s invention of the light bulb, while Little-C creativity refers to ordinary actions such as creating a new recipe. Which of these do children demonstrate? Given that one must master a domain, said to take about ten years, before one can change it, then by definition no child can be a Big-C creator. Typical children are Little-C creators. Even child prodigies cannot be considered creative in the Big-C sense: Mozart’s 5-year-old composition, Minuet and Trio in G major, was stunning for a 5-year old, but it did not change the domain of classical music. But, Mozart’s childhood creativity is qualitatively distinct from the creative play seen in a typical preschool classroom, and this has led to the concept of Mini-C creativity. Mini-C creativity describes the novel and personally meaningful interpretations and insights involved in the learning process, where children actively construct and reconstruct their own knowledge sets as they interpret new experiences.\n\n91. According to the passage, the difference between Big-C and Little-C creativity ----. (2024-YDT)",
            optionA = "depends mostly on the age and physical development of the creator",
            optionB = "is clearly seen in the early childhood works of prodigies like Mozart",
            optionC = "requires at least a decade of academic training in pre-school classrooms",
            optionD = "is based on whether a creation can be labelled as ground-breaking or not",
            optionE = "cannot be fully understood through the examination of final products",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Metne göre Big-C yaratıcılık 'revolutionary contributions' (çığır açıcı, alan değiştiren katkılar) iken Little-C yaratıcılık 'ordinary actions such as creating a new recipe' (yeni bir yemek tarifi gibi sıradan eylemler) ile ilgilidir. Dolayısıyla aralarındaki temel fark, ortaya konan eserin çığır açıcı (ground-breaking) olup olmadığına dayanır.",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "yks_p_t34_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 34 (2024 YDT Paragraf VII)",
            promptText = READING_PROMPT,
            questionText = "[Creativity Levels]\n\n92. It can be understood from the passage that Mini-C creativity ----. (2024-YDT)",
            optionA = "is completely identical to the ordinary everyday Little-C creative actions",
            optionB = "enables children to immediately change the classical music domain",
            optionC = "only occurs after ten years of intensive study in a specific professional field",
            optionD = "was first discovered by Thomas Edison during his light bulb experiments",
            optionE = "involves a child actively constructing and reconstructing their own knowledge set",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Parçanın son bölümünde Mini-C yaratıcılığın, çocukların yeni bilgileri ve deneyimleri kendi iç dünyalarında anlamlandırarak 'actively construct and reconstruct their own knowledge set' (kendi bilgi kümesini aktif olarak inşa ve yeniden inşa etmesi) ile ilgili olduğu belirtilmiştir.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "yks_p_t34_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 34 (2024 YDT Paragraf VII)",
            promptText = READING_PROMPT,
            questionText = "[Creativity Levels]\n\n93. What is the author's primary purpose in writing this passage? (2024-YDT)",
            optionA = "To prove that child prodigies like Mozart are superior to modern inventors",
            optionB = "To argue that creativity should not be taught in preschool classrooms",
            optionC = "To criticise the ten-year rule required to master a professional domain",
            optionD = "To introduce the criteria applied to make evaluations about creativity levels",
            optionE = "To advise parents on how to raise children who can produce Big-C creations",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Yazarın bu metindeki temel amacı yaratıcılık düzeylerini (Big-C, Little-C, Mini-C) ve bu düzeyleri değerlendirirken kullanılan ölçütleri (criteria) açıklamaktır.",
            illustrationEmoji = "📚"
        ),

        // Paragraf 2: Kral Arthur, Camelot ve Slack Roma Kalesi (2024-YDT Q94-96)
        Grade8TestQuestion(
            id = "yks_p_t34_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 34 (2024 YDT Paragraf VII)",
            promptText = READING_PROMPT,
            questionText = "Whether King Arthur really existed or is simply a creature of myth and folklore has fascinated historians and archaeologists for centuries. Central to the Arthurian legend is Camelot, the fabled castled city where Arthur held his court and the Round Table. While some claim Camelot never existed, others have sought its real-world location across Britain. Recently, retired professor Peter Field suggested that Camelot was in fact a Roman fort called Camulodunum, situated in Slack, West Yorkshire. 'It was quite by chance,' says Professor Field, who made the connection while examining Roman road maps and historical place names. He argues that Camulodunum’s strategic location allowed Arthur to command forces and counter invasions from different directions. However, other historians remain skeptical, arguing that the link between linguistic evolution and physical evidence is tenuous. Thus, the debate over King Arthur and his legendary fortress Camelot still remains an unresolved and passionately contested puzzle.\n\n94. It is pointed out in the passage that historians and researchers ----. (2024-YDT)",
            optionA = "do not absolutely know whether King Arthur really existed or not",
            optionB = "have unanimously agreed that Camelot was located in West Yorkshire",
            optionC = "discovered physical stone ruins of Camelot's Round Table at Slack",
            optionD = "consider Arthurian legends to be entirely accurate historical accounts",
            optionE = "believe that Roman road maps were deliberately drawn to hide Camelot",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Parçanın ilk cümlesinde 'Whether King Arthur really existed or is simply a creature of myth and folklore has fascinated historians and archaeologists for centuries' denilerek, Kral Arthur'un gerçekten var olup olmadığının kesin olarak bilinmediği açıkça belirtilmektedir.",
            illustrationEmoji = "🏰"
        ),
        Grade8TestQuestion(
            id = "yks_p_t34_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 34 (2024 YDT Paragraf VII)",
            promptText = READING_PROMPT,
            questionText = "[King Arthur & Camelot]\n\n95. According to the passage, Professor Field suggests that he ----. (2024-YDT)",
            optionA = "spent forty years conducting archaeological excavations at Slack",
            optionB = "proved that the Round Table was constructed by Roman soldiers",
            optionC = "rejected all historical maps of Roman Britain as completely unreliable",
            optionD = "found Arthur's legendary sword Excalibur inside the fort of Slack",
            optionE = "unearthed the mystery of the legendary city Camelot unintentionally",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Parçada Profesör Field'ın 'It was quite by chance' (tamamen tesadüf eseri) diyerek bu buluşu ve Camelot'un olası yerini kasıtsızca/tesadüfen ('unintentionally') ortaya çıkardığı aktarılmaktadır.",
            illustrationEmoji = "🗺️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t34_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 34 (2024 YDT Paragraf VII)",
            promptText = READING_PROMPT,
            questionText = "[King Arthur & Camelot]\n\n96. Which of the following can be concluded about the true identity of Camelot? (2024-YDT)",
            optionA = "It was conclusively proven to be a Roman fortress by all archaeologists",
            optionB = "It has been officially recognized as a UNESCO World Heritage site",
            optionC = "It still remains as a debatable issue with conflicting opinions",
            optionD = "It was completely disregarded by historians after Field's study",
            optionE = "It existed only in French poetry and had no British connection",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçanın sonunda 'the debate over King Arthur and his legendary fortress Camelot still remains an unresolved and passionately contested puzzle' denerek konunun halen çözümsüz ve tartışmalı (debatable issue) olduğu ifade edilmektedir.",
            illustrationEmoji = "⚔️"
        ),

        // Paragraf 3: Antik Patojenler, Virüsler ve Bakteriler (2024-YDT Q97-99)
        Grade8TestQuestion(
            id = "yks_p_t34_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 34 (2024 YDT Paragraf VII)",
            promptText = READING_PROMPT,
            questionText = "Throughout human history, our deadliest opponents have never been across a battlefield; rather, microscopic pathogens have claimed far more lives than all wars combined. Epidemics like the Black Death, caused by the bacterium Yersinia pestis, devastated entire continents and altered the course of human civilizations. Today, advances in ancient DNA extraction allow scientists to recover genetic material from centuries-old skeletal remains and dental pulp. By reconstructing the evolutionary history of ancient viruses and bacteria, researchers can determine how these pathogens mutated, jumped between species, and developed resistance. Studying ancient pathogens is not merely an academic exercise; it equips modern scientists with crucial insight into how future pandemics might emerge and how novel infectious threats can be effectively anticipated and mitigated.\n\n97. It is clearly stated in the passage that microscopic pathogens ----. (2024-YDT)",
            optionA = "have caused more deaths than battles throughout history",
            optionB = "were completely eradicated following the end of the Black Death",
            optionC = "only infected ancient animals and never crossed into human hosts",
            optionD = "are impossible to detect in skeletal remains and ancient teeth",
            optionE = "have ceased mutating due to modern medical advancements",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Metnin ilk cümlesinde 'microscopic pathogens have claimed far more lives than all wars combined' (mikroskobik patojenler tüm savaşların toplamından daha fazla can almıştır) denmektedir. Dolayısıyla tarihteki savaşlardan çok daha fazla ölüme sebep olmuşlardır.",
            illustrationEmoji = "🦠"
        ),
        Grade8TestQuestion(
            id = "yks_p_t34_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 34 (2024 YDT Paragraf VII)",
            promptText = READING_PROMPT,
            questionText = "[Ancient Pathogens]\n\n98. According to the passage, studying ancient genetic material from viruses and bacteria ----. (2024-YDT)",
            optionA = "is deemed dangerous and banned by international health regulations",
            optionB = "could later lead to better predictions and measures for future outbreaks",
            optionC = "has proven that ancient civilizations had effective chemical vaccines",
            optionD = "shows that Yersinia pestis was harmless to human immune systems",
            optionE = "is limited only to the study of dental pulp from the nineteenth century",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçanın son cümlesinde 'it equips modern scientists with crucial insight into how future pandemics might emerge and how novel infectious threats can be effectively anticipated and mitigated' denilerek, gelecekteki salgınlar için daha iyi öngörü ve önlemler geliştirmeye katkı sağlayacağı vurgulanmaktadır.",
            illustrationEmoji = "🔬"
        ),
        Grade8TestQuestion(
            id = "yks_p_t34_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 34 (2024 YDT Paragraf VII)",
            promptText = READING_PROMPT,
            questionText = "[Ancient Pathogens]\n\n99. What is the main objective of the author in this passage? (2024-YDT)",
            optionA = "To illustrate why ancient wars were deadlier than modern conflicts",
            optionB = "To prove that the Black Death was exclusively confined to Europe",
            optionC = "To argue that DNA extraction from skeletal teeth is overly expensive",
            optionD = "To discourage scientists from researching extinct disease strains",
            optionE = "To highlight the importance of studying the origins of disease-causing bacteria and viruses",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Yazarın bu parçadaki temel gayesi, hastalık yapan bakteri ve virüslerin geçmişini/kökenlerini araştırmanın önemini ve gelecekteki salgınlarla mücadeledeki kilit rolünü vurgulamaktır.",
            illustrationEmoji = "💉"
        ),

        // Paragraf 4: Peru And Dağları 9000 Yıllık Kadın Avcı Mezarı (2024-YDT Q100)
        Grade8TestQuestion(
            id = "yks_p_t34_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 34 (2024 YDT Paragraf VII)",
            promptText = READING_PROMPT,
            questionText = "In 2018, archaeologists excavating the high-altitude site of Wilamaya Patjxa in the Andean highlands of Peru uncovered a 9,000-year-old burial that transformed modern understanding of prehistoric society. The skeleton belonged to a young woman aged between 17 and 19 years old, and alongside her body was an array of stone hunting equipment: finely sharpened projectile points, scraping tools, and animal processing implements. In hunter-gatherer archaeology, goods interred with an individual accompany them as personal possessions reflecting their living role and social standing. The presence of this comprehensive, high-quality big-game hunting toolkit with a female individual showed that big-game hunting was not exclusively a male activity, challenging the long-standing 'man-the-hunter' model of early human history.\n\n100. According to the passage, which of the following is true about the excavation in Peru? (2024-YDT)",
            optionA = "The burial contained only farming tools, proving women engaged only in agriculture",
            optionB = "The materials found in the grave reflect the social status of the dead person in her community",
            optionC = "Archaeologists concluded that hunting tools were placed by mistake in a woman's grave",
            optionD = "The discovery confirmed that prehistoric men did all the hunting and women gathered food",
            optionE = "The deceased woman was an elderly leader who never participated in physical hunts",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Metinde 'goods interred with an individual accompany them as personal possessions reflecting their living role and social standing' ifadesi yer almaktadır. Bu aletler ölen kişinin topluluktaki rolünü ve sosyal statüsünü (social status) yansıtmaktadır.",
            illustrationEmoji = "🏹"
        )
    )

    // --- TEST 35: 2024-2025 YDT Paragraf VIII (Sorular 100 - 109) ---
    val test35Questions: List<Grade8TestQuestion> = listOf(
        // Paragraf 1: Peru And Dağları 9000 Yıllık Kadın Avcı (2024-YDT Q100-102)
        Grade8TestQuestion(
            id = "yks_p_t35_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 35 (2024-2025 YDT Paragraf VIII)",
            promptText = READING_PROMPT,
            questionText = "When scientists from the University of California excavated a 9000-year-old grave in the Andes Mountains of Peru, they were in for a major surprise. The grave included many well-made knives and spearheads, which is a clear indication of the dead being a well-respected hunter. The scientists found bones from deer and llama, together with tools for butchering the animals. The real surprise came from the hunter’s own bones, which were thin and light, making scientists suspect that it could be a woman. This was confirmed by the examination of the protein amelogenin in the tooth enamel, which showed that the hunter’s dental enamel lacked Y chromosome-specific amelogenin. As a result, it was revealed that the hunter, estimated to have died at the age of 17-19, was indeed a woman. The discovery challenges the conception of hunter-gatherer communities in which men hunted while women took care of other chores such as collecting roots, fruits, and berries. The scientists broadened their studies with excavation reports from 107 Stone Age graves from 8000+ years ago across South and North America. The results showed that 11 of the 27 graves that were found with hunting gear were women. Therefore, the researchers came up with the conclusion that the participation of females in hunting was not a rarity and that anywhere between 30 to 50 percent of the hunters were women.\n\n100. According to the passage, which of the following is true about the excavation in Peru? (2024-YDT)",
            optionA = "It proved that hunting large animals was exclusively performed by male members of the tribe",
            optionB = "The materials found in the grave reflect the social status of the dead person in her community",
            optionC = "The tools found in the grave were predominantly used for agriculture rather than hunting",
            optionD = "The discovery was disregarded by most archaeologists due to insufficient skeletal evidence",
            optionE = "Scientists were certain from the very beginning that the grave belonged to an elderly woman",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada geçen '...which is a clear indication of the dead being a well-respected hunter' ifadesinden mezarda bulunan iyi işlenmiş alet ve mızrak uçlarının, kişinin topluluktaki saygın konumunu ve sosyal statüsünü (social status) yansıttığı anlaşılmaktadır.",
            illustrationEmoji = "🏹"
        ),
        Grade8TestQuestion(
            id = "yks_p_t35_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 35 (2024-2025 YDT Paragraf VIII)",
            promptText = READING_PROMPT,
            questionText = "[Andean Female Hunter]\n\n101. It can be understood from the passage that ----. (2024-YDT)",
            optionA = "amelogenin protein analysis has completely replaced traditional radiocarbon dating techniques",
            optionB = "women in Andean hunter-gatherer societies were strictly forbidden from butchering animals",
            optionC = "female hunters were usually buried without weapons due to Stone Age traditions",
            optionD = "with the discovery of a 9000-year-old grave in Peru, the idea of a sharp division of duties based on gender within hunter-gatherer communities became open to debate",
            optionE = "early humans lived in strictly patriarchal tribes where women had no role in acquiring food",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Parçada 'The discovery challenges the conception of hunter-gatherer communities in which men hunted while women took care of other chores...' denmektedir. Peru'daki bu keşif, avcı-toplayıcı toplumlardaki cinsiyete dayalı kesin görev dağılımı anlayışını tartışmaya açmıştır (became open to debate).",
            illustrationEmoji = "🏺"
        ),
        Grade8TestQuestion(
            id = "yks_p_t35_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 35 (2024-2025 YDT Paragraf VIII)",
            promptText = READING_PROMPT,
            questionText = "[Andean Female Hunter]\n\n102. What is the passage mainly about? (2024-YDT)",
            optionA = "The technological advancements in tooth enamel analysis and protein identification",
            optionB = "The redefinition of Stone Age gender roles thanks to the excavations conducted in various graves, triggered by the excavation of a 9000-year-old grave",
            optionC = "The historical migration routes of early humans across South and North America",
            optionD = "Why ancient Andean civilizations prioritized hunting deer and llama over agriculture",
            optionE = "The life expectancy of young female hunters in prehistoric mountain regions",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçanın ana fikri, Peru'daki 9000 yıllık kadın avcı mezarı ve Amerika genelindeki Taş Devri mezarlarının analizi sayesinde avcı-toplayıcı toplumlardaki kadın-erkek rollerinin yeniden tanımlanmasıdır (redefinition of Stone Age gender roles).",
            illustrationEmoji = "🦴"
        ),

        // Paragraf 2: 19. ve 20. Yüzyılda Pediatri ve Çocuk Yetiştirme (2024-YDT Q103-105)
        Grade8TestQuestion(
            id = "yks_p_t35_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 35 (2024-2025 YDT Paragraf VIII)",
            promptText = READING_PROMPT,
            questionText = "In the late 19th and early 20th centuries, as the medical specialty of paediatrics emerged and the idea of thorough infant health care took hold, paediatricians pronounced themselves as authorities on infant feeding, often warning mothers about the dangers of maternal ignorance. By the 1920s and 1930s, especially after the First World War, psychological ideas increasingly permeated child-rearing advice, and mothers learned that there were scientific rationales for psychological as well as for physical care. Middle-class mothers, particularly in urban areas, eagerly embraced this advice, regarding the doctor as an essential partner in raising a child. However, poorer and working-class mothers were often sceptical of this scientific guidance. Having limited resources and relying heavily on traditional extended-family networks and generational knowledge, they viewed paediatricians' rigid feeding schedules and sterile practices as impractical and disconnected from the harsh realities of their daily lives. Thus, the acceptance of modern paediatric authority was not uniform across all social classes.\n\n103. According to the passage, in the late 19th and early 20th centuries, ----. (2024-YDT)",
            optionA = "child-rearing advice remained exclusively based on traditional superstitions",
            optionB = "doctors completely discouraged mothers from seeking any formal medical guidance",
            optionC = "maternal mortality rates reached an unprecedented peak due to infant feeding errors",
            optionD = "most governments prohibited mothers from breast-feeding without medical supervision",
            optionE = "the notion of proper infant health care became widespread, which increased paediatricians’ predominance in the area of infant feeding",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Parçada '...as the medical specialty of paediatrics emerged and the idea of thorough infant health care took hold, paediatricians pronounced themselves as authorities on infant feeding...' ifadesi yer alır. Yani bebek sağlığı anlayışının yerleşmesi, çocuk doktorlarının beslenme alanındaki otoritesini/baskınlığını artırmıştır.",
            illustrationEmoji = "🍼"
        ),
        Grade8TestQuestion(
            id = "yks_p_t35_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 35 (2024-2025 YDT Paragraf VIII)",
            promptText = READING_PROMPT,
            questionText = "[Paediatrics & Child Care]\n\n104. Which of the following describes a development in child care following the First World War? (2024-YDT)",
            optionA = "A complete abandonment of physical hygiene in favor of psychological tests",
            optionB = "The promotion of mothers’ awareness of psychological and physical care of their infants through scientific support",
            optionC = "The prohibition of urban mothers from consulting paediatricians",
            optionD = "A general rejection of modern medical advice by all middle-class families",
            optionE = "The establishment of compulsory state-run nurseries for all urban infants",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 1. Dünya Savaşı sonrasında 'mothers learned that there were scientific rationales for psychological as well as for physical care' denilmektedir. Yani annelerin bebek bakımı konusunda hem psikolojik hem de fiziksel açıdan bilimsel destekle farkındalık kazanması sağlanmıştır.",
            illustrationEmoji = "🩺"
        ),
        Grade8TestQuestion(
            id = "yks_p_t35_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 35 (2024-2025 YDT Paragraf VIII)",
            promptText = READING_PROMPT,
            questionText = "[Paediatrics & Child Care]\n\n105. Why does the author mention the scepticism of poor and working-class mothers? (2024-YDT)",
            optionA = "To suggest that traditional practices were scientifically superior to modern medicine",
            optionB = "To criticise working-class mothers for neglecting their infants' basic health",
            optionC = "To emphasise the impact of socioeconomic factors on the recognition of scientific authority",
            optionD = "To explain why paediatricians stopped offering advice to families in urban areas",
            optionE = "To prove that medical knowledge in the 1930s was deliberately kept secret from the public",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Yazar, dar gelirli annelerin katı tıbbi kurallara şüpheyle bakışını orta sınıf annelerin kabullenişiyle karşılaştırarak, sosyoekonomik faktörlerin bilimsel otoritenin kabul görmesindeki etkisini (impact of socioeconomic factors on the recognition of scientific authority) vurgulamaktadır.",
            illustrationEmoji = "🤱"
        ),

        // Paragraf 3: Veba (Black Death), CCR5 Gen Mutasyonu ve Dr. Stephen O'Brien (2025-YDT Q106-108)
        Grade8TestQuestion(
            id = "yks_p_t35_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 35 (2024-2025 YDT Paragraf VIII)",
            promptText = READING_PROMPT,
            questionText = "In the mid-14th century, the Black Death swept across Europe, wiping out an estimated one-third to one-half of the population. Historical records indicate that while entire towns perished, some people never caught the disease although they were in close contact with those who had. For centuries, this survival mystery remained unsolved. In the 1990s, geneticist Dr. Stephen O’Brien and his colleagues investigated the genetics of Black Death survivors' descendants. They made an astonishing discovery: a specific genetic mutation called CCR5-delta 32 prevents the plague bacterium (Yersinia pestis) from entering white blood cells. What surprised Dr. O’Brien even more was the realization that the critical gene CCR5 that saved the lives of Black Death survivors was the same gene that today helps people infected with the HIV virus to survive. People carrying two copies of the CCR5-delta 32 mutation are virtually immune to HIV infection, as the virus uses the CCR5 receptor as a doorway to invade cells. This profound discovery illustrated how ancestral plagues shaped human genetics and provided modern medicine with groundbreaking targets for treating contemporary viral epidemics.\n\n106. According to historical records mentioned in the passage, the Black Death (bubonic plague) ----. (2025-YDT)",
            optionA = "caused equal mortality rates across every single village without exception",
            optionB = "was transmitted only through contaminated drinking water rather than personal contact",
            optionC = "was not seen in certain people despite exposure to infected individuals",
            optionD = "disappeared completely within a single year due to natural genetic immunity",
            optionE = "affected only individuals with pre-existing immune system disorders",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada '...while entire towns perished, some people never caught the disease although they were in close contact with those who had' denilmektedir. Yani veba, enfekte kişilerle yakın temasa maruz kalmalarına (exposure) rağmen bazı kişilerde görülmemiştir.",
            illustrationEmoji = "🐀"
        ),
        Grade8TestQuestion(
            id = "yks_p_t35_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 35 (2024-2025 YDT Paragraf VIII)",
            promptText = READING_PROMPT,
            questionText = "[Bubonic Plague & CCR5 Gene]\n\n107. Which of the following surprised Dr. Stephen O’Brien regarding his genetic discovery? (2025-YDT)",
            optionA = "That the Black Death was actually caused by a virus rather than a bacterium",
            optionB = "The genetic mutation that provided protection against the bubonic plague allows some people to cope with HIV at present",
            optionC = "That only individuals living in mountainous regions developed immunity to pandemics",
            optionD = "That the CCR5 receptor is found exclusively in animal species rather than humans",
            optionE = "That none of the descendants of plague survivors inherited the protective mutation",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'What surprised Dr. O’Brien even more was the realization that the critical gene CCR5 that saved the lives of Black Death survivors was the same gene that today helps people infected with the HIV virus to survive' denmektedir. Vebaya karşı koruyan mutasyonun günümüzde HIV virüsüyle mücadelede de etkili olması Dr. O'Brien'ı şaşırtmıştır.",
            illustrationEmoji = "🧬"
        ),
        Grade8TestQuestion(
            id = "yks_p_t35_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 35 (2024-2025 YDT Paragraf VIII)",
            promptText = READING_PROMPT,
            questionText = "[Bubonic Plague & CCR5 Gene]\n\n108. What is the primary purpose of the author in this passage? (2025-YDT)",
            optionA = "To argue that medieval sanitation methods were more effective than modern pharmacology",
            optionB = "To criticise historical record-keepers for exaggerating the death toll of the Black Death",
            optionC = "To explain why genetic mutations are always harmful to human survival",
            optionD = "To draw particular attention to the research conducted by Dr O’Brien, which illustrated the importance of the CCR5-delta 32 mutation",
            optionE = "To describe the precise biochemical synthesis of vaccines used against Yersinia pestis",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Yazarın bu metindeki temel gayesi, Dr. O'Brien'ın CCR5-delta 32 gen mutasyonunun tarihi veba salgınındaki ve modern HIV tedavisindeki kilit önemini ortaya koyan araştırmasına dikkat çekmektir.",
            illustrationEmoji = "🔬"
        ),

        // Paragraf 4: Kieran Egan'ın Bilişsel Gelişim Katmanları ve Mitik Katman (2025-YDT Q109)
        Grade8TestQuestion(
            id = "yks_p_t35_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 35 (2024-2025 YDT Paragraf VIII)",
            promptText = READING_PROMPT,
            questionText = "Canadian educational philosopher Kieran Egan proposed a distinctive theory of cognitive development that challenges traditional stage theories. Unlike Jean Piaget’s model, where children leave earlier developmental stages behind as they transition to new ones, Egan describes development in terms of cumulative 'layers of understanding': Somatic, Mythic, Romantic, Philosophic, and Ironic. As learners develop, they add new layers of sophistication onto the qualities of earlier layers, and thus each layer contributes something vital to the mature mind. In the Mythic layer, typically developed between ages four and nine as spoken language is mastered, children understand the world primarily through emotions, stories, binary opposites (such as good vs. evil, courage vs. fear), and metaphor. Rather than abandoning this narrative and imaginative way of thinking when they grow older, mature adults retain and integrate these emotional and story-telling capacities into more sophisticated intellectual frameworks.\n\n109. According to Kieran Egan’s theory described in the passage, which of the following is true? (2025-YDT)",
            optionA = "When learners step into a new layer, they incorporate the qualities that are characteristic of earlier layers into the new one",
            optionB = "Children completely discard emotional and story-based thinking as soon as they reach age nine",
            optionC = "Piaget’s stage model is proven to be completely identical to Egan’s cumulative layers",
            optionD = "The Mythic layer is the only layer of understanding that a person relies on throughout their entire adult life",
            optionE = "Mature learners must eradicate metaphors and binary opposites to achieve rational philosophical thinking",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Metinde 'As learners develop, they add new layers of sophistication onto the qualities of earlier layers, and thus each layer contributes something vital to the mature mind' ve 'mature adults retain and integrate these emotional and story-telling capacities' denmektedir. Yani öğrenenler yeni bir katmana geçtiklerinde önceki katmanların niteliklerini geride bırakmaz, yeni katmana dahil ederler (incorporate into the new one).",
            illustrationEmoji = "📖"
        )
    )

    // --- TEST 36: 2025 YDT Paragraf IX (Sorular 110 - 119) ---
    val test36Questions: List<Grade8TestQuestion> = listOf(
        // Paragraf 1: Kieran Egan'ın Eğitsel Gelişim Katmanları ve Mitik Katman Devamı (2025-YDT Q110-111)
        Grade8TestQuestion(
            id = "yks_p_t36_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 36 (2025 YDT Paragraf IX)",
            promptText = READING_PROMPT,
            questionText = "The Canadian educator Kieran Egan describes the educational development of learners as a process of accumulating ‘layers’ of ability to engage with the world. As learners develop, they add new layers of sophistication onto the qualities of earlier layers, and thus each layer contributes something vital to their ability to recognise the world. Egan proposes that children aged 4 to 10, who are in the ‘mythic’ layer, puzzle out the world by resorting to emotional categories, such as love, hate, fear, joy, and to morals (principles of good behaviour). They want to know how to feel about what they learn, and they learn new concepts and understand the world through exploration of polar opposites such as a wicked witch vs. the perfect princess. Learners interpret the world in terms of absolutes (ideas that are considered to be true or valid in all circumstances) in the same way that a fairy tale operates: the wicked witch is all bad; the perfect princess is all good. In order to plan effective learning experiences for children in the mythic layer, Egan recommends that teachers design classroom activities that enable students to depict what they are learning by using their emotions and broad moral categories (happy vs. sad, polite vs. rude, etc.).\n\n110. According to the passage, emotional and moral categories in the mythic layer ----. (2025-YDT)",
            optionA = "are not suitable for children because they cause black-and-white thinking",
            optionB = "are fundamental to their learning process since they are the sources through which learners make sense of the world",
            optionC = "should be replaced with purely rational and scientific explanations as soon as possible",
            optionD = "distract students from understanding more practical daily concepts",
            optionE = "are only useful when dealing with fictional stories rather than classroom subjects",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada çocukların mitik katmanda dünyayı anlamlandırırken sevgi, nefret, korku gibi duygusal ve ahlaki kategorilere başvurduğu ('puzzle out the world by resorting to emotional categories, such as love, hate, fear, joy, and to morals') belirtilmiştir. Bu nedenle bu kategoriler öğrenenlerin dünyayı anlamlandırmalarını sağlayan kaynaklar olup öğrenme sürecinin temelidir (fundamental to their learning process).",
            illustrationEmoji = "👧"
        ),
        Grade8TestQuestion(
            id = "yks_p_t36_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 36 (2025 YDT Paragraf IX)",
            promptText = READING_PROMPT,
            questionText = "[Kieran Egan's Cognitive Layers]\n\n111. Why does the author mention the contrast between a wicked witch and the perfect princess? (2025-YDT)",
            optionA = "To illustrate how fairy tales can distort children's moral understanding of real people",
            optionB = "To argue that children's literature should eliminate villainous characters",
            optionC = "To prove that early childhood education should focus exclusively on classic fairy tales",
            optionD = "To show that children in the mythic layer cannot distinguish fantasy from reality",
            optionE = "To highlight children’s tendency to figure out the world by contrasting concepts",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Yazar 'wicked witch vs. the perfect princess' örneğini çocukların dünyayı zıt kutuplar ve kavramlar üzerinden keşfedip anlamlandırma eğilimini ('through exploration of polar opposites... interpret the world in terms of absolutes') vurgulamak amacıyla (to highlight children's tendency to figure out the world by contrasting concepts) vermiştir.",
            illustrationEmoji = "🧙‍♀️"
        ),

        // Paragraf 2: İrade ve Öz Konuşma (\"I don't\" vs \"I can't\") (2025-YDT Q112-114)
        Grade8TestQuestion(
            id = "yks_p_t36_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 36 (2025 YDT Paragraf IX)",
            promptText = READING_PROMPT,
            questionText = "When facing temptation or trying to maintain discipline, the exact words we choose can have an enormous psychological impact. In a series of studies led by Professor Vanessa Patrick from the University of Houston, researchers explored the difference between saying 'I can’t' and 'I don’t' when resisting unwanted behaviors. Saying 'I can’t' sets up a psychological frame of deprivation and external limitation—it implies that you want something, but outside forces or restrictions are holding you back. This subtle feeling of deprivation weakens personal resolve and triggers feelings of frustration and incapability. In contrast, stating 'I don’t' (for example, 'I don’t eat junk food' or 'I don’t skip workouts') signals personal authority, empowerment, and self-identity. It establishes a firm, non-negotiable personal policy rooted in one's core values. The research demonstrated that individuals who used 'I don't' framing were vastly more successful in exercising self-control, overcoming temptations, and sticking to their long-term health and productivity goals.\n\n112. According to the research conducted by Prof. Vanessa Patrick, using the phrase 'I don't' ----. (2025-YDT)",
            optionA = "makes individuals feel that they are missing out on enjoyable opportunities",
            optionB = "creates external pressure that often leads to increased anxiety and failure",
            optionC = "should be avoided when setting ambitious long-term goals",
            optionD = "can help you overcome your temptation that prevents you from achieving your goal",
            optionE = "is only effective when supported by rewards from others",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Parçada 'I don't' ifadesini kullanmanın kişinin hedefine ulaşmasını engelleyen cazip dürtüleri / ayartmaları aşmasına yardımcı olduğu ('individuals who used 'I don't' framing were vastly more successful in exercising self-control, overcoming temptations, and sticking to their long-term health and productivity goals') açıkça belirtilmiştir.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "yks_p_t36_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 36 (2025 YDT Paragraf IX)",
            promptText = READING_PROMPT,
            questionText = "[Willpower & Self-Talk]\n\n113. It is pointed out in the passage that saying 'I don't' ----. (2025-YDT)",
            optionA = "causes individuals to doubt their personal values over time",
            optionB = "requires more willpower than saying 'I can’t' in stressful situations",
            optionC = "shifts responsibility onto external rules rather than internal beliefs",
            optionD = "is perceived by others as an indication of stubbornness",
            optionE = "is more effective than saying “I can’t” in fostering self-control",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Parçada 'I don't' ifadesinin kişisel irade ve güçlenme duygusu aşılayarak öz denetimi geliştirmede 'I can't' demekten çok daha etkili olduğu ('vastly more successful in exercising self-control... more effective than saying I can't') vurgulanmıştır.",
            illustrationEmoji = "💪"
        ),
        Grade8TestQuestion(
            id = "yks_p_t36_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 36 (2025 YDT Paragraf IX)",
            promptText = READING_PROMPT,
            questionText = "[Willpower & Self-Talk]\n\n114. According to the passage, saying 'I can’t' hinders self-regulation because it ----. (2025-YDT)",
            optionA = "forces a person to publicly defend their lifestyle choices",
            optionB = "evokes a feeling of incapability and thus does not aid us in disciplining ourselves",
            optionC = "creates an unrealistic illusion of personal power",
            optionD = "makes the goal seem far too simple to be worth pursuing",
            optionE = "encourages reckless risk-taking behaviors",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'I can't' demenin bir yoksunluk ve dışsal sınırlama hissi yarattığı, bunun da yetersizlik hissini tetikleyerek kişinin öz denetim / disiplin sağlamasını engellediği ('triggers feelings of frustration and incapability... weakens personal resolve') anlatılmaktadır.",
            illustrationEmoji = "🚫"
        ),

        // Paragraf 3: Doğal Gıdalar vs İşlenmiş Gıdalar (2025-YDT Q115-117)
        Grade8TestQuestion(
            id = "yks_p_t36_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 36 (2025 YDT Paragraf IX)",
            promptText = READING_PROMPT,
            questionText = "In modern supermarket aisles, products labelled as '100% natural' command a substantial premium over processed alternatives. Consumers consistently equate naturalness with inherent healthiness, environmental virtue, and safety. However, food scientists point out that the perceived superiority of natural foods often relies on a psychological heuristic rather than scientific reality. In fact, many natural ingredients contain naturally occurring toxins, allergens, and pathogenic microbes that require careful processing to be consumed safely. Conversely, modern food processing and biotechnology allow for precise pasteurization, sterile packaging, and elimination of dangerous compounds, making processed foods significantly cleaner and less hazardous from a microbiological standpoint. While highly processed diets high in added sugars and saturated fats pose legitimate metabolic risks, assuming that an item is healthier simply because it comes untouched from nature is a misconception that marketers frequently exploit.\n\n115. According to the passage, consumers tend to believe that natural foods ----. (2025-YDT)",
            optionA = "are produced exclusively through modern biotechnology",
            optionB = "are healthier than processed foods due to their supposed purity",
            optionC = "contain far more preservatives than canned alternatives",
            optionD = "should always be subjected to laboratory testing before purchase",
            optionE = "are artificially sweetened to improve their taste",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada tüketicilerin doğallığı otomatik olarak saflık ve sağlıkla bir tuttuğu ('Consumers consistently equate naturalness with inherent healthiness, environmental virtue, and safety... due to their supposed purity') açıkça belirtilmiştir.",
            illustrationEmoji = "🥗"
        ),
        Grade8TestQuestion(
            id = "yks_p_t36_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 36 (2025 YDT Paragraf IX)",
            promptText = READING_PROMPT,
            questionText = "[Natural vs Processed Foods]\n\n116. It is stated in the passage that processed foods ----. (2025-YDT)",
            optionA = "are always nutritionally superior to raw fruits and vegetables",
            optionB = "inevitably lead to severe nutritional deficiencies in the long run",
            optionC = "can actually be safer than natural foods in terms of cleanliness and toxicity thanks to biotechnology",
            optionD = "contain higher amounts of dangerous microbes than unpasteurized milk",
            optionE = "cannot be regulated effectively by food safety standards",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada modern gıda işleme ve biyoteknoloji sayesinde işlenmiş gıdaların zararlı bileşiklerden ve patojenik mikroplardan arındırılarak temizlik ve toksisite açısından doğal gıdalardan daha güvenli olabileceği ('modern food processing and biotechnology allow for precise pasteurization... making processed foods significantly cleaner and less hazardous') vurgulanmıştır.",
            illustrationEmoji = "🥫"
        ),
        Grade8TestQuestion(
            id = "yks_p_t36_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 36 (2025 YDT Paragraf IX)",
            promptText = READING_PROMPT,
            questionText = "[Natural vs Processed Foods]\n\n117. Which of the following best summarizes the main idea of the passage? (2025-YDT)",
            optionA = "Biotechnology in agriculture has completely eradicated foodborne illnesses worldwide",
            optionB = "All processed foods are harmful and should be eliminated from a balanced diet",
            optionC = "Supermarkets deliberately hide the origins of natural ingredients from shoppers",
            optionD = "Natural farming techniques are unable to feed the growing world population",
            optionE = "Consumers tend to believe natural foods are superior to processed foods, which may not be entirely valid.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Parçanın bütününde tüketicilerin doğal gıdaların işlenmiş gıdalardan her açıdan daha üstün olduğuna inandıkları, ancak bilimsel gerçeklik açısından bu algının tamamen geçerli olmayabileceği ('perceived superiority of natural foods often relies on a psychological heuristic rather than scientific reality... may not be entirely valid') anlatılmaktadır.",
            illustrationEmoji = "🍎"
        ),

        // Paragraf 4: Japon Karate Ustası Yamaguchi Gôgen & Peter Urban (2025-YDT Q118-119)
        Grade8TestQuestion(
            id = "yks_p_t36_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 36 (2025 YDT Paragraf IX)",
            promptText = READING_PROMPT,
            questionText = "Japanese karate master Yamaguchi Gôgen is regarded as an excellent folk hero of the martial arts, particularly within the karate community and especially among students of his own Gôjû-ryû system. Peter Urban, a leading US Gôjû master, has compiled many of the orally circulated tales of Yamaguchi. The most striking of these narratives is the tale about Yamaguchi's captivity in a Chinese prison camp in Manchuria. In his compilation, the Gôjû master Urban foregrounds the tale describing the failure of the captors' attempts to beat Yamaguchi via conventional means. According to the legend recounted by Urban, the frustrated prison guards eventually threw Yamaguchi into a cage with a starved, ferocious tiger, expecting the predator to tear him apart. Instead, within twenty seconds, Yamaguchi reportedly kicked the beast in the nose, delivering a series of decisive strikes that neutralized the tiger and left his captors in utter shock. While modern martial arts historians view these dramatic accounts as hyperbole and mythmaking designed to glorify master Yamaguchi, such tales played a pivotal role in establishing his larger-than-life reputation and the worldwide fame of Gôjû-ryû.\n\n118. It is clearly stated in the passage that in his compilation, Peter Urban ----. (2025-YDT)",
            optionA = "dismisses all oral tales about Yamaguchi as completely fabricated lies",
            optionB = "places special emphasis on the tale about Yamaguchi’s captivity to highlight his extraordinary abilities",
            optionC = "criticises Japanese martial artists for exaggerating their accomplishments",
            optionD = "focuses primarily on Yamaguchi’s philosophical teachings rather than physical feats",
            optionE = "reveals that Yamaguchi was never actually captured during World War II",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'Peter Urban foregrounds the tale describing the failure of the captors' attempts... places special emphasis on the tale about Yamaguchi's captivity to highlight his extraordinary abilities' açıkça belirtilmiştir. Urban, Yamaguchi'nin esaret altındaki olağanüstü yeteneklerini ve kaplan anlatısını ön plana çıkarmıştır.",
            illustrationEmoji = "🥋"
        ),
        Grade8TestQuestion(
            id = "yks_p_t36_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 36 (2025 YDT Paragraf IX)",
            promptText = READING_PROMPT,
            questionText = "[Yamaguchi Gôgen & Martial Arts Lore]\n\n119. According to the passage, the prison guards placed Yamaguchi in a cage with a starved tiger because ----. (2025-YDT)",
            optionA = "they wanted to test their own ability to train wild predators",
            optionB = "they were instructed by military officials to observe animal behavior",
            optionC = "conventional methods of breaking or defeating him had completely failed",
            optionD = "Yamaguchi had requested a private duel with the tiger as part of his training",
            optionE = "the prison camp lacked adequate solitary confinement cells",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada muhafızların Yamaguchi'yi normal / geleneksel yöntemlerle alt edemediği ('failure of the captors' attempts to beat Yamaguchi via conventional means', 'frustrated prison guards') için onu aç bir kaplanın kafesine attıkları belirtilmiştir.",
            illustrationEmoji = "🐅"
        )
    )
}
