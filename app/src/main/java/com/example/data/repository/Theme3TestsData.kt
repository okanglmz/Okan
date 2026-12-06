package com.example.data.repository

import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * Test questions for Theme 3 (Wellness and Healing / Sağlık ve İyileşme).
 * Contains 6 Tests (60 questions total = 6 tests of 10 questions each).
 *
 * Tests 1 & 2: Vocabulary Test 3 (1-10 and 11-20)
 * Tests 3 & 4: Consolidation Test 1 (1-10 and 11-20)
 * Tests 5 & 6: Consolidation Test 2 (1-10 and 11-20)
 */
object Theme3TestsData {

    // ==========================================
    // Test 1: Vocabulary Test 3 - Part 1 (Q1-10)
    // ==========================================
    val test1Questions = listOf(
        Grade8TestQuestion(
            id = "th3_t1_q1",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "1. Some bacteria can develop ---- to antibiotics, and this makes them harder to control and cure.",
            optionA = "resistance",
            optionB = "caution",
            optionC = "effectiveness",
            optionD = "detection",
            optionE = "disorder",
            correctOption = "A",
            explanation = "resistance: direnç. Bazı bakteriler antibiyotiklere karşı direnç (resistance) geliştirebilir ve bu durum onların kontrol edilmesini ve tedavi edilmesini zorlaştırır.",
            illustrationEmoji = "🧫"
        ),
        Grade8TestQuestion(
            id = "th3_t1_q2",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "2. Every person should regularly wear sunscreen as a ---- against the harmful effects of UV radiation.",
            optionA = "threat",
            optionB = "limitation",
            optionC = "precaution",
            optionD = "scent",
            optionE = "precedent",
            correctOption = "C",
            explanation = "precaution: önlem, tedbir. Herkes UV radyasyonunun zararlı etkilerine karşı bir önlem (precaution) olarak düzenli güneş kremi kullanmalıdır.",
            illustrationEmoji = "🧴"
        ),
        Grade8TestQuestion(
            id = "th3_t1_q3",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "3. Unhealthy eating habits might contribute to digestive ---- and have an impact on overall health.",
            optionA = "medications",
            optionB = "substances",
            optionC = "reversals",
            optionD = "conditions",
            optionE = "similarities",
            correctOption = "D",
            explanation = "conditions: rahatsızlıklar, durumlar. Sağlıksız beslenme alışkanlıkları sindirim rahatsızlıklarına (conditions) yol açabilir ve genel sağlığı etkileyebilir.",
            illustrationEmoji = "🥗"
        ),
        Grade8TestQuestion(
            id = "th3_t1_q4",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "4. Effective ---- requires a correct diagnosis, the right medicine or therapy, and regular monitoring and follow-up.",
            optionA = "supplement",
            optionB = "nutrition",
            optionC = "intake",
            optionD = "respiration",
            optionE = "treatment",
            correctOption = "E",
            explanation = "treatment: tedavi. Etkili tedavi (treatment) doğru teşhis, doğru ilaç veya terapi ve düzenli takip gerektirir.",
            illustrationEmoji = "🩺"
        ),
        Grade8TestQuestion(
            id = "th3_t1_q5",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "5. The ---- information at the end of the medical textbook provides extra details on childhood allergies.",
            optionA = "conditional",
            optionB = "passing",
            optionC = "preceding",
            optionD = "prominent",
            optionE = "supplementary",
            correctOption = "E",
            explanation = "supplementary: ek, tamamlayıcı. Tıp kitabının sonundaki ek/tamamlayıcı (supplementary) bilgiler çocukluk çağı alerjileri hakkında ilave detaylar sunar.",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "th3_t1_q6",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "6. ---- levels of vitamin D can weaken bones and make us more vulnerable to infections and illnesses.",
            optionA = "Detectable",
            optionB = "Accompanying",
            optionC = "Precautionary",
            optionD = "Inadequate",
            optionE = "Substantial",
            correctOption = "D",
            explanation = "Inadequate: yetersiz. Yetersiz (Inadequate) D vitamini seviyeleri kemikleri zayıflatabilir ve bizi enfeksiyonlara karşı savunmasız hale getirebilir.",
            illustrationEmoji = "☀️"
        ),
        Grade8TestQuestion(
            id = "th3_t1_q7",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "7. People with ---- diseases, like chronic bronchitis, may benefit from rehabilitation programmes to increase lung function.",
            optionA = "ineffective",
            optionB = "respiratory",
            optionC = "scented",
            optionD = "resistible",
            optionE = "breakable",
            correctOption = "B",
            explanation = "respiratory: solunumsal, solunum ile ilgili. Kronik bronşit gibi solunum (respiratory) hastalıkları olanlar akciğer fonksiyonlarını artırmak için rehabilitasyondan yararlanabilir.",
            illustrationEmoji = "🫁"
        ),
        Grade8TestQuestion(
            id = "th3_t1_q8",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "8. Before you take a new medicine, you need to be ---- about its active ingredients to avoid a possible allergic reaction.",
            optionA = "cautious",
            optionB = "treatable",
            optionC = "futile",
            optionD = "limiting",
            optionE = "reversible",
            correctOption = "A",
            explanation = "cautious: dikkatli, tedbirli. Olası bir alerjik reaksiyonu önlemek için yeni bir ilaç almadan önce etken maddeleri konusunda dikkatli (cautious) olmalısınız.",
            illustrationEmoji = "💊"
        ),
        Grade8TestQuestion(
            id = "th3_t1_q9",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "9. Only ---- qualified professionals can prescribe suitable medicines for complex health conditions.",
            optionA = "frequently",
            optionB = "instantly",
            optionC = "medically",
            optionD = "slightly",
            optionE = "diversely",
            correctOption = "C",
            explanation = "medically: tıbbi olarak. Karmaşık sağlık durumları için uygun ilaçları yalnızca tıbbi olarak (medically) yetkin profesyoneller reçete edebilir.",
            illustrationEmoji = "👨‍⚕️"
        ),
        Grade8TestQuestion(
            id = "th3_t1_q10",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "10. You should not consume sugary snacks ----, as their regular intake can lead to dental problems.",
            optionA = "constantly",
            optionB = "similarly",
            optionC = "disorderly",
            optionD = "threateningly",
            optionE = "effectively",
            correctOption = "A",
            explanation = "constantly: sürekli olarak. Şekerli atıştırmalıkları sürekli olarak (constantly) tüketmemelisiniz çünkü düzenli alımları diş problemlerine yol açabilir.",
            illustrationEmoji = "🍬"
        )
    )

