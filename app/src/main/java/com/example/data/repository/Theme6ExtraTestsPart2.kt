package com.example.data.repository

import com.example.data.model.Grade8TestQuestion

/**
 * Extra test questions for Theme 6: Art & Literature (Batch 2: Tests 10, 11, 12).
 * Contains Questions 31-60:
 * - Test 10: Reading Comprehension (Questions 31 - 40)
 * - Test 11: Dialogue Completion & Restatement (Questions 41 - 50)
 * - Test 12: Restatement & Situations (Questions 51 - 60)
 */
object Theme6ExtraTestsPart2 {

    private const val PASSAGE_FILM_ADAPTATIONS = """Film adaptations are a common practice in the entertainment industry. A notable example is J.R.R. Tolkien’s The Lord of the Rings, which was adapted into a highly successful film series by Peter Jackson. Jackson’s adaptations received praise for capturing the epic story of the novels and staying faithful to the books, although he made some necessary changes for cinematic storytelling. However, adaptations can also face criticism for differing too much from the source material. For instance, many fans did not like the film Eragon, which is based on Christopher Paolini’s book of the same name, as it was a less faithful adaptation. Despite these diverse reactions, film adaptations provide a bridge between literary works and the visual medium. In any case, all adaptations offer an opportunity for new perspectives and various stories to reach audiences."""

    private const val PASSAGE_FANTASY_FICTION = """Fantasy fiction transports us to entirely imaginary worlds. These stories, which are filled with magic, the supernatural, and magical beings, allow us to explore the impossible. It is considered a genre of speculative fiction, a broad category for stories that are not realistic. It sets itself apart from the genres of science fiction and horror. Unlike sci-fi with its futuristic technology, fantasy depends on wizards, dragons, or even talking animals. Horror, on the other hand, focuses on the scary and horrible, while fantasy keeps things exciting and marvellous. Fantasy stories have been told through writing for a long time, but since the 1960s, they have also been shared through films, TV shows, comics, video games, songs, and artwork. With this explosion in popularity, fantasy fiction, which was first aimed at young readers, is now enjoyed by audiences of all ages around the world."""

    private const val PASSAGE_CHILDRENS_LITERATURE = """Children’s literature includes stories and books that are inspiring and are especially written for young readers. These stories let kids explore different personalities and realms that may introduce them to fantastical creatures and magical adventures. This brings out their artistic and imaginative sides. Authors deliberately develop stories that are suitable for the developmental stages of children to ensure that the content is both engaging and educational. The majority of children’s literature is classified into various genres, such as fantasy, adventure, and mystery so that every young reader can find options that suit their preferences. One of the distinct characteristics of children’s literature is its ability to teach valuable life lessons and morals implicitly. Through colourful illustrations and captivating storytelling, it dives into the hearts and minds of young readers. In this way, children love reading from an early age."""

    private const val PASSAGE_BOTANICAL_ILLUSTRATION = """Botanical illustration is the art of portraying the shape, colour, and unique characteristics of plant species. It requires a high level of artistic expertise in addition to a deep understanding of plant morphology—the plant structure and form. Artists often use various techniques, such as watercolour, oil, ink, or a combination of these, to create exact representations of botanical species. The images often include detailed labels, which provide valuable information about each plant’s features. Sometimes, they could even show the plant’s life cycle and habitat, as well as those of its neighbouring plants. With such comprehensive descriptions, these illustrations are not only beautiful, but they also serve scientific and educational purposes. Botanists, for instance, use them to classify and identify plants, and educators use them to teach about plant anatomy. In short, they are aesthetic artworks that help us understand plants better."""

