package com.example.data.repository

import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * Test questions for Theme 7 (Society and Community / Toplum ve Birey).
 * Contains 2 Tests (20 questions total = 2 tests of 10 questions each):
 * - Test 1: Vocabulary Test 7 (Part 1, Q1-10)
 * - Test 2: Vocabulary Test 7 (Part 2, Q11-20)
 */
object Theme7TestsData {

    // =========================================================================
    // VOCABULARY TEST 7 - Part 1 (Questions 1 - 10)
    // =========================================================================
    val vocabTest7Part1Questions = listOf(
        Grade8TestQuestion(
            id = "th7_t1_q1",
            unitTitle = "Theme 7: Society & Community",
            questionText = "1. The ---- of individuals to volunteer work contributes significantly to building a sense of community and support.",
            optionA = "obsession",
            optionB = "attachment",
            optionC = "commitment",
            optionD = "integration",
            optionE = "isolation",
            correctOption = "C",
            explanation = "commitment: bağlılık, özveri, adanmışlık. Bireylerin gönüllü çalışmalara olan bağlılığı/özverisi (commitment), topluluk duygusu ve dayanışma oluşturmaya önemli ölçüde katkı sağlar.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "th7_t1_q2",
            unitTitle = "Theme 7: Society & Community",
            questionText = "2. The fear of social ---- can prevent people from being themselves and fully participating in society.",
            optionA = "adoption",
            optionB = "inequality",
            optionC = "assumption",
            optionD = "rejection",
            optionE = "support",
            correctOption = "D",
            explanation = "rejection: dışlanma, reddedilme. Sosyal dışlanma/reddedilme (rejection) korkusu, insanların kendileri olmalarını ve topluma tam olarak katılmalarını engelleyebilir.",
            illustrationEmoji = "👥"
        ),
        Grade8TestQuestion(
            id = "th7_t1_q3",
            unitTitle = "Theme 7: Society & Community",
            questionText = "3. Individuals should work together and follow a systematic ---- to ensure the quality and efficiency of their work.",
            optionA = "resident",
            optionB = "nomination",
            optionC = "confusion",
            optionD = "condemnation",
            optionE = "approach",
            correctOption = "E",
            explanation = "approach: yaklaşım, yöntem. Bireyler birlikte çalışmalı ve çalışmalarının kalitesini ve verimliliğini sağlamak için sistematik bir yaklaşım (approach) izlemelidir.",
            illustrationEmoji = "📋"
        ),
        Grade8TestQuestion(
            id = "th7_t1_q4",
            unitTitle = "Theme 7: Society & Community",
            questionText = "4. People with disabilities often face the ---- of being in an environment that may not meet their needs.",
            optionA = "decision",
            optionB = "prohibition",
            optionC = "evenness",
            optionD = "burden",
            optionE = "mutuality",
            correctOption = "D",
            explanation = "burden: yük, zorluk, külfet. Engelli bireyler genellikle ihtiyaçlarını karşılamayabilecek bir çevrede bulunmanın getirdiği yük/külfet (burden) ile karşılaşırlar.",
            illustrationEmoji = "♿"
        ),
        Grade8TestQuestion(
            id = "th7_t1_q5",
            unitTitle = "Theme 7: Society & Community",
            questionText = "5. Individuals who are ---- with their work may experience difficulties in maintaining a healthy work-life balance.",
            optionA = "tactless",
            optionB = "obsessed",
            optionC = "unsupported",
            optionD = "impaired",
            optionE = "approachable",
            correctOption = "B",
            explanation = "obsessed: takıntılı, kafayı takmış. İşlerine takıntılı (obsessed) olan bireyler, sağlıklı bir iş-yaşam dengesi kurmakta güçlük çekebilirler.",
            illustrationEmoji = "💼"
        ),
        Grade8TestQuestion(
            id = "th7_t1_q6",
            unitTitle = "Theme 7: Society & Community",
            questionText = "6. Finding a career that is ---- with one's skills, interests, and values is crucial for a fulfilling and satisfying work life.",
            optionA = "undecided",
            optionB = "unready",
            optionC = "isolated",
            optionD = "compatible",
            optionE = "likely",
            correctOption = "D",
            explanation = "compatible: uyumlu. Kişinin becerileri, ilgi alanları ve değerleriyle uyumlu (compatible) bir kariyer bulması, tatmin edici bir çalışma hayatı için çok önemlidir.",
            illustrationEmoji = "🎯"
        ),
        Grade8TestQuestion(
            id = "th7_t1_q7",
            unitTitle = "Theme 7: Society & Community",
            questionText = "7. Society's laws and norms can be ---- and hard to follow for some, especially if they come from different cultural backgrounds.",
            optionA = "confusing",
            optionB = "attached",
            optionC = "insubstantial",
            optionD = "reasonable",
            optionE = "uneven",
            correctOption = "A",
            explanation = "confusing: kafa karıştırıcı, anlaşılması güç. Toplumun yasaları ve normları, özellikle farklı kültürel kökenlerden gelenler için kafa karıştırıcı (confusing) ve takip etmesi zor olabilir.",
            illustrationEmoji = "❓"
        ),
        Grade8TestQuestion(
            id = "th7_t1_q8",
            unitTitle = "Theme 7: Society & Community",
            questionText = "8. Following the traffic rules is ---- for every driver, as it ensures the safety of themselves and others on the road.",
            optionA = "unequal",
            optionB = "committed",
            optionC = "burdensome",
            optionD = "integrated",
            optionE = "compulsory",
            correctOption = "E",
            explanation = "compulsory: zorunlu. Trafik kurallarına uymak her sürücü için zorunludur (compulsory); çünkü hem kendilerinin hem de yoldaki diğer kişilerin güvenliğini sağlar.",
            illustrationEmoji = "🚦"
        ),
        Grade8TestQuestion(
            id = "th7_t1_q9",
            unitTitle = "Theme 7: Society & Community",
            questionText = "9. Treating all students ---- in the classroom is essential for creating a positive learning environment.",
            optionA = "mutually",
            optionB = "fundamentally",
            optionC = "decisively",
            optionD = "equitably",
            optionE = "substantially",
            correctOption = "D",
            explanation = "equitably: adilce, eşit bir biçimde. Sınıftaki tüm öğrencilere adil bir şekilde (equitably) davranmak, olumlu bir öğrenme ortamı oluşturmak için şarttır.",
            illustrationEmoji = "⚖️"
        ),
        Grade8TestQuestion(
            id = "th7_t1_q10",
            unitTitle = "Theme 7: Society & Community",
            questionText = "10. Many students ---- admit that they need more guidance and feedback, as they struggle with the workload and deadlines.",
            optionA = "lightly",
            optionB = "fiercely",
            optionC = "frankly",
            optionD = "fittingly",
            optionE = "assumedly",
            correctOption = "C",
            explanation = "frankly: dürüstçe, samimiyetle, açıkça. Birçok öğrenci, iş yükü ve son teslim tarihleriyle zorlandıkları için daha fazla rehberlik ve geribildirime ihtiyaç duyduklarını dürüstçe/açıkça (frankly) itiraf ediyor.",
            illustrationEmoji = "🗣️"
        )
    )

