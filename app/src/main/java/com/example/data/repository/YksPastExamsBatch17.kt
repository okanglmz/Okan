package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * YksPastExamsBatch17 contains Batch 17 of official YKS/YDT past exam questions.
 * - Test 49: Questions 12 - 21 (2020-2022 YDT Verilen Durumda Söylenecek Söz / Situation III)
 * - Test 50: Questions 22 - 31 (2022-2023 YDT Verilen Durumda Söylenecek Söz / Situation IV)
 * - Test 51: Questions 32 - 41 (2024-2026 YDT Verilen Durumda Söylenecek Söz / Situation V)
 */
object YksPastExamsBatch17 {

    private const val SITUATION_PROMPT = "Verilen durumda söylenmiş olabilecek sözü bulunuz."

    // --- TEST 49: 2020-2022 YDT Verilen Durumda Söylenecek Söz / Situation III (Sorular 12 - 21) ---
    val test49Questions: List<Grade8TestQuestion> = listOf(
        // Situation 12: Upstairs neighbour loud party 1 a.m. exam tomorrow (2020-YDT Soru 12)
        Grade8TestQuestion(
            id = "yks_p_t49_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 49 (2020-2022 YDT Durum / Situation III)",
            promptText = SITUATION_PROMPT,
            questionText = "It is 1 a.m. and you have an important exam tomorrow but your upstairs neighbour is having a party with lots of people. Although you warned them an hour ago, they are still very loud. You go upstairs again and say angrily: ----\n\n12. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2020-YDT)",
            optionA = "I’m really upset that you didn’t invite me to your party.",
            optionB = "If this party doesn’t end in ten minutes, I’m calling the cops.",
            optionC = "I wouldn’t do this to you if you had something important to do the next day.",
            optionD = "I really miss my old neighbours. They knew how to throw a party.",
            optionE = "This party is lame. All these people, but no one to talk to.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Gece saat 1 ve yarın önemli bir sınavınız varken üst komşunuz gürültülü bir parti veriyor. Bir saat önce uyarmanıza rağmen ses devam ediyor. Yukarı çıkıp öfkeyle (angrily) söyleyeceğiniz söz B seçeneğindeki \"If this party doesn’t end in ten minutes, I’m calling the cops.\" (Bu parti on dakika içinde bitmezse polisi arıyorum) uyarısıdır.",
            illustrationEmoji = "🎉"
        ),

        // Situation 13: Friend exhibition at cafe, best friend declines, express disappointment (2020-YDT Soru 13)
        Grade8TestQuestion(
            id = "yks_p_t49_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 49 (2020-2022 YDT Durum / Situation III)",
            promptText = SITUATION_PROMPT,
            questionText = "You unexpectedly have a free weekend and you heard that a friend has an exhibition of her paintings at a café. You are eager to go and you invite your best friend to join you. He says he does not like such activities. So you say to express your disappointment: ----\n\n13. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2020-YDT)",
            optionA = "Even if you didn’t like the idea of an exhibition, you could at least join me just to make me happy. I felt excited about it.",
            optionB = "I enjoyed it a lot when I last went there. She is a great artist. I think we should give it a try.",
            optionC = "I’m so indecisive about it. What do you think we should do then if we don’t go to the exhibition?",
            optionD = "I obviously chose a wrong activity for us. It’ll be a total waste of time. What can we do instead?",
            optionE = "I’ve been meaning to go to this exhibition for weeks and you know it. Why do you always ruin my plans?",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Bir arkadaşınızın kafedeki sergisine en yakın arkadaşınızı davet ettiniz ancak o bu tür aktiviteleri sevmediğini söyledi. Hayal kırıklığınızı dile getirmek (express your disappointment) için A seçeneğindeki \"Even if you didn’t like the idea of an exhibition, you could at least join me just to make me happy. I felt excited about it.\" (Sergi fikrini sevmemiş olsan bile en azından beni mutlu etmek için gelebilirdin. Çok heyecanlanmıştım) sözü en uygundur.",
            illustrationEmoji = "🎨"
        ),

        // Situation 14: Job interview running late, friend offers ride, accept gratefully (2020-YDT Soru 14)
        Grade8TestQuestion(
            id = "yks_p_t49_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 49 (2020-2022 YDT Durum / Situation III)",
            promptText = SITUATION_PROMPT,
            questionText = "You have a job interview but it is on the other side of the town. You’re running a bit late. One of your friends has a car and offers you a ride to the interview. You accept the offer and gratefully say: ----\n\n14. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2020-YDT)",
            optionA = "You really don’t have to. I can just take the bus.",
            optionB = "I really appreciate your offer, but thanks. I can probably make it if I run.",
            optionC = "Thanks, this helps me a lot! I would miss the interview if I took the bus.",
            optionD = "Please do! I helped you wash your car, so you actually owe me now.",
            optionE = "Maybe I’ll just take the subway, it’s faster and cheaper.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Mülakata geç kalıyorsunuz, arkadaşınız arabasıyla bırakmayı teklif ediyor. Teklifi kabul edip minnettarlıkla (gratefully) C seçeneğindeki \"Thanks, this helps me a lot! I would miss the interview if I took the bus.\" (Teşekkürler, bu bana çok yardımcı olur! Otobüse binseydim mülakatı kaçırırdım) dersiniz.",
            illustrationEmoji = "🚗"
        ),

        // Situation 15: Friend borrowed money long ago, need money without upsetting (2020-YDT Soru 15)
        Grade8TestQuestion(
            id = "yks_p_t49_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 49 (2020-2022 YDT Durum / Situation III)",
            promptText = SITUATION_PROMPT,
            questionText = "A friend of yours borrowed some money from you a really long time ago and still has not paid you back. You are really close friends and you think he has simply forgotten. You don’t want to upset him but want to make him understand that you now need the money, so you say: ----\n\n15. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2020-YDT)",
            optionA = "You always do this. You’re constantly asking for money but you never pay it back. I always have to remind you of it.",
            optionB = "Please pay back the money you borrowed as soon as possible. Otherwise, I’ll hire a lawyer and take you to court!",
            optionC = "Remember I lent you some money a while ago? Don’t you think it’s time you paid it back? It’s been ages!",
            optionD = "I hate to bring this up, but I don’t think I’ll be able to afford my expenses this month. So, is it possible for you to return the money you borrowed soon?",
            optionE = "Do you remember when I lent you that money? It’s been so long, and I don’t think I need it back anymore. So, don’t worry about it.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Yakın arkadaşınız borcunu unutmuş. Onu üzmeden paraya ihtiyacınız olduğunu anlatmak istiyorsunuz. D seçeneğindeki \"I hate to bring this up, but I don’t think I’ll be able to afford my expenses this month. So, is it possible for you to return the money you borrowed soon?\" ifadesi kibar, kırmayan ve ihtiyacı nazikçe belirten en uygun ifadedir.",
            illustrationEmoji = "💰"
        ),

        // Situation 16: Neighbours parking in your space, manager, completely furious (2021-YDT Soru 16)
        Grade8TestQuestion(
            id = "yks_p_t49_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 49 (2020-2022 YDT Durum / Situation III)",
            promptText = SITUATION_PROMPT,
            questionText = "Your new neighbours keep parking their car in the place assigned to your flat rather than using their own space, because yours is more convenient for them. You have nicely reminded them that it is not their parking space and you have even had the apartment manager remind them, but they just do not seem to care. Completely furious by this point, you go to the apartment manager and say: ----\n\n16. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2021-YDT)",
            optionA = "My new neighbours have been using my parking space. Can you please remind them not to use it anymore?",
            optionB = "You’ve got to do something else! This situation is driving me crazy! Obviously reminding them isn’t enough!",
            optionC = "I’ve tried to warn them myself, but they don’t seem to listen to me. Maybe you could ask them to move their car.",
            optionD = "You are so rude and disrespectful! Why do you continue ignoring me?",
            optionE = "I think the new neighbours and I have a small problem. Maybe you would be able to help us sort it all out.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Yeni komşularınız park yerinizi işgal etmeye devam ediyor. Daha önce kibarca uyardınız, yöneticiye de söylettiniz ama umursamadılar. Artık tamamen öfkeden deliye dönmüş durumdasınız (completely furious). Yöneticiye B seçeneğindeki \"You’ve got to do something else! This situation is driving me crazy! Obviously reminding them isn’t enough!\" (Başka bir şey yapmalısınız! Bu durum beni çıldırtıyor! Belli ki hatırlatmak yetmiyor!) dersiniz.",
            illustrationEmoji = "🚗"
        ),

        // Situation 17: Little daughter's first day school, encourage her (2021-YDT Soru 17)
        Grade8TestQuestion(
            id = "yks_p_t49_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 49 (2020-2022 YDT Durum / Situation III)",
            promptText = SITUATION_PROMPT,
            questionText = "It is your little daughter’s first day at school. However, she is very nervous about making new friends. You want to show that you understand her and also you want her to socialise and have fun. So you say to encourage her: ----\n\n17. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2021-YDT)",
            optionA = "I know it is sometimes difficult to make new friends at school, but can’t you at least try it for me?",
            optionB = "While I was a student, I always had lots of friends and we would enjoy ourselves a lot! I still see some of them.",
            optionC = "Why don’t you just relax? If you don’t like them, you don’t have to talk to them!",
            optionD = "I know how you feel, but when you have friends around you, you can do many enjoyable activities!",
            optionE = "Never mind! You are such a lovely girl, you don’t need many friends.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Küçük kızınız okulun ilk gününde arkadaş edinmekten çekiniyor. Onu anladığınızı gösterip (I know how you feel) sosyalleşip eğlenmesi için cesaretlendirmek (encourage her) istiyorsunuz. D seçeneğindeki \"I know how you feel, but when you have friends around you, you can do many enjoyable activities!\" cümlesi hem empati hem de arkadaşlığın keyifli yönünü vurgulayarak cesaret verir.",
            illustrationEmoji = "🎒"
        ),

        // Situation 18: Ill over weekend, ask 1-day extension, respond politely (2021-YDT Soru 18)
        Grade8TestQuestion(
            id = "yks_p_t49_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 49 (2020-2022 YDT Durum / Situation III)",
            promptText = SITUATION_PROMPT,
            questionText = "You had to hand in an assignment on Monday, but you were ill over the weekend and so you ask for a one-day extension. Your teacher asks why you are requesting extra time. You want to respond politely, so you say: ----\n\n18. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2021-YDT)",
            optionA = "Here’s the doctor’s note. If you read it, you’ll know why.",
            optionB = "I’m really very sorry. I was quite ill over the weekend.",
            optionC = "Yes, I should have handed in the assignment yesterday.",
            optionD = "I was really ill. Can’t you tell by the way I look today?",
            optionE = "I think you’re one of the best teachers at our school.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Hafta sonu hasta olduğunuz için ödevinize bir günlük ek süre istediniz. Öğretmeniniz neden ek süre istediğinizi sorduğunda kibarca yanıt vermek (respond politely) istiyorsunuz. B seçeneğindeki \"I’m really very sorry. I was quite ill over the weekend.\" (Gerçekten çok üzgünüm. Hafta sonu oldukça hastaydım) son derece nazik ve durumu açıklayan doğru ifadedir.",
            illustrationEmoji = "🤒"
        ),

        // Situation 19: Brother asks for mobile, strict budget, decline for now (2021-YDT Soru 19)
        Grade8TestQuestion(
            id = "yks_p_t49_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 49 (2020-2022 YDT Durum / Situation III)",
            promptText = SITUATION_PROMPT,
            questionText = "You have just started working at a small successful company. One day, your brother calls and asks you to buy him a new mobile. However, with utilities, rent, and other expenses, you are on a strict budget. So you have to decline for now: ----\n\n19. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2021-YDT)",
            optionA = "I’m sorry but money is a bit tight at the moment. I promise I’ll get you one as soon as things start to look up.",
            optionB = "It all depends on the model you want. I won’t get you an expensive one if you’re just going to change it in a couple of months.",
            optionC = "Since we live together and share the expenses, you should be aware that we can’t afford a new mobile now.",
            optionD = "If you cannot bear the expense of a new mobile yourself, I suggest you work harder and get a high-paying job like mine.",
            optionE = "I don’t have much money right now, but I’ll call our parents and ask them to buy you a new mobile.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Kardeşiniz telefon istiyor ancak kiranız ve faturalarınız yüzünden bütçeniz sıkışık. Şimdilik reddetmek (decline for now) istiyorsunuz. A seçeneğindeki \"I’m sorry but money is a bit tight at the moment. I promise I’ll get you one as soon as things start to look up.\" (Üzgünüm ama şu an param biraz kısıtlı. Durumlar düzelir düzelmez sana bir tane alacağıma söz veriyorum) durumu açıklar ve şimdilik nazikçe reddeder.",
            illustrationEmoji = "📱"
        ),

        // Situation 20: Friend painting overly confident, make fun of her (2021-YDT Soru 20)
        Grade8TestQuestion(
            id = "yks_p_t49_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 49 (2020-2022 YDT Durum / Situation III)",
            promptText = SITUATION_PROMPT,
            questionText = "Your friend has recently started painting. Although she is not really good at it, she is overly confident about her work. She shows you one of her paintings and asks your opinion so you say making fun of her: ----\n\n20. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2021-YDT)",
            optionA = "It would be considered a masterpiece if you were a three-year-old kindergarten student.",
            optionB = "I’m really happy for you. You’ve found a hobby that you’re happy with.",
            optionC = "This is garbage. You’ve been taking lessons for a month and this is all you can do?",
            optionD = "I think you need to take more lessons to be a good painter.",
            optionE = "Even if you’ve just started, you did good enough. It’s not too bad.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Arkadaşınız resim yapmada iyi olmamasına rağmen aşırı özgüvenlidir ve fikrinizi sorar. Siz de onunla alay ederek / dalga geçerek (making fun of her) A seçeneğindeki gibi esprili bir iğnelemeyle \"It would be considered a masterpiece if you were a three-year-old kindergarten student.\" (Üç yaşında bir anaokulu öğrencisi olsaydın bu bir şaheser sayılırdı) dersiniz.",
            illustrationEmoji = "🎨"
        ),

        // Situation 21: Friend hiking in wild animal area, warn to be careful (2022-YDT Soru 21)
        Grade8TestQuestion(
            id = "yks_p_t49_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 49 (2020-2022 YDT Durum / Situation III)",
            promptText = SITUATION_PROMPT,
            questionText = "Your friend is planning a hike in an area which is well-known for wild animals, such as bears, wolves, and snakes. Because of the dangers they pose, you want to warn your friend to be careful, so you say: ----\n\n21. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2022-YDT)",
            optionA = "That area is known to have wild animals. Hope you can see some of them!",
            optionB = "You know there are wild animals in that area. Don’t call me if you get into trouble.",
            optionC = "Take your camera so you can be sure to capture any wild animals you see on film.",
            optionD = "Stay alert while you’re there, and especially look out for wild animals in the area.",
            optionE = "Don’t worry if you see any wild animals. I’m sure if you ignore them, they’ll ignore you.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Arkadaşınız ayı, kurt ve yılan gibi vahşi hayvanların bulunduğu bir bölgede doğa yürüyüşü planlıyor. Onu dikkatli olması konusunda uyarmak (warn your friend to be careful) istiyorsunuz. D seçeneğindeki \"Stay alert while you’re there, and especially look out for wild animals in the area.\" (Oradayken tetikte ol ve özellikle bölgedeki vahşi hayvanlara karşı dikkatli ol) tam bir uyarı cümlesidir.",
            illustrationEmoji = "🐻"
        )
    )

