package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * Extra Tests for Theme 5: Culture and Tourism (Kültür ve Turizm)
 * Batch 2: Test 6, Test 7, Test 8 (Questions 31 - 60)
 */
object Theme5ExtraTestsPart2 {

    private const val PASSAGE_TURKIYE_WINTER = """Many people think that Türkiye is only a summer destination, but it is also a wonderland in the winter. Uludağ is renowned for its breathtaking landscapes and reliable snowfall. It has a wide range of slopes for all skill levels, and its closeness to İstanbul makes it easily accessible. Kartalkaya is another popular choice, as it offers well-kept slopes and a variety of accommodation options. Palandöken stands out for its challenging terrain and panoramic mountain views. Thus, it mostly attracts experienced skiers and snowboarders. While Erciyes has a range of ski runs and snow parks, as well as cultural attractions like historical sites, Sarıkamış offers pure snow conditions in peaceful pine forests. All in all, each destination has its own skiing opportunities, natural beauty, and cultural experiences, and ensures a memorable getaway for visitors who want to explore diverse winter landscapes."""

    private const val PASSAGE_MOUNT_NEMRUT = """Mount Nemrut, located in southeastern Türkiye, is a fascinating UNESCO World Heritage Site known for its colossal stone statues and historical significance. At the summit, ancient stone heads that belonged to gods and King Antiochus I, who ruled the Kingdom of Commagene, are scattered around a huge burial mound. Visiting Mount Nemrut requires a bit of effort, as travellers must hike up the steep paths of the mountain, but the reward is worth it. Many tourists gather at the top of the mountain to catch the breathtaking sunrise and sunset, which give the historic site a magical glow. The best time to visit is from May to October, as the weather is more pleasant and the roads are accessible. Today, Mount Nemrut is an exceptional destination for those interested in history, archaeology, and magnificent landscapes."""

    private const val PASSAGE_CULTURAL_TOURISM = """Cultural tourism is a type of travel that focuses on experiencing and learning about the history, art, and traditions of a destination. It allows travellers to gain deep insights into the local lifestyle and customs of the places they visit. One of the main attractions of cultural tourism is the opportunity to see historical sites, such as ancient ruins, museums, and temples. These visits offer travellers a glimpse into the past and an appreciation for the achievements of different civilisations. In addition to visiting historical sites, cultural tourists often participate in local activities and interact with residents. They may attend cultural performances, taste traditional food, or participate in hands-on workshops. These experiences not only enrich the travellers’ cultural knowledge but also promote mutual respect and cross-cultural understanding. Today, cultural tourism is gaining popularity as more and more people seek meaningful travel experiences rather than just relaxation."""

