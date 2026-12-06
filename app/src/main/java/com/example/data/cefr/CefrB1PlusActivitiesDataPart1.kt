package com.example.data.cefr

import com.example.data.model.BlankFillItem
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.InlineChoiceItem

// ============================================================================
// B1+ Topic 1: The weather and natural disasters
// ============================================================================

val b1pTopic1BlankFill1WordBank = listOf(
    "blizzard", "chilly", "drought", "flood", "freezing",
    "hail", "hazy", "hurricane", "scorching", "thunderstorm"
)

val b1pTopic1BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t01_bf1_1",
        label = "1.",
        beforeBlank = "The summer heat in Seville was utterly ",
        afterBlank = ", forcing residents indoors between noon and 5 PM.",
        correctAnswer = "scorching",
        hintTr = "kavurucu / yakıcı sıcak",
        emoji = "🔥"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf1_2",
        label = "2.",
        beforeBlank = "We had to pull the car under a bridge to prevent the falling stones of ",
        afterBlank = " from cracking the windshield.",
        correctAnswer = "hail",
        hintTr = "dolu",
        emoji = "🧊"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf1_3",
        label = "3.",
        beforeBlank = "Flash rains caused a sudden ",
        afterBlank = " that submerged low-lying basement flats across the town.",
        correctAnswer = "flood",
        hintTr = "su baskını / sel",
        emoji = "🚣"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf1_4",
        label = "4.",
        beforeBlank = "A blinding winter ",
        afterBlank = " dumped sixty centimeters of snow and stranded hundreds of motorists.",
        correctAnswer = "blizzard",
        hintTr = "tipi / kar fırtınası",
        emoji = "🌨️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf1_5",
        label = "5.",
        beforeBlank = "The tropical ",
        afterBlank = " gained strength as it crossed the warm waters of the Caribbean Sea.",
        correctAnswer = "hurricane",
        hintTr = "kasırga",
        emoji = "🌀"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf1_6",
        label = "6.",
        beforeBlank = "Crops withered and reservoirs dried up completely during the unprecedented three-year ",
        afterBlank = ".",
        correctAnswer = "drought",
        hintTr = "kuraklık",
        emoji = "☀️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf1_7",
        label = "7.",
        beforeBlank = "A sudden crack of lightning and a roll of thunder heralded the arrival of the afternoon ",
        afterBlank = ".",
        correctAnswer = "thunderstorm",
        hintTr = "gök gürültülü fırtına",
        emoji = "🌩️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf1_8",
        label = "8.",
        beforeBlank = "The autumn evening turned quite ",
        afterBlank = ", so we lit the living room fireplace.",
        correctAnswer = "chilly",
        hintTr = "ayaz / üşütücü soğuk",
        emoji = "🧣"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf1_9",
        label = "9.",
        beforeBlank = "The morning horizon appeared ",
        afterBlank = " due to high humidity and agricultural dust in the air.",
        correctAnswer = "hazy",
        hintTr = "puslu / dumanlı puslu",
        emoji = "🌫️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf1_10",
        label = "10.",
        beforeBlank = "Water on the garden pond turned into solid ice because temperatures remained ",
        afterBlank = " all night.",
        correctAnswer = "freezing",
        hintTr = "dondurucu soğuk",
        emoji = "🥶"
    )
)

val b1pTopic1BlankFill2WordBank = listOf(
    "arid", "clear", "damp", "drizzly", "earthquake",
    "heatwave", "muggy", "overcast", "tsunami", "wildfire"
)

val b1pTopic1BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t01_bf2_1",
        label = "1.",
        beforeBlank = "A dark and ",
        afterBlank = " sky greeted us this morning, blocking out any trace of sunshine.",
        correctAnswer = "overcast",
        hintTr = "kapalı / bulutlarla kaplı",
        emoji = "☁️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf2_2",
        label = "2.",
        beforeBlank = "Desert ecosystems survive in an ",
        afterBlank = " environment where annual precipitation is extremely low.",
        correctAnswer = "arid",
        hintTr = "kurak / çorak",
        emoji = "🏜️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf2_3",
        label = "3.",
        beforeBlank = "We woke up early to enjoy the crisp, cloudless, and perfectly ",
        afterBlank = " morning sky.",
        correctAnswer = "clear",
        hintTr = "açık / bulutsuz",
        emoji = "☀️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf2_4",
        label = "4.",
        beforeBlank = "It was a damp and ",
        afterBlank = " afternoon, with a fine spray of rain wetting the streets.",
        correctAnswer = "drizzly",
        hintTr = "çisintili / çiseleyen",
        emoji = "🌦️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf2_5",
        label = "5.",
        beforeBlank = "Old stone cottages can feel cold and ",
        afterBlank = " inside if they lack adequate heating and ventilation.",
        correctAnswer = "damp",
        hintTr = "rutubetli / nemli",
        emoji = "🏚️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf2_6",
        label = "6.",
        beforeBlank = "The tropical climate felt heavy and ",
        afterBlank = ", making everyone sweat profusely.",
        correctAnswer = "muggy",
        hintTr = "bunaltıcı ve basık nemli",
        emoji = "🥵"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf2_7",
        label = "7.",
        beforeBlank = "The national meteorological institute issued an alert for an incoming week-long summer ",
        afterBlank = ".",
        correctAnswer = "heatwave",
        hintTr = "sıcak hava dalgası",
        emoji = "🌡️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf2_8",
        label = "8.",
        beforeBlank = "A powerful offshore ",
        afterBlank = " triggered sirens along the Pacific coastline.",
        correctAnswer = "tsunami",
        hintTr = "dev deprem dalgası / tsunami",
        emoji = "🌊"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf2_9",
        label = "9.",
        beforeBlank = "The terrifying nocturnal ",
        afterBlank = " destroyed thirty houses situated along the forest edge.",
        correctAnswer = "wildfire",
        hintTr = "orman yangını",
        emoji = "🌲"
    ),
    BlankFillItem(
        id = "cefr_b1p_t01_bf2_10",
        label = "10.",
        beforeBlank = "Structural engineers inspected bridges and towers for cracks after the 6.2-magnitude ",
        afterBlank = ".",
        correctAnswer = "earthquake",
        hintTr = "deprem",
        emoji = "🌋"
    )
)

val b1pTopic1InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "1. Take an umbrella because it's a bit ",
        optionA = "drizzly",
        optionB = "arid",
        correctOption = "drizzly",
        suffix = " outside and light rain has been falling all morning.",
        emoji = "🌦️",
        promptHint = "Sürekli ince ince çiseleyen yağmur: 'drizzly'."
    ),
    InlineChoiceItem(
        prefix = "2. The sky was completely grey and ",
        optionA = "overcast",
        optionB = "clear",
        correctOption = "overcast",
        suffix = ", without a single patch of blue visible.",
        emoji = "☁️",
        promptHint = "Güneşin görünmediği kapalı bulutlu gökyüzü: 'overcast'."
    ),
    InlineChoiceItem(
        prefix = "3. Wear a heavy winter coat; the temperature dropped below zero and it is absolutely ",
        optionA = "freezing",
        optionB = "warm",
        correctOption = "freezing",
        suffix = ".",
        emoji = "🥶",
        promptHint = "Sıfır derece ve altındaki dondurucu soğuk: 'freezing'."
    ),
    InlineChoiceItem(
        prefix = "4. The summer afternoon was ",
        optionA = "scorching",
        optionB = "chilly",
        correctOption = "scorching",
        suffix = " with temperatures exceeding 42°C in the desert.",
        emoji = "🔥",
        promptHint = "Aşırı sıcak ve yakıcı hava: 'scorching'."
    ),
    InlineChoiceItem(
        prefix = "5. Rivers overflowed their banks after the heavy rainfall and caused a devastating ",
        optionA = "flood",
        optionB = "drought",
        correctOption = "flood",
        suffix = " across the valley.",
        emoji = "🚣",
        promptHint = "Taşan suların kuru alanları basması: 'flood' (sel)."
    ),
    InlineChoiceItem(
        prefix = "6. Drivers had to slow down on the highway because thick ",
        optionA = "foggy",
        optionB = "scorching",
        correctOption = "foggy",
        suffix = " weather made visibility almost zero.",
        emoji = "🌫️",
        promptHint = "Görüş mesafesini sıfıra indiren sisli durum: 'foggy'."
    ),
    InlineChoiceItem(
        prefix = "7. A violent ",
        optionA = "hurricane",
        optionB = "shower",
        correctOption = "hurricane",
        suffix = " swept across the ocean with howling winds and dangerous storm surges.",
        emoji = "🌀",
        promptHint = "Okyanus üzerinde oluşan yıkıcı rüzgâr fırtınası: 'hurricane'."
    ),
    InlineChoiceItem(
        prefix = "8. The clothes smelled unpleasant because they were left in a dark, ",
        optionA = "damp",
        optionB = "arid",
        correctOption = "damp",
        suffix = " basement.",
        emoji = "🏚️",
        promptHint = "Havasız ve nemli / rutubetli: 'damp'."
    ),
    InlineChoiceItem(
        prefix = "9. It didn't rain for eight consecutive months, leading to a catastrophic ",
        optionA = "drought",
        optionB = "blizzard",
        correctOption = "drought",
        suffix = " that ruined crops.",
        emoji = "☀️",
        promptHint = "Aylarca süren yağışsızlık ve su kıtlığı: 'drought'."
    ),
    InlineChoiceItem(
        prefix = "10. Small hard balls of frozen ice fell from the clouds during the sudden ",
        optionA = "hail",
        optionB = "heatwave",
        correctOption = "hail",
        suffix = " storm.",
        emoji = "🧊",
        promptHint = "Gökten yağan buz taneleri: 'hail'."
    )
)

val b1pTopic1InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "1. After weeks of dark clouds, the morning sky was bright, sunny, and completely ",
        optionA = "clear",
        optionB = "hazy",
        correctOption = "clear",
        suffix = ".",
        emoji = "☀️",
        promptHint = "Bulutsuz ve berrak gökyüzü: 'clear'."
    ),
    InlineChoiceItem(
        prefix = "2. Autumn mornings in the countryside are pleasant and pleasantly ",
        optionA = "cool",
        optionB = "scorching",
        correctOption = "cool",
        suffix = ", ideal for a light jacket.",
        emoji = "🍃",
        promptHint = "Rahatsız etmeyen tatlı bir soğukluk / serinlik: 'cool'."
    ),
    InlineChoiceItem(
        prefix = "3. A sudden twenty-minute rain ",
        optionA = "shower",
        optionB = "tsunami",
        correctOption = "shower",
        suffix = " passed over the park before the sun reappeared.",
        emoji = "☔",
        promptHint = "Kısa süreli hafif veya orta yağmur: 'shower'."
    ),
    InlineChoiceItem(
        prefix = "4. It was uncomfortably warm and ",
        optionA = "muggy",
        optionB = "arid",
        correctOption = "muggy",
        suffix = " outside, making our shirts stick to our skin.",
        emoji = "🥵",
        promptHint = "Bunaltıcı, yapış yapış ve nemli hava: 'muggy'."
    ),
    InlineChoiceItem(
        prefix = "5. A terrifying spinning column of air descended from the dark storm clouds as a ",
        optionA = "tornado",
        optionB = "drought",
        correctOption = "tornado",
        suffix = ".",
        emoji = "🌪️",
        promptHint = "Dönen yıkıcı hava hortumu: 'tornado'."
    ),
    InlineChoiceItem(
        prefix = "6. Firefighters spent days trying to control the massive ",
        optionA = "wildfire",
        optionB = "flood",
        correctOption = "wildfire",
        suffix = " racing through the pine forest.",
        emoji = "🌲",
        promptHint = "Orman veya çayırlık alan yangını: 'wildfire'."
    ),
    InlineChoiceItem(
        prefix = "7. The high-magnitude ",
        optionA = "earthquake",
        optionB = "blizzard",
        correctOption = "earthquake",
        suffix = " shook buildings violently and cracked the city pavement.",
        emoji = "🌋",
        promptHint = "Yerin aniden ve şiddetle sarsılması: 'earthquake'."
    ),
    InlineChoiceItem(
        prefix = "8. Freezing winds and blinding snow created a severe ",
        optionA = "blizzard",
        optionB = "heatwave",
        correctOption = "blizzard",
        suffix = " that shut down the mountain highway.",
        emoji = "🌨️",
        promptHint = "Göz gözü görmeyen fırtınalı kar yağışı: 'blizzard'."
    ),
    InlineChoiceItem(
        prefix = "9. Coastal towns were placed on high alert when an undersea quake triggered a massive ",
        optionA = "tsunami",
        optionB = "drizzle",
        correctOption = "tsunami",
        suffix = ".",
        emoji = "🌊",
        promptHint = "Deniz depremiyle oluşan dev dalga: 'tsunami'."
    ),
    InlineChoiceItem(
        prefix = "10. The weather along the Mediterranean coast is pleasantly ",
        optionA = "mild",
        optionB = "arid",
        correctOption = "mild",
        suffix = " during the winter months.",
        emoji = "🌼",
        promptHint = "Ne çok sıcak ne çok soğuk, ılıman hava: 'mild'."
    )
)

