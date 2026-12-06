package com.example.data.cefr

import com.example.data.model.BlankFillItem
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.InlineChoiceItem

// ============================================================================
// B1+ Topic 9: Business
// ============================================================================

val b1pTopic9BlankFill1WordBank = listOf(
    "branch", "CEO", "entrepreneur", "industry", "investment",
    "profit margin", "revenue", "shares", "start-up", "stock market"
)

val b1pTopic9BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t09_bf1_1",
        label = "1.",
        beforeBlank = "The fintech ",
        afterBlank = " secured two million dollars in early venture capital.",
        correctAnswer = "start-up",
        hintTr = "yeni girişim / yeni şirket",
        emoji = "💡"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf1_2",
        label = "2.",
        beforeBlank = "He allocated part of his monthly earnings into diversified equity on the ",
        afterBlank = ".",
        correctAnswer = "stock market",
        hintTr = "borsa",
        emoji = "🏛️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf1_3",
        label = "3.",
        beforeBlank = "The company reported an unprecedented surge in quarterly enterprise ",
        afterBlank = ".",
        correctAnswer = "revenue",
        hintTr = "gelir / hasılat",
        emoji = "💵"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf1_4",
        label = "4.",
        beforeBlank = "Our net ",
        afterBlank = " rose to eighteen percent after streamlining distribution costs.",
        correctAnswer = "profit margin",
        hintTr = "kâr marjı",
        emoji = "🏷️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf1_5",
        label = "5.",
        beforeBlank = "The board held an emergency consultation with the ",
        afterBlank = " regarding European operations.",
        correctAnswer = "CEO",
        hintTr = "icra kurulu başkanı / tepe yönetici",
        emoji = "👑"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf1_6",
        label = "6.",
        beforeBlank = "A retail bank announced plans to shutter its least profitable suburban ",
        afterBlank = ".",
        correctAnswer = "branch",
        hintTr = "şube",
        emoji = "🏦"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf1_7",
        label = "7.",
        beforeBlank = "Buying prime commercial real estate proved to be a profitable long-term ",
        afterBlank = ".",
        correctAnswer = "investment",
        hintTr = "yatırım",
        emoji = "💰"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf1_8",
        label = "8.",
        beforeBlank = "He holds five hundred equity ",
        afterBlank = " in an American semiconductor manufacturer.",
        correctAnswer = "shares",
        hintTr = "hisse senetleri / paylar",
        emoji = "📈"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf1_9",
        label = "9.",
        beforeBlank = "The automotive ",
        afterBlank = " is transitioning rapidly toward solid-state battery technology.",
        correctAnswer = "industry",
        hintTr = "sanayi / sektör",
        emoji = "🏭"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf1_10",
        label = "10.",
        beforeBlank = "An ambitious young ",
        afterBlank = " launched an online platform connecting tutors with students.",
        correctAnswer = "entrepreneur",
        hintTr = "girişimci",
        emoji = "🚀"
    )
)

val b1pTopic9BlankFill2WordBank = listOf(
    "diversify", "expand", "go bankrupt", "launch", "make a profit",
    "manufactures", "merge", "set up", "strike", "take on"
)

val b1pTopic9BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t09_bf2_1",
        label = "1.",
        beforeBlank = "She gathered sufficient personal savings to ",
        afterBlank = " an independent language consultancy.",
        correctAnswer = "set up",
        hintTr = "iş kurmak / şirket kurmak",
        emoji = "🛠️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf2_2",
        label = "2.",
        beforeBlank = "Two regional telecommunications carriers voted to ",
        afterBlank = " and create a nationwide network.",
        correctAnswer = "merge",
        hintTr = "birleşmek (şirketler)",
        emoji = "🔗"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf2_3",
        label = "3.",
        beforeBlank = "We met with the client to finalize contractual terms and ",
        afterBlank = " an exclusive supply deal.",
        correctAnswer = "strike",
        hintTr = "anlaşmaya varmak / anlaşma bağlamak",
        emoji = "✍️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf2_4",
        label = "4.",
        beforeBlank = "The regional distributor plans to ",
        afterBlank = " sixty seasonal warehouse workers before the holidays.",
        correctAnswer = "take on",
        hintTr = "işe eleman almak / istihdam etmek",
        emoji = "👥"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf2_5",
        label = "5.",
        beforeBlank = "Companies with excessive debt and collapsing cash flow can easily ",
        afterBlank = " during a downturn.",
        correctAnswer = "go bankrupt",
        hintTr = "iflas etmek / batmak",
        emoji = "📉"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf2_6",
        label = "6.",
        beforeBlank = "Careful cost accounting ensured the production line would ",
        afterBlank = " on every unit sold.",
        correctAnswer = "make a profit",
        hintTr = "kâr etmek",
        emoji = "✨"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf2_7",
        label = "7.",
        beforeBlank = "The brand intends to ",
        afterBlank = " its flagship smartphone model at the international tech expo.",
        correctAnswer = "launch",
        hintTr = "piyasaya sürmek / lansman yapmak",
        emoji = "🚀"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf2_8",
        label = "8.",
        beforeBlank = "The logistics firm will ",
        afterBlank = " its warehouse facilities across three neighboring countries.",
        correctAnswer = "expand",
        hintTr = "büyümek / genişlemek",
        emoji = "🌐"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf2_9",
        label = "9.",
        beforeBlank = "Agricultural cooperatives often ",
        afterBlank = " by marketing packaged organic sauces alongside raw produce.",
        correctAnswer = "diversify",
        hintTr = "çeşitlendirmek (ürün yelpazesini)",
        emoji = "🌱"
    ),
    BlankFillItem(
        id = "cefr_b1p_t09_bf2_10",
        label = "10.",
        beforeBlank = "The high-tech assembly facility ",
        afterBlank = " advanced microchips under sterile cleanroom conditions.",
        correctAnswer = "manufactures",
        hintTr = "üretmek / fabrikada imal etmek",
        emoji = "🏭"
    )
)

val b1pTopic9InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "1. He designed a mobile app and secured seed funding to launch his innovative ",
        optionA = "start-up",
        optionB = "branch",
        correctOption = "start-up",
        suffix = ".",
        emoji = "💡",
        promptHint = "Tohum yatırımı alarak faaliyete başlayan yeni teknoloji girişimi: 'start-up'."
    ),
    InlineChoiceItem(
        prefix = "2. Our corporate bank decided to open a new suburban ",
        optionA = "branch",
        optionB = "stock market",
        correctOption = "branch",
        suffix = " close to the retail mall.",
        emoji = "🏦",
        promptHint = "Bir bankanın veya zincir işletmenin yeni açtığı temsilcilik: 'branch' (şube)."
    ),
    InlineChoiceItem(
        prefix = "3. Investors purchased ten thousand ",
        optionA = "shares",
        optionB = "turnovers",
        correctOption = "shares",
        suffix = " in the semiconductor firm expecting high dividends.",
        emoji = "📈",
        promptHint = "Şirket mülkiyetini temsil eden pay senetleri: 'shares'."
    ),
    InlineChoiceItem(
        prefix = "4. The company's annual sales reached twenty million euros in total gross ",
        optionA = "turnover",
        optionB = "partnership",
        correctOption = "turnover",
        suffix = ".",
        emoji = "🔄",
        promptHint = "Bir işletmenin belirli bir dönemde ulaştığı toplam satış cirosu: 'turnover'."
    ),
    InlineChoiceItem(
        prefix = "5. A high-tech manufacturer maintains a twenty percent net ",
        optionA = "profit margin",
        optionB = "chain",
        correctOption = "profit margin",
        suffix = " on its enterprise hardware.",
        emoji = "🏷️",
        promptHint = "Satış fiyatı ile üretim maliyeti arasındaki kâr oranı: 'profit margin'."
    ),
    InlineChoiceItem(
        prefix = "6. The visionary young ",
        optionA = "entrepreneur",
        optionB = "branch",
        correctOption = "entrepreneur",
        suffix = " risked his savings to launch three independent ventures.",
        emoji = "🚀",
        promptHint = "Maddi risk alarak yeni ticari işler kuran girişimci kişi: 'entrepreneur'."
    ),
    InlineChoiceItem(
        prefix = "7. He partnered with his university friend to ",
        optionA = "set up",
        optionB = "merge",
        correctOption = "set up",
        suffix = " a software consulting business.",
        emoji = "🛠️",
        promptHint = "Sıfırdan yeni bir şirket veya iş kurmak: 'set up a business'."
    ),
    InlineChoiceItem(
        prefix = "8. Two competing pharmaceutical giants agreed to ",
        optionA = "merge",
        optionB = "turn down",
        correctOption = "merge",
        suffix = " into a single entity.",
        emoji = "🔗",
        promptHint = "İki şirketin tek bir tüzel kişilik altında birleşmesi: 'merge'."
    ),
    InlineChoiceItem(
        prefix = "9. Due to unsustainable liabilities and unpaid debts, the airline had to ",
        optionA = "go bankrupt",
        optionB = "expand",
        correctOption = "go bankrupt",
        suffix = ".",
        emoji = "📉",
        promptHint = "Borçlarını ödeyemeyip iflas bayrağını çekmek: 'go bankrupt'."
    ),
    InlineChoiceItem(
        prefix = "10. Next month, the automotive brand plans to ",
        optionA = "launch",
        optionB = "manufacture",
        correctOption = "launch",
        suffix = " its first commercial electric pickup.",
        emoji = "🚀",
        promptHint = "Yeni bir aracı ya da ürünü piyasaya tanıtıp lansmanını yapmak: 'launch'."
    )
)

val b1pTopic9InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "1. Finding experienced software engineers is competitive within the regional tech ",
        optionA = "industry",
        optionB = "branch",
        correctOption = "industry",
        suffix = ".",
        emoji = "🏭",
        promptHint = "Benzer iş kollarını ve teknoloji sektörünü ifade eden kavram: 'tech industry'."
    ),
    InlineChoiceItem(
        prefix = "2. Two corporate law partners formed an equal ",
        optionA = "partnership",
        optionB = "chain",
        correctOption = "partnership",
        suffix = " to share legal consulting fees.",
        emoji = "🤝",
        promptHint = "İki veya daha fazla kişinin ticari iş birliği kurması: 'partnership' (ortaklık)."
    ),
    InlineChoiceItem(
        prefix = "3. Stockbrokers track price swings on the national ",
        optionA = "stock market",
        optionB = "founder",
        correctOption = "stock market",
        suffix = " during morning trading sessions.",
        emoji = "🏛️",
        promptHint = "Hisse senetlerinin alınıp satıldığı piyasa/borsa: 'stock market'."
    ),
    InlineChoiceItem(
        prefix = "4. The company generated fifty million dollars in quarterly ",
        optionA = "revenue",
        optionB = "start-up",
        correctOption = "revenue",
        suffix = " from cloud subscriptions.",
        emoji = "💵",
        promptHint = "Şirketin satış ve aboneliklerden elde ettiği toplam nakit hasılat/gelir: 'revenue'."
    ),
    InlineChoiceItem(
        prefix = "5. The board of directors appointed a seasoned executive to serve as the new ",
        optionA = "CEO",
        optionB = "chain",
        correctOption = "CEO",
        suffix = ".",
        emoji = "👑",
        promptHint = "Şirketin en üst düzey tepe yöneticisi: 'CEO'."
    ),
    InlineChoiceItem(
        prefix = "6. She gained extensive leadership experience by helping her parents ",
        optionA = "run",
        optionB = "close",
        correctOption = "run",
        suffix = " the family store.",
        emoji = "⚙️",
        promptHint = "Bir mağazayı ya da işletmeyi idare etmek/yönetmek: 'run a business'."
    ),
    InlineChoiceItem(
        prefix = "7. A multi-billion-dollar corporation decided to ",
        optionA = "take over",
        optionB = "turn down",
        correctOption = "take over",
        suffix = " the domestic retail supplier.",
        emoji = "🏢",
        promptHint = "Bir şirketin hisselerini satın alarak yönetimini devralmak: 'take over'."
    ),
    InlineChoiceItem(
        prefix = "8. Both negotiators shook hands after they managed to ",
        optionA = "strike",
        optionB = "take on",
        correctOption = "strike",
        suffix = " a multi-million-dollar deal.",
        emoji = "✍️",
        promptHint = "Müzakereler neticesinde anlaşmaya varmak: 'strike a deal'."
    ),
    InlineChoiceItem(
        prefix = "9. Because of supply chain disruptions, the export firm had to ",
        optionA = "make",
        optionB = "take",
        correctOption = "make",
        suffix = " a significant loss.",
        emoji = "💔",
        promptHint = "Zarar etmek kalıbı İngilizcede 'make a loss' şeklinde kullanılır."
    ),
    InlineChoiceItem(
        prefix = "10. The brand plans to ",
        optionA = "diversify",
        optionB = "go bankrupt",
        correctOption = "diversify",
        suffix = " its portfolio by adding organic skincare products.",
        emoji = "🌱",
        promptHint = "Ürün çeşitliliğini ve yelpazesini genişletmek: 'diversify'."
    )
)

