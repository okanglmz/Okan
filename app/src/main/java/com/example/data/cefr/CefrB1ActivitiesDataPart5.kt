package com.example.data.cefr

import com.example.data.model.BlankFillItem
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.InlineChoiceItem

// ============================================================================
// B1 Topic 17: Age and life stages
// ============================================================================

val b1Topic17BlankFill1WordBank = listOf(
    "adulthood", "baby", "childhood", "elderly", "middle-aged",
    "pensioner", "preteen", "senior citizen", "toddler", "young adult"
)

val b1Topic17BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1_t17_bf1_1",
        label = "1.",
        beforeBlank = "The crying ",
        afterBlank = " woke up three times during the night needing warm milk.",
        correctAnswer = "baby",
        hintTr = "bebek (1 yaş altı)",
        emoji = "👶"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf1_2",
        label = "2.",
        beforeBlank = "A curious ",
        afterBlank = " bumped into the sofa while learning to walk on his own feet.",
        correctAnswer = "toddler",
        hintTr = "yürümeye yeni başlayan çocuk (1-3 yaş)",
        emoji = "🧒"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf1_3",
        label = "3.",
        beforeBlank = "At age eleven, my daughter is an energetic ",
        afterBlank = " who is passionate about playing the violin.",
        correctAnswer = "preteen",
        hintTr = "ergenlik öncesi çocuk (10-12 yaş)",
        emoji = "👧"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf1_4",
        label = "4.",
        beforeBlank = "Many university students in their twenties belong to the ",
        afterBlank = " demographic.",
        correctAnswer = "young adult",
        hintTr = "genç yetişkin (18-25 yaş)",
        emoji = "🧑‍🎓"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf1_5",
        label = "5.",
        beforeBlank = "A ",
        afterBlank = " manager usually possesses decades of professional workplace experience.",
        correctAnswer = "middle-aged",
        hintTr = "orta yaşlı (45-65 yaş)",
        emoji = "🧑‍💼"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf1_6",
        label = "6.",
        beforeBlank = "My seventy-year-old uncle is a retired ",
        afterBlank = " who enjoys spending his mornings fishing.",
        correctAnswer = "pensioner",
        hintTr = "emekli / emekli maaşı alan",
        emoji = "🧓"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf1_7",
        label = "7.",
        beforeBlank = "A polite passenger offered his seat on the underground to an ",
        afterBlank = " lady carrying a walking stick.",
        correctAnswer = "elderly",
        hintTr = "yaşlı",
        emoji = "👵"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf1_8",
        label = "8.",
        beforeBlank = "Special museum discounts and travel cards are available for any local ",
        afterBlank = " over age sixty-five.",
        correctAnswer = "senior citizen",
        hintTr = "kıdemli vatandaş / yaşlı",
        emoji = "👴"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf1_9",
        label = "9.",
        beforeBlank = "He spent his entire ",
        afterBlank = " running barefoot in a quiet coastal fishing village.",
        correctAnswer = "childhood",
        hintTr = "çocukluk evresi",
        emoji = "🪁"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf1_10",
        label = "10.",
        beforeBlank = "Taking full financial responsibility for yourself and your family is an essential milestone of ",
        afterBlank = ".",
        correctAnswer = "adulthood",
        hintTr = "yetişkinlik dönemi",
        emoji = "🏢"
    )
)

val b1Topic17BlankFill2WordBank = listOf(
    "adolescents", "early 20s", "in your 30s", "late 20s", "mid 20s",
    "retired", "teenage years", "teenager", "working life", "young adult"
)

val b1Topic17BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1_t17_bf2_1",
        label = "1.",
        beforeBlank = "A fifteen-year-old ",
        afterBlank = " often seeks greater independence from parental supervision.",
        correctAnswer = "teenager",
        hintTr = "ergen / genç (13-19 yaş)",
        emoji = "🧑"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf2_2",
        label = "2.",
        beforeBlank = "Youth organizations host after-school clubs specifically designed to help troubled ",
        afterBlank = ".",
        correctAnswer = "adolescents",
        hintTr = "ergenler / delikanlılar",
        emoji = "🧑‍🦱"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf2_3",
        label = "3.",
        beforeBlank = "She graduated from college at age twenty-one, standing right in her ",
        afterBlank = ".",
        correctAnswer = "early 20s",
        hintTr = "20'lerinin başında (20-23 yaş)",
        emoji = "🌱"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf2_4",
        label = "4.",
        beforeBlank = "He was twenty-five years old, right in his ",
        afterBlank = ", when he moved overseas to teach.",
        correctAnswer = "mid 20s",
        hintTr = "20'lerinin ortasında (24-26 yaş)",
        emoji = "🌿"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf2_5",
        label = "5.",
        beforeBlank = "She bought her first apartment at twenty-nine, right at the end of her ",
        afterBlank = ".",
        correctAnswer = "late 20s",
        hintTr = "20'lerinin sonunda (27-29 yaş)",
        emoji = "🌳"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf2_6",
        label = "6.",
        beforeBlank = "Being ",
        afterBlank = " means you have crossed past your twenties and are approaching mid-career maturity.",
        correctAnswer = "in your 30s",
        hintTr = "30'lu yaşlarında olmak",
        emoji = "🗓️"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf2_7",
        label = "7.",
        beforeBlank = "My grandparents are fully ",
        afterBlank = " and spend their free months traveling in a camper van.",
        correctAnswer = "retired",
        hintTr = "emekli olmuş",
        emoji = "🏖️"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf2_8",
        label = "8.",
        beforeBlank = "Most people look back on their high school ",
        afterBlank = " as a period of intense discovery and growth.",
        correctAnswer = "teenage years",
        hintTr = "ergenlik / gençlik yılları",
        emoji = "🎒"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf2_9",
        label = "9.",
        beforeBlank = "He spent forty years of his ",
        afterBlank = " designing bridges as a certified civil engineer.",
        correctAnswer = "working life",
        hintTr = "çalışma / meslek hayatı",
        emoji = "💼"
    ),
    BlankFillItem(
        id = "cefr_b1_t17_bf2_10",
        label = "10.",
        beforeBlank = "An independent ",
        afterBlank = " often balances part-time work alongside university courses.",
        correctAnswer = "young adult",
        hintTr = "genç yetişkin (18-25 yaş)",
        emoji = "🧑‍🎓"
    )
)

