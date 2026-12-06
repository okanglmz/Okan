package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * Extra test questions for Theme 7: Individuals and Society / Society and Community (Batch 1: Tests 3, 4, 5).
 * Contains Questions 1-30:
 * - Test 3: Cloze Test 1 & 2 (Questions 1 - 10)
 * - Test 4: Cloze Test 3 & 4 (Questions 11 - 20)
 * - Test 5: Sentence Completion & Reading (Questions 21 - 30)
 */
object Theme7ExtraTestsPart1 {

    private const val PASSAGE_GERIATRICS = """1. - 5. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Geriatrics is the branch of medicine that only treats older people with high-quality, patient-centred care. As people get older, they have different problems and worries that geriatric clinicians are trained (1)----. Some illnesses, diseases, and medications may have (2)---- different effects on older adults compared to younger adults. (3)----, older patients may have health problems that overlap and need more than one medication. Geriatricians work (4)---- the health of older individuals by preventing and treating illnesses and formulating care plans that suit their specific health needs. (5)---- their expertise, geriatric clinicians can provide comprehensive and individualised care to help the seniors sustain their independence and quality of life."""

    private const val PASSAGE_CONSUMERISM = """6. - 10. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

In today’s fast-paced world, consumerism has invaded every aspect of our lives. Individuals have never-ending desires and strive for instant contentment (6)---- adverts that promise happiness is just one purchase away. This leads to a cycle of endless consumption often leaving us feeling empty (7)----. (8)----, beyond the overflowing closets and latest tech gadgets, there is a growing awareness of the environmental and emotional damage that excessive consumption causes. This awakening has raised interest in more sustainable and (9)---- living practices. As we stand at this crossroads, it is clear that changing our priorities could pave the way for a more balanced and fulfilling life. After all, true happiness (10)---- but must be cultivated from within."""

    private const val PASSAGE_FOMO = """11. - 15. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

The fear of missing out (FOMO) is a common phenomenon among many, especially the young population. According to statistics, seven (11)---- ten young adults experience it today. It is the fear of being excluded from enjoyable experiences or opportunities that others have. (12)----, it is the feeling that other people are having more fun or leading better lives than you. The term first began (13)---- by psychologists in the early 2000s. Over the years, it has gained more attention (14)---- the prevalent use of social media platforms. People with FOMO feel anxious or inadequate when they see images of others’ seemingly exciting lives online. Fortunately, with the right support and coping strategies, individuals can (15)---- the unpleasant feelings of FOMO and find contentment in their own lives."""

    private const val PASSAGE_DISABILITY = """16. - 20. sorularda, aşağıdaki parçada numaralanmış yerlere uygun düşen sözcük veya ifadeyi bulunuz.

Disability rights and accessibility are crucial for creating inclusive and fair societies, and each one of us has a role to play in this. Full participation in community life is possible for people with disabilities when we all (16)---- access to public places, transportation, schools, and jobs. (17)---- legal protections, standards for accessible infrastructure are established, and safeguards against discrimination are put in place. However, (18)---- these standards requires collective responsibility. (19)----, individuals and governments must collaborate to enforce policies that promote ethical behaviours and social justice. By increasing awareness and understanding, we can break down barriers and work for a world that respects the dignity and rights of all individuals, (20)---- their abilities."""

    private const val PASSAGE_STORYTELLING = """29. - 30. soruları aşağıdaki parçaya göre cevaplayınız.

Long before the written word, storytelling was the primary means of preserving history, teaching lessons, and entertaining one another. It enabled communities to pass down knowledge and traditions from one generation to the next and helped shape the collective identity of a group. Myths, legends, and folktales that not only explained the mysteries of the natural world but also offered guidance on how to handle life’s challenges were shared through the enduring practice of oral tradition. Even with the advent of writing, storytelling has remained a powerful tool for connecting people and conserving cultural heritage. Today, it keeps developing and employing various mediums such as books, films, social media, and podcasts, thereby keeping audiences around the world entertained, educated, and inspired. Consequently, storytelling will continue to be a vital aspect of human culture and adapt to new technologies in the future."""

