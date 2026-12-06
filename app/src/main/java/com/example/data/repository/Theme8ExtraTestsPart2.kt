package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * Extra test questions for Theme 8: Science and Innovation / Science & Technology (Batch 2: Tests 12, 13, 14).
 * Contains Questions 31-60:
 * - Test 12: Reading Comprehension (Questions 31 - 40)
 * - Test 13: Dialogue Completion & Restatement (Questions 41 - 50)
 * - Test 14: Restatement & Situations (Questions 51 - 60)
 */
object Theme8ExtraTestsPart2 {

    private const val PASSAGE_VR_EDUCATION = """Using a virtual reality (VR) headset in education is an exciting advance that can potentially improve learning experiences. This invention allows students to examine artificial environments and carry out complex simulations, which can make learning more engaging and precise. For example, students can explore historical sites, conduct scientific experiments, or even practise speaking a new language in realistic settings. In addition to regular courses, teachers can devise lessons that reveal insights into subjects, helping students understand them more accurately. Although the initial process might seem complicated, consistent use can lead to measurable progress. Some students might find it difficult to adapt, but with support, these issues can be dealt with effectively. While the cost might be relatively high, the educational benefits are extensive, making VR a feasible option for modern classrooms. With the help of VR headsets, educators can help students maintain interest and focus, as well as reduce any potential learning deficit."""

    private const val PASSAGE_AI_WORKPLACE = """32. - 34. soruları aşağıdaki parçaya göre cevaplayınız.

Artificial intelligence (AI) is significantly impacting the workplace. It acts like a highly intelligent assistant that can help us follow out various tasks more efficiently. With AI, we can complete jobs faster and make better decisions. It is particularly good at processing large amounts of information and providing us with useful insights quickly. Another great advantage of AI is that it helps us organise our work and use our time and resources more effectively. Although some people worry that AI might take away jobs, it creates new opportunities for us to be innovative and generate new ideas. Moreover, AI can cope with tasks that used to be tackled solely by humans, such as solving complex problems and understanding human emotions. By working alongside AI, we can achieve more and make our jobs better. Therefore, by using AI wisely, we can simplify work and open up more opportunities for everyone."""

    private const val PASSAGE_PSEUDOSCIENCE = """35. - 37. soruları aşağıdaki parçaya göre cevaplayınız.

Pseudoscience refers to beliefs or practices that claim to be true to science but lack evidence or fail to follow the scientific method. These ideas often depend on personal stories, anecdotes, or cherry-picked data to support their claims, rather than scientific experiments and peer-reviewed research. Pseudoscientific beliefs can be found in various fields, including alternative medicine, astrology, and paranormal events. Despite the absence of credible evidence, pseudoscience can be appealing to those seeking quick fixes or explanations for complex phenomena. However, relying on pseudoscientific ideas can be misleading and potentially harmful, leading individuals to make decisions based on false premises or unsupported claims. It is crucial to approach such theories with scepticism and critically evaluate the evidence before accepting them as valid explanations or as effective solutions to real-world problems."""

    private const val PASSAGE_NANOMEDICINE = """38. - 40. soruları aşağıdaki parçaya göre cevaplayınız.

Imagine a world where medicine shrinks down to a microscopic level and works directly within diseased cells. This is not science fiction; it is the exciting realm of nanomedicine. Scientists are currently developing nanoparticles—particles that are thousands of times smaller than the width of a human hair—to revolutionise treatment. These tiny machines can infiltrate diseased tissues and deliver medication directly to the source of the problem. When compared to traditional drugs that impact the entire body, nanomedicine aims to minimise side effects and maximise treatment effectiveness. However, this advancement also faces significant challenges. The potential toxicity of nanoparticles is one primary concern, as their long-term effects on the human body are not yet fully understood. Additionally, navigating these particles safely to specific body parts without causing unintended harm remains. Despite these complications, nanomedicine is still in its early stages and holds great promise for the future."""