val b1Topic17InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "1. The two-year-old ",
        optionA = "toddler",
        optionB = "pensioner",
        correctOption = "toddler",
        suffix = " took a few unsteady steps across the rug before tumbling over.",
        emoji = "🧒",
        promptHint = "1-3 yaş arası yeni yürüyen çocuk: 'toddler'."
    ),
    InlineChoiceItem(
        prefix = "2. At twenty-one, she left home as an independent ",
        optionA = "young adult",
        optionB = "baby",
        correctOption = "young adult",
        suffix = " to start her first corporate job.",
        emoji = "🧑‍🎓",
        promptHint = "18-25 yaş arası bağımsız genç: 'young adult'."
    ),
    InlineChoiceItem(
        prefix = "3. He is fifty-two years old, so he is currently a ",
        optionA = "middle-aged",
        optionB = "toddler",
        correctOption = "middle-aged",
        suffix = " man with two grown children.",
        emoji = "🧑‍💼",
        promptHint = "45-65 yaş arası yetişkin: 'middle-aged'."
    ),
    InlineChoiceItem(
        prefix = "4. My grandfather worked forty years at the railway and is now a ",
        optionA = "pensioner",
        optionB = "preteen",
        correctOption = "pensioner",
        suffix = " living by the coast.",
        emoji = "🧓",
        promptHint = "Emekli maaşı alan emekli kişi: 'pensioner'."
    ),
    InlineChoiceItem(
        prefix = "5. Volunteers at the community center offer assistance when an ",
        optionA = "elderly person",
        optionB = "adolescent",
        correctOption = "elderly person",
        suffix = " needs support with heavy bags.",
        emoji = "👵",
        promptHint = "İleri yaştaki yaşlı kimse: 'elderly person'."
    ),
    InlineChoiceItem(
        prefix = "6. He has very fond memories of his rural ",
        optionA = "childhood",
        optionB = "working life",
        correctOption = "childhood",
        suffix = ", playing in apple orchards and climbing trees.",
        emoji = "🪁",
        promptHint = "Çocukluk dönemi: 'childhood'."
    ),
    InlineChoiceItem(
        prefix = "7. Young people experience rapid physical and emotional development during their ",
        optionA = "teenage years",
        optionB = "baby",
        correctOption = "teenage years",
        suffix = ".",
        emoji = "🎒",
        promptHint = "13-19 yaş arasındaki dönem: 'teenage years'."
    ),
    InlineChoiceItem(
        prefix = "8. Paying taxes, managing rent, and handling monthly bills are standard responsibilities of ",
        optionA = "adulthood",
        optionB = "childhood",
        correctOption = "adulthood",
        suffix = ".",
        emoji = "🏢",
        promptHint = "Yetişkinlik hayatı: 'adulthood'."
    ),
    InlineChoiceItem(
        prefix = "9. She is twenty-two years old, which means she is still in her ",
        optionA = "early 20s",
        optionB = "late 20s",
        correctOption = "early 20s",
        suffix = ".",
        emoji = "🌱",
        promptHint = "20-23 yaş aralığı: 'early 20s'."
    ),
    InlineChoiceItem(
        prefix = "10. The newborn ",
        optionA = "baby",
        optionB = "teenager",
        correctOption = "baby",
        suffix = " slept peacefully wrapped in a soft woollen blanket.",
        emoji = "👶",
        promptHint = "Yeni doğmuş bebek: 'baby'."
    )
)

val b1Topic17InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "1. Her eleven-year-old ",
        optionA = "preteen",
        optionB = "middle-aged",
        correctOption = "preteen",
        suffix = " daughter is too old for cartoons but not yet a teenager.",
        emoji = "👧",
        promptHint = "10-12 yaş arası çocuk: 'preteen'."
    ),
    InlineChoiceItem(
        prefix = "2. Secondary schools organize specialized counseling programs aimed at supporting ",
        optionA = "adolescents",
        optionB = "toddlers",
        correctOption = "adolescents",
        suffix = ".",
        emoji = "🧑‍🦱",
        promptHint = "Ergenlik çağındaki gençler (resmi terim): 'adolescents'."
    ),
    InlineChoiceItem(
        prefix = "3. He bought his first house at the age of twenty-eight, right in his ",
        optionA = "late 20s",
        optionB = "early 20s",
        correctOption = "late 20s",
        suffix = ".",
        emoji = "🌳",
        promptHint = "27-29 yaş aralığı: 'late 20s'."
    ),
    InlineChoiceItem(
        prefix = "4. Many municipal buses offer discounted or free travel passes exclusively to ",
        optionA = "senior citizens",
        optionB = "preteens",
        correctOption = "senior citizens",
        suffix = ".",
        emoji = "👴",
        promptHint = "65 yaş üstü kıdemli vatandaşlar: 'senior citizens'."
    ),
    InlineChoiceItem(
        prefix = "5. After forty-five dedicated years, she retired and ended a fulfilling ",
        optionA = "working life",
        optionB = "childhood",
        correctOption = "working life",
        suffix = ".",
        emoji = "💼",
        promptHint = "Mesleki çalışma hayatı: 'working life'."
    ),
    InlineChoiceItem(
        prefix = "6. He celebrated his twenty-fifth birthday last week, putting him right in his ",
        optionA = "mid 20s",
        optionB = "early 20s",
        correctOption = "mid 20s",
        suffix = ".",
        emoji = "🌿",
        promptHint = "24-26 yaş aralığı: 'mid 20s'."
    ),
    InlineChoiceItem(
        prefix = "7. A fourteen-year-old ",
        optionA = "teenager",
        optionB = "senior citizen",
        correctOption = "teenager",
        suffix = " often spends hours chatting with classmates online.",
        emoji = "🧑",
        promptHint = "13-19 yaş arası ergen: 'teenager'."
    ),
    InlineChoiceItem(
        prefix = "8. The ",
        optionA = "retired",
        optionB = "preteen",
        correctOption = "retired",
        suffix = " teacher decided to spend his free time tending his garden and traveling.",
        emoji = "🏖️",
        promptHint = "Emekliye ayrılmış kişi: 'retired'."
    ),
    InlineChoiceItem(
        prefix = "9. A person between twenty and twenty-nine years of age is generally described as being in their ",
        optionA = "20s",
        optionB = "teenage years",
        correctOption = "20s",
        suffix = ".",
        emoji = "🗓️",
        promptHint = "20-29 yaş arası: 'in their 20s'."
    ),
    InlineChoiceItem(
        prefix = "10. A seven-year-old ",
        optionA = "child",
        optionB = "toddler",
        correctOption = "child",
        suffix = " loves drawing animals with colored crayons in primary school.",
        emoji = "👦",
        promptHint = "3-12 yaş arası çocuk: 'child'."
    )
)

