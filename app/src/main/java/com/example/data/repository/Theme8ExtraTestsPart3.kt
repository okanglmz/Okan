package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * Extra test questions for Theme 8: Science and Innovation / Science & Technology (Batch 3: Tests 15, 16, 17).
 * Contains Questions 61-90:
 * - Test 15: Situations & Paragraph Completion (Questions 61 - 70)
 * - Test 16: Paragraph Completion & Translations (Questions 71 - 80)
 * - Test 17: Irrelevant Sentences (Questions 81 - 90)
 */
object Theme8ExtraTestsPart3 {

    // =========================================================================
    // Test 15 (Questions 61 - 70): Situations & Paragraph Completion
    // =========================================================================
    val test15Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t15_q61",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "61. You visit your grandma, who recently received a new smartphone as a gift. However, you notice that staring at the phone screen with confusion, she tries to navigate through the apps but seems to struggle with even the most basic functions. She tells you that she is too old to use that device, with sadness in her voice. You want to encourage her and give an idea. So you say: ----",
            optionA = "Why don’t you try using the phone as a doorstop instead? It’ll be more useful.",
            optionB = "I guess you should look into getting one of those big-buttoned, easy-to-use models.",
            optionC = "Come on, it’s not rocket science! Just tap around randomly until something happens.",
            optionD = "Maybe smartphones just aren’t your thing. Have you considered going back to using a landline phone?",
            optionE = "How about we start with something simple, like making a phone call or sending a text message?",
            correctOption = "E",
            explanation = "Büyükannenizin akıllı telefonu kullanmakta zorlandığını ve üzüldüğünü görüyorsunuz. Onu cesaretlendirmek ve yapıcı bir fikir vermek istiyorsunuz ('encourage her and give an idea'). E seçeneğindeki 'Arama yapmak ya da mesaj atmak gibi basit bir şeyle başlamaya ne dersin?' önerisi hem cesaret verici hem de pratik bir adımdır.",
            illustrationEmoji = "👵"
        ),
        Grade8TestQuestion(
            id = "th8_t15_q62",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "62. You are a physics professor at a prestigious university, welcoming your students on the first day of school. After congratulating them on passing their university entrance exams, you explain the course objectives and your expectations from them. You deliver a long speech to emphasise the importance of critical thinking over mere memorisation. To sum up your point, you say: ----",
            optionA = "University education can be the key to unlocking the golden door of freedom from ignorance.",
            optionB = "The measure of intelligence is not IQ tests or other exams; it is the ability to change yourself.",
            optionC = "Don’t be afraid of making mistakes because the only way to avoid making mistakes is to have no new ideas.",
            optionD = "To foster innovation, one needs imagination more than knowledge, for knowledge is limited.",
            optionE = "As Albert Einstein once said, “Education is not the learning of facts but the training of the mind to think.”.",
            correctOption = "E",
            explanation = "Fizik profesörü olarak öğrencilerinize ezbercilik yerine eleştirel düşünmenin önemini vurguluyorsunuz ve konuşmanızı özetlemek istiyorsunuz ('To sum up your point'). E seçeneğinde Albert Einstein'ın 'Eğitim gerçekleri ezberlemek değil, zihnin düşünmesini eğitmektir' sözü bu ana fikri kusursuz bir şekilde özetler.",
            illustrationEmoji = "👨‍🏫"
        ),
        Grade8TestQuestion(
            id = "th8_t15_q63",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "63. You are a project manager leading a team tasked with designing a new educational platform for teaching coding to children. During a brainstorming session, one suggests creating video tutorials for coding lessons. However, you disagree, offering that interactive activities that avoid one-way communication would provide a more engaging and effective learning experience. So you say: ----",
            optionA = "I don’t think learning via videos will be effective for kids. We should create downloadable resources.",
            optionB = "I think we can produce podcasts because they are more convenient for children to listen to on the go.",
            optionC = "I’m not in favour of teaching through videos. Exercises that actively involve kids will be more appealing and enhance learning.",
            optionD = "Children will struggle with video lessons. Let’s prioritise written activities since they are easier for children to follow.",
            optionE = "I disagree with the idea of using interactive exercises, as they can be distractive. Brief videos will be much better.",
            correctOption = "C",
            explanation = "Proje yöneticisi olarak çocuklara kodlama öğretirken tek yönlü video dersleri yerine çocukları aktif kılan etkileşimli alıştırmaların daha etkili olacağını savunuyorsunuz. C seçeneğindeki 'Videolarla öğretime sıcak bakmıyorum. Çocukları aktif olarak dahil eden alıştırmalar daha çekici olacak ve öğrenmeyi artıracaktır' ifadesi tam olarak bu düşünceyi belirtir.",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "th8_t15_q64",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "64. You are an astronaut aboard the International Space Station (ISS) and are observing the vast expanse of space through the window of your spacecraft. Suddenly, a bright flash of light catches your eye outside the ISS. It could be a piece of space debris or something more fascinating. You decide to report this to ground control. So you say: ----",
            optionA = "There’s a strange object outside; should I go out and try to capture it to study its origin?",
            optionB = "Shall we inform other agencies since this unidentified object may be a new planet?",
            optionC = "It might pose a potential threat to the ISS, so should I ignore the unidentified object?",
            optionD = "I have spotted an unidentified object outside the ISS. Should we investigate it further?",
            optionE = "I hope it goes away on its own, but should I take any action for the safety of the crew?",
            correctOption = "D",
            explanation = "Uluslararası Uzay İstasyonu'nda (ISS) pencereden parlak bir ışık parlaması / tanımlanamayan bir nesne görüyorsunuz ve bunu yer kontrol merkezine bildirerek inceleme öneriyorsunuz. D seçeneğindeki 'ISS dışında tanımlanamayan bir nesne tespit ettim. Bunu daha detaylı incelemeli miyiz?' ifadesi resmi ve profesyonel uzay bildirimine tam uygundur.",
            illustrationEmoji = "🛰️"
        ),
        Grade8TestQuestion(
            id = "th8_t15_q65",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """65. Electronic waste (e-waste) is a growing environmental concern. ---- Managing them responsibly is crucial, as harmful substances like lead and mercury can leak into the soil and water. Recycling e-waste not only prevents these dangers but also conserves valuable materials such as gold and copper, which reduces the need to extract new raw resources. It can also lessen eco-damage by safely processing and reusing components from outdated technology.

A) Technology allows the development of more sustainable devices that produce less waste.
B) Every year, millions of discarded electrical and electronic devices become e-waste.
C) Proper recycling and disposal of e-waste is essential to preventing environmental damage.
D) Many organisations run programmes to promote responsible e-waste management.
E) Efforts to promote electronic device recycling and disposal have been increasing globally.""",
            optionA = "Technology allows the development of more sustainable devices that produce less waste.",
            optionB = "Every year, millions of discarded electrical and electronic devices become e-waste.",
            optionC = "Proper recycling and disposal of e-waste is essential to preventing environmental damage.",
            optionD = "Many organisations run programmes to promote responsible e-waste management.",
            optionE = "Efforts to promote electronic device recycling and disposal have been increasing globally.",
            correctOption = "B",
            explanation = "Boşluktan sonraki cümle 'Managing them responsibly is crucial...' (Onları sorumlu bir şekilde yönetmek hayati önem taşır) şeklinde çoğul bir zamirle devam etmektedir. B seçeneğindeki 'Every year, millions of discarded electrical and electronic devices become e-waste' cümlesi 'them' zamirinin atıfta bulunduğu çoğul elektronik cihazları sunar.",
            illustrationEmoji = "♻️"
        ),
        Grade8TestQuestion(
            id = "th8_t15_q66",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """66. Web tools and applications have transformed the digital landscape, offering efficiency across various domains. From collaborative platforms to project management tools, they streamline tasks and enhance productivity. Moreover, the rise of cloud computing has facilitated the development of innovative applications for graphic design, social media management, and virtual meetings. This has enabled seamless remote work and communication. ----

A) Consequently, the rise of digital tools has led to a decline in face-to-face interactions.
B) As a result, the dependency on digital tools has created a generation gap between old and young employees.
C) It seems that as technology advances, these tools reshape how we work, learn, and communicate.
D) Furthermore, many industries have been slow to adopt these new technologies.
E) These advancements have also raised concerns about data security and privacy.""",
            optionA = "Consequently, the rise of digital tools has led to a decline in face-to-face interactions.",
            optionB = "As a result, the dependency on digital tools has created a generation gap between old and young employees.",
            optionC = "It seems that as technology advances, these tools reshape how we work, learn, and communicate.",
            optionD = "Furthermore, many industries have been slow to adopt these new technologies.",
            optionE = "These advancements have also raised concerns about data security and privacy.",
            correctOption = "C",
            explanation = "Paragraf web araçlarının çalışma, üretkenlik ve iletişim üzerindeki devrim niteliğindeki olumlu etkilerini özetlemektedir. C seçeneği 'Görünüşe göre teknoloji ilerledikçe bu araçlar nasıl çalıştığımızı, öğrendiğimizi ve iletişim kurduğumuzu yeniden şekillendiriyor' diyerek parçayı tutarlı ve olumlu bir genel yargıyla tamamlar.",
            illustrationEmoji = "🌐"
        ),
        Grade8TestQuestion(
            id = "th8_t15_q67",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """67. Solar flares are sudden and violent explosions happening in the Sun’s atmosphere. These powerful eruptions are caused by the release of magnetic energy stored there. ---- In addition to disrupting GPS signals, they can adversely affect communication systems and lead to widespread power outages. On the other hand, they can create displays of natural light called aurora that usually appear in the sky of lower polar regions, which is not a negative outcome.

A) A solar flare may occur in seconds and persist for several hours, but its impact can be felt much longer.
B) Since solar flares emit a stream of electromagnetic radiation, they can have negative effects on the Earth.
C) Scientists study solar flares with different intensities to comprehend their roles in space weather.
D) As solar flares cannot pass through the atmosphere of our planet, they pose no physical threat to humans.
E) Though solar flares can have bad consequences, they also offer insights into understanding solar activity.""",
            optionA = "A solar flare may occur in seconds and persist for several hours, but its impact can be felt much longer.",
            optionB = "Since solar flares emit a stream of electromagnetic radiation, they can have negative effects on the Earth.",
            optionC = "Scientists study solar flares with different intensities to comprehend their roles in space weather.",
            optionD = "As solar flares cannot pass through the atmosphere of our planet, they pose no physical threat to humans.",
            optionE = "Though solar flares can have bad consequences, they also offer insights into understanding solar activity.",
            correctOption = "B",
            explanation = "Boşluğun devamında 'GPS sinyallerini bozmanın yanı sıra, iletişim sistemlerini olumsuz etkileyebilir ve geniş çaplı elektrik kesintilerine yol açabilirler' denmektedir. B seçeneğinde geçen 'Güneş patlamaları elektromanyetik radyasyon yaydığı için Dünya üzerinde olumsuz etkilere yol açabilir' cümlesi bu olumsuzlukların girişini sağlar.",
            illustrationEmoji = "☀️"
        ),
        Grade8TestQuestion(
            id = "th8_t15_q68",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """68. Al-Jazari, a brilliant inventor from the 12th century, created some of the earliest known robots. ---- His work, detailed in The Book of Knowledge of Ingenious Mechanical Devices, includes a drink-pouring robot and a boat with robotic musicians that played music for guests. These inventions illustrate his innovative use of automation and hydraulics. Al-Jazari’s robots were not only functional but also artistic, and they formed the basis for modern robotics.

A) They can barely reflect the technological advancements of the Islamic Golden Age.
B) Yet, he was able to contribute a lot to the mediaeval understanding of automation.
C) Despite their innovative design and functionality, these robots had limited capabilities.
D) These mechanical devices were designed to serve water and offer entertainment.
E) They could not operate autonomously or make decisions based on their surroundings, though.""",
            optionA = "They can barely reflect the technological advancements of the Islamic Golden Age.",
            optionB = "Yet, he was able to contribute a lot to the mediaeval understanding of automation.",
            optionC = "Despite their innovative design and functionality, these robots had limited capabilities.",
            optionD = "These mechanical devices were designed to serve water and offer entertainment.",
            optionE = "They could not operate autonomously or make decisions based on their surroundings, though.",
            correctOption = "D",
            explanation = "Boşluktan sonraki cümlede içecek döken robot (serve water/drinks) ve konuklara müzik çalan robot müzisyenlerin bulunduğu tekne (offer entertainment) örnek verilmektedir. D seçeneğindeki 'Bu mekanik aygıtlar su servisi yapmak ve eğlence sunmak üzere tasarlanmıştı' ifadesi doğrudan bu örneklere zemin hazırlar.",
            illustrationEmoji = "🤖"
        ),
        Grade8TestQuestion(
            id = "th8_t15_q69",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """69. Quantum superposition is a fundamental concept in quantum mechanics. It suggests that particles can exist in multiple states at once until they are observed. ---- In this experiment, a hypothetical cat is sealed in a box, and it is considered both alive and dead simultaneously until the box is opened and the cat’s state is observed. It shows the strange nature of quantum mechanics, where particles can display behaviours that contradict classical reasoning.

A) Schrödinger’s cat has become a popular metaphor in discussions about the nature of reality.
B) Schrödinger used a radioactive atom, a Geiger counter, a hammer, and a vial of poison.
C) Scientists use the concept and refer to the experiment to emphasise the importance of observation.
D) Being in multiple states is against our understanding of everyday reality and classical physics.
E) Schrödinger’s cat is a thought experiment that is used to illustrate this concept.""",
            optionA = "Schrödinger’s cat has become a popular metaphor in discussions about the nature of reality.",
            optionB = "Schrödinger used a radioactive atom, a Geiger counter, a hammer, and a vial of poison.",
            optionC = "Scientists use the concept and refer to the experiment to emphasise the importance of observation.",
            optionD = "Being in multiple states is against our understanding of everyday reality and classical physics.",
            optionE = "Schrödinger’s cat is a thought experiment that is used to illustrate this concept.",
            correctOption = "E",
            explanation = "Boşluktan sonraki cümle 'In this experiment, a hypothetical cat is sealed in a box...' (Bu deneyde, varsayımsal bir kedi kutuya kapatılır...) diye başlamaktadır. Deneyin ne olduğunu ve adını ilk kez tanıtan E seçeneğidir: 'Schrödinger’in Kedisi, bu kavramı açıklamak için kullanılan bir düşünce deneyidir'.",
            illustrationEmoji = "🐱"
        ),
        Grade8TestQuestion(
            id = "th8_t15_q70",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """70. Some fish species have been discovered to use sound to communicate, just like marine mammals or many land species. ---- While the Atlantic croakers produce sounds to convey information about their size, strength, and reproductive status, some fish, like the damselfish, use sound to keep other animals away and protect their nests. For the scientific world, these vocalisations are very important in terms of recognising both fish and their freshwater ecosystems.

A) However, these acoustic signals do not serve the same purpose for every fish species.
B) The toadfish make sounds by moving an organ called the swim bladder in their bodies.
C) Researchers use recorders in order to gather many kinds of data from marine ecosystems.
D) As fish lack the ability to create sounds like mammals, they utilise distinct methods.
E) Yet, some noises, such as those made during feeding, are produced unintentionally.""",
            optionA = "However, these acoustic signals do not serve the same purpose for every fish species.",
            optionB = "The toadfish make sounds by moving an organ called the swim bladder in their bodies.",
            optionC = "Researchers use recorders in order to gather many kinds of data from marine ecosystems.",
            optionD = "As fish lack the ability to create sounds like mammals, they utilise distinct methods.",
            optionE = "Yet, some noises, such as those made during feeding, are produced unintentionally.",
            correctOption = "A",
            explanation = "Boşluğun devamında 'While... croakers produce sounds to convey information about size..., some fish, like the damselfish, use sound to keep other animals away...' denilerek seslerin farklı balık türlerinde farklı amaçlara hizmet ettiği örneklendirilmektedir. A seçeneği 'Ancak bu akustik sinyaller her balık türü için aynı amaca hizmet etmez' diyerek bu karşıtlığa kusursuz giriş yapar.",
            illustrationEmoji = "🐟"
        )
    )

    // =========================================================================
    // Test 16 (Questions 71 - 80): Paragraph Completion & Translations
    // =========================================================================
    val test16Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t16_q71",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """71. Ambulance drones are uncrewed vehicles designed to get medical supplies to emergency sites quickly. ---- Their small size also allows them to access hard-to-reach areas immediately. Thus, these drones can significantly reduce response times in critical situations, which could potentially save lives. With real-time monitoring technology built in, ambulance drones ensure efficient and timely delivery of medical assistance, enhancing emergency healthcare services.