    // =========================================================================
    // VOCABULARY TEST 7 - Part 2 (Questions 11 - 20)
    // =========================================================================
    val vocabTest7Part2Questions = listOf(
        Grade8TestQuestion(
            id = "th7_t2_q11",
            unitTitle = "Theme 7: Society & Community",
            questionText = "11. People who joined sociology research ---- conducted surveys, analysed data, and shared their findings with one another.",
            optionA = "collaboratively",
            optionB = "supportively",
            optionC = "prohibitively",
            optionD = "mindfully",
            optionE = "unreasonably",
            correctOption = "A",
            explanation = "collaboratively: iş birliği içinde, ortaklaşa. Sosyoloji araştırmasına katılan kişiler anketleri iş birliği içinde (collaboratively) yürüttü, verileri analiz etti ve bulgularını paylaştı.",
            illustrationEmoji = "🧑‍🤝‍🧑"
        ),
        Grade8TestQuestion(
            id = "th7_t2_q12",
            unitTitle = "Theme 7: Society & Community",
            questionText = "12. In daily interactions, anyone should ---- express their disagreement without offending others or causing conflicts.",
            optionA = "reliably",
            optionB = "tactfully",
            optionC = "readily",
            optionD = "evenly",
            optionE = "loosely",
            correctOption = "B",
            explanation = "tactfully: incelikle, nazikçe, düşünceli bir şekilde. Günlük etkileşimlerde herkes başkalarını kırmadan veya çatışmaya yol açmadan anlaşmazlığını incelikle/nazikçe (tactfully) ifade etmelidir.",
            illustrationEmoji = "🕊️"
        ),
        Grade8TestQuestion(
            id = "th7_t2_q13",
            unitTitle = "Theme 7: Society & Community",
            questionText = "13. Activities like cooking together or sharing a bedtime routine play a vital role in helping children ---- to their parents.",
            optionA = "assume",
            optionB = "reject",
            optionC = "attach",
            optionD = "adopt",
            optionE = "confuse",
            correctOption = "C",
            explanation = "attach: bağlanmak. Birlikte yemek pişirmek veya uyku rutinini paylaşmak gibi aktiviteler, çocukların ebeveynlerine bağlanmasında (attach) hayati rol oynar.",
            illustrationEmoji = "👨‍👩‍👧"
        ),
        Grade8TestQuestion(
            id = "th7_t2_q14",
            unitTitle = "Theme 7: Society & Community",
            questionText = "14. International student exchange programmes ---- global understanding by connecting people from different cultures.",
            optionA = "condemn",
            optionB = "impair",
            optionC = "approach",
            optionD = "reside",
            optionE = "foster",
            correctOption = "E",
            explanation = "foster: geliştirmek, teşvik etmek, büyütmek. Uluslararası öğrenci değişim programları, farklı kültürlerden insanları bir araya getirerek küresel anlayışı teşvik eder/geliştirir (foster).",
            illustrationEmoji = "🌍"
        ),
        Grade8TestQuestion(
            id = "th7_t2_q15",
            unitTitle = "Theme 7: Society & Community",
            questionText = "15. The constant use of electronic devices in social settings can ---- individuals from meaningful face-to-face interactions.",
            optionA = "commit",
            optionB = "prohibit",
            optionC = "integrate",
            optionD = "isolate",
            optionE = "decide",
            correctOption = "D",
            explanation = "isolate: soyutlamak, yalnızlaştırmak. Sosyal ortamlarda elektronik cihazların sürekli kullanımı, bireyleri anlamlı yüz yüze iletişimden soyutlayabilir/yalnızlaştırabilir (isolate).",
            illustrationEmoji = "📱"
        ),
        Grade8TestQuestion(
            id = "th7_t2_q16",
            unitTitle = "Theme 7: Society & Community",
            questionText = "16. Educational institutions must ---- visually impaired students by providing personalised learning materials.",
            optionA = "collaborate",
            optionB = "support",
            optionC = "undergo",
            optionD = "equate",
            optionE = "overlook",
            correctOption = "B",
            explanation = "support: desteklemek. Eğitim kurumları, kişiselleştirilmiş öğrenme materyalleri sunarak görme engelli öğrencileri desteklemelidir (support).",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th7_t2_q17",
            unitTitle = "Theme 7: Society & Community",
            questionText = "17. Students' academic success mostly ---- their personal efforts and governments' effective educational policies.",
            optionA = "hands down",
            optionB = "gets along",
            optionC = "wears out",
            optionD = "relies on",
            optionE = "puts aside",
            correctOption = "D",
            explanation = "relies on: dayanmak, bağlı olmak. Öğrencilerin akademik başarısı çoğunlukla kişisel çabalarına ve hükümetlerin etkili eğitim politikalarına dayanır/bağlıdır (relies on).",
            illustrationEmoji = "🎓"
        ),
        Grade8TestQuestion(
            id = "th7_t2_q18",
            unitTitle = "Theme 7: Society & Community",
            questionText = "18. Nations can ---- societal challenges by protecting their citizens' fundamental rights and freedoms.",
            optionA = "fit into",
            optionB = "let down",
            optionC = "get through",
            optionD = "put off",
            optionE = "live on",
            correctOption = "C",
            explanation = "get through: atlatmak, üstesinden gelmek. Uluslar, vatandaşlarının temel hak ve özgürlüklerini koruyarak toplumsal zorlukların üstesinden gelebilirler/atlatabilirler (get through).",
            illustrationEmoji = "🛡️"
        ),
        Grade8TestQuestion(
            id = "th7_t2_q19",
            unitTitle = "Theme 7: Society & Community",
            questionText = "19. Employees can better ---- the business culture when workplaces provide a more inclusive and equal working environment.",
            optionA = "get through",
            optionB = "put aside",
            optionC = "hand down",
            optionD = "rely on",
            optionE = "fit into",
            correctOption = "E",
            explanation = "fit into: uyum sağlamak, adapte olmak. İşyerleri daha kapsayıcı ve eşit bir çalışma ortamı sağladığında, çalışanlar iş kültürüne daha iyi uyum sağlayabilirler (fit into).",
            illustrationEmoji = "🏢"
        ),
        Grade8TestQuestion(
            id = "th7_t2_q20",
            unitTitle = "Theme 7: Society & Community",
            questionText = "20. Authorities and charities should cooperate to help citizens who struggle to ---- limited incomes.",
            optionA = "let down",
            optionB = "live on",
            optionC = "wear out",
            optionD = "put off",
            optionE = "get along",
            correctOption = "B",
            explanation = "live on: ...ile geçinmek, yaşamını sürdürmek. Yetkililer ve hayır kurumları, kısıtlı gelirlerle geçinmekte (live on) zorlanan vatandaşlara yardım etmek için iş birliği yapmalıdır.",
            illustrationEmoji = "💵"
        )
    )

