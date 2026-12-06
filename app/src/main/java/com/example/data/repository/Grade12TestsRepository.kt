package com.example.data.repository

import com.example.data.model.EnglishUnit
import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.VocabWord

/**
 * Grade12TestsRepository contains comprehensive YKS-DİL & YDS exam tests (10 questions each, 90 questions total):
 * Test 1: Cloze Tests (Aikido & Skydiving, Q1 - 10)
 * Test 2: Cloze Tests (Origami & Kayaking, Q11 - 20)
 * Test 3: Sentence Completion & Reading (Q21 - 30)
 * Test 4: Reading Comprehension (Crafting, Obstacle Courses, Heli-skiing, Extreme Sports, Q31 - 40)
 * Test 5: Dialogue Completion & Restatement (Q41 - 50)
 * Test 6: Restatement & Situation (Q51 - 60)
 * Test 7: Situation & Paragraph Completion (Q61 - 70)
 * Test 8: Paragraph Completion & Translation (Eng-Tr & Tr-Eng, Q71 - 80)
 * Test 9: Irrelevant Sentence (Parçanın Anlam Bütünlüğünü Bozan Cümle, Q81 - 90)
 */
object Grade12TestsRepository {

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

    private const val SITUATION_PROMPT = """57. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz."""

    private const val PARAGRAPH_COMPLETION_PROMPT = """65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz."""

    private const val ENG_TR_TRANSLATION_PROMPT = """73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz."""

    private const val TR_ENG_TRANSLATION_PROMPT = """77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz."""

    private const val IRRELEVANT_SENTENCE_PROMPT = """81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz."""

