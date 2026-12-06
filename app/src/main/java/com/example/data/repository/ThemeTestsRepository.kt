package com.example.data.repository

import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * Repository containing comprehensive YDS / Academic tests for Level 10 & 12. Sınıf & YDS.
 * Theme 1: Recreation and Fun has 11 Tests (110 Questions total = 11 tests of 10 questions each).
 */
object ThemeTestsRepository {

    // Theme 1 - Test 1 (Questions 1 - 10)
    val theme1Test1Questions = listOf(
        Grade8TestQuestion(
            id = "th1_t1_q1",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "1. The biggest ---- in caving is finding your way through dark spaces, but the joy of discovery makes it a great adventure.",
            optionA = "dedication",
            optionB = "endurance",
            optionC = "challenge",
            optionD = "perfection",
            optionE = "rivalry",
            correctOption = "C",
            explanation = "challenge: meydan okuma, zorluk. Mağaracılıktaki en büyük zorluk/meydan okuma (challenge) karanlık alanlarda yolunu bulmaktır.",
            illustrationEmoji = "🧗"
        ),
        Grade8TestQuestion(
            id = "th1_t1_q2",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "2. The dancers' excellent choreography at the summer festival showed the ---- of coordination and teamwork.",
            optionA = "intention",
            optionB = "acquisition",
            optionC = "firmness",
            optionD = "significance",
            optionE = "prevalence",
            correctOption = "D",
            explanation = "significance: önem. Dansçıların mükemmel koreografisi koordinasyon ve takım çalışmasının önemini (significance) gösterdi.",
            illustrationEmoji = "💃"
        ),
        Grade8TestQuestion(
            id = "th1_t1_q3",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "3. The local art club organises a ---- among young artists to choose the most creative artworks.",
            optionA = "notice",
            optionB = "competition",
            optionC = "reinforcement",
            optionD = "facility",
            optionE = "difference",
            correctOption = "B",
            explanation = "competition: yarışma, rekabet. Yerel sanat kulübü en yaratıcı eserleri seçmek için genç sanatçılar arasında bir yarışma (competition) düzenler.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "th1_t1_q4",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "4. Light warm-up exercises before engaging in sports activities are essential for the ---- of injuries.",
            optionA = "prevention",
            optionB = "setback",
            optionC = "repetition",
            optionD = "requirement",
            optionE = "provision",
            correctOption = "A",
            explanation = "prevention: önleme. Spor faaliyetlerinden önce hafif ısınma egzersizleri sakatlıkların önlenmesi (prevention) için gereklidir.",
            illustrationEmoji = "🏃"
        ),
        Grade8TestQuestion(
            id = "th1_t1_q5",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "5. A good coach should be a ---- professional with great knowledge and experience in his or her field.",
            optionA = "trivial",
            optionB = "different",
            optionC = "brief",
            optionD = "repeated",
            optionE = "capable",
            correctOption = "E",
            explanation = "capable: yetenekli, kabiliyetli. İyi bir antrenör, alanında büyük bilgi ve deneyime sahip yetenekli (capable) bir profesyonel olmalıdır.",
            illustrationEmoji = "🏆"
        ),
        Grade8TestQuestion(
            id = "th1_t1_q6",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "6. Orlando has ---- leisure centres, so it offers a broad range of recreational activities for people of all ages.",
            optionA = "numerous",
            optionB = "substitutional",
            optionC = "arbitrary",
            optionD = "accomplishable",
            optionE = "occasional",
            correctOption = "A",
            explanation = "numerous: çok sayıda. Orlando çok sayıda (numerous) eğlence merkezine sahiptir.",
            illustrationEmoji = "🎡"
        ),
        Grade8TestQuestion(
            id = "th1_t1_q7",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "7. Building one's confidence through leisure activities is a ---- process, so it is important to start with small steps.",
            optionA = "concerned",
            optionB = "gradual",
            optionC = "prevalent",
            optionD = "preventable",
            optionE = "facilitative",
            correctOption = "B",
            explanation = "gradual: kademeli, aşamalı. Özgüven inşa etmek kademeli (gradual) bir süreçtir, bu yüzden küçük adımlarla başlamak önemlidir.",
            illustrationEmoji = "📈"
        ),
        Grade8TestQuestion(
            id = "th1_t1_q8",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "8. Trying a new hobby can make ---- changes in one's social life, as it allows meeting others with the same interests.",
            optionA = "inessential",
            optionB = "acquired",
            optionC = "insignificant",
            optionD = "noticeable",
            optionE = "unchallenging",
            correctOption = "D",
            explanation = "noticeable: fark edilebilir, belirgin. Yeni bir hobi denemek sosyal yaşamda fark edilebilir (noticeable) değişiklikler yaratabilir.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "th1_t1_q9",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "9. The rise of technology has made it ---- easy to copy and share digital media like audiobooks and films.",
            optionA = "incredibly",
            optionB = "occupationally",
            optionC = "diligently",
            optionD = "unconcernedly",
            optionE = "dedicatedly",
            correctOption = "A",
            explanation = "incredibly: inanılmaz derecede. Teknolojinin gelişmesi dijital medyayı kopyalayıp paylaşmayı inanılmaz derecede (incredibly) kolaylaştırdı.",
            illustrationEmoji = "📱"
        ),
        Grade8TestQuestion(
            id = "th1_t1_q10",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "10. Some hikers ---- target new and challenging routes in order to push their limits and improve their skills.",
            optionA = "significantly",
            optionB = "perfectly",
            optionC = "intentionally",
            optionD = "promisingly",
            optionE = "firmly",
            correctOption = "C",
            explanation = "intentionally: kasıtlı olarak, bilerek/niyet ederek. Bazı yürüyüşçüler sınırlarını zorlamak için kasıtlı olarak/bilerek (intentionally) yeni ve zorlu rotaları hedefler.",
            illustrationEmoji = "🥾"
        )
    )

