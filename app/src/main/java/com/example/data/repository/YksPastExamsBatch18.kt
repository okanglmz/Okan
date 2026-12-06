package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch18 contains Batch 18 of official YKS/YDT past exam questions.
 * - Test 52: Questions 42 - 45 & 1 - 6 (2026 YDT Durum VI & 2018-2019 YDT Paragraf Tamamlama I)
 * - Test 53: Questions 7 - 16 (2019-2021 YDT Paragraf Tamamlama II)
 * - Test 54: Questions 17 - 26 (2021-2022 YDT Paragraf Tamamlama III)
 */
object YksPastExamsBatch18 {

    private const val SITUATION_PROMPT = "Verilen durumda söylenmiş olabilecek sözü bulunuz."
    private const val PARAGRAPH_PROMPT = "Boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz."

    // --- TEST 52: 2026 YDT Durum VI & 2018-2019 YDT Paragraf Tamamlama I (Sorular 42 - 45 & 1 - 6) ---
    val test52Questions: List<Grade8TestQuestion> = listOf(
        // Situation 42: E-sports vs mechanical engineering, gently discourage (2026-YDT Soru 42)
        Grade8TestQuestion(
            id = "yks_p_t52_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 52 (2026 Durum VI & 2018-2019 Paragraf Tamamlama I)",
            promptText = SITUATION_PROMPT,
            questionText = "Your friend at university wants to drop out of school to become an e-sports player. While he shows promise, you know his long-term dream has been to become a mechanical engineer. You gently discourage him by saying: ----\n\n42. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2026-YDT)",
            optionA = "You know, there are already enough talented e-sports players and not enough engineers. Plus, just think of how much money you can make.",
            optionB = "An e-sports player? Last week you were telling me that you wanted to go to trade school. You can’t be serious.",
            optionC = "Your parents will be disappointed if you do that, you know. It’s so important for them that you become a successful engineer.",
            optionD = "I know you’re excited about it, but maybe it’s best if you focus on your ultimate goal. You can always spare time for e-sports as a hobby.",
            optionE = "Instead of trying to make a career out of every new idea you have, why don’t you make a list of pros and cons for each?",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Arkadaşınız e-sporcu olmak için okulu bırakmak istiyor fakat asıl uzun vadeli hayali makine mühendisi olmak. Onu kırmadan / nazikçe caydırmak (gently discourage him) istiyorsunuz. D seçeneğindeki \"I know you’re excited about it, but maybe it’s best if you focus on your ultimate goal. You can always spare time for e-sports as a hobby.\" ifadesi hem hevesini anlar hem de asıl hedefine odaklanıp e-sporu hobi olarak yapmasını nazikçe öğütler.",
            illustrationEmoji = "🎮"
        ),

        // Situation 43: Co-worker promotion extra responsibilities, reassure her (2026-YDT Soru 43)
        Grade8TestQuestion(
            id = "yks_p_t52_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 52 (2026 Durum VI & 2018-2019 Paragraf Tamamlama I)",
            promptText = SITUATION_PROMPT,
            questionText = "Your co-worker has been chosen for a promotion, and you think she is well-qualified for it. But she’s nervous about having extra responsibilities and aware that she has a lot to learn. To reassure her, you say: ----\n\n43. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2026-YDT)",
            optionA = "Well, to be honest I think I might have been a slightly better choice for the job, but I’m glad you got the promotion.",
            optionB = "You will have more responsibilities, and it might be challenging. You probably won’t have much time for yourself after this. I would be hesitant if I were you.",
            optionC = "You said before that they didn’t take you seriously around here, and now look what has happened. I hope you’re ready.",
            optionD = "You’ve got this. They chose you for this new position because you’re the best possible candidate for the job.",
            optionE = "Instead of celebrating, let’s think about all the possible challenges you might face, so that there won’t be any surprises later on.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Terfi alan iş arkadaşınız fazladan sorumluluklar yüzünden tedirgin ve öğrenecek çok şeyi olduğunu biliyor. Onu rahatlatmak / güvenini tazelemek (reassure her) istiyorsunuz. D seçeneğindeki \"You’ve got this. They chose you for this new position because you’re the best possible candidate for the job.\" (Bunu başarabilirsin. Seni bu pozisyon için seçtiler çünkü iş için en iyi adaysın) tam bir güven verme ve yüreklendirme ifadesidir.",
            illustrationEmoji = "🏆"
        ),

        // Situation 44: Recruitment committee emotional intelligence, encourage (2026-YDT Soru 44)
        Grade8TestQuestion(
            id = "yks_p_t52_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 52 (2026 Durum VI & 2018-2019 Paragraf Tamamlama I)",
            promptText = SITUATION_PROMPT,
            questionText = "Your company is planning to hire a new employee. One recruitment committee member insists on hiring someone with only technical skills, but you think that would not suffice. So, you highly encourage them to consider other qualities too by saying: ----\n\n44. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2026-YDT)",
            optionA = "Why don’t companies practice what they want other people to do? Shouldering some of the responsibilities could make what we claim more reasonable.",
            optionB = "Technical skills are necessary, but we need to consider things like emotional intelligence as well. People with emotional intelligence tend to be more productive, which matters to us. Wouldn’t you agree?",
            optionC = "Why shouldn’t we take a chance on someone with fewer technical skills? We can train them on their way to the top.",
            optionD = "The company expects people to be motivated, and giving employees responsibility for their work pays off big time in generating an engaged workforce.",
            optionE = "People at a certain age can manage themselves and require less training and supervision to get the job done. Why would we waste our time educating people?",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Şirkette işe alım komitesi üyesi sadece teknik beceriye bakmak istiyor ancak siz bunun yetmeyeceğini düşünüyorsunuz. Başka niteliklerin de değerlendirilmesini güçlü bir şekilde tavsiye etmek (highly encourage them to consider other qualities too) istiyorsunuz. B seçeneğindeki \"Technical skills are necessary, but we need to consider things like emotional intelligence as well...\" ifadesi teknik becerinin yanında duygusal zeka gibi unsurların da önemini vurgular.",
            illustrationEmoji = "💼"
        ),

        // Situation 45: Project member busy with birthday party, encourage tactfully (2026-YDT Soru 45)
        Grade8TestQuestion(
            id = "yks_p_t52_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 52 (2026 Durum VI & 2018-2019 Paragraf Tamamlama I)",
            promptText = SITUATION_PROMPT,
            questionText = "You are working on a group project. One of the group members is not contributing much, as she is busy organising a birthday party. You want to encourage your group member to be responsible for her share of the work, so you tactfully say: ----\n\n45. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2026-YDT)",
            optionA = "I know how important that birthday party is to you, but I also strongly urge you to strike a balance between your project and other tasks.",
            optionB = "We know it is difficult to throw a big birthday party, so why don’t we all stop working on the project and help you with the arrangements?",
            optionC = "I wish you had told us earlier how important this party is. We could have persuaded our teacher not to assign this project now.",
            optionD = "I think you’ll have to start working on the project, or else I will have to report your lack of commitment to the group to the teacher.",
            optionE = "Why don’t you talk to the teacher and see whether you could leave this group and work on a different project when you have more free time?",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Grup üyesi doğum günü partisi düzenlemekle meşgul olduğu için projeye katkı vermiyor. Onu kendi payına düşen sorumluluğu almaya nazikçe teşvik etmek (encourage her to be responsible for her share tactfully) istiyorsunuz. A seçeneğindeki \"I know how important that birthday party is to you, but I also strongly urge you to strike a balance between your project and other tasks.\" ifadesi partinin önemini kabul ederken proje ile diğer işler arasında denge kurmasını nazikçe ister.",
            illustrationEmoji = "🎂"
        ),

        // Paragraph 1: Stress-related psychiatric disorders women vs men & biology (2018-YDT Soru 1)
        Grade8TestQuestion(
            id = "yks_p_t52_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 52 (2026 Durum VI & 2018-2019 Paragraf Tamamlama I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Women are roughly twice as likely as men to suffer from stress-related psychiatric disorders, according to epidemiological analyses. The big question has always been: Why? Some experts argue that cultural factors are at least partly responsible. For instance, women may be more willing than men to seek help for mental illness, making their cases more likely to be counted. ---- Scientists are uncovering telling differences in the ways that male and female brains react and adapt to stress.\n\n1. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2018-YDT)",
            optionA = "But new evidence from research suggests that biology may also play an important role.",
            optionB = "However, scientists have studied more males than females – even when investigating disorders.",
            optionC = "Also, it is not only the stress-related disorders that are more prevalent among women than men.",
            optionD = "Similarly, animal studies have revealed significant differences in stress responses.",
            optionE = "In fact, research has linked uncontrolled stress to a wide range of mental health problems.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Parçada kadınların stres kaynaklı bozuklukları neden erkeklerden iki kat fazla yaşadığı soruluyor ve önce kültürel faktörler öne sürülüyor. Boşluktan sonra ise bilim insanlarının erkek ve kadın beyinlerinin strese tepkilerindeki belirgin biyolojik farkları ortaya çıkardığı anlatılıyor. Dolayısıyla boşluğa biyolojinin de rol oynayabileceğini belirten A seçeneği (\"But new evidence from research suggests that biology may also play an important role.\") getirilmelidir.",
            illustrationEmoji = "🧠"
        ),

        // Paragraph 2: Africa boundaries straight lines splitting tribes (2018-YDT Soru 2)
        Grade8TestQuestion(
            id = "yks_p_t52_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 52 (2026 Durum VI & 2018-2019 Paragraf Tamamlama I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "There are more than 600 ethnic or tribal groups in Africa, and only 53 countries. Many of today’s national boundaries were created in the late 19th century by colonial rulers. ---- As a result, tribes are often split between different countries. The Ewe people, for example, are divided between Ghana and Togo. After independence, it has often proved difficult to create unity among the different peoples in one country.\n\n2. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2018-YDT)",
            optionA = "Africa is home to about 849 million people – more than one in eight of the world’s population.",
            optionB = "Also, groups of nomadic people, who tend to roam together across many countries, are found throughout western Africa.",
            optionC = "The most heavily urbanized region in Africa is northern Africa, and Cairo, in Egypt, is the largest city on the continent.",
            optionD = "Borders sometimes follow natural features, such as rivers, but often they just follow straight lines on a map.",
            optionE = "The war between the Hutu and Tutsi peoples has forced thousands of people to leave their homes.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Parçada Afrika'daki sınırların 19. yüzyıl sonlarında sömürgeci güçler tarafından cetvelle çizildiği ve bunun sonucunda kabilelerin farklı ülkelere bölündüğü (\"As a result, tribes are often split between different countries\") anlatılıyor. Boşluğa sınırların harita üzerinde düz çizgileri takip ettiğini anlatan D seçeneğindeki \"Borders sometimes follow natural features, such as rivers, but often they just follow straight lines on a map.\" cümlesi tam olarak uymaktadır.",
            illustrationEmoji = "🌍"
        ),

