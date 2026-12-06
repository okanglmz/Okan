package com.example.data.cefr

import com.example.data.model.BlankFillItem
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.InlineChoiceItem

// ============================================================================
// B1+ Topic 5: Types of crime and offenders
// ============================================================================

val b1pTopic5BlankFill1WordBank = listOf(
    "arsonist", "assailant", "burglar", "cybercrime", "fraud",
    "kidnapper", "mugger", "murderer", "robbery", "vandalism"
)

val b1pTopic5BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t05_bf1_1",
        label = "1.",
        beforeBlank = "The masked ",
        afterBlank = " jumped out from behind a dumpster, threatened the tourist with a knife, and grabbed his wallet.",
        correctAnswer = "mugger",
        hintTr = "sokakta gaspçı / kapkaççı",
        emoji = "🌃"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf1_2",
        label = "2.",
        beforeBlank = "Forensic investigators confirmed the fire was deliberate and launched a hunt for the dangerous ",
        afterBlank = ".",
        correctAnswer = "arsonist",
        hintTr = "kundakçı",
        emoji = "🔥"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf1_3",
        label = "3.",
        beforeBlank = "The company director was arrested after auditors uncovered a ten-million-pound investment ",
        afterBlank = ".",
        correctAnswer = "fraud",
        hintTr = "dolandırıcılık",
        emoji = "💳"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf1_4",
        label = "4.",
        beforeBlank = "A brazen daylight ",
        afterBlank = " took place when armed men entered the central post office.",
        correctAnswer = "robbery",
        hintTr = "silahlı mekân soygunu",
        emoji = "🏦"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf1_5",
        label = "5.",
        beforeBlank = "The police caught the house ",
        afterBlank = " climbing out of a ground-floor kitchen window with stolen silverware.",
        correctAnswer = "burglar",
        hintTr = "ev hırsızı",
        emoji = "🦹"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf1_6",
        label = "6.",
        beforeBlank = "Local shop owners complained about rampant youth ",
        afterBlank = " after three storefront windows were smashed.",
        correctAnswer = "vandalism",
        hintTr = "mala zarar verme / kamu malı tahribatı",
        emoji = "🏚️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf1_7",
        label = "7.",
        beforeBlank = "The ruthless ",
        afterBlank = " demanded two million euros before he would release the hostage safely.",
        correctAnswer = "kidnapper",
        hintTr = "adam kaçıran / fidyeci",
        emoji = "🚐"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf1_8",
        label = "8.",
        beforeBlank = "Detectives finally captured the cold-blooded ",
        afterBlank = " who had committed three homicides.",
        correctAnswer = "murderer",
        hintTr = "katil / kasten adam öldüren",
        emoji = "🔪"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf1_9",
        label = "9.",
        beforeBlank = "Phishing emails targeting elderly citizens for banking passwords represent an alarming rise in ",
        afterBlank = ".",
        correctAnswer = "cybercrime",
        hintTr = "siber suç / bilişim suçu",
        emoji = "💻"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf1_10",
        label = "10.",
        beforeBlank = "The wounded victim identified her violent ",
        afterBlank = " during a police identity parade.",
        correctAnswer = "assailant",
        hintTr = "fiziksel saldırgan",
        emoji = "👊"
    )
)

val b1pTopic5BlankFill2WordBank = listOf(
    "drug trafficking", "embezzler", "extortion", "forger", "hacker",
    "harassment", "manslaughter", "shoplifting", "smugglers", "terrorists"
)

val b1pTopic5BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t05_bf2_1",
        label = "1.",
        beforeBlank = "The corrupt bank clerk was exposed as an ",
        afterBlank = " who had stolen hundreds of thousands from trust accounts.",
        correctAnswer = "embezzler",
        hintTr = "zimmetçi / zimmete para geçiren",
        emoji = "💼"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf2_2",
        label = "2.",
        beforeBlank = "Customs officers arrested two international ",
        afterBlank = " attempting to cross the checkpoint with rare animal skins.",
        correctAnswer = "smugglers",
        hintTr = "kaçakçılar",
        emoji = "🚢"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf2_3",
        label = "3.",
        beforeBlank = "He was charged with vehicular ",
        afterBlank = " after driving down the wrong side of the road and crashing into a taxi.",
        correctAnswer = "manslaughter",
        hintTr = "kasıtsız / taksirle adam öldürme",
        emoji = "🚗"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf2_4",
        label = "4.",
        beforeBlank = "Security guards in clothing retail stores are specially trained to spot customer ",
        afterBlank = " techniques.",
        correctAnswer = "shoplifting",
        hintTr = "mağaza hırsızlığı",
        emoji = "🛍️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf2_5",
        label = "5.",
        beforeBlank = "An anonymous ",
        afterBlank = " broke into the hospital database and locked all patient records with encryption.",
        correctAnswer = "hacker",
        hintTr = "bilgisayar korsanı",
        emoji = "👨‍💻"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf2_6",
        label = "6.",
        beforeBlank = "The gang operated a sophisticated ",
        afterBlank = " ring delivering prohibited narcotics to European ports.",
        correctAnswer = "drug trafficking",
        hintTr = "uyuşturucu kaçakçılığı / ticareti",
        emoji = "📦"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf2_7",
        label = "7.",
        beforeBlank = "The art museum discovered that the Renaissance masterpiece on display was merely an ingenious fake produced by a master ",
        afterBlank = ".",
        correctAnswer = "forger",
        hintTr = "sahtekâr / taklitçi",
        emoji = "📝"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf2_8",
        label = "8.",
        beforeBlank = "The restaurant owner refused to surrender to weekly gang ",
        afterBlank = " and contacted the police.",
        correctAnswer = "extortion",
        hintTr = "şantaj / haraç kesme",
        emoji = "💰"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf2_9",
        label = "9.",
        beforeBlank = "The office employee filed an official complaint citing persistent verbal ",
        afterBlank = " by her department manager.",
        correctAnswer = "harassment",
        hintTr = "taciz / bezdirme",
        emoji = "📵"
    ),
    BlankFillItem(
        id = "cefr_b1p_t05_bf2_10",
        label = "10.",
        beforeBlank = "Armed counter-strike units neutralised the ",
        afterBlank = " before they could execute their coordinated attack.",
        correctAnswer = "terrorists",
        hintTr = "teröristler",
        emoji = "💣"
    )
)

val b1pTopic5InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "1. A masked ",
        optionA = "robber",
        optionB = "shoplifter",
        correctOption = "robber",
        suffix = " forced the cashier at gunpoint to hand over the bank's cash reserves.",
        emoji = "🏦",
        promptHint = "Banka veznedarını silah zoruyla soyan soyguncu: 'robber'."
    ),
    InlineChoiceItem(
        prefix = "2. The homeowner woke up in the middle of the night when an intruder committed a ",
        optionA = "burglary",
        optionB = "vandalism",
        correctOption = "burglary",
        suffix = ".",
        emoji = "🦹",
        promptHint = "Eve gizlice girip hırsızlık yapılması: 'burglary'."
    ),
    InlineChoiceItem(
        prefix = "3. He was sentenced to life imprisonment after being found guilty of premeditated ",
        optionA = "murder",
        optionB = "shoplifting",
        correctOption = "murder",
        suffix = ".",
        emoji = "🔪",
        promptHint = "Planlanarak işlenen kasten öldürme suçu: 'premeditated murder'."
    ),
    InlineChoiceItem(
        prefix = "4. The gang demanded a three-million-dollar ransom after the billionaire's daughter was victim of a ",
        optionA = "kidnapping",
        optionB = "harassment",
        correctOption = "kidnapping",
        suffix = ".",
        emoji = "🚐",
        promptHint = "Fidye için birini zorla kaçırma suçu: 'kidnapping'."
    ),
    InlineChoiceItem(
        prefix = "5. An unknown ",
        optionA = "arsonist",
        optionB = "smuggler",
        correctOption = "arsonist",
        suffix = " deliberately poured petrol over the wooden warehouse and ignited it.",
        emoji = "🔥",
        promptHint = "Depoyu kasten ateşe veren kundakçı: 'arsonist'."
    ),
    InlineChoiceItem(
        prefix = "6. Teenagers engaged in mindless ",
        optionA = "vandalism",
        optionB = "forgery",
        correctOption = "vandalism",
        suffix = " by spray-painting offensive graffiti across marble statues.",
        emoji = "🏚️",
        promptHint = "Mermer heykellere ve kamu malına zarar verme: 'vandalism'."
    ),
    InlineChoiceItem(
        prefix = "7. Security cameras spotted the teenage ",
        optionA = "shoplifter",
        optionB = "arsonist",
        correctOption = "shoplifter",
        suffix = " slipping expensive perfumes into her leather coat.",
        emoji = "🛍️",
        promptHint = "Mağazadan gizlice ürün çalan dükkân faresi: 'shoplifter'."
    ),
    InlineChoiceItem(
        prefix = "8. He lost his entire life savings after falling prey to an online investment ",
        optionA = "fraud",
        optionB = "mugging",
        correctOption = "fraud",
        suffix = ".",
        emoji = "💳",
        promptHint = "Yalan ve hileyle para sızdıran sahte yatırım dolandırıcılığı: 'fraud'."
    ),
    InlineChoiceItem(
        prefix = "9. Customs border agents intercepted five suitcases packed with illegal cocaine during a major ",
        optionA = "drug trafficking",
        optionB = "manslaughter",
        correctOption = "drug trafficking",
        suffix = " bust.",
        emoji = "📦",
        promptHint = "Sınırdan yasa dışı uyuşturucu taşıma ve kaçakçılığı: 'drug trafficking'."
    ),
    InlineChoiceItem(
        prefix = "10. A pedestrian was ambushed and injured during a violent ",
        optionA = "mugging",
        optionB = "embezzlement",
        correctOption = "mugging",
        suffix = " in a dark alley last night.",
        emoji = "🌃",
        promptHint = "Sokakta saldırıya uğrayıp cüzdanı gasp edilmek: 'mugging'."
    )
)

val b1pTopic5InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "1. The accountant spent five years secretly transferring company client funds into his private account in a clear case of ",
        optionA = "embezzlement",
        optionB = "burglary",
        correctOption = "embezzlement",
        suffix = ".",
        emoji = "💼",
        promptHint = "Emanet edilen şirket parasını zimmete geçirme suçu: 'embezzlement'."
    ),
    InlineChoiceItem(
        prefix = "2. An expert ",
        optionA = "forger",
        optionB = "vandal",
        correctOption = "forger",
        suffix = " manufactured identical hundred-dollar banknotes and counterfeit passports.",
        emoji = "📝",
        promptHint = "Sahte para ve sahte pasaport basan sahtekâr: 'forger'."
    ),
    InlineChoiceItem(
        prefix = "3. A sophisticated ",
        optionA = "hacker",
        optionB = "mugger",
        correctOption = "hacker",
        suffix = " bypassed government firewalls to leak sensitive national security files.",
        emoji = "👨‍💻",
        promptHint = "Güvenlik duvarlarını aşıp gizli dosyaları sızdıran bilgisayar korsanı: 'hacker'."
    ),
    InlineChoiceItem(
        prefix = "4. Continuous threatening emails and unwanted phone calls caused the victim to report her ex-partner for ",
        optionA = "harassment",
        optionB = "forgery",
        correctOption = "harassment",
        suffix = ".",
        emoji = "📵",
        promptHint = "Sürekli rahatsız etme, korkutma ve ısrarlı takip: 'harassment'."
    ),
    InlineChoiceItem(
        prefix = "5. Border guards arrested the international ",
        optionA = "smuggler",
        optionB = "shoplifter",
        correctOption = "smuggler",
        suffix = " attempting to cross the river with undeclared gold.",
        emoji = "🚢",
        promptHint = "Gümrüksüz altın kaçıran sınır kaçakçısı: 'smuggler'."
    ),
    InlineChoiceItem(
        prefix = "6. The gang boss was charged with ",
        optionA = "extortion",
        optionB = "arson",
        correctOption = "extortion",
        suffix = " after threatening to burn down the bakery unless the owner paid monthly protection money.",
        emoji = "💰",
        promptHint = "Tehditle haraç kesme / şantaj: 'extortion'."
    ),
    InlineChoiceItem(
        prefix = "7. The speeding driver was convicted of vehicular ",
        optionA = "manslaughter",
        optionB = "murder",
        correctOption = "manslaughter",
        suffix = " because he killed the cyclist without prior intention.",
        emoji = "🚗",
        promptHint = "Önceden plan veya kasıt olmaksızın taksirle ölüme yol açma: 'manslaughter'."
    ),
    InlineChoiceItem(
        prefix = "8. The violent political movement used bombings and public panic to spread ",
        optionA = "terrorism",
        optionB = "vandalism",
        correctOption = "terrorism",
        suffix = ".",
        emoji = "💣",
        promptHint = "Korku salmak için şiddet kullanan terör eylemleri: 'terrorism'."
    ),
    InlineChoiceItem(
        prefix = "9. The forensic team identified the aggressive ",
        optionA = "assailant",
        optionB = "forger",
        correctOption = "assailant",
        suffix = " who had physically punched the store clerk.",
        emoji = "👊",
        promptHint = "Mağaza görevlisine yumruk atan fiziksel saldırgan: 'assailant'."
    ),
    InlineChoiceItem(
        prefix = "10. Phishing scams, data theft, and ransomware attacks are rapidly growing forms of modern ",
        optionA = "cybercrime",
        optionB = "smuggling",
        correctOption = "cybercrime",
        suffix = ".",
        emoji = "💻",
        promptHint = "İnternet ve bilgisayarlar üzerinden işlenen siber suç: 'cybercrime'."
    )
)