    // ==========================================
    // Test 2: Vocabulary Test 3 - Part 2 (Q11-20)
    // ==========================================
    val test2Questions = listOf(
        Grade8TestQuestion(
            id = "th3_t2_q11",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "11. Using hand sanitisers ---- to kill germs may negatively impact the skin’s natural barrier.",
            optionA = "avoidably",
            optionB = "excessively",
            optionC = "adversely",
            optionD = "resultantly",
            optionE = "indirectly",
            correctOption = "B",
            explanation = "excessively: aşırı derecede. Mikropları öldürmek için el dezenfektanlarını aşırı derecede (excessively) kullanmak cildin doğal bariyerini olumsuz etkileyebilir.",
            illustrationEmoji = "🧼"
        ),
        Grade8TestQuestion(
            id = "th3_t2_q12",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "12. Skipping meals affects metabolism ----, as it causes energy imbalances and lowers the body’s ability to function at its best.",
            optionA = "detrimentally",
            optionB = "unexpectedly",
            optionC = "properly",
            optionD = "nutritiously",
            optionE = "robustly",
            correctOption = "A",
            explanation = "detrimentally: zararlı bir şekilde. Öğün atlamak enerji dengesizliğine yol açarak metabolizmayı zararlı bir şekilde (detrimentally) etkiler.",
            illustrationEmoji = "🍽️"
        ),
        Grade8TestQuestion(
            id = "th3_t2_q13",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "13. People often ---- their workouts with strength training and meditation activities to boost their overall well-being.",
            optionA = "alleviate",
            optionB = "limit",
            optionC = "overcome",
            optionD = "diversify",
            optionE = "treat",
            correctOption = "D",
            explanation = "diversify: çeşitlendirmek. İnsanlar genel sağlıklarını güçlendirmek için antrenmanlarını kuvvet antrenmanı ve meditasyonla çeşitlendirirler (diversify).",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "th3_t2_q14",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "14. A detailed analysis of nutritional needs should ---- dietary recommendations to discover the body’s potential needs.",
            optionA = "threaten",
            optionB = "boost",
            optionC = "supplement",
            optionD = "medicate",
            optionE = "precede",
            correctOption = "E",
            explanation = "precede: -den önce gelmek. Vücudun potansiyel ihtiyaçlarını keşfetmek için beslenme ihtiyaçlarının ayrıntılı analizi diyet önerilerinden önce gelmelidir (precede).",
            illustrationEmoji = "📋"
        ),
        Grade8TestQuestion(
            id = "th3_t2_q15",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "15. It is crucial to ---- excessive consumption of fizzy drinks and focus on enough calcium intake for bone health.",
            optionA = "frequent",
            optionB = "avoid",
            optionC = "expect",
            optionD = "accompany",
            optionE = "reverse",
            correctOption = "B",
            explanation = "avoid: kaçınmak, uzak durmak. Kemik sağlığı için gazlı içeceklerin aşırı tüketiminden kaçınmak (avoid) ve yeterli kalsiyum alımına odaklanmak çok önemlidir.",
            illustrationEmoji = "🥤"
        ),
        Grade8TestQuestion(
            id = "th3_t2_q16",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "16. Establishing a routine for regular health check-ups helps ---- and cure health problems early before they get worse.",
            optionA = "supplement",
            optionB = "effectuate",
            optionC = "accompany",
            optionD = "detect",
            optionE = "caution",
            correctOption = "D",
            explanation = "detect: tespit etmek, belirlemek. Düzenli sağlık kontrolleri, sağlık sorunlarını kötüleşmeden önce erken tespit etmeye (detect) ve tedavi etmeye yardımcı olur.",
            illustrationEmoji = "🔬"
        ),
        Grade8TestQuestion(
            id = "th3_t2_q17",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "17. Taking prescribed medication and following medical advice are key steps to ---- illnesses effectively.",
            optionA = "break down",
            optionB = "bring down",
            optionC = "get over",
            optionD = "give up",
            optionE = "keep up",
            correctOption = "C",
            explanation = "get over: atlatmak, iyileşmek. Reçeteli ilaçları almak ve tıbbi tavsiyelere uymak hastalıkları etkili bir şekilde atlatmanın (get over) temel adımlarıdır.",
            illustrationEmoji = "💪"
        ),
        Grade8TestQuestion(
            id = "th3_t2_q18",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "18. Taking preventive measures, such as wearing sunscreen, before going out can ---- skin problems.",
            optionA = "pass on",
            optionB = "pull through",
            optionC = "result in",
            optionD = "stave off",
            optionE = "work out",
            correctOption = "D",
            explanation = "stave off: defetmek, önlemek, uzak tutmak. Dışarı çıkmadan önce güneş kremi sürmek cilt sorunlarını önleyebilir / defedebilir (stave off).",
            illustrationEmoji = "🛡️"
        ),
        Grade8TestQuestion(
            id = "th3_t2_q19",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "19. Dietary changes, such as reducing salt intake, can ---- blood pressure levels and the risk of hypertension.",
            optionA = "keep up",
            optionB = "break down",
            optionC = "give up",
            optionD = "result in",
            optionE = "bring down",
            correctOption = "E",
            explanation = "bring down: düşürmek, indirmek. Tuz alımını azaltmak gibi diyet değişiklikleri kan basıncı seviyelerini düşürebilir (bring down).",
            illustrationEmoji = "📉"
        ),
        Grade8TestQuestion(
            id = "th3_t2_q20",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "20. The campaign emphasises the importance of vaccination to reduce the chances of ---- preventable diseases.",
            optionA = "pull through",
            optionB = "working out",
            optionC = "passing on",
            optionD = "getting over",
            optionE = "staving off",
            correctOption = "C",
            explanation = "passing on: bulaştırmak, aktarmak. Kampanya, önlenebilir hastalıkların başkalarına bulaştırılması / geçirilmesi (passing on) ihtimalini azaltmak için aşılamanın önemini vurguluyor.",
            illustrationEmoji = "💉"
        )
    )

