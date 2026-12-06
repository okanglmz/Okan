package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * Extra test questions for Theme 7: Individuals and Society (Batch 2: Tests 6, 7, 8).
 * Contains Questions 31-60:
 * - Test 6: Reading Comprehension (Questions 31 - 40)
 * - Test 7: Dialogue Completion & Restatement (Questions 41 - 50)
 * - Test 8: Restatement & Situations (Questions 51 - 60)
 */
object Theme7ExtraTestsPart2 {

    private const val PASSAGE_STORYTELLING = """Long before the written word, storytelling was the primary means of preserving history, teaching lessons, and entertaining one another. It enabled communities to pass down knowledge and traditions from one generation to the next and helped shape the collective identity of a group. Myths, legends, and folktales that not only explained the mysteries of the natural world but also offered guidance on how to handle life’s challenges were shared through the enduring practice of oral tradition. Even with the advent of writing, storytelling has remained a powerful tool for connecting people and conserving cultural heritage. Today, it keeps developing and employing various mediums such as books, films, social media, and podcasts, thereby keeping audiences around the world entertained, educated, and inspired. Consequently, storytelling will continue to be a vital aspect of human culture and adapt to new technologies in the future."""

    private const val PASSAGE_CHILD_RIGHTS = """Mustafa Kemal Atatürk, the founder of the Republic of Türkiye, says, “Children are the assurance of our future. It is all our human duty to raise today’s children as tomorrow’s adults.” He stresses the responsibility that all humanity shares in protecting children. With the same goal, the international agreement, the United Nations Convention on the Rights of the Child (UNCRC), provides legal protection for all children. It grants every child a set of rights, such as the right to life, development, and protection from all forms of harm and abuse. It also prohibits the authorities from denying children access to quality education and healthcare due to their gender, race, or socioeconomic status. Moreover, the treaty requires them to remove all barriers that prevent disabled children from being independent and community-engaged. It is vital that individuals and authorities worldwide promote and protect all these rights to establish fair and equal societies."""

    private const val PASSAGE_FASHION = """Fashion holds significance for individuals on multiple levels, serving as a means of self-expression and cultural reflection. Through clothing choices, people convey their personality, mood, identity, creativity, and unique style. It also mirrors cultural values and societal norms, providing individuals with a platform to interpret the world. Beyond these, the fashion industry drives economic growth and is valued at around $2.5 trillion globally. However, it is also the world’s second-largest polluter, accounting for 10% of global carbon emissions and a considerable portion of water pollution. Therefore, individuals should remain mindful of its environmental impact. While the fashion sector is still far from being eco-friendly today, pressure from a new generation of conscious consumers worldwide suggests a promising opportunity to follow a more sustainable path forward."""

    private const val PASSAGE_GENDER_ROLES = """Gender roles in societies are deeply rooted in cultural, historical, and social contexts. Traditionally, many societies have established distinct roles and expectations for men and women, often based on biological differences as well as societal norms. For example, men have frequently been viewed as the primary breadwinners and decision-makers, while women have often been seen as responsible for domestic duties and caregiving. However, these traditional roles are increasingly changing as societies become more fair and recognise the importance of equal opportunities for both genders. More individuals are embracing modern paths and sharing responsibilities more equitably within households. These changes are gradually reshaping societal perceptions and expectations around gender roles. All in all, as societies continue to evolve and adopt equality, this transformation represents a significant step towards fostering equitable communities."""

