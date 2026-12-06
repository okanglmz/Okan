package com.example.data.repository

import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * Extra Tests for Theme 3: Wellness and Healing (Sağlık ve İyileşme)
 * Batch 1: Test 7, Test 8, Test 9 (Questions 1 - 30)
 */
object Theme3ExtraTestsPart1 {

    // ==========================================
    // TEST 7 (Questions 1 - 10)
    // Cloze Test: Regular Exercise & Skincare
    // ==========================================
    val test7Questions = listOf(
        // Q1-5 Passage: Regular Exercise
        Grade8TestQuestion(
            id = "th3_t7_q1",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Regular exercise is important for teenagers (1)---- it supports physical health and mental well-being. (2)---- research suggests that adolescents who engage in daily physical activity tend to experience lower levels of stress, an improved mood, and better concentration. Additionally, exercise (3)---- intense to get the benefits—biking, swimming, or even short walks can be just as effective. Finding a routine that allows teenagers to (4)---- while having fun is key to living a healthy lifestyle. In conclusion, doing the chosen physical activity for (5)---- 60 minutes a day can help them become healthier and more active in the future.""",
            questionText = "1.",
            optionA = "while",
            optionB = "because",
            optionC = "after",
            optionD = "before",
            optionE = "until",
            correctOption = "B",
            explanation = "because: çünkü / -dığı için. Düzenli egzersiz gençler için önemlidir çünkü (because) fiziksel sağlığı ve zihinsel esenliği destekler.",
            illustrationEmoji = "🏃"
        ),
        Grade8TestQuestion(
            id = "th3_t7_q2",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Regular exercise is important for teenagers (1)---- it supports physical health and mental well-being. (2)---- research suggests that adolescents who engage in daily physical activity tend to experience lower levels of stress, an improved mood, and better concentration. Additionally, exercise (3)---- intense to get the benefits—biking, swimming, or even short walks can be just as effective. Finding a routine that allows teenagers to (4)---- while having fun is key to living a healthy lifestyle. In conclusion, doing the chosen physical activity for (5)---- 60 minutes a day can help them become healthier and more active in the future.""",
            questionText = "2.",
            optionA = "A couple of",
            optionB = "Several",
            optionC = "A great deal of",
            optionD = "None of",
            optionE = "A few",
            correctOption = "C",
            explanation = "A great deal of: çok miktarda / pek çok. 'Research' sayılamayan (uncountable) bir isim olduğu için 'a great deal of research' doğru kullanımdır.",
            illustrationEmoji = "📊"
        ),
        Grade8TestQuestion(
            id = "th3_t7_q3",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Regular exercise is important for teenagers (1)---- it supports physical health and mental well-being. (2)---- research suggests that adolescents who engage in daily physical activity tend to experience lower levels of stress, an improved mood, and better concentration. Additionally, exercise (3)---- intense to get the benefits—biking, swimming, or even short walks can be just as effective. Finding a routine that allows teenagers to (4)---- while having fun is key to living a healthy lifestyle. In conclusion, doing the chosen physical activity for (5)---- 60 minutes a day can help them become healthier and more active in the future.""",
            questionText = "3.",
            optionA = "does not have to be",
            optionB = "would not be",
            optionC = "had better not be",
            optionD = "did not use to be",
            optionE = "is not allowed to be",
            correctOption = "A",
            explanation = "does not have to be: zorunda değildir / gerekmez. Faydalarını görmek için egzersizin yoğun olması gerekmez (does not have to be intense).",
            illustrationEmoji = "🚴"
        ),
        Grade8TestQuestion(
            id = "th3_t7_q4",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Regular exercise is important for teenagers (1)---- it supports physical health and mental well-being. (2)---- research suggests that adolescents who engage in daily physical activity tend to experience lower levels of stress, an improved mood, and better concentration. Additionally, exercise (3)---- intense to get the benefits—biking, swimming, or even short walks can be just as effective. Finding a routine that allows teenagers to (4)---- while having fun is key to living a healthy lifestyle. In conclusion, doing the chosen physical activity for (5)---- 60 minutes a day can help them become healthier and more active in the future.""",
            questionText = "4.",
            optionA = "break down",
            optionB = "give up",
            optionC = "pull through",
            optionD = "work out",
            optionE = "get over",
            correctOption = "D",
            explanation = "work out: egzersiz/antrenman yapmak. Eğlenirken egzersiz yapmalarını (work out) sağlayan bir rutin bulmak sağlıklı bir yaşam tarzının anahtarıdır.",
            illustrationEmoji = "💪"
        ),
        Grade8TestQuestion(
            id = "th3_t7_q5",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Regular exercise is important for teenagers (1)---- it supports physical health and mental well-being. (2)---- research suggests that adolescents who engage in daily physical activity tend to experience lower levels of stress, an improved mood, and better concentration. Additionally, exercise (3)---- intense to get the benefits—biking, swimming, or even short walks can be just as effective. Finding a routine that allows teenagers to (4)---- while having fun is key to living a healthy lifestyle. In conclusion, doing the chosen physical activity for (5)---- 60 minutes a day can help them become healthier and more active in the future.""",
            questionText = "5.",
            optionA = "across",
            optionB = "during",
            optionC = "between",
            optionD = "besides",
            optionE = "around",
            correctOption = "E",
            explanation = "around: yaklaşık / civarında. Günde yaklaşık (around) 60 dakika seçilen fiziksel aktiviteyi yapmak daha sağlıklı ve aktif olmalarına yardımcı olabilir.",
            illustrationEmoji = "⏱️"
        ),

        // Q6-10 Passage: Taking Care of Your Skin
        Grade8TestQuestion(
            id = "th3_t7_q6",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Taking care of your skin is important for more than just looking good. Proper skincare (6)---- common problems like acne, dryness, and irritation. First, washing your face gently twice a day helps remove dirt and excess oil. Then, using a moisturiser (7)---- your skin hydrated and smooth. Don’t forget sunscreen, (8)---- protecting your skin from the sun’s rays prevents damage and premature ageing. Also, you should avoid sharing makeup or skincare products with (9)---- to prevent the spread of bacteria. (10)----, drinking enough water and eating healthy foods can support your skin from the inside out.""",
            questionText = "6.",
            optionA = "prevented",
            optionB = "can prevent",
            optionC = "had prevented",
            optionD = "will have prevented",
            optionE = "was preventing",
            correctOption = "B",
            explanation = "can prevent: önleyebilir. Doğru cilt bakımı akne, kuruluk ve tahriş gibi yaygın problemleri önleyebilir (can prevent).",
            illustrationEmoji = "🧴"
        ),
        Grade8TestQuestion(
            id = "th3_t7_q7",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Taking care of your skin is important for more than just looking good. Proper skincare (6)---- common problems like acne, dryness, and irritation. First, washing your face gently twice a day helps remove dirt and excess oil. Then, using a moisturiser (7)---- your skin hydrated and smooth. Don’t forget sunscreen, (8)---- protecting your skin from the sun’s rays prevents damage and premature ageing. Also, you should avoid sharing makeup or skincare products with (9)---- to prevent the spread of bacteria. (10)----, drinking enough water and eating healthy foods can support your skin from the inside out.""",
            questionText = "7.",
            optionA = "keeps",
            optionB = "would keep",
            optionC = "was keeping",
            optionD = "kept",
            optionE = "had kept",
            correctOption = "A",
            explanation = "keeps: tutar / korur. Nemlendirici kullanmak (using a moisturiser - tekil özne) cildinizi nemli ve pürüzsüz tutar (keeps).",
            illustrationEmoji = "💧"
        ),
        Grade8TestQuestion(
            id = "th3_t7_q8",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Taking care of your skin is important for more than just looking good. Proper skincare (6)---- common problems like acne, dryness, and irritation. First, washing your face gently twice a day helps remove dirt and excess oil. Then, using a moisturiser (7)---- your skin hydrated and smooth. Don’t forget sunscreen, (8)---- protecting your skin from the sun’s rays prevents damage and premature ageing. Also, you should avoid sharing makeup or skincare products with (9)---- to prevent the spread of bacteria. (10)----, drinking enough water and eating healthy foods can support your skin from the inside out.""",
            questionText = "8.",
            optionA = "so",
            optionB = "as",
            optionC = "although",
            optionD = "unless",
            optionE = "whereas",
            correctOption = "B",
            explanation = "as: çünkü / -dığı için. Güneş kremini unutmayın, çünkü (as) cildinizi güneş ışınlarından korumak hasarı ve erken yaşlanmayı önler.",
            illustrationEmoji = "☀️"
        ),
        Grade8TestQuestion(
            id = "th3_t7_q9",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Taking care of your skin is important for more than just looking good. Proper skincare (6)---- common problems like acne, dryness, and irritation. First, washing your face gently twice a day helps remove dirt and excess oil. Then, using a moisturiser (7)---- your skin hydrated and smooth. Don’t forget sunscreen, (8)---- protecting your skin from the sun’s rays prevents damage and premature ageing. Also, you should avoid sharing makeup or skincare products with (9)---- to prevent the spread of bacteria. (10)----, drinking enough water and eating healthy foods can support your skin from the inside out.""",
            questionText = "9.",
            optionA = "every other",
            optionB = "another",
            optionC = "the other",
            optionD = "others",
            optionE = "each other",
            correctOption = "D",
            explanation = "others: başkaları / diğerleri. Bakterilerin yayılmasını önlemek için makyaj veya cilt bakım ürünlerini başkalarıyla (others) paylaşmaktan kaçınmalısınız.",
            illustrationEmoji = "💄"
        ),
        Grade8TestQuestion(
            id = "th3_t7_q10",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Taking care of your skin is important for more than just looking good. Proper skincare (6)---- common problems like acne, dryness, and irritation. First, washing your face gently twice a day helps remove dirt and excess oil. Then, using a moisturiser (7)---- your skin hydrated and smooth. Don’t forget sunscreen, (8)---- protecting your skin from the sun’s rays prevents damage and premature ageing. Also, you should avoid sharing makeup or skincare products with (9)---- to prevent the spread of bacteria. (10)----, drinking enough water and eating healthy foods can support your skin from the inside out.""",
            questionText = "10.",
            optionA = "Finally",
            optionB = "Instead",
            optionC = "However",
            optionD = "Otherwise",
            optionE = "Nevertheless",
            correctOption = "A",
            explanation = "Finally: Son olarak. Paragraftaki sıralama adımları (First, Then, Also, Finally) son adımı 'Finally' (Son olarak) ile bağlar.",
            illustrationEmoji = "🥗"
        )
    )

