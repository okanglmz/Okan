package com.example.data.cefr

import com.example.data.model.BlankFillItem
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.InlineChoiceItem

/**
 * CEFR B2 Activities Data Part 6:
 * Topic 11: Education (cefr_b2_t11)
 */

// ============================================================================
// TOPIC 11: Education (cefr_b2_t11)
// ============================================================================

val b2Topic11BlankFill1WordBank = listOf(
    "academic", "assignment", "bookworm", "coursework", "dropout", "headteacher", "peers", "postgraduate", "principal", "researcher"
)

val b2Topic11BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b2_t11_bf1_1",
        label = "Cümle 1",
        beforeBlank = "The high school ",
        afterBlank = " welcomed the parents during the annual open-day conference.",
        correctAnswer = "principal",
        hintTr = "okul müdürü (US)",
        emoji = "🏫"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf1_2",
        label = "Cümle 2",
        beforeBlank = "He has been an avid ",
        afterBlank = " since childhood, always reading history volumes in the library.",
        correctAnswer = "bookworm",
        hintTr = "kitap kurdu / çalışkan",
        emoji = "🐛"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf1_3",
        label = "Cümle 3",
        beforeBlank = "After defending his doctoral thesis, he continued working as a full-time university ",
        afterBlank = ".",
        correctAnswer = "academic",
        hintTr = "akademisyen",
        emoji = "🎓"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf1_4",
        label = "Cümle 4",
        beforeBlank = "My sister is currently a ",
        afterBlank = " conducting clinical studies in neurology for her master's program.",
        correctAnswer = "postgraduate",
        hintTr = "lisansüstü öğrencisi",
        emoji = "🔬"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf1_5",
        label = "Cümle 5",
        beforeBlank = "The lead laboratory ",
        afterBlank = " spent three months analyzing soil specimens under the electron microscope.",
        correctAnswer = "researcher",
        hintTr = "araştırmacı",
        emoji = "🔍"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf1_6",
        label = "Cümle 6",
        beforeBlank = "He decided to leave college to launch his startup, making him a proud tech ",
        afterBlank = ".",
        correctAnswer = "dropout",
        hintTr = "okulu bırakan / terk eden",
        emoji = "🚪"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf1_7",
        label = "Cümle 7",
        beforeBlank = "Discussing essay structures with your academic ",
        afterBlank = " provides fresh perspectives on the topic.",
        correctAnswer = "peers",
        hintTr = "akranlar / dönemdaşlar",
        emoji = "👥"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf1_8",
        label = "Cümle 8",
        beforeBlank = "Final evaluations are determined half by written exam results and half by continuous term ",
        afterBlank = ".",
        correctAnswer = "coursework",
        hintTr = "dönem içi ders ödevleri",
        emoji = "📝"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf1_9",
        label = "Cümle 9",
        beforeBlank = "The literature professor gave us a three-thousand-word analytical ",
        afterBlank = " due next Friday.",
        correctAnswer = "assignment",
        hintTr = "verilen ödev / görev",
        emoji = "📑"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf1_10",
        label = "Cümle 10",
        beforeBlank = "The British ",
        afterBlank = " gave a stern assembly warning regarding mobile phone usage on campus.",
        correctAnswer = "headteacher",
        hintTr = "okul müdürü (UK)",
        emoji = "🏫"
    )
)

val b2Topic11BlankFill2WordBank = listOf(
    "attend", "excelled", "fall behind", "keep up with", "major", "play truant", "procrastinate", "scholarship", "student loan", "syllabus"
)

val b2Topic11BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b2_t11_bf2_1",
        label = "Cümle 1",
        beforeBlank = "I checked the course ",
        afterBlank = " to verify the exam date and required reference chapters.",
        correctAnswer = "syllabus",
        hintTr = "ders izlencesi / planı",
        emoji = "📋"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf2_2",
        label = "Cümle 2",
        beforeBlank = "He plans to ",
        afterBlank = " in computer science while taking elective modules in graphic design.",
        correctAnswer = "major",
        hintTr = "ana dal yapmak",
        emoji = "🎯"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf2_3",
        label = "Cümle 3",
        beforeBlank = "If you miss a month of advanced calculus, it is nearly impossible not to ",
        afterBlank = " in your marks.",
        correctAnswer = "fall behind",
        hintTr = "geride kalmak / geri düşmek",
        emoji = "📉"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf2_4",
        label = "Cümle 4",
        beforeBlank = "She had to work late into the night just to ",
        afterBlank = " the heavy volume of reading material.",
        correctAnswer = "keep up with",
        hintTr = "hızına yetişmek / ayak uydurmak",
        emoji = "🏃"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf2_5",
        label = "Cümle 5",
        beforeBlank = "Students must ",
        afterBlank = " at least eighty percent of all seminar sessions to qualify for final testing.",
        correctAnswer = "attend",
        hintTr = "derslere katılmak / devam etmek",
        emoji = "🏛️"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf2_6",
        label = "Cümle 6",
        beforeBlank = "Security cameras caught several secondary students attempting to ",
        afterBlank = " during morning break.",
        correctAnswer = "play truant",
        hintTr = "dersi asmak / okuldan kaçmak",
        emoji = "🏃‍♂️"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf2_7",
        label = "Cümle 7",
        beforeBlank = "Do not ",
        afterBlank = " until Sunday night; start outlining your research dissertation today.",
        correctAnswer = "procrastinate",
        hintTr = "ertelemek / son ana bırakmak",
        emoji = "⏳"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf2_8",
        label = "Cümle 8",
        beforeBlank = "Taking out a government ",
        afterBlank = " allowed him to finance his undergraduate accommodation.",
        correctAnswer = "student loan",
        hintTr = "öğrenim kredisi",
        emoji = "💳"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf2_9",
        label = "Cümle 9",
        beforeBlank = "Her outstanding athletic and academic achievements earned her a prestigious full ",
        afterBlank = ".",
        correctAnswer = "scholarship",
        hintTr = "burs kazanmak / almak",
        emoji = "🏆"
    ),
    BlankFillItem(
        id = "cefr_b2_t11_bf2_10",
        label = "Cümle 10",
        beforeBlank = "She always ",
        afterBlank = " in foreign languages, speaking both French and Spanish fluently by age sixteen.",
        correctAnswer = "excelled",
        hintTr = "çok başarılı oldu / sivrilmişti",
        emoji = "⭐"
    )
)

