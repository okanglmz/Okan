package com.example.data.cefr

import com.example.data.model.BlankFillItem
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.InlineChoiceItem

// ==========================================
// B1 Topic 1: More daily routines
// ==========================================

val b1Topic1BlankFill1WordBank = listOf(
    "check your phone", "commute", "feed the dog", "have a shave", "hit the snooze button",
    "make your own lunch", "revise for a test", "set an alarm", "skip breakfast", "walk the dog"
)

val b1Topic1BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1_t1_bf1_1",
        label = "1.",
        beforeBlank = "Don't forget to ",
        afterBlank = " for 7:00 a.m., or you might oversleep and miss your morning train.",
        correctAnswer = "set an alarm",
        hintTr = "alarm kurmak",
        emoji = "⏰"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf1_2",
        label = "2.",
        beforeBlank = "When the buzzer sounds, resist the urge to ",
        afterBlank = " three times; just get out of bed!",
        correctAnswer = "hit the snooze button",
        hintTr = "erteleme butonuna basmak",
        emoji = "😴"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf1_3",
        label = "3.",
        beforeBlank = "He uses a quality razor and soothing foam to ",
        afterBlank = " before eating his morning cereal.",
        correctAnswer = "have a shave",
        hintTr = "tıraş olmak",
        emoji = "🪒"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf1_4",
        label = "4.",
        beforeBlank = "The minute she opens her eyes, she reaches for the nightstand to ",
        afterBlank = " for unread messages.",
        correctAnswer = "check your phone",
        hintTr = "telefonuna bakmak / kontrol etmek",
        emoji = "📱"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf1_5",
        label = "5.",
        beforeBlank = "It is never a healthy idea to ",
        afterBlank = " because your brain requires energy for morning classes.",
        correctAnswer = "skip breakfast",
        hintTr = "kahvaltıyı atlamak",
        emoji = "🥣"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf1_6",
        label = "6.",
        beforeBlank = "You can save lots of money if you ",
        afterBlank = " with fresh bread and salad rather than buying fast food.",
        correctAnswer = "make your own lunch",
        hintTr = "kendi yemeğini hazırlamak",
        emoji = "🥪"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf1_7",
        label = "7.",
        beforeBlank = "Did you remember to ",
        afterBlank = " with dry kibble and water before leaving for work?",
        correctAnswer = "feed the dog",
        hintTr = "köpeği beslemek",
        emoji = "🐕"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf1_8",
        label = "8.",
        beforeBlank = "My father loves to ",
        afterBlank = " along the riverside park every morning for fresh air and exercise.",
        correctAnswer = "walk the dog",
        hintTr = "köpeği gezdirmek",
        emoji = "🦮"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf1_9",
        label = "9.",
        beforeBlank = "Thousands of office workers ",
        afterBlank = " into the city center every day by rail and underground.",
        correctAnswer = "commute",
        hintTr = "işe/okula gidip gelmek",
        emoji = "🚆"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf1_10",
        label = "10.",
        beforeBlank = "I plan to stay in the library all afternoon to ",
        afterBlank = " for my Friday biology examination.",
        correctAnswer = "revise for a test",
        hintTr = "sınava çalışmak / tekrar etmek",
        emoji = "📚"
    )
)

val b1Topic1BlankFill2WordBank = listOf(
    "chill on the sofa", "fall asleep", "grab a coffee", "have a lunch break", "have an early night",
    "run errands", "sleep in", "stay late at work", "stay up late", "take a nap"
)

val b1Topic1BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1_t1_bf2_1",
        label = "1.",
        beforeBlank = "At half past twelve, we usually step away from our computer screens to ",
        afterBlank = " in the canteen.",
        correctAnswer = "have a lunch break",
        hintTr = "öğle molası vermek",
        emoji = "🥪"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf2_2",
        label = "2.",
        beforeBlank = "Let's stop at the corner cafe on our walk to the office to ",
        afterBlank = " and a fresh muffin.",
        correctAnswer = "grab a coffee",
        hintTr = "ayaküstü kahve almak",
        emoji = "☕"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf2_3",
        label = "3.",
        beforeBlank = "The manager asked three members of the engineering team to ",
        afterBlank = " to meet the client deadline.",
        correctAnswer = "stay late at work",
        hintTr = "işte geç saate kadar kalmak",
        emoji = "🏢"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf2_4",
        label = "4.",
        beforeBlank = "Saturday morning is my designated time to ",
        afterBlank = " like banking, visiting the dry cleaner, and posting parcels.",
        correctAnswer = "run errands",
        hintTr = "gündelik ayak işlerini halletmek",
        emoji = "🛍️"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf2_5",
        label = "5.",
        beforeBlank = "After a strenuous workout and a warm shower, I just want to ",
        afterBlank = " and watch nature documentaries.",
        correctAnswer = "chill on the sofa",
        hintTr = "koltukta dinlenmek / yayılmak",
        emoji = "🛋️"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf2_6",
        label = "6.",
        beforeBlank = "My elderly grandfather always likes to ",
        afterBlank = " for twenty minutes in the living room after eating lunch.",
        correctAnswer = "take a nap",
        hintTr = "şekerleme yapmak / kestirmek",
        emoji = "💤"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf2_7",
        label = "7.",
        beforeBlank = "I have a big presentation at eight tomorrow morning, so I will definitely ",
        afterBlank = " tonight.",
        correctAnswer = "have an early night",
        hintTr = "erken yatmak",
        emoji = "🌙"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf2_8",
        label = "8.",
        beforeBlank = "Teenagers often ",
        afterBlank = " on Friday nights playing online multiplayer games with friends.",
        correctAnswer = "stay up late",
        hintTr = "gece geç saatlere kadar oturmak",
        emoji = "🦉"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf2_9",
        label = "9.",
        beforeBlank = "Tomorrow is Sunday, which means nobody has work and everyone can ",
        afterBlank = " until ten in the morning.",
        correctAnswer = "sleep in",
        hintTr = "sabah geç uyanmak / uykunun tadını çıkarmak",
        emoji = "🛌"
    ),
    BlankFillItem(
        id = "cefr_b1_t1_bf2_10",
        label = "10.",
        beforeBlank = "The soothing rhythm of rain tapping against the window pane helped me ",
        afterBlank = " peacefully.",
        correctAnswer = "fall asleep",
        hintTr = "uykuya dalmak",
        emoji = "✨"
    )
)

val b1Topic1InlineChoicesStep1 = listOf(
    InlineChoiceItem("I always ", "set an alarm", "hit the snooze button", "set an alarm", " for 6:30 a.m. so I don't miss my train.", "⏰", "alarm kurmak"),
    InlineChoiceItem("When the clock buzzer sounds, he often reaches out to ", "hit the snooze button", "sleep in", "hit the snooze button", " for nine more minutes.", "😴", "erteleme butonuna basmak"),
    InlineChoiceItem("He uses warm water and shaving cream to ", "have a shave", "skip breakfast", "have a shave", " every morning.", "🪒", "tıraş olmak"),
    InlineChoiceItem("The first thing she does upon waking up is ", "check her phone", "commute", "check her phone", " for overnight text messages.", "📱", "telefonuna bakmak"),
    InlineChoiceItem("If you are in a rush and leave home without eating, you ", "skip breakfast", "make your own breakfast", "skip breakfast", ".", "🥣", "kahvaltıyı atlamak"),
    InlineChoiceItem("Instead of buying pricey fast food, I prefer to ", "make my own lunch", "stay late", "make my own lunch", " and bring it to work.", "🥪", "kendi yemeğini hazırlamak"),
    InlineChoiceItem("Please don't forget to ", "feed the cat", "walk the dog", "feed the cat", " with fresh biscuits before heading to school.", "🐈", "kediyi beslemek"),
    InlineChoiceItem("Every morning, my father puts on a warm jacket to ", "walk the dog", "take a nap", "walk the dog", " in the neighborhood park.", "🦮", "köpeği gezdirmek"),
    InlineChoiceItem("It takes me over forty-five minutes to ", "commute to work", "revise for a test", "commute to work", " by underground train.", "🚆", "işe gidip gelmek"),
    InlineChoiceItem("She went straight to the study hall to ", "revise for a test", "run errands", "revise for a test", " before tomorrow's history exam.", "📚", "sınava çalışmak")
)

val b1Topic1InlineChoicesStep2 = listOf(
    InlineChoiceItem("At one o'clock, the office employees pause their work to ", "have a lunch break", "have an early night", "have a lunch break", " together.", "🥪", "öğle molası vermek"),
    InlineChoiceItem("I was in a hurry on my way to the station, so I decided to ", "grab a coffee", "fall asleep", "grab a coffee", " from the corner cafe.", "☕", "ayaküstü kahve almak"),
    InlineChoiceItem("The accountant had to ", "stay late at work", "chill on the sofa", "stay late at work", " to finish the monthly financial reports.", "🏢", "işte geç saate kadar kalmak"),
    InlineChoiceItem("On Saturday afternoon, I usually go into town to ", "run errands", "sleep in", "run errands", " like visiting the bank and post office.", "🛍️", "gündelik ayak işlerini halletmek"),
    InlineChoiceItem("After an exhausting day at the hospital, I just want to ", "chill on the sofa", "revise for a test", "chill on the sofa", " and stream a movie.", "🛋️", "koltukta dinlenmek / yayılmak"),
    InlineChoiceItem("Grandpa feels refreshed if he can ", "take a nap", "stay up late", "take a nap", " for half an hour after lunch.", "💤", "şekerleme yapmak / kestirmek"),
    InlineChoiceItem("I have an important interview tomorrow morning, so I'm going to ", "have an early night", "sleep in", "have an early night", ".", "🌙", "erken yatmak"),
    InlineChoiceItem("Students often ", "stay up late", "feed the dog", "stay up late", " during final examination week to review notes.", "🦉", "gece geç saatlere kadar oturmak"),
    InlineChoiceItem("On Sunday mornings, I love to ", "sleep in", "hit the snooze button", "sleep in", " until ten o'clock without setting any alarm.", "🛌", "sabah geç uyanmak / uyumak"),
    InlineChoiceItem("The bedroom was completely dark and quiet, so he quickly managed to ", "fall asleep", "check his messages", "fall asleep", ".", "✨", "uykuya dalmak")
)

val b1Topic1TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t1_q1_1",
        unitTitle = "More daily routines",
        questionText = "1. If you choose a specific time for your clock to ring in the morning, you _____.",
        optionA = "set an alarm",
        optionB = "skip breakfast",
        optionC = "run errands",
        optionD = "take a nap",
        correctOption = "A",
        explanation = "Alarm saatini belirli bir saate ayarlamaya 'set an alarm' (alarm kurmak) denir.",
        illustrationEmoji = "⏰"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q1_2",
        unitTitle = "More daily routines",
        questionText = "2. What does someone do when they 'hit the snooze button'?",
        optionA = "They press a button to delay the alarm and sleep for a few extra minutes.",
        optionB = "They turn off the clock and jump out of bed immediately.",
        optionC = "They set an alarm for the following week.",
        optionD = "They check their work email.",
        correctOption = "A",
        explanation = "'Hit the snooze button', çalan alarmı birkaç dakika erteleyip biraz daha uyumak için erteleme düğmesine basmaktır.",
        illustrationEmoji = "😴"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q1_3",
        unitTitle = "More daily routines",
        questionText = "3. When a person uses a razor to remove hair from their face, they _____.",
        optionA = "have a shave",
        optionB = "have an early night",
        optionC = "chill on the sofa",
        optionD = "grab a snack",
        correctOption = "A",
        explanation = "Yüzdeki sakalları tıraş bıçağı veya makineyle almaya 'have a shave' (tıraş olmak) denir.",
        illustrationEmoji = "🪒"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q1_4",
        unitTitle = "More daily routines",
        questionText = "4. 'She unlocked her smartphone as soon as she opened her eyes to _____.'",
        optionA = "check her messages",
        optionB = "walk the dog",
        optionC = "commute to school",
        optionD = "revise for a test",
        correctOption = "A",
        explanation = "Gelen bildirimleri, mesajları veya e-postaları kontrol etmeye 'check your phone / messages' denir.",
        illustrationEmoji = "📱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q1_5",
        unitTitle = "More daily routines",
        questionText = "5. If you are running late and leave home without eating anything in the morning, you _____.",
        optionA = "skip breakfast",
        optionB = "make your own lunch",
        optionC = "sleep in",
        optionD = "stay up late",
        correctOption = "A",
        explanation = "Sabah bir şey yemeden çıkmak, kahvaltıyı atlamak 'skip breakfast' kalıbıdır.",
        illustrationEmoji = "🥣"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q1_6",
        unitTitle = "More daily routines",
        questionText = "6. Preparing a healthy sandwich or hot meal at home instead of buying takeout is described as _____.",
        optionA = "making your own lunch",
        optionB = "grabbing a coffee",
        optionC = "running errands",
        optionD = "staying late",
        correctOption = "A",
        explanation = "Yemeğini hazır almak yerine evde kendisi hazırlamaya 'make your own breakfast / lunch / dinner' denir.",
        illustrationEmoji = "🍳"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q1_7",
        unitTitle = "More daily routines",
        questionText = "7. Giving food and fresh water to your pet dog or cat every morning is called _____.",
        optionA = "feeding the pet",
        optionB = "walking the dog",
        optionC = "hitting the snooze button",
        optionD = "having a nap",
        correctOption = "A",
        explanation = "Evcil hayvana mama ve su vermeye 'feed the dog / cat' (beslemek) denir.",
        illustrationEmoji = "🐈"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q1_8",
        unitTitle = "More daily routines",
        questionText = "8. Taking your dog outside on a leash for exercise and fresh air is _____.",
        optionA = "walking the dog",
        optionB = "commuting to work",
        optionC = "running errands",
        optionD = "chilling on the sofa",
        correctOption = "A",
        explanation = "Köpeği gezdirmeye ve dışarıda yürütmeye 'walk the dog' denir.",
        illustrationEmoji = "🦮"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q1_9",
        unitTitle = "More daily routines",
        questionText = "9. Traveling between home and work or school each day by train, bus, or car is called _____.",
        optionA = "commuting",
        optionB = "sleeping in",
        optionC = "revising",
        optionD = "shaving",
        correctOption = "A",
        explanation = "Ev ile iş/okul arasındaki düzenli gidiş-geliş seyahatine 'commute' denir.",
        illustrationEmoji = "🚆"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q1_10",
        unitTitle = "More daily routines",
        questionText = "10. Going over class notes and textbooks to prepare for an upcoming examination is _____.",
        optionA = "revising for a test",
        optionB = "running errands",
        optionC = "taking a nap",
        optionD = "hitting snooze",
        correctOption = "A",
        explanation = "Sınava hazırlanmak için konuları ve notları tekrar etmeye 'revise for a test' denir.",
        illustrationEmoji = "📚"
    )
)

