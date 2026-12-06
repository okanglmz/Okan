package com.example.data.cefr

import com.example.data.model.BlankFillItem
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.InlineChoiceItem

/**
 * CEFR B2 Activities Data Part 4:
 * Topic 7: Money and finance (cefr_b2_t07)
 */

// ============================================================================
// TOPIC 7: Money and finance (cefr_b2_t07)
// ============================================================================

val b2Topic7BlankFill1WordBank = listOf(
    "bankrupt", "bargain", "broke", "cost of living", "frugal", "grant", "haggle", "installments", "mortgage", "rip-off"
)

val b2Topic7BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b2_t07_bf1_1",
        label = "Cümle 1",
        beforeBlank = "The university awarded her a three-year doctoral ",
        afterBlank = " that covered both tuition fees and living expenses.",
        correctAnswer = "grant",
        hintTr = "hibe / karşılıksız burs",
        emoji = "🎓"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf1_2",
        label = "Cümle 2",
        beforeBlank = "He opted to divide the total cost of the furniture into five equal monthly ",
        afterBlank = ".",
        correctAnswer = "installments",
        hintTr = "taksit",
        emoji = "🗓️"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf1_3",
        label = "Cümle 3",
        beforeBlank = "Securing a 30-year ",
        afterBlank = " allowed the young couple to purchase their suburban detached house.",
        correctAnswer = "mortgage",
        hintTr = "konut kredisi / ipotekli kredi",
        emoji = "🏠"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf1_4",
        label = "Cümle 4",
        beforeBlank = "The continuous rise in fuel and food prices has driven up the ",
        afterBlank = " across the country.",
        correctAnswer = "cost of living",
        hintTr = "hayat pahalılığı / yaşam maliyeti",
        emoji = "🛒"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf1_5",
        label = "Cümle 5",
        beforeBlank = "She bought a vintage leather jacket for only fifteen euros, which was an astonishing ",
        afterBlank = ".",
        correctAnswer = "bargain",
        hintTr = "kelepir / fiyatı çok uygun",
        emoji = "🏷️"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf1_6",
        label = "Cümle 6",
        beforeBlank = "Paying forty dollars for a bowl of plain white rice at the hotel restaurant was an obvious ",
        afterBlank = ".",
        correctAnswer = "rip-off",
        hintTr = "kazık / fahiş fiyat",
        emoji = "🚫"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf1_7",
        label = "Cümle 7",
        beforeBlank = "My grandfather was a very ",
        afterBlank = " gentleman who repaired his own shoes and never wasted electricity.",
        correctAnswer = "frugal",
        hintTr = "tutumlu",
        emoji = "🪙"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf1_8",
        label = "Cümle 8",
        beforeBlank = "After paying his college tuition and car insurance, he was completely ",
        afterBlank = " until the next paycheck.",
        correctAnswer = "broke",
        hintTr = "meteliksiz / beş parasız",
        emoji = "🪹"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf1_9",
        label = "Cümle 9",
        beforeBlank = "The regional manufacturing company was officially declared ",
        afterBlank = " after debts reached ten million dollars.",
        correctAnswer = "bankrupt",
        hintTr = "iflas etmiş",
        emoji = "💥"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf1_10",
        label = "Cümle 10",
        beforeBlank = "Don't be shy to ",
        afterBlank = " with the souvenir vendor if you believe the initial quote is too high.",
        correctAnswer = "haggle",
        hintTr = "pazarlık yapmak",
        emoji = "🤝"
    )
)

val b2Topic7BlankFill2WordBank = listOf(
    "break the bank", "deposit", "fast buck", "in the red", "invest", "live off", "make a profit", "make ends meet", "save up", "set aside"
)

val b2Topic7BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b2_t07_bf2_1",
        label = "Cümle 1",
        beforeBlank = "Smart financial planners advise individuals to ",
        afterBlank = " at least ten percent of their monthly salary for emergencies.",
        correctAnswer = "set aside",
        hintTr = "kenara ayırmak",
        emoji = "📦"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf2_2",
        label = "Cümle 2",
        beforeBlank = "He worked overtime throughout the summer to ",
        afterBlank = " for a reliable commuter bicycle.",
        correctAnswer = "save up",
        hintTr = "para biriktirmek",
        emoji = "🐖"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf2_3",
        label = "Cümle 3",
        beforeBlank = "We had to pay a five-hundred-euro security ",
        afterBlank = " before the landlord handed over the apartment keys.",
        correctAnswer = "deposit",
        hintTr = "depozito / peşinat",
        emoji = "🔑"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf2_4",
        label = "Cümle 4",
        beforeBlank = "Angel investors look for promising tech startups where they can ",
        afterBlank = " their capital for significant growth.",
        correctAnswer = "invest",
        hintTr = "yatırım yapmak",
        emoji = "📈"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf2_5",
        label = "Cümle 5",
        beforeBlank = "Disciplined inventory management allowed the retail shop to ",
        afterBlank = " on every seasonal line sold.",
        correctAnswer = "make a profit",
        hintTr = "kâr etmek",
        emoji = "💹"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf2_6",
        label = "Cümle 6",
        beforeBlank = "His checking account remained three hundred dollars ",
        afterBlank = " due to unexpected vehicle repair bills.",
        correctAnswer = "in the red",
        hintTr = "ekside / borçta",
        emoji = "🔴"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf2_7",
        label = "Cümle 7",
        beforeBlank = "Adult children should not continue to ",
        afterBlank = " their parents once they complete their university education.",
        correctAnswer = "live off",
        hintTr = "sırtından geçinmek / muhtaç yaşamak",
        emoji = "🛋️"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf2_8",
        label = "Cümle 8",
        beforeBlank = "You can enjoy a pleasant weekend holiday in the countryside without having to ",
        afterBlank = " completely.",
        correctAnswer = "break the bank",
        hintTr = "bütçeyi altüst etmek / cep delmek",
        emoji = "🏦"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf2_9",
        label = "Cümle 9",
        beforeBlank = "Dishonest pyramid schemes tempt gullible investors with promises to make a ",
        afterBlank = " without any effort.",
        correctAnswer = "fast buck",
        hintTr = "kolay / havadan hızlı para vurmak",
        emoji = "⚡"
    ),
    BlankFillItem(
        id = "cefr_b2_t07_bf2_10",
        label = "Cümle 10",
        beforeBlank = "With soaring utility bills and part-time wages, the family found it challenging to ",
        afterBlank = ".",
        correctAnswer = "make ends meet",
        hintTr = "iki yakayı bir araya getirmek / kıt kanaat geçinmek",
        emoji = "⚖️"
    )
)

