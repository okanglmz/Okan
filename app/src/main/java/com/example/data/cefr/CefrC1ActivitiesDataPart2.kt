package com.example.data.cefr

import com.example.data.model.BlankFillItem
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.InlineChoiceItem

/**
 * CEFR C1 Activities Data Part 2:
 * Topic 3: Vague language (cefr_c1_t03)
 */

// ============================================================================
// TOPIC 3: Vague language (cefr_c1_t03)
// ============================================================================

val c1Topic3BlankFill1WordBank = listOf(
    "ballpark", "Broadly speaking", "give or take", "in excess of", "in the region of",
    "no more than", "on the order of", "or so", "roughly", "somewhere around"
)

val c1Topic3BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_c1_t03_bf1_1",
        label = "Cümle 1",
        beforeBlank = "The renovation contractors provided an initial ",
        afterBlank = " figure of forty thousand dollars for the structural repairs.",
        correctAnswer = "ballpark",
        hintTr = "yaklaşık / kabataslak (rakam)",
        emoji = "⚾"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf1_2",
        label = "Cümle 2",
        beforeBlank = "The heavy cargo vessel was delayed for a timeframe ",
        afterBlank = " several days due to the canal blockage.",
        correctAnswer = "on the order of",
        hintTr = "mertebesinde / ölçeğinde",
        emoji = "🚢"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf1_3",
        label = "Cümle 3",
        beforeBlank = "We expect the corporate acquisition price to be ",
        afterBlank = " eighty million pounds.",
        correctAnswer = "in the region of",
        hintTr = "sularında / takriben",
        emoji = "💼"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf1_4",
        label = "Cümle 4",
        beforeBlank = "The journey across the mountain pass takes four hours, ",
        afterBlank = " twenty minutes depending on snowfall.",
        correctAnswer = "give or take",
        hintTr = "üç aşağı beş yukarı",
        emoji = "🏔️"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf1_5",
        label = "Cümle 5",
        beforeBlank = "The auditorium can accommodate ",
        afterBlank = " one hundred and fifty attendees under municipal fire rules.",
        correctAnswer = "no more than",
        hintTr = "en fazla / -den fazla değil",
        emoji = "🏛️"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf1_6",
        label = "Cümle 6",
        beforeBlank = "Commercial damages caused by the coastal hurricane were estimated to be ",
        afterBlank = " fifty million dollars.",
        correctAnswer = "in excess of",
        hintTr = "-in üzerinde / -i aşkın",
        emoji = "🌪️"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf1_7",
        label = "Cümle 7",
        beforeBlank = "The battery pack will maintain continuous wireless connection for twenty hours ",
        afterBlank = ".",
        correctAnswer = "or so",
        hintTr = "kadar / falan / civarında",
        emoji = "🔋"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf1_8",
        label = "Cümle 8",
        beforeBlank = "",
        afterBlank = ", the economic indicators suggest consumer confidence is stabilizing across the region.",
        correctAnswer = "Broadly speaking",
        hintTr = "Genel hatlarıyla konuşmak gerekirse",
        emoji = "📈"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf1_9",
        label = "Cümle 9",
        beforeBlank = "He earns ",
        afterBlank = " seventy thousand euros a year working as a freelance cloud database architect.",
        correctAnswer = "roughly",
        hintTr = "kabaca / yaklaşık olarak",
        emoji = "💻"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf1_10",
        label = "Cümle 10",
        beforeBlank = "The property development company employs ",
        afterBlank = " five hundred permanent staff across five regional offices.",
        correctAnswer = "somewhere around",
        hintTr = "aşağı yukarı / civarında",
        emoji = "🏢"
    )
)

val c1Topic3BlankFill2WordBank = listOf(
    "at least", "at most", "high", "ish", "just over",
    "more or less", "odd", "something", "thereabouts", "to some extent"
)

val c1Topic3BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_c1_t03_bf2_1",
        label = "Cümle 1",
        beforeBlank = "Let's wrap up our code review and grab lunch around one-",
        afterBlank = ".",
        correctAnswer = "ish",
        hintTr = "suları / civarı",
        emoji = "🕐"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf2_2",
        label = "Cümle 2",
        beforeBlank = "The witness described the driver as a tall, athletic gentleman in his forty-",
        afterBlank = ".",
        correctAnswer = "something",
        hintTr = "küsur yaşlarında / falan",
        emoji = "🕵️"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf2_3",
        label = "Cümle 3",
        beforeBlank = "There were thirty-",
        afterBlank = " delegates gathered inside the lecture hall when the symposium began.",
        correctAnswer = "odd",
        hintTr = "küsur / biraz aşkın",
        emoji = "👥"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf2_4",
        label = "Cümle 4",
        beforeBlank = "The temperature in the laboratory incubator hovered near thirty-seven degrees Celsius, or ",
        afterBlank = ".",
        correctAnswer = "thereabouts",
        hintTr = "o civarlarda / oralarda",
        emoji = "🌡️"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf2_5",
        label = "Cümle 5",
        beforeBlank = "The updated database query output is ",
        afterBlank = " identical to the staging server results.",
        correctAnswer = "more or less",
        hintTr = "aşağı yukarı / hemen hemen",
        emoji = "🖥️"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf2_6",
        label = "Cümle 6",
        beforeBlank = "We must secure ",
        afterBlank = " three independent investor signatures before closing the funding round.",
        correctAnswer = "at least",
        hintTr = "en az / en azından",
        emoji = "✍️"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf2_7",
        label = "Cümle 7",
        beforeBlank = "The entire battery diagnostic test will require fifteen minutes ",
        afterBlank = " to complete.",
        correctAnswer = "at most",
        hintTr = "en fazla / olsa olsa",
        emoji = "⏱️"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf2_8",
        label = "Cümle 8",
        beforeBlank = "The latest census reports show that the village has ",
        afterBlank = " two thousand permanent residents.",
        correctAnswer = "just over",
        hintTr = "az üzerinde / biraz aşkın",
        emoji = "🏘️"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf2_9",
        label = "Cümle 9",
        beforeBlank = "She is in her ",
        afterBlank = " twenties and already manages a major pharmaceutical research department.",
        correctAnswer = "high",
        hintTr = "yirmilerinin sonlarında (27-29)",
        emoji = "🔬"
    ),
    BlankFillItem(
        id = "cefr_c1_t03_bf2_10",
        label = "Cümle 10",
        beforeBlank = "His theoretical framework is valid ",
        afterBlank = ", but it fails to account for currency fluctuations.",
        correctAnswer = "to some extent",
        hintTr = "bir dereceye kadar / kısmen",
        emoji = "📊"
    )
)

