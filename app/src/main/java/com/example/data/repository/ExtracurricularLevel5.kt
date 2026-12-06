package com.example.data.repository

import com.example.data.model.EnglishUnit
import com.example.data.model.VocabWord

object ExtracurricularLevel5 {

    val units: List<EnglishUnit> = listOf(
        // Topic 36: Daily Actions & Continuous Activities
        EnglishUnit(
            id = "lvl5_u36_daily_actions_continuous",
            grade = 105,
            unitNumber = 36,
            book = 1,
            title = "36. Daily Actions & Continuous Verbs",
            turkishTitle = "Günlük Eylemler ve Şimdiki Zaman (Continuous)",
            emoji = "🏃‍♂️",
            description = "Şu anda gerçekleşen eylemler, -ing eki ve günlük rutinler",
            words = listOf(
                VocabWord("cook", "yemek pişirmek", "v", "James is cooking a delicious dinner right now.", "🍳"),
                VocabWord("talk on the phone", "telefonda konuşmak", "v", "She is talking on the phone with her friend.", "📞"),
                VocabWord("learn to drive", "araba sürmeyi öğrenmek", "v", "I am learning how to drive a car safely.", "🚗"),
                VocabWord("study", "ders çalışmak", "v", "You are studying English grammar right now.", "📚"),
                VocabWord("rain", "yağmur yağmak", "v", "It is raining heavily outside at the moment.", "🌧️"),
                VocabWord("do laundry", "çamaşır yıkamak", "v", "Oscar is doing the laundry this afternoon.", "🧺"),
                VocabWord("help", "yardım etmek", "v", "Emily is helping me with my math homework.", "🤝"),
                VocabWord("watch a movie", "film izlemek", "v", "Dad is watching an action movie on television.", "🎬"),
                VocabWord("travel", "seyahat etmek", "v", "Mark is traveling to India for summer vacation.", "✈️"),
                VocabWord("draw", "resim çizmek", "v", "Henry is drawing a colorful picture in his sketchbook.", "🎨"),
                VocabWord("write a letter", "mektup yazmak", "v", "Kline is writing a letter to his parents.", "✉️"),
                VocabWord("swim", "yüzmek", "v", "Natasha and I are swimming in the clear blue pool.", "🏊"),
                VocabWord("play soccer", "futbol oynamak", "v", "Teresa and Jon are playing soccer in the park.", "⚽"),
                VocabWord("sleep", "uyumak", "v", "The cute baby is sleeping quietly in the crib.", "😴")
            )
        ),

        // Topic 37: Past Events, Memories & Storytelling
        EnglishUnit(
            id = "lvl5_u37_past_memories",
            grade = 105,
            unitNumber = 37,
            book = 1,
            title = "37. Past Events, Memories & Storytelling",
            turkishTitle = "Geçmiş Deneyimler ve Anılar (Past Simple)",
            emoji = "🕰️",
            description = "Geçmiş zaman fiilleri, dün yaşananlar ve anılar",
            words = listOf(
                VocabWord("went", "gitti (go - past)", "v", "Esteban went to the playground yesterday.", "🛝"),
                VocabWord("bought", "satın aldı (buy - past)", "v", "Rachel bought a fast new computer yesterday.", "💻"),
                VocabWord("ate", "yedi (eat - past)", "v", "Molly ate sweet waffles for breakfast yesterday.", "🧇"),
                VocabWord("learned", "öğrendi (learn - past)", "v", "Yesterday, Connor learned five new English words.", "🧠"),
                VocabWord("cooked", "pişirdi (cook - past)", "v", "Last week, Kerry cooked pasta for dinner.", "🍝"),
                VocabWord("had", "sahipti / vardı (have - past)", "v", "Casey had a friendly dog when he was a boy.", "🐕"),
                VocabWord("wanted", "istedi (want - past)", "v", "I wanted to go to the sandy beach yesterday.", "🏖️"),
                VocabWord("ran away", "kaçtı (run away - past)", "v", "Emily's little cat ran away last month.", "🐈"),
                VocabWord("rained", "yağmur yağdı (rain - past)", "v", "It rained heavily during last week's storm.", "⛈️"),
                VocabWord("talked", "konuştu (talk - past)", "v", "Will talked to his mother on the telephone.", "📱"),
                VocabWord("yesterday", "dün", "adv", "We finished our project yesterday afternoon.", "📅"),
                VocabWord("last week", "geçen hafta", "adv", "They traveled to Istanbul last week.", "🗓️"),
                VocabWord("playground", "oyun alanı / park", "n", "Children play on swings in the playground.", "🎠")
            )
        ),

        // Topic 38: Core Antonyms & Opposites
        EnglishUnit(
            id = "lvl5_u38_core_antonyms",
            grade = 105,
            unitNumber = 38,
            book = 1,
            title = "38. Core Antonyms & Basic Opposites",
            turkishTitle = "Temel Zıt Anlamlı Sözcükler (Antonyms 1)",
            emoji = "☯️",
            description = "Temel sıfatların ve durumların zıt anlamlı eşleşmeleri",
            words = listOf(
                VocabWord("happy", "mutlu", "adj", "She felt happy when she passed the exam.", "😊"),
                VocabWord("sad", "üzgün", "adj", "The opposite of happy is sad.", "😢"),
                VocabWord("fast", "hızlı", "adj", "The cheetah is a very fast animal.", "⚡"),
                VocabWord("slow", "yavaş", "adj", "Turtles walk with slow, steady steps.", "🐢"),
                VocabWord("hot", "sıcak", "adj", "The summer afternoon was extremely hot.", "🔥"),
                VocabWord("cold", "soğuk", "adj", "Drink cold water when you feel warm.", "🧊"),
                VocabWord("big", "büyük", "adj", "An elephant has a big, strong body.", "🐘"),
                VocabWord("small", "küçük", "adj", "A tiny mouse is very small in size.", "🐭"),
                VocabWord("win", "kazanmak", "v", "Practice every day to win the championship.", "🏆"),
                VocabWord("lose", "kaybetmek", "v", "Don't feel sad if you lose a single match.", "📉"),
                VocabWord("clean", "temiz", "adj", "Keep your study desk neat and clean.", "✨"),
                VocabWord("dirty", "kirli", "adj", "Wash your dirty hands after playing outside.", "🧼"),
                VocabWord("easy", "kolay", "adj", "This puzzle was very easy to complete.", "🧩"),
                VocabWord("hard", "zor", "adj", "Learning a third language can be hard work.", "💪"),
                VocabWord("open", "açık / açmak", "adj", "Please open the classroom door for fresh air.", "🚪"),
                VocabWord("shut", "kapalı / kapatmak", "v", "Shut the bedroom window before the rain starts.", "🔒"),
                VocabWord("safe", "güvenli", "adj", "Always cross the street at a safe zebra crossing.", "🛡️"),
                VocabWord("dangerous", "tehlikeli", "adj", "Playing with fire is very dangerous.", "⚠️"),
                VocabWord("rich", "zengin", "adj", "The opposite of poor is rich.", "💰"),
                VocabWord("poor", "yoksul / fakir", "adj", "Generous people help poor families in town.", "🪙")
            )
        ),

        // Topic 39: Physical & Descriptive Contrasts
        EnglishUnit(
            id = "lvl5_u39_descriptive_contrasts",
            grade = 105,
            unitNumber = 39,
            book = 1,
            title = "39. Physical & Descriptive Contrasts",
            turkishTitle = "Fiziksel Özellikler ve Zıtlıklar (Antonyms 2)",
            emoji = "↔️",
            description = "Fiziksel durumlar, boyutlar ve ölçü bildiren zıt sözcükler",
            words = listOf(
                VocabWord("dark", "karanlık / koyu", "adj", "Turn on the lantern in this dark room.", "🌑"),
                VocabWord("bright", "parlak / aydınlık", "adj", "The morning sunshine is bright and warm.", "☀️"),
                VocabWord("heavy", "ağır", "adj", "This wooden box is too heavy to carry alone.", "🏋️"),
                VocabWord("light", "hafif", "adj", "A feather is light and floats in the wind.", "🪶"),
                VocabWord("cheap", "ucuz", "adj", "Street food is usually tasty and cheap.", "🏷️"),
                VocabWord("expensive", "pahalı", "adj", "Luxury watches are very expensive.", "💎"),
                VocabWord("strong", "güçlü", "adj", "Lions have strong muscles and sharp claws.", "🦁"),
                VocabWord("weak", "zayıf / güçsüz", "adj", "He felt weak after recovering from the flu.", "🥀"),
                VocabWord("wet", "ıslak", "adj", "Put on a raincoat so your shirt won't get wet.", "💧"),
                VocabWord("dry", "kuru", "adj", "Leave your towel in the sun until it is dry.", "🏜️"),
                VocabWord("empty", "boş", "adj", "The water bottle was empty after the hike.", "🥛"),
                VocabWord("full", "dolu", "adj", "The school bus is full of excited students.", "🚍"),
                VocabWord("early", "erken", "adj", "Waking up early helps you start the day fresh.", "⏰"),
                VocabWord("late", "geç", "adj", "Hurry up so you won't be late for class.", "⌛"),
                VocabWord("tall", "uzun boylu", "adj", "Giraffes are the tallest animals on land.", "🦒"),
                VocabWord("short", "kısa boylu / kısa", "adj", "A brief story is short and easy to read.", "📏"),
                VocabWord("noisy", "gürültülü", "adj", "The busy marketplace was very noisy.", "📢"),
                VocabWord("quiet", "sessiz / sakin", "adj", "Libraries require visitors to be quiet.", "🤫"),
                VocabWord("tight", "sıkı / dar", "adj", "These new shoes are a bit tight on my feet.", "👟"),
                VocabWord("loose", "gevşek / bol", "adj", "Wear loose cotton clothes in warm weather.", "👕")
            )
        ),

        // Topic 40: Nuanced Adjectives & Advanced Qualities
        EnglishUnit(
            id = "lvl5_u40_nuanced_adjectives",
            grade = 105,
            unitNumber = 40,
            book = 1,
            title = "40. Nuanced Adjectives & Qualities",
            turkishTitle = "İleri Düzey Niteleme Sıfatları (Antonyms 3)",
            emoji = "💎",
            description = "Duygu, tat, boyut ve kişilik belirten ileri düzey karşıtlıklar",
            words = listOf(
                VocabWord("exciting", "heyecan verici", "adj", "The roller coaster ride was exciting.", "🎢"),
                VocabWord("boring", "sıkıcı", "adj", "Sitting in a long queue can be boring.", "🥱"),
                VocabWord("difficult", "güç / zor", "adj", "This puzzle has a difficult solution.", "🧩"),
                VocabWord("simple", "basit / sade", "adj", "Use simple words that everyone understands.", "👌"),
                VocabWord("playful", "oyuncu / neşeli", "adj", "The playful kitten chased a yarn ball.", "🐱"),
                VocabWord("serious", "ciddi", "adj", "The doctor had a serious expression.", "🧐"),
                VocabWord("delight", "sevindirmek / neşe", "v", "Fresh cookies delight every child in town.", "🧁"),
                VocabWord("upset", "üzmek / keyfini kaçırmak", "v", "Harsh words can upset your close friend.", "😞"),
                VocabWord("bland", "tatsız / yavan", "adj", "Without spices, plain rice can taste bland.", "🥣"),
                VocabWord("tasty", "lezzetli / tatlı", "adj", "This home-cooked soup is warm and tasty.", "🍲"),
                VocabWord("always", "her zaman", "adv", "Always wear your seatbelt while riding in cars.", "🔄"),
                VocabWord("never", "asla / hiçbir zaman", "adv", "Never walk onto train tracks alone.", "⛔"),
                VocabWord("handsome", "yakışıklı", "adj", "The prince looked very handsome in his suit.", "🤵"),
                VocabWord("ugly", "çirkin", "adj", "The opposite of pretty and handsome is ugly.", "👺"),
                VocabWord("enormous", "kocaman / devasa", "adj", "Blue whales are enormous marine mammals.", "🐋"),
                VocabWord("tiny", "minik / küçücük", "adj", "A tiny ladybug rested on the green leaf.", "🐞"),
                VocabWord("stiff", "sert / bükülmez", "adj", "Frozen cardboard feels stiff and hard.", "🧊"),
                VocabWord("flexible", "esnek", "adj", "Rubber bands and gymnasts are very flexible.", "🤸"),
                VocabWord("arrive", "varmak / ulaşmak", "v", "Trains arrive at the station on time.", "🚉"),
                VocabWord("depart", "hareket etmek / ayrılmak", "v", "Airplanes depart from the airport runway.", "🛫")
            )
        ),

        // Topic 41: Community, Buildings & Daily Objects
        EnglishUnit(
            id = "lvl5_u41_places_objects",
            grade = 105,
            unitNumber = 41,
            book = 1,
            title = "41. Community, Buildings & Daily Objects",
            turkishTitle = "Topluluk Mekânları, Eşyalar ve Tanımlar",
            emoji = "🏛️",
            description = "Kütüphane, mutfak, battaniye ve günlük hayattaki kavramlar",
            words = listOf(
                VocabWord("library", "kütüphane", "n", "A library is a place where you borrow books.", "📖"),
                VocabWord("lemon", "limon", "n", "A lemon is a bright yellow, sour fruit.", "🍋"),
                VocabWord("sprint", "hızlı koşmak (depar)", "v", "To sprint means to run very fast for short distances.", "🏃"),
                VocabWord("kitchen", "mutfak", "n", "A kitchen is the room where you cook food.", "🍳"),
                VocabWord("Sunday", "Pazar günü", "n", "Sunday is a relaxing day of the week.", "📅"),
                VocabWord("whisper", "fısıldamak", "v", "To whisper is to speak in a very quiet voice.", "🤫"),
                VocabWord("behind", "arkasında", "prep", "The bicycle was parked behind the garden fence.", "🔙"),
                VocabWord("blanket", "battaniye", "n", "A warm blanket keeps you cozy in bed.", "🛏️"),
                VocabWord("carpenter", "marangoz", "n", "A carpenter is a skilled person who builds with wood.", "🪵"),
                VocabWord("leaf", "yaprak", "n", "A green leaf is an essential part of a plant.", "🍃"),
                VocabWord("necklace", "kolye", "n", "A necklace is a sparkling piece of jewelry.", "📿"),
                VocabWord("glasses", "gözlük", "n", "Eyeglasses help people see clearly while reading.", "👓"),
                VocabWord("flower", "çiçek", "n", "A red rose is a fragrant type of plant flower.", "🌹"),
                VocabWord("coffee", "kahve", "n", "Coffee is a popular warm breakfast drink.", "☕"),
                VocabWord("mall", "alışveriş merkezi", "n", "A shopping mall is a large place to shop and dine.", "🛍️"),
                VocabWord("chef", "aşçıbaşı / şef", "n", "A professional chef cooks delicious meals.", "👨‍🍳")
            )
        ),

        // Topic 42: Character, Social Interaction & Trust
        EnglishUnit(
            id = "lvl5_u42_character_trust",
            grade = 105,
            unitNumber = 42,
            book = 1,
            title = "42. Character, Social Interaction & Trust",
            turkishTitle = "Karakter, İletişim, Güven ve Eylemler",
            emoji = "🤝",
            description = "İnsan ilişkileri, güven, zıt eylemler ve sosyal kavramlar",
            words = listOf(
                VocabWord("trust", "güvenmek", "v", "True friends always trust each other.", "🤝"),
                VocabWord("doubt", "şüphe duymak", "v", "The opposite of trust is doubt.", "❓"),
                VocabWord("agree", "aynı fikirde olmak", "v", "Both team leaders agree on the plan.", "👍"),
                VocabWord("differ", "farklı düşünmek", "v", "Opinions can differ among classmates.", "👥"),
                VocabWord("accomplish", "başarmak / tamamlamak", "v", "Work hard to accomplish your goals.", "🎯"),
                VocabWord("fail", "başarısız olmak", "v", "Learn from mistakes whenever you fail.", "📉"),
                VocabWord("shy", "çekingen / utangaç", "adj", "The shy boy preferred reading in quiet corners.", "🙈"),
                VocabWord("outgoing", "dışadönük / canayakın", "adj", "An outgoing person makes friends easily.", "🌟"),
                VocabWord("firm", "katı / sert / sağlam", "adj", "A firm mattress supports your posture.", "🪵"),
                VocabWord("afraid", "korkmuş", "adj", "Don't be afraid to ask questions in class.", "😨"),
                VocabWord("fearless", "korkusuz / cesur", "adj", "Firefighters are courageous and fearless.", "🦸"),
                VocabWord("pleasure", "zevk / memnuniyet", "n", "It was a great pleasure meeting you today.", "✨"),
                VocabWord("pain", "acı / ağrı", "n", "Medicine helps relieve physical pain.", "🩹"),
                VocabWord("injure", "incitmek / yaralamak", "v", "Wear knee pads so you don't injure yourself.", "🤕"),
                VocabWord("heal", "iyileşmek / iyileştirmek", "v", "Clean bandages help open wounds heal fast.", "🩺"),
                VocabWord("enjoy", "zevk almak / keyif almak", "v", "Students enjoy singing cheerful songs.", "🎶"),
                VocabWord("plain", "sade / gösterişsiz", "adj", "She wore a plain white cotton shirt.", "👕"),
                VocabWord("fancy", "süslü / gösterişli", "adj", "They dressed up for the fancy evening gala.", "🎩"),
                VocabWord("important", "önemli", "adj", "Reading books daily is an important habit.", "⭐"),
                VocabWord("worthless", "değersiz", "adj", "The broken toy was considered worthless.", "🗑️")
            )
        ),

        // Topic 43: Capstone Mastery & Level 5 Tests
        EnglishUnit(
            id = "lvl5_u43_capstone_mastery",
            grade = 105,
            unitNumber = 43,
            book = 1,
            title = "43. Capstone Mastery & Level 5 Tests",
            turkishTitle = "Kapsamlı Ustalık ve Level 5 Seviye Testleri",
            emoji = "👑",
            description = "Level 5 genel tekrarı ve 12 kapsamlı seviye testi (120 Soru)",
            words = listOf(
                VocabWord("theater", "tiyatro / sinema", "n", "A theater is a venue to watch plays and movies.", "🎭"),
                VocabWord("vanilla", "vanilya", "n", "Vanilla is a sweet ice cream flavor.", "🍦"),
                VocabWord("toss", "fırlatmak / hafifçe atmak", "v", "Toss the tennis ball gently to your friend.", "🎾"),
                VocabWord("sour", "ekşi", "adj", "Unripe green apples have a sharp sour taste.", "🍏"),
                VocabWord("December", "Aralık ayı", "n", "December is the twelfth month of the year.", "❄️"),
                VocabWord("street", "sokak / cadde", "n", "Cars drive carefully down the residential street.", "🛣️"),
                VocabWord("above", "üstünde / yukarıda", "prep", "The bright lamp hangs above the dining table.", "⬆️"),
                VocabWord("below", "altında / aşağıda", "prep", "Fish swim below the calm surface of water.", "⬇️"),
                VocabWord("barn", "ahır / samanlık", "n", "A barn is a rustic shelter where farm animals live.", "🚜"),
                VocabWord("stick", "çubuk / dal parçası", "n", "A stick is a wooden piece that fell from a tree.", "🪵"),
                VocabWord("bread", "ekmek", "n", "Bread is a staple bakery food made from wheat flour.", "🍞"),
                VocabWord("clear", "şeffaf / net / saydam", "adj", "Clean mountain glass is transparent and clear.", "🪟"),
                VocabWord("giant", "dev / devasa", "adj", "A giant redwood tree towers in the forest.", "🌲"),
                VocabWord("Chinese", "Çince / Çinli", "n", "Chinese is a major world language.", "🇨🇳"),
                VocabWord("January", "Ocak ayı", "n", "January is the first month of the calendar year.", "📅"),
                VocabWord("remove", "kaldırmak / uzaklaştırmak", "v", "Remove your muddy boots before entering the room.", "👢")
            )
        )
    )
}