    // =========================================================================
    // TEST 1 (Questions 1 - 10: Cloze Tests - Aikido & Skydiving)
    // =========================================================================
    val test1Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "yds_t1_q1",
            unitTitle = "Test 1: Cloze Test (Aikido & Skydiving)",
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
            id = "yds_t1_q2",
            unitTitle = "Test 1: Cloze Test (Aikido & Skydiving)",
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
            id = "yds_t1_q3",
            unitTitle = "Test 1: Cloze Test (Aikido & Skydiving)",
            promptText = AIKIDO_PASSAGE,
            questionText = "3. Parçada (3) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "about",
            optionB = "between",
            optionC = "above",
            optionD = "besides",
            optionE = "alongside",
            correctOption = "A",
            explanation = "3. A) about -> 'It is not about fighting back directly' (Doğrudan karşılık vermekle ilgili değildir).",
            illustrationEmoji = "🥋"
        ),
        Grade8TestQuestion(
            id = "yds_t1_q4",
            unitTitle = "Test 1: Cloze Test (Aikido & Skydiving)",
            promptText = AIKIDO_PASSAGE,
            questionText = "4. Parçada (4) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "required",
            optionB = "prevented",
            optionC = "occupied",
            optionD = "noticed",
            optionE = "intended",
            correctOption = "E",
            explanation = "4. E) intended -> 'intended aikido to be...' (Aikido'nun bir uyum aracı olmasını amaçladı/hedefledi).",
            illustrationEmoji = "🥋"
        ),
        Grade8TestQuestion(
            id = "yds_t1_q5",
            unitTitle = "Test 1: Cloze Test (Aikido & Skydiving)",
            promptText = AIKIDO_PASSAGE,
            questionText = "5. Parçada (5) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "nor",
            optionB = "yet",
            optionC = "for",
            optionD = "or",
            optionE = "so",
            correctOption = "C",
            explanation = "5. C) for -> Sebep bildiren bağlaç ('zira/çünkü'): '...for successful self-defence depends on mastery of both'.",
            illustrationEmoji = "🥋"
        ),
        Grade8TestQuestion(
            id = "yds_t1_q6",
            unitTitle = "Test 1: Cloze Test (Aikido & Skydiving)",
            promptText = SKYDIVING_PASSAGE,
            questionText = "6. Parçada (6) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "alongside",
            optionB = "above",
            optionC = "of",
            optionD = "between",
            optionE = "beneath",
            correctOption = "C",
            explanation = "6. C) of -> İsim tamlaması edatı: 'the thrill of freefalling' (serbest düşüşün heyecanı).",
            illustrationEmoji = "🪂"
        ),
        Grade8TestQuestion(
            id = "yds_t1_q7",
            unitTitle = "Test 1: Cloze Test (Aikido & Skydiving)",
            promptText = SKYDIVING_PASSAGE,
            questionText = "7. Parçada (7) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "have to do",
            optionB = "should do",
            optionC = "had better do",
            optionD = "must do",
            optionE = "can do",
            correctOption = "E",
            explanation = "7. E) can do -> İmkân ve yetenek bildiren modal: 'Participants can do it individually or in groups'.",
            illustrationEmoji = "🪂"
        ),
        Grade8TestQuestion(
            id = "yds_t1_q8",
            unitTitle = "Test 1: Cloze Test (Aikido & Skydiving)",
            promptText = SKYDIVING_PASSAGE,
            questionText = "8. Parçada (8) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "lots of",
            optionB = "few",
            optionC = "a couple of",
            optionD = "most",
            optionE = "many",
            correctOption = "A",
            explanation = "8. A) lots of -> Sayılamayan isimler ('focus, courage, and training') önüne miktar belirteci olarak 'lots of' gelir.",
            illustrationEmoji = "🪂"
        ),
        Grade8TestQuestion(
            id = "yds_t1_q9",
            unitTitle = "Test 1: Cloze Test (Aikido & Skydiving)",
            promptText = SKYDIVING_PASSAGE,
            questionText = "9. Parçada (9) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "However",
            optionB = "Or",
            optionC = "For example",
            optionD = "So",
            optionE = "Also",
            correctOption = "D",
            explanation = "9. D) So -> Sonuç bağlacı ('Bu yüzden/Dolayısıyla'): Eğitim gerektiği için ilk deneyimden önce doğru teknikler öğrenilir.",
            illustrationEmoji = "🪂"
        ),
        Grade8TestQuestion(
            id = "yds_t1_q10",
            unitTitle = "Test 1: Cloze Test (Aikido & Skydiving)",
            promptText = SKYDIVING_PASSAGE,
            questionText = "10. Parçada (10) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "trivial",
            optionB = "intense",
            optionC = "beneficial",
            optionD = "arbitrary",
            optionE = "numerous",
            correctOption = "B",
            explanation = "10. B) intense -> 'handle the intense sensory experience' (yoğun duyusal deneyimi yönetmek).",
            illustrationEmoji = "🪂"
        )
    )

    // =========================================================================
    // TEST 2 (Questions 11 - 20: Cloze Tests - Origami & Kayaking)
    // =========================================================================
    val test2Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "yds_t2_q11",
            unitTitle = "Test 2: Cloze Test (Origami & Kayaking)",
            promptText = ORIGAMI_PASSAGE,
            questionText = "11. Parçada (11) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "so",
            optionB = "and",
            optionC = "or",
            optionD = "though",
            optionE = "as",
            correctOption = "E",
            explanation = "11. E) as -> Neden-sonuç bağlacı ('çünkü / -dığı için'): Origami kolaydır, çünkü sadece bir kağıt ve katlama talimatı gerektirir.",
            illustrationEmoji = "🦢"
        ),
        Grade8TestQuestion(
            id = "yds_t2_q12",
            unitTitle = "Test 2: Cloze Test (Origami & Kayaking)",
            promptText = ORIGAMI_PASSAGE,
            questionText = "12. Parçada (12) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "capability",
            optionB = "occupation",
            optionC = "prevalence",
            optionD = "difference",
            optionE = "substitution",
            correctOption = "A",
            explanation = "12. A) capability -> 'have the capability to create complex designs' (karmaşık tasarımlar yaratma yeteneğine sahip olmak).",
            illustrationEmoji = "🦢"
        ),
        Grade8TestQuestion(
            id = "yds_t2_q13",
            unitTitle = "Test 2: Cloze Test (Origami & Kayaking)",
            promptText = ORIGAMI_PASSAGE,
            questionText = "13. Parçada (13) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "Beneath",
            optionB = "Of",
            optionC = "About",
            optionD = "Besides",
            optionE = "Between",
            correctOption = "D",
            explanation = "13. D) Besides -> 'Besides its aesthetic beauty' (Estetik güzelliğinin yanı sıra/ek olarak).",
            illustrationEmoji = "🦢"
        ),
        Grade8TestQuestion(
            id = "yds_t2_q14",
            unitTitle = "Test 2: Cloze Test (Origami & Kayaking)",
            promptText = ORIGAMI_PASSAGE,
            questionText = "14. Parçada (14) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "much",
            optionB = "many",
            optionC = "each",
            optionD = "little",
            optionE = "enough",
            correctOption = "B",
            explanation = "14. B) many -> Çoğul sayılabilen isim ('people') önüne 'many' gelir.",
            illustrationEmoji = "🦢"
        ),
        Grade8TestQuestion(
            id = "yds_t2_q15",
            unitTitle = "Test 2: Cloze Test (Origami & Kayaking)",
            promptText = ORIGAMI_PASSAGE,
            questionText = "15. Parçada (15) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "is attracting",
            optionB = "attracts",
            optionC = "has been attracting",
            optionD = "was attracting",
            optionE = "will attract",
            correctOption = "C",
            explanation = "15. C) has been attracting -> 'for centuries' (yüzyıllardır) geçmişten bugüne süren eylemi vurgular (Present Perfect Continuous).",
            illustrationEmoji = "🦢"
        ),
        Grade8TestQuestion(
            id = "yds_t2_q16",
            unitTitle = "Test 2: Cloze Test (Origami & Kayaking)",
            promptText = KAYAKING_PASSAGE,
            questionText = "16. Parçada (16) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "each",
            optionB = "a little",
            optionC = "every",
            optionD = "few",
            optionE = "all",
            correctOption = "E",
            explanation = "16. E) all -> 'all ages and skill levels' (bütün yaşlar ve beceri düzeyleri).",
            illustrationEmoji = "🛶"
        ),
        Grade8TestQuestion(
            id = "yds_t2_q17",
            unitTitle = "Test 2: Cloze Test (Origami & Kayaking)",
            promptText = KAYAKING_PASSAGE,
            questionText = "17. Parçada (17) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "explore",
            optionB = "have explored",
            optionC = "explored",
            optionD = "were exploring",
            optionE = "will explore",
            correctOption = "A",
            explanation = "17. A) explore -> 'while you explore nature’s wonders' (doğanın harikalarını keşfederken). Zaman cümlesinde Simple Present kullanılır.",
            illustrationEmoji = "🛶"
        ),
        Grade8TestQuestion(
            id = "yds_t2_q18",
            unitTitle = "Test 2: Cloze Test (Origami & Kayaking)",
            promptText = KAYAKING_PASSAGE,
            questionText = "18. Parçada (18) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "or",
            optionB = "but",
            optionC = "so",
            optionD = "nor",
            optionE = "for",
            correctOption = "B",
            explanation = "18. B) but -> 'There may be some occasional rivalries, but the focus should be...' (Zıtlık bildiren 'fakat/ama' bağlacı).",
            illustrationEmoji = "🛶"
        ),
        Grade8TestQuestion(
            id = "yds_t2_q19",
            unitTitle = "Test 2: Cloze Test (Origami & Kayaking)",
            promptText = KAYAKING_PASSAGE,
            questionText = "19. Parçada (19) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "between",
            optionB = "beneath",
            optionC = "above",
            optionD = "of",
            optionE = "about",
            correctOption = "B",
            explanation = "19. B) beneath -> 'prevalent outdoor pursuit beneath kayaking' bağlamı gereği 'beneath' kullanılır.",
            illustrationEmoji = "🛶"
        ),
        Grade8TestQuestion(
            id = "yds_t2_q20",
            unitTitle = "Test 2: Cloze Test (Origami & Kayaking)",
            promptText = KAYAKING_PASSAGE,
            questionText = "20. Parçada (20) numaralı boşluğa uygun düşen sözcük veya ifadeyi bulunuz.",
            optionA = "Arbitrarily",
            optionB = "Gradually",
            optionC = "Diligently",
            optionD = "Firmly",
            optionE = "Ultimately",
            correctOption = "E",
            explanation = "20. E) Ultimately -> 'Ultimately' (Nihayetinde / son tahlilde), geleneksel egzersizin yerini tutar.",
            illustrationEmoji = "🛶"
        )
    )

    // =========================================================================
    // TEST 3 (Questions 21 - 30: Sentence Completion Q21-28 & Reading Q29-30)
    // =========================================================================
    val test3Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "yds_t3_q21",
            unitTitle = "Test 3: Sentence Completion & Reading",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "21. While organising a family picnic can be stressful, ----.",
            optionA = "it is a great opportunity to spend time with loved ones",
            optionB = "many choose to hire a professional event planner",
            optionC = "children may complain about feeling bored",
            optionD = "families must purchase expensive equipment",
            optionE = "the weather can ruin the whole experience",
            correctOption = "A",
            explanation = "21. A -> 'While' zıtlık bildirir: Aile pikniği düzenlemek stresli olabilse de, sevdiklerinizle vakit geçirmek için harika bir fırsattır.",
            illustrationEmoji = "🧺"
        ),
        Grade8TestQuestion(
            id = "yds_t3_q22",
            unitTitle = "Test 3: Sentence Completion & Reading",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "22. As many workshops offer affordable options, ----.",
            optionA = "finding low-cost alternatives can be difficult for participants",
            optionB = "attendees may feel discouraged and unconfident",
            optionC = "one can look for more interesting and cheaper opportunities",
            optionD = "participants can gain valuable skills without spending much money",
            optionE = "they make photography and painting classes unavailable for members",
            correctOption = "D",
            explanation = "22. D -> 'As' (çünkü); atölyeler uygun fiyatlı seçenekler sunduğundan katılımcılar çok para harcamadan değerli beceriler kazanabilir.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "yds_t3_q23",
            unitTitle = "Test 3: Sentence Completion & Reading",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "23. Beginners may feel discouraged in creative arts ----.",
            optionA = "since they have natural talents and previous experience",
            optionB = "although the instructors give encouraging feedback",
            optionC = "unless they are provided with financial support and clear guidance",
            optionD = "because experienced artists always share their materials freely",
            optionE = "in case the studio environment provides endless creative ideas",
            correctOption = "C",
            explanation = "23. C -> 'unless' (-medikçe / olmadıkça): Net bir rehberlik ve destek sağlanmadıkça yeni başlayanlar cesaretsiz hissedebilir.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "yds_t3_q24",
            unitTitle = "Test 3: Sentence Completion & Reading",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "24. She agreed to attend the family board game evening ----.",
            optionA = "because she was the most competitive gamer in the family",
            optionB = "in order to win the grand tournament prize at the club",
            optionC = "so that everyone could study their school exams quietly",
            optionD = "since playing cards was her favourite childhood pastime",
            optionE = "even though she did not like to play games",
            correctOption = "E",
            explanation = "24. E -> 'even though' (her ne kadar ... -se de): Oyun oynamaktan hoşlanmasa da aile kutu oyunu akşamına katılmayı kabul etti.",
            illustrationEmoji = "🎲"
        ),
        Grade8TestQuestion(
            id = "yds_t3_q25",
            unitTitle = "Test 3: Sentence Completion & Reading",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "25. Camping in the forest can be safe and peaceful ----.",
            optionA = "if you follow some simple rules",
            optionB = "unless you take a sturdy tent and sleeping bag",
            optionC = "although the wild animals leave campers alone",
            optionD = "because rainy storms make the ground too muddy to sleep",
            optionE = "so that no one is able to reach the camping site",
            correctOption = "A",
            explanation = "25. A -> 'if you follow some simple rules' (bazı basit kurallara uyarsanız ormanda kamp yapmak güvenli ve huzurlu olabilir).",
            illustrationEmoji = "⛺"
        ),
        Grade8TestQuestion(
            id = "yds_t3_q26",
            unitTitle = "Test 3: Sentence Completion & Reading",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "26. Many people join pottery and ceramics workshops ----.",
            optionA = "as long as the courses require expensive machinery",
            optionB = "so that they can abandon all their artistic talents",
            optionC = "in order to experience something completely new",
            optionD = "despite the high satisfaction of making their own cups",
            optionE = "even though handmade objects are widely appreciated",
            correctOption = "C",
            explanation = "26. C -> 'in order to experience something completely new' (tamamen yeni bir şey deneyimlemek amacıyla seramik atölyelerine katılırlar).",
            illustrationEmoji = "🏺"
        ),
        Grade8TestQuestion(
            id = "yds_t3_q27",
            unitTitle = "Test 3: Sentence Completion & Reading",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "27. Mary managed to make a delicious birthday cake ----.",
            optionA = "because the professional bakery sent an expert pastry chef",
            optionB = "since the recipe was too complicated for anyone to follow",
            optionC = "so that the guests would not be able to taste any desserts",
            optionD = "while she bought all the ingredients ready-made from the store",
            optionE = "even though she had never baked before",
            correctOption = "E",
            explanation = "27. E -> 'even though she had never baked before' (daha önce hiç fırında kek pişirmemiş olmasına rağmen lezzetli bir doğum günü pastası yapmayı başardı).",
            illustrationEmoji = "🎂"
        ),
        Grade8TestQuestion(
            id = "yds_t3_q28",
            unitTitle = "Test 3: Sentence Completion & Reading",
            promptText = SENTENCE_COMPLETION_PROMPT,
            questionText = "28. Single-use plastic bottles were widely used at festivals ----.",
            optionA = "because recycling was the most popular trend at the time",
            optionB = "although everyone carried reusable thermoses and glass jars",
            optionC = "in order that nature could be preserved without any litter",
            optionD = "as soon as eco-friendly policies were introduced by the state",
            optionE = "before people realised the harm they caused",
            correctOption = "E",
            explanation = "28. E -> 'before people realised the harm they caused' (insanlar neden oldukları zararın farkına varmadan önce tek kullanımlık plastikler festivallerde yaygınca kullanılıyordu).",
            illustrationEmoji = "♻️"
        ),
        Grade8TestQuestion(
            id = "yds_t3_q29",
            unitTitle = "Test 3: Sentence Completion & Reading",
            promptText = CRAFTING_PASSAGE,
            questionText = "29. We can understand from the passage that crafting ----.",
            optionA = "increases waste production",
            optionB = "encourages competitiveness",
            optionC = "reduces community spirit",
            optionD = "makes people feel alone",
            optionE = "offers to use recycled items",
            correctOption = "E",
            explanation = "29. E -> 'crafting can be a sustainable and eco-friendly practice because it often involves reusing materials and reducing waste' (geri dönüştürülmüş / yeniden kullanılan malzemeleri değerlendirme fırsatı sunar).",
            illustrationEmoji = "✂️"
        ),
        Grade8TestQuestion(
            id = "yds_t3_q30",
            unitTitle = "Test 3: Sentence Completion & Reading",
            promptText = CRAFTING_PASSAGE,
            questionText = "30. According to the passage, online resources ----.",
            optionA = "provide a sense of achievement",
            optionB = "allow people to develop new skills",
            optionC = "make people feel relaxed",
            optionD = "help people gain inspiration",
            optionE = "support eco-friendly practices",
            correctOption = "D",
            explanation = "30. D -> 'With many online tutorials and communities, enthusiasts can easily find inspiration and support for their works' (insanların ilham bulmasına yardımcı olur).",
            illustrationEmoji = "💻"
        )
    )

    // =========================================================================
    // TEST 4 (Questions 31 - 40: Reading Comprehension)
    // =========================================================================
    val test4Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "yds_t4_q31",
            unitTitle = "Test 4: Reading Comprehension",
            promptText = CRAFTING_PASSAGE,
            questionText = "31. The author’s primary purpose is to ----.",
            optionA = "introduce the most eco-friendly hobby",
            optionB = "compare crafting to other hobbies",
            optionC = "provide instructions for knitting and sewing",
            optionD = "inform us about the benefits of crafting",
            optionE = "explain the healing side of crafting",
            correctOption = "D",
            explanation = "31. D -> Yazarın temel amacı el sanatlarının yaratıcılık, rahatlama, başarı hissi ve çevre dostu yönleri gibi tüm faydalarını aktarmaktır ('inform us about the benefits of crafting').",
            illustrationEmoji = "🧶"
        ),
        Grade8TestQuestion(
            id = "yds_t4_q32",
            unitTitle = "Test 4: Reading Comprehension",
            promptText = OBSTACLE_COURSES_PASSAGE,
            questionText = "32. According to the passage, obstacle courses ----.",
            optionA = "always have high walls to climb",
            optionB = "consist of a number of challenges",
            optionC = "offer hard tasks for all participants",
            optionD = "put people under great pressure",
            optionE = "have only corridors to crawl through",
            correctOption = "B",
            explanation = "32. B -> 'presenting a series of physical obstacles' (bir dizi fiziksel engelden/zorluktan oluşur).",
            illustrationEmoji = "🏃"
        ),
        Grade8TestQuestion(
            id = "yds_t4_q33",
            unitTitle = "Test 4: Reading Comprehension",
            promptText = OBSTACLE_COURSES_PASSAGE,
            questionText = "33. One can infer from the passage that penalties ----.",
            optionA = "are mostly arbitrary",
            optionB = "do not affect the final score",
            optionC = "look wholly escapable",
            optionD = "may not disqualify you",
            optionE = "are severe punishments",
            correctOption = "A",
            explanation = "33. A -> Cezalar kural ihlallerine bağlı olarak süre ekleyebilir veya diskalifiye edebilir, keyfiyetten ziyade belirlenen ceza koşullarına işaret eder.",
            illustrationEmoji = "⏱️"
        ),
        Grade8TestQuestion(
            id = "yds_t4_q34",
            unitTitle = "Test 4: Reading Comprehension",
            promptText = OBSTACLE_COURSES_PASSAGE,
            questionText = "34. Which of the following could be the best title for the passage?",
            optionA = "Penalties in Obstacle Courses",
            optionB = "The Joy of Racing against Time",
            optionC = "Challenging Obstacle Courses",
            optionD = "The Benefits of Competitive Activities",
            optionE = "Strategies for Obstacle Courses",
            correctOption = "C",
            explanation = "34. C -> Parçanın geneli için en uygun başlık 'Challenging Obstacle Courses' (Zorlu Engel Parkurları) başlığıdır.",
            illustrationEmoji = "🧱"
        ),
        Grade8TestQuestion(
            id = "yds_t4_q35",
            unitTitle = "Test 4: Reading Comprehension",
            promptText = HELI_SKIING_PASSAGE,
            questionText = "35. According to the passage, which of the following is true about heli-skiing?",
            optionA = "It is completely different from traditional snowboarding.",
            optionB = "It takes place only in popular and crowded ski centres.",
            optionC = "It is an absolutely safe and exciting sport for all ages.",
            optionD = "It offers a relaxing and peaceful experience for skiers.",
            optionE = "It involves a helicopter to take participants to mountain tops.",
            correctOption = "E",
            explanation = "35. E -> 'a helicopter takes skiers to mountain peaks' ifadesi helikopterin kayakçıları dağ zirvelerine çıkardığını açıkça teyit eder.",
            illustrationEmoji = "🚁"
        ),
        Grade8TestQuestion(
            id = "yds_t4_q36",
            unitTitle = "Test 4: Reading Comprehension",
            promptText = HELI_SKIING_PASSAGE,
            questionText = "36. It is stated in the passage that skiers ----.",
            optionA = "must not ignore the safety precautions during the activity",
            optionB = "need to get formal training before they go heli-skiing",
            optionC = "should carry special equipment like avalanche safety gear",
            optionD = "are taken to the mountainous terrain with a ski lift",
            optionE = "do not need to care about the weather at all",
            correctOption = "A",
            explanation = "36. A -> 'safety is essential... follow safety guidelines and listen to the instructions of experienced guides' (güvenlik tedbirlerini göz ardı etmemelidirler).",
            illustrationEmoji = "⛷️"
        ),
        Grade8TestQuestion(
            id = "yds_t4_q37",
            unitTitle = "Test 4: Reading Comprehension",
            promptText = HELI_SKIING_PASSAGE,
            questionText = "37. What is the passage mainly about?",
            optionA = "The importance of safety for skiing in general",
            optionB = "Different types of extreme winter sports",
            optionC = "Heli-skiing’s features and requirements",
            optionD = "Planning a ski trip without a helicopter",
            optionE = "The brief history of traditional snowboarding",
            correctOption = "C",
            explanation = "37. C -> Parça ana hatlarıyla heli-skiing sporunun niteliklerini, sunduğu deneyimi ve güvenlik gereksinimlerini ele alır.",
            illustrationEmoji = "🏔️"
        ),
        Grade8TestQuestion(
            id = "yds_t4_q38",
            unitTitle = "Test 4: Reading Comprehension",
            promptText = EXTREME_SPORTS_PASSAGE,
            questionText = "38. One can understand from the passage that ----.",
            optionA = "jumpers use low structures to do base jumping",
            optionB = "physical strength is essential for every extreme sport",
            optionC = "base jumping is less risky than rock climbing",
            optionD = "rock climbing and base jumping have common equipment",
            optionE = "adventure fans are keen on traditional sports",
            correctOption = "D",
            explanation = "38. D -> Her iki sporda da güvenlik kemerleri (harnesses) ortak ekipmandır ('Climbers use harnesses', 'Helmets and harnesses are essential for safety').",
            illustrationEmoji = "🧗"
        ),
        Grade8TestQuestion(
            id = "yds_t4_q39",
            unitTitle = "Test 4: Reading Comprehension",
            promptText = EXTREME_SPORTS_PASSAGE,
            questionText = "39. According to the passage, rock climbing differs from base jumping, as it ----.",
            optionA = "is more popular for all ages worldwide",
            optionB = "needs less mental strength and skill development",
            optionC = "involves a parachute to reach the peak",
            optionD = "causes more excitement and adrenaline",
            optionE = "requires physical power to practise",
            correctOption = "E",
            explanation = "39. E -> Metinde kaya tırmanışı için 'needs physical strength' denirken, base jumping için 'physical strength is not required' denilmiştir.",
            illustrationEmoji = "🧗"
        ),
        Grade8TestQuestion(
            id = "yds_t4_q40",
            unitTitle = "Test 4: Reading Comprehension",
            promptText = EXTREME_SPORTS_PASSAGE,
            questionText = "40. It is understood from the passage that extreme sports ----.",
            optionA = "are not suitable for people who love taking risks",
            optionB = "encourage individual effort more than traditional ones",
            optionC = "are activities that do not involve any safety requirements",
            optionD = "only include base jumping and rock climbing",
            optionE = "are practised without any kind of special equipment",
            correctOption = "B",
            explanation = "40. B -> 'Unlike traditional sports, they focus on individual performance' (geleneksel sporlara kıyasla bireysel çaba ve performansı ön plana çıkarır).",
            illustrationEmoji = "🪂"
        )
    )

    // =========================================================================
    // TEST 5 (Questions 41 - 50: Dialogue Completion & Restatement)
    // =========================================================================
    val test5Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "yds_t5_q41",
            unitTitle = "Test 5: Dialogue & Restatement",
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
            explanation = "41. B -> Tom'un 'Do you have a specific path in mind?' sorusuna en uygun cevap: 'Buradan çok uzak olmayan bir rota var ve sonunda bir şelale bulunuyor'.",
            illustrationEmoji = "🥾"
        ),
        Grade8TestQuestion(
            id = "yds_t5_q42",
            unitTitle = "Test 5: Dialogue & Restatement",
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
            explanation = "42. E -> Emily'nin 'influencer pazarlamasının yükselişini duymuşsundur' sözüne karşılık Jack: 'Evet, markaların ürünlerini satması için yaygın bir yol'.",
            illustrationEmoji = "📱"
        ),
        Grade8TestQuestion(
            id = "yds_t5_q43",
            unitTitle = "Test 5: Dialogue & Restatement",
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
            explanation = "43. A -> Sarah'nın 'Oldukça basit, sessiz bir yer bulup nefesine odaklanıyorsun' açıklamasına zemin hazırlayan ifade: 'Denemeyi düşünüyordum ama nereden başlayacağımdan emin değilim'.",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "yds_t5_q44",
            unitTitle = "Test 5: Dialogue & Restatement",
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
            explanation = "44. E -> 'What's so special about this new game?' sorusuna cevaben oyunun özelliklerini öven ifade: 'Çok oyunculu modu çılgınca eğlenceli ve karakter seçenekleri çok fazla'.",
            illustrationEmoji = "🎮"
        ),
        Grade8TestQuestion(
            id = "yds_t5_q45",
            unitTitle = "Test 5: Dialogue & Restatement",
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
            explanation = "45. B -> Leo'nun 'Wow, that’s a fantastic route!' tepkisine karşılık gelen açıklama: 'Asya ve Avrupa olmak üzere iki kıtayı geçen dünyanın tek maratonu'.",
            illustrationEmoji = "🏃‍♂️"
        ),
        Grade8TestQuestion(
            id = "yds_t5_q46",
            unitTitle = "Test 5: Dialogue & Restatement",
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
            explanation = "46. B -> 'Bahçe tecrüben var mı?' sorusuna Nina: 'Pek sayılmaz ama internetten araştırıyorum. Bahçeden taze sebze almak harika olacak'.",
            illustrationEmoji = "🥕"
        ),
        Grade8TestQuestion(
            id = "yds_t5_q47",
            unitTitle = "Test 5: Dialogue & Restatement",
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
            explanation = "47. C -> Elsie'nin 'Ben de aynısını alacaktım, hediye zevklerimiz benziyor' demesini sağlayan hediye önerisi: 'Ben de! Hediye olarak saksı bitkisi getirmeyi düşünüyorum'.",
            illustrationEmoji = "🪴"
        ),
        Grade8TestQuestion(
            id = "yds_t5_q48",
            unitTitle = "Test 5: Dialogue & Restatement",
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
            explanation = "48. B -> Tina'nın 'Herkesi bir araya toplayalım ve unutulmaz bir hafta sonu yapalım' sözünü tamamlayan teklif: 'Harika! Daha iyi vakit geçirmek için birkaç arkadaşımızı daha davet edebiliriz'.",
            illustrationEmoji = "🎡"
        ),
        Grade8TestQuestion(
            id = "yds_t5_q49",
            unitTitle = "Test 5: Dialogue & Restatement",
            promptText = RESTATEMENT_PROMPT,
            questionText = "49. Tennis players must predict their opponents’ moves to make exact hits.",
            optionA = "To make correct hits, tennis players need to follow their opponents’ actions.",
            optionB = "Tennis players should make exact hits and think about their movements.",
            optionC = "Tennis players can make good hits if they follow their opponents’ actions.",
            optionD = "Tennis players must play carefully so as to predict their opponents’ hits.",
            optionE = "In tennis, players may guess the moves and hits of their opponents.",
            correctOption = "A",
            explanation = "49. A -> 'To make correct hits, tennis players need to follow their opponents’ actions' orijinal cümledeki tam vuruşlar yapmak için rakibin hareketlerini tahmin etme gerekliliğini birebir karşılar.",
            illustrationEmoji = "🎾"
        ),
        Grade8TestQuestion(
            id = "yds_t5_q50",
            unitTitle = "Test 5: Dialogue & Restatement",
            promptText = RESTATEMENT_PROMPT,
            questionText = "50. Some people enjoy funfairs, but others can find them frightening due to the fast-paced rides.",
            optionA = "There are both people who enjoy funfairs and people who hate them because of fast-paced rides.",
            optionB = "Funfairs are exciting, but fast-paced rides are terrifying for all people.",
            optionC = "Funfairs are enjoyable for some because the rides are fast and frightening.",
            optionD = "For some people, funfairs are entertaining although the rides go too fast and seem frightening.",
            optionE = "Although funfairs are fun for some, they can make others scared because of fast-paced rides.",
            correctOption = "E",
            explanation = "50. E -> 'Although funfairs are fun for some, they can make others scared because of fast-paced rides' (Lunaparklar bazıları için eğlenceli olsa da hızlı trenler yüzünden başkalarını korkutabilir).",
            illustrationEmoji = "🎢"
        )
    )

    // =========================================================================
    // TEST 6 (Questions 51 - 60: Restatement & Situation)
    // =========================================================================
    val test6Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "yds_t6_q51",
            unitTitle = "Test 6: Restatement & Situation",
            promptText = RESTATEMENT_PROMPT,
            questionText = "51. Zumba’s lively music and dance moves make it a funny way to burn calories.",
            optionA = "Zumba is a lively way of losing weight, as it has fast dance moves and music.",
            optionB = "To burn calories, one needs to try Zumba with lively music and dance.",
            optionC = "Zumba has fast dance movements so that you can lose weight funnily.",
            optionD = "Zumba is an enjoyable way to lose weight with its upbeat music and dance.",
            optionE = "If you want to burn calories happily, try the best way to dance with Zumba.",
            correctOption = "D",
            explanation = "51. D -> 'Zumba is an enjoyable way to lose weight with its upbeat music and dance' (Zumba, hareketli müziği ve dansıyla kilo vermenin eğlenceli bir yoludur).",
            illustrationEmoji = "💃"
        ),
        Grade8TestQuestion(
            id = "yds_t6_q52",
            unitTitle = "Test 6: Restatement & Situation",
            promptText = RESTATEMENT_PROMPT,
            questionText = "52. Besides providing entertainment, reading also improves your knowledge and vocabulary.",
            optionA = "You can improve your vocabulary skills and understanding when you read entertaining books.",
            optionB = "Some people read for pleasure, but others read to increase their knowledge and vocabulary.",
            optionC = "Reading not only entertains you but makes your understanding and vocabulary better as well.",
            optionD = "Developing your vocabulary skills and understanding requires reading entertaining books.",
            optionE = "Reading is just for fun; it does not do anything for your knowledge or vocabulary.",
            correctOption = "C",
            explanation = "52. C -> 'Reading not only entertains you but makes your understanding and vocabulary better as well' (Okumak sadece eğlendirmekle kalmaz, aynı zamanda bilginizi ve kelime hazinenizi de geliştirir).",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "yds_t6_q53",
            unitTitle = "Test 6: Restatement & Situation",
            promptText = RESTATEMENT_PROMPT,
            questionText = "53. Wildlife watching is educational and enjoyable, but it also requires patience and respect for nature.",
            optionA = "Observing wildlife takes patience, but if you appreciate nature, it can be fun and rewarding.",
            optionB = "Watching animals is a very enjoyable and peaceful hobby for people who love the outdoors.",
            optionC = "When you spend a lot of time in nature, you learn to respect wildlife and have fun with it.",
            optionD = "For animal watching to teach you something, remember to be patient and kind to their natural home.",
            optionE = "It is both fun and informative to watch wildlife, yet it calls for a patient and respectful manner towards nature.",
            correctOption = "E",
            explanation = "53. E -> 'It is both fun and informative to watch wildlife, yet it calls for a patient and respectful manner towards nature' orijinal anlamı eksiksiz karşılar.",
            illustrationEmoji = "🦉"
        ),
        Grade8TestQuestion(
            id = "yds_t6_q54",
            unitTitle = "Test 6: Restatement & Situation",
            promptText = RESTATEMENT_PROMPT,
            questionText = "54. Basketball is commonly regarded as the second most popular team sport worldwide, following football.",
            optionA = "Many people think basketball is the number two team sport in the world, after football.",
            optionB = "When it comes to team sports, the popularity of basketball is almost the same as that of football.",
            optionC = "Basketball is the most popular team sport in the world, and football comes in second.",
            optionD = "The world’s second least common team sport is basketball, just behind football.",
            optionE = "There are about twice as many basketball supporters globally as there are football fans.",
            correctOption = "A",
            explanation = "54. A -> 'Many people think basketball is the number two team sport in the world, after football' (Birçok insan basketbolun futboldan sonra dünyadaki iki numaralı takım sporu olduğunu düşünür).",
            illustrationEmoji = "🏀"
        ),
        Grade8TestQuestion(
            id = "yds_t6_q55",
            unitTitle = "Test 6: Restatement & Situation",
            promptText = RESTATEMENT_PROMPT,
            questionText = "55. Watching films provides an escape from everyday life, for it opens doors to new worlds and perspectives.",
            optionA = "People can escape from their daily duties and live in new worlds by watching films.",
            optionB = "If people want to open doors to new viewpoints, they should watch films and escape from real life.",
            optionC = "Along with providing a break from everyday life, watching films opens doors to new perspectives too.",
            optionD = "If people want to have new perspectives, they must watch films and open doors to new worlds.",
            optionE = "Watching films offers a break from regular life and introduces you to different possibilities and viewpoints.",
            correctOption = "E",
            explanation = "55. E -> 'Watching films offers a break from regular life and introduces you to different possibilities and viewpoints' anlamca en yakın ifadedir.",
            illustrationEmoji = "🎬"
        ),
        Grade8TestQuestion(
            id = "yds_t6_q56",
            unitTitle = "Test 6: Restatement & Situation",
            promptText = RESTATEMENT_PROMPT,
            questionText = "56. With technology, photography has become accessible to everyone as a tool of self-expression and creativity.",
            optionA = "Photography has become more accessible, despite the other tools of self-expression and creativity.",
            optionB = "Photography has become a more prevalent way of self-expression and creativity due to technological developments.",
            optionC = "Although everyone can take photos, not many can access the level of artistic creativity.",
            optionD = "Thanks to technology, many people can express themselves freely and create art pieces.",
            optionE = "Because of technology, most people have creativity, and they can use photography for self-expression.",
            correctOption = "B",
            explanation = "56. B -> 'Photography has become a more prevalent way of self-expression and creativity due to technological developments' (Teknolojik gelişmeler sayesinde fotoğrafçılık kendini ifade etmenin daha yaygın bir yolu haline geldi).",
            illustrationEmoji = "📸"
        ),
        Grade8TestQuestion(
            id = "yds_t6_q57",
            unitTitle = "Test 6: Restatement & Situation",
            promptText = SITUATION_PROMPT,
            questionText = """57. You are working at a ski resort as a receptionist. A ski instructor calls and says he is organising a trip for a group of beginner and advanced skiers. He is looking for a resort that offers slopes suitable for both groups. Your resort has a wide range of slopes. So you say: ----""",
            optionA = "We offer facilities for all levels of skiers.",
            optionB = "I can recommend a luxurious hotel nearby.",
            optionC = "We’re planning to stay during the ski festival.",
            optionD = "We also offer trial lessons for beginners.",
            optionE = "I used to go skiing whenever I had free time.",
            correctOption = "A",
            explanation = "57. A -> Hem başlangıç hem ileri düzey için uygun pist arayan eğitmene: 'We offer facilities for all levels of skiers' (Tüm kayakçı seviyeleri için tesisler sunuyoruz).",
            illustrationEmoji = "🎿"
        ),
        Grade8TestQuestion(
            id = "yds_t6_q58",
            unitTitle = "Test 6: Restatement & Situation",
            promptText = SITUATION_PROMPT,
            questionText = """58. You are an actor at a theatre. One of your friends is a big fan of yours, and he could not watch the whole play tonight. However, he did catch a short part of your performance towards the end of the play. You are glad to hear it and say: ----""",
            optionA = "You should have noticed the change in the timetable.",
            optionB = "I’m sorry. The traffic prevented me from arriving on time.",
            optionC = "I’m very pleased to hear this. You’re always welcome.",
            optionD = "It was just a brief moment, but I enjoyed the play anyway.",
            optionE = "Congratulations on your great success in theatre!",
            correctOption = "C",
            explanation = "58. C -> Arkadaşının kısa da olsa performansını izlemesine sevinen oyuncu: 'Bunu duyduğuma çok sevindim, her zaman beklerim' der.",
            illustrationEmoji = "🎭"
        ),
        Grade8TestQuestion(
            id = "yds_t6_q59",
            unitTitle = "Test 6: Restatement & Situation",
            promptText = SITUATION_PROMPT,
            questionText = """59. You have a pair of tickets for an important football match between two rival teams, and you decide to invite your football enthusiast friend. You call and invite him to the event. He says he is starting to feel sick. You want to give him a piece of advice and say: ----""",
            optionA = "You must drink at least ten glasses of water a day.",
            optionB = "You had better have some rest and then see a doctor.",
            optionC = "You don’t need to pay anything for the tickets.",
            optionD = "You shouldn’t have played football in bad weather conditions.",
            optionE = "You ought to keep off unhealthy habits.",
            correctOption = "B",
            explanation = "59. B -> Hasta hisseden arkadaşa verilecek tavsiye: 'You had better have some rest and then see a doctor' (Dinlensen ve ardından doktora görünsen iyi olur).",
            illustrationEmoji = "⚽"
        ),
        Grade8TestQuestion(
            id = "yds_t6_q60",
            unitTitle = "Test 6: Restatement & Situation",
            promptText = SITUATION_PROMPT,
            questionText = """60. You are organising a surprise birthday party for your daughter. You want to ensure it is both affordable and memorable. You have found a cafe that offers a budget-friendly deal on decorations, food, and entertainment of good quality. You call the cafe owner and say: ----""",
            optionA = "We don’t want to interact with other people that are not invited.",
            optionB = "I’m looking for a cheaper alternative, then.",
            optionC = "We’re the best place that you can find in this neighbourhood.",
            optionD = "I’ll make sure that nothing will set back your party, sir.",
            optionE = "I’d like to get information about your economical birthday party packages.",
            correctOption = "E",
            explanation = "60. E -> Bütçe dostu kafe paketini öğrenmek için: 'Ekonomik doğum günü partisi paketleriniz hakkında bilgi almak istiyorum'.",
            illustrationEmoji = "🎉"
        )
    )

    // =========================================================================
    // TEST 7 (Questions 61 - 70: Situation & Paragraph Completion)
    // =========================================================================
    val test7Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "yds_t7_q61",
            unitTitle = "Test 7: Situation & Paragraph Completion",
            promptText = SITUATION_PROMPT,
            questionText = """61. You finally saved enough to buy a VR gaming headset. You go to the electronics store and are excited to pick one up, but you are unsure of the different features and models available. You decide to seek guidance and ask a salesperson: ----""",
            optionA = "What’s the most expensive VR headset that is in stock?",
            optionB = "Do you offer extended guarantees for all your products?",
            optionC = "Is there a minimum age requirement for purchasing a VR headset?",
            optionD = "Can you tell me the pros and cons of each headset that you have?",
            optionE = "Do you have any VR headsets with larger displays available?",
            correctOption = "D",
            explanation = "61. D -> Modeller ve özellikler konusunda rehberlik ararken satış temsilcisine: 'Elinizdeki her bir başlığın artılarını ve eksilerini anlatabilir misiniz?' denir.",
            illustrationEmoji = "🥽"
        ),
        Grade8TestQuestion(
            id = "yds_t7_q62",
            unitTitle = "Test 7: Situation & Paragraph Completion",
            promptText = SITUATION_PROMPT,
            questionText = """62. You and your friend have decided to try bungee jumping for the first time. As you stand on the platform overlooking the deep canyon below, you can feel the adrenaline and say with happiness: ----""",
            optionA = "I’m delighted to accompany you on this challenging climbing adventure.",
            optionB = "Wow, this is really happening! I can’t believe we’re about to do this.",
            optionC = "I know it’s crazy, but please forgive me. I felt scared and cancelled jumping.",
            optionD = "I’m thrilled to see this beautiful scene, but I prefer watching it.",
            optionE = "It would be an unforgettable experience if I didn’t change my mind.",
            correctOption = "B",
            explanation = "62. B -> Platformda atlayıştan hemen önce mutluluk ve adrenalinle: 'Vay canına, bu gerçekten oluyor! Bunu yapmak üzere olduğumuza inanamıyorum'.",
            illustrationEmoji = "🧗"
        ),
        Grade8TestQuestion(
            id = "yds_t7_q63",
            unitTitle = "Test 7: Situation & Paragraph Completion",
            promptText = SITUATION_PROMPT,
            questionText = """63. You are happy because you have finally found a wildlife photography workshop. However, you learn that the workshop needs specific camera equipment. You want to make sure that your camera meets the requirements. So you ask the workshop organiser: ----""",
            optionA = "Does the workshop cover specific techniques for using the camera?",
            optionB = "Why are we required to have a specific model of camera?",
            optionC = "Can participants share the camera equipment during the workshop?",
            optionD = "What is the camera brand or model that participants should have?",
            optionE = "Is there an age limit to participate in photography classes?",
            correctOption = "D",
            explanation = "63. D -> Ekipmanın uygunluğunu teyit etmek için organizatöre: 'Katılımcıların sahip olması gereken kamera markası veya modeli nedir?' sorulur.",
            illustrationEmoji = "📷"
        ),
        Grade8TestQuestion(
            id = "yds_t7_q64",
            unitTitle = "Test 7: Situation & Paragraph Completion",
            promptText = SITUATION_PROMPT,
            questionText = """64. You are looking for a do-it-yourself (DIY) kit as a surprise gift for your mother’s birthday. She does not have much experience with DIY projects, so you want something easy for her to handle. You ask the seller: ----""",
            optionA = "How long does it take to complete a DIY project on average?",
            optionB = "This is a surprise gift, and I’d love to add a note. Could you add a card to the package?",
            optionC = "What is the usual return policy for a kit if a customer finds it too difficult?",
            optionD = "Could you recommend a kit that is beginner-friendly and has clear instructions?",
            optionE = "Do these DIY kits have an age recommendation, or can anyone use them?",
            correctOption = "D",
            explanation = "64. D -> Tecrübesiz anneye başlangıç için uygun set ararken: 'Başlangıç seviyesine uygun ve net talimatları olan bir set önerebilir misiniz?' denir.",
            illustrationEmoji = "🎁"
        ),
        Grade8TestQuestion(
            id = "yds_t7_q65",
            unitTitle = "Test 7: Situation & Paragraph Completion",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = """65. Water sports are activities that are done in, under, or on the water, like surfing, kayaking, swimming, canoeing, and scuba diving. They can be exciting, relaxing, or competitive, and are practised in teams or individually. Besides, they require special equipment. ---- Possessing the suitable ones makes these watery experiences more enjoyable and safe.""",
            optionA = "Each sport has its own rules and disciplines.",
            optionB = "Wetsuits, surfboards, and goggles are some of them.",
            optionC = "Renting a sailboat is a fantastic way to enjoy the open waters.",
            optionD = "A licence is not necessary to use a canoe or surfboard.",
            optionE = "Learning these basic techniques is easy for beginners.",
            correctOption = "B",
            explanation = "65. B -> 'special equipment' cümlesini takip eden ve ardından gelen 'Possessing the suitable ones' ifadesine bağlanan en uygun cümle: 'Wetsuits, surfboards, and goggles are some of them'.",
            illustrationEmoji = "🏄"
        ),
        Grade8TestQuestion(
            id = "yds_t7_q66",
            unitTitle = "Test 7: Situation & Paragraph Completion",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = """66. Knitting is a delightful hobby for many people. With just a pair of needles and some yarn, enthusiasts can create beautiful and functional pieces, from scarves to sweaters. ---- Besides, the process increases a sense of mindfulness and focus that provides a break from everyday life. With each project, knitters feel accomplished and proud, and this makes knitting not just a hobby but a cherished pastime.""",
            optionA = "It offers a therapeutic escape, as it allows practitioners to relax with rhythm.",
            optionB = "However, it can be time-consuming, especially for larger projects.",
            optionC = "Purchasing high-quality yarn and knitting supplies can be expensive.",
            optionD = "Like knitting, embroidery offers a relaxing and meditative experience too.",
            optionE = "It is one of the most expensive options since it requires a lot of materials.",
            correctOption = "A",
            explanation = "66. A -> 'It offers a therapeutic escape, as it allows practitioners to relax with rhythm' cümlesi 'mindfulness and focus' konusuna mükemmel bir geçiş sağlar.",
            illustrationEmoji = "🧶"
        ),
        Grade8TestQuestion(
            id = "yds_t7_q67",
            unitTitle = "Test 7: Situation & Paragraph Completion",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = """67. Online gaming has changed the way people play and interact. With technological developments, players can now connect with others from around the world. ---- Whether teaming up with friends for cooperative missions or competing against strangers, the community provides a dynamic platform for social interaction, competition, and entertainment.""",
            optionA = "Players try to be the last ones standing on the island.",
            optionB = "The game is one of the most iconic games of its generation.",
            optionC = "It has gained widespread popularity for its simple yet engaging gameplay.",
            optionD = "Too much screen time can cause physical health problems, like eye strain.",
            optionE = "It offers a variety of experiences for players of all interests and skill levels.",
            correctOption = "E",
            explanation = "67. E -> 'It offers a variety of experiences for players of all interests and skill levels' ifadesi ardından gelen 'Whether teaming up with friends... or competing against strangers' açıklamasıyla tam örtüşür.",
            illustrationEmoji = "🎮"
        ),
        Grade8TestQuestion(
            id = "yds_t7_q68",
            unitTitle = "Test 7: Situation & Paragraph Completion",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = """68. Streaming services provide numerous shows, films, and other original programmes over the Internet. They have cartoons with funny characters, films with superheroes, or shows about animals and nature. ---- It is very easy; you just click and play. In addition, some streaming services make special shows that you cannot watch anywhere else. With so many choices, you can always find something fun to watch.""",
            optionA = "Most streaming platforms require a monthly fee from their users.",
            optionB = "A live stream allows you to watch events that happen in real time.",
            optionC = "Sometimes, it is very difficult to choose the right platform.",
            optionD = "You can watch them on your computer, tablet, or even your TV.",
            optionE = "Watching videos or listening to music online is called ‘streaming’.",
            correctOption = "D",
            explanation = "68. D -> 'You can watch them on your computer, tablet, or even your TV. It is very easy; you just click and play' bağlamı kusursuz tamamlar.",
            illustrationEmoji = "📺"
        ),
        Grade8TestQuestion(
            id = "yds_t7_q69",
            unitTitle = "Test 7: Situation & Paragraph Completion",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = """69. ---- In India, for instance, weddings are very big events and usually last for several days. Families often perform traditional rituals to bless the couple. When people get married in Japan, they often combine old Shinto traditions with new ones. In Mexico, weddings often include loud music, dancing, and lots of food. In some African countries, traditional tribal ceremonies may be a part of weddings.""",
            optionA = "Despite these cultural differences, weddings around the world share a common theme.",
            optionB = "Different countries have different wedding ceremonies that represent their cultures.",
            optionC = "During the marriage ceremony, the bride and groom will need witnesses for testimony.",
            optionD = "In wedding ceremonies, two people announce their love to each other.",
            optionE = "Wedding ceremonies bring families and friends together to celebrate the new couple.",
            correctOption = "B",
            explanation = "69. B -> Hindistan, Japonya, Meksika ve Afrika düğünlerinin kültürel farklılıklarını örnekleyen paragrafın giriş cümlesi: 'Different countries have different wedding ceremonies that represent their cultures'.",
            illustrationEmoji = "💒"
        ),
        Grade8TestQuestion(
            id = "yds_t7_q70",
            unitTitle = "Test 7: Situation & Paragraph Completion",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = """70. Cycling is a popular outdoor activity that is done for different purposes. Whether it is going to work or participating in competitive races, cyclists engage in this activity for many reasons. Moreover, cycling requires the right gear and equipment to ensure safety. ---- Selecting the suitable accessories and taking good care of your bike are essential aspects of this wonderful experience.""",
            optionA = "Understanding traffic laws and cycling etiquette is important for urban cyclists.",
            optionB = "Helmets, cycling shoes, and padded shorts are necessary items for any cyclist.",
            optionC = "Joining a cycling club provides opportunities for socialising and skill improvement.",
            optionD = "Cyclists must follow safety rules when they ride on public roads.",
            optionE = "Having a high-quality bicycle improves comfort and performance on extended rides.",
            correctOption = "B",
            explanation = "70. B -> 'requires the right gear and equipment' ve ardından 'Selecting the suitable accessories' ifadeleri arasına bisiklet ekipmanlarını örnekleyen B seçeneği gelir: 'Helmets, cycling shoes, and padded shorts are necessary items'.",
            illustrationEmoji = "🚴"
        )
    )

    // =========================================================================
    // TEST 8 (Questions 71 - 80: Paragraph Completion & Translation)
    // =========================================================================
    val test8Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "yds_t8_q71",
            unitTitle = "Test 8: Paragraph & Translation",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = """71. Stargazing is the act of observing and enjoying the night sky. It is affordable, as it is possible to do it with the naked eye. ---- For example, they can download a stargazing app to learn more about sky objects. Plus, checking the weather for a clear sky and dressing suitably for the weather are important. Taking a camping chair to sit comfortably and getting binoculars to see the details better are other things to consider.""",
            optionA = "Engaging in the activity also provides an escape from the stress of everyday life.",
            optionB = "For a perfect experience, stargazers can make some preparations before the event.",
            optionC = "The event is also incredibly relaxing because it connects participants with nature.",
            optionD = "Individuals should get as far away from city lights as possible to see the stars better.",
            optionE = "There are numerous objects to observe in the sky for fans of this activity.",
            correctOption = "B",
            explanation = "71. B -> 'For a perfect experience, stargazers can make some preparations before the event' ifadesi ardından gelen 'For example, they can download a stargazing app... checking the weather... dressing suitably' hazırlık örneklerini karşılar.",
            illustrationEmoji = "✨"
        ),
        Grade8TestQuestion(
            id = "yds_t8_q72",
            unitTitle = "Test 8: Paragraph & Translation",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = """72. ---- Creating things on your own, from home decor to gadgets, is getting very popular. DIY is not just about saving money; it is about feeling accomplished and showing off your imagination. It lets people personalise their belongings and express their own style. If you want a creative and fulfilling way to spend your time, consider trying out some DIY projects and see what you can make.""",
            optionA = "Every do-it-yourself (DIY) project requires careful planning and effort.",
            optionB = "Many people today are really into do-it-yourself (DIY) projects.",
            optionC = "Not all do-it-yourself (DIY) projects are equally affordable.",
            optionD = "People get better at do-it-yourself (DIY) projects with practice.",
            optionE = "Do-it-yourself (DIY) projects are great for spending more time with family.",
            correctOption = "B",
            explanation = "72. B -> Paragrafın girişine en uygun ifade: 'Many people today are really into do-it-yourself (DIY) projects' (Bugünlerde pek çok insan kendin-yap projelerine oldukça meraklıdır).",
            illustrationEmoji = "🛠️"
        ),
        Grade8TestQuestion(
            id = "yds_t8_q73",
            unitTitle = "Test 8: Paragraph & Translation",
            promptText = ENG_TR_TRANSLATION_PROMPT,
            questionText = "73. Photography allows people to capture special moments and memories.",
            optionA = "Fotoğrafçılık, insanların özel anları ve anıları yakalamasına olanak tanır.",
            optionB = "İnsanlar, özel anları ve anıları yakalamak için fotoğraflar çeker.",
            optionC = "Fotoğrafçılık, hem anıları hem de özel anları yakalamaya izin verir.",
            optionD = "Özel anları ve anıları yakalamak sadece fotoğrafçılık ile mümkündür.",
            optionE = "Fotoğrafçılık sayesinde insanlar özel anları ve anıları yakalayabilir.",
            correctOption = "A",
            explanation = "73. A -> 'Photography allows people to capture special moments and memories' -> 'Fotoğrafçılık, insanların özel anları ve anıları yakalamasına olanak tanır'.",
            illustrationEmoji = "📸"
        ),
        Grade8TestQuestion(
            id = "yds_t8_q74",
            unitTitle = "Test 8: Paragraph & Translation",
            promptText = ENG_TR_TRANSLATION_PROMPT,
            questionText = "74. Solving puzzles can train your brain and improve mental skills.",
            optionA = "Beyni eğiten ve zihinsel becerileri geliştiren şey bulmacadır.",
            optionB = "Bulmaca çözerken zihinsel becerileriniz ile beyniniz de gelişir.",
            optionC = "Bulmaca çözmek, beyninizi eğitebilir ve zihinsel becerileri geliştirebilir.",
            optionD = "Zihinsel becerilerinizi geliştirmeniz için bulmaca çözmeniz gerekmektedir.",
            optionE = "Beyni geliştiren bulmacalar, zihinsel becerileri de arttırmaktadır.",
            correctOption = "C",
            explanation = "74. C -> 'Solving puzzles can train your brain and improve mental skills' -> 'Bulmaca çözmek, beyninizi eğitebilir ve zihinsel becerileri geliştirebilir'.",
            illustrationEmoji = "🧩"
        ),
        Grade8TestQuestion(
            id = "yds_t8_q75",
            unitTitle = "Test 8: Paragraph & Translation",
            promptText = ENG_TR_TRANSLATION_PROMPT,
            questionText = "75. A healthy gaming experience requires time management and careful content choice.",
            optionA = "Sağlıklı bir oyun deneyimi için zaman yönetimi ve dikkatli içerik seçimi önemlidir.",
            optionB = "Oyun deneyiminin sağlıklı olması için zaman yönetimi ve dikkatli içerik seçimi gerekir.",
            optionC = "Zaman yönetimi ve dikkatli içerik seçimi, sağlıklı bir oyun deneyimi sağlar.",
            optionD = "Sağlıklı bir oyun deneyimi, zaman yönetimi ve dikkatli içerik seçimi gerektirir.",
            optionE = "Hem zaman yönetimi hem dikkatli içerik seçimi, sağlıklı bir oyun deneyimi için gereklidir.",
            correctOption = "D",
            explanation = "75. D -> 'A healthy gaming experience requires time management and careful content choice' -> 'Sağlıklı bir oyun deneyimi, zaman yönetimi ve dikkatli içerik seçimi gerektirir'.",
            illustrationEmoji = "🎮"
        ),
        Grade8TestQuestion(
            id = "yds_t8_q76",
            unitTitle = "Test 8: Paragraph & Translation",
            promptText = ENG_TR_TRANSLATION_PROMPT,
            questionText = "76. Running is both a race and a type of training for endurance in many sports.",
            optionA = "Çoğu spor için bir tür dayanıklılık antrenmanı olan koşu, ayrıca bir yarıştır.",
            optionB = "Koşu, hem bir yarış hem de birçok sporda bir tür dayanıklılık antrenmanıdır.",
            optionC = "Hem bir yarış hem de bir tür dayanıklılık antrenmanı olan spor, koşudur.",
            optionD = "Koşu, bir tür yarış olduğu kadar aynı zamanda bir dayanıklılık antrenmanıdır.",
            optionE = "Bir yarış türü olan koşu, birçok sporda da bir tür dayanıklılık antrenmanıdır.",
            correctOption = "B",
            explanation = "76. B -> 'Running is both a race and a type of training for endurance in many sports' -> 'Koşu, hem bir yarış hem de birçok sporda bir tür dayanıklılık antrenmanıdır'.",
            illustrationEmoji = "🏃"
        ),
        Grade8TestQuestion(
            id = "yds_t8_q77",
            unitTitle = "Test 8: Paragraph & Translation",
            promptText = TR_ENG_TRANSLATION_PROMPT,
            questionText = "77. Step aerobik gibi spor aktivitelerine katılmak egzersizleri daha keyifli hâle getirir.",
            optionA = "Participating in step aerobics classes allows us to exercise more entertainingly.",
            optionB = "Activities, such as step aerobics, are more amusing than doing exercises.",
            optionC = "Engaging in sports activities like step aerobics makes exercises more enjoyable.",
            optionD = "Step aerobics, among all activities, is the most pleasing way to exercise.",
            optionE = "Step aerobics increases participation, as it is a very funny exercise.",
            correctOption = "C",
            explanation = "77. C -> 'Engaging in sports activities like step aerobics makes exercises more enjoyable' Türkçe cümlenin birebir ve en doğru İngilizce karşılığıdır.",
            illustrationEmoji = "🤸"
        ),
        Grade8TestQuestion(
            id = "yds_t8_q78",
            unitTitle = "Test 8: Paragraph & Translation",
            promptText = TR_ENG_TRANSLATION_PROMPT,
            questionText = "78. Takım sporlarında başarılı olmak için takım çalışması ve işbirliği gereklidir.",
            optionA = "The success of team sports depends on teamwork and cooperation.",
            optionB = "Cooperation and teamwork are of great importance in team sports.",
            optionC = "Teamwork and cooperation are the main requirements for success in team sports.",
            optionD = "There is no success in team sports without teamwork and cooperation.",
            optionE = "Teamwork and cooperation are necessary to succeed in team sports.",
            correctOption = "E",
            explanation = "78. E -> 'Teamwork and cooperation are necessary to succeed in team sports' ('Takım sporlarında başarılı olmak için takım çalışması ve işbirliği gereklidir').",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "yds_t8_q79",
            unitTitle = "Test 8: Paragraph & Translation",
            promptText = TR_ENG_TRANSLATION_PROMPT,
            questionText = "79. İnsanlar, zihin-beden egzersizlerini rutinlerine eklerlerse günlük yaşamlarında dengede olurlar.",
            optionA = "Unless people feel balanced, they will not add mind-body exercises to their routines.",
            optionB = "If people add mind-body exercises to their routines, they will be balanced in their daily lives.",
            optionC = "People will have a balanced life when they practise mind-body exercises in their daily lives.",
            optionD = "Due to daily mind-body exercises, people will be balanced in their routine lives.",
            optionE = "People are balanced in their daily lives because they add mind-body exercises to their routines.",
            correctOption = "B",
            explanation = "79. B -> 'If people add mind-body exercises to their routines, they will be balanced in their daily lives' (Şart cümlesi: 'eklerlerse ... dengede olurlar').",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "yds_t8_q80",
            unitTitle = "Test 8: Paragraph & Translation",
            promptText = TR_ENG_TRANSLATION_PROMPT,
            questionText = "80. Yayın hizmetleri sayesinde film ve TV hayranları daha fazla seçeneğe sahip oldu.",
            optionA = "Film and TV fans will be happy because streaming services have more choices.",
            optionB = "If streaming services do not exist, film and TV fans will not have more choices.",
            optionC = "Thanks to streaming services, film and TV fans have had more choices.",
            optionD = "Film and TV fans have had more choices since streaming services started.",
            optionE = "To have more choices, film and TV lovers should have streaming services.",
            correctOption = "C",
            explanation = "80. C -> 'Thanks to streaming services, film and TV fans have had more choices' ('Yayın hizmetleri sayesinde ... daha fazla seçeneğe sahip oldu').",
            illustrationEmoji = "📺"
        )
    )

    // =========================================================================
    // TEST 9 (Questions 81 - 90: Irrelevant Sentence)
    // =========================================================================
    val test9Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "yds_t9_q81",
            unitTitle = "Test 9: Irrelevant Sentence",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "81. (I) Camping has a lot of advantages for those who enjoy spending time outdoors. (II) Firstly, it provides an opportunity to escape from the stress of everyday life. (III) One of the drawbacks is the unpredictable weather conditions, such as sudden rainstorms. (IV) Additionally, it encourages physical activity through hiking or other outdoor pursuits. (V) It also allows individuals to develop their survival skills.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "81. C -> Paragraf kamp yapmanın avantajlarını (I, II, IV, V) sıralarken III numaralı cümle dezavantajdan bahsederek akışı bozar.",
            illustrationEmoji = "⛺"
        ),
        Grade8TestQuestion(
            id = "yds_t9_q82",
            unitTitle = "Test 9: Irrelevant Sentence",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "82. (I) Wakeboarding is a water sport that involves riding a board on the surface of the water. (II) It has been around for about 50 years and has greatly grown in popularity. (III) Riders are pulled by a boat or a cable system at high speed. (IV) They can perform tricks and jumps on the waves. (V) It is fun and exciting, but it requires a good sense of balance and coordination.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "B",
            explanation = "82. B -> Paragraf wakeboarding sporunun nasıl yapıldığını ve dinamiklerini anlatırken II numaralı tarihi popülarite bilgisi akışı bozar.",
            illustrationEmoji = "🏄"
        ),
        Grade8TestQuestion(
            id = "yds_t9_q83",
            unitTitle = "Test 9: Irrelevant Sentence",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "83. (I) E-sports is a type of sport that involves multiplayer video game competitions at the professional level. (II) The best e-sports games usually have a high level of excitement and fan support worldwide. (III) Strategy games are among the most common types within this sport. (IV) Professional gamers usually start their careers at the age of 16–17. (V) The main goal of this kind is to take control of more areas than the opponent.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "83. D -> Paragrafta strateji oyunlarının yapısı ve hedefleri anlatılırken (III ve V birbiriyle bağlantılı), IV numaralı oyuncuların başlama yaşı cümlesi akışı bozar.",
            illustrationEmoji = "🎮"
        ),
        Grade8TestQuestion(
            id = "yds_t9_q84",
            unitTitle = "Test 9: Irrelevant Sentence",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "84. (I) Many people love family picnics because they are a great way to relax, eat, and have fun. (II) Families put blankets on the grass and set up picnic boxes full of tasty food. (III) The kids laugh and play games while the adults relax and enjoy the peace. (IV) With rides and activities, people can have a great time at theme parks. (V) At a family picnic, there is something for everyone to enjoy.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "84. D -> Aile pikniklerinin anlatıldığı metinde IV numaralı tema parkları cümlesi akışı bozar.",
            illustrationEmoji = "🧺"
        ),
        Grade8TestQuestion(
            id = "yds_t9_q85",
            unitTitle = "Test 9: Irrelevant Sentence",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "85. (I) The Olympics are international sporting events, and thousands of athletes compete in them. (II) They are divided into Summer and Winter Olympics and are held every four years. (III) The International Olympic Committee chooses the organisation’s host city. (IV) The Olympic torch, as well as the opening and closing ceremonies, play an essential role. (V) It is also responsible for deciding the sports that will take place in the event.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "85. D -> III ve V numaralı cümleler Uluslararası Olimpiyat Komitesi'nin görevlerini ardışık olarak açıklarken IV numaralı meşale ve törenler cümlesi araya girip akışı bozar.",
            illustrationEmoji = "🏅"
        ),
        Grade8TestQuestion(
            id = "yds_t9_q86",
            unitTitle = "Test 9: Irrelevant Sentence",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "86. (I) Geocaching is a real-world outdoor treasure hunting game. (II) Participants go to a specific set of coordinates and try to find the hidden geocaches. (III) These containers usually have a logbook for participants to sign. (IV) When they locate and record their discovery in the logbook, they re-hide the geocache so that others can find it. (V) It can be a great way to explore new areas and different landscapes.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "E",
            explanation = "86. E -> Geocaching kutularını bulma, imzalama ve saklama sürecinin detayları anlatılırken V numaralı genel manzara keşfi cümlesi paragrafın odağını saptırır.",
            illustrationEmoji = "🧭"
        ),
        Grade8TestQuestion(
            id = "yds_t9_q87",
            unitTitle = "Test 9: Irrelevant Sentence",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "87. (I) In painting lessons, students learn different ways to show their creativity on canvas. (II) They learn how to mix colours and use various brush strokes. (III) A lot of painting schools teach them different styles like realism and abstract art. (IV) Experienced managers lead workshops and share their knowledge with practical exercises. (V) At painting schools, students also meet other people who love art as much as they do.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "87. D -> Resim dersleri ve teknikleri anlatılırken IV numaralı 'deneyimli yöneticiler atölye yönetir' cümlesi anlam akışını bozar.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "yds_t9_q88",
            unitTitle = "Test 9: Irrelevant Sentence",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "88. (I) Organising an event involves careful planning and coordination. (II) First of all, you need to determine the purpose of the event. (III) Then, you should create a budget and timeline to guide your preparations. (IV) After that, you need to find a cool place and organise the food service and fun stuff. (V) Finally, you might consider consulting an event management company for a better facility.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "E",
            explanation = "88. E -> Kişisel olarak etkinlik planlama aşamaları sıralandıktan sonra (II, III, IV) dışarıdan şirket danışmanlığı öneren V numaralı cümle akışla çelişir.",
            illustrationEmoji = "📋"
        ),
        Grade8TestQuestion(
            id = "yds_t9_q89",
            unitTitle = "Test 9: Irrelevant Sentence",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "89. (I) Birdwatching is a peaceful outdoor hobby that connects enthusiasts with nature. (II) Observers often carry binoculars and field guides to identify various avian species. (III) Many birdwatchers travel long distances to visit wetlands and nature reserves during migration seasons. (IV) Hunting regulations have become increasingly strict in recent years to protect endangered deer. (V) Spending quiet hours in natural habitats also offers a great way to relieve stress.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "89. D -> Kuş gözlemciliği ve doğa ile bağ anlatılırken IV numaralı geyik avlama kısıtlamaları cümlesi akışı bozar.",
            illustrationEmoji = "🦅"
        ),
        Grade8TestQuestion(
            id = "yds_t9_q90",
            unitTitle = "Test 9: Irrelevant Sentence",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "90. (I) Skateboarding requires dedication, balance, and hours of regular practice. (II) Beginners usually start by learning how to stand comfortably on the board and push forward. (III) Skateparks with ramps and rails provide safe environments for performing advanced tricks. (IV) Ice skating arenas must keep their indoor temperatures well below freezing throughout the summer. (V) Protective equipment like helmets and knee pads helps prevent serious injuries while skating.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "90. D -> Kaykay (skateboarding) sporu ve güvenlik önlemleri anlatılırken IV numaralı buz pateni pistleri cümlesi akışı bozar.",
            illustrationEmoji = "🛹"
        )
    )

    val allTests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Cloze Test (Aikido & Skydiving)",
            description = "Aikido (1-5) & Skydiving (6-10) Parçaları • 10 Soru",
            questions = test1Questions
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Cloze Test (Origami & Kayaking)",
            description = "Origami (11-15) & Kayaking (16-20) Parçaları • 10 Soru",
            questions = test2Questions
        ),
        Grade8Test(
            testNumber = 3,
            title = "Test 3: Sentence Completion & Reading",
            description = "Cümle Tamamlama (21-28) & Crafting (29-30) • 10 Soru",
            questions = test3Questions
        ),
        Grade8Test(
            testNumber = 4,
            title = "Test 4: Reading Comprehension",
            description = "Crafting (31), Obstacle (32-34), Heli-skiing (35-37), Extreme (38-40) • 10 Soru",
            questions = test4Questions
        ),
        Grade8Test(
            testNumber = 5,
            title = "Test 5: Dialogue & Restatement",
            description = "Diyalog Tamamlama (41-48) & Anlamca En Yakın (49-50) • 10 Soru",
            questions = test5Questions
        ),
        Grade8Test(
            testNumber = 6,
            title = "Test 6: Restatement & Situation",
            description = "Anlamca En Yakın (51-56) & Duruma Uygun İfade (57-60) • 10 Soru",
            questions = test6Questions
        ),
        Grade8Test(
            testNumber = 7,
            title = "Test 7: Situation & Paragraph Completion",
            description = "Duruma Uygun İfade (61-64) & Paragraf Tamamlama (65-70) • 10 Soru",
            questions = test7Questions
        ),
        Grade8Test(
            testNumber = 8,
            title = "Test 8: Paragraph & Translation",
            description = "Paragraf Tamamlama (71-72) & Çeviri Soruları (73-80) • 10 Soru",
            questions = test8Questions
        ),
        Grade8Test(
            testNumber = 9,
            title = "Test 9: Irrelevant Sentence",
            description = "Akışı Bozan Cümle Soruları (81-90) • 10 Soru",
            questions = test9Questions
        ),
        Grade8Test(
            testNumber = 10,
            title = "Test 10",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart2.test10Questions
        ),
        Grade8Test(
            testNumber = 11,
            title = "Test 11",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart2.test11Questions
        ),
        Grade8Test(
            testNumber = 12,
            title = "Test 12",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart2.test12Questions
        ),
        Grade8Test(
            testNumber = 13,
            title = "Test 13",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart2.test13Questions
        ),
        Grade8Test(
            testNumber = 14,
            title = "Test 14",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart2.test14Questions
        ),
        Grade8Test(
            testNumber = 15,
            title = "Test 15",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart3.test15Questions
        ),
        Grade8Test(
            testNumber = 16,
            title = "Test 16",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart3.test16Questions
        ),
        Grade8Test(
            testNumber = 17,
            title = "Test 17",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart3.test17Questions
        ),
        Grade8Test(
            testNumber = 18,
            title = "Test 18",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart3.test18Questions
        ),
        Grade8Test(
            testNumber = 19,
            title = "Test 19",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart3.test19Questions
        ),
        Grade8Test(
            testNumber = 20,
            title = "Test 20",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart4.test20Questions
        ),
        Grade8Test(
            testNumber = 21,
            title = "Test 21",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart4.test21Questions
        ),
        Grade8Test(
            testNumber = 22,
            title = "Test 22",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart5.test22Questions
        ),
        Grade8Test(
            testNumber = 23,
            title = "Test 23",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart5.test23Questions
        ),
        Grade8Test(
            testNumber = 24,
            title = "Test 24",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart5.test24Questions
        ),
        Grade8Test(
            testNumber = 25,
            title = "Test 25",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart6.test25Questions
        ),
        Grade8Test(
            testNumber = 26,
            title = "Test 26",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart6.test26Questions
        ),
        Grade8Test(
            testNumber = 27,
            title = "Test 27",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart6.test27Questions
        ),
        Grade8Test(
            testNumber = 28,
            title = "Test 28",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart7.test28Questions
        ),
        Grade8Test(
            testNumber = 29,
            title = "Test 29",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart7.test29Questions
        ),
        Grade8Test(
            testNumber = 30,
            title = "Test 30",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart7.test30Questions
        ),
        Grade8Test(
            testNumber = 31,
            title = "Test 31",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart8.test31Questions
        ),
        Grade8Test(
            testNumber = 32,
            title = "Test 32",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart8.test32Questions
        ),
        Grade8Test(
            testNumber = 33,
            title = "Test 33",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart8.test33Questions
        ),
        Grade8Test(
            testNumber = 34,
            title = "Test 34",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart9.test34Questions
        ),
        Grade8Test(
            testNumber = 35,
            title = "Test 35",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart9.test35Questions
        ),
        Grade8Test(
            testNumber = 36,
            title = "Test 36",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart10.test36Questions
        ),
        Grade8Test(
            testNumber = 37,
            title = "Test 37",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart10.test37Questions
        ),
        Grade8Test(
            testNumber = 38,
            title = "Test 38",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart10.test38Questions
        ),
        Grade8Test(
            testNumber = 39,
            title = "Test 39",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart11.test39Questions
        ),
        Grade8Test(
            testNumber = 40,
            title = "Test 40",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart11.test40Questions
        ),
        Grade8Test(
            testNumber = 41,
            title = "Test 41",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart12.test41Questions
        ),
        Grade8Test(
            testNumber = 42,
            title = "Test 42",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart12.test42Questions
        ),
        Grade8Test(
            testNumber = 43,
            title = "Test 43",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart12.test43Questions
        ),
        Grade8Test(
            testNumber = 44,
            title = "Test 44",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart13.test44Questions
        ),
        Grade8Test(
            testNumber = 45,
            title = "Test 45",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart13.test45Questions
        ),
        Grade8Test(
            testNumber = 46,
            title = "Test 46",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart14.test46Questions
        ),
        Grade8Test(
            testNumber = 47,
            title = "Test 47",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart14.test47Questions
        ),
        Grade8Test(
            testNumber = 48,
            title = "Test 48",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart14.test48Questions
        ),
        Grade8Test(
            testNumber = 49,
            title = "Test 49",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart15.test49Questions
        ),
        Grade8Test(
            testNumber = 50,
            title = "Test 50",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart15.test50Questions
        ),
        Grade8Test(
            testNumber = 51,
            title = "Test 51",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart16.test51Questions
        ),
        Grade8Test(
            testNumber = 52,
            title = "Test 52",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart16.test52Questions
        ),
        Grade8Test(
            testNumber = 53,
            title = "Test 53",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart16.test53Questions
        ),
        Grade8Test(
            testNumber = 54,
            title = "Test 54",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart17.test54Questions
        ),
        Grade8Test(
            testNumber = 55,
            title = "Test 55",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart17.test55Questions
        ),
        Grade8Test(
            testNumber = 56,
            title = "Test 56",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart18.test56Questions
        ),
        Grade8Test(
            testNumber = 57,
            title = "Test 57",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart18.test57Questions
        ),
        Grade8Test(
            testNumber = 58,
            title = "Test 58",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart18.test58Questions
        ),
        Grade8Test(
            testNumber = 59,
            title = "Test 59",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart19.test59Questions
        ),
        Grade8Test(
            testNumber = 60,
            title = "Test 60",
            description = "Sözcük ve Edat Bilgisi • 16 Soru",
            questions = Grade12TestsPart19.test60Questions
        )
    )

    // Unit representation for Grade 12 (School track) & Level 10 (Extracurricular track)
    fun getGrade12TestUnits(): List<EnglishUnit> {
        return listOf(
            YksPastExamsRepository.createPastExamUnit(gradeId = 12),
            EnglishUnit(
                id = "g12_tests_unit",
                grade = 12,
                unitNumber = 2,
                book = 1,
                title = "Özgün Sınav Denemeleri",
                turkishTitle = "YKS-DİL & YDS Sınav Testleri (Test 1-60)",
                emoji = "📝",
                description = "Cloze test, cümle tamamlama, okuma parçaları, diyalog, çeviri, akışı bozan cümle ve kelime testleri (60 Test, 906 Soru)",
                words = listOf(
                    VocabWord("accomplishment", "başarı", "n", "Winning the award was a major accomplishment.", "🏆"),
                    VocabWord("acquire", "edinmek", "v", "She worked hard to acquire new skills.", "🧠"),
                    VocabWord("affordable", "uygun fiyatlı", "adj", "The hostel offers affordable rooms.", "🏷️"),
                    VocabWord("maintain", "sürdürmek", "v", "Farmers focus on maintaining crop health.", "🌾"),
                    VocabWord("credit with", "atfetmek", "v", "He was credited with inventing the device.", "🚲")
                )
            )
        )
    }

    fun getLevel10TestUnits(): List<EnglishUnit> {
        return listOf(
            YksPastExamsRepository.createPastExamUnit(gradeId = 110),
            EnglishUnit(
                id = "lvl10_tests_unit",
                grade = 110,
                unitNumber = 2,
                book = 1,
                title = "Özgün Sınav Denemeleri",
                turkishTitle = "Level 10: YKS-DİL & YDS Testleri (Test 1-60)",
                emoji = "📝",
                description = "Cloze test, cümle tamamlama, okuma parçaları, diyalog, durum, çeviri ve kelime testleri (60 Test, 906 Soru)",
                words = listOf(
                    VocabWord("accomplishment", "başarı", "n", "Winning the award was a major accomplishment.", "🏆"),
                    VocabWord("acquire", "edinmek", "v", "She worked hard to acquire new skills.", "🧠"),
                    VocabWord("affordable", "uygun fiyatlı", "adj", "The hostel offers affordable rooms.", "🏷️"),
                    VocabWord("maintain", "sürdürmek", "v", "Farmers focus on maintaining crop health.", "🌾"),
                    VocabWord("credit with", "atfetmek", "v", "He was credited with inventing the device.", "🚲")
                )
            )
        )
    }
}
