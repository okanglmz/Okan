package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * Extra test questions for Theme 7: Individuals and Society (Batch 3: Tests 9, 10, 11).
 * Contains Questions 61-90:
 * - Test 9: Situations & Paragraph Completion (Questions 61 - 70)
 * - Test 10: Paragraph Completion & Translations (Questions 71 - 80)
 * - Test 11: Irrelevant Sentences (Questions 81 - 90)
 */
object Theme7ExtraTestsPart3 {

    // =========================================================================
    // Test 9 (Questions 61 - 70): Situations & Paragraph Completion
    // =========================================================================
    val test9Questions = listOf(
        Grade8TestQuestion(
            id = "th7_t9_q61",
            unitTitle = "Theme 7: Society & Community",
            promptText = "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "61. Your company has recently hired a new team member who is from Brazil. She has been the subject of questions from your colleagues about her culture, language, and background. These questions seemed well-meant at first, but you notice that they are becoming disturbing or insensitive. You want to handle the situation and say to the other colleagues critically: ----",
            optionA = "Can we stop the cultural sensitivity nonsense? It’s getting in the way of our productivity.",
            optionB = "I’m sure she’s used to being questioned by now. Brazilians are pretty laid-back, right?",
            optionC = "Let’s keep the focus on work-related matters and not bother her with questions, please.",
            optionD = "I can see that you need some training on the importance of privacy and personal boundaries.",
            optionE = "Do you mind if we continue asking you questions about Brazil? We’re genuinely curious about your culture.",
            correctOption = "D",
            explanation = "Brezilyalı yeni çalışma arkadaşına yöneltilen soruların artık rahatsız edici ve duyarsız hale geldiğini fark ediyorsunuz ve durumu ele alıp meslektaşlarınıza eleştirel bir biçimde ('say to the other colleagues critically') hitap etmek istiyorsunuz. D seçeneği 'Görüyorum ki mahremiyet ve kişisel sınırların önemi konusunda biraz eğitime ihtiyacınız var' diyerek doğrudan ve eleştirel bir tepki gösterir.",
            illustrationEmoji = "🇧🇷"
        ),
        Grade8TestQuestion(
            id = "th7_t9_q62",
            unitTitle = "Theme 7: Society & Community",
            promptText = "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "62. You and your best friend have been close since childhood. However, recently, she has been missing your calls and not responding to your messages, which is something she has never done before. You have begun to feel a sense of distance and unease, and you are wondering if something is wrong between you two. You bump into her at the school cafeteria. So you kindly say: ----",
            optionA = "Hey! Where have you been? Did you discover a parallel universe where phones don’t exist?",
            optionB = "Enough is enough! You’re always doing this. Why are you ghosting me this time?",
            optionC = "Oh, look who decided to grace me with their presence! Why didn’t you bother to reply to my messages?",
            optionD = "I always knew something like this would happen sooner or later. You’re so unreliable.",
            optionE = "Hey there! I’ve noticed we haven’t been in touch as much lately. Is everything okay?",
            correctOption = "E",
            explanation = "Çocukluktan beri çok yakın olduğunuz arkadaşınızın son zamanlarda aramalarınıza ve mesajlarınıza yanıt vermemesi üzerine, aranızda bir sorun olup olmadığını öğrenmek için okul kafeteryasında onunla nazikçe ('kindly say') konuşmak istiyorsunuz. E seçeneğindeki 'Selam! Son zamanlarda pek görüşemediğimizi fark ettim. Her şey yolunda mı?' ifadesi tam olarak nazik ve anlayışlı bir yaklaşımdır.",
            illustrationEmoji = "☕"
        ),
        Grade8TestQuestion(
            id = "th7_t9_q63",
            unitTitle = "Theme 7: Society & Community",
            promptText = "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "63. You are planning a charity event to fund after-school programmes for disadvantaged children. During a team meeting, one member suggests social media promotion, while another offers traditional fundraising events like bake sales. You think both suggestions should be utilised, as social media can reach a wider audience quickly, and traditional events provide direct community involvement. So you say: ----",
            optionA = "Conventional ways to raise funds are outdated. We should prioritise social media adverts for the greatest effect.",
            optionB = "Each of the two ideas has specific advantages. To me, applying both will maximise fundraising potential.",
            optionC = "I think it’ll be better if we limit our efforts to traditional funding methods to get people directly involved.",
            optionD = "If you ask me, events like bake sales are too time-consuming. So, we had better stick to the other strategy.",
            optionE = "In my opinion, more affordable activities can encourage wider participation from the community.",
            correctOption = "B",
            explanation = "Toplantıda bir kişi sosyal medya tanıtımını, diğeri ise kermes gibi geleneksel yöntemleri öneriyor. Siz her iki önerinin de faydalanılması gerektiğini düşünüyorsunuz ('both suggestions should be utilised'). B seçeneği 'Her iki fikrin de belirli avantajları var. Bana göre ikisini de uygulamak bağış toplama potansiyelini en üst düzeye çıkaracaktır' diyerek her iki yöntemin birleştirilmesini savunur.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "th7_t9_q64",
            unitTitle = "Theme 7: Society & Community",
            promptText = "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "64. You have been working as a graphic designer for a small firm. Your boss approaches you with an opportunity to lead a high-profile project that could be a turning point for your career. However, it requires working overtime frequently. You express your enthusiasm, yet you reject it by addressing the concern about work-life balance. So you say: ----",
            optionA = "I appreciate it, but I must decline as the extended hours will prevent me from doing my best.",
            optionB = "Leading a major project is an honour, but the additional hours might affect my mental health.",
            optionC = "I’m excited about leading such a significant project and ready to put in the extra hours.",
            optionD = "I’m honoured, but I don’t think I’m the right person for it, as I also value my personal time.",
            optionE = "Thanks for considering me, but I prefer to stick to my current responsibilities to avoid stress.",
            correctOption = "D",
            explanation = "Patronunuzun sunduğu önemli proje teklifine karşı hem onur duyduğunuzu/istekli olduğunuzu belirtiyor hem de iş-yaşam dengesi ve kişisel zamana verdiğiniz önem nedeniyle teklifi reddediyorsunuz ('express your enthusiasm, yet reject it by addressing work-life balance'). D seçeneği 'Onur duydum ancak kişisel zamanıma da değer verdiğim için bunun için doğru kişi olduğumu düşünmüyorum' diyerek bu iki unsuru tam karşılar.",
            illustrationEmoji = "⚖️"
        ),
        Grade8TestQuestion(
            id = "th7_t9_q65",
            unitTitle = "Theme 7: Society & Community",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """65. ---- They provide support, resources, and assistance to those facing various challenges, such as poverty, homelessness, illness, and natural disasters. Additionally, they may engage in advocacy efforts to address systemic issues and promote social justice. These organisations play a crucial role in fostering a sense of solidarity and compassion within society, helping to build stronger, more resilient communities.

A) Social welfare agencies offer free educational workshops and skill-building seminars to empower individuals.
B) Charities and community services are dedicated to improving the well-being of individuals and communities in need.
C) Humanitarian organisations promote exclusive membership benefits for wealthy donors.
D) Municipalities distribute the ‘Newborn Support Package’ to those who have difficulty in meeting their basic needs.
E) Charitable foundations partner with local businesses to organise luxury vacations for their members.""",
            optionA = "Social welfare agencies offer free educational workshops and skill-building seminars to empower individuals.",
            optionB = "Charities and community services are dedicated to improving the well-being of individuals and communities in need.",
            optionC = "Humanitarian organisations promote exclusive membership benefits for wealthy donors.",
            optionD = "Municipalities distribute the ‘Newborn Support Package’ to those who have difficulty in meeting their basic needs.",
            optionE = "Charitable foundations partner with local businesses to organise luxury vacations for their members.",
            correctOption = "B",
            explanation = "Boşluktan sonraki cümle 'They provide support, resources, and assistance to those facing various challenges...' şeklinde başlamakta ve cümlenin sonunda 'These organisations' ifadesi yer almaktadır. B seçeneğinde geçen 'Charities and community services' (Hayır kurumları ve toplum hizmetleri), bu zamir ve ifadenin göndergesidir.",
            illustrationEmoji = "🤲"
        ),
        Grade8TestQuestion(
            id = "th7_t9_q66",
            unitTitle = "Theme 7: Society & Community",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """66. Many factors are contributing to the increasing rate of urbanisation. One is that many people are moving from rural areas to cities in search of better job opportunities and a higher standard of living. Schools, colleges, and universities are more concentrated in urban areas. ---- Additionally, they are great places for innovation and business, attracting ambitious people who want to follow their dreams and contribute to economic growth.

A) Urbanisation can lead to overcrowding and strain on infrastructure, resulting in issues like traffic and pollution.
B) Cities offer a more convenient lifestyle, with activities like shopping centres and transportation all nearby.
C) While urban areas offer opportunities, rural areas also play a vital role in agriculture and natural resources.
D) As younger generations migrate to cities, rural customs may gradually disappear as a result of urbanisation.
E) Some people may resist urbanisation due to concerns about losing touch with nature in urban environments.""",
            optionA = "Urbanisation can lead to overcrowding and strain on infrastructure, resulting in issues like traffic and pollution.",
            optionB = "Cities offer a more convenient lifestyle, with activities like shopping centres and transportation all nearby.",
            optionC = "While urban areas offer opportunities, rural areas also play a vital role in agriculture and natural resources.",
            optionD = "As younger generations migrate to cities, rural customs may gradually disappear as a result of urbanisation.",
            optionE = "Some people may resist urbanisation due to concerns about losing touch with nature in urban environments.",
            correctOption = "B",
            explanation = "Paragrafta şehirleşmenin ve şehirlere göçün getirdiği olumlu imkanlar (iş, yaşam standardı, okullar) sıralanmaktadır. Boşluktan sonraki 'Additionally, they are great places for innovation...' cümlesi de bu avantajları sürdürmektedir. B seçeneğindeki şehirlerin sunduğu alışveriş ve ulaşım gibi konforlu yaşam tarzı, bu akışa mükemmel şekilde uymaktadır.",
            illustrationEmoji = "🏙️"
        ),
        Grade8TestQuestion(
            id = "th7_t9_q67",
            unitTitle = "Theme 7: Society & Community",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """67. Motivation serves as the driving force behind our actions, whether we are studying for an exam or pursuing our dreams. ---- These motivators can vary from person to person and can change over time based on individual experiences and circumstances. Ultimately, comprehending what motivates us is vital for tapping into our full potential and reaching our objectives because a clear ‘why’ drives our ‘how’.

A) It provides us with the energy and determination needed to overcome obstacles and achieve our goals.
B) Regardless of where motivation comes from, it is essential to sustain focus and push through challenges.
C) Intrinsic motivation is more powerful and long-lasting than external one, as it comes from within ourselves.
D) There is another type of drive called ‘family motivation’, which comes from wanting to help one’s family.
E) It arises from external rewards like recognition and money or from internal desires for self-improvement and joy.""",
            optionA = "It provides us with the energy and determination needed to overcome obstacles and achieve our goals.",
            optionB = "Regardless of where motivation comes from, it is essential to sustain focus and push through challenges.",
            optionC = "Intrinsic motivation is more powerful and long-lasting than external one, as it comes from within ourselves.",
            optionD = "There is another type of drive called ‘family motivation’, which comes from wanting to help one’s family.",
            optionE = "It arises from external rewards like recognition and money or from internal desires for self-improvement and joy.",
            correctOption = "E",
            explanation = "Boşluktan hemen sonra gelen 'These motivators can vary from person to person...' (Bu güdüleyiciler/motivasyon kaynakları kişiden kişiye değişebilir) ifadesi, boşlukta motivasyon kaynaklarının çoğul olarak sayıldığını gösterir. E seçeneğindeki dışsal ödüller (para, takdir) ve içsel istekler (kendini geliştirme, neşe) tam olarak 'these motivators'ın karşılığıdır.",
            illustrationEmoji = "🔥"
        ),
        Grade8TestQuestion(
            id = "th7_t9_q68",
            unitTitle = "Theme 7: Society & Community",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """68. The generation gap refers to the differences in perspectives, beliefs, and behaviours between generations, particularly between the old and the young. It often stems from differing life experiences, cultural influences, and societal changes occurring over time. For instance, older people may prioritise traditional values and methods, while younger ones appreciate innovation and change. ---- Yet, it is possible to overcome these issues via open dialogue and empathy.

A) Unfortunately, such dissimilarities can sometimes result in conflicts and misunderstandings.
B) Generation gaps have widened significantly in the 20th and 21st centuries.
C) Knowing each generation’s characteristics might help us communicate more effectively.
D) Both generations hold the responsibility of bridging this gap through love and trust.
E) Mutual respect is crucial for fostering positive relationships and solving disagreements.""",
            optionA = "Unfortunately, such dissimilarities can sometimes result in conflicts and misunderstandings.",
            optionB = "Generation gaps have widened significantly in the 20th and 21st centuries.",
            optionC = "Knowing each generation’s characteristics might help us communicate more effectively.",
            optionD = "Both generations hold the responsibility of bridging this gap through love and trust.",
            optionE = "Mutual respect is crucial for fostering positive relationships and solving disagreements.",
            correctOption = "A",
            explanation = "Boşluktan sonraki 'Yet, it is possible to overcome these issues via open dialogue...' (Yine de açık diyalog yoluyla bu sorunların üstesinden gelmek mümkündür) cümlesinde geçen 'these issues' (bu sorunlar) ifadesi, boşlukta bir problem veya çatışmadan bahsedildiğini gösterir. A seçeneğindeki 'Unfortunately, such dissimilarities can sometimes result in conflicts and misunderstandings' cümlesi anlam bütünlüğünü eksiksiz sağlar.",
            illustrationEmoji = "👵"
        ),
        Grade8TestQuestion(
            id = "th7_t9_q69",
            unitTitle = "Theme 7: Society & Community",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """69. E-learning has risen in popularity, granting students access to education via the Internet. Through e-learning platforms, learners engage with interactive lessons, videos, and quizzes, making the learning experience more dynamic and personalised. ---- This opens doors for lifelong learners and those seeking to pursue education alongside work or other responsibilities. Overall, e-learning offers a convenient and effective way to acquire knowledge and skills in today’s digital age.

A) Despite their convenience, e-learning platforms often struggle with technical issues that disrupt learning.
B) It allows learners to collaborate with classmates and instructors through online forums and discussion boards.
C) Thanks to e-learning platforms, learners can connect and socialise with their classmates.
D) Its flexibility enables learners to set their own pace and schedule without being limited by time or place.
E) Its methods and technology are vital for both student education and staff professional growth in the workplace.""",
            optionA = "Despite their convenience, e-learning platforms often struggle with technical issues that disrupt learning.",
            optionB = "It allows learners to collaborate with classmates and instructors through online forums and discussion boards.",
            optionC = "Thanks to e-learning platforms, learners can connect and socialise with their classmates.",
            optionD = "Its flexibility enables learners to set their own pace and schedule without being limited by time or place.",
            optionE = "Its methods and technology are vital for both student education and staff professional growth in the workplace.",
            correctOption = "D",
            explanation = "Boşluktan sonra gelen 'This opens doors for lifelong learners and those seeking to pursue education alongside work or other responsibilities' cümlesi, çalışan insanların neden e-öğrenme yapabildiğini açıklar. D seçeneğindeki esneklik, zaman ve mekandan bağımsız olarak kendi hızında çalışma imkanı sunması bu durumu doğrudan açıklar.",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "th7_t9_q70",
            unitTitle = "Theme 7: Society & Community",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """70. Burnout is a state of emotional, physical, and mental exhaustion caused by constant stress or excessive workload. It often occurs when individuals become overburdened, worn out, and unable to meet the demands placed on them. ---- Apart from job performance, it can also affect other aspects of a person’s life, like their social relationships and overall well-being. Hence, it is essential to recognise the signs of burnout and seek professional support if necessary.

A) Burnout can make it hard for people to connect with others and even lead to some health issues.
B) Through stress management techniques, one can prevent it and have a healthy work-life balance.
C) Its symptoms may include a lack of motivation, reduced productivity, and feeling detached from work.
D) Some college students experience burnout because of high academic pressure and financial stress.
E) Stress and burnout are often regarded as the same thing, but they are actually different from each other.""",
            optionA = "Burnout can make it hard for people to connect with others and even lead to some health issues.",
            optionB = "Through stress management techniques, one can prevent it and have a healthy work-life balance.",
            optionC = "Its symptoms may include a lack of motivation, reduced productivity, and feeling detached from work.",
            optionD = "Some college students experience burnout because of high academic pressure and financial stress.",
            optionE = "Stress and burnout are often regarded as the same thing, but they are actually different from each other.",
            correctOption = "C",
            explanation = "Boşluktan sonraki cümle 'Apart from job performance, it can also affect other aspects...' (İş performansının yanı sıra, kişinin sosyal ilişkileri gibi diğer alanlarını da etkileyebilir) demektedir. Dolayısıyla boşluğa iş hayatıyla ve performansla ilgili belirtileri anlatan C seçeneği ('düşük verimlilik, motivasyon eksikliği ve işten kopma hissi') gelmelidir.",
            illustrationEmoji = "🔋"
        )
    )