val c1Topic3InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "The project will take six months to finish, ",
        optionA = "give",
        optionB = "take",
        correctOption = "give",
        suffix = " or take a couple of weeks.",
        emoji = "⏳",
        promptHint = "üç aşağı beş yukarı (give or take)"
    ),
    InlineChoiceItem(
        prefix = "The corporate restructuring will affect ",
        optionA = "broadly",
        optionB = "roughly",
        correctOption = "broadly",
        suffix = " speaking all departments across the enterprise.",
        emoji = "🏢",
        promptHint = "genel hatlarıyla konuşmak gerekirse (broadly speaking)"
    ),
    InlineChoiceItem(
        prefix = "We anticipate the new software deployment will cost in the ",
        optionA = "region",
        optionB = "order",
        correctOption = "region",
        suffix = " of two million dollars.",
        emoji = "💼",
        promptHint = "sularında / civarında (in the region of)"
    ),
    InlineChoiceItem(
        prefix = "The physical temperature in the cleanroom must stay around twenty-two degrees or ",
        optionA = "thereabouts",
        optionB = "somewhere",
        correctOption = "thereabouts",
        suffix = ".",
        emoji = "🌡️",
        promptHint = "o civarlarda (or thereabouts)"
    ),
    InlineChoiceItem(
        prefix = "I don't need an exact accounting audit right now, just give me a ",
        optionA = "ballpark",
        optionB = "roughly",
        correctOption = "ballpark",
        suffix = " figure.",
        emoji = "⚾",
        promptHint = "kabataslak tahmini bir rakam (ballpark figure)"
    ),
    InlineChoiceItem(
        prefix = "The venue has strict fire regulations and can accommodate ",
        optionA = "no",
        optionB = "at",
        correctOption = "no",
        suffix = " more than two hundred guests.",
        emoji = "🚪",
        promptHint = "en fazla / -den fazla değil (no more than)"
    ),
    InlineChoiceItem(
        prefix = "Annual commercial revenues for the international logistics branch were in ",
        optionA = "excess",
        optionB = "order",
        correctOption = "excess",
        suffix = " of ten million euros.",
        emoji = "📈",
        promptHint = "-in üzerinde / -i aşkın (in excess of)"
    ),
    InlineChoiceItem(
        prefix = "She looked to be thirty-",
        optionA = "something",
        optionB = "odd",
        correctOption = "something",
        suffix = " with dark curly hair and reading glasses.",
        emoji = "👓",
        promptHint = "otuz küsur yaşlarında (thirty-something)"
    ),
    InlineChoiceItem(
        prefix = "He arrived with fifty-",
        optionA = "odd",
        optionB = "ish",
        correctOption = "odd",
        suffix = " printed brochures to distribute to the seminar attendees.",
        emoji = "📄",
        promptHint = "elli küsur (fifty-odd)"
    ),
    InlineChoiceItem(
        prefix = "His strategic hypothesis is accurate to ",
        optionA = "some",
        optionB = "broadly",
        correctOption = "some",
        suffix = " extent, but it overlooks key inflationary variables.",
        emoji = "🧩",
        promptHint = "bir dereceye kadar / kısmen (to some extent)"
    )
)

val c1Topic3InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "Let’s plan to meet outside the subway entrance at seven-",
        optionA = "ish",
        optionB = "odd",
        correctOption = "ish",
        suffix = " before the concert begins.",
        emoji = "🕖",
        promptHint = "yedi suları / civarı (sevenish)"
    ),
    InlineChoiceItem(
        prefix = "The total commute will take forty minutes or ",
        optionA = "so",
        optionB = "thereabouts",
        correctOption = "so",
        suffix = ", depending on evening traffic congestion.",
        emoji = "🚌",
        promptHint = "kadar / falan (or so)"
    ),
    InlineChoiceItem(
        prefix = "The experimental laboratory readings were on the ",
        optionA = "order",
        optionB = "excess",
        correctOption = "order",
        suffix = " of several nanoseconds.",
        emoji = "🔬",
        promptHint = "mertebesinde / ölçeğinde (on the order of)"
    ),
    InlineChoiceItem(
        prefix = "The current demographic survey shows the urban population is just ",
        optionA = "under",
        optionB = "at most",
        correctOption = "under",
        suffix = " five hundred thousand.",
        emoji = "👥",
        promptHint = "az altında (just under)"
    ),
    InlineChoiceItem(
        prefix = "The legal settlement was agreed at ",
        optionA = "somewhere",
        optionB = "roughly",
        correctOption = "somewhere",
        suffix = " around three hundred thousand pounds.",
        emoji = "⚖️",
        promptHint = "aşağı yukarı / civarında (somewhere around)"
    ),
    InlineChoiceItem(
        prefix = "Applicants for the senior engineering post should be in their ",
        optionA = "mid",
        optionB = "more or less",
        correctOption = "mid",
        suffix = " thirties with five years of experience.",
        emoji = "💼",
        promptHint = "otuzlarının ortasında (in their mid thirties)"
    ),
    InlineChoiceItem(
        prefix = "The entire presentation was forty minutes long ",
        optionA = "at most",
        optionB = "in excess of",
        correctOption = "at most",
        suffix = ", covering all twelve modules.",
        emoji = "⏱️",
        promptHint = "en fazla / nihayetinde (at most)"
    ),
    InlineChoiceItem(
        prefix = "We need ",
        optionA = "at",
        optionB = "no",
        correctOption = "at",
        suffix = " least four certified technicians to monitor the data server migration.",
        emoji = "🔧",
        promptHint = "en az / en azından (at least)"
    ),
    InlineChoiceItem(
        prefix = "The new operating system interface is ",
        optionA = "more",
        optionB = "roughly",
        correctOption = "more",
        suffix = " or less identical to the previous version.",
        emoji = "🖥️",
        promptHint = "aşağı yukarı / hemen hemen (more or less)"
    ),
    InlineChoiceItem(
        prefix = "",
        optionA = "Broadly",
        optionB = "To some extent",
        correctOption = "Broadly",
        suffix = " speaking, secondary educational reforms have improved student literacy across the nation.",
        emoji = "📚",
        promptHint = "Genel hatlarıyla konuşmak gerekirse (Broadly speaking)"
    )
)