    // ==========================================
    // Test 3: Consolidation Test 1 - Part 1 (Q1-10)
    // ==========================================
    val test3Questions = listOf(
        Grade8TestQuestion(
            id = "th3_t3_q1",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "1. Adequate sleep is an important ---- for mental wellness, brain function, and emotional balance.",
            optionA = "irrigation",
            optionB = "requirement",
            optionC = "occupation",
            optionD = "respiration",
            optionE = "shortage",
            correctOption = "B",
            explanation = "requirement: gereklilik. Yeterli uyku, zihinsel sağlık, beyin fonksiyonu ve duygusal denge için önemli bir gerekliliktir (requirement).",
            illustrationEmoji = "🛌"
        ),
        Grade8TestQuestion(
            id = "th3_t3_q2",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "2. Some local communities organise ---- awareness picnics to unite families for cooperation and water-saving education.",
            optionA = "promise",
            optionB = "prosperity",
            optionC = "scent",
            optionD = "drought",
            optionE = "treatment",
            correctOption = "D",
            explanation = "drought: kuraklık. Bazı yerel topluluklar su tasarrufu eğitimi ve aileleri bir araya getirmek için kuraklık (drought) farkındalık piknikleri düzenler.",
            illustrationEmoji = "🏞️"
        ),
        Grade8TestQuestion(
            id = "th3_t3_q3",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "3. Deforestation and industrial waste produce harmful ---- and disrupt the natural cycle.",
            optionA = "capabilities",
            optionB = "consumptions",
            optionC = "substances",
            optionD = "precautions",
            optionE = "medications",
            correctOption = "C",
            explanation = "substances: maddeler. Ormansızlaşma ve endüstriyel atıklar zararlı maddeler (substances) üretir ve doğal döngüyü bozar.",
            illustrationEmoji = "🏭"
        ),
        Grade8TestQuestion(
            id = "th3_t3_q4",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "4. Stress has become a ---- problem in modern society and has negative effects on health in general.",
            optionA = "prevalent",
            optionB = "competitive",
            optionC = "conscious",
            optionD = "limiting",
            optionE = "similar",
            correctOption = "A",
            explanation = "prevalent: yaygın. Stres modern toplumda yaygın (prevalent) bir sorun haline gelmiştir ve genel sağlık üzerinde olumsuz etkilere sahiptir.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "th3_t3_q5",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "5. The fireworks display lit up the night sky, and the magnificent show was ---- even from far away.",
            optionA = "trivial",
            optionB = "disastrous",
            optionC = "nutritious",
            optionD = "visible",
            optionE = "diverse",
            correctOption = "D",
            explanation = "visible: görünür, fark edilebilir. Havai fişek gösterisi gece gökyüzünü aydınlattı ve muazzam gösteri çok uzaktan bile görünürdü (visible).",
            illustrationEmoji = "🎆"
        ),
        Grade8TestQuestion(
            id = "th3_t3_q6",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "6. Steady rainfall and mountain snowmelt feed the river’s ---- flow and ensure water supply to downstream habitats.",
            optionA = "numerous",
            optionB = "abrupt",
            optionC = "robust",
            optionD = "futile",
            optionE = "crucial",
            correctOption = "C",
            explanation = "robust: güçlü, gür. Düzenli yağış ve dağlardaki karların erimesi nehrin güçlü/gür (robust) akışını besler.",
            illustrationEmoji = "🌊"
        ),
        Grade8TestQuestion(
            id = "th3_t3_q7",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "7. If you practise ----, deep-breathing exercises can reduce stress and improve overall mental well-being.",
            optionA = "occasionally",
            optionB = "immediately",
            optionC = "unexpectedly",
            optionD = "unfortunately",
            optionE = "repeatedly",
            correctOption = "E",
            explanation = "repeatedly: tekrar tekrar, düzenli olarak. Derin nefes egzersizlerini tekrar tekrar/düzenli olarak (repeatedly) uygularsanız stresi azaltabilir.",
            illustrationEmoji = "🫁"
        ),
        Grade8TestQuestion(
            id = "th3_t3_q8",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "8. One of the water slides at the aqua park is ---- thirty metres long and is great for thrill-seekers.",
            optionA = "approximately",
            optionB = "ultimately",
            optionC = "accidentally",
            optionD = "indirectly",
            optionE = "inevitably",
            correctOption = "A",
            explanation = "approximately: yaklaşık olarak. Su parkındaki su kaydıraklarından biri yaklaşık (approximately) otuz metre uzunluğundadır.",
            illustrationEmoji = "🎢"
        ),
        Grade8TestQuestion(
            id = "th3_t3_q9",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "9. Harmful pesticides in agriculture can ---- affect soil quality and cause long-term environmental damage.",
            optionA = "diligently",
            optionB = "adversely",
            optionC = "competitively",
            optionD = "properly",
            optionE = "perfectly",
            correctOption = "B",
            explanation = "adversely: olumsuz yönde. Tarımdaki zararlı pestisitler toprak kalitesini olumsuz yönde (adversely) etkileyebilir.",
            illustrationEmoji = "🌱"
        ),
        Grade8TestQuestion(
            id = "th3_t3_q10",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "10. Dietary needs ---- from person to person, so it is essential to adjust nutrition plans to each person’s needs.",
            optionA = "evaporate",
            optionB = "increase",
            optionC = "differ",
            optionD = "spread",
            optionE = "resist",
            correctOption = "C",
            explanation = "differ: farklılık göstermek. Beslenme ihtiyaçları kişiden kişiye farklılık gösterir (differ), bu nedenle planları kişiye özel ayarlamak şarttır.",
            illustrationEmoji = "🥗"
        )
    )

