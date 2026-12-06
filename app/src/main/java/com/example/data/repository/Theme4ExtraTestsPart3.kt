package com.example.data.repository

import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * Extra Tests for Theme 4: History and Civilisation (Tarih ve Medeniyet)
 * Batch 3: Test 9, Test 10, Test 11 (Questions 61 - 90)
 */
object Theme4ExtraTestsPart3 {

    val test9Questions: List<Grade8TestQuestion> = listOf(
        // Q61 - Situational Dialogue: Inca Civilisation
        Grade8TestQuestion(
            id = "th4_t9_q61",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """61. You are a History department student and have a keen interest in the Inca civilisation. When you visit Cusco, the historic capital of the Inca Empire, you meet a local historian. To learn as much as possible about the Incas’ way of life and their social structures, you want to ask him a question. So you say: ----""",
            optionA = "How did the Incas’ daily routines reflect their beliefs and values?",
            optionB = "How did the Incas manage to construct Machu Picchu?",
            optionC = "What happened after the fall of the Inca Empire?",
            optionD = "What civilisations lived here other than the Incas?",
            optionE = "What were some of the military challenges the Inca Empire faced?",
            correctOption = "A",
            explanation = "İnkaların yaşam biçimi ve sosyal yapıları hakkında bilgi almak için günlük rutinlerinin inanç ve değerlerini nasıl yansıttığını sormak en uygun ifadedir (A).",
            illustrationEmoji = "🏛️"
        ),
        // Q62 - Situational Dialogue: Mediaeval Europe Book
        Grade8TestQuestion(
            id = "th4_t9_q62",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """62. You have read many sources about mediaeval Europe. However, it was not until you read a particular book that you really gained a much deeper understanding of the social landscape of the period. You are excited to find it and want to give advice to your friends. So you say: ----""",
            optionA = "Whenever you have a question in mind, you can always find a good source.",
            optionB = "This has been an eye-opening book for me. I highly recommend it.",
            optionC = "Feel free to ask if there is ever something you wonder about the era.",
            optionD = "Here are many books that explore different aspects of mediaeval Europe.",
            optionE = "The mediaeval period was marked by feudalism, crusades, and the Black Death.",
            correctOption = "B",
            explanation = "Arkadaşlarınıza bu aydınlatıcı kitabı tavsiye etmek için 'This has been an eye-opening book for me. I highly recommend it.' demek en uygundur (B).",
            illustrationEmoji = "📖"
        ),
        // Q63 - Situational Dialogue: Mesopotamian Clay Tablets
        Grade8TestQuestion(
            id = "th4_t9_q63",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """63. You and a friend are visiting a museum about ancient Mesopotamia. You see some clay tablets. Your friend reads the accompanying information and learns that they are about trading. She thinks that all tablets were used only to keep trade records, and she asks you to be sure. You know that they were written for other purposes as well, so you say: ----""",
            optionA = "Actually, no. They were only used to record and transmit information.",
            optionB = "Yes, not just the Sumerians but also the Hittites wrote on clay tablets.",
            optionC = "No, tablets have been found in other fields like politics or philosophy too.",
            optionD = "Well, they were prevalent in the Near East in the Bronze and Iron Ages.",
            optionE = "Yes, cuneiform was the first form of writing that was used on clay tablets.",
            correctOption = "C",
            explanation = "Tabletlerin sadece ticaret için değil, politika veya felsefe gibi diğer alanlarda da kullanıldığını belirtmek için 'No, tablets have been found in other fields like politics or philosophy too.' denir (C).",
            illustrationEmoji = "📜"
        ),
        // Q64 - Situational Dialogue: Hatshepsut History Project
        Grade8TestQuestion(
            id = "th4_t9_q64",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """64. You have a deep interest in history, and a friend of yours is asking for your opinion on a history project. He wants to write about one of history’s greatest people, but he wants this person to be someone who is not commonly known. You have a name in mind. So you say: ----""",
            optionA = "Why don’t you write about Julius Caesar, who’s a well-known figure in history?",
            optionB = "How about Hatshepsut, the second female pharaoh of ancient Egypt?",
            optionC = "If I were you, I’d choose Albert Einstein since he keeps inspiring generations.",
            optionD = "How about changing the topic to an important event in history that isn’t widely known?",
            optionE = "I wouldn’t recommend choosing Leonardo da Vinci, as his works are widely studied.",
            correctOption = "B",
            explanation = "Çok bilinmeyen büyük bir tarihî şahsiyet önermek için eski Mısır'ın ikinci kadın firavunu olan Hatshepsut'u önermek uygundur (B).",
            illustrationEmoji = "👑"
        ),
        // Q65 - Paragraph Completion: Graeco-Persian Wars
        Grade8TestQuestion(
            id = "th4_t9_q65",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """65. The Graeco-Persian Wars were a series of conflicts that were between the Greek city-states and the Persian Empire in the 5th century BCE. ---- They ended with famous battles like Marathon, Thermopylae, and Salamis. Even though they were considerably outnumbered, the Greeks were able to defend their homeland and, as a result, drive the Persians away.""",
            optionA = "Some states, like Athens and Sparta, had different strategies for defence.",
            optionB = "Not all Greek city-states participated in the wars against the Persians.",
            optionC = "The Persians failed due to logistical difficulties and internal conflicts.",
            optionD = "The Greeks’ victory in these wars was a turning point in Western history.",
            optionE = "These wars began with the Persian invasion of Greece in 490 BCE.",
            correctOption = "E",
            explanation = "Bir sonraki cümle savaşların nasıl bittiğini ('They ended with famous battles...') anlattığı için, öncesinde savaşların MÖ 490'da Pers istilası ile başladığını belirten cümle akışı sağlar (E).",
            illustrationEmoji = "⚔️"
        ),
        // Q66 - Paragraph Completion: RMS Titanic Safety Laws
        Grade8TestQuestion(
            id = "th4_t9_q66",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """66. One of the most famous marine accidents in history is the sinking of the RMS Titanic. On the tragic night, the luxurious ship struck an iceberg during its first voyage. Despite efforts, a number of people lost their lives on board. ---- These include increasing the number of lifeboats, emergency drills, and wireless communication protocols to prevent similar tragedies in the future.""",
            optionA = "The ship’s exterior received significant damage after hitting an iceberg.",
            optionB = "The Titanic steadily flooded and finally sank as a result of an iceberg.",
            optionC = "After so many deaths, the accident led to changes in marine safety laws.",
            optionD = "The ship’s band continued to play music to calm passengers.",
            optionE = "It is known that during departure, the crew selected first-class passengers.",
            correctOption = "C",
            explanation = "'These include increasing the number of lifeboats...' ifadesi deniz güvenlik yasalarındaki değişiklikleri (changes in marine safety laws) açıklar (C).",
            illustrationEmoji = "🚢"
        ),
        // Q67 - Paragraph Completion: Maasai Beaded Jewellery
        Grade8TestQuestion(
            id = "th4_t9_q67",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """67. ---- For instance, when a woman becomes engaged, she is gifted a special necklace with two bands of beads that are twisted around each other. On her wedding day, she receives a large collar necklace that was skilfully crafted by her mother to wear to the ceremony. In other words, beaded jewellery serves as a visual representation of the wearer’s life journey and milestones.""",
            optionA = "The Maasai made beads from natural resources before they encountered Europeans.",
            optionB = "Beaded jewellery is not just ornamental but also an important part of Maasai culture.",
            optionC = "The Maasai people are instantly recognisable due to their vibrant clothing.",
            optionD = "One of the most striking aspects of Maasai jewellery is the variety of colours.",
            optionE = "Every clothing reflects the weaver’s status, age, and social role in the Maasai culture.",
            correctOption = "B",
            explanation = "Örnekler (nişan, düğün) boncuklu takıların sadece süs değil, Maasai kültürünün önemli bir parçası olduğunu gösterir (B).",
            illustrationEmoji = "📿"
        ),
        // Q68 - Paragraph Completion: The Silk Road
        Grade8TestQuestion(
            id = "th4_t9_q68",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """68. The Silk Road was an ancient network of trade routes that connected East Asia with Europe. ---- There were exchanges of many other products, from spices to gold too. The network also played a significant role in cultural interaction, as it enabled the spread of ideas among different civilisations. In addition, it helped establish diplomatic relationships across distant nations.""",
            optionA = "It began when the Han dynasty expanded into Central Asia.",
            optionB = "Silk textiles were produced almost only in China at the time.",
            optionC = "In ancient China, silk was even used as currency for a while.",
            optionD = "Silk was once regarded as a symbol of wealth, power, and social status.",
            optionE = "It was named after the valuable silk that was traded along the route.",
            correctOption = "E",
            explanation = "Güzergah boyunca ticareti yapılan ipekten adını aldığını belirttikten sonra, baharattan altına başka birçok ürünün de değiş tokuş edildiği ('There were exchanges of many other products...') söylenerek akış sağlanır (E).",
            illustrationEmoji = "🐪"
        ),
        // Q69 - Paragraph Completion: Smyrna / İzmir
        Grade8TestQuestion(
            id = "th4_t9_q69",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """69. ---- Its history dates back to the 11th century BCE. It was founded by Aeolian Greeks. The city grew as a commercial centre during the Hellenistic period. Throughout the mediaeval times, it was ruled by various empires until becoming a part of modern Türkiye in the early 20th century. It was renamed ‘İzmir’ in 1930, and since then it has been a vital economic and cultural centre of the country.""",
            optionA = "Alexander the Great was a king who extended his empire from Greece to Egypt.",
            optionB = "The Amazons were a legendary tribe of warrior women in Greek mythology.",
            optionC = "The Byzantine Empire was located in modern-day Greece and Türkiye.",
            optionD = "Smyrna was an ancient city that was located on the Aegean coast of Anatolia.",
            optionE = "The Lydian kingdom existed for a century and a half in western Anatolia.",
            correctOption = "D",
            explanation = "Tarihi MÖ 11. yüzyıla dayanan ve 1930'da 'İzmir' adını alan antik şehir Smyrna'dır (D).",
            illustrationEmoji = "🏛️"
        ),
        // Q70 - Paragraph Completion: Ibn al-Haytham (Alhazen)
        Grade8TestQuestion(
            id = "th4_t9_q70",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """70. Ibn al-Haytham was a pioneering scholar of the Islamic Golden Age. He was born in Iraq in the 10th century. He made groundbreaking contributions to the fields of optics, mathematics, and astronomy. His book, Kitab al-Manazir, revolutionised the understanding of light, vision, and the anatomy of the eye. He emphasised the importance of scientific evidence and critical inquiry. ----""",
            optionA = "In other words, Ibn al-Haytham is commonly known as Alhazen in the Western world.",
            optionB = "That’s why Muslim scholars made significant contributions to science in history.",
            optionC = "All in all, he was against observation and made only theoretical claims in his inquiry.",
            optionD = "However, he was influenced by scholars such as Johannes Kepler and René Descartes.",
            optionE = "That is, he laid the foundation for both modern optics and the scientific method.",
            correctOption = "E",
            explanation = "İbnü'l-Heysem'in bilimsel kanıt ve eleştirel sorgulamaya verdiği önem ve optik alanındaki çığır açan kitabı, hem modern optiğin hem de bilimsel yöntemin temellerini attığını gösterir (E).",
            illustrationEmoji = "🔬"
        )
    )

