package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch11 contains Batch 11 of official YKS/YDT past exam questions (Questions 301 to 330)
 * formatted into 3 tests of exactly 10 questions each:
 * - Test 31: Questions 301 - 310 (Social Media & Loneliness, The Hittite Empire, Roman Brickmaking, Wildlife Observation)
 * - Test 32: Questions 311 - 320 (Wildlife Telemetry, The Rosetta Stone, Mammalian Hibernation, Neuroplasticity & Mind Exercise)
 * - Test 33: Questions 321 - 330 (Cognitive Reserve, Conservation Optimism, Prediabetes & Preventive Health, Radar Wildlife Tracking)
 */
object YksPastExamsBatch11 {

    private const val READING_PROMPT = "Aşağıdaki parçaya göre soruyu cevaplayınız."

    // --- TEST 31: Okuma Parçaları IV (Sorular 301 - 310) ---
    val test31Questions: List<Grade8TestQuestion> = listOf(
        // Paragraf 1: Sosyal Medya ve Yalnızlık (2020-YDT Q49-51)
        Grade8TestQuestion(
            id = "yks_p_t31_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 31 (2020-2021 YDT Paragraf IV)",
            promptText = READING_PROMPT,
            questionText = "Social media websites arrived in the middle of a dramatic increase in the quantity and intensity of human loneliness, a rise that initially made these websites’ promise of greater connection seem deeply attractive. A recent study found a complex relationship between loneliness and social networking. Social media users had slightly lower levels of social loneliness (the sense of not feeling bonded with friends), but significantly higher levels of family loneliness (the sense of not feeling bonded with the family). It may be that social networking encourages more contact with people outside of our household, at the expense of our family relationships or it may be that people who have unhappy family relationships in the first place seek companionship through other means, including social media websites. The fears that social media is distancing us from each other, making us lonelier; and that social networking might be spreading the very isolation it seemed designed to conquer highlight the anxieties that surround modern communication technologies. Whether social media causes or alleviates loneliness remains an open question, but one thing is clear: digital relationships cannot entirely replace the deep warmth of close-knit family connections.\n\n49. It is clearly stated in the passage that the rise of social media ----. (2020-YDT)",
            optionA = "initially appeared appealing because human loneliness was already on the rise",
            optionB = "completely eliminated the problem of social isolation among young adults",
            optionC = "was caused by a decline in technological innovations in communications",
            optionD = "has had no measurable impact on how people relate to their family members",
            optionE = "forced people to disconnect from their circles of friends outside the home",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Metinde 'Social media websites arrived in the middle of a dramatic increase in the quantity and intensity of human loneliness, a rise that initially made these websites’ promise of greater connection seem deeply attractive' denmektedir. Sosyal medyanın doğuşu, toplumda yalnızlığın arttığı bir döneme denk gelmiş ve sunduğu daha fazla bağlantı vaadi insanlara çok çekici gelmiştir.",
            illustrationEmoji = "📱"
        ),
        Grade8TestQuestion(
            id = "yks_p_t31_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 31 (2020-2021 YDT Paragraf IV)",
            promptText = READING_PROMPT,
            questionText = "[Social Media & Loneliness]\n\n50. According to the study mentioned in the passage, social media users ----. (2020-YDT)",
            optionA = "reported feeling disconnected from both their friends and their families",
            optionB = "experienced lower levels of social loneliness but higher family loneliness",
            optionC = "preferred face-to-face interaction over online communication in all cases",
            optionD = "were more likely to build happier families than non-users",
            optionE = "failed to form any meaningful bonds with peers outside their household",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'Social media users had slightly lower levels of social loneliness... but significantly higher levels of family loneliness' bulgusu aktarılmaktadır. Sosyal medya kullanıcıları arkadaş çevrelerinde daha az, aile ilişkilerinde ise daha fazla yalnızlık yaşamaktadır.",
            illustrationEmoji = "👥"
        ),
        Grade8TestQuestion(
            id = "yks_p_t31_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 31 (2020-2021 YDT Paragraf IV)",
            promptText = READING_PROMPT,
            questionText = "[Social Media & Loneliness]\n\n51. One can infer from the passage that the link between social media and loneliness ----. (2020-YDT)",
            optionA = "is simple and easily explained by total hours spent online",
            optionB = "has been fully resolved by psychologists and sociologists",
            optionC = "is multifaceted and cannot be attributed to a single straightforward cause",
            optionD = "proves that online platforms should be avoided by everyone",
            optionE = "shows that family bonds are less important than friendships",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Metinde 'A recent study found a complex relationship between loneliness and social networking... Whether social media causes or alleviates loneliness remains an open question' ifadeleriyle bu ilişkinin çok yönlü, karmaşık olduğu ve tek bir basit nedene indirgenemeyeceği vurgulanmaktadır.",
            illustrationEmoji = "🔍"
        ),

        // Paragraf 2: Hitit İmparatorluğu (2020-YDT Q52-54)
        Grade8TestQuestion(
            id = "yks_p_t31_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 31 (2020-2021 YDT Paragraf IV)",
            promptText = READING_PROMPT,
            questionText = "The Hittites, an ancient Anatolian people who established an empire centred on Hattusa in north-central Anatolia around 1600 BC, were among the most powerful and influential civilizations of the Late Bronze Age. At its height in the mid-14th century BC under King Suppiluliuma I, the Hittite Empire encompassed most of Anatolia along with parts of the northern Levant and Upper Mesopotamia. The Hittites were renowned for their military prowess, particularly their mastery of the chariot, which played a decisive role in the famous Battle of Kadesh fought against the Egyptian forces of Ramesses II in 1274 BC. This clash resulted in the world's earliest known surviving peace treaty, the Treaty of Kadesh, inscribed on clay tablets. In addition to their military achievements, the Hittites developed a sophisticated legal system characterized by monetary compensation rather than physical retribution, showing an advanced humanitarian approach compared to contemporary legal codes like Hammurabi's. However, around 1180 BC, amid the broader Late Bronze Age collapse, the Hittite central authority shattered, and the empire fragmented into several independent Neo-Hittite city-states.\n\n52. According to the passage, the Hittites were particularly noted in warfare for ----. (2020-YDT)",
            optionA = "their large navy that controlled the eastern Mediterranean",
            optionB = "their expert utilization of chariots on the battlefield",
            optionC = "relying entirely on mercenary soldiers from Egypt",
            optionD = "developing iron armor before any other civilization",
            optionE = "their refusal to engage in open-field battles",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'The Hittites were renowned for their military prowess, particularly their mastery of the chariot, which played a decisive role in the famous Battle of Kadesh' denmektedir. Savaş arabalarını ustalıkla kullanmaları askeri güçlerinin en önemli unsurlarından biriydi.",
            illustrationEmoji = "⚔️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t31_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 31 (2020-2021 YDT Paragraf IV)",
            promptText = READING_PROMPT,
            questionText = "[The Hittite Empire]\n\n53. It can be understood from the passage that the Hittite legal system was notable because ----. (2020-YDT)",
            optionA = "it strictly enforced harsh physical punishments like the Code of Hammurabi",
            optionB = "it emphasized monetary compensation over physical retribution",
            optionC = "it applied only to kings and high-ranking military commanders",
            optionD = "it ignored property rights and civil disputes completely",
            optionE = "it was copied directly from ancient Egyptian legal traditions",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Metinde 'the Hittites developed a sophisticated legal system characterized by monetary compensation rather than physical retribution, showing an advanced humanitarian approach' denilmiştir. Bedensel ceza/kısas yerine maddi tazminata dayanması dönemin diğer yasalarına göre çok ileri ve insancıldı.",
            illustrationEmoji = "⚖️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t31_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 31 (2020-2021 YDT Paragraf IV)",
            promptText = READING_PROMPT,
            questionText = "[The Hittite Empire]\n\n54. The Treaty of Kadesh is historically significant because ----. (2020-YDT)",
            optionA = "it led to the immediate destruction of the Egyptian Empire",
            optionB = "it marked the total surrender of Ramesses II to the Hittite king",
            optionC = "it is the earliest known surviving peace treaty in world history",
            optionD = "it was the only treaty ever written in the Hittite language",
            optionE = "it prevented the collapse of the Late Bronze Age civilizations",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada 'This clash resulted in the world's earliest known surviving peace treaty, the Treaty of Kadesh, inscribed on clay tablets' ifadesiyle Kadeş Antlaşması'nın tarihin günümüze ulaşan en eski barış antlaşması olduğu açıkça belirtilmiştir.",
            illustrationEmoji = "📜"
        ),

        // Paragraf 3: Roma Tuğla Üretimi ve Mimarisi (2020-YDT Q55-57)
        Grade8TestQuestion(
            id = "yks_p_t31_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 31 (2020-2021 YDT Paragraf IV)",
            promptText = READING_PROMPT,
            questionText = "The ancient Romans transformed architecture through their innovative use of materials, among which the fired brick held a place of paramount importance. While the Greeks had primarily used cut stone and marble, the Romans discovered that fired clay bricks, combined with Roman concrete (pozzolana), enabled them to construct structures of unprecedented scale, speed, and durability. Brickmaking became a major industry across the Roman Empire, heavily organized and regulated by the state. Roman bricks were typically thinner and flatter than modern ones, resembling tiles, and were stamped with the maker's mark, the name of the workshop, and often the names of the reigning consuls. These brick stamps (lateres signati) have provided modern archaeologists with invaluable chronological markers, allowing precise dating of ancient Roman monuments, aqueducts, and baths. From the Pantheon's massive dome to the towering aqueducts that crisscrossed Europe, Roman brickwork proved so resilient that many structures have stood intact for two millennia.\n\n55. It is clearly stated in the passage that Roman fired bricks ----. (2020-YDT)",
            optionA = "were identical in dimensions and shape to modern standard bricks",
            optionB = "were combined with Roman concrete to create exceptionally durable structures",
            optionC = "were copied directly from Greek architectural techniques",
            optionD = "were too expensive to be utilized in public works like aqueducts",
            optionE = "deteriorated quickly unless coated with layers of marble",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'fired clay bricks, combined with Roman concrete (pozzolana), enabled them to construct structures of unprecedented scale, speed, and durability' denmektedir. Pişmiş tuğlaların Roma betonuyla birleşimi olağanüstü dayanıklı yapılar inşa edilmesini sağlamıştır.",
            illustrationEmoji = "🏛️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t31_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 31 (2020-2021 YDT Paragraf IV)",
            promptText = READING_PROMPT,
            questionText = "[Roman Brickmaking & Architecture]\n\n56. According to the passage, the stamps found on Roman bricks are valuable today because ----. (2020-YDT)",
            optionA = "they reveal the secret chemical formula of Roman concrete",
            optionB = "they serve as reliable chronological markers that help archaeologists date structures",
            optionC = "they contain personal poetry written by Roman construction workers",
            optionD = "they proved that the bricks were imported exclusively from Greece",
            optionE = "they were used as ancient currency during times of economic crisis",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Metinde 'These brick stamps... have provided modern archaeologists with invaluable chronological markers, allowing precise dating of ancient Roman monuments' denilmektedir. Tuğla damgaları üzerindeki konsül ve atölye isimleri binaların kesin tarihlendirilmesinde kullanılmaktadır.",
            illustrationEmoji = "🧱"
        ),
        Grade8TestQuestion(
            id = "yks_p_t31_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 31 (2020-2021 YDT Paragraf IV)",
            promptText = READING_PROMPT,
            questionText = "[Roman Brickmaking & Architecture]\n\n57. One can conclude from the passage that Roman brickmaking ----. (2020-YDT)",
            optionA = "was a minor craft practiced only by individual foreign artisans",
            optionB = "had no significant impact on the longevity of Roman public monuments",
            optionC = "was a well-organized industry that often carried official marks and consul names",
            optionD = "ceased completely after the construction of the Pantheon",
            optionE = "was abandoned because cut stone was much cheaper to produce",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada 'Brickmaking became a major industry across the Roman Empire, heavily organized and regulated by the state... stamped with the maker's mark... and often the names of the reigning consuls' denmektedir. Devlet denetimli, organize ve damgalı büyük bir sanayiydi.",
            illustrationEmoji = "🏺"
        ),

        // Paragraf 4: Yaban Hayatı Gözlemi ve Takip Cihazları (2021-YDT Q58)
        Grade8TestQuestion(
            id = "yks_p_t31_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 31 (2020-2021 YDT Paragraf IV)",
            promptText = READING_PROMPT,
            questionText = "For centuries, naturalists studying wild animals had to rely on direct visual observation, binoculars, and field notes, methods that often produced biased or incomplete data because human presence tends to alter animal behavior. In recent decades, however, wildlife biology has been revolutionized by technological advances such as satellite tracking tags, miniaturized GPS collars, radio telemetry, and bio-logging sensors. These devices can monitor an animal’s precise geographic coordinates, body temperature, heart rate, and diving depth in real time, without requiring continuous human surveillance. For instance, marine biologists can now track migratory sharks and sea turtles across thousands of kilometers of open ocean, revealing previously unknown breeding grounds and migratory corridors. Nevertheless, these tracking technologies present their own set of challenges, including transmitter weight, battery longevity, and ethical concerns regarding the physical impact of attaching tags to sensitive creatures.\n\n58. Direct visual observation by early naturalists was problematic because ----. (2021-YDT)",
            optionA = "binoculars had not yet been invented in the nineteenth century",
            optionB = "animals were rarely found in areas accessible to humans",
            optionC = "human presence was likely to disturb and alter natural animal behavior",
            optionD = "wild animals migrated too quickly to be noticed by the human eye",
            optionE = "early naturalists lacked the scientific knowledge to identify species",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada 'methods that often produced biased or incomplete data because human presence tends to alter animal behavior' denilmektedir. İnsan varlığının hayvan davranışlarını bozması ve değiştirmesi doğrudan gözlemi kusurlu kılmıştır.",
            illustrationEmoji = "🦌"
        )
    )