val b2Topic11InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "The school ",
        optionA = "principal",
        optionB = "postgraduate",
        correctOption = "principal",
        suffix = " stood at the auditorium podium to welcome incoming primary students.",
        emoji = "🏫",
        promptHint = "okul müdürü"
    ),
    InlineChoiceItem(
        prefix = "Before you can enroll in a master's program, you must complete your four-year ",
        optionA = "bachelor's degree",
        optionB = "doctorate",
        correctOption = "bachelor's degree",
        suffix = ".",
        emoji = "📜",
        promptHint = "lisans diploması / derecesi"
    ),
    InlineChoiceItem(
        prefix = "He is currently a third-year ",
        optionA = "undergraduate",
        optionB = "lecturer",
        correctOption = "undergraduate",
        suffix = " majoring in computer software engineering.",
        emoji = "📚",
        promptHint = "lisans öğrencisi"
    ),
    InlineChoiceItem(
        prefix = "After completing his bachelor's diploma, he registered as a ",
        optionA = "postgraduate",
        optionB = "dropout",
        correctOption = "postgraduate",
        suffix = " in international relations.",
        emoji = "🔬",
        promptHint = "lisansüstü öğrencisi"
    ),
    InlineChoiceItem(
        prefix = "She hired a qualified chemistry ",
        optionA = "private tutor",
        optionB = "academic",
        correctOption = "private tutor",
        suffix = " to prepare her for the national entrance exams.",
        emoji = "📝",
        promptHint = "özel ders öğretmeni"
    ),
    InlineChoiceItem(
        prefix = "Bill Gates is famously known as a Harvard ",
        optionA = "dropout",
        optionB = "bookworm",
        correctOption = "dropout",
        suffix = " who later founded a global software company.",
        emoji = "🚪",
        promptHint = "okulu terk eden / bırakan"
    ),
    InlineChoiceItem(
        prefix = "Collaborating on scientific experiments with supportive ",
        optionA = "peers",
        optionB = "headteachers",
        correctOption = "peers",
        suffix = " makes complex concepts easier to grasp.",
        emoji = "👥",
        promptHint = "akranlar / sınıf arkadaşları"
    ),
    InlineChoiceItem(
        prefix = "The weekly laboratory experiment counts toward twenty percent of our total semester ",
        optionA = "coursework",
        optionB = "syllabus",
        correctOption = "coursework",
        suffix = ".",
        emoji = "📝",
        promptHint = "dönem içi ders ödevleri"
    ),
    InlineChoiceItem(
        prefix = "The ministry revised the national secondary school ",
        optionA = "curriculum",
        optionB = "assignment",
        correctOption = "curriculum",
        suffix = " to integrate artificial intelligence topics.",
        emoji = "🗺️",
        promptHint = "genel eğitim müfredatı"
    ),
    InlineChoiceItem(
        prefix = "Students who constantly ",
        optionA = "procrastinate",
        optionB = "excel",
        correctOption = "procrastinate",
        suffix = " often find themselves completing 3,000-word essays at 4:00 AM.",
        emoji = "⏳",
        promptHint = "ertelemek / son ana bırakmak"
    )
)

val b2Topic11InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "The visiting sociology ",
        optionA = "lecturer",
        optionB = "undergraduate",
        correctOption = "lecturer",
        suffix = " delivers two lectures every Thursday morning.",
        emoji = "👨‍🏫",
        promptHint = "öğretim görevlisi / okutman"
    ),
    InlineChoiceItem(
        prefix = "Achieving a ",
        optionA = "doctorate",
        optionB = "qualification",
        correctOption = "doctorate",
        suffix = " requires conducting years of original research and defending a doctoral thesis.",
        emoji = "🎖️",
        promptHint = "doktora derecesi"
    ),
    InlineChoiceItem(
        prefix = "During the summer break, she completed a three-month legal ",
        optionA = "internship",
        optionB = "dropout",
        correctOption = "internship",
        suffix = " at a corporate law firm.",
        emoji = "💼",
        promptHint = "öğrencilik stajı"
    ),
    InlineChoiceItem(
        prefix = "The biology professor handed out a challenging research ",
        optionA = "assignment",
        optionB = "curriculum",
        correctOption = "assignment",
        suffix = " on cellular genetics.",
        emoji = "📑",
        promptHint = "ödev / ders görevi"
    ),
    InlineChoiceItem(
        prefix = "Consult the course ",
        optionA = "syllabus",
        optionB = "peer",
        correctOption = "syllabus",
        suffix = " to see which primary reading chapters are assigned for week three.",
        emoji = "📋",
        promptHint = "ders izlencesi / planı"
    ),
    InlineChoiceItem(
        prefix = "She decided to ",
        optionA = "major",
        optionB = "procrastinate",
        correctOption = "major",
        suffix = " in software engineering and take a minor in digital design.",
        emoji = "🎯",
        promptHint = "ana dal yapmak"
    ),
    InlineChoiceItem(
        prefix = "If you miss three consecutive weeks of calculus, you will definitely ",
        optionA = "fall behind",
        optionB = "keep up with",
        correctOption = "fall behind",
        suffix = " in your studies.",
        emoji = "📉",
        promptHint = "geride kalmak / geri düşmek"
    ),
    InlineChoiceItem(
        prefix = "Students who regularly ",
        optionA = "attend",
        optionB = "skip",
        correctOption = "attend",
        suffix = " lectures achieve significantly higher final exam grades.",
        emoji = "🏛️",
        promptHint = "derslere katılmak / devam etmek"
    ),
    InlineChoiceItem(
        prefix = "He was suspended for three days because he chose to ",
        optionA = "play truant",
        optionB = "attend classes",
        correctOption = "play truant",
        suffix = " and go to the beach with friends.",
        emoji = "🏃‍♂️",
        promptHint = "dersi asmak / okuldan kaçmak"
    ),
    InlineChoiceItem(
        prefix = "She worked hard to win a merit-based academic ",
        optionA = "scholarship",
        optionB = "student loan",
        correctOption = "scholarship",
        suffix = " that paid for her entire university tuition.",
        emoji = "🏆",
        promptHint = "burs kazanmak"
    )
)