    val test10Questions: List<Grade8TestQuestion> = listOf(
        // Q71 - Paragraph Completion: Bronze Age Collapse
        Grade8TestQuestion(
            id = "th4_t10_q71",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """71. Over 3,200 years ago, the Mediterranean and the Near East were home to Bronze Age civilisations. The great empires of the day were highly developed in technology and culture. However, they faced a quick and almost total collapse. It was not due to a single event or disaster. ---- After that, the survivors suffered from a centuries-long fall in culture and science in the Dark Ages.""",
            optionA = "Iron replaced bronze and led to the start of a new historical period.",
            optionB = "The intense famine was the reason for the downfall of some empires.",
            optionC = "People made tools and weapons from the newly discovered bronze metal.",
            optionD = "Multiple factors, such as droughts or nomadic invasions, contributed to it.",
            optionE = "In the Late Bronze Age, some empires were divided into small states.",
            correctOption = "D",
            explanation = "'It was not due to a single event or disaster' ifadesinden sonra kuraklık ve göçebe istilaları gibi birden fazla faktörün katkıda bulunduğunu belirten cümle gelmelidir (D).",
            illustrationEmoji = "🏺"
        ),
        // Q72 - Paragraph Completion: Hittite Language Loanwords
        Grade8TestQuestion(
            id = "th4_t10_q72",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """72. ---- Due to their interactions with neighbouring peoples through trade and conquest, the Hittites borrowed words from several languages, such as Akkadian, Hurrian, and Hattic. The addition of these words enriched the Hittite vocabulary. Now they reflect the cultural exchanges that occurred in ancient Anatolia and the influences that shaped the Hittite civilisation.""",
            optionA = "The Hittite language is notable for its generous use of loanwords.",
            optionB = "Loanwords are words that are taken from one language and used in another.",
            optionC = "Trading allowed the ancients to exchange cultural practices and traditions.",
            optionD = "Both Akkadian and Hurrian are ancient languages that were spoken in Mesopotamia.",
            optionE = "The Hittite language was characterised by its rich system of verbal prefixes.",
            correctOption = "A",
            explanation = "Paragraf Hititçenin komşu dillerden (Akadca, Hurrice, Hattice) ödünç sözcükler (loanwords) almasını anlattığı için giriş cümlesi 'The Hittite language is notable for its generous use of loanwords' olmalıdır (A).",
            illustrationEmoji = "🗣️"
        ),
        // Q73 - Translation EN -> TR: Islamic Scholars in Mathematics
        Grade8TestQuestion(
            id = "th4_t10_q73",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
            questionText = """73. During the Golden Age, Islamic scholars made important contributions to mathematics.""",
            optionA = "İslam âlimleri, matematik alanındaki önemli katkılarını Altın Çağ’da yaptılar.",
            optionB = "Altın Çağ’da matematiğe önemli katkılarda bulunanlar İslam âlimleriydi.",
            optionC = "Altın Çağ’da önemli İslam âlimleri matematik alanında katkılarda bulundular.",
            optionD = "İslam düşünürleri, Altın Çağ boyunca matematiği önemli ölçüde ilerlettiler.",
            optionE = "Altın Çağ boyunca İslam âlimleri matematiğe önemli katkılarda bulundular.",
            correctOption = "E",
            explanation = "'During the Golden Age (Altın Çağ boyunca), Islamic scholars (İslam âlimleri) made important contributions to mathematics (matematiğe önemli katkılarda bulundular).' Doğru çeviri E seçeneğidir.",
            illustrationEmoji = "📐"
        ),
        // Q74 - Translation EN -> TR: Pearl Harbor
        Grade8TestQuestion(
            id = "th4_t10_q74",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """74. The surprise attack by the Japanese at Pearl Harbor caused the United States to enter World War II.""",
            optionA = "ABD’nin 2. Dünya Savaşı’na girme nedeni, Japonların Pearl Harbor’a yaptıkları sürpriz saldırıdır.",
            optionB = "2. Dünya Savaşı’na ABD’yi girmeye zorlayan şey Pearl Harbor’a Japonların beklenmedik şekilde saldırmasıdır.",
            optionC = "ABD’yi 2. Dünya Savaşı’na katılmaya zorlayan şey, Pearl Harbor’a Japonlar tarafından yapılan saldırıdır.",
            optionD = "Pearl Harbor’a yapılan sürpriz saldırı, ABD’nin Japonlara karşı 2. Dünya Savaşı’nda yer almasına neden olmuştur.",
            optionE = "Japonların Pearl Harbor’a yaptığı sürpriz saldırı, ABD’nin 2. Dünya Savaşı’na girmesine neden oldu.",
            correctOption = "E",
            explanation = "'The surprise attack by the Japanese at Pearl Harbor' (Japonların Pearl Harbor’a yaptığı sürpriz saldırı), 'caused the United States to enter World War II' (ABD’nin 2. Dünya Savaşı’na girmesine neden oldu). Doğru çeviri E seçeneğidir.",
            illustrationEmoji = "⚓"
        ),
        // Q75 - Translation EN -> TR: The Celts
        Grade8TestQuestion(
            id = "th4_t10_q75",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """75. The Celts were recognised as an overwhelming force in ancient times due to their warlike nature.""",
            optionA = "Keltler’in antik çağlarda ezici bir güç hâline gelmesini sağlayan, savaşçı doğalarıydı.",
            optionB = "Keltler, savaşçı doğaları sayesinde antik çağlarda ezici bir güç olarak tanındı.",
            optionC = "Savaşçı doğaları nedeniyle Keltler, antik çağlarda ezici bir güç olarak bilinmekteydi.",
            optionD = "Antik çağlarda savaşçı doğalarıyla bilinen Keltler, ezici bir güç hâline geldi.",
            optionE = "Keltler’in antik çağlardaki ezici gücü, savaşçı doğasından kaynaklanmaktadır.",
            correctOption = "B",
            explanation = "'The Celts (Keltler), were recognised as an overwhelming force in ancient times (antik çağlarda ezici bir güç olarak tanındı), due to their warlike nature (savaşçı doğaları sayesinde).' Doğru çeviri B seçeneğidir.",
            illustrationEmoji = "🛡️"
        ),
        // Q76 - Translation EN -> TR: Modern Age
        Grade8TestQuestion(
            id = "th4_t10_q76",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """76. In historical contexts, the Modern Age means the period from the Middle Ages to the late 20th century.""",
            optionA = "Tarih’te Modern Çağ ifadesi, Orta Çağ’dan 20. yüzyılın sonlarına kadar olan dönemi işaret eder.",
            optionB = "Tarihî bağlamda, Modern Çağ, Orta Çağ’dan itibaren başlamış, 20. yüzyılın sonlarına kadar sürmüştür.",
            optionC = "Orta Çağ’dan 20. yüzyılın sonlarına kadar olan dönemde Modern Çağ ifadesi tarihî bağlamda kullanılmıştır.",
            optionD = "Tarihî bağlam içinde Modern Çağ, Orta Çağ ve 20. yüzyılın sonları arasındaki zamanı kapsamaktadır.",
            optionE = "Tarihî bağlamda, Modern Çağ, Orta Çağ’dan 20. yüzyılın sonlarına kadar olan dönem anlamına gelir.",
            correctOption = "E",
            explanation = "'In historical contexts (Tarihî bağlamda), the Modern Age (Modern Çağ), means the period from the Middle Ages to the late 20th century (Orta Çağ’dan 20. yüzyılın sonlarına kadar olan dönem anlamına gelir).' Doğru çeviri E seçeneğidir.",
            illustrationEmoji = "⏳"
        ),
        // Q77 - Translation TR -> EN: Mummification in Ancient Egypt
        Grade8TestQuestion(
            id = "th4_t10_q77",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
            questionText = """77. Yaygın inanışın aksine, ölülerini ilk mumyalayanlar eski Mısırlılar değildi.""",
            optionA = "Ancient Egyptians were not the only ones to mummify their dead, contrary to popular belief.",
            optionB = "According to common belief, ancient Egypt was not the first civilisation to mummify its dead.",
            optionC = "Mummification of the dead was not first used by ancient Egyptians, according to popular belief.",
            optionD = "Contrary to general belief, mummification of the dead was not common in ancient Egypt.",
            optionE = "Unlike the common belief, ancient Egyptians were not the first to mummify their dead.",
            correctOption = "E",
            explanation = "'Yaygın inanışın aksine' (Unlike the common belief), 'ölülerini ilk mumyalayanlar eski Mısırlılar değildi' (ancient Egyptians were not the first to mummify their dead). Doğru çeviri E seçeneğidir.",
            illustrationEmoji = "⚰️"
        ),
        // Q78 - Translation TR -> EN: Castles Strategic Location
        Grade8TestQuestion(
            id = "th4_t10_q78",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """78. Kaleler, stratejik konumları ve güçlü savunma yapıları sayesinde düşmanları uzak tutmada etkiliydi.""",
            optionA = "Castles were effective at keeping enemies away thanks to their strategic locations and strong defensive structures.",
            optionB = "Thanks to castles, important points were able to be defended and protected against enemy attacks.",
            optionC = "Castles, which had strong defensive structures, were built in strategic locations to keep enemies away.",
            optionD = "Building castles in strategically important places was an effective way to protect against enemy invasions.",
            optionE = "Because of their strategic locations, castles were strong defensive structures against invaders.",
            correctOption = "A",
            explanation = "'Castles were effective at keeping enemies away (Kaleler düşmanları uzak tutmada etkiliydi) thanks to their strategic locations and strong defensive structures (stratejik konumları ve güçlü savunma yapıları sayesinde).' Doğru çeviri A seçeneğidir.",
            illustrationEmoji = "🏰"
        ),
        // Q79 - Translation TR -> EN: Nomadic Lifestyle vs Migration
        Grade8TestQuestion(
            id = "th4_t10_q79",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """79. Göçebe bir yaşam tarzı, kalıcı bir yerleşim alanı değişikliği gerektirmediği için göçten ayrılır.""",
            optionA = "A nomadic way of life is distinguished from migration by a lasting change in settlement area.",
            optionB = "The need for a permanent change of settlement does not distinguish a nomadic lifestyle from migration.",
            optionC = "A nomadic lifestyle differs from migration, as it does not require a permanent change of settlement.",
            optionD = "The difference between migration and a nomadic lifestyle is the lasting change in settlement area.",
            optionE = "As the migration does not involve a permanent change in settlement, it differs from a nomadic lifestyle.",
            correctOption = "C",
            explanation = "'A nomadic lifestyle differs from migration (Göçebe bir yaşam tarzı göçten ayrılır), as it does not require a permanent change of settlement (kalıcı bir yerleşim alanı değişikliği gerektirmediği için).' Doğru çeviri C seçeneğidir.",
            illustrationEmoji = "⛺"
        ),
        // Q80 - Translation TR -> EN: The Fur Road
        Grade8TestQuestion(
            id = "th4_t10_q80",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """80. Kürk Yolu, Karadeniz’in kuzey sahillerinden Çin’e kadar uzanan tarihî bir ticaret yoluydu.""",
            optionA = "The Fur Road was just a trade route that spanned from the southern shores of the Black Sea to China.",
            optionB = "There was a road that spanned from China to the northern shores of the Black Sea, and it was called the Fur Road.",
            optionC = "The Fur Road was a historical trade route and it spanned from the northern shores of the Black Sea to China.",
            optionD = "The historical trade route that spanned from the northern shores of the Black Sea to China was the Fur Road.",
            optionE = "The Fur Road was a historical trade route that spanned from the northern shores of the Black Sea to China.",
            correctOption = "E",
            explanation = "'The Fur Road was a historical trade route that spanned from the northern shores of the Black Sea to China' (Kürk Yolu, Karadeniz’in kuzey sahillerinden Çin’e kadar uzanan tarihî bir ticaret yoluydu). Doğru çeviri E seçeneğidir.",
            illustrationEmoji = "🛤️"
        )
    )

