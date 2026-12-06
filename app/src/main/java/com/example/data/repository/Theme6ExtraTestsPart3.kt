package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * Extra test questions for Theme 6: Art & Literature (Batch 3: Tests 13, 14, 15).
 * Contains Questions 61-90:
 * - Test 13: Situations & Paragraph Completion (Questions 61 - 70)
 * - Test 14: Paragraph Completion & Translations (Questions 71 - 80)
 * - Test 15: Irrelevant Sentences (Questions 81 - 90)
 */
object Theme6ExtraTestsPart3 {

    // =========================================================================
    // Test 13 (Questions 61 - 70): Situations & Paragraph Completion
    // =========================================================================
    val test13Questions = listOf(
        Grade8TestQuestion(
            id = "th6_t13_q61",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "61. You are working on a graphic novel project. You are responsible for the story and the dialogue, while your teammates do the artwork. During a meeting, one of them says the dialogue is too long and is taking up too much space to leave room for the artwork. You disagree with her and say: ----",
            optionA = "Let’s experiment with some changes to the script and remove the inessential parts of it, then.",
            optionB = "Let me know the specific panels where you think we can cut down the dialogue, please.",
            optionC = "I can focus on shortening the dialogue in less critical moments and keeping it impactful for key scenes.",
            optionD = "I think we should look for options to convey the story through visual elements instead of dialogue.",
            optionE = "I understand your concern, but the dialogue serves an important purpose in developing the story.",
            correctOption = "E",
            explanation = "Ekip arkadaşınız diyaloğun çok uzun olduğunu ve çizimlere yer bırakmadığını söylüyor. Siz ise onun bu fikrine katılmıyorsunuz ('You disagree with her'). E seçeneği 'Endişeni anlıyorum ama diyalog hikayeyi geliştirmede önemli bir amaca hizmet ediyor' (I understand your concern, but the dialogue serves an important purpose in developing the story) diyerek kibarca itiraz etmekte ve diyaloğu savunmaktadır.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "th6_t13_q62",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "62. A friend of yours wants to participate in a short story writing competition, but she is feeling unsure about her writing skills. You know that she has been working hard on her writing and has shown great improvement over time. So, you say to encourage her: ----",
            optionA = "Why don’t you just relax? It’s not the end of the world if you don’t win.",
            optionB = "I think you need to practise writing regularly to build your confidence.",
            optionC = "I’m happy to read your story and offer comments if you’d like.",
            optionD = "I’ve no doubt that your hard work and dedication will bring you success in the contest.",
            optionE = "If I were you, I’d try my luck in a poetry contest instead.",
            correctOption = "D",
            explanation = "Arkadaşınız yazma becerileri konusunda güvensiz hissediyor, ancak siz onun çok çalıştığını ve kendini geliştirdiğini biliyorsunuz. Onu cesaretlendirmek için ('encourage her') D seçeneğindeki 'Çok çalışmanın ve özverinin sana yarışmada başarı getireceğinden hiç şüphem yok' (I’ve no doubt that your hard work and dedication will bring you success in the contest) ifadesini söylersiniz.",
            illustrationEmoji = "✍️"
        ),
        Grade8TestQuestion(
            id = "th6_t13_q63",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "63. You are a screenwriter who works hard to adapt a popular book into a film. The director wants to use her creativity and change some crucial plot points. On the other hand, you believe that remaining faithful to the book is essential not to disappoint the book’s readership. So you say: ----",
            optionA = "To me, we need to make the story our own; modifying the plot is the only way to achieve that.",
            optionB = "Well, the author of the book might feel uncomfortable if we go too far from the original plot.",
            optionC = "I think we should consider the expectations of the book’s fanbase, as the changes may upset them.",
            optionD = "I’m sure changing the timeline of the original story will definitely disturb the audience of the film.",
            optionE = "I absolutely agree with you; when key plot points are changed, it can add a fresh perspective to the film.",
            correctOption = "C",
            explanation = "Yönetmen önemli olay örgüsü noktalarını değiştirmek istiyor, siz ise kitabın okurlarını hayal kırıklığına uğratmamak için kitaba sadık kalınması gerektiğine inanıyorsunuz ('remaining faithful to the book is essential not to disappoint the book’s readership'). C seçeneği 'Değişiklikler onları üzebileceği için kitabın hayran kitlesinin beklentilerini göz önünde bulundurmalıyız' (I think we should consider the expectations of the book’s fanbase, as the changes may upset them) düşüncenizi tam olarak aktarır.",
            illustrationEmoji = "🎬"
        ),
        Grade8TestQuestion(
            id = "th6_t13_q64",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "64. You finally find the book that you have been looking for in a second-hand bookstore. It is more expensive than you expected, but you are determined to buy it due to its rarity and significance to your collection. You want to ask for a discount. So you say: ----",
            optionA = "Can I exchange this book for another one in your store?",
            optionB = "Do you have customers who complain about your prices?",
            optionC = "Why are all the books in your store so expensive?",
            optionD = "Do you think this book is worth the price that you’re asking for?",
            optionE = "Could you possibly sell me this book at a lower price?",
            correctOption = "E",
            explanation = "İkinci el kitapçıda nadir bir kitap buldunuz, fiyatı yüksek ama almakta kararlısınız ve indirim istemek istiyorsunuz ('want to ask for a discount'). E seçeneği 'Bu kitabı bana daha düşük bir fiyata satmanız mümkün olabilir mi?' (Could you possibly sell me this book at a lower price?) son derece kibar ve duruma tam uyan bir indirim talebidir.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th6_t13_q65",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nİzmir Book Fair is one of the major literary events in Türkiye and is held annually. It hosts a diverse range of publishers, booksellers, and authors who display their works in different categories. Thus, attendees have the opportunity to meet with many literary works. ---- Therefore, it attracts a lot of visitors, including both literature and art enthusiasts.",
            questionText = "65. (Boş bırakılan yere uygun gelen cümleyi bulunuz.)",
            optionA = "It runs for about a week, which allows visitors plenty of time to explore the book stands.",
            optionB = "Various books of different genres can be found there, such as poetry, children’s literature, and more.",
            optionC = "The event provides a platform for publishers to sell their books directly to visitors.",
            optionD = "The fair also includes artistic activities, such as performances, exhibitions, and screenings.",
            optionE = "It is usually held at the İzmir International Fair Centre, which has a lot of room for guests.",
            correctOption = "D",
            explanation = "Boşluktan sonraki cümlede fuarın 'hem edebiyat hem de sanat meraklılarını' (both literature and art enthusiasts) cezbettiği belirtilmektedir. Önceki cümlelerde edebiyat kısmından bahsedildiğine göre, sanat meraklılarının da neden geldiğini açıklayan D seçeneği 'Fuar ayrıca gösteriler, sergiler ve film gösterimleri gibi sanatsal etkinlikleri de içerir' (The fair also includes artistic activities, such as performances, exhibitions, and screenings) boşluğa tam oturur.",
            illustrationEmoji = "🎪"
        ),
        Grade8TestQuestion(
            id = "th6_t13_q66",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nThe Starry Night is one of Vincent van Gogh’s most iconic paintings. The artwork portrays trees and a fast-moving starry night sky in a circular direction. ---- This is because it expresses the emotional trouble that he was also suffering during that time. The painting is regarded in the art world as a masterpiece and a symbol of the artist’s extraordinary talent.",
            questionText = "66. (Boş bırakılan yere uygun gelen cümleyi bulunuz.)",
            optionA = "Some say that the painting showcases Van Gogh’s love for the natural world.",
            optionB = "According to critics, this composition in the painting reflects the artist’s mood.",
            optionC = "The peaceful atmosphere in the work may represent the painter’s calm state of mind.",
            optionD = "Others believe that the arrangement of stars shows his interest in astronomy.",
            optionE = "To some people, the trees might symbolise Van Gogh’s personal struggles.",
            correctOption = "B",
            explanation = "Boşluktan sonraki 'This is because it expresses the emotional trouble that he was also suffering during that time' (Çünkü bu, sanatçının o dönemde yaşamakta olduğu duygusal sıkıntıyı ifade etmektedir) gerekçesi, B seçeneğindeki 'Eleştirmenlere göre resimdeki bu kompozisyon sanatçının ruh halini yansıtmaktadır' (According to critics, this composition in the painting reflects the artist’s mood) ifadesini doğrudan açıklamaktadır.",
            illustrationEmoji = "🌌"
        ),
        Grade8TestQuestion(
            id = "th6_t13_q67",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nDo graphic novels and comic books mean the same thing? Because of their storytelling structure, which is centred on illustrations, they may sound alike. However, their lengths and methods of telling stories differ significantly. ---- Comic books, on the other hand, feature shorter, episodic stories that unfold across multiple issues and often leave you wanting more.",
            questionText = "67. (Boş bırakılan yere uygun gelen cümleyi bulunuz.)",
            optionA = "Graphic novels began to gain popularity in the literary world in the late 20th century.",
            optionB = "Deep themes, symbolism, and intense plot twists are prevalent in graphic novels.",
            optionC = "Graphic novels are self-contained works, typically longer, with a complete beginning, middle, and end.",
            optionD = "Characters in graphic novels go through major transformations and face challenges that test their limits.",
            optionE = "Graphic novels are usually adaptations of popular films and television series.",
            correctOption = "C",
            explanation = "Boşluktan sonra gelen 'Comic books, on the other hand, feature shorter, episodic stories that unfold across multiple issues...' (Çizgi romanlar ise diğer yandan birden fazla sayıda devam eden daha kısa, bölümlü hikayeler içerir) zıtlığı, öncesinde grafik romanların yapısını tanımlayan C seçeneğiyle tam bir tezat oluşturur: 'Grafik romanlar, genellikle daha uzun, tam bir başlangıcı, gelişmesi ve sonucu olan bağımsız eserlerdir' (Graphic novels are self-contained works, typically longer, with a complete beginning, middle, and end).",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "th6_t13_q68",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nAbsolute pitch is the ability to recognise and name a musical note by only hearing it. This remarkable skill allows individuals to identify musical notes without needing another tone as a reference. Some of the greatest classical composers, such as Mozart and Beethoven, had this special skill. ---- Yet, recent research at the University of Chicago has shown that it may be developed even in adulthood.",
            questionText = "68. (Boş bırakılan yere uygun gelen cümleyi bulunuz.)",
            optionA = "It has been considered a rare ability that can only be acquired early in life.",
            optionB = "There are also many contemporary musicians who have an absolute pitch.",
            optionC = "Individuals can participate in training programmes to develop their abilities.",
            optionD = "Factors, like a person’s first language, may affect their note identification.",
            optionE = "Only a few people are born with this talent; others can learn it later with practice.",
            correctOption = "A",
            explanation = "Boşluktan sonra gelen 'Yet, recent research at the University of Chicago has shown that it may be developed even in adulthood' (Oysa Chicago Üniversitesi'ndeki son araştırmalar bunun yetişkinlikte bile geliştirilebileceğini göstermiştir) cümlesi, A seçeneğindeki geleneksel inanışla tezat oluşturur: 'Yalnızca hayatın erken evrelerinde edinilebilen nadir bir yetenek olarak kabul edilmiştir' (It has been considered a rare ability that can only be acquired early in life).",
            illustrationEmoji = "🎵"
        ),
        Grade8TestQuestion(
            id = "th6_t13_q69",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nEbru is a traditional art form that originated in Asia. It involves floating paints on a liquid surface and then transferring the design onto paper or fabric. Artists use tools like brushes or needles to form complex designs. ---- Part of its appeal is that each print is a one-of-a-kind monotype. With its unique beauty, it is a cherished art form and is often used in calligraphy and decorative arts.",
            questionText = "69. (Boş bırakılan yere uygun gelen cümleyi bulunuz.)",
            optionA = "Each Ebru piece has vibrant and dynamic compositions as a result of unpredictable patterns.",
            optionB = "Once the desired pattern emerges, they carefully lay paper or fabric onto the surface to transfer the design.",
            optionC = "It is also known as ‘Turkish paper marbling’ and flourished during the Ottoman Empire.",
            optionD = "It has a timeless beauty that inspires artists and captivates viewers around the world.",
            optionE = "Another method of marbling is made on the surface of a thick and sticky solution, which is known as size.",
            correctOption = "B",
            explanation = "Parçada ebru yapımının adımları anlatılmaktadır: sıvı yüzeyde boyaları yüzdürmek, fırça ve iğnelerle karmaşık desenler oluşturmak... Boşlukta desen oluştuktan sonra kağıdın sıvının üzerine koyulup desenin aktarılması adımı gelmelidir: B seçeneğindeki 'İstenen desen ortaya çıktığında, deseni aktarmak için kağıdı veya kumaşı yüzeye dikkatlice yerleştirirler' (Once the desired pattern emerges, they carefully lay paper or fabric onto the surface to transfer the design). Ardından her baskının tek ve benzersiz bir monotipe dönüştüğü belirtilir.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "th6_t13_q70",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nPostcolonial literature refers to works of authors from places that were previously colonised by European powers. ---- That’s why identity, power relations, native language, and culture are frequently discussed themes. Postcolonial writers often criticise colonial ideologies and perspectives in their works and offer alternative perspectives to reclaim indigenous voices and histories.",
            questionText = "70. (Boş bırakılan yere uygun gelen cümleyi bulunuz.)",
            optionA = "Authors of this genre often describe the wealth of imperial powers.",
            optionB = "The most famous work is Things Fall Apart by Chinua Achebe.",
            optionC = "It includes various literary forms such as novels, poetry, and essays.",
            optionD = "Africa and the Caribbean were among the colonised countries.",
            optionE = "It explores the cultural and social consequences of imperialism.",
            correctOption = "E",
            explanation = "Boşluktan sonra gelen 'That’s why identity, power relations, native language, and culture are frequently discussed themes' (Bu nedenle kimlik, güç ilişkileri, anadil ve kültür sıklıkla tartışılan temalardır) cümlesi, E seçeneğindeki 'Emperyalizmin kültürel ve sosyal sonuçlarını inceler' (It explores the cultural and social consequences of imperialism) ifadesinin doğrudan sonucudur.",
            illustrationEmoji = "🌍"
        )
    )

