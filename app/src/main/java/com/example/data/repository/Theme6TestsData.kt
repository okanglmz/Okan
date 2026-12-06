package com.example.data.repository

import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * Test questions for Theme 6 (Arts and Literature / Sanat ve Edebiyat).
 * Contains 6 Tests (60 questions total = 6 tests of 10 questions each).
 *
 * Test 1 & 2: VOCABULARY TEST 6 (Questions 1-10 and Questions 11-20)
 * Test 3 & 4: CONSOLIDATION TEST 3 (Questions 1-10 and Questions 11-20)
 * Test 5 & 6: CONSOLIDATION TEST 4 (Questions 1-10 and Questions 11-20)
 */
object Theme6TestsData {

    // =========================================================================
    // VOCABULARY TEST 6 - Part 1 (Questions 1 - 10)
    // =========================================================================
    val vocabTest6Part1Questions = listOf(
        Grade8TestQuestion(
            id = "th6_t1_q1",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "1. The mysterious ---- on the ancient artefact might offer clues about the literary culture of the lost civilisation.",
            optionA = "distinction",
            optionB = "sarcasm",
            optionC = "elevation",
            optionD = "inscription",
            optionE = "deficiency",
            correctOption = "D",
            explanation = "inscription: yazıt, kitabe. Antik eserin üzerindeki gizemli yazıt (inscription), kayıp medeniyetin edebiyat kültürü hakkında ipuçları sunabilir.",
            illustrationEmoji = "📜"
        ),
        Grade8TestQuestion(
            id = "th6_t1_q2",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "2. Most authors use their novels as a powerful tool to discuss the prevalent social ---- of their time.",
            optionA = "compliments",
            optionB = "exhibitions",
            optionC = "issues",
            optionD = "replications",
            optionE = "remarks",
            correctOption = "C",
            explanation = "issues: meseleler, sorunlar. Çoğu yazar, romanlarını dönemlerinin yaygın toplumsal meselelerini/sorunlarını (issues) tartışmak için güçlü bir araç olarak kullanır.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th6_t1_q3",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "3. Emily Dickinson showed great ---- to poetry; she wrote nearly 1,800 poems and contributed a lot to American literature.",
            optionA = "perception",
            optionB = "devotion",
            optionC = "majority",
            optionD = "independence",
            optionE = "immensity",
            correctOption = "B",
            explanation = "devotion: adanmışlık, bağlılık. Emily Dickinson şiire büyük bir adanmışlık (devotion) gösterdi; yaklaşık 1.800 şiir yazdı.",
            illustrationEmoji = "✍️"
        ),
        Grade8TestQuestion(
            id = "th6_t1_q4",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "4. The careful ---- of artefacts by era facilitates a more organised museum experience for visitors.",
            optionA = "moderation",
            optionB = "persuasion",
            optionC = "sensitivity",
            optionD = "impression",
            optionE = "classification",
            correctOption = "E",
            explanation = "classification: sınıflandırma. Eserlerin dönemlere göre dikkatli sınıflandırılması (classification), ziyaretçiler için daha düzenli bir müze deneyimi sağlar.",
            illustrationEmoji = "🏛️"
        ),
        Grade8TestQuestion(
            id = "th6_t1_q5",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "5. The poem Daffodils' ---- descriptions of nature are very realistic; readers can see the dancing yellow flowers in the wind.",
            optionA = "vivid",
            optionB = "unimpressive",
            optionC = "elevated",
            optionD = "distinct",
            optionE = "undemanding",
            correctOption = "A",
            explanation = "vivid: canlı, net. Daffodils şiirinin canlı (vivid) doğa tasvirleri çok gerçekçidir; okuyucular rüzgarda dans eden sarı çiçekleri görebilirler.",
            illustrationEmoji = "🌼"
        ),
        Grade8TestQuestion(
            id = "th6_t1_q6",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "6. Some Indian films indirectly criticise and make fun of Hollywood clichés through ---- dialogues.",
            optionA = "independent",
            optionB = "flourishing",
            optionC = "remarkable",
            optionD = "sarcastic",
            optionE = "modified",
            correctOption = "D",
            explanation = "sarcastic: alaycı, iğneleyici. Bazı Hint filmleri, alaycı/iğneleyici (sarcastic) diyaloglar aracılığıyla Hollywood klişelerini dolaylı yoldan eleştirir ve onlarla alay eder.",
            illustrationEmoji = "🎬"
        ),
        Grade8TestQuestion(
            id = "th6_t1_q7",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "7. Alfred Hitchcock had a ---- influence on the thriller genre; his techniques shaped the film-making methods of other directors.",
            optionA = "seeming",
            optionB = "profound",
            optionC = "retrievable",
            optionD = "sensitive",
            optionE = "classifiable",
            correctOption = "B",
            explanation = "profound: derin, büyük. Alfred Hitchcock'un gerilim türü üzerinde derin (profound) bir etkisi vardı; teknikleri diğer yönetmenlerin film yapım yöntemlerini şekillendirdi.",
            illustrationEmoji = "🎥"
        ),
        Grade8TestQuestion(
            id = "th6_t1_q8",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "8. An artist's use of ---- colour tones, rather than bright ones, does not tire the eyes, but it makes objects hard to notice.",
            optionA = "uncomplimentary",
            optionB = "unpersuasive",
            optionC = "subtle",
            optionD = "immoderate",
            optionE = "perceptive",
            correctOption = "C",
            explanation = "subtle: göze çarpmayan, hafif, ince. Sanatçının parlak olanlar yerine ince/hafif (subtle) renk tonlarını kullanması gözleri yormaz ancak nesnelerin fark edilmesini zorlaştırır.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "th6_t1_q9",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "9. Some sculptors ---- use recycled materials to spread an eco-conscious message through artistic expression.",
            optionA = "primarily",
            optionB = "complimentarily",
            optionC = "deceptively",
            optionD = "insensitively",
            optionE = "imperceptibly",
            correctOption = "A",
            explanation = "primarily: esasen, öncelikle, başlıca. Bazı heykeltıraşlar, sanatsal ifade yoluyla çevre bilinci mesajı yaymak için öncelikle/esas olarak (primarily) geri dönüştürülmüş malzemeler kullanır.",
            illustrationEmoji = "🗿"
        ),
        Grade8TestQuestion(
            id = "th6_t1_q10",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "10. James Joyce's rich use of symbolism invites readers to uncover ---- expressed meanings beneath the surface of the story.",
            optionA = "persuasively",
            optionB = "implicitly",
            optionC = "devotedly",
            optionD = "deceptively",
            optionE = "moderately",
            correctOption = "B",
            explanation = "implicitly: üstü kapalı olarak, dolaylı yoldan. James Joyce'un zengin sembolizm kullanımı, okuyucuları hikayenin yüzeyinin altında üstü kapalı olarak (implicitly) ifade edilen anlamları keşfetmeye davet eder.",
            illustrationEmoji = "📖"
        )
    )