    // =========================================================================
    // Test 10 (Questions 71 - 80): Paragraph Completion & Translations
    // =========================================================================
    val test10Questions = listOf(
        Grade8TestQuestion(
            id = "th7_t10_q71",
            unitTitle = "Theme 7: Society & Community",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """71. Customs and traditions play a vital role in shaping the cultural identity of a community. These practices reflect historical and social values, enhancing a sense of belonging. ---- Traditional storytelling methods, for instance, may be replaced by digital media formats, or clothing styles may be updated. Despite these changes, many communities try to preserve their unique traditions, recognising their importance in fostering unity and cultural pride.

A) Moreover, contrary to popular belief, modernisation often reinforces traditions and ensures their continuity.
B) The acceptance of contemporary practices promotes cultural diversity and develops global understanding.
C) On the other hand, the preservation of cultural customs may prevent societal progress and innovation.
D) The commitment to outdated traditions may not always be adequate to strengthen that feeling of integration.
E) However, as societies evolve, some customs may change or disappear due to modernisation and globalisation.""",
            optionA = "Moreover, contrary to popular belief, modernisation often reinforces traditions and ensures their continuity.",
            optionB = "The acceptance of contemporary practices promotes cultural diversity and develops global understanding.",
            optionC = "On the other hand, the preservation of cultural customs may prevent societal progress and innovation.",
            optionD = "The commitment to outdated traditions may not always be adequate to strengthen that feeling of integration.",
            optionE = "However, as societies evolve, some customs may change or disappear due to modernisation and globalisation.",
            correctOption = "E",
            explanation = "Boşluğun devamında 'Geleneksel hikaye anlatımı yöntemlerinin yerini dijital medya alabilir veya giyim tarzları güncellenebilir. Bu değişikliklere rağmen...' denilerek geleneklerdeki değişim ve dönüşüm örneklenmektedir. E seçeneğindeki 'Ancak toplumlar geliştikçe, modernleşme ve küreselleşme nedeniyle bazı gelenekler değişebilir veya yok olabilir' ifadesi bu geçişi kusursuz sağlar.",
            illustrationEmoji = "🎎"
        ),
        Grade8TestQuestion(
            id = "th7_t10_q72",
            unitTitle = "Theme 7: Society & Community",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """72. A key component of successful parenting is effective communication, which plays a vital role in building a strong parent-child relationship. ---- By engaging in open and honest conversations, parents can create a safe space where children feel understood and valued. Clear and age-appropriate communication helps in setting expectations and boundaries, making it easier for children to comprehend and follow rules.

A) They should model and demonstrate to youngsters the importance of behaving with ethics and showing respect for others.
B) It involves not only speaking but also actively listening to your child’s thoughts, feelings, and concerns.
C) Spending time outdoors and participating in physical activities together can enhance family bonding.
D) Encouraging children to participate in extracurricular activities can also strengthen their social skills.
E) Promoting a sense of security may be achieved by parents through their presence, empathy, and leadership.""",
            optionA = "They should model and demonstrate to youngsters the importance of behaving with ethics and showing respect for others.",
            optionB = "It involves not only speaking but also actively listening to your child’s thoughts, feelings, and concerns.",
            optionC = "Spending time outdoors and participating in physical activities together can enhance family bonding.",
            optionD = "Encouraging children to participate in extracurricular activities can also strengthen their social skills.",
            optionE = "Promoting a sense of security may be achieved by parents through their presence, empathy, and leadership.",
            correctOption = "B",
            explanation = "Paragraf başarılı ebeveynlikte etkili iletişimin önemini ele almaktadır. Boşluktan sonraki cümle açık ve dürüst sohbetlerden söz etmektedir. B seçeneğinde iletişimin yalnızca konuşmayı değil, aynı zamanda çocuğun düşünce ve duygularını aktif dinlemeyi de içerdiği belirtilerek konu derinleştirilmektedir.",
            illustrationEmoji = "👨‍👩‍👧"
        ),
        Grade8TestQuestion(
            id = "th7_t10_q73",
            unitTitle = "Theme 7: Society & Community",
            promptText = "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
            questionText = """73. Accessible measures such as a ramp and a lift must be expanded to make the lives of disabled individuals easier and meet their needs.

A) Rampa ve asansör gibi erişilebilir önlemler alınmadıkça engelli insanların hayatlarını kolaylaştırmak ve ihtiyaçlarını karşılamak mümkün olmaz.
B) Erişilebilir önlemlerin en önemlileri olan rampa ve asansör, engelli bireylerin hayatlarını kolaylaştırmak ve ihtiyaçlarını karşılamak için yaygınlaştırılmalıdır.
C) Engelli bireylerin hayatlarını kolaylaştırmak ve ihtiyaçlarını karşılamak, rampa ve asansör gibi erişilebilir önlemler ile mümkündür.
D) Engelli bireylerin hayatlarını kolaylaştırmak ve ihtiyaçlarını karşılamak için rampa ve asansör gibi erişilebilir tedbirler yaygınlaştırılmalıdır.
E) Rampa ve asansör, erişilebilir tedbirlerdir ve engelli bireylerin hayatını kolaylaştırmak ve ihtiyaçlarını karşılamak için yaygınlaştırılması önemlidir.""",
            optionA = "Rampa ve asansör gibi erişilebilir önlemler alınmadıkça engelli insanların hayatlarını kolaylaştırmak ve ihtiyaçlarını karşılamak mümkün olmaz.",
            optionB = "Erişilebilir önlemlerin en önemlileri olan rampa ve asansör, engelli bireylerin hayatlarını kolaylaştırmak ve ihtiyaçlarını karşılamak için yaygınlaştırılmalıdır.",
            optionC = "Engelli bireylerin hayatlarını kolaylaştırmak ve ihtiyaçlarını karşılamak, rampa ve asansör gibi erişilebilir önlemler ile mümkündür.",
            optionD = "Engelli bireylerin hayatlarını kolaylaştırmak ve ihtiyaçlarını karşılamak için rampa ve asansör gibi erişilebilir tedbirler yaygınlaştırılmalıdır.",
            optionE = "Rampa ve asansör, erişilebilir tedbirlerdir ve engelli bireylerin hayatını kolaylaştırmak ve ihtiyaçlarını karşılamak için yaygınlaştırılması önemlidir.",
            correctOption = "D",
            explanation = "'must be expanded' = yaygınlaştırılmalıdır; 'accessible measures such as a ramp and a lift' = rampa ve asansör gibi erişilebilir tedbirler; 'to make the lives of disabled individuals easier and meet their needs' = Engelli bireylerin hayatlarını kolaylaştırmak ve ihtiyaçlarını karşılamak için. Bu unsurları tam ve doğru aktaran seçenek D'dir.",
            illustrationEmoji = "♿"
        ),
        Grade8TestQuestion(
            id = "th7_t10_q74",
            unitTitle = "Theme 7: Society & Community",
            promptText = "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
            questionText = """74. In addition to saving an animal’s life, adopting a pet promotes human mental health by offering unconditional love and companionship.

A) Evcil hayvan sahiplenmek yalnızca bir hayvanın hayatını kurtarmakla kalmaz, aynı zamanda koşulsuz sevgi sağlayarak bireylerin ruh sağlığını da geliştirir.
B) Bir evcil hayvan sahiplenmek hem bir hayvanın hayatını kurtarır hem de size samimi sevgi ve arkadaşlık vererek zihin sağlığınızı da iyileştirir.
C) Evcil hayvan sahiplenmek, bir hayvanın hayatını kurtarmanın yanı sıra, koşulsuz sevgi ve arkadaşlık sunarak insanın ruh sağlığını da geliştirir.
D) Koşulsuz sevgi ve arkadaşlık sunan evcil hayvanları sahiplenmek, insan ruhuna iyi gelmesinin yanında onların da hayatını kurtarır.
E) Evcil hayvan sahiplenmek, koşulsuz sevgi ve arkadaşlık sunarak insanın ruh sağlığını geliştirdiği gibi bir hayvanın hayatını da kurtarır.""",
            optionA = "Evcil hayvan sahiplenmek yalnızca bir hayvanın hayatını kurtarmakla kalmaz, aynı zamanda koşulsuz sevgi sağlayarak bireylerin ruh sağlığını da geliştirir.",
            optionB = "Bir evcil hayvan sahiplenmek hem bir hayvanın hayatını kurtarır hem de size samimi sevgi ve arkadaşlık vererek zihin sağlığınızı da iyileştirir.",
            optionC = "Evcil hayvan sahiplenmek, bir hayvanın hayatını kurtarmanın yanı sıra, koşulsuz sevgi ve arkadaşlık sunarak insanın ruh sağlığını da geliştirir.",
            optionD = "Koşulsuz sevgi ve arkadaşlık sunan evcil hayvanları sahiplenmek, insan ruhuna iyi gelmesinin yanında onların da hayatını kurtarır.",
            optionE = "Evcil hayvan sahiplenmek, koşulsuz sevgi ve arkadaşlık sunarak insanın ruh sağlığını geliştirdiği gibi bir hayvanın hayatını da kurtarır.",
            correctOption = "C",
            explanation = "'In addition to saving an animal’s life' = bir hayvanın hayatını kurtarmanın yanı sıra; 'adopting a pet' = Evcil hayvan sahiplenmek; 'by offering unconditional love and companionship' = koşulsuz sevgi ve arkadaşlık sunarak; 'promotes human mental health' = insanın ruh sağlığını da geliştirir. C seçeneği birebir ve eksiksiz çeviridir.",
            illustrationEmoji = "🐕"
        ),
        Grade8TestQuestion(
            id = "th7_t10_q75",
            unitTitle = "Theme 7: Society & Community",
            promptText = "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
            questionText = """75. Social media has echo chambers where individuals have similar beliefs and ideologies, consequently leading to social polarisation.

A) Sonunda kutuplaşmaya yol açsa da bireyler, sosyal medya üzerindeki yankı odalarında benzer düşünce ve inançlara sahip kişilerle etkileşim kurar.
B) Bireyler, sosyal medya üzerindeki yankı odalarında benzer fikir ve inançlara sahip kişilerle bir araya gelir ve sonuç olarak toplum kutuplaşır.
C) Sosyal medyada bireylerin benzer inanç ve fikirlere sahip olduğu yankı odaları vardır ve bu sonuç olarak toplumsal kutuplaşmaya yol açar.
D) Sosyal medyada bireylerin aynı inanç ve düşüncelere sahip diğer insanlarla buluştuğu yankı odaları, kutuplaşmaya yol açabilmektedir.
E) Sosyal medya platformlarında bireyler kutuplaştığından, benzer fikir ve inançlara sahip kişiler için yankı odaları bulunmaktadır.""",
            optionA = "Sonunda kutuplaşmaya yol açsa da bireyler, sosyal medya üzerindeki yankı odalarında benzer düşünce ve inançlara sahip kişilerle etkileşim kurar.",
            optionB = "Bireyler, sosyal medya üzerindeki yankı odalarında benzer fikir ve inançlara sahip kişilerle bir araya gelir ve sonuç olarak toplum kutuplaşır.",
            optionC = "Sosyal medyada bireylerin benzer inanç ve fikirlere sahip olduğu yankı odaları vardır ve bu sonuç olarak toplumsal kutuplaşmaya yol açar.",
            optionD = "Sosyal medyada bireylerin aynı inanç ve düşüncelere sahip diğer insanlarla buluştuğu yankı odaları, kutuplaşmaya yol açabilmektedir.",
            optionE = "Sosyal medya platformlarında bireyler kutuplaştığından, benzer fikir ve inançlara sahip kişiler için yankı odaları bulunmaktadır.",
            correctOption = "C",
            explanation = "'Social media has echo chambers where individuals have similar beliefs and ideologies' = Sosyal medyada bireylerin benzer inanç ve fikirlere sahip olduğu yankı odaları vardır; 'consequently leading to social polarisation' = ve bu sonuç olarak toplumsal kutuplaşmaya yol açar. C seçeneği tüm gramer ve anlam yapısını tam olarak yansıtır.",
            illustrationEmoji = "📱"
        ),
        Grade8TestQuestion(
            id = "th7_t10_q76",
            unitTitle = "Theme 7: Society & Community",
            promptText = "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
            questionText = """76. If employees feel valued at work, they are likely to be more motivated and show higher levels of commitment to their roles.

A) Eğer çalışanlar iş yerinde değer gördüklerini hissederlerse, muhtemelen işlerine daha fazla bağlılık göstermeye daha istekli olacaklardır.
B) Çalışanlar, iş yerinde değer gördüklerini hissederlerse, muhtemelen daha istekli olacaklar ve görevlerine daha yüksek düzeyde bağlılık göstereceklerdir.
C) İş yerinde değer görmek, çalışanları sadece motive etmekle kalmaz aynı zamanda işlerine daha fazla bağlılık göstermelerini de sağlar.
D) Çalışanlar iş yerinde değerli hissettiklerinde, daha istekli bir şekilde çalışacaklar ve işlerine olan bağlılıklarını daha fazla göstereceklerdir.
E) Çalışanlar iş yerinde daha fazla değer gördüğü takdirde, muhtemelen daha istekli olup işlerine daha yüksek düzeyde bağlılık göstereceklerdir.""",
            optionA = "Eğer çalışanlar iş yerinde değer gördüklerini hissederlerse, muhtemelen işlerine daha fazla bağlılık göstermeye daha istekli olacaklardır.",
            optionB = "Çalışanlar, iş yerinde değer gördüklerini hissederlerse, muhtemelen daha istekli olacaklar ve görevlerine daha yüksek düzeyde bağlılık göstereceklerdir.",
            optionC = "İş yerinde değer görmek, çalışanları sadece motive etmekle kalmaz aynı zamanda işlerine daha fazla bağlılık göstermelerini de sağlar.",
            optionD = "Çalışanlar iş yerinde değerli hissettiklerinde, daha istekli bir şekilde çalışacaklar ve işlerine olan bağlılıklarını daha fazla göstereceklerdir.",
            optionE = "Çalışanlar iş yerinde daha fazla değer gördüğü takdirde, muhtemelen daha istekli olup işlerine daha yüksek düzeyde bağlılık göstereceklerdir.",
            correctOption = "B",
            explanation = "'If employees feel valued at work' = Çalışanlar, iş yerinde değer gördüklerini hissederlerse; 'they are likely to be more motivated' = muhtemelen daha istekli olacaklar; 'and show higher levels of commitment to their roles' = ve görevlerine daha yüksek düzeyde bağlılık göstereceklerdir. B seçeneği tam eşleşmedir.",
            illustrationEmoji = "💼"
        ),
        Grade8TestQuestion(
            id = "th7_t10_q77",
            unitTitle = "Theme 7: Society & Community",
            promptText = "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
            questionText = """77. Yakın arkadaşların birbirlerine karşı dürüst ve empatik davranmayı tercih etmeleri nedeniyle yanlış anlaşılma yaşama olasılıkları daha azdır.

A) Close friends are less likely to experience misunderstandings because they prefer to be honest and empathetic towards each other.
B) Since close friends are likely to experience misunderstandings, they prefer being sincere and empathetic to each other.
C) Close friends are not at risk of experiencing misunderstandings due to their truthful and empathetic attitude towards each other.
D) Misunderstandings rarely occur among close friends because they encourage transparent and empathetic behaviour towards each other.
E) As a result of close friends’ preference for sincere and empathetic behaviour, the likelihood of experiencing misunderstandings decreases.""",
            optionA = "Close friends are less likely to experience misunderstandings because they prefer to be honest and empathetic towards each other.",
            optionB = "Since close friends are likely to experience misunderstandings, they prefer being sincere and empathetic to each other.",
            optionC = "Close friends are not at risk of experiencing misunderstandings due to their truthful and empathetic attitude towards each other.",
            optionD = "Misunderstandings rarely occur among close friends because they encourage transparent and empathetic behaviour towards each other.",
            optionE = "As a result of close friends’ preference for sincere and empathetic behaviour, the likelihood of experiencing misunderstandings decreases.",
            correctOption = "A",
            explanation = "'Close friends are less likely to experience misunderstandings' = Yakın arkadaşların yanlış anlaşılma yaşama olasılıkları daha azdır; 'because they prefer to be honest and empathetic towards each other' = çünkü birbirlerine karşı dürüst ve empatik davranmayı tercih ederler / etmeleri nedeniyle. A seçeneği eksiksiz ve en uygun çeviridir.",
            illustrationEmoji = "👭"
        ),
        Grade8TestQuestion(
            id = "th7_t10_q78",
            unitTitle = "Theme 7: Society & Community",
            promptText = "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
            questionText = """78. Uzaktan çalışma, esneklik ve kolaylık sağlar ancak aynı zamanda yalnızlık hissine ve meslektaşlarla iletişimde zorluklara da neden olabilir.

A) Although remote working provides flexibility and convenience to employees, it may also cause problems like loneliness and miscommunication.
B) Despite its flexibility and convenience, remote working can lead to feelings of isolation and make it challenging for colleagues to communicate.
C) Remote working offers flexibility and convenience; however, it can also lead to feelings of isolation and challenges in communication with colleagues.
D) Remote working provides flexibility and convenience, yet it can also make you feel isolated and cause communication problems with colleagues.
E) Remote working can result in feelings of isolation and problems communicating with colleagues, but it also provides great flexibility and convenience.""",
            optionA = "Although remote working provides flexibility and convenience to employees, it may also cause problems like loneliness and miscommunication.",
            optionB = "Despite its flexibility and convenience, remote working can lead to feelings of isolation and make it challenging for colleagues to communicate.",
            optionC = "Remote working offers flexibility and convenience; however, it can also lead to feelings of isolation and challenges in communication with colleagues.",
            optionD = "Remote working provides flexibility and convenience, yet it can also make you feel isolated and cause communication problems with colleagues.",
            optionE = "Remote working can result in feelings of isolation and problems communicating with colleagues, but it also provides great flexibility and convenience.",
            correctOption = "C",
            explanation = "'Remote working offers flexibility and convenience' = Uzaktan çalışma, esneklik ve kolaylık sağlar; '; however, it can also lead to feelings of isolation and challenges in communication with colleagues' = ancak aynı zamanda yalnızlık hissine ve meslektaşlarla iletişimde zorluklara da neden olabilir. C seçeneği cümle yapısı ve kelime tercihi olarak tam karşılıktır.",
            illustrationEmoji = "🏡"
        ),
        Grade8TestQuestion(
            id = "th7_t10_q79",
            unitTitle = "Theme 7: Society & Community",
            promptText = "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
            questionText = """79. Hayat boyu öğrenme, insanların bilgi çağına uyum sağlamasını ve ekonomik ve sosyal yaşamın tüm yönlerine aktif olarak katılmasını amaçlar.

A) People can adapt to the information age and partake actively in all spheres of economic and social life through lifelong learning.
B) The aim of lifelong learning is to empower people to enter the information age and fully participate in all aspects of social and economic life.
C) Lifelong learning aims to help people not only get used to living in the information age but also fully take part in economic and social life.
D) Learning throughout your life helps you keep up with the information age and be involved actively in social and economic life.
E) Lifelong learning aims to enable people to adapt to the information age and actively engage in all aspects of economic and social life.""",
            optionA = "People can adapt to the information age and partake actively in all spheres of economic and social life through lifelong learning.",
            optionB = "The aim of lifelong learning is to empower people to enter the information age and fully participate in all aspects of social and economic life.",
            optionC = "Lifelong learning aims to help people not only get used to living in the information age but also fully take part in economic and social life.",
            optionD = "Learning throughout your life helps you keep up with the information age and be involved actively in social and economic life.",
            optionE = "Lifelong learning aims to enable people to adapt to the information age and actively engage in all aspects of economic and social life.",
            correctOption = "E",
            explanation = "'Lifelong learning aims to enable people to adapt to the information age' = Hayat boyu öğrenme, insanların bilgi çağına uyum sağlamasını; 'and actively engage in all aspects of economic and social life' = ve ekonomik ve sosyal yaşamın tüm yönlerine aktif olarak katılmasını amaçlar. E seçeneği kusursuz çeviridir.",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "th7_t10_q80",
            unitTitle = "Theme 7: Society & Community",
            promptText = "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
            questionText = """80. Kadınların ekonomik bağımsızlığı, toplumsal ilerlemeyi hızlandırarak daha eşit bir toplum ortaya çıkmasına katkı sağlar.

A) The economic independence of women contributes to social development by creating a more equitable society.
B) Women with financial freedom accelerate social development by contributing to the emergence of a more equitable society.
C) Women’s financial independence contributes to the emergence of an equal society by helping to accelerate societal progress.
D) Women’s economic independence contributes to the emergence of a more equal society by accelerating social progress.
E) Women’s economic freedom, which accelerates societal progress, contributes to the emergence of a more equal society.""",
            optionA = "The economic independence of women contributes to social development by creating a more equitable society.",
            optionB = "Women with financial freedom accelerate social development by contributing to the emergence of a more equitable society.",
            optionC = "Women’s financial independence contributes to the emergence of an equal society by helping to accelerate societal progress.",
            optionD = "Women’s economic independence contributes to the emergence of a more equal society by accelerating social progress.",
            optionE = "Women’s economic freedom, which accelerates societal progress, contributes to the emergence of a more equal society.",
            correctOption = "D",
            explanation = "'Women’s economic independence' = Kadınların ekonomik bağımsızlığı; 'contributes to the emergence of a more equal society' = daha eşit bir toplum ortaya çıkmasına katkı sağlar; 'by accelerating social progress' = toplumsal ilerlemeyi hızlandırarak. D seçeneği tam eşleşir.",
            illustrationEmoji = "👩‍💼"
        )
    )