val b1pTopic5TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q1_1",
        unitTitle = "Types of crime and offenders",
        questionText = "1. Illegally breaking into a domestic residence or commercial structure to steal property is ______.",
        optionA = "burglary",
        optionB = "shoplifting",
        optionC = "mugging",
        optionD = "assault",
        correctOption = "A",
        explanation = "Bir konut veya binaya izinsiz girerek hırsızlık yapma suçu: 'burglary'.",
        illustrationEmoji = "🦹"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q1_2",
        unitTitle = "Types of crime and offenders",
        questionText = "2. Stealing valuables directly from a person on a public street through physical intimidation or violence is a ______.",
        optionA = "mugging",
        optionB = "embezzlement",
        optionC = "forgery",
        optionD = "hacking",
        correctOption = "A",
        explanation = "Sokakta bir kişiye saldırarak veya tehdit ederek eşyalarını çalma (gasp/kapkaç): 'mugging'.",
        illustrationEmoji = "🌃"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q1_3",
        unitTitle = "Types of crime and offenders",
        questionText = "3. The crime of deliberately and maliciously setting fire to properties, vehicles, or buildings is ______.",
        optionA = "arson",
        optionB = "vandalism",
        optionC = "fraud",
        optionD = "burglary",
        correctOption = "A",
        explanation = "Binaları, araçları veya arazileri kasten ateşe verme suçu: 'arson' (kundakçılık).",
        illustrationEmoji = "🔥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q1_4",
        unitTitle = "Types of crime and offenders",
        questionText = "4. A criminal who unlawfully captures an individual and holds them captive until a ransom sum is paid is a ______.",
        optionA = "kidnapper",
        optionB = "burglar",
        optionC = "shoplifter",
        optionD = "vandal",
        correctOption = "A",
        explanation = "Fidye almak amacıyla bir insanı zorla kaçırıp alıkoyan suçlu: 'kidnapper'.",
        illustrationEmoji = "🚐"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q1_5",
        unitTitle = "Types of crime and offenders",
        questionText = "5. Deceiving individuals or institutions through deceptive trickery and dishonest schemes to extract money is ______.",
        optionA = "fraud",
        optionB = "assault",
        optionC = "manslaughter",
        optionD = "vandalism",
        correctOption = "A",
        explanation = "Hile, sahtekârlık veya aldatıcı yöntemlerle başkalarının parasını alma: 'fraud' (dolandırıcılık).",
        illustrationEmoji = "💳"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q1_6",
        unitTitle = "Types of crime and offenders",
        questionText = "6. The intentional and premeditated taking of another human being's life is classified legally as ______.",
        optionA = "murder",
        optionB = "manslaughter",
        optionC = "assault",
        optionD = "harassment",
        correctOption = "A",
        explanation = "Bir kimsenin canına kasten ve tasarlayarak kıyma eylemi: 'murder' (cinayet).",
        illustrationEmoji = "🔪"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q1_7",
        unitTitle = "Types of crime and offenders",
        questionText = "7. A thief who steals small consumer items and clothing from retail shop shelves while pretending to browse is a ______.",
        optionA = "shoplifter",
        optionB = "burglar",
        optionC = "robber",
        optionD = "mugger",
        correctOption = "A",
        explanation = "Mağazadan müşteri gibi davranarak gizlice ürün çalan kişi: 'shoplifter'.",
        illustrationEmoji = "🛍️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q1_8",
        unitTitle = "Types of crime and offenders",
        questionText = "8. Wilfully destroying, defacing, or smashing public amenities, bus shelters, or street monuments is ______.",
        optionA = "vandalism",
        optionB = "forgery",
        optionC = "extortion",
        optionD = "fraud",
        correctOption = "A",
        explanation = "Kamu veya özel mülkü bilerek tahrip etme, kırma ya da boyama eylemi: 'vandalism'.",
        illustrationEmoji = "🏚️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q1_9",
        unitTitle = "Types of crime and offenders",
        questionText = "9. Unlawful transportation and distribution of prohibited narcotic substances across borders is ______.",
        optionA = "drug trafficking",
        optionB = "embezzlement",
        optionC = "harassment",
        optionD = "hacking",
        correctOption = "A",
        explanation = "Yasa dışı uyuşturucu maddelerin üretimi, nakliyesi ve sınır ötesi ticareti: 'drug trafficking'.",
        illustrationEmoji = "📦"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q1_10",
        unitTitle = "Types of crime and offenders",
        questionText = "10. The physical act of striking or using violent bodily force against an individual is an ______.",
        optionA = "assault",
        optionB = "arson",
        optionC = "forgery",
        optionD = "embezzlement",
        correctOption = "A",
        explanation = "Bir kişiye karşı fiziksel şiddet uygulama veya darp etme eylemi: 'assault'.",
        illustrationEmoji = "👊"
    )
)

val b1pTopic5TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q2_1",
        unitTitle = "Types of crime and offenders",
        questionText = "1. Unlawfully taking another person's life unintentionally, such as through extreme recklessness, is classified as ______.",
        optionA = "manslaughter",
        optionB = "murder",
        optionC = "assault",
        optionD = "kidnapping",
        correctOption = "A",
        explanation = "Kasıt veya önceden tasarlama olmaksızın, ihmal sonucu birinin ölümüne neden olma: 'manslaughter'.",
        illustrationEmoji = "🚗"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q2_2",
        unitTitle = "Types of crime and offenders",
        questionText = "2. A person who illicitly copies signatures, legal contracts, paintings, or paper banknotes to deceive is a ______.",
        optionA = "forger",
        optionB = "hacker",
        optionC = "smuggler",
        optionD = "mugger",
        correctOption = "A",
        explanation = "Resmi evrak, imza veya para taklit eden sahtekâr: 'forger'.",
        illustrationEmoji = "📝"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q2_3",
        unitTitle = "Types of crime and offenders",
        questionText = "3. Misappropriating and siphoning corporate or public financial funds placed under your official fiduciary care is ______.",
        optionA = "embezzlement",
        optionB = "extortion",
        optionC = "robbery",
        optionD = "burglary",
        correctOption = "A",
        explanation = "Kendisine güvenilerek teslim edilmiş fonları gizlice şahsi hesabına geçirme: 'embezzlement'.",
        illustrationEmoji = "💼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q2_4",
        unitTitle = "Types of crime and offenders",
        questionText = "4. Coercing an individual or business into handing over money by threatening violence or exposure is ______.",
        optionA = "extortion",
        optionB = "vandalism",
        optionC = "shoplifting",
        optionD = "manslaughter",
        correctOption = "A",
        explanation = "Tehdit, şantaj veya baskı yoluyla para sızdırma suçu: 'extortion'.",
        illustrationEmoji = "💰"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q2_5",
        unitTitle = "Types of crime and offenders",
        questionText = "5. Breaching protected digital databases, networks, or computing mainframes without authorization is ______.",
        optionA = "hacking",
        optionB = "forgery",
        optionC = "smuggling",
        optionD = "arson",
        correctOption = "A",
        explanation = "Yetkisiz şekilde bilgisayar sistemlerine sızma eylemi: 'hacking'.",
        illustrationEmoji = "👨‍💻"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q2_6",
        unitTitle = "Types of crime and offenders",
        questionText = "6. Conducting persistent offensive actions, menacing comments, or stalking that inflicts distress on another is ______.",
        optionA = "harassment",
        optionB = "assault",
        optionC = "burglary",
        optionD = "robbery",
        correctOption = "A",
        explanation = "Israrlı rahatsız etme, huzursuzluk verme ve taciz suçu: 'harassment'.",
        illustrationEmoji = "📵"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q2_7",
        unitTitle = "Types of crime and offenders",
        questionText = "7. Illegally transporting restricted merchandise, weapons, or contraband across sovereign borders without customs duty is ______.",
        optionA = "smuggling",
        optionB = "shoplifting",
        optionC = "fraud",
        optionD = "vandalism",
        correctOption = "A",
        explanation = "Gümrükten kaçırarak yasa dışı mal ve eşya sokma eylemi: 'smuggling'.",
        illustrationEmoji = "🚢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q2_8",
        unitTitle = "Types of crime and offenders",
        questionText = "8. The unlawful utilization of extreme violence and intimidation against civilian populations to advance ideological fear is ______.",
        optionA = "terrorism",
        optionB = "cybercrime",
        optionC = "embezzlement",
        optionD = "extortion",
        correctOption = "A",
        explanation = "Siyasi veya ideolojik hedefler doğrultusunda korku ve panik yaymak için şiddet uygulama: 'terrorism'.",
        illustrationEmoji = "💣"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q2_9",
        unitTitle = "Types of crime and offenders",
        questionText = "9. An offender who carries out crimes utilizing digital devices, servers, and internet infrastructure is a ______.",
        optionA = "cybercriminal",
        optionB = "robber",
        optionC = "shoplifter",
        optionD = "burglar",
        correctOption = "A",
        explanation = "İnternet ve bilgisayar ağlarını kullanarak suç işleyen fail: 'cybercriminal'.",
        illustrationEmoji = "💻"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q2_10",
        unitTitle = "Types of crime and offenders",
        questionText = "10. A perpetrator who attacks a bank, jewellery boutique, or armored truck employing armed threats is a ______.",
        optionA = "robber",
        optionB = "shoplifter",
        optionC = "hacker",
        optionD = "vandal",
        correctOption = "A",
        explanation = "Silah veya tehdit kullanarak banka veya dükkân soyan kimse: 'robber'.",
        illustrationEmoji = "🏦"
    )
)

val b1pTopic5TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q3_1",
        unitTitle = "Types of crime and offenders",
        questionText = "1. The armed bank intruder who demanded vault keys at gunpoint is a ______.",
        optionA = "shoplifter",
        optionB = "robber",
        optionC = "forger",
        optionD = "smuggler",
        correctOption = "B",
        explanation = "Silah zoruyla bankayı basıp soyan kişi 'robber' olarak adlandırılır.",
        illustrationEmoji = "🏦"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q3_2",
        unitTitle = "Types of crime and offenders",
        questionText = "2. Burning down an insured warehouse to collect fraudulent insurance money is classified as ______.",
        optionA = "arson",
        optionB = "mugging",
        optionC = "assault",
        optionD = "manslaughter",
        correctOption = "A",
        explanation = "Bir yapıyı kasten ateşe verip kundaklamak: 'arson'.",
        illustrationEmoji = "🔥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q3_3",
        unitTitle = "Types of crime and offenders",
        questionText = "3. The IT consultant who secretly gained unauthorized access into rival company mainframes committed ______.",
        optionA = "burglary",
        optionB = "kidnapping",
        optionC = "hacking",
        optionD = "vandalism",
        correctOption = "C",
        explanation = "Sistemlere izinsiz ve gizlice sızma suçu: 'hacking'.",
        illustrationEmoji = "👨‍💻"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q3_4",
        unitTitle = "Types of crime and offenders",
        questionText = "4. The financial controller who routed municipal tax revenue into an overseas shell company committed ______.",
        optionA = "embezzlement",
        optionB = "mugging",
        optionC = "manslaughter",
        optionD = "harassment",
        correctOption = "A",
        explanation = "Görevi gereği emanet edilen kamu veya şirket parasını çalmak: 'embezzlement'.",
        illustrationEmoji = "💼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q3_5",
        unitTitle = "Types of crime and offenders",
        questionText = "5. Spraying offensive slogans across historic monuments is an act of ______.",
        optionA = "vandalism",
        optionB = "fraud",
        optionC = "extortion",
        optionD = "smuggling",
        correctOption = "A",
        explanation = "Tarihi eserlere veya kamu mallarına kasten zarar verme eylemi: 'vandalism'.",
        illustrationEmoji = "🏚️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q3_6",
        unitTitle = "Types of crime and offenders",
        questionText = "6. A tourist whose wallet and watch were snatched at knifepoint in a secluded park was a victim of a ______.",
        optionA = "burglary",
        optionB = "mugging",
        optionC = "shoplifting",
        optionD = "embezzlement",
        correctOption = "B",
        explanation = "Tenhada bıçak zoruyla sokak ortasında soyulma/gasp: 'mugging'.",
        illustrationEmoji = "🌃"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q3_7",
        unitTitle = "Types of crime and offenders",
        questionText = "7. Because the driver did not intend to strike the pedestrian during the blizzard, he was charged with ______ rather than murder.",
        optionA = "manslaughter",
        optionB = "assault",
        optionC = "fraud",
        optionD = "extortion",
        correctOption = "A",
        explanation = "Kasıt olmaksızın kazayla ölüme sebebiyet vermek: 'manslaughter'.",
        illustrationEmoji = "🚗"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q3_8",
        unitTitle = "Types of crime and offenders",
        questionText = "8. Gang members who demand weekly cash payments from shopkeepers under threat of property damage are guilty of ______.",
        optionA = "extortion",
        optionB = "forgery",
        optionC = "shoplifting",
        optionD = "vandalism",
        correctOption = "A",
        explanation = "Tehditle zorla para ve haraç toplamak: 'extortion'.",
        illustrationEmoji = "💰"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q3_9",
        unitTitle = "Types of crime and offenders",
        questionText = "9. Intercepting shipping containers filled with illegal narcotics at an international seaport is a major victory against ______.",
        optionA = "drug trafficking",
        optionB = "hacking",
        optionC = "harassment",
        optionD = "burglary",
        correctOption = "A",
        explanation = "Limanlarda tonlarca yasa dışı uyuşturucunun yakalanması: 'drug trafficking'.",
        illustrationEmoji = "📦"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t05_q3_10",
        unitTitle = "Types of crime and offenders",
        questionText = "10. The criminal who created deceptive fake university diplomas and counterfeit government seals is a master ______.",
        optionA = "forger",
        optionB = "kidnapper",
        optionC = "mugger",
        optionD = "arsonist",
        correctOption = "A",
        explanation = "Sahte diploma ve resmi mühür taklit eden sahtekâr kimse: 'forger'.",
        illustrationEmoji = "📝"
    )
)

