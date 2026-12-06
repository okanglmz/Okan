package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch6 contains Batch 6 of official YKS/YDT past exam questions (Questions 151 to 180)
 * formatted into 3 tests of exactly 10 questions each:
 * - Test 16: Questions 151 - 160 (2021 YDT Cloze: Brooklyn Bridge + 2022 YDT Cloze: Amelia Earhart)
 * - Test 17: Questions 161 - 170 (2023 YDT Cloze: Energy & Fossil Fuels + 2024 YDT Cloze: Great White Butterfly)
 * - Test 18: Questions 171 - 180 (2025 YDT Cloze: Brain's Semantic System + 2026 YDT Cloze: Perception of Colours)
 */
object YksPastExamsBatch6 {

    private const val CLOZE_PROMPT = "Aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz."

    val test16Questions: List<Grade8TestQuestion> = listOf(
        // Passage 1: The Brooklyn Bridge (2021-YDT)
        Grade8TestQuestion(
            id = "yks_p_t16_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 16 (2021 YDT Cloze: Brooklyn Bridge)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Brooklyn Bridge]\nIn 1869, work on the construction of the Brooklyn Bridge began. The project was plagued (16)---- problems, though, and it would take 14 years to complete.\n\n16. Soru için uygun düşen edatı bulunuz: (2021-YDT)",
            optionA = "on",
            optionB = "with",
            optionC = "about",
            optionD = "in",
            optionE = "of",
            correctOption = "B",
            explanation = "\"plagued with problems\" (sorunlarla boğuşan / sorunlarla dolu olan), sıkıntılı süreçleri ifade eden standart edattır.",
            illustrationEmoji = "🌉"
        ),
        Grade8TestQuestion(
            id = "yks_p_t16_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 16 (2021 YDT Cloze: Brooklyn Bridge)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Brooklyn Bridge]\nThe driving force behind the project, John Roebling died, and then his son Washington (17)----. He had a good reputation in the construction industry like his father.\n\n17. Soru için uygun düşen phrasal verb'ü bulunuz: (2021-YDT)",
            optionA = "worked out",
            optionB = "put off",
            optionC = "got away",
            optionD = "took over",
            optionE = "fell apart",
            correctOption = "D",
            explanation = "\"took over\" (devraldı), babasının ölümünün ardından projeyi ve görevi devraldığını anlatır.",
            illustrationEmoji = "🏗️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t16_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 16 (2021 YDT Cloze: Brooklyn Bridge)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Brooklyn Bridge]\nHe had a good reputation in the construction industry like his father. (18)----, he developed a crippling illness.\n\n18. Soru için uygun düşen geçiş bağlacını bulunuz: (2021-YDT)",
            optionA = "In addition",
            optionB = "On the contrary",
            optionC = "Instead",
            optionD = "Therefore",
            optionE = "However",
            correctOption = "E",
            explanation = "\"However\" (ancak, yine de), babası gibi iyi bir şöhrete sahip olmasına karşılık felç edici bir hastalığa yakalanma zıtlığını bağlar.",
            illustrationEmoji = "🩺"
        ),
        Grade8TestQuestion(
            id = "yks_p_t16_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 16 (2021 YDT Cloze: Brooklyn Bridge)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Brooklyn Bridge]\nBedridden but determined (19)----, he used a telescope to keep watch over the construction of the bridge, which was finished in 1883.\n\n19. Soru için uygun düşen fiil yapısını bulunuz: (2021-YDT)",
            optionA = "to have proceeded",
            optionB = "proceeding",
            optionC = "to proceed",
            optionD = "to be proceeded",
            optionE = "being proceeded",
            correctOption = "C",
            explanation = "\"determined to proceed\" (devam etmeye kararlı), kararlılık bildiren sıfattan sonra mastar (\"to proceed\") gerektirir.",
            illustrationEmoji = "🔭"
        ),
        Grade8TestQuestion(
            id = "yks_p_t16_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 16 (2021 YDT Cloze: Brooklyn Bridge)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Brooklyn Bridge]\n(20)---- the efforts of Roebling’s son, today the Brooklyn Bridge ranks as one of the greatest engineering feats of the 19th century as one of New York’s most popular landmarks.\n\n20. Soru için uygun düşen ifadeyi bulunuz: (2021-YDT)",
            optionA = "In spite of",
            optionB = "In comparison with",
            optionC = "Thanks to",
            optionD = "As well as",
            optionE = "Rather than",
            correctOption = "C",
            explanation = "\"Thanks to the efforts...\" (Roebling'in oğlunun çabaları sayesinde), köprünün tamamlanmasını sağlayan olumlu gerekçeyi ifade eder.",
            illustrationEmoji = "🗽"
        ),

        // Passage 2: Amelia Earhart (2022-YDT)
        Grade8TestQuestion(
            id = "yks_p_t16_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 16 (2022 YDT Cloze: Amelia Earhart)",
            promptText = CLOZE_PROMPT,
            questionText = "[Amelia Earhart]\nWhile working as a military nurse in Canada during World War I, she learned to fly (21)---- her parents’ wishes as it was uncommon for women to show interest in flight.\n\n21. Soru için uygun düşen edat öbeğini bulunuz: (2022-YDT)",
            optionA = "contrary to",
            optionB = "on behalf of",
            optionC = "except for",
            optionD = "as well as",
            optionE = "in terms of",
            correctOption = "A",
            explanation = "\"contrary to her parents' wishes\" (ailesinin isteklerinin aksine / hilafına), uçmayı öğrenme eylemini zıtlıkla bağlar.",
            illustrationEmoji = "✈️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t16_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 16 (2022 YDT Cloze: Amelia Earhart)",
            promptText = CLOZE_PROMPT,
            questionText = "[Amelia Earhart]\nIn 1928, Earhart became the first woman to fly across the Atlantic, (22)---- she was only a passenger in the plane.\n\n22. Soru için uygun düşen bağlacı bulunuz: (2022-YDT)",
            optionA = "after",
            optionB = "until",
            optionC = "unless",
            optionD = "although",
            optionE = "thus",
            correctOption = "D",
            explanation = "\"although\" (-e rağmen), uçakta yalnızca bir yolcu olmasına karşın ilk uçan kadın unvanını alması arasındaki zıtlığı belirtir.",
            illustrationEmoji = "🌊"
        ),
        Grade8TestQuestion(
            id = "yks_p_t16_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 16 (2022 YDT Cloze: Amelia Earhart)",
            promptText = CLOZE_PROMPT,
            questionText = "[Amelia Earhart]\nShe set out in 1937 to fly (23)---- the world.\n\n23. Soru için uygun düşen edatı bulunuz: (2022-YDT)",
            optionA = "in",
            optionB = "through",
            optionC = "around",
            optionD = "on",
            optionE = "along",
            correctOption = "C",
            explanation = "\"fly around the world\" (dünyanın çevresinde uçmak / dünya turuna çıkmak) doğru coğrafi edat kalıbıdır.",
            illustrationEmoji = "🌍"
        ),
        Grade8TestQuestion(
            id = "yks_p_t16_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 16 (2022 YDT Cloze: Amelia Earhart)",
            promptText = CLOZE_PROMPT,
            questionText = "[Amelia Earhart]\nAfter completing more than two-thirds of the distance, Amelia Earhart’s plane (24)---- in the central Pacific near the International Date Line.\n\n24. Soru için uygun düşen fiili bulunuz: (2022-YDT)",
            optionA = "accompanied",
            optionB = "nominated",
            optionC = "preserved",
            optionD = "boarded",
            optionE = "vanished",
            correctOption = "E",
            explanation = "\"vanished\" (gözden kayboldu / sırra kadem bastı), uçağın Pasifik üzerinde iz bırakmadan kayboluşunu ifade eder.",
            illustrationEmoji = "🧭"
        ),
        Grade8TestQuestion(
            id = "yks_p_t16_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 16 (2022 YDT Cloze: Amelia Earhart)",
            promptText = CLOZE_PROMPT,
            questionText = "[Amelia Earhart]\nWhile the mystery of her fate (25)---- much speculation about the events surrounding it, the facts remain largely unknown.\n\n25. Soru için uygun düşen zaman yapısını bulunuz: (2022-YDT)",
            optionA = "used to raise",
            optionB = "has raised",
            optionC = "would have raised",
            optionD = "was raising",
            optionE = "had raised",
            correctOption = "B",
            explanation = "Akıbetinin gizeminin günümüze kadar pek çok spekülasyona yol açmış olması nedeniyle Present Perfect (\"has raised\") kullanılır.",
            illustrationEmoji = "❓"
        )
    )

    val test17Questions: List<Grade8TestQuestion> = listOf(
        // Passage 3: Energy Sources & Fossil Fuels (2023-YDT)
        Grade8TestQuestion(
            id = "yks_p_t17_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 17 (2023 YDT Cloze: Energy Sources)",
            promptText = CLOZE_PROMPT,
            questionText = "[Energy Sources & Fossil Fuels]\nToday, we meet most of our energy needs by burning fossil fuels (26)---- coal, oil and natural gas.\n\n26. Soru için uygun düşen örneklendirme edatını bulunuz: (2023-YDT)",
            optionA = "such as",
            optionB = "contrary to",
            optionC = "due to",
            optionD = "according to",
            optionE = "except for",
            correctOption = "A",
            explanation = "\"such as coal, oil and natural gas\" (kömür, petrol ve doğal gaz gibi), fosil yakıtları somut örneklerle listeler.",
            illustrationEmoji = "⛽"
        ),
        Grade8TestQuestion(
            id = "yks_p_t17_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 17 (2023 YDT Cloze: Energy Sources)",
            promptText = CLOZE_PROMPT,
            questionText = "[Energy Sources & Fossil Fuels]\n(27)----, one problem with fossil fuels is that when burned for energy, they release carbon dioxide and other gases.\n\n27. Soru için uygun düşen geçiş bağlacını bulunuz: (2023-YDT)",
            optionA = "In other words",
            optionB = "However",
            optionC = "Otherwise",
            optionD = "For example",
            optionE = "Accordingly",
            correctOption = "B",
            explanation = "\"However\" (ancak, yine de), enerji ihtiyacının karşılanması olgusuna karşın çevre kirliliği sorununu zıtlıkla sunar.",
            illustrationEmoji = "💨"
        ),
        Grade8TestQuestion(
            id = "yks_p_t17_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 17 (2023 YDT Cloze: Energy Sources)",
            promptText = CLOZE_PROMPT,
            questionText = "[Energy Sources & Fossil Fuels]\nNamely, extracting the fuels and processing them (28)---- their final forms require fossil fuels, and thus produce carbon dioxide.\n\n28. Soru için uygun düşen edatı bulunuz: (2023-YDT)",
            optionA = "upon",
            optionB = "towards",
            optionC = "off",
            optionD = "into",
            optionE = "against",
            correctOption = "D",
            explanation = "\"processing them into their final forms\" (onları nihai formlarına dönüştürmek/işlemek), dönüşüm bildiren \"into\" edatını alır.",
            illustrationEmoji = "🏭"
        ),
        Grade8TestQuestion(
            id = "yks_p_t17_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 17 (2023 YDT Cloze: Energy Sources)",
            promptText = CLOZE_PROMPT,
            questionText = "[Energy Sources & Fossil Fuels]\nTherefore, since the supply of fossil fuels is limited and will finish one day, civilisation will have to wait millions of years before any more (29)----.\n\n29. Soru için uygun düşen zaman yapısını bulunuz: (2023-YDT)",
            optionA = "had existed",
            optionB = "exist",
            optionC = "existed",
            optionD = "will be existing",
            optionE = "would have existed",
            correctOption = "B",
            explanation = "\"before\" zaman bağlacı yan cümleciğinde gelecek zaman anlamı için Simple Present (\"exist\") kullanılır.",
            illustrationEmoji = "⏳"
        ),
        Grade8TestQuestion(
            id = "yks_p_t17_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 17 (2023 YDT Cloze: Energy Sources)",
            promptText = CLOZE_PROMPT,
            questionText = "[Energy Sources & Fossil Fuels]\nThat is why people will have to (30)---- a diversity of fuel sources to produce energy in the future.\n\n30. Soru için uygun düşen phrasal verb'ü bulunuz: (2023-YDT)",
            optionA = "bring about",
            optionB = "rely on",
            optionC = "give away",
            optionD = "put out",
            optionE = "sell out",
            correctOption = "B",
            explanation = "\"rely on a diversity of fuel sources\" (çeşitli yakıt kaynaklarına dayanmak / bel bağlamak), gelecekteki alternatif enerji gereksinimini açıklar.",
            illustrationEmoji = "☀️"
        ),

        // Passage 4: The Great White Butterfly (2024-YDT)
        Grade8TestQuestion(
            id = "yks_p_t17_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 17 (2024 YDT Cloze: Great White Butterfly)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Great White Butterfly]\nNew Zealand has become the first country ever (31)---- this invasive butterfly species.\n\n31. Soru için uygun düşen kısaltma yapısını bulunuz: (2024-YDT)",
            optionA = "to be eliminated",
            optionB = "eliminating",
            optionC = "being eliminated",
            optionD = "to eliminate",
            optionE = "having eliminated",
            correctOption = "D",
            explanation = "\"the first country to eliminate...\" (ortadan kaldıran ilk ülke), sıra sayı sıfatlarından sonra to-infinitive kısaltması alır.",
            illustrationEmoji = "🦋"
        ),
        Grade8TestQuestion(
            id = "yks_p_t17_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 17 (2024 YDT Cloze: Great White Butterfly)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Great White Butterfly]\nAn elimination plan was quickly (32)---- by the government to protect agricultural crops from being destroyed by the invaders.\n\n32. Soru için uygun düşen fiili bulunuz: (2024-YDT)",
            optionA = "implied",
            optionB = "launched",
            optionC = "relieved",
            optionD = "altered",
            optionE = "interrupted",
            correctOption = "B",
            explanation = "\"launched\" (başlatıldı / hayata geçirildi), bir plan veya seferberliğin yürürlüğe konmasını ifade eder.",
            illustrationEmoji = "📋"
        ),
        Grade8TestQuestion(
            id = "yks_p_t17_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 17 (2024 YDT Cloze: Great White Butterfly)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Great White Butterfly]\nP. brassicae starts out as a caterpillar that mainly eats brassica crops such as cabbage, broccoli and Brussels sprouts; (33)----, it also targets New Zealand’s 79 native cress species...\n\n33. Soru için uygun düşen bağlacı bulunuz: (2024-YDT)",
            optionA = "briefly",
            optionB = "for instance",
            optionC = "in other words",
            optionD = "however",
            optionE = "as a result",
            correctOption = "D",
            explanation = "\"however\" (bununla birlikte / ancak), tarım ürünlerinin yanında yerli türleri de tehdit etmesi zıtlığını bağlar.",
            illustrationEmoji = "🥬"
        ),
        Grade8TestQuestion(
            id = "yks_p_t17_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 17 (2024 YDT Cloze: Great White Butterfly)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Great White Butterfly]\nNew Zealand’s Department of Conservation has reported that the caterpillar feeds (34)---- a wide range of host plants and will completely defoliate a plant...\n\n34. Soru için uygun düşen edatı bulunuz: (2024-YDT)",
            optionA = "towards",
            optionB = "about",
            optionC = "in",
            optionD = "at",
            optionE = "on",
            correctOption = "E",
            explanation = "\"feeds on a wide range of plants\" (geniş yelpazedeki bitkilerle beslenir), besin kaynağı bildiren \"feed on\" edat kalıbıdır.",
            illustrationEmoji = "🐛"
        ),
        Grade8TestQuestion(
            id = "yks_p_t17_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 17 (2024 YDT Cloze: Great White Butterfly)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Great White Butterfly]\nBetween 2010 and 2014, the department carried out 263,000 searches of 29,000 properties (35)---- wiping out the invasive butterfly.\n\n35. Soru için uygun düşen amaç yapısını bulunuz: (2024-YDT)",
            optionA = "despite",
            optionB = "similar to",
            optionC = "with the aim of",
            optionD = "instead of",
            optionE = "thanks to",
            correctOption = "C",
            explanation = "\"with the aim of wiping out...\" (yok etme amacıyla), aramaların amacını bildiren edat öbeğidir.",
            illustrationEmoji = "🔍"
        )
    )

    val test18Questions: List<Grade8TestQuestion> = listOf(
        // Passage 5: The Brain's Semantic System (2025-YDT)
        Grade8TestQuestion(
            id = "yks_p_t18_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 18 (2025 YDT Cloze: Brain's Semantic System)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Brain's Semantic System]\nIn our brains, we group words thematically; that is, they are categorised (36)---- their deeper meaning relating to a particular image, topic, or idea.\n\n36. Soru için uygun düşen edat öbeğini bulunuz: (2025-YDT)",
            optionA = "with the goal of",
            optionB = "in terms of",
            optionC = "as well as",
            optionD = "instead of",
            optionE = "in contrast with",
            correctOption = "B",
            explanation = "\"categorised in terms of their deeper meaning\" (derin anlamları bakımından/açısından kategorize edilirler) anlamındadır.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "yks_p_t18_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 18 (2025 YDT Cloze: Brain's Semantic System)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Brain's Semantic System]\nA team at the University of California has charted our brain’s ‘semantic system’, which relies on different categories (37)---- the relationships between words and their meanings.\n\n37. Soru için uygun düşen fiil yapısını bulunuz: (2025-YDT)",
            optionA = "to be governed",
            optionB = "governed",
            optionC = "having governed",
            optionD = "to govern",
            optionE = "being governed",
            correctOption = "D",
            explanation = "\"categories to govern the relationships\" (ilişkileri düzenlemek/yönetmek amacıyla kategoriler), amaç bildiren mastar (\"to govern\") gerektirir.",
            illustrationEmoji = "📊"
        ),
        Grade8TestQuestion(
            id = "yks_p_t18_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 18 (2025 YDT Cloze: Brain's Semantic System)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Brain's Semantic System]\nThe group could (38)---- 12 categories of words – concepts such as time, location, emotion, and attitude – that seemed to activate more than 100 brain regions in different ways.\n\n38. Soru için uygun düşen fiili bulunuz: (2025-YDT)",
            optionA = "diminish",
            optionB = "enforce",
            optionC = "resign",
            optionD = "accelerate",
            optionE = "identify",
            correctOption = "E",
            explanation = "\"identify\" (tespit etmek / belirlemek), 12 farklı kelime kategorisini beyin taramalarında tanımlamayı ifade eder.",
            illustrationEmoji = "🏷️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t18_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 18 (2025 YDT Cloze: Brain's Semantic System)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Brain's Semantic System]\nWith a map like this, the team claims that it could be possible to build a language decoder to infer what someone says (39)---- careful analysis of the fMRI scan of their brain in real time...\n\n39. Soru için uygun düşen edatı bulunuz: (2025-YDT)",
            optionA = "through",
            optionB = "over",
            optionC = "into",
            optionD = "against",
            optionE = "behind",
            correctOption = "A",
            explanation = "\"through careful analysis\" (dikkatli bir analiz aracılığıyla / vasıtasıyla), yöntemi ifade eden edattır.",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "yks_p_t18_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 18 (2025 YDT Cloze: Brain's Semantic System)",
            promptText = CLOZE_PROMPT,
            questionText = "[The Brain's Semantic System]\n(40)----, the researchers suggest that the brain map of words can help us read minds and unmask people’s intentions.\n\n40. Soru için uygun düşen geçiş bağlacını bulunuz: (2025-YDT)",
            optionA = "On the contrary",
            optionB = "Otherwise",
            optionC = "Therefore",
            optionD = "Instead",
            optionE = "However",
            correctOption = "C",
            explanation = "\"Therefore\" (bu nedenle / dolayısıyla), önceki dil çözümleme bulgusunun bir sonucu olarak zihin okumaya yardımcı olacağını bağlar.",
            illustrationEmoji = "🔮"
        ),

        // Passage 6: Perception of Colours (2026-YDT)
        Grade8TestQuestion(
            id = "yks_p_t18_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 18 (2026 YDT Cloze: Perception of Colours)",
            promptText = CLOZE_PROMPT,
            questionText = "[Perception of Colours]\nIt has been known since Isaac Newton that colours do not exist out there in the world. (41)----, they are made up by the brain from mixtures of different wavelengths of colourless electromagnetic radiation.\n\n41. Soru için uygun düşen geçiş zarfını bulunuz: (2026-YDT)",
            optionA = "Instead",
            optionB = "Otherwise",
            optionC = "Similarly",
            optionD = "In addition",
            optionE = "Therefore",
            correctOption = "A",
            explanation = "\"Instead\" (bunun yerine / aksine), renklerin dış dünyada bulunmadığını belirten olumsuz ifadenin ardından gerçeği sunar.",
            illustrationEmoji = "🌈"
        ),
        Grade8TestQuestion(
            id = "yks_p_t18_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 18 (2026 YDT Cloze: Perception of Colours)",
            promptText = CLOZE_PROMPT,
            questionText = "[Perception of Colours]\nColours are a clever trick (42)---- the brain keep track of surfaces under changing lighting conditions.\n\n42. Soru için uygun düşen fiil yapısını bulunuz: (2026-YDT)",
            optionA = "help",
            optionB = "to help",
            optionC = "having helped",
            optionD = "to have helped",
            optionE = "to have been helping",
            correctOption = "B",
            explanation = "\"a clever trick to help the brain...\" (beyne yardımcı olmak için zekice bir numara), amaç bildiren mastar (\"to help\") alır.",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "yks_p_t18_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 18 (2026 YDT Cloze: Perception of Colours)",
            promptText = CLOZE_PROMPT,
            questionText = "[Perception of Colours]\nAnd we as humans can sense only a tiny slice of the full electromagnetic spectrum, ranging (43)---- the lows of infrared and the highs of ultraviolet.\n\n43. Soru için uygun düşen edatı bulunuz: (2026-YDT)",
            optionA = "towards",
            optionB = "for",
            optionC = "behind",
            optionD = "without",
            optionE = "between",
            correctOption = "E",
            explanation = "\"ranging between the lows of infrared and the highs of ultraviolet\" (kızılötesi ve morötesi arasında değişen) kalıbıdır.",
            illustrationEmoji = "📡"
        ),
        Grade8TestQuestion(
            id = "yks_p_t18_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 18 (2026 YDT Cloze: Perception of Colours)",
            promptText = CLOZE_PROMPT,
            questionText = "[Perception of Colours]\nEvery colour we (44)----, every part of the totality of each of our visual worlds, comes from this thin slice of reality.\n\n44. Soru için uygun düşen fiili bulunuz: (2026-YDT)",
            optionA = "perceive",
            optionB = "suppress",
            optionC = "reflect",
            optionD = "refine",
            optionE = "adopt",
            correctOption = "A",
            explanation = "\"every colour we perceive\" (algıladığımız her renk), görsel algıyı ifade eden fiildir.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "yks_p_t18_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 18 (2026 YDT Cloze: Perception of Colours)",
            promptText = CLOZE_PROMPT,
            questionText = "[Perception of Colours]\n(45)---- this, it is clear that sensory experience cannot be a comprehensive representation of an external objective world.\n\n45. Soru için uygun düşen edat öbeğini bulunuz: (2026-YDT)",
            optionA = "Prior to",
            optionB = "Despite",
            optionC = "In the light of",
            optionD = "In place of",
            optionE = "As opposed to",
            correctOption = "C",
            explanation = "\"In the light of this\" (Bunun ışığında / buna dayanarak), önceki bilimsel tespitlerin ışığında varılan mantıksal sonucu bildirir.",
            illustrationEmoji = "🔮"
        )
    )
}
