package com.example.data.repository

import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * Extra Tests for Theme 4: History and Civilisation (Tarih ve Medeniyet)
 * Batch 2: Test 6, Test 7, Test 8 (Questions 31 - 60)
 */
object Theme4ExtraTestsPart2 {

    // ==========================================
    // TEST 6 (Questions 31 - 40)
    // Reading Comprehension: Inuit, Agricultural Revolution, Dancing Plague, Pyramids
    // ==========================================
    val test6Questions = listOf(
        // Q31 - Inuit (Passage Purpose)
        Grade8TestQuestion(
            id = "th4_t6_q31",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """31. soruyu aşağıdaki parçaya göre cevaplayınız.

The Inuit, an indigenous group of people, inhabit the Arctic regions of Canada, Greenland, and Alaska. The cold tundra environment has a big effect on their lives. Inuit homes are cleverly constructed with snow and ice for the winter and animal skins for the summer. This is because the typical materials for making homes, such as wood and mud, are hard to find in the frozen tundra of the Arctic. Daily life also requires clothing that is crafted from animal fur to fight the extreme cold. Because vegetables are almost non-existent, the Inuit mostly depend on hunting for food. Their traditional diet centres around fish, seal, whale, and caribou meat, which gives them vital nutrients for survival. Additionally, sophisticated tools like harpoons and kayaks allow them to navigate icy waters and effectively capture prey. These adaptations have enabled the Inuit to live in an environment that is considered inhospitable for most civilisations.""",
            questionText = """31. The author’s primary purpose is to ----.""",
            optionA = "inform readers about the difficulties that Inuit people face in hunting",
            optionB = "discuss the Inuit’s dependence on fishing as their main source of food",
            optionC = "highlight the successful adaptations of the Inuit to the harsh Arctic climate",
            optionD = "give information about materials that the Inuit use for making homes",
            optionE = "warn readers about the dangers of living in a severe environment",
            correctOption = "C",
            explanation = "Yazarın temel amacı İnuit halkının dondurucu Arktik iklimine başarıyla nasıl uyum sağladığını (evler, giysiler, avlanma araçları) vurgulamaktır (C).",
            illustrationEmoji = "🏔️"
        ),
        // Q32 - Agricultural Revolution (Q32)
        Grade8TestQuestion(
            id = "th4_t6_q32",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """32. - 34. soruları aşağıdaki parçaya göre cevaplayınız.

The Agricultural Revolution began roughly 12,000 years ago. It was a significant change in human history that transformed society and lifestyle. Instead of hunting and gathering for food, people started farming as settled communities. This change laid the foundation for the growth of cities and civilisations, as crops and animals could now be farmed to supply the need. As a result, the global population increased from around five million people 10,000 years ago to eight billion today. The reasons for starting farming varied across different regions. In the Near East, for example, climatic changes pushed people to find permanent solutions like annual plants, while in Asia, increased pressure on natural food resources led to a search for homegrown solutions. Regardless of the reasons behind it, farming planted the seeds for the Modern Age.""",
            questionText = """32. According to the passage, agricultural practices ----.""",
            optionA = "motivated people to find new solutions to food problems",
            optionB = "led to the transformation of society and changed lifestyle dramatically",
            optionC = "resulted from increased pressure on natural food resources",
            optionD = "caused people in the Near East to grow annual plants",
            optionE = "resulted in the rise of population in metropolitan cities",
            correctOption = "B",
            explanation = "Metnin ilk cümlelerinde belirtildiği üzere: 'It was a significant change in human history that transformed society and lifestyle' (toplumu dönüştürdü ve yaşam tarzını kökten değiştirdi) (B).",
            illustrationEmoji = "🌾"
        ),
        // Q33 - Agricultural Revolution (Q33)
        Grade8TestQuestion(
            id = "th4_t6_q33",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """32. - 34. soruları aşağıdaki parçaya göre cevaplayınız.

The Agricultural Revolution began roughly 12,000 years ago. It was a significant change in human history that transformed society and lifestyle. Instead of hunting and gathering for food, people started farming as settled communities. This change laid the foundation for the growth of cities and civilisations, as crops and animals could now be farmed to supply the need. As a result, the global population increased from around five million people 10,000 years ago to eight billion today. The reasons for starting farming varied across different regions. In the Near East, for example, climatic changes pushed people to find permanent solutions like annual plants, while in Asia, increased pressure on natural food resources led to a search for homegrown solutions. Regardless of the reasons behind it, farming planted the seeds for the Modern Age.""",
            questionText = """33. It is implied in the passage that ----.""",
            optionA = "there were some problems with food availability in the Near East due to climate change",
            optionB = "hunting and gathering vanished totally with the agricultural revolution",
            optionC = "before agricultural practices, people would live as settled communities",
            optionD = "all the people in the world had the same reason for starting farming",
            optionE = "agriculture means both growing crops and raising animals",
            correctOption = "A",
            explanation = "'In the Near East, for example, climatic changes pushed people to find permanent solutions...' ifadesinden Yakın Doğu'da iklim değişikliği yüzünden gıdaya erişimde sorunlar yaşandığı çıkarılabilir (A).",
            illustrationEmoji = "🌍"
        ),
        // Q34 - Agricultural Revolution (Q34)
        Grade8TestQuestion(
            id = "th4_t6_q34",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """32. - 34. soruları aşağıdaki parçaya göre cevaplayınız.

The Agricultural Revolution began roughly 12,000 years ago. It was a significant change in human history that transformed society and lifestyle. Instead of hunting and gathering for food, people started farming as settled communities. This change laid the foundation for the growth of cities and civilisations, as crops and animals could now be farmed to supply the need. As a result, the global population increased from around five million people 10,000 years ago to eight billion today. The reasons for starting farming varied across different regions. In the Near East, for example, climatic changes pushed people to find permanent solutions like annual plants, while in Asia, increased pressure on natural food resources led to a search for homegrown solutions. Regardless of the reasons behind it, farming planted the seeds for the Modern Age.""",
            questionText = """34. What is the passage mainly about?""",
            optionA = "The main reasons for the Agricultural Revolution",
            optionB = "The relation between the rise of population and agricultural practices",
            optionC = "The Agricultural Revolution and ancient civilisations",
            optionD = "Food shortages and transformation to an agricultural lifestyle",
            optionE = "The Agricultural Revolution and its effects on society and lifestyle",
            correctOption = "E",
            explanation = "Metin Tarım Devrimi'ni ve onun toplum, yaşam tarzı ve medeniyet üzerindeki derin etkilerini genel hatlarıyla ele almaktadır (E).",
            illustrationEmoji = "🌱"
        ),
        // Q35 - Dancing Plague of 1518 (Q35)
        Grade8TestQuestion(
            id = "th4_t6_q35",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """35. - 37. soruları aşağıdaki parçaya göre cevaplayınız.

In July 1518, something strange happened in Strasbourg, a town in Europe. A woman named Frau Troffea suddenly began dancing uncontrollably in the streets. Surprisingly, more and more people joined her, and despite experiencing exhaustion, pain, and even injuries, the dancers were unable to stop. Authorities could not explain it; they thought maybe it was caused by supernatural things or overheated blood. Officials organised public dances, as they thought more dancing would be the solution. However, this intervention was useless, and the dancers started to collapse. After roughly two months, it began to fade away on its own and eventually stopped. This event is called ‘the Dancing Plague of 1518’, and there are still arguments among historians, psychologists, and medical experts about the possible causes of this puzzling incident in history.""",
            questionText = """35. It can be understood from the passage that local people in Strasbourg ----.""",
            optionA = "experienced an event that included dancing willingly",
            optionB = "believed that the reason for dancing might be unnatural forces",
            optionC = "continuously discussed the possible causes of ‘the Dancing Plague’",
            optionD = "organised public events in an attempt to stop dancing",
            optionE = "witnessed an epidemic that was initiated by a woman",
            correctOption = "E",
            explanation = "Frau Troffea adında bir kadının sokaklarda kontrolsüzce dans etmeye başlamasıyla tetiklenen salgına kasaba halkı tanıklık etmiştir: 'witnessed an epidemic that was initiated by a woman' (E).",
            illustrationEmoji = "💃"
        ),
        // Q36 - Dancing Plague of 1518 (Q36)
        Grade8TestQuestion(
            id = "th4_t6_q36",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """35. - 37. soruları aşağıdaki parçaya göre cevaplayınız.

In July 1518, something strange happened in Strasbourg, a town in Europe. A woman named Frau Troffea suddenly began dancing uncontrollably in the streets. Surprisingly, more and more people joined her, and despite experiencing exhaustion, pain, and even injuries, the dancers were unable to stop. Authorities could not explain it; they thought maybe it was caused by supernatural things or overheated blood. Officials organised public dances, as they thought more dancing would be the solution. However, this intervention was useless, and the dancers started to collapse. After roughly two months, it began to fade away on its own and eventually stopped. This event is called ‘the Dancing Plague of 1518’, and there are still arguments among historians, psychologists, and medical experts about the possible causes of this puzzling incident in history.""",
            questionText = """36. Which of the following is true about ‘the Dancing Plague of 1518’ according to the passage?""",
            optionA = "Authorities implemented effective measures to stop it.",
            optionB = "It did not end until September 1518 when it lost its effect.",
            optionC = "It was an unusual case that had a great impact throughout Europe.",
            optionD = "People in town were slightly affected by it, thanks to the medicals.",
            optionE = "It is still a mystery for a few people from the intellectual circle.",
            correctOption = "B",
            explanation = "Temmuz 1518'de başlayan olay yaklaşık iki ay sonra (Eylül 1518 civarında) kendiliğinden etkisini kaybedip durmuştur: 'After roughly two months, it began to fade away on its own and eventually stopped' (B).",
            illustrationEmoji = "⏳"
        ),
        // Q37 - Dancing Plague of 1518 (Q37)
        Grade8TestQuestion(
            id = "th4_t6_q37",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """35. - 37. soruları aşağıdaki parçaya göre cevaplayınız.

In July 1518, something strange happened in Strasbourg, a town in Europe. A woman named Frau Troffea suddenly began dancing uncontrollably in the streets. Surprisingly, more and more people joined her, and despite experiencing exhaustion, pain, and even injuries, the dancers were unable to stop. Authorities could not explain it; they thought maybe it was caused by supernatural things or overheated blood. Officials organised public dances, as they thought more dancing would be the solution. However, this intervention was useless, and the dancers started to collapse. After roughly two months, it began to fade away on its own and eventually stopped. This event is called ‘the Dancing Plague of 1518’, and there are still arguments among historians, psychologists, and medical experts about the possible causes of this puzzling incident in history.""",
            questionText = """37. The underlined phrasal verb ‘fade away’ is closest in meaning to ----.""",
            optionA = "remain",
            optionB = "inhabit",
            optionC = "vanish",
            optionD = "compile",
            optionE = "construct",
            correctOption = "C",
            explanation = "'fade away': yavaş yavaş kaybolmak / sönmek, en yakın anlamlısı 'vanish' (kaybolmak, yok olmak) sözcüğüdür (C).",
            illustrationEmoji = "💨"
        ),
        // Q38 - Egyptian Pyramids (Q38)
        Grade8TestQuestion(
            id = "th4_t6_q38",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """38. - 40. soruları aşağıdaki parçaya göre cevaplayınız.

The Egyptian pyramids are ancient structures that were built in Egypt thousands of years ago. They are famous for their great size and shape, as well as the mystery of their construction. Historians and archaeologists have studied these pyramids for a long time and have come up with different theories on their building process. The techniques that were used to move and place the stones have been the main points of disagreement. According to one theory, the pyramids were constructed by thousands of workers who used simple tools like ropes and wooden ramps to move huge stones. Another theory, on the other hand, claims that the Egyptians applied developed engineering techniques that we still cannot fully understand today. Despite these hypotheses, the exact methods that were used to build the pyramids remain a topic of discussion.""",
            questionText = """38. It is stated in the passage that the construction of the Egyptian pyramids ----.""",
            optionA = "is no longer a secret, thanks to the enormous efforts of archaeologists",
            optionB = "has been a subject of argument among scholars from different areas",
            optionC = "required a detailed knowledge of mathematics and geometry",
            optionD = "involved only the physical capabilities of the early Egyptians",
            optionE = "could not be finished due to disagreements on building techniques",
            correctOption = "B",
            explanation = "Piramitlerin inşa teknikleri tarihçiler ve arkeologlar arasında farklı teorilere ve tartışmalara konu olmuştur: 'has been a subject of argument among scholars from different areas' (B).",
            illustrationEmoji = "🔺"
        ),
        // Q39 - Egyptian Pyramids (Q39)
        Grade8TestQuestion(
            id = "th4_t6_q39",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """38. - 40. soruları aşağıdaki parçaya göre cevaplayınız.

The Egyptian pyramids are ancient structures that were built in Egypt thousands of years ago. They are famous for their great size and shape, as well as the mystery of their construction. Historians and archaeologists have studied these pyramids for a long time and have come up with different theories on their building process. The techniques that were used to move and place the stones have been the main points of disagreement. According to one theory, the pyramids were constructed by thousands of workers who used simple tools like ropes and wooden ramps to move huge stones. Another theory, on the other hand, claims that the Egyptians applied developed engineering techniques that we still cannot fully understand today. Despite these hypotheses, the exact methods that were used to build the pyramids remain a topic of discussion.""",
            questionText = """39. According to the passage, one of the theories suggests that ----.""",
            optionA = "Egyptians used methods of engineering beyond our current understanding",
            optionB = "the pyramids were built with the help of complex tools like a wooden ramp",
            optionC = "putting the heavy rocks on top was the most difficult part of the construction",
            optionD = "the workers did not have to put in much physical effort during the building period",
            optionE = "thousands of different mechanisms were used to move the stone blocks",
            correctOption = "A",
            explanation = "Parçada ikinci teori: 'claims that the Egyptians applied developed engineering techniques that we still cannot fully understand today' (bugün tam olarak anlayamadığımız gelişmiş mühendislik teknikleri kullandıklarını öne sürer) (A).",
            illustrationEmoji = "📐"
        ),
        // Q40 - Egyptian Pyramids (Q40)
        Grade8TestQuestion(
            id = "th4_t6_q40",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """38. - 40. soruları aşağıdaki parçaya göre cevaplayınız.

The Egyptian pyramids are ancient structures that were built in Egypt thousands of years ago. They are famous for their great size and shape, as well as the mystery of their construction. Historians and archaeologists have studied these pyramids for a long time and have come up with different theories on their building process. The techniques that were used to move and place the stones have been the main points of disagreement. According to one theory, the pyramids were constructed by thousands of workers who used simple tools like ropes and wooden ramps to move huge stones. Another theory, on the other hand, claims that the Egyptians applied developed engineering techniques that we still cannot fully understand today. Despite these hypotheses, the exact methods that were used to build the pyramids remain a topic of discussion.""",
            questionText = """40. One can understand from the passage that the pyramids’ size ----.""",
            optionA = "is much greater than most people think",
            optionB = "was decided by the skilled workers of ancient Egypt",
            optionC = "is less recognised than their building process",
            optionD = "is not the only thing that is known by many people",
            optionE = "catches much more attention than their form",
            correctOption = "D",
            explanation = "'They are famous for their great size and shape, as well as the mystery of their construction' ifadesinden boyutlarının yanı sıra şekilleri ve inşaat gizemlerinin de bilindiği anlaşılır (D).",
            illustrationEmoji = "🏛️"
        )
    )