val b2Topic7InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "The legal consultant charged an hourly professional ",
        optionA = "fee",
        optionB = "bill",
        correctOption = "fee",
        suffix = " of two hundred dollars for his services.",
        emoji = "⚖️",
        promptHint = "Hizmet karşılığı alınan mesleki ücret",
        translation = "Hukuk danışmanı, hizmetleri için saatlik iki yüz dolarlık bir mesleki ücret talep etti."
    ),
    InlineChoiceItem(
        prefix = "The university awarded her a non-repayable scientific research ",
        optionA = "grant",
        optionB = "mortgage",
        correctOption = "grant",
        suffix = " to complete her doctoral thesis.",
        emoji = "🎓",
        promptHint = "Geri ödemesiz araştırma bursu / hibe",
        translation = "Üniversite, doktora tezini tamamlaması için ona geri ödemesiz bir bilimsel araştırma hibesi verdi."
    ),
    InlineChoiceItem(
        prefix = "Rather than settling the entire amount upfront, he chose to pay for the laptop in twelve monthly ",
        optionA = "installments",
        optionB = "lump sums",
        correctOption = "installments",
        suffix = ".",
        emoji = "🗓️",
        promptHint = "Aylık taksitler",
        translation = "Tüm tutarı peşin ödemek yerine, dizüstü bilgisayarı on iki eşit aylık taksitle ödemeyi seçti."
    ),
    InlineChoiceItem(
        prefix = "Soaring grocery prices and energy inflation have sharply increased the overall ",
        optionA = "cost of living",
        optionB = "standard of living",
        correctOption = "cost of living",
        suffix = " in the city.",
        emoji = "🛒",
        promptHint = "Şehirdeki hayat pahalılığı",
        translation = "Artan gıda fiyatları ve enerji enflasyonu kentteki genel yaşam maliyetini keskin bir şekilde artırdı."
    ),
    InlineChoiceItem(
        prefix = "Paying twenty dollars for a basic bottle of mineral water at the airport terminal was an absolute ",
        optionA = "rip-off",
        optionB = "bargain",
        correctOption = "rip-off",
        suffix = ".",
        emoji = "🚫",
        promptHint = "Fahiş fiyat / kazık",
        translation = "Havalimanı terminalinde sade bir maden suyuna yirmi dolar ödemek düpedüz bir kazıktı."
    ),
    InlineChoiceItem(
        prefix = "An old broken television screen with missing internal circuits is essentially ",
        optionA = "worthless",
        optionB = "good value",
        correctOption = "worthless",
        suffix = " and cannot be resold.",
        emoji = "❌",
        promptHint = "Beş para etmez / değersiz",
        translation = "Dahili devreleri eksik eski ve bozuk bir televizyon ekranı esasen değersizdir ve yeniden satılamaz."
    ),
    InlineChoiceItem(
        prefix = "She is naturally ",
        optionA = "frugal",
        optionB = "prodigal",
        correctOption = "frugal",
        suffix = " and monitors every penny, ensuring unnecessary luxuries are avoided.",
        emoji = "🪙",
        promptHint = "Tutumlu / ayağını yorganına göre uzatan",
        translation = "O doğası gereği tutumludur ve her kuruşu takip ederek gereksiz lükslerden kaçınılmasını sağlar."
    ),
    InlineChoiceItem(
        prefix = "He lost his job six months ago and is now completely ",
        optionA = "broke",
        optionB = "loaded",
        correctOption = "broke",
        suffix = ", unable to pay his weekly rent.",
        emoji = "🪹",
        promptHint = "Meteliksiz / beş parasız",
        translation = "Altı ay önce işini kaybetti ve şu an tamamen meteliksiz, haftalık kirasını dahi ödeyemiyor."
    ),
    InlineChoiceItem(
        prefix = "They had to withdraw all their savings to ",
        optionA = "put down",
        optionB = "live off",
        correctOption = "put down",
        suffix = " a ten percent deposit on their new family home.",
        emoji = "🔑",
        promptHint = "Peşinat yatırmak",
        translation = "Yeni aile evleri için yüzde onluk peşinat yatırmak amacıyla tüm birikimlerini çekmek zorunda kaldılar."
    ),
    InlineChoiceItem(
        prefix = "At street markets, it is customary to ",
        optionA = "haggle",
        optionB = "invest",
        correctOption = "haggle",
        suffix = " with vendors to secure a more reasonable price.",
        emoji = "🤝",
        promptHint = "Pazarlık yapmak",
        translation = "Sokak pazarlarında daha makul bir fiyat elde etmek için satıcılarla pazarlık yapmak adettendir."
    )
)

val b2Topic7InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "Our monthly electricity ",
        optionA = "bill",
        optionB = "grant",
        correctOption = "bill",
        suffix = " was surprisingly low because we installed solar water heaters.",
        emoji = "🧾",
        promptHint = "Aylık elektrik faturası",
        translation = "Güneş enerjili su ısıtıcıları kurduğumuz için aylık elektrik faturamız şaşırtıcı derecede düşük geldi."
    ),
    InlineChoiceItem(
        prefix = "Corporate tax audits revealed that the multinational firm's annual ",
        optionA = "revenue",
        optionB = "fee",
        correctOption = "revenue",
        suffix = " exceeded fifty million euros.",
        emoji = "📊",
        promptHint = "Yıllık toplam ciro / brüt hasılat",
        translation = "Şirket vergi denetimleri çok uluslu firmanın yıllık cirosunun elli milyon avroyu aştığını ortaya koydu."
    ),
    InlineChoiceItem(
        prefix = "We carefully calculated our household ",
        optionA = "budget",
        optionB = "rip-off",
        correctOption = "budget",
        suffix = " to allocate sufficient funds for food, savings, and transport.",
        emoji = "📋",
        promptHint = "Ev bütçesi",
        translation = "Gıda, birikim ve ulaşım için yeterli fon ayırmak amacıyla ev bütçemizi titizlikle hesapladık."
    ),
    InlineChoiceItem(
        prefix = "The commercial bank offered a fixed thirty-year ",
        optionA = "mortgage",
        optionB = "lump sum",
        correctOption = "mortgage",
        suffix = " with an attractive annual interest rate of 4%.",
        emoji = "🏠",
        promptHint = "30 yıllık konut kredisi",
        translation = "Ticari banka yıllık %4 gibi cazip bir faiz oranıyla 30 yıllık sabit bir konut kredisi sundu."
    ),
    InlineChoiceItem(
        prefix = "Buying a high-grade woollen winter coat for only thirty dollars at the clearance sale was an incredible ",
        optionA = "bargain",
        optionB = "fee",
        correctOption = "bargain",
        suffix = ".",
        emoji = "🏷️",
        promptHint = "Kelepir / çok hesaplı alışveriş",
        translation = "Tasfiye indiriminde yüksek kaliteli yün kışlık bir kabanı yalnızca otuz dolara almak inanılmaz bir kelepirdi."
    ),
    InlineChoiceItem(
        prefix = "He comes from an exceptionally ",
        optionA = "affluent",
        optionB = "skint",
        correctOption = "affluent",
        suffix = " family that owns industrial property and multiple estates.",
        emoji = "🏰",
        promptHint = "Oldukça varlıklı / zengin",
        translation = "O sanayi mülklerine ve çok sayıda gayrimenkule sahip son derece varlıklı bir aileden geliyor."
    ),
    InlineChoiceItem(
        prefix = "Because he overspent on luxury holidays, his checking account remained deeply ",
        optionA = "in the red",
        optionB = "good value",
        correctOption = "in the red",
        suffix = " for three months.",
        emoji = "🔴",
        promptHint = "Banka hesabının eksiye düşmesi",
        translation = "Lüks tatillere aşırı harcama yaptığı için vadesiz hesabı üç ay boyunca derin bir şekilde ekside kaldı."
    ),
    InlineChoiceItem(
        prefix = "The tech startup generated sufficient software sales to ",
        optionA = "make",
        optionB = "put down",
        correctOption = "make",
        suffix = " an eight percent net profit this fiscal year.",
        emoji = "💹",
        promptHint = "Net kâr elde etmek",
        translation = "Teknoloji girişimi bu mali yılda yüzde sekiz net kâr elde etmeye yetecek yazılım satışı gerçekleştirdi."
    ),
    InlineChoiceItem(
        prefix = "He is thirty years old, refuses to work, and continues to ",
        optionA = "live off",
        optionB = "save up",
        correctOption = "live off",
        suffix = " his elderly parents' pension.",
        emoji = "🛋️",
        promptHint = "Başkalarının sırtından geçinmek",
        translation = "Otuz yaşında, çalışmayı reddediyor ve yaşlı anne babasının emekli maaşının sırtından geçinmeye devam ediyor."
    ),
    InlineChoiceItem(
        prefix = "With rising rents and modest wages, many families struggle simply to ",
        optionA = "make ends meet",
        optionB = "break the bank",
        correctOption = "make ends meet",
        suffix = " at the end of the month.",
        emoji = "⚖️",
        promptHint = "Ay sonunu getirmek / iki yakayı bir araya getirmek",
        translation = "Artan kiralar ve mütevazı maaşlar karşısında birçok aile ay sonunda iki yakasını bir araya getirmekte güçlük çekiyor."
    )
)