    // ==========================================
    // Test 4: Consolidation Test 1 - Part 2 (Q11-20)
    // ==========================================
    val test4Questions = listOf(
        Grade8TestQuestion(
            id = "th3_t4_q11",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "11. Organisers ---- confetti and colourful papers at parties to create a festive atmosphere and joyful mood.",
            optionA = "disperse",
            optionB = "overcome",
            optionC = "notice",
            optionD = "acquire",
            optionE = "harvest",
            correctOption = "A",
            explanation = "disperse: dağıtmak, saçmak. Organizatörler neşeli bir hava yaratmak için partilerde konfeti saçarlar/dağıtırlar (disperse).",
            illustrationEmoji = "🎊"
        ),
        Grade8TestQuestion(
            id = "th3_t4_q12",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "12. Sustainable agricultural practices focus on preventing the loss of fertile land to ---- the impacts of soil erosion.",
            optionA = "intend",
            optionB = "provide",
            optionC = "emit",
            optionD = "reverse",
            optionE = "extract",
            correctOption = "D",
            explanation = "reverse: tersine çevirmek. Sürdürülebilir tarım uygulamaları, toprak erozyonunun etkilerini tersine çevirmek (reverse) için verimli arazilerin kaybını önlemeye odaklanır.",
            illustrationEmoji = "🌾"
        ),
        Grade8TestQuestion(
            id = "th3_t4_q13",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "13. In therapy, people learn to ---- negative thought patterns and replace them with positive statements for their mental health.",
            optionA = "rest on",
            optionB = "set back",
            optionC = "put out",
            optionD = "keep up",
            optionE = "cut off",
            correctOption = "E",
            explanation = "cut off: kesmek, sonlandırmak. Terapide insanlar olumsuz düşünce kalıplarını kesmeyi/durdurmayı (cut off) öğrenirler.",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "th3_t4_q14",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "14. If you are at an amusement park, the feeling of fun seems never to ----, as there are so many rides around you.",
            optionA = "take up",
            optionB = "run out",
            optionC = "break down",
            optionD = "take away",
            optionE = "work out",
            correctOption = "B",
            explanation = "run out: tükenmek, bitmek. Bir lunaparkta eğlence hissi asla tükenmeyecek/bitmeyecek (run out) gibi gelir.",
            illustrationEmoji = "🎡"
        ),
        Grade8TestQuestion(
            id = "th3_t4_q15",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "15. The plants in the region managed to ---- and bloom when the rain finally arrived and broke the dry spell.",
            optionA = "sell out",
            optionB = "account for",
            optionC = "pull through",
            optionD = "look into",
            optionE = "fill out",
            correctOption = "C",
            explanation = "pull through: hayatta kalmak, iyileşmek, atlatmak. Yağmur nihayet gelip kuraklığı kırdığında bölgedeki bitkiler hayatta kalmayı/toparlanmayı (pull through) başardı.",
            illustrationEmoji = "🌸"
        ),
        Grade8TestQuestion(
            id = "th3_t4_q16",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "16. All the campers sat ---- the campfire to share stories ---- their adventures and enjoyable times.",
            optionA = "with / between",
            optionB = "onto / across",
            optionC = "around / about",
            optionD = "via / after",
            optionE = "beneath / of",
            correctOption = "C",
            explanation = "around / about: etrafında / hakkında. Kampçılar kamp ateşinin etrafında (around) oturdular ve maceraları hakkında (about) hikayeler paylaştılar.",
            illustrationEmoji = "🔥"
        ),
        Grade8TestQuestion(
            id = "th3_t4_q17",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "17. ---- limiting caffeine, sticking to a sleep schedule can help people protect ---- restless nights and insomnia.",
            optionA = "During / below",
            optionB = "From / above",
            optionC = "About / off",
            optionD = "After / around",
            optionE = "Besides / against",
            correctOption = "E",
            explanation = "Besides / against: yanı sıra / -e karşı korumak. Kafeini sınırlandırmanın yanı sıra (Besides), bir uyku programına bağlı kalmak uykusuzluğa karşı (against) koruyabilir.",
            illustrationEmoji = "☕"
        ),
        Grade8TestQuestion(
            id = "th3_t4_q18",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "18. The smell of cotton candy attracted visitors ---- the Ferris wheel ---- the amusement park.",
            optionA = "with / from",
            optionB = "above / between",
            optionC = "below / across",
            optionD = "of / underneath",
            optionE = "around / onto",
            correctOption = "C",
            explanation = "below / across: aşağısında / karşısında (veya belirtilen anahtar uyarınca C). Pamuk şekeri kokusu dönme dolabın aşağısındaki/karşısındaki ziyaretçileri çekti.",
            illustrationEmoji = "🎪"
        ),
        Grade8TestQuestion(
            id = "th3_t4_q19",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "19. The participants in Pilates class sit ---- each other and feel nature’s healing energy ---- the open sky.",
            optionA = "via / without",
            optionB = "besides / off",
            optionC = "against / after",
            optionD = "alongside / beneath",
            optionE = "about / from",
            correctOption = "D",
            explanation = "alongside / beneath: yan yana / altında. Pilates dersindeki katılımcılar yan yana (alongside) oturup açık gökyüzünün altında (beneath) doğanın şifalı enerjisini hissederler.",
            illustrationEmoji = "🧘‍♀️"
        ),
        Grade8TestQuestion(
            id = "th3_t4_q20",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "20. ---- two days of heavy rain, the sun finally emerged, and a bright rainbow appeared ---- the distant horizon.",
            optionA = "With / between",
            optionB = "After / above",
            optionC = "Below / onto",
            optionD = "Around / underneath",
            optionE = "Across / of",
            correctOption = "B",
            explanation = "After / above: sonra / üzerinde. İki günlük şiddetli yağmurdan sonra (After), güneş nihayet belirdi ve uzak ufkun üzerinde (above) parlak bir gökkuşağı belirdi.",
            illustrationEmoji = "🌈"
        )
    )