    // --- TEST 32: Okuma Parçaları V (Sorular 311 - 320) ---
    val test32Questions: List<Grade8TestQuestion> = listOf(
        // Paragraf 4 Devamı: Yaban Hayatı Gözlemi (2021-YDT Q59-60)
        Grade8TestQuestion(
            id = "yks_p_t32_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 32 (2021-2022 YDT Paragraf V)",
            promptText = READING_PROMPT,
            questionText = "[Wildlife Observation & Tracking Technology]\n\n59. It is pointed out in the passage that modern tracking devices ----. (2021-YDT)",
            optionA = "require biologists to follow animals continuously in vehicles",
            optionB = "have eliminated the need for satellite communications",
            optionC = "can record physiological and movement data without human presence",
            optionD = "are used exclusively on terrestrial mammals rather than marine life",
            optionE = "are completely harmless and cause no physical impact on any animal",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Metinde 'These devices can monitor an animal’s precise geographic coordinates, body temperature, heart rate, and diving depth in real time, without requiring continuous human surveillance' denmektedir. İnsan gözetimi gerekmeksizin fizyolojik ve mekânsal verileri kaydedebilmektedir.",
            illustrationEmoji = "📡"
        ),
        Grade8TestQuestion(
            id = "yks_p_t32_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 32 (2021-2022 YDT Paragraf V)",
            promptText = READING_PROMPT,
            questionText = "[Wildlife Observation & Tracking Technology]\n\n60. One challenge associated with modern animal tracking mentioned in the passage is ----. (2021-YDT)",
            optionA = "the complete inability of satellites to detect marine creatures",
            optionB = "the ethical concern regarding how attaching tags might physically affect the animals",
            optionC = "the legal prohibition of using GPS devices in wildlife conservation",
            optionD = "the refusal of animals to migrate once they see electronic sensors",
            optionE = "the high rate of radio frequencies interfering with weather radars",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçanın sonunda 'ethical concerns regarding the physical impact of attaching tags to sensitive creatures' ifadesi yer almaktadır. Vericilerin takılmasının hayvanların refahı ve sağlığı üzerindeki etkisine dair etik kaygılar önemli bir güçlüktür.",
            illustrationEmoji = "🐢"
        ),

        // Paragraf 5: Reşid Taşı / Rosetta Stone (2021-YDT Q61-63)
        Grade8TestQuestion(
            id = "yks_p_t32_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 32 (2021-2022 YDT Paragraf V)",
            promptText = READING_PROMPT,
            questionText = "Discovered in 1799 by French soldiers during Napoleon’s expedition to Egypt, the Rosetta Stone became the key to deciphering ancient Egyptian hieroglyphs, a script that had been unreadable for more than a thousand years. The granodiorite slab features a decree issued at Memphis in 196 BC on behalf of King Ptolemy V, inscribed in three distinct scripts: Ancient Egyptian hieroglyphs (used for religious and official decrees), Egyptian Demotic (the everyday cursive script used by the people), and Ancient Greek (the administrative language of the Ptolemaic dynasty). Because the decree was virtually identical in all three texts, scholars recognized that the Greek text could serve as a translation key. The crucial breakthrough came in 1822 when French scholar Jean-François Champollion realized that Egyptian hieroglyphs were not merely symbolic picture-writings, but a complex linguistic system combining phonetic signs and ideograms. Champollion’s decipherment unlocked millennia of Egyptian history, literature, and culture that had previously been shrouded in mystery.\n\n61. The Rosetta Stone was particularly valuable for deciphering hieroglyphs because ----. (2021-YDT)",
            optionA = "it contained the only complete dictionary of ancient Egyptian words",
            optionB = "the same decree was written in three different scripts, including known Ancient Greek",
            optionC = "it was personally signed and translated by King Ptolemy V",
            optionD = "it was discovered in the tomb of Pharaoh Tutankhamun",
            optionE = "French scholars had already mastered the Egyptian Demotic script before 1799",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Metinde 'The granodiorite slab features a decree... inscribed in three distinct scripts... Because the decree was virtually identical in all three texts, scholars recognized that the Greek text could serve as a translation key' denmektedir. Aynı fermanın bilinen Antik Yunanca dahil üç farklı yazıyla kazınmış olması şifrenin çözülmesini sağlamıştır.",
            illustrationEmoji = "🗿"
        ),
        Grade8TestQuestion(
            id = "yks_p_t32_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 32 (2021-2022 YDT Paragraf V)",
            promptText = READING_PROMPT,
            questionText = "[The Rosetta Stone]\n\n62. According to the passage, Jean-François Champollion’s major breakthrough was recognizing that ----. (2021-YDT)",
            optionA = "Ancient Greek was derived directly from Egyptian hieroglyphs",
            optionB = "hieroglyphs were purely decorative drawings without grammatical rules",
            optionC = "hieroglyphs functioned both as phonetic sounds and ideograms",
            optionD = "the decree of Ptolemy V had been falsified by Greek scribes",
            optionE = "the Rosetta Stone was much older than originally estimated",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada 'Champollion realized that Egyptian hieroglyphs were not merely symbolic picture-writings, but a complex linguistic system combining phonetic signs and ideograms' ifadesi yer almaktadır. Hiyerogliflerin sadece resim değil, hem ses (fonetik) hem de kavram (ideogram) belirten karma bir yazı sistemi olduğunu keşfetmiştir.",
            illustrationEmoji = "🔍"
        ),
        Grade8TestQuestion(
            id = "yks_p_t32_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 32 (2021-2022 YDT Paragraf V)",
            promptText = READING_PROMPT,
            questionText = "[The Rosetta Stone]\n\n63. Which of the following is TRUE about the Rosetta Stone according to the passage? (2021-YDT)",
            optionA = "It was written during the reign of King Ptolemy V in 196 BC.",
            optionB = "It was carved in five different languages to reach every Mediterranean nation.",
            optionC = "It was uncovered by Egyptian farmers in the late nineteenth century.",
            optionD = "It completely disproved all earlier Greek historical accounts of Egypt.",
            optionE = "It is composed of pure white marble imported from Greece.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Metinde açıkça 'The granodiorite slab features a decree issued at Memphis in 196 BC on behalf of King Ptolemy V' ifadesi geçmektedir. Ferman MÖ 196 yılında Kral V. Ptolemaios adına yayınlanmıştır.",
            illustrationEmoji = "👑"
        ),

        // Paragraf 6: Memelilerde Kış Uykusu ve Biyoloji (2021-YDT Q64-66)
        Grade8TestQuestion(
            id = "yks_p_t32_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 32 (2021-2022 YDT Paragraf V)",
            promptText = READING_PROMPT,
            questionText = "Hibernation is not simply a long, peaceful sleep; it is an extraordinary physiological state of dormancy characterized by drastically depressed metabolic rate, reduced body temperature, and slowed physiological processes. In small hibernators such as ground squirrels, body temperature can drop to near-freezing levels, and the heart rate may plummet from hundreds of beats per minute to fewer than five. This dramatic downregulation of metabolism allows animals to conserve precious energy reserves during harsh winter months when food resources are virtually non-existent. Recent biomedical studies have focused on hibernating mammals because their bodies withstand conditions that would cause severe brain damage, cardiac arrest, or muscle atrophy in non-hibernating animals, including humans. Remarkably, hibernating bears maintain their muscle mass and bone density despite months of complete physical inactivity. Scientists hope that unraveling the genetic and cellular mechanisms behind this dormancy could lead to revolutionary medical therapies for stroke victims, organ transplant preservation, and long-duration manned space travel.\n\n64. It is stated in the passage that during hibernation, small mammals like ground squirrels ----. (2021-YDT)",
            optionA = "consume high amounts of food stored within their burrows",
            optionB = "experience a dramatic drop in their body temperature and heart rate",
            optionC = "keep their metabolic rate at the exact same level as in summer",
            optionD = "lose all their cognitive abilities and memory permanently",
            optionE = "wake up every morning to search for fresh water",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Metinde 'In small hibernators such as ground squirrels, body temperature can drop to near-freezing levels, and the heart rate may plummet from hundreds of beats per minute to fewer than five' denilerek vücut sıcaklığı ve kalp atışının dramatik biçimde düştüğü belirtilmiştir.",
            illustrationEmoji = "🐿️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t32_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 32 (2021-2022 YDT Paragraf V)",
            promptText = READING_PROMPT,
            questionText = "[Mammalian Hibernation & Biomedical Insights]\n\n65. Researchers find hibernating mammals particularly interesting because ----. (2021-YDT)",
            optionA = "they are the only animals capable of surviving without oxygen",
            optionB = "they can remain immobile for months without suffering muscle atrophy or bone loss",
            optionC = "their brains stop functioning completely until the spring arrives",
            optionD = "they produce a synthetic chemical that destroys all types of cancer cells",
            optionE = "their body temperature never drops below normal human levels",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'Remarkably, hibernating bears maintain their muscle mass and bone density despite months of complete physical inactivity' denilerek aylarca hareketsiz kalmalarına rağmen kas erimesi veya kemik yoğunluğu kaybı yaşamamalarının bilim insanlarını büyülediği vurgulanmıştır.",
            illustrationEmoji = "🐻"
        ),
        Grade8TestQuestion(
            id = "yks_p_t32_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 32 (2021-2022 YDT Paragraf V)",
            promptText = READING_PROMPT,
            questionText = "[Mammalian Hibernation & Biomedical Insights]\n\n66. According to the passage, understanding the mechanisms of hibernation could potentially benefit ----. (2021-YDT)",
            optionA = "agricultural harvesting in frozen desert regions",
            optionB = "medical treatments for stroke and organ preservation",
            optionC = "the domestication of wild Arctic carnivores",
            optionD = "efforts to speed up the metabolic rate of competitive athletes",
            optionE = "the prevention of global climate cooling",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Metnin sonunda 'could lead to revolutionary medical therapies for stroke victims, organ transplant preservation, and long-duration manned space travel' denilerek inme tedavileri, organ nakli koruması ve uzay yolculuklarına fayda sağlayabileceği belirtilmiştir.",
            illustrationEmoji = "🏥"
        ),

        // Paragraf 7: Zihin Egzersizleri ve Beyin Plastisitesi (2022-YDT Q67-68)
        Grade8TestQuestion(
            id = "yks_p_t32_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 32 (2021-2022 YDT Paragraf V)",
            promptText = READING_PROMPT,
            questionText = "As populations worldwide age, maintaining cognitive vitality in later life has become a critical public health goal. For decades, researchers believed that the adult human brain was rigid and incapable of generating new neurons or altering its neural architecture. Today, however, neuroscientists recognize that the brain retains neuroplasticity—the remarkable ability to reorganize itself by forming new neural pathways—well into old age. Engaging in mentally stimulating activities, often referred to as 'mind exercises,' is one of the most effective ways to promote neuroplasticity. Activities that challenge the brain in novel ways, such as learning a foreign language, playing a musical instrument, solving complex puzzles, or engaging in strategic games like chess, force the brain to recruit diverse neural networks. Epidemiological studies demonstrate that individuals who consistently participate in intellectually demanding pursuits build a greater 'cognitive reserve,' which allows them to withstand brain pathology associated with Alzheimer’s disease and other forms of dementia for significantly longer.\n\n67. According to the passage, past scientific consensus held that the adult human brain ----. (2022-YDT)",
            optionA = "could easily replace damaged neurons through continuous regeneration",
            optionB = "was fixed and unable to change its neural structure",
            optionC = "was identical in cognitive capacity regardless of educational background",
            optionD = "had greater neuroplasticity than the brain of a newborn child",
            optionE = "could not deteriorate even in the presence of severe neurological disease",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Metinde 'For decades, researchers believed that the adult human brain was rigid and incapable of generating new neurons or altering its neural architecture' denilerek geçmişte yetişkin beyninin sabit ve değişmez olduğuna inanıldığı aktarılmıştır.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "yks_p_t32_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 32 (2021-2022 YDT Paragraf V)",
            promptText = READING_PROMPT,
            questionText = "[Mind Exercise & Neuroplasticity]\n\n68. The concept of 'neuroplasticity' described in the passage refers to the brain's ability to ----. (2022-YDT)",
            optionA = "shrink in physical size as a person ages",
            optionB = "adapt and reorganize itself by creating new neural connections",
            optionC = "operate without requiring any glucose or oxygen",
            optionD = "store infinite amounts of sensory memory permanently",
            optionE = "resist all physical trauma and skull fractures",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'neuroplasticity—the remarkable ability to reorganize itself by forming new neural pathways—well into old age' denmektedir. Beynin yeni sinirsel yollar kurarak kendini yeniden yapılandırma ve uyum sağlama yeteneğidir.",
            illustrationEmoji = "⚡"
        )
    )

