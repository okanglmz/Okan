package com.example.data.repository

import com.example.data.model.EnglishUnit
import com.example.data.model.VocabWord

object ExtracurricularLevel3 {

    val units: List<EnglishUnit> = listOf(
        // Topic 19: Daily Routines
        EnglishUnit(
            id = "lvl3_u19_daily_routines",
            grade = 103,
            unitNumber = 19,
            book = 1,
            title = "19. Daily Routines",
            turkishTitle = "Günlük Rutinler ve Alışkanlıklar",
            emoji = "🌅",
            description = "Sabah uyanışından gece uyuyana kadarki günlük alışkanlıklar",
            words = listOf(
                VocabWord("wake up", "uyanmak", "v", "I wake up at seven o'clock every weekday.", "⏰"),
                VocabWord("wash face", "yüzünü yıkamak", "phr", "Wash face and brush teeth before breakfast.", "🧼"),
                VocabWord("brush teeth", "diş fırçalamak", "phr", "Brush teeth twice a day to protect them.", "🪥"),
                VocabWord("get dressed", "giyinmek", "phr", "Get dressed in your school uniform quickly.", "👔"),
                VocabWord("have breakfast", "kahvaltı yapmak", "phr", "Have breakfast with eggs, cheese and olives.", "🍳"),
                VocabWord("go to school", "okula gitmek", "phr", "We go to school by yellow school bus.", "🚌"),
                VocabWord("have lunch", "öğle yemeği yemek", "phr", "Students have lunch in the school canteen.", "🥪"),
                VocabWord("leave school", "okuldan çıkmak", "phr", "We leave school at half past three.", "🏫"),
                VocabWord("do homework", "ödev yapmak", "phr", "Do homework carefully before watching TV.", "📝"),
                VocabWord("take a shower", "duş almak", "phr", "Take a shower after doing sports training.", "🚿"),
                VocabWord("have dinner", "akşam yemeği yemek", "phr", "The whole family has dinner together at seven.", "🍽️"),
                VocabWord("go to bed", "yatağa gitmek / yatmak", "phr", "Go to bed early to feel fresh tomorrow.", "🛏️"),
                VocabWord("weekdays", "hafta içi", "n", "I study hard during school weekdays.", "🗓️"),
                VocabWord("weekend", "hafta sonu", "n", "We relax and visit friends on the weekend.", "🏖️")
            )
        ),

        // Topic 20: Places in the City & Directions
        EnglishUnit(
            id = "lvl3_u20_city_directions",
            grade = 103,
            unitNumber = 20,
            book = 1,
            title = "20. Places in the City & Directions",
            turkishTitle = "Şehirdeki Mekanlar ve Yol Tarifi",
            emoji = "🗺️",
            description = "Şehir binaları, yol tarifi, sağa/sola dön ve caddeyi geç",
            words = listOf(
                VocabWord("hospital", "hastane", "n", "The sick patient was rushed to the hospital.", "🏥"),
                VocabWord("pharmacy", "eczane", "n", "Buy medicine and bandages at the pharmacy.", "💊"),
                VocabWord("library", "kütüphane", "n", "Students borrow research books at the library.", "📚"),
                VocabWord("cinema", "sinema", "n", "Let's watch a comedy film at the cinema.", "🎬"),
                VocabWord("theatre", "tiyatro", "n", "Actors perform classical plays in the theatre.", "🎭"),
                VocabWord("museum", "müze", "n", "Ancient statues are exhibited in the city museum.", "🏛️"),
                VocabWord("bank", "banka", "n", "He withdrew money from the local bank branch.", "🏦"),
                VocabWord("post office", "postane", "n", "Send parcels and letters at the post office.", "🏤"),
                VocabWord("bakery", "fırın", "n", "Fresh bread smells wonderful at the bakery.", "🥖"),
                VocabWord("turn left", "sola dön", "phr", "Turn left at the traffic lights.", "⬅️"),
                VocabWord("turn right", "sağa dön", "phr", "Turn right after passing the bank.", "➡️"),
                VocabWord("go straight", "düz git", "phr", "Go straight along Atatürk Street.", "⬆️"),
                VocabWord("cross street", "karşıya geç", "phr", "Cross the street at the pedestrian zebra crossing.", "🚸"),
                VocabWord("map", "harita", "n", "Check the city map to find the museum.", "🗺️")
            )
        ),

        // Topic 21: Professions & Jobs
        EnglishUnit(
            id = "lvl3_u21_professions_jobs",
            grade = 103,
            unitNumber = 21,
            book = 1,
            title = "21. Professions & Jobs",
            turkishTitle = "Meslekler ve Görevler",
            emoji = "🧑‍⚕️",
            description = "Doktor, öğretmen, mühendis, itfaiyeci ve meslekler",
            words = listOf(
                VocabWord("doctor", "doktor", "n", "The doctor examines patients in the hospital.", "👨‍⚕️"),
                VocabWord("nurse", "hemşire", "n", "The caring nurse checked my body temperature.", "👩‍⚕️"),
                VocabWord("teacher", "öğretmen", "n", "The English teacher explained the grammar rule.", "👩‍🏫"),
                VocabWord("engineer", "mühendis", "n", "The civil engineer designed the new suspension bridge.", "👷"),
                VocabWord("architect", "mimar", "n", "An architect draws plans for modern houses.", "📐"),
                VocabWord("police officer", "polis memuru", "n", "The police officer stopped the speeding vehicle.", "👮"),
                VocabWord("firefighter", "itfaiyeci", "n", "The brave firefighter put out the forest fire.", "🧑‍🚒"),
                VocabWord("pilot", "pilot", "n", "A skilled pilot flies planes across oceans.", "👨‍✈️"),
                VocabWord("chef", "aşçı / şef", "n", "The master chef created a delicious recipe.", "🧑‍🍳"),
                VocabWord("vet", "veteriner", "n", "Take the injured cat to the animal vet clinic.", "🩺"),
                VocabWord("dentist", "diş hekimi", "n", "The dentist repaired the broken tooth painlessly.", "🦷"),
                VocabWord("farmer", "çiftçi", "n", "The hardworking farmer harvests organic wheat.", "🧑‍🌾"),
                VocabWord("driver", "şoför", "n", "The bus driver drove passengers safely to town.", "🚌"),
                VocabWord("mechanic", "tamirci / usta", "n", "The mechanic fixed the car engine quickly.", "🔧"),
                VocabWord("lawyer", "avukat", "n", "The defense lawyer spoke before the court judge.", "⚖️")
            )
        ),

        // Topic 22: Transport & Vehicles
        EnglishUnit(
            id = "lvl3_u22_transport_vehicles",
            grade = 103,
            unitNumber = 22,
            book = 1,
            title = "22. Transport & Vehicles",
            turkishTitle = "Ulaşım ve Taşıtlar",
            emoji = "✈️",
            description = "Kara, hava ve deniz ulaşım araçları, istasyonlar ve biletler",
            words = listOf(
                VocabWord("car", "otomobil / araba", "n", "Father parked the electric car in the garage.", "🚗"),
                VocabWord("bus", "otobüs", "n", "Take the public bus to reach the town center.", "🚌"),
                VocabWord("train", "tren", "n", "The high-speed train connects Ankara and Istanbul.", "🚆"),
                VocabWord("plane", "uçak", "n", "The passenger plane took off into the clouds.", "✈️"),
                VocabWord("bicycle", "bisiklet", "n", "Riding a bicycle is healthy and eco-friendly.", "🚲"),
                VocabWord("motorcycle", "motosiklet", "n", "Always wear a helmet when riding a motorcycle.", "🏍️"),
                VocabWord("taxi", "taksi", "n", "Call a yellow taxi to take you to the airport.", "🚕"),
                VocabWord("ambulance", "ambulans", "n", "The emergency ambulance rushed to save lives.", "🚑"),
                VocabWord("helicopter", "helikopter", "n", "The rescue helicopter landed on the hospital roof.", "🚁"),
                VocabWord("ship", "gemi", "n", "A large cargo ship crossed the Bosphorus strait.", "🚢"),
                VocabWord("boat", "tekne", "n", "Fishermen sailed their wooden boat into the bay.", "⛵"),
                VocabWord("underground", "metro", "n", "The underground metro is the fastest way in traffic.", "🚇"),
                VocabWord("ticket", "bilet", "n", "Show your train ticket to the inspector.", "🎫"),
                VocabWord("passenger", "yolcu", "n", "Every passenger must fasten their seat belt.", "🧳"),
                VocabWord("station", "istasyon / gar", "n", "Wait on platform two at the railway station.", "🚉"),
                VocabWord("airport", "havalimanı", "n", "Planes arrive and depart from the busy airport.", "🛫")
            )
        ),

        // Topic 23: Wild / Sea Animals & Habitats
        EnglishUnit(
            id = "lvl3_u23_wild_animals_habitats",
            grade = 103,
            unitNumber = 23,
            book = 1,
            title = "23. Wild / Sea Animals & Habitats",
            turkishTitle = "Vahşi ve Deniz Hayvanları & Yaşam Alanları",
            emoji = "🦁",
            description = "Aslan, kaplan, yunus, balina ve doğal yaşam alanları",
            words = listOf(
                VocabWord("lion", "aslan", "n", "The lion is celebrated as the king of beasts.", "🦁"),
                VocabWord("tiger", "kaplan", "n", "Tigers have beautiful orange and black stripes.", "🐅"),
                VocabWord("elephant", "fil", "n", "The huge elephant sprayed water with its trunk.", "🐘"),
                VocabWord("giraffe", "zürafa", "n", "The tall giraffe eats leaves from tree tops.", "🦒"),
                VocabWord("zebra", "zebra", "n", "Zebras have unique black and white striped coats.", "🦓"),
                VocabWord("monkey", "maymun", "n", "The playful monkey swung through the branches.", "🐒"),
                VocabWord("bear", "ayı", "n", "The brown bear hibernates during cold winter.", "🐻"),
                VocabWord("kangaroo", "kanguru", "n", "A mother kangaroo carries her joey in a pouch.", "🦘"),
                VocabWord("snake", "yılan", "n", "The green snake slithered through the grass.", "🐍"),
                VocabWord("dolphin", "yunus", "n", "Friendly dolphins leaped over the ocean waves.", "🐬"),
                VocabWord("whale", "balina", "n", "The blue whale is the largest mammal on Earth.", "🐋"),
                VocabWord("shark", "köpekbalığı", "n", "The great white shark has razor sharp teeth.", "🦈"),
                VocabWord("octopus", "ahtapot", "n", "An octopus has eight arms and three hearts.", "🐙"),
                VocabWord("sea turtle", "deniz kaplumbağası", "n", "Sea turtles lay their eggs on sandy beaches.", "🐢"),
                VocabWord("jungle", "balta girmemiş orman", "n", "Exotic birds live in the tropical jungle.", "🌴"),
                VocabWord("desert", "çöl", "n", "Camels can survive without water in the hot desert.", "🏜️"),
                VocabWord("ocean", "okyanus", "n", "The Pacific ocean is the deepest body of water.", "🌊"),
                VocabWord("habitat", "doğal yaşam alanı", "n", "Pollution threatens the natural habitat of wildlife.", "🏞️")
            )
        ),

        // Topic 24: Physical Appearance & Describing People
        EnglishUnit(
            id = "lvl3_u24_physical_appearance",
            grade = 103,
            unitNumber = 24,
            book = 1,
            title = "24. Physical Appearance & People",
            turkishTitle = "Fiziksel Görünüş ve İnsan Betimleme",
            emoji = "🧑",
            description = "Boy, kilo, saç ve göz renkleri, dış görünüş sıfatları",
            words = listOf(
                VocabWord("tall", "uzun boylu", "adj", "Basketball players are usually very tall.", "🦒"),
                VocabWord("short", "kısa boylu", "adj", "My little sister is short but very fast.", "🧍"),
                VocabWord("slim", "zayıf / ince yapılı", "adj", "She has a slim and athletic figure.", "💃"),
                VocabWord("plump", "tombul", "adj", "The baby has lovely chubby plump cheeks.", "👶"),
                VocabWord("young", "genç", "adj", "The young students are eager to learn English.", "🧒"),
                VocabWord("old", "yaşlı / eski", "adj", "My grandfather is seventy years old.", "👴"),
                VocabWord("handsome", "yakışıklı", "adj", "The handsome actor smiled at the camera.", "🤵"),
                VocabWord("beautiful", "güzel", "adj", "She looked stunning in that beautiful dress.", "👸"),
                VocabWord("blonde hair", "sarı saç", "phr", "She has wavy golden blonde hair.", "👱‍♀️"),
                VocabWord("dark hair", "koyu / siyah saç", "phr", "He has short straight dark hair.", "🧑"),
                VocabWord("curly hair", "kıvırcık saç", "phr", "Her bouncy curly hair looks lovely.", "👩‍🦱"),
                VocabWord("straight hair", "düz saç", "phr", "She brushed her long straight hair silky smooth.", "👩‍🦰"),
                VocabWord("blue eyes", "mavi gözler", "phr", "The sea captain has sparkling blue eyes.", "👀"),
                VocabWord("glasses", "gözlük", "n", "He wears reading glasses to read small font.", "👓"),
                VocabWord("beard", "sakal", "n", "My uncle grew a thick brown beard.", "🧔")
            )
        ),

        // Topic 25: Health & Illnesses
        EnglishUnit(
            id = "lvl3_u25_health_illnesses",
            grade = 103,
            unitNumber = 25,
            book = 1,
            title = "25. Health & Illnesses",
            turkishTitle = "Sağlık Sorunları ve Hastalıklar",
            emoji = "🤒",
            description = "Ateş, baş ağrısı, nezle ve doktora gitme kalıpları",
            words = listOf(
                VocabWord("fever", "yüksek ateş", "n", "He had a high fever and stayed in bed.", "🌡️"),
                VocabWord("headache", "baş ağrısı", "n", "Turn down the noise; I have a terrible headache.", "🤕"),
                VocabWord("stomachache", "karın / mide ağrısı", "n", "Eating too many green apples caused a stomachache.", "🤢"),
                VocabWord("toothache", "diş ağrısı", "n", "Visit the dentist if you feel a severe toothache.", "🦷"),
                VocabWord("cough", "öksürük / öksürmek", "v", "Cover your mouth when you cough or sneeze.", "😷"),
                VocabWord("cold", "soğuk algınlığı / nezle", "n", "Drink hot mint tea when you catch a cold.", "🤧"),
                VocabWord("flu", "grip", "n", "The winter flu spread through the school.", "🤒"),
                VocabWord("sore throat", "boğaz ağrısı", "n", "Honey and lemon relieve a painful sore throat.", "🧣"),
                VocabWord("sneeze", "hapşırmak", "v", "Say bless you when people sneeze.", "🤧"),
                VocabWord("medicine", "ilaç", "n", "Take the doctor's medicine with a glass of water.", "💊"),
                VocabWord("syrup", "öksürük şurubu", "n", "Take one spoonful of cough syrup before bed.", "🥄"),
                VocabWord("pill", "hap / tablet", "n", "Swallow the vitamin pill after your breakfast.", "💊"),
                VocabWord("take a rest", "dinlenmek", "phr", "You look exhausted; take a rest on the couch.", "🛋️"),
                VocabWord("visit a doctor", "doktora gitmek", "phr", "You should visit a doctor if symptoms persist.", "🏥")
            )
        ),

        // Topic 26: Sports, Fitness & Equipment
        EnglishUnit(
            id = "lvl3_u26_sports_equipment",
            grade = 103,
            unitNumber = 26,
            book = 1,
            title = "26. Sports, Fitness & Equipment",
            turkishTitle = "Spor Dalları, Fitness ve Ekipmanlar",
            emoji = "🏀",
            description = "Futbol, tenis, kask, raket, spor ayakkabıları ve fit kalma",
            words = listOf(
                VocabWord("football", "futbol", "n", "He scored the winning goal in the football match.", "⚽"),
                VocabWord("basketball", "basketbol", "n", "He leaped to dunk the orange basketball.", "🏀"),
                VocabWord("volleyball", "voleybol", "n", "We played beach volleyball on summer sand.", "🏐"),
                VocabWord("tennis", "tenis", "n", "Hit the yellow ball over the tennis net.", "🎾"),
                VocabWord("swimming", "yüzme", "n", "Swimming builds strong muscles and endurance.", "🏊"),
                VocabWord("skiing", "kayak sporu", "n", "We went skiing on the snowy Uludağ slopes.", "🎿"),
                VocabWord("archery", "okçuluk", "n", "Archery requires great patience and precision.", "🎯"),
                VocabWord("helmet", "kask", "n", "Always wear a protective safety helmet on a bicycle.", "⛑️"),
                VocabWord("racket", "raket", "n", "Grip the tennis racket firmly with both hands.", "🏸"),
                VocabWord("trainers", "spor ayakkabısı", "n", "Lace up your trainers before morning jogging.", "👟"),
                VocabWord("goggles", "yüzücü gözlüğü", "n", "Wear swim goggles to protect eyes under water.", "🥽"),
                VocabWord("goal", "gol / kale", "n", "The striker scored an amazing second-half goal.", "🥅"),
                VocabWord("stay fit", "formda kalmak", "phr", "Eat healthy food and exercise to stay fit.", "💪")
            )
        ),

        // Topic 27: Parties & Celebrations
        EnglishUnit(
            id = "lvl3_u27_parties_celebrations",
            grade = 103,
            unitNumber = 27,
            book = 1,
            title = "27. Parties & Celebrations",
            turkishTitle = "Partiler, Kutlamalar ve Doğum Günleri",
            emoji = "🎉",
            description = "Doğum günü partisi, davetiyeler, mumlar ve hediyeler",
            words = listOf(
                VocabWord("birthday party", "doğum günü partisi", "n", "We are throwing a surprise birthday party for Leo.", "🎂"),
                VocabWord("invitation", "davetiye", "n", "Send an invitation card to all your classmates.", "💌"),
                VocabWord("guests", "misafirler / konuklar", "n", "The party guests arrived carrying colorful balloons.", "👥"),
                VocabWord("candle", "mum", "n", "Make a wish and blow out each birthday candle.", "🕯️"),
                VocabWord("gift", "hediye", "n", "She unwrapped the shiny birthday gift with excitement.", "🎁"),
                VocabWord("present", "armağan / hediye", "n", "Thank you so much for this wonderful present.", "🎀"),
                VocabWord("clown", "palyaço", "n", "The funny circus clown juggled five red balls.", "🤡"),
                VocabWord("celebrate", "kutlamak", "v", "We gather to celebrate New Year's Eve together.", "🥳"),
                VocabWord("decorate", "süslemek", "v", "Decorate the living room with paper banners.", "🎊"),
                VocabWord("party hat", "parti şapkası", "n", "Everyone wore a pointed shiny party hat.", "🥳"),
                VocabWord("costume", "kostüm", "n", "He wore a superhero costume to the fancy dress party.", "🦸")
            )
        )
    )
}
