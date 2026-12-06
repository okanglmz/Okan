package com.example.data.repository

import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * Extra Tests for Theme 4: History and Civilisation (Tarih ve Medeniyet)
 * Batch 1: Test 3, Test 4, Test 5 (Questions 1 - 30)
 */
object Theme4ExtraTestsPart1 {

    // ==========================================
    // TEST 3 (Questions 1 - 10)
    // Cloze Test: Ancient Egypt & Trojan War
    // ==========================================
    val test3Questions = listOf(
        // Q1 - Ancient Egypt (Cloze 1)
        Grade8TestQuestion(
            id = "th4_t3_q1",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

With its rich history and achievements, ancient Egypt is an amazing civilisation that captivates the world. Archaeological (1)---- in Egypt uncover incredible treasures and provide vital understanding of ancient Egyptian life. Secrets that were once confidential are now disclosed (2)---- the diligent work of archaeologists. Therefore, the digging process at the sites (3)---- patience, skill, and a deep respect for the protection of the past. (4)---- a person in the team hurries during this process, significant information and artefacts may be lost forever. (5)---- wants that because unearthed artefacts shed light on Egyptian beliefs and traditions.""",
            questionText = "1.",
            optionA = "afflictions",
            optionB = "excavations",
            optionC = "negotiations",
            optionD = "settlements",
            optionE = "surroundings",
            correctOption = "B",
            explanation = "excavations: kazılar. 'Archaeological excavations in Egypt uncover incredible treasures...' (Mısır'daki arkeolojik kazılar inanılmaz hazineleri gün yüzüne çıkarır).",
            illustrationEmoji = "🏺"
        ),
        // Q2 - Ancient Egypt (Cloze 2)
        Grade8TestQuestion(
            id = "th4_t3_q2",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

With its rich history and achievements, ancient Egypt is an amazing civilisation that captivates the world. Archaeological (1)---- in Egypt uncover incredible treasures and provide vital understanding of ancient Egyptian life. Secrets that were once confidential are now disclosed (2)---- the diligent work of archaeologists. Therefore, the digging process at the sites (3)---- patience, skill, and a deep respect for the protection of the past. (4)---- a person in the team hurries during this process, significant information and artefacts may be lost forever. (5)---- wants that because unearthed artefacts shed light on Egyptian beliefs and traditions.""",
            questionText = "2.",
            optionA = "towards",
            optionB = "before",
            optionC = "beyond",
            optionD = "among",
            optionE = "through",
            correctOption = "E",
            explanation = "through: vasıtasıyla / sayesinde. '...are now disclosed through the diligent work of archaeologists.' (arkeologların titiz çalışmaları sayesinde/aracılığıyla açığa çıkarılmaktadır).",
            illustrationEmoji = "🔍"
        ),
        // Q3 - Ancient Egypt (Cloze 3)
        Grade8TestQuestion(
            id = "th4_t3_q3",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

With its rich history and achievements, ancient Egypt is an amazing civilisation that captivates the world. Archaeological (1)---- in Egypt uncover incredible treasures and provide vital understanding of ancient Egyptian life. Secrets that were once confidential are now disclosed (2)---- the diligent work of archaeologists. Therefore, the digging process at the sites (3)---- patience, skill, and a deep respect for the protection of the past. (4)---- a person in the team hurries during this process, significant information and artefacts may be lost forever. (5)---- wants that because unearthed artefacts shed light on Egyptian beliefs and traditions.""",
            questionText = "3.",
            optionA = "has required",
            optionB = "will require",
            optionC = "required",
            optionD = "requires",
            optionE = "had required",
            correctOption = "D",
            explanation = "requires: gerektirir (genel geçer kural/gerçek, Simple Present). 'Therefore, the digging process at the sites requires patience, skill...' (Dolayısıyla sahalardaki kazı süreci sabır, beceri gerektirir).",
            illustrationEmoji = "⏳"
        ),
        // Q4 - Ancient Egypt (Cloze 4)
        Grade8TestQuestion(
            id = "th4_t3_q4",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

With its rich history and achievements, ancient Egypt is an amazing civilisation that captivates the world. Archaeological (1)---- in Egypt uncover incredible treasures and provide vital understanding of ancient Egyptian life. Secrets that were once confidential are now disclosed (2)---- the diligent work of archaeologists. Therefore, the digging process at the sites (3)---- patience, skill, and a deep respect for the protection of the past. (4)---- a person in the team hurries during this process, significant information and artefacts may be lost forever. (5)---- wants that because unearthed artefacts shed light on Egyptian beliefs and traditions.""",
            questionText = "4.",
            optionA = "Since",
            optionB = "Unless",
            optionC = "If",
            optionD = "Until",
            optionE = "As",
            correctOption = "C",
            explanation = "If: Eğer. Type 1 koşul cümlesi: 'If a person in the team hurries during this process, significant information and artefacts may be lost forever.' (Eğer ekipteki biri bu süreçte acele ederse, önemli bilgiler ve eserler sonsuza dek kaybolabilir).",
            illustrationEmoji = "⚠️"
        ),
        // Q5 - Ancient Egypt (Cloze 5)
        Grade8TestQuestion(
            id = "th4_t3_q5",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

With its rich history and achievements, ancient Egypt is an amazing civilisation that captivates the world. Archaeological (1)---- in Egypt uncover incredible treasures and provide vital understanding of ancient Egyptian life. Secrets that were once confidential are now disclosed (2)---- the diligent work of archaeologists. Therefore, the digging process at the sites (3)---- patience, skill, and a deep respect for the protection of the past. (4)---- a person in the team hurries during this process, significant information and artefacts may be lost forever. (5)---- wants that because unearthed artefacts shed light on Egyptian beliefs and traditions.""",
            questionText = "5.",
            optionA = "No one",
            optionB = "Anywhere",
            optionC = "Someone",
            optionD = "Everything",
            optionE = "Anything",
            correctOption = "A",
            explanation = "No one: Hiç kimse. 'No one wants that because unearthed artefacts shed light on Egyptian beliefs and traditions.' (Hiç kimse bunu istemez çünkü gün yüzüne çıkarılan eserler Mısır inançlarına ışık tutar).",
            illustrationEmoji = "🚫"
        ),
        // Q6 - Trojan War (Cloze 6)
        Grade8TestQuestion(
            id = "th4_t3_q6",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The fascinating story of the Trojan War has been a source of inspiration for many artists. Even the Iliad and the Odyssey, two significant works of ancient Greek literature, (6)---- about events during the war around the late 8th century BCE. The war between the early Greeks and the people of Troy (7)---- 3,000 years ago. (8)---- the historical evidence of it has been doubtful, it certainly took place in the city of Troy, which is now located in Çanakkale, Türkiye. (9)---- the city’s strategic position along crucial trade routes and its wealth, the Greeks most probably decided to take over it. After a decade-long struggle, the Greeks’ strategy of using the Trojan Horse to go (10)---- Troy helped them eventually win the war.""",
            questionText = "6.",
            optionA = "are written",
            optionB = "were written",
            optionC = "have been written",
            optionD = "will be written",
            optionE = "had been written",
            correctOption = "B",
            explanation = "were written: yazıldı (Simple Past Passive, geçmişte belirli bir zaman: 'around the late 8th century BCE').",
            illustrationEmoji = "📜"
        ),
        // Q7 - Trojan War (Cloze 7)
        Grade8TestQuestion(
            id = "th4_t3_q7",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The fascinating story of the Trojan War has been a source of inspiration for many artists. Even the Iliad and the Odyssey, two significant works of ancient Greek literature, (6)---- about events during the war around the late 8th century BCE. The war between the early Greeks and the people of Troy (7)---- 3,000 years ago. (8)---- the historical evidence of it has been doubtful, it certainly took place in the city of Troy, which is now located in Çanakkale, Türkiye. (9)---- the city’s strategic position along crucial trade routes and its wealth, the Greeks most probably decided to take over it. After a decade-long struggle, the Greeks’ strategy of using the Trojan Horse to go (10)---- Troy helped them eventually win the war.""",
            questionText = "7.",
            optionA = "drew on",
            optionB = "ended up",
            optionC = "went away",
            optionD = "broke out",
            optionE = "pulled down",
            correctOption = "D",
            explanation = "broke out: patlak verdi (savaş/isyan vb. için kullanılır). 'The war ... broke out 3,000 years ago.' (Savaş 3000 yıl önce patlak verdi).",
            illustrationEmoji = "⚔️"
        ),
        // Q8 - Trojan War (Cloze 8)
        Grade8TestQuestion(
            id = "th4_t3_q8",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The fascinating story of the Trojan War has been a source of inspiration for many artists. Even the Iliad and the Odyssey, two significant works of ancient Greek literature, (6)---- about events during the war around the late 8th century BCE. The war between the early Greeks and the people of Troy (7)---- 3,000 years ago. (8)---- the historical evidence of it has been doubtful, it certainly took place in the city of Troy, which is now located in Çanakkale, Türkiye. (9)---- the city’s strategic position along crucial trade routes and its wealth, the Greeks most probably decided to take over it. After a decade-long struggle, the Greeks’ strategy of using the Trojan Horse to go (10)---- Troy helped them eventually win the war.""",
            questionText = "8.",
            optionA = "As",
            optionB = "Before",
            optionC = "Though",
            optionD = "When",
            optionE = "After",
            correctOption = "C",
            explanation = "Though: -e rağmen (zıtlık bağlacı). 'Though the historical evidence of it has been doubtful, it certainly took place in the city of Troy...' (Tarihsel kanıtları şüpheli olsa da, kesinlikle Truva şehrinde gerçekleşti).",
            illustrationEmoji = "🏛️"
        ),
        // Q9 - Trojan War (Cloze 9)
        Grade8TestQuestion(
            id = "th4_t3_q9",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The fascinating story of the Trojan War has been a source of inspiration for many artists. Even the Iliad and the Odyssey, two significant works of ancient Greek literature, (6)---- about events during the war around the late 8th century BCE. The war between the early Greeks and the people of Troy (7)---- 3,000 years ago. (8)---- the historical evidence of it has been doubtful, it certainly took place in the city of Troy, which is now located in Çanakkale, Türkiye. (9)---- the city’s strategic position along crucial trade routes and its wealth, the Greeks most probably decided to take over it. After a decade-long struggle, the Greeks’ strategy of using the Trojan Horse to go (10)---- Troy helped them eventually win the war.""",
            questionText = "9.",
            optionA = "Because of",
            optionB = "Despite",
            optionC = "As well as",
            optionD = "With the aim of",
            optionE = "Unlike",
            correctOption = "A",
            explanation = "Because of: -den dolayı, yüzünden (+ isim tamlaması). 'Because of the city’s strategic position ... and its wealth, the Greeks most probably decided to take over it.' (Şehrin stratejik konumu ve zenginliği nedeniyle...).",
            illustrationEmoji = "📍"
        ),
        // Q10 - Trojan War (Cloze 10)
        Grade8TestQuestion(
            id = "th4_t3_q10",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The fascinating story of the Trojan War has been a source of inspiration for many artists. Even the Iliad and the Odyssey, two significant works of ancient Greek literature, (6)---- about events during the war around the late 8th century BCE. The war between the early Greeks and the people of Troy (7)---- 3,000 years ago. (8)---- the historical evidence of it has been doubtful, it certainly took place in the city of Troy, which is now located in Çanakkale, Türkiye. (9)---- the city’s strategic position along crucial trade routes and its wealth, the Greeks most probably decided to take over it. After a decade-long struggle, the Greeks’ strategy of using the Trojan Horse to go (10)---- Troy helped them eventually win the war.""",
            questionText = "10.",
            optionA = "with",
            optionB = "off",
            optionC = "against",
            optionD = "of",
            optionE = "into",
            correctOption = "E",
            explanation = "into: içine (yönelme edatı). '...the Greeks’ strategy of using the Trojan Horse to go into Troy...' (Truva Atı'nı Truva'nın içine girmek için kullanma stratejisi).",
            illustrationEmoji = "🐴"
        )
    )