val b1Topic17TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t17_q1_1",
        unitTitle = "Age and life stages",
        questionText = "1. A child who has recently learned to walk, typically between one and three years old, is a ______.",
        optionA = "toddler",
        optionB = "preteen",
        optionC = "pensioner",
        optionD = "young adult",
        correctOption = "A",
        explanation = "1 ile 3 yaş arasında yeni yürümeye başlayan çocuk: 'toddler'.",
        illustrationEmoji = "🧒"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q1_2",
        unitTitle = "Age and life stages",
        questionText = "2. A polite and respectful term frequently utilized on transport and public services for an older person is a ______.",
        optionA = "senior citizen",
        optionB = "toddler",
        optionC = "preteen",
        optionD = "adolescent",
        correctOption = "A",
        explanation = "Toplu taşımada ve resmi kurumlarda yaşlılar için kullanılan nazik ifade: 'senior citizen'.",
        illustrationEmoji = "👴"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q1_3",
        unitTitle = "Age and life stages",
        questionText = "3. The life stage spanning from age thirteen through nineteen is referred to as the ______.",
        optionA = "teenage years",
        optionB = "working life",
        optionC = "childhood",
        optionD = "adulthood",
        correctOption = "A",
        explanation = "13 ile 19 yaş arasındaki gençlik/ergenlik dönemi: 'teenage years'.",
        illustrationEmoji = "🎒"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q1_4",
        unitTitle = "Age and life stages",
        questionText = "4. A person who has permanently ceased employment due to reaching retirement age is ______.",
        optionA = "retired",
        optionB = "middle-aged",
        optionC = "adolescent",
        optionD = "preteen",
        correctOption = "A",
        explanation = "Yaş haddinden veya çalışma süresinden dolayı işi bırakmış kimse: 'retired' (emekli).",
        illustrationEmoji = "🏖️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q1_5",
        unitTitle = "Age and life stages",
        questionText = "5. An individual who is approximately twenty-four to twenty-six years old is in their ______.",
        optionA = "mid 20s",
        optionB = "early 20s",
        optionC = "late 20s",
        optionD = "30s",
        correctOption = "A",
        explanation = "24-26 yaş aralığında olan biri 20'lerinin ortasındadır: 'in their mid 20s'.",
        illustrationEmoji = "🌿"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q1_6",
        unitTitle = "Age and life stages",
        questionText = "6. A more formal sociological term for a youth transitioning from puberty toward full maturity is an ______.",
        optionA = "adolescent",
        optionB = "toddler",
        optionC = "pensioner",
        optionD = "baby",
        correctOption = "A",
        explanation = "Ergenlikten yetişkinliğe adım atan genç için resmi ve akademik terim: 'adolescent'.",
        illustrationEmoji = "🧑‍🦱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q1_7",
        unitTitle = "Age and life stages",
        questionText = "7. A child who is ten, eleven, or twelve years old, on the verge of turning thirteen, is a ______.",
        optionA = "preteen",
        optionB = "toddler",
        optionC = "senior citizen",
        optionD = "pensioner",
        correctOption = "A",
        explanation = "10 ile 12 yaş arasındaki ergenlik öncesi çocuk: 'preteen'.",
        illustrationEmoji = "👧"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q1_8",
        unitTitle = "Age and life stages",
        questionText = "8. The entire period of life during which an individual holds occupations, builds a career, and earns income is their ______.",
        optionA = "working life",
        optionB = "childhood",
        optionC = "teenage years",
        optionD = "toddler",
        correctOption = "A",
        explanation = "Kişinin meslek sahibi olup çalıştığı hayat dönemi: 'working life'.",
        illustrationEmoji = "💼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q1_9",
        unitTitle = "Age and life stages",
        questionText = "9. A mature adult who falls into the general bracket between forty-five and sixty-five years old is ______.",
        optionA = "middle-aged",
        optionB = "a young adult",
        optionC = "an adolescent",
        optionD = "a toddler",
        correctOption = "A",
        explanation = "45 ile 65 yaş arasındaki yetişkin: 'middle-aged' (orta yaşlı).",
        illustrationEmoji = "🧑‍💼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q1_10",
        unitTitle = "Age and life stages",
        questionText = "10. The earliest developmental stage of a human being, specifically under twelve months of age, is a ______.",
        optionA = "baby",
        optionB = "child",
        optionC = "preteen",
        optionD = "teen",
        correctOption = "A",
        explanation = "Henüz bir yaşını doldurmamış en küçük insan evresi: 'baby'.",
        illustrationEmoji = "👶"
    )
)

val b1Topic17TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t17_q2_1",
        unitTitle = "Age and life stages",
        questionText = "1. In British English, a retired person receiving a state retirement allowance is commonly called a ______.",
        optionA = "pensioner",
        optionB = "preteen",
        optionC = "young adult",
        optionD = "toddler",
        correctOption = "A",
        explanation = "İngiliz İngilizcesinde emekli maaşı alan emekli kişiye 'pensioner' denir.",
        illustrationEmoji = "🧓"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q2_2",
        unitTitle = "Age and life stages",
        questionText = "2. The developmental chapter of human life experienced as an infant and young school pupil is ______.",
        optionA = "childhood",
        optionB = "adulthood",
        optionC = "working life",
        optionD = "retirement",
        correctOption = "A",
        explanation = "Bebeklikten ergenliğe kadar süren çocukluk çağı: 'childhood'.",
        illustrationEmoji = "🪁"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q2_3",
        unitTitle = "Age and life stages",
        questionText = "3. A person aged between eighteen and twenty-five who is beginning higher education or employment is a ______.",
        optionA = "young adult",
        optionB = "toddler",
        optionC = "pensioner",
        optionD = "senior citizen",
        correctOption = "A",
        explanation = "18-25 yaş arasındaki genç yetişkin: 'young adult'.",
        illustrationEmoji = "🧑‍🎓"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q2_4",
        unitTitle = "Age and life stages",
        questionText = "4. If someone has just celebrated their twenty-first or twenty-second birthday, they are in their ______.",
        optionA = "early 20s",
        optionB = "late 20s",
        optionC = "mid 20s",
        optionD = "30s",
        correctOption = "A",
        explanation = "20, 21, 22 veya 23 yaşları 20'lerinin başıdır: 'in their early 20s'.",
        illustrationEmoji = "🌱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q2_5",
        unitTitle = "Age and life stages",
        questionText = "5. The life period characterized by adult responsibilities, legal maturity, and independence is ______.",
        optionA = "adulthood",
        optionB = "childhood",
        optionC = "teenage years",
        optionD = "preteen",
        correctOption = "A",
        explanation = "Yasal erginlik ve sorumlulukların üstlenildiği yetişkinlik evresi: 'adulthood'.",
        illustrationEmoji = "🏢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q2_6",
        unitTitle = "Age and life stages",
        questionText = "6. A person aged twenty-eight or twenty-nine is considered to be in their ______.",
        optionA = "late 20s",
        optionB = "early 20s",
        optionC = "mid 20s",
        optionD = "40s",
        correctOption = "A",
        explanation = "27, 28 ve 29 yaşları yirmili yaşların sonudur: 'in their late 20s'.",
        illustrationEmoji = "🌳"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q2_7",
        unitTitle = "Age and life stages",
        questionText = "7. A boy or girl who is sixteen years old is classified as a ______.",
        optionA = "teenager",
        optionB = "toddler",
        optionC = "preteen",
        optionD = "middle-aged person",
        correctOption = "A",
        explanation = "16 yaşında olan biri 13-19 yaş grubu içerisinde bir gençtir: 'teenager'.",
        illustrationEmoji = "🧑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q2_8",
        unitTitle = "Age and life stages",
        questionText = "8. A respectful descriptor for someone who has reached an advanced stage of old age, typically seventy-five or older, is an ______.",
        optionA = "elderly person",
        optionB = "adolescent",
        optionC = "young adult",
        optionD = "preteen",
        correctOption = "A",
        explanation = "İleri yaşa gelmiş yaşlı kimseler için saygılı sıfat tamlaması: 'elderly person'.",
        illustrationEmoji = "👵"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q2_9",
        unitTitle = "Age and life stages",
        questionText = "9. A pupil attending primary school between the ages of three and twelve is best described as a ______.",
        optionA = "child",
        optionB = "pensioner",
        optionC = "senior citizen",
        optionD = "young adult",
        correctOption = "A",
        explanation = "3 ile 12 yaş arasındaki ilköğretim çağındaki çocuk: 'child'.",
        illustrationEmoji = "👦"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q2_10",
        unitTitle = "Age and life stages",
        questionText = "10. Someone who is fifty-four years old is broadly described as being in their ______.",
        optionA = "50s",
        optionB = "40s",
        optionC = "60s",
        optionD = "20s",
        correctOption = "A",
        explanation = "50-59 yaş aralığındaki kişiler için 'in their 50s' (ellili yaşlarında) ifadesi kullanılır.",
        illustrationEmoji = "🗓️"
    )
)

