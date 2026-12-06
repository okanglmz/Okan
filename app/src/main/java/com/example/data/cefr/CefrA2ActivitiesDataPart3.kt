package com.example.data.cefr

import com.example.data.model.BlankFillItem
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.InlineChoiceItem

// ==========================================
// A2 Topic 15: The Countryside
// ==========================================

val a2Topic15BlankFill1WordBank = listOf(
    "barn", "cottage", "crops", "farm", "farmhouse",
    "fence", "forest", "hill", "path", "pond"
)

val a2Topic15BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_a2_t15_bf1_1",
        label = "1.",
        beforeBlank = "The tractor and bales of dry hay are kept safely inside the ",
        afterBlank = ".",
        correctAnswer = "barn",
        hintTr = "ahır / samanlık",
        emoji = "🏚️"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf1_2",
        label = "2.",
        beforeBlank = "We spent our summer holiday in a charming little stone ",
        afterBlank = " by the river.",
        correctAnswer = "cottage",
        hintTr = "kır evi / şirin kulübe",
        emoji = "🛖"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf1_3",
        label = "3.",
        beforeBlank = "The farmers expect a rich harvest of wheat and corn ",
        afterBlank = " this autumn.",
        correctAnswer = "crops",
        hintTr = "ekinler / mahsul",
        emoji = "🌽"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf1_4",
        label = "4.",
        beforeBlank = "She bought fresh eggs and organic milk directly from the local dairy ",
        afterBlank = ".",
        correctAnswer = "farm",
        hintTr = "çiftlik",
        emoji = "🚜"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf1_5",
        label = "5.",
        beforeBlank = "The farmer and his family gathered around the warm fireplace inside the old ",
        afterBlank = ".",
        correctAnswer = "farmhouse",
        hintTr = "çiftlik evi",
        emoji = "🏠"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf1_6",
        label = "6.",
        beforeBlank = "The horses couldn't jump over the high wooden ",
        afterBlank = " around the paddock.",
        correctAnswer = "fence",
        hintTr = "çit",
        emoji = "🪵"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf1_7",
        label = "7.",
        beforeBlank = "The Amazon is the largest and densest tropical rain ",
        afterBlank = " on Earth.",
        correctAnswer = "forest",
        hintTr = "orman",
        emoji = "🌲"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf1_8",
        label = "8.",
        beforeBlank = "We walked up to the top of the grassy ",
        afterBlank = " to watch the sunrise.",
        correctAnswer = "hill",
        hintTr = "tepe",
        emoji = "⛰️"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf1_9",
        label = "9.",
        beforeBlank = "Follow the narrow stone ",
        afterBlank = " that leads through the garden to the beach.",
        correctAnswer = "path",
        hintTr = "patika / yürüyüş yolu",
        emoji = "🥾"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf1_10",
        label = "10.",
        beforeBlank = "A mother duck swam peacefully across the still ",
        afterBlank = " with her ducklings.",
        correctAnswer = "pond",
        hintTr = "gölet",
        emoji = "🦆"
    )
)

val a2Topic15BlankFill2WordBank = listOf(
    "field", "lake", "mountain", "nature", "river",
    "stream", "valley", "village", "wildlife", "wood"
)

val a2Topic15BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_a2_t15_bf2_1",
        label = "1.",
        beforeBlank = "Sheep and cows were happily grazing in the open green ",
        afterBlank = ".",
        correctAnswer = "field",
        hintTr = "tarla / çayır",
        emoji = "🌾"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf2_2",
        label = "2.",
        beforeBlank = "Lake Como is a famous deep freshwater ",
        afterBlank = " surrounded by high hills in Italy.",
        correctAnswer = "lake",
        hintTr = "göl",
        emoji = "🛶"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf2_3",
        label = "3.",
        beforeBlank = "Mount Fuji is a majestic snow-capped ",
        afterBlank = " located in Japan.",
        correctAnswer = "mountain",
        hintTr = "dağ",
        emoji = "🏔️"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf2_4",
        label = "4.",
        beforeBlank = "Spending time outdoors in ",
        afterBlank = " helps reduce daily stress and anxiety.",
        correctAnswer = "nature",
        hintTr = "doğa / tabiat",
        emoji = "🌿"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf2_5",
        label = "5.",
        beforeBlank = "The Nile is celebrated as the longest ",
        afterBlank = " flowing into the Mediterranean.",
        correctAnswer = "river",
        hintTr = "nehir / ırmak",
        emoji = "🌊"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf2_6",
        label = "6.",
        beforeBlank = "Cold fresh water flowed gently down the rocky mountain ",
        afterBlank = ".",
        correctAnswer = "stream",
        hintTr = "dere / çay",
        emoji = "💧"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf2_7",
        label = "7.",
        beforeBlank = "A peaceful river winds its way through the green ",
        afterBlank = " between two high hills.",
        correctAnswer = "valley",
        hintTr = "vadi",
        emoji = "🏞️"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf2_8",
        label = "8.",
        beforeBlank = "She grew up in a quiet coastal fishing ",
        afterBlank = " where everyone knows each other.",
        correctAnswer = "village",
        hintTr = "köy",
        emoji = "🏡"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf2_9",
        label = "9.",
        beforeBlank = "The national park was created to protect endangered species of ",
        afterBlank = ".",
        correctAnswer = "wildlife",
        hintTr = "yaban hayatı",
        emoji = "🦊"
    ),
    BlankFillItem(
        id = "cefr_a2_t15_bf2_10",
        label = "10.",
        beforeBlank = "We collected dry fallen branches for firewood in the small ",
        afterBlank = " behind our garden.",
        correctAnswer = "wood",
        hintTr = "koruluk / küçük orman",
        emoji = "🪵"
    )
)