    // Theme 1 - Test 2 (Questions 11 - 20)
    val theme1Test2Questions = listOf(
        Grade8TestQuestion(
            id = "th1_t2_q11",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "11. Hobbies can ---- influence one's mental well-being, as they provide an escape from everyday stress and responsibilities.",
            optionA = "beneficially",
            optionB = "competitively",
            optionC = "unendurably",
            optionD = "unnoticeably",
            optionE = "incapably",
            correctOption = "A",
            explanation = "beneficially: faydalı bir şekilde. Hobiler, günlük stresten kaçış sağladıkları için zihinsel refahı faydalı bir şekilde (beneficially) etkileyebilir.",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "th1_t2_q12",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "12. Since acrobats' bodies are highly balanced, they can walk ---- on ropes and perform risky moves and tricks.",
            optionA = "ultimately",
            optionB = "affordably",
            optionC = "intensely",
            optionD = "essentially",
            optionE = "confidently",
            correctOption = "E",
            explanation = "confidently: güvenle, kendinden emin bir şekilde. Akrobatlar dengeli oldukları için ipler üzerinde güvenle (confidently) yürüyebilirler.",
            illustrationEmoji = "🎪"
        ),
        Grade8TestQuestion(
            id = "th1_t2_q13",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "13. Printable scorecards and game guides are available to ---- participation in the virtual board game night.",
            optionA = "trivialise",
            optionB = "afford",
            optionC = "substitute",
            optionD = "facilitate",
            optionE = "promise",
            correctOption = "D",
            explanation = "facilitate: kolaylaştırmak. Yazdırılabilir skor kartları ve oyun kılavuzları katılımı kolaylaştırmak (facilitate) için mevcuttur.",
            illustrationEmoji = "🎲"
        ),
        Grade8TestQuestion(
            id = "th1_t2_q14",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "14. ---- the skills for a career in graphic design takes years of dedicated effort and hard work.",
            optionA = "Enduring",
            optionB = "Acquiring",
            optionC = "Encountering",
            optionD = "Concerning",
            optionE = "Challenging",
            correctOption = "B",
            explanation = "Acquiring: edinmek, kazanmak. Grafik tasarım kariyeri için gerekli becerileri edinmek (Acquiring) yıllar süren çaba gerektirir.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "th1_t2_q15",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "15. The event organisers tirelessly worked to ---- all the necessary preparations for the important celebration.",
            optionA = "benefit",
            optionB = "reinforce",
            optionC = "accomplish",
            optionD = "require",
            optionE = "rival",
            correctOption = "C",
            explanation = "accomplish: başarmak, tamamlamak. Etkinlik organizatörleri kutlama için gerekli tüm hazırlıkları tamamlamak/başarmak (accomplish) için yorulmadan çalıştı.",
            illustrationEmoji = "🎉"
        ),
        Grade8TestQuestion(
            id = "th1_t2_q16",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "16. Some people have the opinion that printed books ---- a better reading experience than e-books.",
            optionA = "signify",
            optionB = "repeat",
            optionC = "notice",
            optionD = "occupy",
            optionE = "provide",
            correctOption = "E",
            explanation = "provide: sağlamak. Bazı insanlar basılı kitapların e-kitaplara göre daha iyi bir okuma deneyimi sağladığını (provide) düşünür.",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "th1_t2_q17",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "17. Public education facilities offer various courses and workshops for locals to ---- new activities in their spare time.",
            optionA = "call off",
            optionB = "fill out",
            optionC = "rest on",
            optionD = "take up",
            optionE = "set back",
            correctOption = "D",
            explanation = "take up: yeni bir şeye başlamak (hobi/aktivite). Halk eğitim merkezleri yerel halkın boş zamanlarında yeni aktivitelere başlaması (take up) için kurslar sunar.",
            illustrationEmoji = "🎒"
        ),
        Grade8TestQuestion(
            id = "th1_t2_q18",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "18. Outdoor yoga sessions ---- more often in local parks, as they offer participants a refreshing way to exercise and relax.",
            optionA = "look for",
            optionB = "spring up",
            optionC = "keep off",
            optionD = "sell out",
            optionE = "cut off",
            correctOption = "B",
            explanation = "spring up: hızla türemek, ortaya çıkmak / yayılmak. Açık hava yoga seansları yerel parklarda daha sık ortaya çıkmaktadır / yayılmaktadır (spring up).",
            illustrationEmoji = "🧘‍♀️"
        ),
        Grade8TestQuestion(
            id = "th1_t2_q19",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "19. The popularity and success of the podcast series ---- the host's interesting storytelling and informative content.",
            optionA = "take up",
            optionB = "call off",
            optionC = "fill out",
            optionD = "rest on",
            optionE = "cut off",
            correctOption = "D",
            explanation = "rest on: dayanmak (-e bağlı olmak). Podcast serisinin başarısı sunucunun ilginç hikaye anlatımına dayanır (rest on).",
            illustrationEmoji = "🎙️"
        ),
        Grade8TestQuestion(
            id = "th1_t2_q20",
            unitTitle = "Theme 1: Recreation & Fun",
            questionText = "20. Problems, such as with costumes or lights, may ---- the start of plays by several minutes or even hours.",
            optionA = "spring up",
            optionB = "keep off",
            optionC = "sell out",
            optionD = "look for",
            optionE = "set back",
            correctOption = "E",
            explanation = "set back: geciktirmek, geriye götürmek. Kostüm veya ışık sorunları oyunların başlamasını geciktirebilir (set back).",
            illustrationEmoji = "🎭"
        )
    )

