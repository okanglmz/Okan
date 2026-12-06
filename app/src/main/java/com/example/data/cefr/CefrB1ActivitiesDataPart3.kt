package com.example.data.cefr

import com.example.data.model.BlankFillItem
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.InlineChoiceItem

// ==========================================
// B1 Topic 11: Sport
// ==========================================

val b1Topic11BlankFill1WordBank = listOf(
    "beat", "coach", "court", "crowd", "get injured",
    "goalkeeper", "pitch", "sent off", "stadium", "warm up"
)

val b1Topic11BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1_t11_bf1_1",
        label = "1.",
        beforeBlank = "The roaring ",
        afterBlank = " in the arena jumped to their feet when the home team scored.",
        correctAnswer = "crowd",
        hintTr = "seyirciler / tribündeki kalabalık",
        emoji = "🏟️"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf1_2",
        label = "2.",
        beforeBlank = "Our head ",
        afterBlank = " gathered the squad together in the locker room to outline the second-half tactics.",
        correctAnswer = "coach",
        hintTr = "teknik direktör / koç / antrenör",
        emoji = "📋"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf1_3",
        label = "3.",
        beforeBlank = "The referee ruled that the defender committed a deliberate foul and must be ",
        afterBlank = ".",
        correctAnswer = "sent off",
        hintTr = "oyundan atılmak / kırmızı kart görmek",
        emoji = "🟥"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf1_4",
        label = "4.",
        beforeBlank = "Mud clung to the cleats of the players as they battled across the rain-soaked football ",
        afterBlank = ".",
        correctAnswer = "pitch",
        hintTr = "çim saha / futbol sahası",
        emoji = "🌱"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf1_5",
        label = "5.",
        beforeBlank = "You should spend ten minutes doing gentle jogs to ",
        afterBlank = " before lifting heavy weights.",
        correctAnswer = "warm up",
        hintTr = "ısınmak / ısınma hareketleri yapmak",
        emoji = "🧘"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf1_6",
        label = "6.",
        beforeBlank = "The tennis players shook hands over the net after an intense three-hour battle on the clay ",
        afterBlank = ".",
        correctAnswer = "court",
        hintTr = "kort / tenis sahası",
        emoji = "🎾"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf1_7",
        label = "7.",
        beforeBlank = "If you train too aggressively without resting properly, you are likely to ",
        afterBlank = ".",
        correctAnswer = "get injured",
        hintTr = "sakatlanmak / yaralanmak",
        emoji = "🩹"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf1_8",
        label = "8.",
        beforeBlank = "The opposing team was confident, but our squad managed to ",
        afterBlank = " them by three clear goals.",
        correctAnswer = "beat",
        hintTr = "yenmek / mağlup etmek",
        emoji = "🥇"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf1_9",
        label = "9.",
        beforeBlank = "The sixty-thousand-seat national ",
        afterBlank = " hosted the international cup final.",
        correctAnswer = "stadium",
        hintTr = "stadyum / dev arena",
        emoji = "🏟️"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf1_10",
        label = "10.",
        beforeBlank = "The brave ",
        afterBlank = " threw his body across the turf to block the striker's close-range shot.",
        correctAnswer = "goalkeeper",
        hintTr = "kaleci",
        emoji = "🧤"
    )
)

val b1Topic11BlankFill2WordBank = listOf(
    "break the record", "catch", "course", "draw", "get fit",
    "head", "linesman", "pass", "referee", "track"
)

val b1Topic11BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1_t11_bf2_1",
        label = "1.",
        beforeBlank = "The assistant ",
        afterBlank = " raised his flag on the sideline to signal that the ball had crossed the boundary line.",
        correctAnswer = "linesman",
        hintTr = "yan hakem / çizgi hakemi",
        emoji = "🚩"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf2_2",
        label = "2.",
        beforeBlank = "The basketball point guard looked up and made a quick ",
        afterBlank = " to the center under the rim.",
        correctAnswer = "pass",
        hintTr = "pas vermek",
        emoji = "🏀"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf2_3",
        label = "3.",
        beforeBlank = "The match ended in a disappointing 0-0 ",
        afterBlank = ", leaving both teams with only one point each.",
        correctAnswer = "draw",
        hintTr = "beraberlik / berabere kalmak",
        emoji = "🤝"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf2_4",
        label = "4.",
        beforeBlank = "The Olympic swimmer swam with incredible power and managed to ",
        afterBlank = " by two hundredths of a second.",
        correctAnswer = "break the record",
        hintTr = "rekor kırmak",
        emoji = "⚡"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf2_5",
        label = "5.",
        beforeBlank = "The football ",
        afterBlank = " blew his whistle and awarded a penalty kick for a handball inside the box.",
        correctAnswer = "referee",
        hintTr = "orta hakem",
        emoji = "🟨"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf2_6",
        label = "6.",
        beforeBlank = "He started running five kilometers every morning because he is determined to ",
        afterBlank = " for the marathon.",
        correctAnswer = "get fit",
        hintTr = "forma girmek / kondisyon kazanmak",
        emoji = "💪"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf2_7",
        label = "7.",
        beforeBlank = "The baseball catcher extended his padded glove to ",
        afterBlank = " the pitcher's fastball.",
        correctAnswer = "catch",
        hintTr = "topu yakalamak / tutmak",
        emoji = "⚾"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf2_8",
        label = "8.",
        beforeBlank = "The tall center-back used his forehead to ",
        afterBlank = " the ball clear of the penalty area.",
        correctAnswer = "head",
        hintTr = "topa kafa vurmak",
        emoji = "🎯"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf2_9",
        label = "9.",
        beforeBlank = "The championship runners lined up along the eight-lane athletics ",
        afterBlank = " for the final sprint.",
        correctAnswer = "track",
        hintTr = "atletizm / koşu pisti",
        emoji = "🏁"
    ),
    BlankFillItem(
        id = "cefr_b1_t11_bf2_10",
        label = "10.",
        beforeBlank = "The championship golf ",
        afterBlank = " features eighteen challenging holes set along the ocean cliffs.",
        correctAnswer = "course",
        hintTr = "golf sahası / parkuru",
        emoji = "⛳"
    )
)

val b1Topic11InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "The football players stepped out of the tunnel and ran onto the lush green ",
        optionA = "pitch",
        optionB = "course",
        correctOption = "pitch",
        suffix = ".",
        emoji = "🌱",
        promptHint = "Futbol, hokey veya kriket oynanan çim zemin: pitch."
    ),
    InlineChoiceItem(
        prefix = "The tennis ",
        optionA = "umpire",
        optionB = "referee",
        correctOption = "umpire",
        suffix = " called the ball out after it bounced beyond the white baseline.",
        emoji = "🎾",
        promptHint = "Tenis, beyzbol ve kriket hakemi için 'umpire' kullanılır."
    ),
    InlineChoiceItem(
        prefix = "He was shown a red card and ",
        optionA = "sent off",
        optionB = "warmed up",
        correctOption = "sent off",
        suffix = " after committing a dangerous foul.",
        emoji = "🟥",
        promptHint = "Kırmızı kart görüp hakem tarafından oyundan ihraç edilmek: 'be sent off'."
    ),
    InlineChoiceItem(
        prefix = "Thousands of passionate ",
        optionA = "fans",
        optionB = "linesmen",
        correctOption = "fans",
        suffix = " filled the city square wearing their club's colors.",
        emoji = "📣",
        promptHint = "Bir takımı veya sporcuyu coşkuyla destekleyen kitle: 'fans'."
    ),
    InlineChoiceItem(
        prefix = "The agile ",
        optionA = "goalkeeper",
        optionB = "coach",
        correctOption = "goalkeeper",
        suffix = " dived to his left and deflected the penalty shot with his fingertips.",
        emoji = "🧤",
        promptHint = "Kaleyi savunan ve golleri engelleyen oyuncu: 'goalkeeper'."
    ),
    InlineChoiceItem(
        prefix = "Novak Djokovic entered the center ",
        optionA = "court",
        optionB = "track",
        correctOption = "court",
        suffix = " to play in the championship final.",
        emoji = "🎾",
        promptHint = "Tenis, basketbol veya voleybol sahası: 'court'."
    ),
    InlineChoiceItem(
        prefix = "Athletes must ",
        optionA = "warm up",
        optionB = "get injured",
        correctOption = "warm up",
        suffix = " with dynamic stretches before the sprint to avoid muscle tears.",
        emoji = "🧘",
        promptHint = "Antrenman veya maç öncesi kasları hazırlamak için ısınmak: 'warm up'."
    ),
    InlineChoiceItem(
        prefix = "Our local football team managed to ",
        optionA = "beat",
        optionB = "win",
        correctOption = "beat",
        suffix = " the league champions by two goals to one.",
        emoji = "🥇",
        promptHint = "Bir rakibi veya takımı mağlup etmek için 'beat', maçı/kupayı kazanmak için 'win' kullanılır."
    ),
    InlineChoiceItem(
        prefix = "The basketball star jumped high into the air to ",
        optionA = "score",
        optionB = "kick",
        correctOption = "score",
        suffix = " a decisive three-point basket.",
        emoji = "🏀",
        promptHint = "Sayı, gol veya basket atmak: 'score'."
    ),
    InlineChoiceItem(
        prefix = "Skiers took the cable car to reach the summit and slide down the powder-snow ",
        optionA = "piste",
        optionB = "track",
        correctOption = "piste",
        suffix = ".",
        emoji = "⛷️",
        promptHint = "Dağdaki karlı kayak pisti: 'ski piste / slope'."
    )
)