    // ==========================================
    // TEST 6: QUESTIONS 31 - 40
    // ==========================================
    val test6Questions: List<Grade8TestQuestion> = listOf(
        // Q31 (Passage 1: Winter Destinations - Q31 to Q33)
        Grade8TestQuestion(
            id = "th5_t6_q31",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = PASSAGE_TURKIYE_WINTER,
            questionText = "31. According to the passage, people who want to enjoy natural beauty along with peaceful surroundings should visit ----.",
            optionA = "Erciyes",
            optionB = "Uludağ",
            optionC = "Kartalkaya",
            optionD = "Palandöken",
            optionE = "Sarıkamış",
            correctOption = "E",
            explanation = "Sarıkamış çam ormanları içinde huzurlu ve doğal kar ortamı sunar: '...Sarıkamış offers pure snow conditions in peaceful pine forests.'",
            illustrationEmoji = "❄️"
        ),
        // Q32
        Grade8TestQuestion(
            id = "th5_t6_q32",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = PASSAGE_TURKIYE_WINTER,
            questionText = "32. What can be inferred from the passage about the ski destinations in Türkiye?",
            optionA = "The destinations mentioned offer activities only for professional skiers.",
            optionB = "Ski resorts in Türkiye are generally crowded throughout the whole year.",
            optionC = "Each ski resort has its own unique features that appeal to different visitors.",
            optionD = "Türkiye is more famous for its winter tourism than for its summer attractions.",
            optionE = "Visitors must travel long distances from major cities to reach the resorts.",
            correctOption = "C",
            explanation = "Her kayak merkezinin farklı ziyaretçilere hitap eden kendine özgü olanakları ve özellikleri vardır: '...each destination has its own skiing opportunities, natural beauty, and cultural experiences...'.",
            illustrationEmoji = "⛷️"
        ),
        // Q33
        Grade8TestQuestion(
            id = "th5_t6_q33",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = PASSAGE_TURKIYE_WINTER,
            questionText = "33. Which of the following could be the best title for the passage?",
            optionA = "Top Summer Resorts in Türkiye",
            optionB = "The Most Challenging Ski Slopes",
            optionC = "Türkiye’s Winter Destinations",
            optionD = "Cultural Attractions of Erciyes",
            optionE = "Famous Pine Forests of Sarıkamış",
            correctOption = "C",
            explanation = "Metnin genelinde Türkiye'nin önde gelen kış destinasyonları tanıtıldığı için en uygun başlık 'Türkiye’s Winter Destinations'tır.",
            illustrationEmoji = "🏔️"
        ),
        // Q34 (Passage 2: Mount Nemrut - Q34 to Q36)
        Grade8TestQuestion(
            id = "th5_t6_q34",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = PASSAGE_MOUNT_NEMRUT,
            questionText = "34. According to the passage, the statues on Mount Nemrut ----.",
            optionA = "were built by modern architects to attract tourists",
            optionB = "are dedicated only to King Antiochus I",
            optionC = "belong to gods and King Antiochus I",
            optionD = "can be seen easily from the bottom of the mountain",
            optionE = "were discovered only a few years ago by archaeologists",
            correctOption = "C",
            explanation = "Metinde açıkça heykellerin tanrılara ve Kral I. Antiochus'a ait olduğu belirtilmiştir: '...ancient stone heads that belonged to gods and King Antiochus I...'.",
            illustrationEmoji = "🗿"
        ),
        // Q35
        Grade8TestQuestion(
            id = "th5_t6_q35",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = PASSAGE_MOUNT_NEMRUT,
            questionText = "35. It is pointed out in the passage that visiting Mount Nemrut ----.",
            optionA = "is not recommended between May and October",
            optionB = "is quite challenging due to the steep hike",
            optionC = "is only permitted during sunrise and sunset",
            optionD = "requires visitors to hire a personal guide",
            optionE = "takes a few weeks to explore all the historical sites",
            correctOption = "B",
            explanation = "Dik yolları tırmanmak gerektiğinden ziyaret biraz efor gerektirir ve zorludur: 'Visiting Mount Nemrut requires a bit of effort, as travellers must hike up the steep paths...'.",
            illustrationEmoji = "🥾"
        ),
        // Q36
        Grade8TestQuestion(
            id = "th5_t6_q36",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = PASSAGE_MOUNT_NEMRUT,
            questionText = "36. What is the main purpose of the passage?",
            optionA = "To inform readers about the history and attractions of Mount Nemrut",
            optionB = "To warn tourists about the dangers of hiking on Mount Nemrut",
            optionC = "To explain the religious practices of the Kingdom of Commagene",
            optionD = "To compare Mount Nemrut to other UNESCO World Heritage Sites",
            optionE = "To describe the lifestyle of the ancient rulers in southeastern Türkiye",
            correctOption = "A",
            explanation = "Metnin ana amacı Nemrut Dağı'nın tarihi önemini, heykellerini ve turistik değerlerini tanıtıp bilgi vermektir.",
            illustrationEmoji = "📜"
        ),
        // Q37 (Passage 3: Cultural Tourism - Q37 to Q40)
        Grade8TestQuestion(
            id = "th5_t6_q37",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = PASSAGE_CULTURAL_TOURISM,
            questionText = "37. According to the passage, cultural tourism allows travellers to ----.",
            optionA = "engage in extreme sports and adventurous activities",
            optionB = "focus solely on visiting natural attractions and beaches",
            optionC = "learn about the history, art, and traditions of a destination",
            optionD = "spend their vacation only relaxing at modern luxury resorts",
            optionE = "avoid interactions with local communities and customs",
            correctOption = "C",
            explanation = "Kültür turizmi gidilen yerin tarihi, sanatı ve gelenekleri hakkında bilgi edinmeyi ve deneyimlemeyi sağlar: '...focuses on experiencing and learning about the history, art, and traditions of a destination.'",
            illustrationEmoji = "🏛️"
        ),
        // Q38
        Grade8TestQuestion(
            id = "th5_t6_q38",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = PASSAGE_CULTURAL_TOURISM,
            questionText = "38. Which of the following is NOT mentioned as an activity for cultural tourists in the passage?",
            optionA = "Attending cultural performances",
            optionB = "Tasting traditional food",
            optionC = "Visiting ancient ruins and temples",
            optionD = "Engaging in wildlife photography",
            optionE = "Participating in hands-on workshops",
            correctOption = "D",
            explanation = "Vahşi yaşam fotoğrafçılığı (wildlife photography) metinde sayılan kültürel aktiviteler arasında geçmemektedir.",
            illustrationEmoji = "🎭"
        ),
        // Q39
        Grade8TestQuestion(
            id = "th5_t6_q39",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = PASSAGE_CULTURAL_TOURISM,
            questionText = "39. It can be understood from the passage that cultural tourism is becoming more popular because ----.",
            optionA = "it is cheaper than other forms of tourism",
            optionB = "travellers prefer meaningful experiences over just relaxation",
            optionC = "governments are forcing people to travel locally",
            optionD = "it guarantees luxury and comfort during vacations",
            optionE = "historical sites are more accessible than beach resorts",
            correctOption = "B",
            explanation = "Gezginler sadece dinlenmek yerine anlamlı seyahat deneyimleri aradıkları için kültür turizmi popülerleşmektedir: '...more and more people seek meaningful travel experiences rather than just relaxation.'",
            illustrationEmoji = "🌍"
        ),
        // Q40
        Grade8TestQuestion(
            id = "th5_t6_q40",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = PASSAGE_CULTURAL_TOURISM,
            questionText = "40. The word 'enrich' in the passage is closest in meaning to ----.",
            optionA = "diminish",
            optionB = "enhance",
            optionC = "restrict",
            optionD = "ignore",
            optionE = "conceal",
            correctOption = "B",
            explanation = "'Enrich' zenginleştirmek, geliştirmek demektir. 'Enhance' (geliştirmek, artırmak) en yakın anlamlısıdır.",
            illustrationEmoji = "✨"
        )
    )

