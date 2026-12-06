package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * Extra test questions for Theme 8: Science and Innovation / Science & Technology (Batch 1: Tests 9, 10, 11).
 * Contains Questions 1-30:
 * - Test 9: Cloze Test 1 & 2 (Questions 1 - 10)
 * - Test 10: Cloze Test 3 & 4 (Questions 11 - 20)
 * - Test 11: Sentence Completion & Reading (Questions 21 - 30)
 */
object Theme8ExtraTestsPart1 {

    private const val PASSAGE_ONLINE_MARKETING = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Any company wishing to have a strong digital presence must consider the pros and cons of online marketing. (1)---- the growing popularity of digital platforms, businesses can reach a global audience more easily and economically. This approach provides valuable (2)---- into customer behaviour through data analytics, enabling companies to improve their strategies effectively. (3)----, online marketing also has its drawbacks. (4)---- considering the competition, it becomes evident that standing out in a crowded online marketplace is challenging. (5)---- continuous updates and engagement, online marketing demands a significant investment of time and money. Despite these challenges, many businesses find online marketing to be a crucial component of their overall strategy."""

    private const val PASSAGE_VERTICAL_FARMING = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Vertical gardens and farms are becoming popular in urban areas, as people can grow plants in environments where traditional farming is not feasible. Skyscrapers with vertical farms are planned (6)---- in major cities worldwide. However, their construction is (7)---- discussed by many. Supporters claim that the farms are highly efficient (8)---- their ability to cultivate crops with less water and space compared to traditional methods. Opponents, on the other hand, see it as more of an unnatural agriculture. (9)---- these systems offer numerous benefits, more energy requirements, high initial costs, and the need for advanced technology are often the focus of criticism. All in all, it seems that vertical farming may contribute to a more sustainable future (10)---- the right economic and technological conditions."""

    private const val PASSAGE_FIRST_COMPUTERS = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Imagine a room-sized machine capable of performing calculations. Now, think of it as being thousands of times faster than a human, yet taking days to (11)---- for each task. Welcome to the world of the first computers! (12)---- in the 1940s, the ENIAC was the earliest electronic general-purpose computer. This massive machine, which occupied a large room and weighed about 30 tonnes, marked the beginning of computer technology. (13)---- its invention, computing was done manually or with mechanical devices. ENIAC made the computing process much faster than before, (14)---- it was not as fast as today’s computers and laid the groundwork for modern computers. Despite all the advancements since then, the world still had to wait (15)---- the late 1970s for the concept of a personal computer."""

    private const val PASSAGE_AGRI_BIOTECH = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Agricultural biotechnology involves the use of scientific techniques to modify plants, animals, and organisms for agricultural purposes. (16)---- this type of technology, scientists can manipulate the genetic makeup of crops to enhance traits such as resistance to pests and diseases or tolerance to environmental stresses like drought. It also enables the production of crops with improved nutritional value, (17)---- global food security. However, concerns exist regarding the (18)---- environmental and health impacts of genetically modified organisms. (19)----, extensive testing and strict regulations are essential to ensuring the safety of biotech products. (20)---- controversy, agricultural biotechnology continues to play a significant role in increasing crop yields and addressing food challenges worldwide."""

    private const val PASSAGE_VR_EDUCATION = """29. - 30. soruları aşağıdaki parçaya göre cevaplayınız.

Using a virtual reality (VR) headset in education is an exciting advance that can potentially improve learning experiences. This invention allows students to examine artificial environments and carry out complex simulations, which can make learning more engaging and precise. For example, students can explore historical sites, conduct scientific experiments, or even practise speaking a new language in realistic settings. In addition to regular courses, teachers can devise lessons that reveal insights into subjects, helping students understand them more accurately. Although the initial process might seem complicated, consistent use can lead to measurable progress. Some students might find it difficult to adapt, but with support, these issues can be dealt with effectively. While the cost might be relatively high, the educational benefits are extensive, making VR a feasible option for modern classrooms. With the help of VR headsets, educators can help students maintain interest and focus, as well as reduce any potential learning deficit."""