val b1Topic17TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t17_q3_1",
        unitTitle = "Age and life stages",
        questionText = "1. Sam is a spoilt ______ who cries when he doesn't get his way.",
        optionA = "old person",
        optionB = "child",
        optionC = "pensioner",
        optionD = "childhood",
        correctOption = "B",
        explanation = "İstediği olmayınca ağlayan şımarık bir çocuk: 'spoilt child'.",
        illustrationEmoji = "👦"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q3_2",
        unitTitle = "Age and life stages",
        questionText = "2. Gary retired last year and is still getting used to being a ______.",
        optionA = "old person",
        optionB = "adolescent",
        optionC = "pensioner",
        optionD = "pre-teen",
        correctOption = "C",
        explanation = "Geçen yıl emekli olup emekli maaşı alan bir emekliye dönüşmek: 'being a pensioner'.",
        illustrationEmoji = "🧓"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q3_3",
        unitTitle = "Age and life stages",
        questionText = "3. Most of the ______ at my high school plan on going to university after they graduate.",
        optionA = "old people",
        optionB = "pensioners",
        optionC = "babies",
        optionD = "teens",
        correctOption = "D",
        explanation = "Lisedeki gençler için kullanılan kısaltma: 'teens' (teenagers).",
        illustrationEmoji = "🧑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q3_4",
        unitTitle = "Age and life stages",
        questionText = "4. Alice is in her ______, so she'll be able to retire in less than ten years.",
        optionA = "late fifties",
        optionB = "childhood",
        optionC = "early twenties",
        optionD = "old age",
        correctOption = "A",
        explanation = "On yıldan daha kısa süre içinde emekli olabilecek yaş: 'late fifties' (elli yaşlarının sonu).",
        illustrationEmoji = "🗓️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q3_5",
        unitTitle = "Age and life stages",
        questionText = "5. I'm looking forward to my ______ when I shall have more time to travel.",
        optionA = "senior citizen",
        optionB = "childhood",
        optionC = "retirement",
        optionD = "adulthood",
        correctOption = "C",
        explanation = "Gezmeye daha çok vakit kalacak olan emeklilik dönemi: 'retirement'.",
        illustrationEmoji = "🏖️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q3_6",
        unitTitle = "Age and life stages",
        questionText = "6. Joe has just started his first job and is enjoying ______.",
        optionA = "working life",
        optionB = "retirement",
        optionC = "childhood",
        optionD = "senior citizen",
        correctOption = "A",
        explanation = "İlk işine başlayarak adım atılan mesleki çalışma hayatı: 'working life'.",
        illustrationEmoji = "💼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q3_7",
        unitTitle = "Age and life stages",
        questionText = "7. My sister recently had a ______, so I am now an aunt.",
        optionA = "teen",
        optionB = "pre-teen",
        optionC = "baby",
        optionD = "adolescent",
        correctOption = "C",
        explanation = "Teyze/hala olmayı sağlayan yeni doğmuş bebek: 'had a baby'.",
        illustrationEmoji = "👶"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q3_8",
        unitTitle = "Age and life stages",
        questionText = "8. The club is for ______; you have to be over 65 to join.",
        optionA = "babies",
        optionB = "teens",
        optionC = "pre-teens",
        optionD = "senior citizens",
        correctOption = "D",
        explanation = "65 yaş üstü kişilerin katılabildiği kıdemli vatandaş kulübü: 'senior citizens'.",
        illustrationEmoji = "👴"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q3_9",
        unitTitle = "Age and life stages",
        questionText = "9. I spent my ______ on a farm, so I grew up looking after animals.",
        optionA = "adolescent",
        optionB = "pensioner",
        optionC = "retirement",
        optionD = "childhood",
        correctOption = "D",
        explanation = "Çiftlikte hayvanlara bakarak büyüdüğü çocukluk dönemi: 'spent my childhood'.",
        illustrationEmoji = "🪁"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t17_q3_10",
        unitTitle = "Age and life stages",
        questionText = "10. Although Jill is in her ______, she still looks like she's 35.",
        optionA = "adulthood",
        optionB = "early forties",
        optionC = "childhood",
        optionD = "early twenties",
        correctOption = "B",
        explanation = "35 gibi görünmesine rağmen kırklı yaşlarının başında olma: 'in her early forties'.",
        illustrationEmoji = "🧑‍💼"
    )
)

// ============================================================================
// B1 Topic 18: Pollution and how to stop it
// ============================================================================

val b1Topic18BlankFill1WordBank = listOf(
    "car exhaust fumes", "damage", "destroy", "dump", "harmful",
    "landfill", "litter", "polluted", "smog", "spill"
)