val b1pTopic9TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q1_1",
        unitTitle = "Business",
        questionText = "1. A newly created business enterprise in its initial phase of operations is a _____.",
        optionA = "start-up",
        optionB = "branch",
        optionC = "chain",
        optionD = "stock market",
        correctOption = "A",
        explanation = "Faaliyetlerine yeni başlamış, genellikle yenilikçi iş fikrine sahip taze şirket 'start-up'tır.",
        illustrationEmoji = "💡"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q1_2",
        unitTitle = "Business",
        questionText = "2. The public exchange venue where equity units in companies are traded is the _____.",
        optionA = "stock market",
        optionB = "turnover",
        optionC = "profit margin",
        optionD = "firm",
        correctOption = "A",
        explanation = "Şirket paylarının halka açık şekilde alınıp satıldığı finansal pazar 'stock market' (borsa) olarak adlandırılır.",
        illustrationEmoji = "🏛️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q1_3",
        unitTitle = "Business",
        questionText = "3. The gross inflow of economic benefits and cash earned from sales of merchandise or services is _____.",
        optionA = "revenue",
        optionB = "partnership",
        optionC = "branch",
        optionD = "industry",
        correctOption = "A",
        explanation = "Mal ve hizmet satışından kasaya giren toplam gelir 'revenue' (hasılat) terimiyle ifade edilir.",
        illustrationEmoji = "💵"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q1_4",
        unitTitle = "Business",
        questionText = "4. The executive carrying chief operational authority and responsibility in a firm is the _____.",
        optionA = "CEO",
        optionB = "shareholder",
        optionC = "founder",
        optionD = "broker",
        correctOption = "A",
        explanation = "Bir şirkette en üst düzey karar verici ve icra kurulu başkanı 'CEO'dur.",
        illustrationEmoji = "👑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q1_5",
        unitTitle = "Business",
        questionText = "5. To assume executive control of a rival corporate entity by buying majority voting stock is to _____ it.",
        optionA = "take over",
        optionB = "set up",
        optionC = "turn down",
        optionD = "launch",
        correctOption = "A",
        explanation = "Hisselerini satın alarak başka bir firmanın kontrolünü ele geçirmek ve devralmak: 'take over'.",
        illustrationEmoji = "🏢"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q1_6",
        unitTitle = "Business",
        questionText = "6. When expenditures surpass total earnings, causing an enterprise to lose capital, it makes a _____.",
        optionA = "loss",
        optionB = "profit",
        optionC = "deal",
        optionD = "branch",
        correctOption = "A",
        explanation = "Giderlerin gelirleri aşması sonucu zarar etme durumu: 'make a loss'.",
        illustrationEmoji = "💔"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q1_7",
        unitTitle = "Business",
        questionText = "7. To introduce a newly manufactured gadget or consumer service to the retail market is to _____ it.",
        optionA = "launch",
        optionB = "merge",
        optionC = "turn down",
        optionD = "run",
        correctOption = "A",
        explanation = "Yeni bir ürünü veya hizmeti piyasaya sunmak ve tanıtmak 'launch' fiili ile karşılanır.",
        illustrationEmoji = "🚀"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q1_8",
        unitTitle = "Business",
        questionText = "8. An individual who launches a commercial enterprise, bearing substantial financial risks, is an _____.",
        optionA = "entrepreneur",
        optionB = "employee",
        optionC = "auditor",
        optionD = "creditor",
        correctOption = "A",
        explanation = "Finansal riskleri göze alarak yeni bir ticari işletme kuran kimse 'entrepreneur' (girişimci) olarak adlandırılır.",
        illustrationEmoji = "🚀"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q1_9",
        unitTitle = "Business",
        questionText = "9. The specific percentage difference between gross production cost and final retail sale price is the _____.",
        optionA = "profit margin",
        optionB = "turnover",
        optionC = "stock market",
        optionD = "partnership",
        correctOption = "A",
        explanation = "Maliyet ile satış fiyatı arasındaki farkın yüzdesel oranı 'profit margin' (kâr marjı) terimidir.",
        illustrationEmoji = "🏷️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q1_10",
        unitTitle = "Business",
        questionText = "10. Industrial plants that fabricate heavy components and vehicles from metal and plastics _____ them.",
        optionA = "manufacture",
        optionB = "turn down",
        optionC = "go bankrupt",
        optionD = "strike",
        correctOption = "A",
        explanation = "Fabrikalarda hammadde kullanarak seri şekilde sanayi üretimi yapma eylemi: 'manufacture'.",
        illustrationEmoji = "🏭"
    )
)

val b1pTopic9TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q2_1",
        unitTitle = "Business",
        questionText = "1. An individual commercial retail location belonging to a broader multi-unit network is a _____.",
        optionA = "branch",
        optionB = "industry",
        optionC = "founder",
        optionD = "start-up",
        correctOption = "A",
        explanation = "Daha geniş bir kuruma veya ağa bağlı yerel mağaza/ofis 'branch' (şube) olarak adlandırılır.",
        illustrationEmoji = "🏦"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q2_2",
        unitTitle = "Business",
        questionText = "2. An unincorporated or incorporated legal alliance uniting two co-owners in business is a _____.",
        optionA = "partnership",
        optionB = "turnover",
        optionC = "branch",
        optionD = "chain",
        correctOption = "A",
        explanation = "İki ya da daha fazla tarafın birlikte çalıştığı ticari yapı 'partnership' (ortaklık) adını alır.",
        illustrationEmoji = "🤝"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q2_3",
        unitTitle = "Business",
        questionText = "3. Equal indivisible units of corporate equity and legal ownership issued by public corporations are _____.",
        optionA = "shares",
        optionB = "margins",
        optionC = "revenues",
        optionD = "deals",
        correctOption = "A",
        explanation = "Bir şirketin mülkiyetinin bölündüğü eşit hisse paylarına 'shares' denir.",
        illustrationEmoji = "📈"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q2_4",
        unitTitle = "Business",
        questionText = "4. The person who conceives, finances, and originally incorporates a business venture is its _____.",
        optionA = "founder",
        optionB = "customer",
        optionC = "broker",
        optionD = "supplier",
        correctOption = "A",
        explanation = "Bir şirketi kuran, ilk sermayesini sağlayan ve başlatan kimse 'founder' (kurucu) olarak adlandırılır.",
        illustrationEmoji = "👔"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q2_5",
        unitTitle = "Business",
        questionText = "5. To establish and legally incorporate a commercial enterprise from the ground up is to _____ a business.",
        optionA = "set up",
        optionB = "strike",
        optionC = "turn down",
        optionD = "take over",
        correctOption = "A",
        explanation = "Sıfırdan bir şirket açmak ve kurmak: 'set up a business'.",
        illustrationEmoji = "🛠️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q2_6",
        unitTitle = "Business",
        questionText = "6. When two corporate entities combine operations to create a single joint business, they _____.",
        optionA = "merge",
        optionB = "turn down",
        optionC = "bankrupt",
        optionD = "produce",
        correctOption = "A",
        explanation = "İki bağımsız işletmenin güçlerini birleştirip tek çatı altında toplanması: 'merge' (birleşmek).",
        illustrationEmoji = "🔗"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q2_7",
        unitTitle = "Business",
        questionText = "7. To recruit and hire additional workers to meet operational demands is to _____ staff.",
        optionA = "take on",
        optionB = "turn down",
        optionC = "close",
        optionD = "run",
        correctOption = "A",
        explanation = "Yeni çalışanları istihdam etmek ve kadroya katmak: 'take on staff'.",
        illustrationEmoji = "👥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q2_8",
        unitTitle = "Business",
        questionText = "8. Reaching complete contractual consensus and formalizing an agreement with a client is to _____ a deal.",
        optionA = "strike",
        optionB = "turn down",
        optionC = "make a loss",
        optionD = "diversify",
        correctOption = "A",
        explanation = "Bir müşteri veya ortakla anlaşmaya varıp el sıkışmak: 'strike / close a deal'.",
        illustrationEmoji = "✍️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q2_9",
        unitTitle = "Business",
        questionText = "9. When a company exhausts financial liquidity and is legally declared unable to satisfy creditors, it goes _____.",
        optionA = "bankrupt",
        optionB = "profit",
        optionC = "diverse",
        optionD = "partner",
        correctOption = "A",
        explanation = "Şirketin tüm kaynaklarını tüketip borçlarını ödeyemez hale gelmesi ve batması: 'go bankrupt'.",
        illustrationEmoji = "📉"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q2_10",
        unitTitle = "Business",
        questionText = "10. Expanding commercial operations by offering a wider variety of distinct goods or assets is to _____.",
        optionA = "diversify",
        optionB = "merge",
        optionC = "bankrupt",
        optionD = "close",
        correctOption = "A",
        explanation = "Farklı ürün ve hizmetler sunarak iş alanını çeşitlendirmek: 'diversify'.",
        illustrationEmoji = "🌱"
    )
)

val b1pTopic9TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q3_1",
        unitTitle = "Business",
        questionText = "1. Business was poor for the company, and Sam _____ on his investment.",
        optionA = "expanded",
        optionB = "diversified",
        optionC = "made a profit",
        optionD = "made a loss",
        correctOption = "D",
        explanation = "İşlerin kötü gitmesi sebebiyle yatırımdan zarar edilmesi: 'made a loss'.",
        illustrationEmoji = "💔"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q3_2",
        unitTitle = "Business",
        questionText = "2. Tom set up a _____ that specialised in computer products.",
        optionA = "tech company",
        optionB = "founder",
        optionC = "investment",
        optionD = "turnover",
        correctOption = "A",
        explanation = "Bilgisayar ürünleri üzerine uzmanlaşan şirket bir teknoloji şirketidir (tech company).",
        illustrationEmoji = "💻"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q3_3",
        unitTitle = "Business",
        questionText = "3. Our company’s _____ was 25% higher last year than it was the previous year.",
        optionA = "shares",
        optionB = "start-up",
        optionC = "turnover",
        optionD = "stock market",
        correctOption = "C",
        explanation = "Bir önceki yıla göre %25 artış gösteren toplam satış tutarı/ciro: 'turnover'.",
        illustrationEmoji = "🔄"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q3_4",
        unitTitle = "Business",
        questionText = "4. Colombia _____ more coffee than any other country.",
        optionA = "manufactures",
        optionB = "produces",
        optionC = "expands",
        optionD = "merges",
        correctOption = "B",
        explanation = "Kahve gibi tarımsal veya doğal kaynaklı ürünlerin üretimi için 'produce' fiili kullanılır (manufacture fabrika üretimidir).",
        illustrationEmoji = "☕"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q3_5",
        unitTitle = "Business",
        questionText = "5. After considerable negotiation, the CEO finally _____ with the advertising firm.",
        optionA = "made a loss",
        optionB = "diversified",
        optionC = "struck a deal",
        optionD = "manufactured",
        correctOption = "C",
        explanation = "Uzun müzakerelerden sonra reklam ajansıyla anlaşma bağlamak: 'struck a deal'.",
        illustrationEmoji = "✍️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q3_6",
        unitTitle = "Business",
        questionText = "6. I plan to invest some of my money in the _____.",
        optionA = "revenue",
        optionB = "turnover",
        optionC = "founder",
        optionD = "stock market",
        correctOption = "D",
        explanation = "Parayı yatırmak için uygun finansal piyasa borsadır (stock market).",
        illustrationEmoji = "🏛️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q3_7",
        unitTitle = "Business",
        questionText = "7. Business has doubled since we went into _____ with another company.",
        optionA = "profit margin",
        optionB = "partnership",
        optionC = "CEO",
        optionD = "investment",
        correctOption = "B",
        explanation = "Başka bir şirketle iş ortaklığına girmek: 'go into partnership'.",
        illustrationEmoji = "🤝"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q3_8",
        unitTitle = "Business",
        questionText = "8. Unfortunately, the start-up was unsuccessful, and _____ after just a year.",
        optionA = "made a profit",
        optionB = "produced",
        optionC = "went bankrupt",
        optionD = "merged",
        correctOption = "C",
        explanation = "Başarısız olup bir yıl içinde batan/iflas eden girişim: 'went bankrupt'.",
        illustrationEmoji = "📉"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q3_9",
        unitTitle = "Business",
        questionText = "9. My _____ in the company have doubled in value since I made my investment last year.",
        optionA = "shares",
        optionB = "revenues",
        optionC = "start-ups",
        optionD = "turnovers",
        correctOption = "A",
        explanation = "Değeri iki katına çıkan şirket mülkiyet payları: 'shares' (hisseler).",
        illustrationEmoji = "📈"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t09_q3_10",
        unitTitle = "Business",
        questionText = "10. The company’s _____ was close to $10 million last year.",
        optionA = "branch",
        optionB = "chain",
        optionC = "revenue",
        optionD = "industry",
        correctOption = "C",
        explanation = "Yıl boyunca kazanılan 10 milyon dolara yakın toplam hasılat/gelir: 'revenue'.",
        illustrationEmoji = "💵"
    )
)

// ==========================================
// B1+ Topic 10: Houses and home words
// ==========================================

val b1pTopic10BlankFill1WordBank = listOf(
    "bedsit", "cottage", "cracks", "detached house", "estate agent",
    "evict", "landlord", "leaks", "mould", "penthouse"
)

