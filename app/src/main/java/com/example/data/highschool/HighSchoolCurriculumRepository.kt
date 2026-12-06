package com.example.data.highschool

import com.example.data.model.EnglishUnit
import com.example.data.model.VocabWord
import com.example.data.repository.Grade12AndYdsCurriculum
import com.example.data.repository.Grade12TestsRepository
import com.example.data.repository.YksPastExamsRepository

/**
 * HighSchoolCurriculumRepository defines the complete 9th, 10th, 11th, and 12th grade
 * curriculum architecture, modular schemas, and unit integrations.
 *
 * All existing 11th and 12th grade test question banks and academic vocabulary are 100% preserved.
 * Each theme provides an extensible words: [] list where new words can be added as single-line items.
 */
object HighSchoolCurriculumRepository {

    // =========================================================================
    // 9. SINIF (Maarif Modeli - B1.1 Seviyesi - 8 Tema)
    // =========================================================================
    val grade9Theme1Words: List<VocabWord> = listOf(
        VocabWord("ancient", "çok eski / antik", "adjective", "The ancient ruins attract thousands of tourists every summer.", "🏛️"),
        VocabWord("art museum", "sanat müzesi", "noun", "We visited an art museum to see world-famous paintings.", "🎨"),
        VocabWord("Azerbaijani", "Azerbaycanlı / Azerbaycan Türkçesi", "adjective", "She has an Azerbaijani friend who taught her local poetry.", "🇦🇿"),
        VocabWord("baths", "hamam / halka açık kaplıca", "noun", "Roman public baths were centers for socializing and swimming.", "🛁"),
        VocabWord("be famous for", "bir şey ile ünlü olmak", "verb", "The city is famous for its historical castles and hot springs.", "⭐"),
        VocabWord("boat ride", "tekne turu / tekne gezintisi", "noun", "We enjoyed a sunset boat ride along the scenic river.", "⛵"),
        VocabWord("Bulgarian", "Bulgar / Bulgarca", "adjective", "Sofia is the capital city where Bulgarian culture flourishes.", "🇧🇬"),
        VocabWord("castle", "kale / şato", "noun", "The majestic medieval castle overlooked the entire valley.", "🏰"),
        VocabWord("Chilean", "Şilili", "adjective", "The Chilean exchange student shared traditions from South America.", "🇨🇱"),
        VocabWord("fascinating", "büyüleyici / hayranlık uyandırıcı", "adjective", "The museum presented a fascinating history of world civilizations.", "✨"),
        VocabWord("fjords", "fiyortlar (yüksek kayalıklar arasındaki dar deniz koyları)", "noun", "Norway is celebrated worldwide for its breathtaking fjords.", "🏞️"),
        VocabWord("fluently", "akıcı bir şekilde", "adverb", "He practices daily and can now speak English fluently.", "🗣️"),
        VocabWord("head to", "(bir yere doğru) yönelmek / gitmek", "verb", "After finishing their exams, students head to the central library.", "🧭"),
        VocabWord("historical / ancient ruin", "tarihi kalıntı / antik harabe", "noun", "Archaeologists discovered an ancient ruin near the coastal hills.", "🏺"),
        VocabWord("historical site", "tarihi alan / sit alanı", "noun", "The government protected the ancient site as a national monument.", "🏛️"),
        VocabWord("Hungarian", "Macar / Macarca", "adjective", "The Hungarian dance troupe gave a stunning musical performance.", "🇭🇺"),
        VocabWord("join", "katılmak", "verb", "Freshmen are encouraged to join school clubs and sports teams.", "🤝"),
        VocabWord("journey", "yolculuk / seyahat", "noun", "Their train journey through the Alps was truly memorable.", "🚆"),
        VocabWord("Kazakh", "Kazak / Kazakça", "adjective", "The Kazakh cultural club showcased traditional equestrian music.", "🇰🇿"),
        VocabWord("Korean", "Korece", "noun", "She enjoys learning Korean to watch historical dramas without subtitles.", "🇰🇷"),
        VocabWord("Kyrgyz", "Kırgız / Kırgızca", "adjective", "The Kyrgyz delegates presented hand-woven felt rugs.", "🇰🇬"),
        VocabWord("location", "konum / yer", "noun", "The school has a prime location close to public transport.", "📍"),
        VocabWord("monument", "anıt / abide", "noun", "A marble monument was built in the square to honor fallen heroes.", "🗽"),
        VocabWord("native", "yerli / ana (bir yere özgü)", "adjective", "Kangaroos are native to Australia and found in few other places.", "🌿"),
        VocabWord("native language", "ana dil", "noun", "Her native language is Turkish, but she speaks three other languages.", "💬"),
        VocabWord("Norwegian", "Norveçli / Norveççe", "adjective", "The Norwegian skiers won top honors in the winter olympiad.", "🇳🇴"),
        VocabWord("palace", "saray", "noun", "Topkapı Palace served as the Ottoman imperial headquarters.", "👑"),
        VocabWord("Peruvian", "Perulu", "adjective", "Machu Picchu is an iconic Peruvian landmark in the Andes.", "🇵🇪"),
        VocabWord("Polish", "Polonyalı (Leh) / Lehçe", "adjective", "Warsaw is known for its resilient Polish history and art.", "🇵🇱"),
        VocabWord("sightseeing", "turistik yerleri gezme / şehir turu yapma", "noun", "They spent Saturday sightseeing around the historic peninsula.", "📸"),
        VocabWord("South Korean", "Güney Koreli", "adjective", "South Korean technology brands are recognized across the globe.", "🇰🇷"),
        VocabWord("square", "meydan", "noun", "Thousands gathered in the town square for the Independence Day parade.", "🏙️"),
        VocabWord("Thai", "Taylandlı / Tayca", "adjective", "We tasted delicious authentic Thai noodles in Bangkok.", "🇹🇭"),
        VocabWord("tourist attraction", "turistik cazibe merkezi / ilgi odağı", "noun", "The Blue Mosque is a prime tourist attraction in Istanbul.", "🎡"),
        VocabWord("tourist spots", "turistik noktalar / gezilecek yerler", "noun", "The guidebook recommends the best tourist spots in the capital.", "🗺️"),
        VocabWord("tower", "kule", "noun", "The clock tower rings melodiously across the school campus.", "🗼"),
        VocabWord("trip", "kısa gezi / seyahat", "noun", "Our biology class took a memorable day trip to the botanical garden.", "🎒"),
        VocabWord("Turkish Cypriot", "Kıbrıs Türkü", "noun", "Turkish Cypriot cuisine includes delicious halloumi dishes.", "🇨🇾"),
        VocabWord("Turkmen", "Türkmen / Türkmence", "adjective", "Turkmen carpets are admired for their intricate geometric art.", "🇹🇲"),
        VocabWord("Uzbek", "Özbek / Özbekçe", "adjective", "The historical Silk Road architecture represents ancient Uzbek heritage.", "🇺🇿")
    )

    val grade9Theme2Words: List<VocabWord> = listOf(
        VocabWord("always", "her zaman / daima", "adverb", "He always reviews his lesson notes before going to sleep.", "⏰"),
        VocabWord("arrive home", "eve varmak", "idiom", "We usually arrive home at 5 PM after the afternoon classes.", "🏠"),
        VocabWord("attend classes", "derslere katılmak", "idiom", "Students must attend classes regularly to succeed academically.", "🏫"),
        VocabWord("carefully", "dikkatli bir şekilde", "adverb", "Read the project instructions carefully before you start.", "🧐"),
        VocabWord("check", "kontrol etmek", "verb", "Always check your essay for spelling mistakes.", "✅"),
        VocabWord("clean face", "yüzünü yıkamak / temizlemek", "idiom", "I clean my face with cool water every morning.", "🧼"),
        VocabWord("comb hair", "saçını taramak", "idiom", "He took a minute to comb his hair before the school photo.", "🪮"),
        VocabWord("do household chores", "ev işlerini yapmak", "idiom", "Teenagers should do household chores to help their parents.", "🧹"),
        VocabWord("focus", "odaklanmak", "verb", "It is important to focus on the whiteboard during math class.", "🎯"),
        VocabWord("every day", "her gün", "adverb", "She practices English vocabulary every day.", "📅"),
        VocabWord("get back to", "geri dönmek", "phrasal verb", "After the lunch break, students get back to their desks.", "🔙"),
        VocabWord("get dressed", "giyinmek", "idiom", "I quickly get dressed in my school uniform.", "👔"),
        VocabWord("get out of bed", "yataktan kalkmak", "idiom", "It is tough to get out of bed on cold winter mornings.", "🛏️"),
        VocabWord("go shopping", "alışverişe gitmek", "idiom", "We go shopping for school stationery on weekends.", "🛒"),
        VocabWord("have a break", "mola vermek / ara vermek", "idiom", "Let's have a break and drink some water.", "☕"),
        VocabWord("have a shower", "duş almak", "idiom", "I like to have a shower right after PE class.", "🚿"),
        VocabWord("highlight", "vurgulamak / dikkat çekmek", "verb", "Use a fluorescent marker to highlight key terms.", "🖍️"),
        VocabWord("keep up with", "yakından takip etmek / ayak uydurmak", "phrasal verb", "He studies diligently to keep up with his classmates.", "🏃"),
        VocabWord("last", "sürmek (zaman olarak)", "verb", "Our biology lecture will last forty-five minutes.", "⏳"),
        VocabWord("leave home", "evden çıkmak / ayrılmak", "idiom", "I leave home at eight to catch the school bus.", "🚪"),
        VocabWord("leave school", "okuldan çıkmak / ayrılmak", "idiom", "Students leave school right after the final bell.", "🎒"),
        VocabWord("make the bed", "yatağı düzeltmek / toplamak", "idiom", "Make your bed before going to school every morning.", "🛏️"),
        VocabWord("neatly", "düzenli ve temiz bir biçimde", "adverb", "Write your homework neatly in your notebook.", "📐"),
        VocabWord("never", "hiçbir zaman / asla", "adverb", "She never forgets to bring her coursebook to class.", "🚫"),
        VocabWord("occasionally", "ara sıra / bazen", "adverb", "We occasionally work in pairs for speaking practice.", "🌤️"),
        VocabWord("often", "sık sık", "adverb", "He often raises his hand to answer questions.", "🙋"),
        VocabWord("participate", "katılmak / yer almak", "verb", "All students are expected to participate in group discussions.", "🤝"),
        VocabWord("plan", "planlamak", "verb", "Plan your weekly study schedule ahead of time.", "📝"),
        VocabWord("put clothes on", "giysilerini giymek", "phrasal verb", "Put your warm jacket on before stepping outside.", "🧥"),
        VocabWord("quickly", "hızlıca / çabucak", "adverb", "Pack your schoolbag quickly so we don't miss the bus.", "⚡"),
        VocabWord("read", "okumak", "verb", "Read the dialogue aloud with your partner.", "📖"),
        VocabWord("relax", "dinlenmek / rahatlamak", "verb", "Listen to soft music to relax after a busy school day.", "🧘"),
        VocabWord("repeat", "tekrar etmek", "verb", "Repeat the pronunciation after the English teacher.", "🔁"),
        VocabWord("rarely", "nadiren", "adverb", "He rarely arrives late for his morning classes.", "🌘"),
        VocabWord("return home", "eve geri dönmek", "idiom", "They return home together after school clubs end.", "🏡"),
        VocabWord("run errands", "ayak işlerini yapmak / getir götür işlerini halletmek", "idiom", "I ran errands for my grandmother after class.", "🏃‍♂️"),
        VocabWord("slowly", "yavaşça", "adverb", "Speak slowly and clearly when giving a presentation.", "🐢"),
        VocabWord("sometimes", "bazen", "adverb", "Sometimes our teacher gives short pop quizzes.", "🎲"),
        VocabWord("task", "görev / iş", "noun", "Our first task is to write a summary of the passage.", "📋"),
        VocabWord("take clothes off", "kıyafetleri çıkarmak", "phrasal verb", "Take your muddy shoes and coat off at the door.", "👟"),
        VocabWord("take notes", "not almak", "idiom", "Take notes while the teacher explains the grammar rule.", "✍️"),
        VocabWord("take the bus", "otobüse binmek", "idiom", "I usually take the bus to school on rainy mornings.", "🚌"),
        VocabWord("recharge", "enerji depolamak / şarj olmak", "verb", "A healthy snack will help you recharge your brain.", "🔋"),
        VocabWord("wake up", "uyanmak", "phrasal verb", "I wake up at six thirty every weekday.", "⏰"),
        VocabWord("walk to school", "okula yürüyerek gitmek", "idiom", "Since we live nearby, my sister and I walk to school.", "🚶"),
        VocabWord("watch", "izlemek", "verb", "Watch the science documentary carefully during the lesson.", "📺"),
        VocabWord("work on", "üzerinde çalışmak / geliştirmek", "phrasal verb", "We will work on our group presentation all afternoon.", "💻")
    )

    val grade9Theme3Words: List<VocabWord> = listOf(
        VocabWord("attractive", "çekici / alımlı", "adjective", "She has an attractive smile that brightens any room.", "✨"),
        VocabWord("blonde", "sarışın / sarı (saç)", "adjective", "My younger cousin has natural blonde hair and blue eyes.", "👱‍♀️"),
        VocabWord("brave", "cesur", "adjective", "The brave firefighter rescued the cat from the tall tree.", "🦁"),
        VocabWord("calm", "sakin / huzurlu", "adjective", "He remained calm even when everyone else was panicking.", "🧘"),
        VocabWord("careless", "dikkatsiz / özensiz", "adjective", "Don't make careless mistakes on your math exam.", "⚠️"),
        VocabWord("cheerful", "neşeli", "adjective", "Her cheerful personality makes her very popular among friends.", "😄"),
        VocabWord("clever", "zeki / akıllı", "adjective", "The clever student solved the difficult riddle in seconds.", "🧠"),
        VocabWord("confident", "özgüvenli / kendinden emin", "adjective", "She is confident about giving speeches in public.", "💪"),
        VocabWord("curly", "kıvırcık", "adjective", "He has thick curly brown hair that bounces when he walks.", "🦱"),
        VocabWord("dark", "koyu (saç/ten rengi) / esmer", "adjective", "She has long dark hair and striking green eyes.", "🌑"),
        VocabWord("elderly", "yaşlı / yaşını başını almış", "adjective", "We always offer our bus seat to elderly people.", "👵"),
        VocabWord("fair", "açık renk / sarışın / kumral", "adjective", "People with fair skin should wear sunscreen in summer.", "☀️"),
        VocabWord("forgetful", "unutkan", "adjective", "Grandpa is a bit forgetful and sometimes misplaces his keys.", "💭"),
        VocabWord("generous", "cömert", "adjective", "My uncle is very generous and bought everyone gifts.", "🎁"),
        VocabWord("gentle", "nazik / kibar / yumuşak huylu", "adjective", "She has a gentle voice that soothes crying babies.", "🕊️"),
        VocabWord("good-looking", "hoş görünümlü / yakışıklı / güzel", "adjective", "He is a good-looking boy who looks like a movie star.", "🌟"),
        VocabWord("handsome", "yakışıklı", "adjective", "The actor looked very handsome in his dark tuxedo.", "🤵"),
        VocabWord("headscarf", "başörtüsü", "noun", "She wore a floral headscarf matching her elegant dress.", "🧕"),
        VocabWord("honest", "dürüst", "adjective", "An honest friend will always tell you the truth.", "🤝"),
        VocabWord("kind", "nazik / kibar / iyiliksever", "adjective", "It was very kind of you to help me carry the heavy bags.", "💖"),
        VocabWord("look like", "... gibi görünmek / benzemek", "verb", "People often say that I look like my father.", "👥"),
        VocabWord("medium-height", "orta boylu", "adjective", "He is of medium-height, neither too tall nor too short.", "📏"),
        VocabWord("middle-aged", "orta yaşlı", "adjective", "The seminar was attended mostly by middle-aged professionals.", "🧑‍💼"),
        VocabWord("moody", "sağı solu belli olmayan / dengesiz / huysuz", "adjective", "Teenagers can sometimes be moody when they are tired.", "🌩️"),
        VocabWord("outgoing", "cana yakın / sosyal / dışa dönük", "adjective", "Her outgoing nature helps her make friends wherever she goes.", "🎉"),
        VocabWord("pale", "solgun / beyaz tenli", "adjective", "His face looked pale after hearing the shocking news.", "🥛"),
        VocabWord("peaceful", "barışçıl / huzurlu", "adjective", "Living near the lake provides a calm and peaceful lifestyle.", "🌿"),
        VocabWord("plump", "tombul / etine dolgun", "adjective", "The baby had plump cheeks that everyone loved to pinch.", "👶"),
        VocabWord("polite", "kibar / saygılı", "adjective", "Always be polite when speaking to your teachers and elders.", "🙇"),
        VocabWord("pretty", "hoş / sevimli / tatlı", "adjective", "She wore a pretty pink dress to the birthday party.", "🌸"),
        VocabWord("quiet", "sessiz / sakin", "adjective", "He is a quiet student who prefers reading books in the library.", "🤫"),
        VocabWord("rude", "kaba / nezaketsiz", "adjective", "It is rude to interrupt someone when they are talking.", "😠"),
        VocabWord("seem", "görünmek", "verb", "You seem tired; perhaps you should take a short rest.", "👀"),
        VocabWord("serious", "ciddi / ağırbaşlı", "adjective", "The principal gave a serious speech about school discipline.", "🧐"),
        VocabWord("shy", "utangaç", "adjective", "The shy little girl hid behind her mother's coat.", "🙈"),
        VocabWord("slim", "zayıf / ince / narin", "adjective", "Ballet dancers maintain a slim and athletic figure.", "🩰"),
        VocabWord("smart", "zeki / şık", "adjective", "He looked very smart in his tailored navy blue suit.", "👔"),
        VocabWord("sound", "(kulağa) ... gibi gelmek", "verb", "That travel plan sounds like an exciting adventure.", "👂"),
        VocabWord("straight", "düz", "adjective", "She spent thirty minutes using a flat iron to get straight hair.", "➖"),
        VocabWord("tan", "bronz / buğday tenli", "adjective", "After two weeks at the beach, she had a lovely sun tan.", "🏖️"),
        VocabWord("wavy", "dalgalı", "adjective", "The ocean breeze blew through her long wavy hair.", "🌊"),
        VocabWord("well-built", "yapılı / kaslı / iri yarı", "adjective", "Athletes in the rugby team are typically well-built and strong.", "🏋️")
    )

