package com.example.data.repository

import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * Extra Tests for Theme 3: Wellness and Healing (Sağlık ve İyileşme)
 * Batch 2: Test 10, Test 11, Test 12 (Questions 31 - 60)
 */
object Theme3ExtraTestsPart2 {

    // ==========================================
    // TEST 10 (Questions 31 - 40)
    // Reading Comprehension:
    // Q31: Acupuncture Popularity
    // Q32-34: Quality Sleep
    // Q35-37: Vitamins
    // Q38-40: Ibn Sina & The Canon of Medicine
    // ==========================================
    val test10Questions = listOf(
        // Q31 Passage: Alternative healing practices (Acupuncture)
        Grade8TestQuestion(
            id = "th3_t10_q31",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """Alternative healing practices, such as acupuncture, have gained popularity recently. Acupuncture is an ancient Chinese therapy that involves putting thin needles into specific points on the body to decrease pain and support overall well-being. Many people see it as a complementary treatment for many problems, including chronic pain, stress, and digestive disorders. The basic idea behind acupuncture is that the body has energy channels, and by warning specific points along these channels, harmony and balance can be restored. While some scientific studies support the effectiveness of acupuncture, others are not sure about its mechanisms. However, acupuncture is still popular among people who are looking for natural and holistic ways to recover.""",
            questionText = "31. What is the passage mainly about?",
            optionA = "The dangers of using acupuncture as a main treatment",
            optionB = "The history of acupuncture in modern healthcare",
            optionC = "The popularity and holistic nature of acupuncture",
            optionD = "The effectiveness of acupuncture in treating specific conditions",
            optionE = "The benefits of traditional, ancient Chinese medicine",
            correctOption = "C",
            explanation = "Parça akupunkturun popülaritesini ve doğal, bütüncül (holistik) bir tedavi yöntemi olarak neden tercih edildiğini anlatmaktadır (The popularity and holistic nature of acupuncture).",
            illustrationEmoji = "🪡"
        ),

        // Q32-34 Passage: Quality Sleep
        Grade8TestQuestion(
            id = "th3_t10_q32",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """32. - 34. soruları aşağıdaki parçaya göre cevaplayınız.

Quality sleep is vital for overall well-being, yet many struggle to achieve it. Fortunately, there are several practical steps to improve sleep quality significantly. First, having a regular sleep schedule is important; going to bed and waking up at the same time every day regulates the body’s internal clock. Creating a relaxing bedroom environment that is dark, quiet, and cool can also help you sleep better. It is crucial to limit screen time before bed, as the light from electronic devices might disrupt sleep. Additionally, engaging in regular physical activity is also good for better and deeper sleep. However, it is best not to exercise too close to bedtime. Remember, sleep is an essential component of good health, just like diet and exercise.""",
            questionText = "32. Which of the following can be understood from the passage about quality sleep?",
            optionA = "Exercise right before bedtime is advised for better sleep.",
            optionB = "A warm and dark bedroom is enough for quality sleep.",
            optionC = "Using a phone immediately before bed has no impact on sleep quality.",
            optionD = "Irregular sleep patterns do not affect everyone in the same way.",
            optionE = "Some people experience it without putting much effort into it.",
            correctOption = "D",
            explanation = "Metinde uyku düzeni ve uykunun önemi vurgulanmaktadır. 'many struggle to achieve it' ifadesi kaliteli uykunun herkes için aynı olmadığını ve zorlananlar olduğunu gösterir.",
            illustrationEmoji = "😴"
        ),
        Grade8TestQuestion(
            id = "th3_t10_q33",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """32. - 34. soruları aşağıdaki parçaya göre cevaplayınız.

Quality sleep is vital for overall well-being, yet many struggle to achieve it. Fortunately, there are several practical steps to improve sleep quality significantly. First, having a regular sleep schedule is important; going to bed and waking up at the same time every day regulates the body’s internal clock. Creating a relaxing bedroom environment that is dark, quiet, and cool can also help you sleep better. It is crucial to limit screen time before bed, as the light from electronic devices might disrupt sleep. Additionally, engaging in regular physical activity is also good for better and deeper sleep. However, it is best not to exercise too close to bedtime. Remember, sleep is an essential component of good health, just like diet and exercise.""",
            questionText = "33. According to the passage, which of the following is true?",
            optionA = "Limiting screen time is the best way for improving health.",
            optionB = "The body’s internal clock changes regularly with a sleep routine.",
            optionC = "Sleep is as important to good health as diet and exercise.",
            optionD = "It is unnecessary to go to bed at the same time every day.",
            optionE = "Some steps of sleeping techniques are not practical at all.",
            correctOption = "C",
            explanation = "Parçanın son cümlesinde açıkça: 'Remember, sleep is an essential component of good health, just like diet and exercise' denmektedir (Uyku, beslenme ve egzersiz kadar sağlık için önemlidir).",
            illustrationEmoji = "🛌"
        ),
        Grade8TestQuestion(
            id = "th3_t10_q34",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """32. - 34. soruları aşağıdaki parçaya göre cevaplayınız.

Quality sleep is vital for overall well-being, yet many struggle to achieve it. Fortunately, there are several practical steps to improve sleep quality significantly. First, having a regular sleep schedule is important; going to bed and waking up at the same time every day regulates the body’s internal clock. Creating a relaxing bedroom environment that is dark, quiet, and cool can also help you sleep better. It is crucial to limit screen time before bed, as the light from electronic devices might disrupt sleep. Additionally, engaging in regular physical activity is also good for better and deeper sleep. However, it is best not to exercise too close to bedtime. Remember, sleep is an essential component of good health, just like diet and exercise.""",
            questionText = "34. The author’s primary purpose is to ----.",
            optionA = "inform readers about strategies for improving sleep quality",
            optionB = "encourage readers to buy some products for better sleep",
            optionC = "entertain readers with amusing observations about sleep",
            optionD = "criticise modern technology for sleep interruptions",
            optionE = "argue the importance of having a regular exercise routine",
            correctOption = "A",
            explanation = "Yazarın temel amacı uyku kalitesini artırmaya yönelik pratik adımları ve stratejileri okuyuculara aktarmaktır (inform readers about strategies for improving sleep quality).",
            illustrationEmoji = "💡"
        ),

        // Q35-37 Passage: Vitamins
        Grade8TestQuestion(
            id = "th3_t10_q35",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """35. - 37. soruları aşağıdaki parçaya göre cevaplayınız.

Vitamins are the superheroes of the nutrient world; each has benefits for the body’s various functions. They are divided into water-soluble and fat-soluble ones. Types B and C form the first group. The body cannot store them, so individuals must regularly replace them through diet. Frequent but small doses of intake are required, as extra amounts are removed from the body. They are essential for immune health, brain function, and more. Colourful fruits, leafy greens, and whole grains have them abundantly. On the other hand, types A, D, E, and K are fat-soluble and stored in the fat tissues and liver to boost bones and vision. They are removed from the body much more slowly, unlike water-soluble vitamins. Dairy products, fatty fish, and leafy vegetables contain them. All in all, adequate and proper intake of both categories is vital for health.""",
            questionText = "35. According to the passage, which of the following is true about vitamins?",
            optionA = "Water-soluble vitamins stay in the body longer than fat-soluble ones.",
            optionB = "Various food sources provide different types of vitamins to the body.",
            optionC = "Both sorts of vitamins are only found in animal-based foods.",
            optionD = "The body can produce all kinds of fat-soluble vitamins naturally.",
            optionE = "Leafy vegetables are a poor source of water-soluble vitamins.",
            correctOption = "B",
            explanation = "Metinde meyveler, yeşillikler, tam tahıllar, süt ürünleri ve yağlı balıklar gibi çeşitli gıdaların farklı vitamin türlerini sağladığı anlatılmaktadır (Various food sources provide different types of vitamins to the body).",
            illustrationEmoji = "🥗"
        ),
        Grade8TestQuestion(
            id = "th3_t10_q36",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """35. - 37. soruları aşağıdaki parçaya göre cevaplayınız.

Vitamins are the superheroes of the nutrient world; each has benefits for the body’s various functions. They are divided into water-soluble and fat-soluble ones. Types B and C form the first group. The body cannot store them, so individuals must regularly replace them through diet. Frequent but small doses of intake are required, as extra amounts are removed from the body. They are essential for immune health, brain function, and more. Colourful fruits, leafy greens, and whole grains have them abundantly. On the other hand, types A, D, E, and K are fat-soluble and stored in the fat tissues and liver to boost bones and vision. They are removed from the body much more slowly, unlike water-soluble vitamins. Dairy products, fatty fish, and leafy vegetables contain them. All in all, adequate and proper intake of both categories is vital for health.""",
            questionText = "36. It can be inferred from the passage that people with low vitamin A levels ----.",
            optionA = "probably suffer from common vision problems",
            optionB = "are advised to avoid eating leafy vegetables",
            optionC = "should eat foods with water-soluble vitamins",
            optionD = "are not required to be careful about their diets",
            optionE = "may also have inadequate vitamin D level",
            correctOption = "A",
            explanation = "Metinde A, D, E ve K vitaminlerinin kemikleri ve görmeyi güçlendirmek için depolandığı (to boost bones and vision) belirtildiğinden, A vitamini eksikliği çekenlerin görme problemleri yaşayabileceği çıkarımı yapılabilir.",
            illustrationEmoji = "👁️"
        ),
        Grade8TestQuestion(
            id = "th3_t10_q37",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """35. - 37. soruları aşağıdaki parçaya göre cevaplayınız.

Vitamins are the superheroes of the nutrient world; each has benefits for the body’s various functions. They are divided into water-soluble and fat-soluble ones. Types B and C form the first group. The body cannot store them, so individuals must regularly replace them through diet. Frequent but small doses of intake are required, as extra amounts are removed from the body. They are essential for immune health, brain function, and more. Colourful fruits, leafy greens, and whole grains have them abundantly. On the other hand, types A, D, E, and K are fat-soluble and stored in the fat tissues and liver to boost bones and vision. They are removed from the body much more slowly, unlike water-soluble vitamins. Dairy products, fatty fish, and leafy vegetables contain them. All in all, adequate and proper intake of both categories is vital for health.""",
            questionText = "37. One can understand from the passage that water-soluble vitamins ----.",
            optionA = "are mostly found in green foods and dairy products",
            optionB = "can enter the human body only through supplements",
            optionC = "have significant roles in having robust bones",
            optionD = "are not just vital for the health of immune system",
            optionE = "are mainly stored in the body’s fat tissues",
            correctOption = "D",
            explanation = "Metinde suda çözünen vitaminlerin (B ve C) bağışıklığın yanı sıra beyin fonksiyonları ve fazlası için gerekli olduğu belirtilir: 'essential for immune health, brain function, and more' (D seçeneği).",
            illustrationEmoji = "🍊"
        ),

        // Q38-40 Passage: Ibn Sina
        Grade8TestQuestion(
            id = "th3_t10_q38",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """38. - 40. soruları aşağıdaki parçaya göre cevaplayınız.

Ibn Sina was a prominent scholar from the Islamic Golden Age. He was born in 980 AD in present-day Uzbekistan. He was very famous for his knowledge and wisdom in various fields, including medicine, philosophy, astronomy, and mathematics. However, he is mostly remembered for his significant contributions to the medical sciences. His most well-known book, The Canon of Medicine, presented a broad range of medical topics in a detailed way. In the book, Ibn Sina gathered a great deal of information on anatomy, physiology, pathology, and pharmacology. He described many diseases and their treatments and emphasised the importance of clinical experience in medicine. It stayed as a standard reference book across Europe and the Islamic world for centuries.""",
            questionText = "38. It is understood from the passage that The Canon of Medicine ----.",
            optionA = "drew attention from philosophers all over the world",
            optionB = "had a strong influence not only on Islamic countries",
            optionC = "contained knowledge about many fields, like astronomy",
            optionD = "was the most famous medical textbook in Uzbekistan",
            optionE = "was not considered a valuable resource at the time",
            correctOption = "B",
            explanation = "Metinde El-Kanun fi't-Tıbb kitabının yüzyıllar boyunca hem Avrupa'da hem de İslam dünyasında standart başvuru kaynağı olduğu belirtilmiştir (had a strong influence not only on Islamic countries).",
            illustrationEmoji = "📜"
        ),
        Grade8TestQuestion(
            id = "th3_t10_q39",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """38. - 40. soruları aşağıdaki parçaya göre cevaplayınız.

Ibn Sina was a prominent scholar from the Islamic Golden Age. He was born in 980 AD in present-day Uzbekistan. He was very famous for his knowledge and wisdom in various fields, including medicine, philosophy, astronomy, and mathematics. However, he is mostly remembered for his significant contributions to the medical sciences. His most well-known book, The Canon of Medicine, presented a broad range of medical topics in a detailed way. In the book, Ibn Sina gathered a great deal of information on anatomy, physiology, pathology, and pharmacology. He described many diseases and their treatments and emphasised the importance of clinical experience in medicine. It stayed as a standard reference book across Europe and the Islamic world for centuries.""",
            questionText = "39. It is clearly pointed out in the passage that ----.",
            optionA = "mediaeval scholars did not have much knowledge of human anatomy",
            optionB = "Europeans contributed a lot to the Islamic world in the field of medicine",
            optionC = "Ibn Sina is recognised largely because of his works in medicine",
            optionD = "only a few people know about Ibn Sina’s studies in mathematics",
            optionE = "medical scientists ignored the significance of practical experience",
            correctOption = "C",
            explanation = "Metinde açıkça: 'However, he is mostly remembered for his significant contributions to the medical sciences' denmiştir (İbn-i Sina çoğunlukla tıptaki çalışmalarından dolayı tanınır).",
            illustrationEmoji = "👨‍⚕️"
        ),
        Grade8TestQuestion(
            id = "th3_t10_q40",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """38. - 40. soruları aşağıdaki parçaya göre cevaplayınız.

Ibn Sina was a prominent scholar from the Islamic Golden Age. He was born in 980 AD in present-day Uzbekistan. He was very famous for his knowledge and wisdom in various fields, including medicine, philosophy, astronomy, and mathematics. However, he is mostly remembered for his significant contributions to the medical sciences. His most well-known book, The Canon of Medicine, presented a broad range of medical topics in a detailed way. In the book, Ibn Sina gathered a great deal of information on anatomy, physiology, pathology, and pharmacology. He described many diseases and their treatments and emphasised the importance of clinical experience in medicine. It stayed as a standard reference book across Europe and the Islamic world for centuries.""",
            questionText = "40. The author’s primary purpose is to ----.",
            optionA = "entertain us with historical anecdotes about Ibn Sina",
            optionB = "introduce the most influential scholars of the Islamic Golden Age",
            optionC = "teach the basic principles of the medical sciences",
            optionD = "show us the impact of Ibn Sina’s works on modern science",
            optionE = "inform us about Ibn Sina’s great contributions to medicine",
            correctOption = "E",
            explanation = "Yazarın temel amacı İbn Sina'nın tıp bilimine yaptığı büyük katkılar ve 'The Canon of Medicine' eseri hakkında bilgi vermektir (inform us about Ibn Sina’s great contributions to medicine).",
            illustrationEmoji = "📚"
        )
    )