val a2Topic15TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_a2_t15_q1_1",
        unitTitle = "The Countryside",
        questionText = "1. What is a low area of land between mountains or hills called?",
        optionA = "hill",
        optionB = "valley",
        optionC = "fence",
        optionD = "barn",
        correctOption = "B",
        explanation = "Dağlar ya da tepeler arasındaki alçak arazi: 'valley' (vadi).",
        illustrationEmoji = "🏞️"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q1_2",
        unitTitle = "The Countryside",
        questionText = "2. A large area of land covered with tall trees and plants is a ______.",
        optionA = "forest",
        optionB = "pond",
        optionC = "path",
        optionD = "cottage",
        correctOption = "A",
        explanation = "Ağaçlarla kaplı geniş alan: 'forest' (orman).",
        illustrationEmoji = "🌲"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q1_3",
        unitTitle = "The Countryside",
        questionText = "3. A small body of still water, often found in a garden or public park, is a ______.",
        optionA = "river",
        optionB = "mountain",
        optionC = "pond",
        optionD = "field",
        correctOption = "C",
        explanation = "Bahçe veya parkta bulunan küçük durgun su birikintisi: 'pond' (gölet).",
        illustrationEmoji = "🦆"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q1_4",
        unitTitle = "The Countryside",
        questionText = "4. Plants grown on a farm in large quantities, such as wheat, corn, or potatoes, are called ______.",
        optionA = "crops",
        optionB = "woods",
        optionC = "fences",
        optionD = "streams",
        correctOption = "A",
        explanation = "Tarlada yetiştirilen tarım ürünleri ve mahsul: 'crops'.",
        illustrationEmoji = "🌽"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q1_5",
        unitTitle = "The Countryside",
        questionText = "5. A large farm building used for keeping animals or storing tractors and hay is a ______.",
        optionA = "cottage",
        optionB = "farmhouse",
        optionC = "barn",
        optionD = "village",
        correctOption = "C",
        explanation = "Çiftlikte hayvanların kaldığı ya da saman ve makinelerin konduğu yapı: 'barn' (ahır/samanlık).",
        illustrationEmoji = "🏚️"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q1_6",
        unitTitle = "The Countryside",
        questionText = "6. A structure made of wood or wire that surrounds an area of land to keep animals inside is a ______.",
        optionA = "path",
        optionB = "fence",
        optionC = "valley",
        optionD = "stream",
        correctOption = "B",
        explanation = "Arazinin etrafını çeviren tahta veya tel engel: 'fence' (çit).",
        illustrationEmoji = "🪵"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q1_7",
        unitTitle = "The Countryside",
        questionText = "7. Animals and birds that live freely in their natural, uncultivated habitat are called ______.",
        optionA = "crops",
        optionB = "barns",
        optionC = "wildlife",
        optionD = "farms",
        correctOption = "C",
        explanation = "Doğal ortamında yaşayan yabani hayvanlar ve canlılar: 'wildlife' (yaban hayatı).",
        illustrationEmoji = "🦊"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q1_8",
        unitTitle = "The Countryside",
        questionText = "8. A large, natural stream of fresh water flowing continuously towards the sea or an ocean is a ______.",
        optionA = "pond",
        optionB = "river",
        optionC = "hill",
        optionD = "wood",
        correctOption = "B",
        explanation = "Denize veya göle doğru akan büyük tatlı su akıntısı: 'river' (nehir).",
        illustrationEmoji = "🌊"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q1_9",
        unitTitle = "The Countryside",
        questionText = "9. A small, cozy and attractive house, usually located in a rural village, is a ______.",
        optionA = "cottage",
        optionB = "barn",
        optionC = "mountain",
        optionD = "fence",
        correctOption = "A",
        explanation = "Genellikle köyde bulunan küçük ve şirin ev: 'cottage' (kır evi / kulübe).",
        illustrationEmoji = "🛖"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q1_10",
        unitTitle = "The Countryside",
        questionText = "10. A narrow track made by people or animals repeatedly walking through the countryside is a ______.",
        optionA = "valley",
        optionB = "lake",
        optionC = "field",
        optionD = "path",
        correctOption = "D",
        explanation = "İnsan veya hayvanların yürümesiyle oluşan dar yürüyüş yolu: 'path' (patika).",
        illustrationEmoji = "🥾"
    )
)