val b1pTopic1TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q1_1",
        unitTitle = "The weather and natural disasters",
        questionText = "1. Precipitation consisting of compacted balls or pellets of ice is known as ______.",
        optionA = "hail",
        optionB = "shower",
        optionC = "drizzle",
        optionD = "drought",
        correctOption = "A",
        explanation = "Gökyüzünden buz taneleri şeklinde yağan yağış türü: 'hail' (dolu).",
        illustrationEmoji = "🧊"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q1_2",
        unitTitle = "The weather and natural disasters",
        questionText = "2. An intense, violent rotating funnel of wind extending from a thunderstorm to the ground is a ______.",
        optionA = "tornado",
        optionB = "flood",
        optionC = "tsunami",
        optionD = "drought",
        correctOption = "A",
        explanation = "Fırtına bulutundan yere kadar uzanan dönen şiddetli rüzgâr sütunu: 'tornado' (hortum).",
        illustrationEmoji = "🌪️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q1_3",
        unitTitle = "The weather and natural disasters",
        questionText = "3. When temperatures stay uncomfortably and unusually high for multiple weeks, it is called a ______.",
        optionA = "heatwave",
        optionB = "blizzard",
        optionC = "shower",
        optionD = "earthquake",
        correctOption = "A",
        explanation = "Haftalarca süren anormal ve bunaltıcı sıcaklık dönemi: 'heatwave' (sıcak hava dalgası).",
        illustrationEmoji = "🌡️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q1_4",
        unitTitle = "The weather and natural disasters",
        questionText = "4. A rapid, uncontrollable blaze consuming dry grassland or woodland areas is a ______.",
        optionA = "wildfire",
        optionB = "hurricane",
        optionC = "flood",
        optionD = "blizzard",
        correctOption = "A",
        explanation = "Ormanlık ve otlak alanlarda hızla yayılan büyük yangın: 'wildfire'.",
        illustrationEmoji = "🌲"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q1_5",
        unitTitle = "The weather and natural disasters",
        questionText = "5. The state of the atmosphere when it holds excessive moisture combined with heat is ______.",
        optionA = "muggy",
        optionB = "arid",
        optionC = "freezing",
        optionD = "clear",
        correctOption = "A",
        explanation = "Yüksek sıcaklık ve aşırı nemin birleştiği basık ve bunaltıcı hava: 'muggy'.",
        illustrationEmoji = "🥵"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q1_6",
        unitTitle = "The weather and natural disasters",
        questionText = "6. A climate characterized by extreme lack of moisture where plants struggle to grow is ______.",
        optionA = "arid",
        optionB = "damp",
        optionC = "humid",
        optionD = "overcast",
        correctOption = "A",
        explanation = "Neredeyse hiç yağış almayan kurak ve çorak iklim: 'arid'.",
        illustrationEmoji = "🏜️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q1_7",
        unitTitle = "The weather and natural disasters",
        questionText = "7. A brief, localized period of light or moderate rain that starts and ends quickly is a ______.",
        optionA = "shower",
        optionB = "drought",
        optionC = "tsunami",
        optionD = "hurricane",
        correctOption = "A",
        explanation = "Hemen başlayıp biten kısa süreli yağış: 'shower' (sağanak).",
        illustrationEmoji = "☔"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q1_8",
        unitTitle = "The weather and natural disasters",
        questionText = "8. A colossal sea wave generated by undersea tectonic displacements or earthquakes is a ______.",
        optionA = "tsunami",
        optionB = "tornado",
        optionC = "blizzard",
        optionD = "wildfire",
        correctOption = "A",
        explanation = "Deniz altındaki fay hareketleri veya depremlerin tetiklediği dev dalga: 'tsunami'.",
        illustrationEmoji = "🌊"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q1_9",
        unitTitle = "The weather and natural disasters",
        questionText = "9. When the sky is completely filled with thick clouds making the day dark and dull, it is ______.",
        optionA = "overcast",
        optionB = "clear",
        optionC = "arid",
        optionD = "warm",
        correctOption = "A",
        explanation = "Gökyüzünün tamamen gri bulutlarla kaplı ve kasvetli olması: 'overcast'.",
        illustrationEmoji = "☁️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q1_10",
        unitTitle = "The weather and natural disasters",
        questionText = "10. Uncomfortably cold weather that makes you shiver and reach for a scarf is described as ______.",
        optionA = "chilly",
        optionB = "mild",
        optionC = "muggy",
        optionD = "scorching",
        correctOption = "A",
        explanation = "İnsanı titreten ayaz ve rahatsız edici soğuk: 'chilly' (veya 'nippy').",
        illustrationEmoji = "🧣"
    )
)

val b1pTopic1TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q2_1",
        unitTitle = "The weather and natural disasters",
        questionText = "1. A severe weather disturbance combining heavy rain, high winds, and frequent lightning is a ______.",
        optionA = "thunderstorm",
        optionB = "heatwave",
        optionC = "drought",
        optionD = "shower",
        correctOption = "A",
        explanation = "Şiddetli yağmur, kuvvetli rüzgâr, şimşek ve gök gürültüsü içeren fırtına: 'thunderstorm'.",
        illustrationEmoji = "🌩️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q2_2",
        unitTitle = "The weather and natural disasters",
        questionText = "2. A severe, blinding snowstorm driven by gale-force sub-zero winds is a ______.",
        optionA = "blizzard",
        optionB = "flood",
        optionC = "wildfire",
        optionD = "tornado",
        correctOption = "A",
        explanation = "Dondurucu rüzgârlarla birlikte gelen şiddetli kar fırtınası / tipi: 'blizzard'.",
        illustrationEmoji = "🌨️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q2_3",
        unitTitle = "The weather and natural disasters",
        questionText = "3. A massive tropical cyclone formed over warm oceanic waters with torrential rain is a ______.",
        optionA = "hurricane",
        optionB = "tornado",
        optionC = "wildfire",
        optionD = "drought",
        correctOption = "A",
        explanation = "Ilık okyanus suları üzerinde oluşan devasa tropik kasırga: 'hurricane'.",
        illustrationEmoji = "🌀"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q2_4",
        unitTitle = "The weather and natural disasters",
        questionText = "4. Prolonged absence of precipitation resulting in parched soil and severe water shortages is a ______.",
        optionA = "drought",
        optionB = "flood",
        optionC = "blizzard",
        optionD = "hail",
        correctOption = "A",
        explanation = "Uzun süre yağmur yağmaması sonucu toprağın çatlaması ve su kıtlığı: 'drought'.",
        illustrationEmoji = "☀️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q2_5",
        unitTitle = "The weather and natural disasters",
        questionText = "5. A sudden seismic tremor caused by tectonic plates grinding against each other is an ______.",
        optionA = "earthquake",
        optionB = "hurricane",
        optionC = "tornado",
        optionD = "tsunami",
        correctOption = "A",
        explanation = "Fay hatlarının hareketiyle yerkabuğunun sarsılması: 'earthquake' (deprem).",
        illustrationEmoji = "🌋"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q2_6",
        unitTitle = "The weather and natural disasters",
        questionText = "6. When water submerges dry streets and houses due to river bursts or excessive rain, it is a ______.",
        optionA = "flood",
        optionB = "drought",
        optionC = "wildfire",
        optionD = "blizzard",
        correctOption = "A",
        explanation = "Aşırı yağışla nehirlerin taşıp yerleşim yerlerini su altında bırakması: 'flood' (sel).",
        illustrationEmoji = "🚣"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q2_7",
        unitTitle = "The weather and natural disasters",
        questionText = "7. Continuous, exceptionally fine and light raindrops that gently wet surfaces are called ______.",
        optionA = "drizzle",
        optionB = "hail",
        optionC = "blizzard",
        optionD = "tornado",
        correctOption = "A",
        explanation = "Sürekli yağan incecik çisenti: 'drizzle'.",
        illustrationEmoji = "🌦️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q2_8",
        unitTitle = "The weather and natural disasters",
        questionText = "8. An atmosphere laden with dust, smoke particles, or heated air that limits long-distance views is ______.",
        optionA = "hazy",
        optionB = "clear",
        optionC = "freezing",
        optionD = "arid",
        correctOption = "A",
        explanation = "Toz, sıcak hava veya duman sebebiyle uzağın net görülemediği puslu durum: 'hazy'.",
        illustrationEmoji = "🌫️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q2_9",
        unitTitle = "The weather and natural disasters",
        questionText = "9. Comfortably warm conditions that are neither freezing cold nor oppressively hot are described as ______.",
        optionA = "mild",
        optionB = "scorching",
        optionC = "arid",
        optionD = "muggy",
        correctOption = "A",
        explanation = "Dondurucu soğuk veya kavurucu sıcak olmayan ılıman/yumuşak hava: 'mild'.",
        illustrationEmoji = "🌼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q2_10",
        unitTitle = "The weather and natural disasters",
        questionText = "10. Substances, rooms, or surfaces containing unpleasant residual moisture are described as ______.",
        optionA = "damp",
        optionB = "arid",
        optionC = "clear",
        optionD = "dry",
        correctOption = "A",
        explanation = "Hoş olmayan nem ve rutubet içeren yüzey veya oda: 'damp'.",
        illustrationEmoji = "🏚️"
    )
)

val b1pTopic1TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q3_1",
        unitTitle = "The weather and natural disasters",
        questionText = "1. It’s very ______ today. I feel so hot and sweaty.",
        optionA = "hazy",
        optionB = "foggy",
        optionC = "cloudy",
        optionD = "muggy",
        correctOption = "D",
        explanation = "Sıcak ve aşırı terletici nemli basık hava: 'muggy'.",
        illustrationEmoji = "🥵"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q3_2",
        unitTitle = "The weather and natural disasters",
        questionText = "2. It’s absolutely ______! You could fry an egg on the ground.",
        optionA = "scorching",
        optionB = "mild",
        optionC = "freezing",
        optionD = "arid",
        correctOption = "A",
        explanation = "Yerde yumurta pişirilebilecek kadar kavurucu ve aşırı sıcak: 'scorching'.",
        illustrationEmoji = "🔥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q3_3",
        unitTitle = "The weather and natural disasters",
        questionText = "3. Although the rain has finally stopped, the ground is still very ______.",
        optionA = "arid",
        optionB = "damp",
        optionC = "snowy",
        optionD = "muggy",
        correctOption = "B",
        explanation = "Yağmur durmasına rağmen yerlerin hâlâ ıslak ve rutubetli kalması: 'damp'.",
        illustrationEmoji = "💧"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q3_4",
        unitTitle = "The weather and natural disasters",
        questionText = "4. It’s a bit ______ out there. I’d definitely wear a warm jacket if I were you.",
        optionA = "nippy",
        optionB = "muggy",
        optionC = "cloudy",
        optionD = "scorching",
        correctOption = "A",
        explanation = "Sıcak bir ceket giymeyi gerektiren ayaz ve üşütücü soğuk: 'nippy' (chilly ile eş anlamlı).",
        illustrationEmoji = "🧣"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q3_5",
        unitTitle = "The weather and natural disasters",
        questionText = "5. The sky is very ______ today. I hope the sun comes out soon.",
        optionA = "sunny",
        optionB = "overcast",
        optionC = "clear",
        optionD = "windy",
        correctOption = "B",
        explanation = "Güneşin çıkması umulan bulutlu ve kapalı gökyüzü: 'overcast'.",
        illustrationEmoji = "☁️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q3_6",
        unitTitle = "The weather and natural disasters",
        questionText = "6. As it was a ______ day, we were wearing our rubber boots.",
        optionA = "rainy",
        optionB = "misty",
        optionC = "cloudy",
        optionD = "mild",
        correctOption = "A",
        explanation = "Yağmur çizmeleri giyilmesini gerektiren gün: 'rainy day'.",
        illustrationEmoji = "🌧️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q3_7",
        unitTitle = "The weather and natural disasters",
        questionText = "7. The climate here is ______. It’s rarely too hot or too cold.",
        optionA = "thundery",
        optionB = "chilly",
        optionC = "mild",
        optionD = "scorching",
        correctOption = "C",
        explanation = "Ne aşırı sıcak ne de aşırı soğuk olan ılıman iklim: 'mild'.",
        illustrationEmoji = "🌼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q3_8",
        unitTitle = "The weather and natural disasters",
        questionText = "8. Because of the ______ weather, the ferry to the island wasn’t running.",
        optionA = "humid",
        optionB = "arid",
        optionC = "stormy",
        optionD = "muggy",
        correctOption = "C",
        explanation = "Feribot seferlerinin iptal edilmesine yol açan fırtınalı hava: 'stormy weather'.",
        illustrationEmoji = "⛈️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q3_9",
        unitTitle = "The weather and natural disasters",
        questionText = "9. The ______ climate of the desert means that it’s too dry for most vegetation to grow.",
        optionA = "arid",
        optionB = "damp",
        optionC = "hazy",
        optionD = "warm",
        correctOption = "A",
        explanation = "Çölde bitki yetişmesini engelleyen aşırı kurak/çorak iklim: 'arid climate'.",
        illustrationEmoji = "🏜️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t01_q3_10",
        unitTitle = "The weather and natural disasters",
        questionText = "10. It was a bright and ______ afternoon, without a cloud in the sky.",
        optionA = "rainy",
        optionB = "overcast",
        optionC = "misty",
        optionD = "clear",
        correctOption = "D",
        explanation = "Gökyüzünde tek bir bulutun bile olmadığı açık ve parlak hava: 'bright and clear'.",
        illustrationEmoji = "☀️"
    )
)

