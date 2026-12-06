package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch14 contains Batch 14 of official YKS/YDT past exam questions.
 * - Test 40: Questions 12 - 21 (2020-2022 YDT Diyalog Tamamlama II: Roman Architecture, Book Reading Habit, Dietician, Drone Delivery, Animals Predict Disasters, Living on Budget, AR Detective Movie, Travel Happiness, Ocean Floor Microbes, Babysitter Trial)
 * - Test 41: Questions 22 - 31 (2022-2024 YDT Diyalog Tamamlama III: Circadian Rhythm, Electric Cars, Egyptian Pyramids Life, Congo Child Miners, Self-Confidence At Work, MIT Lies On Social Media, RAM vs ROM, Yuncheng Salt Lake, Shopping On Empty Stomach, Sister Health Burden)
 * - Test 42: Questions 32 - 41 (2024-2026 YDT Diyalog Tamamlama IV: Night Light & Diabetes, Bat Sounds Over Food, Ant Pheromones Trail, Microscopy Frontiers, UK Carbon Footprint Labels, Egyptian Inventions, Motives For Lying, Social Class Classic Novels, Geometry In Primary School, The Scary Hour Chores)
 */
object YksPastExamsBatch14 {

    private const val DIALOGUE_PROMPT = "Karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz."