val b1Topic1TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t1_q2_1",
        unitTitle = "More daily routines",
        questionText = "1. When employees stop working at midday to eat a meal and relax, they _____.",
        optionA = "have a lunch break",
        optionB = "stay up late",
        optionC = "have an early night",
        optionD = "skip breakfast",
        correctOption = "A",
        explanation = "Öğle yemeği ve dinlenme için işe ara vermeye 'have a lunch break' (öğle molası vermek) denir.",
        illustrationEmoji = "🥪"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q2_2",
        unitTitle = "More daily routines",
        questionText = "2. Quickly buying a takeaway beverage or a light snack on your way to somewhere is _____.",
        optionA = "grabbing a coffee",
        optionB = "commuting",
        optionC = "revising for a test",
        optionD = "falling asleep",
        correctOption = "A",
        explanation = "Acelesi varken çabucak veya ayaküstü kahve/atıştırmalık almaya 'grab a coffee / snack' denir.",
        illustrationEmoji = "☕"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q2_3",
        unitTitle = "More daily routines",
        questionText = "3. Remaining at your workplace past normal office hours to complete pending duties means _____.",
        optionA = "staying late at work",
        optionB = "chilling on the sofa",
        optionC = "sleeping in",
        optionD = "feeding the cat",
        correctOption = "A",
        explanation = "Normal çalışma saatlerinin ötesinde mesaiye kalmaya 'stay late at work' denir.",
        illustrationEmoji = "🏢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q2_4",
        unitTitle = "More daily routines",
        questionText = "4. Going to the supermarket, post office, or dry cleaner to complete daily tasks is _____.",
        optionA = "running errands",
        optionB = "walking the dog",
        optionC = "taking a nap",
        optionD = "having a shave",
        correctOption = "A",
        explanation = "Şehirdeki ufak tefek gündelik işleri ve getir götür işlerini halletmeye 'run errands' denir.",
        illustrationEmoji = "🛍️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q2_5",
        unitTitle = "More daily routines",
        questionText = "5. Lounging comfortably on a couch and watching television without stress is described as _____.",
        optionA = "chilling on the sofa",
        optionB = "setting an alarm",
        optionC = "revising for a test",
        optionD = "commuting",
        correctOption = "A",
        explanation = "Koltukta rahatça uzanıp dinlenmeye 'chill on the sofa / couch' denir.",
        illustrationEmoji = "🛋️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q2_6",
        unitTitle = "More daily routines",
        questionText = "6. A short period of rest and sleep during the daytime to recharge energy is _____.",
        optionA = "taking a nap",
        optionB = "having an early night",
        optionC = "staying up late",
        optionD = "running errands",
        correctOption = "A",
        explanation = "Gündüz yapılan kısa uykuya / şekerlemeye 'take / have a nap' denir.",
        illustrationEmoji = "💤"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q2_7",
        unitTitle = "More daily routines",
        questionText = "7. Going to sleep earlier than your usual bedtime because you feel fatigued means _____.",
        optionA = "having an early night",
        optionB = "sleeping in",
        optionC = "staying up late",
        optionD = "checking your messages",
        correctOption = "A",
        explanation = "Her zamankinden daha erken yatmaya 'have an early night' denir.",
        illustrationEmoji = "🌙"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q2_8",
        unitTitle = "More daily routines",
        questionText = "8. Remaining awake until the middle of the night doing hobbies or work is _____.",
        optionA = "staying up late",
        optionB = "having an early night",
        optionC = "taking a nap",
        optionD = "setting an alarm",
        correctOption = "A",
        explanation = "Gece geç saatlere kadar uyumayıp ayakta oturmaya 'stay up late' denir.",
        illustrationEmoji = "🦉"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q2_9",
        unitTitle = "More daily routines",
        questionText = "9. Staying in bed and waking up much later than usual on weekend mornings is _____.",
        optionA = "sleeping in",
        optionB = "skipping breakfast",
        optionC = "hitting the snooze button",
        optionD = "commuting",
        correctOption = "A",
        explanation = "Sabahları her zamankinden geç uyanıp uykunun tadını çıkarmaya 'sleep in' denir.",
        illustrationEmoji = "🛌"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q2_10",
        unitTitle = "More daily routines",
        questionText = "10. Transitioning into sleep after getting into bed is called _____.",
        optionA = "getting to sleep / falling asleep",
        optionB = "checking your phone",
        optionC = "chilling on the couch",
        optionD = "running errands",
        correctOption = "A",
        explanation = "Uyku durumuna geçmeye, uykuya dalmaya 'get to sleep' veya 'fall asleep' denir.",
        illustrationEmoji = "✨"
    )
)

val b1Topic1TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t1_q3_1",
        unitTitle = "More daily routines",
        questionText = "1. 'My alarm rings at 7:00 a.m., but I always _____ twice to gain an extra ten minutes of sleep.'",
        optionA = "hit the snooze button",
        optionB = "sleep in",
        optionC = "skip breakfast",
        optionD = "have an early night",
        correctOption = "A",
        explanation = "Alarm çalınca birkaç dakika daha uyumak için erteleme butonuna basmak: 'hit the snooze button'.",
        illustrationEmoji = "😴"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q3_2",
        unitTitle = "More daily routines",
        questionText = "2. 'If you constantly _____, your metabolism suffers and you will feel sluggish by midday.'",
        optionA = "skip breakfast",
        optionB = "feed the cat",
        optionC = "take a nap",
        optionD = "commute by train",
        correctOption = "A",
        explanation = "Sabah kahvaltısını sürekli yapmamak / atlamak: 'skip breakfast'.",
        illustrationEmoji = "🥣"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q3_3",
        unitTitle = "More daily routines",
        questionText = "3. 'Jack drives forty minutes along the motorway every morning to _____ at his downtown office.'",
        optionA = "commute to work",
        optionB = "chill on the sofa",
        optionC = "run errands",
        optionD = "fall asleep",
        correctOption = "A",
        explanation = "Her gün işe gitmek için yolculuk yapmaya 'commute to work' denir.",
        illustrationEmoji = "🚆"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q3_4",
        unitTitle = "More daily routines",
        questionText = "4. 'Can you help me _____? We need to collect dry cleaning and pick up a prescription at the chemist.'",
        optionA = "run errands",
        optionB = "take a nap",
        optionC = "revise for a test",
        optionD = "set an alarm",
        correctOption = "A",
        explanation = "Eczane ve kuru temizleme gibi günlük işleri halletmeye 'run errands' denir.",
        illustrationEmoji = "🛍️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q3_5",
        unitTitle = "More daily routines",
        questionText = "5. 'I have a critical chemistry examination on Friday, so I must stay in my room to _____.'",
        optionA = "revise for the test",
        optionB = "sleep in",
        optionC = "have a shave",
        optionD = "chill on the couch",
        correctOption = "A",
        explanation = "Sınava hazırlık için ders konularını tekrar etmek: 'revise for the test'.",
        illustrationEmoji = "📚"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q3_6",
        unitTitle = "More daily routines",
        questionText = "6. 'On Friday evenings, my sister loves to put on comfortable clothes and _____ while watching a TV show.'",
        optionA = "chill on the sofa",
        optionB = "stay late at work",
        optionC = "commute",
        optionD = "hit snooze",
        correctOption = "A",
        explanation = "Koltukta yayılıp rahatlamak: 'chill on the sofa'.",
        illustrationEmoji = "🛋️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q3_7",
        unitTitle = "More daily routines",
        questionText = "7. 'The baby was irritable, so the mother put her down in the crib to _____.'",
        optionA = "take a nap",
        optionB = "stay up late",
        optionC = "run errands",
        optionD = "walk the dog",
        correctOption = "A",
        explanation = "Gündüz kestirmesi / kısa uyku: 'take a nap'.",
        illustrationEmoji = "💤"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q3_8",
        unitTitle = "More daily routines",
        questionText = "8. 'We have to be at the airport at 5:00 a.m. tomorrow, so we definitely need to _____ tonight.'",
        optionA = "have an early night",
        optionB = "stay up late",
        optionC = "sleep in",
        optionD = "grab a coffee",
        correctOption = "A",
        explanation = "Sabah çok erken kalkılacağı için bu gece erkenden yatmak: 'have an early night'.",
        illustrationEmoji = "🌙"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q3_9",
        unitTitle = "More daily routines",
        questionText = "9. 'Tomorrow is a public holiday, meaning no alarm will ring and we can _____ until noon.'",
        optionA = "sleep in",
        optionB = "skip breakfast",
        optionC = "hit snooze",
        optionD = "commute",
        correctOption = "A",
        explanation = "Tatil gününde sabah geç saate kadar uyumak: 'sleep in'.",
        illustrationEmoji = "🛌"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t1_q3_10",
        unitTitle = "More daily routines",
        questionText = "10. 'The loud music from the neighbor's party made it nearly impossible for him to _____.'",
        optionA = "fall asleep",
        optionB = "feed the dog",
        optionC = "walk the dog",
        optionD = "check his phone",
        correctOption = "A",
        explanation = "Gürültü yüzünden uykuya dalamamak: 'fall asleep' / 'get to sleep'.",
        illustrationEmoji = "✨"
    )
)

// ==========================================
// B1 Topic 2: Relationships
// ==========================================

val b1Topic2BlankFill1WordBank = listOf(
    "acquaintance", "best friend", "blind date", "close friend", "colleague",
    "couple", "date", "ex", "flatmate", "husband"
)

val b1Topic2BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1_t2_bf1_1",
        label = "1.",
        beforeBlank = "He is not someone I know well; he is merely an ",
        afterBlank = " from my local fitness gym.",
        correctAnswer = "acquaintance",
        hintTr = "tanıdık (yakın olmayan)",
        emoji = "👥"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf1_2",
        label = "2.",
        beforeBlank = "I always confide my deepest feelings in my ",
        afterBlank = " because she never judges me.",
        correctAnswer = "close friend",
        hintTr = "yakın arkadaş / dert ortağı",
        emoji = "🤝"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf1_3",
        label = "3.",
        beforeBlank = "Leo is my ",
        afterBlank = "; we grew up on the same street and feel like brothers.",
        correctAnswer = "best friend",
        hintTr = "en yakın / en iyi arkadaş",
        emoji = "🌟"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf1_4",
        label = "4.",
        beforeBlank = "A helpful ",
        afterBlank = " from the marketing department assisted me with the project slides.",
        correctAnswer = "colleague",
        hintTr = "iş arkadaşı / meslektaş",
        emoji = "💼"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf1_5",
        label = "5.",
        beforeBlank = "My ",
        afterBlank = " and I take turns vacuuming the living room and taking out the trash.",
        correctAnswer = "flatmate",
        hintTr = "ev arkadaşı / oda arkadaşı",
        emoji = "🏠"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf1_6",
        label = "6.",
        beforeBlank = "They have been in love for five years and make such an adorable ",
        afterBlank = ".",
        correctAnswer = "couple",
        hintTr = "çift",
        emoji = "💑"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf1_7",
        label = "7.",
        beforeBlank = "Her ",
        afterBlank = " cooked a wonderful anniversary dinner to celebrate their tenth year of marriage.",
        correctAnswer = "husband",
        hintTr = "eş / koca",
        emoji = "🤵"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf1_8",
        label = "8.",
        beforeBlank = "Although they parted ways last spring, she remains polite whenever she sees her ",
        afterBlank = ".",
        correctAnswer = "ex",
        hintTr = "eski sevgili / eski eş",
        emoji = "💔"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf1_9",
        label = "9.",
        beforeBlank = "They shared candles and soft music on their very first romantic ",
        afterBlank = " together.",
        correctAnswer = "date",
        hintTr = "romantik randevu",
        emoji = "🌹"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf1_10",
        label = "10.",
        beforeBlank = "I had butterflies before our ",
        afterBlank = ", since neither of us had ever seen a picture of the other.",
        correctAnswer = "blind date",
        hintTr = "kör randevu",
        emoji = "🕶️"
    )
)

val b1Topic2BlankFill2WordBank = listOf(
    "break up", "fall out with", "get married", "get on well", "get to know",
    "go out with", "hang out", "have a crush on", "have an affair", "propose"
)