val b1pTopic10BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t10_bf1_1",
        label = "1.",
        beforeBlank = "They live in an independent ",
        afterBlank = " with a large lawn where the children can play safely.",
        correctAnswer = "detached house",
        hintTr = "müstakil ev",
        emoji = "🏡"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf1_2",
        label = "2.",
        beforeBlank = "We spent a relaxing weekend in a stone ",
        afterBlank = " nestled among the green hills.",
        correctAnswer = "cottage",
        hintTr = "kır evi / kulübe",
        emoji = "🛖"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf1_3",
        label = "3.",
        beforeBlank = "He moved into a furnished ",
        afterBlank = " while studying his master's degree in central Manchester.",
        correctAnswer = "bedsit",
        hintTr = "tek odalı stüdyo daire",
        emoji = "🛋️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf1_4",
        label = "4.",
        beforeBlank = "The glass-walled ",
        afterBlank = " on the forty-second floor looks down upon the entire river bay.",
        correctAnswer = "penthouse",
        hintTr = "çatı katı lüks daire / teras katı",
        emoji = "🌇"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf1_5",
        label = "5.",
        beforeBlank = "The building ",
        afterBlank = " arrived with a contractor to inspect the noisy heating system.",
        correctAnswer = "landlord",
        hintTr = "ev sahibi / kiralayan",
        emoji = "🔑"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf1_6",
        label = "6.",
        beforeBlank = "We phoned the local ",
        afterBlank = " to arrange a viewing of three rental homes this Saturday.",
        correctAnswer = "estate agent",
        hintTr = "emlakçı",
        emoji = "🗝️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf1_7",
        label = "7.",
        beforeBlank = "The court authorized the owner to ",
        afterBlank = " the occupants after twelve months of non-payment.",
        correctAnswer = "evict",
        hintTr = "tahliye etmek / evden çıkarmak",
        emoji = "🚪"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf1_8",
        label = "8.",
        beforeBlank = "Heavy rain caused ceiling ",
        afterBlank = " that dripped steadily into plastic buckets.",
        correctAnswer = "leaks",
        hintTr = "su sızıntıları / kaçaklar",
        emoji = "💧"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf1_9",
        label = "9.",
        beforeBlank = "Moist window sills without airflow quickly develop unsightly black ",
        afterBlank = ".",
        correctAnswer = "mould",
        hintTr = "küf",
        emoji = "🍄"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf1_10",
        label = "10.",
        beforeBlank = "Old plaster will dry out and form visible hairline ",
        afterBlank = " around door frames.",
        correctAnswer = "cracks",
        hintTr = "çatlaklar",
        emoji = "⚡"
    )
)

val b1pTopic10BlankFill2WordBank = listOf(
    "block of flats", "damp", "mortgage", "poor insulation", "poor water pressure",
    "rent out", "semi-detached", "tenant", "utility bills", "water pressure"
)

val b1pTopic10BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t10_bf2_1",
        label = "1.",
        beforeBlank = "Their home is a traditional ",
        afterBlank = " brick house that shares its eastern wall with neighbors.",
        correctAnswer = "semi-detached",
        hintTr = "ikiz ev / bitişik nizam",
        emoji = "🏘️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf2_2",
        label = "2.",
        beforeBlank = "The council erected a ten-story ",
        afterBlank = " providing social housing for fifty local families.",
        correctAnswer = "block of flats",
        hintTr = "apartman / apartman bloğu",
        emoji = "🏙️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf2_3",
        label = "3.",
        beforeBlank = "A reliable ",
        afterBlank = " always keeps the rented flat spotless and reports issues promptly.",
        correctAnswer = "tenant",
        hintTr = "kiracı",
        emoji = "🧑"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf2_4",
        label = "4.",
        beforeBlank = "Winter heating costs soared, making their monthly ",
        afterBlank = " higher than usual.",
        correctAnswer = "utility bills",
        hintTr = "faturalar (elektrik, gaz, su vb.)",
        emoji = "🧾"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf2_5",
        label = "5.",
        beforeBlank = "They relocated to Australia for two years and decided to ",
        afterBlank = " their family home.",
        correctAnswer = "rent out",
        hintTr = "kiraya vermek",
        emoji = "📜"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf2_6",
        label = "6.",
        beforeBlank = "It took fifteen years of discipline to completely pay off their bank home ",
        afterBlank = ".",
        correctAnswer = "mortgage",
        hintTr = "konut kredisi / ipotek",
        emoji = "🏦"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf2_7",
        label = "7.",
        beforeBlank = "A stale, musty smell in the basement betrayed the presence of untreated ",
        afterBlank = ".",
        correctAnswer = "damp",
        hintTr = "rutubet / nem",
        emoji = "🌫️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf2_8",
        label = "8.",
        beforeBlank = "Washing shampoo out of long hair is frustrating when you suffer from ",
        afterBlank = ".",
        correctAnswer = "poor water pressure",
        hintTr = "düşük su basıncı",
        emoji = "🚿"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf2_9",
        label = "9.",
        beforeBlank = "Cold drafts circulating under baseboards were clear symptoms of the building's ",
        afterBlank = ".",
        correctAnswer = "poor insulation",
        hintTr = "yetersiz yalıtım / ısı kaybı",
        emoji = "🧊"
    ),
    BlankFillItem(
        id = "cefr_b1p_t10_bf2_10",
        label = "10.",
        beforeBlank = "The plumber checked the pipes to determine why the shower lacked sufficient ",
        afterBlank = ".",
        correctAnswer = "water pressure",
        hintTr = "su basıncı",
        emoji = "🚿"
    )
)

val b1pTopic10InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "1. They live in a quiet residential suburb inside a spacious ",
        optionA = "detached house",
        optionB = "bedsit",
        correctOption = "detached house",
        suffix = " surrounded by private gardens.",
        emoji = "🏡",
        promptHint = "Etrafı bahçeyle çevrili, diğer evlerle ortak duvarı olmayan bağımsız konut: 'detached house'."
    ),
    InlineChoiceItem(
        prefix = "2. In historic British towns, you often see long rows of continuous, identical ",
        optionA = "terraced houses",
        optionB = "penthouses",
        correctOption = "terraced houses",
        suffix = " lining the street.",
        emoji = "🏠",
        promptHint = "Sokak boyunca birbirine bitişik sıra sıra dizilmiş evler: 'terraced houses'."
    ),
    InlineChoiceItem(
        prefix = "3. A student rented a compact ",
        optionA = "bedsit",
        optionB = "cottage",
        correctOption = "bedsit",
        suffix = " that had a bed, study desk, and small kitchen sink in one room.",
        emoji = "🛋️",
        promptHint = "Yatak, oturma alanı ve küçük mutfağı tek bir odada barındıran stüdyo daire: 'bedsit'."
    ),
    InlineChoiceItem(
        prefix = "4. The luxury ",
        optionA = "penthouse",
        optionB = "cabin",
        correctOption = "penthouse",
        suffix = " on the thirtieth floor offers panoramic views across the city harbor.",
        emoji = "🌇",
        promptHint = "Gökdelenin en üst katında yer alan lüks teras dairesi: 'penthouse'."
    ),
    InlineChoiceItem(
        prefix = "5. Our ",
        optionA = "landlord",
        optionB = "tenant",
        correctOption = "landlord",
        suffix = " visited the flat to fix the broken radiator and inspect the bathroom.",
        emoji = "🔑",
        promptHint = "Mülk sahibi olup daireyi kiraya veren kişi: 'landlord'."
    ),
    InlineChoiceItem(
        prefix = "6. She has been a quiet, responsible ",
        optionA = "tenant",
        optionB = "homebuyer",
        correctOption = "tenant",
        suffix = " who pays her rent on the first day of every month.",
        emoji = "🧑",
        promptHint = "Kirasını her ay düzenli ödeyen sorumlu kiracı: 'tenant'."
    ),
    InlineChoiceItem(
        prefix = "7. They decided to contact a certified ",
        optionA = "estate agent",
        optionB = "landlord",
        correctOption = "estate agent",
        suffix = " to help them find a three-bedroom house near the school.",
        emoji = "🗝️",
        promptHint = "Ev alım, satım ve kiralama işlemlerine aracılık eden emlak uzmanı: 'estate agent'."
    ),
    InlineChoiceItem(
        prefix = "8. The family had to take out a twenty-year ",
        optionA = "mortgage",
        optionB = "utility bill",
        correctOption = "mortgage",
        suffix = " from the bank to purchase the property.",
        emoji = "🏦",
        promptHint = "Ev satın almak için bankadan çekilen uzun vadeli konut kredisi: 'mortgage'."
    ),
    InlineChoiceItem(
        prefix = "9. Water was dripping onto the hardwood floor because of several plumbing ",
        optionA = "leaks",
        optionB = "cracks",
        correctOption = "leaks",
        suffix = " under the sink.",
        emoji = "💧",
        promptHint = "Lavabonun altındaki borulardan su damlamasına sebep olan sızıntılar: 'leaks'."
    ),
    InlineChoiceItem(
        prefix = "10. Black fuzzy ",
        optionA = "mould",
        optionB = "insulation",
        correctOption = "mould",
        suffix = " began spreading across the bathroom tiles due to poor ventilation.",
        emoji = "🍄",
        promptHint = "Nemsiz ve havasız banyolarda fayans aralarında türeyen siyah küf: 'mould'."
    )
)

val b1pTopic10InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "1. Our ",
        optionA = "semi-detached house",
        optionB = "detached house",
        correctOption = "semi-detached house",
        suffix = " shares one middle structural wall with the house next door.",
        emoji = "🏘️",
        promptHint = "Yan komşuyla tek bir ortak ara duvarı paylaşan ikiz ev: 'semi-detached house'."
    ),
    InlineChoiceItem(
        prefix = "2. During summer holidays, they escape to a cozy wooden ",
        optionA = "cottage",
        optionB = "block of flats",
        correctOption = "cottage",
        suffix = " tucked in the pine forest.",
        emoji = "🛖",
        promptHint = "Orman içinde veya kırsalda yer alan sevimli, sıcak ahşap kulübe/kır evi: 'cottage'."
    ),
    InlineChoiceItem(
        prefix = "3. A developer constructed a six-story modern ",
        optionA = "block of flats",
        optionB = "bedsit",
        correctOption = "block of flats",
        suffix = " containing forty residential units.",
        emoji = "🏙️",
        promptHint = "İçinde çok sayıda bağımsız daire bulunan çok katlı apartman binası: 'block of flats'."
    ),
    InlineChoiceItem(
        prefix = "4. Monthly expenses rose sharply when winter heating and electricity ",
        optionA = "utility bills",
        optionB = "mortgages",
        correctOption = "utility bills",
        suffix = " arrived.",
        emoji = "🧾",
        promptHint = "Elektrik, su, doğalgaz gibi düzenli kamu hizmeti ödemeleri: 'utility bills'."
    ),
    InlineChoiceItem(
        prefix = "5. The owner decided to ",
        optionA = "rent out",
        optionB = "evict",
        correctOption = "rent out",
        suffix = " his vacant city apartment to international exchange students.",
        emoji = "📜",
        promptHint = "Boşta duran daireyi kira karşılığında başkalarının kullanımına vermek: 'rent out'."
    ),
    InlineChoiceItem(
        prefix = "6. The property owner initiated legal proceedings to ",
        optionA = "evict",
        optionB = "lease",
        correctOption = "evict",
        suffix = " the non-paying occupants.",
        emoji = "🚪",
        promptHint = "Kirasını ödemeyen kiracıları mahkeme yoluyla yasal olarak evden tahliye etmek: 'evict'."
    ),
    InlineChoiceItem(
        prefix = "7. The basement walls felt clammy and smelled bad because of chronic ",
        optionA = "damp",
        optionB = "cracks",
        correctOption = "damp",
        suffix = " rising from the soil.",
        emoji = "🌫️",
        promptHint = "Bodrum duvarlarında nemden ve ıslaklıktan kaynaklanan ağır rutubet kokusu: 'damp'."
    ),
    InlineChoiceItem(
        prefix = "8. Hairline ",
        optionA = "cracks",
        optionB = "leaks",
        correctOption = "cracks",
        suffix = " appeared in the plaster ceiling following the slight tremors of the earthquake.",
        emoji = "⚡",
        promptHint = "Deprem sarsıntısı sonrası tavanda beliren ince çizgisel yarıklar: 'cracks' (çatlaklar)."
    ),
    InlineChoiceItem(
        prefix = "9. It takes twenty minutes to wash your hair because the upstairs shower has ",
        optionA = "poor water pressure",
        optionB = "mould",
        correctOption = "poor water pressure",
        suffix = ".",
        emoji = "🚿",
        promptHint = "Duştan suyun yetersiz ve zayıf kuvvetle akması: 'poor water pressure'."
    ),
    InlineChoiceItem(
        prefix = "10. High winter gas bills were primarily caused by the old building's ",
        optionA = "poor insulation",
        optionB = "damp",
        correctOption = "poor insulation",
        suffix = ".",
        emoji = "🧊",
        promptHint = "Isının dışarı kaçmasına ve faturaların şişmesine sebep olan yetersiz yalıtım: 'poor insulation'."
    )
)