val c1Topic3TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "c1_t03_t1_q1",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "An expression used after an approximate number to indicate minor variation in either direction is give or _____.",
        optionA = "take",
        optionB = "give",
        optionC = "about",
        optionD = "so",
        correctOption = "A",
        explanation = "'Give or take' kalıbı, bir sayı veya miktardan sonra 'üç aşağı beş yukarı / artı eksi' anlamında kullanılır.",
        illustrationEmoji = "⏳"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t1_q2",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "A formal financial idiom specifying that an expenditure or quantity is approximately near a specified baseline is in the _____ of.",
        optionA = "region",
        optionB = "ballpark",
        optionC = "extent",
        optionD = "excess",
        correctOption = "A",
        explanation = "'In the region of' resmî ve kurumsal dilde belirli bir meblağın 'civarında / sularında' olduğunu ifade eder.",
        illustrationEmoji = "💼"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t1_q3",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "A business term denoting an educated rough approximation rather than a mathematically audited sum is a _____ figure.",
        optionA = "ballpark",
        optionB = "region",
        optionC = "broadly",
        optionD = "roughly",
        correctOption = "A",
        explanation = "'A ballpark figure' iş dünyasında kesin olmayan, yaklaşık/kabataslak tahmini bir rakamı ifade eder.",
        illustrationEmoji = "⚾"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t1_q4",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "An expression indicating that an aggregate sum or dimension surpasses a designated threshold is in _____ of.",
        optionA = "excess",
        optionB = "order",
        optionC = "region",
        optionD = "extent",
        correctOption = "A",
        explanation = "'In excess of', resmî dilde bir miktarın veya sınırın 'üzerinde / -i aşkın' olduğunu belirtmek için kullanılır.",
        illustrationEmoji = "📈"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t1_q5",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "An informal suffix appended directly to numerals or clock hours to mean 'approximately around that time' is _____.",
        optionA = "-ish",
        optionB = "-something",
        optionC = "-odd",
        optionD = "-so",
        correctOption = "A",
        explanation = "'-ish' eki saatlere veya sayılara eklenerek 'civarında / suları' (ör. sevenish = yedi suları) anlamı katar.",
        illustrationEmoji = "🕕"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t1_q6",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "A conversational numerical suffix indicating a person's vague decade age category without stating precision is _____.",
        optionA = "-something",
        optionB = "-ish",
        optionC = "-region",
        optionD = "-thereabouts",
        correctOption = "A",
        explanation = "'-something' eki bir kişinin yaş onluğunu belirtirken net olmayan 'otuz küsur / kırk falan' ifadesi için kullanılır.",
        illustrationEmoji = "👤"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t1_q7",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "To introduce an overarching, generalized synopsis without delving into granular specificities is _____ speaking.",
        optionA = "broadly",
        optionB = "roughly",
        optionC = "excess",
        optionD = "ballpark",
        correctOption = "A",
        explanation = "'Broadly speaking' ayrıntılara girmeden 'genel hatlarıyla konuşmak gerekirse' anlamında kullanılan bir başlangıç ifadesidir.",
        illustrationEmoji = "🌐"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t1_q8",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "A qualifying clause conceding that a premise holds partial validity without total completeness is to some _____.",
        optionA = "extent",
        optionB = "region",
        optionC = "ballpark",
        optionD = "order",
        correctOption = "A",
        explanation = "'To some extent' bir durumun tamamen olmasa da 'bir dereceye kadar / kısmen' doğru olduğunu belirtir.",
        illustrationEmoji = "🧩"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t1_q9",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "An adverbial phrase placed after a numeric value to indicate 'around that point or locality' is or _____.",
        optionA = "thereabouts",
        optionB = "ballpark",
        optionC = "excess",
        optionD = "roughly",
        correctOption = "A",
        explanation = "'Or thereabouts' bir sayı, derece veya konumdan sonra gelerek 'o civarlarda / oralarda' anlamı verir.",
        illustrationEmoji = "🌡️"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t1_q10",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "Specifying an absolute minimum floor below which a metric cannot fall is at _____.",
        optionA = "least",
        optionB = "most",
        optionC = "excess",
        optionD = "order",
        correctOption = "A",
        explanation = "'At least', bir miktar veya sayının olabilecek 'en az / en azından' asgari seviyesini belirtir.",
        illustrationEmoji = "🔻"
    )
)

val c1Topic3TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "c1_t03_t2_q1",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "In formal scientific or technological texts, describing the macro scale or magnitude of a parameter is on the _____ of.",
        optionA = "order",
        optionB = "excess",
        optionC = "ballpark",
        optionD = "region",
        correctOption = "A",
        explanation = "'On the order of' akademik ve bilimsel metinlerde bir büyüklüğün 'mertebesinde / ölçeğinde' olduğunu belirtir.",
        illustrationEmoji = "🔬"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t2_q2",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "A short postposition phrase placed after durations or figures meaning 'approximately that number' is or _____.",
        optionA = "so",
        optionB = "take",
        optionC = "mid",
        optionD = "order",
        correctOption = "A",
        explanation = "'Or so' bir süre veya sayıdan sonra gelerek 'kadar / civarında / falan' anlamı katar (ör. an hour or so).",
        illustrationEmoji = "⏱️"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t2_q3",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "Indicating that a scenario or description is substantially and virtually accurate without total perfection is _____ or less.",
        optionA = "more",
        optionB = "roughly",
        optionC = "give",
        optionD = "just",
        correctOption = "A",
        explanation = "'More or less' bir durumun neredeyse, 'aşağı yukarı / hemen hemen' doğru veya benzer olduğunu anlatır.",
        illustrationEmoji = "⚖️"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t2_q4",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "Stating an inflexible upward boundary that cannot be legally or physically exceeded is _____ more than.",
        optionA = "no",
        optionB = "at",
        optionC = "just",
        optionD = "in",
        correctOption = "A",
        explanation = "'No more than' aşılması mümkün olmayan azami sınırı vurgulamak için 'en çok / -den fazla değil' anlamında kullanılır.",
        illustrationEmoji = "🚪"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t2_q5",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "An informal suffix attached to round numbers signifying 'and a few more beyond that count' is _____.",
        optionA = "-odd",
        optionB = "-ish",
        optionC = "-something",
        optionD = "-so",
        correctOption = "A",
        explanation = "'-odd' yuvarlak sayılardan sonra getirilerek 'küsur / biraz aşkın' anlamı verir (ör. fifty-odd = elli küsur).",
        illustrationEmoji = "🔢"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t2_q6",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "Indicating that a recorded quantity sits marginally beneath a specific benchmark is just _____.",
        optionA = "under",
        optionB = "excess",
        optionC = "most",
        optionD = "roughly",
        correctOption = "A",
        explanation = "'Just under' belirtilen bir referans noktasının 'hemen / az altında' olduğunu gösterir.",
        illustrationEmoji = "📉"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t2_q7",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "Describing an age demographic positioned comfortably between 34 and 36 years old is being in your _____ thirties.",
        optionA = "mid",
        optionB = "low",
        optionC = "high",
        optionD = "ish",
        correctOption = "A",
        explanation = "'In your mid thirties' ifadesi yaş olarak 34-36 yaş aralığını, yani 'otuzların ortasını' temsil eder.",
        illustrationEmoji = "🗓️"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t2_q8",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "Stating that a duration or monetary liability represents an absolute maximum upper ceiling is at _____.",
        optionA = "most",
        optionB = "least",
        optionC = "excess",
        optionD = "order",
        correctOption = "A",
        explanation = "'At most' bir sınırın 'en fazla / olsa olsa / nihayetinde' alabileceği tavan değeri belirtir.",
        illustrationEmoji = "🔺"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t2_q9",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "Describing an age cohort positioned between 21 and 23 years old is being in your _____ twenties.",
        optionA = "low",
        optionB = "high",
        optionC = "mid",
        optionD = "odd",
        correctOption = "A",
        explanation = "'In your low twenties' ifadesi bir onluğun ilk yıllarını, 21-23 yaş aralığını ('yirmilerin başı') anlatır.",
        illustrationEmoji = "🌱"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t2_q10",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "Indicating an informal geographic or numerical neighborhood without strict boundaries is _____ around.",
        optionA = "somewhere",
        optionB = "broadly",
        optionC = "excess",
        optionD = "least",
        correctOption = "A",
        explanation = "'Somewhere around' kesin olmayan tahmini bir konumu veya rakamı 'aşağı yukarı / civarında' diye belirtir.",
        illustrationEmoji = "📍"
    )
)