A) Traditional ambulances with human emergency responders may still be more effective.
B) Thanks to high-tech navigation systems, they can get around urban areas with precision.
C) They have limited payload capacity, which may not be able to carry large medical equipment.
D) Their use can ease burdens on emergency services by providing faster medical attention.
E) Some technical issues could seriously delay or hinder the delivery of vital supplies.""",
            optionA = "Traditional ambulances with human emergency responders may still be more effective.",
            optionB = "Thanks to high-tech navigation systems, they can get around urban areas with precision.",
            optionC = "They have limited payload capacity, which may not be able to carry large medical equipment.",
            optionD = "Their use can ease burdens on emergency services by providing faster medical attention.",
            optionE = "Some technical issues could seriously delay or hinder the delivery of vital supplies.",
            correctOption = "B",
            explanation = "Boşluktan sonraki cümle 'Their small size also allows them to access hard-to-reach areas immediately' (Küçük boyutları da zor ulaşılan yerlere anında erişmelerine olanak tanır) diyerek drone'ların hareket yeteneğine 'also' ile bir yenisini eklemektedir. B seçeneğindeki yüksek teknolojili navigasyon sistemleri sayesinde kentsel alanlarda hassas şekilde hareket edebilmeleri bu akışı tamamlar.",
            illustrationEmoji = "🚁"
        ),
        Grade8TestQuestion(
            id = "th8_t16_q72",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.",
            questionText = """72. The exposome is a concept that encompasses all the environmental exposures a person gets throughout their life. These exposures include everything from the air we breathe and the food we eat to the chemicals we encounter and the stress we experience. ---- By studying the exposome, scientists hope to identify external factors that contribute to diseases. All in all, this approach shifts the focus from just our genetic makeup to the broader picture of our environment and lifestyle.