        // Paragraph 3: Coffee tree cherries harvesting (2018-YDT Soru 3)
        Grade8TestQuestion(
            id = "yks_p_t52_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 52 (2026 Durum VI & 2018-2019 Paragraf Tamamlama I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "The coffee tree is an evergreen. It grows in about 70 countries that offer suitable climates and altitudes. ---- They are picked from the tree during harvest – they contain two seeds, which after processing become coffee beans. The main commercially grown coffee tree species are Arabica and Robusta. While Robustas are high-yielding and resistant to pests and diseases, producing coffee cherries with rustic flavour, Arabicas are generally superior in flavour.\n\n3. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2018-YDT)",
            optionA = "As botanists discover new species with interesting flavours, the family tree of coffee continues to grow.",
            optionB = "The trees are cultivated with care, and grow for about 3-5 years before they flower and produce fruit, known as coffee cherries.",
            optionC = "The movement of hot and cold air influences how the coffee cherries mature and taste.",
            optionD = "Many coffee varieties are genetically similar, but have acquired different regional or local names.",
            optionE = "The look and flavour of coffee are influenced by many forces, such as soil, sun exposure and rainfall patterns.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Boşluktan hemen sonraki cümlede \"They are picked from the tree during harvest – they contain two seeds, which after processing become coffee beans.\" denilmektedir. Çoğul 'they' zamirinin gönderme yaptığı 'coffee cherries' (kahve kirazları/meyveleri) ilk kez B seçeneğindeki \"The trees are cultivated with care, and grow for about 3-5 years before they flower and produce fruit, known as coffee cherries.\" cümlesinde tanıtılmaktadır.",
            illustrationEmoji = "☕"
        ),

        // Paragraph 4: Zika virus brain damage Hawaii (2018-YDT Soru 4)
        Grade8TestQuestion(
            id = "yks_p_t52_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 52 (2026 Durum VI & 2018-2019 Paragraf Tamamlama I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "---- A baby was born with a small head caused by incomplete brain development. The mother likely caught the virus in Brazil. Meanwhile, the US Centers for Disease Control and Prevention have advised pregnant women against travel to countries affected by the Zika virus.\n\n4. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2018-YDT)",
            optionA = "It is foreseen that the US will have to face deaths caused by the Zika virus in the near future.",
            optionB = "The first case of brain damage linked to the Zika virus on the US soil has been reported in Hawaii.",
            optionC = "The effects of the Zika virus have diminished dramatically in the recent years.",
            optionD = "Brain damages caused by the Zika virus cannot be treated for the time being.",
            optionE = "Scientists have estimated that the Zika virus may spread across Europe besides the US.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Paragrafın devamında beyni tam gelişmemiş küçük kafalı bir bebeğin doğduğu, annenin virüsü Brezilya'da kapmış olabileceği ve ABD Hastalık Kontrol ve Önleme Merkezleri'nin (CDC) hamileleri uyardığı belirtilmektedir. Giriş cümlesi ABD topraklarındaki ilk Zika bağlantılı vakanın Hawaii'de bildirildiğini söyleyen B seçeneği (\"The first case of brain damage linked to the Zika virus on the US soil has been reported in Hawaii.\") olmalıdır.",
            illustrationEmoji = "🦠"
        ),

        // Paragraph 5: Plants & livestock conditions irrigation (2018-YDT Soru 5)
        Grade8TestQuestion(
            id = "yks_p_t52_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 52 (2026 Durum VI & 2018-2019 Paragraf Tamamlama I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Plants and livestock need air, water, and nourishment to stay alive. If a plant does not have the kind of soil it needs, it may die. Similarly, animals also need to have the right climate and the right food to survive. Farmers try to raise the kinds of livestock and plants that will do well in their particular region. ---- For example, many farmers in dry areas use irrigation, or artificial watering.\n\n5. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2018-YDT)",
            optionA = "Farmers raise crops and livestock in every climate and in all kinds of different soil.",
            optionB = "Plants and animals also supply such natural materials as cotton, flax, wool, and hides.",
            optionC = "Agriculture provides the food and many of the raw materials that humans need to survive.",
            optionD = "Some regions receive a lot of sunlight or rainfall while others have colder or drier weather.",
            optionE = "If they do not have perfect natural conditions, they try to create the best conditions possible.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Çiftçilerin bölgelerine uygun ürünleri yetiştirmeye çalıştıkları, ardından gelen örnekte ise kurak bölgelerdeki çiftçilerin sulama (irrigation) yöntemini kullandığı belirtilmektedir. Boşluğa \"Mükemmel doğal koşullara sahip değillerse, mümkün olan en iyi koşulları yaratmaya çalışırlar\" diyen E seçeneği (\"If they do not have perfect natural conditions, they try to create the best conditions possible.\") getirilmelidir.",
            illustrationEmoji = "🌾"
        ),

        // Paragraph 6: Osaka University robot pretending to listen (2019-YDT Soru 6)
        Grade8TestQuestion(
            id = "yks_p_t52_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 52 (2026 Durum VI & 2018-2019 Paragraf Tamamlama I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "A scientist at Japan’s Osaka University built a robot for one purpose: to pretend to listen to you. When two or more are placed together, they will simulate people having a conversation. If a human attempts to join in, the robots will smile, nod, and respond to comments by saying things like “I see” or “interesting point”. They will not actually understand what has been said, but will appear to. ---- But the motivation behind the robot was to try and model the subtle body language and polite niceties that are so important to conversation.\n\n6. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2019-YDT)",
            optionA = "This is, of course, an entirely pointless achievement.",
            optionB = "Robots that seem more ‘human’ and less intimidating are being built.",
            optionC = "Equally important for roboticists is an understanding of human psychology.",
            optionD = "The team hope to make robots with more realistic behaviours.",
            optionE = "There must be a balance between the psychological and the scientific when building a robot.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Robotun insanları dinliyormuş gibi yapıp aslında söylenen hiçbir şeyi anlamadığı anlatıldıktan sonra, \"Ama robotun arkasındaki motivasyon, konuşmada çok önemli olan beden dilini ve kibarlıkları modellemeye çalışmaktı\" zıtlığına geçilmektedir. Boşluğa, ilk bakışta bu başarının tamamen yararsız/anlamsız göründüğünü ifade eden A seçeneği (\"This is, of course, an entirely pointless achievement.\") getirilerek \"But the motivation...\" zıtlık bağlacıyla mükemmel bir akış sağlanır.",
            illustrationEmoji = "🤖"
        )
    )

    // --- TEST 53: 2019-2021 YDT Paragraf Tamamlama II (Sorular 7 - 16) ---
    val test53Questions: List<Grade8TestQuestion> = listOf(
        // Paragraph 7: Forests, greenhouse effect & deforestation (2019-YDT Soru 7)
        Grade8TestQuestion(
            id = "yks_p_t53_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 53 (2019-2021 YDT Paragraf Tamamlama II)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Forests, conserved land, and natural habitats are not important just for the sake of saving trees and animals. Forests and all greenery are important in keeping the climate in check. Plants take in the carbon in the atmosphere and give back oxygen, and older trees hold on to that carbon, storing it for the duration of their lives. By taking in carbon dioxide, they are reducing the greenhouse effect. ---- And now, deforestation is responsible for about a quarter of greenhouse gas emissions.\n\n7. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2019-YDT)",
            optionA = "In other words, greenhouse gases trap heat in the Earth’s atmosphere, which increases global average temperature.",
            optionB = "Unfortunately, many of the world’s forests have been cut down to make way for farmland, highways, and cities.",
            optionC = "Yet, some countries have chosen sustainable development plans instead of economic plans that would produce greenhouse gases.",
            optionD = "In fact, it is not only the trees and oceans that store carbon, soil does, too, and by exposing the carbon to the oxygen in the air, it helps to produce carbon dioxide.",
            optionE = "Although the soil on a treeless hillside washes away in a mudslide, a tree-covered hillside’s soil stays put.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada ormanların sera gazı etkisini azaltmadaki hayati rolü anlatıldıktan sonra, boşluğun devamında ormansızlaşmanın (deforestation) günümüzde sera gazı salınımlarının yaklaşık dörtte birinden sorumlu olduğu belirtilmektedir. Boşluğa ormanların tarım arazisi, otoyol ve şehirler açmak için kesildiğini belirten B seçeneği (\"Unfortunately, many of the world’s forests have been cut down to make way for farmland, highways, and cities.\") gelerek 'And now, deforestation is responsible...' cümlesine mükemmel bir geçiş sağlar.",
            illustrationEmoji = "🌲"
        ),

        // Paragraph 8: Children's furniture status in society (2019-YDT Soru 8)
        Grade8TestQuestion(
            id = "yks_p_t53_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 53 (2019-2021 YDT Paragraf Tamamlama II)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Children’s furniture stresses the social position of the child in relation to both the environment and to adults. ---- The very existence of children’s furniture promotes the child’s position because it is the property of the child and it also physically occupies space – a choice that excludes other furniture and reflects a priority, stressing the child’s social importance. If a child has a piece of furniture of his or her own, this acknowledges the status and rank of the child. The special form of children’s furniture signals that childhood is considered an important period.\n\n8. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2019-YDT)",
            optionA = "Furniture made especially for children is not a modern phenomenon but has existed independent of the ways in which adult views of children have changed.",
            optionB = "Having an individual piece of furniture for children indicates the child’s status and the right to status in society.",
            optionC = "Children’s furniture has historically been defined not just by scale but also by aesthetic purposes.",
            optionD = "The design of children’s furniture is influenced by period, material, form, function, pedagogical views, and children’s games and status.",
            optionE = "Of the children’s furniture that has survived from earlier periods, chairs tend to show the most variety.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Paragrafın ilk cümlesi çocuk mobilyalarının çocuğun çevreye ve yetişkinlere göre sosyal konumunu vurguladığını belirtmektedir. Boşluktan sonraki cümle de mobilyanın çocuğun konumunu nasıl yükselttiğini ve çocuğun toplumdaki statüsünü onayladığını açıklamaktadır. Dolayısıyla çocuğa ait özel bir mobilyaya sahip olmanın onun toplumdaki statüsünü ve statü hakkını gösterdiğini belirten B seçeneği (\"Having an individual piece of furniture for children indicates the child’s status and the right to status in society.\") anlam akışını mükemmel şekilde tamamlar.",
            illustrationEmoji = "🪑"
        ),

        // Paragraph 9: Ice Age hunter-gatherers seasonal food availability (2019-YDT Soru 9)
        Grade8TestQuestion(
            id = "yks_p_t53_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 53 (2019-2021 YDT Paragraf Tamamlama II)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Following the last Ice Age, humans had to adapt their diet and ways of life. While mobility was usual, in favourable areas with exceptional resources, communities could become settled. Hunter-gatherers used a wide variety of foods. ---- For example, herd animals moved between summer upland and winter lowland pastures, marine fish and birds migrated seasonally, and woodlands produced autumn fruits and spring bulbs. However, other food sources, such as shellfish, small mammals, and freshwater fish, could be found all year round.\n\n9. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2019-YDT)",
            optionA = "Bones and shells recovered from archaeological sites are the most obvious remains of what hunter-gatherers ate.",
            optionB = "In some favoured regions, early humans could remain in one location with abundant resources.",
            optionC = "Hunter-gatherers in warmer areas often hunted gazelle, the most common mammal in the region.",
            optionD = "In most regions, some foods were available in different places at certain times of year.",
            optionE = "Hunter-gatherers selected environments offering a diversity of food sources, such as lakes, rivers and coasts.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Boşluktan hemen sonra verilen 'For example' örneğinde, sürü hayvanlarının yaylalar ile kışlık otlaklar arasında yer değiştirdiği, balıkların ve kuşların mevsimsel göç ettiği ve ormanların sonbahar meyveleri ile ilkbahar soğanları ürettiği anlatılmaktadır. Bu örnekler doğrudan D seçeneğindeki \"Çoğu bölgede bazı yiyecekler yılın belirli zamanlarında farklı yerlerde bulunabilirdi\" (\"In most regions, some foods were available in different places at certain times of year.\") genellemesini açıklar.",
            illustrationEmoji = "🏹"
        ),

        // Paragraph 10: Caffeine addictive substance characteristics (2019-YDT Soru 10)
        Grade8TestQuestion(
            id = "yks_p_t53_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 53 (2019-2021 YDT Paragraf Tamamlama II)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Caffeine is a bitter substance found in the beans, leaves, and fruits of plants, where it acts as a natural pesticide. It is found in a wide variety of products, including coffee, tea, soft drinks, candy, and desserts. Caffeine acts as a mood enhancer and provides energy. ---- When heavy coffee drinkers reduce their caffeine intake, for example, they often report being irritable, restless, and drowsy, as well as experiencing strong headaches, and these symptoms may last up to a week.\n\n10. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2019-YDT)",
            optionA = "While most experts feel that consuming small amounts of caffeine during pregnancy is safe, larger amounts of caffeine can be harmful to the foetus.",
            optionB = "It causes accelerated heart and breathing rates, and increases in blood sugar accompanied by decreases in appetite, thus it is used to stay awake and control weight.",
            optionC = "There are many mixed messages about caffeine in the media, and it can be difficult to find information that relates to you.",
            optionD = "Although food authorities list caffeine as a safe food substance, it has at least some characteristics of an addictive substance.",
            optionE = "For those who love and appreciate the flavour of good coffee, but would like to reduce their caffeine intake, there are options.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Boşluktan sonraki cümlede çok kahve içenlerin kafeini azalttıklarında huzursuzluk, yorgunluk ve şiddetli baş ağrıları gibi yoksunluk belirtileri yaşadığı (\"When heavy coffee drinkers reduce their caffeine intake, for example, they often report being irritable...\") anlatılmaktadır. Bu belirtiler bir bağımlılık göstergesidir. Dolayısıyla boşluğa kafeinin bağımlılık yapıcı bir maddenin özelliklerini taşıdığını ifade eden D seçeneği (\"Although food authorities list caffeine as a safe food substance, it has at least some characteristics of an addictive substance.\") getirilmelidir.",
            illustrationEmoji = "☕"
        ),

        // Paragraph 11: Sociology broad range of topics (2020-YDT Soru 11)
        Grade8TestQuestion(
            id = "yks_p_t53_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 53 (2019-2021 YDT Paragraf Tamamlama II)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Sociology is one of a number of social sciences which attempt to understand and explain the behaviour of human beings. Unlike some social sciences, it does not confine itself to one particular area of society. ---- It is hard to think of any significant area of life which has never been the subject of a sociological study.\n\n11. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2020-YDT)",
            optionA = "Indeed, sociologists are concerned with a vast range of topics including shopping, popular music, poverty, and migration.",
            optionB = "In sociology, then, it is essential to understand the social context in which human behaviour takes place.",
            optionC = "A change in society such as the introduction of new technology can lead to new ways of behaving.",
            optionD = "Socialisation is a lifelong process which continues as people change their jobs or roles and as society itself changes.",
            optionE = "At the most basic level, sociology involves understanding the culture of the society in which social action occurs.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Sosyolojinin kendisini toplumun tek bir alanıyla sınırlamadığı (does not confine itself to one particular area) ve devamında hayatın sosyolojik araştırmaya konu olmamış önemli bir alanını düşünmenin zor olduğu belirtilmektedir. Boşluğa sosyologların alışverişten popüler müziğe, yoksulluktan göçe kadar son derece geniş bir konu yelpazesiyle ilgilendiğini pekiştiren A seçeneği (\"Indeed, sociologists are concerned with a vast range of topics including shopping, popular music, poverty, and migration.\") getirilmelidir.",
            illustrationEmoji = "👥"
        ),

        // Paragraph 12: Microwave ovens heating water in food (2020-YDT Soru 12)
        Grade8TestQuestion(
            id = "yks_p_t53_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 53 (2019-2021 YDT Paragraf Tamamlama II)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Microwave ovens do not directly cook food; what they do is heat water. The frequency of microwaves happens to be just right for exciting water molecules. ---- Nearly all food contains water, but microwaves will not cook completely dry food like cornflakes, rice or pasta.\n\n12. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2020-YDT)",
            optionA = "Microwaves are a form of electromagnetic radiation that sits on the spectrum between radio waves and infrared light.",
            optionB = "By spreading their energy evenly through food, the microwaves heat the water in it and the hot water cooks the food.",
            optionC = "Microwave cookery is similar to heating food in a normal oven, except that the microwaves penetrate deeper and more quickly.",
            optionD = "The molecules in the centre of your soup are not heated any quicker than those on the outside.",
            optionE = "Exciting the water molecules means that the food rarely gets much hotter than 100°C, at which water boils.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Mikrodalga fırınların yiyeceği doğrudan pişirmediği, su moleküllerini uyardığı söylenmiştir. Boşlukta bu sürecin nasıl gerçekleştiğini açıklayan B seçeneği (\"By spreading their energy evenly through food, the microwaves heat the water in it and the hot water cooks the food.\" - Enerjilerini yiyeceğe eşit dağıtarak içindeki suyu ısıtır ve sıcak su yiyeceği pişirir) yer almalıdır; ardından gelen 'Nearly all food contains water...' cümlesi de bu su mekanizmasını devam ettirir.",
            illustrationEmoji = "🍲"
        ),

        // Paragraph 13: Soil bacteria map small dominant species (2020-YDT Soru 13)
        Grade8TestQuestion(
            id = "yks_p_t53_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 53 (2019-2021 YDT Paragraf Tamamlama II)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Until now, there has not been a comprehensive map of soil bacteria, but a team of scientists recently took the first steps toward creating one and found out something surprising along the way. These researchers collected nearly 300 soil samples from 18 countries and as many different environments as possible. ---- However, the scientists found that across these different environments on Earth, a relatively small number of bacteria species dominated.\n\n13. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2020-YDT)",
            optionA = "These tiny organisms, which populate every environment, play active roles in many of Earth’s biological processes.",
            optionB = "They create acidic environments, decompose dead organisms and release gases.",
            optionC = "They were expecting to find a diverse array of bacteria species spanning different terrains.",
            optionD = "With this new bacteria list, scientists have a starting point for studying the complex web of ecosystem.",
            optionE = "Of the thousands of individual species of bacteria, only 20 percent of those are known to scientists.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Boşluktan sonraki 'However' (Ancak) zıtlığı, araştırmacıların Dünya'daki farklı ortamlarda nispeten az sayıda bakteri türünün baskın olduğunu bulduklarını belirtmektedir. Bu şaşırtıcı bulgunun öncesinde araştırmacıların beklentisini ifade eden C seçeneği (\"They were expecting to find a diverse array of bacteria species spanning different terrains.\" - Farklı arazileri kapsayan çok çeşitli bakteri türleri bulmayı umuyorlardı) yer almalıdır.",
            illustrationEmoji = "🔬"
        ),

        // Paragraph 14: Carbon cycle in balance pump vs suck out (2020-YDT Soru 14)
        Grade8TestQuestion(
            id = "yks_p_t53_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 53 (2019-2021 YDT Paragraf Tamamlama II)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "The carbon cycle is the natural system that, ideally, creates a balance between carbon emitters (such as humans) and carbon absorbers (such as trees) so that the atmosphere does not contain an increasing amount of carbon dioxide. It is a huge process that involves oceans, land, and air. ---- You can think of it almost as the Earth breathing in and out.\n\n14. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2020-YDT)",
            optionA = "The exchange of carbon dioxide between the ocean and the air happens at the surface of the water.",
            optionB = "The seas’ ability to absorb carbon dioxide has long been known to scientists.",
            optionC = "The carbon cycle is called “in balance” when roughly the same amount of carbon that is being pumped into the air is being sucked out by something else.",
            optionD = "Given the important role that carbon dioxide plays in warming the Earth, you may be surprised by how little of it is in the atmosphere.",
            optionE = "Carbon dioxide is composed of one carbon atom and two oxygen atoms, connected by double bonds.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Paragraf karbon döngüsünün karbon salanlar ile karbon emenler arasında bir denge yarattığını anlatmakta ve boşluktan sonra \"Bunu neredeyse Dünya'nın nefes alıp vermesi olarak düşünebilirsiniz\" demektedir. Boşluğa havaya salınan karbon miktarıyla başka bir şey tarafından emilen karbon miktarının kabaca eşit olması durumunda dengede kabul edildiğini açıklayan C seçeneği (\"The carbon cycle is called “in balance” when roughly the same amount of carbon that is being pumped into the air is being sucked out by something else.\") tam olarak oturmaktadır.",
            illustrationEmoji = "🌍"
        ),

        // Paragraph 15: Renaissance inventions fruitful periods (2020-YDT Soru 15)
        Grade8TestQuestion(
            id = "yks_p_t53_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 53 (2019-2021 YDT Paragraf Tamamlama II)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "The creation of revolutionary products or practices has no timetable. Great minds give birth to innovations as inspiration hits, necessity requires, or happenstance would have it. ---- The Renaissance, for instance, was a period of great intellectual exploration, an era of innovation in arts, philosophy, medicine, engineering, and science. Inventions of the Renaissance include the printing press and movable type. It was also at this time that Leonardo da Vinci (1452–1519) drew the first plans for a flying machine, a precursor to planes and jets that would be devised and developed centuries later.\n\n15. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2020-YDT)",
            optionA = "Human progress is now taking place at an unprecedented pace.",
            optionB = "Nevertheless, the history of the human race can conceivably be called the story of innovation.",
            optionC = "However, there have been a number of specifically fruitful periods of invention throughout history.",
            optionD = "Also, their other inventions go beyond basic human needs to enhance human interaction.",
            optionE = "Furthermore, the invention of the electric bulb is said to be a pure coincidence.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Girişte devrim niteliğindeki icatların bir takvimi olmadığı, ilham geldikçe ortaya çıktığı söylenmiş; boşluktan sonra ise 'The Renaissance, for instance...' denilerek tarihteki en verimli icat ve yenilik dönemlerinden biri örnek verilmiştir. Bu zıtlığı ve örneğe geçişi sağlayan cümle C seçeneğindeki \"However, there have been a number of specifically fruitful periods of invention throughout history.\" (Bununla birlikte, tarih boyunca özellikle verimli birtakım icat dönemleri olmuştur) ifadesidir.",
            illustrationEmoji = "🎨"
        ),

        // Paragraph 16: Aral Sea shrinkage evaporation lack of rainfall (2021-YDT Soru 16)
        Grade8TestQuestion(
            id = "yks_p_t53_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 53 (2019-2021 YDT Paragraf Tamamlama II)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "The Aral Sea is a saltwater body in central Asia. It is bordered by Kazakhstan in the north and Uzbekistan in the south. The Aral Sea once covered an area of 68,000 square kilometres. However, it started to shrink during the second half of the 1900s, as most of the inflowing river water was used for irrigation before it reached the sea. The sea also loses water through evaporation. ---- The Aral has therefore shrunk drastically in its area and volume. By the end of the 1900s, the Aral Sea had lost so much water that the exposed land divided the sea into three separate parts.\n\n16. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2021-YDT)",
            optionA = "The Amu Darya and Syr Darya rivers, which are mainly used for irrigation, are the sea’s two main sources of inflowing water.",
            optionB = "The fishing industry along the Aral Sea has also been virtually destroyed due to a number of factors.",
            optionC = "Also called Lake Aral, the Aral Sea is situated more than 400 kilometres east of the Caspian Sea.",
            optionD = "Scientists view the changes to the Aral Sea as a serious threat to the local environment and human health.",
            optionE = "Because there is not much rainfall, this water is not replaced fast enough to maintain the water level.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Parçada Aral Gölü'nün nehir sularının sulamada kullanılması ve buharlaşma nedeniyle su kaybettiği anlatılmıştır. Boşluktan hemen sonra 'The Aral has therefore shrunk drastically...' denilmektedir. Boşluğa yeterli yağış olmadığı için kaybedilen bu suyun su seviyesini korumaya yetecek hızda yerine konulamadığını belirten E seçeneği (\"Because there is not much rainfall, this water is not replaced fast enough to maintain the water level.\") gelerek 'therefore' (bu nedenle) sonucuna zemin hazırlar.",
            illustrationEmoji = "🌊"
        )
    )

    // --- TEST 54: 2021-2022 YDT Paragraf Tamamlama III (Sorular 17 - 26) ---
    val test54Questions: List<Grade8TestQuestion> = listOf(
        // Paragraph 17: Dancing styles different effects (2021-YDT Soru 17)
        Grade8TestQuestion(
            id = "yks_p_t54_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 54 (2021-2022 YDT Paragraf Tamamlama III)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Several studies have shown that dancing can help to increase feelings of self-worth. In one 2007 study, researchers found that children aged between 11 and 14 who took part in creative movement classes reported improved self-esteem, motivation, and more positive attitudes towards dance, as well as better physical fitness. Dancing has also been shown to reduce feelings of depression. ---- In a study, dancing characterised by relaxed, free-flowing movements helped to improve mood, whereas dancing in a physically contracted way had the opposite effect.\n\n17. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2021-YDT)",
            optionA = "However, different dancing styles have had different effects on people.",
            optionB = "In fact, people are communicating with potential mates when they dance.",
            optionC = "Just five minutes of freestyle dancing can increase creativity.",
            optionD = "Therefore, dancers show improvements both in mood and problem-solving.",
            optionE = "In addition, group dancing can increase a person’s threshold for pain.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Boşluktan sonraki cümlede rahat ve serbest hareketlerle yapılan dansın ruh halini iyileştirdiği, ancak kasılmış hareketlerle yapılan dansın tam tersi etki yarattığı belirtilmiştir. Bu durum farklı dans stillerinin farklı etkiler yarattığını gösterir. Boşluğa A seçeneğindeki \"However, different dancing styles have had different effects on people.\" (Ancak farklı dans stilleri insanlar üzerinde farklı etkiler yaratmıştır) getirilmelidir.",
            illustrationEmoji = "💃"
        ),

        // Paragraph 18: Technology assistance everyday lives (2021-YDT Soru 18)
        Grade8TestQuestion(
            id = "yks_p_t54_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 54 (2021-2022 YDT Paragraf Tamamlama III)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Technology is a powerful component of the modern world. Without technology, many of the most significant feats of the 20th century could not have been achieved, such as sending people to the Moon, erecting skyscrapers, damming enormous rivers, and communicating with friends around the world. ---- We use technology to house, clothe, feed, entertain, and transport ourselves. It is a crucial component of our work, play, education, shopping, and travel.\n\n18. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2021-YDT)",
            optionA = "Our decisions about how to develop technology, and when and where to use it, can make a great difference for future economic, political, and social well-being.",
            optionB = "Not only does technology shape our tools, devices, buildings, and cars, but it also affects our values, ideas, and beliefs.",
            optionC = "However, it is essential for all of us to realise that technology can have destructive consequences when misused.",
            optionD = "Though less often recognised, the most significant power of technology is its assistance in so many aspects of our everyday lives.",
            optionE = "In order to direct technology in the most beneficial ways, we need to know more than science and engineering traditionally offer.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Parçanın ilk kısmında teknolojinin Ay'a insan göndermek ve gökdelenler dikmek gibi devasa başarıları sayılmış; boşluktan sonra ise barınma, giyinme, beslenme ve eğlence gibi gündelik hayatın her anındaki rolü anlatılmıştır. Boşluğa teknolojinin en önemli gücünün günlük hayatımızın pek çok alanına sağladığı destek olduğunu ifade eden D seçeneği (\"Though less often recognised, the most significant power of technology is its assistance in so many aspects of our everyday lives.\") getirilmelidir.",
            illustrationEmoji = "📱"
        ),

        // Paragraph 19: National borders friendly terms lines on map (2021-YDT Soru 19)
        Grade8TestQuestion(
            id = "yks_p_t54_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 54 (2021-2022 YDT Paragraf Tamamlama III)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "The line that separates one country from another is called a border. Sometimes these follow a natural feature, such as a mountain range or a river. On other occasions they follow a straight line, ignoring physical features. ---- However, if there is a conflict, borders may be heavily guarded, and it is often difficult to move from one country to another.\n\n19. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2021-YDT)",
            optionA = "The longest undefended border in the world runs between the US and Canada.",
            optionB = "Politics can play an important role in the creation of borders, for example when one country seeks independence from another.",
            optionC = "When countries are on friendly terms, borders can be little more than lines on a map, easily crossed.",
            optionD = "Generally you can only cross the borders between countries if you have either a passport or the appropriate paperwork.",
            optionE = "While some countries, like Greenland, do not have borders, other countries, like Switzerland, are surrounded by them.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Boşluktan sonra gelen 'However, if there is a conflict...' (Ancak bir çatışma varsa sınırlar yoğun şekilde korunabilir ve geçmek zorlaşır) cümlesi öncesinde barışçıl ve kolay geçiş durumunun anlatıldığını gösterir. C seçeneğindeki \"Ülkeler dostane ilişkiler içindeyken sınırlar haritada kolayca geçilebilen çizgilerden ibaret olabilir\" (\"When countries are on friendly terms, borders can be little more than lines on a map, easily crossed.\") cümlesi tam bir karşıtlık oluşturarak akışı tamamlar.",
            illustrationEmoji = "🗺️"
        ),

        // Paragraph 20: Dogs autistic children timing when child old enough (2021-YDT Soru 20)
        Grade8TestQuestion(
            id = "yks_p_t54_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 54 (2021-2022 YDT Paragraf Tamamlama III)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "The relationship between humans and dogs has been in existence for over 10,000 years, and shows no signs of weakening. But it is changing, as the traditional tasks that dogs perform have been supplemented by new roles. There is evidence that some children with autism-spectrum disorders benefit from the company of a dog. Some such children form intense relationships with animals, seemingly finding them easier to relate to. ---- Otherwise, children tend to ignore pets that were there when they were babies.\n\n20. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2021-YDT)",
            optionA = "However, in order to be the most effective, the dog has to be obtained when the child is old enough to interact with it.",
            optionB = "Getting a dog may not automatically make children healthier, but you need to train it well for that.",
            optionC = "In fact, dogs need to be able to read a child’s body language in order to get the best out of their interactive natures.",
            optionD = "That’s why the capacity of pets to bring people together is made use of in many kinds of therapy.",
            optionE = "It is not known precisely how this occurs, but a dog’s ability to detect minute changes in the child’s body must play a part.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Boşluktan sonraki 'Otherwise, children tend to ignore pets that were there when they were babies' (Aksi takdirde çocuklar bebekliklerinden beri orada olan evcil hayvanları görmezden gelme eğilimindedir) cümlesi, köpeğin çocukla etkileşime girebilecek yaşa geldiğinde edinilmesi şartına (\"the dog has to be obtained when the child is old enough to interact with it\") gönderme yapmaktadır. Bu nedenle doğru yanıt A seçeneğidir.",
            illustrationEmoji = "🐕"
        ),

        // Paragraph 21: Thunderstorm unstable atmosphere (2022-YDT Soru 21)
        Grade8TestQuestion(
            id = "yks_p_t54_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 54 (2021-2022 YDT Paragraf Tamamlama III)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "To form a thunderstorm from a convective cloud, several conditions are necessary. ---- In an unstable atmosphere, the air temperature drops rapidly with height, meaning any bubble of air that begins rising and cooling will remain warmer than its surroundings. At every point in its ascent the rising air acts like a hot air balloon. Since it is warmer and less dense than the surrounding air, it continues to rise.\n\n21. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2022-YDT)",
            optionA = "Severe thunderstorms also may form tornadoes, columns of air spinning at extremely high wind speeds.",
            optionB = "However, among them, most importantly the atmosphere must be unpredictable.",
            optionC = "Severe thunderstorms may include hail, tornadoes, and damaging straight line winds.",
            optionD = "The most severe cause of flooding usually follows short but very intensive thunderstorms.",
            optionE = "In addition, lightning is a giant spark caused by a build-up of static electrical charges.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Paragrafta fırtına oluşumu için çeşitli koşulların gerektiği belirtildikten hemen sonra \"In an unstable atmosphere...\" denilerek atmosferin kararsız/değişken yapısı anlatılmaktadır. Boşluğa bu koşullardan en önemlisinin atmosferin yapısı olduğunu vurgulayan B seçeneği getirilmelidir.",
            illustrationEmoji = "⚡"
        ),

        // Paragraph 22: Korea high technology global player (2022-YDT Soru 22)
        Grade8TestQuestion(
            id = "yks_p_t54_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 54 (2021-2022 YDT Paragraf Tamamlama III)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "If you use a mobile phone, drive a car or watch a television, the chances are that at least one of those objects will have been made in Korea. Korea is one of Asia’s ‘tiger’ economies, a provider of high technology for the world. ---- However, it is not how Koreans see themselves, for Korea has always been pivotal in relations between China and Japan, and it has a long tradition of technological innovation. It was Korea, for example, that pioneered movable metal type, and it did so well before it was utilised in Europe.\n\n22. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2022-YDT)",
            optionA = "It has long been divided between a communist north and a capitalist south, severely hindering technological developments.",
            optionB = "By the year 900, Korea was already a rich, urbanised country and a major player in global trade, based at the end of the famous Silk Road.",
            optionC = "Economic relations since the early 1990s have significantly benefited Chinese start-ups in the absorption of advanced technology.",
            optionD = "Most countries see the technology gap between the Western world and Korea as increasing.",
            optionE = "The outside world commonly view Korea as a relatively new player in the global economy.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Boşluktan sonra gelen \"However, it is not how Koreans see themselves, for Korea ... has a long tradition of technological innovation\" (Ancak Koreliler kendilerini böyle görmez, çünkü Kore'nin köklü bir teknolojik yenilik geleneği vardır) cümlesi, öncesinde Kore'nin dış dünya tarafından yeni bir oyuncu olarak görüldüğünü belirten E seçeneğini (\"The outside world commonly view Korea as a relatively new player in the global economy.\") gerektirir.",
            illustrationEmoji = "🇰🇷"
        ),

        // Paragraph 23: History written from different viewpoints (2022-YDT Soru 23)
        Grade8TestQuestion(
            id = "yks_p_t54_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 54 (2021-2022 YDT Paragraf Tamamlama III)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "History can be written from many different viewpoints. A 19th-century European writing shortly after the French Revolution is likely to have very different interests from a Chinese bureaucrat living in the 2nd century BCE, or a 10th-century Muslim traveller. Moreover, the interpretation of facts is always open to dispute, and historians often disagree about how one fact is linked with another. ---- The perspective of chroniclers such as the French scholar Geoffrey Villehardouin on the Fourth Crusade, is very different from that of his contemporary on the opposing side, the Arab historian Ibn al-Athir.\n\n23. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2022-YDT)",
            optionA = "Throughout history itself, we see evidence of different ideas about the same events.",
            optionB = "History is an incomplete puzzle, made up of fragments from the evidence that is available.",
            optionC = "Names for eras and ages may not necessarily have been used at the time, but now they serve to break down the past into convenient blocks.",
            optionD = "We can never directly experience the past — we can never know how it felt to be a gladiator fighting in the Colosseum of ancient Rome.",
            optionE = "Historians ask not only ‘what happened?’, but also ‘why did it happen?’ and ‘what were the consequences?’.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Tarihin farklı bakış açılarından yazılabileceği anlatıldıktan sonra, Dördüncü Haçlı Seferi hakkında karşıt taraflardan Fransız Villehardouin ile Arap tarihçi İbnü'l-Esir'in aynı olaya çok farklı açılardan baktığı örneklenmiştir. Bu somut örneği karşılayan A seçeneğindeki \"Tarihin bizzat kendisi boyunca aynı olaylar hakkında farklı fikirlerin kanıtlarını görürüz\" (\"Throughout history itself, we see evidence of different ideas about the same events.\") ifadesidir.",
            illustrationEmoji = "📜"
        ),

        // Paragraph 24: Human environment interaction pluses and minuses (2022-YDT Soru 24)
        Grade8TestQuestion(
            id = "yks_p_t54_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 54 (2021-2022 YDT Paragraf Tamamlama III)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "How do humans and the environment affect each other? There are three key concepts to the interaction between humans and the environment: humans adapt to the environment; humans modify the environment; and humans depend on the environment. ---- For example, clearing a forest for farming produces food, but also destroys trees. Burning coal provides energy, but also pollutes the air.\n\n24. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2022-YDT)",
            optionA = "Most of the changes people make on the environment are intentional, such as building wide tunnels through mountains.",
            optionB = "Humans have always had a huge impact on the environment, by changing or trying to blend in with their surroundings.",
            optionC = "The environment provides food and shelter to humans and various sources of energy to maintain their lives.",
            optionD = "Some particular actions that humans carry out have pluses and minuses for them and the environment.",
            optionE = "The environment can shape laws, customs, lifestyles, and economic activities of humans to a great extent.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Boşluktan hemen sonra verilen örnekte çiftçilik için ormanı yok etmenin hem yiyecek sağladığı (artı) hem de ağaçları yok ettiği (eksi), kömür yakmanın hem enerji sağladığı (artı) hem de havayı kirlettiği (eksi) anlatılmıştır. Bu artı ve eksileri özetleyen D seçeneğindeki \"Some particular actions that humans carry out have pluses and minuses for them and the environment.\" cümlesi tam olarak oturmaktadır.",
            illustrationEmoji = "🌱"
        ),

        // Paragraph 25: Bronze alloy does not wear away easily (2022-YDT Soru 25)
        Grade8TestQuestion(
            id = "yks_p_t54_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 54 (2021-2022 YDT Paragraf Tamamlama III)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Mixing the metals copper and tin creates bronze. Bronze, like other mixtures of metals, is called an alloy. Bronze is harder and stronger than copper. ---- For these reasons bronze is often used to make tools and machinery. Bronze is also used to make electrical hardware, springs, fasteners, and coins. Bronze has been the most popular metal for making statues and other artistic objects since ancient times.\n\n25. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2022-YDT)",
            optionA = "Bronze also changes colours when exposed to air and water.",
            optionB = "Bronze is also used for making life-sized sculptures of people and animals.",
            optionC = "It also does not wear away as easily as either copper or tin.",
            optionD = "The earliest bronzes date back to the late 4th millennium BCE.",
            optionE = "Bronze is the traditional name for a broad range of alloys of copper.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Bronzun bakırdan daha sert ve güçlü olduğu söylendikten sonra, boşluğun ardından \"For these reasons bronze is often used to make tools and machinery\" (Bu nedenlerden dolayı bronz alet ve makine yapımında sıkça kullanılır) denilmektedir. Boşluğa bronzun bakır veya kalay kadar kolay aşınmadığını da ekleyen C seçeneği (\"It also does not wear away as easily as either copper or tin.\") bu nedenler zincirini tamamlar.",
            illustrationEmoji = "🥉"
        ),

        // Paragraph 26: Merchandising across films and media types (2022-YDT Soru 26)
        Grade8TestQuestion(
            id = "yks_p_t54_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 54 (2021-2022 YDT Paragraf Tamamlama III)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Merchandising is the process by which goods are produced in association with a media product, which can then be sold to consumers. Many successful films, such as Star Wars or Spiderman, have greatly increased their revenues by licensing the ideas, script, images or music from the film to companies which will release products associated with the film. Associated with Star Wars, for instance, are toys, books, clothes and games. While merchandising is not new and has been connected to a range of artists in the past, the process is now seen as central to promotion of media products themselves. ---- For example, computer games have toys and books associated with them and rock groups sell T-shirts.\n\n26. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2022-YDT)",
            optionA = "There was an explosion of goods associated with the rock group The Beatles in the 1960s.",
            optionB = "Merchandising is clearest in film, though other forms of media seek to maximise revenues from their successes in the same way.",
            optionC = "In a few cases, revenue from merchandising has matched or even exceeded revenue from the original media.",
            optionD = "When you promote a product too much, consumers may become uninterested in buying the goods.",
            optionE = "Filmmaking is a collaborative process, but the nature of the normal structure of how media is produced is questioned.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Paragrafta sinema filmlerindeki lisanslı ürün satışı (Star Wars, Spiderman) anlatıldıktan sonra, boşluktan hemen sonra bilgisayar oyunlarının oyuncak ve kitaplarının olması, rock gruplarının tişört satması örneği verilmiştir. Bu geçişi sağlayan B seçeneğindeki \"Merchandising is clearest in film, though other forms of media seek to maximise revenues from their successes in the same way.\" (Ürün satışı en belirgin şekilde sinemada görülse de diğer medya türleri de başarılarından aynı şekilde gelir elde etmeye çalışır) ifadesidir.",
            illustrationEmoji = "🛍️"
        )
    )
}