    val grade9Theme4Words: List<VocabWord> = listOf(
        VocabWord("accountant", "muhasebeci", "noun", "The accountant prepared the annual tax returns for our family business.", "💼"),
        VocabWord("accounting firm", "muhasebe bürosu / şirketi", "noun", "She works as a senior auditor at an international accounting firm.", "🏢"),
        VocabWord("advise", "tavsiyede bulunmak / öğüt vermek", "verb", "Parents often advise their teenagers on choosing career paths.", "💡"),
        VocabWord("architect", "mimar", "noun", "An architect designed our new house with large panoramic windows.", "📐"),
        VocabWord("architecture firm", "mimarlık ofisi", "noun", "His father runs an architecture firm specializing in green buildings.", "🏛️"),
        VocabWord("bank", "banka", "noun", "She deposited her university savings into the local bank.", "🏦"),
        VocabWord("bank clerk", "banka memuru / veznedar", "noun", "The friendly bank clerk helped me open a new checking account.", "💳"),
        VocabWord("business office", "işletme ofisi / iş yeri", "noun", "The business office is located in the central trade district.", "🏬"),
        VocabWord("businessperson", "iş insanı", "noun", "A successful businessperson knows how to negotiate fair agreements.", "🤝"),
        VocabWord("check", "kontrol etmek / denetlemek", "verb", "Please check that all the financial documents are in order.", "✅"),
        VocabWord("clinic", "klinik / sağlık ocağı", "noun", "The family doctor examines neighborhood patients at the local clinic.", "🏥"),
        VocabWord("computer programmer", "bilgisayar programcısı", "noun", "A computer programmer writes efficient algorithms and code.", "💻"),
        VocabWord("content creator", "içerik üreticisi", "noun", "My sister is a popular content creator who makes digital art tutorials.", "🎬"),
        VocabWord("counsel", "danışmanlık yapmak / rehberlik etmek", "verb", "School counselors listen to students and counsel them through difficulties.", "🗣️"),
        VocabWord("cousin", "kuzen", "noun", "My aunt's son is my favorite cousin; we spend holidays together.", "🧑‍🤝‍🧑"),
        VocabWord("defend", "savunmak (mahkemede)", "verb", "Lawyers defend their clients in court against unfair charges.", "⚖️"),
        VocabWord("design", "tasarlamak", "verb", "Engineers design safe and eco-friendly electric vehicles.", "✏️"),
        VocabWord("develop", "geliştirmek", "verb", "The software team works to develop innovative mobile apps.", "🚀"),
        VocabWord("digital marketer", "dijital pazarlamacı", "noun", "A digital marketer manages online social campaigns and ads.", "📱"),
        VocabWord("IT company", "bilişim / teknoloji şirketi", "noun", "He got an internship at a major IT company in Silicon Valley.", "🌐"),
        VocabWord("journalist", "gazeteci", "noun", "The brave journalist investigated the breaking news story.", "📰"),
        VocabWord("law firm", "hukuk bürosu", "noun", "Her mother is a managing partner at a corporate law firm.", "🏛️"),
        VocabWord("lawyer", "avukat", "noun", "You should consult an experienced lawyer before signing the contract.", "👨‍⚖️"),
        VocabWord("manage", "yönetmek / idare etmek", "verb", "It takes strong leadership to manage a busy hospital ward.", "📋"),
        VocabWord("nephew", "erkek yeğen", "noun", "My brother has an adorable little boy, so he is my nephew.", "👦"),
        VocabWord("news agency", "haber ajansı", "noun", "The national news agency broadcasted the election results live.", "📡"),
        VocabWord("niece", "kız yeğen", "noun", "I bought a lovely picture book for my sweet niece's birthday.", "👧"),
        VocabWord("organise", "organize etmek / düzenlemek", "verb", "Our family will organise a surprise reunion for grandma's birthday.", "🗂️"),
        VocabWord("pharmacist", "eczacı", "noun", "The pharmacist explained how many times a day to take the pills.", "💊"),
        VocabWord("pharmacy", "eczane", "noun", "We stopped at the 24-hour pharmacy to get pain relief medicine.", "🏪"),
        VocabWord("photographer", "fotoğrafçı", "noun", "A professional photographer captured stunning photos at the wedding.", "📸"),
        VocabWord("photography studio", "fotoğraf stüdyosu", "noun", "The family gathered in the photography studio for a formal portrait.", "🎞️"),
        VocabWord("promote", "tanıtımını yapmak / reklamını yapmak", "verb", "The team used video ads to promote their new eco-friendly product.", "📣"),
        VocabWord("psychologist", "psikolog", "noun", "Talking to a licensed psychologist helped him overcome exam anxiety.", "🧠"),
        VocabWord("publish", "yayımlamak / basmak", "verb", "The university press will publish her historical research paper.", "📚"),
        VocabWord("relative", "akraba", "noun", "We invited every close relative to our traditional Thanksgiving dinner.", "👨‍👩‍👧‍👦"),
        VocabWord("report", "haber yapmak / bildirmek / rapor etmek", "verb", "Reporters will report live from the stadium before the match starts.", "🎙️"),
        VocabWord("research", "araştırmak / araştırma yapmak", "verb", "Scientists conduct clinical trials to research new treatments.", "🔬"),
        VocabWord("science lab", "fen / bilim laboratuvarı", "noun", "Students wore safety goggles inside the chemistry science lab.", "🧪"),
        VocabWord("scientist", "bilim insanı", "noun", "Albert Einstein was one of the most influential scientists in history.", "🔭"),
        VocabWord("security guard", "güvenlik görevlisi", "noun", "The security guard checked all delivery vehicles at the main gate.", "🛡️"),
        VocabWord("serve", "hizmet etmek / servis yapmak", "verb", "Waiters serve fresh breakfast dishes with Turkish tea.", "🍽️"),
        VocabWord("shoot", "çekim yapmak (kamera/fotoğraf)", "verb", "The director will shoot the final documentary scenes tomorrow.", "🎥"),
        VocabWord("shopping centre", "alışveriş merkezi (AVM)", "noun", "We spent the rainy afternoon shopping at the large shopping centre.", "🛍️"),
        VocabWord("social media platform", "sosyal medya platformu", "noun", "Instagram is a popular social media platform for sharing photography.", "📲"),
        VocabWord("stepdaughter", "üvey kız evlat", "noun", "He treats his stepdaughter with the exact same love as his own child.", "👧"),
        VocabWord("stepfather", "üvey baba", "noun", "Her supportive stepfather helped her practice driving every weekend.", "👨"),
        VocabWord("stepmother", "üvey anne", "noun", "Her stepmother baked a delicious chocolate cake for her graduation.", "👩"),
        VocabWord("stepson", "üvey erkek evlat", "noun", "He taught his stepson how to play chess and fix bicycles.", "👦"),
        VocabWord("virtual assistant", "sanal asistan", "noun", "She works remotely as a virtual assistant managing client calendars.", "🎧")
    )

    val grade9Theme5Words: List<VocabWord> = listOf(
        VocabWord("basin", "lavabo", "noun", "Always wash your hands with soap at the bathroom basin before eating.", "🚰"),
        VocabWord("bathtub", "banyo küveti", "noun", "We filled the bathtub with warm water and bubbles to enjoy a relaxing bath.", "🛁"),
        VocabWord("bathroom", "banyo", "noun", "The bathroom in our new flat has a large mirror, a basin, and a modern shower.", "🚿"),
        VocabWord("bedside table", "komodin", "noun", "I put my glasses and reading lamp on the bedside table next to my bed.", "🛋️"),
        VocabWord("block of flats", "apartman / çok daireli bina", "noun", "Many families live together in this tall block of flats in the city centre.", "🏢"),
        VocabWord("brush", "fırçalamak", "verb", "Don't forget to brush your hair neatly before going to school.", "🪥"),
        VocabWord("bungalow", "tek katlı ahşap ev / bungalov", "noun", "My elderly grandparents prefer living in a bungalow because it has no stairs.", "🏡"),
        VocabWord("carpet", "halı", "noun", "The entire living room floor is covered with a soft, grey carpet to keep our feet warm.", "🧶"),
        VocabWord("coffee table", "orta sehpası", "noun", "The guests put their tea mugs on the small coffee table in front of the sofa.", "☕"),
        VocabWord("cooker", "ocak", "noun", "We turn on the gas cooker when we want to boil water or cook soup.", "🍳"),
        VocabWord("corridor", "koridor", "noun", "The long, narrow corridor connects the front entrance to the bedrooms.", "🚪"),
        VocabWord("cottage", "kır evi / kulübe", "noun", "They spent their summer weekend in a cozy stone cottage in the countryside.", "🏚️"),
        VocabWord("cupboard", "mutfak dolabı / erzak dolabı", "noun", "We keep our drinking glasses, plates, and bowls inside the kitchen cupboard.", "🗄️"),
        VocabWord("cushion", "kırlent / koltuk minderi", "noun", "He bought a soft, colorful cushion for the living room armchair.", "🛋️"),
        VocabWord("curtain", "perde", "noun", "Please close the curtains so the bright morning sunlight does not disturb my sleep.", "🪟"),
        VocabWord("detached house", "müstakil ev", "noun", "A detached house stands alone and is not connected to any other building.", "🏠"),
        VocabWord("dining room", "yemek odası", "noun", "The family gathers in the dining room every evening for dinner.", "🍽️"),
        VocabWord("dishwasher", "bulaşık makinesi", "noun", "Put the dirty breakfast bowls and plates into the dishwasher to be washed.", "🧼"),
        VocabWord("downstairs", "alt kat / aşağısı", "noun", "The kitchen and living room are downstairs on the ground floor of the house.", "⬇️"),
        VocabWord("freezer", "derin dondurucu", "noun", "We keep the ice cream in the freezer so it stays completely frozen.", "🧊"),
        VocabWord("fridge", "buzdolabı", "noun", "Store fresh milk, cheese, and vegetables inside the fridge to keep them cool.", "🥛"),
        VocabWord("garage", "garaj", "noun", "He parked his car and motorcycle inside the garage to keep them safe and dry.", "🚗"),
        VocabWord("hall", "hol / antre", "noun", "Leave your wet shoes and umbrella in the front hall when you come inside.", "🚪"),
        VocabWord("harmonious", "uyumlu / ahenkli", "adjective", "The colours and modern decorations in this house look completely harmonious.", "🎨"),
        VocabWord("hoover", "elektrikli süpürge", "noun", "Can you take the hoover and clean the dust from the bedroom carpet?", "🧹"),
        VocabWord("iron", "ütülemek", "verb", "I must iron my blue shirt because it is full of wrinkles.", "👔"),
        VocabWord("oven", "fırın", "noun", "She placed the cake in the oven to bake for thirty minutes at 180 degrees.", "🥧"),
        VocabWord("penthouse", "çatı katı dairesi (lüks)", "noun", "They bought a luxury penthouse at the top of a thirty-storey building.", "🏙️"),
        VocabWord("pillow", "yastık", "noun", "I need a soft and comfortable pillow to rest my head on at night.", "🛏️"),
        VocabWord("prepare the table", "masayı hazırlamak", "verb", "Before dinner is ready, please help me prepare the table by putting down forks and plates.", "🍽️"),
        VocabWord("relax", "dinlenmek / rahatlamak", "verb", "After working hard all day, I just want to sit on the sofa and relax.", "🧘"),
        VocabWord("rug", "kilim / küçük halı", "noun", "We placed a warm, patterned rug on the cold wooden floor in the hallway.", "🧶"),
        VocabWord("semi-detached house", "ikiz ev / bitişik nizam dubleks", "noun", "A semi-detached house is joined to another house on only one side by a shared wall.", "🏘️"),
        VocabWord("shower", "duş", "noun", "She went to the bathroom to take a quick morning shower under warm running water.", "🚿"),
        VocabWord("spacious", "ferah / geniş", "adjective", "Our new living room is very bright and spacious with plenty of open room.", "✨"),
        VocabWord("stylish", "şık / tarz sahibi", "adjective", "Her newly decorated apartment and modern furniture look really stylish.", "👗"),
        VocabWord("terrace", "teras", "noun", "We sat out on the terrace to drink cold lemonade in the sunshine.", "☀️"),
        VocabWord("terraced house", "sıra ev (yan yana bitişik evler)", "noun", "In the UK, many identical joined houses in a line form a terraced house.", "🏘️"),
        VocabWord("tidy up", "toparlamak / etrafı düzenlemek", "verb", "Your room is a mess! Please tidy up your toys and books right now.", "🧹"),
        VocabWord("toilet", "tuvalet", "noun", "There is a guest toilet on the ground floor next to the front hall.", "🚽"),
        VocabWord("upstairs", "üst kat / yukarısı", "noun", "My bedroom is upstairs, so I have to walk up the stairs to go to sleep.", "⬆️"),
        VocabWord("utility room", "çamaşır ve kiler odası", "noun", "The washing machine, clothes iron, and detergents are kept in the utility room.", "🧺"),
        VocabWord("villa", "villa", "noun", "We spent our summer holiday renting a large luxury villa with a private swimming pool.", "🏰"),
        VocabWord("wardrobe", "gardırop / elbise dolabı", "noun", "She hung her winter jackets and coats neatly in the wooden wardrobe.", "👗"),
        VocabWord("wash the dishes", "bulaşıkları yıkamak", "verb", "After dinner, it is my brother's turn to wash the dishes in the kitchen sink.", "🍽️"),
        VocabWord("wash / do the laundry", "çamaşır yıkamak", "verb", "Every Sunday morning, we gather all our dirty clothes to wash and do the laundry.", "🧺")
    )

