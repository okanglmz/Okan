import json

questions_data = [
    # Q61
    {
        "num": 61,
        "type": "situation",
        "situation": "You are working on a graphic novel project. You are responsible for the story and the dialogue, while your teammates do the artwork. During a meeting, one of them says the dialogue is too long and is taking up too much space to leave room for the artwork. You disagree with her and say: ----",
        "prompt": "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
        "options": [
            "Let’s experiment with some changes to the script and remove the inessential parts of it, then.",
            "Let me know the specific panels where you think we can cut down the dialogue, please.",
            "I can focus on shortening the dialogue in less critical moments and keeping it impactful for key scenes.",
            "I think we should look for options to convey the story through visual elements instead of dialogue.",
            "I understand your concern, but the dialogue serves an important purpose in developing the story."
        ],
        "correct": "E",
        "explanation": "Ekip arkadaşınız diyaloğun çok uzun olduğunu ve çizimlere yer bırakmadığını söylüyor. Siz ise onun bu fikrine katılmıyorsunuz ('You disagree with her'). E seçeneği 'Endişeni anlıyorum ama diyalog hikayeyi geliştirmede önemli bir amaca hizmet ediyor' (I understand your concern, but the dialogue serves an important purpose in developing the story) diyerek kibarca itiraz etmekte ve diyaloğu savunmaktadır.",
        "emoji": "🎨"
    },
    # Q62
    {
        "num": 62,
        "type": "situation",
        "situation": "A friend of yours wants to participate in a short story writing competition, but she is feeling unsure about her writing skills. You know that she has been working hard on her writing and has shown great improvement over time. So, you say to encourage her: ----",
        "prompt": "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
        "options": [
            "Why don’t you just relax? It’s not the end of the world if you don’t win.",
            "I think you need to practise writing regularly to build your confidence.",
            "I’m happy to read your story and offer comments if you’d like.",
            "I’ve no doubt that your hard work and dedication will bring you success in the contest.",
            "If I were you, I’d try my luck in a poetry contest instead."
        ],
        "correct": "D",
        "explanation": "Arkadaşınız yazma becerileri konusunda güvensiz hissediyor, ancak siz onun çok çalıştığını ve kendini geliştirdiğini biliyorsunuz. Onu cesaretlendirmek için ('encourage her') D seçeneğindeki 'Çok çalışmanın ve özverinin sana yarışmada başarı getireceğinden hiç şüphem yok' (I’ve no doubt that your hard work and dedication will bring you success in the contest) ifadesini söylersiniz.",
        "emoji": "✍️"
    },
    # Q63
    {
        "num": 63,
        "type": "situation",
        "situation": "You are a screenwriter who works hard to adapt a popular book into a film. The director wants to use her creativity and change some crucial plot points. On the other hand, you believe that remaining faithful to the book is essential not to disappoint the book’s readership. So you say: ----",
        "prompt": "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
        "options": [
            "To me, we need to make the story our own; modifying the plot is the only way to achieve that.",
            "Well, the author of the book might feel uncomfortable if we go too far from the original plot.",
            "I think we should consider the expectations of the book’s fanbase, as the changes may upset them.",
            "I’m sure changing the timeline of the original story will definitely disturb the audience of the film.",
            "I absolutely agree with you; when key plot points are changed, it can add a fresh perspective to the film."
        ],
        "correct": "C",
        "explanation": "Yönetmen önemli olay örgüsü noktalarını değiştirmek istiyor, siz ise kitabın okurlarını hayal kırıklığına uğratmamak için kitaba sadık kalınması gerektiğine inanıyorsunuz ('remaining faithful to the book is essential not to disappoint the book’s readership'). C seçeneği 'Değişiklikler onları üzebileceği için kitabın hayran kitlesinin beklentilerini göz önünde bulundurmalıyız' (I think we should consider the expectations of the book’s fanbase, as the changes may upset them) düşüncenizi tam olarak aktarır.",
        "emoji": "🎬"
    },
    # Q64
    {
        "num": 64,
        "type": "situation",
        "situation": "You finally find the book that you have been looking for in a second-hand bookstore. It is more expensive than you expected, but you are determined to buy it due to its rarity and significance to your collection. You want to ask for a discount. So you say: ----",
        "prompt": "61. - 64. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
        "options": [
            "Can I exchange this book for another one in your store?",
            "Do you have customers who complain about your prices?",
            "Why are all the books in your store so expensive?",
            "Do you think this book is worth the price that you’re asking for?",
            "Could you possibly sell me this book at a lower price?"
        ],
        "correct": "E",
        "explanation": "İkinci el kitapçıda nadir bir kitap buldunuz, fiyatı yüksek ama almakta kararlısınız ve indirim istemek istiyorsunuz ('want to ask for a discount'). E seçeneği 'Bu kitabı bana daha düşük bir fiyata satmanız mümkün olabilir mi?' (Could you possibly sell me this book at a lower price?) son derece kibar ve duruma tam uyan bir indirim talebidir.",
        "emoji": "📚"
    },
    # Q65
    {
        "num": 65,
        "type": "paragraph_completion",
        "prompt": "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nİzmir Book Fair is one of the major literary events in Türkiye and is held annually. It hosts a diverse range of publishers, booksellers, and authors who display their works in different categories. Thus, attendees have the opportunity to meet with many literary works. ---- Therefore, it attracts a lot of visitors, including both literature and art enthusiasts.",
        "options": [
            "It runs for about a week, which allows visitors plenty of time to explore the book stands.",
            "Various books of different genres can be found there, such as poetry, children’s literature, and more.",
            "The event provides a platform for publishers to sell their books directly to visitors.",
            "The fair also includes artistic activities, such as performances, exhibitions, and screenings.",
            "It is usually held at the İzmir International Fair Centre, which has a lot of room for guests."
        ],
        "correct": "D",
        "explanation": "Boşluktan sonraki cümlede fuarın 'hem edebiyat hem de sanat meraklılarını' (both literature and art enthusiasts) cezbettiği belirtilmektedir. Önceki cümlelerde edebiyat kısmından bahsedildiğine göre, sanat meraklılarının da neden geldiğini açıklayan D seçeneği 'Fuar ayrıca gösteriler, sergiler ve film gösterimleri gibi sanatsal etkinlikleri de içerir' (The fair also includes artistic activities, such as performances, exhibitions, and screenings) boşluğa tam oturur.",
        "emoji": "🎪"
    },
    # Q66
    {
        "num": 66,
        "type": "paragraph_completion",
        "prompt": "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nThe Starry Night is one of Vincent van Gogh’s most iconic paintings. The artwork portrays trees and a fast-moving starry night sky in a circular direction. ---- This is because it expresses the emotional trouble that he was also suffering during that time. The painting is regarded in the art world as a masterpiece and a symbol of the artist’s extraordinary talent.",
        "options": [
            "Some say that the painting showcases Van Gogh’s love for the natural world.",
            "According to critics, this composition in the painting reflects the artist’s mood.",
            "The peaceful atmosphere in the work may represent the painter’s calm state of mind.",
            "Others believe that the arrangement of stars shows his interest in astronomy.",
            "To some people, the trees might symbolise Van Gogh’s personal struggles."
        ],
        "correct": "B",
        "explanation": "Boşluktan sonraki 'This is because it expresses the emotional trouble that he was also suffering during that time' (Çünkü bu, sanatçının o dönemde yaşamakta olduğu duygusal sıkıntıyı ifade etmektedir) gerekçesi, B seçeneğindeki 'Eleştirmenlere göre resimdeki bu kompozisyon sanatçının ruh halini yansıtmaktadır' (According to critics, this composition in the painting reflects the artist’s mood) ifadesini doğrudan açıklamaktadır.",
        "emoji": "🌌"
    },
    # Q67
    {
        "num": 67,
        "type": "paragraph_completion",
        "prompt": "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nDo graphic novels and comic books mean the same thing? Because of their storytelling structure, which is centred on illustrations, they may sound alike. However, their lengths and methods of telling stories differ significantly. ---- Comic books, on the other hand, feature shorter, episodic stories that unfold across multiple issues and often leave you wanting more.",
        "options": [
            "Graphic novels began to gain popularity in the literary world in the late 20th century.",
            "Deep themes, symbolism, and intense plot twists are prevalent in graphic novels.",
            "Graphic novels are self-contained works, typically longer, with a complete beginning, middle, and end.",
            "Characters in graphic novels go through major transformations and face challenges that test their limits.",
            "Graphic novels are usually adaptations of popular films and television series."
        ],
        "correct": "C",
        "explanation": "Boşluktan sonra gelen 'Comic books, on the other hand, feature shorter, episodic stories that unfold across multiple issues...' (Çizgi romanlar ise diğer yandan birden fazla sayıda devam eden daha kısa, bölümlü hikayeler içerir) zıtlığı, öncesinde grafik romanların yapısını tanımlayan C seçeneğiyle tam bir tezat oluşturur: 'Grafik romanlar, genellikle daha uzun, tam bir başlangıcı, gelişmesi ve sonucu olan bağımsız eserlerdir' (Graphic novels are self-contained works, typically longer, with a complete beginning, middle, and end).",
        "emoji": "📖"
    },
    # Q68
    {
        "num": 68,
        "type": "paragraph_completion",
        "prompt": "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nAbsolute pitch is the ability to recognise and name a musical note by only hearing it. This remarkable skill allows individuals to identify musical notes without needing another tone as a reference. Some of the greatest classical composers, such as Mozart and Beethoven, had this special skill. ---- Yet, recent research at the University of Chicago has shown that it may be developed even in adulthood.",
        "options": [
            "It has been considered a rare ability that can only be acquired early in life.",
            "There are also many contemporary musicians who have an absolute pitch.",
            "Individuals can participate in training programmes to develop their abilities.",
            "Factors, like a person’s first language, may affect their note identification.",
            "Only a few people are born with this talent; others can learn it later with practice."
        ],
        "correct": "A",
        "explanation": "Boşluktan sonra gelen 'Yet, recent research at the University of Chicago has shown that it may be developed even in adulthood' (Oysa Chicago Üniversitesi'ndeki son araştırmalar bunun yetişkinlikte bile geliştirilebileceğini göstermiştir) cümlesi, A seçeneğindeki geleneksel inanışla tezat oluşturur: 'Yalnızca hayatın erken evrelerinde edinilebilen nadir bir yetenek olarak kabul edilmiştir' (It has been considered a rare ability that can only be acquired early in life).",
        "emoji": "🎵"
    },
    # Q69
    {
        "num": 69,
        "type": "paragraph_completion",
        "prompt": "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nEbru is a traditional art form that originated in Asia. It involves floating paints on a liquid surface and then transferring the design onto paper or fabric. Artists use tools like brushes or needles to form complex designs. ---- Part of its appeal is that each print is a one-of-a-kind monotype. With its unique beauty, it is a cherished art form and is often used in calligraphy and decorative arts.",
        "options": [
            "Each Ebru piece has vibrant and dynamic compositions as a result of unpredictable patterns.",
            "Once the desired pattern emerges, they carefully lay paper or fabric onto the surface to transfer the design.",
            "It is also known as ‘Turkish paper marbling’ and flourished during the Ottoman Empire.",
            "It has a timeless beauty that inspires artists and captivates viewers around the world.",
            "Another method of marbling is made on the surface of a thick and sticky solution, which is known as size."
        ],
        "correct": "B",
        "explanation": "Parçada ebru yapımının adımları anlatılmaktadır: sıvı yüzeyde boyaları yüzdürmek, fırça ve iğnelerle karmaşık desenler oluşturmak... Boşlukta desen oluştuktan sonra kağıdın sıvının üzerine koyulup desenin aktarılması adımı gelmelidir: B seçeneğindeki 'İstenen desen ortaya çıktığında, deseni aktarmak için kağıdı veya kumaşı yüzeye dikkatlice yerleştirirler' (Once the desired pattern emerges, they carefully lay paper or fabric onto the surface to transfer the design). Ardından her baskının tek ve benzersiz bir monotipe dönüştüğü belirtilir.",
        "emoji": "🎨"
    },
    # Q70
    {
        "num": 70,
        "type": "paragraph_completion",
        "prompt": "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nPostcolonial literature refers to works of authors from places that were previously colonised by European powers. ---- That’s why identity, power relations, native language, and culture are frequently discussed themes. Postcolonial writers often criticise colonial ideologies and perspectives in their works and offer alternative perspectives to reclaim indigenous voices and histories.",
        "options": [
            "Authors of this genre often describe the wealth of imperial powers.",
            "The most famous work is Things Fall Apart by Chinua Achebe.",
            "It includes various literary forms such as novels, poetry, and essays.",
            "Africa and the Caribbean were among the colonised countries.",
            "It explores the cultural and social consequences of imperialism."
        ],
        "correct": "E",
        "explanation": "Boşluktan sonra gelen 'That’s why identity, power relations, native language, and culture are frequently discussed themes' (Bu nedenle kimlik, güç ilişkileri, anadil ve kültür sıklıkla tartışılan temalardır) cümlesi, E seçeneğindeki 'Emperyalizmin kültürel ve sosyal sonuçlarını inceler' (It explores the cultural and social consequences of imperialism) ifadesinin doğrudan sonucudur.",
        "emoji": "🌍"
    },
    # Q71
    {
        "num": 71,
        "type": "paragraph_completion",
        "prompt": "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nAudiobooks are recordings of books which are read aloud and allow people to listen to stories instead of reading them. They are an easy option for those who may not have the time to sit down and read. Digital platforms make audiobooks more accessible and offer many chances with a few clicks. ---- Audiobooks, conversely, can be downloaded or played online right away from home.",
        "options": [
            "Many readers like the physical pleasure of holding a book, turning over its pages, and touching its paper.",
            "Print books may need to be taken from a library or shop and require readers to physically visit the location.",
            "Reading from printed pages is often easier on the eyes compared to staring at a screen for a long time.",
            "Many audiobooks are read by professional voice actors who bring the characters and scenes to life.",
            "Mobile audiobooks enable listeners to carry a library in their pockets and enjoy books anywhere."
        ],
        "correct": "B",
        "explanation": "Boşluktan sonraki 'Audiobooks, conversely, can be downloaded or played online right away from home' (Sesli kitaplar ise tersine, evden hemen indirilebilir ya da çevrimiçi çalınabilir) zıtlığı, basılı kitapları almak için fiziksel bir yere gitme zorunluluğundan bahseden B seçeneğiyle tam bir karşıtlık kurar: 'Basılı kitapların bir kütüphaneden veya dükkandan alınması gerekebilir ve okuyucuların orayı fiziksel olarak ziyaret etmesini gerektirir' (Print books may need to be taken from a library or shop and require readers to physically visit the location).",
        "emoji": "🎧"
    },
    # Q72
    {
        "num": 72,
        "type": "paragraph_completion",
        "prompt": "65. - 72. sorularda, boş bırakılan yere, parçada anlam bütünlüğünü sağlamak için getirilebilecek cümleyi bulunuz.\n\nScience fiction, a genre that explores futuristic ideas, alternate realities, or high technology, became popular in the 1950s. ---- Also, Cold War tensions and fears of nuclear war fuelled interest in stories that looked into technology’s consequences and humanity’s place in the universe. By blending science with fantasy, sci-fi offered an escape while reflecting the hopes and fears of the time.",
        "options": [
            "The roots of this unique genre can be traced back much further, though.",
            "One of the most iconic works from this period is Asimov’s Foundation series.",
            "With many ideas from that time, it still influences current works of sci-fi.",
            "Rapid scientific progress in this era inspired many people’s imagination.",
            "It can cover stories that are set both in the past and present as well."
        ],
        "correct": "D",
        "explanation": "1950'lerde popülerleşmenin nedenleri sıralanmaktadır. D seçeneğindeki 'Bu dönemdeki hızlı bilimsel ilerleme birçok insanın hayal gücüne ilham verdi' (Rapid scientific progress in this era inspired many people’s imagination) cümlesi, ardından gelen 'Ayrıca Soğuk Savaş gerilimleri ve nükleer savaş korkuları...' (Also, Cold War tensions...) ifadesiyle 'Also' bağlacı üzerinden mükemmel bir uyum sağlar.",
        "emoji": "🚀"
    },
    # Q73
    {
        "num": 73,
        "type": "translation_en_tr",
        "prompt": "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
        "questionText": "73. Children’s literature boosts creativity and imagination in young minds via engaging stories and characters.",
        "options": [
            "Yaratıcılığın ve hayal gücünün ürünü olan çocuk kitapları, ilginç olay örgüleri ve karakterleriyle genç beyinlere ilham verir.",
            "Çocuk edebiyatındaki ilgi çekici karakterler ve hikâyeler, genç beyinlerin hayal gücünü ve yaratıcılığını artırır.",
            "Çocuk edebiyatı, genç zihinlerin yaratıcılığını ve hayal gücünü harekete geçiren büyüleyici hikâyeler içerir.",
            "İlgi çekici hikâyeleri ve karakterleriyle çocuk kitapları, genç zihinlerin hayal gücünü ve yaratıcılığını artırır.",
            "Çocuk edebiyatı, ilgi çekici hikâyeler ve karakterler aracılığıyla genç zihinlerde yaratıcılığı ve hayal gücünü artırır."
        ],
        "correct": "E",
        "explanation": "Özne: 'Children’s literature' (Çocuk edebiyatı), Zarf tümleci: 'via engaging stories and characters' (ilgi çekici hikâyeler ve karakterler aracılığıyla), Dolaylı tümleç: 'in young minds' (genç zihinlerde), Nesne: 'creativity and imagination' (yaratıcılığı ve hayal gücünü), Yüklem: 'boosts' (artırır). E seçeneği bu ögeleri eksiksiz ve tam sıralamayla verir.",
        "emoji": "📚"
    },
    # Q74
    {
        "num": 74,
        "type": "translation_en_tr",
        "prompt": "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
        "questionText": "74. While physical materials are used in traditional art, digital art is created by tools on computers or tablets.",
        "options": [
            "Geleneksel sanatta fiziksel malzemeler kullanılırken dijital sanat, bilgisayar veya tabletlerdeki araçlarla oluşturulur.",
            "Dijital sanatın kullandığı araçlar bilgisayar veya tabletler iken geleneksel sanatın yararlandığı araçlar, fiziksel materyallerdir.",
            "Geleneksel sanat somut malzemelerle, dijital sanat ise bilgisayar veya tabletlerdeki araçlar yoluyla üretilir.",
            "Geleneksel sanatta fiziksel nesneler kullanılırken dijital sanatta bilgisayar veya tablet kullanılır.",
            "Dijital sanat, geleneksel sanattaki fiziksel araçların aksine bilgisayar veya tabletlerdeki araçları kullanır."
        ],
        "correct": "A",
        "explanation": "'While physical materials are used in traditional art' = 'Geleneksel sanatta fiziksel malzemeler kullanılırken', 'digital art is created by tools on computers or tablets' = 'dijital sanat, bilgisayar veya tabletlerdeki araçlarla oluşturulur'. A seçeneği birebir doğru çeviridir.",
        "emoji": "🎨"
    },
    # Q75
    {
        "num": 75,
        "type": "translation_en_tr",
        "prompt": "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
        "questionText": "75. Many libraries support local book clubs by providing meeting spaces and books to borrow.",
        "options": [
            "Birçok kütüphane, yerel kitap kulüplerini hem toplantı alanları hem de ödünç kitaplar sağlayarak destekler.",
            "Yerel kitap kulüplerine toplantı alanları ve ödünç kitaplar sağlayan birçok kütüphane var.",
            "Birçok kütüphane, toplantı alanları ve ödünç alınacak kitaplar sağlayarak yerel kitap kulüplerini destekler.",
            "Toplantı alanlarını ve ödünç alınacak kitapları kütüphanelerden temin eden birçok kitap kulübü bulunmaktadır.",
            "Birçok kütüphane, yerel kitap kulüplerine desteklerini toplantı alanları ve ödünç kitaplar sağlayarak yapar."
        ],
        "correct": "C",
        "explanation": "'Many libraries' = 'Birçok kütüphane', 'by providing meeting spaces and books to borrow' = 'toplantı alanları ve ödünç alınacak kitaplar sağlayarak', 'support local book clubs' = 'yerel kitap kulüplerini destekler'. C seçeneği cümlenin tam ve doğru karşılığıdır.",
        "emoji": "🏛️"
    },
    # Q76
    {
        "num": 76,
        "type": "translation_en_tr",
        "prompt": "73. - 76. sorularda, verilen İngilizce cümleye anlamca en yakın Türkçe cümleyi bulunuz.",
        "questionText": "76. Though some view dystopia as warning signs, others perceive it as a mirror that reflects concerns for the future.",
        "options": [
            "Bazıları distopyayı bir uyarı işareti olarak görse de diğerleri, geleceğe dair kaygıları yansıtan bir ayna olarak algılıyor.",
            "Kimileri tarafından ikaz olarak algılansa da diğerleri, distopyanın gelecek kaygılarını yansıttığını düşünüyor.",
            "Her ne kadar distopya bazıları için bir uyarı olsa da diğerleri, toplumun gelecek kaygısının işareti olduğuna inanıyor.",
            "Distopya, geleceğe dair bir uyarı işareti olarak görülse de bazı insanlar, geleceğe dair kaygıları yansıttığını biliyor.",
            "Distopya, geleceğe dair bir ikazdır fakat bazıları onu sadece toplumsal kaygıları yansıtan bir ayna olarak görüyor."
        ],
        "correct": "A",
        "explanation": "'Though some view dystopia as warning signs' = 'Bazıları distopyayı bir uyarı işareti olarak görse de', 'others perceive it as a mirror that reflects concerns for the future' = 'diğerleri, geleceğe dair kaygıları yansıtan bir ayna olarak algılıyor'. A seçeneği eksiksiz ve tam çeviridir.",
        "emoji": "🪞"
    },
    # Q77
    {
        "num": 77,
        "type": "translation_tr_en",
        "prompt": "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
        "questionText": "77. Sözlü gelenek, yalnızca tarihle ilgili hikâyeler anlatan sözlü tarihin aksine masalları, efsaneleri ve ritüelleri içerir.",
        "options": [
            "Although oral history concentrates on historical tales and stories, oral tradition contains tales, legends, and rituals.",
            "Unlike oral tradition, which is based on gathering accounts of past events, oral history consists of myths and legends.",
            "Oral history, in contrast to oral tradition, which is concerned with preserving cultural heritage, leaves out folktales and rituals.",
            "Oral tradition, as opposed to oral history, which concentrates on recording historical occurrences, contains legends.",
            "Oral tradition includes tales, legends, and rituals, unlike oral history, which only tells stories about history."
        ],
        "correct": "E",
        "explanation": "'Sözlü gelenek ... masalları, efsaneleri ve ritüelleri içerir' = 'Oral tradition includes tales, legends, and rituals', 'yalnızca tarihle ilgili hikâyeler anlatan sözlü tarihin aksine' = 'unlike oral history, which only tells stories about history'. E seçeneği cümlenin tam karşılığıdır.",
        "emoji": "🗣️"
    },
    # Q78
    {
        "num": 78,
        "type": "translation_tr_en",
        "prompt": "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
        "questionText": "78. Film festivalleri, çeşitli filmleri ve yapımcıları bir araya getirdiğinden sinema endüstrisi için önemlidir.",
        "options": [
            "Since they provide a connection between various filmmakers, film festivals are important for the film industry.",
            "Film festivals are important for the cinema industry because they bring various films and producers together.",
            "Owing to their ability to gather a number of films and filmmakers, film festivals are significant in the cinema industry.",
            "Film festivals are very significant to the world of cinema, as they bring various films and producers together.",
            "Film festivals are important in the world of cinema due to the introduction of various films and filmmakers."
        ],
        "correct": "B",
        "explanation": "'Film festivalleri ... sinema endüstrisi için önemlidir' = 'Film festivals are important for the cinema industry', 'çeşitli filmleri ve yapımcıları bir araya getirdiğinden' = 'because they bring various films and producers together'. B seçeneği birebir ve eksiksiz çeviridir.",
        "emoji": "🎞️"
    },
    # Q79
    {
        "num": 79,
        "type": "translation_tr_en",
        "prompt": "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
        "questionText": "79. Osmanlı cam sanatında başlangıçta Selçuklu etkisi hâkim olmasına rağmen zamanla özgün bir üslup ortaya çıktı.",
        "options": [
            "Even though the Seljuk dominantly influenced Ottoman glass art at first, a unique style emerged as time passed.",
            "While there was an initial influence of the Seljuk in Ottoman glass art, a unique style eventually emerged.",
            "At first, Ottoman glass art was dominated by a distinct style, but over time, the Seljuks gained power.",
            "A unique style emerged over time, although the Seljuk influence was initially predominant in Ottoman glass art.",
            "Ottoman glass art gradually gained a distinct style, though it had previously been under the Seljuk influence."
        ],
        "correct": "D",
        "explanation": "'zamanla özgün bir üslup ortaya çıktı' = 'A unique style emerged over time', 'Osmanlı cam sanatında başlangıçta Selçuklu etkisi hâkim olmasına rağmen' = 'although the Seljuk influence was initially predominant in Ottoman glass art'. D seçeneği temel ve yan cümlenin anlamını tam olarak karşılar.",
        "emoji": "🏺"
    },
    # Q80
    {
        "num": 80,
        "type": "translation_tr_en",
        "prompt": "77. - 80. sorularda, verilen Türkçe cümleye anlamca en yakın İngilizce cümleyi bulunuz.",
        "questionText": "80. Sone geleneği 13. yüzyıla kadar uzansa da onu 14. yüzyılda popüler hâle getiren İtalyan şair Petrarca’dır.",
        "options": [
            "Though the sonnet tradition dates back to the 13th century, it was the Italian poet Petrarch who popularised it in the 14th century.",
            "Although the sonnet form emerged in the 13th century, it became popular with the Italian poet Petrarch in the 14th century.",
            "The sonnet tradition began in the 13th century even though the famous Italian poet Petrarch used it in the 14th century.",
            "Despite the 14th-century Italian poet Petrach’s fame with the sonnet form, it actually started in the 13th century.",
            "The sonnet tradition became popular with the Italian poet Petrarch, but it actually emerged in Italy in the 14th century."
        ],
        "correct": "A",
        "explanation": "'Sone geleneği 13. yüzyıla kadar uzansa da' = 'Though the sonnet tradition dates back to the 13th century', 'onu 14. yüzyılda popüler hâle getiren İtalyan şair Petrarca’dır' = 'it was the Italian poet Petrarch who popularised it in the 14th century' (cleft sentence yapısı). A seçeneği birebir ve kusursuz çeviridir.",
        "emoji": "📜"
    },
    # Q81
    {
        "num": 81,
        "type": "irrelevant",
        "prompt": "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
        "questionText": "81. (I) Postmodern novels employ numerous types of unconventional techniques. (II) Their aim is to challenge and question traditional ideologies and dominant perspectives. (III) Some of these novels do that by blurring the boundaries between fiction and reality. (IV) For instance, they use characters who are aware that they are in a novel. (V) That’s why, instead of following one clear plot, these novels almost always jump around in time.",
        "options": ["I", "II", "III", "IV", "V"],
        "correct": "E",
        "explanation": "(IV) numaralı cümlede kurgu ile gerçeklik arasındaki sınırın bulanıklaştırılmasına örnek olarak karakterlerin romanda olduklarının farkında olmaları verilmiştir. (V) numaralı cümledeki 'That’s why' (Bu yüzden) ifadesi bir önceki cümleyle mantıksal bir neden-sonuç bağı kurmamakta ve aniden zaman atlamalarına geçerek akışı bozmaktadır. Doğru cevap E'dir.",
        "emoji": "📖"
    },
    # Q82
    {
        "num": 82,
        "type": "irrelevant",
        "prompt": "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
        "questionText": "82. (I) Creating an ice sculpture is a hard process that requires both skill and accuracy. (II) The first step in sculpting ice is to select a clean and solid block of ice to ensure clarity and stability. (III) These sculptures attract visitors at festivals and events with their temporary beauty. (IV) The sculptor uses special tools to carve the ice into the required shape. (V) It is crucial to work quickly to prevent the ice from melting, especially in warmer environments.",
        "options": ["I", "II", "III", "IV", "V"],
        "correct": "C",
        "explanation": "Parçada bir buz heykelinin yapılış süreci ve aşamaları (blok seçimi, özel aletlerle oyma, erimemesi için hızlı çalışma) anlatılmaktadır. (III) numaralı cümle ise heykellerin festivallerde ziyaretçileri çekmesinden bahsederek yapım sürecinin akışını bozmaktadır. Doğru cevap C'dir.",
        "emoji": "🧊"
    },
    # Q83
    {
        "num": 83,
        "type": "irrelevant",
        "prompt": "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
        "questionText": "83. (I) A tableau vivant—a ‘living picture’—is a captivating form of artistic expression. (II) Many teachers use it to get pupils involved in history or literature classes. (III) Actors or models dress up in costumes and carefully pose to recreate a famous scene from a painting, sculpture, or photograph. (IV) They stay perfectly still and silent, just like characters frozen in an artwork. (V) It is a unique way to bring art to life and engage audiences in a new and interactive way.",
        "options": ["I", "II", "III", "IV", "V"],
        "correct": "B",
        "explanation": "Parça 'canlı tablo' (tableau vivant) sanatının ne olduğunu ve nasıl icra edildiğini tanımlamaktadır (kostüm giyip poz verme, hareketsiz ve sessiz kalma). (II) numaralı cümle öğretmenlerin bunu derslerde kullanmasından bahsederek tanım ve betimleme akışının arasına girip bütünlüğü bozmaktadır. Doğru cevap B'dir.",
        "emoji": "🖼️"
    },
    # Q84
    {
        "num": 84,
        "type": "irrelevant",
        "prompt": "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
        "questionText": "84. (I) The piano is often considered one of the hardest musical instruments to play. (II) It requires strong finger muscles and coordination between both hands. (III) The piano repertoire encompasses a wide range of musical styles and genres. (IV) Additionally, playing the piano demands a deep understanding of music theory. (V) So, achieving mastery over this complex instrument can take years of dedicated practice and devotion.",
        "options": ["I", "II", "III", "IV", "V"],
        "correct": "C",
        "explanation": "Parçada piyano çalmanın neden en zor enstrümanlardan biri olduğu (parmak kasları ve koordinasyon, müzik teorisi bilgisi, yıllar süren pratik) açıklanmaktadır. (III) numaralı cümle ise piyano repertuvarının genişliğinden bahsederek konu akışını bozmaktadır. Doğru cevap C'dir.",
        "emoji": "🎹"
    },
    # Q85
    {
        "num": 85,
        "type": "irrelevant",
        "prompt": "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
        "questionText": "85. (I) Operas are quite similar to musicals, as they both integrate more than one type of art. (II) Musicals are theatrical performances that combine singing, dancing, and dialogue to tell a story. (III) They are performed with memorable choreography that develops the plot and characters. (IV) There are various genres of musicals, from drama to comedy. (V) One famous example of these genres is Cats.",
        "options": ["I", "II", "III", "IV", "V"],
        "correct": "A",
        "explanation": "(II) numaralı cümleden itibaren parça bütünüyle müzikalleri (tanımı, koreografisi, türleri ve Cats örneği) ele almaktadır. (I) numaralı cümle ise operalardan ve benzerliklerinden bahsederek genel bir giriş yapmakta ancak devamında opera hiç geçmemektedir. Doğru cevap A'dır.",
        "emoji": "🎭"
    },
    # Q86
    {
        "num": 86,
        "type": "irrelevant",
        "prompt": "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
        "questionText": "86. (I) Of Mice and Men is a novel written by John Steinbeck. (II) It tells the story of two friends, George and Lennie, who travel together looking for work during the Great Depression. (III) George is smart but small, while Lennie is strong but has a mental disability. (IV) The Grapes of Wrath is another famous novel by the same author. (V) The novel explores their dreams, struggles, and the challenges they face as they try to make a better life for themselves.",
        "options": ["I", "II", "III", "IV", "V"],
        "correct": "D",
        "explanation": "(V) numaralı cümledeki 'their dreams, struggles...' (onların hayalleri, mücadeleleri...) ifadesi (II) ve (III) numaralı cümlelerdeki George ve Lennie'ye gönderme yapmaktadır. (IV) numaralı cümle araya girip Steinbeck'in bir diğer romanı Gazap Üzümleri'nden bahsederek George ve Lennie hakkındaki anlatım bağını koparmaktadır. Doğru cevap D'dir.",
        "emoji": "🐭"
    },
    # Q87
    {
        "num": 87,
        "type": "irrelevant",
        "prompt": "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
        "questionText": "87. (I) Turkish cinema is known for its unique storytelling and exploration of cultural and social themes. (II) It has a rich history with films in diverse genres and gifted actors. (III) Turkish films and actors have gained worldwide popularity and value. (IV) Both domestic film festivals, such as those in Antalya and Adana, and international ones, like Cannes and Berlin, have awarded them. (V) The festivals offer opportunities for networking and cooperation.",
        "options": ["I", "II", "III", "IV", "V"],
        "correct": "E",
        "explanation": "Parça Türk sinemasının kalitesini, oyuncularını, dünyadaki tanınırlığını ve yurt içi/dışı festivallerden aldığı ödülleri anlatmaktadır. (V) numaralı cümle ise film festivallerinin genel olarak iş birliği ve iletişim fırsatları sunmasından bahsederek konudan sapmaktadır. Doğru cevap E'dir.",
        "emoji": "🎬"
    },
    # Q88
    {
        "num": 88,
        "type": "irrelevant",
        "prompt": "81. - 88. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
        "questionText": "88. (I) Storytellers who bring stories to life play a vital role in audiobooks. (II) Audiobooks offer an easy way for us to enjoy literature while on the move. (III) Busy people prefer them over traditional reading due to their convenience. (IV) Additionally, they can be a great option for the visually impaired. (V) By listening to audiobooks, they can still experience the joy of reading without having to see the words on a page.",
        "options": ["I", "II", "III", "IV", "V"],
        "correct": "A",
        "explanation": "(II), (III), (IV) ve (V) numaralı cümleler sesli kitapların dinleyicilere sağladığı kolaylıkları (hareket halindeyken dinleme, yoğun insanların tercihi, görme engelliler için erişilebilirlik) ele almaktadır. (I) numaralı cümle ise seslendirmenlerin/anlatıcıların rolünden bahsederek bu odak noktasının dışında kalmaktadır. Doğru cevap A'dır.",
        "emoji": "🎧"
    },
    # Q89
    {
        "num": 89,
        "type": "irrelevant",
        "prompt": "89. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
        "questionText": "89. (I) Most psychologists still have not agreed on a definition of emotional intelligence. (II) Therefore, they define emotional intelligence in various ways, depending on which expert you ask. (III) The ‘discovery’ of the concept of emotional intelligence came about accidentally. (IV) Most definitions of emotional intelligence focus on your ability to be aware of, understand, and manage both your own as well as other people’s emotions in order to adapt to life’s demands and pressures. (V) Another definition is the ability to tune in to the world, to read situations, and to connect with others while taking charge of your own life.",
        "options": ["I", "II", "III", "IV", "V"],
        "correct": "C",
        "explanation": "Parçada duygusal zekanın farklı tanımları (üzerinde uzlaşılan tek bir tanım olmaması, çoğu tanımın duyguları anlama ve yönetmeye odaklanması, bir diğer tanımın dünyaya uyum sağlama yeteneği olması) ele alınmaktadır. (III) numaralı cümle kavramın tesadüfen keşfedildiğinden bahsederek tanımlarla ilgili tartışmanın dışına çıkmaktadır. Doğru cevap C'dir.",
        "emoji": "🧠"
    },
    # Q90
    {
        "num": 90,
        "type": "irrelevant",
        "prompt": "89. - 90. sorularda, cümleler sırasıyla okunduğunda parçanın anlam bütünlüğünü bozan cümleyi bulunuz.",
        "questionText": "90. (I) A new electronic tattoo listens to the sounds of the human body, including the heart and muscles. (II) The sensor-loaded skin patch could be used for medical monitoring, like to detect irregular heartbeats, for example. (III) Electronic tattoos are a controversial issue as some people believe that they may harm the body because of the chemicals they include. (IV) Placed on the throat, it could also act as a human-machine interface by picking up the vibrations of your voice, even in noisy conditions. (V) In one demonstration, people used it to play games by voice control at a crowded party.",
        "options": ["I", "II", "III", "IV", "V"],
        "correct": "C",
        "explanation": "Parça vücut seslerini dinleyen yeni bir elektronik dövmenin tıbbi ve teknolojik kullanım alanlarını (düzensiz kalp atışı tespiti, insan-makine arayüzü, sesle oyun kontrolü) anlatmaktadır. (III) numaralı cümle ise kimyasallardan dolayı vücuda zarar verebileceği tartışmasına girerek olumlu teknik işlev akışını bozmaktadır. Doğru cevap C'dir.",
        "emoji": "🔬"
    }
]

