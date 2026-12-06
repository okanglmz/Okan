package com.example.data.repository

import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * Extra Tests for Theme 3: Wellness and Healing (Sağlık ve İyileşme)
 * Batch 3: Tests 13, 14, 15 (Questions 61 to 90)
 */
object Theme3ExtraTestsPart3 {

    // ==========================================
    // TEST 13 (Questions 61 - 70)
    // Situations & Paragraph Completion
    // ==========================================
    val test13Questions = listOf(
        // Q61 - Situational
        Grade8TestQuestion(
            id = "th3_t13_q61",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = """You attend a cosmetics expo that showcases the latest skincare products. As a customer, you express concerns about the side effects of a moisturiser on a stand since you have allergies and sensitive skin. You want to get information about the product in this regard. So you say: ----""",
            optionA = "I want to learn whether it has been dermatologically tested.",
            optionB = "I don’t care about the ingredients, just tell me if it works.",
            optionC = "I’ve had allergic reactions before, but I’m willing to take the risk.",
            optionD = "I heard this brand causes rashes, so I don’t want to try it.",
            optionE = "I’m sure your product isn’t safe for people with sensitive skin.",
            correctOption = "A",
            explanation = "Hassas ve alerjik cildiniz olduğu için ürünün yan etkileri konusunda bilgi almak istiyorsunuz. 'Dermatolojik olarak test edilip edilmediğini öğrenmek istiyorum' (A) en uygun ifadedir.",
            illustrationEmoji = "🧴"
        ),
        // Q62 - Situational
        Grade8TestQuestion(
            id = "th3_t13_q62",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = """You are a family doctor at a local hospital. During one of the appointments, your patient says he has had persistent sneezing, coughing, and a runny nose for the past few days. You diagnose him with a mild case of the common cold and want to give advice. So you say: ----""",
            optionA = "You had better start your treatment journey with patience.",
            optionB = "It’s nothing serious. Can’t you see we are working around the clock here?",
            optionC = "Just relax. It’s quite likely that these symptoms will disappear on their own.",
            optionD = "You might want to consider alternative medicine, such as reiki, for a quick cure.",
            optionE = "You should rest, drink plenty of fluids, and keep warm to recover soon.",
            correctOption = "E",
            explanation = "Hafif soğuk algınlığı teşhisi koyduğunuz hastaya doktor olarak tavsiye: 'Dinlenmeli, bol sıvı tüketmeli ve çabuk iyileşmek için sıcak kalmalısınız' (E).",
            illustrationEmoji = "🩺"
        ),
        // Q63 - Situational
        Grade8TestQuestion(
            id = "th3_t13_q63",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = """You have a sister who frequently suffers from chronic back pain. You have read an article about how tai chi can help alleviate physical discomfort through gentle movements and controlled breathing. You want to encourage her to try it as a potential solution. So you say: ----""",
            optionA = "You should do weight training instead of tai chi because it strengthens the back.",
            optionB = "Tai chi is boring, but maybe it will distract you from thinking about your back pain.",
            optionC = "Tai chi might be a waste of time, but you might want to give it a try anyway.",
            optionD = "I heard that tai chi can help with back pain, so why don’t you try it?",
            optionE = "Back pain is just something you have to live with; tai chi won’t do any good.",
            correctOption = "D",
            explanation = "Kardeşinizi sırt ağrısı için tai chi yapmaya teşvik etmek için: 'Tai chi'nin sırt ağrısına iyi geldiğini duydum, neden denemiyorsun?' (D).",
            illustrationEmoji = "🧘"
        ),
        // Q64 - Situational
        Grade8TestQuestion(
            id = "th3_t13_q64",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = """You are having lunch with a colleague who seems visibly stressed and fatigued. When you ask him about it, he admits that he has been having trouble sleeping because of work pressures. You recently had a similar experience that you overcame with meditation, and you want to share this technique. So you say: ----""",
            optionA = "I used to feel the same way until I started meditation, which really helped me sleep better.",
            optionB = "You really shouldn’t let work stress get to you; you’re just overreacting.",
            optionC = "Why don’t you just call in sick and take a few days off until you feel better?",
            optionD = "You must seek professional help immediately if you can’t manage your stress.",
            optionE = "Have you tried working harder? Maybe that will help you forget about your problems.",
            correctOption = "A",
            explanation = "Kendi meditasyon deneyiminizi paylaşarak tavsiyede bulunmak için: 'Ben de daha iyi uyumama gerçekten yardımcı olan meditasyona başlayana kadar aynı şekilde hissediyordum' (A).",
            illustrationEmoji = "🍵"
        ),
        // Q65 - Paragraph completion
        Grade8TestQuestion(
            id = "th3_t13_q65",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """65. - 72. sorularda, parçada boş bırakılan yere uygun düşen cümleyi bulunuz.""",
            questionText = """Modern science has confirmed that excessive stress can weaken the immune system, leaving the body more vulnerable to diseases. However, natural methods like meditation and herbal remedies can strengthen the body’s defences. ---- Taking care of both the mind and the body is necessary for real wellness and good health.""",
            optionA = "These practices promote relaxation, which in turn boosts the body’s healing process.",
            optionB = "Many people mistakenly believe that stress only affects their mental state.",
            optionC = "Scientists continue to investigate the exact mechanisms of herbal medicine.",
            optionD = "Modern medicine often overlooks the power of traditional healing methods.",
            optionE = "It is important to find a balance between conventional and alternative medicine.",
            correctOption = "A",
            explanation = "Önceki cümle meditasyon ve bitkisel çözümler gibi doğal yöntemlerin vücut savunmasını güçlendirdiğini belirtir. A seçeneği 'Bu uygulamalar rahatlamayı teşvik eder ve bu da vücudun iyileşme sürecini hızlandırır' diyerek bunu doğrudan açıklar.",
            illustrationEmoji = "🌿"
        ),
        // Q66 - Paragraph completion
        Grade8TestQuestion(
            id = "th3_t13_q66",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """65. - 72. sorularda, parçada boş bırakılan yere uygun düşen cümleyi bulunuz.""",
            questionText = """Healthy fats, such as those found in avocados, nuts, and olive oil, are essential for brain function and cell health. They also help the body absorb important vitamins like A, D, E, and K. ---- However, it is essential to consume them in moderation because they are high in calories.""",
            optionA = "While some fats are harmful, healthy fats support heart health and reduce inflammation.",
            optionB = "People often avoid fats, believing they lead to weight gain and heart disease.",
            optionC = "Vitamins A and D can also be obtained through sunlight and supplements.",
            optionD = "The Mediterranean diet is famous for its high content of healthy fats.",
            optionE = "Processed foods usually contain trans fats that damage blood vessels.",
            correctOption = "A",
            explanation = "Sağlıklı yağların faydalarını anlatmaya devam eden ve ardından gelen 'Ancak kalorileri yüksek olduğu için ölçülü tüketilmelidir' uyarısıyla örtüşen cümle A'dır.",
            illustrationEmoji = "🥑"
        ),
        // Q67 - Paragraph completion
        Grade8TestQuestion(
            id = "th3_t13_q67",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """65. - 72. sorularda, parçada boş bırakılan yere uygun düşen cümleyi bulunuz.""",
            questionText = """Cupping therapy, an ancient alternative healing method, involves placing heated cups on the skin to create suction. This technique is believed to stimulate blood circulation and relieve muscle tension. Many athletes and celebrities use cupping therapy to recover from physical fatigue and injuries. ---- As a result, it should be performed by trained practitioners to prevent skin infections.""",
            optionA = "Some people prefer modern treatments over traditional therapies like cupping.",
            optionB = "The therapy has been used for centuries across different cultures, including China and Greece.",
            optionC = "It is gaining popularity in wellness centres and spas around the world.",
            optionD = "Despite its benefits, improper application can cause bruising and skin irritation.",
            optionE = "Scientific evidence supporting cupping therapy remains inconclusive.",
            correctOption = "D",
            explanation = "'As a result, it should be performed by trained practitioners to prevent skin infections' sonucuna bağlanan ifade, yanlış uygulamanın morarmalara ve cilt tahrişine yol açabileceğini belirten D seçeneğidir.",
            illustrationEmoji = "🩸"
        ),
        // Q68 - Paragraph completion
        Grade8TestQuestion(
            id = "th3_t13_q68",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """65. - 72. sorularda, parçada boş bırakılan yere uygun düşen cümleyi bulunuz.""",
            questionText = """Music therapy is increasingly recognised as an effective tool for improving mental health. Listening to calming music can lower stress hormones, reduce anxiety, and improve emotional well-being. ---- In hospitals, music is often used to soothe patients before and after medical procedures.""",
            optionA = "Different types of music have different effects on human psychology.",
            optionB = "It can also help relieve pain and induce a sense of relaxation.",
            optionC = "Classical music has been shown to boost cognitive performance.",
            optionD = "Therapists often encourage patients to write their own songs.",
            optionE = "Music is deeply connected to personal memories and emotions.",
            correctOption = "B",
            explanation = "Müziğin hastanelerde hastaları yatıştırmak için kullanılmasıyla bağlantılı olarak: 'Aynı zamanda ağrıyı hafifletmeye ve bir rahatlama hissi uyandırmaya da yardımcı olabilir' (B).",
            illustrationEmoji = "🎵"
        ),
        // Q69 - Paragraph completion
        Grade8TestQuestion(
            id = "th3_t13_q69",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """65. - 72. sorularda, parçada boş bırakılan yere uygun düşen cümleyi bulunuz.""",
            questionText = """Regular physical activity provides numerous health benefits, such as weight control and a reduced risk of chronic diseases. It also improves mood and cognitive function by releasing endorphins in the brain. ---- For this reason, experts recommend at least 150 minutes of moderate exercise per week.""",
            optionA = "Exercise should be combined with a healthy diet for optimal results.",
            optionB = "Different types of exercise offer unique benefits for the body.",
            optionC = "Even simple activities like brisk walking can make a big difference.",
            optionD = "Many people struggle to find time for exercise in their busy schedules.",
            optionE = "Consistency is key to experiencing the long-term benefits of exercise.",
            correctOption = "E",
            explanation = "Haftada en az 150 dakika orta düzey egzersiz önerilmesinin nedeni: 'Egzersizin uzun vadeli faydalarını deneyimlemek için süreklilik/tutarlılık anahtardır' (E).",
            illustrationEmoji = "🏃"
        ),
        // Q70 - Paragraph completion
        Grade8TestQuestion(
            id = "th3_t13_q70",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """65. - 72. sorularda, parçada boş bırakılan yere uygun düşen cümleyi bulunuz.""",
            questionText = """The human gut is home to trillions of bacteria, collectively known as the gut microbiome. These microorganisms play a crucial role in digestion, nutrient absorption, and immune function. ---- Emerging research also suggests a strong link between gut health and mental well-being, often called the “gut-brain axis.”""",
            optionA = "Probiotics can help restore the balance of beneficial bacteria.",
            optionB = "A poor diet can negatively affect the diversity of gut bacteria.",
            optionC = "They even produce essential vitamins, like vitamin K and some B vitamins.",
            optionD = "Antibiotics can disrupt the microbiome by killing good bacteria.",
            optionE = "Maintaining gut health is vital for preventing chronic illnesses.",
            correctOption = "C",
            explanation = "Bağırsak bakterilerinin sindirim, emilim ve bağışıklıktaki rolünün ardından ek bir fayda: 'Hatta K vitamini ve bazı B vitaminleri gibi temel vitaminleri üretirler' (C).",
            illustrationEmoji = "🦠"
        )
    )