val b1Topic2BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1_t2_bf2_1",
        label = "1.",
        beforeBlank = "It takes several honest conversations to truly ",
        afterBlank = " someone's authentic personality.",
        correctAnswer = "get to know",
        hintTr = "yakından tanımak",
        emoji = "🔍"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf2_2",
        label = "2.",
        beforeBlank = "Fortunately, our new department members ",
        afterBlank = " and support each other smoothly.",
        correctAnswer = "get on well",
        hintTr = "iyi anlaşmak / iyi geçinmek",
        emoji = "😊"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf2_3",
        label = "3.",
        beforeBlank = "On Saturday evenings, high school friends love to ",
        afterBlank = " at the town square pizzeria.",
        correctAnswer = "hang out",
        hintTr = "takılmak / vakit geçirmek",
        emoji = "☕"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf2_4",
        label = "4.",
        beforeBlank = "He finally gathered enough courage to ask her to ",
        afterBlank = " him this weekend.",
        correctAnswer = "go out with",
        hintTr = "biriyle çıkmak",
        emoji = "💖"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf2_5",
        label = "5.",
        beforeBlank = "Judging by how shy he acts around her, he seems to ",
        afterBlank = " the chemistry lab tutor.",
        correctAnswer = "have a crush on",
        hintTr = "birine platonik ilgi duymak / abayı yakmak",
        emoji = "💘"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf2_6",
        label = "6.",
        beforeBlank = "He chose a scenic hilltop overlooking the ocean to ",
        afterBlank = " with a sparkling diamond ring.",
        correctAnswer = "propose",
        hintTr = "evlilik teklif etmek",
        emoji = "💍"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf2_7",
        label = "7.",
        beforeBlank = "After being engaged for two years, the happy couple plan to ",
        afterBlank = " next June.",
        correctAnswer = "get married",
        hintTr = "evlenmek",
        emoji = "💒"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf2_8",
        label = "8.",
        beforeBlank = "After realizing their long-term goals differed, they mutually chose to ",
        afterBlank = ".",
        correctAnswer = "break up",
        hintTr = "ayrılmak",
        emoji = "💔"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf2_9",
        label = "9.",
        beforeBlank = "The marriage crumbled when evidence showed that one spouse had decided to ",
        afterBlank = ".",
        correctAnswer = "have an affair",
        hintTr = "yasak ilişki yaşamak / aldatmak",
        emoji = "🤫"
    ),
    BlankFillItem(
        id = "cefr_b1_t2_bf2_10",
        label = "10.",
        beforeBlank = "It is heartbreaking when two lifelong friends ",
        afterBlank = " each other over a small financial dispute.",
        correctAnswer = "fall out with",
        hintTr = "kavga edip arası bozulmak",
        emoji = "⚡"
    )
)

val b1Topic2InlineChoicesStep1 = listOf(
    InlineChoiceItem("A person you know casually, but who is not a close friend, is an ", "acquaintance", "ex", "acquaintance", ".", "👥", "tanıdık (yakın olmayan)"),
    InlineChoiceItem("You can confide in a ", "close friend", "colleague", "close friend", " because you trust them with private matters.", "🤝", "yakın arkadaş"),
    InlineChoiceItem("Sam is my ", "best friend", "date", "best friend", "; he is closer to me than anyone else.", "🌟", "en yakın arkadaş"),
    InlineChoiceItem("A person who works at the same firm or department as you is your ", "colleague", "flatmate", "colleague", ".", "💼", "iş arkadaşı / meslektaş"),
    InlineChoiceItem("I share an apartment and divide the bills with my ", "flatmate", "husband", "flatmate", ".", "🏠", "ev arkadaşı / oda arkadaşı"),
    InlineChoiceItem("Jack and Emma have been together for two years; they are a lovely ", "couple", "colleague", "couple", ".", "💑", "çift"),
    InlineChoiceItem("A married woman in relation to her spouse is his ", "wife", "partner", "wife", ".", "👰", "eş / hanım"),
    InlineChoiceItem("A married man in relation to his spouse is her ", "husband", "ex", "husband", ".", "🤵", "eş / koca"),
    InlineChoiceItem("A person you were once in a romantic relationship with is your ", "ex", "date", "ex", ".", "💔", "eski sevgili / eski eş"),
    InlineChoiceItem("If you have never seen or met the person before your romantic meeting, it is a ", "blind date", "close friend", "blind date", ".", "🕶️", "kör randevu")
)

val b1Topic2InlineChoicesStep2 = listOf(
    InlineChoiceItem("Taking long walks together gave them a chance to ", "get to know", "lose touch", "get to know", " each other deeply.", "🔍", "yakından tanımak"),
    InlineChoiceItem("Fortunately, my sister and her new in-laws ", "get on well", "fall out with", "get on well", " and enjoy spending time together.", "😊", "iyi anlaşmak"),
    InlineChoiceItem("College students frequently ", "hang out", "have an affair", "hang out", " in the student lounge between lectures.", "☕", "takılmak / vakit geçirmek"),
    InlineChoiceItem("Liam was delighted when Sophie agreed to ", "go out with", "propose", "go out with", " him on a dinner date.", "💖", "biriyle çıkmak"),
    InlineChoiceItem("He blushes whenever she enters the room because he ", "has a crush on", "keeps in touch", "has a crush on", " her.", "💘", "birine abayı yakmak"),
    InlineChoiceItem("He got down on bended knee to ", "propose", "break up", "propose", " with a vintage diamond ring.", "💍", "evlilik teklif etmek"),
    InlineChoiceItem("They exchanged wedding vows and ", "got married", "lost touch", "got married", " surrounded by family and friends.", "💒", "evlenmek"),
    InlineChoiceItem("After realizing they wanted different futures, the pair chose to ", "break up", "hang out", "break up", ".", "💔", "ayrılmak"),
    InlineChoiceItem("Modern messaging apps make it simple to ", "keep in touch", "lose touch", "keep in touch", " with relatives across the globe.", "📱", "iletişimde kalmak"),
    InlineChoiceItem("They stopped speaking to each other after they ", "fell out with", "got on well", "fell out with", " each other over money.", "⚡", "kavga edip küsmek")
)

val b1Topic2TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t2_q1_1",
        unitTitle = "Relationships",
        questionText = "1. Someone you know casually, but who is not a close friend, is an _____.",
        optionA = "acquaintance",
        optionB = "flatmate",
        optionC = "ex",
        optionD = "husband",
        correctOption = "A",
        explanation = "Sadece tanınan ama yakın arkadaş olmayan kişiye 'acquaintance' (tanıdık) denir.",
        illustrationEmoji = "👥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q1_2",
        unitTitle = "Relationships",
        questionText = "2. A person with whom you spend a lot of time and share personal thoughts and secrets is a _____.",
        optionA = "close friend",
        optionB = "colleague",
        optionC = "blind date",
        optionD = "stranger",
        correctOption = "A",
        explanation = "Kendisiyle sırlar ve dertler paylaşılan samimi dosta 'close friend' (yakın arkadaş) denir.",
        illustrationEmoji = "🤝"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q1_3",
        unitTitle = "Relationships",
        questionText = "3. Your closest friend of all, who often feels like a member of your own family, is your _____.",
        optionA = "colleague",
        optionB = "best friend",
        optionC = "flatmate",
        optionD = "ex",
        correctOption = "B",
        explanation = "Adeta aileden biri gibi en çok değer verilen dosta 'best friend' (en iyi / en yakın arkadaş) denir.",
        illustrationEmoji = "🌟"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q1_4",
        unitTitle = "Relationships",
        questionText = "4. A person you work alongside at your office or company is called a _____.",
        optionA = "flatmate",
        optionB = "date",
        optionC = "colleague",
        optionD = "husband",
        correctOption = "C",
        explanation = "İş yerinde birlikte çalışılan kişiye 'colleague' (meslektaş / iş arkadaşı, co-worker) denir.",
        illustrationEmoji = "💼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q1_5",
        unitTitle = "Relationships",
        questionText = "5. A person with whom you share a rented flat or apartment is your _____.",
        optionA = "acquaintance",
        optionB = "ex",
        optionC = "partner",
        optionD = "flatmate",
        correctOption = "D",
        explanation = "Evi veya daireyi paylaştığınız oda/ev arkadaşına 'flatmate' (roommate) denir.",
        illustrationEmoji = "🏠"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q1_6",
        unitTitle = "Relationships",
        questionText = "6. Two people who are in a romantic relationship together are referred to as a _____.",
        optionA = "couple",
        optionB = "colleague",
        optionC = "crowd",
        optionD = "team",
        correctOption = "A",
        explanation = "Romantik bir ilişkide olan iki kişiye 'couple' (çift) denir.",
        illustrationEmoji = "💑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q1_7",
        unitTitle = "Relationships",
        questionText = "7. A married woman in relation to her spouse is called a _____.",
        optionA = "flatmate",
        optionB = "wife",
        optionC = "ex",
        optionD = "colleague",
        correctOption = "B",
        explanation = "Evli kadına eşine kıyasla 'wife' (hanım / eş) denir.",
        illustrationEmoji = "👰"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q1_8",
        unitTitle = "Relationships",
        questionText = "8. A married man in relation to his spouse is called a _____.",
        optionA = "date",
        optionB = "blind date",
        optionC = "husband",
        optionD = "acquaintance",
        correctOption = "C",
        explanation = "Evli erkeğe eşine kıyasla 'husband' (koca / eş) denir.",
        illustrationEmoji = "🤵"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q1_9",
        unitTitle = "Relationships",
        questionText = "9. A person you live with or are having a serious committed relationship with can be referred to as your _____.",
        optionA = "ex",
        optionB = "colleague",
        optionC = "flatmate",
        optionD = "partner",
        correctOption = "D",
        explanation = "Birlikte yaşanılan veya evli olunan hayat arkadaşına genel anlamda 'partner' denir.",
        illustrationEmoji = "🤍"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q1_10",
        unitTitle = "Relationships",
        questionText = "10. A person you were once in a romantic relationship with is your _____.",
        optionA = "ex",
        optionB = "husband",
        optionC = "wife",
        optionD = "close friend",
        correctOption = "A",
        explanation = "Geçmişte ilişki yaşanıp ayrılınan eski sevgiliye veya eski eşe 'ex' (ex-boyfriend, ex-wife vb.) denir.",
        illustrationEmoji = "💔"
    )
)

val b1Topic2TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t2_q2_1",
        unitTitle = "Relationships",
        questionText = "1. An appointment to meet someone for a romantic purpose, or the person you meet, is a _____.",
        optionA = "date",
        optionB = "colleague",
        optionC = "flatmate",
        optionD = "break up",
        correctOption = "A",
        explanation = "Romantik randevuya veya randevuya çıkılan kişiye 'date' denir.",
        illustrationEmoji = "🌹"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q2_2",
        unitTitle = "Relationships",
        questionText = "2. If you go on a date with someone you have never met or seen before, it is called a _____.",
        optionA = "double date",
        optionB = "blind date",
        optionC = "close friend",
        optionD = "formal date",
        correctOption = "B",
        explanation = "Birbirini daha önce hiç görmemiş iki kişinin buluşmasına 'blind date' (kör randevu) denir.",
        illustrationEmoji = "🕶️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q2_3",
        unitTitle = "Relationships",
        questionText = "3. When you spend time with someone in order to discover their personality and interests, you _____ them.",
        optionA = "fall out with",
        optionB = "break up with",
        optionC = "get to know",
        optionD = "lose touch with",
        correctOption = "C",
        explanation = "Birini zamanla yakından öğrenmeye ve tanımaya 'get to know' denir.",
        illustrationEmoji = "🔍"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q2_4",
        unitTitle = "Relationships",
        questionText = "4. If two people have a friendly and enjoyable relationship without constant arguments, they _____.",
        optionA = "get on well",
        optionB = "lose touch",
        optionC = "have an affair",
        optionD = "break up",
        correctOption = "A",
        explanation = "Biriyle iyi geçinmeye ve güzel anlaşmaya 'get on well (with someone)' denir.",
        illustrationEmoji = "😊"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q2_5",
        unitTitle = "Relationships",
        questionText = "5. When friends spend casual, relaxing time together without any formal plans, they _____.",
        optionA = "propose",
        optionB = "hang out",
        optionC = "fall out",
        optionD = "get married",
        correctOption = "B",
        explanation = "Birlikte takılmak, vakit geçirmek anlamına gelen günlük ifade 'hang out'tur.",
        illustrationEmoji = "☕"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q2_6",
        unitTitle = "Relationships",
        questionText = "6. If you regularly go on romantic dates with someone, you _____ them.",
        optionA = "go out with",
        optionB = "fall out with",
        optionC = "lose touch with",
        optionD = "skip",
        correctOption = "A",
        explanation = "Biriyle romantik ilişki yaşamak veya çıkmak: 'go out with someone'.",
        illustrationEmoji = "💖"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q2_7",
        unitTitle = "Relationships",
        questionText = "7. When you secretly feel strong romantic attraction toward someone, you _____ them.",
        optionA = "have an affair with",
        optionB = "break up with",
        optionC = "have a crush on",
        optionD = "hang out with",
        correctOption = "C",
        explanation = "Birine platonik ilgi duymak, abayı yakmak: 'have a crush on someone'.",
        illustrationEmoji = "💘"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q2_8",
        unitTitle = "Relationships",
        questionText = "8. When someone asks their romantic partner to marry them, usually with a ring, they _____.",
        optionA = "break up",
        optionB = "propose",
        optionC = "lose touch",
        optionD = "have a shave",
        correctOption = "B",
        explanation = "Evlilik teklifinde bulunmak 'propose' fiiliyle ifade edilir.",
        illustrationEmoji = "💍"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q2_9",
        unitTitle = "Relationships",
        questionText = "9. When a couple formally exchange vows in a wedding ceremony and become spouses, they _____.",
        optionA = "fall out",
        optionB = "get married",
        optionC = "hang out",
        optionD = "lose touch",
        correctOption = "B",
        explanation = "Düğünle resmen evlenmek: 'get married'.",
        illustrationEmoji = "💒"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q2_10",
        unitTitle = "Relationships",
        questionText = "10. When two partners end their romantic relationship and go their separate ways, they _____.",
        optionA = "get on well",
        optionB = "keep in touch",
        optionC = "break up",
        optionD = "propose",
        correctOption = "C",
        explanation = "İlişkiyi sonlandırmak ve ayrılmak: 'break up'.",
        illustrationEmoji = "💔"
    )
)