// ============================================================================
// B1+ Topic 6: Clothes
// ============================================================================

val b1pTopic6BlankFill1WordBank = listOf(
    "checked", "denim", "fits", "fold", "formal",
    "leather", "plain", "put on", "striped", "suits"
)

val b1pTopic6BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t06_bf1_1",
        label = "1.",
        beforeBlank = "She wore a sailor-style T-shirt with crisp blue and white ",
        afterBlank = " lines.",
        correctAnswer = "striped",
        hintTr = "çizgili desen",
        emoji = "🦓"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf1_2",
        label = "2.",
        beforeBlank = "He bought a heavy blue ",
        afterBlank = " jacket to wear over his casual hoodies.",
        correctAnswer = "denim",
        hintTr = "kot kumaşı / kot",
        emoji = "👖"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf1_3",
        label = "3.",
        beforeBlank = "You should ",
        afterBlank = " your woollen sweaters flat instead of putting them on hangers.",
        correctAnswer = "fold",
        hintTr = "katlamak",
        emoji = "📦"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf1_4",
        label = "4.",
        beforeBlank = "The ambassador wore a dark three-piece suit for the ",
        afterBlank = " diplomatic banquet.",
        correctAnswer = "formal",
        hintTr = "resmî / resmi kıyafet",
        emoji = "👔"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf1_5",
        label = "5.",
        beforeBlank = "That emerald green blazer really ",
        afterBlank = " your skin tone and hair color.",
        correctAnswer = "suits",
        hintTr = "yakışmak",
        emoji = "💎"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf1_6",
        label = "6.",
        beforeBlank = "He ordered a size medium jacket and was pleased that it ",
        afterBlank = " him perfectly.",
        correctAnswer = "fits",
        hintTr = "tam gelmek / bedeni uymak",
        emoji = "📏"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf1_7",
        label = "7.",
        beforeBlank = "She chose a simple ",
        afterBlank = " beige dress with no prints or embroidery.",
        correctAnswer = "plain",
        hintTr = "sade / desensiz",
        emoji = "⚪"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf1_8",
        label = "8.",
        beforeBlank = "He slipped on a pair of brown ",
        afterBlank = " boots that are durable against rain.",
        correctAnswer = "leather",
        hintTr = "deri",
        emoji = "👢"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf1_9",
        label = "9.",
        beforeBlank = "The lumberjack wore a warm red and black ",
        afterBlank = " flannel shirt in the woods.",
        correctAnswer = "checked",
        hintTr = "ekoseli / kareli",
        emoji = "🏁"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf1_10",
        label = "10.",
        beforeBlank = "Always ",
        afterBlank = " a warm woollen hat and gloves before stepping outside into sub-zero weather.",
        correctAnswer = "put on",
        hintTr = "giymek / takmak",
        emoji = "🧤"
    )
)

val b1pTopic6BlankFill2WordBank = listOf(
    "button up", "cotton", "dress down", "iron", "linen",
    "match", "take off", "try on", "tuck in", "zip up"
)

val b1pTopic6BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t06_bf2_1",
        label = "1.",
        beforeBlank = "Hotels often provide crisp white ",
        afterBlank = " sheets that feel cool and breathable to sleep on.",
        correctAnswer = "cotton",
        hintTr = "pamuk / pamuklu",
        emoji = "🌱"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf2_2",
        label = "2.",
        beforeBlank = "During humid summer months, wearing loose ",
        afterBlank = " trousers helps keep you ventilated.",
        correctAnswer = "linen",
        hintTr = "keten kumaş",
        emoji = "🌾"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf2_3",
        label = "3.",
        beforeBlank = "Before paying at the cash desk, go into the cabin to ",
        afterBlank = " the trousers.",
        correctAnswer = "try on",
        hintTr = "üstünde denemek",
        emoji = "🪞"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf2_4",
        label = "4.",
        beforeBlank = "Remember to ",
        afterBlank = " your shoes at the entrance before walking on the carpet.",
        correctAnswer = "take off",
        hintTr = "çıkarmak (ayakkabı/giysi)",
        emoji = "👞"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf2_5",
        label = "5.",
        beforeBlank = "I need to ",
        afterBlank = " my wrinkled cotton shirt before the client presentation starts.",
        correctAnswer = "iron",
        hintTr = "ütülemek",
        emoji = "💨"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf2_6",
        label = "6.",
        beforeBlank = "Does this brown leather belt ",
        afterBlank = " these dress shoes?",
        correctAnswer = "match",
        hintTr = "uymak / uyumlu olmak",
        emoji = "🎨"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf2_7",
        label = "7.",
        beforeBlank = "On hot summer afternoons, workers are allowed to ",
        afterBlank = " and wear open-collar shirts.",
        correctAnswer = "dress down",
        hintTr = "rahat / spor giyinmek",
        emoji = "👟"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf2_8",
        label = "8.",
        beforeBlank = "He was shivering, so he hurried to ",
        afterBlank = " his collared overcoat to the very top button.",
        correctAnswer = "button up",
        hintTr = "düğmelerini iliklemek",
        emoji = "🔘"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf2_9",
        label = "9.",
        beforeBlank = "Make sure you ",
        afterBlank = " your heavy coat securely to keep the freezing wind out.",
        correctAnswer = "zip up",
        hintTr = "fermuarını çekmek",
        emoji = "🤐"
    ),
    BlankFillItem(
        id = "cefr_b1p_t06_bf2_10",
        label = "10.",
        beforeBlank = "School regulations require pupils to ",
        afterBlank = " their white shirts neatly into their skirts or trousers.",
        correctAnswer = "tuck in",
        hintTr = "içine sokmak (gömleği pantolona)",
        emoji = "👔"
    )
)

val b1pTopic6InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "1. We are attending an official embassy reception, so everyone must wear ",
        optionA = "formal",
        optionB = "casual",
        correctOption = "formal",
        suffix = " attire.",
        emoji = "👔",
        promptHint = "Resmi elçilik davetinde giyilen resmi kıyafet: 'formal attire'."
    ),
    InlineChoiceItem(
        prefix = "2. He lost several kilograms on his diet, and now his favorite trousers are quite ",
        optionA = "loose",
        optionB = "tight",
        correctOption = "loose",
        suffix = ".",
        emoji = "🩳",
        promptHint = "Kilo verince pantolonların vücuda bol gelmesi: 'loose'."
    ),
    InlineChoiceItem(
        prefix = "3. She preferred a simple, single-color look, so she wore a completely ",
        optionA = "plain",
        optionB = "checked",
        correctOption = "plain",
        suffix = " white shirt.",
        emoji = "⚪",
        promptHint = "Desensiz, tek renk sade gömlek: 'plain'."
    ),
    InlineChoiceItem(
        prefix = "4. Lightweight and breathable ",
        optionA = "linen",
        optionB = "velvet",
        correctOption = "linen",
        suffix = " shirts are ideal for staying cool during hot summer days.",
        emoji = "🌾",
        promptHint = "Sıcak yaz günlerinde serin tutan hafif keten kumaş: 'linen'."
    ),
    InlineChoiceItem(
        prefix = "5. Motorcyclists often wear tough jackets made of black ",
        optionA = "leather",
        optionB = "silk",
        correctOption = "leather",
        suffix = " for wind protection and durability.",
        emoji = "🏍️",
        promptHint = "Motosikletçilerin rüzgardan korunmak için giydiği dayanıklı deri: 'leather'."
    ),
    InlineChoiceItem(
        prefix = "6. Make sure you ",
        optionA = "put on",
        optionB = "take off",
        correctOption = "put on",
        suffix = " your heavy coat before walking out into the freezing wind.",
        emoji = "🧤",
        promptHint = "Dondurucu soğuğa çıkmadan önce paltoyu giymek: 'put on'."
    ),
    InlineChoiceItem(
        prefix = "7. Before purchasing those boots, you should definitely ",
        optionA = "try on",
        optionB = "fold",
        correctOption = "try on",
        suffix = " them in the fitting room.",
        emoji = "🪞",
        promptHint = "Satın almadan önce deneme kabininde denemek: 'try on'."
    ),
    InlineChoiceItem(
        prefix = "8. That midnight-blue dress really ",
        optionA = "suits",
        optionB = "fits",
        correctOption = "suits",
        suffix = " you; it highlights your eyes beautifully.",
        emoji = "💎",
        promptHint = "Bir kıyafetin renginin veya tarzının kişiye çok yakışması: 'suits you'."
    ),
    InlineChoiceItem(
        prefix = "9. Don't throw your jacket on the sofa; ",
        optionA = "hang",
        optionB = "iron",
        correctOption = "hang",
        suffix = " it up on the hook behind the front door.",
        emoji = "🪝",
        promptHint = "Ceketi askıya veya kancaya asmak: 'hang it up'."
    ),
    InlineChoiceItem(
        prefix = "10. Please ",
        optionA = "tuck in",
        optionB = "unzip",
        correctOption = "tuck in",
        suffix = " your collared shirt into your trousers before walking into the interview.",
        emoji = "👔",
        promptHint = "Gömleğin eteklerini pantolonun içine sokmak: 'tuck in'."
    )
)

val b1pTopic6InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "1. On Fridays, our corporate office allows all employees to ",
        optionA = "dress down",
        optionB = "dress up",
        correctOption = "dress down",
        suffix = " in jeans and polo shirts.",
        emoji = "👟",
        promptHint = "Cuma günleri daha rahat, spor ve günlük giyinmek: 'dress down'."
    ),
    InlineChoiceItem(
        prefix = "2. Skinny jeans with elastic fabric cling close to the legs and feel very ",
        optionA = "tight",
        optionB = "baggy",
        correctOption = "tight",
        suffix = ".",
        emoji = "👖",
        promptHint = "Bacakları sıkıca saran dar kıyafet: 'tight'."
    ),
    InlineChoiceItem(
        prefix = "3. The picnic blanket featured alternating red and white squares in a ",
        optionA = "checked",
        optionB = "striped",
        correctOption = "checked",
        suffix = " pattern.",
        emoji = "🏁",
        promptHint = "Kareli veya ekoseli desen: 'checked pattern'."
    ),
    InlineChoiceItem(
        prefix = "4. The evening gown was tailored from smooth, lustrous, high-grade mulberry ",
        optionA = "silk",
        optionB = "denim",
        correctOption = "silk",
        suffix = ".",
        emoji = "🧣",
        promptHint = "Pürüzsüz ve parlak doğal ipek kumaş: 'silk'."
    ),
    InlineChoiceItem(
        prefix = "5. A thick, warm ",
        optionA = "fleece",
        optionB = "lace",
        correctOption = "fleece",
        suffix = " jacket kept him comfortable around the mountain campsite.",
        emoji = "🐑",
        promptHint = "Dağ kampında sıcak tutan yumuşak polar kumaş: 'fleece jacket'."
    ),
    InlineChoiceItem(
        prefix = "6. These running shoes are size 42, but my feet are 44, so they simply do not ",
        optionA = "fit",
        optionB = "suit",
        correctOption = "fit",
        suffix = " me.",
        emoji = "📏",
        promptHint = "Ayakkabı veya giysinin bedene tam gelmesi / uyması: 'fit'."
    ),
    InlineChoiceItem(
        prefix = "7. Your brown shoes and leather belt ",
        optionA = "match",
        optionB = "fit",
        correctOption = "match",
        suffix = " each other perfectly in color.",
        emoji = "🎨",
        promptHint = "İki aksesuarın renginin veya deseninin birbirine denk düşmesi/uyması: 'match'."
    ),
    InlineChoiceItem(
        prefix = "8. He spent Sunday evening using a steam appliance to ",
        optionA = "iron",
        optionB = "fold",
        correctOption = "iron",
        suffix = " his work shirts.",
        emoji = "💨",
        promptHint = "Gömleklerin kırışıklığını açmak için ütülemek: 'iron'."
    ),
    InlineChoiceItem(
        prefix = "9. Remember to ",
        optionA = "zip up",
        optionB = "unbutton",
        correctOption = "zip up",
        suffix = " your windbreaker right up to your chin to keep out the chilly air.",
        emoji = "🤐",
        promptHint = "Rüzgarlığın fermuarını yukarıya kadar çekmek: 'zip up'."
    ),
    InlineChoiceItem(
        prefix = "10. Traditional Scottish winter coats and blazers are often crafted from heavy ",
        optionA = "tweed",
        optionB = "polyester",
        correctOption = "tweed",
        suffix = ".",
        emoji = "🧥",
        promptHint = "Geleneksel kalın İskoç yünlü tüvit kumaşı: 'tweed'."
    )
)