    val test11Questions: List<Grade8TestQuestion> = listOf(
        // Q81 - Irrelevant Sentence: Potato Famine
        Grade8TestQuestion(
            id = "th4_t11_q81",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """81. (I) The Potato Famine was a devastating period of starvation and disease in Ireland during the mid-19th century. (II) It was caused by potato blight, which led to widespread crop failures and caused a severe food shortage. (III) Another example of this was the Dust Bowl in America in the 1930s. (IV) It resulted in the deaths of approximately one million people, while another million emigrated from Ireland. (V) The Potato Famine had long-lasting social, economic, and cultural impacts.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Paragraf 19. yüzyıl İrlanda Patates Kıtlığı'nı anlatmaktadır; III. cümledeki 1930'lar Amerika Dust Bowl örneği akışı bozmaktadır (C).",
            illustrationEmoji = "🥔"
        ),
        // Q82 - Irrelevant Sentence: Atatürk Visits to Anatolia
        Grade8TestQuestion(
            id = "th4_t11_q82",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """82. (I) Atatürk’s visits to Anatolia before the Independence War were important for organising resistance and gaining support. (II) He began in Samsun in 1919 and travelled to other cities to unite the Turkish people. (III) In Erzurum and Sivas, he held congresses to discuss strategies for freedom. (IV) Battles such as the Sakarya and the Great Offensive were important for the Turkish people to win the war. (V) At every place he went, Atatürk gave inspiring speeches about his vision for a modern and independent Türkiye.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "Paragraf Atatürk'ün Kurtuluş Savaşı öncesi Anadolu gezileri ve kongrelerini (Samsun, Erzurum, Sivas) anlatmaktadır. Savaş muharebelerini (Sakarya, Büyük Taarruz) anlatan IV. cümle akışı bozar (D).",
            illustrationEmoji = "🇹🇷"
        ),
        // Q83 - Irrelevant Sentence: Inca Weavers & Colours
        Grade8TestQuestion(
            id = "th4_t11_q83",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """83. (I) The Inca were skilled weavers and often used black, green, yellow, purple, and red in their textiles. (II) They also preferred geometric designs, especially checkerboard motifs. (III) These colours came from natural sources such as plants, minerals, and insects. (IV) Each one had a symbolic meaning and was used to show different aspects of Inca society and culture. (V) For example, green stood for forests, rain, and farming, while red was associated with power and strength.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "B",
            explanation = "I. cümlede renkler sıralanmış, III. cümlede 'These colours came from...' denilerek doğrudan bu renklere bağlanmıştır. Geometrik desenlerden bahseden II. cümle akışı bozar (B).",
            illustrationEmoji = "🧶"
        ),
        // Q84 - Irrelevant Sentence: The Enlightenment
        Grade8TestQuestion(
            id = "th4_t11_q84",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """84. (I) The Enlightenment was a period in history that occurred in Europe in the 17th and 18th centuries. (II) During this time, many scholars and thinkers believed in using reason and logic to understand the world. (III) English philosopher John Locke contributed a lot to the movement with his ideas on social contract. (IV) They questioned the authority of kings and wanted to form an equal society. (V) This period led to the spread of new ideas about human rights and the rise of democracy.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "II. cümledeki 'many scholars and thinkers' çoğul öznesine IV. cümledeki 'They questioned the authority...' devam etmektedir. Tek bir kişiyi araya sokan III. cümle akış bütünlüğünü bozar (C).",
            illustrationEmoji = "💡"
        ),
        // Q85 - Irrelevant Sentence: History of Mathematics
        Grade8TestQuestion(
            id = "th4_t11_q85",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """85. (I) Daily life involves mathematics in many ways that we may not always be aware of. (II) Maths was developed over time by many civilisations. (III) For instance, the Mesopotamians, Egyptians, Greeks, and Chinese all made significant contributions to the field. (IV) Key figures from these communities include Pythagoras, Euclid, and Archimedes. (V) Each of them improved and enriched mathematical concepts and methods.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "A",
            explanation = "Paragraf matematiğin eski uygarlıklar ve düşünürler tarafından tarihsel gelişimini ele alır; günlük yaşamdaki matematikten bahseden I. cümle konunun dışındadır (A).",
            illustrationEmoji = "📐"
        ),
        // Q86 - Irrelevant Sentence: Prehistoric Times
        Grade8TestQuestion(
            id = "th4_t11_q86",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """86. (I) The ancient period before writing is called prehistoric times. (II) During this time, early humans lived as hunter-gatherers and used natural resources. (III) They made tools from stone, bone, and wood to adapt to their environment. (IV) They discovered and used cuneiform for recording historical events, myths, and literature. (V) While much about prehistoric life is still a mystery, archaeological findings continue to provide information about our ancestors.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "Yazı öncesi (prehistoric) çağ anlatılırken çivi yazısının (cuneiform) keşfedilip kullanıldığını iddia eden IV. cümle hem tarihsel olarak çelişkili hem de akışı bozucudur (D).",
            illustrationEmoji = "🏹"
        ),
        // Q87 - Irrelevant Sentence: Magna Carta
        Grade8TestQuestion(
            id = "th4_t11_q87",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """87. (I) The Magna Carta Convention, which was signed in England in 1215, is the first legal regulation of modern human rights. (II) This historical document limited the king’s powers for the first time and made the law superior to him. (III) It also guaranteed basic rights, such as freedom. (IV) People could not own or inherit property before. (V) As a result, it set an example for legal systems in other nations.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "Magna Carta'nın kralın yetkilerini sınırlaması ve hukukun üstünlüğünü getirmesi anlatılmaktadır; IV. cümle konudan kopuktur (D).",
            illustrationEmoji = "📜"
        ),
        // Q88 - Irrelevant Sentence: Pre-Pottery Neolithic (PPN)
        Grade8TestQuestion(
            id = "th4_t11_q88",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """88. (I) The Pre-Pottery Neolithic (PPN) is a historical period that is marked by farming and the use of stone tools. (II) Humans left the nomadic lifestyle and settled in this period. (III) Archaeology shows that PPN societies also domesticated animals and traded. (IV) Additionally, evidence points to the construction of structures such as homes and storage facilities by PPN communities. (V) PPN sites have been discovered in many regions worldwide.""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "E",
            explanation = "Çanak Çömleksiz Neolitik dönem (PPN) sadece Yakın Doğu/Bereketli Hilal bölgesine özgü bir dönemdir; dünya çapında keşfedildiğini iddia eden V. cümle hem genel akışı bozar hem de yanlıştır (E).",
            illustrationEmoji = "🌾"
        ),
        // Q89 - Grammar / Conjunction: Italian Princes Palaces
        Grade8TestQuestion(
            id = "th4_t11_q89",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """89. The numerous Italian princes’ palaces became significant centres of the Renaissance and the Baroque periods ---- their comparatively minor political influence.""",
            optionA = "due to",
            optionB = "rather than",
            optionC = "in terms of",
            optionD = "as well as",
            optionE = "despite",
            correctOption = "E",
            explanation = "'despite their comparatively minor political influence' (nispeten küçük siyasi nüfuzlarına rağmen). Zıtlık bildiren 'despite' (+ isim öbeği) kullanımı uygundur (E).",
            illustrationEmoji = "🏰"
        ),
        // Q90 - Grammar / Tense Harmony: Chernobyl Exclusion Zone
        Grade8TestQuestion(
            id = "th4_t11_q90",
            unitTitle = "Theme 4: History & Civilisation",
            promptText = "",
            questionText = """90. In the 19-mile exclusion zone surrounding the Chernobyl power plant in Ukraine, which ---- following the 1986 reactor meltdown, plants and animals ---- now in ways they never had before.""",
            optionA = "used to be contaminated / thrive",
            optionB = "has been contaminated / will have been thriving",
            optionC = "would have been contaminated / have been thriving",
            optionD = "was contaminated / are thriving",
            optionE = "had been contaminated / were thriving",
            correctOption = "D",
            explanation = "1986'daki erime sonrası kirlenen bölge için Past Simple Passive 'was contaminated', günümüzde bitki ve hayvanların gelişimini ifade eden 'now' zaman ifadesi için Present Continuous 'are thriving' doğru zaman uyumudur (D).",
            illustrationEmoji = "🌿"
        )
    )
}