    // ==========================================
    // TEST 8 (Questions 11 - 20)
    // Cloze Test: The Human Microbiome & Food Addiction
    // ==========================================
    val test8Questions = listOf(
        // Q11-15 Passage: The Human Microbiome
        Grade8TestQuestion(
            id = "th3_t8_q11",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The human microbiome is made up of trillions of microorganisms, like bacteria, viruses, and fungi, (11)---- inside and on our bodies. Most of these microbes live in the gut and are essential (12)---- our health. They help with digestion, produce vitamins, and support the immune system. Many things (13)---- the balance of the microbiome, such as diet, stress, sleep, and antibiotic use. An unhealthy microbiome can lead to issues like digestive problems, skin conditions, and even mood disorders. (14)---- maintaining a healthy microbiome through a balanced diet, including prebiotics and probiotics, is important. You (15)---- your microbiome to lead a healthy life.""",
            questionText = "11.",
            optionA = "live",
            optionB = "living",
            optionC = "lived",
            optionD = "to live",
            optionE = "are living",
            correctOption = "B",
            explanation = "living: yaşayan (participle kısaltması - which live -> living). 'microorganisms... living inside and on our bodies' doğru gramer yapısıdır.",
            illustrationEmoji = "🦠"
        ),
        Grade8TestQuestion(
            id = "th3_t8_q12",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The human microbiome is made up of trillions of microorganisms, like bacteria, viruses, and fungi, (11)---- inside and on our bodies. Most of these microbes live in the gut and are essential (12)---- our health. They help with digestion, produce vitamins, and support the immune system. Many things (13)---- the balance of the microbiome, such as diet, stress, sleep, and antibiotic use. An unhealthy microbiome can lead to issues like digestive problems, skin conditions, and even mood disorders. (14)---- maintaining a healthy microbiome through a balanced diet, including prebiotics and probiotics, is important. You (15)---- your microbiome to lead a healthy life.""",
            questionText = "12.",
            optionA = "against",
            optionB = "from",
            optionC = "for",
            optionD = "with",
            optionE = "towards",
            correctOption = "C",
            explanation = "for: için. 'essential for our health' (sağlığımız için esastır/zorunludur) doğru edattır.",
            illustrationEmoji = "❤️"
        ),
        Grade8TestQuestion(
            id = "th3_t8_q13",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The human microbiome is made up of trillions of microorganisms, like bacteria, viruses, and fungi, (11)---- inside and on our bodies. Most of these microbes live in the gut and are essential (12)---- our health. They help with digestion, produce vitamins, and support the immune system. Many things (13)---- the balance of the microbiome, such as diet, stress, sleep, and antibiotic use. An unhealthy microbiome can lead to issues like digestive problems, skin conditions, and even mood disorders. (14)---- maintaining a healthy microbiome through a balanced diet, including prebiotics and probiotics, is important. You (15)---- your microbiome to lead a healthy life.""",
            questionText = "13.",
            optionA = "affect",
            optionB = "affected",
            optionC = "are affecting",
            optionD = "will affect",
            optionE = "had affected",
            correctOption = "A",
            explanation = "affect: etkiler. Genel bir bilimsel gerçeği anlatan geniş zaman (Present Simple) cümlesi: Pek çok şey mikrobiyom dengesini etkiler (affect).",
            illustrationEmoji = "🧬"
        ),
        Grade8TestQuestion(
            id = "th3_t8_q14",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The human microbiome is made up of trillions of microorganisms, like bacteria, viruses, and fungi, (11)---- inside and on our bodies. Most of these microbes live in the gut and are essential (12)---- our health. They help with digestion, produce vitamins, and support the immune system. Many things (13)---- the balance of the microbiome, such as diet, stress, sleep, and antibiotic use. An unhealthy microbiome can lead to issues like digestive problems, skin conditions, and even mood disorders. (14)---- maintaining a healthy microbiome through a balanced diet, including prebiotics and probiotics, is important. You (15)---- your microbiome to lead a healthy life.""",
            questionText = "14.",
            optionA = "However",
            optionB = "Instead",
            optionC = "Therefore",
            optionD = "Otherwise",
            optionE = "In contrast",
            correctOption = "C",
            explanation = "Therefore: Bu nedenle / dolayısıyla. Sağlıksız mikrobiyom sorunlara yol açabilir; bu nedenle (Therefore) sağlıklı bir mikrobiyomu sürdürmek önemlidir.",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "th3_t8_q15",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The human microbiome is made up of trillions of microorganisms, like bacteria, viruses, and fungi, (11)---- inside and on our bodies. Most of these microbes live in the gut and are essential (12)---- our health. They help with digestion, produce vitamins, and support the immune system. Many things (13)---- the balance of the microbiome, such as diet, stress, sleep, and antibiotic use. An unhealthy microbiome can lead to issues like digestive problems, skin conditions, and even mood disorders. (14)---- maintaining a healthy microbiome through a balanced diet, including prebiotics and probiotics, is important. You (15)---- your microbiome to lead a healthy life.""",
            questionText = "15.",
            optionA = "would look after",
            optionB = "might look after",
            optionC = "used to look after",
            optionD = "should look after",
            optionE = "could look after",
            correctOption = "D",
            explanation = "should look after: iyi bakmalısınız / korumalısınız. Tavsiye ve gereklilik bildiren modal 'should' doğru ifadedir.",
            illustrationEmoji = "🥣"
        ),

        // Q16-20 Passage: Food Addiction
        Grade8TestQuestion(
            id = "th3_t8_q16",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Food addiction is a condition where a person feels an uncontrollable urge to eat certain foods, usually those high in sugar, fat, or salt. (16)---- people eat to satisfy hunger, those with food addiction often eat to cope with emotional distress, like stress, sadness, or boredom. This can lead to overeating and feelings of guilt. (17)----, it can be harmful to physical health, leading to obesity, diabetes, and other issues. People with food addiction (18)---- from therapy, support groups, or working with a healthcare professional to develop healthier eating habits. In addition, they (19)---- aware of their triggers (20)---- manage their relationship with food.""",
            questionText = "16.",
            optionA = "While",
            optionB = "After",
            optionC = "Before",
            optionD = "Until",
            optionE = "Because",
            correctOption = "A",
            explanation = "While: -iken / oysa ki (zıtlık bağlacı). Çoğu insan açlığı gidermek için yerken (While), yemek bağımlılığı olanlar duygusal sıkıntılarla başa çıkmak için yerler.",
            illustrationEmoji = "🍔"
        ),
        Grade8TestQuestion(
            id = "th3_t8_q17",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Food addiction is a condition where a person feels an uncontrollable urge to eat certain foods, usually those high in sugar, fat, or salt. (16)---- people eat to satisfy hunger, those with food addiction often eat to cope with emotional distress, like stress, sadness, or boredom. This can lead to overeating and feelings of guilt. (17)----, it can be harmful to physical health, leading to obesity, diabetes, and other issues. People with food addiction (18)---- from therapy, support groups, or working with a healthcare professional to develop healthier eating habits. In addition, they (19)---- aware of their triggers (20)---- manage their relationship with food.""",
            questionText = "17.",
            optionA = "However",
            optionB = "Over time",
            optionC = "Otherwise",
            optionD = "In contrast",
            optionE = "Instead",
            correctOption = "B",
            explanation = "Over time: Zamanla. Aşırı yeme suçluluğa yol açar; zamanla (Over time) obezite ve diyabet gibi fiziksel sağlık sorunlarına da neden olabilir.",
            illustrationEmoji = "⏳"
        ),
        Grade8TestQuestion(
            id = "th3_t8_q18",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Food addiction is a condition where a person feels an uncontrollable urge to eat certain foods, usually those high in sugar, fat, or salt. (16)---- people eat to satisfy hunger, those with food addiction often eat to cope with emotional distress, like stress, sadness, or boredom. This can lead to overeating and feelings of guilt. (17)----, it can be harmful to physical health, leading to obesity, diabetes, and other issues. People with food addiction (18)---- from therapy, support groups, or working with a healthcare professional to develop healthier eating habits. In addition, they (19)---- aware of their triggers (20)---- manage their relationship with food.""",
            questionText = "18.",
            optionA = "have to benefit",
            optionB = "must benefit",
            optionC = "used to benefit",
            optionD = "had better benefit",
            optionE = "can benefit",
            correctOption = "E",
            explanation = "can benefit: fayda görebilirler / yararlanabilirler. Yemek bağımlılığı olan kişiler terapi veya destek gruplarından faydalanabilirler (can benefit).",
            illustrationEmoji = "👥"
        ),
        Grade8TestQuestion(
            id = "th3_t8_q19",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Food addiction is a condition where a person feels an uncontrollable urge to eat certain foods, usually those high in sugar, fat, or salt. (16)---- people eat to satisfy hunger, those with food addiction often eat to cope with emotional distress, like stress, sadness, or boredom. This can lead to overeating and feelings of guilt. (17)----, it can be harmful to physical health, leading to obesity, diabetes, and other issues. People with food addiction (18)---- from therapy, support groups, or working with a healthcare professional to develop healthier eating habits. In addition, they (19)---- aware of their triggers (20)---- manage their relationship with food.""",
            questionText = "19.",
            optionA = "might be",
            optionB = "could be",
            optionC = "need to be",
            optionD = "would be",
            optionE = "used to be",
            correctOption = "C",
            explanation = "need to be: olmaları gerekir (ihtiyaç bildirir). Ayrıca tetikleyicilerinin farkında olmaları gerekir (they need to be aware of).",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "th3_t8_q20",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Food addiction is a condition where a person feels an uncontrollable urge to eat certain foods, usually those high in sugar, fat, or salt. (16)---- people eat to satisfy hunger, those with food addiction often eat to cope with emotional distress, like stress, sadness, or boredom. This can lead to overeating and feelings of guilt. (17)----, it can be harmful to physical health, leading to obesity, diabetes, and other issues. People with food addiction (18)---- from therapy, support groups, or working with a healthcare professional to develop healthier eating habits. In addition, they (19)---- aware of their triggers (20)---- manage their relationship with food.""",
            questionText = "20.",
            optionA = "so as to",
            optionB = "in spite of",
            optionC = "because of",
            optionD = "except for",
            optionE = "as well as",
            correctOption = "A",
            explanation = "so as to: -mek amacıyla / için (in order to). Yemekle ilişkilerini yönetebilmek amacıyla (so as to manage) tetikleyicilerinin farkında olmaları gerekir.",
            illustrationEmoji = "🎯"
        )
    )

