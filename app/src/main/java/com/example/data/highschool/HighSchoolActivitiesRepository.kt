package com.example.data.highschool

import com.example.data.cefr.CefrActivitiesRepository.CefrBlankFillExercise
import com.example.data.model.BlankFillItem
import com.example.data.model.EnglishUnit
import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.InlineChoiceItem

/**
 * HighSchoolActivitiesRepository provides activities (Quizzes, Fill in the Blanks,
 * Choose Right Word, and Definitions) for High School (9, 10, 11, 12. Sınıf) units.
 */
object HighSchoolActivitiesRepository {

    // =========================================================================
    // 9. SINIF 1. TEMA: SCHOOL LIFE - QUIZ (10 Multiple Choice Questions)
    // =========================================================================
    val grade9Theme1QuizQuestions = listOf(
        Grade8TestQuestion(
            id = "g9_t1_q1",
            unitTitle = "Theme 1: School Life",
            questionText = "1. A place where valuable works of art like paintings and sculptures are exhibited is an ______.",
            optionA = "art museum",
            optionB = "ancient ruin",
            optionC = "castle",
            optionD = "square",
            correctOption = "A",
            explanation = "Art museum (sanat müzesi), sanat eserlerinin ve tabloların sergilendiği yerdir.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "g9_t1_q2",
            unitTitle = "Theme 1: School Life",
            questionText = "2. A structure built to remind people of a famous person or an important historical event is called a ______.",
            optionA = "tower",
            optionB = "monument",
            optionC = "boat ride",
            optionD = "bath",
            correctOption = "B",
            explanation = "Monument (anıt / abide), önemli bir kişiyi veya olayı anmak için inşa edilen yapıdır.",
            illustrationEmoji = "🗽"
        ),
        Grade8TestQuestion(
            id = "g9_t1_q3",
            unitTitle = "Theme 1: School Life",
            questionText = "3. Norway is worldwide known for its magnificent ______, which are deep sea inlets between high cliffs.",
            optionA = "palaces",
            optionB = "squares",
            optionC = "fjords",
            optionD = "towers",
            correctOption = "C",
            explanation = "Fjords (fiyortlar), dik ve yüksek kayalıklar arasındaki dar ve derin deniz koylarıdır.",
            illustrationEmoji = "🏞️"
        ),
        Grade8TestQuestion(
            id = "g9_t1_q4",
            unitTitle = "Theme 1: School Life",
            questionText = "4. The first language a person learns to speak as a child is known as their ______.",
            optionA = "tourist spot",
            optionB = "native language",
            optionC = "historical site",
            optionD = "journey",
            correctOption = "B",
            explanation = "Native language (ana dil), insanın doğuştan öğrendiği ilk dildir.",
            illustrationEmoji = "💬"
        ),
        Grade8TestQuestion(
            id = "g9_t1_q5",
            unitTitle = "Theme 1: School Life",
            questionText = "5. Many high school students want to ______ extracurricular clubs to make new friends and learn new skills.",
            optionA = "head to",
            optionB = "join",
            optionC = "endure",
            optionD = "differ",
            correctOption = "B",
            explanation = "Join (katılmak), bir kulübe ya da topluluğa üye olmak veya etkinliğe katılmak anlamına gelir.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "g9_t1_q6",
            unitTitle = "Theme 1: School Life",
            questionText = "6. The Galata ______ in Istanbul offers a breathtaking panoramic view of the historical city.",
            optionA = "Tower",
            optionB = "Square",
            optionC = "Fjord",
            optionD = "Bath",
            correctOption = "A",
            explanation = "Tower (kule), yüksek ve dar mimari yapıdır. Galata Kulesi (Galata Tower).",
            illustrationEmoji = "🗼"
        ),
        Grade8TestQuestion(
            id = "g9_t1_q7",
            unitTitle = "Theme 1: School Life",
            questionText = "7. Pamukkale ______ its white travertine terraces and thermal hot springs.",
            optionA = "is famous for",
            optionB = "heads to",
            optionC = "cuts off",
            optionD = "calls off",
            correctOption = "A",
            explanation = "Be famous for (bir şey ile ünlü olmak), Pamukkale beyaz travertenleri ile meşhurdur.",
            illustrationEmoji = "⭐"
        ),
        Grade8TestQuestion(
            id = "g9_t1_q8",
            unitTitle = "Theme 1: School Life",
            questionText = "8. The activity of visiting famous landmarks, monuments, and places of interest in a city is called ______.",
            optionA = "baths",
            optionB = "sightseeing",
            optionC = "journey",
            optionD = "boat ride",
            correctOption = "B",
            explanation = "Sightseeing (turistik yerleri gezme / şehir turu yapma), tarihi ve ünlü yerleri gezmektir.",
            illustrationEmoji = "📸"
        ),
        Grade8TestQuestion(
            id = "g9_t1_q9",
            unitTitle = "Theme 1: School Life",
            questionText = "9. Topkapı ______ was the grand residence of Ottoman sultans for nearly four centuries.",
            optionA = "Square",
            optionB = "Palace",
            optionC = "Ruin",
            optionD = "Fjord",
            correctOption = "B",
            explanation = "Palace (saray), kralların ve padişahların resmi ikametgahı olan büyük ve görkemli konuttur.",
            illustrationEmoji = "👑"
        ),
        Grade8TestQuestion(
            id = "g9_t1_q10",
            unitTitle = "Theme 1: School Life",
            questionText = "10. Which word means 'belonging to times long past or very old; historical'?",
            optionA = "Ancient",
            optionB = "Fluent",
            optionC = "Native",
            optionD = "Chilean",
            correctOption = "A",
            explanation = "Ancient (antik / çok eski), geçmiş çok eski çağlara ait anlamına gelir.",
            illustrationEmoji = "🏛️"
        )
    )

    val grade9Theme1Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: School Life & World Culture",
            description = "Tematik Kelime ve Anlam Testi (10 Soru)",
            questions = grade9Theme1QuizQuestions
        )
    )

    // =========================================================================
    // 9. SINIF 1. TEMA: FILL IN THE BLANKS (2 Exercises x 10 Sentences)
    // =========================================================================

    // Exercise 1: Word Bank: baths, be famous for, castle, fjords, join, location, native language, sightseeing, square, trip
    val grade9Theme1Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Vocabulary in Context",
        wordBank = listOf("baths", "be famous for", "castle", "fjords", "join", "location", "native language", "sightseeing", "square", "trip"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t1_ex1_s1",
                label = "1.",
                beforeBlank = "The medieval ",
                afterBlank = " on top of the hill was home to emperors centuries ago.",
                correctAnswer = "castle",
                hintTr = "kale / şato",
                emoji = "🏰"
            ),
            BlankFillItem(
                id = "g9_t1_ex1_s2",
                label = "2.",
                beforeBlank = "We spent our entire weekend ",
                afterBlank = " in Paris and visited the Eiffel Tower.",
                correctAnswer = "sightseeing",
                hintTr = "turistik yerleri gezme",
                emoji = "📸"
            ),
            BlankFillItem(
                id = "g9_t1_ex1_s3",
                label = "3.",
                beforeBlank = "Norway is renowned for its scenic coastal ",
                afterBlank = " between high mountain cliffs.",
                correctAnswer = "fjords",
                hintTr = "fiyortlar",
                emoji = "🏞️"
            ),
            BlankFillItem(
                id = "g9_t1_ex1_s4",
                label = "4.",
                beforeBlank = "In ancient Rome, citizens gathered to relax and swim in public ",
                afterBlank = ".",
                correctAnswer = "baths",
                hintTr = "hamamlar / kaplıcalar",
                emoji = "🛁"
            ),
            BlankFillItem(
                id = "g9_t1_ex1_s5",
                label = "5.",
                beforeBlank = "The city is proud to ",
                afterBlank = " its warm hospitality and delicious cuisine.",
                correctAnswer = "be famous for",
                hintTr = "bir şey ile ünlü olmak",
                emoji = "⭐"
            ),
            BlankFillItem(
                id = "g9_t1_ex1_s6",
                label = "6.",
                beforeBlank = "All freshmen are warmly encouraged to ",
                afterBlank = " a school club this term.",
                correctAnswer = "join",
                hintTr = "katılmak",
                emoji = "🤝"
            ),
            BlankFillItem(
                id = "g9_t1_ex1_s7",
                label = "7.",
                beforeBlank = "The GPS showed the exact ",
                afterBlank = " of the art museum in the city center.",
                correctAnswer = "location",
                hintTr = "konum / yer",
                emoji = "📍"
            ),
            BlankFillItem(
                id = "g9_t1_ex1_s8",
                label = "8.",
                beforeBlank = "Her ",
                afterBlank = " is Turkish, yet she speaks English and French fluently.",
                correctAnswer = "native language",
                hintTr = "ana dil",
                emoji = "💬"
            ),
            BlankFillItem(
                id = "g9_t1_ex1_s9",
                label = "9.",
                beforeBlank = "A crowd of people gathered in the town ",
                afterBlank = " to watch the outdoor concert.",
                correctAnswer = "square",
                hintTr = "meydan",
                emoji = "🏙️"
            ),
            BlankFillItem(
                id = "g9_t1_ex1_s10",
                label = "10.",
                beforeBlank = "Our class organized an unforgettable educational ",
                afterBlank = " to the science museum.",
                correctAnswer = "trip",
                hintTr = "kısa gezi / seyahat",
                emoji = "🎒"
            )
        )
    )

    // Exercise 2: Word Bank: ancient, Chilean, fluently, historical ruin, Hungarian, Korean, Norwegian, Polish, South Korean, Thai
    val grade9Theme1Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Nationalities & Sightseeing",
        wordBank = listOf("ancient", "Chilean", "fluently", "historical ruin", "Hungarian", "Korean", "Norwegian", "Polish", "South Korean", "Thai"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t1_ex2_s1",
                label = "1.",
                beforeBlank = "The team of archaeologists uncovered an ",
                afterBlank = " temple buried deep in the sand.",
                correctAnswer = "ancient",
                hintTr = "çok eski / antik",
                emoji = "🏛️"
            ),
            BlankFillItem(
                id = "g9_t1_ex2_s2",
                label = "2.",
                beforeBlank = "She practiced daily until she was able to speak English ",
                afterBlank = ".",
                correctAnswer = "fluently",
                hintTr = "akıcı bir şekilde",
                emoji = "🗣️"
            ),
            BlankFillItem(
                id = "g9_t1_ex2_s3",
                label = "3.",
                beforeBlank = "The tourists stopped to photograph the famous ",
                afterBlank = " of the ancient theater.",
                correctAnswer = "historical ruin",
                hintTr = "tarihi kalıntı / antik harabe",
                emoji = "🏺"
            ),
            BlankFillItem(
                id = "g9_t1_ex2_s4",
                label = "4.",
                beforeBlank = "Our exchange student from Santiago shared fascinating ",
                afterBlank = " traditions with us.",
                correctAnswer = "Chilean",
                hintTr = "Şilili",
                emoji = "🇨🇱"
            ),
            BlankFillItem(
                id = "g9_t1_ex2_s5",
                label = "5.",
                beforeBlank = "Budapest is the capital city where ",
                afterBlank = " is spoken as the official language.",
                correctAnswer = "Hungarian",
                hintTr = "Macar / Macarca",
                emoji = "🇭🇺"
            ),
            BlankFillItem(
                id = "g9_t1_ex2_s6",
                label = "6.",
                beforeBlank = "He listens to K-pop and studies hard to master conversational ",
                afterBlank = ".",
                correctAnswer = "Korean",
                hintTr = "Korece",
                emoji = "🇰🇷"
            ),
            BlankFillItem(
                id = "g9_t1_ex2_s7",
                label = "7.",
                beforeBlank = "The winter festival welcomed several ",
                afterBlank = " athletes who excel at cross-country skiing.",
                correctAnswer = "Norwegian",
                hintTr = "Norveçli / Norveççe",
                emoji = "🇳🇴"
            ),
            BlankFillItem(
                id = "g9_t1_ex2_s8",
                label = "8.",
                beforeBlank = "Frédéric Chopin is a celebrated figure in ",
                afterBlank = " musical history.",
                correctAnswer = "Polish",
                hintTr = "Polonyalı / Lehçe",
                emoji = "🇵🇱"
            ),
            BlankFillItem(
                id = "g9_t1_ex2_s9",
                label = "9.",
                beforeBlank = "The tech innovators from Seoul introduced a breakthrough ",
                afterBlank = " smart device.",
                correctAnswer = "South Korean",
                hintTr = "Güney Koreli",
                emoji = "🇰🇷"
            ),
            BlankFillItem(
                id = "g9_t1_ex2_s10",
                label = "10.",
                beforeBlank = "During our trip to Bangkok, we savored authentic spicy ",
                afterBlank = " dishes.",
                correctAnswer = "Thai",
                hintTr = "Taylandlı / Tayca",
                emoji = "🇹🇭"
            )
        )
    )

    // =========================================================================
    // 9. SINIF 1. TEMA: CHOOSE RIGHT WORD (Inline Choice Items)
    // =========================================================================
    val grade9Theme1InlineChoices = listOf(
        InlineChoiceItem(
            prefix = "The excited visitors took a scenic ",
            optionA = "boat ride",
            optionB = "castle",
            correctOption = "boat ride",
            suffix = " along the peaceful river.",
            emoji = "⛵",
            promptHint = "tekne gezintisi"
        ),
        InlineChoiceItem(
            prefix = "Ephesus is a world-renowned ",
            optionA = "historical site",
            optionB = "native language",
            correctOption = "historical site",
            suffix = " with ancient amphitheaters.",
            emoji = "🏛️",
            promptHint = "tarihi alan"
        ),
        InlineChoiceItem(
            prefix = "After studying abroad for a year, she speaks German ",
            optionA = "fluently",
            optionB = "ancient",
            correctOption = "fluently",
            suffix = " with local friends.",
            emoji = "🗣️",
            promptHint = "akıcı bir şekilde"
        ),
        InlineChoiceItem(
            prefix = "When the morning bell rings, students ",
            optionA = "head to",
            optionB = "baths",
            correctOption = "head to",
            suffix = " their respective classrooms.",
            emoji = "🧭",
            promptHint = "(bir yere) yönelmek"
        ),
        InlineChoiceItem(
            prefix = "Times Square in New York is an enormous ",
            optionA = "square",
            optionB = "tower",
            correctOption = "square",
            suffix = " famous for bright digital billboards.",
            emoji = "🏙️",
            promptHint = "meydan"
        ),
        InlineChoiceItem(
            prefix = "Our guide was born in Santiago and is of ",
            optionA = "Chilean",
            optionB = "Hungarian",
            correctOption = "Chilean",
            suffix = " origin.",
            emoji = "🇨🇱",
            promptHint = "Şilili"
        ),
        InlineChoiceItem(
            prefix = "The Louvre is the most visited ",
            optionA = "art museum",
            optionB = "fjords",
            correctOption = "art museum",
            suffix = " in the world, holding thousands of masterpieces.",
            emoji = "🎨",
            promptHint = "sanat müzesi"
        ),
        InlineChoiceItem(
            prefix = "The Eiffel ",
            optionA = "Tower",
            optionB = "Palace",
            correctOption = "Tower",
            suffix = " rises high into the Parisian sky.",
            emoji = "🗼",
            promptHint = "kule"
        ),
        InlineChoiceItem(
            prefix = "The school organized an autumn camping ",
            optionA = "trip",
            optionB = "monument",
            correctOption = "trip",
            suffix = " for all ninth graders.",
            emoji = "🎒",
            promptHint = "kısa seyahat / gezi"
        ),
        InlineChoiceItem(
            prefix = "While she speaks English at school, her ",
            optionA = "native language",
            optionB = "boat ride",
            correctOption = "native language",
            suffix = " spoken at home is Turkish.",
            emoji = "💬",
            promptHint = "ana dil"
        )
    )

    // =========================================================================
    // 9. SINIF 1. TEMA: DEFINITION DICTIONARY (All 40 Words)
    // =========================================================================
    val grade9Theme1Definitions: Map<String, String> = mapOf(
        "ancient" to "very old; historical",
        "art museum" to "a place to see pieces of art",
        "azerbaijani" to "a person from Azerbaijan / the language of Azerbaijan",
        "baths" to "public places where people have a bath or swim",
        "be famous for" to "to be known by many people",
        "boat ride" to "a short trip on a boat",
        "bulgarian" to "a person from Bulgaria / the language of Bulgaria",
        "castle" to "a large strong building for emperors",
        "chilean" to "a person from Chile",
        "fascinating" to "very interesting",
        "fjords" to "long, narrow areas of sea between high cliffs mostly in Norway",
        "fluently" to "easily and well",
        "head to" to "to go in a particular direction",
        "historical / ancient ruin" to "the parts of an old building that remain after the rest has been destroyed",
        "historical ruin" to "the parts of an old building that remain after the rest has been destroyed",
        "historical site" to "a place where an important past event occurred or having historical value",
        "hungarian" to "a person from Hungary / the language of Hungary",
        "join" to "to take part in an activity or become a member of",
        "journey" to "an act of traveling from one place to another",
        "kazakh" to "a person from Kazakhstan / the language of Kazakhstan",
        "korean" to "the language of Korea",
        "kyrgyz" to "a person from Kyrgyzstan / the language of Kyrgyzstan",
        "location" to "a particular place or position",
        "monument" to "a structure built to remember a person or event",
        "native" to "connected with the place where you were born",
        "native language" to "the first language you learn as a child",
        "norwegian" to "a person from Norway / the language of Norway",
        "palace" to "a large house that is the official home of a king or queen",
        "peruvian" to "a person from Peru",
        "polish" to "a person from Poland / the language of Poland",
        "sightseeing" to "the activity of visiting famous places in a city or area",
        "south korean" to "a person from South Korea",
        "square" to "an open, usually four-sided area in a town or city",
        "thai" to "a person from Thailand / the language of Thailand",
        "tourist attraction" to "a place people visit for pleasure and interest",
        "tourist spots" to "popular places visited by tourists",
        "tower" to "a tall, narrow building or part of a building",
        "trip" to "a journey in which you go now and come back soon",
        "turkish cypriot" to "a Turkish person from Cyprus",
        "turkmen" to "a person from Turkmenistan / the language of Turkmenistan",
        "uzbek" to "a person from Uzbekistan / the language of Uzbekistan"
    )

    // =========================================================================
    // 9. SINIF 2. TEMA: CLASSROOM LIFE - QUIZ (10 Multiple Choice Questions)
    // =========================================================================
    val grade9Theme2QuizQuestions = listOf(
        Grade8TestQuestion(
            id = "g9_t2_q1",
            unitTitle = "Theme 2: Classroom Life",
            questionText = "1. You need to _____ on the teacher's explanation so you don't miss important details.",
            optionA = "comb hair",
            optionB = "focus",
            optionC = "leave school",
            optionD = "take clothes off",
            correctOption = "B",
            explanation = "Focus (odaklanmak), dikkatinizi belirli bir konuya veya öğretmenin anlatımına vermek anlamına gelir.",
            illustrationEmoji = "🎯"
        ),
        Grade8TestQuestion(
            id = "g9_t2_q2",
            unitTitle = "Theme 2: Classroom Life",
            questionText = "2. Students should _____ regularly to keep up with their lessons.",
            optionA = "attend classes",
            optionB = "do household chores",
            optionC = "run errands",
            optionD = "have a break",
            correctOption = "A",
            explanation = "Attend classes (derslere katılmak), düzenli olarak okula ve derslere devam etmektir.",
            illustrationEmoji = "🏫"
        ),
        Grade8TestQuestion(
            id = "g9_t2_q3",
            unitTitle = "Theme 2: Classroom Life",
            questionText = "3. Please _____ your answers before handing in your exam paper.",
            optionA = "wake up",
            optionB = "check",
            optionC = "make the bed",
            optionD = "walk to school",
            correctOption = "B",
            explanation = "Check (kontrol etmek), sınav kağıdını teslim etmeden önce cevapları gözden geçirmektir.",
            illustrationEmoji = "✅"
        ),
        Grade8TestQuestion(
            id = "g9_t2_q4",
            unitTitle = "Theme 2: Classroom Life",
            questionText = "4. Our English lesson will _____ for forty-five minutes.",
            optionA = "clean face",
            optionB = "last",
            optionC = "participate",
            optionD = "take notes",
            correctOption = "B",
            explanation = "Last (sürmek), bir eylemin belirli bir zaman boyunca devam etmesi demektir.",
            illustrationEmoji = "⏳"
        ),
        Grade8TestQuestion(
            id = "g9_t2_q5",
            unitTitle = "Theme 2: Classroom Life",
            questionText = "5. Listen _____ so you understand all the instructions for the project.",
            optionA = "carefully",
            optionB = "rarely",
            optionC = "never",
            optionD = "occasionally",
            correctOption = "A",
            explanation = "Carefully (dikkatli bir şekilde), ayrıntılara özen göstererek dinlemektir.",
            illustrationEmoji = "🧐"
        ),
        Grade8TestQuestion(
            id = "g9_t2_q6",
            unitTitle = "Theme 2: Classroom Life",
            questionText = "6. I use a yellow marker to _____ the most important words in the text.",
            optionA = "recharge",
            optionB = "repeat",
            optionC = "highlight",
            optionD = "relax",
            correctOption = "C",
            explanation = "Highlight (vurgulamak / altını çizmek), metindeki önemli ifadelerin dikkat çekmesini sağlamaktır.",
            illustrationEmoji = "🖍️"
        ),
        Grade8TestQuestion(
            id = "g9_t2_q7",
            unitTitle = "Theme 2: Classroom Life",
            questionText = "7. Can you _____ the new vocabulary word one more time, please?",
            optionA = "repeat",
            optionB = "get out of bed",
            optionC = "leave home",
            optionD = "take the bus",
            correctOption = "A",
            explanation = "Repeat (tekrar etmek), bir sözcüğü veya cümleyi yeniden söylemektir.",
            illustrationEmoji = "🔁"
        ),
        Grade8TestQuestion(
            id = "g9_t2_q8",
            unitTitle = "Theme 2: Classroom Life",
            questionText = "8. During the lecture, it is a good habit to _____ in your notebook.",
            optionA = "take clothes off",
            optionB = "take notes",
            optionC = "comb hair",
            optionD = "arrive home",
            correctOption = "B",
            explanation = "Take notes (not almak), ders esnasında önemli bilgileri deftere yazmaktır.",
            illustrationEmoji = "✍️"
        ),
        Grade8TestQuestion(
            id = "g9_t2_q9",
            unitTitle = "Theme 2: Classroom Life",
            questionText = "9. All students are encouraged to actively _____ in classroom discussions.",
            optionA = "participate",
            optionB = "make the bed",
            optionC = "put clothes on",
            optionD = "return home",
            correctOption = "A",
            explanation = "Participate (katılmak / yer almak), sınıf içi tartışmalara ve etkinliklere dahil olmaktır.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "g9_t2_q10",
            unitTitle = "Theme 2: Classroom Life",
            questionText = "10. Completing this difficult _____ took us nearly two hours.",
            optionA = "task",
            optionB = "neatly",
            optionC = "every day",
            optionD = "slowly",
            correctOption = "A",
            explanation = "Task (görev / iş), tamamlanması gereken belirli bir ödev veya çalışmadır.",
            illustrationEmoji = "📋"
        )
    )

    val grade9Theme2Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Classroom Life & Study Habits",
            description = "Sınıf İçi ve Günlük Alışkanlıklar Testi (10 Soru)",
            questions = grade9Theme2QuizQuestions
        )
    )

    // =========================================================================
    // 9. SINIF 2. TEMA: FILL IN THE BLANKS (2 Exercises x 10 Sentences)
    // =========================================================================

    // Exercise 1: arrive home – do household chores – get dressed – have a break – have a shower – leave home – make the bed – run errands – wake up – walk to school
    val grade9Theme2Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Daily Routines & School Life",
        wordBank = listOf("arrive home", "do household chores", "get dressed", "have a break", "have a shower", "leave home", "make the bed", "run errands", "wake up", "walk to school"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t2_ex1_s1",
                label = "1.",
                beforeBlank = "My alarm rings at 7:00 AM, so that is when I usually ",
                afterBlank = ".",
                correctAnswer = "wake up",
                hintTr = "uyanmak",
                emoji = "⏰"
            ),
            BlankFillItem(
                id = "g9_t2_ex1_s2",
                label = "2.",
                beforeBlank = "After waking up, I immediately ",
                afterBlank = " to keep my bedroom neat and tidy.",
                correctAnswer = "make the bed",
                hintTr = "yatağı toplamak",
                emoji = "🛏️"
            ),
            BlankFillItem(
                id = "g9_t2_ex1_s3",
                label = "3.",
                beforeBlank = "I always ",
                afterBlank = " before putting on my school uniform in the morning.",
                correctAnswer = "have a shower",
                hintTr = "duş almak",
                emoji = "🚿"
            ),
            BlankFillItem(
                id = "g9_t2_ex1_s4",
                label = "4.",
                beforeBlank = "It only takes me five minutes to ",
                afterBlank = " and brush my teeth.",
                correctAnswer = "get dressed",
                hintTr = "giyinmek",
                emoji = "👔"
            ),
            BlankFillItem(
                id = "g9_t2_ex1_s5",
                label = "5.",
                beforeBlank = "We must ",
                afterBlank = " at 8:00 AM if we don't want to be late for the first lesson.",
                correctAnswer = "leave home",
                hintTr = "evden çıkmak",
                emoji = "🚪"
            ),
            BlankFillItem(
                id = "g9_t2_ex1_s6",
                label = "6.",
                beforeBlank = "Since the school is very close to our house, my brother and I ",
                afterBlank = ".",
                correctAnswer = "walk to school",
                hintTr = "okula yürümek",
                emoji = "🚶"
            ),
            BlankFillItem(
                id = "g9_t2_ex1_s7",
                label = "7.",
                beforeBlank = "After studying for two hours, we decided to ",
                afterBlank = " and drink some apple juice.",
                correctAnswer = "have a break",
                hintTr = "mola vermek",
                emoji = "☕"
            ),
            BlankFillItem(
                id = "g9_t2_ex1_s8",
                label = "8.",
                beforeBlank = "I usually ",
                afterBlank = " around 4:30 PM after a long day at school.",
                correctAnswer = "arrive home",
                hintTr = "eve varmak",
                emoji = "🏠"
            ),
            BlankFillItem(
                id = "g9_t2_ex1_s9",
                label = "9.",
                beforeBlank = "On Saturdays, I help my mother ",
                afterBlank = " like cleaning and washing the dishes.",
                correctAnswer = "do household chores",
                hintTr = "ev işlerini yapmak",
                emoji = "🧹"
            ),
            BlankFillItem(
                id = "g9_t2_ex1_s10",
                label = "10.",
                beforeBlank = "My father asked me to go to the post office and grocery shop to ",
                afterBlank = " for him.",
                correctAnswer = "run errands",
                hintTr = "ayak işlerini yapmak",
                emoji = "🏃‍♂️"
            )
        )
    )

    // Exercise 2: always – get back to – keep up with – neatly – never – occasionally – rarely – recharge – take the bus – work on
    val grade9Theme2Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Frequency & Study Habits",
        wordBank = listOf("always", "get back to", "keep up with", "neatly", "never", "occasionally", "rarely", "recharge", "take the bus", "work on"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t2_ex2_s1",
                label = "1.",
                beforeBlank = "The teacher asked us to write our essays ",
                afterBlank = " so they are easy to read.",
                correctAnswer = "neatly",
                hintTr = "düzenli biçimde",
                emoji = "📐"
            ),
            BlankFillItem(
                id = "g9_t2_ex2_s2",
                label = "2.",
                beforeBlank = "I ",
                afterBlank = " go to school on foot because I live very far away; I must ride a vehicle.",
                correctAnswer = "never",
                hintTr = "asla / hiçbir zaman",
                emoji = "🚫"
            ),
            BlankFillItem(
                id = "g9_t2_ex2_s3",
                label = "3.",
                beforeBlank = "When it rains heavily, I prefer to ",
                afterBlank = " instead of walking.",
                correctAnswer = "take the bus",
                hintTr = "otobüse binmek",
                emoji = "🚌"
            ),
            BlankFillItem(
                id = "g9_t2_ex2_s4",
                label = "4.",
                beforeBlank = "He is a very hardworking student; he ",
                afterBlank = " does his homework on time.",
                correctAnswer = "always",
                hintTr = "her zaman",
                emoji = "⏰"
            ),
            BlankFillItem(
                id = "g9_t2_ex2_s5",
                label = "5.",
                beforeBlank = "We usually take the train, but we ",
                afterBlank = " travel by bus on sunny days.",
                correctAnswer = "occasionally",
                hintTr = "ara sıra",
                emoji = "🌤️"
            ),
            BlankFillItem(
                id = "g9_t2_ex2_s6",
                label = "6.",
                beforeBlank = "She is so busy that she ",
                afterBlank = " finds time to read storybooks during weekdays.",
                correctAnswer = "rarely",
                hintTr = "nadiren",
                emoji = "🌘"
            ),
            BlankFillItem(
                id = "g9_t2_ex2_s7",
                label = "7.",
                beforeBlank = "A short nap after school helps me ",
                afterBlank = " my energy for the evening study.",
                correctAnswer = "recharge",
                hintTr = "enerji depolamak",
                emoji = "🔋"
            ),
            BlankFillItem(
                id = "g9_t2_ex2_s8",
                label = "8.",
                beforeBlank = "It takes dedication to ",
                afterBlank = " all the latest scientific developments.",
                correctAnswer = "keep up with",
                hintTr = "ayak uydurmak",
                emoji = "🏃"
            ),
            BlankFillItem(
                id = "g9_t2_ex2_s9",
                label = "9.",
                beforeBlank = "After having lunch, the students will ",
                afterBlank = " their desks and continue the project.",
                correctAnswer = "get back to",
                hintTr = "geri dönmek",
                emoji = "🔙"
            ),
            BlankFillItem(
                id = "g9_t2_ex2_s10",
                label = "10.",
                beforeBlank = "Our team will ",
                afterBlank = " a new science presentation throughout this week.",
                correctAnswer = "work on",
                hintTr = "üzerinde çalışmak",
                emoji = "💻"
            )
        )
    )

    // =========================================================================
    // 9. SINIF 2. TEMA: CHOOSE RIGHT WORD (Inline Choice Items)
    // =========================================================================
    val grade9Theme2InlineChoices = listOf(
        InlineChoiceItem(
            prefix = "You need to ",
            optionA = "focus",
            optionB = "comb hair",
            correctOption = "focus",
            suffix = " on the teacher's explanation so you don't miss important details.",
            emoji = "🎯",
            promptHint = "odaklanmak"
        ),
        InlineChoiceItem(
            prefix = "Students who ",
            optionA = "attend classes",
            optionB = "run errands",
            correctOption = "attend classes",
            suffix = " regularly find exam preparation much easier.",
            emoji = "🏫",
            promptHint = "derslere katılmak"
        ),
        InlineChoiceItem(
            prefix = "Please ",
            optionA = "check",
            optionB = "clean face",
            correctOption = "check",
            suffix = " your answers carefully before handing in your worksheet.",
            emoji = "✅",
            promptHint = "kontrol etmek"
        ),
        InlineChoiceItem(
            prefix = "Our chemistry class will ",
            optionA = "last",
            optionB = "relax",
            correctOption = "last",
            suffix = " for forty-five minutes without interruption.",
            emoji = "⏳",
            promptHint = "sürmek"
        ),
        InlineChoiceItem(
            prefix = "Listen ",
            optionA = "carefully",
            optionB = "slowly",
            correctOption = "carefully",
            suffix = " so you understand all laboratory safety rules.",
            emoji = "🧐",
            promptHint = "dikkatlice"
        ),
        InlineChoiceItem(
            prefix = "Use a bright yellow marker to ",
            optionA = "highlight",
            optionB = "recharge",
            correctOption = "highlight",
            suffix = " key vocabulary terms in your text.",
            emoji = "🖍️",
            promptHint = "vurgulamak"
        ),
        InlineChoiceItem(
            prefix = "Could you please ",
            optionA = "repeat",
            optionB = "leave home",
            correctOption = "repeat",
            suffix = " the pronunciation of that word one more time?",
            emoji = "🔁",
            promptHint = "tekrar etmek"
        ),
        InlineChoiceItem(
            prefix = "During the biology lecture, be sure to ",
            optionA = "take notes",
            optionB = "put clothes on",
            correctOption = "take notes",
            suffix = " in your notebook.",
            emoji = "✍️",
            promptHint = "not almak"
        ),
        InlineChoiceItem(
            prefix = "All students are encouraged to actively ",
            optionA = "participate",
            optionB = "make the bed",
            correctOption = "participate",
            suffix = " in classroom discussions.",
            emoji = "🤝",
            promptHint = "katılmak"
        ),
        InlineChoiceItem(
            prefix = "Completing this challenging mathematics ",
            optionA = "task",
            optionB = "neatly",
            correctOption = "task",
            suffix = " required great teamwork and patience.",
            emoji = "📋",
            promptHint = "görev / iş"
        )
    )

    // =========================================================================
    // 9. SINIF 2. TEMA: DEFINITIONS (All 47 Words)
    // =========================================================================
    val grade9Theme2Definitions: Map<String, String> = mapOf(
        "always" to "at all times; on every occasion",
        "arrive home" to "when a person or vehicle arrives at a home",
        "attend classes" to "to go officially and usually regularly to classes",
        "carefully" to "with a lot of attention to detail",
        "check" to "to look at or give your attention to something to get information",
        "clean face" to "to remove the dirt or dust from face",
        "comb hair" to "to tidy your hair using a comb",
        "do household chores" to "to do regular tasks at home such as cleaning, washing, and ironing",
        "focus" to "to give attention, effort, etc. to one particular subject",
        "every day" to "each day or on all days in a regular, daily pattern",
        "get back to" to "to return to something",
        "get dressed" to "to wear clothes or put on a dress",
        "get out of bed" to "to arise after a period of sleep",
        "go shopping" to "to visit places where goods are sold to look at and buy things",
        "have a break" to "to stop something for a short period in order to rest and have a drink",
        "have a shower" to "to clean oneself in a shower",
        "highlight" to "to emphasise something; to give something more attention",
        "keep up with" to "to learn about or be aware of the news, current events, or lessons",
        "last" to "to continue for a particular period of time",
        "leave home" to "to go out of home",
        "leave school" to "to go out of school",
        "make the bed" to "to neatly arrange the sheets, blankets, and bedspread on the bed",
        "neatly" to "in a way that is tidy and in order; carefully",
        "never" to "not at any time; not on any occasion",
        "occasionally" to "sometimes but not often",
        "often" to "many times",
        "participate" to "to take part in or become involved in an activity",
        "plan" to "to make arrangements for something you want to do in the future",
        "put clothes on" to "to cover part of the body with clothes, shoes, make-up",
        "quickly" to "at a fast speed",
        "read" to "to look at and understand the meaning of written words or symbols",
        "relax" to "to rest especially after work or effort",
        "repeat" to "to say or write something again or more than once",
        "rarely" to "not very often",
        "return home" to "to come back home",
        "run errands" to "to do tasks such as to take a message, to take, or collect something",
        "slowly" to "at a slow speed; not quickly",
        "sometimes" to "occasionally rather than all of the time",
        "task" to "a piece of work that somebody has to do",
        "take clothes off" to "to remove something, especially clothes",
        "take notes" to "to write down notes, as during a lecture or interview",
        "take the bus" to "to travel on a bus",
        "recharge" to "to give new energy to something",
        "wake up" to "to stop sleeping",
        "walk to school" to "to go to school on foot",
        "watch" to "to look at somebody/something for a time",
        "work on" to "to spend time repairing or improving something"
    )

    // =========================================================================
    // 9. SINIF 3. TEMA: PERSONAL LIFE - QUIZ (10 Multiple Choice Questions)
    // =========================================================================
    val grade9Theme3QuizQuestions = listOf(
        Grade8TestQuestion(
            id = "g9_t3_q1",
            unitTitle = "Theme 3: Personal Life",
            questionText = "1. He goes to the gym every day, so he is very _____ with strong shoulders.",
            optionA = "forgetful",
            optionB = "well-built",
            optionC = "careless",
            optionD = "moody",
            correctOption = "B",
            explanation = "Well-built (yapılı / kaslı), düzenli spor yapan ve güçlü vücut yapısına sahip kişileri tanımlar.",
            illustrationEmoji = "🏋️"
        ),
        Grade8TestQuestion(
            id = "g9_t3_q2",
            unitTitle = "Theme 3: Personal Life",
            questionText = "2. Sara has totally _____ hair; it has no curls or waves at all.",
            optionA = "straight",
            optionB = "wavy",
            optionC = "plump",
            optionD = "elderly",
            correctOption = "A",
            explanation = "Straight (düz saç), kıvrımı veya dalgası olmayan saç şeklidir.",
            illustrationEmoji = "➖"
        ),
        Grade8TestQuestion(
            id = "g9_t3_q3",
            unitTitle = "Theme 3: Personal Life",
            questionText = "3. A person who is _____ always tells the truth and never cheats.",
            optionA = "rude",
            optionB = "shy",
            optionC = "honest",
            optionD = "pale",
            correctOption = "C",
            explanation = "Honest (dürüst), her zaman doğruyu söyleyen ve asla hile yapmayan kişidir.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "g9_t3_q4",
            unitTitle = "Theme 3: Personal Life",
            questionText = "4. The firefighter was extremely _____ when entering the burning building.",
            optionA = "blond",
            optionB = "careless",
            optionC = "brave",
            optionD = "tan",
            correctOption = "C",
            explanation = "Brave (cesur), tehlikeli durumlardan korkmayan kişidir.",
            illustrationEmoji = "🦁"
        ),
        Grade8TestQuestion(
            id = "g9_t3_q5",
            unitTitle = "Theme 3: Personal Life",
            questionText = "5. She is very _____; she loves attending parties and easily talks to everyone.",
            optionA = "outgoing",
            optionB = "quiet",
            optionC = "serious",
            optionD = "middle-aged",
            correctOption = "A",
            explanation = "Outgoing (dışa dönük / cana yakın), sosyal ve insanlarla kolay iletişim kurabilen kişidir.",
            illustrationEmoji = "🎉"
        ),
        Grade8TestQuestion(
            id = "g9_t3_q6",
            unitTitle = "Theme 3: Personal Life",
            questionText = "6. He is neither very tall nor short; he is of _____.",
            optionA = "dark",
            optionB = "medium-height",
            optionC = "curly",
            optionD = "gentle",
            correctOption = "B",
            explanation = "Medium-height (orta boylu), ne çok uzun ne de çok kısa olan boyu ifade eder.",
            illustrationEmoji = "📏"
        ),
        Grade8TestQuestion(
            id = "g9_t3_q7",
            unitTitle = "Theme 3: Personal Life",
            questionText = "7. Don't be so _____; check your spelling carefully before submitting the essay.",
            optionA = "clever",
            optionB = "cheerful",
            optionC = "polite",
            optionD = "careless",
            correctOption = "D",
            explanation = "Careless (dikkatsiz / özensiz), dikkatini vermeden hata yapan kişidir.",
            illustrationEmoji = "⚠️"
        ),
        Grade8TestQuestion(
            id = "g9_t3_q8",
            unitTitle = "Theme 3: Personal Life",
            questionText = "8. Grandma is quite _____; she often loses her glasses around the house.",
            optionA = "confident",
            optionB = "forgetful",
            optionC = "attractive",
            optionD = "peaceful",
            correctOption = "B",
            explanation = "Forgetful (unutkan), eşyalarını veya yapacağı işleri sık sık unutan kişidir.",
            illustrationEmoji = "💭"
        ),
        Grade8TestQuestion(
            id = "g9_t3_q9",
            unitTitle = "Theme 3: Personal Life",
            questionText = "9. My uncle is around forty-five years old, so he is _____.",
            optionA = "elderly",
            optionB = "middle-aged",
            optionC = "slim",
            optionD = "pretty",
            correctOption = "B",
            explanation = "Middle-aged (orta yaşlı), genellikle 40-60 yaşları arasındaki bireyler için kullanılır.",
            illustrationEmoji = "🧑‍💼"
        ),
        Grade8TestQuestion(
            id = "g9_t3_q10",
            unitTitle = "Theme 3: Personal Life",
            questionText = "10. Her skin was unusually _____ because she had been ill in bed for a week.",
            optionA = "tan",
            optionB = "handsome",
            optionC = "pale",
            optionD = "fair",
            correctOption = "C",
            explanation = "Pale (solgun / beyaz tenli), hastalık veya güneşsizlik nedeniyle rengi solmuş ten rengini tanımlar.",
            illustrationEmoji = "🥛"
        )
    )

    val grade9Theme3Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Physical Appearance & Personality",
            description = "Fiziksel Görünüş ve Kişilik Özellikleri Testi (10 Soru)",
            questions = grade9Theme3QuizQuestions
        )
    )

    // =========================================================================
    // 9. SINIF 3. TEMA: FILL IN THE BLANKS (2 Exercises x 10 Sentences)
    // =========================================================================

    // Exercise 1: calm – cheerful – confident – dark – gentle – headscarf – look like – polite – rude – smart
    val grade9Theme3Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Personality & Manners",
        wordBank = listOf("calm", "cheerful", "confident", "dark", "gentle", "headscarf", "look like", "polite", "rude", "smart"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t3_ex1_s1",
                label = "1.",
                beforeBlank = "Even during the stressful exam, he stayed completely ",
                afterBlank = " and relaxed.",
                correctAnswer = "calm",
                hintTr = "sakin / huzurlu",
                emoji = "🧘"
            ),
            BlankFillItem(
                id = "g9_t3_ex1_s2",
                label = "2.",
                beforeBlank = "He has very pale skin, but his hair is completely ",
                afterBlank = " and black.",
                correctAnswer = "dark",
                hintTr = "koyu / esmer",
                emoji = "🌑"
            ),
            BlankFillItem(
                id = "g9_t3_ex1_s3",
                label = "3.",
                beforeBlank = "She is wearing a silk ",
                afterBlank = " that covers her hair.",
                correctAnswer = "headscarf",
                hintTr = "başörtüsü",
                emoji = "🧕"
            ),
            BlankFillItem(
                id = "g9_t3_ex1_s4",
                label = "4.",
                beforeBlank = "It is very ",
                afterBlank = " to speak loudly on your phone in the cinema.",
                correctAnswer = "rude",
                hintTr = "kaba / nezaketsiz",
                emoji = "😠"
            ),
            BlankFillItem(
                id = "g9_t3_ex1_s5",
                label = "5.",
                beforeBlank = "Always say \"please\" and \"thank you\" to be ",
                afterBlank = " to others.",
                correctAnswer = "polite",
                hintTr = "kibar / saygılı",
                emoji = "🙇"
            ),
            BlankFillItem(
                id = "g9_t3_ex1_s6",
                label = "6.",
                beforeBlank = "Mary is always smiling and in a ",
                afterBlank = " mood in the morning.",
                correctAnswer = "cheerful",
                hintTr = "neşeli",
                emoji = "😄"
            ),
            BlankFillItem(
                id = "g9_t3_ex1_s7",
                label = "7.",
                beforeBlank = "He is so ",
                afterBlank = " about his skills that he never doubts his success.",
                correctAnswer = "confident",
                hintTr = "özgüvenli",
                emoji = "💪"
            ),
            BlankFillItem(
                id = "g9_t3_ex1_s8",
                label = "8.",
                beforeBlank = "Be very ",
                afterBlank = " when you hold the tiny kitten.",
                correctAnswer = "gentle",
                hintTr = "nazik / yumuşak huylu",
                emoji = "🕊️"
            ),
            BlankFillItem(
                id = "g9_t3_ex1_s9",
                label = "9.",
                beforeBlank = "Who do you ",
                afterBlank = " in your family, your mother or your father?",
                correctAnswer = "look like",
                hintTr = "benzemek",
                emoji = "👥"
            ),
            BlankFillItem(
                id = "g9_t3_ex1_s10",
                label = "10.",
                beforeBlank = "She is not only ",
                afterBlank = " and intelligent, but also dresses very well for work.",
                correctAnswer = "smart",
                hintTr = "zeki / şık",
                emoji = "👔"
            )
        )
    )

    // Exercise 2: attractive – clever – curly – generous – handsome – moody – plump – quiet – seem – wavy
    val grade9Theme3Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Appearance & Character",
        wordBank = listOf("attractive", "clever", "curly", "generous", "handsome", "moody", "plump", "quiet", "seem", "wavy"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t3_ex2_s1",
                label = "1.",
                beforeBlank = "The little baby has adorable, chubby and ",
                afterBlank = " cheeks.",
                correctAnswer = "plump",
                hintTr = "tombul",
                emoji = "👶"
            ),
            BlankFillItem(
                id = "g9_t3_ex2_s2",
                label = "2.",
                beforeBlank = "He doesn't have straight hair; it has soft, gentle curls, so it is ",
                afterBlank = ".",
                correctAnswer = "wavy",
                hintTr = "dalgalı",
                emoji = "🌊"
            ),
            BlankFillItem(
                id = "g9_t3_ex2_s3",
                label = "3.",
                beforeBlank = "He gave a large amount of pocket money to his little brother; he is so ",
                afterBlank = ".",
                correctAnswer = "generous",
                hintTr = "cömert",
                emoji = "🎁"
            ),
            BlankFillItem(
                id = "g9_t3_ex2_s4",
                label = "4.",
                beforeBlank = "The actor was so ",
                afterBlank = " in his black suit that everyone turned to look at him.",
                correctAnswer = "handsome",
                hintTr = "yakışıklı",
                emoji = "🤵"
            ),
            BlankFillItem(
                id = "g9_t3_ex2_s5",
                label = "5.",
                beforeBlank = "She has wild, tight ",
                afterBlank = " hair that bounces when she walks.",
                correctAnswer = "curly",
                hintTr = "kıvırcık",
                emoji = "🦱"
            ),
            BlankFillItem(
                id = "g9_t3_ex2_s6",
                label = "6.",
                beforeBlank = "He is a very ",
                afterBlank = " boy who rarely talks during lessons.",
                correctAnswer = "quiet",
                hintTr = "sessiz / sakin",
                emoji = "🤫"
            ),
            BlankFillItem(
                id = "g9_t3_ex2_s7",
                label = "7.",
                beforeBlank = "You shouldn't judge him immediately; he may ",
                afterBlank = " serious, but he is actually very kind.",
                correctAnswer = "seem",
                hintTr = "görünmek",
                emoji = "👀"
            ),
            BlankFillItem(
                id = "g9_t3_ex2_s8",
                label = "8.",
                beforeBlank = "Her behavior is quite ",
                afterBlank = "; she is laughing one moment and angry the next.",
                correctAnswer = "moody",
                hintTr = "dengesiz / huysuz",
                emoji = "🌩️"
            ),
            BlankFillItem(
                id = "g9_t3_ex2_s9",
                label = "9.",
                beforeBlank = "That ",
                afterBlank = " student solved the complex math puzzle in just two minutes.",
                correctAnswer = "clever",
                hintTr = "zeki / akıllı",
                emoji = "🧠"
            ),
            BlankFillItem(
                id = "g9_t3_ex2_s10",
                label = "10.",
                beforeBlank = "The new boutique has an ",
                afterBlank = " storefront with bright lights and lovely flowers.",
                correctAnswer = "attractive",
                hintTr = "çekici / alımlı",
                emoji = "✨"
            )
        )
    )

    // =========================================================================
    // 9. SINIF 3. TEMA: CHOOSE RIGHT WORD (Inline Choice Items)
    // =========================================================================
    val grade9Theme3InlineChoices = listOf(
        InlineChoiceItem(
            prefix = "He works out four days a week, so he is very ",
            optionA = "well-built",
            optionB = "careless",
            correctOption = "well-built",
            suffix = " with broad shoulders.",
            emoji = "🏋️",
            promptHint = "yapılı / kaslı"
        ),
        InlineChoiceItem(
            prefix = "Her hair has no waves or ringlets; it is completely ",
            optionA = "straight",
            optionB = "curly",
            correctOption = "straight",
            suffix = " and sleek.",
            emoji = "➖",
            promptHint = "düz"
        ),
        InlineChoiceItem(
            prefix = "You can always rely on him because he is completely ",
            optionA = "honest",
            optionB = "rude",
            correctOption = "honest",
            suffix = " and tells the truth.",
            emoji = "🤝",
            promptHint = "dürüst"
        ),
        InlineChoiceItem(
            prefix = "The ",
            optionA = "brave",
            optionB = "shy",
            correctOption = "brave",
            suffix = " firefighter rushed into the flames to save the child.",
            emoji = "🦁",
            promptHint = "cesur"
        ),
        InlineChoiceItem(
            prefix = "As an ",
            optionA = "outgoing",
            optionB = "quiet",
            correctOption = "outgoing",
            suffix = " person, she makes friends easily at every school event.",
            emoji = "🎉",
            promptHint = "sosyal / dışa dönük"
        ),
        InlineChoiceItem(
            prefix = "He is neither very tall nor short; he is of ",
            optionA = "medium-height",
            optionB = "dark",
            correctOption = "medium-height",
            suffix = " like his father.",
            emoji = "📏",
            promptHint = "orta boylu"
        ),
        InlineChoiceItem(
            prefix = "Don't make ",
            optionA = "careless",
            optionB = "clever",
            correctOption = "careless",
            suffix = " mistakes by rushing through your homework.",
            emoji = "⚠️",
            promptHint = "dikkatsiz"
        ),
        InlineChoiceItem(
            prefix = "Grandpa is getting a bit ",
            optionA = "forgetful",
            optionB = "confident",
            correctOption = "forgetful",
            suffix = " and often misplaces his reading glasses.",
            emoji = "💭",
            promptHint = "unutkan"
        ),
        InlineChoiceItem(
            prefix = "My aunt turned forty-eight this year, so she is ",
            optionA = "middle-aged",
            optionB = "elderly",
            correctOption = "middle-aged",
            suffix = " and full of energy.",
            emoji = "🧑‍💼",
            promptHint = "orta yaşlı"
        ),
        InlineChoiceItem(
            prefix = "After spending two weeks in the sun, she had a glowing ",
            optionA = "tan",
            optionB = "pale",
            correctOption = "tan",
            suffix = " complexion.",
            emoji = "🏖️",
            promptHint = "bronz tenli"
        )
    )

    // =========================================================================
    // 9. SINIF 3. TEMA: DEFINITIONS (All 42 Words)
    // =========================================================================
    val grade9Theme3Definitions: Map<String, String> = mapOf(
        "attractive" to "beautiful or pleasant to look at",
        "blond" to "(of hair) pale gold in colour",
        "blonde" to "(of hair) pale gold in colour",
        "brave" to "not afraid of dangerous or difficult situations",
        "calm" to "relaxed and not worried or frightened",
        "careless" to "not giving enough attention to what you are doing",
        "cheerful" to "full of good spirits; happy",
        "clever" to "able to learn and understand things easily",
        "confident" to "certain about your ability to do things well",
        "curly" to "having a lot of curls or curves rather than being straight",
        "dark" to "having black or brown hair, eyes, or skin",
        "elderly" to "polite word for old; aged",
        "fair" to "having pale skin or light-coloured hair",
        "forgetful" to "often forgetting things",
        "generous" to "willing to give money, help, kindness, etc., especially more than usual",
        "gentle" to "calm, kind, or soft; not violent or severe",
        "good-looking" to "physically attractive; handsome or beautiful",
        "handsome" to "physically attractive in a pleasing, often masculine way",
        "headscarf" to "a square piece of cloth worn by women on the head and tied around the neck",
        "honest" to "telling the truth; not cheating or stealing",
        "kind" to "generous, helpful, and caring about other people",
        "look like" to "to have a similar physical appearance to someone or something",
        "medium-height" to "neither very tall nor very short; average height",
        "middle-aged" to "in the middle period of life, usually between 40 and 60",
        "moody" to "often changing mood suddenly and becoming angry or unhappy",
        "outgoing" to "friendly and energetic and finding it easy and enjoyable to be with others",
        "pale" to "having skin that is lighter than usual, due to illness or lack of sun",
        "peaceful" to "quiet and calm; not involving war or violence",
        "plump" to "having a pleasantly soft, rounded body shape; chubby",
        "polite" to "behaving in a way that is socially correct and shows respect for others",
        "pretty" to "pleasant to look at; attractive in a delicate way",
        "quiet" to "making very little noise; not talking much",
        "rude" to "not polite; having or showing a lack of respect for others",
        "seem" to "to give the effect of being; appear to be",
        "serious" to "thinking carefully about things and not laughing a lot",
        "shy" to "nervous and uncomfortable with other people",
        "slim" to "attractively thin; slender",
        "smart" to "intelligent or having a clean, tidy, and fashionable appearance",
        "sound" to "to give a particular impression when heard",
        "straight" to "continuing in one direction without curving or bending",
        "tan" to "brown skin colour caused by being in the sun",
        "wavy" to "having gentle curves and not completely straight or curly",
        "well-built" to "having a strong, attractive, and muscular body"
    )

    // =========================================================================
    // 9. SINIF 4. TEMA: FAMILY LIFE - QUIZ (10 Multiple Choice Questions)
    // =========================================================================
    val grade9Theme4QuizQuestions = listOf(
        Grade8TestQuestion(
            id = "g9_t4_q1",
            unitTitle = "Theme 4: Family Life",
            questionText = "1. A _____ works in court to defend clients and give legal advice.",
            optionA = "journalist",
            optionB = "lawyer",
            optionC = "scientist",
            optionD = "bank clerk",
            correctOption = "B",
            explanation = "Lawyer (avukat), mahkemede müvekkillerini savunan ve hukuki danışmanlık veren kişidir.",
            illustrationEmoji = "👨‍⚖️"
        ),
        Grade8TestQuestion(
            id = "g9_t4_q2",
            unitTitle = "Theme 4: Family Life",
            questionText = "2. She went to the local _____ to buy the medicine prescribed by her doctor.",
            optionA = "architecture firm",
            optionB = "accounting firm",
            optionC = "pharmacy",
            optionD = "law firm",
            correctOption = "C",
            explanation = "Pharmacy (eczane), doktorun reçete ettiği ilaçların satıldığı dükkandır.",
            illustrationEmoji = "🏪"
        ),
        Grade8TestQuestion(
            id = "g9_t4_q3",
            unitTitle = "Theme 4: Family Life",
            questionText = "3. My uncle is a talented _____; he designs modern houses and office buildings.",
            optionA = "architect",
            optionB = "virtual assistant",
            optionC = "nephew",
            optionD = "security guard",
            correctOption = "A",
            explanation = "Architect (mimar), evlerin ve binaların tasarım ve planlarını çizen kişidir.",
            illustrationEmoji = "📐"
        ),
        Grade8TestQuestion(
            id = "g9_t4_q4",
            unitTitle = "Theme 4: Family Life",
            questionText = "4. The experienced _____ helped the young couple solve their emotional problems.",
            optionA = "digital marketer",
            optionB = "computer programmer",
            optionC = "psychologist",
            optionD = "content creator",
            correctOption = "C",
            explanation = "Psychologist (psikolog), insan zihnini, duygularını ve davranışlarını inceleyip destek olan uzmandır.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "g9_t4_q5",
            unitTitle = "Theme 4: Family Life",
            questionText = "5. Our company hired an _____ to check and calculate all our financial records.",
            optionA = "accountant",
            optionB = "cousin",
            optionC = "stepson",
            optionD = "niece",
            correctOption = "A",
            explanation = "Accountant (muhasebeci), bir şirketin finansal kayıtlarını ve hesaplarını tutan kişidir.",
            illustrationEmoji = "💼"
        ),
        Grade8TestQuestion(
            id = "g9_t4_q6",
            unitTitle = "Theme 4: Family Life",
            questionText = "6. The _____ asked everyone to show their visitor badges before entering the building.",
            optionA = "photographer",
            optionB = "security guard",
            optionC = "pharmacist",
            optionD = "businessperson",
            correctOption = "B",
            explanation = "Security guard (güvenlik görevlisi), bir binayı veya alanı korumakla görevli kişidir.",
            illustrationEmoji = "🛡️"
        ),
        Grade8TestQuestion(
            id = "g9_t4_q7",
            unitTitle = "Theme 4: Family Life",
            questionText = "7. A _____ conducts complex experiments in a laboratory to discover new facts.",
            optionA = "scientist",
            optionB = "bank clerk",
            optionC = "stepdaughter",
            optionD = "virtual assistant",
            correctOption = "A",
            explanation = "Scientist (bilim insanı), laboratuvar ortamında deneyler yaparak bilimsel keşiflerde bulunan kişidir.",
            illustrationEmoji = "🔬"
        ),
        Grade8TestQuestion(
            id = "g9_t4_q8",
            unitTitle = "Theme 4: Family Life",
            questionText = "8. The news channel sent a _____ to report on the festival directly from the city square.",
            optionA = "relative",
            optionB = "journalist",
            optionC = "stepfather",
            optionD = "stepmother",
            correctOption = "B",
            explanation = "Journalist (gazeteci / muhabir), haber toplayıp gazete, TV veya internet için haber yapan kişidir.",
            illustrationEmoji = "📰"
        ),
        Grade8TestQuestion(
            id = "g9_t4_q9",
            unitTitle = "Theme 4: Family Life",
            questionText = "9. He is an expert _____ who writes software code for a large technology firm.",
            optionA = "computer programmer",
            optionB = "photographer",
            optionC = "cousin",
            optionD = "lawyer",
            correctOption = "A",
            explanation = "Computer programmer (bilgisayar programcısı), bilgisayar yazılımları ve kodları yazan kişidir.",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "g9_t4_q10",
            unitTitle = "Theme 4: Family Life",
            questionText = "10. My sister works as a _____ and handles emails and schedules online from home.",
            optionA = "scientist",
            optionB = "virtual assistant",
            optionC = "security guard",
            optionD = "bank clerk",
            correctOption = "B",
            explanation = "Virtual assistant (sanal asistan), uzaktan çevrim içi olarak randevu ve e-posta yönetimi gibi işleri yürüten kişidir.",
            illustrationEmoji = "🎧"
        )
    )

    val grade9Theme4Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Family Life & Occupations",
            description = "Meslekler, Aile Bireyleri ve İş Ortamları Testi (10 Soru)",
            questions = grade9Theme4QuizQuestions
        )
    )

    // =========================================================================
    // 9. SINIF 4. TEMA: FILL IN THE BLANKS (2 Exercises x 10 Sentences)
    // =========================================================================

    // Exercise 1: cousin – defend – design – nephew – news agency – niece – photography studio – promote – publish – shoot
    val grade9Theme4Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Professions & Actions",
        wordBank = listOf("cousin", "defend", "design", "nephew", "news agency", "niece", "photography studio", "promote", "publish", "shoot"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t4_ex1_s1",
                label = "1.",
                beforeBlank = "Lawyers have to go to the courtroom to ",
                afterBlank = " their clients against false accusations.",
                correctAnswer = "defend",
                hintTr = "savunmak",
                emoji = "⚖️"
            ),
            BlankFillItem(
                id = "g9_t4_ex1_s2",
                label = "2.",
                beforeBlank = "The company started a large online campaign to ",
                afterBlank = " its new educational mobile app.",
                correctAnswer = "promote",
                hintTr = "tanıtımını yapmak",
                emoji = "📣"
            ),
            BlankFillItem(
                id = "g9_t4_ex1_s3",
                label = "3.",
                beforeBlank = "We booked a session at the local ",
                afterBlank = " to take professional family portraits.",
                correctAnswer = "photography studio",
                hintTr = "fotoğraf stüdyosu",
                emoji = "🎞️"
            ),
            BlankFillItem(
                id = "g9_t4_ex1_s4",
                label = "4.",
                beforeBlank = "The cameraman will ",
                afterBlank = " a short video interview in the park tomorrow morning.",
                correctAnswer = "shoot",
                hintTr = "çekim yapmak",
                emoji = "🎥"
            ),
            BlankFillItem(
                id = "g9_t4_ex1_s5",
                label = "5.",
                beforeBlank = "The publisher announced that they will ",
                afterBlank = " the author's new storybook next month.",
                correctAnswer = "publish",
                hintTr = "yayımlamak",
                emoji = "📚"
            ),
            BlankFillItem(
                id = "g9_t4_ex1_s6",
                label = "6.",
                beforeBlank = "A global ",
                afterBlank = " gathers facts and distributes news reports to TV channels around the world.",
                correctAnswer = "news agency",
                hintTr = "haber ajansı",
                emoji = "📡"
            ),
            BlankFillItem(
                id = "g9_t4_ex1_s7",
                label = "7.",
                beforeBlank = "My aunt’s son is my ",
                afterBlank = ", and we often play computer games together after school.",
                correctAnswer = "cousin",
                hintTr = "kuzen",
                emoji = "🧑‍🤝‍🧑"
            ),
            BlankFillItem(
                id = "g9_t4_ex1_s8",
                label = "8.",
                beforeBlank = "My brother has a little son, so he is my favorite ",
                afterBlank = ".",
                correctAnswer = "nephew",
                hintTr = "erkek yeğen",
                emoji = "👦"
            ),
            BlankFillItem(
                id = "g9_t4_ex1_s9",
                label = "9.",
                beforeBlank = "My sister just had a baby girl, which makes me an uncle to a lovely ",
                afterBlank = ".",
                correctAnswer = "niece",
                hintTr = "kız yeğen",
                emoji = "👧"
            ),
            BlankFillItem(
                id = "g9_t4_ex1_s10",
                label = "10.",
                beforeBlank = "Architects use advanced computer programs to ",
                afterBlank = " safe and stylish buildings.",
                correctAnswer = "design",
                hintTr = "tasarlamak",
                emoji = "✏️"
            )
        )
    )

    // Exercise 2: accounting firm – advise – check – clinic – develop – digital marketer – manage – organise – relative – research
    val grade9Theme4Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Workplace & Responsibilities",
        wordBank = listOf("accounting firm", "advise", "check", "clinic", "develop", "digital marketer", "manage", "organise", "relative", "research"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t4_ex2_s1",
                label = "1.",
                beforeBlank = "Doctors and nurses provide medical care and advice to sick patients at the ",
                afterBlank = ".",
                correctAnswer = "clinic",
                hintTr = "klinik",
                emoji = "🏥"
            ),
            BlankFillItem(
                id = "g9_t4_ex2_s2",
                label = "2.",
                beforeBlank = "Before leaving the office, you should ",
                afterBlank = " whether all the doors and windows are closed.",
                correctAnswer = "check",
                hintTr = "kontrol etmek",
                emoji = "✅"
            ),
            BlankFillItem(
                id = "g9_t4_ex2_s3",
                label = "3.",
                beforeBlank = "A skilled ",
                afterBlank = " uses social media tools and search engines to help businesses sell products.",
                correctAnswer = "digital marketer",
                hintTr = "dijital pazarlamacı",
                emoji = "📱"
            ),
            BlankFillItem(
                id = "g9_t4_ex2_s4",
                label = "4.",
                beforeBlank = "It is the director's responsibility to ",
                afterBlank = " daily business activities and guide the team.",
                correctAnswer = "manage",
                hintTr = "yönetmek",
                emoji = "📋"
            ),
            BlankFillItem(
                id = "g9_t4_ex2_s5",
                label = "5.",
                beforeBlank = "Every year on the holiday, we travel to our hometown to visit every close ",
                afterBlank = " and grandparent.",
                correctAnswer = "relative",
                hintTr = "akraba",
                emoji = "👨‍👩‍👧‍👦"
            ),
            BlankFillItem(
                id = "g9_t4_ex2_s6",
                label = "6.",
                beforeBlank = "The laboratory team will conduct deep ",
                afterBlank = " to discover a cure for the illness.",
                correctAnswer = "research",
                hintTr = "araştırma",
                emoji = "🔬"
            ),
            BlankFillItem(
                id = "g9_t4_ex2_s7",
                label = "7.",
                beforeBlank = "The tech team is trying to ",
                afterBlank = " a brand new software tool to help students learn faster.",
                correctAnswer = "develop",
                hintTr = "geliştirmek",
                emoji = "🚀"
            ),
            BlankFillItem(
                id = "g9_t4_ex2_s8",
                label = "8.",
                beforeBlank = "She hired an ",
                afterBlank = " to keep accurate records of all company taxes and spending.",
                correctAnswer = "accounting firm",
                hintTr = "muhasebe firması",
                emoji = "🏢"
            ),
            BlankFillItem(
                id = "g9_t4_ex2_s9",
                label = "9.",
                beforeBlank = "Can you help me ",
                afterBlank = " the files neatly into folders so we can find them quickly?",
                correctAnswer = "organise",
                hintTr = "organize etmek",
                emoji = "🗂️"
            ),
            BlankFillItem(
                id = "g9_t4_ex2_s10",
                label = "10.",
                beforeBlank = "Experienced mentors can ",
                afterBlank = " young entrepreneurs on how to manage their budget properly.",
                correctAnswer = "advise",
                hintTr = "tavsiye vermek",
                emoji = "💡"
            )
        )
    )

    // =========================================================================
    // 9. SINIF 4. TEMA: CHOOSE RIGHT WORD (Inline Choice Items)
    // =========================================================================
    val grade9Theme4InlineChoices = listOf(
        InlineChoiceItem(
            prefix = "The experienced ",
            optionA = "lawyer",
            optionB = "accountant",
            correctOption = "lawyer",
            suffix = " defended his client successfully in the high court.",
            emoji = "👨‍⚖️",
            promptHint = "avukat"
        ),
        InlineChoiceItem(
            prefix = "We stopped by the local ",
            optionA = "pharmacy",
            optionB = "clinic",
            correctOption = "pharmacy",
            suffix = " to purchase vitamins and allergy medicine.",
            emoji = "🏪",
            promptHint = "eczane"
        ),
        InlineChoiceItem(
            prefix = "A skilled ",
            optionA = "architect",
            optionB = "scientist",
            correctOption = "architect",
            suffix = " designed our community center with sustainable wood.",
            emoji = "📐",
            promptHint = "mimar"
        ),
        InlineChoiceItem(
            prefix = "Talking with the compassionate ",
            optionA = "psychologist",
            optionB = "photographer",
            correctOption = "psychologist",
            suffix = " helped students overcome academic burnout.",
            emoji = "🧠",
            promptHint = "psikolog"
        ),
        InlineChoiceItem(
            prefix = "Our company hired a certified ",
            optionA = "accountant",
            optionB = "journalist",
            correctOption = "accountant",
            suffix = " to prepare the annual financial audit.",
            emoji = "💼",
            promptHint = "muhasebeci"
        ),
        InlineChoiceItem(
            prefix = "The ",
            optionA = "security guard",
            optionB = "digital marketer",
            correctOption = "security guard",
            suffix = " monitored the security cameras throughout the shopping centre.",
            emoji = "🛡️",
            promptHint = "güvenlik görevlisi"
        ),
        InlineChoiceItem(
            prefix = "The senior ",
            optionA = "scientist",
            optionB = "bank clerk",
            correctOption = "scientist",
            suffix = " performed genetic tests inside the science lab.",
            emoji = "🔬",
            promptHint = "bilim insanı"
        ),
        InlineChoiceItem(
            prefix = "An investigative ",
            optionA = "journalist",
            optionB = "virtual assistant",
            correctOption = "journalist",
            suffix = " wrote an in-depth article about renewable energy.",
            emoji = "📰",
            promptHint = "gazeteci"
        ),
        InlineChoiceItem(
            prefix = "The talented ",
            optionA = "computer programmer",
            optionB = "relative",
            correctOption = "computer programmer",
            suffix = " developed a fast database system for the IT company.",
            emoji = "💻",
            promptHint = "bilgisayar programcısı"
        ),
        InlineChoiceItem(
            prefix = "She works remotely as a ",
            optionA = "virtual assistant",
            optionB = "pharmacist",
            correctOption = "virtual assistant",
            suffix = " organizing executive schedules and booking flights.",
            emoji = "🎧",
            promptHint = "sanal asistan"
        )
    )

    // =========================================================================
    // 9. SINIF 4. TEMA: DEFINITIONS (All 50 Words)
    // =========================================================================
    val grade9Theme4Definitions: Map<String, String> = mapOf(
        "accountant" to "a person whose job involves keeping financial records for a business",
        "accounting firm" to "a company that helps clients with their financial records and taxes",
        "advise" to "to tell someone what to do based on knowledge or experience",
        "architect" to "a person who designs buildings and advises in their construction",
        "architecture firm" to "a business where people design homes, offices, and other buildings",
        "bank" to "a place where people keep, borrow, or save money",
        "bank clerk" to "an employee of a bank who receives and pays out money",
        "business office" to "a room or building where people do office work for a business",
        "businessperson" to "someone who works in business or owns a business",
        "business person" to "someone who works in business or owns a business",
        "check" to "to examine something to see if it is correct, safe or acceptable",
        "clinic" to "a place where people go for medical treatment or advice",
        "computer programmer" to "someone who writes programmes for computers to do tasks",
        "content creator" to "a person who creates digital content for websites or social media",
        "counsel" to "to listen to someone and give professional advice",
        "cousin" to "a child of a person’s aunt or uncle",
        "defend" to "to try to prove in court that someone is not guilty",
        "design" to "to make or draw plans for something, such as clothes or buildings",
        "develop" to "to invent or create something new, like a product or service",
        "digital marketer" to "someone who uses the Internet to sell products or services",
        "it company" to "a company that creates computer systems and programmes",
        "journalist" to "a person who writes for newspapers, magazines, or news websites",
        "law firm" to "a company where lawyers work and help people with legal problems",
        "lawyer" to "a person who gives legal advice and defends clients in court",
        "manage" to "to organise and control a business or employees",
        "nephew" to "the son of a person’s sister or brother",
        "news agency" to "an organisation that collects news and shares it with media",
        "niece" to "the daughter of a person’s sister or brother",
        "organise" to "to arrange things in a clear and tidy way",
        "pharmacist" to "a person whose job is to prepare and sell medicines",
        "pharmacy" to "a shop that sells medicines",
        "photographer" to "a person who takes photographs, either as a job or hobby",
        "photography studio" to "a place with equipment for taking professional photos",
        "promote" to "to help sell or advertise a product, service, etc.",
        "psychologist" to "someone who studies the human mind, feelings, and behaviour",
        "publish" to "to print or put something online for others to read",
        "relative" to "a member of a person’s family",
        "report" to "to share facts about an event in newspapers, TV, or online",
        "research" to "to study something carefully and try to discover new facts about it",
        "science lab" to "a room or place used for science experiments and studies",
        "scientist" to "an expert in natural sciences like physics, chemistry, or biology",
        "security guard" to "a person whose job is to protect a place, such as a store or museum",
        "serve" to "to help a customer or sell them something in a shop",
        "shoot" to "to use a camera to record a video or take a photograph",
        "shopping centre" to "a group of shops or stores in one area",
        "social media platform" to "a website or app for sharing photos, videos, and messages",
        "stepdaughter" to "a husband’s or wife’s daughter from an earlier relationship",
        "stepfather" to "the husband of a mother who is not the child’s biological father",
        "stepmother" to "the wife of a father who is not the child’s biological mother",
        "stepson" to "the son of a person’s husband or wife from an earlier relationship",
        "virtual assistant" to "a person who works online to help a person or a company"
    )

    // =========================================================================
    // 9. SINIF 5. TEMA: QUIZZES & TESTS (20 Questions - 2 Tests)
    // =========================================================================
    val grade9Theme5QuizQuestions: List<Grade8TestQuestion> = listOf(
        // Set 1 (Exercise 3: 10 questions)
        Grade8TestQuestion(
            id = "g9_t5_q1",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "1. Before having lunch, can you please _____ by putting down the plates and forks?",
            optionA = "iron",
            optionB = "prepare the table",
            optionC = "brush",
            optionD = "tidy up",
            correctOption = "B",
            explanation = "Prepare the table (masayı hazırlamak), yemekten önce tabak, çatal ve bardakları masaya yerleştirmektir.",
            illustrationEmoji = "🍽️"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q2",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "2. I must _____ my shirt because it is full of wrinkles.",
            optionA = "iron",
            optionB = "wash the dishes",
            optionC = "relax",
            optionD = "hoover",
            correctOption = "A",
            explanation = "Iron (ütülemek), kırışık giysileri ütü kullanarak düzleştirmektir.",
            illustrationEmoji = "👔"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q3",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "3. We keep all our extra towels and washing powder in the small _____.",
            optionA = "dining room",
            optionB = "garage",
            optionC = "utility room",
            optionD = "terrace",
            correctOption = "C",
            explanation = "Utility room (çamaşır ve kiler odası), temizlik malzemeleri, deterjanlar ve çamaşır makinelerinin bulunduğu odadır.",
            illustrationEmoji = "🧺"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q4",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "4. After working hard all day, I just want to sit on the sofa and _____.",
            optionA = "brush",
            optionB = "relax",
            optionC = "prepare the table",
            optionD = "wash/do the laundry",
            correctOption = "B",
            explanation = "Relax (dinlenmek / rahatlamak), yorucu bir günün ardından sakinleşip dinlenmektir.",
            illustrationEmoji = "🛋️"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q5",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "5. She hung her winter jackets and coats neatly in the wooden _____.",
            optionA = "wardrobe",
            optionB = "basin",
            optionC = "cooker",
            optionD = "bathtub",
            correctOption = "A",
            explanation = "Wardrobe (gardırop / elbise dolabı), giysileri ve ceketleri asmak için kullanılan büyük dolaptır.",
            illustrationEmoji = "👗"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q6",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "6. We filled the _____ with warm water and bubbles to enjoy a relaxing bath.",
            optionA = "dishwasher",
            optionB = "bathtub",
            optionC = "cupboard",
            optionD = "coffee table",
            correctOption = "B",
            explanation = "Bathtub (küvet), banyo yapmak için suyla doldurulan büyük kaptır.",
            illustrationEmoji = "🛁"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q7",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "7. If you do not want to use the machine, you have to _____ by hand in the sink.",
            optionA = "wash the dishes",
            optionB = "iron",
            optionC = "relax",
            optionD = "brush",
            correctOption = "A",
            explanation = "Wash the dishes (bulaşıkları yıkamak), tabakları ve tencereleri su ve sabunla temizlemektir.",
            illustrationEmoji = "🍽️"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q8",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "8. Your room is a mess! Please _____ your toys and books right now.",
            optionA = "prepare the table",
            optionB = "tidy up",
            optionC = "wash the dishes",
            optionD = "iron",
            correctOption = "B",
            explanation = "Tidy up (toparlamak / düzenlemek), dağınık olan eşyaları yerli yerine koyarak odayı derli toplu hale getirmektir.",
            illustrationEmoji = "🧹"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q9",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "9. The guests put their tea mugs on the small _____ in front of the sofa.",
            optionA = "coffee table",
            optionB = "bathtub",
            optionC = "basin",
            optionD = "corridor",
            correctOption = "A",
            explanation = "Coffee table (orta sehpası), kanepenin önünde duran ve üzerine içecek, dergi vb. konulan küçük masadır.",
            illustrationEmoji = "☕"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q10",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "10. Don't forget to _____ your hair neatly before going to school.",
            optionA = "relax",
            optionB = "tidy up",
            optionC = "brush",
            optionD = "iron",
            correctOption = "C",
            explanation = "Brush (fırçalamak / taramak), saçı tarak veya fırça yardımıyla düzeltmektir.",
            illustrationEmoji = "🪥"
        ),
        // Set 2 (Exercise 4: 10 questions)
        Grade8TestQuestion(
            id = "g9_t5_q11",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "11. A _____ house is joined to another house on only one side by a shared wall.",
            optionA = "detached",
            optionB = "semi-detached",
            optionC = "bungalow",
            optionD = "cottage",
            correctOption = "B",
            explanation = "Semi-detached house (ikiz ev), sadece bir duvarı komşu evle bitişik olan ev türüdür.",
            illustrationEmoji = "🏘️"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q12",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "12. My bedroom is _____, so I have to walk up the stairs to go to sleep.",
            optionA = "downstairs",
            optionB = "upstairs",
            optionC = "hall",
            optionD = "corridor",
            correctOption = "B",
            explanation = "Upstairs (üst kat / yukarısı), binanın üst katını ifade eder.",
            illustrationEmoji = "⬆️"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q13",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "13. The kitchen and living room are _____, on the ground floor of the house.",
            optionA = "upstairs",
            optionB = "downstairs",
            optionC = "penthouse",
            optionD = "terrace",
            correctOption = "B",
            explanation = "Downstairs (alt kat / zemin kat), binanın alt katında yer alan kısımları tanımlar.",
            illustrationEmoji = "⬇️"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q14",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "14. We keep our drinking glasses, cups, and bowls inside the kitchen _____.",
            optionA = "cupboards",
            optionB = "pillows",
            optionC = "carpets",
            optionD = "cushions",
            correctOption = "A",
            explanation = "Cupboard (mutfak dolabı / erzak dolabı), bardak, tabak ve mutfak eşyalarının saklandığı dolaptır.",
            illustrationEmoji = "🗄️"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q15",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "15. The long, narrow _____ connects the front entrance to the bedrooms.",
            optionA = "basin",
            optionB = "corridor",
            optionC = "cooker",
            optionD = "bathtub",
            correctOption = "B",
            explanation = "Corridor (koridor), bir binadaki odaları birbirine bağlayan uzun ve dar geçittir.",
            illustrationEmoji = "🚪"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q16",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "16. We turn on the gas _____ when we want to boil water or cook soup.",
            optionA = "cooker",
            optionB = "dishwasher",
            optionC = "freezer",
            optionD = "wardrobe",
            correctOption = "A",
            explanation = "Cooker (ocak), yemek pişirmek veya su kaynatmak için kullanılan mutfak aletidir.",
            illustrationEmoji = "🍳"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q17",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "17. The colours and modern decorations in this house look completely _____.",
            optionA = "harmonious",
            optionB = "forgetful",
            optionC = "dark",
            optionD = "rude",
            correctOption = "A",
            explanation = "Harmonious (uyumlu / ahenkli), renklerin ve dekorasyonun birbiriyle göze hoş gelen bir uyum içinde olmasıdır.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q18",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "18. She went to the bathroom to take a quick morning _____ under the hot running water.",
            optionA = "shower",
            optionB = "oven",
            optionC = "rug",
            optionD = "terrace",
            correctOption = "A",
            explanation = "Shower (duş), akan suyun altında hızlıca yıkanmaktır.",
            illustrationEmoji = "🚿"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q19",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "19. We spent our summer holiday renting a large luxury _____ with a private swimming pool.",
            optionA = "villa",
            optionB = "utility room",
            optionC = "flat",
            optionD = "corridor",
            correctOption = "A",
            explanation = "Villa, geniş bahçesi ve genellikle özel havuzu olan müstakil lüks evdir.",
            illustrationEmoji = "🏰"
        ),
        Grade8TestQuestion(
            id = "g9_t5_q20",
            unitTitle = "Theme 5: Life in the House & Neighbourhood",
            questionText = "20. Every Sunday morning, we gather all our dirty clothes to _____.",
            optionA = "wash/do the laundry",
            optionB = "brush",
            optionC = "tidy up",
            optionD = "prepare the table",
            correctOption = "A",
            explanation = "Wash/do the laundry (çamaşır yıkamak), kirli kıyafetleri ve çarşafları deterjan ve suyla temizlemektir.",
            illustrationEmoji = "🧺"
        )
    )

    val grade9Theme5Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: House & Daily Life",
            description = "Ev ve Günlük Yaşam Testi (10 Soru)",
            questions = grade9Theme5QuizQuestions.take(10)
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Living Spaces & House Types",
            description = "Mekanlar ve Ev Tipleri Testi (10 Soru)",
            questions = grade9Theme5QuizQuestions.drop(10)
        )
    )

    // =========================================================================
    // 9. SINIF 5. TEMA: FILL IN THE BLANKS (2 Exercises x 10 Sentences)
    // =========================================================================

    // Exercise 1: bathtub – coffee table – iron – prepare the table – relax – tidy up – utility room – wardrobe – wash the dishes – brush
    val grade9Theme5Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Household Routines & Objects",
        wordBank = listOf("bathtub", "coffee table", "iron", "prepare the table", "relax", "tidy up", "utility room", "wardrobe", "wash the dishes", "brush"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t5_ex1_s1",
                label = "1.",
                beforeBlank = "Before dinner is ready, please help me ",
                afterBlank = " by placing the spoons and glasses on the table.",
                correctAnswer = "prepare the table",
                hintTr = "masayı hazırlamak",
                emoji = "🍽️"
            ),
            BlankFillItem(
                id = "g9_t5_ex1_s2",
                label = "2.",
                beforeBlank = "I must ",
                afterBlank = " my blue shirt before going to the wedding.",
                correctAnswer = "iron",
                hintTr = "ütülemek",
                emoji = "👔"
            ),
            BlankFillItem(
                id = "g9_t5_ex1_s3",
                label = "3.",
                beforeBlank = "We put our bowls of popcorn on the ",
                afterBlank = " while watching the film.",
                correctAnswer = "coffee table",
                hintTr = "orta sehpası",
                emoji = "☕"
            ),
            BlankFillItem(
                id = "g9_t5_ex1_s4",
                label = "4.",
                beforeBlank = "Sit back, listen to some calm music, and ",
                afterBlank = ".",
                correctAnswer = "relax",
                hintTr = "dinlenmek / rahatlamak",
                emoji = "🧘"
            ),
            BlankFillItem(
                id = "g9_t5_ex1_s5",
                label = "5.",
                beforeBlank = "Hang your clean shirts inside the ",
                afterBlank = " so they stay neat.",
                correctAnswer = "wardrobe",
                hintTr = "gardırop",
                emoji = "👗"
            ),
            BlankFillItem(
                id = "g9_t5_ex1_s6",
                label = "6.",
                beforeBlank = "Fill the ",
                afterBlank = " with warm water if you want to soak and take a bath.",
                correctAnswer = "bathtub",
                hintTr = "küvet",
                emoji = "🛁"
            ),
            BlankFillItem(
                id = "g9_t5_ex1_s7",
                label = "7.",
                beforeBlank = "After dinner, it is my brother's turn to ",
                afterBlank = " in the kitchen sink.",
                correctAnswer = "wash the dishes",
                hintTr = "bulaşıkları yıkamak",
                emoji = "🍽️"
            ),
            BlankFillItem(
                id = "g9_t5_ex1_s8",
                label = "8.",
                beforeBlank = "Please ",
                afterBlank = " your bedroom and put your shoes away.",
                correctAnswer = "tidy up",
                hintTr = "toparlamak / düzenlemek",
                emoji = "🧹"
            ),
            BlankFillItem(
                id = "g9_t5_ex1_s9",
                label = "9.",
                beforeBlank = "The washing machine, clothes iron, and detergents are kept in the ",
                afterBlank = ".",
                correctAnswer = "utility room",
                hintTr = "çamaşır ve kiler odası",
                emoji = "🧺"
            ),
            BlankFillItem(
                id = "g9_t5_ex1_s10",
                label = "10.",
                beforeBlank = "Use a clean comb or brush to ",
                afterBlank = " your hair nicely.",
                correctAnswer = "brush",
                hintTr = "fırçalamak / taramak",
                emoji = "🪥"
            )
        )
    )

    // Exercise 2: basin – bedside table – block of flats – bungalow – carpet – cottage – hoover – pillow – stylish – terraced house
    val grade9Theme5Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Types of Houses & Furniture",
        wordBank = listOf("basin", "bedside table", "block of flats", "bungalow", "carpet", "cottage", "hoover", "pillow", "stylish", "terraced house"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t5_ex2_s1",
                label = "1.",
                beforeBlank = "Always wash your hands with soap at the bathroom ",
                afterBlank = " before eating.",
                correctAnswer = "basin",
                hintTr = "lavabo",
                emoji = "🚰"
            ),
            BlankFillItem(
                id = "g9_t5_ex2_s2",
                label = "2.",
                beforeBlank = "I keep a small reading lamp on my ",
                afterBlank = " so I can read at night.",
                correctAnswer = "bedside table",
                hintTr = "komodin",
                emoji = "🛋️"
            ),
            BlankFillItem(
                id = "g9_t5_ex2_s3",
                label = "3.",
                beforeBlank = "Old people often prefer a single-storey ",
                afterBlank = " without any stairs.",
                correctAnswer = "bungalow",
                hintTr = "bungalov",
                emoji = "🏡"
            ),
            BlankFillItem(
                id = "g9_t5_ex2_s4",
                label = "4.",
                beforeBlank = "They spent their vacation in a cozy, small ",
                afterBlank = " in the countryside.",
                correctAnswer = "cottage",
                hintTr = "kır evi / kulübe",
                emoji = "🏚️"
            ),
            BlankFillItem(
                id = "g9_t5_ex2_s5",
                label = "5.",
                beforeBlank = "Our apartment is on the fourth floor of that tall ",
                afterBlank = ".",
                correctAnswer = "block of flats",
                hintTr = "apartman",
                emoji = "🏢"
            ),
            BlankFillItem(
                id = "g9_t5_ex2_s6",
                label = "6.",
                beforeBlank = "In the UK, many identical joined houses in a line form a ",
                afterBlank = ".",
                correctAnswer = "terraced house",
                hintTr = "sıra ev",
                emoji = "🏘️"
            ),
            BlankFillItem(
                id = "g9_t5_ex2_s7",
                label = "7.",
                beforeBlank = "Her newly decorated apartment is extremely modern and ",
                afterBlank = ".",
                correctAnswer = "stylish",
                hintTr = "şık / tarz sahibi",
                emoji = "👗"
            ),
            BlankFillItem(
                id = "g9_t5_ex2_s8",
                label = "8.",
                beforeBlank = "I need a firm and comfortable ",
                afterBlank = " under my head to fall asleep.",
                correctAnswer = "pillow",
                hintTr = "yastık",
                emoji = "🛏️"
            ),
            BlankFillItem(
                id = "g9_t5_ex2_s9",
                label = "9.",
                beforeBlank = "The entire floor is covered with a soft, grey ",
                afterBlank = " to keep our feet warm.",
                correctAnswer = "carpet",
                hintTr = "halı",
                emoji = "🧶"
            ),
            BlankFillItem(
                id = "g9_t5_ex2_s10",
                label = "10.",
                beforeBlank = "Please take the electric ",
                afterBlank = " and clean the dust off the floor.",
                correctAnswer = "hoover",
                hintTr = "elektrikli süpürge",
                emoji = "🧹"
            )
        )
    )

    // =========================================================================
    // 9. SINIF 5. TEMA: INLINE CHOICES (Choose the Right Word - 20 Items)
    // =========================================================================
    val grade9Theme5InlineChoices: List<InlineChoiceItem> = listOf(
        // Set 1
        InlineChoiceItem(
            prefix = "We keep the ice cream in the ",
            optionA = "freezer",
            optionB = "wardrobe",
            correctOption = "freezer",
            suffix = " so it stays completely frozen.",
            emoji = "🧊",
            promptHint = "derin dondurucu"
        ),
        InlineChoiceItem(
            prefix = "He parked his motorcycle inside the ",
            optionA = "garage",
            optionB = "corridor",
            correctOption = "garage",
            suffix = " to keep it dry.",
            emoji = "🚗",
            promptHint = "garaj"
        ),
        InlineChoiceItem(
            prefix = "A ",
            optionA = "detached house",
            optionB = "block of flats",
            correctOption = "detached house",
            suffix = " is a single house that is not connected to any other building.",
            emoji = "🏠",
            promptHint = "müstakil ev"
        ),
        InlineChoiceItem(
            prefix = "She placed the cake in the ",
            optionA = "oven",
            optionB = "cushion",
            correctOption = "oven",
            suffix = " to bake for thirty minutes.",
            emoji = "🥧",
            promptHint = "fırın"
        ),
        InlineChoiceItem(
            prefix = "Our new living room is very bright and ",
            optionA = "spacious",
            optionB = "harmonious",
            correctOption = "spacious",
            suffix = " with plenty of open room.",
            emoji = "✨",
            promptHint = "ferah / geniş"
        ),
        InlineChoiceItem(
            prefix = "Please close the ",
            optionA = "curtains",
            optionB = "carpets",
            correctOption = "curtains",
            suffix = " so the morning sunlight doesn't disturb my sleep.",
            emoji = "🪟",
            promptHint = "perdeler"
        ),
        InlineChoiceItem(
            prefix = "They bought a luxury ",
            optionA = "penthouse",
            optionB = "bungalow",
            correctOption = "penthouse",
            suffix = " at the top of a thirty-storey building.",
            emoji = "🏙️",
            promptHint = "çatı katı dairesi"
        ),
        InlineChoiceItem(
            prefix = "Put the dirty breakfast bowls in the ",
            optionA = "dishwasher",
            optionB = "cupboard",
            correctOption = "dishwasher",
            suffix = " to be washed.",
            emoji = "🧼",
            promptHint = "bulaşık makinesi"
        ),
        InlineChoiceItem(
            prefix = "He bought a soft, colorful ",
            optionA = "cushion",
            optionB = "cooker",
            correctOption = "cushion",
            suffix = " for the armchair.",
            emoji = "🛋️",
            promptHint = "kırlent / minder"
        ),
        InlineChoiceItem(
            prefix = "We sat out on the ",
            optionA = "terrace",
            optionB = "hall",
            correctOption = "terrace",
            suffix = " to drink cold lemonade in the sunshine.",
            emoji = "☀️",
            promptHint = "teras"
        ),
        // Set 2
        InlineChoiceItem(
            prefix = "Wash your dirty hands in the bathroom ",
            optionA = "basin",
            optionB = "pillow",
            correctOption = "basin",
            suffix = ", please.",
            emoji = "🚰",
            promptHint = "lavabo"
        ),
        InlineChoiceItem(
            prefix = "I put my alarm clock and glasses on the ",
            optionA = "bedside table",
            optionB = "rug",
            correctOption = "bedside table",
            suffix = " next to my bed.",
            emoji = "🛋️",
            promptHint = "komodin"
        ),
        InlineChoiceItem(
            prefix = "My elderly grandparents prefer living in a ",
            optionA = "bungalow",
            optionB = "penthouse",
            correctOption = "bungalow",
            suffix = " because it has no stairs.",
            emoji = "🏡",
            promptHint = "bungalov"
        ),
        InlineChoiceItem(
            prefix = "They spent their summer weekend in a cozy stone ",
            optionA = "cottage",
            optionB = "utility room",
            correctOption = "cottage",
            suffix = " in the village.",
            emoji = "🏚️",
            promptHint = "kır evi / kulübe"
        ),
        InlineChoiceItem(
            prefix = "Many families live together in this large ",
            optionA = "block of flats",
            optionB = "semi-detached house",
            correctOption = "block of flats",
            suffix = ".",
            emoji = "🏢",
            promptHint = "apartman"
        ),
        InlineChoiceItem(
            prefix = "A long line of connected houses on a street is called a ",
            optionA = "terraced house",
            optionB = "villa",
            correctOption = "terraced house",
            suffix = ".",
            emoji = "🏘️",
            promptHint = "sıra ev"
        ),
        InlineChoiceItem(
            prefix = "Her new kitchen furniture looks really modern and ",
            optionA = "stylish",
            optionB = "downstairs",
            correctOption = "stylish",
            suffix = ".",
            emoji = "👗",
            promptHint = "şık"
        ),
        InlineChoiceItem(
            prefix = "I need a soft ",
            optionA = "pillow",
            optionB = "bathtub",
            correctOption = "pillow",
            suffix = " to rest my head on at night.",
            emoji = "🛏️",
            promptHint = "yastık"
        ),
        InlineChoiceItem(
            prefix = "We placed a warm, patterned ",
            optionA = "rug",
            optionB = "curtain",
            correctOption = "rug",
            suffix = " on the cold wooden floor.",
            emoji = "🧶",
            promptHint = "kilim / küçük halı"
        ),
        InlineChoiceItem(
            prefix = "Can you take the ",
            optionA = "hoover",
            optionB = "cooker",
            correctOption = "hoover",
            suffix = " and clean the dust from the bedroom floor?",
            emoji = "🧹",
            promptHint = "elektrikli süpürge"
        )
    )

    // =========================================================================
    // 9. SINIF 5. TEMA: DEFINITIONS (All 46 Words)
    // =========================================================================
    val grade9Theme5Definitions: Map<String, String> = mapOf(
        "basin" to "a large bowl in the bathroom to wash face, hands, etc.",
        "bathtub" to "a large container to take a bath in",
        "bathroom" to "a room in which there is a bath, a basin, and a toilet",
        "bedside table" to "a small table next to a bed",
        "block of flats" to "a tall building with many apartments or offices",
        "brush" to "to clean, polish, or make something smooth with a brush",
        "bungalow" to "a one-level house",
        "carpet" to "a thick covering used on the floor",
        "coffee table" to "a small table near a sofa to put magazines, cups, etc.",
        "cooker" to "an equipment for cooking food",
        "corridor" to "a long, narrow passage in a building",
        "cottage" to "a small house, especially in the country",
        "cupboard" to "a storage space with doors, used for dishes or food",
        "cushion" to "a cloth bag filled with soft materials, especially used on a sofa",
        "curtain" to "a piece of cloth which is used to cover a window",
        "curtains" to "a piece of cloth which is used to cover a window",
        "detached house" to "a house that stands alone, not joined to another house",
        "dining room" to "a room in a house or hotel that is used for eating meals in",
        "dishwasher" to "a machine for washing plates, cups, etc.",
        "downstairs" to "on the lower floor of a building",
        "freezer" to "a large, electrical equipment to store food for a long time",
        "fridge" to "an electrical equipment to keep food cool and fresh",
        "garage" to "a building for keeping one or more cars or other vehicles in",
        "hall" to "an entrance area or a main passage in a building",
        "harmonious" to "looking or feeling pleasant together",
        "hoover" to "a machine to clean floors, carpets, etc. by taking in dirt and dust",
        "iron" to "to make clothes, etc. smooth by using an iron",
        "oven" to "a cooker in which food is cooked or heated",
        "penthouse" to "an expensive and luxurious flat at the top of a tall building",
        "pillow" to "a cloth bag filled with soft materials, especially used in bed",
        "prepare the table" to "to make the dishes and utensils ready before a meal",
        "relax" to "to rest and feel calm",
        "rug" to "a small carpet to cover a floor",
        "semi-detached house" to "a house which is joined to another house by a wall on one side",
        "shower" to "a place to stand and wash yourself under falling water",
        "spacious" to "large and with plenty of space",
        "stylish" to "fashionable and attractive",
        "terrace" to "an area outside a house to sit, eat, and enjoy the sun",
        "terraced house" to "a house that is one of a row of houses that are joined together",
        "tidy up" to "to clean and organise things",
        "toilet" to "a room to get rid of body waste",
        "upstairs" to "on the upper floor of a building",
        "utility room" to "a room for laundry and household equipment",
        "villa" to "a house in the country with a large garden",
        "wardrobe" to "a large cupboard for hanging clothes in",
        "wash the dishes" to "to make plates, pots, etc. clean by using water and soap",
        "wash / do the laundry" to "to make clothes, sheets, etc. clean by using water and detergent",
        "wash/do the laundry" to "to make clothes, sheets, etc. clean by using water and detergent"
    )

    // =========================================================================
    // 9. SINIF 6. TEMA: QUIZZES & TESTS (20 Questions - 2 Tests)
    // =========================================================================
    val grade9Theme6QuizQuestions: List<Grade8TestQuestion> = listOf(
        // Set 1 (Exercise 3: 10 questions)
        Grade8TestQuestion(
            id = "g9_t6_q1",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "1. A _____ is a long green vegetable that looks like a cucumber but is white inside.",
            optionA = "pineapple",
            optionB = "courgette",
            optionC = "biscuit",
            optionD = "duck",
            correctOption = "B",
            explanation = "Courgette (kabak), salatalığa benzeyen ancak içi beyaz olan uzun yeşil sebzedir.",
            illustrationEmoji = "🥒"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q2",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "2. Turkish _____ is served on metal skewers with roasted peppers and tomatoes.",
            optionA = "kebab",
            optionB = "noodle",
            optionC = "cereal",
            optionD = "dessert",
            correctOption = "A",
            explanation = "Kebab (kebap), şişlere dizilerek közde pişirilen geleneksel et yemeğidir.",
            illustrationEmoji = "🍢"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q3",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "3. Flour, eggs, and sugar are the main _____ needed to bake this cake.",
            optionA = "stalls",
            optionB = "ingredients",
            optionC = "cuisines",
            optionD = "feasts",
            correctOption = "B",
            explanation = "Ingredients (malzemeler), bir yemeğin veya pastanın hazırlanmasında kullanılan besin maddeleridir.",
            illustrationEmoji = "🧂"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q4",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "4. My mother loves to eat healthy green vegetables like _____ in her salads.",
            optionA = "beef",
            optionB = "spinach",
            optionC = "tuna",
            optionD = "couscous",
            correctOption = "B",
            explanation = "Spinach (ıspanak), koyu yeşil yaprakları olan besleyici ve sağlıklı bir sebzedir.",
            illustrationEmoji = "🥬"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q5",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "5. This soup has a rich, velvety texture because of its _____ broth.",
            optionA = "bitter",
            optionB = "creamy",
            optionC = "sour",
            optionD = "salty",
            correctOption = "B",
            explanation = "Creamy (kremamsı), çorbanın yumuşak, yoğun ve pürüzsüz kıvamda olduğunu belirtir.",
            illustrationEmoji = "🥣"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q6",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "6. Dark coffee without any sugar or milk usually has a _____ flavor.",
            optionA = "sweet",
            optionB = "bitter",
            optionC = "juicy",
            optionD = "tender",
            correctOption = "B",
            explanation = "Bitter (acı / kekremsi), şekersiz koyu kahvede olduğu gibi keskin ve tatlı olmayan lezzettir.",
            illustrationEmoji = "☕"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q7",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "7. A _____ is a large swimming bird with short legs that can be roasted for dinner.",
            optionA = "duck",
            optionB = "cheetah",
            optionC = "panda",
            optionD = "dolphin",
            correctOption = "A",
            explanation = "Duck (ördek), suda yaşayan kısa bacaklı bir kuş olup eti yemeklerde tüketilir.",
            illustrationEmoji = "🦆"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q8",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "8. We opened a can of pink _____ to mix into our lunchtime salad.",
            optionA = "tuna",
            optionB = "beef",
            optionC = "aubergine",
            optionD = "lamb chop",
            correctOption = "A",
            explanation = "Tuna (ton balığı), salatalarda ve sandviçlerde sıkça kullanılan pembe etli deniz balığıdır.",
            illustrationEmoji = "🐟"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q9",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "9. The chef grilled a juicy _____ over hot coals for the main course.",
            optionA = "lamb chop",
            optionB = "noodle",
            optionC = "biscuit",
            optionD = "pancake",
            correctOption = "A",
            explanation = "Lamb chop (kuzu pirzola), ızgarada pişirilen kaburga kemikli yumuşak kuzu etidir.",
            illustrationEmoji = "🥩"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q10",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "10. We folded the crispy corn shells to make tasty Mexican _____ with beef and cheese.",
            optionA = "tacos",
            optionB = "stews",
            optionC = "desserts",
            optionD = "feasts",
            correctOption = "A",
            explanation = "Tacos (tako), içine et, peynir ve sos konularak katlanan çıtır Meksika mısır dürümüdür.",
            illustrationEmoji = "🌮"
        ),
        // Set 2 (Exercise 4: 10 questions)
        Grade8TestQuestion(
            id = "g9_t6_q11",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "11. The huge ship looked like a _____ floating city on the sea.",
            optionA = "giant",
            optionB = "sour",
            optionC = "local",
            optionD = "bitter",
            correctOption = "A",
            explanation = "Giant (dev / devasa), çok büyük ve heybetli nesneleri tanımlamak için kullanılır.",
            illustrationEmoji = "🛳️"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q12",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "12. Can you _____ the sauce and tell me if it needs more black pepper?",
            optionA = "stir",
            optionB = "taste",
            optionC = "crack",
            optionD = "hunt",
            correctOption = "B",
            explanation = "Taste (tadına bakmak), yemeğin lezzetini kontrol etmek amacıyla tatmaktır.",
            illustrationEmoji = "👅"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q13",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "13. You should buy your dairy products from the _____ farmers in our town.",
            optionA = "regional",
            optionB = "local",
            optionC = "giant",
            optionD = "tender",
            correctOption = "B",
            explanation = "Local (yerel / yöresel), belirli bir bölgeye veya şehre ait olanı ifade eder.",
            illustrationEmoji = "📍"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q14",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "14. A _____ is an edible fungus that grows in forests and has a soft round cap.",
            optionA = "mushroom",
            optionB = "coconut",
            optionC = "sweetcorn",
            optionD = "cereal",
            correctOption = "A",
            explanation = "Mushroom (mantar), ormanlarda yetişen yuvarlak şapkalı yenilebilir bir mantar türüdür.",
            illustrationEmoji = "🍄"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q15",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "15. Children love pouring milk over a bowl of crunchy morning _____.",
            optionA = "beef",
            optionB = "cereal",
            optionC = "herb",
            optionD = "seafood",
            correctOption = "B",
            explanation = "Cereal (kahvaltılık gevrek / tahıl), sütle karıştırılarak yenen çıtır kahvaltılık gıdadır.",
            illustrationEmoji = "🥣"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q16",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "16. Indian chicken _____ is cooked in a rich, warm, and spicy sauce.",
            optionA = "curry",
            optionB = "biscuit",
            optionC = "dessert",
            optionD = "noodle",
            correctOption = "A",
            explanation = "Curry (köri), baharatlı zengin sosla pişirilen Güney Asya yemeğidir.",
            illustrationEmoji = "🍛"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q17",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "17. During the festival, the villagers gathered for a massive celebratory _____.",
            optionA = "stall",
            optionB = "feast",
            optionC = "fair",
            optionD = "dish",
            correctOption = "B",
            explanation = "Feast (ziyafet / şölen), kutlamalar için hazırlanan büyük ve zengin yemek sofrasıdır.",
            illustrationEmoji = "🎉"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q18",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "18. He prefers _____ snacks like salted nuts and cheese rather than sweet candies.",
            optionA = "savoury",
            optionB = "sour",
            optionC = "giant",
            optionD = "bitter",
            correctOption = "A",
            explanation = "Savoury (tuzlu ve lezzetli / iştah açıcı), tatlı olmayan, peynirli veya tuzlu lezzetleri tanımlar.",
            illustrationEmoji = "🧀"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q19",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "19. We ordered fried chicken with boiled yellow _____ on the side.",
            optionA = "spinach",
            optionB = "sweetcorn",
            optionC = "aubergine",
            optionD = "herb",
            correctOption = "B",
            explanation = "Sweetcorn (tatlı mısır), yemeklerin yanında garnitür olarak sunulan tatlı sarı mısır taneleridir.",
            illustrationEmoji = "🌽"
        ),
        Grade8TestQuestion(
            id = "g9_t6_q20",
            unitTitle = "Theme 6: Life in the City & Country",
            questionText = "20. Asian soups are often served with long, thin strands of wheat or rice _____.",
            optionA = "pasta",
            optionB = "noodles",
            optionC = "biscuits",
            optionD = "tacos",
            correctOption = "B",
            explanation = "Noodles (erişte / şehriye), Asya mutfağında çorbalara ve yemeklere katılan uzun ince hamurlardır.",
            illustrationEmoji = "🍜"
        )
    )

    val grade9Theme6Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: World Cuisine & Flavours",
            description = "Dünya Mutfakları ve Lezzetler Testi (10 Soru)",
            questions = grade9Theme6QuizQuestions.take(10)
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Food Preparation & Ingredients",
            description = "Yemek Hazırlığı ve Malzemeler Testi (10 Soru)",
            questions = grade9Theme6QuizQuestions.drop(10)
        )
    )

    // =========================================================================
    // 9. SINIF 6. TEMA: FILL IN THE BLANKS (2 Exercises x 10 Sentences)
    // =========================================================================

    // Exercise 1: aubergine – barbecue – dessert – falafel – ingredient – kebab – salmon – spicy – stir – sweet
    val grade9Theme6Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Culinary Terms & Flavours",
        wordBank = listOf("aubergine", "barbecue", "dessert", "falafel", "ingredient", "kebab", "salmon", "spicy", "stir", "sweet"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t6_ex1_s1",
                label = "1.",
                beforeBlank = "We grilled meat and vegetables outdoors during the family ",
                afterBlank = " last Sunday.",
                correctAnswer = "barbecue",
                hintTr = "mangal / barbekü",
                emoji = "🍖"
            ),
            BlankFillItem(
                id = "g9_t6_ex1_s2",
                label = "2.",
                beforeBlank = "An ",
                afterBlank = " has a glossy purple skin and is commonly used in Mediterranean cooking.",
                correctAnswer = "aubergine",
                hintTr = "patlıcan",
                emoji = "🍆"
            ),
            BlankFillItem(
                id = "g9_t6_ex1_s3",
                label = "3.",
                beforeBlank = "You must constantly ",
                afterBlank = " the sauce with a spoon so it does not burn.",
                correctAnswer = "stir",
                hintTr = "karıştırmak",
                emoji = "🥄"
            ),
            BlankFillItem(
                id = "g9_t6_ex1_s4",
                label = "4.",
                beforeBlank = "After eating our spicy main dish, we ordered vanilla ice cream for ",
                afterBlank = ".",
                correctAnswer = "dessert",
                hintTr = "tatlı",
                emoji = "🍰"
            ),
            BlankFillItem(
                id = "g9_t6_ex1_s5",
                label = "5.",
                beforeBlank = "A popular vegetarian food made from seasoned crushed chickpeas is called ",
                afterBlank = ".",
                correctAnswer = "falafel",
                hintTr = "falafel (nohut köftesi)",
                emoji = "🧆"
            ),
            BlankFillItem(
                id = "g9_t6_ex1_s6",
                label = "6.",
                beforeBlank = "A rich source of healthy oils, ",
                afterBlank = " is a large fish with pink meat.",
                correctAnswer = "salmon",
                hintTr = "somon balığı",
                emoji = "🐟"
            ),
            BlankFillItem(
                id = "g9_t6_ex1_s7",
                label = "7.",
                beforeBlank = "Skewered meat grilled over charcoal is known worldwide as a ",
                afterBlank = ".",
                correctAnswer = "kebab",
                hintTr = "kebap",
                emoji = "🍢"
            ),
            BlankFillItem(
                id = "g9_t6_ex1_s8",
                label = "8.",
                beforeBlank = "Fresh strawberries and chocolates have a wonderfully ",
                afterBlank = " flavor.",
                correctAnswer = "sweet",
                hintTr = "tatlı",
                emoji = "🍓"
            ),
            BlankFillItem(
                id = "g9_t6_ex1_s9",
                label = "9.",
                beforeBlank = "Fresh garlic is a very important ",
                afterBlank = " in tomato sauce recipes.",
                correctAnswer = "ingredient",
                hintTr = "malzeme",
                emoji = "🧂"
            ),
            BlankFillItem(
                id = "g9_t6_ex1_s10",
                label = "10.",
                beforeBlank = "Mexican and Indian dishes are usually quite hot and ",
                afterBlank = ".",
                correctAnswer = "spicy",
                hintTr = "baharatlı",
                emoji = "🌶️"
            )
        )
    )

    // Exercise 2: beef – biscuit – courgette – couscous – duck – fair – herb – mushroom – seafood – sweetcorn
    val grade9Theme6Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Ingredients & Regional Foods",
        wordBank = listOf("beef", "biscuit", "courgette", "couscous", "duck", "fair", "herb", "mushroom", "seafood", "sweetcorn"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t6_ex2_s1",
                label = "1.",
                beforeBlank = "A small cut of meat that comes from a cow is called ",
                afterBlank = ".",
                correctAnswer = "beef",
                hintTr = "sığır / dana eti",
                emoji = "🥩"
            ),
            BlankFillItem(
                id = "g9_t6_ex2_s2",
                label = "2.",
                beforeBlank = "I had a cup of black tea alongside a crunchy, sweet ",
                afterBlank = ".",
                correctAnswer = "biscuit",
                hintTr = "bisküvi",
                emoji = "🍪"
            ),
            BlankFillItem(
                id = "g9_t6_ex2_s3",
                label = "3.",
                beforeBlank = "We roasted a whole ",
                afterBlank = " with orange sauce for Sunday dinner.",
                correctAnswer = "duck",
                hintTr = "ördek eti",
                emoji = "🦆"
            ),
            BlankFillItem(
                id = "g9_t6_ex2_s4",
                label = "4.",
                beforeBlank = "A long green vegetable similar to a cucumber is a ",
                afterBlank = ".",
                correctAnswer = "courgette",
                hintTr = "kabak",
                emoji = "🥒"
            ),
            BlankFillItem(
                id = "g9_t6_ex2_s5",
                label = "5.",
                beforeBlank = "North African cuisine commonly features steamed crushed wheat known as ",
                afterBlank = ".",
                correctAnswer = "couscous",
                hintTr = "kuskus",
                emoji = "🍲"
            ),
            BlankFillItem(
                id = "g9_t6_ex2_s6",
                label = "6.",
                beforeBlank = "We went to a seaside restaurant to enjoy fresh ",
                afterBlank = " like grilled fish and calamari.",
                correctAnswer = "seafood",
                hintTr = "deniz ürünleri",
                emoji = "🦐"
            ),
            BlankFillItem(
                id = "g9_t6_ex2_s7",
                label = "7.",
                beforeBlank = "Yellow grains of boiled ",
                afterBlank = " taste great in vegetable salads.",
                correctAnswer = "sweetcorn",
                hintTr = "tatlı mısır",
                emoji = "🌽"
            ),
            BlankFillItem(
                id = "g9_t6_ex2_s8",
                label = "8.",
                beforeBlank = "Fresh parsley is a fragrant green ",
                afterBlank = " used to garnish roasted potatoes.",
                correctAnswer = "herb",
                hintTr = "şifalı ot / baharat yaprağı",
                emoji = "🌿"
            ),
            BlankFillItem(
                id = "g9_t6_ex2_s9",
                label = "9.",
                beforeBlank = "The children rode the carousel and ate cotton candy at the summer ",
                afterBlank = ".",
                correctAnswer = "fair",
                hintTr = "panayır / fuar",
                emoji = "🎡"
            ),
            BlankFillItem(
                id = "g9_t6_ex2_s10",
                label = "10.",
                beforeBlank = "A wild ",
                afterBlank = " with a round umbrella-like cap was growing beneath the tree.",
                correctAnswer = "mushroom",
                hintTr = "mantar",
                emoji = "🍄"
            )
        )
    )

    // =========================================================================
    // 9. SINIF 6. TEMA: INLINE CHOICES (Choose the Right Word - 20 Items)
    // =========================================================================
    val grade9Theme6InlineChoices: List<InlineChoiceItem> = listOf(
        // Set 1
        InlineChoiceItem(
            prefix = "An ",
            optionA = "aubergine",
            optionB = "pineapple",
            correctOption = "aubergine",
            suffix = " has a shiny dark purple skin and is white on the inside.",
            emoji = "🍆",
            promptHint = "patlıcan"
        ),
        InlineChoiceItem(
            prefix = "The beef steak was cooked slowly, making it soft and ",
            optionA = "tender",
            optionB = "bitter",
            correctOption = "tender",
            suffix = ".",
            emoji = "🥩",
            promptHint = "lokum gibi / yumuşak"
        ),
        InlineChoiceItem(
            prefix = "We had an outdoor ",
            optionA = "barbecue",
            optionB = "fair",
            correctOption = "barbecue",
            suffix = " and grilled meat in the garden.",
            emoji = "🍖",
            promptHint = "barbekü / mangal"
        ),
        InlineChoiceItem(
            prefix = "She bought fresh vegetables from a wooden market ",
            optionA = "stall",
            optionB = "dish",
            correctOption = "stall",
            suffix = ".",
            emoji = "🛒",
            promptHint = "pazar tezgahı"
        ),
        InlineChoiceItem(
            prefix = "Lemons have a very ",
            optionA = "sour",
            optionB = "creamy",
            correctOption = "sour",
            suffix = " taste that makes your mouth pucker.",
            emoji = "🍋",
            promptHint = "ekşi"
        ),
        InlineChoiceItem(
            prefix = "A ",
            optionA = "falafel",
            optionB = "burger",
            correctOption = "falafel",
            suffix = " is a Middle Eastern dish made of spiced mashed chickpeas shaped into balls.",
            emoji = "🧆",
            promptHint = "falafel"
        ),
        InlineChoiceItem(
            prefix = "Can you take a wooden spoon and ",
            optionA = "stir",
            optionB = "crack",
            correctOption = "stir",
            suffix = " the soup slowly?",
            emoji = "🥄",
            promptHint = "karıştırmak"
        ),
        InlineChoiceItem(
            prefix = "We ordered a chocolate cake for ",
            optionA = "dessert",
            optionB = "ingredient",
            correctOption = "dessert",
            suffix = " after having dinner.",
            emoji = "🍰",
            promptHint = "tatlı"
        ),
        InlineChoiceItem(
            prefix = "Mexican ",
            optionA = "cuisine",
            optionB = "cereal",
            correctOption = "cuisine",
            suffix = " is famous for its delicious spices, beans, and sauces.",
            emoji = "🍽️",
            promptHint = "mutfak kültürü"
        ),
        InlineChoiceItem(
            prefix = "These potato chips have too much salt on them, so they taste very ",
            optionA = "salty",
            optionB = "sweet",
            correctOption = "salty",
            suffix = ".",
            emoji = "🧂",
            promptHint = "tuzlu"
        ),
        // Set 2
        InlineChoiceItem(
            prefix = "A ",
            optionA = "coconut",
            optionB = "courgette",
            correctOption = "coconut",
            suffix = " has a very hard brown shell covered in fiber and contains sweet water.",
            emoji = "🥥",
            promptHint = "Hindistan cevizi"
        ),
        InlineChoiceItem(
            prefix = "Freshly picked oranges are sweet, soft, and extremely ",
            optionA = "juicy",
            optionB = "tender",
            correctOption = "juicy",
            suffix = ".",
            emoji = "🍊",
            promptHint = "sulu"
        ),
        InlineChoiceItem(
            prefix = "Italian ",
            optionA = "pasta",
            optionB = "couscous",
            correctOption = "pasta",
            suffix = " such as spaghetti and macaroni is loved all around the world.",
            emoji = "🍝",
            promptHint = "makarna"
        ),
        InlineChoiceItem(
            prefix = "My uncle cooked a slow-simmered beef and vegetable ",
            optionA = "stew",
            optionB = "feast",
            correctOption = "stew",
            suffix = " in a deep clay pot.",
            emoji = "🍲",
            promptHint = "yahni / güveç"
        ),
        InlineChoiceItem(
            prefix = "Shrimp, mussels, and crabs are common types of ",
            optionA = "seafood",
            optionB = "cereal",
            correctOption = "seafood",
            suffix = ".",
            emoji = "🦐",
            promptHint = "deniz ürünleri"
        ),
        InlineChoiceItem(
            prefix = "Be careful when adding chili powder, or the dish will be too hot and ",
            optionA = "spicy",
            optionB = "savoury",
            correctOption = "spicy",
            suffix = ".",
            emoji = "🌶️",
            promptHint = "baharatlı"
        ),
        InlineChoiceItem(
            prefix = "Be careful when you ",
            optionA = "crack",
            optionB = "stir",
            correctOption = "crack",
            suffix = " the eggs into the bowl so no shells fall in.",
            emoji = "🥚",
            promptHint = "kırmak / çatlatmak"
        ),
        InlineChoiceItem(
            prefix = "We ordered two grilled ",
            optionA = "burgers",
            optionB = "biscuits",
            correctOption = "burgers",
            suffix = " with French fries at the fast-food counter.",
            emoji = "🍔",
            promptHint = "hamburger"
        ),
        InlineChoiceItem(
            prefix = "Basil and mint are fragrant green ",
            optionA = "herbs",
            optionB = "cereals",
            correctOption = "herbs",
            suffix = " used to add flavor to meals.",
            emoji = "🌿",
            promptHint = "şifalı otlar / baharat yaprakları"
        ),
        InlineChoiceItem(
            prefix = "The annual town ",
            optionA = "fair",
            optionB = "feast",
            correctOption = "fair",
            suffix = " had lots of fun games, rides, and food vendors.",
            emoji = "🎡",
            promptHint = "panayır / fuar"
        )
    )

    // =========================================================================
    // 9. SINIF 6. TEMA: DEFINITIONS (All 49 Words)
    // =========================================================================
    val grade9Theme6Definitions: Map<String, String> = mapOf(
        "aubergine" to "a vegetable with shiny dark purple skin that is soft and white inside",
        "barbecue" to "an outdoor meal or party when food is cooked in this way",
        "beef" to "meat that comes from a cow",
        "biscuit" to "a small flat dry cake for one person, usually sweet",
        "bitter" to "having a strong, unpleasant taste; not sweet",
        "burger" to "a dish consisting of a flat round cake of minced beef",
        "cereal" to "a plant that is grown to produce grain",
        "coconut" to "a large fruit like a nut with a thick, hard, brown shell covered in fibre",
        "courgette" to "a long vegetable with dark green skin that is white inside",
        "couscous" to "a food, originally from North Africa, consisting of crushed wheat",
        "crack" to "to break without dividing into separate parts",
        "creamy" to "thick and smooth like cream; containing a lot of cream",
        "cuisine" to "a style of cooking",
        "curry" to "a South Asian dish of meat, vegetables, etc. with a hot spicy sauce",
        "dessert" to "sweet food eaten at the end of a meal",
        "dish" to "a flat shallow container for cooking food in or serving it from",
        "duck" to "a common bird that lives on or near water and has short legs",
        "fair" to "an event at which people show and sell their goods",
        "falafel" to "a Middle Eastern dish with small balls formed from chickpeas",
        "feast" to "a day or period of time when there is a religious festival",
        "giant" to "very large; much larger or more important than similar things",
        "herb" to "a plant whose leaves, flowers or seeds are used to add taste to food",
        "herbs" to "plants whose leaves, flowers or seeds are used to add taste to food",
        "hot" to "pepper and spices that can produce a burning feeling in your mouth",
        "ingredient" to "a food that is used with other foods in the preparation of a dish",
        "ingredients" to "foods that are used with other foods in the preparation of a dish",
        "juicy" to "containing a lot of juice and good to eat",
        "kebab" to "small pieces of meat cooked on a wooden or metal stick",
        "lamb chop" to "a small cut of meat including part of a rib",
        "local" to "belonging to or connected with the particular place or area",
        "mushroom" to "a fungus with a round flat head and short stem",
        "noodle" to "a long thin piece of pasta",
        "noodles" to "long thin pieces of pasta or dough",
        "pasta" to "any of various flour-and-egg food preparations of Italian origin",
        "pineapple" to "a large tropical fruit with thick rough skin and stiff leaves on top",
        "regional" to "relating to a region",
        "salmon" to "a large fish that has silver skin and is pink inside",
        "salty" to "containing or tasting of salt",
        "savoury" to "having a pleasant taste or smell",
        "seafood" to "fish and sea creatures that can be eaten, especially shellfish",
        "sour" to "having a taste like that of a lemon or of fruit that is not ready to eat",
        "spicy" to "having a strong taste because spices have been added to it",
        "spinach" to "a vegetable with large, dark-green leaves",
        "stall" to "a table or small shop with an open front that people sell things",
        "stew" to "a dish of meat and vegetables cooked slowly in a container",
        "stir" to "to move a liquid or substance around, using a spoon",
        "sweet" to "containing, or tasting as if it contains, a lot of sugar",
        "sweetcorn" to "the yellow seeds of a type of maize plant",
        "tacos" to "a type of Mexican food; a fried pancake that is folded over",
        "taste" to "to have a particular flavour",
        "tender" to "(of food) easy to bite through and cut",
        "tuna" to "a large sea fish that is used for food"
    )

    // =========================================================================
    // 9. SINIF 7. TEMA: QUIZZES & TESTS (20 Questions - 2 Tests)
    // =========================================================================
    val grade9Theme7QuizQuestions: List<Grade8TestQuestion> = listOf(
        // Set 1 (Exercise 3: 10 questions)
        Grade8TestQuestion(
            id = "g9_t7_q1",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "1. An _____ has very large ears, a long trunk, and lives in parts of Asia.",
            optionA = "Asian elephant",
            optionB = "polar bear",
            optionC = "penguin",
            optionD = "cheetah",
            correctOption = "A",
            explanation = "Asian elephant (Asya fili), büyük kulakları ve uzun hortumu olan Asya'ya özgü dev kara memelisidir.",
            illustrationEmoji = "🐘"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q2",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "2. The total _____ of wild pandas living in the bamboo forest has slightly increased.",
            optionA = "population",
            optionB = "shelter",
            optionC = "disease",
            optionD = "safety",
            correctOption = "A",
            explanation = "Population (nüfus / popülasyon), belirli bir bölgede yaşayan belirli bir türe ait bireylerin toplam sayısıdır.",
            illustrationEmoji = "📊"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q3",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "3. A dangerous infectious _____ spread among the cattle and made them weak.",
            optionA = "existence",
            optionB = "disease",
            optionC = "woodland",
            optionD = "jungle",
            correctOption = "B",
            explanation = "Disease (hastalık), canlıların sağlığını bozan ve onları zayıflatan rahatsızlıktır.",
            illustrationEmoji = "🦠"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q4",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "4. People who care about wildlife often _____ money to conservation funds.",
            optionA = "hunt",
            optionB = "donate",
            optionC = "breed",
            optionD = "hide",
            correctOption = "B",
            explanation = "Donate (bağışlamak), yardıma veya korumaya muhtaç durumlar için karşılıksız para veya kaynak vermektir.",
            illustrationEmoji = "🎁"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q5",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "5. The gigantic blue _____ is the largest animal ever known to live in the sea.",
            optionA = "whale",
            optionB = "dolphin",
            optionC = "sea turtle",
            optionD = "chimpanzee",
            correctOption = "A",
            explanation = "Whale (balina), okyanuslarda yaşayan ve akciğerleriyle nefes alan devasa deniz memelisidir.",
            illustrationEmoji = "🐋"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q6",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "6. We must build a warm _____ to protect the stray dogs from the freezing snow.",
            optionA = "ocean",
            optionB = "shelter",
            optionC = "desert",
            optionD = "grassland",
            correctOption = "B",
            explanation = "Shelter (barınak / sığınak), hayvanları veya insanları zorlu hava şartlarından ve tehlikelerden koruyan güvenli yapıdır.",
            illustrationEmoji = "🏠"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q7",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "7. The black and white _____ feeds primarily on fresh bamboo leaves in China.",
            optionA = "panda",
            optionB = "cheetah",
            optionC = "tiger",
            optionD = "dolphin",
            correctOption = "A",
            explanation = "Panda, Çin'deki bambu ormanlarında yaşayan siyah-beyaz sevimli bir ayı türüdür.",
            illustrationEmoji = "🐼"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q8",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "8. Many animal species are now _____ of disappearing completely from our planet.",
            optionA = "dedicated",
            optionB = "at risk",
            optionC = "renewable",
            optionD = "illegal",
            correctOption = "B",
            explanation = "At risk (risk altında / tehlikede), yok olma veya zarar görme tehlikesiyle karşı karşıya kalma durumudur.",
            illustrationEmoji = "⚠️"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q9",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "9. A _____ lays its eggs on sandy beaches before returning to the sea.",
            optionA = "sea turtle",
            optionB = "polar bear",
            optionC = "chimpanzee",
            optionD = "cheetah",
            correctOption = "A",
            explanation = "Sea turtle (deniz kaplumbağası), yüzgeçleri olan ve yumurtlamak için kumsallara çıkan sert kabuklu deniz sürüngenidir.",
            illustrationEmoji = "🐢"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q10",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "10. The ferocious striped _____ stalked silently through the tall grass.",
            optionA = "tiger",
            optionB = "dolphin",
            optionC = "panda",
            optionD = "penguin",
            correctOption = "A",
            explanation = "Tiger (kaplan), sarı kürkünün üzerinde siyah çizgiler bulunan büyük ve yırtıcı bir kedi türüdür.",
            illustrationEmoji = "🐅"
        ),
        // Set 2 (Exercise 4: 10 questions)
        Grade8TestQuestion(
            id = "g9_t7_q11",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "11. Heavy rains and strong storms can deeply _____ the behavior of migrating birds.",
            optionA = "affect",
            optionB = "breed",
            optionC = "donate",
            optionD = "hide",
            correctOption = "A",
            explanation = "Affect (etkilemek), bir şeyin veya birinin üzerinde değişiklik yaratmak veya tesir etmektir.",
            illustrationEmoji = "🌧️"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q12",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "12. Our goal is to _____ energy consumption by turning off unused lights.",
            optionA = "lessen",
            optionB = "produce",
            optionC = "threaten",
            optionD = "breed",
            correctOption = "A",
            explanation = "Lessen (azaltmak / hafifletmek), bir şeyi daha küçük veya daha az miktara indirmektir.",
            illustrationEmoji = "📉"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q13",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "13. We need to take urgent action to _____ environmental disasters before they happen.",
            optionA = "prevent",
            optionB = "hunt",
            optionC = "breed",
            optionD = "overfish",
            correctOption = "A",
            explanation = "Prevent (önlemek / engellemek), bir olayın meydana gelmesini önceden tedbir alarak durdurmaktır.",
            illustrationEmoji = "🛑"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q14",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "14. The _____ of endangered animals depends directly on preserving their natural homes.",
            optionA = "existence",
            optionB = "air pollution",
            optionC = "disease",
            optionD = "overhunting",
            correctOption = "A",
            explanation = "Existence (var oluş / varlık), bir canlının veya türün hayatta ve dünyada var olmaya devam etmesidir.",
            illustrationEmoji = "🌱"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q15",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "15. National parks provide a sanctuary of peace and _____ for hunted animals.",
            optionA = "safety",
            optionB = "ocean",
            optionC = "jungle",
            optionD = "habitat loss",
            correctOption = "A",
            explanation = "Safety (güvenlik / emniyet), tehlikeden ve zarardan uzak olma durumudur.",
            illustrationEmoji = "🦺"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q16",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "16. An area with trees that is smaller and less dense than a deep forest is called a _____.",
            optionA = "woodland",
            optionB = "desert",
            optionC = "grassland",
            optionD = "ocean",
            correctOption = "A",
            explanation = "Woodland (ağaçlık alan / koruluk), ormandan daha küçük ve ağaç yoğunluğu daha az olan doğal alandır.",
            illustrationEmoji = "🌳"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q17",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "17. Forests and plants absorb carbon dioxide and _____ fresh oxygen for living things.",
            optionA = "produce",
            optionB = "reduce",
            optionC = "hunt",
            optionD = "threaten",
            correctOption = "A",
            explanation = "Produce (üretmek), fotosentez yoluyla oksijen ve besin meydana getirmektir.",
            illustrationEmoji = "🌿"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q18",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "18. The Pacific is the largest and deepest _____ on planet Earth.",
            optionA = "ocean",
            optionB = "woodland",
            optionC = "desert",
            optionD = "grassland",
            correctOption = "A",
            explanation = "Ocean (okyanus), kıtaları birbirinden ayıran devasa tuzlu su kütlesidir.",
            illustrationEmoji = "🌊"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q19",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "19. Many marine animals depend on small krill as their primary _____.",
            optionA = "food source",
            optionB = "disease",
            optionC = "shelter",
            optionD = "air pollution",
            correctOption = "A",
            explanation = "Food source (besin kaynağı), hayvanların veya insanların yaşamlarını sürdürmek için tükettiği besindir.",
            illustrationEmoji = "🦐"
        ),
        Grade8TestQuestion(
            id = "g9_t7_q20",
            unitTitle = "Theme 7: Life in the World & Nature",
            questionText = "20. The park rangers are highly _____ to protecting wild animals day and night.",
            optionA = "dedicated",
            optionB = "illegal",
            optionC = "renewable",
            optionD = "bitter",
            correctOption = "A",
            explanation = "Dedicated (kendini adamış / özverili), bir amaca gönülden bağlı olarak büyük çaba sarf eden kimseleri tanımlar.",
            illustrationEmoji = "🎖️"
        )
    )

    val grade9Theme7Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Wildlife & Endangered Species",
            description = "Yaban Hayatı ve Nesli Tükenmekte Olan Türler Testi (10 Soru)",
            questions = grade9Theme7QuizQuestions.take(10)
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Ecosystems & Conservation",
            description = "Ekosistemler ve Doğayı Koruma Testi (10 Soru)",
            questions = grade9Theme7QuizQuestions.drop(10)
        )
    )

    // =========================================================================
    // 9. SINIF 7. TEMA: FILL IN THE BLANKS (2 Exercises x 10 Sentences)
    // =========================================================================

    // Exercise 1: breed – cheetah – desert – dolphin – illegal – jungle – marine pollution – overfishing – polar bear – protect
    val grade9Theme7Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Endangered Species & Threats",
        wordBank = listOf("breed", "cheetah", "desert", "dolphin", "illegal", "jungle", "marine pollution", "overfishing", "polar bear", "protect"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t7_ex1_s1",
                label = "1.",
                beforeBlank = "Hunting rare animals without an official license is completely ",
                afterBlank = ".",
                correctAnswer = "illegal",
                hintTr = "yasa dışı",
                emoji = "🚫"
            ),
            BlankFillItem(
                id = "g9_t7_ex1_s2",
                label = "2.",
                beforeBlank = "Plastic bottles and waste floating in the water cause severe ",
                afterBlank = ".",
                correctAnswer = "marine pollution",
                hintTr = "deniz kirliliği",
                emoji = "🌊"
            ),
            BlankFillItem(
                id = "g9_t7_ex1_s3",
                label = "3.",
                beforeBlank = "The ",
                afterBlank = " is built for speed and can sprint across the plains in seconds.",
                correctAnswer = "cheetah",
                hintTr = "çita",
                emoji = "🐆"
            ),
            BlankFillItem(
                id = "g9_t7_ex1_s4",
                label = "4.",
                beforeBlank = "The Arctic ice is melting, which threatens the hunting grounds of the ",
                afterBlank = ".",
                correctAnswer = "polar bear",
                hintTr = "kutup ayısı",
                emoji = "🐻‍❄️"
            ),
            BlankFillItem(
                id = "g9_t7_ex1_s5",
                label = "5.",
                beforeBlank = "A dense tropical forest with heavy rainfall and rich biodiversity is called a ",
                afterBlank = ".",
                correctAnswer = "jungle",
                hintTr = "balta girmemiş orman",
                emoji = "🌴"
            ),
            BlankFillItem(
                id = "g9_t7_ex1_s6",
                label = "6.",
                beforeBlank = "Cactus plants are well suited to thrive in the dry climate of the ",
                afterBlank = ".",
                correctAnswer = "desert",
                hintTr = "çöl",
                emoji = "🏜️"
            ),
            BlankFillItem(
                id = "g9_t7_ex1_s7",
                label = "7.",
                beforeBlank = "Scientists study how wild animals ",
                afterBlank = " and raise their newborn offspring.",
                correctAnswer = "breed",
                hintTr = "üremek / yavrulamak",
                emoji = "🐣"
            ),
            BlankFillItem(
                id = "g9_t7_ex1_s8",
                label = "8.",
                beforeBlank = "Uncontrolled commercial trawling leads to ",
                afterBlank = " and empties our oceans.",
                correctAnswer = "overfishing",
                hintTr = "aşırı balık avlama",
                emoji = "🎣"
            ),
            BlankFillItem(
                id = "g9_t7_ex1_s9",
                label = "9.",
                beforeBlank = "A playful ",
                afterBlank = " leaped gracefully out of the water alongside our boat.",
                correctAnswer = "dolphin",
                hintTr = "yunus",
                emoji = "🐬"
            ),
            BlankFillItem(
                id = "g9_t7_ex1_s10",
                label = "10.",
                beforeBlank = "It is our collective duty to ",
                afterBlank = " our planet and its fragile ecosystems.",
                correctAnswer = "protect",
                hintTr = "korumak",
                emoji = "🛡️"
            )
        )
    )

    // Exercise 2: affect – air pollution – Asian elephant – donate – existence – habitat loss – penguin – population – save – survive
    val grade9Theme7Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Conservation & Global Ecosystems",
        wordBank = listOf("affect", "air pollution", "Asian elephant", "donate", "existence", "habitat loss", "penguin", "population", "save", "survive"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t7_ex2_s1",
                label = "1.",
                beforeBlank = "Heavy traffic and smoky factories contribute significantly to urban ",
                afterBlank = ".",
                correctAnswer = "air pollution",
                hintTr = "hava kirliliği",
                emoji = "🏭"
            ),
            BlankFillItem(
                id = "g9_t7_ex2_s2",
                label = "2.",
                beforeBlank = "An ",
                afterBlank = " has smaller ears than its African relative and lives in tropical jungles.",
                correctAnswer = "Asian elephant",
                hintTr = "Asya fili",
                emoji = "🐘"
            ),
            BlankFillItem(
                id = "g9_t7_ex2_s3",
                label = "3.",
                beforeBlank = "The gentle flightless ",
                afterBlank = " waddles across the ice in big colonies.",
                correctAnswer = "penguin",
                hintTr = "penguen",
                emoji = "🐧"
            ),
            BlankFillItem(
                id = "g9_t7_ex2_s4",
                label = "4.",
                beforeBlank = "Cutting down virgin forests is the leading cause of global ",
                afterBlank = ".",
                correctAnswer = "habitat loss",
                hintTr = "yaşam alanı kaybı",
                emoji = "🪵"
            ),
            BlankFillItem(
                id = "g9_t7_ex2_s5",
                label = "5.",
                beforeBlank = "Generous people regularly ",
                afterBlank = " money to charities that help homeless animals.",
                correctAnswer = "donate",
                hintTr = "bağışlamak",
                emoji = "🎁"
            ),
            BlankFillItem(
                id = "g9_t7_ex2_s6",
                label = "6.",
                beforeBlank = "Severe climate changes will directly ",
                afterBlank = " agricultural output across the globe.",
                correctAnswer = "affect",
                hintTr = "etkilemek",
                emoji = "🌧️"
            ),
            BlankFillItem(
                id = "g9_t7_ex2_s7",
                label = "7.",
                beforeBlank = "Rangers work tirelessly to ",
                afterBlank = " wounded animals from poachers' traps.",
                correctAnswer = "save",
                hintTr = "kurtarmak",
                emoji = "❤️"
            ),
            BlankFillItem(
                id = "g9_t7_ex2_s8",
                label = "8.",
                beforeBlank = "Desert creatures have special adaptations that allow them to ",
                afterBlank = " with very little water.",
                correctAnswer = "survive",
                hintTr = "hayatta kalmak",
                emoji = "🌵"
            ),
            BlankFillItem(
                id = "g9_t7_ex2_s9",
                label = "9.",
                beforeBlank = "The rapid expansion of cities poses a threat to the very ",
                afterBlank = " of rare species.",
                correctAnswer = "existence",
                hintTr = "var oluş / varlık",
                emoji = "🌱"
            ),
            BlankFillItem(
                id = "g9_t7_ex2_s10",
                label = "10.",
                beforeBlank = "The wildlife reserve monitors the overall ",
                afterBlank = " of rhinos to ensure their numbers grow.",
                correctAnswer = "population",
                hintTr = "popülasyon / nüfus",
                emoji = "📊"
            )
        )
    )

    // =========================================================================
    // 9. SINIF 7. TEMA: INLINE CHOICES (Choose the Right Word - 20 Items)
    // =========================================================================
    val grade9Theme7InlineChoices: List<InlineChoiceItem> = listOf(
        // Set 1
        InlineChoiceItem(
            prefix = "Cutting down trees destroys natural homes and causes serious ",
            optionA = "habitat loss",
            optionB = "air pollution",
            correctOption = "habitat loss",
            suffix = ".",
            emoji = "🪵",
            promptHint = "yaşam alanı kaybı"
        ),
        InlineChoiceItem(
            prefix = "The ",
            optionA = "cheetah",
            optionB = "panda",
            correctOption = "cheetah",
            suffix = " is the fastest land animal on Earth with distinctive black spots.",
            emoji = "🐆",
            promptHint = "çita"
        ),
        InlineChoiceItem(
            prefix = "Throwing plastic into the sea causes severe ",
            optionA = "marine pollution",
            optionB = "renewable",
            correctOption = "marine pollution",
            suffix = " that harms fish and corals.",
            emoji = "🌊",
            promptHint = "deniz kirliliği"
        ),
        InlineChoiceItem(
            prefix = "A thick, hot tropical forest with lots of plants and animals is a ",
            optionA = "jungle",
            optionB = "desert",
            correctOption = "jungle",
            suffix = ".",
            emoji = "🌴",
            promptHint = "balta girmemiş orman"
        ),
        InlineChoiceItem(
            prefix = "Strict laws are needed to ",
            optionA = "protect",
            optionB = "hunt",
            correctOption = "protect",
            suffix = " endangered species from poachers.",
            emoji = "🛡️",
            promptHint = "korumak"
        ),
        InlineChoiceItem(
            prefix = "The camel can survive in the hot, dry ",
            optionA = "desert",
            optionB = "rainforest",
            correctOption = "desert",
            suffix = " without water for days.",
            emoji = "🏜️",
            promptHint = "çöl"
        ),
        InlineChoiceItem(
            prefix = "A ",
            optionA = "dolphin",
            optionB = "penguin",
            correctOption = "dolphin",
            suffix = " is a smart marine mammal that breathes air and uses sound to communicate.",
            emoji = "🐬",
            promptHint = "yunus"
        ),
        InlineChoiceItem(
            prefix = "Poaching and trading rare wild animals without a permit is completely ",
            optionA = "illegal",
            optionB = "renewable",
            correctOption = "illegal",
            suffix = ".",
            emoji = "🚫",
            promptHint = "yasa dışı"
        ),
        InlineChoiceItem(
            prefix = "Smoke from car exhausts and factory chimneys leads to harmful ",
            optionA = "air pollution",
            optionB = "food source",
            correctOption = "air pollution",
            suffix = ".",
            emoji = "🏭",
            promptHint = "hava kirliliği"
        ),
        InlineChoiceItem(
            prefix = "Solar and wind power are clean sources of ",
            optionA = "renewable",
            optionB = "illegal",
            correctOption = "renewable",
            suffix = " energy.",
            emoji = "☀️",
            promptHint = "yenilenebilir"
        ),
        // Set 2
        InlineChoiceItem(
            prefix = "The thick white fur helps the ",
            optionA = "polar bear",
            optionB = "Asian elephant",
            correctOption = "polar bear",
            suffix = " stay warm in the freezing Arctic.",
            emoji = "🐻‍❄️",
            promptHint = "kutup ayısı"
        ),
        InlineChoiceItem(
            prefix = "Catching too many fish from the sea without letting them reproduce is ",
            optionA = "overfishing",
            optionB = "habitat loss",
            correctOption = "overfishing",
            suffix = ".",
            emoji = "🎣",
            promptHint = "aşırı balık avlama"
        ),
        InlineChoiceItem(
            prefix = "A flightless bird that swims gracefully in freezing waters is a ",
            optionA = "penguin",
            optionB = "whale",
            correctOption = "penguin",
            suffix = ".",
            emoji = "🐧",
            promptHint = "penguen"
        ),
        InlineChoiceItem(
            prefix = "A smart ape that lives in African forests and uses tools is the ",
            optionA = "chimpanzee",
            optionB = "tiger",
            correctOption = "chimpanzee",
            suffix = ".",
            emoji = "🐒",
            promptHint = "şempanze"
        ),
        InlineChoiceItem(
            prefix = "Deforestation and poaching seriously ",
            optionA = "threaten",
            optionB = "donate",
            correctOption = "threaten",
            suffix = " the lives of forest creatures.",
            emoji = "⚡",
            promptHint = "tehdit etmek"
        ),
        InlineChoiceItem(
            prefix = "Small animals often ",
            optionA = "hide",
            optionB = "breed",
            correctOption = "hide",
            suffix = " inside holes or under rocks when predators approach.",
            emoji = "🕳️",
            promptHint = "saklanmak"
        ),
        InlineChoiceItem(
            prefix = "A ",
            optionA = "grassland",
            optionB = "woodland",
            correctOption = "grassland",
            suffix = " is a dry area covered with open, low green plants and grasses.",
            emoji = "🌾",
            promptHint = "çayır / otlak"
        ),
        InlineChoiceItem(
            prefix = "The ",
            optionA = "great white shark",
            optionB = "sea turtle",
            correctOption = "great white shark",
            suffix = " is a massive ocean predator with sharp triangular teeth and a white belly.",
            emoji = "🦈",
            promptHint = "büyük beyaz köpekbalığı"
        ),
        InlineChoiceItem(
            prefix = "He decided to work as a ",
            optionA = "volunteer",
            optionB = "population",
            correctOption = "volunteer",
            suffix = " to clean up the polluted beach without getting paid.",
            emoji = "🙋",
            promptHint = "gönüllü"
        ),
        InlineChoiceItem(
            prefix = "Many endangered animals struggle for daily ",
            optionA = "survival",
            optionB = "shelter",
            correctOption = "survival",
            suffix = " due to human activities.",
            emoji = "🧗",
            promptHint = "hayatta kalma"
        )
    )

    // =========================================================================
    // 9. SINIF 7. TEMA: DEFINITIONS (All 50 Words)
    // =========================================================================
    val grade9Theme7Definitions: Map<String, String> = mapOf(
        "affect" to "to cause a change in someone or something",
        "air pollution" to "dirty or harmful things in the air that can hurt living things",
        "asian elephant" to "a large animal of Asia that have big ears and a long nose",
        "be at risk" to "to be in a bad or unsafe situation",
        "at risk" to "to be in a bad or unsafe situation",
        "breed" to "(of animals) to have babies",
        "cheetah" to "a big spotted cat that runs very fast",
        "chimpanzee" to "an animal with no tail that lives in forests and uses its hands",
        "dedicated" to "working hard at something because you care about it",
        "desert" to "a large, hot, dry area of land with very few plants",
        "disease" to "an illness",
        "dolphin" to "a smart sea animal with a long nose and a curved fin on its back",
        "donate" to "to give something, especially money, to those who need it",
        "existence" to "the state of being alive",
        "food source" to "something that animals or people eat to stay alive",
        "grassland" to "a large area of land with low, green plants",
        "great white shark" to "a very large ocean animal with a white belly and sharp teeth",
        "habitat loss" to "the disappearance of the natural home of animals or plants",
        "hide" to "to go to a place where no one can see you",
        "hunt" to "to go after animals to catch them",
        "illegal" to "not allowed by law",
        "jungle" to "a thick forest in a hot place with lots of plants and animals",
        "lessen" to "to make something smaller or weaker",
        "marine pollution" to "dirty or harmful things in the sea that can hurt living things",
        "need" to "to have to have something to live or do something",
        "ocean" to "one of the five main areas of sea",
        "overfishing" to "the act of catching too many fish so there are not enough left",
        "overhunting" to "the act of catching too many wild animals so there are fewer left",
        "panda" to "a large, black and white animal that lives in forests in China",
        "penguin" to "a large, black and white sea bird that swims and cannot fly",
        "polar bear" to "a large, white bear that lives in the Arctic",
        "population" to "the number of a species that lives in a particular area",
        "prevent" to "to stop something happening",
        "produce" to "to create something",
        "protect" to "to keep someone or something from danger or harm",
        "rainforest" to "a hot and wet area with tall trees, thick plants, and many animals",
        "reduce" to "to make something less",
        "renewable" to "that you can use again and again because nature makes more of it",
        "safety" to "the state of being away from harm or danger",
        "save" to "to take someone or something away from danger",
        "sea turtle" to "a large ocean animal with a hard shell and flippers for swimming",
        "shelter" to "a place that keeps an animal safe from weather or danger",
        "support" to "to agree with something and help it happen",
        "survival" to "the state of continuing to live, especially after a dangerous situation",
        "survive" to "to keep living after something hard or dangerous",
        "threaten" to "to be a danger to something",
        "tiger" to "a large wild cat that has yellow fur with black lines on it",
        "volunteer" to "someone who does work to help others without asking for money",
        "whale" to "a very large sea animal that breathes air and often sings underwater",
        "wildlife" to "animals and other living things that live freely in nature",
        "woodland" to "an area with many trees and plants but smaller than a forest"
    )

    // =========================================================================
    // 9. SINIF 8. TEMA: QUIZZES & TESTS (20 Questions - 2 Tests)
    // =========================================================================
    val grade9Theme8QuizQuestions: List<Grade8TestQuestion> = listOf(
        // Set 1 (Exercise 3: 10 questions)
        Grade8TestQuestion(
            id = "g9_t8_q1",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "1. A _____ film features high-speed car chases, explosions, and thrilling stunts.",
            optionA = "action",
            optionB = "documentary",
            optionC = "myth",
            optionD = "biographical",
            correctOption = "A",
            explanation = "Action (aksiyon filmi), yüksek tempolu kovalamacalar, patlamalar ve heyecan dolu sahneler içeren film türüdür.",
            illustrationEmoji = "🎬"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q2",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "2. The talented _____ won an award for her moving performance in the drama.",
            optionA = "actress",
            optionB = "discovery",
            optionC = "invention",
            optionD = "virtual reality",
            correctOption = "A",
            explanation = "Actress (aktris / kadın oyuncu), sinema veya tiyatroda rol alan kadın sanatçıdır.",
            illustrationEmoji = "🌟"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q3",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "3. A _____ is an educational film that presents real facts and information about nature or history.",
            optionA = "documentary",
            optionB = "horror",
            optionC = "cartoon",
            optionD = "musical",
            correctOption = "A",
            explanation = "Documentary (belgesel), doğa, tarih veya bilimsel konular hakkında gerçek bilgi ve görüntüler sunan eğitici yapımdır.",
            illustrationEmoji = "📽️"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q4",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "4. The characters in a _____ tell funny jokes and make the audience laugh continuously.",
            optionA = "comedy",
            optionB = "thriller",
            optionC = "detective film",
            optionD = "historical film",
            correctOption = "A",
            explanation = "Comedy (komedi), izleyicileri güldürmek amacıyla esprili diyalog ve neşeli olaylar barındıran türdür.",
            illustrationEmoji = "😂"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q5",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "5. An automated _____ arm on the assembly line welds car parts together with extreme precision.",
            optionA = "robotic",
            optionB = "optimistic",
            optionC = "horrific",
            optionD = "legendary",
            correctOption = "A",
            explanation = "Robotic (robotik), robotlarla veya otomatik mekanik sistemlerle ilgili olanı ifade eder.",
            illustrationEmoji = "🦾"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q6",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "6. A _____ investigates mysterious crime scenes and searches for fingerprints to catch criminals.",
            optionA = "detective film",
            optionB = "musical",
            optionC = "science fantasy",
            optionD = "cartoon",
            correctOption = "A",
            explanation = "Detective film (dedektif / polisiye filmi), ipuçlarını takip ederek suçları aydınlatan dedektif hikayeleridir.",
            illustrationEmoji = "🕵️"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q7",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "7. The telescope helped astronomers _____ an uncharted planet near a distant star.",
            optionA = "discover",
            optionB = "adapt",
            optionC = "invent",
            optionD = "control",
            correctOption = "A",
            explanation = "Discover (keşfetmek), daha önce bilinmeyen yeni bir yeri, nesneyi veya gerçeği bulmaktır.",
            illustrationEmoji = "🔭"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q8",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "8. Alexander the Great is a _____ figure remembered in history books across the world.",
            optionA = "legendary",
            optionB = "virtual",
            optionC = "robotic",
            optionD = "horrific",
            correctOption = "A",
            explanation = "Legendary (efsanevi), tarihte veya halk arasında çok büyük saygı ve hayranlıkla anılan kimseleri anlatır.",
            illustrationEmoji = "🏆"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q9",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "9. A film where martial artists showcase karate and kung fu techniques is a _____.",
            optionA = "martial arts film",
            optionB = "comedy",
            optionC = "documentary",
            optionD = "family film",
            correctOption = "A",
            explanation = "Martial arts film (dövüş sanatları filmi), karate, kung fu gibi dövüş sporlarının sergilendiği yapımdır.",
            illustrationEmoji = "🥋"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q10",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "10. The secret agent used a remote joystick to _____ the flying drone.",
            optionA = "control",
            optionB = "explore",
            optionC = "invent",
            optionD = "adapt",
            correctOption = "A",
            explanation = "Control (kontrol etmek / yönetmek), bir aracın veya cihazın istenilen şekilde çalışmasını ve yönlendirilmesini sağlamaktır.",
            illustrationEmoji = "🕹️"
        ),
        // Set 2 (Exercise 4: 10 questions)
        Grade8TestQuestion(
            id = "g9_t8_q11",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "11. A movie suitable for parents and children to enjoy together is a _____.",
            optionA = "family film",
            optionB = "horror",
            optionC = "thriller",
            optionD = "alien invasion",
            correctOption = "A",
            explanation = "Family film (aile filmi), her yaştan izleyicinin bir arada keyifle izleyebileceği yapımlardır.",
            illustrationEmoji = "👨‍👩‍👧‍👦"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q12",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "12. The scientists made an astonishing _____ when they uncovered ice beneath the surface of Mars.",
            optionA = "discovery",
            optionB = "crew",
            optionC = "musical",
            optionD = "comedy",
            correctOption = "A",
            explanation = "Discovery (keşif), yeni bir nesnenin, yerin veya bilimsel gerçeğin ortaya çıkarılması sürecidir.",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q13",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "13. A dark and spooky _____ film is designed to scare the audience with ghosts and jump scares.",
            optionA = "horror",
            optionB = "family film",
            optionC = "cartoon",
            optionD = "musical",
            correctOption = "A",
            explanation = "Horror (korku filmi), izleyicide korku ve gerilim duygusu uyandırmak için kurgulanan ürkütücü filmlerdir.",
            illustrationEmoji = "👻"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q14",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "14. The plot contains an unsolved _____ that keeps viewers guessing until the very end.",
            optionA = "mystery",
            optionB = "actor",
            optionC = "robot",
            optionD = "cartoon",
            correctOption = "A",
            explanation = "Mystery (gizem), açıklanması gereken esrarengiz olayları ve sürpriz sonları konu alır.",
            illustrationEmoji = "🔍"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q15",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "15. The hero embarked on a _____ journey across continents that lasted over ten years.",
            optionA = "epic",
            optionB = "robotic",
            optionC = "virtual",
            optionD = "artificial",
            correctOption = "A",
            explanation = "Epic (destansı / epik), uzun, zorlu ve kahramanlık dolu yolculukları veya hikayeleri tanımlar.",
            illustrationEmoji = "🌌"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q16",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "16. A fast-paced suspenseful _____ keeps the audience on the edge of their seats with intense tension.",
            optionA = "thriller",
            optionB = "cartoon",
            optionC = "musical",
            optionD = "family film",
            correctOption = "A",
            explanation = "Thriller (gerilim filmi), yüksek tansiyon ve merak unsurlarıyla izleyiciyi ekran başında soluksuz bırakan türdür.",
            illustrationEmoji = "⚡"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q17",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "17. The spacecraft was launched to perform deep _____ beyond our solar system.",
            optionA = "space explorations",
            optionB = "cartoons",
            optionC = "comedies",
            optionD = "myths",
            correctOption = "A",
            explanation = "Space explorations (uzay keşifleri), güneş sistemi ve ötesindeki derin uzayı araştırma görevleridir.",
            illustrationEmoji = "🛰️"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q18",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "18. Rapid _____ advancements have completely changed the way people communicate and work.",
            optionA = "technological",
            optionB = "horrific",
            optionC = "biographical",
            optionD = "legendary",
            correctOption = "A",
            explanation = "Technological (teknolojik), modern cihazlar, makineler ve bilimsel yöntemlerle ilgili olan yeniliklerdir.",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q19",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "19. Climate change is a _____ challenge that requires every nation on Earth to cooperate.",
            optionA = "global",
            optionB = "virtual",
            optionC = "robotic",
            optionD = "horrific",
            correctOption = "A",
            explanation = "Global (küresel / dünya çapında), tüm dünyayı ve dünya üzerindeki bütün ulusları ilgilendiren durumdur.",
            illustrationEmoji = "🌐"
        ),
        Grade8TestQuestion(
            id = "g9_t8_q20",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "20. The brave team completed a dangerous _____ mission to protect the Earth from an asteroid.",
            optionA = "world-saving",
            optionB = "robotic",
            optionC = "artificial",
            optionD = "biographical",
            correctOption = "A",
            explanation = "World-saving (dünyayı kurtaran), dünyayı büyük bir felaketten veya tehditten kurtarmayı amaçlayan eylemdir.",
            illustrationEmoji = "🌍"
        )
    )

    val grade9Theme8Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Cinema Genres & Film Production",
            description = "Sinema Türleri ve Film Yapımı Testi (10 Soru)",
            questions = grade9Theme8QuizQuestions.take(10)
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Future Technology & Space",
            description = "Gelecek Teknolojileri ve Uzay Testi (10 Soru)",
            questions = grade9Theme8QuizQuestions.drop(10)
        )
    )

    // =========================================================================
    // 9. SINIF 8. TEMA: FILL IN THE BLANKS (2 Exercises x 10 Sentences)
    // =========================================================================

    // Exercise 1: adventure – artificial – cartoon – director – discover – futuristic – invent – optimistic – robot – superhero
    val grade9Theme8Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Science, Media & Inventions",
        wordBank = listOf("adventure", "artificial", "cartoon", "director", "discover", "futuristic", "invent", "optimistic", "robot", "superhero"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t8_ex1_s1",
                label = "1.",
                beforeBlank = "An autonomous factory ",
                afterBlank = " can assemble machines much faster than humans.",
                correctAnswer = "robot",
                hintTr = "robot",
                emoji = "🤖"
            ),
            BlankFillItem(
                id = "g9_t8_ex1_s2",
                label = "2.",
                beforeBlank = "The award-winning ",
                afterBlank = " instructed the cast where to stand during filming.",
                correctAnswer = "director",
                hintTr = "yönetmen",
                emoji = "🎬"
            ),
            BlankFillItem(
                id = "g9_t8_ex1_s3",
                label = "3.",
                beforeBlank = "He wants to ",
                afterBlank = " a new kind of battery that charges in five seconds.",
                correctAnswer = "invent",
                hintTr = "icat etmek",
                emoji = "⚙️"
            ),
            BlankFillItem(
                id = "g9_t8_ex1_s4",
                label = "4.",
                beforeBlank = "She watched an animated ",
                afterBlank = " featuring a cheerful talking rabbit.",
                correctAnswer = "cartoon",
                hintTr = "çizgi film",
                emoji = "🎨"
            ),
            BlankFillItem(
                id = "g9_t8_ex1_s5",
                label = "5.",
                beforeBlank = "Scientists hope to ",
                afterBlank = " signs of microscopic life in frozen Martian soil.",
                correctAnswer = "discover",
                hintTr = "keşfetmek",
                emoji = "🔭"
            ),
            BlankFillItem(
                id = "g9_t8_ex1_s6",
                label = "6.",
                beforeBlank = "A brave ",
                afterBlank = " wearing a cape flew across the city to stop the runaway train.",
                correctAnswer = "superhero",
                hintTr = "süper kahraman",
                emoji = "🦸"
            ),
            BlankFillItem(
                id = "g9_t8_ex1_s7",
                label = "7.",
                beforeBlank = "The novel describes a ",
                afterBlank = " society where citizens travel exclusively in flying pods.",
                correctAnswer = "futuristic",
                hintTr = "fütüristik",
                emoji = "🏙️"
            ),
            BlankFillItem(
                id = "g9_t8_ex1_s8",
                label = "8.",
                beforeBlank = "He has an ",
                afterBlank = " attitude and always expects positive outcomes in difficult situations.",
                correctAnswer = "optimistic",
                hintTr = "iyimser",
                emoji = "🌈"
            ),
            BlankFillItem(
                id = "g9_t8_ex1_s9",
                label = "9.",
                beforeBlank = "The explorers set out on a daring jungle ",
                afterBlank = " in search of a hidden golden temple.",
                correctAnswer = "adventure",
                hintTr = "macera",
                emoji = "🚀"
            ),
            BlankFillItem(
                id = "g9_t8_ex1_s10",
                label = "10.",
                beforeBlank = "The robot uses an ",
                afterBlank = " brain powered by neural networks to recognize human faces.",
                correctAnswer = "artificial",
                hintTr = "yapay / suni",
                emoji = "🤖"
            )
        )
    )

    // Exercise 2: alien invasion – crew – documentary – explore – horrific – legendary – musical – survival – time travel – virtual reality
    val grade9Theme8Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Film Themes & Exploration",
        wordBank = listOf("alien invasion", "crew", "documentary", "explore", "horrific", "legendary", "musical", "survival", "time travel", "virtual reality"),
        sentences = listOf(
            BlankFillItem(
                id = "g9_t8_ex2_s1",
                label = "1.",
                beforeBlank = "The film ",
                afterBlank = " packed up all their cameras, microphones, and lighting equipment after sunset.",
                correctAnswer = "crew",
                hintTr = "çekim ekibi",
                emoji = "🎥"
            ),
            BlankFillItem(
                id = "g9_t8_ex2_s2",
                label = "2.",
                beforeBlank = "We put on a modern ",
                afterBlank = " headset to walk through a three-dimensional model of ancient Rome.",
                correctAnswer = "virtual reality",
                hintTr = "sanal gerçeklik (VR)",
                emoji = "🕶️"
            ),
            BlankFillItem(
                id = "g9_t8_ex2_s3",
                label = "3.",
                beforeBlank = "We watched a fascinating nature ",
                afterBlank = " that showed how wolves hunt in the Arctic winter.",
                correctAnswer = "documentary",
                hintTr = "belgesel",
                emoji = "📽️"
            ),
            BlankFillItem(
                id = "g9_t8_ex2_s4",
                label = "4.",
                beforeBlank = "The actors burst into song during the grand final scene of the stage ",
                afterBlank = ".",
                correctAnswer = "musical",
                hintTr = "müzikal",
                emoji = "🎵"
            ),
            BlankFillItem(
                id = "g9_t8_ex2_s5",
                label = "5.",
                beforeBlank = "The heroes built a chrome machine to test ",
                afterBlank = " and witness historical events in person.",
                correctAnswer = "time travel",
                hintTr = "zamanda yolculuk",
                emoji = "⏳"
            ),
            BlankFillItem(
                id = "g9_t8_ex2_s6",
                label = "6.",
                beforeBlank = "A fleet of flying saucers darkened the sky during the terrifying ",
                afterBlank = ".",
                correctAnswer = "alien invasion",
                hintTr = "uzaylı istilası",
                emoji = "🛸"
            ),
            BlankFillItem(
                id = "g9_t8_ex2_s7",
                label = "7.",
                beforeBlank = "Deep-sea divers use submersibles to ",
                afterBlank = " the cold and dark ocean trenches.",
                correctAnswer = "explore",
                hintTr = "keşfe çıkmak / araştırmak",
                emoji = "👨‍🚀"
            ),
            BlankFillItem(
                id = "g9_t8_ex2_s8",
                label = "8.",
                beforeBlank = "The fire caused ",
                afterBlank = " damage to the old theatre, shocking everyone in the city.",
                correctAnswer = "horrific",
                hintTr = "korkunç / dehşet verici",
                emoji = "😱"
            ),
            BlankFillItem(
                id = "g9_t8_ex2_s9",
                label = "9.",
                beforeBlank = "King Arthur is a ",
                afterBlank = " hero whose tales have been told for centuries.",
                correctAnswer = "legendary",
                hintTr = "efsanevi",
                emoji = "🏆"
            ),
            BlankFillItem(
                id = "g9_t8_ex2_s10",
                label = "10.",
                beforeBlank = "Desert training teaches soldiers basic ",
                afterBlank = " skills like finding water and building shelters.",
                correctAnswer = "survival",
                hintTr = "hayatta kalma",
                emoji = "🧗"
            )
        )
    )

    // =========================================================================
    // 9. SINIF 8. TEMA: INLINE CHOICES (Choose the Right Word - 20 Items)
    // =========================================================================
    val grade9Theme8InlineChoices: List<InlineChoiceItem> = listOf(
        // Set 1
        InlineChoiceItem(
            prefix = "A movie about futuristic space travel and advanced laser technology is called a ",
            optionA = "science fiction",
            optionB = "documentary",
            correctOption = "science fiction",
            suffix = ".",
            emoji = "🚀",
            promptHint = "bilim kurgu"
        ),
        InlineChoiceItem(
            prefix = "The famous ",
            optionA = "director",
            optionB = "robot",
            correctOption = "director",
            suffix = " directed the actors and explained each scene on the film set.",
            emoji = "🎬",
            promptHint = "yönetmen"
        ),
        InlineChoiceItem(
            prefix = "Wearing a special headset allows you to enter an interactive ",
            optionA = "virtual reality",
            optionB = "crew",
            correctOption = "virtual reality",
            suffix = " world.",
            emoji = "🕶️",
            promptHint = "sanal gerçeklik"
        ),
        InlineChoiceItem(
            prefix = "The brilliant scientist worked day and night to ",
            optionA = "invent",
            optionB = "adapt",
            correctOption = "invent",
            suffix = " a machine that purifies water.",
            emoji = "⚙️",
            promptHint = "icat etmek"
        ),
        InlineChoiceItem(
            prefix = "Humans must learn to ",
            optionA = "adapt",
            optionB = "discover",
            correctOption = "adapt",
            suffix = " to changing climate conditions on new planets.",
            emoji = "🧬",
            promptHint = "uyum sağlamak"
        ),
        InlineChoiceItem(
            prefix = "We put on 3D glasses to enjoy an exciting animated ",
            optionA = "cartoon",
            optionB = "historical film",
            correctOption = "cartoon",
            suffix = " about talking animals.",
            emoji = "🎨",
            promptHint = "çizgi film"
        ),
        InlineChoiceItem(
            prefix = "A ",
            optionA = "superhero",
            optionB = "crew",
            correctOption = "superhero",
            suffix = " has incredible superpowers and fights against dangerous villains to save the city.",
            emoji = "🦸",
            promptHint = "süper kahraman"
        ),
        InlineChoiceItem(
            prefix = "The heroes used a secret device to jump two hundred years into the future via ",
            optionA = "time travel",
            optionB = "myth",
            correctOption = "time travel",
            suffix = ".",
            emoji = "⏳",
            promptHint = "zamanda yolculuk"
        ),
        InlineChoiceItem(
            prefix = "Modern smartphones rely heavily on ",
            optionA = "artificial",
            optionB = "global",
            correctOption = "artificial",
            suffix = " intelligence to organize photos and voice commands.",
            emoji = "🤖",
            promptHint = "yapay"
        ),
        InlineChoiceItem(
            prefix = "The entire camera and lighting ",
            optionA = "crew",
            optionB = "actress",
            correctOption = "crew",
            suffix = " worked for twelve hours to finish the movie scene.",
            emoji = "🎥",
            promptHint = "çekim ekibi"
        ),
        // Set 2
        InlineChoiceItem(
            prefix = "An ",
            optionA = "alien invasion",
            optionB = "action",
            correctOption = "alien invasion",
            suffix = " attacks our planet with flying saucers in this classic alien movie.",
            emoji = "🛸",
            promptHint = "uzaylı istilası"
        ),
        InlineChoiceItem(
            prefix = "A ",
            optionA = "biographical",
            optionB = "comedy",
            correctOption = "biographical",
            suffix = " tells the real-life biography of an inspiring historical figure.",
            emoji = "📖",
            promptHint = "biyografik"
        ),
        InlineChoiceItem(
            prefix = "Astronauts board the spaceship to ",
            optionA = "explore",
            optionB = "invent",
            correctOption = "explore",
            suffix = " distant star systems and uncharted planets.",
            emoji = "👨‍🚀",
            promptHint = "keşfe çıkmak"
        ),
        InlineChoiceItem(
            prefix = "This city has flying cars and floating houses, giving it a completely ",
            optionA = "futuristic",
            optionB = "ancient",
            correctOption = "futuristic",
            suffix = " look.",
            emoji = "🏙️",
            promptHint = "fütüristik"
        ),
        InlineChoiceItem(
            prefix = "The movie had a terrifying monster and gruesome scenes that were truly ",
            optionA = "horrific",
            optionB = "optimistic",
            correctOption = "horrific",
            suffix = ".",
            emoji = "😱",
            promptHint = "korkunç"
        ),
        InlineChoiceItem(
            prefix = "Characters suddenly break into beautiful songs and dance routines in a ",
            optionA = "musical",
            optionB = "thriller",
            correctOption = "musical",
            suffix = ".",
            emoji = "🎵",
            promptHint = "müzikal"
        ),
        InlineChoiceItem(
            prefix = "A story about flying dragons and magic swords is a traditional cultural ",
            optionA = "myth",
            optionB = "robot",
            correctOption = "myth",
            suffix = ".",
            emoji = "⚡",
            promptHint = "mit / efsane"
        ),
        InlineChoiceItem(
            prefix = "The smart boy is so ",
            optionA = "intelligent",
            optionB = "horrific",
            correctOption = "intelligent",
            suffix = " that he easily solves complex math riddles in seconds.",
            emoji = "🧠",
            promptHint = "akıllı / zeki"
        ),
        InlineChoiceItem(
            prefix = "He stays completely ",
            optionA = "optimistic",
            optionB = "robotic",
            correctOption = "optimistic",
            suffix = " and believes that tomorrow will bring good news.",
            emoji = "🌈",
            promptHint = "iyimser"
        ),
        InlineChoiceItem(
            prefix = "The dramatic movie focused on the difficult desert ",
            optionA = "survival",
            optionB = "comedy",
            correctOption = "survival",
            suffix = " of three stranded pilots.",
            emoji = "🧗",
            promptHint = "hayatta kalma"
        )
    )

    // =========================================================================
    // 9. SINIF 8. TEMA: DEFINITIONS (All 50 Words)
    // =========================================================================
    val grade9Theme8Definitions: Map<String, String> = mapOf(
        "action" to "a type of film with lots of exciting events",
        "actor" to "a man who plays a character in a film or play",
        "actress" to "a woman who plays a character in a film or play",
        "adapt" to "to change to fit a new place, time, or conditions",
        "adventure" to "a film with exciting journeys, action, and new experiences",
        "alien invasion" to "a film where aliens attack Earth and people try to stop them",
        "artificial" to "made or produced by people, not natural",
        "biographical" to "a film that tells the story of a real person",
        "cartoon" to "a film made with drawings or animation instead of real people",
        "comedy" to "a film or play with funny characters and a happy ending",
        "control" to "to make something work in the desired way",
        "crew" to "a group of people who work together on a film or TV show",
        "detective film" to "a film where a detective finds clues and solves crimes",
        "director" to "a person who tells actors how to act in a movie or play",
        "discover" to "to find something new or unknown",
        "discovery" to "the process of finding a new fact, an object, or a place",
        "documentary" to "a film that gives facts and information about a subject",
        "epic" to "about a long journey with many challenges",
        "explore" to "to travel to new places to learn about them",
        "family film" to "a film with fun stories for people of all ages",
        "film" to "a story told with moving pictures and sound on a screen",
        "futuristic" to "something that shows what life could be like in the future",
        "global" to "relating to the whole world",
        "historical film" to "a type of film about people and events in the past",
        "horrific" to "extremely bad and making you feel shocked or frightened",
        "horror" to "a film with frightening scenes and scary characters",
        "intelligent" to "able to learn and understand things easily",
        "invent" to "to create something new",
        "invention" to "something newly designed or created",
        "legendary" to "very famous and admired or spoken about",
        "martial arts film" to "a film where characters fight using skills like karate or kung fu",
        "musical" to "a film where characters sing songs to tell the story",
        "mystery" to "a film or story with a surprise ending that explains strange events",
        "myth" to "something that many people believe but that does not exist",
        "optimistic" to "hoping or believing that good things will happen in the future",
        "robot" to "a film about machines that think or act like humans",
        "robotic" to "related to robots or like a robot",
        "romantic film" to "a film about romance and emotions between characters",
        "science fantasy" to "a type of film that combines science fiction and fantasy elements",
        "science fiction" to "a film with imaginary future, science, and technology",
        "space adventure" to "a film where heroes explore space and face dangers",
        "space explorations" to "a film about traveling in space to find new places or life",
        "superhero" to "a film with heroes who have special powers and fight against evil",
        "survival" to "the act of staying alive in a difficult or dangerous situation",
        "technological" to "related to modern machines, tools, or methods",
        "thriller" to "a film that has an exciting and frightening story",
        "time travel" to "a type of film where heroes go back or forward in time",
        "virtual" to "existing or happening on a screen, not in a real place",
        "virtual reality" to "a computer-made world that feels real to see and experience",
        "world-saving" to "aiming to make the world a better and safer place"
    )

    // =========================================================================
    // 10. SINIF 1. TEMA: QUIZZES & TESTS (20 Questions - 2 Tests)
    // =========================================================================
    val grade10Theme1QuizQuestions: List<Grade8TestQuestion> = listOf(
        // Set 1 (Exercise 3: 10 questions)
        Grade8TestQuestion(
            id = "g10_t1_q1",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "1. Students who want to learn computer programming and build mobile apps should join the _____.",
            optionA = "coding club",
            optionB = "canteen",
            optionC = "locker room",
            optionD = "courtyard",
            correctOption = "A",
            explanation = "Coding club (kodlama / yazılım kulübü), öğrencilerin bilgisayar programlama ve uygulama geliştirme öğrendiği kulüptür.",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q2",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "2. During lunch break, students gather in the school _____ to enjoy hot meals and healthy snacks.",
            optionA = "canteen",
            optionB = "tennis court",
            optionC = "prayer room",
            optionD = "diploma",
            correctOption = "A",
            explanation = "Canteen (kantin / yemekhane), okulda öğrencilerin ve öğretmenlerin yemek yediği ve dinlendiği alandır.",
            illustrationEmoji = "🥪"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q3",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "3. Before the gym class begins, athletes change into their sports trainers inside the _____.",
            optionA = "locker room",
            optionB = "staffroom",
            optionC = "art club",
            optionD = "presentation",
            correctOption = "A",
            explanation = "Locker room (soyunma odası), öğrencilerin beden eğitimi dersi öncesi spor kıyafetlerini giydiği odadır.",
            illustrationEmoji = "🚪"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q4",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "4. The teacher prepared a quick five-question _____ to review the new vocabulary words.",
            optionA = "quiz",
            optionB = "sculpture",
            optionC = "badminton",
            optionD = "courtyard",
            correctOption = "A",
            explanation = "Quiz (kısa sınav), ders başında veya sonunda öğrenilenleri kontrol etmek için yapılan pratik testtir.",
            illustrationEmoji = "📋"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q5",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "5. Doing deep breathing exercises before an exam can help students manage severe _____.",
            optionA = "anxiety",
            optionB = "qualification",
            optionC = "diploma",
            optionD = "literature",
            correctOption = "A",
            explanation = "Anxiety (kaygı / endişe), sınav öncesi veya stresli durumlarda yaşanan tedirginlik hissidir.",
            illustrationEmoji = "😰"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q6",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "6. A person who always insists on complete accuracy and refuses to accept mistakes is a _____.",
            optionA = "perfectionist",
            optionB = "primary school",
            optionC = "volleyball",
            optionD = "staffroom",
            correctOption = "A",
            explanation = "Perfectionist (mükemmeliyetçi), her şeyin hatasız ve kusursuz olmasını arzu eden kimsedir.",
            illustrationEmoji = "🔍"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q7",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "7. Students wore safety goggles while conducting chemical experiments during _____.",
            optionA = "laboratory work",
            optionB = "nursery",
            optionC = "rugby",
            optionD = "chess club",
            correctOption = "A",
            explanation = "Laboratory work (laboratuvar çalışması), fen derslerinde bilimsel araç ve gereçlerle yapılan uygulamalı çalışmalardır.",
            illustrationEmoji = "🔬"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q8",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "8. Teachers meet, plan lessons, and grade exam papers together in the quiet _____.",
            optionA = "staffroom",
            optionB = "basketball court",
            optionC = "badminton",
            optionD = "food technology room",
            correctOption = "A",
            explanation = "Staffroom (öğretmenler odası), öğretmenlerin ders aralarında dinlendiği ve çalışma yaptığı ortak alandır.",
            illustrationEmoji = "☕"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q9",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "9. Joining the school debate team or musical band is an enriching _____.",
            optionA = "extracurricular activity",
            optionB = "educational system",
            optionC = "lower secondary school",
            optionD = "year group",
            correctOption = "A",
            explanation = "Extracurricular activity (müfredat dışı / ders dışı etkinlik), ders programı dışında yapılan sosyal veya sportif faaliyetlerdir.",
            illustrationEmoji = "🎭"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q10",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "10. In the school _____, members study grandmaster moves and practice checkmating opponents.",
            optionA = "chess club",
            optionB = "prayer room",
            optionC = "sculpture",
            optionD = "tennis court",
            correctOption = "A",
            explanation = "Chess club (satranç kulübü), satranç oyun taktikleri ve hamle analizlerinin yapıldığı kulüptür.",
            illustrationEmoji = "♟️"
        ),
        // Set 2 (Exercise 4: 10 questions)
        Grade8TestQuestion(
            id = "g10_t1_q11",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "11. After completing all university requirements, students proudly walk across the stage to _____.",
            optionA = "graduate",
            optionB = "succeed",
            optionC = "classwork",
            optionD = "sculpture",
            correctOption = "A",
            explanation = "Graduate (mezun olmak), eğitim programını başarıyla bitirip diploma almaya hak kazanmaktır.",
            illustrationEmoji = "🎓"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q12",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "12. In order to teach at a school, candidates must earn an accredited academic _____.",
            optionA = "qualification",
            optionB = "courtyard",
            optionC = "gymnastics",
            optionD = "volleyball",
            correctOption = "A",
            explanation = "Qualification (yeterlilik / diploma-sertifika), bir mesleği icra edebilmek için gereken resmi yeterliliktir.",
            illustrationEmoji = "📑"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q13",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "13. In Turkey, primary education is followed by four years of _____ before high school.",
            optionA = "lower secondary school",
            optionB = "nursery",
            optionC = "upper secondary school",
            optionD = "staffroom",
            correctOption = "A",
            explanation = "Lower secondary school (ortaokul), ilkokuldan sonra ve liseden önce gelen 4 yıllık eğitim kademesidir.",
            illustrationEmoji = "🎒"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q14",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "14. Athletes train their balance, strength, and flexibility on floor mats during _____ practice.",
            optionA = "gymnastics",
            optionB = "literature",
            optionC = "coding club",
            optionD = "canteen",
            correctOption = "A",
            explanation = "Gymnastics (jimnastik), denge, esneklik ve çeviklik geliştiren jimnastik sporudur.",
            illustrationEmoji = "🤸"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q15",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "15. A sport where players pass an oval ball backwards and tackle each other to score points is _____.",
            optionA = "rugby",
            optionB = "badminton",
            optionC = "gymnastics",
            optionD = "chess club",
            correctOption = "A",
            explanation = "Rugby (ragbi), oval biçimli topla oynanan ve elle geriye pas verilen temaslı bir spordur.",
            illustrationEmoji = "🏉"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q16",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "16. In the visual arts studio, the student molded wet clay to produce an impressive horse _____.",
            optionA = "sculpture",
            optionB = "presentation",
            optionC = "diploma",
            optionD = "anxiety",
            correctOption = "A",
            explanation = "Sculpture (heykel / heykeltıraşlık), taş, kil veya ahşaptan yapılan üç boyutlu sanat yapıtıdır.",
            illustrationEmoji = "🗿"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q17",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "17. Practicing effective _____ enables students to finish their projects without last-minute stress.",
            optionA = "time management",
            optionB = "prayer room",
            optionC = "primary school",
            optionD = "basketball court",
            correctOption = "A",
            explanation = "Time management (zaman yönetimi), zamanı planlı ve verimli kullanarak hedeflere ulaşma yetisidir.",
            illustrationEmoji = "⏰"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q18",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "18. A school financed by parents' tuition fees rather than governmental funding is a _____.",
            optionA = "private school",
            optionB = "boarding school",
            optionC = "staffroom",
            optionD = "courtyard",
            correctOption = "A",
            explanation = "Private school (özel okul), devlet bütçesi yerine öğrenci öğrenim ücretleriyle finanse edilen okuldur.",
            illustrationEmoji = "🏢"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q19",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "19. Two teams jump and spike the ball over a tall net using only their hands and arms in _____.",
            optionA = "volleyball",
            optionB = "rugby",
            optionC = "quiz",
            optionD = "literature",
            correctOption = "A",
            explanation = "Volleyball (voleybol), yüksek file üzerinden topun elle paslaşarak karşı sahaya geçirildiği oyundur.",
            illustrationEmoji = "🏐"
        ),
        Grade8TestQuestion(
            id = "g10_t1_q20",
            unitTitle = "Theme 1: School Life & Education",
            questionText = "20. Upon finishing upper secondary school, every graduate receives an official graduation _____.",
            optionA = "diploma",
            optionB = "anxious",
            optionC = "badminton",
            optionD = "courtyard",
            correctOption = "A",
            explanation = "Diploma (diploma), mezuniyeti onaylayan resmi belgedir.",
            illustrationEmoji = "📜"
        )
    )

    val grade10Theme1Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: School Facilities, Clubs & Daily Life",
            description = "Okul Alanları, Kulüpler ve Günlük Yaşam Testi (10 Soru)",
            questions = grade10Theme1QuizQuestions.take(10)
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Academic Systems, Sports & Education",
            description = "Eğitim Sistemi, Spor Dalları ve Akademik Yaşam Testi (10 Soru)",
            questions = grade10Theme1QuizQuestions.drop(10)
        )
    )

    // =========================================================================
    // 10. SINIF 1. TEMA: FILL IN THE BLANKS (2 Exercises x 10 Sentences)
    // =========================================================================

    // Exercise 1: anxious – badminton – boarding school – classwork – coding club – courtyard – diploma – extracurricular activity – food technology room – graduate
    val grade10Theme1Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: School Facilities, Clubs & Graduation",
        wordBank = listOf("anxious", "badminton", "boarding school", "classwork", "coding club", "courtyard", "diploma", "extracurricular activity", "food technology room", "graduate"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t1_ex1_s1",
                label = "1.",
                beforeBlank = "He felt extremely ",
                afterBlank = " before delivering his project presentation to the auditorium.",
                correctAnswer = "anxious",
                hintTr = "endişeli / kaygılı",
                emoji = "😟"
            ),
            BlankFillItem(
                id = "g10_t1_ex1_s2",
                label = "2.",
                beforeBlank = "They played an energetic doubles match with rackets on the indoor ",
                afterBlank = " court.",
                correctAnswer = "badminton",
                hintTr = "badminton",
                emoji = "🏸"
            ),
            BlankFillItem(
                id = "g10_t1_ex1_s3",
                label = "3.",
                beforeBlank = "Because his family lived abroad, he stayed in a dormitory at a ",
                afterBlank = ".",
                correctAnswer = "boarding school",
                hintTr = "yatılı okul",
                emoji = "🏫"
            ),
            BlankFillItem(
                id = "g10_t1_ex1_s4",
                label = "4.",
                beforeBlank = "Students opened their notebooks and promptly finished the assigned ",
                afterBlank = ".",
                correctAnswer = "classwork",
                hintTr = "sınıf içi çalışma",
                emoji = "📝"
            ),
            BlankFillItem(
                id = "g10_t1_ex1_s5",
                label = "5.",
                beforeBlank = "She joined the school ",
                afterBlank = " to learn Python and create exciting computer games.",
                correctAnswer = "coding club",
                hintTr = "kodlama / yazılım kulübü",
                emoji = "💻"
            ),
            BlankFillItem(
                id = "g10_t1_ex1_s6",
                label = "6.",
                beforeBlank = "Dozens of pupils gathered in the paved open ",
                afterBlank = " to socialize between classes.",
                correctAnswer = "courtyard",
                hintTr = "avlu",
                emoji = "🏛️"
            ),
            BlankFillItem(
                id = "g10_t1_ex1_s7",
                label = "7.",
                beforeBlank = "She proudly framed her high school ",
                afterBlank = " and displayed it in her room.",
                correctAnswer = "diploma",
                hintTr = "diploma",
                emoji = "📜"
            ),
            BlankFillItem(
                id = "g10_t1_ex1_s8",
                label = "8.",
                beforeBlank = "Playing in the brass orchestra is a popular ",
                afterBlank = " among high schoolers.",
                correctAnswer = "extracurricular activity",
                hintTr = "müfredat dışı / ders dışı etkinlik",
                emoji = "🎭"
            ),
            BlankFillItem(
                id = "g10_t1_ex1_s9",
                label = "9.",
                beforeBlank = "Students put on aprons to prepare pasta recipes in the modern ",
                afterBlank = ".",
                correctAnswer = "food technology room",
                hintTr = "yemek teknolojisi / mutfak atölyesi odası",
                emoji = "🍳"
            ),
            BlankFillItem(
                id = "g10_t1_ex1_s10",
                label = "10.",
                beforeBlank = "Hardworking pupils are eager to ",
                afterBlank = " with top academic honors this June.",
                correctAnswer = "graduate",
                hintTr = "mezun olmak",
                emoji = "🎓"
            )
        )
    )

    // Exercise 2: gymnastics – laboratory work – literature – locker room – perfectionist – presentation – qualification – staffroom – time management – volunteering club
    val grade10Theme1Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Academic Life, Skills & Facilities",
        wordBank = listOf("gymnastics", "laboratory work", "literature", "locker room", "perfectionist", "presentation", "qualification", "staffroom", "time management", "volunteering club"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t1_ex2_s1",
                label = "1.",
                beforeBlank = "Practicing ",
                afterBlank = " builds bodily flexibility, balance, and core physical strength.",
                correctAnswer = "gymnastics",
                hintTr = "jimnastik",
                emoji = "🤸"
            ),
            BlankFillItem(
                id = "g10_t1_ex2_s2",
                label = "2.",
                beforeBlank = "Students wore white coats and safety goggles during biology ",
                afterBlank = ".",
                correctAnswer = "laboratory work",
                hintTr = "laboratuvar çalışması",
                emoji = "🔬"
            ),
            BlankFillItem(
                id = "g10_t1_ex2_s3",
                label = "3.",
                beforeBlank = "In our world ",
                afterBlank = " class, we explored celebrated theatrical plays by Shakespeare.",
                correctAnswer = "literature",
                hintTr = "edebiyat",
                emoji = "📚"
            ),
            BlankFillItem(
                id = "g10_t1_ex2_s4",
                label = "4.",
                beforeBlank = "The football players stored their bags and changed into jerseys in the ",
                afterBlank = ".",
                correctAnswer = "locker room",
                hintTr = "soyunma odası",
                emoji = "🚪"
            ),
            BlankFillItem(
                id = "g10_t1_ex2_s5",
                label = "5.",
                beforeBlank = "Being a meticulous ",
                afterBlank = ", he spent hours proofreading every paragraph of his essay.",
                correctAnswer = "perfectionist",
                hintTr = "mükemmeliyetçi",
                emoji = "🔍"
            ),
            BlankFillItem(
                id = "g10_t1_ex2_s6",
                label = "6.",
                beforeBlank = "Zeynep prepared interactive slides for her science ",
                afterBlank = " in front of the class.",
                correctAnswer = "presentation",
                hintTr = "sunum",
                emoji = "📊"
            ),
            BlankFillItem(
                id = "g10_t1_ex2_s7",
                label = "7.",
                beforeBlank = "Teaching candidates must earn an accredited academic ",
                afterBlank = " before employment.",
                correctAnswer = "qualification",
                hintTr = "yeterlilik / diploma-sertifika",
                emoji = "📑"
            ),
            BlankFillItem(
                id = "g10_t1_ex2_s8",
                label = "8.",
                beforeBlank = "Teachers relaxed with warm tea and discussed exam papers in the quiet ",
                afterBlank = ".",
                correctAnswer = "staffroom",
                hintTr = "öğretmenler odası",
                emoji = "☕"
            ),
            BlankFillItem(
                id = "g10_t1_ex2_s9",
                label = "9.",
                beforeBlank = "Developing reliable ",
                afterBlank = " enables students to balance studies and leisure without anxiety.",
                correctAnswer = "time management",
                hintTr = "zaman yönetimi",
                emoji = "⏰"
            ),
            BlankFillItem(
                id = "g10_t1_ex2_s10",
                label = "10.",
                beforeBlank = "Students who care about society joined the ",
                afterBlank = " to support local animal shelters.",
                correctAnswer = "volunteering club",
                hintTr = "gönüllülük kulübü",
                emoji = "🤝"
            )
        )
    )

    // =========================================================================
    // 10. SINIF 1. TEMA: INLINE CHOICES (Choose the Right Word - 20 Items)
    // =========================================================================
    val grade10Theme1InlineChoices: List<InlineChoiceItem> = listOf(
        // Set 1
        InlineChoiceItem(
            prefix = "Students who enjoy sketching with charcoal and painting portraits join the ",
            optionA = "art club",
            optionB = "locker room",
            correctOption = "art club",
            suffix = ".",
            emoji = "🎨",
            promptHint = "resim / sanat kulübü"
        ),
        InlineChoiceItem(
            prefix = "During the midday break, students buy warm lunch and mineral water at the school ",
            optionA = "canteen",
            optionB = "tennis court",
            correctOption = "canteen",
            suffix = ".",
            emoji = "🥪",
            promptHint = "kantin / yemekhane"
        ),
        InlineChoiceItem(
            prefix = "Mindfulness breathing can help reduce test-day ",
            optionA = "anxiety",
            optionB = "diploma",
            correctOption = "anxiety",
            suffix = " before final exams.",
            emoji = "😰",
            promptHint = "kaygı / endişe"
        ),
        InlineChoiceItem(
            prefix = "The varsity team practiced three-point shots on the polished wooden ",
            optionA = "basketball court",
            optionB = "staffroom",
            correctOption = "basketball court",
            suffix = ".",
            emoji = "🏀",
            promptHint = "basketbol sahası"
        ),
        InlineChoiceItem(
            prefix = "In the ",
            optionA = "chess club",
            optionB = "food technology room",
            correctOption = "chess club",
            suffix = ", players deliberate on defensive strategies and tactical sacrifices.",
            emoji = "♟️",
            promptHint = "satranç kulübü"
        ),
        InlineChoiceItem(
            prefix = "The national ",
            optionA = "educational system",
            optionB = "volleyball",
            correctOption = "educational system",
            suffix = " outlines compulsory subjects and graduation requirements.",
            emoji = "🏫",
            promptHint = "eğitim sistemi"
        ),
        InlineChoiceItem(
            prefix = "A person who sets unattainable standards and never tolerates minor flaws is a ",
            optionA = "perfectionist",
            optionB = "photography",
            correctOption = "perfectionist",
            suffix = ".",
            emoji = "🔍",
            promptHint = "mükemmeliyetçi"
        ),
        InlineChoiceItem(
            prefix = "Before PE lessons, students change out of school uniforms in the ",
            optionA = "locker room",
            optionB = "canteen",
            correctOption = "locker room",
            suffix = ".",
            emoji = "🚪",
            promptHint = "soyunma odası"
        ),
        InlineChoiceItem(
            prefix = "Young children learn to share toys and sing nursery rhymes at ",
            optionA = "nursery",
            optionB = "upper secondary school",
            correctOption = "nursery",
            suffix = ".",
            emoji = "🧸",
            promptHint = "kreş / anaokulu"
        ),
        InlineChoiceItem(
            prefix = "Students develop cardiovascular endurance and physical coordination in ",
            optionA = "PE (physical education)",
            optionB = "literature club",
            correctOption = "PE (physical education)",
            suffix = " classes.",
            emoji = "⚽",
            promptHint = "beden eğitimi"
        ),
        // Set 2
        InlineChoiceItem(
            prefix = "She mastered aperture and shutter speed while studying digital ",
            optionA = "photography",
            optionB = "badminton",
            correctOption = "photography",
            suffix = ".",
            emoji = "📷",
            promptHint = "fotoğrafçılık"
        ),
        InlineChoiceItem(
            prefix = "The school provided a quiet, carpeted ",
            optionA = "prayer room",
            optionB = "courtyard",
            correctOption = "prayer room",
            suffix = " for personal reflection and worship.",
            emoji = "🕌",
            promptHint = "mescit / ibadethane"
        ),
        InlineChoiceItem(
            prefix = "Children learn fundamentals of reading, writing, and arithmetic at ",
            optionA = "primary school",
            optionB = "boarding school",
            correctOption = "primary school",
            suffix = ".",
            emoji = "✏️",
            promptHint = "ilkokul"
        ),
        InlineChoiceItem(
            prefix = "A ",
            optionA = "private school",
            optionB = "classwork",
            correctOption = "private school",
            suffix = " is funded directly by parent tuition rather than public funds.",
            emoji = "🏢",
            promptHint = "özel okul"
        ),
        InlineChoiceItem(
            prefix = "Our teacher gave us a ten-question grammar ",
            optionA = "quiz",
            optionB = "sculpture",
            correctOption = "quiz",
            suffix = " to check understanding.",
            emoji = "📋",
            promptHint = "kısa sınav"
        ),
        InlineChoiceItem(
            prefix = "The curriculum subject ",
            optionA = "Religion and morals (RE)",
            optionB = "rugby",
            correctOption = "Religion and morals (RE)",
            suffix = " fosters mutual respect, empathy, and ethical reflection.",
            emoji = "🕊️",
            promptHint = "Din Kültürü ve Ahlak Bilgisi"
        ),
        InlineChoiceItem(
            prefix = "Players pass an oval ball backwards while tackling fiercely in ",
            optionA = "rugby",
            optionB = "badminton",
            correctOption = "rugby",
            suffix = ".",
            emoji = "🏉",
            promptHint = "ragbi"
        ),
        InlineChoiceItem(
            prefix = "The artist sculpted a lifelike bronze figure in the ",
            optionA = "sculpture",
            optionB = "presentation",
            correctOption = "sculpture",
            suffix = " studio.",
            emoji = "🗿",
            promptHint = "heykel / heykeltıraşlık"
        ),
        InlineChoiceItem(
            prefix = "Upon finishing middle school, students enroll in four-year ",
            optionA = "upper secondary school",
            optionB = "nursery",
            correctOption = "upper secondary school",
            suffix = ".",
            emoji = "🏫",
            promptHint = "lise"
        ),
        InlineChoiceItem(
            prefix = "All students who enrolled in the same tenth-grade class form a single ",
            optionA = "year group",
            optionB = "staffroom",
            correctOption = "year group",
            suffix = ".",
            emoji = "👥",
            promptHint = "yaş grubu / aynı dönem öğrencileri"
        )
    )

    // =========================================================================
    // 10. SINIF 1. TEMA: DEFINITIONS GLOSSARY (45 entries)
    // =========================================================================
    val grade10Theme1Definitions: Map<String, String> = mapOf(
        "anxiety" to "a feeling of worry, nervousness, or unease about something",
        "anxious" to "feeling worried, nervous, or uneasy",
        "art club" to "a school club where students learn to draw, paint, and create artwork",
        "badminton" to "a game played with rackets and a shuttlecock across a high net",
        "basketball court" to "a marked rectangular floor where basketball is played",
        "boarding school" to "a school where students live and study during the school term",
        "canteen" to "a place in a school where students and staff can buy and eat food",
        "chess club" to "a school club where students practice and play games of chess",
        "classwork" to "work that pupils do in the classroom as part of their studies",
        "coding club" to "a school club where students learn computer programming and coding",
        "courtyard" to "an open space completely or partly surrounded by school buildings",
        "diploma" to "an official document showing that someone has successfully finished their education",
        "educational system" to "the structure and institutions that provide education in a society",
        "extracurricular activity" to "an activity pursued outside the normal academic routine",
        "food technology room" to "a specialized classroom equipped for cooking and food preparation",
        "graduate" to "to complete a school or university degree successfully",
        "gymnastics" to "physical exercises designed to develop strength, balance, and agility",
        "laboratory work" to "practical scientific investigations and experiments done in a lab",
        "literature" to "written artistic works such as novels, plays, and poetry",
        "literature club" to "a club where members read books, poetry, and discuss literature",
        "locker room" to "a room containing lockers where students change clothes for sports",
        "lower secondary school" to "the middle educational stage following primary school",
        "nursery" to "a school or facility caring for young children before primary school",
        "pe (physical education)" to "instruction in physical exercise, fitness, and sports in school",
        "perfectionist" to "a person who strives for flawless perfection in all tasks",
        "photography" to "the art or practice of taking and processing photographs",
        "prayer room" to "a quiet room reserved for religious prayer and reflection",
        "presentation" to "a formal talk given to an audience to explain a topic or project",
        "primary school" to "a school for children between the ages of about five and eleven",
        "private school" to "a school that is not state-funded and charges tuition fees",
        "qualification" to "an official record showing that someone has finished training or passed an exam",
        "quiz" to "a short test given to students to measure their knowledge",
        "religion and morals (re)" to "a school subject exploring religious beliefs, ethics, and moral conduct",
        "rugby" to "a team sport played with an oval ball that is kicked or carried",
        "sculpture" to "a three-dimensional work of art carved, cast, or modeled",
        "secondary education" to "education given to students in high school following primary school",
        "spelling bee club" to "a club where students practice spelling challenging words",
        "staffroom" to "a room in a school reserved for teachers and educational staff",
        "succeed" to "to achieve the desired aim or goal in an exam or project",
        "tennis court" to "a rectangular marked area on which tennis is played",
        "time management" to "the practice of organizing and planning how to divide time effectively",
        "upper secondary school" to "the final stage of high school education before graduation",
        "volleyball" to "a game where two teams hit a large ball with hands over a high net",
        "volunteering club" to "a school club whose members do unpaid work to help the community",
        "year group" to "all the school students who are in the same school year or grade"
    )

    // =========================================================================
    // 10. SINIF 2. TEMA: QUIZZES & TESTS (20 Questions - 2 Tests)
    // =========================================================================
    val grade10Theme2QuizQuestions: List<Grade8TestQuestion> = listOf(
        // Set 1 (Exercise 3: 10 questions)
        Grade8TestQuestion(
            id = "g10_t2_q1",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "1. After reading all the laboratory results, the students were able to _____ that the liquid was acidic.",
            optionA = "conclude",
            optionB = "click",
            optionC = "switch on",
            optionD = "log out",
            correctOption = "A",
            explanation = "Conclude (sonuca varmak / karara bağlamak), araştırma ve incelemeler sonucunda kesin bir fikre veya sonuca varmaktır.",
            illustrationEmoji = "📋"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q2",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "2. Scientists need to carefully _____ the data to understand the underlying causes of the problem.",
            optionA = "analyse",
            optionB = "delete",
            optionC = "switch off",
            optionD = "type",
            correctOption = "A",
            explanation = "Analyse (analiz etmek / incelemek), verileri ve detayları derinlemesine inceleyerek anlamaktır.",
            illustrationEmoji = "🔬"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q3",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "3. There is a clear _____ between regular revision habits and academic success.",
            optionA = "connection",
            optionB = "keyboard",
            optionC = "file",
            optionD = "homepage",
            correctOption = "A",
            explanation = "Connection (bağlantı / ilişki), iki olgu veya durum arasındaki doğrudan bağı ifade eder.",
            illustrationEmoji = "🔗"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q4",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "4. Doing an honest _____ at the end of each unit helps you identify your weak areas.",
            optionA = "self-assessment",
            optionB = "computer",
            optionC = "click",
            optionD = "PC",
            correctOption = "A",
            explanation = "Self-assessment (öz değerlendirme), öğrencinin kendi çalışmasını ve performansını nesnel olarak değerlendirmesidir.",
            illustrationEmoji = "✅"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q5",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "5. Save the Word _____ with your student number so your teacher can find it easily.",
            optionA = "file",
            optionB = "repetition",
            optionC = "connection",
            optionD = "role-play",
            correctOption = "A",
            explanation = "File (dosya), bilgisayarda saklanan belge veya veri birimidir.",
            illustrationEmoji = "📁"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q6",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "6. A desktop _____ is very useful for typing essays and doing online research.",
            optionA = "PC",
            optionB = "mind mapping",
            optionC = "self-assessment",
            optionD = "brainstorming",
            correctOption = "A",
            explanation = "PC (kişisel bilgisayar), ders çalışmak, araştırma yapmak ve yazı yazmak için kullanılan masaüstü bilgisayardır.",
            illustrationEmoji = "🖥️"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q7",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "7. We spent twenty minutes in a _____ to think of unique topics for our science fair project.",
            optionA = "brainstorming",
            optionB = "keyboard",
            optionC = "file",
            optionD = "connection",
            correctOption = "A",
            explanation = "Brainstorming (beyin fırtınası), kısa sürede yaratıcı fikirler üretmek için yapılan grup etkinliğidir.",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q8",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "8. If you want to read the article, you first need to _____ the online database using your school login.",
            optionA = "access",
            optionB = "delete",
            optionC = "conclude",
            optionD = "summarise",
            correctOption = "A",
            explanation = "Access (erişmek / ulaşmak), internet veya bilgisayar ortamındaki bilgiye ya da sisteme giriş yapıp kullanabilmektir.",
            illustrationEmoji = "🌐"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q9",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "9. He used a red pen for quick _____ during the teacher's presentation.",
            optionA = "note-taking",
            optionB = "homepage",
            optionC = "repetition",
            optionD = "interactive activity",
            correctOption = "A",
            explanation = "Note-taking (not alma), ders veya sunum esnasında önemli bilgileri kaydetme pratiğidir.",
            illustrationEmoji = "📝"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q10",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "10. You must press Enter on your _____ to submit your search query.",
            optionA = "keyboard",
            optionB = "connection",
            optionC = "role-play",
            optionD = "conclusion",
            correctOption = "A",
            explanation = "Keyboard (klavye), tuşlarına basarak yazı ve komut girdiğimiz bilgisayar donanımıdır.",
            illustrationEmoji = "⌨️"
        ),
        // Set 2 (Exercise 4: 10 questions)
        Grade8TestQuestion(
            id = "g10_t2_q11",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "11. Please _____ the tablet so the battery does not run out overnight.",
            optionA = "switch off",
            optionB = "upload",
            optionC = "define",
            optionD = "click",
            correctOption = "A",
            explanation = "Switch off (kapatmak), elektronik cihazı güç düğmesine basarak kapatmaktır.",
            illustrationEmoji = "🔌"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q12",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "12. Close your eyes and try to _____ yourself walking through a quiet, green forest.",
            optionA = "visualise",
            optionB = "delete",
            optionC = "conclude",
            optionD = "access",
            correctOption = "A",
            explanation = "Visualise (gözünde canlandırmak / hayal etmek), zihinde bir görüntüyü veya sahneyi resmetmektir.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q13",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "13. In language classes, short dialogues and _____ exercises help build speaking confidence.",
            optionA = "role-play",
            optionB = "PC",
            optionC = "file",
            optionD = "homepage",
            correctOption = "A",
            explanation = "Role-play (rol yapma / canlandırma), başka birinin kişiliğine bürünerek yapılan konuşma etkinliğidir.",
            illustrationEmoji = "🎭"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q14",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "14. Learning a musical instrument requires constant practice and patient _____.",
            optionA = "repetition",
            optionB = "connection",
            optionC = "deletion",
            optionD = "keyboard",
            correctOption = "A",
            explanation = "Repetition (tekrar / yineleme), bir şeyi pratik yaparak pekiştirmek için tekrar tekrar yapmaktır.",
            illustrationEmoji = "🔁"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q15",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "15. The dictionary entry helps _____ complex academic terms simply and clearly.",
            optionA = "define",
            optionB = "upload",
            optionC = "click",
            optionD = "switch off",
            correctOption = "A",
            explanation = "Define (tanımlamak), bir kelimenin veya kavramın anlamını açıkça izah etmektir.",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q16",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "16. Make sure to click the icon on the top right to _____ when you are finished using your email.",
            optionA = "log out",
            optionB = "switch on",
            optionC = "define",
            optionD = "visualise",
            correctOption = "A",
            explanation = "Log out (çıkış yapmak), bilgisayar sisteminden veya çevrim içi hesaptan güvenle ayrılmaktır.",
            illustrationEmoji = "🚪"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q17",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "17. Can you write a short paragraph to _____ the main events of chapter three?",
            optionA = "summarise",
            optionB = "delete",
            optionC = "access",
            optionD = "click",
            correctOption = "A",
            explanation = "Summarise (özetlemek), bir metnin ana fikirlerini kısa ve öz şekilde aktarmaktır.",
            illustrationEmoji = "📄"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q18",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "18. The smartboard allows our class to participate in an exciting _____ every morning.",
            optionA = "interactive activity",
            optionB = "keyboard",
            optionC = "file",
            optionD = "connection",
            correctOption = "A",
            explanation = "Interactive activity (etkileşimli etkinlik), öğrencilerin birlikte aktif katılım gösterdiği grup çalışmasıdır.",
            illustrationEmoji = "👥"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q19",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "19. Click on the link at the top of the browser to return directly to the school's _____.",
            optionA = "homepage",
            optionB = "note-taking",
            optionC = "PC",
            optionD = "self-assessment",
            correctOption = "A",
            explanation = "Homepage (ana sayfa), bir internet sitesinin ana karşılama ve giriş sayfasıdır.",
            illustrationEmoji = "🏠"
        ),
        Grade8TestQuestion(
            id = "g10_t2_q20",
            unitTitle = "Theme 2: Classroom Life & Learning",
            questionText = "20. Modern cars increasingly use systems based on _____ to assist drivers in traffic.",
            optionA = "artificial intelligence (AI)",
            optionB = "mind mapping",
            optionC = "repetition",
            optionD = "note-taking",
            correctOption = "A",
            explanation = "Artificial intelligence (AI) (yapay zekâ), insan benzeri düşünme ve analiz yapabilen ileri bilgisayar teknolojisidir.",
            illustrationEmoji = "🤖"
        )
    )

    val grade10Theme2Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Technology & Digital Learning Tools",
            description = "Teknoloji ve Dijital Öğrenme Araçları Testi (10 Soru)",
            questions = grade10Theme2QuizQuestions.take(10)
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Study Habits, AI & Classroom Activities",
            description = "Çalışma Alışkanlıkları, Yapay Zekâ ve Sınıf İçi Etkinlikler Testi (10 Soru)",
            questions = grade10Theme2QuizQuestions.drop(10)
        )
    )

    // =========================================================================
    // 10. SINIF 2. TEMA: FILL IN THE BLANKS (2 Exercises x 10 Sentences)
    // =========================================================================

    // Exercise 1: access – click – define – delete – file – keyboard – log in – switch off – switch on – upload
    val grade10Theme2Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Digital Tools & Computer Functions",
        wordBank = listOf("access", "click", "define", "delete", "file", "keyboard", "log in", "switch off", "switch on", "upload"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t2_ex1_s1",
                label = "1.",
                beforeBlank = "Please enter your username to ",
                afterBlank = " to your online classroom account.",
                correctAnswer = "log in",
                hintTr = "giriş yapmak",
                emoji = "🔑"
            ),
            BlankFillItem(
                id = "g10_t2_ex1_s2",
                label = "2.",
                beforeBlank = "Be careful with the trash bin icon; you might accidentally ",
                afterBlank = " your final essay.",
                correctAnswer = "delete",
                hintTr = "silmek",
                emoji = "🗑️"
            ),
            BlankFillItem(
                id = "g10_t2_ex1_s3",
                label = "3.",
                beforeBlank = "You must ",
                afterBlank = " the mouse button to select the correct answer on screen.",
                correctAnswer = "click",
                hintTr = "tıklamak",
                emoji = "🖱️"
            ),
            BlankFillItem(
                id = "g10_t2_ex1_s4",
                label = "4.",
                beforeBlank = "Before starting your computer exam, ",
                afterBlank = " the monitor and check if the display works.",
                correctAnswer = "switch on",
                hintTr = "açmak (cihazı)",
                emoji = "⚡"
            ),
            BlankFillItem(
                id = "g10_t2_ex1_s5",
                label = "5.",
                beforeBlank = "Don't forget to save your presentation ",
                afterBlank = " in a folder on the desktop.",
                correctAnswer = "file",
                hintTr = "dosya",
                emoji = "📁"
            ),
            BlankFillItem(
                id = "g10_t2_ex1_s6",
                label = "6.",
                beforeBlank = "I need to ",
                afterBlank = " my project PDF file to the online school portal before 5:00 PM.",
                correctAnswer = "upload",
                hintTr = "yüklemek (internete)",
                emoji = "📤"
            ),
            BlankFillItem(
                id = "g10_t2_ex1_s7",
                label = "7.",
                beforeBlank = "If you spill liquid on the ",
                afterBlank = ", the buttons might stop typing properly.",
                correctAnswer = "keyboard",
                hintTr = "klavye",
                emoji = "⌨️"
            ),
            BlankFillItem(
                id = "g10_t2_ex1_s8",
                label = "8.",
                beforeBlank = "Students can ",
                afterBlank = " millions of research articles through the university digital library.",
                correctAnswer = "access",
                hintTr = "erişmek / ulaşmak",
                emoji = "🌐"
            ),
            BlankFillItem(
                id = "g10_t2_ex1_s9",
                label = "9.",
                beforeBlank = "Can you ",
                afterBlank = " this scientific term in simple English for the rest of the class?",
                correctAnswer = "define",
                hintTr = "tanımlamak",
                emoji = "📖"
            ),
            BlankFillItem(
                id = "g10_t2_ex1_s10",
                label = "10.",
                beforeBlank = "Always ",
                afterBlank = " all electrical equipment before locking up the computer lab.",
                correctAnswer = "switch off",
                hintTr = "kapatmak (cihazı)",
                emoji = "🔌"
            )
        )
    )

    // Exercise 2: analyse – artificial intelligence (AI) – brainstorming – conclude – mind mapping – note-taking – repetition – role-play – self-assessment – summarise
    val grade10Theme2Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Learning Strategies & Classroom Methods",
        wordBank = listOf("analyse", "artificial intelligence (AI)", "brainstorming", "conclude", "mind mapping", "note-taking", "repetition", "role-play", "self-assessment", "summarise"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t2_ex2_s1",
                label = "1.",
                beforeBlank = "The science class will carefully ",
                afterBlank = " the water samples to check for chemical pollution.",
                correctAnswer = "analyse",
                hintTr = "analiz etmek / incelemek",
                emoji = "🔬"
            ),
            BlankFillItem(
                id = "g10_t2_ex2_s2",
                label = "2.",
                beforeBlank = "Tools powered by modern ",
                afterBlank = " can quickly translate texts between different languages.",
                correctAnswer = "artificial intelligence (AI)",
                hintTr = "yapay zekâ",
                emoji = "🤖"
            ),
            BlankFillItem(
                id = "g10_t2_ex2_s3",
                label = "3.",
                beforeBlank = "Drawing branches and colored nodes during a ",
                afterBlank = " session makes organizing ideas much simpler.",
                correctAnswer = "mind mapping",
                hintTr = "zihin haritalama",
                emoji = "🗺️"
            ),
            BlankFillItem(
                id = "g10_t2_ex2_s4",
                label = "4.",
                beforeBlank = "We began our group project with an open ",
                afterBlank = " session where everyone proposed creative themes.",
                correctAnswer = "brainstorming",
                hintTr = "beyin fırtınası",
                emoji = "💡"
            ),
            BlankFillItem(
                id = "g10_t2_ex2_s5",
                label = "5.",
                beforeBlank = "Taking part in a courtroom ",
                afterBlank = " helped the students practice their speaking skills.",
                correctAnswer = "role-play",
                hintTr = "rol yapma / canlandırma",
                emoji = "🎭"
            ),
            BlankFillItem(
                id = "g10_t2_ex2_s6",
                label = "6.",
                beforeBlank = "After considering all the evidence from the experiment, the team was able to ",
                afterBlank = " that their hypothesis was correct.",
                correctAnswer = "conclude",
                hintTr = "sonuca varmak / karara bağlamak",
                emoji = "📋"
            ),
            BlankFillItem(
                id = "g10_t2_ex2_s7",
                label = "7.",
                beforeBlank = "Writing down key phrases during lectures makes effective ",
                afterBlank = " an essential study skill.",
                correctAnswer = "note-taking",
                hintTr = "not alma",
                emoji = "📝"
            ),
            BlankFillItem(
                id = "g10_t2_ex2_s8",
                label = "8.",
                beforeBlank = "At the end of each unit, students fill out a ",
                afterBlank = " checklist to see how much they learned.",
                correctAnswer = "self-assessment",
                hintTr = "öz değerlendirme",
                emoji = "✅"
            ),
            BlankFillItem(
                id = "g10_t2_ex2_s9",
                label = "9.",
                beforeBlank = "Can you quickly ",
                afterBlank = " the teacher's instructions for anyone who didn't hear them?",
                correctAnswer = "summarise",
                hintTr = "özetlemek",
                emoji = "📄"
            ),
            BlankFillItem(
                id = "g10_t2_ex2_s10",
                label = "10.",
                beforeBlank = "Practicing a new language through daily ",
                afterBlank = " is the most reliable way to achieve fluency.",
                correctAnswer = "repetition",
                hintTr = "tekrar / yineleme",
                emoji = "🔁"
            )
        )
    )

    // =========================================================================
    // 10. SINIF 2. TEMA: INLINE CHOICES (Choose the Right Word - 20 Items)
    // =========================================================================
    val grade10Theme2InlineChoices: List<InlineChoiceItem> = listOf(
        // Set 1
        InlineChoiceItem(
            prefix = "You need to type your secret password to ",
            optionA = "log in",
            optionB = "log out",
            correctOption = "log in",
            suffix = " to your student account.",
            emoji = "🔑",
            promptHint = "giriş yapmak"
        ),
        InlineChoiceItem(
            prefix = "Remember to ",
            optionA = "switch off",
            optionB = "switch on",
            correctOption = "switch off",
            suffix = " your computer before leaving the classroom at the end of the day.",
            emoji = "🔌",
            promptHint = "kapatmak (cihazı)"
        ),
        InlineChoiceItem(
            prefix = "Be careful not to ",
            optionA = "delete",
            optionB = "upload",
            correctOption = "delete",
            suffix = " that important document by mistake.",
            emoji = "🗑️",
            promptHint = "silmek"
        ),
        InlineChoiceItem(
            prefix = "Modern software powered by ",
            optionA = "artificial intelligence (AI)",
            optionB = "repetition",
            correctOption = "artificial intelligence (AI)",
            suffix = " can understand and generate human-like text.",
            emoji = "🤖",
            promptHint = "yapay zekâ"
        ),
        InlineChoiceItem(
            prefix = "Use the mouse to double-",
            optionA = "click",
            optionB = "conclude",
            correctOption = "click",
            suffix = " on the blue folder icon to open it.",
            emoji = "🖱️",
            promptHint = "tıklamak"
        ),
        InlineChoiceItem(
            prefix = "The students started a lively ",
            optionA = "brainstorming",
            optionB = "self-assessment",
            correctOption = "brainstorming",
            suffix = " session to gather as many project ideas as possible.",
            emoji = "💡",
            promptHint = "beyin fırtınası"
        ),
        InlineChoiceItem(
            prefix = "Can you quickly ",
            optionA = "summarise",
            optionB = "access",
            correctOption = "summarise",
            suffix = " the main points of this reading text in two sentences?",
            emoji = "📄",
            promptHint = "özetlemek"
        ),
        InlineChoiceItem(
            prefix = "You can return to the school website's main menu by clicking the ",
            optionA = "homepage",
            optionB = "keyboard",
            correctOption = "homepage",
            suffix = " button.",
            emoji = "🏠",
            promptHint = "ana sayfa"
        ),
        InlineChoiceItem(
            prefix = "Use your imagination to ",
            optionA = "visualise",
            optionB = "analyse",
            correctOption = "visualise",
            suffix = " the story setting before you begin writing your essay.",
            emoji = "🧠",
            promptHint = "gözünde canlandırmak"
        ),
        InlineChoiceItem(
            prefix = "Effective ",
            optionA = "note-taking",
            optionB = "connection",
            correctOption = "note-taking",
            suffix = " helps students remember the key points mentioned during the lecture.",
            emoji = "📝",
            promptHint = "not alma"
        ),
        // Set 2
        InlineChoiceItem(
            prefix = "Please ",
            optionA = "upload",
            optionB = "define",
            correctOption = "upload",
            suffix = " your completed homework assignment to the school portal before midnight.",
            emoji = "📤",
            promptHint = "yüklemek (internete)"
        ),
        InlineChoiceItem(
            prefix = "You can use the library computers to ",
            optionA = "access",
            optionB = "delete",
            correctOption = "access",
            suffix = " scientific articles online.",
            emoji = "🌐",
            promptHint = "erişmek / ulaşmak"
        ),
        InlineChoiceItem(
            prefix = "Always ",
            optionA = "log out",
            optionB = "log in",
            correctOption = "log out",
            suffix = " of the system when you use a shared public computer.",
            emoji = "🚪",
            promptHint = "çıkış yapmak"
        ),
        InlineChoiceItem(
            prefix = "The students used lines and circles to create a colorful ",
            optionA = "mind mapping",
            optionB = "repetition",
            correctOption = "mind mapping",
            suffix = " diagram for their topic.",
            emoji = "🗺️",
            promptHint = "zihin haritalama"
        ),
        InlineChoiceItem(
            prefix = "In the speaking activity, we did a fun doctor-patient ",
            optionA = "role-play",
            optionB = "file",
            correctOption = "role-play",
            suffix = " with my partner.",
            emoji = "🎭",
            promptHint = "rol yapma / canlandırma"
        ),
        InlineChoiceItem(
            prefix = "I bought a quiet wireless ",
            optionA = "keyboard",
            optionB = "homepage",
            correctOption = "keyboard",
            suffix = " so I can type my project notes faster.",
            emoji = "⌨️",
            promptHint = "klavye"
        ),
        InlineChoiceItem(
            prefix = "Can you ",
            optionA = "define",
            optionB = "visualise",
            correctOption = "define",
            suffix = " the meaning of this unfamiliar term in your own words?",
            emoji = "📖",
            promptHint = "tanımlamak"
        ),
        InlineChoiceItem(
            prefix = "Regular ",
            optionA = "repetition",
            optionB = "connection",
            correctOption = "repetition",
            suffix = " of new vocabulary words makes it much easier to remember them.",
            emoji = "🔁",
            promptHint = "tekrar / yineleme"
        ),
        InlineChoiceItem(
            prefix = "Our teacher uses an ",
            optionA = "interactive activity",
            optionB = "PC",
            correctOption = "interactive activity",
            suffix = " on the smart board to let us solve quizzes together in teams.",
            emoji = "👥",
            promptHint = "etkileşimli etkinlik"
        ),
        InlineChoiceItem(
            prefix = "Don't forget to press the power button to ",
            optionA = "switch on",
            optionB = "switch off",
            correctOption = "switch on",
            suffix = " the monitor.",
            emoji = "⚡",
            promptHint = "açmak (cihazı)"
        )
    )

    // =========================================================================
    // 10. SINIF 2. TEMA: DEFINITIONS GLOSSARY (27 entries)
    // =========================================================================
    val grade10Theme2Definitions: Map<String, String> = mapOf(
        "access" to "to find and use information on a computer or the Internet",
        "analyse" to "to study something to understand it better",
        "artificial intelligence (ai)" to "computer technology with human-like thinking skills",
        "brainstorming" to "a group activity to think of many ideas quickly",
        "click" to "to press one of the buttons on a computer mouse",
        "computer" to "an electronic machine for work, study, and communication",
        "conclude" to "to form an opinion or make a final decision about something after studying or thinking about it",
        "connection" to "a link between two things or people",
        "define" to "to explain the meaning of a word or phrase",
        "delete" to "to remove information from a text, file, or device",
        "file" to "a document or piece of information on a computer",
        "homepage" to "the first page of a website or browser",
        "interactive activity" to "a task for students to work and talk together in pairs or groups",
        "keyboard" to "the part of the computer with buttons for typing",
        "log in" to "to enter a computer system by typing a name and a password",
        "log out" to "to stop using and exit a computer system",
        "mind mapping" to "a way of showing ideas around a main topic with lines and circles",
        "note-taking" to "the practice of writing down important pieces of information",
        "pc" to "a personal computer",
        "repetition" to "the act of doing or saying something again for practice",
        "role-play" to "an activity with short conversations between students as another person",
        "self-assessment" to "a personal check of one's own work or performance",
        "summarise" to "to say or write the main ideas or points of something",
        "switch off" to "to stop a device by pressing or pushing a button",
        "switch on" to "to start a device by pressing or pushing a button",
        "upload" to "to send a file from a device to a larger system or the Internet",
        "visualise" to "to form a picture in the mind"
    )

    // =========================================================================
    // 10. SINIF 3. TEMA: QUIZZES & TESTS (20 Questions - 2 Tests)
    // =========================================================================
    val grade10Theme3QuizQuestions: List<Grade8TestQuestion> = listOf(
        // Set 1 (Exercise 3: 10 questions)
        Grade8TestQuestion(
            id = "g10_t3_q1",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "1. Lifting heavy boxes without bending your knees can cause painful _____.",
            optionA = "backache",
            optionB = "measles",
            optionC = "earache",
            optionD = "acne",
            correctOption = "A",
            explanation = "Backache (sırt / bel ağrısı), ağır yük kaldırma veya yanlış duruş sonucu sırtta hissedilen ağrıdır.",
            illustrationEmoji = "🩹"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q2",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "2. The patient called the ambulance immediately because it was a medical _____.",
            optionA = "emergency",
            optionB = "digital detox",
            optionC = "sustainability",
            optionD = "self-care",
            correctOption = "A",
            explanation = "Emergency (acil durum), derhal tıbbi müdahale gerektiren hayati veya ciddi durumdur.",
            illustrationEmoji = "🚨"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q3",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "3. A person with high _____ understands and shares the feelings of other people.",
            optionA = "empathy",
            optionB = "cough",
            optionC = "acne",
            optionD = "fever",
            correctOption = "A",
            explanation = "Empathy (empati), başkalarının duygularını ve hislerini anlama yeteneğidir.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q4",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "4. She wears gold hoop _____ on her ears every time she goes to a celebration.",
            optionA = "earrings",
            optionB = "bracelets",
            optionC = "rings",
            optionD = "belts",
            correctOption = "A",
            explanation = "Earrings (küpe), kulak memesine takılan takı ve aksesuardır.",
            illustrationEmoji = "💎"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q5",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "5. He went to the dentist because he had a sharp _____ in his lower tooth.",
            optionA = "toothache",
            optionB = "stomach ache",
            optionC = "earache",
            optionD = "headache",
            correctOption = "A",
            explanation = "Toothache (diş ağrısı), dişte veya diş etinde hissedilen keskin ve rahatsız edici ağrıdır.",
            illustrationEmoji = "🦷"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q6",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "6. She wore a long silk _____ around her neck to protect herself from the chilly wind.",
            optionA = "scarf",
            optionB = "belt",
            optionC = "bow tie",
            optionD = "hairband",
            correctOption = "A",
            explanation = "Scarf (atkı / eşarp), boyna veya başa sarılan koruyucu ve şık kumaştır.",
            illustrationEmoji = "🧣"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q7",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "7. After eating spoiled food, he felt sick and started to _____ into the basin.",
            optionA = "vomit",
            optionB = "breathe",
            optionC = "feel dizzy",
            optionD = "cough",
            correctOption = "A",
            explanation = "Vomit (kusmak), mide içeriğinin rahatsızlık sonucu ağız yoluyla dışarı atılmasıdır.",
            illustrationEmoji = "🤮"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q8",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "8. A zebra has a distinct black and white _____ pattern on its coat.",
            optionA = "striped",
            optionB = "checked",
            optionC = "floral",
            optionD = "plain",
            correctOption = "A",
            explanation = "Striped (çizgili), çizgilerden oluşan desen ve kumaş türüdür.",
            illustrationEmoji = "🦓"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q9",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "9. He checked the time on his shiny new wrist _____ before leaving the house.",
            optionA = "watch",
            optionB = "bracelet",
            optionC = "ring",
            optionD = "necklace",
            correctOption = "A",
            explanation = "Watch (kol saati), bileğe takılan küçük saattir.",
            illustrationEmoji = "⌚"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q10",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "10. She keeps her lipstick, keys, and purse inside a small leather _____.",
            optionA = "handbag",
            optionB = "rucksack",
            optionC = "belt",
            optionD = "glove",
            correctOption = "A",
            explanation = "Handbag (el çantası), cüzdan, anahtar gibi kişisel eşyaları taşımak için kullanılan çantadır.",
            illustrationEmoji = "👜"
        ),
        // Set 2 (Exercise 4: 10 questions)
        Grade8TestQuestion(
            id = "g10_t3_q11",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "11. People who suffer from _____ need to monitor their blood sugar levels carefully.",
            optionA = "diabetes",
            optionB = "chickenpox",
            optionC = "malaria",
            optionD = "measles",
            correctOption = "A",
            explanation = "Diabetes (şeker hastalığı / diyabet), vücudun kandaki şeker miktarını düzenleyemediği tıbbi durumdur.",
            illustrationEmoji = "💉"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q12",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "12. The red rash across his chest was an _____ to the new laundry detergent.",
            optionA = "allergic reaction",
            optionB = "emergency",
            optionC = "empathy",
            optionD = "sustainability",
            correctOption = "A",
            explanation = "Allergic reaction (alerjik reaksiyon / tepki), vücudun alerjen bir maddeye karşı verdiği aşırı bağışıklık tepkisidir.",
            illustrationEmoji = "⚠️"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q13",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "13. Mosquito bites in tropical areas can transmit a dangerous disease known as _____.",
            optionA = "malaria",
            optionB = "flu",
            optionC = "acne",
            optionD = "COVID",
            correctOption = "A",
            explanation = "Malaria (sıtma), sivrisinek ısırıklarıyla bulaşan yüksek ateş ve titremeye yol açan tehlikeli hastalıktır.",
            illustrationEmoji = "🦟"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q14",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "14. Children with _____ develop itchy red spots all over their skin alongside a mild fever.",
            optionA = "chickenpox",
            optionB = "backache",
            optionC = "earache",
            optionD = "toothache",
            correctOption = "A",
            explanation = "Chickenpox (suçiçeği), ciltte kaşıntılı döküntülere ve ateşe yol açan bulaşıcı çocukluk hastalığıdır.",
            illustrationEmoji = "🤒"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q15",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "15. Practicing regular _____ such as meditating and resting helps reduce stress.",
            optionA = "self-care",
            optionB = "emergency",
            optionC = "allergy",
            optionD = "digital detox",
            correctOption = "A",
            explanation = "Self-care (öz bakım / kendine iyi bakma), bireyin zihinsel ve fiziksel esenliğini korumak için yaptığı etkinliklerdir.",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q16",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "16. The dress code for the office dinner is _____, so you can wear neat trousers and a polo shirt.",
            optionA = "smart casual",
            optionB = "vintage",
            optionC = "trendy",
            optionD = "checked",
            correctOption = "A",
            explanation = "Smart casual (şık günlük), tamamen resmi olmayan ancak düzenli ve şık giyim tarzıdır.",
            illustrationEmoji = "👔"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q17",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "17. A _____ person shows genuine kindness and care towards those who are hurting.",
            optionA = "compassionate",
            optionB = "ambitious",
            optionC = "stylish",
            optionD = "neat",
            correctOption = "A",
            explanation = "Compassionate (merhametli / şefkatli), acı çekenlere karşı derin bir sevgi ve yardım etme arzusu duyan kimsedir.",
            illustrationEmoji = "❤️"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q18",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "18. She raised her _____ in surprise when she heard the unexpected news.",
            optionA = "eyebrow",
            optionB = "eyelash",
            optionC = "chin",
            optionD = "tongue",
            correctOption = "A",
            explanation = "Eyebrow (kaş), gözün hemen üzerindeki kavisli kıl çizgisidir.",
            illustrationEmoji = "🤨"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q19",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "19. A person who is always _____ wears neat, elegant, and tasteful garments.",
            optionA = "well-dressed",
            optionB = "plain",
            optionC = "painful",
            optionD = "cold",
            correctOption = "A",
            explanation = "Well-dressed (iyi giyimli / şık giyinmiş), her zaman özenli, uyumlu ve zarif giyinen kimsedir.",
            illustrationEmoji = "🕴️"
        ),
        Grade8TestQuestion(
            id = "g10_t3_q20",
            unitTitle = "Theme 3: Personal Life & Well-Being",
            questionText = "20. She wore a beautiful silver _____ with a blue crystal around her neck.",
            optionA = "necklace",
            optionB = "bracelet",
            optionC = "hairband",
            optionD = "belt",
            correctOption = "A",
            explanation = "Necklace (kolye), boyna takılan zincir veya kolyedir.",
            illustrationEmoji = "📿"
        )
    )

    val grade10Theme3Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Health Symptoms, Illnesses & Daily Accessories",
            description = "Sağlık Belirtileri, Hastalıklar ve Aksesuarlar Testi (10 Soru)",
            questions = grade10Theme3QuizQuestions.take(10)
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Well-Being, Clothing Styles & Care",
            description = "İyi Oluş, Giyim Tarzları ve Öz Bakım Testi (10 Soru)",
            questions = grade10Theme3QuizQuestions.drop(10)
        )
    )

    // =========================================================================
    // 10. SINIF 3. TEMA: FILL IN THE BLANKS (2 Exercises x 10 Sentences)
    // =========================================================================

    // Exercise 1: backache – breathe – earache – feel dizzy – headache – painkiller – sore throat – stomach ache – toothache – vomit
    val grade10Theme3Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Health Symptoms & Pain Relief",
        wordBank = listOf("backache", "breathe", "earache", "feel dizzy", "headache", "painkiller", "sore throat", "stomach ache", "toothache", "vomit"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t3_ex1_s1",
                label = "1.",
                beforeBlank = "I have had a dull ",
                afterBlank = " in my head all afternoon because of the loud music.",
                correctAnswer = "headache",
                hintTr = "baş ağrısı",
                emoji = "🤕"
            ),
            BlankFillItem(
                id = "g10_t3_ex1_s2",
                label = "2.",
                beforeBlank = "He ate too much greasy junk food, which gave him a severe ",
                afterBlank = ".",
                correctAnswer = "stomach ache",
                hintTr = "karın / mide ağrısı",
                emoji = "🤢"
            ),
            BlankFillItem(
                id = "g10_t3_ex1_s3",
                label = "3.",
                beforeBlank = "Take a deep breath and ",
                afterBlank = " slowly through your nose to calm down.",
                correctAnswer = "breathe",
                hintTr = "nefes almak",
                emoji = "🫁"
            ),
            BlankFillItem(
                id = "g10_t3_ex1_s4",
                label = "4.",
                beforeBlank = "Swimming with water trapped in your ear can result in an uncomfortable ",
                afterBlank = ".",
                correctAnswer = "earache",
                hintTr = "kulak ağrısı",
                emoji = "👂"
            ),
            BlankFillItem(
                id = "g10_t3_ex1_s5",
                label = "5.",
                beforeBlank = "Whenever she gets a migraine, she takes a mild ",
                afterBlank = " to relieve the ache.",
                correctAnswer = "painkiller",
                hintTr = "ağrı kesici",
                emoji = "💊"
            ),
            BlankFillItem(
                id = "g10_t3_ex1_s6",
                label = "6.",
                beforeBlank = "You should visit your dentist twice a year to prevent sudden ",
                afterBlank = ".",
                correctAnswer = "toothache",
                hintTr = "diş ağrısı",
                emoji = "🦷"
            ),
            BlankFillItem(
                id = "g10_t3_ex1_s7",
                label = "7.",
                beforeBlank = "She had to run to the bathroom to ",
                afterBlank = " because the food smelled completely rotten.",
                correctAnswer = "vomit",
                hintTr = "kusmak",
                emoji = "🤮"
            ),
            BlankFillItem(
                id = "g10_t3_ex1_s8",
                label = "8.",
                beforeBlank = "Sitting with poor posture at a computer desk all day causes terrible ",
                afterBlank = ".",
                correctAnswer = "backache",
                hintTr = "sırt / bel ağrısı",
                emoji = "🩹"
            ),
            BlankFillItem(
                id = "g10_t3_ex1_s9",
                label = "9.",
                beforeBlank = "He had a raspy voice and a ",
                afterBlank = " from shouting at the football game.",
                correctAnswer = "sore throat",
                hintTr = "boğaz ağrısı",
                emoji = "🍵"
            ),
            BlankFillItem(
                id = "g10_t3_ex1_s10",
                label = "10.",
                beforeBlank = "If you stand up too rapidly under the hot sun, you might ",
                afterBlank = " and lose your balance.",
                correctAnswer = "feel dizzy",
                hintTr = "başı dönmek",
                emoji = "💫"
            )
        )
    )

    // Exercise 2: bracelet – cap – checked – cotton – hairband – leather – neat – patterned – rucksack – tie
    val grade10Theme3Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Fashion, Accessories & Fabrics",
        wordBank = listOf("bracelet", "cap", "checked", "cotton", "hairband", "leather", "neat", "patterned", "rucksack", "tie"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t3_ex2_s1",
                label = "1.",
                beforeBlank = "The businessman wore a formal navy suit with a red silk ",
                afterBlank = " around his shirt collar.",
                correctAnswer = "tie",
                hintTr = "kravat",
                emoji = "👔"
            ),
            BlankFillItem(
                id = "g10_t3_ex2_s2",
                label = "2.",
                beforeBlank = "Lightweight and breathable ",
                afterBlank = " shirts are the most comfortable choice in hot weather.",
                correctAnswer = "cotton",
                hintTr = "pamuk / pamuklu",
                emoji = "👕"
            ),
            BlankFillItem(
                id = "g10_t3_ex2_s3",
                label = "3.",
                beforeBlank = "She pushed her hair back from her face with a flexible plastic ",
                afterBlank = ".",
                correctAnswer = "hairband",
                hintTr = "saç bandı / taç",
                emoji = "🎀"
            ),
            BlankFillItem(
                id = "g10_t3_ex2_s4",
                label = "4.",
                beforeBlank = "His lumberjack shirt has a classic black and red ",
                afterBlank = " square pattern.",
                correctAnswer = "checked",
                hintTr = "kareli / ekose",
                emoji = "🏁"
            ),
            BlankFillItem(
                id = "g10_t3_ex2_s5",
                label = "5.",
                beforeBlank = "A durable pair of brown ",
                afterBlank = " boots will last for many years in rough weather.",
                correctAnswer = "leather",
                hintTr = "deri",
                emoji = "👞"
            ),
            BlankFillItem(
                id = "g10_t3_ex2_s6",
                label = "6.",
                beforeBlank = "Keep your study desk tidy and ",
                afterBlank = " so you can focus on your homework.",
                correctAnswer = "neat",
                hintTr = "derli toplu / düzenli",
                emoji = "✨"
            ),
            BlankFillItem(
                id = "g10_t3_ex2_s7",
                label = "7.",
                beforeBlank = "He wore a baseball ",
                afterBlank = " to shield his eyes from the afternoon sun.",
                correctAnswer = "cap",
                hintTr = "kasket / siperlikli şapka",
                emoji = "🧢"
            ),
            BlankFillItem(
                id = "g10_t3_ex2_s8",
                label = "8.",
                beforeBlank = "She stacked all her heavy school textbooks neatly inside her padded ",
                afterBlank = ".",
                correctAnswer = "rucksack",
                hintTr = "sırt çantası",
                emoji = "🎒"
            ),
            BlankFillItem(
                id = "g10_t3_ex2_s9",
                label = "9.",
                beforeBlank = "She wore an engraved silver ",
                afterBlank = " on her wrist as a lucky charm.",
                correctAnswer = "bracelet",
                hintTr = "bileklik / bilezik",
                emoji = "📿"
            ),
            BlankFillItem(
                id = "g10_t3_ex2_s10",
                label = "10.",
                beforeBlank = "The curtains feature an intricate ",
                afterBlank = " design with repetitive geometric shapes.",
                correctAnswer = "patterned",
                hintTr = "desenli",
                emoji = "🎨"
            )
        )
    )

    // =========================================================================
    // 10. SINIF 3. TEMA: INLINE CHOICES (Choose the Right Word - 20 Items)
    // =========================================================================
    val grade10Theme3InlineChoices: List<InlineChoiceItem> = listOf(
        // Set 1
        InlineChoiceItem(
            prefix = "I have a bad ",
            optionA = "cold",
            optionB = "earache",
            correctOption = "cold",
            suffix = " and a running nose because of the winter weather.",
            emoji = "❄️",
            promptHint = "soğuk algınlığı"
        ),
        InlineChoiceItem(
            prefix = "He wears a black leather ",
            optionA = "belt",
            optionB = "scarf",
            correctOption = "belt",
            suffix = " around his waist to hold up his trousers.",
            emoji = "🥋",
            promptHint = "kemer"
        ),
        InlineChoiceItem(
            prefix = "She swallowed a ",
            optionA = "painkiller",
            optionB = "digital detox",
            correctOption = "painkiller",
            suffix = " with water to ease her terrible headache.",
            emoji = "💊",
            promptHint = "ağrı kesici"
        ),
        InlineChoiceItem(
            prefix = "My sister bought a lovely summer dress with a colorful ",
            optionA = "floral",
            optionB = "plain",
            correctOption = "floral",
            suffix = " pattern full of roses.",
            emoji = "🌸",
            promptHint = "çiçek desenli"
        ),
        InlineChoiceItem(
            prefix = "If you have a high ",
            optionA = "fever",
            optionB = "backache",
            correctOption = "fever",
            suffix = ", your body temperature is much hotter than normal.",
            emoji = "🌡️",
            promptHint = "yüksek ateş"
        ),
        InlineChoiceItem(
            prefix = "He packed his school books, water bottle, and pencil case into his ",
            optionA = "rucksack",
            optionB = "handbag",
            correctOption = "rucksack",
            suffix = ".",
            emoji = "🎒",
            promptHint = "sırt çantası"
        ),
        InlineChoiceItem(
            prefix = "Young teenagers often get red spots and ",
            optionA = "acne",
            optionB = "malaria",
            correctOption = "acne",
            suffix = " on their faces.",
            emoji = "🔴",
            promptHint = "akne / sivilce"
        ),
        InlineChoiceItem(
            prefix = "He prefers a simple, ",
            optionA = "plain",
            optionB = "striped",
            correctOption = "plain",
            suffix = " white T-shirt without any prints or pictures on it.",
            emoji = "⚪",
            promptHint = "sade / desensiz"
        ),
        InlineChoiceItem(
            prefix = "She wore a small silver ",
            optionA = "ring",
            optionB = "bracelet",
            correctOption = "ring",
            suffix = " on her ring finger.",
            emoji = "💍",
            promptHint = "yüzük"
        ),
        InlineChoiceItem(
            prefix = "If you have a ",
            optionA = "sore",
            optionB = "painful",
            correctOption = "sore",
            suffix = " throat, drinking warm tea with honey can help you feel better.",
            emoji = "🍵",
            promptHint = "boğaz ağrısı"
        ),
        // Set 2
        InlineChoiceItem(
            prefix = "A doctor checked her forehead to see why she began to ",
            optionA = "feel dizzy",
            optionB = "breathe",
            correctOption = "feel dizzy",
            suffix = " after standing up quickly.",
            emoji = "💫",
            promptHint = "başı dönmek"
        ),
        InlineChoiceItem(
            prefix = "He wore an elegant black tuxedo with a matching black ",
            optionA = "bow tie",
            optionB = "tie",
            correctOption = "bow tie",
            suffix = " around his collar.",
            emoji = "🤵",
            promptHint = "papyon"
        ),
        InlineChoiceItem(
            prefix = "Jeans and jackets made from strong blue ",
            optionA = "denim",
            optionB = "cotton",
            correctOption = "denim",
            suffix = " are durable and popular worldwide.",
            emoji = "👖",
            promptHint = "kot / kot kumaşı"
        ),
        InlineChoiceItem(
            prefix = "Taking a weekend ",
            optionA = "digital detox",
            optionB = "social connection",
            correctOption = "digital detox",
            suffix = " means staying completely away from smartphones and social media.",
            emoji = "📵",
            promptHint = "dijital detoks"
        ),
        InlineChoiceItem(
            prefix = "She has a severe peanut ",
            optionA = "allergy",
            optionB = "diabetes",
            correctOption = "allergy",
            suffix = ", so she must never eat foods containing nuts.",
            emoji = "🤧",
            promptHint = "alerji"
        ),
        InlineChoiceItem(
            prefix = "The doctor used a flat wooden stick to inspect his swollen ",
            optionA = "tongue",
            optionB = "chin",
            correctOption = "tongue",
            suffix = " inside his mouth.",
            emoji = "👅",
            promptHint = "dil"
        ),
        InlineChoiceItem(
            prefix = "He is an ",
            optionA = "ambitious",
            optionB = "compassionate",
            correctOption = "ambitious",
            suffix = " young student who dreams of becoming a top surgeon one day.",
            emoji = "🚀",
            promptHint = "hırslı / azimli"
        ),
        InlineChoiceItem(
            prefix = "A loud and dry ",
            optionA = "cough",
            optionB = "fever",
            correctOption = "cough",
            suffix = " made it difficult for him to speak during the meeting.",
            emoji = "😷",
            promptHint = "öksürük"
        ),
        InlineChoiceItem(
            prefix = "She put on a pair of warm woollen ",
            optionA = "gloves",
            optionB = "earrings",
            correctOption = "gloves",
            suffix = " to keep her hands warm in the snow.",
            emoji = "🧤",
            promptHint = "eldiven"
        ),
        InlineChoiceItem(
            prefix = "Her outfit is very ",
            optionA = "stylish",
            optionB = "vintage",
            correctOption = "stylish",
            suffix = " and fashionable, combining modern colors with classic cuts.",
            emoji = "👠",
            promptHint = "tarz / şık"
        )
    )

    // =========================================================================
    // 10. SINIF 3. TEMA: DEFINITIONS GLOSSARY (71 entries)
    // =========================================================================
    val grade10Theme3Definitions: Map<String, String> = mapOf(
        "acne" to "a skin problem that often causes spots on young people's faces",
        "allergy" to "a medical condition that your body reacts badly to something that you eat, breathe, or touch",
        "allergic reaction" to "behaviour, a feeling or an action that is a direct result of something allergic",
        "ambitious" to "determined to be successful, rich, powerful, etc.",
        "backache" to "a continuous pain in the back",
        "belt" to "a long narrow piece of leather, cloth, etc. that you wear around the middle part of your body",
        "breathe" to "to take air into your lungs and send it out again through your nose or mouth",
        "bow tie" to "a man's tie that is in the shape of a bow and that does not hang down",
        "bracelet" to "a piece of jewellery that you wear around your wrist or arm",
        "cap" to "a hat with a flat part at the front",
        "checked" to "having a pattern of squares, usually of two colours",
        "chickenpox" to "a disease, especially of children, that causes a high temperature and many spots on the skin",
        "chin" to "the part of the face below the mouth and above the neck",
        "classy" to "high quality; expensive and/or fashionable",
        "cold" to "low temperature or common minor illness",
        "compassionate" to "feeling or showing sympathy for people or animals who are suffering",
        "cotton" to "thread or cloth that comes from the fibres of the cotton plant",
        "cough" to "an act of forcing air out of your lungs through your throat with a short, loud sound",
        "courageous" to "having or showing courage",
        "covid" to "an infectious disease caused by a coronavirus",
        "denim" to "a type of strong cotton cloth that is usually blue and used for making clothes, especially jeans",
        "diabetes" to "a medical condition that the body cannot control the amount of sugar in the blood",
        "digital detox" to "a period of time that you do not use mobile phones, computers, etc.",
        "earache" to "pain inside the ear",
        "earrings" to "pieces of jewellery that you fasten in or on your ear",
        "emergency" to "a sudden serious situation that needs immediate action to deal with it",
        "empathy" to "the ability to understand another person's feelings, experience, etc.",
        "eyebrow" to "the line of hair above the eye",
        "eyelash" to "one of the hairs growing on the edge of the eyelids",
        "feel dizzy" to "to feel as if everything is turning around you and that you are not able to balance",
        "fever" to "a medical condition that the body temperature is higher than usual",
        "flu" to "a common infectious illness that causes fever and headache",
        "floral" to "made of flowers or decorated with pictures of flowers",
        "forehead" to "the flat part of the face, above the eyes and below the hair",
        "glove" to "a piece of clothing to keep the hands warm",
        "global citizenship" to "the idea that you should care about and support the world as a whole, not only your own country",
        "hairband" to "a narrow piece of cloth or curved plastic that you wear in your hair",
        "happiness" to "the state of feeling or showing pleasure",
        "handbag" to "a small bag for money, keys, make-up, etc.",
        "hat" to "a covering for the head that is not part of a piece of clothing",
        "headache" to "a pain you feel inside your head",
        "headscarf" to "a square piece of cloth for women that covers the head",
        "leather" to "animal skin for making shoes, bags, clothes, equipment, etc.",
        "lips" to "either of the two soft edges at the opening to the mouth",
        "malaria" to "a serious disease that causes a high temperature and shaking of the body because of mosquito bites",
        "measles" to "a disease that causes small red spots that cover the whole body",
        "necklace" to "a piece of jewellery around the neck",
        "neat" to "tidy and in order; carefully done or arranged",
        "painful" to "causing emotional or physical pain",
        "painkiller" to "a drug to reduce or remove physical pain",
        "patterned" to "with a design with repeated lines, shapes, or colours on the surface",
        "plain" to "not decorated or complicated; simple",
        "ring" to "a circular piece of jewellery for your finger",
        "rucksack" to "a bag that you carry on your back",
        "scarf" to "a piece of cloth worn around the neck or head",
        "self-care" to "the practice of doing activities that improve your well-being or help you reduce stress",
        "smart casual" to "a style of dressing that is not completely formal",
        "social connection" to "the relationships and interactions people have with others",
        "sore throat" to "a pain in the throat because of a cold or another virus",
        "stomach ache" to "pain in or near your stomach",
        "striped" to "marked with a pattern of stripes",
        "stylish" to "fashionable and attractive",
        "sustainability" to "the ability to continue for a long time without causing damage to the environment",
        "tie" to "a long, thin piece of material that is under a shirt collar with a knot at the front",
        "tongue" to "the soft part in the mouth that moves around for tasting, swallowing, speaking, etc.",
        "toothache" to "pain in or near a tooth",
        "trendy" to "very fashionable and popular at the moment",
        "vintage" to "classic, high quality, and from an earlier period",
        "vomit" to "to bring food from the stomach out through the mouth",
        "watch" to "a small clock that you wear on your wrist",
        "well-dressed" to "wearing neat, elegant, and attractive clothes"
    )

    // =========================================================================
    // 10. SINIF 4. TEMA: QUIZZES & TESTS (20 Questions - 2 Tests)
    // =========================================================================
    val grade10Theme4QuizQuestions: List<Grade8TestQuestion> = listOf(
        // Set 1 (Exercise 3: 10 questions)
        Grade8TestQuestion(
            id = "g10_t4_q1",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "1. Before lunch is served, please help me _____ by placing forks and glasses on the cloth.",
            optionA = "set the table",
            optionB = "commute",
            optionC = "do the laundry",
            optionD = "ride a horse",
            correctOption = "A",
            explanation = "Set the table (masayı hazırlamak / kurmak), yemek öncesinde tabak, çatal ve bardakları masaya yerleştirmektir.",
            illustrationEmoji = "🍽️"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q2",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "2. I need to _____ because all my shirts and trousers are wrinkled after washing.",
            optionA = "do the ironing",
            optionB = "do the dusting",
            optionC = "commute",
            optionD = "set the table",
            correctOption = "A",
            explanation = "Do the ironing (ütü yapmak), kırışmış giysileri ütü ile düzeltme ev işidir.",
            illustrationEmoji = "👔"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q3",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "3. On weekends, everyone in our house helps _____ like sweeping, washing, and vacuuming.",
            optionA = "do household chores",
            optionB = "commute",
            optionC = "play badminton",
            optionD = "ride a horse",
            correctOption = "A",
            explanation = "Do household chores (ev işlerini yapmak), evdeki temizlik, toplama ve düzenleme işlerini yapmaktır.",
            illustrationEmoji = "🧺"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q4",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "4. Use a microfiber cloth to _____ from the bookshelf and television screen.",
            optionA = "do the dusting",
            optionB = "do the laundry",
            optionC = "set the table",
            optionD = "commute",
            correctOption = "A",
            explanation = "Do the dusting (toz almak), mobilya veya eşyaların üzerindeki tozları bezle temizlemektir.",
            illustrationEmoji = "🧹"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q5",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "5. Every Saturday, we load the washing machine and wash all bed sheets to _____.",
            optionA = "do the laundry",
            optionB = "do the dusting",
            optionC = "set the table",
            optionD = "ride a horse",
            correctOption = "A",
            explanation = "Do the laundry (çamaşır yıkamak), kirli giysi, havlu ve çarşafları yıkama işidir.",
            illustrationEmoji = "🧼"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q6",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "6. A fast-paced movie filled with suspense, tension, and surprising twists is a _____.",
            optionA = "thriller",
            optionB = "sitcom",
            optionC = "treehouse",
            optionD = "distant relative",
            correctOption = "A",
            explanation = "Thriller (gerilim filmi), yüksek gerilim ve heyecan dolu film türüdür.",
            illustrationEmoji = "⚡"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q7",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "7. Spooky movies about haunted houses and monsters that scare viewers are called _____.",
            optionA = "horror films",
            optionB = "romantic comedies",
            optionC = "sitcoms",
            optionD = "houseboats",
            correctOption = "A",
            explanation = "Horror films (korku filmleri), ürkütücü ve korkutucu unsurlar içeren film türüdür.",
            illustrationEmoji = "👻"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q8",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "8. People who enjoy lighthearted love stories with happy endings usually watch _____.",
            optionA = "romantic comedies",
            optionB = "thrillers",
            optionC = "horror films",
            optionD = "extreme sports",
            correctOption = "A",
            explanation = "Romantic comedies (romantik komedi filmleri), neşeli ve mutlu sonla biten romantik filmlerdir.",
            illustrationEmoji = "🍿"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q9",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "9. He goes _____ around the neighborhood park every morning at a slow, steady pace.",
            optionA = "jogging",
            optionB = "rafting",
            optionC = "skiing",
            optionD = "surfing",
            correctOption = "A",
            explanation = "Jogging (tempolu hafif koşu), form tutmak için yapılan hafif tempolu koşudur.",
            illustrationEmoji = "🏃"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q10",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "10. They organized an intensive week-long _____ expedition through the steep Himalayan peaks.",
            optionA = "trekking",
            optionB = "sitcom",
            optionC = "sibling",
            optionD = "hut",
            correctOption = "A",
            explanation = "Trekking (uzun doğa / dağ yürüyüşü), zorlu arazilerde yapılan uzun yürüyüş sporudur.",
            illustrationEmoji = "🧗"
        ),
        // Set 2 (Exercise 4: 10 questions)
        Grade8TestQuestion(
            id = "g10_t4_q11",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "11. We booked a winter cabin in the Alps so that we could enjoy alpine _____ on snowy slopes.",
            optionA = "skiing",
            optionB = "surfing",
            optionC = "rafting",
            optionD = "archery",
            correctOption = "A",
            explanation = "Skiing (kayak sporu), karlı zeminlerde kayak takımlarıyla yapılan kış sporudur.",
            illustrationEmoji = "⛷️"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q12",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "12. She jumped into the heated indoor pool to practice her backstroke during her daily _____ session.",
            optionA = "swimming",
            optionB = "cycling",
            optionC = "trekking",
            optionD = "archery",
            correctOption = "A",
            explanation = "Swimming (yüzme), su içinde kulaç atarak yapılan spordur.",
            illustrationEmoji = "🏊"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q13",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "13. Two players need light rackets and a shuttlecock when _____ in the backyard.",
            optionA = "playing badminton",
            optionB = "horse riding",
            optionC = "jogging",
            optionD = "doing the laundry",
            correctOption = "A",
            explanation = "Playing badminton (badminton oynama), raket ve tüytopla oynanan spordur.",
            illustrationEmoji = "🏸"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q14",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "14. A small circular shelter constructed entirely out of blocks of hardened snow is an _____.",
            optionA = "igloo",
            optionB = "attached house",
            optionC = "farmhouse",
            optionD = "houseboat",
            correctOption = "A",
            explanation = "Igloo (iglo), sertleşmiş kar bloklarından inşa edilen kubbe biçimli Eskimo evidir.",
            illustrationEmoji = "🧊"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q15",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "15. A child who has neither a brother nor a sister does not have any _____.",
            optionA = "siblings",
            optionB = "distant relatives",
            optionC = "sitcoms",
            optionD = "extreme sports",
            correctOption = "A",
            explanation = "Siblings (kardeşler), aynı ebeveynlerden doğan erkek ve kız kardeşlerdir.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q16",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "16. He lives in an agricultural village where his main residence is an old brick _____.",
            optionA = "farmhouse",
            optionB = "houseboat",
            optionC = "attached house",
            optionD = "igloo",
            correctOption = "A",
            explanation = "Farmhouse (çiftlik evi), tarım ve hayvancılık yapılan çiftlik arazisindeki ana konuttur.",
            illustrationEmoji = "🏡"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q17",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "17. Travelling an hour by subway back and forth between your home and office every single day is called to _____.",
            optionA = "commute",
            optionB = "trek",
            optionC = "hike",
            optionD = "raft",
            correctOption = "A",
            explanation = "Commute (ev-iş arası gidip gelmek), ev ile iş arasında düzenli yolculuk yapmaktır.",
            illustrationEmoji = "🚆"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q18",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "18. The family unit consisting of only father, mother, and children is known as a _____.",
            optionA = "nuclear family",
            optionB = "distant relative",
            optionC = "attached house",
            optionD = "sitcom",
            correctOption = "A",
            explanation = "Nuclear family (çekirdek aile), anne, baba ve çocuklardan oluşan temel aile yapısıdır.",
            illustrationEmoji = "🏠"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q19",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "19. We built a tiny hideout among tree branches known as a _____ for the kids to play in.",
            optionA = "treehouse",
            optionB = "hut",
            optionC = "houseboat",
            optionD = "igloo",
            correctOption = "A",
            explanation = "Treehouse (ağaç ev), ağaç dalları arasına çocukların oynaması için kurulan küçük ahşap evdir.",
            illustrationEmoji = "🌳"
        ),
        Grade8TestQuestion(
            id = "g10_t4_q20",
            unitTitle = "Theme 4: Family Life & Home",
            questionText = "20. A rough wooden or mud shelter built in a remote forest clearing is a _____.",
            optionA = "hut",
            optionB = "farmhouse",
            optionC = "attached house",
            optionD = "nuclear family",
            correctOption = "A",
            explanation = "Hut (kulübe), ahşap veya sazdan yapılmış küçük ve sade barınaktır.",
            illustrationEmoji = "🛖"
        )
    )

    val grade10Theme4Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Household Chores, Daily Routines & Leisure",
            description = "Ev İşleri, Günlük Rutinler ve Eğlence Testi (10 Soru)",
            questions = grade10Theme4QuizQuestions.take(10)
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Housing Types, Family Units & Outdoor Sports",
            description = "Konut Türleri, Aile Yapısı ve Doğa Sporları Testi (10 Soru)",
            questions = grade10Theme4QuizQuestions.drop(10)
        )
    )

    // =========================================================================
    // 10. SINIF 4. TEMA: FILL IN THE BLANKS (2 Exercises x 10 Sentences)
    // =========================================================================

    // Exercise 1: commute – do household chores – do the dusting – do the ironing – do the laundry – farmhouse – houseboat – immediate family – set the table – sibling
    val grade10Theme4Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Household Tasks, Family & Living Spaces",
        wordBank = listOf("commute", "do household chores", "do the dusting", "do the ironing", "do the laundry", "farmhouse", "houseboat", "immediate family", "set the table", "sibling"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t4_ex1_s1",
                label = "1.",
                beforeBlank = "My brother lives on a ",
                afterBlank = " moored along the quiet river canal.",
                correctAnswer = "houseboat",
                hintTr = "yüzen ev / konut tekne",
                emoji = "🚤"
            ),
            BlankFillItem(
                id = "g10_t4_ex1_s2",
                label = "2.",
                beforeBlank = "Dinner is almost ready, so can you please go and ",
                afterBlank = "?",
                correctAnswer = "set the table",
                hintTr = "masayı hazırlamak",
                emoji = "🍽️"
            ),
            BlankFillItem(
                id = "g10_t4_ex1_s3",
                label = "3.",
                beforeBlank = "We share a large ",
                afterBlank = " where my parents keep cattle and grow vegetables.",
                correctAnswer = "farmhouse",
                hintTr = "çiftlik evi",
                emoji = "🏡"
            ),
            BlankFillItem(
                id = "g10_t4_ex1_s4",
                label = "4.",
                beforeBlank = "It takes him forty-five minutes to ",
                afterBlank = " by passenger train to his workplace.",
                correctAnswer = "commute",
                hintTr = "ev-iş arası gidip gelmek",
                emoji = "🚆"
            ),
            BlankFillItem(
                id = "g10_t4_ex1_s5",
                label = "5.",
                beforeBlank = "I don't have any ",
                afterBlank = "; I am an only child.",
                correctAnswer = "sibling",
                hintTr = "kardeş",
                emoji = "🤝"
            ),
            BlankFillItem(
                id = "g10_t4_ex1_s6",
                label = "6.",
                beforeBlank = "You need an ironing board to ",
                afterBlank = " properly before hanging up your suits.",
                correctAnswer = "do the ironing",
                hintTr = "ütü yapmak",
                emoji = "👔"
            ),
            BlankFillItem(
                id = "g10_t4_ex1_s7",
                label = "7.",
                beforeBlank = "Our ",
                afterBlank = " gathered around the living room fireplace for New Year's Eve.",
                correctAnswer = "immediate family",
                hintTr = "çekirdek aile (birinci derece)",
                emoji = "👨‍👩‍👧‍👦"
            ),
            BlankFillItem(
                id = "g10_t4_ex1_s8",
                label = "8.",
                beforeBlank = "Take this soft duster and ",
                afterBlank = " from the top shelves.",
                correctAnswer = "do the dusting",
                hintTr = "toz almak",
                emoji = "🧹"
            ),
            BlankFillItem(
                id = "g10_t4_ex1_s9",
                label = "9.",
                beforeBlank = "In our home, children learn responsibility by helping their parents ",
                afterBlank = ".",
                correctAnswer = "do household chores",
                hintTr = "ev işlerini yapmak",
                emoji = "🧺"
            ),
            BlankFillItem(
                id = "g10_t4_ex1_s10",
                label = "10.",
                beforeBlank = "I must ",
                afterBlank = " today because I do not have a single clean shirt left in my wardrobe.",
                correctAnswer = "do the laundry",
                hintTr = "çamaşır yıkamak",
                emoji = "🧼"
            )
        )
    )

    // Exercise 2: archery – attached house – cycling – extreme sports – horror films – igloo – rafting – romantic comedies – sitcoms – treehouse
    val grade10Theme4Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Sports, Entertainment & Housing",
        wordBank = listOf("archery", "attached house", "cycling", "extreme sports", "horror films", "igloo", "rafting", "romantic comedies", "sitcoms", "treehouse"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t4_ex2_s1",
                label = "1.",
                beforeBlank = "An ",
                afterBlank = " is insulated well enough to keep Arctic hunters warm during blizzards.",
                correctAnswer = "igloo",
                hintTr = "iglo (eskimo kar evi)",
                emoji = "🧊"
            ),
            BlankFillItem(
                id = "g10_t4_ex2_s2",
                label = "2.",
                beforeBlank = "She shoots arrows with extreme accuracy during her weekly ",
                afterBlank = " practice.",
                correctAnswer = "archery",
                hintTr = "okçuluk",
                emoji = "🏹"
            ),
            BlankFillItem(
                id = "g10_t4_ex2_s3",
                label = "3.",
                beforeBlank = "Living in an ",
                afterBlank = " means you have neighbors attached directly on either side.",
                correctAnswer = "attached house",
                hintTr = "bitişik nizam ev",
                emoji = "🏘️"
            ),
            BlankFillItem(
                id = "g10_t4_ex2_s4",
                label = "4.",
                beforeBlank = "I avoid watching ",
                afterBlank = " before going to bed because they give me scary nightmares.",
                correctAnswer = "horror films",
                hintTr = "korku filmleri",
                emoji = "👻"
            ),
            BlankFillItem(
                id = "g10_t4_ex2_s5",
                label = "5.",
                beforeBlank = "The children spent the whole sunny afternoon reading comics up in their ",
                afterBlank = ".",
                correctAnswer = "treehouse",
                hintTr = "ağaç ev",
                emoji = "🌳"
            ),
            BlankFillItem(
                id = "g10_t4_ex2_s6",
                label = "6.",
                beforeBlank = "Wearing helmets and vests is mandatory when ",
                afterBlank = " down turbulent river rapids.",
                correctAnswer = "rafting",
                hintTr = "rafting",
                emoji = "🚣"
            ),
            BlankFillItem(
                id = "g10_t4_ex2_s7",
                label = "7.",
                beforeBlank = "If you like humorous episodes about ordinary friends, you will love modern ",
                afterBlank = ".",
                correctAnswer = "sitcoms",
                hintTr = "durum komedisi dizileri (sitcom)",
                emoji = "📺"
            ),
            BlankFillItem(
                id = "g10_t4_ex2_s8",
                label = "8.",
                beforeBlank = "Bungee jumping and skydiving are examples of high-risk ",
                afterBlank = ".",
                correctAnswer = "extreme sports",
                hintTr = "ekstrem sporlar",
                emoji = "🪂"
            ),
            BlankFillItem(
                id = "g10_t4_ex2_s9",
                label = "9.",
                beforeBlank = "My mother watches light-hearted ",
                afterBlank = " because she loves cute romance stories.",
                correctAnswer = "romantic comedies",
                hintTr = "romantik komedi filmleri",
                emoji = "🍿"
            ),
            BlankFillItem(
                id = "g10_t4_ex2_s10",
                label = "10.",
                beforeBlank = "Riding on bicycle tracks is great for cardiovascular health, so I do ",
                afterBlank = " every weekend.",
                correctAnswer = "cycling",
                hintTr = "bisiklete binme",
                emoji = "🚴"
            )
        )
    )

    // =========================================================================
    // 10. SINIF 4. TEMA: INLINE CHOICES (Choose the Right Word - 20 Items)
    // =========================================================================
    val grade10Theme4InlineChoices: List<InlineChoiceItem> = listOf(
        // Set 1
        InlineChoiceItem(
            prefix = "Every morning, thousands of workers ",
            optionA = "commute",
            optionB = "set the table",
            correctOption = "commute",
            suffix = " from their quiet suburbs to the busy city centre.",
            emoji = "🚆",
            promptHint = "ev-iş arası gidip gelmek"
        ),
        InlineChoiceItem(
            prefix = "The Inuit hunters built a dome-shaped ",
            optionA = "igloo",
            optionB = "farmhouse",
            correctOption = "igloo",
            suffix = " made of compacted blocks of snow.",
            emoji = "🧊",
            promptHint = "iglo (kar evi)"
        ),
        InlineChoiceItem(
            prefix = "We live in an ",
            optionA = "attached house",
            optionB = "treehouse",
            correctOption = "attached house",
            suffix = " which shares a party wall with the house next door.",
            emoji = "🏘️",
            promptHint = "bitişik nizam ev"
        ),
        InlineChoiceItem(
            prefix = "My sister and I built a wooden ",
            optionA = "treehouse",
            optionB = "houseboat",
            correctOption = "treehouse",
            suffix = " high up in the oak tree in our backyard.",
            emoji = "🌳",
            promptHint = "ağaç ev"
        ),
        InlineChoiceItem(
            prefix = "Living on a ",
            optionA = "houseboat",
            optionB = "hut",
            correctOption = "houseboat",
            suffix = " on the river allows them to move their home along the canal.",
            emoji = "🚤",
            promptHint = "yüzen ev"
        ),
        InlineChoiceItem(
            prefix = "They decided to buy a traditional stone ",
            optionA = "farmhouse",
            optionB = "igloo",
            correctOption = "farmhouse",
            suffix = " surrounded by acres of wheat fields.",
            emoji = "🏡",
            promptHint = "çiftlik evi"
        ),
        InlineChoiceItem(
            prefix = "The shepherd rested inside a small wooden ",
            optionA = "hut",
            optionB = "attached house",
            correctOption = "hut",
            suffix = " during the heavy mountain rain.",
            emoji = "🛖",
            promptHint = "kulübe"
        ),
        InlineChoiceItem(
            prefix = "A ",
            optionA = "nuclear family",
            optionB = "distant relative",
            correctOption = "nuclear family",
            suffix = " consists typically of parents and their dependent children living together.",
            emoji = "🏠",
            promptHint = "çekirdek aile"
        ),
        InlineChoiceItem(
            prefix = "He invited all his close brothers, sisters, and parents because they are his ",
            optionA = "immediate family",
            optionB = "sitcoms",
            correctOption = "immediate family",
            suffix = ".",
            emoji = "👨‍👩‍👧‍👦",
            promptHint = "birinci derece aile"
        ),
        InlineChoiceItem(
            prefix = "My great-uncle's grandchild is a ",
            optionA = "distant relative",
            optionB = "sibling",
            correctOption = "distant relative",
            suffix = " whom I only see once every few years.",
            emoji = "👨‍👩‍👦",
            promptHint = "uzak akraba"
        ),
        // Set 2
        InlineChoiceItem(
            prefix = "I have one elder brother and two younger sisters, so I have three ",
            optionA = "siblings",
            optionB = "farmhouses",
            correctOption = "siblings",
            suffix = " in total.",
            emoji = "🤝",
            promptHint = "kardeş"
        ),
        InlineChoiceItem(
            prefix = "In the sport of ",
            optionA = "archery",
            optionB = "cycling",
            correctOption = "archery",
            suffix = ", athletes use a recurve bow to shoot arrows at a circular target.",
            emoji = "🏹",
            promptHint = "okçuluk"
        ),
        InlineChoiceItem(
            prefix = "We put on thick wetsuits and life jackets to go ",
            optionA = "rafting",
            optionB = "skiing",
            correctOption = "rafting",
            suffix = " down the wild mountain river.",
            emoji = "🚣",
            promptHint = "rafting"
        ),
        InlineChoiceItem(
            prefix = "She loves riding her mountain bike on dirt tracks, so ",
            optionA = "cycling",
            optionB = "hiking",
            correctOption = "cycling",
            suffix = " is her primary hobby.",
            emoji = "🚴",
            promptHint = "bisiklete binme"
        ),
        InlineChoiceItem(
            prefix = "On snowy winter slopes, he prefers ",
            optionA = "snowboarding",
            optionB = "surfing",
            correctOption = "snowboarding",
            suffix = " on a single board rather than two skis.",
            emoji = "🏂",
            promptHint = "snowboard"
        ),
        InlineChoiceItem(
            prefix = "They spent the weekend ",
            optionA = "hiking",
            optionB = "jogging",
            correctOption = "hiking",
            suffix = " along the coastal trails to enjoy the fresh ocean breeze.",
            emoji = "🥾",
            promptHint = "doğa yürüyüşü"
        ),
        InlineChoiceItem(
            prefix = "Catching high ocean waves on a surfboard requires balance, making ",
            optionA = "surfing",
            optionB = "swimming",
            correctOption = "surfing",
            suffix = " an exhilarating sport.",
            emoji = "🏄",
            promptHint = "sörf yapma"
        ),
        InlineChoiceItem(
            prefix = "During summer camps, children learn how to saddle and ",
            optionA = "ride a horse",
            optionB = "commute",
            correctOption = "ride a horse",
            suffix = " safely in the paddock.",
            emoji = "🐎",
            promptHint = "ata binmek"
        ),
        InlineChoiceItem(
            prefix = "Many teenagers enjoy dangerous ",
            optionA = "extreme sports",
            optionB = "romantic comedies",
            correctOption = "extreme sports",
            suffix = " like skydiving and rock climbing for the adrenaline rush.",
            emoji = "🪂",
            promptHint = "ekstrem sporlar"
        ),
        InlineChoiceItem(
            prefix = "We love watching funny 20-minute TV ",
            optionA = "sitcoms",
            optionB = "horror films",
            correctOption = "sitcoms",
            suffix = " with recurring characters making silly jokes.",
            emoji = "📺",
            promptHint = "durum komedisi dizileri (sitcom)"
        )
    )

    // =========================================================================
    // 10. SINIF 4. TEMA: DEFINITIONS GLOSSARY (34 entries)
    // =========================================================================
    val grade10Theme4Definitions: Map<String, String> = mapOf(
        "archery" to "the art or sport of shooting arrows with a bow",
        "attached house" to "a house that shares a wall or ceiling/floor with another house",
        "commute" to "to travel regularly between your place of work and your home",
        "cycling" to "the sport or activity of riding a bicycle",
        "distant relative" to "a family member, but not first degree",
        "extreme sports" to "action sports that have a high degree of risk of injury",
        "farmhouse" to "the main house on a farm where the farmer lives",
        "hiking" to "the activity of going for long walks in the country for pleasure",
        "horror films" to "films that include very frightening or unnatural things",
        "houseboat" to "a boat that people use as their home",
        "hut" to "a small, simple building or shelter",
        "igloo" to "a small round house or shelter with blocks of hard snow",
        "immediate family" to "the smallest family unit, including parents, siblings, spouse, and children",
        "jogging" to "the activity of running slowly and steadily as a form of exercise",
        "nuclear family" to "a family group of two parents and their children",
        "playing badminton" to "the activity of playing badminton",
        "rafting" to "the sport or activity of travelling down a river on a raft",
        "ride a horse" to "the sport or activity of horse riding",
        "romantic comedies" to "films about a love story that ends happily",
        "running" to "the action or sport of running",
        "set the table" to "to put a cloth, knives, and forks on the table in preparation for a meal",
        "sibling" to "a brother or sister",
        "sitcoms" to "regular comedy programmes on TV that show the same characters in different funny situations",
        "skiing" to "the sport or activity of moving over snow on skis",
        "snowboarding" to "the sport of moving over snow on a snowboard",
        "surfing" to "the sport of standing on a narrow board and riding on waves",
        "swimming" to "the sport or activity of swimming",
        "thrillers" to "films with exciting stories and suspense",
        "treehouse" to "a tiny house among the branches of a tree for children to play in",
        "trekking" to "walking, especially in mountains and for pleasure and interest",
        "do the dusting" to "the activity of removing dust from furniture, books, etc.",
        "do household chores" to "the activity of doing tasks such as cleaning, washing, and ironing",
        "do the ironing" to "the activity or task of ironing clothes, sheets, etc.",
        "do the laundry" to "the activity of washing dirty clothes, towels, etc."
    )

    // =========================================================================
    // 10. SINIF - TEMA 5 (LIFE IN THE NEIGHBOURHOOD, CITY & SOCIAL LIFE - B1.2)
    // =========================================================================
    val grade10Theme5QuizQuestions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "g10_t5_q1",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "1. The doctor advised him to go for an annual _____ to make sure he was in good health.",
            optionA = "delay",
            optionB = "check-up",
            optionC = "bandage",
            optionD = "popcorn",
            correctOption = "B",
            explanation = "Check-up (genel sağlık taraması), genel sağlık durumunu kontrol etmek için yapılan tıbbi muayenedir.",
            illustrationEmoji = "📋"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q2",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "2. In London, the rapid underground railway network is widely known as _____.",
            optionA = "the ferry",
            optionB = "the lorry",
            optionC = "the Underground",
            optionD = "the tram",
            correctOption = "C",
            explanation = "The Underground (Londra metrosu), şehir altından giden hızlı demiryolu ağıdır.",
            illustrationEmoji = "🚇"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q3",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "3. Our school basketball team participated in an exciting weekend _____ with five other schools.",
            optionA = "tournament",
            optionB = "check-up",
            optionC = "facility",
            optionD = "advice",
            correctOption = "A",
            explanation = "Tournament (turnuva), kazananı belirlemek için yapılan maçlar dizisidir.",
            illustrationEmoji = "🏆"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q4",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "4. He went to the local _____ to pick up the cough syrup that the doctor prescribed.",
            optionA = "sports club",
            optionB = "café",
            optionC = "gym",
            optionD = "pharmacy",
            correctOption = "D",
            explanation = "Pharmacy (eczane), reçeteli ilaçların satıldığı ve hazırlandığı yerdir.",
            illustrationEmoji = "⚕️"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q5",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "5. A large heavy vehicle used for transporting huge containers and cargo by highway is a _____.",
            optionA = "bike",
            optionB = "lorry",
            optionC = "tram",
            optionD = "e-scooter",
            correctOption = "B",
            explanation = "Lorry (kamyon), karayoluyla ağır yük taşımak için kullanılan büyük araçtır.",
            illustrationEmoji = "🚛"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q6",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "6. Elderly people are often more _____ to catching seasonal illnesses during cold winter months.",
            optionA = "affordable",
            optionB = "convenient",
            optionC = "prone",
            optionD = "reliable",
            correctOption = "C",
            explanation = "Prone (meyilli / yatkın), bir hastalığa veya duruma kolayca yakalanma olasılığıdır.",
            illustrationEmoji = "⚠️"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q7",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "7. An electric passenger vehicle that runs on steel tracks laid along the city streets is a _____.",
            optionA = "tram",
            optionB = "lorry",
            optionC = "motorbike",
            optionD = "ship",
            correctOption = "A",
            explanation = "Tram (tramvay), şehir içi raylar üzerinde elektrikle hareket eden yolcu aracıdır.",
            illustrationEmoji = "🚋"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q8",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "8. The doctor gave her valuable _____ on how to improve her sleeping habits.",
            optionA = "delay",
            optionB = "advice",
            optionC = "popcorn",
            optionD = "bandage",
            correctOption = "B",
            explanation = "Advice (tavsiye / öğüt), bir uzmanın verdiği yol gösterici önerilerdir.",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q9",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "9. The seats on the old bus were so hard and _____ that my back hurt after thirty minutes.",
            optionA = "uncomfortable",
            optionB = "eco-friendly",
            optionC = "convenient",
            optionD = "efficient",
            correctOption = "A",
            explanation = "Uncomfortable (rahatsız / konforsuz), oturulduğunda veya giyildiğinde rahat hissettirmeyen şeydir.",
            illustrationEmoji = "😣"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q10",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "10. Living close to your school makes it very easy to go there _____ every morning.",
            optionA = "by ferry",
            optionB = "polluting",
            optionC = "prone",
            optionD = "on foot",
            correctOption = "D",
            explanation = "On foot (yaya olarak / yürüyerek), bir yere araç kullanmadan yürüyerek gitmektir.",
            illustrationEmoji = "🚶"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q11",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "11. Buses, subways, and commuter trains form the backbone of urban _____.",
            optionA = "public transport",
            optionB = "blood pressure",
            optionC = "first-aid kit",
            optionD = "fitness",
            correctOption = "A",
            explanation = "Public transport (toplu taşıma), otobüs, metro ve tren gibi toplu ulaşım sistemleridir.",
            illustrationEmoji = "🚌"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q12",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "12. She exercises regularly with mats and stretching techniques to practice _____ for body posture.",
            optionA = "popcorn",
            optionB = "Pilates",
            optionC = "check-up",
            optionD = "delay",
            correctOption = "B",
            explanation = "Pilates (plates), esneklik ve kas gücünü artıran egzersiz sistemidir.",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q13",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "13. A huge commercial _____ can carry thousands of shipping containers across the ocean.",
            optionA = "motorbike",
            optionB = "tram",
            optionC = "ship",
            optionD = "bike",
            correctOption = "C",
            explanation = "Ship (gemi), deniz yoluyla yük ve yolcu taşıyan devasa su taşıtıdır.",
            illustrationEmoji = "🚢"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q14",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "14. He bought a second-hand car because the price was reasonable and _____.",
            optionA = "time-consuming",
            optionB = "uncomfortable",
            optionC = "polluting",
            optionD = "affordable",
            correctOption = "D",
            explanation = "Affordable (bütçeye uygun / hesaplı), fiyatı bütçeyi zorlamayan, satın alınabilir olan şeydir.",
            illustrationEmoji = "🏷️"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q15",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "15. A well-organized and modern metro line offers a fast and _____ way to move around the city.",
            optionA = "efficient",
            optionB = "unsafe",
            optionC = "uncomfortable",
            optionD = "prone",
            correctOption = "A",
            explanation = "Efficient (verimli / etkili çalışan), zaman kaybetmeden hızlı ve düzenli işleyen sistemdir.",
            illustrationEmoji = "⚡"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q16",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "16. In the evening, I often lie on the bed and _____ on my tablet to read news articles.",
            optionA = "attend",
            optionB = "surf the Net",
            optionC = "join",
            optionD = "chill out",
            correctOption = "B",
            explanation = "Surf the Net (internette gezinmek), internet üzerinde araştırma yapmak veya vakit geçirmektir.",
            illustrationEmoji = "🌐"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q17",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "17. The new sports _____ in our town includes swimming pools, squash courts, and running tracks.",
            optionA = "advice",
            optionB = "facility",
            optionC = "delay",
            optionD = "bandage",
            correctOption = "B",
            explanation = "Facility (tesis / imkân), spor, eğitim veya sağlık gibi özel amaçlar için kurulmuş binalardır.",
            illustrationEmoji = "🏢"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q18",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "18. You can have a light _____ like an apple or a handful of nuts if you feel hungry before dinner.",
            optionA = "bandage",
            optionB = "snack",
            optionC = "vitamin",
            optionD = "tournament",
            correctOption = "B",
            explanation = "Snack (atıştırmalık), ana öğünler arasında tüketilen az miktardaki yiyecektir.",
            illustrationEmoji = "🍎"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q19",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "19. Thousands of delegates will travel to Geneva to _____ the international education conference.",
            optionA = "attend",
            optionB = "surf the Net",
            optionC = "browse",
            optionD = "chill out",
            correctOption = "A",
            explanation = "Attend (katılmak), bir toplantı, konferans veya etkinliğe şahsen iştirak etmektir.",
            illustrationEmoji = "🎟️"
        ),
        Grade8TestQuestion(
            id = "g10_t5_q20",
            unitTitle = "Theme 5: Life in the Neighbourhood, City & Social Life",
            questionText = "20. He needs a fast _____ to travel between different European capitals in just a few hours.",
            optionA = "tram",
            optionB = "ferry",
            optionC = "aeroplane",
            optionD = "bike",
            correctOption = "C",
            explanation = "Aeroplane (uçak), kanatlı ve motorlu hava taşıtı olup uzun mesafeleri hızla kat eder.",
            illustrationEmoji = "✈️"
        )
    )

    val grade10Theme5Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Health, Urban Living & Leisure",
            description = "Sağlık, Şehir Yaşamı ve Boş Zaman Testi (10 Soru)",
            questions = grade10Theme5QuizQuestions.take(10)
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Transport Networks & Daily Life",
            description = "Ulaşım Ağları ve Günlük Yaşam Testi (10 Soru)",
            questions = grade10Theme5QuizQuestions.drop(10)
        )
    )

    val grade10Theme5Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Community, Health & Facilities",
        wordBank = listOf("affordable", "bandage", "café", "check-up", "chill out", "e-scooter", "first-aid kit", "gym", "join", "pharmacist"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t5_ex1_s1",
                label = "1.",
                beforeBlank = "Whenever you go hiking in remote areas, always carry a small ",
                afterBlank = " with disinfectants.",
                correctAnswer = "first-aid kit",
                hintTr = "ilk yardım çantası",
                emoji = "🧰"
            ),
            BlankFillItem(
                id = "g10_t5_ex1_s2",
                label = "2.",
                beforeBlank = "He goes to the local ",
                afterBlank = " every weekday evening to lift weights and stay in shape.",
                correctAnswer = "gym",
                hintTr = "spor salonu",
                emoji = "🏋️"
            ),
            BlankFillItem(
                id = "g10_t5_ex1_s3",
                label = "3.",
                beforeBlank = "We looked for an ",
                afterBlank = " apartment that fit within our monthly student budget.",
                correctAnswer = "affordable",
                hintTr = "bütçeye uygun / hesaplı",
                emoji = "🏷️"
            ),
            BlankFillItem(
                id = "g10_t5_ex1_s4",
                label = "4.",
                beforeBlank = "She asked the ",
                afterBlank = " how many times a day she needed to take the antibiotics.",
                correctAnswer = "pharmacist",
                hintTr = "eczacı",
                emoji = "🧑‍⚕️"
            ),
            BlankFillItem(
                id = "g10_t5_ex1_s5",
                label = "5.",
                beforeBlank = "After working hard all week, he loves to stay at home on Sunday just to ",
                afterBlank = ".",
                correctAnswer = "chill out",
                hintTr = "kafa dinlemek / rahatlamak",
                emoji = "🛋️"
            ),
            BlankFillItem(
                id = "g10_t5_ex1_s6",
                label = "6.",
                beforeBlank = "The nurse wrapped a supportive elastic ",
                afterBlank = " around his injured ankle.",
                correctAnswer = "bandage",
                hintTr = "sargı bezi / bandaj",
                emoji = "🩹"
            ),
            BlankFillItem(
                id = "g10_t5_ex1_s7",
                label = "7.",
                beforeBlank = "He rode a rented ",
                afterBlank = " along the harbor bike path to reach his office quickly.",
                correctAnswer = "e-scooter",
                hintTr = "elektrikli scooter",
                emoji = "🛴"
            ),
            BlankFillItem(
                id = "g10_t5_ex1_s8",
                label = "8.",
                beforeBlank = "My doctor scheduled a routine medical ",
                afterBlank = " for next Monday morning.",
                correctAnswer = "check-up",
                hintTr = "genel sağlık taraması / check-up",
                emoji = "📋"
            ),
            BlankFillItem(
                id = "g10_t5_ex1_s9",
                label = "9.",
                beforeBlank = "We sat at an outdoor table of the corner ",
                afterBlank = " to drink tea and chat.",
                correctAnswer = "café",
                hintTr = "kafe",
                emoji = "☕"
            ),
            BlankFillItem(
                id = "g10_t5_ex1_s10",
                label = "10.",
                beforeBlank = "Would you like to ",
                afterBlank = " our neighborhood cycling club this spring?",
                correctAnswer = "join",
                hintTr = "katılmak / üye olmak",
                emoji = "🤝"
            )
        )
    )

    val grade10Theme5Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Transport, Health & Urban Routine",
        wordBank = listOf("blood pressure", "delay", "efficient", "on foot", "public transport", "reliable", "the Underground", "time-consuming", "tournament", "tram"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t5_ex2_s1",
                label = "1.",
                beforeBlank = "Using ",
                afterBlank = " like trains and buses is much better for the environment than driving alone.",
                correctAnswer = "public transport",
                hintTr = "toplu taşıma",
                emoji = "🚌"
            ),
            BlankFillItem(
                id = "g10_t5_ex2_s2",
                label = "2.",
                beforeBlank = "Taking ",
                afterBlank = " is the fastest way to get across central London without sitting in street traffic.",
                correctAnswer = "the Underground",
                hintTr = "metro (Londra metrosu)",
                emoji = "🚇"
            ),
            BlankFillItem(
                id = "g10_t5_ex2_s3",
                label = "3.",
                beforeBlank = "The electric ",
                afterBlank = " glides smoothly on rails down the main avenue of the city.",
                correctAnswer = "tram",
                hintTr = "tramvay",
                emoji = "🚋"
            ),
            BlankFillItem(
                id = "g10_t5_ex2_s4",
                label = "4.",
                beforeBlank = "Walking to school ",
                afterBlank = " takes only ten minutes because my house is just three blocks away.",
                correctAnswer = "on foot",
                hintTr = "yaya olarak / yürüyerek",
                emoji = "🚶"
            ),
            BlankFillItem(
                id = "g10_t5_ex2_s5",
                label = "5.",
                beforeBlank = "The doctor warned him that eating too much salty food could increase his ",
                afterBlank = ".",
                correctAnswer = "blood pressure",
                hintTr = "tansiyon / kan basıncı",
                emoji = "🩺"
            ),
            BlankFillItem(
                id = "g10_t5_ex2_s6",
                label = "6.",
                beforeBlank = "Our flight experienced a three-hour ",
                afterBlank = " due to heavy fog over the runway.",
                correctAnswer = "delay",
                hintTr = "gecikme / erteleme",
                emoji = "⏳"
            ),
            BlankFillItem(
                id = "g10_t5_ex2_s7",
                label = "7.",
                beforeBlank = "His old bicycle is incredibly ",
                afterBlank = "; it has never broken down in four years.",
                correctAnswer = "reliable",
                hintTr = "güvenilir",
                emoji = "🛡️"
            ),
            BlankFillItem(
                id = "g10_t5_ex2_s8",
                label = "8.",
                beforeBlank = "Writing long essays by hand is far more ",
                afterBlank = " than typing them on a laptop.",
                correctAnswer = "time-consuming",
                hintTr = "zaman alan / vakit kaybettiren",
                emoji = "⌛"
            ),
            BlankFillItem(
                id = "g10_t5_ex2_s9",
                label = "9.",
                beforeBlank = "Our school volleyball team trained diligently to win the regional autumn ",
                afterBlank = ".",
                correctAnswer = "tournament",
                hintTr = "turnuva",
                emoji = "🏆"
            ),
            BlankFillItem(
                id = "g10_t5_ex2_s10",
                label = "10.",
                beforeBlank = "A well-planned metro system is an ",
                afterBlank = " method for transporting thousands of commuters quickly.",
                correctAnswer = "efficient",
                hintTr = "verimli / etkili çalışan",
                emoji = "⚡"
            )
        )
    )

    val grade10Theme5InlineChoices: List<InlineChoiceItem> = listOf(
        InlineChoiceItem("g10_t5_ic_1", "Riding an electric bicycle is an ", "eco-friendly", "polluting", "eco-friendly", " way to travel because it does not produce exhaust fumes.", "🌱", "Select the word for green travel."),
        InlineChoiceItem("g10_t5_ic_2", "Taking the train instead of driving in heavy traffic was a great ", "time-saving", "time-consuming", "time-saving", " choice.", "⏱️", "Choose the time benefit."),
        InlineChoiceItem("g10_t5_ic_3", "We met our friends at a small ", "café", "lorry", "café", " to drink coffee and eat dessert.", "☕", "Select the dining place."),
        InlineChoiceItem("g10_t5_ic_4", "The doctor wrapped a clean white ", "bandage", "vitamin", "bandage", " around his sprained wrist.", "🩹", "Select the medical wrap."),
        InlineChoiceItem("g10_t5_ic_5", "She goes to the ", "gym", "pharmacy", "gym", " three times a week to lift weights and use the treadmill.", "🏋️", "Select the fitness place."),
        InlineChoiceItem("g10_t5_ic_6", "Walking alone through that dark, unlit alley late at night is completely ", "unsafe", "convenient", "unsafe", ".", "🚨", "Select the safety adjective."),
        InlineChoiceItem("g10_t5_ic_7", "He took a two-wheel ", "e-scooter", "ferry", "e-scooter", " and zipped quickly down the bike lane to reach work.", "🛴", "Select the electric vehicle."),
        InlineChoiceItem("g10_t5_ic_8", "We boarded the morning ", "ferry", "aeroplane", "ferry", " to travel across the river with our car.", "⛴️", "Select the water transport."),
        InlineChoiceItem("g10_t5_ic_9", "He stayed on the sofa all Sunday afternoon just to ", "chill out", "attend", "chill out", " and listen to calm music.", "🛋️", "Select the relaxation phrase."),
        InlineChoiceItem("g10_t5_ic_10", "You must show your prescription to the ", "pharmacist", "passenger", "pharmacist", " before you can get the pills.", "🧑‍⚕️", "Select the medical professional."),
        InlineChoiceItem("g10_t5_ic_11", "Using modern online banking is very ", "convenient", "uncomfortable", "convenient", " because you can pay your bills anytime from home.", "👌", "Select the practicality adjective."),
        InlineChoiceItem("g10_t5_ic_12", "An old diesel truck is very ", "polluting", "eco-friendly", "polluting", " because it emits thick black smoke into the air.", "🏭", "Select the environmental impact."),
        InlineChoiceItem("g10_t5_ic_13", "We had to wait two extra hours at the airport because of an unexpected flight ", "delay", "facility", "delay", ".", "⏳", "Select the waiting situation."),
        InlineChoiceItem("g10_t5_ic_14", "She decided to ", "join", "browse", "join", " our local running team to prepare for the marathon together.", "🤝", "Select the membership action."),
        InlineChoiceItem("g10_t5_ic_15", "Doing the dishes by hand without a dishwasher can be quite ", "time-consuming", "affordable", "time-consuming", " when you have many guests.", "⌛", "Select the duration adjective."),
        InlineChoiceItem("g10_t5_ic_16", "Every driver should keep a well-stocked ", "first-aid kit", "sports club", "first-aid kit", " in their car in case of minor injuries.", "🧰", "Select the emergency supplies."),
        InlineChoiceItem("g10_t5_ic_17", "The nurse wrapped a cuff around his arm to measure his ", "blood pressure", "public transport", "blood pressure", ".", "🩺", "Select the vital sign."),
        InlineChoiceItem("g10_t5_ic_18", "We ordered a large bucket of salty ", "popcorn", "bandage", "popcorn", " before the movie started at the cinema.", "🍿", "Select the cinema snack."),
        InlineChoiceItem("g10_t5_ic_19", "She likes to ", "browse", "commute", "browse", " inside clothing boutiques even when she does not plan to buy anything.", "🛍️", "Select the shopping action."),
        InlineChoiceItem("g10_t5_ic_20", "Oranges and lemons are rich in ", "vitamin", "snack", "vitamin", " C, which helps protect your body from catching a cold.", "🍊", "Select the nutrient.")
    )

    val grade10Theme5Definitions: Map<String, String> = mapOf(
        "advice" to "an opinion or suggestion about what someone should do",
        "aeroplane" to "a flying vehicle with wings and one or more engines",
        "affordable" to "cheap enough that people can afford to pay it or buy it",
        "attend" to "to go to an event, place, etc.",
        "bandage" to "a piece of cloth that protects or supports an injured part of the body",
        "bike" to "a light vehicle with two wheels that someone rides by pushing the pedals",
        "blood pressure" to "the force of blood as it moves around the body",
        "browse" to "to look at things in a shop in the hope of finding something interesting or useful",
        "café" to "a small restaurant that serves drinks, simple meals, and snacks",
        "check-up" to "a medical examination to test a person's general state of health",
        "chill out" to "to spend time relaxing",
        "city" to "a large town",
        "convenient" to "useful, easy or quick to do; not causing problems",
        "delay" to "extra waiting time before something starts or finishes",
        "e-scooter" to "a small, electric vehicle that a person rides while s/he is standing on it",
        "eco-friendly" to "not harmful to the environment",
        "efficient" to "working or operating quickly and effectively in an organised way",
        "facility" to "a place or building that people use for a special activity, such as sport, study, or healthcare",
        "ferry" to "a boat or ship that carries people, vehicles, or goods across a body of water",
        "first-aid kit" to "a set of medical supplies for treating small injuries or emergencies",
        "fitness" to "the state of being physically healthy and strong",
        "gym" to "a room or hall with equipment for doing physical exercise",
        "hospital" to "a place for medical care by doctors and nurses",
        "join" to "to become a member of an organisation, a company, a club, etc.",
        "lorry" to "a large vehicle for carrying heavy loads by road",
        "medicine" to "a substance people take to treat illnesses or injuries",
        "motorbike" to "a vehicle with two wheels and an engine",
        "neighbourhood" to "a district or an area of a town and the people who live there",
        "on foot" to "by walking from one place to another",
        "pharmacy" to "a shop or part of a shop that sells medicines",
        "pharmacist" to "a person who prepares and sells medicine in a pharmacy",
        "pilates" to "a system of exercises to strengthen muscles and improve flexibility",
        "polluting" to "causing dirty air, water, or land",
        "popcorn" to "a snack of corn grains that burst and become white when heated",
        "prone" to "likely to suffer from something or to do something bad",
        "public transport" to "a system of buses, trains, etc. that operate at regular times on fixed routes",
        "reliable" to "something that works well every time and you can trust",
        "ship" to "a large boat that carries people or goods by sea",
        "snack" to "a small amount of food that one eats between meals",
        "sports club" to "a place for doing sports or exercise, often with special equipment",
        "surf the net" to "to use the Internet",
        "the underground" to "a railway system that runs in a city",
        "time-consuming" to "taking or needing a lot of time",
        "time-saving" to "shortening the length of time that one needs for an operation, activity, etc",
        "tournament" to "a sports competition with several matches to find a winner",
        "tram" to "an electric vehicle that carries passengers in a city and moves along rails in the road",
        "transport" to "a system for carrying people or goods from one place to another by using vehicles",
        "uncomfortable" to "unpleasant to wear, sit on, etc.",
        "unsafe" to "not safe; dangerous",
        "vitamin" to "a natural substance in food that helps the body stay healthy"
    )

    // =========================================================================
    // 10. SINIF - TEMA 6 (LIFE IN THE WORLD & CULTURE - B1.2)
    // =========================================================================
    val grade10Theme6QuizQuestions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "g10_t6_q1",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "1. The person who sits at the store counter and collects payments from customers is a _____.",
            optionA = "cashier",
            optionB = "trolley",
            optionC = "starter",
            optionD = "steak",
            correctOption = "A",
            explanation = "Cashier (kasiyer), mağazada veya restoranda ödemeleri alan görevlidir.",
            illustrationEmoji = "🧾"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q2",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "2. He loves starting his day with a crunchy bowl of whole-grain _____ and warm milk.",
            optionA = "cereal",
            optionB = "chopsticks",
            optionC = "pasta",
            optionD = "steak",
            correctOption = "A",
            explanation = "Cereal (kahvaltılık gevrek / tahıl), sütle tüketilen tahıllı kahvaltılık yiyecektir.",
            illustrationEmoji = "🥣"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q3",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "3. A citizen of Cairo or someone from the land of the ancient pyramids is an _____.",
            optionA = "Egyptian",
            optionB = "Argentinian",
            optionC = "Belgian",
            optionD = "Swiss",
            correctOption = "A",
            explanation = "Egyptian (Mısırlı / Mısır'a ait), Mısır vatandaşı veya kültürüne ait olan demektir.",
            illustrationEmoji = "🇪🇬"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q4",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "4. Potatoes and fish cooked inside a dry, hot oven are _____.",
            optionA = "baked",
            optionB = "fried",
            optionC = "halal",
            optionD = "vegan",
            correctOption = "A",
            explanation = "Baked (fırında pişmiş), fırının kuru sıcağında pişirilmiş yiyecekleri ifade eder.",
            illustrationEmoji = "🥔"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q5",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "5. People who need to manage their blood sugar often choose _____ drinks sweetened naturally.",
            optionA = "sugar-free",
            optionB = "savoury",
            optionC = "dairy-free",
            optionD = "baked",
            correctOption = "A",
            explanation = "Sugar-free (şekersiz), ilave rafine şeker içermeyen gıda veya içecektir.",
            illustrationEmoji = "🍬"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q6",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "6. A passport holder from Brussels or someone born in Belgium is _____.",
            optionA = "Belgian",
            optionB = "Polish",
            optionC = "Brazilian",
            optionD = "Swedish",
            correctOption = "A",
            explanation = "Belgian (Belçikalı / Belçika'ya ait), Belçika vatandaşı veya menşeli demektir.",
            illustrationEmoji = "🇧🇪"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q7",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "7. The largest and most substantial portion of a dinner meal is the _____.",
            optionA = "main course",
            optionB = "starter",
            optionC = "dessert",
            optionD = "discount",
            correctOption = "A",
            explanation = "Main course (ana yemek), bir öğünün en doyurucu ve temel tabağıdır.",
            illustrationEmoji = "🍽️"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q8",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "8. Chicken skewers cooked over glowing hot coals on a metal frame are _____.",
            optionA = "grilled",
            optionB = "boiled",
            optionC = "baked",
            optionD = "sugar-free",
            correctOption = "A",
            explanation = "Grilled (ızgara yapılmış), ızgara teli üzerinde ateş veya kömür közünde pişirilendir.",
            illustrationEmoji = "🥩"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q9",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "9. Salted roasted nuts, cheese sticks, and pretzels are examples of _____ snacks.",
            optionA = "savoury",
            optionB = "sweet",
            optionC = "dessert",
            optionD = "dairy-free",
            correctOption = "A",
            explanation = "Savoury (tuzlu / iştah açıcı lezzetli), tatlı olmayan, tuzlu ve baharatlı lezzetlerdir.",
            illustrationEmoji = "🥨"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q10",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "10. Brazil is the largest country located on the continent of _____.",
            optionA = "South America",
            optionB = "North America",
            optionC = "Europe",
            optionD = "Antarctica",
            correctOption = "A",
            explanation = "South America (Güney Amerika), Brezilya ve Arjantin gibi ülkelerin bulunduğu kıtadır.",
            illustrationEmoji = "🌄"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q11",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "11. The famous chocolate, watches, and alpine resorts are from _____ culture.",
            optionA = "Swiss",
            optionB = "Egyptian",
            optionC = "Hungarian",
            optionD = "Polish",
            correctOption = "A",
            explanation = "Swiss (İsviçreli / İsviçre'ye ait), İsviçre'nin ünlü çikolatası ve saatleriyle anılır.",
            illustrationEmoji = "🇨🇭"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q12",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "12. A person born in Buenos Aires has an _____ nationality.",
            optionA = "Argentinian",
            optionB = "Brazilian",
            optionC = "Portuguese",
            optionD = "Finnish",
            correctOption = "A",
            explanation = "Argentinian (Arjantinli), Arjantin vatandaşı veya kültürüne ait kişidir.",
            illustrationEmoji = "🇦🇷"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q13",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "13. The continent that includes Canada, the United States, and Mexico is _____.",
            optionA = "North America",
            optionB = "South America",
            optionC = "Africa",
            optionD = "Asia",
            correctOption = "A",
            explanation = "North America (Kuzey Amerika), Kanada, ABD ve Meksika'yı kapsayan kıtadır.",
            illustrationEmoji = "🌎"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q14",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "14. Lisbon is the coastal capital city where the _____ people live.",
            optionA = "Portuguese",
            optionB = "Dutch",
            optionC = "Danish",
            optionD = "Czech",
            correctOption = "A",
            explanation = "Portuguese (Portekizli), başkenti Lizbon olan Portekiz halkını ifade eder.",
            illustrationEmoji = "🇵🇹"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q15",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "15. People from the Netherlands who speak the Netherlandic tongue are called _____.",
            optionA = "Dutch",
            optionB = "Danish",
            optionC = "Finnish",
            optionD = "Belgian",
            correctOption = "A",
            explanation = "Dutch (Hollandalı), Hollanda halkına ve diline verilen addır.",
            illustrationEmoji = "🇳🇱"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q16",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "16. The largest continent on our planet by both land area and population is _____.",
            optionA = "Asia",
            optionB = "Europe",
            optionC = "Australia",
            optionD = "Africa",
            correctOption = "A",
            explanation = "Asia (Asya), yeryüzünün en büyük yüzölçümüne ve nüfusuna sahip kıtasıdır.",
            illustrationEmoji = "🌏"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q17",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "17. A citizen born in Stockholm holds a _____ passport.",
            optionA = "Swedish",
            optionB = "Swiss",
            optionC = "Czech",
            optionD = "Finnish",
            correctOption = "A",
            explanation = "Swedish (İsveçli), başkenti Stokholm olan İsveç vatandaşıdır.",
            illustrationEmoji = "🇸🇪"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q18",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "18. Warsaw is the cultural and political capital of the _____ nation.",
            optionA = "Polish",
            optionB = "Hungarian",
            optionC = "Belgian",
            optionD = "Egyptian",
            correctOption = "A",
            explanation = "Polish (Polonyalı / Leh), başkenti Varşova olan Polonya milletidir.",
            illustrationEmoji = "🇵🇱"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q19",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "19. Prague is the historic capital city where the _____ people live.",
            optionA = "Czech",
            optionB = "Danish",
            optionC = "Dutch",
            optionD = "Swiss",
            correctOption = "A",
            explanation = "Czech (Çek), başkenti Prag olan Çekya halkını tanımlar.",
            illustrationEmoji = "🇨🇿"
        ),
        Grade8TestQuestion(
            id = "g10_t6_q20",
            unitTitle = "Theme 6: Life in the World & Culture",
            questionText = "20. Helsinki is the cold northern capital where _____ citizens reside.",
            optionA = "Finnish",
            optionB = "Swedish",
            optionC = "Danish",
            optionD = "Belgian",
            correctOption = "A",
            explanation = "Finnish (Finlandiyalı / Fin), başkenti Helsinki olan Finlandiya vatandaşıdır.",
            illustrationEmoji = "🇫🇮"
        )
    )

    val grade10Theme6Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Global Cuisine, Dining & Continents",
            description = "Dünya Mutfağı, Yeme-İçme ve Kıtalar Testi (10 Soru)",
            questions = grade10Theme6QuizQuestions.take(10)
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: World Nationalities & Geography",
            description = "Dünya Milletleri ve Coğrafya Testi (10 Soru)",
            questions = grade10Theme6QuizQuestions.drop(10)
        )
    )

    val grade10Theme6Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Dining, Markets & Food Delights",
        wordBank = listOf("cashier", "chopsticks", "croissant", "delicious", "discount", "French fries", "home-made", "receipt", "steak", "trolley"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t6_ex1_s1",
                label = "1.",
                beforeBlank = "The grilled salmon served with lemon butter sauce was absolutely ",
                afterBlank = ".",
                correctAnswer = "delicious",
                hintTr = "lezzetli",
                emoji = "😋"
            ),
            BlankFillItem(
                id = "g10_t6_ex1_s2",
                label = "2.",
                beforeBlank = "We placed our heavy groceries inside a four-wheeled metal ",
                afterBlank = " before pushing it to the checkout counter.",
                correctAnswer = "trolley",
                hintTr = "alışveriş arabası",
                emoji = "🛒"
            ),
            BlankFillItem(
                id = "g10_t6_ex1_s3",
                label = "3.",
                beforeBlank = "He ordered a rare beef ",
                afterBlank = " served with a side of steamed vegetables.",
                correctAnswer = "steak",
                hintTr = "biftek",
                emoji = "🥩"
            ),
            BlankFillItem(
                id = "g10_t6_ex1_s4",
                label = "4.",
                beforeBlank = "Eating sushi with thin wooden ",
                afterBlank = " takes a bit of practice.",
                correctAnswer = "chopsticks",
                hintTr = "yemek çubukları (Uzak Doğu)",
                emoji = "🥢"
            ),
            BlankFillItem(
                id = "g10_t6_ex1_s5",
                label = "5.",
                beforeBlank = "She asked the ",
                afterBlank = " for the change and put the money in her purse.",
                correctAnswer = "cashier",
                hintTr = "kasiyer",
                emoji = "🧾"
            ),
            BlankFillItem(
                id = "g10_t6_ex1_s6",
                label = "6.",
                beforeBlank = "Always keep your store ",
                afterBlank = " if you think you might need to return an item later.",
                correctAnswer = "receipt",
                hintTr = "fiş / makbuz",
                emoji = "🧾"
            ),
            BlankFillItem(
                id = "g10_t6_ex1_s7",
                label = "7.",
                beforeBlank = "Children love dipping crispy, salted ",
                afterBlank = " into ketchup.",
                correctAnswer = "French fries",
                hintTr = "patates kızartması",
                emoji = "🍟"
            ),
            BlankFillItem(
                id = "g10_t6_ex1_s8",
                label = "8.",
                beforeBlank = "Grandma baked a warm, crusty loaf of ",
                afterBlank = " sourdough bread for breakfast.",
                correctAnswer = "home-made",
                hintTr = "ev yapımı",
                emoji = "🍲"
            ),
            BlankFillItem(
                id = "g10_t6_ex1_s9",
                label = "9.",
                beforeBlank = "He bought a fresh, flaky butter ",
                afterBlank = " and a cup of cappuccino on his way to work.",
                correctAnswer = "croissant",
                hintTr = "kruvasan",
                emoji = "🥐"
            ),
            BlankFillItem(
                id = "g10_t6_ex1_s10",
                label = "10.",
                beforeBlank = "The clothing store offered an extra ten percent ",
                afterBlank = " for students.",
                correctAnswer = "discount",
                hintTr = "indirim",
                emoji = "🏷️"
            )
        )
    )

    val grade10Theme6Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Meals, Diets & International Flavours",
        wordBank = listOf("baked", "cereal", "dessert", "gluten-free", "halal", "main course", "pasta", "savoury", "starter", "vegan"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t6_ex2_s1",
                label = "1.",
                beforeBlank = "Before the waiter served our heavy meat dish, we enjoyed a light vegetable soup as a ",
                afterBlank = ".",
                correctAnswer = "starter",
                hintTr = "başlangıç yemeği / meze",
                emoji = "🥗"
            ),
            BlankFillItem(
                id = "g10_t6_ex2_s2",
                label = "2.",
                beforeBlank = "A warm bowl of oat ",
                afterBlank = " with sliced bananas is a nutritious breakfast choice.",
                correctAnswer = "cereal",
                hintTr = "kahvaltılık gevrek / tahıl",
                emoji = "🥣"
            ),
            BlankFillItem(
                id = "g10_t6_ex2_s3",
                label = "3.",
                beforeBlank = "We roasted potatoes and chicken in the oven until they were evenly ",
                afterBlank = ".",
                correctAnswer = "baked",
                hintTr = "fırında pişmiş",
                emoji = "🥔"
            ),
            BlankFillItem(
                id = "g10_t6_ex2_s4",
                label = "4.",
                beforeBlank = "My friend does not consume any meat, eggs, or milk products because he is a ",
                afterBlank = ".",
                correctAnswer = "vegan",
                hintTr = "vegan",
                emoji = "🥑"
            ),
            BlankFillItem(
                id = "g10_t6_ex2_s5",
                label = "5.",
                beforeBlank = "Muslim travellers look for restaurants that serve certified ",
                afterBlank = " meat dishes.",
                correctAnswer = "halal",
                hintTr = "helal",
                emoji = "🌙"
            ),
            BlankFillItem(
                id = "g10_t6_ex2_s6",
                label = "6.",
                beforeBlank = "For the grand ",
                afterBlank = ", our table was served a platter of grilled lamb chops.",
                correctAnswer = "main course",
                hintTr = "ana yemek",
                emoji = "🍽️"
            ),
            BlankFillItem(
                id = "g10_t6_ex2_s7",
                label = "7.",
                beforeBlank = "Italian cooks boil ",
                afterBlank = " until it is tender and mix it with tomato sauce.",
                correctAnswer = "pasta",
                hintTr = "makarna",
                emoji = "🍝"
            ),
            BlankFillItem(
                id = "g10_t6_ex2_s8",
                label = "8.",
                beforeBlank = "Because he cannot digest wheat protein, he buys special ",
                afterBlank = " pasta.",
                correctAnswer = "gluten-free",
                hintTr = "glütensiz",
                emoji = "🌾"
            ),
            BlankFillItem(
                id = "g10_t6_ex2_s9",
                label = "9.",
                beforeBlank = "After finishing our salty dinner, we ordered a slice of warm apple pie for ",
                afterBlank = ".",
                correctAnswer = "dessert",
                hintTr = "tatlı",
                emoji = "🍰"
            ),
            BlankFillItem(
                id = "g10_t6_ex2_s10",
                label = "10.",
                beforeBlank = "Pretzels and salted crackers are popular ",
                afterBlank = " finger foods served at gatherings.",
                correctAnswer = "savoury",
                hintTr = "tuzlu / iştah açıcı lezzetli",
                emoji = "🥨"
            )
        )
    )

    val grade10Theme6InlineChoices: List<InlineChoiceItem> = listOf(
        InlineChoiceItem("g10_t6_ic_1", "A person who does not eat meat, fish, or any animal products such as milk and eggs is a ", "vegan", "vegetarian", "vegan", ".", "🥑", "Choose strictly animal-free diet."),
        InlineChoiceItem("g10_t6_ic_2", "We used a pair of wooden ", "chopsticks", "shelves", "chopsticks", " to eat our noodles at the Asian restaurant.", "🥢", "Select Asian utensils."),
        InlineChoiceItem("g10_t6_ic_3", "A juicy, tender slice of beef cooked on a grill is a ", "steak", "croissant", "steak", ".", "🥩", "Select the beef slice."),
        InlineChoiceItem("g10_t6_ic_4", "The bakery prepares fresh, warm, buttery ", "croissants", "French fries", "croissants", " for breakfast every morning.", "🥐", "Select curved pastry."),
        InlineChoiceItem("g10_t6_ic_5", "She ordered an iced coffee with oat milk because she follows a ", "dairy-free", "savoury", "dairy-free", " diet.", "🥛", "Select non-milk diet."),
        InlineChoiceItem("g10_t6_ic_6", "The cashier handed me a printed paper ", "receipt", "discount", "receipt", " showing how much I paid for the groceries.", "🧾", "Select payment proof."),
        InlineChoiceItem("g10_t6_ic_7", "In our house, we always prefer fresh, ", "home-made", "fried", "home-made", " bread baked by my mother instead of store-bought loaves.", "🍲", "Select made-at-home food."),
        InlineChoiceItem("g10_t6_ic_8", "The island is completely ", "surrounded", "shopped", "surrounded", " by deep blue waters.", "🏝️", "Select geographical encircling."),
        InlineChoiceItem("g10_t6_ic_9", "He put a carton of milk and two boxes of biscuits into his metal shopping ", "trolley", "shelf", "trolley", ".", "🛒", "Select wheeled cart."),
        InlineChoiceItem("g10_t6_ic_10", "Meat prepared according to Islamic dietary rules is known as ", "halal", "gluten-free", "halal", ".", "🌙", "Select Islamic standard."),
        InlineChoiceItem("g10_t6_ic_11", "Deep-fried, crispy sticks of potato are known worldwide as ", "French fries", "cereal", "French fries", ".", "🍟", "Select potato sticks."),
        InlineChoiceItem("g10_t6_ic_12", "A person who does not consume meat or fish but might eat dairy products is a ", "vegetarian", "cashier", "vegetarian", ".", "🥗", "Select meat-free diet."),
        InlineChoiceItem("g10_t6_ic_13", "We had soup as a ", "starter", "dessert", "starter", " before the waiter brought our main meat course.", "🥗", "Select the opening dish."),
        InlineChoiceItem("g10_t6_ic_14", "The store offers a special twenty percent ", "discount", "receipt", "discount", " on all winter jackets this weekend.", "🏷️", "Select price reduction."),
        InlineChoiceItem("g10_t6_ic_15", "Crispy chicken cooked in hot boiling oil is ", "fried", "baked", "fried", ".", "🍳", "Select oil-cooked food."),
        InlineChoiceItem("g10_t6_ic_16", "Cakes, cookies, and chocolate ice cream served at the end of dinner are kinds of ", "dessert", "starter", "dessert", ".", "🍰", "Select sweet course."),
        InlineChoiceItem("g10_t6_ic_17", "She has celiac disease, so she must choose ", "gluten-free", "sugar-free", "gluten-free", " bread made without wheat.", "🌾", "Select wheat-free food."),
        InlineChoiceItem("g10_t6_ic_18", "The store assistant stacked cans of tomato paste neatly on the supermarket ", "shelf", "trolley", "shelf", ".", "🪵", "Select storage board."),
        InlineChoiceItem("g10_t6_ic_19", "", "Antarctica", "Australia", "Antarctica", " is the frozen, uninhabited continent situated around the South Pole.", "🧊", "Select polar continent."),
        InlineChoiceItem("g10_t6_ic_20", "Italian dishes like lasagna, spaghetti, and penne are famous types of ", "pasta", "steak", "pasta", ".", "🍝", "Select Italian food.")
    )

    val grade10Theme6Definitions: Map<String, String> = mapOf(
        "africa" to "the second largest continent",
        "antarctica" to "the continent around the South Pole",
        "argentinian" to "a person from Argentina/of or from Argentina",
        "asia" to "the largest continent",
        "australia" to "a continent in the south-west Pacific Ocean",
        "baked" to "a method of cooking food in an oven with dry heat",
        "be surrounded" to "to be all around something or somebody",
        "belgian" to "a person from Belgium/of or from Belgium",
        "brazilian" to "a person from Brazil/of or from Brazil",
        "cashier" to "a person responsible for receiving payments for services",
        "cereal" to "a breakfast food with grain for breakfast",
        "chopsticks" to "a pair of narrow sticks for eating East Asian food",
        "croissant" to "a small sweet roll with a curved shape for breakfast",
        "czech" to "a person from Czechia/of or from Czechia",
        "dairy-free" to "containing no milk, cheese, or other milk products",
        "danish" to "a person from Denmark/of or from Denmark",
        "delicious" to "having a very pleasant taste or smell",
        "dessert" to "sweet food at the end of a meal",
        "discount" to "paying less than the regular price",
        "dutch" to "a person from the Netherlands/of or from the Netherlands",
        "egyptian" to "a person from Egypt/of or from Egypt",
        "europe" to "the second smallest continent",
        "finnish" to "a person from Finland/of or from Finland",
        "french fries" to "long thin pieces of potato that people cook in hot oil or fat",
        "fried" to "cooked in hot oil or fat",
        "gluten-free" to "not containing gluten",
        "grilled" to "of food cooked over fire or hot coals, usually on a metal frame",
        "halal" to "acceptable for Muslims to eat or use under Islamic rules",
        "home-made" to "made at home, rather than bought in a shop",
        "hungarian" to "a person from Hungary/of or from Hungary",
        "main course" to "the largest or most important part of a meal",
        "north america" to "the continent consisting of Canada, the United States, and Mexico",
        "pasta" to "a food made from dough, like spaghetti or macaroni",
        "polish" to "a person from Poland/of or from Poland",
        "portuguese" to "a person from Portugal/of or from Portugal",
        "receipt" to "a paper or digital note that shows the things you bought",
        "savoury" to "tasting of salt; not sweet",
        "shelf" to "a flat board to put things on",
        "shop" to "to buy things in shops",
        "south america" to "a continent entirely in the western hemisphere",
        "starter" to "a small dish of food before the main course of a meal",
        "steak" to "a thick slice of good quality beef",
        "sugar-free" to "not containing any sugar",
        "swedish" to "a person from Sweden/of or from Sweden",
        "swiss" to "a person from Switzerland/of or from Switzerland",
        "trolley" to "a small vehicle with wheels to carry things",
        "vegan" to "a person who does not eat or use any animal products",
        "vegetarian" to "a person who does not eat meat or fish"
    )

    // =========================================================================
    // 10. SINIF - TEMA 7 (LIFE IN NATURE & GLOBAL PROBLEMS - B1.2)
    // =========================================================================
    val grade10Theme7QuizQuestions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "g10_t7_q1",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "1. Turning off unnecessary lights and using LED bulbs helps households _____.",
            optionA = "use energy efficiently",
            optionB = "take precautions",
            optionC = "raise awareness",
            optionD = "reduce consumption",
            correctOption = "A",
            explanation = "Use energy efficiently (enerjiyi verimli kullanmak), daha az enerji harcayarak ihtiyaçları karşılamaktır.",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q2",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "2. The long-term increase in global temperatures caused by human emissions is called _____.",
            optionA = "global warming",
            optionB = "poverty",
            optionC = "urbanisation",
            optionD = "landslide",
            correctOption = "A",
            explanation = "Global warming (küresel ısınma), Dünya yüzeyinin uzun vadeli ısınmasıdır.",
            illustrationEmoji = "☀️"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q3",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "3. Individuals who recycle, conserve water, and avoid single-use plastics strive to _____.",
            optionA = "be environmentally conscious",
            optionB = "limit",
            optionC = "reuse",
            optionD = "take precautions",
            correctOption = "A",
            explanation = "Be environmentally conscious (çevreye duyarlı olmak), doğayı koruyacak bilinçle yaşamaktır.",
            illustrationEmoji = "🌱"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q4",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "4. Schools organize tree-planting events and seminars to _____ about wildlife conservation.",
            optionA = "raise awareness",
            optionB = "limit",
            optionC = "reuse",
            optionD = "take precautions",
            correctOption = "A",
            explanation = "Raise awareness (farkındalık yaratmak), insanların önemli bir konu hakkında bilinçlenmesini sağlamaktır.",
            illustrationEmoji = "📢"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q5",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "5. Drying lakes and polluted rivers pose a major _____ that threatens living ecosystems.",
            optionA = "environmental problem",
            optionB = "renewable resource",
            optionC = "greenhouse gas",
            optionD = "carbon footprint",
            correctOption = "A",
            explanation = "Environmental problem (çevre sorunu), insan faaliyetlerinin doğaya verdiği zararlardır.",
            illustrationEmoji = "⚠️"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q6",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "6. Extreme lack of financial resources and basic living necessities is defined as _____.",
            optionA = "poverty",
            optionB = "overpopulation",
            optionC = "urbanisation",
            optionD = "industrialisation",
            correctOption = "A",
            explanation = "Poverty (yoksulluk / fakirlik), temel yaşam ihtiyaçlarını karşılayamama durumudur.",
            illustrationEmoji = "🏚️"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q7",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "7. To fight climate change, developed countries must _____ their fossil fuel consumption.",
            optionA = "limit",
            optionB = "reuse",
            optionC = "flood",
            optionD = "breed",
            correctOption = "A",
            explanation = "Limit (sınırlandırmak), bir şeyi belirli bir miktarla kısıtlamaktır.",
            illustrationEmoji = "🛑"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q8",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "8. The dramatic clearing of natural forests results directly in tragic _____.",
            optionA = "habitat destruction",
            optionB = "energy crisis",
            optionC = "groundwater",
            optionD = "freshwater",
            correctOption = "A",
            explanation = "Habitat destruction (yaşam alanı tahribatı), canlıların doğal yaşam alanlarının yok edilmesidir.",
            illustrationEmoji = "🚜"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q9",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "9. When coal and oil supplies run low and electricity prices surge, a nation enters an _____.",
            optionA = "energy crisis",
            optionB = "overpopulation",
            optionC = "urbanisation",
            optionD = "environmental problem",
            correctOption = "A",
            explanation = "Energy crisis (enerji krizi), elektrik, yakıt ve güç kaynaklarının yetersiz kalması durumudur.",
            illustrationEmoji = "⚡"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q10",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "10. Families can lower their grocery bills and waste if they consciously _____ of packaged goods.",
            optionA = "reduce consumption",
            optionB = "raise awareness",
            optionC = "take precautions",
            optionD = "limit",
            correctOption = "A",
            explanation = "Reduce consumption (tüketimi azaltmak), kaynakları ve ürünleri daha az kullanmaktır.",
            illustrationEmoji = "📉"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q11",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "11. Shifts in precipitation patterns, melting glaciers, and rising sea levels are key indicators of _____.",
            optionA = "climate change",
            optionB = "poverty",
            optionC = "landslide",
            optionD = "soil pollution",
            correctOption = "A",
            explanation = "Climate change (iklim değişikliği), sıcaklık ve hava koşullarındaki uzun vadeli değişimlerdir.",
            illustrationEmoji = "🌡️"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q12",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "12. Water that contains almost no salt, making it safe for drinking after filtration, is called _____.",
            optionA = "freshwater",
            optionB = "greenhouse gas",
            optionC = "carbon footprint",
            optionD = "non-renewable resource",
            correctOption = "A",
            explanation = "Freshwater (tatlı su), tuz içermeyen ve içilebilir doğal sudur.",
            illustrationEmoji = "💧"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q13",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "13. A heavy mudflow that sweeps soil, rocks, and trees down a hillside after days of torrential rain is a _____.",
            optionA = "landslide",
            optionB = "flood",
            optionC = "deforestation",
            optionD = "freshwater",
            correctOption = "A",
            explanation = "Landslide (heyelan / toprak kayması), kaya ve toprağın yamaçtan aşağı kaymasıdır.",
            illustrationEmoji = "⛰️"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q14",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "14. Using canvas shopping bags instead of disposable plastic bags allows shoppers to _____ them every week.",
            optionA = "reuse",
            optionB = "limit",
            optionC = "flood",
            optionD = "breed",
            correctOption = "A",
            explanation = "Reuse (yeniden kullanmak), bir eşyayı çöpe atmayıp tekrar kullanmaktır.",
            illustrationEmoji = "🔄"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q15",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "15. The vast expansion of factories and machinery during the 19th century is known as _____.",
            optionA = "industrialisation",
            optionB = "overpopulation",
            optionC = "habitat destruction",
            optionD = "landslide",
            correctOption = "A",
            explanation = "Industrialisation (sanayileşme), fabrikaların ve sanayi üretiminin yaygınlaşması sürecidir.",
            illustrationEmoji = "🏭"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q16",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "16. Harnessing the natural force of blowing air via tall white turbines creates clean _____.",
            optionA = "wind energy",
            optionB = "geothermal energy",
            optionC = "non-renewable resource",
            optionD = "greenhouse gas",
            correctOption = "A",
            explanation = "Wind energy (rüzgar enerjisi), rüzgar türbinleri aracılığıyla elde edilen yenilenebilir enerjidir.",
            illustrationEmoji = "🌬️"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q17",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "17. Excessive use of toxic chemical pesticides in agriculture leads directly to severe _____.",
            optionA = "soil pollution",
            optionB = "freshwater",
            optionC = "loss of biodiversity",
            optionD = "energy crisis",
            correctOption = "A",
            explanation = "Soil pollution (toprak kirliliği), kimyasalların toprağa karışarak toprağı kirletmesidir.",
            illustrationEmoji = "🏜️"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q18",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "18. When water reservoirs dry up completely during a prolonged heatwave, towns face a critical _____.",
            optionA = "water shortage",
            optionB = "landslide",
            optionC = "urbanisation",
            optionD = "flood",
            correctOption = "A",
            explanation = "Water shortage (su kıtlığı), temiz ve kullanılabilir suyun yetersiz olmasıdır.",
            illustrationEmoji = "🚰"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q19",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "19. The rapid destruction of coral reefs and rainforests is causing an alarming _____.",
            optionA = "loss of biodiversity",
            optionB = "energy crisis",
            optionC = "wind energy",
            optionD = "greenhouse gas",
            correctOption = "A",
            explanation = "Loss of biodiversity (biyoçeşitlilik kaybı), türlerin yok olması ve çeşitliliğin azalmasıdır.",
            illustrationEmoji = "🦤"
        ),
        Grade8TestQuestion(
            id = "g10_t7_q20",
            unitTitle = "Theme 7: Life in Nature & Global Problems",
            questionText = "20. Cities construct modern dams and drainage channels to _____ against future natural disasters.",
            optionA = "take precautions",
            optionB = "raise awareness",
            optionC = "reuse",
            optionD = "limit",
            correctOption = "A",
            explanation = "Take precautions (önlem almak), tehlikelere karşı önceden tedbir geliştirmektir.",
            illustrationEmoji = "🛡️"
        )
    )

    val grade10Theme7Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Ecological Awareness & Energy Crisis",
            description = "Ekolojik Bilinç ve Enerji Krizi Testi (10 Soru)",
            questions = grade10Theme7QuizQuestions.take(10)
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Environmental Threats & Sustainability",
            description = "Çevre Tehditleri ve Sürdürülebilirlik Testi (10 Soru)",
            questions = grade10Theme7QuizQuestions.drop(10)
        )
    )

    val grade10Theme7Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Climate, Energy & Conservation",
        wordBank = listOf("carbon footprint", "climate change", "deforestation", "flood", "greenhouse gas", "non-renewable resource", "reuse", "solar energy", "water shortage", "wind energy"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t7_ex1_s1",
                label = "1.",
                beforeBlank = "Burning coal and gas releases vast amounts of ",
                afterBlank = " into the atmosphere.",
                correctAnswer = "greenhouse gas",
                hintTr = "sera gazı",
                emoji = "💨"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s2",
                label = "2.",
                beforeBlank = "A devastating ",
                afterBlank = " swept through the town after two days of non-stop monsoon downpours.",
                correctAnswer = "flood",
                hintTr = "sel / su baskını",
                emoji = "🌊"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s3",
                label = "3.",
                beforeBlank = "We installed solar panels on the school roof to collect clean ",
                afterBlank = " from the sun.",
                correctAnswer = "solar energy",
                hintTr = "güneş enerjisi",
                emoji = "☀️"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s4",
                label = "4.",
                beforeBlank = "Petroleum is a ",
                afterBlank = " that takes millions of years to form beneath the ground.",
                correctAnswer = "non-renewable resource",
                hintTr = "yenilenemez kaynak",
                emoji = "🛢️"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s5",
                label = "5.",
                beforeBlank = "Large wind turbines rotate gracefully on the windy hills to generate green ",
                afterBlank = ".",
                correctAnswer = "wind energy",
                hintTr = "rüzgar enerjisi",
                emoji = "🌬️"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s6",
                label = "6.",
                beforeBlank = "Unchecked logging in tropical regions leads to massive ",
                afterBlank = " and soil erosion.",
                correctAnswer = "deforestation",
                hintTr = "ormansızlaşma",
                emoji = "🪓"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s7",
                label = "7.",
                beforeBlank = "The city imposed water restrictions because the dry summer caused a severe ",
                afterBlank = ".",
                correctAnswer = "water shortage",
                hintTr = "su kıtlığı",
                emoji = "🚰"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s8",
                label = "8.",
                beforeBlank = "Scientific studies warn that global ",
                afterBlank = " is causing polar ice caps to melt rapidly.",
                correctAnswer = "climate change",
                hintTr = "iklim değişikliği",
                emoji = "🌡️"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s9",
                label = "9.",
                beforeBlank = "You can significantly shrink your personal ",
                afterBlank = " by eating more plant-based meals.",
                correctAnswer = "carbon footprint",
                hintTr = "karbon ayak izi",
                emoji = "👣"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s10",
                label = "10.",
                beforeBlank = "Always carry a reusable bottle so you can ",
                afterBlank = " it throughout the day.",
                correctAnswer = "reuse",
                hintTr = "yeniden kullanmak",
                emoji = "🔄"
            )
        )
    )

    val grade10Theme7Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Global Problems & Environmental Action",
        wordBank = listOf("be environmentally conscious", "geothermal energy", "groundwater", "habitat destruction", "industrialisation", "landslide", "loss of biodiversity", "overpopulation", "raise awareness", "take precautions"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t7_ex1_s1",
                label = "1.",
                beforeBlank = "Heavy rains loosened the mountain dirt, triggering a sudden and dangerous ",
                afterBlank = ".",
                correctAnswer = "landslide",
                hintTr = "heyelan / toprak kayması",
                emoji = "⛰️"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s2",
                label = "2.",
                beforeBlank = "Iceland uses volcanic heat from underground rocks to generate abundant ",
                afterBlank = ".",
                correctAnswer = "geothermal energy",
                hintTr = "jeotermal enerji",
                emoji = "♨️"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s3",
                label = "3.",
                beforeBlank = "Farmers in dry regions dig deep water wells to extract essential ",
                afterBlank = ".",
                correctAnswer = "groundwater",
                hintTr = "yer altı suyu",
                emoji = "🚰"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s4",
                label = "4.",
                beforeBlank = "Clearing wetlands and cutting down ancient trees causes catastrophic ",
                afterBlank = ".",
                correctAnswer = "habitat destruction",
                hintTr = "yaşam alanı tahribatı",
                emoji = "🚜"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s5",
                label = "5.",
                beforeBlank = "The extinction of rare bird and insect species represents a tragic ",
                afterBlank = ".",
                correctAnswer = "loss of biodiversity",
                hintTr = "biyoçeşitlilik kaybı",
                emoji = "🦤"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s6",
                label = "6.",
                beforeBlank = "Volunteers organized a rally in the city square to ",
                afterBlank = " about ocean pollution.",
                correctAnswer = "raise awareness",
                hintTr = "farkındalık yaratmak",
                emoji = "📢"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s7",
                label = "7.",
                beforeBlank = "Citizens should ",
                afterBlank = " by recycling waste and conserving water in daily routines.",
                correctAnswer = "be environmentally conscious",
                hintTr = "çevreye duyarlı olmak",
                emoji = "🌱"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s8",
                label = "8.",
                beforeBlank = "Rapid urban growth and high birth rates can lead to severe ",
                afterBlank = " in metropolitan zones.",
                correctAnswer = "overpopulation",
                hintTr = "aşırı nüfus",
                emoji = "👥"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s9",
                label = "9.",
                beforeBlank = "Before hurricane season arrives, coastal towns must ",
                afterBlank = " to minimize damage.",
                correctAnswer = "take precautions",
                hintTr = "önlem almak",
                emoji = "🛡️"
            ),
            BlankFillItem(
                id = "g10_t7_ex1_s10",
                label = "10.",
                beforeBlank = "The growth of heavy manufacturing during ",
                afterBlank = " transformed agricultural communities into industrial cities.",
                correctAnswer = "industrialisation",
                hintTr = "sanayileşme",
                emoji = "🏭"
            )
        )
    )

    val grade10Theme7InlineChoices: List<InlineChoiceItem> = listOf(
        InlineChoiceItem("g10_t7_ic_1", "Heavy rains caused the river to overflow, leading to a catastrophic ", "flood", "landslide", "flood", " that flooded the streets.", "🌊", "Select water catastrophe."),
        InlineChoiceItem("g10_t7_ic_2", "Cutting down thousands of trees in the Amazon leads to severe ", "deforestation", "urbanisation", "deforestation", ".", "🪓", "Select tree clearance."),
        InlineChoiceItem("g10_t7_ic_3", "Sunlight, wind, and flowing water are examples of a clean ", "renewable resource", "non-renewable resource", "renewable resource", ".", "♻️", "Select infinite power."),
        InlineChoiceItem("g10_t7_ic_4", "Fossil fuels like coal and petroleum are classified as a ", "non-renewable resource", "freshwater", "non-renewable resource", ".", "🛢️", "Select limited resource."),
        InlineChoiceItem("g10_t7_ic_5", "Harmful chemicals and industrial waste dumped into farmland cause widespread ", "soil pollution", "poverty", "soil pollution", ".", "🏜️", "Select land contamination."),
        InlineChoiceItem("g10_t7_ic_6", "Gases like carbon dioxide that trap heat in the atmosphere are known as a ", "greenhouse gas", "groundwater", "greenhouse gas", ".", "💨", "Select heat-trapping gas."),
        InlineChoiceItem("g10_t7_ic_7", "People install photovoltaic panels on their rooftops to generate clean ", "solar energy", "geothermal energy", "solar energy", ".", "☀️", "Select sun power."),
        InlineChoiceItem("g10_t7_ic_8", "During summer droughts, the region often suffers from a severe ", "water shortage", "energy crisis", "water shortage", ".", "🚰", "Select lack of water."),
        InlineChoiceItem("g10_t7_ic_9", "Instead of throwing plastic bottles away, it is much better to clean and ", "reuse", "limit", "reuse", " them.", "🔄", "Select multiple use."),
        InlineChoiceItem("g10_t7_ic_10", "Walking or cycling instead of driving helps individuals reduce their personal ", "carbon footprint", "habitat destruction", "carbon footprint", ".", "👣", "Select emissions measure."),
        InlineChoiceItem("g10_t7_ic_11", "Tectonic heat and underground steam from deep inside the Earth provide sustainable ", "geothermal energy", "wind energy", "geothermal energy", ".", "♨️", "Select volcanic energy."),
        InlineChoiceItem("g10_t7_ic_12", "Towers with large rotating blades are installed on open hills to produce ", "wind energy", "solar energy", "wind energy", ".", "🌬️", "Select turbine power."),
        InlineChoiceItem("g10_t7_ic_13", "Rivers, lakes, and streams provide natural ", "freshwater", "groundwater", "freshwater", " suitable for drinking and agriculture.", "💧", "Select non-salty water."),
        InlineChoiceItem("g10_t7_ic_14", "Farmers drill deep wells to pump out ", "groundwater", "greenhouse gas", "groundwater", " stored beneath rock layers.", "🚰", "Select subterranean water."),
        InlineChoiceItem("g10_t7_ic_15", "Rapid rural migration into metropolitan centers has accelerated global ", "urbanisation", "industrialisation", "urbanisation", ".", "🏙️", "Select city growth."),
        InlineChoiceItem("g10_t7_ic_16", "A sudden collapse of muddy rock down a steep mountain slope is called a ", "landslide", "flood", "landslide", ".", "⛰️", "Select slope collapse."),
        InlineChoiceItem("g10_t7_ic_17", "When a country builds hundreds of factories and manufacturing hubs, it undergoes rapid ", "industrialisation", "deforestation", "industrialisation", ".", "🏭", "Select factory buildout."),
        InlineChoiceItem("g10_t7_ic_18", "The complete disappearance of plant and animal species from an ecosystem is known as ", "loss of biodiversity", "urbanisation", "loss of biodiversity", ".", "🦤", "Select species disappearance."),
        InlineChoiceItem("g10_t7_ic_19", "Governments must build sea walls to ", "take precautions", "raise awareness", "take precautions", " against rising sea levels.", "🛡️", "Select preventive action."),
        InlineChoiceItem("g10_t7_ic_20", "Cities with too many inhabitants struggling for limited food and space experience severe ", "overpopulation", "energy crisis", "overpopulation", ".", "👥", "Select demographic strain.")
    )

    val grade10Theme7Definitions: Map<String, String> = mapOf(
        "be environmentally conscious" to "to live or act in a way that protects nature",
        "carbon footprint" to "the amount of carbon dioxide that a person, business, or country produces",
        "climate change" to "the long-term shift in the Earth's temperatures and weather conditions",
        "deforestation" to "the act of cutting down many trees in an area so people can use the land or wood",
        "energy crisis" to "a time when people do not have enough power, fuel, or electricity for their needs",
        "environmental problem" to "the harmful effects of human activities on nature and living things",
        "flood" to "a large amount of water that covers an area that is usually dry",
        "freshwater" to "water that does not have salt in it",
        "geothermal energy" to "heat from inside the Earth that people use to make electricity",
        "global warming" to "the long-term heating of the Earth's surface",
        "greenhouse gas" to "a gas that traps heat in the air and makes the Earth warmer",
        "groundwater" to "water that collects below the surface of the Earth",
        "habitat destruction" to "the loss of animals' and plants' living places",
        "industrialisation" to "the process of building many factories in a country or region",
        "landslide" to "a sudden movement of rocks and soil down a mountain or hill",
        "limit" to "to control something so it is less than a particular amount or number",
        "loss of biodiversity" to "the disappearance of many different plants and animals from an area",
        "non-renewable resource" to "a natural material, like oil or coal, that people use faster than it can form again",
        "overpopulation" to "the state of having more people in an area than its food, water, and space can support",
        "poverty" to "the state of being extremely poor",
        "raise awareness" to "to help people know and understand more about an important topic or situation",
        "reduce consumption" to "to use less of something, such as water, electricity, or fuel",
        "renewable resource" to "a natural supply, such as sunlight, wind, or water, that comes back again and again so people can keep using it",
        "reuse" to "to use something again instead of throwing it away",
        "soil pollution" to "the presence of harmful things like chemicals or waste in the ground",
        "solar energy" to "power people get from the Sun's light and heat to produce electricity",
        "take precautions" to "to do things early to stay safe or stop something bad from happening",
        "urbanisation" to "the growth of towns and cities as more people move there to live and work",
        "use energy efficiently" to "to get enough light and heat but use as little energy as possible",
        "water shortage" to "the state of not having enough clean water for drinking, washing, or growing food",
        "wind energy" to "power people make by using moving air to turn the blades of turbines to generate electricity"
    )

    // =========================================================================
    // 10. SINIF 8. TEMA: LIFE IN THE UNIVERSE & THE FUTURE - QUIZ (20 Questions)
    // =========================================================================
    val grade10Theme8QuizQuestions = listOf(
        Grade8TestQuestion(
            id = "g10_t8_q1",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "1. A rocky body orbiting the Sun, mainly found between Mars and Jupiter, is called an _____.",
            optionA = "atmosphere",
            optionB = "asteroid",
            optionC = "astronaut",
            optionD = "space shuttle",
            correctOption = "B",
            explanation = "Asteroid (asteroit / gök taşı), Mars ve Jüpiter yörüngeleri arasında Güneş etrafında dönen kayalık gök cismidir.",
            illustrationEmoji = "☄️"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q2",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "2. An _____ is a highly trained person who travels into space to carry out scientific missions.",
            optionA = "astronaut",
            optionB = "asteroid",
            optionC = "alien",
            optionD = "astronomer",
            correctOption = "A",
            explanation = "Astronaut (astronot), uzay mekiği veya istasyonlarında görev yapmak üzere eğitilmiş uzay insanıdır.",
            illustrationEmoji = "👨‍🚀"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q3",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "3. Astronomers use a high-powered _____ to observe distant galaxies and nebulae.",
            optionA = "microscope",
            optionB = "telescope",
            optionC = "satellite",
            optionD = "capsule",
            correctOption = "B",
            explanation = "Telescope (teleskop), uzak gök cisimlerini ve yıldızları gözlemlemek için kullanılan optik aygıttır.",
            illustrationEmoji = "🔭"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q4",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "4. An icy celestial body that develops a glowing tail when approaching the Sun is a _____.",
            optionA = "satellite",
            optionB = "comet",
            optionC = "planet",
            optionD = "space station",
            correctOption = "B",
            explanation = "Comet (kuyruklu yıldız), Güneş'e yaklaştığında gaz ve tozdan parlak bir kuyruk oluşturan buzlu gök cismidir.",
            illustrationEmoji = "🌠"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q5",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "5. The Milky Way is a giant _____ consisting of billions of stars, gas, and dark matter.",
            optionA = "galaxy",
            optionB = "meteor",
            optionC = "capsule",
            optionD = "crater",
            correctOption = "A",
            explanation = "Galaxy (galaksi / gök ada), kütle çekimiyle bir arada tutulan milyarlarca yıldız ve gaz sistemidir.",
            illustrationEmoji = "🌌"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q6",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "6. The curved trajectory an object takes as it travels around a planet or star is its _____.",
            optionA = "atmosphere",
            optionB = "orbit",
            optionC = "launch",
            optionD = "spacewalk",
            correctOption = "B",
            explanation = "Orbit (yörünge), bir gök cisminin veya uydunun bir başkası etrafında izlediği kavisli yoldur.",
            illustrationEmoji = "🛰️"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q7",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "7. Ground control initiated the countdown to _____ the new telecommunications satellite into space.",
            optionA = "revolve",
            optionB = "launch",
            optionC = "land",
            optionD = "decay",
            correctOption = "B",
            explanation = "Launch (fırlatmak / uzaya göndermek), bir roket veya uyduyu uzaya fırlatma eylemidir.",
            illustrationEmoji = "🚀"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q8",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "8. A streak of light formed when space rock burns upon entering the atmosphere is called a _____.",
            optionA = "meteor",
            optionB = "creature",
            optionC = "robot",
            optionD = "shuttle",
            correctOption = "A",
            explanation = "Meteor (meteor / kayan yıldız), atmosfere girip yanan gök taşının oluşturduğu ışık çizgisidir.",
            illustrationEmoji = "💫"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q9",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "9. The Moon is the Earth's natural _____, while hundreds of human-made probes orbit above us.",
            optionA = "galaxy",
            optionB = "satellite",
            optionC = "capsule",
            optionD = "colony",
            correctOption = "B",
            explanation = "Satellite (uydu), bir gezegenin etrafında dolanan doğal veya yapay gök cismidir.",
            illustrationEmoji = "🛰️"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q10",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "10. Our home planet, _____, is uniquely situated in the solar system to sustain complex life.",
            optionA = "Mars",
            optionB = "Jupiter",
            optionC = "Earth",
            optionD = "Venus",
            correctOption = "C",
            explanation = "Earth (Dünya), Güneş'e üçüncü uzaklıkta bulunan ve canlı yaşamını barındıran yuvamızdır.",
            illustrationEmoji = "🌐"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q11",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "11. The layer of protective gases surrounding our planet is known as the _____.",
            optionA = "atmosphere",
            optionB = "solar system",
            optionC = "space colony",
            optionD = "universe",
            correctOption = "A",
            explanation = "Atmosphere (atmosfer), Dünya'yı çevreleyen ve canlıları zararlı radyasyondan koruyan gaz tabakasıdır.",
            illustrationEmoji = "🌍"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q12",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "12. With its massive gas volume and Great Red Spot storm, _____ is the largest planet in our system.",
            optionA = "Saturn",
            optionB = "Jupiter",
            optionC = "Neptune",
            optionD = "Mercury",
            correctOption = "B",
            explanation = "Jupiter (Jüpiter), güneş sistemimizdeki en büyük gaz devi gezegendir.",
            illustrationEmoji = "🪐"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q13",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "13. Scientists on the space station _____ to study how plants and human bones react to microgravity.",
            optionA = "conduct experiments",
            optionB = "take off",
            optionC = "revolve",
            optionD = "land",
            correctOption = "A",
            explanation = "Conduct experiments (deneyler yürütmek / yapmak), uzay laboratuvarında bilimsel testler yapmaktır.",
            illustrationEmoji = "🔬"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q14",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "14. Two crew members put on pressurized extravehicular suits to _____ and fix the broken solar panels.",
            optionA = "launch",
            optionB = "go on a spacewalk",
            optionC = "collect data",
            optionD = "take off",
            correctOption = "B",
            explanation = "Go on a spacewalk (uzay yürüyüşüne çıkmak), uzay aracının dışına çıkarak boşlukta çalışma yapmaktır.",
            illustrationEmoji = "🧑‍🚀"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q15",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "15. Known as the Red Planet due to iron oxide on its surface, _____ is a prime target for exploration.",
            optionA = "Mars",
            optionB = "Venus",
            optionC = "Uranus",
            optionD = "Mercury",
            correctOption = "A",
            explanation = "Mars (Mars / Kızıl Gezegen), yüzeyindeki demir oksit nedeniyle kızıl görünen dördüncü gezegendir.",
            illustrationEmoji = "🔴"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q16",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "16. Futurists predict humans will establish a permanent self-sustaining _____ on the Moon by 2050.",
            optionA = "space colony",
            optionB = "asteroid",
            optionC = "meteor",
            optionD = "telescope",
            correctOption = "A",
            explanation = "Space colony (uzay kolonisi), Dünya dışında kalıcı olarak kurulacak insan yerleşim birimidir.",
            illustrationEmoji = "🏙️"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q17",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "17. The Sun, eight major planets, asteroids, and comets bound by gravitational forces form our _____.",
            optionA = "space shuttle",
            optionB = "solar system",
            optionC = "atmosphere",
            optionD = "creature",
            correctOption = "B",
            explanation = "Solar system (güneş sistemi), Güneş ve onun etrafında dolanan gezegenler ve gök cisimleridir.",
            illustrationEmoji = "☀️"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q18",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "18. All planets in our solar system _____ around the central Sun in elliptical orbits.",
            optionA = "revolve",
            optionB = "conduct",
            optionC = "burn",
            optionD = "disappear",
            correctOption = "A",
            explanation = "Revolve (etrafında dolanmak / dönmek), bir merkez etrafında yörüngede dönme hareketidir.",
            illustrationEmoji = "🔄"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q19",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "19. The American _____ fleet was a reusable orbital spacecraft system that flew over 130 missions.",
            optionA = "space shuttle",
            optionB = "meteor",
            optionC = "asteroid",
            optionD = "galaxy",
            correctOption = "A",
            explanation = "Space shuttle (uzay mekiği), astronot ve yük taşıyan yeniden kullanılabilir uzay aracıdır.",
            illustrationEmoji = "🚀"
        ),
        Grade8TestQuestion(
            id = "g10_t8_q20",
            unitTitle = "Theme 8: Life in the Universe & Future",
            questionText = "20. The whole of space and everything in it, including all galaxies, matter, and cosmic time, is the _____.",
            optionA = "capsule",
            optionB = "colony",
            optionC = "universe",
            optionD = "atmosphere",
            correctOption = "C",
            explanation = "Universe (evren), var olan tüm madde, uzay, enerji ve zamanın bütünüdür.",
            illustrationEmoji = "🌠"
        )
    )

    val grade10Theme8Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Space Exploration & Celestial Bodies",
            description = "Uzay Keşfi, Gök Cisimleri ve Astronomi Testi (10 Soru)",
            questions = grade10Theme8QuizQuestions.subList(0, 10)
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Planetary Science & The Future",
            description = "Gezegenler, Uzay Görevleri ve Gelecek Teknolojileri Testi (10 Soru)",
            questions = grade10Theme8QuizQuestions.subList(10, 20)
        )
    )

    val grade10Theme8Exercise1 = CefrBlankFillExercise(
        title = "Exercise 1: Celestial Objects & Observation",
        wordBank = listOf("asteroid", "astronaut", "comet", "Earth", "galaxy", "launch", "meteor", "orbit", "satellite", "telescope"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t8_ex1_s1",
                label = "1.",
                beforeBlank = "A rocky ",
                afterBlank = " orbiting between Mars and Jupiter was closely tracked by astronomers.",
                correctAnswer = "asteroid",
                hintTr = "asteroit / gök taşı",
                emoji = "☄️"
            ),
            BlankFillItem(
                id = "g10_t8_ex1_s2",
                label = "2.",
                beforeBlank = "The courageous ",
                afterBlank = " floated outside the station to inspect the damaged antenna.",
                correctAnswer = "astronaut",
                hintTr = "astronot",
                emoji = "👨‍🚀"
            ),
            BlankFillItem(
                id = "g10_t8_ex1_s3",
                label = "3.",
                beforeBlank = "A frozen ",
                afterBlank = " developed a brilliant glowing tail of dust and gas as it swept past the Sun.",
                correctAnswer = "comet",
                hintTr = "kuyruklu yıldız",
                emoji = "🌠"
            ),
            BlankFillItem(
                id = "g10_t8_ex1_s4",
                label = "4.",
                beforeBlank = "Our home planet ",
                afterBlank = " is the only celestial body known to harbor living organisms.",
                correctAnswer = "Earth",
                hintTr = "Dünya",
                emoji = "🌐"
            ),
            BlankFillItem(
                id = "g10_t8_ex1_s5",
                label = "5.",
                beforeBlank = "The Milky Way is a barred spiral ",
                afterBlank = " containing hundreds of billions of stars.",
                correctAnswer = "galaxy",
                hintTr = "galaksi / gök ada",
                emoji = "🌌"
            ),
            BlankFillItem(
                id = "g10_t8_ex1_s6",
                label = "6.",
                beforeBlank = "Space agencies will ",
                afterBlank = " the unmanned scientific probe into deep orbit next week.",
                correctAnswer = "launch",
                hintTr = "fırlatmak",
                emoji = "🚀"
            ),
            BlankFillItem(
                id = "g10_t8_ex1_s7",
                label = "7.",
                beforeBlank = "We made a wish when a dazzling ",
                afterBlank = " streaked across the midnight sky and burnt up.",
                correctAnswer = "meteor",
                hintTr = "meteor / akan yıldız",
                emoji = "💫"
            ),
            BlankFillItem(
                id = "g10_t8_ex1_s8",
                label = "8.",
                beforeBlank = "The weather satellite circles the globe in a low circular ",
                afterBlank = " every ninety minutes.",
                correctAnswer = "orbit",
                hintTr = "yörünge",
                emoji = "🛰️"
            ),
            BlankFillItem(
                id = "g10_t8_ex1_s9",
                label = "9.",
                beforeBlank = "The Moon is Earth's only natural ",
                afterBlank = ", reflecting light from the Sun.",
                correctAnswer = "satellite",
                hintTr = "uydu",
                emoji = "🌕"
            ),
            BlankFillItem(
                id = "g10_t8_ex1_s10",
                label = "10.",
                beforeBlank = "Astronomers peered through the giant mountain ",
                afterBlank = " to examine distant nebulae.",
                correctAnswer = "telescope",
                hintTr = "teleskop",
                emoji = "🔭"
            )
        )
    )

    val grade10Theme8Exercise2 = CefrBlankFillExercise(
        title = "Exercise 2: Space Exploration & Planets",
        wordBank = listOf("atmosphere", "conduct experiments", "go on a spacewalk", "Jupiter", "Mars", "robot", "rocket", "solar system", "space mission", "space shuttle"),
        sentences = listOf(
            BlankFillItem(
                id = "g10_t8_ex2_s1",
                label = "1.",
                beforeBlank = "A planet needs a breathable ",
                afterBlank = " with oxygen to support human survival.",
                correctAnswer = "atmosphere",
                hintTr = "atmosfer",
                emoji = "🌍"
            ),
            BlankFillItem(
                id = "g10_t8_ex2_s2",
                label = "2.",
                beforeBlank = "Scientists on the orbital laboratory ",
                afterBlank = " to study crystal growth in zero gravity.",
                correctAnswer = "conduct experiments",
                hintTr = "deneyler yapmak",
                emoji = "🔬"
            ),
            BlankFillItem(
                id = "g10_t8_ex2_s3",
                label = "3.",
                beforeBlank = "Trained astronauts must ",
                afterBlank = " in pressurized suits to repair external solar panels.",
                correctAnswer = "go on a spacewalk",
                hintTr = "uzay yürüyüşüne çıkmak",
                emoji = "🧑‍🚀"
            ),
            BlankFillItem(
                id = "g10_t8_ex2_s4",
                label = "4.",
                beforeBlank = "The largest planet in our solar system is ",
                afterBlank = ", renowned for its Great Red Spot.",
                correctAnswer = "Jupiter",
                hintTr = "Jüpiter",
                emoji = "🪐"
            ),
            BlankFillItem(
                id = "g10_t8_ex2_s5",
                label = "5.",
                beforeBlank = "Unmanned rovers explore the red dusty surface of ",
                afterBlank = " in search of ancient water.",
                correctAnswer = "Mars",
                hintTr = "Mars",
                emoji = "🔴"
            ),
            BlankFillItem(
                id = "g10_t8_ex2_s6",
                label = "6.",
                beforeBlank = "An autonomous exploration ",
                afterBlank = " drilled into the rock to analyze mineral samples.",
                correctAnswer = "robot",
                hintTr = "robot",
                emoji = "🤖"
            ),
            BlankFillItem(
                id = "g10_t8_ex2_s7",
                label = "7.",
                beforeBlank = "A multi-stage Saturn V ",
                afterBlank = " provided enough thrust to escape Earth's gravitational pull.",
                correctAnswer = "rocket",
                hintTr = "roket",
                emoji = "🚀"
            ),
            BlankFillItem(
                id = "g10_t8_ex2_s8",
                label = "8.",
                beforeBlank = "All eight planets and their moons travel around the Sun in our ",
                afterBlank = ".",
                correctAnswer = "solar system",
                hintTr = "güneş sistemi",
                emoji = "☀️"
            ),
            BlankFillItem(
                id = "g10_t8_ex2_s9",
                label = "9.",
                beforeBlank = "The joint international ",
                afterBlank = " successfully mapped the south pole of the Moon.",
                correctAnswer = "space mission",
                hintTr = "uzay görevi",
                emoji = "🚩"
            ),
            BlankFillItem(
                id = "g10_t8_ex2_s10",
                label = "10.",
                beforeBlank = "The iconic ",
                afterBlank = " carried astronauts and heavy payloads into orbit for thirty years.",
                correctAnswer = "space shuttle",
                hintTr = "uzay mekiği",
                emoji = "🚀"
            )
        )
    )

    val grade10Theme8InlineChoices: List<InlineChoiceItem> = listOf(
        InlineChoiceItem("g10_t8_ic_1", "Astronomers warned that a giant ", "asteroid", "creature", "asteroid", " was passing near Earth's orbital path.", "☄️", "Select rocky body."),
        InlineChoiceItem("g10_t8_ic_2", "The experienced ", "astronaut", "satellite", "astronaut", " suited up for the spacewalk outside the module.", "👨‍🚀", "Select space traveler."),
        InlineChoiceItem("g10_t8_ic_3", "Without a protective ", "atmosphere", "comet", "atmosphere", ", life on Earth would be exposed to deadly cosmic radiation.", "🌍", "Select gas layer."),
        InlineChoiceItem("g10_t8_ic_4", "Comets, asteroids, and stars are fascinating ", "celestial", "tiny", "celestial", " bodies studied by astronomers.", "✨", "Select heavenly adjective."),
        InlineChoiceItem("g10_t8_ic_5", "A frozen ", "comet", "rocket", "comet", " leaves behind a luminous trail of gas and dust as it approaches the Sun.", "🌠", "Select icy wanderer."),
        InlineChoiceItem("g10_t8_ic_6", "Biologists on the space station ", "conduct experiments", "collect data", "conduct experiments", " to observe cellular growth in microgravity.", "🔬", "Select research action."),
        InlineChoiceItem("g10_t8_ic_7", "Known as the blue planet, ", "Earth", "Jupiter", "Earth", " is uniquely situated in the habitable zone.", "🌐", "Select our home planet."),
        InlineChoiceItem("g10_t8_ic_8", "Our Solar System is situated inside the spiral arms of the Milky Way ", "galaxy", "telescope", "galaxy", ".", "🌌", "Select star system."),
        InlineChoiceItem("g10_t8_ic_9", "Flight engineers prepared to ", "go on a spacewalk", "land", "go on a spacewalk", " to fix the communications array.", "🧑‍🚀", "Select extravehicular activity."),
        InlineChoiceItem("g10_t8_ic_10", "The immense gas giant with dozens of moons and a Great Red Spot is ", "Jupiter", "Venus", "Jupiter", ".", "🪐", "Select largest planet."),
        InlineChoiceItem("g10_t8_ic_11", "Engineers worked around the clock to ", "launch", "land", "launch", " the telecommunications satellite into orbit.", "🚀", "Select rocket propulsion action."),
        InlineChoiceItem("g10_t8_ic_12", "Scientists study the red surface and dried river valleys of ", "Mars", "Neptune", "Mars", " for evidence of past microbial life.", "🔴", "Select the Red Planet."),
        InlineChoiceItem("g10_t8_ic_13", "A brilliant streak of light flared up as a ", "meteor", "rocket", "meteor", " burned in the upper atmosphere.", "💫", "Select shooting star."),
        InlineChoiceItem("g10_t8_ic_14", "The International Space Station completes one full ", "orbit", "space colony", "orbit", " around Earth every 90 minutes.", "🛰️", "Select elliptical path."),
        InlineChoiceItem("g10_t8_ic_15", "An autonomous wheeled ", "robot", "space capsule", "robot", " collected core rock samples on the lunar crater.", "🤖", "Select automated machine."),
        InlineChoiceItem("g10_t8_ic_16", "A massive multi-stage ", "rocket", "satellite", "rocket", " ignited its boosters to propel the capsule into deep space.", "🚀", "Select spacecraft booster."),
        InlineChoiceItem("g10_t8_ic_17", "GPS navigation on our smartphones relies on a constellation of artificial ", "satellite", "comet", "satellite", " equipment in orbit.", "🛰️", "Select orbiting transmitter."),
        InlineChoiceItem("g10_t8_ic_18", "The Sun, eight major planets, and dwarf planets make up our ", "solar system", "space shuttle", "solar system", ".", "☀️", "Select star and planets."),
        InlineChoiceItem("g10_t8_ic_19", "Astronomers look through the James Webb space ", "telescope", "rocket", "telescope", " to observe the earliest galaxies.", "🔭", "Select viewing instrument."),
        InlineChoiceItem("g10_t8_ic_20", "Billions of galaxies and trillions of stars are scattered throughout the expanding ", "universe", "orbit", "universe", ".", "🌠", "Select all of space and time.")
    )

    val grade10Theme8Definitions: Map<String, String> = mapOf(
        "asteroid" to "a small rocky body orbiting the Sun",
        "astronaut" to "a person who is trained to travel in a spacecraft",
        "atmosphere" to "the layer of gases surrounding a planet",
        "celestial" to "relating to the sky or outer space",
        "collect data" to "to gather facts, measurements, or information for scientific analysis",
        "comet" to "a celestial object of ice and dust with a glowing tail when near the Sun",
        "conduct experiments" to "to carry out scientific tests to discover or prove something",
        "creature" to "any living being, especially an animal or alien life form",
        "earth" to "the planet on which we live; the third planet from the Sun",
        "galaxy" to "a massive system of stars, gas, and dust held together by gravity",
        "go on a spacewalk" to "to move around in space outside a spacecraft",
        "jupiter" to "the largest planet in the solar system, a gas giant",
        "land" to "to arrive on the ground or surface after a flight",
        "launch" to "to send a rocket, spacecraft, or satellite into the air or space",
        "mars" to "the fourth planet from the Sun, known as the Red Planet",
        "mercury" to "the smallest planet in the solar system and closest to the Sun",
        "meteor" to "a small piece of rock that burns brightly as it enters Earth's atmosphere",
        "milky way" to "the spiral galaxy that contains our Solar System",
        "mysterious" to "difficult or impossible to understand, explain, or identify",
        "neptune" to "the eighth and farthest known solar planet from the Sun",
        "orbit" to "the curved path of a celestial object or spacecraft around a star or planet",
        "rare" to "not occurring very often; unusual or uncommon",
        "revolve" to "to move in a circular or elliptical orbit around another object",
        "robot" to "a machine capable of carrying out complex actions automatically",
        "rocket" to "a vehicle designed to travel into space powered by burning fuel",
        "satellite" to "an artificial body or moon placed in orbit around a planet",
        "saturn" to "the second-largest planet in the solar system, famous for its ring system",
        "solar system" to "the Sun together with the group of celestial bodies that orbit it",
        "space capsule" to "a pressurized module designed to support human life in space",
        "space colony" to "a permanent human settlement located outside Earth",
        "space mission" to "a journey by a spacecraft to perform a specific task or scientific research",
        "space shuttle" to "a reusable spacecraft designed to transport astronauts and cargo",
        "space travel" to "travel through outer space",
        "spacecraft" to "a vehicle or machine designed to fly in outer space",
        "take off" to "to leave the ground and begin flight",
        "telescope" to "an optical instrument designed to observe distant celestial objects",
        "tiny" to "extremely small in size",
        "universe" to "all existing matter, space, and time considered as a whole",
        "unknown" to "not known, familiar, or identified",
        "uranus" to "the seventh planet from the Sun, an ice giant with a tilted rotation axis",
        "venus" to "the second planet from the Sun, possessing a dense toxic atmosphere",
        "weird" to "suggesting something supernatural; extraordinarily strange"
    )

    // =========================================================================
    // REPOSITORY QUERY METHODS
    // =========================================================================
    fun getBlankFillExercises(unit: EnglishUnit): List<CefrBlankFillExercise> {
        if (unit.grade == 9 && unit.unitNumber == 1) {
            return listOf(grade9Theme1Exercise1, grade9Theme1Exercise2)
        }
        if (unit.grade == 9 && unit.unitNumber == 2) {
            return listOf(grade9Theme2Exercise1, grade9Theme2Exercise2)
        }
        if (unit.grade == 9 && unit.unitNumber == 3) {
            return listOf(grade9Theme3Exercise1, grade9Theme3Exercise2)
        }
        if (unit.grade == 9 && unit.unitNumber == 4) {
            return listOf(grade9Theme4Exercise1, grade9Theme4Exercise2)
        }
        if (unit.grade == 9 && unit.unitNumber == 5) {
            return listOf(grade9Theme5Exercise1, grade9Theme5Exercise2)
        }
        if (unit.grade == 9 && unit.unitNumber == 6) {
            return listOf(grade9Theme6Exercise1, grade9Theme6Exercise2)
        }
        if (unit.grade == 9 && unit.unitNumber == 7) {
            return listOf(grade9Theme7Exercise1, grade9Theme7Exercise2)
        }
        if (unit.grade == 9 && unit.unitNumber == 8) {
            return listOf(grade9Theme8Exercise1, grade9Theme8Exercise2)
        }
        if (unit.grade == 10 && unit.unitNumber == 1) {
            return listOf(grade10Theme1Exercise1, grade10Theme1Exercise2)
        }
        if (unit.grade == 10 && unit.unitNumber == 2) {
            return listOf(grade10Theme2Exercise1, grade10Theme2Exercise2)
        }
        if (unit.grade == 10 && unit.unitNumber == 3) {
            return listOf(grade10Theme3Exercise1, grade10Theme3Exercise2)
        }
        if (unit.grade == 10 && unit.unitNumber == 4) {
            return listOf(grade10Theme4Exercise1, grade10Theme4Exercise2)
        }
        if (unit.grade == 10 && unit.unitNumber == 5) {
            return listOf(grade10Theme5Exercise1, grade10Theme5Exercise2)
        }
        if (unit.grade == 10 && unit.unitNumber == 6) {
            return listOf(grade10Theme6Exercise1, grade10Theme6Exercise2)
        }
        if (unit.grade == 10 && unit.unitNumber == 7) {
            return listOf(grade10Theme7Exercise1, grade10Theme7Exercise2)
        }
        if (unit.grade == 10 && unit.unitNumber == 8) {
            return listOf(grade10Theme8Exercise1, grade10Theme8Exercise2)
        }
        return emptyList()
    }

    fun getInlineChoiceItems(unit: EnglishUnit, step: Int = 1): List<InlineChoiceItem> {
        if (unit.grade == 9 && unit.unitNumber == 1) {
            return grade9Theme1InlineChoices
        }
        if (unit.grade == 9 && unit.unitNumber == 2) {
            return grade9Theme2InlineChoices
        }
        if (unit.grade == 9 && unit.unitNumber == 3) {
            return grade9Theme3InlineChoices
        }
        if (unit.grade == 9 && unit.unitNumber == 4) {
            return grade9Theme4InlineChoices
        }
        if (unit.grade == 9 && unit.unitNumber == 5) {
            return grade9Theme5InlineChoices
        }
        if (unit.grade == 9 && unit.unitNumber == 6) {
            return grade9Theme6InlineChoices
        }
        if (unit.grade == 9 && unit.unitNumber == 7) {
            return grade9Theme7InlineChoices
        }
        if (unit.grade == 9 && unit.unitNumber == 8) {
            return grade9Theme8InlineChoices
        }
        if (unit.grade == 10 && unit.unitNumber == 1) {
            return grade10Theme1InlineChoices
        }
        if (unit.grade == 10 && unit.unitNumber == 2) {
            return grade10Theme2InlineChoices
        }
        if (unit.grade == 10 && unit.unitNumber == 3) {
            return grade10Theme3InlineChoices
        }
        if (unit.grade == 10 && unit.unitNumber == 4) {
            return grade10Theme4InlineChoices
        }
        if (unit.grade == 10 && unit.unitNumber == 5) {
            return grade10Theme5InlineChoices
        }
        if (unit.grade == 10 && unit.unitNumber == 6) {
            return grade10Theme6InlineChoices
        }
        if (unit.grade == 10 && unit.unitNumber == 7) {
            return grade10Theme7InlineChoices
        }
        if (unit.grade == 10 && unit.unitNumber == 8) {
            return grade10Theme8InlineChoices
        }
        return emptyList()
    }

    fun getTestsForUnit(unit: EnglishUnit): List<Grade8Test> {
        if (unit.grade == 9 && unit.unitNumber == 1) {
            return grade9Theme1Tests
        }
        if (unit.grade == 9 && unit.unitNumber == 2) {
            return grade9Theme2Tests
        }
        if (unit.grade == 9 && unit.unitNumber == 3) {
            return grade9Theme3Tests
        }
        if (unit.grade == 9 && unit.unitNumber == 4) {
            return grade9Theme4Tests
        }
        if (unit.grade == 9 && unit.unitNumber == 5) {
            return grade9Theme5Tests
        }
        if (unit.grade == 9 && unit.unitNumber == 6) {
            return grade9Theme6Tests
        }
        if (unit.grade == 9 && unit.unitNumber == 7) {
            return grade9Theme7Tests
        }
        if (unit.grade == 9 && unit.unitNumber == 8) {
            return grade9Theme8Tests
        }
        if (unit.grade == 10 && unit.unitNumber == 1) {
            return grade10Theme1Tests
        }
        if (unit.grade == 10 && unit.unitNumber == 2) {
            return grade10Theme2Tests
        }
        if (unit.grade == 10 && unit.unitNumber == 3) {
            return grade10Theme3Tests
        }
        if (unit.grade == 10 && unit.unitNumber == 4) {
            return grade10Theme4Tests
        }
        if (unit.grade == 10 && unit.unitNumber == 5) {
            return grade10Theme5Tests
        }
        if (unit.grade == 10 && unit.unitNumber == 6) {
            return grade10Theme6Tests
        }
        if (unit.grade == 10 && unit.unitNumber == 7) {
            return grade10Theme7Tests
        }
        if (unit.grade == 10 && unit.unitNumber == 8) {
            return grade10Theme8Tests
        }
        return emptyList()
    }

    fun getDefinition(word: String): String? {
        val normalized = word.lowercase().trim()
        return grade9Theme1Definitions[normalized] 
            ?: grade9Theme2Definitions[normalized]
            ?: grade9Theme3Definitions[normalized]
            ?: grade9Theme4Definitions[normalized]
            ?: grade9Theme5Definitions[normalized]
            ?: grade9Theme6Definitions[normalized]
            ?: grade9Theme7Definitions[normalized]
            ?: grade9Theme8Definitions[normalized]
            ?: grade10Theme1Definitions[normalized]
            ?: grade10Theme2Definitions[normalized]
            ?: grade10Theme3Definitions[normalized]
            ?: grade10Theme4Definitions[normalized]
            ?: grade10Theme5Definitions[normalized]
            ?: grade10Theme6Definitions[normalized]
            ?: grade10Theme7Definitions[normalized]
            ?: grade10Theme8Definitions[normalized]
    }
}