val c1Topic3TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "c1_t03_t3_q1",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "As it is a small vehicle, each passenger is permitted to bring ______ two bags.",
        optionA = "on the order of",
        optionB = "no less than",
        optionC = "no more than",
        optionD = "to an extent",
        correctOption = "C",
        explanation = "Küçük bir araç olduğu için yolcuların en çok iki çanta getirmesine izin verilir ('no more than two bags').",
        illustrationEmoji = "🚗"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t3_q2",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "The trip took us ______ two hours, though it might have been a bit less.",
        optionA = "a ballpark figure",
        optionB = "at least",
        optionC = "or thereabouts",
        optionD = "roughly",
        correctOption = "D",
        explanation = "İki saatten biraz daha az sürmüş olabileceğini söylediği için 'kabaca / yaklaşık olarak iki saat' anlamında cümlenin başında/ortasında 'roughly' kullanılır.",
        illustrationEmoji = "🚗"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t3_q3",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "I agree with you ______, though I do think we should give it some more thought.",
        optionA = "just over",
        optionB = "to some extent",
        optionC = "at most",
        optionD = "roughly",
        correctOption = "B",
        explanation = "'To some extent' (bir dereceye kadar / kısmen) fikre kısmen katıldığını ancak daha fazla düşünülmesi gerektiğini belirtir.",
        illustrationEmoji = "🤝"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t3_q4",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "I'd say he's about forty-______, though he could be a bit older.",
        optionA = "odd",
        optionB = "somewhere around",
        optionC = "in the region of",
        optionD = "something",
        correctOption = "D",
        explanation = "Kişinin yaşı tahmin edilirken 'forty-something' (kırk küsur yaşlarında) kullanımı tam olarak uyar.",
        illustrationEmoji = "👨"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t3_q5",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "The work should take about two weeks, ______.",
        optionA = "give or take",
        optionB = "at least",
        optionC = "odd",
        optionD = "no more than",
        correctOption = "A",
        explanation = "Cümle sonunda 'yaklaşık iki hafta, artı-eksi / üç aşağı beş yukarı' anlamında 'give or take' kullanılır.",
        illustrationEmoji = "🔨"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t3_q6",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "______, the event was a success.",
        optionA = "In the region of",
        optionB = "Thereabouts",
        optionC = "In excess of",
        optionD = "Broadly speaking",
        correctOption = "D",
        explanation = "Cümlenin başında genel bir özet ve değerlendirme yaparken 'Broadly speaking' (Genel hatlarıyla konuşursak) kullanılır.",
        illustrationEmoji = "🎉"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t3_q7",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "There were 20-______ students in each class.",
        optionA = "in the region of",
        optionB = "thereabouts",
        optionC = "in excess of",
        optionD = "odd",
        correctOption = "D",
        explanation = "Sayının sonuna tire ile bağlanan '20-odd' ifadesi 'yirmi küsur / yirmiden biraz fazla' anlamına gelir.",
        illustrationEmoji = "🎒"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t3_q8",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "We advise you to arrive ______ ten minutes early, so you have time to find your seats.",
        optionA = "a ballpark figure",
        optionB = "at least",
        optionC = "or so",
        optionD = "thereabouts",
        correctOption = "B",
        explanation = "Yolcuların yerlerini bulabilmesi için asgari bir süre önerildiğinden 'en az on dakika önce' anlamında 'at least' kullanılır.",
        illustrationEmoji = "🪑"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t3_q9",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "Temperatures are expected to be ______ 30s all week.",
        optionA = "at most",
        optionB = "in the low",
        optionC = "on the order of",
        optionD = "in excess of",
        correctOption = "B",
        explanation = "Sıcaklıkların otuzlu derecelerin başında (30-33) seyredeceğini belirtmek için 'in the low 30s' kullanılır.",
        illustrationEmoji = "☀️"
    ),
    Grade8TestQuestion(
        id = "c1_t03_t3_q10",
        unitTitle = "C1 Topic 3: Vague language",
        questionText = "I'd say there were ______ 50 people at the wedding, most of them friends of the groom.",
        optionA = "somewhere around",
        optionB = "thereabouts",
        optionC = "a ballpark figure",
        optionD = "give or take",
        correctOption = "A",
        explanation = "50 sayısının önünde 'aşağı yukarı / civarında' anlamında niteleme yapan 'somewhere around 50 people' uygundur.",
        illustrationEmoji = "💒"
    )
)

// ============================================================================
// TOPIC 4: Idiomatic infinitive phrases (cefr_c1_t04)
// ============================================================================

val c1Topic4BlankFill1WordBank = listOf(
    "not to mention", "Not to put too fine a point on it", "to add insult to injury",
    "to be fair", "to be precise", "To my mind", "to put it another way",
    "To put it bluntly", "to put it in simple terms", "to put it mildly"
)

