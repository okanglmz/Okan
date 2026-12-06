package com.example.data.repository

import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * Test questions for Theme 4 (History and Time / Tarih ve Zaman)
 * and Theme 5 (Social Life and Culture / Toplum ve Kültür).
 *
 * Each Theme contains 2 tests of 10 questions each (20 questions per theme).
 */
object Theme4And5TestsData {

    // =========================================================================
    // THEME 4: HISTORY AND TIME (2 Tests x 10 Questions = 20 Questions)
    // =========================================================================

    // Theme 4 - Test 1 (Questions 1 - 10)
    val theme4Test1Questions = listOf(
        Grade8TestQuestion(
            id = "th4_t1_q1",
            unitTitle = "Theme 4: History & Time",
            questionText = "1. As soon as humans established permanent communities, they started the ---- of crops to meet their needs for food.",
            optionA = "excavation",
            optionB = "exposure",
            optionC = "migration",
            optionD = "cultivation",
            optionE = "expansion",
            correctOption = "D",
            explanation = "cultivation: tarım, ürün yetiştirme. İnsanlar kalıcı topluluklar kurar kurmaz, yiyecek ihtiyaçlarını karşılamak için ekinlerin ekimine/yetiştirilmesine (cultivation) başladılar.",
            illustrationEmoji = "🌾"
        ),
        Grade8TestQuestion(
            id = "th4_t1_q2",
            unitTitle = "Theme 4: History & Time",
            questionText = "2. Despite the ---- of the Great Fire of London, the city recovered with reconstruction via the same old street plan.",
            optionA = "devastation",
            optionB = "impartiality",
            optionC = "deployment",
            optionD = "appearance",
            optionE = "exactness",
            correctOption = "A",
            explanation = "devastation: yıkım, tahribat. Büyük Londra Yangını'nın yıkımına/tahribatına (devastation) rağmen, şehir aynı eski cadde planıyla yeniden inşa edilerek toparlandı.",
            illustrationEmoji = "🔥"
        ),
        Grade8TestQuestion(
            id = "th4_t1_q3",
            unitTitle = "Theme 4: History & Time",
            questionText = "3. Various ancient civilisations entered into ---- to establish peace and solve international conflicts.",
            optionA = "afflictions",
            optionB = "inhabitants",
            optionC = "invasions",
            optionD = "remains",
            optionE = "negotiations",
            correctOption = "E",
            explanation = "negotiations: müzakereler, görüşmeler. Çeşitli antik medeniyetler barışı tesis etmek ve uluslararası çatışmaları çözmek için müzakerelere (negotiations) girdiler.",
            illustrationEmoji = "📜"
        ),
        Grade8TestQuestion(
            id = "th4_t1_q4",
            unitTitle = "Theme 4: History & Time",
            questionText = "4. Around 1200 BC, some civilisations faced a ---- due to invasions, migrations, and disruptions in trade networks.",
            optionA = "doubt",
            optionB = "collapse",
            optionC = "settlement",
            optionD = "construction",
            optionE = "reflection",
            correctOption = "B",
            explanation = "collapse: çöküş. MÖ 1200 civarında, istilalar, göçler ve ticaret ağlarındaki bozulmalar nedeniyle bazı medeniyetler bir çöküşle (collapse) karşı karşıya kaldı.",
            illustrationEmoji = "🏛️"
        ),
        Grade8TestQuestion(
            id = "th4_t1_q5",
            unitTitle = "Theme 4: History & Time",
            questionText = "5. The ---- examination of historical events can lead to a narrow viewpoint, as it fails to consider different causes and effects.",
            optionA = "partial",
            optionB = "wide",
            optionC = "gorgeous",
            optionD = "surrounding",
            optionE = "indigenous",
            correctOption = "A",
            explanation = "partial: taraflı, eksik/kısmi. Tarihsel olayların taraflı/kısmi (partial) incelenmesi dar bir bakış açısına yol açabilir.",
            illustrationEmoji = "🔍"
        ),
        Grade8TestQuestion(
            id = "th4_t1_q6",
            unitTitle = "Theme 4: History & Time",
            questionText = "6. The ---- archives contain hidden information about the complex diplomatic relations of the ancient society.",
            optionA = "unconstructive",
            optionB = "unapparent",
            optionC = "excavational",
            optionD = "inhabitable",
            optionE = "confidential",
            correctOption = "E",
            explanation = "confidential: gizli. Gizli (confidential) arşivler, antik toplumun karmaşık diplomatik ilişkileri hakkında gizli bilgiler içerir.",
            illustrationEmoji = "🗄️"
        ),
        Grade8TestQuestion(
            id = "th4_t1_q7",
            unitTitle = "Theme 4: History & Time",
            questionText = "7. The ---- earthquake in the ancient city resulted in widespread destruction of historical monuments.",
            optionA = "settled",
            optionB = "subsequent",
            optionC = "collapsed",
            optionD = "undoubted",
            optionE = "catastrophic",
            correctOption = "E",
            explanation = "catastrophic: felaket getiren, yıkıcı. Antik kentteki felaket niteliğindeki (catastrophic) deprem, tarihi anıtların yaygın bir şekilde yıkılmasına neden oldu.",
            illustrationEmoji = "🏚️"
        ),
        Grade8TestQuestion(
            id = "th4_t1_q8",
            unitTitle = "Theme 4: History & Time",
            questionText = "8. Quill pens and inkwells became ---- with the development of the modern fountain pen in the 1800s.",
            optionA = "remaining",
            optionB = "cultivated",
            optionC = "negotiable",
            optionD = "obsolete",
            optionE = "deployable",
            correctOption = "D",
            explanation = "obsolete: modası geçmiş, kullanımdan kalkmış. Tüy kalemler ve hokka mürekkepleri 1800'lerde dolma kalemin gelişmesiyle modası geçmiş/kullanımdan kalkmış (obsolete) hale geldi.",
            illustrationEmoji = "✒️"
        ),
        Grade8TestQuestion(
            id = "th4_t1_q9",
            unitTitle = "Theme 4: History & Time",
            questionText = "9. In Ottoman history, sovereignty passed from father to son, so they ruled the empire ----.",
            optionA = "drastically",
            optionB = "consecutively",
            optionC = "inseparably",
            optionD = "doubtfully",
            optionE = "vanishingly",
            correctOption = "B",
            explanation = "consecutively: art arda, ardışık olarak. Osmanlı tarihinde egemenlik babadan oğula geçmiş, bu nedenle imparatorluğu ardışık olarak / sırayla (consecutively) yönetmişlerdir.",
            illustrationEmoji = "👑"
        ),
        Grade8TestQuestion(
            id = "th4_t1_q10",
            unitTitle = "Theme 4: History & Time",
            questionText = "10. In ancient India, the Maurya Empire used to have ---- governed provinces; the emperor appointed governors to rule each.",
            optionA = "expansively",
            optionB = "initially",
            optionC = "separately",
            optionD = "apparently",
            optionE = "primitively",
            correctOption = "C",
            explanation = "separately: ayrı ayrı. Antik Hindistan'da Maurya İmparatorluğu ayrı ayrı (separately) yönetilen eyaletlere sahipti; imparator her birini yönetmek için valiler atardı.",
            illustrationEmoji = "🗺️"
        )
    )

