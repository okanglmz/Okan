package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch19 contains Batch 19 of official YKS/YDT past exam questions.
 * - Test 55: Questions 27 - 36 (2023-2025 YDT Paragraf Tamamlama IV)
 * - Test 56: Questions 37 - 45 & 1 (2025-2026 YDT Paragraf Tamamlama V & 2018 YDT İngilizce - Türkçe Çeviri I)
 */
object YksPastExamsBatch19 {

    private const val PARAGRAPH_PROMPT = "Boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz."
    private const val TRANSLATION_EN_TR_PROMPT = "Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz."

    // --- TEST 55: 2023-2025 YDT Paragraf Tamamlama IV (Sorular 27 - 36) ---
    val test55Questions: List<Grade8TestQuestion> = listOf(
        // Paragraph 27: Adolescence appearance embarrassment other opinions (2023-YDT Soru 27)
        Grade8TestQuestion(
            id = "yks_p_t55_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 55 (2023-2025 YDT Paragraf Tamamlama IV)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Adolescence is an exciting time. It is also a time that can be very confusing. Boys and girls become much more interested in each other. ---- In fact, during adolescence, most boys and girls care a lot about what other adolescents think of them. They may also be very concerned with how they fit into their world. Often adolescents choose to spend time with their friends rather than with their families.\n\n27. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2023-YDT)",
            optionA = "When it is time, boys grow facial hair, develop stronger muscles, and their voices deepen.",
            optionB = "At the same time, they may worry about their appearance, and they are sometimes easily embarrassed.",
            optionC = "As adolescents grow emotionally, they begin to take on new responsibilities and gain new freedoms.",
            optionD = "The fact that they act and think more independently mean that they are on their way to becoming adults.",
            optionE = "Another change in the body during adolescence is the development of the reproductive system.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Paragrafta ergenliğin kafa karıştırıcı bir dönem olduğu ve gençlerin birbirleriyle daha çok ilgilenmeye başladığı anlatıldıktan sonra; boşluğun devamında akranlarının kendileri hakkında ne düşündüğünü çok önemsedikleri (\"In fact, during adolescence, most boys and girls care a lot about what other adolescents think of them\") vurgulanmaktadır. Boşluğa görünüşlerinden endişe ettiklerini ve kolayca utandıklarını belirten B seçeneği (\"At the same time, they may worry about their appearance, and they are sometimes easily embarrassed.\") anlam akışını kusursuz tamamlar.",
            illustrationEmoji = "🧑‍🤝‍🧑"
        ),

        // Paragraph 28: Acne extra oil and dead cells clogging pores (2023-YDT Soru 28)
        Grade8TestQuestion(
            id = "yks_p_t55_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 55 (2023-2025 YDT Paragraf Tamamlama IV)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Most teenagers and some adults experience a skin condition called acne. It is caused by changes inside the body which occur naturally as a boy or girl reaches puberty, or matures. At that time the body produces more of chemicals called hormones. Some of those hormones speed up the skin’s production of oil. ---- As the oil gland under a blocked pore makes more oil, the pore swells up to form a pimple.\n\n28. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2023-YDT)",
            optionA = "However, there are treatments for clearing up acne and ways of preventing acne from getting worse.",
            optionB = "There is very little a person can do to prevent acne aside from washing the skin with a mild soap.",
            optionC = "The extra oil dumps together with dead skin cells to clog pores, or tiny openings in the skin.",
            optionD = "Some cases of acne are very mild and go away without leaving any signs or scars.",
            optionE = "Acne lesions are commonly known as pimples and they occur especially on the face and neck.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Paragrafta ergenlikle birlikte hormonların yağ üretimini hızlandırdığı belirtilmiştir. Boşluktan hemen sonraki cümlede ise \"Tıkanmış bir gözeneğin (blocked pore) altındaki yağ bezi daha fazla yağ ürettikçe gözenek şişer ve sivilceye dönüşür\" denilmektedir. Dolayısıyla boşluğa bu tıkanmanın nasıl gerçekleştiğini açıklayan C seçeneği (\"The extra oil dumps together with dead skin cells to clog pores, or tiny openings in the skin.\" - Fazla yağ ölü deri hücreleriyle birleşerek gözenekleri tıkar) gelmelidir.",
            illustrationEmoji = "🧴"
        ),

        // Paragraph 29: African musical instruments invaders introducing new ones (2023-YDT Soru 29)
        Grade8TestQuestion(
            id = "yks_p_t55_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 55 (2023-2025 YDT Paragraf Tamamlama IV)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Wall paintings in ancient Egyptian tombs show that the people of Africa have made and played musical instruments for thousands of years. ---- Arabs brought musical instruments and styles that became part of the culture of North Africa, the western savannah, and the eastern coast. European colonial armies and missionaries introduced Western instruments such as brass horns. Urban musicians of modern Africa have adopted Western electric instruments – guitar, bass, and synthesiser – to create exciting new music. Yet from the dance halls to the rural farmlands, many musicians still play the traditional instruments of Africa.\n\n29. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2023-YDT)",
            optionA = "Over the centuries, the many invaders of Africa introduced new instruments.",
            optionB = "The knowledge of crafting musical instruments has been passed on to younger generations by the elderly.",
            optionC = "A key feature of African music is when instruments are played together.",
            optionD = "African musicians have a long tradition of inventing and making small handheld instruments.",
            optionE = "Most traditional musicians use their instruments to create the distinctive sounds of African music.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Boşluktan sonraki cümlelerde sırasıyla Arapların yeni enstrüman ve stiller getirdiği, ardından Avrupalı sömürge ordularının nefesli borular gibi Batı enstrümanlarını tanıttığı açıklanmaktadır. Bu örneklerin genel çatı cümlesi, yüzyıllar boyunca Afrika'ya gelen istilacıların yeni enstrümanlar getirdiğini ifade eden A seçeneğidir (\"Over the centuries, the many invaders of Africa introduced new instruments.\").",
            illustrationEmoji = "🪘"
        ),

        // Paragraph 30: Psychology predicting behaviour depression varies (2023-YDT Soru 30)
        Grade8TestQuestion(
            id = "yks_p_t55_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 55 (2023-2025 YDT Paragraf Tamamlama IV)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "A major goal of psychology is to predict behaviour by understanding its causes. Making predictions is difficult in part because people vary and respond differently in different situations. Individual differences are the variations among people on physical or psychological dimensions. ---- Some people experience major negative events, such as severe physical injuries or the loss of significant others, without experiencing much depression, whereas other people experience severe depression for no apparent reason.\n\n30. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2023-YDT)",
            optionA = "For instance, although many people experience some symptoms of depression in their lives, the experience varies dramatically among people.",
            optionB = "Other important individual differences include intelligence, self-esteem, anxiety, aggression, and conformity.",
            optionC = "Because of the many individual variables that influence behaviour, it is impossible to predict who will become aggressive at school or at work.",
            optionD = "Likewise, people who go through similar painful experiences tend to show common patterns of behaviour.",
            optionE = "Another reason why it is easy to predict behaviour is that almost all human behaviour is determined by a combination of many factors.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Paragrafta bireysel farklılıklar (individual differences) kavramı tanıtıldıktan sonra, boşluğun devamında bazı insanların ağır travmalara rağmen depresyona girmediği, bazılarınınsa ortada belirgin bir neden yokken ağır depresyon yaşadığı örneği verilmiştir. Bu örneğe zemin hazırlayan cümle, depresyon deneyiminin insanlar arasında çarpıcı biçimde farklılık gösterdiğini belirten A seçeneğidir (\"For instance, although many people experience some symptoms of depression in their lives, the experience varies dramatically among people.\").",
            illustrationEmoji = "🧠"
        ),