val b1Topic2TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t2_q3_1",
        unitTitle = "Relationships",
        questionText = "1. If a married person has a secret romantic relationship with someone outside the marriage, they _____.",
        optionA = "have an affair",
        optionB = "hang out",
        optionC = "keep in touch",
        optionD = "get on well",
        correctOption = "A",
        explanation = "Evlilik dışı gizli/yasak ilişki yaşamak veya aldatmak: 'have an affair'.",
        illustrationEmoji = "🤫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q3_2",
        unitTitle = "Relationships",
        questionText = "2. When two friends continue writing, calling, and messaging each other over time, they _____.",
        optionA = "lose touch",
        optionB = "fall out",
        optionC = "keep in touch",
        optionD = "break up",
        correctOption = "C",
        explanation = "İletişimi sürdürmek, irtibatta kalmak: 'keep in touch'.",
        illustrationEmoji = "📱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q3_3",
        unitTitle = "Relationships",
        questionText = "3. If friends gradually stop calling or writing and no longer know what is happening in each other's lives, they _____.",
        optionA = "lose touch",
        optionB = "get on well",
        optionC = "propose",
        optionD = "hang out",
        correctOption = "A",
        explanation = "Zamanla irtibatı kaybetmek ve iletişimi koparmak: 'lose touch'.",
        illustrationEmoji = "👋"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q3_4",
        unitTitle = "Relationships",
        questionText = "4. If two companions have an intense argument and stop talking or being friends, they _____ each other.",
        optionA = "get on well with",
        optionB = "fall out with",
        optionC = "keep in touch with",
        optionD = "go out with",
        correctOption = "B",
        explanation = "Kavga edip araları bozulmak, küsmek: 'fall out with someone'.",
        illustrationEmoji = "⚡"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q3_5",
        unitTitle = "Relationships",
        questionText = "5. 'They are not officially married, but they have shared their lives and home for a decade as devoted _____.'",
        optionA = "exes",
        optionB = "partners",
        optionC = "flatmates",
        optionD = "colleagues",
        correctOption = "B",
        explanation = "Birlikte bir hayatı ve evi paylaşan hayat arkadaşına 'partner' denir.",
        illustrationEmoji = "🤍"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q3_6",
        unitTitle = "Relationships",
        questionText = "6. 'I had never met or even seen a picture of Mark before we met at the cafe for our _____.'",
        optionA = "blind date",
        optionB = "wedding",
        optionC = "affair",
        optionD = "anniversary",
        correctOption = "A",
        explanation = "Kişiyi daha önce hiç görmeden yapılan randevuya 'blind date' (kör randevu) denir.",
        illustrationEmoji = "🕶️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q3_7",
        unitTitle = "Relationships",
        questionText = "7. 'Whenever she enters the library, Lucas turns red and drops his books because he _____ her.'",
        optionA = "falls out with",
        optionB = "has a crush on",
        optionC = "breaks up with",
        optionD = "loses touch with",
        correctOption = "B",
        explanation = "Birini görünce heyecanlanıp kızarmak, ona platonik aşık olmak: 'have a crush on'.",
        illustrationEmoji = "💘"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q3_8",
        unitTitle = "Relationships",
        questionText = "8. 'Under the starry sky on the Venetian bridge, he presented a ring and decided to _____.'",
        optionA = "break up",
        optionB = "propose",
        optionC = "lose touch",
        optionD = "skip dinner",
        correctOption = "B",
        explanation = "Yüzük uzatarak evlilik teklif etmek: 'propose'.",
        illustrationEmoji = "💍"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q3_9",
        unitTitle = "Relationships",
        questionText = "9. 'We work side by side in the marketing agency every day; she is my most reliable _____.'",
        optionA = "colleague",
        optionB = "flatmate",
        optionC = "ex",
        optionD = "date",
        correctOption = "A",
        explanation = "İş yerinde birlikte çalışılan meslektaş / iş arkadaşı: 'colleague'.",
        illustrationEmoji = "💼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t2_q3_10",
        unitTitle = "Relationships",
        questionText = "10. 'Despite coming from completely different backgrounds, they _____ and laugh all afternoon.'",
        optionA = "fall out",
        optionB = "lose touch",
        optionC = "get on well",
        optionD = "have an affair",
        correctOption = "C",
        explanation = "Farklılıklara rağmen çok iyi anlaşmak ve geçinmek: 'get on well'.",
        illustrationEmoji = "😊"
    )
)

// ==========================================
// B1 Topic 3: Education
// ==========================================

val b1Topic3BlankFill1WordBank = listOf(
    "attend", "drop", "enrolled", "expelled", "hand in",
    "pass", "presentation", "revise", "sit", "study abroad"
)

val b1Topic3BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1_t3_bf1_1",
        label = "1.",
        beforeBlank = "All students are expected to arrive twenty minutes early when they have to ",
        afterBlank = " a national exam.",
        correctAnswer = "sit",
        hintTr = "sınava girmek",
        emoji = "📝"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf1_2",
        label = "2.",
        beforeBlank = "I must spend this evening at my study desk to ",
        afterBlank = " for my upcoming history test.",
        correctAnswer = "revise",
        hintTr = "sınava çalışmak / tekrar yapmak",
        emoji = "📖"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf1_3",
        label = "3.",
        beforeBlank = "He managed to ",
        afterBlank = " the advanced calculus test after studying every evening for two weeks.",
        correctAnswer = "pass",
        hintTr = "sınavı geçmek",
        emoji = "✅"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf1_4",
        label = "4.",
        beforeBlank = "You must ",
        afterBlank = " your completed assignment via the university portal before midnight.",
        correctAnswer = "hand in",
        hintTr = "ödevi teslim etmek",
        emoji = "📥"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf1_5",
        label = "5.",
        beforeBlank = "Each group of three students will stand up to give a ten-minute ",
        afterBlank = " on marine conservation.",
        correctAnswer = "presentation",
        hintTr = "sunum yapmak / sunum",
        emoji = "📊"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf1_6",
        label = "6.",
        beforeBlank = "It is mandatory to ",
        afterBlank = " every single lecture unless you submit a signed doctor's certificate.",
        correctAnswer = "attend",
        hintTr = "derse katılmak",
        emoji = "🏫"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf1_7",
        label = "7.",
        beforeBlank = "She has ",
        afterBlank = " in a four-week digital marketing certificate course starting on Monday.",
        correctAnswer = "enrolled",
        hintTr = "kursa kaydolmak / yazılmak",
        emoji = "📋"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf1_8",
        label = "8.",
        beforeBlank = "Because of too much workload, I decided to ",
        afterBlank = " one optional module this term.",
        correctAnswer = "drop",
        hintTr = "dersi bırakmak",
        emoji = "🚫"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf1_9",
        label = "9.",
        beforeBlank = "Her dream has always been to ",
        afterBlank = " at a university in Japan or South Korea.",
        correctAnswer = "study abroad",
        hintTr = "yurt dışında okumak",
        emoji = "✈️"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf1_10",
        label = "10.",
        beforeBlank = "The principal warned that any student caught carrying dangerous items would be immediately ",
        afterBlank = ".",
        correctAnswer = "expelled",
        hintTr = "okuldan atılmak",
        emoji = "🚷"
    )
)

val b1Topic3BlankFill2WordBank = listOf(
    "college", "degree", "elementary", "grade", "graduate",
    "kindergarten", "nursery", "secondary", "take notes", "write an essay"
)

val b1Topic3BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1_t3_bf2_1",
        label = "1.",
        beforeBlank = "British toddlers aged three to five attend ",
        afterBlank = " to learn through playtime activities.",
        correctAnswer = "nursery",
        hintTr = "anaokulu / kreş (3-5 yaş)",
        emoji = "🧸"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf2_2",
        label = "2.",
        beforeBlank = "In the United States, young children spend their preliminary year in ",
        afterBlank = " before first grade.",
        correctAnswer = "kindergarten",
        hintTr = "ana sınıfı",
        emoji = "🖍️"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf2_3",
        label = "3.",
        beforeBlank = "British children finish ",
        afterBlank = " school at age sixteen before moving on to vocational training or A-levels.",
        correctAnswer = "secondary",
        hintTr = "ortaokul / lise kademesi",
        emoji = "🏢"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf2_4",
        label = "4.",
        beforeBlank = "American children aged six to eleven receive their foundation skills in ",
        afterBlank = " school.",
        correctAnswer = "elementary",
        hintTr = "ilkokul",
        emoji = "🎒"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf2_5",
        label = "5.",
        beforeBlank = "In the UK, students aged sixteen to eighteen often attend a 6th form ",
        afterBlank = " to prepare for university.",
        correctAnswer = "college",
        hintTr = "hazırlık koleji (16-18 yaş)",
        emoji = "🏫"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf2_6",
        label = "6.",
        beforeBlank = "She hopes to ",
        afterBlank = " from medical school with top honors in three years.",
        correctAnswer = "graduate",
        hintTr = "okuldan mezun olmak",
        emoji = "🎓"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf2_7",
        label = "7.",
        beforeBlank = "It takes three or four years of dedicated study to earn a bachelor's ",
        afterBlank = " from an accredited university.",
        correctAnswer = "degree",
        hintTr = "üniversite diploması",
        emoji = "📜"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf2_8",
        label = "8.",
        beforeBlank = "Always keep a notebook and pen ready to ",
        afterBlank = " while the lecturer explains the key points.",
        correctAnswer = "take notes",
        hintTr = "not almak",
        emoji = "📓"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf2_9",
        label = "9.",
        beforeBlank = "For our midterm evaluation, the professor asked us to ",
        afterBlank = " on urbanization.",
        correctAnswer = "write an essay",
        hintTr = "makale / kompozisyon yazmak",
        emoji = "✍️"
    ),
    BlankFillItem(
        id = "cefr_b1_t3_bf2_10",
        label = "10.",
        beforeBlank = "I was thrilled to see that I had achieved the highest ",
        afterBlank = " in our class for my research paper.",
        correctAnswer = "grade",
        hintTr = "not / puan",
        emoji = "🅰️"
    )
)

val b1Topic3InlineChoicesStep1 = listOf(
    InlineChoiceItem("I spent three hours in the hall this morning to ", "take", "fail", "take", " my final history exam.", "📝", "sınava girmek"),
    InlineChoiceItem("He was relieved to hear that he had ", "passed", "dropped", "passed", " the mathematics test with a score of 85.", "✅", "sınavı geçmek"),
    InlineChoiceItem("Students must ", "hand in", "take notes", "hand in", " their essays before Friday noon; late submissions lose marks.", "📥", "ödev teslim etmek"),
    InlineChoiceItem("She spent hours practicing with slides because she has to ", "give a presentation", "enrol in a course", "give a presentation", " to the class tomorrow.", "📊", "sunum yapmak"),
    InlineChoiceItem("Make sure you ", "take notes", "drop a class", "take notes", " in your notebook while the lecturer explains the complex formula.", "📓", "not almak"),
    InlineChoiceItem("He decided to ", "graduate", "be expelled", "graduate", " from high school with honors before applying to architecture faculties.", "🎓", "okuldan mezun olmak"),
    InlineChoiceItem("I want to improve my web design skills, so I will ", "enrol", "attend", "enrol", " in an online coding course.", "📋", "kursa kaydolmak"),
    InlineChoiceItem("Because of serious cheating during the biology exam, the student was ", "expelled", "revised", "expelled", ".", "🚷", "okuldan atılmak"),
    InlineChoiceItem("In the UK, children between ages five and eleven attend ", "primary", "kindergarten", "primary", " school.", "🎒", "ilkokul"),
    InlineChoiceItem("Living and learning in another country is a great opportunity to ", "study abroad", "hand in an essay", "study abroad", ".", "✈️", "yurt dışında okumak")
)

val b1Topic3InlineChoicesStep2 = listOf(
    InlineChoiceItem("If you don't ", "revise", "pass", "revise", " for your driving test, you will probably make careless mistakes.", "📖", "sınava çalışmak / tekrar yapmak"),
    InlineChoiceItem("He didn't study enough, so he was sad to ", "fail", "graduate", "fail", " the chemistry exam with only 35%.", "❌", "sınavda kalmak"),
    InlineChoiceItem("University students must ", "attend", "write", "attend", " at least 80% of lectures to be eligible for exams.", "🏫", "derse katılmak"),
    InlineChoiceItem("I decided to ", "drop", "enrol in", "drop", " my French class because it was clashing with my economics schedule.", "🚫", "dersi bırakmak"),
    InlineChoiceItem("She worked very hard and managed to ", "get", "fail", "get", " the highest grade in the entire department.", "🅰️", "not almak"),
    InlineChoiceItem("In the American system, the first year of elementary education is called ", "kindergarten", "nursery", "kindergarten", ".", "🖍️", "ana sınıfı"),
    InlineChoiceItem("Young American teenagers aged fourteen to eighteen attend ", "high school", "nursery", "high school", " before college.", "🏛️", "lise"),
    InlineChoiceItem("After completing four years of study at university, you receive a bachelor's ", "degree", "grade", "degree", ".", "📜", "üniversite diploması"),
    InlineChoiceItem("British children aged three to five go to ", "nursery", "middle school", "nursery", ", which is called pre-school in the US.", "🧸", "anaokulu / kreş"),
    InlineChoiceItem("He spent the entire weekend in the library to ", "write an essay", "be expelled", "write an essay", " on global warming for geography.", "✍️", "makale yazmak")
)