    // ==========================================
    // TEST 7: QUESTIONS 41 - 50
    // ==========================================
    val test7Questions: List<Grade8TestQuestion> = listOf(
        // Q41 (Dialogue 1: David & Sophia)
        Grade8TestQuestion(
            id = "th5_t7_q41",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """41. - 45. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.

David:
– I’m planning a trip to Rome next month, but I don’t know where to start. There are so many historical sites!

Sophia:
– You should definitely visit the Colosseum and the Pantheon first. They’re breathtaking!

David:
– ----

Sophia:
– Booking in advance is always a good idea, especially during the high season, as the lines can be very long.""",
            questionText = "41.",
            optionA = "Should I buy the tickets beforehand, or can I get them there?",
            optionB = "I’ve already visited both places last year.",
            optionC = "Are there any good restaurants nearby that you recommend?",
            optionD = "I think I will just stay in my hotel and rest instead.",
            optionE = "How much does a flight ticket to Rome cost?",
            correctOption = "A",
            explanation = "Sophia'nın 'Booking in advance is always a good idea...' cevabına göre David biletleri önceden alıp almayacağını sormuştur: 'Should I buy the tickets beforehand, or can I get them there?'.",
            illustrationEmoji = "🎟️"
        ),
        // Q42 (Dialogue 2: Liam & Olivia)
        Grade8TestQuestion(
            id = "th5_t7_q42",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """Liam:
– I’m thinking about going to Japan for my summer vacation. I’ve always been interested in Japanese culture.

Olivia:
– That sounds exciting! Are you going to visit Tokyo?

Liam:
– Yes, but I also want to see Kyoto. I heard it’s full of traditional temples and gardens.

Olivia:
– ----

Liam:
– I agree. It offers a great mix of both traditional and modern Japanese culture.""",
            questionText = "42.",
            optionA = "Tokyo is the only city worth visiting in Japan.",
            optionB = "Kyoto is definitely the best place to experience traditional Japan, while Tokyo is much more modern.",
            optionC = "I don’t think you’ll enjoy Japanese food at all.",
            optionD = "Why don’t you just cancel your trip and go somewhere else?",
            optionE = "You should only stay in Tokyo since Kyoto is too boring.",
            correctOption = "B",
            explanation = "Liam'ın 'I agree. It offers a great mix of both traditional and modern Japanese culture' sözüyle uyumlu olarak Olivia, Kyoto'nun geleneksel, Tokyo'nun ise modern kültürü temsil ettiğini belirtmiştir.",
            illustrationEmoji = "⛩️"
        ),
        // Q43 (Dialogue 3: Mark & Emma)
        Grade8TestQuestion(
            id = "th5_t7_q43",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """Mark:
– I’m considering doing a cultural exchange programme next year, but I’m a bit nervous about living with a host family.

Emma:
– ----

Mark:
– That’s a good point. It could really help me improve my language skills and learn the local customs firsthand.""",
            questionText = "43.",
            optionA = "You shouldn’t go if you are nervous; just stay home.",
            optionB = "Host families are usually very strict and unwelcoming.",
            optionC = "Living with a host family is the best way to immerse yourself in the culture.",
            optionD = "Exchange programmes are a waste of time and money.",
            optionE = "You should rent an expensive apartment on your own instead.",
            correctOption = "C",
            explanation = "Mark'ın 'Haklısın, dilimi geliştirmeme ve gelenekleri öğrenmeme yardımcı olur' cevabına göre Emma, aile yanında yaşamanın kültüre doğrudan dahil olmanın en iyi yolu olduğunu vurgulamıştır.",
            illustrationEmoji = "🏡"
        ),
        // Q44 (Dialogue 4: Alex & Chloe)
        Grade8TestQuestion(
            id = "th5_t7_q44",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """Alex:
– I’ve always wanted to try culinary tourism. Travelling just to eat different local foods sounds amazing!

Chloe:
– It really is! Last year, I went on a food tour in Italy, and it was incredible.

Alex:
– ----

Chloe:
– We visited local markets, made pasta from scratch with a local chef, and tasted authentic olive oil and cheese.""",
            questionText = "44.",
            optionA = "Did you visit any art museums while you were there?",
            optionB = "What kind of activities did you do on the tour?",
            optionC = "How much did you pay for the flight ticket?",
            optionD = "Why didn’t you go to France instead?",
            optionE = "Do you prefer Italian food over Mexican food?",
            correctOption = "B",
            explanation = "Chloe tur sırasında yaptıkları aktiviteleri sıralamaktadır; bu yüzden Alex 'Turda ne tür aktiviteler yaptınız?' diye sormuştur.",
            illustrationEmoji = "🍝"
        ),
        // Q45 (Dialogue 5: Lucas & Maya)
        Grade8TestQuestion(
            id = "th5_t7_q45",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """Lucas:
– Do you prefer staying in luxury hotels or budget hostels when travelling abroad?

Maya:
– Definitely hostels! Not only are they cheaper, but they also give you a chance to meet people from all over the world.

Lucas:
– ----

Maya:
– Exactly! You can find travel buddies and share tips about the city.""",
            questionText = "45.",
            optionA = "But hotels have much larger swimming pools.",
            optionB = "I disagree; hostels are too noisy and uncomfortable.",
            optionC = "That’s true; the social atmosphere in hostels makes travelling much more fun.",
            optionD = "I never talk to strangers when I travel.",
            optionE = "Hostels are always far away from tourist attractions.",
            correctOption = "C",
            explanation = "Maya'nın 'Kesinlikle! Yol arkadaşı bulup ipuçları paylaşabilirsin' cevabı Lucas'ın hostellerdeki sosyal ortamın seyahati daha eğlenceli kıldığını onayladığını gösterir.",
            illustrationEmoji = "🎒"
        ),
        // Q46 (Restatement 1 - Q46)
        Grade8TestQuestion(
            id = "th5_t7_q46",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """46. - 49. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = "46. Although travelling abroad can be expensive, the cultural knowledge and personal growth it provides make it worth the cost.",
            optionA = "Even though going abroad costs a lot of money, the cultural insights and personal development gained make it a valuable experience.",
            optionB = "Travelling abroad is too costly for most people, so they rarely gain any cultural knowledge.",
            optionC = "If travelling abroad were less expensive, people would gain more personal growth and cultural knowledge.",
            optionD = "Personal growth can be achieved without travelling abroad and spending large amounts of money.",
            optionE = "The main reason why people travel abroad is that it is an inexpensive way to develop cultural awareness.",
            correctOption = "A",
            explanation = "Verilen cümledeki 'yurt dışı seyahati pahalı olsa da sağladığı kişisel gelişim ve kültürel bilgi buna değer' anlamını A seçeneği tam olarak karşılar.",
            illustrationEmoji = "✈️"
        ),
        // Q47 (Restatement 2 - Q47)
        Grade8TestQuestion(
            id = "th5_t7_q47",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """46. - 49. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = "47. Visiting historical monuments allows tourists to appreciate the rich architectural heritage of past civilisations.",
            optionA = "Past civilisations only built historical monuments to impress modern tourists.",
            optionB = "Tourists can understand and value the rich architectural heritage of ancient societies by visiting historical monuments.",
            optionC = "Historical monuments are the only way for tourists to learn about past civilisations.",
            optionD = "Tourists rarely appreciate the architecture of historical monuments when they visit ancient ruins.",
            optionE = "Ancient societies had poor architecture compared to modern monuments visited by tourists.",
            correctOption = "B",
            explanation = "Tarihi anıtları ziyaret etmek turistlerin geçmiş uygarlıkların zengin mimarisini takdir etmesini sağlar cümlesinin birebir karşılığı B seçeneğidir.",
            illustrationEmoji = "🏛️"
        ),
        // Q48 (Restatement 3 - Q48)
        Grade8TestQuestion(
            id = "th5_t7_q48",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """46. - 49. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = "48. Unless tourists show respect for local customs and traditions, their presence may lead to cultural conflicts.",
            optionA = "Cultural conflicts are unavoidable whenever tourists visit a foreign destination.",
            optionB = "If tourists respect local customs, local communities will always welcome them warmly.",
            optionC = "If tourists do not respect local customs and traditions, their visit might cause cultural misunderstandings and conflicts.",
            optionD = "Tourists should avoid learning about local traditions so as not to cause cultural conflicts.",
            optionE = "Local people usually ignore tourists who do not follow their cultural traditions.",
            correctOption = "C",
            explanation = "'Unless tourists show respect...' koşulu 'If tourists do not respect...' ile eşanlamlıdır (Saygı göstermezlerse kültürel çatışmalara yol açabilir).",
            illustrationEmoji = "🤝"
        ),
        // Q49 (Restatement 4 - Q49)
        Grade8TestQuestion(
            id = "th5_t7_q49",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """46. - 49. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.""",
            questionText = "49. No other city in Europe attracts as many art lovers and museum visitors as Paris does.",
            optionA = "Paris is the European city that attracts the highest number of art enthusiasts and museum visitors.",
            optionB = "Many European cities attract more art lovers than Paris does each year.",
            optionC = "Paris has fewer museums and art lovers compared to other major capitals in Europe.",
            optionD = "Art lovers only travel to Paris because other European cities lack museums.",
            optionE = "Paris attracts visitors mainly for its restaurants rather than its art museums.",
            correctOption = "A",
            explanation = "Avrupa'da başka hiçbir şehir Paris kadar sanatsever çekmez ifadesi, Paris'in en fazla sayıda sanatsever ve müze ziyaretçisi çeken şehir olduğunu belirtir.",
            illustrationEmoji = "🎨"
        ),
        // Q50 (Situation 1 - Q50)
        Grade8TestQuestion(
            id = "th5_t7_q50",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """50. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = "50. You are travelling in a foreign city and want to visit a famous art museum. However, you are lost and cannot find your way. You approach a polite-looking local on the street to ask for directions. So you say: ----",
            optionA = "Why is this city so confusing? Can’t anyone put up proper signs?",
            optionB = "Excuse me, could you please tell me how I can get to the art museum from here?",
            optionC = "I don’t think art museums are worth visiting in this city anyway.",
            optionD = "You look like a tourist; can you tell me where the museum is?",
            optionE = "Stop wasting my time and take me to the museum immediately!",
            correctOption = "B",
            explanation = "Yolda kaybolmuşken bir yerliye müzeye nasıl gideceğinizi kibarca sormak için B seçeneği en uygundur: 'Excuse me, could you please tell me how I can get to the art museum from here?'.",
            illustrationEmoji = "🗺️"
        )
    )