val b1pTopic10TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q1_1",
        unitTitle = "Houses and home words",
        questionText = "1. A standalone residential home completely separated from neighbors with no shared walls is a _____.",
        optionA = "detached house",
        optionB = "terraced house",
        optionC = "bedsit",
        optionD = "flat",
        correctOption = "A",
        explanation = "Komşularla hiçbir ortak duvarı bulunmayan tamamen bağımsız müstakil konut 'detached house' olarak adlandırılır.",
        illustrationEmoji = "🏡"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q1_2",
        unitTitle = "Houses and home words",
        questionText = "2. One house in a long uniform terrace sharing adjoining boundary walls on both sides is a _____.",
        optionA = "terraced house",
        optionB = "detached house",
        optionC = "penthouse",
        optionD = "cottage",
        correctOption = "A",
        explanation = "Sıra halinde dizilmiş ve her iki yanındaki evlerle ortak duvara sahip olan ev tipi 'terraced house'dur.",
        illustrationEmoji = "🏠"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q1_3",
        unitTitle = "Houses and home words",
        questionText = "3. An exclusive, lavish apartment occupying the highest level of an urban high-rise tower is a _____.",
        optionA = "penthouse",
        optionB = "bedsit",
        optionC = "terraced house",
        optionD = "semi-detached house",
        correctOption = "A",
        explanation = "Yüksek bir binanın en üst katında bulunan ve geniş manzaraya sahip lüks teras katı 'penthouse'dur.",
        illustrationEmoji = "🌇"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q1_4",
        unitTitle = "Houses and home words",
        questionText = "4. The legal proprietor who owns a residential building and leases it out for income is the _____.",
        optionA = "landlord",
        optionB = "tenant",
        optionC = "homebuyer",
        optionD = "estate agent",
        correctOption = "A",
        explanation = "Mülkün yasal sahibi olan ve bunu kiracıya kiralayan ev sahibi 'landlord' olarak ifade edilir.",
        illustrationEmoji = "🔑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q1_5",
        unitTitle = "Houses and home words",
        questionText = "5. A licensed professional whose commercial business is facilitating the purchase, sale, or letting of houses is an _____.",
        optionA = "estate agent",
        optionB = "tenant",
        optionC = "landlord",
        optionD = "homebuyer",
        correctOption = "A",
        explanation = "Gayrimenkullerin alım, satım ve kiralanmasına aracılık eden emlak danışmanı 'estate agent' (veya real estate agent) olarak bilinir.",
        illustrationEmoji = "🗝️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q1_6",
        unitTitle = "Houses and home words",
        questionText = "6. To officially and legally compel an occupant to vacate a leased dwelling due to breach of lease is to _____ them.",
        optionA = "evict",
        optionB = "lease",
        optionC = "mortgage",
        optionD = "rent",
        correctOption = "A",
        explanation = "Kira sözleşmesine uymayan kiracıyı kanuni yollardan konuttan tahliye etmek 'evict' fiiliyle karşılanır.",
        illustrationEmoji = "🚪"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q1_7",
        unitTitle = "Houses and home words",
        questionText = "7. A specialized long-term institutional bank loan used to finance real estate acquisition is a _____.",
        optionA = "mortgage",
        optionB = "utility bill",
        optionC = "rent",
        optionD = "lease",
        correctOption = "A",
        explanation = "Konut satın alımını finanse etmek amacıyla bankadan çekilen ipotekli konut kredisi 'mortgage' terimidir.",
        illustrationEmoji = "🏦"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q1_8",
        unitTitle = "Houses and home words",
        questionText = "8. Moisture and condensation trapped within poorly ventilated domestic walls lead to cold, unhealthy _____.",
        optionA = "damp",
        optionB = "pressure",
        optionC = "mortgage",
        optionD = "rent",
        correctOption = "A",
        explanation = "Duvarlarda hapsolan nem ve buharlaşmanın yarattığı soğuk ıslaklık ve rutubet sorunu 'damp'tır.",
        illustrationEmoji = "🌫️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q1_9",
        unitTitle = "Houses and home words",
        questionText = "9. Narrow structural ruptures and fractures appearing along plaster walls or concrete floors are _____.",
        optionA = "cracks",
        optionB = "leaks",
        optionC = "damp",
        optionD = "bedsits",
        correctOption = "A",
        explanation = "Duvar, tavan veya zeminlerde beliren çizgisel yarıklar ve hasar çizgileri 'cracks' (çatlaklar) adını alır.",
        illustrationEmoji = "⚡"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q1_10",
        unitTitle = "Houses and home words",
        questionText = "10. Weak water flow discharging from kitchen faucets and shower nozzles indicates _____.",
        optionA = "poor water pressure",
        optionB = "poor insulation",
        optionC = "damp",
        optionD = "mould",
        correctOption = "A",
        explanation = "Musluk ve duş başlıklarından suyun zayıf debiyle akması 'poor water pressure' (düşük su basıncı) problemidir.",
        illustrationEmoji = "🚿"
    )
)

val b1pTopic10TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q2_1",
        unitTitle = "Houses and home words",
        questionText = "1. A single residential structure split into two symmetrical family homes sharing one party wall is a _____.",
        optionA = "semi-detached house",
        optionB = "detached house",
        optionC = "terraced house",
        optionD = "block of flats",
        correctOption = "A",
        explanation = "Tek bir binanın iki bağımsız haneye bölünüp bir ortak duvarı paylaştığı yapı 'semi-detached house' (ikiz ev) olarak adlandırılır.",
        illustrationEmoji = "🏘️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q2_2",
        unitTitle = "Houses and home words",
        questionText = "2. A quaint, rustic residential dwelling positioned in a rural village or lakeside landscape is a _____.",
        optionA = "cottage",
        optionB = "block of flats",
        optionC = "bedsit",
        optionD = "penthouse",
        correctOption = "A",
        explanation = "Kırsalda veya göl kenarında konumlanan geleneksel, sevimli kır evi 'cottage'dır.",
        illustrationEmoji = "🛖"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q2_3",
        unitTitle = "Houses and home words",
        questionText = "3. A single rented room serving as a unified bedroom and sitting area with basic cooking equipment is a _____.",
        optionA = "bedsit",
        optionB = "penthouse",
        optionC = "detached house",
        optionD = "cottage",
        correctOption = "A",
        explanation = "Yatak, oturma alanı ve temel pişirme alanını tek bir odada toplayan stüdyo kiralık oda 'bedsit'tir.",
        illustrationEmoji = "🛋️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q2_4",
        unitTitle = "Houses and home words",
        questionText = "4. A resident who occupies living quarters owned by an external landlord and remits regular payments is a _____.",
        optionA = "tenant",
        optionB = "landlord",
        optionC = "estate agent",
        optionD = "builder",
        correctOption = "A",
        explanation = "Başkasının mülkünde kira karşılığında oturan konut sakini 'tenant' (kiracı) olarak tanımlanır.",
        illustrationEmoji = "🧑"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q2_5",
        unitTitle = "Houses and home words",
        questionText = "5. Recurring monthly financial charges paid for water consumption, gas, electricity, and waste are _____.",
        optionA = "utility bills",
        optionB = "mortgages",
        optionC = "deposits",
        optionD = "rents",
        correctOption = "A",
        explanation = "Elektrik, su, doğal gaz ve çöp gibi kamu hizmetleri için yapılan düzenli ödemeler 'utility bills'dir.",
        illustrationEmoji = "🧾"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q2_6",
        unitTitle = "Houses and home words",
        questionText = "6. To grant contractual occupancy of private domestic property in return for periodic financial consideration is to _____ it.",
        optionA = "rent out",
        optionB = "evict",
        optionC = "mortgage",
        optionD = "crack",
        correctOption = "A",
        explanation = "Kendi konutunu belirli bir kira karşılığında başkasına kiralamak: 'rent out' (veya let / lease).",
        illustrationEmoji = "📜"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q2_7",
        unitTitle = "Houses and home words",
        questionText = "7. The agreed financial remittance delivered periodically by an occupant to their landlord is _____.",
        optionA = "rent",
        optionB = "mortgage",
        optionC = "utility bill",
        optionD = "leak",
        correctOption = "A",
        explanation = "Kiracının mülk sahibine düzenli olarak ödediği kira bedeli 'rent'tir.",
        illustrationEmoji = "💵"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q2_8",
        unitTitle = "Houses and home words",
        questionText = "8. Accidental fissures in plumbing joints through which water drips or escapes are called _____.",
        optionA = "leaks",
        optionB = "cracks",
        optionC = "moulds",
        optionD = "flats",
        correctOption = "A",
        explanation = "Tesisat borularından suyun dışarı sızması veya damlaması durumu 'leaks' (kaçaklar/sızıntılar) olarak adlandırılır.",
        illustrationEmoji = "💧"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q2_9",
        unitTitle = "Houses and home words",
        questionText = "9. Fungal microbial spores forming dark, discolored patches on damp bathroom ceilings are known as _____.",
        optionA = "mould",
        optionB = "damp",
        optionC = "cracks",
        optionD = "insulation",
        correctOption = "A",
        explanation = "Nemli yüzeylerde ve banyo tavanlarında koyu lekeler oluşturan mantarsı oluşum 'mould' (küf) olarak tanımlanır.",
        illustrationEmoji = "🍄"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q2_10",
        unitTitle = "Houses and home words",
        questionText = "10. Excessive thermal transfer causing indoor heat to escape through thin walls and drafty roofs indicates _____.",
        optionA = "poor insulation",
        optionB = "poor water pressure",
        optionC = "leaks",
        optionD = "cracks",
        correctOption = "A",
        explanation = "İç mekan ısısının duvarlardan ve çatıdan dışarı kaçarak enerji kaybına yol açması 'poor insulation' (yetersiz yalıtım) göstergesidir.",
        illustrationEmoji = "🧊"
    )
)

val b1pTopic10TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q3_1",
        unitTitle = "Houses and home words",
        questionText = "1. Jane hopes to _____ her apartment to a nice family.",
        optionA = "lease",
        optionB = "take a mortgage",
        optionC = "evict",
        optionD = "leak",
        correctOption = "A",
        explanation = "Dairesini iyi bir aileye kiraya vermek: 'lease' (veya rent out).",
        illustrationEmoji = "📜"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q3_2",
        unitTitle = "Houses and home words",
        questionText = "2. He lives in a _____ in a street where all the houses are identical.",
        optionA = "penthouse",
        optionB = "flat",
        optionC = "town house",
        optionD = "bedsit",
        correctOption = "C",
        explanation = "Tüm evlerin birbirinin aynısı olduğu sırada yan yana dizili sıra ev: 'town house' (veya terraced house).",
        illustrationEmoji = "🏠"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q3_3",
        unitTitle = "Houses and home words",
        questionText = "3. After graduating, Mark could only afford to live in a tiny ___ near the university.",
        optionA = "penthouse",
        optionB = "bedsit",
        optionC = "terraced house",
        optionD = "detached house",
        correctOption = "B",
        explanation = "Üniversite yakınında tek odalı bütçeye uygun küçük stüdyo daire: 'bedsit'.",
        illustrationEmoji = "🛋️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q3_4",
        unitTitle = "Houses and home words",
        questionText = "4. To buy their dream home, the Smiths had to ___ with the bank.",
        optionA = "lease",
        optionB = "let",
        optionC = "take out a mortgage",
        optionD = "evict",
        correctOption = "C",
        explanation = "Ev satın alabilmek için bankadan konut kredisi çekmek: 'take out a mortgage'.",
        illustrationEmoji = "🏦"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q3_5",
        unitTitle = "Houses and home words",
        questionText = "5. Living on the top floor, Sarah enjoyed the luxury of her ___ overlooking the city.",
        optionA = "penthouse",
        optionB = "semi-detached house",
        optionC = "town house",
        optionD = "bedsit",
        correctOption = "A",
        explanation = "Şehir manzaralı en üst katta lüks teras dairesi: 'penthouse'.",
        illustrationEmoji = "🌇"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q3_6",
        unitTitle = "Houses and home words",
        questionText = "6. The _____ in our house is caused by condensation.",
        optionA = "poor water pressure",
        optionB = "damp",
        optionC = "leak",
        optionD = "crack",
        correctOption = "B",
        explanation = "Yoğuşma kaynaklı nem ve ıslaklık hissi veren rutubet sorunu: 'damp'.",
        illustrationEmoji = "🌫️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q3_7",
        unitTitle = "Houses and home words",
        questionText = "7. The walls of the house started to show ___ due to its structural problems.",
        optionA = "damp",
        optionB = "cracks",
        optionC = "mould",
        optionD = "poor insulation",
        correctOption = "B",
        explanation = "Yapısal problemler sebebiyle duvarlarda beliren yarıklar: 'cracks' (çatlaklar).",
        illustrationEmoji = "⚡"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q3_8",
        unitTitle = "Houses and home words",
        questionText = "8. To sell their house quickly, they hired an experienced ___.",
        optionA = "landlord",
        optionB = "property owner",
        optionC = "tenant",
        optionD = "estate agent",
        correctOption = "D",
        explanation = "Evi hızlıca satabilmek için tutulan profesyonel emlakçı: 'estate agent'.",
        illustrationEmoji = "🗝️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q3_9",
        unitTitle = "Houses and home words",
        questionText = "9. _____ are getting worried about rising costs of insurance and property taxes.",
        optionA = "Real estate agents",
        optionB = "Homeowners",
        optionC = "Tenants",
        optionD = "Cracks",
        correctOption = "B",
        explanation = "Sigorta ve emlak vergilerinin artmasından endişe duyan konut sahipleri: 'Homeowners'.",
        illustrationEmoji = "🏡"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t10_q3_10",
        unitTitle = "Houses and home words",
        questionText = "10. The ___ refused to fix the heating system, despite the tenants' complaints.",
        optionA = "homebuyer",
        optionB = "estate agent",
        optionC = "landlord",
        optionD = "tenant",
        correctOption = "C",
        explanation = "Kiracıların şikayetlerine rağmen ısıtmayı tamir ettirmeyen mülk sahibi: 'landlord'.",
        illustrationEmoji = "🔑"
    )
)