    // =========================================================================
    // Test 6 (Questions 31 - 40): Reading Comprehension
    // =========================================================================
    val test6Questions = listOf(
        Grade8TestQuestion(
            id = "th7_t6_q31",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_STORYTELLING,
            questionText = "31. The author’s primary purpose is to ----.",
            optionA = "compare the art of storytelling to other forms of communication",
            optionB = "discuss the pros and cons of storytelling with modern technology",
            optionC = "introduce the various methods of storytelling in different cultures",
            optionD = "inform readers about the emergence and significance of storytelling",
            optionE = "predict the future of storytelling and its possible effect on communities",
            correctOption = "D",
            explanation = "Parçanın bütününde hikaye anlatıcılığının ortaya çıkışı ve toplumlar için taşıdığı hayati önem anlatılmaktadır. Yazarın temel amacı okuyucuları bu konuda bilgilendirmektir (D seçeneği).",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "th7_t6_q32",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_CHILD_RIGHTS,
            questionText = "32. According to the passage, which of the following is true about the United Nations Convention on the Rights of the Child?",
            optionA = "The most effective way to protect the rights in the contract is the collective efforts of individuals in society.",
            optionB = "Exclusion of financially disadvantaged children from medical services by those in power violates the treaty.",
            optionC = "Atatürk’s perspective on the protection of children conflicts with the rights guaranteed by the convention.",
            optionD = "The agreement, approved by many countries, protects children only from some types of harm.",
            optionE = "The convention gives greater priority to the protection of the fundamental rights of children in certain regions.",
            correctOption = "B",
            explanation = "Parçada sözleşmenin yetkililerin sosyoekonomik durum nedeniyle çocukların sağlık hizmetine erişimini reddetmesini yasakladığı belirtilmektedir (prohibits the authorities from denying children access to healthcare due to socioeconomic status). Dolayısıyla maddi durumu yetersiz çocukların sağlık hizmetinden mahrum bırakılması sözleşmeyi ihlal eder (B seçeneği).",
            illustrationEmoji = "📜"
        ),
        Grade8TestQuestion(
            id = "th7_t6_q33",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_CHILD_RIGHTS,
            questionText = "33. One can understand from the passage that ----.",
            optionA = "the treaty fails to establish a legal basis that guarantees children the right to receive a quality education",
            optionB = "racial stereotypes are the biggest obstacles to creating equal opportunities for children’s development",
            optionC = "it is compulsory for authorities to help disabled children become self-reliant and integrated into society",
            optionD = "the content of the contract consists only of rights for the development of disadvantaged children",
            optionE = "the agreement gives greater responsibility to authorities in some countries to protect children’s rights",
            correctOption = "C",
            explanation = "Metinde sözleşmenin yetkililere engelli çocukların bağımsız ve topluma katılımcı olmalarını engelleyen tüm bariyerleri kaldırma zorunluluğu getirdiği ('the treaty requires them to remove all barriers that prevent disabled children from being independent and community-engaged') ifade edilmektedir. C seçeneği bunu doğrular.",
            illustrationEmoji = "♿"
        ),
        Grade8TestQuestion(
            id = "th7_t6_q34",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_CHILD_RIGHTS,
            questionText = "34. What is the passage mainly about?",
            optionA = "Legal consequences for violating the UN Convention on the Rights of the Child",
            optionB = "The viewpoint of Mustafa Kemal Atatürk on raising and protecting children",
            optionC = "The role of the UN Convention on the Rights of the Child in creating fair societies",
            optionD = "Responsibilities assigned to authorities for child protection by the UNCRC",
            optionE = "The aim and content of the United Nations Convention on the Rights of the Child",
            correctOption = "E",
            explanation = "Metin, Atatürk'ün sözüyle başlayarak BM Çocuk Hakları Sözleşmesi'nin genel amacını (çocukları korumak) ve içeriğini (yaşam, gelişim, eğitim, sağlık ve engelli hakları) ana hatlarıyla tanıtmaktadır. En kapsamlı ana fikir E seçeneğidir.",
            illustrationEmoji = "👶"
        ),
        Grade8TestQuestion(
            id = "th7_t6_q35",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_FASHION,
            questionText = "35. According to the passage, which of the following is not a role served by fashion?",
            optionA = "Means of self-reflection",
            optionB = "A space for creativity",
            optionC = "A platform to interpret the world",
            optionD = "A sign of economic power",
            optionE = "A reflection of values",
            correctOption = "D",
            explanation = "Parçada modanın kendini ifade etme (self-expression/self-reflection), yaratıcılık (creativity), dünyayı yorumlama platformu (platform to interpret the world) ve kültürel değerlerin yansıması (mirrors cultural values) olduğu belirtilmiştir. Ancak bireyler için ekonomik gücün göstergesi olduğuna dair bir rol sayılmamıştır (D seçeneği).",
            illustrationEmoji = "👗"
        ),
        Grade8TestQuestion(
            id = "th7_t6_q36",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_FASHION,
            questionText = "36. It is clearly stated in the passage that ----.",
            optionA = "we can always understand people’s values by looking at their outfits",
            optionB = "one’s clothes almost always have cultural and historical influences",
            optionC = "the fashion industry provides job opportunities for millions of people",
            optionD = "the fashion industry is just behind the oil industry in environmental impact",
            optionE = "the fashion industry is responsible for a significant amount of water pollution",
            correctOption = "E",
            explanation = "Parçada moda sektörünün 'accounting for 10% of global carbon emissions and a considerable portion of water pollution' (önemli miktarda su kirliliğinden sorumlu olduğu) açıkça belirtilmiştir (E seçeneği).",
            illustrationEmoji = "🌊"
        ),
        Grade8TestQuestion(
            id = "th7_t6_q37",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_FASHION,
            questionText = "37. What is the writer’s attitude towards the future of the fashion industry?",
            optionA = "Hopeful",
            optionB = "Pessimistic",
            optionC = "Sceptical",
            optionD = "Concerned",
            optionE = "Sarcastic",
            correctOption = "A",
            explanation = "Parçanın son cümlesindeki 'suggests a promising opportunity to follow a more sustainable path forward' (daha sürdürülebilir bir yol izlemek için umut verici bir fırsat sunmaktadır) ifadesi yazarın geleceğe dair umutlu (Hopeful) bir tutuma sahip olduğunu gösterir.",
            illustrationEmoji = "🌱"
        ),
        Grade8TestQuestion(
            id = "th7_t6_q38",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_GENDER_ROLES,
            questionText = "38. According to the passage, in many societies, men ----.",
            optionA = "have historically been viewed as primary caregivers as well as managers of household affairs",
            optionB = "are encouraged to pursue their own roles, challenging societal expectations",
            optionC = "are often marginalised and excluded from participating in important societal roles",
            optionD = "have been assigned to provide their families with financial support and make important choices",
            optionE = "face increasing pressure to meet fixed standards of masculinity which are based on cultural norms",
            correctOption = "D",
            explanation = "Parçada geleneksel olarak erkeklerin 'primary breadwinners and decision-makers' (ailenin geçimini sağlayan birincil kişiler ve karar alıcılar) olarak görüldüğü belirtilmiştir. D seçeneğindeki 'provide financial support and make important choices' ifadesi bu cümlenin doğrudan karşılığıdır.",
            illustrationEmoji = "👔"
        ),
        Grade8TestQuestion(
            id = "th7_t6_q39",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_GENDER_ROLES,
            questionText = "39. It is understood from the passage that conventional gender roles in societies ----.",
            optionA = "are undergoing a transformation with the increasing awareness of equality between men and women",
            optionB = "are solely determined by inherent biological differences between males and females",
            optionC = "are universally applicable across all cultures and communities, unaffected by cultural contexts",
            optionD = "are well-established and resistant to change, reflecting long-standing cultural norms and expectations",
            optionE = "limit the opportunities for employment by establishing specific occupations for women in the business world",
            correctOption = "A",
            explanation = "Parçada toplumların daha adil hale gelmesi ve cinsiyetler arası eşit fırsatların öneminin fark edilmesiyle geleneksel rollerin giderek değiştiği ('traditional roles are increasingly changing... transformation represents a significant step towards fostering equitable communities') vurgulanmaktadır (A seçeneği).",
            illustrationEmoji = "⚖️"
        ),
        Grade8TestQuestion(
            id = "th7_t6_q40",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_GENDER_ROLES,
            questionText = "40. Which of the following could be the best title for the passage?",
            optionA = "Gender Equality Problems in Modern Societies",
            optionB = "Gender Norms in Traditional Societies",
            optionC = "The Dynamics of Traditional Gender Roles",
            optionD = "Historical Perspectives on Gender Expectations",
            optionE = "Evolution of Gender Roles in Modern Societies",
            correctOption = "E",
            explanation = "Parça geleneksel rollerden başlayıp günümüzde eşitlik bilinciyle cinsiyet rollerinin nasıl değiştiğini ve dönüştüğünü ele almaktadır. En uygun başlık 'Evolution of Gender Roles in Modern Societies' (Modern Toplumlarda Cinsiyet Rollerinin Evrimi) olacaktır (E seçeneği).",
            illustrationEmoji = "🔄"
        )
    )