    val tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1",
            description = "Theme 7: Society & Community (10 Soru)",
            questions = vocabTest7Part1Questions
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2",
            description = "Theme 7: Society & Community (10 Soru)",
            questions = vocabTest7Part2Questions
        ),
        Grade8Test(
            testNumber = 3,
            title = "Test 3",
            description = "Theme 7: Society & Community (10 Soru)",
            questions = Theme7ExtraTestsPart1.test3Questions
        ),
        Grade8Test(
            testNumber = 4,
            title = "Test 4",
            description = "Theme 7: Society & Community (10 Soru)",
            questions = Theme7ExtraTestsPart1.test4Questions
        ),
        Grade8Test(
            testNumber = 5,
            title = "Test 5",
            description = "Theme 7: Society & Community (10 Soru)",
            questions = Theme7ExtraTestsPart1.test5Questions
        ),
        Grade8Test(
            testNumber = 6,
            title = "Test 6",
            description = "Theme 7: Society & Community (10 Soru)",
            questions = Theme7ExtraTestsPart2.test6Questions
        ),
        Grade8Test(
            testNumber = 7,
            title = "Test 7",
            description = "Theme 7: Society & Community (10 Soru)",
            questions = Theme7ExtraTestsPart2.test7Questions
        ),
        Grade8Test(
            testNumber = 8,
            title = "Test 8",
            description = "Theme 7: Society & Community (10 Soru)",
            questions = Theme7ExtraTestsPart2.test8Questions
        ),
        Grade8Test(
            testNumber = 9,
            title = "Test 9",
            description = "Theme 7: Society & Community (10 Soru)",
            questions = Theme7ExtraTestsPart3.test9Questions
        ),
        Grade8Test(
            testNumber = 10,
            title = "Test 10",
            description = "Theme 7: Society & Community (10 Soru)",
            questions = Theme7ExtraTestsPart3.test10Questions
        ),
        Grade8Test(
            testNumber = 11,
            title = "Test 11",
            description = "Theme 7: Society & Community (10 Soru)",
            questions = Theme7ExtraTestsPart3.test11Questions
        )
    )
}