    // =========================================================================
    // VOCABULARY TEST 6 - Part 2 (Questions 11 - 20)
    // =========================================================================
    val vocabTest6Part2Questions = listOf(
        Grade8TestQuestion(
            id = "th6_t2_q11",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "11. The Mona Lisa ---- shines among Renaissance paintings with its mysterious smile and fine details.",
            optionA = "comprehensively",
            optionB = "distinctly",
            optionC = "deliberately",
            optionD = "demandingly",
            optionE = "inclusively",
            correctOption = "B",
            explanation = "distinctly: belirgin biçimde, açıkça. Mona Lisa, gizemli gülümsemesi ve ince detaylarıyla Rönesans tabloları arasında belirgin biçimde (distinctly) parlar.",
            illustrationEmoji = "🖼️"
        ),
        Grade8TestQuestion(
            id = "th6_t2_q12",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "12. As the character development in The Da Vinci Code is ---- provided, readers cannot truly connect with the characters.",
            optionA = "uniquely",
            optionB = "immensely",
            optionC = "deficiently",
            optionD = "dependently",
            optionE = "impressively",
            correctOption = "C",
            explanation = "deficiently: yetersizce, eksik bir şekilde. Da Vinci Şifresi'ndeki karakter gelişimi eksik/yetersiz (deficiently) sağlandığı için okuyucular karakterlerle tam olarak bağ kuramaz.",
            illustrationEmoji = "📕"
        ),
        Grade8TestQuestion(
            id = "th6_t2_q13",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "13. Post-impressionism began to ---- and gain widespread popularity long after Van Gogh's death.",
            optionA = "classify",
            optionB = "devote",
            optionC = "flourish",
            optionD = "comprehend",
            optionE = "exhibit",
            correctOption = "C",
            explanation = "flourish: gelişmek, serpilmek, parlamak. Ard-izlenimcilik (post-impressionism), Van Gogh'un ölümünden çok sonra gelişmeye (flourish) ve yaygın bir popülerlik kazanmaya başladı.",
            illustrationEmoji = "🌻"
        ),
        Grade8TestQuestion(
            id = "th6_t2_q14",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "14. The author claims that he found the manuscript in a bottle at the seaside to ---- readers of the reality of his fictional work.",
            optionA = "inscribe",
            optionB = "modify",
            optionC = "imply",
            optionD = "persuade",
            optionE = "include",
            correctOption = "D",
            explanation = "persuade: ikna etmek. Yazar, okuyucuları kurgusal eserinin gerçekliğine ikna etmek (persuade) için el yazmasını deniz kenarında bir şişe içinde bulduğunu iddia eder.",
            illustrationEmoji = "🍾"
        ),
        Grade8TestQuestion(
            id = "th6_t2_q15",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "15. Performing arts ---- a variety of artistic expressions, such as instrumental music, songs, dancing, and theatre.",
            optionA = "replicate",
            optionB = "perceive",
            optionC = "elevate",
            optionD = "deceive",
            optionE = "encompass",
            correctOption = "E",
            explanation = "encompass: kapsamak, içermek. Gösteri sanatları enstrümantal müzik, şarkılar, dans ve tiyatro gibi çeşitli sanatsal ifadeleri kapsar (encompass).",
            illustrationEmoji = "🎭"
        ),
        Grade8TestQuestion(
            id = "th6_t2_q16",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "16. The descriptions in Les Misérables allow readers to ---- the economic and social landscape of 19th-century France.",
            optionA = "visualise",
            optionB = "retrieve",
            optionC = "demand",
            optionD = "impress",
            optionE = "seem",
            correctOption = "A",
            explanation = "visualise: gözünde canlandırmak. Sefiller'deki tasvirler, okuyucuların 19. yüzyıl Fransası'nın ekonomik ve sosyal panoramasını gözlerinde canlandırmalarına (visualise) olanak tanır.",
            illustrationEmoji = "🇫🇷"
        ),
        Grade8TestQuestion(
            id = "th6_t2_q17",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "17. The pop singer's new album ---- last week and received good reviews from both critics and fans.",
            optionA = "took in",
            optionB = "came out",
            optionC = "gave off",
            optionD = "gave away",
            optionE = "made up",
            correctOption = "B",
            explanation = "came out: piyasaya çıkmak, yayımlanmak. Pop şarkıcısının yeni albümü geçen hafta çıktı (came out) ve hem eleştirmenlerden hem de hayranlardan iyi yorumlar aldı.",
            illustrationEmoji = "💿"
        ),
        Grade8TestQuestion(
            id = "th6_t2_q18",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "18. To celebrate World Book Day, the bookstore will ---- free bookmarks with purchases of any literature-related items.",
            optionA = "take off",
            optionB = "bring out",
            optionC = "take down",
            optionD = "dive into",
            optionE = "give away",
            correctOption = "E",
            explanation = "give away: hediye etmek, ücretsiz dağıtmak. Kitapçı, Dünya Kitap Günü'nü kutlamak için edebiyatla ilgili herhangi bir ürün alışverişinde ücretsiz kitap ayraçları hediye edecek/dağıtacak (give away).",
            illustrationEmoji = "🔖"
        ),
        Grade8TestQuestion(
            id = "th6_t2_q19",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "19. Authors often ---- their observations and ideas during the day to gather material for the basis for their future projects.",
            optionA = "get away",
            optionB = "make up",
            optionC = "take down",
            optionD = "give off",
            optionE = "bring out",
            correctOption = "C",
            explanation = "take down: not almak, kaydetmek. Yazarlar gelecekteki projelerinin temeli için materyal toplamak amacıyla gün içindeki gözlem ve fikirlerini sık sık not alırlar (take down).",
            illustrationEmoji = "📝"
        ),
        Grade8TestQuestion(
            id = "th6_t2_q20",
            unitTitle = "Theme 6: Arts & Literature",
            questionText = "20. When inspiration strikes, painters often ---- their work and allow their creativity to flow onto the canvas.",
            optionA = "dive into",
            optionB = "take in",
            optionC = "come out",
            optionD = "take off",
            optionE = "get away",
            correctOption = "A",
            explanation = "dive into: canla başla dalmak, işe koyulmak. İlham geldiğinde, ressamlar genellikle işlerine canla başla dalarlar (dive into) ve yaratıcılıklarının tuvale akmasına izin verirler.",
            illustrationEmoji = "🎨"
        )
    )