// ==========================================
// B1+ Topic 11: Fears and phobias
// ==========================================

val b1pTopic11BlankFill1WordBank = listOf(
    "cold sweat", "conquer", "dread", "fright", "give you the creeps",
    "haunted", "horrified", "irrational", "petrified", "terrified"
)

val b1pTopic11BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t11_bf1_1",
        label = "1.",
        beforeBlank = "She was so intensely ",
        afterBlank = " of venomous snakes that she refused to walk through tall grass.",
        correctAnswer = "terrified",
        hintTr = "ödü kopmuş / aşırı korkmuş",
        emoji = "😱"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf1_2",
        label = "2.",
        beforeBlank = "He felt an overwhelming sensation of ",
        afterBlank = " as he walked toward the disciplinary hearing room.",
        correctAnswer = "dread",
        hintTr = "derin korku / endişeli bekleyiş",
        emoji = "⏳"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf1_3",
        label = "3.",
        beforeBlank = "The sudden honk of the delivery truck gave the sleeping kitten quite a ",
        afterBlank = ".",
        correctAnswer = "fright",
        hintTr = "ani korku / ürkme",
        emoji = "⚡"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf1_4",
        label = "4.",
        beforeBlank = "I woke up gasping in the middle of a nightmare, covered from head to toe in a ",
        afterBlank = ".",
        correctAnswer = "cold sweat",
        hintTr = "soğuk ter",
        emoji = "💧"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf1_5",
        label = "5.",
        beforeBlank = "Old creaking wooden floorboards in empty corridors can easily ",
        afterBlank = ".",
        correctAnswer = "give you the creeps",
        hintTr = "tüylerini ürpertmek / içini ürpertmek",
        emoji = "🥶"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf1_6",
        label = "6.",
        beforeBlank = "They visited an infamous ",
        afterBlank = " castle where tourists claimed to see moving shadows.",
        correctAnswer = "haunted",
        hintTr = "perili / tekinsiz",
        emoji = "🏚️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf1_7",
        label = "7.",
        beforeBlank = "Witnessing the terrible train collision left the onlookers deeply shocked and ",
        afterBlank = ".",
        correctAnswer = "horrified",
        hintTr = "dehşete kapılmış / şoke olmuş",
        emoji = "🫣"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf1_8",
        label = "8.",
        beforeBlank = "He was utterly ",
        afterBlank = " of speaking on a microphone in front of three hundred university peers.",
        correctAnswer = "petrified",
        hintTr = "taş kesilmiş / dehşete düşmüş",
        emoji = "😨"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf1_9",
        label = "9.",
        beforeBlank = "It takes systematic exposure therapy and patient guidance to ",
        afterBlank = " severe phobias.",
        correctAnswer = "conquer",
        hintTr = "korkusunu yenmek / üstesinden gelmek",
        emoji = "🏆"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf1_10",
        label = "10.",
        beforeBlank = "Refusing to touch yellow buttons on a shirt is an entirely ",
        afterBlank = " anxiety.",
        correctAnswer = "irrational",
        hintTr = "mantıksız / akıl dışı",
        emoji = "❌"
    )
)

val b1pTopic11BlankFill2WordBank = listOf(
    "arachnophobia", "chill", "claustrophobia", "fear of heights", "freaked out",
    "jump", "lose your nerve", "panic", "scared to death", "startle"
)

val b1pTopic11BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t11_bf2_1",
        label = "1.",
        beforeBlank = "His acute ",
        afterBlank = " prevents him from riding inside crowded windowless subway cars.",
        correctAnswer = "claustrophobia",
        hintTr = "klostrofobi / kapalı alan korkusu",
        emoji = "🚪"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf2_2",
        label = "2.",
        beforeBlank = "She suffered from extreme ",
        afterBlank = " and would faint if a tiny spider touched her hand.",
        correctAnswer = "arachnophobia",
        hintTr = "araknofobi / örümcek korkusu",
        emoji = "🕷️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf2_3",
        label = "3.",
        beforeBlank = "Standing on the glass viewing floor atop the skyscraper triggered his dormant ",
        afterBlank = ".",
        correctAnswer = "fear of heights",
        hintTr = "yükseklik korkusu",
        emoji = "🗼"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf2_4",
        label = "4.",
        beforeBlank = "The loud clap of thunder was so sudden and intense that it made everyone ",
        afterBlank = ".",
        correctAnswer = "jump",
        hintTr = "hoplatmak / yerinden sıçratmak",
        emoji = "⚡"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf2_5",
        label = "5.",
        beforeBlank = "I apologize; I didn't mean to ",
        afterBlank = " you while you were concentrating on your screen.",
        correctAnswer = "startle",
        hintTr = "irkiltmek / korkutmak",
        emoji = "😳"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf2_6",
        label = "6.",
        beforeBlank = "Try not to ",
        afterBlank = " when the emergency lights flicker off; keep walking calmly toward the exit.",
        correctAnswer = "panic",
        hintTr = "paniklemek / panik yapmak",
        emoji = "🚨"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf2_7",
        label = "7.",
        beforeBlank = "She completely ",
        afterBlank = " when she opened the kitchen pantry and saw a mouse scuttling away.",
        correctAnswer = "freaked out",
        hintTr = "çıldırmak / panikten kendini kaybetmek",
        emoji = "🤯"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf2_8",
        label = "8.",
        beforeBlank = "The diver stepped to the edge of the cliff but started to ",
        afterBlank = " at the sight of the crashing waves.",
        correctAnswer = "lose your nerve",
        hintTr = "cesaretini yitirmek / gözü yememek",
        emoji = "🧗"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf2_9",
        label = "9.",
        beforeBlank = "An eerie whispered voice coming from the empty attic sent a cold ",
        afterBlank = " through the room.",
        correctAnswer = "chill",
        hintTr = "ürperti / titreme",
        emoji = "🥶"
    ),
    BlankFillItem(
        id = "cefr_b1p_t11_bf2_10",
        label = "10.",
        beforeBlank = "He was ",
        afterBlank = " when the wooden suspension bridge started creaking and swaying violently.",
        correctAnswer = "scared to death",
        hintTr = "ölümüne korkmuş / ödü patlamış",
        emoji = "💀"
    )
)

val b1pTopic11InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "1. Looking down from the edge of the eighty-story glass balcony was absolutely ",
        optionA = "terrifying",
        optionB = "irrational",
        correctOption = "terrifying",
        suffix = ".",
        emoji = "⚡",
        promptHint = "Seksen katlı balkon kenarından aşağı bakmanın dehşet verici olması: 'terrifying'."
    ),
    InlineChoiceItem(
        prefix = "2. He has suffered from severe ",
        optionA = "claustrophobia",
        optionB = "chill",
        correctOption = "claustrophobia",
        suffix = " for years and refuses to step inside elevators.",
        emoji = "🚪",
        promptHint = "Asansör gibi dar ve kapalı alanlara girememe korkusu: 'claustrophobia'."
    ),
    InlineChoiceItem(
        prefix = "3. A sudden loud bang behind the door caused her to ",
        optionA = "jump",
        optionB = "panic",
        correctOption = "jump",
        suffix = " in surprise.",
        emoji = "⚡",
        promptHint = "Beklenmedik yüksek ses yüzünden yerinden sıçramak: 'make someone jump'."
    ),
    InlineChoiceItem(
        prefix = "4. The eerie abandoned hospital with broken windows really gives me the ",
        optionA = "creeps",
        optionB = "phobia",
        correctOption = "creeps",
        suffix = ".",
        emoji = "🥶",
        promptHint = "İnsanın içini ürpertmek ve tüylerini diken diken etmek: 'give someone the creeps'."
    ),
    InlineChoiceItem(
        prefix = "5. She stood on the high diving board for five minutes, but finally lost her ",
        optionA = "nerve",
        optionB = "fright",
        correctOption = "nerve",
        suffix = " and climbed back down.",
        emoji = "🧗",
        promptHint = "Tam atlayacakken son anda cesaretini yitirmek: 'lose your nerve'."
    ),
    InlineChoiceItem(
        prefix = "6. Local teenagers dared each other to spend midnight inside the abandoned ",
        optionA = "haunted",
        optionB = "panicky",
        correctOption = "haunted",
        suffix = " house.",
        emoji = "🏚️",
        promptHint = "İçinde hayaletlerin dolaştığına inanılan tekinsiz ev: 'haunted house'."
    ),
    InlineChoiceItem(
        prefix = "7. He broke out in a ",
        optionA = "cold sweat",
        optionB = "dread",
        correctOption = "cold sweat",
        suffix = " when he heard heavy footsteps creeping up the wooden staircase.",
        emoji = "💧",
        promptHint = "Ani ve yoğun korkuyla vücuttan soğuk terler boşanması: 'break out in a cold sweat'."
    ),
    InlineChoiceItem(
        prefix = "8. Seeing an enormous hairy tarantula on the wall left her completely ",
        optionA = "petrified",
        optionB = "scary",
        correctOption = "petrified",
        suffix = " with fear.",
        emoji = "😱",
        promptHint = "Korkudan adeta donup kaskatı kesilmek: 'petrified with fear'."
    ),
    InlineChoiceItem(
        prefix = "9. It is totally ",
        optionA = "irrational",
        optionB = "frightening",
        correctOption = "irrational",
        suffix = " to be terrified of harmless little ladybugs.",
        emoji = "❌",
        promptHint = "Uğur böceği gibi zararsız bir canlıdan korkmanın mantık dışı olması: 'irrational'."
    ),
    InlineChoiceItem(
        prefix = "10. With the help of a clinical therapist, he managed to ",
        optionA = "conquer",
        optionB = "spook",
        correctOption = "conquer",
        suffix = " his childhood fear of open water.",
        emoji = "🏆",
        promptHint = "Korkusunu yenip üstesinden gelmek: 'conquer / overcome a fear'."
    )
)

val b1pTopic11InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "1. I am terribly ",
        optionA = "frightened",
        optionB = "frightening",
        correctOption = "frightened",
        suffix = " of large aggressive dogs barking behind flimsy metal gates.",
        emoji = "😨",
        promptHint = "Köpeklerden korkmuş olmak kişisel his olarak 'frightened of' şeklindedir."
    ),
    InlineChoiceItem(
        prefix = "2. When the fire alarm shrieked unexpectedly, several shoppers began to ",
        optionA = "panic",
        optionB = "scare",
        correctOption = "panic",
        suffix = " and run toward the doors.",
        emoji = "🚨",
        promptHint = "Yangın alarmı çalınca sağduyuyu kaybedip telaşla paniklemek: 'panic'."
    ),
    InlineChoiceItem(
        prefix = "3. My brother tried to ",
        optionA = "startle",
        optionB = "lose his nerve",
        correctOption = "startle",
        suffix = " me by hiding behind the dark doorway wearing a rubber mask.",
        emoji = "😳",
        promptHint = "Kapı arkasına saklanarak birini aniden irkiltip korkutmak: 'startle'."
    ),
    InlineChoiceItem(
        prefix = "4. She screamed and totally ",
        optionA = "freaked",
        optionB = "conquered",
        correctOption = "freaked",
        suffix = " out when she felt a slimy frog land on her bare foot.",
        emoji = "🤯",
        promptHint = "Ayağına kurbağa değince aşırı panikleyip çığlık çığlığa kendini kaybetmek: 'freaked out'."
    ),
    InlineChoiceItem(
        prefix = "5. A deep sense of ",
        optionA = "dread",
        optionB = "fright",
        correctOption = "dread",
        suffix = " overwhelmed him as he walked toward the principal's examination office.",
        emoji = "⏳",
        promptHint = "Müdürün odasına giderken hissedilen derin endişeli korku ve çekince: 'dread'."
    ),
    InlineChoiceItem(
        prefix = "6. Anyone who suffers from ",
        optionA = "arachnophobia",
        optionB = "claustrophobia",
        correctOption = "arachnophobia",
        suffix = " will scream and run out of the room at the sight of a cobweb.",
        emoji = "🕷️",
        promptHint = "Örümcek ve ağlarından ölümüne korkma rahatsızlığı: 'arachnophobia'."
    ),
    InlineChoiceItem(
        prefix = "7. Watching the supernatural horror movie sent an icy ",
        optionA = "chill",
        optionB = "bogey",
        correctOption = "chill",
        suffix = " down my spine.",
        emoji = "🥶",
        promptHint = "Korkudan omurga boyunca ürperti hissetmek: 'send a chill down someone's spine'."
    ),
    InlineChoiceItem(
        prefix = "8. He was scared to ",
        optionA = "death",
        optionB = "terror",
        correctOption = "death",
        suffix = " when the car's brakes suddenly failed on the icy mountain slope.",
        emoji = "💀",
        promptHint = "Frenler tutmayınca ölümüne korkmak: 'scared to death'."
    ),
    InlineChoiceItem(
        prefix = "9. Dark, narrow underground tunnels can be very ",
        optionA = "scary",
        optionB = "afraid",
        correctOption = "scary",
        suffix = " for young children.",
        emoji = "⚠️",
        promptHint = "Tünellerin korkutucu nitelikte olması durumunda 'scary' sıfatı kullanılır."
    ),
    InlineChoiceItem(
        prefix = "10. Don't worry; the story about the forest ",
        optionA = "bogeyman",
        optionB = "terror",
        correctOption = "bogeyman",
        suffix = " is just an imaginary tale told to stop kids from wandering off.",
        emoji = "👹",
        promptHint = "Çocukları uslu tutmak için anlatılan hayali öcü/canavar: 'bogeyman'."
    )
)