    // =========================================================================
    // Test 12 (Questions 31 - 40): Reading Comprehension
    // =========================================================================
    val test12Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t12_q31",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_VR_EDUCATION,
            questionText = "31. What is the passage mainly about?",
            optionA = "The health risks associated with using VR headsets in education",
            optionB = "The technical challenges of setting up VR headsets",
            optionC = "The potential benefits and challenges of using VR headsets in classrooms",
            optionD = "The cost-effectiveness of VR headsets in education",
            optionE = "The historical development of virtual reality technology",
            correctOption = "C",
            explanation = "Metin baştan sona eğitimde sanal gerçeklik (VR) başlıklarının sağladığı fırsatları (etkileşimli öğrenme, simülasyonlar) ve beraberinde getirdiği zorlukları (yüksek maliyet, ilk alışma süreci) ele almaktadır. Bu nedenle ana fikir 'The potential benefits and challenges of using VR headsets in classrooms' cümlesidir.",
            illustrationEmoji = "🥽"
        ),
        Grade8TestQuestion(
            id = "th8_t12_q32",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_AI_WORKPLACE,
            questionText = "32. Which of the following is one of the benefits of AI in the workplace according to the passage?",
            optionA = "It accelerates task completion and resolves complicated issues that only humans could previously handle.",
            optionB = "It helps make technology more accessible to people with disabilities and language barriers.",
            optionC = "It eliminates the need for continuous learning, allowing workers to rely only on their existing knowledge and skills.",
            optionD = "It provides instant customer support, improving response times and customer satisfaction.",
            optionE = "It focuses on replacing human jobs without contributing to the creation of new roles that demand creativity.",
            correctOption = "A",
            explanation = "Metinde 'With AI, we can complete jobs faster... Moreover, AI can cope with tasks that used to be tackled solely by humans, such as solving complex problems...' ifadeleri yer almaktadır. A seçeneğindeki görevlerin tamamlanmasını hızlandırması ve eskiden sadece insanların çözebildiği karmaşık sorunları çözmesi bu faydaları doğrudan özetler.",
            illustrationEmoji = "🤖"
        ),
        Grade8TestQuestion(
            id = "th8_t12_q33",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_AI_WORKPLACE,
            questionText = "33. Which of the following could be inferred from the passage about AI?",
            optionA = "AI is primarily a threat to job security, overshadowing its advantages in organising work.",
            optionB = "AI is universally accepted without any concerns about its impact on traditional job roles.",
            optionC = "Despite its potential to improve efficiency, AI could lead to the loss of employment for people.",
            optionD = "AI helps decision-making processes but introduces some complexities and delays.",
            optionE = "AI plays a crucial role in manufacturing efficiency and increasing marketing sales.",
            correctOption = "C",
            explanation = "Metinde 'Although some people worry that AI might take away jobs, it creates new opportunities...' denmektedir. Buradan verimliliği artırma potansiyeline rağmen insanların işlerini kaybetmelerine yol açabileceği endişesi çıkarılabilir (C seçeneği).",
            illustrationEmoji = "💼"
        ),
        Grade8TestQuestion(
            id = "th8_t12_q34",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_AI_WORKPLACE,
            questionText = "34. The underlined phrasal verb ‘follow out’ is closest in meaning to ----.",
            optionA = "insist",
            optionB = "duplicate",
            optionC = "estimate",
            optionD = "neglect",
            optionE = "perform",
            correctOption = "E",
            explanation = "'follow out' bir görevi, planı veya talimatı sonuna kadar yerine getirmek, uygulamak (perform, execute, carry out) anlamına gelir.",
            illustrationEmoji = "📋"
        ),
        Grade8TestQuestion(
            id = "th8_t12_q35",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_PSEUDOSCIENCE,
            questionText = "35. According to the passage, pseudoscientific theories ----.",
            optionA = "can be deceptive and even dangerous, causing harm to individuals who believe in them",
            optionB = "are merely employed to explain paranormal phenomena that are beyond scientific understanding",
            optionC = "depend not only on isolated incidents or selective observations but also on expert opinions",
            optionD = "target individuals looking for validation of their pre-existing beliefs and easy answers to complex questions",
            optionE = "are often preferred over scientific ones, as they provide less complicated explanations",
            correctOption = "A",
            explanation = "Metindeki 'However, relying on pseudoscientific ideas can be misleading and potentially harmful, leading individuals to make decisions based on false premises or unsupported claims' cümlesi, sözdebilimsel teorilerin yanıltıcı ve tehlikeli olabileceğini açıkça ifade eder (A seçeneği).",
            illustrationEmoji = "🔮"
        ),
        Grade8TestQuestion(
            id = "th8_t12_q36",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_PSEUDOSCIENCE,
            questionText = "36. Which of the following conclusions can be reached based on the passage?",
            optionA = "Practices labelled as pseudoscientific are generally well-supported by detailed scientific research.",
            optionB = "Selective reporting of data can sometimes be an accepted scientific practice for proving hypotheses.",
            optionC = "Scepticism is advised when facing theories that do not stem from experimental research or evidence.",
            optionD = "Personal anecdotes and selective data are considered strong evidence in scientific communities.",
            optionE = "Unconventional theories tend to be much more reliable since they are based on real-life experiences.",
            correctOption = "C",
            explanation = "Metnin son cümlesinde 'It is crucial to approach such theories with scepticism and critically evaluate the evidence before accepting them...' tavsiyesi yer almaktadır. Bu da deneysel araştırma veya kanıta dayanmayan teorilere şüphecilikle (scepticism) yaklaşılması gerektiğini vurgular (C seçeneği).",
            illustrationEmoji = "🧐"
        ),
        Grade8TestQuestion(
            id = "th8_t12_q37",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_PSEUDOSCIENCE,
            questionText = "37. What is the author’s attitude towards pseudoscience?",
            optionA = "Supportive",
            optionB = "Impartial",
            optionC = "Sarcastic",
            optionD = "Arrogant",
            optionE = "Cautious",
            correctOption = "E",
            explanation = "Yazar sözdebilimin yanıltıcı ve potansiyel olarak zararlı olabileceğini vurgulayarak şüpheyle yaklaşılmasını ve eleştirel değerlendirilmesini istemektedir. Bu tavır 'Cautious' (temkinli / dikkatli) olarak tanımlanır.",
            illustrationEmoji = "⚠️"
        ),
        Grade8TestQuestion(
            id = "th8_t12_q38",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_NANOMEDICINE,
            questionText = "38. How does nanomedicine differ from traditional drug treatments?",
            optionA = "Nanomedicine uses larger particles than traditional methods, which enhances the overall absorption of drugs.",
            optionB = "Unlike traditional therapies, nanomedicine focuses on the entire body instead of only on specific diseased cells.",
            optionC = "Nanomedicine reduces adverse reactions and increases treatment efficacy by directly targeting diseased cells.",
            optionD = "Because of the size of nanoparticles, nanomedicine tends to cause more side effects and has longer-lasting effects.",
            optionE = "The methods that are used in nanomedicine typically involve advanced technology, such as nanorobots.",
            correctOption = "C",
            explanation = "Metinde 'When compared to traditional drugs that impact the entire body, nanomedicine aims to minimise side effects and maximise treatment effectiveness' denmektedir. Nanotıp hastalıklı hücreleri doğrudan hedef alarak yan etkileri azaltır ve tedavi etkinliğini artırır (C seçeneği).",
            illustrationEmoji = "💊"
        ),
        Grade8TestQuestion(
            id = "th8_t12_q39",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_NANOMEDICINE,
            questionText = "39. Which of the following can be inferred about the future of nanomedicine?",
            optionA = "It is unlikely to overcome the challenges that it faces and will not be a feasible treatment option.",
            optionB = "It has already reached its full potential, and there will not be significant further advancements.",
            optionC = "It is a developing field that can change medical treatments greatly despite the current limitations.",
            optionD = "Researchers must conduct further studies to weigh the benefits against the risks of using nanomedicine.",
            optionE = "It will completely replace traditional medicine in the near future if it is given more funding and support.",
            correctOption = "C",
            explanation = "Metnin son cümlesinde 'Despite these complications, nanomedicine is still in its early stages and holds great promise for the future' denmektedir. Yani mevcut sınırlılıklarına rağmen tıbbi tedavileri kökten değiştirebilecek gelişmekte olan umut verici bir alandır (C seçeneği).",
            illustrationEmoji = "🔬"
        ),
        Grade8TestQuestion(
            id = "th8_t12_q40",
            unitTitle = "Theme 8: Science & Technology",
            promptText = PASSAGE_NANOMEDICINE,
            questionText = "40. Which of the following could be the best title for the passage?",
            optionA = "Shrinking Treatments, Bigger Impact",
            optionB = "The Microscopic World of Nanoparticles",
            optionC = "Traditional Drugs vs Modern Technology",
            optionD = "Overcoming Challenges in Future Medicine",
            optionE = "Revolutionising Treatment: Nanorobots",
            correctOption = "A",
            explanation = "Metin 'Imagine a world where medicine shrinks down to a microscopic level...' ifadesiyle başlamakta ve ilacın mikroskobik boyutlara küçülerek vücutta çok daha büyük ve hedefe yönelik bir etki yarattığını anlatmaktadır. Bu temayı en iyi özetleyen başlık 'Shrinking Treatments, Bigger Impact'tir (A seçeneği).",
            illustrationEmoji = "🌟"
        )
    )

    // =========================================================================
    // Test 13 (Questions 41 - 50): Dialogue Completion & Restatement
    // =========================================================================
    val test13Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t13_q41",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = """41. Steve:
– Hey, do you have an idea about the concept of digital citizenship?
Joen:
– ----
Steve:
– Exactly! It involves knowing how to interact respectfully online and understand the ethical implications of your digital actions. In your opinion, what makes for a good digital citizen?
Joen:
– I think respecting others and being mindful of what you share online is crucial. It helps create a safer and more positive online environment for everyone.""",
            optionA = "Of course, I’ve heard of it, but I don’t know what it is or what it does. Is it related to coding?",
            optionB = "Yeah, I’ve come across it. It’s about understanding how to use technology and the internet responsibly, right?",
            optionC = "Even though I don’t know exactly, I have a guess. It’s using the internet for educational purposes only. Is it true?",
            optionD = "Yes, it sounds familiar. Does it have something to do with creating and sharing digital content like videos?",
            optionE = "I’ve heard of it, but I thought it was mainly about online shopping and protecting your financial information.",
            correctOption = "B",
            explanation = "Steve 'Exactly! It involves knowing how to interact respectfully online...' (Kesinlikle! İnternette saygılı bir şekilde etkileşim kurmayı bilmeyi kapsar) diyerek Joen'un tanımını onaylamaktadır. B seçeneğinde Joen'un 'teknolojiyi ve interneti sorumlu bir şekilde kullanmakla ilgili, değil mi?' tahmini bu onayla tam örtüşür.",
            illustrationEmoji = "🌐"
        ),
        Grade8TestQuestion(
            id = "th8_t13_q42",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = """42. Rose:
– Have you heard about articulated robots? Manufacturing industries widely use them for tasks such as painting and packaging.
Jack:
– Oh, you mean the robots with arms that move like human arms? Yeah, I know them, but there’s a lot of discussion about their impact on employment.
Rose:
– ----
Jack:
– They definitely have the potential to eliminate some jobs, but they also create job opportunities in robot maintenance and programming.""",
            optionA = "Well, I’ve heard mixed opinions about the ethical implications of using industrial robotic arms in the workplace.",
            optionB = "Yes, some think they’ll totally replace manual labour and also human workers. Thus, some professions may come to an end.",
            optionC = "Absolutely. They can carry out these tasks rapidly and precisely, resulting in increased productivity and efficiency.",
            optionD = "Indeed, it’s a topic of much debate. Today, many types of robots, including articulated ones, are used to perform repetitive tasks.",
            optionE = "Really? I know the field of robotics and the exploration of the uses of robots have substantially grown in the 21st century.",
            correctOption = "B",
            explanation = "Jack bir sonraki cümlesinde 'They definitely have the potential to eliminate some jobs, but they also create job opportunities...' diyerek robotların bazı işleri ortadan kaldırma potansiyelini teyit etmektedir. Rose'un boşlukta insan iş gücünün yerini alacağı ve bazı mesleklerin son bulacağı endişesini dile getirdiği B seçeneği bu yanıtı tetikler.",
            illustrationEmoji = "🦾"
        ),
        Grade8TestQuestion(
            id = "th8_t13_q43",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = """43. Paul:
– Self-driving cars are fascinating but raise big concerns over safety and liability. Who’s responsible if one crashes?
Ash:
– It’s complicated. Probably the company that builds it, but if the owner ignores maintenance, maybe some blame shifts.
Paul:
– ----
Ash:
– Totally. They need to create guidelines, test the cars rigorously, and have open procedures for looking into crashes. It’s a shared responsibility.""",
            optionA = "Did the researchers succeed in creating a system that can predict potential malfunctions in these cars?",
            optionB = "Could it be because these cars are still relatively new technology, and the laws surrounding them are still evolving?",
            optionC = "Do you think these cars will become the norm in the future, or will traditional driving continue to be preferred?",
            optionD = "In fact, many people are still debating the legal and ethical implications of self-driving cars, aren’t they?",
            optionE = "That makes sense. But what about the role of government? Shouldn’t they set and apply safety rules for these cars?",
            correctOption = "E",
            explanation = "Ash'in 'Totally. They need to create guidelines, test the cars rigorously...' cevabındaki 'They' zamiri hükümet / yetkililere işaret eder. E seçeneğindeki 'Peki ya hükümetin rolü? Bu araçlar için güvenlik kuralları koyup uygulamaları gerekmez mi?' sorusu diyalog akışını mükemmel şekilde tamamlar.",
            illustrationEmoji = "🚗"
        ),
        Grade8TestQuestion(
            id = "th8_t13_q44",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = """44. Vivian:
– Did you see the news about the new space telescope they’re launching? It’s supposed to give us an even deeper look into the universe.
Roger:
– ----
Vivian:
– That’s a fair concern, but space exploration often leads to technological innovations that improve our daily lives. It can also help us better understand climate change, enhance natural disaster response, and potentially find new resources.
Roger:
– You’re right. I didn’t think about it that way.""",
            optionA = "Yeah, still, I don’t understand why scientists are so obsessed with searching for life outside our planet.",
            optionB = "I’ve seen that on the news. Isn’t it the one that can capture high-resolution images and analyse distant galaxies?",
            optionC = "Yes, but do you think we’re investing too much in space while there are so many issues here on Earth?",
            optionD = "I’ve read some articles which say it has cost a significant amount. What specific goals does it aim to achieve?",
            optionE = "I think the findings of such research should be presented to the public in a simpler way, though.",
            correctOption = "C",
            explanation = "Vivian 'That’s a fair concern, but space exploration often leads to technological innovations that improve our daily lives...' diyerek Dünya'daki sorunlara karşı uzaya yapılan harcamaları savunmaktadır. C seçeneğindeki 'Dünya'da bu kadar çok sorun varken uzaya çok mu fazla yatırım yapıyoruz?' endişesi tam olarak Vivian'ın yanıtladığı konudur.",
            illustrationEmoji = "🔭"
        ),
        Grade8TestQuestion(
            id = "th8_t13_q45",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = """45. Doris:
– Online marketing strategies have evolved significantly lately.
Patrick:
– Absolutely! It’s incredible that adverts now seem adjusted specifically to my interests.
Doris:
– ----
Patrick:
– That’s a valid concern. Regulations are needed to ensure privacy and protect consumers from potential misuse of their personal information.""",
            optionA = "The question is: How ethical is it to utilise such a vast amount of personal data for advertising purposes?",
            optionB = "Yeah, it’s pretty remarkable. Have you found any clever ways to navigate through it all?",
            optionC = "It’s helpful for me. I’m more likely to come across products or services that genuinely interest me.",
            optionD = "It sometimes feels a bit like being watched, but it doesn’t bother me as much as it used to.",
            optionE = "It’s like having a virtual assistant that knows my tastes, making it easier to discover new things I might enjoy.",
            correctOption = "A",
            explanation = "Patrick 'That’s a valid concern. Regulations are needed to ensure privacy...' (Bu haklı bir endişe. Gizliliği sağlamak için düzenlemeler gerekli) demektedir. Doris'in boşlukta reklam amaçlı kişisel verilerin bu kadar yoğun kullanılmasının etik olup olmadığını sorguladığı A seçeneği bu endişeyi doğrudan ortaya koyar.",
            illustrationEmoji = "🔒"
        ),
        Grade8TestQuestion(
            id = "th8_t13_q46",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = """46. Reporter:
– There’s a growing fear that AI could potentially replace human jobs. As a writer, are you concerned about that?
Isaac:
– ----
Reporter:
– What do you mean by that?
Isaac:
– The more texts written by AI are prevalent, the more people get used to its language and communicate in a robotic manner, using the same limited word patterns all the time.""",
            optionA = "Not really. Personally, I see it as a tool that can enhance my creativity rather than a threat to my job.",
            optionB = "Well, I’m more concerned about losing our communication skills and emotions and becoming like a machine.",
            optionC = "No, there will always be a demand for original ideas and unique perspectives that only human writers can provide.",
            optionD = "AI can create content, but literature is not just about bringing words together; it requires feelings, which AI lacks.",
            optionE = "Yes, it’s natural to worry about something impacting job security, especially in creative fields like ours.",
            correctOption = "B",
            explanation = "Muhabir 'Bununla ne demek istiyorsunuz?' diye sormakta ve Isaac insanların robotik bir dille iletişim kurmaya alışmasından bahsetmektedir. B seçeneğinde Isaac 'İletişim becerilerimizi ve duygularımızı kaybedip bir makine gibi olmaktan daha çok endişeleniyorum' diyerek bu düşüncesini önceden ifade etmiştir.",
            illustrationEmoji = "✍️"
        ),
        Grade8TestQuestion(
            id = "th8_t13_q47",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = """47. Li Wei:
– I need a new laptop, but I can’t decide between these two models.
María:
– ----
Li Wei:
– I’m not so sure about that. Sometimes, they are written by people who haven’t used the product long enough, or they’re overly negative because of a minor issue.
María:
– That’s true, but they can be a starting point for your decision.""",
            optionA = "Have you checked their ratings on an online marketplace? I’d choose the one with a five-star rating.",
            optionB = "You must read this tech magazine; an article by a tech expert compares both models.",
            optionC = "I think you should buy the one that meets your specific needs and preferences the most.",
            optionD = "Why don’t you read the customer reviews? They can give you a good idea about each.",
            optionE = "It’ll be best to take a look at the brands’ official websites to see what features they offer.",
            correctOption = "D",
            explanation = "Li Wei 'Sometimes, they are written by people who haven’t used the product long enough...' (Bazen ürünü yeterince kullanmamış insanlar tarafından yazılıyorlar) demektedir. Burada 'they' müşteri yorumlarına (customer reviews) gönderme yapmaktadır. Dolayısıyla María D seçeneğinde müşteri yorumlarını okumasını önermiştir.",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "th8_t13_q48",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.",
            questionText = """48. Finnick:
– Are passwords still an effective security measure against cyberattacks?
Johanna:
– They are, but they’re not enough on their own.
Finnick:
– What else is needed to enhance cybersecurity besides strong passwords?
Johanna:
– ----""",
            optionA = "Passwords have been replaced by more advanced and modern security technologies.",
            optionB = "Security questions have proven to be more reliable than traditional password systems.",
            optionC = "Most people use their passwords on public Wi-Fi networks to access their accounts.",
            optionD = "Adding biometric verification can significantly improve overall security measures.",
            optionE = "Sharing passwords has no significant negative consequences, as they are easily reset.",
            correctOption = "D",
            explanation = "Finnick güçlü parolaların yanı sıra siber güvenliği artırmak için başka nelere ihtiyaç duyulduğunu sormaktadır. D seçeneğinde biyometrik doğrulama eklemenin (Adding biometric verification) genel güvenlik önlemlerini önemli ölçüde geliştirebileceği belirtilerek bu soruya doğrudan yanıt verilmektedir.",
            illustrationEmoji = "🔐"
        ),
        Grade8TestQuestion(
            id = "th8_t13_q49",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "49. Progress in digital technology will not be fully realised unless companies prioritise regular system upgrades and employee training.",
            optionA = "If companies deliberately avoid system upgrades and employee training, they will be unable to keep up with current technological progress.",
            optionB = "Digital technology’s rapid growth will not be achieved until businesses invest in training their employees and constantly upgrading their systems.",
            optionC = "If companies do not concentrate on consistent system improvements and staff training, advancements in digital technology will not be truly achieved.",
            optionD = "In order to achieve progress in digital technology, it is necessary for organisations to emphasise system updates and personnel training.",
            optionE = "Innovations in digital technology will be obtained properly even if companies overlook routine system upgrades and personnel education.",
            correctOption = "C",
            explanation = "'unless companies prioritise regular system upgrades and employee training' = Şirketler düzenli sistem güncellemelerine ve çalışan eğitimine öncelik vermedikçe ('If companies do not concentrate on consistent system improvements and staff training'). 'progress in digital technology will not be fully realised' = dijital teknolojideki ilerlemeler tam olarak gerçekleştirilemeyecektir ('advancements in digital technology will not be truly achieved'). C seçeneği cümlenin tam karşılığıdır.",
            illustrationEmoji = "📲"
        ),
        Grade8TestQuestion(
            id = "th8_t13_q50",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "50. In contrast to traditional manufacturing techniques, 3D printing enables the rapid creation of complex objects with reduced waste.",
            optionA = "3D printing provides the quick and waste-free making of complicated things, similar to customary ways of manufacturing.",
            optionB = "Contrary to conventional methods, 3D printing production enables intricate objects to be created with less waste.",
            optionC = "As opposed to customary production techniques, 3D printing makes it possible to manufacture things with far less waste.",
            optionD = "3D printing allows intricate things to be instantly created with less waste, unlike conventional production methods.",
            optionE = "In comparison with 3D printing, traditional ways of manufacturing allow intricate objects to be made quickly with more waste.",
            correctOption = "D",
            explanation = "'In contrast to traditional manufacturing techniques' = geleneksel üretim yöntemlerinin aksine ('unlike conventional production methods'); 'enables the rapid creation of complex objects with reduced waste' = 3D baskı karmaşık nesnelerin daha az atıkla hızla üretilmesini sağlar ('allows intricate things to be instantly created with less waste'). D seçeneği tüm anlam unsurlarını eksiksiz aktarır.",
            illustrationEmoji = "🖨️"
        )
    )

    // =========================================================================
    // Test 14 (Questions 51 - 60): Restatement & Situations
    // =========================================================================
    val test14Questions = listOf(
        Grade8TestQuestion(
            id = "th8_t14_q51",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "51. Though modern advancements have improved our convenience of living, they have also made us more vulnerable to cyberattacks and privacy breaches.",
            optionA = "Technology has undoubtedly simplified our lives, yet it has made things complicated by allowing our personal information to be misused.",
            optionB = "Cyberattacks and privacy breaches continue to pose a significant threat to individuals and organisations in spite of the advancements in technology.",
            optionC = "As modern developments have changed our lives drastically, cyber security has become increasingly important in preserving our privacy.",
            optionD = "Had the rapid changes in technology not made our daily lives easier, we might not be as open to both online attacks and privacy violations.",
            optionE = "Modern developments have made our lives more convenient, but they have also increased our susceptibility to cyberattacks and privacy invasions.",
            correctOption = "E",
            explanation = "'Though modern advancements have improved our convenience of living' = Modern gelişmeler yaşam konforumuzu artırmış olsa da ('Modern developments have made our lives more convenient, but...'); 'they have also made us more vulnerable to cyberattacks and privacy breaches' = bizi siber saldırılara ve gizlilik ihlallerine karşı daha savunmasız hale de getirmiştir ('they have also increased our susceptibility to cyberattacks and privacy invasions'). E seçeneği tam eşdeğerdir.",
            illustrationEmoji = "🛡️"
        ),
        Grade8TestQuestion(
            id = "th8_t14_q52",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "52. If antibiotics had not been discovered, many bacterial infections that we can easily treat today would still be life-threatening.",
            optionA = "Before the discovery of antibiotics, many infections were highly incurable and posed a serious threat to some people’s lives.",
            optionB = "Antibiotics are important because they can treat most bacterial infections successfully, which saves many lives.",
            optionC = "Thanks to the discovery of antibiotics, it is now easy to cure many bacterial infections which once threatened lives.",
            optionD = "Even simple bacterial infections were life-threatening before the discovery of antibiotics, but today, all of them are easily treatable.",
            optionE = "Many infectious diseases used to be cured with antibiotics; nevertheless, treating some infections today is very hard.",
            correctOption = "C",
            explanation = "Cümle 'Antibiyotikler keşfedilmemiş olsaydı, bugün kolayca tedavi edebildiğimiz birçok bakteriyel enfeksiyon hâlâ yaşamı tehdit ediyor olurdu' demektedir. C seçeneği 'Antibiyotiklerin keşfi sayesinde, bir zamanlar hayatı tehdit eden birçok bakteriyel enfeksiyonu iyileştirmek artık kolaydır' diyerek bu anlamı tam olarak karşılar.",
            illustrationEmoji = "🩹"
        ),
        Grade8TestQuestion(
            id = "th8_t14_q53",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "53. As genetic engineering continues to advance, ethical considerations about its effects on society will remain paramount.",
            optionA = "The ethical implications of genetic engineering will always be crucial for the community, even after the field develops.",
            optionB = "Ethical problems about societal outcomes will emerge as the field of genetic engineering progresses.",
            optionC = "As genetic engineering improves, ethical issues regarding its consequences on society will be criticised.",
            optionD = "Ethical concerns regarding the societal impacts of genetic engineering will predominate as long as the field develops.",
            optionE = "Concerns regarding the potential societal impacts of genetic engineering will grow if the field develops further.",
            correctOption = "D",
            explanation = "'As genetic engineering continues to advance' = genetik mühendisliği geliştiği sürece ('as long as the field develops'); 'ethical considerations about its effects on society will remain paramount' = toplumsal etkilerine dair etik kaygılar en önemli/başat olmaya devam edecektir ('ethical concerns regarding the societal impacts of genetic engineering will predominate'). D seçeneği anlamı eksiksiz korur.",
            illustrationEmoji = "🧬"
        ),
        Grade8TestQuestion(
            id = "th8_t14_q54",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "54. Advancements in medical technology, proper nutrition, and better living conditions have considerably increased the average human lifespan.",
            optionA = "Nothing has been more influential in increasing human life expectancy than improvements in medicine, better nutrition, and higher life standards.",
            optionB = "Despite considerable progress in medical technology, nutrition, and living conditions, the average human lifespan has not notably extended.",
            optionC = "There has been a dramatic rise in our standards of living, thanks to progress in medical technology and healthier eating habits.",
            optionD = "It is the combined influence of medical technology, nutrition, and living conditions that significantly affects human life expectancy.",
            optionE = "Human life expectancy has increased significantly due to improvements in medical technology, better living standards, and eating right.",
            correctOption = "E",
            explanation = "'Advancements in medical technology, proper nutrition, and better living conditions' = tıbbi teknolojideki gelişmeler, doğru beslenme ve daha iyi yaşam koşulları ('improvements in medical technology, better living standards, and eating right'); 'have considerably increased the average human lifespan' = ortalama insan ömrünü önemli ölçüde artırmıştır ('Human life expectancy has increased significantly due to...'). E seçeneği tam eşleşir.",
            illustrationEmoji = "🩺"
        ),
        Grade8TestQuestion(
            id = "th8_t14_q55",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "55. In renewable energy, engineers prioritise advanced solar panel designs to capture more sunlight rather than depending solely on fossil fuels.",
            optionA = "Engineers in renewable energy rely only on fossil fuels while developing new solar panel technologies to obtain more sunlight.",
            optionB = "Instead of using only fossil fuels, renewable energy engineers focus on advanced solar panels in order to collect more sunlight.",
            optionC = "Renewable energy engineers prioritise solar panel designs, making use of sunlight to reduce reliance on fossil fuels.",
            optionD = "Engineers in renewable energy aim to minimise the use of fossil fuels by prioritising exclusively solar power and using more sunlight.",
            optionE = "Renewable energy engineers prefer using sophisticated solar panels to get more sunlight but also work on fossil fuels.",
            correctOption = "B",
            explanation = "'rather than depending solely on fossil fuels' = yalnızca fosil yakıtlara bağımlı olmak yerine ('Instead of using only fossil fuels'); 'engineers prioritise advanced solar panel designs to capture more sunlight' = yenilenebilir enerji mühendisleri daha fazla güneş ışığı toplamak için gelişmiş güneş panellerine odaklanmaktadır ('renewable energy engineers focus on advanced solar panels in order to collect more sunlight'). B seçeneği birebir karşılıktır.",
            illustrationEmoji = "☀️"
        ),
        Grade8TestQuestion(
            id = "th8_t14_q56",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "49. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "56. Smart devices have transformed into extraordinary companions that not only receive calls but also serve as personal health consultants.",
            optionA = "Apart from receiving calls, smart gadgets have become unusual companions that also act as advisors for personal health.",
            optionB = "Smartphones, which are amazing companions, have the capability to both receive calls and provide consultation on health issues.",
            optionC = "Digital devices have expanded their role as companions by making and receiving calls in addition to providing health consulting.",
            optionD = "Thanks to advancements in technology, smart devices have become companions that can receive calls and provide health services.",
            optionE = "Electronic devices that receive calls have become incredible companions by serving as personal health consultants.",
            correctOption = "A",
            explanation = "'Smart devices have transformed into extraordinary companions' = akıllı cihazlar sıra dışı yol arkadaşlarına dönüşmüştür ('smart gadgets have become unusual companions'); 'not only receive calls but also serve as personal health consultants' = sadece çağrı almakla kalmayıp kişisel sağlık danışmanı olarak da hizmet vermektedir ('Apart from receiving calls... also act as advisors for personal health'). A seçeneği eşanlamlı ifadelerle cümlenin tam aktarımıdır.",
            illustrationEmoji = "⌚"
        ),
        Grade8TestQuestion(
            id = "th8_t14_q57",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "57. You are a marketing manager for a company that has recently launched an online campaign for a new product. However, you have noticed that the campaign has not generated the expected sales. The social media adverts are receiving very few clicks. You want to find out the reasons for this situation in the board meeting so that these problems can be solved quickly. So you say: ----",
            optionA = "Our product is too new. We just need to wait until the market becomes more familiar with the product.",
            optionB = "We have spent too much money on this commercial, and the outcome is obviously disappointing.",
            optionC = "I believe we need to analyse and address the potential causes of failure to meet our audience’s preferences.",
            optionD = "I’ve told you many times that offline marketing efforts, like billboards and printed adverts, are always effective.",
            optionE = "We must instantly enhance a new product in order to re-engage our clients and regain their trust.",
            correctOption = "C",
            explanation = "Pazarlama müdürüsünüz ve online kampanyanın beklentileri karşılamama nedenlerini yönetim kurulu toplantısında tespit edip hızla çözmek istiyorsunuz. C seçeneği 'Hedef kitlemizin tercihlerini karşılayamamamızın olası nedenlerini analiz etmemiz ve ele almamız gerektiğine inanıyorum' diyerek bu yapıcı ve analitik yaklaşımı ifade eder.",
            illustrationEmoji = "📊"
        ),
        Grade8TestQuestion(
            id = "th8_t14_q58",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "58. You are the CEO of a company developing artificial intelligence (AI) solutions for healthcare. Your team has been working tirelessly on an AI-powered diagnostic tool that will revolutionise early disease detection. However, after recent setbacks in the project, morale among your employees is low, and productivity has started to decrease. To motivate your team, you say: ----",
            optionA = "There is no need to continue investing resources in a project that’s not producing results.",
            optionB = "I’d like to thank you all for your exceptional talent in making simple tasks overly complex.",
            optionC = "I understand your request for a pay raise, but we can only consider it once the project is completed.",
            optionD = "I’m fed up with the lack of concentration I’ve seen lately. Why don’t you look for another job?",
            optionE = "Despite the challenges, our vision remains clear, and together, we can overcome any obstacle.",
            correctOption = "E",
            explanation = "Ekibinizin morali bozulmuş ve üretkenlik düşmüştür. Bir CEO olarak ekibinizi motive etmek ('To motivate your team') istiyorsunuz. E seçeneğindeki 'Tüm zorluklara rağmen vizyonumuz nettir ve birlikte her türlü engeli aşabiliriz' sözü güçlü bir liderlik ve motivasyon ifadesidir.",
            illustrationEmoji = "💪"
        ),
        Grade8TestQuestion(
            id = "th8_t14_q59",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "59. You are a chemist working late in your lab on an experiment. As you carefully mix a new combination of compounds, a vivid, unexpected colour change occurs, illuminating the entire lab with an eerie glow. This is not like anything you have seen before. It seems like a significant discovery. You quickly decide to share this with your team. So you say in an excited manner: ----",
            optionA = "Guys, something incredible just happened! I’ve found something new. Let’s check this out immediately!",
            optionB = "Guess what, folks! The lab just got a whole lot more interesting. Who’s up for a little party?",
            optionC = "Hello, everyone. I’ve encountered an unexpected reaction. Would anyone be available to help tomorrow?",
            optionD = "Attention, everyone! We have a dangerous situation here. I need all hands on deck as soon as possible.",
            optionE = "Ugh, guys, I can’t find what I’m looking for. Perhaps it’s time to come together and rethink our strategy.",
            correctOption = "A",
            explanation = "Laboratuvarda beklenmedik muazzam bir reaksiyon keşfettiniz ve bunu ekibinizle heyecanlı bir şekilde ('say in an excited manner') paylaşmak istiyorsunuz. A seçeneği 'Arkadaşlar, az önce inanılmaz bir şey oldu! Yeni bir şey buldum. Hemen buna bir bakalım!' diyerek bu heyecanı tam olarak yansıtır.",
            illustrationEmoji = "⚗️"
        ),
        Grade8TestQuestion(
            id = "th8_t14_q60",
            unitTitle = "Theme 8: Science & Technology",
            promptText = "57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "60. You are at a tech store, considering buying a new tablet. The salesperson approaches you and offers an extended warranty plan for an additional cost. You remember reading mixed reviews about the warranty service. Moreover, you need to buy a stylus and a screen protector, so you do not want to spend extra money. By stating your reasons, you kindly decline the offer. So you say: ----",
            optionA = "Okay, I’ll take the warranty extension. Would you include a case and a pair of headphones too?",
            optionB = "Thanks, but I’m uncertain about the warranty’s effectiveness, and I’m also getting some accessories, so I’ll pass.",
            optionC = "Money is not an issue, but I’m pretty meticulous with my tech stuff, so I don’t think I’ll need it.",
            optionD = "Look, I don’t have enough cash for all these extras. Just give me the tablet, and stop bothering me.",
            optionE = "I appreciate your help, but I’m actually planning to buy a new smartphone as well, so I’ll have to skip the extras for now.",
            correctOption = "B",
            explanation = "Genişletilmiş garanti teklifini gerekçelerinizi belirterek (garanti hakkındaki karışık yorumlar ve ek aksesuar alacağınız için fazla harcamak istememeniz) nazikçe reddetmeniz istenmektedir. B seçeneğindeki 'Teşekkürler, ancak garantinin etkililiği konusunda emin değilim ve ayrıca bazı aksesuarlar da alıyorum, bu yüzden almayayım' ifadesi her iki gerekçeyi de nazikçe belirtir.",
            illustrationEmoji = "💳"
        )
    )

}