val b1Topic11InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "The football ",
        optionA = "referee",
        optionB = "umpire",
        correctOption = "referee",
        suffix = " blew his whistle loudly to signal the end of the first half.",
        emoji = "🟨",
        promptHint = "Futbol, basketbol ve boks müsabakalarını yöneten hakem: 'referee'."
    ),
    InlineChoiceItem(
        prefix = "The assistant ",
        optionA = "linesman",
        optionB = "coach",
        correctOption = "linesman",
        suffix = " raised his checkered flag to notify the referee of an offside offense.",
        emoji = "🚩",
        promptHint = "Ofsayt ve taçları bayrak kaldırarak belirten yardımcı hakem: 'linesman'."
    ),
    InlineChoiceItem(
        prefix = "Real Madrid didn't lose, but they didn't win either; they had to ",
        optionA = "draw",
        optionB = "beat",
        correctOption = "draw",
        suffix = " 1-1 with Sevilla.",
        emoji = "🤝",
        promptHint = "Aynı skorla eşit kalarak yenişememek: 'draw'."
    ),
    InlineChoiceItem(
        prefix = "The Jamaican sprinter ran faster than anyone in history to ",
        optionA = "break",
        optionB = "hold",
        correctOption = "break",
        suffix = " the 100-meter world record.",
        emoji = "⚡",
        promptHint = "Önceki en iyi dereceyi geçip rekor kırmak: 'break a record'."
    ),
    InlineChoiceItem(
        prefix = "Eight runners stepped onto their designated lanes along the synthetic rubber running ",
        optionA = "track",
        optionB = "pitch",
        correctOption = "track",
        suffix = ".",
        emoji = "🏁",
        promptHint = "Koşu, atletizm veya motor yarış pisti: 'track'."
    ),
    InlineChoiceItem(
        prefix = "Golfers spent four hours walking from hole to hole across the 18-hole ",
        optionA = "course",
        optionB = "court",
        correctOption = "course",
        suffix = ".",
        emoji = "⛳",
        promptHint = "Golf oynanan 18 delikli geniş çim alan: 'golf course'."
    ),
    InlineChoiceItem(
        prefix = "The forward jumped to ",
        optionA = "head",
        optionB = "catch",
        correctOption = "head",
        suffix = " the corner kick directly into the top corner of the net.",
        emoji = "🎯",
        promptHint = "Topa başla / alınla vurarak yönlendirmek: 'head a ball'."
    ),
    InlineChoiceItem(
        prefix = "He started swimming and cycling every day because his goal is to ",
        optionA = "get fit",
        optionB = "get injured",
        correctOption = "get fit",
        suffix = " before summer.",
        emoji = "💪",
        promptHint = "Egzersiz ve sağlıklı yaşamla forma girmek: 'get fit'."
    ),
    InlineChoiceItem(
        prefix = "The baseball outfielder leaped against the fence and managed to ",
        optionA = "catch",
        optionB = "kick",
        correctOption = "catch",
        suffix = " the speeding ball.",
        emoji = "⚾",
        promptHint = "Gelen topu eliyle / eldiveniyle yakalamak: 'catch a ball'."
    ),
    InlineChoiceItem(
        prefix = "The sixty-thousand-seat ",
        optionA = "stadium",
        optionB = "sports hall",
        correctOption = "stadium",
        suffix = " was completely sold out weeks before the cup final.",
        emoji = "🏟️",
        promptHint = "On binlerce seyirci alan dev spor kompleksi: 'stadium'."
    )
)

val b1Topic11TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t11_q1_1",
        unitTitle = "Sport",
        questionText = "1. An official responsible for enforcing rules in tennis, cricket, or baseball is an _____.",
        optionA = "umpire",
        optionB = "referee",
        optionC = "goalkeeper",
        optionD = "linesman",
        correctOption = "A",
        explanation = "Tenis, kriket veya beyzbol hakemi için 'umpire' terimi kullanılır.",
        illustrationEmoji = "🎾"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q1_2",
        unitTitle = "Sport",
        questionText = "2. The enclosed marked ground where matches of basketball, volleyball, or tennis take place is a _____.",
        optionA = "court",
        optionB = "pitch",
        optionC = "course",
        optionD = "piste",
        correctOption = "A",
        explanation = "Basketbol, voleybol veya tenis maçlarının oynandığı zemin 'court' (kort/saha) olarak adlandırılır.",
        illustrationEmoji = "🏀"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q1_3",
        unitTitle = "Sport",
        questionText = "3. When two competing teams finish the match with an equal score, such as 2-2, they _____.",
        optionA = "draw",
        optionB = "beat",
        optionC = "win",
        optionD = "break",
        correctOption = "A",
        explanation = "İki takımın aynı puan veya golle maçı tamamlaması: 'draw' (berabere kalmak).",
        illustrationEmoji = "🤝"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q1_4",
        unitTitle = "Sport",
        questionText = "4. If an athlete performs better than anyone else ever has in history, they _____ a record.",
        optionA = "break",
        optionB = "hold",
        optionC = "score",
        optionD = "pass",
        correctOption = "A",
        explanation = "Tarihteki en iyi dereceyi geride bırakmak: 'break a record' (rekor kırmak).",
        illustrationEmoji = "⚡"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q1_5",
        unitTitle = "Sport",
        questionText = "5. A player who suffers physical damage or muscle strain during a sport contest gets _____.",
        optionA = "injured",
        optionB = "fit",
        optionC = "sent off",
        optionD = "warmed up",
        correctOption = "A",
        explanation = "Spor müsabakasında fiziksel hasar veya kas incinmesi yaşamak: 'get injured' (sakatlanmak).",
        illustrationEmoji = "🩹"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q1_6",
        unitTitle = "Sport",
        questionText = "6. To propel a soccer ball forcefully toward the net using your foot is to _____ it.",
        optionA = "kick",
        optionB = "throw",
        optionC = "catch",
        optionD = "hit",
        correctOption = "A",
        explanation = "Futbol topuna ayakla vurmak: 'kick a ball'.",
        illustrationEmoji = "⚽"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q1_7",
        unitTitle = "Sport",
        questionText = "7. The huge arena structure with rows of seats built to accommodate sporting events is a _____.",
        optionA = "stadium",
        optionB = "pitch",
        optionC = "course",
        optionD = "court",
        correctOption = "A",
        explanation = "Tribünleri olan dev spor yapısı / arenası: 'stadium'.",
        illustrationEmoji = "🏟️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q1_8",
        unitTitle = "Sport",
        questionText = "8. The tactical mentor responsible for organizing training sessions and directing the team is the _____.",
        optionA = "coach",
        optionB = "umpire",
        optionC = "linesman",
        optionD = "spectator",
        correctOption = "A",
        explanation = "Takımı çalıştıran, antrenmanları ve taktikleri yöneten kişi: 'coach' (teknik direktör / antrenör).",
        illustrationEmoji = "📋"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q1_9",
        unitTitle = "Sport",
        questionText = "9. Striking a tennis ball or cricket ball using a racket or wooden bat is to _____ it.",
        optionA = "hit",
        optionB = "kick",
        optionC = "head",
        optionD = "catch",
        correctOption = "A",
        explanation = "Raket veya sopa (bat) ile topa çarpmak / vurmak: 'hit a ball'.",
        illustrationEmoji = "🎾"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q1_10",
        unitTitle = "Sport",
        questionText = "10. The vast, open grassy landscape designed with sand traps and water hazards for golfers is a _____.",
        optionA = "course",
        optionB = "court",
        optionC = "pitch",
        optionD = "track",
        correctOption = "A",
        explanation = "Golf sporu için özel olarak tasarlanmış 18 delikli parkur: 'golf course'.",
        illustrationEmoji = "⛳"
    )
)