val b1pTopic11TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q1_1",
        unitTitle = "Fears and phobias",
        questionText = "1. An extreme, pathological fear of enclosed or tight physical spaces is known as _____.",
        optionA = "claustrophobia",
        optionB = "arachnophobia",
        optionC = "fear of heights",
        optionD = "bogey",
        correctOption = "A",
        explanation = "Asansör ve tünel gibi dar, kapalı alanlara karşı duyulan patolojik fobi 'claustrophobia'dır.",
        illustrationEmoji = "🚪"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q1_2",
        unitTitle = "Fears and phobias",
        questionText = "2. When a person experiences overwhelming terror to the point of being paralyzed and unable to move, they are _____.",
        optionA = "petrified",
        optionB = "panicky",
        optionC = "irrational",
        optionD = "scary",
        correctOption = "A",
        explanation = "Aşırı korkudan hareket edemez hale gelip taş kesilmek 'petrified' sıfatı ile tanımlanır.",
        illustrationEmoji = "😱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q1_3",
        unitTitle = "Fears and phobias",
        questionText = "3. A physiological reaction where cold perspiration covers the skin due to acute fright is breaking out in a _____.",
        optionA = "cold sweat",
        optionB = "chill",
        optionC = "dread",
        optionD = "fright",
        correctOption = "A",
        explanation = "Yoğun dehşet anında vücudun soğuk ter dökmesi: 'break out in a cold sweat'.",
        illustrationEmoji = "💧"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q1_4",
        unitTitle = "Fears and phobias",
        questionText = "4. To suddenly lose all courage and resolve right before performing a challenging act is to lose your _____.",
        optionA = "nerve",
        optionB = "phobia",
        optionC = "fright",
        optionD = "chill",
        correctOption = "A",
        explanation = "Zor bir eylemin hemen eşiğinde korkuya kapılıp cesaretini yitirmek: 'lose your nerve'.",
        illustrationEmoji = "🧗"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q1_5",
        unitTitle = "Fears and phobias",
        questionText = "5. To cause someone to experience an unpleasant, creepy sensation of disgust or eerie unease is to give them the _____.",
        optionA = "creeps",
        optionB = "bogeys",
        optionC = "dreads",
        optionD = "terrors",
        correctOption = "A",
        explanation = "Bir şeyin insanın tüylerini ürpertmesi ve içinde tekinsiz bir tiksinti uyandırması: 'give someone the creeps'.",
        illustrationEmoji = "🐍"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q1_6",
        unitTitle = "Fears and phobias",
        questionText = "6. A dwelling widely believed to be inhabited by lingering spirits or ghosts is a _____ house.",
        optionA = "haunted",
        optionB = "panicky",
        optionC = "petrified",
        optionD = "terrified",
        correctOption = "A",
        explanation = "İçinde hayalet ve ruhların dolaştığı rivayet edilen perili ev: 'haunted house'.",
        illustrationEmoji = "🏚️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q1_7",
        unitTitle = "Fears and phobias",
        questionText = "7. An acute, excessive, and illogical psychological fear of a specific object or situation is a _____.",
        optionA = "phobia",
        optionB = "dread",
        optionC = "nerve",
        optionD = "jump",
        correctOption = "A",
        explanation = "Belirli bir nesneye veya duruma yönelik akıl dışı yoğun korku ve fobi: 'phobia'.",
        illustrationEmoji = "🧠"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q1_8",
        unitTitle = "Fears and phobias",
        questionText = "8. To successfully defeat and eliminate a persistent emotional fear over time is to _____ it.",
        optionA = "overcome",
        optionB = "spook",
        optionC = "freak",
        optionD = "startle",
        correctOption = "A",
        explanation = "Süregelen bir korkunun üstesinden gelip onu alt etmek: 'overcome / conquer a fear'.",
        illustrationEmoji = "🏆"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q1_9",
        unitTitle = "Fears and phobias",
        questionText = "9. An acute, specific psychological phobia directed towards spiders is termed _____.",
        optionA = "arachnophobia",
        optionB = "claustrophobia",
        optionC = "fear of heights",
        optionD = "terror",
        correctOption = "A",
        explanation = "Örümceklere karşı duyulan yoğun ve istemsiz fobiye 'arachnophobia' (araknofobi) denir.",
        illustrationEmoji = "🕷️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q1_10",
        unitTitle = "Fears and phobias",
        questionText = "10. Something that produces intense dread or severe distress because of its alarming nature is described as _____.",
        optionA = "terrifying",
        optionB = "terrified",
        optionC = "petrified",
        optionD = "horrified",
        correctOption = "A",
        explanation = "İnsana dehşet ve aşırı korku aşılayan korkutucu durumlar 'terrifying' sıfatı ile nitelenir.",
        illustrationEmoji = "⚡"
    )
)

val b1pTopic11TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q2_1",
        unitTitle = "Fears and phobias",
        questionText = "1. An irrational fear of elevated viewpoints, balconies, and steep mountain drops is a _____.",
        optionA = "fear of heights",
        optionB = "claustrophobia",
        optionC = "arachnophobia",
        optionD = "cold sweat",
        correctOption = "A",
        explanation = "Yüksek yerlere çıkmaktan veya aşağı bakmaktan korkma durumu: 'fear of heights' (yükseklik korkusu).",
        illustrationEmoji = "🗼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q2_2",
        unitTitle = "Fears and phobias",
        questionText = "2. An intense, chronic feeling of anticipatory apprehension regarding an upcoming event is _____.",
        optionA = "dread",
        optionB = "startle",
        optionC = "nerve",
        optionD = "freak",
        correctOption = "A",
        explanation = "Gelecekteki nahoş bir olaya dair duyulan derin içsel endişe ve korku 'dread' olarak adlandırılır.",
        illustrationEmoji = "⏳"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q2_3",
        unitTitle = "Fears and phobias",
        questionText = "3. To make someone suddenly flinch, jump, or feel surprised by an unexpected noise is to _____ them.",
        optionA = "startle",
        optionB = "overcome",
        optionC = "conquer",
        optionD = "lose",
        correctOption = "A",
        explanation = "Beklenmedik bir hareket veya sesle birini aniden irkiltmek: 'startle'.",
        illustrationEmoji = "😳"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q2_4",
        unitTitle = "Fears and phobias",
        questionText = "4. To react with extreme, uncalibrated panic, shock, or irrational agitation is to _____ out.",
        optionA = "freak",
        optionB = "jump",
        optionC = "lose",
        optionD = "chill",
        correctOption = "A",
        explanation = "Panik, korku veya şaşkınlıkla aşırı tepki verip çıldırmak: 'freak out'.",
        illustrationEmoji = "🤯"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q2_5",
        unitTitle = "Fears and phobias",
        questionText = "5. An imaginary monstrous figure frequently cited in folklore to frighten disobedient youngsters is the _____.",
        optionA = "bogeyman",
        optionB = "phantom",
        optionC = "arachnid",
        optionD = "nerve",
        correctOption = "A",
        explanation = "Yaramaz çocukları korkutmak için uydurulan efsanevi öcü figürü: 'bogeyman'.",
        illustrationEmoji = "👹"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q2_6",
        unitTitle = "Fears and phobias",
        questionText = "6. To behave in a frantic, hurried manner without clear thinking during an emergency is being _____.",
        optionA = "panicky",
        optionB = "sensible",
        optionC = "down-to-earth",
        optionD = "calm",
        correctOption = "A",
        explanation = "Acil durumlarda sağduyulu düşünemeyip telaşlı ve panik içinde davranma hali: 'panicky'.",
        illustrationEmoji = "😰"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q2_7",
        unitTitle = "Fears and phobias",
        questionText = "7. A sudden, momentary shock or abrupt sensation of alarm caused by an unexpected stimulus is a _____.",
        optionA = "fright",
        optionB = "dread",
        optionC = "phobia",
        optionD = "bogey",
        correctOption = "A",
        explanation = "Aniden ortaya çıkan irkilme ve kısa süreli korku dalgası 'fright' adını alır.",
        illustrationEmoji = "⚡"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q2_8",
        unitTitle = "Fears and phobias",
        questionText = "8. A sudden shuddering sensation of cold or shivers triggered by fear or apprehension is a _____.",
        optionA = "chill",
        optionB = "sweat",
        optionC = "jump",
        optionD = "phobia",
        correctOption = "A",
        explanation = "Korku ve ürpertiyle vücuda giren ani titreme ve ürperme: 'chill'.",
        illustrationEmoji = "🥶"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q2_9",
        unitTitle = "Fears and phobias",
        questionText = "9. Beliefs or anxieties that have no grounding in factual reality or logic are classified as _____.",
        optionA = "irrational",
        optionB = "sensible",
        optionC = "practical",
        optionD = "calm",
        correctOption = "A",
        explanation = "Gerçeklikle veya mantıkla bağdaşmayan anlamsız korkular 'irrational' (mantık dışı) kabul edilir.",
        illustrationEmoji = "❌"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q2_10",
        unitTitle = "Fears and phobias",
        questionText = "10. To frighten someone in an eerie, supernatural, or slightly unsettling manner is to _____ them.",
        optionA = "spook",
        optionB = "conquer",
        optionC = "overcome",
        optionD = "chill",
        correctOption = "A",
        explanation = "Birini hayaletsi, tekinsiz veya gizemli hikayelerle ürkütüp korkutmak: 'spook'.",
        illustrationEmoji = "👻"
    )
)

val b1pTopic11TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q3_1",
        unitTitle = "Fears and phobias",
        questionText = "1. The idea of touching a snake fills me with _____.",
        optionA = "afraid",
        optionB = "terror",
        optionC = "chills",
        optionD = "phobia",
        correctOption = "B",
        explanation = "Yılana dokunma düşüncesinin içe yoğun bir dehşet doldurması: 'fills me with terror'.",
        illustrationEmoji = "😱"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q3_2",
        unitTitle = "Fears and phobias",
        questionText = "2. Matt tried to _____ his younger brother by reading him a scary ghost story.",
        optionA = "fright",
        optionB = "overcome",
        optionC = "spook",
        optionD = "fear",
        correctOption = "C",
        explanation = "Korkunç bir hayalet hikayesi okuyarak kardeşini ürkütmek: 'spook'.",
        illustrationEmoji = "👻"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q3_3",
        unitTitle = "Fears and phobias",
        questionText = "3. As a child, my _____ prevented me from climbing trees with my friends.",
        optionA = "claustrophobia",
        optionB = "chills",
        optionC = "cold sweat",
        optionD = "fear of heights",
        correctOption = "D",
        explanation = "Ağaca tırmanmaya engel olan yükseklik korkusu: 'fear of heights'.",
        illustrationEmoji = "🗼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q3_4",
        unitTitle = "Fears and phobias",
        questionText = "4. My sister’s feather _____ means we can’t have a pet bird.",
        optionA = "terror",
        optionB = "fright",
        optionC = "arachnophobia",
        optionD = "phobia",
        correctOption = "D",
        explanation = "Kuş tüyüne karşı duyulan mantıksız yoğun fobi: 'feather phobia'.",
        illustrationEmoji = "💉"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q3_5",
        unitTitle = "Fears and phobias",
        questionText = "5. Your fear is completely _____! A tiny mouse can’t hurt you.",
        optionA = "irrational",
        optionB = "panicky",
        optionC = "scary",
        optionD = "terrified",
        correctOption = "A",
        explanation = "Minik bir farenin zarar veremeyeceğini belirten, mantık dışı korku: 'irrational'.",
        illustrationEmoji = "❌"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q3_6",
        unitTitle = "Fears and phobias",
        questionText = "6. I wanted to tell my boss what I really thought, but I _____ and kept quiet.",
        optionA = "freaked out",
        optionB = "lost my nerve",
        optionC = "overcame",
        optionD = "startled",
        correctOption = "B",
        explanation = "Patrona gerçekleri söyleyecekken cesaretini yitirip vazgeçmek: 'lost my nerve'.",
        illustrationEmoji = "🧗"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q3_7",
        unitTitle = "Fears and phobias",
        questionText = "7. Karen is _____ of most insects, especially bees.",
        optionA = "scary",
        optionB = "panicky",
        optionC = "afraid",
        optionD = "frightening",
        correctOption = "C",
        explanation = "Böceklerden korkmak 'be afraid of' yapısıyla kullanılır.",
        illustrationEmoji = "😨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q3_8",
        unitTitle = "Fears and phobias",
        questionText = "8. When there is a serious accident, most people _____ and don't react.",
        optionA = "panic",
        optionB = "startle",
        optionC = "get the chills",
        optionD = "break into a cold sweat",
        correctOption = "A",
        explanation = "Ciddi bir kaza anında insanların panikleyip donup kalması: 'panic'.",
        illustrationEmoji = "🚨"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q3_9",
        unitTitle = "Fears and phobias",
        questionText = "9. I suffer from _____, so I find small elevators and other small spaces very frightening.",
        optionA = "arachnophobia",
        optionB = "fear of heights",
        optionC = "claustrophobia",
        optionD = "cold sweat",
        correctOption = "C",
        explanation = "Küçük asansör ve dar mekanlarda yaşanan kapalı alan korkusu: 'claustrophobia'.",
        illustrationEmoji = "🚪"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t11_q3_10",
        unitTitle = "Fears and phobias",
        questionText = "10. Oh gosh! You _____! I didn’t know you were at home.",
        optionA = "gave me the creeps",
        optionB = "made me jump",
        optionC = "conquered",
        optionD = "overcame",
        correctOption = "B",
        explanation = "Farkında olmadan birini aniden korkutup yerinden hoplatmak/sıçratmak: 'made me jump'.",
        illustrationEmoji = "⚡"
    )
)