val b2Topic11TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq1_1",
        unitTitle = "B2 Topic 11: Education",
        questionText = "The senior administrative official with overall operational governance of an entire school is the _____.",
        optionA = "principal",
        optionB = "undergraduate",
        optionC = "dropout",
        optionD = "peer",
        correctOption = "A",
        explanation = "Tüm okulun idari ve operasyonel yönetiminden sorumlu en üst yöneticiye 'principal' (okul müdürü) denir.",
        illustrationEmoji = "🏫"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq1_2",
        unitTitle = "B2 Topic 11: Education",
        questionText = "A university student pursuing their initial bachelor's degree program who has not yet completed it is an _____.",
        optionA = "undergraduate",
        optionB = "academic",
        optionC = "postgraduate",
        optionD = "lecturer",
        correctOption = "A",
        explanation = "Üniversitede ilk 4 yıllık lisans eğitimini henüz tamamlamamış olan öğrenciye 'undergraduate' (lisans öğrencisi) denir.",
        illustrationEmoji = "📚"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq1_3",
        unitTitle = "B2 Topic 11: Education",
        questionText = "An individual who abandons academic coursework and leaves an educational institution before graduating is a _____.",
        optionA = "dropout",
        optionB = "bookworm",
        optionC = "researcher",
        optionD = "graduate",
        correctOption = "A",
        explanation = "Mezun olmadan önce okulu veya üniversiteyi terk eden / bırakan kişiye 'dropout' denir.",
        illustrationEmoji = "🚪"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq1_4",
        unitTitle = "B2 Topic 11: Education",
        questionText = "Fellow students sharing identical grade levels, academic statuses, or learning cohorts are one's _____.",
        optionA = "peers",
        optionB = "headteachers",
        optionC = "tutors",
        optionD = "academics",
        correctOption = "A",
        explanation = "Aynı eğitim seviyesinde veya sınıfta bulunan dönemdaşlara, akranlara 'peers' denir.",
        illustrationEmoji = "👥"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq1_5",
        unitTitle = "B2 Topic 11: Education",
        questionText = "The terminal, highest academic qualification granted by universities based on original doctoral research is a _____.",
        optionA = "doctorate",
        optionB = "bachelor's degree",
        optionC = "master's degree",
        optionD = "coursework",
        correctOption = "A",
        explanation = "Özgün bilimsel araştırmaya dayalı olarak üniversitelerin verdiği en yüksek akademik dereceye 'doctorate' (doktora / PhD) denir.",
        illustrationEmoji = "🎖️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq1_6",
        unitTitle = "B2 Topic 11: Education",
        questionText = "A comprehensive document outlining the specific reading schedule, topics, and grading policies for an individual course is the _____.",
        optionA = "syllabus",
        optionB = "curriculum",
        optionC = "scholarship",
        optionD = "internship",
        correctOption = "A",
        explanation = "Belirli bir dersin haftalık okuma takvimini, sınavlarını ve konu dağılımını gösteren izlenceye 'syllabus' denir.",
        illustrationEmoji = "📋"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq1_7",
        unitTitle = "B2 Topic 11: Education",
        questionText = "To habitually postpone, delay, or avoid executing academic tasks until the final moment is to _____.",
        optionA = "procrastinate",
        optionB = "excel",
        optionC = "attend",
        optionD = "graduate",
        correctOption = "A",
        explanation = "Ödev ve görevleri sürekli erteleyip son ana bırakmaya 'procrastinate' denir.",
        illustrationEmoji = "⏳"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq1_8",
        unitTitle = "B2 Topic 11: Education",
        questionText = "To fall behind the required academic tempo and fail to maintain progress equal to your classmates is to _____.",
        optionA = "fall behind",
        optionB = "keep up with",
        optionC = "major in",
        optionD = "take part in",
        correctOption = "A",
        explanation = "Sınıf arkadaşlarının gerisinde kalmak ve ders temposuna ayak uyduramamaya 'fall behind' denir.",
        illustrationEmoji = "📉"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq1_9",
        unitTitle = "B2 Topic 11: Education",
        questionText = "To be absent from scheduled classes deliberately without institutional authorization or excuse is to _____.",
        optionA = "play truant",
        optionB = "attend classes",
        optionC = "do work experience",
        optionD = "excel",
        correctOption = "A",
        explanation = "İzinsiz ve mazeretsiz olarak dersleri asmaya veya okuldan kaçmaya 'play truant' denir.",
        illustrationEmoji = "🏃‍♂️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq1_10",
        unitTitle = "B2 Topic 11: Education",
        questionText = "A non-repayable monetary grant awarded by universities to students demonstrating remarkable talent or financial need is a _____.",
        optionA = "scholarship",
        optionB = "student loan",
        optionC = "qualification",
        optionD = "coursework",
        correctOption = "A",
        explanation = "Başarılı veya ihtiyaç sahibi öğrencilere karşılıksız sağlanan eğitim bursuna 'scholarship' denir.",
        illustrationEmoji = "🏆"
    )
)