    val grade9Theme6Words: List<VocabWord> = listOf(
        VocabWord("aubergine", "patlıcan", "noun", "An aubergine has a shiny dark purple skin and is white on the inside.", "🍆"),
        VocabWord("barbecue", "barbekü / mangal", "noun", "We had an outdoor barbecue and grilled delicious meat in the garden.", "🍖"),
        VocabWord("beef", "sığır / dana eti", "noun", "Meat that comes from a cow is called beef.", "🥩"),
        VocabWord("biscuit", "bisküvi", "noun", "I had a warm cup of black tea alongside a crunchy, sweet biscuit.", "🍪"),
        VocabWord("bitter", "acı (tat olarak kekremsi/acı)", "adjective", "Dark coffee without any sugar or milk usually has a bitter flavor.", "☕"),
        VocabWord("burger", "hamburger", "noun", "We ordered two grilled burgers with French fries at the fast-food counter.", "🍔"),
        VocabWord("cereal", "tahıl / gevrek", "noun", "Children love pouring cold milk over a bowl of crunchy morning cereal.", "🥣"),
        VocabWord("coconut", "Hindistan cevizi", "noun", "A coconut has a very hard brown shell covered in fiber and contains sweet water.", "🥥"),
        VocabWord("courgette", "kabak", "noun", "A courgette is a long green vegetable that looks like a cucumber but is white inside.", "🥒"),
        VocabWord("couscous", "kuskus", "noun", "North African cuisine commonly features steamed crushed wheat known as couscous.", "🍲"),
        VocabWord("crack", "kırmak / çatlatmak", "verb", "Be careful when you crack the eggs into the bowl so no shells fall in.", "🥚"),
        VocabWord("creamy", "kremamsı / krema kıvamında", "adjective", "This mushroom soup has a rich, velvety texture because of its creamy broth.", "🥣"),
        VocabWord("cuisine", "mutfak / mutfak kültürü", "noun", "Mexican cuisine is famous for its delicious spices, beans, and sauces.", "🍽️"),
        VocabWord("curry", "köri (baharatlı sulu yemek)", "noun", "Indian chicken curry is cooked in a rich, warm, and spicy sauce.", "🍛"),
        VocabWord("dessert", "tatlı", "noun", "We ordered chocolate lava cake with vanilla ice cream for dessert.", "🍰"),
        VocabWord("dish", "tabak / yemek çeşidi", "noun", "This regional pasta dish is served hot with fresh parmesan cheese.", "🍝"),
        VocabWord("duck", "ördek / ördek eti", "noun", "We roasted a whole duck with orange glaze for Sunday family dinner.", "🦆"),
        VocabWord("fair", "panayır / fuar", "noun", "The annual town fair had lots of fun games, rides, and food vendors.", "🎡"),
        VocabWord("falafel", "falafel (nohut köftesi)", "noun", "A falafel is a Middle Eastern dish made of spiced mashed chickpeas shaped into balls.", "🧆"),
        VocabWord("feast", "ziyafet / şölen", "noun", "During the festival, the villagers gathered for a massive celebratory feast.", "🎉"),
        VocabWord("giant", "dev / devasa", "adjective", "The huge cargo ship looked like a giant floating city on the sea.", "🛳️"),
        VocabWord("herb", "şifalı ot / baharat yaprağı", "noun", "Basil, parsley, and mint are fragrant green herbs used to add flavor to meals.", "🌿"),
        VocabWord("hot", "acı (biberli) / çok sıcak", "adjective", "Red chili peppers make this Mexican salsa extremely hot and pungent.", "🌶️"),
        VocabWord("ingredient", "malzeme (yemek malzemesi)", "noun", "Flour, eggs, and sugar are the main ingredients needed to bake this cake.", "🧂"),
        VocabWord("juicy", "sulu (meyve/et)", "adjective", "Freshly picked summer oranges are sweet, soft, and extremely juicy.", "🍊"),
        VocabWord("kebab", "kebap", "noun", "Turkish kebab is served on metal skewers with roasted peppers and tomatoes.", "🍢"),
        VocabWord("lamb chop", "kuzu pirzola", "noun", "The chef grilled a tender, juicy lamb chop over hot coals for the main course.", "🥩"),
        VocabWord("local", "yerel / yöresel", "adjective", "You should buy your dairy and produce from the local farmers in our town.", "📍"),
        VocabWord("mushroom", "mantar", "noun", "A wild mushroom with a round cap was growing beneath the pine tree.", "🍄"),
        VocabWord("noodle", "erişte / şehriye", "noun", "Asian soups are often served with long, thin strands of wheat or rice noodles.", "🍜"),
        VocabWord("pasta", "makarna", "noun", "Italian pasta such as spaghetti and penne is loved all around the world.", "🍝"),
        VocabWord("pineapple", "ananas", "noun", "A pineapple is a large tropical fruit with thick rough skin and sweet yellow flesh.", "🍍"),
        VocabWord("regional", "bölgesel", "adjective", "Each city has its own regional specialities and traditional cooking methods.", "🗺️"),
        VocabWord("salmon", "somon balığı", "noun", "A rich source of healthy omega-3 oils, salmon is a large fish with pink meat.", "🐟"),
        VocabWord("salty", "tuzlu", "adjective", "These potato chips have too much salt on them, so they taste very salty.", "🧂"),
        VocabWord("savoury", "tuzlu ve lezzetli / iştah açıcı", "adjective", "He prefers savoury snacks like salted nuts and cheese rather than sweet candies.", "🧀"),
        VocabWord("seafood", "deniz ürünleri", "noun", "We went to a seaside restaurant to enjoy fresh seafood like grilled calamari and prawns.", "🦐"),
        VocabWord("sour", "ekşi", "adjective", "Fresh lemons and green apples have a very sour taste that puckers your mouth.", "🍋"),
        VocabWord("spicy", "baharatlı", "adjective", "Be careful when adding chili powder, or the curry will be too hot and spicy.", "🌶️"),
        VocabWord("spinach", "ıspanak", "noun", "My mother loves to eat healthy dark-green vegetables like spinach in her salads.", "🥬"),
        VocabWord("stall", "tezgah (pazar/çarşı tezgahı)", "noun", "She bought fresh organic vegetables from a wooden market stall in the bazaar.", "🛒"),
        VocabWord("stew", "yahni / güveç", "noun", "My uncle cooked a slow-simmered beef and vegetable stew in a deep clay pot.", "🍲"),
        VocabWord("stir", "karıştırmak (kaşıkla)", "verb", "Can you take a wooden spoon and stir the hot soup slowly so it does not burn?", "🥄"),
        VocabWord("sweet", "tatlı", "adjective", "Fresh strawberries, honey, and chocolates have a wonderfully sweet flavor.", "🍓"),
        VocabWord("sweetcorn", "tatlı mısır", "noun", "Yellow grains of boiled sweetcorn taste great in mixed vegetable salads.", "🌽"),
        VocabWord("tacos", "tako (Meksika dürümü)", "noun", "We folded the crispy corn shells to make tasty Mexican tacos with beef and cheese.", "🌮"),
        VocabWord("taste", "tadına bakmak / tadında olmak", "verb", "Can you taste the tomato sauce and tell me if it needs more salt?", "👅"),
        VocabWord("tender", "lokum gibi / yumuşak (et için)", "adjective", "The beef steak was cooked slowly, making it soft and tender to cut.", "🥩"),
        VocabWord("tuna", "ton balığı", "noun", "We opened a can of pink tuna to mix into our lunchtime salad.", "🐟")
    )

    val grade9Theme7Words: List<VocabWord> = listOf(
        VocabWord("affect", "etkilemek", "verb", "Heavy rains and strong storms can deeply affect the behavior of migrating birds.", "🌧️"),
        VocabWord("air pollution", "hava kirliliği", "noun", "Smoke from car exhausts and factory chimneys leads to harmful air pollution.", "🏭"),
        VocabWord("Asian elephant", "Asya fili", "noun", "An Asian elephant has smaller ears than its African relative and lives in tropical jungles.", "🐘"),
        VocabWord("be at risk", "tehlikede / risk altında olmak", "phrase", "Many animal species are now at risk of disappearing completely from our planet.", "⚠️"),
        VocabWord("breed", "üremek / yavrulamak", "verb", "Scientists study how wild animals breed and raise their newborn offspring.", "🐣"),
        VocabWord("cheetah", "çita", "noun", "The cheetah is the fastest land animal on Earth with distinctive black spots.", "🐆"),
        VocabWord("chimpanzee", "şempanze", "noun", "A smart ape that lives in African forests and uses tools is the chimpanzee.", "🐒"),
        VocabWord("dedicated", "kendini adamış / özverili", "adjective", "The park rangers are highly dedicated to protecting wild animals day and night.", "🎖️"),
        VocabWord("desert", "çöl", "noun", "The camel can survive in the hot, dry desert without water for days.", "🏜️"),
        VocabWord("disease", "hastalık", "noun", "A dangerous infectious disease spread among the cattle and made them weak.", "🦠"),
        VocabWord("dolphin", "yunus", "noun", "A playful dolphin leaped gracefully out of the water alongside our boat.", "🐬"),
        VocabWord("donate", "bağışlamak / bağışta bulunmak", "verb", "Generous people regularly donate money to charities that help homeless animals.", "🎁"),
        VocabWord("existence", "var oluş / varlık", "noun", "The rapid expansion of cities poses a threat to the very existence of rare species.", "🌱"),
        VocabWord("food source", "besin kaynağı", "noun", "Many marine animals depend on small krill as their primary food source.", "🦐"),
        VocabWord("grassland", "çayır / otlak", "noun", "A grassland is a dry area covered with open, low green plants and grasses.", "🌾"),
        VocabWord("great white shark", "büyük beyaz köpekbalığı", "noun", "The great white shark is a massive ocean predator with sharp triangular teeth.", "🦈"),
        VocabWord("habitat loss", "yaşam alanı kaybı", "noun", "Cutting down virgin forests is the leading cause of global habitat loss.", "🪵"),
        VocabWord("hide", "saklanmak", "verb", "Small animals often hide inside holes or under rocks when predators approach.", "🕳️"),
        VocabWord("hunt", "avlanmak / avlamak", "verb", "Lions hunt in groups across the savanna during the cool evening hours.", "🏹"),
        VocabWord("illegal", "yasa dışı", "adjective", "Poaching and trading rare wild animals without a permit is completely illegal.", "🚫"),
        VocabWord("jungle", "balta girmemiş orman / tropik orman", "noun", "A dense tropical jungle has heavy rainfall and extremely rich biodiversity.", "🌴"),
        VocabWord("lessen", "azaltmak / hafifletmek", "verb", "Our goal is to lessen energy consumption by turning off unused lights.", "📉"),
        VocabWord("marine pollution", "deniz kirliliği", "noun", "Throwing plastic into the sea causes severe marine pollution that harms corals and fish.", "🌊"),
        VocabWord("need", "ihtiyaç duymak / gereksinim duymak", "verb", "Endangered animals need safe natural habitats to survive and thrive.", "🤝"),
        VocabWord("ocean", "okyanus", "noun", "The Pacific is the largest and deepest ocean on planet Earth.", "🌊"),
        VocabWord("overfishing", "aşırı balık avlama", "noun", "Uncontrolled commercial trawling leads to overfishing and empties our oceans.", "🎣"),
        VocabWord("overhunting", "aşırı avlanma", "noun", "Centuries of overhunting brought several species of wild birds to extinction.", "⚠️"),
        VocabWord("panda", "panda", "noun", "The black and white panda feeds primarily on fresh bamboo leaves in China.", "🐼"),
        VocabWord("penguin", "penguen", "noun", "The gentle flightless penguin waddles across the ice in big colonies.", "🐧"),
        VocabWord("polar bear", "kutup ayısı", "noun", "The thick white fur helps the polar bear stay warm in the freezing Arctic.", "🐻‍❄️"),
        VocabWord("population", "nüfus / popülasyon", "noun", "The wildlife reserve monitors the overall population of rhinos to ensure their numbers grow.", "📊"),
        VocabWord("prevent", "önlemek / engellemek", "verb", "We need to take urgent action to prevent environmental disasters before they happen.", "🛑"),
        VocabWord("produce", "üretmek", "verb", "Forests and plants absorb carbon dioxide and produce fresh oxygen for living things.", "🌿"),
        VocabWord("protect", "korumak", "verb", "Strict laws are needed to protect endangered species from poachers.", "🛡️"),
        VocabWord("rainforest", "yağmur ormanı", "noun", "The Amazon rainforest produces a large portion of the Earth's oxygen.", "🌧️"),
        VocabWord("reduce", "azaltmak", "verb", "We should reduce plastic waste by carrying reusable shopping bags.", "♻️"),
        VocabWord("renewable", "yenilenebilir", "adjective", "Solar and wind power are clean sources of renewable energy.", "☀️"),
        VocabWord("safety", "güvenlik / emniyet", "noun", "National parks provide a sanctuary of peace and safety for hunted animals.", "🦺"),
        VocabWord("save", "kurtarmak / biriktirmek", "verb", "Rangers work tirelessly to save wounded animals from poachers' traps.", "❤️"),
        VocabWord("sea turtle", "deniz kaplumbağası", "noun", "A sea turtle lays its eggs on sandy beaches before returning to the sea.", "🐢"),
        VocabWord("shelter", "barınak / sığınak", "noun", "We must build a warm shelter to protect the stray dogs from the freezing snow.", "🏠"),
        VocabWord("support", "desteklemek", "verb", "Many international charities support reforestation projects in Africa.", "🤝"),
        VocabWord("survival", "hayatta kalma", "noun", "Many endangered animals struggle for daily survival due to human activities.", "🧗"),
        VocabWord("survive", "hayatta kalmak", "verb", "Desert creatures have special adaptations that allow them to survive with very little water.", "🌵"),
        VocabWord("threaten", "tehdit etmek", "verb", "Deforestation and poaching seriously threaten the lives of forest creatures.", "⚡"),
        VocabWord("tiger", "kaplan", "noun", "The ferocious striped tiger stalked silently through the tall grass.", "🐅"),
        VocabWord("volunteer", "gönüllü", "noun", "He decided to work as a volunteer to clean up the polluted beach without getting paid.", "🙋"),
        VocabWord("whale", "balina", "noun", "The gigantic blue whale is the largest animal ever known to live in the sea.", "🐋"),
        VocabWord("wildlife", "vahşi yaşam / yaban hayatı", "noun", "Protecting global wildlife requires worldwide cooperation and strict laws.", "🦁"),
        VocabWord("woodland", "ağaçlık alan / koruluk", "noun", "An area with trees that is smaller and less dense than a deep forest is called a woodland.", "🌳")
    )

    val grade9Theme8Words: List<VocabWord> = listOf(
        VocabWord("action", "aksiyon", "noun", "An action film features high-speed car chases, explosions, and thrilling stunts.", "🎬"),
        VocabWord("actor", "erkek oyuncu (aktör)", "noun", "The talented actor portrayed the legendary space explorer convincingly.", "🎭"),
        VocabWord("actress", "kadın oyuncu (aktris)", "noun", "The actress won an award for her moving performance in the sci-fi drama.", "🌟"),
        VocabWord("adapt", "uyum sağlamak / adapte olmak", "verb", "Humans must learn to adapt to changing climate conditions on distant planets.", "🧬"),
        VocabWord("adventure", "macera", "noun", "The explorers set out on a daring space adventure across uncharted galaxies.", "🚀"),
        VocabWord("alien invasion", "uzaylı istilası", "noun", "An alien invasion attacks our planet with flying saucers in this classic movie.", "🛸"),
        VocabWord("artificial", "yapay / suni", "adjective", "Modern smartphones rely heavily on artificial intelligence to recognize voices.", "🤖"),
        VocabWord("biographical", "biyografik", "adjective", "A biographical film tells the true life story of an inspiring scientist.", "📖"),
        VocabWord("cartoon", "çizgi film", "noun", "Children put on 3D glasses to enjoy a colorful animated cartoon.", "🎨"),
        VocabWord("comedy", "komedi", "noun", "The funny characters in this comedy make the audience laugh continuously.", "😂"),
        VocabWord("control", "kontrol etmek / denetlemek", "verb", "The pilot used a digital joystick to control the lunar landing craft.", "🕹️"),
        VocabWord("crew", "ekip / çekim ekibi", "noun", "The lighting and camera crew worked for twelve hours to finish the movie set.", "🎥"),
        VocabWord("detective film", "dedektif filmi / polisiye", "noun", "A detective film follows an investigator finding clues to solve a complex mystery.", "🕵️"),
        VocabWord("director", "yönetmen", "noun", "The famous director guided the actors and explained each scene on the set.", "🎬"),
        VocabWord("discover", "keşfetmek", "verb", "Astronomers hope to discover signs of microscopic life in frozen Martian soil.", "🔭"),
        VocabWord("discovery", "keşif", "noun", "The scientists made an astonishing discovery when they uncovered water on the moon.", "💡"),
        VocabWord("documentary", "belgesel", "noun", "A documentary presents real facts and educational footage about deep space.", "📽️"),
        VocabWord("epic", "destansı / epik", "adjective", "The hero embarked on an epic journey across solar systems lasting decades.", "🌌"),
        VocabWord("explore", "keşfe çıkmak / araştırmak", "verb", "Astronauts board advanced spacecraft to explore distant star systems.", "👨‍🚀"),
        VocabWord("family film", "aile filmi", "noun", "A family film offers heartwarming and entertaining stories for audiences of all ages.", "👨‍👩‍👧‍👦"),
        VocabWord("film", "film", "noun", "This futuristic film combines stunning visual effects with a thoughtful plot.", "🎞️"),
        VocabWord("futuristic", "fütüristik / geleceğe ait", "adjective", "This city has flying cars and floating towers, giving it a futuristic look.", "🏙️"),
        VocabWord("global", "küresel / dünya çapında", "adjective", "Protecting planetary resources is a global challenge that requires international unity.", "🌐"),
        VocabWord("historical film", "tarihi film", "noun", "A historical film recreates authentic events and costumes from centuries ago.", "📜"),
        VocabWord("horrific", "korkunç / dehşet verici", "adjective", "The movie had a terrifying alien monster with horrific razor-sharp claws.", "😱"),
        VocabWord("horror", "korku", "noun", "A dark horror film is designed to terrify viewers with spooky haunted environments.", "👻"),
        VocabWord("intelligent", "akıllı / zeki", "adjective", "The intelligent android learned several human languages within minutes.", "🧠"),
        VocabWord("invent", "icat etmek", "verb", "The brilliant engineer worked hard to invent a compact fusion power generator.", "⚙️"),
        VocabWord("invention", "icat / buluş", "noun", "The quantum computer is considered a revolutionary technological invention.", "💡"),
        VocabWord("legendary", "efsanevi", "adjective", "The starship captain became a legendary hero celebrated across multiple worlds.", "🏆"),
        VocabWord("martial arts film", "dövüş sanatları filmi", "noun", "A martial arts film features spectacular kung fu choreography and acrobatic stunts.", "🥋"),
        VocabWord("musical", "müzikal", "noun", "Characters suddenly break into melodic songs and synchronized dance in a musical.", "🎵"),
        VocabWord("mystery", "gizem", "noun", "The plot contains an unsolved cosmic mystery that keeps viewers guessing.", "🔍"),
        VocabWord("myth", "efsane / mit", "noun", "Ancient myths told stories of celestial gods steering chariots through the night sky.", "⚡"),
        VocabWord("optimistic", "iyimser", "adjective", "He maintains an optimistic outlook and believes humanity will thrive in the future.", "🌈"),
        VocabWord("robot", "robot", "noun", "An autonomous factory robot can assemble solar panels much faster than humans.", "🤖"),
        VocabWord("robotic", "robotik", "adjective", "An automated robotic arm on the assembly line welds spacecraft hull plates.", "🦾"),
        VocabWord("romantic film", "romantik film", "noun", "A romantic film explores the deep emotional bond between two star-crossed travelers.", "💖"),
        VocabWord("science fantasy", "bilimsel fantezi", "noun", "A science fantasy story blends futuristic laser blasters with mystical spells and magic.", "🔮"),
        VocabWord("science fiction", "bilim kurgu", "noun", "A science fiction movie imagines advanced space technology and parallel realities.", "🚀"),
        VocabWord("space adventure", "uzay macerası", "noun", "Our crew embarked on a thrilling space adventure beyond the rings of Saturn.", "🛸"),
        VocabWord("space explorations", "uzay keşifleri", "noun", "Deep space explorations allow us to map distant nebulae and alien solar systems.", "🛰️"),
        VocabWord("superhero", "süper kahraman", "noun", "A superhero with special cosmic powers defended the metropolis from destruction.", "🦸"),
        VocabWord("survival", "hayatta kalma", "noun", "The dramatic film focused on the difficult survival of astronauts on a barren comet.", "🧗"),
        VocabWord("technological", "teknolojik", "adjective", "Rapid technological breakthroughs have revolutionized human communication and space travel.", "💻"),
        VocabWord("thriller", "gerilim (filmi/romanı)", "noun", "A fast-paced psychological thriller keeps the audience on the edge of their seats.", "⚡"),
        VocabWord("time travel", "zamanda yolculuk", "noun", "The heroes built a wormhole generator to test time travel into prehistoric eras.", "⏳"),
        VocabWord("virtual", "sanal", "adjective", "Students can attend virtual lectures inside interactive holographic classrooms.", "🥽"),
        VocabWord("virtual reality", "sanal gerçeklik (VR)", "noun", "Wearing a virtual reality headset transports users into a photorealistic simulated world.", "🕶️"),
        VocabWord("world-saving", "dünyayı kurtaran / dünyaya faydalı", "adjective", "The brave astronauts completed a dangerous world-saving mission to deflect the asteroid.", "🌍")
    )