val b1Topic3TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t3_q1_1",
        unitTitle = "Education",
        questionText = "1. Students who commit serious behavioral offenses or vandalism risk being _____ from school.",
        optionA = "expelled",
        optionB = "enrolled",
        optionC = "passed",
        optionD = "revised",
        correctOption = "A",
        explanation = "Ciddi kural ihlali veya disiplin cezası sonucu okuldan atılmak: 'be expelled'.",
        illustrationEmoji = "🚷"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q1_2",
        unitTitle = "Education",
        questionText = "2. You must thoroughly _____ for your midterms if you want to achieve good results.",
        optionA = "revise",
        optionB = "drop",
        optionC = "hand in",
        optionD = "sit",
        correctOption = "A",
        explanation = "Sınavda başarılı olmak için ders notlarını tekrar etmek ve çalışmak: 'revise'.",
        illustrationEmoji = "📖"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q1_3",
        unitTitle = "Education",
        questionText = "3. Before the deadline expires, remember to _____ your project file to the course tutor.",
        optionA = "hand in",
        optionB = "take notes",
        optionC = "attend",
        optionD = "drop",
        correctOption = "A",
        explanation = "Hazırlanan ödevi veya projeyi eğitmene teslim etmek: 'hand in'.",
        illustrationEmoji = "📥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q1_4",
        unitTitle = "Education",
        questionText = "4. The professor stood at the podium to deliver a two-hour _____ on macroeconomic policies.",
        optionA = "lecture",
        optionB = "nursery",
        optionC = "kindergarten",
        optionD = "degree",
        correctOption = "A",
        explanation = "Üniversitede amfide profesörün anlattığı akademik derse 'lecture' denir.",
        illustrationEmoji = "🧑‍🏫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q1_5",
        unitTitle = "Education",
        questionText = "5. In the UK, education beyond age sixteen in a 6th form center is often completed at a _____.",
        optionA = "college",
        optionB = "nursery",
        optionC = "primary school",
        optionD = "elementary school",
        correctOption = "A",
        explanation = "İngiltere'de 16-18 yaş arası lise üstü / üniversite öncesi hazırlık kurumuna 'college' (6th form) denir.",
        illustrationEmoji = "🏫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q1_6",
        unitTitle = "Education",
        questionText = "6. She was delighted when she found out she had _____ all her exams with straight A marks.",
        optionA = "passed",
        optionB = "failed",
        optionC = "dropped",
        optionD = "expelled",
        correctOption = "A",
        explanation = "Sınavlardan geçer not alıp başarılı olmak: 'pass an exam'.",
        illustrationEmoji = "✅"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q1_7",
        unitTitle = "Education",
        questionText = "7. Taking a term in Italy through the Erasmus program allowed him to _____ for a semester.",
        optionA = "study abroad",
        optionB = "drop a class",
        optionC = "be expelled",
        optionD = "sit an exam",
        correctOption = "A",
        explanation = "Kendi ülkesi dışındaki bir ülkede eğitim görmek: 'study abroad'.",
        illustrationEmoji = "✈️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q1_8",
        unitTitle = "Education",
        questionText = "8. I always carry a fountain pen to _____ during university lectures.",
        optionA = "take notes",
        optionB = "fail an exam",
        optionC = "drop a class",
        optionD = "enrol in a course",
        correctOption = "A",
        explanation = "Dersi dinlerken deftere not almaya 'take notes' denir.",
        illustrationEmoji = "📓"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q1_9",
        unitTitle = "Education",
        questionText = "9. In the United States, children between ages eleven and fourteen usually go to _____.",
        optionA = "middle school",
        optionB = "nursery",
        optionC = "college",
        optionD = "6th form",
        correctOption = "A",
        explanation = "ABD'de 11-14 yaş arası öğrencilerin gittiği ortaokula 'middle school' (junior high school) denir.",
        illustrationEmoji = "🧑‍🎓"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q1_10",
        unitTitle = "Education",
        questionText = "10. He has decided to _____ in an intensive English language academy this summer.",
        optionA = "enrol",
        optionB = "graduate",
        optionC = "fail",
        optionD = "expel",
        correctOption = "A",
        explanation = "Bir kursa veya programa resmen kaydolmak: 'enrol in'.",
        illustrationEmoji = "📋"
    )
)

val b1Topic3TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t3_q2_1",
        unitTitle = "Education",
        questionText = "1. If you discontinue taking a subject halfway through the semester, you _____ it.",
        optionA = "drop",
        optionB = "enrol in",
        optionC = "graduate from",
        optionD = "pass",
        correctOption = "A",
        explanation = "Dönem içinde bir dersi almaktan vazgeçip bırakmak: 'drop a class'.",
        illustrationEmoji = "🚫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q2_2",
        unitTitle = "Education",
        questionText = "2. After studying for three years and completing her thesis, she was awarded an academic _____.",
        optionA = "degree",
        optionB = "homework",
        optionC = "presentation",
        optionD = "nursery",
        correctOption = "A",
        explanation = "Üniversite öğrenimini tamamlayınca kazanılan diploma veya akademik unvana 'degree' denir.",
        illustrationEmoji = "📜"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q2_3",
        unitTitle = "Education",
        questionText = "3. In the American education system, \"college\" is commonly used as a synonym for _____.",
        optionA = "university",
        optionB = "nursery",
        optionC = "elementary school",
        optionD = "kindergarten",
        correctOption = "A",
        explanation = "Amerikan İngilizcesinde 'college' ve 'university' birbirinin yerine yükseköğretim kurumu anlamında kullanılır.",
        illustrationEmoji = "🏫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q2_4",
        unitTitle = "Education",
        questionText = "4. British children begin their formal primary education around the age of _____.",
        optionA = "five",
        optionB = "twelve",
        optionC = "sixteen",
        optionD = "eighteen",
        correctOption = "A",
        explanation = "İngiliz eğitim sisteminde ilkokul (primary school) 5 yaşında başlar.",
        illustrationEmoji = "🎒"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q2_5",
        unitTitle = "Education",
        questionText = "5. She stood in front of fifty classmates with colorful slides to _____ on renewable energy.",
        optionA = "give a presentation",
        optionB = "write an essay",
        optionC = "drop a class",
        optionD = "be expelled",
        correctOption = "A",
        explanation = "Slaytlar eşliğinde sınıfa bilgi aktararak konuşma yapmaya 'give a presentation' (sunum yapmak) denir.",
        illustrationEmoji = "📊"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q2_6",
        unitTitle = "Education",
        questionText = "6. If you do not obtain the minimum passing mark on a test, you unfortunately _____ it.",
        optionA = "fail",
        optionB = "pass",
        optionC = "enrol in",
        optionD = "graduate",
        correctOption = "A",
        explanation = "Gereken puanı alamayarak sınavda başarısız olmak: 'fail an exam'.",
        illustrationEmoji = "❌"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q2_7",
        unitTitle = "Education",
        questionText = "7. What _____ did you receive on your literature term paper: an A or a B?",
        optionA = "grade",
        optionB = "degree",
        optionC = "lecture",
        optionD = "course",
        correctOption = "A",
        explanation = "Bir ödev veya sınavdan alınan not / harf puanına 'grade' denir.",
        illustrationEmoji = "🅰️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q2_8",
        unitTitle = "Education",
        questionText = "8. British pupils aged eleven to sixteen complete their compulsory education in _____.",
        optionA = "secondary school",
        optionB = "nursery",
        optionC = "kindergarten",
        optionD = "university",
        correctOption = "A",
        explanation = "İngiltere'de 11-16 yaş arası zorunlu eğitim 'secondary school' kurumlarında verilir.",
        illustrationEmoji = "🏢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q2_9",
        unitTitle = "Education",
        questionText = "9. He was unable to _____ the morning seminar because he had a high fever.",
        optionA = "attend",
        optionB = "sit",
        optionC = "hand in",
        optionD = "revise",
        correctOption = "A",
        explanation = "Derse, seminere veya toplantıya bizzat katılmak: 'attend'.",
        illustrationEmoji = "🏫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q2_10",
        unitTitle = "Education",
        questionText = "10. The equivalent of the British \"primary school\" in the United States is _____.",
        optionA = "elementary school",
        optionB = "college",
        optionC = "secondary school",
        optionD = "6th form",
        correctOption = "A",
        explanation = "İngilizcedeki 'primary school' (ilkokul) teriminin Amerikan karşılığı 'elementary school'dur.",
        illustrationEmoji = "🎒"
    )
)

val b1Topic3TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t3_q3_1",
        unitTitle = "Education",
        questionText = "1. After John finishes nursery, he'll go to _____.",
        optionA = "secondary school",
        optionB = "high school",
        optionC = "college",
        optionD = "primary school",
        correctOption = "D",
        explanation = "Kreş ve anaokulunu (nursery) tamamlayan İngiliz çocukları 5 yaşında ilkokula (primary school) başlar.",
        illustrationEmoji = "🎒"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q3_2",
        unitTitle = "Education",
        questionText = "2. I'm thinking about _____ chemistry next year because I'm finding it very boring.",
        optionA = "enrolling",
        optionB = "dropping",
        optionC = "failing",
        optionD = "sitting",
        correctOption = "B",
        explanation = "Bir dersi programdan çıkarmak veya bırakmak: 'dropping a class'.",
        illustrationEmoji = "🚫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q3_3",
        unitTitle = "Education",
        questionText = "3. The teacher called Tim's parents because he hadn't been _____ any of his classes.",
        optionA = "doing",
        optionB = "sitting",
        optionC = "attending",
        optionD = "graduating",
        correctOption = "C",
        explanation = "Derslere katılmak, devam etmek: 'attend classes'.",
        illustrationEmoji = "🏫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q3_4",
        unitTitle = "Education",
        questionText = "4. I am currently doing a _____ on the ancient Egyptians for history class.",
        optionA = "exam",
        optionB = "project",
        optionC = "research",
        optionD = "presentation",
        correctOption = "B",
        explanation = "Tekil sayılabilen nesne ile 'do a project' (proje yapmak) kalıbı kullanılır.",
        illustrationEmoji = "🔬"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q3_5",
        unitTitle = "Education",
        questionText = "5. I was very relieved when I found out that I'd _____ all my exams.",
        optionA = "sat",
        optionB = "passed",
        optionC = "got",
        optionD = "revised",
        correctOption = "B",
        explanation = "Tüm sınavlardan geçip başarı sağlandığında duyulan rahatlama: 'pass exams'.",
        illustrationEmoji = "✅"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q3_6",
        unitTitle = "Education",
        questionText = "6. I always feel anxious before giving a _____.",
        optionA = "presentation",
        optionB = "essay",
        optionC = "exam",
        optionD = "research",
        correctOption = "A",
        explanation = "Topluluğa sunum yapmadan önce heyecan hissetmek: 'give a presentation'.",
        illustrationEmoji = "📊"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q3_7",
        unitTitle = "Education",
        questionText = "7. She decided to _____ in a photography course to improve her skills.",
        optionA = "enrol",
        optionB = "drop",
        optionC = "sit",
        optionD = "get",
        correctOption = "A",
        explanation = "Bir kursa veya programa kaydolmak: 'enrol in a course'.",
        illustrationEmoji = "📋"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q3_8",
        unitTitle = "Education",
        questionText = "8. Tom turns 11 next year, so he'll start _____ in September.",
        optionA = "college",
        optionB = "primary school",
        optionC = "university",
        optionD = "middle school",
        correctOption = "D",
        explanation = "11 yaşında ortaokula başlama: 'middle school' (ABD'de 11-14 yaş).",
        illustrationEmoji = "🧑‍🎓"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q3_9",
        unitTitle = "Education",
        questionText = "9. I _____ a lot of notes in yesterday's science class.",
        optionA = "did",
        optionB = "took",
        optionC = "passed",
        optionD = "handed in",
        correctOption = "B",
        explanation = "Not almak fiilinin geçmiş zaman biçimi 'took notes' ('take notes') kalıbıdır.",
        illustrationEmoji = "📓"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t3_q3_10",
        unitTitle = "Education",
        questionText = "10. _____ good grades is important to me, so I study very hard.",
        optionA = "Doing",
        optionB = "Attending",
        optionC = "Getting",
        optionD = "Dropping",
        correctOption = "C",
        explanation = "İyi notlar / puanlar almak fiili 'getting good grades' ('get a grade') olarak ifade edilir.",
        illustrationEmoji = "🅰️"
    )
)

// ==========================================
// B1 Topic 4: Money
// ==========================================

val b1Topic4BlankFill1WordBank = listOf(
    "afford", "borrow", "charge", "cost", "lend",
    "pay back", "pay for", "save", "waste", "withdraw"
)

val b1Topic4BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1_t4_bf1_1",
        label = "1.",
        beforeBlank = "I went to the cash machine on the high street to ",
        afterBlank = " sixty pounds for the weekend.",
        correctAnswer = "withdraw",
        hintTr = "para çekmek",
        emoji = "🏧"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf1_2",
        label = "2.",
        beforeBlank = "Could you please ",
        afterBlank = " me ten euros until tomorrow morning?",
        correctAnswer = "lend",
        hintTr = "ödünç vermek",
        emoji = "🤝"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf1_3",
        label = "3.",
        beforeBlank = "I will definitely ",
        afterBlank = " every penny as soon as I receive my paycheck.",
        correctAnswer = "pay back",
        hintTr = "borcunu geri ödemek",
        emoji = "💳"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf1_4",
        label = "4.",
        beforeBlank = "My parents taught me how to ",
        afterBlank = " twenty percent of my earnings for future emergencies.",
        correctAnswer = "save",
        hintTr = "para biriktirmek / tasarruf etmek",
        emoji = "🐷"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf1_5",
        label = "5.",
        beforeBlank = "He decided not to buy the designer coat because he simply could not ",
        afterBlank = " it.",
        correctAnswer = "afford",
        hintTr = "maddi gücü yetmek",
        emoji = "🏷️"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf1_6",
        label = "6.",
        beforeBlank = "Restaurants in this tourist area often ",
        afterBlank = " extra for table service.",
        correctAnswer = "charge",
        hintTr = "ücret talep etmek",
        emoji = "🧾"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf1_7",
        label = "7.",
        beforeBlank = "How much did that second-hand mountain bike ",
        afterBlank = " you?",
        correctAnswer = "cost",
        hintTr = "mal olmak / tutmak",
        emoji = "🚲"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf1_8",
        label = "8.",
        beforeBlank = "Don't ",
        afterBlank = " all your money on useless video game accessories you don't even play.",
        correctAnswer = "waste",
        hintTr = "israf etmek / boşa harcamak",
        emoji = "💸"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf1_9",
        label = "9.",
        beforeBlank = "I had to ",
        afterBlank = " fifty dollars from my brother to fix my broken bicycle chain.",
        correctAnswer = "borrow",
        hintTr = "ödünç almak",
        emoji = "🤲"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf1_10",
        label = "10.",
        beforeBlank = "Let me ",
        afterBlank = " the cinema tickets while you go and buy some popcorn.",
        correctAnswer = "pay for",
        hintTr = "parasını ödemek",
        emoji = "🎟️"
    )
)