val b2Topic11TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq2_1",
        unitTitle = "B2 Topic 11: Education",
        questionText = "An experienced senior university educator holding a permanent academic chair and publishing peer-reviewed research is a _____.",
        optionA = "professor",
        optionB = "undergraduate",
        optionC = "private tutor",
        optionD = "dropout",
        correctOption = "A",
        explanation = "Üniversitede kürsü sahibi olan, tam zamanlı ders veren ve araştırmalar yayımlayan kıdemli akademisyene 'professor' denir.",
        illustrationEmoji = "🧑‍🏫"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq2_2",
        unitTitle = "B2 Topic 11: Education",
        questionText = "An instructor employed to teach students individually or in small private sessions outside school hours is a _____.",
        optionA = "private tutor",
        optionB = "lecturer",
        optionC = "headteacher",
        optionD = "peer",
        correctOption = "A",
        explanation = "Okul saatleri dışında bireysel veya küçük gruplara takviye ders veren öğretmene 'private tutor' (özel ders öğretmeni) denir.",
        illustrationEmoji = "📝"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq2_3",
        unitTitle = "B2 Topic 11: Education",
        questionText = "An undergraduate qualification earned upon completing a standard three- to four-year university program is a _____.",
        optionA = "bachelor's degree",
        optionB = "master's degree",
        optionC = "doctorate",
        optionD = "syllabus",
        correctOption = "A",
        explanation = "3-4 yıllık üniversite lisans programını bitirenlere verilen diplomaya 'bachelor's degree' (lisans derecesi) denir.",
        illustrationEmoji = "📜"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq2_4",
        unitTitle = "B2 Topic 11: Education",
        questionText = "A temporary, professional training placement designed to provide real-world industry experience for a student is an _____.",
        optionA = "internship",
        optionB = "assignment",
        optionC = "qualification",
        optionD = "curriculum",
        correctOption = "A",
        explanation = "Öğrencilerin mesleki deneyim kazanmak için kısa süreli yaptıkları işe 'internship' (staj) denir.",
        illustrationEmoji = "💼"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq2_5",
        unitTitle = "B2 Topic 11: Education",
        questionText = "Practical or written projects completed continuously throughout a term that contribute to final grades are _____.",
        optionA = "coursework",
        optionB = "syllabuses",
        optionC = "loans",
        optionD = "scholarships",
        correctOption = "A",
        explanation = "Dönem boyunca yapılan ve final notuna etki eden uygulamalı veya yazılı ödevlerin bütününe 'coursework' denir.",
        illustrationEmoji = "📝"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq2_6",
        unitTitle = "B2 Topic 11: Education",
        questionText = "The master educational blueprint detailing goals, competencies, and subjects prescribed for a whole school program is the _____.",
        optionA = "curriculum",
        optionB = "syllabus",
        optionC = "assignment",
        optionD = "project work",
        correctOption = "A",
        explanation = "Okul veya fakültenin genel eğitim planını ve hedeflerini içeren kapsayıcı programa 'curriculum' (müfredat) denir.",
        illustrationEmoji = "🗺️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq2_7",
        unitTitle = "B2 Topic 11: Education",
        questionText = "To concentrate primarily on a distinct scientific discipline as one's principal university degree focus is to _____ in it.",
        optionA = "major",
        optionB = "excel",
        optionC = "procrastinate",
        optionD = "attend",
        correctOption = "A",
        explanation = "Üniversitede belirli bir alanı ana uzmanlık ve lisans bölümü olarak seçmeye 'major in' denir.",
        illustrationEmoji = "🎯"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq2_8",
        unitTitle = "B2 Topic 11: Education",
        questionText = "To sustain an identical rate of academic comprehension and task completion alongside classmates is to _____ them.",
        optionA = "keep up with",
        optionB = "fall behind",
        optionC = "major in",
        optionD = "play truant with",
        correctOption = "A",
        explanation = "Derslerin ve sınıf arkadaşlarının hızına yetişmeye, ayak uydurmaya 'keep up with' denir.",
        illustrationEmoji = "🏃"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq2_9",
        unitTitle = "B2 Topic 11: Education",
        questionText = "Borrowing state-subsidized capital specifically to fund university tuition and living costs is taking out a _____.",
        optionA = "student loan",
        optionB = "scholarship",
        optionC = "qualification",
        optionD = "master's degree",
        correctOption = "A",
        explanation = "Üniversite harç ve yaşam masraflarını karşılamak için devlet destekli borç para almaya 'take out a student loan' denir.",
        illustrationEmoji = "💳"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq2_10",
        unitTitle = "B2 Topic 11: Education",
        questionText = "To demonstrate outstanding, exceptional mastery and top-tier competence in an academic discipline is to _____ in it.",
        optionA = "excel",
        optionB = "major",
        optionC = "procrastinate",
        optionD = "fall behind",
        correctOption = "A",
        explanation = "Bir ders veya bilim alanında olağanüstü başarı gösterip sivrilmeye 'excel in' denir.",
        illustrationEmoji = "⭐"
    )
)

val b2Topic11TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq3_1",
        unitTitle = "B2 Topic 11: Education",
        questionText = "Louis is a brilliant _____. He does research and lectures on Egyptian Art at Oxford University.",
        optionA = "undergraduate",
        optionB = "academic",
        optionC = "peer",
        optionD = "headmaster",
        correctOption = "B",
        explanation = "Oxford'da araştırma yapıp ders verdiğine göre Louis parlak bir akademisyendir (academic).",
        illustrationEmoji = "🎓"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq3_2",
        unitTitle = "B2 Topic 11: Education",
        questionText = "During the holidays, I will work on my _____.",
        optionA = "academic",
        optionB = "gap-year",
        optionC = "project work",
        optionD = "bookworm",
        correctOption = "C",
        explanation = "Tatil boyunca proje çalışmam (project work) üzerinde çalışacağım.",
        illustrationEmoji = "💡"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq3_3",
        unitTitle = "B2 Topic 11: Education",
        questionText = "As a _____, my job is to search for information on Roman art.",
        optionA = "headmaster",
        optionB = "private tutor",
        optionC = "procrastinate",
        optionD = "researcher",
        correctOption = "D",
        explanation = "Bir araştırmacı (researcher) olarak görevim Roma sanatı hakkında bilgi toplamaktır.",
        illustrationEmoji = "🔍"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq3_4",
        unitTitle = "B2 Topic 11: Education",
        questionText = "Adam is such a _____! He’s always got his nose in a novel or encyclopaedia.",
        optionA = "bookworm",
        optionB = "principal",
        optionC = "lecturer",
        optionD = "private tutor",
        correctOption = "A",
        explanation = "Burnu sürekli ansiklopedi veya romanda olduğuna göre Adam gerçek bir kitap kurdudur (bookworm).",
        illustrationEmoji = "🐛"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq3_5",
        unitTitle = "B2 Topic 11: Education",
        questionText = "If you don’t do your coursework this weekend, you’re going to _____.",
        optionA = "keep up",
        optionB = "fall behind",
        optionC = "play truant",
        optionD = "win a scholarship",
        correctOption = "B",
        explanation = "Bu hafta sonu ders ödevlerini yapmazsan sınıfın gerisinde kalacaksın (fall behind).",
        illustrationEmoji = "📉"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq3_6",
        unitTitle = "B2 Topic 11: Education",
        questionText = "My uncle was a high school _____ and left school at the age of 15.",
        optionA = "undergraduate",
        optionB = "apprenticeship",
        optionC = "dropout",
        optionD = "lecturer",
        correctOption = "C",
        explanation = "15 yaşında okulu bıraktığına göre amcam liseyi terk etmiş biriydi (dropout).",
        illustrationEmoji = "🚪"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq3_7",
        unitTitle = "B2 Topic 11: Education",
        questionText = "We have completed nearly all the units on the _____.",
        optionA = "lecturer",
        optionB = "syllabus",
        optionC = "internship",
        optionD = "tutorial",
        correctOption = "B",
        explanation = "Ders izlencesindeki (syllabus) neredeyse tüm üniteleri bitirdik.",
        illustrationEmoji = "📋"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq3_8",
        unitTitle = "B2 Topic 11: Education",
        questionText = "Our _____ sends us notes after every lecture.",
        optionA = "headmaster",
        optionB = "undergraduate",
        optionC = "academic",
        optionD = "lecturer",
        correctOption = "D",
        explanation = "Her amfi dersinden sonra bize notları gönderen kişi öğretim görevlisidir (lecturer).",
        illustrationEmoji = "👨‍🏫"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq3_9",
        unitTitle = "B2 Topic 11: Education",
        questionText = "Joe has many _____, including a BA and a master’s degree in finance.",
        optionA = "professors",
        optionB = "qualifications",
        optionC = "gap year",
        optionD = "tutorials",
        correctOption = "B",
        explanation = "Lisans ve yüksek lisans diploması Joe'nun niteliklerini / akademik yeterliliklerini (qualifications) oluşturur.",
        illustrationEmoji = "📁"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t11_tq3_10",
        unitTitle = "B2 Topic 11: Education",
        questionText = "I did a short _____ at a veterinary clinic last summer.",
        optionA = "qualification",
        optionB = "undergraduate",
        optionC = "internship",
        optionD = "project work",
        correctOption = "C",
        explanation = "Geçen yaz veteriner kliniğinde kısa bir staj (internship) yaptım.",
        illustrationEmoji = "💼"
    )
)