    val grade9Themes: List<HighSchoolTheme> = listOf(
        HighSchoolTheme(
            id = "g9_theme_1_school_life",
            grade = 9,
            themeNumber = 1,
            title = "School Life",
            turkishTitle = "Okul Yaşamı",
            cefrLevel = HighSchoolCefrLevel.B1_1,
            emoji = "🏫",
            description = "Okul ortamı, dersler, kulüpler, günlük okul rutinleri ve akademik hedefler",
            words = grade9Theme1Words
        ),
        HighSchoolTheme(
            id = "g9_theme_2_classroom_life",
            grade = 9,
            themeNumber = 2,
            title = "Classroom Life",
            turkishTitle = "Sınıf Yaşamı",
            cefrLevel = HighSchoolCefrLevel.B1_1,
            emoji = "🎒",
            description = "Sınıf içi kurallar, grup çalışmaları, ders araç gereçleri ve etkileşim kalıpları",
            words = grade9Theme2Words
        ),
        HighSchoolTheme(
            id = "g9_theme_3_personal_life",
            grade = 9,
            themeNumber = 3,
            title = "Personal Life: Physical Appearance & Personality",
            turkishTitle = "Kişisel Yaşam: Fiziksel Görünüş ve Kişilik",
            cefrLevel = HighSchoolCefrLevel.B1_1,
            emoji = "👤",
            description = "Dış görünüş betimlemeleri, karakter ve kişilik özellikleri, duygular ve ilgi alanları",
            words = grade9Theme3Words
        ),
        HighSchoolTheme(
            id = "g9_theme_4_family_life",
            grade = 9,
            themeNumber = 4,
            title = "Family Life",
            turkishTitle = "Aile Yaşamı",
            cefrLevel = HighSchoolCefrLevel.B1_1,
            emoji = "👨‍👩‍👧‍👦",
            description = "Aile bireyleri, ev içi sorumluluklar, aile bağları ve gelenekler",
            words = grade9Theme4Words
        ),
        HighSchoolTheme(
            id = "g9_theme_5_house_neighbourhood",
            grade = 9,
            themeNumber = 5,
            title = "Life in the House & Neighbourhood",
            turkishTitle = "Ev ve Mahalle Yaşamı",
            cefrLevel = HighSchoolCefrLevel.B1_1,
            emoji = "🏡",
            description = "Evdeki odalar ve eşyalar, komşuluk ilişkileri, mahalledeki mekanlar ve çevre",
            words = grade9Theme5Words
        ),
        HighSchoolTheme(
            id = "g9_theme_6_city_country",
            grade = 9,
            themeNumber = 6,
            title = "Life in the City & Country",
            turkishTitle = "Şehir ve Ülke Yaşamı",
            cefrLevel = HighSchoolCefrLevel.B1_1,
            emoji = "🏙️",
            description = "Şehir ve köy yaşamı karşılaştırmaları, ulaşım, sosyal mekanlar ve yaşam tarzları",
            words = grade9Theme6Words
        ),
        HighSchoolTheme(
            id = "g9_theme_7_world_nature",
            grade = 9,
            themeNumber = 7,
            title = "Life in the World & Nature",
            turkishTitle = "Dünya ve Doğa Yaşamı",
            cefrLevel = HighSchoolCefrLevel.B1_1,
            emoji = "🌍",
            description = "Doğal güzellikler, coğrafi özellikler, yabani yaşam ve çevre koruma bilinci",
            words = grade9Theme7Words
        ),
        HighSchoolTheme(
            id = "g9_theme_8_universe_future",
            grade = 9,
            themeNumber = 8,
            title = "Life in the Universe & Future",
            turkishTitle = "Evren ve Gelecekte Yaşam",
            cefrLevel = HighSchoolCefrLevel.B1_1,
            emoji = "🚀",
            description = "Uzay araştırmaları, gezegenler, geleceğin teknolojileri ve gelecek tahminleri",
            words = grade9Theme8Words
        )
    )

    // =========================================================================
    // 10. SINIF (Maarif Modeli - B1.2 Seviyesi - 8 Tema)
    // =========================================================================
    val grade10Theme1Words: List<VocabWord> = listOf(
        VocabWord("anxiety", "kaygı / endişe", "noun", "Doing breathing exercises can significantly reduce exam anxiety and calm your nerves.", "😰"),
        VocabWord("anxious", "endişeli / kaygılı", "adjective", "He felt very anxious before delivering his project speech to the whole school.", "😟"),
        VocabWord("art club", "resim / sanat kulübü", "noun", "We practice drawing, oil painting, and sketch techniques every Thursday in the art club.", "🎨"),
        VocabWord("badminton", "badminton", "noun", "We played a fast-paced match with rackets and a light shuttlecock on the badminton court.", "🏸"),
        VocabWord("basketball court", "basketbol sahası", "noun", "The coach gathered the team on the indoor basketball court to practice shooting hoops.", "🏀"),
        VocabWord("boarding school", "yatılı okul", "noun", "He stayed in a dormitory at a boarding school because his parents lived far away.", "🏫"),
        VocabWord("canteen", "kantin / yemekhane", "noun", "Students eat their hot lunch and buy healthy snacks in the school canteen.", "🥪"),
        VocabWord("chess club", "satranç kulübü", "noun", "Students practice thinking moves ahead and checkmating opponents in the chess club.", "♟️"),
        VocabWord("classwork", "sınıf içi çalışma / ders içi etkinlik", "noun", "Please open your notebooks and finish the daily classwork written on the whiteboard.", "📝"),
        VocabWord("coding club", "kodlama / yazılım kulübü", "noun", "My sister joined the coding club to build websites and create mobile apps.", "💻"),
        VocabWord("courtyard", "avlu", "noun", "Hundreds of pupils run and chat in the paved school courtyard during recess.", "🏛️"),
        VocabWord("diploma", "diploma", "noun", "She framed her high school diploma and hung it proudly on her wall.", "📜"),
        VocabWord("educational system", "eğitim sistemi", "noun", "The national educational system determines the core curriculum and age requirements.", "🏫"),
        VocabWord("extracurricular activity", "müfredat dışı / ders dışı etkinlik", "noun", "Playing in the orchestra is a great extracurricular activity after regular lessons.", "🎭"),
        VocabWord("food technology room", "yemek teknolojisi / mutfak atölyesi odası", "noun", "We put on white aprons and learned how to bake bread in the food technology room.", "🍳"),
        VocabWord("graduate", "mezun olmak", "verb", "He worked hard for years and will finally graduate with honors from university.", "🎓"),
        VocabWord("gymnastics", "jimnastik", "noun", "She practices floor routines, cartwheels, and balance beam jumps in gymnastics.", "🤸"),
        VocabWord("laboratory work", "laboratuvar çalışması", "noun", "Doing hands-on laboratory work helps students understand biology and chemistry much better.", "🔬"),
        VocabWord("literature", "edebiyat", "noun", "In our literature lesson, we analysed a famous dramatic poem by Shakespeare.", "📚"),
        VocabWord("literature club", "edebiyat kulübü", "noun", "Members of the literature club read novels every month and discuss character motives.", "📖"),
        VocabWord("locker room", "soyunma odası", "noun", "Students put on their sports trainers inside the locker room before PE class.", "🚪"),
        VocabWord("lower secondary school", "ortaokul", "noun", "In Turkey, lower secondary school covers four years of education right after primary school.", "🎒"),
        VocabWord("nursery", "kreş / anaokulu", "noun", "Children usually attend nursery before they are old enough to begin primary school.", "🧸"),
        VocabWord("PE (physical education)", "beden eğitimi", "noun", "During the PE lesson, students run, stretch, and play competitive sports.", "⚽"),
        VocabWord("perfectionist", "mükemmeliyetçi", "noun", "A perfectionist is never satisfied with average results and wants everything to be flawless.", "🔍"),
        VocabWord("photography", "fotoğrafçılık", "noun", "She used a digital SLR camera to learn lighting and composition in photography.", "📷"),
        VocabWord("prayer room", "mescit / ibadethane", "noun", "There is a quiet prayer room on the ground floor for students and staff.", "🕌"),
        VocabWord("presentation", "sunum", "noun", "Sarah made an impressive slide presentation about renewable energy in front of the class.", "📊"),
        VocabWord("primary school", "ilkokul", "noun", "Children learn basic reading, writing, and arithmetic at primary school.", "✏️"),
        VocabWord("private school", "özel okul", "noun", "A private school is funded by tuition fees paid by parents rather than the state.", "🏢"),
        VocabWord("qualification", "yeterlilik / nitelik / diploma-sertifika", "noun", "You need an official teaching qualification before you can work in a state school.", "📑"),
        VocabWord("quiz", "kısa sınav / quiz", "noun", "Our teacher gave us a quick five-question quiz to check our vocabulary knowledge.", "📋"),
        VocabWord("Religion and morals (RE)", "Din Kültürü ve Ahlak Bilgisi", "noun", "Religion and morals teaches students about ethical values, empathy, and respect.", "🕊️"),
        VocabWord("rugby", "ragbi", "noun", "In rugby, two teams run, pass an oval ball backwards, and tackle each other to score points.", "🏉"),
        VocabWord("sculpture", "heykel / heykeltıraşlık", "noun", "He shaped wet clay with his hands to create a beautiful animal sculpture.", "🗿"),
        VocabWord("secondary education", "ortaöğretim", "noun", "Secondary education prepares teenagers for higher education and future careers.", "🎓"),
        VocabWord("spelling bee club", "kelime heceleme kulübü", "noun", "Students practice spelling challenging English words in the spelling bee club.", "🐝"),
        VocabWord("staffroom", "öğretmenler odası", "noun", "Teachers meet, prepare lesson plans, and grade exam papers in the quiet staffroom.", "☕"),
        VocabWord("succeed", "başarmak", "verb", "If you study regularly and manage your time, you will succeed in your final exams.", "🏆"),
        VocabWord("tennis court", "tenis kortu", "noun", "The players hit the yellow ball back and forth with rackets on the red clay tennis court.", "🎾"),
        VocabWord("time management", "zaman yönetimi", "noun", "Effective time management helps students finish their homework without unnecessary stress.", "⏰"),
        VocabWord("upper secondary school", "lise", "noun", "After completing lower secondary education, students move on to upper secondary school.", "🏫"),
        VocabWord("volleyball", "voleybol", "noun", "In volleyball, two teams hit a ball over a high net using only their hands and arms.", "🏐"),
        VocabWord("volunteering club", "gönüllülük kulübü", "noun", "Students who want to help clean the local park joined the school volunteering club.", "🤝"),
        VocabWord("year group", "yaş grubu / aynı dönem öğrencileri", "noun", "All tenth-grade students belong to the same year group at our high school.", "👥")
    )

    val grade10Theme2Words: List<VocabWord> = listOf(
        VocabWord("access", "erişmek / ulaşmak", "verb", "Students can access digital library resources using their school accounts.", "🌐"),
        VocabWord("analyse", "analiz etmek / incelemek", "verb", "Scientists carefully analyse the test data to discover new patterns.", "🔬"),
        VocabWord("artificial intelligence (AI)", "yapay zekâ", "noun", "Tools powered by artificial intelligence can generate human-like text.", "🤖"),
        VocabWord("brainstorming", "beyin fırtınası", "noun", "The team started a lively brainstorming session to generate project topics.", "💡"),
        VocabWord("click", "tıklamak", "verb", "Double-click the blue folder icon on the desktop to view your assignments.", "🖱️"),
        VocabWord("computer", "bilgisayar", "noun", "Every student has an individual computer in our school technology lab.", "💻"),
        VocabWord("conclude", "sonuca varmak / karara bağlamak", "verb", "After testing all samples, researchers were able to conclude their study.", "📋"),
        VocabWord("connection", "bağlantı / ilişki", "noun", "There is a direct connection between daily practice and exam success.", "🔗"),
        VocabWord("define", "tanımlamak", "verb", "Can you define this complex academic term in your own words?", "📖"),
        VocabWord("delete", "silmek", "verb", "Be careful not to delete your final presentation file by accident.", "🗑️"),
        VocabWord("file", "dosya", "noun", "Save your project file in the shared classroom directory.", "📁"),
        VocabWord("homepage", "ana sayfa", "noun", "Click the school logo at the top to return to the website homepage.", "🏠"),
        VocabWord("interactive activity", "etkileşimli etkinlik", "noun", "Our teacher organized a fun interactive activity on the smart board.", "👥"),
        VocabWord("keyboard", "klavye", "noun", "He bought an ergonomic keyboard to type his essays faster.", "⌨️"),
        VocabWord("log in", "giriş yapmak", "phrasal verb", "You need your username and password to log in to the student portal.", "🔑"),
        VocabWord("log out", "çıkış yapmak", "phrasal verb", "Always log out of your account when you finish working on a public PC.", "🚪"),
        VocabWord("mind mapping", "zihin haritalama", "noun", "Using mind mapping with colored branches helps organize complex thoughts.", "🗺️"),
        VocabWord("note-taking", "not alma", "noun", "Effective note-taking during lectures improves your memory and understanding.", "📝"),
        VocabWord("PC", "kişisel bilgisayar", "noun", "A desktop PC in the library is available for all students to use.", "🖥️"),
        VocabWord("repetition", "tekrar / yineleme", "noun", "Regular repetition of new words helps transfer them to long-term memory.", "🔁"),
        VocabWord("role-play", "rol yapma / canlandırma", "noun", "In English class, we performed a role-play as a doctor and a patient.", "🎭"),
        VocabWord("self-assessment", "öz değerlendirme", "noun", "Completing a self-assessment checklist helps learners see their progress.", "✅"),
        VocabWord("summarise", "özetlemek", "verb", "Please summarise the main arguments of the article in three sentences.", "📄"),
        VocabWord("switch off", "kapatmak (cihazı)", "phrasal verb", "Remember to switch off all classroom screens before leaving school.", "🔌"),
        VocabWord("switch on", "açmak (cihazı)", "phrasal verb", "Press the power button on the monitor to switch on the display.", "⚡"),
        VocabWord("upload", "yüklemek (internete)", "verb", "Please upload your homework assignment before the midnight deadline.", "📤"),
        VocabWord("visualise", "gözünde canlandırmak / hayal etmek", "verb", "Close your eyes and visualise yourself giving a confident speech.", "🧠")
    )