    // =========================================================================
    // TEST 3 (Questions 1 - 10): Cloze Tests 1 & 2
    // =========================================================================
    val test3Questions = listOf(
        Grade8TestQuestion(
            id = "th7_t3_q1",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_GERIATRICS,
            questionText = "1. (1)----",
            optionA = "to address",
            optionB = "having addressed",
            optionC = "addressing",
            optionD = "to have addressed",
            optionE = "to have been addressed",
            correctOption = "A",
            explanation = "\"be trained to do something\": bir şeyi yapmak için eğitilmiş olmak. Geriatri hekimleri, yaşlı bireylerin endişe ve sorunlarını ele almak/çözmek üzere eğitilmişlerdir (trained to address).",
            illustrationEmoji = "🏥"
        ),
        Grade8TestQuestion(
            id = "th7_t3_q2",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_GERIATRICS,
            questionText = "2. (2)----",
            optionA = "supportively",
            optionB = "compulsorily",
            optionC = "inequitably",
            optionD = "fundamentally",
            optionE = "tactfully",
            correctOption = "D",
            explanation = "fundamentally: esasen, kökten, temel olarak. Bazı hastalıklar ve ilaçlar, genç yetişkinlere kıyasla yaşlı yetişkinler üzerinde temelde/kökten farklı (fundamentally different) etkilere sahip olabilir.",
            illustrationEmoji = "💊"
        ),
        Grade8TestQuestion(
            id = "th7_t3_q3",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_GERIATRICS,
            questionText = "3. (3)----",
            optionA = "Briefly",
            optionB = "Also",
            optionC = "That is",
            optionD = "Thus",
            optionE = "If so",
            correctOption = "B",
            explanation = "Also: ayrıca, bunun yanında. Önceki cümleye ek bir bilgi eklemektedir: Yaşlı hastalar ayrıca (Also) birbiriyle çakışan ve birden fazla ilaç gerektiren sağlık sorunlarına sahip olabilirler.",
            illustrationEmoji = "📋"
        ),
        Grade8TestQuestion(
            id = "th7_t3_q4",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_GERIATRICS,
            questionText = "4. (4)----",
            optionA = "down",
            optionB = "next to",
            optionC = "since",
            optionD = "out of",
            optionE = "for",
            correctOption = "E",
            explanation = "work for: ...için çalışmak, ...yararına çaba göstermek. Geriyatristler yaşlı bireylerin sağlığı için (for the health of) çalışırlar.",
            illustrationEmoji = "🩺"
        ),
        Grade8TestQuestion(
            id = "th7_t3_q5",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_GERIATRICS,
            questionText = "5. (5)----",
            optionA = "But for",
            optionB = "In pursuit of",
            optionC = "For all",
            optionD = "Thanks to",
            optionE = "In advance of",
            correctOption = "D",
            explanation = "Thanks to: sayesinde. Uzmanlıkları sayesinde (Thanks to their expertise), geriatri hekimleri yaşlıların bağımsızlıklarını korumalarına yardımcı olmak için kapsamlı bakım sağlayabilir.",
            illustrationEmoji = "🌟"
        ),
        Grade8TestQuestion(
            id = "th7_t3_q6",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_CONSUMERISM,
            questionText = "6. (6)----",
            optionA = "due to",
            optionB = "other than",
            optionC = "instead of",
            optionD = "as well as",
            optionE = "in the light of",
            correctOption = "A",
            explanation = "due to: -den dolayı, yüzünden. Mutluluğun sadece bir alışveriş uzakta olduğunu vaat eden reklamlar nedeniyle (due to adverts) anlık tatmin peşinde koşarlar.",
            illustrationEmoji = "🛍️"
        ),
        Grade8TestQuestion(
            id = "th7_t3_q7",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_CONSUMERISM,
            questionText = "7. (7)----",
            optionA = "along",
            optionB = "underneath",
            optionC = "behind",
            optionD = "inside",
            optionE = "above",
            correctOption = "D",
            explanation = "empty inside: içsel olarak boş, ruhen tatminsiz. Sürekli tüketim döngüsü genellikle içimizde boşluk hissi (leaving us feeling empty inside) bırakır.",
            illustrationEmoji = "😞"
        ),
        Grade8TestQuestion(
            id = "th7_t3_q8",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_CONSUMERISM,
            questionText = "8. (8)----",
            optionA = "In fact",
            optionB = "Therefore",
            optionC = "For example",
            optionD = "Otherwise",
            optionE = "However",
            correctOption = "E",
            explanation = "However: ancak, yine de. Tüketim çılgınlığı anlatıldıktan sonra, buna karşılık artan çevre ve duygu bilincine geçiş yapıldığı için zıtlık bağlacı \"However\" gereklidir.",
            illustrationEmoji = "🌱"
        ),
        Grade8TestQuestion(
            id = "th7_t3_q9",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_CONSUMERISM,
            questionText = "9. (9)----",
            optionA = "compatible",
            optionB = "fierce",
            optionC = "mindful",
            optionD = "isolated",
            optionE = "mutual",
            correctOption = "C",
            explanation = "mindful: bilinçli, farkındalıklı, özenli. Sürdürülebilir ve bilinçli/farkındalıklı yaşam pratikleri (sustainable and mindful living practices).",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "th7_t3_q10",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_CONSUMERISM,
            questionText = "10. (10)----",
            optionA = "must not be bought",
            optionB = "should not be bought",
            optionC = "cannot be bought",
            optionD = "would not be bought",
            optionE = "may not be bought",
            correctOption = "C",
            explanation = "cannot be bought: satın alınamaz. Gerçek mutluluk satın alınamaz (cannot be bought), ancak içten yeşertilmelidir (cultivated from within).",
            illustrationEmoji = "✨"
        )
    )