val c1Topic4BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_c1_t04_bf1_1",
        label = "Cümle 1",
        beforeBlank = "The system crashes under heavy user traffic; ",
        afterBlank = ", the database cannot handle multiple requests simultaneously.",
        correctAnswer = "to put it another way",
        hintTr = "başka bir deyişle",
        emoji = "🔄"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf1_2",
        label = "Cümle 2",
        beforeBlank = "Computer programming might seem abstract, but ",
        afterBlank = ", it is just giving instructions to a machine.",
        correctAnswer = "to put it in simple terms",
        hintTr = "en basit tabirle",
        emoji = "💡"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf1_3",
        label = "Cümle 3",
        beforeBlank = "The meeting concluded at fourteen minutes past three, ",
        afterBlank = ".",
        correctAnswer = "to be precise",
        hintTr = "tam olarak söylemek gerekirse",
        emoji = "⏱️"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf1_4",
        label = "Cümle 4",
        beforeBlank = "",
        afterBlank = ", building more motorways simply encourages higher vehicular traffic instead of solving congestion.",
        correctAnswer = "To my mind",
        hintTr = "Bana göre / kanaatimce",
        emoji = "🧠"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf1_5",
        label = "Cümle 5",
        beforeBlank = "The smartphone battery drains quickly, but ",
        afterBlank = ", the display screen is the brightest on the market.",
        correctAnswer = "to be fair",
        hintTr = "adil olmak gerekirse",
        emoji = "⚖️"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf1_6",
        label = "Cümle 6",
        beforeBlank = "Calling the corporate quarterly deficit alarming is an understatement; it was catastrophic, ",
        afterBlank = ".",
        correctAnswer = "to put it mildly",
        hintTr = "en hafif tabirle",
        emoji = "😅"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf1_7",
        label = "Cümle 7",
        beforeBlank = "",
        afterBlank = ", your marketing presentation was unstructured and failed to address investor questions.",
        correctAnswer = "To put it bluntly",
        hintTr = "Dobra dobra söylemek gerekirse",
        emoji = "🎯"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf1_8",
        label = "Cümle 8",
        beforeBlank = "",
        afterBlank = ", the political party's economic manifesto is completely detached from reality.",
        correctAnswer = "Not to put too fine a point on it",
        hintTr = "Açıkça söylemek gerekirse",
        emoji = "🗣️"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf1_9",
        label = "Cümle 9",
        beforeBlank = "The commute involves three bus transfers, ",
        afterBlank = " an expensive train fare every single morning.",
        correctAnswer = "not to mention",
        hintTr = "bir de üstüne / cabası",
        emoji = "➕"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf1_10",
        label = "Cümle 10",
        beforeBlank = "They declined our refund request and, ",
        afterBlank = ", charged a processing penalty for inquiring.",
        correctAnswer = "to add insult to injury",
        hintTr = "tuz biber ekercesine",
        emoji = "🩹"
    )
)

val c1Topic4BlankFill2WordBank = listOf(
    "to add insult to injury", "to be precise", "to cut a long story short",
    "to give but one example", "to make matters worse", "To my surprise",
    "to name but a few", "To put it in context", "to say the least", "to top it all off"
)

val c1Topic4BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_c1_t04_bf2_1",
        label = "Cümle 1",
        beforeBlank = "Our hotel booking was canceled upon arrival and, ",
        afterBlank = ", it started pouring with freezing rain.",
        correctAnswer = "to make matters worse",
        hintTr = "işleri daha da sarpa sardıracak şekilde",
        emoji = "🌧️"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf2_2",
        label = "Cümle 2",
        beforeBlank = "He lost his wallet, fractured his wrist during football practice, and ",
        afterBlank = ", caught the flu.",
        correctAnswer = "to top it all off",
        hintTr = "hepsinin üstüne tüy dikercesine",
        emoji = "🎩"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf2_3",
        label = "Cümle 3",
        beforeBlank = "We applied for licenses, attended municipal hearings, filed appeals, and ",
        afterBlank = ", the permit was denied.",
        correctAnswer = "to cut a long story short",
        hintTr = "sadede gelirsek / özetle",
        emoji = "✂️"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf2_4",
        label = "Cümle 4",
        beforeBlank = "Describing the marathon through the Sahara desert as challenging is an understatement; it was brutal, ",
        afterBlank = ".",
        correctAnswer = "to say the least",
        hintTr = "en hafif ifadeyle",
        emoji = "🎭"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf2_5",
        label = "Cümle 5",
        beforeBlank = "Renewable technologies have become remarkably efficient; ",
        afterBlank = ", modern wind turbines generate enough power for thousands of homes.",
        correctAnswer = "to give but one example",
        hintTr = "tek bir örnek vermek gerekirse",
        emoji = "☝️"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf2_6",
        label = "Cümle 6",
        beforeBlank = "The portfolio includes investments in real estate, precious metals, and tech startups, ",
        afterBlank = ".",
        correctAnswer = "to name but a few",
        hintTr = "sadece birkaçını saymak gerekirse",
        emoji = "📋"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf2_7",
        label = "Cümle 7",
        beforeBlank = "",
        afterBlank = ", the strict examiner awarded our project team the highest distinction in the class.",
        correctAnswer = "To my surprise",
        hintTr = "Beni şaşırtacak şekilde",
        emoji = "😲"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf2_8",
        label = "Cümle 8",
        beforeBlank = "",
        afterBlank = ", the inflation figures reported this morning must be evaluated against the global supply crisis of 2020.",
        correctAnswer = "To put it in context",
        hintTr = "Bağlamına oturtmak gerekirse",
        emoji = "📜"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf2_9",
        label = "Cümle 9",
        beforeBlank = "He lost his house keys and, ",
        afterBlank = ", the landlord charged him an exorbitant replacement fee.",
        correctAnswer = "to add insult to injury",
        hintTr = "tuz biber ekercesine",
        emoji = "🔑"
    ),
    BlankFillItem(
        id = "cefr_c1_t04_bf2_10",
        label = "Cümle 10",
        beforeBlank = "The international flight leaves tomorrow morning at 06:45 sharp, ",
        afterBlank = ".",
        correctAnswer = "to be precise",
        hintTr = "tam olarak söylemek gerekirse",
        emoji = "✈️"
    )
)

