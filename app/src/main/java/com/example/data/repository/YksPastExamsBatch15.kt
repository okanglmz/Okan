package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch15 contains Batch 15 of official YKS/YDT past exam questions.
 * - Test 43: Questions 42 - 45 & 1 - 6 (2026-YDT Diyalog V & 2018-2019 YDT Anlamca En Yakın Cümle / Restatement I)
 * - Test 44: Questions 7 - 16 (2019-2021 YDT Anlamca En Yakın Cümle / Restatement II)
 * - Test 45: Questions 17 - 26 (2021-2023 YDT Anlamca En Yakın Cümle / Restatement III)
 */
object YksPastExamsBatch15 {

    private const val DIALOGUE_PROMPT = "Karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz."
    private const val RESTATEMENT_PROMPT = "Verilen cümleye anlamca en yakın cümleyi bulunuz."

    // --- TEST 43: 2026 YDT Diyalog V & 2018-2019 YDT Restatement I (Sorular 42 - 45 & 1 - 6) ---
    val test43Questions: List<Grade8TestQuestion> = listOf(
        // Diyalog 1: European Red Foxes & Adaptability (2026-YDT Soru 42)
        Grade8TestQuestion(
            id = "yks_p_t43_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 43 (2026 Diyalog V & 2018-2019 Restatement I)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Professor:\n- European red foxes live throughout much of western Europe, Asia, North Africa, and even in Australia, where Europeans brought them in the mid-1800s for sports hunting. So, they evolved to hunt in a lot of different habitats.\n\nStudent:\n- ----\n\nProfessor:\n- Exactly, foxes’ flexible digestive system absorbs nutrients from foods that predators with more specialised diets can’t. These foxes even swim for their meal, crossing rivers to catch fish.\n\nStudent:\n- That’s interesting! Their versatility makes them highly skilled hunters, which explains why they pose such a strong threat to local wildlife.\n\n42. Complete the dialogue with the most appropriate option: (2026-YDT)",
            optionA = "Given their massive global spread, does that mean they are able to adapt their diet across so many different places?",
            optionB = "To be successful in so many places they must work together in groups while searching for food, mustn’t they?",
            optionC = "In all these different places, do they hunt mainly at dawn and dusk when their prey sleep, or during the day?",
            optionD = "Can they swim underwater as well to hunt their unsuspecting prey?",
            optionE = "Are they still being used only for sports hunting in the regions you’ve mentioned?",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Profesörün boşluktan sonra \"Exactly, foxes’ flexible digestive system absorbs nutrients from foods that predators with more specialised diets can’t...\" (Kesinlikle, tilkilerin esnek sindirim sistemi, daha özel beslenen yırtıcıların alamayacağı besinleri emer...) cevabı, öğrencinin bu kadar geniş coğrafyada beslenme alışkanlıklarını uyarlayabildiklerini soran A seçeneğini (\"Given their massive global spread, does that mean they are able to adapt their diet across so many different places?\") doğrular.",
            illustrationEmoji = "🦊"
        ),

        // Diyalog 2: Online Courses & Self-Discipline (2026-YDT Soru 43)
        Grade8TestQuestion(
            id = "yks_p_t43_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 43 (2026 Diyalog V & 2018-2019 Restatement I)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Robert:\n- Many universities have increased their reliance on online courses, but student engagement often seems lower compared to traditional classrooms.\n\nElizabeth:\n- That’s a common observation. One key factor is that online environments require more self-discipline, as students are not physically present in a structured setting.\n\nRobert:\n- ----\n\nElizabeth:\n- Precisely. When learners aren’t guided by a fixed classroom routine, they must actively manage their own time and motivation. Without sufficient self-regulation, it becomes easier for students to lose focus or disengage from the material.\n\n43. Complete the dialogue with the most appropriate option: (2026-YDT)",
            optionA = "Does this suggest that online courses are inherently less dialogic, irrespective of how they are designed?",
            optionB = "It seems that technological limitations might also play a significant role in reducing student participation, doesn’t it?",
            optionC = "Then trainers need to focus their attention on only highly motivated students, right?",
            optionD = "Could the lower engagement simply be related to the lack of direct interaction among students?",
            optionE = "I think the issue mainly stems from students’ difficulty in maintaining consistent study habits without external structure. Is it correct?",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Elizabeth'in \"Precisely. When learners aren’t guided by a fixed classroom routine, they must actively manage their own time and motivation.\" (Aynen öyle. Öğrenciler sabit bir sınıf rutiniyle yönlendirilmediğinde, kendi zamanlarını ve motivasyonlarını kendileri yönetmelidir.) onayı, Robert'ın sorunun öğrencilerin dış yapı olmadan tutarlı çalışma alışkanlıklarını korumadaki zorluğundan kaynaklandığını belirttiği E seçeneğini (\"I think the issue mainly stems from students’ difficulty in maintaining consistent study habits without external structure. Is it correct?\") işaret eder.",
            illustrationEmoji = "💻"
        ),

        // Diyalog 3: Bullfighting & Cape Movement (2026-YDT Soru 44)
        Grade8TestQuestion(
            id = "yks_p_t43_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 43 (2026 Diyalog V & 2018-2019 Restatement I)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Ander:\n- Many people believe that the colour red makes bulls angry. Is this really true?\n\nMarco:\n- Well, the reality is that it’s not the colour that makes a bull angry. In the bullring, for example, it’s the movement of the cape and the constant taunting from the matador.\n\nAnder:\n- ----\n\nMarco:\n- Yes, it wouldn’t care about red, green, or blue. In fact, it may surprise you that red looks just the same as yellow to a bull.\n\n44. Complete the dialogue with the most appropriate option: (2026-YDT)",
            optionA = "Actually, I’ve heard that bullfighting is quite controversial as some consider it inhumane.",
            optionB = "Oh, I guess a threatened bull would attack you regardless of the colours you show.",
            optionC = "So, the bull sees it as an attack to its dominance over the area, right?",
            optionD = "But there’s the old saying about seeing red when someone’s angry. Isn’t it connected?",
            optionE = "True, and I’ve heard that most mammals, including cattle, see only blue and yellow.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Marco'nun \"Yes, it wouldn’t care about red, green, or blue.\" (Evet; kırmızı, yeşil ya da mavi fark etmez.) yanıtı, Ander'ın hangi rengi gösterirsen göster tehdit altındaki bir boğanın yine de saldıracağını tahmin ettiği B seçeneğini (\"Oh, I guess a threatened bull would attack you regardless of the colours you show.\") doğrular.",
            illustrationEmoji = "🐂"
        ),

        // Diyalog 4: Optimism & Balance (2026-YDT Soru 45)
        Grade8TestQuestion(
            id = "yks_p_t43_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 43 (2026 Diyalog V & 2018-2019 Restatement I)",
            promptText = DIALOGUE_PROMPT,
            questionText = "Ariana:\n- Recently, I started trying to focus more on positive things in my life, rather than the negative ones.\n\nEdward:\n- Oh, that’s a great idea. But you should be careful, too.\n\nAriana:\n- Be careful? Why would I need to be cautious about being grateful and focusing my energy on what’s good?\n\nEdward:\n- ----\n\nAriana:\n- Yeah, I guess you’re right. It’s definitely important to keep a good balance between them.\n\n45. Complete the dialogue with the most appropriate option: (2026-YDT)",
            optionA = "Being overly optimistic may lead us to ignore the unfavourable situations in our lives, which might prevent us from dealing with them.",
            optionB = "I wish I were as optimistic as you’re. My mind is usually busy with negative thoughts.",
            optionC = "Well, I recently read that being pessimistic at first was a survival strategy for our ancestors, who had to be alert all the time.",
            optionD = "Of course. As long as you think this is what’s good for you, you should keep investing your energy in making yourself happy.",
            optionE = "Please don’t get me wrong. But I believe we can’t control the things in our life, so it’s better to let go.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Ariana'nın son cümlesindeki \"It’s definitely important to keep a good balance between them.\" (İkisi arasında iyi bir denge tutturmak kesinlikle önemli.) ifadesi, Edward'ın aşırı iyimser olmanın hayattaki olumsuzlukları görmezden gelmeye ve onlarla mücadele etmeyi engellemeye yol açabileceğini belirttiği A seçeneğiyle (\"Being overly optimistic may lead us to ignore the unfavourable situations in our lives...\") örtüşür.",
            illustrationEmoji = "⚖️"
        ),

        // Restatement 1: Eating Healthily (2018-YDT Soru 1)
        Grade8TestQuestion(
            id = "yks_p_t43_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 43 (2026 Diyalog V & 2018-2019 Restatement I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Eating healthily does not mean obsessing about the features of the specific nutrients in a meal, nor following the latest trends.\n\n1. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2018-YDT)",
            optionA = "Both the features of the particular nutrients in a meal and the most recent fashion should be continually followed to eat healthily.",
            optionB = "A healthy diet does not require us to think too much about the features of the specific nutrients in a meal but it does require an awareness of the recent trends.",
            optionC = "Being obsessed about the qualities of the particular nutrients in a meal and also following the latest trends do not help someone have a healthy diet.",
            optionD = "One does not need to be too interested in the features of the specific nutrients in a meal but needs to follow the most recent fashion.",
            optionE = "People who are not obsessed with the most recent trends and the qualities of some nutrients in a meal should achieve a healthy diet.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Orijinal cümlede sağlıklı beslenmenin ne bir öğündeki belirli besinlerin özelliklerine takıntılı olmak ne de en son trendleri takip etmek anlamına gelmediği ifade edilmiştir. C seçeneği \"Being obsessed about the qualities of the particular nutrients in a meal and also following the latest trends do not help someone have a healthy diet.\" diyerek bu iki durumun da sağlıklı beslenmeye katkı sağlamadığını aynı anlamla ifade eder.",
            illustrationEmoji = "🥗"
        ),

        // Restatement 2: Salvador's Carnival (2018-YDT Soru 2)
        Grade8TestQuestion(
            id = "yks_p_t43_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 43 (2026 Diyalog V & 2018-2019 Restatement I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Officially the biggest street party on the planet, Salvador’s awesome Carnival offers greater participation and much more fun than its more famous counterpart in Rio.\n\n2. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2018-YDT)",
            optionA = "Despite being more famous, Rio’s street party is just as large and fun, and it offers as much participation as the amazing Carnival held in Salvador, which is officially the largest on the planet.",
            optionB = "Salvador’s amazing Carnival is officially the largest street party on the planet, and even though it is not as well-known as the one in Rio, it allows for greater attendance and is much more enjoyable.",
            optionC = "Salvador has an amazing party named Carnival, similar to the famous one in Rio, although it is officially much bigger and can allow for just as much fun and participation as the one in Rio.",
            optionD = "As it is officially the biggest street party on the planet, the Carnival in Salvador is more famous than the one in Rio and offers a higher degree of participation and fun for all participants.",
            optionE = "The most famous party happens in Rio, which is the biggest street party on the planet, and it offers greater participation and just as much fun as the Carnival in Salvador.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Orijinal cümlede Salvador Karnavalı'nın gezegendeki en büyük sokak partisi olduğu ve Rio'daki daha ünlü benzerinden daha fazla katılım ve eğlence sunduğu belirtilir. B seçeneğinde \"Salvador’s amazing Carnival is officially the largest street party on the planet, and even though it is not as well-known as the one in Rio, it allows for greater attendance and is much more enjoyable.\" denilerek tüm anlam unsurları kusursuz biçimde korunmuştur.",
            illustrationEmoji = "🎉"
        ),

        // Restatement 3: Fossil Etymology and Discovery (2018-YDT Soru 3)
        Grade8TestQuestion(
            id = "yks_p_t43_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 43 (2026 Diyalog V & 2018-2019 Restatement I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "The word ‘fossil’ comes from the Latin word fossilis, meaning ‘dug up’, and that is how some fossils are discovered, although most are exposed by erosion.\n\n3. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2018-YDT)",
            optionA = "Despite the fact that the word ‘fossil’ is derived from the Latin fossilis, which has the meaning ‘dug up’, not all fossils are discovered that way as they mostly appear due to erosion.",
            optionB = "The word ‘fossil’ which originated from the Latin word fossilis, means ‘dug up’ but the way that most of them are discovered is through their appearance after erosion.",
            optionC = "Unlike the ones that are discovered after appearing due to erosion, ‘fossils ’ are ‘dug up’, as the meaning of the Latin word fossilis suggests.",
            optionD = "The word ‘fossil’ is derived from the Latin word fossilis and it means being ‘dug up’ instead of being discovered after having emerged due to erosion.",
            optionE = "Fossilis, which is the Latin origin of the word ‘fossil’, means discovered either when it is ‘dug up’ or emerged as a result of erosion.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Cümlede fosil sözcüğünün kazılıp çıkarılmış anlamına gelmesine ve bazılarının böyle bulunmasına karşın çoğunun erozyonla açığa çıktığı belirtilir. A seçeneğindeki \"not all fossils are discovered that way as they mostly appear due to erosion\" ifadesi orijinal cümlenin anlamını tam olarak karşılar.",
            illustrationEmoji = "🦴"
        ),

        // Restatement 4: Tourist Numbers and Activities (2018-YDT Soru 4)
        Grade8TestQuestion(
            id = "yks_p_t43_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 43 (2026 Diyalog V & 2018-2019 Restatement I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "As tourist numbers increase around the world, so do the types of activities they choose to undertake during their trip.\n\n4. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2018-YDT)",
            optionA = "Tourists can now participate in a wide range of activities during their trip, which has boosted their numbers throughout the world.",
            optionB = "Tourists have been increasing in number throughout the world, and accordingly, the activities they prefer to do during their trip are more varied.",
            optionC = "The large variety of activities that people want to take part in during their trip has dramatically increased the number of tourists in many parts of the world.",
            optionD = "Because tourist numbers have been increasing all over the world, activities offered to them during their trip must be increased to meet their needs.",
            optionE = "Tourists, whose numbers are increasing throughout the world, believe that there is a sufficient range of activities to do during their trip.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. 'As... so do...' yapısı paralellik kurar: Turist sayısı arttıkça tercih edilen aktivite türleri de artmaktadır/çeşitlenmektedir. B seçeneğinde \"Tourists have been increasing in number throughout the world, and accordingly, the activities they prefer to do during their trip are more varied.\" denilerek bu sebep-sonuç ve paralellik tam olarak aktarılmıştır.",
            illustrationEmoji = "🧳"
        ),

