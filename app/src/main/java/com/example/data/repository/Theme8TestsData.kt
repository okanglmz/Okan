package com.example.data.repository

import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * Test questions for Theme 8 (Science and Technology / Bilim ve Teknoloji).
 * Each test contains 10 questions.
 * Titles are strictly: Test 1, Test 2, Test 3, Test 4, etc.
 */
object Theme8TestsData {

    // =========================================================================
    // TEST 1 (Vocabulary Test 8: Questions 1 - 10)
    // =========================================================================
    val test1Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t1_q1",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "1. The World Health Organisation declared a global health emergency due to the ---- of a new infectious disease.",
            optionA = "insight",
            optionB = "outbreak",
            optionC = "suspicion",
            optionD = "invention",
            optionE = "division",
            correctOption = "B",
            explanation = "outbreak: salgın, patlak verme. Dünya Sağlık Örgütü, yeni bir bulaşıcı hastalığın patlak vermesi/salgını (outbreak) nedeniyle küresel sağlık acil durumu ilan etti.",
            illustrationEmoji = "🦠"
        ),
        Grade8TestQuestion(
            id = "th8_t1_q2",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "2. Theoretical physicists create ---- with mathematical models, while experimental physicists try to prove these theories.",
            optionA = "necessities",
            optionB = "shifts",
            optionC = "speculations",
            optionD = "relations",
            optionE = "indications",
            correctOption = "C",
            explanation = "speculations: varsayımlar, kuramsal yaklaşımlar. Teorik fizikçiler matematiksel modellerle varsayımlar (speculations) oluştururken, deneysel fizikçiler bu teorileri kanıtlamaya çalışır.",
            illustrationEmoji = "⚛️"
        ),
        Grade8TestQuestion(
            id = "th8_t1_q3",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "3. The field of botany explores the ---- of plant species and their adaptations to different climates and conditions.",
            optionA = "estimation",
            optionB = "insistence",
            optionC = "measurement",
            optionD = "relativity",
            optionE = "variety",
            correctOption = "E",
            explanation = "variety: çeşitlilik, tür zenginliği. Botanik bilimi, bitki türlerinin çeşitliliğini (variety) ve farklı iklim ile koşullara adaptasyonlarını araştırır.",
            illustrationEmoji = "🌿"
        ),
        Grade8TestQuestion(
            id = "th8_t1_q4",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "4. The ---- of weather forecasting models has greatly improved with advancements in meteorological technology.",
            optionA = "deficit",
            optionB = "process",
            optionC = "progression",
            optionD = "accuracy",
            optionE = "proof",
            correctOption = "D",
            explanation = "accuracy: doğruluk, kesinlik, isabet oranı. Meteoroloji teknolojisindeki gelişmelerle hava tahmin modellerinin doğruluğu (accuracy) büyük ölçüde arttı.",
            illustrationEmoji = "🌤️"
        ),
        Grade8TestQuestion(
            id = "th8_t1_q5",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "5. A few dust particles on a smartphone camera lens might be ----, as they usually do not affect the photos' quality.",
            optionA = "insistent",
            optionB = "feasible",
            optionC = "negligible",
            optionD = "provable",
            optionE = "deficient",
            correctOption = "C",
            explanation = "negligible: ihmal edilebilir, önemsiz. Akıllı telefon kamerasındaki birkaç toz zerresi fotoğraf kalitesini genelde etkilemediği için ihmal edilebilir (negligible) düzeyde olabilir.",
            illustrationEmoji = "🔍"
        ),
        Grade8TestQuestion(
            id = "th8_t1_q6",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "6. Artificial intelligence raises concerns about ---- future effects, such as the loss of employment.",
            optionA = "advanced",
            optionB = "duplicate",
            optionC = "unrelated",
            optionD = "imprecise",
            optionE = "potential",
            correctOption = "E",
            explanation = "potential: olası, potansiyel. Yapay zekâ, istihdam kaybı gibi olası/potansiyel (potential) gelecekteki etkileri hakkında endişelere yol açıyor.",
            illustrationEmoji = "🤖"
        ),
        Grade8TestQuestion(
            id = "th8_t1_q7",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "7. A steady Internet connection without sudden drops or interruptions is possible with ---- Wi-Fi signals.",
            optionA = "consistent",
            optionB = "revealing",
            optionC = "unprogressive",
            optionD = "insufficient",
            optionE = "ungrateful",
            correctOption = "A",
            explanation = "consistent: tutarlı, istikrarlı, kesintisiz. Ani düşüşler veya kopmalar olmayan kararlı bir internet bağlantısı, istikrarlı/kesintisiz (consistent) Wi-Fi sinyalleri ile mümkündür.",
            illustrationEmoji = "📶"
        ),
        Grade8TestQuestion(
            id = "th8_t1_q8",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "8. In the digital world, antivirus programs are ---- for protection against online threats and guaranteeing privacy.",
            optionA = "indicative",
            optionB = "complicated",
            optionC = "immeasurable",
            optionD = "necessary",
            optionE = "inaccurate",
            correctOption = "D",
            explanation = "necessary: gerekli, zorunlu. Dijital dünyada antivirüs programları, çevrim içi tehditlere karşı korunmak ve gizliliği garanti altına almak için gereklidir (necessary).",
            illustrationEmoji = "🛡️"
        ),
        Grade8TestQuestion(
            id = "th8_t1_q9",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "9. Electric vehicles are ---- used as a sustainable alternative to traditional fossil fuel-powered cars in many countries.",
            optionA = "artificially",
            optionB = "extensively",
            optionC = "defectively",
            optionD = "quantitatively",
            optionE = "insightfully",
            correctOption = "B",
            explanation = "extensively: yaygın olarak, geniş çapta. Elektrikli araçlar birçok ülkede geleneksel fosil yakıtlı arabalara sürdürülebilir bir alternatif olarak yaygın bir şekilde (extensively) kullanılmaktadır.",
            illustrationEmoji = "🚗"
        ),
        Grade8TestQuestion(
            id = "th8_t1_q10",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "10. Before introducing a new product, companies often need to ensure that samples are ---- tested for reliability.",
            optionA = "inconsistently",
            optionB = "virtually",
            optionC = "speculatively",
            optionD = "sufficiently",
            optionE = "unfeasibly",
            correctOption = "D",
            explanation = "sufficiently: yeterince, yeterli düzeyde. Yeni bir ürünü piyasaya sürmeden önce şirketlerin numunelerin güvenilirlik açısından yeterince (sufficiently) test edildiğinden emin olmaları gerekir.",
            illustrationEmoji = "🧪"
        )
    )

    // =========================================================================
    // TEST 2 (Vocabulary Test 8: Questions 11 - 20)
    // =========================================================================
    val test2Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t2_q11",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "11. The lifespan of electronic device batteries is ---- influenced by charging habits and usage frequency.",
            optionA = "variably",
            optionB = "suspiciously",
            optionC = "divisively",
            optionD = "inventively",
            optionE = "gratefully",
            correctOption = "A",
            explanation = "variably: değişken şekilde. Elektronik cihaz bataryalarının kullanım ömrü, şarj alışkanlıkları ve kullanım sıklığından değişken şekilde (variably) etkilenir.",
            illustrationEmoji = "🔋"
        ),
        Grade8TestQuestion(
            id = "th8_t2_q12",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "12. Scientists carefully placed the thermometer on the stand to measure the laboratory's temperature ----.",
            optionA = "allegedly",
            optionB = "relatively",
            optionC = "unnecessarily",
            optionD = "indivisibly",
            optionE = "precisely",
            correctOption = "E",
            explanation = "precisely: tam olarak, hassas/kesin bir şekilde. Bilim insanları laboratuvarın sıcaklığını tam ve hassas biçimde (precisely) ölçmek için termometreyi sehpaya dikkatlice yerleştirdiler.",
            illustrationEmoji = "🌡️"
        ),
        Grade8TestQuestion(
            id = "th8_t2_q13",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "13. The satellite project will ---- the mysteries of our solar system and give information about the unknown planets.",
            optionA = "duplicate",
            optionB = "invent",
            optionC = "insist",
            optionD = "reveal",
            optionE = "measure",
            correctOption = "D",
            explanation = "reveal: açığa çıkarmak, gözler önüne sermek. Uydu projesi, güneş sistemimizin gizemlerini açığa çıkaracak (reveal) ve bilinmeyen gezegenler hakkında bilgi verecektir.",
            illustrationEmoji = "🛰️"
        ),
        Grade8TestQuestion(
            id = "th8_t2_q14",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "14. The inclusion of technology in disaster planning helps meteorologists ---- storm routes and severity.",
            optionA = "neglect",
            optionB = "estimate",
            optionC = "process",
            optionD = "divide",
            optionE = "progress",
            correctOption = "B",
            explanation = "estimate: tahmin etmek, kestirmek. Afet planlamasına teknolojinin dâhil edilmesi, meteorologların fırtına rotalarını ve şiddetini tahmin etmelerine (estimate) yardımcı olur.",
            illustrationEmoji = "🌪️"
        ),
        Grade8TestQuestion(
            id = "th8_t2_q15",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "15. Researchers follow strict rules and ethical guidelines throughout their studies to ---- the credibility of their findings.",
            optionA = "shift",
            optionB = "complicate",
            optionC = "devise",
            optionD = "relate",
            optionE = "maintain",
            correctOption = "E",
            explanation = "maintain: sürdürmek, korumak. Araştırmacılar, bulgularının güvenilirliğini korumak/sürdürmek (maintain) için çalışmaları boyunca katı kurallara ve etik ilkelere uyarlar.",
            illustrationEmoji = "📜"
        ),
        Grade8TestQuestion(
            id = "th8_t2_q16",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "16. Neuroscientists ---- microscopic electrodes into the brain to study neuron function by recording electrical signals.",
            optionA = "indicate",
            optionB = "examine",
            optionC = "insert",
            optionD = "suspect",
            optionE = "consist",
            correctOption = "C",
            explanation = "insert: yerleştirmek, sokmak. Sinirbilimciler elektriksel sinyalleri kaydederek nöron fonksiyonlarını incelemek için beyne mikroskobik elektrotlar yerleştirirler (insert).",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "th8_t2_q17",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "17. To ---- the safety and effectiveness of a vaccine, extensive clinical trials are conducted with thousands of participants.",
            optionA = "fall through",
            optionB = "find out",
            optionC = "run into",
            optionD = "deal with",
            optionE = "take on",
            correctOption = "B",
            explanation = "find out: ortaya çıkarmak, tespit etmek, öğrenmek. Bir aşının güvenliğini ve etkinliğini tespit etmek/öğrenmek (find out) için binlerce katılımcıyla kapsamlı klinik deneyler yürütülür.",
            illustrationEmoji = "💉"
        ),
        Grade8TestQuestion(
            id = "th8_t2_q18",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "18. The smartphone can easily ---- a virtual reality device by connecting to a compatible VR headset.",
            optionA = "turn into",
            optionB = "give in",
            optionC = "carry out",
            optionD = "take on",
            optionE = "put through",
            correctOption = "A",
            explanation = "turn into: -e dönüşmek. Akıllı telefon, uyumlu bir VR gözlüğüne bağlanarak kolayca bir sanal gerçeklik cihazına dönüşebilir (turn into).",
            illustrationEmoji = "🥽"
        ),
        Grade8TestQuestion(
            id = "th8_t2_q19",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "19. During software development, programmers may ---- challenges, such as making it work on different operating systems.",
            optionA = "give in",
            optionB = "fall through",
            optionC = "carry out",
            optionD = "run into",
            optionE = "set up",
            correctOption = "D",
            explanation = "run into: karşılaşmak, toslamak (zorlukla). Yazılım geliştirme sürecinde programcılar, yazılımı farklı işletim sistemlerinde çalıştırmak gibi zorluklarla karşılaşabilirler (run into).",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "th8_t2_q20",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "20. The scientists plan to ---- a laboratory that will have the latest technology and equipment for their research projects.",
            optionA = "put through",
            optionB = "turn into",
            optionC = "set up",
            optionD = "find out",
            optionE = "deal with",
            correctOption = "C",
            explanation = "set up: kurmak. Bilim insanları araştırma projeleri için en son teknoloji ve ekipmanlara sahip bir laboratuvar kurmayı (set up) planlıyorlar.",
            illustrationEmoji = "🔬"
        )
    )

    // =========================================================================
    // TEST 3 (Revision Test 1: Questions 1 - 10)
    // =========================================================================
    val test3Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t3_q1",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "1. Plastic waste in the oceans has become a growing ---- and requires urgent measures to protect marine ecosystems.",
            optionA = "density",
            optionB = "province",
            optionC = "concern",
            optionD = "reason",
            optionE = "resident",
            correctOption = "C",
            explanation = "concern: endişe, kaygı. Okyanuslardaki plastik atıklar giderek büyüyen bir endişe (concern) kaynağı haline gelmiştir ve deniz ekosistemlerini korumak için acil önlemler gerektirmektedir.",
            illustrationEmoji = "🌊"
        ),
        Grade8TestQuestion(
            id = "th8_t3_q2",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "2. You should increase your ---- of probiotic-rich foods like yoghurt in order to get the benefits of good bacteria.",
            optionA = "abundance",
            optionB = "intensity",
            optionC = "limitation",
            optionD = "consumption",
            optionE = "insensitivity",
            correctOption = "D",
            explanation = "consumption: tüketim. Yararlı bakterilerin faydalarını görmek için yoğurt gibi probiyotik açısından zengin gıdaların tüketimini (consumption) artırmalısınız.",
            illustrationEmoji = "🥛"
        ),
        Grade8TestQuestion(
            id = "th8_t3_q3",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "3. Thanks to advancements in space technology, scientists can make accurate ---- about future astronomical events.",
            optionA = "predictions",
            optionB = "disorders",
            optionC = "compliments",
            optionD = "nutrients",
            optionE = "remains",
            correctOption = "A",
            explanation = "predictions: tahminler, öngörüler. Uzay teknolojisindeki gelişmeler sayesinde bilim insanları gelecekteki astronomik olaylar hakkında doğru tahminler (predictions) yapabilmektedir.",
            illustrationEmoji = "🔭"
        ),
        Grade8TestQuestion(
            id = "th8_t3_q4",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "4. The melting glaciers provide undeniable ---- of climate change’s impact on our planet’s ecosystem.",
            optionA = "dedication",
            optionB = "sarcasm",
            optionC = "proof",
            optionD = "threat",
            optionE = "quantity",
            correctOption = "C",
            explanation = "proof: kanıt, delil. Eriyen buzullar, iklim değişikliğinin gezegenimizin ekosistemi üzerindeki etkisinin inkâr edilemez bir kanıtını (proof) sunmaktadır.",
            illustrationEmoji = "🧊"
        ),
        Grade8TestQuestion(
            id = "th8_t3_q5",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "5. Parents with a family history of type 1 diabetes are more ---- to pass on the illness to their children.",
            optionA = "crucial",
            optionB = "insistent",
            optionC = "rapid",
            optionD = "initial",
            optionE = "likely",
            correctOption = "E",
            explanation = "likely: olası, muhtemel (be likely to: muhtemel olmak). Ailesinde tip 1 diyabet geçmişi olan ebeveynlerin hastalığı çocuklarına geçirmesi daha olasıdır (likely).",
            illustrationEmoji = "🧬"
        ),
        Grade8TestQuestion(
            id = "th8_t3_q6",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "6. International conferences offer a ---- learning platform for scientists worldwide to exchange ideas and discoveries.",
            optionA = "mutual",
            optionB = "reversible",
            optionC = "brief",
            optionD = "trivial",
            optionE = "tight",
            correctOption = "A",
            explanation = "mutual: karşılıklı, ortak. Uluslararası konferanslar, dünya çapındaki bilim insanlarının fikir ve keşif alışverişinde bulunmaları için karşılıklı/ortak (mutual) bir öğrenme platformu sunar.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "th8_t3_q7",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "7. Since the exploration of Mars began, there has been a ---- increase in our knowledge about the red planet.",
            optionA = "different",
            optionB = "progressive",
            optionC = "dissimilar",
            optionD = "spontaneous",
            optionE = "feasible",
            correctOption = "B",
            explanation = "progressive: kademeli, aşamalı, artan. Mars keşfi başladığından beri, kızıl gezegen hakkındaki bilgimizde aşamalı/sürekli artan (progressive) bir artış olmuştur.",
            illustrationEmoji = "🚀"
        ),
        Grade8TestQuestion(
            id = "th8_t3_q8",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "8. Successful online marketing requires the strategic use of social media platforms and a ---- understanding of digital trends.",
            optionA = "prosperous",
            optionB = "demanding",
            optionC = "precious",
            optionD = "substantial",
            optionE = "defective",
            correctOption = "D",
            explanation = "substantial: kapsamlı, esaslı, sağlam. Başarılı çevrim içi pazarlama, sosyal medya platformlarının stratejik kullanımını ve dijital trendlerin esaslı/kapsamlı (substantial) bir şekilde anlaşılmasını gerektirir.",
            illustrationEmoji = "📈"
        ),
        Grade8TestQuestion(
            id = "th8_t3_q9",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "9. If someone wants to participate in outdoor sports or activities, they should dress ---- to ensure comfort and safety.",
            optionA = "appropriately",
            optionB = "uniquely",
            optionC = "primitively",
            optionD = "unavoidably",
            optionE = "profoundly",
            correctOption = "A",
            explanation = "appropriately: uygun şekilde. Bir kimse açık hava sporlarına veya etkinliklerine katılmak istiyorsa, konfor ve güvenliği sağlamak için uygun şekilde (appropriately) giyinmelidir.",
            illustrationEmoji = "🧗"
        ),
        Grade8TestQuestion(
            id = "th8_t3_q10",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "10. The Silk Road connected diverse civilisations and ---- facilitated cultural exchange between East and West.",
            optionA = "suspiciously",
            optionB = "unaffordably",
            optionC = "immensely",
            optionD = "deceptively",
            optionE = "mindfully",
            correctOption = "C",
            explanation = "immensely: muazzam ölçüde, son derece. İpek Yolu farklı medeniyetleri birbirine bağlamış ve Doğu ile Batı arasındaki kültürel alışverişi muazzam ölçüde (immensely) kolaylaştırmıştır.",
            illustrationEmoji = "🐪"
        )
    )

    // =========================================================================
    // TEST 4 (Revision Test 1: Questions 11 - 20)
    // =========================================================================
    val test4Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t4_q11",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "11. Some software might function ---- on outdated devices, as they lack the necessary hardware support.",
            optionA = "immeasurably",
            optionB = "inclusively",
            optionC = "permanently",
            optionD = "apparently",
            optionE = "ineffectively",
            correctOption = "E",
            explanation = "ineffectively: etkisiz şekilde, verimsizce. Bazı yazılımlar, gerekli donanım desteğinden yoksun oldukları için eski cihazlarda etkisiz/verimsiz şekilde (ineffectively) çalışabilir.",
            illustrationEmoji = "📱"
        ),
        Grade8TestQuestion(
            id = "th8_t4_q12",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "12. Digital technology has ---- changed the film-making process by offering innovative tools and creative techniques.",
            optionA = "invisibly",
            optionB = "drastically",
            optionC = "indecisively",
            optionD = "adversely",
            optionE = "arbitrarily",
            correctOption = "B",
            explanation = "drastically: köklü biçimde, önemli ölçüde. Dijital teknoloji, yenilikçi araçlar ve yaratıcı teknikler sunarak film yapım sürecini köklü bir şekilde (drastically) değiştirmiştir.",
            illustrationEmoji = "🎬"
        ),
        Grade8TestQuestion(
            id = "th8_t4_q13",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "13. Taking photographs inside galleries is ---- so that the original conditions of the artefacts can be preserved.",
            optionA = "endured",
            optionB = "released",
            optionC = "promised",
            optionD = "prohibited",
            optionE = "employed",
            correctOption = "D",
            explanation = "prohibited: yasaklanmış. Eserlerin orijinal durumlarının korunabilmesi amacıyla galeriler içinde fotoğraf çekmek yasaklanmıştır (prohibited).",
            illustrationEmoji = "🚫"
        ),
        Grade8TestQuestion(
            id = "th8_t4_q14",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "14. Joining a book club ---- engaging discussions and an opportunity to connect with people of the same mind.",
            optionA = "disperses",
            optionB = "devises",
            optionC = "includes",
            optionD = "allocates",
            optionE = "impairs",
            correctOption = "C",
            explanation = "includes: kapsar, içerir. Bir kitap kulübüne katılmak; sürükleyici tartışmaları ve aynı düşüncedeki insanlarla bağlantı kurma fırsatını kapsar/içerir (includes).",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th8_t4_q15",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "15. Being ---- to varied viewpoints is always beneficial, as it fosters personal growth and creates a more open-minded society.",
            optionA = "deployed",
            optionB = "alleviated",
            optionC = "promoted",
            optionD = "assumed",
            optionE = "exposed",
            correctOption = "E",
            explanation = "exposed: maruz kalmış (be exposed to: maruz kalmak/tanışmak). Farklı bakış açılarına maruz kalmak/tanık olmak (exposed to), kişisel gelişimi teşvik ettiği ve daha açık fikirli bir toplum oluşturduğu için her zaman faydalıdır.",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "th8_t4_q16",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "16. The emergence of online booking platforms has significantly ---- the way that people plan and arrange their travel.",
            optionA = "shifted",
            optionB = "examined",
            optionC = "impressed",
            optionD = "settled",
            optionE = "inserted",
            correctOption = "A",
            explanation = "shifted: değiştirdi, dönüştürdü. Çevrim içi rezervasyon platformlarının ortaya çıkışı, insanların seyahatlerini planlama ve düzenleme biçimini önemli ölçüde değiştirdi (shifted).",
            illustrationEmoji = "✈️"
        ),
        Grade8TestQuestion(
            id = "th8_t4_q17",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "17. In today’s fast-moving world, people usually ---- efficient and time-saving solutions to meet their daily needs.",
            optionA = "take away",
            optionB = "look for",
            optionC = "sell out",
            optionD = "scale down",
            optionE = "reflect on",
            correctOption = "B",
            explanation = "look for: aramak. Günümüzün hızlı dünyasında insanlar günlük ihtiyaçlarını karşılamak için genellikle verimli ve zaman kazandıran çözümler ararlar (look for).",
            illustrationEmoji = "⏱️"
        ),
        Grade8TestQuestion(
            id = "th8_t4_q18",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "18. Governments often ---- preservation projects on historical landmarks to save these cultural treasures for the future.",
            optionA = "hand down",
            optionB = "account for",
            optionC = "come across",
            optionD = "make up",
            optionE = "carry out",
            correctOption = "E",
            explanation = "carry out: yürütmek, uygulamak, icra etmek. Hükümetler bu kültürel hazineleri geleceğe taşımak için tarihi simgeler üzerinde sıklıkla koruma projeleri yürütürler (carry out).",
            illustrationEmoji = "🏛️"
        ),
        Grade8TestQuestion(
            id = "th8_t4_q19",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "19. Including ramps and wider doorways in public spaces ---- greater accessibility for individuals with mobility challenges.",
            optionA = "gets along",
            optionB = "takes after",
            optionC = "falls behind",
            optionD = "brings about",
            optionE = "calls off",
            correctOption = "D",
            explanation = "brings about: yol açmak, beraberinde getirmek, sağlamak. Kamusal alanlara rampalar ve daha geniş kapılar eklemek, hareket kısıtlılığı yaşayan bireyler için daha fazla erişilebilirlik sağlar/beraberinde getirir (brings about).",
            illustrationEmoji = "♿"
        ),
        Grade8TestQuestion(
            id = "th8_t4_q20",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "20. The Impressionist art movement ---- a profound change in artistic expression during the late 19th century.",
            optionA = "worked out",
            optionB = "turned down",
            optionC = "resulted in",
            optionD = "took off",
            optionE = "put through",
            correctOption = "C",
            explanation = "resulted in: ile sonuçlanmak, -e yol açmak. Empresyonist sanat akımı, 19. yüzyılın sonlarında sanatsal ifadede derin bir değişim ile sonuçlandı / değişime yol açtı (resulted in).",
            illustrationEmoji = "🎨"
        )
    )


    // =========================================================================
    // TEST 5 (Questions 1 - 10)
    // =========================================================================
    val test5Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t5_q1",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "1. Many people enjoy musicals, which often have a catchy song as the ---- of the performance.",
            optionA = "endurance",
            optionB = "centrepiece",
            optionC = "release",
            optionD = "intensity",
            optionE = "moderation",
            correctOption = "B",
            explanation = "centrepiece: odak noktası, en can alıcı/en önemli parça. Pek çok insan müzikalleri sever; müzikaller genellikle performansın odak noktası / başyapıtı (centrepiece) olan akılda kalıcı bir şarkıya sahiptir.",
            illustrationEmoji = "🎭"
        ),
        Grade8TestQuestion(
            id = "th8_t5_q2",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "2. The restoration of ancient manuscripts should be carried out with ---- and care in order to preserve their delicate pages.",
            optionA = "integration",
            optionB = "diligence",
            optionC = "abundance",
            optionD = "proximity",
            optionE = "exhibition",
            correctOption = "B",
            explanation = "diligence: özen, titizlik, gayret. Eski el yazmalarının restorasyonu, narin sayfalarını korumak için büyük bir özen/titizlik (diligence) ve dikkatle yürütülmelidir.",
            illustrationEmoji = "📜"
        ),
        Grade8TestQuestion(
            id = "th8_t5_q3",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "3. The ---- of writing systems was a turning point in human history, as it allowed for the recording and preservation of knowledge.",
            optionA = "impression",
            optionB = "process",
            optionC = "invention",
            optionD = "prominence",
            optionE = "downside",
            correctOption = "C",
            explanation = "invention: icat, buluş. Yazı sistemlerinin icadı (invention), bilginin kaydedilmesini ve korunmasını sağladığı için insanlık tarihinde bir dönüm noktası olmuştur.",
            illustrationEmoji = "✍️"
        ),
        Grade8TestQuestion(
            id = "th8_t5_q4",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "4. Charitable organisations play a key role in the ---- of poverty by providing resources and support to those in need.",
            optionA = "allocation",
            optionB = "fierceness",
            optionC = "feasibility",
            optionD = "alleviation",
            optionE = "affordability",
            correctOption = "D",
            explanation = "alleviation: hafifletme, dindirme, azaltma. Hayır kurumları, ihtiyaç sahiplerine kaynak ve destek sağlayarak yoksulluğun hafifletilmesinde (alleviation) kilit rol oynar.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "th8_t5_q5",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "5. The city offers many ---- options for tourists, such as budget-friendly museums, public transportation, and street food.",
            optionA = "occasional",
            optionB = "dense",
            optionC = "instant",
            optionD = "outdated",
            optionE = "affordable",
            correctOption = "E",
            explanation = "affordable: uygun fiyatlı, bütçeye uygun. Şehir; bütçe dostu müzeler, toplu taşıma ve sokak lezzetleri gibi turistler için pek çok hesaplı (affordable) seçenek sunmaktadır.",
            illustrationEmoji = "🏷️"
        ),
        Grade8TestQuestion(
            id = "th8_t5_q6",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "6. Through effective economic reforms, South Korea has become one of the most ---- countries in the world.",
            optionA = "severe",
            optionB = "negligible",
            optionC = "prosperous",
            optionD = "ancient",
            optionE = "destructive",
            correctOption = "C",
            explanation = "prosperous: müreffeh, zengin, kalkınmış. Etkili ekonomik reformlar sayesinde Güney Kore dünyanın en müreffeh/zengin (prosperous) ülkelerinden biri haline gelmiştir.",
            illustrationEmoji = "📈"
        ),
        Grade8TestQuestion(
            id = "th8_t5_q7",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "7. The ---- construction process of the hospital delayed its opening, which affected access to healthcare.",
            optionA = "inevitable",
            optionB = "profound",
            optionC = "delicate",
            optionD = "prolonged",
            optionE = "sustainable",
            correctOption = "D",
            explanation = "prolonged: uzayan, uzun süren. Hastanenin uzun süren (prolonged) inşaat süreci açılışını geciktirdi ve bu da sağlık hizmetlerine erişimi olumsuz etkiledi.",
            illustrationEmoji = "🏥"
        ),
        Grade8TestQuestion(
            id = "th8_t5_q8",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "8. Regular physical activity can ---- stress and improve mental well-being by releasing endorphins.",
            optionA = "deteriorate",
            optionB = "relieve",
            optionC = "expose",
            optionD = "maintain",
            optionE = "expand",
            correctOption = "B",
            explanation = "relieve: hafifletmek, dindirmek, rahatlatmak. Düzenli fiziksel aktivite endorfin salgılayarak stresi hafifletebilir (relieve) ve zihinsel sağlığı iyileştirebilir.",
            illustrationEmoji = "🏃"
        ),
        Grade8TestQuestion(
            id = "th8_t5_q9",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "9. Effective management strategies can help businesses ---- their full potential and achieve long-term success.",
            optionA = "realise",
            optionB = "decline",
            optionC = "prevent",
            optionD = "preserve",
            optionE = "construct",
            correctOption = "A",
            explanation = "realise: gerçekleştirmek, potansiyeli hayata geçirmek. Etkili yönetim stratejileri, işletmelerin tam potansiyellerini gerçekleştirmelerine (realise) ve uzun vadeli başarı elde etmelerine yardımcı olabilir.",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "th8_t5_q10",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "10. The government has put forward plans to ---- urban areas by improving public transport and creating green spaces.",
            optionA = "collapse",
            optionB = "cure",
            optionC = "inhabit",
            optionD = "excavate",
            optionE = "regenerate",
            correctOption = "E",
            explanation = "regenerate: yenilemek, canlandırmak, kentsel dönüşümle geliştirmek. Hükümet, toplu taşımayı geliştirerek ve yeşil alanlar oluşturarak kentsel alanları yenilemek/canlandırmak (regenerate) için planlar sundu.",
            illustrationEmoji = "🌳"
        )
    )

    // =========================================================================
    // TEST 6 (Questions 11 - 20)
    // =========================================================================
    val test6Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t6_q11",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "11. After the earthquake, scientists closely ---- the seismic activity to predict any possible aftershocks.",
            optionA = "allocated",
            optionB = "integrated",
            optionC = "consumed",
            optionD = "relieved",
            optionE = "monitored",
            correctOption = "E",
            explanation = "monitored: izledi, gözlemledi, takip etti. Depremden sonra bilim insanları, olası artçı sarsıntıları tahmin etmek için sismik aktiviteyi yakından izledi (monitored).",
            illustrationEmoji = "📡"
        ),
        Grade8TestQuestion(
            id = "th8_t6_q12",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "12. Although their cultures and lifestyles are very different, both communities share ---- views on environmental preservation.",
            optionA = "identical",
            optionB = "hostile",
            optionC = "abundant",
            optionD = "resistant",
            optionE = "intense",
            correctOption = "A",
            explanation = "identical: tamamen aynı, birebir aynı. Kültürleri ve yaşam tarzları çok farklı olmasına rağmen her iki topluluk da çevrenin korunması konusunda tamamen aynı (identical) görüşleri paylaşıyor.",
            illustrationEmoji = "👥"
        ),
        Grade8TestQuestion(
            id = "th8_t6_q13",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "13. Despite the ---- of the evidence against the suspect, the jury found him guilty of the crime.",
            optionA = "prominence",
            optionB = "endurance",
            optionC = "flimsiness",
            optionD = "dedication",
            optionE = "distinction",
            correctOption = "C",
            explanation = "flimsiness: zayıflık, çürüklük, yetersizlik/dayanıksızlık. Şüpheli aleyhindeki kanıtların zayıflığına/yetersizliğine (flimsiness) rağmen jüri onu suçlu buldu.",
            illustrationEmoji = "⚖️"
        ),
        Grade8TestQuestion(
            id = "th8_t6_q14",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "14. The discovery of penicillin was a ---- moment in medical history that saved millions of lives.",
            optionA = "monumental",
            optionB = "partial",
            optionC = "delicate",
            optionD = "detrimental",
            optionE = "prosperous",
            correctOption = "A",
            explanation = "monumental: devasa, tarihi, çok büyük öneme sahip. Penisilin keşfi, milyonlarca hayat kurtaran ve tıp tarihinde çığır açan devasa/anıtsal (monumental) bir andı.",
            illustrationEmoji = "💊"
        ),
        Grade8TestQuestion(
            id = "th8_t6_q15",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "15. Regular physical activity helps to ---- muscle mass and bone density, which reduces the risk of injury.",
            optionA = "predict",
            optionB = "enhance",
            optionC = "reverse",
            optionD = "deplete",
            optionE = "inhabit",
            correctOption = "B",
            explanation = "enhance: geliştirmek, artırmak, güçlendirmek. Düzenli fiziksel aktivite, kas kütlesini ve kemik yoğunluğunu artırmaya/geliştirmeye (enhance) yardımcı olur, bu da yaralanma riskini azaltır.",
            illustrationEmoji = "💪"
        ),
        Grade8TestQuestion(
            id = "th8_t6_q16",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "16. The new regulations have been ---- applied across all departments to ensure fair treatment for all employees.",
            optionA = "negatively",
            optionB = "fiercely",
            optionC = "consistently",
            optionD = "inadequately",
            optionE = "marginally",
            correctOption = "C",
            explanation = "consistently: tutarlı ve istikrarlı bir şekilde. Yeni düzenlemeler, tüm çalışanlara adil davranılmasını sağlamak amacıyla bütün departmanlarda tutarlı bir şekilde (consistently) uygulandı.",
            illustrationEmoji = "📋"
        ),
        Grade8TestQuestion(
            id = "th8_t6_q17",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "17. The project was deemed to be ---- due to high costs and the lack of resources, so it had to be cancelled.",
            optionA = "immense",
            optionB = "sustainable",
            optionC = "feasible",
            optionD = "impractical",
            optionE = "dense",
            correctOption = "D",
            explanation = "impractical: uygulanamaz, pratik olmayan, kullanışsız. Proje yüksek maliyetler ve kaynak yetersizliği sebebiyle uygulanamaz (impractical) görüldü, bu yüzden iptal edilmek zorunda kalındı.",
            illustrationEmoji = "🚫"
        ),
        Grade8TestQuestion(
            id = "th8_t6_q18",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "18. The company decided to ---- a team of experts to investigate the cause of the system failure.",
            optionA = "call off",
            optionB = "carry out",
            optionC = "bring about",
            optionD = "set up",
            optionE = "back up",
            correctOption = "D",
            explanation = "set up: kurmak, oluşturmak. Şirket, sistem arızasının nedenini araştırmak için bir uzman ekibi kurmaya (set up) karar verdi.",
            illustrationEmoji = "👥"
        ),
        Grade8TestQuestion(
            id = "th8_t6_q19",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "19. We can ---- the project once we receive the necessary funding and resources from our sponsors.",
            optionA = "carry on",
            optionB = "bring down",
            optionC = "look back",
            optionD = "break out",
            optionE = "catch up",
            correctOption = "A",
            explanation = "carry on: devam etmek, sürdürmek. Sponsorlarımızdan gerekli fon ve kaynakları aldıktan sonra projeyi sürdürebiliriz/devam ettirebiliriz (carry on).",
            illustrationEmoji = "▶️"
        ),
        Grade8TestQuestion(
            id = "th8_t6_q20",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "20. The company had to ---- several meetings with potential investors due to a sudden scheduling conflict.",
            optionA = "sort out",
            optionB = "hand down",
            optionC = "drawn on",
            optionD = "brought out",
            optionE = "put off",
            correctOption = "E",
            explanation = "put off: ertelemek. Şirket, ani bir program çakışması nedeniyle potansiyel yatırımcılarla yapılacak birkaç toplantıyı ertelemek (put off) zorunda kaldı.",
            illustrationEmoji = "📅"
        )
    )

    val test7Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "th8_t7_q1",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "1. ---- the book, the author uses various metaphors and symbols ---- a way of adding depth to the storytelling.",
            optionA = "Within / via",
            optionB = "Inside / by",
            optionC = "Beside / into",
            optionD = "Throughout / as",
            optionE = "Behind / for",
            correctOption = "D",
            explanation = "Throughout: kitap boyunca; as a way of: ... yolu olarak/biçimi olarak. Yazar kitap boyunca (throughout the book), hikaye anlatımına derinlik katmanın bir yolu olarak (as a way of) çeşitli metafor ve semboller kullanmaktadır.",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "th8_t7_q2",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "2. Education offers knowledge and skills ---- personal growth and fosters a sense of responsibility ---- contributing to society.",
            optionA = "for / towards",
            optionB = "of / across",
            optionC = "into / below",
            optionD = "via / along",
            optionE = "at / under",
            correctOption = "A",
            explanation = "for personal growth: kişisel gelişim için; responsibility towards contributing: topluma katkı sağlamaya yönelik sorumluluk duygusu. Eğitim kişisel gelişim için (for) bilgi ve beceriler sunar ve topluma katkıda bulunmaya yönelik (towards) sorumluluk bilincini pekiştirir.",
            illustrationEmoji = "🎓"
        ),
        Grade8TestQuestion(
            id = "th8_t7_q3",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "3. ---- the three players who are selected for the national team, two must have experience ---- international tournaments.",
            optionA = "Out of / in",
            optionB = "Beside / against",
            optionC = "Among / at",
            optionD = "Upon / for",
            optionE = "Around / with",
            correctOption = "A",
            explanation = "Out of the three players: milli takıma seçilen üç oyuncudan (üçünün arasından); experience in: ... konusunda tecrübe/deneyim. Üç oyuncudan ikisinin (out of the three players) uluslararası turnuvalarda deneyimi (experience in) olmalıdır.",
            illustrationEmoji = "⚽"
        ),
        Grade8TestQuestion(
            id = "th8_t7_q4",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "4. Some authors write their works ---- a pen name so that they can explore themes ---- their usual genre or style.",
            optionA = "behind / over",
            optionB = "down / following",
            optionC = "through / with",
            optionD = "under / opposite",
            optionE = "around / beneath",
            correctOption = "D",
            explanation = "write under a pen name: müstear/takma isim altında yazmak; opposite their usual genre: alışılagelmiş türlerinin tam aksine/zıttına olan temalar. Bazı yazarlar olağan tarzlarının zıttı (opposite) temaları keşfedebilmek için takma ad altında (under a pen name) yazarlar.",
            illustrationEmoji = "✒️"
        ),
        Grade8TestQuestion(
            id = "th8_t7_q5",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "5. ---- setting out their explorations, sailors would carefully plan their voyages to sail ---- the coast.",
            optionA = "Beyond / next to",
            optionB = "On / following",
            optionC = "Under / during",
            optionD = "Off / around",
            optionE = "Before / down",
            correctOption = "E",
            explanation = "Before setting out: keşiflerine çıkmadan önce; sail down the coast: sahil boyunca / güneye doğru yelken açmak. Denizciler keşiflerine çıkmadan önce (before setting out), kıyı boyunca (down the coast) yelken açmak için seferlerini dikkatle planlarlardı.",
            illustrationEmoji = "⛵"
        ),
        Grade8TestQuestion(
            id = "th8_t7_q6",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "6. ---- the introduction of writing, the stories of diverse civilisations have been preserved ---- written records.",
            optionA = "Until / within",
            optionB = "Since / inside",
            optionC = "Towards / in",
            optionD = "Besides / for",
            optionE = "During / as",
            correctOption = "B",
            explanation = "Since the introduction: yazının ortaya çıkışından/tanıtılmasından bu yana (have been preserved present perfect ile uyumlu); preserved inside written records: yazılı kayıtların içinde muhafaza edilmiştir.",
            illustrationEmoji = "📜"
        ),
        Grade8TestQuestion(
            id = "th8_t7_q7",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "7. ---- arrival in Rome, visitors can explore various historical landmarks and cultural attractions ---- sightseeing bus.",
            optionA = "Past / via",
            optionB = "Upon / by",
            optionC = "After / among",
            optionD = "Through / during",
            optionE = "Opposite / from",
            correctOption = "B",
            explanation = "Upon arrival: varış üzerine / varır varmaz; by sightseeing bus: turistik gezi otobüsü ile (ulaşım aracı bildirirken 'by bus'). Ziyaretçiler Roma'ya varır varmaz (upon arrival), gezi otobüsüyle (by bus) tarihi ve kültürel yerleri keşfedebilirler.",
            illustrationEmoji = "🏛️"
        ),
        Grade8TestQuestion(
            id = "th8_t7_q8",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "8. ---- the identification of any cyberthreat, organisations take stricter measures ---- reinforced firewalls and security layers.",
            optionA = "Without / onto",
            optionB = "Alongside / up",
            optionC = "Outside of / to",
            optionD = "Following / via",
            optionE = "Upon / between",
            correctOption = "D",
            explanation = "Following the identification: herhangi bir siber tehdidin tespit edilmesinin ardından; via reinforced firewalls: güçlendirilmiş güvenlik duvarları aracılığıyla / vasıtasıyla. Kuruluşlar, tespitin ardından (following) güvenlik duvarları vasıtasıyla (via) daha sıkı önlemler alırlar.",
            illustrationEmoji = "🛡️"
        ),
        Grade8TestQuestion(
            id = "th8_t7_q9",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "9. J.K. Rowling had to deal with ---- a dozen rejections from publishers ---- finding a willing one to take on her work.",
            optionA = "out of / after",
            optionB = "near / during",
            optionC = "over / until",
            optionD = "above / as",
            optionE = "among / since",
            correctOption = "C",
            explanation = "over a dozen: bir düzineden fazla; until finding: işini üstlenmeye istekli birini bulana kadar. J.K. Rowling, kitabını basmaya istekli bir yayıncı bulana kadar (until), bir düzineden fazla (over a dozen) ret cevabıyla mücadele etmek zorunda kaldı.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th8_t7_q10",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "10. At open-air concerts ---- the shoreline, attendees enjoy the sounds of waves and live music ---- the starlit sky.",
            optionA = "past / beyond",
            optionB = "beside / from",
            optionC = "along / below",
            optionD = "opposite / on",
            optionE = "above / out of",
            correctOption = "C",
            explanation = "along the shoreline: sahil şeridi boyunca; below the starlit sky: yıldızlı gökyüzünün altında. Sahil şeridi boyunca (along the shoreline) düzenlenen açık hava konserlerinde katılımcılar, yıldızlı göğün altında (below) dalga sesleri ve canlı müziğin tadını çıkarırlar.",
            illustrationEmoji = "🌊"
        )
    )

    val test8Questions: List<Grade8TestQuestion> = listOf(
        Grade8TestQuestion(
            id = "th8_t8_q11",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "11. ---- the usual options of recycling and reusing, consider donating unwanted items ---- local charities or organisations.",
            optionA = "Besides / onto",
            optionB = "Among / off",
            optionC = "Alongside / for",
            optionD = "Without / at",
            optionE = "Outside of / to",
            correctOption = "E",
            explanation = "Outside of: ...-nın dışında, haricinde; donate to: ...-e bağışlamak. Geri dönüşüm ve yeniden kullanım gibi alışıldık seçeneklerin dışında (outside of), istenmeyen eşyaları yerel hayır kurumlarına bağışlamayı (donating to) düşünün.",
            illustrationEmoji = "♻️"
        ),
        Grade8TestQuestion(
            id = "th8_t8_q12",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "12. ---- historical monuments, visitors can also discover authentic cafés and shops ---- the heart of cultural districts.",
            optionA = "Following / from",
            optionB = "Opposite / along",
            optionC = "Alongside / near",
            optionD = "Beneath / against",
            optionE = "Around / past",
            correctOption = "C",
            explanation = "Alongside: yanı sıra, beraberinde; near the heart of: kültürel merkezlerin kalbinin yakınında. Tarihi anıtların yanı sıra (alongside), ziyaretçiler kültürel merkezlerin kalbine yakın (near) otantik kafeleri ve dükkanları da keşfedebilirler.",
            illustrationEmoji = "☕"
        ),
        Grade8TestQuestion(
            id = "th8_t8_q13",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "13. For fun and affordable activities, many amusement parks offer 50% ---- the regular admission price ---- weekdays.",
            optionA = "off / on",
            optionB = "in / at",
            optionC = "up / of",
            optionD = "from / within",
            optionE = "as / during",
            correctOption = "A",
            explanation = "50% off: %50 indirim; on weekdays: hafta içi günlerde. Eğlenceli ve uygun fiyatlı aktiviteler için birçok lunapark, hafta içleri (on weekdays) normal giriş fiyatı üzerinden %50 indirim (50% off) sunmaktadır.",
            illustrationEmoji = "🎡"
        ),
        Grade8TestQuestion(
            id = "th8_t8_q14",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "14. Space exploration is more than just stargazing; it is ---- discovering new worlds and the potential for life ---- Earth.",
            optionA = "with / besides",
            optionB = "inside / before",
            optionC = "near to / after",
            optionD = "upon / behind",
            optionE = "about / beyond",
            correctOption = "E",
            explanation = "is about: ... ile ilgilidir / konusu ...-dır; beyond Earth: Dünya'nın ötesinde. Uzay keşfi sadece yıldızları izlemekten ibaret değildir; yeni dünyaları ve Dünya'nın ötesindeki (beyond Earth) yaşam potansiyelini keşfetmekle ilgilidir (is about).",
            illustrationEmoji = "🚀"
        ),
        Grade8TestQuestion(
            id = "th8_t8_q15",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "15. The company ---- the virtual reality gaming platform has received ---- $10 million in funding from various investors.",
            optionA = "with / underneath",
            optionB = "above / through",
            optionC = "behind / around",
            optionD = "upon / until",
            optionE = "for / beyond",
            correctOption = "C",
            explanation = "The company behind: platformun arkasındaki şirket; around $10 million: yaklaşık 10 milyon dolar. Sanal gerçeklik oyun platformunun arkasındaki şirket (the company behind), çeşitli yatırımcılardan yaklaşık (around) 10 milyon dolar fon aldı.",
            illustrationEmoji = "🥽"
        ),
        Grade8TestQuestion(
            id = "th8_t8_q16",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "16. With advanced dental imaging, dentists can identify issues ---- the tooth structure and detect decay ---- the enamel surface.",
            optionA = "within / beneath",
            optionB = "on / underneath",
            optionC = "across / beyond",
            optionD = "with / alongside",
            optionE = "about / towards",
            correctOption = "A",
            explanation = "within the tooth structure: diş yapısı içerisindeki; beneath the enamel surface: mine yüzeyinin altındaki. Gelişmiş diş görüntüleme ile diş hekimleri diş yapısı içindeki (within) sorunları tespit edebilir ve mine yüzeyinin altındaki (beneath) çürükleri belirleyebilir.",
            illustrationEmoji = "🦷"
        ),
        Grade8TestQuestion(
            id = "th8_t8_q17",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "17. ---- their parents and teachers, most teenagers look for role models who are ---- the same interests or hobbies as them.",
            optionA = "Between / at",
            optionB = "Besides / into",
            optionC = "As / near",
            optionD = "Opposite / on",
            optionE = "With / past",
            correctOption = "B",
            explanation = "Besides: ebeveynleri ve öğretmenlerinin yanı sıra; into the same interests: aynı ilgi alanlarına sahip / meraklı olan (be into: bir şeyle ilgilenmek/meraklı olmak). Çoğu genç ebeveynleri ve öğretmenlerinin yanı sıra (besides), kendileriyle aynı ilgi alanlarına sahip (into the same interests) rol modeller arar.",
            illustrationEmoji = "👥"
        ),
        Grade8TestQuestion(
            id = "th8_t8_q18",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "18. Education programmes remove barriers ---- different socio-economic groups, and ---- these programmes, equality is ensured.",
            optionA = "throughout / by",
            optionB = "among / through",
            optionC = "off / underneath",
            optionD = "against / next to",
            optionE = "before / since",
            correctOption = "B",
            explanation = "barriers among different groups: farklı sosyo-ekonomik gruplar arasındaki engeller; through these programmes: bu programlar vasıtasıyla / sayesinde. Eğitim programları farklı gruplar arasındaki (among) engelleri kaldırır ve bu programlar aracılığıyla (through) eşitlik sağlanır.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "th8_t8_q19",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "19. ---- the ancient Egyptians, the Mesopotamians were also proficient ---- mathematics and astronomy.",
            optionA = "After / to",
            optionB = "With / upon",
            optionC = "By / towards",
            optionD = "Next to / at",
            optionE = "Following / of",
            correctOption = "D",
            explanation = "Next to: ...-nın yanında / yanı sıra (kıyaslama/ekleme); proficient at: ...-de uzman, mahir, yetenekli. Eski Mısırlıların yanında (next to the ancient Egyptians), Mezopotamyalılar da matematik ve astronomide yetenekliydi (proficient at).",
            illustrationEmoji = "📐"
        ),
        Grade8TestQuestion(
            id = "th8_t8_q20",
            unitTitle = "Theme 8: Science & Technology",
            questionText = "20. ---- the adoption of effective policies on air quality, satellite imagery revealed clearer skies ---- major urban centres.",
            optionA = "Beyond / about",
            optionB = "Without / over",
            optionC = "Since / among",
            optionD = "During / onto",
            optionE = "After / above",
            correctOption = "E",
            explanation = "After the adoption: hava kalitesine yönelik etkili politikaların benimsenmesinden sonra; above major urban centres: büyük kentsel merkezlerin üzerinde. Etkili politikaların benimsenmesinden sonra (after), uydu görüntüleri büyük şehirlerin üzerinde (above) daha temiz gökyüzü ortaya koydu.",
            illustrationEmoji = "🌆"
        )
    )

    val tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = test1Questions
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = test2Questions
        ),
        Grade8Test(
            testNumber = 3,
            title = "Test 3",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = test3Questions
        ),
        Grade8Test(
            testNumber = 4,
            title = "Test 4",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = test4Questions
        ),
        Grade8Test(
            testNumber = 5,
            title = "Test 5",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = test5Questions
        ),
        Grade8Test(
            testNumber = 6,
            title = "Test 6",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = test6Questions
        ),
        Grade8Test(
            testNumber = 7,
            title = "Test 7",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = test7Questions
        ),
        Grade8Test(
            testNumber = 8,
            title = "Test 8",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = test8Questions
        ),
        Grade8Test(
            testNumber = 9,
            title = "Test 9",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = Theme8ExtraTestsPart1.test9Questions
        ),
        Grade8Test(
            testNumber = 10,
            title = "Test 10",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = Theme8ExtraTestsPart1.test10Questions
        ),
        Grade8Test(
            testNumber = 11,
            title = "Test 11",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = Theme8ExtraTestsPart1.test11Questions
        ),
        Grade8Test(
            testNumber = 12,
            title = "Test 12",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = Theme8ExtraTestsPart2.test12Questions
        ),
        Grade8Test(
            testNumber = 13,
            title = "Test 13",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = Theme8ExtraTestsPart2.test13Questions
        ),
        Grade8Test(
            testNumber = 14,
            title = "Test 14",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = Theme8ExtraTestsPart2.test14Questions
        ),
        Grade8Test(
            testNumber = 15,
            title = "Test 15",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = Theme8ExtraTestsPart3.test15Questions
        ),
        Grade8Test(
            testNumber = 16,
            title = "Test 16",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = Theme8ExtraTestsPart3.test16Questions
        ),
        Grade8Test(
            testNumber = 17,
            title = "Test 17",
            description = "Theme 8: Science & Technology (10 Soru)",
            questions = Theme8ExtraTestsPart3.test17Questions
        )
    )
}