    // ==========================================
    // Test 5: Consolidation Test 2 - Part 1 (Q1-10)
    // ==========================================
    val test5Questions = listOf(
        Grade8TestQuestion(
            id = "th3_t5_q1",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "1. In yoga practice, the emphasis is on personal growth and inner peace rather than competition or ----.",
            optionA = "intake",
            optionB = "alleviation",
            optionC = "visibility",
            optionD = "substitute",
            optionE = "rivalry",
            correctOption = "E",
            explanation = "rivalry: rekabet, yarışma. Yoga uygulamasında vurgu rekabet (rivalry) yerine kişisel gelişim ve iç huzur üzerindedir.",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "th3_t5_q2",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "2. The ---- between the players near the goalpost during the football match resulted in a leg injury.",
            optionA = "requirement",
            optionB = "precipitation",
            optionC = "collision",
            optionD = "emission",
            optionE = "density",
            correctOption = "C",
            explanation = "collision: çarpışma. Futbol maçında kale direği yakınındaki oyuncular arasındaki çarpışma (collision) bacak yaralanmasıyla sonuçlandı.",
            illustrationEmoji = "⚽"
        ),
        Grade8TestQuestion(
            id = "th3_t5_q3",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "3. The ---- of hurricanes has increased due to climate change; nearly 85 hurricanes occur each year around the world.",
            optionA = "frequency",
            optionB = "affordability",
            optionC = "occupation",
            optionD = "drought",
            optionE = "disorder",
            correctOption = "A",
            explanation = "frequency: sıklık. İklim değişikliği nedeniyle kasırgaların sıklığı (frequency) arttı.",
            illustrationEmoji = "🌀"
        ),
        Grade8TestQuestion(
            id = "th3_t5_q4",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "4. Regular exercise is ---- for a healthy lifestyle, as it is beneficial for both physical and mental well-being.",
            optionA = "nutritious",
            optionB = "essential",
            optionC = "different",
            optionD = "vulnerable",
            optionE = "adverse",
            correctOption = "B",
            explanation = "essential: gerekli, elzem. Düzenli egzersiz sağlıklı bir yaşam tarzı için gereklidir/elzemdir (essential).",
            illustrationEmoji = "🏃"
        ),
        Grade8TestQuestion(
            id = "th3_t5_q5",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "5. In a tennis match, players’ ---- responses to their rivals’ powerful serves show their quick reflexes on the court.",
            optionA = "futile",
            optionB = "immediate",
            optionC = "dedicated",
            optionD = "limited",
            optionE = "unfortunate",
            correctOption = "B",
            explanation = "immediate: anlık, hemen. Tenis maçında oyuncuların rakiplerinin güçlü servislerine anlık/hemen (immediate) verdikleri karşılıklar hızlı refleksleri gösterir.",
            illustrationEmoji = "🎾"
        ),
        Grade8TestQuestion(
            id = "th3_t5_q6",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "6. Due to the deforestation in the region, the ---- result is a decrease in biodiversity and habitat loss.",
            optionA = "trivial",
            optionB = "arbitrary",
            optionC = "imperfect",
            optionD = "expected",
            optionE = "brief",
            correctOption = "D",
            explanation = "expected: beklenen. Bölgedeki ormansızlaşma nedeniyle beklenen (expected) sonuç, biyoçeşitliliğin azalması ve yaşam alanı kaybıdır.",
            illustrationEmoji = "🌲"
        ),
        Grade8TestQuestion(
            id = "th3_t5_q7",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "7. Overfishing disrupts marine ecosystems and can ---- lead to the extinction of numerous species.",
            optionA = "diligently",
            optionB = "fortunately",
            optionC = "properly",
            optionD = "perfectly",
            optionE = "ultimately",
            correctOption = "E",
            explanation = "ultimately: eninde sonunda, nihayetinde. Aşırı avlanma deniz ekosistemlerini bozar ve nihayetinde (ultimately) birçok türün yok olmasına yol açabilir.",
            illustrationEmoji = "🐟"
        ),
        Grade8TestQuestion(
            id = "th3_t5_q8",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "8. To improve wellness, it is beneficial to consume nutritious foods, like fresh fruits and green leafy vegetables, ----.",
            optionA = "abundantly",
            optionB = "endurably",
            optionC = "approximately",
            optionD = "accidentally",
            optionE = "slightly",
            correctOption = "A",
            explanation = "abundantly: bolca. Sağlığı geliştirmek için taze meyveler gibi besleyici gıdaları bolca (abundantly) tüketmek faydalıdır.",
            illustrationEmoji = "🥦"
        ),
        Grade8TestQuestion(
            id = "th3_t5_q9",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "9. Checkers and chess are ---- strategic games, as players think several moves ahead and predict their opponent’s actions.",
            optionA = "firmly",
            optionB = "abruptly",
            optionC = "similarly",
            optionD = "increasingly",
            optionE = "merely",
            correctOption = "C",
            explanation = "similarly: benzer şekilde. Dama ve satranç benzer şekilde (similarly) stratejik oyunlardır.",
            illustrationEmoji = "♟️"
        ),
        Grade8TestQuestion(
            id = "th3_t5_q10",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "10. Organic farming practices help ---- soil health and ensure long-term agricultural productivity.",
            optionA = "extract",
            optionB = "strike",
            optionC = "reinforce",
            optionD = "disperse",
            optionE = "release",
            correctOption = "C",
            explanation = "reinforce: güçlendirmek. Organik tarım uygulamaları toprak sağlığını güçlendirmeye (reinforce) yardımcı olur.",
            illustrationEmoji = "🌱"
        )
    )