val b1pTopic6TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q1_1",
        unitTitle = "Clothes",
        questionText = "1. Clothing designed with parallel straight lines running across or along the fabric is ______.",
        optionA = "striped",
        optionB = "plain",
        optionC = "spotted",
        optionD = "checked",
        correctOption = "A",
        explanation = "Kumaş üzerinde paralel çizgilerle yapılan desen: 'striped' (çizgili).",
        illustrationEmoji = "🦓"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q1_2",
        unitTitle = "Clothes",
        questionText = "2. A tough, twill-woven blue cotton textile universally used to manufacture jeans and jackets is ______.",
        optionA = "denim",
        optionB = "velvet",
        optionC = "silk",
        optionD = "lace",
        correctOption = "A",
        explanation = "Kot pantolon ve ceketlerin üretiminde kullanılan dayanıklı kumaş: 'denim' (kot kumaşı).",
        illustrationEmoji = "👖"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q1_3",
        unitTitle = "Clothes",
        questionText = "3. To place an item of clothing onto your body to wear it is to ______ it.",
        optionA = "put on",
        optionB = "take off",
        optionC = "fold",
        optionD = "iron",
        correctOption = "A",
        explanation = "Bir kıyafeti üzerine giymek veya takmak: 'put on'.",
        illustrationEmoji = "🧤"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q1_4",
        unitTitle = "Clothes",
        questionText = "4. When a garment matches your physical body measurements and size perfectly, it ______ you.",
        optionA = "fits",
        optionB = "suits",
        optionC = "matches",
        optionD = "unbuttons",
        correctOption = "A",
        explanation = "Bir kıyafetin bedene tam oturması ve ölçü olarak uygun gelmesi: 'fits you'.",
        illustrationEmoji = "📏"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q1_5",
        unitTitle = "Clothes",
        questionText = "5. Fastening the small circular fasteners on the front of a shirt is to ______ it.",
        optionA = "button up",
        optionB = "unzip",
        optionC = "tuck in",
        optionD = "dress down",
        correctOption = "A",
        explanation = "Gömleğin düğmelerini iliklemek: 'button up'.",
        illustrationEmoji = "🔘"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q1_6",
        unitTitle = "Clothes",
        questionText = "6. A breathable natural fiber harvested from the boll of a plant and used in basic T-shirts is ______.",
        optionA = "cotton",
        optionB = "polyester",
        optionC = "suede",
        optionD = "fur",
        correctOption = "A",
        explanation = "Tişört yapımında yaygın olarak kullanılan nefes alabilir doğal pamuk: 'cotton'.",
        illustrationEmoji = "🌱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q1_7",
        unitTitle = "Clothes",
        questionText = "7. Clothing featuring small circular dots printed across the fabric is ______.",
        optionA = "spotted",
        optionB = "plain",
        optionC = "checked",
        optionD = "striped",
        correctOption = "A",
        explanation = "Kumaş üzerinde benekler ve noktalar bulunan desen: 'spotted' (puantiyeli).",
        illustrationEmoji = "🔴"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q1_8",
        unitTitle = "Clothes",
        questionText = "8. To wear formal or costume clothing for a prestigious celebration or themed party is to ______.",
        optionA = "dress up",
        optionB = "dress down",
        optionC = "tuck in",
        optionD = "fold",
        correctOption = "A",
        explanation = "Özel davetler için çok şık giyinmek ya da kostüm giymek: 'dress up'.",
        illustrationEmoji = "✨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q1_9",
        unitTitle = "Clothes",
        questionText = "9. A delicate, ornamental fabric characterized by openwork patterns and fine threads is ______.",
        optionA = "lace",
        optionB = "denim",
        optionC = "leather",
        optionD = "tweed",
        correctOption = "A",
        explanation = "İnce ipliklerle örülen delikli zarif süsleme kumaşı: 'lace' (dantel).",
        illustrationEmoji = "🧵"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q1_10",
        unitTitle = "Clothes",
        questionText = "10. Garments that are extremely oversized, loose, and hang generously below normal cuts are ______.",
        optionA = "baggy",
        optionB = "tight",
        optionC = "plain",
        optionD = "chic",
        correctOption = "A",
        explanation = "Vücuttan çok daha geniş, bol ve salaş duran giysiler: 'baggy'.",
        illustrationEmoji = "🛹"
    )
)

val b1pTopic6TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q2_1",
        unitTitle = "Clothes",
        questionText = "1. A rich, plush textile with a dense, soft pile that feels velvety and catches the light is ______.",
        optionA = "velvet",
        optionB = "denim",
        optionC = "linen",
        optionD = "polyester",
        correctOption = "A",
        explanation = "Yumuşak, parlak tüylü ve zengin dokulu kumaş: 'velvet' (kadife).",
        illustrationEmoji = "🎭"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q2_2",
        unitTitle = "Clothes",
        questionText = "2. When two clothing items share the exact same shade or harmonize visually together, they ______.",
        optionA = "match",
        optionB = "fit",
        optionC = "iron",
        optionD = "hang",
        correctOption = "A",
        explanation = "İki parçanın renk ve tarz olarak birbiriyle uyumlu olması: 'match'.",
        illustrationEmoji = "🎨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q2_3",
        unitTitle = "Clothes",
        questionText = "3. A type of leather finished with a soft, napped velvety surface often used for shoes is ______.",
        optionA = "suede",
        optionB = "silk",
        optionC = "cotton",
        optionD = "lace",
        correctOption = "A",
        explanation = "Zımparalanmış kadifemsi yumuşak deri türü: 'suede' (süet).",
        illustrationEmoji = "👢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q2_4",
        unitTitle = "Clothes",
        questionText = "4. To press heated metal over washed shirts to remove wrinkles and creases is to ______ them.",
        optionA = "iron",
        optionB = "fold",
        optionC = "zip up",
        optionD = "tuck in",
        correctOption = "A",
        explanation = "Kıyafetlerin kırışıklıklarını sıcak tabanla düzeltmek: 'iron' (ütülemek).",
        illustrationEmoji = "💨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q2_5",
        unitTitle = "Clothes",
        questionText = "5. When an outfit looks aesthetically attractive and flattering on a specific individual, it ______ them.",
        optionA = "suits",
        optionB = "fits",
        optionC = "matches",
        optionD = "unzips",
        correctOption = "A",
        explanation = "Bir kıyafetin birine çok yakışması ve estetik durması: 'suits them'.",
        illustrationEmoji = "💎"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q2_6",
        unitTitle = "Clothes",
        questionText = "6. To pull the slider downward to open a jacket or travel bag closure is to ______ it.",
        optionA = "unzip",
        optionB = "button up",
        optionC = "tuck in",
        optionD = "put on",
        correctOption = "A",
        explanation = "Fermuarı aşağı çekerek açmak: 'unzip'.",
        illustrationEmoji = "🎽"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q2_7",
        unitTitle = "Clothes",
        questionText = "7. A synthetic, wrinkle-resistant textile polymer widely used in sportswear and jackets is ______.",
        optionA = "polyester",
        optionB = "cotton",
        optionC = "linen",
        optionD = "silk",
        correctOption = "A",
        explanation = "Kırışmaya dayanıklı yaygın sentetik polimer kumaş: 'polyester'.",
        illustrationEmoji = "🧥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q2_8",
        unitTitle = "Clothes",
        questionText = "8. A relaxed, informal style of dress suitable for school, walks, or weekend barbecues is ______.",
        optionA = "casual",
        optionB = "formal",
        optionC = "tight",
        optionD = "velvet",
        correctOption = "A",
        explanation = "Günlük hayatta, okulda veya piknikte giyilen rahat ve resmi olmayan tarz: 'casual'.",
        illustrationEmoji = "👕"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q2_9",
        unitTitle = "Clothes",
        questionText = "9. Neatly creasing and flattening washed clothes before storing them inside a dresser drawer is to ______ them.",
        optionA = "fold",
        optionB = "iron",
        optionC = "try on",
        optionD = "hang",
        correctOption = "A",
        explanation = "Çekmeceye koymadan önce kıyafetleri düzgünce büküp katlamak: 'fold'.",
        illustrationEmoji = "📦"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q2_10",
        unitTitle = "Clothes",
        questionText = "10. Removing footwear or garments from your body upon arriving home is to ______ them.",
        optionA = "take off",
        optionB = "put on",
        optionC = "dress up",
        optionD = "button up",
        correctOption = "A",
        explanation = "Eve varınca giysi veya ayakkabıları üzerinden çıkarmak: 'take off'.",
        illustrationEmoji = "👞"
    )
)

val b1pTopic6TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q3_1",
        unitTitle = "Clothes",
        questionText = "1. Martha looked very ______ in her elegant silk dress.",
        optionA = "plain",
        optionB = "casual",
        optionC = "tight",
        optionD = "chic",
        correctOption = "D",
        explanation = "Zarif ve sofistike giyim tarzını ifade eden kelime: 'chic'.",
        illustrationEmoji = "👠"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q3_2",
        unitTitle = "Clothes",
        questionText = "2. After I'd ______ my shirt, I hung it up in my wardrobe.",
        optionA = "suited",
        optionB = "ironed",
        optionC = "folded",
        optionD = "zipped up",
        correctOption = "B",
        explanation = "Dolaba asmadan önce gömleği ütülemek: 'ironed'.",
        illustrationEmoji = "💨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q3_3",
        unitTitle = "Clothes",
        questionText = "3. You should wear blue more often. It really ______ you.",
        optionA = "suits",
        optionB = "fits",
        optionC = "matches",
        optionD = "hangs",
        correctOption = "A",
        explanation = "Mavi rengin kişiye çok yakışması anlamında 'suits you' kullanılır.",
        illustrationEmoji = "💎"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q3_4",
        unitTitle = "Clothes",
        questionText = "4. Sam was wearing a ______ shirt that was covered in red and white squares.",
        optionA = "striped",
        optionB = "plain",
        optionC = "checked",
        optionD = "spotted",
        correctOption = "C",
        explanation = "Kırmızı ve beyaz karelerden oluşan desen: 'checked' (kareli/ekoseli).",
        illustrationEmoji = "🏁"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q3_5",
        unitTitle = "Clothes",
        questionText = "5. Tight shorts and T-shirts are very ______ at the moment.",
        optionA = "chic",
        optionB = "casual",
        optionC = "loose",
        optionD = "trendy",
        correctOption = "D",
        explanation = "Şu anda çok popüler ve revaçta olan moda akımı: 'trendy'.",
        illustrationEmoji = "👟"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q3_6",
        unitTitle = "Clothes",
        questionText = "6. I prefer wearing ______ shirts to ones with patterns or logos on them.",
        optionA = "matched",
        optionB = "striped",
        optionC = "plain",
        optionD = "tight",
        correctOption = "C",
        explanation = "Desen veya logo içermeyen tek renk gömlekler: 'plain'.",
        illustrationEmoji = "⚪"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q3_7",
        unitTitle = "Clothes",
        questionText = "7. Cara is a ______ dresser. She always looks so elegant.",
        optionA = "stylish",
        optionB = "trendy",
        optionC = "casual",
        optionD = "baggy",
        correctOption = "A",
        explanation = "Her zaman şık ve tarz sahibi giyinen kimse: 'stylish dresser'.",
        illustrationEmoji = "👗"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q3_8",
        unitTitle = "Clothes",
        questionText = "8. As a teen, I liked to wear ______ clothes. Nowadays, though, I prefer comfortable ones.",
        optionA = "fashionable",
        optionB = "casual",
        optionC = "checked",
        optionD = "spotted",
        correctOption = "A",
        explanation = "Modaya uygun ve popüler kıyafetler: 'fashionable clothes'.",
        illustrationEmoji = "🕶️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q3_9",
        unitTitle = "Clothes",
        questionText = "9. Those boots ______ your belt. They are the exact same shade of green.",
        optionA = "suit",
        optionB = "fit",
        optionC = "match",
        optionD = "fold",
        correctOption = "C",
        explanation = "Birebir aynı tonda olup birbiriyle uyum sağlayan aksesuarlar: 'match'.",
        illustrationEmoji = "🎨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t06_q3_10",
        unitTitle = "Clothes",
        questionText = "10. My jeans were really ______ because I had lost so much weight.",
        optionA = "tight",
        optionB = "formal",
        optionC = "loose",
        optionD = "classic",
        correctOption = "C",
        explanation = "Kilo verince pantolonun bol gelmesi: 'loose'.",
        illustrationEmoji = "🩳"
    )
)

// ==========================================
// B1+ Topic 7: Technology (Part 2)
// ==========================================

val b1pTopic7BlankFill1WordBank = listOf(
    "AI", "freeware", "search engine", "technophobe", "user-friendly",
    "crash", "attach", "server", "download", "back up"
)