val b2Topic7TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq1_1",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "A financial grant or non-repayable scholarship awarded by an institution for education or research is a _____.",
        optionA = "grant",
        optionB = "fee",
        optionC = "mortgage",
        optionD = "bill",
        correctOption = "A",
        explanation = "Eğitim veya araştırma için verilen geri ödemesiz destek hibedir (grant).",
        illustrationEmoji = "🎓"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq1_2",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "A single comprehensive financial remittance settling an entire financial liability at once is a _____.",
        optionA = "lump sum",
        optionB = "installment",
        optionC = "grant",
        optionD = "fee",
        correctOption = "A",
        explanation = "Borcun taksit yerine tek seferde ödenmesi toplu ödemedir (lump sum).",
        illustrationEmoji = "💵"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq1_3",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "An expensive item sold at an unjustifiably exorbitant price relative to its genuine worth is a _____.",
        optionA = "rip-off",
        optionB = "bargain",
        optionC = "budget",
        optionD = "revenue",
        correctOption = "A",
        explanation = "Hak ettiğinden çok pahalıya satılan fahiş fiyatlı ürün/hizmet 'rip-off' (kazık) olarak nitelendirilir.",
        illustrationEmoji = "🚫"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq1_4",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "An individual who squanders wealth recklessly and spends money extravagantly on wasteful items is _____.",
        optionA = "prodigal",
        optionB = "frugal",
        optionC = "tight-fisted",
        optionD = "affluent",
        correctOption = "A",
        explanation = "Parasını hesapsızca saçan ve aşırı harcayan savurgan kimse 'prodigal' sıfatıyla tanımlanır.",
        illustrationEmoji = "🍾"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq1_5",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "An extreme state of legal insolvency where a court declares an entity incapable of paying its debts is being _____.",
        optionA = "bankrupt",
        optionB = "frugal",
        optionC = "loaded",
        optionD = "well-off",
        correctOption = "A",
        explanation = "Borçlarını ödeyemez hâle gelerek mahkemece resmen iflasının açıklanması 'bankrupt' (iflas etmiş) durumudur.",
        illustrationEmoji = "💥"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq1_6",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "A situation where expenditures surpass bank deposits, placing the account balance below zero, is being _____.",
        optionA = "in the red",
        optionB = "good value",
        optionC = "loaded",
        optionD = "penniless",
        correctOption = "A",
        explanation = "Hesaptaki paradan fazlasının harcanıp eksi bakiyeye düşülmesi 'in the red' (ekside) deyimidir.",
        illustrationEmoji = "🔴"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq1_7",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "To accumulate money systematically over months in order to purchase a specific future item is to _____ for it.",
        optionA = "save up",
        optionB = "live off",
        optionC = "make a loss",
        optionD = "break the bank",
        correctOption = "A",
        explanation = "Gelecekte bir şey satın almak amacıyla düzenli para biriktirmek 'save up' fiilidir.",
        illustrationEmoji = "🐖"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq1_8",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "To provide an initial upfront partial payment securing the future purchase of a house or vehicle is to _____ a deposit.",
        optionA = "put down",
        optionB = "make up",
        optionC = "haggle",
        optionD = "go broke",
        correctOption = "A",
        explanation = "Ev ya da araba alırken peşinat / kapora yatırmak 'put down a deposit' ifadesidir.",
        illustrationEmoji = "🔑"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq1_9",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "To negotiate back and forth with a merchant in order to reach a discounted transaction price is to _____.",
        optionA = "haggle",
        optionB = "invest",
        optionC = "set aside",
        optionD = "break down",
        correctOption = "A",
        explanation = "Satıcıyla fiyatı düşürmek için pazarlık etmek 'haggle' fiilidir.",
        illustrationEmoji = "🤝"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq1_10",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "To earn just enough income to cover fundamental survival necessities without having money to spare is to _____.",
        optionA = "make ends meet",
        optionB = "make a fast buck",
        optionC = "break the bank",
        optionD = "live off",
        correctOption = "A",
        explanation = "Temel ihtiyaçları güçlükle karşılayıp kıt kanaat geçinmek 'make ends meet' (iki yakayı bir araya getirmek) deyimidir.",
        illustrationEmoji = "⚖️"
    )
)