val b1Topic18BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1_t18_bf1_1",
        label = "1.",
        beforeBlank = "Tourists were warned not to drop food wrappers and beverage ",
        afterBlank = " along the beach.",
        correctAnswer = "litter",
        hintTr = "çevreye saçılmış çöp",
        emoji = "🚮"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf1_2",
        label = "2.",
        beforeBlank = "Illegal operators were fined for attempting to ",
        afterBlank = " hazardous chemical containers into the ravine.",
        correctAnswer = "dump",
        hintTr = "yasa dışı dökmek / boşaltmak",
        emoji = "🚛"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf1_3",
        label = "3.",
        beforeBlank = "Truckloads of household rubbish are compacted and buried daily at the regional ",
        afterBlank = ".",
        correctAnswer = "landfill",
        hintTr = "çöp depolama alanı",
        emoji = "🚜"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf1_4",
        label = "4.",
        beforeBlank = "In congested metropolitan corridors, heavy ",
        afterBlank = " creates choking air quality at street level.",
        correctAnswer = "car exhaust fumes",
        hintTr = "araç egzoz gazları",
        emoji = "🚗"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf1_5",
        label = "5.",
        beforeBlank = "On hot, windless summer afternoons, an oppressive layer of ",
        afterBlank = " settled across the basin.",
        correctAnswer = "smog",
        hintTr = "kirli dumanlı sis",
        emoji = "🌫️"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf1_6",
        label = "6.",
        beforeBlank = "A tanker collision caused a disastrous oil ",
        afterBlank = " that blackened several miles of coastline.",
        correctAnswer = "spill",
        hintTr = "petrol sızıntısı / döküntü",
        emoji = "🛢️"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf1_7",
        label = "7.",
        beforeBlank = "Discharging untreated manufacturing sewage will render local river currents severely ",
        afterBlank = ".",
        correctAnswer = "polluted",
        hintTr = "kirli / kirlenmiş",
        emoji = "☣️"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf1_8",
        label = "8.",
        beforeBlank = "Acid rain can severely ",
        afterBlank = " ancient stone monuments and weaken forest canopies.",
        correctAnswer = "damage",
        hintTr = "hasar vermek / zarar vermek",
        emoji = "💥"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf1_9",
        label = "9.",
        beforeBlank = "Dredging the seabed can permanently ",
        afterBlank = " vulnerable undersea coral structures.",
        correctAnswer = "destroy",
        hintTr = "yok etmek / yerle bir etmek",
        emoji = "🧨"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf1_10",
        label = "10.",
        beforeBlank = "Microplastics in drinking reservoirs carry ",
        afterBlank = " effects for human and animal biology.",
        correctAnswer = "harmful",
        hintTr = "zararlı",
        emoji = "⚠️"
    )
)

val b1Topic18BlankFill2WordBank = listOf(
    "eco-friendly", "natural resources", "organic", "plastic-free", "recycle",
    "reduce", "renewable energy", "reuse", "save energy", "solar energy"
)

val b1Topic18BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1_t18_bf2_1",
        label = "1.",
        beforeBlank = "Residents are instructed to separate cardboard from food waste so processing plants can ",
        afterBlank = " it.",
        correctAnswer = "recycle",
        hintTr = "geri dönüştürmek",
        emoji = "♻️"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf2_2",
        label = "2.",
        beforeBlank = "You can easily ",
        afterBlank = " canvas tote bags for dozens of weekly grocery visits.",
        correctAnswer = "reuse",
        hintTr = "yeniden kullanmak",
        emoji = "🔄"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf2_3",
        label = "3.",
        beforeBlank = "Governments urge commuters to use public transit to ",
        afterBlank = " national carbon emissions.",
        correctAnswer = "reduce",
        hintTr = "azaltmak / kısmak",
        emoji = "📉"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf2_4",
        label = "4.",
        beforeBlank = "Installing double-glazed windows and LED bulbs is an effective way to ",
        afterBlank = " at home.",
        correctAnswer = "save energy",
        hintTr = "enerji tasarrufu yapmak",
        emoji = "💡"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf2_5",
        label = "5.",
        beforeBlank = "Unchecked deforestation depletes essential ",
        afterBlank = " that cannot easily be replaced.",
        correctAnswer = "natural resources",
        hintTr = "doğal kaynaklar",
        emoji = "🌳"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf2_6",
        label = "6.",
        beforeBlank = "Investing in ",
        afterBlank = " helps nations shift away from dirty coal-fired power stations.",
        correctAnswer = "renewable energy",
        hintTr = "yenilenebilir enerji",
        emoji = "☀️"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf2_7",
        label = "7.",
        beforeBlank = "Photovoltaic arrays absorb incoming ",
        afterBlank = " and convert it directly into residential electricity.",
        correctAnswer = "solar energy",
        hintTr = "güneş enerjisi",
        emoji = "🔆"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf2_8",
        label = "8.",
        beforeBlank = "Many health-conscious shoppers purchase certified ",
        afterBlank = " apples grown without pesticides.",
        correctAnswer = "organic",
        hintTr = "organik",
        emoji = "🍏"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf2_9",
        label = "9.",
        beforeBlank = "The hotel switched to ",
        afterBlank = " bamboo toothbrushes and paper straws to eliminate waste.",
        correctAnswer = "eco-friendly",
        hintTr = "çevre dostu",
        emoji = "🌿"
    ),
    BlankFillItem(
        id = "cefr_b1_t18_bf2_10",
        label = "10.",
        beforeBlank = "A totally ",
        afterBlank = " lifestyle avoids purchasing goods encased in cellophane or synthetic polymers.",
        correctAnswer = "plastic-free",
        hintTr = "plastiksiz / plastik içermeyen",
        emoji = "🚫"
    )
)