    // =========================================================================
    // Test 14 (Questions 71 - 80): Paragraph Completion & Translations
    // =========================================================================
    val test14Questions = listOf(
        Grade8TestQuestion(
            id = "th6_t14_q71",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nAudiobooks are recordings of books which are read aloud and allow people to listen to stories instead of reading them. They are an easy option for those who may not have the time to sit down and read. Digital platforms make audiobooks more accessible and offer many chances with a few clicks. ---- Audiobooks, conversely, can be downloaded or played online right away from home.",
            questionText = "71. (Boş bırakılan yere uygun gelen cümleyi bulunuz.)",
            optionA = "Many readers like the physical pleasure of holding a book, turning over its pages, and touching its paper.",
            optionB = "Print books may need to be taken from a library or shop and require readers to physically visit the location.",
            optionC = "Reading from printed pages is often easier on the eyes compared to staring at a screen for a long time.",
            optionD = "Many audiobooks are read by professional voice actors who bring the characters and scenes to life.",
            optionE = "Mobile audiobooks enable listeners to carry a library in their pockets and enjoy books anywhere.",
            correctOption = "B",
            explanation = "Boşluktan sonraki 'Audiobooks, conversely, can be downloaded or played online right away from home' (Sesli kitaplar ise tersine, evden hemen indirilebilir ya da çevrimiçi çalınabilir) zıtlığı, basılı kitapları almak için fiziksel bir yere gitme zorunluluğundan bahseden B seçeneğiyle tam bir karşıtlık kurar: 'Basılı kitapların bir kütüphaneden veya dükkandan alınması gerekebilir ve okuyucuların orayı fiziksel olarak ziyaret etmesini gerektirir' (Print books may need to be taken from a library or shop and require readers to physically visit the location).",
            illustrationEmoji = "🎧"
        ),
        Grade8TestQuestion(
            id = "th6_t14_q72",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nScience fiction, a genre that explores futuristic ideas, alternate realities, or high technology, became popular in the 1950s. ---- Also, Cold War tensions and fears of nuclear war fuelled interest in stories that looked into technology’s consequences and humanity’s place in the universe. By blending science with fantasy, sci-fi offered an escape while reflecting the hopes and fears of the time.",
            questionText = "72. (Boş bırakılan yere uygun gelen cümleyi bulunuz.)",
            optionA = "The roots of this unique genre can be traced back much further, though.",
            optionB = "One of the most iconic works from this period is Asimov’s Foundation series.",
            optionC = "With many ideas from that time, it still influences current works of sci-fi.",
            optionD = "Rapid scientific progress in this era inspired many people’s imagination.",
            optionE = "It can cover stories that are set both in the past and present as well.",
            correctOption = "D",
            explanation = "1950'lerde popülerleşmenin nedenleri sıralanmaktadır. D seçeneğindeki 'Bu dönemdeki hızlı bilimsel ilerleme birçok insanın hayal gücüne ilham verdi' (Rapid scientific progress in this era inspired many people’s imagination) cümlesi, ardından gelen 'Ayrıca Soğuk Savaş gerilimleri ve nükleer savaş korkuları...' (Also, Cold War tensions...) ifadesiyle 'Also' bağlacı üzerinden mükemmel bir uyum sağlar.",
            illustrationEmoji = "🚀"
        ),
        Grade8TestQuestion(
            id = "th6_t14_q73",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
            questionText = "73. Children’s literature boosts creativity and imagination in young minds via engaging stories and characters.",
            optionA = "Yaratıcılığın ve hayal gücünün ürünü olan çocuk kitapları, ilginç olay örgüleri ve karakterleriyle genç beyinlere ilham verir.",
            optionB = "Çocuk edebiyatındaki ilgi çekici karakterler ve hikâyeler, genç beyinlerin hayal gücünü ve yaratıcılığını artırır.",
            optionC = "Çocuk edebiyatı, genç zihinlerin yaratıcılığını ve hayal gücünü harekete geçiren büyüleyici hikâyeler içerir.",
            optionD = "İlgi çekici hikâyeleri ve karakterleriyle çocuk kitapları, genç zihinlerin hayal gücünü ve yaratıcılığını artırır.",
            optionE = "Çocuk edebiyatı, ilgi çekici hikâyeler ve karakterler aracılığıyla genç zihinlerde yaratıcılığı ve hayal gücünü artırır.",
            correctOption = "E",
            explanation = "Özne: 'Children’s literature' (Çocuk edebiyatı), Zarf tümleci: 'via engaging stories and characters' (ilgi çekici hikâyeler ve karakterler aracılığıyla), Dolaylı tümleç: 'in young minds' (genç zihinlerde), Nesne: 'creativity and imagination' (yaratıcılığı ve hayal gücünü), Yüklem: 'boosts' (artırır). E seçeneği bu ögeleri eksiksiz ve tam sıralamayla verir.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th6_t14_q74",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
            questionText = "74. While physical materials are used in traditional art, digital art is created by tools on computers or tablets.",
            optionA = "Geleneksel sanatta fiziksel malzemeler kullanılırken dijital sanat, bilgisayar veya tabletlerdeki araçlarla oluşturulur.",
            optionB = "Dijital sanatın kullandığı araçlar bilgisayar veya tabletler iken geleneksel sanatın yararlandığı araçlar, fiziksel materyallerdir.",
            optionC = "Geleneksel sanat somut malzemelerle, dijital sanat ise bilgisayar veya tabletlerdeki araçlar yoluyla üretilir.",
            optionD = "Geleneksel sanatta fiziksel nesneler kullanılırken dijital sanatta bilgisayar veya tablet kullanılır.",
            optionE = "Dijital sanat, geleneksel sanattaki fiziksel araçların aksine bilgisayar veya tabletlerdeki araçları kullanır.",
            correctOption = "A",
            explanation = "'While physical materials are used in traditional art' = 'Geleneksel sanatta fiziksel malzemeler kullanılırken', 'digital art is created by tools on computers or tablets' = 'dijital sanat, bilgisayar veya tabletlerdeki araçlarla oluşturulur'. A seçeneği birebir doğru çeviridir.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "th6_t14_q75",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
            questionText = "75. Many libraries support local book clubs by providing meeting spaces and books to borrow.",
            optionA = "Birçok kütüphane, yerel kitap kulüplerini hem toplantı alanları hem de ödünç kitaplar sağlayarak destekler.",
            optionB = "Yerel kitap kulüplerine toplantı alanları ve ödünç kitaplar sağlayan birçok kütüphane var.",
            optionC = "Birçok kütüphane, toplantı alanları ve ödünç alınacak kitaplar sağlayarak yerel kitap kulüplerini destekler.",
            optionD = "Toplantı alanlarını ve ödünç alınacak kitapları kütüphanelerden temin eden birçok kitap kulübü bulunmaktadır.",
            optionE = "Birçok kütüphane, yerel kitap kulüplerine desteklerini toplantı alanları ve ödünç kitaplar sağlayarak yapar.",
            correctOption = "C",
            explanation = "'Many libraries' = 'Birçok kütüphane', 'by providing meeting spaces and books to borrow' = 'toplantı alanları ve ödünç alınacak kitaplar sağlayarak', 'support local book clubs' = 'yerel kitap kulüplerini destekler'. C seçeneği cümlenin tam ve doğru karşılığıdır.",
            illustrationEmoji = "🏛️"
        ),
        Grade8TestQuestion(
            id = "th6_t14_q76",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
            questionText = "76. Though some view dystopia as warning signs, others perceive it as a mirror that reflects concerns for the future.",
            optionA = "Bazıları distopyayı bir uyarı işareti olarak görse de diğerleri, geleceğe dair kaygıları yansıtan bir ayna olarak algılıyor.",
            optionB = "Kimileri tarafından ikaz olarak algılansa da diğerleri, distopyanın gelecek kaygılarını yansıttığını düşünüyor.",
            optionC = "Her ne kadar distopya bazıları için bir uyarı olsa da diğerleri, toplumun gelecek kaygısının işareti olduğuna inanıyor.",
            optionD = "Distopya, geleceğe dair bir uyarı işareti olarak görülse de bazı insanlar, geleceğe dair kaygıları yansıttığını biliyor.",
            optionE = "Distopya, geleceğe dair bir ikazdır fakat bazıları onu sadece toplumsal kaygıları yansıtan bir ayna olarak görüyor.",
            correctOption = "A",
            explanation = "'Though some view dystopia as warning signs' = 'Bazıları distopyayı bir uyarı işareti olarak görse de', 'others perceive it as a mirror that reflects concerns for the future' = 'diğerleri, geleceğe dair kaygıları yansıtan bir ayna olarak algılıyor'. A seçeneği eksiksiz ve tam çeviridir.",
            illustrationEmoji = "🪞"
        ),
        Grade8TestQuestion(
            id = "th6_t14_q77",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
            questionText = "77. Sözlü gelenek, yalnızca tarihle ilgili hikâyeler anlatan sözlü tarihin aksine masalları, efsaneleri ve ritüelleri içerir.",
            optionA = "Although oral history concentrates on historical tales and stories, oral tradition contains tales, legends, and rituals.",
            optionB = "Unlike oral tradition, which is based on gathering accounts of past events, oral history consists of myths and legends.",
            optionC = "Oral history, in contrast to oral tradition, which is concerned with preserving cultural heritage, leaves out folktales and rituals.",
            optionD = "Oral tradition, as opposed to oral history, which concentrates on recording historical occurrences, contains legends.",
            optionE = "Oral tradition includes tales, legends, and rituals, unlike oral history, which only tells stories about history.",
            correctOption = "E",
            explanation = "'Sözlü gelenek ... masalları, efsaneleri ve ritüelleri içerir' = 'Oral tradition includes tales, legends, and rituals', 'yalnızca tarihle ilgili hikâyeler anlatan sözlü tarihin aksine' = 'unlike oral history, which only tells stories about history'. E seçeneği cümlenin tam karşılığıdır.",
            illustrationEmoji = "🗣️"
        ),
        Grade8TestQuestion(
            id = "th6_t14_q78",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
            questionText = "78. Film festivalleri, çeşitli filmleri ve yapımcıları bir araya getirdiğinden sinema endüstrisi için önemlidir.",
            optionA = "Since they provide a connection between various filmmakers, film festivals are important for the film industry.",
            optionB = "Film festivals are important for the cinema industry because they bring various films and producers together.",
            optionC = "Owing to their ability to gather a number of films and filmmakers, film festivals are significant in the cinema industry.",
            optionD = "Film festivals are very significant to the world of cinema, as they bring various films and producers together.",
            optionE = "Film festivals are important in the world of cinema due to the introduction of various films and filmmakers.",
            correctOption = "B",
            explanation = "'Film festivalleri ... sinema endüstrisi için önemlidir' = 'Film festivals are important for the cinema industry', 'çeşitli filmleri ve yapımcıları bir araya getirdiğinden' = 'because they bring various films and producers together'. B seçeneği birebir ve eksiksiz çeviridir.",
            illustrationEmoji = "🎞️"
        ),
        Grade8TestQuestion(
            id = "th6_t14_q79",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
            questionText = "79. Osmanlı cam sanatında başlangıçta Selçuklu etkisi hâkim olmasına rağmen zamanla özgün bir üslup ortaya çıktı.",
            optionA = "Even though the Seljuk dominantly influenced Ottoman glass art at first, a unique style emerged as time passed.",
            optionB = "While there was an initial influence of the Seljuk in Ottoman glass art, a unique style eventually emerged.",
            optionC = "At first, Ottoman glass art was dominated by a distinct style, but over time, the Seljuks gained power.",
            optionD = "A unique style emerged over time, although the Seljuk influence was initially predominant in Ottoman glass art.",
            optionE = "Ottoman glass art gradually gained a distinct style, though it had previously been under the Seljuk influence.",
            correctOption = "D",
            explanation = "'zamanla özgün bir üslup ortaya çıktı' = 'A unique style emerged over time', 'Osmanlı cam sanatında başlangıçta Selçuklu etkisi hâkim olmasına rağmen' = 'although the Seljuk influence was initially predominant in Ottoman glass art'. D seçeneği temel ve yan cümlenin anlamını tam olarak karşılar.",
            illustrationEmoji = "🏺"
        ),
        Grade8TestQuestion(
            id = "th6_t14_q80",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
            questionText = "80. Sone geleneği 13. yüzyıla kadar uzansa da onu 14. yüzyılda popüler hâle getiren İtalyan şair Petrarca’dır.",
            optionA = "Though the sonnet tradition dates back to the 13th century, it was the Italian poet Petrarch who popularised it in the 14th century.",
            optionB = "Although the sonnet form emerged in the 13th century, it became popular with the Italian poet Petrarch in the 14th century.",
            optionC = "The sonnet tradition began in the 13th century even though the famous Italian poet Petrarch used it in the 14th century.",
            optionD = "Despite the 14th-century Italian poet Petrach’s fame with the sonnet form, it actually started in the 13th century.",
            optionE = "The sonnet tradition became popular with the Italian poet Petrarch, but it actually emerged in Italy in the 14th century.",
            correctOption = "A",
            explanation = "'Sone geleneği 13. yüzyıla kadar uzansa da' = 'Though the sonnet tradition dates back to the 13th century', 'onu 14. yüzyılda popüler hâle getiren İtalyan şair Petrarca’dır' = 'it was the Italian poet Petrarch who popularised it in the 14th century' (cleft sentence yapısı). A seçeneği birebir ve kusursuz çeviridir.",
            illustrationEmoji = "📜"
        )
    )