val b2Topic7TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq2_1",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "A fixed payment charged by professional practitioners such as lawyers, architects, or physicians for their services is a _____.",
        optionA = "fee",
        optionB = "bill",
        optionC = "grant",
        optionD = "budget",
        correctOption = "A",
        explanation = "Avukat veya doktor gibi profesyonellerin hizmet karşılığı aldığı sabit bedel ücrettir (fee).",
        illustrationEmoji = "⚖️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq2_2",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "The net earnings remaining with a business or worker after deducting all operational costs and statutory taxes is _____.",
        optionA = "income",
        optionB = "revenue",
        optionC = "budget",
        optionD = "fee",
        correctOption = "A",
        explanation = "Giderler ve vergiler düşüldükten sonra elde kalan net kazanç gelirdir (income).",
        illustrationEmoji = "💰"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq2_3",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "A specialized long-term banking credit facility specifically taken out to acquire domestic real estate is a _____.",
        optionA = "mortgage",
        optionB = "grant",
        optionC = "lump sum",
        optionD = "rip-off",
        correctOption = "A",
        explanation = "Gayrimenkul satın almak için bankadan çekilen ipotekli konut kredisi 'mortgage'dır.",
        illustrationEmoji = "🏠"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq2_4",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "The overall general level of material comfort, healthcare, and wealth enjoyed by a socioeconomic class is their _____.",
        optionA = "standard of living",
        optionB = "cost of living",
        optionC = "budget",
        optionD = "revenue",
        correctOption = "A",
        explanation = "Bir toplumdaki genel refah ve yaşam konforu düzeyi yaşam standardıdır (standard of living).",
        illustrationEmoji = "🌟"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq2_5",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "Something purchased at an exceptionally low price that offers outstanding quality for the money spent is a _____.",
        optionA = "bargain",
        optionB = "fee",
        optionC = "mortgage",
        optionD = "lump sum",
        correctOption = "A",
        explanation = "Çok uygun fiyata alınan ve parasının hakkını fazlasıyla veren kelepir alışveriş 'bargain'dır.",
        illustrationEmoji = "🏷️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq2_6",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "An informal colloquial term used to describe an individual who is exceedingly wealthy and affluent is _____.",
        optionA = "loaded",
        optionB = "broke",
        optionC = "skint",
        optionD = "frugal",
        correctOption = "A",
        explanation = "Günlük dilde paraya para demeyen aşırı zengin kimseler için 'loaded' tabiri kullanılır.",
        illustrationEmoji = "💎"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq2_7",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "To commit financial capital into enterprise equities or commercial assets with the objective of capital gain is to _____.",
        optionA = "invest",
        optionB = "haggle",
        optionC = "live off",
        optionD = "go bankrupt",
        correctOption = "A",
        explanation = "Kazanç sağlamak amacıyla hisselere veya girişimlere sermaye yatırmak 'invest' fiilidir.",
        illustrationEmoji = "📈"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq2_8",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "When capital expenditures and operational costs exceed sales receipts, causing net financial depletion, an investor makes a _____.",
        optionA = "loss",
        optionB = "profit",
        optionC = "bargain",
        optionD = "deposit",
        correctOption = "A",
        explanation = "Harcamaların geliri aştığı durumlarda yatırımcı zarar eder (make a loss).",
        illustrationEmoji = "📉"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq2_9",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "An expenditure so enormous that it exhausts your entire disposable savings and reserves is said to _____ the bank.",
        optionA = "break",
        optionB = "save",
        optionC = "haggle",
        optionD = "invest",
        correctOption = "A",
        explanation = "Bütçeyi altüst eden ve cep yakan harcamalar için 'break the bank' deyimi kullanılır.",
        illustrationEmoji = "🏦"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq2_10",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "To rapidly acquire monetary wealth through opportunistic, shady, or quick speculation is to make a _____.",
        optionA = "fast buck",
        optionB = "lump sum",
        optionC = "living",
        optionD = "deposit",
        correctOption = "A",
        explanation = "Kolay yoldan veya havadan hızlı para vurmak 'make a fast buck' deyimidir.",
        illustrationEmoji = "⚡"
    )
)

val b2Topic7TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq3_1",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "After purchasing a new phone, my account was _____.",
        optionA = "prodigal",
        optionB = "broke",
        optionC = "bankrupt",
        optionD = "in the red",
        correctOption = "D",
        explanation = "Yeni telefon aldıktan sonra banka hesabı eksi bakiyeye düştü (in the red).",
        illustrationEmoji = "🔴"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq3_2",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "The ring is absolutely _____! It's not even made of real silver.",
        optionA = "penniless",
        optionB = "worthless",
        optionC = "cheap",
        optionD = "frugal",
        correctOption = "B",
        explanation = "Gerçek gümüş bile olmayan yüzük tamamen değersizdir / beş para etmez (worthless).",
        illustrationEmoji = "❌"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq3_3",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "I can't afford to go out this weekend. I'm completely _____.",
        optionA = "cheap",
        optionB = "prodigal",
        optionC = "broke",
        optionD = "good value",
        correctOption = "C",
        explanation = "Dışarı çıkmaya parası olmayan ve meteliksiz kalan kişi için 'broke' kullanılır.",
        illustrationEmoji = "🪹"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq3_4",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "The man tried to charge me $60 for a T-shirt! What a _____!",
        optionA = "lump-sum",
        optionB = "rip-off",
        optionC = "installment",
        optionD = "bill",
        correctOption = "B",
        explanation = "Bir tişört için 60 dolar istemek tam bir kazıktır (rip-off).",
        illustrationEmoji = "🚫"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq3_5",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "The _____ on my mortgage has risen in the past year.",
        optionA = "interest rate",
        optionB = "budget",
        optionC = "income",
        optionD = "expense",
        correctOption = "A",
        explanation = "Konut kredisinin faiz oranı (interest rate) son bir yılda arttı.",
        illustrationEmoji = "📈"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq3_6",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "I am currently _____ to buy a new washing machine.",
        optionA = "making a loss",
        optionB = "investing",
        optionC = "saving up",
        optionD = "living off",
        correctOption = "C",
        explanation = "Yeni çamaşır makinesi almak için para biriktirmek 'saving up' ile belirtilir.",
        illustrationEmoji = "🐖"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq3_7",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "I decided to pay for the sofa in one _____ rather than in installments.",
        optionA = "bill",
        optionB = "lump-sum",
        optionC = "mortgage",
        optionD = "income",
        correctOption = "B",
        explanation = "Koltuğu taksitle değil tek seferde toplu ödeme (lump-sum) ile almak kararlaştırıldı.",
        illustrationEmoji = "💵"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq3_8",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "Everyone at the golf club was quite _____, and I felt out of place.",
        optionA = "good value",
        optionB = "worthless",
        optionC = "bankrupt",
        optionD = "affluent",
        correctOption = "D",
        explanation = "Golf kulübündeki herkes oldukça varlıklıydı / zengindi (affluent).",
        illustrationEmoji = "🏰"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq3_9",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "Bob's _____ is just over $50,000 per year.",
        optionA = "income",
        optionB = "standard of living",
        optionC = "broke",
        optionD = "bankrupt",
        correctOption = "A",
        explanation = "Bob'un yıllık net geliri (income) 50.000 doların biraz üzerindedir.",
        illustrationEmoji = "💰"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t07_tq3_10",
        unitTitle = "B2 Topic 7: Money and finance",
        questionText = "I can't believe Larry was too _____ to tip the waiter.",
        optionA = "loaded",
        optionB = "well-off",
        optionC = "cheap",
        optionD = "prodigal",
        correctOption = "C",
        explanation = "Garsona bahşiş vermeyecek kadar cimri / pinti olmak 'cheap' sıfatıyla anlatılır.",
        illustrationEmoji = "🤐"
    )
)

