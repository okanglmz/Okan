package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch10 contains Batch 10 of official YKS/YDT past exam questions (Questions 271 to 300)
 * formatted into 3 tests of exactly 10 questions each:
 * - Test 28: Questions 271 - 280 (2019 YDT Paragraflar: Mini İnsan Beyinleri, Derin Deniz Araçları Alvin & Pisces, İyi Öğretmen Nitelikleri, Ergoterapi / İş Uğraşı Terapisi)
 * - Test 29: Questions 281 - 290 (2019 & 2020 YDT Paragraflar: Ergoterapi, Bisiklet Tarihi, Dillerin Evrimi & Anlam Değişimi, Kara Delikler)
 * - Test 30: Questions 291 - 300 (2020 - 2022 YDT Paragraflar: Kara Delikler, Modern Astronomi & Bilgisayar Simülasyonu, Arı Sinek Kuşu, El Yazısı Mektuplar & Dear Stranger)
 */
object YksPastExamsBatch10 {

    private const val READING_PROMPT = "Aşağıdaki parçaya göre soruyu cevaplayınız."

    // --- TEST 28: Okuma Parçaları I (Sorular 271 - 280) ---
    val test28Questions: List<Grade8TestQuestion> = listOf(
        // Paragraf 1: Mini İnsan Beyinleri (2019-YDT Q19-21)
        Grade8TestQuestion(
            id = "yks_p_t28_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 28 (2019 YDT Paragraf I)",
            promptText = READING_PROMPT,
            questionText = "Functioning mini human brains grown in a lab could help cure Parkinson’s. It may sound incredible, yet the created blobs may help researchers defeat Parkinson’s disease and other age-related brain conditions. The mini brain is an organoid grown from stem cells to imitate the human midbrain, the ‘information superhighway’ of the brain that controls hearing, vision and movement. Other researchers have successfully grown brain tissue in a lab, but a team made up of researchers from A Star Genome Institute of Singapore, the Duke-NUS Medical School and the National Neuroscience Institute say theirs is the first to contain neuromelanin, a dark pigment found within the human brain that is closely linked to the development of Parkinson’s disease. It also contains specialised neurons that produce dopamine, a neurotransmitter involved with motor control as low levels of dopamine lead to slowed reactions and disorders like Parkinson’s. Shawn Je, the lead researcher of the team, says that their mini-brain organoids mimic human midbrain development and that now they can really test how these mini brains react to drugs before trying them on patients.\n\n19. It is clearly stated in the passage that the mini human brain created by the team of researchers ----. (2019-YDT)",
            optionA = "is not the first brain tissue grown in a lab",
            optionB = "cannot respond to drugs as quickly as a real brain does",
            optionC = "was created to observe the side-effects of Parkinson's drugs",
            optionD = "has neurons that are unable to produce any dopamine",
            optionE = "does not fully mimic the features of the human midbrain",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Parçada 'Other researchers have successfully grown brain tissue in a lab, but a team... say theirs is the first to contain neuromelanin' denilerek daha önce de laboratuvarda beyin dokusu üretildiği, dolayısıyla bu ekibin ürettiğinin ilk laboratuvar beyin dokusu olmadığı ('is not the first brain tissue grown in a lab') açıkça ifade edilmektedir.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "yks_p_t28_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 28 (2019 YDT Paragraf I)",
            promptText = READING_PROMPT,
            questionText = "[Mini Human Brains & Parkinson's]\n\n20. One can understand from the passage that Parkinson's disease ----. (2019-YDT)",
            optionA = "can be treated by using stem cells to grow brain tissue",
            optionB = "can cause damage to the information highway of the brain",
            optionC = "has a connection with the amount of dopamine in the brain",
            optionD = "might be cured without the need for any drug trial",
            optionE = "cannot be defeated completely unless stem cells are used",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada 'low levels of dopamine lead to slowed reactions and disorders like Parkinson’s' ifadesi geçmektedir. Dolayısıyla Parkinson hastalığının beyindeki dopamin seviyesiyle/miktarıyla doğrudan bir bağlantısı ('connection with the amount of dopamine in the brain') bulunmaktadır.",
            illustrationEmoji = "🔬"
        ),
        Grade8TestQuestion(
            id = "yks_p_t28_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 28 (2019 YDT Paragraf I)",
            promptText = READING_PROMPT,
            questionText = "[Mini Human Brains & Parkinson's]\n\n21. Which could be the best title for the passage? (2019-YDT)",
            optionA = "The Functions of the Human Midbrain",
            optionB = "Lab-Grown Mini Brains",
            optionC = "The Causes of Parkinson's Disease",
            optionD = "The Marvels of Stem-Cell Research",
            optionE = "Neurotransmitters and the Brain",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçanın genelinde laboratuvar ortamında üretilen mini insan beyinleri (organoidler), bunların özellikleri ve hastalık araştırmalarındaki önemi işlendiği için en uygun başlık 'Lab-Grown Mini Brains' (Laboratuvarda Üretilen Mini Beyinler) seçeneğidir.",
            illustrationEmoji = "🧪"
        ),

        // Paragraf 2: Derin Deniz Araçları Alvin & Pisces (2019-YDT Q22-24)
        Grade8TestQuestion(
            id = "yks_p_t28_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 28 (2019 YDT Paragraf I)",
            promptText = READING_PROMPT,
            questionText = "Today the best-known deep-sea submersible is the Alvin, operated by the Woods Hole Oceanographic Institution. It is named for Allyn Vine, a physical oceanographer who was a key figure in getting the institution into submersible research. Alvin made its first dive in 1964 and since then has completed nearly 5,000 dives, while its equipment has been upgraded repeatedly. More than 12,000 scientists have used Alvin to observe the deep oceans. Another well-known deep-sea vehicle is Pisces, operated by the University of Hawaii. The submersible dives to depths of 2,000 metres and can carry a pilot and two observers. Pisces had an exciting adventure off Ireland in 1973. It had just completed laying a telephone cable when an accident caused it to sink to the sea floor, 480 metres down. A team of engineers and divers from the US, the UK, and Canada worked together for 76 hours to rescue the two pilots. The men inside were within about two hours of using up all their breathable air when they were brought to the surface. It was the deepest ocean rescue in history.\n\n22. It is clearly stated in the passage that Alvin ----. (2019-YDT)",
            optionA = "can carry more people than Pisces",
            optionB = "was originally named after an ocean institute",
            optionC = "was created to save submersibles like Pisces",
            optionD = "has been renovated many times since 1964",
            optionE = "has dived deeper into the ocean than Pisces",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Parçada 'Alvin made its first dive in 1964 and since then has completed nearly 5,000 dives, while its equipment has been upgraded repeatedly' cümlesi 'has been renovated many times since 1964' (1964'ten beri defalarca yenilenmiştir) seçeneğiyle doğrudan örtüşür.",
            illustrationEmoji = "🌊"
        ),
        Grade8TestQuestion(
            id = "yks_p_t28_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 28 (2019 YDT Paragraf I)",
            promptText = READING_PROMPT,
            questionText = "[Deep-Sea Submersibles: Alvin & Pisces]\n\n23. According to the passage, the rescue operation for Pisces ----. (2019-YDT)",
            optionA = "was an international effort to save two people",
            optionB = "proved that deep-sea submersibles are not completely safe",
            optionC = "was conducted by the pilots of Alvin",
            optionD = "showed that deep-sea submersibles could stay under water longer",
            optionE = "was started by the University of Hawaii",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Metinde 'A team of engineers and divers from the US, the UK, and Canada worked together for 76 hours to rescue the two pilots' denilmektedir. ABD, İngiltere ve Kanada'dan ekiplerin birlikte çalışması iki kişiyi kurtarmak için uluslararası bir çabayı ('international effort to save two people') ifade eder.",
            illustrationEmoji = "🚢"
        ),
        Grade8TestQuestion(
            id = "yks_p_t28_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 28 (2019 YDT Paragraf I)",
            promptText = READING_PROMPT,
            questionText = "[Deep-Sea Submersibles: Alvin & Pisces]\n\n24. Which of the following is true about Pisces? (2019-YDT)",
            optionA = "It has brought more than 12,000 scientists to the deep sea.",
            optionB = "It was originally built to rescue trapped submersibles.",
            optionC = "It was used to lay a telephone cable off Ireland.",
            optionD = "It can stay under water for a total of 76 hours.",
            optionE = "It completed its 5,000th dive off the coast of Ireland.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada Pisces ile ilgili: 'Pisces had an exciting adventure off Ireland in 1973. It had just completed laying a telephone cable when an accident caused it to sink...' bilgisi yer almaktadır. Dolayısıyla İrlanda açıklarında telefon kablosu döşemek için kullanılmıştır.",
            illustrationEmoji = "⚓"
        ),

        // Paragraf 3: İyi Öğretmen Nitelikleri (2019-YDT Q25-27)
        Grade8TestQuestion(
            id = "yks_p_t28_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 28 (2019 YDT Paragraf I)",
            promptText = READING_PROMPT,
            questionText = "When asked what makes a good teacher, most people describe the teachers they liked as loving, caring, and good at explaining things. However, when school heads are asked about it, they state that a good teacher should know and love his or her subject, believe that all children are capable of learning, have a willingness to adopt different teaching methods, and be interested in finding more effective ways of teaching. These qualities cannot be taught in training programmes. Therefore, teacher candidates should already possess these qualities before beginning their studies. If they don’t, all the training in the world will not make them good teachers. That is why teacher preparation institutions should focus on selecting applicants carefully and admit only candidates who show the potential to be good teachers. To be able to identify the most suitable applicants, some institutions rely on interviews, which are aimed at evaluating whether the applicant has the desire to become a teacher and is open to change. These interviews are recorded, and reviewed by a panel, and only the applicants who pass the interview are accepted to teacher training programmes.\n\n25. It is understood from the passage that being a good teacher ----. (2019-YDT)",
            optionA = "can only be evaluated after a few years of teaching",
            optionB = "is mostly about how you adopt and use new technologies in the classroom",
            optionC = "requires candidates to have certain inherent qualities",
            optionD = "can be ensured by training programmes if they are effective enough",
            optionE = "is not possible without having good grades in high school",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada 'These qualities cannot be taught in training programmes. Therefore, teacher candidates should already possess these qualities before beginning their studies' denilerek iyi bir öğretmen olmanın adayların doğuştan veya önceden sahip olduğu içsel nitelikleri ('inherent qualities') gerektirdiği vurgulanmıştır.",
            illustrationEmoji = "👩‍🏫"
        ),
        Grade8TestQuestion(
            id = "yks_p_t28_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 28 (2019 YDT Paragraf I)",
            promptText = READING_PROMPT,
            questionText = "[Qualities of Good Teachers]\n\n26. One can understand from the passage that teacher candidates ----. (2019-YDT)",
            optionA = "who do not possess the necessary qualities cannot be accepted to any institution",
            optionB = "are subjected to the same training programme to develop their teaching skills",
            optionC = "are all expected to be technologically competent before their studies",
            optionD = "are evaluated through interviews at some institutions to find out if they are suitable",
            optionE = "have to record a video of themselves teaching to be accepted to training programmes",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Parçada 'some institutions rely on interviews, which are aimed at evaluating whether the applicant has the desire to become a teacher and is open to change' denmektedir. Yani bazı kurumlarda uygun olup olmadıklarını anlamak amacıyla mülakatlarla değerlendirilirler.",
            illustrationEmoji = "📋"
        ),
        Grade8TestQuestion(
            id = "yks_p_t28_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 28 (2019 YDT Paragraf I)",
            promptText = READING_PROMPT,
            questionText = "[Qualities of Good Teachers]\n\n27. The author of the passage states that ----. (2019-YDT)",
            optionA = "people and school heads have different opinions about what makes a good teacher",
            optionB = "teacher preparation institutions cannot identify the right candidates without interviews",
            optionC = "school heads do not attach enough importance to the education of teacher candidates",
            optionD = "people tend to think that loving their subject is the most important quality a teacher should have",
            optionE = "training programmes should teach candidates how to be caring and loving",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Metnin ilk iki cümlesinde insanların genel olarak sevgi dolu ve iyi açıklayıcı öğretmenleri saydığı, okul yöneticilerinin ise alanını sevme ve tüm öğrencilerin öğrenebileceğine inanma gibi farklı kriterler öne sürdüğü belirtilmektedir. Bu nedenle 'people and school heads have different opinions' seçeneği doğrudur.",
            illustrationEmoji = "💡"
        ),

        // Paragraf 4 (Kısım 1): Ergoterapi / İş Uğraşı Terapisi (2019-YDT Q28)
        Grade8TestQuestion(
            id = "yks_p_t28_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 28 (2019 YDT Paragraf I)",
            promptText = READING_PROMPT,
            questionText = "Occupational therapy is a profession that helps people who have physical or mental health problems live meaningful lives. The word ‘occupation’ comes from the Latin word occupare, which means ‘to take hold of something’. So, occupational therapists help people take hold of, or take charge of, their lives. Occupational therapy began during World War I when injured soldiers needed to learn new skills so that they could participate in the workforce. In addition to this, soldiers suffering from mental problems such as anxiety and depression were found to benefit from doing craftwork like weaving, pottery, and basket making. Over the years, the profession has grown and changed. Today, occupational therapists work with people of all ages who have diverse conditions. In a typical day, an occupational therapist might help an elderly person recovering from a stroke learn how to dress herself, assist a child with autism in developing fine motor skills so that he can write, or help a person who has lost a limb in an accident learn how to use a prosthetic arm. Occupational therapy is a rewarding profession because it helps people achieve independence.\n\n28. It is clearly stated in the passage that occupational therapy ----. (2019-YDT)",
            optionA = "helps people with disabilities recover from their physical problems completely",
            optionB = "was initially developed to help people suffering from mental conditions",
            optionC = "was first practised to support disabled soldiers in finding employment",
            optionD = "focused more on elderly people and children with autism during World War I",
            optionE = "is not preferred as much as other professions due to its challenging nature",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada 'Occupational therapy began during World War I when injured soldiers needed to learn new skills so that they could participate in the workforce' denmektedir. Yaralı askerlerin iş gücüne katılarak istihdam edilebilmelerini sağlamak amacıyla başladığı açıkça ifade edilmiştir.",
            illustrationEmoji = "🩺"
        )
    )

    // --- TEST 29: Okuma Parçaları II (Sorular 281 - 290) ---
    val test29Questions: List<Grade8TestQuestion> = listOf(
        // Paragraf 4 (Devamı): Ergoterapi Q29-30
        Grade8TestQuestion(
            id = "yks_p_t29_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 29 (2019-2020 YDT Paragraf II)",
            promptText = READING_PROMPT,
            questionText = "[Occupational Therapy: History & Practice]\n\n29. According to the passage, craftwork was used during World War I to ----. (2019-YDT)",
            optionA = "assist soldiers with psychological disorders",
            optionB = "help soldiers with physical injuries become productive",
            optionC = "help soldiers discover and develop their hidden artistic skills",
            optionD = "cure soldiers suffering from fatal diseases",
            optionE = "train soldiers to become occupational therapists",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Parçada 'soldiers suffering from mental problems such as anxiety and depression were found to benefit from doing craftwork like weaving, pottery, and basket making' denilmektedir. Yani el sanatları, psikolojik sorunları (anksiyete, depresyon) olan askerlere yardımcı olmak için kullanılmıştır.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "yks_p_t29_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 29 (2019-2020 YDT Paragraf II)",
            promptText = READING_PROMPT,
            questionText = "[Occupational Therapy: History & Practice]\n\n30. One can understand from the passage that occupational therapists today ----. (2019-YDT)",
            optionA = "are responsible for taking care of individuals with physical and mental problems",
            optionB = "provide help only to patients who have completely lost their motor skills",
            optionC = "focus more on individuals who are on the road to recovery from severe injuries",
            optionD = "perform different tasks to enable patients to lead self-sufficient lives",
            optionE = "are unable to help older people as much as young patients",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Parçada ergoterapistlerin felç sonrası giyinme, otizmli çocuğun yazması, protez uzuv kullanımı gibi çeşitli görevler yaparak insanların bağımsız ve kendi kendine yetebilen bir hayat sürmelerine ('helps people achieve independence / live meaningful lives') yardımcı oldukları anlatılmaktadır.",
            illustrationEmoji = "🤝"
        ),

        // Paragraf 5: Bisikletin Tarihi (2020-YDT Q31-33)
        Grade8TestQuestion(
            id = "yks_p_t29_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 29 (2019-2020 YDT Paragraf II)",
            promptText = READING_PROMPT,
            questionText = "The history of the bicycle is a story of continuous innovation. It began with the German inventor Baron Karl von Drais, who invented a two-wheeled, wooden machine called the ‘Laufmaschine’ (running machine) in 1817. This machine had no pedals; riders pushed their feet against the ground to propel themselves. In the 1860s, Pierre Michaux and his son Ernest added pedals to the front wheel, creating the ‘velocipede’ or ‘boneshaker’, so called because its wooden wheels and iron frame made for a very bumpy ride. However, it was the ‘high wheeler’, or ‘penny-farthing’, introduced in the 1870s, that became the first machine to be commonly called a bicycle. It featured a huge front wheel and a much smaller rear wheel. While it was capable of great speeds, it was also dangerous because riders sat high off the ground, making them vulnerable to falling forward over the handlebars. In the 1880s, John Kemp Starley introduced the ‘safety bicycle’, which had equal-sized wheels and a chain-driven rear wheel. This design revolutionised cycling, making it accessible to men, women, and children of all social classes.\n\n31. It is clearly stated in the passage that the Laufmaschine ----. (2020-YDT)",
            optionA = "was invented by the French inventor Pierre Michaux",
            optionB = "had iron wheels that caused a very bumpy ride",
            optionC = "required the rider to use pedals attached to the front wheel",
            optionD = "did not have pedals and was moved by pushing with the feet",
            optionE = "had a huge front wheel and a small back wheel",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Parçada 'This machine had no pedals; riders pushed their feet against the ground to propel themselves' denmektedir. Pedalları yoktu ve ayaklarla yere basıp itilerek sürülüyordu.",
            illustrationEmoji = "🚲"
        ),
        Grade8TestQuestion(
            id = "yks_p_t29_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 29 (2019-2020 YDT Paragraf II)",
            promptText = READING_PROMPT,
            questionText = "[History of the Bicycle]\n\n32. One can understand from the passage that the penny-farthing was ----. (2020-YDT)",
            optionA = "popular among women and children because of its safety",
            optionB = "risky to ride despite being able to reach high speeds",
            optionC = "slower than the velocipede due to its heavy iron frame",
            optionD = "the first bicycle to have equal-sized wheels and a chain drive",
            optionE = "designed by John Kemp Starley to replace the safety bicycle",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'While it was capable of great speeds, it was also dangerous because riders sat high off the ground, making them vulnerable to falling forward' denmiştir. Yüksek hızlara ulaşabilmesine rağmen tehlikeli/riskli bir sürüşe sahipti.",
            illustrationEmoji = "⚠️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t29_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 29 (2019-2020 YDT Paragraf II)",
            promptText = READING_PROMPT,
            questionText = "[History of the Bicycle]\n\n33. According to the passage, the safety bicycle was significant because ----. (2020-YDT)",
            optionA = "it eliminated the need for pedals completely",
            optionB = "it was made of lightweight wooden materials",
            optionC = "it allowed a wider variety of people to cycle comfortably",
            optionD = "it was the fastest bicycle ever invented in the 19th century",
            optionE = "it used a front-wheel chain mechanism instead of rear-wheel",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Metnin son cümlesinde 'This design revolutionised cycling, making it accessible to men, women, and children of all social classes' denilerek kadın, erkek ve çocuk dahil toplumun çok daha geniş ve çeşitli kesimlerinin bisiklet kullanmasını sağladığı belirtilmiştir.",
            illustrationEmoji = "🌟"
        ),

        // Paragraf 6: Dilin Evrimi, Kelime Dağarcığı ve Anlam Değişimi (2020-YDT Q34-36)
        Grade8TestQuestion(
            id = "yks_p_t29_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 29 (2019-2020 YDT Paragraf II)",
            promptText = READING_PROMPT,
            questionText = "Language is not a fixed, unchanging system; it evolves continuously to meet the communicative needs of its speakers. One of the most obvious ways in which languages change is through the acquisition of new words. As technology advances, societies evolve, and cultures interact, new concepts and objects emerge that require names. In some cases, speakers create entirely new words, a process known as coinage. In other cases, they borrow words from other languages. English, for instance, has borrowed thousands of words throughout its history, from French, Latin, Greek, and Arabic, among others. However, words do not only enter a language; existing words can also change their meanings over time. A word might broaden its meaning to apply to more things, or narrow its meaning to refer to a more specific concept. For example, the English word ‘meat’ once meant food of any kind, but today it refers specifically to animal flesh. This dynamic nature of language ensures that it remains a living, functional tool for human expression.\n\n34. It is stated in the passage that languages change primarily because ----. (2020-YDT)",
            optionA = "old words become completely obsolete and forgotten",
            optionB = "people need new ways to communicate new concepts and realities",
            optionC = "speakers want to borrow prestigious words from foreign languages",
            optionD = "grammar rules are simplified by younger generations",
            optionE = "written language differs greatly from spoken language",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'it evolves continuously to meet the communicative needs of its speakers. As technology advances, societies evolve, and cultures interact, new concepts and objects emerge that require names' denmektedir. Diller temel olarak konuşucuların yeni kavram ve gerçeklikleri ifade etme ihtiyaçlarını karşılamak için değişir.",
            illustrationEmoji = "🗣️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t29_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 29 (2019-2020 YDT Paragraf II)",
            promptText = READING_PROMPT,
            questionText = "[Language Evolution & Meaning]\n\n35. The author mentions the word ‘meat’ in order to ----. (2020-YDT)",
            optionA = "illustrate how a word can narrow its meaning over time",
            optionB = "demonstrate that English has borrowed many culinary terms",
            optionC = "prove that English vocabulary was richer in the past",
            optionD = "explain how new words are coined in modern times",
            optionE = "show that language change causes communication breakdowns",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Metinde bir kelimenin anlamını daraltması ('narrow its meaning to refer to a more specific concept') açıklandıktan hemen sonra 'meat' kelimesinin eskiden her türlü yiyecek anlamına gelirken günümüzde sadece hayvan etini karşıladığı örneği verilmiştir.",
            illustrationEmoji = "🥩"
        ),
        Grade8TestQuestion(
            id = "yks_p_t29_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 29 (2019-2020 YDT Paragraf II)",
            promptText = READING_PROMPT,
            questionText = "[Language Evolution & Meaning]\n\n36. Which of the following can be inferred from the passage? (2020-YDT)",
            optionA = "Borrowing words from other languages is harmful to the purity of a language.",
            optionB = "A language that ceases to create or adapt words will become dead or non-functional.",
            optionC = "Coinage is the most frequent way that new words enter modern English.",
            optionD = "Most words in English have broader meanings today than in the past.",
            optionE = "Cultural interaction has little effect on the vocabulary of a language.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçanın sonunda 'This dynamic nature of language ensures that it remains a living, functional tool for human expression' ifadesi yer almaktadır. Buradan hareketle, değişmeyen ve yeni kelimeler üretip uyarlamayan bir dilin yaşayan ve işlevsel bir araç olamayacağı çıkarılır.",
            illustrationEmoji = "📚"
        ),

        // Paragraf 7 (Kısım 1): Kara Delikler (2020-YDT Q37-38)
        Grade8TestQuestion(
            id = "yks_p_t29_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 29 (2019-2020 YDT Paragraf II)",
            promptText = READING_PROMPT,
            questionText = "A black hole is a region of spacetime where gravity is so strong that nothing—no particles or even light—can escape from it. The theory of general relativity predicts that a sufficiently compact mass can deform spacetime to form a black hole. The boundary of the region from which no escape is possible is called the event horizon. Although the event horizon has an enormous effect on the fate and circumstances of an object crossing it, no locally detectable features appear to be observed. In many ways, a black hole acts like an ideal black body, as it reflects no light. Moreover, quantum field theory in curved spacetime predicts that event horizons emit Hawking radiation, with the same spectrum as a black body of a temperature inversely proportional to its mass. This temperature is of the order of billionths of a kelvin for black holes of stellar mass, making it essentially impossible to observe directly. Objects whose gravitational fields are too strong for light to escape were first considered in the 18th century by John Michell and Pierre-Simon Laplace.\n\n37. It is clearly stated in the passage that at the event horizon of a black hole, ----. (2020-YDT)",
            optionA = "gravity is weak enough for light particles to escape easily",
            optionB = "there is a distinct physical boundary that can be touched",
            optionC = "it is impossible for anything, including light, to escape",
            optionD = "Hawking radiation reaches millions of degrees kelvin",
            optionE = "spacetime returns to its normal flat shape",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Metinde 'The boundary of the region from which no escape is possible is called the event horizon' ve 'gravity is so strong that nothing—no particles or even light—can escape from it' denilmektedir. Yani olay ufkundan ışık dahil hiçbir şeyin kaçması mümkün değildir.",
            illustrationEmoji = "🕳️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t29_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 29 (2019-2020 YDT Paragraf II)",
            promptText = READING_PROMPT,
            questionText = "[Black Holes & Spacetime]\n\n38. According to the passage, Hawking radiation ----. (2020-YDT)",
            optionA = "makes stellar mass black holes easily visible to optical telescopes",
            optionB = "was first proposed by John Michell and Pierre-Simon Laplace",
            optionC = "causes black holes to absorb more light from surrounding stars",
            optionD = "has a temperature that is inversely related to the mass of the black hole",
            optionE = "completely stops objects from falling into the event horizon",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Parçada 'event horizons emit Hawking radiation, with the same spectrum as a black body of a temperature inversely proportional to its mass' denilmektedir. 'Inversely proportional to its mass' ifadesi 'inversely related to the mass' (kütlesiyle ters orantılı) ile eş anlamlıdır.",
            illustrationEmoji = "🌌"
        )
    )

    // --- TEST 30: Okuma Parçaları III (Sorular 291 - 300) ---
    val test30Questions: List<Grade8TestQuestion> = listOf(
        // Paragraf 7 (Devamı): Kara Delikler Q39
        Grade8TestQuestion(
            id = "yks_p_t30_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 30 (2020-2022 YDT Paragraf III)",
            promptText = READING_PROMPT,
            questionText = "[Black Holes & Spacetime]\n\n39. One can understand from the passage that the concept of black holes ----. (2020-YDT)",
            optionA = "was initially conceived in the 18th century before modern relativity theory",
            optionB = "was disproved by Einstein's theory of general relativity",
            optionC = "was only accepted after Hawking radiation was directly photographed",
            optionD = "is based on the idea that light travels faster inside the event horizon",
            optionE = "was rejected by John Michell and Pierre-Simon Laplace",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Metnin son cümlesinde: 'Objects whose gravitational fields are too strong for light to escape were first considered in the 18th century by John Michell and Pierre-Simon Laplace' denilmektedir. Yani kara delik fikrinin temelleri modern genel görelilikten çok önce, 18. yüzyılda atılmıştır.",
            illustrationEmoji = "🔭"
        ),

        // Paragraf 8: Modern Astronomi & Bilgisayar Simülasyonu (2021-YDT Q40-42)
        Grade8TestQuestion(
            id = "yks_p_t30_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 30 (2020-2022 YDT Paragraf III)",
            promptText = READING_PROMPT,
            questionText = "For centuries, astronomers were limited to observing the night sky through optical telescopes, recording only what visible light revealed about distant celestial objects. In the 20th century, however, astronomy was transformed by the development of instruments that could detect radio waves, X-rays, gamma rays, and infrared radiation. These non-optical windows on the universe revealed previously unimaginable phenomena, such as pulsars, quasars, and the cosmic microwave background radiation left over from the Big Bang. Today, another revolution is taking place with the help of supercomputers. Modern astronomers no longer just observe; they create virtual universes inside computers. By entering physical laws and initial conditions into complex simulation models, scientists can watch galaxies form, collide, and evolve over billions of simulated years in just a few days. These simulations allow astrophysicists to test theoretical models against actual observations, helping them determine whether their understanding of gravity, dark matter, and cosmic evolution is accurate.\n\n40. It is stated in the passage that 20th-century astronomy differed from earlier astronomy because ----. (2021-YDT)",
            optionA = "astronomers stopped using optical telescopes altogether",
            optionB = "new devices enabled scientists to detect invisible wavelengths of radiation",
            optionC = "astronomers were able to travel to distant galaxies using spacecraft",
            optionD = "computer simulations replaced physical observation of the night sky",
            optionE = "scientists proved that the Big Bang theory was incorrect",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 20. yüzyılda geliştirilen aygıtların radyo dalgaları, X-ışınları, gama ışınları ve kızılötesi gibi görünmeyen radyasyon dalga boylarını tespit edebildiği ('instruments that could detect radio waves, X-rays...') açıkça belirtilmiştir.",
            illustrationEmoji = "📡"
        ),
        Grade8TestQuestion(
            id = "yks_p_t30_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 30 (2020-2022 YDT Paragraf III)",
            promptText = READING_PROMPT,
            questionText = "[Modern Astronomy & Computer Simulations]\n\n41. According to the passage, computer simulations allow modern astronomers to ----. (2021-YDT)",
            optionA = "compress billions of years of cosmic evolution into a matter of days",
            optionB = "eliminate the necessity of building new ground-based telescopes",
            optionC = "communicate with hypothetical intelligent life in other galaxies",
            optionD = "change the fundamental laws of physics governing the universe",
            optionE = "prevent catastrophic collisions between colliding galaxies",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Metinde 'scientists can watch galaxies form, collide, and evolve over billions of simulated years in just a few days' denmektedir. Bilgisayar simülasyonları milyarlarca yıllık kozmik süreçleri birkaç günlük süreye sıkıştırmaktadır.",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "yks_p_t30_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 30 (2020-2022 YDT Paragraf III)",
            promptText = READING_PROMPT,
            questionText = "[Modern Astronomy & Computer Simulations]\n\n42. The main purpose of the passage is to ----. (2021-YDT)",
            optionA = "criticise astronomers for relying too heavily on computer simulations",
            optionB = "explain how optical telescopes were invented in the Renaissance",
            optionC = "trace the technological evolution of astronomical observation and research",
            optionD = "demonstrate that dark matter does not actually exist in the universe",
            optionE = "compare the effectiveness of radio telescopes with infrared sensors",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçanın bütünü, optik teleskoplardan radyo/X-ışını algılayıcılarına ve son olarak süper bilgisayar simülasyonlarına uzanan astronomi araştırmalarındaki teknolojik gelişimi ve evrimi anlatmaktadır.",
            illustrationEmoji = "🌠"
        ),

        // Paragraf 9: Dünyanın En Küçük Kuşu - Arı Sinek Kuşu (2021-YDT Q43-45)
        Grade8TestQuestion(
            id = "yks_p_t30_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 30 (2020-2022 YDT Paragraf III)",
            promptText = READING_PROMPT,
            questionText = "Weighing less than a two-cent coin and measuring only about 5 to 6 centimetres from beak to tail, the bee hummingbird (Mellisuga helenae) of Cuba is the smallest living bird in the world. Despite its miniature size, it possesses remarkable biological capabilities. Its wings can beat up to 80 times per second during normal flight, and up to 200 times per second during courtship displays, producing an audible hum that gives the bird its name. To fuel such rapid movement, the bee hummingbird has an exceptionally high metabolic rate. It consumes up to half its body weight in nectar and small insects every day, visiting up to 1,500 flowers in a single day. However, this high metabolism comes at a cost: without food, the bird would quickly starve. To survive the night when it cannot forage, the bee hummingbird enters a state called torpor, during which its body temperature drops significantly and its heart rate slows from hundreds of beats per minute to almost a crawl, allowing it to conserve precious energy.\n\n43. It is clearly stated in the passage that the bee hummingbird ----. (2021-YDT)",
            optionA = "feeds exclusively on large insects found in Cuba",
            optionB = "holds the record for being the world's smallest living bird",
            optionC = "has a slower metabolism than most other bird species",
            optionD = "can fly throughout the night without needing rest",
            optionE = "beats its wings faster during normal flight than during courtship",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçanın açılış cümlesinde 'the bee hummingbird (Mellisuga helenae) of Cuba is the smallest living bird in the world' denmektedir. Dünyanın yaşayan en küçük kuşu olma rekoruna sahiptir.",
            illustrationEmoji = "🐦"
        ),
        Grade8TestQuestion(
            id = "yks_p_t30_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 30 (2020-2022 YDT Paragraf III)",
            promptText = READING_PROMPT,
            questionText = "[The Bee Hummingbird of Cuba]\n\n44. One can understand from the passage that the state of torpor ----. (2021-YDT)",
            optionA = "is an energy-saving mechanism that helps the bird survive when not feeding",
            optionB = "causes the bird's heart rate to increase dangerously during cold nights",
            optionC = "occurs when the bird eats too much nectar from tropical flowers",
            optionD = "is used by male hummingbirds exclusively to attract female partners",
            optionE = "makes the hummingbird vulnerable because it cannot maintain body heat",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Metinde 'To survive the night when it cannot forage, the bee hummingbird enters a state called torpor... allowing it to conserve precious energy' denilmektedir. Torpor durumu beslenemediği gece saatlerinde kuşun değerli enerjisini koruyarak hayatta kalmasını sağlayan fizyolojik bir mekanizmadır.",
            illustrationEmoji = "🌙"
        ),
        Grade8TestQuestion(
            id = "yks_p_t30_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 30 (2020-2022 YDT Paragraf III)",
            promptText = READING_PROMPT,
            questionText = "[The Bee Hummingbird of Cuba]\n\n45. According to the passage, the bee hummingbird's name is derived from ----. (2021-YDT)",
            optionA = "its black and yellow striped appearance",
            optionB = "the fact that it only feeds on honey made by bees",
            optionC = "the buzzing sound generated by the extremely fast flapping of its wings",
            optionD = "its collaborative relationship with Cuban honeybees",
            optionE = "the tiny size of its nest, which resembles a honeycomb",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Parçada 'Its wings can beat up to 80 times per second... producing an audible hum that gives the bird its name' denmektedir. Kanatlarının olağanüstü hızda çırpılması sonucu ortaya çıkan uğultu/vızıltı sesi kuşa adını vermiştir.",
            illustrationEmoji = "🐝"
        ),

        // Paragraf 10: El Yazısı Mektuplar ve Dear Stranger Projesi (2022-YDT Q46-48)
        Grade8TestQuestion(
            id = "yks_p_t30_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 30 (2020-2022 YDT Paragraf III)",
            promptText = READING_PROMPT,
            questionText = "In an age dominated by instantaneous messaging apps, emails, and fleeting social media updates, the traditional handwritten letter has become something of a rarity. Yet, psychological research suggests that writing by hand and receiving physical mail offer emotional and cognitive benefits that digital communication struggles to replicate. When a person sits down to write a letter, the deliberate slowness of handwriting encourages deeper self-reflection and more thoughtful choice of words. Moreover, receiving a physical letter—holding paper that another person touched and spent time crafting—creates a unique sense of intimacy and human connection. Recognizing these psychological benefits, several organizations around the world have launched letter-writing campaigns, such as the ‘Dear Stranger’ project. In this initiative, participants write heartfelt, anonymous letters about their hopes, anxieties, and daily lives to a complete stranger, who then writes back. During periods of widespread isolation, such as recent health crises, these projects provided participants with a profound sense of shared humanity and emotional comfort.\n\n46. It is pointed out in the passage that handwriting a letter ----. (2022-YDT)",
            optionA = "has been proven to be faster than typing an email on a smartphone",
            optionB = "stimulates introspection and more considered verbal expression",
            optionC = "is only beneficial if the writer and the recipient know each other intimately",
            optionD = "requires formal grammatical training that few young people possess",
            optionE = "is rapidly replacing digital messaging in corporate offices",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Parçada 'the deliberate slowness of handwriting encourages deeper self-reflection and more thoughtful choice of words' denilmektedir. Bu ifade derin bir iç gözlemi ('introspection') ve daha özenli kelime/ifade seçimini ('more considered verbal expression') doğrudan karşılar.",
            illustrationEmoji = "✍️"
        ),
        Grade8TestQuestion(
            id = "yks_p_t30_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 30 (2020-2022 YDT Paragraf III)",
            promptText = READING_PROMPT,
            questionText = "[Letter Writing & Dear Stranger Project]\n\n47. According to the passage, receiving a physical handwritten letter is unique because ----. (2022-YDT)",
            optionA = "it contains confidential information that cannot be transmitted online",
            optionB = "it provides a tangible, personal connection that digital texts lack",
            optionC = "it takes several weeks to arrive in the recipient's mailbox",
            optionD = "it guarantees that the sender is physically close to the recipient",
            optionE = "it can be preserved indefinitely without decaying",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Metinde 'holding paper that another person touched and spent time crafting—creates a unique sense of intimacy and human connection' denmektedir. Dijital iletilerin sunamadığı somut ('tangible') ve samimi insani bir bağ kurar.",
            illustrationEmoji = "💌"
        ),
        Grade8TestQuestion(
            id = "yks_p_t30_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 30 (2020-2022 YDT Paragraf III)",
            promptText = READING_PROMPT,
            questionText = "[Letter Writing & Dear Stranger Project]\n\n48. One can understand from the passage that the ‘Dear Stranger’ project was particularly valuable because ----. (2022-YDT)",
            optionA = "it allowed people to overcome feelings of loneliness and isolation through shared experiences",
            optionB = "it trained participants how to write professional business correspondence",
            optionC = "it helped law enforcement agencies identify depressed citizens",
            optionD = "it offered monetary rewards to people who wrote the most emotional letters",
            optionE = "it discouraged participants from using any digital devices whatsoever",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Parçanın sonunda 'During periods of widespread isolation, such as recent health crises, these projects provided participants with a profound sense of shared humanity and emotional comfort' denilmektedir. İnsanların karantina ve yalnızlık süreçlerinde duygusal teselli ve ortak bir bağ kurarak tecrit hissini aşmalarını sağlamıştır.",
            illustrationEmoji = "📮"
        )
    )
}