    // --- TEST 40: 2020-2022 YDT Diyalog Tamamlama II (Sorular 12 - 21) ---
    val test40Questions: List<Grade8TestQuestion> = listOf(
        // Diyalog 1: Roman & Greek Classical Architecture (2020-YDT Soru 12)
        Grade8TestQuestion(
            id = "yks_p_t40_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 40 (2020-2022 YDT Diyalog Tamamlama II)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Fiona:\n- I find many ancient Roman buildings simply beautiful. It’s really amazing how they were able to create such complex structures.\n\nMary:\n- ----\n\nFiona:\n- What do you mean?\n\nMary:\n- Well, it was in ancient Greece that classical architecture emerged and it was the Romans who contributed much to its advancement in terms of complexity.\n\n12. Complete the dialogue with the most appropriate option: (2020-YDT)",
            optionA = "The Romans are known for their contributions to wide range of subjects from postal services to astronomy.",
            optionB = "There are some art historians who claim that the Romans came up with nothing novel to the art of architecture.",
            optionC = "The Romans were not the only ones adopting the Greek styles and techniques in their architectural design.",
            optionD = "The Roman baths are one of the most distinguished examples of the Roman architectural style.",
            optionE = "I guess you should thank both the Greeks and Romans for the elaborate Roman constructions.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Mary'nin son konuşmasında \"it was in ancient Greece that classical architecture emerged and it was the Romans who contributed much to its advancement in terms of complexity\" diyerek klasik mimarinin Yunanistan'da doğduğunu ve Roma'nın karmaşıklık kazandırdığını belirtmesi, boşlukta hem Yunanlara hem Romalılara teşekkür edilmesi gerektiğini söylediği E seçeneğini (\"I guess you should thank both the Greeks and Romans for the elaborate Roman constructions.\") doğrular.",
            illustrationEmoji = "🏛️"
        ),

        // Diyalog 2: Reading Books & Motivation (2020-YDT Soru 13)
        Grade8TestQuestion(
            id = "yks_p_t40_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 40 (2020-2022 YDT Diyalog Tamamlama II)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Ann:\n- You’re reading a lot these days.\n\nBoris:\n- Not really. I’ve just read two books in the last couple of weeks. It’s just that whenever you visit me, you happen to find me reading.\n\nAnn:\n- ----\n\nBoris:\n- Why don’t you set yourself a goal of one book a month or something?\n\nAnn:\n- That’s a good idea. Setting a strict time limit may motivate me to read.\n\n13. Complete the dialogue with the most appropriate option: (2020-YDT)",
            optionA = "I just don’t like reading books. Rather, I’m usually fine with reading my work materials in my spare time.",
            optionB = "How do you find enough time to read though you’re often busy?",
            optionC = "I don’t read as much as you. I generally prefer to read best-selling novels.",
            optionD = "Two books? That’s more than I could bear. I’ll stick to magazines.",
            optionE = "That’s more than I can do. Whenever I start, I always find a good reason to quit.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Boris'in boşluktan sonra \"Why don’t you set yourself a goal of one book a month or something?\" (Neden kendine ayda bir kitap gibi bir hedef koymuyorsun?) tavsiyesi, Ann'in kitap okumaya başlayıp her defasında bıraktığını ve iki kitabı bile bitiremediğini söylediği E seçeneğiyle (\"That’s more than I can do. Whenever I start, I always find a good reason to quit.\") tam uyum sağlar.",
            illustrationEmoji = "📚"
        ),

        // Diyalog 3: Weight Loss & Consulting a Professional (2020-YDT Soru 14)
        Grade8TestQuestion(
            id = "yks_p_t40_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 40 (2020-2022 YDT Diyalog Tamamlama II)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Patient:\n- I’ve been trying really hard to lose weight but no success so far.\n\nDietician:\n- ----\n\nPatient:\n- A couple of times. But nothing actually worked, though I did my best.\n\nDietician:\n- OK, don’t worry. We’ll find out what makes it hard for you to lose weight.\n\n14. Complete the dialogue with the most appropriate option: (2020-YDT)",
            optionA = "Well, have you ever consulted a professional before?",
            optionB = "How many times do you eat in a typical day?",
            optionC = "What kind of diets have you tried until now?",
            optionD = "How often do you eat junk food?",
            optionE = "How long have you been on this particular diet?",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Hastanın \"A couple of times. But nothing actually worked, though I did my best.\" (Birkaç kez. Ama elimden geleni yapmama rağmen hiçbiri işe yaramadı.) yanıtı, diyetisyenin daha önce bir uzmana danışıp danışmadığını sorduğunu (A: \"Well, have you ever consulted a professional before?\") açıkça gösterir.",
            illustrationEmoji = "🥗"
        ),

        // Diyalog 4: Drone Delivery Technical Capability (2020-YDT Soru 15)
        Grade8TestQuestion(
            id = "yks_p_t40_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 40 (2020-2022 YDT Diyalog Tamamlama II)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Interviewer:\n- Where did your idea of package delivery using unmanned flying vehicles, drones, come from?\n\nEntrepreneur:\n- Well, I’ve been passionate about aviation all of my life. Also, a few years ago my company decided that technology was then mature enough to pursue it.\n\nInterviewer:\n- ----\n\nEntrepreneur:\n- One is the capability to operate safely and independently, without crashing into anything or anyone.\n\n15. Complete the dialogue with the most appropriate option: (2020-YDT)",
            optionA = "What do you think can you do to make drone delivery economically more competitive?",
            optionB = "Why do you think ordinary people have so many concerns about drone delivery?",
            optionC = "How confident are you that people will choose your delivery system?",
            optionD = "What are some of the technical improvements you want to achieve to enhance the drone delivery system?",
            optionE = "Which types of drones are the most appealing for most customers?",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Girişimcinin \"One is the capability to operate safely and independently, without crashing into anything or anyone.\" (Biri, herhangi bir şeye veya kimseye çarpmadan bağımsız ve güvenli şekilde çalışma yeteneğidir.) açıklaması, röportajcının drone teslimat sistemini geliştirmek için hedeflenen teknik iyileştirmeleri sorduğunu (D: \"What are some of the technical improvements you want to achieve to enhance the drone delivery system?\") gösterir.",
            illustrationEmoji = "🚁"
        ),

        // Diyalog 5: Animals Predicting Natural Disasters & Etna (2021-YDT Soru 16)
        Grade8TestQuestion(
            id = "yks_p_t40_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 40 (2020-2022 YDT Diyalog Tamamlama II)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Sam:\n- I just saw a documentary which said that there are some people who believe that animals can predict natural disasters like earthquakes. Can you believe that?\n\nMay:\n- You might be surprised! There’re even many scientists who think that they really can.\n\nSam:\n- Really? Do they have any actual evidence for it?\n\nMay:\n- ----\n\nSam:\n- Wow! Sounds interesting.\n\n16. Complete the dialogue with the most appropriate option: (2021-YDT)",
            optionA = "There’re also many scientists who believe it’s impossible to predict natural disasters like earthquakes.",
            optionB = "The idea that animals can predict natural disasters isn’t actually a new one. 3,000 years ago Chinese scholars were convinced that they could.",
            optionC = "I think scientists will have a better understanding of whether animals can in anyway feel a natural disaster with more evidence.",
            optionD = "Researchers who studied the Etna volcanic eruption and following earthquakes observed that animals reacted during the hours before.",
            optionE = "When a natural disaster like a volcanic eruption is underway, the ground under us changes. So, we might be feeling those.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Sam'in bilim insanlarının elinde gerçek bir kanıt olup olmadığını (\"Do they have any actual evidence for it?\") sorması üzerine May, Etna Yanardağı patlaması ve sonrasındaki depremleri inceleyen araştırmacıların hayvanların saatler öncesinden tepki verdiğini gözlemlediklerini anlatan somut bilimsel kanıtı (D seçeneği) sunmuştur.",
            illustrationEmoji = "🌋"
        ),

        // Diyalog 6: Living on a Budget & Student Paper (2021-YDT Soru 17)
        Grade8TestQuestion(
            id = "yks_p_t40_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 40 (2020-2022 YDT Diyalog Tamamlama II)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Tim:\n- I don’t spend a lot, but even so, there’s nothing left for me at the end of the month. Maybe I should find a part-time job.\n\nHelen:\n- Living on a budget is a real skill, but it’s possible. Look at me! I manage to survive and even have fun without a scholarship or a part-time job.\n\nTim:\n- How do you do that?\n\nHelen:\n- ----\n\nTim:\n- That’s smart! I’ll go look for one now.\n\n17. Complete the dialogue with the most appropriate option: (2021-YDT)",
            optionA = "I just stay home watching a movie or playing with my cat.",
            optionB = "I find free activities in the student paper. They’re really fun!",
            optionC = "Well, I don’t really like cooking but it’s much cheaper. Avoid eating out!",
            optionD = "I don’t think you should take me as an example. Ask another classmate.",
            optionE = "My eldest sister sends me pocket money every school month.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Tim'in boşluktan sonra \"That’s smart! I’ll go look for one now.\" (Bu çok akıllıca! Hemen gidip bir tane bulayım / arayayım.) demesi, Helen'ın öğrenci gazetesindeki ücretsiz etkinlikleri bulduğunu söylediği B seçeneğini (\"I find free activities in the student paper. They’re really fun!\") işaret eder. Tim gidip bir öğrenci gazetesi ('one') bulacağını söylemektedir.",
            illustrationEmoji = "📰"
        ),

        // Diyalog 7: Detective Movie with Augmented Reality (2021-YDT Soru 18)
        Grade8TestQuestion(
            id = "yks_p_t40_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 40 (2020-2022 YDT Diyalog Tamamlama II)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Justine:\n- We could go to the movies tonight but I don’t think there is a film worth watching at the moment.\n\nKenneth:\n- ----\n\nJustine:\n- It sounds like a science fiction movie rather than a detective one, but seems interesting anyway, so maybe we could go and see it today.\n\nKenneth:\n- I’m not sure. My brother and I might go to see our grandfather. I’ll tell you if I don’t.\n\n18. Complete the dialogue with the most appropriate option: (2021-YDT)",
            optionA = "I’ve watched a few extraordinary movies this month, but the one about a detective on a space station was the best.",
            optionB = "Last night, I saw a trailer for an interesting detective story where the police used augmented reality to investigate crime scenes.",
            optionC = "I know that there’s a detective movie that’s supposed to have every possible worst-case scenario imaginable in it.",
            optionD = "In fact, a science fiction movie is now showing about an intergalactic war. Although critics say it’s not very good, we can watch it if you want.",
            optionE = "It makes more sense to watch a pay-per-view detective movie on the Internet; I love browsing lists of movies to find a good one.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Justine'in \"It sounds like a science fiction movie rather than a detective one...\" (Dedektif filminden çok bilim kurgu filmine benziyor...) demesi, Kenneth'in polisin suç mahallerini incelemek için artırılmış gerçeklik (augmented reality) kullandığı bir dedektif öyküsü fragmanı gördüğünü söylediği B seçeneğini tamamlar.",
            illustrationEmoji = "🎬"
        ),

        // Diyalog 8: Travel Happiness & Planning Stage (2021-YDT Soru 19)
        Grade8TestQuestion(
            id = "yks_p_t40_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 40 (2020-2022 YDT Diyalog Tamamlama II)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Lindy:\n- I read that travel happiness may reach its highest level in the planning stage.\n\nEdith:\n- ----\n\nLindy:\n- You’re right. You have a feeling of contentment when you know that you’ll soon do things that entertain you.\n\nEdith:\n- Planning a holiday or trip can definitely be fun and exciting for everyone.\n\n19. Complete the dialogue with the most appropriate option: (2021-YDT)",
            optionA = "In fact, it’s the same case when you return home. You often realise that your energy and enthusiasm have increased after the break, which makes you pretty happy.",
            optionB = "I think it depends on whether you’re able to plan things well. If you’re a highly organised person, it’s no surprise that you’ll have an excellent travel plan.",
            optionC = "Really? To be honest, I feel really stressed when I have to think about where to go, how much I’ll spend, or whether I’ll find a decent hotel.",
            optionD = "Sure! Even knowing that you’re going to see wonderful places, taste delicious foods, or have a good rest can dramatically boost your mood.",
            optionE = "Today, travel agencies offer so many alternatives for their customers that most are happy in the end.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Lindy'nin \"You’re right. You have a feeling of contentment when you know that you’ll soon do things that entertain you.\" onayı, Edith'in harika yerler göreceğini veya lezzetli yemekler tadacağını bilmenin bile insanın ruh halini yükselttiğini belirttiği D seçeneğini (\"Sure! Even knowing that you’re going to see wonderful places...\") doğrular.",
            illustrationEmoji = "✈️"
        ),

        // Diyalog 9: Environments Beneath the Sea Floor (2021-YDT Soru 20)
        Grade8TestQuestion(
            id = "yks_p_t40_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 40 (2020-2022 YDT Diyalog Tamamlama II)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Interviewer:\n- Are there still new environments to study beneath the sea?\n\nOceanographer:\n- We know something about the life forms in the deep sea but not much about distant environments.\n\nInterviewer:\n- ----\n\nOceanographer:\n- We want to find out more about the microbes living beneath the ocean floor.\n\n20. Complete the dialogue with the most appropriate option: (2021-YDT)",
            optionA = "How do you plan to reach such areas beneath the sea?",
            optionB = "What do you exactly intend to study in those environments?",
            optionC = "What do you know about other creatures living in the sea?",
            optionD = "What actually are these life forms in the deep oceans?",
            optionE = "Why didn’t scientists explore these environments before?",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Oşinografın \"We want to find out more about the microbes living beneath the ocean floor.\" (Okyanus tabanının altında yaşayan mikroplar hakkında daha çok şey keşfetmek istiyoruz.) cevabı, röportajcının o ortamlarda tam olarak ne incelemeyi amaçladıklarını sorduğunu (B: \"What do you exactly intend to study in those environments?\") gösterir.",
            illustrationEmoji = "🌊"
        ),

        // Diyalog 10: Babysitter Interview & Trial Sit (2022-YDT Soru 21)
        Grade8TestQuestion(
            id = "yks_p_t40_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 40 (2020-2022 YDT Diyalog Tamamlama II)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Mother:\n- I’m looking for a babysitter, which is really stressing me out. But I thought if anyone could help me, it would be you!\n\nFriend:\n- I’d be happy to share my experiences! First of all, only contact babysitters that are recommended by other parents. Then, invite the candidates home to meet the children before making a commitment.\n\nMother:\n- Well, I’ve already invited a young girl for an interview, but how can I be sure I’m choosing the right person?\n\nFriend:\n- ----\n\n21. Complete the dialogue with the most appropriate option: (2022-YDT)",
            optionA = "What is important is that you should agree on the fee and hours with the babysitter before she babysits.",
            optionB = "Even though you feel sure about this babysitter, it’s also important that your children are happy with her.",
            optionC = "If you and the children like her, and you think she seems reliable, you can ask her to come for a trial sit.",
            optionD = "It is your responsibility as a parent to satisfy yourself that the babysitter will act responsibly and safeguard the well-being of your children.",
            optionE = "She should only babysit when she feels well and she should arrive early so that the children are settled before you leave.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Annenin \"how can I be sure I’m choosing the right person?\" (Doğru kişiyi seçtiğimden nasıl emin olabilirim?) sorusuna arkadaşı bir sonraki somut çözüm adımını sunar: Çocuklar ve anne onu beğenir ve güvenilir bulursa deneme amaçlı bir oturuma çağırmasını önerir (C: \"If you and the children like her, and you think she seems reliable, you can ask her to come for a trial sit.\").",
            illustrationEmoji = "👶"
        )
    )