// ============================================================================
// TOPIC 8: Cars, roads and traffic (cefr_b2_t08)
// ============================================================================

val b2Topic8BlankFill1WordBank = listOf(
    "crosswalk", "delays", "DUI", "junction", "oncoming traffic", "rear-view mirror", "rest area", "road rage", "roundabout", "speed limit"
)

val b2Topic8BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b2_t08_bf1_1",
        label = "Cümle 1",
        beforeBlank = "Check your interior ",
        afterBlank = " and side wing mirrors before tapping your brakes.",
        correctAnswer = "rear-view mirror",
        hintTr = "dikiz aynası",
        emoji = "🪞"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf1_2",
        label = "Cümle 2",
        beforeBlank = "Always yield to circulating traffic on your left when entering a multi-lane ",
        afterBlank = ".",
        correctAnswer = "roundabout",
        hintTr = "dönel kavşak / göbek",
        emoji = "🔄"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf1_3",
        label = "Cümle 3",
        beforeBlank = "School children were waiting patiently at the zebra ",
        afterBlank = " for the lollipop warden.",
        correctAnswer = "crosswalk",
        hintTr = "yaya geçidi",
        emoji = "🚸"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf1_4",
        label = "Cümle 4",
        beforeBlank = "The highway patrol officer issued a heavy penalty for exceeding the seventy-mile-per-hour ",
        afterBlank = ".",
        correctAnswer = "speed limit",
        hintTr = "hız sınırı / yasal hız limiti",
        emoji = "🛑"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf1_5",
        label = "Cümle 5",
        beforeBlank = "Accidents frequently occur at this blind rural ",
        afterBlank = " where country lanes intersect.",
        correctAnswer = "junction",
        hintTr = "kavşak / yol ayrımı",
        emoji = "🔀"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf1_6",
        label = "Cümle 6",
        beforeBlank = "We pulled into the highway ",
        afterBlank = " to fill the fuel tank and stretch our legs.",
        correctAnswer = "rest area",
        hintTr = "dinlenme tesisi / mola yeri",
        emoji = "☕"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf1_7",
        label = "Cümle 7",
        beforeBlank = "Turning left across a busy avenue requires watching for an adequate gap in ",
        afterBlank = ".",
        correctAnswer = "oncoming traffic",
        hintTr = "karşıdan gelen trafik",
        emoji = "🚘"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf1_8",
        label = "Cümle 8",
        beforeBlank = "Incidents of violent ",
        afterBlank = " have increased due to soaring driver frustration in gridlocked traffic.",
        correctAnswer = "road rage",
        hintTr = "trafikte öfke patlaması",
        emoji = "😡"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf1_9",
        label = "Cümle 9",
        beforeBlank = "Operating a passenger automobile under the influence of narcotics is classified as a felony ",
        afterBlank = ".",
        correctAnswer = "DUI",
        hintTr = "alkollü/uyuşturucu etkisinde araç kullanma",
        emoji = "🍺"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf1_10",
        label = "Cümle 10",
        beforeBlank = "Severe winter blizzards created hours of unexpected transit ",
        afterBlank = " across alpine expressways.",
        correctAnswer = "delays",
        hintTr = "gecikmeler / trafik rötarları",
        emoji = "⏳"
    )
)

val b2Topic8BlankFill2WordBank = listOf(
    "change lanes", "get a ticket", "merged", "overtake", "pulled over", "put on", "reverse", "slam", "stall", "U-turn"
)

val b2Topic8BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b2_t08_bf2_1",
        label = "Cümle 1",
        beforeBlank = "State regulations mandate that all front and rear occupants must ",
        afterBlank = " their seatbelts securely.",
        correctAnswer = "put on",
        hintTr = "emniyet kemeri takmak",
        emoji = "💺"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf2_2",
        label = "Cümle 2",
        beforeBlank = "He had to ",
        afterBlank = " on his brakes when an unexpected mattress fell off the cargo truck ahead.",
        correctAnswer = "slam",
        hintTr = "aniden frene asılmak / köklemek",
        emoji = "🛑"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf2_3",
        label = "Cümle 3",
        beforeBlank = "Learner drivers often ",
        afterBlank = " the manual engine when trying to start on steep hills.",
        correctAnswer = "stall",
        hintTr = "arabayı stop ettirmek",
        emoji = "🛑"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf2_4",
        label = "Cümle 4",
        beforeBlank = "It is illegal and reckless to ",
        afterBlank = " across solid double white lines on a mountain road.",
        correctAnswer = "overtake",
        hintTr = "öndeki aracı sollamak",
        emoji = "🏎️"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf2_5",
        label = "Cümle 5",
        beforeBlank = "Always check your blind spot over your shoulder before deciding to ",
        afterBlank = " on the freeway.",
        correctAnswer = "change lanes",
        hintTr = "şerit değiştirmek",
        emoji = "↔️"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf2_6",
        label = "Cümle 6",
        beforeBlank = "The hatchback accelerated down the entrance ramp and ",
        afterBlank = " smoothly into the flowing highway traffic.",
        correctAnswer = "merged",
        hintTr = "ana yola dahil olmak / katılmak",
        emoji = "🛣️"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf2_7",
        label = "Cümle 7",
        beforeBlank = "He realized he was driving down a dead-end alley and had to carefully ",
        afterBlank = " out into the street.",
        correctAnswer = "reverse",
        hintTr = "geri geri gitmek",
        emoji = "🔙"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf2_8",
        label = "Cümle 8",
        beforeBlank = "Because he missed the central exit, the driver made an illegal ",
        afterBlank = " across the grassy median.",
        correctAnswer = "U-turn",
        hintTr = "U dönüşü yapmak",
        emoji = "↩️"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf2_9",
        label = "Cümle 9",
        beforeBlank = "The highway patrol officer ",
        afterBlank = " the red saloon after noticing a non-functioning tail light.",
        correctAnswer = "pulled over",
        hintTr = "sağa çektirmek / durdurmak",
        emoji = "🚨"
    ),
    BlankFillItem(
        id = "cefr_b2_t08_bf2_10",
        label = "Cümle 10",
        beforeBlank = "If you exceed thirty miles per hour in this residential zone, you will definitely ",
        afterBlank = ".",
        correctAnswer = "get a ticket",
        hintTr = "trafik cezası yemek",
        emoji = "🎫"
    )
)