        // Paragraph 31: Television reading skills antisocial and physical worries (2024-YDT Soru 31)
        Grade8TestQuestion(
            id = "yks_p_t55_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 55 (2023-2025 YDT Paragraf Tamamlama IV)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Children’s fascination with television has concerned researchers and parents ever since the medium was introduced. Much of the debate has been focused on the effects of media violence, which has resulted in much analysis by psychologists and sociologists. ---- Other worries have been about children’s physical condition, such as too little exercise or the effect of radiation from the screen on the brain or eyes.\n\n31. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2024-YDT)",
            optionA = "At the end of the 20th century, however, there was a belief that television could be used for enhancing children’s cognitive skills.",
            optionB = "Therefore, unequal distribution of technological resources in the world has created significant differences in children’s social development over the last decades.",
            optionC = "Sometimes, television addiction has been compared to other kinds of addiction children are likely to develop, such as candies and toys.",
            optionD = "Television has also been blamed for causing negative effects on reading skills, and some claim that spending too much time in front of the television makes children antisocial.",
            optionE = "There are a variety of programs promoting prosocial behaviour, such as solving conflicts without violence or strengthening children’s self-confidence.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Parçada televizyonun yol açtığı kaygılardan (şiddet) bahsedilmiş; boşluktan sonra da \"Other worries have been about children’s physical condition...\" (Diğer endişeler çocukların fiziksel durumu hakkında olmuştur) denilmiştir. Boşluğa şiddet dışında okuma becerileri ve antisosyallik gibi başka olumsuz etkilerden ve endişelerden bahseden D seçeneği (\"Television has also been blamed for causing negative effects on reading skills, and some claim that spending too much time in front of the television makes children antisocial.\") getirilmelidir.",
            illustrationEmoji = "📺"
        ),

        // Paragraph 32: Water transporting molecules inside cells (2024-YDT Soru 32)
        Grade8TestQuestion(
            id = "yks_p_t55_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 55 (2023-2025 YDT Paragraf Tamamlama IV)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Our bodies contain a large amount of water, typically between 50 and 70 percent of our total body mass. The majority of this is in the approximately 30 trillion cells that make up the body, while the rest is in fluids such as the blood. ---- This transport role is more obvious, for example, when carrying material around the bloodstream. It also lubricates, dissolves valuable chemicals, and acts as a shock absorber for organs, so it is hard to find a part of the body where water does not play a role — even bones are around one-third water.\n\n32. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2024-YDT)",
            optionA = "We have so much water in our bodies, which prevents the cells from collapsing.",
            optionB = "We generally need about two litres (eight glasses) of water a day for hydration.",
            optionC = "In our cells, water acts as a medium for various molecules to get from place to place.",
            optionD = "We need to consume enough water in order to ensure adequate blood flow through our bodies.",
            optionE = "Water supports the functioning of our vital organs, made up of millions of cells.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Boşluktan hemen sonra gelen cümlede \"This transport role is more obvious, for example, when carrying material around the bloodstream.\" (Bu taşıma rolü, örneğin kan dolaşımında madde taşırken daha belirgindir) denilmektedir. 'This transport role' (Bu taşıma rolü) ifadesinin atıfta bulunduğu cümle, hücrelerimizde suyun moleküllerin bir yerden bir yere taşınmasında ortam görevi gördüğünü söyleyen C seçeneğidir (\"In our cells, water acts as a medium for various molecules to get from place to place.\").",
            illustrationEmoji = "💧"
        ),

        // Paragraph 33: Tribes language vs geography as determinant (2024-YDT Soru 33)
        Grade8TestQuestion(
            id = "yks_p_t55_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 55 (2023-2025 YDT Paragraf Tamamlama IV)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Much can be learned about the early histories of tribes by studying their languages. It can be discovered, for example, that two tribes might have been one group in earlier times and then divided before Europeans came to the Americas. ---- Even if tribes spoke similar languages, they would have different ways of life if they lived in different environments. People on the plains would live differently than woodland people, for instance, whether they spoke the same language or not.\n\n33. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2024-YDT)",
            optionA = "Yet in studying some cultures, geography is usually seen to be more of a determinant factor than language.",
            optionB = "They may have left their villages to track herds of buffalo and deer, as deemed necessary for their survival.",
            optionC = "In the case where tribes of the same language family lived in the same environment, it is convenient to study them together.",
            optionD = "Because of varying lifestyles and different histories, many tribes are listed according to their individual names.",
            optionE = "In general, some tribes were friendly with the French and often fought as their allies against the British.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Paragrafın ilk bölümünde dillerin kabileler hakkında çok şey öğrettiği söylenmiş, boşluktan sonra ise aynı dili konuşsalar bile farklı çevrelerde yaşayan kabilelerin farklı yaşam biçimleri olduğu ve coğrafyanın önemi vurgulanmıştır. Bu tezat geçişi sağlayan cümle A seçeneğindeki \"Yet in studying some cultures, geography is usually seen to be more of a determinant factor than language.\" (Yine de bazı kültürleri incelerken coğrafya genellikle dilden daha belirleyici bir faktör olarak görülür) ifadesidir.",
            illustrationEmoji = "🏕️"
        ),

        // Paragraph 34: Computers mimics human intelligence threat (2024-YDT Soru 34)
        Grade8TestQuestion(
            id = "yks_p_t55_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 55 (2023-2025 YDT Paragraf Tamamlama IV)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Some people fear that while computers relieve humans of repetitive tasks, they may also ‘deskill’ workers who forget how to do such tasks by hand. Others suggest that having to cope with computers while working adds extra stress, raises expectations of promptness, and requires ongoing retraining of workers. ---- What is worse, as people depend more on computers, they become more vulnerable to system failure. If the world’s computers should fail all at once, economic and social chaos might occur.\n\n34. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2024-YDT)",
            optionA = "Massachusetts Institute of Technology brings together experts from many fields to design neural networks that simulate the human brain to build smaller and faster machines.",
            optionB = "International associations have also played important roles in the development of computing theory, practice, and standards.",
            optionC = "Because computing makes it possible to combine pictures and sounds, computers can be used for multimedia-based interactions in the business environment.",
            optionD = "To add, computer systems programmed to mimic humans’ sophisticated performances have fuelled concerns about the potential threat of computers becoming more intelligent than humans.",
            optionE = "Hackers, who explore aspects of computers that designers could not have foreseen, have their own way of looking at and talking about computers.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Parçada bilgisayarların yarattığı olumsuzluklar ve kaygılar sıralanmakta; boşluktan sonra da 'What is worse...' (Daha da kötüsü...) denilerek bu kaygılar zirveye taşınmaktadır. Boşluğa bilgisayarlarla ilgili bir diğer büyük endişeyi (\"To add, computer systems programmed to mimic humans’ sophisticated performances have fuelled concerns...\") ekleyen D seçeneği gelmelidir.",
            illustrationEmoji = "💻"
        ),