val b1pTopic7BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t07_bf1_1",
        label = "1.",
        beforeBlank = "You should ",
        afterBlank = " all your personal code repositories to GitHub every evening.",
        correctAnswer = "back up",
        hintTr = "yedeklemek",
        emoji = "💾"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf1_2",
        label = "2.",
        beforeBlank = "The utility program is distributed as ",
        afterBlank = ", so you do not need to enter credit card details.",
        correctAnswer = "freeware",
        hintTr = "ücretsiz yazılım",
        emoji = "🆓"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf1_3",
        label = "3.",
        beforeBlank = "He queried the ",
        afterBlank = " to find documentation on the latest Android APIs.",
        correctAnswer = "search engine",
        hintTr = "arama motoru",
        emoji = "🔍"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf1_4",
        label = "4.",
        beforeBlank = "My grandmother is somewhat of a ",
        afterBlank = " who still prefers paper notebooks over digital calendars.",
        correctAnswer = "technophobe",
        hintTr = "teknolojiden çekinen / korkan kimse",
        emoji = "😨"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf1_5",
        label = "5.",
        beforeBlank = "The design of the settings menu is completely ",
        afterBlank = " and effortless to navigate.",
        correctAnswer = "user-friendly",
        hintTr = "kullanıcı dostu / kolay anlaşılır",
        emoji = "👌"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf1_6",
        label = "6.",
        beforeBlank = "Running three heavy virtual machines simultaneously caused my operating system to ",
        afterBlank = ".",
        correctAnswer = "crash",
        hintTr = "çökmek / kilitlenmek",
        emoji = "💥"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf1_7",
        label = "7.",
        beforeBlank = "Remember to ",
        afterBlank = " your bank statement in PDF format before submitting the application form.",
        correctAnswer = "attach",
        hintTr = "eklemek / iliştirmek",
        emoji = "📎"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf1_8",
        label = "8.",
        beforeBlank = "The remote web ",
        afterBlank = " answered the client request within forty milliseconds.",
        correctAnswer = "server",
        hintTr = "sunucu",
        emoji = "🖥️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf1_9",
        label = "9.",
        beforeBlank = "Modern machine learning models based on ",
        afterBlank = " can recognize speech patterns accurately.",
        correctAnswer = "AI",
        hintTr = "yapay zekâ (Artificial Intelligence)",
        emoji = "🤖"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf1_10",
        label = "10.",
        beforeBlank = "It took less than ten seconds to ",
        afterBlank = " the latest firmware update over our fiber optic line.",
        correctAnswer = "download",
        hintTr = "indirmek",
        emoji = "⬇️"
    )
)

val b1pTopic7BlankFill2WordBank = listOf(
    "techie", "software developer", "screenshot", "VR headset", "sign in",
    "sign up", "obsolete", "cutting-edge", "upload", "upgrade"
)

val b1pTopic7BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t07_bf2_1",
        label = "1.",
        beforeBlank = "He is a passionate ",
        afterBlank = " who spends his weekends experimenting with microcontrollers and custom scripts.",
        correctAnswer = "techie",
        hintTr = "teknoloji meraklısı",
        emoji = "🧑‍💻"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf2_2",
        label = "2.",
        beforeBlank = "She works as a mobile ",
        afterBlank = " building responsive user interfaces with modern toolkits.",
        correctAnswer = "software developer",
        hintTr = "yazılım geliştirici",
        emoji = "💻"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf2_3",
        label = "3.",
        beforeBlank = "Pressing the power and volume buttons simultaneously takes an instant ",
        afterBlank = " of your screen.",
        correctAnswer = "screenshot",
        hintTr = "ekran görüntüsü",
        emoji = "📸"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf2_4",
        label = "4.",
        beforeBlank = "You must put on the ",
        afterBlank = " to explore the simulated three-dimensional architecture model.",
        correctAnswer = "VR headset",
        hintTr = "sanal gerçeklik gözlüğü",
        emoji = "🥽"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf2_5",
        label = "5.",
        beforeBlank = "He went to the login screen to ",
        afterBlank = " using his registered email and security passcode.",
        correctAnswer = "sign in",
        hintTr = "giriş yapmak",
        emoji = "🔑"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf2_6",
        label = "6.",
        beforeBlank = "Visitors are prompted to ",
        afterBlank = " with a username before they can comment on forum threads.",
        correctAnswer = "sign up",
        hintTr = "kayıt olmak / hesap açmak",
        emoji = "📝"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf2_7",
        label = "7.",
        beforeBlank = "Old cathode-ray television monitors have become entirely ",
        afterBlank = " in modern households.",
        correctAnswer = "obsolete",
        hintTr = "modası geçmiş / demode / kullanım dışı",
        emoji = "📼"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf2_8",
        label = "8.",
        beforeBlank = "The research facility relies on ",
        afterBlank = " quantum computing processors for data simulation.",
        correctAnswer = "cutting-edge",
        hintTr = "son teknoloji / çığır açan",
        emoji = "🚀"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf2_9",
        label = "9.",
        beforeBlank = "The photographer will ",
        afterBlank = " fifty raw image files to the shared studio drive tonight.",
        correctAnswer = "upload",
        hintTr = "yüklemek (internete/buluta)",
        emoji = "⬆️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t07_bf2_10",
        label = "10.",
        beforeBlank = "I decided to ",
        afterBlank = " my laptop processor to handle heavier compilation workloads without slowdown.",
        correctAnswer = "upgrade",
        hintTr = "donanım yükseltmek / bir üst sürüme geçirmek",
        emoji = "⏫"
    )
)

val b1pTopic7InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "1. He strapped the ",
        optionA = "VR headset",
        optionB = "search engine",
        correctOption = "VR headset",
        suffix = " over his eyes to immerse himself in the three-dimensional game.",
        emoji = "🥽",
        promptHint = "Gözlerin üzerine takılarak 3 boyutlu sanal gerçeklik deneyimi sunan cihaz VR headset'tir."
    ),
    InlineChoiceItem(
        prefix = "2. Google Chrome is the most widely installed ",
        optionA = "web browser",
        optionB = "freeware",
        correctOption = "web browser",
        suffix = " on personal computers worldwide.",
        emoji = "🌐",
        promptHint = "Web sitelerinde gezinmeyi sağlayan uygulama bir web tarayıcısıdır (web browser)."
    ),
    InlineChoiceItem(
        prefix = "3. Companies invest millions in robust ",
        optionA = "cybersecurity",
        optionB = "wearable technology",
        correctOption = "cybersecurity",
        suffix = " protocols to protect user data from hostile hackers.",
        emoji = "🛡️",
        promptHint = "Kullanıcı verilerini bilgisayar korsanlarından koruma uygulaması siber güvenliktir (cybersecurity)."
    ),
    InlineChoiceItem(
        prefix = "4. My grandfather is a self-proclaimed ",
        optionA = "technophobe",
        optionB = "computer buff",
        correctOption = "technophobe",
        suffix = " who refuses to own a smartphone or use banking apps.",
        emoji = "😨",
        promptHint = "Akıllı telefon veya dijital cihazları kullanmaktan korkan ya da sevmeyen kimse technophobe'dur."
    ),
    InlineChoiceItem(
        prefix = "5. The mobile banking interface is remarkably ",
        optionA = "user-friendly",
        optionB = "obsolete",
        correctOption = "user-friendly",
        suffix = "; even beginners can transfer funds within seconds.",
        emoji = "👌",
        promptHint = "Kullanımı basit, sezgisel ve zahmetsiz arayüzler 'user-friendly' (kullanıcı dostu) olarak nitelenir."
    ),
    InlineChoiceItem(
        prefix = "6. Floppy disks and analog dial-up modems are completely ",
        optionA = "obsolete",
        optionB = "cutting-edge",
        correctOption = "obsolete",
        suffix = " pieces of computing hardware today.",
        emoji = "📼",
        promptHint = "Artık güncelliğini yitirmiş ve kullanım dışı kalmış eski donanımlar: obsolete."
    ),
    InlineChoiceItem(
        prefix = "7. Make sure you ",
        optionA = "back up",
        optionB = "crash",
        correctOption = "back up",
        suffix = " your critical project files onto an external hard drive before running maintenance.",
        emoji = "💾",
        promptHint = "Verileri kaybolmaya karşı harici bir diske kopyalayarak emniyete almak 'back up' (yedeklemek) işlemidir."
    ),
    InlineChoiceItem(
        prefix = "8. The application suddenly suffered a fatal error and caused the entire operating system to ",
        optionA = "crash",
        optionB = "sign up",
        correctOption = "crash",
        suffix = ".",
        emoji = "💥",
        promptHint = "Yazılım veya işletim sisteminin kilitlenip aniden çökmesi: crash."
    ),
    InlineChoiceItem(
        prefix = "9. You must ",
        optionA = "sign up",
        optionB = "sign in",
        correctOption = "sign up",
        suffix = " for a new user account before you are permitted to download community plugins.",
        emoji = "📝",
        promptHint = "Yeni bir hesap oluşturup kayıt olma eylemi 'sign up' fiilidir."
    ),
    InlineChoiceItem(
        prefix = "10. Don't forget to ",
        optionA = "attach",
        optionB = "upload",
        correctOption = "attach",
        suffix = " your updated curriculum vitae to the email before clicking send.",
        emoji = "📎",
        promptHint = "Bir e-postaya ek dosya iliştirmek 'attach' fiiliyle ifade edilir."
    )
)

val b1pTopic7InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "1. Modern algorithms powered by sophisticated ",
        optionA = "AI",
        optionB = "screenshot",
        correctOption = "AI",
        suffix = " can generate clean code and analyze complex datasets.",
        emoji = "🤖",
        promptHint = "İnsan zekasını taklit eden gelişmiş algoritmalar yapay zekâdır (AI - Artificial Intelligence)."
    ),
    InlineChoiceItem(
        prefix = "2. Smartwatches and fitness bands are popular examples of modern ",
        optionA = "wearable technology",
        optionB = "freeware",
        correctOption = "wearable technology",
        suffix = " that monitor heart rates.",
        emoji = "⌚",
        promptHint = "Vücuda takılabilen akıllı saat ve bileklikler giyilebilir teknolojidir (wearable technology)."
    ),
    InlineChoiceItem(
        prefix = "3. He captured a quick ",
        optionA = "screenshot",
        optionB = "hotspot",
        correctOption = "screenshot",
        suffix = " of the error notification to send to customer support.",
        emoji = "📸",
        promptHint = "Ekrandaki görüntünün anlık fotoğrafını çekmek 'screenshot' (ekran görüntüsü) almaktır."
    ),
    InlineChoiceItem(
        prefix = "4. She works remotely as a senior ",
        optionA = "software developer",
        optionB = "technophobe",
        correctOption = "software developer",
        suffix = " writing scalable code in Kotlin and Python.",
        emoji = "💻",
        promptHint = "Yazılım sistemleri tasarlayan ve kod yazan uzman 'software developer'dır."
    ),
    InlineChoiceItem(
        prefix = "5. The tech research laboratory developed a ",
        optionA = "cutting-edge",
        optionB = "user-friendly",
        correctOption = "cutting-edge",
        suffix = " medical scanner that detects tumors in seconds.",
        emoji = "🚀",
        promptHint = "En ileri düzeyde geliştirilmiş, çığır açan teknoloji 'cutting-edge' olarak adlandırılır."
    ),
    InlineChoiceItem(
        prefix = "6. It takes less than a minute to ",
        optionA = "download",
        optionB = "upload",
        correctOption = "download",
        suffix = " the fifty-megabyte installation package from the server.",
        emoji = "⬇️",
        promptHint = "Sunucudan kendi cihazımıza dosya aktarmak 'download' (indirmek) fiilidir."
    ),
    InlineChoiceItem(
        prefix = "7. She had to ",
        optionA = "upload",
        optionB = "browse",
        correctOption = "upload",
        suffix = " five high-resolution video clips to the corporate cloud storage folder.",
        emoji = "⬆️",
        promptHint = "Kendi bilgisayarımızdan bulut ortamına dosya göndermek 'upload' etmektir."
    ),
    InlineChoiceItem(
        prefix = "8. He connected his laptop to the coffee shop's public ",
        optionA = "WiFi hotspot",
        optionB = "server",
        correctOption = "WiFi hotspot",
        suffix = " to send two urgent emails.",
        emoji = "📶",
        promptHint = "Kamuya açık kablosuz internet erişim noktası 'WiFi hotspot'tır."
    ),
    InlineChoiceItem(
        prefix = "9. He decided to ",
        optionA = "upgrade",
        optionB = "attach",
        correctOption = "upgrade",
        suffix = " his desktop's internal RAM from 16GB to 32GB to handle 3D rendering.",
        emoji = "⏫",
        promptHint = "Bilgisayar donanımını daha üst bir kapasiteye yükseltmek 'upgrade' etmektir."
    ),
    InlineChoiceItem(
        prefix = "10. Our remote engineering team scheduled a forty-minute ",
        optionA = "video call",
        optionB = "search engine",
        correctOption = "video call",
        suffix = " to review sprint goals.",
        emoji = "📹",
        promptHint = "Kameralı, görüntülü internet toplantısı: 'video call / video chat'."
    )
)