val b1Topic4BlankFill2WordBank = listOf(
    "ATM", "bank account", "budget", "coins", "credit card",
    "deposit", "mortgage", "salary", "wallet", "worth"
)

val b1Topic4BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1_t4_bf2_1",
        label = "1.",
        beforeBlank = "He took out a thirty-year ",
        afterBlank = " to finance the purchase of their suburban house.",
        correctAnswer = "mortgage",
        hintTr = "konut kredisi",
        emoji = "🏡"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf2_2",
        label = "2.",
        beforeBlank = "I lost my leather ",
        afterBlank = " on the bus, but luckily there was very little cash inside.",
        correctAnswer = "wallet",
        hintTr = "cüzdan",
        emoji = "👛"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf2_3",
        label = "3.",
        beforeBlank = "She inserted her plastic ",
        afterBlank = " into the card reader and typed her PIN.",
        correctAnswer = "credit card",
        hintTr = "kredi kartı",
        emoji = "💳"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf2_4",
        label = "4.",
        beforeBlank = "The antique pocket watch left by his grandfather is ",
        afterBlank = " a considerable amount of money.",
        correctAnswer = "worth",
        hintTr = "değerinde olmak",
        emoji = "⌚"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf2_5",
        label = "5.",
        beforeBlank = "I need to find an ",
        afterBlank = " nearby so I can take out some physical cash.",
        correctAnswer = "ATM",
        hintTr = "bankamatik / ATM",
        emoji = "🏧"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf2_6",
        label = "6.",
        beforeBlank = "He walked into the bank branch to make a cash ",
        afterBlank = " of four hundred dollars into his account.",
        correctAnswer = "deposit",
        hintTr = "para yatırma",
        emoji = "🏦"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf2_7",
        label = "7.",
        beforeBlank = "Her monthly ",
        afterBlank = " is deposited directly into her checking account on the last working day.",
        correctAnswer = "salary",
        hintTr = "maaş",
        emoji = "💵"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf2_8",
        label = "8.",
        beforeBlank = "We emptied our pockets and placed all the loose metal ",
        afterBlank = " into a glass jar.",
        correctAnswer = "coins",
        hintTr = "madeni / bozuk paralar",
        emoji = "🪙"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf2_9",
        label = "9.",
        beforeBlank = "You should open a student ",
        afterBlank = " to receive your scholarship payments securely.",
        correctAnswer = "bank account",
        hintTr = "banka hesabı",
        emoji = "📋"
    ),
    BlankFillItem(
        id = "cefr_b1_t4_bf2_10",
        label = "10.",
        beforeBlank = "We must keep our weekly dining ",
        afterBlank = " under one hundred euros to manage our expenses.",
        correctAnswer = "budget",
        hintTr = "bütçe",
        emoji = "📊"
    )
)

val b1Topic4InlineChoicesStep1 = listOf(
    InlineChoiceItem("I can't go to the cinema tonight because I cannot ", "afford", "waste", "afford", " to buy a ticket.", "🎟️", "parası yetmek / gücü yetmek"),
    InlineChoiceItem("He asked his friend to ", "lend", "borrow", "lend", " him twenty pounds until Friday.", "🤝", "ödünç vermek"),
    InlineChoiceItem("She decided to ", "withdraw", "deposit", "withdraw", " fifty euros from her bank account at the local cash machine.", "🏧", "para çekmek"),
    InlineChoiceItem("The hotel receptionist asked if I wanted to pay in ", "cash", "salary", "cash", " or by credit card.", "💵", "nakit para"),
    InlineChoiceItem("Buying lottery tickets every single week is just a terrible way to ", "waste", "save", "waste", " money.", "💸", "boşa harcamak / israf etmek"),
    InlineChoiceItem("The old antique painting is ", "worth", "cost", "worth", " over ten thousand dollars at auction.", "🖼️", "değerinde olmak"),
    InlineChoiceItem("Don't worry about lunch; I will ", "pay for", "pay back", "pay for", " the pizza and drinks for everyone.", "🍕", "parasını ödemek"),
    InlineChoiceItem("He took out a thirty-year ", "mortgage", "salary", "mortgage", " from the bank to purchase his family house.", "🏡", "konut kredisi / ipotek"),
    InlineChoiceItem("You should put your spare coins and banknotes inside your leather ", "wallet", "budget", "wallet", ".", "👛", "cüzdan"),
    InlineChoiceItem("The plumber will ", "charge", "lend", "charge", " fifty euros for fixing the leaking pipe under the sink.", "🔧", "ücret talep etmek")
)

val b1Topic4InlineChoicesStep2 = listOf(
    InlineChoiceItem("Can I ", "borrow", "lend", "borrow", " ten euros from you so that I can buy my bus ticket home?", "🚌", "ödünç almak"),
    InlineChoiceItem("I promise to ", "pay back", "spend on", "pay back", " you as soon as my employer transfers my salary.", "💼", "borcunu geri ödemek"),
    InlineChoiceItem("How much does that new smartphone ", "cost", "worth", "cost", " in the electronics store?", "📱", "fiyatı olmak / mal olmak"),
    InlineChoiceItem("She managed to ", "save", "waste", "save", " three hundred dollars by cooking at home instead of eating out.", "🍳", "para biriktirmek / tasarruf etmek"),
    InlineChoiceItem("The company agreed to increase his monthly ", "salary", "mortgage", "salary", " after his successful probation.", "📈", "maaş"),
    InlineChoiceItem("Metal ", "coins", "notes", "coins", " were clinking loosely in the pocket of his denim trousers.", "🪙", "madeni paralar"),
    InlineChoiceItem("He went inside the branch to make a five-hundred-dollar ", "deposit", "cheque", "deposit", " into his savings account.", "🏦", "hesaba para yatırma"),
    InlineChoiceItem("We need to stick to our holiday ", "budget", "ATM", "budget", " so we don't run out of money abroad.", "✈️", "bütçe"),
    InlineChoiceItem("The gas ", "bill", "coin", "bill", " arrived in the post this morning and was higher than expected.", "📬", "fatura"),
    InlineChoiceItem("They took out a bank ", "loan", "note", "loan", " to cover the initial renovation costs for their shop.", "🏪", "banka kredisi")
)

val b1Topic4TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t4_q1_1",
        unitTitle = "Money",
        questionText = "1. A specific type of long-term bank loan used strictly to purchase a house or apartment is a _____.",
        optionA = "mortgage",
        optionB = "salary",
        optionC = "deposit",
        optionD = "wallet",
        correctOption = "A",
        explanation = "Ev veya daire satın almak için bankadan çekilen uzun vadeli konut kredisine 'mortgage' denir.",
        illustrationEmoji = "🏡"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q1_2",
        unitTitle = "Money",
        questionText = "2. When you ask for money from a friend and promise to return it later, you _____ the money.",
        optionA = "borrow",
        optionB = "lend",
        optionC = "charge",
        optionD = "waste",
        correctOption = "A",
        explanation = "Geri vermek üzere birinden borç/ödünç almaya 'borrow' denir.",
        illustrationEmoji = "🤲"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q1_3",
        unitTitle = "Money",
        questionText = "3. If a customer gives money to a seller in exchange for a dinner or taxi ride, they _____ it.",
        optionA = "pay for",
        optionB = "lend",
        optionC = "withdraw",
        optionD = "borrow",
        correctOption = "A",
        explanation = "Alınan mal veya hizmetin bedelini satıcıya ödemek: 'pay for'.",
        illustrationEmoji = "🚕"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q1_4",
        unitTitle = "Money",
        questionText = "4. The mechanical device installed in a building wall where people can insert cards to get cash is an _____.",
        optionA = "ATM",
        optionB = "expense",
        optionC = "income",
        optionD = "cheque",
        correctOption = "A",
        explanation = "Kart takılarak nakit para çekilen bankamatiğe 'ATM' (cash machine) denir.",
        illustrationEmoji = "🏧"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q1_5",
        unitTitle = "Money",
        questionText = "5. A written paper order directing a bank to pay a specific sum from a person's account is a _____.",
        optionA = "cheque",
        optionB = "coin",
        optionC = "mortgage",
        optionD = "wallet",
        correctOption = "A",
        explanation = "Bankaya hitaben yazılan ve belirli bir tutarın ödenmesini emreden kâğıda 'cheque' (çek) denir.",
        illustrationEmoji = "📝"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q1_6",
        unitTitle = "Money",
        questionText = "6. The total sum of money a person earns in a year from their job, investments, and assets is their _____. ",
        optionA = "income",
        optionB = "expense",
        optionC = "bill",
        optionD = "coin",
        correctOption = "A",
        explanation = "Kişinin maaş, yatırım vb. tüm kaynaklardan elde ettiği toplam kazanca 'income' (gelir) denir.",
        illustrationEmoji = "📊"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q1_7",
        unitTitle = "Money",
        questionText = "7. He didn't have enough balance, so he was unable to _____ the payment.",
        optionA = "afford",
        optionB = "lend",
        optionC = "deposit",
        optionD = "charge",
        correctOption = "A",
        explanation = "Yeterli parası veya bütçesi olmamak, maddi gücü yetmemek: 'cannot afford'.",
        illustrationEmoji = "🏷️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q1_8",
        unitTitle = "Money",
        questionText = "8. The mechanic said he would _____ eighty pounds for labor and replacement parts.",
        optionA = "charge",
        optionB = "borrow",
        optionC = "lend",
        optionD = "afford",
        correctOption = "A",
        explanation = "Yapılan işçilik veya hizmet karşılığında ücret talep etmek: 'charge'.",
        illustrationEmoji = "🔧"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q1_9",
        unitTitle = "Money",
        questionText = "9. Food, electricity, and transport are necessary monthly _____ for every household.",
        optionA = "expenses",
        optionB = "wallets",
        optionC = "cheques",
        optionD = "coins",
        correctOption = "A",
        explanation = "Yiyecek, ulaşım gibi zorunlu aylık harcamalara / giderlere 'expenses' denir.",
        illustrationEmoji = "🧾"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q1_10",
        unitTitle = "Money",
        questionText = "10. Flat, circular discs of metal used as currency in shops are called _____.",
        optionA = "coins",
        optionB = "notes",
        optionC = "mortgages",
        optionD = "loans",
        correctOption = "A",
        explanation = "Alışverişte kullanılan yuvarlak madeni/bozuk paralara 'coins' denir.",
        illustrationEmoji = "🪙"
    )
)

val b1Topic4TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t4_q2_1",
        unitTitle = "Money",
        questionText = "1. When you give money to a friend who needs it on the condition that they return it, you _____ it.",
        optionA = "lend",
        optionB = "borrow",
        optionC = "withdraw",
        optionD = "charge",
        correctOption = "A",
        explanation = "Geri almak şartıyla birine ödünç para vermeye 'lend' denir.",
        illustrationEmoji = "🤝"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q2_2",
        unitTitle = "Money",
        questionText = "2. If you buy things you never use or throw away edible food, you simply _____ money.",
        optionA = "waste",
        optionB = "save",
        optionC = "afford",
        optionD = "earn",
        correctOption = "A",
        explanation = "Gereksiz şeylere para harcayıp israf etmeye 'waste money' denir.",
        illustrationEmoji = "💸"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q2_3",
        unitTitle = "Money",
        questionText = "3. Paper money banknotes in different currency denominations are called _____ in British English.",
        optionA = "notes",
        optionB = "coins",
        optionC = "mortgages",
        optionD = "deposits",
        correctOption = "A",
        explanation = "İngiliz İngilizcesinde kâğıt banknotlara 'notes' (ABD'de bills) denir.",
        illustrationEmoji = "💶"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q2_4",
        unitTitle = "Money",
        questionText = "4. Putting an amount of money into your bank account is described as making a _____.",
        optionA = "deposit",
        optionB = "loan",
        optionC = "bill",
        optionD = "budget",
        correctOption = "A",
        explanation = "Banka hesabına para yatırma işlemine 'make a deposit' denir.",
        illustrationEmoji = "🏦"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q2_5",
        unitTitle = "Money",
        questionText = "5. A predetermined financial plan that limits how much money you can spend is a _____.",
        optionA = "budget",
        optionB = "salary",
        optionC = "cheque",
        optionD = "wallet",
        correctOption = "A",
        explanation = "Harcamaları sınırlandıran ve planlayan finansal plana 'budget' (bütçe) denir.",
        illustrationEmoji = "📊"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q2_6",
        unitTitle = "Money",
        questionText = "6. To take money out of your bank account using an ATM or teller is to _____ it.",
        optionA = "withdraw",
        optionB = "deposit",
        optionC = "charge",
        optionD = "lend",
        correctOption = "A",
        explanation = "Hesaptan veya ATM'den para çekmeye 'withdraw (take out) money' denir.",
        illustrationEmoji = "🏧"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q2_7",
        unitTitle = "Money",
        questionText = "7. A fixed monthly payment transferred by an employer to an employee's account is a _____.",
        optionA = "salary",
        optionB = "mortgage",
        optionC = "coin",
        optionD = "budget",
        correctOption = "A",
        explanation = "Çalışana işvereni tarafından düzenli olarak ödenen sabit aylık ücrete 'salary' (maaş) denir.",
        illustrationEmoji = "💵"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q2_8",
        unitTitle = "Money",
        questionText = "8. She always prefers to pay _____ credit card when shopping online.",
        optionA = "by",
        optionB = "in",
        optionC = "on",
        optionD = "at",
        correctOption = "A",
        explanation = "Kredi kartıyla ödeme yaparken 'pay by credit card' edatı kullanılır (nakitte ise 'pay in cash').",
        illustrationEmoji = "💳"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q2_9",
        unitTitle = "Money",
        questionText = "9. I need to check the electricity _____ to see how much power we consumed this winter.",
        optionA = "bill",
        optionB = "coin",
        optionC = "wallet",
        optionD = "deposit",
        correctOption = "A",
        explanation = "Elektrik, su, gaz gibi hizmetlerin ödeme bildirimine 'bill' (fatura) denir.",
        illustrationEmoji = "📬"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q2_10",
        unitTitle = "Money",
        questionText = "10. The collector confirmed that the rare gold coin is _____ several thousand pounds.",
        optionA = "worth",
        optionB = "cost",
        optionC = "charged",
        optionD = "paid",
        correctOption = "A",
        explanation = "Bir nesnenin maddi değerini belirtirken 'be worth ...' (değerinde olmak) kullanılır.",
        illustrationEmoji = "🪙"
    )
)