    // ==========================================
    // TEST 9 (Questions 21 - 30)
    // Reading Comprehension:
    // Q21-24: Reading Passage (Mind-Body Connection)
    // Q25-27: Reading Passage (Herbal Teas)
    // Q28-30: Reading Passage (Acupuncture)
    // ==========================================
    val test9Questions = listOf(
        // Q21-24 Passage: The Mind-Body Connection
        Grade8TestQuestion(
            id = "th3_t9_q21",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """21. - 24. soruları aşağıdaki parçaya göre cevaplayınız.

The mind-body connection is a powerful concept that highlights the strong relationship between mental and physical health. It suggests that our thoughts, emotions, and attitudes can directly affect our bodies. For example, when a person experiences stress or anxiety, their body may react with physical symptoms, like headaches, muscle tension, or an upset stomach. Over time, chronic stress can even weaken the immune system and increase the risk of serious health problems like heart disease. On the other hand, positive emotions, like happiness, optimism, and gratitude, can promote physical healing and boost the immune system. Practices like mindfulness, meditation, and yoga can help people become more aware of the mind-body connection and develop healthy coping mechanisms to manage stress. By prioritising both mental and physical health, individuals can improve their overall well-being and live happier, healthier lives.""",
            questionText = "21. According to the passage, the mind-body connection ----.",
            optionA = "causes the symptoms of physical illnesses to be understood fully",
            optionB = "focuses mainly on mental illnesses while ignoring physical health",
            optionC = "shows that physical symptoms can affect only physical health",
            optionD = "suggests mental and physical health are closely related and affect each other",
            optionE = "proves that mental health has no effect on physical well-being",
            correctOption = "D",
            explanation = "Parçaya göre zihin-beden bağlantısı, zihinsel ve fiziksel sağlığın yakından ilişkili olduğunu ve birbirini etkilediğini öne sürer (suggests mental and physical health are closely related and affect each other).",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "th3_t9_q22",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """21. - 24. soruları aşağıdaki parçaya göre cevaplayınız.

The mind-body connection is a powerful concept that highlights the strong relationship between mental and physical health. It suggests that our thoughts, emotions, and attitudes can directly affect our bodies. For example, when a person experiences stress or anxiety, their body may react with physical symptoms, like headaches, muscle tension, or an upset stomach. Over time, chronic stress can even weaken the immune system and increase the risk of serious health problems like heart disease. On the other hand, positive emotions, like happiness, optimism, and gratitude, can promote physical healing and boost the immune system. Practices like mindfulness, meditation, and yoga can help people become more aware of the mind-body connection and develop healthy coping mechanisms to manage stress. By prioritising both mental and physical health, individuals can improve their overall well-being and live happier, healthier lives.""",
            questionText = "22. Which of the following is true according to the passage?",
            optionA = "Practices like yoga can help manage stress and strengthen the mind-body connection.",
            optionB = "Stress and anxiety only affect mental health, not physical symptoms.",
            optionC = "Positive emotions do not affect physical health and recovery.",
            optionD = "Physical symptoms never result from stress or anxiety.",
            optionE = "Prioritising physical health is enough for well-being without considering mental health.",
            correctOption = "A",
            explanation = "Parçada açıkça yoga, meditasyon ve farkındalık gibi uygulamaların stresi yönetmeye ve zihin-beden bağını güçlendirmeye yardımcı olduğu belirtilmektedir (A seçeneği).",
            illustrationEmoji = "🌿"
        ),
        Grade8TestQuestion(
            id = "th3_t9_q23",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """21. - 24. soruları aşağıdaki parçaya göre cevaplayınız.

The mind-body connection is a powerful concept that highlights the strong relationship between mental and physical health. It suggests that our thoughts, emotions, and attitudes can directly affect our bodies. For example, when a person experiences stress or anxiety, their body may react with physical symptoms, like headaches, muscle tension, or an upset stomach. Over time, chronic stress can even weaken the immune system and increase the risk of serious health problems like heart disease. On the other hand, positive emotions, like happiness, optimism, and gratitude, can promote physical healing and boost the immune system. Practices like mindfulness, meditation, and yoga can help people become more aware of the mind-body connection and develop healthy coping mechanisms to manage stress. By prioritising both mental and physical health, individuals can improve their overall well-being and live happier, healthier lives.""",
            questionText = "23. According to the passage, chronic stress ----.",
            optionA = "causes only short-term headaches and muscle tension",
            optionB = "weakens the immune system and increases serious health risks",
            optionC = "improves overall well-being by reducing anxiety",
            optionD = "has no negative impact on the body in the long run",
            optionE = "strengthens physical health over time",
            correctOption = "B",
            explanation = "Parçaya göre kronik stres bağışıklık sistemini zayıflatabilir ve kalp hastalığı gibi ciddi sağlık risklerini artırabilir (weakens the immune system and increases serious health risks).",
            illustrationEmoji = "⚠️"
        ),
        Grade8TestQuestion(
            id = "th3_t9_q24",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """21. - 24. soruları aşağıdaki parçaya göre cevaplayınız.

The mind-body connection is a powerful concept that highlights the strong relationship between mental and physical health. It suggests that our thoughts, emotions, and attitudes can directly affect our bodies. For example, when a person experiences stress or anxiety, their body may react with physical symptoms, like headaches, muscle tension, or an upset stomach. Over time, chronic stress can even weaken the immune system and increase the risk of serious health problems like heart disease. On the other hand, positive emotions, like happiness, optimism, and gratitude, can promote physical healing and boost the immune system. Practices like mindfulness, meditation, and yoga can help people become more aware of the mind-body connection and develop healthy coping mechanisms to manage stress. By prioritising both mental and physical health, individuals can improve their overall well-being and live happier, healthier lives.""",
            questionText = "24. What is the passage mainly about?",
            optionA = "The benefits of mindfulness, meditation, and yoga for mental health",
            optionB = "How chronic stress harms the immune system and leads to heart disease",
            optionC = "The effect of positive emotions like optimism on physical recovery",
            optionD = "The different physical symptoms caused by stress and anxiety",
            optionE = "The powerful connection between mental and physical health and well-being",
            correctOption = "E",
            explanation = "Parçanın ana fikri, zihinsel ve fiziksel sağlık arasındaki güçlü bağlantı ve bunun genel iyi oluş üzerindeki etkisidir (The powerful connection between mental and physical health and well-being).",
            illustrationEmoji = "📖"
        ),

        // Q25-27 Passage: Herbal Teas
        Grade8TestQuestion(
            id = "th3_t9_q25",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """25. - 27. soruları aşağıdaki parçaya göre cevaplayınız.

Herbal teas are popular for their soothing properties and potential health benefits. Unlike traditional teas, they are made from dried herbs, flowers, fruits, or spices and are naturally caffeine-free. Many people drink herbal teas to relax, improve sleep, or ease digestive issues. Chamomile tea is well-known for its calming effects and ability to promote restful sleep. Peppermint tea can help soothe an upset stomach and relieve bloating. Ginger tea is famous for reducing nausea and inflammation. Herbal teas are not only delicious and comforting, but they also offer a simple way to support overall wellness. However, it is important to remember that they can interact with certain medications, so it is best to consult with a doctor before consuming them regularly.""",
            questionText = "25. Which of the following is true about herbal teas according to the passage?",
            optionA = "They have high caffeine levels, so they are not as relaxing as traditional teas.",
            optionB = "They are only consumed to relieve severe headaches.",
            optionC = "They may affect medications, so talking to a doctor is recommended.",
            optionD = "They are made using the same ingredients as traditional teas.",
            optionE = "They are not safe for people with digestive problems.",
            correctOption = "C",
            explanation = "Parçanın son cümlesinde belirtildiği üzere, bitki çayları bazı ilaçlarla etkileşime girebileceğinden doktora danışılması önerilir (They may affect medications, so talking to a doctor is recommended).",
            illustrationEmoji = "🍵"
        ),
        Grade8TestQuestion(
            id = "th3_t9_q26",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """25. - 27. soruları aşağıdaki parçaya göre cevaplayınız.

Herbal teas are popular for their soothing properties and potential health benefits. Unlike traditional teas, they are made from dried herbs, flowers, fruits, or spices and are naturally caffeine-free. Many people drink herbal teas to relax, improve sleep, or ease digestive issues. Chamomile tea is well-known for its calming effects and ability to promote restful sleep. Peppermint tea can help soothe an upset stomach and relieve bloating. Ginger tea is famous for reducing nausea and inflammation. Herbal teas are not only delicious and comforting, but they also offer a simple way to support overall wellness. However, it is important to remember that they can interact with certain medications, so it is best to consult with a doctor before consuming them regularly.""",
            questionText = "26. What is the benefit of chamomile tea according to the passage?",
            optionA = "Helping to relieve nausea and inflammation",
            optionB = "Easing bloating and soothing stomach pain",
            optionC = "Calming the mind and promoting restful sleep",
            optionD = "Providing an energy boost due to caffeine",
            optionE = "Supporting the immune system against viruses",
            correctOption = "C",
            explanation = "Parçada: 'Chamomile tea is well-known for its calming effects and ability to promote restful sleep' denmektedir (Zihni sakinleştirir ve kaliteli uykuyu destekler).",
            illustrationEmoji = "🌼"
        ),
        Grade8TestQuestion(
            id = "th3_t9_q27",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """25. - 27. soruları aşağıdaki parçaya göre cevaplayınız.

Herbal teas are popular for their soothing properties and potential health benefits. Unlike traditional teas, they are made from dried herbs, flowers, fruits, or spices and are naturally caffeine-free. Many people drink herbal teas to relax, improve sleep, or ease digestive issues. Chamomile tea is well-known for its calming effects and ability to promote restful sleep. Peppermint tea can help soothe an upset stomach and relieve bloating. Ginger tea is famous for reducing nausea and inflammation. Herbal teas are not only delicious and comforting, but they also offer a simple way to support overall wellness. However, it is important to remember that they can interact with certain medications, so it is best to consult with a doctor before consuming them regularly.""",
            questionText = "27. According to the passage, peppermint tea ----.",
            optionA = "is effective in improving memory",
            optionB = "has a calming effect that supports sleep",
            optionC = "can ease stomach discomfort and bloating",
            optionD = "should be avoided by people taking medications",
            optionE = "is high in caffeine and boosts energy",
            correctOption = "C",
            explanation = "Parçada: 'Peppermint tea can help soothe an upset stomach and relieve bloating' (Mide rahatsızlığını yatıştırabilir ve şişkinliği azaltabilir).",
            illustrationEmoji = "🌱"
        ),

        // Q28-30 Passage: Acupuncture
        Grade8TestQuestion(
            id = "th3_t9_q28",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """28. - 30. soruları aşağıdaki parçaya göre cevaplayınız.

Acupuncture is a traditional Chinese medical practice that has been used for thousands of years to treat a variety of physical and mental health conditions. It involves inserting thin, sterile needles into specific points on the body, known as acupoints. These points are believed to be connected to energy pathways, called meridians, that flow throughout the body. According to traditional Chinese medicine, when these energy pathways are blocked or out of balance, it can cause pain, illness, or other health problems. Acupuncture is used to stimulate these points, which is believed to help restore balance and promote the body’s natural healing process. Modern research suggests that acupuncture may stimulate the nervous system, release natural painkillers, and improve blood circulation. Acupuncture is commonly used to treat chronic pain, headaches, stress, and anxiety. It is generally considered safe when performed by a qualified and experienced practitioner.""",
            questionText = "28. Which of the following is true according to the passage?",
            optionA = "Acupuncture is a modern medical practice that originated in Europe.",
            optionB = "Acupuncture is performed by inserting thin needles into specific acupoints on the body.",
            optionC = "Acupoints are not connected to energy pathways in the body.",
            optionD = "Acupuncture is dangerous even when done by a qualified practitioner.",
            optionE = "Acupuncture is only effective for treating mental health problems.",
            correctOption = "B",
            explanation = "Parçada belirtildiği gibi akupunktur, vücuttaki belirli akupunktur noktalarına (akupoints) ince iğneler batırılarak uygulanır (B seçeneği).",
            illustrationEmoji = "🪡"
        ),
        Grade8TestQuestion(
            id = "th3_t9_q29",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """28. - 30. soruları aşağıdaki parçaya göre cevaplayınız.

Acupuncture is a traditional Chinese medical practice that has been used for thousands of years to treat a variety of physical and mental health conditions. It involves inserting thin, sterile needles into specific points on the body, known as acupoints. These points are believed to be connected to energy pathways, called meridians, that flow throughout the body. According to traditional Chinese medicine, when these energy pathways are blocked or out of balance, it can cause pain, illness, or other health problems. Acupuncture is used to stimulate these points, which is believed to help restore balance and promote the body’s natural healing process. Modern research suggests that acupuncture may stimulate the nervous system, release natural painkillers, and improve blood circulation. Acupuncture is commonly used to treat chronic pain, headaches, stress, and anxiety. It is generally considered safe when performed by a qualified and experienced practitioner.""",
            questionText = "29. What does modern research suggest about acupuncture?",
            optionA = "It has no proven health benefits.",
            optionB = "It only helps with physical conditions, not mental ones.",
            optionC = "It works solely by placing needles into random areas of the body.",
            optionD = "It can stimulate the nervous system, release natural painkillers, and improve circulation.",
            optionE = "It poses a major health risk to the body's natural balance.",
            correctOption = "D",
            explanation = "Modern araştırmalara göre akupunktur sinir sistemini uyarabilir, doğal ağrı kesicileri serbest bırakabilir ve kan dolaşımını artırabilir (D seçeneği).",
            illustrationEmoji = "🔬"
        ),
        Grade8TestQuestion(
            id = "th3_t9_q30",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """28. - 30. soruları aşağıdaki parçaya göre cevaplayınız.

Acupuncture is a traditional Chinese medical practice that has been used for thousands of years to treat a variety of physical and mental health conditions. It involves inserting thin, sterile needles into specific points on the body, known as acupoints. These points are believed to be connected to energy pathways, called meridians, that flow throughout the body. According to traditional Chinese medicine, when these energy pathways are blocked or out of balance, it can cause pain, illness, or other health problems. Acupuncture is used to stimulate these points, which is believed to help restore balance and promote the body’s natural healing process. Modern research suggests that acupuncture may stimulate the nervous system, release natural painkillers, and improve blood circulation. Acupuncture is commonly used to treat chronic pain, headaches, stress, and anxiety. It is generally considered safe when performed by a qualified and experienced practitioner.""",
            questionText = "30. According to traditional Chinese medicine, acupuncture helps by ----.",
            optionA = "restoring balance and promoting the natural healing process",
            optionB = "causing pain and illness through blocked pathways",
            optionC = "blocking energy pathways with the placement of needles",
            optionD = "increasing overall well-being by putting needles into random points",
            optionE = "decreasing pain by following the energy channels with fingers",
            correctOption = "A",
            explanation = "Geleneksel Çin tıbbına göre akupunktur, dengeyi yeniden sağlayarak ve vücudun doğal iyileşme sürecini destekleyerek yardımcı olur (restoring balance and promoting the natural healing process).",
            illustrationEmoji = "☯️"
        )
    )
}