val a2Topic15TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_a2_t15_q2_1",
        unitTitle = "The Countryside",
        questionText = "1. An extremely high landform with steep sides, significantly higher than a hill, is a ______.",
        optionA = "valley",
        optionB = "mountain",
        optionC = "path",
        optionD = "pond",
        correctOption = "B",
        explanation = "Tepeden çok daha yüksek ve dik yükselti: 'mountain' (dağ).",
        illustrationEmoji = "🏔️"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q2_2",
        unitTitle = "The Countryside",
        questionText = "2. An area of land covered with growing trees that is smaller than a forest is called a ______.",
        optionA = "wood",
        optionB = "field",
        optionC = "fence",
        optionD = "river",
        correctOption = "A",
        explanation = "Ormandan daha küçük ağaçlık alan: 'wood' ya da 'woods' (koruluk).",
        illustrationEmoji = "🪵"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q2_3",
        unitTitle = "The Countryside",
        questionText = "3. A small, narrow river of clear fresh water flowing down from mountains or hills is a ______.",
        optionA = "lake",
        optionB = "stream",
        optionC = "barn",
        optionD = "cottage",
        correctOption = "B",
        explanation = "Küçük nehir / akarsu: 'stream' (dere / çay).",
        illustrationEmoji = "💧"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q2_4",
        unitTitle = "The Countryside",
        questionText = "4. A small settlement or community located in the countryside, smaller than a town, is a ______.",
        optionA = "farmhouse",
        optionB = "village",
        optionC = "forest",
        optionD = "valley",
        correctOption = "B",
        explanation = "Kasabadan daha küçük kırsal yerleşim yeri: 'village' (köy).",
        illustrationEmoji = "🏡"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q2_5",
        unitTitle = "The Countryside",
        questionText = "5. A large body of fresh water completely surrounded by land is a ______.",
        optionA = "lake",
        optionB = "stream",
        optionC = "path",
        optionD = "hill",
        correctOption = "A",
        explanation = "Etrafı karayla çevrili büyük tatlı su kütlesi: 'lake' (göl).",
        illustrationEmoji = "🛶"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q2_6",
        unitTitle = "The Countryside",
        questionText = "6. All the animals, plants, and other natural features not created by human beings are referred to as ______.",
        optionA = "crops",
        optionB = "nature",
        optionC = "barn",
        optionD = "fence",
        correctOption = "B",
        explanation = "İnsan eli değmemiş tüm canlılar ve doğal çevre: 'nature' (doğa / tabiat).",
        illustrationEmoji = "🌿"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q2_7",
        unitTitle = "The Countryside",
        questionText = "7. An open piece of land used for growing agricultural crops or grazing cattle is a ______.",
        optionA = "field",
        optionB = "wood",
        optionC = "pond",
        optionD = "village",
        correctOption = "A",
        explanation = "Tarım veya otlatma için kullanılan açık arazi: 'field' (tarla / çayır).",
        illustrationEmoji = "🌾"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q2_8",
        unitTitle = "The Countryside",
        questionText = "8. The main residential house where a farmer lives with their family on an agricultural property is a ______.",
        optionA = "farmhouse",
        optionB = "barn",
        optionC = "forest",
        optionD = "path",
        correctOption = "A",
        explanation = "Çiftlik sahibinin yaşadığı ana konut: 'farmhouse' (çiftlik evi).",
        illustrationEmoji = "🏠"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q2_9",
        unitTitle = "The Countryside",
        questionText = "9. A piece of land that rises higher than the surrounding ground, but is not as tall as a mountain, is a ______.",
        optionA = "valley",
        optionB = "river",
        optionC = "hill",
        optionD = "lake",
        correctOption = "C",
        explanation = "Çevresinden yüksek ancak dağ kadar büyük olmayan yükselti: 'hill' (tepe).",
        illustrationEmoji = "⛰️"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q2_10",
        unitTitle = "The Countryside",
        questionText = "10. An area of land and its related buildings used for cultivating crops and raising animals is a ______.",
        optionA = "farm",
        optionB = "cottage",
        optionC = "pond",
        optionD = "stream",
        correctOption = "A",
        explanation = "Tarım ve hayvancılık yapılan arazi ve tesisler bütünü: 'farm' (çiftlik).",
        illustrationEmoji = "🚜"
    )
)