    // Theme 4 - Test 2 (Questions 11 - 20)
    val theme4Test2Questions = listOf(
        Grade8TestQuestion(
            id = "th4_t2_q11",
            unitTitle = "Theme 4: History & Time",
            questionText = "11. Scholars think it took the ancient Egyptians ---- two decades to build the pyramids with amazing technical skills.",
            optionA = "devastatingly",
            optionB = "impartially",
            optionC = "roughly",
            optionD = "widely",
            optionE = "afflictively",
            correctOption = "C",
            explanation = "roughly: kabaca, yaklaşık olarak. Bilim insanları antik Mısırlıların piramitleri inşa etmelerinin yaklaşık olarak / kabaca (roughly) yirmi yıl sürdüğünü düşünüyor.",
            illustrationEmoji = "📐"
        ),
        Grade8TestQuestion(
            id = "th4_t2_q12",
            unitTitle = "Theme 4: History & Time",
            questionText = "12. The ancient philosopher initially faced doubts about his original ideas but ---- gained common acceptance.",
            optionA = "exactly",
            optionB = "impermanently",
            optionC = "eventually",
            optionD = "hardly",
            optionE = "constructively",
            correctOption = "C",
            explanation = "eventually: sonunda, nihayetinde. Antik filozof başlangıçta fikirleri hakkında şüphelerle karşılaştı ancak sonunda (eventually) genel kabul gördü.",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "th4_t2_q13",
            unitTitle = "Theme 4: History & Time",
            questionText = "13. In ancient history, Alexander the Great planned to ---- the Persian Empire and establish his own empire.",
            optionA = "afflict",
            optionB = "invade",
            optionC = "cultivate",
            optionD = "initiate",
            optionE = "intervene",
            correctOption = "B",
            explanation = "invade: istila etmek. Antik tarihte Büyük İskender Pers İmparatorluğu'nu istila etmeyi (invade) ve kendi imparatorluğunu kurmayı planladı.",
            illustrationEmoji = "⚔️"
        ),
        Grade8TestQuestion(
            id = "th4_t2_q14",
            unitTitle = "Theme 4: History & Time",
            questionText = "14. Civilisations ---- to new areas in search of better resources and opportunities or to escape conflicts and disasters.",
            optionA = "separate",
            optionB = "confide",
            optionC = "remain",
            optionD = "vanish",
            optionE = "migrate",
            correctOption = "E",
            explanation = "migrate: göç etmek. Medeniyetler daha iyi kaynaklar bulmak veya çatışmalardan kaçmak için yeni alanlara göç ederlerdi (migrate).",
            illustrationEmoji = "🚶‍♂️"
        ),
        Grade8TestQuestion(
            id = "th4_t2_q15",
            unitTitle = "Theme 4: History & Time",
            questionText = "15. The team plans to ---- the site next week to find artefacts and gather more information about its historical importance.",
            optionA = "excavate",
            optionB = "counter",
            optionC = "expand",
            optionD = "devastate",
            optionE = "negotiate",
            correctOption = "A",
            explanation = "excavate: kazı yapmak. Ekip, tarihi önemi hakkında bilgi toplamak ve eserler bulmak için alanı kazmayı (excavate) planlıyor.",
            illustrationEmoji = "⛏️"
        ),
        Grade8TestQuestion(
            id = "th4_t2_q16",
            unitTitle = "Theme 4: History & Time",
            questionText = "16. By ---- a huge network of roads and bridges, the Roman Empire facilitated trade across its vast territories.",
            optionA = "inhabiting",
            optionB = "compiling",
            optionC = "remaining",
            optionD = "constructing",
            optionE = "deploying",
            correctOption = "D",
            explanation = "constructing: inşa etmek. Roma İmparatorluğu geniş bir yol ve köprü ağı inşa ederek (constructing) geniş toprakları boyunca ticareti kolaylaştırdı.",
            illustrationEmoji = "🌉"
        ),
        Grade8TestQuestion(
            id = "th4_t2_q17",
            unitTitle = "Theme 4: History & Time",
            questionText = "17. Most modern agricultural techniques ---- the centuries-old farming practices of early civilisations.",
            optionA = "look to",
            optionB = "go away",
            optionC = "derive from",
            optionD = "pull down",
            optionE = "reflect on",
            correctOption = "C",
            explanation = "derive from: -den türemek, -den kaynaklanmak. Çoğu modern tarım tekniği erken medeniyetlerin asırlık çiftçilik uygulamalarından türemiştir/kaynaklanır (derive from).",
            illustrationEmoji = "🚜"
        ),
        Grade8TestQuestion(
            id = "th4_t2_q18",
            unitTitle = "Theme 4: History & Time",
            questionText = "18. In 1871, a disastrous fire ---- in Chicago and left almost one-third of the city’s population homeless.",
            optionA = "turned down",
            optionB = "broke out",
            optionC = "ended up",
            optionD = "took over",
            optionE = "drew on",
            correctOption = "B",
            explanation = "broke out: patlak vermek, çıkmak (yangın/savaş). 1871'de Chicago'da feci bir yangın patlak verdi / çıktı (broke out).",
            illustrationEmoji = "🔥"
        ),
        Grade8TestQuestion(
            id = "th4_t2_q19",
            unitTitle = "Theme 4: History & Time",
            questionText = "19. Many nations tried to ---- Constantinople, but its strong defences kept them from succeeding until 1453.",
            optionA = "go away",
            optionB = "reflect on",
            optionC = "turn down",
            optionD = "break out",
            optionE = "take over",
            correctOption = "E",
            explanation = "take over: ele geçirmek. Birçok ulus Konstantinopolis'i ele geçirmeye (take over) çalıştı ancak güçlü savunması 1453'e kadar onları engelledi.",
            illustrationEmoji = "🏰"
        ),
        Grade8TestQuestion(
            id = "th4_t2_q20",
            unitTitle = "Theme 4: History & Time",
            questionText = "20. Despite considerable efforts, the disagreement between the two tribes ---- starting a conflict over territory.",
            optionA = "ended up",
            optionB = "derived from",
            optionC = "drew on",
            optionD = "looked to",
            optionE = "pulled down",
            correctOption = "A",
            explanation = "ended up: ile sonuçlanmak, son bulmak. Büyük çabalara rağmen iki kabile arasındaki anlaşmazlık toprak çatışması başlatmakla sonuçlandı (ended up).",
            illustrationEmoji = "🏹"
        )
    )