// ============================================================================
// B1+ TOPIC 12: The animal world (Hayvanlar Alemi, Yaban Hayatı ve Koruma)
// ============================================================================

val b1pTopic12BlankFill1WordBank = listOf(
    "captivity", "cruelty-free", "endangered", "extinct", "kennel",
    "mammals", "nature reserve", "poaching", "predator", "prey"
)

val b1pTopic12BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t12_bf1_1",
        label = "Cümle 1",
        beforeBlank = "Whales, dolphins, and bats share a common biological trait; they are all warm-blooded ",
        afterBlank = ".",
        correctAnswer = "mammals",
        hintTr = "memeliler",
        emoji = "🐬"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf1_2",
        label = "Cümle 2",
        beforeBlank = "The silent snowy owl is a lethal nocturnal ",
        afterBlank = " hunting across open meadows.",
        correctAnswer = "predator",
        hintTr = "yırtıcı / avcı",
        emoji = "🦉"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf1_3",
        label = "Cümle 3",
        beforeBlank = "A camouflaged chameleon sits motionless on leaves waiting for unwitting insect ",
        afterBlank = " to pass by.",
        correctAnswer = "prey",
        hintTr = "av",
        emoji = "🦗"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf1_4",
        label = "Cümle 4",
        beforeBlank = "Saber-toothed cats became ",
        afterBlank = " thousands of years ago at the end of the last ice age.",
        correctAnswer = "extinct",
        hintTr = "nesli tükenmiş",
        emoji = "🦤"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf1_5",
        label = "Cümle 5",
        beforeBlank = "International treaties impose strict trade embargoes to safeguard ",
        afterBlank = " black rhinos.",
        correctAnswer = "endangered",
        hintTr = "nesli tehlikedeki",
        emoji = "🦏"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf1_6",
        label = "Cümle 6",
        beforeBlank = "Hikers must remain on marked boardwalks when exploring the coastal ",
        afterBlank = ".",
        correctAnswer = "nature reserve",
        hintTr = "doğa koruma alanı",
        emoji = "🏞️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf1_7",
        label = "Cümle 7",
        beforeBlank = "We reserved a clean heated suite at the pet ",
        afterBlank = " for our two spaniels.",
        correctAnswer = "kennel",
        hintTr = "köpek pansiyonu",
        emoji = "🏠"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf1_8",
        label = "Cümle 8",
        beforeBlank = "Heavily armed wildlife park rangers risk their lives combatting illegal commercial ",
        afterBlank = ".",
        correctAnswer = "poaching",
        hintTr = "kaçak avlanma",
        emoji = "🛡️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf1_9",
        label = "Cümle 9",
        beforeBlank = "Orcas kept in narrow aquarium tanks suffer psychological depression from lifelong ",
        afterBlank = ".",
        correctAnswer = "captivity",
        hintTr = "esaret / tutsaklık",
        emoji = "⛓️"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf1_10",
        label = "Cümle 10",
        beforeBlank = "The brand pledged that all its shampoos and deodorants are completely ",
        afterBlank = ".",
        correctAnswer = "cruelty-free",
        hintTr = "hayvanlar üzerinde test edilmemiş",
        emoji = "🐰"
    )
)

val b1pTopic12BlankFill2WordBank = listOf(
    "breed", "lay eggs", "overfishing", "pests", "put down",
    "reptiles", "scavengers", "shrinking habitat", "slaughter", "tame"
)

val b1pTopic12BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b1p_t12_bf2_1",
        label = "Cümle 1",
        beforeBlank = "Desert ",
        afterBlank = " like iguanas and tortoises regulate their body heat by basking on warm rocks.",
        correctAnswer = "reptiles",
        hintTr = "sürüngenler",
        emoji = "🦎"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf2_2",
        label = "Cümle 2",
        beforeBlank = "Flocks of marabou storks act as efficient savannah ",
        afterBlank = " by consuming carcass remains.",
        correctAnswer = "scavengers",
        hintTr = "leş yiyiciler",
        emoji = "🦅"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf2_3",
        label = "Cümle 3",
        beforeBlank = "Farmers use natural ladybugs instead of toxic insecticides to eliminate aphid ",
        afterBlank = ".",
        correctAnswer = "pests",
        hintTr = "zararlılar / haşereler",
        emoji = "🐞"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf2_4",
        label = "Cümle 4",
        beforeBlank = "Depleted cod stocks in the Atlantic Ocean provide a clear warning against relentless ",
        afterBlank = ".",
        correctAnswer = "overfishing",
        hintTr = "aşırı balık avlama",
        emoji = "🎣"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf2_5",
        label = "Cümle 5",
        beforeBlank = "Deforestation driven by palm oil plantations creates a disastrous ",
        afterBlank = " for native tigers.",
        correctAnswer = "shrinking habitat",
        hintTr = "daralan yaşam alanı",
        emoji = "📉"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf2_6",
        label = "Cümle 6",
        beforeBlank = "Agricultural colleges teach modern techniques to select and ",
        afterBlank = " resilient dairy cows.",
        correctAnswer = "breed",
        hintTr = "yetiştirmek / üretmek",
        emoji = "🐄"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf2_7",
        label = "Cümle 7",
        beforeBlank = "It takes generations of patient handling to ",
        afterBlank = " formerly wild mustangs.",
        correctAnswer = "tame",
        hintTr = "evcilleştirmek",
        emoji = "🐎"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf2_8",
        label = "Cümle 8",
        beforeBlank = "The veterinarian sadly advised the horse owner to ",
        afterBlank = " the injured mare after a severe leg fracture.",
        correctAnswer = "put down",
        hintTr = "uyutmak / acısızca son vermek",
        emoji = "💉"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf2_9",
        label = "Cümle 9",
        beforeBlank = "Traditional butcher houses must obey strict hygiene rules whenever they ",
        afterBlank = " cattle for beef.",
        correctAnswer = "slaughter",
        hintTr = "kesmek / kesim yapmak",
        emoji = "🥩"
    ),
    BlankFillItem(
        id = "cefr_b1p_t12_bf2_10",
        label = "Cümle 10",
        beforeBlank = "In early spring, mallard ducks line their ground depressions with soft down to ",
        afterBlank = " safely.",
        correctAnswer = "lay eggs",
        hintTr = "yumurtlamak",
        emoji = "🪺"
    )
)

val b1pTopic12InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "Warm-blooded animals that nurse their offspring with milk belong to the class of ",
        optionA = "mammals",
        optionB = "reptiles",
        correctOption = "mammals",
        suffix = ".",
        emoji = "🥛",
        promptHint = "memeliler"
    ),
    InlineChoiceItem(
        prefix = "Mice, rats, hamsters, and squirrels have chisel-like front teeth and are classified as ",
        optionA = "rodents",
        optionB = "scavengers",
        correctOption = "rodents",
        suffix = ".",
        emoji = "🐹",
        promptHint = "kemirgenler"
    ),
    InlineChoiceItem(
        prefix = "The cheetah sprinted across the savanna to chase down its agile ",
        optionA = "prey",
        optionB = "predator",
        correctOption = "prey",
        suffix = ".",
        emoji = "🦌",
        promptHint = "av"
    ),
    InlineChoiceItem(
        prefix = "Hyenas and vultures act as nature's clean-up crew because they are ",
        optionA = "scavengers",
        optionB = "pets",
        correctOption = "scavengers",
        suffix = ".",
        emoji = "🦅",
        promptHint = "leş yiyiciler"
    ),
    InlineChoiceItem(
        prefix = "The dodo bird and the Tasmanian tiger are famous examples of an ",
        optionA = "extinct",
        optionB = "endangered",
        correctOption = "extinct",
        suffix = " species.",
        emoji = "🦤",
        promptHint = "nesli tükenmiş"
    ),
    InlineChoiceItem(
        prefix = "We boarded our golden retriever at a comfortable licensed ",
        optionA = "kennel",
        optionB = "nature reserve",
        correctOption = "kennel",
        suffix = " while we traveled abroad.",
        emoji = "🏠",
        promptHint = "köpek pansiyonu"
    ),
    InlineChoiceItem(
        prefix = "Forest rangers patrol the perimeter daily to stop armed gangs from ",
        optionA = "poaching",
        optionB = "breeding",
        correctOption = "poaching",
        suffix = " rhinos for horns.",
        emoji = "🦏",
        promptHint = "kaçak avlanma"
    ),
    InlineChoiceItem(
        prefix = "Many conscious shoppers prefer cosmetics carrying a certified ",
        optionA = "cruelty-free",
        optionB = "extinct",
        correctOption = "cruelty-free",
        suffix = " bunny logo.",
        emoji = "🐰",
        promptHint = "hayvanlar üzerinde test edilmemiş"
    ),
    InlineChoiceItem(
        prefix = "The old dog was suffering from advanced bone cancer and had to be peacefully ",
        optionA = "put down",
        optionB = "tamed",
        correctOption = "put down",
        suffix = ".",
        emoji = "💉",
        promptHint = "uyutulmak"
    ),
    InlineChoiceItem(
        prefix = "During spring mornings, swallows gather dry twigs and mud to ",
        optionA = "nest",
        optionB = "slaughter",
        correctOption = "nest",
        suffix = " under roof eaves.",
        emoji = "🪺",
        promptHint = "yuva yapmak"
    )
)

val b1pTopic12InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "Cold-blooded creatures like lizards, iguanas, and desert snakes belong to ",
        optionA = "reptiles",
        optionB = "mammals",
        correctOption = "reptiles",
        suffix = ".",
        emoji = "🦎",
        promptHint = "sürüngenler"
    ),
    InlineChoiceItem(
        prefix = "An aggressive hawk diving from the sky to catch field mice is a formidable ",
        optionA = "predator",
        optionB = "pest",
        correctOption = "predator",
        suffix = ".",
        emoji = "🦅",
        promptHint = "yırtıcı / avcı"
    ),
    InlineChoiceItem(
        prefix = "Insects that devour agricultural crops and destroy harvest yields are treated as agricultural ",
        optionA = "pests",
        optionB = "scavengers",
        correctOption = "pests",
        suffix = ".",
        emoji = "🐛",
        promptHint = "tarımsal zararlılar"
    ),
    InlineChoiceItem(
        prefix = "Mountain gorillas and giant pandas are legally protected because they are an ",
        optionA = "endangered",
        optionB = "extinct",
        correctOption = "endangered",
        suffix = " species.",
        emoji = "🐼",
        promptHint = "nesli tehlikedeki tür"
    ),
    InlineChoiceItem(
        prefix = "Six hundred hectares of untouched pine forest were designated as an official ",
        optionA = "nature reserve",
        optionB = "kennel",
        correctOption = "nature reserve",
        suffix = ".",
        emoji = "🏞️",
        promptHint = "doğa koruma alanı"
    ),
    InlineChoiceItem(
        prefix = "A rescue volunteer brought the abandoned, shivering puppy to the municipal ",
        optionA = "animal shelter",
        optionB = "fur trade",
        correctOption = "animal shelter",
        suffix = ".",
        emoji = "🐕",
        promptHint = "hayvan bakımevi"
    ),
    InlineChoiceItem(
        prefix = "Industrial trawlers pulling miles of nylon nets caused severe ",
        optionA = "overfishing",
        optionB = "poaching",
        correctOption = "overfishing",
        suffix = " across the North Sea.",
        emoji = "🎣",
        promptHint = "aşırı balık avlama"
    ),
    InlineChoiceItem(
        prefix = "Logging companies cutting down rainforest timber cause a rapidly ",
        optionA = "shrinking habitat",
        optionB = "cruelty-free",
        correctOption = "shrinking habitat",
        suffix = " for orangutans.",
        emoji = "📉",
        promptHint = "daralan yaşam alanı"
    ),
    InlineChoiceItem(
        prefix = "A tiger born inside a concrete cage has spent its entire miserable existence in ",
        optionA = "captivity",
        optionB = "the wild",
        correctOption = "captivity",
        suffix = ".",
        emoji = "⛓️",
        promptHint = "esaret / tutsaklık"
    ),
    InlineChoiceItem(
        prefix = "Female sea turtles drag themselves onto sandy beaches at midnight to ",
        optionA = "lay eggs",
        optionB = "tame",
        correctOption = "lay eggs",
        suffix = " in deep pits.",
        emoji = "🥚",
        promptHint = "yumurtlamak"
    )
)

