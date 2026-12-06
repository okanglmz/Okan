package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * Theme 1 Extra Tests Part 1 contains Tests 3 to 7 (10 questions each, 50 questions total):
 * Test 3: Cloze Test - Aikido & Skydiving (Q1-10)
 * Test 4: Cloze Test - Origami & Kayaking (Q11-20)
 * Test 5: Sentence Completion & Reading (Q21-30)
 * Test 6: Reading Comprehension (Q31-40)
 * Test 7: Dialogue Completion & Restatement (Q41-50)
 */
object Theme1ExtraTestsPart1 {

    private const val AIKIDO_PASSAGE = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Aikido is a martial art that teaches you to defend yourself without hurting the attacker. In the 1920s, Morihei Ueshiba (1)---- it in Japan. He combined different techniques from (2)---- martial arts, such as jujitsu and judo. In aikido, you learn to use the attacker’s energy and movements to protect yourself. It is not (3)---- fighting back directly, but using their own momentum to gain control peacefully. Ueshiba (4)---- aikido to be a means for people to find harmony within themselves and with others. Briefly, practising aikido teaches a balance between power and control, (5)---- successful self-defence depends on mastery of both."""

    private const val SKYDIVING_PASSAGE = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Skydiving is popular among adventure-seekers who want to experience the thrill (6)---- freefalling nowadays. It involves jumping from an aircraft and freefalling through the sky. Participants (7)---- it individually or in groups, and they use a parachute to come down slowly and land safely. It requires (8)---- focus, courage, and training. (9)----, before the first experience, they learn proper techniques for exiting the plane, controlling body position, and landing safely. This helps participants handle the (10)---- sensory experience and ensures a successful jump. Adventurers can have an unforgettable aerial adventure."""

    private const val ORIGAMI_PASSAGE = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Origami is the Japanese art of paper folding and captivates enthusiasts worldwide. It is an easy and engaging activity, (11)---- it requires just a sheet of paper and a set of folding instructions. One does not need to have the (12)---- to create complex designs; simple shapes and folds can still produce incredible results. (13)---- its aesthetic beauty, origami reduces stress and promotes relaxation as enthusiasts focus on the rhythmic moves. According to (14)---- people, the joy of designing something extraordinary from a humble piece of paper makes it a timeless hobby. So, origami (15)---- hobbyists for centuries."""

    private const val KAYAKING_PASSAGE = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Kayaking is an economical and beneficial activity for (16)---- ages and skill levels. It offers opportunities to acquire new skills and build confidence while you (17)---- nature’s wonders. There may be some occasional rivalries, (18)---- the focus should be on personal accomplishment rather than competition in general. There is a prevalent outdoor pursuit (19)---- kayaking, and it offers essential facilities for a safe and enjoyable experience. (20)----, it serves as a substitute for traditional exercise. Kayaking may be the perfect choice for those who are looking for a thrilling yet affordable outdoor activity."""

    private const val SENTENCE_COMPLETION_PROMPT = """21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz."""

    private const val CRAFTING_PASSAGE = """29. - 31. soruları aşağıdaki parçaya göre cevaplayınız.

Crafting has emerged as a popular hobby activity for many enthusiasts. Various crafting projects allow individuals to express their creativity and learn new skills. There is a craft for everyone to enjoy, such as knitting, sewing, or making handmade cards. Crafting provides a sense of accomplishment, as finished projects show one’s talents and efforts. It is also a way to express emotions and helps individuals relax and de-stress. With many online tutorials and communities, enthusiasts can easily find inspiration and support for their works. Additionally, crafting can be a sustainable and eco-friendly practice because it often involves reusing materials and reducing waste. Overall, it is an enjoyable pastime that increases creativity and community spirit."""

    private const val OBSTACLE_COURSES_PASSAGE = """32. - 34. soruları aşağıdaki parçaya göre cevaplayınız.

Obstacle courses test a person’s strength and speed by presenting a series of physical obstacles. These courses usually include towering walls to climb, narrow tunnels to crawl through, and balance beams to walk across. Participants must race against the clock. They not only need to stay on the set path but also escape any penalties. For example, touching the ground or missing an obstacle completely may add extra time to their final score or even disqualify them. All those things increase the pressure and excitement. They are especially popular in fitness training, team-building exercises, and competitive events. They offer a fun and challenging way to push physical and mental limits. In short, besides being a chance for everyone to challenge themselves, obstacle courses offer a difficult but fun activity for all ages."""

    private const val HELI_SKIING_PASSAGE = """35. - 37. soruları aşağıdaki parçaya göre cevaplayınız.

Heli-skiing is a special way of snowboarding. It differs from regular snowboarding because a helicopter takes skiers to mountain peaks. It lets people snowboard in remote places that they can only reach by helicopter. In this way, participants can ski on untouched snow with breathtaking scenery. They can explore new terrain and enjoy the excitement of skiing in distant areas. However, safety is essential, and skiers need to be careful about avalanches. So, before the activity, they should check the weather to make sure the skiing is safe. They should also follow safety guidelines and listen to the instructions of experienced guides. With the right preparation and guidance, heli-skiing can be a thrilling and unforgettable experience for snowboarders of all levels."""