val b1pTopic7TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q1_1",
        unitTitle = "Technology",
        questionText = "1. A central network machine designed to store, manage, and deliver website databases across the web is a _____.",
        optionA = "server",
        optionB = "gadget",
        optionC = "screenshot",
        optionD = "web browser",
        correctOption = "A",
        explanation = "Web sitesi verilerini saklayan, işleyen ve kullanıcılara ileten ana bilgisayar/sistem 'server' (sunucu) olarak adlandırılır.",
        illustrationEmoji = "🖥️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q1_2",
        unitTitle = "Technology",
        questionText = "2. Software or digital applications distributed to users completely free of charge without licensing costs are _____.",
        optionA = "freeware",
        optionB = "servers",
        optionC = "hotspots",
        optionD = "wearable technology",
        correctOption = "A",
        explanation = "Hiçbir ücret ödemeden yasal olarak indirilebilen ve kullanılan yazılımlara 'freeware' (ücretsiz yazılım) denir.",
        illustrationEmoji = "💾"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q1_3",
        unitTitle = "Technology",
        questionText = "3. An individual who exhibits intense, passionate fascination with computer architectures and scripting is a _____.",
        optionA = "computer nerd",
        optionB = "technophobe",
        optionC = "server",
        optionD = "provider",
        correctOption = "A",
        explanation = "Bilgisayarlara aşırı ilgi duyan ve vaktinin çoğunu bunlarla geçiren kimse 'computer nerd' veya 'computer buff'tır.",
        illustrationEmoji = "🤓"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q1_4",
        unitTitle = "Technology",
        questionText = "4. A web application used to query databases and locate specific information across the internet is a _____.",
        optionA = "search engine",
        optionB = "web browser",
        optionC = "hotspot",
        optionD = "gadget",
        correctOption = "A",
        explanation = "İnternette bilgi, belge ve görsel aramamızı sağlayan platform 'search engine'dir (arama motoru, örn. Google).",
        illustrationEmoji = "🔍"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q1_5",
        unitTitle = "Technology",
        questionText = "5. Hardware equipment or operational systems that are severely out-of-date and no longer supported are _____.",
        optionA = "obsolete",
        optionB = "cutting-edge",
        optionC = "user-friendly",
        optionD = "smart",
        correctOption = "A",
        explanation = "Kullanımı sona ermiş, modası geçmiş ve güncelliğini yitirmiş teknolojik cihazlar 'obsolete' sözcüğü ile tanımlanır.",
        illustrationEmoji = "📼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q1_6",
        unitTitle = "Technology",
        questionText = "6. To enter credentials like an email address and secret password to access a private portal is to _____.",
        optionA = "sign in",
        optionB = "sign up",
        optionC = "back up",
        optionD = "crash",
        correctOption = "A",
        explanation = "Mevcut kullanıcı adı ve şifreyle bir hesaba erişim sağlamak 'sign in' (veya log in) fiilidir.",
        illustrationEmoji = "🔑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q1_7",
        unitTitle = "Technology",
        questionText = "7. To append a supplementary PDF document or digital image into an outgoing electronic mail is to _____ it.",
        optionA = "attach",
        optionB = "download",
        optionC = "crash",
        optionD = "sign up",
        correctOption = "A",
        explanation = "E-postaya bir dosya, resim veya belge ekleme eylemi 'attach' olarak adlandırılır.",
        illustrationEmoji = "📎"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q1_8",
        unitTitle = "Technology",
        questionText = "8. Creating duplicate copies of essential digital databases to safeguard against accidental storage failure is to _____ them.",
        optionA = "back up",
        optionB = "upgrade",
        optionC = "browse",
        optionD = "upload",
        correctOption = "A",
        explanation = "Bilgileri veri kaybına karşı korumak için başka bir ortama kopyalamak 'back up' (yedeklemek) işlemidir.",
        illustrationEmoji = "💾"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q1_9",
        unitTitle = "Technology",
        questionText = "9. When a software process experiences a sudden, unrecoverable operational stoppage and closes, it _____.",
        optionA = "crashes",
        optionB = "upgrades",
        optionC = "attaches",
        optionD = "browses",
        correctOption = "A",
        explanation = "Bir bilgisayar programının aniden donup beklenmedik şekilde kapanması 'crash' etmesidir.",
        illustrationEmoji = "💥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q1_10",
        unitTitle = "Technology",
        questionText = "10. A technology enthusiast who tracks the latest silicon developments, devices, and firmware launches is a _____.",
        optionA = "techie",
        optionB = "technophobe",
        optionC = "server",
        optionD = "screenshot",
        correctOption = "A",
        explanation = "Yeni teknolojileri, cihazları yakından takip eden ve kullanmayı seven teknoloji meraklısı 'techie'dir.",
        illustrationEmoji = "🧑‍💻"
    )
)

val b1pTopic7TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q2_1",
        unitTitle = "Technology",
        questionText = "1. The commercial enterprise responsible for supplying broadband connectivity and internet access to clients is an internet _____.",
        optionA = "provider",
        optionB = "browser",
        optionC = "developer",
        optionD = "nerd",
        correctOption = "A",
        explanation = "Ev ve işyerlerine internet erişim altyapısı ve bağlantı hizmeti sağlayan kurum 'internet provider'dır.",
        illustrationEmoji = "🌐"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q2_2",
        unitTitle = "Technology",
        questionText = "2. A person who experiences intense anxiety, distrust, or hesitation when handling electronic computers is a _____.",
        optionA = "technophobe",
        optionB = "techie",
        optionC = "developer",
        optionD = "buff",
        correctOption = "A",
        explanation = "İleri teknolojiden, bilgisayarlardan ve karmaşık elektronik cihazlardan ürken kimse 'technophobe'dur.",
        illustrationEmoji = "😨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q2_3",
        unitTitle = "Technology",
        questionText = "3. To transfer digital data or multimedia assets outward from your local terminal onto an online repository is to _____ them.",
        optionA = "upload",
        optionB = "download",
        optionC = "crash",
        optionD = "back up",
        correctOption = "A",
        explanation = "Kendi yerel cihazımızdan internete veya sunucuya dosya göndermek 'upload' etmektir.",
        illustrationEmoji = "⬆️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q2_4",
        unitTitle = "Technology",
        questionText = "4. Replacing an existing electronic device with a noticeably faster, higher-specification model means you _____ it.",
        optionA = "upgrade",
        optionB = "crash",
        optionC = "browse",
        optionD = "attach",
        correctOption = "A",
        explanation = "Eski cihazı daha gelişmiş ve üstün özellikli bir modelle değiştirmek veya donanımı artırmak: 'upgrade'.",
        illustrationEmoji = "⏫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q2_5",
        unitTitle = "Technology",
        questionText = "5. Applying newer patch files and security definitions to existing installed software means you _____ it.",
        optionA = "update",
        optionB = "crash",
        optionC = "attach",
        optionD = "sign in",
        correctOption = "A",
        explanation = "Mevcut yazılıma en son yamaları veya yeni sürümleri yükleyerek güncellemek 'update' fiilidir.",
        illustrationEmoji = "🔄"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q2_6",
        unitTitle = "Technology",
        questionText = "6. A captured visual snapshot depicting the exact real-time interface active on a monitor screen is a _____.",
        optionA = "screenshot",
        optionB = "hotspot",
        optionC = "server",
        optionD = "gadget",
        correctOption = "A",
        explanation = "Monitör veya telefon ekranının anlık görüntüsünü yakalayan dijital resim: 'screenshot'.",
        illustrationEmoji = "📸"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q2_7",
        unitTitle = "Technology",
        questionText = "7. An innovative, clever electronic accessory engineered to carry out a practical dedicated task is a _____.",
        optionA = "gadget",
        optionB = "server",
        optionC = "provider",
        optionD = "browser",
        correctOption = "A",
        explanation = "Belirli bir pratik işlevi yerine getiren yaratıcı ve akıllı küçük cihaza 'gadget' denir.",
        illustrationEmoji = "📟"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q2_8",
        unitTitle = "Technology",
        questionText = "8. To navigate through diverse web pages, digital catalogues, or forums seeking information is to _____.",
        optionA = "browse",
        optionB = "crash",
        optionC = "attach",
        optionD = "upgrade",
        correctOption = "A",
        explanation = "İnternet sayfalarında gezinmek ve içerikleri incelemek 'browse' fiiliyle karşılanır.",
        illustrationEmoji = "🖱️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q2_9",
        unitTitle = "Technology",
        questionText = "9. An interactive meeting involving multiple individuals conversing through visual camera feeds online is a _____.",
        optionA = "video call",
        optionB = "search engine",
        optionC = "freeware",
        optionD = "screenshot",
        correctOption = "A",
        explanation = "İnternet üzerinden kamera ve mikrofonla gerçekleştirilen görüntülü görüşme: 'video call' (veya video conference).",
        illustrationEmoji = "📹"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q2_10",
        unitTitle = "Technology",
        questionText = "10. Technology sitting at the absolute vanguard of human innovation and scientific progress is _____.",
        optionA = "cutting-edge",
        optionB = "obsolete",
        optionC = "freeware",
        optionD = "attached",
        correctOption = "A",
        explanation = "Bilim ve teknolojinin en ön saflarında yer alan çığır açıcı yenilikler 'cutting-edge' olarak adlandırılır.",
        illustrationEmoji = "🚀"
    )
)

val b1pTopic7TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q3_1",
        unitTitle = "Technology",
        questionText = "1. A smartwatch is a _____ that performs various useful functions.",
        optionA = "freeware",
        optionB = "techie",
        optionC = "server",
        optionD = "gadget",
        correctOption = "D",
        explanation = "Akıllı saat, günlük hayatta çeşitli pratik işlevleri gören yenilikçi bir cihazdır (gadget).",
        illustrationEmoji = "⌚"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q3_2",
        unitTitle = "Technology",
        questionText = "2. The office is full of _____ devices. It’s very futuristic and impressive.",
        optionA = "high-tech",
        optionB = "cybersecurity",
        optionC = "computer buff",
        optionD = "wearable",
        correctOption = "A",
        explanation = "Son derece fütüristik, ileri düzey teknolojiyle donatılmış cihazlar: 'high-tech' (ileri teknoloji).",
        illustrationEmoji = "🔬"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q3_3",
        unitTitle = "Technology",
        questionText = "3. I’ve had this phone for years; it’s time I _____ to a more modern version.",
        optionA = "backed up",
        optionB = "upgraded",
        optionC = "browsed",
        optionD = "signed in",
        correctOption = "B",
        explanation = "Yıllardır kullanılan bir telefonu daha üst ve yeni bir modele yükseltmek: 'upgraded'.",
        illustrationEmoji = "📱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q3_4",
        unitTitle = "Technology",
        questionText = "4. It’s a good idea to _____ these files in case your computer crashes.",
        optionA = "back up",
        optionB = "upgrade",
        optionC = "sign up",
        optionD = "browse",
        correctOption = "A",
        explanation = "Bilgisayarın çökmesi riskine karşı dosyaları başka bir sürücüye yedeklemek: 'back up'.",
        illustrationEmoji = "💾"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q3_5",
        unitTitle = "Technology",
        questionText = "5. Tom’s a real _____! He’s always buying the latest gadgets and devices.",
        optionA = "technophobe",
        optionB = "screenshot",
        optionC = "internet provider",
        optionD = "techie",
        correctOption = "D",
        explanation = "Sürekli en yeni cihazları ve aletleri satın alan teknoloji aşığı kimse: 'techie'.",
        illustrationEmoji = "🧑‍💻"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q3_6",
        unitTitle = "Technology",
        questionText = "6. I need to find a _____, so I can check if I've received any emails.",
        optionA = "search engine",
        optionB = "techie",
        optionC = "WiFi hotspot",
        optionD = "server",
        correctOption = "C",
        explanation = "İnternete bağlanıp e-postaları kontrol etmek için bulunması gereken kablosuz bağlantı alanı: 'WiFi hotspot'.",
        illustrationEmoji = "📶"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q3_7",
        unitTitle = "Technology",
        questionText = "7. It’s important to have a reliable _____, who are on call 24 hours a day.",
        optionA = "technophobe",
        optionB = "internet provider",
        optionC = "cybersecurity",
        optionD = "freeware",
        correctOption = "B",
        explanation = "Günün 24 saati kesintisiz destek sağlayan güvenilir bir internet servis sağlayıcısı: 'internet provider'.",
        illustrationEmoji = "🌐"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q3_8",
        unitTitle = "Technology",
        questionText = "8. _____ such as smartwatches is becoming part of our everyday lives.",
        optionA = "VR games",
        optionB = "Wearable technology",
        optionC = "Freeware",
        optionD = "Search engines",
        correctOption = "B",
        explanation = "Akıllı saatler gibi vücudumuzda taşıyabildiğimiz elektronik aygıtlar: 'Wearable technology'.",
        illustrationEmoji = "⌚"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q3_9",
        unitTitle = "Technology",
        questionText = "9. Most of the apps I use are _____, so I can use them without a license.",
        optionA = "hi-tech",
        optionB = "cutting edge",
        optionC = "freeware",
        optionD = "wearable technology",
        correctOption = "C",
        explanation = "Lisans ücreti ödemeden bedelsiz indirilen yazılımlar: 'freeware'.",
        illustrationEmoji = "🆓"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t07_q3_10",
        unitTitle = "Technology",
        questionText = "10. I tend to use Google as my _____, as it’s faster than others I’ve tried.",
        optionA = "cybersecurity",
        optionB = "techie",
        optionC = "internet provider",
        optionD = "search engine",
        correctOption = "D",
        explanation = "Bilgi aramak için kullanılan Google bir arama motorudur (search engine).",
        illustrationEmoji = "🔍"
    )
)

// ==========================================
// B1+ Topic 8: Personality (Part 2)
// ==========================================

val b1pTopic8BlankFill1WordBank = listOf(
    "affectionate", "ambitious", "bright", "charming", "determined",
    "down-to-earth", "open-minded", "self-confident", "sincere", "talented"
)