    // =========================================================================
    // Test 9 (Questions 1 - 10): Cloze Tests 1 & 2
    // =========================================================================
    val test9Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t9_q1",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_ONLINE_MARKETING,
            questionText = "1. (1)----",
            optionA = "On behalf of",
            optionB = "Apart from",
            optionC = "In view of",
            optionD = "For fear of",
            optionE = "As opposed to",
            correctOption = "C",
            explanation = "'In view of' (... göz önüne alındığında, ...-den ötürü, dikkate alınarak) anlamına gelir. 'In view of the growing popularity of digital platforms...' cümlesinde, dijital platformların artan popülaritesi göz önüne alındığında işletmelerin küresel bir kitleye daha kolay ulaşabileceği belirtilmektedir.",
            illustrationEmoji = "📈"
        ),
        Grade8TestQuestion(
            id = "th8_t9_q2",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_ONLINE_MARKETING,
            questionText = "2. (2)----",
            optionA = "deficit",
            optionB = "insight",
            optionC = "process",
            optionD = "outbreak",
            optionE = "suspicion",
            correctOption = "B",
            explanation = "'insight into' (bir konuyu derinlemesine anlama, kavrayış, içgörü) anlamına gelir. Veri analitiği sayesinde müşteri davranışlarına dair değerli içgörüler (valuable insight) sunulduğu ifade edilmektedir.",
            illustrationEmoji = "🔍"
        ),
        Grade8TestQuestion(
            id = "th8_t9_q3",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_ONLINE_MARKETING,
            questionText = "3. (3)----",
            optionA = "Moreover",
            optionB = "Therefore",
            optionC = "Instead",
            optionD = "However",
            optionE = "For instance",
            correctOption = "D",
            explanation = "Önceki cümlede online pazarlamanın stratejileri geliştirmedeki yararları anlatılmışken, bu cümlede dezavantajlarından ('also has its drawbacks') bahsedilmektedir. İki durum arasındaki zıtlığı 'However' (ancak, yine de) bağlacı sağlar.",
            illustrationEmoji = "⚖️"
        ),
        Grade8TestQuestion(
            id = "th8_t9_q4",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_ONLINE_MARKETING,
            questionText = "4. (4)----",
            optionA = "Upon",
            optionB = "Outside",
            optionC = "Under",
            optionD = "In",
            optionE = "Near",
            correctOption = "A",
            explanation = "'Upon + Ving' zaman ve koşul belirterek '... yapıldığında / üzerine' anlamı katar. 'Upon considering the competition...' (Rekabet göz önüne alındığında / düşünüldüğünde...) anlamında kullanılır.",
            illustrationEmoji = "🎯"
        ),
        Grade8TestQuestion(
            id = "th8_t9_q5",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_ONLINE_MARKETING,
            questionText = "5. (5)----",
            optionA = "Required",
            optionB = "To have required",
            optionC = "Requiring",
            optionD = "To require",
            optionE = "Having been required",
            correctOption = "C",
            explanation = "Cümle başında etken (active) bir kısaltma (participle) yapısı gerekmektedir: 'Requiring continuous updates and engagement, online marketing demands...' (Sürekli güncellemeler ve etkileşim gerektiren online pazarlama, ciddi bir zaman ve para yatırımı talep eder).",
            illustrationEmoji = "⏳"
        ),
        Grade8TestQuestion(
            id = "th8_t9_q6",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_VERTICAL_FARMING,
            questionText = "6. (6)----",
            optionA = "building",
            optionB = "to be built",
            optionC = "to have been built",
            optionD = "being built",
            optionE = "to build",
            correctOption = "B",
            explanation = "'be planned to V' kalıbı edilgen (passive) olarak 'to be built' şeklinde kullanılır: 'Skyscrapers with vertical farms are planned to be built in major cities worldwide.' (Dikey çiftliklere sahip gökdelenlerin dünya genelindeki büyük şehirlerde inşa edilmesi planlanmaktadır).",
            illustrationEmoji = "🏙️"
        ),
        Grade8TestQuestion(
            id = "th8_t9_q7",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_VERTICAL_FARMING,
            questionText = "7. (7)----",
            optionA = "gratefully",
            optionB = "necessarily",
            optionC = "measurably",
            optionD = "divisively",
            optionE = "variably",
            correctOption = "D",
            explanation = "Metnin devamında destekleyenler (supporters) ve karşı çıkanlar (opponents) şeklinde iki farklı görüş anlatılmaktadır. Bu nedenle inşa edilmeleri 'divisively' (fikir ayrılıkları yaratacak şekilde / bölünmelere yol açarak) tartışılmaktadır.",
            illustrationEmoji = "🗣️"
        ),
        Grade8TestQuestion(
            id = "th8_t9_q8",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_VERTICAL_FARMING,
            questionText = "8. (8)----",
            optionA = "in contrast with",
            optionB = "on account of",
            optionC = "as opposed to",
            optionD = "in advance of",
            optionE = "aside from",
            correctOption = "B",
            explanation = "'on account of' (-den ötürü, nedeniyle, sebebiyle) bir edattır ve kendisinden sonra isim alır: 'highly efficient on account of their ability to cultivate crops with less water...' (daha az su ile mahsul yetiştirme yeteneklerinden ötürü son derece verimli).",
            illustrationEmoji = "🌱"
        ),
        Grade8TestQuestion(
            id = "th8_t9_q9",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_VERTICAL_FARMING,
            questionText = "9. (9)----",
            optionA = "Much though",
            optionB = "Being that",
            optionC = "By the time",
            optionD = "Now that",
            optionE = "Unless",
            correctOption = "A",
            explanation = "'Much though' (Her ne kadar ... ise de / -e rağmen) bir zıtlık bağlacıdır: 'Much though these systems offer numerous benefits, more energy requirements... are often the focus of criticism' (Bu sistemler sayısız fayda sunsa da, yüksek enerji ihtiyacı eleştirilerin odak noktasıdır).",
            illustrationEmoji = "⚡"
        ),
        Grade8TestQuestion(
            id = "th8_t9_q10",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_VERTICAL_FARMING,
            questionText = "10. (10)----",
            optionA = "outside of",
            optionB = "for",
            optionC = "under",
            optionD = "along",
            optionE = "behind",
            correctOption = "C",
            explanation = "'under the right economic and technological conditions' (doğru ekonomik ve teknolojik koşullar altında) kalıbında koşullar için 'under' edatı kullanılır.",
            illustrationEmoji = "🌿"
        )
    )

    // =========================================================================
    // Test 10 (Questions 11 - 20): Cloze Tests 3 & 4
    // =========================================================================
    val test10Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t10_q11",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_FIRST_COMPUTERS,
            questionText = "11. (11)----",
            optionA = "give in",
            optionB = "carry out",
            optionC = "set up",
            optionD = "put through",
            optionE = "take on",
            correctOption = "C",
            explanation = "'set up' (kurmak, hazırlamak, yapılandırmak) anlamına gelir. İlk bilgisayarların her bir işlem veya görev için günlerce kurulması ve ayarlanması ('taking days to set up for each task') gerekiyordu.",
            illustrationEmoji = "🖥️"
        ),
        Grade8TestQuestion(
            id = "th8_t10_q12",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_FIRST_COMPUTERS,
            questionText = "12. (12)----",
            optionA = "Developed",
            optionB = "To be developed",
            optionC = "Developing",
            optionD = "To have developed",
            optionE = "Having developed",
            correctOption = "A",
            explanation = "Cümle başında geçmişte tamamlanmış edilgen bir kısaltma (past participle) aranmaktadır: 'Developed in the 1940s, the ENIAC was the earliest electronic general-purpose computer' (1940'larda geliştirilen ENIAC, ilk elektronik genel amaçlı bilgisayardı).",
            illustrationEmoji = "⚙️"
        ),
        Grade8TestQuestion(
            id = "th8_t10_q13",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_FIRST_COMPUTERS,
            questionText = "13. (13)----",
            optionA = "Regardless of",
            optionB = "Contrary to",
            optionC = "On behalf of",
            optionD = "Prior to",
            optionE = "As well as",
            correctOption = "D",
            explanation = "'Prior to' (-den önce) anlamına gelir. 'Prior to its invention, computing was done manually or with mechanical devices' (İcadından önce, hesaplamalar elle veya mekanik aygıtlarla yapılıyordu).",
            illustrationEmoji = "⏳"
        ),
        Grade8TestQuestion(
            id = "th8_t10_q14",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_FIRST_COMPUTERS,
            questionText = "14. (14)----",
            optionA = "or",
            optionB = "so",
            optionC = "as",
            optionD = "though",
            optionE = "when",
            correctOption = "D",
            explanation = "'though' (her ne kadar ... olsa da) bir zıtlık bağlacıdır: 'ENIAC made the computing process much faster than before, though it was not as fast as today’s computers...' (Günümüz bilgisayarları kadar hızlı olmasa da, ENIAC hesaplama sürecini eskisinden çok daha hızlı hale getirdi).",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "th8_t10_q15",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_FIRST_COMPUTERS,
            questionText = "15. (15)----",
            optionA = "around",
            optionB = "past",
            optionC = "by",
            optionD = "along",
            optionE = "until",
            correctOption = "E",
            explanation = "'wait until the late 1970s' (-e kadar beklemek). Dünya kişisel bilgisayar kavramı için 1970'lerin sonlarına kadar beklemek zorunda kaldı.",
            illustrationEmoji = "🕰️"
        ),
        Grade8TestQuestion(
            id = "th8_t10_q16",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_AGRI_BIOTECH,
            questionText = "16. (16)----",
            optionA = "Under",
            optionB = "In",
            optionC = "Upon",
            optionD = "Near",
            optionE = "Outside",
            correctOption = "A",
            explanation = "'Under this type of technology' (Bu teknoloji kapsamında / çatısı altında). Bilim insanları bu teknoloji altında ekinlerin genetik yapısını manipüle edebilmektedir.",
            illustrationEmoji = "🧬"
        ),
        Grade8TestQuestion(
            id = "th8_t10_q17",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_AGRI_BIOTECH,
            questionText = "17. (17)----",
            optionA = "to have contributed to",
            optionB = "to contribute to",
            optionC = "having contributed to",
            optionD = "contributing to",
            optionE = "to be contributing to",
            correctOption = "D",
            explanation = "Virgülden sonra bir sonuç bildiren aktif participle (-ing) yapısı kullanılır: '..., contributing to global food security' (böylece küresel gıda güvenliğine katkıda bulunarak).",
            illustrationEmoji = "🌾"
        ),
        Grade8TestQuestion(
            id = "th8_t10_q18",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_AGRI_BIOTECH,
            questionText = "18. (18)----",
            optionA = "feasible",
            optionB = "sufficient",
            optionC = "artificial",
            optionD = "potential",
            optionE = "insightful",
            correctOption = "D",
            explanation = "'potential environmental and health impacts' = olası / potansiyel çevresel ve sağlık etkileri. GDO'lu organizmaların gelecekte ortaya çıkabilecek olası zararlarına yönelik endişeleri ifade etmek için 'potential' sıfatı uygundur.",
            illustrationEmoji = "⚠️"
        ),
        Grade8TestQuestion(
            id = "th8_t10_q19",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_AGRI_BIOTECH,
            questionText = "19. (19)----",
            optionA = "Therefore",
            optionB = "Nevertheless",
            optionC = "Otherwise",
            optionD = "For example",
            optionE = "By comparison",
            correctOption = "A",
            explanation = "Önceki cümlede potansiyel çevresel ve sağlık etkileriyle ilgili endişelerin bulunduğu belirtilmiş, bu sebeple kapsamlı testlerin ve sıkı denetimlerin şart olduğu vurgulanmıştır. Bu neden-sonuç ilişkisini 'Therefore' (Bu nedenle / Dolayısıyla) bağlacı kurar.",
            illustrationEmoji = "🔬"
        ),
        Grade8TestQuestion(
            id = "th8_t10_q20",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_AGRI_BIOTECH,
            questionText = "20. (20)----",
            optionA = "Besides",
            optionB = "For fear of",
            optionC = "Despite",
            optionD = "Instead of",
            optionE = "Owing to",
            correctOption = "C",
            explanation = "'Despite controversy' (Tartışmalara rağmen). Tarımsal biyoteknoloji etrafındaki tüm tartışmalara rağmen ürün verimini artırmada önemli bir rol oynamaya devam etmektedir.",
            illustrationEmoji = "🌽"
        )
    )

    // =========================================================================
    // Test 11 (Questions 21 - 30): Sentence Completion & Reading
    // =========================================================================
    val test11Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t11_q21",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "21. ----; however, further research is needed to optimise its accuracy and reliability for widespread use in healthcare.",
            optionA = "Wearable devices have become increasingly popular for monitoring health and activity levels",
            optionB = "Wearable technology in healthcare follows a distinct roadmap from traditional medical devices",
            optionC = "Most medical wearables allow seamless integration with smartphones and other devices",
            optionD = "Healthcare providers must analyse the data from wearable devices carefully before making medical decisions",
            optionE = "Wearable technology has shown promise in detecting diseases early, such as diabetes",
            correctOption = "E",
            explanation = "İkinci kısımdaki 'its accuracy and reliability' (doğruluğu ve güvenilirliği) tekil zamiri 'Wearable technology' ifadesine atıf yapmaktadır. Ayrıca E seçeneği erken teşhis konusunda umut vaat ettiğini belirtirken 'however' ile yaygın kullanım için daha fazla araştırmaya ihtiyaç duyulduğu zıtlığı tamamlanır.",
            illustrationEmoji = "⌚"
        ),
        Grade8TestQuestion(
            id = "th8_t11_q22",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "22. Now that we have discovered many exoplanets in the habitable zone of distant stars, ----.",
            optionA = "we have not yet found any evidence of extraterrestrial life within our solar system",
            optionB = "space travel might become more accessible to private individuals as costs decrease",
            optionC = "our focus in space exploration shifts towards studying their atmospheres for signs of life",
            optionD = "the understanding of the universe requires continuous exploration and collaboration among scientists",
            optionE = "there are numerous challenges associated with long-duration space missions",
            correctOption = "C",
            explanation = "'Now that...' (-dığına göre / mademki) yapısıyla uzak yıldızların yaşanabilir bölgesinde birçok ötegezegen keşfettiğimize göre, uzay araştırmalarındaki odağımızın bu gezegenlerin atmosferlerinde yaşam izleri aramaya kaydığı belirtilmektedir ('their atmospheres' ötegezegenlere atıfta bulunur).",
            illustrationEmoji = "🪐"
        ),
        Grade8TestQuestion(
            id = "th8_t11_q23",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "23. Although everyday devices like mobile phones and Wi-Fi routers emit electromagnetic waves, ----.",
            optionA = "there are still potential risks while enjoying the benefits of modern technology",
            optionB = "current research indicates that their levels are generally safe for human health",
            optionC = "this has raised concerns about its potential harm to the development of children recently",
            optionD = "there is an ongoing scientific investigation into their long-term health effects",
            optionE = "excessive exposure causes headaches, sleep disturbances, and even more severe conditions",
            correctOption = "B",
            explanation = "'Although...' (her ne kadar elektromanyetik dalga yaysalar da) zıtlık cümlesini en mantıklı tamamlayan yargı B seçeneğidir: 'güncel araştırmalar seviyelerinin insan sağlığı açısından genellikle güvenli olduğunu göstermektedir' ('their levels are generally safe for human health').",
            illustrationEmoji = "📡"
        ),
        Grade8TestQuestion(
            id = "th8_t11_q24",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "24. ---- even when they fail to prove their hypotheses in their scientific endeavour.",
            optionA = "Some experiments foster collaboration and debate within the scientific community",
            optionB = "Sharing negative results prevents others from repeating the same mistakes",
            optionC = "Scientists may feel discouraged and question the validity of their research approach",
            optionD = "Astronauts gain valuable experience in problem-solving and adaptability during the simulation process",
            optionE = "Scientists contribute to the advancement of knowledge through the insights gained",
            correctOption = "E",
            explanation = "Cümlenin sonundaki 'they fail to prove their hypotheses' öznesi çoğul bilim insanlarına işaret eder. E seçeneğindeki 'Bilim insanları, bilimsel çabalarında hipotezlerini kanıtlayamasalar bile elde ettikleri içgörüler yoluyla bilginin ilerlemesine katkıda bulunurlar' ifadesi anlam ve gramer olarak kusursuzdur.",
            illustrationEmoji = "🧪"
        ),
        Grade8TestQuestion(
            id = "th8_t11_q25",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "25. ----, it is crucial for individuals and businesses to adapt quickly in order to stay competitive in the market.",
            optionA = "If businesses focus on maximising their profits without considering the consequences of their decisions",
            optionB = "As long as companies keep placing a higher value on outdated business practices than they do on innovation",
            optionC = "Since focusing too heavily on current technological trends may divert attention from long-term strategies",
            optionD = "Even though many organisations make consistent investments in updating their technological capabilities",
            optionE = "Seeing that the pace of technological change can make even the latest technologies obsolete within months",
            correctOption = "E",
            explanation = "'Seeing that...' (-dığı için, mademki) sebep bildirir: Teknolojik değişimin hızı en yeni teknolojileri bile aylar içinde eskimiş (obsolete) hale getirebildiğinden ötürü, bireylerin ve işletmelerin piyasada rekabetçi kalabilmek için hızla uyum sağlamaları hayati önem taşır.",
            illustrationEmoji = "⚡"
        ),
        Grade8TestQuestion(
            id = "th8_t11_q26",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "26. Living organisms function in a complex manner that requires various biological systems to work together; ----.",
            optionA = "similarly, researchers still conduct studies to fully understand the way that these systems influence one another",
            optionB = "namely, this delicate coordination is sometimes vulnerable to breakdowns, which can cause some health issues",
            optionC = "however, the harmony between these systems is a critical factor in the organism’s ability to pass on genes",
            optionD = "to illustrate, developmental processes can change their structure and function over the lifespan of the organism",
            optionE = "for this reason, even a small disruption in one system can have widespread effects on the entire organism",
            correctOption = "E",
            explanation = "Canlı organizmaların çeşitli biyolojik sistemlerin bir arada çalışmasını gerektiren karmaşık bir düzende işlemesi gerçeği, 'for this reason' (bu nedenle) ifadesiyle tek bir sistemdeki küçük bir aksamanın bile tüm organizma üzerinde geniş çaplı etkilere yol açabileceği sonucuna mantıksal olarak bağlanır.",
            illustrationEmoji = "🫀"
        ),
        Grade8TestQuestion(
            id = "th8_t11_q27",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "27. Astronomers observe, analyse, and interpret the movements, compositions, and behaviours of celestial bodies; ----.",
            optionA = "however, these findings are crucial for studying the early universe and the formation of the first galaxies",
            optionB = "consequently, this discovery expands our knowledge of black holes and the dynamic processes",
            optionC = "otherwise, many of them work in academia, research institutions, or government agencies such as NASA",
            optionD = "that is, they try to understand the universe’s secrets and the underlying principles that govern it",
            optionE = "even so, they work in education, sharing their knowledge and passion for astronomy with students",
            correctOption = "D",
            explanation = "'that is' (yani, diğer bir deyişle) önceki cümlenin özetini ve açıklamasını sunar: Gök cisimlerinin hareketlerini ve yapılarını gözlemleyip yorumlamaları, diğer bir deyişle evrenin sırlarını ve onu yöneten temel ilkeleri anlamaya çalışmaları anlamına gelir.",
            illustrationEmoji = "🔭"
        ),
        Grade8TestQuestion(
            id = "th8_t11_q28",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "28. ----, they will be able to stay ahead of the game in today’s fast-developing business world.",
            optionA = "As long as companies remain committed to embracing innovation and investing in digital transformation",
            optionB = "Although science technologies have dramatically improved various aspects of our lives",
            optionC = "Whereas digital marketing firms involve a broad range of strategies and tactics aimed at promoting products",
            optionD = "Since traditional advertising methods are overshadowed by influencers who can engage with their followers online",
            optionE = "Unless some businesses commit to fostering a culture of creativity, agility, and forward-thinking",
            correctOption = "A",
            explanation = "'As long as companies remain committed to embracing innovation and investing in digital transformation' (Şirketler yeniliği benimsemeye ve dijital dönüşüme yatırım yapmaya kararlı kaldıkları sürece), hızlı gelişen iş dünyasında bir adım önde olmayı ('stay ahead of the game') başarabileceklerdir.",
            illustrationEmoji = "🚀"
        ),
        Grade8TestQuestion(
            id = "th8_t11_q29",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_VR_EDUCATION,
            questionText = "29. One can understand from the passage that ----.",
            optionA = "VR headsets are primarily used for entertainment purposes in education",
            optionB = "the cost of VR headsets is negligible, making them accessible to all schools",
            optionC = "students can discover simulated settings, making learning more interesting and accurate",
            optionD = "the use of VR headsets eliminates the need for traditional teaching methods entirely",
            optionE = "the use of VR headsets in education has been extensively proven to be without any challenges",
            correctOption = "C",
            explanation = "Metinde geçen 'This invention allows students to examine artificial environments and carry out complex simulations, which can make learning more engaging and precise' cümlesi doğrudan C seçeneği ile örtüşmektedir: 'öğrenciler simüle edilmiş ortamları keşfedebilir, bu da öğrenmeyi daha ilgi çekici ve doğru hale getirir'.",
            illustrationEmoji = "🥽"
        ),
        Grade8TestQuestion(
            id = "th8_t11_q30",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_VR_EDUCATION,
            questionText = "30. Which of the following is true according to the passage about VR headsets?",
            optionA = "They are easy to set up and use without any need for support.",
            optionB = "VR headsets are mainly used for history classes to discover ancient places.",
            optionC = "Students using them can only benefit if they are already proficient with technology.",
            optionD = "Regular use of virtual reality headsets can result in demonstrable improvements in learning.",
            optionE = "The use of virtual reality headsets makes traditional educational materials obsolete.",
            correctOption = "D",
            explanation = "Metinde açıkça belirtilen 'Although the initial process might seem complicated, consistent use can lead to measurable progress' (Düzenli/tutarlı kullanım ölçülebilir ilerlemeye yol açabilir) cümlesi D seçeneğindeki 'Regular use of virtual reality headsets can result in demonstrable improvements in learning' yargısıyla birebir aynı anlamdadır.",
            illustrationEmoji = "📊"
        )
    )

}