val b1Topic11TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t11_q2_1",
        unitTitle = "Sport",
        questionText = "1. The main sports official who runs on the field blowing a whistle in football and basketball is the _____.",
        optionA = "referee",
        optionB = "umpire",
        optionC = "linesman",
        optionD = "goalkeeper",
        correctOption = "A",
        explanation = "Futbol ve basketbolda düdük çalarak ana kuralları uygulayan orta hakem: 'referee'.",
        illustrationEmoji = "🟨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q2_2",
        unitTitle = "Sport",
        questionText = "2. The rectangular grassy outdoor field where games of rugby, football, and hockey are held is the _____.",
        optionA = "pitch",
        optionB = "court",
        optionC = "piste",
        optionD = "track",
        correctOption = "A",
        explanation = "Futbol, ragbi ve çim hokeyi oynanan açık çim alan: 'pitch'.",
        illustrationEmoji = "🌱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q2_3",
        unitTitle = "Sport",
        questionText = "3. When Team A achieves a superior score over Team B in a match, Team A manages to _____ Team B.",
        optionA = "beat",
        optionB = "win",
        optionC = "draw",
        optionD = "hold",
        correctOption = "A",
        explanation = "Bir rakip takımı geride bırakıp yenmek: 'beat' (Team A beat Team B).",
        illustrationEmoji = "🥇"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q2_4",
        unitTitle = "Sport",
        questionText = "4. To maintain possession of the fastest historical timing until another competitor surpasses it is to _____ the record.",
        optionA = "hold",
        optionB = "break",
        optionC = "beat",
        optionD = "score",
        correctOption = "A",
        explanation = "Rekor derecesini elinde bulundurmak: 'hold the record'.",
        illustrationEmoji = "⏱️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q2_5",
        unitTitle = "Sport",
        questionText = "5. Being ejected from the match by the referee due to violent conduct means a player is _____.",
        optionA = "sent off",
        optionB = "warmed up",
        optionC = "beaten",
        optionD = "injured",
        correctOption = "A",
        explanation = "Kural ihlali nedeniyle kırmızı kart görüp sahadan çıkarılmak: 'be sent off'.",
        illustrationEmoji = "🟥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q2_6",
        unitTitle = "Sport",
        questionText = "6. Striking an airborne soccer ball using your forehead to redirect it into the net is to _____ it.",
        optionA = "head",
        optionB = "throw",
        optionC = "catch",
        optionD = "kick",
        correctOption = "A",
        explanation = "Havadaki futbol topuna kafa vurarak yön vermek: 'head a ball'.",
        illustrationEmoji = "🎯"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q2_7",
        unitTitle = "Sport",
        questionText = "7. An oval-shaped synthetic or tarmac circuit built for sprint races or cycling events is a _____.",
        optionA = "track",
        optionB = "court",
        optionC = "course",
        optionD = "pitch",
        correctOption = "A",
        explanation = "Koşu, atletizm veya bisiklet yarışları için yapılan oval parkur: 'track'.",
        illustrationEmoji = "🏁"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q2_8",
        unitTitle = "Sport",
        questionText = "8. The spectators sitting collectively in the stadium stands watching an event are known as the _____.",
        optionA = "crowd",
        optionB = "team",
        optionC = "players",
        optionD = "umpires",
        correctOption = "A",
        explanation = "Tribünlerde maçı hep birlikte izleyen seyirci topluluğu: 'the crowd'.",
        illustrationEmoji = "🏟️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q2_9",
        unitTitle = "Sport",
        questionText = "9. Transferring the ball smoothly across the turf to a teammate who is unmarked is to _____ the ball.",
        optionA = "pass",
        optionB = "catch",
        optionC = "head",
        optionD = "send off",
        correctOption = "A",
        explanation = "Topu boş durumdaki takım arkadaşına aktarmak: 'pass the ball'.",
        illustrationEmoji = "⚽"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q2_10",
        unitTitle = "Sport",
        questionText = "10. A snowy marked slope down an alpine mountainside prepared for downhill skiing is a ski _____.",
        optionA = "piste",
        optionB = "court",
        optionC = "pitch",
        optionD = "track",
        correctOption = "A",
        explanation = "Dağ yamacında kayak için ayrılmış karlı iniş parkuru: 'ski piste / slope'.",
        illustrationEmoji = "⛷️"
    )
)

val b1Topic11TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t11_q3_1",
        unitTitle = "Sport",
        questionText = "1. The baseball player tried to _____ the ball as far as possible.",
        optionA = "kick",
        optionB = "catch",
        optionC = "pass",
        optionD = "hit",
        correctOption = "D",
        explanation = "Beyzbol sopasıyla topa olabildiğince uzağa vurmak: 'hit the ball'.",
        illustrationEmoji = "⚾"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q3_2",
        unitTitle = "Sport",
        questionText = "2. The tennis match was closely monitored by the _____.",
        optionA = "referee",
        optionB = "umpire",
        optionC = "coach",
        optionD = "goalkeeper",
        correctOption = "B",
        explanation = "Tenis maçını yöneten sandalye hakemi: 'umpire'.",
        illustrationEmoji = "🎾"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q3_3",
        unitTitle = "Sport",
        questionText = "3. After school, the basketball team practiced in the _____.",
        optionA = "course",
        optionB = "sports hall",
        optionC = "stadium",
        optionD = "pitch",
        correctOption = "B",
        explanation = "Kapalı spor salonunda basketbol antrenmanı yapmak: 'sports hall / gymnasium'.",
        illustrationEmoji = "🏀"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q3_4",
        unitTitle = "Sport",
        questionText = "4. Skiers went down the snowy _____ in the mountains.",
        optionA = "track",
        optionB = "court",
        optionC = "piste",
        optionD = "pitch",
        correctOption = "C",
        explanation = "Kayakçıların dağdan aşağı indiği karlı pist: 'ski piste / slope'.",
        illustrationEmoji = "⛷️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q3_5",
        unitTitle = "Sport",
        questionText = "5. The football game was held in a large _____.",
        optionA = "stadium",
        optionB = "piste",
        optionC = "court",
        optionD = "track",
        correctOption = "A",
        explanation = "Büyük futbol maçlarının düzenlendiği dev tesis: 'stadium'.",
        illustrationEmoji = "🏟️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q3_6",
        unitTitle = "Sport",
        questionText = "6. The athlete managed to _____ in the 100m sprint.",
        optionA = "break a record",
        optionB = "get fit",
        optionC = "warm up",
        optionD = "hold a record",
        correctOption = "A",
        explanation = "100 metre yarışında tarihteki en iyi dereceyi geride bırakıp rekor kırmak: 'break a record'.",
        illustrationEmoji = "⚡"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q3_7",
        unitTitle = "Sport",
        questionText = "7. During the match, the player _____ and had to stop playing.",
        optionA = "scored",
        optionB = "got injured",
        optionC = "drew",
        optionD = "beat",
        correctOption = "B",
        explanation = "Maç sırasında sakatlanıp oyunu bırakmak zorunda kalmak: 'get injured'.",
        illustrationEmoji = "🩹"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q3_8",
        unitTitle = "Sport",
        questionText = "8. He _____ the ball with his left foot and scored the third goal.",
        optionA = "threw",
        optionB = "hit",
        optionC = "kicked",
        optionD = "passed",
        correctOption = "C",
        explanation = "Topa sol ayağıyla şut çekmek / vurmak: 'kicked the ball'.",
        illustrationEmoji = "⚽"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q3_9",
        unitTitle = "Sport",
        questionText = "9. The baseball player managed to _____ the ball in his glove.",
        optionA = "kick",
        optionB = "pass",
        optionC = "hit",
        optionD = "catch",
        correctOption = "D",
        explanation = "Beyzbol oyuncusunun topu eldiveniyle yakalaması: 'catch the ball'.",
        illustrationEmoji = "🧤"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t11_q3_10",
        unitTitle = "Sport",
        questionText = "10. Just before the race, the runners _____ to prepare their muscles.",
        optionA = "warmed up",
        optionB = "got fit",
        optionC = "passed",
        optionD = "kicked",
        correctOption = "A",
        explanation = "Yarıştan hemen önce kasları hazırlamak için ısınma egzersizleri yapmak: 'warmed up'.",
        illustrationEmoji = "🧘"
    )
)

// ==========================================
// B1 Topic 12: The body: parts and actions
// ==========================================

val b1Topic12BlankFill1WordBank = listOf(
    "ankle", "bottom", "cheeks", "chin", "elbow",
    "eyebrows", "forehead", "ribs", "thumb", "waist"
)

val b1Topic12BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1_t12_bf1_1",
        label = "1.",
        beforeBlank = "He furrowed his ",
        afterBlank = " when he encountered a difficult math equation.",
        correctAnswer = "eyebrows",
        hintTr = "kaşlar (gözlerin üstündeki kıl çizgileri)",
        emoji = "🤨"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf1_2",
        label = "2.",
        beforeBlank = "She wore a silk scarf wrapped around her neck, resting gently against her ",
        afterBlank = ".",
        correctAnswer = "chin",
        hintTr = "çene (ağzın altındaki yüz kısmı)",
        emoji = "🧔"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf1_3",
        label = "3.",
        beforeBlank = "He rested his chin on his palm with his ",
        afterBlank = " propped on the wooden desk.",
        correctAnswer = "elbow",
        hintTr = "dirsek (kolun bükülen orta eklemi)",
        emoji = "🦾"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf1_4",
        label = "4.",
        beforeBlank = "She slipped a leather belt around her ",
        afterBlank = " to keep her trousers secure.",
        correctAnswer = "waist",
        hintTr = "bel (kemer takılan dar bölge)",
        emoji = "🥋"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf1_5",
        label = "5.",
        beforeBlank = "He raised his ",
        afterBlank = " in a cheerful gesture of approval and agreement.",
        correctAnswer = "thumb",
        hintTr = "başparmak (en kalın parmak)",
        emoji = "👍"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf1_6",
        label = "6.",
        beforeBlank = "The basketball player landed awkwardly on another shoe and sprained his left ",
        afterBlank = ".",
        correctAnswer = "ankle",
        hintTr = "ayak bileği",
        emoji = "🧦"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf1_7",
        label = "7.",
        beforeBlank = "She applied a soothing cream across her sunburnt ",
        afterBlank = " and nose.",
        correctAnswer = "cheeks",
        hintTr = "yanaklar",
        emoji = "😊"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf1_8",
        label = "8.",
        beforeBlank = "The doctor pressed gently along his side to check if any ",
        afterBlank = " had been fractured.",
        correctAnswer = "ribs",
        hintTr = "kaburgalar (göğüs kafesi kemikleri)",
        emoji = "🩻"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf1_9",
        label = "9.",
        beforeBlank = "He slipped on the icy pavement and landed hard on his ",
        afterBlank = ".",
        correctAnswer = "bottom",
        hintTr = "popo / kalça (oturulan kısım)",
        emoji = "🪑"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf1_10",
        label = "10.",
        beforeBlank = "Cold drops of sweat formed across his ",
        afterBlank = " as the temperature climbed above 35°C.",
        correctAnswer = "forehead",
        hintTr = "alın (kaşların üzerindeki yüz bölümü)",
        emoji = "🧑"
    )
)

val b1Topic12BlankFill2WordBank = listOf(
    "breathe", "clap", "grab", "kick", "laugh",
    "nod", "punch", "sneeze", "sweat", "yawn"
)