val a2Topic15TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_a2_t15_q3_1",
        unitTitle = "The Countryside",
        questionText = "1. Many wild deer, foxes, and owls live deep inside the ancient pine ______.",
        optionA = "forest",
        optionB = "fence",
        optionC = "pond",
        optionD = "barn",
        correctOption = "A",
        explanation = "Geyikler ve tilkiler çam ormanında ('forest') yaşar.",
        illustrationEmoji = "🌲"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q3_2",
        unitTitle = "The Countryside",
        questionText = "2. We hired a small sailing boat and spent the sunny afternoon out on the calm ______.",
        optionA = "field",
        optionB = "hill",
        optionC = "lake",
        optionD = "path",
        correctOption = "C",
        explanation = "Tekneyle açılınıp yüzülen durgun su kütlesi: 'lake' (göl).",
        illustrationEmoji = "🛶"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q3_3",
        unitTitle = "The Countryside",
        questionText = "3. A herd of cows was grazing peacefully across the wide green ______.",
        optionA = "cottage",
        optionB = "field",
        optionC = "wood",
        optionD = "river",
        correctOption = "B",
        explanation = "İneklerin otladığı yeşil açık arazi: 'field' (çayır / tarla).",
        illustrationEmoji = "🌾"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q3_4",
        unitTitle = "The Countryside",
        questionText = "4. We climbed to the top of the grassy ______ and enjoyed a wonderful view of the valley below.",
        optionA = "pond",
        optionB = "hill",
        optionC = "stream",
        optionD = "barn",
        correctOption = "B",
        explanation = "Tepenin zirvesine çıkıp manzarayı seyretmek: 'hill'.",
        illustrationEmoji = "⛰️"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q3_5",
        unitTitle = "The Countryside",
        questionText = "5. In October, the children enjoyed walking and collecting colorful leaves in the oak ______.",
        optionA = "farmhouse",
        optionB = "fence",
        optionC = "wood",
        optionD = "lake",
        correctOption = "C",
        explanation = "Meşe koruluğunda yaprak toplamak: 'wood' (koruluk).",
        illustrationEmoji = "🪵"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q3_6",
        unitTitle = "The Countryside",
        questionText = "6. You must stay on the marked ______ so that you do not get lost in the thick trees.",
        optionA = "path",
        optionB = "stream",
        optionC = "valley",
        optionD = "village",
        correctOption = "A",
        explanation = "Kaybolmamak için işaretli yürüyüş patikasında kalmak: 'path'.",
        illustrationEmoji = "🥾"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q3_7",
        unitTitle = "The Countryside",
        questionText = "7. My uncle works from morning to night taking care of sheep and growing corn on his ______.",
        optionA = "cottage",
        optionB = "farm",
        optionC = "fence",
        optionD = "pond",
        correctOption = "B",
        explanation = "Koyun bakıp mısır yetiştirilen tarım işletmesi: 'farm' (çiftlik).",
        illustrationEmoji = "🚜"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q3_8",
        unitTitle = "The Countryside",
        questionText = "8. A winding blue river flows through the quiet green ______ between two mountain ranges.",
        optionA = "valley",
        optionB = "barn",
        optionC = "wildlife",
        optionD = "nature",
        correctOption = "A",
        explanation = "İki dağ silsilesi arasındaki verimli ve yeşil vadi: 'valley'.",
        illustrationEmoji = "🏞️"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q3_9",
        unitTitle = "The Countryside",
        questionText = "9. The brave hikers equipped their gear and prepared to climb the snow-covered ______.",
        optionA = "stream",
        optionB = "mountain",
        optionC = "field",
        optionD = "wood",
        correctOption = "B",
        explanation = "Karla kaplı yüksek zirveye tırmanmak: 'mountain' (dağ).",
        illustrationEmoji = "🏔️"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t15_q3_10",
        unitTitle = "The Countryside",
        questionText = "10. There are only about three hundred residents living in this traditional seaside ______.",
        optionA = "village",
        optionB = "forest",
        optionC = "farmhouse",
        optionD = "pond",
        correctOption = "A",
        explanation = "Üç yüz kişinin yaşadığı geleneksel sahil köyü: 'village'.",
        illustrationEmoji = "🏡"
    )
)

val a2Topic15InlineChoicesStep1 = listOf(
    InlineChoiceItem("I walked up the grassy ", "hill", "mountain", "hill", ", enjoying the panoramic views of the surrounding countryside.", "⛰️", "tepe (küçük yükselti)"),
    InlineChoiceItem("The local farmer grows organic wheat and potatoes in this fertile ", "field", "crops", "field", ".", "🌾", "tarla / açık arazi"),
    InlineChoiceItem("The thirsty dog stopped to drink cold water from the mountain ", "stream", "river", "stream", ".", "💧", "dere / akarsu"),
    InlineChoiceItem("We sat on the bench and watched the ducks swim across the garden ", "pond", "lake", "pond", ".", "🦆", "gölet"),
    InlineChoiceItem("The Amazon ", "forest", "wood", "forest", " is the largest tropical rainforest on our planet.", "🌲", "orman"),
    InlineChoiceItem("I love spending time outside in ", "nature", "wildlife", "nature", " away from the noisy, polluted city.", "🌿", "doğa / tabiat"),
    InlineChoiceItem("They rented a charming stone ", "cottage", "farmhouse", "cottage", " in a quiet village for their summer vacation.", "🛖", "kır evi / şirin kulübe"),
    InlineChoiceItem("The unexpected summer storm damaged most of the farmer's ripe ", "crops", "fields", "crops", ".", "🌽", "mahsul / ekinler"),
    InlineChoiceItem("The tractor, farm tools, and dry hay are stored safely inside the large wooden ", "barn", "fence", "barn", ".", "🏚️", "ahır / samanlık"),
    InlineChoiceItem("Follow the narrow dirt ", "path", "stream", "path", " through the trees until you reach the riverbank.", "🥾", "patika / yürüyüş yolu")
)

val a2Topic15InlineChoicesStep2 = listOf(
    InlineChoiceItem("Mount Everest is recognized as the highest ", "mountain", "hill", "mountain", " in the entire world.", "🏔️", "dağ (büyük yükselti)"),
    InlineChoiceItem("The small rural town is situated in a green ", "valley", "path", "valley", " between two steep hills.", "🏞️", "vadi"),
    InlineChoiceItem("The Thames is the longest ", "river", "stream", "river", " that flows entirely within England.", "🌊", "nehir / ırmak"),
    InlineChoiceItem("We rented a small wooden rowing boat and sailed on the calm ", "lake", "pond", "lake", ".", "🛶", "göl"),
    InlineChoiceItem("We collected fallen branches for our evening campfire in the little ", "wood", "forest", "wood", " behind the cabin.", "🪵", "koruluk / küçük orman"),
    InlineChoiceItem("The national safari park is famous because you can observe diverse ", "wildlife", "nature", "wildlife", " in their natural home.", "🦊", "yaban hayatı"),
    InlineChoiceItem("She grew up in a quiet coastal fishing ", "village", "farm", "village", " where everyone knew each other.", "🏡", "köy"),
    InlineChoiceItem("My grandparents raise sheep and dairy cattle on their organic ", "farm", "barn", "farm", ".", "🚜", "çiftlik"),
    InlineChoiceItem("The farmer lives with his family in the spacious stone ", "farmhouse", "cottage", "farmhouse", " beside the fields.", "🏠", "çiftlik evi"),
    InlineChoiceItem("The sheep could not wander off because the sturdy wooden ", "fence", "path", "fence", " was repaired.", "🪵", "çit")
)