    // ==========================================
    // TEST 14 (Questions 71 - 80)
    // Paragraph Completion & Translations
    // ==========================================
    val test14Questions = listOf(
        // Q71 - Paragraph completion
        Grade8TestQuestion(
            id = "th3_t14_q71",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """65. - 72. sorularda, parçada boş bırakılan yere uygun düşen cümleyi bulunuz.""",
            questionText = """Meditation is an ancient practice that has gained widespread popularity in modern times. It involves focusing the mind and eliminating distracting thoughts to achieve a state of inner calm. ---- Studies have shown that regular meditation can lower blood pressure and improve emotional health.""",
            optionA = "There are many different styles of meditation, including mindfulness and transcendental meditation.",
            optionB = "Many people meditate in the morning to start their day with a clear mind.",
            optionC = "It is not only beneficial for mental clarity but also has tangible physical health benefits.",
            optionD = "Anyone can practice meditation regardless of their age or physical condition.",
            optionE = "Some businesses now offer meditation sessions to help employees manage workplace stress.",
            correctOption = "C",
            explanation = "Sonraki cümle tansiyonu düşürme gibi fiziksel faydaları saydığı için: 'Yalnızca zihinsel berraklık için yararlı olmakla kalmaz, aynı zamanda somut fiziksel sağlık yararlarına da sahiptir' (C).",
            illustrationEmoji = "🧘"
        ),
        // Q72 - Paragraph completion
        Grade8TestQuestion(
            id = "th3_t14_q72",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """65. - 72. sorularda, parçada boş bırakılan yere uygun düşen cümleyi bulunuz.""",
            questionText = """Adequate hydration is essential for maintaining optimal bodily functions. Water helps regulate body temperature, lubricates joints, and transports nutrients to cells. ---- Therefore, health authorities generally advise drinking at least eight glasses of water daily.""",
            optionA = "Dehydration can lead to fatigue, headaches, and impaired cognitive performance.",
            optionB = "Thirst is not always a reliable indicator of the body’s need for water.",
            optionC = "Beverages like tea and coffee can also contribute to daily fluid intake.",
            optionD = "People who exercise intensely may need to consume electrolyte-rich drinks.",
            optionE = "Fruits and vegetables with high water content can also help maintain hydration.",
            correctOption = "A",
            explanation = "Günde en az sekiz bardak su içilmesinin önerilme sebebi yetersiz su tüketiminin zararlarıdır: 'Susuz kalma yorgunluğa, baş ağrılarına ve zihinsel performansın bozulmasına yol açabilir' (A).",
            illustrationEmoji = "💧"
        ),
        // Q73 - EN to TR
        Grade8TestQuestion(
            id = "th3_t14_q73",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.""",
            questionText = """Although some people believe that holistic therapies can replace conventional medicine, experts emphasise that they are most effective when used together.""",
            optionA = "Bazı insanlar bütüncül terapilerin geleneksel tıbbın yerini alabileceğine inansa da uzmanlar bunların birlikte kullanıldıklarında en etkili olduklarını vurgulamaktadır.",
            optionB = "Bütüncül terapilerin geleneksel tıbbın yerini alabileceğine inanan insanlar olsa da uzmanlara göre bu yöntemler sadece birlikte uygulandığında işe yarar.",
            optionC = "Uzmanlar, bütüncül terapilerin tek başına yetersiz olduğunu ve geleneksel tıpla birlikte uygulanmasının daha etkili olduğunu belirtmektedir.",
            optionD = "Bütüncül terapiler ve geleneksel tıp birlikte uygulandığında en iyi sonucu verir ancak bazı insanlar bunların birbirinin yerine geçebileceğini düşünür.",
            optionE = "Bazı insanların inandığının aksine uzmanlar, bütüncül terapilerin geleneksel tıbbın yerini almaması ve onunla birlikte kullanılması gerektiğini savunur.",
            correctOption = "A",
            explanation = "'Although some people believe...' = 'Bazı insanlar bütüncül terapilerin geleneksel tıbbın yerini alabileceğine inansa da', 'experts emphasise that they are most effective when used together' = 'uzmanlar bunların birlikte kullanıldıklarında en etkili olduklarını vurgulamaktadır' (A).",
            illustrationEmoji = "🔄"
        ),
        // Q74 - EN to TR
        Grade8TestQuestion(
            id = "th3_t14_q74",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.""",
            questionText = """Spending time in nature not only reduces stress levels but also enhances overall well-being by encouraging physical activity.""",
            optionA = "Doğada vakit geçirmek hem fiziksel aktiviteyi teşvik eder hem de stres seviyelerini azaltarak genel refahı artırır.",
            optionB = "Doğada zaman geçirmek sadece stres seviyelerini azaltmakla kalmaz, aynı zamanda fiziksel aktiviteyi teşvik ederek genel refahı da artırır.",
            optionC = "Stres seviyelerini azaltmak ve genel refahı artırmak isteyenler doğada vakit geçirerek fiziksel aktivite yapmalıdır.",
            optionD = "Fiziksel aktiviteyi teşvik eden doğada vakit geçirme eylemi, stres seviyelerini azaltırken genel refahı da destekler.",
            optionE = "Doğada bulunmak, stres seviyelerini azaltmanın yanı sıra genel refahı iyileştirmek için fiziksel aktiviteyi de zorunlu kılar.",
            correctOption = "B",
            explanation = "'not only ... but also ...' kalıbı 'sadece ... kalmaz, aynı zamanda ...' şeklinde B seçeneğinde eksiksiz ve tam karşılanmıştır.",
            illustrationEmoji = "🌲"
        ),
        // Q75 - EN to TR
        Grade8TestQuestion(
            id = "th3_t14_q75",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.""",
            questionText = """Chronic sleep deprivation can lead to serious health problems, including cardiovascular diseases, weakened immunity, and metabolic disorders.""",
            optionA = "Kalp damar hastalıkları, zayıflamış bağışıklık ve metabolik bozukluklar gibi ciddi sağlık sorunlarının temel sebebi kronik uykusuzluktur.",
            optionB = "Kronik uyku yoksunluğu çeken kişilerde kalp damar hastalıkları, bağışıklık zayıflaması ve metabolik bozukluklar sık görülür.",
            optionC = "Kronik uyku yoksunluğu; kalp damar hastalıkları, zayıflamış bağışıklık ve metabolik bozukluklar dâhil olmak üzere ciddi sağlık sorunlarına yol açabilir.",
            optionD = "Uykusuzluğun kronikleşmesi durumunda bağışıklık zayıflar, kalp damar hastalıkları ortaya çıkar ve metabolik bozukluklar yaşanır.",
            optionE = "Kalp damar hastalıkları, metabolik bozukluklar ve bağışıklık sisteminin çökmesi, uzun süreli uykusuzluğun en ciddi sonuçlarıdır.",
            correctOption = "C",
            explanation = "'including cardiovascular diseases, weakened immunity, and metabolic disorders' = 'kalp damar hastalıkları, zayıflamış bağışıklık ve metabolik bozukluklar dâhil olmak üzere ciddi sağlık sorunlarına yol açabilir' (C).",
            illustrationEmoji = "🛌"
        ),
        // Q76 - EN to TR
        Grade8TestQuestion(
            id = "th3_t14_q76",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.""",
            questionText = """Herbal teas, which have been consumed for medicinal purposes for thousands of years, continue to be popular remedies for various ailments today.""",
            optionA = "Binlerce yıldır tıbbi amaçlarla tüketilen bitki çayları, günümüzde de çeşitli rahatsızlıklar için popüler şifa kaynakları olmaya devam etmektedir.",
            optionB = "Çeşitli rahatsızlıklar için popüler olan bitki çayları, aslında binlerce yıl öncesinden beri tedavi amacıyla tüketilmektedir.",
            optionC = "Bitki çayları binlerce yıldır tıbbi amaçlarla kullanıldığı için günümüzde de birçok hastalığa karşı popülerliğini korumaktadır.",
            optionD = "Günümüzde çeşitli hastalıkların tedavisinde popüler olan bitki çaylarının tıbbi amaçlarla tüketimi binlerce yıl öncesine dayanır.",
            optionE = "Binlerce yıllık bir geçmişe sahip olan bitki çayları, bugün de insanlar tarafından çeşitli rahatsızlıkları iyileştirmek için tüketilmektedir.",
            correctOption = "A",
            explanation = "'which have been consumed for medicinal purposes for thousands of years' sıfat cümleciği ve 'continue to be popular remedies for various ailments today' yüklemi tam olarak A seçeneğinde verilmiştir.",
            illustrationEmoji = "🍵"
        ),
        // Q77 - TR to EN
        Grade8TestQuestion(
            id = "th3_t14_q77",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.""",
            questionText = """Düzenli olarak meditasyon yapan bireyler, zor durumlarla karşılaştıklarında stres seviyelerini daha iyi yönetebilirler.""",
            optionA = "Individuals who practice meditation regularly can manage their stress levels better when faced with difficult situations.",
            optionB = "Facing difficult situations becomes easier for individuals if they make meditation a daily habit.",
            optionC = "People who meditate regularly are unlikely to experience stress even in the most challenging conditions.",
            optionD = "Meditation is an effective tool that helps individuals reduce their stress when they encounter tough times.",
            optionE = "Managing stress levels in difficult situations requires individuals to practice meditation consistently.",
            correctOption = "A",
            explanation = "'Düzenli olarak meditasyon yapan bireyler' = 'Individuals who practice meditation regularly', 'can manage their stress levels better when faced with difficult situations' = 'zor durumlarla karşılaştıklarında stres seviyelerini daha iyi yönetebilirler' (A).",
            illustrationEmoji = "🧘"
        ),
        // Q78 - TR to EN
        Grade8TestQuestion(
            id = "th3_t14_q78",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.""",
            questionText = """Yeterli miktarda su içmek, cildin nem dengesini korumasına ve toksinlerin vücuttan atılmasına yardımcı olur.""",
            optionA = "Drinking an adequate amount of water helps the skin maintain its moisture balance and remove toxins from the body.",
            optionB = "To keep the skin hydrated and free of toxins, people should make sure to drink enough water every day.",
            optionC = "Water is vital for human health because it prevents dry skin and facilitates the elimination of harmful toxins.",
            optionD = "When sufficient water is consumed, the skin retains moisture and the body eliminates toxins more easily.",
            optionE = "Maintaining the skin’s moisture balance and flushing out toxins depends largely on sufficient fluid intake.",
            correctOption = "A",
            explanation = "'Drinking an adequate amount of water' = 'Yeterli miktarda su içmek', 'helps the skin maintain its moisture balance and remove toxins from the body' = 'cildin nem dengesini korumasına ve toksinlerin vücuttan atılmasına yardımcı olur' (A).",
            illustrationEmoji = "💧"
        ),
        // Q79 - TR to EN
        Grade8TestQuestion(
            id = "th3_t14_q79",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.""",
            questionText = """Akupunktur, vücuttaki enerji akışını dengeleyerek ağrıyı hafifletmeyi amaçlayan geleneksel bir Çin tıbbı yöntemidir.""",
            optionA = "Acupuncture is a traditional Chinese medicine method that aims to relieve pain by balancing the flow of energy in the body.",
            optionB = "Traditional Chinese medicine uses acupuncture to restore energy balance and eliminate chronic pain.",
            optionC = "The main purpose of acupuncture, an ancient Chinese therapy, is to reduce pain through energy channels.",
            optionD = "By stimulating specific energy points, acupuncture has become an effective way to treat bodily pain in China.",
            optionE = "Acupuncture is known worldwide as a traditional healing technique that balances energy to treat illnesses.",
            correctOption = "A",
            explanation = "'Acupuncture is a traditional Chinese medicine method that aims to relieve pain by balancing the flow of energy in the body' doğrudan ve tam çeviridir (A).",
            illustrationEmoji = "📍"
        ),
        // Q80 - TR to EN
        Grade8TestQuestion(
            id = "th3_t14_q80",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.""",
            questionText = """Aromaterapi, stresi azaltmak ve uyku kalitesini artırmak için bitkilerden elde edilen uçucu yağları kullanan bir tedavi şeklidir.""",
            optionA = "Aromatherapy is a form of treatment that uses essential oils extracted from plants to reduce stress and improve sleep quality.",
            optionB = "Using essential oils from aromatic plants, aromatherapy primarily aims to help people sleep better and relax.",
            optionC = "People often turn to aromatherapy, a plant-based therapy, when they want to lower stress and enhance their sleep.",
            optionD = "Essential oils obtained from various plants can be used in aromatherapy to combat anxiety and insomnia.",
            optionE = "Aromatherapy is regarded as an effective treatment method that relies on natural oils to promote relaxation.",
            correctOption = "A",
            explanation = "'Aromatherapy is a form of treatment that uses essential oils extracted from plants to reduce stress and improve sleep quality' Türkçe cümlenin birebir karşılığıdır (A).",
            illustrationEmoji = "🌸"
        )
    )