val b1Topic12BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1_t12_bf2_1",
        label = "1.",
        beforeBlank = "Step out onto the open balcony to ",
        afterBlank = " the cool mountain air deeply.",
        correctAnswer = "breathe",
        hintTr = "nefes almak",
        emoji = "🫁"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf2_2",
        label = "2.",
        beforeBlank = "Dusty carpets make him ",
        afterBlank = " repeatedly until his eyes water.",
        correctAnswer = "sneeze",
        hintTr = "hapşırmak",
        emoji = "🤧"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf2_3",
        label = "3.",
        beforeBlank = "The movie was so funny that we could not help but ",
        afterBlank = " uncontrollably.",
        correctAnswer = "laugh",
        hintTr = "kahkaha atmak / gülmek",
        emoji = "😂"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf2_4",
        label = "4.",
        beforeBlank = "Try not to ",
        afterBlank = " openly in meetings; cover your mouth when you feel tired.",
        correctAnswer = "yawn",
        hintTr = "esnemek",
        emoji = "🥱"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf2_5",
        label = "5.",
        beforeBlank = "He began to ",
        afterBlank = " heavily after cycling ten kilometers in the humid afternoon heat.",
        correctAnswer = "sweat",
        hintTr = "terlemek",
        emoji = "💦"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf2_6",
        label = "6.",
        beforeBlank = "Just ",
        afterBlank = " your head if you agree, so you don't interrupt the speaker.",
        correctAnswer = "nod",
        hintTr = "başını sallayarak onaylamak",
        emoji = "🙆"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf2_7",
        label = "7.",
        beforeBlank = "The enthusiastic audience started to ",
        afterBlank = " along with the rhythm of the music.",
        correctAnswer = "clap",
        hintTr = "alkışlamak / el çırpmak",
        emoji = "👏"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf2_8",
        label = "8.",
        beforeBlank = "He reached out quickly to ",
        afterBlank = " the falling vase before it struck the floor.",
        correctAnswer = "grab",
        hintTr = "yakalamak / kapmak",
        emoji = "✊"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf2_9",
        label = "9.",
        beforeBlank = "Use the side of your foot to ",
        afterBlank = " the ball smoothly to your teammate.",
        correctAnswer = "kick",
        hintTr = "ayakla vurmak / şut çekmek",
        emoji = "⚽"
    ),
    BlankFillItem(
        id = "cefr_b1_t12_bf2_10",
        label = "10.",
        beforeBlank = "Martial artists practice on heavy bags to improve how powerfully they can ",
        afterBlank = ".",
        correctAnswer = "punch",
        hintTr = "yumruk atmak / yumruklamak",
        emoji = "🥊"
    )
)

val b1Topic12InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "He bent his arm and rested his sharp ",
        optionA = "elbow",
        optionB = "ankle",
        correctOption = "elbow",
        suffix = " on the dining table.",
        emoji = "🦾",
        promptHint = "Kolun ortasındaki bükülen eklem: 'elbow' (dirsek)."
    ),
    InlineChoiceItem(
        prefix = "She wears an elegant gold bracelet around her left ",
        optionA = "wrist",
        optionB = "heel",
        correctOption = "wrist",
        suffix = ".",
        emoji = "⌚",
        promptHint = "Kolu ele bağlayan dar eklem: 'wrist' (el bileği)."
    ),
    InlineChoiceItem(
        prefix = "He tightened his leather belt by one notch around his slender ",
        optionA = "waist",
        optionB = "forehead",
        correctOption = "waist",
        suffix = ".",
        emoji = "🥋",
        promptHint = "Kemer takılan dar gövde bölgesi: 'waist' (bel)."
    ),
    InlineChoiceItem(
        prefix = "After sprinting up the steep hill, my lower leg and ",
        optionA = "calf",
        optionB = "chin",
        correctOption = "calf",
        suffix = " muscles felt sore.",
        emoji = "🏃",
        promptHint = "Dizin arkasındaki alt bacak kası: 'calf' (baldır)."
    ),
    InlineChoiceItem(
        prefix = "She twisted her ",
        optionA = "ankle",
        optionB = "eyebrow",
        correctOption = "ankle",
        suffix = " while stepping off the curb and had to bandage the joint.",
        emoji = "🧦",
        promptHint = "Bacağı ayağa bağlayan eklem: 'ankle' (ayak bileği)."
    ),
    InlineChoiceItem(
        prefix = "He was so exhausted during the lecture that he could not stop ",
        optionA = "yawning",
        optionB = "clapping",
        correctOption = "yawning",
        suffix = ".",
        emoji = "🥱",
        promptHint = "Yorgunluk veya uykusuzluktan istemsizce ağzı açmak: 'yawning' (esnemek)."
    ),
    InlineChoiceItem(
        prefix = "She had to ",
        optionA = "bend",
        optionB = "nod",
        correctOption = "bend",
        suffix = " down to tie her running shoelaces.",
        emoji = "🧘",
        promptHint = "Ayakkabı bağlamak için gövdeyi öne/aşağı eğmek: 'bend down'."
    ),
    InlineChoiceItem(
        prefix = "The thief tried to ",
        optionA = "grab",
        optionB = "hold",
        correctOption = "grab",
        suffix = " her handbag from her shoulder and sprinted away.",
        emoji = "✊",
        promptHint = "Hızla ve sertçe yakalayıp kapmak: 'grab'."
    ),
    InlineChoiceItem(
        prefix = "When the teacher asked if everyone understood the lesson, the students ",
        optionA = "nodded",
        optionB = "shook",
        correctOption = "nodded",
        suffix = " their heads.",
        emoji = "🙆",
        promptHint = "Anlaşma veya onay belirtmek için başı öne eğerek sallamak: 'nod'."
    ),
    InlineChoiceItem(
        prefix = "He raised his ",
        optionA = "eyebrows",
        optionB = "ribs",
        correctOption = "eyebrows",
        suffix = " in disbelief when he heard the unexpected news.",
        emoji = "🤨",
        promptHint = "Şaşkınlık ve hayretle kaşları yukarı kaldırmak: 'raise eyebrows'."
    )
)

val b1Topic12InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "The boxer used a padded leather glove to ",
        optionA = "punch",
        optionB = "kick",
        correctOption = "punch",
        suffix = " his opponent on the jaw.",
        emoji = "🥊",
        promptHint = "Yumrukla vurmak: 'punch'."
    ),
    InlineChoiceItem(
        prefix = "He stepped forward to ",
        optionA = "kick",
        optionB = "bite",
        correctOption = "kick",
        suffix = " the football cleanly past the goalkeeper.",
        emoji = "⚽",
        promptHint = "Topa ayakla vurmak / şut çekmek: 'kick'."
    ),
    InlineChoiceItem(
        prefix = "The baby was sleeping soundly while the mother was ",
        optionA = "holding",
        optionB = "grabbing",
        correctOption = "holding",
        suffix = " her in both arms.",
        emoji = "🤱",
        promptHint = "Kucakta şefkatle taşımak / tutmak: 'hold'."
    ),
    InlineChoiceItem(
        prefix = "The pills were quite large and powdery, making them hard to ",
        optionA = "swallow",
        optionB = "whistle",
        correctOption = "swallow",
        suffix = ".",
        emoji = "🥛",
        promptHint = "İlacı boğazdan aşağı yutmak: 'swallow'."
    ),
    InlineChoiceItem(
        prefix = "He wiped the drops of ",
        optionA = "sweat",
        optionB = "calves",
        correctOption = "sweat",
        suffix = " from his forehead after finishing his morning workout.",
        emoji = "💦",
        promptHint = "Sıcaktan veya spordan kaynaklanan ter damlacıkları: 'sweat'."
    ),
    InlineChoiceItem(
        prefix = "The comedian told a hilarious joke and made the whole audience ",
        optionA = "laugh",
        optionB = "snore",
        correctOption = "laugh",
        suffix = " out loud.",
        emoji = "😂",
        promptHint = "Komik bir espriye sesli kahkaha ile gülmek: 'laugh'."
    ),
    InlineChoiceItem(
        prefix = "I woke up several times during the night because my roommate was ",
        optionA = "snoring",
        optionB = "breathing",
        correctOption = "snoring",
        suffix = " loudly.",
        emoji = "💤",
        promptHint = "Uykuda burundan/boğazdan sesli şekilde horlamak: 'snoring'."
    ),
    InlineChoiceItem(
        prefix = "He took a big ",
        optionA = "bite",
        optionB = "taste",
        correctOption = "bite",
        suffix = " out of the crispy green apple.",
        emoji = "🍎",
        promptHint = "Elmadan dişlerle büyük bir ısırık almak: 'take a bite'."
    ),
    InlineChoiceItem(
        prefix = "Her ",
        optionA = "cheeks",
        optionB = "pecs",
        correctOption = "cheeks",
        suffix = " were flushed bright pink from the icy winter wind.",
        emoji = "😊",
        promptHint = "Burnun her iki yanındaki yüz yanakları: 'cheeks'."
    ),
    InlineChoiceItem(
        prefix = "You must give the baby a thumbs-up; your ",
        optionA = "thumb",
        optionB = "wrist",
        correctOption = "thumb",
        suffix = " is the widest digit on your hand.",
        emoji = "👍",
        promptHint = "Eldeki en kalın parmak olan başparmak: 'thumb'."
    )
)