val c1Topic4InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "Our operational expenditures have exceeded our projected revenue; ",
        optionA = "to put it another way",
        optionB = "to be fair",
        correctOption = "to put it another way",
        suffix = ", we are losing money rapidly.",
        emoji = "🔄",
        promptHint = "başka bir deyişle (to put it another way)"
    ),
    InlineChoiceItem(
        prefix = "Quantum mechanics is intricate, but ",
        optionA = "to put it in simple terms",
        optionB = "to top it all off",
        correctOption = "to put it in simple terms",
        suffix = ", subatomic particles behave differently when observed.",
        emoji = "⚛️",
        promptHint = "en basit tabirle (to put it in simple terms)"
    ),
    InlineChoiceItem(
        prefix = "We received eighty-four customer complaints this week, ",
        optionA = "to be precise",
        optionB = "to say the least",
        correctOption = "to be precise",
        suffix = ".",
        emoji = "⏱️",
        promptHint = "tam olarak söylemek gerekirse (to be precise)"
    ),
    InlineChoiceItem(
        prefix = "",
        optionA = "To my mind",
        optionB = "To top it all off",
        correctOption = "To my mind",
        suffix = ", the government should invest substantially in public healthcare rather than subsidizing fossil fuels.",
        emoji = "🧠",
        promptHint = "Bana göre / kanaatimce (To my mind)"
    ),
    InlineChoiceItem(
        prefix = "The delivery was delayed by three days, but ",
        optionA = "to be fair",
        optionB = "to put it bluntly",
        correctOption = "to be fair",
        suffix = ", the courier company was dealing with severe blizzard conditions.",
        emoji = "⚖️",
        promptHint = "adil olmak gerekirse (to be fair)"
    ),
    InlineChoiceItem(
        prefix = "Calling the CEO's quarterly report disastrous is an understatement; it was chaotic, ",
        optionA = "to put it mildly",
        optionB = "to be precise",
        correctOption = "to put it mildly",
        suffix = ".",
        emoji = "😅",
        promptHint = "en hafif tabirle (to put it mildly)"
    ),
    InlineChoiceItem(
        prefix = "",
        optionA = "To put it bluntly",
        optionB = "To my surprise",
        correctOption = "To put it bluntly",
        suffix = ", your team lacks the technical skills required to build this artificial intelligence pipeline.",
        emoji = "🎯",
        promptHint = "Dobra dobra konuşmak gerekirse (To put it bluntly)"
    ),
    InlineChoiceItem(
        prefix = "The developer failed to write documentation, ",
        optionA = "not to mention",
        optionB = "to cut a long story short",
        correctOption = "not to mention",
        suffix = " testing the software before release.",
        emoji = "💻",
        promptHint = "şöyle dursun / bir de üstüne (not to mention)"
    ),
    InlineChoiceItem(
        prefix = "They rejected his visa application and, ",
        optionA = "to add insult to injury",
        optionB = "to put it in simple terms",
        correctOption = "to add insult to injury",
        suffix = ", retained his non-refundable administrative processing fees.",
        emoji = "📄",
        promptHint = "tuz biber ekercesine (to add insult to injury)"
    ),
    InlineChoiceItem(
        prefix = "We missed our connecting flight and, ",
        optionA = "to make matters worse",
        optionB = "to be precise",
        correctOption = "to make matters worse",
        suffix = ", the airline permanently misplaced all our luggage.",
        emoji = "🧳",
        promptHint = "işleri daha da sarpa sardıracak şekilde (to make matters worse)"
    )
)

val c1Topic4InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "He had a fever, his car broke down on the motorway, and ",
        optionA = "to top it all off",
        optionB = "to my mind",
        correctOption = "to top it all off",
        suffix = ", his smartphone battery died completely.",
        emoji = "🚗",
        promptHint = "hepsinin üstüne tüy dikercesine (to top it all off)"
    ),
    InlineChoiceItem(
        prefix = "We negotiated for five consecutive weeks, ran three audits, and ",
        optionA = "to cut a long story short",
        optionB = "not to mention",
        correctOption = "to cut a long story short",
        suffix = ", the deal collapsed entirely.",
        emoji = "📑",
        promptHint = "sadede gelirsek / özetle (to cut a long story short)"
    ),
    InlineChoiceItem(
        prefix = "The candidate's performance during the televised political debate was embarrassing, ",
        optionA = "to say the least",
        optionB = "to be fair",
        correctOption = "to say the least",
        suffix = ".",
        emoji = "🎭",
        promptHint = "en hafif ifadeyle / az bile kalır (to say the least)"
    ),
    InlineChoiceItem(
        prefix = "Many tech entrepreneurs made their fortunes online at a young age; ",
        optionA = "to give but one example",
        optionB = "to put it in context",
        correctOption = "to give but one example",
        suffix = ", consider the founder of that messaging app.",
        emoji = "💡",
        promptHint = "sadece tek bir örnek vermek gerekirse (to give but one example)"
    ),
    InlineChoiceItem(
        prefix = "The island faces severe environmental challenges, such as coastal erosion, plastic pollution, and illegal logging, ",
        optionA = "to name but a few",
        optionB = "to put it another way",
        correctOption = "to name but a few",
        suffix = ".",
        emoji = "🌴",
        promptHint = "sadece birkaçını saymak gerekirse (to name but a few)"
    ),
    InlineChoiceItem(
        prefix = "",
        optionA = "To my surprise",
        optionB = "To put it mildly",
        correctOption = "To my surprise",
        suffix = ", the municipal council voted unanimously to preserve the ancient pine forest.",
        emoji = "🌲",
        promptHint = "Beni şaşırtacak şekilde (To my surprise)"
    ),
    InlineChoiceItem(
        prefix = "",
        optionA = "To put it in context",
        optionB = "To make matters worse",
        correctOption = "To put it in context",
        suffix = ", that historical treaty was signed during an era when cross-border travel was strictly regulated.",
        emoji = "📜",
        promptHint = "Bağlamına oturtmak gerekirse (To put it in context)"
    ),
    InlineChoiceItem(
        prefix = "",
        optionA = "Not to put too fine a point on it",
        optionB = "To name but a few",
        correctOption = "Not to put too fine a point on it",
        suffix = ", the executive committee has completely lost confidence in your leadership.",
        emoji = "👔",
        promptHint = "Açıkça söylemek gerekirse (Not to put too fine a point on it)"
    ),
    InlineChoiceItem(
        prefix = "He lost his house keys and, ",
        optionA = "to add insult to injury",
        optionB = "to my mind",
        correctOption = "to add insult to injury",
        suffix = ", the landlord charged him an exorbitant replacement fee.",
        emoji = "🔑",
        promptHint = "tuz biber ekercesine (to add insult to injury)"
    ),
    InlineChoiceItem(
        prefix = "",
        optionA = "To be precise",
        optionB = "To cut a long story short",
        correctOption = "To be precise",
        suffix = ", the flight leaves tomorrow morning at 06:45 sharp.",
        emoji = "✈️",
        promptHint = "Tam olarak söylemek gerekirse (To be precise)"
    )
)

