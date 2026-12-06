package com.example.data.repository

import com.example.data.model.InlineChoiceItem

/**
 * Repository containing all 30 sentences for each of the 8 Themes (240 sentences total)
 * for Activity 4: "Doğru Kelimeyi Seç" (Choose Right Word).
 *
 * Each Theme has 3 Adım (Step), and each Adım has exactly 10 questions.
 */
object ThemeInlineSentencesRepository {

    fun getItemsForTheme(themeNumber: Int, stepNumber: Int): List<InlineChoiceItem> {
        val themeKey = themeNumber.coerceIn(1, 8)
        val allSentencesForTheme = themeSentences[themeKey] ?: emptyList()
        // stepNumber is 1..3
        val startIndex = ((stepNumber - 1).coerceIn(0, 2)) * 10
        val sublist = allSentencesForTheme.drop(startIndex).take(10)
        return if (sublist.isNotEmpty()) sublist else allSentencesForTheme.take(10)
    }


    private val wordMeaningMap: Map<String, String> = mapOf(
        "abandon" to "terk etmek",
        "abide by" to "uymak, riayet etmek",
        "abrupt" to "Ani",
        "abstain from" to "çekimser kalmak, kaçınmak",
        "abundant" to "Bol",
        "abuse" to "suistimal etmek",
        "accelerate" to "hızlandırmak",
        "accidentally" to "Kazara",
        "accommodate" to "konaklama sağlamak / barındırmak",
        "accompany" to "eşlik etmek",
        "accomplishment" to "başarı",
        "account for" to "oluşturmak, açıklamak",
        "accurately" to "doğru bir şekilde",
        "acquire" to "edinmek",
        "administrative" to "idari, yönetsel",
        "adopt" to "evlat edinmek",
        "advance" to "ilerleme",
        "adversely" to "olumsuz şekilde",
        "advisable" to "tavsiye edilen, akıllıca",
        "advocate" to "savunmak, desteklemek",
        "afflict" to "etkilemek",
        "affordable" to "uygun fiyatlı",
        "allegedly" to "iddiaya göre",
        "alleviate" to "hafifletmek, azaltmak",
        "alliance" to "ittifak",
        "alliances" to "ittifaklar",
        "allocate" to "tahsis etmek, ayırmak",
        "amount to" to "Eşit olmak, eşdeğer olmak",
        "ancestor" to "ata, ecdat",
        "ancestors" to "atalar",
        "antagonize" to "düşman etmek, kışkırtmak",
        "apparent" to "açık, belirgin",
        "approach" to "yaklaşım / yöntem",
        "appropriate" to "uygun",
        "approximately" to "Yaklaşık olarak",
        "arbitrarily" to "rastgele",
        "artificial" to "yapay",
        "assumption" to "varsayım",
        "attachment" to "bağlanma",
        "attitude" to "tutum / tavır",
        "authority" to "yetki, otorite",
        "autonomy" to "özerklik",
        "avoid" to "kaçınmak",
        "awareness" to "Farkındalık",
        "back up" to "desteklemek, yedeklemek",
        "bankruptcy" to "iflas",
        "beneficial" to "faydalı",
        "bias" to "önyargı, taraflılık",
        "bog down" to "çıkmaza girmek, batmak",
        "boost" to "artırmak",
        "branch out" to "yeni alanlara açılmak",
        "break down" to "bozulmak, çökmek",
        "break off" to "ilişkiyi kesmek, koparmak",
        "break out" to "patlak vermek",
        "breakthrough" to "çığır açan buluş",
        "briefly" to "kısaca",
        "bring about" to "neden olmak, yol açmak",
        "bring down" to "indirmek",
        "bring out" to "piyasaya sürmek, ortaya çıkarmak",
        "burden" to "yük / sorumluluk",
        "call off" to "iptal etmek",
        "capability" to "yetenek, kabiliyet",
        "carry out" to "gerçekleştirmek, yürütmek",
        "cash in on" to "fırsata çevirmek",
        "catastrophic" to "felaket, katastrofik",
        "cater to" to "hitap etmek, karşılamak",
        "cautious" to "tedbirli, temkinli",
        "cautiously" to "dikkatlice",
        "ceasefire" to "ateşkes",
        "centrepiece" to "merkez parça, en önemli bölüm",
        "challenge" to "meydan okumak, zorlamak",
        "clarify" to "açıklığa kavuşturmak",
        "classify" to "sınıflandırmak",
        "clog up" to "tıkanmak",
        "close down" to "kapatmak, kepenk indirmek",
        "closely" to "Yakından",
        "collaborate" to "iş birliği yapmak",
        "collaborative" to "işbirlikçi",
        "collapse" to "çökmek",
        "collision" to "Çarpışma",
        "come across" to "rastlamak",
        "come down with" to "yakalanmak (hastalığa)",
        "come out" to "yayımlanmak, ortaya çıkmak",
        "come up with" to "bulmak, ileri sürmek",
        "commitment" to "bağlılık",
        "compatible" to "uyumlu",
        "compete with" to "ile rekabet etmek",
        "competitive" to "rekabetçi",
        "compile" to "derlemek, toplamak",
        "complicating" to "karmaşıklaştıran",
        "compliment" to "iltifat",
        "comprehensively" to "kapsamlı şekilde",
        "compromise" to "uzlaşmak, ödün vermek",
        "compulsory" to "zorunlu",
        "concern" to "endişe, mesele",
        "condemn" to "kınamak",
        "condition" to "durum, koşul",
        "confidence" to "güven",
        "confidential" to "gizli",
        "conformity" to "uyum sağlama / itaat",
        "confusing" to "kafa karıştırıcı",
        "conquer" to "fethetmek",
        "conscious" to "Bilinçli",
        "consecutively" to "ardışık olarak",
        "consistent" to "tutarlı",
        "constant" to "sabit, sürekli",
        "construct" to "inşa etmek, yapmak",
        "consumption" to "Tüketim",
        "contagious" to "bulaşıcı",
        "contaminate" to "kirletmek, bulaştırmak",
        "contamination" to "Kirlilik",
        "contentment" to "memnuniyet",
        "convenience" to "kolaylık",
        "cope with" to "başa çıkmak, üstesinden gelmek",
        "corruption" to "yolsuzluk",
        "counter" to "karşı gelmek, zıt",
        "crack down on" to "sert önlemler almak",
        "crucial" to "Hayati, çok önemli",
        "cultivation" to "yetiştirme, tarım",
        "curable" to "tedavi edilebilir",
        "curb" to "dizginlemek, frenlemek",
        "customary" to "alışılmış, geleneksel",
        "cut down on" to "azaltmak, kısmak",
        "cut off" to "kesmek",
        "deal with" to "başa çıkmak",
        "decay" to "çürümek, bozulmak",
        "deception" to "aldatma",
        "decisively" to "kararlı bir şekilde",
        "decline" to "azalmak, reddetmek",
        "dedicated" to "özverili, kendini adamış",
        "defective" to "kusurlu",
        "defend" to "savunmak",
        "defiantly" to "yetersiz şekilde",
        "deficit" to "açık, eksik",
        "deliberately" to "kasıtlı olarak",
        "demand" to "talep",
        "densely" to "Sıkıca",
        "deploy" to "konuşlandırmak / hazır hale getirmek",
        "depreciate" to "değeri düşmek",
        "derive from" to "-den türemek, -den gelmek",
        "destruction" to "Yıkım",
        "detect" to "tespit etmek, saptamak",
        "deteriorate" to "kötüleşmek, fenalaşmak",
        "detrimental" to "zararlı",
        "devastation" to "yıkım",
        "devise" to "tasarlamak",
        "devote" to "adamak",
        "diagnose" to "teşhis koymak",
        "differ" to "farklılık göstermek",
        "differed" to "farklılık gösterdi",
        "dignity" to "haysiyet, onur",
        "diligently" to "özenle, azimle",
        "diplomacy" to "diplomasi",
        "disapproving" to "onaylamayan",
        "disastrous" to "Felaket",
        "discard" to "atmak, elden çıkarmak",
        "discrimination" to "ayrımcılık",
        "disorder" to "bozukluk, düzensizlik",
        "disperse" to "Dağıtmak",
        "distinct" to "belirgin, farklı",
        "disturb" to "rahatsız etmek",
        "dive into" to "derinlemesine başlamak",
        "divergence" to "farklılaşma, ayrışma",
        "diverse" to "çeşitli",
        "divisively" to "ayrıştırıcı şekilde",
        "do away with" to "ortadan kaldırmak",
        "downside" to "olumsuz yön",
        "dramatically" to "Önemli ölçüde",
        "drastically" to "büyük ölçüde",
        "draw on" to "yararlanmak",
        "draw up" to "hazırlamak, kaleme almak",
        "drought" to "Kuraklık",
        "duplicate" to "birebir kopyalamak",
        "economy" to "ekonomi",
        "effectively" to "etkili bir şekilde",
        "efficiency" to "verimlilik",
        "efficient" to "Verimli, etkili",
        "elevated" to "yüksek düzeyde",
        "emerge" to "ortaya çıkmak",
        "emit" to "Yaymak, salmak",
        "employ" to "işe almak, çalıştırmak",
        "encompass" to "kapsamak",
        "encounter" to "karşılaşma",
        "end up" to "sonuçlanmak",
        "endure" to "katlanmak, dayanmak",
        "enhance" to "geliştirmek, artırmak",
        "enormous" to "çok büyük",
        "entirely" to "tamamente",
        "equality" to "eşitlik",
        "equate" to "eşit görmek / denk tutmak",
        "eradicate" to "kökünü kurutmak",
        "escalate" to "tırmanmak, tırmandırmak",
        "essential" to "önemli",
        "estimate" to "tahmin etmek",
        "evaporate" to "Buharlaşmak",
        "evenly" to "eşit şekilde",
        "eventually" to "sonunda, nihayetinde",
        "exactly" to "tam olarak",
        "examine" to "incelemek",
        "excavation" to "kazı",
        "excessive" to "aşırı",
        "exclusively" to "sadece, yalnızca",
        "executive" to "yönetici, yürütme",
        "exhibition" to "sergi",
        "expansion" to "genişleme",
        "exposure" to "maruz kalma",
        "extensively" to "kapsamlı şekilde",
        "extinction" to "Soy tükenmesi",
        "extract" to "Çıkarmak, çekmek",
        "facilitate" to "kolaylaştırmak",
        "facilitated" to "kolaylaştırdı",
        "facility" to "kolaylık, tesis",
        "fall apart" to "parçalanmak, dağılmak",
        "fall behind" to "geride kalmak",
        "fall through" to "gerçekleşmemek",
        "fatal" to "ölümcül",
        "feasible" to "yapılabilir",
        "fierce" to "sert / şiddetli",
        "figure out" to "anlamak, çözmek",
        "fill out" to "doldurmak",
        "find out" to "öğrenmek",
        "firmly" to "sıkıca",
        "fit into" to "uyum sağlamak",
        "flare up" to "alevlenmek, patlak vermek",
        "flee" to "kaçmak",
        "flourish" to "gelişmek",
        "fluctuate" to "dalgalanmak",
        "foster" to "geliştirmek / teşvik etmek",
        "frankly" to "açıkçası / dürüstçe",
        "frequently" to "sık sık",
        "fundamentally" to "temelde / esas olarak",
        "futile" to "boşuna, gereksiz",
        "get along" to "iyi geçinmek",
        "get away" to "kaçmak, uzaklaşmak",
        "get over" to "atlatmak, üstesinden gelmek",
        "get through" to "üstesinden gelmek",
        "give away" to "bedava vermek",
        "give in" to "pes etmek, teslim olmak",
        "give off" to "yaymak (koku, ışık vb.)",
        "give rise to" to "yol açmak, sebep olmak",
        "give up" to "bırakmak, vazgeçmek",
        "go away" to "gitmek, uzaklaşmak",
        "go through" to "yaşamak, başından geçmek",
        "gorgeous" to "muhteşem",
        "gradually" to "kademeli olarak",
        "gratefully" to "minnetle",
        "hamper" to "engellemek",
        "hand down" to "nesilden nesile aktarmak",
        "handed down" to "nesilden nesile aktarılan",
        "hardly" to "neredeyse hiç",
        "harvest" to "Hasat etmek",
        "heir" to "mirasçı",
        "heritage" to "miras",
        "hesitate" to "tereddüt etmek",
        "hinder" to "engellemek",
        "hold onto" to "sıkıca tutunmak",
        "hold out" to "direnmek, uzatmak",
        "hostility" to "düşmanlık",
        "identification" to "kimlik, kimlik belgesi",
        "immediately" to "Hemen, derhal",
        "immensely" to "son derece",
        "immune" to "bağışık",
        "impair" to "zarar vermek",
        "impartial" to "tarafsız, adil",
        "implicitly" to "dolaylı olarak",
        "impressive" to "etkileyici",
        "inadequate" to "yetersiz",
        "incentive" to "teşvik",
        "inclusion" to "dahil etme",
        "increasingly" to "Artan bir şekilde",
        "incredible" to "inanılmaz",
        "independent" to "bağımsız",
        "indicate" to "göstermek",
        "indigenous" to "yerli",
        "indirectly" to "dolaylı olarak",
        "inevitably" to "Kaçınılmaz bir şekilde",
        "inhabit" to "yaşamak",
        "initially" to "başlangıçta",
        "innocence" to "masumiyet",
        "innovative" to "yenilikçi",
        "inscribe" to "kazımak, yazmak",
        "insert" to "eklemek",
        "insight" to "içgörü",
        "insist" to "ısrar etmek",
        "instantly" to "anında",
        "intake" to "alım",
        "integrate" to "entegre etmek / topluma katmak",
        "intend" to "niyet etmek",
        "intense" to "yoğun",
        "intervene in" to "müdahale etmek",
        "intervention" to "müdahale",
        "introduce" to "tanıtmak",
        "invade" to "istila etmek",
        "invasion" to "istila",
        "invention" to "icat",
        "iron out" to "sorunları çözmek, pürüzleri gidermek",
        "irrigation" to "Sulama",
        "isolation" to "izolasyon / yalnızlaşma",
        "issue" to "konu, sorun",
        "jeopardise" to "Tehlikeye atmak",
        "justice" to "adalet",
        "keep off" to "uzak durmak",
        "keep on" to "devam etmek",
        "keep up" to "sürdürmek",
        "keep up with" to "ayak uydurmak",
        "lay off" to "işten çıkarmak",
        "lead to" to "Yol açmak, neden olmak",
        "legitimize" to "meşrulaştırmak",
        "let down" to "hayal kırıklığına uğratmak",
        "lethal" to "ölümcül",
        "lightly" to "hafifçe",
        "likely" to "muhtemel / olası",
        "limiting" to "sınırlayıcı",
        "live on" to "geçinmek",
        "look for" to "aramak",
        "look into" to "İncelemek, araştırmak",
        "look to" to "bakmak",
        "loosely" to "gevşek bir şekilde",
        "lucrative" to "karlı, kazançlı",
        "maintain" to "sürdürmek",
        "major" to "önemli, büyük",
        "make up" to "uydurmak",
        "make up for" to "telafi etmek",
        "markedly" to "belirgin şekilde",
        "massive" to "Büyük, devasa",
        "measurable" to "ölçülebilir",
        "mediate" to "arabuluculuk yapmak",
        "medication" to "ilaç",
        "merely" to "Sadece, yalnızca",
        "merge" to "birleşmek",
        "migrate" to "göç etmek",
        "mindful" to "bilinçli / dikkatli",
        "moderate" to "orta düzeyde",
        "modify" to "değiştirmek",
        "monitor" to "izlemek, denetlemek",
        "monopoly" to "tekel",
        "monument" to "anıt",
        "mutually" to "karşılıklı olarak",
        "mysteriously" to "gizemli bir şekilde",
        "necessarily" to "zorunlu olarak",
        "negligible" to "ihmal edilebilir",
        "negotiation" to "müzakere",
        "nominate" to "aday göstermek",
        "notice" to "fark etmek",
        "noticed" to "fark edilen",
        "numerous" to "çok sayıda",
        "nurture" to "Beslemek, büyütmek",
        "nutritious" to "besleyici",
        "obsessed" to "takıntılı",
        "obsolete" to "modası geçmiş, demode",
        "obviously" to "açıkça, belli ki",
        "occasionally" to "ara sıra",
        "occupation" to "meslek",
        "offensive" to "saldırgan, kırıcı",
        "oppression" to "baskı, zulüm",
        "outbreak" to "salgın",
        "outdated" to "modası geçmiş, çağdışı",
        "overcome" to "üstesinden gelmek",
        "overlook" to "gözden kaçırmak",
        "overly" to "aşırı derecede, fazlasıyla",
        "overthrow" to "devirmek, alaşağı etmek",
        "pass on" to "iletmek, aktarmak",
        "pass out" to "bayılmak, dağıtmak",
        "passed out" to "bayılmış",
        "perception" to "algı",
        "perfectly" to "mükemmel bir şekilde",
        "permanent" to "kalıcı",
        "persuade" to "ikna etmek",
        "phase out" to "kademeli olarak kaldırmak",
        "pick up" to "toplamak, öğrenmek",
        "potentially" to "potansiyel olarak",
        "poverty" to "yoksulluk",
        "practical" to "kullanışlı, pratik",
        "precaution" to "önlem",
        "precede" to "önce gelmek",
        "precious" to "değerli, kıymetli",
        "precipitation" to "Yağış",
        "precise" to "kesin, net",
        "predictable" to "Tahmin edilebilir",
        "predominant" to "baskın, yaygın",
        "prejudice" to "önyargı",
        "prescribe" to "reçete yazmak",
        "preserve" to "korumak",
        "prevalent" to "yaygın",
        "prevent" to "önlemek",
        "previously" to "önceden",
        "primarily" to "öncelikle",
        "primitive" to "ilkel",
        "priority" to "öncelik",
        "privilege" to "ayrıcalık",
        "process" to "süreç",
        "profound" to "derin, etkileyici",
        "progress" to "ilerlemek",
        "prohibit" to "yasaklamak",
        "prominently" to "belirgin bir şekilde",
        "promise" to "söz vermek",
        "promotion" to "tanıtım",
        "properly" to "uygun şekilde",
        "prosperity" to "refah, zenginlik",
        "provable" to "kanıtlanabilir",
        "provide" to "sağlamak",
        "province" to "eyalet, il",
        "provoke" to "kışkırtmak",
        "proximity" to "yakınlık",
        "pull down" to "yıkmak",
        "pull through" to "iyileşmek, badireyi atlatmak",
        "pulled through" to "iyileşti, atlattı",
        "purify" to "arıtmak, temizlemek",
        "push for" to "baskı yapmak, zorlamak",
        "put aside" to "bir kenara koymak",
        "put forward" to "İleri sürmek, önermek",
        "put off" to "ertelemek",
        "put out" to "Söndürmek, dışarı koymak",
        "put through" to "tamamlamak",
        "put up with" to "tahammül etmek, katlanmak",
        "quantity" to "miktar",
        "rapidly" to "hızla",
        "ratify" to "onaylamak (antlaşmayı)",
        "reach out to" to "ulaşmak, yardım eli uzatmak",
        "readily" to "isteyerek / kolayca",
        "reasonable" to "makul / mantıklı",
        "rebellion" to "isyan, ayaklanma",
        "reconcile" to "uzlaştırmak, barıştırmak",
        "recover" to "iyileşmek, toparlanmak",
        "rectify" to "düzeltmek",
        "redundant" to "gereksiz, fazlalık",
        "refer to" to "bahsetmek",
        "reflect on" to "üzerinde düşünmek, yansımak",
        "refrain from" to "kaçınmak, çekinmek",
        "reign" to "hüküm sürmek, saltanat",
        "reinforce" to "güçlendirmek",
        "rejection" to "reddedilme",
        "relatively" to "nispeten",
        "release" to "Serbest bırakmak, yayımlamak",
        "relic" to "kalıntı, yadigar",
        "relics" to "kalıntılar, yadigarlar",
        "rely on" to "güvenmek / bel bağlamak",
        "remain" to "kalmak",
        "remarkably" to "dikkat çekici şekilde",
        "repeatedly" to "tekrar tekrar",
        "replicate" to "birebir kopyalamak",
        "reputation" to "itibar",
        "requirement" to "gereklilik",
        "resident" to "ikamet eden kişi / sakin",
        "resistance" to "direnç",
        "resolve" to "çözmek, kararlılık",
        "resort to" to "başvurmak, son çare olarak yapmak",
        "respiration" to "solunum",
        "rest on" to "dayanmak (birine ve birşeye)",
        "result from" to "den kaynaklanmak",
        "result in" to "sonuçlanmak",
        "retrieve" to "geri almak",
        "reveal" to "ortaya çıkarmak",
        "revenue" to "gelir",
        "reverse" to "tersine çevirmek",
        "revoke" to "iptal etmek, feshetmek",
        "rivalry" to "rekabet",
        "robust" to "güçlü, sağlıklı",
        "roughly" to "yaklaşık olarak",
        "ruin" to "mahvetmek, harabe",
        "rule" to "yönetmek, kural",
        "run into" to "beklenmedik şekilde karşılaşmak",
        "run out" to "Tükenmek, bitmek",
        "run out of" to "tükenmek, bitmek",
        "sanctions" to "yaptırımlar",
        "sarcastic" to "alaycı",
        "scale down" to "Küçültmek, ölçek küçültme",
        "scent" to "koku (hoş)",
        "seemingly" to "görünüşte",
        "sell out" to "tükenmek, tümünü satmak",
        "sensitive" to "hassas",
        "separately" to "ayrı ayrı",
        "set back" to "geciktirmek, geriye götürmek",
        "set out" to "yola çıkmak, girişmek",
        "set up" to "kurmak",
        "settlement" to "yerleşim",
        "shift" to "değişim",
        "shortage" to "Kıtlık, eksiklik",
        "significantly" to "önemli ölçüde",
        "similar" to "benzer",
        "slightly" to "hafifçe, biraz",
        "solidarity" to "dayanışma",
        "sort out" to "çözmek, halletmek",
        "sovereignty" to "egemenlik",
        "spark off" to "kıvılcımını çakmak, tetiklemek",
        "speak out against" to "aleyhinde ses yükseltmek",
        "speculation" to "varsayım",
        "spontaneously" to "kendiliğinden",
        "spread" to "Yayılmak, yaymak",
        "spring up" to "hızla yayılmak",
        "stagnate" to "durgunlaşmak",
        "stamp out" to "kökünü kazımak",
        "stand up for" to "savunmak, arka çıkmak",
        "stardom" to "şöhret",
        "stave off" to "önlemek",
        "stem from" to "den kaynaklanmak, ileri gelmek",
        "step down" to "istifa etmek, çekilmek",
        "strategy" to "strateji",
        "strike" to "Vurmak, grev",
        "subsequent" to "sonraki",
        "subsidy" to "mali destek, sübvansiyon",
        "substance" to "madde",
        "substantially" to "büyük ölçüde, önemli derecede",
        "substitute" to "değiştirmek, yerine kullanmak",
        "subtle" to "ince, belli belirsiz",
        "sufficient" to "yeterli",
        "superseded" to "yerini almış, geride kalmış",
        "supplement" to "takviye",
        "supportive" to "destekleyici, destek veren",
        "surrender" to "teslim olmak",
        "surround" to "çevrelemek",
        "suspect" to "şüphelenmek, şüpheli",
        "suspicion" to "şüphe",
        "tackle" to "ele almak, mücadele etmek",
        "tactfully" to "düşünceli/kibar bir şekilde, incelikle",
        "take a toll on" to "zarar vermek, yıpratmak",
        "take after" to "benzemek",
        "take away" to "Alıp götürmek, uzaklaştırmak, ortadan kaldırmak",
        "take down" to "not almak",
        "take in" to "anlamak, kavramak",
        "take off" to "hızla başarı kazanmak",
        "take on" to "üstlenmek",
        "take over" to "devralmak",
        "take up" to "(yeni birşey yapmaya) başlamak",
        "threaten" to "tehdit etmek",
        "thrive" to "gelişmek, serpilmek",
        "tightly" to "sıkıca",
        "tolerate" to "hoşgörmek, katlanmak",
        "transmit" to "iletmek",
        "treaties" to "antlaşmalar",
        "treatment" to "tedavi",
        "treaty" to "antlaşma",
        "trivial" to "önemsiz",
        "turn down" to "reddetmek",
        "turn into" to "dönüşmek",
        "ultimately" to "sonunda",
        "undergo" to "geçirmek, maruz kalmak, yaşamak",
        "undermine" to "baltalamak, sarsmak",
        "undoubtedly" to "şüphesiz",
        "unexpectedly" to "beklenmedik bir şekilde",
        "unfortunately" to "Maalesef, ne yazık ki",
        "uniquely" to "benzersiz şekilde",
        "utilize" to "faydalanmak, kullanmak",
        "vanish" to "yok olmak",
        "variably" to "değişken şekilde",
        "violate" to "ihlal etmek",
        "virtually" to "neredeyse",
        "visible" to "Görünür, belirgin",
        "visualise" to "gözünde canlandırmak",
        "vividly" to "canlı bir şekilde",
        "vulnerability" to "savunmasızlık, hassasiyet",
        "vulnerable" to "Savunmasız, hassas",
        "ward off" to "defetmek, savuşturmak",
        "wear down" to "yıpratmak, aşındırmak",
        "wear out" to "aşırı yormak, tüketmek, yıpratmak",
        "welfare" to "refah, esenlik",
        "widely" to "geniş çapta, bir çok kişi tarafından",
        "wipe out" to "yok etmek, silmek",
        "wiped out" to "yok etti, sildi",
        "withdraw" to "geri çekilmek",
        "withstand" to "dayanmak, karşı koymak",
        "work out" to "çalışmak, egzersiz yapmak",
        "worsen" to "kötüleşmek",
        "worship" to "ibadet etmek, tapmak"
    )