// ============================================================================
// TOPIC 12: Challenges and achievements (cefr_b2_t12)
// ============================================================================

val b2Topic12BlankFill1WordBank = listOf(
    "accomplishments", "breakthrough", "burning ambition", "determination", "dream come true", "hardships", "hurdles", "resilience", "setback", "stepping stone"
)

val b2Topic12BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b2_t12_bf1_1",
        label = "Cümle 1",
        beforeBlank = "Experiencing a temporary software bug was an annoying ",
        afterBlank = ", but the developers patched it overnight.",
        correctAnswer = "setback",
        hintTr = "aksilik / gerileme",
        emoji = "⚠️"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf1_2",
        label = "Cümle 2",
        beforeBlank = "He showed relentless ",
        afterBlank = " during physiotherapy, practicing his balance exercises four hours every morning.",
        correctAnswer = "determination",
        hintTr = "azim / kararlılık",
        emoji = "💪"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf1_3",
        label = "Cümle 3",
        beforeBlank = "Overcoming the sudden bankruptcy of his initial startup showcased his exceptional mental ",
        afterBlank = ".",
        correctAnswer = "resilience",
        hintTr = "direnç / toparlanma gücü",
        emoji = "🌱"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf1_4",
        label = "Cümle 4",
        beforeBlank = "Poverty and lack of electricity were severe childhood ",
        afterBlank = " that shaped her appreciation for hard work.",
        correctAnswer = "hardships",
        hintTr = "sıkıntılar / meşakkatler",
        emoji = "🌧️"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf1_5",
        label = "Cümle 5",
        beforeBlank = "The young researcher made a historic medical ",
        afterBlank = " that could eradicate regional waterborne parasites.",
        correctAnswer = "breakthrough",
        hintTr = "büyük buluş / çığır açan ilerleme",
        emoji = "💡"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf1_6",
        label = "Cümle 6",
        beforeBlank = "Winning an international art residency in Florence felt like an unbelievable ",
        afterBlank = ".",
        correctAnswer = "dream come true",
        hintTr = "gerçek olan düş / rüya",
        emoji = "✨"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf1_7",
        label = "Cümle 7",
        beforeBlank = "She had to overcome numerous bureaucratic ",
        afterBlank = " before obtaining her international trading permit.",
        correctAnswer = "hurdles",
        hintTr = "engeller",
        emoji = "🚧"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf1_8",
        label = "Cümle 8",
        beforeBlank = "He treats his current junior position as an essential ",
        afterBlank = " on the path to becoming chief technical director.",
        correctAnswer = "stepping stone",
        hintTr = "basamak / sıçrama tahtası",
        emoji = "🪜"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf1_9",
        label = "Cümle 9",
        beforeBlank = "The gymnast remained humble despite her long list of international athletic ",
        afterBlank = ".",
        correctAnswer = "accomplishments",
        hintTr = "başarılar / kazanımlar",
        emoji = "🏆"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf1_10",
        label = "Cümle 10",
        beforeBlank = "He possesses an unstoppable, ",
        afterBlank = " to establish his own private language academy.",
        correctAnswer = "burning ambition",
        hintTr = "içip yakan büyük hırs / arzu",
        emoji = "🔥"
    )
)

val b2Topic12BlankFill2WordBank = listOf(
    "believed", "deal with", "exceeded", "face", "overcome", "persevere", "pulled off", "pursue", "push yourself", "succeeded"
)

val b2Topic12BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b2_t12_bf2_1",
        label = "Cümle 1",
        beforeBlank = "He left his village to ",
        afterBlank = " his dream of studying aerospace engineering at the capital university.",
        correctAnswer = "pursue",
        hintTr = "hayalinin peşinden gitmek",
        emoji = "🚴"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf2_2",
        label = "Cümle 2",
        beforeBlank = "A responsible leader must step forward and ",
        afterBlank = " the difficult realities of an economic downturn.",
        correctAnswer = "face",
        hintTr = "yüzleşmek / göğüs germek",
        emoji = "🦁"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf2_3",
        label = "Cümle 3",
        beforeBlank = "We had to ",
        afterBlank = " a sudden flood in the server room while keeping our online services running.",
        correctAnswer = "deal with",
        hintTr = "başa çıkmak / ilgilenmek",
        emoji = "🛠️"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf2_4",
        label = "Cümle 4",
        beforeBlank = "The experienced pilot ",
        afterBlank = " in landing the damaged aircraft safely without injuring any passengers.",
        correctAnswer = "succeeded",
        hintTr = "başardı (succeeded in)",
        emoji = "🌟"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf2_5",
        label = "Cümle 5",
        beforeBlank = "Nobody expected the underdog basketball squad to win, but they ",
        afterBlank = " a stunning victory.",
        correctAnswer = "pulled off",
        hintTr = "zoru başardılar (pulled off)",
        emoji = "🎩"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf2_6",
        label = "Cümle 6",
        beforeBlank = "Her track coach always ",
        afterBlank = " that she possessed the latent stamina to set a national marathon record.",
        correctAnswer = "believed",
        hintTr = "inandı (believed in/that)",
        emoji = "💖"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf2_7",
        label = "Cümle 7",
        beforeBlank = "Patients must undergo months of daily physical rehabilitation to ",
        afterBlank = " the effects of a torn knee ligament.",
        correctAnswer = "overcome",
        hintTr = "aşmak / üstesinden gelmek",
        emoji = "🌈"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf2_8",
        label = "Cümle 8",
        beforeBlank = "Even when your programming code fails ten times in a row, you must ",
        afterBlank = " and inspect each syntax line.",
        correctAnswer = "persevere",
        hintTr = "sebat etmek / pes etmemek",
        emoji = "⚓"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf2_9",
        label = "Cümle 9",
        beforeBlank = "You will never break your personal lifting records if you don't ",
        afterBlank = " past your mental boundaries.",
        correctAnswer = "push yourself",
        hintTr = "kendini zorlamak",
        emoji = "🏃"
    ),
    BlankFillItem(
        id = "cefr_b2_t12_bf2_10",
        label = "Cümle 10",
        beforeBlank = "The new educational mobile app performed remarkably well and easily ",
        afterBlank = " all initial user download projections.",
        correctAnswer = "exceeded",
        hintTr = "beklentileri aştı",
        emoji = "🚀"
    )
)