val b1Topic18InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "1. Volunteers spent Saturday morning picking up empty cans and ",
        optionA = "litter",
        optionB = "solar energy",
        correctOption = "litter",
        suffix = " in the public park.",
        emoji = "🚮",
        promptHint = "Parka atılmış sokak çöpleri: 'litter'."
    ),
    InlineChoiceItem(
        prefix = "2. Irresponsible industrial plants often ",
        optionA = "dump",
        optionB = "recycle",
        correctOption = "dump",
        suffix = " toxic chemical liquids into freshwater streams.",
        emoji = "🚛",
        promptHint = "Atıkları nehre yasa dışı dökmek/boşaltmak: 'dump'."
    ),
    InlineChoiceItem(
        prefix = "3. A massive oil ",
        optionA = "spill",
        optionB = "landfill",
        correctOption = "spill",
        suffix = " occurred near the shoreline, harming seabirds and marine mammals.",
        emoji = "🛢️",
        promptHint = "Denize petrol sızıntısı / döküntüsü: 'oil spill'."
    ),
    InlineChoiceItem(
        prefix = "4. Thousands of tons of household garbage are buried underground in the municipal ",
        optionA = "landfill",
        optionB = "wind power",
        correctOption = "landfill",
        suffix = ".",
        emoji = "🚜",
        promptHint = "Çöplerin gömüldüğü katı atık depolama sahası: 'landfill'."
    ),
    InlineChoiceItem(
        prefix = "5. Thick grey ",
        optionA = "smog",
        optionB = "waste",
        correctOption = "smog",
        suffix = " covered the skyline of the industrial metropolis, causing respiratory problems.",
        emoji = "🌫️",
        promptHint = "Duman ve sisten oluşan kirli hava tabakası: 'smog'."
    ),
    InlineChoiceItem(
        prefix = "6. Toxic pesticides and plastic debris can seriously ",
        optionA = "damage",
        optionB = "reduce",
        correctOption = "damage",
        suffix = " delicate woodland ecosystems.",
        emoji = "💥",
        promptHint = "Ekosistemlere zarar vermek/hasara uğratmak: 'damage'."
    ),
    InlineChoiceItem(
        prefix = "7. Breathing in dense ",
        optionA = "car exhaust fumes",
        optionB = "organic products",
        correctOption = "car exhaust fumes",
        suffix = " from diesel engines contributes heavily to lung illness.",
        emoji = "🚗",
        promptHint = "Araçlardan çıkan kirli egzoz gazları: 'car exhaust fumes'."
    ),
    InlineChoiceItem(
        prefix = "8. The river water was heavily ",
        optionA = "polluted",
        optionB = "plastic-free",
        correctOption = "polluted",
        suffix = " by runoff from local factories and unsafe to drink.",
        emoji = "☣️",
        promptHint = "Atıklarla kirlenmiş ve içilemez: 'polluted'."
    ),
    InlineChoiceItem(
        prefix = "9. Uncontrolled forest fires can completely ",
        optionA = "destroy",
        optionB = "reuse",
        correctOption = "destroy",
        suffix = " natural wildlife habitats within hours.",
        emoji = "🧨",
        promptHint = "Tamamen yok etmek / harabeye çevirmek: 'destroy'."
    ),
    InlineChoiceItem(
        prefix = "10. Industrial emissions release ",
        optionA = "harmful",
        optionB = "eco-friendly",
        correctOption = "harmful",
        suffix = " gases that heat up our atmosphere.",
        emoji = "⚠️",
        promptHint = "Atmosfere ve sağlığa zararlı gazlar: 'harmful'."
    )
)

val b1Topic18InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "1. Instead of throwing away empty glass jars, you can clean and ",
        optionA = "reuse",
        optionB = "dump",
        correctOption = "reuse",
        suffix = " them to store pulses.",
        emoji = "🔄",
        promptHint = "Atmak yerine tekrar kullanmak: 'reuse'."
    ),
    InlineChoiceItem(
        prefix = "2. We must ",
        optionA = "reduce",
        optionB = "pollute",
        correctOption = "reduce",
        suffix = " the overall consumption of single-use plastics to protect ocean life.",
        emoji = "📉",
        promptHint = "Tüketimi kısmak / azaltmak: 'reduce'."
    ),
    InlineChoiceItem(
        prefix = "3. Putting sorted paper, aluminum, and plastic into blue bins allows factories to ",
        optionA = "recycle",
        optionB = "damage",
        correctOption = "recycle",
        suffix = " them.",
        emoji = "♻️",
        promptHint = "Atıkları yeni ürünlere dönüştürmek: 'recycle'."
    ),
    InlineChoiceItem(
        prefix = "4. You can ",
        optionA = "save energy",
        optionB = "dump waste",
        correctOption = "save energy",
        suffix = " at home simply by turning off computer monitors and unplugging chargers.",
        emoji = "💡",
        promptHint = "Gereksiz elektrik kullanımını önleyip tasarruf etmek: 'save energy'."
    ),
    InlineChoiceItem(
        prefix = "5. Water, timber, and mineral ores are vital ",
        optionA = "natural resources",
        optionB = "landfills",
        correctOption = "natural resources",
        suffix = " that must be managed responsibly.",
        emoji = "🌳",
        promptHint = "Doğanın sunduğu kaynaklar: 'natural resources'."
    ),
    InlineChoiceItem(
        prefix = "6. Generating electricity from ",
        optionA = "renewable energy",
        optionB = "car exhaust fumes",
        correctOption = "renewable energy",
        suffix = " like sunlight and ocean waves produces zero greenhouse gases.",
        emoji = "☀️",
        promptHint = "Tükenmeyen temiz enerji kaynakları: 'renewable energy'."
    ),
    InlineChoiceItem(
        prefix = "7. Rooftop photovoltaic panels convert sunlight into usable ",
        optionA = "solar energy",
        optionB = "litter",
        correctOption = "solar energy",
        suffix = " for home heating.",
        emoji = "🔆",
        promptHint = "Güneş ışığından üretilen enerji: 'solar energy'."
    ),
    InlineChoiceItem(
        prefix = "8. Giant white turbines on the grassy hills capture ",
        optionA = "wind power",
        optionB = "trash",
        correctOption = "wind power",
        suffix = " to generate clean electrical power.",
        emoji = "💨",
        promptHint = "Rüzgâr türbinleriyle elde edilen enerji: 'wind power'."
    ),
    InlineChoiceItem(
        prefix = "9. Consumers prefer ",
        optionA = "sustainable products",
        optionB = "harmful waste",
        correctOption = "sustainable products",
        suffix = " manufactured using biodegradable materials that do not deplete timber.",
        emoji = "🌱",
        promptHint = "Geleceğe zarar vermeyen sürdürülebilir ürünler: 'sustainable products'."
    ),
    InlineChoiceItem(
        prefix = "10. Supermarkets encourage shoppers to switch to canvas bags and choose ",
        optionA = "plastic-free",
        optionB = "polluted",
        correctOption = "plastic-free",
        suffix = " packaging.",
        emoji = "🚫",
        promptHint = "Hiç plastik içermeyen ambalaj: 'plastic-free'."
    )
)