    // ==========================================
    // TEST 8: QUESTIONS 51 - 60
    // ==========================================
    val test8Questions: List<Grade8TestQuestion> = listOf(
        // Q51 (Situation 2 - Q51)
        Grade8TestQuestion(
            id = "th5_t8_q51",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """50. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = "51. You are at a traditional restaurant in Japan with a friend. Your friend is hesitant to try sushi because they have never eaten raw fish before. You want to encourage them gently to taste it. So you say: ----",
            optionA = "You are really ruining our dinner by refusing to eat what everyone else eats.",
            optionB = "Why don’t you just give it a try with a small piece? You might actually like it!",
            optionC = "If you don’t eat sushi, I won’t travel with you anywhere ever again.",
            optionD = "Raw fish is very dangerous; you shouldn’t take the risk.",
            optionE = "I don’t like sushi either, so let’s leave this restaurant right now.",
            correctOption = "B",
            explanation = "Arkadaşınızı kırmadan nazikçe denemeye teşvik etmek için 'Why don’t you just give it a try with a small piece? You might actually like it!' cümlesi en uygundur.",
            illustrationEmoji = "🍣"
        ),
        // Q52 (Situation 3 - Q52)
        Grade8TestQuestion(
            id = "th5_t8_q52",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """50. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = "52. You are planning a vacation with your family. Your parents want a relaxing beach holiday, but you prefer a trip focused on historical sightseeing and cultural exploration. You want to suggest a compromise where both sides can be satisfied. So you say: ----",
            optionA = "Going to the beach is completely boring, and I refuse to join you.",
            optionB = "We must only visit historical ruins, and there is no room for discussion.",
            optionC = "How about choosing a coastal town that also has ancient ruins and museums nearby?",
            optionD = "Let’s just cancel the whole trip since we cannot agree on anything.",
            optionE = "You should go to the beach alone, and I’ll travel across the world by myself.",
            correctOption = "C",
            explanation = "Hem plaj hem de tarihi kalıntıları bir arada sunan sahil kasabası önerisi (C seçeneği), her iki tarafı da memnun eden mükemmel bir uzlaşmadır (compromise).",
            illustrationEmoji = "🏖️"
        ),
        // Q53 (Situation 4 - Q53)
        Grade8TestQuestion(
            id = "th5_t8_q53",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """50. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = "53. You are staying at a hotel abroad and notice that the air conditioner in your room is broken and blowing hot air. It is very hot outside, and you cannot sleep. You call the front desk to politely request immediate assistance or a room change. So you say: ----",
            optionA = "Hello, the air conditioning in my room isn’t working properly. Could someone check it or move me to another room?",
            optionB = "Your hotel is the worst place I have ever stayed in, and I will sue everyone here!",
            optionC = "It’s fine, I love sleeping in extreme heat, so don’t bother sending anyone.",
            optionD = "Can you give me a free meal because the weather is too warm outside?",
            optionE = "I’m going to break all the furniture in this room if you don’t answer me!",
            correctOption = "A",
            explanation = "Resepsiyonu arayıp klimanın bozuk olduğunu söyleyerek yardım ya da oda değişikliği rica etmek için A seçeneği en nazik ve uygun ifadedir.",
            illustrationEmoji = "🛎️"
        ),
        // Q54 (Situation 5 - Q54)
        Grade8TestQuestion(
            id = "th5_t8_q54",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """50. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = "54. You visit an ancient temple where visitors are required to take off their shoes before entering. Your friend starts walking in with their shoes on without noticing the signs. You warn them immediately so as not to disrespect local customs. So you say: ----",
            optionA = "Wow, your shoes look amazing in this ancient temple!",
            optionB = "You should keep walking fast before any guards notice you.",
            optionC = "Wait! You need to take off your shoes here out of respect for the temple rules.",
            optionD = "I don’t think temples care about cleanliness, so keep your shoes on.",
            optionE = "Can you buy me a pair of shoes from the gift shop after this?",
            correctOption = "C",
            explanation = "Tapınak kurallarına saygıdan dolayı ayakkabıların çıkarılması gerektiğini anında hatırlatmak için C seçeneği söylenir: 'Wait! You need to take off your shoes here out of respect for the temple rules.'.",
            illustrationEmoji = "👟"
        ),
        // Q55 (Situation 6 - Q55)
        Grade8TestQuestion(
            id = "th5_t8_q55",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """50. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = "55. You have just completed a guided historical walking tour of a historic town. You found the guide extremely knowledgeable and engaging, and you want to express your sincere gratitude before leaving. So you say: ----",
            optionA = "The tour was way too long, and I was bored almost the entire time.",
            optionB = "Thank you so much! Your explanations made the history of this city come alive.",
            optionC = "You should probably read more history books before guiding another group.",
            optionD = "Next time, please don’t talk so much and let us walk in silence.",
            optionE = "I could have found all this information on the internet for free.",
            correctOption = "B",
            explanation = "Rehberin sunumunu çok beğenip içten teşekkürlerinizi sunmak için B seçeneği uygundur: 'Thank you so much! Your explanations made the history of this city come alive.'.",
            illustrationEmoji = "🧭"
        ),
        // Q56 (Situation 7 - Q56)
        Grade8TestQuestion(
            id = "th5_t8_q56",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """50. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = "56. You are at a souvenir market abroad and see a handcrafted ceramic bowl you really like. The seller states a price that you feel is slightly higher than reasonable, but you want to negotiate politely. So you say: ----",
            optionA = "You are a thief trying to rob tourists with these ridiculous prices!",
            optionB = "It’s a lovely piece, but is there any chance you could give me a small discount?",
            optionC = "I will take this for free whether you like it or not.",
            optionD = "I don’t have any money, so give it to me as a gift.",
            optionE = "Handcrafted items are worthless; no one should buy them.",
            correctOption = "B",
            explanation = "Kibarca pazarlık yapmak ve indirim istemek için: 'It’s a lovely piece, but is there any chance you could give me a small discount?'.",
            illustrationEmoji = "🏺"
        ),
        // Q57 (Situation 8 - Q57)
        Grade8TestQuestion(
            id = "th5_t8_q57",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """50. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = "57. A friend of yours is visiting a foreign country for the very first time and is worried about feeling like an outsider. You want to reassure them that local people are generally welcoming to curious travellers. So you say: ----",
            optionA = "Foreigners are usually disliked everywhere, so keep to yourself.",
            optionB = "You’ll be fine! If you show genuine respect and curiosity, locals will welcome you warmly.",
            optionC = "You will definitely get into trouble if you speak to anyone on the street.",
            optionD = "Nobody cares about foreign visitors in other countries anyway.",
            optionE = "You should cancel your flight and never leave your hometown.",
            correctOption = "B",
            explanation = "Yabancılık çekmekten endişelenen arkadaşınızı rahatlatmak için B seçeneği en uygundur: 'You’ll be fine! If you show genuine respect and curiosity, locals will welcome you warmly.'.",
            illustrationEmoji = "🌟"
        ),
        // Q58 (Situation 9 - Q58)
        Grade8TestQuestion(
            id = "th5_t8_q58",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """50. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = "58. You are at a museum and notice another visitor touching a fragile ancient artefact that clearly has a 'Do Not Touch' sign next to it. You want to warn them firmly but politely to prevent damage. So you say: ----",
            optionA = "Excuse me, please don’t touch that artefact; the sign says it is very fragile.",
            optionB = "Can you touch it harder so I can hear what sound it makes?",
            optionC = "I don’t care if you break it, but the museum guards might be watching.",
            optionD = "Go ahead and take a piece of it home as a unique souvenir.",
            optionE = "Why are you looking at that boring broken rock anyway?",
            correctOption = "A",
            explanation = "Hassas bir esere dokunan ziyaretçiyi uyararak esere zarar gelmesini kibarca engellemek için A seçeneği söylenir: 'Excuse me, please don’t touch that artefact; the sign says it is very fragile.'.",
            illustrationEmoji = "⚠️"
        ),
        // Q59 (Situation 10 - Q59)
        Grade8TestQuestion(
            id = "th5_t8_q59",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """50. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = "59. You booked a guided walking tour through a city, but the guide arrived thirty minutes late and rushed through the landmarks without giving any explanations. As you leave, you want to convey your disappointment honestly. So you say: ----",
            optionA = "This was the best tour experience of my entire life, thank you!",
            optionB = "To be honest, I was very disappointed by the late start and how rushed the explanations were.",
            optionC = "It doesn’t matter that you were late; we didn’t want to see the landmarks anyway.",
            optionD = "Can we book another tour with you tomorrow for the whole day?",
            optionE = "You are the funniest guide ever; we loved your jokes!",
            correctOption = "B",
            explanation = "Geç başlayan ve alelacele yapılan turdan duyulan hayal kırıklığını dürüstçe ifade etmek için: 'To be honest, I was very disappointed by the late start and how rushed the explanations were.'.",
            illustrationEmoji = "⏳"
        ),
        // Q60 (Situation 11 - Q60)
        Grade8TestQuestion(
            id = "th5_t8_q60",
            unitTitle = "Theme 5: Culture & Tourism",
            promptText = """50. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.""",
            questionText = "60. You are at an airport departure gate, and your flight has been delayed multiple times without any explanation. When you ask the gate agent for updates and accommodation vouchers, they dismiss you rudely. You want to assert your passenger rights firmly. So you say: ----",
            optionA = "That’s totally fine, I don’t mind waiting here on the floor for three more days.",
            optionB = "Thank you so much for being so helpful and understanding.",
            optionC = "I apologise for bothering you; I will sit down quietly and say nothing.",
            optionD = "As a passenger, I know the regulations! I won’t hesitate to take legal action if necessary.",
            optionE = "Please do your job! Your company is obligated to assist in cases like this.",
            correctOption = "D",
            explanation = "Yolcu haklarını kararlı bir şekilde savunmak ve gerekirse hukuki yollara başvuracağını belirtmek için D seçeneği en uygundur: 'As a passenger, I know the regulations! I won’t hesitate to take legal action if necessary.'.",
            illustrationEmoji = "🛫"
        )
    )
}