// ==========================================
// A2 Topic 16: Containers and quantities
// ==========================================

val a2Topic16BlankFill1WordBank = listOf(
    "basket", "bottle", "bowl", "can", "carton",
    "glass", "jar", "loaf", "slice", "tub"
)

val a2Topic16BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_a2_t16_bf1_1",
        label = "1.",
        beforeBlank = "I spread melted butter across a hot, toasted ",
        afterBlank = " of whole wheat bread.",
        correctAnswer = "slice",
        hintTr = "ince dilim",
        emoji = "🍞"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf1_2",
        label = "2.",
        beforeBlank = "He cracked open a chilled aluminium ",
        afterBlank = " of cola after playing tennis.",
        correctAnswer = "can",
        hintTr = "teneke / konserve kutu",
        emoji = "🥫"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf1_3",
        label = "3.",
        beforeBlank = "We poured whole milk straight from the paper ",
        afterBlank = " into our coffee mugs.",
        correctAnswer = "carton",
        hintTr = "karton kutu / tetrapak",
        emoji = "🧃"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf1_4",
        label = "4.",
        beforeBlank = "Grandma preserves sour cherries in an airtight glass ",
        afterBlank = " every summer.",
        correctAnswer = "jar",
        hintTr = "kavanoz",
        emoji = "🍯"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf1_5",
        label = "5.",
        beforeBlank = "Fill a large crystal ",
        afterBlank = " with chilled lemonade for our guests.",
        correctAnswer = "glass",
        hintTr = "bardak",
        emoji = "🥛"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf1_6",
        label = "6.",
        beforeBlank = "He scooped two generous spoonfuls of pistachio ice cream from the plastic ",
        afterBlank = ".",
        correctAnswer = "tub",
        hintTr = "geniş plastik kap",
        emoji = "🍨"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf1_7",
        label = "7.",
        beforeBlank = "Please stop by the bakery on your way home and buy a fresh ",
        afterBlank = " of sourdough bread.",
        correctAnswer = "loaf",
        hintTr = "somun ekmek",
        emoji = "🍞"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf1_8",
        label = "8.",
        beforeBlank = "She filled a small wooden ",
        afterBlank = " with red apples picked directly from the garden tree.",
        correctAnswer = "basket",
        hintTr = "sepet",
        emoji = "🧺"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf1_9",
        label = "9.",
        beforeBlank = "My brother poured sparkling mineral water straight from the green glass ",
        afterBlank = ".",
        correctAnswer = "bottle",
        hintTr = "şişe",
        emoji = "🍾"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf1_10",
        label = "10.",
        beforeBlank = "I ate a steaming ",
        afterBlank = " of chicken noodle soup to soothe my sore throat.",
        correctAnswer = "bowl",
        hintTr = "kâse",
        emoji = "🥣"
    )
)

val a2Topic16BlankFill2WordBank = listOf(
    "bag", "bar", "box", "bucket", "cup",
    "packet", "piece", "roll", "spoonful", "tube"
)

val a2Topic16BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_a2_t16_bf2_1",
        label = "1.",
        beforeBlank = "He washed his hands thoroughly with a fragrant ",
        afterBlank = " of lavender soap.",
        correctAnswer = "bar",
        hintTr = "kalıp sabun",
        emoji = "🧼"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf2_2",
        label = "2.",
        beforeBlank = "Could you pass me a new ",
        afterBlank = " of toilet paper from the linen closet?",
        correctAnswer = "roll",
        hintTr = "rulo",
        emoji = "🧻"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf2_3",
        label = "3.",
        beforeBlank = "She squeezed the last drop of fluoride gel from the plastic ",
        afterBlank = " of toothpaste.",
        correctAnswer = "tube",
        hintTr = "tüp",
        emoji = "🪥"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf2_4",
        label = "4.",
        beforeBlank = "I was offered a delicious ",
        afterBlank = " of homemade walnut cake at tea time.",
        correctAnswer = "piece",
        hintTr = "dilim / parça",
        emoji = "🍰"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf2_5",
        label = "5.",
        beforeBlank = "He bought a crisp paper ",
        afterBlank = " of salted peanuts from the street vendor.",
        correctAnswer = "bag",
        hintTr = "kâğıt torba / poşet",
        emoji = "🛍️"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf2_6",
        label = "6.",
        beforeBlank = "We placed the sparkling cider into a galvanized ",
        afterBlank = " filled with crushed ice.",
        correctAnswer = "bucket",
        hintTr = "kova",
        emoji = "🪣"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf2_7",
        label = "7.",
        beforeBlank = "I only need one small ",
        afterBlank = " of honey to sweeten my herbal infusion.",
        correctAnswer = "spoonful",
        hintTr = "kaşık dolusu",
        emoji = "🥄"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf2_8",
        label = "8.",
        beforeBlank = "She opened a fresh ",
        afterBlank = " of peppermint chewing gum and shared it with her friends.",
        correctAnswer = "packet",
        hintTr = "küçük paket / ambalaj",
        emoji = "🍬"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf2_9",
        label = "9.",
        beforeBlank = "There is an unopened cardboard ",
        afterBlank = " of oatmeal cereal sitting in the pantry.",
        correctAnswer = "box",
        hintTr = "karton kutu",
        emoji = "📦"
    ),
    BlankFillItem(
        id = "cefr_a2_t16_bf2_10",
        label = "10.",
        beforeBlank = "My grandmother drinks a calming ",
        afterBlank = " of chamomile tea before going to bed.",
        correctAnswer = "cup",
        hintTr = "fincan",
        emoji = "☕"
    )
)