val b1Topic18TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t18_q1_1",
        unitTitle = "Pollution and how to stop it",
        questionText = "1. Carelessly discarded wrappers and plastic bottles left behind in city parks are referred to as ______.",
        optionA = "litter",
        optionB = "solar energy",
        optionC = "natural resources",
        optionD = "wind power",
        correctOption = "A",
        explanation = "Halka açık alanlara ve parklara saçılmış küçük çöpler: 'litter'.",
        illustrationEmoji = "🚮"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q1_2",
        unitTitle = "Pollution and how to stop it",
        questionText = "2. An extensive excavated ground site where non-recyclable city rubbish is buried under dirt is a ______.",
        optionA = "landfill",
        optionB = "spill",
        optionC = "smog",
        optionD = "turbine",
        correctOption = "A",
        explanation = "Şehir çöplerinin gömüldüğü geniş katı atık depolama alanı: 'landfill'.",
        illustrationEmoji = "🚜"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q1_3",
        unitTitle = "Pollution and how to stop it",
        questionText = "3. Dense, toxic urban atmospheric haze created by a mixture of vehicular smoke and fog is ______.",
        optionA = "smog",
        optionB = "litter",
        optionC = "solar energy",
        optionD = "plastic-free",
        correctOption = "A",
        explanation = "Duman, egzoz ve sisin birleşimiyle oluşan boğucu kirli hava: 'smog'.",
        illustrationEmoji = "🌫️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q1_4",
        unitTitle = "Pollution and how to stop it",
        questionText = "4. An environmental accident in which liquid crude oil escapes from tankers into coastal waters is a ______.",
        optionA = "spill",
        optionB = "landfill",
        optionC = "turbine",
        optionD = "resource",
        correctOption = "A",
        explanation = "Tankerlerden denize sızan petrol felaketi: 'oil spill'.",
        illustrationEmoji = "🛢️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q1_5",
        unitTitle = "Pollution and how to stop it",
        questionText = "5. To discard industrial waste illegally into forests, valleys, or lakes is to ______ it.",
        optionA = "dump",
        optionB = "recycle",
        optionC = "reduce",
        optionD = "reuse",
        correctOption = "A",
        explanation = "Atıkları yasa dışı ve kontrolsüz şekilde doğaya dökmek: 'dump'.",
        illustrationEmoji = "🚛"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q1_6",
        unitTitle = "Pollution and how to stop it",
        questionText = "6. Emissions of burnt hydrocarbon gas released through a motor vehicle's tailpipe are called ______.",
        optionA = "car exhaust fumes",
        optionB = "sustainable products",
        optionC = "solar energy",
        optionD = "natural resources",
        correctOption = "A",
        explanation = "Araçların egzoz borusundan çıkan kirli gazlar: 'car exhaust fumes'.",
        illustrationEmoji = "🚗"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q1_7",
        unitTitle = "Pollution and how to stop it",
        questionText = "7. To inflict such catastrophic harm on a forest or reef that it completely ceases to exist is to ______ it.",
        optionA = "destroy",
        optionB = "recycle",
        optionC = "save",
        optionD = "reduce",
        correctOption = "A",
        explanation = "Geri dönülmez biçimde tamamen yok etmek: 'destroy'.",
        illustrationEmoji = "🧨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q1_8",
        unitTitle = "Pollution and how to stop it",
        questionText = "8. Industrial detergents containing dangerous synthetic compounds are considered ______ to river organisms.",
        optionA = "harmful",
        optionB = "plastic-free",
        optionC = "sustainable",
        optionD = "renewable",
        correctOption = "A",
        explanation = "Canlılara ve ekosisteme zarar verici nitelikte: 'harmful'.",
        illustrationEmoji = "⚠️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q1_9",
        unitTitle = "Pollution and how to stop it",
        questionText = "9. When ocean water contains elevated levels of plastics and industrial effluent, it is heavily ______.",
        optionA = "polluted",
        optionB = "organic",
        optionC = "renewable",
        optionD = "eco-friendly",
        correctOption = "A",
        explanation = "Zararlı maddelerle kirlenmiş ve zehirli hâle gelmiş: 'polluted'.",
        illustrationEmoji = "☣️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q1_10",
        unitTitle = "Pollution and how to stop it",
        questionText = "10. To weaken or impair the physical structure of coral reefs without completely wiping them out is to ______ them.",
        optionA = "damage",
        optionB = "save",
        optionC = "recycle",
        optionD = "reuse",
        correctOption = "A",
        explanation = "Bütünüyle yok etmeden hasara uğratmak veya zedelemek: 'damage'.",
        illustrationEmoji = "💥"
    )
)

val b1Topic18TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t18_q2_1",
        unitTitle = "Pollution and how to stop it",
        questionText = "1. Reprocessing discarded glass, cardboard, and steel into fresh raw materials is to ______ them.",
        optionA = "recycle",
        optionB = "dump",
        optionC = "destroy",
        optionD = "damage",
        correctOption = "A",
        explanation = "Atık maddeleri işleyerek yeniden kullanılabilir ham madde yapmak: 'recycle'.",
        illustrationEmoji = "♻️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q2_2",
        unitTitle = "Pollution and how to stop it",
        questionText = "2. Employing durable shopping bags multiple times instead of discarding them after one use is to ______ them.",
        optionA = "reuse",
        optionB = "dump",
        optionC = "pollute",
        optionD = "destroy",
        correctOption = "A",
        explanation = "Bir eşyayı çöpe atmayıp defalarca tekrar kullanmak: 'reuse'.",
        illustrationEmoji = "🔄"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q2_3",
        unitTitle = "Pollution and how to stop it",
        questionText = "3. Lowering your weekly consumption of fuel, red meat, or disposable plastic means you ______ it.",
        optionA = "reduce",
        optionB = "dump",
        optionC = "damage",
        optionD = "pollute",
        correctOption = "A",
        explanation = "Tüketim miktarını kısmak ve daha az kullanmak: 'reduce'.",
        illustrationEmoji = "📉"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q2_4",
        unitTitle = "Pollution and how to stop it",
        questionText = "4. Switching off air conditioning units and turning out unused corridor lights helps to ______.",
        optionA = "save energy",
        optionB = "dump waste",
        optionC = "pollute water",
        optionD = "produce smog",
        correctOption = "A",
        explanation = "Kullanılmayan cihaz ve ışıkları kapatarak enerji tasarrufu yapmak: 'save energy'.",
        illustrationEmoji = "💡"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q2_5",
        unitTitle = "Pollution and how to stop it",
        questionText = "5. Clean power generated by natural processes that replenish continuously, such as wind or solar radiation, is ______.",
        optionA = "renewable energy",
        optionB = "exhaust fumes",
        optionC = "landfill",
        optionD = "litter",
        correctOption = "A",
        explanation = "Güneş ve rüzgâr gibi tükenmeyen doğal kaynaklardan gelen temiz enerji: 'renewable energy'.",
        illustrationEmoji = "☀️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q2_6",
        unitTitle = "Pollution and how to stop it",
        questionText = "6. Clean electricity generated through rotating blades driven by natural air currents is ______.",
        optionA = "wind power",
        optionB = "car exhaust fumes",
        optionC = "landfill",
        optionD = "oil spill",
        correctOption = "A",
        explanation = "Rüzgâr akımlarıyla dönen türbinlerden elektrik üretimi: 'wind power'.",
        illustrationEmoji = "💨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q2_7",
        unitTitle = "Pollution and how to stop it",
        questionText = "7. Agricultural crops cultivated without synthetic chemical sprays or artificial fertilizers are ______.",
        optionA = "organic food",
        optionB = "polluted",
        optionC = "plastic-free",
        optionD = "landfill",
        correctOption = "A",
        explanation = "Zararlı kimyasal ve tarım ilacı kullanılmadan yetiştirilen gıdalar: 'organic food'.",
        illustrationEmoji = "🍏"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q2_8",
        unitTitle = "Pollution and how to stop it",
        questionText = "8. Consumer merchandise that exerts minimal or zero negative impact upon surrounding ecosystems is ______.",
        optionA = "eco-friendly",
        optionB = "polluted",
        optionC = "harmful",
        optionD = "exhaust fumes",
        correctOption = "A",
        explanation = "Çevreye ve doğaya zarar vermeyen ürün ve alışkanlıklar: 'eco-friendly'.",
        illustrationEmoji = "🌿"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q2_9",
        unitTitle = "Pollution and how to stop it",
        questionText = "9. Items that contain zero synthetic polymers and degrade naturally are described as ______.",
        optionA = "plastic-free",
        optionB = "smog",
        optionC = "exhaust fumes",
        optionD = "landfill",
        correctOption = "A",
        explanation = "Bünyesinde hiç plastik polimer barındırmayan: 'plastic-free'.",
        illustrationEmoji = "🚫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q2_10",
        unitTitle = "Pollution and how to stop it",
        questionText = "10. Essential earthly elements like pristine freshwater, fertile soil, and timber belong to our planet's ______.",
        optionA = "natural resources",
        optionB = "landfills",
        optionC = "oil spills",
        optionD = "car exhaust fumes",
        correctOption = "A",
        explanation = "Dünyanın sunduğu su, toprak ve orman gibi yaşamsal zenginlikler: 'natural resources'.",
        illustrationEmoji = "🌳"
    )
)