// ============================================================================
// B1+ Topic 2: Health problems and injuries
// ============================================================================

val b1pTopic2BlankFill1WordBank = listOf(
    "antibiotics", "blister", "bruise", "come round", "cough syrup",
    "food poisoning", "pass out", "sore throat", "sprained ankle", "wound"
)

val b1pTopic2BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t02_bf1_1",
        label = "1.",
        beforeBlank = "He dropped an iron pan on his foot, leaving an unsightly blue and purple ",
        afterBlank = " across his toes.",
        correctAnswer = "bruise",
        hintTr = "morluk / çürük",
        emoji = "🟣"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf1_2",
        label = "2.",
        beforeBlank = "The doctor cleaned the open ",
        afterBlank = " with antiseptic before bandaging the cut.",
        correctAnswer = "wound",
        hintTr = "açık kesik yara",
        emoji = "🩹"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf1_3",
        label = "3.",
        beforeBlank = "She twisted her foot running down the stairs and had to rest her ",
        afterBlank = " for a week.",
        correctAnswer = "sprained ankle",
        hintTr = "burkulmuş ayak bileği",
        emoji = "🦶"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf1_4",
        label = "4.",
        beforeBlank = "Eating raw eggs caused acute ",
        afterBlank = " with vomiting, fever, and severe dehydration.",
        correctAnswer = "food poisoning",
        hintTr = "gıda zehirlenmesi",
        emoji = "🤢"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf1_5",
        label = "5.",
        beforeBlank = "She drank a spoonful of cherry-flavored ",
        afterBlank = " to soothe her tickly throat before sleeping.",
        correctAnswer = "cough syrup",
        hintTr = "öksürük şurubu",
        emoji = "🥄"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf1_6",
        label = "6.",
        beforeBlank = "The physician prescribed a ten-day regimen of ",
        afterBlank = " to cure the ear infection.",
        correctAnswer = "antibiotics",
        hintTr = "antibiyotikler",
        emoji = "🧫"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf1_7",
        label = "7.",
        beforeBlank = "A new pair of stiff leather shoes gave him a painful ",
        afterBlank = " right on the back of his heel.",
        correctAnswer = "blister",
        hintTr = "su toplaması / kabarcık",
        emoji = "🫧"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf1_8",
        label = "8.",
        beforeBlank = "The crowded train had no ventilation, causing an elderly passenger to ",
        afterBlank = " from lack of air.",
        correctAnswer = "pass out",
        hintTr = "bayılmak / kendinden geçmek",
        emoji = "💫"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf1_9",
        label = "9.",
        beforeBlank = "It took five minutes for the boxer to ",
        afterBlank = " after being knocked down in the ring.",
        correctAnswer = "come round",
        hintTr = "ayılmak / kendine gelmek",
        emoji = "👁️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf1_10",
        label = "10.",
        beforeBlank = "Drinking warm lemon water with honey helps relieve an irritating ",
        afterBlank = ".",
        correctAnswer = "sore throat",
        hintTr = "boğaz ağrısı",
        emoji = "🗣️"
    )
)

val b1pTopic2BlankFill2WordBank = listOf(
    "backache", "check-up", "endure", "get vaccinated", "nausea",
    "painkillers", "prescribe", "sunburn", "undergo surgery", "vaccinated"
)

val b1pTopic2BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t02_bf2_1",
        label = "1.",
        beforeBlank = "Sitting in an unsupportive desk chair for ten hours a day causes chronic ",
        afterBlank = ".",
        correctAnswer = "backache",
        hintTr = "sırt / bel ağrısı",
        emoji = "🧘"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf2_2",
        label = "2.",
        beforeBlank = "He felt a wave of dizziness and ",
        afterBlank = " while standing near the turbulent sea edge.",
        correctAnswer = "nausea",
        hintTr = "mide bulantısı",
        emoji = "🤮"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf2_3",
        label = "3.",
        beforeBlank = "Falling asleep on the sandy beach without sun cream resulted in a severe, blistered ",
        afterBlank = ".",
        correctAnswer = "sunburn",
        hintTr = "güneş yanığı",
        emoji = "☀️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf2_4",
        label = "4.",
        beforeBlank = "Patients who suffer from sharp joint inflammation rely on ",
        afterBlank = " to reduce discomfort.",
        correctAnswer = "painkillers",
        hintTr = "ağrı kesiciler",
        emoji = "💊"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf2_5",
        label = "5.",
        beforeBlank = "Every autumn, retired citizens are encouraged to ",
        afterBlank = " against the seasonal flu.",
        correctAnswer = "get vaccinated",
        hintTr = "aşı olmak",
        emoji = "💉"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf2_6",
        label = "6.",
        beforeBlank = "The dentist agreed to ",
        afterBlank = " a short course of painkillers for the wisdom tooth removal.",
        correctAnswer = "prescribe",
        hintTr = "reçete yazmak",
        emoji = "✍️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf2_7",
        label = "7.",
        beforeBlank = "Athletes sometimes have to ",
        afterBlank = " long months of rehabilitation after serious muscle tears.",
        correctAnswer = "endure",
        hintTr = "katlanmak / sabırla dayanmak",
        emoji = "⏳"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf2_8",
        label = "8.",
        beforeBlank = "The surgeon explained that she would need to ",
        afterBlank = " on her shoulder to restore full mobility.",
        correctAnswer = "undergo surgery",
        hintTr = "ameliyat olmak",
        emoji = "🏥"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf2_9",
        label = "9.",
        beforeBlank = "Scheduling an annual health ",
        afterBlank = " is the most reliable way to catch medical issues early.",
        correctAnswer = "check-up",
        hintTr = "sağlık kontrolü / genel muayene",
        emoji = "📋"
    ),
    BlankFillItem(
        id = "cefr_b1p_t02_bf2_10",
        label = "10.",
        beforeBlank = "All frontline healthcare workers are strictly required to be ",
        afterBlank = " against airborne contagions.",
        correctAnswer = "vaccinated",
        hintTr = "aşılanmış",
        emoji = "💉"
    )
)

val b1pTopic2InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "1. He ate undercooked seafood at a beach kiosk and suffered from severe ",
        optionA = "food poisoning",
        optionB = "sunburn",
        correctOption = "food poisoning",
        suffix = ".",
        emoji = "🤢",
        promptHint = "Bozuk veya az pişmiş yiyecekten zehirlenme: 'food poisoning'."
    ),
    InlineChoiceItem(
        prefix = "2. She bumped her knee against the sharp edge of the coffee table and developed a dark purple ",
        optionA = "bruise",
        optionB = "cough",
        correctOption = "bruise",
        suffix = ".",
        emoji = "🟣",
        promptHint = "Çarpma sonucu oluşan morluk / çürük: 'bruise'."
    ),
    InlineChoiceItem(
        prefix = "3. He took two paracetamol tablets because he had a pounding ",
        optionA = "headache",
        optionB = "wound",
        correctOption = "headache",
        suffix = " after working late.",
        emoji = "🤕",
        promptHint = "Zonklayan baş ağrısı: 'headache'."
    ),
    InlineChoiceItem(
        prefix = "4. The runner stepped awkwardly off the track and suffered a painful ",
        optionA = "sprained ankle",
        optionB = "rash",
        correctOption = "sprained ankle",
        suffix = ".",
        emoji = "🦶",
        promptHint = "Bilek bağlarının dönmesi/burkulması: 'sprained ankle'."
    ),
    InlineChoiceItem(
        prefix = "5. After hiking twenty kilometers in tight new boots, she found a watery ",
        optionA = "blister",
        optionB = "cold",
        correctOption = "blister",
        suffix = " on her heel.",
        emoji = "🫧",
        promptHint = "Sürtünmeden dolayı su toplayan kabarcık: 'blister'."
    ),
    InlineChoiceItem(
        prefix = "6. The room was stuffy and overheated, causing one of the students to ",
        optionA = "pass out",
        optionB = "come round",
        correctOption = "pass out",
        suffix = " suddenly.",
        emoji = "💫",
        promptHint = "Sıcak ve havasızlıktan bilincini yitirip bayılmak: 'pass out'."
    ),
    InlineChoiceItem(
        prefix = "7. A splash of cold water on her face helped her ",
        optionA = "come round",
        optionB = "throw up",
        correctOption = "come round",
        suffix = " within two minutes of fainting.",
        emoji = "👁️",
        promptHint = "Baygınlıktan sonra ayılmak / kendine gelmek: 'come round'."
    ),
    InlineChoiceItem(
        prefix = "8. The deep cut on his forearm was a serious ",
        optionA = "wound",
        optionB = "bruise",
        correctOption = "wound",
        suffix = " that required eight stitches.",
        emoji = "🩹",
        promptHint = "Dikiş gerektiren derin açık kesik: 'wound'."
    ),
    InlineChoiceItem(
        prefix = "9. He stayed in bed with a high fever, chills, and muscle aches caused by the seasonal ",
        optionA = "flu",
        optionB = "backache",
        correctOption = "flu",
        suffix = ".",
        emoji = "🤒",
        promptHint = "Ateş ve kırgınlık yapan bulaşıcı grip: 'flu'."
    ),
    InlineChoiceItem(
        prefix = "10. Doctors often prescribe a bottle of soothing ",
        optionA = "cough syrup",
        optionB = "laxatives",
        correctOption = "cough syrup",
        suffix = " to calm persistent chest irritation.",
        emoji = "🥄",
        promptHint = "Öksürüğü yatıştıran sıvı şurup: 'cough syrup'."
    )
)

val b1pTopic2InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "1. Drinking unpurified tap water during his trip caused an upset stomach and acute ",
        optionA = "diarrhea",
        optionB = "bruise",
        correctOption = "diarrhea",
        suffix = ".",
        emoji = "🚽",
        promptHint = "Sindirim bozukluğu kaynaklı ishal: 'diarrhea'."
    ),
    InlineChoiceItem(
        prefix = "2. He felt intense ",
        optionA = "nausea",
        optionB = "rash",
        correctOption = "nausea",
        suffix = " on the boat ride and rushed to the deck railing to breathe fresh air.",
        emoji = "🤮",
        promptHint = "Kusma isteği uyandıran mide bulantısı: 'nausea'."
    ),
    InlineChoiceItem(
        prefix = "3. It hurt so much to swallow that she could barely talk due to an inflamed ",
        optionA = "sore throat",
        optionB = "blister",
        correctOption = "sore throat",
        suffix = ".",
        emoji = "🗣️",
        promptHint = "Yutkunmayı zorlaştıran boğaz ağrısı: 'sore throat'."
    ),
    InlineChoiceItem(
        prefix = "4. Lifting heavy gym weights without proper warm-up resulted in severe lower ",
        optionA = "backache",
        optionB = "cold",
        correctOption = "backache",
        suffix = ".",
        emoji = "🧘",
        promptHint = "Ağır kaldırma sonucu bel ve sırt ağrısı: 'backache'."
    ),
    InlineChoiceItem(
        prefix = "5. Spending four hours under the Mediterranean sun without protective lotion led to a bright red ",
        optionA = "sunburn",
        optionB = "wound",
        correctOption = "sunburn",
        suffix = ".",
        emoji = "☀️",
        promptHint = "Güneş kremi sürmeden yanıp kızarmak: 'sunburn'."
    ),
    InlineChoiceItem(
        prefix = "6. She visited the clinic to ",
        optionA = "get vaccinated",
        optionB = "undergo surgery",
        correctOption = "get vaccinated",
        suffix = " against influenza before winter began.",
        emoji = "💉",
        promptHint = "Gribe karşı koruyucu aşı yaptırmak: 'get vaccinated'."
    ),
    InlineChoiceItem(
        prefix = "7. The orthopedic specialist recommended that he ",
        optionA = "undergo surgery",
        optionB = "pass out",
        correctOption = "undergo surgery",
        suffix = " to repair his torn knee ligament.",
        emoji = "🏥",
        promptHint = "Bağ onarımı için ameliyata girmek: 'undergo surgery'."
    ),
    InlineChoiceItem(
        prefix = "8. He took strong ",
        optionA = "painkillers",
        optionB = "sleeping pills",
        correctOption = "painkillers",
        suffix = " to manage the throbbing discomfort following dental work.",
        emoji = "💊",
        promptHint = "Diş çekimi sonrası ağrıyı dindiren ağrı kesiciler: 'painkillers'."
    ),
    InlineChoiceItem(
        prefix = "9. The physician decided to ",
        optionA = "prescribe",
        optionB = "endure",
        correctOption = "prescribe",
        suffix = " a ten-day course of penicillin for the bacterial infection.",
        emoji = "✍️",
        promptHint = "Doktorun antibiyotik reçete etmesi: 'prescribe'."
    ),
    InlineChoiceItem(
        prefix = "10. It is wise to visit the medical center once a year to ",
        optionA = "have a check-up",
        optionB = "throw up",
        correctOption = "have a check-up",
        suffix = " with your family doctor.",
        emoji = "📋",
        promptHint = "Yılda bir kez rutin sağlık kontrolünden geçmek: 'have a check-up'."
    )
)