    // =========================================================================
    // TEST 4 (Questions 11 - 20): Cloze Tests 3 & 4
    // =========================================================================
    val test4Questions = listOf(
        Grade8TestQuestion(
            id = "th7_t4_q11",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_FOMO,
            questionText = "11. (11)----",
            optionA = "past",
            optionB = "out of",
            optionC = "inside",
            optionD = "following",
            optionE = "over",
            correctOption = "B",
            explanation = "seven out of ten: onda yedi. İstatistiksel oran belirtirken \"X out of Y\" yapısı kullanılır.",
            illustrationEmoji = "📊"
        ),
        Grade8TestQuestion(
            id = "th7_t4_q12",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_FOMO,
            questionText = "12. (12)----",
            optionA = "On the contrary",
            optionB = "Afterwards",
            optionC = "Nevertheless",
            optionD = "In other words",
            optionE = "By comparison",
            correctOption = "D",
            explanation = "In other words: başka bir deyişle. FOMO tanımı yapıldıktan sonra aynı anlam farklı kelimelerle yeniden açıklanmaktadır.",
            illustrationEmoji = "💭"
        ),
        Grade8TestQuestion(
            id = "th7_t4_q13",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_FOMO,
            questionText = "13. (13)----",
            optionA = "to use",
            optionB = "having used",
            optionC = "to be used",
            optionD = "to be using",
            optionE = "having been used",
            correctOption = "C",
            explanation = "began to be used: kullanılmaya başlandı. Terim psikologlar tarafından kullanılmaya başlandığı için edilgen mastar (to be used) gereklidir.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "th7_t4_q14",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_FOMO,
            questionText = "14. (14)----",
            optionA = "in spite of",
            optionB = "prior to",
            optionC = "in case of",
            optionD = "except for",
            optionE = "as a result of",
            correctOption = "E",
            explanation = "as a result of: ...sonucu olarak, ...nedeniyle. Sosyal medya platformlarının yaygın kullanımının bir sonucu olarak (as a result of) daha fazla dikkat çekmiştir.",
            illustrationEmoji = "📱"
        ),
        Grade8TestQuestion(
            id = "th7_t4_q15",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_FOMO,
            questionText = "15. (15)----",
            optionA = "wear out",
            optionB = "hand down",
            optionC = "put off",
            optionD = "get through",
            optionE = "rely on",
            correctOption = "D",
            explanation = "get through: atlatmak, üstesinden gelmek, başa çıkmak. Bireyler FOMO'nun hoş olmayan duygularını atlatabilirler/üstesinden gelebilirler (get through).",
            illustrationEmoji = "💪"
        ),
        Grade8TestQuestion(
            id = "th7_t4_q16",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_DISABILITY,
            questionText = "16. (16)----",
            optionA = "condemn",
            optionB = "impair",
            optionC = "equate",
            optionD = "nominate",
            optionE = "undergo",
            correctOption = "C",
            explanation = "equate: eşitlemek, eşit hale getirmek. Kamu alanlarına, ulaşıma, okullara ve işlere erişimi hep birlikte eşitlediğimizde (equate access).",
            illustrationEmoji = "♿"
        ),
        Grade8TestQuestion(
            id = "th7_t4_q17",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_DISABILITY,
            questionText = "17. (17)----",
            optionA = "Without",
            optionB = "Among",
            optionC = "For",
            optionD = "Next to",
            optionE = "Following",
            correctOption = "E",
            explanation = "Following: -in ardından, takiben. Yasal korumaları takiben (Following legal protections), erişilebilir altyapı standartları belirlenir ve ayrımcılığa karşı güvenceler yürürlüğe konur.",
            illustrationEmoji = "⚖️"
        ),
        Grade8TestQuestion(
            id = "th7_t4_q18",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_DISABILITY,
            questionText = "18. (18)----",
            optionA = "being fostered",
            optionB = "fostering",
            optionC = "having fostered",
            optionD = "to be fostered",
            optionE = "to be fostering",
            correctOption = "B",
            explanation = "fostering: geliştirmek, teşvik etmek, benimsemek. Cümlenin öznesi olarak aktif bir Gerund (fostering these standards - bu standartları teşvik etmek/geliştirmek) gereklidir.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "th7_t4_q19",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_DISABILITY,
            questionText = "19. (19)----",
            optionA = "Nonetheless",
            optionB = "Instead",
            optionC = "In contrast",
            optionD = "Therefore",
            optionE = "In fact",
            correctOption = "D",
            explanation = "Therefore: bu nedenle, dolayısıyla. Kolektif sorumluluk gerektirdiği için, bu nedenle (Therefore) bireyler ve hükümetler iş birliği yapmalıdır.",
            illustrationEmoji = "🏛️"
        ),
        Grade8TestQuestion(
            id = "th7_t4_q20",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_DISABILITY,
            questionText = "20. (20)----",
            optionA = "regardless of",
            optionB = "on account of",
            optionC = "with respect to",
            optionD = "by virtue of",
            optionE = "for the sake of",
            correctOption = "A",
            explanation = "regardless of: -e bakılmaksızın. Yeteneklerine veya engellerine bakılmaksızın tüm bireylerin onur ve haklarına saygı duyan (regardless of their abilities).",
            illustrationEmoji = "🌐"
        )
    )