A) Exposome research poses several challenges for researchers in terms of its complexity.
B) The idea is to understand how all of these interact with our genes and influence our health.
C) Another belief suggests that an individual’s health is mainly determined by their genetics.
D) Air pollution affects billions worldwide and poses significant risks to respiratory health.
E) Traditional methods for measuring these factors are costly and time-consuming.""",
            optionA = "Exposome research poses several challenges for researchers in terms of its complexity.",
            optionB = "The idea is to understand how all of these interact with our genes and influence our health.",
            optionC = "Another belief suggests that an individual’s health is mainly determined by their genetics.",
            optionD = "Air pollution affects billions worldwide and poses significant risks to respiratory health.",
            optionE = "Traditional methods for measuring these factors are costly and time-consuming.",
            correctOption = "B",
            explanation = "Önceki cümlede sayılan maruziyetler (solunan hava, yiyecekler, kimyasallar, stres) B seçeneğindeki 'all of these' ifadesi ile karşılanmaktadır. B seçeneğinde 'Amaç, tüm bunların genlerimizle nasıl etkileşime girdiğini ve sağlığımızı nasıl etkilediğini anlamaktır' denilerek ekspozom araştırmalarının temel gayesi açıklanır.",
            illustrationEmoji = "🧬"
        ),
        Grade8TestQuestion(
            id = "th8_t16_q73",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
            questionText = """73. Through machine learning algorithms, game developers can create dynamic and adaptive environments that react intelligently to player choices.