val a2Topic16TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_a2_t16_q1_1",
        unitTitle = "Containers and quantities",
        questionText = "1. A long, narrow, squeezable container used for dental paste or ointment is a _____.",
        optionA = "tube",
        optionB = "tub",
        optionC = "can",
        optionD = "jar",
        correctOption = "A",
        explanation = "Diş macunu veya merhem için sıkılabilen uzun kap: 'tube' (tüp).",
        illustrationEmoji = "🪥"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q1_2",
        unitTitle = "Containers and quantities",
        questionText = "2. A deep, round dish typically used for eating morning cereal or hot soup is a _____.",
        optionA = "bowl",
        optionB = "slice",
        optionC = "bar",
        optionD = "packet",
        correctOption = "A",
        explanation = "Çorba veya mısır gevreği yemek için derin yuvarlak tabak: 'bowl' (kâse).",
        illustrationEmoji = "🥣"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q1_3",
        unitTitle = "Containers and quantities",
        questionText = "3. A cylindrical, sealed metal container for soda or canned fish is a _____.",
        optionA = "can",
        optionB = "box",
        optionC = "bottle",
        optionD = "carton",
        correctOption = "A",
        explanation = "Gazlı içecek veya konserve için kapalı metal kap: 'can' (teneke kutu / konserve).",
        illustrationEmoji = "🥫"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q1_4",
        unitTitle = "Containers and quantities",
        questionText = "4. A thin, flat portion cut cleanly from a pizza or a cheese wheel is a _____.",
        optionA = "slice",
        optionB = "roll",
        optionC = "bucket",
        optionD = "tub",
        correctOption = "A",
        explanation = "Pizza veya peynirden kesilen ince parça: 'slice' (dilim).",
        illustrationEmoji = "🍕"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q1_5",
        unitTitle = "Containers and quantities",
        questionText = "5. A large round container with a sturdy handle used to carry mop water or ice cubes is a _____.",
        optionA = "bucket",
        optionB = "basket",
        optionC = "cup",
        optionD = "glass",
        correctOption = "A",
        explanation = "Temizlik suyu ya da buz taşımak için kulplu derin kap: 'bucket' (kova).",
        illustrationEmoji = "🪣"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q1_6",
        unitTitle = "Containers and quantities",
        questionText = "6. A woven container with a curved handle used to carry fresh orchard fruit or eggs is a _____.",
        optionA = "basket",
        optionB = "bucket",
        optionC = "box",
        optionD = "carton",
        correctOption = "A",
        explanation = "Meyve veya yumurta taşımak için kulplu sepet: 'basket'.",
        illustrationEmoji = "🧺"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q1_7",
        unitTitle = "Containers and quantities",
        questionText = "7. A solid rectangular block of sweet cocoa or bath soap is called a _____.",
        optionA = "bar",
        optionB = "tube",
        optionC = "loaf",
        optionD = "roll",
        correctOption = "A",
        explanation = "Kalıp çikolata veya kalıp sabun: 'bar'.",
        illustrationEmoji = "🍫"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q1_8",
        unitTitle = "Containers and quantities",
        questionText = "8. A clear, transparent container designed primarily for cold drinks like lemonade is a _____.",
        optionA = "glass",
        optionB = "cup",
        optionC = "bowl",
        optionD = "jar",
        correctOption = "A",
        explanation = "Soğuk içecekler için cam bardak: 'glass'.",
        illustrationEmoji = "🥛"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q1_9",
        unitTitle = "Containers and quantities",
        questionText = "9. An entire, unsliced unit of baked bread shaped in an oven is a _____.",
        optionA = "loaf",
        optionB = "slice",
        optionC = "bar",
        optionD = "piece",
        correctOption = "A",
        explanation = "Fırından çıkmış bütün ekmek birimi: 'loaf' (somun ekmek).",
        illustrationEmoji = "🍞"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q1_10",
        unitTitle = "Containers and quantities",
        questionText = "10. A heavy glass container with a screw top used for fruit preserves or mayonnaise is a _____.",
        optionA = "jar",
        optionB = "can",
        optionC = "carton",
        optionD = "tube",
        correctOption = "A",
        explanation = "Reçel, bal ya da soslar için vidalı kapaklı cam kap: 'jar' (kavanoz).",
        illustrationEmoji = "🍯"
    )
)