val b1Topic18TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t18_q3_1",
        unitTitle = "Pollution and how to stop it",
        questionText = "1. The children spent the morning picking up ______ in the park.",
        optionA = "renewable energy",
        optionB = "smog",
        optionC = "landfill",
        optionD = "litter",
        correctOption = "D",
        explanation = "Parkta yerlere saçılmış çöpleri toplamak için 'litter' kullanılır.",
        illustrationEmoji = "🚮"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q3_2",
        unitTitle = "Pollution and how to stop it",
        questionText = "2. ______ from cars are polluting the air in the city.",
        optionA = "exhaust fumes",
        optionB = "litter",
        optionC = "garbage",
        optionD = "renewable energy",
        correctOption = "A",
        explanation = "Arabaların şehir havasını kirleten dumanı ve gazları: 'exhaust fumes'.",
        illustrationEmoji = "🚗"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q3_3",
        unitTitle = "Pollution and how to stop it",
        questionText = "3. We only eat ______ vegetables, even though they’re more expensive.",
        optionA = "polluted",
        optionB = "destroyed",
        optionC = "organic",
        optionD = "damaged",
        correctOption = "C",
        explanation = "Daha pahalı olmasına rağmen tercih edilen kimyasalsız sebzeler: 'organic vegetables'.",
        illustrationEmoji = "🍏"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q3_4",
        unitTitle = "Pollution and how to stop it",
        questionText = "4. Our country is rich in ______, such as gas, coal, and petroleum.",
        optionA = "oil spill",
        optionB = "litter",
        optionC = "natural resources",
        optionD = "landfill",
        correctOption = "C",
        explanation = "Gaz, kömür ve petrol gibi zenginlikler yer altı doğal kaynaklarıdır: 'natural resources'.",
        illustrationEmoji = "🌳"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q3_5",
        unitTitle = "Pollution and how to stop it",
        questionText = "5. We are trying to ______ the amount of water we use by having showers instead of baths.",
        optionA = "reduce",
        optionB = "recycle",
        optionC = "dump",
        optionD = "reuse",
        correctOption = "A",
        explanation = "Kullanılan su miktarını kısmak ve azaltmak: 'reduce the amount of water'.",
        illustrationEmoji = "📉"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q3_6",
        unitTitle = "Pollution and how to stop it",
        questionText = "6. The heavy ______ in the city made it difficult to see.",
        optionA = "oil spills",
        optionB = "smog",
        optionC = "rubbish",
        optionD = "landfills",
        correctOption = "B",
        explanation = "Görüş mesafesini düşüren ve havayı kirleten yoğun dumanlı sis: 'smog'.",
        illustrationEmoji = "🌫️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q3_7",
        unitTitle = "Pollution and how to stop it",
        questionText = "7. We try to buy ______ products that don't harm the environment.",
        optionA = "rubbish",
        optionB = "eco-friendly",
        optionC = "harmful",
        optionD = "polluted",
        correctOption = "B",
        explanation = "Çevreye zarar vermeyen yeşil ürünler: 'eco-friendly products'.",
        illustrationEmoji = "🌿"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q3_8",
        unitTitle = "Pollution and how to stop it",
        questionText = "8. As we live in a windy area, we’re able to heat our homes with ______.",
        optionA = "solar energy",
        optionB = "landfills",
        optionC = "oil spills",
        optionD = "wind power",
        correctOption = "D",
        explanation = "Rüzgârlı bir bölgede temiz elektrik ve ısınma sağlayan güç: 'wind power'.",
        illustrationEmoji = "💨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q3_9",
        unitTitle = "Pollution and how to stop it",
        questionText = "9. We only buy ______ products, which is why all our bottles are made of glass.",
        optionA = "solar energy",
        optionB = "organic",
        optionC = "harmful",
        optionD = "plastic-free",
        correctOption = "D",
        explanation = "Şişelerin cam olmasını sağlayan ve plastik içermeyen ürün tercihi: 'plastic-free'.",
        illustrationEmoji = "🚫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t18_q3_10",
        unitTitle = "Pollution and how to stop it",
        questionText = "10. Most of the rubbish we throw away is dumped into ______.",
        optionA = "landfills",
        optionB = "oil spills",
        optionC = "wind power",
        optionD = "natural resources",
        correctOption = "A",
        explanation = "Atılan çöplerin büyük kısmının döküldüğü ve gömüldüğü çöp sahaları: 'landfills'.",
        illustrationEmoji = "🚜"
    )
)