    val grade10Theme3Words: List<VocabWord> = listOf(
        VocabWord("acne", "akne / sivilce", "noun", "Young teenagers often develop facial acne due to hormonal changes.", "🔴"),
        VocabWord("allergy", "alerji", "noun", "She has a pollen allergy that causes sneezing every springtime.", "🤧"),
        VocabWord("allergic reaction", "alerjik reaksiyon / tepki", "noun", "Touching the plant triggered a mild allergic reaction on his skin.", "⚠️"),
        VocabWord("ambitious", "hırslı / azimli", "adjective", "She is an ambitious student determined to study medical science.", "🚀"),
        VocabWord("backache", "sırt / bel ağrısı", "noun", "Lifting heavy weights incorrectly can cause persistent backache.", "🩹"),
        VocabWord("belt", "kemer", "noun", "He fastened a brown leather belt around his trousers.", "🥋"),
        VocabWord("breathe", "nefes almak", "verb", "Take a deep breath and breathe calmly through your nose.", "🫁"),
        VocabWord("bow tie", "papyon", "noun", "He wore a smart silk bow tie with his formal evening tuxedo.", "🤵"),
        VocabWord("bracelet", "bileklik / bilezik", "noun", "She wore an engraved silver bracelet around her wrist.", "📿"),
        VocabWord("cap", "kasket / siperlikli şapka", "noun", "He wore a baseball cap to shield his eyes from bright sunlight.", "🧢"),
        VocabWord("checked", "kareli / ekose", "adjective", "His flannel shirt has a classic red and black checked pattern.", "🏁"),
        VocabWord("chickenpox", "suçiçeği", "noun", "Chickenpox causes itchy red spots and mild fever in children.", "🤒"),
        VocabWord("chin", "çene", "noun", "He rubbed his chin thoughtfully while solving the math problem.", "🧔"),
        VocabWord("classy", "şık / kaliteli / elit", "adjective", "The restaurant has a classy ambiance with tasteful decorations.", "✨"),
        VocabWord("cold", "soğuk / üşütme", "noun", "Drinking hot herbal tea helps soothe symptoms of a winter cold.", "❄️"),
        VocabWord("compassionate", "merhametli / şefkatli", "adjective", "A compassionate volunteer helps sick patients feel comforted.", "❤️"),
        VocabWord("cotton", "pamuk / pamuklu", "noun", "Natural cotton garments are breathable and gentle on sensitive skin.", "👕"),
        VocabWord("cough", "öksürük", "noun", "He drank cough syrup to quiet his dry nighttime cough.", "😷"),
        VocabWord("courageous", "cesur / yürekli", "adjective", "The courageous firefighter rescued the trapped family from the blaze.", "🦁"),
        VocabWord("COVID", "koronavirüs / COVID", "noun", "Wearing masks in crowded places reduced the transmission of COVID.", "🦠"),
        VocabWord("denim", "kot / kot kumaşı", "noun", "Durable blue denim is widely used to manufacture jackets and jeans.", "👖"),
        VocabWord("diabetes", "şeker hastalığı / diyabet", "noun", "Patients with diabetes need to track their blood glucose regularly.", "💉"),
        VocabWord("digital detox", "dijital detoks", "noun", "A weekend digital detox helps you reconnect with family and nature.", "📵"),
        VocabWord("earache", "kulak ağrısı", "noun", "An infection after swimming can cause a sharp and painful earache.", "👂"),
        VocabWord("earrings", "küpe", "noun", "She wore pearl earrings that matched her evening dress.", "💎"),
        VocabWord("emergency", "acil durum", "noun", "Dial the emergency hotline immediately if someone loses consciousness.", "🚨"),
        VocabWord("empathy", "empati", "noun", "Demonstrating genuine empathy strengthens friendships and understanding.", "🤝"),
        VocabWord("eyebrow", "kaş", "noun", "He raised an eyebrow in curiosity when he heard the strange sound.", "🤨"),
        VocabWord("eyelash", "kirpik", "noun", "A tiny eyelash fell into her eye, causing mild irritation.", "👁️"),
        VocabWord("feel dizzy", "başı dönmek", "verb", "Standing up too quickly under the hot sun can make you feel dizzy.", "💫"),
        VocabWord("fever", "yüksek ateş", "noun", "A thermometer showed that she had a high fever of thirty-nine degrees.", "🌡️"),
        VocabWord("flu", "grip", "noun", "Seasonal flu often causes muscle aches, chills, and fatigue.", "🛌"),
        VocabWord("floral", "çiçek desenli / çiçekli", "adjective", "She wore a colorful floral dress decorated with sunflower prints.", "🌸"),
        VocabWord("forehead", "alın", "noun", "The mother placed her palm on the child's forehead to check for fever.", "💆"),
        VocabWord("glove", "eldiven", "noun", "Wear a thick waterproof glove on each hand when building a snowman.", "🧤"),
        VocabWord("global citizenship", "dünya vatandaşlığı", "noun", "Global citizenship encourages caring for human rights and our planet.", "🌍"),
        VocabWord("hairband", "saç bandı / taç", "noun", "She held her long hair back with a flexible velvet hairband.", "🎀"),
        VocabWord("happiness", "mutluluk", "noun", "Spending quality time with loved ones brings profound inner happiness.", "😊"),
        VocabWord("handbag", "el çantası", "noun", "She kept her wallet, phone, and lip balm inside her leather handbag.", "👜"),
        VocabWord("hat", "şapka", "noun", "A wide-brimmed straw hat provides shade on sunny summer days.", "👒"),
        VocabWord("headache", "baş ağrısı", "noun", "Staring at computer screens for hours without breaks leads to a headache.", "🤕"),
        VocabWord("headscarf", "başörtüsü", "noun", "She draped an elegant silk headscarf neatly over her head.", "🧕"),
        VocabWord("leather", "deri", "noun", "Handcrafted leather jackets look stylish and last for decades.", "👞"),
        VocabWord("lips", "dudaklar", "noun", "Apply moisturizing lip balm to prevent dry and chapped lips in winter.", "👄"),
        VocabWord("malaria", "sıtma", "noun", "Malaria is a mosquito-borne disease common in tropical climates.", "🦟"),
        VocabWord("measles", "kızamık", "noun", "Childhood vaccination effectively prevents severe outbreaks of measles.", "🔴"),
        VocabWord("necklace", "kolye", "noun", "Her grandmother gave her a golden necklace with an emerald pendant.", "📿"),
        VocabWord("neat", "derli toplu / düzenli", "adjective", "Her school notebooks are always neat, orderly, and beautifully written.", "✨"),
        VocabWord("painful", "ağrılı / acı verici", "adjective", "A sprained ankle can be quite painful when putting weight on it.", "⚡"),
        VocabWord("painkiller", "ağrı kesici", "noun", "The doctor prescribed a mild painkiller to relieve post-surgery pain.", "💊"),
        VocabWord("patterned", "desenli", "adjective", "She chose a patterned carpet with geometric motifs for the room.", "🎨"),
        VocabWord("plain", "sade / desensiz", "adjective", "He likes wearing plain crew-neck shirts with no graphics or logos.", "⚪"),
        VocabWord("ring", "yüzük", "noun", "He wore a silver signet ring on his right hand.", "💍"),
        VocabWord("rucksack", "sırt çantası", "noun", "Pack your camping gear and sleeping bag securely inside the rucksack.", "🎒"),
        VocabWord("scarf", "atkı / eşarp", "noun", "Wrap a warm wool scarf around your neck to stay cozy in the wind.", "🧣"),
        VocabWord("self-care", "öz bakım / kendine iyi bakma", "noun", "Regular sleep, good nutrition, and exercise are vital forms of self-care.", "🧘"),
        VocabWord("smart casual", "şık günlük (yarı resmi giyim)", "adjective", "The conference dress code is smart casual, combining comfort and polish.", "👔"),
        VocabWord("social connection", "sosyal bağ / sosyal ilişki", "noun", "Maintaining a close social connection with friends boosts emotional health.", "🤝"),
        VocabWord("sore throat", "boğaz ağrısı", "noun", "Drinking warm herbal tea with honey helps soothe an irritated sore throat.", "🍵"),
        VocabWord("stomach ache", "karın / mide ağrısı", "noun", "Eating too many sour green plums gave him an acute stomach ache.", "🤢"),
        VocabWord("striped", "çizgili", "adjective", "A zebra is easily identified by its black and white striped body.", "🦓"),
        VocabWord("stylish", "tarz / şık", "adjective", "She always looks stylish in her minimalist outfits and tasteful shoes.", "👠"),
        VocabWord("sustainability", "sürdürülebilirlik", "noun", "Environmental sustainability requires reducing plastic and conserving water.", "♻️"),
        VocabWord("tie", "kravat", "noun", "He tied a neat Windsor knot in his striped silk tie before the interview.", "👔"),
        VocabWord("tongue", "dil (organ)", "noun", "The doctor asked the patient to stick out his tongue for examination.", "👅"),
        VocabWord("toothache", "diş ağrısı", "noun", "An untreated cavity will inevitably cause a throbbing toothache.", "🦷"),
        VocabWord("trendy", "son moda / popüler", "adjective", "Oversized jackets are very trendy among high school students this year.", "🕶️"),
        VocabWord("vintage", "nostaljik / eski döneme ait", "adjective", "He collects vintage vinyl records and retro denim jackets from the 80s.", "📻"),
        VocabWord("vomit", "kusmak", "verb", "Food poisoning may cause nausea and make you vomit repeatedly.", "🤮"),
        VocabWord("watch", "kol saati", "noun", "He glanced at his waterproof sports watch to check his running pace.", "⌚"),
        VocabWord("well-dressed", "iyi giyimli / şık giyinmiş", "adjective", "The delegates were well-dressed in tailored suits and polished shoes.", "🕴️")
    )

    val grade10Theme4Words: List<VocabWord> = listOf(
        VocabWord("archery", "okçuluk", "noun", "She hit the center bullseye during her competitive archery practice.", "🏹"),
        VocabWord("attached house", "bitişik nizam ev", "noun", "Living in an attached house means you share side walls with neighbors.", "🏘️"),
        VocabWord("commute", "ev-iş arası gidip gelmek", "verb", "Thousands of suburban commuters commute by rapid transit each day.", "🚆"),
        VocabWord("cycling", "bisiklet sporu / bisiklete binme", "noun", "Road cycling along coastal lanes improves cardiovascular stamina.", "🚴"),
        VocabWord("distant relative", "uzak akraba", "noun", "A distant relative from Australia visited our family last summer.", "👨‍👩‍👦"),
        VocabWord("extreme sports", "ekstrem sporlar / doğa sporları", "noun", "Bungee jumping and skydiving are high-adrenaline extreme sports.", "🪂"),
        VocabWord("farmhouse", "çiftlik evi", "noun", "The farmer lives in a rustic stone farmhouse surrounded by orchards.", "🏡"),
        VocabWord("hiking", "doğa yürüyüşü", "noun", "We packed hiking boots and water canteens for a scenic mountain walk.", "🥾"),
        VocabWord("horror films", "korku filmleri", "noun", "Horror films feature eerie music, haunted houses, and jump scares.", "👻"),
        VocabWord("houseboat", "yüzen ev / konut tekne", "noun", "They converted a historic barge into a cozy floating houseboat on the river.", "🚤"),
        VocabWord("hut", "kulübe", "noun", "The forest ranger took shelter inside a small wooden hut during the thunderstorm.", "🛖"),
        VocabWord("igloo", "iglo (eskimo kar evi)", "noun", "An igloo built from compacted snow blocks stays surprisingly warm inside.", "🧊"),
        VocabWord("immediate family", "çekirdek aile (birinci derece)", "noun", "Our immediate family includes only parents, brothers, and sisters.", "👨‍👩‍👧‍👦"),
        VocabWord("jogging", "tempolu hafif koşu", "noun", "Morning jogging in the local park keeps your heart healthy and energized.", "🏃"),
        VocabWord("nuclear family", "çekirdek aile", "noun", "A nuclear family typically consists of two parents and their children.", "🏠"),
        VocabWord("playing badminton", "badminton oynama", "noun", "Playing badminton in the backyard is our favorite summer pastime.", "🏸"),
        VocabWord("rafting", "rafting", "noun", "Wearing helmets and life vests is required when whitewater rafting down river rapids.", "🚣"),
        VocabWord("ride a horse", "ata binmek", "verb", "Children learn to saddle and ride a horse at the equestrian ranch.", "🐎"),
        VocabWord("romantic comedies", "romantik komedi filmleri", "noun", "We love watching humorous romantic comedies with happy endings.", "🍿"),
        VocabWord("running", "koşu", "noun", "She laces up her lightweight sneakers for endurance running on the track.", "👟"),
        VocabWord("set the table", "masayı hazırlamak / kurmak", "verb", "Please set the table with plates, napkins, and cutlery before dinner.", "🍽️"),
        VocabWord("sibling", "kardeş", "noun", "Having an older sibling means you always have someone to seek advice from.", "🤝"),
        VocabWord("sitcoms", "durum komedisi dizileri (sitcom)", "noun", "Classic 90s sitcoms make audiences laugh with memorable recurring characters.", "📺"),
        VocabWord("skiing", "kayak sporu", "noun", "Alpine skiing down fresh powdery snow slopes is a thrilling winter pursuit.", "⛷️"),
        VocabWord("snowboarding", "snowboard (kar tahtası)", "noun", "He practiced carving turns on his new snowboarding deck in the halfpipe.", "🏂"),
        VocabWord("surfing", "sörf yapma", "noun", "Riding high ocean waves on a board requires balance, making surfing exhilarating.", "🏄"),
        VocabWord("swimming", "yüzme", "noun", "Doing fifty laps of freestyle swimming in the pool builds full-body strength.", "🏊"),
        VocabWord("thrillers", "gerilim filmleri", "noun", "Fast-paced psychological thrillers keep viewers guessing until the very end.", "⚡"),
        VocabWord("treehouse", "ağaç ev", "noun", "The children built a wooden treehouse among the sturdy branches of the oak tree.", "🌳"),
        VocabWord("trekking", "uzun dağ / doğa yürüyüşü", "noun", "They organized a week-long trekking adventure across rugged alpine terrain.", "🧗"),
        VocabWord("do the dusting", "toz almak", "verb", "Use a soft microfiber cloth to do the dusting on wooden bookshelves.", "🧹"),
        VocabWord("do household chores", "ev işlerini yapmak", "verb", "Everyone in our home shares tasks to do household chores cooperatively.", "🧺"),
        VocabWord("do the ironing", "ütü yapmak", "verb", "He sets up the board to do the ironing for his dress shirts every Sunday.", "👔"),
        VocabWord("do the laundry", "çamaşır yıkamak", "verb", "We load the washing machine and do the laundry twice a week.", "🧼")
    )