val b2Topic8InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "Before turning right into the gas station, remember to activate your ",
        optionA = "turn signal",
        optionB = "rear-view mirror",
        correctOption = "turn signal",
        suffix = ".",
        emoji = "💡",
        promptHint = "Sinyal lambası",
        translation = "Benzinliğe sağa dönmeden önce sinyal lambanızı yakmayı unutmayın."
    ),
    InlineChoiceItem(
        prefix = "Drivers approaching the circular junction must give priority to vehicles already circulating inside the ",
        optionA = "roundabout",
        optionB = "speed bump",
        correctOption = "roundabout",
        suffix = ".",
        emoji = "🔄",
        promptHint = "Dönel kavşak / göbek",
        translation = "Dairesel kavşağa yaklaşan sürücüler dönel kavşak içinde hareket eden araçlara öncelik vermelidir."
    ),
    InlineChoiceItem(
        prefix = "Vehicles must come to a complete halt whenever pedestrians step onto the marked ",
        optionA = "crosswalk",
        optionB = "lane",
        correctOption = "crosswalk",
        suffix = ".",
        emoji = "🚸",
        promptHint = "Yaya geçidi",
        translation = "Yayalar işaretli yaya geçidine adım attığında araçlar tamamen durmalıdır."
    ),
    InlineChoiceItem(
        prefix = "The automated digital ",
        optionA = "speed camera",
        optionB = "rest area",
        correctOption = "speed camera",
        suffix = " mounted on the overhead gantry photographed the speeding vehicle.",
        emoji = "📷",
        promptHint = "Hız kamerası / radar",
        translation = "Üst geçit köprüsüne monte edilen otomatik dijital hız kamerası hız sınırını aşan aracı fotoğrafladı."
    ),
    InlineChoiceItem(
        prefix = "He had to slow his sports car to ten kilometers per hour to go over the concrete ",
        optionA = "speed bump",
        optionB = "pedestrian crossing",
        correctOption = "speed bump",
        suffix = ".",
        emoji = "⚠️",
        promptHint = "Hız tümseği / kasis",
        translation = "Spor arabasını beton hız tümseğinin üzerinden geçirmek için saatte on kilometreye kadar yavaşlatmak zorunda kaldı."
    ),
    InlineChoiceItem(
        prefix = "After driving for four continuous hours on the motorway, we pulled into a highway ",
        optionA = "rest area",
        optionB = "junction",
        correctOption = "rest area",
        suffix = " for coffee.",
        emoji = "☕",
        promptHint = "Dinlenme tesisi / mola yeri",
        translation = "Otoyolda aralıksız dört saat araç kullandıktan sonra kahve içmek için bir otoyol dinlenme tesisine saptık."
    ),
    InlineChoiceItem(
        prefix = "Never overtake a tractor on a blind curve because you cannot see the ",
        optionA = "oncoming traffic",
        optionB = "speed limit",
        correctOption = "oncoming traffic",
        suffix = ".",
        emoji = "🚘",
        promptHint = "Karşıdan gelen trafik",
        translation = "Kör bir virajda traktörü asla sollamayın çünkü karşıdan gelen trafiği göremezsiniz."
    ),
    InlineChoiceItem(
        prefix = "An aggressive driver jumped out of his van shouting insults after a heated incident of ",
        optionA = "road rage",
        optionB = "rush hour",
        correctOption = "road rage",
        suffix = ".",
        emoji = "😡",
        promptHint = "Trafikte öfke patlaması",
        translation = "Agresif bir sürücü trafikte yaşanan şiddetli bir öfke patlaması olayının ardından minibüsünden fırlayıp hakaretler yağdırdı."
    ),
    InlineChoiceItem(
        prefix = "He lost his driving license for two years after state police arrested him for ",
        optionA = "DUI",
        optionB = "road rage",
        correctOption = "DUI",
        suffix = ".",
        emoji = "🍺",
        promptHint = "Alkollü araç kullanma suçu",
        translation = "Eyalet polisi onu alkollü araç kullanmaktan (DUI) tutukladıktan sonra ehliyetini iki yıllığına kaybetti."
    ),
    InlineChoiceItem(
        prefix = "Before shifting the vehicle into drive, always ensure every passenger has ",
        optionA = "put on",
        optionB = "taken off",
        correctOption = "put on",
        suffix = " their seatbelt.",
        emoji = "💺",
        promptHint = "Emniyet kemerini takmak",
        translation = "Aracı vitese takıp sürmeden önce daima her yolcunun emniyet kemerini taktığından emin olun."
    )
)

val b2Topic8InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "She glanced into her interior ",
        optionA = "rear-view mirror",
        optionB = "speed camera",
        correctOption = "rear-view mirror",
        suffix = " before indicating to verify no vehicles were directly behind her.",
        emoji = "🪞",
        promptHint = "İç dikiz aynası",
        translation = "Doğrudan arkasında araç olmadığını doğrulamak için sinyal vermeden önce iç dikiz aynasına göz attı."
    ),
    InlineChoiceItem(
        prefix = "During peak morning ",
        optionA = "rush hour",
        optionB = "rest area",
        correctOption = "rush hour",
        suffix = ", the motorway into the city center crawls at ten kilometers per hour.",
        emoji = "🚦",
        promptHint = "Trafiğin en yoğun olduğu saat",
        translation = "Sabah trafiğinin en yoğun olduğu saatlerde şehir merkezine giden otoyol saatte on kilometre hızla ilerliyor."
    ),
    InlineChoiceItem(
        prefix = "A serious multicar ",
        optionA = "crash",
        optionB = "delay",
        correctOption = "crash",
        suffix = " blocked three central lanes of the interstate this morning.",
        emoji = "💥",
        promptHint = "Trafik / araba kazası",
        translation = "Bu sabah meydana gelen ciddi bir zincirleme araba kazası eyaletler arası otoyolun üç ana şeridini kapattı."
    ),
    InlineChoiceItem(
        prefix = "Road maintenance near the suspension bridge caused long commuter ",
        optionA = "delays",
        optionB = "speed bumps",
        correctOption = "delays",
        suffix = " throughout the evening.",
        emoji = "⏳",
        promptHint = "Trafik rötarları / gecikmeler",
        translation = "Asma köprü yakınındaki yol bakımı akşam boyunca sürücüler için uzun gecikmelere neden oldu."
    ),
    InlineChoiceItem(
        prefix = "He didn't release the clutch smoothly on the steep incline, causing the engine to ",
        optionA = "stall",
        optionB = "reverse",
        correctOption = "stall",
        suffix = " abruptly.",
        emoji = "🛑",
        promptHint = "Motorun stop etmesi",
        translation = "Dik yokuşta debriyajı yumuşak bir şekilde bırakamadı ve motorun aniden stop etmesine yol açtı."
    ),
    InlineChoiceItem(
        prefix = "Drivers approaching the junction triangle must ",
        optionA = "yield",
        optionB = "overtake",
        correctOption = "yield",
        suffix = " to vehicles traveling along the main avenue.",
        emoji = "🔻",
        promptHint = "Yol vermek / geçiş önceliği tanımak",
        translation = "Kavşak üçgenine yaklaşan sürücüler ana cadde boyunca seyreden araçlara yol vermelidir."
    ),
    InlineChoiceItem(
        prefix = "She had to ",
        optionA = "slam",
        optionB = "stall",
        correctOption = "slam",
        suffix = " on the wet brakes when a deer leaped across the highway.",
        emoji = "🛑",
        promptHint = "Aniden frene asılmak / köklemek",
        translation = "Bir geyik otoyola fırladığında ıslak zemin üzerinde aniden frene asılmak zorunda kaldı."
    ),
    InlineChoiceItem(
        prefix = "The delivery truck was moving at thirty miles per hour, so the motorist decided to safely ",
        optionA = "overtake",
        optionB = "reverse",
        correctOption = "overtake",
        suffix = " it.",
        emoji = "🏎️",
        promptHint = "Öndeki aracı sollamak",
        translation = "Kamyonet saatte otuz mil hızla gidiyordu, bu yüzden sürücü onu güvenli bir şekilde sollamaya karar verdi."
    ),
    InlineChoiceItem(
        prefix = "He missed his highway exit ramp and had to drive two miles further to legally make a ",
        optionA = "U-turn",
        optionB = "speed limit",
        correctOption = "U-turn",
        suffix = ".",
        emoji = "↩️",
        promptHint = "U dönüşü yapmak",
        translation = "Otoyol çıkış rampasını kaçırdı ve yasal olarak U dönüşü yapabilmek için iki mil daha sürmek zorunda kaldı."
    ),
    InlineChoiceItem(
        prefix = "Patrol officers signaled with flashing blue lights for the driver to ",
        optionA = "pull over",
        optionB = "merge",
        correctOption = "pull over",
        suffix = " onto the hard shoulder.",
        emoji = "🚨",
        promptHint = "Aracı sağa çekmek",
        translation = "Devriye polisleri çakar lambalarla sürücünün emniyet şeridine çekmesi için işaret verdi."
    )
)