    // =========================================================================
    // Test 10 (Questions 31 - 40): Reading Comprehension
    // =========================================================================
    val test10Questions = listOf(
        Grade8TestQuestion(
            id = "th6_t10_q31",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = PASSAGE_FILM_ADAPTATIONS,
            questionText = "31. What is the passage mainly about?",
            optionA = "Literary criticism on film scenarios",
            optionB = "Film adaptation success and criticism",
            optionC = "The challenges of cinematic adaptation",
            optionD = "The most popular film adaptations",
            optionE = "Discussions on the visions of film directors",
            correctOption = "B",
            explanation = "Parçada film uyarlamalarının sinema sektöründeki yeri, Peter Jackson'ın 'Yüzüklerin Efendisi' örneğindeki başarısı ve övgüleri ile 'Eragon' örneğindeki sadık kalınmaması nedeniyle aldığı eleştiriler (başarı ve eleştiri boyutları) ele alınmaktadır. Dolayısıyla ana konu 'Film adaptation success and criticism' (B) seçeneğidir.",
            illustrationEmoji = "🎬"
        ),
        Grade8TestQuestion(
            id = "th6_t10_q32",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = PASSAGE_FANTASY_FICTION,
            questionText = "32. According to the passage, fantasy fiction ----.",
            optionA = "is a realistic representation of our world",
            optionB = "is a subgenre of horror fiction",
            optionC = "is set in an imaginary universe",
            optionD = "has declined in popularity since the 1960s",
            optionE = "is exclusively aimed at young readers",
            correctOption = "C",
            explanation = "Parçanın başında 'Fantasy fiction transports us to entirely imaginary worlds' ifadesi açıkça yer almaktadır; yani kurgu hayali dünyalarda/evrende geçer ('is set in an imaginary universe'). Doğru cevap C'dir.",
            illustrationEmoji = "🧙‍♂️"
        ),
        Grade8TestQuestion(
            id = "th6_t10_q33",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = PASSAGE_FANTASY_FICTION,
            questionText = "33. One can understand from the passage that ----.",
            optionA = "science and technology are the main elements of fantasy fiction",
            optionB = "fantasy fiction is limited to written stories and has not spread to other media",
            optionC = "fantasy fiction is identical to horror, which depends on fear and curiosity",
            optionD = "science fiction and horror fiction are more popular than fantasy fiction",
            optionE = "fantasy fiction appeals to a wide audience beyond just young readers",
            correctOption = "E",
            explanation = "Parçanın son cümlesinde 'fantasy fiction, which was first aimed at young readers, is now enjoyed by audiences of all ages around the world' denilerek sadece genç okurların değil, her yaştan geniş bir kitlenin beğenisini kazandığı ('appeals to a wide audience beyond just young readers') vurgulanmaktadır. Doğru cevap E'dir.",
            illustrationEmoji = "🧙‍♂️"
        ),
        Grade8TestQuestion(
            id = "th6_t10_q34",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = PASSAGE_FANTASY_FICTION,
            questionText = "34. Which of the following could be the best title for the passage?",
            optionA = "An Analysis of Fantasy Fiction’s Popularity",
            optionB = "Why You Should Begin Reading Fantasy Fiction",
            optionC = "The Magic of Fantasy Fiction for Young Readers",
            optionD = "Fantasy Fiction: A Journey Beyond Reality",
            optionE = "A Brief Overview of Fantasy Fiction’s History",
            correctOption = "D",
            explanation = "Metin fantastik kurgunun gerçeklik dışı dünyalara bizi taşımasını, doğaüstü ve imkansızı keşfettirmesini ve bilimkurgu/korkudan farkını anlatmaktadır. En uygun başlık 'Fantasy Fiction: A Journey Beyond Reality' (Fantastik Kurgu: Gerçeğin Ötesine Bir Yolculuk) yani D seçeneğidir.",
            illustrationEmoji = "🧙‍♂️"
        ),
        Grade8TestQuestion(
            id = "th6_t10_q35",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = PASSAGE_CHILDRENS_LITERATURE,
            questionText = "35. The underlined word ‘realms’ is closest in meaning to ----.",
            optionA = "climates",
            optionB = "tastes",
            optionC = "worlds",
            optionD = "priorities",
            optionE = "layers",
            correctOption = "C",
            explanation = "'Realm' kelimesi metin bağlamında ('explore different personalities and realms that may introduce them to fantastical creatures...') 'diyar, dünya, alem' anlamına gelmekte olup 'worlds' kelimesine en yakındır. Doğru cevap C'dir.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th6_t10_q36",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = PASSAGE_CHILDRENS_LITERATURE,
            questionText = "36. According to the passage, children’s literature ----.",
            optionA = "can present ethics and important life lessons",
            optionB = "must improve children’s artistic and imaginative sides",
            optionC = "aims to supply only educational content for young learners",
            optionD = "is written for kids to help them find their personalities",
            optionE = "provides contents for young readers randomly",
            correctOption = "A",
            explanation = "Parçada 'One of the distinct characteristics of children’s literature is its ability to teach valuable life lessons and morals implicitly' cümlesi geçmektedir. 'Ethics and important life lessons' ifadesi 'valuable life lessons and morals' ile birebir örtüşür. Doğru cevap A'dır.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th6_t10_q37",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = PASSAGE_CHILDRENS_LITERATURE,
            questionText = "37. Which of the following can be understood from the passage regarding the effectiveness of children’s literature?",
            optionA = "It is primarily focused on teaching clear life lessons and morals.",
            optionB = "It mainly consists of non-fictional stories and factual information.",
            optionC = "It has a positive influence on improving children’s imaginative sides.",
            optionD = "It aims at capturing children’s hearts only with vivid pictures.",
            optionE = "It has only a few genres and offers limited options for youngsters.",
            correctOption = "C",
            explanation = "Metinde çocuk edebiyatının çocukların hayal gücünü geliştirmesi hakkında 'This brings out their artistic and imaginative sides' denmektedir. Dolayısıyla çocuk edebiyatının çocukların hayal gücünü olumlu etkilediği ('It has a positive influence on improving children’s imaginative sides') anlaşılır. Doğru cevap C'dir.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th6_t10_q38",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = PASSAGE_BOTANICAL_ILLUSTRATION,
            questionText = "38. It can be inferred from the passage that botanical illustrators ----.",
            optionA = "are actually botanists who also know much about art",
            optionB = "usually mix different colouring techniques in their drawings",
            optionC = "need to have scientific knowledge along with great artistic skills",
            optionD = "get help from educators to write the explanations on the labels",
            optionE = "have to be imaginative while they are drawing the plant species",
            correctOption = "C",
            explanation = "Parçada 'It requires a high level of artistic expertise in addition to a deep understanding of plant morphology—the plant structure and form' denmektedir. Yani botanik çizerlerin derin bir bitki morfolojisi (bilimsel) bilgisi ile yüksek sanatsal beceriye birlikte sahip olmaları gerekir ('need to have scientific knowledge along with great artistic skills'). Doğru cevap C'dir.",
            illustrationEmoji = "🌿"
        ),
        Grade8TestQuestion(
            id = "th6_t10_q39",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = PASSAGE_BOTANICAL_ILLUSTRATION,
            questionText = "39. Why are the illustrations that were discussed in the passage used by various experts?",
            optionA = "They demonstrate the plant’s anatomy in an artistic way.",
            optionB = "They inspire young biologists to become botanical illustrators.",
            optionC = "They help scientists categorise plants into their structures.",
            optionD = "They include detailed information about diverse botanical species.",
            optionE = "They are the most comprehensive sources to teach botanics.",
            correctOption = "D",
            explanation = "Metinde etiketlerde bitkilerin özellikleri, yaşam döngüsü, habitatı gibi değerli ve detaylı bilgilerin yer alması ve bu kapsamlı tasvirler sayesinde botanikçiler ve eğitimciler tarafından kullanıldığı belirtilmektedir ('The images often include detailed labels, which provide valuable information... With such comprehensive descriptions...'). Doğru seçenek D'dir: 'They include detailed information about diverse botanical species.'",
            illustrationEmoji = "🌿"
        ),
        Grade8TestQuestion(
            id = "th6_t10_q40",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = PASSAGE_BOTANICAL_ILLUSTRATION,
            questionText = "40. The underlined word ‘those’ in the passage refers to ----.",
            optionA = "the images of plants",
            optionB = "life cycle and habitat",
            optionC = "colouring techniques",
            optionD = "detailed labels",
            optionE = "botanical illustrations",
            correctOption = "B",
            explanation = "'...show the plant’s life cycle and habitat, as well as those of its neighbouring plants' ifadesinde 'those', çoğul/birleşik yapı olan 'life cycle and habitat' (komşu bitkilerin yaşam döngüsü ve habitatı) ifadesine gönderme yapmaktadır. Doğru cevap B'dir.",
            illustrationEmoji = "🌿"
        )
    )