    // ==========================================
    // Test 6: Consolidation Test 2 - Part 2 (Q11-20)
    // ==========================================
    val test6Questions = listOf(
        Grade8TestQuestion(
            id = "th3_t6_q11",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "11. Poor cleaning practices in hospitals can easily ---- medical equipment and increase the risk of infection.",
            optionA = "contaminate",
            optionB = "overcome",
            optionC = "intensify",
            optionD = "dedicate",
            optionE = "accompany",
            correctOption = "A",
            explanation = "contaminate: kirletmek, mikrop bulaştırmak. Hastanelerdeki yetersiz temizlik tıbbi ekipmanı kolayca kirletebilir (contaminate).",
            illustrationEmoji = "🏥"
        ),
        Grade8TestQuestion(
            id = "th3_t6_q12",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "12. Participating in dance classes is a fantastic way to ---- energy and have fun at the same time.",
            optionA = "reverse",
            optionB = "boost",
            optionC = "repeat",
            optionD = "threaten",
            optionE = "encounter",
            correctOption = "B",
            explanation = "boost: artırmak, yükseltmek. Dans derslerine katılmak enerjiyi artırmanın (boost) harika bir yoludur.",
            illustrationEmoji = "💃"
        ),
        Grade8TestQuestion(
            id = "th3_t6_q13",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "13. Visitors must ---- the beach during sea turtle breeding season to protect the nesting areas.",
            optionA = "call off",
            optionB = "fill out",
            optionC = "account for",
            optionD = "keep off",
            optionE = "break down",
            correctOption = "D",
            explanation = "keep off: uzak durmak. Ziyaretçiler deniz kaplumbağalarının üreme mevsiminde yuvalama alanlarını korumak için plajdan uzak durmalıdır (keep off).",
            illustrationEmoji = "🐢"
        ),
        Grade8TestQuestion(
            id = "th3_t6_q14",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "14. Researchers ---- the relationship between excessive sugar consumption and certain diseases to learn more about it.",
            optionA = "cut off",
            optionB = "keep up",
            optionC = "pull through",
            optionD = "result in",
            optionE = "look into",
            correctOption = "E",
            explanation = "look into: incelemek, araştırmak. Araştırmacılar aşırı şeker tüketimi ile bazı hastalıklar arasındaki ilişkiyi incelemektedirler (look into).",
            illustrationEmoji = "🔍"
        ),
        Grade8TestQuestion(
            id = "th3_t6_q15",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "15. The lead guitarist decided to ---- playing in the band since he wanted to work as a solo musician.",
            optionA = "give up",
            optionB = "work out",
            optionC = "take away",
            optionD = "look for",
            optionE = "run out",
            correctOption = "A",
            explanation = "give up: bırakmak. Baş gitarist solo müzisyen olarak çalışmak istediği için grupta çalmayı bırakmaya (give up) karar verdi.",
            illustrationEmoji = "🎸"
        ),
        Grade8TestQuestion(
            id = "th3_t6_q16",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "16. ---- the sea, scuba divers discover shipwrecks, hidden caves, and colourful marine life ---- their equipment.",
            optionA = "Around / against",
            optionB = "Above / without",
            optionC = "Below / from",
            optionD = "Underneath / with",
            optionE = "Beneath / besides",
            correctOption = "D",
            explanation = "Underneath / with: altında / ile. Dalgıçlar ekipmanlarıyla (with) denizin altında (Underneath) batıkları ve renkli deniz yaşamını keşfederler.",
            illustrationEmoji = "🤿"
        ),
        Grade8TestQuestion(
            id = "th3_t6_q17",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "17. ---- enough sleep, individuals may feel tired and stressed at high levels ---- the day.",
            optionA = "Without / during",
            optionB = "Between / via",
            optionC = "Below / of",
            optionD = "With / after",
            optionE = "Besides / onto",
            correctOption = "A",
            explanation = "Without / during: olmadan / boyunca. Yeterli uyku olmadan (Without), bireyler gün boyunca (during) yorgun hissedebilirler.",
            illustrationEmoji = "😴"
        ),
        Grade8TestQuestion(
            id = "th3_t6_q18",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "18. The farm’s irrigation system draws water ---- the nearby river ---- a series of canals and then distributes it to the fields.",
            optionA = "alongside / off",
            optionB = "about / underneath",
            optionC = "from / via",
            optionD = "across / after",
            optionE = "besides / above",
            correctOption = "C",
            explanation = "from / via: -den / vasıtasıyla. Çiftliğin sulama sistemi suyu yakındaki nehirden (from) kanallar vasıtasıyla (via) çeker.",
            illustrationEmoji = "💧"
        ),
        Grade8TestQuestion(
            id = "th3_t6_q19",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "19. Chess is a kind ---- board game and a great way to enjoy friendly competition ---- players.",
            optionA = "onto / against",
            optionB = "from / with",
            optionC = "during / across",
            optionD = "off / via",
            optionE = "of / between",
            correctOption = "E",
            explanation = "of / between: bir türü (kind of) / arasında. Satranç masa oyunlarının bir türüdür (kind of) ve oyuncular arasında (between) dostane rekabetin harika bir yoludur.",
            illustrationEmoji = "♟️"
        ),
        Grade8TestQuestion(
            id = "th3_t6_q20",
            unitTitle = "Theme 3: Wellness & Healing",
            questionText = "20. Bees fly as far as 5 miles ---- their hive and then move ---- the flowers of plants to collect pollen and nectar.",
            optionA = "around / between",
            optionB = "off / onto",
            optionC = "beneath / of",
            optionD = "across / alongside",
            optionE = "above / during",
            correctOption = "B",
            explanation = "off / onto: kovanlarından uzağa (off) / çiçeklerin üzerine (onto). Arılar kovanlarından 5 mil kadar uzağa uçar ve polen toplamak için çiçeklerin üzerine (onto) konarlar.",
            illustrationEmoji = "🐝"
        )
    )