    // =========================================================================
    // THEME 2: NATURE AND ENVIRONMENT (2 Tests x 10 Questions = 20 Questions)
    // =========================================================================

    // Theme 2 - Test 1 (Questions 1 - 10)
    val theme2Test1Questions = listOf(
        Grade8TestQuestion(
            id = "th2_t1_q1",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "1. Recycling increases environmental ---- and encourages people to dispose of their waste responsibly.",
            optionA = "consumption",
            optionB = "extinction",
            optionC = "drought",
            optionD = "awareness",
            optionE = "emission",
            correctOption = "D",
            explanation = "awareness: farkındalık. Geri dönüşüm çevre farkındalığını (awareness) artırır ve insanları atıklarını sorumlu bir şekilde atmaya teşvik eder.",
            illustrationEmoji = "♻️"
        ),
        Grade8TestQuestion(
            id = "th2_t1_q2",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "2. Gardens need ---- systems to provide the necessary water for the trees to produce delicious fruits.",
            optionA = "irrigation",
            optionB = "accident",
            optionC = "close",
            optionD = "harvest",
            optionE = "strike",
            correctOption = "A",
            explanation = "irrigation: sulama. Bahçeler, ağaçların lezzetli meyveler üretmesi için gereken suyu sağlamak amacıyla sulama (irrigation) sistemlerine ihtiyaç duyar.",
            illustrationEmoji = "🚿"
        ),
        Grade8TestQuestion(
            id = "th2_t1_q3",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "3. Cutting down trees without replanting causes deforestation and contributes to the ---- of the ecosystem.",
            optionA = "evaporation",
            optionB = "destruction",
            optionC = "visibility",
            optionD = "precipitation",
            optionE = "increase",
            correctOption = "B",
            explanation = "destruction: yıkım, tahribat. Ağaçları yeniden dikmeden kesmek ormansızlaşmaya yol açar ve ekosistemin yıkımına/tahribatına (destruction) katkıda bulunur.",
            illustrationEmoji = "🪓"
        ),
        Grade8TestQuestion(
            id = "th2_t1_q4",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "4. As droughts create water ----, it is important to use water wisely and stop wasteful practices.",
            optionA = "spread",
            optionB = "release",
            optionC = "collision",
            optionD = "extraction",
            optionE = "shortage",
            correctOption = "E",
            explanation = "shortage: kıtlık, eksiklik. Kuraklık su kıtlığı (shortage) yarattığı için suyu akıllıca kullanmak ve israfı durdurmak önemlidir.",
            illustrationEmoji = "💧"
        ),
        Grade8TestQuestion(
            id = "th2_t1_q5",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "5. Overuse of herbicides in agriculture can make some rare plants ---- and put the whole ecosystem at risk.",
            optionA = "extinct",
            optionB = "dense",
            optionC = "visible",
            optionD = "close",
            optionE = "unaware",
            correctOption = "A",
            explanation = "extinct: nesli tükenmiş. Tarımda aşırı herbisit kullanımı bazı nadir bitkilerin neslini tüketebilir (extinct) ve tüm ekosistemi riske atabilir.",
            illustrationEmoji = "🥀"
        ),
        Grade8TestQuestion(
            id = "th2_t1_q6",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "6. Some natural disasters, such as tsunamis and volcanic eruptions, are ---- and almost impossible to predict.",
            optionA = "destructible",
            optionB = "unnurtured",
            optionC = "accountable",
            optionD = "inevitable",
            optionE = "contaminated",
            correctOption = "D",
            explanation = "inevitable: kaçınılmaz. Tsunami ve volkanik patlamalar gibi bazı doğal afetler kaçınılmazdır (inevitable) ve tahmin edilmesi neredeyse imkansızdır.",
            illustrationEmoji = "🌋"
        ),
        Grade8TestQuestion(
            id = "th2_t1_q7",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "7. Overpopulation increases the consumption of natural resources, so it has ---- effects on the environment.",
            optionA = "invulnerable",
            optionB = "unconscious",
            optionC = "harvestable",
            optionD = "consumable",
            optionE = "disastrous",
            correctOption = "E",
            explanation = "disastrous: felaket getiren, yıkıcı. Aşırı nüfus doğal kaynakların tüketimini artırır, bu nedenle çevre üzerinde felaket getiren/yıkıcı (disastrous) etkilere sahiptir.",
            illustrationEmoji = "🌪️"
        ),
        Grade8TestQuestion(
            id = "th2_t1_q8",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "8. The ---- reduction of freshwater resources is a great challenge for the survival of humankind.",
            optionA = "emissive",
            optionB = "dramatic",
            optionC = "nurturing",
            optionD = "fortunate",
            optionE = "predictable",
            correctOption = "B",
            explanation = "dramatic: çarpıcı, önemli ölçüde. Tatlı su kaynaklarındaki çarpıcı/büyük (dramatic) azalma, insanlığın hayatta kalması için büyük bir zorluktur.",
            illustrationEmoji = "📉"
        ),
        Grade8TestQuestion(
            id = "th2_t1_q9",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "9. Irrigating crops ---- causes the wastage of natural resources and the loss of soil nutrients.",
            optionA = "invisibly",
            optionB = "vulnerably",
            optionC = "merely",
            optionD = "inefficiently",
            optionE = "unpredictably",
            correctOption = "D",
            explanation = "inefficiently: verimsiz bir şekilde. Ekinleri verimsiz bir şekilde (inefficiently) sulamak, doğal kaynakların israfına ve toprak besinlerinin kaybına yol açar.",
            illustrationEmoji = "🌾"
        ),
        Grade8TestQuestion(
            id = "th2_t1_q10",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "10. Trees contribute ---- to the quality of the air we breathe, as they produce oxygen and filter out pollutants.",
            optionA = "approximately",
            optionB = "massively",
            optionC = "unaccountably",
            optionD = "extractively",
            optionE = "indestructibly",
            correctOption = "B",
            explanation = "massively: büyük ölçüde, muazzam derecede. Ağaçlar oksijen ürettikleri ve kirleticileri filtreledikleri için soluduğumuz havanın kalitesine büyük ölçüde (massively) katkıda bulunur.",
            illustrationEmoji = "🌳"
        )
    )