    // =========================================================================
    // Test 11 (Questions 81 - 90): Irrelevant Sentences
    // =========================================================================
    val test11Questions = listOf(
        Grade8TestQuestion(
            id = "th7_t11_q81",
            unitTitle = "Theme 7: Society & Community",
            promptText = "81. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """81. (I) The unwritten standards that control behaviour in organisations and cultures are known as social norms. (II) These silent codes of conduct serve as the backbone of social order, ensuring that people act in appropriate and accepted ways. (III) However, one of the most considerable disadvantages of these rules is that people stop questioning the purpose of them. (IV) For instance, standing in line rather than pushing ahead is a social norm that promotes fairness. (V) Understanding and following these norms is crucial for social harmony and personal interactions.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Paragrafta sosyal normların tanımı yapılmakta, toplumsal düzeni sağlamadaki rolü anlatılmakta ve (IV) numaralı cümlede sıraya girme örneği ile devam edilmektedir. (III) numaralı cümle ise aniden 'bu kuralların en büyük dezavantajı insanların amacını sorgulamayı bırakmasıdır' diyerek olumsuz bir eleştiri getirmekte ve akışı bozmaktadır.",
            illustrationEmoji = "🚶"
        ),
        Grade8TestQuestion(
            id = "th7_t11_q82",
            unitTitle = "Theme 7: Society & Community",
            promptText = "81. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """82. (I) Individuality and selfishness are sometimes confused, yet they represent fundamentally different concepts. (II) In various cultures, the importance of individuality is often highlighted as a means of achieving personal fulfilment and societal advancement. (III) The term ‘individuality’ describes the qualities and traits that make an individual separate from the crowd and emphasise their sense of self. (IV) It involves discovering one’s own voice, following one’s passions, and improving one’s skills. (V) On the other hand, excessive attention to one’s own needs and wants, frequently at the expense of others, is a sign of selfishness.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "B",
            explanation = "Paragraf (I) numaralı cümlede bireysellik (individuality) ile bencilliğin (selfishness) kavramsal farkını ortaya koymakta, (III) ve (IV) numaralı cümlelerde bireyselliği tanımlamakta, (V) numaralı cümlede ise 'On the other hand' diyerek bencilliği açıklamaktadır. (II) numaralı cümle ise genel olarak farklı kültürlerde bireyselliğin öneminden bahsederek bu iki kavram arasındaki karşılaştırma akışını bölmektedir.",
            illustrationEmoji = "🪞"
        ),
        Grade8TestQuestion(
            id = "th7_t11_q83",
            unitTitle = "Theme 7: Society & Community",
            promptText = "81. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """83. (I) In a healthy family environment, open communication is essential for fostering understanding and resolving conflicts constructively. (II) It provides a secure area for family members to discuss their thoughts, feelings, and worries without judgement. (III) Through open communication, they can develop stronger bonds with one another. (IV) Sharing hobbies and interests can further strengthen these bonds by allowing shared experiences and quality time. (V) Ultimately, it builds an atmosphere of trust and mutual respect, creating a harmonious and supportive family dynamic.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "Paragrafta aile içinde 'açık iletişim' (open communication) konusu işlenmektedir. (I), (II), (III) ve (V) numaralı cümlelerin tamamı doğrudan açık iletişimin yararlarını vurgularken, (IV) numaralı cümle hobi ve ilgi alanlarını paylaşmaktan bahsederek konunun odağını dağıtmaktadır.",
            illustrationEmoji = "🏡"
        ),
        Grade8TestQuestion(
            id = "th7_t11_q84",
            unitTitle = "Theme 7: Society & Community",
            promptText = "81. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """84. (I) The United Nations is an international organisation founded in 1945 after World War II. (II) Its main goal is to promote global peace and security in addition to protecting human rights. (III) It operates through various specialised agencies, such as the World Health Organisation and the United Nations Children’s Fund, to overcome specific global challenges. (IV) Still, many people around the world do not have enough food to eat, which is a big problem we need to solve together. (V) It also plays a crucial role in coordinating humanitarian aid during natural disasters and conflicts.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "Paragrafta Birleşmiş Milletler'in kuruluşu, amaçları, uzman kuruluşları ve insani yardım faaliyetleri anlatılmaktadır. (V) numaralı cümle 'It also plays a crucial role...' diyerek BM'nin rollerini sürdürmektedir. (IV) numaralı cümle ise aniden genel bir açlık probleminden söz ederek BM'nin kurumsal tanıtım akışını bozmaktadır.",
            illustrationEmoji = "🇺🇳"
        ),
        Grade8TestQuestion(
            id = "th7_t11_q85",
            unitTitle = "Theme 7: Society & Community",
            promptText = "81. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """85. (I) Human psychology is a field exploring the complexities of the human mind and behaviour. (II) One special aspect of it is the study of resilience—the ability to adapt and recover from adversity. (III) This adaptive capacity can change greatly from person to person, influenced by factors such as childhood experiences and social support. (IV) Resilience is not just about enduring difficulties; it involves learning from them to get stronger. (V) Because of this distinction, psychologists can work differently with each individual to help them develop coping strategies against life’s challenges.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "(III) numaralı cümlede dayanıklılık kapasitesinin kişiden kişiye büyük farklılıklar gösterdiği belirtilmektedir. (V) numaralı cümle ise 'Bu farklılıktan ötürü, psikologlar her bir bireyle farklı şekilde çalışabilirler' diyerek doğrudan (III)'e bağlanmaktadır. Araya giren (IV) numaralı cümle ise dayanıklılığın felsefi tanımına dönerek bu neden-sonuç akışını kesmektedir.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "th7_t11_q86",
            unitTitle = "Theme 7: Society & Community",
            promptText = "81. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """86. (I) Scientists often highlight the incredible benefits of friendship for mental health. (II) Recent studies have also proved that having good friends can increase one’s lifespan. (III) The findings showed that close friendships serve as a protective barrier against stress and help individuals cope better with life’s challenges, both psychologically and physiologically. (IV) Interestingly, research has found that friends often share similar genetic traits. (V) Additionally, this type of support is not limited to humans but is also observed in pets, particularly dogs.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "Paragraf arkadaşlığın ruh sağlığı ve ömür üzerindeki koruyucu destek faydalarını anlatmaktadır. (V) numaralı cümledeki 'this type of support' ifadesi (III)'teki stres ve zorluklarla başa çıkma desteğine doğrudan atıf yapmaktadır. (IV) numaralı cümlenin arkadaşlar arasındaki genetik benzerlikten bahsetmesi konuyla tamamen ilgisizdir.",
            illustrationEmoji = "🐕"
        ),
        Grade8TestQuestion(
            id = "th7_t11_q87",
            unitTitle = "Theme 7: Society & Community",
            promptText = "81. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """87. (I) It is crucial to use sign language interpretation at public events and in the media in terms of disability accessibility. (II) Providing sign language interpreters at live events allows hearing-impaired individuals to engage with the content. (III) Interpreters help facilitate communication in a variety of contexts. (IV) Similarly, sign language interpretation for TV broadcasts and other media enhances inclusivity. (V) This practice both respects the rights of those who communicate primarily through sign language and fosters a culture of understanding and acceptance.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Paragrafta (I) numaralı cümlede belirtilen halka açık etkinlikler (II) ve medya yayınları (IV) paralel olarak detaylandırılmaktadır. (III) numaralı cümle ise genel olarak tercümanların iletişimi kolaylaştırdığını belirten gereksiz ve yüzeysel bir ifade olup bu iki alan arasındaki simetrik akışı bozmaktadır.",
            illustrationEmoji = "🤟"
        ),
        Grade8TestQuestion(
            id = "th7_t11_q88",
            unitTitle = "Theme 7: Society & Community",
            promptText = "81. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """88. (I) Volunteerism is an important part of community engagement, but have you ever considered its impact on mental health? (II) It allows many to find fulfilment and purpose, which improves their overall well-being. (III) Volunteering can also provide a sense of connection and belonging, which reduces feelings of isolation and loneliness. (IV) This can positively affect mental health by lifting mood and decreasing symptoms of depression and anxiety. (V) To sum up, without adequate support, volunteers may feel isolated and unsupported in their efforts.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "E",
            explanation = "Paragraf baştan sona gönüllülüğün bireyin ruh sağlığı, aidiyet duygusu ve mutluluğu üzerindeki son derece olumlu etkilerinden bahsetmektedir. (V) numaralı cümle ise 'Özetle, yeterli destek olmazsa gönüllüler kendilerini yalnız ve desteksiz hissedebilirler' diyerek tüm parçanın ana fikrine zıt ve çelişkili bir sonuç cümlesi kurmuştur.",
            illustrationEmoji = "🌱"
        ),
        Grade8TestQuestion(
            id = "th7_t11_q89",
            unitTitle = "Theme 7: Society & Community",
            promptText = "81. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """89. (I) Coconut can be consumed in various ways, and its different parts have varying nutritional benefits. (II) Firstly there is the flesh or meat, which is typically blended with the water inside to create coconut milk. (III) This drink provides good sources of iron, selenium, as well as a bank of healthy saturated fats. (IV) It is the high saturated fat that has made coconut oil somewhat controversial with regard to cholesterol. (V) These nutrients help to support energy levels and nourish the lining of gut.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "(II) numaralı cümlede hindistan cevizi sütü tanıtılmakta, (III) numaralı cümlede demir, selenyum ve sağlıklı yağlar sağladığı belirtilmekte ve (V) numaralı cümlede 'These nutrients' (bu besin maddeleri) denilerek bunların bağırsak ve enerjiye faydası anlatılmaktadır. (IV) numaralı cümle ise hindistan cevizi yağının kolesterol tartışmasına girerek akışı bozmaktadır.",
            illustrationEmoji = "🥥"
        ),
        Grade8TestQuestion(
            id = "th7_t11_q90",
            unitTitle = "Theme 7: Society & Community",
            promptText = "81. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """90. (I) Milk chocolate differs from dark chocolate in two ways: it contains a smaller percentage of cocoa solids, and it is sweeter and smoother due to its milk content. (II) Milk chocolate is very popular around the world these days because it has been adapted to many different national tastes. (III) The recipe of it was perfected in Switzerland by Daniel Peter in 1875. (IV) For many years, manufacturers had tried to find a way of mixing cocoa paste with milk without much luck, due to the latter’s high liquid content. (V) The invention of condensed milk by Henri Nestle finally made this possible.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "B",
            explanation = "Paragraf sütlü çikolatanın içeriğini ve ardından (III, IV, V) Daniel Peter ve Henri Nestle tarafından 1875'te geliştirilme tarihini/icat sürecini anlatmaktadır. (II) numaralı cümle ise günümüzdeki popülaritesinden ve farklı ulusal damak tatlarına uyarlanmasından bahsederek tarihsel ve teknik gelişim akışını bozmaktadır.",
            illustrationEmoji = "🍫"
        )
    )

}