    // --- TEST 50: 2022-2023 YDT Verilen Durumda Söylenecek Söz / Situation IV (Sorular 22 - 31) ---
    val test50Questions: List<Grade8TestQuestion> = listOf(
        // Situation 22: Ugly prom dress, tell truth without offending (2022-YDT Soru 22)
        Grade8TestQuestion(
            id = "yks_p_t50_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 50 (2022-2023 YDT Durum / Situation IV)",
            promptText = SITUATION_PROMPT,
            questionText = "Your friend is shopping for a dress for the school prom and has just tried on a dress which is really ugly. She likes the dress so much, but when she asks you your opinion of the dress, you want to tell her the truth. So trying not to offend her, you say: ----\n\n22. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2022-YDT)",
            optionA = "I don’t think that’s a good choice of dress for the school prom. Why don’t you try some others?",
            optionB = "To be honest, the dress looks great on you. But isn’t it a bit revealing?",
            optionC = "I can’t say anything really. You know I have a poor taste in fashion.",
            optionD = "It’s too expensive for such a plain and unattractive dress. Don’t you think so?",
            optionE = "Your parents would never allow you to put on that dress for the prom. Let’s keep looking for a better one, shall we?",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Arkadaşınız çok çirkin bir mezuniyet elbisesini beğenip fikrinizi sordu. Onu kırmadan gerçeği söylemek (trying not to offend her, tell her the truth) istiyorsunuz. A seçeneğindeki \"I don’t think that’s a good choice of dress for the school prom. Why don’t you try some others?\" (Bunun okul mezuniyeti için iyi bir elbise seçimi olduğunu düşünmüyorum. Neden diğerlerini denemiyorsun?) hem gerçeği söyler hem de kırmadan başka alternatiflere yönlendirir.",
            illustrationEmoji = "👗"
        ),

        // Situation 23: Found friend's old book in attic, apologise (2022-YDT Soru 23)
        Grade8TestQuestion(
            id = "yks_p_t50_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 50 (2022-2023 YDT Durum / Situation IV)",
            promptText = SITUATION_PROMPT,
            questionText = "While cleaning up your room in the attic, you find an old book which belonged to a friend. You realise that you were supposed to give it back to her months ago. So you call her to apologise: ----\n\n23. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2022-YDT)",
            optionA = "I apologise deeply for my mistake. However, you should have reminded me to give back your book.",
            optionB = "I’m sorry to disturb you, but could you possibly return the book that I lent you a few months ago?",
            optionC = "I would say I’m sorry, but since we are really close friends and know each other well, I know you’ll let this one go.",
            optionD = "I regret to inform you that I have lost your book. However, I will buy you an exact copy to compensate for my mistake.",
            optionE = "I’m so sorry for not returning your book on time, I forgot all about it. I’ll get it back to you as soon as I see you.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Çatı katını temizlerken arkadaşınızın aylar önce vermeniz gereken kitabını buldunuz. Arayıp özür dilemek (call her to apologise) istiyorsunuz. E seçeneğindeki \"I’m so sorry for not returning your book on time, I forgot all about it. I’ll get it back to you as soon as I see you.\" (Kitabını zamanında geri vermediğim için çok özür dilerim, tamamen unutmuşum. Seni görür görmez geri vereceğim) en eksiksiz ve içten özürdür.",
            illustrationEmoji = "📖"
        ),

        // Situation 24: Employee constantly late, repeated warnings, fire him (2022-YDT Soru 24)
        Grade8TestQuestion(
            id = "yks_p_t50_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 50 (2022-2023 YDT Durum / Situation IV)",
            promptText = SITUATION_PROMPT,
            questionText = "One of your workers is always late for work. You’ve already warned him several times, but he still keeps coming in late. Finally, you decide you need to fire him. You ask him to come to your office and say: ----\n\n24. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2022-YDT)",
            optionA = "Despite repeated warnings, you continue to be late. So, I’m sorry to inform you that you have been terminated from your position.",
            optionB = "We are actually content with your punctuality, but I’m sorry to say to that you have been made redundant at work.",
            optionC = "This is the last time you will be warned about coming to work late. The next time, you will directly be sacked.",
            optionD = "If I were you, I wouldn’t be late for work in the future. The other employees think you are getting preferred treatment from me and it’s making my job more difficult.",
            optionE = "If anyone asks, you can put the blame on me for your coming late. They can’t fire me as I am your boss.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Çalışanınızı defalarca uyardınız ancak geç kalmaya devam etti ve onu işten çıkarmaya (fire him) karar verdiniz. Odaya çağırıp A seçeneğindeki \"Despite repeated warnings, you continue to be late. So, I’m sorry to inform you that you have been terminated from your position.\" (Tekrarlanan uyarılara rağmen geç kalmaya devam ediyorsunuz. Bu nedenle üzülerek pozisyonunuzun sonlandırıldığını bildirmek durumundayım) dersiniz.",
            illustrationEmoji = "💼"
        ),

        // Situation 25: Laptop battery malfunctioning, customer service refund (2022-YDT Soru 25)
        Grade8TestQuestion(
            id = "yks_p_t50_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 50 (2022-2023 YDT Durum / Situation IV)",
            promptText = SITUATION_PROMPT,
            questionText = "You ordered a laptop from an online computer company. When you receive your new laptop, you notice that its battery does not seem to function properly. So you call their customer service line and politely ask for a refund: ----\n\n25. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2022-YDT)",
            optionA = "The laptop I just got seems to have some kind of problem. Could I possibly get my money back?",
            optionB = "My laptop is not working properly. I think you should send me a replacement as soon as possible.",
            optionC = "I would like to speak to your manager, urgently. It’s about the laptop I recently bought.",
            optionD = "If I don’t get my money back immediately, you will be hearing from my lawyer!",
            optionE = "It’s unfortunate that the laptop I bought has problems. Still, I know you did your best.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Yeni aldığınız dizüstü bilgisayarın bataryası düzgün çalışmıyor ve müşteri hizmetlerini arayıp kibarca para iadesi istemek (politely ask for a refund) istiyorsunuz. A seçeneğindeki \"The laptop I just got seems to have some kind of problem. Could I possibly get my money back?\" (Yeni aldığım dizüstü bilgisayarda bir sorun var gibi görünüyor. Paramı geri almam mümkün olabilir mi?) son derece kibar bir iade talebidir.",
            illustrationEmoji = "💻"
        ),

        // Situation 26: High school reunion shoes heels too high, suggest politely (2023-YDT Soru 26)
        Grade8TestQuestion(
            id = "yks_p_t50_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 50 (2022-2023 YDT Durum / Situation IV)",
            promptText = SITUATION_PROMPT,
            questionText = "A friend of yours is going to her high school reunion party. She has just tried on some fancy shoes and asks your opinion about them. You don’t like them because you think the heels are far too high. You suggest politely: ----\n\n26. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2023-YDT)",
            optionA = "You can’t even walk with these shoes on! If you buy them, you’ll fall down and look foolish at the party.",
            optionB = "It’s not worth buying new shoes for this occasion. You already have several nice pairs at home.",
            optionC = "I think these might be a little bit too high for you. Why don’t you try that pair over there?",
            optionD = "Why are you even going to this party if you don’t have a suitable pair of shoes to wear?",
            optionE = "Let’s come back and try on these shoes later after you’ve learned how to walk in heels.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Arkadaşınızın denediği ayakkabının topuklarını çok yüksek buldunuz ve kibarca bir öneride bulunmak (suggest politely) istiyorsunuz. C seçeneğindeki \"I think these might be a little bit too high for you. Why don’t you try that pair over there?\" (Sanırım bunlar senin için biraz fazla yüksek olabilir. Neden şuradaki çifti denemiyorsun?) hem nazik bir eleştiri hem de yapıcı bir öneri sunar.",
            illustrationEmoji = "👠"
        ),

        // Situation 27: Forgot friend's birthday, appropriate apology (2023-YDT Soru 27)
        Grade8TestQuestion(
            id = "yks_p_t50_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 50 (2022-2023 YDT Durum / Situation IV)",
            promptText = SITUATION_PROMPT,
            questionText = "Your friend celebrated his birthday but you have been busy and failed to wish him a happy birthday. Afraid you’ve hurt his feelings, you want to extend an appropriate apology to him, so you say: ----\n\n27. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2023-YDT)",
            optionA = "I’ve been terribly busy recently. I’m so sorry I forgot your birthday. Could you forgive me?",
            optionB = "I’m so sorry I couldn’t be there to eat your birthday cake. What kind was it?",
            optionC = "If I kept a calendar, I could remember important events like your birthday, don’t you think?",
            optionD = "I’m sorry that I have a life of my own. You’re always so sensitive about such things, aren’t you?",
            optionE = "Well, it’s okay that I forgot your birthday this time around. There’s always next year, right?",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Arkadaşınızın doğum gününü kutlamayı unuttunuz, kırıldığından endişelenip uygun bir özür dilemek (extend an appropriate apology) istiyorsunuz. A seçeneğindeki \"I’ve been terribly busy recently. I’m so sorry I forgot your birthday. Could you forgive me?\" (Son zamanlarda korkunç derecede meşguldüm. Doğum gününü unuttuğum için çok üzgünüm. Beni affedebilir misin?) içten ve uygun bir özür ifadesidir.",
            illustrationEmoji = "🎂"
        ),

        // Situation 28: Lazy group mate, warn in serious manner (2023-YDT Soru 28)
        Grade8TestQuestion(
            id = "yks_p_t50_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 50 (2022-2023 YDT Durum / Situation IV)",
            promptText = SITUATION_PROMPT,
            questionText = "One of your group mates is being lazy in preparing the group project, which is due in five days. You tried to drop some hints on collaborative work but he just ignored those remarks. The other group members asked you to warn him one last time, so you say in a serious manner: ----\n\n28. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2023-YDT)",
            optionA = "Unless you’re willing to work, we’ll get really upset.",
            optionB = "We have someone else to help us out. So, you don’t need to bother.",
            optionC = "Don’t worry. We won’t tell the teacher you’re not working.",
            optionD = "We don’t get why you’re so lazy. Can’t you try harder?",
            optionE = "If you don’t help us with the project, you’ll be out and fail the project.",
            correctOption = "E",
            explanation = "Doğru Cevap: E. Projeye 5 gün kalmış ve grup arkadaşınız tembellik yapıp imaları görmezden geliyor. Diğer üyeler sizden onu son kez ciddi bir şekilde uyarmanızı (warn him one last time in a serious manner) istedi. E seçeneğindeki \"If you don’t help us with the project, you’ll be out and fail the project.\" (Projeyle bize yardım etmezsen gruptan çıkarılacaksın ve projeden kalacaksın) net, kesin ve ciddi bir son uyarıdır.",
            illustrationEmoji = "👥"
        ),

        // Situation 29: Daughter leave school for vlogging, balance school & vlogs (2023-YDT Soru 29)
        Grade8TestQuestion(
            id = "yks_p_t50_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 50 (2022-2023 YDT Durum / Situation IV)",
            promptText = SITUATION_PROMPT,
            questionText = "Your daughter is a bright high-school student and also into vlog videos on the Internet. One day, she comes up to you and says that she wants to leave the school and become a full-time vlogger. You want to show respect to her decisions and also you are aware of the importance of education. So you say: ----\n\n29. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2023-YDT)",
            optionA = "You know what? There are many successful figures in history with very little education background. I support you on your decision.",
            optionB = "It’s perfectly fine to do the thing you love the most, but your education cannot be put off. I think it’d be better if you build up a balance between school and vlogs.",
            optionC = "I know assignments and presentations at school can be challenging but being a vlogger is also not as easy as it sounds.",
            optionD = "I’ve read an article about how much money vloggers make and got shocked! I think it’s best to work towards that ambition of yours.",
            optionE = "It’s your life, your decisions. We can arrange an online education for you to improve your vlogs. You should be the best at whatever you do.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Kızınız tam zamanlı vlogger olmak için okulu bırakmak istiyor. Siz hem onun hevesine saygı duymak hem de eğitimin önemini vurgulamak istiyorsunuz. B seçeneğindeki \"It’s perfectly fine to do the thing you love the most, but your education cannot be put off. I think it’d be better if you build up a balance between school and vlogs.\" cümlesi hem sevdiği şeyi yapmasını onaylar hem de eğitimin ertelenemeyeceğini belirterek denge kurmasını öğütler.",
            illustrationEmoji = "📹"
        ),

        // Situation 30: Spain friend, ask exact pronunciation politely (2023-YDT Soru 30)
        Grade8TestQuestion(
            id = "yks_p_t50_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 50 (2022-2023 YDT Durum / Situation IV)",
            promptText = SITUATION_PROMPT,
            questionText = "You have recently arrived at your host university with a study-abroad program. You have made a friend from Spain but you are not sure how to pronounce her name. So you politely ask her: ----\n\n30. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2023-YDT)",
            optionA = "I’m sorry. Could you please tell me the exact pronunciation of your name?",
            optionB = "Your name is so long and difficult to say, do you often have problems with how people pronounce it?",
            optionC = "Are all Spanish names as melodic sounding as yours?",
            optionD = "Would you like me to teach you how to correctly pronounce my name?",
            optionE = "Do you often get upset when people mispronounce your name?",
            correctOption = "A",
            explanation = "Doğru Cevap: A. İspanyol arkadaşınızın isminin nasıl telaffuz edildiğinden emin değilsiniz ve ona kibarca sormak (politely ask her) istiyorsunuz. A seçeneğindeki \"I’m sorry. Could you please tell me the exact pronunciation of your name?\" (Kusura bakma, adının tam telaffuzunu bana söyleyebilir misin lütfen?) doğrudan ve son derece kibar bir sorudur.",
            illustrationEmoji = "🇪🇸"
        ),

        // Situation 31: Colleague uncomfortable assignment, comfort him & avoid doing work (2023-YDT Soru 31)
        Grade8TestQuestion(
            id = "yks_p_t50_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 50 (2022-2023 YDT Durum / Situation IV)",
            promptText = SITUATION_PROMPT,
            questionText = "One of your colleagues has been given an assignment that he’s not comfortable with. He asks you whether you can help him. But you also sense that he tries to make you do most of the work for him. To comfort him and also avoid doing the work, you say: ----\n\n31. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2023-YDT)",
            optionA = "Why don’t you ask for help from someone else? I get highly anxious when my workload increases.",
            optionB = "You know you can handle this. As long as you follow the guidelines that I gave you, you’ll be successful.",
            optionC = "You guys can’t get anything done around here. I wonder how you could survive a day without me.",
            optionD = "I’ll help you one last time, but you have to trust in yourself and take action, or you’ll always depend on others.",
            optionE = "If you come up to me with this sort of thing again, I’ll tell the manager that you’re not fit for this job.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. İş arkadaşınız zorlandığı bir görevde yardım istiyor ama işin çoğunu size yaptırmaya çalışıyor. Onu hem rahatlatmak/güven vermek (comfort him) hem de işi kendiniz yapmaktan kaçınmak (avoid doing the work) istiyorsunuz. B seçeneğindeki \"You know you can handle this. As long as you follow the guidelines that I gave you, you’ll be successful.\" (Bunun üstesinden gelebileceğini biliyorsun. Sana verdiğim yönergeleri takip ettiğin sürece başarılı olacaksın) işi devralmadan ona güven verir.",
            illustrationEmoji = "🤝"
        )
    )