    // Theme 2 - Test 2 (Questions 11 - 20)
    val theme2Test2Questions = listOf(
        Grade8TestQuestion(
            id = "th2_t2_q11",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "11. We can reduce waste via good recycling methods and by ---- choosing products with less packaging.",
            optionA = "destructively",
            optionB = "accidentally",
            optionC = "consciously",
            optionD = "unfortunately",
            optionE = "closely",
            correctOption = "C",
            explanation = "consciously: bilinçli olarak. Daha az ambalajlı ürünleri bilinçli olarak (consciously) seçerek ve iyi geri dönüşüm yöntemleriyle atıkları azaltabiliriz.",
            illustrationEmoji = "🛍️"
        ),
        Grade8TestQuestion(
            id = "th2_t2_q12",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "12. The drought ended ---- when a sudden, heavy rainfall restored the water levels and helped the plants grow again.",
            optionA = "crucially",
            optionB = "decreasingly",
            optionC = "abruptly",
            optionD = "consumingly",
            optionE = "abundantly",
            correctOption = "C",
            explanation = "abruptly: aniden. Ani ve şiddetli bir yağış su seviyelerini geri getirdiğinde kuraklık aniden (abruptly) sona erdi.",
            illustrationEmoji = "🌧️"
        ),
        Grade8TestQuestion(
            id = "th2_t2_q13",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "13. Farmers usually ---- grapes early in the morning and keep them cool not to lose their natural flavours.",
            optionA = "predict",
            optionB = "harvest",
            optionC = "consume",
            optionD = "contaminate",
            optionE = "spread",
            correctOption = "B",
            explanation = "harvest: hasat etmek, toplamak. Çiftçiler doğal lezzetlerini kaybetmemek için üzümleri genellikle sabah erken saatlerde hasat ederler (harvest).",
            illustrationEmoji = "🍇"
        ),
        Grade8TestQuestion(
            id = "th2_t2_q14",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "14. Using pesticides without following the right safety steps can ---- the well-being of pollinators like bees and butterflies.",
            optionA = "disperse",
            optionB = "irrigate",
            optionC = "jeopardise",
            optionD = "extract",
            optionE = "release",
            correctOption = "C",
            explanation = "jeopardise: tehlikeye atmak. Doğru güvenlik adımlarını takip etmeden böcek ilacı kullanmak arılar gibi tozlayıcıların sağlığını tehlikeye atabilir (jeopardise).",
            illustrationEmoji = "🐝"
        ),
        Grade8TestQuestion(
            id = "th2_t2_q15",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "15. Because of the extreme heat and dry climate, the water in desert pools ---- very quickly.",
            optionA = "increases",
            optionB = "strikes",
            optionC = "collides",
            optionD = "irrigates",
            optionE = "evaporates",
            correctOption = "E",
            explanation = "evaporates: buharlaşmak. Aşırı sıcak ve kurak iklim nedeniyle çöl havuzlarındaki su çok hızlı buharlaşır (evaporates).",
            illustrationEmoji = "🏜️"
        ),
        Grade8TestQuestion(
            id = "th2_t2_q16",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "16. Urban green spaces ---- biodiversity in cities by providing habitats for birds, insects, and other wildlife.",
            optionA = "nurture",
            optionB = "destroy",
            optionC = "affect",
            optionD = "strike",
            optionE = "emit",
            correctOption = "A",
            explanation = "nurture: beslemek, geliştirmek, büyütmek. Kentsel yeşil alanlar, kuşlar ve diğer yaban hayatı için yaşam alanları sağlayarak şehirlerdeki biyoçeşitliliği besler/geliştirir (nurture).",
            illustrationEmoji = "🦜"
        ),
        Grade8TestQuestion(
            id = "th2_t2_q17",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "17. The destruction of our environment often ---- human actions, so we must take responsibility to protect it.",
            optionA = "accounts for",
            optionB = "amounts to",
            optionC = "scales down",
            optionD = "stems from",
            optionE = "puts out",
            correctOption = "D",
            explanation = "stems from: -den kaynaklanmak, ileri gelmek. Çevremizin tahrip olması sıklıkla insan eylemlerinden kaynaklanır (stems from).",
            illustrationEmoji = "🌍"
        ),
        Grade8TestQuestion(
            id = "th2_t2_q18",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "18. According to experts, the yearly damage to the world economy by poor recycling practices ---- $500 billion.",
            optionA = "looks into",
            optionB = "runs out",
            optionC = "puts forward",
            optionD = "takes away",
            optionE = "amounts to",
            correctOption = "E",
            explanation = "amounts to: -e ulaşmak, tutmak (miktar). Kötü geri dönüşüm uygulamalarının dünya ekonomisine verdiği yıllık zarar 500 milyar dolara ulaşmaktadır (amounts to).",
            illustrationEmoji = "💵"
        ),
        Grade8TestQuestion(
            id = "th2_t2_q19",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "19. Ecologists often ---- realistic solutions to cope with climate change and improve sustainability.",
            optionA = "take away",
            optionB = "put forward",
            optionC = "run out",
            optionD = "account for",
            optionE = "lead to",
            correctOption = "B",
            explanation = "put forward: öne sürmek, teklif etmek. Ekolojistler iklim değişikliğiyle başa çıkmak ve sürdürülebilirliği artırmak için sıklıkla gerçekçi çözümler öne sürerler (put forward).",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "th2_t2_q20",
            unitTitle = "Theme 2: Nature & Environment",
            questionText = "20. Due to lava and ashfall, volcanic eruptions can ---- tragic events and risk the lives of people.",
            optionA = "lead to",
            optionB = "look into",
            optionC = "scale down",
            optionD = "put out",
            optionE = "stem from",
            correctOption = "A",
            explanation = "lead to: yol açmak, neden olmak. Lav ve kül yağışı nedeniyle volkanik patlamalar trajik olaylara yol açabilir (lead to).",
            illustrationEmoji = "🌋"
        )
    )