val b1pTopic12TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q1_1",
        unitTitle = "The animal world",
        questionText = "1. A vertebrate animal distinguished by fur or hair and females producing milk for offspring is a _____.",
        optionA = "mammal",
        optionB = "reptile",
        optionC = "rodent",
        optionD = "scavenger",
        correctOption = "A",
        explanation = "Yavrularını sütle besleyen, tüylü omurgalı canlılar memelilerdir (mammal).",
        illustrationEmoji = "🥛"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q1_2",
        unitTitle = "The animal world",
        questionText = "2. A carnivore that actively tracks, hunts, ambushes, and kills other living animals for sustenance is a _____.",
        optionA = "predator",
        optionB = "prey",
        optionC = "scavenger",
        optionD = "pest",
        correctOption = "A",
        explanation = "Diğer hayvanları avlayarak beslenen yırtıcı veya avcı hayvan: 'predator'.",
        illustrationEmoji = "🐺"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q1_3",
        unitTitle = "The animal world",
        questionText = "3. A biological taxon or animal group that has entirely died out with no living survivors left on Earth is _____.",
        optionA = "extinct",
        optionB = "endangered",
        optionC = "rare",
        optionD = "captive",
        correctOption = "A",
        explanation = "Dünya üzerinde hiçbir yaşayan bireyi kalmamış, nesli tamamen tükenmiş tür: 'extinct'.",
        illustrationEmoji = "🦤"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q1_4",
        unitTitle = "The animal world",
        questionText = "4. A small South American rodent kept as a child's pet, or metaphorically a test subject in research, is a _____.",
        optionA = "guinea pig",
        optionB = "vulture",
        optionC = "lizard",
        optionD = "predator",
        correctOption = "A",
        explanation = "Hem evcil kobay faresi hem de deneylerde denek anlamında kullanılan sözcük: 'guinea pig'.",
        illustrationEmoji = "🐹"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q1_5",
        unitTitle = "The animal world",
        questionText = "5. A secure facility providing lifelong care and rehabilitation to rescued mistreated farm animals is an _____.",
        optionA = "animal sanctuary",
        optionB = "nature reserve",
        optionC = "kennel",
        optionD = "extinct species",
        correctOption = "A",
        explanation = "Kurtarılan ve bakıma muhtaç hayvanlara ömür boyu güvenli sığınak sağlayan yer: 'animal sanctuary'.",
        illustrationEmoji = "🐴"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q1_6",
        unitTitle = "The animal world",
        questionText = "6. The illegal, clandestine killing or capturing of wildlife in violation of sovereign conservation laws is _____.",
        optionA = "poaching",
        optionB = "breeding",
        optionC = "nesting",
        optionD = "taming",
        correctOption = "A",
        explanation = "Yasalara aykırı olarak yabani hayvanları gizlice avlama eylemi: 'poaching' (kaçak avcılık).",
        illustrationEmoji = "🦏"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q1_7",
        unitTitle = "The animal world",
        questionText = "7. Products developed and manufactured without subjecting live laboratory animals to toxicity testing are _____.",
        optionA = "cruelty-free",
        optionB = "extinct",
        optionC = "captive",
        optionD = "endangered",
        correctOption = "A",
        explanation = "Hayvanlar üzerinde test ve deney yapılmadan üretilen ürünler: 'cruelty-free'.",
        illustrationEmoji = "🐰"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q1_8",
        unitTitle = "The animal world",
        questionText = "8. To humanely end the suffering of a critically sick or incapacitated animal using veterinary euthanasia is to _____ it.",
        optionA = "put down",
        optionB = "tame",
        optionC = "breed",
        optionD = "nest",
        correctOption = "A",
        explanation = "Ağır hasta veya acı çeken bir hayvanı veteriner hekimce acısız şekilde uyutmak: 'put down'.",
        illustrationEmoji = "💉"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q1_9",
        unitTitle = "The animal world",
        questionText = "9. The biological avian process of constructing an organic shelter out of twigs, feathers, and mud is to _____.",
        optionA = "nest",
        optionB = "lay eggs",
        optionC = "tame",
        optionD = "slaughter",
        correctOption = "A",
        explanation = "Kuşların dal, yaprak ve çamurla kendilerine yuva yapması eylemi: 'nest'.",
        illustrationEmoji = "🪺"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q1_10",
        unitTitle = "The animal world",
        questionText = "10. Animals like vultures and hyenas that feed primarily on the decaying carcasses of dead beasts are _____.",
        optionA = "scavengers",
        optionB = "predators",
        optionC = "rodents",
        optionD = "reptiles",
        correctOption = "A",
        explanation = "Ölü hayvan bedenleri ve leşlerle beslenen temizlikçi canlılar: 'scavengers' (leş yiyiciler).",
        illustrationEmoji = "🦅"
    )
)

val b1pTopic12TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q2_1",
        unitTitle = "The animal world",
        questionText = "1. Ectothermic, scale-covered vertebrates including alligators, geckos, and chameleons are classified as _____.",
        optionA = "reptiles",
        optionB = "mammals",
        optionC = "rodents",
        optionD = "pests",
        correctOption = "A",
        explanation = "Pullarla kaplı ve soğukkanlı omurgalı sürüngenler sınıfı: 'reptiles'.",
        illustrationEmoji = "🦎"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q2_2",
        unitTitle = "The animal world",
        questionText = "2. An organism that experiences predation and is hunted, captured, and consumed by a carnivore is _____.",
        optionA = "prey",
        optionB = "predator",
        optionC = "scavenger",
        optionD = "mammal",
        correctOption = "A",
        explanation = "Yırtıcı bir hayvan tarafından kovalanıp yakalanan kurban veya av: 'prey'.",
        illustrationEmoji = "🦌"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q2_3",
        unitTitle = "The animal world",
        questionText = "3. Destructive organisms, insects, or rodents that infest food grain supplies and ruin harvests are _____.",
        optionA = "pests",
        optionB = "scavengers",
        optionC = "predators",
        optionD = "reptiles",
        correctOption = "A",
        explanation = "Ekinlere, depolara veya insanlara zarar veren haşere ve zararlılar: 'pests'.",
        illustrationEmoji = "🐛"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q2_4",
        unitTitle = "The animal world",
        questionText = "4. A wildlife species standing at an imminent, catastrophic risk of global extinction in the near future is _____.",
        optionA = "endangered",
        optionB = "extinct",
        optionC = "captive",
        optionD = "tamed",
        correctOption = "A",
        explanation = "Gelecekte nesli tükenme tehlikesi altında olan tür: 'endangered'.",
        illustrationEmoji = "🐼"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q2_5",
        unitTitle = "The animal world",
        questionText = "5. A protected geographical wilderness region established to shield native flora and fauna from human exploitation is a _____.",
        optionA = "nature reserve",
        optionB = "kennel",
        optionC = "shelter",
        optionD = "factory",
        correctOption = "A",
        explanation = "Yabani bitki ve hayvanları korumak amacıyla ayrılmış koruma alanı: 'nature reserve'.",
        illustrationEmoji = "🏞️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q2_6",
        unitTitle = "The animal world",
        questionText = "6. Commercial commercialization and exploitation of animal coats to produce luxury garments is the _____.",
        optionA = "fur trade",
        optionB = "animal welfare",
        optionC = "nature reserve",
        optionD = "wilderness",
        correctOption = "A",
        explanation = "Kürk giysiler üretmek için hayvan postlarının alınıp satılması: 'fur trade' (kürk ticareti).",
        illustrationEmoji = "🧥"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q2_7",
        unitTitle = "The animal world",
        questionText = "7. The condition of being confined behind bars or inside tanks, deprived of natural freedom in the wild, is _____.",
        optionA = "captivity",
        optionB = "sanctuary",
        optionC = "wilderness",
        optionD = "welfare",
        correctOption = "A",
        explanation = "Doğal yaşam alanından mahrum bırakılarak kafes veya tankta tutulma durumu: 'captivity' (esaret).",
        illustrationEmoji = "⛓️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q2_8",
        unitTitle = "The animal world",
        questionText = "8. To train, socialize, and domesticate a wild animal so that it obeys commands and lives peacefully with humans is to _____ it.",
        optionA = "tame",
        optionB = "slaughter",
        optionC = "put down",
        optionD = "nest",
        correctOption = "A",
        explanation = "Vahşi bir hayvanı alıştırıp evcilleştirmek: 'tame'.",
        illustrationEmoji = "🦊"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q2_9",
        unitTitle = "The animal world",
        questionText = "9. To intentionally kill livestock animals under sanitary regulated procedures for human meat consumption is to _____ them.",
        optionA = "slaughter",
        optionB = "put down",
        optionC = "breed",
        optionD = "tame",
        correctOption = "A",
        explanation = "Gıda tüketimi amacıyla çiftlik hayvanlarını kesmek: 'slaughter'.",
        illustrationEmoji = "🥩"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q2_10",
        unitTitle = "The animal world",
        questionText = "10. Avian and reptilian females that discharge shell-encased reproductive eggs out of their bodies _____ eggs.",
        optionA = "lay",
        optionB = "nest",
        optionC = "tame",
        optionD = "breed",
        correctOption = "A",
        explanation = "Yumurta üretip dışarı bırakmak / yumurtlamak fiili: 'lay eggs'.",
        illustrationEmoji = "🥚"
    )
)

val b1pTopic12TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q3_1",
        unitTitle = "The animal world",
        questionText = "1. The white rhino is an ______; with fewer than 17,000 alive today.",
        optionA = "extinct species",
        optionB = "endangered species",
        optionC = "rodent",
        optionD = "reptile",
        correctOption = "B",
        explanation = "Sayısı 17.000'in altına inmiş ve yok olma tehlikesinde olan tür: 'endangered species'.",
        illustrationEmoji = "🦏"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q3_2",
        unitTitle = "The animal world",
        questionText = "2. Although some people think dolphins are fish, they are ______ and produce milk.",
        optionA = "reptiles",
        optionB = "guinea pigs",
        optionC = "rodents",
        optionD = "mammals",
        correctOption = "D",
        explanation = "Yunuslar balık değil, yavrularını sütle besleyen memelilerdir (mammals).",
        illustrationEmoji = "🐬"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q3_3",
        unitTitle = "The animal world",
        questionText = "3. Many species are at risk of extinction due to ______.",
        optionA = "animal trafficking",
        optionB = "animal shelters",
        optionC = "nature reserves",
        optionD = "kennels",
        correctOption = "A",
        explanation = "Yasa dışı hayvan ticareti ve kaçakçılığı türlerin neslini tehlikeye atar: 'animal trafficking'.",
        illustrationEmoji = "🚫"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q3_4",
        unitTitle = "The animal world",
        questionText = "4. Lions use their sharp claws to capture and kill their ______.",
        optionA = "guinea pigs",
        optionB = "reptiles",
        optionC = "prey",
        optionD = "predators",
        correctOption = "C",
        explanation = "Aslanlar keskin pençeleriyle kovaladıkları avlarını (prey) yakalarlar.",
        illustrationEmoji = "🦁"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q3_5",
        unitTitle = "The animal world",
        questionText = "5. Iguana lizards are large ______ that live in Central and South America.",
        optionA = "rodents",
        optionB = "mammals",
        optionC = "reptiles",
        optionD = "prey",
        correctOption = "C",
        explanation = "İguanalar ve kertenkeleler sürüngenler (reptiles) sınıfına girer.",
        illustrationEmoji = "🦎"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q3_6",
        unitTitle = "The animal world",
        questionText = "6. Many farmers spray their crops to protect them from beetles and other ______.",
        optionA = "kennels",
        optionB = "pests",
        optionC = "predators",
        optionD = "mammals",
        correctOption = "B",
        explanation = "Çiftçiler ekinlerini böcek ve diğer zararlı haşerelerden (pests) korumak için ilaçlar.",
        illustrationEmoji = "🐛"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q3_7",
        unitTitle = "The animal world",
        questionText = "7. Rats and other small ______ are often kept as pets.",
        optionA = "rodents",
        optionB = "reptiles",
        optionC = "sanctuaries",
        optionD = "animal shelters",
        correctOption = "A",
        explanation = "Sıçanlar, fareler ve hamsterlar kemirgenler (rodents) familyasındandır.",
        illustrationEmoji = "🐹"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q3_8",
        unitTitle = "The animal world",
        questionText = "8. It is cruel to keep wild animals in ______; they belong in their natural environment.",
        optionA = "animal testing",
        optionB = "animal welfare",
        optionC = "the wilderness",
        optionD = "captivity",
        correctOption = "D",
        explanation = "Vahşi hayvanları esaret altında (in captivity) kafeslerde tutmak zalimcedir.",
        illustrationEmoji = "⛓️"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q3_9",
        unitTitle = "The animal world",
        questionText = "9. The deer population in the region has decreased due to ______.",
        optionA = "kennels",
        optionB = "animal sanctuaries",
        optionC = "overhunting",
        optionD = "animal welfare",
        correctOption = "C",
        explanation = "Geyik popülasyonunun aşırı azalmasının sebebi kontrolsüz aşırı avlanmadır (overhunting).",
        illustrationEmoji = "🏹"
    ),
    Grade8TestQuestion(
        id = "cefr_b1p_t12_q3_10",
        unitTitle = "The animal world",
        questionText = "10. When I was young, I had a pet ______ that lived in a large cage in my room.",
        optionA = "extinct species",
        optionB = "guinea pig",
        optionC = "animal shelter",
        optionD = "animal sanctuary",
        correctOption = "B",
        explanation = "Odada kafeste beslenen sevimli küçük evcil hayvan kobay faresidir (guinea pig).",
        illustrationEmoji = "🐹"
    )
)