val b2Topic12InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "His primary career ",
        optionA = "goal",
        optionB = "hardship",
        correctOption = "goal",
        suffix = " is to launch an independent mobile application studio before turning thirty.",
        emoji = "🎯",
        promptHint = "hedef / gaye"
    ),
    InlineChoiceItem(
        prefix = "An unexpected supply chain delay caused a major ",
        optionA = "setback",
        optionB = "stepping stone",
        correctOption = "setback",
        suffix = " that slowed the engineering team's schedule.",
        emoji = "⚠️",
        promptHint = "aksilik / gerileme"
    ),
    InlineChoiceItem(
        prefix = "Growing up in a drought-stricken village, the family endured severe financial ",
        optionA = "hardship",
        optionB = "ambition",
        correctOption = "hardship",
        suffix = " throughout the decade.",
        emoji = "🌧️",
        promptHint = "sıkıntı / meşakkat"
    ),
    InlineChoiceItem(
        prefix = "Her incredible psychological ",
        optionA = "resilience",
        optionB = "hurdle",
        correctOption = "resilience",
        suffix = " allowed her to bounce back quickly after losing her business.",
        emoji = "🌱",
        promptHint = "toparlanma gücü / yılmazlık"
    ),
    InlineChoiceItem(
        prefix = "Publishing a minor paper in an academic journal served as a valuable ",
        optionA = "stepping stone",
        optionB = "breakthrough",
        correctOption = "stepping stone",
        suffix = " toward earning a research fellowship.",
        emoji = "🪜",
        promptHint = "basamak / sıçrama tahtası"
    ),
    InlineChoiceItem(
        prefix = "Signing a contract with his favorite European football club was an absolute dream ",
        optionA = "come true",
        optionB = "setback",
        correctOption = "come true",
        suffix = " for the young striker.",
        emoji = "✨",
        promptHint = "rüyanın gerçek olması"
    ),
    InlineChoiceItem(
        prefix = "He resigned from his comfortable office role to actively ",
        optionA = "pursue",
        optionB = "face",
        correctOption = "pursue",
        suffix = " his lifelong dream of writing novels.",
        emoji = "🚴",
        promptHint = "hayalinin peşinden gitmek"
    ),
    InlineChoiceItem(
        prefix = "Despite facing strong competition from international conglomerates, the small firm managed to ",
        optionA = "pull",
        optionB = "deal",
        correctOption = "pull",
        suffix = " the deal off.",
        emoji = "🎩",
        promptHint = "zoru başarmak (pull off)"
    ),
    InlineChoiceItem(
        prefix = "You will never achieve your full potential as an athlete unless you consistently ",
        optionA = "believe",
        optionB = "persevere",
        correctOption = "believe",
        suffix = " in your own skills.",
        emoji = "💖",
        promptHint = "kendine inanmak"
    ),
    InlineChoiceItem(
        prefix = "His final exam scores were so extraordinary that they completely ",
        optionA = "exceeded",
        optionB = "overcame",
        correctOption = "exceeded",
        suffix = " everyone's expectations.",
        emoji = "🚀",
        promptHint = "beklentileri aşmak"
    )
)

val b2Topic12InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "Ever since her first science fair, she possessed a burning ",
        optionA = "ambition",
        optionB = "hardship",
        correctOption = "ambition",
        suffix = " to discover a cure for tropical diseases.",
        emoji = "🔥",
        promptHint = "içip yakan büyük hırs"
    ),
    InlineChoiceItem(
        prefix = "The young athlete had to clear several bureaucratic ",
        optionA = "hurdles",
        optionB = "breakthroughs",
        correctOption = "hurdles",
        suffix = " before being allowed to register for the tournament.",
        emoji = "🚧",
        promptHint = "aşılması gereken engeller"
    ),
    InlineChoiceItem(
        prefix = "He works fourteen hours a day because his unwavering personal ",
        optionA = "determination",
        optionB = "setback",
        correctOption = "determination",
        suffix = " drives him toward excellence.",
        emoji = "💪",
        promptHint = "azim / kararlılık"
    ),
    InlineChoiceItem(
        prefix = "After five years of relentless laboratory experimentation, the team achieved a monumental scientific ",
        optionA = "breakthrough",
        optionB = "stepping stone",
        correctOption = "breakthrough",
        suffix = ".",
        emoji = "💡",
        promptHint = "çığır açan buluş"
    ),
    InlineChoiceItem(
        prefix = "Graduating top of her class while working two evening jobs was an astonishing personal ",
        optionA = "accomplishment",
        optionB = "hurdle",
        correctOption = "accomplishment",
        suffix = ".",
        emoji = "🏆",
        promptHint = "büyük başarı / kazanım"
    ),
    InlineChoiceItem(
        prefix = "Every entrepreneur must eventually ",
        optionA = "face",
        optionB = "pull off",
        correctOption = "face",
        suffix = " the uncomfortable financial realities of a volatile market.",
        emoji = "🦁",
        promptHint = "gerçeklerle yüzleşmek"
    ),
    InlineChoiceItem(
        prefix = "The customer support desk worked overtime to effectively ",
        optionA = "deal",
        optionB = "pursue",
        correctOption = "deal",
        suffix = " with incoming technical complaints.",
        emoji = "🛠️",
        promptHint = "sorunlarla başa çıkmak"
    ),
    InlineChoiceItem(
        prefix = "Through focused practice and technical adjustments, she finally ",
        optionA = "succeeded",
        optionB = "attempted",
        correctOption = "succeeded",
        suffix = " in mastering the backflip.",
        emoji = "🌟",
        promptHint = "başarmak (succeed in)"
    ),
    InlineChoiceItem(
        prefix = "He demonstrated that it is possible to ",
        optionA = "overcome",
        optionB = "exceed",
        correctOption = "overcome",
        suffix = " difficult physical hurdles through disciplined rehabilitation.",
        emoji = "🌈",
        promptHint = "engelleri aşmak"
    ),
    InlineChoiceItem(
        prefix = "Learning advanced computer algorithms is grueling, but you must ",
        optionA = "persevere",
        optionB = "push off",
        correctOption = "persevere",
        suffix = " and refuse to give up.",
        emoji = "⚓",
        promptHint = "sebat etmek / pes etmemek"
    )
)