val b1Topic12TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t12_q1_1",
        unitTitle = "The body: parts and actions",
        questionText = "1. The joint that articulates and bends in the middle of the human arm is the _____.",
        optionA = "elbow",
        optionB = "ankle",
        optionC = "wrist",
        optionD = "knee",
        correctOption = "A",
        explanation = "Kolun ortasında bükülen eklem dirsektir ('elbow').",
        illustrationEmoji = "🦾"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q1_2",
        unitTitle = "The body: parts and actions",
        questionText = "2. The joint connecting the lower leg with the foot is the _____.",
        optionA = "ankle",
        optionB = "wrist",
        optionC = "elbow",
        optionD = "waist",
        correctOption = "A",
        explanation = "Alt bacağı ayağa bağlayan eklem ayak bileğidir ('ankle').",
        illustrationEmoji = "🧦"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q1_3",
        unitTitle = "The body: parts and actions",
        questionText = "3. Expelling air violently and noisily through the nose and mouth due to an allergy or cold is to _____.",
        optionA = "sneeze",
        optionB = "yawn",
        optionC = "whistle",
        optionD = "swallow",
        correctOption = "A",
        explanation = "Alerji veya soğuk algınlığında burundan aniden hava püskürtmek hapşırmaktır ('sneeze').",
        illustrationEmoji = "🤧"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q1_4",
        unitTitle = "The body: parts and actions",
        questionText = "4. Moving your head rhythmically up and down to signal agreement is to _____.",
        optionA = "nod",
        optionB = "shake your head",
        optionC = "whistle",
        optionD = "bite",
        correctOption = "A",
        explanation = "Onaylamak veya 'evet' demek için başı yukarı aşağı sallamak: 'nod'.",
        illustrationEmoji = "🙆"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q1_5",
        unitTitle = "The body: parts and actions",
        questionText = "5. Striking an object or adversary forcefully using a clenched fist is to _____ them.",
        optionA = "punch",
        optionB = "kick",
        optionC = "grab",
        optionD = "clap",
        correctOption = "A",
        explanation = "Sıkılmış yumruk ile sertçe vurmak yumruklamaktır ('punch').",
        illustrationEmoji = "🥊"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q1_6",
        unitTitle = "The body: parts and actions",
        questionText = "6. The upper frontal surface of the human skull above the eyebrows is the _____.",
        optionA = "forehead",
        optionB = "chin",
        optionC = "cheek",
        optionD = "waist",
        correctOption = "A",
        explanation = "Kaşların üzerindeki yüz bölümü alındır ('forehead').",
        illustrationEmoji = "🧑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q1_7",
        unitTitle = "The body: parts and actions",
        questionText = "7. The curved bones enclosing and shielding the chest cavity and lungs are the _____.",
        optionA = "ribs",
        optionB = "hips",
        optionC = "thighs",
        optionD = "calves",
        correctOption = "A",
        explanation = "Göğüs kafesini ve akciğerleri koruyan kavisli kemikler kaburgalardır ('ribs').",
        illustrationEmoji = "🩻"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q1_8",
        unitTitle = "The body: parts and actions",
        questionText = "8. Moving your head side to side to refuse an offer or express disapproval is to _____.",
        optionA = "shake your head",
        optionB = "nod",
        optionC = "smile",
        optionD = "bend down",
        correctOption = "A",
        explanation = "'Hayır' demek veya reddetmek için başı iki yana sallamak: 'shake your head'.",
        illustrationEmoji = "🙅"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q1_9",
        unitTitle = "The body: parts and actions",
        questionText = "9. The broad, muscular upper segment of the leg between the hip and knee is the _____.",
        optionA = "thigh",
        optionB = "calf",
        optionC = "ankle",
        optionD = "heel",
        correctOption = "A",
        explanation = "Kalça ile diz arasındaki üst bacak kısmı uyluktur ('thigh').",
        illustrationEmoji = "🦵"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q1_10",
        unitTitle = "The body: parts and actions",
        questionText = "10. Striking your palms together repeatedly to produce sound and applaud a performer is to _____.",
        optionA = "clap",
        optionB = "grab",
        optionC = "punch",
        optionD = "hold",
        correctOption = "A",
        explanation = "Alkışlamak için avuç içlerini birbirine çarpmak: 'clap'.",
        illustrationEmoji = "👏"
    )
)

val b1Topic12TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t12_q2_1",
        unitTitle = "The body: parts and actions",
        questionText = "1. The rounded lower extremity of the human face beneath the mouth is the _____.",
        optionA = "chin",
        optionB = "forehead",
        optionC = "cheek",
        optionD = "eyebrow",
        correctOption = "A",
        explanation = "Ağzın altındaki yüzün en alt kısmı çenedir ('chin').",
        illustrationEmoji = "🧔"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q2_2",
        unitTitle = "The body: parts and actions",
        questionText = "2. The posterior fleshy underside of the human foot situated directly beneath the ankle is the _____.",
        optionA = "heel",
        optionB = "calf",
        optionC = "thigh",
        optionD = "thumb",
        correctOption = "A",
        explanation = "Ayak bileğinin hemen altındaki arka taban bölgesi topuktur ('heel').",
        illustrationEmoji = "👠"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q2_3",
        unitTitle = "The body: parts and actions",
        questionText = "3. Involuntary deep inhalation accompanied by wide mouth opening due to drowsiness is to _____.",
        optionA = "yawn",
        optionB = "snore",
        optionC = "sneeze",
        optionD = "breathe",
        correctOption = "A",
        explanation = "Uykusuzluk veya yorgunluktan ağzı genişçe açarak nefes almak esnemektir ('yawn').",
        illustrationEmoji = "🥱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q2_4",
        unitTitle = "The body: parts and actions",
        questionText = "4. Seizing or pulling something away with sudden physical aggression is to _____ it.",
        optionA = "grab",
        optionB = "hold",
        optionC = "bend",
        optionD = "smile",
        correctOption = "A",
        explanation = "Bir nesneyi aniden ve sert bir şekilde kapmak veya çekip almak: 'grab'.",
        illustrationEmoji = "✊"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q2_5",
        unitTitle = "The body: parts and actions",
        questionText = "5. Producing melodic high-pitched sounds by blowing compressed breath through pursed lips is to _____.",
        optionA = "whistle",
        optionB = "swallow",
        optionC = "bite",
        optionD = "snore",
        correctOption = "A",
        explanation = "Dudakları büzerek nefes üfleyip ses çıkarmak ıslık çalmaktır ('whistle').",
        illustrationEmoji = "😙"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q2_6",
        unitTitle = "The body: parts and actions",
        questionText = "6. The narrowest sector of the human torso around which a waistband or belt sits is the _____.",
        optionA = "waist",
        optionB = "hip",
        optionC = "thigh",
        optionD = "bottom",
        correctOption = "A",
        explanation = "Kemer veya kemer kuşağının oturduğu en dar gövde bölgesi beldir ('waist').",
        illustrationEmoji = "🥋"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q2_7",
        unitTitle = "The body: parts and actions",
        questionText = "7. Passing solid food or liquid from the oral cavity downward into the esophagus is to _____ it.",
        optionA = "swallow",
        optionB = "bite",
        optionC = "taste",
        optionD = "sneeze",
        correctOption = "A",
        explanation = "Ağızdaki lokmayı veya sıvıyı yemek borusuna göndermek yutmaktır ('swallow').",
        illustrationEmoji = "🥛"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q2_8",
        unitTitle = "The body: parts and actions",
        questionText = "8. Loud rattling breathing noises produced in the throat while asleep is to _____.",
        optionA = "snore",
        optionB = "yawn",
        optionC = "breathe",
        optionD = "whistle",
        correctOption = "A",
        explanation = "Uykudayken boğazdan ve burundan sesli ve hırıltılı sesler çıkarmak horlamaktır ('snore').",
        illustrationEmoji = "💤"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q2_9",
        unitTitle = "The body: parts and actions",
        questionText = "9. The muscular back portion of the human leg located beneath the knee joint is the _____.",
        optionA = "calf",
        optionB = "thigh",
        optionC = "ankle",
        optionD = "elbow",
        correctOption = "A",
        explanation = "Dizin arkasında kalan kaslı alt bacak bölümü baldırdır ('calf').",
        illustrationEmoji = "🏃"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q2_10",
        unitTitle = "The body: parts and actions",
        questionText = "10. Bending the upper torso downwards to retrieve something from the floor is to _____ down.",
        optionA = "bend",
        optionB = "kick",
        optionC = "grab",
        optionD = "clap",
        correctOption = "A",
        explanation = "Yerden bir şey almak için üst gövdeyi aşağı büküp eğilmek: 'bend down'.",
        illustrationEmoji = "🧘"
    )
)