    // =========================================================================
    // CONSOLIDATION TEST 3 - Part 1 (Questions 1 - 10)
    // =========================================================================
    val consolidationTest3Part1Questions = listOf(
        Grade8TestQuestion(
            id = "th6_t3_q1",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "1. The ancient ---- of Machu Picchu is a significant tourist destination that attracts about 1.5 million visitors each year.",
            optionA = "concern",
            optionB = "extinction",
            optionC = "substance",
            optionD = "exhibition",
            optionE = "settlement",
            correctOption = "E",
            explanation = "settlement: yerleşim yeri. Antik Machu Picchu yerleşimi (settlement), her yıl yaklaşık 1,5 milyon ziyaretçiyi çeken önemli bir turistik yerdir.",
            illustrationEmoji = "⛰️"
        ),
        Grade8TestQuestion(
            id = "th6_t3_q2",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "2. Releasing special editions and collection items creates additional ---- for publishing houses.",
            optionA = "rivalry",
            optionB = "shortage",
            optionC = "revenue",
            optionD = "nutrition",
            optionE = "inclusion",
            correctOption = "C",
            explanation = "revenue: gelir, kazanç. Özel baskılar ve koleksiyon ürünleri yayımlamak yayınevleri için ek gelir (revenue) yaratır.",
            illustrationEmoji = "💰"
        ),
        Grade8TestQuestion(
            id = "th6_t3_q3",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "3. Public ---- of health often centres around physical well-being, but mental health is equally crucial for overall wellness.",
            optionA = "capability",
            optionB = "perception",
            optionC = "expansion",
            optionD = "treatment",
            optionE = "demand",
            correctOption = "B",
            explanation = "perception: algı, anlayış. Halkın sağlık algısı (perception) genellikle fiziksel esenlik etrafında yoğunlaşır, ancak ruh sağlığı da eşit derecede önemlidir.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "th6_t3_q4",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "4. Each snowflake is ---- as a result of different atmospheric conditions during its journey to the ground.",
            optionA = "unique",
            optionB = "inessential",
            optionC = "proper",
            optionD = "apparent",
            optionE = "inevitable",
            correctOption = "A",
            explanation = "unique: eşsiz, benzersiz. Yere olan yolculuğu sırasındaki farklı atmosfer koşullarının bir sonucu olarak her kar tanesi benzersizdir (unique).",
            illustrationEmoji = "❄️"
        ),
        Grade8TestQuestion(
            id = "th6_t3_q5",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "5. The hunger due to the Potato Famine of the mid-19th century affected ---- groups, such as the elderly and children.",
            optionA = "effective",
            optionB = "impartial",
            optionC = "independent",
            optionD = "vulnerable",
            optionE = "offensive",
            correctOption = "D",
            explanation = "vulnerable: savunmasız, kırılgan. 19. yüzyıl ortalarındaki Patates Kıtlığı kaynaklı açlık, yaşlılar ve çocuklar gibi savunmasız (vulnerable) grupları etkiledi.",
            illustrationEmoji = "🥔"
        ),
        Grade8TestQuestion(
            id = "th6_t3_q6",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "6. With its iconic canals and architecture, Venice is ---- considered one of the most romantic cities in the world.",
            optionA = "arbitrarily",
            optionB = "widely",
            optionC = "densely",
            optionD = "initially",
            optionE = "properly",
            correctOption = "B",
            explanation = "widely: yaygın olarak, geniş çapta. İkonik kanalları ve mimarisiyle Venedik, yaygın olarak (widely) dünyanın en romantik şehirlerinden biri olarak kabul edilir.",
            illustrationEmoji = "🛶"
        ),
        Grade8TestQuestion(
            id = "th6_t3_q7",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "7. Alexander the Great ruled ---- before his untimely death at the age of 32, but he is still famous for his remarkable conquests.",
            optionA = "unexpectedly",
            optionB = "overly",
            optionC = "deliberately",
            optionD = "undoubtedly",
            optionE = "briefly",
            correctOption = "E",
            explanation = "briefly: kısa bir süre, kısaca. Büyük İskender 32 yaşındaki zamansız ölümünden önce kısa bir süre (briefly) hüküm sürdü ama yine de olağanüstü fetihleriyle ünlüdür.",
            illustrationEmoji = "👑"
        ),
        Grade8TestQuestion(
            id = "th6_t3_q8",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "8. In the modern age, digital platforms and databases are used to store and ---- vast amounts of information.",
            optionA = "preserve",
            optionB = "compete",
            optionC = "predict",
            optionD = "precede",
            optionE = "negotiate",
            correctOption = "A",
            explanation = "preserve: korumak, muhafaza etmek. Modern çağda dijital platformlar ve veri tabanları çok büyük miktarda bilgiyi depolamak ve korumak (preserve) için kullanılır.",
            illustrationEmoji = "💾"
        ),
        Grade8TestQuestion(
            id = "th6_t3_q9",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "9. To maintain balance in the ecosystem, environmentalists aim to ---- the effects of deforestation and habitat loss.",
            optionA = "afford",
            optionB = "release",
            optionC = "counter",
            optionD = "threaten",
            optionE = "expand",
            correctOption = "C",
            explanation = "counter: karşı koymak, etkisiz kılmak, mücadele etmek. Ekosistemdeki dengeyi korumak için çevreciler ormansızlaşma ve yaşam alanı kaybının etkilerine karşı koymayı (counter) hedeflerler.",
            illustrationEmoji = "🌲"
        ),
        Grade8TestQuestion(
            id = "th6_t3_q10",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "10. Documentary film-makers often ---- powerful stories from historical events and bring them to a broader audience.",
            optionA = "overcome",
            optionB = "remain",
            optionC = "persuade",
            optionD = "extract",
            optionE = "occupy",
            correctOption = "D",
            explanation = "extract: çıkarmak, çekip almak. Belgesel yapımcıları sıklıkla tarihi olaylardan güçlü hikayeler çıkarır/alır (extract) ve bunları daha geniş bir kitleye ulaştırır.",
            illustrationEmoji = "🎥"
        )
    )

