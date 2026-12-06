package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * Theme 2 Extra Tests Part 1 contains Tests 3 to 7 (10 questions each, 50 questions total):
 * Test 3: Cloze Test - Renewable Energy & Microplastics (Q1-10)
 * Test 4: Cloze Test - Great Barrier Reef & Amazon Rainforest (Q11-20)
 * Test 5: Sentence Completion & Reading Comprehension (Q21-30)
 * Test 6: Reading Comprehension & Dialogue (Q31-40) [to be populated]
 * Test 7: Restatement & Cloze/Paragraph (Q41-50) [to be populated]
 */
object Theme2ExtraTestsPart1 {

    private const val RENEWABLE_ENERGY_PASSAGE = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Renewable energy sources, such as solar and wind power, (1)---- a sustainable alternative to fossil fuels. These sources use natural methods to generate electricity (2)---- producing harmful greenhouse gases. Renewable energy is also getting easier to access (3)---- governments are developing policies to encourage people to use it. Moreover, it has caused the growth of a new sector called ‘green jobs’ and created (4)---- job opportunities. Renewable energy technologies contribute to green industry and economic growth while they (5)---- the consumption of traditional energy sources."""

    private const val MICROPLASTICS_PASSAGE = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Microplastics are tiny pieces of plastic and are found everywhere, even a short distance (6)---- the summit of Mount Everest. Scientists (7)---- that these microplastics are also inside our bodies, including the lungs, blood, and even brains. They can enter the body in two ways. The first is by swallowing because they are present in food and water. (8)---- way is through the air that we breathe both indoors and outdoors. Sometimes, plastic bits are (9)---- added to personal care products to improve their effects. (10)---- microplastics’ possible harm to our health is not yet clear, scientists are working hard to discover their effects."""

    private const val BARRIER_REEF_PASSAGE = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The Great Barrier Reef, off the coast of Australia, is the world’s largest coral reef system. It (11)---- thousands of marine species, including fish, turtles, and corals. (12)----, it faces threats such as rising sea temperatures, which cause coral bleaching. Pollution and overfishing also (13)---- its fragile ecosystem. Environmental organisations are actively working to protect this natural wonder (14)---- it continues to provide a home for diverse marine life. Conservationists believe that global efforts are essential to (15)---- the reef for future generations."""

    private const val AMAZON_PASSAGE = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The Amazon Rainforest is often referred to as the "lungs of the Earth" because it produces a significant amount of the world’s oxygen. It is home to (16)---- a million species of plants and animals, many of which cannot be found anywhere else. Unfortunately, deforestation (17)---- by logging, agriculture, and urban expansion threatens this vital ecosystem. When large areas of the forest are cleared, it not only destroys habitats (18)---- also accelerates climate change by releasing stored carbon into the atmosphere. Many indigenous communities, who (19)---- the forest for centuries, are fighting to preserve their ancestral land. Protecting the Amazon is not just a regional responsibility; it is a global imperative that requires cooperation (20)---- nations."""

    private const val GREEN_TECH_PASSAGE = """27. - 30. soruları aşağıdaki parçaya göre cevaplayınız.

Green technology, often referred to as clean technology, includes environmentally friendly innovations designed to protect the environment and conserve natural resources. The aim of green technology is to reduce human impact on nature while supporting sustainable economic development. In recent years, public interest in green technology has grown significantly because of increasing awareness about environmental problems. Governments and businesses are investing in these technologies to minimize waste, lower carbon emissions, and enhance energy efficiency. For example, advances in solar and wind power, along with energy-efficient appliances, can cause massive reductions in carbon emissions."""