A) Makine öğrenimi algoritmaları aracılığıyla oyun geliştiriciler, oyuncu seçimlerine akıllıca tepki veren ortamları dinamik ve uyarlanabilir bir şekilde oluşturabilir.
B) Oyuncu seçimlerine akıllıca tepki veren dinamik ve uyarlanabilir ortamlar, oyun geliştiriciler tarafından makine öğrenimi algoritmaları aracılığıyla oluşturulabilir.
C) Oyun geliştiriciler, makine öğrenimi algoritmaları aracılığıyla, oyuncu seçimlerine akıllıca tepki veren dinamik ve uyarlanabilir ortamlar oluşturabilir.
D) Makine algoritmaları aracılığıyla oyun geliştiriciler, dinamik ve uyarlanabilir ortamları oyuncu seçimlerine akıllıca tepki verecek şekilde oluşturabilir.
E) Oyun geliştiriciler, oyuncu seçimlerine tepki veren dinamik ve uyarlanabilir ortamları, makine öğrenimi algoritmaları aracılığıyla akıllıca oluşturabilir.""",
            optionA = "Makine öğrenimi algoritmaları aracılığıyla oyun geliştiriciler, oyuncu seçimlerine akıllıca tepki veren ortamları dinamik ve uyarlanabilir bir şekilde oluşturabilir.",
            optionB = "Oyuncu seçimlerine akıllıca tepki veren dinamik ve uyarlanabilir ortamlar, oyun geliştiriciler tarafından makine öğrenimi algoritmaları aracılığıyla oluşturulabilir.",
            optionC = "Oyun geliştiriciler, makine öğrenimi algoritmaları aracılığıyla, oyuncu seçimlerine akıllıca tepki veren dinamik ve uyarlanabilir ortamlar oluşturabilir.",
            optionD = "Makine algoritmaları aracılığıyla oyun geliştiriciler, dinamik ve uyarlanabilir ortamları oyuncu seçimlerine akıllıca tepki verecek şekilde oluşturabilir.",
            optionE = "Oyun geliştiriciler, oyuncu seçimlerine tepki veren dinamik ve uyarlanabilir ortamları, makine öğrenimi algoritmaları aracılığıyla akıllıca oluşturabilir.",
            correctOption = "C",
            explanation = "'game developers can create dynamic and adaptive environments' = Oyun geliştiriciler dinamik ve uyarlanabilir ortamlar oluşturabilir; 'Through machine learning algorithms' = makine öğrenimi algoritmaları aracılığıyla; 'that react intelligently to player choices' = oyuncu seçimlerine akıllıca tepki veren. C seçeneği tüm ögeleri doğru sırayla ve eksiksiz olarak aktarır.",
            illustrationEmoji = "🎮"
        ),
        Grade8TestQuestion(
            id = "th8_t16_q74",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
            questionText = """74. Distance learning tools have made it possible to carry out learning from anywhere and at any time by providing accessibility in education.

