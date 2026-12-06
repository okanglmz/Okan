package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch13 contains Batch 13 of official YKS/YDT past exam questions.
 * - Test 37: Questions 118 - 127 (2025-2026 YDT Paragraf X: Yamaguchi Gôgen, Digital Tech Pace, LA 2028 Olympics, Children's Lit)
 * - Test 38: Questions 127 - 136 (2026-YDT Paragraf & Diyalog I: Children's Lit, AI in Schools, Flight Data Recorder, James & Vince)
 * - Test 39: Questions 2 - 11 (2018-2019 YDT Diyalog Tamamlama I: Galileo, Antibiotics in Food, Social Media, Running Pain, Beckham, Wifi Data, Planet, Sherlock, Meditation, Nature)
 */
object YksPastExamsBatch13 {

    private const val READING_PROMPT = "Aşağıdaki parçaya göre soruyu cevaplayınız."

    // --- TEST 37: 2025-2026 YDT Paragraf X (Sorular 118 - 127) ---
    val test37Questions: List<Grade8TestQuestion> = listOf(
        // Paragraf 1: Yamaguchi Gôgen & Peter Urban (2025-YDT Q118-120)
        Grade8TestQuestion(
            id = "yks_p_t37_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 37 (2025-2026 YDT Paragraf X)",
            promptText = READING_PROMPT,
            questionText = "Japanese karate master Yamaguchi Gôgen is regarded as an excellent folk hero of the martial arts, particularly within the karate community and especially among students of his own Gôjû-ryû system. Peter Urban, a leading US Gôjû master, has compiled many of the orally circulated tales of Yamaguchi. The most striking of these narratives is the tale about Yamaguchi’s captivity in a Chinese prison camp in Manchuria. In his compilation, the Gôjû master Urban foregrounds the tale describing the failure of the captors’ attempts to beat Yamaguchi via conventional means. As a result, Yamaguchi became an inspiration for his supporters and an embarrassment to his guards. Ultimately, Yamaguchi was forced into a cage with a hungry tiger. Not only did Yamaguchi survive by killing the tiger, he did so in 20 seconds as well. These phenomenal abilities of Yamaguchi are underlined by Urban in his compilation, which has earned Yamaguchi greater recognition. The tale about Yamaguchi’s captivity, like similar stories of matches between martial artists and daunting beasts, has been hotly debated. Whether truth or fiction, however, such narratives serve not only to glorify the masters of the martial arts, but to argue for the superhuman abilities that can be attained through diligent practice of the martial arts.\n\n118. It is clearly stated in the passage that in his compilation, Peter Urban ----.",
            optionA = "assembles the tales of different martial artists who had to fight against wild animals like tigers",
            optionB = "places special emphasis on the tale about Yamaguchi’s captivity to highlight his extraordinary abilities",
            optionC = "gives examples of both conventional and unusual means of fighting against captors",
            optionD = "attempts to dismiss the rumours surrounding Yamaguchi's superhuman abilities",
            optionE = "aims to present a comprehensive history of the martial arts by collecting folk tales",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada \"In his compilation, the Gôjû master Urban foregrounds the tale describing the failure of the captors’ attempts... These phenomenal abilities of Yamaguchi are underlined by Urban in his compilation\" ifadeleri yer alır. 'Foreground' (ön plana çıkarmak) ve 'underline' (altını çizmek, vurgulamak) fiilleri, Urban'ın Yamaguchi'nin esareti ve olağanüstü yetenekleri üzerine özel bir vurgu yaptığını (places special emphasis on...) açıkça kanıtlar.",
            illustrationEmoji = "🥋"
        ),
        Grade8TestQuestion(
            id = "yks_p_t37_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 37 (2025-2026 YDT Paragraf X)",
            promptText = READING_PROMPT,
            questionText = "[Yamaguchi Gôgen & Martial Arts Lore]\n\n119. Stories similar to the tale about Yamaguchi’s captivity ----.",
            optionA = "pay tribute to the masters of the martial arts although they are strongly disputed as to their credibility",
            optionB = "are mostly fictional narratives that fail to reflect the true nature of martial arts training",
            optionC = "prove that human beings are capable of defeating any wild beast through physical strength alone",
            optionD = "have been officially verified by martial arts historians in Manchuria",
            optionE = "were primarily created by his guards to justify their defeat against Yamaguchi",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Parçada \"The tale about Yamaguchi’s captivity, like similar stories of matches between martial artists and daunting beasts, has been hotly debated. Whether truth or fiction, however, such narratives serve not only to glorify the masters of the martial arts...\" denmektedir. 'Hotly debated' ifadesi 'strongly disputed as to their credibility' (güvenilirlikleri hararetle tartışılan) ile, 'glorify the masters' ifadesi ise 'pay tribute to the masters' (ustaları onurlandırmak / övgü sunmak) ile tam olarak örtüşmektedir.",
            illustrationEmoji = "🐅"
        ),
        Grade8TestQuestion(
            id = "yks_p_t37_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 37 (2025-2026 YDT Paragraf X)",
            promptText = READING_PROMPT,
            questionText = "[Yamaguchi Gôgen & Martial Arts Lore]\n\n120. Which of the following could be the best title for the passage?",
            optionA = "The Origins and Principles of the Gôjû-ryû Karate System",
            optionB = "Prison Camp Conditions in Manchuria During the Mid-20th Century",
            optionC = "The Factors Contributing to the Legendary Reputation of Yamaguchi Gôgen",
            optionD = "Survival Strategies Against Wild Predators in Hand-to-Hand Combat",
            optionE = "The Life and Literary Works of US Karate Master Peter Urban",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçanın geneli, Japon karate ustası Yamaguchi Gôgen'in esaret öyküsü, kaplanla mücadelesi ve Peter Urban'ın derlemesi gibi etkenlerin onun efsanevi halk kahramanı ve olağanüstü saygınlık kazanmasındaki rolünü (The Factors Contributing to the Legendary Reputation of Yamaguchi Gôgen) anlatmaktadır.",
            illustrationEmoji = "🏆"
        ),

        // Paragraf 2: Hızlı Dijital Teknoloji vs Rutin Bilim (2026-YDT Q121-123)
        Grade8TestQuestion(
            id = "yks_p_t37_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 37 (2025-2026 YDT Paragraf X)",
            promptText = READING_PROMPT,
            questionText = "In the modern era, the rapid pace of technological innovation, particularly in digital communications and artificial intelligence, presents unprecedented challenges for traditional scientific inquiry. The public often experiences anxiety or panic when confronting disruptive technologies, putting pressure on policy-makers to act quickly. When public panic escalates, it frequently forces policy-makers to enact untested interventions that carry potential for greater harm than the perceived threats themselves. Meanwhile, the scientific community typically responds with routine science, characterised by slow, cautious, and methodical investigation designed to eliminate bias and establish rigorous empirical evidence. However, because technological evolution moves at exponential speed while academic peer review and replicable research require months or years, the pace and complexity of technological change go far beyond the speed of scientific knowledge gained. As a consequence, rigorous scientific findings frequently become obsolete or outdated before they are even published, creating a profound gap between technological deployment and scientific understanding.\n\n121. According to the passage, the escalation of public panic regarding disruptive technologies ----. (2026-YDT)",
            optionA = "motivates the general public to conduct independent scientific experiments",
            optionB = "leads policy-makers to halt all ongoing digital communications research immediately",
            optionC = "forces policy-makers to enact untested interventions with potential for greater harm",
            optionD = "accelerates the peer-review process within the academic community",
            optionE = "prevents technological developers from introducing new digital products",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada açıkça belirtildiği üzere: \"When public panic escalates, it frequently forces policy-makers to enact untested interventions that carry potential for greater harm than the perceived threats themselves.\" Bu nedenle C seçeneği metinle birebir uyumludur.",
            illustrationEmoji = "⚠️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t37_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 37 (2025-2026 YDT Paragraf X)",
            promptText = READING_PROMPT,
            questionText = "[Digital Tech Pace & Routine Science]\n\n122. It is stated in the passage that the traditional scientific approach ('routine science') ----. (2026-YDT)",
            optionA = "is quick to adapt to the exponential speed of artificial intelligence",
            optionB = "relies on slow, cautious, and methodical investigation to establish empirical evidence",
            optionC = "prioritises rapid public dissemination over data accuracy and validation",
            optionD = "is intentionally manipulated by policy-makers during times of social crisis",
            optionE = "has become completely irrelevant in the study of modern digital communication",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada rutin bilim (routine science) hakkında \"characterised by slow, cautious, and methodical investigation designed to eliminate bias and establish rigorous empirical evidence\" denmektedir. B seçeneği bu yavaş ve temkinli bilimsel yaklaşımı doğru aktarmaktadır.",
            illustrationEmoji = "🔬"
        ),
        Grade8TestQuestion(
            id = "yks_p_t37_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 37 (2025-2026 YDT Paragraf X)",
            promptText = READING_PROMPT,
            questionText = "[Digital Tech Pace & Routine Science]\n\n123. Why do scientific research findings in the digital technology sector often become obsolete before publication? (2026-YDT)",
            optionA = "Scientific funding is withdrawn before researchers can finalize their findings",
            optionB = "Academic journals refuse to publish studies related to modern digital communications",
            optionC = "Public panic causes scientists to abandon their experimental methodologies",
            optionD = "The pace and complexity of technological change go beyond the speed of scientific knowledge gained",
            optionE = "Policy-makers intentionally suppress scientific reports that contradict their regulations",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Parçanın son bölümünde \"the pace and complexity of technological change go far beyond the speed of scientific knowledge gained... rigorous scientific findings frequently become obsolete or outdated before they are even published\" ifadesi yer alır. Teknolojinin hızı ve karmaşıklığı, bilimsel bilginin üretilme hızını aştığı için araştırmalar yayınlanmadan eskimektedir.",
            illustrationEmoji = "💻"
        ),

        // Paragraf 3: Los Angeles 2028 Yaz Olimpiyat Oyunları (2026-YDT Q124-126)
        Grade8TestQuestion(
            id = "yks_p_t37_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 37 (2025-2026 YDT Paragraf X)",
            promptText = READING_PROMPT,
            questionText = "The announcement that Los Angeles will host the 2028 Summer Olympic Games has generated a mix of fervent excitement and deep skepticism across the city. On the one hand, city planners, tourism officials, and business leaders emphasize that comprehensive preparations are actively underway to accommodate the massive influx of international visitors. Vast investments are being directed into public transit upgrades, stadium retrofitting, and renewable energy grids, with proponents arguing that the mega-event will yield long-term economic revitalisation and showcase Southern California on the world stage. On the other hand, many local residents and grassroots community advocates view the event with profound misgivings. Critics point out that staggering expenditures on stadiums and security could exacerbate Los Angeles's acute affordable housing crisis and displacement of vulnerable communities. They contend that there are far better ways to allocate municipal resources, such as investing directly in public housing, healthcare infrastructure, and the reconstruction of neglected urban districts. By examining both the anticipated civic triumphs and the valid socio-economic concerns, observers can gain a nuanced perspective on what hosting the 2028 Games truly entails for the citizens of Los Angeles.\n\n124. It can be understood from the passage about the 2028 Summer Olympic Games that ----. (2026-YDT)",
            optionA = "all necessary preparations are being made considering the high number of visitors expected to the city",
            optionB = "city officials plan to construct entirely new sports complexes in every neighborhood",
            optionC = "private investors have completely refused to sponsor the event due to budget deficits",
            optionD = "the majority of residents are unanimously in favour of hosting the international event",
            optionE = "international tourism in Los Angeles is predicted to decline sharply by the year 2028",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Parçada \"city planners, tourism officials, and business leaders emphasize that comprehensive preparations are actively underway to accommodate the massive influx of international visitors\" cümlesi yer alır; bu da şehre beklenen yoğun uluslararası ziyaretçi akını dikkate alınarak gerekli tüm hazırlıkların sürdürüldüğünü (A seçeneği) doğrular.",
            illustrationEmoji = "🏅"
        ),
        Grade8TestQuestion(
            id = "yks_p_t37_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 37 (2025-2026 YDT Paragraf X)",
            promptText = READING_PROMPT,
            questionText = "[Los Angeles 2028 Summer Olympics]\n\n125. Some residents of Los Angeles believe that ----. (2026-YDT)",
            optionA = "there are better ways to contribute to the city like investing in housing and the reconstruction of neglected areas",
            optionB = "the Olympic Games will permanently solve the city's public transportation dilemmas",
            optionC = "hosting the mega-event should be postponed until the next decade due to venue shortages",
            optionD = "the local economy will decline if tourism increases during the summer months",
            optionE = "sports facilities should be relocated outside Southern California entirely",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Parçada bazı bölge sakinlerinin ve eleştirmenlerin \"there are far better ways to allocate municipal resources, such as investing directly in public housing, healthcare infrastructure, and the reconstruction of neglected urban districts\" şeklinde düşündükleri açıkça ifade edilmektedir.",
            illustrationEmoji = "🏙️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t37_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 37 (2025-2026 YDT Paragraf X)",
            promptText = READING_PROMPT,
            questionText = "[Los Angeles 2028 Summer Olympics]\n\n126. What is the author's primary purpose in writing this passage? (2026-YDT)",
            optionA = "To provide information about the 2028 Summer Olympic Games by introducing both concerns and optimism surrounding it",
            optionB = "To persuade the international Olympic committee to cancel the games in California",
            optionC = "To urge Los Angeles residents to boycott upcoming infrastructural transit projects",
            optionD = "To explain why private corporations are withdrawing their financial sponsorship",
            optionE = "To prove that mega-sporting events always result in catastrophic financial losses",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Yazarın amacı hem iyimser beklentileri (yatırımlar, ekonomik canlılık) hem de kaygıları (konut krizi, yüksek maliyetler) sunarak 2028 Olimpiyatları'na dair dengeli bir tablo çizmektir: \"By examining both the anticipated civic triumphs and the valid socio-economic concerns, observers can gain a nuanced perspective...\"",
            illustrationEmoji = "🏟️"
        ),

        // Paragraf 4: Çocuk Edebiyatının Gelişimi (2026-YDT Q127)
        Grade8TestQuestion(
            id = "yks_p_t37_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 37 (2025-2026 YDT Paragraf X)",
            promptText = READING_PROMPT,
            questionText = "Historically, literature produced for young readers served an unapologetically moralistic and authoritarian function. In the seventeenth and eighteenth centuries, children's books were designed almost exclusively to inculcate religious dogma, obedience, and strict behavioral codes, with little regard for the child's imagination or enjoyment. Over the past two centuries, however, there has been a gradual transition from the deliberate use of purely didactic literature aimed at correcting juvenile faults to the provision of literature intended primarily to entertain and inform. Modern children's literature acknowledges the child as an independent thinker capable of empathy, humor, and complex emotional engagement. While contemporary works continue to impart subtle values and broaden intellectual horizons, they do so through relatable characters, captivating storytelling, and creative wonder rather than stern sermons.\n\n127. Which of the following is true about children's literature according to the passage?",
            optionA = "It has strictly maintained its seventeenth-century focus on stern religious sermons and authoritarian obedience.",
            optionB = "It is no longer considered beneficial for developing a young reader's intellectual capacity or imagination.",
            optionC = "It has moved away from focusing on purely didactic texts towards providing literature that amuses and informs.",
            optionD = "It has completely abandoned any attempt to impart moral values or emotional understanding to youth.",
            optionE = "It was originally created by children themselves before professional authors took over in the eighteenth century.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada \"there has been a gradual transition from the deliberate use of purely didactic literature aimed at correcting juvenile faults to the provision of literature intended primarily to entertain and inform\" ifadesi yer alır. 'Purely didactic texts'tan uzaklaşıp 'entertain and inform' (amuses and informs) amacına doğru geçiş yapıldığı açıkça belirtilmiştir.",
            illustrationEmoji = "📖"
        )
    )

    // --- TEST 38: 2026-YDT Paragraf & Diyalog I (Sorular 127 - 136) ---
    val test38Questions: List<Grade8TestQuestion> = listOf(
        // Paragraf 1: Children's Literature Evolution (2026-YDT Q127-129)
        Grade8TestQuestion(
            id = "yks_p_t38_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 38 (2026-YDT Paragraf & Diyalog I)",
            promptText = READING_PROMPT,
            questionText = "Literature written specifically for children began to be published on a wide scale in the 17th century. Most of the early books for children were didactic rather than artistic, meant to teach letter sounds and words or to improve the child’s moral values. In the mid-1700s, however, British publisher John Newbery, influenced by John Locke’s idea that children should enjoy reading, began publishing books for children’s amusement. Since that time there has been a gradual transition from the deliberate use of purely didactic literature to enhance moral and ethical values in children to the provision of literature to entertain and inform. This does not imply that suitable literature for children is either immoral or amoral. On the contrary, suitable literature for today’s children is influenced by cultural and ethical values. These values are frequently revealed as the literary work unfolds. Authors assume a degree of intelligence on the part of their audience that was not assumed in the past. In this respect, children’s literature has changed dramatically since its earliest days.\n\n127. Which of the following is true about children’s literature? (2026-YDT)",
            optionA = "It has evolved from a primary focus on artistic expression and entertainment to an emphasis on didactic instruction regarding letter sounds.",
            optionB = "It has transitioned from a reliance on John Locke’s theories of child enjoyment to a strict adherence to the 17th-century moralistic constraints.",
            optionC = "It has moved away from focusing on purely didactic texts towards providing literature that amuses and informs.",
            optionD = "It now assumes a lower degree of intelligence on the part of the child reader compared to earlier periods.",
            optionE = "It is generally considered immoral or amoral if it does not explicitly teach letter sounds and spelling.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada \"Since that time there has been a gradual transition from the deliberate use of purely didactic literature to enhance moral and ethical values in children to the provision of literature to entertain and inform\" denmektedir. Çocuk edebiyatı salt didaktik metinlerden uzaklaşarak eğlendiren ve bilgilendiren (amuses and informs) eserlere yönelmiştir.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "yks_p_t38_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 38 (2026-YDT Paragraf & Diyalog I)",
            promptText = READING_PROMPT,
            questionText = "[Children’s Literature Evolution]\n\n128. It is pointed out in the passage that modern children’s literature is characterised by ----. (2026-YDT)",
            optionA = "prioritizing strict grammatical instruction over moral development",
            optionB = "neglecting cultural and ethical values in favour of superficial amusement",
            optionC = "supposing that children have a degree of intelligence that was not recognised in the past",
            optionD = "adhering rigidly to 17th-century pedagogical methods",
            optionE = "rejecting John Locke’s philosophies regarding childhood enjoyment of reading",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada \"Authors assume a degree of intelligence on the part of their audience that was not assumed in the past\" ifadesi yer alır. 'Assume' fiili 'suppose' (varsaymak, kabul etmek) ile eşanlamlıdır. Modern yazarlar çocukların geçmişte varsayılmayan bir zekâ düzeyine sahip olduğunu kabul etmektedir.",
            illustrationEmoji = "💡"
        ),
        Grade8TestQuestion(
            id = "yks_p_t38_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 38 (2026-YDT Paragraf & Diyalog I)",
            promptText = READING_PROMPT,
            questionText = "[Children’s Literature Evolution]\n\n129. What is the primary purpose of the author in this passage? (2026-YDT)",
            optionA = "To argue that 17th-century didactic literature was superior in instilling moral virtue",
            optionB = "To trace the historical development of children’s literature from didactic origins to a balance of entertainment and ethical influence",
            optionC = "To criticise John Newbery for introducing commercialism into children's reading materials",
            optionD = "To demonstrate why modern children are less interested in reading moralistic books",
            optionE = "To advocate for a return to traditional spelling and pronunciation manuals in primary education",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçanın genelinde çocuk edebiyatının 17. yüzyıldaki didaktik kökenlerinden Locke ve Newbery öncülüğünde eğlendirici ve ahlaki-kültürel dengeye sahip modern formuna tarihsel gelişimi ele alınmaktadır (To trace the historical development of children’s literature...).",
            illustrationEmoji = "📜"
        ),

        // Paragraf 2: AI in Schools (2026-YDT Q130-132)
        Grade8TestQuestion(
            id = "yks_p_t38_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 38 (2026-YDT Paragraf & Diyalog I)",
            promptText = READING_PROMPT,
            questionText = "As artificial intelligence (AI) tools become increasingly accessible and sophisticated, educational institutions worldwide are grappling with their profound implications for teaching and learning. The primary focus of school administrators and teachers regarding AI is maintaining limits for academic integrity and acceptable use. While academic rules and school guidelines are rapidly adapting to AI use in schools, educators note that it cannot substitute for students’ performance in class. Many teachers have observed that students frequently turn to generative AI platforms not as an aid to their studies, but as an easy way to complete their tasks and essays. Educators are worried because relying on such automated tools undermines independent critical thinking and genuine comprehension. Consequently, schools are striving to establish balanced policies that preserve academic honesty while harnessing technological advantages.\n\n130. According to the passage, the primary focus regarding AI in schools is ----. (2026-YDT)",
            optionA = "replacing human classroom teachers with automated software systems",
            optionB = "maintaining limits for academic integrity and acceptable use",
            optionC = "encouraging students to generate all homework assignments through chatbots",
            optionD = "banning computers and electronic tablets completely from educational settings",
            optionE = "increasing school tuition fees to cover artificial intelligence licensing costs",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada açıkça belirtildiği üzere: \"The primary focus of school administrators and teachers regarding AI is maintaining limits for academic integrity and acceptable use.\" Bu sebeple B seçeneği metinle birebir örtüşmektedir.",
            illustrationEmoji = "🤖"
        ),
        Grade8TestQuestion(
            id = "yks_p_t38_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 38 (2026-YDT Paragraf & Diyalog I)",
            promptText = READING_PROMPT,
            questionText = "[AI in Schools]\n\n131. It is stated in the passage that ----. (2026-YDT)",
            optionA = "while academic rules are rapidly adapting to AI use in schools, educators note that it cannot substitute for students’ performance in class",
            optionB = "generative artificial intelligence has eliminated the need for face-to-face classroom examinations",
            optionC = "school rules have completely failed to respond to recent advances in digital technologies",
            optionD = "teachers believe artificial intelligence should handle all grading and student assessments",
            optionE = "students who rely heavily on AI perform better in independent critical problem solving",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Parçada aynen \"While academic rules and school guidelines are rapidly adapting to AI use in schools, educators note that it cannot substitute for students’ performance in class\" denmektedir. A seçeneği bu ifadeyi doğrudan ve eksiksiz yansıtmaktadır.",
            illustrationEmoji = "🏫"
        ),
        Grade8TestQuestion(
            id = "yks_p_t38_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 38 (2026-YDT Paragraf & Diyalog I)",
            promptText = READING_PROMPT,
            questionText = "[AI in Schools]\n\n132. Educators are worried because ----. (2026-YDT)",
            optionA = "artificial intelligence algorithms frequently produce offensive content in classroom settings",
            optionB = "academic institutions lack sufficient funding to train teachers in software usage",
            optionC = "students find AI as an easy way to complete their tasks, not as an aid to their studies",
            optionD = "parents object to schools setting any limits on student digital device use",
            optionE = "traditional libraries have become completely deserted due to digital algorithms",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada \"students frequently turn to generative AI platforms not as an aid to their studies, but as an easy way to complete their tasks and essays. Educators are worried because...\" ifadesi yer alır. Öğrencilerin yapay zekâyı öğrenmeye bir destek yerine ödevleri kolay yoldan bitirme aracı olarak görmeleri eğitimcileri endişelendirmektedir.",
            illustrationEmoji = "⚠️"
        ),

        // Paragraf 3: The Flight Data Recorder (2026-YDT Q133-135)
        Grade8TestQuestion(
            id = "yks_p_t38_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 38 (2026-YDT Paragraf & Diyalog I)",
            promptText = READING_PROMPT,
            questionText = "In the early years of commercial aviation, when an aircraft crashed, investigators were faced with a puzzling mystery. Despite considerable efforts, early investigators were unable to identify the underlying causes of plane crashes due to the lack of surviving evidence and witness accounts. In the mid-1950s, Australian research scientist David Warren, who was investigating the fatal crashes of the world's first commercial jet airliner, the de Havilland Comet, conceived the revolutionary idea of an airborne device that could record both cockpit voice conversations and flight instrument data. However, when Warren introduced his prototype 'flight data recorder' (commonly known today as the black box), he encountered opposition from Australian aviation experts on the implementation of the device due to privacy-related concerns raised by pilots and authorities. Disappointed by the domestic resistance, Warren demonstrated his prototype in Great Britain, where aviation authorities enthusiastically embraced it. Today, flight data recorders are mandatory on all commercial flights worldwide, playing an indispensable role in transforming air travel into one of the safest modes of transportation.\n\n133. It is clearly stated in the passage that early investigators ----. (2026-YDT)",
            optionA = "refused to investigate wreckage sites without international financial assistance",
            optionB = "were unable to identify the underlying causes of plane crashes despite considerable efforts",
            optionC = "managed to resolve all commercial aviation accidents through eyewitness testimonials",
            optionD = "successfully designed the earliest airborne audio recording prototypes in Australia",
            optionE = "demanded the immediate grounding of all commercial de Havilland Comet aircraft",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada açık bir şekilde \"Despite considerable efforts, early investigators were unable to identify the underlying causes of plane crashes due to the lack of surviving evidence...\" cümlesi geçmektedir. Dolayısıyla B seçeneği metinden doğrudan çıkarılabilen bilgidir.",
            illustrationEmoji = "✈️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t38_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 38 (2026-YDT Paragraf & Diyalog I)",
            promptText = READING_PROMPT,
            questionText = "[The Flight Data Recorder]\n\n134. It is understood from the passage that David Warren ----. (2026-YDT)",
            optionA = "was the chief commercial pilot of the de Havilland Comet during its maiden flights",
            optionB = "opposed the installation of audio recording equipment in commercial cockpits",
            optionC = "encountered opposition from Australian aviation experts on the implementation of the device due to privacy-related concerns",
            optionD = "relied entirely on British engineering teams to formulate the concept of flight data recording",
            optionE = "withdrew his patent applications after receiving international criticism from pilot unions",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada Warren hakkında \"he encountered opposition from Australian aviation experts on the implementation of the device due to privacy-related concerns raised by pilots and authorities\" denmektedir. C seçeneği bu muhalefeti ve gizlilik kaygılarını tam olarak açıklamaktadır.",
            illustrationEmoji = "🎙️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t38_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 38 (2026-YDT Paragraf & Diyalog I)",
            promptText = READING_PROMPT,
            questionText = "[The Flight Data Recorder]\n\n135. Which of the following would be the best title for this passage? (2026-YDT)",
            optionA = "The History of British Commercial Aviation and Jet Engines",
            optionB = "Pilot Privacy Disputes in Australian Labor Law",
            optionC = "The Advent of the Flight Data Recorder",
            optionD = "Unsolved Disasters of the de Havilland Comet",
            optionE = "Safety Protocols for Global Long-Distance Flight Passengers",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçanın ana konusu, uçak kazalarının nedenlerini çözmek üzere geliştirilen uçuş veri kaydedicisinin (kara kutunun) ortaya çıkışı, kabul süreci ve küresel havacılığa katkısıdır. Bu nedenle en uygun başlık \"The Advent of the Flight Data Recorder\" (Uçuş Veri Kaydedicisinin Doğuşu) ifadesidir.",
            illustrationEmoji = "💽"
        ),

        // Diyalog Sorusu: James & Vince (2026-YDT Q1/Dialogue)
        Grade8TestQuestion(
            id = "yks_p_t38_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 38 (2026-YDT Paragraf & Diyalog I)",
            promptText = "Karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = "James:\n- We’ve almost finished our term paper, but we still need to add more references to support our main thesis.\n\nVince:\n- I found a few online blog posts and forum discussions that argue the exact same point.\n\nJames:\n- ----\n\nVince:\n- Of course not. We’re writing an academic paper and all the information should be reliable and peer-reviewed. We must rely on scholarly articles and reputable books instead.\n\nJames:\n- That makes complete sense. Let me check the university digital library databases right away.\n\n136. Complete the dialogue with the most appropriate option: (2026-YDT)",
            optionA = "Why didn't you mention these blogs earlier? They could have saved us days of research.",
            optionB = "Which search engine did you use to find those sources?",
            optionC = "Do you think the professor will check each reference individually?",
            optionD = "What do you mean by that? Can’t we cite every source we find online?",
            optionE = "Should we format the bibliography according to APA or MLA citation rules?",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Vince'in boşluktan hemen sonraki cevabı \"Of course not. We’re writing an academic paper and all the information should be reliable...\" (Elbette hayır. Biz akademik bir makale yazıyoruz ve tüm bilgiler güvenilir olmalı...) şeklindedir. Bu olumsuz cevabı tetikleyecek tek mantıklı ve tutarlı soru James'in \"What do you mean by that? Can’t we cite every source we find online?\" (Ne demek istiyorsun? İnternette bulduğumuz her kaynağı alıntılayamaz mıyız?) sorusudur.",
            illustrationEmoji = "💬"
        )
    )

    // --- TEST 39: 2018-2019 YDT Diyalog Tamamlama I (Sorular 2 - 11) ---
    val test39Questions: List<Grade8TestQuestion> = listOf(
        // Diyalog 1: Galileo Galilei & Astronomical Telescope (2018-YDT Soru 2)
        Grade8TestQuestion(
            id = "yks_p_t39_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 39 (2018-2019 YDT Diyalog Tamamlama I)",
            promptText = "Karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = "Jessica:\n- Why do you think Galileo Galilei is accepted as one of the most important scientists?\n\nRobert:\n- Because he invented the astronomical telescope and suggested the sun-centered Solar System.\n\nJessica:\n- ----\n\nRobert:\n- It’s really surprising that you’re questioning it. His studies started everything about the Universe!\n\n2. Complete the dialogue with the most appropriate option: (2018-YDT)",
            optionA = "Yes, I also learnt that he used improved telescopes to identify the moons of Jupiter.",
            optionB = "Doesn’t everybody know that his obsession with measurable experiments marked him as one of the founders of modern science?",
            optionC = "He did but it’s unfortunate that his conflict with the Church led to the censorship of his publications.",
            optionD = "I know all about this, but I just can’t understand why so many popular writers still mention him in their works.",
            optionE = "Maybe you can check it online before you believe what people say about him.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Robert'ın boşluktan hemen sonra verdiği \"It’s really surprising that you’re questioning it. His studies started everything about the Universe!\" cevabı, Jessica'nın Galileo'nun önemini ve popülerliğini sorguladığını gösterir. D seçeneğindeki ifade (\"I know all about this, but I just can’t understand why so many popular writers still mention him in their works.\") Robert'ın şaşkınlık dolu tepkisiyle tam olarak örtüşmektedir.",
            illustrationEmoji = "🔭"
        ),

        // Diyalog 2: Antibiotics in Food & Farmed Salmon (2018-YDT Soru 3)
        Grade8TestQuestion(
            id = "yks_p_t39_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 39 (2018-2019 YDT Diyalog Tamamlama I)",
            promptText = "Karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = "Journalist:\n- Experts warn that food industries are being threatened by a growing resistance to antibiotics.\n\nResearcher:\n- Yes, it’s becoming more serious day by day. A UK government report states that by 2050, antimicrobial resistance will cost more money than the current size of the world’s economy, leading to catastrophes in food production.\n\nJournalist:\n- ----\n\nResearcher:\n- For example, if you buy a farmed salmon today, chances are it will have eaten a greater weight of antibiotics during its life than its own body weight.\n\nJournalist:\n- So, we can say that farming practices are perfect for boosting antimicrobial resistance.\n\n3. Complete the dialogue with the most appropriate option: (2018-YDT)",
            optionA = "We know that farmers rely heavily on antibiotics. What is the reason behind their practices?",
            optionB = "What can health scientists and clinicians do to sort out the problem?",
            optionC = "Can you tell us how antimicrobial resistance affects food?",
            optionD = "Do you think food industries could collapse if resistance spreads?",
            optionE = "What else does the report warn us about?",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Araştırmacının boşluktan hemen sonra somut bir gıda örneği (çiftlik somonunun ömrü boyunca tükettiği antibiyotik miktarı) vermesi (\"For example, if you buy a farmed salmon today...\"), gazetecinin direncin gıdayı nasıl etkilediğini sorduğunu (C: \"Can you tell us how antimicrobial resistance affects food?\") gösterir.",
            illustrationEmoji = "🐟"
        ),

        // Diyalog 3: Social Media Absence & Envy (2018-YDT Soru 4)
        Grade8TestQuestion(
            id = "yks_p_t39_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 39 (2018-2019 YDT Diyalog Tamamlama I)",
            promptText = "Karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = "Eda:\n- I haven’t seen you on social media for some time. Don’t you use it any more?\n\nÇiğdem:\n- ----\n\nEda:\n- You’ve done the right thing! Experts say browsing social media sites leads to depression as it triggers a feeling of envy among users.\n\nÇiğdem:\n- That could be true, as well. But my reason is being too busy to use it these days, not because I’m jealous of others.\n\n4. Complete the dialogue with the most appropriate option: (2018-YDT)",
            optionA = "I’m afraid I’ve forgotten my password, so I can’t log in these days.",
            optionB = "Well, seeing how people are satisfied with their lives gets on my nerves.",
            optionC = "I believe it’s a waste of time and I do nothing but follow the lives of people around me.",
            optionD = "I didn’t expect you’d notice my absence, but don’t worry I’ll be back very soon.",
            optionE = "I’ve closed my account as I’ve got much more important stuff to do.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Çiğdem son repliğinde \"But my reason is being too busy to use it these days, not because I’m jealous of others.\" diyerek ayrılma gerekçesinin meşguliyeti olduğunu açıklar. E seçeneğindeki \"I’ve closed my account as I’ve got much more important stuff to do.\" (Daha önemli işlerim olduğu için hesabımı kapattım.) ifadesi hem Eda'nın tepkisini hem de Çiğdem'in gerekçesini mükemmel karşılar.",
            illustrationEmoji = "📱"
        ),

        // Diyalog 4: Morning Running & Leg Pain (2018-YDT Soru 5)
        Grade8TestQuestion(
            id = "yks_p_t39_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 39 (2018-2019 YDT Diyalog Tamamlama I)",
            promptText = "Karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = "Mert:\n- I ran a couple of kilometres this morning as usual, and I’ve got this awful pain in my leg.\n\nFatma:\n- ----\n\nMert:\n- No, I’ve been running in the mornings for the last three months, I haven’t taken a break.\n\nFatma:\n- Frequent runners often suffer pain in their legs, and nobody knows why. Maybe you should take it easy for a couple of days.\n\n5. Complete the dialogue with the most appropriate option: (2018-YDT)",
            optionA = "Do you stop for water breaks when you’re running?",
            optionB = "Do you always suffer pain after running?",
            optionC = "Do you usually run in the evenings?",
            optionD = "Was it your first time running for a while?",
            optionE = "Do you think it would help staying healthy?",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Mert'in \"No, I’ve been running in the mornings for the last three months, I haven’t taken a break.\" (Hayır, son üç aydır her sabah koşuyorum, hiç ara vermedim.) cevabı, Fatma'nın uzun bir aradan sonra ilk kez mi koştuğunu sorduğunu (D: \"Was it your first time running for a while?\") net olarak kanıtlar.",
            illustrationEmoji = "🏃"
        ),

        // Diyalog 5: David Beckham's Greatest Achievement (2019-YDT Soru 6)
        Grade8TestQuestion(
            id = "yks_p_t39_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 39 (2018-2019 YDT Diyalog Tamamlama I)",
            promptText = "Karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = "Kevin:\n- Have you heard what famous footballer David Beckham says is his greatest achievement?\n\nRichard:\n- ----\n\nKevin:\n- Actually, no. He says his greatest achievement has been always putting his family first. He even makes breakfast every day for his kids.\n\nRichard:\n- That’s really unexpected from someone like him. I always thought celebrities only cared about themselves.\n\n6. Complete the dialogue with the most appropriate option: (2019-YDT)",
            optionA = "Let me guess! He must’ve said something about his career playing for several well-known clubs.",
            optionB = "How would I know? I’ve never met a celebrity in my life!",
            optionC = "That’s easy. Celebrities always say they put their loved ones and friends first.",
            optionD = "That’s a really tricky question. He’s had such a successful career that anything could be considered great!",
            optionE = "In my opinion, the real achievement is what you do for others in your daily life.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Kevin'ın \"Actually, no. He says his greatest achievement has been always putting his family first.\" cevabından Richard'ın futbolcunun kariyeri veya oynadığı kulüpler hakkında bir tahminde bulunduğu anlaşılır. Bu nedenle A seçeneği (\"Let me guess! He must’ve said something about his career...\") doğru yanıttır.",
            illustrationEmoji = "⚽"
        ),

        // Diyalog 6: Wifi Connection & Personal Data (2019-YDT Soru 7)
        Grade8TestQuestion(
            id = "yks_p_t39_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 39 (2018-2019 YDT Diyalog Tamamlama I)",
            promptText = "Karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = "Interviewer:\n- Many people believe that our personal information is quite safe if we have no apps on our phones. How true is that?\n\nTech Expert:\n- Well, that depends. There’s new software available that can collect information about you simply by using your Wifi connection.\n\nInterviewer:\n- ----\n\nTech Expert:\n- By using this software, I can see which Wifi networks you’ve connected to before, I can predict your financial status, and I can also figure out where you live and work.\n\n7. Complete the dialogue with the most appropriate option: (2019-YDT)",
            optionA = "What do you think is safe about this software?",
            optionB = "What kind of information could you possibly learn through Wifi connection?",
            optionC = "How can I protect my personal information from this type of software?",
            optionD = "What would be the best way to detect such threats?",
            optionE = "Are there any other ways to get information about people in addition to Wifi connection?",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Teknoloji uzmanının Wifi bağlantısı üzerinden hangi ağlara bağlanıldığı, mali durum, yaşanılan ve çalışılan yer gibi nelerin öğrenilebileceğini açıklaması, muhabirin \"What kind of information could you possibly learn through Wifi connection?\" sorusunu yönelttiğini gösterir.",
            illustrationEmoji = "📶"
        ),

        // Diyalog 7: Planet in the Solar System (2019-YDT Soru 8)
        Grade8TestQuestion(
            id = "yks_p_t39_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 39 (2018-2019 YDT Diyalog Tamamlama I)",
            promptText = "Karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = "Jane:\n- Do you think there could be another planet in the Solar System other than the ones we already know?\n\nRonald:\n- Why not? But even if one exists, it must be quite distant from the Sun.\n\nJane:\n- ----\n\nRonald:\n- Oh, don’t worry. If one’s out there, they’ll find it! Science has been improving faster than we may think.\n\n8. Complete the dialogue with the most appropriate option: (2019-YDT)",
            optionA = "Astronomers are going to start analysing the movements of objects in the Solar System soon.",
            optionB = "Do you think that scientists will ever be able to find another one?",
            optionC = "I hope people will be able to travel across the universe in the future.",
            optionD = "Will people ever believe that there could be life on other planets?",
            optionE = "What if it was not that far from the Sun or our planet?",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Ronald'ın \"Oh, don’t worry. If one’s out there, they’ll find it!\" (Endişelenme. Eğer orada bir tane varsa bulurlar!) sözü, Jane'in bilim insanlarının yeni bir gezegen bulup bulamayacağını sorduğunu (B: \"Do you think that scientists will ever be able to find another one?\") ifade eder.",
            illustrationEmoji = "🪐"
        ),

        // Diyalog 8: The Return of Sherlock Holmes Title (2019-YDT Soru 9)
        Grade8TestQuestion(
            id = "yks_p_t39_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 39 (2018-2019 YDT Diyalog Tamamlama I)",
            promptText = "Karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = "Teacher:\n- Have you ever read a book by Sir Arthur Conan Doyle?\n\nStudent:\n- Yes. I’ve just finished reading The Return of Sherlock Holmes.\n\nTeacher:\n- ----\n\nStudent:\n- Because it’s the collected short-story adventures published after the Great Detective’s return from the dead.\n\n9. Complete the dialogue with the most appropriate option: (2019-YDT)",
            optionA = "Can you tell us what you really liked about the book?",
            optionB = "Why do you think the book is called so?",
            optionC = "Do you know why the first one was titled Sherlock Holmes?",
            optionD = "Why does the writer have a collection of stories?",
            optionE = "Why is Sherlock Holmes so famous in fiction?",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Öğrencinin \"Because it’s the collected short-story adventures published after the Great Detective’s return from the dead.\" (Çünkü Büyük Dedektif'in ölümden dönüşünden sonra yayımlanan kısa öykülerin derlemesidir.) açıklaması, öğretmenin kitabın neden bu isimle anıldığını sormuş olduğunu (B: \"Why do you think the book is called so?\") gösterir.",
            illustrationEmoji = "🔍"
        ),

        // Diyalog 9: Meditation Practise & Posture (2019-YDT Soru 10)
        Grade8TestQuestion(
            id = "yks_p_t39_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 39 (2018-2019 YDT Diyalog Tamamlama I)",
            promptText = "Karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = "Adam:\n- I don’t understand how meditation has become so popular and is practised everywhere from hospitals to schools.\n\nJennifer:\n- ----\n\nAdam:\n- Yeah, you’re right, all you need is a comfortable posture and wish for self-transformation and desire for others’ well-being.\n\nJennifer:\n- Of course the beneficial psychological effects can also be the reason.\n\n10. Complete the dialogue with the most appropriate option: (2019-YDT)",
            optionA = "It may be because it is derived from various branches of Buddhism.",
            optionB = "Because scientists proved that its practitioners are less prone to stress.",
            optionC = "I think it’s very easy to practise, I mean no equipment and workout is needed.",
            optionD = "You know, meditation also leads to some physiological changes in the brain.",
            optionE = "Especially three types that developed through Buddhism are very commonly practised.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Adam'ın \"Yeah, you’re right, all you need is a comfortable posture...\" onayı, Jennifer'ın meditasyonun hiçbir alet ve antrenman gerektirmeyen son derece kolay bir uygulama olduğunu öne sürmesiyle (C: \"I think it’s very easy to practise, I mean no equipment and workout is needed.\") tam uyum sağlar.",
            illustrationEmoji = "🧘"
        ),

        // Diyalog 10: Nature & Outdoor Habits (2019-YDT Soru 11)
        Grade8TestQuestion(
            id = "yks_p_t39_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 39 (2018-2019 YDT Diyalog Tamamlama I)",
            promptText = "Karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = "Reporter:\n- So, you say we should spend less time in places like cubicles, cars, and soft armchairs.\n\nPhysician:\n- Exactly! We’re programmed to thrive in nature. Spending time outside boosts our mood and makes us feel calmer.\n\nReporter:\n- ----\n\nPhysician:\n- Just simple things like enjoying your drinks or meals outside or doing some workouts outdoors.\n\n11. Complete the dialogue with the most appropriate option: (2019-YDT)",
            optionA = "How can we convince people who don’t like outdoor activities?",
            optionB = "Do you agree that outdoor activities in big cities are very expensive?",
            optionC = "What would you suggest for those who don’t know where to start?",
            optionD = "Outdoor activities should be preferred when it is warm, aren’t they?",
            optionE = "Is there good evidence that shows the benefits of spending time in nature?",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Hekimin boşluktan sonra \"Just simple things like enjoying your drinks or meals outside or doing some workouts outdoors.\" (Sadece yemeğinizi dışarıda yemek veya dışarıda egzersiz yapmak gibi basit şeyler...) önerisinde bulunması, muhabirin nereden başlayacağını bilmeyenler için ne tavsiye ettiğini sormuş olduğunu (C: \"What would you suggest for those who don’t know where to start?\") kanıtlar.",
            illustrationEmoji = "🌳"
        )
    )
}