val b2Topic12TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq1_1",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "An unexpected impediment, delay, or temporary reversal that halts the steady momentum of a project is a _____.",
        optionA = "setback",
        optionB = "breakthrough",
        optionC = "stepping stone",
        optionD = "goal",
        correctOption = "A",
        explanation = "İlerlemeyi geciktiren veya durduran beklenmedik aksilik ya da gerilemeye 'setback' denir.",
        illustrationEmoji = "⚠️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq1_2",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "The innate psychological capacity to endure adversity, absorb shocks, and recover vigor following trauma is _____.",
        optionA = "resilience",
        optionB = "hardship",
        optionC = "hurdle",
        optionD = "ambition",
        correctOption = "A",
        explanation = "Zorluklar ve travmalar karşısında toparlanıp eski gücünü kazanma yetisine 'resilience' (yılmazlık / psikolojik sağlamlık) denir.",
        illustrationEmoji = "🌱"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq1_3",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "A significant, revolutionary advance or revelatory discovery that dramatically alters a stagnant situation is a _____.",
        optionA = "breakthrough",
        optionB = "setback",
        optionC = "hardship",
        optionD = "dream",
        correctOption = "A",
        explanation = "Tıkanmış bir durumu kökten değiştiren çığır açıcı büyük buluş veya ilerlemeye 'breakthrough' denir.",
        illustrationEmoji = "💡"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq1_4",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "A finished achievement or successful performance in which an individual takes legitimate pride is an _____.",
        optionA = "accomplishment",
        optionB = "hurdle",
        optionC = "ambition",
        optionD = "attempt",
        correctOption = "A",
        explanation = "Kişinin elde ettiği ve gurur duyduğu başarı ve kazanıma 'accomplishment' denir.",
        illustrationEmoji = "🏆"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq1_5",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "An intermediate, minor position or achievement that facilitates future upward progress toward a higher goal is a _____.",
        optionA = "stepping stone",
        optionB = "setback",
        optionC = "hardship",
        optionD = "determination",
        correctOption = "A",
        explanation = "Daha büyük bir amaca ulaşmada basamak ve sıçrama tahtası görevi gören adıma 'stepping stone' denir.",
        illustrationEmoji = "🪜"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq1_6",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "To accomplish an extraordinarily difficult, intricate, or audacious objective successfully is to _____ it off.",
        optionA = "pull",
        optionB = "deal",
        optionC = "face",
        optionD = "push",
        correctOption = "A",
        explanation = "Zor, riskli veya karmaşık bir işin üstesinden tereyağından kıl çeker gibi gelmeye 'pull it off' denir.",
        illustrationEmoji = "🎩"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq1_7",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "To firmly refuse to capitulate, maintaining continuous exertion despite mounting obstacles and fatigue, is to _____.",
        optionA = "persevere",
        optionB = "attempt",
        optionC = "face",
        optionD = "setback",
        correctOption = "A",
        explanation = "Tüm güçlüklere rağmen vazgeçmeyip sebat etmeye 'persevere' denir.",
        illustrationEmoji = "⚓"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq1_8",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "To achieve a standard of performance noticeably superior to what peers or managers originally anticipated is to _____ expectations.",
        optionA = "exceed",
        optionB = "pursue",
        optionC = "deal with",
        optionD = "believe",
        correctOption = "A",
        explanation = "Beklentilerin çok ötesine geçmeye 'exceed expectations' denir.",
        illustrationEmoji = "🚀"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq1_9",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "A persistent, intense, and consuming lifelong aspiration to attain greatness in a chosen field is a _____ ambition.",
        optionA = "burning",
        optionB = "stepping",
        optionC = "overcoming",
        optionD = "pulling",
        correctOption = "A",
        explanation = "Tutkulu, insanı içten içe yakıp harekete geçiren büyük hedefe 'burning ambition' denir.",
        illustrationEmoji = "🔥"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq1_10",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "Severe material deprivation, destitution, or painful adversity that tests physical endurance is classified as _____.",
        optionA = "hardship",
        optionB = "breakthrough",
        optionC = "accomplishment",
        optionD = "stepping stone",
        correctOption = "A",
        explanation = "Yoksulluk ve çetin yaşam koşulları gibi katlanılması zor sıkıntılara 'hardship' denir.",
        illustrationEmoji = "🌧️"
    )
)