def escape_str(s):
    return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("$", "\\$").replace("\n", "\\n")

code_lines = [
    "package com.example.data.repository",
    "",
    "import com.example.data.model.Grade8TestQuestion",
    "",
    "/**",
    " * Extra test questions for Theme 6: Art & Literature (Batch 3: Tests 13, 14, 15).",
    " * Contains Questions 61-90:",
    " * - Test 13: Situations & Paragraph Completion (Questions 61 - 70)",
    " * - Test 14: Paragraph Completion & Translations (Questions 71 - 80)",
    " * - Test 15: Irrelevant Sentences (Questions 81 - 90)",
    " */",
    "object Theme6ExtraTestsPart3 {",
    ""
]

groups = [
    (13, 61, 70, "test13Questions", "Test 13 (Questions 61 - 70): Situations & Paragraph Completion"),
    (14, 71, 80, "test14Questions", "Test 14 (Questions 71 - 80): Paragraph Completion & Translations"),
    (15, 81, 90, "test15Questions", "Test 15 (Questions 81 - 90): Irrelevant Sentences")
]

for test_num, start_q, end_q, var_name, header in groups:
    code_lines.extend([
        "    // =========================================================================",
        f"    // {header}",
        "    // =========================================================================",
        f"    val {var_name} = listOf("
    ])

    for q in questions_data:
        num = q["num"]
        if not (start_q <= num <= end_q):
            continue

        q_id = f"th6_t{test_num}_q{num}"
        unit_title = "Theme 6: Arts & Literature"
        emoji = q["emoji"]

        prompt_escaped = escape_str(q["prompt"])
        prompt_line = f"            promptText = \"{prompt_escaped}\","

        if q["type"] == "situation":
            q_text = escape_str(f"{num}. {q['situation']}")
            q_line = f"            questionText = \"{q_text}\","
        elif q["type"] == "paragraph_completion":
            q_line = f"            questionText = \"{num}. (Boş bırakılan yere uygun gelen cümleyi bulunuz.)\","
        elif q["type"] in ("translation_en_tr", "translation_tr_en", "irrelevant"):
            q_text = escape_str(q["questionText"])
            q_line = f"            questionText = \"{q_text}\","

        opts = [escape_str(o) for o in q["options"]]
        exp = escape_str(q["explanation"])
        correct_opt = q["correct"]

        code_lines.extend([
            "        Grade8TestQuestion(",
            f"            id = \"{q_id}\",",
            f"            unitTitle = \"{unit_title}\",",
            prompt_line,
            q_line,
            f"            optionA = \"{opts[0]}\",",
            f"            optionB = \"{opts[1]}\",",
            f"            optionC = \"{opts[2]}\",",
            f"            optionD = \"{opts[3]}\",",
            f"            optionE = \"{opts[4]}\",",
            f"            correctOption = \"{correct_opt}\",",
            f"            explanation = \"{exp}\",",
            f"            illustrationEmoji = \"{emoji}\"",
            "        )" + ("," if num != end_q else "")
        ])

    code_lines.extend([
        "    )",
        ""
    ])

code_lines.append("}")
code_lines.append("")

final_code = "\n".join(code_lines)
with open("app/src/main/java/com/example/data/repository/Theme6ExtraTestsPart3.kt", "w") as out:
    out.write(final_code)

print("Generated Theme6ExtraTestsPart3.kt successfully, length:", len(final_code))