    // =========================================================================
    // THEME 5: SOCIAL LIFE AND CULTURE (2 Tests x 10 Questions = 20 Questions)
    // =========================================================================

    // Theme 5 - Test 1 (Questions 1 - 10)
    val theme5Test1Questions = listOf(
        Grade8TestQuestion(
            id = "th5_t1_q1",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "1. Tourists should follow the local customs to avoid causing any ---- to the local community.",
            optionA = "contentment",
            optionB = "promotion",
            optionC = "convenience",
            optionD = "offence",
            optionE = "allocation",
            correctOption = "D",
            explanation = "offence: kırgınlık, gücenme, hakaret. Turistler yerel topluluğa herhangi bir kırgınlık/gücenme (offence) vermemek için yerel geleneklere uymalıdır.",
            illustrationEmoji = "👥"
        ),
        Grade8TestQuestion(
            id = "th5_t1_q2",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "2. Authorities give high ---- to preserving the city of Quito, as it has the status of a World Heritage Site.",
            optionA = "introduction",
            optionB = "priority",
            optionC = "reputation",
            optionD = "practicality",
            optionE = "revenue",
            correctOption = "B",
            explanation = "priority: öncelik. Yetkililer, Dünya Mirası Alanı statüsüne sahip olduğu için Quito şehrinin korunmasına yüksek öncelik (priority) vermektedir.",
            illustrationEmoji = "🏛️"
        ),
        Grade8TestQuestion(
            id = "th5_t1_q3",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "3. Cultural ---- is crucial to protecting traditions and strengthening the bonds between generations.",
            optionA = "disturbance",
            optionB = "prosperity",
            optionC = "transmission",
            optionD = "identification",
            optionE = "administration",
            correctOption = "C",
            explanation = "transmission: aktarım, iletim. Kültürel aktarım (transmission), gelenekleri korumak ve nesiller arasındaki bağları güçlendirmek için çok önemlidir.",
            illustrationEmoji = "👵"
        ),
        Grade8TestQuestion(
            id = "th5_t1_q4",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "4. Supporting local artists and markets at tourist sites facilitates the ---- of cultural experiences and economic prosperity.",
            optionA = "accommodation",
            optionB = "enhancement",
            optionC = "appropriateness",
            optionD = "employment",
            optionE = "exclusion",
            correctOption = "B",
            explanation = "enhancement: artırma, geliştirme. Turistik yerlerde yerel sanatçıları ve pazarları desteklemek, kültürel deneyimlerin ve ekonomik refahın geliştirilmesini (enhancement) kolaylaştırır.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "th5_t1_q5",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "5. The guided shuttle service to cultural heritage sites offers a ---- transportation option for tourists.",
            optionA = "promotable",
            optionB = "predominant",
            optionC = "mysterious",
            optionD = "provincial",
            optionE = "convenient",
            correctOption = "E",
            explanation = "convenient: elverişli, uygun, rahat. Kültürel miras alanlarına rehberli servis hizmeti, turistler için elverişli/rahat (convenient) bir ulaşım seçeneği sunar.",
            illustrationEmoji = "🚌"
        ),
        Grade8TestQuestion(
            id = "th5_t1_q6",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "6. Wearing comfortable and ---- clothes during a journey ensures a more enjoyable and stress-free experience.",
            optionA = "disapproving",
            optionB = "unidentified",
            optionC = "practical",
            optionD = "precious",
            optionE = "outdated",
            correctOption = "C",
            explanation = "practical: pratik, kullanışlı. Bir yolculuk sırasında rahat ve pratik/kullanışlı (practical) giysiler giymek daha keyifli bir deneyim sağlar.",
            illustrationEmoji = "👕"
        ),
        Grade8TestQuestion(
            id = "th5_t1_q7",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "7. In many cultures, it is polite and ---- to bring a small gift as a sign of gratitude when you are visiting someone’s home.",
            optionA = "customary",
            optionB = "exclusive",
            optionC = "transmissive",
            optionD = "accelerating",
            optionE = "obvious",
            correctOption = "A",
            explanation = "customary: geleneksel, adet olan. Birinin evini ziyaret ederken küçük bir hediye getirmek kibar ve geleneksel/adet olan (customary) bir davranıştır.",
            illustrationEmoji = "🎁"
        ),
        Grade8TestQuestion(
            id = "th5_t1_q8",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "8. To show respect for the religious and cultural rules of the places you visit, you need to wear an ---- outfit.",
            optionA = "appropriate",
            optionB = "administrative",
            optionC = "employable",
            optionD = "offensive",
            optionE = "enormous",
            correctOption = "A",
            explanation = "appropriate: uygun, münasip. Ziyaret ettiğiniz yerlerin kurallarına saygı göstermek için uygun (appropriate) bir kıyafet giymeniz gerekir.",
            illustrationEmoji = "👗"
        ),
        Grade8TestQuestion(
            id = "th5_t1_q9",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "9. Tourists often prefer local markets to souvenir shops in popular tourist spots because of the shops’ ---- high prices.",
            optionA = "practicably",
            optionB = "exclusively",
            optionC = "rapidly",
            optionD = "overly",
            optionE = "mysteriously",
            correctOption = "D",
            explanation = "overly: aşırı derecede. Turistler hediyelik eşya dükkanlarının aşırı (overly) yüksek fiyatları nedeniyle yerel pazarları tercih ederler.",
            illustrationEmoji = "🏷️"
        ),
        Grade8TestQuestion(
            id = "th5_t1_q10",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "10. The Louvre Museum in Paris was ---- a royal palace, but during the French Revolution, it became a public museum.",
            optionA = "obviously",
            optionB = "previously",
            optionC = "markedly",
            optionD = "contentedly",
            optionE = "inappropriately",
            correctOption = "B",
            explanation = "previously: önceden, daha önce. Paris'teki Louvre Müzesi daha önce (previously) bir kraliyet sarayıydı, ancak Fransız Devrimi sırasında halka açık bir müze oldu.",
            illustrationEmoji = "🏛️"
        )
    )