val b1Topic12TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t12_q3_1",
        unitTitle = "The body: parts and actions",
        questionText = "1. I had juice running down my chin because I’d just ______ into a peach.",
        optionA = "sneezed",
        optionB = "bitten",
        optionC = "tasted",
        optionD = "swallowed",
        correctOption = "B",
        explanation = "Şeftaliye dişlerle bir ısırık almak: 'bitten into a peach' (bite - bit - bitten).",
        illustrationEmoji = "🍑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q3_2",
        unitTitle = "The body: parts and actions",
        questionText = "2. The child’s ______ were red because he had been playing out in the cold.",
        optionA = "pecs",
        optionB = "chin",
        optionC = "cheeks",
        optionD = "eyebrows",
        correctOption = "C",
        explanation = "Soğukta oynayan çocuğun yanakları kızarır: 'cheeks'.",
        illustrationEmoji = "😊"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q3_3",
        unitTitle = "The body: parts and actions",
        questionText = "3. Lara’s new boots went halfway up her ______.",
        optionA = "cheeks",
        optionB = "eyebrows",
        optionC = "forehead",
        optionD = "calves",
        correctOption = "D",
        explanation = "Çizmelerin baldırın ortasına kadar gelmesi: 'calves' (calf kelimesinin çoğulu).",
        illustrationEmoji = "👢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q3_4",
        unitTitle = "The body: parts and actions",
        questionText = "4. Tom’s _____ are huge from working out every day at the gym.",
        optionA = "pecs",
        optionB = "eyebrows",
        optionC = "cheeks",
        optionD = "heels",
        correctOption = "A",
        explanation = "Spor salonunda ağırlık çalışarak büyütülen göğüs kasları: 'pecs' (pectoral muscles).",
        illustrationEmoji = "💪"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q3_5",
        unitTitle = "The body: parts and actions",
        questionText = "5. Ben ______ the last biscuit off the plate before anyone else could take it.",
        optionA = "held",
        optionB = "grabbed",
        optionC = "yawned",
        optionD = "tasted",
        correctOption = "B",
        explanation = "Tabağın üzerindeki son bisküviyi kimse almadan önce kapıp almak: 'grabbed'.",
        illustrationEmoji = "🍪"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q3_6",
        unitTitle = "The body: parts and actions",
        questionText = "6. After breaking his ______, Tim was unable to walk.",
        optionA = "ankle",
        optionB = "eyebrows",
        optionC = "cheeks",
        optionD = "forehead",
        correctOption = "A",
        explanation = "Ayak bileğini kırınca yürüyememek: 'ankle'.",
        illustrationEmoji = "🩼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q3_7",
        unitTitle = "The body: parts and actions",
        questionText = "7. I knew the child was tired because he couldn’t stop ______.",
        optionA = "smelling",
        optionB = "yawning",
        optionC = "sweating",
        optionD = "bending down",
        correctOption = "B",
        explanation = "Çocuğun uykusu ve yorgunluğu durmaksızın esnemesinden ('yawning') anlaşılır.",
        illustrationEmoji = "🥱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q3_8",
        unitTitle = "The body: parts and actions",
        questionText = "8. My ______ were hurting after wearing uncomfortable shoes all day.",
        optionA = "cheeks",
        optionB = "pecs",
        optionC = "thighs",
        optionD = "heels",
        correctOption = "D",
        explanation = "Rahatsız ayakkabılar giyildiğinde acıyan ayak topukları: 'heels'.",
        illustrationEmoji = "👠"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q3_9",
        unitTitle = "The body: parts and actions",
        questionText = "9. I could ______ the fresh bread as soon as I walked into the bakery.",
        optionA = "sweat",
        optionB = "snore",
        optionC = "whistle",
        optionD = "smell",
        correctOption = "D",
        explanation = "Fırına girer girmez taze ekmek kokusunu almak: 'smell the fresh bread'.",
        illustrationEmoji = "🥖"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t12_q3_10",
        unitTitle = "The body: parts and actions",
        questionText = "10. I realised I was about to ______, so I covered my nose.",
        optionA = "snore",
        optionB = "sneeze",
        optionC = "whistle",
        optionD = "smile",
        correctOption = "B",
        explanation = "Hapşırmak üzere olduğunu anlayınca burnunu kapatmak: 'about to sneeze'.",
        illustrationEmoji = "🤧"
    )
)

// ==========================================
// B1 Topic 13: News and media
// ==========================================

val b1Topic13BlankFill1WordBank = listOf(
    "broadcast", "commercial", "front page", "headline", "host",
    "journalist", "magazine", "paparazzi", "reporter", "viewers"
)

val b1Topic13BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1_t13_bf1_1",
        label = "1.",
        beforeBlank = "The sensational bribery allegation made the ",
        afterBlank = " of every national newspaper this morning.",
        correctAnswer = "front page",
        hintTr = "birinci / ön sayfa (manşet kapağı)",
        emoji = "📄"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf1_2",
        label = "2.",
        beforeBlank = "She subscribes to a weekly architectural ",
        afterBlank = " to read about sustainable building design.",
        correctAnswer = "magazine",
        hintTr = "dergi (süreli ve resimli yayın)",
        emoji = "📖"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf1_3",
        label = "3.",
        beforeBlank = "The prominent banner ",
        afterBlank = " announced an unexpected victory in the presidential election.",
        correctAnswer = "headline",
        hintTr = "manşet / haber başlığı",
        emoji = "📢"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf1_4",
        label = "4.",
        beforeBlank = "The Olympic opening ceremony was ",
        afterBlank = " in high-definition to billions of households globally.",
        correctAnswer = "broadcast",
        hintTr = "yayınlanmak / canlı yayına verilmek",
        emoji = "📡"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf1_5",
        label = "5.",
        beforeBlank = "More than fifteen million ",
        afterBlank = " watched the documentary on environmental changes last night.",
        correctAnswer = "viewers",
        hintTr = "televizyon izleyicileri",
        emoji = "👀"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf1_6",
        label = "6.",
        beforeBlank = "Furious actors often confront invasive ",
        afterBlank = " who camp outside private holiday resorts.",
        correctAnswer = "paparazzi",
        hintTr = "paparazi / magazin fotoğrafçıları",
        emoji = "📸"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf1_7",
        label = "7.",
        beforeBlank = "The evening movie on television was interrupted by an annoying three-minute car ",
        afterBlank = ".",
        correctAnswer = "commercial",
        hintTr = "televizyon reklamı (reklam kuşağı)",
        emoji = "📺"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf1_8",
        label = "8.",
        beforeBlank = "The charismatic talk show ",
        afterBlank = " greeted his guests and initiated a lively discussion.",
        correctAnswer = "host",
        hintTr = "program sunucusu / konuk ağırlayan moderatör",
        emoji = "🎤"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf1_9",
        label = "9.",
        beforeBlank = "An investigative ",
        afterBlank = " spent four months uncovering corruption inside the local council.",
        correctAnswer = "journalist",
        hintTr = "gazeteci (araştırıp haber yazan)",
        emoji = "🖊️"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf1_10",
        label = "10.",
        beforeBlank = "The sports ",
        afterBlank = " stood alongside the running track to interview the gold medalist.",
        correctAnswer = "reporter",
        hintTr = "muhabir (olay yerinden canlı aktaran)",
        emoji = "📹"
    )
)

val b1Topic13BlankFill2WordBank = listOf(
    "article", "audience", "blog post", "cameraman", "listeners",
    "newspaper", "presenter", "press", "print media", "radio station"
)

val b1Topic13BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1_t13_bf2_1",
        label = "1.",
        beforeBlank = "He bought a morning ",
        afterBlank = " at the kiosk to read the financial tables on his train commute.",
        correctAnswer = "newspaper",
        hintTr = "günlük gazete",
        emoji = "🗞️"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf2_2",
        label = "2.",
        beforeBlank = "Despite the explosion of digital blogs, traditional ",
        afterBlank = " remains respected for detailed analysis.",
        correctAnswer = "print media",
        hintTr = "basılı medya (gazete ve dergiler)",
        emoji = "📰"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf2_3",
        label = "3.",
        beforeBlank = "She published a reflective ",
        afterBlank = " sharing her top five tips for studying English abroad.",
        correctAnswer = "blog post",
        hintTr = "blog yazısı / blog gönderisi",
        emoji = "💻"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf2_4",
        label = "4.",
        beforeBlank = "I read a well-researched ",
        afterBlank = " on renewable energy in yesterday's international news edition.",
        correctAnswer = "article",
        hintTr = "makale / gazete yazısı",
        emoji = "✍️"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf2_5",
        label = "5.",
        beforeBlank = "Our local ",
        afterBlank = " plays non-stop classical jazz music throughout the late evening hours.",
        correctAnswer = "radio station",
        hintTr = "radyo istasyonu / radyo kanalı",
        emoji = "📻"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf2_6",
        label = "6.",
        beforeBlank = "The morning radio show host invited regular ",
        afterBlank = " to call in with their traffic reports.",
        correctAnswer = "listeners",
        hintTr = "radyo dinleyicileri",
        emoji = "🎧"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf2_7",
        label = "7.",
        beforeBlank = "Representatives of the foreign ",
        afterBlank = " were invited to the embassy for an official briefing.",
        correctAnswer = "press",
        hintTr = "basın (gazeteciler topluluğu)",
        emoji = "📰"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf2_8",
        label = "8.",
        beforeBlank = "The studio ",
        afterBlank = " clapped enthusiastically when the musical performance concluded.",
        correctAnswer = "audience",
        hintTr = "kitle / dinleyici-izleyici topluluğu",
        emoji = "👥"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf2_9",
        label = "9.",
        beforeBlank = "The director told the ",
        afterBlank = " to zoom in closely on the singer's expressive face.",
        correctAnswer = "cameraman",
        hintTr = "kameraman",
        emoji = "🎥"
    ),
    BlankFillItem(
        id = "cefr_b1_t13_bf2_10",
        label = "10.",
        beforeBlank = "The evening news ",
        afterBlank = " looked into the lens and delivered the prime-time bulletin.",
        correctAnswer = "presenter",
        hintTr = "haber sunucusu / spiker",
        emoji = "🎙️"
    )
)