        // Paragraph 35: Parental firmness clear rules expectations (2024-YDT Soru 35)
        Grade8TestQuestion(
            id = "yks_p_t55_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 55 (2023-2025 YDT Paragraf Tamamlama IV)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Firmness refers to the degree and consistency of limits that parents impose on their child’s behaviour. Firm parents clearly articulate the rules they expect their child to follow, and they make demands on the child to behave in a mature and responsible fashion. ---- In contrast, parents who are more tolerant have few rules for their child’s behaviour or have rules but enforce them inconsistently. In the absence of clear rules, children come to feel that it is impossible to know what is, or what is not, acceptable behaviour.\n\n35. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2024-YDT)",
            optionA = "Children raised in this way know what their parents expect of them and understand that there are consequences for violating their expectations.",
            optionB = "Some parents are reluctant to be firm because they do not want to make their children feel controlled or pressured.",
            optionC = "There is no point in having expectations if your child is confused about how he or she will fulfil them.",
            optionD = "Naturally, specific rules and expectations set by parents should change as their child matures and displays an increasing capacity for self-control.",
            optionE = "Children of all ages need limits, but these should gradually become relaxed as children show they can impose limits on themselves.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Paragrafın ilk bölümünde kararlı/net ebeveynlerin çocuklarına kuralları açıkça anlattığı söylenmiştir. Boşluktan sonra ise 'In contrast' (Buna karşılık) denilerek kuralsız veya tutarsız ebeveynlerin çocuklarının neyin kabul edilebilir olduğunu bilemediği anlatılmıştır. Dolayısıyla boşluğa kararlı ebeveynlerin yetiştirdiği çocukların durumunu özetleyen A seçeneği (\"Children raised in this way know what their parents expect of them and understand that there are consequences for violating their expectations.\") gelmelidir.",
            illustrationEmoji = "👨‍👩‍👧"
        ),