val b2Topic12TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq2_1",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "A specific milestone, target, or outcome toward which an individual purposefully directs energy and strategy is a _____.",
        optionA = "goal",
        optionB = "setback",
        optionC = "hardship",
        optionD = "hurdle",
        correctOption = "A",
        explanation = "Ulaşılmak için plan yapılan belirli bir sonuca veya hedefe 'goal' denir.",
        illustrationEmoji = "🎯"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq2_2",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "An objective barrier, complication, or difficulty that must be navigated and conquered to move forward is a _____.",
        optionA = "hurdle",
        optionB = "breakthrough",
        optionC = "accomplishment",
        optionD = "determination",
        correctOption = "A",
        explanation = "İlerlemek için aşılması gereken sorun veya engele 'hurdle' denir.",
        illustrationEmoji = "🚧"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq2_3",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "The internal psychological drive, enthusiasm, and willingness to expend effort toward fulfilling a purpose is _____.",
        optionA = "motivation",
        optionB = "setback",
        optionC = "hardship",
        optionD = "hurdle",
        correctOption = "A",
        explanation = "Bir hedefe ulaşma arzusu ve içsel şevke 'motivation' (güdü / motivasyon) denir.",
        illustrationEmoji = "⚡"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq2_4",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "Unshakeable firmness of intent and relentless resolve that keeps an individual focused on an end state is _____.",
        optionA = "determination",
        optionB = "setback",
        optionC = "resilience",
        optionD = "hardship",
        correctOption = "A",
        explanation = "Engellere rağmen hedefe bağlı kalmayı sağlayan sarsılmaz kararlılığa 'determination' (azim) denir.",
        illustrationEmoji = "💪"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq2_5",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "An event where an aspiration cherished and sought across years finally materializes into reality is a dream _____.",
        optionA = "come true",
        optionB = "pulled off",
        optionC = "dealt with",
        optionD = "faced down",
        correctOption = "A",
        explanation = "Yıllarca hayal edilen bir şeyin gerçekleşmesine 'dream come true' denir.",
        illustrationEmoji = "✨"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq2_6",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "To confront, acknowledge, and stand directly before a distressing circumstance rather than evading it is to _____ it.",
        optionA = "face",
        optionB = "pull off",
        optionC = "achieve",
        optionD = "persevere",
        correctOption = "A",
        explanation = "Zorluklardan kaçmayıp onlarla doğrudan yüzleşmeye 'face' denir.",
        illustrationEmoji = "🦁"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq2_7",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "To execute deliberate measures to manage, resolve, and untangle a problematic operational situation is to _____ it.",
        optionA = "deal with",
        optionB = "believe in",
        optionC = "exceed",
        optionD = "pursue",
        correctOption = "A",
        explanation = "Bir sorunla ilgilenip çözüm üretmeye ve onunla başa çıkmaya 'deal with' denir.",
        illustrationEmoji = "🛠️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq2_8",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "To successfully conquer, defeat, and rise above an intimidating personal hurdle is to _____ it.",
        optionA = "overcome",
        optionB = "deal with",
        optionC = "attempt",
        optionD = "setback",
        correctOption = "A",
        explanation = "Bir engeli veya güçlüğü başarıyla yenip arkada bırakmaya 'overcome' denir.",
        illustrationEmoji = "🌈"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq2_9",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "To intentionally force your body or intellect beyond comfortable limits to reach superior capability is to _____ yourself.",
        optionA = "push",
        optionB = "pull",
        optionC = "believe",
        optionD = "face",
        correctOption = "A",
        explanation = "Kişinin sınırlarını zorlayıp kendini geliştirmesine 'push yourself' denir.",
        illustrationEmoji = "🏃"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq2_10",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "To bring a cherished lifelong ambition, target, or strategic milestone to complete reality is to _____ a goal.",
        optionA = "achieve",
        optionB = "deal",
        optionC = "attempt",
        optionD = "setback",
        correctOption = "A",
        explanation = "Bir hedefi veya ideali başarıyla gerçekleştirmeye 'achieve a goal' denir.",
        illustrationEmoji = "🥇"
    )
)

val b2Topic12TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq3_1",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "Unlike his hardworking siblings, Ken lacks _____ and does very little.",
        optionA = "achievement",
        optionB = "motivation",
        optionC = "hardship",
        optionD = "setback",
        correctOption = "B",
        explanation = "Çalışkan kardeşlerinin aksine Ken motivasyondan (motivation) yoksundur.",
        illustrationEmoji = "⚡"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq3_2",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "Mike managed to _____ his addiction with the help of friends and family.",
        optionA = "overcome",
        optionB = "achieve",
        optionC = "fulfil",
        optionD = "attempt",
        correctOption = "A",
        explanation = "Mike bağımlılığını yenmeyi ve aşmayı (overcome) başardı.",
        illustrationEmoji = "🌈"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq3_3",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "You’ll need to _____ harder if you want to win the race.",
        optionA = "succeed in",
        optionB = "attempt",
        optionC = "setback",
        optionD = "push yourself",
        correctOption = "D",
        explanation = "Yarışı kazanmak istiyorsan kendini daha çok zorlaman (push yourself) gerekecek.",
        illustrationEmoji = "🏃"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq3_4",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "We came across numerous _____ which really slowed us down.",
        optionA = "achievements",
        optionB = "hurdles",
        optionC = "breakthroughs",
        optionD = "stepping stones",
        correctOption = "B",
        explanation = "Bizi yavaşlatan çok sayıda engelle (hurdles) karşılaştık.",
        illustrationEmoji = "🚧"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq3_5",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "I’ve always had a _____ to learn to fly a plane.",
        optionA = "hardship",
        optionB = "setback",
        optionC = "burning ambition",
        optionD = "motivation",
        correctOption = "C",
        explanation = "Uçak kullanmayı öğrenmek her zaman içimi yakan büyük bir arzum (burning ambition) olmuştur.",
        illustrationEmoji = "🔥"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq3_6",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "Unless Andy _____ his problems, he is unlikely to make much progress.",
        optionA = "achieves",
        optionB = "succeeds in",
        optionC = "believes in",
        optionD = "faces",
        correctOption = "D",
        explanation = "Andy sorunlarıyla yüzleşmedikçe (faces) ilerleme kaydetmesi zordur.",
        illustrationEmoji = "🦁"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq3_7",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "I am proud of my daughter for everything she has _____.",
        optionA = "achieved",
        optionB = "fulfilled",
        optionC = "persevered",
        optionD = "pushed herself",
        correctOption = "A",
        explanation = "Kızımla başardığı (achieved) her şey için gurur duyuyorum.",
        illustrationEmoji = "🥇"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq3_8",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "Unless you _____ yourself, you’re unlikely to succeed.",
        optionA = "overcome",
        optionB = "succeed in",
        optionC = "achieve",
        optionD = "believe in",
        correctOption = "D",
        explanation = "Kendine inanmadıkça (believe in yourself) başarılı olamazsın.",
        illustrationEmoji = "💖"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq3_9",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "My wife has helped me _____ the problems I’ve faced during my career.",
        optionA = "succeed in",
        optionB = "setback",
        optionC = "deal with",
        optionD = "achieve",
        correctOption = "C",
        explanation = "Eşim kariyerimdeki sorunlarla başa çıkmamda (deal with) bana yardım etti.",
        illustrationEmoji = "🛠️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t12_tq3_10",
        unitTitle = "B2 Topic 12: Challenges and achievements",
        questionText = "The discovery of the gene was a fantastic _____ in our research.",
        optionA = "lifelong ambition",
        optionB = "hardship",
        optionC = "breakthrough",
        optionD = "push through",
        correctOption = "C",
        explanation = "Genin keşfi araştırmamızda fantastik bir dönüm noktası / büyük buluş (breakthrough) oldu.",
        illustrationEmoji = "💡"
    )
)