val b1Topic4TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t4_q3_1",
        unitTitle = "Money",
        questionText = "1. James took out a _____ to buy a new motorbike.",
        optionA = "salary",
        optionB = "budget",
        optionC = "wallet",
        optionD = "loan",
        correctOption = "D",
        explanation = "Motosiklet almak için bankadan borç/kredi çekmek: 'take out a loan'.",
        illustrationEmoji = "🏍️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q3_2",
        unitTitle = "Money",
        questionText = "2. Harry _____ Ken money to buy his girlfriend a present.",
        optionA = "borrowed",
        optionB = "lent",
        optionC = "spent",
        optionD = "saved",
        correctOption = "B",
        explanation = "Arkadaşına hediye alabilmesi için ödünç para verdi: 'lent money' ('lend').",
        illustrationEmoji = "🎁"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q3_3",
        unitTitle = "Money",
        questionText = "3. The dress _____ €40, so I have just enough money to pay for it.",
        optionA = "deposits",
        optionB = "withdraws",
        optionC = "costs",
        optionD = "lends",
        correctOption = "C",
        explanation = "Elbisenin fiyatı 40 euro: 'costs €40'.",
        illustrationEmoji = "👗"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q3_4",
        unitTitle = "Money",
        questionText = "4. I went to the ATM to _____ money.",
        optionA = "borrow",
        optionB = "spend",
        optionC = "pay",
        optionD = "withdraw",
        correctOption = "D",
        explanation = "ATM'ye para çekmeye gitmek: 'withdraw money'.",
        illustrationEmoji = "🏧"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q3_5",
        unitTitle = "Money",
        questionText = "5. They say that the diamond _____ over €5 million.",
        optionA = "is worth",
        optionB = "can afford",
        optionC = "pays",
        optionD = "borrows",
        correctOption = "A",
        explanation = "Elmasın 5 milyon euro üzerinde değere sahip olması: 'is worth over €5 million'.",
        illustrationEmoji = "💎"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q3_6",
        unitTitle = "Money",
        questionText = "6. I paid for the meal with a €20 _____.",
        optionA = "coin",
        optionB = "note",
        optionC = "cash",
        optionD = "card",
        correctOption = "B",
        explanation = "20 euroluk kâğıt para ile ödeme yapmak: 'a €20 note' (banknot).",
        illustrationEmoji = "💶"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q3_7",
        unitTitle = "Money",
        questionText = "7. I made a €2,000 _____ into my bank account.",
        optionA = "deposit",
        optionB = "borrow",
        optionC = "withdraw",
        optionD = "loan",
        correctOption = "A",
        explanation = "Banka hesabına para yatırma işlemi: 'make a deposit'.",
        illustrationEmoji = "🏦"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q3_8",
        unitTitle = "Money",
        questionText = "8. Nick promised to _____ the money I’d lent him as soon as he could.",
        optionA = "borrow",
        optionB = "deposit",
        optionC = "pay back",
        optionD = "pay",
        correctOption = "C",
        explanation = "Ödünç alınan parayı geri iade etmek: 'pay back the money'.",
        illustrationEmoji = "💵"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q3_9",
        unitTitle = "Money",
        questionText = "9. I don’t know many people who _____ a Ferrari.",
        optionA = "spend",
        optionB = "withdraw",
        optionC = "are worth",
        optionD = "can afford",
        correctOption = "D",
        explanation = "Maddi gücü Ferrari almaya yeten: 'can afford a Ferrari'.",
        illustrationEmoji = "🏎️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t4_q3_10",
        unitTitle = "Money",
        questionText = "10. The barber _____ Sam $10 for his haircut.",
        optionA = "charged",
        optionB = "cost",
        optionC = "spent",
        optionD = "borrowed",
        correctOption = "A",
        explanation = "Berberin saç kesimi için 10 dolar ücret talep etmesi: 'charged Sam $10'.",
        illustrationEmoji = "💈"
    )
)

// ==========================================
// B1 Topic 5: Work
// ==========================================

val b1Topic5BlankFill1WordBank = listOf(
    "apply for", "do overtime", "earn", "in charge of", "promoted",
    "quit", "resign", "responsible for", "retire", "sacked"
)

val b1Topic5BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1_t5_bf1_1",
        label = "1.",
        beforeBlank = "He had to stay at the factory until 10:00 PM to ",
        afterBlank = " and complete the urgent shipment.",
        correctAnswer = "do overtime",
        hintTr = "fazla mesai yapmak",
        emoji = "⏰"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf1_2",
        label = "2.",
        beforeBlank = "After finding a much better salary offer elsewhere, she handed in a letter to ",
        afterBlank = " from her post.",
        correctAnswer = "resign",
        hintTr = "istifa etmek",
        emoji = "🚪"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf1_3",
        label = "3.",
        beforeBlank = "Experienced software developers can ",
        afterBlank = " very competitive salaries in tech hubs.",
        correctAnswer = "earn",
        hintTr = "para kazanmak",
        emoji = "💵"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf1_4",
        label = "4.",
        beforeBlank = "He was formally ",
        afterBlank = " after management discovered he had falsified travel expense receipts.",
        correctAnswer = "sacked",
        hintTr = "kovulmak / işten atılmak",
        emoji = "🚷"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf1_5",
        label = "5.",
        beforeBlank = "The regional director is ",
        afterBlank = " managing five distinct sales branches across the country.",
        correctAnswer = "in charge of",
        hintTr = "başında / yönetiminde olmak",
        emoji = "👑"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf1_6",
        label = "6.",
        beforeBlank = "My grandfather worked hard all his life and was eager to ",
        afterBlank = " on his sixty-fifth birthday.",
        correctAnswer = "retire",
        hintTr = "emekli olmak",
        emoji = "🏖️"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf1_7",
        label = "7.",
        beforeBlank = "She decided to ",
        afterBlank = " her position because the long commute was causing too much stress.",
        correctAnswer = "quit",
        hintTr = "işi bırakmak",
        emoji = "🛑"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf1_8",
        label = "8.",
        beforeBlank = "If you meet all the essential criteria listed in the advert, you should definitely ",
        afterBlank = " the role.",
        correctAnswer = "apply for",
        hintTr = "işe başvurmak",
        emoji = "📄"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf1_9",
        label = "9.",
        beforeBlank = "He was ",
        afterBlank = " to senior team leader following his outstanding quarterly performance.",
        correctAnswer = "promoted",
        hintTr = "terfi ettirilmek",
        emoji = "🚀"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf1_10",
        label = "10.",
        beforeBlank = "The administrative assistant is ",
        afterBlank = " coordinating interview appointments and answering inquiries.",
        correctAnswer = "responsible for",
        hintTr = "sorumlu olmak",
        emoji = "🔑"
    )
)

val b1Topic5BlankFill2WordBank = listOf(
    "full-time", "job", "part-time", "qualifications", "self-employed",
    "shifts", "temporary", "unemployed", "work", "workplace"
)

val b1Topic5BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1_t5_bf2_1",
        label = "1.",
        beforeBlank = "I have far too much paperwork and administrative ",
        afterBlank = " to finish before the weekend starts.",
        correctAnswer = "work",
        hintTr = "iş / çalışma (sayılamaz)",
        emoji = "🛠️"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf2_2",
        label = "2.",
        beforeBlank = "Securing a permanent, ",
        afterBlank = " position with steady benefits gives employees financial stability.",
        correctAnswer = "full-time",
        hintTr = "tam zamanlı",
        emoji = "🏢"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf2_3",
        label = "3.",
        beforeBlank = "She works rotating night ",
        afterBlank = " at the hospital, which often disrupts her regular sleeping pattern.",
        correctAnswer = "shifts",
        hintTr = "vardiyalar",
        emoji = "🔄"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf2_4",
        label = "4.",
        beforeBlank = "After the manufacturing plant closed down, over two hundred local workers became ",
        afterBlank = ".",
        correctAnswer = "unemployed",
        hintTr = "işsiz",
        emoji = "🔍"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf2_5",
        label = "5.",
        beforeBlank = "Freelance translators prefer being ",
        afterBlank = " because it offers flexibility over their working hours.",
        correctAnswer = "self-employed",
        hintTr = "kendi işinin sahibi / serbest çalışan",
        emoji = "💻"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf2_6",
        label = "6.",
        beforeBlank = "He took on a ",
        afterBlank = " contract for three months to cover for an accountant on medical leave.",
        correctAnswer = "temporary",
        hintTr = "geçici",
        emoji = "📅"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf2_7",
        label = "7.",
        beforeBlank = "Applying for a bank manager role requires advanced financial degrees and specialist ",
        afterBlank = ".",
        correctAnswer = "qualifications",
        hintTr = "nitelikler / diplomalar",
        emoji = "📜"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf2_8",
        label = "8.",
        beforeBlank = "Our company fosters an inclusive and collaborative ",
        afterBlank = " where colleagues support one another.",
        correctAnswer = "workplace",
        hintTr = "iş yeri / çalışma ortamı",
        emoji = "🏛️"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf2_9",
        label = "9.",
        beforeBlank = "Being a commercial airline pilot is an exciting but highly responsible ",
        afterBlank = ".",
        correctAnswer = "job",
        hintTr = "meslek (sayılabilir)",
        emoji = "👔"
    ),
    BlankFillItem(
        id = "cefr_b1_t5_bf2_10",
        label = "10.",
        beforeBlank = "Working a ",
        afterBlank = " job during evenings allows students to earn pocket money without neglecting studies.",
        correctAnswer = "part-time",
        hintTr = "yarı zamanlı",
        emoji = "⏳"
    )
)

val b1Topic5InlineChoicesStep1 = listOf(
    InlineChoiceItem("He puts in five extra hours every Saturday because he needs to ", "do overtime", "retire", "do overtime", " to meet the deadline.", "⏰", "fazla mesai yapmak"),
    InlineChoiceItem("Sara sent her CV and a cover letter to the software agency to ", "apply for", "quit", "apply for", " the position.", "📄", "işe başvurmak"),
    InlineChoiceItem("After forty years of dedication as a school teacher, my uncle decided to ", "retire", "be sacked", "retire", " at age 65.", "🏖️", "emekli olmak"),
    InlineChoiceItem("The sales manager was caught stealing company funds, so he was immediately ", "fired", "promoted", "fired", ".", "🚷", "kovulmak / işten atılmak"),
    InlineChoiceItem("Our store manager is ", "in charge of", "unemployed", "in charge of", " supervising ten cashiers and ordering stock.", "👑", "başında / yönetiminde olmak"),
    InlineChoiceItem("A standard forty-hour office week from Monday to Friday is classified as a ", "full-time", "temporary", "full-time", " job.", "🏢", "tam zamanlı"),
    InlineChoiceItem("Nurses and factory staff often work twelve-hour ", "shifts", "qualifications", "shifts", " to keep facilities running 24/7.", "🔄", "vardiyalar"),
    InlineChoiceItem("He doesn't work for any agency; he is a ", "self-employed", "sacked", "self-employed", " graphic designer who works from home.", "💻", "kendi işinin sahibi"),
    InlineChoiceItem("He has been ", "unemployed", "promoted", "unemployed", " for four months and attends several interviews every week.", "🔍", "işsiz"),
    InlineChoiceItem("You must hold relevant university ", "qualifications", "workplaces", "qualifications", " and teaching certificates to teach in this academy.", "📜", "nitelikler / diplomalar")
)

