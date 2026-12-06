package com.example.data.repository

import com.example.data.model.EnglishUnit
import com.example.data.model.VocabWord

object ExtracurricularLevel4 {

    val units: List<EnglishUnit> = listOf(
        // Topic 28: Countries, Nationalities & Languages
        EnglishUnit(
            id = "lvl4_u28_countries_nationalities",
            grade = 104,
            unitNumber = 28,
            book = 1,
            title = "28. Countries, Nationalities & Languages",
            turkishTitle = "Ülkeler, Milliyetler ve Diller",
            emoji = "🌍",
            description = "Dünya ülkeleri, milliyetler, bayraklar ve yabancı diller",
            words = listOf(
                VocabWord("Turkey", "Türkiye", "n", "Turkey connects the continents of Europe and Asia.", "🇹🇷"),
                VocabWord("Turkish", "Türk / Türkçe", "adj", "Turkish hospitality is famous all around the world.", "🇹🇷"),
                VocabWord("England", "İngiltere", "n", "Big Ben and London Eye are situated in England.", "🇬🇧"),
                VocabWord("English", "İngiliz / İngilizce", "adj", "English is spoken by millions across the globe.", "🇬🇧"),
                VocabWord("Germany", "Almanya", "n", "Berlin is the bustling capital city of Germany.", "🇩🇪"),
                VocabWord("German", "Alman / Almanca", "adj", "He can speak fluent German and English.", "🇩🇪"),
                VocabWord("France", "Fransa", "n", "The Eiffel Tower stands proudly in France.", "🇫🇷"),
                VocabWord("French", "Fransız / Fransızca", "adj", "She ordered coffee in polite French phrases.", "🇫🇷"),
                VocabWord("Italy", "İtalya", "n", "Historic monuments and ruins abound in Italy.", "🇮🇹"),
                VocabWord("Italian", "İtalyan / İtalyanca", "adj", "We enjoyed authentic Italian pizza and pasta.", "🇮🇹"),
                VocabWord("Spain", "İspanya", "n", "Sunny beaches and flamenco music define Spain.", "🇪🇸"),
                VocabWord("Spanish", "İspanyol / İspanyolca", "adj", "Spanish is widely spoken in South America.", "🇪🇸"),
                VocabWord("Japan", "Japonya", "n", "Tokyo is the technologically advanced capital of Japan.", "🇯🇵"),
                VocabWord("Japanese", "Japon / Japonca", "adj", "Cherry blossoms are celebrated in Japanese culture.", "🇯🇵"),
                VocabWord("China", "Çin", "n", "The Great Wall stretches across northern China.", "🇨🇳"),
                VocabWord("Chinese", "Çinli / Çince", "adj", "Chinese characters have a rich artistic history.", "🇨🇳"),
                VocabWord("country", "ülke", "n", "Which country would you like to visit on vacation?", "🌐"),
                VocabWord("nationality", "milliyet / uyruk", "n", "State your nationality on the official passport form.", "🛂"),
                VocabWord("flag", "bayrak", "n", "The crescent and star shine on the red Turkish flag.", "🚩")
            )
        ),

        // Topic 29: Adjectives (Comparatives / Opposites / Personality)
        EnglishUnit(
            id = "lvl4_u29_adjectives_comparison",
            grade = 104,
            unitNumber = 29,
            book = 1,
            title = "29. Adjectives (Comparatives / Opposites / Personality)",
            turkishTitle = "Sıfatlar, Karşılaştırmalar ve Kişilik Özellikleri",
            emoji = "⚖️",
            description = "Zıt anlamlılar, kıyaslama (er/more) ve kişilik sıfatları",
            words = listOf(
                VocabWord("honest", "dürüst", "adj", "Sally is an honest student who never lies.", "⭐"),
                VocabWord("generous", "cömert", "adj", "He is generous and always shares with those in need.", "🎁"),
                VocabWord("polite", "kibar / nazik", "adj", "Always speak in a polite tone to elders.", "🌸"),
                VocabWord("selfish", "bencil", "adj", "Don't be selfish; share your books with classmates.", "😒"),
                VocabWord("stubborn", "inatçı", "adj", "He was too stubborn to accept he made an error.", "🫏"),
                VocabWord("clumsy", "sakar", "adj", "The clumsy waiter dropped a tray of glasses.", "💥"),
                VocabWord("hardworking", "çalışkan", "adj", "The hardworking girl finished all her assignments.", "🐝"),
                VocabWord("reliable", "güvenilir", "adj", "A reliable friend keeps promises without fail.", "🤝"),
                VocabWord("faster", "daha hızlı", "adj", "A cheetah runs faster than an African lion.", "🐆"),
                VocabWord("taller", "daha uzun", "adj", "The basketball player is taller than his coach.", "🦒"),
                VocabWord("bigger", "daha büyük", "adj", "An elephant is much bigger than a brown bear.", "🐘"),
                VocabWord("more expensive", "daha pahalı", "phr", "A diamond ring is more expensive than silver.", "💎"),
                VocabWord("more intelligent", "daha zeki", "phr", "Dolphins are considered more intelligent than sharks.", "🐬"),
                VocabWord("opposite", "zıt / karşıt", "adj", "Hot and cold are direct opposite words.", "↔️"),
                VocabWord("compare", "karşılaştırmak", "v", "Compare the two pictures and spot the differences.", "🔍")
            )
        ),

        // Topic 30: House Chores & Rules (Responsibilities)
        EnglishUnit(
            id = "lvl4_u30_house_chores_rules",
            grade = 104,
            unitNumber = 30,
            book = 1,
            title = "30. House Chores & Rules (Responsibilities)",
            turkishTitle = "Ev İşleri, Sorumluluklar ve Kurallar",
            emoji = "🧹",
            description = "Yatak toplama, bulaşık, çöp atma ve ev sorumlulukları",
            words = listOf(
                VocabWord("make the bed", "yatak toplamak", "phr", "Make the bed every morning after you wake up.", "🛏️"),
                VocabWord("tidy up room", "odayı toplamak", "phr", "Tidy up your room and put toys into the box.", "📦"),
                VocabWord("set the table", "masayı kurmak", "phr", "Help set the table with forks, spoons and plates.", "🍽️"),
                VocabWord("clear the table", "masayı toplamak", "phr", "Clear the table after family dinner finishes.", "🧽"),
                VocabWord("do the dishes", "bulaşıkları yıkamak", "phr", "Load the dishwasher or do the dishes by hand.", "🧼"),
                VocabWord("take out trash", "çöpü dışarı çıkarmak", "phr", "Take out the trash before going to bed.", "🗑️"),
                VocabWord("vacuum floor", "yeri süpürmek", "phr", "Vacuum the living room carpet every Saturday.", "🧹"),
                VocabWord("dust furniture", "mobilyaların tozunu almak", "phr", "Dust the furniture with a soft damp cloth.", "🪶"),
                VocabWord("iron clothes", "ütü yapmak", "phr", "Iron your school uniform shirts neatly.", "👔"),
                VocabWord("laundry", "çamaşır yıkama", "n", "Put your dirty clothes into the laundry basket.", "🧺"),
                VocabWord("feed pet", "evcil hayvanı beslemek", "phr", "Don't forget to feed your dog twice daily.", "🥣"),
                VocabWord("responsibility", "sorumluluk", "n", "Sharing household chores is a family responsibility.", "📋"),
                VocabWord("rule", "kural", "n", "Follow the classroom safety rules at all times.", "📜")
            )
        ),

        // Topic 31: Shopping, Clothes Sizes & Money
        EnglishUnit(
            id = "lvl4_u31_shopping_money",
            grade = 104,
            unitNumber = 31,
            book = 1,
            title = "31. Shopping, Clothes Sizes & Money",
            turkishTitle = "Alışveriş, Bedenler ve Para",
            emoji = "🛍️",
            description = "Fiyat, indirim, fatura, nakit ve kıyafet deneme",
            words = listOf(
                VocabWord("customer", "müşteri", "n", "The shop assistant helped the customer choose.", "🧑"),
                VocabWord("cashier", "kasiyer", "n", "Pay the cashier at the checkout counter.", "🧑‍💼"),
                VocabWord("price", "fiyat", "n", "Check the price tag before taking the item.", "🏷️"),
                VocabWord("expensive", "pahalı", "adj", "The leather jacket was too expensive to afford.", "💎"),
                VocabWord("cheap", "ucuz", "adj", "Apples are cheap and fresh at the bazaar.", "🪙"),
                VocabWord("discount", "indirim", "n", "There is a fifty percent discount on winter boots.", "🏷️"),
                VocabWord("receipt", "fiş / makbuz", "n", "Keep your sales receipt in case you want to return.", "🧾"),
                VocabWord("cash", "nakit para", "n", "Do you prefer paying in cash or by credit card?", "💵"),
                VocabWord("credit card", "kredi kartı", "n", "Tap your credit card on the payment machine.", "💳"),
                VocabWord("small size", "küçük beden (S)", "phr", "This sweater is in small size; try a medium.", "👕"),
                VocabWord("large size", "büyük beden (L)", "phr", "He asked the clerk for the shirt in large size.", "👕"),
                VocabWord("fitting room", "deneme kabini", "n", "Try on the trousers in the fitting room.", "🚪"),
                VocabWord("buy", "satın almak", "v", "I want to buy a pair of comfortable sports shoes.", "🛒"),
                VocabWord("sell", "satmak", "v", "The market stall sells organic fruit and vegetables.", "🏪")
            )
        ),

        // Topic 32: Holiday, Camping & Tourism
        EnglishUnit(
            id = "lvl4_u32_holiday_camping",
            grade = 104,
            unitNumber = 32,
            book = 1,
            title = "32. Holiday, Camping & Tourism",
            turkishTitle = "Tatil, Kampçılık ve Turizm",
            emoji = "🏕️",
            description = "Çadır, kamp ateşi, sırt çantası ve turistik geziler",
            words = listOf(
                VocabWord("holiday", "tatil", "n", "We are spending our summer holiday in Antalya.", "🏖️"),
                VocabWord("vacation", "tatil / tatil süresi", "n", "The family booked a mountain cottage for vacation.", "🏡"),
                VocabWord("beach", "plaj / kumsal", "n", "Children built sandcastles on the sunny beach.", "🏖️"),
                VocabWord("tent", "çadır", "n", "Pitch your camping tent on flat ground.", "⛺"),
                VocabWord("campfire", "kamp ateşi", "n", "We sat around the warm campfire and sang songs.", "🔥"),
                VocabWord("sleeping bag", "uyku tulumu", "n", "Unroll your sleeping bag inside the tent.", "🛏️"),
                VocabWord("compass", "pusula", "n", "The magnetic compass needle points north.", "🧭"),
                VocabWord("backpack", "sırt çantası", "n", "Pack water bottles and snacks into your backpack.", "🎒"),
                VocabWord("hiking", "doğa yürüyüşü", "n", "Hiking through mountain trails keeps you energetic.", "🥾"),
                VocabWord("sightseeing", "turistik yerleri gezme", "n", "We spent the afternoon sightseeing in historical Sultanahmet.", "📸"),
                VocabWord("souvenir", "hediyelik eşya", "n", "She bought a miniature ceramic souvenir.", "🏺"),
                VocabWord("tourist", "turist", "n", "Many international tourists visit Cappadocia each year.", "🧳"),
                VocabWord("guide", "rehber", "n", "The tour guide explained the ancient museum history.", "🗣️"),
                VocabWord("travel", "seyahat etmek", "v", "I love to travel and explore new cultures.", "✈️")
            )
        ),

        // Topic 33: Environment, Nature & Saving the Planet
        EnglishUnit(
            id = "lvl4_u33_environment_nature",
            grade = 104,
            unitNumber = 33,
            book = 1,
            title = "33. Environment, Nature & Saving the Planet",
            turkishTitle = "Çevre, Doğa ve Gezegeni Koruma",
            emoji = "🌱",
            description = "Geri dönüşüm, ağaç dikme, çevre kirliliği ve enerji tasarrufu",
            words = listOf(
                VocabWord("nature", "doğa", "n", "Spending quiet time in nature calms the mind.", "🌲"),
                VocabWord("environment", "çevre", "n", "We must protect our environment from toxic waste.", "🌍"),
                VocabWord("pollution", "kirlilik", "n", "Air pollution from factories harms human health.", "🏭"),
                VocabWord("recycle", "geri dönüştürmek", "v", "Recycle paper, plastic bottles and glass jars.", "♻️"),
                VocabWord("reuse", "yeniden kullanmak", "v", "Reuse shopping bags instead of throwing them away.", "🛍️"),
                VocabWord("reduce", "azaltmak", "v", "Reduce plastic consumption to keep oceans clean.", "📉"),
                VocabWord("global warming", "küresel ısınma", "n", "Global warming is melting polar ice sheets.", "🌡️"),
                VocabWord("save energy", "enerji tasarrufu yapmak", "phr", "Turn off lights when leaving rooms to save energy.", "💡"),
                VocabWord("plant trees", "ağaç dikmek", "phr", "Students gathered on Arbor Day to plant trees.", "🌳"),
                VocabWord("solar energy", "güneş enerjisi", "n", "Rooftop solar energy panels produce clean electricity.", "☀️"),
                VocabWord("waste", "atık / israf", "n", "Never waste water while brushing your teeth.", "🚯"),
                VocabWord("protect animals", "hayvanları korumak", "phr", "We should protect endangered wild animals.", "🐼"),
                VocabWord("eco-friendly", "çevre dostu", "adj", "Using public transport is an eco-friendly habit.", "🚲")
            )
        ),

        // Topic 34: Technology & The Internet
        EnglishUnit(
            id = "lvl4_u34_technology_internet",
            grade = 104,
            unitNumber = 34,
            book = 1,
            title = "34. Technology & The Internet",
            turkishTitle = "Teknoloji, İnternet ve Bilişim",
            emoji = "💻",
            description = "Bilgisayar, akıllı telefon, indirme, şifre ve güvenli internet",
            words = listOf(
                VocabWord("computer", "bilgisayar", "n", "I type my research reports on the desktop computer.", "🖥️"),
                VocabWord("laptop", "dizüstü bilgisayar", "n", "She placed her lightweight laptop into her bag.", "💻"),
                VocabWord("tablet", "tablet", "n", "Children can read interactive ebooks on a tablet.", "📱"),
                VocabWord("smartphone", "akıllı telefon", "n", "Check your timetable notifications on your smartphone.", "📱"),
                VocabWord("internet", "internet", "n", "The internet connects people from all around the world.", "🌐"),
                VocabWord("website", "web sitesi", "n", "Bookmark our school website for news updates.", "🔗"),
                VocabWord("download", "indirmek", "v", "Download the English learning application on mobile.", "⬇️"),
                VocabWord("upload", "yüklemek", "v", "Upload your homework file before Friday evening.", "⬆️"),
                VocabWord("password", "şifre / parola", "n", "Create a strong password containing letters and numbers.", "🔒"),
                VocabWord("screen", "ekran", "n", "Don't sit too close to the computer screen.", "📺"),
                VocabWord("keyboard", "klavye", "n", "He typed forty words per minute on the keyboard.", "⌨️"),
                VocabWord("mouse", "fare (bilgisayar)", "n", "Click the left mouse button to submit your quiz.", "🖱️"),
                VocabWord("send email", "e-posta göndermek", "phr", "Send an email to the teacher with your homework.", "📧"),
                VocabWord("online", "çevrim içi", "adj", "We attended an online webinar this afternoon.", "📶")
            )
        ),

        // Topic 35: Science, Space & Inventions
        EnglishUnit(
            id = "lvl4_u35_science_space",
            grade = 104,
            unitNumber = 35,
            book = 1,
            title = "35. Science, Space & Inventions",
            turkishTitle = "Bilim, Uzay ve Buluşlar",
            emoji = "🚀",
            description = "Gezegenler, astronotlar, teleskop, deneyler ve bilim insanları",
            words = listOf(
                VocabWord("science", "bilim / fen bilgisi", "n", "Science teaches us how nature and the universe work.", "🔬"),
                VocabWord("scientist", "bilim insanı", "n", "The dedicated scientist discovered a new compound.", "🧑‍🔬"),
                VocabWord("experiment", "deney", "n", "We conducted a chemistry experiment in the lab.", "🧪"),
                VocabWord("laboratory", "laboratuvar", "n", "Wear safety goggles inside the science laboratory.", "🥽"),
                VocabWord("invention", "buluş / icat", "n", "The wheel was a revolutionary human invention.", "💡"),
                VocabWord("invent", "icat etmek", "v", "Thomas Edison helped invent the electric light bulb.", "⚙️"),
                VocabWord("planet", "gezegen", "n", "Mars is known as the red planet in our solar system.", "🪐"),
                VocabWord("Earth", "Dünya gezegeni", "n", "Earth is our beautiful blue home planet.", "🌍"),
                VocabWord("Moon", "Ay", "n", "The full Moon shines brightly in the night sky.", "🌕"),
                VocabWord("Sun", "Güneş", "n", "The Sun provides light and warmth to all living things.", "☀️"),
                VocabWord("solar system", "güneş sistemi", "n", "Eight planets revolve around the solar system.", "🌌"),
                VocabWord("telescope", "teleskop", "n", "Look through the telescope to observe distant craters.", "🔭"),
                VocabWord("astronaut", "astronot / uzay insanı", "n", "The brave astronaut walked on the lunar surface.", "🧑‍🚀"),
                VocabWord("rocket", "roket", "n", "The space rocket launched with powerful engines.", "🚀"),
                VocabWord("space station", "uzay istasyonu", "n", "Astronauts live and conduct tests on the space station.", "🛰️"),
                VocabWord("galaxy", "galaksi / gök ada", "n", "The Milky Way is our spiral home galaxy.", "🌀"),
                VocabWord("discovery", "keşif", "n", "The discovery of penicillin saved millions of lives.", "🔍")
            )
        )
    )
}