val b1pTopic2TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q1_1",
        unitTitle = "Health problems and injuries",
        questionText = "1. An allergic skin reaction characterized by red, itchy patches is a ______.",
        optionA = "rash",
        optionB = "wound",
        optionC = "bruise",
        optionD = "blister",
        correctOption = "A",
        explanation = "Alerji veya tahriş sonucu deride oluşan kaşıntılı kızarıklık / döküntü: 'rash'.",
        illustrationEmoji = "🔴"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q1_2",
        unitTitle = "Health problems and injuries",
        questionText = "2. Expelling the contents of your stomach forcefully through the mouth is to ______.",
        optionA = "throw up",
        optionB = "pass out",
        optionC = "come round",
        optionD = "prescribe",
        correctOption = "A",
        explanation = "Mide içeriğini kusarak dışarı çıkarmak: 'throw up' (veya 'be sick').",
        illustrationEmoji = "🤮"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q1_3",
        unitTitle = "Health problems and injuries",
        questionText = "3. A small, fluid-filled pocket on the outer layer of skin caused by friction from shoes is a ______.",
        optionA = "blister",
        optionB = "bruise",
        optionC = "rash",
        optionD = "wound",
        correctOption = "A",
        explanation = "Ayakkabı sürtünmesiyle deride oluşan içi sıvı dolu kabarcık: 'blister'.",
        illustrationEmoji = "🫧"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q1_4",
        unitTitle = "Health problems and injuries",
        questionText = "4. When an individual loses consciousness due to heat or dehydration, they ______.",
        optionA = "pass out",
        optionB = "come round",
        optionC = "get better",
        optionD = "treat",
        correctOption = "A",
        explanation = "Sıcaklık veya susuzluktan bilincini kaybedip bayılmak: 'pass out' (faint).",
        illustrationEmoji = "💫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q1_5",
        unitTitle = "Health problems and injuries",
        questionText = "5. A bacterial gastrointestinal condition triggered by consuming contaminated food is ______.",
        optionA = "food poisoning",
        optionB = "sunburn",
        optionC = "flu",
        optionD = "sprained ankle",
        correctOption = "A",
        explanation = "Bozulmuş ya da bakterili gıdaların yenmesiyle ortaya çıkan rahatsızlık: 'food poisoning'.",
        illustrationEmoji = "🤢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q1_6",
        unitTitle = "Health problems and injuries",
        questionText = "6. Medications developed to combat bacterial infections and eliminate harmful microbes are ______.",
        optionA = "antibiotics",
        optionB = "painkillers",
        optionC = "laxatives",
        optionD = "sleeping pills",
        correctOption = "A",
        explanation = "Bakteriyel enfeksiyonları yok etmek için reçete edilen ilaçlar: 'antibiotics'.",
        illustrationEmoji = "🧫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q1_7",
        unitTitle = "Health problems and injuries",
        questionText = "7. A discolored blue or purple area beneath the skin caused by ruptured capillaries after a bump is a ______.",
        optionA = "bruise",
        optionB = "wound",
        optionC = "blister",
        optionD = "rash",
        correctOption = "A",
        explanation = "Darbe sonucu kılcal damarların kanamasıyla oluşan morluk / çürük: 'bruise'.",
        illustrationEmoji = "🟣"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q1_8",
        unitTitle = "Health problems and injuries",
        questionText = "8. To regain consciousness and awareness after fainting or anesthesia is to ______.",
        optionA = "come round",
        optionB = "pass out",
        optionC = "throw up",
        optionD = "suffer from",
        correctOption = "A",
        explanation = "Bayıldıktan sonra gözünü açıp bilincine kavuşmak: 'come round'.",
        illustrationEmoji = "👁️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q1_9",
        unitTitle = "Health problems and injuries",
        questionText = "9. Pain experienced in the throat that makes swallowing difficult, often accompanying a cold, is a ______.",
        optionA = "sore throat",
        optionB = "headache",
        optionC = "backache",
        optionD = "stomach bug",
        correctOption = "A",
        explanation = "Yutkunmayı acı verici kılan boğaz tahrişi / ağrısı: 'sore throat'.",
        illustrationEmoji = "🗣️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q1_10",
        unitTitle = "Health problems and injuries",
        questionText = "10. A general medical consultation where a doctor conducts preventive physical tests is a ______.",
        optionA = "check-up",
        optionB = "surgery",
        optionC = "prescription",
        optionD = "vaccination",
        correctOption = "A",
        explanation = "Doktorun genel sağlık taraması yaptığı muayene: 'check-up'.",
        illustrationEmoji = "📋"
    )
)

val b1pTopic2TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q2_1",
        unitTitle = "Health problems and injuries",
        questionText = "1. Inflammation and painful erythema of the skin caused by excessive ultraviolet radiation is a ______.",
        optionA = "sunburn",
        optionB = "rash",
        optionC = "bruise",
        optionD = "wound",
        correctOption = "A",
        explanation = "Güneş ışınlarına fazla maruz kalmaktan kaynaklanan deri yanığı: 'sunburn'.",
        illustrationEmoji = "☀️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q2_2",
        unitTitle = "Health problems and injuries",
        questionText = "2. An injury involving torn or overstretched ligaments in the joint connecting foot and leg is a ______.",
        optionA = "sprained ankle",
        optionB = "backache",
        optionC = "wound",
        optionD = "bruise",
        correctOption = "A",
        explanation = "Ayak bileği bağlarının zedelenmesi veya burkulması: 'sprained ankle'.",
        illustrationEmoji = "🦶"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q2_3",
        unitTitle = "Health problems and injuries",
        questionText = "3. Pharmaceutical remedies designed to facilitate bowel movements and alleviate constipation are ______.",
        optionA = "laxatives",
        optionB = "antidepressants",
        optionC = "antibiotics",
        optionD = "painkillers",
        correctOption = "A",
        explanation = "Kabızlığı gidermek ve bağırsakları rahatlatmak için kullanılan ilaçlar: 'laxatives' (müshil).",
        illustrationEmoji = "🌿"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q2_4",
        unitTitle = "Health problems and injuries",
        questionText = "4. To tolerate or bear ongoing chronic pain or distressing symptoms over time is to ______ it.",
        optionA = "endure",
        optionB = "prescribe",
        optionC = "come round",
        optionD = "pass out",
        correctOption = "A",
        explanation = "Zorlu bir ağrıya veya rahatsızlığa sabırla katlanmak: 'endure'.",
        illustrationEmoji = "⏳"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q2_5",
        unitTitle = "Health problems and injuries",
        questionText = "5. A common viral infection causing sneezing, mild fatigue, and nasal congestion without high fever is a ______.",
        optionA = "cold",
        optionB = "food poisoning",
        optionC = "wound",
        optionD = "sprained ankle",
        correctOption = "A",
        explanation = "Burun akıntısı ve hapşırmayla geçen hafif viral enfeksiyon: 'cold' (nezle).",
        illustrationEmoji = "🤧"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q2_6",
        unitTitle = "Health problems and injuries",
        questionText = "6. To enter a surgical operating theater to have an organ or joint medically repaired is to ______.",
        optionA = "undergo surgery",
        optionB = "have a check-up",
        optionC = "catch a cold",
        optionD = "get vaccinated",
        correctOption = "A",
        explanation = "Hastanede ameliyata girmek / cerrahi operasyon geçirmek: 'undergo surgery'.",
        illustrationEmoji = "🏥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q2_7",
        unitTitle = "Health problems and injuries",
        questionText = "7. Medications formulated to assist patients suffering from chronic insomnia to fall asleep are ______.",
        optionA = "sleeping pills",
        optionB = "cough syrup",
        optionC = "painkillers",
        optionD = "laxatives",
        correctOption = "A",
        explanation = "Uykusuzluk çekenlerin uykuya dalmasını kolaylaştıran haplar: 'sleeping pills'.",
        illustrationEmoji = "💤"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q2_8",
        unitTitle = "Health problems and injuries",
        questionText = "8. When a patient gradually recovers physical strength and health following an illness, they ______.",
        optionA = "get better",
        optionB = "pass out",
        optionC = "throw up",
        optionD = "fall ill",
        correctOption = "A",
        explanation = "Hastalık sonrasında sağlığına kavuşmak / iyileşmek: 'get better'.",
        illustrationEmoji = "🌱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q2_9",
        unitTitle = "Health problems and injuries",
        questionText = "9. The unpleasant sensation in the stomach that signals an urge to vomit is known as ______.",
        optionA = "nausea",
        optionB = "headache",
        optionC = "blister",
        optionD = "rash",
        correctOption = "A",
        explanation = "Midede hissedilen kusma öncesi bulantı hissi: 'nausea'.",
        illustrationEmoji = "🤮"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q2_10",
        unitTitle = "Health problems and injuries",
        questionText = "10. A severe deep cut in the flesh caused by a blade, glass, or sharp projectile is classified as a ______.",
        optionA = "wound",
        optionB = "bruise",
        optionC = "sunburn",
        optionD = "rash",
        correctOption = "A",
        explanation = "Bıçak, cam gibi nesnelerin açtığı derin kesik veya yara: 'wound'.",
        illustrationEmoji = "🩹"
    )
)

val b1pTopic2TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q3_1",
        unitTitle = "Health problems and injuries",
        questionText = "1. Joe is ______ a terrible cold.",
        optionA = "passing out",
        optionB = "suffering from",
        optionC = "getting ill",
        optionD = "coming round",
        correctOption = "B",
        explanation = "Bir hastalığın sıkıntısını çekmek / muzdarip olmak için 'suffering from' kullanılır.",
        illustrationEmoji = "🤧"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q3_2",
        unitTitle = "Health problems and injuries",
        questionText = "2. During her first trimester of pregnancy, Maria often experienced morning ______.",
        optionA = "bruises",
        optionB = "cough",
        optionC = "flu",
        optionD = "nausea",
        correctOption = "D",
        explanation = "Hamilelikte sık görülen sabah bulantısı: 'morning nausea'.",
        illustrationEmoji = "🤮"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q3_3",
        unitTitle = "Health problems and injuries",
        questionText = "3. Ken went to see his dentist about his ______.",
        optionA = "rash",
        optionB = "toothache",
        optionC = "bruise",
        optionD = "nausea",
        correctOption = "B",
        explanation = "Diş hekimine gitmeyi gerektiren diş ağrısı: 'toothache'.",
        illustrationEmoji = "🦷"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q3_4",
        unitTitle = "Health problems and injuries",
        questionText = "4. My back was really hurting, so I took some ______.",
        optionA = "painkillers",
        optionB = "laxatives",
        optionC = "antibiotics",
        optionD = "antidepressants",
        correctOption = "A",
        explanation = "Sırt ağrısını hafifletmek için alınan ağrı kesiciler: 'painkillers'.",
        illustrationEmoji = "💊"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q3_5",
        unitTitle = "Health problems and injuries",
        questionText = "5. Sarah ______ to remove her appendix.",
        optionA = "got vaccinated",
        optionB = "had a check-up",
        optionC = "underwent surgery",
        optionD = "endured pain",
        correctOption = "C",
        explanation = "Apandisiti aldırmak için ameliyat olmak: 'underwent surgery'.",
        illustrationEmoji = "🏥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q3_6",
        unitTitle = "Health problems and injuries",
        questionText = "6. Sandra got ______ after eating raw chicken.",
        optionA = "flu",
        optionB = "sore throat",
        optionC = "a fever",
        optionD = "food poisoning",
        correctOption = "D",
        explanation = "Çiğ tavuk yemekten kaynaklanan gıda zehirlenmesi: 'food poisoning'.",
        illustrationEmoji = "🤢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q3_7",
        unitTitle = "Health problems and injuries",
        questionText = "7. I had a large ______ on my leg where my brother had kicked me.",
        optionA = "blister",
        optionB = "bruise",
        optionC = "rash",
        optionD = "sunburn",
        correctOption = "B",
        explanation = "Tekme veya çarpma sonucu bacakta oluşan morluk: 'bruise'.",
        illustrationEmoji = "🟣"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q3_8",
        unitTitle = "Health problems and injuries",
        questionText = "8. Sally’s allergic to berries. Whenever she eats them, she gets an awful ______.",
        optionA = "rash",
        optionB = "headache",
        optionC = "sore throat",
        optionD = "sunburn",
        correctOption = "A",
        explanation = "Alerji sebebiyle ciltte beliren kaşıntılı döküntü / kızarıklık: 'rash'.",
        illustrationEmoji = "🔴"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q3_9",
        unitTitle = "Health problems and injuries",
        questionText = "9. There’s a nasty ______ going round the office at the moment.",
        optionA = "blister",
        optionB = "wound",
        optionC = "stomach bug",
        optionD = "sprained ankle",
        correctOption = "C",
        explanation = "Ofiste kişiden kişiye bulaşan mide virüsü: 'stomach bug'.",
        illustrationEmoji = "🦠"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t02_q3_10",
        unitTitle = "Health problems and injuries",
        questionText = "10. After hiking all day, Jane noticed she had a painful ______ on her heel.",
        optionA = "sore throat",
        optionB = "nausea",
        optionC = "sunburn",
        optionD = "blister",
        correctOption = "D",
        explanation = "Tüm gün yürüdükten sonra topukta oluşan su toplamış kabarcık: 'blister'.",
        illustrationEmoji = "🫧"
    )
)