val b2Topic8TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq1_1",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "A circular road intersection where entering vehicular flows navigate around a central island is a _____.",
        optionA = "roundabout",
        optionB = "crosswalk",
        optionC = "rest area",
        optionD = "lane",
        correctOption = "A",
        explanation = "Ortadaki ada etrafında dönülerek çıkış yapılan dairesel kavşak dönel kavşaktır (roundabout).",
        illustrationEmoji = "🔄"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq1_2",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "The legal maximum ceiling rate of velocity authorized for motor vehicles on a public roadway is the _____.",
        optionA = "speed limit",
        optionB = "speed bump",
        optionC = "rush hour",
        optionD = "junction",
        correctOption = "A",
        explanation = "Bir yolda araçların çıkabileceği yasal azami hız hız sınırıdır (speed limit).",
        illustrationEmoji = "🛑"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq1_3",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "An elevated artificial asphalt ridge built across residential avenues to force motorists to decelerate is a _____.",
        optionA = "speed bump",
        optionB = "pedestrian crossing",
        optionC = "roundabout",
        optionD = "lane",
        correctOption = "A",
        explanation = "Sürücülerin yavaşlamasını sağlamak amacıyla yola yapılan yapay yükselti kasis / hız tümseğidir (speed bump).",
        illustrationEmoji = "⚠️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq1_4",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "Vehicles advancing from the opposite direction along an adjoining opposing corridor represent _____.",
        optionA = "oncoming traffic",
        optionB = "road rage",
        optionC = "rush hour",
        optionD = "DUI",
        correctOption = "A",
        explanation = "Karşı şeritten veya aksi istikametten gelen araçlar karşıdan gelen trafiktir (oncoming traffic).",
        illustrationEmoji = "🚘"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq1_5",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "Hostile, explosive, or violent driving actions provoked by motorist disputes during traffic congestion is _____.",
        optionA = "road rage",
        optionB = "drink-driving",
        optionC = "delay",
        optionD = "crash",
        correctOption = "A",
        explanation = "Trafikte öfkelenip diğer sürücülere saldırganca davranma durumu 'road rage' (direksiyon başı öfke patlaması) olarak adlandırılır.",
        illustrationEmoji = "😡"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq1_6",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "The severe criminal misdemeanor of piloting a motor vehicle while impaired by intoxicants or alcohol is _____.",
        optionA = "DUI",
        optionB = "speeding",
        optionC = "overtaking",
        optionD = "stalling",
        correctOption = "A",
        explanation = "Alkollü veya uyuşturucu madde etkisi altında araç kullanmak 'DUI' (Driving Under the Influence) suçudur.",
        illustrationEmoji = "🍺"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq1_7",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "When an internal combustion engine cuts out and abruptly stops functioning due to clutch misapplication, it _____.",
        optionA = "stalls",
        optionB = "reverses",
        optionC = "merges",
        optionD = "yields",
        correctOption = "A",
        explanation = "Debriyaj hatası yüzünden aracın motorunun ansızın durması 'stall' (stop etmek) fiilidir.",
        illustrationEmoji = "🛑"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq1_8",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "The legal prerogative authorizing a vehicle or pedestrian to proceed with priority before others is having the _____.",
        optionA = "right of way",
        optionB = "speed bump",
        optionC = "turn signal",
        optionD = "rear-view mirror",
        correctOption = "A",
        explanation = "Trafikte diğerlerinden önce geçme yasal üstünlüğü geçiş hakkıdır (right of way).",
        illustrationEmoji = "🚶"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq1_9",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "To maneuver past a slower vehicle traveling ahead in the same orientation by using an adjacent passing lane is to _____ it.",
        optionA = "overtake",
        optionB = "reverse",
        optionC = "stall",
        optionD = "merge",
        correctOption = "A",
        explanation = "Aynı yönde giden yavaş bir aracın önüne geçmek 'overtake' (sollamak) eylemidir.",
        illustrationEmoji = "🏎️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq1_10",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "To steer an automobile rearward by engaging the transmission reverse gear is to _____.",
        optionA = "reverse",
        optionB = "merge",
        optionC = "overtake",
        optionD = "pull over",
        correctOption = "A",
        explanation = "Geri vitese takıp aracı geriye doğru sürmek 'reverse' (geri geri gitmek) fiilidir.",
        illustrationEmoji = "🔙"
    )
)

