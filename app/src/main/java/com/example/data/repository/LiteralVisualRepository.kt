package com.example.data.repository

import com.example.R
import com.example.data.model.VocabWord

/**
 * Strict literal visual repository for Match Word to Picture (Resim - Kelime Eşleştirme).
 *
 * CRITICAL REQUIREMENTS:
 * 1. CURRICULUM INTEGRITY: Every unit strictly uses its assigned vocabulary words.
 * 2. STRICT LITERAL REPRESENTATION:
 *    - "wardrobe" -> closet/wardrobe with clothes (ic_word_wardrobe, NEVER door)
 *    - "carpet" -> carpet/rug on floor (ic_word_carpet, NEVER yarn ball)
 *    - "bookshelf" -> bookcase with shelves and books (ic_word_bookshelf)
 *    - "fat" -> chubby character illustration (ic_word_fat, NEVER hamburger)
 *    - "desert" -> sandy desert dunes landscape (ic_word_desert, NEVER camel)
 *    - "lake" -> blue lake landscape (ic_word_lake, NEVER sea wave)
 *    - "table" -> wooden table (ic_word_table, NEVER wood log)
 *    - "desk" -> school desk with chair (ic_word_desk, NEVER wood log)
 *    - "fridge" -> refrigerator (ic_word_fridge)
 *    - "cupboard" -> kitchen cupboard (ic_word_cupboard)
 *    - "canyon" -> canyon cliffs (ic_word_canyon)
 *    - "waterfall" -> waterfall (ic_word_waterfall)
 *    - "island" -> island in ocean (ic_word_island)
 *    - "river" -> river flowing through hills (ic_word_river)
 *    - "thin" / "slim" -> tall slender figure (ic_word_thin)
 */
object LiteralVisualRepository {

    data class LiteralVisual(
        val word: String,
        val turkish: String,
        val emoji: String,
        val drawableRes: Int? = null
    )

    // Dedicated custom vector drawables for words that require exact literal visual depictions
    private val customDrawables: Map<String, Int> = mapOf(
        "wardrobe" to R.drawable.ic_word_wardrobe,
        "closet" to R.drawable.ic_word_wardrobe,
        "carpet" to R.drawable.ic_word_carpet,
        "rug" to R.drawable.ic_word_carpet,
        "bookshelf" to R.drawable.ic_word_bookshelf,
        "bookcase" to R.drawable.ic_word_bookshelf,
        "fat" to R.drawable.ic_word_fat,
        "chubby" to R.drawable.ic_word_fat,
        "plump" to R.drawable.ic_word_fat,
        "desert" to R.drawable.ic_word_desert,
        "lake" to R.drawable.ic_word_lake,
        "table" to R.drawable.ic_word_table,
        "dining table" to R.drawable.ic_word_table,
        "desk" to R.drawable.ic_word_desk,
        "classroom desk" to R.drawable.ic_word_desk,
        "coffee table" to R.drawable.ic_word_desk,
        "thin" to R.drawable.ic_word_thin,
        "slim" to R.drawable.ic_word_thin,
        "fridge" to R.drawable.ic_word_fridge,
        "refrigerator" to R.drawable.ic_word_fridge,
        "cupboard" to R.drawable.ic_word_cupboard,
        "kitchen cupboard" to R.drawable.ic_word_cupboard,
        "canyon" to R.drawable.ic_word_canyon,
        "waterfall" to R.drawable.ic_word_waterfall,
        "island" to R.drawable.ic_word_island,
        "river" to R.drawable.ic_word_river
    )