    // Theme 5 - Test 2 (Questions 11 - 20)
    val theme5Test2Questions = listOf(
        Grade8TestQuestion(
            id = "th5_t2_q11",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "11. By ---- covering dining and other facilities, all-inclusive hotels simplify the vacation experience and boost relaxation.",
            optionA = "spontaneously",
            optionB = "entirely",
            optionC = "reputably",
            optionD = "disturbingly",
            optionE = "tightly",
            correctOption = "B",
            explanation = "entirely: tamamen, bütünüyle. Her şey dahil oteller, yemek ve diğer olanakları tamamen (entirely) karşılayarak tatil deneyimini basitleştirir.",
            illustrationEmoji = "🏨"
        ),
        Grade8TestQuestion(
            id = "th5_t2_q12",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "12. The social media campaign of the airline company was ---- successful, as it reached millions of users in a short time.",
            optionA = "inconveniently",
            optionB = "approvingly",
            optionC = "prosperously",
            optionD = "enormously",
            optionE = "impractically",
            correctOption = "D",
            explanation = "enormously: son derece, muazzam derecede. Havayolu şirketinin sosyal medya kampanyası, kısa sürede milyonlarca kullanıcıya ulaşarak son derece/muazzam derecede (enormously) başarılı oldu.",
            illustrationEmoji = "✈️"
        ),
        Grade8TestQuestion(
            id = "th5_t2_q13",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "13. Virtual reality technologies have ---- the growth of virtual tourism and allowed people to explore places from home easily.",
            optionA = "identified",
            optionB = "disapproved",
            optionC = "excluded",
            optionD = "outdated",
            optionE = "accelerated",
            correctOption = "E",
            explanation = "accelerated: hızlandırmak. Sanal gerçeklik teknolojileri sanal turizmin büyümesini hızlandırdı (accelerated) ve insanların evden keşfetmelerini sağladı.",
            illustrationEmoji = "🥽"
        ),
        Grade8TestQuestion(
            id = "th5_t2_q14",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "14. Limited transportation options in a city can ---- access to remote cultural sites and reduce the number of visitors.",
            optionA = "hamper",
            optionB = "promote",
            optionC = "enhance",
            optionD = "introduce",
            optionE = "practise",
            correctOption = "A",
            explanation = "hamper: engellemek, köstek olmak. Şehirdeki sınırlı ulaşım seçenekleri uzak kültürel alanlara erişimi engelleyebilir (hamper).",
            illustrationEmoji = "🚧"
        ),
        Grade8TestQuestion(
            id = "th5_t2_q15",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "15. Hotels often ---- local chefs to offer visitors authentic regional cuisine during their stay.",
            optionA = "disturb",
            optionB = "preserve",
            optionC = "employ",
            optionD = "offend",
            optionE = "transmit",
            correctOption = "C",
            explanation = "employ: işe almak, istihdam etmek. Oteller konaklamaları sırasında ziyaretçilere otantik bölgesel mutfak sunmak için sıklıkla yerel şefleri istihdam eder (employ).",
            illustrationEmoji = "👨‍🍳"
        ),
        Grade8TestQuestion(
            id = "th5_t2_q16",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "16. For the addition of a historical site to the World Heritage List, UNESCO must ---- the site’s unique and exceptional features.",
            optionA = "allocate",
            optionB = "predominate",
            optionC = "accommodate",
            optionD = "approve",
            optionE = "content",
            correctOption = "D",
            explanation = "approve: onaylamak. Tarihi bir alanın Dünya Mirası Listesi'ne eklenmesi için UNESCO'nun sitenin benzersiz özelliklerini onaylaması (approve) gerekir.",
            illustrationEmoji = "✅"
        ),
        Grade8TestQuestion(
            id = "th5_t2_q17",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "17. Even though things have changed over the years, the town’s older people still ---- living with their traditions.",
            optionA = "come across",
            optionB = "keep on",
            optionC = "fall apart",
            optionD = "set out",
            optionE = "bring about",
            correctOption = "B",
            explanation = "keep on: devam etmek, sürdürmek. Yıllar içinde bir şeyler değişmiş olsa da, kasabanın yaşlıları hala gelenekleriyle yaşamaya devam ediyor (keep on).",
            illustrationEmoji = "👵"
        ),
        Grade8TestQuestion(
            id = "th5_t2_q18",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "18. The town could ---- in the competitive global tourism sector if it fails to adapt to changing cultural trends.",
            optionA = "refer to",
            optionB = "take after",
            optionC = "figure out",
            optionD = "fall behind",
            optionE = "go through",
            correctOption = "D",
            explanation = "fall behind: geride kalmak. Kasaba değişen kültürel trendlere uyum sağlayamazsa küresel turizm sektöründe geride kalabilir (fall behind).",
            illustrationEmoji = "📉"
        ),
        Grade8TestQuestion(
            id = "th5_t2_q19",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "19. As a tourist, you can quickly ---- local customs by observing the behaviours of people around you.",
            optionA = "keep on",
            optionB = "bring about",
            optionC = "go through",
            optionD = "fall apart",
            optionE = "figure out",
            correctOption = "E",
            explanation = "figure out: anlamak, çözmek. Bir turist olarak etrafınızdaki insanların davranışlarını gözlemleyerek yerel gelenekleri hızla anlayabilirsiniz / çözebilirsiniz (figure out).",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "th5_t2_q20",
            unitTitle = "Theme 5: Social Life & Culture",
            questionText = "20. As soon as the sun rose, the visitors ---- on a cultural adventure to discover the hidden beauties of the town.",
            optionA = "referred to",
            optionB = "came across",
            optionC = "set out",
            optionD = "took after",
            optionE = "fell behind",
            correctOption = "C",
            explanation = "set out: yola çıkmak. Güneş doğar doğmaz ziyaretçiler kasabanın gizli güzelliklerini keşfetmek için kültürel bir maceraya doğru yola çıktılar (set out).",
            illustrationEmoji = "🧭"
        )
    )