    // --- TEST 51: 2024-2026 YDT Verilen Durumda Söylenecek Söz / Situation V (Sorular 32 - 41) ---
    val test51Questions: List<Grade8TestQuestion> = listOf(
        // Situation 32: Costume party surprise in suit, calmly inform host (2024-YDT Soru 32)
        Grade8TestQuestion(
            id = "yks_p_t51_q1",
            unitTitle = "YKS Çıkmış Sorular • Test 51 (2024-2026 YDT Durum / Situation V)",
            promptText = SITUATION_PROMPT,
            questionText = "You’re invited to your new neighbour’s party. When you arrive at his house, you’re surprised to see that everyone’s wearing a costume. Feeling awkward in a suit, you calmly say to the host that he should have informed you to dress in a costume: ----\n\n32. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2024-YDT)",
            optionA = "I wish you had told me this was going to be a costume party. I would’ve put on something suitable.",
            optionB = "You should know that you’re terrible at organising a costume party. Look I came in a suit!",
            optionC = "Can you explain why you didn’t invite me to such a fantastic costume party before?",
            optionD = "You should’ve warned me that this would be a hero costume party. I would’ve chosen a different costume!",
            optionE = "Everybody loves costume parties but me. I shouldn’t have come here in the first place!",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Yeni komşunuzun partisine takım elbiseyle gittiniz ama herkesin kostümlü olduğunu görüp garip hissettiniz. Ev sahibine sakin bir şekilde (calmly) kostüm giyilmesi gerektiğini size önceden bildirmesi gerektiğini söylemek istiyorsunuz. A seçeneğindeki \"I wish you had told me this was going to be a costume party. I would’ve put on something suitable.\" (Bunun bir kostüm partisi olacağını keşke bana söyleseydin. Uygun bir şeyler giyerdim) ifadesi sakin ve tam olarak durumu belirten ifadedir.",
            illustrationEmoji = "🎭"
        ),

        // Situation 33: Strict fruit & veg diet no carbs/dairy, firmly warn (2024-YDT Soru 33)
        Grade8TestQuestion(
            id = "yks_p_t51_q2",
            unitTitle = "YKS Çıkmış Sorular • Test 51 (2024-2026 YDT Durum / Situation V)",
            promptText = SITUATION_PROMPT,
            questionText = "One of your friends has been following a strict diet mainly consisting of fruits and vegetables, and she does not consume any carbohydrates or dairy products. Recognising the importance of having a balanced diet to maintain good health, you firmly warn your friend about this issue: ----\n\n33. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2024-YDT)",
            optionA = "I used to follow a strict diet years ago, but it never worked for me. Even if your diet requires drastic changes in your eating habits, you should try to keep it.",
            optionB = "Do you think it’s urgent for you to lose weight rather than postponing it to summer time? You’re already in good shape, but you risk losing your health by starving yourself.",
            optionC = "You can’t safely lose weight and get all of the nutrients you need by only eating certain kinds of food. You should definitely increase the variety of foods in your diet to stay healthy.",
            optionD = "It seems you’ve been overwhelmed by modern trends, but you should confirm if they’re adequately supported by dieticians. Otherwise, you can’t lose weight as you’ve planned.",
            optionE = "Having a strict diet may reduce your energy level and make you feel physically and mentally weak. If you have such symptoms, please don’t hesitate to seek medical help.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Arkadaşınız sadece meyve sebze yiyip karbonhidrat ve süt ürünlerini tamamen kesmiş. Sağlığı korumak için dengeli beslenmenin önemini bilerek onu kesin bir dille uyarmak (firmly warn) istiyorsunuz. C seçeneğindeki \"You can’t safely lose weight and get all of the nutrients you need by only eating certain kinds of food. You should definitely increase the variety of foods in your diet to stay healthy.\" cümlesi tam bir uyarı ve sağlıklı beslenme çeşitliliği tavsiyesidir.",
            illustrationEmoji = "🥗"
        ),

        // Situation 34: Yoga invitation without knowledge, propose safe solution (2024-YDT Soru 34)
        Grade8TestQuestion(
            id = "yks_p_t51_q3",
            unitTitle = "YKS Çıkmış Sorular • Test 51 (2024-2026 YDT Durum / Situation V)",
            promptText = SITUATION_PROMPT,
            questionText = "One of your friends has invited you to do yoga, but none of you has any knowledge about how to practise yoga. Although she’s very enthusiastic about it, you’re scared of wasting your time with ineffective exercises or even hurting yourself. So, you come up with a solution not to frustrate her and say: ----\n\n34. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2024-YDT)",
            optionA = "I’m longing to practise yoga with you, but I don’t have the necessary equipment and outfit for it. Shall we do shopping?",
            optionB = "Why don’t we go outside to enjoy nature while trying different yoga techniques?",
            optionC = "I think it’d be the best for us to enrol in a yoga class where we can get detailed guidance.",
            optionD = "I’ve recently watched a movie about a young yoga trainee, but I’m not sure we can practise the same yoga positions.",
            optionE = "As I injured my back in an accident last year, I have to attend physiotherapy sessions, sorry.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Arkadaşınız çok hevesli ama ikiniz de yoga bilmiyorsunuz; siz sakatlanmaktan veya zaman kaybetmekten korkuyorsunuz. Onu kırmadan / hevesini kaçırmadan bir çözüm sunmak (come up with a solution not to frustrate her) istiyorsunuz. C seçeneğindeki bir yoga kursuna kaydolup uzman rehberliği alma önerisi (\"I think it’d be the best for us to enrol in a yoga class where we can get detailed guidance.\") ideal çözümdür.",
            illustrationEmoji = "🧘"
        ),

        // Situation 35: Print books debate, positive stance towards print books (2024-YDT Soru 35)
        Grade8TestQuestion(
            id = "yks_p_t51_q4",
            unitTitle = "YKS Çıkmış Sorular • Test 51 (2024-2026 YDT Durum / Situation V)",
            promptText = SITUATION_PROMPT,
            questionText = "You overhear some of your classmates discussing that reading a print book is no longer necessary since people can listen to audio books or watch films based on such books. Yet, you adopt a positive stance towards reading print books and join the discussion: ----\n\n35. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2024-YDT)",
            optionA = "Well, that might be the case for some people. However, there’s no doubt that reading printed books enhances our imagination and creativity.",
            optionB = "I agree that audio books are more convenient for many. But we should be careful about which audio books we choose. They should be narrated by professionals to convey an accurate message.",
            optionC = "You know, I think if we’re to support writers, we should first buy print books and then listen to audio books or watch films. This makes me feel less guilty.",
            optionD = "I know writers spend enormous time and effort producing their works, but it could be far more challenging for film directors to convert a written work into a movie with attractive scenes.",
            optionE = "Though I like reading, I’d rather watch films. I believe they can picture the characters and events in a more vivid way than audio books. Also, we can save trees by avoiding printing.",
            correctOption = "A",
            explanation = "Doğru Cevap: A. Sınıf arkadaşlarınız basılı kitap okumanın artık gereksiz olduğunu konuşurken, siz basılı kitap okumaya karşı olumlu bir tutum sergileyip (adopt a positive stance towards reading print books) tartışmaya katılıyorsunuz. A seçeneğindeki \"Well, that might be the case for some people. However, there’s no doubt that reading printed books enhances our imagination and creativity.\" ifadesi basılı kitabın hayal gücü ve yaratıcılığı artırdığını belirterek olumlu duruşu ortaya koyar.",
            illustrationEmoji = "📖"
        ),

        // Situation 36: Colleague quitting stable job for risky venture, firmly warn (2025-YDT Soru 36)
        Grade8TestQuestion(
            id = "yks_p_t51_q5",
            unitTitle = "YKS Çıkmış Sorular • Test 51 (2024-2026 YDT Durum / Situation V)",
            promptText = SITUATION_PROMPT,
            questionText = "One of your colleagues plans to quit his stable job to start a risky business venture without gathering adequate information and preparing properly. Realising how important it is to think carefully before making a big move, you firmly warn your colleague about this issue: ----\n\n36. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2025-YDT)",
            optionA = "If you really believe in your merits, don’t waste time worrying about the handicaps you may need to overcome.",
            optionB = "Rushing into such a major change without focusing on details could seriously harm your future security. You must proceed more cautiously.",
            optionC = "You have great ideas, and sometimes it’s wise to act quickly before opportunities disappear. But you seem to ignore the dangers, don’t you?",
            optionD = "Building your own company sounds exciting! You should first design a catchy logo and a strong brand image if you want to succeed.",
            optionE = "No one can predict what will happen, so it’d be better for you to follow your instincts rather than contemplate risk factors.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. İş arkadaşınız yeterli hazırlık yapmadan riskli bir işe girişmek için sabit işini bırakmayı planlıyor. Onu bu konuda kesin bir dille uyarmak (firmly warn) istiyorsunuz. B seçeneğindeki \"Rushing into such a major change without focusing on details could seriously harm your future security. You must proceed more cautiously.\" cümlesi detaylara odaklanmadan acele etmenin gelecekteki güvenliğini sarsabileceğini belirterek net bir uyarı yapar.",
            illustrationEmoji = "⚠️"
        ),

        // Situation 37: Teammate submits late delays project, express frustration politely (2025-YDT Soru 37)
        Grade8TestQuestion(
            id = "yks_p_t51_q6",
            unitTitle = "YKS Çıkmış Sorular • Test 51 (2024-2026 YDT Durum / Situation V)",
            promptText = SITUATION_PROMPT,
            questionText = "Your teammate in a group project submits his part very late, which delays everyone else’s work. This has happened more than once. You want to express your frustration but still keep everyone cooperating. So you say without being offensive: ----\n\n37. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2025-YDT)",
            optionA = "You clearly don’t care about completing this project on time as much as the rest of us do.",
            optionB = "I know things can get busy, but it really sets us back when we don’t stick to the timeline.",
            optionC = "If something’s making it hard to meet the deadlines, find your own way to handle it instead of asking for help.",
            optionD = "This is the third time you’ve held us all up. Maybe you’re not cut out for group work.",
            optionE = "Why even bother assigning you tasks if they are going to be late every time?",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Grup arkadaşınız ödevini sürekli geç teslim edip herkesi geciktiriyor. Kırıcı olmadan (without being offensive) hayal kırıklığınızı dile getirmek ve işbirliğini sürdürmek istiyorsunuz. B seçeneğindeki \"I know things can get busy, but it really sets us back when we don’t stick to the timeline.\" (İşlerin yoğunlaşabildiğini biliyorum ancak takvime uymadığımızda bu durum bizi gerçekten geriye düşürüyor) ifadesi hem anlayışlı hem de net bir geri bildirimdir.",
            illustrationEmoji = "⏳"
        ),

        // Situation 38: Challenging scholarship abroad, encourage & support (2025-YDT Soru 38)
        Grade8TestQuestion(
            id = "yks_p_t51_q7",
            unitTitle = "YKS Çıkmış Sorular • Test 51 (2024-2026 YDT Durum / Situation V)",
            promptText = SITUATION_PROMPT,
            questionText = "One of your friends has decided to apply for a challenging scholarship abroad, but he is quite nervous and unsure whether he can earn it. To support and encourage your friend, you say: ----\n\n38. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2025-YDT)",
            optionA = "Scholarships are extremely competitive. Maybe you should reconsider and apply next year when you’re more prepared.",
            optionB = "If you don’t feel fully ready, there’s no shame in giving up now. It’s better than facing rejection later.",
            optionC = "Many people apply for scholarships without much thought. So, you should aim for the ones that you can easily earn.",
            optionD = "I know it’s a lot of pressure, but based on your good qualities, I’ve no doubt that you’ll be eligible for that scholarship. Just give it a try!",
            optionE = "Applying isn’t easy, and you’ll probably have to deal with too much stress. Make sure you know what you’re getting into.",
            correctOption = "D",
            explanation = "Doğru Cevap: D. Arkadaşınız zorlu bir yurtdışı bursuna başvururken tedirgin ve kazanabileceğinden şüpheli. Onu desteklemek ve cesaretlendirmek (support and encourage) istiyorsunuz. D seçeneğindeki \"I know it’s a lot of pressure, but based on your good qualities, I’ve no doubt that you’ll be eligible for that scholarship. Just give it a try!\" cümlesi yeteneklerine güvendiğinizi ve denemesini söyleyerek tam bir destek sağlar.",
            illustrationEmoji = "🎓"
        ),

        // Situation 39: Reading club member doesn't read books, politely suggest break (2025-YDT Soru 39)
        Grade8TestQuestion(
            id = "yks_p_t51_q8",
            unitTitle = "YKS Çıkmış Sorular • Test 51 (2024-2026 YDT Durum / Situation V)",
            promptText = SITUATION_PROMPT,
            questionText = "You are the organiser of a reading club that takes place twice a month. One of the members keeps attending the meetings without reading the books and interrupts everyone with her questions. You warned her before, but it seems she has ignored your warning. So, you politely suggest: ----\n\n39. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2025-YDT)",
            optionA = "Why did you join our club if you knew that you could not spare some time to read the assigned books?",
            optionB = "It might be a good idea for you to take a break from the club until you have time to read the books and participate actively.",
            optionC = "I’ve tried to warn you but you didn’t listen. I’m afraid I can’t allow you to attend our club anymore.",
            optionD = "I know you’re trying to keep up with the club despite your problems with time management. I wish you chose a less challenging hobby for yourself.",
            optionE = "The other members told me to drop you from the club. But I’ll try to convince them to give you one last chance if you promise to read the books.",
            correctOption = "B",
            explanation = "Doğru Cevap: B. Kitap kulübünde kitapları okumadan gelip herkesin sözünü kesen bir üyeye kibarca bir öneride bulunmak (politely suggest) istiyorsunuz. B seçeneğindeki \"It might be a good idea for you to take a break from the club until you have time to read the books and participate actively.\" (Kitapları okumaya ve aktif katılmaya vaktiniz olana kadar kulübe biraz ara vermeniz iyi bir fikir olabilir) nazik fakat kararlı bir öneridir.",
            illustrationEmoji = "📚"
        ),

        // Situation 40: Art class early leave request, boss sarcastic remark (2025-YDT Soru 40)
        Grade8TestQuestion(
            id = "yks_p_t51_q9",
            unitTitle = "YKS Çıkmış Sorular • Test 51 (2024-2026 YDT Durum / Situation V)",
            promptText = SITUATION_PROMPT,
            questionText = "You have been attending an art class for several months, and once again, it conflicts with your work schedule. You politely ask your boss if you can once again leave work early to attend the class. However, she is displeased with your request to leave work early again, so she sarcastically says: ----\n\n40. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2025-YDT)",
            optionA = "You’ve missed too much work already. I won’t allow you to leave early because it negatively impacts all of your co-workers, not to mention the customers.",
            optionB = "Your art classes seem to be taking a lot of your time. Isn’t there a way for you to rearrange your classes so that you don’t escape your work responsibilities?",
            optionC = "Well, with all those art classes for which you neglected your work, you must have been a brilliant artist by now. Don’t you think so?",
            optionD = "I can’t believe you’d even think of coming to me with a request like that though I’ve warned you many times before not to skip work for your personal pursuits.",
            optionE = "That’s tragic because one of your colleagues just asked me if she could leave work early today. You both seem to forget the requirements of working here.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Resim dersi için yine erken çıkmak istediniz ve patronunuz bundan hoşnutsuz olarak alaycı / iğneleyici bir şekilde (sarcastically) konuşuyor. C seçeneğindeki \"Well, with all those art classes for which you neglected your work, you must have been a brilliant artist by now. Don’t you think so?\" (İşinizi ihmal ettiğiniz tüm o sanat dersleriyle artık muhteşem bir sanatçı olmuş olmalısınız. Sizce de öyle değil mi?) doğrudan kinayeli ve iğneleyici bir cevaptır.",
            illustrationEmoji = "🎨"
        ),

        // Situation 41: Sightseeing taxi traffic jam, friend sarcastic remark (2026-YDT Soru 41)
        Grade8TestQuestion(
            id = "yks_p_t51_q10",
            unitTitle = "YKS Çıkmış Sorular • Test 51 (2024-2026 YDT Durum / Situation V)",
            promptText = SITUATION_PROMPT,
            questionText = "Your friend and you are on a sightseeing tour and decide to take a taxi to head to your next destination. Unfortunately, traffic is terrible and you are hardly moving on the congested roads. Your friend, annoyed by the situation, sarcastically says: ----\n\n41. Verilen durumda söylenmiş olabilecek sözü bulunuz: (2026-YDT)",
            optionA = "Well, isn’t this something? If we’d known how long this was going to take, I guess we would’ve been standing still.",
            optionB = "I’m so disappointed to see such a popular destination having the worst road infrastructure.",
            optionC = "Today, we’re going to set a record for the fewest number of places visited in the longest amount of time.",
            optionD = "You know, today’s been tiring, so, at least, we can take this time to be off our feet and rest for just a little while.",
            optionE = "I think this place has the worst traffic I’ve ever seen! It’s interesting that none of the guidebooks make any mention of it.",
            correctOption = "C",
            explanation = "Doğru Cevap: C. Turistik gezide taksiye bindiniz ama trafik kilitlendi ve neredeyse hiç ilerlemiyorsunuz. Arkadaşınız bu durumdan rahatsız olarak kinayeli / alaycı (sarcastically) bir şekilde C seçeneğindeki gibi espri yapar: \"Today, we’re going to set a record for the fewest number of places visited in the longest amount of time.\" (Bugün en uzun sürede en az yer gezme rekoru kıracağız).",
            illustrationEmoji = "🚕"
        )
    )
}