    // ==========================================
    // TEST 7 (Questions 41 - 50)
    // Dialogue Completion & Restatement
    // ==========================================
    val test7Questions = listOf(
        // Q41 - Dialogue (Renaissance figures)
        Grade8TestQuestion(
            id = "th4_t7_q41",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """Dora:
– Hey, can you help me with my assignment about the key figures in the Renaissance?
Frank:
– You can study Leonardo da Vinci and Michelangelo. They contributed to the period a lot.
Dora:
– ----
Frank:
– Exactly! They left a significant impact not only on art but also on science.""",
            optionA = "Oh, it’s a great start! As far as I know, they both had diverse talents.",
            optionB = "I’ve already written an essay about them. Any other ideas?",
            optionC = "Yes, I find Da Vinci’s paintings amazing, especially the Mona Lisa.",
            optionD = "Not sure. I want to prepare a project about a female person.",
            optionE = "Really? I think they are not the ones who had a big influence.",
            correctOption = "A",
            explanation = "Frank'in 'Exactly! They left a significant impact not only on art but also on science' yanıtı, Dora'nın onların çok yönlü yeteneklerine (diverse talents) değindiğini gösterir (A).",
            illustrationEmoji = "🎨"
        ),
        // Q42 - Dialogue (Great Fire of London)
        Grade8TestQuestion(
            id = "th4_t7_q42",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """Neil:
– Do you know about the Great Fire of London?
Ashley:
– Yes, I heard it started in a bakery on Pudding Lane in 1666.
Neil:
– ----
Ashley:
– Indeed. Many lost everything they owned, and it took years for London to rebuild and recover from the destruction.""",
            optionA = "Was the Great Fire of London limited to just a few streets?",
            optionB = "I think new building regulations were presented to prevent such a disaster.",
            optionC = "It must have been devastating for the people living there.",
            optionD = "The fire spread due to strong winds to the wooden structures of the city.",
            optionE = "Do you think this fire was started intentionally, or was it just an accident?",
            correctOption = "C",
            explanation = "Ashley'nin 'Indeed. Many lost everything they owned...' (Gerçekten de öyle, pek çok insan sahip olduğu her şeyi kaybetti) onayı, Neil'ın 'Orada yaşayan insanlar için yıkıcı olmuş olmalı' (C) sözüne karşılıktır.",
            illustrationEmoji = "🔥"
        ),
        // Q43 - Dialogue (Roman Cursus Publicus)
        Grade8TestQuestion(
            id = "th4_t7_q43",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """Erin:
– Have you seen the article about the ancient Romans who had their own ‘Internet’?
Ross:
– ----
Erin:
– Okay, maybe not ‘Internet’ actually, but they had a system, which is called Cursus Publicus.
Ross:
– Wow, that’s interesting! Tell me more about it.""",
            optionA = "I know some of the details, but not all of them. What did you find surprising?",
            optionB = "The Romans? Their Internet? Sounds like something out of a sci-fi film!",
            optionC = "You know, I’ve been very busy lately, but I’ll try to make time to read it.",
            optionD = "Yeah, I skimmed the article. It was exciting to learn about their ‘Internet’.",
            optionE = "Honestly, history, particularly ancient history, is not really my area of interest.",
            correctOption = "B",
            explanation = "Erin'in 'Tamam, aslında tam olarak internet değil ama...' açıklaması, Ross'un 'Romalılar mı? Onların interneti mi? Bilimkurgu filmlerinden fırlamış gibi duruyor!' şaşkınlığına cevaptır (B).",
            illustrationEmoji = "📜"
        ),
        // Q44 - Dialogue (Sumerians)
        Grade8TestQuestion(
            id = "th4_t7_q44",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """Instructor:
– ----
Student:
– I didn’t know that! What are their other contributions?
Instructor:
– They built monumental structures called ‘ziggurats’ and developed mathematical concepts like the number system based on 60.
Student:
– That’s fascinating! It seems like they were incredibly innovative.""",
            optionA = "Mesopotamia is often called the cradle of civilisations for its ancient cultures.",
            optionB = "All the city-states of Sumer were surrounded by walls for defence.",
            optionC = "The Sumerians are recognised for their creative characteristics.",
            optionD = "Anatolia is rich in cultural diversity and has great historical significance.",
            optionE = "The Sumerians actually did a lot more than just invent the writing system.",
            correctOption = "E",
            explanation = "Öğrencinin 'Bunu bilmiyordum! Başka ne gibi katkıları var?' sorusu, eğitmenin Sümerlilerin sadece yazıyı icat etmekle kalmayıp çok daha fazlasını yaptığına dikkat çekmesine yanıt verir (E).",
            illustrationEmoji = "🏛️"
        ),
        // Q45 - Dialogue (Zhou Dynasty)
        Grade8TestQuestion(
            id = "th4_t7_q45",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """Mr Roach:
– Luis, tell me the name of the longest-lasting dynasty of China throughout history, please.
Luis:
– ----
Mr Roach:
– OK. It lasted for about 800 years, and Confucius lived during this period.
Luis:
– Oh, it just clicked! It’s the Zhou dynasty.""",
            optionA = "Sure. I’ve been studying it for almost two months.",
            optionB = "I don’t know the answer, as I was absent from the previous class.",
            optionC = "Sorry, Sir. I can’t remember it. Could you give me a clue?",
            optionD = "Certainly! It’s the Qin dynasty. It was established in 221 BCE.",
            optionE = "I can’t, but I’ll tell you about historical places in China instead.",
            correctOption = "C",
            explanation = "Öğretmenin 'Tamam. Yaklaşık 800 yıl sürdü ve Konfüçyüs bu dönemde yaşadı' şeklinde ipucu vermesi, Luis'in 'Hatırlayamıyorum, bir ipucu verebilir misiniz?' (C) ricasından kaynaklanır.",
            illustrationEmoji = "🐉"
        ),
        // Q46 - Dialogue (Wheel vs Printing Press)
        Grade8TestQuestion(
            id = "th4_t7_q46",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """Tom:
– Sally, what do you think is the invention that shaped history the most?
Sally:
– The wheel? Without it, we wouldn’t have cars, bikes, or even carts.
Tom:
– ----
Sally:
– You’re right! I think it’s hard to choose just one.""",
            optionA = "Yeah, good point! It transformed both information and communication.",
            optionB = "For me, it is the printing press. It fueled the spread of knowledge and ideas.",
            optionC = "Totally! It has saved countless lives since its invention.",
            optionD = "I don’t think so. It prevented the rise of civilisation and urbanisation.",
            optionE = "Maybe, but don’t you think it changed communication?",
            correctOption = "B",
            explanation = "Sally'nin 'Haklısın! Sanırım sadece birini seçmek zor' demesi, Tom'un matbaanın bilgi ve fikirlerin yayılmasını hızlandırmasını öne sürmesiyle alternatif sunmasından ileri gelir (B).",
            illustrationEmoji = "🖨️"
        ),
        // Q47 - Dialogue (Barter System)
        Grade8TestQuestion(
            id = "th4_t7_q47",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """Helen:
– Trade began as a barter system; people exchanged objects or used them as currency.
Luke:
– ----
Helen:
– Well, for example, while some used shells or pearls as currency, others traded animal skins for food.
Luke:
– Wow! The trading methods of ancient societies are really creative.""",
            optionA = "Did traders negotiate prices in the barter system in ancient times?",
            optionB = "When did these alternative forms of currency first emerge?",
            optionC = "What were the typical animals that ancient people exchanged?",
            optionD = "How did prehistoric traders find the method of exchange?",
            optionE = "What kind of things did they use instead of coins or bills?",
            correctOption = "E",
            explanation = "Helen'in deniz kabukları, inciler ve hayvan derilerinden örnek vermesi, Luke'un 'Madeni para veya banknot yerine ne tür şeyler kullanıyorlardı?' sorusuna doğrudan yanıttır (E).",
            illustrationEmoji = "🐚"
        ),
        // Q48 - Dialogue (Taş Tepeler)
        Grade8TestQuestion(
            id = "th4_t7_q48",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """Archaeologist:
– ‘Taş Tepeler’ is an area in Şanlıurfa, and it is full of ancient archaeological sites. It’s a treasure house of history!
Reporter:
– Wow! What did you find there?
Archaeologist:
– ----
Reporter:
– So, it’s like stepping back in time.""",
            optionA = "Our researchers studied some ancient pottery-making techniques.",
            optionB = "We unearthed a hidden treasure chest that is filled with gold and jewels.",
            optionC = "Excavations provided unexpected findings about our ancient past.",
            optionD = "We found a secret underground tunnel that led to an empty chamber.",
            optionE = "We discovered unusual T-shaped stones and abandoned settlements.",
            correctOption = "E",
            explanation = "Şanlıurfa Taş Tepeler bölgesindeki kazıların en belirgin keşifleri 'T biçimli dikilitaşlar ve yerleşim alanlarıdır' (E).",
            illustrationEmoji = "🗿"
        ),
        // Q49 - Restatement (Phoenician Alphabet)
        Grade8TestQuestion(
            id = "th4_t7_q49",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = """The Phoenician alphabet holds a special place in history due to its simplicity and adaptability.""",
            optionA = "The exceptional simplicity and adaptability of the Phoenician alphabet contribute to its historical significance.",
            optionB = "The Phoenician alphabet’s historical position results from its extreme simplicity and adaptability.",
            optionC = "The Phoenician alphabet is known for its simplicity and adaptability, and it has a significant role.",
            optionD = "Since the Phoenician alphabet was simple and adaptable, it occupies a particular position in history.",
            optionE = "The Phoenician alphabet would not have been historically significant without its simplicity and adaptability.",
            correctOption = "D",
            explanation = "'due to its simplicity and adaptability' = 'Since the Phoenician alphabet was simple and adaptable', 'holds a special place in history' = 'it occupies a particular position in history' (D).",
            illustrationEmoji = "🔤"
        ),
        // Q50 - Restatement (Steam Engine)
        Grade8TestQuestion(
            id = "th4_t7_q50",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = """It was not until the steam engine was invented that society saw a drastic change in industry.""",
            optionA = "There were a lot of industrial changes in society before the steam engine was invented.",
            optionB = "The invention of the steam engine was the starting point of a significant change in industry for society.",
            optionC = "When the steam engine was invented, society had already seen a radical change in industry.",
            optionD = "Society experienced a small change after the industrial steam engine was developed.",
            optionE = "The invention of the steam engine was the most drastic change in industry society had ever seen.",
            correctOption = "B",
            explanation = "'It was not until X that Y' kalıbı, Y'nin ancak X gerçekleştikten sonra başladığını belirtir: Buhar makinesinin icadı toplum için sanayide önemli bir değişimin başlangıç noktası oldu (B).",
            illustrationEmoji = "🚂"
        )
    )