val a2Topic16TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_a2_t16_q2_1",
        unitTitle = "Containers and quantities",
        questionText = "1. She stirred two _____ of white sugar into her morning mug of coffee.",
        optionA = "spoonfuls",
        optionB = "loaves",
        optionC = "tubes",
        optionD = "rolls",
        correctOption = "A",
        explanation = "Kahveye katılan iki kaşık dolusu şeker: 'spoonfuls'.",
        illustrationEmoji = "🥄"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q2_2",
        unitTitle = "Containers and quantities",
        questionText = "2. A cardboard container with a pouring spout designed for pasteurized milk or apple juice is a _____.",
        optionA = "carton",
        optionB = "can",
        optionC = "tub",
        optionD = "jar",
        correctOption = "A",
        explanation = "Süt veya meyve suyu için karton kutu / tetrapak: 'carton'.",
        illustrationEmoji = "🧃"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q2_3",
        unitTitle = "Containers and quantities",
        questionText = "3. We opened a large cardboard _____ of crunchy cornflakes for breakfast.",
        optionA = "box",
        optionB = "tube",
        optionC = "loaf",
        optionD = "roll",
        correctOption = "A",
        explanation = "Mısır gevreği için mukavva/karton kutu: 'box'.",
        illustrationEmoji = "📦"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q2_4",
        unitTitle = "Containers and quantities",
        questionText = "4. A small foil or plastic wrapper holding chewing gum or hard candies is a _____.",
        optionA = "packet",
        optionB = "bucket",
        optionC = "bottle",
        optionD = "loaf",
        correctOption = "A",
        explanation = "Sakız veya şekerleme için küçük ambalaj paketi: 'packet'.",
        illustrationEmoji = "🍬"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q2_5",
        unitTitle = "Containers and quantities",
        questionText = "5. A round, wound cylinder of bathroom tissue paper is a _____.",
        optionA = "roll",
        optionB = "bar",
        optionC = "tube",
        optionD = "slice",
        correctOption = "A",
        explanation = "Silindirik sarılmış tuvalet kâğıdı veya havlu: 'roll' (rulo).",
        illustrationEmoji = "🧻"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q2_6",
        unitTitle = "Containers and quantities",
        questionText = "6. A wide, shallow plastic container with a snap-on lid used for storing creamy ice cream is a _____.",
        optionA = "tub",
        optionB = "tube",
        optionC = "can",
        optionD = "carton",
        correctOption = "A",
        explanation = "Dondurma veya margarin için geniş plastik kap: 'tub'.",
        illustrationEmoji = "🍨"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q2_7",
        unitTitle = "Containers and quantities",
        questionText = "7. She cut a generous _____ of cheddar cheese to put inside her sandwich.",
        optionA = "piece",
        optionB = "roll",
        optionC = "bucket",
        optionD = "tube",
        correctOption = "A",
        explanation = "Sandviçe konulacak parça/dilim peynir: 'piece'.",
        illustrationEmoji = "🧀"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q2_8",
        unitTitle = "Containers and quantities",
        questionText = "8. He poured pure spring water from a tall glass _____ into four tumblers.",
        optionA = "bottle",
        optionB = "tub",
        optionC = "box",
        optionD = "can",
        correctOption = "A",
        explanation = "Uzun cam şişeden su dökmek: 'bottle'.",
        illustrationEmoji = "🍾"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q2_9",
        unitTitle = "Containers and quantities",
        questionText = "9. A handled ceramic mug used for hot chocolate or green tea is a _____.",
        optionA = "cup",
        optionB = "glass",
        optionC = "bowl",
        optionD = "jar",
        correctOption = "A",
        explanation = "Çay veya sıcak çikolata için kulplu fincan/kupa: 'cup'.",
        illustrationEmoji = "☕"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q2_10",
        unitTitle = "Containers and quantities",
        questionText = "10. She carried a brown paper _____ filled with freshly ground wheat flour.",
        optionA = "bag",
        optionB = "tube",
        optionC = "can",
        optionD = "bar",
        correctOption = "A",
        explanation = "Un taşımak için kâğıt torba/poşet: 'bag'.",
        illustrationEmoji = "🛍️"
    )
)

