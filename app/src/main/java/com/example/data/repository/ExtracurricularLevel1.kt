package com.example.data.repository

import com.example.data.model.EnglishUnit
import com.example.data.model.VocabWord

object ExtracurricularLevel1 {

    val units: List<EnglishUnit> = listOf(
        // Topic 1: Colours & Numbers (1-20)
        EnglishUnit(
            id = "lvl1_u1_colours_numbers",
            grade = 101,
            unitNumber = 1,
            book = 1,
            title = "1. Colours & Numbers (1-20)",
            turkishTitle = "Renkler ve Sayılar (1-20)",
            emoji = "🎨",
            description = "Temel renkler ve 1'den 20'ye kadar sayılar",
            words = listOf(
                VocabWord("red", "kırmızı", "adj", "Apples and strawberries are red.", "🔴"),
                VocabWord("blue", "mavi", "adj", "The sky and the sea are blue.", "🔵"),
                VocabWord("green", "yeşil", "adj", "The grass in the park is green.", "🟢"),
                VocabWord("yellow", "sarı", "adj", "The bright sun is yellow.", "🟡"),
                VocabWord("orange", "turuncu", "adj", "Carrots and oranges are bright orange.", "🟠"),
                VocabWord("purple", "mor", "adj", "Grapes can be purple.", "🟣"),
                VocabWord("pink", "pembe", "adj", "She has a pink school bag.", "🌸"),
                VocabWord("black", "siyah", "adj", "The cat has shiny black fur.", "⚫"),
                VocabWord("white", "beyaz", "adj", "Fresh winter snow is white.", "⚪"),
                VocabWord("brown", "kahverengi", "adj", "Chocolate and tree trunks are brown.", "🟤"),
                VocabWord("one", "bir (1)", "num", "A bicycle has one bell.", "1️⃣"),
                VocabWord("two", "iki (2)", "num", "Birds have two wings.", "2️⃣"),
                VocabWord("three", "üç (3)", "num", "A triangle has three sides.", "3️⃣"),
                VocabWord("four", "dört (4)", "num", "A car has four wheels.", "4️⃣"),
                VocabWord("five", "beş (5)", "num", "We have five fingers on each hand.", "5️⃣"),
                VocabWord("six", "altı (6)", "num", "An insect has six legs.", "6️⃣"),
                VocabWord("seven", "yedi (7)", "num", "There are seven days in a week.", "7️⃣"),
                VocabWord("eight", "sekiz (8)", "num", "An octopus has eight arms.", "8️⃣"),
                VocabWord("nine", "dokuz (9)", "num", "A cat is said to have nine lives.", "9️⃣"),
                VocabWord("ten", "on (10)", "num", "We have ten toes on our feet.", "🔟"),
                VocabWord("eleven", "on bir (11)", "num", "A football team has eleven players.", "🔢"),
                VocabWord("twelve", "on iki (12)", "num", "There are twelve months in a year.", "🔢"),
                VocabWord("thirteen", "on üç (13)", "num", "The baker gave us thirteen fresh buns.", "🔢"),
                VocabWord("fifteen", "on beş (15)", "num", "Quarter of an hour is fifteen minutes.", "🔢"),
                VocabWord("twenty", "yirmi (20)", "num", "There are twenty students in our class.", "🔢")
            )
        ),

        // Topic 2: School Objects & Classroom Commands
        EnglishUnit(
            id = "lvl1_u2_school_objects",
            grade = 101,
            unitNumber = 2,
            book = 1,
            title = "2. School Objects & Classroom Commands",
            turkishTitle = "Okul Eşyaları ve Sınıf Yönergeleri",
            emoji = "🎒",
            description = "Kırtasiye eşyaları ve sınıfta kullanılan temel komutlar",
            words = listOf(
                VocabWord("pencil", "kurşun kalem", "n", "Can I borrow your pencil to write?", "✏️"),
                VocabWord("pen", "tükenmez kalem", "n", "Write your name with a blue pen.", "🖊️"),
                VocabWord("eraser", "silgi", "n", "Use an eraser to rub out the mistake.", "🧽"),
                VocabWord("ruler", "cetvel", "n", "Draw a straight line with a ruler.", "📏"),
                VocabWord("pencil case", "kalem kutusu", "n", "Put your pens into the pencil case.", "👝"),
                VocabWord("notebook", "defter", "n", "Write the grammar notes in your notebook.", "📓"),
                VocabWord("book", "kitap", "n", "Open your English book on page ten.", "📖"),
                VocabWord("school bag", "okul çantası", "n", "Pack your books into your school bag.", "🎒"),
                VocabWord("scissors", "makas", "n", "Cut the colored paper with scissors.", "✂️"),
                VocabWord("desk", "sıra / çalışma masası", "n", "Sit down at your desk quietly.", "🏫"),
                VocabWord("board", "yazı tahtası", "n", "Look at the teacher and the board.", "📋"),
                VocabWord("sharpener", "kalemtıraş", "n", "Sharpen your pencil with a sharpener.", "✏️"),
                VocabWord("stand up", "ayağa kalk", "phr", "Stand up when greeting the teacher.", "🧍"),
                VocabWord("sit down", "otur", "phr", "Sit down and open your notebooks.", "🪑"),
                VocabWord("listen", "dinle", "v", "Listen carefully to the audio track.", "👂"),
                VocabWord("raise hand", "el kaldır", "phr", "Raise your hand before asking a question.", "🙋"),
                VocabWord("quiet", "sessiz", "adj", "Please be quiet in the library.", "🤫"),
                VocabWord("write", "yazmak", "v", "Write the answer on the board.", "✍️")
            )
        ),

        // Topic 3: Toys & Games
        EnglishUnit(
            id = "lvl1_u3_toys_games",
            grade = 101,
            unitNumber = 3,
            book = 1,
            title = "3. Toys & Games",
            turkishTitle = "Oyuncaklar ve Oyunlar",
            emoji = "🧸",
            description = "Sevilen oyuncaklar ve çocuk oyunları",
            words = listOf(
                VocabWord("ball", "top", "n", "Kick the soccer ball into the goal.", "⚽"),
                VocabWord("doll", "oyuncak bebek", "n", "She brushes the hair of her favorite doll.", "🪆"),
                VocabWord("teddy bear", "oyuncak ayı", "n", "He sleeps hugging his soft teddy bear.", "🧸"),
                VocabWord("toy car", "oyuncak araba", "n", "The red toy car raced across the carpet.", "🚗"),
                VocabWord("kite", "uçurtma", "n", "Fly a colorful kite on a windy day.", "🪁"),
                VocabWord("puzzle", "yapboz", "n", "We solved a one-hundred piece puzzle.", "🧩"),
                VocabWord("robot", "robot", "n", "The toy robot can walk and flash lights.", "🤖"),
                VocabWord("balloon", "balon", "n", "The yellow balloon floated up into the air.", "🎈"),
                VocabWord("blocks", "yapı blokları", "n", "Build a high tower with wooden blocks.", "🧱"),
                VocabWord("board game", "kutu oyunu", "n", "We played a fun board game with family.", "🎲"),
                VocabWord("play", "oynamak", "v", "Children love to play in the playground.", "🎮"),
                VocabWord("jump rope", "ip atlama", "n", "She jumped rope twenty times without stopping.", "🪢"),
                VocabWord("toy train", "oyuncak tren", "n", "The toy train goes around the wooden track.", "🚂"),
                VocabWord("marbles", "misketler", "n", "Boys love playing with shiny marbles.", "🔮"),
                VocabWord("swing", "salıncak", "n", "She went high on the playground swing.", "🛝"),
                VocabWord("slide", "kaydırak", "n", "Children slide down quickly with joy.", "🛝"),
                VocabWord("hide and seek", "saklambaç", "n", "Let's play hide and seek behind the trees.", "🙈")
            )
        ),

        // Topic 4: Family Members
        EnglishUnit(
            id = "lvl1_u4_family_members",
            grade = 101,
            unitNumber = 4,
            book = 1,
            title = "4. Family Members",
            turkishTitle = "Aile Üyeleri",
            emoji = "👨‍👩‍👧‍👦",
            description = "Anne, baba, kardeşler ve akrabalar",
            words = listOf(
                VocabWord("mother", "anne", "n", "My mother is cooking dinner in the kitchen.", "👩"),
                VocabWord("father", "baba", "n", "My father is washing the family car.", "👨"),
                VocabWord("parents", "anne ve baba", "n", "My parents help me with my homework.", "🧑‍🤝‍🧑"),
                VocabWord("brother", "erkek kardeş", "n", "My older brother plays basketball very well.", "👦"),
                VocabWord("sister", "kız kardeş", "n", "My little sister is five years old.", "👧"),
                VocabWord("baby", "bebek", "n", "The cute baby is smiling in the cradle.", "👶"),
                VocabWord("grandfather", "büyükbaba / dede", "n", "My grandfather tells exciting historical stories.", "👴"),
                VocabWord("grandmother", "büyükanne / nine", "n", "My grandmother bakes sweet apple pies.", "👵"),
                VocabWord("uncle", "amca / dayı", "n", "My uncle lives in Izmir and visits us.", "👨‍🦰"),
                VocabWord("aunt", "hala / teyze", "n", "My aunt brought us lovely birthday gifts.", "👩‍🦰"),
                VocabWord("cousin", "kuzen", "n", "I play computer games with my cousin.", "🧑"),
                VocabWord("family", "aile", "n", "We are a big and happy family.", "👨‍👩‍👦"),
                VocabWord("love", "sevmek / sevgi", "v", "I love all my family members deeply.", "❤️"),
                VocabWord("son", "erkek evlat", "n", "He is the only son of the family.", "👦"),
                VocabWord("daughter", "kız evlat", "n", "Their daughter is studying at university.", "👧")
            )
        ),

        // Topic 5: Body Parts
        EnglishUnit(
            id = "lvl1_u5_body_parts",
            grade = 101,
            unitNumber = 5,
            book = 1,
            title = "5. Body Parts",
            turkishTitle = "Vücudumuzun Bölümleri",
            emoji = "👀",
            description = "Baş, göz, kulak, el ve ayaklar",
            words = listOf(
                VocabWord("head", "baş / kafa", "n", "Nod your head if you understand.", "🗣️"),
                VocabWord("hair", "saç", "n", "She has long curly brown hair.", "💇"),
                VocabWord("face", "yüz", "n", "Wash your face with cold water.", "😊"),
                VocabWord("eye", "göz", "n", "Close your eyes and listen to the song.", "👁️"),
                VocabWord("ear", "kulak", "n", "Rabbits have very long ears.", "👂"),
                VocabWord("nose", "burun", "n", "We smell flowers with our nose.", "👃"),
                VocabWord("mouth", "ağız", "n", "Open your mouth so the doctor can check.", "👄"),
                VocabWord("tooth", "diş", "n", "Brush every single tooth after meals.", "🦷"),
                VocabWord("teeth", "dişler", "n", "Clean teeth keep your smile bright.", "🪥"),
                VocabWord("arm", "kol", "n", "He lifted the heavy school bag with his arm.", "💪"),
                VocabWord("hand", "el", "n", "Wash your hands with soap before dinner.", "✋"),
                VocabWord("finger", "parmak", "n", "Point your finger at the correct picture.", "☝️"),
                VocabWord("leg", "bacak", "n", "Run fast using your strong legs.", "🦵"),
                VocabWord("foot", "ayak", "n", "Kick the football with your right foot.", "🦶"),
                VocabWord("feet", "ayaklar", "n", "Wipe your feet on the welcome mat.", "👣"),
                VocabWord("knee", "diz", "n", "Bend your knees during morning exercise.", "🦵"),
                VocabWord("shoulder", "omuz", "n", "He carried the backpack on his shoulder.", "🤷"),
                VocabWord("stomach", "mide / karın", "n", "My stomach rumbles when I am hungry.", "🤰")
            )
        ),

        // Topic 6: Animals (Pets & Common Farm Animals)
        EnglishUnit(
            id = "lvl1_u6_animals",
            grade = 101,
            unitNumber = 6,
            book = 1,
            title = "6. Animals (Pets & Farm Animals)",
            turkishTitle = "Evcil ve Çiftlik Hayvanları",
            emoji = "🐶",
            description = "Kedi, köpek, koyun, inek ve sevimli dostlarımız",
            words = listOf(
                VocabWord("cat", "kedi", "n", "The fluffy cat purred on the sofa.", "🐱"),
                VocabWord("dog", "köpek", "n", "The loyal dog barked at the stranger.", "🐶"),
                VocabWord("bird", "kuş", "n", "A colorful bird sang in the green tree.", "🐦"),
                VocabWord("rabbit", "tavşan", "n", "The white rabbit loves eating carrots.", "🐰"),
                VocabWord("fish", "balık", "n", "Goldfish can swim gracefully in the bowl.", "🐟"),
                VocabWord("turtle", "kaplumbağa", "n", "The slow turtle hid inside its shell.", "🐢"),
                VocabWord("cow", "inek", "n", "The black and white cow gives fresh milk.", "🐄"),
                VocabWord("horse", "at", "n", "He loves riding his brown horse in the field.", "🐎"),
                VocabWord("sheep", "koyun", "n", "Warm wool comes from the fluffy sheep.", "🐑"),
                VocabWord("goat", "keçi", "n", "The nimble goat climbed the steep hill.", "🐐"),
                VocabWord("chicken", "tavuk", "n", "The farm chicken laid two eggs today.", "🐔"),
                VocabWord("duck", "ördek", "n", "A yellow duck swam across the pond.", "🦆"),
                VocabWord("rooster", "horoz", "n", "The rooster crows loudly every morning.", "🐓"),
                VocabWord("donkey", "eşek", "n", "The donkey carried sacks of grain.", "🫏"),
                VocabWord("farm", "çiftlik", "n", "We visited our grandfather's animal farm.", "🚜"),
                VocabWord("pet", "evcil hayvan", "n", "Taking care of a pet is a big responsibility.", "🐾")
            )
        ),

        // Topic 7: Basic Food & Fruits
        EnglishUnit(
            id = "lvl1_u7_food_fruits",
            grade = 101,
            unitNumber = 7,
            book = 1,
            title = "7. Basic Food & Fruits",
            turkishTitle = "Temel Yiyecekler ve Meyveler",
            emoji = "🍎",
            description = "Meyveler, kahvaltılıklar ve lezzetli yiyecekler",
            words = listOf(
                VocabWord("apple", "elma", "n", "An apple a day keeps the doctor away.", "🍎"),
                VocabWord("banana", "muz", "n", "Monkeys love eating ripe yellow bananas.", "🍌"),
                VocabWord("orange", "portakal", "n", "Drink fresh orange juice for breakfast.", "🍊"),
                VocabWord("lemon", "limon", "n", "Squeeze fresh lemon juice into your salad.", "🍋"),
                VocabWord("strawberry", "çilek", "n", "Sweet red strawberries taste delicious.", "🍓"),
                VocabWord("grapes", "üzüm", "n", "Purple grapes grow on the green vine.", "🍇"),
                VocabWord("watermelon", "karpuz", "n", "Cold watermelon is great on hot summer days.", "🍉"),
                VocabWord("bread", "ekmek", "n", "He sliced the fresh loaf of bread.", "🍞"),
                VocabWord("cheese", "peynir", "n", "Mice and children love yellow cheese.", "🧀"),
                VocabWord("egg", "yumurta", "n", "Boil an egg for a healthy breakfast.", "🥚"),
                VocabWord("milk", "süt", "n", "Drink a glass of warm milk before sleep.", "🥛"),
                VocabWord("water", "su", "n", "Always drink clean fresh water every day.", "💧"),
                VocabWord("sandwich", "sandviç", "n", "She made a cheese and tomato sandwich.", "🥪"),
                VocabWord("pizza", "pizza", "n", "We ordered a delicious mushroom pizza.", "🍕"),
                VocabWord("cake", "pasta / kek", "n", "Blow out the candles on the birthday cake.", "🎂"),
                VocabWord("honey", "bal", "n", "Bees produce golden sweet honey.", "🍯"),
                VocabWord("butter", "tereyağı", "n", "Spread butter on the warm toasted bread.", "🧈")
            )
        ),

        // Topic 8: Feelings & Emotions
        EnglishUnit(
            id = "lvl1_u8_feelings_emotions",
            grade = 101,
            unitNumber = 8,
            book = 1,
            title = "8. Feelings & Emotions (Basic: happy, sad, angry...)",
            turkishTitle = "Duygular ve Ruh Halleri",
            emoji = "😊",
            description = "Mutlu, üzgün, kızgın ve temel duygusal ifadeler",
            words = listOf(
                VocabWord("happy", "mutlu", "adj", "The boy was happy when he saw the puppy.", "😊"),
                VocabWord("sad", "üzgün", "adj", "Don't feel sad, everything will be fine.", "😢"),
                VocabWord("angry", "kızgın / öfkeli", "adj", "Take a deep breath when you are angry.", "😠"),
                VocabWord("surprised", "şaşırmış", "adj", "She was surprised by the surprise birthday party.", "😲"),
                VocabWord("tired", "yorgun", "adj", "I feel very tired after running five miles.", "🥱"),
                VocabWord("scared", "korkmuş", "adj", "The little kitten was scared of the loud thunder.", "😨"),
                VocabWord("excited", "heyecanlı", "adj", "We are excited about our school trip tomorrow.", "🤩"),
                VocabWord("hungry", "aç", "adj", "Eat a banana if you are hungry.", "😋"),
                VocabWord("thirsty", "susamış", "adj", "Drink cold water if you are thirsty.", "🥤"),
                VocabWord("sick", "hasta", "adj", "He stayed home from school because he was sick.", "🤒"),
                VocabWord("bored", "canı sıkılmış", "adj", "Read a storybook if you feel bored.", "😑"),
                VocabWord("energetic", "enerjik", "adj", "Children feel energetic on sunny mornings.", "⚡"),
                VocabWord("proud", "gururlu", "adj", "Her parents were proud of her exam marks.", "🏆"),
                VocabWord("calm", "sakin", "adj", "Try to stay calm during the competition.", "🧘")
            )
        )
    )
}