// ============================================================================
// B1+ Topic 3: Air travel
// ============================================================================

val b1pTopic3BlankFill1WordBank = listOf(
    "aisle seat", "baggage claim", "boarding gate", "check in", "delayed",
    "lands", "overhead compartment", "seatbelt", "security", "take off"
)

val b1pTopic3BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t03_bf1_1",
        label = "1.",
        beforeBlank = "You should ",
        afterBlank = " online twenty-four hours before departure to choose your seat.",
        correctAnswer = "check in",
        hintTr = "bilet / bagaj kaydı yaptırmak",
        emoji = "🧳"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf1_2",
        label = "2.",
        beforeBlank = "Keep your mobile phone and keys in your coat before going through the ",
        afterBlank = " scanner.",
        correctAnswer = "security",
        hintTr = "güvenlik kontrolü",
        emoji = "🔍"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf1_3",
        label = "3.",
        beforeBlank = "All passengers must return to their seats and fasten their ",
        afterBlank = " during unexpected turbulence.",
        correctAnswer = "seatbelt",
        hintTr = "emniyet kemeri",
        emoji = "🔒"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf1_4",
        label = "4.",
        beforeBlank = "I lifted my backpack and slid it safely inside the ",
        afterBlank = " above row 18.",
        correctAnswer = "overhead compartment",
        hintTr = "baş üstü dolabı",
        emoji = "💼"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf1_5",
        label = "5.",
        beforeBlank = "She stood near ",
        afterBlank = " 22 waiting for priority boarding to begin.",
        correctAnswer = "boarding gate",
        hintTr = "biniş kapısı / uçuş kapısı",
        emoji = "🚪"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf1_6",
        label = "6.",
        beforeBlank = "We watched the heavy twin-engine jet ",
        afterBlank = " effortlessly into the morning clouds.",
        correctAnswer = "take off",
        hintTr = "havalanmak / kalkış yapmak",
        emoji = "🛫"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf1_7",
        label = "7.",
        beforeBlank = "Our departure was ",
        afterBlank = " by an hour because technicians were replacing a sensor.",
        correctAnswer = "delayed",
        hintTr = "rötarlı / gecikmiş",
        emoji = "⏰"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf1_8",
        label = "8.",
        beforeBlank = "As soon as the aircraft ",
        afterBlank = " on the runway, passengers unbuckled their seatbelts.",
        correctAnswer = "lands",
        hintTr = "iniş yapmak / yere inmek",
        emoji = "🛬"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf1_9",
        label = "9.",
        beforeBlank = "He booked an ",
        afterBlank = " so that he wouldn't have to disturb other passengers to stretch his legs.",
        correctAnswer = "aisle seat",
        hintTr = "koridor kenarı koltuk",
        emoji = "💺"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf1_10",
        label = "10.",
        beforeBlank = "Head straight downstairs to the ",
        afterBlank = " to collect your checked suitcases from carousel 3.",
        correctAnswer = "baggage claim",
        hintTr = "bagaj teslim alanı",
        emoji = "🧳"
    )
)

val b1pTopic3BlankFill2WordBank = listOf(
    "board", "boarding pass", "cabin crew", "captain", "connecting flight",
    "customs", "drop off", "life vest", "pick up", "window seat"
)

val b1pTopic3BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t03_bf2_1",
        label = "1.",
        beforeBlank = "Can you drive me to the departures ramp to ",
        afterBlank = " me before 7:00 AM?",
        correctAnswer = "drop off",
        hintTr = "(birini) arabayla bırakmak",
        emoji = "🚗"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf2_2",
        label = "2.",
        beforeBlank = "I will be waiting outside the terminal with my hazard lights on to ",
        afterBlank = " you when you arrive.",
        correctAnswer = "pick up",
        hintTr = "(birini) arabayla karşılamak / almak",
        emoji = "🚙"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf2_3",
        label = "3.",
        beforeBlank = "Have your passport and printed ",
        afterBlank = " ready to present to the ground agent.",
        correctAnswer = "boarding pass",
        hintTr = "biniş kartı",
        emoji = "📱"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf2_4",
        label = "4.",
        beforeBlank = "Gate agents will invite passengers traveling with small children to ",
        afterBlank = " the aircraft first.",
        correctAnswer = "board",
        hintTr = "uçağa binmek",
        emoji = "✈️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf2_5",
        label = "5.",
        beforeBlank = "Because there were no non-stop options to Tokyo, we booked a ",
        afterBlank = " via Frankfurt.",
        correctAnswer = "connecting flight",
        hintTr = "aktarmalı uçuş",
        emoji = "🔄"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf2_6",
        label = "6.",
        beforeBlank = "International travelers must declare commercial goods and restricted items at ",
        afterBlank = ".",
        correctAnswer = "customs",
        hintTr = "gümrük",
        emoji = "🛃"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf2_7",
        label = "7.",
        beforeBlank = "The little boy leaned against the glass of his ",
        afterBlank = " to watch the city lights below.",
        correctAnswer = "window seat",
        hintTr = "cam kenarı koltuk",
        emoji = "🪟"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf2_8",
        label = "8.",
        beforeBlank = "The safety briefing showed passengers how to inflate their emergency ",
        afterBlank = " using the red toggle.",
        correctAnswer = "life vest",
        hintTr = "can yeleği",
        emoji = "🦺"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf2_9",
        label = "9.",
        beforeBlank = "The polite ",
        afterBlank = " walked through the aisles ensuring all tray tables were folded away.",
        correctAnswer = "cabin crew",
        hintTr = "kabin ekibi",
        emoji = "👥"
    ),
    BlankFillItem(
        id = "cefr_b1p_t03_bf2_10",
        label = "10.",
        beforeBlank = "The ",
        afterBlank = " turned on the seatbelt sign as the aircraft encountered bumpy air currents.",
        correctAnswer = "captain",
        hintTr = "kaptan pilot",
        emoji = "👨‍✈️"
    )
)

val b1pTopic3InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "1. Please remain seated with your seatbelt fastened while the aircraft is ",
        optionA = "taking off",
        optionB = "landing",
        correctOption = "taking off",
        suffix = " into the sky.",
        emoji = "🛫",
        promptHint = "Uçağın gökyüzüne doğru havalanması / kalkış yapması: 'taking off'."
    ),
    InlineChoiceItem(
        prefix = "2. Our flight was ",
        optionA = "delayed",
        optionB = "booked",
        correctOption = "delayed",
        suffix = " by two hours due to dense winter fog over the runway.",
        emoji = "⏰",
        promptHint = "Sis nedeniyle uçuşun ertelenmesi / rötar yapması: 'delayed'."
    ),
    InlineChoiceItem(
        prefix = "3. Passengers must place their small suitcases inside the ",
        optionA = "overhead compartment",
        optionB = "baggage claim",
        correctOption = "overhead compartment",
        suffix = " above their row.",
        emoji = "💼",
        promptHint = "Koltukların üstündeki el bagajı dolabı: 'overhead compartment'."
    ),
    InlineChoiceItem(
        prefix = "4. I had to remove my laptop and shoes when I went through the ",
        optionA = "security checkpoint",
        optionB = "departure lounge",
        correctOption = "security checkpoint",
        suffix = ".",
        emoji = "🔍",
        promptHint = "Cihaz ve eşyaların tarandığı güvenlik kontrol noktası: 'security checkpoint'."
    ),
    InlineChoiceItem(
        prefix = "5. She prefers an ",
        optionA = "aisle seat",
        optionB = "window seat",
        correctOption = "aisle seat",
        suffix = " because she likes having extra legroom and getting up easily.",
        emoji = "💺",
        promptHint = "Koridora bakan ve rahat kalkılan koltuk: 'aisle seat'."
    ),
    InlineChoiceItem(
        prefix = "6. We checked the flight numbers on the central ",
        optionA = "departures and arrivals board",
        optionB = "emergency exit",
        correctOption = "departures and arrivals board",
        suffix = " to see if our gate was open.",
        emoji = "📋",
        promptHint = "Uçuş saatleri ve kapı numaralarını gösteren pano: 'departures and arrivals board'."
    ),
    InlineChoiceItem(
        prefix = "7. I drove my brother to Terminal 2 this morning to ",
        optionA = "drop",
        optionB = "pick",
        correctOption = "drop",
        suffix = " him off before his journey.",
        emoji = "🚗",
        promptHint = "Birini arabayla havaalanına bırakmak: 'drop him off'."
    ),
    InlineChoiceItem(
        prefix = "8. Airline ground staff will scan your barcode at the ",
        optionA = "boarding gate",
        optionB = "check-in counter",
        correctOption = "boarding gate",
        suffix = " before allowing you onto the bridge.",
        emoji = "🚪",
        promptHint = "Uçağa biniş körüğünün kapısı: 'boarding gate'."
    ),
    InlineChoiceItem(
        prefix = "9. He watched the pilot skillfully ",
        optionA = "land",
        optionB = "take off",
        correctOption = "land",
        suffix = " the plane onto the runway in heavy rain.",
        emoji = "🛬",
        promptHint = "Uçağı piste tekerlek koyarak indirmek: 'land'."
    ),
    InlineChoiceItem(
        prefix = "10. After international arrivals land, all travellers must show passports at ",
        optionA = "customs",
        optionB = "departure lounge",
        correctOption = "customs",
        suffix = ".",
        emoji = "🛃",
        promptHint = "Uluslararası varışlarda gümrük ve pasaport denetimi: 'customs / passport control'."
    )
)

val b1pTopic3InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "1. If you buy your airfare early on the website, it is much cheaper to ",
        optionA = "book",
        optionB = "change",
        correctOption = "book",
        suffix = " your ticket.",
        emoji = "🎫",
        promptHint = "Erkenden bilet ayırtmak / satın almak: 'book your ticket'."
    ),
    InlineChoiceItem(
        prefix = "2. We waited twenty minutes by the carousel in the ",
        optionA = "baggage claim area",
        optionB = "overhead compartment",
        correctOption = "baggage claim area",
        suffix = " to collect our heavy suitcases.",
        emoji = "🧳",
        promptHint = "İnişte bavulların banttan alındığı bagaj teslim alanı: 'baggage claim area'."
    ),
    InlineChoiceItem(
        prefix = "3. The friendly ",
        optionA = "flight attendant",
        optionB = "captain",
        correctOption = "flight attendant",
        suffix = " served hot coffee and explained safety rules to passengers.",
        emoji = "👩‍✈️",
        promptHint = "Yolculara ikramda bulunan ve kuralları anlatan uçuş görevlisi: 'flight attendant'."
    ),
    InlineChoiceItem(
        prefix = "4. Children love sitting in a ",
        optionA = "window seat",
        optionB = "aisle seat",
        correctOption = "window seat",
        suffix = " so they can look down at the clouds and mountains.",
        emoji = "🪟",
        promptHint = "Bulutları ve manzarayı izlemeyi sağlayan cam kenarı koltuk: 'window seat'."
    ),
    InlineChoiceItem(
        prefix = "5. Because our original flight arrived late, we had to run across the terminal to make our ",
        optionA = "connection",
        optionB = "check-in",
        correctOption = "connection",
        suffix = ".",
        emoji = "🔄",
        promptHint = "Aktarmalı sonraki uçağa yetişmek: 'make our connection'."
    ),
    InlineChoiceItem(
        prefix = "6. The aircraft ",
        optionA = "captain",
        optionB = "cabin crew",
        correctOption = "captain",
        suffix = " made an announcement from the cockpit regarding the smooth flying weather.",
        emoji = "👨‍✈️",
        promptHint = "Kokpitten anons yapan sorumlu kaptan pilot: 'captain'."
    ),
    InlineChoiceItem(
        prefix = "7. You are allowed to bring one small piece of ",
        optionA = "carry-on luggage",
        optionB = "airsickness bag",
        correctOption = "carry-on luggage",
        suffix = " into the passenger cabin.",
        emoji = "🎒",
        promptHint = "Uçak kabinine sokulabilen el bagajı: 'carry-on luggage'."
    ),
    InlineChoiceItem(
        prefix = "8. A luminous green sign indicates the position of every emergency ",
        optionA = "exit",
        optionB = "lounge",
        correctOption = "exit",
        suffix = " on the aircraft.",
        emoji = "🚨",
        promptHint = "Uçaktaki tahliye ve acil çıkış kapısı: 'emergency exit'."
    ),
    InlineChoiceItem(
        prefix = "9. In case of a water landing, every seat is equipped with a yellow ",
        optionA = "life vest",
        optionB = "seatbelt",
        correctOption = "life vest",
        suffix = " underneath it.",
        emoji = "🦺",
        promptHint = "Suya inişte koltuk altında bulunan şişirilebilir can yeleği: 'life vest'."
    ),
    InlineChoiceItem(
        prefix = "10. My sister came to the arrivals hall with her car to ",
        optionA = "pick",
        optionB = "drop",
        correctOption = "pick",
        suffix = " me up from the airport.",
        emoji = "🚙",
        promptHint = "Havaalanına inen birini arabayla karşılayıp almak: 'pick me up'."
    )
)

