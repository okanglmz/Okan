package com.example.data.repository

import com.example.data.model.EnglishUnit
import com.example.data.model.VocabWord

object ExtracurricularLevel2 {

    val units: List<EnglishUnit> = listOf(
        // Topic 9: Days, Months, Seasons & The Dates
        EnglishUnit(
            id = "lvl2_u9_days_months_seasons",
            grade = 102,
            unitNumber = 9,
            book = 1,
            title = "9. Days, Months, Seasons & The Dates",
            turkishTitle = "Günler, Aylar, Mevsimler ve Tarihler",
            emoji = "📅",
            description = "Haftanın günleri, 12 ay, 4 mevsim ve takvim ifadeleri",
            words = listOf(
                VocabWord("Monday", "Pazartesi", "n", "School begins on Monday morning.", "📅"),
                VocabWord("Tuesday", "Salı", "n", "We have English lessons on Tuesday.", "📅"),
                VocabWord("Wednesday", "Çarşamba", "n", "I practice football on Wednesday afternoon.", "📅"),
                VocabWord("Thursday", "Perşembe", "n", "We visit the library on Thursday.", "📅"),
                VocabWord("Friday", "Cuma", "n", "The school week ends on Friday.", "📅"),
                VocabWord("Saturday", "Cumartesi", "n", "I go shopping with my mother on Saturday.", "📅"),
                VocabWord("Sunday", "Pazar", "n", "We have a family picnic on Sunday.", "📅"),
                VocabWord("January", "Ocak", "n", "January is usually the coldest winter month.", "❄️"),
                VocabWord("April", "Nisan", "n", "Spring showers arrive in April.", "🌧️"),
                VocabWord("July", "Temmuz", "n", "We swim in the sea during July.", "☀️"),
                VocabWord("October", "Ekim", "n", "Leaves turn orange and brown in October.", "🍂"),
                VocabWord("spring", "ilkbahar", "n", "Flowers bloom and birds sing in spring.", "🌸"),
                VocabWord("summer", "yaz", "n", "Summer days are long, sunny and warm.", "🏖️"),
                VocabWord("autumn", "sonbahar", "n", "Trees shed their leaves in autumn.", "🍁"),
                VocabWord("winter", "kış", "n", "Snow falls from the sky in winter.", "⛄"),
                VocabWord("calendar", "takvim", "n", "Check the calendar to see today's date.", "🗓️"),
                VocabWord("date", "tarih", "n", "Write the date at the top of your notebook.", "📌")
            )
        ),

        // Topic 10: Telling the Time & Numbers (20-100)
        EnglishUnit(
            id = "lvl2_u10_time_numbers",
            grade = 102,
            unitNumber = 10,
            book = 1,
            title = "10. Telling the Time & Numbers (20-100)",
            turkishTitle = "Saatler ve Büyük Sayılar (20-100)",
            emoji = "⏰",
            description = "Saat sorma, buçuk, çeyrek ve onlar basamağında sayılar",
            words = listOf(
                VocabWord("twenty", "yirmi (20)", "num", "She bought twenty fresh eggs at the market.", "2️⃣0️⃣"),
                VocabWord("thirty", "otuz (30)", "num", "A month typically has thirty days.", "3️⃣0️⃣"),
                VocabWord("forty", "kırk (40)", "num", "The lesson lasts for forty minutes.", "4️⃣0️⃣"),
                VocabWord("fifty", "elli (50)", "num", "Fifty cents is half of a dollar.", "5️⃣0️⃣"),
                VocabWord("sixty", "altmış (60)", "num", "One hour has sixty minutes.", "6️⃣0️⃣"),
                VocabWord("seventy", "yetmiş (70)", "num", "Grandpa celebrated his seventy years birthday.", "7️⃣0️⃣"),
                VocabWord("eighty", "seksen (80)", "num", "The car was traveling at eighty kilometers per hour.", "8️⃣0️⃣"),
                VocabWord("ninety", "doksan (90)", "num", "A right angle is ninety degrees.", "9️⃣0️⃣"),
                VocabWord("hundred", "yüz (100)", "num", "He scored one hundred points on the test.", "💯"),
                VocabWord("o'clock", "tam saat", "adv", "The train leaves at eight o'clock sharp.", "🕐"),
                VocabWord("half past", "buçuk", "phr", "We have lunch at half past twelve.", "🕧"),
                VocabWord("quarter past", "çeyrek geçe", "phr", "The cartoon starts at quarter past four.", "🕒"),
                VocabWord("quarter to", "çeyrek kala", "phr", "It is quarter to nine; hurry up!", "🕘"),
                VocabWord("minute", "dakika", "n", "Wait for five minutes please.", "⏱️"),
                VocabWord("hour", "saat (süre)", "n", "The flight to Istanbul took one hour.", "⌛"),
                VocabWord("watch", "kol saati", "n", "He checked the time on his wristwatch.", "⌚"),
                VocabWord("clock", "duvar saati", "n", "The clock on the wall ticks quietly.", "🕰️")
            )
        ),

        // Topic 11: Parts of the House, Rooms & Furniture
        EnglishUnit(
            id = "lvl2_u11_house_furniture",
            grade = 102,
            unitNumber = 11,
            book = 1,
            title = "11. Parts of the House, Rooms & Furniture",
            turkishTitle = "Evin Bölümleri, Odalar ve Mobilyalar",
            emoji = "🏠",
            description = "Ev odaları, salon, mutfak ve mobilya isimleri",
            words = listOf(
                VocabWord("house", "ev", "n", "They live in a beautiful two-story house.", "🏡"),
                VocabWord("living room", "oturma odası / salon", "n", "We watch movies together in the living room.", "🛋️"),
                VocabWord("bedroom", "yatak odası", "n", "He sleeps in his cozy quiet bedroom.", "🛏️"),
                VocabWord("kitchen", "mutfak", "n", "Mother prepares delicious food in the kitchen.", "🍳"),
                VocabWord("bathroom", "banyo", "n", "Wash your hands thoroughly in the bathroom.", "🛁"),
                VocabWord("garden", "bahçe", "n", "Colorful roses and trees grow in our garden.", "🌻"),
                VocabWord("balcony", "balkon", "n", "We drink tea and look outside on the balcony.", "🪴"),
                VocabWord("garage", "garaj", "n", "Father parked the blue car in the garage.", "🚗"),
                VocabWord("table", "masa", "n", "Put the dishes on the dining table.", "🍽️"),
                VocabWord("chair", "sandalye", "n", "Pull up a chair and sit down.", "🪑"),
                VocabWord("sofa", "koltuk / kanepe", "n", "The comfortable sofa is soft and wide.", "🛋️"),
                VocabWord("bed", "yatak", "n", "Make your bed every morning after waking up.", "🛏️"),
                VocabWord("wardrobe", "gardırop", "n", "Hang your clean jackets in the wardrobe.", "👗"),
                VocabWord("bookshelf", "kitaplık", "n", "All my novels are arranged on the bookshelf.", "📚"),
                VocabWord("lamp", "lamba", "n", "Turn on the reading lamp on your desk.", "💡"),
                VocabWord("carpet", "halı", "n", "A thick Persian carpet covers the floor.", "🏠"),
                VocabWord("fridge", "buzdolabı", "n", "Keep fresh milk and cheese in the fridge.", "🧊")
            )
        ),

        // Topic 12: Prepositions of Place
        EnglishUnit(
            id = "lvl2_u12_prepositions_place",
            grade = 102,
            unitNumber = 12,
            book = 1,
            title = "12. Prepositions of Place",
            turkishTitle = "Yer Edatları (in, on, under, behind...)",
            emoji = "📍",
            description = "Nesnelerin konumunu anlatan yer yön edatları",
            words = listOf(
                VocabWord("in", "içinde", "prep", "The pencil is in the pencil case.", "📥"),
                VocabWord("on", "üzerinde", "prep", "The book is on the wooden desk.", "🔛"),
                VocabWord("under", "altında", "prep", "The lazy cat is sleeping under the table.", "⬇️"),
                VocabWord("behind", "arkasında", "prep", "The child hid behind the bedroom door.", "🔙"),
                VocabWord("in front of", "önünde", "prep", "There is a green tree in front of our house.", "⏭️"),
                VocabWord("next to", "yanında / bitişiğinde", "prep", "The pharmacy is next to the supermarket.", "➡️"),
                VocabWord("between", "arasında (iki şeyin)", "prep", "The bank is between the cinema and the cafe.", "↔️"),
                VocabWord("near", "yakınında", "prep", "Our school is near the city park.", "📍"),
                VocabWord("opposite", "karşısında", "prep", "The bakery is opposite the post office.", "🔄"),
                VocabWord("above", "yukarısında", "prep", "A clock hangs on the wall above the whiteboard.", "⬆️"),
                VocabWord("inside", "içerisinde", "prep", "Stay inside the classroom when it is raining.", "🏠"),
                VocabWord("outside", "dışarısında", "prep", "Children enjoy playing outside in the sunshine.", "🌳")
            )
        ),

        // Topic 13: Vegetables & Drinks
        EnglishUnit(
            id = "lvl2_u13_vegetables_drinks",
            grade = 102,
            unitNumber = 13,
            book = 1,
            title = "13. Vegetables & Drinks",
            turkishTitle = "Sebzeler ve İçecekler",
            emoji = "🥕",
            description = "Sağlıklı sebzeler, taze sıkılmış içecekler ve çorbalar",
            words = listOf(
                VocabWord("tomato", "domates", "n", "Red ripe tomatoes make delicious salads.", "🍅"),
                VocabWord("potato", "patates", "n", "Mashed potato is my favorite side dish.", "🥔"),
                VocabWord("carrot", "havuç", "n", "Crunchy orange carrots are good for your eyes.", "🥕"),
                VocabWord("onion", "soğan", "n", "Chop the onion carefully for the sauce.", "🧅"),
                VocabWord("cucumber", "salatalık", "n", "Slice fresh cucumber for the sandwich.", "🥒"),
                VocabWord("pepper", "biber", "n", "Green and red bell peppers are sweet.", "🫑"),
                VocabWord("lettuce", "marul", "n", "Wash the green lettuce leaves thoroughly.", "🥬"),
                VocabWord("corn", "mısır", "n", "Boiled sweet corn tastes wonderful.", "🌽"),
                VocabWord("peas", "bezelye", "n", "Green peas are small and nutritious.", "🫛"),
                VocabWord("water", "su", "n", "Drink eight glasses of clean water daily.", "💧"),
                VocabWord("tea", "çay", "n", "Turkish people love drinking hot black tea.", "🍵"),
                VocabWord("coffee", "kahve", "n", "Father enjoys a cup of morning coffee.", "☕"),
                VocabWord("orange juice", "portakal suyu", "n", "Freshly squeezed orange juice is full of vitamins.", "🍊"),
                VocabWord("lemonade", "limonata", "n", "Cold lemonade cools you down in the summer heat.", "🍋"),
                VocabWord("hot chocolate", "sıcak çikolata", "n", "We drink hot chocolate by the fireplace.", "☕"),
                VocabWord("soup", "çorba", "n", "Hot lentil soup warms you on cold days.", "🥣")
            )
        ),

        // Topic 14: Clothes & Accessories
        EnglishUnit(
            id = "lvl2_u14_clothes_accessories",
            grade = 102,
            unitNumber = 14,
            book = 1,
            title = "14. Clothes & Accessories",
            turkishTitle = "Giysiler ve Aksesuarlar",
            emoji = "👗",
            description = "Kıyafetler, ayakkabılar ve mevsime uygun aksesuarlar",
            words = listOf(
                VocabWord("t-shirt", "tişört", "n", "Wear a light cotton t-shirt in the summer.", "👕"),
                VocabWord("shirt", "gömlek", "n", "He wore a clean white shirt with buttons.", "👔"),
                VocabWord("trousers", "pantolon", "n", "He wore dark blue trousers to school.", "👖"),
                VocabWord("dress", "elbise", "n", "She wore a floral summer dress to the party.", "👗"),
                VocabWord("skirt", "etek", "n", "The pleated skirt reached below her knees.", "👗"),
                VocabWord("jacket", "ceket", "n", "Put on your warm jacket before going out.", "🧥"),
                VocabWord("coat", "kaban / palto", "n", "A heavy winter coat keeps you warm.", "🧥"),
                VocabWord("sweater", "kazak", "n", "My grandma knitted a cozy wool sweater.", "🧶"),
                VocabWord("shoes", "ayakkabılar", "n", "Tie your running shoes before the race.", "👟"),
                VocabWord("boots", "bot / çizme", "n", "Wear waterproof boots on rainy days.", "🥾"),
                VocabWord("socks", "çorap", "n", "Put on warm woolen socks inside your boots.", "🧦"),
                VocabWord("hat", "şapka", "n", "Wear a sun hat to protect your face.", "👒"),
                VocabWord("scarf", "atkı", "n", "Wrap a soft woolen scarf around your neck.", "🧣"),
                VocabWord("gloves", "eldiven", "n", "Wear leather gloves when building a snowman.", "🧤"),
                VocabWord("sunglasses", "güneş gözlüğü", "n", "Dark sunglasses protect eyes from UV rays.", "🕶️"),
                VocabWord("umbrella", "şemsiye", "n", "Open your umbrella when rain begins to fall.", "☂️")
            )
        ),

        // Topic 15: Weather & Seasons
        EnglishUnit(
            id = "lvl2_u15_weather_seasons",
            grade = 102,
            unitNumber = 15,
            book = 1,
            title = "15. Weather & Seasons",
            turkishTitle = "Hava Durumu ve Doğa Olayları",
            emoji = "⛅",
            description = "Güneşli, yağmurlu, rüzgarlı ve sıcaklık terimleri",
            words = listOf(
                VocabWord("sunny", "güneşli", "adj", "It is a bright sunny day; let's go outside.", "☀️"),
                VocabWord("rainy", "yağmurlu", "adj", "The weather is rainy, so take an umbrella.", "🌧️"),
                VocabWord("snowy", "karlı", "adj", "The children made a snowman on a snowy day.", "❄️"),
                VocabWord("windy", "rüzgarlı", "adj", "Fly your kite high on a windy afternoon.", "💨"),
                VocabWord("cloudy", "bulutlu", "adj", "Dark gray skies make the afternoon cloudy.", "☁️"),
                VocabWord("foggy", "sisli", "adj", "Drivers slowed down on the foggy mountain road.", "🌫️"),
                VocabWord("stormy", "fırtınalı", "adj", "Thunder rumbled across the stormy night sky.", "⛈️"),
                VocabWord("hot", "sıcak", "adj", "Drink cold lemonade on hot summer afternoons.", "🔥"),
                VocabWord("cold", "soğuk", "adj", "Wear a scarf when it is freezing cold.", "🥶"),
                VocabWord("warm", "ılık", "adj", "Spring brings pleasant warm breezes.", "🌤️"),
                VocabWord("rainbow", "gökkuşağı", "n", "A colorful rainbow appeared after the rain.", "🌈"),
                VocabWord("temperature", "sıcaklık", "n", "The thermometer shows the temperature.", "🌡️"),
                VocabWord("forecast", "hava tahmini", "n", "Check the weather forecast before your trip.", "📺")
            )
        ),

        // Topic 16: Basic Action Verbs
        EnglishUnit(
            id = "lvl2_u16_action_verbs",
            grade = 102,
            unitNumber = 16,
            book = 1,
            title = "16. Basic Action Verbs",
            turkishTitle = "Temel Eylemler ve Fiiller",
            emoji = "🏃",
            description = "Koşmak, zıplamak, yemek pişirmek, çizmek ve temel fiiller",
            words = listOf(
                VocabWord("run", "koşmak", "v", "Athletes run fast on the running track.", "🏃"),
                VocabWord("jump", "zıplamak / atlamak", "v", "Kangaroos and frogs can jump very high.", "🦘"),
                VocabWord("walk", "yürümek", "v", "We walk through the peaceful park daily.", "🚶"),
                VocabWord("swim", "yüzmek", "v", "Children love to swim in the pool in summer.", "🏊"),
                VocabWord("cook", "yemek pişirmek", "v", "Mother will cook a delicious dinner.", "🍳"),
                VocabWord("draw", "çizmek", "v", "I love to draw colorful flowers in my sketchpad.", "🎨"),
                VocabWord("paint", "boyamak", "v", "Paint the wooden fence with white paint.", "🖌️"),
                VocabWord("read", "okumak", "v", "Read a chapter of your favorite novel.", "📖"),
                VocabWord("write", "yazmak", "v", "Write a letter to your penfriend in London.", "✍️"),
                VocabWord("sing", "şarkı söylemek", "v", "The choir will sing a cheerful melody.", "🎤"),
                VocabWord("dance", "dans etmek", "v", "They love to dance to energetic music.", "💃"),
                VocabWord("sleep", "uyumak", "v", "Sleep eight hours every night to stay healthy.", "😴"),
                VocabWord("wash", "yıkamak", "v", "Wash your hands before eating dinner.", "🧼"),
                VocabWord("clean", "temizlemek", "v", "Clean your bedroom every Saturday morning.", "🧹"),
                VocabWord("fly", "uçmak", "v", "Birds fly gracefully across the morning sky.", "🦅")
            )
        ),

        // Topic 17: Ordinal Numbers (1st, 2nd, 3rd...)
        EnglishUnit(
            id = "lvl2_u17_ordinal_numbers",
            grade = 102,
            unitNumber = 17,
            book = 1,
            title = "17. Ordinal Numbers (1st, 2nd, 3rd...)",
            turkishTitle = "Sıra Sayıları (1., 2., 3...)",
            emoji = "🥇",
            description = "Dereceler, yarışma sıraları ve sıra sayıları",
            words = listOf(
                VocabWord("first", "birinci (1st)", "num", "She won the gold medal in first place.", "🥇"),
                VocabWord("second", "ikinci (2nd)", "num", "He finished in second place with silver.", "🥈"),
                VocabWord("third", "üçüncü (3rd)", "num", "The bronze medal went to the third runner.", "🥉"),
                VocabWord("fourth", "dördüncü (4th)", "num", "He lives on the fourth floor of the flat.", "4️⃣"),
                VocabWord("fifth", "beşinci (5th)", "num", "Today is the fifth day of the month.", "5️⃣"),
                VocabWord("sixth", "altıncı (6th)", "num", "She is in the sixth grade this academic year.", "6️⃣"),
                VocabWord("seventh", "yedinci (7th)", "num", "July is the seventh month of the year.", "7️⃣"),
                VocabWord("eighth", "sekizinci (8th)", "num", "August is the eighth month of the year.", "8️⃣"),
                VocabWord("ninth", "dokuzuncu (9th)", "num", "He celebrated his ninth birthday party.", "9️⃣"),
                VocabWord("tenth", "onuncu (10th)", "num", "This is our tenth English lesson this term.", "🔟"),
                VocabWord("winner", "kazanan / şampiyon", "n", "The winner of the tournament received a cup.", "🏆"),
                VocabWord("prize", "ödül", "n", "She won first prize in the painting contest.", "🎁")
            )
        ),

        // Topic 18: Hobbies & Free Time Activities
        EnglishUnit(
            id = "lvl2_u18_hobbies_free_time",
            grade = 102,
            unitNumber = 18,
            book = 1,
            title = "18. Hobbies & Free Time Activities",
            turkishTitle = "Hobiler ve Boş Zaman Aktiviteleri",
            emoji = "🎸",
            description = "Müzik, satranç, bisiklet ve serbest zaman etkinlikleri",
            words = listOf(
                VocabWord("reading", "kitap okuma", "n", "Reading fantasy novels is my favorite hobby.", "📚"),
                VocabWord("drawing", "resim çizme", "n", "She takes drawing classes at the art center.", "🎨"),
                VocabWord("playing chess", "satranç oynama", "phr", "Playing chess requires sharp strategic thinking.", "♟️"),
                VocabWord("riding a bike", "bisiklete binme", "phr", "Riding a bike in the park is great exercise.", "🚴"),
                VocabWord("taking photos", "fotoğraf çekme", "phr", "He loves taking photos of mountain landscapes.", "📷"),
                VocabWord("playing guitar", "gitar çalma", "phr", "She practices playing guitar thirty minutes daily.", "🎸"),
                VocabWord("listening to music", "müzik dinleme", "phr", "Listening to music helps me relax after exams.", "🎧"),
                VocabWord("gardening", "bahçıvanlık", "n", "Grandmother enjoys gardening and planting flowers.", "🪴"),
                VocabWord("collecting stamps", "pul koleksiyonu", "phr", "Collecting stamps from world post is fascinating.", "✉️"),
                VocabWord("camping", "kamp yapma", "n", "We went camping in the forest last weekend.", "⛺"),
                VocabWord("fishing", "balık tutma", "n", "Father and son spent Sunday fishing by the lake.", "🎣"),
                VocabWord("free time", "boş zaman", "n", "What do you enjoy doing in your free time?", "⏳")
            )
        )
    )
}