    // =========================================================================
    // CONSOLIDATION TEST 3 - Part 2 (Questions 11 - 20)
    // =========================================================================
    val consolidationTest3Part2Questions = listOf(
        Grade8TestQuestion(
            id = "th6_t4_q11",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "11. Planning a camping trip is a great way to ---- from the stress of daily life and helps people reconnect with nature.",
            optionA = "fill out",
            optionB = "scale down",
            optionC = "get away",
            optionD = "fall apart",
            optionE = "keep up",
            correctOption = "C",
            explanation = "get away: uzaklaşmak, kaçmak. Kamp gezisi planlamak günlük hayatın stresinden uzaklaşmanın (get away) harika bir yoludur.",
            illustrationEmoji = "⛺"
        ),
        Grade8TestQuestion(
            id = "th6_t4_q12",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "12. With its captivating storytelling and visuals, the graphic novel adaptation of the classic tale is expected to ---- quickly.",
            optionA = "sell out",
            optionB = "reflect on",
            optionC = "look into",
            optionD = "keep off",
            optionE = "make up",
            correctOption = "A",
            explanation = "sell out: tükenmek, kapışılmak. Büyüleyici hikaye anlatımı ve görselleriyle klasik masalın grafik roman uyarlamasının hızla tükenmesi (sell out) bekleniyor.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th6_t4_q13",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "13. An inclusive society aims to ---- barriers and promote understanding among people of various backgrounds.",
            optionA = "look for",
            optionB = "come across",
            optionC = "bring out",
            optionD = "dive into",
            optionE = "pull down",
            correctOption = "E",
            explanation = "pull down: yıkmak, ortadan kaldırmak. Kapsayıcı bir toplum engelleri yıkmayı (pull down) ve farklı geçmişlere sahip insanlar arasında anlayışı geliştirmeyi amaçlar.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "th6_t4_q14",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "14. After the teams lined up ---- the audience to sing the national anthems, a handshake ritual began ---- the players.",
            optionA = "among / below",
            optionB = "after / towards",
            optionC = "with / past",
            optionD = "opposite / between",
            optionE = "beside / without",
            correctOption = "D",
            explanation = "opposite / between: seyircilerin karşısına (opposite) / oyuncuların arasında (between). Takımlar milli marşları söylemek için seyircilerin karşısına (opposite) dizildikten sonra, oyuncular arasında (between) el sıkışma seremonisi başladı.",
            illustrationEmoji = "🏟️"
        ),
        Grade8TestQuestion(
            id = "th6_t4_q15",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "15. The Great Wall of China was built ---- the northern borders of the country for protection ---- invasions.",
            optionA = "onto / off",
            optionB = "along / from",
            optionC = "through / around",
            optionD = "within / alongside",
            optionE = "above / at",
            correctOption = "B",
            explanation = "along / from: boyunca (along) / istilalardan korunmak (protection from). Çin Seddi, istilalardan korunmak (protection from) için ülkenin kuzey sınırları boyunca (along) inşa edilmiştir.",
            illustrationEmoji = "🧱"
        ),
        Grade8TestQuestion(
            id = "th6_t4_q16",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "16. ---- a swimming competition, the pool is separated ---- lanes to allow multiple swimmers to compete side by side.",
            optionA = "During / into",
            optionB = "After / against",
            optionC = "Besides / between",
            optionD = "Throughout / of",
            optionE = "With / by",
            correctOption = "A",
            explanation = "During / into: esnasında (During) / kulvarlara bölünür (separated into). Bir yüzme yarışması esnasında (During), birden fazla yüzücünün yan yana yarışabilmesi için havuz kulvarlara ayrılır (separated into).",
            illustrationEmoji = "🏊"
        ),
        Grade8TestQuestion(
            id = "th6_t4_q17",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "17. The Odyssey begins with events ---- the end of the war and tells the adventures of Odysseus ---- his way back home.",
            optionA = "below / underneath",
            optionB = "up / around",
            optionC = "towards / on",
            optionD = "beyond / onto",
            optionE = "into / without",
            correctOption = "C",
            explanation = "towards / on: sonuna doğru (towards) / eve dönüş yolunda (on his way). Odysseia, savaşın sonuna doğru (towards) gerçekleşen olaylarla başlar ve Odysseus'un eve dönüş yolundaki (on his way) maceralarını anlatır.",
            illustrationEmoji = "⛵"
        ),
        Grade8TestQuestion(
            id = "th6_t4_q18",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "18. Pelé began playing for the national team ---- age 16 and held the record as the team's top goal scorer for ---- fifty years.",
            optionA = "past / above",
            optionB = "about / beneath",
            optionC = "around / within",
            optionD = "during / across",
            optionE = "at / over",
            correctOption = "E",
            explanation = "at / over: 16 yaşında (at age 16) / elli yılı aşkın bir süre (for over fifty years). Pelé 16 yaşında (at) milli takımda oynamaya başladı ve 50 yılı aşkın süre (over) en çok gol atan oyuncu rekorunu elinde tuttu.",
            illustrationEmoji = "⚽"
        ),
        Grade8TestQuestion(
            id = "th6_t4_q19",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "19. Chinua Achebe's success is ---- comparison; ---- it lies a combination of talent and creativity.",
            optionA = "above / for",
            optionB = "beyond / behind",
            optionC = "opposite / by",
            optionD = "beside / before",
            optionE = "alongside / through",
            correctOption = "B",
            explanation = "beyond / behind: kıyaslanamaz / ötesinde (beyond) / arkasında yatan (behind it). Chinua Achebe'nin başarısı kıyaslanamaz düzeydedir (beyond comparison); bunun arkasında (behind it) yetenek ve yaratıcılığın birleşimi yatar.",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "th6_t4_q20",
            unitTitle = "Theme 6: Consolidation Test 3",
            questionText = "20. Oceans are ---- to 5°C hotter than usual, and this destroys the ecosystems ---- the sea surface.",
            optionA = "over / throughout",
            optionB = "above / towards",
            optionC = "onto / via",
            optionD = "up / underneath",
            optionE = "beyond / as",
            correctOption = "D",
            explanation = "up / underneath: 5 dereceye kadar (up to) / deniz yüzeyinin altındaki (underneath the sea surface). Okyanuslar normalden 5 dereceye kadar (up to) daha sıcaktır ve bu deniz yüzeyinin altındaki (underneath) ekosistemleri yok eder.",
            illustrationEmoji = "🌊"
        )
    )