A) Uzaktan eğitim araçları, öğrenmenin her yerden ve her zaman gerçekleştirilmesini mümkün hâle getirerek eğitimde erişilebilirlik sağlamıştır.
B) Uzaktan eğitim araçlarının eğitimde erişilebilirlik sağladığı ve öğrenmenin her yerden ve her zaman gerçekleşmesini mümkün kıldığı bilinmektedir.
C) Uzaktan eğitim araçları, öğrenmenin her yerden ve her zaman gerçekleşmesini mümkün hâle getirerek eğitimde erişilebilirlik sağlamıştır.
D) Eğitimde erişilebilirlik de sağlayan ve öğrenme sürecinin her yerden ve her zaman gerçekleştirilmesini mümkün hâle de getiren, uzaktan eğitim araçlarıdır.
E) Uzaktan eğitim araçları, eğitimde erişilebilirlik sağlayarak öğrenmenin her yerden ve her zaman gerçekleştirilmesini mümkün hâle getirmiştir.""",
            optionA = "Uzaktan eğitim araçları, öğrenmenin her yerden ve her zaman gerçekleştirilmesini mümkün hâle getirerek eğitimde erişilebilirlik sağlamıştır.",
            optionB = "Uzaktan eğitim araçlarının eğitimde erişilebilirlik sağladığı ve öğrenmenin her yerden ve her zaman gerçekleşmesini mümkün kıldığı bilinmektedir.",
            optionC = "Uzaktan eğitim araçları, öğrenmenin her yerden ve her zaman gerçekleşmesini mümkün hâle getirerek eğitimde erişilebilirlik sağlamıştır.",
            optionD = "Eğitimde erişilebilirlik de sağlayan ve öğrenme sürecinin her yerden ve her zaman gerçekleştirilmesini mümkün hâle de getiren, uzaktan eğitim araçlarıdır.",
            optionE = "Uzaktan eğitim araçları, eğitimde erişilebilirlik sağlayarak öğrenmenin her yerden ve her zaman gerçekleştirilmesini mümkün hâle getirmiştir.",
            correctOption = "E",
            explanation = "'Distance learning tools' = Uzaktan eğitim araçları; 'by providing accessibility in education' = eğitimde erişilebilirlik sağlayarak; 'have made it possible to carry out learning from anywhere and at any time' = öğrenmenin her yerden ve her zaman gerçekleştirilmesini mümkün hâle getirmiştir. E seçeneği tam eşdeğerdir.",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "th8_t16_q75",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
            questionText = """75. The colourful lights in the polar regions can be seen only if charged particles from the Sun interact with the Earth’s magnetic field.

A) Eğer Güneş’ten gelen yüklü parçacıklar Dünya’nın manyetik alanıyla etkileşime girerse, kutup bölgelerinde renkli ışıklar görülebilmektedir.
B) Kutup bölgelerindeki ışıklar, Güneş’ten gelen yüklü parçacıkların Dünya’nın manyetik alanıyla etkileşime girmesi sebebiyle renkli gözükebilmektedir.
C) Dünya’nın manyetik alanıyla Güneş’ten gelen yüklü parçacıklar etkileşime girdiğinde kutup bölgelerinde renkli ışıklar meydana gelmektedir.
D) Kutup bölgelerindeki renkli ışıklar, ancak Güneş’ten gelen yüklü parçacıklar Dünya’nın manyetik alanıyla etkileşime girdiğinde görülebiliyor.
E) Kutup bölgelerindeki renkli ışıklar, yalnızca Güneş’ten gelen yüklü parçacıklar Dünya’nın manyetik alanına girdiği zaman oluşur.""",
            optionA = "Eğer Güneş’ten gelen yüklü parçacıklar Dünya’nın manyetik alanıyla etkileşime girerse, kutup bölgelerinde renkli ışıklar görülebilmektedir.",
            optionB = "Kutup bölgelerindeki ışıklar, Güneş’ten gelen yüklü parçacıkların Dünya’nın manyetik alanıyla etkileşime girmesi sebebiyle renkli gözükebilmektedir.",
            optionC = "Dünya’nın manyetik alanıyla Güneş’ten gelen yüklü parçacıklar etkileşime girdiğinde kutup bölgelerinde renkli ışıklar meydana gelmektedir.",
            optionD = "Kutup bölgelerindeki renkli ışıklar, ancak Güneş’ten gelen yüklü parçacıklar Dünya’nın manyetik alanıyla etkileşime girdiğinde görülebiliyor.",
            optionE = "Kutup bölgelerindeki renkli ışıklar, yalnızca Güneş’ten gelen yüklü parçacıklar Dünya’nın manyetik alanına girdiği zaman oluşur.",
            correctOption = "D",
            explanation = "'The colourful lights in the polar regions can be seen' = Kutup bölgelerindeki renkli ışıklar ... görülebiliyor; 'only if' = ancak ... girdiğinde / takdirde; 'charged particles from the Sun interact with the Earth’s magnetic field' = Güneş’ten gelen yüklü parçacıklar Dünya’nın manyetik alanıyla etkileşime girdiğinde. D seçeneği birebir çeviridir.",
            illustrationEmoji = "🌌"
        ),
        Grade8TestQuestion(
            id = "th8_t16_q76",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
            questionText = """76. Thanks to mobile apps, tasks such as grocery shopping, bill payments, and scheduling appointments can be completed with just a few taps.

A) Mobil uygulamalar sayesinde artık tek dokunuşla fatura ödemek, randevu ayarlamak, market alışverişine gitmek gibi işlemleri yapmak mümkündür.
B) Mobil uygulamalar sayesinde market alışverişi, fatura ödemeleri ve randevuların planlanması gibi görevler sadece birkaç dokunuşla tamamlanabilir.
C) Günümüzde market alışverişi, fatura ödeme, randevu alma gibi işlemler mobil uygulamalar aracılığıyla kolaylıkla tamamlanabiliyor.
D) Mobil uygulamaların hayatımıza girmesiyle alışveriş yapmak, fatura ödemek ve randevu planlamak artık sadece birkaç dokunuşla tamamlanabilir.
E) Mobil uygulamalar sayesinde market alışverişi, fatura ödeme ve randevu planlama gibi görevler yalnızca birkaç dokunuşla kolayca halledilebilir.""",
            optionA = "Mobil uygulamalar sayesinde artık tek dokunuşla fatura ödemek, randevu ayarlamak, market alışverişine gitmek gibi işlemleri yapmak mümkündür.",
            optionB = "Mobil uygulamalar sayesinde market alışverişi, fatura ödemeleri ve randevuların planlanması gibi görevler sadece birkaç dokunuşla tamamlanabilir.",
            optionC = "Günümüzde market alışverişi, fatura ödeme, randevu alma gibi işlemler mobil uygulamalar aracılığıyla kolaylıkla tamamlanabiliyor.",
            optionD = "Mobil uygulamaların hayatımıza girmesiyle alışveriş yapmak, fatura ödemek ve randevu planlamak artık sadece birkaç dokunuşla tamamlanabilir.",
            optionE = "Mobil uygulamalar sayesinde market alışverişi, fatura ödeme ve randevu planlama gibi görevler yalnızca birkaç dokunuşla kolayca halledilebilir.",
            correctOption = "B",
            explanation = "'Thanks to mobile apps' = Mobil uygulamalar sayesinde; 'tasks such as grocery shopping, bill payments, and scheduling appointments' = market alışverişi, fatura ödemeleri ve randevuların planlanması gibi görevler; 'can be completed with just a few taps' = sadece birkaç dokunuşla tamamlanabilir. B seçeneği kelimesi kelimesine tam uyuşmaktadır.",
            illustrationEmoji = "📱"
        ),
        Grade8TestQuestion(
            id = "th8_t16_q77",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
            questionText = """77. Güneş ışığı, enerji sağladığı ve temel biyolojik süreçleri düzenlediği için Dünya üzerindeki hemen hemen tüm organizmalar için çok önemlidir.