    // =========================================================================
    // Test 11 (Questions 41 - 50): Dialogue Completion & Restatement
    // =========================================================================
    val test11Questions = listOf(
        Grade8TestQuestion(
            id = "th6_t11_q41",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.\n\nJoanna:\\n– Have you visited the art gallery downtown recently?\\nEdina:\\n– Yes, last weekend. I was impressed by the range of pieces on display. There were paintings, sculptures, and handcrafts.\\nJoanna:\\n– ----\\nEdina:\\n– Actually, yes. I had the opportunity to meet one of the sculptors and discuss her creative process.",
            questionText = "41. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "Did you get a chance to speak with any of the artists?",
            optionB = "Were there any famous artworks in the exhibition?",
            optionC = "Did you purchase any artwork from the gallery?",
            optionD = "Was the gallery very crowded when you visited?",
            optionE = "Did you find the exhibition visually appealing?",
            correctOption = "A",
            explanation = "Edina'nın 'Actually, yes. I had the opportunity to meet one of the sculptors and discuss her creative process' (Aslında evet, heykeltıraşlardan biriyle tanışıp yaratıcı sürecini konuşma fırsatı buldum) cevabına karşılık gelecek soru 'Sanatçılardan biriyle konuşma şansı yakaladın mı?' (Did you get a chance to speak with any of the artists?) olmalıdır. Doğru cevap A'dır.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "th6_t11_q42",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.\n\nLena:\\n– Hey dad! I grabbed a graphic novel from the library yesterday. It’s awesome! You should give it a try.\\nDad:\\n– ----\\nLena:\\n– Yeah, but that’s why it’s perfect for you. It has pictures and speech bubbles. I mean, it’s more like watching a film than reading.\\nDad:\\n– Well, then. I’ll have to give it a go sometime. Thanks for the heads up!",
            questionText = "42. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "Right! Isn’t it a great way to get into reading, especially for those who like history?",
            optionB = "I’m sorry, dear. You know, I have a hard time concentrating on reading nowadays.",
            optionC = "I see, but I don’t think I will enjoy reading books with illustrations by that artist.",
            optionD = "What’s the difference between regular books and graphic novels, by the way?",
            optionE = "Thanks, dear. I need to focus on scientific reading for my thesis right now.",
            correctOption = "B",
            explanation = "Lena'nın 'Yeah, but that’s why it’s perfect for you. It has pictures and speech bubbles... it’s more like watching a film than reading' (Evet ama tam da bu yüzden senin için mükemmel; resimler ve konuşma balonları var...) sözü, babasının okumaya odaklanmakta zorlandığını ('I have a hard time concentrating on reading nowadays') söylemesine doğrudan ve mantıklı bir cevaptır. Doğru cevap B'dir.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "th6_t11_q43",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.\n\nMary:\\n– Did you know Charlotte Brontë, the author of Jane Eyre, published it under a pen name at first?\\nBrenda:\\n– Oh, really? Why’d she do that?\\nMary:\\n– ----\\nBrenda:\\n– That’s so unfair. It must have been difficult for them to gain recognition and respect for their work during that time.",
            questionText = "43. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "Because she was working with another writer who thought it would sell better under a male name.",
            optionB = "Back then, people didn’t take female authors seriously due to prevalent gender prejudices.",
            optionC = "Because she was influenced by other authors who used pen names for their works.",
            optionD = "I’ve read online that her publisher suggested a change for marketing purposes.",
            optionE = "It is commonly believed that she desired a name with a more poetic sound.",
            correctOption = "B",
            explanation = "Brenda'nın 'That’s so unfair. It must have been difficult for them to gain recognition and respect for their work during that time' (Bu çok haksızca. O dönemde kadınların çalışmaları için saygı ve tanınırlık kazanması çok zor olmalıydı) tepkisi, Mary'nin o dönemde yaygın cinsiyet önyargıları nedeniyle kadın yazarların ciddiye alınmadığını söylemiş olmasını gerektirir ('Back then, people didn’t take female authors seriously due to prevalent gender prejudices'). Doğru cevap B'dir.",
            illustrationEmoji = "✍️"
        ),
        Grade8TestQuestion(
            id = "th6_t11_q44",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.\n\nKaren:\\n– What makes you spend your time and money to see a particular film?\\nJoe:\\n– ----\\nKaren:\\n– Interesting! Can you explain a bit more?\\nJoe:\\n– Their vision and style significantly impact the overall quality of the film. It’s like they’re the captain of the ship who guides the entire production.",
            questionText = "44. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "I think the actors’ performances are the most crucial aspect of a film.",
            optionB = "I believe the storyline must be engaging enough to be worth viewing.",
            optionC = "As long as it’s a romantic comedy, I’m willing to give it a chance.",
            optionD = "First, I read the comments on the Internet, and then decide on a film.",
            optionE = "Well, contrary to most people, I prioritise directors over the cast.",
            correctOption = "E",
            explanation = "Joe bir sonraki cümlesinde 'Their vision and style significantly impact the overall quality of the film. It’s like they’re the captain of the ship...' diyerek yönetmenlerin rolünden ('their vision') bahsetmektedir. Dolayısıyla ilk cümlesinde oyuncular yerine yönetmenlere öncelik verdiğini söylemiş olması gerekir ('Well, contrary to most people, I prioritise directors over the cast'). Doğru cevap E'dir.",
            illustrationEmoji = "🎬"
        ),
        Grade8TestQuestion(
            id = "th6_t11_q45",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.\n\nNancy:\\n– I’ve been really into science fiction lately; world-building and futuristic concepts are just amazing.\\nŞule:\\n– Well, I’m more interested in historical fiction. It’s like diving into different time periods through stories.\\nNancy:\\n– ----\\nŞule:\\n– Absolutely. You should check out Şu Çılgın Türkler—it’s a beautifully written novel that is about the Turkish War of Independence.",
            questionText = "45. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "Really? You don’t seem like a history lover at all.",
            optionB = "That sounds exciting. Do you have any recommendations?",
            optionC = "Great! Are there any other genres that you’re interested in?",
            optionD = "Then, would you like to hear a suggestion for a historical book?",
            optionE = "Please tell me the name of a historical film, as I’m interested in it too.",
            correctOption = "B",
            explanation = "Şule'nin 'Absolutely. You should check out Şu Çılgın Türkler—it’s a beautifully written novel...' şeklinde bir kitap önerisi vermesi, Nancy'nin 'Kulağa heyecan verici geliyor. Hiç tavsiyen var mı?' ('That sounds exciting. Do you have any recommendations?') diye sormuş olduğunu gösterir. Doğru cevap B'dir.",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "th6_t11_q46",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.\n\nSarah:\\n– I heard you joined a book club. That sounds like a great experience.\\nAshley:\\n– Yeah, it’s been fantastic to hear different perspectives on the characters and themes.\\nSarah:\\n– ----\\nAshley:\\n– Definitely! It is also great to explore authors and genres that you might not have considered before.",
            questionText = "46. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "That sounds like fun! What book are you currently reading with the club?",
            optionB = "I’ve been thinking about joining a club myself. What do you recommend?",
            optionC = "It must be wonderful to connect with others who share your love of reading.",
            optionD = "Any tips or suggestions for someone who thinks about joining a book club?",
            optionE = "Do you actually read everything, from classics to contemporary fiction?",
            correctOption = "C",
            explanation = "Ashley'nin 'Definitely! It is also great to explore authors and genres...' (Kesinlikle! Ayrıca daha önce hiç düşünmediğin yazar ve türleri keşfetmek de harika) yanıtı, kitap sevgisini paylaşan insanlarla bağ kurmanın harikalığından bahseden 'It must be wonderful to connect with others who share your love of reading' ifadesini onaylar niteliktedir. Doğru cevap C'dir.",
            illustrationEmoji = "👥"
        ),
        Grade8TestQuestion(
            id = "th6_t11_q47",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.\n\nTheo:\\n– How are literary award winners chosen?\\nRosie:\\n– It changes by award, but generally, a panel of judges reads through the submissions and selects winners based on criteria.\\nTheo:\\n– ----\\nRosie:\\n– There can be numerous elements, but literary quality and originality are definitely among them.",
            questionText = "47. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "What impact do literary awards have on book sales?",
            optionB = "How do authors submit their works for evaluation?",
            optionC = "Why do the judges sometimes change their criteria?",
            optionD = "What factors do they consider in their evaluations?",
            optionE = "What kind of literary works do they mainly reward?",
            correctOption = "D",
            explanation = "Rosie bir sonraki cümlesinde 'There can be numerous elements, but literary quality and originality are definitely among them' (Pek çok unsur olabilir ama edebi kalite ve özgünlük kesinlikle bunların arasındadır) dediğine göre, Theo değerlendirmelerinde hangi unsurları/faktörleri dikkate aldıklarını sormuştur ('What factors do they consider in their evaluations?'). Doğru cevap D'dir.",
            illustrationEmoji = "🏆"
        ),
        Grade8TestQuestion(
            id = "th6_t11_q48",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "41. - 48. sorularda, karşılıklı konuşmanın boş bırakılan kısmını tamamlayabilecek ifadeyi bulunuz.\n\nHector:\\n– ----\\nHelen:\\n– Sure! They are creative works that use digital technology as part of the process or presentation.\\nHector:\\n– So, like computer graphics?\\nHelen:\\n– Exactly, but they’re more than just graphics. They include everything from digital painting to virtual reality experiences.",
            questionText = "48. (Boş bırakılan ifadeyi bulunuz.)",
            optionA = "Do you want to attend a workshop on creating digital art?",
            optionB = "Traditional painting techniques are better than digital ones, aren’t they?",
            optionC = "Will digital art become the main form of artistic expression?",
            optionD = "Have you ever used a digital tablet? It’s different from drawing on paper.",
            optionE = "I keep hearing about digital arts. Can you explain them to me?",
            correctOption = "E",
            explanation = "Helen'ın 'Sure! They are creative works that use digital technology as part of the process or presentation' (Elbette! Sürecin veya sunumun bir parçası olarak dijital teknolojiyi kullanan yaratıcı eserlerdir) şeklindeki tanım açıklaması, Hector'un 'Dijital sanatları sürekli duyuyorum. Bana açıklar mısın?' ('I keep hearing about digital arts. Can you explain them to me?') ricasına karşılıktır. Doğru cevap E'dir.",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "th6_t11_q49",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "49. - 50. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "49. ‘Digital art pieces are accessible from anywhere, with no need to visit galleries physically.’",
            optionA = "Physical visits to galleries are not required to have access to any digital works of art.",
            optionB = "Without requiring in-person gallery visits, digital works of art are available from any location.",
            optionC = "In order to gain direct access to digital artworks, it is essential to visit galleries physically.",
            optionD = "Certain digital art pieces are available to access remotely without the need to visit galleries.",
            optionE = "With no requirement for in-person visits to galleries, digital art offers accessibility from any place.",
            correctOption = "B",
            explanation = "Orijinal cümle: 'Dijital sanat eserlerine, galerileri fiziksel olarak ziyaret etmeye gerek kalmadan her yerden erişilebilir.' B seçeneği ('Without requiring in-person gallery visits, digital works of art are available from any location') bu anlamı birebir, eksiksiz ve en doğal şekilde karşılamaktadır.",
            illustrationEmoji = "🖼️"
        ),
        Grade8TestQuestion(
            id = "th6_t11_q50",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "49. - 50. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "50. ‘E-books have become increasingly popular as a result of the widespread use of digital devices.’",
            optionA = "Since most people prefer e-books, digital devices are becoming more prevalent.",
            optionB = "The prevalence of digital devices is the reason for the growing popularity of e-books.",
            optionC = "The emergence of digital devices has caused a change in many people’s reading habits.",
            optionD = "Owing to the growing popularity of digital devices, the number of e-books has increased.",
            optionE = "The popularity of digital devices has increased with the widespread use of e-books.",
            correctOption = "B",
            explanation = "Orijinal cümle: 'Dijital cihazların yaygın kullanımı sonucunda e-kitaplar giderek daha popüler hale gelmiştir.' B seçeneği ('The prevalence of digital devices is the reason for the growing popularity of e-books' - Dijital cihazların yaygınlığı, e-kitapların artan popülaritesinin nedenidir) neden-sonuç ilişkisini ve anlamı tam olarak vermektedir.",
            illustrationEmoji = "📱"
        )
    )