    // Comprehensive verified literal 1-to-1 visual dictionary covering curriculum vocabulary
    private val literalEmojiMap: Map<String, Pair<String, String>> = mapOf(
        // Animals
        "cat" to Pair("🐱", "kedi"),
        "dog" to Pair("🐶", "köpek"),
        "puppy" to Pair("🐶", "yavru köpek"),
        "kitten" to Pair("🐱", "yavru kedi"),
        "lion" to Pair("🦁", "aslan"),
        "tiger" to Pair("🐯", "kaplan"),
        "elephant" to Pair("🐘", "fil"),
        "giraffe" to Pair("🦒", "zürafa"),
        "zebra" to Pair("🦓", "zebra"),
        "monkey" to Pair("🐵", "maymun"),
        "bear" to Pair("🐻", "ayı"),
        "polar bear" to Pair("🐻‍❄️", "kutup ayısı"),
        "panda" to Pair("🐼", "panda"),
        "rabbit" to Pair("🐰", "tavşan"),
        "turtle" to Pair("🐢", "kaplumbağa"),
        "sea turtle" to Pair("🐢", "deniz kaplumbağası"),
        "fish" to Pair("🐟", "balık"),
        "dolphin" to Pair("🐬", "yunus"),
        "shark" to Pair("🦈", "köpekbalığı"),
        "whale" to Pair("🐳", "balina"),
        "octopus" to Pair("🐙", "ahtapot"),
        "crab" to Pair("🦀", "yengeç"),
        "duck" to Pair("🦆", "ördek"),
        "chicken" to Pair("🐔", "tavuk"),
        "rooster" to Pair("🐓", "horoz"),
        "penguin" to Pair("🐧", "penguen"),
        "horse" to Pair("🐴", "at"),
        "cow" to Pair("🐮", "inek"),
        "pig" to Pair("🐷", "domuz"),
        "sheep" to Pair("🐑", "koyun"),
        "goat" to Pair("🐐", "keçi"),
        "mouse" to Pair("🐭", "fare"),
        "frog" to Pair("🐸", "kurbağa"),
        "snake" to Pair("🐍", "yılan"),
        "spider" to Pair("🕷️", "örümcek"),
        "bee" to Pair("🐝", "arı"),
        "butterfly" to Pair("🦋", "kelebek"),
        "ant" to Pair("🐜", "karınca"),
        "snail" to Pair("🐌", "salyangoz"),
        "fox" to Pair("🦊", "tilki"),
        "wolf" to Pair("🐺", "kurt"),
        "camel" to Pair("🐪", "deve"),
        "kangaroo" to Pair("🦘", "kanguru"),
        "crocodile" to Pair("🐊", "timsah"),
        "owl" to Pair("🦉", "baykuş"),
        "parrot" to Pair("🦜", "papağan"),
        "eagle" to Pair("🦅", "kartal"),
        "bird" to Pair("🐦", "kuş"),
        "ladybird" to Pair("🐞", "uğur böceği"),
        "bat" to Pair("🦇", "yarasa"),
        "hedgehog" to Pair("🦔", "kirpi"),
        "squirrel" to Pair("🐿️", "sincap"),
        "donkey" to Pair("🫏", "eşek"),
        "hippo" to Pair("🦛", "su aygırı"),
        "rhino" to Pair("🦏", "gergedan"),
        "leopard" to Pair("🐆", "leopar"),
        "cheetah" to Pair("🐆", "çita"),

        // Fruits & Vegetables
        "apple" to Pair("🍎", "elma"),
        "banana" to Pair("🍌", "muz"),
        "orange" to Pair("🍊", "portakal"),
        "lemon" to Pair("🍋", "limon"),
        "watermelon" to Pair("🍉", "karpuz"),
        "melon" to Pair("🍈", "kavun"),
        "grapes" to Pair("🍇", "üzüm"),
        "strawberry" to Pair("🍓", "çilek"),
        "cherry" to Pair("🍒", "kiraz"),
        "peach" to Pair("🍑", "şeftali"),
        "pineapple" to Pair("🍍", "ananas"),
        "kiwi" to Pair("🥝", "kivi"),
        "pear" to Pair("🍐", "armut"),
        "plum" to Pair("🫐", "erik"),
        "fig" to Pair("🫐", "incir"),
        "tomato" to Pair("🍅", "domates"),
        "potato" to Pair("🥔", "patates"),
        "carrot" to Pair("🥕", "havuç"),
        "corn" to Pair("🌽", "mısır"),
        "onion" to Pair("🧅", "soğan"),
        "garlic" to Pair("🧄", "sarımsak"),
        "mushroom" to Pair("🍄", "mantar"),
        "broccoli" to Pair("🥦", "brokoli"),
        "cucumber" to Pair("🥒", "salatalık"),
        "cabbage" to Pair("🥬", "lahana"),
        "lettuce" to Pair("🥬", "marul"),
        "eggplant" to Pair("🍆", "patlıcan"),
        "pepper" to Pair("🫑", "biber"),
        "peas" to Pair("🫛", "bezelye"),

        // Foods & Drinks
        "bread" to Pair("🍞", "ekmek"),
        "cheese" to Pair("🧀", "peynir"),
        "egg" to Pair("🥚", "yumurta"),
        "eggs" to Pair("🥚", "yumurtalar"),
        "pizza" to Pair("🍕", "pizza"),
        "hamburger" to Pair("🍔", "hamburger"),
        "burger" to Pair("🍔", "hamburger"),
        "sandwich" to Pair("🥪", "sandviç"),
        "cookie" to Pair("🍪", "kurabiye"),
        "biscuit" to Pair("🍪", "bisküvi"),
        "cake" to Pair("🎂", "pasta / kek"),
        "cupcake" to Pair("🧁", "kapkek"),
        "ice cream" to Pair("🍦", "dondurma"),
        "milk" to Pair("🥛", "süt"),
        "water" to Pair("💧", "su"),
        "tea" to Pair("☕", "çay"),
        "coffee" to Pair("☕", "kahve"),
        "juice" to Pair("🧃", "meyve suyu"),
        "orange juice" to Pair("🍊", "portakal suyu"),
        "lemonade" to Pair("🍋", "limonata"),
        "soup" to Pair("🍲", "çorba"),
        "salad" to Pair("🥗", "salata"),
        "honey" to Pair("🍯", "bal"),
        "butter" to Pair("🧈", "tereyağı"),
        "pasta" to Pair("🍝", "makarna"),
        "rice" to Pair("🍚", "pirinç / pilav"),
        "popcorn" to Pair("🍿", "patlamış mısır"),
        "chocolate" to Pair("🍫", "çikolata"),
        "lollipop" to Pair("🍭", "lolipop"),
        "candy" to Pair("🍬", "şekerleme"),
        "pancake" to Pair("🥞", "krep"),
        "toast" to Pair("🥪", "tost"),
        "sausage" to Pair("🌭", "sosis"),
        "meat" to Pair("🥩", "et"),
        "chicken meat" to Pair("🍗", "tavuk eti"),

        // Vehicles & Transport
        "car" to Pair("🚗", "araba"),
        "bus" to Pair("🚌", "otobüs"),
        "taxi" to Pair("🚕", "taksi"),
        "train" to Pair("🚂", "tren"),
        "airplane" to Pair("✈️", "uçak"),
        "plane" to Pair("✈️", "uçak"),
        "helicopter" to Pair("🚁", "helikopter"),
        "rocket" to Pair("🚀", "roket"),
        "bicycle" to Pair("🚲", "bisiklet"),
        "bike" to Pair("🚲", "bisiklet"),
        "motorcycle" to Pair("🏍️", "motosiklet"),
        "ship" to Pair("🚢", "gemi"),
        "boat" to Pair("⛵", "tekne / bot"),
        "tractor" to Pair("🚜", "traktör"),
        "truck" to Pair("🚚", "kamyon"),
        "ambulance" to Pair("🚑", "ambulans"),
        "fire engine" to Pair("🚒", "itfaiye aracı"),
        "fire truck" to Pair("🚒", "itfaiye aracı"),
        "police car" to Pair("🚓", "polis arabası"),
        "van" to Pair("🚐", "minibüs"),
        "subway" to Pair("🚇", "metro"),

        // School & Stationery
        "book" to Pair("📖", "kitap"),
        "books" to Pair("📚", "kitaplar"),
        "notebook" to Pair("📓", "defter"),
        "pencil" to Pair("✏️", "kurşun kalem"),
        "pen" to Pair("🖊️", "tükenmez kalem"),
        "pencil case" to Pair("👝", "kalemlik"),
        "eraser" to Pair("🧼", "silgi"),
        "rubber" to Pair("🧼", "silgi"),
        "ruler" to Pair("📏", "cetvel"),
        "scissors" to Pair("✂️", "makas"),
        "school bag" to Pair("🎒", "okul çantası"),
        "backpack" to Pair("🎒", "sırt çantası"),
        "crayon" to Pair("🖍️", "pastel boya"),
        "crayons" to Pair("🖍️", "pastel boyalar"),
        "sharpener" to Pair("✏️", "kalemtıraş"),
        "pencil sharpener" to Pair("✏️", "kalemtıraş"),
        "dictionary" to Pair("📕", "sözlük"),
        "glue" to Pair("🧴", "yapıştırıcı"),
        "computer" to Pair("💻", "bilgisayar"),
        "laptop" to Pair("💻", "dizüstü bilgisayar"),
        "tablet" to Pair("📱", "tablet"),
        "calculator" to Pair("🧮", "hesap makinesi"),

        // Clothing & Accessories
        "t-shirt" to Pair("👕", "tişört"),
        "shirt" to Pair("👔", "gömlek"),
        "dress" to Pair("👗", "elbise"),
        "skirt" to Pair("👗", "etek"),
        "trousers" to Pair("👖", "pantolon"),
        "pants" to Pair("👖", "pantolon"),
        "jeans" to Pair("👖", "kot pantolon"),
        "shorts" to Pair("🩳", "şort"),
        "socks" to Pair("🧦", "çorap"),
        "shoes" to Pair("👟", "ayakkabı"),
        "trainers" to Pair("👟", "spor ayakkabı"),
        "sneakers" to Pair("👟", "spor ayakkabı"),
        "boots" to Pair("👢", "bot / çizme"),
        "hat" to Pair("🧢", "şapka"),
        "cap" to Pair("🧢", "şapka / kep"),
        "coat" to Pair("🧥", "kaban / mont"),
        "jacket" to Pair("🧥", "ceket"),
        "sweater" to Pair("🧶", "kazak"), // for sweater knitted item
        "scarf" to Pair("🧣", "atkı"),
        "gloves" to Pair("🧤", "eldiven"),
        "sunglasses" to Pair("🕶️", "güneş gözlüğü"),
        "umbrella" to Pair("☂️", "şemsiye"),
        "tie" to Pair("👔", "kravat"),
        "belt" to Pair("🪢", "kemer"),
        "watch" to Pair("⌚", "kol saati"),
        "ring" to Pair("💍", "yüzük"),
        "glasses" to Pair("👓", "gözlük"),
        "crown" to Pair("👑", "taç"),
        "pyjamas" to Pair("👕", "pijama"),
        "slippers" to Pair("🩴", "terlik"),

        // House & Furniture & Objects
        "bed" to Pair("🛏️", "yatak"),
        "chair" to Pair("🪑", "sandalye"),
        "sofa" to Pair("🛋️", "kanepe / koltuk"),
        "armchair" to Pair("🪑", "tekli koltuk"),
        "door" to Pair("🚪", "kapı"), // only literal door!
        "window" to Pair("🪟", "pencere"),
        "clock" to Pair("⏰", "saat"),
        "alarm clock" to Pair("⏰", "çalar saat"),
        "lamp" to Pair("💡", "lamba"),
        "television" to Pair("📺", "televizyon"),
        "tv" to Pair("📺", "televizyon"),
        "radio" to Pair("📻", "radyo"),
        "phone" to Pair("📱", "telefon"),
        "key" to Pair("🔑", "anahtar"),
        "candle" to Pair("🕯️", "mum"),
        "mirror" to Pair("🪞", "ayna"),
        "blanket" to Pair("🛌", "battaniye"),
        "pillow" to Pair("🛏️", "yastık"),
        "curtain" to Pair("🪟", "perde"),
        "soap" to Pair("🧼", "sabun"),
        "toothbrush" to Pair("🪥", "diş fırçası"),
        "toothpaste" to Pair("🪥", "diş macunu"),
        "towel" to Pair("🧖", "havlu"),
        "shampoo" to Pair("🧴", "şampuan"),
        "toilet" to Pair("🚽", "tuvalet"),
        "bathtub" to Pair("🛁", "küvet"),
        "shower" to Pair("🚿", "duş"),
        "box" to Pair("📦", "kutu"),
        "gift" to Pair("🎁", "hediye"),
        "present" to Pair("🎁", "hediye"),
        "balloon" to Pair("🎈", "balon"),
        "kettle" to Pair("🫖", "su ısıtıcısı"),
        "cup" to Pair("☕", "fincan / kupa"),
        "glass" to Pair("🥛", "bardak"),
        "bottle" to Pair("🍾", "şişe"),
        "plate" to Pair("🍽️", "tabak"),
        "fork" to Pair("🍴", "çatal"),
        "spoon" to Pair("🥄", "kaşık"),
        "knife" to Pair("🔪", "bıçak"),
        "pan" to Pair("🍳", "tava"),
        "pot" to Pair("🍲", "tencere"),
        "bowl" to Pair("🥣", "kase"),
        "house" to Pair("🏠", "ev"),
        "tent" to Pair("⛺", "çadır"),
        "guitar" to Pair("🎸", "gitar"),
        "piano" to Pair("🎹", "piyano"),
        "drum" to Pair("🥁", "davul"),
        "violin" to Pair("🎻", "keman"),
        "bell" to Pair("🔔", "zil"),
        "ladder" to Pair("🪜", "merdiven"),
        "flashlight" to Pair("🔦", "el feneri"),
        "torch" to Pair("🔦", "el feneri"),
        "camera" to Pair("📷", "fotoğraf makinesi"),
        "telescope" to Pair("🔭", "teleskop"),
        "microscope" to Pair("🔬", "mikroskop"),
        "magnet" to Pair("🧲", "mıknatıs"),
        "bandage" to Pair("🩹", "yara bandı"),
        "pill" to Pair("💊", "hap"),
        "medicine" to Pair("💊", "ilaç"),

        // Sports & Activities
        "ball" to Pair("⚽", "top"),
        "football" to Pair("⚽", "futbol"),
        "basketball" to Pair("🏀", "basketbol"),
        "volleyball" to Pair("🏐", "voleybol"),
        "tennis" to Pair("🎾", "tenis"),
        "tennis ball" to Pair("🎾", "tenis topu"),
        "helmet" to Pair("⛑️", "kask"),
        "racket" to Pair("🏸", "raket"),
        "swimming" to Pair("🏊", "yüzme"),
        "running" to Pair("🏃", "koşu"),
        "cycling" to Pair("🚴", "bisiklete binme"),
        "skating" to Pair("⛸️", "paten kayma"),
        "skiing" to Pair("⛷️", "kayak yapma"),
        "climbing" to Pair("🧗", "tırmanış"),

        // Nature, Space & Weather
        "sun" to Pair("☀️", "güneş"),
        "moon" to Pair("🌙", "ay"),
        "star" to Pair("⭐️", "yıldız"),
        "earth" to Pair("🌍", "dünya"),
        "planet" to Pair("🪐", "gezegen"),
        "tree" to Pair("🌳", "ağaç"),
        "flower" to Pair("🌸", "çiçek"),
        "rose" to Pair("🌹", "gül"),
        "sunflower" to Pair("🌻", "ayçiçeği"),
        "leaf" to Pair("🍃", "yaprak"),
        "forest" to Pair("🌲", "orman"),
        "mountain" to Pair("⛰️", "dağ"),
        "hill" to Pair("⛰️", "tepe"),
        "beach" to Pair("🏖️", "plaj / kumsal"),
        "sea" to Pair("🌊", "deniz"),
        "ocean" to Pair("🌊", "okyanus"),
        "wave" to Pair("🌊", "dalga"),
        "rainbow" to Pair("🌈", "gökkuşağı"),
        "rain" to Pair("🌧️", "yağmur"),
        "rainy" to Pair("🌧️", "yağmurlu"),
        "snow" to Pair("❄️", "kar"),
        "snowy" to Pair("❄️", "karlı"),
        "cloud" to Pair("☁️", "bulut"),
        "cloudy" to Pair("☁️", "bulutlu"),
        "windy" to Pair("💨", "rüzgarlı"),
        "foggy" to Pair("🌫️", "sisli"),
        "stormy" to Pair("⛈️", "fırtınalı"),
        "hot" to Pair("🥵", "sıcak"),
        "cold" to Pair("🥶", "soğuk"),

        // People & Professions
        "doctor" to Pair("👨‍⚕️", "doktor"),
        "nurse" to Pair("👩‍⚕️", "hemşire"),
        "teacher" to Pair("👩‍🏫", "öğretmen"),
        "student" to Pair("🧑‍🎓", "öğrenci"),
        "police officer" to Pair("👮", "polis memuru"),
        "police" to Pair("👮", "polis"),
        "firefighter" to Pair("👨‍🚒", "itfaiyeci"),
        "fireman" to Pair("👨‍🚒", "itfaiyeci"),
        "pilot" to Pair("👨‍✈️", "pilot"),
        "chef" to Pair("👨‍🍳", "aşçı / şef"),
        "cook" to Pair("👨‍🍳", "aşçı"),
        "farmer" to Pair("👨‍🌾", "çiftçi"),
        "dentist" to Pair("🦷", "diş hekimi"),
        "astronaut" to Pair("👨‍🚀", "astronot"),
        "scientist" to Pair("🔬", "bilim insanı"),
        "artist" to Pair("🎨", "sanatçı"),
        "singer" to Pair("🎤", "şarkıcı"),
        "baby" to Pair("👶", "bebek"),
        "boy" to Pair("👦", "erkek çocuk"),
        "girl" to Pair("👧", "kız çocuk"),
        "mother" to Pair("👩", "anne"),
        "father" to Pair("👨", "baba"),
        "family" to Pair("👨‍👩‍👧", "aile"),

        // Feelings & Physical traits
        "happy" to Pair("😊", "mutlu"),
        "sad" to Pair("😢", "üzgün"),
        "angry" to Pair("😡", "kızgın"),
        "scared" to Pair("😨", "korkmuş"),
        "surprised" to Pair("😲", "şaşırmış"),
        "tired" to Pair("🥱", "yorgun"),
        "hungry" to Pair("😋", "aç / acıkmış"),
        "thirsty" to Pair("🥤", "susamış"),
        "tall" to Pair("🦒", "uzun boylu"),
        "short" to Pair("📏", "kısa boylu"),
        "strong" to Pair("💪", "güçlü"),
        "beard" to Pair("🧔", "sakal"),
        "moustache" to Pair("👨", "bıyık"),
        "eye" to Pair("👁️", "göz"),
        "eyes" to Pair("👀", "gözler"),
        "ear" to Pair("👂", "kulak"),
        "ears" to Pair("👂", "kulaklar"),
        "nose" to Pair("👃", "burun"),
        "mouth" to Pair("👄", "ağız"),
        "teeth" to Pair("🦷", "dişler"),
        "tooth" to Pair("🦷", "diş"),
        "hand" to Pair("✋", "el"),
        "foot" to Pair("🦶", "ayak")
    )