    // =========================================================================
    // CONSOLIDATION TEST 4 - Part 1 (Questions 1 - 10)
    // =========================================================================
    val consolidationTest4Part1Questions = listOf(
        Grade8TestQuestion(
            id = "th6_t5_q1",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "1. All ecosystems are under ----, as they are exposed to more harmful ultraviolet light due to the gradual loss of the ozone layer.",
            optionA = "strike",
            optionB = "detection",
            optionC = "threat",
            optionD = "resistance",
            optionE = "construction",
            correctOption = "C",
            explanation = "threat: tehdit. Ozon tabakasının kademeli kaybı nedeniyle daha fazla zararlı ultraviyole ışığa maruz kaldıkları için tüm ekosistemler tehdit (under threat) altındadır.",
            illustrationEmoji = "🌍"
        ),
        Grade8TestQuestion(
            id = "th6_t5_q2",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "2. Building muscular ---- through resistance training reduces the risk of chronic diseases and enhances metabolic health.",
            optionA = "vulnerability",
            optionB = "contentment",
            optionC = "deficiency",
            optionD = "endurance",
            optionE = "medication",
            correctOption = "D",
            explanation = "endurance: dayanıklılık. Direnç antrenmanıyla kas dayanıklılığı (endurance) oluşturmak kronik hastalık riskini azaltır ve metabolik sağlığı iyileştirir.",
            illustrationEmoji = "💪"
        ),
        Grade8TestQuestion(
            id = "th6_t5_q3",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "3. The ---- of agricultural practices accelerated the transition from nomadic lifestyles to settled civilisations.",
            optionA = "exhibition",
            optionB = "spread",
            optionC = "proximity",
            optionD = "collapse",
            optionE = "replication",
            correctOption = "B",
            explanation = "spread: yayılma. Tarım uygulamalarının yayılması (spread), göçebe yaşam tarzından yerleşik medeniyetlere geçişi hızlandırdı.",
            illustrationEmoji = "🌾"
        ),
        Grade8TestQuestion(
            id = "th6_t5_q4",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "4. Low rainfall and high temperatures are ---- factors for plants' and animals' growth and sustainable metabolic cycles.",
            optionA = "inessential",
            optionB = "effective",
            optionC = "doubted",
            optionD = "impartial",
            optionE = "limiting",
            correctOption = "E",
            explanation = "limiting: sınırlandırıcı, kısıtlayıcı. Düşük yağış ve yüksek sıcaklıklar, bitki ve hayvanların büyümesi ve sürdürülebilir metabolik döngüleri için sınırlayıcı (limiting) faktörlerdir.",
            illustrationEmoji = "🌵"
        ),
        Grade8TestQuestion(
            id = "th6_t5_q5",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "5. Ancient civilisations' dependence on oral traditions was the ---- difficulty in transmitting knowledge over generations.",
            optionA = "major",
            optionB = "exclusive",
            optionC = "trivial",
            optionD = "impressive",
            optionE = "unexpected",
            correctOption = "A",
            explanation = "major: ana, başlıca, büyük. Antik medeniyetlerin sözlü geleneklere bağımlılığı, bilginin nesiller boyu aktarılmasındaki ana/başlıca (major) zorluktu.",
            illustrationEmoji = "🗣️"
        ),
        Grade8TestQuestion(
            id = "th6_t5_q6",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "6. The actor had an ---- captivating performance and involved the audience entirely in the character's emotions.",
            optionA = "invulnerably",
            optionB = "intensely",
            optionC = "offensively",
            optionD = "arbitrarily",
            optionE = "insensitively",
            correctOption = "B",
            explanation = "intensely: yoğun bir biçimde, son derece. Oyuncu son derece/yoğun bir biçimde (intensely) büyüleyici bir performans sergiledi ve izleyicileri tamamen karakterin duygularına dahil etti.",
            illustrationEmoji = "🎭"
        ),
        Grade8TestQuestion(
            id = "th6_t5_q7",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "7. The museum curator ---- arranged the pieces in chronological order to offer tourists the region's historical evolution.",
            optionA = "mysteriously",
            optionB = "primarily",
            optionC = "unremarkably",
            optionD = "imperfectly",
            optionE = "deliberately",
            correctOption = "E",
            explanation = "deliberately: kasten, bilerek, planlı olarak. Müze küratörü, turistlere bölgenin tarihi gelişimini sunmak için parçaları bilerek/planlı olarak (deliberately) kronolojik sıraya göre düzenledi.",
            illustrationEmoji = "🏛️"
        ),
        Grade8TestQuestion(
            id = "th6_t5_q8",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "8. Historical archives ---- cultural preservation and the discovery of history through first-hand documents.",
            optionA = "challenge",
            optionB = "classify",
            optionC = "promote",
            optionD = "vanish",
            optionE = "encompass",
            correctOption = "C",
            explanation = "promote: teşvik etmek, desteklemek, katkı sağlamak. Tarihi arşivler kültürel korumayı ve tarihin ilk elden belgelerle keşfedilmesini teşvik eder/destekler (promote).",
            illustrationEmoji = "📜"
        ),
        Grade8TestQuestion(
            id = "th6_t5_q9",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "9. The comedy club ---- its performances to additional nights to meet the growing demand among the local community.",
            optionA = "retrieved",
            optionB = "negotiated",
            optionC = "compiled",
            optionD = "expanded",
            optionE = "jeopardised",
            correctOption = "D",
            explanation = "expanded: genişletmek, artırmak. Komedi kulübü, yerel halk arasındaki artan talebi karşılamak için gösterilerini ek gecelere genişletti/yaydı (expanded).",
            illustrationEmoji = "🎙️"
        ),
        Grade8TestQuestion(
            id = "th6_t5_q10",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "10. People struggle to ---- the true meaning behind abstract paintings, as artists intentionally leave room for interpretation.",
            optionA = "flourish",
            optionB = "identify",
            optionC = "diversify",
            optionD = "hamper",
            optionE = "transmit",
            correctOption = "B",
            explanation = "identify: tanımlamak, tespit etmek, belirlemek. Sanatçılar kasten yoruma açık bıraktığı için, insanlar soyut tabloların arkasındaki gerçek anlamı tespit etmekte/anlamakta (identify) zorlanırlar.",
            illustrationEmoji = "🎨"
        )
    )