    // =========================================================================
    // Test 7 (Questions 41 - 50): Dialogue Completion & Restatement
    // =========================================================================
    val test7Questions = listOf(
        Grade8TestQuestion(
            id = "th7_t7_q41",
            unitTitle = "Theme 7: Society & Community",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.

Jackson:
– Do you know anything about the new community garden project?
Katty:
– Yes, I do! I’ve actually been thinking about joining. It seems like a fantastic opportunity to connect with our neighbours and contribute to our community.
Jackson:
– ----
Katty:
– Absolutely! It’s inspiring to see everyone come together for a common cause. Count me in! Let’s sign up together.""",
            questionText = "41. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "I couldn’t agree more! Collaborating on a project like this strengthens our bonds and brings us together.",
            optionB = "I think it’s great that they’re organising something like this for the community, but it’s just not my thing.",
            optionC = "I’ve been so caught up with work lately that I haven’t had the chance to explore community projects.",
            optionD = "While I appreciate the intention behind it, I’m not really convinced about the whole gardening idea.",
            optionE = "It’s not that I’m opposed to the idea, but I’ve had some bad experiences with similar initiatives.",
            correctOption = "A",
            explanation = "Katty'nin 'Absolutely! It’s inspiring to see everyone come together... Count me in! Let’s sign up together' cevabı, Jackson'ın projeye tamamen katıldığını ve bağları güçlendireceğini söylediği A seçeneğiyle tam bir uyum içindedir.",
            illustrationEmoji = "🌻"
        ),
        Grade8TestQuestion(
            id = "th7_t7_q42",
            unitTitle = "Theme 7: Society & Community",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.

Margaret:
– Have you noticed any changes in the way we care for elderly family members compared to the past?
Joe:
– Yeah, I think there have been some significant changes. Nowadays, there are more options available, like home care services and assisted living facilities.
Margaret:
– ----
Joe:
– It’s a bit of both, I think. While there are more choices available, understanding them and making decisions can be overwhelming.""",
            questionText = "42. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "You’re right. Do you believe these changes have affected the quality of care for elderly family members?",
            optionB = "I see your point, but what do you think are the main factors contributing to these changes in elder care?",
            optionC = "Have you considered the potential impact of cultural attitudes on elderly family members?",
            optionD = "Do you think the increased availability of elder care options has impacted family dynamics and relationships?",
            optionE = "Agreed. But do you think these changes have made elder care easier or more confusing?",
            correctOption = "E",
            explanation = "Joe'nun 'It’s a bit of both, I think' (Sanırım her ikisinden de biraz var) diyerek hem seçeneklerin artmasını hem de karar vermenin bunaltıcı olmasını açıklaması, Margaret'in iki uçlu bir soru sorduğunu gösterir: E seçeneğindeki 'made elder care easier or more confusing?'.",
            illustrationEmoji = "👵"
        ),
        Grade8TestQuestion(
            id = "th7_t7_q43",
            unitTitle = "Theme 7: Society & Community",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.

Mia:
– Did you see that article about the rise of online work? Apparently, a lot more people are working remotely these days.
Steve:
– Yeah, it’s interesting to see more companies are adopting remote work opportunities. Hoping mine does too.
Mia:
– ----
Steve:
– True, but I think we could balance it with occasional office visits for meetings or team activities.""",
            questionText = "43. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "If I were you, I’d be concerned about its effect on productivity. Being at home has too many distractions.",
            optionB = "Really? Don’t you think you would miss the social aspect of working in an office environment?",
            optionC = "You’re right, Steve. Maybe remote work is the future! Offices are a thing of the past, aren’t they?",
            optionD = "Don’t you fear that being out of sight could mean being overlooked for promotions and career growth?",
            optionE = "Isn’t remote work actually healthier? No more coping with crowded office spaces or lengthy commutes!",
            correctOption = "B",
            explanation = "Steve'in 'Doğru, ama bunu toplantılar veya takım etkinlikleri için ara sıra ofise giderek dengeleyebiliriz' yanıtı, Mia'nın ofis ortamındaki sosyal yönü özleyip özlemeyeceğini sorduğu B seçeneğine doğrudan bir cevaptır.",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "th7_t7_q44",
            unitTitle = "Theme 7: Society & Community",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.

Emily:
– I think social media has substantially changed the way we communicate with each other.
Alex:
– Yeah, although we can contact one another more often, our interactions have become more virtual and less in-person.
Emily:
– ----
Alex:
– I agree. While social media connects us globally, it also impairs our ability to form authentic and face-to-face communication.""",
            questionText = "44. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "Absolutely! In my opinion, social media has made communication easier and more convenient.",
            optionB = "To be honest, I haven’t really thought about it. I try to avoid spending too much time on social media.",
            optionC = "Exactly! It’s like a paradox. We’re more connected than ever but also more distant in some ways.",
            optionD = "Well, social media offers a platform for sharing experiences, yet it also promotes a culture of comparison.",
            optionE = "In fact, I’ve read about studies showing the negative effects of social media on interpersonal relationships.",
            correctOption = "C",
            explanation = "Alex'in 'Katılıyorum. Sosyal medya bizi küresel olarak bağlarken, samimi ve yüz yüze iletişim kurma becerimizi de zayıflatıyor' onayı, Emily'nin paradoksu ifade ettiği C seçeneğine ('her zamankinden daha fazla bağlıyız ama bir bakıma daha da uzağız') tam uyar.",
            illustrationEmoji = "📲"
        ),
        Grade8TestQuestion(
            id = "th7_t7_q45",
            unitTitle = "Theme 7: Society & Community",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.

Arthur:
– Cities seem to be growing rapidly, but I’m not sure that’s all good news. What do you think?
Juliet:
– Expanding and modernising sounds good, but I think urbanisation has pros and cons.
Arthur:
– What do you mean?
Juliet:
– ----
Arthur:
– That’s true. It’s a double-edged sword.""",
            questionText = "45. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "I’m not entirely sure, but I think urbanisation is universally beneficial without any downsides.",
            optionB = "The increased social and economic opportunities in cities are definitely a positive aspect.",
            optionC = "It contributes to the loss of green spaces and natural habitats, impacting biodiversity.",
            optionD = "I don’t want to leave the city, as it provides social networks through various activities.",
            optionE = "It brings social and economic growth, but it also creates challenges like congestion and pollution.",
            correctOption = "E",
            explanation = "Arthur'un 'Doğru. İki ucu keskin bir kılıç' (It’s a double-edged sword) diyerek onaylaması, Juliet'in hem olumlu hem olumsuz yönleri açıkladığı E seçeneğine ('Sosyal ve ekonomik büyüme getiriyor, ancak aynı zamanda trafik sıkışıklığı ve kirlilik gibi zorluklar da yaratıyor') tam uyar.",
            illustrationEmoji = "🏙️"
        ),
        Grade8TestQuestion(
            id = "th7_t7_q46",
            unitTitle = "Theme 7: Society & Community",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.

Ruth:
– I feel so insecure about my appearance lately. It seems like everyone looks perfect except for me.
Jane:
– There’s this idea of what beauty should be like in society, and trust me, it’s nonsense. Why else do you think it changes across cultures and time periods?
Ruth:
– ----
Jane:
– No, honey. It is in the eye of the beholder, and it comes from within.""",
            questionText = "46. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "I agree that it is subjective, but don’t you think there are still certain standards?",
            optionB = "They say your uniqueness is what makes you truly beautiful. Do you agree?",
            optionC = "Kindness, compassion, and other inner qualities are what truly make someone beautiful, aren’t they?",
            optionD = "It makes me wonder, though, if there’s such a thing as universal beauty or if it’s completely subjective.",
            optionE = "That’s a great point. It’s like beauty is a reflection of the values and ideals of a particular time and place.",
            correctOption = "A",
            explanation = "Jane'in 'Hayır tatlım. Güzellik bakanın gözündedir ve içeriden gelir' cevabı, Ruth'un yine de belirli standartlar olup olmadığını sorduğu A seçeneğine ('don’t you think there are still certain standards?') verilmiş doğrudan bir yanıttır.",
            illustrationEmoji = "💄"
        ),
        Grade8TestQuestion(
            id = "th7_t7_q47",
            unitTitle = "Theme 7: Society & Community",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.

Lily:
– Recently, I’ve watched several documentaries on different tribes around the world.
Erin:
– Are there any specific tribes that have caught your attention more than others?
Lily:
– Yes, the Maasai tribe and its rituals are quite interesting, especially the Eunoto ceremony.
Erin:
– ----
Lily:
– It’s more than just the competition, you know? For them, it’s a rite of passage that marks their transition into warriors.""",
            questionText = "47. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "Do you mean the one with the jumping contest? Yes, it’s fascinating. Guys jump over thorn bushes like nothing!",
            optionB = "I’ve never heard of that before. Could you tell me more about its significance?",
            optionC = "What exactly takes place during it? Do dance competitions or other kinds of events happen?",
            optionD = "Do they conduct traditional dances and wear brightly coloured clothes at the ceremony?",
            optionE = "Oh, I think I’ve heard of that. Isn’t it the ceremony where young men dance around a fire?",
            correctOption = "A",
            explanation = "Lily'nin 'Biliyorsun, bu sadece yarışmadan ibaret değil; onlar için savaşçı olmaya geçişi simgeleyen bir erginlenme töreni' cevabı, Erin'in zıplama yarışmasından bahsettiği A seçeneğiyle doğrudan bağlantılıdır.",
            illustrationEmoji = "🏹"
        ),
        Grade8TestQuestion(
            id = "th7_t7_q48",
            unitTitle = "Theme 7: Society & Community",
            promptText = """41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.

Jade:
– School isn’t just for the young any more, right?
Ruby:
– Yes, education is a lifelong journey. It’s about gaining knowledge and skills all through life.
Jade:
– ----
Ruby:
– Indeed, but it’s not just formal education; it includes online courses and even workshops.
Jade:
– Thanks! It really has broadened my perspective.""",
            questionText = "48. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "Does lifelong learning mean I can take up any kind of study or skill that I want?",
            optionB = "Should I focus on learning things that are related to my work, or can it be anything?",
            optionC = "What about people who have retired? Can they also continue learning new things?",
            optionD = "Is this lifelong learning the same as going to night school or something different?",
            optionE = "People talk about studying outside of school. Do you mean that by lifelong learning?",
            correctOption = "D",
            explanation = "Ruby'nin 'Aynen öyle, ama sadece örgün eğitimden ibaret değil; çevrimiçi kursları ve atölyeleri de içeriyor' açıklaması, Jade'in gece okuluna gitmek gibi örgün bir örneği sorduğu D seçeneği ile tam uyuşur.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th7_t7_q49",
            unitTitle = "Theme 7: Society & Community",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "49. ‘People without strong social relationships are at a much higher risk for various diseases compared to those with powerful social ties.’",
            optionA = "Individuals who lack social connections have a reduced risk of many types of illnesses compared to those with strong social bonds.",
            optionB = "A lot of different diseases are less likely to happen to individuals who do not have solid social relationships than to people who do.",
            optionC = "People having robust social bonds are at a far lower risk for diverse disorders than the ones who lack solid social connections.",
            optionD = "Without strong social relationships, there is a greater likelihood for some individuals to suffer from certain types of diseases.",
            optionE = "Compared to people with weaker social ties, the ones possessing robust social connections are at increased risk of various disorders.",
            correctOption = "C",
            explanation = "Orijinal cümle: 'Güçlü sosyal ilişkileri olmayan insanlar, güçlü sosyal bağları olanlara kıyasla çeşitli hastalıklara yakalanma konusunda çok daha yüksek risk altındadır.' C seçeneği ('Güçlü sosyal bağları olan insanlar, sağlam sosyal ilişkileri olmayanlara göre çeşitli rahatsızlıklar için çok daha düşük risk altındadır') anlamı ters açıdan birebir ve eksiksiz yeniden ifade eder.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "th7_t7_q50",
            unitTitle = "Theme 7: Society & Community",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "50. ‘Enhancing societies with various kinds of customs is not the only contribution of cultural diversity; it promotes tolerance between people as well.’",
            optionA = "Diversity of cultures not only enhances communities with traditions but also promotes tolerance between people.",
            optionB = "In addition to fostering mutual understanding, cultural diversity also enriches communities with a variety of traditions.",
            optionC = "Fostering mutual tolerance and enriching societies with different customs are among the major benefits of cultural diversity.",
            optionD = "Apart from enriching societies with different types of traditions, cultural diversity also enhances the understanding of tolerance.",
            optionE = "Thanks to the diversity of cultures, communities are enriched with customs, and understanding of people is fostered mutually.",
            correctOption = "A",
            explanation = "Orijinal cümledeki 'is not the only contribution... as well' yapısı, A seçeneğindeki 'not only... but also...' kalıbıyla birebir aynı anlamı verir.",
            illustrationEmoji = "🌍"
        )
    )

    // =========================================================================
    // Test 8 (Questions 51 - 60): Restatement & Situations
    // =========================================================================
    val test8Questions = listOf(
        Grade8TestQuestion(
            id = "th7_t8_q51",
            unitTitle = "Theme 7: Society & Community",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "51. ‘Starting an exchange programme is a wonderful experience, yet overcoming cultural differences and language barriers can be challenging at times.’",
            optionA = "When you participate in a cultural exchange programme, one of the most common challenges you face is the language barrier.",
            optionB = "Despite having obstacles at times, exchange programmes are thrilling adventures that promise to teach you about new cultures and languages.",
            optionC = "Though embarking on an exchange programme is an amazing experience, sometimes it can be hard to get past linguistic and cultural obstacles.",
            optionD = "Some may be hesitant to begin an exchange programme because overcoming cultural differences and language barriers can be difficult at times.",
            optionE = "Once you begin a cultural exchange programme, you will have an incredible opportunity to overcome language barriers.",
            correctOption = "C",
            explanation = "Orijinal cümledeki 'Starting an exchange programme is a wonderful experience, yet...' yapısı, C seçeneğinde 'Though embarking on an exchange programme is an amazing experience, sometimes it can be hard to get past linguistic and cultural obstacles' şeklinde 'though' bağlacıyla eşanlamlı olarak mükemmel aktarılmıştır.",
            illustrationEmoji = "✈️"
        ),
        Grade8TestQuestion(
            id = "th7_t8_q52",
            unitTitle = "Theme 7: Society & Community",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "52. ‘When individuals feel a strong sense of belonging, they are more likely to contribute positively to their community.’",
            optionA = "Only when individuals make generous contributions can they feel a sense of belonging in their community.",
            optionB = "A strong sense of belonging is the only factor that makes individuals serve their society positively.",
            optionC = "Individuals who contribute enormously to their community are more likely to feel a strong sense of belonging.",
            optionD = "Helping the people in a community greatly is one way for individuals to feel a strong sense of belonging.",
            optionE = "People show a greater tendency to serve their society favourably once a powerful sense of belonging is felt.",
            correctOption = "E",
            explanation = "'more likely to contribute positively' = 'show a greater tendency to serve favourably', 'When individuals feel a strong sense of belonging' = 'once a powerful sense of belonging is felt'. E seçeneği anlamı eksiksiz karşılar.",
            illustrationEmoji = "🏡"
        ),
        Grade8TestQuestion(
            id = "th7_t8_q53",
            unitTitle = "Theme 7: Society & Community",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "53. ‘Social media improves communication but may also cause loneliness as individuals compare their lives to those of others.’",
            optionA = "Communication is facilitated by social media; however, people compare their lives with those of others, which leads to loneliness.",
            optionB = "People can talk to each other better on social media but can feel lonely when they compare their lives with those of others.",
            optionC = "While social media fosters interaction, people comparing their lives to others’ might feel lonely as a result.",
            optionD = "Since people compare their lives to others’, social media can make them feel alone, though it can also enhance relationships.",
            optionE = "Though it facilitates contact, social media also makes people feel alone if they compare their lives to those of others.",
            correctOption = "C",
            explanation = "'Social media improves communication but...' = 'While social media fosters interaction...', 'may also cause loneliness as individuals compare their lives...' = 'people comparing their lives to others’ might feel lonely as a result'. C seçeneği cümlenin tam ve en doğal karşılığıdır.",
            illustrationEmoji = "📱"
        ),
        Grade8TestQuestion(
            id = "th7_t8_q54",
            unitTitle = "Theme 7: Society & Community",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "54. ‘Individuals are more reluctant to help a victim when other people are present, often assuming someone else will get involved.’",
            optionA = "The likelihood of an individual helping a victim decreases when others are around, with the belief that someone else will help.",
            optionB = "In a crowd, individuals are generally more eager to help a person in need, expecting that someone else will appreciate it.",
            optionC = "When others are around, people are less eager to help a victim, as they wonder if someone else will step in or not.",
            optionD = "When they are alone, individuals typically hesitate to help a person in need and expect someone else to do it.",
            optionE = "In the company of others, individuals often prefer helping someone in need, assuming others will also support them.",
            correctOption = "A",
            explanation = "'Individuals are more reluctant to help... when other people are present' = 'The likelihood of an individual helping a victim decreases when others are around', 'assuming someone else will get involved' = 'with the belief that someone else will help' (Seyirci etkisi). A seçeneği tam karşılıktır.",
            illustrationEmoji = "👥"
        ),
        Grade8TestQuestion(
            id = "th7_t8_q55",
            unitTitle = "Theme 7: Society & Community",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "55. ‘Charitable organisations are able to deliver vital services to needy people thanks to the devotion of numerous volunteers.’",
            optionA = "The dedication of a large number of volunteers enables charities to provide essential services to those in need.",
            optionB = "Charities struggle to supply vital services to needy people, especially when certain volunteers do not show devotion to them.",
            optionC = "Without the dedication of volunteers, charity organisations are not capable of supplying necessary services to people in need.",
            optionD = "Charities can still provide essential services to needy people even when volunteers do not show devotion to them.",
            optionE = "Many dedicated volunteers can help charity organisations provide people with the necessary services.",
            correctOption = "A",
            explanation = "'thanks to the devotion of numerous volunteers' = 'The dedication of a large number of volunteers', 'are able to deliver vital services to needy people' = 'enables charities to provide essential services to those in need'. A seçeneği eşanlamlı ifadelerle tam örtüşür.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "th7_t8_q56",
            unitTitle = "Theme 7: Society & Community",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "56. ‘The ability to recognise and manage one’s own and others’ emotions is essential for fostering healthy societal interactions.’",
            optionA = "One significant part of having societal interactions is the recognition of one’s own emotions without projecting them onto others.",
            optionB = "Managing interactions in a society is necessary to be able to recognise and control the emotions of oneself and others.",
            optionC = "Besides one’s own emotions, the capacity to control and recognise other people’s emotions determines positive social interactions.",
            optionD = "To develop positive interactions within society, being able to understand and control emotions, both personal and others’, is necessary.",
            optionE = "For healthy societal interactions, people must have the ability to take control of others’ emotions and recognise their own.",
            correctOption = "D",
            explanation = "'essential for fostering healthy societal interactions' = 'To develop positive interactions within society... is necessary', 'ability to recognise and manage one’s own and others’ emotions' = 'being able to understand and control emotions, both personal and others’'. D seçeneği eksiksiz yeniden ifadedir.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "th7_t8_q57",
            unitTitle = "Theme 7: Society & Community",
            promptText = "57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "57. Your daughter has always been passionate about animals, and after much discussion, you finally agree to adopt a dog. She promises to shoulder the responsibility of caring for the pet. However, as the weeks pass, you notice that the excitement has worn off and the responsibilities are falling on you. So you say to express your disappointment: ----",
            optionA = "I appreciate your enthusiasm for getting a dog, and I trust you’ll take good care of it.",
            optionB = "I feel let-down that the responsibility for our dog has mostly fallen on me. Let’s revisit our agreement.",
            optionC = "It’s fine; I have some free time these days. I can help out with walks and feeding as well.",
            optionD = "I know it’s sometimes overwhelming to have a pet, but at least you can play with it.",
            optionE = "I’m tired of you not keeping your promises. I’m sorry, but I can’t care for the dog with all this running around.",
            correctOption = "B",
            explanation = "Kızınız köpeğin bakım sorumluluğunu üstleneceğine söz vermişti ancak sorumluluk size kaldı ve hayal kırıklığınızı ifade etmek istiyorsunuz ('express your disappointment'). B seçeneğindeki 'Köpeğimizin sorumluluğunun çoğunlukla bana kalmış olmasından dolayı hayal kırıklığına uğradım (feel let-down). Anlaşmamızı tekrar gözden geçirelim' sözü durumu tam olarak karşılar.",
            illustrationEmoji = "🐕"
        ),
        Grade8TestQuestion(
            id = "th7_t8_q58",
            unitTitle = "Theme 7: Society & Community",
            promptText = "57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "58. One of your friends is a working professional in her mid-thirties, and she has been considering returning to school to pursue a master’s degree in her field of interest. She is, however, burdened by the choice because she knows there will be challenges. You see the difficulties, but you want to motivate her by thinking about the benefits she will receive. So you say: ----",
            optionA = "It’s right to feel stressed about challenges. I’m just a little surprised that you think it is the right time.",
            optionB = "I know you’re worried about the homework, but have you considered the potential benefits?",
            optionC = "It’s normal to feel anxious about returning to school, but remember the sense of success and pride you’ll feel.",
            optionD = "I’m sure that there are alternative ways to improve your career without pursuing a master’s degree.",
            optionE = "Will it be worth it to spend your money and time on additional education to boost your career?",
            correctOption = "C",
            explanation = "Arkadaşınız yüksek lisans konusunda zorluklardan çekiniyor. Siz zorlukları kabul etmekle birlikte elde edeceği kazanımları düşünerek onu motive etmek istiyorsunuz ('motivate her by thinking about the benefits'). C seçeneğindeki 'Okula dönme konusunda endişeli hissetmen normal, ancak hissedeceğin başarı ve gurur duygusunu hatırla' sözü mükemmel bir motivasyondur.",
            illustrationEmoji = "🎓"
        ),
        Grade8TestQuestion(
            id = "th7_t8_q59",
            unitTitle = "Theme 7: Society & Community",
            promptText = "57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "59. You are about to graduate from high school and are planning to take a gap year before starting college. You want to travel and get some real-world experience, but your parents are concerned that a year away from academic life could lead to a lack of focus and change your goals. However, you are determined to take a break and try to convince them of its potential benefits to your future self. So you say: ----",
            optionA = "Everyone takes a gap year nowadays. It’s not like I’m going to miss out on anything important.",
            optionB = "It’ll help me become more self-confident, handle challenges, and make decisions on my own.",
            optionC = "I’ll just travel around and figure things out as I go. Who needs a plan anyway?",
            optionD = "I promise I’ll spend the whole year doing volunteer work in exotic locations. It’ll be amazing.",
            optionE = "I’ve already delayed my college acceptance, so it’s not like I have much of a choice.",
            correctOption = "B",
            explanation = "Ailenizi boş bir yıl geçirmenin (gap year) gelecekteki benliğinize sağlayacağı potansiyel faydalar konusunda ikna etmeye çalışıyorsunuz ('convince them of its potential benefits to your future self'). B seçeneği 'Daha özgüvenli olmama, zorluklarla başa çıkmama ve kendi kararlarımı vermeme yardımcı olacak' diyerek bu kişisel gelişim faydalarını doğrudan belirtir.",
            illustrationEmoji = "🌍"
        ),
        Grade8TestQuestion(
            id = "th7_t8_q60",
            unitTitle = "Theme 7: Society & Community",
            promptText = "57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "60. You are a university student sharing a flat with a friend. Your roommate is messy and almost never helps you out with the housework. One day, you specifically ask her to take out the garbage bags, and she agrees. After two days have passed, the bags are still on the kitchen floor. So, you say sarcastically: ----",
            optionA = "Seriously? I asked you to take out the garbage bags two days ago. Can you keep your word just for once?",
            optionB = "Fine, I’ll handle the garbage bags myself, like always. It’s not like I can rely on you for anything, anyway.",
            optionC = "I see your laundry is on a sightseeing tour of our flat. Maybe it’s time to give it a map or some directions.",
            optionD = "Hey, I noticed the garbage bags are still here. Can you please take them out when you have a moment?",
            optionE = "Oh, look, the garbage bags are enjoying their stay. I guess they’re waiting for a farewell party to leave.",
            correctOption = "E",
            explanation = "Çöp poşetlerini çıkarmayan ev arkadaşınıza alaycı / kinayeli ('sarcastically') bir şekilde hitap etmeniz istenmektedir. E seçeneğindeki 'Ooo bak, çöp poşetleri buradaki konaklamalarının tadını çıkarıyor. Sanırım gitmek için bir veda partisi bekliyorlar' cümlesi tam bir kinaye (sarcasm) örneğidir.",
            illustrationEmoji = "🗑️"
        )
    )
}