    val grade10Theme5Words: List<VocabWord> = listOf(
        VocabWord("advice", "tavsiye / öğüt", "noun", "The experienced doctor gave her valuable advice on maintaining healthy blood pressure.", "💡"),
        VocabWord("aeroplane", "uçak", "noun", "We boarded the modern aeroplane to fly across Europe in just two hours.", "✈️"),
        VocabWord("affordable", "bütçeye uygun / hesaplı", "adjective", "Finding an affordable apartment close to the city center is important for students.", "🏷️"),
        VocabWord("attend", "katılmak", "verb", "Thousands of international educators will attend the annual education conference.", "🎟️"),
        VocabWord("bandage", "sargı bezi / bandaj", "noun", "The paramedic wrapped a clean elastic bandage around his injured ankle.", "🩹"),
        VocabWord("bike", "bisiklet", "noun", "Riding a bike to work is a healthy, carbon-free way to navigate the neighborhood.", "🚲"),
        VocabWord("blood pressure", "tansiyon / kan basıncı", "noun", "The nurse used a digital monitor to measure the patient's blood pressure.", "🩺"),
        VocabWord("browse", "bakınmak / göz gezdirmek", "verb", "She loves to browse through local bookshops and boutiques on weekend afternoons.", "🛍️"),
        VocabWord("café", "kafe", "noun", "We sat on the terrace of a cozy neighborhood café to sip warm hot chocolate.", "☕"),
        VocabWord("check-up", "genel sağlık taraması / check-up", "noun", "Scheduling an annual medical check-up helps detect health problems early.", "📋"),
        VocabWord("chill out", "kafa dinlemek / rahatlamak", "verb", "After finishing their exams, the teenagers decided to chill out at the park.", "🛋️"),
        VocabWord("city", "şehir", "noun", "Living in a vibrant modern city provides access to museums, libraries, and theatres.", "🏙️"),
        VocabWord("convenient", "elverişli / pratik / zahmetsiz", "adjective", "Online banking is extremely convenient because you can pay bills anytime.", "👌"),
        VocabWord("delay", "gecikme / erteleme", "noun", "Dense morning fog caused a severe flight delay at the international airport.", "⏳"),
        VocabWord("e-scooter", "elektrikli scooter", "noun", "Commuters often ride an e-scooter along designated urban bike paths.", "🛴"),
        VocabWord("eco-friendly", "çevre dostu", "adjective", "Switching to reusable canvas bags and solar panels is very eco-friendly.", "🌱"),
        VocabWord("efficient", "verimli / etkili çalışan", "adjective", "The new automated metro system is an efficient way to transport thousands daily.", "⚡"),
        VocabWord("facility", "tesis / imkân", "noun", "The university opened a modern athletic facility equipped with Olympic pools.", "🏢"),
        VocabWord("ferry", "vapur / feribot", "noun", "We boarded the scenic passenger ferry to cross the Bosphorus strait at sunset.", "⛴️"),
        VocabWord("first-aid kit", "ilk yardım çantası", "noun", "Keep a fully stocked first-aid kit in your car with antiseptic wipes and bandages.", "🧰"),
        VocabWord("fitness", "zindelik / kondisyon", "noun", "Regular aerobic training and balanced nutrition promote lifelong physical fitness.", "💪"),
        VocabWord("gym", "spor salonu", "noun", "He works out at the local gym three times a week to lift weights and stay fit.", "🏋️"),
        VocabWord("hospital", "hastane", "noun", "The emergency team rushed the injured cyclist to the nearest central hospital.", "🏥"),
        VocabWord("join", "katılmak / üye olmak", "verb", "She decided to join the community volunteer group to help clean city parks.", "🤝"),
        VocabWord("lorry", "kamyon", "noun", "A heavy transport lorry hauled commercial freight containers along the motorway.", "🚛"),
        VocabWord("medicine", "ilaç", "noun", "Take this prescribed pain relief medicine twice a day after meals.", "💊"),
        VocabWord("motorbike", "motosiklet", "noun", "Always wear a protective helmet when riding a high-speed motorbike on highways.", "🏍️"),
        VocabWord("neighbourhood", "mahalle / semt / komşuluk", "noun", "Our quiet neighbourhood has tree-lined streets, local bakeries, and friendly neighbours.", "🏘️"),
        VocabWord("on foot", "yaya olarak / yürüyerek", "adverb", "Reaching the public library on foot takes less than five minutes from my house.", "🚶"),
        VocabWord("pharmacy", "eczane", "noun", "The neighborhood pharmacy stays open twenty-four hours for urgent prescriptions.", "⚕️"),
        VocabWord("pharmacist", "eczacı", "noun", "The licensed pharmacist explained the correct dosage instructions for the antibiotics.", "🧑‍⚕️"),
        VocabWord("Pilates", "plates", "noun", "Practicing Pilates helps improve core abdominal strength and bodily flexibility.", "🧘"),
        VocabWord("polluting", "çevreyi kirleten", "adjective", "Old diesel vehicles produce polluting emissions that harm urban air quality.", "🏭"),
        VocabWord("popcorn", "patlamış mısır", "noun", "Moviegoers bought a jumbo tub of warm buttery popcorn before the film began.", "🍿"),
        VocabWord("prone", "yatkın / meyilli", "adjective", "Young children and elderly citizens are especially prone to catching winter flu.", "⚠️"),
        VocabWord("public transport", "toplu taşıma", "noun", "Using reliable public transport helps reduce traffic congestion and air pollution.", "🚌"),
        VocabWord("reliable", "güvenilir", "adjective", "A reliable commuter train runs punctually on schedule every single morning.", "🛡️"),
        VocabWord("ship", "gemi", "noun", "The massive cargo ship carried thousands of colorful shipping containers overseas.", "🚢"),
        VocabWord("snack", "atıştırmalık", "noun", "A handful of raw almonds makes an energetic, nutritious afternoon snack.", "🍎"),
        VocabWord("sports club", "spor kulübü", "noun", "Our youth sports club organizes weekly football tournaments and swimming sessions.", "⚽"),
        VocabWord("surf the Net", "internette gezinmek", "verb", "Students often surf the Net on their tablets to research social science topics.", "🌐"),
        VocabWord("the Underground", "metro (Londra metrosu)", "noun", "Taking the Underground is the fastest way to get across central London.", "🚇"),
        VocabWord("time-consuming", "zaman alan / vakit kaybettiren", "adjective", "Washing piles of dishes by hand is very time-consuming compared to using a machine.", "⌛"),
        VocabWord("time-saving", "zaman kazandıran", "adjective", "Booking train tickets via mobile apps is an exceptional time-saving convenience.", "⏱️"),
        VocabWord("tournament", "turnuva", "noun", "The school tennis tournament attracted skilled players from eight neighboring districts.", "🏆"),
        VocabWord("tram", "tramvay", "noun", "An electric tram glides along steel street rails through the historic downtown area.", "🚋"),
        VocabWord("transport", "ulaşım / taşımacılık", "noun", "Modern urban transport networks combine light rail, electric buses, and ferries.", "🚏"),
        VocabWord("uncomfortable", "rahatsız / konforsuz", "adjective", "The stiff wooden chairs in the waiting lounge were quite uncomfortable to sit on.", "😣"),
        VocabWord("unsafe", "güvensiz / tehlikeli", "adjective", "Walking alone through unlit industrial areas late at night is completely unsafe.", "🚨"),
        VocabWord("vitamin", "vitamin", "noun", "Citrus fruits are rich in vitamin C, which boosts immune defense against illnesses.", "🍊")
    )

    val grade10Theme6Words: List<VocabWord> = listOf(
        VocabWord("Africa", "Afrika", "noun", "Africa is the second largest continent on Earth, rich in biodiversity and cultural history.", "🌍"),
        VocabWord("Antarctica", "Antarktika", "noun", "Antarctica is the icy, frozen continent surrounding the South Pole.", "🧊"),
        VocabWord("Argentinian", "Arjantinli / Arjantin'e ait", "adjective", "The Argentinian tango and grilled asado are world-renowned cultural traditions.", "🇦🇷"),
        VocabWord("Asia", "Asya", "noun", "Asia is the largest and most populous continent in the world.", "🌏"),
        VocabWord("Australia", "Avustralya", "noun", "Australia is both a continent and a country surrounded by the Indian and Pacific Oceans.", "🦘"),
        VocabWord("baked", "fırında pişmiş", "adjective", "We enjoyed warm baked potatoes topped with garlic butter and herbs.", "🥔"),
        VocabWord("be surrounded", "çevrili olmak / etrafı sarılmış olmak", "verb", "The tranquil Mediterranean island is completely surrounded by crystal-clear waters.", "🏝️"),
        VocabWord("Belgian", "Belçikalı / Belçika'ya ait", "adjective", "Belgian waffles and handcrafted chocolates are famous across the globe.", "🇧🇪"),
        VocabWord("Brazilian", "Brezilyalı / Brezilya'ya ait", "adjective", "The Brazilian carnival in Rio de Janeiro attracts millions of tourists every year.", "🇧🇷"),
        VocabWord("cashier", "kasiyer", "noun", "The polite cashier scanned our items and asked if we needed a shopping bag.", "🧾"),
        VocabWord("cereal", "kahvaltılık gevrek / tahıl", "noun", "She pours cold almond milk over a bowl of crunchy wholegrain cereal every morning.", "🥣"),
        VocabWord("chopsticks", "yemek çubukları (Uzak Doğu)", "noun", "Using bamboo chopsticks to eat noodle soup requires steady finger coordination.", "🥢"),
        VocabWord("croissant", "kruvasan", "noun", "He ordered a buttery French croissant and a fresh espresso for breakfast.", "🥐"),
        VocabWord("Czech", "Çek / Çekya'ya ait", "adjective", "Prague is known for its stunning Czech architecture and historic Charles Bridge.", "🇨🇿"),
        VocabWord("dairy-free", "süt ve süt ürünü içermeyen", "adjective", "She drinks dairy-free oat milk because she is lactose intolerant.", "🥛"),
        VocabWord("Danish", "Danimarkalı / Danimarka'ya ait", "adjective", "The Danish pastry was filled with sweet custard and topped with glaze.", "🇩🇰"),
        VocabWord("delicious", "lezzetli", "adjective", "The chef prepared a delicious seafood risotto with saffron and parmesan.", "😋"),
        VocabWord("dessert", "tatlı", "noun", "After finishing our meal, we ordered tiramisu for dessert.", "🍰"),
        VocabWord("discount", "indirim", "noun", "The department store offered a twenty percent discount on winter clothing.", "🏷️"),
        VocabWord("Dutch", "Hollandalı / Hollanda'ya ait", "adjective", "The Dutch landscape is celebrated for colorful tulip fields and historic windmills.", "🇳🇱"),
        VocabWord("Egyptian", "Mısırlı / Mısır'a ait", "adjective", "The Egyptian pyramids of Giza are among the most famous wonders of the ancient world.", "🇪🇬"),
        VocabWord("Europe", "Avrupa", "noun", "Europe consists of diverse nations with rich historical and artistic heritage.", "🏰"),
        VocabWord("Finnish", "Finlandiyalı / Fin", "adjective", "The Finnish education system and traditional saunas are respected worldwide.", "🇫🇮"),
        VocabWord("French fries", "patates kızartması", "noun", "Golden French fries served with sea salt and mayonnaise make a popular side dish.", "🍟"),
        VocabWord("fried", "kızartılmış (yağda)", "adjective", "Crispy fried calamari rings are served with fresh lemon wedges.", "🍳"),
        VocabWord("gluten-free", "glütensiz", "adjective", "People with celiac disease must strictly consume gluten-free foods.", "🌾"),
        VocabWord("grilled", "ızgara yapılmış", "adjective", "We had aromatic grilled vegetables and chicken skewers at the barbecue.", "🥩"),
        VocabWord("halal", "helal", "adjective", "Halal food is prepared in strict accordance with Islamic dietary standards.", "🌙"),
        VocabWord("home-made", "ev yapımı", "adjective", "Nothing beats the comforting taste of home-made chicken noodle soup.", "🍲"),
        VocabWord("Hungarian", "Macar / Macaristan'a ait", "adjective", "Hungarian goulash is a hearty stew seasoned with rich red paprika.", "🇭🇺"),
        VocabWord("main course", "ana yemek", "noun", "For the main course, guests were served roasted salmon with asparagus.", "🍽️"),
        VocabWord("North America", "Kuzey Amerika", "noun", "North America encompasses Canada, the United States, and Mexico.", "🌎"),
        VocabWord("pasta", "makarna", "noun", "Authentic Italian pasta should always be cooked al dente.", "🍝"),
        VocabWord("Polish", "Polonyalı / Polonya'ya ait", "adjective", "Traditional Polish pierogi dumplings are filled with potatoes, cheese, or minced meat.", "🇵🇱"),
        VocabWord("Portuguese", "Portekizli / Portekiz'e ait", "adjective", "The famous Portuguese custard tarts, known as Pastéis de Nata, are served warm.", "🇵🇹"),
        VocabWord("receipt", "fiş / makbuz", "noun", "Keep your store receipt in case you want to exchange the shirt.", "🧾"),
        VocabWord("savoury", "tuzlu / iştah açıcı lezzetli", "adjective", "Cheese puffs, salted crackers, and spiced olives are delicious savoury snacks.", "🥨"),
        VocabWord("shelf", "raf", "noun", "The grocer stacked jars of strawberry jam on the top shelf.", "🪵"),
        VocabWord("shop", "alışveriş yapmak", "verb", "On Saturday mornings, we like to shop for fresh fruits at the organic bazaar.", "🛍️"),
        VocabWord("South America", "Güney Amerika", "noun", "South America is home to the Amazon rainforest and the Andes mountain range.", "🌄"),
        VocabWord("starter", "başlangıç yemeği / meze", "noun", "We shared a platter of garlic bruschetta as a light starter before dinner.", "🥗"),
        VocabWord("steak", "biftek", "noun", "He ordered a medium-rare sirloin steak served with peppercorn sauce.", "🥩"),
        VocabWord("sugar-free", "şekersiz", "adjective", "She chooses sugar-free chewing gum to protect her dental health.", "🍬"),
        VocabWord("Swedish", "İsveçli / İsveç'e ait", "adjective", "Traditional Swedish meatballs are served with lingonberry jam and creamy gravy.", "🇸🇪"),
        VocabWord("Swiss", "İsviçreli / İsviçre'ye ait", "adjective", "Swiss cheese with iconic holes and fine alpine milk chocolate are world-famous.", "🇨🇭"),
        VocabWord("trolley", "alışveriş arabası", "noun", "He pushed a heavy shopping trolley through the supermarket aisles.", "🛒"),
        VocabWord("vegan", "vegan", "noun", "A vegan lifestyle avoids all animal-derived foods and products.", "🥑"),
        VocabWord("vegetarian", "vejetaryen", "noun", "A vegetarian diet excludes meat and fish while including grains and produce.", "🥗")
    )

    val grade10Theme7Words: List<VocabWord> = listOf(
        VocabWord("be environmentally conscious", "çevreye duyarlı olmak", "verb", "To protect the planet, families should be environmentally conscious in their everyday routines.", "🌱"),
        VocabWord("carbon footprint", "karbon ayak izi", "noun", "Using public transit and bicycles helps reduce an individual's personal carbon footprint.", "👣"),
        VocabWord("climate change", "iklim değişikliği", "noun", "Rising ocean temperatures and extreme weather events are clear signals of global climate change.", "🌡️"),
        VocabWord("deforestation", "ormansızlaşma", "noun", "Uncontrolled deforestation destroys tropical rainforests and accelerates soil erosion.", "🪓"),
        VocabWord("energy crisis", "enerji krizi", "noun", "Surging fuel costs and fossil fuel shortages triggered an unprecedented global energy crisis.", "⚡"),
        VocabWord("environmental problem", "çevre sorunu", "noun", "Air and marine pollution poses a critical environmental problem that demands international action.", "⚠️"),
        VocabWord("flood", "sel / su baskını", "noun", "Heavy monsoon rains caused a devastating flood that submerged low-lying villages.", "🌊"),
        VocabWord("freshwater", "tatlı su", "noun", "Rivers, lakes, and natural glaciers provide essential freshwater for human survival.", "💧"),
        VocabWord("geothermal energy", "jeotermal enerji", "noun", "Iceland utilizes subterranean volcanic heat to generate clean, renewable geothermal energy.", "♨️"),
        VocabWord("global warming", "küresel ısınma", "noun", "Melting polar glaciers are direct consequences of human-induced global warming.", "☀️"),
        VocabWord("greenhouse gas", "sera gazı", "noun", "Carbon dioxide is a major greenhouse gas that traps solar heat within the atmosphere.", "💨"),
        VocabWord("groundwater", "yer altı suyu", "noun", "Deep agricultural wells draw crucial groundwater from underground aquifers.", "🚰"),
        VocabWord("habitat destruction", "yaşam alanı tahribatı", "noun", "Urban expansion and logging cause widespread habitat destruction for endangered species.", "🚜"),
        VocabWord("industrialisation", "sanayileşme", "noun", "The rapid pace of industrialisation transformed agricultural towns into manufacturing centers.", "🏭"),
        VocabWord("landslide", "heyelan / toprak kayması", "noun", "Days of torrential rainfall triggered a dangerous landslide that blocked the mountain highway.", "⛰️"),
        VocabWord("limit", "sınırlandırmak / kısıtlamak", "verb", "Nations must strictly limit toxic carbon emissions to achieve ecological targets.", "🛑"),
        VocabWord("loss of biodiversity", "biyoçeşitlilik kaybı", "noun", "The extinction of animal species results in an irreplaceable loss of biodiversity.", "🦤"),
        VocabWord("non-renewable resource", "yenilenemez kaynak", "noun", "Coal and crude oil are a non-renewable resource that will eventually be depleted.", "🛢️"),
        VocabWord("overpopulation", "aşırı nüfus", "noun", "Rapid overpopulation puts immense strain on municipal freshwater and food supplies.", "👥"),
        VocabWord("poverty", "yoksulluk / fakirlik", "noun", "Eradicating extreme poverty requires improving access to quality education and healthcare.", "🏚️"),
        VocabWord("raise awareness", "farkındalık yaratmak", "verb", "The youth coalition organized seminars to raise awareness about ocean plastic pollution.", "📢"),
        VocabWord("reduce consumption", "tüketimi azaltmak", "verb", "Citizens can conserve natural resources when they actively reduce consumption of single-use goods.", "📉"),
        VocabWord("renewable resource", "yenilenebilir kaynak", "noun", "Solar radiation and wind currents are classified as a clean renewable resource.", "♻️"),
        VocabWord("reuse", "yeniden kullanmak", "verb", "Wash and reuse glass jars instead of discarding them in landfill bins.", "🔄"),
        VocabWord("soil pollution", "toprak kirliliği", "noun", "Excessive chemical pesticides and toxic waste dumping cause extensive soil pollution.", "🏜️"),
        VocabWord("solar energy", "güneş enerjisi", "noun", "Rooftop photovoltaic panels capture sunlight to generate affordable solar energy.", "☀️"),
        VocabWord("take precautions", "önlem almak", "verb", "Coastal communities must take precautions against severe hurricanes and storm surges.", "🛡️"),
        VocabWord("urbanisation", "kentleşme / şehirleşme", "noun", "Rapid urbanisation has led to expanding skylines and denser metropolitan housing.", "🏙️"),
        VocabWord("use energy efficiently", "enerjiyi verimli kullanmak", "verb", "Switching to LED lighting and smart thermostats helps families use energy efficiently.", "💡"),
        VocabWord("water shortage", "su kıtlığı", "noun", "Prolonged summer droughts left regional reservoirs depleted, triggering an acute water shortage.", "🚰"),
        VocabWord("wind energy", "rüzgar enerjisi", "noun", "Tall white wind turbines rotating on coastal hills produce sustainable wind energy.", "🌬️")
    )