val b1pTopic3TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q1_1",
        unitTitle = "Air travel",
        questionText = "1. The large central building where passengers arrive, check in, and proceed to flights is the ______.",
        optionA = "terminal",
        optionB = "overhead compartment",
        optionC = "life vest",
        optionD = "airsickness bag",
        correctOption = "A",
        explanation = "Tüm havalimanı ana operasyonlarının ve bilet işlemlerinin yürütüldüğü bina: 'terminal'.",
        illustrationEmoji = "🏢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q1_2",
        unitTitle = "Air travel",
        questionText = "2. When an airplane leaves the ground and climbs upward into the atmosphere, it ______.",
        optionA = "takes off",
        optionB = "lands",
        optionC = "checks in",
        optionD = "drops off",
        correctOption = "A",
        explanation = "Uçağın yerden tekerlek kesip göğe yükselmesi / kalkması: 'takes off'.",
        illustrationEmoji = "🛫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q1_3",
        unitTitle = "Air travel",
        questionText = "3. The official airline desk where you present your ticket, receive a boarding pass, and weigh baggage is the ______.",
        optionA = "check-in counter",
        optionB = "emergency exit",
        optionC = "baggage claim",
        optionD = "window seat",
        correctOption = "A",
        explanation = "Bilet gösterilen, biniş kartı alınan ve bagaj verilen banko: 'check-in counter'.",
        illustrationEmoji = "🧳"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q1_4",
        unitTitle = "Air travel",
        questionText = "4. A flight scheduled to leave later than its published timetable is described as ______.",
        optionA = "delayed",
        optionB = "booked",
        optionC = "boarded",
        optionD = "picked up",
        correctOption = "A",
        explanation = "Tarifeli kalkış saatinden daha geç hareket eden uçuş: 'delayed' (rötarlı).",
        illustrationEmoji = "⏰"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q1_5",
        unitTitle = "Air travel",
        questionText = "5. The spacious airport zone past security equipped with shops, cafés, and armchairs is the ______.",
        optionA = "departure lounge",
        optionB = "runway",
        optionC = "customs",
        optionD = "check-in counter",
        correctOption = "A",
        explanation = "Güvenlik kontrolünden sonra uçuşu beklemek için oturulan geniş salon: 'departure lounge'.",
        illustrationEmoji = "🛋️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q1_6",
        unitTitle = "Air travel",
        questionText = "6. The specific desk and doorway where passengers wait to enter the aeroplane bridge is the ______.",
        optionA = "boarding gate",
        optionB = "baggage claim",
        optionC = "terminal",
        optionD = "security checkpoint",
        correctOption = "A",
        explanation = "Biniş kartının okutulup uçağa geçildiği uçuş kapısı: 'boarding gate'.",
        illustrationEmoji = "🚪"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q1_7",
        unitTitle = "Air travel",
        questionText = "7. The enclosed storage bin positioned above passenger seats on an airplane is the ______.",
        optionA = "overhead compartment",
        optionB = "baggage claim",
        optionC = "terminal",
        optionD = "customs",
        correctOption = "A",
        explanation = "Kabin içinde koltukların üzerindeki eşya dolabı: 'overhead compartment'.",
        illustrationEmoji = "💼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q1_8",
        unitTitle = "Air travel",
        questionText = "8. A passenger seat located directly next to the central walking corridor inside the aircraft is an ______.",
        optionA = "aisle seat",
        optionB = "window seat",
        optionC = "emergency exit",
        optionD = "overhead compartment",
        correctOption = "A",
        explanation = "Uçağın koridor tarafındaki koltuk: 'aisle seat'.",
        illustrationEmoji = "💺"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q1_9",
        unitTitle = "Air travel",
        questionText = "9. The chief pilot holding ultimate legal command over the aircraft and crew is the ______.",
        optionA = "captain",
        optionB = "flight attendant",
        optionC = "baggage claim",
        optionD = "passenger",
        correctOption = "A",
        explanation = "Uçağın ve uçuş güvenliğinin en üst yetkilisi olan baş pilot: 'captain'.",
        illustrationEmoji = "👨‍✈️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q1_10",
        unitTitle = "Air travel",
        questionText = "10. Taking another subsequent aircraft to complete your itinerary because no direct flight exists is a ______.",
        optionA = "connecting flight",
        optionB = "life vest",
        optionC = "boarding pass",
        optionD = "terminal",
        correctOption = "A",
        explanation = "Direkt uçuş olmadığı için ara bir noktada başka uçağa binmek: 'connecting flight' (aktarmalı uçuş).",
        illustrationEmoji = "🔄"
    )
)

val b1pTopic3TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q2_1",
        unitTitle = "Air travel",
        questionText = "1. When an aircraft descends from the air and touches down onto the tarmac runway, it ______.",
        optionA = "lands",
        optionB = "takes off",
        optionC = "checks in",
        optionD = "delays",
        correctOption = "A",
        explanation = "Uçağın alçalıp piste tekerlek koyması: 'lands' (iniş yapar).",
        illustrationEmoji = "🛬"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q2_2",
        unitTitle = "Air travel",
        questionText = "2. The hall where incoming travelers gather around moving conveyer belts to retrieve their luggage is the ______.",
        optionA = "baggage claim area",
        optionB = "departure lounge",
        optionC = "check-in counter",
        optionD = "security checkpoint",
        correctOption = "A",
        explanation = "Uçaktan indikten sonra bavulların banttan alındığı yer: 'baggage claim area'.",
        illustrationEmoji = "🧳"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q2_3",
        unitTitle = "Air travel",
        questionText = "3. The printed or digital document displaying your seat allocation and flight barcode is your ______.",
        optionA = "boarding pass",
        optionB = "seatbelt",
        optionC = "airsickness bag",
        optionD = "customs",
        correctOption = "A",
        explanation = "Koltuk numarasını ve biniş barkodunu gösteren belge: 'boarding pass' (biniş kartı).",
        illustrationEmoji = "📱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q2_4",
        unitTitle = "Air travel",
        questionText = "4. Entering an aircraft to embark on an air journey is described as to ______ a plane.",
        optionA = "board",
        optionB = "drop off",
        optionC = "land",
        optionD = "delay",
        correctOption = "A",
        explanation = "Seyahat etmek üzere uçağa binmek: to 'board' a plane.",
        illustrationEmoji = "✈️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q2_5",
        unitTitle = "Air travel",
        questionText = "5. A passenger seat positioned against the exterior wall offering panoramic sky views is a ______.",
        optionA = "window seat",
        optionB = "aisle seat",
        optionC = "connection",
        optionD = "terminal",
        correctOption = "A",
        explanation = "Dışarıyı izleme imkanı sunan pencere kenarı koltuk: 'window seat'.",
        illustrationEmoji = "🪟"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q2_6",
        unitTitle = "Air travel",
        questionText = "6. The safety belt clicked around your waist during taxiing, turbulence, takeoff, and landing is a ______.",
        optionA = "seatbelt",
        optionB = "life vest",
        optionC = "carry-on",
        optionD = "boarding pass",
        correctOption = "A",
        explanation = "Kalkış, iniş ve sarsıntılarda bele bağlanan emniyet kemeri: 'seatbelt'.",
        illustrationEmoji = "🔒"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q2_7",
        unitTitle = "Air travel",
        questionText = "7. The collective personnel responsible for passenger safety and hospitality during a flight are the ______.",
        optionA = "cabin crew",
        optionB = "customs",
        optionC = "passengers",
        optionD = "security checkpoints",
        correctOption = "A",
        explanation = "Uçuş boyunca güvenlik ve servis hizmeti veren ekibin tamamı: 'cabin crew'.",
        illustrationEmoji = "👥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q2_8",
        unitTitle = "Air travel",
        questionText = "8. An inflatable flotation garment stored under your seat for marine emergency situations is a ______.",
        optionA = "life vest",
        optionB = "seatbelt",
        optionC = "airsickness bag",
        optionD = "carry-on",
        correctOption = "A",
        explanation = "Suya acil iniş senaryolarında kullanılan şişirilebilir can yeleği: 'life vest'.",
        illustrationEmoji = "🦺"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q2_9",
        unitTitle = "Air travel",
        questionText = "9. A small paper pouch provided in the seat pocket for passengers feeling air nausea is an ______.",
        optionA = "airsickness bag",
        optionB = "overhead compartment",
        optionC = "boarding pass",
        optionD = "emergency exit",
        correctOption = "A",
        explanation = "Midesi bulanan yolcular için koltuk cebinde hazır bulundurulan kese: 'airsickness bag'.",
        illustrationEmoji = "🤢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q2_10",
        unitTitle = "Air travel",
        questionText = "10. The immigration checkpoint where state border agents verify visas and identity documents is ______.",
        optionA = "passport control",
        optionB = "departure lounge",
        optionC = "baggage claim",
        optionD = "boarding gate",
        correctOption = "A",
        explanation = "Sınır görevlilerinin pasaport ve vize kontrolü yaptığı nokta: 'passport control'.",
        illustrationEmoji = "🛂"
    )
)

val b1pTopic3TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q3_1",
        unitTitle = "Air travel",
        questionText = "1. They searched my bag at the ______.",
        optionA = "passport control",
        optionB = "check-in counter",
        optionC = "security checkpoint",
        optionD = "baggage claim",
        correctOption = "C",
        explanation = "Çantaların X-ray cihazından geçirilip arandığı yer: 'security checkpoint'.",
        illustrationEmoji = "🔍"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q3_2",
        unitTitle = "Air travel",
        questionText = "2. I went to collect my suitcase from the ______.",
        optionA = "departure lounge",
        optionB = "baggage claim",
        optionC = "customs",
        optionD = "check-in counter",
        correctOption = "B",
        explanation = "Bavulun teslim alındığı bagaj alım salonu: 'baggage claim'.",
        illustrationEmoji = "🧳"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q3_3",
        unitTitle = "Air travel",
        questionText = "3. I felt nausea during the flight, and I had to use the ______.",
        optionA = "airsickness bag",
        optionB = "overhead compartment",
        optionC = "cabin crew",
        optionD = "emergency exit",
        correctOption = "A",
        explanation = "Uçuş esnasında mide bulantısı yaşandığında kullanılan uçak tutma torbası: 'airsickness bag'.",
        illustrationEmoji = "🤢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q3_4",
        unitTitle = "Air travel",
        questionText = "4. The ______ landed the plane safely despite the bad weather.",
        optionA = "flight attendant",
        optionB = "captain",
        optionC = "cabin crew",
        optionD = "check-in counter",
        correctOption = "B",
        explanation = "Uçağı güvenle inişe geçiren sorumlu kaptan pilot: 'captain'.",
        illustrationEmoji = "👨‍✈️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q3_5",
        unitTitle = "Air travel",
        questionText = "5. We had to switch off our phones while the plane was ______.",
        optionA = "picking up",
        optionB = "dropping off",
        optionC = "boarding",
        optionD = "taking off",
        correctOption = "D",
        explanation = "Uçak yerden havalanırken (taking off) telefonlar kapatılır veya uçak moduna alınır.",
        illustrationEmoji = "🛫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q3_6",
        unitTitle = "Air travel",
        questionText = "6. The flight attendant told me to fasten my ______.",
        optionA = "airsickness bag",
        optionB = "seatbelt",
        optionC = "emergency exit",
        optionD = "carry-on luggage",
        correctOption = "B",
        explanation = "Uçuş görevlisinin bağlanmasını istediği emniyet kemeri: 'fasten seatbelt'.",
        illustrationEmoji = "🔒"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q3_7",
        unitTitle = "Air travel",
        questionText = "7. I didn’t have much ______, just a small bag with a book in it.",
        optionA = "carry-on luggage",
        optionB = "boarding pass",
        optionC = "customs",
        optionD = "baggage claim",
        correctOption = "A",
        explanation = "Uçağa alınan küçük el / kabin bagajı: 'carry-on luggage'.",
        illustrationEmoji = "🎒"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q3_8",
        unitTitle = "Air travel",
        questionText = "8. While waiting for her flight, Sarah found a comfortable seat in the ______ and enjoyed a cup of coffee.",
        optionA = "runway",
        optionB = "security checkpoint",
        optionC = "check-in counter",
        optionD = "departure lounge",
        correctOption = "D",
        explanation = "Uçuş saatini beklerken kahve içilip oturulan yolcu bekleme salonu: 'departure lounge'.",
        illustrationEmoji = "🛋️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q3_9",
        unitTitle = "Air travel",
        questionText = "9. We called a taxi to drop us off in front of ______ B.",
        optionA = "departure lounge",
        optionB = "runway",
        optionC = "terminal",
        optionD = "boarding gate",
        correctOption = "C",
        explanation = "Taksiyle önüne gelinen havalimanı ana binası: 'terminal' (Terminal B).",
        illustrationEmoji = "🏢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t03_q3_10",
        unitTitle = "Air travel",
        questionText = "10. We queued up at the ______ to get on the plane.",
        optionA = "security checkpoint",
        optionB = "terminal",
        optionC = "boarding gate",
        optionD = "baggage claim",
        correctOption = "C",
        explanation = "Uçağa binmek üzere sıraya girilen biniş kapısı: 'boarding gate'.",
        illustrationEmoji = "🚪"
    )
)