    // ==========================================
    // TEST 4 (Questions 11 - 20)
    // Cloze Test: Code of Hammurabi & The Wheel
    // ==========================================
    val test4Questions = listOf(
        // Q11 - Hammurabi (Cloze 11)
        Grade8TestQuestion(
            id = "th4_t4_q11",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The Code of Hammurabi is a legal code from around 1754 BCE. There are (11)---- sets of laws in human history as old as Hammurabi’s Code. It was established by King Hammurabi of Babylon to govern his people, and there were (12)---- 282 laws that were written on a stone pillar for all to see. The code covered different aspects of daily life, (13)---- family matters, trade, and crime. The principle ‘an eye for an eye’ is famously associated with this legal system, which suggests punishments (14)---- the severity of the crime. Hammurabi’s Code aimed to create a sense of order and fairness (15)---- people and shaped legal systems around the world for future civilisations.""",
            questionText = "11.",
            optionA = "lots of",
            optionB = "any",
            optionC = "many",
            optionD = "few",
            optionE = "all",
            correctOption = "D",
            explanation = "few: pek az / neredeyse hiç yok. 'There are few sets of laws in human history as old as Hammurabi’s Code.' (İnsanlık tarihinde Hammurabi Kanunları kadar eski pek az kanun seti vardır).",
            illustrationEmoji = "⚖️"
        ),
        // Q12 - Hammurabi (Cloze 12)
        Grade8TestQuestion(
            id = "th4_t4_q12",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The Code of Hammurabi is a legal code from around 1754 BCE. There are (11)---- sets of laws in human history as old as Hammurabi’s Code. It was established by King Hammurabi of Babylon to govern his people, and there were (12)---- 282 laws that were written on a stone pillar for all to see. The code covered different aspects of daily life, (13)---- family matters, trade, and crime. The principle ‘an eye for an eye’ is famously associated with this legal system, which suggests punishments (14)---- the severity of the crime. Hammurabi’s Code aimed to create a sense of order and fairness (15)---- people and shaped legal systems around the world for future civilisations.""",
            questionText = "12.",
            optionA = "exactly",
            optionB = "obsoletely",
            optionC = "roughly",
            optionD = "primitively",
            optionE = "devastatingly",
            correctOption = "A",
            explanation = "exactly: tam olarak. '...there were exactly 282 laws that were written on a stone pillar...' (taş bir sütun üzerine yazılmış tam 282 yasa vardı).",
            illustrationEmoji = "🏛️"
        ),
        // Q13 - Hammurabi (Cloze 13)
        Grade8TestQuestion(
            id = "th4_t4_q13",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The Code of Hammurabi is a legal code from around 1754 BCE. There are (11)---- sets of laws in human history as old as Hammurabi’s Code. It was established by King Hammurabi of Babylon to govern his people, and there were (12)---- 282 laws that were written on a stone pillar for all to see. The code covered different aspects of daily life, (13)---- family matters, trade, and crime. The principle ‘an eye for an eye’ is famously associated with this legal system, which suggests punishments (14)---- the severity of the crime. Hammurabi’s Code aimed to create a sense of order and fairness (15)---- people and shaped legal systems around the world for future civilisations.""",
            questionText = "13.",
            optionA = "in the hope of",
            optionB = "such as",
            optionC = "with the help of",
            optionD = "due to",
            optionE = "in spite of",
            correctOption = "B",
            explanation = "such as: örneğin, gibi (örnekleme yapar). '...different aspects of daily life, such as family matters, trade, and crime.' (aile meseleleri, ticaret ve suç gibi günlük yaşamın farklı yönleri).",
            illustrationEmoji = "📜"
        ),
        // Q14 - Hammurabi (Cloze 14)
        Grade8TestQuestion(
            id = "th4_t4_q14",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The Code of Hammurabi is a legal code from around 1754 BCE. There are (11)---- sets of laws in human history as old as Hammurabi’s Code. It was established by King Hammurabi of Babylon to govern his people, and there were (12)---- 282 laws that were written on a stone pillar for all to see. The code covered different aspects of daily life, (13)---- family matters, trade, and crime. The principle ‘an eye for an eye’ is famously associated with this legal system, which suggests punishments (14)---- the severity of the crime. Hammurabi’s Code aimed to create a sense of order and fairness (15)---- people and shaped legal systems around the world for future civilisations.""",
            questionText = "14.",
            optionA = "might match",
            optionB = "should match",
            optionC = "may match",
            optionD = "have to match",
            optionE = "can match",
            correctOption = "B",
            explanation = "should match: eşleşmeli, denk olmalı ('an eye for an eye' ilkesi gereği cezaların suçun ağırlığına denk olması gerektiğini ifade eder).",
            illustrationEmoji = "👁️"
        ),
        // Q15 - Hammurabi (Cloze 15)
        Grade8TestQuestion(
            id = "th4_t4_q15",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The Code of Hammurabi is a legal code from around 1754 BCE. There are (11)---- sets of laws in human history as old as Hammurabi’s Code. It was established by King Hammurabi of Babylon to govern his people, and there were (12)---- 282 laws that were written on a stone pillar for all to see. The code covered different aspects of daily life, (13)---- family matters, trade, and crime. The principle ‘an eye for an eye’ is famously associated with this legal system, which suggests punishments (14)---- the severity of the crime. Hammurabi’s Code aimed to create a sense of order and fairness (15)---- people and shaped legal systems around the world for future civilisations.""",
            questionText = "15.",
            optionA = "before",
            optionB = "towards",
            optionC = "among",
            optionD = "beyond",
            optionE = "through",
            correctOption = "C",
            explanation = "among: arasında (ikiden fazla kişi/grup arasında). '...create a sense of order and fairness among people...' (insanlar arasında bir düzen ve adalet duygusu yaratmak).",
            illustrationEmoji = "👥"
        ),
        // Q16 - The Wheel (Cloze 16)
        Grade8TestQuestion(
            id = "th4_t4_q16",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The wheel is one of the most significant and enduring inventions in human history. As we still use its basic design in various areas of life today, it stands out from many (16)---- discoveries. The first examples of the wheel (17)---- to around 3500 BCE in Mesopotamia, present-day Iraq. (18)----, these early circular objects were not used for transportation. They were instead created to serve (19)---- potter’s wheels to more efficiently shape the clay. Nearly 300 years later, they were adapted to a vehicle like the chariot. Since then, they have improved a lot and become (20)---- used in various modes of transportation, including carts, waggons, and modern automobiles.""",
            questionText = "16.",
            optionA = "the others",
            optionB = "other",
            optionC = "another",
            optionD = "the other",
            optionE = "others",
            correctOption = "B",
            explanation = "other: diğer (+ çoğul isim: 'other discoveries').",
            illustrationEmoji = "⚙️"
        ),
        // Q17 - The Wheel (Cloze 17)
        Grade8TestQuestion(
            id = "th4_t4_q17",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The wheel is one of the most significant and enduring inventions in human history. As we still use its basic design in various areas of life today, it stands out from many (16)---- discoveries. The first examples of the wheel (17)---- to around 3500 BCE in Mesopotamia, present-day Iraq. (18)----, these early circular objects were not used for transportation. They were instead created to serve (19)---- potter’s wheels to more efficiently shape the clay. Nearly 300 years later, they were adapted to a vehicle like the chariot. Since then, they have improved a lot and become (20)---- used in various modes of transportation, including carts, waggons, and modern automobiles.""",
            questionText = "17.",
            optionA = "are dating back",
            optionB = "dated back",
            optionC = "will date back",
            optionD = "had dated back",
            optionE = "date back",
            correctOption = "E",
            explanation = "date back: dayanır (tarihlendirme eylemleri günümüzde yapılan bir tespit olduğu için Simple Present 'date back to' şeklinde kullanılır).",
            illustrationEmoji = "📅"
        ),
        // Q18 - The Wheel (Cloze 18)
        Grade8TestQuestion(
            id = "th4_t4_q18",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The wheel is one of the most significant and enduring inventions in human history. As we still use its basic design in various areas of life today, it stands out from many (16)---- discoveries. The first examples of the wheel (17)---- to around 3500 BCE in Mesopotamia, present-day Iraq. (18)----, these early circular objects were not used for transportation. They were instead created to serve (19)---- potter’s wheels to more efficiently shape the clay. Nearly 300 years later, they were adapted to a vehicle like the chariot. Since then, they have improved a lot and become (20)---- used in various modes of transportation, including carts, waggons, and modern automobiles.""",
            questionText = "18.",
            optionA = "As a result",
            optionB = "For instance",
            optionC = "However",
            optionD = "If so",
            optionE = "In conclusion",
            correctOption = "C",
            explanation = "However: Ancak / Bununla birlikte (tekerlek icat edildi ancak ulaşım için değil çömlekçi çarkı olarak kullanıldı zıtlığı).",
            illustrationEmoji = "🔄"
        ),
        // Q19 - The Wheel (Cloze 19)
        Grade8TestQuestion(
            id = "th4_t4_q19",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The wheel is one of the most significant and enduring inventions in human history. As we still use its basic design in various areas of life today, it stands out from many (16)---- discoveries. The first examples of the wheel (17)---- to around 3500 BCE in Mesopotamia, present-day Iraq. (18)----, these early circular objects were not used for transportation. They were instead created to serve (19)---- potter’s wheels to more efficiently shape the clay. Nearly 300 years later, they were adapted to a vehicle like the chariot. Since then, they have improved a lot and become (20)---- used in various modes of transportation, including carts, waggons, and modern automobiles.""",
            questionText = "19.",
            optionA = "with",
            optionB = "at",
            optionC = "via",
            optionD = "as",
            optionE = "of",
            correctOption = "D",
            explanation = "serve as: olarak işlev görmek / hizmet etmek. 'serve as potter’s wheels' (çömlekçi çarkı olarak hizmet etmek).",
            illustrationEmoji = "🏺"
        ),
        // Q20 - The Wheel (Cloze 20)
        Grade8TestQuestion(
            id = "th4_t4_q20",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The wheel is one of the most significant and enduring inventions in human history. As we still use its basic design in various areas of life today, it stands out from many (16)---- discoveries. The first examples of the wheel (17)---- to around 3500 BCE in Mesopotamia, present-day Iraq. (18)----, these early circular objects were not used for transportation. They were instead created to serve (19)---- potter’s wheels to more efficiently shape the clay. Nearly 300 years later, they were adapted to a vehicle like the chariot. Since then, they have improved a lot and become (20)---- used in various modes of transportation, including carts, waggons, and modern automobiles.""",
            questionText = "20.",
            optionA = "widely",
            optionB = "impartially",
            optionC = "hardly",
            optionD = "initially",
            optionE = "separately",
            correctOption = "A",
            explanation = "widely: yaygın bir şekilde. '...become widely used in various modes of transportation...' (çeşitli ulaşım türlerinde yaygın olarak kullanılır hale geldi).",
            illustrationEmoji = "🚗"
        )
    )