    val theme4Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1",
            description = "Theme 4: History & Time (10 Soru)",
            questions = theme4Test1Questions
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2",
            description = "Theme 4: History & Time (10 Soru)",
            questions = theme4Test2Questions
        ),
        Grade8Test(
            testNumber = 3,
            title = "Test 3",
            description = "Theme 4: History & Civilisation (10 Soru)",
            questions = Theme4ExtraTestsPart1.test3Questions
        ),
        Grade8Test(
            testNumber = 4,
            title = "Test 4",
            description = "Theme 4: History & Civilisation (10 Soru)",
            questions = Theme4ExtraTestsPart1.test4Questions
        ),
        Grade8Test(
            testNumber = 5,
            title = "Test 5",
            description = "Theme 4: History & Civilisation (10 Soru)",
            questions = Theme4ExtraTestsPart1.test5Questions
        ),
        Grade8Test(
            testNumber = 6,
            title = "Test 6",
            description = "Theme 4: History & Civilisation (10 Soru)",
            questions = Theme4ExtraTestsPart2.test6Questions
        ),
        Grade8Test(
            testNumber = 7,
            title = "Test 7",
            description = "Theme 4: History & Civilisation (10 Soru)",
            questions = Theme4ExtraTestsPart2.test7Questions
        ),
        Grade8Test(
            testNumber = 8,
            title = "Test 8",
            description = "Theme 4: History & Civilisation (10 Soru)",
            questions = Theme4ExtraTestsPart2.test8Questions
        ),
        Grade8Test(
            testNumber = 9,
            title = "Test 9",
            description = "Theme 4: History & Civilisation (10 Soru)",
            questions = Theme4ExtraTestsPart3.test9Questions
        ),
        Grade8Test(
            testNumber = 10,
            title = "Test 10",
            description = "Theme 4: History & Civilisation (10 Soru)",
            questions = Theme4ExtraTestsPart3.test10Questions
        ),
        Grade8Test(
            testNumber = 11,
            title = "Test 11",
            description = "Theme 4: History & Civilisation (10 Soru)",
            questions = Theme4ExtraTestsPart3.test11Questions
        )
    )

    val theme5Tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1",
            description = "Theme 5: Social Life & Culture (10 Soru)",
            questions = theme5Test1Questions
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2",
            description = "Theme 5: Social Life & Culture (10 Soru)",
            questions = theme5Test2Questions
        ),
        Grade8Test(
            testNumber = 3,
            title = "Test 3",
            description = "Theme 5: Culture & Tourism (10 Soru)",
            questions = Theme5ExtraTestsPart1.test3Questions
        ),
        Grade8Test(
            testNumber = 4,
            title = "Test 4",
            description = "Theme 5: Culture & Tourism (10 Soru)",
            questions = Theme5ExtraTestsPart1.test4Questions
        ),
        Grade8Test(
            testNumber = 5,
            title = "Test 5",
            description = "Theme 5: Culture & Tourism (10 Soru)",
            questions = Theme5ExtraTestsPart1.test5Questions
        ),
        Grade8Test(
            testNumber = 6,
            title = "Test 6",
            description = "Theme 5: Culture & Tourism (10 Soru)",
            questions = Theme5ExtraTestsPart2.test6Questions
        ),
        Grade8Test(
            testNumber = 7,
            title = "Test 7",
            description = "Theme 5: Culture & Tourism (10 Soru)",
            questions = Theme5ExtraTestsPart2.test7Questions
        ),
        Grade8Test(
            testNumber = 8,
            title = "Test 8",
            description = "Theme 5: Culture & Tourism (10 Soru)",
            questions = Theme5ExtraTestsPart2.test8Questions
        ),
        Grade8Test(
            testNumber = 9,
            title = "Test 9",
            description = "Theme 5: Culture & Tourism (10 Soru)",
            questions = Theme5ExtraTestsPart3.test9Questions
        ),
        Grade8Test(
            testNumber = 10,
            title = "Test 10",
            description = "Theme 5: Culture & Tourism (10 Soru)",
            questions = Theme5ExtraTestsPart3.test10Questions
        ),
        Grade8Test(
            testNumber = 11,
            title = "Test 11",
            description = "Theme 5: Culture & Tourism (10 Soru)",
            questions = Theme5ExtraTestsPart3.test11Questions
        )
    )
}