val b1pTopic8BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t08_bf1_1",
        label = "1.",
        beforeBlank = "He is an exceptionally ",
        afterBlank = " boy who picked up chess strategies after only two games.",
        correctAnswer = "bright",
        hintTr = "zeki / parlak zekâlı",
        emoji = "💡"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf1_2",
        label = "2.",
        beforeBlank = "Despite becoming a millionaire at thirty, she remains remarkably humble and ",
        afterBlank = ".",
        correctAnswer = "down-to-earth",
        hintTr = "ayakları yere basan / mütevazı / mantıklı",
        emoji = "🌱"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf1_3",
        label = "3.",
        beforeBlank = "He gave a warm and ",
        afterBlank = " apology that convinced everyone he truly regretted his harsh words.",
        correctAnswer = "sincere",
        hintTr = "samimi / içten",
        emoji = "🤝"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf1_4",
        label = "4.",
        beforeBlank = "The puppy was cuddly and ",
        afterBlank = ", constantly resting its head on my lap.",
        correctAnswer = "affectionate",
        hintTr = "sevecen / şefkatli / sevgi dolu",
        emoji = "🤗"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf1_5",
        label = "5.",
        beforeBlank = "She is so ",
        afterBlank = " that she spends hours listening to different perspectives before reaching a conclusion.",
        correctAnswer = "open-minded",
        hintTr = "açık fikirli / hoşgörülü",
        emoji = "🌍"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf1_6",
        label = "6.",
        beforeBlank = "Her ",
        afterBlank = " smile and polite manners instantly put the anxious guests at ease.",
        correctAnswer = "charming",
        hintTr = "çekici / cana yakın / etkileyici",
        emoji = "✨"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf1_7",
        label = "7.",
        beforeBlank = "The young software developer is deeply ",
        afterBlank = " and aims to lead his own tech startup within three years.",
        correctAnswer = "ambitious",
        hintTr = "azimli / hedefleri büyük / hırslı",
        emoji = "🚀"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf1_8",
        label = "8.",
        beforeBlank = "He walked onto the stage with a calm, ",
        afterBlank = " posture that captured the audience's attention.",
        correctAnswer = "self-confident",
        hintTr = "kendine güvenen / öz güvenli",
        emoji = "🦁"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf1_9",
        label = "9.",
        beforeBlank = "She is so ",
        afterBlank = " to run a marathon that she trains every single dawn regardless of the weather.",
        correctAnswer = "determined",
        hintTr = "kararlı / azimli",
        emoji = "🎯"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf1_10",
        label = "10.",
        beforeBlank = "The orchestra recruited a ",
        afterBlank = " violinist who had won international youth competitions.",
        correctAnswer = "talented",
        hintTr = "yetenekli / kabiliyetli",
        emoji = "🎨"
    )
)

val b1pTopic8BlankFill2WordBank = listOf(
    "arrogant", "bossy", "cunning", "forgetful", "greedy",
    "indecisive", "moody", "naive", "nosy", "stubborn"
)

val b1pTopic8BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t08_bf2_1",
        label = "1.",
        beforeBlank = "The criminal concocted a ",
        afterBlank = " plan to mislead detectives with false clues.",
        correctAnswer = "cunning",
        hintTr = "kurnaz / sinsi / hilekâr",
        emoji = "🦊"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf2_2",
        label = "2.",
        beforeBlank = "He is so ",
        afterBlank = " that he can spend half an hour debating which sandwich to order.",
        correctAnswer = "indecisive",
        hintTr = "kararsız",
        emoji = "🤷"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf2_3",
        label = "3.",
        beforeBlank = "My uncle is notoriously ",
        afterBlank = "; he walked into town yesterday and forgot where he parked his bicycle.",
        correctAnswer = "forgetful",
        hintTr = "unutkan",
        emoji = "🗝️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf2_4",
        label = "4.",
        beforeBlank = "Don't be so ",
        afterBlank = "; it is ridiculous to believe that an anonymous caller will send you free prize money.",
        correctAnswer = "naive",
        hintTr = "saf / toy / kolay inanan",
        emoji = "🐑"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf2_5",
        label = "5.",
        beforeBlank = "She behaves like a ",
        afterBlank = " dictator, constantly barking orders at her younger brothers.",
        correctAnswer = "bossy",
        hintTr = "otoriter / emir vermeyi seven",
        emoji = "📢"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf2_6",
        label = "6.",
        beforeBlank = "He is so ",
        afterBlank = " that he demands an extra portion even when everyone else has not been served.",
        correctAnswer = "greedy",
        hintTr = "açgözlü / doyumsuz",
        emoji = "🤑"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf2_7",
        label = "7.",
        beforeBlank = "Our ",
        afterBlank = " neighbor kept peering over the wooden garden fence to see our new car.",
        correctAnswer = "nosy",
        hintTr = "meraklı / burnunu her şeye sokan",
        emoji = "👀"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf2_8",
        label = "8.",
        beforeBlank = "The manager was so insufferably ",
        afterBlank = " that he refused to acknowledge suggestions from his team.",
        correctAnswer = "arrogant",
        hintTr = "kibirli / küstah / burnu havada",
        emoji = "👑"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf2_9",
        label = "9.",
        beforeBlank = "You cannot have a productive debate with someone who is so ",
        afterBlank = " that they ignore solid facts.",
        correctAnswer = "stubborn",
        hintTr = "inatçı / dik kafalı",
        emoji = "🦙"
    ),
    BlankFillItem(
        id = "cefr_b1p_t08_bf2_10",
        label = "10.",
        beforeBlank = "His ",
        afterBlank = " personality makes working with him challenging; one day he jokes and the next he sulks in silence.",
        correctAnswer = "moody",
        hintTr = "dengesiz / saati saatine uymayan / kaprisli",
        emoji = "🎭"
    )
)

val b1pTopic8InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "1. She has a very practical approach to life; she is completely ",
        optionA = "sensible",
        optionB = "foolish",
        correctOption = "sensible",
        suffix = " and realistic.",
        emoji = "🌱",
        promptHint = "Hayata mantıklı ve gerçekçi yaklaşan aklı başında kişi: 'sensible'."
    ),
    InlineChoiceItem(
        prefix = "2. He is an exceptionally ",
        optionA = "bright",
        optionB = "half-witted",
        correctOption = "bright",
        suffix = " child who learned to read fluently at age four.",
        emoji = "💡",
        promptHint = "Dört yaşında akıcı okuma öğrenen parlak zekâlı çocuk: 'bright'."
    ),
    InlineChoiceItem(
        prefix = "3. My sister is so ",
        optionA = "narrow-minded",
        optionB = "open-minded",
        correctOption = "narrow-minded",
        suffix = " that she never considers points of view outside her own traditional circles.",
        emoji = "🚪",
        promptHint = "Kendi çevresi dışındaki görüşleri dinlemeyen dar görüşlü kimse: 'narrow-minded'."
    ),
    InlineChoiceItem(
        prefix = "4. The ",
        optionA = "nosy",
        optionB = "charming",
        correctOption = "nosy",
        suffix = " neighbor stood behind her curtains watching who was visiting our front gate.",
        emoji = "👀",
        promptHint = "Perdenin ardından komşunun evine kimin geldiğini gözetleyen meraklı komşu: 'nosy'."
    ),
    InlineChoiceItem(
        prefix = "5. He refused to admit his obvious mistake because he is painfully ",
        optionA = "stubborn",
        optionB = "affectionate",
        correctOption = "stubborn",
        suffix = ".",
        emoji = "🦙",
        promptHint = "Açıkça hata yaptığını kabul etmeyen inatçı kimse: 'stubborn'."
    ),
    InlineChoiceItem(
        prefix = "6. She is a very ",
        optionA = "bossy",
        optionB = "sociable",
        correctOption = "bossy",
        suffix = " manager who expects everyone to jump whenever she snaps her fingers.",
        emoji = "📢",
        promptHint = "Sürekli çalışanlarına emir yağdıran otoriter yönetici: 'bossy'."
    ),
    InlineChoiceItem(
        prefix = "7. Despite owning three mansions, the billionaire was notoriously ",
        optionA = "tight-fisted",
        optionB = "generous",
        correctOption = "tight-fisted",
        suffix = " and never tipped waiters.",
        emoji = "🔒",
        promptHint = "Zengin olmasına rağmen garsonlara bahşiş dahi bırakmayan aşırı cimri kişi: 'tight-fisted'."
    ),
    InlineChoiceItem(
        prefix = "8. He stays up late every night coding because he is intensely ",
        optionA = "determined",
        optionB = "indecisive",
        correctOption = "determined",
        suffix = " to finish his indie game.",
        emoji = "🎯",
        promptHint = "Oyununu bitirmek için her gece uykusuz kalan azimli ve kararlı kişi: 'determined'."
    ),
    InlineChoiceItem(
        prefix = "9. He is so ",
        optionA = "indecisive",
        optionB = "determined",
        correctOption = "indecisive",
        suffix = " that he spent forty minutes in the shoe shop unable to pick between black or brown.",
        emoji = "🤷",
        promptHint = "Kırk dakika boyunca ayakkabı rengi seçemeyen kararsız kimse: 'indecisive'."
    ),
    InlineChoiceItem(
        prefix = "10. She gave an honest, ",
        optionA = "sincere",
        optionB = "cunning",
        correctOption = "sincere",
        suffix = " apology for being late to our morning meeting.",
        emoji = "🤝",
        promptHint = "Gerçekten pişman olduğunu gösteren içten ve dürüst özür: 'sincere'."
    )
)

val b1pTopic8InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "1. A ",
        optionA = "cunning",
        optionB = "naive",
        correctOption = "cunning",
        suffix = " fox managed to snatch the bait from the trap without making any noise.",
        emoji = "🦊",
        promptHint = "Kapanı bozup yemi sessizce kapan hilekâr ve zeki tilki: 'cunning'."
    ),
    InlineChoiceItem(
        prefix = "2. She gave her grandmother a warm, ",
        optionA = "affectionate",
        optionB = "ill-mannered",
        correctOption = "affectionate",
        suffix = " embrace at the arrivals gate.",
        emoji = "🤗",
        promptHint = "Büyükannesine havaalanında sıcacık sarılan sevecen torun: 'affectionate'."
    ),
    InlineChoiceItem(
        prefix = "3. He always boasts about his achievements and acts in a remarkably ",
        optionA = "arrogant",
        optionB = "down-to-earth",
        correctOption = "arrogant",
        suffix = " way toward his peers.",
        emoji = "👑",
        promptHint = "Sürekli başarılarıyla övünüp akranlarına tepeden bakan kibirli kişi: 'arrogant'."
    ),
    InlineChoiceItem(
        prefix = "4. My brother is quite ",
        optionA = "moody",
        optionB = "bright",
        correctOption = "moody",
        suffix = "; he is cheerful in the morning and bad-tempered by dinner time.",
        emoji = "🎭",
        promptHint = "Sabah neşeliyken akşama doğru hırçınlaşan saati saatine uymayan kaprisli kişi: 'moody'."
    ),
    InlineChoiceItem(
        prefix = "5. She was so ",
        optionA = "naive",
        optionB = "sensible",
        correctOption = "naive",
        suffix = " that she believed a complete stranger who promised to double her money online.",
        emoji = "🐑",
        promptHint = "İnternette parasını ikiye katlayacağını söyleyen yabancıya hemen inanan saf kimse: 'naive'."
    ),
    InlineChoiceItem(
        prefix = "6. Because she is extremely ",
        optionA = "sociable",
        optionB = "insecure",
        correctOption = "sociable",
        suffix = ", she loves hosting neighborhood dinner parties and chatting with strangers.",
        emoji = "🎉",
        promptHint = "İnsanlarla tanışmayı, sohbeti ve partileri seven sosyal/girişken kişi: 'sociable'."
    ),
    InlineChoiceItem(
        prefix = "7. He was quite ",
        optionA = "insecure",
        optionB = "self-confident",
        correctOption = "insecure",
        suffix = " about his spoken English until he practiced with native speakers every week.",
        emoji = "🙈",
        promptHint = "Kendi konuşma becerisine güvenemeyip tedirgin olan öz güvensiz durum: 'insecure'."
    ),
    InlineChoiceItem(
        prefix = "8. It was very ",
        optionA = "foolish",
        optionB = "thrifty",
        correctOption = "foolish",
        suffix = " of him to ride his motorcycle on wet cobblestones without a helmet.",
        emoji = "🤦",
        promptHint = "Kask takmadan ıslak yolda motosiklet sürmek gibi akılsızca ve tehlikeli davranış: 'foolish'."
    ),
    InlineChoiceItem(
        prefix = "9. Being ",
        optionA = "thrifty",
        optionB = "greedy",
        correctOption = "thrifty",
        suffix = " with household expenses allowed the young couple to save for a home deposit.",
        emoji = "🪙",
        promptHint = "Gereksiz masraflardan kaçınarak tutumlu ve tasarruflu davranmak: 'thrifty'."
    ),
    InlineChoiceItem(
        prefix = "10. The pianist was so naturally ",
        optionA = "talented",
        optionB = "forgetful",
        correctOption = "talented",
        suffix = " that she could play complicated Chopin concertos by ear.",
        emoji = "🎨",
        promptHint = "Chopin konçertolarını kulaktan çalabilecek kadar doğuştan yetenekli müzisyen: 'talented'."
    )
)