val b2Topic8TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq2_1",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "A marked pedestrian path painted across tarmac where walkers hold crossing priority is a _____.",
        optionA = "crosswalk",
        optionB = "roundabout",
        optionC = "speed camera",
        optionD = "junction",
        correctOption = "A",
        explanation = "Yayaların karşıdan karşıya güvenle geçmesi için asfalt üzerine çizilen geçit yaya geçididir (crosswalk / zebra crossing).",
        illustrationEmoji = "🚸"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq2_2",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "The times of daily commuting schedules when highway arterials experience peak vehicular density is _____.",
        optionA = "rush hour",
        optionB = "road rage",
        optionC = "delay",
        optionD = "DUI",
        correctOption = "A",
        explanation = "Sabah işe gidiş ve akşam dönüş gibi trafiğin kilitlendiği en yoğun saatler 'rush hour'dır.",
        illustrationEmoji = "🚦"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq2_3",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "A physical geographic convergence where two or more roadways intersect or branch apart is a _____.",
        optionA = "junction",
        optionB = "rest area",
        optionC = "speed bump",
        optionD = "indicator",
        correctOption = "A",
        explanation = "Birden fazla yolun kesiştiği veya birbirinden ayrıldığı nokta kavşaktır (junction).",
        illustrationEmoji = "🔀"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq2_4",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "To sound the vehicle's acoustic warning horn to alert pedestrians or other drivers is to _____ the horn.",
        optionA = "honk",
        optionB = "slam",
        optionC = "stall",
        optionD = "reverse",
        correctOption = "A",
        explanation = "Kornaya basmak ve ses çıkarmak 'honk the horn' tabiridir.",
        illustrationEmoji = "📢"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq2_5",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "To apply emergency braking force violently and instantaneously to avert a collision is to _____ on the brakes.",
        optionA = "slam",
        optionB = "yield",
        optionC = "merge",
        optionD = "overtake",
        correctOption = "A",
        explanation = "Çarpışmayı önlemek için aniden frene son gücüyle basmak 'slam on the brakes' ile ifade edilir.",
        illustrationEmoji = "🛑"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq2_6",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "To engage the hand-operated secondary braking mechanism that anchors stationary wheels while parked is to set the _____.",
        optionA = "emergency brake",
        optionB = "turn signal",
        optionC = "rear-view mirror",
        optionD = "indicator",
        correctOption = "A",
        explanation = "Park halindeyken aracı sabitleyen el freni 'emergency brake / handbrake' olarak bilinir.",
        illustrationEmoji = "🅿️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq2_7",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "To grant transit priority to intersecting cross-traffic rather than proceeding aggressively is to _____.",
        optionA = "give way",
        optionB = "overtake",
        optionC = "stall",
        optionD = "speed",
        correctOption = "A",
        explanation = "Kesişen yoldaki araçlara öncelik tanıyıp yol vermek 'give way' (veya 'yield') ifadesidir.",
        illustrationEmoji = "🔻"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq2_8",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "Smoothly steering an automobile from an on-ramp into the continuous traffic flow of an expressway is to _____.",
        optionA = "merge",
        optionB = "reverse",
        optionC = "stall",
        optionD = "pull over",
        correctOption = "A",
        explanation = "Katılım rampasından otoyoldaki akan trafiğe dahil olmak 'merge' (katılmak) eylemidir.",
        illustrationEmoji = "🛣️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq2_9",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "When traffic officers command a motorist to halt alongside the roadway shoulder for inspection, the driver gets _____.",
        optionA = "pulled over",
        optionB = "merged",
        optionC = "overtaken",
        optionD = "stalled",
        correctOption = "A",
        explanation = "Trafik polisinin bir aracı durdurup kenara çektirmesi sürücünün 'get pulled over' olmasıdır.",
        illustrationEmoji = "🚨"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq2_10",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "To be issued an official financial citation or penalty notice by the traffic police for a motoring infringement is to _____.",
        optionA = "get a ticket",
        optionB = "slam the brakes",
        optionC = "yield",
        optionD = "make a U-turn",
        correctOption = "A",
        explanation = "Trafik kuralı ihlali sebebiyle para cezası makbuzu almak 'get a ticket' veya 'be fined' kalıbıdır.",
        illustrationEmoji = "🎫"
    )
)

val b2Topic8TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq3_1",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "To avoid an accident, the driver had to quickly switch to another _____.",
        optionA = "roundabout",
        optionB = "DUI",
        optionC = "crosswalk",
        optionD = "lane",
        correctOption = "D",
        explanation = "Kazadan kaçınmak için sürücü hızla başka bir şeride (lane) geçmek zorunda kaldı.",
        illustrationEmoji = "🛣️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq3_2",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "_____ incidents are often caused by stress and frustration while driving.",
        optionA = "Merge",
        optionB = "Road rage",
        optionC = "DUI",
        optionD = "Brake",
        correctOption = "B",
        explanation = "Direksiyon başı öfke ve şiddet olayları (road rage) stres ve sabırsızlıktan kaynaklanır.",
        illustrationEmoji = "😡"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq3_3",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "He was drunk at the wheel and was arrested for _____.",
        optionA = "get pulled over",
        optionB = "reverse",
        optionC = "DUI",
        optionD = "change gears",
        correctOption = "C",
        explanation = "Direksiyonda alkollü yakalanan kişi alkollü araç kullanmaktan (DUI) tutuklanır.",
        illustrationEmoji = "🍺"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq3_4",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "In a manual car, it's important to know how to smoothly _____.",
        optionA = "be fined",
        optionB = "change gears",
        optionC = "honk",
        optionD = "stall",
        correctOption = "B",
        explanation = "Düz vitesli bir arabada sarsıntısız vites değiştirmeyi (change gears) bilmek önemlidir.",
        illustrationEmoji = "🕹️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq3_5",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "If a car suddenly cuts you off, your immediate reaction might be to _____ the horn.",
        optionA = "honk",
        optionB = "brake",
        optionC = "merge",
        optionD = "yield",
        correctOption = "A",
        explanation = "Biri önünüze aniden kırdığında kornaya basmak 'honk the horn' olarak kullanılır.",
        illustrationEmoji = "📢"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq3_6",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "If a car's engine suddenly _____ while driving, it might cause a hazardous situation.",
        optionA = "merges",
        optionB = "reverses",
        optionC = "stalls",
        optionD = "gets pulled over",
        correctOption = "C",
        explanation = "Sürüş esnasında motorun aniden stop etmesi (stalls) tehlikeli bir durum yaratabilir.",
        illustrationEmoji = "🛑"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq3_7",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "On a busy highway, it's important to safely _____ into the flow of traffic.",
        optionA = "reverse",
        optionB = "merge",
        optionC = "overtake",
        optionD = "pull over",
        correctOption = "B",
        explanation = "Yoğun bir otoyolda akan trafiğe emniyetle katılmak (merge) gerekir.",
        illustrationEmoji = "🛣️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq3_8",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "In a tight parking spot, you might have to _____ several times to align your car correctly.",
        optionA = "change lanes",
        optionB = "give way",
        optionC = "pull over",
        optionD = "reverse",
        correctOption = "D",
        explanation = "Dar bir park yerinde aracı hizalamak için birkaç kez geri gitmek (reverse) gerekebilir.",
        illustrationEmoji = "🔙"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq3_9",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "If you exceed the speed limit, you may _____ by the police.",
        optionA = "change gears",
        optionB = "get pulled over",
        optionC = "yield",
        optionD = "stall",
        correctOption = "B",
        explanation = "Hız limitini aşarsanız polis tarafından kenara çekilip durdurulabilirsiniz (get pulled over).",
        illustrationEmoji = "🚨"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t08_tq3_10",
        unitTitle = "B2 Topic 8: Cars, roads and traffic",
        questionText = "If you don't slow down, you will _____.",
        optionA = "merge",
        optionB = "get a ticket",
        optionC = "reverse",
        optionD = "DUI",
        correctOption = "B",
        explanation = "Yavaşlamazsanız ceza yersiniz (get a ticket).",
        illustrationEmoji = "🎫"
    )
)