        // Paragraph 36: Media characters role models wishful identification (2025-YDT Soru 36)
        Grade8TestQuestion(
            id = "yks_p_t55_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 55 (2023-2025 YDT Paragraf Tamamlama IV)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Research confirms that media characters whose personal attributes and behaviours are perceived favourably are generally liked more. Viewers also tend to be more attracted to characters who are similar to themselves. Perception of similarity is enhanced by shared characteristics like ethnicity and age, but it may also be influenced by other factors such as personality traits, beliefs, and experiences. ---- Viewers are attracted to such individuals, but rather than feeling similar, they often view them as role models. The desire to be like another individual is referred to as ‘wishful identification’. This process is promoted during media exposure by the tendency to identify with or share the perspective of a media character.\n\n36. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2025-YDT)",
            optionA = "Physical attributes, such as hairstyle, body shape, or manner of dress, can be utilised by media creators to convey certain impressions quickly.",
            optionB = "Young viewers rely heavily on appearance when they are evaluating others, but older ones rely to a greater extent on less visually salient cues such as personality.",
            optionC = "Furthermore, many media characters are extremely good-looking, unusually talented, or highly successful in their endeavours.",
            optionD = "Viewers’ perceptions may also change over time as they learn more about the background, personality, and emotional make-up of media characters.",
            optionE = "In general, the positive or negative consequences experienced by media characters may be more important than their social behaviour in shaping viewers’ thoughts.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Boşluktan sonraki cümlede \"İzleyiciler bu tür kişilere (such individuals) ilgi duyarlar, ancak benzer hissetmek yerine onları genellikle rol model olarak görürler\" denilmektedir. 'Such individuals' (Bu tür bireyler) ifadesi, C seçeneğinde tanımlanan son derece çekici, olağanüstü yetenekli veya başarılı karakterlere (\"Furthermore, many media characters are extremely good-looking, unusually talented, or highly successful in their endeavours.\") atıfta bulunmaktadır.",
            illustrationEmoji = "⭐"
        )
    )

    // --- TEST 56: 2025-2026 YDT Paragraf Tamamlama V & 2018 YDT İngilizce - Türkçe Çeviri I (Sorular 37 - 45 & 1) ---
    val test56Questions: List<Grade8TestQuestion> = listOf(
        // Paragraph 37: Globalisation controversial concept optimists vs pessimists (2025-YDT Soru 37)
        Grade8TestQuestion(
            id = "yks_p_t56_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 56 (2025-2026 Paragraf V & 2018 Çeviri I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Globalisation is not a single process. While economic globalisation refers to such things as the global dominance of transnational corporations and global finance, political globalisation refers to the growth of international organisations and global social movements. Globalisation is also a cultural process, exemplified by the growth of global consumption cultures, migration, and transnational identities. ---- There are globalisation optimists who suggest that a borderless world has increased human potential, but others are more pessimistic about globalisation, claiming that a globalised world is integrated but not harmonious as local perspectives are devalued.\n\n37. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2025-YDT)",
            optionA = "Thus, globalisation of consumption is equated with Americanization, an argument reinforced by the number of prominent global brands with corporate headquarters in the USA.",
            optionB = "Moreover, with an unparalleled level of transnational interdependence, the world has shrunk to a ‘global village’ of telecommunications.",
            optionC = "In other words, the circulation of practices, ideas, and institutional forms around the world is a central aspect of global culture.",
            optionD = "However, the implications and significance of globalisation remain far from clear, making it a controversial sociological concept.",
            optionE = "As a result, new technologies have speeded up the flow of information, money, people, and goods across national borders, creating a world market with a global division of labour.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Parçada küreselleşmenin ekonomik, siyasi ve kültürel boyutları açıklandıktan sonra; boşluktan hemen sonra küreselleşme iyimserleri ile kötümserleri arasındaki tartışma aktarılmaktadır. Bu tartışmayı başlatan cümle D seçeneğindeki \"However, the implications and significance of globalisation remain far from clear, making it a controversial sociological concept.\" (Bununla birlikte küreselleşmenin sonuçları ve önemi belirsizliğini korumakta ve onu tartışmalı bir sosyolojik kavram haline getirmektedir) ifadesidir.",
            illustrationEmoji = "🌐"
        ),

        // Paragraph 38: Writers personal books eliciting reaction in readers (2025-YDT Soru 38)
        Grade8TestQuestion(
            id = "yks_p_t56_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 56 (2025-2026 Paragraf V & 2018 Çeviri I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Writers sometimes panic when they realise that the book they are writing is a lot more personal than they intended. It may not be strictly autobiographical in terms of dates, times, and names, but their innermost fears, shames, and longings could be making their way into the work. In one way, of course, this is great news. ---- If they do not open themselves up in this way, their words will not have much emotional weight.\n\n38. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2025-YDT)",
            optionA = "Most readers do not have interpretative abilities that help them infer whether a part of a story is true or made up.",
            optionB = "It should not be the writer’s experiences that readers are thinking about, it should be those of the characters.",
            optionC = "A critical issue that writers need to tackle is to forecast whether family members and friends will recognise themselves in the works.",
            optionD = "When such deep feelings are reflected in a work, it is more likely to elicit a strong reaction in readers.",
            optionE = "If someone asks where writers derive inspiration from, they always have the option to keep the truth to themselves.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Yazarın en derin korkularının ve duygularının esere yansımasının harika bir haber olduğu söylendikten sonra, boşluğun ardından \"Eğer kendilerini bu şekilde açmazlarsa, sözcüklerinin duygusal bir ağırlığı olmayacaktır\" denilmektedir. Boşluğa bu tür derin duyguların esere yansımasının okuyucuda güçlü bir tepki uyandırma olasılığını artıran D seçeneği (\"When such deep feelings are reflected in a work, it is more likely to elicit a strong reaction in readers.\") gelmelidir.",
            illustrationEmoji = "✍️"
        ),

        // Paragraph 39: School-based mental health programs preventing worsening (2025-YDT Soru 39)
        Grade8TestQuestion(
            id = "yks_p_t56_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 56 (2025-2026 Paragraf V & 2018 Çeviri I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "The impact of school-based mental health programs is broad and long-term. ---- This leads to increased productivity and economic development for society as a whole. In addition to supporting school-based programs, national development plans and education sector plans can improve education and development outcomes for vulnerable groups by supporting early childhood programs that address the cognitive, physical, and psycho-social development of children, as well as child-parent relationships.\n\n39. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2025-YDT)",
            optionA = "Schools should be aware of the adverse conditions that can affect children’s social skills, self-confidence, and relationships with adults.",
            optionB = "Early childhood interventions can be tailored for the needs of children as their mental and physical capacities are not equal.",
            optionC = "Schools without mental health programs may fail to detect and support children with particular mental conditions.",
            optionD = "Once children with mental health conditions are in school, on-site mental health programs can help them stay engaged in the education system.",
            optionE = "They can prevent the onset or worsening of mental health conditions into adulthood, and help ensure that the number of people completing education is maximised.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Boşluktan hemen sonraki cümlede \"This leads to increased productivity and economic development for society as a whole.\" (Bu durum, toplumun geneli için artan üretkenlik ve ekonomik kalkınmaya yol açar) denilmektedir. 'This' zamirinin gönderme yaptığı kazanım, E seçeneğindeki zihinsel sağlık sorunlarının yetişkinlikte kötüleşmesini önleme ve eğitimi tamamlayan kişi sayısını en üst düzeye çıkarma faydasıdır (\"They can prevent the onset or worsening of mental health conditions into adulthood, and help ensure that the number of people completing education is maximised.\").",
            illustrationEmoji = "🏫"
        ),

        // Paragraph 40: Age distinction in cultures age-grades (2025-YDT Soru 40)
        Grade8TestQuestion(
            id = "yks_p_t56_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 56 (2025-2026 Paragraf V & 2018 Çeviri I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "All cultures around the world draw distinctions between people on the basis of age. ---- Americans commonly distinguish between infants, toddlers, school children, adolescents, young adults, middle-aged adults, and senior citizens. On the other hand, in many African cultures, males are classified into the categories of newly born infants, children on the lap, young boys, experienced bachelors, married men, elders, and retired elders. When cultures classify individuals into categories on the basis of age, each category forms an age-grade. People who are roughly the same chronological age are then members of the same age-grade.\n\n40. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2025-YDT)",
            optionA = "One’s age group determines their rights, such as the right for a pension when retired, in any given society.",
            optionB = "They are not prescriptions for behaviour since a person from a particular age group can behave in ways unexpected at their age.",
            optionC = "At the minimum, a society will recognise differences between immature, mature, and elderly people.",
            optionD = "As you get older, your status in society changes, usually resulting in getting higher reverence from the members of the relevant society.",
            optionE = "The term ‘demographic ageing’ is used to describe shifts in the age distribution of a population from the young towards people of older ages.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Paragrafın ilk cümlesinde dünyadaki tüm kültürlerin yaşa göre ayrımlar yaptığı belirtilmiş, boşluğun devamında ise Amerikan ve Afrika toplumlarındaki ayrıntılı yaş basamakları örneklendirilmiştir. Bu ayrıntılı örneklere geçmeden önce en temel düzeyde ayrımı ifade eden C seçeneği (\"At the minimum, a society will recognise differences between immature, mature, and elderly people.\" - En asgari düzeyde bir toplum olgunlaşmamış, olgun ve yaşlı insanlar arasındaki farkları tanır) parçanın genelden özele akışını mükemmel şekilde sağlar.",
            illustrationEmoji = "👥"
        ),

        // Paragraph 41: Dreaming 21st century resurgence of scientific interest (2026-YDT Soru 41)
        Grade8TestQuestion(
            id = "yks_p_t56_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 56 (2025-2026 Paragraf V & 2018 Çeviri I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Until the turn of the last century, psychologists often argued that dreaming was a meaningless experience best confined to the fringes of science. ---- Some of this work has explored how dreaming can help people process negative emotions and prepare them for challenging events in the real world. Another strand of research has explored the link between dreams and creativity, and has shown that our dreaming minds often come up with new and innovative solutions to pressing problems. There is also work that has looked at the social side of dreaming.\n\n41. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2026-YDT)",
            optionA = "For years, psychologists have tried so hard to convince scientists to take dreams seriously, however they could not succeed.",
            optionB = "But the 21st century has witnessed a surge of scientific interest in our nightly adventures and produced a steady stream of articles exploring the psychology of dreaming.",
            optionC = "Dream interpretation is an important part of psychoanalytic theory, as our dreams reveal our hidden impulses and feelings.",
            optionD = "Nowadays, it is commonly believed that each part of the dream represents individuals’ own contradictory and inconsistent sides.",
            optionE = "At the beginning of the 21st century, psychologists proposed that dreams create their own messages rather than displaying symbols of deeper feelings.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Giriş cümlesinde geçen yüzyılın başına kadar rüyaların bilimin kıyısında kalmış anlamsız bir deneyim olarak görüldüğü belirtilmiş; boşluktan sonra ise rüyaları araştıran yoğun bilimsel çalışmalardan (\"Some of this work... Another strand of research...\") bahsedilmiştir. Bu zıtlığı ve yeni bilimsel ilgiyi başlatan B seçeneğindeki \"But the 21st century has witnessed a surge of scientific interest in our nightly adventures and produced a steady stream of articles exploring the psychology of dreaming.\" cümlesidir.",
            illustrationEmoji = "🌙"
        ),

        // Paragraph 42: Electronic play lapware value unclear (2026-YDT Soru 42)
        Grade8TestQuestion(
            id = "yks_p_t56_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 56 (2025-2026 Paragraf V & 2018 Çeviri I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "Electronic play is progressively being developed and marketed towards younger children, even infants. Most software designed for infants is referred to as ‘lapware,’ which is geared towards parents and infants using the programs together. ---- Most early childhood educators believe that young children benefit from interactions with people and objects that can respond directly to children’s initiatives, characteristics that are not easily available in programmed electronics. In addition, most experts have stated that children under the age of two should not even watch television, since crucial aspects of brain development during this time seem to rely on more tangible play experiences.\n\n42. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2026-YDT)",
            optionA = "There is more potential for toddlers over the age of two to experience some benefits from electronic play.",
            optionB = "Therefore, time will tell whether enhanced programming can truly provide special advantages for young children.",
            optionC = "It is clear that the benefits of sociodramatic and constructive play are easily incorporated into toddlers’ electronic play.",
            optionD = "Thus, the world of electronic play is too sophisticated for young children who are still unclear about the realities.",
            optionE = "However, other than the social interaction with their parents, it is unclear whether this kind of play has any other value.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Bebekler için 'lapware' adı verilen yazılımların tanıtılmasının ardından, boşluğun devamında okul öncesi eğitimcilerinin çocukların doğrudan yanıt veren insan ve nesnelerle etkileşiminden faydalandığını, elektronik programların ise bu özellikleri sunamadığını ve uzmanların 2 yaş altına ekran önermediğini anlattığı görülmektedir. Bu eleştirel yöne geçiş sağlayan E seçeneğindeki \"However, other than the social interaction with their parents, it is unclear whether this kind of play has any other value.\" (Ancak ebeveynleriyle olan sosyal etkileşim dışında, bu tür oyunların başka bir değerinin olup olmadığı belirsizdir) ifadesidir.",
            illustrationEmoji = "📱"
        ),

        // Paragraph 43: Arctic melting permafrost oil problems (2026-YDT Soru 43)
        Grade8TestQuestion(
            id = "yks_p_t56_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 56 (2025-2026 Paragraf V & 2018 Çeviri I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "It is a well-known fact that global warming causes northern ice to melt. For some industries, it might be turned into an advantage as melting northern ice might open up new shipping routes making oil exploration by ship much easier. However, the idea that losing the Arctic ice is ‘good news’ is disturbing given the consequent effects from melting ice. ---- Because of the warming permafrost – ground that remains frozen throughout the year – land-based oil exploration has been cut in half, which consequently decreased the industry’s overall income. Additionally, oil exploration brings ecological disasters that would harm the fragile Arctic ecosphere.\n\n43. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2026-YDT)",
            optionA = "Previously, in colder weather, snow would restore most of the ice that glaciers lost because of melting.",
            optionB = "But even for those who want more oil, the melting Arctic poses serious problems.",
            optionC = "Thus, oil will remain civilisation’s primary fuel source as long as it remains supported by governments.",
            optionD = "While the wealth and industry in these developing countries grow, so does their energy consumption.",
            optionE = "Instead, the vast majority of humans continue their day-to-day lives, unaware of the threat.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Paragrafta gemiyle petrol aramanın kolaylaşacağı düşüncesinin aksine, buzların erimesinin yarattığı sorunlar anlatılmakta ve boşluktan hemen sonra donmuş toprağın (permafrost) ısınması nedeniyle karadaki petrol arama çalışmalarının yarı yarıya azaldığı belirtilmektedir. Boşluğa daha fazla petrol isteyenler için dahi erimenin ciddi sorunlar yarattığını belirten B seçeneği (\"But even for those who want more oil, the melting Arctic poses serious problems.\") getirilmelidir.",
            illustrationEmoji = "🧊"
        ),

        // Paragraph 44: Diverse workforce fosters creativity (2026-YDT Soru 44)
        Grade8TestQuestion(
            id = "yks_p_t56_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 56 (2025-2026 Paragraf V & 2018 Çeviri I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "In today’s corporate landscape, diversity is a widely discussed topic. Employers highlight their commitment to recruiting individuals of various ages, races, genders, and abilities. In fact, most companies recognise that a diverse workforce contributes significantly to organisational success. ---- Another benefit companies value is its impact on talent attraction and retention. In a globalised job market, attracting diverse, skilled professionals is vital for staying competitive.\n\n44. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2026-YDT)",
            optionA = "Job seekers from younger generations often seek employers that embrace a diverse workforce among its staff.",
            optionB = "Diverse workforce cultivates creativity that stem from a mix of perspectives and backgrounds, fostering a dynamic environment where ideas flourish.",
            optionC = "Employees are less likely to stay with a company that values the high profits employees bring to the company.",
            optionD = "It can be challenging for job seekers to distinguish organisations that are dedicated to a diverse workforce.",
            optionE = "This emphasis on the advantages of a diverse working environment only came into focus in the last few decades.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Boşluktan sonraki cümlede \"Another benefit companies value is its impact on talent attraction and retention.\" (Şirketlerin değer verdiği bir diğer fayda da yetenekleri çekme ve elde tutma üzerindeki etkisidir) denilmektedir. 'Another benefit' (Başka bir fayda) ifadesinden önce çeşitliliğin bir faydasından bahsedilmiş olması gerekir. B seçeneğindeki \"Farklı bir iş gücü, bakış açıları ve geçmişlerin karışımından doğan yaratıcılığı geliştirir ve fikirlerin geliştiği dinamik bir ortamı teşvik eder\" (\"Diverse workforce cultivates creativity that stem from a mix of perspectives and backgrounds, fostering a dynamic environment where ideas flourish.\") cümlesi bu faydayı açıklar.",
            illustrationEmoji = "🌈"
        ),

        // Paragraph 45: Misuse and overuse of antibiotics resistance threat (2026-YDT Soru 45)
        Grade8TestQuestion(
            id = "yks_p_t56_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 56 (2025-2026 Paragraf V & 2018 Çeviri I)",
            promptText = PARAGRAPH_PROMPT,
            questionText = "The introduction of antibiotics into medicine has improved the quality and longevity of people’s lives. Infections that were once a death sentence are easily controllable in the early 21st century. ---- With few new antibiotics being introduced and little incentive for pharmaceutical companies to invest in their research and development, measures are being taken to protect the efficacy of already existing antibiotics. To address this problem, more efforts at the local level are needed to ensure their proper use.\n\n45. Parçada boş bırakılan yere getirilebilecek en uygun cümleyi bulunuz: (2026-YDT)",
            optionA = "Aside from the individual risks of side effects, widespread use of antibiotics has a much greater societal effect.",
            optionB = "Despite their drawbacks, antibiotics continue to play an invaluable role in healthcare.",
            optionC = "However, the misuse and overuse of antibiotics has threatened their ability to control disease.",
            optionD = "So, in most industrialised countries antibiotics are obtained only through prescriptions.",
            optionE = "Even antibiotics that are not used in human medicine can help to create bacteria resistance.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Paragrafın ilk iki cümlesinde antibiyotiklerin enfeksiyonları kontrol altına almadaki başarısı övülmüş; boşluktan sonra ise 'With few new antibiotics being introduced... measures are being taken to protect the efficacy of already existing antibiotics. To address this problem...' (yeni antibiyotiklerin çok az geliştirilmesiyle, mevcut antibiyotiklerin etkinliğini korumak için önlemler alınıyor. Bu sorunu çözmek için...) denilerek ortaya çıkan kriz anlatılmıştır. Bu sorunu başlatan cümle, antibiyotiklerin yanlış ve aşırı kullanımının hastalıkları kontrol etme gücünü tehdit ettiğini belirten C seçeneğidir (\"However, the misuse and overuse of antibiotics has threatened their ability to control disease.\").",
            illustrationEmoji = "💊"
        ),

        // Translation 1: Tomato longer shelf life gene removal (2018-YDT Soru 1)
        Grade8TestQuestion(
            id = "yks_p_t56_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 56 (2025-2026 Paragraf V & 2018 Çeviri I)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "To produce a tomato with a longer shelf life, scientists managed to remove a gene from tomatoes that led to the softening of fruits as they age.\n\n1. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2018-YDT)",
            optionA = "Bilim insanları, meyvelerin zamanla yumuşamasına yol açan bir geni domateslerden çıkarmayı başararak raf ömrü daha uzun bir domates ürettiler.",
            optionB = "Meyvelerin zamanla yumuşamasına sebep olan bir gen, raf ömrünün uzatılabilmesi için bilim insanları tarafından domateslerden başarıyla çıkarıldı.",
            optionC = "Bilim insanları, meyvelerin zaman içinde yumuşamasını önlemek için, domateslerden bir geni çıkararak raf ömrü daha uzun bir meyve üretmeyi başardılar.",
            optionD = "Meyveleri zaman içinde yumuşatan bir geni domateslerden çıkarmayı başaran bilim insanları, raf ömrü daha uzun bir domates ürettiler.",
            optionE = "Raf ömrü daha uzun bir domates üretmek için, bilim insanları meyvelerin zamanla yumuşamasına sebep olan bir geni domateslerden çıkarmayı başardılar.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. 'To produce a tomato with a longer shelf life' amaç bildiren 'to + mastar' yapısı 'Raf ömrü daha uzun bir domates üretmek için' olarak çevrilir. Cümlenin öznesi 'scientists' (bilim insanları), ana fiili ise 'managed to remove' (çıkarmayı başardılar) şeklindedir. 'that led to the softening of fruits as they age' sıfat cümleciği 'meyvelerin zamanla yumuşamasına sebep olan' şeklinde 'bir geni' tamlamasını niteler. Tüm bu ögeleri eksiksiz ve doğru yapıyla veren tek seçenek E seçeneğidir.",
            illustrationEmoji = "🍅"
        )
    )

    // --- TEST 57: 2018-2019 YDT İngilizce - Türkçe Çeviri II (Sorular 2 - 11) ---
    val test57Questions: List<Grade8TestQuestion> = listOf(
        // Translation 2: Spruce tree microgravity (2018-YDT Soru 2)
        Grade8TestQuestion(
            id = "yks_p_t57_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 57 (2018-2019 YDT İngilizce - Türkçe Çeviri II)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Experiments have shown that spruce tree seedlings can grow in microgravity but they do not look quite the same as they do on Earth.\n\n2. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2018-YDT)",
            optionA = "Deneylere göre, ladin ağacı fideleri yer çekimsiz ortamda büyüyebilmekte ancak tam olarak yeryüzünde oldukları gibi görünmemektedir.",
            optionB = "Ladin ağacı fidelerinin yer çekimsiz ortamda büyüyebildiklerini ancak tam olarak yeryüzünde oldukları gibi görünmediklerini gösteren deneyler yapılmıştır.",
            optionC = "Deneyler, ladin ağacı fidelerinin yer çekimsiz ortamda büyüyebildiklerini ancak tam olarak yeryüzünde oldukları gibi görünmediklerini göstermiştir.",
            optionD = "Ladin ağacı fideleri üzerinde yapılan deneyler, fidelerin yer çekimsiz ortamda büyüyebildiklerini ancak tam olarak yeryüzünde oldukları gibi görünmediklerini göstermiştir.",
            optionE = "Deneyler sayesinde ladin ağacı fidelerinin yer çekimsiz ortamda büyüyebildikleri ancak tam olarak yeryüzünde oldukları gibi görünmedikleri ortaya çıkmıştır.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Cümlenin öznesi 'Experiments' (Deneyler), ana yüklemi ise present perfect yapısındaki 'have shown' (göstermiştir) fiilidir. 'that' ile başlayan nesne cümleciği 'ladin ağacı fidelerinin yer çekimsiz ortamda büyüyebildiklerini ancak tam olarak yeryüzünde oldukları gibi görünmediklerini' ifade eder. Özne ve yüklem uyumu yalnızca C seçeneğinde tam olarak korunmuştur.",
            illustrationEmoji = "🌲"
        ),

        // Translation 3: Language spoken at home in US (2018-YDT Soru 3)
        Grade8TestQuestion(
            id = "yks_p_t57_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 57 (2018-2019 YDT İngilizce - Türkçe Çeviri II)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Recently, it is estimated that about 20% of the school age population in the United States speaks a language other than English at home.\n\n3. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2018-YDT)",
            optionA = "Son zamanlarda evde İngilizceden başka bir dil konuşanların, Birleşik Devletler’deki okul çağı nüfusunun %20’sini oluşturduğu tahmin ediliyor.",
            optionB = "Son zamanlardaki tahminlere göre Birleşik Devletler’de okul çağındaki nüfusun yaklaşık %20’si evde İngilizceden başka bir dil konuşuyor.",
            optionC = "Son zamanlarda Birleşik Devletler’de okul çağındaki nüfusun yaklaşık %20’sinin evde İngilizceden başka bir dil konuştuğu tahmin ediliyor.",
            optionD = "Birleşik Devletler’de son zamanlarda evde İngilizceden başka bir dil konuşan nüfusun yaklaşık %20’sinin okul çağında olduğu tahmin ediliyor.",
            optionE = "Son zamanlarda evde İngilizceden başka bir dil konuşan okul çağındaki nüfusun yaklaşık %20’sinin Birleşik Devletler’de olduğu tahmin ediliyor.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. 'Recently, it is estimated that...' kalıbı 'Son zamanlarda ... tahmin ediliyor' şeklinde çevrilir. Tahmin edilen durum ise 'about 20% of the school age population in the United States speaks a language other than English at home' (Birleşik Devletler’de okul çağındaki nüfusun yaklaşık %20’sinin evde İngilizceden başka bir dil konuştuğu) ifadesidir. C seçeneği cümlenin tüm ögelerini ve dizilişini kusursuz aktarır.",
            illustrationEmoji = "🗣️"
        ),

        // Translation 4: Role of scientific experiments (2018-YDT Soru 4)
        Grade8TestQuestion(
            id = "yks_p_t57_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 57 (2018-2019 YDT İngilizce - Türkçe Çeviri II)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "The role of scientific experiments is to get us closer to the truth by eliminating irrelevant considerations.\n\n4. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2018-YDT)",
            optionA = "Bilimsel deneylerin işlevi, gereksiz düşünceleri ortadan kaldırmak ve böylece bizi gerçeğe daha fazla yakınlaştırmaktır.",
            optionB = "Bilimsel deneylerin gereksiz düşünceleri ortadan kaldırması işleviyle gerçeğe daha fazla yaklaşırız.",
            optionC = "Gereksiz düşünceleri saf dışı bırakmak ve bizi gerçeğe daha fazla yaklaştırmak bilimsel deneylerin işlevidir.",
            optionD = "Bilimsel deneylerin işlevi, gereksiz düşünceleri saf dışı bırakarak bizi gerçeğe daha fazla yaklaştırmaktır.",
            optionE = "Bilimsel deneyler bizi gerçeğe daha fazla yaklaştırmak için gereksiz düşünceleri ortadan kaldırma işlevini üstlenir.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Cümlenin öznesi 'The role of scientific experiments' (Bilimsel deneylerin işlevi), yüklemi 'is to get us closer to the truth' (bizi gerçeğe daha fazla yaklaştırmaktır) şeklindedir. 'by eliminating irrelevant considerations' zarf tümleci ise 'by + V-ing' yapısıyla '-erek / -arak' anlamı vererek 'gereksiz düşünceleri saf dışı bırakarak' şeklinde çevrilmelidir. Bu ögeler D seçeneğinde eksiksizdir.",
            illustrationEmoji = "🔬"
        ),

        // Translation 5: Water body brain percentage misconceptions (2018-YDT Soru 5)
        Grade8TestQuestion(
            id = "yks_p_t57_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 57 (2018-2019 YDT İngilizce - Türkçe Çeviri II)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Water makes up 60 per cent of our bodies and 75 per cent of our brains, but there are still plenty of misconceptions and myths in the public about how it relates to our health.\n\n5. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2018-YDT)",
            optionA = "Su, vücudumuzun yüzde 60’ını ve beynimizin yüzde 75’ini oluşturduğu için halk arasında suyun sağlığımızla nasıl ilişkili olduğu hakkında hâlâ birçok yanlış kanı ve efsane vardır.",
            optionB = "Vücudumuzun yüzde 60’ını ve beynimizin yüzde 75’ini oluşturan suyun sağlığımızla nasıl ilişkili olduğu hakkında halk arasında hâlâ birçok yanlış kanı ve efsane vardır.",
            optionC = "Su, vücudumuzun yüzde 60’ını ve beynimizin yüzde 75’ini oluşturur ancak halk arasında hâlâ suyun sağlığımızla nasıl ilişkili olduğu hakkında birçok yanlış kanı ve efsane vardır.",
            optionD = "Her ne kadar su vücudumuzun yüzde 60’ını ve beynimizin yüzde 75’ini oluştursa da, sağlığımızla ilişkisi açısından halk arasında hâlâ birçok yanlış kanı ve efsane vardır.",
            optionE = "Suyun halk arasında sağlığımızla nasıl ilişkili olduğu hakkında hâlâ birçok yanlış kanıya ve efsaneye sebep olması, vücudumuzun yüzde 60’ını ve beynimizin yüzde 75’ini oluşturmasından kaynaklanmaktadır.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. 'Water makes up 60 per cent of our bodies and 75 per cent of our brains' (Su, vücudumuzun yüzde 60’ını ve beynimizin yüzde 75’ini oluşturur) iki bağımsız cümle 'but' (ancak / fakat) bağlacıyla bağlanmıştır: 'there are still plenty of misconceptions and myths in the public about how it relates to our health' (ancak halk arasında hâlâ suyun sağlığımızla nasıl ilişkili olduğu hakkında birçok yanlış kanı ve efsane vardır). C seçeneği birebir çeviridir.",
            illustrationEmoji = "💧"
        ),

        // Translation 6: Psychologists unconscious thought hard to quantify (2018-YDT Soru 6)
        Grade8TestQuestion(
            id = "yks_p_t57_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 57 (2018-2019 YDT İngilizce - Türkçe Çeviri II)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Psychologists began to investigate how science could measure human activity because unconscious thought is hard to measure or quantify.\n\n6. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2018-YDT)",
            optionA = "Bilinçdışı düşünceyi ölçmek veya nicelemek güç olduğundan psikologlar bilimin insan etkinliğini nasıl ölçebileceğini araştırmaya başladılar.",
            optionB = "Bilinçdışı düşünceyi ölçmekten ya da nicelemekten daha zor olduğu için, psikologlar bilimin insan etkinliğini nasıl ölçebildiğini araştırmaya başladılar.",
            optionC = "Bilinçdışı düşünceyi ölçmenin ya da nicelemenin zor olması sebebiyle bilimin insan etkinliğini nasıl ölçebileceği psikologlar tarafından araştırılmaya başlandı.",
            optionD = "Bilimin insan etkinliğini nasıl ölçebildiğini araştırmaya başlayan psikologlar için bilinçdışı düşünceyi ölçmek ya da nicelemek zordur.",
            optionE = "Psikologların bilimin insan etkinliğini nasıl ölçebildiğini araştırmaya başlamalarının nedeni bilinçdışı düşünceyi ölçmenin ya da nicelemenin zorluğudur.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Cümlede 'because unconscious thought is hard to measure or quantify' yan cümleciği sebep bildirmekte olup 'Bilinçdışı düşünceyi ölçmek veya nicelemek güç olduğundan' anlamına gelir. Ana cümlede özne 'Psychologists' (psikologlar), yüklem 'began to investigate' (araştırmaya başladılar), nesne ise 'how science could measure human activity' (bilimin insan etkinliğini nasıl ölçebileceğini) şeklindedir. Doğru dizilim A seçeneğindedir.",
            illustrationEmoji = "🧠"
        ),

        // Translation 7: Social media preferences advert targeting (2019-YDT Soru 7)
        Grade8TestQuestion(
            id = "yks_p_t57_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 57 (2018-2019 YDT İngilizce - Türkçe Çeviri II)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "By looking at what you click and the pages you like, some social media companies can infer your preferences, then use this information to target you with adverts.\n\n7. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2019-YDT)",
            optionA = "Bazı sosyal medya şirketleri, tıkladığınız şeylere ve beğendiğiniz sayfalara bakabilir ve böylelikle tercihlerinizle ilgili sonuçlara ulaşarak size reklam gönderebilir.",
            optionB = "Bazı sosyal medya şirketleri, tıkladığınız şeylere ve beğendiğiniz sayfalara bakarak tercihlerinizle ilgili sonuçlara ulaşabilir, sonra da bu bilgiyi size reklam göndermek için kullanabilir.",
            optionC = "Sizi reklama boğmak amacıyla bazı sosyal medya şirketleri, tercihlerinizle ilgili bilgilere ulaşmak için tıkladığınız şeylere ve beğendiğiniz sayfalara bakmaktadır.",
            optionD = "Tercihlerinizle ilgili sonuçlara ulaşmak amacıyla bazı sosyal medya şirketleri tıkladığınız şeylere ve beğendiğiniz sayfalara reklam gönderebilir.",
            optionE = "Bazı sosyal medya şirketlerinin tıkladığınız şeylere ve beğendiğiniz sayfalara bakarak tercihlerinizle ilgili sonuçlara ulaşmak istemelerinin sebebi, size reklam göndermektir.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. 'By looking at what you click and the pages you like' (-erek / -arak zarf yapısı: tıkladığınız şeylere ve beğendiğiniz sayfalara bakarak), özne 'some social media companies' (bazı sosyal medya şirketleri), yüklemler 'can infer your preferences' (tercihlerinizle ilgili sonuçlara ulaşabilir) ve 'then use this information to target you with adverts' (sonra da bu bilgiyi size reklam göndermek için kullanabilir). B seçeneği anlamı ve yapıyı eksiksiz yansıtır.",
            illustrationEmoji = "📱"
        ),

        // Translation 8: Internet rapid development information speed (2019-YDT Soru 8)
        Grade8TestQuestion(
            id = "yks_p_t57_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 57 (2018-2019 YDT İngilizce - Türkçe Çeviri II)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "The Internet has developed so rapidly since the 1990s that today we can capture and transmit information at a speed that could have seemed impossible 50 years ago.\n\n8. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2019-YDT)",
            optionA = "İnternet, 1990’lardan beri çok hızlı geliştiği için bugün bilgiyi elde etme ve dağıtma hızımız 50 yıl önce imkânsız gibi görünüyordu.",
            optionB = "İnternet’in 1990’lardan bu yana hızla gelişmesiyle birlikte bugün bilgiyi 50 yıl önce imkânsız görünen bir hızda elde ediyor ve dağıtıyoruz.",
            optionC = "İnternet 1990’lardan beri o kadar hızlı gelişti ki bugün bilgiyi 50 yıl önce bize imkânsız görünebilecek bir hızda elde edebiliyor ve dağıtabiliyoruz.",
            optionD = "Bugün bilgiyi 50 yıl önce imkânsız görünen bir hızda elde edebiliyor ve dağıtabiliyoruz, çünkü İnternet son 50 yılda çok hızlı gelişti.",
            optionE = "İnternet, 1990’lardan beri o kadar hızlı gelişti ki, bugünün hızında bilgi elde etmek ve dağıtmak muhtemelen 50 yıl önce imkânsız olarak görünürdü.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. 'so + zarf + that' (o kadar ... ki) sonuç kalıbı vardır: 'The Internet has developed so rapidly since the 1990s that...' (İnternet 1990’lardan beri o kadar hızlı gelişti ki...). Devamında 'today we can capture and transmit information at a speed that could have seemed impossible 50 years ago' (bugün bilgiyi 50 yıl önce bize imkânsız görünebilecek bir hızda elde edebiliyor ve dağıtabiliyoruz) gelmektedir. Bu yapıyı veren tek seçenek C'dir.",
            illustrationEmoji = "🌐"
        ),

        // Translation 9: Mayas astronomers and zero in mathematics (2019-YDT Soru 9)
        Grade8TestQuestion(
            id = "yks_p_t57_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 57 (2018-2019 YDT İngilizce - Türkçe Çeviri II)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Not only were the Mayas sophisticated astronomers, but they also developed a system for mathematics that included the concept of zero.\n\n9. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2019-YDT)",
            optionA = "Mayalar sadece bilgili gök bilimciler değillerdi, aynı zamanda matematik için sıfır kavramını da içeren bir sistem geliştirmişlerdi.",
            optionB = "Matematik için gelişmiş bir sistemin yanı sıra sıfır kavramını da bulan Mayalar oldukça bilgili gök bilimcilerdi.",
            optionC = "Mayalar sıfır kavramı ve matematik sistemi gibi yeni gelişmelere imza atmışlardı çünkü gök bilimi onların tek uzmanlık alanı değildi.",
            optionD = "Deneyimli gök bilimci ve matematikçi olan Mayalar, sıfır kavramı ile birlikte gelişmiş bir matematik sistemi bulmuş oldular.",
            optionE = "Gök bilimci de olan Mayalar tarafından yalnızca sıfır kavramı değil aynı zamanda matematiksel bir sistem de geliştirilmiştir.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Cümlede devrik kullanılan 'Not only ... but also ...' (sadece ... değillerdi, aynı zamanda ... de ...) kalıbı yer alır. 'Not only were the Mayas sophisticated astronomers' (Mayalar sadece bilgili gök bilimciler değillerdi), 'but they also developed a system for mathematics that included the concept of zero' (aynı zamanda matematik için sıfır kavramını da içeren bir sistem geliştirmişlerdi). A seçeneği eksiksiz ve doğrudur.",
            illustrationEmoji = "🏛️"
        ),

        // Translation 10: Digestive system diseases causes (2019-YDT Soru 10)
        Grade8TestQuestion(
            id = "yks_p_t57_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 57 (2018-2019 YDT İngilizce - Türkçe Çeviri II)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Diseases that affect the organs of the digestive system, such as the stomach, pancreas, and liver, are caused by alcoholic drinks, poor nutrition, or bacteria that break down the layers of tissue and harm the organs.\n\n10. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2019-YDT)",
            optionA = "Sindirim sistemi organları olan karaciğer, pankreas ve mide; organların doku katmanlarına zarar veren alkollü içecekler, kötü beslenme ve bakteri kaynaklı hastalıklardan etkilenmektedir.",
            optionB = "Doku katmanlarını bozan ve organlara zarar veren alkollü içecekler, kötü beslenme ve bakteriler; karaciğer, pankreas ve mide gibi sindirim sistemi organlarının hastalıklardan etkilenmesine neden olmaktadır.",
            optionC = "Karaciğer, pankreas ve mide gibi sindirim sistemi organlarını etkileyen hastalıklar; alkollü içecekler, kötü beslenme ya da doku katmanlarını bozan ve organlara zarar veren bakterilerden kaynaklanır.",
            optionD = "Doku katmanlarını bozan ve organlara zarar veren bakteriler, alkollü içecekler ve kötü beslenme; karaciğer, pankreas ve mide gibi sindirim sistemi organlarına zarar veren hastalıkların nedenidir.",
            optionE = "Mide, pankreas ve karaciğeri etkileyen hastalıklar; alkollü içecekler, kötü beslenme ya da sindirim sistemindeki doku katmanlarını bozarak organlara zarar veren bakteriler nedeniyle ortaya çıkmaktadır.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Özne: 'Diseases that affect the organs of the digestive system, such as the stomach, pancreas, and liver' (Karaciğer, pankreas ve mide gibi sindirim sistemi organlarını etkileyen hastalıklar). Yüklem: 'are caused by...' (... kaynaklanır). Kaynaklar: 'alcoholic drinks, poor nutrition, or bacteria that break down the layers of tissue and harm the organs' (alkollü içecekler, kötü beslenme ya da doku katmanlarını bozan ve organlara zarar veren bakteriler). Bu yapı tam olarak C seçeneğindedir.",
            illustrationEmoji = "🫁"
        ),

        // Translation 11: Leopardus guigna wild cat extinction (2019-YDT Soru 11)
        Grade8TestQuestion(
            id = "yks_p_t57_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 57 (2018-2019 YDT İngilizce - Türkçe Çeviri II)",
            promptText = TRANSLATION_EN_TR_PROMPT,
            questionText = "Leopardus guigna, one of the world’s smallest wild cats, is on the road to extinction due to the change in the way farms are run.\n\n11. Verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz: (2019-YDT)",
            optionA = "Çiftliklerin işletilme şeklindeki değişiklik, dünyanın en küçük vahşi kedilerinden biri olan Leopardus guigna’nın yok olmasına sebep olmaktadır.",
            optionB = "Dünyanın en küçük vahşi kedilerinden biri olan Leopardus guigna, çiftliklerin işletilme şeklindeki değişiklik yüzünden yok olma yolundadır.",
            optionC = "Leopardus guigna, çiftliklerin işletilme şeklindeki değişikliğin bir sonucu olarak yok olması muhtemel en küçük vahşi kedilerden biridir.",
            optionD = "Leopardus guigna’nın da aralarında olduğu dünyanın en küçük vahşi kedileri, çiftliklerin işletilme şeklindeki değişiklikten dolayı yok olmak üzeredir.",
            optionE = "Çiftliklerin işletilme şekli değiştiği için dünyanın en küçük vahşi kedilerinden olan Leopardus guigna neredeyse yok olma noktasına gelmiştir.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Özne: 'Leopardus guigna, one of the world’s smallest wild cats' (Dünyanın en küçük vahşi kedilerinden biri olan Leopardus guigna), Yüklem ve tümleç: 'is on the road to extinction due to the change in the way farms are run' (çiftliklerin işletilme şeklindeki değişiklik yüzünden yok olma yolundadır). B seçeneği birebir ve eksiksiz karşılıktır.",
            illustrationEmoji = "🐆"
        )
    )
}