// ============================================================================
// B1+ Topic 4: Crime and punishment
// ============================================================================

val b1pTopic4BlankFill1WordBank = listOf(
    "acquitted", "arrest", "charge", "court", "evidence",
    "guilty", "interrogate", "jury", "suspect", "trial"
)

val b1pTopic4BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t04_bf1_1",
        label = "1.",
        beforeBlank = "Officers obtained sufficient proof to ",
        afterBlank = " the shoplifter outside the department store.",
        correctAnswer = "arrest",
        hintTr = "tutuklamak / gözaltına almak",
        emoji = "🚔"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf1_2",
        label = "2.",
        beforeBlank = "Detectives cordoned off the building to prevent anyone from tampering with the ",
        afterBlank = ".",
        correctAnswer = "evidence",
        hintTr = "delil / kanıt",
        emoji = "🔍"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf1_3",
        label = "3.",
        beforeBlank = "The prosecution decided to ",
        afterBlank = " the motorist with reckless driving under the influence.",
        correctAnswer = "charge",
        hintTr = "suçlamak / itham etmek",
        emoji = "📜"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf1_4",
        label = "4.",
        beforeBlank = "The international fraud case was brought before a federal ",
        afterBlank = " in London.",
        correctAnswer = "court",
        hintTr = "mahkeme",
        emoji = "⚖️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf1_5",
        label = "5.",
        beforeBlank = "Investigators planned to ",
        afterBlank = " the captured hacker throughout the evening.",
        correctAnswer = "interrogate",
        hintTr = "sorgulamak / sorguya çekmek",
        emoji = "🔦"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf1_6",
        label = "6.",
        beforeBlank = "The prime ",
        afterBlank = " denied having any association with the armed bank robbery gang.",
        correctAnswer = "suspect",
        hintTr = "şüpheli / zanlı",
        emoji = "🧐"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf1_7",
        label = "7.",
        beforeBlank = "After hearing six days of intense witness testimonies, the murder ",
        afterBlank = " concluded.",
        correctAnswer = "trial",
        hintTr = "duruşma / yargılama",
        emoji = "🏛️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf1_8",
        label = "8.",
        beforeBlank = "The twelve members of the ",
        afterBlank = " gathered privately in a closed chamber to decide.",
        correctAnswer = "jury",
        hintTr = "jüri",
        emoji = "👥"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf1_9",
        label = "9.",
        beforeBlank = "The jury found the accused ",
        afterBlank = " of armed robbery on all counts.",
        correctAnswer = "guilty",
        hintTr = "suçlu",
        emoji = "😔"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf1_10",
        label = "10.",
        beforeBlank = "Because the forensic evidence was tainted, the defendant was completely ",
        afterBlank = " of all charges.",
        correctAnswer = "acquitted",
        hintTr = "beraat etmiş / aklanmış",
        emoji = "🕊️"
    )
)

val b1pTopic4BlankFill2WordBank = listOf(
    "alibi", "defendant", "fingerprints", "judge", "lawyers",
    "search warrant", "sentence", "verdict", "victim", "witness"
)

val b1pTopic4BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t04_bf2_1",
        label = "1.",
        beforeBlank = "Crime scene technicians dusted the broken window panes to recover latent ",
        afterBlank = ".",
        correctAnswer = "fingerprints",
        hintTr = "parmak izleri",
        emoji = "🖐️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf2_2",
        label = "2.",
        beforeBlank = "A federal magistrate signed a ",
        afterBlank = " granting permission to inspect the suspect's residence.",
        correctAnswer = "search warrant",
        hintTr = "arama izni / arama müzekkeresi",
        emoji = "📄"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf2_3",
        label = "3.",
        beforeBlank = "He proved a rock-solid ",
        afterBlank = " by showing time-stamped train tickets from a distant town.",
        correctAnswer = "alibi",
        hintTr = "olay anında başka yerde olma kanıtı / alibi",
        emoji = "⏱️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf2_4",
        label = "4.",
        beforeBlank = "Both defense and prosecution ",
        afterBlank = " presented their final closing statements to the courtroom.",
        correctAnswer = "lawyers",
        hintTr = "avukatlar",
        emoji = "💼"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf2_5",
        label = "5.",
        beforeBlank = "The presiding ",
        afterBlank = " sentenced the convicted felon to twenty-five years of imprisonment.",
        correctAnswer = "judge",
        hintTr = "hâkim / yargıç",
        emoji = "🧑‍⚖️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf2_6",
        label = "6.",
        beforeBlank = "The court delivered a lenient suspended ",
        afterBlank = " due to the defendant's clean record.",
        correctAnswer = "sentence",
        hintTr = "ceza / mahkûmiyet hükmü",
        emoji = "⛓️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf2_7",
        label = "7.",
        beforeBlank = "The quiet ",
        afterBlank = " stood in the courtroom dock waiting for his fate to be announced.",
        correctAnswer = "defendant",
        hintTr = "davalı / sanık",
        emoji = "👤"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf2_8",
        label = "8.",
        beforeBlank = "A brave ",
        afterBlank = " took the stand to confirm she saw the suspect fleeing the crime scene.",
        correctAnswer = "witness",
        hintTr = "görgü tanığı / şahit",
        emoji = "👁️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf2_9",
        label = "9.",
        beforeBlank = "Emergency paramedics attended immediately to the injured assault ",
        afterBlank = " on the sidewalk.",
        correctAnswer = "victim",
        hintTr = "mağdur / kurban",
        emoji = "🩹"
    ),
    BlankFillItem(
        id = "cefr_b1p_t04_bf2_10",
        label = "10.",
        beforeBlank = "The room fell completely silent as the jury foreperson stood up to read the final ",
        afterBlank = ".",
        correctAnswer = "verdict",
        hintTr = "jüri kararı / nihai hüküm",
        emoji = "⚖️"
    )
)

val b1pTopic4InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "1. Police officers arrived at the warehouse to ",
        optionA = "arrest",
        optionB = "acquit",
        correctOption = "arrest",
        suffix = " the armed robber.",
        emoji = "🚔",
        promptHint = "Silahlı soyguncuyu yakalayıp gözaltına almak: 'arrest'."
    ),
    InlineChoiceItem(
        prefix = "2. Investigators took the prime ",
        optionA = "suspect",
        optionB = "jury",
        correctOption = "suspect",
        suffix = " into an interview room to question him thoroughly.",
        emoji = "🧐",
        promptHint = "Soruşturmanın baş şüphelisi / zanlısı: 'prime suspect'."
    ),
    InlineChoiceItem(
        prefix = "3. Detectives will ",
        optionA = "interrogate",
        optionB = "sentence",
        correctOption = "interrogate",
        suffix = " the man for three hours to uncover where the stolen jewels are hidden.",
        emoji = "🔦",
        promptHint = "Mücevherlerin yerini öğrenmek için sorguya çekmek: 'interrogate'."
    ),
    InlineChoiceItem(
        prefix = "4. The murder ",
        optionA = "trial",
        optionB = "alibi",
        correctOption = "trial",
        suffix = " lasted three weeks before the public gallery was cleared for deliberations.",
        emoji = "🏛️",
        promptHint = "Mahkemedeki cinayet yargılaması / duruşması: 'murder trial'."
    ),
    InlineChoiceItem(
        prefix = "5. Prosecutors decided to formally ",
        optionA = "charge",
        optionB = "acquit",
        correctOption = "charge",
        suffix = " the company director with financial fraud.",
        emoji = "📜",
        promptHint = "Mali dolandırıcılıkla resmen suçlamak / itham etmek: 'charge'."
    ),
    InlineChoiceItem(
        prefix = "6. Forensic teams combed through the room to collect physical ",
        optionA = "evidence",
        optionB = "sentence",
        correctOption = "evidence",
        suffix = " from the scene.",
        emoji = "🔍",
        promptHint = "Olay yerinden toplanan maddi delil / kanıt: 'physical evidence'."
    ),
    InlineChoiceItem(
        prefix = "7. Twelve citizens were selected to serve on the impartial ",
        optionA = "jury",
        optionB = "defendant",
        correctOption = "jury",
        suffix = " during the high-profile case.",
        emoji = "👥",
        promptHint = "Mahkemede karar vermek için seçilen vatandaş heyeti: 'jury'."
    ),
    InlineChoiceItem(
        prefix = "8. The defendant was declared ",
        optionA = "guilty",
        optionB = "acquitted",
        correctOption = "guilty",
        suffix = " and sentenced to five years in prison.",
        emoji = "😔",
        promptHint = "Suçu sabit görülüp hapse mahkum edilen kişi suçludur: 'guilty'."
    ),
    InlineChoiceItem(
        prefix = "9. Because there was zero proof connecting him to the burglary, the judge ordered him to be ",
        optionA = "acquitted",
        optionB = "charged",
        correctOption = "acquitted",
        suffix = ".",
        emoji = "🕊️",
        promptHint = "Yetersiz delil nedeniyle aklanıp beraat etmek: 'acquitted'."
    ),
    InlineChoiceItem(
        prefix = "10. Police matched the bloody ",
        optionA = "fingerprint",
        optionB = "search warrant",
        correctOption = "fingerprint",
        suffix = " found on the door handle to the accused man.",
        emoji = "🖐️",
        promptHint = "Kapı kolunda bulunan parmak izi: 'fingerprint'."
    )
)

val b1pTopic4InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "1. Officers knocked on the door carrying a signed ",
        optionA = "search warrant",
        optionB = "verdict",
        correctOption = "search warrant",
        suffix = " permitting them to enter the villa.",
        emoji = "📄",
        promptHint = "Evde arama yapmaya izin veren resmi arama izni: 'search warrant'."
    ),
    InlineChoiceItem(
        prefix = "2. The accused had a solid ",
        optionA = "alibi",
        optionB = "sentence",
        correctOption = "alibi",
        suffix = "; airport cameras showed he was in Rome when the theft took place.",
        emoji = "⏱️",
        promptHint = "Olay anında başka bir şehirde olduğunu ispatlayan mazeret/alibi: 'alibi'."
    ),
    InlineChoiceItem(
        prefix = "3. The defense ",
        optionA = "lawyer",
        optionB = "suspect",
        correctOption = "lawyer",
        suffix = " stood up to deliver an impassioned closing speech for his client.",
        emoji = "💼",
        promptHint = "Müvekkilini savunan savunma avukatı: 'defense lawyer'."
    ),
    InlineChoiceItem(
        prefix = "4. The ",
        optionA = "judge",
        optionB = "victim",
        correctOption = "judge",
        suffix = " banged his wooden gavel and demanded complete silence in the courtroom.",
        emoji = "🧑‍⚖️",
        promptHint = "Tokmağını vurup duruşma salonunda sessizlik isteyen hâkim: 'judge'."
    ),
    InlineChoiceItem(
        prefix = "5. After hearing all testimonies, the court announced a ten-year prison ",
        optionA = "sentence",
        optionB = "charge",
        correctOption = "sentence",
        suffix = " for the robber.",
        emoji = "⛓️",
        promptHint = "On yıllık hapis cezası / mahkûmiyet hükmü: 'prison sentence'."
    ),
    InlineChoiceItem(
        prefix = "6. The nervous ",
        optionA = "defendant",
        optionB = "witness",
        correctOption = "defendant",
        suffix = " sat in the dock beside his legal representative throughout the proceedings.",
        emoji = "👤",
        promptHint = "Sanık sandalyesinde avukatının yanında oturan sanık: 'defendant'."
    ),
    InlineChoiceItem(
        prefix = "7. A key eyewitness ",
        optionA = "witness",
        optionB = "suspect",
        correctOption = "witness",
        suffix = " took the stand to describe the moment she saw the car hit the pedestrian.",
        emoji = "👁️",
        promptHint = "Kazayı gören ve kürsüye çıkıp ifade veren görgü tanığı: 'witness'."
    ),
    InlineChoiceItem(
        prefix = "8. Medical professionals provided psychological support to the trauma ",
        optionA = "victim",
        optionB = "attorney",
        correctOption = "victim",
        suffix = ".",
        emoji = "🩹",
        promptHint = "Travmaya maruz kalan suç mağduru / kurbanı: 'trauma victim'."
    ),
    InlineChoiceItem(
        prefix = "9. The jury took four hours of careful deliberation to reach a final ",
        optionA = "verdict",
        optionB = "warrant",
        correctOption = "verdict",
        suffix = ".",
        emoji = "⚖️",
        promptHint = "Jürinin vardığı nihai karar / hüküm: 'final verdict'."
    ),
    InlineChoiceItem(
        prefix = "10. The judicial hearing took place inside the district criminal ",
        optionA = "court",
        optionB = "alibi",
        correctOption = "court",
        suffix = ".",
        emoji = "🏛️",
        promptHint = "Duruşmanın yapıldığı ceza mahkemesi: 'criminal court'."
    )
)