    val test3Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "11_th2_t3_q1",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = RENEWABLE_ENERGY_PASSAGE,
            questionText = "1. Parçada (1) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "was offering",
            optionB = "offered",
            optionC = "had offered",
            optionD = "offer",
            optionE = "will offer",
            correctOption = "D",
            explanation = "1. D) offer -> Genel geçer bir durum ve genel bir doğrudan bahsedildiği için Present Simple (offer) kullanılır.",
            illustrationEmoji = "🌱"
        ),
        Grade8TestQuestion(
            id = "11_th2_t3_q2",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = RENEWABLE_ENERGY_PASSAGE,
            questionText = "2. Parçada (2) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "below",
            optionB = "without",
            optionC = "besides",
            optionD = "across",
            optionE = "about",
            correctOption = "B",
            explanation = "2. B) without -> Zararlı sera gazları üretmeksizin elektrik üretirler anlamında 'without producing' uygundur.",
            illustrationEmoji = "⚡"
        ),
        Grade8TestQuestion(
            id = "11_th2_t3_q3",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = RENEWABLE_ENERGY_PASSAGE,
            questionText = "3. Parçada (3) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "since",
            optionB = "when",
            optionC = "unless",
            optionD = "while",
            optionE = "before",
            correctOption = "A",
            explanation = "3. A) since -> Hükümetler politikalar geliştirdiği için (-den dolayı/çünkü) anlamında neden bildiren 'since' kullanılır.",
            illustrationEmoji = "📜"
        ),
        Grade8TestQuestion(
            id = "11_th2_t3_q4",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = RENEWABLE_ENERGY_PASSAGE,
            questionText = "4. Parçada (4) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "a couple of",
            optionB = "a large amount of",
            optionC = "a number of",
            optionD = "a great deal of",
            optionE = "a majority of",
            correctOption = "C",
            explanation = "4. C) a number of -> 'job opportunities' sayılabilen çoğul isim olduğu için 'a number of' (birçok/birtakım) ile nitelenir.",
            illustrationEmoji = "💼"
        ),
        Grade8TestQuestion(
            id = "11_th2_t3_q5",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = RENEWABLE_ENERGY_PASSAGE,
            questionText = "5. Parçada (5) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "take away",
            optionB = "stem from",
            optionC = "put out",
            optionD = "amount to",
            optionE = "scale down",
            correctOption = "E",
            explanation = "5. E) scale down -> Geleneksel enerji tüketimini azaltırken (scale down = azaltmak/küçültmek) ifadesi uygundur.",
            illustrationEmoji = "📉"
        ),
        Grade8TestQuestion(
            id = "11_th2_t3_q6",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = MICROPLASTICS_PASSAGE,
            questionText = "6. Parçada (6) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "from",
            optionB = "with",
            optionC = "towards",
            optionD = "along",
            optionE = "among",
            correctOption = "A",
            explanation = "6. A) from -> 'a short distance from the summit' (zirvesinden kısa bir mesafe uzaklıkta) doğru edattır.",
            illustrationEmoji = "🏔️"
        ),
        Grade8TestQuestion(
            id = "11_th2_t3_q7",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = MICROPLASTICS_PASSAGE,
            questionText = "7. Parçada (7) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "are discovered",
            optionB = "had discovered",
            optionC = "were discovering",
            optionD = "will have discovered",
            optionE = "have discovered",
            correctOption = "E",
            explanation = "7. E) have discovered -> Bilim insanlarının günümüze kadar buldukları bulguyu aktarmak için Present Perfect Tense kullanılır.",
            illustrationEmoji = "🔬"
        ),
        Grade8TestQuestion(
            id = "11_th2_t3_q8",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = MICROPLASTICS_PASSAGE,
            questionText = "8. Parçada (8) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "The other",
            optionB = "Other",
            optionC = "Another",
            optionD = "Each other",
            optionE = "Others",
            correctOption = "A",
            explanation = "8. A) The other -> Öncesinde 'They can enter the body in two ways. The first is...' denildiği için iki yoldan ikincisi 'The other way' olarak ifade edilir.",
            illustrationEmoji = "🌬️"
        ),
        Grade8TestQuestion(
            id = "11_th2_t3_q9",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = MICROPLASTICS_PASSAGE,
            questionText = "9. Parçada (9) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "purposely",
            optionB = "reluctantly",
            optionC = "hastily",
            optionD = "faintly",
            optionE = "suspiciously",
            correctOption = "A",
            explanation = "9. A) purposely -> Etkilerini artırmak için kişisel bakım ürünlerine bilerek/kasten (purposely) eklenirler.",
            illustrationEmoji = "🧴"
        ),
        Grade8TestQuestion(
            id = "11_th2_t3_q10",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = MICROPLASTICS_PASSAGE,
            questionText = "10. Parçada (10) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "As if",
            optionB = "Although",
            optionC = "In case",
            optionD = "Just as",
            optionE = "Because",
            correctOption = "B",
            explanation = "10. B) Although -> 'Sağlığımıza olası zararları henüz net olmamasına rağmen (Although), bilim insanları yoğun şekilde çalışıyorlar.' zıtlık bağlacı gerektirir.",
            illustrationEmoji = "🧪"
        )
    )

    val test4Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "11_th2_t4_q11",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = BARRIER_REEF_PASSAGE,
            questionText = "11. Parçada (11) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "will have supported",
            optionB = "had supported",
            optionC = "supports",
            optionD = "was supporting",
            optionE = "would support",
            correctOption = "C",
            explanation = "11. C) supports -> Mercan resifinin binlerce deniz türünü barındırması/desteklemesi genel gerçektir (Present Simple).",
            illustrationEmoji = "🐠"
        ),
        Grade8TestQuestion(
            id = "11_th2_t4_q12",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = BARRIER_REEF_PASSAGE,
            questionText = "12. Parçada (12) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "However",
            optionB = "Therefore",
            optionC = "Moreover",
            optionD = "For example",
            optionE = "In fact",
            correctOption = "A",
            explanation = "12. A) However -> Resifin zenginliğini anlattıktan sonra karşı karşıya olduğu tehditlere geçerken zıtlık geçişi 'However' (Ancak) uygundur.",
            illustrationEmoji = "⚠️"
        ),
        Grade8TestQuestion(
            id = "11_th2_t4_q13",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = BARRIER_REEF_PASSAGE,
            questionText = "13. Parçada (13) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "threaten",
            optionB = "enrich",
            optionC = "strengthen",
            optionD = "clean",
            optionE = "remedy",
            correctOption = "A",
            explanation = "13. A) threaten -> Kirlilik ve aşırı avlanma hassas ekosistemi tehdit eder (threaten).",
            illustrationEmoji = "🌊"
        ),
        Grade8TestQuestion(
            id = "11_th2_t4_q14",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = BARRIER_REEF_PASSAGE,
            questionText = "14. Parçada (14) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "so that",
            optionB = "despite",
            optionC = "as if",
            optionD = "unless",
            optionE = "in case",
            correctOption = "A",
            explanation = "14. A) so that -> Çeşitli deniz yaşamına yuva sağlamaya devam edebilsin diye (amaç bildiren 'so that') korunmaktadır.",
            illustrationEmoji = "🛡️"
        ),
        Grade8TestQuestion(
            id = "11_th2_t4_q15",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = BARRIER_REEF_PASSAGE,
            questionText = "15. Parçada (15) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "preserve",
            optionB = "destroy",
            optionC = "abandon",
            optionD = "exploit",
            optionE = "ignore",
            correctOption = "A",
            explanation = "15. A) preserve -> Gelecek nesiller için resifi korumak/muhafaza etmek (preserve) esastır.",
            illustrationEmoji = "🌏"
        ),
        Grade8TestQuestion(
            id = "11_th2_t4_q16",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = AMAZON_PASSAGE,
            questionText = "16. Parçada (16) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "over",
            optionB = "under",
            optionC = "between",
            optionD = "among",
            optionE = "below",
            correctOption = "A",
            explanation = "16. A) over -> Bir milyondan fazla türe ev sahipliği yapar anlamında 'over a million species' uygundur.",
            illustrationEmoji = "🦜"
        ),
        Grade8TestQuestion(
            id = "11_th2_t4_q17",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = AMAZON_PASSAGE,
            questionText = "17. Parçada (17) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "caused",
            optionB = "causing",
            optionC = "is caused",
            optionD = "was caused",
            optionE = "to cause",
            correctOption = "A",
            explanation = "17. A) caused -> 'deforestation (which is) caused by...' kısaltması olarak 'caused' (neden olunan) kullanılır.",
            illustrationEmoji = "🌲"
        ),
        Grade8TestQuestion(
            id = "11_th2_t4_q18",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = AMAZON_PASSAGE,
            questionText = "18. Parçada (18) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "but",
            optionB = "and",
            optionC = "or",
            optionD = "nor",
            optionE = "so",
            correctOption = "A",
            explanation = "18. A) but -> 'not only... but also...' kalıbı gereği 'not only destroys habitats but also accelerates...' doğru kullanımdır.",
            illustrationEmoji = "🔥"
        ),
        Grade8TestQuestion(
            id = "11_th2_t4_q19",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = AMAZON_PASSAGE,
            questionText = "19. Parçada (19) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "have inhabited",
            optionB = "inhabit",
            optionC = "will inhabit",
            optionD = "had inhabited",
            optionE = "are inhabiting",
            correctOption = "A",
            explanation = "19. A) have inhabited -> 'for centuries' (yüzyıllardır) zaman ifadesi nedeniyle Present Perfect Tense kullanılır.",
            illustrationEmoji = "🛖"
        ),
        Grade8TestQuestion(
            id = "11_th2_t4_q20",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = AMAZON_PASSAGE,
            questionText = "20. Parçada (20) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "between",
            optionB = "among",
            optionC = "across",
            optionD = "through",
            optionE = "against",
            correctOption = "B",
            explanation = "20. B) among -> İkiden fazla ulus arasında iş birliği kastedildiğinde 'cooperation among nations' uygundur.",
            illustrationEmoji = "🤝"
        )
    )

    val test5Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "11_th2_t5_q21",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = "",
            questionText = "21. ----, the Arctic sea ice has been shrinking at an alarming rate over recent decades.",
            optionA = "Because of rising global temperatures",
            optionB = "Although colder winters have prevailed",
            optionC = "In order to safeguard polar wildlife",
            optionD = "Despite the continuous accumulation of snow",
            optionE = "Since sea levels have remained entirely constant",
            correctOption = "A",
            explanation = "21. A) Because of rising global temperatures -> Küresel sıcaklık artışları nedeniyle kutup buzulunun rekor hızla erimesi neden-sonuç olarak uyumludur.",
            illustrationEmoji = "❄️"
        ),
        Grade8TestQuestion(
            id = "11_th2_t5_q22",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = "",
            questionText = "22. Unless immediate global actions are taken to curtail greenhouse gas emissions, ----.",
            optionA = "renewable energy could soon become entirely redundant",
            optionB = "catastrophic climate events will become far more frequent and severe",
            optionC = "polar ecosystems would have fully recovered without intervention",
            optionD = "fossil fuel reserves will naturally replenish within a few years",
            optionE = "international environmental agreements can be terminated without penalty",
            correctOption = "B",
            explanation = "22. B) catastrophic climate events will become far more frequent and severe -> 'Unless immediate actions are taken...' şartına uygun gelecek zaman uyarısıdır.",
            illustrationEmoji = "🌪️"
        ),
        Grade8TestQuestion(
            id = "11_th2_t5_q23",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = "",
            questionText = "23. While single-use plastics are extremely convenient for consumers, ----.",
            optionA = "they degrade completely into harmless soil nutrients within a few days",
            optionB = "most manufacturers have completely replaced them with expensive metals",
            optionC = "their persistent residues cause long-term environmental degradation",
            optionD = "governments provide unlimited subsidies to plastic packaging companies",
            optionE = "ocean species readily thrive and reproduce by consuming them",
            correctOption = "C",
            explanation = "23. C) their persistent residues cause long-term environmental degradation -> 'While' ile kurulan tezatlık: Tüketiciye pratik gelse de kalıntıları çevreye uzun süreli zarar verir.",
            illustrationEmoji = "🥤"
        ),
        Grade8TestQuestion(
            id = "11_th2_t5_q24",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = "",
            questionText = "24. Although many nations have enacted stricter environmental legislation, ----.",
            optionA = "illegal logging and poaching still persist in protected reserves",
            optionB = "industrial pollution has completely ceased all over the globe",
            optionC = "all endangered species have grown to healthy population levels",
            optionD = "clean water is now equally and abundantly accessible to all citizens",
            optionE = "fossil fuels are no longer utilized by any major manufacturer",
            correctOption = "A",
            explanation = "24. A) illegal logging and poaching still persist in protected reserves -> 'Although' (rağmen) tezatlığı: Yasalar sıkılaştırılmasına rağmen yasadışı orman kesimi ve kaçak avlanma sürmektedir.",
            illustrationEmoji = "🪓"
        ),
        Grade8TestQuestion(
            id = "11_th2_t5_q25",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = "",
            questionText = "25. Many coastal communities are investing heavily in flood defences ----.",
            optionA = "so that sea levels naturally begin to decline over the next decade",
            optionB = "in order to protect their infrastructure from rising sea levels and storm surges",
            optionC = "even though flooding had never posed any serious threat in history",
            optionD = "unless local authorities refuse to allocate adequate municipal funds",
            optionE = "as if unpredictable weather patterns had completely disappeared",
            correctOption = "B",
            explanation = "25. B) in order to protect their infrastructure from rising sea levels and storm surges -> Sel savunmalarına yatırım yapmanın amacı 'korumak amacıyla' (in order to protect) ifadesidir.",
            illustrationEmoji = "🌊"
        ),
        Grade8TestQuestion(
            id = "11_th2_t5_q26",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = "",
            questionText = "26. ----, organic farming practices improve soil biodiversity and eliminate chemical runoff into water systems.",
            optionA = "Because farmers heavily rely on synthetic pesticides and artificial fertilizers",
            optionB = "Although it typically requires more labour and specialized natural methods",
            optionC = "Since consumers generally dislike buying naturally cultivated organic vegetables",
            optionD = "In spite of eliminating all toxic weed killers from agricultural land",
            optionE = "When agricultural machinery is completely barred from modern farmland",
            correctOption = "B",
            explanation = "26. B) Although it typically requires more labour and specialized natural methods -> Daha çok emek gerektirmesine rağmen organik tarım toprağı ve suyu korur.",
            illustrationEmoji = "🌾"
        ),
        Grade8TestQuestion(
            id = "11_th2_t5_q27",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = GREEN_TECH_PASSAGE,
            questionText = "27. According to the passage, the primary goal of green technology is to ----.",
            optionA = "replace all traditional industries with digital alternatives",
            optionB = "minimize human damage to the environment while aiding sustainable growth",
            optionC = "eliminate the necessity for corporate investment in energy efficiency",
            optionD = "discourage the public from consuming renewable energy resources",
            optionE = "accelerate the consumption of conventional non-renewable fuels",
            correctOption = "B",
            explanation = "27. B) minimize human damage to the environment while aiding sustainable growth -> Parçada 'reduce human impact on nature while supporting sustainable economic development' denilmiştir.",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "11_th2_t5_q28",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = GREEN_TECH_PASSAGE,
            questionText = "28. Which of the following is given as an example of green technology?",
            optionA = "Expanding coal-fired power stations",
            optionB = "Subsidizing single-use plastic containers",
            optionC = "Innovations in solar and wind power along with energy-saving appliances",
            optionD = "Developing heavier vehicles that consume more petroleum",
            optionE = "Encouraging higher landfill disposal rates in cities",
            correctOption = "C",
            explanation = "28. C) Innovations in solar and wind power along with energy-saving appliances -> Parçanın son cümlesinde 'advances in solar and wind power, along with energy-efficient appliances' örneği verilmiştir.",
            illustrationEmoji = "☀️"
        ),
        Grade8TestQuestion(
            id = "11_th2_t5_q29",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = GREEN_TECH_PASSAGE,
            questionText = "29. It can be inferred from the passage that in the past, ----.",
            optionA = "people may not have been as conscious of environmental issues as they are today",
            optionB = "governments were far more invested in clean energy alternatives",
            optionC = "clean technology was already widespread and universally adopted",
            optionD = "green tech innovations had already eliminated carbon emissions globally",
            optionE = "businesses refused to utilize conventional energy sources altogether",
            correctOption = "A",
            explanation = "29. A) people may not have been as conscious of environmental issues as they are today -> 'In recent years, public interest in green technology has grown significantly because of increasing awareness...' ifadesi geçmişte bilincin günümüzdeki kadar yüksek olmadığını gösterir.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "11_th2_t5_q30",
            unitTitle = "Theme 2: Nature and Environment",
            promptText = GREEN_TECH_PASSAGE,
            questionText = "30. The author mentions solar and wind power in order to emphasize that green tech ----.",
            optionA = "is excessively difficult and costly to integrate into daily life",
            optionB = "has had little measurable effect on environmental pollution",
            optionC = "does not promise a sustainable future for people",
            optionD = "could lead to significant drops in carbon emissions",
            optionE = "focuses on only wind and solar power as sources",
            correctOption = "D",
            explanation = "30. D) could lead to significant drops in carbon emissions -> Metinde 'can cause massive reductions in carbon emissions' ifadesini vurgulamak için verilmiştir.",
            illustrationEmoji = "💨"
        )
    )

    val test6Questions: List<Grade8TestQuestion> = emptyList()
    val test7Questions: List<Grade8TestQuestion> = emptyList()
}