    fun getTestsForTheme(themeNumber: Int): List<Grade8Test> {
        return when (themeNumber) {
            1 -> listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1",
                    description = "Theme 1: Recreation & Fun (10 Soru)",
                    questions = theme1Test1Questions
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2",
                    description = "Theme 1: Recreation & Fun (10 Soru)",
                    questions = theme1Test2Questions
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3",
                    description = "Theme 1: Recreation & Fun (10 Soru)",
                    questions = Theme1ExtraTestsPart1.test3Questions
                ),
                Grade8Test(
                    testNumber = 4,
                    title = "Test 4",
                    description = "Theme 1: Recreation & Fun (10 Soru)",
                    questions = Theme1ExtraTestsPart1.test4Questions
                ),
                Grade8Test(
                    testNumber = 5,
                    title = "Test 5",
                    description = "Theme 1: Recreation & Fun (10 Soru)",
                    questions = Theme1ExtraTestsPart1.test5Questions
                ),
                Grade8Test(
                    testNumber = 6,
                    title = "Test 6",
                    description = "Theme 1: Recreation & Fun (10 Soru)",
                    questions = Theme1ExtraTestsPart1.test6Questions
                ),
                Grade8Test(
                    testNumber = 7,
                    title = "Test 7",
                    description = "Theme 1: Recreation & Fun (10 Soru)",
                    questions = Theme1ExtraTestsPart1.test7Questions
                ),
                Grade8Test(
                    testNumber = 8,
                    title = "Test 8",
                    description = "Theme 1: Recreation & Fun (10 Soru)",
                    questions = Theme1ExtraTestsPart2.test8Questions
                ),
                Grade8Test(
                    testNumber = 9,
                    title = "Test 9",
                    description = "Theme 1: Recreation & Fun (10 Soru)",
                    questions = Theme1ExtraTestsPart2.test9Questions
                ),
                Grade8Test(
                    testNumber = 10,
                    title = "Test 10",
                    description = "Theme 1: Recreation & Fun (10 Soru)",
                    questions = Theme1ExtraTestsPart2.test10Questions
                ),
                Grade8Test(
                    testNumber = 11,
                    title = "Test 11",
                    description = "Theme 1: Recreation & Fun (10 Soru)",
                    questions = Theme1ExtraTestsPart2.test11Questions
                )
            )
            2 -> listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1",
                    description = "Theme 2: Nature & Environment (10 Soru)",
                    questions = theme2Test1Questions
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2",
                    description = "Theme 2: Nature & Environment (10 Soru)",
                    questions = theme2Test2Questions
                ),
                Grade8Test(
                    testNumber = 3,
                    title = "Test 3",
                    description = "Theme 2: Nature & Environment (10 Soru)",
                    questions = Theme2ExtraTestsPart1.test3Questions
                ),
                Grade8Test(
                    testNumber = 4,
                    title = "Test 4",
                    description = "Theme 2: Nature & Environment (10 Soru)",
                    questions = Theme2ExtraTestsPart1.test4Questions
                ),
                Grade8Test(
                    testNumber = 5,
                    title = "Test 5",
                    description = "Theme 2: Nature & Environment (10 Soru)",
                    questions = Theme2ExtraTestsPart1.test5Questions
                ),
                Grade8Test(
                    testNumber = 6,
                    title = "Test 6",
                    description = "Theme 2: Nature & Environment (10 Soru)",
                    questions = Theme2ExtraTestsPart2.test6Questions
                ),
                Grade8Test(
                    testNumber = 7,
                    title = "Test 7",
                    description = "Theme 2: Nature & Environment (10 Soru)",
                    questions = Theme2ExtraTestsPart2.test7Questions
                ),
                Grade8Test(
                    testNumber = 8,
                    title = "Test 8",
                    description = "Theme 2: Nature & Environment (10 Soru)",
                    questions = Theme2ExtraTestsPart2.test8Questions
                ),
                Grade8Test(
                    testNumber = 9,
                    title = "Test 9",
                    description = "Theme 2: Nature & Environment (10 Soru)",
                    questions = Theme2ExtraTestsPart2.test9Questions
                ),
                Grade8Test(
                    testNumber = 10,
                    title = "Test 10",
                    description = "Theme 2: Nature & Environment (10 Soru)",
                    questions = Theme2ExtraTestsPart2.test10Questions
                ),
                Grade8Test(
                    testNumber = 11,
                    title = "Test 11",
                    description = "Theme 2: Nature & Environment (10 Soru)",
                    questions = Theme2ExtraTestsPart2.test11Questions
                )
            )
            3 -> Theme3TestsData.tests
            4 -> Theme4And5TestsData.theme4Tests
            5 -> Theme4And5TestsData.theme5Tests
            6 -> Theme6TestsData.tests
            7 -> Theme7TestsData.tests
            8 -> Theme8TestsData.tests
            else -> listOf(
                Grade8Test(
                    testNumber = 1,
                    title = "Test 1",
                    description = "Theme $themeNumber (10 Soru)",
                    questions = theme1Test1Questions
                ),
                Grade8Test(
                    testNumber = 2,
                    title = "Test 2",
                    description = "Theme $themeNumber (10 Soru)",
                    questions = theme1Test2Questions
                )
            )
        }
    }
}