    private const val EXTREME_SPORTS_PASSAGE = """38. - 40. soruları aşağıdaki parçaya göre cevaplayınız.

Extreme sports involve high speeds and significant levels of risk. Unlike traditional sports, they focus on individual performance and test physical and mental endurance. Two common sports in this group are rock climbing and base jumping. The first needs physical strength, mental focus, and different techniques to climb steep cliffs. The goal is not just to reach the peak but to become skilled in movements. Climbers use special equipment, like harnesses and climbing shoes. On the other hand, base jumping involves jumping from fixed objects, such as cliffs, bridges, or buildings, with a parachute. Helmets and harnesses are essential for safety, and physical strength is not required. Both sports carry serious risks, but they are extremely popular among adrenaline lovers."""

    private const val DIALOGUE_COMPLETION_PROMPT = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz."""

    private const val RESTATEMENT_PROMPT = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz."""

    // Test 3 (10 Questions)
    val test3Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "th1_t3_q1",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = AIKIDO_PASSAGE,
            questionText = "1. Parçada (1) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "creates",
            optionB = "created",
            optionC = "has created",
            optionD = "will create",
            optionE = "was creating",
            correctOption = "B",
            explanation = "1. B) created -> 'In the 1920s' geçmiş zaman zarfı içerdiğinden Simple Past Tense (created) kullanılır.",
            illustrationEmoji = "🥋"
        ),
        Grade8TestQuestion(
            id = "th1_t3_q2",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = AIKIDO_PASSAGE,
            questionText = "2. Parçada (2) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "another",
            optionB = "others",
            optionC = "every other",
            optionD = "other",
            optionE = "the others",
            correctOption = "D",
            explanation = "2. D) other -> Çoğul isim ('martial arts') önüne sıfat olarak 'other' gelir.",
            illustrationEmoji = "🥋"
        ),
        Grade8TestQuestion(
            id = "th1_t3_q3",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = AIKIDO_PASSAGE,
            questionText = "3. Parçada (3) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "about",
            optionB = "between",
            optionC = "above",
            optionD = "besides",
            optionE = "alongside",
            correctOption = "A",
            explanation = "3. A) about -> 'It is not about fighting back directly' (Doğrudan karşı koymakla ilgili değildir) anlamında 'about' uygundur.",
            illustrationEmoji = "🥋"
        ),
        Grade8TestQuestion(
            id = "th1_t3_q4",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = AIKIDO_PASSAGE,
            questionText = "4. Parçada (4) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "required",
            optionB = "prevented",
            optionC = "occupied",
            optionD = "noticed",
            optionE = "intended",
            correctOption = "E",
            explanation = "4. E) intended -> Ueshiba aikidonun insanların uyum bulması için bir araç olmasını amaçlamıştır/hedeflemiştir (intended).",
            illustrationEmoji = "🥋"
        ),
        Grade8TestQuestion(
            id = "th1_t3_q5",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = AIKIDO_PASSAGE,
            questionText = "5. Parçada (5) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "nor",
            optionB = "yet",
            optionC = "for",
            optionD = "or",
            optionE = "so",
            correctOption = "C",
            explanation = "5. C) for -> 'çünkü / zira başarılı meşru müdafaa her ikisine de hakim olmaya bağlıdır' anlamında sebep bağlacı olarak 'for' kullanılır.",
            illustrationEmoji = "🥋"
        ),
        Grade8TestQuestion(
            id = "th1_t3_q6",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SKYDIVING_PASSAGE,
            questionText = "6. Parçada (6) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "alongside",
            optionB = "above",
            optionC = "of",
            optionD = "between",
            optionE = "beneath",
            correctOption = "C",
            explanation = "6. C) of -> 'the thrill of freefalling' (serbest düşüş heyecanı) tamlamasında 'of' kullanılır.",
            illustrationEmoji = "🪂"
        ),
        Grade8TestQuestion(
            id = "th1_t3_q7",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SKYDIVING_PASSAGE,
            questionText = "7. Parçada (7) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "have to do",
            optionB = "should do",
            optionC = "had better do",
            optionD = "must do",
            optionE = "can do",
            correctOption = "E",
            explanation = "7. E) can do -> Katılımcıların bunu bireysel veya grup halinde yapabilme olanağını (can do) ifade eder.",
            illustrationEmoji = "🪂"
        ),
        Grade8TestQuestion(
            id = "th1_t3_q8",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SKYDIVING_PASSAGE,
            questionText = "8. Parçada (8) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "lots of",
            optionB = "few",
            optionC = "a couple of",
            optionD = "most",
            optionE = "many",
            correctOption = "A",
            explanation = "8. A) lots of -> Sayılamayan isimler olan 'focus, courage, and training' ile miktar belirteci olarak 'lots of' kullanılır.",
            illustrationEmoji = "🪂"
        ),
        Grade8TestQuestion(
            id = "th1_t3_q9",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SKYDIVING_PASSAGE,
            questionText = "9. Parçada (9) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "However",
            optionB = "Or",
            optionC = "For example",
            optionD = "So",
            optionE = "Also",
            correctOption = "C",
            explanation = "9. C) For example -> Gerekli hazırlık ve eğitimlere örnek verildiği için 'For example' (Örneğin) ifadesi uygundur.",
            illustrationEmoji = "🪂"
        ),
        Grade8TestQuestion(
            id = "th1_t3_q10",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SKYDIVING_PASSAGE,
            questionText = "10. Parçada (10) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "trivial",
            optionB = "intense",
            optionC = "beneficial",
            optionD = "arbitrary",
            optionE = "numerous",
            correctOption = "B",
            explanation = "10. B) intense -> Paraşütle serbest düşüş yoğun duyusal deneyim (intense sensory experience) sunar.",
            illustrationEmoji = "🪂"
        )
    )

    // Test 4 (10 Questions)
    val test4Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "th1_t4_q11",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = ORIGAMI_PASSAGE,
            questionText = "11. Parçada (11) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "so",
            optionB = "and",
            optionC = "or",
            optionD = "though",
            optionE = "as",
            correctOption = "E",
            explanation = "11. E) as -> 'çünkü / -dığı için' anlamında sebep bildiren bağlaç 'as'dir.",
            illustrationEmoji = "📄"
        ),
        Grade8TestQuestion(
            id = "th1_t4_q12",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = ORIGAMI_PASSAGE,
            questionText = "12. Parçada (12) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "capability",
            optionB = "occupation",
            optionC = "prevalence",
            optionD = "difference",
            optionE = "substitution",
            correctOption = "A",
            explanation = "12. A) capability -> 'have the capability to create' (karmaşık tasarımlar yaratma yeteneğine/kabiliyetine sahip olmak).",
            illustrationEmoji = "📄"
        ),
        Grade8TestQuestion(
            id = "th1_t4_q13",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = ORIGAMI_PASSAGE,
            questionText = "13. Parçada (13) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "Beneath",
            optionB = "Of",
            optionC = "About",
            optionD = "Besides",
            optionE = "Between",
            correctOption = "D",
            explanation = "13. D) Besides -> 'Estetik güzelliğinin yanı sıra / ek olarak' anlamında 'Besides' kullanılır.",
            illustrationEmoji = "📄"
        ),
        Grade8TestQuestion(
            id = "th1_t4_q14",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = ORIGAMI_PASSAGE,
            questionText = "14. Parçada (14) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "much",
            optionB = "many",
            optionC = "each",
            optionD = "little",
            optionE = "enough",
            correctOption = "B",
            explanation = "14. B) many -> Çoğul sayılabilen isim olan 'people' ile 'birçok' anlamında 'many' kullanılır.",
            illustrationEmoji = "📄"
        ),
        Grade8TestQuestion(
            id = "th1_t4_q15",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = ORIGAMI_PASSAGE,
            questionText = "15. Parçada (15) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "is attracting",
            optionB = "attracts",
            optionC = "has been attracting",
            optionD = "was attracting",
            optionE = "will attract",
            correctOption = "C",
            explanation = "15. C) has been attracting -> 'for centuries' (yüzyıllardır) zaman zarfı Present Perfect Continuous gerektirir.",
            illustrationEmoji = "📄"
        ),
        Grade8TestQuestion(
            id = "th1_t4_q16",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = KAYAKING_PASSAGE,
            questionText = "16. Parçada (16) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "each",
            optionB = "a little",
            optionC = "every",
            optionD = "few",
            optionE = "all",
            correctOption = "E",
            explanation = "16. E) all -> 'for all ages and skill levels' (tüm yaşlar ve beceri düzeyleri için) anlamında çoğul isimlerle 'all' kullanılır.",
            illustrationEmoji = "🛶"
        ),
        Grade8TestQuestion(
            id = "th1_t4_q17",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = KAYAKING_PASSAGE,
            questionText = "17. Parçada (17) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "explore",
            optionB = "have explored",
            optionC = "explored",
            optionD = "were exploring",
            optionE = "will explore",
            correctOption = "A",
            explanation = "17. A) explore -> 'while you explore' (keşfederken) yapısında genel durum anlatıldığı için Present Simple kullanılır.",
            illustrationEmoji = "🛶"
        ),
        Grade8TestQuestion(
            id = "th1_t4_q18",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = KAYAKING_PASSAGE,
            questionText = "18. Parçada (18) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "or",
            optionB = "but",
            optionC = "so",
            optionD = "nor",
            optionE = "for",
            correctOption = "B",
            explanation = "18. B) but -> Ara sıra rekabetler olabilmesine rağmen kişisel başarıya odaklanılması gerektiğini belirten zıtlık bağlacı 'but'tır.",
            illustrationEmoji = "🛶"
        ),
        Grade8TestQuestion(
            id = "th1_t4_q19",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = KAYAKING_PASSAGE,
            questionText = "19. Parçada (19) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "between",
            optionB = "beneath",
            optionC = "above",
            optionD = "of",
            optionE = "about",
            correctOption = "D",
            explanation = "19. D) of -> 'pursuit of kayaking' (kano sporu uğraşı/faaliyeti) tamlamasında 'of' edatı kullanılır.",
            illustrationEmoji = "🛶"
        ),
        Grade8TestQuestion(
            id = "th1_t4_q20",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = KAYAKING_PASSAGE,
            questionText = "20. Parçada (20) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "Arbitrarily",
            optionB = "Gradually",
            optionC = "Diligently",
            optionD = "Firmly",
            optionE = "Ultimately",
            correctOption = "E",
            explanation = "20. E) Ultimately -> Cümlenin başında 'sonuç olarak / nihayetinde' anlamında 'Ultimately' zarfı kullanılır.",
            illustrationEmoji = "🛶"
        )
    )

    // Test 5 (10 Questions)
    val test5Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "th1_t5_q21",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "21. While organising a family picnic can be stressful, ----.",
            optionA = "it is a great opportunity to spend time with loved ones",
            optionB = "many choose to hire a professional event planner",
            optionC = "children may complain about feeling bored",
            optionD = "families must purchase expensive equipment",
            optionE = "the weather can ruin the whole experience",
            correctOption = "A",
            explanation = "21. A -> 'Aile pikniği organize etmek stresli olabilse de (While...), sevdiklerinizle vakit geçirmek için harika bir fırsattır.'",
            illustrationEmoji = "🧺"
        ),
        Grade8TestQuestion(
            id = "th1_t5_q22",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "22. As many workshops offer affordable options, ----.",
            optionA = "finding low-cost alternatives can be difficult for participants",
            optionB = "attendees may feel discouraged and unconfident",
            optionC = "one can look for more interesting and cheaper opportunities",
            optionD = "participants can gain valuable skills without spending much money",
            optionE = "they make photography and painting classes unavailable for members",
            correctOption = "D",
            explanation = "22. D -> Atölyeler uygun fiyatlı seçenekler sunduğu için (As...) katılımcılar çok para harcamadan değerli beceriler kazanabilir.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "th1_t5_q23",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "23. Though ice skating is traditionally linked with wintertime, ----.",
            optionA = "enthusiasts often prefer outdoor experiences",
            optionB = "its popularity is mainly limited to regions with colder climates",
            optionC = "fans can enjoy the sport in indoor facilities all year long",
            optionD = "frozen lakes are the most thrilling spots to practise",
            optionE = "beginners of all ages can acquire basic skating skills",
            correctOption = "C",
            explanation = "23. C -> Buz pateni geleneksel olarak kış mevsimiyle ilişkilendirilse de (Though...), hayranları bu sporu kapalı tesislerde tüm yıl boyunca yapabilirler.",
            illustrationEmoji = "⛸️"
        ),
        Grade8TestQuestion(
            id = "th1_t5_q24",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "24. ----, but it brings happiness to everyone in the end.",
            optionA = "Planning a wedding can be challenging",
            optionB = "Organisers can charge a high fee for their services",
            optionC = "Guests are often delighted with the food at the restaurant",
            optionD = "Couples cannot arrange an event by themselves",
            optionE = "A wedding organisation can become a success",
            correctOption = "A",
            explanation = "24. A -> Düğün planlamak zorlayıcı olabilir (Planning a wedding can be challenging), ama sonunda herkese mutluluk getirir.",
            illustrationEmoji = "💒"
        ),
        Grade8TestQuestion(
            id = "th1_t5_q25",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "25. Board games offer a great way for families to have fun, ----.",
            optionA = "and they improve communication among family members",
            optionB = "or they might cause arguments over the rules",
            optionC = "so some people prefer outdoor activities for enjoyment",
            optionD = "as young people like playing video games more",
            optionE = "but these games are mainly for group entertainment",
            correctOption = "A",
            explanation = "25. A -> Kutu oyunları eğlenmek için harika bir yoldur ve aile üyeleri arasındaki iletişimi geliştirir.",
            illustrationEmoji = "🎲"
        ),
        Grade8TestQuestion(
            id = "th1_t5_q26",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "26. Glamping has gained popularity among modern adventurers, ----.",
            optionA = "or it prevents the need for an outdoor experience",
            optionB = "while traditional camping is more about having a simpler time",
            optionC = "as it lets people enjoy nature in comfort and luxury",
            optionD = "yet it provides relaxation and safety in the natural environment",
            optionE = "so it is a great way to escape from the stress of everyday life",
            correctOption = "C",
            explanation = "26. C -> Glamping, insanların doğanın tadını konfor ve lüks içinde çıkarmasını sağladığı için (as it lets people enjoy nature in comfort and luxury) popülerlik kazanmıştır.",
            illustrationEmoji = "⛺"
        ),
        Grade8TestQuestion(
            id = "th1_t5_q27",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "27. Team sports are highly enjoyable for many individuals ----.",
            optionA = "in order that they can experience the challenges of defeat",
            optionB = "until the sense of teamwork improves their confidence",
            optionC = "if they appreciate the physical exercise",
            optionD = "due to occasional disagreements within them",
            optionE = "because they allow them to engage in friendly competition",
            correctOption = "E",
            explanation = "27. E -> Takım sporları, bireylerin dostane bir rekabete girmelerine olanak tanıdığı için (because they allow them to engage in friendly competition) çok keyiflidir.",
            illustrationEmoji = "⚽"
        ),
        Grade8TestQuestion(
            id = "th1_t5_q28",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "28. Some people enjoy watching films at the cinema ----.",
            optionA = "so that it can provide a cosy and quiet environment",
            optionB = "until being home all day makes them feel bored",
            optionC = "as long as the commercials interrupt the film",
            optionD = "even if other filmgoers find the experience exciting",
            optionE = "because they like the big screen and the special atmosphere",
            correctOption = "E",
            explanation = "28. E -> Bazı insanlar büyük ekranı ve özel atmosferi sevdikleri için (because they like the big screen and the special atmosphere) sinemada film izlemekten keyif alırlar.",
            illustrationEmoji = "🎬"
        ),
        Grade8TestQuestion(
            id = "th1_t5_q29",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = CRAFTING_PASSAGE,
            questionText = "29. We can understand from the passage that crafting ----.",
            optionA = "increases waste production",
            optionB = "encourages competitiveness",
            optionC = "reduces community spirit",
            optionD = "makes people feel alone",
            optionE = "offers to use recycled items",
            correctOption = "E",
            explanation = "29. E -> Parçada el işlerinin malzemeleri yeniden kullanmayı ve atıkları azaltmayı içerdiği, yani geri dönüştürülmüş eşyaları kullanmayı sunduğu (offers to use recycled items) belirtilmiştir.",
            illustrationEmoji = "✂️"
        ),
        Grade8TestQuestion(
            id = "th1_t5_q30",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = CRAFTING_PASSAGE,
            questionText = "30. According to the passage, online resources ----.",
            optionA = "provide a sense of achievement",
            optionB = "allow people to develop new skills",
            optionC = "make people feel relaxed",
            optionD = "help people gain inspiration",
            optionE = "support eco-friendly practices",
            correctOption = "D",
            explanation = "30. D -> Çevrimiçi eğitimler ve topluluklar sayesinde meraklılar ilham ve destek bulabilmektedir (help people gain inspiration).",
            illustrationEmoji = "💻"
        )
    )

    // Test 6 (10 Questions)
    val test6Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "th1_t6_q31",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = CRAFTING_PASSAGE,
            questionText = "31. The author’s primary purpose is to ----.",
            optionA = "introduce the most eco-friendly hobby",
            optionB = "compare crafting to other hobbies",
            optionC = "provide instructions for knitting and sewing",
            optionD = "inform us about the benefits of crafting",
            optionE = "explain the healing side of crafting",
            correctOption = "D",
            explanation = "31. D -> Yazarın temel amacı el işi yapmanın faydalarını tanıtmaktır (inform us about the benefits of crafting).",
            illustrationEmoji = "✂️"
        ),
        Grade8TestQuestion(
            id = "th1_t6_q32",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = OBSTACLE_COURSES_PASSAGE,
            questionText = "32. According to the passage, obstacle courses ----.",
            optionA = "always have high walls to climb",
            optionB = "consist of a number of challenges",
            optionC = "offer hard tasks for all participants",
            optionD = "put people under great pressure",
            optionE = "have only corridors to crawl through",
            correctOption = "B",
            explanation = "32. B -> Engel parkurları bir dizi fiziksel engel ve zorluktan oluşur (consist of a number of challenges).",
            illustrationEmoji = "🏃"
        ),
        Grade8TestQuestion(
            id = "th1_t6_q33",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = OBSTACLE_COURSES_PASSAGE,
            questionText = "33. One can infer from the passage that penalties ----.",
            optionA = "are mostly arbitrary",
            optionB = "do not affect the final score",
            optionC = "look wholly escapable",
            optionD = "may not disqualify you",
            optionE = "are severe punishments",
            correctOption = "D",
            explanation = "33. D -> Parçaya göre cezalar fazladan süre ekleyebilir veya diskalifiye edebilir; dolayısıyla her ceza mutlaka diskalifiye etmeyebilir (may not disqualify you).",
            illustrationEmoji = "⏱️"
        ),
        Grade8TestQuestion(
            id = "th1_t6_q34",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = OBSTACLE_COURSES_PASSAGE,
            questionText = "34. Which of the following could be the best title for the passage?",
            optionA = "Penalties in Obstacle Courses",
            optionB = "The Joy of Racing against Time",
            optionC = "Challenging Obstacle Courses",
            optionD = "The Benefits of Competitive Activities",
            optionE = "Strategies for Obstacle Courses",
            correctOption = "C",
            explanation = "34. C -> Metnin genelinde engel parkurlarının zorlukları ve özellikleri anlatıldığı için en uygun başlık 'Challenging Obstacle Courses'dur.",
            illustrationEmoji = "🏆"
        ),
        Grade8TestQuestion(
            id = "th1_t6_q35",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = HELI_SKIING_PASSAGE,
            questionText = "35. According to the passage, which of the following is true about heli-skiing?",
            optionA = "It is completely different from traditional snowboarding.",
            optionB = "It takes place only in popular and crowded ski centres.",
            optionC = "It is an absolutely safe and exciting sport for all ages.",
            optionD = "It offers a relaxing and peaceful experience for skiers.",
            optionE = "It involves a helicopter to take participants to mountain tops.",
            correctOption = "E",
            explanation = "35. E -> Parçada helikopterin kayakçıları dağ zirvelerine taşıdığı açıkça belirtilmiştir (involves a helicopter to take participants to mountain tops).",
            illustrationEmoji = "🚁"
        ),
        Grade8TestQuestion(
            id = "th1_t6_q36",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = HELI_SKIING_PASSAGE,
            questionText = "36. It is stated in the passage that skiers ----.",
            optionA = "must not ignore the safety precautions during the activity",
            optionB = "need to get formal training before they go heli-skiing",
            optionC = "should carry special equipment like avalanche safety gear",
            optionD = "are taken to the mountainous terrain with a ski lift",
            optionE = "do not need to care about the weather at all",
            correctOption = "A",
            explanation = "36. A -> Kayakçıların güvenlik önlemlerini ve rehber talimatlarını göz ardı etmemeleri gerektiği vurgulanmıştır (must not ignore the safety precautions).",
            illustrationEmoji = "⛷️"
        ),
        Grade8TestQuestion(
            id = "th1_t6_q37",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = HELI_SKIING_PASSAGE,
            questionText = "37. What is the passage mainly about?",
            optionA = "The importance of safety for skiing in general",
            optionB = "Different types of extreme winter sports",
            optionC = "Heli-skiing’s features and requirements",
            optionD = "Planning a ski trip without a helicopter",
            optionE = "The brief history of traditional snowboarding",
            correctOption = "C",
            explanation = "37. C -> Metin heliski sporunun özelliklerini ve gereksinimlerini anlatmaktadır (Heli-skiing's features and requirements).",
            illustrationEmoji = "🏔️"
        ),
        Grade8TestQuestion(
            id = "th1_t6_q38",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = EXTREME_SPORTS_PASSAGE,
            questionText = "38. One can understand from the passage that ----.",
            optionA = "jumpers use low structures to do base jumping",
            optionB = "physical strength is essential for every extreme sport",
            optionC = "base jumping is less risky than rock climbing",
            optionD = "rock climbing and base jumping have common equipment",
            optionE = "adventure fans are keen on traditional sports",
            correctOption = "D",
            explanation = "38. D -> Her iki sporda da emniyet kemerleri (harnesses) gibi ortak ekipmanlar kullanılır (have common equipment).",
            illustrationEmoji = "🧗"
        ),
        Grade8TestQuestion(
            id = "th1_t6_q39",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = EXTREME_SPORTS_PASSAGE,
            questionText = "39. According to the passage, rock climbing differs from base jumping, as it ----.",
            optionA = "is more popular for all ages worldwide",
            optionB = "needs less mental strength and skill development",
            optionC = "involves a parachute to reach the peak",
            optionD = "causes more excitement and adrenaline",
            optionE = "requires physical power to practise",
            correctOption = "E",
            explanation = "39. E -> Kaya tırmanışı fiziksel güç gerektirirken, base jumping için fiziksel gücün gerekli olmadığı belirtilmiştir (requires physical power to practise).",
            illustrationEmoji = "🧗"
        ),
        Grade8TestQuestion(
            id = "th1_t6_q40",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = EXTREME_SPORTS_PASSAGE,
            questionText = "40. It is understood from the passage that extreme sports ----.",
            optionA = "are not suitable for people who love taking risks",
            optionB = "encourage individual effort more than traditional ones",
            optionC = "are activities that do not involve any safety requirements",
            optionD = "only include base jumping and rock climbing",
            optionE = "are practised without any kind of special equipment",
            correctOption = "B",
            explanation = "40. B -> Geleneksel sporların aksine ekstrem sporlar bireysel performansa ve çabaya odaklanır (encourage individual effort more than traditional ones).",
            illustrationEmoji = "🧗"
        )
    )

    // Test 7 (10 Questions)
    val test7Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "th1_t7_q41",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = DIALOGUE_COMPLETION_PROMPT,
            questionText = """41. Tom:
– Have you thought about any outdoor activities for today?
Jane:
– We could go for a hike on the nearby paths. The scenery this time of year is incredible.
Tom:
– It sounds perfect! Do you have a specific path in mind?
Jane:
– ----""",
            optionA = "To be honest, I prefer indoor activities to outdoor activities in winter.",
            optionB = "There’s one not too far from here, and it has a waterfall at the end.",
            optionC = "We used to walk the Lycian Way every Saturday in Antalya.",
            optionD = "There aren’t many options, so we had better call off our plan.",
            optionE = "I don’t think I can afford this trip. I’m sorry, but I can’t join you.",
            correctOption = "B",
            explanation = "41. B -> 'Aklında belirli bir rota var mı?' sorusuna 'Buradan çok uzak olmayan bir tane var ve sonunda bir şelale var' cevabı tam oturur.",
            illustrationEmoji = "🥾"
        ),
        Grade8TestQuestion(
            id = "th1_t7_q42",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = DIALOGUE_COMPLETION_PROMPT,
            questionText = """42. Emily:
– Do you know what the newest trends in marketing are?
Jack:
– Yes, interactive content and personalised marketing approaches are the first things that come to mind.
Emily:
– Then, you must have heard about the rise of influencer marketing too.
Jack:
– ----""",
            optionA = "Of course, I’d rather buy an item online than in the market.",
            optionB = "People have numerous opportunities to shop today.",
            optionC = "I’d follow the trends when I used to live abroad.",
            optionD = "You shouldn’t spend too much money on inessential items.",
            optionE = "Yes, it’s a common way for brands to sell their products.",
            correctOption = "E",
            explanation = "42. E -> Influencer pazarlamasının yükselişi sorusuna 'Evet, markaların ürünlerini satması için yaygın bir yol' şeklinde karşılık verilmesi uygundur.",
            illustrationEmoji = "📱"
        ),
        Grade8TestQuestion(
            id = "th1_t7_q43",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = DIALOGUE_COMPLETION_PROMPT,
            questionText = """43. Chris:
– Have you ever tried diaphragmatic breathing before?
Sarah:
– Yes, I have. I find it beneficial for clearing my mind and reducing stress. How about you?
Chris:
– ----
Sarah:
– It’s quite simple. You just find a quiet place, sit comfortably, and focus on your breath.""",
            optionA = "I’ve been intending to try it, but I’m not sure where I should start.",
            optionB = "That would be great. I could use some help to start it.",
            optionC = "Take a few deep breaths, in through your nose and out through your mouth.",
            optionD = "Just keep trying, and you’ll see the benefits over time.",
            optionE = "That felt calming. Thank you for guiding me through it.",
            correctOption = "A",
            explanation = "43. A -> Sarah'nın 'Oldukça basit, sessiz bir yer bulup...' açıklaması öncesinde Chris'in 'Denemeyi düşünüyordum ama nereden başlayacağımı bilmiyorum' demesi gerekmektedir.",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "th1_t7_q44",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = DIALOGUE_COMPLETION_PROMPT,
            questionText = """44. Carl:
– As a game lover, you must have heard about the new game that was released last month.
Tim:
– Actually, I didn’t. What’s so special about this new game?
Carl:
– ----
Tim:
– Sounds like it’s worth checking out.""",
            optionA = "To be honest, I don’t like playing online games at home on my own.",
            optionB = "Playing games may prevent one from socialising with others.",
            optionC = "Millions of people around the world compete with each other by playing it.",
            optionD = "I have been looking for a new online game recently.",
            optionE = "The multiplayer mode is insanely fun, and character options are numerous.",
            correctOption = "E",
            explanation = "44. E -> 'Bu yeni oyunun özelliği nedir?' sorusuna oyunun çok oyunculu modunun aşırı eğlenceli ve karakter seçeneklerinin bol olduğu açıklanmıştır.",
            illustrationEmoji = "🎮"
        ),
        Grade8TestQuestion(
            id = "th1_t7_q45",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = DIALOGUE_COMPLETION_PROMPT,
            questionText = """45. Rachel:
– Would you like to join me in the special İstanbul Marathon’s public run?
Leo:
– I’ve never heard of that marathon. What makes it so different?
Rachel:
– ----
Leo:
– Wow, that’s a fantastic route! I’ll definitely register for it.""",
            optionA = "I’m not actually a fan of running long distances; it sounds exhausting.",
            optionB = "It’s the world’s only marathon that crosses two continents: Asia and Europe.",
            optionC = "I guess marathons are only for professional athletes, not for amateurs like us.",
            optionD = "Because the runners are required to be at least 16 to participate in the public run.",
            optionE = "It has grown from a local event to a huge international sports festival.",
            correctOption = "B",
            explanation = "45. B -> Leo'nun 'Harika bir rota!' tepkisi, maratonun Asya ve Avrupa olmak üzere iki kıtayı geçen dünyadaki tek maraton olduğunu belirten B seçeneğiyle doğrudan bağlantılıdır.",
            illustrationEmoji = "🏃"
        ),
        Grade8TestQuestion(
            id = "th1_t7_q46",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = DIALOGUE_COMPLETION_PROMPT,
            questionText = """46. Nina:
– I’ve been trying gardening recently. I have vegetables in my backyard now.
Sandy:
– Wow, it’s a perfect hobby! Do you have any experience with gardening?
Nina:
– ----
Sandy:
– That’s true; homegrown vegetables taste so much better than packaged ones.""",
            optionA = "Yes, eating locally is a fantastic way to connect with nature.",
            optionB = "Not really, but I’ve been searching online. It’ll be great to get fresh veggies from the garden.",
            optionC = "No, I don’t have any, as my garden isn’t large enough to grow vegetables.",
            optionD = "One day, you should come and eat my delicious apples if you don’t believe me.",
            optionE = "Oh, yes. I’ve always been interested in grocery shopping.",
            correctOption = "B",
            explanation = "46. B -> Sandy'nin evde yetiştirilen sebzelerin daha lezzetli olduğu onayına en uygun yanıt, bahçeden taze sebze almanın harika olacağını söyleyen B seçeneğidir.",
            illustrationEmoji = "🌱"
        ),
        Grade8TestQuestion(
            id = "th1_t7_q47",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = DIALOGUE_COMPLETION_PROMPT,
            questionText = """47. Noah:
– Hey Elsie, did you hear that Lily is having a housewarming party on Sunday?
Elsie:
– Yeah, I got the invitation yesterday. I’m excited to see her new place!
Noah:
– ----
Elsie:
– Oh, I was going to get the same thing. I guess we have similar tastes in gifts.""",
            optionA = "So am I. I’m sure she’s decorated it with lots of stylish artwork.",
            optionB = "You bought a set of candles for my house, and I loved them very much!",
            optionC = "Me too! I’m thinking of bringing her a potted plant as a present.",
            optionD = "Actually, I’m not. I’ve already seen her new flat.",
            optionE = "Same here! Are we supposed to buy something for her?",
            correctOption = "C",
            explanation = "47. C -> Elsie'nin 'Ben de aynı şeyi alacaktım, hediye zevkimiz benziyor' demesi, Noah'ın saksı bitkisi getirmeyi düşündüğünü belirttiği C seçeneğiyle uyumludur.",
            illustrationEmoji = "🪴"
        ),
        Grade8TestQuestion(
            id = "th1_t7_q48",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = DIALOGUE_COMPLETION_PROMPT,
            questionText = """48. Simon:
– Hey, why don’t we go to a theme park this weekend?
Tina:
– Oh, that sounds like a fantastic idea! It’s been ages since we went to one.
Simon:
– ----
Tina:
– That’s perfect! Let’s get everyone together and make it a memorable weekend.""",
            optionA = "It’ll be one of our routines, but I’m already excited just thinking about it.",
            optionB = "Great! We can even invite a few more friends to join us for an even better time.",
            optionC = "We can’t spend the whole day enjoying the rides and playing games.",
            optionD = "I can’t ride roller coasters because I’m afraid of them. I’ll just try the Ferris wheel.",
            optionE = "Definitely! Theme parks are always overcrowded on weekends.",
            correctOption = "B",
            explanation = "48. B -> Tina'nın 'Herkesi bir araya getirelim' cevabına karşılık Simon'ın daha fazla arkadaş çağırmayı önerdiği B seçeneği tam oturmaktadır.",
            illustrationEmoji = "🎡"
        ),
        Grade8TestQuestion(
            id = "th1_t7_q49",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = RESTATEMENT_PROMPT,
            questionText = "49. Tennis players must predict their opponents’ moves to make exact hits.",
            optionA = "To make correct hits, tennis players need to follow their opponents’ actions.",
            optionB = "Tennis players should make exact hits and think about their movements.",
            optionC = "Tennis players can make good hits if they follow their opponents’ actions.",
            optionD = "Tennis players must play carefully so as to predict their opponents’ hits.",
            optionE = "In tennis, players may guess the moves and hits of their opponents.",
            correctOption = "A",
            explanation = "49. A -> 'Tenisçiler isabetli vuruşlar yapmak için rakiplerinin hareketlerini önceden tahmin etmelidir' cümlesine anlamca en yakın cümle A seçeneğidir.",
            illustrationEmoji = "🎾"
        ),
        Grade8TestQuestion(
            id = "th1_t7_q50",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = RESTATEMENT_PROMPT,
            questionText = "50. Some people enjoy funfairs, but others can find them frightening due to the fast-paced rides.",
            optionA = "There are both people who enjoy funfairs and people who hate them because of fast-paced rides.",
            optionB = "Funfairs are exciting, but fast-paced rides are terrifying for all people.",
            optionC = "Funfairs are enjoyable for some because the rides are fast and frightening.",
            optionD = "For some people, funfairs are entertaining although the rides go too fast and seem frightening.",
            optionE = "Although funfairs are fun for some, they can make others scared because of fast-paced rides.",
            correctOption = "E",
            explanation = "50. E -> 'Bazı insanlar lunaparklardan keyif alırken, diğerleri hızlı oyuncaklar yüzünden onları korkutucu bulabilir' cümlesi E seçeneği ile birebir örtüşür.",
            illustrationEmoji = "🎢"
        )
    )

}