val b1pTopic8TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q1_1",
        unitTitle = "Personality",
        questionText = "1. A person who is willing to listen to alternative arguments and consider new perspectives is _____.",
        optionA = "open-minded",
        optionB = "narrow-minded",
        optionC = "bossy",
        optionD = "stubborn",
        correctOption = "A",
        explanation = "Yeni fikirlere açık olan ve farklı düşünceleri hoşgörüyle dinleyen kimse 'open-minded' (açık fikirli) olarak tanımlanır.",
        illustrationEmoji = "🌍"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q1_2",
        unitTitle = "Personality",
        questionText = "2. Someone who constantly interferes in the private affairs of other people without being asked is _____.",
        optionA = "nosy",
        optionB = "bright",
        optionC = "affectionate",
        optionD = "thrifty",
        correctOption = "A",
        explanation = "Başkalarının özel hayatına burnunu sokan ve aşırı meraklı kimselere 'nosy' denir.",
        illustrationEmoji = "👀"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q1_3",
        unitTitle = "Personality",
        questionText = "3. An individual who shows an excessive, insatiable desire for money and possessions is _____.",
        optionA = "greedy",
        optionB = "sensible",
        optionC = "innocent",
        optionD = "determined",
        correctOption = "A",
        explanation = "Para ve maddi varlıklara karşı doymak bilmez aşırı bir arzu besleyen açgözlü kişi 'greedy'dir.",
        illustrationEmoji = "🤑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q1_4",
        unitTitle = "Personality",
        questionText = "4. A person who finds it practically impossible to make up their mind between different choices is _____.",
        optionA = "indecisive",
        optionB = "self-confident",
        optionC = "ambitious",
        optionD = "cunning",
        correctOption = "A",
        explanation = "Seçenekler arasında karar vermekte zorlanan ve tereddüt eden kimse 'indecisive' (kararsız) sıfatıyla anılır.",
        illustrationEmoji = "🤷"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q1_5",
        unitTitle = "Personality",
        questionText = "5. Displaying severe lack of courtesy and behaving in a rude, uncivilized manner at dinner is _____.",
        optionA = "ill-mannered",
        optionB = "charming",
        optionC = "sensitive",
        optionD = "sensible",
        correctOption = "A",
        explanation = "Görgü kurallarından yoksun ve kaba davranışlar sergilemek 'ill-mannered' (terbiyesiz / görgüsüz) olarak adlandırılır.",
        illustrationEmoji = "😤"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q1_6",
        unitTitle = "Personality",
        questionText = "6. A person endowed with natural, effortless skill in music, painting, or sports is _____.",
        optionA = "talented",
        optionB = "foolish",
        optionC = "moody",
        optionD = "half-witted",
        correctOption = "A",
        explanation = "Sanat, müzik veya spor gibi alanlarda doğuştan gelen üstün beceriye sahip kimse 'talented' (yetenekli) olarak adlandırılır.",
        illustrationEmoji = "🎨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q1_7",
        unitTitle = "Personality",
        questionText = "7. Someone who is painfully unwilling to spend money, even on small necessary items, is _____.",
        optionA = "tight-fisted",
        optionB = "down-to-earth",
        optionC = "ambitious",
        optionD = "sociable",
        correctOption = "A",
        explanation = "Gerekli harcamalardan dahi kaçınan aşırı eli sıkı ve cimri kişi 'tight-fisted'dır.",
        illustrationEmoji = "🔒"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q1_8",
        unitTitle = "Personality",
        questionText = "8. A practical person who stays humble, realistic, and unpretentious despite great success is _____.",
        optionA = "down-to-earth",
        optionB = "arrogant",
        optionC = "bossy",
        optionD = "moody",
        correctOption = "A",
        explanation = "Büyük başarılara rağmen alçakgönüllü, gösterişsiz ve mantıklı kalan kimse 'down-to-earth'tür.",
        illustrationEmoji = "🌱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q1_9",
        unitTitle = "Personality",
        questionText = "9. A person who frequently misplaces their belongings or fails to recall appointments is _____.",
        optionA = "forgetful",
        optionB = "determined",
        optionC = "bright",
        optionD = "cunning",
        correctOption = "A",
        explanation = "Eşyalarını nereye koyduğunu veya randevularını sürekli unutan kimse 'forgetful'dır.",
        illustrationEmoji = "🗝️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q1_10",
        unitTitle = "Personality",
        questionText = "10. Someone who believes firmly in their own competence and speaks clearly in front of crowds is _____.",
        optionA = "self-confident",
        optionB = "insecure",
        optionC = "naive",
        optionD = "foolish",
        correctOption = "A",
        explanation = "Kendi yeteneklerine ve değerine inancı tam olan kişi 'self-confident' (öz güvenli) olarak ifade edilir.",
        illustrationEmoji = "🦁"
    )
)

val b1pTopic8TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q2_1",
        unitTitle = "Personality",
        questionText = "1. A person who easily understands complex ideas and shows rapid intellectual sharpness is _____.",
        optionA = "bright",
        optionB = "half-witted",
        optionC = "naive",
        optionD = "moody",
        correctOption = "A",
        explanation = "Zihni çabuk kavrayan ve zeki olan kimseler için 'bright' (parlak zekâlı) sıfatı kullanılır.",
        illustrationEmoji = "💡"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q2_2",
        unitTitle = "Personality",
        questionText = "2. Someone who acts superior and displays contemptuous pride toward other people is _____.",
        optionA = "arrogant",
        optionB = "down-to-earth",
        optionC = "sincere",
        optionD = "affectionate",
        correctOption = "A",
        explanation = "Kendini herkesten üstün gören ve kibirli davranan kimse 'arrogant'tır.",
        illustrationEmoji = "👑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q2_3",
        unitTitle = "Personality",
        questionText = "3. An individual who readily believes whatever they are told because they lack worldly experience is _____.",
        optionA = "naive",
        optionB = "cunning",
        optionC = "determined",
        optionD = "thrifty",
        correctOption = "A",
        explanation = "Hayat tecrübesi eksikliğinden ötürü her duyduğuna kolayca inanan toy ve saf kimse 'naive'dir.",
        illustrationEmoji = "🐑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q2_4",
        unitTitle = "Personality",
        questionText = "4. Someone who shows relentless resolve and hard work to achieve a long-term goal is _____.",
        optionA = "determined",
        optionB = "indecisive",
        optionC = "foolish",
        optionD = "forgetful",
        correctOption = "A",
        explanation = "Hedefine ulaşmak için sarsılmaz bir kararlılık ve azim sergileyen kimse 'determined'dır.",
        illustrationEmoji = "🎯"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q2_5",
        unitTitle = "Personality",
        questionText = "5. A person who uses deceit, clever tricks, and sly tactics to obtain personal advantage is _____.",
        optionA = "cunning",
        optionB = "sincere",
        optionC = "innocent",
        optionD = "sociable",
        correctOption = "A",
        explanation = "Çıkarları için kurnazlık, hile ve aldatmaca kullanan sinsi kimselere 'cunning' denir.",
        illustrationEmoji = "🦊"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q2_6",
        unitTitle = "Personality",
        questionText = "6. Someone who is constantly giving orders and domineering over colleagues is _____.",
        optionA = "bossy",
        optionB = "down-to-earth",
        optionC = "sensitive",
        optionD = "thrifty",
        correctOption = "A",
        explanation = "Sürekli emirler yağdıran ve insanları tahakküm altına almaya çalışan baskıcı kimse 'bossy'dir.",
        illustrationEmoji = "📢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q2_7",
        unitTitle = "Personality",
        questionText = "7. An individual who manages financial resources prudently without wasting money is _____.",
        optionA = "thrifty",
        optionB = "greedy",
        optionC = "tight-fisted",
        optionD = "foolish",
        correctOption = "A",
        explanation = "Parasını israf etmeden idareli ve akıllıca harcayan tutumlu kişi 'thrifty'dir.",
        illustrationEmoji = "🪙"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q2_8",
        unitTitle = "Personality",
        questionText = "8. Someone who easily picks up on other people's emotional reactions or gets hurt by sharp words is _____.",
        optionA = "sensitive",
        optionB = "sensible",
        optionC = "arrogant",
        optionD = "ill-mannered",
        correctOption = "A",
        explanation = "Duyguları derin hisseden, sert sözlerden çabuk incinen veya empati yeteneği yüksek kişi 'sensitive'dir.",
        illustrationEmoji = "🥺"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q2_9",
        unitTitle = "Personality",
        questionText = "9. A person who has grand aspirations for career advancement and prominent status is _____.",
        optionA = "ambitious",
        optionB = "half-witted",
        optionC = "naive",
        optionD = "nosy",
        correctOption = "A",
        explanation = "Kariyerinde zirveye çıkmak için büyük hedefleri olan hırslı ve azimli kimse 'ambitious'tır.",
        illustrationEmoji = "🚀"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q2_10",
        unitTitle = "Personality",
        questionText = "10. A person who experiences sudden, unpredictable swings in temperament from cheerful to sullen is _____.",
        optionA = "moody",
        optionB = "sensible",
        optionC = "determined",
        optionD = "affectionate",
        correctOption = "A",
        explanation = "Ruh hali aniden değişen, neşeliyken birden somurtkanlaşan dengesiz kimse 'moody' olarak tanımlanır.",
        illustrationEmoji = "🎭"
    )
)

val b1pTopic8TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q3_1",
        unitTitle = "Personality",
        questionText = "1. His _____ behavior at the dinner table, like talking with his mouth full, embarrassed his family.",
        optionA = "ill-mannered",
        optionB = "ambitious",
        optionC = "innocent",
        optionD = "sociable",
        correctOption = "A",
        explanation = "Ağzı doluyken konuşmak gibi masadaki kaba ve görgüsüz davranışlar: 'ill-mannered'.",
        illustrationEmoji = "😤"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q3_2",
        unitTitle = "Personality",
        questionText = "2. She was very _____. She could play the piano, violin, and guitar with equal skill.",
        optionA = "ambitious",
        optionB = "talented",
        optionC = "honest",
        optionD = "sociable",
        correctOption = "B",
        explanation = "Piyano, keman ve gitarı aynı ustalıkla çalabilen kabiliyetli kişi: 'talented'.",
        illustrationEmoji = "🎨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q3_3",
        unitTitle = "Personality",
        questionText = "3. His tendency to speak without thinking led some students to call him '_____' unfairly.",
        optionA = "bossy",
        optionB = "tight-fisted",
        optionC = "half-witted",
        optionD = "ambitious",
        correctOption = "C",
        explanation = "Düşünmeden konuşan birine haksız yere yakıştırılan 'yarım akıllı' sıfatı: 'half-witted'.",
        illustrationEmoji = "🤪"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q3_4",
        unitTitle = "Personality",
        questionText = "4. He was very _____ and never doubted his abilities.",
        optionA = "self-confident",
        optionB = "innocent",
        optionC = "sociable",
        optionD = "talented",
        correctOption = "A",
        explanation = "Yeteneklerinden asla şüphe duymayan ve kendine inanan kişi: 'self-confident'.",
        illustrationEmoji = "🦁"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q3_5",
        unitTitle = "Personality",
        questionText = "5. At parties, she was always the center of attention, her _____ personality making her well-liked and popular.",
        optionA = "honest",
        optionB = "sociable",
        optionC = "ambitious",
        optionD = "talented",
        correctOption = "B",
        explanation = "Partilerde herkesle kolayca kaynaşan ve sevilen girişken, sosyal karakter: 'sociable'.",
        illustrationEmoji = "🎉"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q3_6",
        unitTitle = "Personality",
        questionText = "6. Known for his absolute reluctance to spend money, he was often called _____ by his friends.",
        optionA = "ambitious",
        optionB = "bossy",
        optionC = "sociable",
        optionD = "tight-fisted",
        correctOption = "D",
        explanation = "Para harcamaya karşı aşırı direnç gösteren ve cimri olarak anılan kimse: 'tight-fisted'.",
        illustrationEmoji = "🔒"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q3_7",
        unitTitle = "Personality",
        questionText = "7. He always spoke the truth, even when it was difficult, which made him very _____ in the eyes of his peers.",
        optionA = "honest",
        optionB = "ambitious",
        optionC = "sociable",
        optionD = "self-confident",
        correctOption = "A",
        explanation = "Zor anlarda dahi daima gerçeği söyleyen dürüst ve doğru sözlü kimse: 'honest'.",
        illustrationEmoji = "🤝"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q3_8",
        unitTitle = "Personality",
        questionText = "8. At his young age, he still had a very _____ outlook on life, unaware of the world's complexities.",
        optionA = "innocent",
        optionB = "bossy",
        optionC = "ill-mannered",
        optionD = "self-confident",
        correctOption = "A",
        explanation = "Dünyanın karmaşıklığından ve kötülüklerinden habersiz, temiz ve masum bakış açısı: 'innocent'.",
        illustrationEmoji = "🕊️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q3_9",
        unitTitle = "Personality",
        questionText = "9. Her _____ nature pushed her to achieve great success in her career.",
        optionA = "sociable",
        optionB = "honest",
        optionC = "ambitious",
        optionD = "innocent",
        correctOption = "C",
        explanation = "Kariyerinde büyük başarılara ulaşmasını sağlayan azimli ve hırslı yapısı: 'ambitious nature'.",
        illustrationEmoji = "🚀"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t08_q3_10",
        unitTitle = "Personality",
        questionText = "10. In group projects, she often took over, giving orders to everyone, which showed how _____ she was.",
        optionA = "bossy",
        optionB = "talented",
        optionC = "innocent",
        optionD = "sociable",
        correctOption = "A",
        explanation = "Grup çalışmalarında herkese buyruklar yağdırıp kontrolü ele alan otoriter/patronluk taslayan tutum: 'bossy'.",
        illustrationEmoji = "📢"
    )
)