    // ==========================================
    // TEST 11 (Questions 41 - 50)
    // Dialogue Completion & Restatement
    // Q41-48: Dialogue Completion
    // Q49-50: Sentence Restatement
    // ==========================================
    val test11Questions = listOf(
        Grade8TestQuestion(
            id = "th3_t11_q41",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """41. Sue:
– I noticed that you’ve been anxious recently. How are you coping with exam pressure?
Steve:
– ----
Sue:
– Don’t be too hard on yourself. Remember, it’s okay to pause studying for a while to recharge.
Steve:
– You’re right. I’ll try to be kinder to myself. Thanks for the advice.""",
            optionA = "I’m glad to hear that you’ve passed your final exams.",
            optionB = "Indeed, my parents are putting too much pressure on me.",
            optionC = "In fact, I don’t find this exam week as stressful as the others.",
            optionD = "We’d better prepare a strict study schedule together.",
            optionE = "Honestly, I can’t. I’m too tired and feel guilty when I take a break.",
            correctOption = "E",
            explanation = "Sue'nun 'Kendine çok yüklenme, dinlenmek için ara vermekte sorun yok' tavsiyesine en uygun yanıt Steve'in 'Açıkçası baş edemiyorum, çok yorgunum ve ara verince suçlu hissediyorum' demesidir.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th3_t11_q42",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """42. Clara:
– I’ve been feeling so stressed lately, like I can’t keep up with everything.
Janet:
– Have you ever tried mindfulness? It can help you connect with your inner self and find peace.
Clara:
– ----
Janet:
– Just lie down in a comfortable position. Do not judge your flowing feelings and ideas.""",
            optionA = "I know it very well, but it’s very expensive to practise.",
            optionB = "I haven’t heard about it yet. Is it something new?",
            optionC = "I’ve heard about it, but I don’t know how to do that.",
            optionD = "I’ve experienced mindfulness. It’s really relaxing.",
            optionE = "Have you ever tried it? Does it work on stress?",
            correctOption = "C",
            explanation = "Janet'in nasıl yapılacağını açıklaması ('Sadece rahat bir pozisyonda uzan, akıp giden duygu ve düşüncelerini yargılama') öncesinde Clara'nın 'Duymuştum ama nasıl yapılacağını bilmiyorum' (C seçeneği) demiş olması gerekir.",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "th3_t11_q43",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """43. Alyssa:
– I’m feeling really low on energy these days. What do you think I should do?
Susan:
– ----
Alyssa:
– OK, but you know I’m working full-time and have a busy schedule.
Susan:
– Even small changes, like taking the stairs instead of the lift, can help.""",
            optionA = "Maybe you haven’t been drinking enough water lately.",
            optionB = "You can start by getting more physical activity into your daily routine.",
            optionC = "How about eating more nutrient-dense foods, like vegetables?",
            optionD = "I guess you should make sure you’re getting enough sleep.",
            optionE = "Don't you believe it’s time to talk to a dietician?",
            correctOption = "B",
            explanation = "Susan'ın bir sonraki konuşmasında merdiven çıkmak gibi fiziksel aktivite örneği vermesi, boşlukta günlük rutine fiziksel aktivite eklemeyi önermiş olduğunu gösterir (B seçeneği).",
            illustrationEmoji = "⚡"
        ),
        Grade8TestQuestion(
            id = "th3_t11_q44",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """44. David:
– Have you heard about the recent increase in measles cases globally?
Esra:
– Yes, I have. It’s because not enough people are vaccinated against it.
David:
– Why is that?
Esra:
– ----""",
            optionA = "There are many reasons, like misinformation about vaccine safety.",
            optionB = "I believe health authorities should spread more awareness about this.",
            optionC = "Because measles can cause serious problems in young children.",
            optionD = "As far as I know, only around 20% of adults are affected by needle phobia.",
            optionE = "To show the effectiveness of vaccines for certain infectious diseases.",
            correctOption = "A",
            explanation = "David 'Neden yeterince aşı olmuyorlar?' diye sorduğunda Esra nedenleri açıklayarak aşı güvenliğiyle ilgili yanlış bilgilendirme gibi sebepler olduğunu söyler (A seçeneği).",
            illustrationEmoji = "💉"
        ),
        Grade8TestQuestion(
            id = "th3_t11_q45",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """45. Olivia:
– Do you think anti-ageing treatments actually work?
Joanne:
– I think they can’t completely stop ageing, as it’s an inevitable fact of life.
Olivia:
– Yeah! I guess we should accept the natural changes as we get older.
Joanne:
– ----""",
            optionA = "I believe anti-ageing treatments are the best solution.",
            optionB = "No way. There are other methods to look younger.",
            optionC = "I think we can avoid elderliness via such treatments.",
            optionD = "Sure. Looking ten years younger makes us happy.",
            optionE = "Totally. We should focus on living our best lives at all ages.",
            correctOption = "E",
            explanation = "Olivia'nın 'yaşlandıkça doğal değişiklikleri kabullenmeliyiz' düşüncesine Joanne 'Kesinlikle! Her yaşta hayatımızı en iyi şekilde yaşamaya odaklanmalıyız' (E seçeneği) diyerek katılır.",
            illustrationEmoji = "✨"
        ),
        Grade8TestQuestion(
            id = "th3_t11_q46",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """46. Ralph:
– Hey, Özlem. Do you use supplements?
Özlem:
– Well, yeah. I take vitamin D because I work indoors a lot, and it helps with my energy levels.
Ralph:
– Interesting. Maybe I could use it for myself too.
Özlem:
– ----""",
            optionA = "Well, they can help if you can’t get enough nutrients from your diet.",
            optionB = "Great! I’m calling the doctor for more supplements as soon as possible.",
            optionC = "Definitely! It’s best to do some research about the side effects.",
            optionD = "I don’t think you have tried any kind of supplement before.",
            optionE = "Consult a professional first, please. Everyone’s needs are different.",
            correctOption = "E",
            explanation = "Ralph'in 'Belki ben de kullanabilirim' sözüne Özlem sağlık açısından en doğru tavsiyeyi vererek 'Önce bir uzmana danış, herkesin ihtiyaçları farklıdır' der (E seçeneği).",
            illustrationEmoji = "💊"
        ),
        Grade8TestQuestion(
            id = "th3_t11_q47",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """47. Aria:
– Haven’t you established a self-care routine yet? It is crucial for our well-being.
Lily:
– I know, but I don’t have time for it with everything else going on.
Aria:
– ----
Lily:
– I guess you’re right. I’ll try to make more time for self-care.""",
            optionA = "Oh, I get it. You’re probably too busy to establish a self-care routine right now.",
            optionB = "No need for anything unusual! Even staying hydrated is a good start.",
            optionC = "Well, self-care is not that vital; you can take your time when you’re less busy.",
            optionD = "Maybe you should focus on work instead of wasting time on self-care.",
            optionE = "Don’t worry about not having a routine yet; it’s just a trend, not a requirement.",
            correctOption = "B",
            explanation = "Lily'nin fikrini değiştiren ve öz bakım için zaman ayırmaya ikna eden söz, Aria'nın 'Olağandışı bir şeye gerek yok, su içmek bile iyi bir başlangıçtır' demesidir (B seçeneği).",
            illustrationEmoji = "💧"
        ),
        Grade8TestQuestion(
            id = "th3_t11_q48",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.""",
            questionText = """48. Wanda:
– You’ve been narrowing your eyes a lot in class. Everything okay?
Patrick:
– Things have been a bit blurry lately.
Wanda:
– ----
Patrick:
– I’ve already seen one, and he said I might have cataracts. I may need an operation to make it better.""",
            optionA = "Maybe you should visit an eye doctor. It could be something easy to fix.",
            optionB = "You probably just need to get some more sleep and drink more water.",
            optionC = "It’s just the classroom lighting; they can be harsh on the eyes sometimes.",
            optionD = "Perhaps you’re getting used to new glasses, and this can take a little time.",
            optionE = "It’s probably nothing serious, maybe just fatigue or a common allergy.",
            correctOption = "A",
            explanation = "Patrick 'Zaten birine gittim (I've already seen one)' dediğine göre Wanda daha önce bir göz doktoruna gitmesini önermiştir ('Maybe you should visit an eye doctor').",
            illustrationEmoji = "👓"
        ),
        Grade8TestQuestion(
            id = "th3_t11_q49",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = "49. Acupuncture aims at relieving pain as well as improving overall wellness.",
            optionA = "You can either relieve pain or improve your general health with acupuncture.",
            optionB = "Acupuncture is the only way to improve general health and alleviate pain.",
            optionC = "Neither acupuncture nor relief treatments will benefit your general well-being.",
            optionD = "Alleviating pain and improving health are the general aims of acupuncture.",
            optionE = "Both pain relief and improved general health are the goals of acupuncture.",
            correctOption = "E",
            explanation = "'as well as' yapısı hem... hem de... anlamına gelir. 'Both pain relief and improved general health are the goals of acupuncture' (E seçeneği) en yakın anlamı verir.",
            illustrationEmoji = "🎯"
        ),
        Grade8TestQuestion(
            id = "th3_t11_q50",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = "50. Doctors’ motivation increases when they see a patient recover.",
            optionA = "Whenever a patient heals, doctors start to feel energetic.",
            optionB = "When a patient gets better, doctors become more enthusiastic.",
            optionC = "The more patients heal, the more doctors feel happy.",
            optionD = "If the patient had recovered, a doctor would have become motivated.",
            optionE = "After a patient feels better, a doctor’s prestige increases.",
            correctOption = "B",
            explanation = "'When a patient recovers' -> 'When a patient gets better'; 'motivation increases' -> 'become more enthusiastic' (daha hevesli/motive olurlar) birebir eşleşir (B seçeneği).",
            illustrationEmoji = "🩺"
        )
    )

    // ==========================================
    // TEST 12 (Questions 51 - 60)
    // Sentence Restatement & Situational Responses
    // Q51-56: Sentence Restatement
    // Q57-60: Situational Responses
    // ==========================================
    val test12Questions = listOf(
        Grade8TestQuestion(
            id = "th3_t12_q51",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = "51. Avoid screens before bedtime since they can impact your sleep pattern.",
            optionA = "Limiting screen time after ruining your sleep cycle will not make a difference.",
            optionB = "Powering down electronic devices before bed is essential for a deep sleep.",
            optionC = "As screen devices may affect your sleep cycle, stay away from them before bed.",
            optionD = "You do not need to reduce your screen time if you can fall asleep easily.",
            optionE = "Using the phone right before bedtime affects your natural sleep rhythm.",
            correctOption = "C",
            explanation = "'since' = 'as' (-dığı için); 'avoid screens' = 'stay away from screen devices'; 'impact your sleep pattern' = 'affect your sleep cycle' (C seçeneği).",
            illustrationEmoji = "📵"
        ),
        Grade8TestQuestion(
            id = "th3_t12_q52",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = "52. Anyone should have a basic first-aid kit at home for emergency situations.",
            optionA = "A first-aid kit is necessary in the event of an emergency, but no one keeps it at home.",
            optionB = "Anyone who wants to avoid the results of an emergency must have a first-aid kit.",
            optionC = "Unexpected situations can happen at any time, so you had better have a first-aid kit at home.",
            optionD = "It is advisable for everyone to have a basic first-aid kit at home for unexpected events.",
            optionE = "Everyone ought to keep a first-aid kit at home in case of an emergency.",
            correctOption = "E",
            explanation = "'Anyone should have' = 'Everyone ought to keep'; 'for emergency situations' = 'in case of an emergency' (E seçeneği).",
            illustrationEmoji = "🩹"
        ),
        Grade8TestQuestion(
            id = "th3_t12_q53",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = "53. Food supplements are not a magic solution, but they can contribute to health.",
            optionA = "Food supplements can improve health, although they are not a miracle cure.",
            optionB = "Dietary supplements cannot fix all conditions, as they are not miraculous.",
            optionC = "Nutritional supplements are beneficial for health, as they are magical.",
            optionD = "Although a food supplement is good for health, it is not the cure itself.",
            optionE = "As supplements solve problems magically, they can ensure well-being.",
            correctOption = "A",
            explanation = "'not a magic solution' = 'not a miracle cure'; 'can contribute to health' = 'can improve health', 'but' = 'although' (A seçeneği).",
            illustrationEmoji = "💊"
        ),
        Grade8TestQuestion(
            id = "th3_t12_q54",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = "54. With growing awareness, consumers are seeking cosmetics with natural ingredients.",
            optionA = "As a result of increasing awareness, consumers try to prefer organic cosmetics.",
            optionB = "Despite awareness, consumers avoid cosmetics with natural ingredients.",
            optionC = "Though consumers are increasingly aware of chemicals, they still use cosmetics.",
            optionD = "In addition to the natural ingredients, consumers prefer organic cosmetics.",
            optionE = "Because consumers are aware of the ingredients, they prefer natural products.",
            correctOption = "A",
            explanation = "'With growing awareness' = 'As a result of increasing awareness'; 'seeking cosmetics with natural ingredients' = 'try to prefer organic cosmetics' (A seçeneği).",
            illustrationEmoji = "🧴"
        ),
        Grade8TestQuestion(
            id = "th3_t12_q55",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = "55. Besides causing physical symptoms, anxiety may affect the ability to concentrate.",
            optionA = "Rather than leading to physical signs, anxiety can affect the ability to focus.",
            optionB = "Anxiety affects concentration more than it generates physical symptoms.",
            optionC = "Besides affecting the power of concentration, anxiety causes bodily signs.",
            optionD = "Anxiety can impact the capability to focus in addition to producing bodily signs.",
            optionE = "Anxiety has almost no effect on concentration, but it causes bodily symptoms.",
            correctOption = "D",
            explanation = "'Besides causing physical symptoms' = 'in addition to producing bodily signs'; 'may affect the ability to concentrate' = 'can impact the capability to focus' (D seçeneği).",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "th3_t12_q56",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = "56. Deep breathing techniques can help people manage their emotions and reduce anxiety.",
            optionA = "To manage emotions and lessen worry, people practise techniques for deep breathing.",
            optionB = "People need to breathe deeply to take their feelings and anxiety under control.",
            optionC = "It is easy to control emotions and anxiety with the help of deep breathing techniques.",
            optionD = "When people take deep breaths, they are able to control their emotions and worry less.",
            optionE = "Individuals can control their feelings and ease their anxiety with deep breathing exercises.",
            correctOption = "E",
            explanation = "'Deep breathing techniques can help people' = 'Individuals can... with deep breathing exercises'; 'manage their emotions' = 'control their feelings'; 'reduce anxiety' = 'ease their anxiety' (E seçeneği).",
            illustrationEmoji = "🫁"
        ),

        // Q57-60 Situational Responses
        Grade8TestQuestion(
            id = "th3_t12_q57",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = """57. You have a close friend who has been experiencing difficult times lately. He lost his job and had to change his house. You think that he cannot handle the difficulties and needs professional help to tackle them. So you say: ----""",
            optionA = "If I were you, I wouldn’t cope with these difficulties either.",
            optionB = "I can recommend a psychiatrist to you, but his fees are quite high.",
            optionC = "There are many books on how to cope with the hardships of modern life.",
            optionD = "Seeing a psychiatrist regularly helps us keep control of our lives.",
            optionE = "I believe that expert assistance will help you overcome these days.",
            correctOption = "E",
            explanation = "Zor günler geçiren ve profesyonel yardıma ihtiyacı olduğunu düşündüğünüz arkadaşınıza uzman desteğinin bu günleri atlatmasına yardımcı olacağına inandığınızı söylersiniz (E seçeneği).",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "th3_t12_q58",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = """58. You are a student and are preparing for the university entrance exam. You feel stressed and anxious about the upcoming test. You have been having trouble sleeping lately and want to learn about relaxation techniques from a counsellor. So you say: ----""",
            optionA = "It’s understandable to feel anxious before such an important exam.",
            optionB = "Could you suggest some practices to calm my mind and sleep better?",
            optionC = "Do you have any tips for studying techniques that could help me?",
            optionD = "I keep thinking about the exam and worrying if I’ve studied enough.",
            optionE = "Could you please guide me in organising the best study plan?",
            correctOption = "B",
            explanation = "Danışmandan zihninizi sakinleştirecek ve daha iyi uyumanızı sağlayacak rahatlama teknikleri önermesini istersiniz ('Could you suggest some practices to calm my mind and sleep better?').",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "th3_t12_q59",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = """59. As a parent who knows that a healthy mind is in a healthy body, you want your teenage son to be physically active and engage in regular exercise to help him stay healthy and energised. However, he is reluctant to participate in any sports. To motivate him, you say: ----""",
            optionA = "Exercise is a great start, but don’t forget to fuel your body with healthy food and drinks.",
            optionB = "What can I do to help you add more physical activity to your routine?",
            optionC = "I’m really tired of trying to convince you to attempt new physical activities.",
            optionD = "Believe it or not, I wasn’t a huge sports fan when I was your age either.",
            optionE = "I know sports may not be your thing, but they can boost your mood and energy levels.",
            correctOption = "E",
            explanation = "Spor yapmaya isteksiz oğlunuzu motive etmek için 'Sporun sana göre olmayabileceğini biliyorum ama ruh halini ve enerji seviyeni yükseltebilir' dersiniz (E seçeneği).",
            illustrationEmoji = "⚽"
        ),
        Grade8TestQuestion(
            id = "th3_t12_q60",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = """60. You are on a school trip to a national park with your classmates and teachers. While you all hike along a trail, one of your friends accidentally steps on a slippery rock and injures his ankle. He is frightened and also in pain. You want to calm him down, so you say: ----""",
            optionA = "Oh my goodness, this looks really bad! I’m not sure what to do.",
            optionB = "You could’ve been more careful. This is going to ruin our whole trip.",
            optionC = "Don’t worry; I’m here for you. I’ll get you help and make sure you’re okay.",
            optionD = "Ouch, it hurts so much! Why are you staring at me? Call an ambulance!",
            optionE = "Oh, I’m so sorry. I should’ve warned you about the path before the trip.",
            correctOption = "C",
            explanation = "Korkan ve acı çeken arkadaşınızı sakinleştirmek için 'Endişelenme, senin yanındayım. Yardım getireceğim ve iyi olmanı sağlayacağım' dersiniz (C seçeneği).",
            illustrationEmoji = "🩹"
        )
    )
}