    // --- TEST 41: 2022-2024 YDT Diyalog Tamamlama III (Sorular 22 - 31) ---
    val test41Questions: List<Grade8TestQuestion> = listOf(
        // Diyalog 1: Circadian Rhythm & Sleep Cycle (2022-YDT Soru 22)
        Grade8TestQuestion(
            id = "yks_p_t41_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 41 (2022-2024 YDT Diyalog Tamamlama III)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Susan:\n- I feel exhausted all the time, like I have no energy at all.\n\nLydia:\n- You must feel miserable. What time do you usually go to bed?\n\nSusan:\n- Sometimes early, sometimes past midnight.\n\nLydia:\n- Well, you really shouldn’t play around with your circadian rhythm.\n\nSusan:\n- ----\n\nLydia:\n- It’s the body’s built-in clock. It includes your sleep cycle, and is unique for everyone.\n\n22. Complete the dialogue with the most appropriate option: (2022-YDT)",
            optionA = "Where did you learn about circadian rhythm?",
            optionB = "For what time should I set my alarm clock to wake up?",
            optionC = "I don’t. This is already my sleep cycle.",
            optionD = "What do you mean by the circadian rhythm?",
            optionE = "What’s the connection between circadian rhythm and my body clock?",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Lydia'nın boşluktan hemen sonra \"It’s the body’s built-in clock. It includes your sleep cycle...\" (O, vücudun yerleşik saatidir. Uyku döngünü içerir...) tanımını yapması, Susan'ın bu kavramın ne anlama geldiğini sorduğunu (D: \"What do you mean by the circadian rhythm?\") gösterir.",
            illustrationEmoji = "⏰"
        ),

        // Diyalog 2: Electric Cars Benefits & Downsides (2022-YDT Soru 23)
        Grade8TestQuestion(
            id = "yks_p_t41_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 41 (2022-2024 YDT Diyalog Tamamlama III)",
            promptText = DIALOGUE_PROMPT,
            questionText = "John:\n- We are seeing more and more ads for electric cars in the media, and guess what? I’m planning to buy one.\n\nTimothy:\n- No kidding? A few of my other friends have bought electric cars, too.\n\nJohn:\n- Really? Are they happy with them?\n\nTimothy:\n- ----\n\nJohn:\n- I see. Then I should carefully weigh its benefits and downsides. A quick, uninformed decision would mean a disaster for me.\n\n23. Complete the dialogue with the most appropriate option: (2022-YDT)",
            optionA = "Generally speaking, they are. Just think about how much the technology has improved in the last 10 years.",
            optionB = "Absolutely. But there are going to be so many new electric models to choose from in the coming years.",
            optionC = "Well, yes and no. Most of them bought them for environmental reasons, but some complain about problems with the battery.",
            optionD = "Somewhat. They say that they save a lot of money when it comes to maintenance because the engines are much less complicated.",
            optionE = "I don’t know, but what I know for sure is that there are more and more charging stations for electric vehicles.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. John'un \"Then I should carefully weigh its benefits and downsides.\" (Öyleyse artılarını ve eksilerini dikkatlice tartmalıyım.) çıkarımı, Timothy'nin hem olumlu bir yön (çevresel fayda) hem de olumsuz bir yön (batarya problemleri) sunduğu C seçeneğini (\"Well, yes and no. Most of them bought them for environmental reasons, but some complain about problems with the battery.\") işaret eder.",
            illustrationEmoji = "🚗"
        ),

        // Diyalog 3: Egyptian Pyramids & Daily Life Scenes (2022-YDT Soru 24)
        Grade8TestQuestion(
            id = "yks_p_t41_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 41 (2022-2024 YDT Diyalog Tamamlama III)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Andy:\n- Looking at the Pyramids in Egypt, do you think Egyptians were more concerned about death than life?\n\nJean:\n- Well, contrary to what most people believe, I think they were obsessed with life rather than death.\n\nAndy:\n- Why do you think so?\n\nJean:\n- ----\n\n24. Complete the dialogue with the most appropriate option: (2022-YDT)",
            optionA = "Their tombs contain endless ‘daily life’ scenes, depicting individuals working in the fields, making wine, dancing and numerous other daily activities.",
            optionB = "The ancient Egyptians’ attitudes to life and death were heavily influenced by their belief that eternal life could be ensured by a wide range of strategies.",
            optionC = "In ancient Egypt, each individual was considered to comprise not only a physical body but also three other crucial elements.",
            optionD = "Many recent books have made the point that their real concerns lay somewhere between these two extremes.",
            optionE = "Egyptians used to devote most of their time and financial resources to preparations for death more than we would imagine.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Jean'in Mısırlıların ölümden ziyade yaşama takıntılı olduklarını iddia etmesine yönelik kanıtı A seçeneğinde verilmiştir: Mezarlarının tarlalarda çalışan, şarap üreten, dans eden insanları tasvir eden sayısız 'günlük yaşam' sahneleri içermesi bu savı doğrudan destekler.",
            illustrationEmoji = "🏺"
        ),

        // Diyalog 4: Child Miners in Eastern Congo (2022-YDT Soru 25)
        Grade8TestQuestion(
            id = "yks_p_t41_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 41 (2022-2024 YDT Diyalog Tamamlama III)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Instructor:\n- In some areas of eastern Congo, up to 40 per cent of gold miners are children. What do you think about this?\n\nStudent:\n- I believe every child deserves to be treated under caring conditions at schools instead of working as underpaid miners.\n\nInstructor:\n- ----\n\nStudent:\n- I’d promote compulsory education and try to provide free education to all children so that no children would have to work in mines.\n\n25. Complete the dialogue with the most appropriate option: (2022-YDT)",
            optionA = "What would you do to improve their working conditions?",
            optionB = "Why do you think Africa lacks basic needs for children’s education?",
            optionC = "Do you think you can solve this issue by means of international diplomacy?",
            optionD = "Don’t you agree that this problem requires substantial consideration?",
            optionE = "Can you suggest an effective solution to this issue?",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Öğrencinin \"I’d promote compulsory education and try to provide free education to all children...\" (Zorunlu eğitimi teşvik eder ve hiçbir çocuğun madenlerde çalışmak zorunda kalmaması için herkese ücretsiz eğitim sağlamaya çalışırdım.) cevabı, eğitmenin bu soruna etkili bir çözüm önerip öneremeyeceğini sorduğunu (E: \"Can you suggest an effective solution to this issue?\") kanıtlar.",
            illustrationEmoji = "⛏️"
        ),

        // Diyalog 5: Self-Confidence & Blaming Outside Factors (2023-YDT Soru 26)
        Grade8TestQuestion(
            id = "yks_p_t41_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 41 (2022-2024 YDT Diyalog Tamamlama III)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Patient:\n- I have totally lost my self-confidence because of my failures at work. I feel rejected and isolated.\n\nPsychologist:\n- You shouldn’t be too hard on yourself. Your problems might be related to the organisation you work for, not your character or job performance.\n\nPatient:\n- ----\n\nPsychologist:\n- Well, if you want to grow in confidence you need to change your perspective and focus on your strengths rather than what others think about you.\n\n26. Complete the dialogue with the most appropriate option: (2023-YDT)",
            optionA = "I really don’t understand why most of my colleagues burden me with their responsibilities.",
            optionB = "I always prioritise my own good when it comes to relations at work.",
            optionC = "This is the problem. I always tend to blame myself, not outside factors.",
            optionD = "In fact, some organisations arrange seminars to help their employees work more effectively.",
            optionE = "I sometimes watch a movie or go for a walk to forget about my problems.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Psikoloğun sorunların çalışılan kurumla ilgili olabileceği telkinine karşılık hastanın \"This is the problem. I always tend to blame myself, not outside factors.\" (Sorun da bu. Dış faktörleri değil, her zaman kendimi suçlama eğilimindeyim.) demesi diyaloğu kusursuz bağlar.",
            illustrationEmoji = "🧠"
        ),

        // Diyalog 6: MIT Social Media Lies Research (2023-YDT Soru 27)
        Grade8TestQuestion(
            id = "yks_p_t41_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 41 (2022-2024 YDT Diyalog Tamamlama III)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Josh:\n- I’ve just read an article about a team of researchers at MIT who analysed 126,000 stories posted on social media between 2006 and 2017. They found that lies spread more rapidly and farther than facts.\n\nChristie:\n- ----\n\nJosh:\n- Actually the opposite. The typical person spreading lies tended to have few followers and showed little activity. What made false stories popular was that they tended to be more exciting than the truth.\n\nChristie:\n- Sounds interesting. I’ll remember this the next time I see a story on social media.\n\n27. Complete the dialogue with the most appropriate option: (2023-YDT)",
            optionA = "Do you think the research also explains why so many of us are fooled by lies in the first place?",
            optionB = "So, Mark Twain was right when he said that “A lie travels halfway around the world while the truth is still putting its shoes on,” wasn’t he?",
            optionC = "Can we say that we shouldn’t trust the majority of the stories posted on social media?",
            optionD = "Could it be because lies were being spread by popular social media users?",
            optionE = "Did the researchers compare all those stories posted on social media?",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Josh'un \"Actually the opposite. The typical person spreading lies tended to have few followers...\" (Aslında tam tersi. Yalan yayan tipik kişinin az takipçisi vardı...) yanıtı, Christie'nin yalanların popüler sosyal medya kullanıcıları tarafından yayılıp yayılmadığını sorduğunu (D: \"Could it be because lies were being spread by popular social media users?\") gösterir.",
            illustrationEmoji = "📱"
        ),

        // Diyalog 7: RAM and ROM Differences in Computer Science (2023-YDT Soru 28)
        Grade8TestQuestion(
            id = "yks_p_t41_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 41 (2022-2024 YDT Diyalog Tamamlama III)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Frank:\n- My first test in computer science is on Monday. So, can you summarise memory since you’re the expert?\n\nSue:\n- Sure, just remember the term ‘memory’ is used a bit loosely. A memory unit is the part where information is stored. Technically, it can be either of two things: RAM or ROM.\n\nFrank:\n- ----\n\nSue:\n- RAM stores the programs and data you are using in your current work session. When you turn off your computer, the information in RAM is lost. ROM stores the information your computer needs to perform basic functions and run programs that are built in your computer.\n\nFrank:\n- Thank you.\n\n28. Complete the dialogue with the most appropriate option: (2023-YDT)",
            optionA = "So, RAM and ROM are two kinds of memory, then what do the abbreviations stand for?",
            optionB = "I need to be able to explain them, so what is the difference between RAM and ROM?",
            optionC = "Technically speaking, what are the distinct physical features of these two memory types?",
            optionD = "So, can you briefly describe what happens if a memory unit is used at its limits?",
            optionE = "What difference does it make if I upgrade one of these units with a newer one?",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Sue'nun boşluktan sonra RAM ve ROM'un çalışma şekli ve işlevsel farklarını ayrıntılı anlatması, Frank'in \"I need to be able to explain them, so what is the difference between RAM and ROM?\" (Onları açıklayabilmem gerekiyor, peki RAM ve ROM arasındaki fark nedir?) sorusunu yönelttiğini gösterir.",
            illustrationEmoji = "💾"
        ),

        // Diyalog 8: Yuncheng Salt Lake Bright Colors (2023-YDT Soru 29)
        Grade8TestQuestion(
            id = "yks_p_t41_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 41 (2022-2024 YDT Diyalog Tamamlama III)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Amy:\n- Have you seen the photo of the Yuncheng Salt Lake in this week’s magazine? It’s gorgeous!\n\nPam:\n- Nope. What makes it so beautiful?\n\nAmy:\n- ----\n\nPam:\n- How’s that possible? How can it have such an effect on the lake?\n\nAmy:\n- Actually, as the weather warms up, different microorganisms flourish in different parts of the lake, each giving the water its own distinctive shade.\n\n29. Complete the dialogue with the most appropriate option: (2023-YDT)",
            optionA = "The water is brightly coloured due to high temperatures in the region.",
            optionB = "In fact, it is the third biggest sodium sulphate lake in the world.",
            optionC = "The weather in that region is so hot that tourists hardly come to stay there.",
            optionD = "Humans have been harvesting salt in this lake for 4,000 years.",
            optionE = "It is in the Shanxi province of northern China– known as the Dead Sea of China.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Pam'in \"How’s that possible? How can it have such an effect on the lake?\" ve ardından Amy'nin sıcaklıkla mikroorganizmaların farklı tonlar oluşturduğunu açıklaması, boşlukta yüksek sıcaklıklar nedeniyle suyun parlak renklere büründüğünün belirtildiği A seçeneğini (\"The water is brightly coloured due to high temperatures in the region.\") gerektirir.",
            illustrationEmoji = "🏞️"
        ),

        // Diyalog 9: Grocery Shopping on Empty Stomachs (2023-YDT Soru 30)
        Grade8TestQuestion(
            id = "yks_p_t41_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 41 (2022-2024 YDT Diyalog Tamamlama III)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Pauline:\n- Every time I go grocery shopping, I end up buying far more than I intend or need to.\n\nJill:\n- So do I. But I finally found the exact reason: It’s our empty stomachs that are to blame.\n\nPauline:\n- ----\n\nJill:\n- Eating some fruit or nuts before heading to the store might help. Then, going shopping will be much easier to keep in check.\n\n30. Complete the dialogue with the most appropriate option: (2023-YDT)",
            optionA = "It’s not only the hunger that plays a role, adverts can have a big influence on our decisions while shopping.",
            optionB = "The same goes for shopping on the Internet. I also feel like buying clothes that I don’t need when I do online shopping.",
            optionC = "For me, it’s not the case. There are too many alternatives offered at stores, so the diverse choices make me buy more.",
            optionD = "I think you’re completely right because so much of what’s available looks extra-tempting when I’m hungry.",
            optionE = "But I often tend to buy cakes and biscuits even when I’m not hungry. Their attractive packaging and delicious taste always get me.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Jill'in boşluktan sonra \"Eating some fruit or nuts before heading to the store might help.\" tavsiyesinde bulunması, Pauline'in açken her şeyin ekstra cazip göründüğünü söyleyerek Jill'e tamamen katıldığı D seçeneğiyle (\"I think you’re completely right because so much of what’s available looks extra-tempting when I’m hungry.\") örtüşür.",
            illustrationEmoji = "🛒"
        ),

        // Diyalog 10: Sister Health & Psychological Burdens (2024-YDT Soru 31)
        Grade8TestQuestion(
            id = "yks_p_t41_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 41 (2022-2024 YDT Diyalog Tamamlama III)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Louise:\n- These days, my sister is always saying that she doesn’t feel healthy and energetic, but she isn’t ill or doesn’t suffer from a particular disease.\n\nKate:\n- ----\n\nLouise:\n- So you say factors like high stress and heavy workload might cause her to feel less vigorous.\n\nKate:\n- Exactly! Your sister may be in need of emotional support to overcome her problems, and this could be why she always says she doesn’t feel good.\n\n31. Complete the dialogue with the most appropriate option: (2024-YDT)",
            optionA = "When people get to certain ages, their physical strength may decline and they may not be willing to take part in certain activities.",
            optionB = "I think you should observe her behaviours carefully because symptoms like gloomy mood and lack of enthusiasm are associated with depression.",
            optionC = "Well, you know health doesn’t only mean being free from physical conditions, but it also involves mental and spiritual well-being. You seem to ignore psychological burdens.",
            optionD = "Actually, she might be pretending this way so that you can spare enough time for her and better understand her feelings.",
            optionE = "To enjoy good health and boost her energy, she can do regular exercise and practise meditation. They will certainly increase her physical and mental resilience.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Louise'in \"So you say factors like high stress and heavy workload might cause her to feel less vigorous.\" özetlemesi, Kate'in sağlığın yalnızca fiziksel olmaktan ibaret olmadığını ve psikolojik yüklerin göz ardı edilmemesi gerektiğini belirttiği C seçeneğini (\"Well, you know health doesn’t only mean being free from physical conditions, but it also involves mental and spiritual well-being. You seem to ignore psychological burdens.\") doğrular.",
            illustrationEmoji = "🧘"
        )
    )

    // --- TEST 42: 2024-2026 YDT Diyalog Tamamlama IV (Sorular 32 - 41) ---
    val test42Questions: List<Grade8TestQuestion> = listOf(
        // Diyalog 1: Bedroom Night Light & Diabetes (2024-YDT Soru 32)
        Grade8TestQuestion(
            id = "yks_p_t42_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 42 (2024-2026 YDT Diyalog Tamamlama IV)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Daisy:\n- Did you know that keeping that small bulb on during the night in your bedroom negatively affects your health?\n\nJohn:\n- No, I don’t buy into that story as I love having some light all night long even while sleeping. It may at most cause some difficulty while falling asleep.\n\nDaisy:\n- You’ll be surprised when you learn about a new research report on the use of light during the night.\n\nJohn:\n- ----\n\nDaisy:\n- Well, researchers claim that people who sleep with a light on in their bedroom are more likely to be overweight or have type 2 diabetes.\n\n32. Complete the dialogue with the most appropriate option: (2024-YDT)",
            optionA = "Do you imply that my fear of the dark keeps me from turning the light off?",
            optionB = "Don’t you think having a light on can make you feel more secure?",
            optionC = "Should I always turn the light off and clear my mind to have an uninterrupted sleep?",
            optionD = "Do you know any strategies to cope with its side effects?",
            optionE = "Do you mean that it’s not as innocent as I assume it to be?",
            correctOption = "E",
            explanation = "Doğru Cevap: E. John başlangıçta gece lambasının en fazla uykuya dalmayı zorlaştırabileceğini (zararsız/masum olduğunu) düşünmüştür. Daisy'nin şaşıracağını söylemesi üzerine John'un \"Do you mean that it’s not as innocent as I assume it to be?\" (Sandığım kadar masum olmadığını mı söylemek istiyorsun?) diye sorması ve Daisy'nin aşırı kilo ve tip 2 diyabet riskini açıklamasıyla mükemmel bir akış sağlanır.",
            illustrationEmoji = "💡"
        ),

        // Diyalog 2: Bats Communication Over Food (2024-YDT Soru 33)
        Grade8TestQuestion(
            id = "yks_p_t42_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 42 (2024-2026 YDT Diyalog Tamamlama IV)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Richard:\n- Last night, I watched a documentary about how researchers decipher the sounds bats use to communicate.\n\nLaura:\n- ----\n\nRichard:\n- They claim that the majority of bat interactions are over food.\n\nLaura:\n- Actually, this isn’t very surprising, because food is the basic requirement of all living beings.\n\n33. Complete the dialogue with the most appropriate option: (2024-YDT)",
            optionA = "How accurately can they interpret the sounds bats produce?",
            optionB = "Most animals produce sounds when they feel threatened, don’t they?",
            optionC = "That sounds interesting! What’s the most striking thing they’ve found?",
            optionD = "Do they use sophisticated devices to identify the sounds bats make?",
            optionE = "Does it report that bats also make sounds to entertain themselves?",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Richard'ın boşluktan sonra araştırmacıların en temel iddiasını (\"They claim that the majority of bat interactions are over food.\") aktarması, Laura'nın en çarpıcı bulgunun ne olduğunu sorduğu C seçeneğini (\"That sounds interesting! What’s the most striking thing they’ve found?\") doğrular.",
            illustrationEmoji = "🦇"
        ),

        // Diyalog 3: Ants Walking in a Line & Scent Trails (2024-YDT Soru 34)
        Grade8TestQuestion(
            id = "yks_p_t42_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 42 (2024-2026 YDT Diyalog Tamamlama IV)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Matthew:\n- Back to our homework, do you know why ants walk in a line?\n\nRussell:\n- Well, they rely heavily on chemical scents, which are called pheromones. The tips of their antennae transmit the pheromones, guiding other ants to or from the desired destination.\n\nMatthew:\n- ----\n\nRussell:\n- Exactly! The scents ants give off have many other functions besides helping to identify locations, like signalling the presence of predators to defend their territories.\n\n34. Complete the dialogue with the most appropriate option: (2024-YDT)",
            optionA = "I see. I’ve also heard that wasps and moths are among the social insects that live in colonies as ants do.",
            optionB = "They look highly organised when they’re on the march, but it seems they just use their antennae to work as a team.",
            optionC = "So you mean they form specific scent trails and follow them to reach food sources or nest sites.",
            optionD = "Actually, I know that pheromones have been studied most intensively in insects and mice.",
            optionE = "Some ant species follow a straight path while others move in a series of zigzags. This must be due to the factors other than scents, such as land surface.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Matthew'nun \"So you mean they form specific scent trails and follow them to reach food sources or nest sites.\" (Yani belirli koku izleri oluşturduklarını ve besin kaynaklarına ya da yuvalarına ulaşmak için bu izleri takip ettiklerini mi söylüyorsun?) çıkarımına Russell \"Exactly!\" diyerek kokuların diğer işlevlerini eklemiştir.",
            illustrationEmoji = "🐜"
        ),

        // Diyalog 4: Frontiers and Challenges in Microscopy (2024-YDT Soru 35)
        Grade8TestQuestion(
            id = "yks_p_t42_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 42 (2024-2026 YDT Diyalog Tamamlama IV)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Journalist:\n- So, you’ve earned several awards for your photos with stunning images of the microscopic world. Can you tell us what the state of microscopy was when you started in the late 1970s?\n\nResearcher:\n- Techniques and instruments were similar to those used for decades. We shot everything on film since there were few computers and no digital cameras.\n\nJournalist:\n- ----\n\nResearcher:\n- There is a need to improve our ability to image scales between macro and micro. For example, imaging the structure of the brain, all the way down to the individual proteins. Currently, there’s no way to continuously image that entire range.\n\n35. Complete the dialogue with the most appropriate option: (2024-YDT)",
            optionA = "Can you discuss some of the breakthroughs in the last four decades?",
            optionB = "Could you also talk about some of the challenges you are facing now?",
            optionC = "Have you ever tried collaborating with other microscopy researchers?",
            optionD = "Would you please give examples of the images that earned you prestigious awards?",
            optionE = "How do you take such technical photos that are also aesthetically appealing?",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Araştırmacının şu anda makro ile mikro arasındaki ölçekleri kesintisiz görüntüleyemediklerini ve bu alanda karşılaşılan zorlukları ve gereksinimleri anlatması, gazetecinin \"Could you also talk about some of the challenges you are facing now?\" sorusuyla tam olarak örtüşür.",
            illustrationEmoji = "🔬"
        ),

        // Diyalog 5: UK Carbon Footprint Labelling (2025-YDT Soru 36)
        Grade8TestQuestion(
            id = "yks_p_t42_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 42 (2024-2026 YDT Diyalog Tamamlama IV)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Annie:\n- Britain wants to lower its carbon footprint by imposing strict rules on product labelling. In fact, they’re planning to enforce footprint labelling on packages.\n\nClive:\n- Do you mean they’ll put labels on products showing the item on a scale of carbon footprint?\n\nAnnie:\n- Exactly! They’re trying to encourage the consumption of local produce and not of items like bananas and mangos imported from tropical countries, which are high on the scale.\n\nClive:\n- ----\n\nAnnie:\n- Absolutely! It seems like a slight change, but I believe it’ll raise environmental awareness and change public perception, maybe implicitly but profoundly.\n\n36. Complete the dialogue with the most appropriate option: (2025-YDT)",
            optionA = "Don’t you think such regulations fall short of expectations in practice? Instead, there must be stronger restrictions on imported products.",
            optionB = "The negative effects of global warming have already alarmed people, but most of them still don’t take any action. How can people remain so indifferent?",
            optionC = "Do you believe this will really address the concerns about the environment? You know we’ve already reached the critical threshold in terms of carbon emissions.",
            optionD = "A similar practice is on the rise now. People go vegan to reduce their carbon footprint, but the production of soy beans used in most vegan products is shown to cause deforestation.",
            optionE = "It’s difficult to discern the difference this regulation has made to the environment. I don’t think it’s been effective in changing people’s habits.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Clive'ın \"Do you believe this will really address the concerns about the environment?\" (Bunun gerçekten çevreye yönelik endişelere çare olacağına inanıyor musun?) sorusuna Annie'nin \"Absolutely! It seems like a slight change, but I believe it’ll raise environmental awareness...\" (Kesinlikle! Küçük bir değişiklik gibi görünüyor ama çevre bilincini artıracağına inanıyorum...) cevabını vermesi diyaloğun anlam akışını sağlar.",
            illustrationEmoji = "🏷️"
        ),

        // Diyalog 6: Ancient Egyptian Inventions Beyond Pyramids (2025-YDT Soru 37)
        Grade8TestQuestion(
            id = "yks_p_t42_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 42 (2024-2026 YDT Diyalog Tamamlama IV)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Student:\n- We all know that the pyramids ancient Egyptians built are absolutely marvellous.\n\nProfessor:\n- ----\n\nStudent:\n- What do you mean?\n\nProfessor:\n- Well, with their particular fascination with science and technology, ancient Egyptians came up with important inventions such as the calendar and the door lock, which are still used today.\n\nStudent:\n- Oh, that makes sense. We probably wouldn’t use these things today had it not been for ancient Egyptians.\n\n37. Complete the dialogue with the most appropriate option: (2025-YDT)",
            optionA = "Well, the advanced nature of the pyramids indicates that ancient Egyptians excelled in architecture.",
            optionB = "When we examine them closely, we can see that their innovations combined form and function in extraordinary ways, as in the case of the pyramids.",
            optionC = "In fact, ancient Egyptians were a great model for the scientists in the Western World, who also made big discoveries.",
            optionD = "Actually, they pulled together the real and the ideal in their culture in order to create remarkable works of art.",
            optionE = "They shouldn’t be the only great achievement of ancient Egyptians that’s appreciated in the modern world.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Profesörün takvim ve kapı kilidi gibi bugün hala kullanılan diğer icatları anlatması, piramitlerin takdir edilen tek büyük başarı olmaması gerektiğini söylediği E seçeneğini (\"They shouldn’t be the only great achievement of ancient Egyptians that’s appreciated in the modern world.\") doğrular.",
            illustrationEmoji = "📅"
        ),

        // Diyalog 7: Selfish Reasons for Lying (2025-YDT Soru 38)
        Grade8TestQuestion(
            id = "yks_p_t42_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 42 (2024-2026 YDT Diyalog Tamamlama IV)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Stacy:\n- I’ve read an interesting article about reasons for lying.\n\nJill:\n- Oh, really? Can you mention some of them?\n\nStacy:\n- Well, most lies are told for selfish reasons, such as covering up an act of crime, gaining an economic advantage, or seeking acceptance.\n\nJill:\n- ----\n\nStacy:\n- This is exactly what the article aims to reveal.\n\n38. Complete the dialogue with the most appropriate option: (2025-YDT)",
            optionA = "So, can we say that lies are told when the truth poses an obstacle to the realisation of personal ambitions?",
            optionB = "Do you mean that lies are also told to protect the feelings of others and maintain social politeness?",
            optionC = "Why do they ignore that there are individual differences in how often lies are told?",
            optionD = "Is it true that deliberate or obvious lies can be as excusable as little white lies?",
            optionE = "Do you think that lying is an unfavourable personality trait or a basic strategy that everybody can use?",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Stacy'nin \"This is exactly what the article aims to reveal.\" (Makalenin ortaya koymayı amaçladığı şey tam da budur.) onayı, Jill'in gerçeğin kişisel hırsların gerçekleşmesine engel teşkil ettiği durumlarda yalan söylendiğini özetlediği A seçeneğini (\"So, can we say that lies are told when the truth poses an obstacle to the realisation of personal ambitions?\") destekler.",
            illustrationEmoji = "🎭"
        ),

        // Diyalog 8: Classic Novels & Social Inequality (2025-YDT Soru 39)
        Grade8TestQuestion(
            id = "yks_p_t42_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 42 (2024-2026 YDT Diyalog Tamamlama IV)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Paul:\n- Do you prefer reading classic novels that explore themes like social inequality?\n\nCarole:\n- ----\n\nPaul:\n- Yeah, they provide an insight into the social norms of their time and how different social classes were treated.\n\nCarole:\n- It’s amazing to see that literature can help us better understand contemporary social issues by delving into those of the past.\n\n39. Complete the dialogue with the most appropriate option: (2025-YDT)",
            optionA = "I believe their authors may have focused on social inequality to instil a more humanistic viewpoint into the readers.",
            optionB = "To be honest, I always find it hard to rightly criticise novels that feature class divisions and social conflicts.",
            optionC = "Sure! Such novels reveal a lot about the sharp class distinctions and their social impacts.",
            optionD = "Definitely! But I wonder if modern literature still addresses the same social problems in the same way.",
            optionE = "Well, I can say that most of those novels were centred around romance rather than social issues.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Paul'ün bu romanların sınıfların nasıl muamele gördüğünü anlamaya katkısını vurgulaması, Carole'ın bu tür romanların keskin sınıf ayrımlarını ve sosyal etkilerini çok iyi ortaya koyduğunu belirttiği C seçeneğini (\"Sure! Such novels reveal a lot about the sharp class distinctions and their social impacts.\") takip eder.",
            illustrationEmoji = "📖"
        ),

        // Diyalog 9: Geometry in Primary Grades Beyond 2D Shapes (2025-YDT Soru 40)
        Grade8TestQuestion(
            id = "yks_p_t42_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 42 (2024-2026 YDT Diyalog Tamamlama IV)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Interviewer:\n- In your book, you promote the introduction of geometry in the primary grade levels. Can children so young really be expected to understand such difficult concepts?\n\nAuthor:\n- It’s important to realise that children develop intuitions about geometric shapes and their characteristics during their early explorations of their environment.\n\nInterviewer:\n- ----\n\nAuthor:\n- Not at all, it’s so much more than that. While exploring the objects around them, children can also learn that surfaces can be bumpy or smooth. To add, using boxes and other containers, they can form ideas of space-filling and volume.\n\n40. Complete the dialogue with the most appropriate option: (2025-YDT)",
            optionA = "How can you be sure all children are exposed to such explorations? Not all families foster creative learning at home.",
            optionB = "Then, your book can provide assistance to teachers in explaining advanced geometric terms. Right?",
            optionC = "Really? Are you referring to the simple recognition of two-dimensional shapes like triangles, squares, and circles?",
            optionD = "Well, that’s interesting. Do you think that toys should be cleverly designed so that children begin learning geometry?",
            optionE = "How exciting! What would you recommend parents if they want to encourage their children to develop these skills?",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Yazarın \"Not at all, it’s so much more than that.\" (Hiç de değil, bundan çok daha fazlası...) diyerek yüzeylerin engebeli/pürüzsüz olması ve hacim kavramlarını örneklendirmesi, röportajcının sadece üçgen, kare gibi iki boyutlu basit şekillerin tanınmasını mı kastettiğini sorduğu C seçeneğini (\"Really? Are you referring to the simple recognition of two-dimensional shapes like triangles, squares, and circles?\") doğrular.",
            illustrationEmoji = "📐"
        ),

        // Diyalog 10: The 'Scary Hour' for Productivity (2026-YDT Soru 41)
        Grade8TestQuestion(
            id = "yks_p_t42_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 42 (2024-2026 YDT Diyalog Tamamlama IV)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Harry:\n- I have so much stuff to get done today. I don’t even know where to start.\n\nTaylor:\n- Oh, you should do what I do. I have what I call a ‘scary hour’ each day, because I’ve found that leaning into that dread actually helps me get tasks done.\n\nHarry:\n- Scary hour? What is that?\n\nTaylor:\n- Well, it’s a scheduled one-hour period devoted to tackling my chores for the day. I mean, since we’re used to showing up for what’s on our calendars, I block out time each day for things like tidying up.\n\nHarry:\n- ----\n\nTaylor:\n- Certainly. Some prefer it in the afternoon, or some start after their morning cup of coffee, it’s up to their choices.\n\n41. Complete the dialogue with the most appropriate option: (2026-YDT)",
            optionA = "So, I guess it’s important to plan this hour for when you’re likely to have the energy to make it work, right?",
            optionB = "You have a point, but it hardly makes sense when you can’t carve out time to do such boring tasks.",
            optionC = "In theory that sounds great, but I really wonder if one hour is enough to get all of the day’s tasks crossed off the list.",
            optionD = "And I assume you make sure your calendar alerts are turned on so you’ll be reminded about your scary hour?",
            optionE = "That’s a really great idea. In fact, having a clear end point must really help make it feel like it’s not endless.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Taylor'ın \"Certainly. Some prefer it in the afternoon, or some start after their morning cup of coffee, it’s up to their choices.\" (Kesinlikle. Bazıları öğleden sonrayı tercih eder, bazıları sabah kahvelerinden sonra başlar...) cevabı, Harry'nin bu saatin enerjinin en yüksek olduğu zamana göre planlanmasının önemine değindiği A seçeneğini (\"So, I guess it’s important to plan this hour for when you’re likely to have the energy to make it work, right?\") doğrular.",
            illustrationEmoji = "⏳"
        )
    )
}
