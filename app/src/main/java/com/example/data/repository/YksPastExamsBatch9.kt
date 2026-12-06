package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch9 contains Batch 9 of official YKS/YDT past exam questions (Questions 241 to 270)
 * formatted into 3 tests of exactly 10 questions each:
 * - Test 25: Questions 241 - 250 (2025 & 2026 YDT Cümle Tamamlama: Hayal Kurma, Duygular, Denizler, Yaya Bölgeleri, Isı, Kişilik)
 * - Test 26: Questions 251 - 260 (2026 YDT Cümle Tamamlama + 2018 YDT Paragraflar: Tüketici Duyguları, Kask Ekranı, Senfoni Orkestrası)
 * - Test 27: Questions 261 - 270 (2018 & 2019 YDT Paragraflar: Senfoni, Timeship & Kriyonik, Amazon Ormanları, Jesse Jackson)
 */
object YksPastExamsBatch9 {

    private const val SENTENCE_PROMPT = "Verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz."
    private const val READING_PROMPT = "Aşağıdaki parçaya göre soruyu cevaplayınız."

    val test25Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "yks_p_t25_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 25 (2025-2026 Cümle Tamamlama)",
            promptText = SENTENCE_PROMPT,
            questionText = "1. Psychologists suggest that daydreaming is not harmful ----. (2025-YDT)",
            optionA = "even if it involves pleasant thoughts that make a person forget about the present",
            optionB = "although there are also those who view daydreaming as healthy and joyful",
            optionC = "unless the episodes of daydreaming interfere with activities of daily life",
            optionD = "because many strategies to fight daydreaming in the class or workplace have been proven to be ineffective",
            optionE = "given that teenagers are more likely to spend hours daydreaming when compared to adults",
            correctOption = "C",
            explanation = "\"unless\" (-medikçe), hayal kurmanın günlük yaşam aktivitelerine engel olmadığı sürece zararlı olmadığını ifade eder.",
            illustrationEmoji = "💭"
        ),
        Grade8TestQuestion(
            id = "yks_p_t25_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 25 (2025-2026 Cümle Tamamlama)",
            promptText = SENTENCE_PROMPT,
            questionText = "2. Avoiding negative emotions can lead to undesirable consequences ----. (2025-YDT)",
            optionA = "as everybody seeks shelter when they are engulfed by destructive emotions",
            optionB = "although certain problems like sleep deprivation and eating disorders could arise",
            optionC = "whereas confronting them may allow you to build resilience and handle them effectively",
            optionD = "provided that you can develop necessary skills to regulate your own emotions",
            optionE = "because how people experience and manage them can vary from culture to culture",
            correctOption = "C",
            explanation = "Olumsuz duygulardan kaçınmanın doğuracağı sakıncalar ile onlarla yüzleşmenin sağlayacağı direnç arasındaki zıtlığı \"whereas\" bağlar.",
            illustrationEmoji = "🎭"
        ),
        Grade8TestQuestion(
            id = "yks_p_t25_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 25 (2025-2026 Cümle Tamamlama)",
            promptText = SENTENCE_PROMPT,
            questionText = "3. The growing human population poses threats to the marine world due to excessive extraction of natural resources from the ocean; ----. (2025-YDT)",
            optionA = "for instance, one of the principal goals of marine conservation is to protect biodiversity",
            optionB = "instead, environmentalists should find alternative ways to conserve marine species and ecosystems",
            optionC = "therefore, marine ecosystems physically dominate the planet since oceans cover approximately 71 per cent of the Earth’s surface",
            optionD = "in other words, biologists seek to reduce the negative effects of such factors by launching new methods of environmental protection",
            optionE = "furthermore, it also puts indirect pressure on coastal and marine ecosystems through water contamination and rapid urbanisation",
            correctOption = "E",
            explanation = "İnsan nüfusunun doğrudan oluşturduğu kaynak tüketimi tehdidine, su kirliliği ve kentleşme gibi dolaylı baskıları eklemek için \"furthermore\" (dahası/ayrıca) kullanılır.",
            illustrationEmoji = "🌊"
        ),
        Grade8TestQuestion(
            id = "yks_p_t25_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 25 (2025-2026 Cümle Tamamlama)",
            promptText = SENTENCE_PROMPT,
            questionText = "4. Educators emphasise that students’ school success can be effectively promoted ----. (2025-YDT)",
            optionA = "even if they are encouraged to discover their own errors and correct themselves",
            optionB = "because introducing students to abstract concepts might be a painstaking process for teachers",
            optionC = "although teachers strive to spark students’ imagination and improve their problem-solving skills",
            optionD = "when they are guided to collaborate with their peers to complete classroom tasks",
            optionE = "given that self-reliance and perseverance are among the students’ highly-valued assets",
            correctOption = "D",
            explanation = "Okul başarısının hangi durumda teşvik edilebileceğini akran iş birliğini anlatan \"when they are guided to collaborate...\" koşul cümlesi tamamlar.",
            illustrationEmoji = "🎒"
        ),
        Grade8TestQuestion(
            id = "yks_p_t25_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 25 (2025-2026 Cümle Tamamlama)",
            promptText = SENTENCE_PROMPT,
            questionText = "5. Because pedestrian-only zones restrict car traffic and encourage walking and cycling, ----. (2026-YDT)",
            optionA = "increasing roadway capacity while not reducing overall vehicle flow often causes more car use",
            optionB = "early city layouts have prioritised these zones for wealthier residents, leaving suburbs with limited parkland",
            optionC = "urban planners are expanding their use as a key strategy to mitigate air pollution and improve public health",
            optionD = "in some regions, unsafe footpath shortcuts discourage walking altogether",
            optionE = "urban planning aims to design transportation networks in a city",
            correctOption = "C",
            explanation = "Yaya bölgelerinin sağladığı çevresel ve fiziksel yararlar, şehir plancılarının bunları yaygınlaştırma stratejisini (\"urban planners are expanding their use...\") mantıksal olarak açıklar.",
            illustrationEmoji = "🚶"
        ),
        Grade8TestQuestion(
            id = "yks_p_t25_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 25 (2025-2026 Cümle Tamamlama)",
            promptText = SENTENCE_PROMPT,
            questionText = "6. Since the 11th century, people have been using heat to battle against microorganisms ----. (2026-YDT)",
            optionA = "so that food could be safe to eat and be preserved for longer periods of time",
            optionB = "as the process of pasteurisation is a centuries-old method of preparing food",
            optionC = "provided that the late-19th century was when a name was given to this process",
            optionD = "whenever some dairy products, such as milk, are consumed in their raw state",
            optionE = "just as these are commonly referred to as ‘spoilage microorganisms’ in food",
            correctOption = "A",
            explanation = "Isı kullanımının amacını \"so that food could be safe to eat and be preserved...\" (güvenli olsun ve uzun süre saklanabilsin diye) amaç yapısı bildirir.",
            illustrationEmoji = "🍲"
        ),
        Grade8TestQuestion(
            id = "yks_p_t25_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 25 (2025-2026 Cümle Tamamlama)",
            promptText = SENTENCE_PROMPT,
            questionText = "7. While personality traits related to behavioural activation or inhibition appear to have a strong genetic influence, ----. (2026-YDT)",
            optionA = "many of the genes that influence the personality are believed to code for either extroverted traits or introverted traits",
            optionB = "many personality traits, such as shyness and impulse control, are genetically determined",
            optionC = "traits associated with morality and empathy seem to be more strongly affected by the environment",
            optionD = "personality traits reflect how people differ from each other in the way they think and behave",
            optionE = "psychologists have conducted studies to investigate the heritability of various personality traits",
            correctOption = "C",
            explanation = "Genetik etkili kişilik özellikleri ile ahlak ve empati gibi çevreden daha güçlü etkilenen özellikler arasındaki karşıtlığı \"While\" kurar.",
            illustrationEmoji = "🧬"
        ),
        Grade8TestQuestion(
            id = "yks_p_t25_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 25 (2025-2026 Cümle Tamamlama)",
            promptText = SENTENCE_PROMPT,
            questionText = "8. In most countries, traditionally, the vast majority of adolescents can read and write accurately; ----. (2026-YDT)",
            optionA = "likewise, the literacy skills most in demand are not the basic reading and writing skills",
            optionB = "however, what they further need today are the advanced literacy skills that allow them to find, analyse, and synthesise information",
            optionC = "for instance, the jobs that many today’s adolescents compete for require better reading and writing skills",
            optionD = "otherwise, some adolescents would acquire sophisticated literacy skills to be successful",
            optionE = "in other words, the critical issue for the 21st century is whether they have skills to evaluate the material they are bombarded with",
            correctOption = "B",
            explanation = "Temel okuma-yazma becerisine sahip olunmasına karşın günümüzde bilgi analizi ve sentezi sağlayan ileri okuryazarlığa ihtiyaç duyulması zıtlığını \"however\" bağlar.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "yks_p_t25_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 25 (2025-2026 Cümle Tamamlama)",
            promptText = SENTENCE_PROMPT,
            questionText = "9. ----; instead, they are generally added while serving the food to make the dishes look more appealing. (2026-YDT)",
            optionA = "Spices are seldom used to enhance flavour of traditional Japanese dishes during cooking",
            optionB = "Modern Japanese cooks make use of spices such as cumin to provide a novel taste on traditional Japanese food",
            optionC = "Many of the spices used in Japanese cuisine are indigenous to Japan except for few others from neighbouring countries",
            optionD = "Chinese food has influenced Japanese cuisine greatly in terms of combining spices together",
            optionE = "Wasabi is probably the most well-known Japanese spice available in many different forms",
            correctOption = "A",
            explanation = "Pişirme esnasında baharatın nadiren kullanılması (\"seldom used ... during cooking\") ile servis sırasında görsellik için eklenmesi birbirini tamamlar.",
            illustrationEmoji = "🍱"
        ),
        Grade8TestQuestion(
            id = "yks_p_t25_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 25 (2025-2026 Cümle Tamamlama)",
            promptText = SENTENCE_PROMPT,
            questionText = "10. Though resting after an injury can alleviate pain, especially for injuries that might be worsened by movement; ----. (2026-YDT)",
            optionA = "limiting movement in most cases does not promote healing but causes muscles to weaken",
            optionB = "studies indicate that caregivers might delay recovery if they do too much for an injured one",
            optionC = "clinical evaluations can distinguish between pain at rest and movement-evoked pain",
            optionD = "there are descending pain pathways from the brain back to the periphery of the body that inhibit the feeling of pain",
            optionE = "in some people, consistent movement and exercise can delay tissue repair",
            correctOption = "A",
            explanation = "Dinlenmenin ağrıyı hafifletmesine rağmen aşırı hareketsizliğin kasları zayıflatıp iyileşmeyi engellemesi zıtlığını \"Though\" bağlar.",
            illustrationEmoji = "🩹"
        )
    )

    val test26Questions: List<Grade8TestQuestion> = listOf(
        // Sentence Completion 71 & 72 (2026-YDT)
        Grade8TestQuestion(
            id = "yks_p_t26_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 26 (Cümle Tamamlama & Paragraf)",
            promptText = SENTENCE_PROMPT,
            questionText = "11. In pre-industrial societies, cycles and fluctuations in the weather, which affected harvests, had the largest impact on the level of prosperity ----. (2026-YDT)",
            optionA = "given that all aspects of life were affected by the cycle of the seasons",
            optionB = "so that economic activity was characterised by growing instability",
            optionC = "unless sunspots held back the long-awaited harvests",
            optionD = "even if social unrest resulting from economic recession was common in those societies",
            optionE = "as wealth and expansion were realised by the power of civilisation",
            correctOption = "A",
            explanation = "Sanayi öncesi toplumlarda hava döngülerinin refahı belirlemesinin gerekçesini \"given that all aspects of life were affected by the cycle of the seasons\" açıklar.",
            illustrationEmoji = "🌾"
        ),
        Grade8TestQuestion(
            id = "yks_p_t26_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 26 (Cümle Tamamlama & Paragraf)",
            promptText = SENTENCE_PROMPT,
            questionText = "12. For many years, health was defined merely as the absence of disease; ----. (2026-YDT)",
            optionA = "likewise, some health authorities have provided booklets designed to help patients self-manage minor illnesses",
            optionB = "similarly, public health is broadly concerned with the promotion of well-being for entire populations",
            optionC = "however, it has become clear that health is an active process that depends on the supportive interaction of all the body’s systems",
            optionD = "for example, health is impacted by cultural traditions and social norms affecting nutrition and lifestyle",
            optionE = "yet, developments in medical research promise to improve health and bodily functioning",
            correctOption = "C",
            explanation = "Sağlığın sadece hastalığın yokluğu olarak görüldüğü eski dar tanım ile sistemlerin etkileşimine dayanan aktif bir süreç olduğu modern tanımı \"however\" bağlar.",
            illustrationEmoji = "🩺"
        ),

        // Passage 1: Emotional Arousal & Consumers (2018-YDT, Q1-3)
        Grade8TestQuestion(
            id = "yks_p_t26_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 26 (2018 YDT Paragraf: Tüketici Duyguları)",
            promptText = READING_PROMPT,
            questionText = "[Consumer Emotions & Purchasing]\nConsumers purchase products to experience emotional states or achieve emotional goals in a process called emotional arousal...\n\n1. How does buying something affect consumers’ emotions? (2018-YDT)",
            optionA = "It gives consumers a feeling of achievement.",
            optionB = "It causes consumers to have damaging thoughts.",
            optionC = "It influences every decision consumers make before purchasing.",
            optionD = "It leads to a condition of discomfort and misery.",
            optionE = "It results in a feeling of regret for purchasing too much.",
            correctOption = "A",
            explanation = "Metnin başında tüketicilerin duygusal hedeflere ulaşmak (\"achieve emotional goals\") ve tatmin yaşamak için alışveriş yaptığı belirtilmiştir.",
            illustrationEmoji = "🛍️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t26_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 26 (2018 YDT Paragraf: Tüketici Duyguları)",
            promptText = READING_PROMPT,
            questionText = "[Consumer Emotions & Purchasing]\n2. It is important to comprehend the difference between unexpressed and expressed emotions because ----. (2018-YDT)",
            optionA = "emotions are important in understanding why consumers buy certain products",
            optionB = "these expressions are evidence of how consumers can reach emotional goals",
            optionC = "when consumers identify themselves with a particular product, they keep buying it",
            optionD = "consumers need to get rid of any uncomfortable and unsafe feelings",
            optionE = "consumers make decisions based on perceptions rather than reality",
            correctOption = "C",
            explanation = "İfade edilmeyen duyguların anlaşılması, tüketicinin ürünle özdeşleşmesini sağlayarak onu tekrar tekrar satın almasını (\"keep buying it\") motive eder.",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "yks_p_t26_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 26 (2018 YDT Paragraf: Tüketici Duyguları)",
            promptText = READING_PROMPT,
            questionText = "[Consumer Emotions & Purchasing]\n3. Which of the following could be the main idea of this passage? (2018-YDT)",
            optionA = "It is important to evaluate the emotional needs of customers.",
            optionB = "Consumers satisfy all of their needs by purchasing products.",
            optionC = "The motivational process begins with the need for a certain product.",
            optionD = "Consumers are triggered by some specific emotions when buying a product.",
            optionE = "It is unclear whether emotions truly have an impact on consumer behaviour.",
            correctOption = "A",
            explanation = "Parçanın ana fikri, müşterilerin duygusal ihtiyaçlarını doğru değerlendirip onlara ulaşmanın satış başarısındaki önemidir.",
            illustrationEmoji = "🎯"
        ),

        // Passage 2: Biker Helmet Display (2018-YDT, Q4-6)
        Grade8TestQuestion(
            id = "yks_p_t26_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 26 (2018 YDT Paragraf: Kask Ekranı)",
            promptText = READING_PROMPT,
            questionText = "[Motorcycle Helmet Display]\nA new helmet display promises to give bikers eyes in the back of their heads. Mirrors reflect a very small image and bikers mostly just see their elbows...\n\n4. What is the problem regarding the motorcyclists’ vision? (2018-YDT)",
            optionA = "It is difficult for bikers to get a broad view of the road behind them using only their mirrors.",
            optionB = "Fatal accidents cannot be prevented because of the limited use of mirrors.",
            optionC = "Motorcyclists have difficulty adjusting mirrors to get images from the sides of the bike.",
            optionD = "The body’s position on the motorcycle does not allow the biker to see what is happening around him.",
            optionE = "Mirror positions constantly need to be changed to follow traffic flow.",
            correctOption = "A",
            explanation = "Aynaların çok dar bir görüntü yansıtması ve sürücülerin çoğunlukla dirseklerini görmesi nedeniyle arkadaki yolu geniş açıyla görememeleri temel sorundur.",
            illustrationEmoji = "🏍️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t26_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 26 (2018 YDT Paragraf: Kask Ekranı)",
            promptText = READING_PROMPT,
            questionText = "[Motorcycle Helmet Display]\n5. It is understood from the passage that the helmet display ----. (2018-YDT)",
            optionA = "records the motorcycle’s movements",
            optionB = "is placed directly below or above the mirror on the front of the bike",
            optionC = "views peripheral images and movements, though there is a delay in transmission",
            optionD = "shows images of what is happening behind the motorcycle",
            optionE = "fools motorcyclists’ eyes into thinking things are more than 3 metres behind them",
            correctOption = "D",
            explanation = "Kask ekranı, arka kameradan canlı video alarak motosikletin arkasında olup bitenleri sürücünün görüş alanına yansıtır.",
            illustrationEmoji = "📺"
        ),
        Grade8TestQuestion(
            id = "yks_p_t26_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 26 (2018 YDT Paragraf: Kask Ekranı)",
            promptText = READING_PROMPT,
            questionText = "[Motorcycle Helmet Display]\n6. Which of the following could be the best title for the passage? (2018-YDT)",
            optionA = "New Helmet Technology for Rear Vision",
            optionB = "Helmet Displays Replace Mirrors",
            optionC = "Image Processing through Helmet Displays",
            optionD = "Mirrors versus Helmet Displays",
            optionE = "Lifesaver Check of a Motorcyclist",
            correctOption = "A",
            explanation = "\"Arka Görüş İçin Yeni Kask Teknolojisi\", metnin ana konusunu tam olarak karşılayan en uygun başlıktır.",
            illustrationEmoji = "🪖"
        ),

        // Passage 3: Symphony Orchestra Evolution (2018-YDT, Q7-8)
        Grade8TestQuestion(
            id = "yks_p_t26_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 26 (2018 YDT Paragraf: Senfoni Orkestrası)",
            promptText = READING_PROMPT,
            questionText = "[The Symphony Orchestra]\nToday’s symphony orchestra has its roots in 17th century bands. The earliest orchestras varied in structure from place to place...\n\n7. According to the passage, the first orchestras ----. (2018-YDT)",
            optionA = "did not all have a consistent structure",
            optionB = "were able to perform only in churches and theatres",
            optionC = "had almost the same structural system with each other",
            optionD = "used the same instruments as modern orchestras do today",
            optionE = "reached their audiences with louder instruments in larger halls",
            correctOption = "A",
            explanation = "\"varied in structure from place to place\" ifadesi ilk orkestraların hepsinin tutarlı/tekdüze bir yapıya sahip olmadığını doğrular.",
            illustrationEmoji = "🎻"
        ),
        Grade8TestQuestion(
            id = "yks_p_t26_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 26 (2018 YDT Paragraf: Senfoni Orkestrası)",
            promptText = READING_PROMPT,
            questionText = "[The Symphony Orchestra]\n8. It is pointed out in the passage that orchestras in the 19th century ----. (2018-YDT)",
            optionA = "changed a lot due to the different religious and cultural demands of the leaders at that time",
            optionB = "were only led by keyboards and principal violinists",
            optionC = "required more members and instruments modified to project sound further",
            optionD = "wanted to redesign their instruments so as to use them in small churches and theatres",
            optionE = "added trombones and tubas because the variety of instruments in orchestras was limited",
            correctOption = "C",
            explanation = "19. yüzyıldaki büyük halk konserleri, daha kalabalık orkestraları ve sesi daha uzağa yansıtacak şekilde uyarlanmış enstrümanları gerekli kılmıştır.",
            illustrationEmoji = "🎺"
        )
    )

    val test27Questions: List<Grade8TestQuestion> = listOf(
        // Passage 3, Q9 (2018-YDT)
        Grade8TestQuestion(
            id = "yks_p_t27_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 27 (2018-2019 Paragraf Soruları)",
            promptText = READING_PROMPT,
            questionText = "[The Symphony Orchestra]\n9. What is the main purpose of the passage? (2018-YDT)",
            optionA = "To show how orchestras have changed over the years in terms of their structure and instruments",
            optionB = "To inform readers about the differences between the 17th and 19th century orchestras",
            optionC = "To explain how classical music got to be so popular in today’s modern world",
            optionD = "To inspire and encourage people to start listening to classical music",
            optionE = "To give examples of the types of instruments which were changed or modified after the 19th century",
            correctOption = "A",
            explanation = "Metin baştan sona orkestraların yüzyıllar içinde yapısal ve enstrüman açısından nasıl değiştiğini kronolojik olarak sunar.",
            illustrationEmoji = "🎼"
        ),

        // Passage 4: The Timeship & Cryonics (2018-YDT, Q10-12)
        Grade8TestQuestion(
            id = "yks_p_t27_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 27 (2018-2019 Paragraf Soruları)",
            promptText = READING_PROMPT,
            questionText = "[The Timeship Project in Texas]\nScientists are building a ‘Timeship’ that could transport tens of thousands of individuals to a far-distant future through cryonics...\n\n10. According to the group of architects, engineers and scientists in Texas, ----. (2018-YDT)",
            optionA = "the city is not really suitable for the ‘Timeship’ because it is such a small place",
            optionB = "it will soon be possible to transport more than 10,000 people to a far-distant future",
            optionC = "it is possible that the bodies of people are preserved with almost no changes",
            optionD = "their ‘Timeship’ will have the capacity of at most 10,000 people",
            optionE = "time travel is not likely to take place until a far-distant future",
            correctOption = "B",
            explanation = "\"tens of thousands\" (on binlerce kişi) ifadesi 10.000'den fazla bireyin uzak geleceğe taşınmasının mümkün olacağını belirtir.",
            illustrationEmoji = "⏳"
        ),
        Grade8TestQuestion(
            id = "yks_p_t27_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 27 (2018-2019 Paragraf Soruları)",
            promptText = READING_PROMPT,
            questionText = "[The Timeship Project in Texas]\n11. According to the passage, the Timeship ----. (2018-YDT)",
            optionA = "is designed using the latest technology in order to reach light-speed efficiently while travelling through time",
            optionB = "will be able to travel through space, but will avoid black holes through the use of the most modern technology available",
            optionC = "is constructed in much the same way as a spaceship, but rather than travelling through space it will simply be used to freeze people",
            optionD = "will not really move, but rather will show passengers a simulation of what the far-distant future might look like",
            optionE = "will house people who have been frozen until some time in the future, thus having time-travelled",
            correctOption = "E",
            explanation = "Timeship insanları dondurarak gelecekte yeniden canlandırılana kadar barındıracak ve bu sayede zamanda yolculuk edilmiş olacaktır.",
            illustrationEmoji = "❄️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t27_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 27 (2018-2019 Paragraf Soruları)",
            promptText = READING_PROMPT,
            questionText = "[The Timeship Project in Texas]\n12. Which of the following could be the best title for the passage? (2018-YDT)",
            optionA = "Why Is Time Travel Essential?",
            optionB = "A Different Way to Travel Through Time",
            optionC = "Faster than a Spaceship",
            optionD = "How to Create a Timeship",
            optionE = "Travelling to Space",
            correctOption = "B",
            explanation = "\"Zamanda Yolculuk Etmenin Farklı Bir Yolu\", kriyonik (dondurma) yöntemiyle geleceğe seyahat etme fikrini en iyi özetleyen başlıktır.",
            illustrationEmoji = "🚀"
        ),

        // Passage 5: Amazon Deforestation & Road Construction (2018-YDT, Q13-15)
        Grade8TestQuestion(
            id = "yks_p_t27_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 27 (2018-2019 Paragraf Soruları)",
            promptText = READING_PROMPT,
            questionText = "[The Amazon Forest & Road Construction]\nIt was a road that kicked off the pattern of destruction in the Amazon forest. During the 1970s, Brazil began building the Trans-Amazonian Highway...\n\n13. Which of the following can be said about the Amazon forest? (2018-YDT)",
            optionA = "The state of Brazil had to build roads through it for the people who were settled in the forest.",
            optionB = "Although it damaged the forest, the new highway enabled the people of Amazonas to better travel to Peru.",
            optionC = "From the 1990s onwards, 25,000 square kilometres were being cut down every year to make way for the new highway.",
            optionD = "The rainforest has been suffering from a pattern of destruction in a scale it had not experienced before the 1970s.",
            optionE = "Deforestation has not only affected Brazil’s eastern and western borders, but it has also started to spread through other countries.",
            correctOption = "D",
            explanation = "Yıkım düzeninin 1970'lerde otoyol inşasıyla başlamış olması, yağmur ormanlarının 1970 öncesinde böyle bir yıkım yaşamadığını doğrular.",
            illustrationEmoji = "🌳"
        ),
        Grade8TestQuestion(
            id = "yks_p_t27_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 27 (2018-2019 Paragraf Soruları)",
            promptText = READING_PROMPT,
            questionText = "[The Amazon Forest & Road Construction]\n14. Which of the following best describes the relationship between road construction and deforestation? (2018-YDT)",
            optionA = "Since the road crews work with a lot of parties to carve away the forest, deforestation along the route is not affected at all.",
            optionB = "According to research on the Brazilian Amazon, a very large percentage of deforestation is a direct consequence of building the Trans-Amazonian Highway.",
            optionC = "The highway and its branching roads were built to provide the necessary means of penetrating the forest to erase the traces of deforestation.",
            optionD = "Contrary to previous beliefs, research is now showing that road crews also set fires and dry out the trees during construction work.",
            optionE = "Although trees were cut down for the highway resulting in treeless landscapes, this was limited to an area of within 7 kilometres of a road.",
            correctOption = "B",
            explanation = "Ormansızlaşmanın %95'inin yolların 7 km çevresinde meydana gelmesi, yıkımın çok büyük kısmının doğrudan yol inşasının bir sonucu olduğunu gösterir.",
            illustrationEmoji = "🚜"
        ),
        Grade8TestQuestion(
            id = "yks_p_t27_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 27 (2018-2019 Paragraf Soruları)",
            promptText = READING_PROMPT,
            questionText = "[The Amazon Forest & Road Construction]\n15. One can conclude from the passage that the author mainly ----. (2018-YDT)",
            optionA = "wants to warn the Brazillian state against the future consequences of their project of Trans-Amazonian Highway",
            optionB = "tries to point that the environmental effects of building roads are confused with the ones caused by humans",
            optionC = "informs the reader on the effects building a road through the forest has on the local ecosystem",
            optionD = "criticises people contributing to the deforestation process with their work",
            optionE = "underlines the reasons why the Brazilian Amazon suffers more than the other parts of the forest",
            correctOption = "C",
            explanation = "Yazar metinde yol inşasının yerel ekosistem, orman yangınları ve ağaçların kuruması üzerindeki tahribat etkileri hakkında okuyucuyu bilgilendirmektedir.",
            illustrationEmoji = "🔥"
        ),

        // Passage 6: Jesse Jackson & Civil Rights (2019-YDT, Q16-18)
        Grade8TestQuestion(
            id = "yks_p_t27_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 27 (2018-2019 Paragraf Soruları)",
            promptText = READING_PROMPT,
            questionText = "[Jesse Jackson & Civil Rights Movement]\nJesse Jackson fought for the rights of African Americans during the civil rights movement of the 1960s. Later on he became involved in politics and world affairs...\n\n16. What can be inferred from the passage about the African Americans in the 1970s? (2019-YDT)",
            optionA = "No one was willing to help them during this time.",
            optionB = "It was difficult for them to find employment.",
            optionC = "They were all members of the PUSH.",
            optionD = "They were not allowed to run for president.",
            optionE = "They were held in prisons in several other countries.",
            correctOption = "B",
            explanation = "1971'de kurulan PUSH grubunun Afro-Amerikalıların iş bulmasına ve işletme açmasına yardım etmesi, o yıllarda istihdam bulmakta zorlandıklarını gösterir.",
            illustrationEmoji = "✊🏾"
        ),
        Grade8TestQuestion(
            id = "yks_p_t27_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 27 (2018-2019 Paragraf Soruları)",
            promptText = READING_PROMPT,
            questionText = "[Jesse Jackson & Civil Rights Movement]\n17. Which statement is true about Jesse Jackson’s political involvement? (2019-YDT)",
            optionA = "He was the first African American candidate for president.",
            optionB = "He was primarily interested in helping African Americans in the US.",
            optionC = "He supported apartheid in South Africa as well as in the Middle East.",
            optionD = "He was concerned for the rights of people inside and outside the US.",
            optionE = "He received help from Martin Luther King, Jr. to establish the NRC.",
            correctOption = "D",
            explanation = "Jackson hem ABD içinde (farklı kesimler için) hem de ABD dışında (Güney Afrika apartheid karşıtlığı ve Orta Doğu barışı) insanların haklarıyla ilgilenmiştir.",
            illustrationEmoji = "🕊️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t27_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 27 (2018-2019 Paragraf Soruları)",
            promptText = READING_PROMPT,
            questionText = "[Jesse Jackson & Civil Rights Movement]\n18. What is the passage mainly about? (2019-YDT)",
            optionA = "Jesse Jackson’s election campaign for president",
            optionB = "The human rights groups that Jesse Jackson was a part of",
            optionC = "The reason why Jesse Jackson was a role model to Americans",
            optionD = "Jesse Jackson’s contributions to civil rights movements",
            optionE = "Jesse Jackson’s moral beliefs about civil rights",
            correctOption = "D",
            explanation = "Parça genel olarak Jesse Jackson'ın sivil haklar hareketlerine, siyaset ve dünya meselelerine yaptığı katkıları anlatmaktadır.",
            illustrationEmoji = "📜"
        )
    )
}