val c1Topic4TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "c1_t04_t1_q1",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "To rephrase an intricate or poorly understood statement using alternate vocabulary is _____.",
        optionA = "to put it another way",
        optionB = "to top it all off",
        optionC = "to make matters worse",
        optionD = "to say the least",
        correctOption = "A",
        explanation = "'To put it another way', karmaşık bir fikri farklı kelimelerle 'başka bir deyişle' yeniden ifade etmek için kullanılır.",
        illustrationEmoji = "🔄"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t1_q2",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "To articulate a concept in an uncomplicated, fundamental manner without jargon is _____.",
        optionA = "to put it in simple terms",
        optionB = "to add insult to injury",
        optionC = "to name but a few",
        optionD = "to be precise",
        correctOption = "A",
        explanation = "'To put it in simple terms', teknik terimlerden uzak kalarak 'en basit / yalın tabirle' anlatmak anlamına gelir.",
        illustrationEmoji = "💡"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t1_q3",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "To supply historical background circumstances to facilitate comprehensive understanding is _____.",
        optionA = "to put it in context",
        optionB = "to cut a long story short",
        optionC = "to make matters worse",
        optionD = "to put it bluntly",
        correctOption = "A",
        explanation = "'To put it in context', konunun daha iyi kavranması için 'durumu yerine/bağlamına oturtmak' demektir.",
        illustrationEmoji = "📜"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t1_q4",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "A phrase utilized to present exact, mathematically rigorous, or specific information is _____.",
        optionA = "to be precise",
        optionB = "to my mind",
        optionC = "to put it mildly",
        optionD = "to top it all off",
        correctOption = "A",
        explanation = "'To be precise', tam ve kesin bir rakam veya veri sunarken 'tam olarak söylemek gerekirse' anlamında kullanılır.",
        illustrationEmoji = "🎯"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t1_q5",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "A formal synonym indicating personal perspective and reasoned conviction is _____.",
        optionA = "to my mind",
        optionB = "to be fair",
        optionC = "to add insult to injury",
        optionD = "to say the least",
        correctOption = "A",
        explanation = "'To my mind', kişisel görüşü veya kanaati bildirirken 'bana göre / kanaatimce' anlamında kullanılır.",
        illustrationEmoji = "🧠"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t1_q6",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "To introduce an equitable, objective concession that tempers harsh criticism is _____.",
        optionA = "to be fair",
        optionB = "to put it bluntly",
        optionC = "not to mention",
        optionD = "to give but one example",
        correctOption = "A",
        explanation = "'To be fair', eleştiriyi dengeleyip hakkını teslim etmek için 'yiğidi öldür hakkını yeme / adil olmak gerekirse' anlamında kullanılır.",
        illustrationEmoji = "⚖️"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t1_q7",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "Used ironically when an understated description fails to convey the sheer gravity of a grim reality is _____.",
        optionA = "to put it mildly",
        optionB = "to be precise",
        optionC = "to my surprise",
        optionD = "to cut a long story short",
        correctOption = "A",
        explanation = "'To put it mildly', gerçeğin ifade edilenden çok daha vahim olduğunu vurgulamak için 'en hafif tabirle' şeklinde kullanılır.",
        illustrationEmoji = "😅"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t1_q8",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "To speak with unvarnished, direct, and uncompromising honesty without softening words is _____.",
        optionA = "to put it bluntly",
        optionB = "to be fair",
        optionC = "to put it in context",
        optionD = "to name but a few",
        correctOption = "A",
        explanation = "'To put it bluntly', sözü dolandırmadan ve yumuşatmadan 'dobra dobra / açıkça söylemek gerekirse' demektir.",
        illustrationEmoji = "🎯"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t1_q9",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "An idiom identical to speaking with ruthless candor without euphemistic softening is _____.",
        optionA = "not to put too fine a point on it",
        optionB = "to put it in simple terms",
        optionC = "to say the least",
        optionD = "to top it all off",
        correctOption = "A",
        explanation = "'Not to put too fine a point on it', sözü eğip bükmeden açık konuşmak gerektiğini belirten deyimsel bir kalıptır.",
        illustrationEmoji = "🗣️"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t1_q10",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "To append supplementary details or introduce an additional aggravating circumstance is _____.",
        optionA = "not to mention",
        optionB = "to be precise",
        optionC = "to put it in context",
        optionD = "to cut a long story short",
        correctOption = "A",
        explanation = "'Not to mention', genellikle olumsuz bir unsuru daha eklerken 'şöyle dursun / bir de üstüne / cabası' anlamında kullanılır.",
        illustrationEmoji = "➕"
    )
)

val c1Topic4TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "c1_t04_t2_q1",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "To introduce an extra offensive or damaging slight that compounds an existing injustice is _____.",
        optionA = "to add insult to injury",
        optionB = "to put it in simple terms",
        optionC = "to be fair",
        optionD = "to give but one example",
        correctOption = "A",
        explanation = "'To add insult to injury', kötü bir durumu daha da yaralayıcı kılmak, 'tuz biber ekmek' anlamında kullanılır.",
        illustrationEmoji = "🩹"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t2_q2",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "To announce a subsequent development that exacerbates an already problematic complication is _____.",
        optionA = "to make matters worse",
        optionB = "to be precise",
        optionC = "to put it another way",
        optionD = "to name but a few",
        correctOption = "A",
        explanation = "'To make matters worse', var olan bir sorunun üstüne yeni bir dert eklenirken 'işleri daha da sarpa sardıracak şekilde' anlamında kullanılır.",
        illustrationEmoji = "🌧️"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t2_q3",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "To append a final, cumulative calamity or dramatic climax to an unfortunate sequence is _____.",
        optionA = "to top it all off",
        optionB = "to my mind",
        optionC = "to put it in context",
        optionD = "to be fair",
        correctOption = "A",
        explanation = "'To top it all off', talihsizliklerin üstüne 'tüy dikercesine / bardağı taşıran son damla olarak' ifadesidir.",
        illustrationEmoji = "🎩"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t2_q4",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "To bypass redundant narrative details and provide an immediate summary of the final outcome is _____.",
        optionA = "to cut a long story short",
        optionB = "to add insult to injury",
        optionC = "to put it mildly",
        optionD = "not to mention",
        correctOption = "A",
        explanation = "'To cut a long story short', ayrıntıları atlayarak 'uzun lafın kısası / özetle' sonucunu söylemek için kullanılır.",
        illustrationEmoji = "✂️"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t2_q5",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "Used as an emphatic postposition noting that the preceding assertion is a vast understatement is _____.",
        optionA = "to say the least",
        optionB = "to be precise",
        optionC = "to my mind",
        optionD = "to give but one example",
        correctOption = "A",
        explanation = "'To say the least', durumun söylenenin çok ötesinde olduğunu belirten 'en hafif ifadeyle / az bile kalır' kalıbıdır.",
        illustrationEmoji = "🎭"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t2_q6",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "To present an isolated individual case as representative of a broader category is _____.",
        optionA = "to give but one example",
        optionB = "to cut a long story short",
        optionC = "to make matters worse",
        optionD = "to put it bluntly",
        correctOption = "A",
        explanation = "'To give but one example', genel bir kural veya durum için 'sadece tek bir örnek vermek gerekirse' ifadesidir.",
        illustrationEmoji = "☝️"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t2_q7",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "A concluding formula appended following an abbreviated selection of representative items is _____.",
        optionA = "to name but a few",
        optionB = "to top it all off",
        optionC = "to be fair",
        optionD = "to be precise",
        correctOption = "A",
        explanation = "'To name but a few', örnekleri sıraladıktan sonra 'sadece birkaçını saymak gerekirse' anlamında kullanılır.",
        illustrationEmoji = "📋"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t2_q8",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "To highlight a development that defied prior expectations or surprised the speaker is _____.",
        optionA = "to my surprise",
        optionB = "to put it bluntly",
        optionC = "to say the least",
        optionD = "not to mention",
        correctOption = "A",
        explanation = "'To my surprise', beklenmedik bir gelişmeyi 'beni şaşırtacak şekilde / hayretime rağmen' diye sunar.",
        illustrationEmoji = "😲"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t2_q9",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "When you want to state that a house cost $450,250 down to the exact dollar, you say _____.",
        optionA = "to be precise",
        optionB = "to put it mildly",
        optionC = "to top it all off",
        optionD = "to make matters worse",
        correctOption = "A",
        explanation = "Tam kuruşu kuruşuna kesin meblağı belirtirken 'to be precise' (tam olarak söylemek gerekirse) kullanılır.",
        illustrationEmoji = "🎯"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t2_q10",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "When you point out that an employee was late, incompetent, and had poor hygiene, you use _____ to connect the final point.",
        optionA = "not to mention",
        optionB = "to cut a long story short",
        optionC = "to be fair",
        optionD = "to be precise",
        correctOption = "A",
        explanation = "Listelenen olumsuzlukların üstüne yeni ve ağır bir detay eklerken 'not to mention' (şöyle dursun / cabası) kullanılır.",
        illustrationEmoji = "➕"
    )
)