val b1Topic13InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "The shocking political scandal was printed right across the ",
        optionA = "front page",
        optionB = "cameraman",
        correctOption = "front page",
        suffix = " of every national newspaper.",
        emoji = "📄",
        promptHint = "Gazetenin en önemli haberlerinin yer aldığı manşet kapağı / ilk sayfa: 'front page'."
    ),
    InlineChoiceItem(
        prefix = "He bought a monthly automotive ",
        optionA = "magazine",
        optionB = "broadcast",
        correctOption = "magazine",
        suffix = " to read reviews of the newest electric sports cars.",
        emoji = "📖",
        promptHint = "Belirli bir ilgi alanında fotoğraflı makaleler içeren süreli yayın: 'magazine' (dergi)."
    ),
    InlineChoiceItem(
        prefix = "Sensational celebrity gossip and dramatic rumors are typically published in a ",
        optionA = "tabloid",
        optionB = "programme",
        correctOption = "tabloid",
        suffix = ".",
        emoji = "📸",
        promptHint = "Sansasyonel haberler ve magazin dedikoduları içeren küçük boyutlu gazete: 'tabloid'."
    ),
    InlineChoiceItem(
        prefix = "The live championship football final was ",
        optionA = "broadcast",
        optionB = "hosted",
        correctOption = "broadcast",
        suffix = " to over one hundred countries worldwide.",
        emoji = "📡",
        promptHint = "Radyo veya televizyonda canlı yayına vermek / yayınlamak: 'broadcast'."
    ),
    InlineChoiceItem(
        prefix = "Millions of television ",
        optionA = "viewers",
        optionB = "listeners",
        correctOption = "viewers",
        suffix = " tuned in at 8 PM to watch the season finale.",
        emoji = "👀",
        promptHint = "Televizyon programını ekrandan izleyen kişiler: 'viewers'."
    ),
    InlineChoiceItem(
        prefix = "A swarm of intrusive ",
        optionA = "paparazzi",
        optionB = "journalists",
        correctOption = "paparazzi",
        suffix = " waited outside the actor's villa with long camera lenses.",
        emoji = "📸",
        promptHint = "Ünlüleri gizlice fotoğraflamak için takip eden magazin fotoğrafçıları: 'paparazzi'."
    ),
    InlineChoiceItem(
        prefix = "The television show was interrupted three times by five-minute ",
        optionA = "commercial",
        optionB = "headline",
        correctOption = "commercial",
        suffix = " breaks.",
        emoji = "📺",
        promptHint = "Televizyon veya radyoda yayınlanan reklam kuşağı: 'commercial'."
    ),
    InlineChoiceItem(
        prefix = "The news ",
        optionA = "reporter",
        optionB = "listener",
        correctOption = "reporter",
        suffix = " stood with a microphone in the middle of the flooded streets to report live.",
        emoji = "📹",
        promptHint = "Olay yerinden canlı aktaran sahadaki haber muhabiri: 'reporter'."
    ),
    InlineChoiceItem(
        prefix = "She published a short, personal ",
        optionA = "blog post",
        optionB = "broadsheet",
        correctOption = "blog post",
        suffix = " on her travel website discussing budget flights.",
        emoji = "💻",
        promptHint = "Kişisel web sitesinde yayımlanan samimi ve düzenli yazı: 'blog post'."
    ),
    InlineChoiceItem(
        prefix = "The bold black ",
        optionA = "headline",
        optionB = "channel",
        correctOption = "headline",
        suffix = " at the top of the article caught the attention of everyone on the train.",
        emoji = "📢",
        promptHint = "Gazete makalesinin en üstündeki dikkat çekici büyük başlık: 'headline'."
    )
)

val b1Topic13InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "Traditional ",
        optionA = "print media",
        optionB = "commercials",
        correctOption = "print media",
        suffix = " like folded daily papers and gloss magazines is facing stiff competition from digital apps.",
        emoji = "📰",
        promptHint = "Kâğıda basılan gazete ve dergi gibi geleneksel yayınlar: 'print media'."
    ),
    InlineChoiceItem(
        prefix = "The talk show ",
        optionA = "host",
        optionB = "cameraman",
        correctOption = "host",
        suffix = " smiled warmly and introduced the two guest actors to the audience.",
        emoji = "🎤",
        promptHint = "Program konuklarını ağırlayan ve sohbeti yönlendiren sunucu: 'host'."
    ),
    InlineChoiceItem(
        prefix = "He always switches on his favorite local ",
        optionA = "radio station",
        optionB = "tabloid",
        correctOption = "radio station",
        suffix = " while driving his car to work in the morning.",
        emoji = "📻",
        promptHint = "Yayın yapan radyo şebekesi / istasyonu: 'radio station'."
    ),
    InlineChoiceItem(
        prefix = "The evening news ",
        optionA = "programme",
        optionB = "paparazzi",
        correctOption = "programme",
        suffix = " delivers daily market updates, traffic alerts, and political analysis.",
        emoji = "🎬",
        promptHint = "Televizyon veya radyo programı: 'programme'."
    ),
    InlineChoiceItem(
        prefix = "The curious radio ",
        optionA = "listener",
        optionB = "cameraman",
        correctOption = "listener",
        suffix = " called into the studio to take part in the weekly prize quiz.",
        emoji = "🎧",
        promptHint = "Radyo yayınlarını dinleyen kişi: 'listener'."
    ),
    InlineChoiceItem(
        prefix = "Members of the international ",
        optionA = "press",
        optionB = "commercial",
        correctOption = "press",
        suffix = " packed into the press conference room to question the prime minister.",
        emoji = "📰",
        promptHint = "Basın mensupları ve gazeteciler camiası: 'the press'."
    ),
    InlineChoiceItem(
        prefix = "A professional ",
        optionA = "journalist",
        optionB = "presenter",
        correctOption = "journalist",
        suffix = " travels worldwide investigating global stories and writing factual reports.",
        emoji = "🖊️",
        promptHint = "Olayları araştıran, haber ve makale yazan basın mensubu: 'journalist'."
    ),
    InlineChoiceItem(
        prefix = "The skilled ",
        optionA = "cameraman",
        optionB = "host",
        correctOption = "cameraman",
        suffix = " carried the heavy shoulder camera to film the documentary scenes.",
        emoji = "🎥",
        promptHint = "Video ve film çekimlerini yapan uzman: 'cameraman'."
    ),
    InlineChoiceItem(
        prefix = "We saw a small printed ",
        optionA = "advertisement",
        optionB = "headline",
        correctOption = "advertisement",
        suffix = " in the paper offering a second-hand bicycle for sale.",
        emoji = "🛍️",
        promptHint = "Gazetede yer alan satılık eşya veya hizmet duyurusu: 'advertisement' (ad)."
    ),
    InlineChoiceItem(
        prefix = "The TV documentary attracted a massive ",
        optionA = "audience",
        optionB = "tabloid",
        correctOption = "audience",
        suffix = " of young adults and students.",
        emoji = "👥",
        promptHint = "Programı izleyen veya dinleyen seyirci/izleyici kitlesi: 'audience'."
    )
)

val b1Topic13TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t13_q1_1",
        unitTitle = "News and media",
        questionText = "1. A lightweight regular publication containing photos and specialized articles on fashion, cars, or science is a _____.",
        optionA = "magazine",
        optionB = "commercial",
        optionC = "tabloid",
        optionD = "headline",
        correctOption = "A",
        explanation = "Moda, bilim gibi konularda süreli yayımlanan resimli dergi: 'magazine'.",
        illustrationEmoji = "📖"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q1_2",
        unitTitle = "News and media",
        questionText = "2. The prominent text printed in oversized bold lettering at the top of a news article is the _____.",
        optionA = "headline",
        optionB = "front page",
        optionC = "commercial",
        optionD = "listener",
        correctOption = "A",
        explanation = "Bir haberin en tepesindeki büyük puntolu başlık / manşet: 'headline'.",
        illustrationEmoji = "📢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q1_3",
        unitTitle = "News and media",
        questionText = "3. Photographers who aggressively track celebrities in public places to take candid pictures are called _____.",
        optionA = "paparazzi",
        optionB = "journalists",
        optionC = "presenters",
        optionD = "reporters",
        correctOption = "A",
        explanation = "Ünlülerin fotoğraflarını çekmek için gizlice takip eden magazin fotoğrafçıları: 'paparazzi'.",
        illustrationEmoji = "📸"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q1_4",
        unitTitle = "News and media",
        questionText = "4. To transmit an audio or video program over electromagnetic airwaves or cable is to _____ it.",
        optionA = "broadcast",
        optionB = "print",
        optionC = "interview",
        optionD = "write",
        correctOption = "A",
        explanation = "Radyo veya televizyonda yayın yapmak / yayınlamak: 'broadcast'.",
        illustrationEmoji = "📡"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q1_5",
        unitTitle = "News and media",
        questionText = "5. A person who watches television programs or digital video content on a screen is a _____.",
        optionA = "viewer",
        optionB = "listener",
        optionC = "journalist",
        optionD = "host",
        correctOption = "A",
        explanation = "Televizyon ve video içeriklerini ekrandan izleyen kişi: 'viewer' (izleyici).",
        illustrationEmoji = "👀"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q1_6",
        unitTitle = "News and media",
        questionText = "6. The collective community of reporters, editors, and photographers operating within news media is termed the _____.",
        optionA = "press",
        optionB = "audience",
        optionC = "commercials",
        optionD = "tabloids",
        correctOption = "A",
        explanation = "Haber medyasında görev alan gazeteciler, muhabirler ve yayın organları bütünü: 'the press' (basın).",
        illustrationEmoji = "📰"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q1_7",
        unitTitle = "News and media",
        questionText = "7. A specialized television personality who interviews guests and directs discussion on a panel show is a _____.",
        optionA = "host",
        optionB = "cameraman",
        optionC = "listener",
        optionD = "tabloid",
        correctOption = "A",
        explanation = "Programda konukları ağırlayan, röportaj yapan ve sohbeti yöneten sunucu: 'host'.",
        illustrationEmoji = "🎤"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q1_8",
        unitTitle = "News and media",
        questionText = "8. A broadcast advertisement shown on television or radio during program breaks is a _____.",
        optionA = "commercial",
        optionB = "front page",
        optionC = "headline",
        optionD = "press",
        correctOption = "A",
        explanation = "Televizyon veya radyo programları arasında yayınlanan reklam kuşağı: 'commercial'.",
        illustrationEmoji = "📺"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q1_9",
        unitTitle = "News and media",
        questionText = "9. The journalist who stands in front of a camera at the scene of an accident to deliver facts is a _____.",
        optionA = "reporter",
        optionB = "viewer",
        optionC = "listener",
        optionD = "paparazzi",
        correctOption = "A",
        explanation = "Olay yerinde mikrofon başında son gelişmeleri aktaran muhabir: 'reporter'.",
        illustrationEmoji = "📹"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q1_10",
        unitTitle = "News and media",
        questionText = "10. An informal, opinion-based commentary piece published on an individual's personal website is a _____.",
        optionA = "blog post",
        optionB = "tabloid",
        optionC = "broadcast",
        optionD = "commercial",
        correctOption = "A",
        explanation = "Kişisel web sitesinde yayımlanan samimi ve düzenli yazı: 'blog post'.",
        illustrationEmoji = "💻"
    )
)