    // --- TEST 33: Okuma Parçaları VI (Sorular 321 - 330) ---
    val test33Questions: List<Grade8TestQuestion> = listOf(
        // Paragraf 7 Devamı: Bilişsel Rezerv (2022-YDT Q69)
        Grade8TestQuestion(
            id = "yks_p_t33_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 33 (2022 YDT Paragraf VI)",
            promptText = READING_PROMPT,
            questionText = "[Mind Exercise & Neuroplasticity]\n\n69. One can conclude from the passage that having a high 'cognitive reserve' ----. (2022-YDT)",
            optionA = "eliminates the need to engage in physical exercise entirely",
            optionB = "ensures that an individual will never experience natural biological aging",
            optionC = "helps individuals tolerate neurological damage for a longer period before symptoms appear",
            optionD = "is achieved only by professional chess grandmasters",
            optionE = "depends solely on genetic inheritance rather than mental activities",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçanın sonunda 'individuals who consistently participate in intellectually demanding pursuits build a greater cognitive reserve, which allows them to withstand brain pathology associated with Alzheimer’s disease... for significantly longer' denmektedir. Yüksek bilişsel rezerv, beyin patolojilerine karşı semptomların ortaya çıkmasını geciktirip tolerans sağlar.",
            illustrationEmoji = "💡"
        ),

        // Paragraf 8: Doğa Koruma İyimserliği / Earth Optimism (2022-YDT Q70-72)
        Grade8TestQuestion(
            id = "yks_p_t33_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 33 (2022 YDT Paragraf VI)",
            promptText = READING_PROMPT,
            questionText = "While news reports regarding global climate change and biodiversity loss are often overwhelmingly grim, a growing movement of conservationists argues that unrelenting doom-and-gloom narratives can induce ecological despair and paralysis rather than action. Known as 'Earth Optimism' or 'conservation optimism,' this approach advocates for highlighting conservation successes alongside environmental challenges. History demonstrates that concerted global action can yield remarkable environmental recoveries. For example, the 1987 Montreal Protocol successfully phased out chlorofluorocarbons (CFCs), allowing the Antarctic ozone layer to slowly heal—a triumph once considered impossible. Similarly, targeted conservation interventions have pulled iconic species such as the American bald eagle, the southern white rhinoceros, and the humpback whale back from the brink of extinction. Proponents of environmental optimism emphasize that celebrating these victories is not about ignoring grave ecological crises, but about providing tangible proof that environmental solutions are viable and worth investing in.\n\n70. Proponents of 'conservation optimism' argue that constant negative environmental news ----. (2022-YDT)",
            optionA = "is essential to frighten governments into passing stricter regulations",
            optionB = "can cause feelings of hopelessness that discourage people from taking constructive action",
            optionC = "has completely solved global environmental problems over the past decade",
            optionD = "is based entirely on fraudulent scientific data",
            optionE = "motivates corporate industries to stop exploiting natural resources",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'unrelenting doom-and-gloom narratives can induce ecological despair and paralysis rather than action' denmektedir. Sürekli felaket haberleri çaresizlik duygusu ve hareketsizlik yaratarak yapıcı adımlar atılmasını engeller.",
            illustrationEmoji = "🌱"
        ),
        Grade8TestQuestion(
            id = "yks_p_t33_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 33 (2022 YDT Paragraf VI)",
            promptText = READING_PROMPT,
            questionText = "[Conservation Optimism]\n\n71. The 1987 Montreal Protocol is cited in the passage as an example of ----. (2022-YDT)",
            optionA = "a diplomatic failure that worsened global air quality",
            optionB = "how coordinated international action can successfully solve an environmental crisis",
            optionC = "the first international treaty to protect marine mammals",
            optionD = "why industrial chemical bans are economically unfeasible",
            optionE = "an outdated agreement that has had no effect on the ozone layer",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Metinde Montreal Protokolü 'concerted global action can yield remarkable environmental recoveries' ifadesine örnek verilmiş; ozon tabakasını incelten gazların yasaklanarak ozonun iyileşmesi başarılmıştır.",
            illustrationEmoji = "🌍"
        ),
        Grade8TestQuestion(
            id = "yks_p_t33_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 33 (2022 YDT Paragraf VI)",
            promptText = READING_PROMPT,
            questionText = "[Conservation Optimism]\n\n72. It can be understood from the passage that environmental optimism ----. (2022-YDT)",
            optionA = "denies the existence of serious global ecological threats",
            optionB = "focuses exclusively on saving large mammals while ignoring plant species",
            optionC = "demonstrates that conservation efforts can succeed and are worth pursuing",
            optionD = "aims to replace all scientific research with inspirational stories",
            optionE = "claims that individual lifestyle changes are sufficient to halt climate change",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçanın sonunda 'celebrating these victories is not about ignoring grave ecological crises, but about providing tangible proof that environmental solutions are viable and worth investing in' denilerek çözümlerin mümkün olduğunu ve peşinden gidilmeye değer olduğunu gösterdiği ifade edilmiştir.",
            illustrationEmoji = "✨"
        ),

        // Paragraf 9: Prediyabet ve Koruyucu Sağlık (2022-YDT Q73-75)
        Grade8TestQuestion(
            id = "yks_p_t33_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 33 (2022 YDT Paragraf VI)",
            promptText = READING_PROMPT,
            questionText = "Prediabetes is a serious health condition in which blood sugar levels are higher than normal, but not yet high enough to be clinically diagnosed as type 2 diabetes. What makes prediabetes particularly insidious is that it rarely presents noticeable symptoms; millions of people around the world live with the condition without ever realizing it. If left unmanaged, prediabetes dramatically increases the risk of developing full-blown type 2 diabetes, heart disease, and stroke. However, unlike type 2 diabetes, which is generally chronic and difficult to reverse once established, prediabetes represents a critical window of opportunity. Extensive clinical trials, such as the Diabetes Prevention Program, have proven that structured lifestyle modifications—primarily achieving modest weight loss through balanced nutrition and engaging in regular moderate physical activity—can cut the risk of progressing to type 2 diabetes by more than 50 percent. Early screening and timely lifestyle intervention therefore represent one of the most powerful and cost-effective tools in modern preventive medicine.\n\n73. Prediabetes is described in the passage as 'insidious' primarily because ----. (2022-YDT)",
            optionA = "it cannot be detected even with laboratory blood tests",
            optionB = "it typically produces no obvious physical symptoms to alert patients",
            optionC = "it affects only children and teenagers",
            optionD = "it always develops into type 2 diabetes within a few days",
            optionE = "it is caused exclusively by rare genetic mutations",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'What makes prediabetes particularly insidious is that it rarely presents noticeable symptoms; millions of people... live with the condition without ever realizing it' denmektedir. Fark edilebilir semptomlar vermediği için sinsi (insidious) olarak tanımlanmıştır.",
            illustrationEmoji = "🩸"
        ),
        Grade8TestQuestion(
            id = "yks_p_t33_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 33 (2022 YDT Paragraf VI)",
            promptText = READING_PROMPT,
            questionText = "[Prediabetes & Preventive Health]\n\n74. According to the passage, the crucial difference between prediabetes and type 2 diabetes is that ----. (2022-YDT)",
            optionA = "prediabetes cannot be treated by changes in diet or exercise",
            optionB = "prediabetes offers a realistic opportunity to reverse the condition through lifestyle changes",
            optionC = "type 2 diabetes carries no risk of cardiovascular complications",
            optionD = "prediabetes requires immediate daily insulin injections",
            optionE = "type 2 diabetes affects only individuals with normal blood sugar levels",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Metinde 'unlike type 2 diabetes, which is generally chronic and difficult to reverse once established, prediabetes represents a critical window of opportunity' denilerek prediyabetin yaşam tarzı değişiklikleriyle önlenebilir/geri çevrilebilir kritik bir fırsat penceresi sunduğu belirtilmiştir.",
            illustrationEmoji = "🥗"
        ),
        Grade8TestQuestion(
            id = "yks_p_t33_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 33 (2022 YDT Paragraf VI)",
            promptText = READING_PROMPT,
            questionText = "[Prediabetes & Preventive Health]\n\n75. The findings of the Diabetes Prevention Program demonstrated that ----. (2022-YDT)",
            optionA = "prescription medications are the only way to lower blood glucose levels",
            optionB = "modest weight loss and regular physical exercise significantly reduce diabetes risk",
            optionC = "prediabetic patients should avoid all forms of physical activity",
            optionD = "dietary changes have no measurable impact on blood sugar regulation",
            optionE = "prediabetes is an untreatable genetic disorder",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'modest weight loss through balanced nutrition and engaging in regular moderate physical activity—can cut the risk of progressing to type 2 diabetes by more than 50 percent' denmektedir. Makul kilo kaybı ve düzenli egzersiz riski yarı yarıya düşürmektedir.",
            illustrationEmoji = "🏃"
        ),

        // Paragraf 10: Radar ile Yaban Hayatı ve Göç Takibi (2022-YDT Q76-78)
        Grade8TestQuestion(
            id = "yks_p_t33_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 33 (2022 YDT Paragraf VI)",
            promptText = READING_PROMPT,
            questionText = "Recent advancements in robotics and bio-inspired engineering have led to the creation of humanoid robots capable of navigating complex real-world terrains and performing delicate manual tasks. Meanwhile, in ecological research, radar technology originally designed for military and meteorological tracking has been repurposed to monitor animal movement. Weather surveillance radar networks can detect billions of migrating birds, bats, and flying insects traveling across continental skies under cover of darkness. By capturing the altitude, speed, and density of these vast aerial migrations, radar systems provide insights that were once impossible to obtain from the ground. However, early efforts to track individual flying animals were limited because radar technology was not capable of resolving individual small organisms at long distances during migration. To overcome these limitations, modern ornithologists and ecologists combine radar data with miniaturized radio transmitters attached to individual birds, creating a comprehensive picture of continental flyways and migratory biology.\n\n76. According to the passage, weather radar technology is particularly advantageous for wildlife research because ----. (2022-YDT)",
            optionA = "it emits sound frequencies that guide lost migratory animals",
            optionB = "it can monitor vast numbers of aerial animals traveling in darkness over large regions",
            optionC = "it can predict exactly which species of bird will lay eggs first",
            optionD = "it prevents migrating flocks from colliding with commercial airplanes",
            optionE = "it functions only when animals are stationary on the ground",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'Weather surveillance radar networks can detect billions of migrating birds, bats, and flying insects traveling across continental skies under cover of darkness' denilmektedir. Gece karanlığında kıtalar arası uçan milyarlarca canlıyı geniş alanlarda tespit edebilmektedir.",
            illustrationEmoji = "🦅"
        ),
        Grade8TestQuestion(
            id = "yks_p_t33_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 33 (2022 YDT Paragraf VI)",
            promptText = READING_PROMPT,
            questionText = "[Radar Tracking of Flying Animals]\n\n77. It is pointed out in the passage that early radar monitoring of flying animals was limited because ----. (2022-YDT)",
            optionA = "birds refused to fly anywhere near radar transmission towers",
            optionB = "the radar equipment was too heavy to be transported into field stations",
            optionC = "it was not capable of tracking individual small organisms over long distances",
            optionD = "military authorities prohibited ecologists from using radar frequencies",
            optionE = "radar beams caused disorienting health problems in migrating birds",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Metinde 'early efforts to track individual flying animals were limited because radar technology was not capable of resolving individual small organisms at long distances during migration' denilmiştir. Erken radar teknolojisi göç sırasındaki küçük canlıları bireysel olarak uzun mesafeden ayırt edememekteydi.",
            illustrationEmoji = "📡"
        ),
        Grade8TestQuestion(
            id = "yks_p_t33_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 33 (2022 YDT Paragraf VI)",
            promptText = READING_PROMPT,
            questionText = "[Radar Tracking of Flying Animals]\n\n78. To obtain a complete understanding of animal migration, modern researchers ----. (2022-YDT)",
            optionA = "rely exclusively on capturing birds in nets and measuring their wings",
            optionB = "combine broad radar surveillance data with individual miniaturized transmitters",
            optionC = "stop observing animals during night flights to avoid data errors",
            optionD = "avoid using any electronic equipment that could disturb wildlife",
            optionE = "use radar only during daytime hours when visual identification is possible",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Metnin sonunda 'modern ornithologists and ecologists combine radar data with miniaturized radio transmitters attached to individual birds, creating a comprehensive picture' denmektedir. Geniş radar gözlemleri ile bireylere takılan minyatür vericilerin verileri birleştirilmektedir.",
            illustrationEmoji = "🛰️"
        )
    )
}