    // ==========================================
    // TEST 5 (Questions 21 - 30)
    // Sentence Completion & Reading Comprehension
    // ==========================================
    val test5Questions = listOf(
        // Q21 - Sentence completion
        Grade8TestQuestion(
            id = "th4_t5_q21",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.""",
            questionText = """Because the Great Depression led to widespread economic hardship, ----.""",
            optionA = "it was the result of many factors that work together rather than a single cause",
            optionB = "many families struggled to make enough money and provide for their basic needs",
            optionC = "it began in the United States and spread to nearly all countries",
            optionD = "the economy was excellent, and many made a lot of money from stocks",
            optionE = "it came to an end in the United States when World War II started",
            correctOption = "B",
            explanation = "Büyük Buhran yaygın ekonomik sıkıntılara yol açtığı için birçok aile yeterli para kazanmakta ve temel ihtiyaçlarını karşılamakta zorlandı (B).",
            illustrationEmoji = "📉"
        ),
        // Q22 - Sentence completion
        Grade8TestQuestion(
            id = "th4_t5_q22",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.""",
            questionText = """Although the Maya civilisation collapsed in the 9th century, ----.""",
            optionA = "the cause was probably environmental damage, wars, and political instability",
            optionB = "they were the indigenous people of Mexico and Central America",
            optionC = "historians still study and admire their architecture and cultural achievements",
            optionD = "their basic diet consisted of chilli peppers, beans, squash, and maize",
            optionE = "they carefully observed planets and stars to create a complex calendar",
            correctOption = "C",
            explanation = "Maya medeniyeti 9. yüzyılda çökmüş olmasına rağmen, tarihçiler onların mimarisini ve kültürel başarılarını hâlâ incelemekte ve takdir etmektedir (C).",
            illustrationEmoji = "🏛️"
        ),
        // Q23 - Sentence completion
        Grade8TestQuestion(
            id = "th4_t5_q23",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.""",
            questionText = """Even if myths are often considered merely illogical stories, ----.""",
            optionA = "mythological creatures like dragons and gryphons are imaginary",
            optionB = "heroes like Hercules are mostly known for their strength and wisdom",
            optionC = "Zeus, Apollo, and Poseidon are the most important figures of Greek mythology",
            optionD = "they describe some heroes and monsters as immortal beings",
            optionE = "they continue to inspire art, literature, and popular culture today",
            correctOption = "E",
            explanation = "Mitolojik hikayeler çoğunlukla mantıksız öyküler olarak görülse bile, günümüzde sanata, edebiyata ve popüler kültüre ilham vermeye devam etmektedir (E).",
            illustrationEmoji = "⚡"
        ),
        // Q24 - Sentence completion
        Grade8TestQuestion(
            id = "th4_t5_q24",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.""",
            questionText = """---- but then faced internal and external pressures that caused it to lose power.""",
            optionA = "Osman Ghazi established the principality of the country in Anatolia",
            optionB = "The Byzantine Empire collapsed in 1453 with the fall of Constantinople",
            optionC = "The Ottoman Empire reached its peak during the 16th and 17th centuries",
            optionD = "During the 15th and 16th centuries, many countries started colonial explorations",
            optionE = "The Ottomans were ruled by sultans with absolute authority",
            correctOption = "C",
            explanation = "Osmanlı İmparatorluğu 16. ve 17. yüzyıllarda zirvesine ulaştı ama sonrasında güç kaybetmesine yol açan iç ve dış baskılarla karşılaştı (C).",
            illustrationEmoji = "🏰"
        ),
        // Q25 - Sentence completion
        Grade8TestQuestion(
            id = "th4_t5_q25",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.""",
            questionText = """----, written materials became more accessible and widespread.""",
            optionA = "Since digital technology had a quick development",
            optionB = "As soon as books and magazines lost popularity",
            optionC = "While ancient people were painting on the cave walls",
            optionD = "Though the first paper-like writing sheet was papyrus",
            optionE = "After the printing press was invented in the 15th century",
            correctOption = "E",
            explanation = "15. yüzyılda matbaanın icat edilmesinden sonra, yazılı materyaller daha erişilebilir ve yaygın hale geldi (E).",
            illustrationEmoji = "🖨️"
        ),
        // Q26 - Sentence completion
        Grade8TestQuestion(
            id = "th4_t5_q26",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.""",
            questionText = """During the Industrial Revolution, some enjoyed productivity and wealth; ----.""",
            optionA = "instead, it was a period of technological, economic, and social changes",
            optionB = "therefore, it began in Britain and later spread to other parts of the world",
            optionC = "for example, people migrated from rural areas to cities to find jobs",
            optionD = "however, others faced poor working conditions and social injustices",
            optionE = "on the other hand, new machines and factories made it easy to produce goods",
            correctOption = "D",
            explanation = "Sanayi Devrimi sırasında bazıları verimlilik ve zenginliğin tadını çıkardı; ancak diğerleri kötü çalışma koşulları ve sosyal adaletsizliklerle karşılaştı (D).",
            illustrationEmoji = "🏭"
        ),
        // Q27 - Sentence completion
        Grade8TestQuestion(
            id = "th4_t5_q27",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.""",
            questionText = """Prehistoric humans lived in nomadic groups ----.""",
            optionA = "as they did not migrate in search of food and resources",
            optionB = "when they built houses that protected them from predators",
            optionC = "in order that they could grow fruits and vegetables in their neighbourhood",
            optionD = "until they began to settle in one place to cultivate crops",
            optionE = "because they wore natural materials such as animal skins",
            correctOption = "D",
            explanation = "Tarih öncesi insanlar, ekin yetiştirmek için tek bir yere yerleşmeye başlayana kadar göçebe gruplar halinde yaşadılar (D).",
            illustrationEmoji = "🏹"
        ),
        // Q28 - Sentence completion
        Grade8TestQuestion(
            id = "th4_t5_q28",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.""",
            questionText = """----, he established the Ottoman Empire as a leading regional power.""",
            optionA = "Although Sultan Mehmet II contributed to arts and sciences during his reign",
            optionB = "Before Sultan Mehmet II ruled the Ottoman Empire from 1444 to 1446",
            optionC = "When Sultan Mehmet II conquered Constantinople in 1453",
            optionD = "As Sultan Mehmet II ascended to the throne at the age of 12",
            optionE = "If Sultan Mehmet II made İstanbul the new capital of the Ottoman Empire",
            correctOption = "C",
            explanation = "Sultan II. Mehmet 1453'te Konstantinopolis'i fethettiğinde, Osmanlı İmparatorluğu'nu önde gelen bir bölgesel güç haline getirdi (C).",
            illustrationEmoji = "👑"
        ),
        // Q29 - Reading Comprehension (Inuit)
        Grade8TestQuestion(
            id = "th4_t5_q29",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """29. - 30. soruları aşağıdaki parçaya göre cevaplayınız.

The Inuit, an indigenous group of people, inhabit the Arctic regions of Canada, Greenland, and Alaska. The cold tundra environment has a big effect on their lives. Inuit homes are cleverly constructed with snow and ice for the winter and animal skins for the summer. This is because the typical materials for making homes, such as wood and mud, are hard to find in the frozen tundra of the Arctic. Daily life also requires clothing that is crafted from animal fur to fight the extreme cold. Because vegetables are almost non-existent, the Inuit mostly depend on hunting for food. Their traditional diet centres around fish, seal, whale, and caribou meat, which gives them vital nutrients for survival. Additionally, sophisticated tools like harpoons and kayaks allow them to navigate icy waters and effectively capture prey. These adaptations have enabled the Inuit to live in an environment that is considered inhospitable for most civilisations.""",
            questionText = """29. It is stated in the passage that Inuit people ----.""",
            optionA = "are able to farm and grow their own food in the harsh tundra climate",
            optionB = "prefer building their homes with mud and wood",
            optionC = "benefit from animal skins and furs for clothing in the summer",
            optionD = "are a native Alaskan, Greenlandic, and Canadian ethnic group",
            optionE = "have difficulty surviving in the frozen tundra of the Arctic",
            correctOption = "D",
            explanation = "Metnin ilk cümlesinde belirtildiği gibi: 'The Inuit, an indigenous group of people, inhabit the Arctic regions of Canada, Greenland, and Alaska.' (İnuitler yerli bir Alaska, Grönland ve Kanada etnik grubudur) (D).",
            illustrationEmoji = "❄️"
        ),
        // Q30 - Reading Comprehension (Inuit)
        Grade8TestQuestion(
            id = "th4_t5_q30",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """29. - 30. soruları aşağıdaki parçaya göre cevaplayınız.

The Inuit, an indigenous group of people, inhabit the Arctic regions of Canada, Greenland, and Alaska. The cold tundra environment has a big effect on their lives. Inuit homes are cleverly constructed with snow and ice for the winter and animal skins for the summer. This is because the typical materials for making homes, such as wood and mud, are hard to find in the frozen tundra of the Arctic. Daily life also requires clothing that is crafted from animal fur to fight the extreme cold. Because vegetables are almost non-existent, the Inuit mostly depend on hunting for food. Their traditional diet centres around fish, seal, whale, and caribou meat, which gives them vital nutrients for survival. Additionally, sophisticated tools like harpoons and kayaks allow them to navigate icy waters and effectively capture prey. These adaptations have enabled the Inuit to live in an environment that is considered inhospitable for most civilisations.""",
            questionText = """30. It is understood from the passage that thanks to harpoons and kayaks, the Inuit can ----.""",
            optionA = "successfully hunt a variety of marine animals",
            optionB = "engage in recreational fishing trips",
            optionC = "travel long distances and gather warm clothes",
            optionD = "build strong and permanent shelters",
            optionE = "trade with other civilisations for caribou meat",
            correctOption = "A",
            explanation = "Zıpkınlar ve kayaklar sayesinde buzlu sularda ilerleyip balık, fok ve balina gibi deniz canlılarını avlayabilirler: 'successfully hunt a variety of marine animals' (A).",
            illustrationEmoji = "🛶"
        )
    )
}