val b1Topic13TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t13_q2_1",
        unitTitle = "News and media",
        questionText = "1. A daily or weekly paper publication printed with folded pages reporting current affairs and sports is a _____.",
        optionA = "newspaper",
        optionB = "magazine",
        optionC = "commercial",
        optionD = "blog",
        correctOption = "A",
        explanation = "Günlük veya haftalık olarak katlanmış kâğıda basılan haber yayını: 'newspaper' (gazete).",
        illustrationEmoji = "🗞️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q2_2",
        unitTitle = "News and media",
        questionText = "2. A smaller newspaper format that emphasizes sensational headlines, human-interest gossip, and photos is a _____.",
        optionA = "tabloid",
        optionB = "broadsheet",
        optionC = "commercial",
        optionD = "channel",
        correctOption = "A",
        explanation = "Sansasyonel haberler ve magazin dedikoduları içeren küçük boyutlu gazete: 'tabloid'.",
        illustrationEmoji = "📸"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q2_3",
        unitTitle = "News and media",
        questionText = "3. When an unexpected international development becomes the leading news item across networks, it makes _____.",
        optionA = "headlines",
        optionB = "commercials",
        optionC = "viewers",
        optionD = "broadcasts",
        correctOption = "A",
        explanation = "Haber bültenlerinin ilk sırasında yer alıp manşetlere çıkmak: 'make headlines'.",
        illustrationEmoji = "📢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q2_4",
        unitTitle = "News and media",
        questionText = "4. The technical crew member responsible for operating video recording equipment on set is the _____.",
        optionA = "cameraman",
        optionB = "journalist",
        optionC = "presenter",
        optionD = "listener",
        correctOption = "A",
        explanation = "Kamerayı kullanan teknik personel: 'cameraman'.",
        illustrationEmoji = "🎥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q2_5",
        unitTitle = "News and media",
        questionText = "5. An individual who tunes in to auditory shows via radio waves or digital audio streams is a _____.",
        optionA = "listener",
        optionB = "viewer",
        optionC = "cameraman",
        optionD = "host",
        correctOption = "A",
        explanation = "Radyo yayınlarını veya sesli yayınları dinleyen kişi: 'listener' (dinleyici).",
        illustrationEmoji = "🎧"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q2_6",
        unitTitle = "News and media",
        questionText = "6. The overall assembly of spectators, listeners, or viewers absorbing a broadcast or stage show is the _____.",
        optionA = "audience",
        optionB = "press",
        optionC = "tabloids",
        optionD = "journalists",
        correctOption = "A",
        explanation = "Bir yayını izleyen veya dinleyen kitle topluluğu: 'audience'.",
        illustrationEmoji = "👥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q2_7",
        unitTitle = "News and media",
        questionText = "7. A television broadcast company and its scheduled transmission frequency is a TV _____.",
        optionA = "channel",
        optionB = "paper",
        optionC = "article",
        optionD = "headline",
        correctOption = "A",
        explanation = "Yayın yapan televizyon istasyonu ve frekansı: 'TV channel' (televizyon kanalı).",
        illustrationEmoji = "📺"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q2_8",
        unitTitle = "News and media",
        questionText = "8. The prominent front cover sheet of a morning daily that displays the top priority scoop is the _____.",
        optionA = "front page",
        optionB = "commercial",
        optionC = "blog post",
        optionD = "tabloid",
        correctOption = "A",
        explanation = "Gazetenin en önemli haberlerinin yer aldığı manşet sayfası: 'front page' (ön/birinci sayfa).",
        illustrationEmoji = "📄"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q2_9",
        unitTitle = "News and media",
        questionText = "9. A person who anchors a structured news broadcast or introduces segments on television is a _____.",
        optionA = "presenter",
        optionB = "listener",
        optionC = "viewer",
        optionD = "paparazzi",
        correctOption = "A",
        explanation = "Haber bültenini ekranda sunan spiker / sunucu: 'presenter'.",
        illustrationEmoji = "🎙️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q2_10",
        unitTitle = "News and media",
        questionText = "10. Printed publications like brochures, periodicals, and newspapers belong to the category of _____.",
        optionA = "print media",
        optionB = "commercial",
        optionC = "radio station",
        optionD = "broadcast",
        correctOption = "A",
        explanation = "Gazete, dergi ve broşür gibi kâğıda basılan kitle iletişim araçları: 'print media' (basılı medya).",
        illustrationEmoji = "📰"
    )
)

val b1Topic13TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1_t13_q3_1",
        unitTitle = "News and media",
        questionText = "1. _____ gathered outside the actor's house, waiting to take pictures.",
        optionA = "Audience",
        optionB = "Sports reporters",
        optionC = "Broadcast",
        optionD = "Paparazzi",
        correctOption = "D",
        explanation = "Ünlülerin fotoğrafını çekmek için kapıda bekleyen magazin fotoğrafçıları: 'Paparazzi'.",
        illustrationEmoji = "📸"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q3_2",
        unitTitle = "News and media",
        questionText = "2. Everyone knew about the earthquake, as it was _____ news.",
        optionA = "journalist",
        optionB = "front-page",
        optionC = "article",
        optionD = "reporter",
        correctOption = "B",
        explanation = "Gazetelerin birinci sayfasına çıkan çok önemli haber: 'front-page news'.",
        illustrationEmoji = "📄"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q3_3",
        unitTitle = "News and media",
        questionText = "3. We watched a funny _____ advertising a new brand of cereal.",
        optionA = "blog post",
        optionB = "article",
        optionC = "commercial",
        optionD = "headline",
        correctOption = "C",
        explanation = "Televizyonda yayınlanan mısır gevreği reklam filmi: 'commercial'.",
        illustrationEmoji = "📺"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q3_4",
        unitTitle = "News and media",
        questionText = "4. The show's _____ is made up of young people, most of whom are under 30.",
        optionA = "audience",
        optionB = "advertisement",
        optionC = "host",
        optionD = "newspaper",
        correctOption = "A",
        explanation = "Şovun izleyici / takipçi kitlesi: 'audience'.",
        illustrationEmoji = "👥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q3_5",
        unitTitle = "News and media",
        questionText = "5. He's a well-known _____ who writes articles for a national newspaper.",
        optionA = "paparazzi",
        optionB = "journalist",
        optionC = "cameraman",
        optionD = "viewer",
        correctOption = "B",
        explanation = "Ulusal bir gazetede makaleler yazan tanınmış kişi: 'journalist' (gazeteci).",
        illustrationEmoji = "🖊️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q3_6",
        unitTitle = "News and media",
        questionText = "6. I read an interesting _____ in a magazine the other day.",
        optionA = "blog post",
        optionB = "paper",
        optionC = "article",
        optionD = "tabloid",
        correctOption = "C",
        explanation = "Dergide yayımlanan ilginç bir yazı / makale: 'article'.",
        illustrationEmoji = "✍️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q3_7",
        unitTitle = "News and media",
        questionText = "7. Robin writes for a popular national _____.",
        optionA = "commercial",
        optionB = "article",
        optionC = "paparazzi",
        optionD = "newspaper",
        correctOption = "D",
        explanation = "Popüler bir ulusal gazete için yazmak: 'writes for a popular national newspaper'.",
        illustrationEmoji = "🗞️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q3_8",
        unitTitle = "News and media",
        questionText = "8. I've always been a reader, and I definitely prefer _____ to radio and television.",
        optionA = "paparazzi",
        optionB = "print media",
        optionC = "broadcast",
        optionD = "headlines",
        correctOption = "B",
        explanation = "Radyo ve televizyona kıyasla gazete ve dergi gibi basılı yayınları tercih etmek: 'print media'.",
        illustrationEmoji = "📰"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q3_9",
        unitTitle = "News and media",
        questionText = "9. I watch that _____ every week. The acting is superb.",
        optionA = "programme",
        optionB = "tabloid",
        optionC = "blog post",
        optionD = "article",
        correctOption = "A",
        explanation = "Her hafta ekranda izlenen dizi / televizyon programı: 'programme'.",
        illustrationEmoji = "🎬"
    ),
    Grade8TestQuestion(
        id = "cefr_b1_t13_q3_10",
        unitTitle = "News and media",
        questionText = "10. She bought the car after seeing a cool _____ in the newspaper.",
        optionA = "ad",
        optionB = "commercial",
        optionC = "headline",
        optionD = "broadcast",
        correctOption = "A",
        explanation = "Gazetede yer alan satılık araba ilanı / reklamı: 'ad' (advertisement).",
        illustrationEmoji = "🛍️"
    )
)