A) Sunlight is crucial for almost all organisms on Earth because it provides energy and regulates fundamental biological processes.
B) Besides providing energy, sunlight also regulates the biological processes of almost all organisms on Earth, making it vital.
C) The fact that sunlight provides energy to almost every organism on Earth and regulates biological processes makes it very important.
D) Sunlight is crucial for all living things on Earth, as it not only provides energy but also regulates basic biological processes.
E) Sunlight is crucial for most organisms on Earth since it provides energy and regulates nearly all fundamental biological processes.""",
            optionA = "Sunlight is crucial for almost all organisms on Earth because it provides energy and regulates fundamental biological processes.",
            optionB = "Besides providing energy, sunlight also regulates the biological processes of almost all organisms on Earth, making it vital.",
            optionC = "The fact that sunlight provides energy to almost every organism on Earth and regulates biological processes makes it very important.",
            optionD = "Sunlight is crucial for all living things on Earth, as it not only provides energy but also regulates basic biological processes.",
            optionE = "Sunlight is crucial for most organisms on Earth since it provides energy and regulates nearly all fundamental biological processes.",
            correctOption = "A",
            explanation = "'Sunlight is crucial for almost all organisms on Earth' = Güneş ışığı Dünya üzerindeki hemen hemen tüm organizmalar için çok önemlidir; 'because it provides energy and regulates fundamental biological processes' = çünkü enerji sağlar ve temel biyolojik süreçleri düzenler (sağladığı ve düzenlediği için). A seçeneği eksiksiz ve en doğru karşılıktır.",
            illustrationEmoji = "☀️"
        ),
        Grade8TestQuestion(
            id = "th8_t16_q78",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
            questionText = """78. Yaklaşık 30°C’lik kendine özgü erime noktasıyla galyum, elektronikte, özellikle de LED teknolojisinde kullanılan gümüşi bir metaldir.

A) Gallium’s unique melting point of about 30°C finds primary use in electronics, especially in silvery LED applications.
B) As a silvery metal with a melting point of 30°C, gallium is used particularly in the development of LED technology.
C) With a unique melting point of about 30°C, gallium is a silvery metal used in electronics, especially for LED technology.
D) Gallium is a unique silvery metal with a melting point of 30°C, and it is used in the electronics industry, predominantly for LED technology.
E) Known for its unique melting point of approximately 30°C and silvery colour, gallium is primarily used in the electronics sector, especially in LED technology.""",
            optionA = "Gallium’s unique melting point of about 30°C finds primary use in electronics, especially in silvery LED applications.",
            optionB = "As a silvery metal with a melting point of 30°C, gallium is used particularly in the development of LED technology.",
            optionC = "With a unique melting point of about 30°C, gallium is a silvery metal used in electronics, especially for LED technology.",
            optionD = "Gallium is a unique silvery metal with a melting point of 30°C, and it is used in the electronics industry, predominantly for LED technology.",
            optionE = "Known for its unique melting point of approximately 30°C and silvery colour, gallium is primarily used in the electronics sector, especially in LED technology.",
            correctOption = "C",
            explanation = "'With a unique melting point of about 30°C' = Yaklaşık 30°C’lik kendine özgü erime noktasıyla; 'gallium is a silvery metal' = galyum, gümüşi bir metaldir; 'used in electronics, especially for LED technology' = elektronikte, özellikle de LED teknolojisinde kullanılan. C seçeneği cümlenin gramer ve anlam yapısını tam karşılar.",
            illustrationEmoji = "🧪"
        ),
        Grade8TestQuestion(
            id = "th8_t16_q79",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
            questionText = """79. Geleneksel temizlik yöntemleri zaman ve çaba gerektirirken robot süpürgeler gibi akıllı cihazlar ev işlerini çok daha kolay hâle getirmektedir.

A) Whereas traditional cleaning methods require time and effort, smart devices such as robot vacuums make household chores much easier.
B) Robot vacuums and other smart home appliances make formerly traditional cleaning tasks effortless and much simpler.
C) Smart devices like robotic cleaners simplify and speed up home activities that require time and effort with traditional cleaning techniques.
D) Conventional cleaning techniques necessitate a great amount of time and effort, but smart devices like robot vacuums make domestic tasks easier.
E) Smart technology like robot cleaners simplifies domestic duties, whereas traditional cleaning methods demand more time and effort.""",
            optionA = "Whereas traditional cleaning methods require time and effort, smart devices such as robot vacuums make household chores much easier.",
            optionB = "Robot vacuums and other smart home appliances make formerly traditional cleaning tasks effortless and much simpler.",
            optionC = "Smart devices like robotic cleaners simplify and speed up home activities that require time and effort with traditional cleaning techniques.",
            optionD = "Conventional cleaning techniques necessitate a great amount of time and effort, but smart devices like robot vacuums make domestic tasks easier.",
            optionE = "Smart technology like robot cleaners simplifies domestic duties, whereas traditional cleaning methods demand more time and effort.",
            correctOption = "A",
            explanation = "'Whereas traditional cleaning methods require time and effort' = Geleneksel temizlik yöntemleri zaman ve çaba gerektirirken; 'smart devices such as robot vacuums' = robot süpürgeler gibi akıllı cihazlar; 'make household chores much easier' = ev işlerini çok daha kolay hâle getirmektedir. A seçeneği birebir çeviridir.",
            illustrationEmoji = "🤖"
        ),
        Grade8TestQuestion(
            id = "th8_t16_q78",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
            questionText = """80. Cıvanın yoğunluğu demirinkinden yaklaşık iki kat fazladır; bu yüzden bir demir kütlesi, cıvanın içinde batmadan rahatlıkla yüzebilir.