    // =========================================================================
    // CONSOLIDATION TEST 4 - Part 2 (Questions 11 - 20)
    // =========================================================================
    val consolidationTest4Part2Questions = listOf(
        Grade8TestQuestion(
            id = "th6_t6_q11",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "11. The tourism board designed an application for tourists to ---- the guides' speeches in their own language.",
            optionA = "bring down",
            optionB = "take in",
            optionC = "reflect on",
            optionD = "cut off",
            optionE = "refer to",
            correctOption = "B",
            explanation = "take in: anlamak, dinleyip kavramak. Turizm kurulu, turistlerin rehberlerin konuşmalarını kendi dillerinde dinleyip kavramaları/anlamaları (take in) için bir uygulama tasarladı.",
            illustrationEmoji = "📱"
        ),
        Grade8TestQuestion(
            id = "th6_t6_q12",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "12. Digitalising ancient documents ---- physical distances and makes historical resources more accessible globally.",
            optionA = "takes away",
            optionB = "keeps on",
            optionC = "derives from",
            optionD = "breaks down",
            optionE = "calls off",
            correctOption = "A",
            explanation = "takes away: ortadan kaldırmak, yok etmek. Antik belgeleri dijitalleştirmek fiziksel mesafeleri ortadan kaldırır (takes away) ve tarihi kaynakları küresel olarak daha erişilebilir kılar.",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "th6_t6_q13",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "13. The authorities ---- commercial filming requests in order to prevent any damage to the historical site.",
            optionA = "broke out",
            optionB = "gave up",
            optionC = "turned down",
            optionD = "kept off",
            optionE = "took after",
            correctOption = "C",
            explanation = "turned down: geri çevirmek, reddetmek. Yetkililer, tarihi alana herhangi bir zarar gelmesini önlemek için ticari film çekim taleplerini geri çevirdi/reddetti (turned down).",
            illustrationEmoji = "🚫"
        ),
        Grade8TestQuestion(
            id = "th6_t6_q14",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "14. Sherlock Holmes is unique ---- fictional detectives with his remarkable skills in solving cases ---- observation and analysis.",
            optionA = "between / along",
            optionB = "as / during",
            optionC = "across / with",
            optionD = "among / through",
            optionE = "within / from",
            correctOption = "D",
            explanation = "among / through: kurgusal dedektifler arasında (among) / gözlem ve analiz yoluyla (through). Sherlock Holmes, gözlem ve analiz yoluyla (through) vakaları çözmedeki olağanüstü becerileriyle kurgusal dedektifler arasında (among) benzersizdir.",
            illustrationEmoji = "🔍"
        ),
        Grade8TestQuestion(
            id = "th6_t6_q15",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "15. Plastic pollution ---- marine life endangers coastal tourism ---- reducing these destinations' natural appeal.",
            optionA = "of / by",
            optionB = "above / without",
            optionC = "at / after",
            optionD = "below / into",
            optionE = "on / up",
            correctOption = "A",
            explanation = "of / by: deniz yaşamının maruz kaldığı plastik kirliliği (of) / çekiciliği azaltarak (-erek/-arak: by reducing). Deniz yaşamındaki plastik kirliliği, bu destinasyonların doğal çekiciliğini azaltarak (by reducing) kıyı turizmini tehlikeye atıyor.",
            illustrationEmoji = "🏖️"
        ),
        Grade8TestQuestion(
            id = "th6_t6_q16",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "16. İlhan Koman is ---- mere recognition as a sculptor; he has works in many locations ---- the world, including Anıtkabir.",
            optionA = "above / on",
            optionB = "without / at",
            optionC = "behind / over",
            optionD = "past / across",
            optionE = "from / throughout",
            correctOption = "D",
            explanation = "past / across: sıradan bir takdirin ötesinde (past) / dünyanın dört bir yanında (across the world). İlhan Koman bir heykeltıraş olarak salt takdirin ötesindedir (past); Anıtkabir de dahil olmak üzere dünya çapında (across the world) birçok yerde eserleri vardır.",
            illustrationEmoji = "🗿"
        ),
        Grade8TestQuestion(
            id = "th6_t6_q17",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "17. Hobbies were once regarded ---- a waste of time, but this view changed ---- more regular working hours and free time.",
            optionA = "up / around",
            optionB = "as / with",
            optionC = "onto / via",
            optionD = "by / on",
            optionE = "besides / to",
            correctOption = "B",
            explanation = "as / with: zaman kaybı olarak görülmek (regarded as) / serbest zaman ile birlikte (with). Hobiler bir zamanlar zaman kaybı olarak görülüyordu (regarded as), ancak daha düzenli çalışma saatleri ve boş zaman ile birlikte (with) bu görüş değişti.",
            illustrationEmoji = "⏳"
        ),
        Grade8TestQuestion(
            id = "th6_t6_q18",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "18. The World Health Organisation offers health resources ---- countries and promotes cooperation ---- health threats.",
            optionA = "into / about",
            optionB = "along / over",
            optionC = "among / on",
            optionD = "around / at",
            optionE = "to / against",
            correctOption = "E",
            explanation = "to / against: ülkelere kaynak sunar (resources to countries) / tehditlere karşı işbirliği (cooperation against threats). Dünya Sağlık Örgütü ülkelere (to) sağlık kaynakları sunar ve sağlık tehditlerine karşı (against) iş birliğini teşvik eder.",
            illustrationEmoji = "🏥"
        ),
        Grade8TestQuestion(
            id = "th6_t19_q19",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "19. Attending the Troia Festival is ---- an observation for tourists; they fully engage in the activities ---- the event.",
            optionA = "beyond / within",
            optionB = "with / against",
            optionC = "about / off",
            optionD = "past / onto",
            optionE = "beneath / by",
            correctOption = "A",
            explanation = "beyond / within: sadece bir gözlemin ötesinde (beyond) / etkinlik içindeki aktiviteler (activities within the event). Troya Festivali'ne katılmak turistler için salt bir gözlemin ötesindedir (beyond); etkinlik kapsamındaki (within) aktivitelere tamamen katılırlar.",
            illustrationEmoji = "🎪"
        ),
        Grade8TestQuestion(
            id = "th6_t20_q20",
            unitTitle = "Theme 6: Consolidation Test 4",
            questionText = "20. ---- the Industrial Age, societies used physical labour ---- the entire cultivation practice, from planting to harvesting.",
            optionA = "During / against",
            optionB = "Alongside / off",
            optionC = "Before / throughout",
            optionD = "Beside / at",
            optionE = "After / over",
            correctOption = "C",
            explanation = "Before / throughout: Sanayi Çağı'ndan önce (Before) / ekimden hasada tüm süreç boyunca (throughout). Sanayi Çağı'ndan önce (Before), toplumlar ekimden hasada kadar tüm tarım uygulaması boyunca (throughout) fiziksel iş gücü kullanıyordu.",
            illustrationEmoji = "🚜"
        )
    )