        // Restatement 5: Growth in Childhood vs Infancy (2018-YDT Soru 5)
        Grade8TestQuestion(
            id = "yks_p_t43_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 43 (2026 Diyalog V & 2018-2019 Restatement I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Growth is more gradual in childhood than in infancy, but this is a time when new skills and knowledge are rapidly acquired.\n\n5. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2018-YDT)",
            optionA = "When compared to infancy, people grow up more slowly throughout their childhood, though they gain new abilities and knowledge fast.",
            optionB = "People get more knowledgable and develop new skills more rapidly in infancy than they do in childhood, when they grow up slowly.",
            optionC = "The pace at which people acquire new abilities and knowledge, and grow up is more gradual in childhood than in infancy.",
            optionD = "People who grow up faster in infancy develop new capabilities and knowledge in a longer period of time in childhood.",
            optionE = "Growing up more slowly in infancy does not necessarily mean that acquiring new skills and knowledge in childhood will be fast.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Cümlede çocuklukta büyümenin bebekliğe göre daha yavaş olduğu, ancak yeni beceri ve bilgilerin hızla kazanıldığı belirtilir. A seçeneği (\"When compared to infancy, people grow up more slowly throughout their childhood, though they gain new abilities and knowledge fast.\") anlamı eksiksiz korur.",
            illustrationEmoji = "🌱"
        ),