val a2Topic16TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_a2_t16_q3_1",
        unitTitle = "Containers and quantities",
        questionText = "1. We picked apples from the tree and put them in a ______.",
        optionA = "basket",
        optionB = "tube",
        optionC = "roll",
        optionD = "bar",
        correctOption = "A",
        explanation = "Ağaçtan toplanan elmaları sepete koymak: 'basket'.",
        illustrationEmoji = "🧺"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q3_2",
        unitTitle = "Containers and quantities",
        questionText = "2. The wine bottles were sitting in a ______ of ice.",
        optionA = "slice",
        optionB = "loaf",
        optionC = "glass",
        optionD = "bucket",
        correctOption = "D",
        explanation = "Şarap şişelerini buz kovasına koymak: 'bucket of ice'.",
        illustrationEmoji = "🪣"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q3_3",
        unitTitle = "Containers and quantities",
        questionText = "3. I need to buy another ______ of toothpaste.",
        optionA = "glass",
        optionB = "tube",
        optionC = "slice",
        optionD = "bag",
        correctOption = "B",
        explanation = "Diş macunu ambalajı tüptür: 'tube of toothpaste'.",
        illustrationEmoji = "🪥"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q3_4",
        unitTitle = "Containers and quantities",
        questionText = "4. Can you pass me another ______ of kitchen towel?",
        optionA = "basket",
        optionB = "tube",
        optionC = "roll",
        optionD = "bar",
        correctOption = "C",
        explanation = "Mutfak kâğıt havlusu rulo halindedir: 'roll of kitchen towel'.",
        illustrationEmoji = "🧻"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q3_5",
        unitTitle = "Containers and quantities",
        questionText = "5. Sam went to the shop to buy a ______ of bread.",
        optionA = "loaf",
        optionB = "slice",
        optionC = "box",
        optionD = "bucket",
        correctOption = "A",
        explanation = "Bir somun bütün ekmek satın almak: 'loaf of bread'.",
        illustrationEmoji = "🍞"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q3_6",
        unitTitle = "Containers and quantities",
        questionText = "6. I put a ______ of cheese in my sandwich.",
        optionA = "basket",
        optionB = "slice",
        optionC = "bar",
        optionD = "loaf",
        correctOption = "B",
        explanation = "Sandviçe ince dilim peynir koymak: 'slice of cheese'.",
        illustrationEmoji = "🧀"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q3_7",
        unitTitle = "Containers and quantities",
        questionText = "7. Would you like another ______ of tea?",
        optionA = "bottle",
        optionB = "cup",
        optionC = "bucket",
        optionD = "spoonful",
        correctOption = "B",
        explanation = "Bir fincan daha çay istemek: 'cup of tea'.",
        illustrationEmoji = "☕"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q3_8",
        unitTitle = "Containers and quantities",
        questionText = "8. I bought a ______ of chocolate because I wanted something sweet.",
        optionA = "tube",
        optionB = "slice",
        optionC = "bar",
        optionD = "roll",
        correctOption = "C",
        explanation = "Kalıp çikolata almak: 'bar of chocolate'.",
        illustrationEmoji = "🍫"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q3_9",
        unitTitle = "Containers and quantities",
        questionText = "9. I usually have a ______ of soup at lunchtime.",
        optionA = "bucket",
        optionB = "tube",
        optionC = "bar",
        optionD = "bowl",
        correctOption = "D",
        explanation = "Öğle yemeğinde bir kâse çorba içmek: 'bowl of soup'.",
        illustrationEmoji = "🥣"
    ),
    Grade8TestQuestion(
        id = "cefr_a2_t16_q3_10",
        unitTitle = "Containers and quantities",
        questionText = "10. There were two ______ of cereal on the shelf.",
        optionA = "slices",
        optionB = "bars",
        optionC = "rolls",
        optionD = "boxes",
        correctOption = "D",
        explanation = "Rafta iki kutu mısır gevreği: 'boxes of cereal'.",
        illustrationEmoji = "📦"
    )
)

val a2Topic16InlineChoicesStep1 = listOf(
    InlineChoiceItem("Please buy a ", "loaf", "roll", "loaf", " of wholemeal bread from the bakery around the corner.", "🍞", "somun ekmek"),
    InlineChoiceItem("He spread strawberry jam over a thin ", "slice", "can", "slice", " of toasted bread.", "🍞", "ince dilim"),
    InlineChoiceItem("We opened a cardboard ", "carton", "tub", "carton", " of orange juice and filled our glasses.", "🧃", "karton kutu / tetrapak"),
    InlineChoiceItem("She poured herself a tall ", "glass", "bucket", "glass", " of cold water with ice cubes.", "🥛", "cam bardak"),
    InlineChoiceItem("There is a glass ", "jar", "tube", "jar", " of sweet honey sitting in the pantry.", "🍯", "cam kavanoz"),
    InlineChoiceItem("I bought a large plastic ", "tub", "packet", "tub", " of vanilla ice cream from the supermarket.", "🍨", "plastik dondurma kabı"),
    InlineChoiceItem("Don't forget to squeeze the ", "tube", "bar", "tube", " of toothpaste gently from the bottom.", "🪥", "tüp"),
    InlineChoiceItem("He bought a solid ", "bar", "box", "bar", " of dark chocolate to eat during his study break.", "🍫", "çikolata kalıbı"),
    InlineChoiceItem("She ate a warm ", "bowl", "can", "bowl", " of vegetable soup to feel better on a cold day.", "🥣", "çorba kâsesi"),
    InlineChoiceItem("The farmer gathered a woven ", "basket", "bag", "basket", " of brown eggs from the hen house.", "🧺", "hasır sepet")
)

val a2Topic16InlineChoicesStep2 = listOf(
    InlineChoiceItem("Would you like a small ", "piece", "roll", "piece", " of chocolate cake with your afternoon coffee?", "🍰", "pasta dilimi / parçası"),
    InlineChoiceItem("He was hungry while watching the football match, so he opened a ", "bag", "jar", "bag", " of potato crisps.", "🛍️", "cips poşeti / paketi"),
    InlineChoiceItem("My mother bought a colourful ", "box", "carton", "box", " of chocolates as a gift for her friend.", "📦", "çikolata kutusu"),
    InlineChoiceItem("Children tore open the paper ", "packet", "loaf", "packet", " of biscuits during the school break.", "🍪", "bisküvi paketi"),
    InlineChoiceItem("Add just one small ", "spoonful", "tub", "spoonful", " of brown sugar to my black tea, please.", "🥄", "kaşık dolusu"),
    InlineChoiceItem("Grandpa likes drinking a steaming ", "cup", "can", "cup", " of Earl Grey tea every morning.", "☕", "çay fincanı"),
    InlineChoiceItem("We used a tin opener to open a metal ", "can", "jar", "can", " of baked beans for dinner.", "🥫", "konserve kutusu"),
    InlineChoiceItem("There is a fresh ", "roll", "slice", "roll", " of paper towels in the kitchen cupboard.", "🧻", "kâğıt havlu rulosu"),
    InlineChoiceItem("He popped the cork and poured red wine straight from the glass ", "bottle", "bucket", "bottle", ".", "🍾", "şarap şişesi"),
    InlineChoiceItem("The waiter brought a stainless steel ", "bucket", "basket", "bucket", " filled with ice to chill the champagne.", "🪣", "buz kovası")
)