    fun getWordMeaning(word: String): String {
        val key = word.lowercase().trim()
        return wordMeaningMap[key] ?: ""
    }

    private val themeSentences: Map<Int, List<InlineChoiceItem>> = mapOf(
        // ==================== THEME 1 ====================
        1 to listOf(
            // --- Theme 1 Adım 1 (Questions 1-10) ---
            InlineChoiceItem(
                prefix = "A hobby does not have to cost much; certain activities, such as running or hiking, are quite ",
                optionA = "affordable",
                optionB = "incredible",
                correctOption = "affordable",
                suffix = ".",
                promptHint = "uygun fiyatlı",
                translation = "Bir hobinin çok pahalı olması gerekmez; koşu veya doğa yürüyüşü gibi bazı aktiviteler oldukça uygundur."
            ),
            InlineChoiceItem(
                prefix = "The chess players become extremely ",
                optionA = "beneficial",
                optionB = "competitive",
                correctOption = "competitive",
                suffix = " as everyone tries hard to win and display their strategic skills.",
                promptHint = "rekabetçi",
                translation = "Satranç oyuncuları, herkes kazanmak ve stratejik becerilerini sergilemek için çok çabaladıkça son derece rekabetçi hale gelir."
            ),
            InlineChoiceItem(
                prefix = "A safety helmet and a life jacket are ",
                optionA = "dedicated",
                optionB = "essential",
                correctOption = "essential",
                suffix = " for rafting; not wearing them can greatly increase the risk of injury.",
                promptHint = "önemli, gerekli",
                translation = "Rafting için güvenlik kaskı ve can yeleği gereklidir; bunları takmamak yaralanma riskini büyük ölçüde artırabilir."
            ),
            InlineChoiceItem(
                prefix = "Gathering with your loved ones and playing board games is a ",
                optionA = "numerous",
                optionB = "prevalent",
                correctOption = "prevalent",
                suffix = " pastime in the wintertime.",
                promptHint = "yaygın",
                translation = "Sevdiklerinizle bir araya gelip masa oyunları oynamak, kış aylarında yaygın bir boş zaman etkinliğidir."
            ),
            InlineChoiceItem(
                prefix = "Fitness enthusiasts must cope with the challenges of ",
                optionA = "intense",
                optionB = "trivial",
                correctOption = "intense",
                suffix = " training in order to gain strength and endurance.",
                promptHint = "yoğun",
                translation = "Fitness meraklıları, güç ve dayanıklılık kazanmak için yoğun antrenmanların zorluklarıyla baş etmek zorundadır."
            ),
            InlineChoiceItem(
                prefix = "The actors rehearse ",
                optionA = "occasionally",
                optionB = "diligently",
                correctOption = "diligently",
                suffix = " until they perfect their lines and performances for a successful stage production.",
                promptHint = "özenle, azimle",
                translation = "Oyuncular, başarılı bir sahne prodüksiyonu için repliklerini ve performanslarını kusursuzlaştırana kadar özenle prova yaparlar."
            ),
            InlineChoiceItem(
                prefix = "The discussion about Sunday plans goes around different activities, but ",
                optionA = "ultimately",
                optionB = "gradually",
                correctOption = "ultimately",
                suffix = ", everyone agrees to go camping.",
                promptHint = "sonunda",
                translation = "Pazar günü planlarıyla ilgili tartışma farklı aktiviteler etrafında döner, ancak sonunda herkes kampa gitme konusunda anlaşır."
            ),
            InlineChoiceItem(
                prefix = "The dance instructor shows the steps ",
                optionA = "repeatedly",
                optionB = "briefly",
                correctOption = "repeatedly",
                suffix = " to ensure everyone in the class learns the choreography.",
                promptHint = "tekrar tekrar",
                translation = "Dans eğitmeni, sınıftaki herkesin koreografiyi öğrenmesini sağlamak için adımları tekrar tekrar gösterir."
            ),
            InlineChoiceItem(
                prefix = "After enough practice, skating skills improve ",
                optionA = "firmly",
                optionB = "significantly",
                correctOption = "significantly",
                suffix = ", and skaters perform more confidently on the ice.",
                promptHint = "önemli ölçüde",
                translation = "Yeterli pratikten sonra paten kayma becerileri önemli ölçüde gelişir ve patenciler buzda daha özgüvenli performans sergiler."
            ),
            InlineChoiceItem(
                prefix = "For their weekend hike, the group ",
                optionA = "perfectly",
                optionB = "arbitrarily",
                correctOption = "arbitrarily",
                suffix = " chooses a route from the map because they love the excitement of an unplanned adventure.",
                promptHint = "rastgele",
                translation = "Hafta sonu doğa yürüyüşü için grup, plansız bir maceranın heyecanını sevdikleri için haritadan rastgele bir rota seçer."
            ),

            // --- Theme 1 Adım 2 (Questions 11-20) ---
            InlineChoiceItem(
                prefix = "Due to the sudden thunderstorm, the committee had to ",
                optionA = "call off",
                optionB = "spring up",
                correctOption = "call off",
                suffix = " the outdoor festival until next month.",
                promptHint = "iptal etmek",
                translation = "Beklenmedik fırtına nedeniyle komite, açık hava festivalini gelecek aya kadar iptal etmek zorunda kaldı."
            ),
            InlineChoiceItem(
                prefix = "Regular physical activities are highly ",
                optionA = "beneficial",
                optionB = "trivial",
                correctOption = "beneficial",
                suffix = " to both your mental health and bodily strength.",
                promptHint = "faydalı",
                translation = "Düzenli fiziksel aktiviteler hem zihinsel sağlığınıza hem de bedensel gücünüze son derece faydalıdır."
            ),
            InlineChoiceItem(
                prefix = "The coach was thrilled to see the young player's ",
                optionA = "confidence",
                optionB = "rivalry",
                correctOption = "confidence",
                suffix = " grow before the decisive match.",
                promptHint = "güven",
                translation = "Antrenör, belirleyici maçtan önce genç oyuncunun güveninin arttığını görmekten büyük heyecan duydu."
            ),
            InlineChoiceItem(
                prefix = "Reading and solving puzzles help children ",
                optionA = "acquire",
                optionB = "differ",
                correctOption = "acquire",
                suffix = " new cognitive skills while entertaining them.",
                promptHint = "edinmek",
                translation = "Kitap okumak ve bulmaca çözmek, çocukların eğlenirken yeni bilişsel beceriler edinmelerine yardımcı olur."
            ),
            InlineChoiceItem(
                prefix = "Winning the marathon after months of painful injuries was an extraordinary ",
                optionA = "accomplishment",
                optionB = "requirement",
                correctOption = "accomplishment",
                suffix = " for the athlete.",
                promptHint = "başarı",
                translation = "Aylar süren acı verici sakatlıkların ardından maratonu kazanmak, atlet için olağanüstü bir başarıydı."
            ),
            InlineChoiceItem(
                prefix = "Extreme hiking can seriously ",
                optionA = "challenge",
                optionB = "provide",
                correctOption = "challenge",
                suffix = " your endurance, especially in freezing weather.",
                promptHint = "meydan okumak, zorlamak",
                translation = "Dağın zirvesinden gün batımı manzarası tek kelimeyle inanılmazdı ve tüm tırmanıcıları büyüledi."
            ),
            InlineChoiceItem(
                prefix = "The company decided to ",
                optionA = "cut off",
                optionB = "fill out",
                correctOption = "cut off",
                suffix = " its financial sponsorship because the team failed to follow the rules.",
                promptHint = "kesmek",
                translation = "Yarışma, her seviyedeki koşucunun katılabilmesi ve yeteneklerini sergileyebilmesi için bir fırsat sağlamaktadır."
            ),
            InlineChoiceItem(
                prefix = "You must be careful and ",
                optionA = "keep off",
                optionB = "look for",
                correctOption = "keep off",
                suffix = " the newly planted grass in the municipal park.",
                promptHint = "uzak durmak",
                translation = "Her iki taraf da hararetli tartışmalardan kaçınarak barışçıl ve adil bir anlaşmaya varmaya niyet etti."
            ),
            InlineChoiceItem(
                prefix = "The city council recently built a modern sports ",
                optionA = "facility",
                optionB = "occupation",
                correctOption = "facility",
                suffix = " equipped with tennis courts and an indoor pool.",
                promptHint = "kolaylık, tesis",
                translation = "Kişisel hedefler, bireylerin arzularına ve önceliklerine bağlı olarak büyük ölçüde farklılık gösterebilir."
            ),
            InlineChoiceItem(
                prefix = "To participate in the regional swimming competition, applicants must ",
                optionA = "fill out",
                optionB = "set back",
                correctOption = "fill out",
                suffix = " the online registration form.",
                promptHint = "doldurmak",
                translation = "Çoğu insan, dinlenmek ve temiz havanın tadını çıkarmak için hafta sonları ara sıra doğa yürüyüşüne çıkar."
            ),

            // --- Theme 1 Adım 3 (Questions 21-30) ---
            InlineChoiceItem(
                prefix = "Before crossing the deep river, the instructor held the rope ",
                optionA = "firmly",
                optionB = "diligently",
                correctOption = "firmly",
                suffix = " to secure everybody.",
                promptHint = "sıkıca",
                translation = "Akrobat, kalabalığı şaşırtan tehlikeli havada gösterisi boyunca güvenlik ipine sıkıca tutundu."
            ),
            InlineChoiceItem(
                prefix = "Beginners should practice patiently because swimming techniques improve ",
                optionA = "gradually",
                optionB = "repeatedly",
                correctOption = "gradually",
                suffix = " with regular effort.",
                promptHint = "kademeli olarak",
                translation = "İlkbahar yaklaştıkça hava kademeli olarak ısındı ve herkesin açık hava aktivitelerine daha fazla katılmasını sağladı."
            ),
            InlineChoiceItem(
                prefix = "The young acrobat surprised the whole audience by displaying an ",
                optionA = "incredible",
                optionB = "affordable",
                correctOption = "incredible",
                suffix = " balance on the thin wire.",
                promptHint = "inanılmaz",
                translation = "Gönüllü bir rehber olmak ve tarihi mekanı korumak için resmi başvuru formunu doldurmanız gerekmektedir."
            ),
            InlineChoiceItem(
                prefix = "The marathon runner had to ",
                optionA = "endure",
                optionB = "prevent",
                correctOption = "endure",
                suffix = " extreme leg pain throughout the final five kilometers of the race.",
                promptHint = "katlanmak, dayanmak",
                translation = "Yerel gençlik merkezi, kapalı yüzme havuzu ve basketbol sahaları da dahil olmak üzere mükemmel spor tesisleri sunmaktadır."
            ),
            InlineChoiceItem(
                prefix = "The mountaineers did not ",
                optionA = "intend",
                optionB = "promise",
                correctOption = "intend",
                suffix = " to camp at the windy summit due to unexpected cold weather.",
                promptHint = "niyet etmek",
                translation = "Uzun mesafeli bisikletçiler, engebeli arazilerde pedal çevirirken aşırı yorgunluğa katlanmak zorundadır."
            ),
            InlineChoiceItem(
                prefix = "Experienced tourists often wander the backstreets to ",
                optionA = "look for",
                optionB = "rest on",
                correctOption = "look for",
                suffix = " authentic local cafes away from the crowd.",
                promptHint = "aramak",
                translation = "Yeni kurulan halk kütüphanesinde serbest zaman ve el sanatları üzerine çok sayıda bilgilendirici kitap bulunmaktadır."
            ),
            InlineChoiceItem(
                prefix = "Spectators quickly ",
                optionA = "noticed",
                optionB = "differed",
                correctOption = "noticed",
                suffix = " that the referee was not following the game attentively.",
                promptHint = "fark etmek",
                translation = "Gençlik kulübü lideri, yeni gelenler arasındaki dostluk bağlarını güçlendirmek için yaratıcı takım oyunları organize etti."
            ),
            InlineChoiceItem(
                prefix = "The coastal town offers ",
                optionA = "numerous",
                optionB = "trivial",
                correctOption = "numerous",
                suffix = " recreational activities like windsurfing, sailing, and scuba diving.",
                promptHint = "çok sayıda",
                translation = "Gözlem kulesi görevlisi, güvenlik talimatlarının tüm ziyaretçiler tarafından tam olarak uygulanmasını sağladı."
            ),
            InlineChoiceItem(
                prefix = "Although he works as an accountant, his favorite weekend ",
                optionA = "occupation",
                optionB = "rivalry",
                correctOption = "occupation",
                suffix = " is landscape photography.",
                promptHint = "meşgale, meslek",
                translation = "Özverili bir antrenör, her oyuncuya ilham verir ve zorlu müsabakalarda azim göstermelerini destekler."
            ),
            InlineChoiceItem(
                prefix = "Because they live far away from the city center, they can only ",
                optionA = "occasionally",
                optionB = "significantly",
                correctOption = "occasionally",
                suffix = " visit the amusement park.",
                promptHint = "ara sıra",
                translation = "Toplantı salonu, tüm üyelerin rahatça oturabilmesi için yeterli kapasiteye sahipti."
            )
        ),

        // ==================== THEME 2 ====================
        2 to listOf(
            // --- Theme 2 Adım 1 (Questions 1-10) ---
            InlineChoiceItem(
                prefix = "A sudden and violent storm caused ",
                optionA = "abrupt",
                optionB = "conscious",
                correctOption = "abrupt",
                suffix = " changes in local weather patterns across the valley.",
                promptHint = "ani",
                translation = "Yol kenarındaki tabelalar, sürücülerin keskin virajlarda ve sisli dağ geçitlerinde güvenle yön bulmalarına yardımcı olmak için net yönlendirmeler sağlar."
            ),
            InlineChoiceItem(
                prefix = "Tropical rainforests are famous for their ",
                optionA = "abundant",
                optionB = "efficient",
                correctOption = "abundant",
                suffix = " wildlife and rare plant species.",
                promptHint = "bol",
                translation = "Eski kıyı kenti, tarihi kalesi ve canlı balık pazarıyla her yaz binlerce turisti cezbetmektedir."
            ),
            InlineChoiceItem(
                prefix = "The careless tourist ",
                optionA = "accidentally",
                optionB = "increasingly",
                correctOption = "accidentally",
                suffix = " dropped a plastic bottle into the protected mountain lake.",
                promptHint = "kazara",
                translation = "Güneydoğu Asya'yı sırt çantasıyla gezen gezginler, yol boyunca çeşitli egzotik yemeklerin tadını çıkarabilirler."
            ),
            InlineChoiceItem(
                prefix = "Renewable resources now ",
                optionA = "account for",
                optionB = "lead to",
                correctOption = "account for",
                suffix = " nearly thirty percent of the country's total energy production.",
                promptHint = "oluşturmak, hesaba katmak",
                translation = "Şehir, bütçe dostu müzeler, toplu taşıma ve sokak yemekleri gibi turistler için birçok uygun fiyatlı seçenek sunmaktadır."
            ),
            InlineChoiceItem(
                prefix = "The total financial damage from the recent wildfire will ",
                optionA = "amount to",
                optionB = "look into",
                correctOption = "amount to",
                suffix = " millions of dollars.",
                promptHint = "eşit olmak, tutmak",
                translation = "Birçok insan, fırtınalı havalarda uçmaktan korkar çünkü şiddetli türbülans endişe verici olabilir."
            ),
            InlineChoiceItem(
                prefix = "There are ",
                optionA = "approximately",
                optionB = "closely",
                correctOption = "approximately",
                suffix = " five thousand endangered seals remaining along this rocky coastline.",
                promptHint = "yaklaşık olarak",
                translation = "Sırt çantalı gezginler, dağ yollarında uzun yürüyüşlerden sonra kamp alanında rahatlatıcı bir akşamın tadını çıkarırlar."
            ),
            InlineChoiceItem(
                prefix = "Environmental campaigns aim to raise public ",
                optionA = "awareness",
                optionB = "collision",
                correctOption = "awareness",
                suffix = " about recycling and zero waste.",
                promptHint = "farkındalık",
                translation = "Tren bileti fiyatları, mevsime ve günün saatine bağlı olarak oldukça öngörülemez olabilir."
            ),
            InlineChoiceItem(
                prefix = "Ecologists are ",
                optionA = "closely",
                optionB = "densely",
                correctOption = "closely",
                suffix = " observing the migratory birds to see how climate change affects them.",
                promptHint = "yakından",
                translation = "Uçuş görevlileri, kalkıştan hemen önce yolcuların emniyet kemerlerini bağladıklarını kontrol etmek için koridorlarda yürürler."
            ),
            InlineChoiceItem(
                prefix = "A terrible ",
                optionA = "collision",
                optionB = "consumption",
                correctOption = "collision",
                suffix = " between an oil tanker and a cargo ship spilled harmful fuel into the bay.",
                promptHint = "çarpışma",
                translation = "Otel lobisi, sıcak aydınlatması ve rahat deri koltuklarıyla çok samimi ve sıcak bir atmosfer sunuyordu."
            ),
            InlineChoiceItem(
                prefix = "Every consumer should be ",
                optionA = "conscious",
                optionB = "disastrous",
                correctOption = "conscious",
                suffix = " of how everyday habits influence environmental health.",
                promptHint = "bilinçli",
                translation = "Deneyimli seyahat acentesi, Güney Amerika'da unutulmaz iki haftalık bir tatil planlamak için faydalı ipuçları sundu."
            ),

            // --- Theme 2 Adım 2 (Questions 11-20) ---
            InlineChoiceItem(
                prefix = "The excessive ",
                optionA = "consumption",
                optionB = "contamination",
                correctOption = "consumption",
                suffix = " of single-use plastics threatens marine ecosystems globally.",
                promptHint = "tüketim",
                translation = "Ziyaretçiler, yürüyüş parkurları boyunca nesli tükenmekte olan bitki türlerini korumak için belirlenen yollardan ayrılmamalıdır."
            ),
            InlineChoiceItem(
                prefix = "Factory waste resulted in the chemical ",
                optionA = "contamination",
                optionB = "extinction",
                correctOption = "contamination",
                suffix = " of the nearby freshwater stream.",
                promptHint = "kirlilik",
                translation = "Daha fazla insanın bisiklet sürmesini teşvik etmek için belediye, şehir genelinde yeni bisiklet yolları inşa etti."
            ),
            InlineChoiceItem(
                prefix = "Clean drinking water is ",
                optionA = "crucial",
                optionB = "efficient",
                correctOption = "crucial",
                suffix = " for all living organisms to survive during a dry summer.",
                promptHint = "hayati, çok önemli",
                translation = "Yerel ekonomi, büyük ölçüde turizm sektörüne ve yaz aylarındaki hediyelik eşya satışlarına dayanmaktadır."
            ),
            InlineChoiceItem(
                prefix = "The valley is ",
                optionA = "densely",
                optionB = "dramatically",
                correctOption = "densely",
                suffix = " populated by diverse pine trees and ancient oak forests.",
                promptHint = "sıkıca, yoğun olarak",
                translation = "Uzak adalara giden yolcular, varış noktalarına ulaşmak için sıklıkla küçük feribotlara güvenmek zorundadır."
            ),
            InlineChoiceItem(
                prefix = "Illegal logging activities cause the heartbreaking ",
                optionA = "destruction",
                optionB = "irrigation",
                correctOption = "destruction",
                suffix = " of unique habitats.",
                promptHint = "yıkım",
                translation = "Gezginler, yeni kültürleri keşfetmeyi severler çünkü bu, farklı yaşam tarzlarına ilişkin anlayışlarını genişletir."
            ),
            InlineChoiceItem(
                prefix = "The earthquake was ",
                optionA = "disastrous",
                optionB = "crucial",
                correctOption = "disastrous",
                suffix = " for the coastal settlements, ruining both houses and nature.",
                promptHint = "felaket",
                translation = "Havalimanı gümrük memuru, güvenlik kontrol noktalarında şüpheli bagajları kapsamlı bir şekilde denetledi."
            ),
            InlineChoiceItem(
                prefix = "Strong autumn breezes help to ",
                optionA = "disperse",
                optionB = "extract",
                correctOption = "disperse",
                suffix = " dandelion seeds over very long distances.",
                promptHint = "dağıtmak",
                translation = "Kuzey ışıklarını gökyüzünde dans ederken görmek, Arktik yolcuları için gerçekten büyüleyici bir deneyimdi."
            ),
            InlineChoiceItem(
                prefix = "Air quality in the city center improved ",
                optionA = "dramatically",
                optionB = "inevitably",
                correctOption = "dramatically",
                suffix = " after gas-powered vehicles were banned.",
                promptHint = "önemli ölçüde",
                translation = "Doğa severler, her sonbaharda yaprakların değişen renklerine hayran olmak için milli parklara akın eder."
            ),
            InlineChoiceItem(
                prefix = "The prolonged ",
                optionA = "drought",
                optionB = "collision",
                correctOption = "drought",
                suffix = " dried up the soil and ruined agricultural crops across the region.",
                promptHint = "kuraklık",
                translation = "Geniş çöl otoyolunda yolculuk yaparken sürücüler, düzenli olarak yakıt seviyelerini kontrol etmelidir."
            ),
            InlineChoiceItem(
                prefix = "Solar panels are highly ",
                optionA = "efficient",
                optionB = "abundant",
                correctOption = "efficient",
                suffix = " devices for generating clean electricity on sunny days.",
                promptHint = "verimli, etkili",
                translation = "Hava durumu raporu, kıyı bölgelerinde aniden bastıran şiddetli yağışlara karşı gezginleri uyardı."
            ),

            // --- Theme 2 Adım 3 (Questions 21-30) ---
            InlineChoiceItem(
                prefix = "Old diesel trucks ",
                optionA = "emit",
                optionB = "evaporate",
                correctOption = "emit",
                suffix = " thick black smoke and toxic gases into the atmosphere.",
                promptHint = "yaymak, salmak",
                translation = "Turist danışma bürosu, kentin tarihi mekanlarını tanıtmak amacıyla renkli broşürler dağıttı."
            ),
            InlineChoiceItem(
                prefix = "Puddles of rainwater quickly ",
                optionA = "evaporate",
                optionB = "harvest",
                correctOption = "evaporate",
                suffix = " when hot sunshine warms the asphalt road.",
                promptHint = "buharlaşmak",
                translation = "Bavullarını kaybetmemek için yolcular, çantalarının üzerine isim ve iletişim bilgilerini yazmalıdır."
            ),
            InlineChoiceItem(
                prefix = "Poaching and deforestation may soon drive the northern tiger to total ",
                optionA = "extinction",
                optionB = "destruction",
                correctOption = "extinction",
                suffix = ".",
                promptHint = "soy tükenmesi",
                translation = "Eski tapınak harabelerini ziyaret etmek, antik uygarlıkların görkemli mimarisini gözler önüne serdi."
            ),
            InlineChoiceItem(
                prefix = "Companies must not ",
                optionA = "extract",
                optionB = "jeopardise",
                correctOption = "extract",
                suffix = " natural gas in national parks without permission.",
                promptHint = "çıkarmak, çekmek",
                translation = "Pasaport kontrolündeki uzun kuyruklar, tatil sezonunun en yoğun günlerinde yolcuları yorabilir."
            ),
            InlineChoiceItem(
                prefix = "Farmers in the village gather together every autumn to ",
                optionA = "harvest",
                optionB = "disperse",
                correctOption = "harvest",
                suffix = " golden wheat crops.",
                promptHint = "hasat etmek",
                translation = "Kırsal kasaba, misafirperver halkı ve el değmemiş doğal güzellikleriyle huzurlu bir sığınaktır."
            ),
            InlineChoiceItem(
                prefix = "Modern drip ",
                optionA = "irrigation",
                optionB = "consumption",
                correctOption = "irrigation",
                suffix = " methods save enormous amounts of fresh water in dry farmlands.",
                promptHint = "sulama",
                translation = "Macera arayanlar, dik kayalıklara tırmanırken kask ve sağlam emniyet ipleri takmayı ihmal etmemelidir."
            ),
            InlineChoiceItem(
                prefix = "Park rangers responded ",
                optionA = "immediately",
                optionB = "increasingly",
                correctOption = "immediately",
                suffix = " when smoke was detected above the dry pine trees.",
                promptHint = "hemen, derhal",
                translation = "Rehber, antik kentin gizemli tünellerini gezdirirken grubun bir arada kalmasını önemle hatırlattı."
            ),
            InlineChoiceItem(
                prefix = "Summers are becoming ",
                optionA = "increasingly",
                optionB = "closely",
                correctOption = "increasingly",
                suffix = " hot and dry because of the escalating greenhouse effect.",
                promptHint = "artan bir şekilde",
                translation = "Çoğu gezgin, yerel pazarlardan el yapımı otantik hediyelik eşyalar satın almaktan büyük keyif alır."
            ),
            InlineChoiceItem(
                prefix = "Ignoring waste separation rules will ",
                optionA = "inevitably",
                optionB = "approximately",
                correctOption = "inevitably",
                suffix = " result in massive pollution problems.",
                promptHint = "kaçınılmaz bir şekilde",
                translation = "Uçak biletlerini aylar öncesinden rezerve etmek, tatil bütçesinde önemli ölçüde tasarruf sağlayabilir."
            ),
            InlineChoiceItem(
                prefix = "Discharging untreated chemical waste will seriously ",
                optionA = "jeopardise",
                optionB = "account for",
                correctOption = "jeopardise",
                suffix = " local fish populations.",
                promptHint = "tehlikeye atmak",
                translation = "Yolculuk boyunca çekilen fotoğraflar, yıllar sonra bile o güzel anıları canlı tutmaya yardımcı olur."
            )
        ),

        // ==================== THEME 3 ====================
        3 to listOf(
            // --- Theme 3 Adım 1 (Questions 1-10) ---
            InlineChoiceItem(
                prefix = "Physical activity and nutritious meals are ",
                optionA = "advisable",
                optionB = "contagious",
                correctOption = "advisable",
                suffix = " habits for sustaining long-term well-being.",
                promptHint = "tavsiye edilebilir",
                translation = "Düzenli kardiyo egzersizleri ve dengeli beslenme, kalp krizi riskini önemli ölçüde azaltır."
            ),
            InlineChoiceItem(
                prefix = "Elderly patients should be ",
                optionA = "cautious",
                optionB = "curable",
                correctOption = "cautious",
                suffix = " when moving on slippery tiles to avoid falls.",
                promptHint = "dikkatli, tedbirli",
                translation = "Vücudun enfeksiyonlara karşı direncini artırmak için vitamin ve mineral açısından zengin besinler tüketilmelidir."
            ),
            InlineChoiceItem(
                prefix = "The hospital laboratory worked hard to ",
                optionA = "clarify",
                optionB = "deteriorate",
                correctOption = "clarify",
                suffix = " the confusing test results before deciding on surgery.",
                promptHint = "açıklığa kavuşturmak",
                translation = "Doktor, hastanın kan basıncını ve nabzını düzenli aralıklarla dikkatle izledi."
            ),
            InlineChoiceItem(
                prefix = "Wearing face masks in crowded clinics helps to stop ",
                optionA = "contagious",
                optionB = "advisable",
                correctOption = "contagious",
                suffix = " respiratory infections.",
                promptHint = "bulaşıcı",
                translation = "Yeterli uyku almak, gün boyunca zihinsel odaklanmayı ve enerjiyi yüksek tutmak için hayati önem taşır."
            ),
            InlineChoiceItem(
                prefix = "Thankfully, the bacterial disease is easily ",
                optionA = "curable",
                optionB = "fatal",
                correctOption = "curable",
                suffix = " when diagnosed early with modern antibiotics.",
                promptHint = "tedavi edilebilir",
                translation = "Kronik stres, bağışıklık sistemini zayıflatarak insanları çeşitli hastalıklara karşı daha savunmasız hale getirebilir."
            ),
            InlineChoiceItem(
                prefix = "Without clean water and food, a patient's condition may ",
                optionA = "deteriorate",
                optionB = "recover",
                correctOption = "deteriorate",
                suffix = " rapidly.",
                promptHint = "kötüleşmek",
                translation = "Fizik tedavi uzmanı, sakatlanan sporcunun kaslarını güçlendirmesi için özel bir iyileşme programı hazırladı."
            ),
            InlineChoiceItem(
                prefix = "The specialized clinic can reliably ",
                optionA = "diagnose",
                optionB = "eradicate",
                correctOption = "diagnose",
                suffix = " rare cardiovascular disorders within hours.",
                promptHint = "teşhis etmek",
                translation = "Reçeteli ilaçları doktorun önerdiği dozda kullanmak, yan etkilerden kaçınmak için şarttır."
            ),
            InlineChoiceItem(
                prefix = "Vaccination campaigns aim to completely ",
                optionA = "eradicate",
                optionB = "prescribe",
                correctOption = "eradicate",
                suffix = " dangerous viral illnesses worldwide.",
                promptHint = "kökünü kazımak",
                translation = "Taze meyve ve sebzeler, vücuttaki zararlı toksinlerin atılmasına yardımcı olan antioksidanlar içerir."
            ),
            InlineChoiceItem(
                prefix = "Failing to seek immediate medical attention after a snake bite could prove ",
                optionA = "fatal",
                optionB = "immune",
                correctOption = "fatal",
                suffix = ".",
                promptHint = "ölümcül",
                translation = "Aşırı şeker ve işlenmiş gıda tüketimi, obezite ve diyabet gibi sağlık sorunlarının başlıca nedenlerindendir."
            ),
            InlineChoiceItem(
                prefix = "Eating fresh fruits rich in antioxidants helps boost our ",
                optionA = "immune",
                optionB = "lethal",
                correctOption = "immune",
                suffix = " system against seasonal colds.",
                promptHint = "bağışıklık",
                translation = "Göz doktoru, bilgisayar ekranına uzun süre bakan çalışanlara düzenli molalar vermelerini tavsiye etti."
            ),

            // --- Theme 3 Adım 2 (Questions 11-20) ---
            InlineChoiceItem(
                prefix = "A venomous scorpion sting can be potentially ",
                optionA = "lethal",
                optionB = "advisable",
                correctOption = "lethal",
                suffix = " without the timely use of antivenom.",
                promptHint = "öldürücü",
                translation = "Diş hekimleri, diş çürüklerini ve diş eti hastalıklarını önlemek için günde iki kez fırçalamayı önerir."
            ),
            InlineChoiceItem(
                prefix = "After reviewing the patient's symptoms, the physician will ",
                optionA = "prescribe",
                optionB = "suspect",
                correctOption = "prescribe",
                suffix = " appropriate antibiotics.",
                promptHint = "reçete yazmak",
                translation = "Hastanenin acil servisi, kritik durumdaki hastaları derhal tedavi etmek için 24 saat açıktır."
            ),
            InlineChoiceItem(
                prefix = "Proper rest and healthy hydration helped the runner fully ",
                optionA = "recover",
                optionB = "deteriorate",
                correctOption = "recover",
                suffix = " from exhaustion.",
                promptHint = "iyileşmek",
                translation = "Hafif bir yürüyüş bile, kan dolaşımını hızlandırarak vücuda ve zihne anında ferahlık kazandırabilir."
            ),
            InlineChoiceItem(
                prefix = "Doctors began to ",
                optionA = "suspect",
                optionB = "clarify",
                correctOption = "suspect",
                suffix = " a hidden food allergy when the child developed a rash.",
                promptHint = "şüphelenmek",
                translation = "Aşılar, ölümcül bulaşıcı hastalıkların toplumda yayılmasını önlemede en etkili araçlardan biridir."
            ),
            InlineChoiceItem(
                prefix = "Regular yoga, brisk walking, and mindfulness therapy can effectively ",
                optionA = "alleviate",
                optionB = "worsen",
                correctOption = "alleviate",
                suffix = " chronic muscle stiffness.",
                promptHint = "hafifletmek",
                translation = "Sigara içmek, akciğer fonksiyonlarına ciddi zararlar verir ve nefes darlığına yol açar."
            ),
            InlineChoiceItem(
                prefix = "Health authorities advise that smokers should ",
                optionA = "abstain from",
                optionB = "break out",
                correctOption = "abstain from",
                suffix = " tobacco to protect their lungs.",
                promptHint = "uzak durmak, sakınmak",
                translation = "Yeterli miktarda su içmek, böbreklerin düzgün çalışmasını sağlamak ve cildin nem dengesini korumak için gereklidir."
            ),
            InlineChoiceItem(
                prefix = "Health inspectors decided to ",
                optionA = "carry out",
                optionB = "come down with",
                correctOption = "carry out",
                suffix = " a thorough sanitation check in the hospital cafeteria.",
                promptHint = "yürütmek, gerçekleştirmek",
                translation = "Radyoloji uzmanı, kırık kemiğin tam yerini belirlemek amacıyla hastanın röntgen filmini inceledi."
            ),
            InlineChoiceItem(
                prefix = "Children often catch a cold and ",
                optionA = "come down with",
                optionB = "pass out",
                correctOption = "come down with",
                suffix = " a mild fever during the winter months.",
                promptHint = "(hastalığa) yakalanmak",
                translation = "Meditasyon ve derin nefes egzersizleri, zihni sakinleştirmeye ve anksiyeteyi kontrol altına almaya yardımcı olur."
            ),
            InlineChoiceItem(
                prefix = "Doctors had to quickly ",
                optionA = "cope with",
                optionB = "give up",
                correctOption = "cope with",
                suffix = " a sudden surge of emergency cases after the highway crash.",
                promptHint = "başa çıkmak",
                translation = "Hastalık belirtileri devam ederse, kendi kendine ilaç kullanmak yerine derhal bir uzmana danışılmalıdır."
            ),
            InlineChoiceItem(
                prefix = "It took the athlete nearly a month to completely ",
                optionA = "get over",
                optionB = "pull through",
                correctOption = "get over",
                suffix = " a painful ankle injury.",
                promptHint = "atlatmak, iyileşmek",
                translation = "Çocukların sağlıklı kemik gelişimi için kalsiyum ve D vitamini alımına özen gösterilmelidir."
            ),

            // --- Theme 3 Adım 3 (Questions 21-30) ---
            InlineChoiceItem(
                prefix = "After years of suffering from bronchitis, he decided to permanently ",
                optionA = "give up",
                optionB = "abstain from",
                correctOption = "give up",
                suffix = " smoking.",
                promptHint = "bırakmak",
                translation = "Cerrahi operasyondan sonra hastanın tam olarak toparlanabilmesi için birkaç hafta dinlenmesi gerekiyordu."
            ),
            InlineChoiceItem(
                prefix = "The dehydrated marathoner began to feel dizzy and suddenly ",
                optionA = "passed out",
                optionB = "pulled through",
                correctOption = "passed out",
                suffix = " at the finish line.",
                promptHint = "bayılmak",
                translation = "Alerjisi olan kişiler, bahar aylarında polen yoğunluğunun yüksek olduğu saatlerde dışarı çıkmaktan kaçınmalıdır."
            ),
            InlineChoiceItem(
                prefix = "The critical surgery was dangerous, but the resilient patient managed to ",
                optionA = "pull through",
                optionB = "deteriorate",
                correctOption = "pull through",
                suffix = ".",
                promptHint = "iyileşmek, hayatta kalmak",
                translation = "Düzenli sağlık taramaları, potansiyel sağlık sorunlarının erken aşamada tespit edilmesini sağlar."
            ),
            InlineChoiceItem(
                prefix = "The hospital strictly maintains sterile conditions to ",
                optionA = "ward off",
                optionB = "bring about",
                correctOption = "ward off",
                suffix = " dangerous bacterial infections.",
                promptHint = "defetmek, önlemek",
                translation = "Doğru duruş pozisyonunu korumak, omurga sağlığı için önemlidir ve kronik sırt ağrılarını önler."
            ),
            InlineChoiceItem(
                prefix = "Poor dietary choices and lack of sleep often ",
                optionA = "bring about",
                optionB = "break out",
                correctOption = "bring about",
                suffix = " chronic health problems.",
                promptHint = "neden olmak",
                translation = "Bitkisel çaylar, boğaz ağrısını hafifletmek ve vücudu rahatlatmak için doğal bir destek sunar."
            ),
            InlineChoiceItem(
                prefix = "An aggressive influenza wave may ",
                optionA = "break out",
                optionB = "carry out",
                correctOption = "break out",
                suffix = " if people do not receive annual vaccinations.",
                promptHint = "patlak vermek",
                translation = "Ağır spor yaralanmalarında bölgeye hemen buz kompresi uygulamak şişliği ve ağrıyı azaltır."
            ),
            InlineChoiceItem(
                prefix = "The physician decided to ",
                optionA = "look into",
                optionB = "pull through",
                correctOption = "look into",
                suffix = " the patient's unusual neurological complaints in depth.",
                promptHint = "incelemek",
                translation = "Beslenme uzmanı, hastanın metabolizma hızına ve yaşam tarzına uygun kişiselleştirilmiş bir diyet planı oluşturdu."
            ),
            InlineChoiceItem(
                prefix = "Continuous mental stress can eventually ",
                optionA = "take a toll on",
                optionB = "ward off",
                correctOption = "take a toll on",
                suffix = " physical health and heart function.",
                promptHint = "zarar vermek, olumsuz etkilemek",
                translation = "Yaşlı bireylerde hafızayı ve zihinsel çevikliği korumak için beyin egzersizleri ve okuma önerilir."
            ),
            InlineChoiceItem(
                prefix = "A high-fat diet may trigger plaque formation and easily ",
                optionA = "clog up",
                optionB = "alleviate",
                correctOption = "clog up",
                suffix = " arterial blood vessels.",
                promptHint = "tıkamak",
                translation = "Zararlı güneş ışınlarından korunmak için yüksek faktörlü güneş kremi kullanmak cilt kanseri riskini düşürür."
            ),
            InlineChoiceItem(
                prefix = "If you leave an infected cut untreated, the open wound might ",
                optionA = "flare up",
                optionB = "pass out",
                correctOption = "flare up",
                suffix = " and become swollen.",
                promptHint = "alevlenmek, nüksetmek",
                translation = "Sağlıklı bir yaşam tarzı benimsemek, yalnızca ömrü uzatmakla kalmaz, aynı zamanda yaşam kalitesini de artırır."
            )
        ),

        // ==================== THEME 4 ====================
        4 to listOf(
            // --- Theme 4 Adım 1 (Questions 1-10) ---
            InlineChoiceItem(
                prefix = "The ruler decided to unconditionally ",
                optionA = "abandon",
                optionB = "conquer",
                correctOption = "abandon",
                suffix = " the northern fortress because enemy troops cut off water supplies.",
                promptHint = "terk etmek",
                translation = "Eski uygarlıklardan kalan antik yazıtlar, o dönemin dili ve yönetim biçimi hakkında paha biçilmez ipuçları verir."
            ),
            InlineChoiceItem(
                prefix = "The Roman Empire had the military might to ",
                optionA = "conquer",
                optionB = "decline",
                correctOption = "conquer",
                suffix = " numerous territories across three continents.",
                promptHint = "fethetmek",
                translation = "Tarihçiler, bulunan kil tabletleri deşifre ederek Mezopotamya'nın ticaret rotalarını gün yüzüne çıkardılar."
            ),
            InlineChoiceItem(
                prefix = "Economic instability and border conflicts caused the mighty dynasty to ",
                optionA = "decline",
                optionB = "emerge",
                correctOption = "decline",
                suffix = " during the late bronze age.",
                promptHint = "gerilemek, çökmek",
                translation = "Müzedeki arkeologlar, kırılgan parşömen tomarlarını korumak için özel iklimlendirme odaları kullanmaktadır."
            ),
            InlineChoiceItem(
                prefix = "A powerful tribal confederation began to ",
                optionA = "emerge",
                optionB = "flee",
                correctOption = "emerge",
                suffix = " following the collapse of the central kingdom.",
                promptHint = "ortaya çıkmak",
                translation = "Rönesans dönemi, sanat, bilim ve felsefede benzersiz bir canlanmaya ve yenilik dalgasına tanıklık etti."
            ),
            InlineChoiceItem(
                prefix = "Terrified villagers were forced to ",
                optionA = "flee",
                optionB = "invade",
                correctOption = "flee",
                suffix = " toward the mountain caves when barbarian cavalry approached.",
                promptHint = "kaçmak",
                translation = "Klasik müzik bestecisi, doğanın seslerinden ilham alarak büyüleyici bir senfoni besteledi."
            ),
            InlineChoiceItem(
                prefix = "Foreign forces attempted to ",
                optionA = "invade",
                optionB = "reign",
                correctOption = "invade",
                suffix = " the coastal province, but local garrisons held them back.",
                promptHint = "istila etmek",
                translation = "Kütüphane arşivinde korunan el yazmaları, Orta Çağ bilginlerinin derin astronomi bilgisini sergiliyor."
            ),
            InlineChoiceItem(
                prefix = "Queen Victoria's long ",
                optionA = "reign",
                optionB = "treaty",
                correctOption = "reign",
                suffix = " witnessed immense industrial expansion and social transformation.",
                promptHint = "hükümdarlık sürmek, saltanat",
                translation = "Geleneksel dokuma motifleri, bir toplumun nesiller boyu aktarılan kültürel mirasını ve inançlarını yansıtır."
            ),
            InlineChoiceItem(
                prefix = "The peace ",
                optionA = "treaty",
                optionB = "heir",
                correctOption = "treaty",
                suffix = " officially settled the decades-long border dispute between neighboring nations.",
                promptHint = "antlaşma",
                translation = "Kraliyet sarayının görkemli salonları, hükümdarların gücünü ve ihtişamını simgeleyen altın varaklarla süslenmişti."
            ),
            InlineChoiceItem(
                prefix = "The young prince was named the legitimate ",
                optionA = "heir",
                optionB = "ancestor",
                correctOption = "heir",
                suffix = " to the golden throne after his father passed away.",
                promptHint = "mirasçı, veliaht",
                translation = "Felsefe öğrencileri, Antik Yunan düşünürlerinin adalet ve ahlak kavramları üzerine geliştirdiği tezleri tartıştılar."
            ),
            InlineChoiceItem(
                prefix = "Archaeologists discovered pottery used by our ancient ",
                optionA = "ancestors",
                optionB = "relics",
                correctOption = "ancestors",
                suffix = " along the riverbank.",
                promptHint = "atalar",
                translation = "Tiyatro oyuncuları, tarihi trajediyi sahnelerken dönemin kıyafetlerini ve konuşma tarzını başarıyla canlandırdılar."
            ),

            // --- Theme 4 Adım 2 (Questions 11-20) ---
            InlineChoiceItem(
                prefix = "The museum proudly preserves precious religious ",
                optionA = "relics",
                optionB = "treaties",
                correctOption = "relics",
                suffix = " recovered from forgotten medieval tombs.",
                promptHint = "kutsal emanetler, kalıntılar",
                translation = "Arkeolojik kazılar, binlerce yıl önce kurulmuş olan liman kentinin gelişmiş bir su şebekesine sahip olduğunu kanıtladı."
            ),
            InlineChoiceItem(
                prefix = "Generations of brave warriors swore to ",
                optionA = "defend",
                optionB = "surrender",
                correctOption = "defend",
                suffix = " their sacred homeland from foreign aggression.",
                promptHint = "savunmak",
                translation = "Sanat galerisindeki soyut tablolar, ziyaretçiler arasında estetik ve anlam üzerine derin tartışmalara yol açtı."
            ),
            InlineChoiceItem(
                prefix = "Faced with starvation and lack of gunpowder, the besieged garrison chose to ",
                optionA = "surrender",
                optionB = "rule",
                correctOption = "surrender",
                suffix = ".",
                promptHint = "teslim olmak",
                translation = "Edebi eserler, yazıldıkları dönemin sosyal çalkantılarını ve insan psikolojisini derinlemesine analiz eder."
            ),
            InlineChoiceItem(
                prefix = "The emperor sought to ",
                optionA = "rule",
                optionB = "abandon",
                correctOption = "rule",
                suffix = " his vast empire with wisdom and strict written laws.",
                promptHint = "yönetmek",
                translation = "Heykeltıraş, sert mermer bloğunu sabırla yontarak zarif bir insan figürüne dönüştürdü."
            ),
            InlineChoiceItem(
                prefix = "A catastrophic earthquake left the thriving ancient metropolis in total ",
                optionA = "ruin",
                optionB = "monument",
                correctOption = "ruin",
                suffix = ".",
                promptHint = "harabe, yıkım",
                translation = "Kültürel festivaller, farklı milletlerden insanları bir araya getirerek karşılıklı hoşgörü ve dostluğu pekiştirir."
            ),
            InlineChoiceItem(
                prefix = "The city council erected a marble ",
                optionA = "monument",
                optionB = "relic",
                correctOption = "monument",
                suffix = " to honor all the soldiers who fought bravely.",
                promptHint = "anıt",
                translation = "Halk masalları, toplumun ortak değerlerini ve yaşam derslerini çocuklara aktarmada önemli bir köprüdür."
            ),
            InlineChoiceItem(
                prefix = "Archaeological evidence proves that ancient Greeks used to ",
                optionA = "worship",
                optionB = "flee",
                correctOption = "worship",
                suffix = " various Olympian deities.",
                promptHint = "ibadet etmek, tapınmak",
                translation = "Tarih araştırmacıları, savaşların sonuçlarını değerlendirirken dönemin ekonomik ve coğrafi şartlarını da göz önünde bulundururlar."
            ),
            InlineChoiceItem(
                prefix = "A massive armed ",
                optionA = "rebellion",
                optionB = "treaty",
                correctOption = "rebellion",
                suffix = " erupted against the governor's unfair taxation system.",
                promptHint = "isyan",
                translation = "Gotik mimarinin en çarpıcı örneği olan katedral, sivri kemerleri ve renkli vitray pencereleriyle görenleri büyüler."
            ),
            InlineChoiceItem(
                prefix = "The defensive stone wall had to ",
                optionA = "withstand",
                optionB = "decline",
                correctOption = "withstand",
                suffix = " heavy catapult attacks for weeks.",
                promptHint = "direnmek, dayanmak",
                translation = "Antik paralar üzerindeki kabartmalar, dönemin krallarının tahta çıkış tarihlerini doğrulamada güvenilir kaynaklardır."
            ),
            InlineChoiceItem(
                prefix = "During severe famine, the king promised to ",
                optionA = "allocate",
                optionB = "surrender",
                correctOption = "allocate",
                suffix = " grain supplies to poor peasants.",
                promptHint = "ayırmak, tahsis etmek",
                translation = "Yerel efsaneler, gizemli dağın zirvesinde yaşayan mitolojik yaratıklar hakkında ilginç hikayeler anlatır."
            ),

            // --- Theme 4 Adım 3 (Questions 21-30) ---
            InlineChoiceItem(
                prefix = "A sudden palace coup managed to ",
                optionA = "overthrow",
                optionB = "bring about",
                correctOption = "overthrow",
                suffix = " the corrupt dynasty in a single night.",
                promptHint = "devirmek, tahttan indirmek",
                translation = "Sanat tarihçisi, tablonun arka planındaki sembollerin dönemin gizli siyasi mesajlarını içerdiğini açıkladı."
            ),
            InlineChoiceItem(
                prefix = "Historic stone bridges gradually ",
                optionA = "decay",
                optionB = "conquer",
                correctOption = "decay",
                suffix = " if maintenance work is neglected over centuries.",
                promptHint = "çürümek, bozulmak",
                translation = "Barok dönemi ressamları, eserlerinde ışık ve gölge kontrastını ustalıkla kullanarak dramatik bir etki yarattılar."
            ),
            InlineChoiceItem(
                prefix = "The military commander did not ",
                optionA = "hesitate",
                optionB = "defend",
                correctOption = "hesitate",
                suffix = " to order a counterattack when enemy lines broke.",
                promptHint = "tereddüt etmek",
                translation = "Geleneksel seramik ustası, çömlekleri fırınlamadan önce üzerlerine geleneksel geometrik desenler çizdi."
            ),
            InlineChoiceItem(
                prefix = "The nation's cultural ",
                optionA = "heritage",
                optionB = "monument",
                correctOption = "heritage",
                suffix = " includes ancient folk dances, traditional songs, and architectural gems.",
                promptHint = "miras",
                translation = "Sözlü tarih projeleri, geçmişte yaşanan önemli olaylara tanıklık eden kişilerin anılarını kayıt altına alır."
            ),
            InlineChoiceItem(
                prefix = "The long siege began to slowly ",
                optionA = "wear down",
                optionB = "wipe out",
                correctOption = "wear down",
                suffix = " the defenders' physical strength and morale.",
                promptHint = "yıpratmak",
                translation = "Tarihi kentin surları, yüzyıllar boyunca şehri düşman istilalarından başarıyla korumuştur."
            ),
            InlineChoiceItem(
                prefix = "Deadly epidemics threatened to completely ",
                optionA = "wipe out",
                optionB = "hold onto",
                correctOption = "wipe out",
                suffix = " entire isolated village populations.",
                promptHint = "yok etmek",
                translation = "Kültürel miras alanlarının korunması, gelecek nesillerin geçmişle bağ kurabilmesi açısından ertelenemez bir görevdir."
            ),
            InlineChoiceItem(
                prefix = "The old fortress managed to ",
                optionA = "hold out",
                optionB = "fall apart",
                correctOption = "hold out",
                suffix = " against the besieging army until friendly reinforcements arrived.",
                promptHint = "direnmek, dayanmak",
                translation = "Filozof, bireyin özgür iradesi ile toplumsal kurallar arasındaki hassas dengeyi irdeledi."
            ),
            InlineChoiceItem(
                prefix = "Without strong leadership, the empire began to ",
                optionA = "fall apart",
                optionB = "bring about",
                correctOption = "fall apart",
                suffix = " into competing regional factions.",
                promptHint = "parçalanmak, dağılmak",
                translation = "Şiir dinletisinde okunan dizeler, salondaki dinleyicilere duygusal ve unutulmaz anlar yaşattı."
            ),
            InlineChoiceItem(
                prefix = "The deposed monarch tried desperately to ",
                optionA = "hold onto",
                optionB = "hand down",
                correctOption = "hold onto",
                suffix = " his crown during the rebellion.",
                promptHint = "tutunmak, bırakmamak",
                translation = "Antik kentteki amfitiyatro, akustiği sayesinde en arkadaki seyircilerin bile sahnedeki fısıltıyı duymasına olanak tanıyordu."
            ),
            InlineChoiceItem(
                prefix = "Valuable sword-forging techniques were lovingly ",
                optionA = "handed down",
                optionB = "wiped out",
                correctOption = "handed down",
                suffix = " through generations of skilled blacksmiths.",
                promptHint = "nesilden nesile aktarmak",
                translation = "Müzikologlar, geleneksel enstrümanların yapımında kullanılan yerel ağaç türlerinin tınıya etkisini araştırdılar."
            )
        ),

        // ==================== THEME 5 ====================
        5 to listOf(
            // --- Theme 5 Adım 1 (Questions 1-10) ---
            InlineChoiceItem(
                prefix = "Governments must strictly enforce safety regulations to prevent the ",
                optionA = "abuse",
                optionB = "justice",
                correctOption = "abuse",
                suffix = " of migrant workers in factories.",
                promptHint = "istismar, kötüye kullanma",
                translation = "Güneş enerjisi panelleri ve rüzgar türbinleri, fosil yakıtlara olan bağımlılığı azaltan temiz enerji kaynaklarıdır."
            ),
            InlineChoiceItem(
                prefix = "Humanitarian aid workers continuously ",
                optionA = "advocate",
                optionB = "violate",
                correctOption = "advocate",
                suffix = " for equal rights and educational access for refugees.",
                promptHint = "savunmak",
                translation = "Yağmur ormanlarının tahrip edilmesi, binlerce canlı türünün doğal yaşam alanını kaybetmesine neden olmaktadır."
            ),
            InlineChoiceItem(
                prefix = "A fair society strives to achieve impartial ",
                optionA = "justice",
                optionB = "corruption",
                correctOption = "justice",
                suffix = " for every individual regardless of social status.",
                promptHint = "adalet",
                translation = "Sanayi atıklarının arıtılmadan nehir ve denizlere boşaltılması, su ekosistemlerini zehirlemektedir."
            ),
            InlineChoiceItem(
                prefix = "Independent journalists uncovered financial ",
                optionA = "corruption",
                optionB = "solidarity",
                correctOption = "corruption",
                suffix = " within the local procurement board.",
                promptHint = "yolsuzluk",
                translation = "Kutup bölgelerindeki buzulların hızla erimesi, küresel deniz seviyelerinin yükselmesine ve kıyı sellerine yol açmaktadır."
            ),
            InlineChoiceItem(
                prefix = "Laws must forbid workplace ",
                optionA = "discrimination",
                optionB = "equality",
                correctOption = "discrimination",
                suffix = " based on gender, age, or ethnic background.",
                promptHint = "ayrımcılık",
                translation = "Geri dönüşüm programları, çöplüklere giden atık miktarını azaltarak doğal kaynakların korunmasına katkı sağlar."
            ),
            InlineChoiceItem(
                prefix = "True gender ",
                optionA = "equality",
                optionB = "poverty",
                correctOption = "equality",
                suffix = " means providing identical career opportunities and equal pay.",
                promptHint = "eşitlik",
                translation = "Kuraklık tehlikesiyle karşı karşıya kalan tarım bölgelerinde su tasarrufu sağlayan damla sulama sistemleri kurulmalıdır."
            ),
            InlineChoiceItem(
                prefix = "International organizations offer food rations to reduce severe ",
                optionA = "poverty",
                optionB = "welfare",
                correctOption = "poverty",
                suffix = " in war-torn regions.",
                promptHint = "yoksulluk",
                translation = "Karbon emisyonlarının sınırlandırılması, atmosferdeki sera gazı birikimini ve küresel ısınmayı durdurmak için zorunludur."
            ),
            InlineChoiceItem(
                prefix = "A prosperous nation invests heavily in public healthcare and social ",
                optionA = "welfare",
                optionB = "prejudice",
                correctOption = "welfare",
                suffix = " programs.",
                promptHint = "refah",
                translation = "Plastik atıkların denizlerde parçalanmasıyla oluşan mikroplastikler, deniz canlıları ve besin zinciri için büyük bir tehdittir."
            ),
            InlineChoiceItem(
                prefix = "Companies that knowingly ",
                optionA = "violate",
                optionB = "defend",
                correctOption = "violate",
                suffix = " labor laws should face severe fines.",
                promptHint = "ihlal etmek",
                translation = "Ağaçlandırma seferberlikleri, toprağın erozyonla aşınmasını önler ve karbon emilimini artırır."
            ),
            InlineChoiceItem(
                prefix = "Education plays an essential role in breaking down deep-seated racial ",
                optionA = "prejudice",
                optionB = "justice",
                correctOption = "prejudice",
                suffix = ".",
                promptHint = "önyargı",
                translation = "Biyoçeşitliliğin korunması, doğadaki ekolojik dengenin sürdürülebilirliği açısından hayati önem taşır."
            ),

            // --- Theme 5 Adım 2 (Questions 11-20) ---
            InlineChoiceItem(
                prefix = "Volunteers organized a charity food drive to demonstrate ",
                optionA = "solidarity",
                optionB = "discrimination",
                correctOption = "solidarity",
                suffix = " with homeless families.",
                promptHint = "dayanışma",
                translation = "Kentlerdeki hava kirliliğini azaltmak amacıyla elektrikli toplu taşıma araçlarının kullanımı teşvik edilmektedir."
            ),
            InlineChoiceItem(
                prefix = "All citizens are entitled to basic human rights, including freedom and personal ",
                optionA = "dignity",
                optionB = "abuse",
                correctOption = "dignity",
                suffix = ".",
                promptHint = "onur, haysiyet",
                translation = "Doğal rezerv alanları, kaçak avlanma ve yapılaşmaya karşı sıkı yasalarla korunmalıdır."
            ),
            InlineChoiceItem(
                prefix = "The defense attorney managed to prove his client's complete ",
                optionA = "innocence",
                optionB = "corruption",
                correctOption = "innocence",
                suffix = " with security camera footage.",
                promptHint = "masumiyet",
                translation = "Organik tarım yöntemleri, kimyasal gübre ve tarım ilaçlarının kullanımını en aza indirerek toprağı zenginleştirir."
            ),
            InlineChoiceItem(
                prefix = "A judge should evaluate all the evidence without showing any ",
                optionA = "bias",
                optionB = "solidarity",
                correctOption = "bias",
                suffix = " toward either party.",
                promptHint = "taraflılık, önyargı",
                translation = "Ozon tabakasının incelmesi, yeryüzüne ulaşan zararlı ultraviyole ışınlarının miktarını artırır."
            ),
            InlineChoiceItem(
                prefix = "Community leaders held a meeting to ",
                optionA = "resolve",
                optionB = "violate",
                correctOption = "resolve",
                suffix = " the heated zoning dispute between neighbors.",
                promptHint = "çözmek",
                translation = "Çevreye duyarlı mimarlar, binaların enerji tüketimini optimize eden yeşil çatı ve yalıtım projeleri geliştirmektedir."
            ),
            InlineChoiceItem(
                prefix = "The new community arts center was deliberately designed to ",
                optionA = "foster",
                optionB = "abuse",
                correctOption = "foster",
                suffix = " cultural collaboration.",
                promptHint = "teşvik etmek, geliştirmek",
                translation = "Kıyı erozyonunu önlemek için kum tepeleri korunmalı ve sahil şeridine uygun bitki örtüsü dikilmelidir."
            ),
            InlineChoiceItem(
                prefix = "Democratic nations respect diversity and ",
                optionA = "tolerate",
                optionB = "violate",
                correctOption = "tolerate",
                suffix = " divergent opinions without resorting to censorship.",
                promptHint = "hoşgörü göstermek",
                translation = "Nesli tükenme tehlikesi altındaki deniz kaplumbağaları için koruma altındaki kumsallarda özel gözetim sağlanır."
            ),
            InlineChoiceItem(
                prefix = "Young social entrepreneurs actively ",
                optionA = "tackle",
                optionB = "advocate",
                correctOption = "tackle",
                suffix = " neighborhood youth unemployment through vocational training.",
                promptHint = "ele almak, mücadele etmek",
                translation = "Fosil yakıt santralleri, asit yağmurlarına neden olan kükürt dioksit ve azot oksit gazlarını atmosfere salar."
            ),
            InlineChoiceItem(
                prefix = "Both parties reached a reasonable ",
                optionA = "compromise",
                optionB = "prejudice",
                correctOption = "compromise",
                suffix = " to settle the commercial dispute out of court.",
                promptHint = "uzlaşma",
                translation = "Su kaynaklarının aşırı kullanımı, yer altı su seviyelerinin tehlikeli biçimde düşmesine sebep olmaktadır."
            ),
            InlineChoiceItem(
                prefix = "Citizens must be treated equally before the law regardless of social ",
                optionA = "privilege",
                optionB = "dignity",
                correctOption = "privilege",
                suffix = " or wealth.",
                promptHint = "ayrıcalık",
                translation = "Çevre bilincini artırmak amacıyla okullarda doğa koruma ve atık yönetimi konularında seminerler düzenlenmektedir."
            ),

            // --- Theme 5 Adım 3 (Questions 21-30) ---
            InlineChoiceItem(
                prefix = "Human rights monitors visited the region to report on the state-sponsored ",
                optionA = "oppression",
                optionB = "equality",
                correctOption = "oppression",
                suffix = " of minority groups.",
                promptHint = "baskı, zulüm",
                translation = "Ekolojik ayak izini küçültmek, bireylerin enerji ve su tüketim alışkanlıklarını gözden geçirmesini gerektirir."
            ),
            InlineChoiceItem(
                prefix = "Social activists gathered in front of the city hall to ",
                optionA = "stand up for",
                optionB = "crack down on",
                correctOption = "stand up for",
                suffix = " the rights of factory workers.",
                promptHint = "savunmak, arka çıkmak",
                translation = "Sürdürülebilir ormancılık ilkeleri uyarınca, kesilen her ağacın yerine birden fazla fidan dikilmelidir."
            ),
            InlineChoiceItem(
                prefix = "Municipal police decided to ",
                optionA = "crack down on",
                optionB = "wipe out",
                correctOption = "crack down on",
                suffix = " illegal street vendors blocking the sidewalks.",
                promptHint = "sert önlemler almak",
                translation = "Mercan resifleri, deniz suyunun ısınması ve asitlenmesi nedeniyle beyazlaşarak yok olma tehlikesiyle karşı karşıyadır."
            ),
            InlineChoiceItem(
                prefix = "Modern communities strive to ",
                optionA = "do away with",
                optionB = "stand up for",
                correctOption = "do away with",
                suffix = " outdated gender stereotypes in schools.",
                promptHint = "ortadan kaldırmak",
                translation = "Sulak alanlar, göçmen kuşlar için önemli mola noktaları olup taşkın sularını emerek doğal filtre görevi görür."
            ),
            InlineChoiceItem(
                prefix = "Welfare organizations regularly ",
                optionA = "reach out to",
                optionB = "bring about",
                correctOption = "reach out to",
                suffix = " elderly citizens who live in isolation.",
                promptHint = "ulaşmak, yardım eli uzatmak",
                translation = "Evsel atıkların kaynağında ayrıştırılması, geri dönüştürülebilir malzemelerin ekonomiye yeniden kazandırılmasını kolaylaştırır."
            ),
            InlineChoiceItem(
                prefix = "We must consistently ",
                optionA = "speak out against",
                optionB = "call off",
                correctOption = "speak out against",
                suffix = " all forms of bullying and workplace harassment.",
                promptHint = "karşı sesini yükseltmek",
                translation = "İklim değişikliğinin neden olduğu aşırı hava olayları, tarımsal üretimi ve gıda güvenliğini tehdit etmektedir."
            ),
            InlineChoiceItem(
                prefix = "Dedicated community leaders worked together to ",
                optionA = "bring about",
                optionB = "crack down on",
                correctOption = "bring about",
                suffix = " meaningful improvements in civic services.",
                promptHint = "neden olmak, meydana getirmek",
                translation = "Kullanılmış pillerin doğaya atılması, yer altı sularına ağır metallerin karışmasına yol açarak toprağı zehirler."
            ),
            InlineChoiceItem(
                prefix = "Generous philanthropists actively ",
                optionA = "back up",
                optionB = "wipe out",
                correctOption = "back up",
                suffix = " independent educational projects for underprivileged kids.",
                promptHint = "desteklemek",
                translation = "Enerji tasarruflu ampuller ve akıllı ev teknolojileri, hane halkının elektrik tüketimini belirgin ölçüde azaltır."
            ),
            InlineChoiceItem(
                prefix = "Legal reform is desperately needed to ",
                optionA = "stamp out",
                optionB = "foster",
                correctOption = "stamp out",
                suffix = " political corruption in local government.",
                promptHint = "kökünü kazımak, yok etmek",
                translation = "Büyük şehirlerde kurulan kent parkları, hem hava kalitesini artırır hem de kent sakinlerine nefes aldırır."
            ),
            InlineChoiceItem(
                prefix = "The non-profit foundation was created to ",
                optionA = "cater to",
                optionB = "stand up for",
                correctOption = "cater to",
                suffix = " the special needs of autistic children.",
                promptHint = "ihtiyacını karşılamak",
                translation = "Gelecek nesillere yaşanabilir bir gezegen bırakmak, küresel çapta acil ve ortak çevre politikaları gerektirir."
            )
        ),

        // ==================== THEME 6 ====================
        6 to listOf(
            // --- Theme 6 Adım 1 (Questions 1-10) ---
            InlineChoiceItem(
                prefix = "A high-ranking diplomat received official ",
                optionA = "authority",
                optionB = "alliance",
                correctOption = "authority",
                suffix = " to negotiate trade agreements on behalf of the government.",
                promptHint = "yetki",
                translation = "İki komşu ülke arasındaki diplomatik ilişkiler, sınır protokolünün imzalanmasıyla önemli ölçüde güçlendi."
            ),
            InlineChoiceItem(
                prefix = "The neighboring countries established a defense ",
                optionA = "alliance",
                optionB = "treaty",
                correctOption = "alliance",
                suffix = " to deter hostile expansionism.",
                promptHint = "ittifak",
                translation = "Büyükelçi, rehinelerin serbest bırakılması için yürütülen barış müzakerelerine doğrudan müdahale etti."
            ),
            InlineChoiceItem(
                prefix = "A non-governmental delegation arrived to ",
                optionA = "mediate",
                optionB = "violate",
                correctOption = "mediate",
                suffix = " the tense territorial talks between the two factions.",
                promptHint = "arabuluculuk yapmak",
                translation = "Hükümet yetkilileri, sınır anlaşmazlığını çözmek amacıyla ikili bir antlaşma metni kaleme aldılar."
            ),
            InlineChoiceItem(
                prefix = "Both nations agreed on an immediate ",
                optionA = "ceasefire",
                optionB = "treaty",
                correctOption = "ceasefire",
                suffix = " to allow humanitarian supplies into the war zone.",
                promptHint = "ateşkes",
                translation = "Ekonomik kriz derinleştikçe maliye bakanı sert tedbirler almak ve bütçe kesintilerini uygulamak zorunda kaldı."
            ),
            InlineChoiceItem(
                prefix = "A sovereign state has the right to defend its territorial ",
                optionA = "sovereignty",
                optionB = "authority",
                correctOption = "sovereignty",
                suffix = " against cross-border incursions.",
                promptHint = "egemenlik",
                translation = "Her iki devlet de ticaret tarifelerini kademeli olarak kaldırmak için ortak bir yol haritası belirledi."
            ),
            InlineChoiceItem(
                prefix = "International leaders voted to impose economic ",
                optionA = "sanctions",
                optionB = "alliances",
                correctOption = "sanctions",
                suffix = " on the rogue regime.",
                promptHint = "yaptırımlar",
                translation = "Saatler süren hararetli tartışmaların ardından sınır maddesi üzerindeki müzakereler ne yazık ki çıkmaza girdi."
            ),
            InlineChoiceItem(
                prefix = "Tear gas was deployed to disperse an unruly mob attempting to ",
                optionA = "provoke",
                optionB = "reconcile",
                correctOption = "provoke",
                suffix = " violence outside the consulate.",
                promptHint = "kışkırtmak",
                translation = "Kamuoyunun yoğun baskısı sonucunda skandala adı karışan üst düzey yetkili görevinden istifa etti."
            ),
            InlineChoiceItem(
                prefix = "Diplomats worked through the night to ",
                optionA = "reconcile",
                optionB = "withdraw",
                correctOption = "reconcile",
                suffix = " bitter differences between the opposing delegations.",
                promptHint = "uzlaştırmak",
                translation = "Uluslararası zirvede liderler, yoksullukla mücadele ve sürdürülebilir kalkınma hedeflerini onayladılar."
            ),
            InlineChoiceItem(
                prefix = "The commander issued an order to systematically ",
                optionA = "withdraw",
                optionB = "deploy",
                correctOption = "withdraw",
                suffix = " troops from the front line.",
                promptHint = "geri çekmek",
                translation = "Tarafsız arabulucular, ateşkes şartlarını belirlemek için çatışan tarafları müzakere masasında topladı."
            ),
            InlineChoiceItem(
                prefix = "Peacekeepers were sent to ",
                optionA = "deploy",
                optionB = "mediate",
                correctOption = "deploy",
                suffix = " quickly along the demilitarized zone.",
                promptHint = "konuşlandırmak",
                translation = "Milletvekilleri, ifade özgürlüğünü ve temel hakları korumayı amaçlayan yeni yasa tasarısını kabul ettiler."
            ),

            // --- Theme 6 Adım 2 (Questions 11-20) ---
            InlineChoiceItem(
                prefix = "Cross-border smugglers deliberately tried to ",
                optionA = "undermine",
                optionB = "legitimize",
                correctOption = "undermine",
                suffix = " the newly signed trade protocols.",
                promptHint = "baltalamak, zayıflatmak",
                translation = "Bölgesel gerilimi düşürmek için her iki taraf da askerlerini sınır hattından geri çekmeyi kabul etti."
            ),
            InlineChoiceItem(
                prefix = "Government officials held a press conference to ",
                optionA = "legitimize",
                optionB = "undermine",
                correctOption = "legitimize",
                suffix = " the controversial emergency decree.",
                promptHint = "meşrulaştırmak",
                translation = "Uluslararası gözlemciler, seçim sürecinin şeffaf ve demokratik standartlara uygun olarak gerçekleştiğini raporladı."
            ),
            InlineChoiceItem(
                prefix = "The foreign minister was asked to formally ",
                optionA = "clarify",
                optionB = "deteriorate",
                correctOption = "clarify",
                suffix = " the government's stance regarding overseas elections.",
                promptHint = "açıklığa kavuşturmak",
                translation = "Dışişleri heyeti, barış konferansında tarafların uzlaşması için yapıcı öneriler sundu."
            ),
            InlineChoiceItem(
                prefix = "Minor skirmishes along the border could quickly ",
                optionA = "escalate",
                optionB = "reconcile",
                correctOption = "escalate",
                suffix = " into an all-out international conflict.",
                promptHint = "tırmanmak, şiddetlenmek",
                translation = "Ticaret anlaşmasının imzalanması, bölgedeki ekonomik büyümeyi ve yabancı yatırımları teşvik edecektir."
            ),
            InlineChoiceItem(
                prefix = "The two governments agreed to formally ",
                optionA = "ratify",
                optionB = "revoke",
                correctOption = "ratify",
                suffix = " the mutual security treaty next week.",
                promptHint = "onaylamak",
                translation = "Güvenlik konseyi, silahsız sivillere yönelik şiddeti kınayan ortak bir bildiri yayımladı."
            ),
            InlineChoiceItem(
                prefix = "The ministry decided to immediately ",
                optionA = "revoke",
                optionB = "ratify",
                correctOption = "revoke",
                suffix = " the diplomatic visa of the embassy official.",
                promptHint = "iptal etmek, yürürlükten kaldırmak",
                translation = "Devlet başkanı, ülkenin demokratik kurumlarını güçlendirmek için anayasal reformlar yapılacağını duyurdu."
            ),
            InlineChoiceItem(
                prefix = "Military intelligence warned of impending cross-border ",
                optionA = "hostility",
                optionB = "diplomacy",
                correctOption = "hostility",
                suffix = " in the eastern sector.",
                promptHint = "düşmanlık",
                translation = "Koalisyon hükümetindeki siyasi partiler, yeni yasama döneminin öncelikleri konusunda mutabakata vardılar."
            ),
            InlineChoiceItem(
                prefix = "Skilled ambassadors prefer quiet ",
                optionA = "diplomacy",
                optionB = "hostility",
                correctOption = "diplomacy",
                suffix = " over reckless public threats.",
                promptHint = "diplomasi",
                translation = "İki ülke arasındaki kültürel değişim programları, karşılıklı önyargıları yıkarak halklar arasındaki dostluğu pekiştirir."
            ),
            InlineChoiceItem(
                prefix = "The aggressive speech delivered by the president served to ",
                optionA = "antagonize",
                optionB = "reconcile",
                correctOption = "antagonize",
                suffix = " international allies.",
                promptHint = "düşman etmek, kışkırtmak",
                translation = "Yolsuzlukla mücadele komisyonu, kamu kaynaklarının şeffaf kullanımını denetlemek için soruşturma başlattı."
            ),
            InlineChoiceItem(
                prefix = "Both nations maintained strong trade ties despite deep ideological ",
                optionA = "divergence",
                optionB = "alliance",
                correctOption = "divergence",
                suffix = ".",
                promptHint = "farklılık, ayrışma",
                translation = "Sivil toplum kuruluşları, temel insan haklarının korunmasında ve toplumsal denetimin sağlanmasında kilit rol oynar."
            ),

            // --- Theme 6 Adım 3 (Questions 21-30) ---
            InlineChoiceItem(
                prefix = "Negotiators met in neutral Geneva to painstakingly ",
                optionA = "iron out",
                optionB = "break off",
                correctOption = "iron out",
                suffix = " differences in the peace agreement.",
                promptHint = "halletmek, pürüzleri gidermek",
                translation = "Adalet sarayı önünde toplanan kalabalık, yasal süreçlerin tarafsız ve hızlı işlemesini talep etti."
            ),
            InlineChoiceItem(
                prefix = "The foreign ministry decided to abruptly ",
                optionA = "break off",
                optionB = "iron out",
                correctOption = "break off",
                suffix = " diplomatic relations after the border raid.",
                promptHint = "kesmek, sonlandırmak",
                translation = "Yeni seçilen belediye başkanı, şeffaf yönetim ve katılımcı demokrasi ilkelerine bağlı kalacağını vurguladı."
            ),
            InlineChoiceItem(
                prefix = "All nations are urged to strictly ",
                optionA = "abide by",
                optionB = "step down",
                correctOption = "abide by",
                suffix = " international maritime conventions.",
                promptHint = "uymak, riayet etmek",
                translation = "Devletler hukuku uzmanları, sınır ötesi su kaynaklarının adil paylaşımı konusunda uluslararası ilkeleri hatırlattı."
            ),
            InlineChoiceItem(
                prefix = "The contested islands almost caused war to ",
                optionA = "spark off",
                optionB = "phase out",
                correctOption = "spark off",
                suffix = " between the two naval powers.",
                promptHint = "kıvılcımını çakmak, tetiklemek",
                translation = "Müzakere heyeti, taraflar arasındaki görüş ayrılıklarını gidermek amacıyla ek bir protokol önerdi."
            ),
            InlineChoiceItem(
                prefix = "Following massive street protests, the prime minister decided to ",
                optionA = "step down",
                optionB = "hold out",
                correctOption = "step down",
                suffix = " from office.",
                promptHint = "istifa etmek, çekilmek",
                translation = "Büyükelçilik, çatışma bölgesinde mahsur kalan vatandaşlarının tahliyesi için acil eylem planı hazırladı."
            ),
            InlineChoiceItem(
                prefix = "Both states agreed to gradually ",
                optionA = "phase out",
                optionB = "spark off",
                correctOption = "phase out",
                suffix = " trade tariffs over a five-year period.",
                promptHint = "kademeli olarak kaldırmak",
                translation = "Yüksek mahkeme, tartışmalı düzenlemenin anayasanın eşitlik ilkesine aykırı olduğuna hükmetti."
            ),
            InlineChoiceItem(
                prefix = "The embassy promised to actively ",
                optionA = "intervene in",
                optionB = "abide by",
                correctOption = "intervene in",
                suffix = " the ongoing hostage negotiations.",
                promptHint = "müdahale etmek",
                translation = "Siyasi analistler, yaklaşan genel seçimlerin ülkenin dış politikasında köklü değişikliklere yol açabileceğini belirtti."
            ),
            InlineChoiceItem(
                prefix = "Legal teams met behind closed doors to ",
                optionA = "draw up",
                optionB = "break off",
                correctOption = "draw up",
                suffix = " a comprehensive bilateral pact.",
                promptHint = "hazırlamak, kaleme almak",
                translation = "Basın mensupları, kamuoyunu doğru bilgilendirmek adına hükümet politikalarını bağımsız bir gözle takip eder."
            ),
            InlineChoiceItem(
                prefix = "After hours of heated arguments, peace negotiations began to ",
                optionA = "bog down",
                optionB = "iron out",
                correctOption = "bog down",
                suffix = " over the border clause.",
                promptHint = "çıkmaza girmek, batmak",
                translation = "Ülke genelinde yapılan kamuoyu yoklamaları, vatandaşların ekonomik reformlara güçlü bir destek verdiğini gösterdi."
            ),
            InlineChoiceItem(
                prefix = "The minister had to firmly ",
                optionA = "push for",
                optionB = "step down",
                correctOption = "push for",
                suffix = " economic reforms despite party opposition.",
                promptHint = "baskı yapmak, zorlamak",
                translation = "Barış antlaşması nihayet yürürlüğe girdi ve uzun yıllar süren gerginlik resmen sona erdi."
            )
        ),

        // ==================== THEME 7 ====================
        7 to listOf(
            // --- Theme 7 Adım 1 (Questions 1-10) ---
            InlineChoiceItem(
                prefix = "The invention of quantum computing represents a major technological ",
                optionA = "breakthrough",
                optionB = "obsolete",
                correctOption = "breakthrough",
                suffix = ".",
                promptHint = "çığır açan gelişme",
                translation = "Bireylerin gönüllü çalışmalara katılımı ve özverisi, güçlü bir toplumsal dayanışma duygusu inşa eder."
            ),
            InlineChoiceItem(
                prefix = "Cloud computing allows employees to ",
                optionA = "collaborate",
                optionB = "deteriorate",
                correctOption = "collaborate",
                suffix = " seamlessly on shared spreadsheets.",
                promptHint = "işbirliği yapmak",
                translation = "Toplumdan dışlanma ve reddedilme korkusu, insanların kendilerini ifade etmelerini ve topluma katılmalarını engelleyebilir."
            ),
            InlineChoiceItem(
                prefix = "Floppy disks and cassette tapes became completely ",
                optionA = "obsolete",
                optionB = "breakthrough",
                correctOption = "obsolete",
                suffix = " within a few decades.",
                promptHint = "eski, modası geçmiş",
                translation = "Kaliteli ve verimli sonuçlar elde etmek için çalışanların sistematik ve disiplinli bir yaklaşım benimsemesi gerekir."
            ),
            InlineChoiceItem(
                prefix = "Smartphones are fully ",
                optionA = "compatible",
                optionB = "vulnerable",
                correctOption = "compatible",
                suffix = " with wireless chargers and modern smart speakers.",
                promptHint = "uyumlu",
                translation = "Engelli bireyler, ihtiyaçlarına uygun olarak tasarlanmamış fiziksel mekanlarda ciddi engeller ve zorluklarla karşılaşmaktadır."
            ),
            InlineChoiceItem(
                prefix = "Unsecured computers without antivirus software are extremely ",
                optionA = "vulnerable",
                optionB = "compatible",
                correctOption = "vulnerable",
                suffix = " to malware.",
                promptHint = "savunmasız, hassas",
                translation = "İşlerine aşırı takıntılı olan ve mola vermeyen kişiler, iş ve özel hayat dengesini kurmakta büyük güçlük çekerler."
            ),
            InlineChoiceItem(
                prefix = "Engineers successfully managed to ",
                optionA = "integrate",
                optionB = "discard",
                correctOption = "integrate",
                suffix = " renewable solar battery systems into the electric car.",
                promptHint = "entegre etmek",
                translation = "Kişinin kendi yetenekleri, ilgi alanları ve değerleriyle uyumlu bir kariyer bulması, tatmin edici bir çalışma hayatı için kritiktir."
            ),
            InlineChoiceItem(
                prefix = "Modern microprocessors ",
                optionA = "facilitate",
                optionB = "hinder",
                correctOption = "facilitate",
                suffix = " rapid computing and complex graphical rendering.",
                promptHint = "kolaylaştırmak",
                translation = "Sosyal sorumluluk projeleri, dezavantajlı grupların eğitim ve istihdam olanaklarına erişimini kolaylaştırır."
            ),
            InlineChoiceItem(
                prefix = "Self-driving vehicles require sophisticated sensors to operate with full ",
                optionA = "autonomy",
                optionB = "vulnerability",
                correctOption = "autonomy",
                suffix = ".",
                promptHint = "özerklik, bağımsızlık",
                translation = "Kuşaklar arasındaki iletişim kopukluğunu gidermek için karşılıklı empati ve saygıya dayalı diyalog kurulmalıdır."
            ),
            InlineChoiceItem(
                prefix = "The tech startup designed an ",
                optionA = "innovative",
                optionB = "obsolete",
                correctOption = "innovative",
                suffix = " algorithm to optimize package delivery routes.",
                promptHint = "yenilikçi",
                translation = "Kadınların iş gücüne eşit katılımı, hem ekonomik büyümeyi hızlandırır hem de toplumsal refahı artırır."
            ),
            InlineChoiceItem(
                prefix = "The software development team held a meeting to ",
                optionA = "tackle",
                optionB = "discard",
                correctOption = "tackle",
                suffix = " the sudden server crash.",
                promptHint = "ele almak, çözmeye çalışmak",
                translation = "Gençlerin fikirlerini özgürce paylaşabildikleri platformlar, toplumsal sorunlara yenilikçi çözümler üretilmesini sağlar."
            ),

            // --- Theme 7 Adım 2 (Questions 11-20) ---
            InlineChoiceItem(
                prefix = "Engineers tried to quickly ",
                optionA = "rectify",
                optionB = "deteriorate",
                correctOption = "rectify",
                suffix = " the coding flaw before pushing the update to customers.",
                promptHint = "düzeltmek",
                translation = "Yaşlı bakım merkezlerindeki sosyal etkinlikler, yaşlıların kendilerini yalnız hissetmelerini önler ve morallerini yükseltir."
            ),
            InlineChoiceItem(
                prefix = "Cybersecurity teams constantly ",
                optionA = "monitor",
                optionB = "obsolete",
                correctOption = "monitor",
                suffix = " outgoing traffic to detect suspicious intrusions.",
                promptHint = "izlemek, takip etmek",
                translation = "Farklı kültürlerden gelen bireylerin bir arada barış içinde yaşaması, hoşgörü ve çok seslilik kültürünü zenginleştirir."
            ),
            InlineChoiceItem(
                prefix = "A software update was deployed to ",
                optionA = "enhance",
                optionB = "undermine",
                correctOption = "enhance",
                suffix = " the security features of the mobile banking application.",
                promptHint = "geliştirmek, artırmak",
                translation = "Eğitimde fırsat eşitliği sunmak, her çocuğun kendi potansiyelini keşfetmesine ve başarılı olmasına zemin hazırlar."
            ),
            InlineChoiceItem(
                prefix = "Weak passwords may severely ",
                optionA = "undermine",
                optionB = "enhance",
                correctOption = "undermine",
                suffix = " the overall integrity of a computer network.",
                promptHint = "baltalamak, zayıflatmak",
                translation = "İş yerinde mobbing ve ayrımcılıkla mücadele etmek, sağlıklı ve üretken bir çalışma ortamının vazgeçilmez şartıdır."
            ),
            InlineChoiceItem(
                prefix = "Old mechanical keyboards were gradually ",
                optionA = "superseded",
                optionB = "facilitated",
                correctOption = "superseded",
                suffix = " by silent touch-sensitive keypads.",
                promptHint = "yerini almak",
                translation = "Mahalle komşuluk ilişkilerinin güçlü olması, bireylerin acil durumlarda birbirlerine destek olmasını kolaylaştırır."
            ),
            InlineChoiceItem(
                prefix = "The lab installed advanced filters to ",
                optionA = "purify",
                optionB = "contaminate",
                correctOption = "purify",
                suffix = " recycled water used for silicon wafer cooling.",
                promptHint = "arıtmak, temizlemek",
                translation = "Kütüphaneler ve toplum merkezleri, bilginin ücretsiz paylaşıldığı ve herkesin erişebildiği kamusal alanlardır."
            ),
            InlineChoiceItem(
                prefix = "Tech companies often ",
                optionA = "utilize",
                optionB = "discard",
                correctOption = "utilize",
                suffix = " artificial intelligence to analyze vast amounts of user data.",
                promptHint = "kullanmak, yararlanmak",
                translation = "Farkındalık kampanyaları, toplumda nadir görülen hastalıklar ve zihinsel sağlık sorunları hakkındaki tabuları yıkar."
            ),
            InlineChoiceItem(
                prefix = "Users should properly ",
                optionA = "discard",
                optionB = "utilize",
                correctOption = "discard",
                suffix = " outdated electronic components at certified recycling points.",
                promptHint = "atmak, elden çıkarmak",
                translation = "Gençler için mentorluk programları, kariyer planlamasında doğru adımlar atmalarına ve rehberlik almalarına yardımcı olur."
            ),
            InlineChoiceItem(
                prefix = "High licensing costs might ",
                optionA = "hinder",
                optionB = "facilitate",
                correctOption = "hinder",
                suffix = " smaller startups from adopting proprietary enterprise software.",
                promptHint = "engellemek",
                translation = "Yardımlaşma vakıfları, doğal afetlerden etkilenen ailelere acil barınma ve gıda yardımı ulaştırmada ön saflarda yer alır."
            ),
            InlineChoiceItem(
                prefix = "Engineers used carbon fiber to ",
                optionA = "reinforce",
                optionB = "undermine",
                correctOption = "reinforce",
                suffix = " the lightweight chassis of the experimental drone.",
                promptHint = "güçlendirmek",
                translation = "Toplumsal cinsiyet eşitliği, sürdürülebilir bir kalkınma modelinin en temel yapı taşlarından biridir."
            ),

            // --- Theme 7 Adım 3 (Questions 21-30) ---
            InlineChoiceItem(
                prefix = "The research team hopes to ",
                optionA = "come up with",
                optionB = "fall behind",
                correctOption = "come up with",
                suffix = " a revolutionary battery technology by the end of the year.",
                promptHint = "(fikir/çözüm) bulmak",
                translation = "İş ve aile hayatı arasındaki dengeyi destekleyen esnek çalışma modelleri, çalışan memnuniyetini belirgin biçimde artırır."
            ),
            InlineChoiceItem(
                prefix = "Manufacturers decided to permanently ",
                optionA = "phase out",
                optionB = "come up with",
                correctOption = "phase out",
                suffix = " lead-based solder from computer production lines.",
                promptHint = "kademeli olarak kaldırmak",
                translation = "Gençlerin spor ve sanat faaliyetlerine yönlendirilmesi, zararlı alışkanlıklardan uzak durmalarını sağlar."
            ),
            InlineChoiceItem(
                prefix = "Engineers have to ",
                optionA = "figure out",
                optionB = "wipe out",
                correctOption = "figure out",
                suffix = " why the drone's navigation sensor keeps disconnecting mid-flight.",
                promptHint = "anlamak, çözmek",
                translation = "Toplum liderleri, birleştirici ve yapıcı bir söylem kullanarak kutuplaşmanın önüne geçmeye gayret etmelidir."
            ),
            InlineChoiceItem(
                prefix = "Companies that resist digital transformation will inevitably ",
                optionA = "fall behind",
                optionB = "keep up with",
                correctOption = "fall behind",
                suffix = " their competitors.",
                promptHint = "geride kalmak",
                translation = "Gönüllü kan bağışı kampanyaları, hastanelerde hayat kurtaran kan stoklarının tükenmesini önler."
            ),
            InlineChoiceItem(
                prefix = "Tech professionals must continuously learn new programming tools to ",
                optionA = "keep up with",
                optionB = "fall behind",
                correctOption = "keep up with",
                suffix = " rapid industry developments.",
                promptHint = "ayak uydurmak",
                translation = "Kırsal kesimde yaşayan kadın kooperatifleri, yerel ürünleri pazarlayarak kadınların ekonomik bağımsızlığını destekler."
            ),
            InlineChoiceItem(
                prefix = "The autonomous rover was programmed to reliably ",
                optionA = "carry out",
                optionB = "break down",
                correctOption = "carry out",
                suffix = " soil sampling on Mars.",
                promptHint = "yürütmek, yerine getirmek",
                translation = "Sosyal medya okuryazarlığı, dezenformasyon ve siber zorbalıkla mücadelede her birey için gerekli bir beceridir."
            ),
            InlineChoiceItem(
                prefix = "Industrial machines often ",
                optionA = "break down",
                optionB = "carry out",
                correctOption = "break down",
                suffix = " if operators fail to lubricate their bearings regularly.",
                promptHint = "bozulmak",
                translation = "Mültecilerin ve göçmenlerin topluma entegrasyonu için dil kursları ve mesleki eğitim programları büyük önem taşır."
            ),
            InlineChoiceItem(
                prefix = "A sudden power surge can completely ",
                optionA = "wipe out",
                optionB = "back up",
                correctOption = "wipe out",
                suffix = " unshielded hard drives.",
                promptHint = "silmek, yok etmek",
                translation = "Yerel yönetimler, çocukların güvenle oynayabileceği modern parklar ve yeşil alanlar inşa etmelidir."
            ),
            InlineChoiceItem(
                prefix = "Data managers always automatically ",
                optionA = "back up",
                optionB = "wipe out",
                correctOption = "back up",
                suffix = " sensitive databases to secure remote cloud servers every evening.",
                promptHint = "yedeklemek",
                translation = "Sokak hayvanlarının korunması ve aşılanması, hem hayvan refahı hem de halk sağlığı açısından ortak bir sorumluluktur."
            ),
            InlineChoiceItem(
                prefix = "Engineers worked overtime to ",
                optionA = "sort out",
                optionB = "fall behind",
                correctOption = "sort out",
                suffix = " the bandwidth bottlenecks in the local fiber optic hub.",
                promptHint = "halletmek, çözmek",
                translation = "Toplumsal dayanışma, en zor zamanlarda bile bir ulusun birlik ve beraberlik içinde ayakta kalmasını sağlar."
            )
        ),

        // ==================== THEME 8 ====================
        8 to listOf(
            // --- Theme 8 Adım 1 (Questions 1-10) ---
            InlineChoiceItem(
                prefix = "The multinational company launched a campaign to ",
                optionA = "boost",
                optionB = "fluctuate",
                correctOption = "boost",
                suffix = " international sales across European markets.",
                promptHint = "artırmak, canlandırmak",
                translation = "Dünya Sağlık Örgütü, yeni ve tehlikeli bir bulaşıcı hastalığın aniden patlak vermesi nedeniyle küresel acil durum ilan etti."
            ),
            InlineChoiceItem(
                prefix = "Fuel prices tend to ",
                optionA = "fluctuate",
                optionB = "stagnate",
                correctOption = "fluctuate",
                suffix = " unpredictably based on crude oil supply and demand.",
                promptHint = "dalgalanmak",
                translation = "Teorik fizikçiler matematiksel modellerle varsayımlar ve teoriler üretirken, deneysel fizikçiler bunları laboratuvarda kanıtlamaya çalışır."
            ),
            InlineChoiceItem(
                prefix = "High interest rates caused the real estate sector to completely ",
                optionA = "stagnate",
                optionB = "thrive",
                correctOption = "stagnate",
                suffix = " for almost two years.",
                promptHint = "durgunlaşmak",
                translation = "Botanik bilimi, farklı iklim koşullarına uyum sağlayan bitki türlerinin zengin çeşitliliğini ve adaptasyon mekanizmalarını araştırır."
            ),
            InlineChoiceItem(
                prefix = "E-commerce stores continue to ",
                optionA = "thrive",
                optionB = "stagnate",
                correctOption = "thrive",
                suffix = " as more shoppers prefer the convenience of home delivery.",
                promptHint = "gelişmek, serpilmek",
                translation = "Meteoroloji modellerinin tahmin doğruluğu, uydu ve radar teknolojilerindeki hızlı ilerlemeler sayesinde büyük ölçüde artmıştır."
            ),
            InlineChoiceItem(
                prefix = "The finance committee convened to ",
                optionA = "allocate",
                optionB = "depreciate",
                correctOption = "allocate",
                suffix = " additional funds for overseas marketing.",
                promptHint = "ayırmak, tahsis etmek",
                translation = "Akıllı telefon kamerasının merceğindeki birkaç küçük toz tanesi, fotoğraf kalitesini genellikle etkilemediği için göz ardı edilebilir."
            ),
            InlineChoiceItem(
                prefix = "Commercial vehicles rapidly ",
                optionA = "depreciate",
                optionB = "boost",
                correctOption = "depreciate",
                suffix = " in resale value during their initial years of use.",
                promptHint = "değer kaybetmek",
                translation = "Yapay zeka teknolojilerinin gelişimi, gelecekte bazı meslek kollarında istihdam kaybı yaşanabileceğine dair endişeler doğurmaktadır."
            ),
            InlineChoiceItem(
                prefix = "Poor risk management drove the commercial retail chain into sudden ",
                optionA = "bankruptcy",
                optionB = "revenue",
                correctOption = "bankruptcy",
                suffix = ".",
                promptHint = "iflas",
                translation = "Uzay teleskobu, evrenin en uzak köşelerindeki galaksilerin yüksek çözünürlüklü görüntülerini Dünya'ya başarıyla iletti."
            ),
            InlineChoiceItem(
                prefix = "The tech corporation reported record annual ",
                optionA = "revenue",
                optionB = "bankruptcy",
                correctOption = "revenue",
                suffix = " driven by strong cloud computing sales.",
                promptHint = "gelir",
                translation = "Kuantum bilgisayarları, geleneksel bilgisayarların yıllar sürecek karmaşık hesaplamalarını dakikalar içinde çözme potansiyeline sahiptir."
            ),
            InlineChoiceItem(
                prefix = "Economic advisers warned that the national ",
                optionA = "deficit",
                optionB = "incentive",
                correctOption = "deficit",
                suffix = " would expand unless government spending was reduced.",
                promptHint = "açık, bütçe açığı",
                translation = "Genetik mühendisleri, tarım ürünlerinin kuraklığa ve zararlılara karşı direncini artırmak için DNA dizilimlerini incelemektedir."
            ),
            InlineChoiceItem(
                prefix = "Tax rebates serve as a powerful financial ",
                optionA = "incentive",
                optionB = "deficit",
                correctOption = "incentive",
                suffix = " for homeowners installing solar panels.",
                promptHint = "teşvik",
                translation = "Elektrikli otomobil bataryalarında kullanılan yeni lityum bileşikleri, şarj sürelerini kısaltıp menzili uzatmaktadır."
            ),

            // --- Theme 8 Adım 2 (Questions 11-20) ---
            InlineChoiceItem(
                prefix = "The government announced a series of new tax reforms to stimulate the national ",
                optionA = "economy",
                optionB = "monopoly",
                correctOption = "economy",
                suffix = ".",
                promptHint = "ekonomi",
                translation = "Siber güvenlik uzmanları, kritik kurumların veri tabanlarını bilgisayar korsanlarının sızma girişimlerine karşı korur."
            ),
            InlineChoiceItem(
                prefix = "Regulators stepped in to prevent a private telecom firm from forming a complete ",
                optionA = "monopoly",
                optionB = "economy",
                correctOption = "monopoly",
                suffix = ".",
                promptHint = "tekel",
                translation = "Yenilenebilir enerji alanındaki bilimsel araştırmalar, güneş panellerinin verimlilik oranını sürekli yukarı taşımaktadır."
            ),
            InlineChoiceItem(
                prefix = "Foreign financial advisors suggested investing in ",
                optionA = "lucrative",
                optionB = "redundant",
                correctOption = "lucrative",
                suffix = " renewable energy startups.",
                promptHint = "karlı, kazançlı",
                translation = "Tıbbi nanoteknoloji, ilaç moleküllerini doğrudan kanserli hücrelere ulaştırarak sağlıklı dokuların zarar görmesini engellemeyi amaçlar."
            ),
            InlineChoiceItem(
                prefix = "Automation made several manual assembly line jobs completely ",
                optionA = "redundant",
                optionB = "lucrative",
                correctOption = "redundant",
                suffix = ".",
                promptHint = "gereksiz, işten çıkarılmış",
                translation = "Derin deniz araştırmacıları, okyanusun en derin çukurlarında yüksek basınca dayanıklı robotik araçlarla yeni canlı türleri keşfetti."
            ),
            InlineChoiceItem(
                prefix = "The board convened to formulate a long-term corporate ",
                optionA = "strategy",
                optionB = "subsidy",
                correctOption = "strategy",
                suffix = " to enter Asian markets.",
                promptHint = "strateji",
                translation = "Otonom sürüş yazılımları, araç kameralarından ve sensörlerden gelen gerçek zamanlı verileri anında işleyerek güvenli rota çizer."
            ),
            InlineChoiceItem(
                prefix = "Farmers rely heavily on a government fuel ",
                optionA = "subsidy",
                optionB = "strategy",
                correctOption = "subsidy",
                suffix = " to offset high transport expenses.",
                promptHint = "sübvansiyon, devlet desteği",
                translation = "Nörobilimciler, beynin öğrenme ve hafıza oluşturma süreçlerinde nöronlar arasındaki sinaptik bağlantıları incelemektedir."
            ),
            InlineChoiceItem(
                prefix = "The factory purchased high-speed robotic arms to dramatically improve production ",
                optionA = "efficiency",
                optionB = "monopoly",
                correctOption = "efficiency",
                suffix = ".",
                promptHint = "verimlilik",
                translation = "Biyoplastik üretimi, petrol türevi plastikler yerine mısır nişastası ve şeker kamışı gibi biyolojik kaynaklar kullanarak doğayı korur."
            ),
            InlineChoiceItem(
                prefix = "The software startup will ",
                optionA = "merge",
                optionB = "curb",
                correctOption = "merge",
                suffix = " with a rival logistics company to expand market reach.",
                promptHint = "birleşmek",
                translation = "Büyük veri analitiği, şirketlerin tüketici eğilimlerini daha doğru analiz ederek stratejik kararlar almasına yardımcı olur."
            ),
            InlineChoiceItem(
                prefix = "Central banks raised interest rates to quickly ",
                optionA = "curb",
                optionB = "merge",
                correctOption = "curb",
                suffix = " rising consumer inflation.",
                promptHint = "frenlemek, dizginlemek",
                translation = "3D biyoyazıcı teknolojisi, laboratuvar ortamında yapay doku ve organ nakli için umut vadeden deneyler gerçekleştirmektedir."
            ),
            InlineChoiceItem(
                prefix = "A high-ranking company ",
                optionA = "executive",
                optionB = "revenue",
                correctOption = "executive",
                suffix = " delivered the keynote speech during the annual shareholder gala.",
                promptHint = "yönetici",
                translation = "Mars keşif aracı, kızıl gezegenin yüzeyinde geçmişte sıvı suyun varlığına işaret eden kayaç örnekleri topladı."
            ),

            // --- Theme 8 Adım 3 (Questions 21-30) ---
            InlineChoiceItem(
                prefix = "The manufacturing sector began to slowly ",
                optionA = "pick up",
                optionB = "cut down on",
                correctOption = "pick up",
                suffix = " after export restrictions were lifted.",
                promptHint = "canlanmak, toparlanmak",
                translation = "Sanal gerçeklik ve artırılmış gerçeklik simülasyonları, tıp ve havacılık eğitiminde cerrahların ve pilotların pratik yapmasını sağlar."
            ),
            InlineChoiceItem(
                prefix = "Corporate managers must ",
                optionA = "cut down on",
                optionB = "take over",
                correctOption = "cut down on",
                suffix = " unnecessary operational expenses to maintain profitability.",
                promptHint = "azaltmak, kısmak",
                translation = "Gelişmiş optik mikroskoplar, biyologların hücre içi organellerin canlı hareketlerini moleküler düzeyde izlemelerine olanak tanır."
            ),
            InlineChoiceItem(
                prefix = "A multinational tech conglomerate made an aggressive bid to ",
                optionA = "take over",
                optionB = "pick up",
                correctOption = "take over",
                suffix = " the local online retailer.",
                promptHint = "devralmak",
                translation = "Robotik cerrahi sistemleri, hassas ameliyatlarda cerrahların el titremesini önleyerek hata payını minimuma indirir."
            ),
            InlineChoiceItem(
                prefix = "Small independent shops were unfortunately forced to ",
                optionA = "close down",
                optionB = "branch out",
                correctOption = "close down",
                suffix = " during the economic downturn.",
                promptHint = "kapanmak, kepenk indirmek",
                translation = "Radyo teleskopları, uzayın derinliklerinden gelen gizemli sinyalleri yakalayarak nötron yıldızları ve kara delikleri inceler."
            ),
            InlineChoiceItem(
                prefix = "The organic clothing company decided to ",
                optionA = "branch out",
                optionB = "close down",
                correctOption = "branch out",
                suffix = " into eco-friendly footwear.",
                promptHint = "farklı alanlara açılmak",
                translation = "Sensör ağları ve Nesnelerin İnterneti (IoT), akıllı şehirlerde trafik yoğunluğunu ve enerji tüketimini optimize eder."
            ),
            InlineChoiceItem(
                prefix = "The economic team managed to ",
                optionA = "bring about",
                optionB = "lay off",
                correctOption = "bring about",
                suffix = " a remarkable turnaround in annual factory output.",
                promptHint = "neden olmak, meydana getirmek",
                translation = "Kriptografi ve blokzincir teknolojisi, dijital işlemlerde verilerin değiştirilemez ve güvenli bir şekilde saklanmasını garanti eder."
            ),
            InlineChoiceItem(
                prefix = "Automobile manufacturers had to temporarily ",
                optionA = "lay off",
                optionB = "set up",
                correctOption = "lay off",
                suffix = " assembly workers due to a global microchip shortage.",
                promptHint = "işten çıkarmak",
                translation = "Akıllı tarım sensörleri, toprağın nem ve besin değerlerini ölçerek çiftçilere tam zamanında sulama ve gübreleme tavsiyeleri verir."
            ),
            InlineChoiceItem(
                prefix = "Young university graduates decided to ",
                optionA = "set up",
                optionB = "lay off",
                correctOption = "set up",
                suffix = " their own software consulting firm.",
                promptHint = "kurmak",
                translation = "Füzyon enerjisi deneyleri, Güneş'in enerji üretme prensibini yeryüzünde güvenle taklit ederek sınırsız temiz enerji üretmeyi hedefler."
            ),
            InlineChoiceItem(
                prefix = "The local grocery store was unable to survive when it had to ",
                optionA = "compete with",
                optionB = "cash in on",
                correctOption = "compete with",
                suffix = " nationwide supermarket chains.",
                promptHint = "rekabet etmek",
                translation = "Biyomimetik tasarım, doğadaki canlıların aerodinamik ve mekanik özelliklerini taklit ederek daha verimli uçaklar ve trenler tasarlar."
            ),
            InlineChoiceItem(
                prefix = "Savvy retailers moved quickly to ",
                optionA = "cash in on",
                optionB = "cut down on",
                correctOption = "cash in on",
                suffix = " the sudden surge in demand for outdoor camping gear.",
                promptHint = "paraya çevirmek, fırsattan yararlanmak",
                translation = "Bilimsel keşifler ve teknolojik yenilikler, insanlığın evreni anlama ve yaşam kalitesini geliştirme arzusunun en somut göstergesidir."
            )
        )
    )
}