val b1Topic5InlineChoicesStep2 = listOf(
    InlineChoiceItem("Hardworking employees who increase sales expect to ", "get promoted", "be sacked", "get promoted", " to senior roles.", "🚀", "terfi almak"),
    InlineChoiceItem("She decided to ", "quit", "earn", "quit", " her stressful corporate job to pursue a career in baking.", "🛑", "işi bırakmak"),
    InlineChoiceItem("A summer position covering for a teacher on parental leave is a ", "temporary", "full-time", "temporary", " job.", "📅", "geçici iş"),
    InlineChoiceItem("University students often prefer a ", "part-time", "self-employed", "part-time", " job so they can balance classes with work.", "⏳", "yarı zamanlı iş"),
    InlineChoiceItem("A clean, well-ventilated office creates a productive and motivating ", "workplace", "qualification", "workplace", ".", "🏛️", "iş yeri / çalışma ortamı"),
    InlineChoiceItem("I have so much ", "work", "job", "work", " to finish this afternoon before leaving the building.", "🛠️", "iş / çalışma (sayılamaz)"),
    InlineChoiceItem("Teaching English is a very rewarding and demanding ", "job", "work", "job", ".", "👔", "meslek (sayılabilir)"),
    InlineChoiceItem("How much money does an experienced structural engineer ", "earn", "apply", "earn", " per year?", "💵", "para kazanmak"),
    InlineChoiceItem("The head chef is strictly ", "responsible for", "promoted to", "responsible for", " the quality of all dishes coming out of the kitchen.", "🍳", "sorumlu olmak"),
    InlineChoiceItem("He decided to hand in his official letter of notice and ", "resign", "do overtime", "resign", " from his managerial role.", "🚪", "istifa etmek")
)

val b1Topic5TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t5_q1_1",
        unitTitle = "Work",
        questionText = "1. Being dismissed from an employment position due to misconduct or poor results means you are _____.",
        optionA = "sacked",
        optionB = "promoted",
        optionC = "retired",
        optionD = "self-employed",
        correctOption = "A",
        explanation = "Disiplinsizlik veya yetersiz performans sebebiyle işten çıkarılmak: 'be sacked' (kovulmak).",
        illustrationEmoji = "🚷"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q1_2",
        unitTitle = "Work",
        questionText = "2. An individual who works as an independent contractor or runs their own enterprise is _____.",
        optionA = "self-employed",
        optionB = "unemployed",
        optionC = "temporary",
        optionD = "retired",
        correctOption = "A",
        explanation = "Bağımsız veya kendi işletmesi için çalışan serbest meslek sahibi: 'self-employed'.",
        illustrationEmoji = "💻"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q1_3",
        unitTitle = "Work",
        questionText = "3. Working extra hours outside standard contractual agreements to finish pressing tasks is called to _____.",
        optionA = "do overtime",
        optionB = "work shifts",
        optionC = "quit",
        optionD = "be promoted",
        correctOption = "A",
        explanation = "Sözleşmeli saatlerin ötesinde ekstra çalışmak: 'do overtime' (fazla mesai yapmak).",
        illustrationEmoji = "⏰"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q1_4",
        unitTitle = "Work",
        questionText = "4. A thirty-five to forty-hour weekly contract with fixed hours across five days is a _____ position.",
        optionA = "full-time",
        optionB = "part-time",
        optionC = "temporary",
        optionD = "freelance",
        correctOption = "A",
        explanation = "Haftalık 35-40 saatlik standart çalışma düzeni: 'full-time' (tam zamanlı).",
        illustrationEmoji = "🏢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q1_5",
        unitTitle = "Work",
        questionText = "5. The person who possesses formal authority and oversight over a team is said to be _____ the department.",
        optionA = "in charge of",
        optionB = "qualified for",
        optionC = "resigned from",
        optionD = "unemployed in",
        correctOption = "A",
        explanation = "Bir ekibin veya bölümün başında/yönetiminde olmak: 'in charge of'.",
        illustrationEmoji = "👑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q1_6",
        unitTitle = "Work",
        questionText = "6. Degrees, diplomas, and official accreditations proving your competence for a role are called _____.",
        optionA = "qualifications",
        optionB = "workplaces",
        optionC = "overtimes",
        optionD = "jobs",
        correctOption = "A",
        explanation = "Mesleki yeterliliği kanıtlayan diploma ve sertifikalar: 'qualifications'.",
        illustrationEmoji = "📜"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q1_7",
        unitTitle = "Work",
        questionText = "7. He filled out the online recruitment form and attached his resume to _____ the vacancy.",
        optionA = "apply for",
        optionB = "resign from",
        optionC = "retire from",
        optionD = "be sacked from",
        correctOption = "A",
        explanation = "Açık pozisyona özgeçmiş gönderip başvurmak: 'apply for a job'.",
        illustrationEmoji = "📄"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q1_8",
        unitTitle = "Work",
        questionText = "8. Having no formal employment while actively seeking a job means an individual is _____.",
        optionA = "unemployed",
        optionB = "self-employed",
        optionC = "in charge",
        optionD = "promoted",
        correctOption = "A",
        explanation = "İşi olmayıp aktif iş arayan kişi: 'unemployed' (işsiz).",
        illustrationEmoji = "🔍"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q1_9",
        unitTitle = "Work",
        questionText = "9. Hospital doctors, police officers, and airline pilots often work rotating day and night _____.",
        optionA = "shifts",
        optionB = "qualifications",
        optionC = "promotions",
        optionD = "overtimes",
        correctOption = "A",
        explanation = "Gündüz ve gece dönüşümlü çalışma saatleri: 'shifts' (vardiyalar).",
        illustrationEmoji = "🔄"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q1_10",
        unitTitle = "Work",
        questionText = "10. ‘Job’ is a _____ noun, so we can say ‘two jobs’ or ‘a good job’.",
        optionA = "countable",
        optionB = "uncountable",
        optionC = "irregular",
        optionD = "passive",
        correctOption = "A",
        explanation = "'Job' sayılabilen bir isimdir (countable); 'a job' veya 'jobs' denilebilir.",
        illustrationEmoji = "👔"
    )
)

val b1Topic5TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t5_q2_1",
        unitTitle = "Work",
        questionText = "1. When a company elevates a staff member to an executive position with greater status, they _____ them.",
        optionA = "promote",
        optionB = "sack",
        optionC = "resign",
        optionD = "apply",
        correctOption = "A",
        explanation = "Bir çalışanı daha üst bir kademeye yükseltmek: 'promote' (terfi ettirmek).",
        illustrationEmoji = "🚀"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q2_2",
        unitTitle = "Work",
        questionText = "2. To formally submit notice that you are voluntarily stepping down from your post is to _____.",
        optionA = "resign",
        optionB = "retire",
        optionC = "be fired",
        optionD = "earn",
        correctOption = "A",
        explanation = "Kendi isteğiyle görevinden ayrıldığını resmen bildirmek: 'resign' (istifa etmek).",
        illustrationEmoji = "🚪"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q2_3",
        unitTitle = "Work",
        questionText = "3. A job arranged only for a short, predetermined duration to handle seasonal demand is a _____ job.",
        optionA = "temporary",
        optionB = "full-time",
        optionC = "permanent",
        optionD = "qualified",
        correctOption = "A",
        explanation = "Sürekli olmayan, belirli bir süre için yapılan iş: 'temporary job' (geçici iş).",
        illustrationEmoji = "📅"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q2_4",
        unitTitle = "Work",
        questionText = "4. Reaching senior age and permanently ending your active career to enjoy your pension is to _____.",
        optionA = "retire",
        optionB = "resign",
        optionC = "quit",
        optionD = "apply",
        correctOption = "A",
        explanation = "Yaş haddinden veya kariyerin sonuna gelip çalışmayı bırakmak: 'retire' (emekli olmak).",
        illustrationEmoji = "🏖️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q2_5",
        unitTitle = "Work",
        questionText = "5. An employee working fifteen to twenty hours a week while attending college holds a _____ job.",
        optionA = "part-time",
        optionB = "full-time",
        optionC = "permanent",
        optionD = "retired",
        correctOption = "A",
        explanation = "Haftada 15-20 saat gibi kısa ve esnek saatlerle çalışma: 'part-time' (yarı zamanlı).",
        illustrationEmoji = "⏳"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q2_6",
        unitTitle = "Work",
        questionText = "6. Physical or mental efforts undertaken as part of an occupation cannot take an indefinite article because ‘work’ is _____.",
        optionA = "uncountable",
        optionB = "countable",
        optionC = "plural",
        optionD = "passive",
        correctOption = "A",
        explanation = "'Work' isim olarak sayılamazdır (uncountable); 'a work' denemez.",
        illustrationEmoji = "🛠️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q2_7",
        unitTitle = "Work",
        questionText = "7. The physical site where professional duties are carried out, like a laboratory or office, is a _____.",
        optionA = "workplace",
        optionB = "qualification",
        optionC = "promotion",
        optionD = "shift",
        correctOption = "A",
        explanation = "İşin yürütüldüğü fiziksel ortama 'workplace' (iş yeri) denir.",
        illustrationEmoji = "🏛️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q2_8",
        unitTitle = "Work",
        questionText = "8. He received a warning letter that he would be _____ if he arrived late again.",
        optionA = "fired",
        optionB = "promoted",
        optionC = "retired",
        optionD = "applied",
        correctOption = "A",
        explanation = "Tekrar geç kalırsa işten atılacağı (kovulacağı) uyarısı: 'be fired'.",
        illustrationEmoji = "🚷"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q2_9",
        unitTitle = "Work",
        questionText = "9. A junior accountant strives to demonstrate competence in order to _____ higher compensation.",
        optionA = "earn",
        optionB = "sack",
        optionC = "quit",
        optionD = "resign",
        correctOption = "A",
        explanation = "Emek karşılığı maaş veya ücret kazanmak: 'earn'.",
        illustrationEmoji = "💵"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q2_10",
        unitTitle = "Work",
        questionText = "10. Who is _____ locking up the office and setting the security alarm each evening?",
        optionA = "responsible for",
        optionB = "promoted to",
        optionC = "self-employed as",
        optionD = "sacked for",
        correctOption = "A",
        explanation = "Bir eylemi yapma görev ve yükümlülüğüne sahip olmak: 'responsible for'.",
        illustrationEmoji = "🔑"
    )
)

val b1Topic5TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t5_q3_1",
        unitTitle = "Work",
        questionText = "1. Sonia _____ her job because she wanted to find something more challenging.",
        optionA = "applied",
        optionB = "resigned",
        optionC = "shift",
        optionD = "quit",
        correctOption = "D",
        explanation = "Daha zorlu bir iş bulmak istediği için işi bıraktı: 'quit her job' (resign tek başına nesne almaz, 'resign from' ile kullanılır).",
        illustrationEmoji = "🚪"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q3_2",
        unitTitle = "Work",
        questionText = "2. Although Greg has had a lot of experience in the industry, he doesn’t have any _____.",
        optionA = "shifts",
        optionB = "jobs",
        optionC = "work",
        optionD = "qualifications",
        correctOption = "D",
        explanation = "Deneyimi olmasına rağmen herhangi bir resmi diploması/yeterliliği yok: 'qualifications'.",
        illustrationEmoji = "📜"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q3_3",
        unitTitle = "Work",
        questionText = "3. The night manager is _____ for overseeing the hotel's operations during nighttime.",
        optionA = "responsible",
        optionB = "in charge",
        optionC = "unemployed",
        optionD = "self-employed",
        correctOption = "A",
        explanation = "'for' edatı ile 'responsible for' kullanılır ('in charge of' ile kullanılır).",
        illustrationEmoji = "🔑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q3_4",
        unitTitle = "Work",
        questionText = "4. Only two people _____ for the position, so we didn’t have to do a lot of interviews.",
        optionA = "resigned",
        optionB = "applied",
        optionC = "quit",
        optionD = "retired",
        correctOption = "B",
        explanation = "Pozisyona sadece iki kişi başvurdu: 'applied for the position'.",
        illustrationEmoji = "📄"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q3_5",
        unitTitle = "Work",
        questionText = "5. Maria has a _____ job working a few days a week in a clothes shop.",
        optionA = "full-time",
        optionB = "part-time",
        optionC = "shift",
        optionD = "workplace",
        correctOption = "B",
        explanation = "Haftada sadece birkaç gün çalıştığı için yarı zamanlı bir iş: 'part-time job'.",
        illustrationEmoji = "⏳"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q3_6",
        unitTitle = "Work",
        questionText = "6. Do you want to lose your job? Because if you are late again, you will _____.",
        optionA = "be fired",
        optionB = "be promoted",
        optionC = "do overtime",
        optionD = "work shifts",
        correctOption = "A",
        explanation = "İşini kaybetmek ve kovulmak: 'be fired'.",
        illustrationEmoji = "🚷"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q3_7",
        unitTitle = "Work",
        questionText = "7. I can't talk now. I have a lot of _____ to do.",
        optionA = "job",
        optionB = "earn",
        optionC = "shift",
        optionD = "work",
        correctOption = "D",
        explanation = "'a lot of work' (iş, sayılamaz isimdir; 'a lot of job' denmez).",
        illustrationEmoji = "🛠️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q3_8",
        unitTitle = "Work",
        questionText = "8. Clara says her new _____ as a sales executive is really stressful.",
        optionA = "work",
        optionB = "job",
        optionC = "shift",
        optionD = "qualification",
        correctOption = "B",
        explanation = "Tekil sayılabilir isim ('her new job').",
        illustrationEmoji = "👔"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q3_9",
        unitTitle = "Work",
        questionText = "9. Now that I’m _____, I am my own boss.",
        optionA = "unemployed",
        optionB = "resigned",
        optionC = "self-employed",
        optionD = "quit",
        correctOption = "C",
        explanation = "Kendi kendinin patronu olmak: 'self-employed'.",
        illustrationEmoji = "💻"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t5_q3_10",
        unitTitle = "Work",
        questionText = "10. When Tim _____ next year, he will be 63.",
        optionA = "applies",
        optionB = "does overtime",
        optionC = "quits",
        optionD = "retires",
        correctOption = "D",
        explanation = "63 yaşında emekli olma: 'retires'.",
        illustrationEmoji = "🏖️"
    )
)