    // =========================================================================
    // Test 12 (Questions 51 - 60): Restatement & Situations
    // =========================================================================
    val test12Questions = listOf(
        Grade8TestQuestion(
            id = "th6_t12_q51",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "51. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "51. ‘Shakespeare introduced over 1,700 new words to the English language through his plays and sonnets.’",
            optionA = "More than 1,700 new words entered the English language by means of Shakespeare’s plays and sonnets.",
            optionB = "It is claimed that Shakespeare added 1,700 words to English, and many of them are in common use today.",
            optionC = "Not only did Shakespeare write sonnets and plays, but he also invented more than 1,700 new words.",
            optionD = "Shakespeare enriched the English language with his plays and sonnets, which included 1,700 original words.",
            optionE = "More than 1,700 words in the English language were used for the first time in Shakespeare’s works.",
            correctOption = "A",
            explanation = "Orijinal cümle: 'Shakespeare, oyunları ve soneleri aracılığıyla İngilizceye 1.700'den fazla yeni kelime kazandırdı.' A seçeneği ('More than 1,700 new words entered the English language by means of Shakespeare’s plays and sonnets' - Shakespeare'in oyunları ve soneleri vasıtasıyla 1.700'den fazla yeni kelime İngilizceye girdi) 'over 1,700' = 'more than 1,700' ve 'through' = 'by means of' ifadeleriyle cümleyi tam olarak yeniden ifade eder.",
            illustrationEmoji = "🎭"
        ),
        Grade8TestQuestion(
            id = "th6_t12_q52",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "51. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "52. ‘Baroque artists created a sense of depth in their compositions by means of contrasts between light and dark.’",
            optionA = "Baroque artists employed light and contrast in their paintings in order to highlight darkness.",
            optionB = "With regard to depth in Baroque compositions, artists made use of light and shadow techniques.",
            optionC = "As a result of contrasting effects, Baroque artists managed to create a sense of depth in their work.",
            optionD = "With the help of light and dark colours, Baroque artists tried to add depth to their creations.",
            optionE = "Baroque artists used the contrast of darkness and light to bring out a sense of depth in their creations.",
            correctOption = "E",
            explanation = "Orijinal cümle: 'Barok sanatçıları, aydınlık ve karanlık arasındaki zıtlıklar vasıtasıyla kompozisyonlarında bir derinlik hissi yarattılar.' E seçeneği ('Baroque artists used the contrast of darkness and light to bring out a sense of depth in their creations') eylemi ve amacı eksiksiz ve en yakın biçimde ifade eder.",
            illustrationEmoji = "🎨"
        ),
        Grade8TestQuestion(
            id = "th6_t12_q53",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "51. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "53. ‘In contrast to the Oscars, the Pulitzer Prizes do not announce the finalists until the day of the awards ceremony.’",
            optionA = "The Oscars’ finalists are known before the presentation of the awards, unlike the Pulitzer Prizes.",
            optionB = "Unlike the Oscars, the awards are not given to finalists before the Pulitzer Prize ceremony day.",
            optionC = "The Pulitzer Prizes announce the finalists earlier than the day of the ceremony, compared to the Oscars.",
            optionD = "As opposed to the Oscars, the Pulitzer Prizes do not keep the finalists a secret until the presentation day.",
            optionE = "The Pulitzer Prizes do not differ from the Oscars in that they make the candidates known at the ceremony.",
            correctOption = "A",
            explanation = "Orijinal cümle: 'Oscar'ın aksine, Pulitzer Ödülleri finalistleri ödül töreni gününe kadar duyurmaz.' Bu durum, Oscar finalistlerinin törenden önce bilindiğini, Pulitzer'in ise tören gününe kadar açıklanmadığını ifade eder. A seçeneği ('The Oscars’ finalists are known before the presentation of the awards, unlike the Pulitzer Prizes') bunu kusursuz açıklar.",
            illustrationEmoji = "🏆"
        ),
        Grade8TestQuestion(
            id = "th6_t12_q54",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "51. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "54. ‘With messages of love and tolerance, Rumi’s poetry goes beyond cultural and religious boundaries.’",
            optionA = "Rumi crossed religious and cultural boundaries only by writing poems about love and tolerance.",
            optionB = "With the aim of promoting tolerance in addition to love in his poems, Rumi went beyond culture and theology.",
            optionC = "Rumi was expecting to cross cultural and religious boundaries when he wrote poems about love and tolerance.",
            optionD = "As regards Rumi’s poetry about love and tolerance, he tried to go beyond cultural and theological boundaries.",
            optionE = "By conveying messages of love and tolerance, Rumi’s poems go beyond cultural and religious boundaries.",
            correctOption = "E",
            explanation = "Orijinal cümle: 'Sevgi ve hoşgörü mesajlarıyla, Mevlana'nın şiirleri kültürel ve dini sınırların ötesine geçer.' E seçeneği ('By conveying messages of love and tolerance, Rumi’s poems go beyond cultural and religious boundaries' - Sevgi ve hoşgörü mesajları ileterek Mevlana'nın şiirleri kültürel ve dini sınırları aşar) anlamı tam olarak karşılar.",
            illustrationEmoji = "📜"
        ),
        Grade8TestQuestion(
            id = "th6_t12_q55",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "51. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "55. ‘Thanks to the creative writing workshops, people can improve their skills and eventually find their unique style.’",
            optionA = "Creative writing workshops offer participants the opportunity to finally discover their own writing style.",
            optionB = "Attending a creative writing class is the best way to develop a unique writing style and improve your skills.",
            optionC = "Participants can either discover their own way of writing or develop skills through creative writing classes.",
            optionD = "The creative writing classes enable individuals to develop their abilities and finally discover their own style.",
            optionE = "Improving skills and being original can only be possible by participating in a creative writing workshop.",
            correctOption = "D",
            explanation = "Orijinal cümle: 'Yaratıcı yazarlık atölyeleri sayesinde insanlar becerilerini geliştirebilir ve sonunda kendilerine özgü tarzlarını bulabilirler.' D seçeneğindeki 'The creative writing classes enable individuals to develop their abilities and finally discover their own style' cümlesi 'thanks to' yerine 'enable', 'skills' yerine 'abilities', 'eventually' yerine 'finally', 'unique style' yerine 'their own style' kullanarak anlamı eksiksiz yeniden verir.",
            illustrationEmoji = "✍️"
        ),
        Grade8TestQuestion(
            id = "th6_t12_q56",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "51. - 56. sorularda, verilen cümleye anlamca en yakın cümleyi bulunuz.",
            questionText = "56. ‘The Louvre Museum in Paris is home to many world-famous works of art, including the Mona Lisa.’",
            optionA = "The Mona Lisa is one of the most famous paintings that can be found in the Louvre Museum.",
            optionB = "Numerous renowned artworks, such as the Mona Lisa, are housed in the Louvre Museum in Paris.",
            optionC = "The Mona Lisa, which is on display in the Louvre Museum in Paris, is a well-known masterpiece.",
            optionD = "The Louvre Museum in Paris is famous for its paintings, and the Mona Lisa is one of them.",
            optionE = "Paris is famous for the Louvre Museum, and the Mona Lisa is one of its most world-famous pieces.",
            correctOption = "B",
            explanation = "Orijinal cümle: 'Paris'teki Louvre Müzesi, Mona Lisa da dahil olmak üzere dünyaca ünlü birçok sanat eserine ev sahipliği yapmaktadır.' B seçeneği ('Numerous renowned artworks, such as the Mona Lisa, are housed in the Louvre Museum in Paris') 'many world-famous works of art' = 'numerous renowned artworks', 'including' = 'such as', 'is home to' = 'are housed in' eşleştirmeleriyle tam karşılıktır.",
            illustrationEmoji = "🏛️"
        ),
        Grade8TestQuestion(
            id = "th6_t12_q57",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "57. At an art exhibition, you are reading the description of a painting with full attention. Suddenly, a couple enters the gallery and begins speaking loudly. You become disturbed, as they are ruining the peaceful atmosphere with their noisy chat. You want to warn them politely, so you say: ----",
            optionA = "Hey, keep it down, guys! It’s kind of hard to focus with all the noise here.",
            optionB = "Can you believe how loud they are? I’ll go find someone to complain about.",
            optionC = "Excuse me, would you mind lowering your voices a bit? It’s difficult to concentrate.",
            optionD = "Pardon me, some of the exhibit labels are too difficult to read due to the font size.",
            optionE = "Listen, I’m trying to enjoy the art here, and your loud talking is really getting on my nerves.",
            correctOption = "C",
            explanation = "Soruda çifti kibarca uyarmak ('warn them politely') istendiği belirtilmektedir. C seçeneği 'Excuse me, would you mind lowering your voices a bit? It’s difficult to concentrate' (Afedersiniz, sesinizi biraz kısabilir misiniz? Konsantre olmak zorlaşıyor) son derece kibar ve duruma uygundur.",
            illustrationEmoji = "🤫"
        ),
        Grade8TestQuestion(
            id = "th6_t12_q58",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "58. For some time now, you have been an active member of a book club where everybody reads a selected book and shares their thoughts on the characters and themes of it. As you were very busy at work, you could not finish that month’s book. With shame, you need to express your deepest apologies. So you say: ----",
            optionA = "I completely forgot about the book club meeting until this morning, so I’m really sorry.",
            optionB = "I apologise to everyone for being late to the club; it’s just because of the traffic.",
            optionC = "I regret to say that I started reading the book, but it just didn’t hold my interest, so I decided to stop.",
            optionD = "I’m so sorry for not reading the book due to the family emergency situation last week.",
            optionE = "My work has been extremely demanding lately; please accept my sorries for skipping the book.",
            correctOption = "E",
            explanation = "İş yerinde çok yoğun olduğunuz için o ayın kitabını bitiremediniz ve içtenlikle özür dilemek istiyorsunuz ('very busy at work... express your deepest apologies'). E seçeneği 'My work has been extremely demanding lately; please accept my sorries for skipping the book' (Son zamanlarda işim aşırı yoğundu; lütfen kitabı atladığım için özrümü kabul edin) durumu tam olarak karşılar.",
            illustrationEmoji = "🙏"
        ),
        Grade8TestQuestion(
            id = "th6_t12_q59",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "59. You are directing a play at the theatre club. During the final rehearsal, the lead actor loses his voice unexpectedly and cannot perform. The show is scheduled for the next evening, and the audience is supposed to be large and excited. To make the play go on, you find a quick solution and say to the cast: ----",
            optionA = "We’ll inform the audience about the cancellation of the play.",
            optionB = "Since the lead actor has been fired, the play will not be performed.",
            optionC = "Our substitute actor will play the part, and you’ll help him as much as you can.",
            optionD = "Our play will be postponed to a later date until he gets better.",
            optionE = "As you know, our lead actor is sick and won’t be able to participate in the play.",
            correctOption = "C",
            explanation = "Oyunun devam etmesini sağlamak için hızlı bir çözüm bulmak istiyorsunuz ('To make the play go on, you find a quick solution'). C seçeneğindeki 'Yedek oyuncumuz bu rolü oynayacak ve siz de ona elinizden geldiğince yardım edeceksiniz' ('Our substitute actor will play the part, and you’ll help him as much as you can') oyunu iptal etmeden ya da ertelemeden devam ettiren tek çözümdür.",
            illustrationEmoji = "🎭"
        ),
        Grade8TestQuestion(
            id = "th6_t12_q60",
            unitTitle = "Theme 6: Arts & Literature",
            promptText = "57. - 60. sorularda, verilen durumda söylenmiş olabilecek sözü bulunuz.",
            questionText = "60. You are an art student at a university. One day, your professor assigns you to do an original painting in the impressionist style. A day before the submission date, you realise one of your classmates has copied your work. You want him to redo his painting, so you say in a serious manner: ----",
            optionA = "I’m sorry; I’ll make sure to come up with something original by the deadline.",
            optionB = "You’ve replicated my painting! You’d better do another one before I tell the professor.",
            optionC = "Don’t stress about it too much. Just try to add your own creativity to the painting.",
            optionD = "Ah, there seems to have been a mix-up. Could you please change your painting?",
            optionE = "I noticed our paintings look quite similar, but it’s not a problem. I understand.",
            correctOption = "B",
            explanation = "Sınıf arkadaşınızın çalışmanızı kopyaladığını fark ettiniz ve resmini yeniden yapmasını ciddi bir tavırla istemektesiniz ('want him to redo his painting, so you say in a serious manner'). B seçeneği 'You’ve replicated my painting! You’d better do another one before I tell the professor' (Resmimi kopyalamışsın! Ben profesöre söylemeden önce başka bir tane yapsan iyi olur) bu kararlı ve ciddi uyarıyı tam olarak verir.",
            illustrationEmoji = "⚠️"
        )
    )

}