    val tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = test1Questions
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = test2Questions
        ),
        Grade8Test(
            testNumber = 3,
            title = "Test 3",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = test3Questions
        ),
        Grade8Test(
            testNumber = 4,
            title = "Test 4",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = test4Questions
        ),
        Grade8Test(
            testNumber = 5,
            title = "Test 5",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = test5Questions
        ),
        Grade8Test(
            testNumber = 6,
            title = "Test 6",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = test6Questions
        ),
        Grade8Test(
            testNumber = 7,
            title = "Test 7",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = Theme3ExtraTestsPart1.test7Questions
        ),
        Grade8Test(
            testNumber = 8,
            title = "Test 8",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = Theme3ExtraTestsPart1.test8Questions
        ),
        Grade8Test(
            testNumber = 9,
            title = "Test 9",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = Theme3ExtraTestsPart1.test9Questions
        ),
        Grade8Test(
            testNumber = 10,
            title = "Test 10",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = Theme3ExtraTestsPart2.test10Questions
        ),
        Grade8Test(
            testNumber = 11,
            title = "Test 11",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = Theme3ExtraTestsPart2.test11Questions
        ),
        Grade8Test(
            testNumber = 12,
            title = "Test 12",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = Theme3ExtraTestsPart2.test12Questions
        ),
        Grade8Test(
            testNumber = 13,
            title = "Test 13",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = Theme3ExtraTestsPart3.test13Questions
        ),
        Grade8Test(
            testNumber = 14,
            title = "Test 14",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = Theme3ExtraTestsPart3.test14Questions
        ),
        Grade8Test(
            testNumber = 15,
            title = "Test 15",
            description = "Theme 3: Wellness & Healing (10 Soru)",
            questions = Theme3ExtraTestsPart3.test15Questions
        )
    )
}