        // Restatement 6: Classical Music and Sleep (2019-YDT Soru 6)
        Grade8TestQuestion(
            id = "yks_p_t43_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 43 (2026 Diyalog V & 2018-2019 Restatement I)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "As shown in a study in which young adults became better sleepers after three weeks of listening to classical music at bedtime, music can have a profound effect on our lives.\n\n6. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2019-YDT)",
            optionA = "A study has found out that listening to classical music at bedtime for three weeks helped young adults sleep better, demonstrating how strongly music affects our lives.",
            optionB = "According to the results of a study, young adults should listen to classical music at bedtime for three weeks to increase their sleep quality since music has a deep effect on our lives.",
            optionC = "As proven in a three-week study, bedtime classical music has a significant effect on our lives, particularly helping young adults improve their sleep quality.",
            optionD = "Thanks to the profound effect of classical music, young adults were able to become better sleepers at the end of a study after listening to it at bedtime for three weeks.",
            optionE = "Music can impact our lives to a great extent, as young adults who listened to classical music regularly at bedtime in a study were able to sleep better for three weeks.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Cümlede yatma vaktinde 3 hafta klasik müzik dinleyen genç yetişkinlerin daha iyi uyuduğunu gösteren bir çalışmanın müziğin hayatımız üzerindeki derin etkisini kanıtladığı söylenmektedir. A seçeneği (\"A study has found out that listening to classical music at bedtime for three weeks helped young adults sleep better, demonstrating how strongly music affects our lives.\") cümlenin tam karşılığıdır.",
            illustrationEmoji = "🎶"
        )
    )

    // --- TEST 44: 2019-2021 YDT Restatement II (Sorular 7 - 16) ---
    val test44Questions: List<Grade8TestQuestion> = listOf(
        // Restatement 7: Chinese Dynasties (2019-YDT Soru 7)
        Grade8TestQuestion(
            id = "yks_p_t44_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 44 (2019-2021 YDT Restatement II)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Though dynasties changed over the thousands of years of Chinese history, many of the elements of Chinese life remained the same.\n\n7. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2019-YDT)",
            optionA = "If dynasties had not changed over the thousands of years of Chinese history, all of the elements of Chinese life could have stayed the same.",
            optionB = "Many elements of Chinese life hardly succeeded to continue, while dynasties changed over the thousands of years of Chinese history.",
            optionC = "Chinese history witnessed many changing dynasties over thousands of years, yet many of the elements were preserved in Chinese life.",
            optionD = "Some elements of Chinese life succeeded in staying the same; however, changing dynasties of Chinese history over the thousands of years could have prevented this.",
            optionE = "Due to the changing dynasties over the thousands of years of China’s history, only a few elements of Chinese life faced much change.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Orijinal cümlede binlerce yıllık Çin tarihinde hanedanlar değişse de Çin yaşamının pek çok unsurunun aynı kaldığı söylenmektedir. C seçeneğindeki \"Chinese history witnessed many changing dynasties over thousands of years, yet many of the elements were preserved in Chinese life.\" (Çin tarihi binlerce yıl boyunca birçok değişen hanedanlığa tanık oldu, yine de birçok unsur Çin yaşamında korundu.) ifadesi aynı zıtlık ve anlamı taşır.",
            illustrationEmoji = "🏯"
        ),

        // Restatement 8: Underwater Archaeology (2019-YDT Soru 8)
        Grade8TestQuestion(
            id = "yks_p_t44_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 44 (2019-2021 YDT Restatement II)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Materials found under water are preserved differently from materials found on land, so underwater archaeologists must know how to handle them without destroying the valuable information they reveal.\n\n8. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2019-YDT)",
            optionA = "Underwater archaeologists have to know how to deal with objects found under water and the ones found on land as they can be easily harmed if they do not pay enough attention to them.",
            optionB = "Not to give harm to the precious information they will provide, underwater archaeologists have to preserve objects found under water carefully because they are maintained differently from the ones found on land.",
            optionC = "It is very difficult to protect the objects found under water because, unlike the ones found on land, they can be harmed easily, so underwater archaeologists cannot get enough information.",
            optionD = "Knowing how to get enough information from them, underwater archaeologists show a great deal of effort not to cause harm to the objects found under water which are different from the ones found on land.",
            optionE = "Underwater archaeologists have to know how to deal with objects found under water without damaging the precious information they provide because the way they are kept is different from those found on land.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Cümlede su altında bulunan nesnelerin karadakilerden farklı korunması nedeniyle su altı arkeologlarının bu nesnelerin sağladığı değerli bilgilere zarar vermeden onlara nasıl müdahale edeceklerini bilmeleri gerektiği belirtilmiştir. E seçeneği bu anlamı tam olarak karşılar.",
            illustrationEmoji = "🏺"
        ),

        // Restatement 9: Mutual Understanding (2019-YDT Soru 9)
        Grade8TestQuestion(
            id = "yks_p_t44_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 44 (2019-2021 YDT Restatement II)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Achieving mutual understanding is not a trivial skill because most people are not taught how to communicate effectively.\n\n9. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2019-YDT)",
            optionA = "As most people are not educated in effective communication, mutual understanding is an important trait to possess.",
            optionB = "Effective communication can only be acquired when people are educated, as it is considered by many people an important skill for mutual understanding.",
            optionC = "Most people still think that mutual understanding is an insignificant trait even if they are taught how to communicate effectively.",
            optionD = "Effective communication is the key to achieving mutual understanding, but a great number of people need some training on it.",
            optionE = "It is a good idea to teach people how to communicate effectively because they are usually not good at demonstrating mutual understanding.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Cümlede çoğu insana etkili iletişim öğretilmediği için karşılıklı anlayışa ulaşmanın önemsiz/sıradan bir beceri olmadığı (yani önemli bir nitelik olduğu) ifade edilmiştir. A seçeneği (\"As most people are not educated in effective communication, mutual understanding is an important trait to possess.\") bu sebep-sonuç ilişkisini net olarak verir.",
            illustrationEmoji = "🤝"
        ),

        // Restatement 10: Reusing Car Parts (2019-YDT Soru 10)
        Grade8TestQuestion(
            id = "yks_p_t44_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 44 (2019-2021 YDT Restatement II)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Car makers are looking for ways of reusing metal and plastic parts instead of throwing them away when a car is scrapped.\n\n10. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2019-YDT)",
            optionA = "It is essential for car manufacturers to make use of metal and plastic parts from old cars before their total removal.",
            optionB = "Metal and plastic parts from unused cars should be taken advantage of, according to car manufacturers.",
            optionC = "Before cars are disposed of, all their parts, whether metal or plastic, can be re-used by car manufacturers in many ways.",
            optionD = "Utilisation of metal and plastic parts without wasting them when a car is discarded is what car manufacturers are attempting to achieve.",
            optionE = "What makes recycling significant for car manufacturers is that most car parts, including metal and plastic ones, are used again.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Cümlede otomobil üreticilerinin araç hurdaya çıktığında metal ve plastik parçaları atmak yerine yeniden kullanmanın yollarını aradıkları anlatılır. D seçeneğindeki \"Utilisation of metal and plastic parts without wasting them when a car is discarded is what car manufacturers are attempting to achieve.\" cümlesi aynı amacı tam olarak ifade eder.",
            illustrationEmoji = "🚗"
        ),

        // Restatement 11: Costa Rica Biodiversity (2020-YDT Soru 11)
        Grade8TestQuestion(
            id = "yks_p_t44_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 44 (2019-2021 YDT Restatement II)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Despite its small size, Costa Rica, whose geography varies from rainforests to arid regions, is home to some of the most intense biodiversity in the world.\n\n11. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2020-YDT)",
            optionA = "Costa Rica has got one of the highest levels of biodiversity in the world, and rainforests and arid regions make up the majority of the small country’s diverse geography.",
            optionB = "Partly because Costa Rica has a geography that ranges from rainforests to arid regions, the small country possesses some of the richest biodiversity in the world.",
            optionC = "With a diverse geography including rainforests and arid regions, Costa Rica has some of the richest biodiversity in the world although it is a small country.",
            optionD = "Costa Rica’s small size does not prevent it from boasting some of the highest levels of biodiversity in the world, partly due to its geography ranging from rainforests to arid regions.",
            optionE = "While Costa Rica is blessed with some of the most intense biodiversity in the world, it is one of the smallest countries possessing a geography ranging from rainforests to arid regions.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Orijinal cümlede Kosta Rika'nın küçük yüzölçümüne rağmen yağmur ormanlarından kurak alanlara uzanan çeşitli coğrafyasıyla dünyanın en zengin biyoçeşitliliklerinden birine sahip olduğu vurgulanır. C seçeneği (\"With a diverse geography including rainforests and arid regions, Costa Rica has some of the richest biodiversity in the world although it is a small country.\") tüm unsurları tam olarak kapsar.",
            illustrationEmoji = "🌴"
        ),

        // Restatement 12: Body Language (2020-YDT Soru 12)
        Grade8TestQuestion(
            id = "yks_p_t44_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 44 (2019-2021 YDT Restatement II)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "As well as spoken language, we use body language to pass on a multitude of messages about our moods and intentions.\n\n12. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2020-YDT)",
            optionA = "A good amount of information about our moods and intentions is passed on to other people using either body language or spoken language.",
            optionB = "Spoken language is not the only means to convey a large number of messages regarding our moods and intentions, we also make use of body language.",
            optionC = "Plenty of messages concerning our moods and intentions are conveyed using spoken language rather than body language.",
            optionD = "We utilise either body language or spoken language to convey some messages related to our moods and intentions.",
            optionE = "Both body language and spoken language have to be used together to effectively convey messages with regard to our moods and intentions.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. 'As well as...' (yanı sıra) yapısı hem konuşma dilinin hem de beden dilinin kullanıldığını belirtir. B seçeneğindeki \"Spoken language is not the only means to convey a large number of messages regarding our moods and intentions, we also make use of body language.\" ifadesi bu eşanlamlılığı mükemmel şekilde yansıtır.",
            illustrationEmoji = "🗣️"
        ),

        // Restatement 13: Railroad Impact on World History (2020-YDT Soru 13)
        Grade8TestQuestion(
            id = "yks_p_t44_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 44 (2019-2021 YDT Restatement II)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Few inventions have had a more immediate or lasting impact on world history than the railroad, the first mode of land transport capable of outdistancing the horse and camel.\n\n13. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2020-YDT)",
            optionA = "The railroad, the mode of land transport which offered longer distances than the horse and camel for the first time, affected world history more directly and permanently than most other inventions.",
            optionB = "Direct and permanent impact on world history came from a number of land transport inventions, one of which was the railroad, as it made it possible to travel longer distances compared to the horse and camel.",
            optionC = "The horse and camel were outdistanced by the railroad, the first mode of land transport, which came as a more direct and lasting impact on world history compared to other inventions.",
            optionD = "Different modes of land transport that are able to go longer distances than the horse and camel have been invented, but the railroad was the first to have a direct and long-lasting effect on world history.",
            optionE = "World history has been influenced directly and permanently by a great number of inventions, including the railroad, which was the first mode of land transport that outperformed both the horse and camel in terms of distance.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Cümlede at ve deveden daha uzun mesafeleri aşabilen ilk kara taşımacılığı olan demiryolunun dünya tarihini diğer pek çok icattan daha doğrudan ve kalıcı etkilediği ifade edilir. A seçeneği (\"The railroad, the mode of land transport which offered longer distances than the horse and camel for the first time, affected world history more directly and permanently than most other inventions.\") tam karşılığıdır.",
            illustrationEmoji = "🚂"
        ),

        // Restatement 14: Culture and Language Education (2020-YDT Soru 14)
        Grade8TestQuestion(
            id = "yks_p_t44_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 44 (2019-2021 YDT Restatement II)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "The learning of culture is an integral part of language education because culture dramatically influences how people speak in everyday interaction.\n\n14. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2020-YDT)",
            optionA = "Everyday interaction seems to be affected by culture to a great extent, which, in turn, affects how culture is taught in language education.",
            optionB = "Language education, where the way people of a certain culture speak in their routine activities is taught, significantly contributes to the learning of culture.",
            optionC = "Culture largely determines the norms of speaking in everyday interaction, so the learning of culture is perhaps the most important aspect of language education.",
            optionD = "Given that culture substantially affects the way people speak in daily communication, the learning of culture cannot be separated from language education.",
            optionE = "Learning a language means learning the culture of that language; that is, language education also helps people speak in a particular language according to cultural norms.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Cümlede kültürün günlük iletişimdeki konuşma biçimini büyük ölçüde etkilemesi nedeniyle kültür öğreniminin dil eğitiminin ayrılmaz bir parçası olduğu belirtilir. 'Integral part' ifadesi 'cannot be separated' ile, 'dramatically influences' ise 'substantially affects' ile D seçeneğinde karşılanmıştır.",
            illustrationEmoji = "🌍"
        ),

        // Restatement 15: Industrialised Countries Greenhouse Gases (2020-YDT Soru 15)
        Grade8TestQuestion(
            id = "yks_p_t44_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 44 (2019-2021 YDT Restatement II)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Because industrialised countries have been the primary greenhouse gas emitters, they should play a role in helping the world shift to renewable energy sources.\n\n15. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2020-YDT)",
            optionA = "In order to help the world move to renewable energy sources, industrialised countries should stop releasing greenhouse gases into the atmosphere.",
            optionB = "It is the duty of industrialised countries to move to renewable energy sources as they are the world’s major contributors to the production of greenhouse gases.",
            optionC = "Although industrialised countries give out greenhouse gases into the atmosphere, they need to help the world to start using renewable energy sources.",
            optionD = "The reason why industrialised countries should help the world to turn to renewable energy sources is that they have been largely responsible for greenhouse gas emissions.",
            optionE = "Not only industrialised countries, which release greenhouse gases into the atmosphere, the other countries of the world also need to shift to renewable energy sources.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Cümle sanayileşmiş ülkelerin başlıca sera gazı yayıcıları olmaları sebebiyle dünyanın yenilenebilir enerjiye geçişine yardım etmeleri gerektiğini söyler. D seçeneği (\"The reason why industrialised countries should help the world to turn to renewable energy sources is that they have been largely responsible for greenhouse gas emissions.\") bu gerekçeyi aynen sunar.",
            illustrationEmoji = "🏭"
        ),

        // Restatement 16: Warm-Blooded Mammals Body Temperature (2021-YDT Soru 16)
        Grade8TestQuestion(
            id = "yks_p_t44_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 44 (2019-2021 YDT Restatement II)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Because mammals are warm-blooded, they are able to keep their body at roughly the same temperature no matter what the surrounding temperature is.\n\n16. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2021-YDT)",
            optionA = "The surrounding temperature does not prevent mammals from maintaining their body temperature at more or less the same level if they are warm-blooded.",
            optionB = "Even if the outside temperature changes slightly, it does not affect mammals’ ability to keep their body at approximately the same temperature because they are warm-blooded.",
            optionC = "Irrespective of the surrounding temperature, warm-blooded mammals will continue to maintain their body temperature at a constant level.",
            optionD = "If mammals were not warm-blooded, they would not keep their body temperature at exactly the same level despite the changes in the surrounding temperature.",
            optionE = "Regardless of the surrounding temperature, mammals manage to maintain their body at approximately the same temperature since they are warm-blooded.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Cümlede memelilerin sıcakkanlı olmaları sayesinde çevre sıcaklığı ne olursa olsun vücutlarını yaklaşık aynı sıcaklıkta tutabildikleri belirtilir. E seçeneğindeki \"Regardless of the surrounding temperature, mammals manage to maintain their body at approximately the same temperature since they are warm-blooded.\" ifadesi tüm anlamı eksiksiz şekilde aktarır.",
            illustrationEmoji = "🌡️"
        )
    )

    // --- TEST 45: 2021-2023 YDT Restatement III (Sorular 17 - 26) ---
    val test45Questions: List<Grade8TestQuestion> = listOf(
        // Restatement 17: Factory Farming Harm (2021-YDT Soru 17)
        Grade8TestQuestion(
            id = "yks_p_t45_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 45 (2021-2023 YDT Restatement III)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Considering both numbers of animals involved and the extent to which they are harmed, factory farming causes more harm to animals than does any other human practice.\n\n17. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2021-YDT)",
            optionA = "Other human practices are more harmful to animals than factory farming when both numbers of animals and how much they are damaged are taken into consideration.",
            optionB = "Not only factory farming but also other human practices have caused considerable harm to animals, resulting in an increase in the number of animals being damaged.",
            optionC = "The number of animals suffering from the harmful effects of factory farming has increased, making factory farming the most dangerous human practice to affect animals.",
            optionD = "Factory farming, which causes more animals to suffer from its negative effects, is one of the main contributors to the damage to animals along with other human practices.",
            optionE = "Factory farming is more harmful to animals compared to other human practices when numbers of animals as well as the degree of the damage are taken into account.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Cümlede etkilenen hayvan sayıları ve uğradıkları zararın boyutu dikkate alındığında, endüstriyel çiftçiliğin hayvanlara diğer tüm insan uygulamalarından daha çok zarar verdiği belirtilmiştir. E seçeneğindeki \"Factory farming is more harmful to animals compared to other human practices when numbers of animals as well as the degree of the damage are taken into account.\" ifadesi tam bir eşdeğerlik sunar.",
            illustrationEmoji = "🐄"
        ),

        // Restatement 18: Gases Before 17th Century (2021-YDT Soru 18)
        Grade8TestQuestion(
            id = "yks_p_t45_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 45 (2021-2023 YDT Restatement III)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Before the 17th century, no serious scientific work was done on gases, and they were all thought to be just air.\n\n18. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2021-YDT)",
            optionA = "Before the 17th century, gases were all believed to be just air because scientific studies conducted on gases were not accurate enough to change this belief.",
            optionB = "It was only in the 17th century that scientists began to carry out in-depth research on gases, quitting the idea that gases were all just air.",
            optionC = "By the 17th century, none of the scientific studies done on gases could eradicate the thought that gases are all just air.",
            optionD = "Until the 17th century, there was not any important scientific research conducted on gases, which were all seen as just air.",
            optionE = "It was once thought that gases are all just air; however, in the 17th century, remarkable scientific research on gases began to flourish.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Cümlede 17. yüzyıla kadar gazlar üzerine hiçbir ciddi bilimsel araştırma yapılmadığı ve hepsinin sadece hava olarak görüldüğü belirtilmektedir. D seçeneğindeki \"Until the 17th century, there was not any important scientific research conducted on gases, which were all seen as just air.\" cümlesi aynı anlamı eksiksiz şekilde aktarır.",
            illustrationEmoji = "💨"
        ),

        // Restatement 19: Agricultural Workers Productivity (2021-YDT Soru 19)
        Grade8TestQuestion(
            id = "yks_p_t45_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 45 (2021-2023 YDT Restatement III)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Individual agricultural workers are not as productive as industrial workers, given that agriculture has a less developed division of labour.\n\n19. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2021-YDT)",
            optionA = "Considering that the division of labour in agriculture is less advanced, individual agricultural workers are less productive than their industrial counterparts.",
            optionB = "If agriculture had a more developed division of labour, industrial workers could be as productive as individual agricultural workers.",
            optionC = "Individual agricultural workers are not more productive than industrial workers because agriculture boasts a more advanced division of labour.",
            optionD = "Despite labour division development in agriculture, industrial workers are more productive than their individual agricultural counterparts.",
            optionE = "As agriculture has a less advanced division of labour, individual workers in this sector are as productive as industrial workers.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Cümlede tarımda iş bölümünün daha az gelişmiş olması nedeniyle bireysel tarım işçilerinin sanayi işçileri kadar üretken olmadığı söylenmektedir. A seçeneğindeki \"Considering that the division of labour in agriculture is less advanced, individual agricultural workers are less productive than their industrial counterparts.\" ifadesi tüm anlamı korur.",
            illustrationEmoji = "🌾"
        ),

        // Restatement 20: Legal Protection for Endangered Wild Animals (2021-YDT Soru 20)
        Grade8TestQuestion(
            id = "yks_p_t45_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 45 (2021-2023 YDT Restatement III)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "To qualify for legal protection, an animal must be living in the wild and be listed as endangered.\n\n20. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2021-YDT)",
            optionA = "A wild animal cannot be saved from extinction unless any kind of legal protection is immediately ensured.",
            optionB = "An animal is provided with legal protection only when it is a member of wildlife and on the list of endangered animals.",
            optionC = "Whether an animal lives in its natural habitat or not, it must be legally protected if it is on the list of endangered animals.",
            optionD = "An endangered animal must be given legal protection if its survival in the wild is no longer possible.",
            optionE = "The lack of legal protection will absolutely jeopardise the existence of a wild animal that has been on the edge of extinction.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Cümlede yasal koruma elde edebilmek için bir hayvanın hem vahşi doğada yaşaması hem de nesli tükenmekte olanlar listesinde yer alması gerektiği belirtilir. B seçeneğinde \"An animal is provided with legal protection only when it is a member of wildlife and on the list of endangered animals.\" ifadesiyle iki zorunlu koşul tam olarak yansıtılmıştır.",
            illustrationEmoji = "🛡️"
        ),

        // Restatement 21: Great Pyramid of Giza Builders (2022-YDT Soru 21)
        Grade8TestQuestion(
            id = "yks_p_t45_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 45 (2021-2023 YDT Restatement III)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Despite claims of slave labour, it is thought that the Great Pyramid of Giza was built by skilled workers.\n\n21. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2022-YDT)",
            optionA = "It has been suggested that the Great Pyramid of Giza was built mainly by slaves rather than skilled workers.",
            optionB = "The Great Pyramid of Giza is claimed to have been built by qualified workers who mostly relied on slave labour.",
            optionC = "Although many assume it was built by slave labour, the Great Pyramid of Giza is believed to have been constructed by skilled workers.",
            optionD = "In spite of claims that qualified workers must have built the Great Pyramid of Giza, many assert that it owes its existence to slaves.",
            optionE = "There are claims that skilled workers could not have erected the Great Pyramid of Giza without slave labour.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Orijinal cümlede köle emeği iddialarına rağmen Giza Piramidi'nin yetenekli/vasıflı işçiler tarafından inşa edildiğine inanıldığı aktarılır. C seçeneğindeki \"Although many assume it was built by slave labour, the Great Pyramid of Giza is believed to have been constructed by skilled workers.\" cümlesi aynı düşünceyi eksiksiz aktarır.",
            illustrationEmoji = "🏛️"
        ),

        // Restatement 22: Diets Shaped by Culture and Experience (2022-YDT Soru 22)
        Grade8TestQuestion(
            id = "yks_p_t45_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 45 (2021-2023 YDT Restatement III)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "In addition to the role of culture in shaping our diets, our own learning experience dictates which foods we will include in our diets.\n\n22. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2022-YDT)",
            optionA = "Which foods we will have in our diets depends on our own learning experience rather than culture in shaping our diets.",
            optionB = "Together with culture, our own learning experience leads us to choose the foods that will be a part of our diets.",
            optionC = "Which foods we will include in our diets is determined by our own learning experience on which culture has a profound effect.",
            optionD = "Even if the role of our own learning experience in shaping our diets is undeniable, it is the culture which makes the biggest contribution to our food choices.",
            optionE = "Our diets, mostly influenced by culture, are not totally independent of our own learning experience.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Cümlede kültürün beslenme alışkanlıklarımızı şekillendirmedeki rolünün yanı sıra kendi öğrenme deneyimimizin de hangi besinleri tüketeceğimizi belirlediği ifade edilmektedir. B seçeneğinde \"Together with culture, our own learning experience leads us to choose the foods that will be a part of our diets.\" denilerek iki faktörün ortak etkisi açıkça vurgulanır.",
            illustrationEmoji = "🍽️"
        ),

        // Restatement 23: Healthcare Budget and Shortages (2022-YDT Soru 23)
        Grade8TestQuestion(
            id = "yks_p_t45_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 45 (2021-2023 YDT Restatement III)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "Unless an increasing proportion of a nation’s income is devoted to health care, shortages in its services are likely to get worse.\n\n23. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2022-YDT)",
            optionA = "It is likely that shortages in health care services will continue to worsen if a growing proportion of a country’s revenues is not allocated to it.",
            optionB = "While an increasing ratio of a nation’s income could be devoted to health care, it would still be possible for it to encounter worsening limitations.",
            optionC = "If shortages in health care are likely to worsen within a country, more of that nation’s income must be devoted to services related to health care.",
            optionD = "A growing proportion of a country’s income should be directed at reducing the likelihood that health care restrictions will worsen.",
            optionE = "A higher ratio of a nation’s income is probably necessary to ensure that the proportion of shortages in health care services is manageable.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. 'Unless' (medikçe/madıkça) koşul yapısı 'if not' ile karşılanır: Ülke gelirlerinin artan bir kısmı sağlığa ayrılmazsa hizmet açıkları kötüleşecektir. A seçeneği (\"It is likely that shortages in health care services will continue to worsen if a growing proportion of a country’s revenues is not allocated to it.\") aynı anlamı tam olarak ifade eder.",
            illustrationEmoji = "🏥"
        ),

        // Restatement 24: NASA Moon Return Visits and Lunar Scientists (2022-YDT Soru 24)
        Grade8TestQuestion(
            id = "yks_p_t45_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 45 (2021-2023 YDT Restatement III)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "As NASA plans return visits to the Moon, lunar scientists hope for more samples from across the surface and deep underground to learn more about the early history of the solar system.\n\n24. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2022-YDT)",
            optionA = "In order to help lunar scientists improve their studies on the early history of the solar system, NASA is planning to revisit the Moon and get more samples from across the surface and deep underground.",
            optionB = "Since NASA aims to go to the Moon again, lunar scientists are waiting for more samples from across the surface and deep underground that can provide further information about the early history of the solar system.",
            optionC = "Because lunar scientists wish for more samples across the surface and deep underground to learn more about the early history of the solar system they hope that NASA can revisit the Moon.",
            optionD = "Lunar scientists who are studying the early history of the solar system want to obtain new samples from both across and below the Moon’s surface, so NASA is planning to revisit the Moon.",
            optionE = "The same way in which NASA wants to revisit the Moon, lunar scientists wish to get more samples from both above and below the surface so that they can advance their studies on the early history of the solar system.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Cümlede NASA'nın Ay'a dönüş seferleri planlaması nedeniyle Ay bilimcilerinin güneş sisteminin erken tarihi hakkında daha fazla bilgi sunabilecek yüzey ve derin yer altı numunelerini bekledikleri ifade edilmektedir. B seçeneği bu anlam ilişkisini tam olarak karşılar.",
            illustrationEmoji = "🌕"
        ),

        // Restatement 25: Cognitive Behavioural Therapy Research (2022-YDT Soru 25)
        Grade8TestQuestion(
            id = "yks_p_t45_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 45 (2021-2023 YDT Restatement III)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "The effectiveness of cognitive behavioural therapy for various psychological problems has been researched more extensively than any other psychotherapeutic approach.\n\n25. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2022-YDT)",
            optionA = "Cognitive behavioural therapy is one of the most comprehensively researched psychotherapeutic approaches, and it has proven effective for numerous psychological problems.",
            optionB = "There are a large number of psychological problems for which cognitive behavioural therapy is effective, as opposed to other psychotherapeutic approaches which have been investigated broadly.",
            optionC = "Much more research has been conducted on whether cognitive behavioural therapy is successful in handling a variety of psychological problems, compared to other psychotherapeutic approaches.",
            optionD = "A greater number of psychological problems are effectively tackled by cognitive behavioural therapy than any other extensively researched psychotherapeutic approach.",
            optionE = "The more researchers have investigated the effectiveness of cognitive behavioural therapy, the more accurately they have been able to compare it to other psychotherapeutic approaches.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Orijinal cümlede bilişsel davranışçı terapinin çeşitli psikolojik sorunlardaki etkililiğinin diğer tüm psikoterapi yaklaşımlarından daha kapsamlı araştırıldığı belirtilmiştir. C seçeneği (\"Much more research has been conducted on whether cognitive behavioural therapy is successful in handling a variety of psychological problems, compared to other psychotherapeutic approaches.\") bu karşılaştırmayı tam olarak verir.",
            illustrationEmoji = "🧠"
        ),

        // Restatement 26: Sahara Fish Remains (2023-YDT Soru 26)
        Grade8TestQuestion(
            id = "yks_p_t45_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 45 (2021-2023 YDT Restatement III)",
            promptText = RESTATEMENT_PROMPT,
            questionText = "An investigation into the fish remains in the Sahara Desert has revealed that humans living there 10,000 years ago were eating fish for dinner.\n\n26. Verilen cümleye anlamca en yakın seçeneği bulunuz: (2023-YDT)",
            optionA = "An analysis of the humans that lived in the Sahara Desert 10,000 years ago, based on their remains, sheds light on how often these people ate fish for dinner.",
            optionB = "According to an analysis on the fish remains in the Sahara Desert, it has been found that the people residing in this area 10,000 years ago used to consume fish for dinner.",
            optionC = "According to a study on the diets of the humans living in the Sahara Desert 10,000 years ago, it was customary for those who lived in that area to consume fish for dinner.",
            optionD = "According to a study on the fish remains in the Sahara Desert, the residents of this area are known to have been eating fish for dinner for the last 10,000 years.",
            optionE = "An examination of the fish remains in the Sahara Desert, 10,000 years ago, indicated that fish was often preferred for dinner by the residents of this area.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Cümlede Sahra Çölü'ndeki balık kalıntıları araştırmasının 10.000 yıl önce orada yaşayan insanların akşam yemeğinde balık tükettiğini ortaya koyduğu belirtilmiştir. B seçeneğindeki \"According to an analysis on the fish remains in the Sahara Desert, it has been found that the people residing in this area 10,000 years ago used to consume fish for dinner.\" ifadesi cümleyle birebir örtüşür.",
            illustrationEmoji = "🐟"
        )
    )
}