    val tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = vocabTest6Part1Questions
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = vocabTest6Part2Questions
        ),
        Grade8Test(
            testNumber = 3,
            title = "Test 3",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = consolidationTest3Part1Questions
        ),
        Grade8Test(
            testNumber = 4,
            title = "Test 4",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = consolidationTest3Part2Questions
        ),
        Grade8Test(
            testNumber = 5,
            title = "Test 5",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = consolidationTest4Part1Questions
        ),
        Grade8Test(
            testNumber = 6,
            title = "Test 6",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = consolidationTest4Part2Questions
        ),
        Grade8Test(
            testNumber = 7,
            title = "Test 7",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = Theme6ExtraTestsPart1.test7Questions
        ),
        Grade8Test(
            testNumber = 8,
            title = "Test 8",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = Theme6ExtraTestsPart1.test8Questions
        ),
        Grade8Test(
            testNumber = 9,
            title = "Test 9",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = Theme6ExtraTestsPart1.test9Questions
        ),
        Grade8Test(
            testNumber = 10,
            title = "Test 10",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = Theme6ExtraTestsPart2.test10Questions
        ),
        Grade8Test(
            testNumber = 11,
            title = "Test 11",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = Theme6ExtraTestsPart2.test11Questions
        ),
        Grade8Test(
            testNumber = 12,
            title = "Test 12",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = Theme6ExtraTestsPart2.test12Questions
        ),
        Grade8Test(
            testNumber = 13,
            title = "Test 13",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = Theme6ExtraTestsPart3.test13Questions
        ),
        Grade8Test(
            testNumber = 14,
            title = "Test 14",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = Theme6ExtraTestsPart3.test14Questions
        ),
        Grade8Test(
            testNumber = 15,
            title = "Test 15",
            description = "Theme 6: Arts & Literature (10 Soru)",
            questions = Theme6ExtraTestsPart3.test15Questions
        )
    )
}