    // =========================================================================
    // Test 15 (Questions 81 - 90): Irrelevant Sentences
    // =========================================================================
    val test15Questions = listOf(
        Grade8TestQuestion(
            id = "th6_t15_q81",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = "81. (I) Postmodern novels employ numerous types of unconventional techniques. (II) Their aim is to challenge and question traditional ideologies and dominant perspectives. (III) Some of these novels do that by blurring the boundaries between fiction and reality. (IV) For instance, they use characters who are aware that they are in a novel. (V) That’s why, instead of following one clear plot, these novels almost always jump around in time.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "E",
            explanation = "(IV) numaralı cümlede kurgu ile gerçeklik arasındaki sınırın bulanıklaştırılmasına örnek olarak karakterlerin romanda olduklarının farkında olmaları verilmiştir. (V) numaralı cümledeki 'That’s why' (Bu yüzden) ifadesi bir önceki cümleyle mantıksal bir neden-sonuç bağı kurmamakta ve aniden zaman atlamalarına geçerek akışı bozmaktadır. Doğru cevap E'dir.",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "th6_t15_q82",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = "82. (I) Creating an ice sculpture is a hard process that requires both skill and accuracy. (II) The first step in sculpting ice is to select a clean and solid block of ice to ensure clarity and stability. (III) These sculptures attract visitors at festivals and events with their temporary beauty. (IV) The sculptor uses special tools to carve the ice into the required shape. (V) It is crucial to work quickly to prevent the ice from melting, especially in warmer environments.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Parçada bir buz heykelinin yapılış süreci ve aşamaları (blok seçimi, özel aletlerle oyma, erimemesi için hızlı çalışma) anlatılmaktadır. (III) numaralı cümle ise heykellerin festivallerde ziyaretçileri çekmesinden bahsederek yapım sürecinin akışını bozmaktadır. Doğru cevap C'dir.",
            illustrationEmoji = "🧊"
        ),
        Grade8TestQuestion(
            id = "th6_t15_q83",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = "83. (I) A tableau vivant—a ‘living picture’—is a captivating form of artistic expression. (II) Many teachers use it to get pupils involved in history or literature classes. (III) Actors or models dress up in costumes and carefully pose to recreate a famous scene from a painting, sculpture, or photograph. (IV) They stay perfectly still and silent, just like characters frozen in an artwork. (V) It is a unique way to bring art to life and engage audiences in a new and interactive way.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "B",
            explanation = "Parça 'canlı tablo' (tableau vivant) sanatının ne olduğunu ve nasıl icra edildiğini tanımlamaktadır (kostüm giyip poz verme, hareketsiz ve sessiz kalma). (II) numaralı cümle öğretmenlerin bunu derslerde kullanmasından bahsederek tanım ve betimleme akışının arasına girip bütünlüğü bozmaktadır. Doğru cevap B'dir.",
            illustrationEmoji = "🖼️"
        ),
        Grade8TestQuestion(
            id = "th6_t15_q84",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = "84. (I) The piano is often considered one of the hardest musical instruments to play. (II) It requires strong finger muscles and coordination between both hands. (III) The piano repertoire encompasses a wide range of musical styles and genres. (IV) Additionally, playing the piano demands a deep understanding of music theory. (V) So, achieving mastery over this complex instrument can take years of dedicated practice and devotion.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Parçada piyano çalmanın neden en zor enstrümanlardan biri olduğu (parmak kasları ve koordinasyon, müzik teorisi bilgisi, yıllar süren pratik) açıklanmaktadır. (III) numaralı cümle ise piyano repertuvarının genişliğinden bahsederek konu akışını bozmaktadır. Doğru cevap C'dir.",
            illustrationEmoji = "🎹"
        ),
        Grade8TestQuestion(
            id = "th6_t15_q85",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = "85. (I) Operas are quite similar to musicals, as they both integrate more than one type of art. (II) Musicals are theatrical performances that combine singing, dancing, and dialogue to tell a story. (III) They are performed with memorable choreography that develops the plot and characters. (IV) There are various genres of musicals, from drama to comedy. (V) One famous example of these genres is Cats.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "A",
            explanation = "(II) numaralı cümleden itibaren parça bütünüyle müzikalleri (tanımı, koreografisi, türleri ve Cats örneği) ele almaktadır. (I) numaralı cümle ise operalardan ve benzerliklerinden bahsederek genel bir giriş yapmakta ancak devamında opera hiç geçmemektedir. Doğru cevap A'dır.",
            illustrationEmoji = "🎭"
        ),
        Grade8TestQuestion(
            id = "th6_t15_q86",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = "86. (I) Of Mice and Men is a novel written by John Steinbeck. (II) It tells the story of two friends, George and Lennie, who travel together looking for work during the Great Depression. (III) George is smart but small, while Lennie is strong but has a mental disability. (IV) The Grapes of Wrath is another famous novel by the same author. (V) The novel explores their dreams, struggles, and the challenges they face as they try to make a better life for themselves.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "D",
            explanation = "(V) numaralı cümledeki 'their dreams, struggles...' (onların hayalleri, mücadeleleri...) ifadesi (II) ve (III) numaralı cümlelerdeki George ve Lennie'ye gönderme yapmaktadır. (IV) numaralı cümle araya girip Steinbeck'in bir diğer romanı Gazap Üzümleri'nden bahsederek George ve Lennie hakkındaki anlatım bağını koparmaktadır. Doğru cevap D'dir.",
            illustrationEmoji = "🐭"
        ),
        Grade8TestQuestion(
            id = "th6_t15_q87",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = "87. (I) Turkish cinema is known for its unique storytelling and exploration of cultural and social themes. (II) It has a rich history with films in diverse genres and gifted actors. (III) Turkish films and actors have gained worldwide popularity and value. (IV) Both domestic film festivals, such as those in Antalya and Adana, and international ones, like Cannes and Berlin, have awarded them. (V) The festivals offer opportunities for networking and cooperation.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "E",
            explanation = "Parça Türk sinemasının kalitesini, oyuncularını, dünyadaki tanınırlığını ve yurt içi/dışı festivallerden aldığı ödülleri anlatmaktadır. (V) numaralı cümle ise film festivallerinin genel olarak iş birliği ve iletişim fırsatları sunmasından bahsederek konudan sapmaktadır. Doğru cevap E'dir.",
            illustrationEmoji = "🎬"
        ),
        Grade8TestQuestion(
            id = "th6_t15_q88",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = "88. (I) Storytellers who bring stories to life play a vital role in audiobooks. (II) Audiobooks offer an easy way for us to enjoy literature while on the move. (III) Busy people prefer them over traditional reading due to their convenience. (IV) Additionally, they can be a great option for the visually impaired. (V) By listening to audiobooks, they can still experience the joy of reading without having to see the words on a page.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "A",
            explanation = "(II), (III), (IV) ve (V) numaralı cümleler sesli kitapların dinleyicilere sağladığı kolaylıkları (hareket halindeyken dinleme, yoğun insanların tercihi, görme engelliler için erişilebilirlik) ele almaktadır. (I) numaralı cümle ise seslendirmenlerin/anlatıcıların rolünden bahsederek bu odak noktasının dışında kalmaktadır. Doğru cevap A'dır.",
            illustrationEmoji = "🎧"
        ),
        Grade8TestQuestion(
            id = "th6_t15_q89",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "89. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = "89. (I) Most psychologists still have not agreed on a definition of emotional intelligence. (II) Therefore, they define emotional intelligence in various ways, depending on which expert you ask. (III) The ‘discovery’ of the concept of emotional intelligence came about accidentally. (IV) Most definitions of emotional intelligence focus on your ability to be aware of, understand, and manage both your own as well as other people’s emotions in order to adapt to life’s demands and pressures. (V) Another definition is the ability to tune in to the world, to read situations, and to connect with others while taking charge of your own life.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Parçada duygusal zekanın farklı tanımları (üzerinde uzlaşılan tek bir tanım olmaması, çoğu tanımın duyguları anlama ve yönetmeye odaklanması, bir diğer tanımın dünyaya uyum sağlama yeteneği olması) ele alınmaktadır. (III) numaralı cümle kavramın tesadüfen keşfedildiğinden bahsederek tanımlarla ilgili tartışmanın dışına çıkmaktadır. Doğru cevap C'dir.",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "th6_t15_q90",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "89. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
            questionText = "90. (I) A new electronic tattoo listens to the sounds of the human body, including the heart and muscles. (II) The sensor-loaded skin patch could be used for medical monitoring, like to detect irregular heartbeats, for example. (III) Electronic tattoos are a controversial issue as some people believe that they may harm the body because of the chemicals they include. (IV) Placed on the throat, it could also act as a human-machine interface by picking up the vibrations of your voice, even in noisy conditions. (V) In one demonstration, people used it to play games by voice control at a crowded party.",
            optionA = "I",
            optionB = "II",
            optionC = "III",
            optionD = "IV",
            optionE = "V",
            correctOption = "C",
            explanation = "Parça vücut seslerini dinleyen yeni bir elektronik dövmenin tıbbi ve teknolojik kullanım alanlarını (düzensiz kalp atışı tespiti, insan-makine arayüzü, sesle oyun kontrolü) anlatmaktadır. (III) numaralı cümle ise kimyasallardan dolayı vücuda zarar verebileceği tartışmasına girerek olumlu teknik işlev akışını bozmaktadır. Doğru cevap C'dir.",
            illustrationEmoji = "🔬"
        )
    )

}