    // =========================================================================
    // TEST 5 (Questions 21 - 30): Sentence Completion & Reading Comprehension
    // =========================================================================
    val test5Questions = listOf(
        Grade8TestQuestion(
            id = "th7_t5_q21",
            unitTitle = "Theme 7: Society & Community",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "21. ---- in that it boosts their confidence and teaches them the value of contributing to the family and society.",
            optionA = "Modern parents often struggle to balance their busy schedules with quality time spent with their children",
            optionB = "Too much control from parents can prevent children from developing problem-solving skills",
            optionC = "Giving children responsibilities and tasks appropriate for their age and abilities is significant",
            optionD = "Parents should encourage their children to form healthy eating habits by offering nutritious foods",
            optionE = "Excessive screen time in children can disrupt sleep patterns and decrease physical activity levels",
            correctOption = "C",
            explanation = "\"in that...\" (-mesi bakımından / çünkü): Çocukların özgüvenini artırması ve aileye/topluma katkı sağlamanın değerini öğretmesi bakımından, çocuklara yaşlarına ve yeteneklerine uygun sorumluluklar ve görevler vermek önemlidir (C seçeneği).",
            illustrationEmoji = "👶"
        ),
        Grade8TestQuestion(
            id = "th7_t5_q22",
            unitTitle = "Theme 7: Society & Community",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "22. In addition to offering the opportunity to explore diverse educational environments and instruction styles, ----.",
            optionA = "there are other options for students participating in exchange programmes to engage with local communities",
            optionB = "exchange students can seek assistance and guidance from host institutions’ support services",
            optionC = "it is essential for exchange students to familiarise themselves with cultural norms and customs as well",
            optionD = "students can improve their problem-solving skills by coping with various challenges in a foreign country",
            optionE = "student exchange programmes also develop students’ intercultural communication skills and adaptability",
            correctOption = "E",
            explanation = "\"In addition to offering...\" (Farklı eğitim ortamlarını ve öğretim tarzlarını keşfetme fırsatı sunmanın yanı sıra...) ifadesini özne olarak en iyi \"student exchange programmes\" (öğrenci değişim programları) tamamlar ve \"also develop\" ile ek faydaları belirtir.",
            illustrationEmoji = "🎓"
        ),
        Grade8TestQuestion(
            id = "th7_t5_q23",
            unitTitle = "Theme 7: Society & Community",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "23. ----; nonetheless, they frequently give support and companionship to each other, particularly during tough times.",
            optionA = "Family members come together on special days and prioritise unity and cooperation",
            optionB = "Siblings may have different interests and personalities, which can lead to arguments",
            optionC = "Neighbours help one another with small chores and lend a hand when necessary",
            optionD = "Grandparents can help with the children and take care of them when the parents are busy",
            optionE = "Close friends attend family dinners and reunions, bringing joy and inclusion to the gatherings",
            correctOption = "B",
            explanation = "\"; nonetheless...\" (yine de, buna rağmen): B seçeneğindeki \"Kardeşlerin tartışmalara yol açabilecek farklı ilgi alanları ve kişilikleri olabilir; yine de zor zamanlarda birbirlerine destek olurlar\" ifadesi zıtlığı kusursuz şekilde sağlar.",
            illustrationEmoji = "👥"
        ),
        Grade8TestQuestion(
            id = "th7_t5_q24",
            unitTitle = "Theme 7: Society & Community",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "24. While social media allows users to communicate with people from many different groups and cultures, ----.",
            optionA = "businesses and entrepreneurs use different advertising methods to market their products or services",
            optionB = "it is a tool for raising awareness about social concerns and organising support for humanitarian projects",
            optionC = "overreliance on it for communication can lead to misunderstandings and, eventually, damage relationships",
            optionD = "using it let people connect effortlessly, develop friendships, and establish community bonds",
            optionE = "people can share information quickly, which provides rapid spread of important news through it",
            correctOption = "C",
            explanation = "\"While...\" (Sosyal medya birçok farklı grup ve kültürden insanla iletişim kurma olanağı sağlarken...), C seçeneğinde olumsuz yanıyla tezat kurulur: \"ona aşırı bağımlı olmak yanlış anlamalara yol açabilir ve nihayetinde ilişkilere zarar verebilir\".",
            illustrationEmoji = "📲"
        ),
        Grade8TestQuestion(
            id = "th7_t5_q25",
            unitTitle = "Theme 7: Society & Community",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "25. ----, they often struggle with digital accessibility due to websites and apps incompatible with those developments.",
            optionA = "As hearing-impaired individuals are now able to participate in Internet-based activities more easily",
            optionB = "Seeing that some people with visual impairments search for educational materials from digital libraries",
            optionC = "Even if those with physical disabilities sometimes face challenges in public spaces and recreational activities",
            optionD = "Much though disabled individuals may occasionally benefit from assistive technologies, such as screen readers",
            optionE = "Since people with disabilities in many parts of the world increasingly rely on online resources for everyday tasks",
            correctOption = "D",
            explanation = "Cümledeki \"those developments\" (bu gelişmeler) ifadesi, D seçeneğindeki \"assistive technologies, such as screen readers\" (ekran okuyucular gibi yardımcı teknolojiler) ile tam uyumludur: \"Engelli bireyler yardımcı teknolojilerden yararlansalar da, bu gelişmelere uyumsuz web siteleri ve uygulamalar nedeniyle dijital erişilebilirlikte zorlanmaktadırlar.\"",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "th7_t5_q26",
            unitTitle = "Theme 7: Society & Community",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "26. One of the most fundamental principles of gender equality and workplace justice is equal pay for equal work; ----.",
            optionA = "as a consequence, many women are increasingly showing up in leadership roles in a diverse variety of industries",
            optionB = "hence, employers must establish practices to ensure all employees are paid fairly, regardless of gender",
            optionC = "furthermore, addressing only pay gaps is unlikely to solve all concerns related to inequalities between genders",
            optionD = "nevertheless, it is essential to provide women with equitable representation in positions of managements",
            optionE = "that is, creating an environment that promotes respect and tolerance is crucial for achieving true equality",
            correctOption = "B",
            explanation = "\"hence\" (bu nedenle / dolayısıyla): Eşit işe eşit ücret ilkesinden yola çıkarak işverenlerin cinsiyete bakılmaksızın tüm çalışanlara adil ödeme yapılmasını sağlayacak uygulamalar geliştirmesi gerektiğini sonuç olarak bağlar.",
            illustrationEmoji = "⚖️"
        ),
        Grade8TestQuestion(
            id = "th7_t5_q27",
            unitTitle = "Theme 7: Society & Community",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "27. ----, they must still prioritise capacity building and education to ensure lasting self-reliance.",
            optionA = "Although rural development programmes might face challenges in terms of funding and resources",
            optionB = "Since investing in rural people is essential for sustainable development and poverty reduction",
            optionC = "If the economic potential of rural communities is often neglected due to a lack of access to resources",
            optionD = "Once rural areas’ vitality is increased through different kinds of projects that strengthen collaboration",
            optionE = "Unless rural areas are coming up with their own creative ideas to address opportunities as well as issues",
            correctOption = "A",
            explanation = "\"Although... they must still...\" zıtlık kalıbı: Kırsal kalkınma programları finansman ve kaynak açısından zorluklarla karşılaşabilse de, kalıcı kendi kendine yetebilmeyi sağlamak için yine de kapasite geliştirme ve eğitimi öncelemelidirler.",
            illustrationEmoji = "🌾"
        ),
        Grade8TestQuestion(
            id = "th7_t5_q28",
            unitTitle = "Theme 7: Society & Community",
            promptText = "21. - 28. sorularda, verilen cümleyi uygun şekilde tamamlayan ifadeyi bulunuz.",
            questionText = "28. Initiatives should be introduced to recognise and appreciate older individuals’ contributions ----.",
            optionA = "due to the perception that they are resistant to change and have difficulty learning new skills",
            optionB = "even if they have a lot to share about making life more rewarding and fair for all age groups",
            optionC = "whereas they should decide the timing and pace of their departure from the labour force",
            optionD = "in order that they feel included and valued within the workplace environment",
            optionE = "despite the fact that they have dedicated years of service and expertise to their respective fields",
            correctOption = "D",
            explanation = "\"in order that...\" (-sin diye, amacıyla): Yaşlı bireylerin katkılarını tanımak ve takdir etmek için girişimler başlatılmalıdır ki işyeri ortamında kendilerini dahil edilmiş ve değerli hissetsinler.",
            illustrationEmoji = "👴"
        ),
        Grade8TestQuestion(
            id = "th7_t5_q29",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_STORYTELLING,
            questionText = "29. What can be understood from the passage about the significance of storytelling in the past?",
            optionA = "Storytelling was primarily used as a form of entertainment and had little impact on cultural preservation.",
            optionB = "The transfer of cultural knowledge through storytelling was a bit incidental and not its main purpose.",
            optionC = "Storytelling had a crucial role in sustaining a community’s legacy and fostering a common sense of identity.",
            optionD = "The function of storytelling changed significantly with writing and started to lose its importance in life.",
            optionE = "It was the development of modern technology that allowed storytelling to truly influence communities.",
            correctOption = "C",
            explanation = "Parçada \"It enabled communities to pass down knowledge and traditions from one generation to the next and helped shape the collective identity of a group\" denmektedir. C seçeneğindeki \"sustaining a community’s legacy and fostering a common sense of identity\" bu anlamı doğrudan karşılar.",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "th7_t5_q30",
            unitTitle = "Theme 7: Society & Community",
            promptText = PASSAGE_STORYTELLING,
            questionText = "30. The underlined word ‘advent’ is closest in meaning to ----.",
            optionA = "invasion",
            optionB = "arrival",
            optionC = "decline",
            optionD = "failure",
            optionE = "concern",
            correctOption = "B",
            explanation = "\"advent\" kelimesi \"varış, geliş, ortaya çıkış\" anlamına gelmekte olup \"arrival\" (geliş) kelimesine en yakındır (\"Even with the advent of writing\" = Yazının ortaya çıkışıyla bile).",
            illustrationEmoji = "✍️"
        )
    )
}