val b1pTopic4TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q1_1",
        unitTitle = "Crime and punishment",
        questionText = "1. To officially seize someone and place them in lawful police custody is to ______ them.",
        optionA = "arrest",
        optionB = "acquit",
        optionC = "sentence",
        optionD = "alibi",
        correctOption = "A",
        explanation = "Birini kanuni yetkiyle yakalayıp gözaltına almak / tutuklamak: 'arrest'.",
        illustrationEmoji = "🚔"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q1_2",
        unitTitle = "Crime and punishment",
        questionText = "2. A person believed by investigators to have potentially carried out an illegal offense is a ______.",
        optionA = "suspect",
        optionB = "judge",
        optionC = "juror",
        optionD = "lawyer",
        correctOption = "A",
        explanation = "Bir suçu işlediğinden şüphelenilen kişi / zanlı: 'suspect'.",
        illustrationEmoji = "🧐"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q1_3",
        unitTitle = "Crime and punishment",
        questionText = "3. To question a detained individual rigorously to extract facts about a crime is to ______ them.",
        optionA = "interrogate",
        optionB = "charge",
        optionC = "acquit",
        optionD = "sentence",
        correctOption = "A",
        explanation = "Gözaltındaki şüpheliyi bilgi almak için derinlemesine sorguya çekmek: 'interrogate'.",
        illustrationEmoji = "🔦"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q1_4",
        unitTitle = "Crime and punishment",
        questionText = "4. The judicial examination of legal arguments and evidence before a presiding magistrate is a ______.",
        optionA = "trial",
        optionB = "search warrant",
        optionC = "fingerprint",
        optionD = "verdict",
        correctOption = "A",
        explanation = "Mahkemede delillerin ve savunmaların dinlendiği yargılama süreci / duruşma: 'trial'.",
        illustrationEmoji = "🏛️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q1_5",
        unitTitle = "Crime and punishment",
        questionText = "5. The formal judicial institution and courtroom building where trials are conducted is a ______.",
        optionA = "court",
        optionB = "jury",
        optionC = "warrant",
        optionD = "alibi",
        correctOption = "A",
        explanation = "Yargılamaların yapıldığı adli kurum ve bina: 'court' (mahkeme).",
        illustrationEmoji = "⚖️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q1_6",
        unitTitle = "Crime and punishment",
        questionText = "6. To formally accuse an individual in law of committing a criminal transgression is to ______ them.",
        optionA = "charge",
        optionB = "acquit",
        optionC = "release",
        optionD = "interrogate",
        correctOption = "A",
        explanation = "Bir kişiye kanunen resmi suç isnadında bulunmak / suçlamak: 'charge'.",
        illustrationEmoji = "📜"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q1_7",
        unitTitle = "Crime and punishment",
        questionText = "7. Factual items, forensic clues, and testimonies presented to demonstrate innocence or liability constitute ______.",
        optionA = "evidence",
        optionB = "search warrant",
        optionC = "sentence",
        optionD = "alibi",
        correctOption = "A",
        explanation = "Suçluluğu ya da masumiyeti ispatlayan maddi bulgular ve deliller: 'evidence'.",
        illustrationEmoji = "🔍"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q1_8",
        unitTitle = "Crime and punishment",
        questionText = "8. The official collective decision announced by a panel of jurors at the conclusion of a trial is the ______.",
        optionA = "verdict",
        optionB = "charge",
        optionC = "arrest",
        optionD = "alibi",
        correctOption = "A",
        explanation = "Duruşma sonunda jürinin açıkladığı resmi karar: 'verdict'.",
        illustrationEmoji = "⚖️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q1_9",
        unitTitle = "Crime and punishment",
        questionText = "9. A panel of citizens summoned to hear trial proceedings and issue a legal determination is the ______.",
        optionA = "jury",
        optionB = "victims",
        optionC = "suspects",
        optionD = "attorneys",
        correctOption = "A",
        explanation = "Halk arasından seçilip davayı dinleyen ve karar veren vatandaşlar kurulu: 'jury'.",
        illustrationEmoji = "👥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q1_10",
        unitTitle = "Crime and punishment",
        questionText = "10. Having been proven responsible for committing an unlawful offense makes a person legally ______.",
        optionA = "guilty",
        optionB = "acquitted",
        optionC = "witness",
        optionD = "impartial",
        correctOption = "A",
        explanation = "Suçu işlediği kanıtlanmış kimse hukuken suçludur: 'guilty'.",
        illustrationEmoji = "😔"
    )
)

val b1pTopic4TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q2_1",
        unitTitle = "Crime and punishment",
        questionText = "1. When an accused defendant is legally cleared of all allegations and declared innocent, they are ______.",
        optionA = "acquitted",
        optionB = "charged",
        optionC = "arrested",
        optionD = "sentenced",
        correctOption = "A",
        explanation = "Tüm suçlamalardan aklanarak serbest bırakılmak: 'acquitted' (beraat etmiş).",
        illustrationEmoji = "🕊️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q2_2",
        unitTitle = "Crime and punishment",
        questionText = "2. The friction ridge impression left by human fingers on smooth physical surfaces is a ______.",
        optionA = "fingerprint",
        optionB = "search warrant",
        optionC = "verdict",
        optionD = "sentence",
        correctOption = "A",
        explanation = "Yüzeylerde kalan ve kimlik tespitinde kullanılan parmak izi: 'fingerprint'.",
        illustrationEmoji = "🖐️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q2_3",
        unitTitle = "Crime and punishment",
        questionText = "3. A judicial order authorizing law enforcement to inspect private premises for evidence is a ______.",
        optionA = "search warrant",
        optionB = "alibi",
        optionC = "verdict",
        optionD = "charge",
        correctOption = "A",
        explanation = "Polise mülk arama yetkisi veren resmi mahkeme müzekkeresi: 'search warrant'.",
        illustrationEmoji = "📄"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q2_4",
        unitTitle = "Crime and punishment",
        questionText = "4. Evidentiary proof confirming that an accused individual was present elsewhere during the offense is an ______.",
        optionA = "alibi",
        optionB = "sentence",
        optionC = "arrest",
        optionD = "charge",
        correctOption = "A",
        explanation = "Suç anında başka bir yerde bulunulduğunu ispatlayan kanıt: 'alibi'.",
        illustrationEmoji = "⏱️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q2_5",
        unitTitle = "Crime and punishment",
        questionText = "5. A licensed legal professional retained to represent parties during judicial litigation is an ______.",
        optionA = "attorney",
        optionB = "suspect",
        optionC = "defendant",
        optionD = "inmate",
        correctOption = "A",
        explanation = "Davalarda tarafları savunan ruhsatlı hukukçu / avukat: 'attorney' / 'lawyer'.",
        illustrationEmoji = "💼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q2_6",
        unitTitle = "Crime and punishment",
        questionText = "6. The public judicial officer presiding over courtroom hearings and ruling on law is the ______.",
        optionA = "judge",
        optionB = "suspect",
        optionC = "defendant",
        optionD = "witness",
        correctOption = "A",
        explanation = "Duruşmayı yöneten ve hukuki hükümleri veren adli makam: 'judge' (hâkim).",
        illustrationEmoji = "🧑‍⚖️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q2_7",
        unitTitle = "Crime and punishment",
        questionText = "7. The formal penal punishment decreed by a court upon a convicted criminal is the ______.",
        optionA = "sentence",
        optionB = "alibi",
        optionC = "warrant",
        optionD = "arrest",
        correctOption = "A",
        explanation = "Hüküm giymiş kişiye verilen hapis veya para cezası: 'sentence'.",
        illustrationEmoji = "⛓️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q2_8",
        unitTitle = "Crime and punishment",
        questionText = "8. The individual against whom formal criminal accusations have been brought in court is the ______.",
        optionA = "defendant",
        optionB = "lawyer",
        optionC = "juror",
        optionD = "victim",
        correctOption = "A",
        explanation = "Hakkında dava açılmış olan sanık / davalı: 'defendant'.",
        illustrationEmoji = "👤"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q2_9",
        unitTitle = "Crime and punishment",
        questionText = "9. An individual who personally observed an incident take place and offers firsthand testimony is a ______.",
        optionA = "witness",
        optionB = "suspect",
        optionC = "judge",
        optionD = "defendant",
        correctOption = "A",
        explanation = "Olayı bizzat görüp mahkemede tanıklık eden kişi: 'witness'.",
        illustrationEmoji = "👁️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q2_10",
        unitTitle = "Crime and punishment",
        questionText = "10. A person who suffers bodily trauma, loss, or property damage as a consequence of crime is a ______.",
        optionA = "victim",
        optionB = "suspect",
        optionC = "judge",
        optionD = "juror",
        correctOption = "A",
        explanation = "Suç eyleminden zarar gören mağdur veya kurban: 'victim'.",
        illustrationEmoji = "🩹"
    )
)

val b1pTopic4TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q3_1",
        unitTitle = "Crime and punishment",
        questionText = "1. The ______ is accused of vandalising public property.",
        optionA = "alibi",
        optionB = "witness",
        optionC = "defendant",
        optionD = "attorney",
        correctOption = "C",
        explanation = "Kamu malına zarar vermekle suçlanan sanık: 'defendant'.",
        illustrationEmoji = "👤"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q3_2",
        unitTitle = "Crime and punishment",
        questionText = "2. The victim was pleased when the jury announced the guilty ______.",
        optionA = "verdict",
        optionB = "alibi",
        optionC = "sentence",
        optionD = "trial",
        correctOption = "A",
        explanation = "Jürinin suçlu kararı açıklaması: 'guilty verdict'.",
        illustrationEmoji = "⚖️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q3_3",
        unitTitle = "Crime and punishment",
        questionText = "3. A ______ claims he saw two armed men entering the building.",
        optionA = "victim",
        optionB = "defendant",
        optionC = "jury",
        optionD = "witness",
        correctOption = "D",
        explanation = "İki silahlı adamın binaya girdiğini gördüğünü iddia eden görgü tanığı: 'witness'.",
        illustrationEmoji = "👁️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q3_4",
        unitTitle = "Crime and punishment",
        questionText = "4. The police had a ______ to search the property.",
        optionA = "charge",
        optionB = "search warrant",
        optionC = "fingerprint",
        optionD = "evidence",
        correctOption = "B",
        explanation = "Mülkü aramak için polisin sahip olduğu resmi arama izni: 'search warrant'.",
        illustrationEmoji = "📄"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q3_5",
        unitTitle = "Crime and punishment",
        questionText = "5. The ______ was beaten and left bleeding on the pavement.",
        optionA = "suspect",
        optionB = "defendant",
        optionC = "attorney",
        optionD = "victim",
        correctOption = "D",
        explanation = "Saldırıya uğrayıp yaralanan mağdur / kurban: 'victim'.",
        illustrationEmoji = "🩹"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q3_6",
        unitTitle = "Crime and punishment",
        questionText = "6. We have little ______ to prove that it was John who stole the ring.",
        optionA = "fingerprint",
        optionB = "evidence",
        optionC = "charge",
        optionD = "acquitted",
        correctOption = "B",
        explanation = "Yüzüğü John'un çaldığını ispatlayacak çok az kanıt / delil: 'little evidence'.",
        illustrationEmoji = "🔍"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q3_7",
        unitTitle = "Crime and punishment",
        questionText = "7. The ______ sentenced Matthew to five years in prison.",
        optionA = "judge",
        optionB = "lawyer",
        optionC = "victim",
        optionD = "suspect",
        correctOption = "A",
        explanation = "Matthew'a beş yıl hapis cezası veren hâkim: 'judge'.",
        illustrationEmoji = "🧑‍⚖️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q3_8",
        unitTitle = "Crime and punishment",
        questionText = "8. The defendant’s ______ were found on the knife.",
        optionA = "evidence",
        optionB = "verdicts",
        optionC = "alibis",
        optionD = "fingerprints",
        correctOption = "D",
        explanation = "Bıçağın üzerinde bulunan sanığa ait parmak izleri: 'fingerprints'.",
        illustrationEmoji = "🖐️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q3_9",
        unitTitle = "Crime and punishment",
        questionText = "9. Nobody believed Ken because he didn’t have an ______.",
        optionA = "evidence",
        optionB = "acquitted",
        optionC = "alibi",
        optionD = "arrest",
        correctOption = "C",
        explanation = "Olay saatinde nerede olduğunu kanıtlayacak bir mazereti / alibisi olmadığı için: 'alibi'.",
        illustrationEmoji = "⏱️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t04_q3_10",
        unitTitle = "Crime and punishment",
        questionText = "10. The members of the ______ carefully reviewed all the evidence presented.",
        optionA = "trial",
        optionB = "jury",
        optionC = "court",
        optionD = "witness",
        correctOption = "B",
        explanation = "Sunulan tüm delilleri dikkatle inceleyen jüri üyeleri: 'members of the jury'.",
        illustrationEmoji = "👥"
    )
)