    val grade10Theme8Words: List<VocabWord> = listOf(
        VocabWord("asteroid", "asteroit / gök taşı", "noun", "A massive rocky asteroid orbits the Sun between the paths of Mars and Jupiter.", "☄️"),
        VocabWord("astronaut", "astronot", "noun", "An experienced astronaut conducts experiments inside the International Space Station.", "👨‍🚀"),
        VocabWord("atmosphere", "atmosfer", "noun", "The Earth's dense atmosphere protects living organisms from hazardous solar radiation.", "🌍"),
        VocabWord("celestial", "gökyüzüne / göğe ait", "adjective", "Astronomers study celestial bodies such as comets, nebulae, and distant stars.", "✨"),
        VocabWord("collect data", "veri toplamak", "verb", "Scientific planetary probes collect data about atmospheric pressure and temperature.", "📊"),
        VocabWord("comet", "kuyruklu yıldız", "noun", "A frozen comet vaporizes as it nears the Sun, displaying a brilliant glowing tail.", "🌠"),
        VocabWord("conduct experiments", "deneyler yapmak / yürütmek", "verb", "Biologists conduct experiments in microgravity to investigate plant cell division.", "🔬"),
        VocabWord("creature", "yaratık / canlı varlık", "noun", "Science fiction novels imagine strange extraterrestrial creatures living on distant exoplanets.", "👾"),
        VocabWord("Earth", "Dünya", "noun", "Earth is the third planet from the Sun and the only known haven for life.", "🌐"),
        VocabWord("galaxy", "galaksi / gök ada", "noun", "The Andromeda galaxy contains over one trillion luminous stars.", "🌌"),
        VocabWord("go on a spacewalk", "uzay yürüyüşüne çıkmak", "verb", "Two flight engineers will go on a spacewalk to replace the exterior communications antenna.", "🧑‍🚀"),
        VocabWord("Jupiter", "Jüpiter", "noun", "Jupiter is the largest gas giant in our solar system, famous for its Great Red Spot.", "🪐"),
        VocabWord("land", "iniş yapmak / karaya ayak basmak", "verb", "The automated lunar module prepared to land gently on the dusty Moon surface.", "🛬"),
        VocabWord("launch", "fırlatmak (uzaya roket vb.)", "verb", "Space agencies will launch an unmanned scientific satellite into polar orbit tomorrow.", "🚀"),
        VocabWord("Mars", "Mars", "noun", "Rovers traverse the iron-rich red sands of Mars to search for signs of ancient water.", "🔴"),
        VocabWord("Mercury", "Merkür", "noun", "Mercury is the smallest planet and closest to the scorching heat of the Sun.", "☀️"),
        VocabWord("meteor", "meteor / akan yıldız", "noun", "A bright meteor streaked across the dark night sky before disintegrating.", "💫"),
        VocabWord("Milky Way", "Samanyolu Galaksisi", "noun", "Our solar system resides within one of the spiral arms of the Milky Way galaxy.", "🌌"),
        VocabWord("mysterious", "gizemli", "adjective", "The mysterious radio signals detected from deep space baffled the astrophysicists.", "❓"),
        VocabWord("Neptune", "Neptün", "noun", "Neptune is the eighth and farthest major planet, known for its deep azure atmosphere.", "🔵"),
        VocabWord("orbit", "yörünge", "noun", "The telecommunications satellite stays in a stable geostationary orbit around the planet.", "🛰️"),
        VocabWord("rare", "nadir / ender", "adjective", "Observing a total solar eclipse from your hometown is a rare celestial occurrence.", "💎"),
        VocabWord("revolve", "dönmek / etrafında dolanmak", "verb", "The inner rocky planets revolve around the Sun at higher orbital speeds.", "🔄"),
        VocabWord("robot", "robot", "noun", "An autonomous exploration robot analyzed the chemical composition of Martian soil.", "🤖"),
        VocabWord("rocket", "roket", "noun", "A powerful multi-stage rocket burned liquid propellant to escape Earth's gravity.", "🚀"),
        VocabWord("satellite", "uydu (yapay veya doğal)", "noun", "The Moon is Earth's only natural satellite, while thousands of artificial satellites orbit above.", "🛰️"),
        VocabWord("Saturn", "Satürn", "noun", "Saturn is instantly recognizable due to its vast, magnificent rings of ice and rock.", "🪐"),
        VocabWord("solar system", "güneş sistemi", "noun", "Our solar system formed approximately 4.6 billion years ago from a cosmic gas cloud.", "☀️"),
        VocabWord("space capsule", "uzay kapsülü", "noun", "The crew boarded the pressurized space capsule before initiating countdown procedures.", "🛸"),
        VocabWord("space colony", "uzay kolonisi", "noun", "Visionary engineers draft designs for a self-sustaining human space colony on Mars.", "🏙️"),
        VocabWord("space mission", "uzay görevi", "noun", "The international space mission successfully mapped deep subterranean ice deposits.", "🚩"),
        VocabWord("space shuttle", "uzay mekiği", "noun", "The retired space shuttle carried heavy telescope components into low orbit.", "🚀"),
        VocabWord("space travel", "uzay yolculuğu", "noun", "Advances in propulsion systems will make commercial space travel more accessible.", "🌌"),
        VocabWord("spacecraft", "uzay aracı", "noun", "The robotic spacecraft traveled millions of kilometers to photograph Jupiter's icy moons.", "🛸"),
        VocabWord("take off", "havalanmak / yerden ayrılmak", "verb", "We watched the towering rocket take off from the coastal launchpad amidst smoke and flame.", "🛫"),
        VocabWord("telescope", "teleskop", "noun", "Looking through a powerful James Webb space telescope reveals primeval galaxies.", "🔭"),
        VocabWord("tiny", "minik / ufacık", "adjective", "Cosmic dust grains are tiny particles floating silently across interstellar space.", "▫️"),
        VocabWord("universe", "evren", "noun", "The observable universe spans billions of light-years filled with billions of galaxies.", "🌠"),
        VocabWord("unknown", "bilinmeyen", "adjective", "Astronomers detected an unknown celestial object drifting into the outer solar system.", "❓"),
        VocabWord("Uranus", "Uranüs", "noun", "Uranus is an ice giant that rotates uniquely on its side along a pale cyan path.", "🪐"),
        VocabWord("Venus", "Venüs", "noun", "Venus has an intensely hot surface caused by an extreme atmospheric greenhouse effect.", "🟡"),
        VocabWord("weird", "tuhaf / garip", "adjective", "The strange, pulsating radio wave emitted by the neutron star seemed completely weird.", "👽")
    )

    val grade10Themes: List<HighSchoolTheme> = listOf(
        HighSchoolTheme(
            id = "g10_theme_1_school_education",
            grade = 10,
            themeNumber = 1,
            title = "School Life & Education",
            turkishTitle = "Okul Yaşamı ve Eğitim",
            cefrLevel = HighSchoolCefrLevel.B1_2,
            emoji = "🎓",
            description = "Eğitim sistemleri, okul hayatı, sınavlar, akademik disiplinler ve meslek hedefleri",
            words = grade10Theme1Words
        ),
        HighSchoolTheme(
            id = "g10_theme_2_classroom_learning",
            grade = 10,
            themeNumber = 2,
            title = "Classroom Life & Learning",
            turkishTitle = "Sınıf Yaşamı ve Öğrenme",
            cefrLevel = HighSchoolCefrLevel.B1_2,
            emoji = "📚",
            description = "Öğrenme stilleri, sınıf projeleri, bilimsel düşünme ve etkileşimli çalışmalar",
            words = grade10Theme2Words
        ),
        HighSchoolTheme(
            id = "g10_theme_3_personal_wellbeing",
            grade = 10,
            themeNumber = 3,
            title = "Personal Life & Well-Being",
            turkishTitle = "Kişisel Yaşam ve İyi Oluş",
            cefrLevel = HighSchoolCefrLevel.B1_2,
            emoji = "🧘",
            description = "Fiziksel ve zihinsel sağlık, sağlıklı yaşam alışkanlıkları, beslenme ve stres yönetimi",
            words = grade10Theme3Words
        ),
        HighSchoolTheme(
            id = "g10_theme_4_family_home",
            grade = 10,
            themeNumber = 4,
            title = "Family Life & Home",
            turkishTitle = "Aile Yaşamı ve Ev",
            cefrLevel = HighSchoolCefrLevel.B1_2,
            emoji = "🏠",
            description = "Aile dinamikleri, ev hayatı, kuşaklar arası iletişim ve ortak yaşam sorumlulukları",
            words = grade10Theme4Words
        ),
        HighSchoolTheme(
            id = "g10_theme_5_social_life",
            grade = 10,
            themeNumber = 5,
            title = "Life in the Neighbourhood & City & Social Life",
            turkishTitle = "Mahalle, Şehir ve Sosyal Yaşam",
            cefrLevel = HighSchoolCefrLevel.B1_2,
            emoji = "🏙️",
            description = "Şehir kültürü, sosyal etkinlikler, topluluk projeleri ve kentsel yaşam deneyimleri",
            words = grade10Theme5Words
        ),
        HighSchoolTheme(
            id = "g10_theme_6_world_culture",
            grade = 10,
            themeNumber = 6,
            title = "Life in the World and Culture",
            turkishTitle = "Dünyada Yaşam ve Kültür",
            cefrLevel = HighSchoolCefrLevel.B1_2,
            emoji = "🌐",
            description = "Farklı kültürler, gelenek ve görenekler, festivaller, sanat ve kültürel çeşitlilik",
            words = grade10Theme6Words
        ),
        HighSchoolTheme(
            id = "g10_theme_7_nature_global",
            grade = 10,
            themeNumber = 7,
            title = "Life in Nature & Global Problems",
            turkishTitle = "Doğada Yaşam ve Küresel Sorunlar",
            cefrLevel = HighSchoolCefrLevel.B1_2,
            emoji = "🌿",
            description = "İklim değişikliği, küresel ısınma, çevre kirliliği, biyoçeşitlilik ve sürdürülebilirlik",
            words = grade10Theme7Words
        ),
        HighSchoolTheme(
            id = "g10_theme_8_universe_future",
            grade = 10,
            themeNumber = 8,
            title = "Life in the Universe & Future",
            turkishTitle = "Evren ve Gelecekte Yaşam",
            cefrLevel = HighSchoolCefrLevel.B1_2,
            emoji = "🪐",
            description = "Yapay zeka, uzay kolonizasyonu, geleceğin meslekleri ve bilimsel inovasyonlar",
            words = grade10Theme8Words
        )
    )

    // =========================================================================
    // 11. SINIF (Maarif Modeli - B1.3 Seviyesi - 8 Tema & YDS / YKS Test Modülü)
    // =========================================================================
    // Note: The existing 400 academic YDS words and comprehensive tests are linked to these 8 themes.
    val grade11Themes: List<HighSchoolTheme> = listOf(
        HighSchoolTheme(
            id = "g11_theme_1_school_education",
            grade = 11,
            themeNumber = 1,
            title = "School Life & Education",
            turkishTitle = "Okul Yaşamı ve Eğitim",
            cefrLevel = HighSchoolCefrLevel.B1_3,
            emoji = "🏫",
            description = "İleri akademik eğitim kavramları, YKS & YDS stratejileri ve başarı hedefleri",
            words = Grade12AndYdsCurriculum.theme1Words,
            customTestsCount = 11
        ),
        HighSchoolTheme(
            id = "g11_theme_2_classroom_learning",
            grade = 11,
            themeNumber = 2,
            title = "Classroom Life & Learning",
            turkishTitle = "Sınıf Yaşamı ve Öğrenme",
            cefrLevel = HighSchoolCefrLevel.B1_3,
            emoji = "📝",
            description = "Eleştirel düşünme, ileri dil edinim teknikleri, analiz ve araştırma becerileri",
            words = Grade12AndYdsCurriculum.theme2Words,
            customTestsCount = 10
        ),
        HighSchoolTheme(
            id = "g11_theme_3_personal_wellbeing",
            grade = 11,
            themeNumber = 3,
            title = "Personal Life & Well-Being",
            turkishTitle = "Kişisel Yaşam ve İyi Oluş",
            cefrLevel = HighSchoolCefrLevel.B1_3,
            emoji = "💪",
            description = "Kişisel gelişim, dayanıklılık (resilience), ruh ve beden sağlığı, tıp ve beslenme",
            words = Grade12AndYdsCurriculum.theme3Words,
            customTestsCount = 10
        ),
        HighSchoolTheme(
            id = "g11_theme_4_family_home",
            grade = 11,
            themeNumber = 4,
            title = "Family Life & Home",
            turkishTitle = "Aile Yaşamı ve Ev",
            cefrLevel = HighSchoolCefrLevel.B1_3,
            emoji = "🏡",
            description = "Sosyal bağlar, tarihsel kökenler, aile mirası ve nesiller arası aktarım",
            words = Grade12AndYdsCurriculum.theme4Words,
            customTestsCount = 10
        ),
        HighSchoolTheme(
            id = "g11_theme_5_social_life",
            grade = 11,
            themeNumber = 5,
            title = "Life in the Neighbourhood & City & Social Life",
            turkishTitle = "Mahalle, Şehir ve Sosyal Yaşam",
            cefrLevel = HighSchoolCefrLevel.B1_3,
            emoji = "🏙️",
            description = "Kültürel turizm, toplumsal refah, kamu hizmetleri ve sivil toplum katılımı",
            words = Grade12AndYdsCurriculum.theme5Words,
            customTestsCount = 10
        ),
        HighSchoolTheme(
            id = "g11_theme_6_world_culture",
            grade = 11,
            themeNumber = 6,
            title = "Life in the World and Culture",
            turkishTitle = "Dünyada Yaşam ve Kültür",
            cefrLevel = HighSchoolCefrLevel.B1_3,
            emoji = "🎭",
            description = "Dünya edebiyatı, felsefe, sanat akımları, kültürel miras ve küresel değerler",
            words = Grade12AndYdsCurriculum.theme6Words,
            customTestsCount = 10
        ),
        HighSchoolTheme(
            id = "g11_theme_7_nature_global",
            grade = 11,
            themeNumber = 7,
            title = "Life in Nature & Global Problems",
            turkishTitle = "Doğada Yaşam ve Küresel Sorunlar",
            cefrLevel = HighSchoolCefrLevel.B1_3,
            emoji = "🌍",
            description = "Ekolojik krizler, küresel göçler, insan hakları, uluslararası dayanışma ve adalet",
            words = Grade12AndYdsCurriculum.theme7Words,
            customTestsCount = 10
        ),
        HighSchoolTheme(
            id = "g11_theme_8_universe_future",
            grade = 11,
            themeNumber = 8,
            title = "Life in the Universe & Future",
            turkishTitle = "Evren ve Gelecekte Yaşam",
            cefrLevel = HighSchoolCefrLevel.B1_3,
            emoji = "🔬",
            description = "Bilimsel keşifler, robotik, yapay zeka etiği, astrofizik ve insanlığın geleceği",
            words = Grade12AndYdsCurriculum.theme8Words,
            customTestsCount = 10
        )
    )

    // =========================================================================
    // 12. SINIF (Klasik Müfredat - B2.1 Seviyesi - 10 Ünite / Tema)
    // =========================================================================
    val grade12Theme1Words: List<VocabWord> = listOf(
        // Words template for Theme 1: Music
    )
    val grade12Theme2Words: List<VocabWord> = listOf(
        // Words template for Theme 2: Friendship
    )
    val grade12Theme3Words: List<VocabWord> = listOf(
        // Words template for Theme 3: Human Rights
    )
    val grade12Theme4Words: List<VocabWord> = listOf(
        // Words template for Theme 4: Coming Soon
    )
    val grade12Theme5Words: List<VocabWord> = listOf(
        // Words template for Theme 5: Psychology
    )
    val grade12Theme6Words: List<VocabWord> = listOf(
        // Words template for Theme 6: Favors
    )
    val grade12Theme7Words: List<VocabWord> = listOf(
        // Words template for Theme 7: News Stories
    )
    val grade12Theme8Words: List<VocabWord> = listOf(
        // Words template for Theme 8: Alternative Energy
    )
    val grade12Theme9Words: List<VocabWord> = listOf(
        // Words template for Theme 9: Technology
    )
    val grade12Theme10Words: List<VocabWord> = listOf(
        // Words template for Theme 10: Manners
    )