    // ==========================================
    // TEST 15 (Questions 81 - 90)
    // Irrelevant Sentence & Grammar
    // ==========================================
    val test15Questions = listOf(
        // Q81 - Irrelevant sentence
        Grade8TestQuestion(
            id = "th3_t15_q81",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.""",
            questionText = """(I) Physical activity plays a vital role in maintaining cardiovascular health and weight management. (II) Engaging in regular exercise strengthens the heart and improves circulation. (III) Many modern fitness tracking devices can monitor heart rate and step counts accurately. (IV) It also helps lower blood pressure and reduce the risk of developing diabetes. (V) In addition, people who stay active often experience improved moods and better sleep patterns.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Parça fiziksel aktivitenin kalp ve beden sağlığına doğrudan biyolojik faydalarını anlatırken, III numaralı cümle fitness takip cihazlarından bahsederek akışı bozar.",
            illustrationEmoji = "❤️"
        ),
        // Q82 - Irrelevant sentence
        Grade8TestQuestion(
            id = "th3_t15_q82",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.""",
            questionText = """(I) Chamomile tea has been used for centuries as a natural remedy to promote relaxation and sleep. (II) It contains antioxidants that bind to certain receptors in the brain, reducing insomnia and anxiety. (III) Drinking a warm cup before bedtime can soothe the nervous system and encourage deeper rest. (IV) Some people prefer adding honey or lemon to adjust its mild, floral flavour. (V) Regular consumption may also offer digestive benefits by reducing mild stomach cramps.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "Parça papatya çayının tıbbi/biyolojik sağlık yararları ve uyku üzerindeki sakinleştirici etkilerini ele almaktadır. IV numaralı cümle ise tat tercihlerinden (bal ve limon ekleme) bahsederek konunun odağını dağıtır.",
            illustrationEmoji = "🌼"
        ),
        // Q83 - Irrelevant sentence
        Grade8TestQuestion(
            id = "th3_t15_q83",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.""",
            questionText = """(I) Adequate sleep is crucial for cognitive function, emotional stability, and immune health. (II) During deep sleep, the brain consolidates memories and clears away toxic waste products. (III) Chronic lack of sleep has been linked to a higher risk of depression and memory deficits. (IV) Blue light emitted by smartphones and laptops can disrupt the natural circadian rhythm. (V) Ensuring consistent seven to eight hours of rest helps the body regenerate and heal.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "Parça yeterli uykunun beyin ve beden için önemini açıklamaktadır. IV numaralı cümle telefon ekranlarının mavi ışığına geçerek uyku hijyeni detayına dalar ve akışı bozar.",
            illustrationEmoji = "🌙"
        ),
        // Q84 - Irrelevant sentence
        Grade8TestQuestion(
            id = "th3_t15_q84",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.""",
            questionText = """(I) Yoga unites physical postures, breath control, and meditation to foster overall well-being. (II) Practising yoga regularly can improve flexibility, balance, and muscle strength. (III) High-end yoga mats and athletic apparel have become trendy in fashion industries. (IV) It also teaches individuals how to manage stress through controlled breathing exercises. (V) Over time, practitioners report feeling more grounded, calm, and mentally focused.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Parça yoganın zihinsel ve fiziksel faydalarından bahsederken, III numaralı cümle yoga matları ve kıyafet modasından bahsederek anlam bütünlüğünü bozar.",
            illustrationEmoji = "🧘"
        ),
        // Q85 - Irrelevant sentence
        Grade8TestQuestion(
            id = "th3_t15_q85",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.""",
            questionText = """(I) A balanced diet rich in whole foods provides the necessary nutrients for cellular repair and vitality. (II) Fresh vegetables, fruits, and whole grains supply vitamins, minerals, and dietary fibre. (III) Fast food advertisements frequently target young audiences on social media platforms. (IV) These nutrient-dense foods strengthen the immune system and support digestive efficiency. (V) Consequently, wholesome nutrition is a cornerstone of long-term health and disease prevention.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Metin dengeli beslenmenin ve taze gıdaların sağlık yararlarını işler. III numaralı cümle fast food reklamlarının gençleri hedef almasından bahsederek akışı bozar.",
            illustrationEmoji = "🥗"
        ),
        // Q86 - Irrelevant sentence
        Grade8TestQuestion(
            id = "th3_t15_q86",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.""",
            questionText = """(I) Spending time in green spaces, often called forest bathing, has demonstrated noticeable health advantages. (II) Walking among trees can decrease cortisol levels and alleviate feelings of mental exhaustion. (III) National parks often charge entrance fees to help preserve biodiversity and fund maintenance. (IV) Inhaling airborne chemicals released by plants, known as phytoncides, can enhance immune cell activity. (V) Thus, connecting with nature serves as an accessible therapy for modern urban lifestyle stress.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Orman banyosunun ve doğada olmanın sağlığa terapötik etkileri anlatılırken, III numaralı cümle milli park giriş ücretlerinden bahsederek anlam akışını bozar.",
            illustrationEmoji = "🌲"
        ),
        // Q87 - Irrelevant sentence
        Grade8TestQuestion(
            id = "th3_t15_q87",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.""",
            questionText = """(I) Hydration plays a critical role in regulating body temperature and eliminating bodily waste products. (II) Drinking sufficient water keeps joints lubricated and maintains supple, radiant skin. (III) Sports drinks often contain artificial food dyes and elevated amounts of refined sugar. (IV) Mild dehydration can result in decreased concentration, lethargy, and recurrent headaches. (V) Making water the primary beverage throughout the day is fundamental to sustaining peak performance.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Vücudun su ihtiyacı ve hidrasyonun faydaları anlatılırken, III numaralı cümle sporcu içeceklerindeki yapay boyalara ve şekere değinerek ana konudan sapar.",
            illustrationEmoji = "💧"
        ),
        // Q88 - Irrelevant sentence
        Grade8TestQuestion(
            id = "th3_t15_q88",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.""",
            questionText = """(I) Mindfulness involves cultivating present-moment awareness without judging one's thoughts or emotional reactions. (II) Practitioners learn to observe stress triggers with curiosity rather than anxiety. (III) Over time, this emotional regulation fosters greater resilience against everyday pressures. (IV) Subscription-based mobile wellness applications generate billions in annual revenue. (V) By quieting mental chatter, mindfulness encourages peace of mind and improves cognitive focus.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "Bilinçli farkındalık (mindfulness) pratiğinin zihinsel ve duygusal etkileri anlatılırken, IV numaralı cümle mobil uygulamaların gelirlerinden bahsederek akışı bozar.",
            illustrationEmoji = "🧘"
        ),
        // Q89 - Grammar / Correlative Conjunctions
        Grade8TestQuestion(
            id = "th3_t15_q89",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """89. - 90. sorularda, cümlede boş bırakılan yerlere uygun düşen sözcük veya ifadeyi bulunuz.""",
            questionText = """The newly opened wellness resort offers ---- therapeutic thermal spring baths ---- guided meditation classes for its guests.""",
            optionA = "neither / nor",
            optionB = "both / and",
            optionC = "whether / or",
            optionD = "such / that",
            optionE = "so / as",
            correctOption = "B",
            explanation = "Resort misafirlerine hem termal banyolar hem de rehberli meditasyon dersleri sunmaktadır: 'both ... and ...' yapısı uygundur (B).",
            illustrationEmoji = "♨️"
        ),
        // Q90 - Grammar / Correlative Conjunctions
        Grade8TestQuestion(
            id = "th3_t15_q90",
            unitTitle = "Theme 3: Wellness & Healing",
            promptText = """89. - 90. sorularda, cümlede boş bırakılan yerlere uygun düşen sözcük veya ifadeyi bulunuz.""",
            questionText = """Ushuaia is a city in the extreme south of Argentina, ---- close to the Antarctic ---- it is bitterly cold for much of the year.""",
            optionA = "such / that",
            optionB = "as / as",
            optionC = "the more / the more",
            optionD = "either / or",
            optionE = "so / that",
            correctOption = "E",
            explanation = "'so + sıfat (close to the Antarctic) + that + cümle' yapısı sonuç bildirir: Antarktika'ya o kadar yakın ki, yılın büyük bölümünde dondurucu derecede soğuktur (E).",
            illustrationEmoji = "❄️"
        )
    )
}