val c1Topic4TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "c1_t04_t3_q1",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "We'd already had many setbacks, then, ______, the system crashed just before the deadline.",
        optionA = "to put it bluntly",
        optionB = "to top it all off",
        optionC = "to name but a few",
        optionD = "not to put too fine a point on it",
        correctOption = "B",
        explanation = "Birçok aksilik yaşandıktan sonra son darbe olarak sistemin çökmesi 'hepsinin üstüne tüy dikercesine' (to top it all off) kalıbıyla ifade edilir.",
        illustrationEmoji = "🎩"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t3_q2",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "______, these figures reflect an exceptional period in the company's history.",
        optionA = "To give but one example",
        optionB = "To put it another way",
        optionC = "To put it in context",
        optionD = "To my surprise",
        correctOption = "C",
        explanation = "Rakamların doğru anlaşılması için tarihsel arka planı sunarken 'To put it in context' (Bağlamına oturtmak gerekirse) kullanılır.",
        illustrationEmoji = "📜"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t3_q3",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "The working conditions were challenging, ______; I'm not surprised he resigned.",
        optionA = "to say the least",
        optionB = "to be precise",
        optionC = "to give but one example",
        optionD = "not to mention",
        correctOption = "A",
        explanation = "Çalışma koşullarının çok ağır olduğunu alçakgönüllü bir ifadeyle pekiştirirken 'to say the least' (en hafif ifadeyle) kullanılır.",
        illustrationEmoji = "🎭"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t3_q4",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "Tom's future at the firm looks uncertain; ______, he has been given a final warning.",
        optionA = "to name but a few",
        optionB = "to put it another way",
        optionC = "to give but one example",
        optionD = "to say the least",
        correctOption = "B",
        explanation = "Önceki cümleyi daha açık bir dille özetleyerek 'başka bir deyişle' (to put it another way) son uyarıyı aldığını belirtir.",
        illustrationEmoji = "🔄"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t3_q5",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "Sara has many hobbies—reading, painting, and hiking, ______.",
        optionA = "not to mention",
        optionB = "put it mildly",
        optionC = "to name but a few",
        optionD = "not to put too fine a point on it",
        correctOption = "C",
        explanation = "Örnek hobiler sıralandıktan sonra listenin devamı olduğunu belirtmek için 'to name but a few' (sadece birkaçını saymak gerekirse) kullanılır.",
        illustrationEmoji = "📋"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t3_q6",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "The whole project was a disaster, then, ______, our team leader was sick.",
        optionA = "not to mention",
        optionB = "to put it bluntly",
        optionC = "to add insult to injury",
        optionD = "to be fair",
        correctOption = "C",
        explanation = "Felaketle sonuçlanan bir projede ekip liderinin de hastalanması 'tuz biber ekmek / yetmezmiş gibi' (to add insult to injury) anlamı taşır.",
        illustrationEmoji = "🩹"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t3_q7",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "The response from management was inadequate, ______.",
        optionA = "to give but one example",
        optionB = "to put it mildly",
        optionC = "to name but a few",
        optionD = "not to mention",
        correctOption = "B",
        explanation = "Yönetimin cevabının yetersizden çok daha kötü olduğunu ima eden 'en hafif tabirle' (to put it mildly) kalıbı kullanılır.",
        illustrationEmoji = "😅"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t3_q8",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "He supports many charities; ______ he runs a bake sale to raise money for the hospital every year.",
        optionA = "to put it bluntly",
        optionB = "to put it mildly",
        optionC = "to add insult to injury",
        optionD = "to give but one example",
        correctOption = "D",
        explanation = "Birçok hayır kurumunu desteklediğine dair tek ve somut bir kanıt sunarken 'to give but one example' (tek bir örnek vermek gerekirse) kullanılır.",
        illustrationEmoji = "☝️"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t3_q9",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "The whole mishap cost us a lot of money, £2596.00, ______.",
        optionA = "to give but one example",
        optionB = "to say the least",
        optionC = "to be fair",
        optionD = "to be precise",
        correctOption = "D",
        explanation = "Tam para tutarını küsuratıyla verdikten sonra 'tam olarak söylemek gerekirse' (to be precise) kullanılır.",
        illustrationEmoji = "🎯"
    ),
    Grade8TestQuestion(
        id = "c1_t04_t3_q10",
        unitTitle = "C1 Topic 4: Idiomatic infinitive phrases",
        questionText = "______, learning a new skill is never a waste of time.",
        optionA = "To my mind",
        optionB = "To my surprise",
        optionC = "To top it all off",
        optionD = "To make matters worse",
        correctOption = "A",
        explanation = "Kişisel görüş bildirirken 'Bana göre / kanaatimce' anlamında cümlenin başında 'To my mind' kullanılır.",
        illustrationEmoji = "🧠"
    )
)