    val grade12Themes: List<HighSchoolTheme> = listOf(
        HighSchoolTheme(
            id = "g12_theme_1_music",
            grade = 12,
            themeNumber = 1,
            title = "Music",
            turkishTitle = "Müzik",
            cefrLevel = HighSchoolCefrLevel.B2_1,
            emoji = "🎵",
            description = "Müzik türleri, enstrümanlar, ritim, duygusal etkiler ve dünya müzik kültürleri",
            words = grade12Theme1Words
        ),
        HighSchoolTheme(
            id = "g12_theme_2_friendship",
            grade = 12,
            themeNumber = 2,
            title = "Friendship",
            turkishTitle = "Arkadaşlık",
            cefrLevel = HighSchoolCefrLevel.B2_1,
            emoji = "🤝",
            description = "Dostluk bağları, sadakat, güven, empati ve sosyal ilişkilerde iletişim",
            words = grade12Theme2Words
        ),
        HighSchoolTheme(
            id = "g12_theme_3_human_rights",
            grade = 12,
            themeNumber = 3,
            title = "Human Rights",
            turkishTitle = "İnsan Hakları",
            cefrLevel = HighSchoolCefrLevel.B2_1,
            emoji = "⚖️",
            description = "Temel hak ve özgürlükler, adalet, eşitlik, ayrımcılıkla mücadele ve evrensel bildirgeler",
            words = grade12Theme3Words
        ),
        HighSchoolTheme(
            id = "g12_theme_4_coming_soon",
            grade = 12,
            themeNumber = 4,
            title = "Coming Soon",
            turkishTitle = "Yakında / Gelecek Planları",
            cefrLevel = HighSchoolCefrLevel.B2_1,
            emoji = "⏳",
            description = "Gelecek planlaması, kariyer vizyonu, üniversite hazırlığı ve beklenen gelişmeler",
            words = grade12Theme4Words
        ),
        HighSchoolTheme(
            id = "g12_theme_5_psychology",
            grade = 12,
            themeNumber = 5,
            title = "Psychology",
            turkishTitle = "Psikoloji",
            cefrLevel = HighSchoolCefrLevel.B2_1,
            emoji = "🧠",
            description = "İnsan davranışı, bilişsel süreçler, algı, motivasyon ve duygusal zeka",
            words = grade12Theme5Words
        ),
        HighSchoolTheme(
            id = "g12_theme_6_favors",
            grade = 12,
            themeNumber = 6,
            title = "Favors",
            turkishTitle = "İyilikler / Yardımlaşma",
            cefrLevel = HighSchoolCefrLevel.B2_1,
            emoji = "🤲",
            description = "Yardımlaşma, gönüllülük, nezaket, fedakarlık ve sosyal sorumluluk projeleri",
            words = grade12Theme6Words
        ),
        HighSchoolTheme(
            id = "g12_theme_7_news_stories",
            grade = 12,
            themeNumber = 7,
            title = "News Stories",
            turkishTitle = "Haber Hikayeleri",
            cefrLevel = HighSchoolCefrLevel.B2_1,
            emoji = "📰",
            description = "Medya okuryazarlığı, güncel haberler, röportajlar, manşetler ve basın etiği",
            words = grade12Theme7Words
        ),
        HighSchoolTheme(
            id = "g12_theme_8_alternative_energy",
            grade = 12,
            themeNumber = 8,
            title = "Alternative Energy",
            turkishTitle = "Alternatif Enerji",
            cefrLevel = HighSchoolCefrLevel.B2_1,
            emoji = "⚡",
            description = "Yenilenebilir enerji kaynakları, güneş ve rüzgar enerjisi, sürdürülebilirlik ve karbon ayak izi",
            words = grade12Theme8Words
        ),
        HighSchoolTheme(
            id = "g12_theme_9_technology",
            grade = 12,
            themeNumber = 9,
            title = "Technology",
            turkishTitle = "Teknoloji",
            cefrLevel = HighSchoolCefrLevel.B2_1,
            emoji = "💻",
            description = "Bilişim çağı, otomasyon, siber güvenlik, dijital dönüşüm ve inovasyon",
            words = grade12Theme9Words
        ),
        HighSchoolTheme(
            id = "g12_theme_10_manners",
            grade = 12,
            themeNumber = 10,
            title = "Manners",
            turkishTitle = "Görgü Kuralları",
            cefrLevel = HighSchoolCefrLevel.B2_1,
            emoji = "🎩",
            description = "Sosyal nezaket kuralları, etiket, saygı, dijital görgü kuralları (netiquette) ve iletişim incelikleri",
            words = grade12Theme10Words
        )
    )

    // =========================================================================
    // GRADE 12 DEDICATED EXAM MODULES (YKS-DİL Çıkmış Sorular & Özgün Denemeler)
    // =========================================================================
    val grade12ExamUnits: List<EnglishUnit> = listOf(
        YksPastExamsRepository.createPastExamUnit(gradeId = 12),
        EnglishUnit(
            id = "g12_tests_unit",
            grade = 12,
            unitNumber = 12,
            book = 1,
            title = "Özgün Sınav Denemeleri",
            turkishTitle = "YKS-DİL & YDS Sınav Testleri (Test 1-60)",
            emoji = "📝",
            description = "Cloze test, cümle tamamlama, okuma parçaları, diyalog, çeviri ve kelime testleri (60 Test, 906 Soru)",
            words = Grade12AndYdsCurriculum.theme1Words.take(10)
        )
    )

    // =========================================================================
    // QUERY & REPOSITORY METHODS
    // =========================================================================
    fun getThemesForGrade(gradeId: Int): List<HighSchoolTheme> {
        return when (gradeId) {
            9 -> grade9Themes
            10 -> grade10Themes
            11 -> grade11Themes
            12 -> grade12Themes
            else -> emptyList()
        }
    }

    fun getTheme(gradeId: Int, themeNumber: Int): HighSchoolTheme? {
        return getThemesForGrade(gradeId).find { it.themeNumber == themeNumber }
    }

    fun getUnitsForGrade(gradeId: Int): List<EnglishUnit> {
        return when (gradeId) {
            9 -> grade9Themes.map { it.toEnglishUnit() }
            10 -> grade10Themes.map { it.toEnglishUnit() }
            11 -> grade11Themes.map { it.toEnglishUnit() }
            12 -> grade12Themes.map { it.toEnglishUnit() } + grade12ExamUnits
            else -> emptyList()
        }
    }

    fun getAllHighSchoolUnits(): List<EnglishUnit> {
        return getUnitsForGrade(9) +
               getUnitsForGrade(10) +
               getUnitsForGrade(11) +
               getUnitsForGrade(12)
    }

    fun getCefrLevelForGrade(gradeId: Int): HighSchoolCefrLevel {
        return when (gradeId) {
            9 -> HighSchoolCefrLevel.B1_1
            10 -> HighSchoolCefrLevel.B1_2
            11 -> HighSchoolCefrLevel.B1_3
            12 -> HighSchoolCefrLevel.B2_1
            else -> HighSchoolCefrLevel.B1_1
        }
    }

    /**
     * Provides curated sample vocabulary for previewing game engines (Vocab Quiz,
     * Match Pairs, Inline Chooser) before the final word list is loaded.
     */
    fun getSampleWordsForTheme(gradeId: Int, themeNumber: Int): List<VocabWord> {
        val existingWords = getTheme(gradeId, themeNumber)?.words
        if (!existingWords.isNullOrEmpty()) return existingWords

        return when (gradeId) {
            9 -> when (themeNumber) {
                1 -> listOf(
                    VocabWord("timetable", "ders programı", "noun", "Check your timetable before packing your backpack.", "📅"),
                    VocabWord("assignment", "ödev / görev", "noun", "We have a science assignment due next Monday.", "📝"),
                    VocabWord("classmate", "sınıf arkadaşı", "noun", "She asked her classmate for the lecture notes.", "🤝"),
                    VocabWord("curriculum", "öğretim programı / müfredat", "noun", "The national curriculum includes foreign languages.", "📚"),
                    VocabWord("attendance", "devam / yoklama", "noun", "Regular attendance is required to pass the grade.", "📋"),
                    VocabWord("campus", "kampüs / okul yerleşkesi", "noun", "Our campus has a large library and sports hall.", "🏫"),
                    VocabWord("lecture", "ders / konferans", "noun", "The history lecture was very inspiring today.", "🎙️"),
                    VocabWord("extracurricular", "müfredat dışı / ders dışı", "adjective", "He participates in extracurricular clubs like chess.", "♟️")
                )
                2 -> listOf(
                    VocabWord("presentation", "sunum", "noun", "Each team gave a five-minute presentation.", "📊"),
                    VocabWord("whiteboard", "yazı tahtası", "noun", "The teacher wrote the formula on the whiteboard.", "🖊️"),
                    VocabWord("discussion", "tartışma / fikir alışverişi", "noun", "We had a lively discussion about renewable energy.", "💬"),
                    VocabWord("feedback", "geri bildirim", "noun", "Constructive feedback helps students improve faster.", "💡"),
                    VocabWord("collaborate", "iş birliği yapmak", "verb", "Students collaborate on group projects.", "👥"),
                    VocabWord("notebook", "ders defteri", "noun", "Keep your biology notes organized in your notebook.", "📓"),
                    VocabWord("experiment", "deney", "noun", "Wear safety goggles during the chemistry experiment.", "🧪"),
                    VocabWord("active participation", "etkin katılım", "noun", "Active participation increases lesson retention.", "🙋")
                )
                3 -> listOf(
                    VocabWord("appearance", "dış görünüş", "noun", "Personality matters far more than physical appearance.", "✨"),
                    VocabWord("personality", "kişilik / karakter", "noun", "Her warm personality made everyone feel welcome.", "🌟"),
                    VocabWord("confident", "özgüvenli", "adjective", "A confident speaker engages the audience easily.", "💪"),
                    VocabWord("generous", "cömert / eli açık", "adjective", "He was generous with both his time and knowledge.", "🎁"),
                    VocabWord("reliable", "güvenilir", "adjective", "A reliable teammate always finishes their part on time.", "🤝"),
                    VocabWord("ambitious", "hırslı / azimli", "adjective", "She is ambitious about studying aerospace engineering.", "🚀"),
                    VocabWord("empathetic", "empatik / anlayışlı", "adjective", "Empathetic listeners understand others' feelings.", "❤️"),
                    VocabWord("punctual", "dakik", "adjective", "Being punctual shows respect for everyone's schedule.", "⏰")
                )
                4 -> listOf(
                    VocabWord("household", "ev halkı / hane", "noun", "Household chores should be shared equally.", "🏠"),
                    VocabWord("sibling", "kardeş", "noun", "She gets along well with her younger sibling.", "👧"),
                    VocabWord("relative", "akraba", "noun", "All our relatives gather together on holidays.", "👨‍👩‍👧‍👦"),
                    VocabWord("generation", "nesil / kuşak", "noun", "Stories are passed down from generation to generation.", "📜"),
                    VocabWord("bond", "bağ / yakın ilişki", "noun", "Family traditions strengthen our emotional bond.", "🔗"),
                    VocabWord("responsibility", "sorumluluk", "noun", "Taking care of a pet teaches children responsibility.", "🐾"),
                    VocabWord("supportive", "destekleyici", "adjective", "Her parents are supportive of her musical dreams.", "🌈"),
                    VocabWord("upbringing", "yetiştirilme tarzı", "noun", "A caring upbringing builds strong self-esteem.", "🌱")
                )
                else -> listOf(
                    VocabWord("environment", "çevre / ortam", "noun", "Protecting the environment is our shared duty.", "🌍"),
                    VocabWord("community", "topluluk / mahalle", "noun", "Our local community organized a clean-up drive.", "🏘️"),
                    VocabWord("biodiversity", "biyoçeşitlilik", "noun", "Rainforests are rich in animal biodiversity.", "🦜"),
                    VocabWord("sustainable", "sürdürülebilir", "adjective", "We need sustainable solutions for future generations.", "♻️"),
                    VocabWord("innovation", "yenilik / inovasyon", "noun", "Technological innovation shapes modern life.", "💡"),
                    VocabWord("exploration", "keşif / araştırma", "noun", "Space exploration helps us understand our universe.", "🔭"),
                    VocabWord("transportation", "ulaşım", "noun", "Public transportation reduces traffic congestion.", "🚆"),
                    VocabWord("conservation", "koruma / muhafaza", "noun", "Wildlife conservation preserves endangered species.", "🦏")
                )
            }
            10 -> when (themeNumber) {
                1 -> listOf(
                    VocabWord("scholarship", "burs", "noun", "She was awarded a full scholarship to study abroad.", "🎓"),
                    VocabWord("achievement", "başarı / kazanım", "noun", "Winning the tournament was an outstanding achievement.", "🏆"),
                    VocabWord("semester", "dönem / yarıyıl", "noun", "Our final exams will take place at the end of the semester.", "📆"),
                    VocabWord("syllabus", "ders izlencesi / planı", "noun", "The syllabus outlines reading materials and grading criteria.", "📄"),
                    VocabWord("academic", "akademik", "adjective", "She has made impressive academic progress this year.", "📘"),
                    VocabWord("higher education", "yükseköğrenim", "noun", "Many students aspire to continue in higher education.", "🏛️"),
                    VocabWord("discipline", "disiplin / alan", "noun", "Consistent self-discipline leads to mastery.", "🎯"),
                    VocabWord("qualification", "nitelik / yeterlilik", "noun", "Foreign language fluency is an essential qualification.", "📜")
                )
                else -> listOf(
                    VocabWord("well-being", "esenlik / iyi oluş", "noun", "Adequate sleep is fundamental to physical well-being.", "🧘"),
                    VocabWord("mindfulness", "bilinçli farkındalık", "noun", "Practicing mindfulness reduces daily stress.", "🌸"),
                    VocabWord("resilience", "psikolojik dayanıklılık", "noun", "Resilience helps individuals recover from setbacks.", "🛡️"),
                    VocabWord("multicultural", "çok kültürlü", "adjective", "The festival celebrated our city's multicultural heritage.", "🌐"),
                    VocabWord("climate change", "iklim değişikliği", "noun", "Global actions are urgent to combat climate change.", "🌡️"),
                    VocabWord("renewable", "yenilenebilir", "adjective", "Solar and wind are key renewable energy sources.", "☀️"),
                    VocabWord("colonization", "kolonileşme", "noun", "Scientists debate the future colonization of Mars.", "🪐"),
                    VocabWord("biotechnology", "biyoteknoloji", "noun", "Biotechnology creates disease-resistant crop varieties.", "🧬")
                )
            }
            12 -> when (themeNumber) {
                1 -> listOf(
                    VocabWord("melody", "ezgi / melodi", "noun", "The soothing melody filled the auditorium.", "🎵"),
                    VocabWord("rhythm", "ritim", "noun", "Traditional dances are driven by a fast rhythm.", "🥁"),
                    VocabWord("harmony", "ahenk / harmoni", "noun", "Vocal harmony requires close team listening.", "🎶"),
                    VocabWord("composer", "besteci", "noun", "The composer wrote his first symphony in Vienna.", "🎼"),
                    VocabWord("acoustic", "akustik", "adjective", "He performed an intimate acoustic version of the song.", "🎸"),
                    VocabWord("orchestra", "orkestra", "noun", "The philharmonic orchestra gave a standing ovation performance.", "🎻"),
                    VocabWord("rehearsal", "prova", "noun", "The choir practiced for hours during the dress rehearsal.", "🎤"),
                    VocabWord("tempo", "tempo / hız", "noun", "The conductor abruptly accelerated the musical tempo.", "⏱️")
                )
                2 -> listOf(
                    VocabWord("companion", "yoldaş / dost", "noun", "A faithful companion stands by you in hard times.", "🤝"),
                    VocabWord("loyalty", "sadakat / bağlılık", "noun", "True friendship is founded on unwavering loyalty.", "🛡️"),
                    VocabWord("trustworthy", "güvenilir", "adjective", "Always choose trustworthy friends you can confide in.", "🗝️"),
                    VocabWord("sincere", "samimi / içten", "adjective", "She offered sincere apologies for the misunderstanding.", "❤️"),
                    VocabWord("mutual", "karşılıklı / ortak", "adjective", "Mutual respect is essential for any healthy bond.", "🔄"),
                    VocabWord("empathy", "duygudaşlık / empati", "noun", "Demonstrating empathy bridges differences quickly.", "🤲"),
                    VocabWord("solidarity", "dayanışma", "noun", "The classmates showed strong solidarity during the campaign.", "✊"),
                    VocabWord("unconditional", "koşulsuz / kayıtsız", "adjective", "Unconditional support gives courage to take risks.", "🌈")
                )
                else -> listOf(
                    VocabWord("universal", "evrensel", "adjective", "Human rights are universal and belong to everyone.", "🌐"),
                    VocabWord("dignity", "onur / haysiyet", "noun", "Every person deserves to be treated with dignity.", "👑"),
                    VocabWord("legislation", "mevzuat / yasa", "noun", "New legislation was enacted to protect privacy.", "⚖️"),
                    VocabWord("subconscious", "bilinçaltı", "noun", "Dreams often reflect our subconscious desires.", "🧠"),
                    VocabWord("altruism", "özgecilik / fedakarlık", "noun", "Acts of altruism inspire the entire community.", "🤲"),
                    VocabWord("journalism", "gazetecilik", "noun", "Investigative journalism uncovers hidden truths.", "📰"),
                    VocabWord("geothermal", "jeotermal", "adjective", "Geothermal power provides clean thermal energy.", "🌋"),
                    VocabWord("etiquette", "görgü kuralları / protokol", "noun", "Diplomatic etiquette dictates formal seating arrangements.", "🎩")
                )
            }
            else -> listOf(
                VocabWord("achievement", "başarı", "noun", "Hard work leads to achievement.", "🏆"),
                VocabWord("knowledge", "bilgi", "noun", "Knowledge is power.", "💡")
            )
        }
    }
}