    /**
     * Resolves the exact literal visual for a unit's target vocabulary word.
     * Guaranteed rules:
     * 1. If the word has a custom vector drawable (e.g. wardrobe, carpet, bookshelf, fat, desert, lake, table, desk),
     *    it returns that exact drawable.
     * 2. If the word is in the verified literal dictionary, it returns the verified literal emoji.
     * 3. If word.emoji is already a non-metaphorical, direct emoji, it preserves it.
     */
    fun resolveVisual(wordItem: VocabWord): LiteralVisual {
        val lower = wordItem.english.lowercase().trim()

        // 1. Exact custom vector drawable takes highest priority
        val drawable = customDrawables[lower]
        if (drawable != null) {
            val tr = if (wordItem.turkish.isNotBlank()) wordItem.turkish else lower
            return LiteralVisual(wordItem.english, tr, "🖼️", drawable)
        }

        // 2. Exact literal visual from dictionary
        val fromMap = literalEmojiMap[lower]
        if (fromMap != null) {
            val tr = if (wordItem.turkish.isNotBlank()) wordItem.turkish else fromMap.second
            return LiteralVisual(wordItem.english, tr, fromMap.first, null)
        }

        // Check if lower contains any key (e.g. "red apple" -> apple)
        for ((key, pair) in literalEmojiMap) {
            if (lower.split(" ", "-").contains(key)) {
                if (pair.first == "🚪" && lower != "door") continue
                if (pair.first == "🐪" && lower != "camel") continue
                if (pair.first == "🍔" && lower != "hamburger" && lower != "burger") continue
                val tr = if (wordItem.turkish.isNotBlank()) wordItem.turkish else pair.second
                return LiteralVisual(wordItem.english, tr, pair.first, null)
            }
        }

        // 3. Fallback to wordItem.emoji if valid and not a banned metaphorical emoji
        val emoji = wordItem.emoji.trim()
        val isBannedEmoji = emoji in setOf("✨", "💡", "📌", "🏷️", "💼", "❓", "❗", "👍", "👎", "🤝", "🤫")
        val isMetaphorMismatch =
            (emoji == "🚪" && lower != "door") ||
            (emoji == "🐪" && lower != "camel") ||
            (emoji == "🍔" && lower != "hamburger" && lower != "burger") ||
            (emoji == "🧶" && lower != "yarn" && lower != "sweater") ||
            (emoji == "🪵" && lower != "wood" && lower != "log") ||
            (emoji == "🐼" && lower != "panda") ||
            (emoji == "🌊" && (lower == "lake" || lower == "river")) ||
            (lower == "carpet") ||
            (lower == "wardrobe") ||
            (lower == "desert") ||
            (lower == "lake") ||
            (lower == "table") ||
            (lower == "desk") ||
            (lower == "fat")

        if (emoji.isNotBlank() && !isBannedEmoji && !isMetaphorMismatch) {
            return LiteralVisual(wordItem.english, wordItem.turkish, emoji, null)
        }

        // 4. Default clean iconic visual based on part of speech or noun
        val defaultEmoji = when (wordItem.partOfSpeech.lowercase().trim()) {
            "v" -> "🏃"
            "adj" -> "⭐"
            else -> "📘"
        }
        return LiteralVisual(wordItem.english, wordItem.turkish, defaultEmoji, null)
    }

    fun hasCustomDrawable(word: String): Boolean = customDrawables.containsKey(word.lowercase().trim())
    fun hasLiteralVisual(word: String): Boolean = literalEmojiMap.containsKey(word.lowercase().trim())

    /**
     * Checks if a word is eligible as a verified visual item.
     */
    fun isEligibleWord(word: String): Boolean {
        val lower = word.lowercase().trim()
        if (lower.startsWith("how ") || lower.startsWith("what ") || lower.startsWith("where ") || lower.startsWith("why ")) {
            return false
        }
        if (lower in setOf("always", "sometimes", "never", "usually", "often", "rarely", "seldom")) {
            return false
        }
        return true
    }
}