    // ==========================================
    // TEST 8 (Questions 51 - 60)
    // Restatement & Situations
    // ==========================================
    val test8Questions = listOf(
        // Q51 - Restatement (Queen Elizabeth)
        Grade8TestQuestion(
            id = "th4_t8_q51",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = """Queen Elizabeth’s era was a period of significant cultural and political influence in England.""",
            optionA = "After the death of Queen Elizabeth, England was able to make significant cultural and political changes.",
            optionB = "Queen Elizabeth played a key role in England’s major power on the global stage in both art and politics.",
            optionC = "During the reign of Queen Elizabeth, England experienced a time of great cultural and political impact.",
            optionD = "Queen Elizabeth’s reign was characterised by an era of cultural and economic growth in England.",
            optionE = "Arts and politics developed during Queen Elizabeth’s time, which shaped England’s future for centuries.",
            correctOption = "C",
            explanation = "'Queen Elizabeth’s era was a period of...' = 'During the reign of Queen Elizabeth, England experienced a time of...', 'significant cultural and political influence' = 'great cultural and political impact' (C).",
            illustrationEmoji = "👑"
        ),
        // Q52 - Restatement (Turkish Women Voting Rights)
        Grade8TestQuestion(
            id = "th4_t8_q52",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = """Turkish women had gained the right to vote before women in many European countries.""",
            optionA = "Women in Europe did not have the same voting rights as most Turkish women.",
            optionB = "When a lot of women in Türkiye started to vote, women in Europe had already been voting.",
            optionC = "Most European countries had already granted women the right to vote before Türkiye did.",
            optionD = "A large number of European women got the right to vote after women in Türkiye did.",
            optionE = "Among many countries in Europe, Türkiye was the first to grant women the right to vote.",
            correctOption = "D",
            explanation = "Türk kadınlarının birçok Avrupa ülkesindeki kadınlardan önce oy kullanma hakkını kazanmış olması, çok sayıda Avrupalı kadının bu hakkı Türk kadınlarından sonra elde ettiğini ifade eder (D).",
            illustrationEmoji = "🗳️"
        ),
        // Q53 - Restatement (Ottoman Trade Routes)
        Grade8TestQuestion(
            id = "th4_t8_q53",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = """The Ottoman Empire gained power after it expanded its influence over strategic trade routes.""",
            optionA = "Before the Ottoman Empire developed authority, it did not expand its strategic trade routes.",
            optionB = "Following its expansion of influence over strategic trade routes, the Ottoman Empire grew in power.",
            optionC = "If the Ottoman Empire did not become powerful, it would not influence trade routes and expand.",
            optionD = "The Ottoman Empire could not expand its borders until it controlled strategic trade routes.",
            optionE = "As a result of gaining power, the Ottoman Empire increased its authority over important trade routes.",
            correctOption = "B",
            explanation = "'after it expanded its influence over strategic trade routes' = 'Following its expansion of influence over strategic trade routes', 'The Ottoman Empire gained power' = 'the Ottoman Empire grew in power' (B).",
            illustrationEmoji = "🗺️"
        ),
        // Q54 - Restatement (Muslim Scholars)
        Grade8TestQuestion(
            id = "th4_t8_q54",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = """Muslim scholars not only conserved earlier traditions but also made new contributions to science.""",
            optionA = "Earlier traditions made great contributions to science, and Muslim scholars conserved them.",
            optionB = "Muslim scholars’ most important contribution to science was saving previous traditions.",
            optionC = "Muslim scholars preferred making new contributions to conserving earlier traditions.",
            optionD = "Muslim scholars both safeguarded the previous traditions and made new scientific contributions.",
            optionE = "Muslim scholars made more significant contributions to science compared to earlier traditions.",
            correctOption = "D",
            explanation = "'not only ... but also ...' kalıbı 'both ... and ...' ile eşanlamlıdır: Müslüman bilginler hem önceki gelenekleri korumuş (safeguarded) hem de bilime yeni katkılarda bulunmuşlardır (D).",
            illustrationEmoji = "📚"
        ),
        // Q55 - Restatement (Hittites Tablets)
        Grade8TestQuestion(
            id = "th4_t8_q55",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = """Little had been known about the Hittites until the tablets were excavated from the ruins.""",
            optionA = "After the tablets had been uncovered from the remains, more became known about the Hittites.",
            optionB = "There was already plenty of knowledge about the Hittites before the tablets were discovered in the ruins.",
            optionC = "The adequate information about the Hittites was acquired thanks to the tablets from the ruins.",
            optionD = "The discovery of tablets in the ruins did not increase the existing information about the Hittites.",
            optionE = "Hittites had been known abundantly even before the tablets were excavated from the remains.",
            correctOption = "A",
            explanation = "Tabletler kalıntılardan çıkarılana kadar Hititler hakkında pek az şey biliniyordu cümlesi, tabletler gün yüzüne çıkarıldıktan sonra onlar hakkında daha çok şey öğrenildiği anlamına gelir (A).",
            illustrationEmoji = "🏺"
        ),
        // Q56 - Restatement (French Revolution)
        Grade8TestQuestion(
            id = "th4_t8_q56",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = """The French Revolution had an impact all around the world because it inspired reforms in many countries.""",
            optionA = "Inspiration from the French Revolution led to reforms in many countries, and this shows its clear influence.",
            optionB = "Numerous nations underwent revolutionary transformations as a result of the French Revolution.",
            optionC = "Since the French Revolution, many countries around the world have been making important and effective reforms.",
            optionD = "The French Revolution has served as a source of inspiration for reforms in many countries around the world.",
            optionE = "The influence of the French Revolution was global, as it gave inspiration for changes in numerous nations.",
            correctOption = "E",
            explanation = "'had an impact all around the world' = 'influence was global', 'because it inspired reforms in many countries' = 'as it gave inspiration for changes in numerous nations' (E).",
            illustrationEmoji = "🗽"
        ),
        // Q57 - Situation (Prehistoric Humans & Modern Needs)
        Grade8TestQuestion(
            id = "th4_t8_q57",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = """While hiking with a friend, you see ancient rock formations and discuss theories about the lives of prehistoric humans. While your friend claims that those times and the modern world are very different, you actually think that they are similar in many respects. To give an example of this, you say: ----""",
            optionA = "Despite the technological changes, our basic needs are similar.",
            optionB = "I understand you, but I still think our lives are very different from theirs.",
            optionC = "We don’t have to worry about hunting for our food or defending ourselves.",
            optionD = "We’re similar as we still seek shelter, food, and bonding, just like them.",
            optionE = "If I had lived in those times, I’d not have been able to hunt.",
            correctOption = "D",
            explanation = "Benzerliklere somut örnek vermek için: 'Tıpkı onlar gibi biz de barınak, yiyecek ve bağ kurma arayışındayız, bu yüzden benzeriz' (D).",
            illustrationEmoji = "🧗"
        ),
        // Q58 - Situation (Ottoman Artefacts in Antique Store)
        Grade8TestQuestion(
            id = "th4_t8_q58",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = """While shopping at an antique store with a friend, you see a collection of Ottoman Empire artefacts. As you examine the intricate designs and handiwork of the items, you mention the significance of the empire’s cultural heritage with admiration. So you say: ----""",
            optionA = "I’m fascinated with every detail of the Ottoman Empire’s cultural legacy.",
            optionB = "Ottoman heritage is priceless, but we have a focus on it in the present art.",
            optionC = "Everyone knows about the Ottoman civilisation’s cultural contributions.",
            optionD = "These artefacts are probably fake. I doubt that they’re authentic pieces.",
            optionE = "It’s amazing to see modern handmade pieces, as they reflect the culture.",
            correctOption = "A",
            explanation = "Kültürel mirasa hayranlığınızı dile getirmek için: 'Osmanlı İmparatorluğu'nun kültürel mirasının her detayına hayran kaldım' (A).",
            illustrationEmoji = "🏺"
        ),
        // Q59 - Situation (Sumerians Video Project Anxiety)
        Grade8TestQuestion(
            id = "th4_t8_q59",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = """You are supposed to create a short video about the Sumerians for your history class. As they were one of the most developed ancient civilisations, you do not want to miss any important details. You feel anxious, so you ask your teacher: ----""",
            optionA = "I’m not a huge fan of being on camera. Could I instead write a paper?",
            optionB = "I’m nervous about making the video on time. Can you give me extra time, Sir?",
            optionC = "Sir, do you believe I should study another ancient civilisation?",
            optionD = "I think I should focus on their contributions to writing, right?",
            optionE = "Sir, I’m worried about my video. How can I make sure it hits the key points?",
            correctOption = "E",
            explanation = "Önemli noktaları kaçırmaktan endişelendiğiniz için öğretmeninize: 'Hocam, videom hakkında endişeliyim. Kilit noktalara değindiğinden nasıl emin olabilirim?' (E) diye sorarsınız.",
            illustrationEmoji = "📹"
        ),
        // Q60 - Situation (Careless Student Handling Figurine)
        Grade8TestQuestion(
            id = "th4_t8_q60",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = """57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = """You are an archaeology professor who is leading a team of students on an excavation. During the dig, you notice that one student is holding a delicate clay figurine carelessly. With the historical significance of the artefact in mind, you want to warn him politely. So you say: ----""",
            optionA = "Hey, what are you doing? You’re handling that figurine as if it were a toy!",
            optionB = "Be more cautious with it, please. Every item here is of great importance.",
            optionC = "You’ve broken it! Do you have any idea how valuable that artefact was?",
            optionD = "Be more careful, or you’ll be off this excavation team before you know it.",
            optionE = "Calm down! You don’t always have to follow excavation protocols.",
            correctOption = "B",
            explanation = "Tarihi eserin önemini hatırlatarak öğrenciyi kibarca uyarmak için: 'Lütfen onunla daha dikkatli ol. Buradaki her eşya büyük önem taşımaktadır' (B).",
            illustrationEmoji = "🏺"
        )
    )
}
