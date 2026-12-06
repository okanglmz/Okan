package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * Theme 1 Extra Tests Part 2 contains Tests 8 to 11 (10 questions each, 40 questions total):
 * Test 8: Restatement & Situation (Q51-60)
 * Test 9: Situation & Paragraph Completion (Q61-70)
 * Test 10: Paragraph Completion & Translation (Q71-80)
 * Test 11: Irrelevant Sentence & Preposition (Q81-90)
 */
object Theme1ExtraTestsPart2 {

    private const val RESTATEMENT_PROMPT = """49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz."""

    private const val SITUATION_PROMPT = """57. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz."""

    private const val PARAGRAPH_COMPLETION_PROMPT = """65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz."""

    private const val ENG_TR_TRANSLATION_PROMPT = """73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz."""

    private const val TR_ENG_TRANSLATION_PROMPT = """77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz."""

    private const val IRRELEVANT_SENTENCE_PROMPT = """81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz."""

    private const val PREPOSITION_PROMPT = """89. - 90. sorularda, cümlede boş bırakılan yerlere uygun düşen sözcük veya ifadeyi bulunuz."""

    // Test 8 (10 Questions)
    val test8Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "th1_t8_q51",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = RESTATEMENT_PROMPT,
            questionText = "51. Zumba’s lively music and dance moves make it a funny way to burn calories.",
            optionA = "Zumba is a lively way of losing weight, as it has fast dance moves and music.",
            optionB = "To burn calories, one needs to try Zumba with lively music and dance.",
            optionC = "Zumba has fast dance movements so that you can lose weight funnily.",
            optionD = "Zumba is an enjoyable way to lose weight with its upbeat music and dance.",
            optionE = "If you want to burn calories happily, try the best way to dance with Zumba.",
            correctOption = "D",
            explanation = "51. D -> Zumba'nın hareketli müziği ve dans figürleri kalori yakmanın eğlenceli bir yoludur cümlesini en yakın D seçeneği (enjoyable way to lose weight with upbeat music) ifade eder.",
            illustrationEmoji = "💃"
        ),
        Grade8TestQuestion(
            id = "th1_t8_q52",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = RESTATEMENT_PROMPT,
            questionText = "52. Besides providing entertainment, reading also improves your knowledge and vocabulary.",
            optionA = "You can improve your vocabulary skills and understanding when you read entertaining books.",
            optionB = "Some people read for pleasure, but others read to increase their knowledge and vocabulary.",
            optionC = "Reading not only entertains you but makes your understanding and vocabulary better as well.",
            optionD = "Developing your vocabulary skills and understanding requires reading entertaining books.",
            optionE = "Reading is just for fun; it does not do anything for your knowledge or vocabulary.",
            correctOption = "C",
            explanation = "52. C -> 'Okumak eğlence sağlamanın yanı sıra bilgi ve kelime dağarcığınızı da geliştirir' ifadesine en yakın yapı 'not only ... but ... as well' kalıbının kullanıldığı C seçeneğidir.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th1_t8_q53",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = RESTATEMENT_PROMPT,
            questionText = "53. Wildlife watching is educational and enjoyable, but it also requires patience and respect for nature.",
            optionA = "Observing wildlife takes patience, but if you appreciate nature, it can be fun and rewarding.",
            optionB = "Watching animals is a very enjoyable and peaceful hobby for people who love the outdoors.",
            optionC = "When you spend a lot of time in nature, you learn to respect wildlife and have fun with it.",
            optionD = "For animal watching to teach you something, remember to be patient and kind to their natural home.",
            optionE = "It is both fun and informative to watch wildlife, yet it calls for a patient and respectful manner towards nature.",
            correctOption = "E",
            explanation = "53. E -> 'Yaban hayatını gözlemlemek hem eğlenceli hem öğreticidir, ancak sabır ve doğaya saygı gerektirir' cümlesi E seçeneği ile eş anlamlıdır.",
            illustrationEmoji = "🦅"
        ),
        Grade8TestQuestion(
            id = "th1_t8_q54",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = RESTATEMENT_PROMPT,
            questionText = "54. Basketball is commonly regarded as the second most popular team sport worldwide, following football.",
            optionA = "Many people think basketball is the number two team sport in the world, after football.",
            optionB = "When it comes to team sports, the popularity of basketball is almost the same as that of football.",
            optionC = "Basketball is the most popular team sport in the world, and football comes in second.",
            optionD = "The world’s second least common team sport is basketball, just behind football.",
            optionE = "There are about twice as many basketball supporters globally as there are football fans.",
            correctOption = "A",
            explanation = "54. A -> 'Basketbol, futboldan sonra dünya çapında en popüler ikinci takım sporu olarak kabul edilir' cümlesi A seçeneği ile tam olarak örtüşmektedir.",
            illustrationEmoji = "🏀"
        ),
        Grade8TestQuestion(
            id = "th1_t8_q55",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = RESTATEMENT_PROMPT,
            questionText = "55. Watching films provides an escape from everyday life, for it opens doors to new worlds and perspectives.",
            optionA = "People can escape from their daily duties and live in new worlds by watching films.",
            optionB = "If people want to open doors to new viewpoints, they should watch films and escape from real life.",
            optionC = "Along with providing a break from everyday life, watching films opens doors to new perspectives too.",
            optionD = "If people want to have new perspectives, they must watch films and open doors to new worlds.",
            optionE = "Watching films offers a break from regular life and introduces you to different possibilities and viewpoints.",
            correctOption = "E",
            explanation = "55. E -> 'Film izlemek günlük hayattan bir kaçış sağlar, çünkü yeni dünyalara ve bakış açılarına kapı açar' cümlesini en yakın E seçeneği karşılar.",
            illustrationEmoji = "🍿"
        ),
        Grade8TestQuestion(
            id = "th1_t8_q56",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = RESTATEMENT_PROMPT,
            questionText = "56. With technology, photography has become accessible to everyone as a tool of self-expression and creativity.",
            optionA = "Photography has become more accessible, despite the other tools of self-expression and creativity.",
            optionB = "Photography has become a more prevalent way of self-expression and creativity due to technological developments.",
            optionC = "Although everyone can take photos, not many can access the level of artistic creativity.",
            optionD = "Thanks to technology, many people can express themselves freely and create art pieces.",
            optionE = "Because of technology, most people have creativity, and they can use photography for self-expression.",
            correctOption = "B",
            explanation = "56. B -> 'Teknolojiyle birlikte fotoğrafçılık kendini ifade etme ve yaratıcılık aracı olarak herkes için erişilebilir hale geldi' ifadesi B seçeneğiyle örtüşür.",
            illustrationEmoji = "📷"
        ),
        Grade8TestQuestion(
            id = "th1_t8_q57",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SITUATION_PROMPT,
            questionText = "57. You are working at a ski resort as a receptionist. A ski instructor calls and says he is organising a trip for a group of beginner and advanced skiers. He is looking for a resort that offers slopes suitable for both groups. Your resort has a wide range of slopes. So you say: ----",
            optionA = "We offer facilities for all levels of skiers.",
            optionB = "I can recommend a luxurious hotel nearby.",
            optionC = "We’re planning to stay during the ski festival.",
            optionD = "We also offer trial lessons for beginners.",
            optionE = "I used to go skiing whenever I had free time.",
            correctOption = "A",
            explanation = "57. A -> Hem başlangıç hem de ileri düzey kayakçılar için pist arayan eğitmene verilecek en uygun yanıt 'Tüm seviyelerdeki kayakçılar için tesisler sunuyoruz'dur.",
            illustrationEmoji = "🎿"
        ),
        Grade8TestQuestion(
            id = "th1_t8_q58",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SITUATION_PROMPT,
            questionText = "58. You are an actor at a theatre. One of your friends is a big fan of yours, and he could not watch the whole play tonight. However, he did catch a short part of your performance towards the end of the play. You are glad to hear it and say: ----",
            optionA = "You should have noticed the change in the timetable.",
            optionB = "I’m sorry. The traffic prevented me from arriving on time.",
            optionC = "I’m very pleased to hear this. You’re always welcome.",
            optionD = "It was just a brief moment, but I enjoyed the play anyway.",
            optionE = "Congratulations on your great success in theatre!",
            correctOption = "C",
            explanation = "58. C -> Arkadaşının oyunun bir kısmını izleyebilmesinden memnun olan oyuncunun 'Bunu duyduğuma çok sevindim, her zaman beklerim' demesi uygundur.",
            illustrationEmoji = "🎭"
        ),
        Grade8TestQuestion(
            id = "th1_t8_q59",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SITUATION_PROMPT,
            questionText = "59. You have a pair of tickets for an important football match between two rival teams, and you decide to invite your football enthusiast friend. You call and invite him to the event. He says he is starting to feel sick. You want to give him a piece of advice and say: ----",
            optionA = "You must drink at least ten glasses of water a day.",
            optionB = "You had better have some rest and then see a doctor.",
            optionC = "You don’t need to pay anything for the tickets.",
            optionD = "You shouldn’t have played football in bad weather conditions.",
            optionE = "You ought to keep off unhealthy habits.",
            correctOption = "B",
            explanation = "59. B -> Hasta hissetmeye başlayan arkadaşa tavsiye olarak 'Biraz dinlensen ve sonra doktora görünsen iyi olur' denir.",
            illustrationEmoji = "⚽"
        ),
        Grade8TestQuestion(
            id = "th1_t8_q60",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SITUATION_PROMPT,
            questionText = "60. You are organising a surprise birthday party for your daughter. You want to ensure it is both affordable and memorable. You have found a cafe that offers a budget-friendly deal on decorations, food, and entertainment of good quality. You call the cafe owner and say: ----",
            optionA = "We don’t want to interact with other people that are not invited.",
            optionB = "I’m looking for a cheaper alternative, then.",
            optionC = "We’re the best place that you can find in this neighbourhood.",
            optionD = "I’ll make sure that nothing will set back your party, sir.",
            optionE = "I’d like to get information about your economical birthday party packages.",
            correctOption = "E",
            explanation = "60. E -> Bütçe dostu paket sunan kafe sahibine 'Ekonomik doğum günü partisi paketleriniz hakkında bilgi almak istiyorum' denir.",
            illustrationEmoji = "🎂"
        )
    )

    // Test 9 (10 Questions)
    val test9Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "th1_t9_q61",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SITUATION_PROMPT,
            questionText = "61. You finally saved enough to buy a VR gaming headset. You go to the electronics store and are excited to pick one up, but you are unsure of the different features and models available. You decide to seek guidance and ask a salesperson: ----",
            optionA = "What’s the most expensive VR headset that is in stock?",
            optionB = "Do you offer extended guarantees for all your products?",
            optionC = "Is there a minimum age requirement for purchasing a VR headset?",
            optionD = "Can you tell me the pros and cons of each headset that you have?",
            optionE = "Do you have any VR headsets with larger displays available?",
            correctOption = "D",
            explanation = "61. D -> Modeller ve özellikler hakkında rehberlik arayan kişinin satıcıya 'Elinizdeki her bir başlığın artı ve eksilerini bana söyleyebilir misiniz?' diye sorması uygundur.",
            illustrationEmoji = "🥽"
        ),
        Grade8TestQuestion(
            id = "th1_t9_q62",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SITUATION_PROMPT,
            questionText = "62. You and your friend have decided to try bungee jumping for the first time. As you stand on the platform overlooking the deep canyon below, you can feel the adrenaline and say with happiness: ----",
            optionA = "I’m delighted to accompany you on this challenging climbing adventure.",
            optionB = "Wow, this is really happening! I can’t believe we’re about to do this.",
            optionC = "I know it’s crazy, but please forgive me. I felt scared and cancelled jumping.",
            optionD = "I’m thrilled to see this beautiful scene, but I prefer watching it.",
            optionE = "It would be an unforgettable experience if I didn’t change my mind.",
            correctOption = "B",
            explanation = "62. B -> Adrenalin hissederek mutlulukla 'Vay canına, bu gerçekten oluyor! Bunu yapmak üzere olduğumuza inanamıyorum' ifadesi durumu en iyi yansıtır.",
            illustrationEmoji = "🪢"
        ),
        Grade8TestQuestion(
            id = "th1_t9_q63",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SITUATION_PROMPT,
            questionText = "63. You are happy because you have finally found a wildlife photography workshop. However, you learn that the workshop needs specific camera equipment. You want to make sure that your camera meets the requirements. So you ask the workshop organiser: ----",
            optionA = "Does the workshop cover specific techniques for using the camera?",
            optionB = "Why are we required to have a specific model of camera?",
            optionC = "Can participants share the camera equipment during the workshop?",
            optionD = "What is the camera brand or model that participants should have?",
            optionE = "Is there an age limit to participate in photography classes?",
            correctOption = "D",
            explanation = "63. D -> Kendi kamerasının gereksinimleri karşılayıp karşılamadığını öğrenmek isteyen kişinin 'Katılımcıların sahip olması gereken kamera markası veya modeli nedir?' diye sorması gerekir.",
            illustrationEmoji = "📸"
        ),
        Grade8TestQuestion(
            id = "th1_t9_q64",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = SITUATION_PROMPT,
            questionText = "64. You are looking for a do-it-yourself (DIY) kit as a surprise gift for your mother’s birthday. She does not have much experience with DIY projects, so you want something easy for her to handle. You ask the seller: ----",
            optionA = "How long does it take to complete a DIY project on average?",
            optionB = "This is a surprise gift, and I’d love to add a note. Could you add a card to the package?",
            optionC = "What is the usual return policy for a kit if a customer finds it too difficult?",
            optionD = "Could you recommend a kit that is beginner-friendly and has clear instructions?",
            optionE = "Do these DIY kits have an age recommendation, or can anyone use them?",
            correctOption = "D",
            explanation = "64. D -> Deneyimi olmayan anne için kolay bir kit arayan kişinin satıcıya 'Başlangıç seviyesine uygun ve net talimatları olan bir kit önerebilir misiniz?' diye sorması gerekir.",
            illustrationEmoji = "🎁"
        ),
        Grade8TestQuestion(
            id = "th1_t9_q65",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = "65. Water sports are activities that are done in, under, or on the water, like surfing, kayaking, swimming, canoeing, and scuba diving. They can be exciting, relaxing, or competitive, and are practised in teams or individually. Besides, they require special equipment. ---- Possessing the suitable ones makes these watery experiences more enjoyable and safe.",
            optionA = "Each sport has its own rules and disciplines.",
            optionB = "Wetsuits, surfboards, and goggles are some of them.",
            optionC = "Renting a sailboat is a fantastic way to enjoy the open waters.",
            optionD = "A licence is not necessary to use a canoe or surfboard.",
            optionE = "Learning these basic techniques is easy for beginners.",
            correctOption = "B",
            explanation = "65. B -> Boşluktan önceki 'özel ekipman gerektirir' ifadesi ile boşluktan sonraki 'uygun olanlara sahip olmak' arasındaki bağlantıyı dalış giysisi, sörf tahtası ve gözlük gibi ekipman örneklerini veren B seçeneği kurar.",
            illustrationEmoji = "🏄"
        ),
        Grade8TestQuestion(
            id = "th1_t9_q66",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = "66. Knitting is a delightful hobby for many people. With just a pair of needles and some yarn, enthusiasts can create beautiful and functional pieces, from scarves to sweaters. ---- Besides, the process increases a sense of mindfulness and focus that provides a break from everyday life. With each project, knitters feel accomplished and proud, and this makes knitting not just a hobby but a cherished pastime.",
            optionA = "It offers a therapeutic escape, as it allows practitioners to relax with rhythm.",
            optionB = "However, it can be time-consuming, especially for larger projects.",
            optionC = "Purchasing high-quality yarn and knitting supplies can be expensive.",
            optionD = "Like knitting, embroidery offers a relaxing and meditative experience too.",
            optionE = "It is one of the most expensive options since it requires a lot of materials.",
            correctOption = "A",
            explanation = "66. A -> Örgü örmenin rahatlatıcı ve zihinsel faydalarından bahsedildiği için terapötik bir kaçış sunduğunu belirten A seçeneği uygundur.",
            illustrationEmoji = "🧶"
        ),
        Grade8TestQuestion(
            id = "th1_t9_q67",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = "67. Online gaming has changed the way people play and interact. With technological developments, players can now connect with others from around the world. ---- Whether teaming up with friends for cooperative missions or competing against strangers, the community provides a dynamic platform for social interaction, competition, and entertainment.",
            optionA = "Players try to be the last ones standing on the island.",
            optionB = "The game is one of the most iconic games of its generation.",
            optionC = "It has gained widespread popularity for its simple yet engaging gameplay.",
            optionD = "Too much screen time can cause physical health problems, like eye strain.",
            optionE = "It offers a variety of experiences for players of all interests and skill levels.",
            correctOption = "E",
            explanation = "67. E -> Çevrimiçi oyunların her ilgi ve beceri düzeyindeki oyuncuya çeşitli deneyimler sunduğunu belirten E seçeneği akışı tamamlar.",
            illustrationEmoji = "🎮"
        ),
        Grade8TestQuestion(
            id = "th1_t9_q68",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = "68. Streaming services provide numerous shows, films, and other original programmes over the Internet. They have cartoons with funny characters, films with superheroes, or shows about animals and nature. ---- It is very easy; you just click and play. In addition, some streaming services make special shows that you cannot watch anywhere else. With so many choices, you can always find something fun to watch.",
            optionA = "Most streaming platforms require a monthly fee from their users.",
            optionB = "A live stream allows you to watch events that happen in real time.",
            optionC = "Sometimes, it is very difficult to choose the right platform.",
            optionD = "You can watch them on your computer, tablet, or even your TV.",
            optionE = "Watching videos or listening to music online is called ‘streaming’.",
            correctOption = "D",
            explanation = "68. D -> Bilgisayar, tablet veya TV'den izlenebileceğini ve bunun sadece tıkla-oynat kadar kolay olduğunu açıklayan D seçeneği parçanın akışını mükemmel sağlar.",
            illustrationEmoji = "📺"
        ),
        Grade8TestQuestion(
            id = "th1_t9_q69",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = "69. ---- In India, for instance, weddings are very big events and usually last for several days. Families often perform traditional rituals to bless the couple. When people get married in Japan, they often combine old Shinto traditions with new ones. In Mexico, weddings often include loud music, dancing, and lots of food. In some African countries, traditional tribal ceremonies may be a part of weddings.",
            optionA = "Despite these cultural differences, weddings around the world share a common theme.",
            optionB = "Different countries have different wedding ceremonies that represent their cultures.",
            optionC = "During the marriage ceremony, the bride and groom will need witnesses for testimony.",
            optionD = "In wedding ceremonies, two people announce their love to each other.",
            optionE = "Wedding ceremonies bring families and friends together to celebrate the new couple.",
            correctOption = "B",
            explanation = "69. B -> Hindistan, Japonya, Meksika ve Afrika ülkelerindeki farklı düğün gelenekleri örneklendiği için giriş cümlesi 'Farklı ülkelerin kültürlerini yansıtan farklı düğün törenleri vardır' olmalıdır.",
            illustrationEmoji = "💍"
        ),
        Grade8TestQuestion(
            id = "th1_t9_q70",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = "70. Cycling is a popular outdoor activity that is done for different purposes. Whether it is going to work or participating in competitive races, cyclists engage in this activity for many reasons. Moreover, cycling requires the right gear and equipment to ensure safety. ---- Selecting the suitable accessories and taking good care of your bike are essential aspects of this wonderful experience.",
            optionA = "Understanding traffic laws and cycling etiquette is important for urban cyclists.",
            optionB = "Helmets, cycling shoes, and padded shorts are necessary items for any cyclist.",
            optionC = "Joining a cycling club provides opportunities for socialising and skill improvement.",
            optionD = "Cyclists must follow safety rules when they ride on public roads.",
            optionE = "Having a high-quality bicycle improves comfort and performance on extended rides.",
            correctOption = "B",
            explanation = "70. B -> Güvenlik için doğru donanım ve ekipman gerektiği cümlesinden sonra kask, bisiklet ayakkabısı gibi gereçleri sayan B seçeneği gelmelidir.",
            illustrationEmoji = "🚴"
        )
    )

    // Test 10 (10 Questions)
    val test10Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "th1_t10_q71",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = "71. Stargazing is the act of observing and enjoying the night sky. It is affordable, as it is possible to do it with the naked eye. ---- For example, they can download a stargazing app to learn more about sky objects. Plus, checking the weather for a clear sky and dressing suitably for the weather are important. Taking a camping chair to sit comfortably and getting binoculars to see the details better are other things to consider.",
            optionA = "Engaging in the activity also provides an escape from the stress of everyday life.",
            optionB = "For a perfect experience, stargazers can make some preparations before the event.",
            optionC = "The event is also incredibly relaxing because it connects participants with nature.",
            optionD = "Individuals should get as far away from city lights as possible to see the stars better.",
            optionE = "There are numerous objects to observe in the sky for fans of this activity.",
            correctOption = "B",
            explanation = "71. B -> 'Örneğin bir uygulama indirmek, hava durumunu kontrol etmek, kamp sandalyesi almak' gibi hazırlıklar sıralandığı için boşluğa hazırlık yapılmasını öneren B seçeneği gelmelidir.",
            illustrationEmoji = "✨"
        ),
        Grade8TestQuestion(
            id = "th1_t10_q72",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = PARAGRAPH_COMPLETION_PROMPT,
            questionText = "72. ---- Creating things on your own, from home decor to gadgets, is getting very popular. DIY is not just about saving money; it is about feeling accomplished and showing off your imagination. It lets people personalise their belongings and express their own style. If you want a creative and fulfilling way to spend your time, consider trying out some DIY projects and see what you can make.",
            optionA = "Every do-it-yourself (DIY) project requires careful planning and effort.",
            optionB = "Many people today are really into do-it-yourself (DIY) projects.",
            optionC = "Not all do-it-yourself (DIY) projects are equally affordable.",
            optionD = "People get better at do-it-yourself (DIY) projects with practice.",
            optionE = "Do-it-yourself (DIY) projects are great for spending more time with family.",
            correctOption = "B",
            explanation = "72. B -> Kendi başına bir şeyler üretmenin popülerleştiğini anlatan paragrafın girişine 'Günümüzde birçok insan DIY projelerine oldukça meraklıdır' cümlesi uygundur.",
            illustrationEmoji = "🛠️"
        ),
        Grade8TestQuestion(
            id = "th1_t10_q73",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = ENG_TR_TRANSLATION_PROMPT,
            questionText = "73. Photography allows people to capture special moments and memories.",
            optionA = "Fotoğrafçılık, insanların özel anları ve anıları yakalamasına olanak tanır.",
            optionB = "İnsanlar, özel anları ve anıları yakalamak için fotoğraflar çeker.",
            optionC = "Fotoğrafçılık, hem anıları hem de özel anları yakalamaya izin verir.",
            optionD = "Özel anları ve anıları yakalamak sadece fotoğrafçılık ile mümkündür.",
            optionE = "Fotoğrafçılık sayesinde insanlar özel anları ve anıları yakalayabilir.",
            correctOption = "A",
            explanation = "73. A -> 'Photography allows people to capture special moments and memories' cümlesinin birebir ve doğru çevirisi A seçeneğidir.",
            illustrationEmoji = "📷"
        ),
        Grade8TestQuestion(
            id = "th1_t10_q74",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = ENG_TR_TRANSLATION_PROMPT,
            questionText = "74. Solving puzzles can train your brain and improve mental skills.",
            optionA = "Beyni eğiten ve zihinsel becerileri geliştiren şey bulmacadır.",
            optionB = "Bulmaca çözerken zihinsel becerileriniz ile beyniniz de gelişir.",
            optionC = "Bulmaca çözmek, beyninizi eğitebilir ve zihinsel becerileri geliştirebilir.",
            optionD = "Zihinsel becerilerinizi geliştirmeniz için bulmaca çözmeniz gerekmektedir.",
            optionE = "Beyni geliştiren bulmacalar, zihinsel becerileri de arttırmaktadır.",
            correctOption = "C",
            explanation = "74. C -> 'Solving puzzles can train your brain and improve mental skills' ifadesinin tam karşılığı C seçeneğidir.",
            illustrationEmoji = "🧩"
        ),
        Grade8TestQuestion(
            id = "th1_t10_q75",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = ENG_TR_TRANSLATION_PROMPT,
            questionText = "75. A healthy gaming experience requires time management and careful content choice.",
            optionA = "Sağlıklı bir oyun deneyimi için zaman yönetimi ve dikkatli içerik seçimi önemlidir.",
            optionB = "Oyun deneyiminin sağlıklı olması için zaman yönetimi ve dikkatli içerik seçimi gerekir.",
            optionC = "Zaman yönetimi ve dikkatli içerik seçimi, sağlıklı bir oyun deneyimi sağlar.",
            optionD = "Sağlıklı bir oyun deneyimi, zaman yönetimi ve dikkatli içerik seçimi gerektirir.",
            optionE = "Hem zaman yönetimi hem dikkatli içerik seçimi, sağlıklı bir oyun deneyimi için gereklidir.",
            correctOption = "D",
            explanation = "75. D -> 'A healthy gaming experience requires time management and careful content choice' cümlesinin en doğru çevirisi D seçeneğidir.",
            illustrationEmoji = "🎮"
        ),
        Grade8TestQuestion(
            id = "th1_t10_q76",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = ENG_TR_TRANSLATION_PROMPT,
            questionText = "76. Running is both a race and a type of training for endurance in many sports.",
            optionA = "Çoğu spor için bir tür dayanıklılık antrenmanı olan koşu, ayrıca bir yarıştır.",
            optionB = "Koşu, hem bir yarış hem de birçok sporda bir tür dayanıklılık antrenmanıdır.",
            optionC = "Hem bir yarış hem de bir tür dayanıklılık antrenmanı olan spor, koşudur.",
            optionD = "Koşu, bir tür yarış olduğu kadar aynı zamanda bir dayanıklılık antrenmanıdır.",
            optionE = "Bir yarış türü olan koşu, birçok sporda da bir tür dayanıklılık antrenmanıdır.",
            correctOption = "B",
            explanation = "76. B -> 'both ... and ...' yapısını tam karşılayan ve özne-yüklem uyumu sağlanan seçenek B'dir.",
            illustrationEmoji = "🏃"
        ),
        Grade8TestQuestion(
            id = "th1_t10_q77",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = TR_ENG_TRANSLATION_PROMPT,
            questionText = "77. Step aerobik gibi spor aktivitelerine katılmak egzersizleri daha keyifli hâle getirir.",
            optionA = "Participating in step aerobics classes allows us to exercise more entertainingly.",
            optionB = "Activities, such as step aerobics, are more amusing than doing exercises.",
            optionC = "Engaging in sports activities like step aerobics makes exercises more enjoyable.",
            optionD = "Step aerobics, among all activities, is the most pleasing way to exercise.",
            optionE = "Step aerobics increases participation, as it is a very funny exercise.",
            correctOption = "C",
            explanation = "77. C -> 'Engaging in sports activities like step aerobics makes exercises more enjoyable' Türkçe cümlenin birebir karşılığıdır.",
            illustrationEmoji = "🤸"
        ),
        Grade8TestQuestion(
            id = "th1_t10_q78",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = TR_ENG_TRANSLATION_PROMPT,
            questionText = "78. Takım sporlarında başarılı olmak için takım çalışması ve işbirliği gereklidir.",
            optionA = "The success of team sports depends on teamwork and cooperation.",
            optionB = "Cooperation and teamwork are of great importance in team sports.",
            optionC = "Teamwork and cooperation are the main requirements for success in team sports.",
            optionD = "There is no success in team sports without teamwork and cooperation.",
            optionE = "Teamwork and cooperation are necessary to succeed in team sports.",
            correctOption = "E",
            explanation = "78. E -> 'Takım çalışması ve işbirliği gereklidir' = 'Teamwork and cooperation are necessary', 'takım sporlarında başarılı olmak için' = 'to succeed in team sports'.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "th1_t10_q79",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = TR_ENG_TRANSLATION_PROMPT,
            questionText = "79. İnsanlar, zihin-beden egzersizlerini rutinlerine eklerlerse günlük yaşamlarında dengede olurlar.",
            optionA = "Unless people feel balanced, they will not add mind-body exercises to their routines.",
            optionB = "If people add mind-body exercises to their routines, they will be balanced in their daily lives.",
            optionC = "People will have a balanced life when they practise mind-body exercises in their daily lives.",
            optionD = "Due to daily mind-body exercises, people will be balanced in their routine lives.",
            optionE = "People are balanced in their daily lives because they add mind-body exercises to their routines.",
            correctOption = "B",
            explanation = "79. B -> 'Eğer eklerlerse ... dengede olurlar' şart yapısını (If people add... they will be balanced...) en doğru yansıtan B seçeneğidir.",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "th1_t10_q80",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = TR_ENG_TRANSLATION_PROMPT,
            questionText = "80. Yayın hizmetleri sayesinde film ve TV hayranları daha fazla seçeneğe sahip oldu.",
            optionA = "Film and TV fans will be happy because streaming services have more choices.",
            optionB = "If streaming services do not exist, film and TV fans will not have more choices.",
            optionC = "Thanks to streaming services, film and TV fans have had more choices.",
            optionD = "Film and TV fans have had more choices since streaming services started.",
            optionE = "To have more choices, film and TV lovers should have streaming services.",
            correctOption = "C",
            explanation = "80. C -> 'Thanks to streaming services' (Yayın hizmetleri sayesinde) kalıbı ve cümlenin zaman yapısı C seçeneğinde tam olarak verilmiştir.",
            illustrationEmoji = "📺"
        )
    )

    // Test 11 (10 Questions)
    val test11Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "th1_t11_q81",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "81. (I) Camping has a lot of advantages for those who enjoy spending time outdoors. (II) Firstly, it provides an opportunity to escape from the stress of everyday life. (III) One of the drawbacks is the unpredictable weather conditions, such as sudden rainstorms. (IV) Additionally, it encourages physical activity through hiking or other outdoor pursuits. (V) It also allows individuals to develop their survival skills.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "81. C (III) -> Kamp yapmanın avantajları anlatılırken III numaralı hava koşullarının olumsuzluğu cümlesi akışı bozar.",
            illustrationEmoji = "🏕️"
        ),
        Grade8TestQuestion(
            id = "th1_t11_q82",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "82. (I) Wakeboarding is a water sport that involves riding a board on the surface of the water. (II) It has been around for about 50 years and has greatly grown in popularity. (III) Riders are pulled by a boat or a cable system at high speed. (IV) They can perform tricks and jumps on the waves. (V) It is fun and exciting, but it requires a good sense of balance and coordination.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "B",
            explanation = "82. B (II) -> Wakeboarding sporunun nasıl yapıldığı ve mekaniği anlatılırken II numaralı tarihsel geçmiş cümlesi akışı bozar.",
            illustrationEmoji = "🏄"
        ),
        Grade8TestQuestion(
            id = "th1_t11_q83",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "83. (I) E-sports is a type of sport that involves multiplayer video game competitions at the professional level. (II) The best e-sports games usually have a high level of excitement and fan support worldwide. (III) Strategy games are among the most common types within this sport. (IV) Professional gamers usually start their careers at the age of 16–17. (V) The main goal of this kind is to take control of more areas than the opponent.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "83. D (IV) -> III numaralı strateji oyunları cümlesi V numaralı 'bu türün temel amacı' (this kind) cümlesiyle doğrudan bağlantılıdır; araya giren IV numaralı yaş cümlesi akışı bozar.",
            illustrationEmoji = "🎮"
        ),
        Grade8TestQuestion(
            id = "th1_t11_q84",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "84. (I) Many people love family picnics because they are a great way to relax, eat, and have fun. (II) Families put blankets on the grass and set up picnic boxes full of tasty food. (III) The kids laugh and play games while the adults relax and enjoy the peace. (IV) With rides and activities, people can have a great time at theme parks. (V) At a family picnic, there is something for everyone to enjoy.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "84. D (IV) -> Aile pikniklerinin anlatıldığı metinde IV numaralı tema parkları cümlesi akışı bozar.",
            illustrationEmoji = "🧺"
        ),
        Grade8TestQuestion(
            id = "th1_t11_q85",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "85. (I) The Olympics are international sporting events, and thousands of athletes compete in them. (II) They are divided into Summer and Winter Olympics and are held every four years. (III) The International Olympic Committee chooses the organisation’s host city. (IV) The Olympic torch, as well as the opening and closing ceremonies, play an essential role. (V) It is also responsible for deciding the sports that will take place in the event.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "85. D (IV) -> III ve V numaralı cümleler Uluslararası Olimpiyat Komitesi'nin görevlerini ardışık olarak açıklarken IV numaralı meşale ve törenler cümlesi araya girip akışı bozar.",
            illustrationEmoji = "🏅"
        ),
        Grade8TestQuestion(
            id = "th1_t11_q86",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "86. (I) Geocaching is a real-world outdoor treasure hunting game. (II) Participants go to a specific set of coordinates and try to find the hidden geocaches. (III) These containers usually have a logbook for participants to sign. (IV) When they locate and record their discovery in the logbook, they re-hide the geocache so that others can find it. (V) It can be a great way to explore new areas and different landscapes.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "E",
            explanation = "86. E (V) -> Geocaching kutularını bulma, imzalama ve saklama sürecinin detayları anlatılırken V numaralı genel manzara keşfi cümlesi paragrafın odağını saptırır.",
            illustrationEmoji = "🧭"
        ),
        Grade8TestQuestion(
            id = "th1_t11_q87",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "87. (I) In painting lessons, students learn different ways to show their creativity on canvas. (II) They learn how to mix colours and use various brush strokes. (III) A lot of painting schools teach them different styles like realism and abstract art. (IV) Experienced managers lead workshops and share their knowledge with practical exercises. (V) At painting schools, students also meet other people who love art as much as they do.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "87. D (IV) -> Resim dersleri ve teknikleri anlatılırken IV numaralı 'deneyimli yöneticiler atölye yönetir' cümlesi anlam akışını bozar.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "th1_t11_q88",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = IRRELEVANT_SENTENCE_PROMPT,
            questionText = "88. (I) Organising an event involves careful planning and coordination. (II) First of all, you need to determine the purpose of the event. (III) Then, you should create a budget and timeline to guide your preparations. (IV) After that, you need to find a cool place and organise the food service and fun stuff. (V) Finally, you might consider consulting an event management company for a better facility.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "E",
            explanation = "88. E (V) -> Kişisel olarak etkinlik planlama aşamaları sıralandıktan sonra (II, III, IV) dışarıdan şirket danışmanlığı öneren V numaralı cümle akışla çelişir.",
            illustrationEmoji = "📋"
        ),
        Grade8TestQuestion(
            id = "th1_t11_q89",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = PREPOSITION_PROMPT,
            questionText = "89. ---- World War II, many of the factories that had been devoted to military production ---- the fighting were converted back to their original, civilian uses.",
            optionA = "At / with",
            optionB = "Following / during",
            optionC = "Along / over",
            optionD = "Through / within",
            optionE = "Across / for",
            correctOption = "B",
            explanation = "89. B) Following / during -> '2. Dünya Savaşı'nın ardından (Following World War II), çatışmalar sırasında (during the fighting) askeri üretime ayrılmış olan fabrikaların çoğu sivil kullanımlarına geri dönüştürüldü.'",
            illustrationEmoji = "🏭"
        ),
        Grade8TestQuestion(
            id = "th1_t11_q90",
            unitTitle = "Theme 1: Recreation & Fun",
            promptText = PREPOSITION_PROMPT,
            questionText = "90. Any mental exercise helps cognition ---- building, lengthening, or strengthening the pathways that carry information ---- neurons.",
            optionA = "in / upon",
            optionB = "at / with",
            optionC = "off / from",
            optionD = "towards / beneath",
            optionE = "by / between",
            correctOption = "E",
            explanation = "90. E) by / between -> Zihinsel egzersizler nöronlar arasında (between neurons) bilgi taşıyan yolları inşa ederek, uzatarak veya güçlendirerek (by building...) bilişe yardımcı olur.",
            illustrationEmoji = "🧠"
        )
    )

}