A) Iron’s density is almost as high as that of mercury; therefore, an iron mass can float in mercury without sinking.
B) Mercury’s density is approximately two times greater than iron’s; even so, a piece of iron can easily float in mercury.
C) The density of mercury is so much higher than that of iron that a piece of iron can easily float in mercury without sinking.
D) Mercury’s density is about twice that of iron, so an iron mass can easily float in mercury without sinking.
E) Since mercury has a density that is almost twice that of iron, a mass of iron never sinks in mercury.""",
            optionA = "Iron’s density is almost as high as that of mercury; therefore, an iron mass can float in mercury without sinking.",
            optionB = "Mercury’s density is approximately two times greater than iron’s; even so, a piece of iron can easily float in mercury.",
            optionC = "The density of mercury is so much higher than that of iron that a piece of iron can easily float in mercury without sinking.",
            optionD = "Mercury’s density is about twice that of iron, so an iron mass can easily float in mercury without sinking.",
            optionE = "Since mercury has a density that is almost twice that of iron, a mass of iron never sinks in mercury.",
            correctOption = "D",
            explanation = "'Mercury’s density is about twice that of iron' = Cıvanın yoğunluğu demirinkinden yaklaşık iki kat fazladır; ', so' = ; bu yüzden; 'an iron mass can easily float in mercury without sinking' = bir demir kütlesi, cıvanın içinde batmadan rahatlıkla yüzebilir. D seçeneği tam ve eksiksiz çeviridir.",
            illustrationEmoji = "⚖️"
        )
    )

    // =========================================================================
    // Test 17 (Questions 81 - 90): Irrelevant Sentences
    // =========================================================================
    val test17Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t17_q81",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """81. (I) Game engineering is a field that combines technical expertise with creative innovation. (II) It encompasses various disciplines, including programming, graphic design, audio engineering, and project management. (III) Game engineers work to conceptualise, design, develop, and test video games for various platforms, such as consoles, computers, and mobile devices. (IV) They utilise programming languages and integrate visual and audio elements to enhance the gaming experience. (V) Until the last decade, games did not provide smooth gameplay, engaging storytelling, graphics, and sound effects.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "E",
            explanation = "Paragrafta oyun mühendisliğinin (Game engineering) kapsamı, disiplinleri ve oyun mühendislerinin güncel çalışma alanları anlatılmaktadır. (V) numaralı cümle ise aniden son on yıla kadar oyunların akıcı oynanış sunmadığından bahsederek mesleğin tanıtım akışını bozmaktadır.",
            illustrationEmoji = "🎮"
        ),
        Grade8TestQuestion(
            id = "th8_t17_q82",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """82. (I) Scientific methods and inquiry form the backbone of experimental techniques, providing a structured approach to exploring questions and testing hypotheses. (II) The first step in this procedure is to gather information through careful observation and formulate a research topic. (III) Scientists then develop a hypothesis, a testable prediction based on existing knowledge. (IV) To test this hypothesis, they design and conduct experiments, meticulously collecting and analysing data. (V) The laboratory equipment used in the experiments often includes beakers, pipettes, and burners.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "E",
            explanation = "Paragrafta bilimsel yöntemin ve araştırma sürecinin aşamaları (gözlem, araştırma konusu, hipotez kurma, deney yapma ve veri analizi) sıralı olarak anlatılmaktadır. (V) numaralı cümle ise aniden beher ve pipet gibi laboratuvar malzemelerini sayarak metodolojik adımların akışını bozmaktadır.",
            illustrationEmoji = "🔬"
        ),
        Grade8TestQuestion(
            id = "th8_t17_q83",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """83. (I) Synthesised by a team of scientists in 2002, oganesson is the most recent addition to the periodic table, with an atomic number of 118. (II) As a synthetic element, it does not exist naturally and has only been produced in laboratory settings. (III) The study of oganesson has sparked renewed interest in the field of nuclear chemistry. (IV) Making oganesson is a very difficult process, as synthetic elements are radioactive and decay rapidly into lighter elements. (V) Scientists have only been able to produce a few atoms of oganesson at a time, and its extreme instability makes it challenging to study.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "(II) cümlesinde oganessonun yapay olduğu ve sadece laboratuvarda üretildiği belirtilmekte, (IV) ve (V) cümlelerinde ise üretiminin neden bu kadar zor olduğu, radyoaktivitesi ve aşırı kararsızlığı (instability) anlatılmaktadır. (III) numaralı cümle ise nükleer kimya alanındaki genel ilgiden söz ederek bu teknik üretim/kararsızlık akışını bölmektedir.",
            illustrationEmoji = "⚛️"
        ),
        Grade8TestQuestion(
            id = "th8_t17_q84",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """84. (I) Banking has evolved significantly from its early beginnings to the present day. (II) In ancient times, banking was a simple process involving the safekeeping and lending of commodities. (III) During the Renaissance, modern banking emerged in Italy when families like the Medici established powerful financial institutions that provided a range of services. (IV) Early Mesopotamians kept their money, primarily in the form of barley and silver, in temples and palaces. (V) Today, banking is a highly sophisticated industry that uses advanced technology to offer digital banking services, online transactions, and global financial networks.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "Paragraf bankacılığın tarihsel gelişimini kronolojik olarak sunmaktadır: İlk çağlar (II), Rönesans İtalyası (III) ve günümüz dijital bankacılığı (V). Rönesans'tan sonra gelen (IV) numaralı cümlenin tekrar Mezopotamyalılara dönmesi kronolojik ve tematik akışı bozmaktadır.",
            illustrationEmoji = "🏦"
        ),
        Grade8TestQuestion(
            id = "th8_t17_q85",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """85. (I) E-Devlet is a digital platform developed by Türkiye to provide citizens with easy access to a wide range of government services online. (II) With this technology, transactions can be done faster, and citizens can complete official tasks more easily. (III) Despite advanced security measures, there are always risks of storing sensitive personal data online. (IV) It also reduces the need for physical visits to government offices, which saves time and resources for users. (V) This demonstrates how technology can transform traditional government services, making them more user-friendly and efficient.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Paragraf E-Devlet kapısının vatandaşlara sağladığı hız, kolaylık ve kurumlara gitme zorunluluğunu azaltma gibi faydalarını anlatmaktadır. (IV) cümlesi 'It also reduces...' diyerek (II)'deki faydaları sürdürür. (III) numaralı cümle ise aniden veri güvenliği risklerinden bahsederek akışı bozmaktadır.",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "th8_t17_q86",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """86. (I) Digital natives are individuals who have grown up in the era of digital technology. (II) Digital immigrants, however, are those who were not born into the digital world but have adapted to it later in life. (III) They are often characterised by their familiarity and comfort with computers, the Internet, and mobile devices from a young age. (IV) Unlike previous generations, they are highly skilled at managing digital environments and using social media and online tools for various purposes. (V) This proficiency often leads to a distinct way of processing information and interacting with the world.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "B",
            explanation = "(I) cümlesi 'dijital yerliler'i (digital natives) tanımlamaktadır. (III), (IV) ve (V) cümlelerinin tamamında 'They' öznesi dijital yerlilerin erken yaştan itibaren teknolojiye yatkınlığını ve bilgi işleme tarzını anlatmaktadır. (II) numaralı cümle 'dijital göçmenler'den bahsederek bu tutarlı odağı bölmektedir.",
            illustrationEmoji = "📱"
        ),
        Grade8TestQuestion(
            id = "th8_t17_q87",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """87. (I) Neuroscience has significantly advanced the understanding of memory formation and retrieval, owing to the development of neuroimaging tools. (II) This advancement is crucial for addressing challenges in memory and maximising cognitive ability. (III) Researchers can observe the brain’s activities when individuals encode, store, and recall information thanks to them. (IV) Besides, they are able to carry out studies on specific brain regions that play crucial roles in different types of memory. (V) Thus, they can develop necessary treatments for those areas of memory-related disorders.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "B",
            explanation = "(I) numaralı cümlenin sonunda 'neuroimaging tools' (nörogörüntüleme araçları) yer almakta ve (III) numaralı cümle 'thanks to them' (onlar sayesinde) diyerek doğrudan bu araçlara atıfta bulunmaktadır. Araya giren (II) numaralı cümle bu doğrudan zamir ve anlam bağlantısını kesmektedir.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "th8_t17_q88",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """88. (I) Smart jewellery offers a balance between technology and aesthetics and allows you to stay connected while expressing your personal style. (II) These pieces can track your activities, monitor your health, and even receive notifications from your smartphone. (III) Nonetheless, some smart jewellery may lack aesthetic appeal. (IV) They are perfect for those who want to integrate technology into their daily lives while looking fashionable. (V) With many designs and features to pick from, there is something for everyone wishing to combine fashion with functionality.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Paragraf akıllı takıların teknoloji ile modayı ve estetiği bir araya getiren şık doğasını övmektedir ((I), (II), (IV), (V)). (III) numaralı cümle ise 'Yine de bazı akıllı takılar estetik çekicilikten yoksun olabilir' diyerek parçanın ana fikriyle çelişmekte ve akışı bozmaktadır.",
            illustrationEmoji = "💍"
        ),
        Grade8TestQuestion(
            id = "th8_t17_q89",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "89. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """89. (I) The majority of tourists visiting Greece are European, although large numbers of people also visit from North America. (II) Greece has a rich history stretching back thousands of years. (III) Yet, the modern nation state only won its independence from the Turks in 1829, and it took control of some islands as recently as 1947. (IV) Also due to its mountainous terrian and lack of natural resources, it was one of the poorest members of the Europen Union. (V) However, its large shipping fleet and earnings from tourism have helped the economy grow rapidly as time has passed.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "A",
            explanation = "Paragraf (II) cümlesinden itibaren Yunanistan'ın tarihi, bağımsızlığı, coğrafi yapısı ve denizcilik ile turizm sayesinde ekonomisinin büyümesini anlatan tarihsel-ekonomik bir akışa sahiptir. (I) numaralı cümlenin turistlerin kıtalarına dair demografik bilgi vermesi bu akışla ilgisizdir.",
            illustrationEmoji = "🏛️"
        ),
        Grade8TestQuestion(
            id = "th8_t17_q90",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "89. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = """90. (I) Each Sumerian city-state had fine public buildings, markets, workshops, and water systems. (II) There was a royal palace and a ziggurat, on top of which was a shrine dedicated to the god of that city. (III) Scribes and accountants were also important, and involved in all aspects of Sumerian daily life. (IV) Around the public buildings were houses of local people. (V) Beyond these lay the farmers’ field and the marshlands of the Mesopotamian rivers.

A) I   B) II   C) III   D) IV   E) V""",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Paragraf Sümer şehir devletlerinin fiziksel ve mimari yerleşim planını merkezden çevreye doğru tasvir etmektedir: kamu binaları, saray ve ziggurat (I, II), çevresindeki halk evleri (IV) ve bunların ötesindeki tarım alanları ile bataklıklar (V). (III) numaralı cümle ise katipler ve muhasebecilerden bahsederek mimari tasvir akışını bozmaktadır.",
            illustrationEmoji = "🏛️"
        )
    )

}
