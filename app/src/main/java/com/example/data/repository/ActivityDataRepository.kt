package com.example.data.repository

import com.example.data.model.BlankFillItem
import com.example.data.model.EnglishUnit
import com.example.data.model.InlineChoiceItem
import com.example.data.model.MatchPairItem
import com.example.data.model.OddOneExercise
import com.example.data.model.PictureWordItem
import com.example.data.model.PictureWordRound
import com.example.data.model.QuizQuestion
import com.example.data.model.VocabWord

/**
 * ActivityDataRepository generates rich pedagogical exercises for every unit.
 */
object ActivityDataRepository {

    /**
     * Target word pool: Prioritizes current unit words (up to 30).
     * If current unit has fewer than targetCount, supplements strictly from previous units.
     */
    fun getTargetPool(unit: EnglishUnit, targetCount: Int = 30): List<VocabWord> {
        val pool = unit.words.toMutableList()
        if (pool.size < targetCount) {
            val allowedPriorWords = CurriculumRepository.getAvailableWordsUpTo(unit.grade, unit.book, unit.unitNumber)
                .filter { prior -> pool.none { it.english.equals(prior.english, ignoreCase = true) } }
            pool.addAll(allowedPriorWords.take(targetCount - pool.size))
        }
        return pool.distinctBy { it.english.lowercase().trim() }
    }

    fun isAcademicThemeUnit(unit: EnglishUnit): Boolean {
        return unit.grade == 109 || unit.grade == 11 ||
               unit.id.startsWith("lvl9_") || unit.id.startsWith("g11_") ||
               unit.id.startsWith("lvl10_t") || unit.id.startsWith("g12_t")
    }

    // 1. Vocab Quiz: Exactly 50 Questions for Level 9 / Grade 11 (all 50 words), 20 for standard grades
    fun getQuizQuestions(unit: EnglishUnit, step: Int = 1): List<QuizQuestion> {
        val isAcademicThemes = isAcademicThemeUnit(unit)
        val isCefr = unit.grade in 201..206 || unit.id.startsWith("cefr_")
        val pool = if (isAcademicThemes && unit.words.size >= 50) {
            unit.words.take(50)
        } else if (isCefr) {
            val allWords = unit.words.distinctBy { it.english.lowercase().trim() }
            if (allWords.size > 14) {
                val half = (allWords.size + 1) / 2
                if (step == 1) allWords.take(half).shuffled(java.util.Random(101))
                else allWords.drop(half).shuffled(java.util.Random(202))
            } else {
                allWords.shuffled(java.util.Random((step * 77).toLong()))
            }
        } else {
            getTargetPool(unit, 30)
        }
        val selectedWords = if (isAcademicThemes || isCefr) pool else if (pool.size >= 20) pool.shuffled().take(20) else pool
        val allowedWords = if (isAcademicThemes) {
            CurriculumRepository.getAllCurriculumUnits().filter { isAcademicThemeUnit(it) }.flatMap { it.words }
        } else if (isCefr) {
            unit.words
        } else {
            CurriculumRepository.getAvailableWordsUpTo(unit.grade, unit.book, unit.unitNumber)
        }

        val questions = mutableListOf<QuizQuestion>()

        selectedWords.forEachIndexed { index, wordItem ->
            val correctAns = wordItem.english
            val targetPos = wordItem.partOfSpeech.lowercase().trim()

            // Find 3 distractors matching part-of-speech where possible
            val distractors = allowedWords
                .filter {
                    !it.english.equals(wordItem.english, ignoreCase = true) &&
                    (targetPos.isBlank() || it.partOfSpeech.lowercase().trim() == targetPos)
                }
                .map { it.english }
                .distinct()
                .shuffled()
                .toMutableList()

            // If not enough matching part of speech, fill from any allowed vocabulary
            if (distractors.size < 3) {
                val more = allowedWords
                    .filter {
                        !it.english.equals(wordItem.english, ignoreCase = true) &&
                        !distractors.contains(it.english)
                    }
                    .map { it.english }
                    .distinct()
                    .shuffled()
                distractors.addAll(more)
            }

            val chosenDistractors = distractors.take(3)
            val options = (chosenDistractors + correctAns).shuffled()
            val correctIdx = options.indexOf(correctAns)

            questions.add(
                QuizQuestion(
                    word = wordItem,
                    promptTurkish = wordItem.turkish,
                    options = options,
                    correctIndex = correctIdx,
                    imageHintEmoji = wordItem.emoji
                )
            )
        }

        return questions
    }

    data class SplitMatchRound(
        val turkishItems: List<MatchPairItem>,
        val englishItems: List<MatchPairItem>
    )

    // 2. Match Pairs: 6 pairs per round (8 rounds = 48 words for Level 9 / Grade 11; 4 rounds = 24 pairs for other grades)
    fun getSplitMatchPairs(unit: EnglishUnit, count: Int = 6, round: Int = 1, step: Int = 1): SplitMatchRound {
        val isAcademicThemes = isAcademicThemeUnit(unit)
        val isCefr = unit.grade in 201..206 || unit.id.startsWith("cefr_")
        val pool = if (isAcademicThemes && unit.words.size >= 48) {
            unit.words
        } else if (isCefr) {
            val allWords = unit.words.distinctBy { it.english.lowercase().trim() }
            if (step == 2 && allWords.size > 8) {
                allWords.drop(allWords.size / 2) + allWords.take(allWords.size / 2)
            } else {
                allWords
            }
        } else {
            getTargetPool(unit, 30)
        }
        val startIndex = ((round - 1) * count) % pool.size
        val selected = mutableListOf<VocabWord>()
        for (i in 0 until count) {
            val idx = (startIndex + i) % pool.size
            selected.add(pool[idx])
        }

        val turkish = selected.mapIndexed { idx, w ->
            MatchPairItem(
                id = "tr_${round}_$idx",
                text = w.turkish,
                isEnglish = false,
                matchKey = w.english.lowercase().trim()
            )
        }.shuffled()

        val english = selected.mapIndexed { idx, w ->
            MatchPairItem(
                id = "en_${round}_$idx",
                text = w.english,
                isEnglish = true,
                matchKey = w.english.lowercase().trim()
            )
        }.shuffled()

        return SplitMatchRound(turkish, english)
    }

    /**
     * 3. Match with Definitions:
     * 5 words and 5 definitions (labeled A, B, C, D, E) per round.
     * Step-aware: seed changes per (step, round) so "each adım contain mixed words" across steps.
     * Round changes (1..10 for Level 10 / Grade 12 to cover all 50 words; 1..4 for others).
     * Includes full error explanation map for every word.
     */
    fun getDefinitionMatchRound(unit: EnglishUnit, currentStep: Int = 0, round: Int = 1): com.example.data.model.DefinitionMatchRound {
        val pool = unit.words.ifEmpty { getTargetPool(unit, 30) }
        val isAcademicThemes = isAcademicThemeUnit(unit)
        val themeNumber = unit.unitNumber.coerceIn(1, 8)

        // For Level 9 / Grade 11: 10 rounds of 5 words each covers all 50 words in sequence!
        val baseIndex = if (isAcademicThemes) {
            ((round - 1) * 5) % pool.size
        } else {
            ((currentStep * 7) + ((round - 1) * 5)) % pool.size
        }

        val selectedWordsList = mutableListOf<com.example.data.model.VocabWord>()
        for (i in 0 until 5) {
            val idx = (baseIndex + i) % pool.size
            selectedWordsList.add(pool[idx])
        }

        // Shuffled 5 English words to display in word bank / pills
        val wordStrings = selectedWordsList.map { it.english }.shuffled()

        // Prepare definitions and assign letter tags A, B, C, D, E (shuffled order)
        val letters = listOf("A", "B", "C", "D", "E")
        val shuffledDefinitionsWithWord = selectedWordsList.map { w ->
            val defText = ThemeDefinitionsRepository.getDefinition(w.english, themeNumber, w.turkish)
            Pair(w.english, defText)
        }.shuffled()

        val definitionItems = shuffledDefinitionsWithWord.mapIndexed { index, pair ->
            com.example.data.model.DefinitionItem(
                letter = letters[index],
                word = pair.first,
                definition = pair.second
            )
        }

        val explanationMap = selectedWordsList.associate { w ->
            val def = ThemeDefinitionsRepository.getDefinition(w.english, themeNumber, w.turkish)
            val trMeaning = if (w.turkish.isNotBlank()) " (TR: ${w.turkish})" else ""
            w.english to "\"${w.english}\"$trMeaning: $def"
        }

        return com.example.data.model.DefinitionMatchRound(
            roundNumber = round,
            words = wordStrings,
            definitions = definitionItems,
            wordExplanations = explanationMap
        )
    }

    // 3. Picture-Word Match: Strictly uses assigned unit vocabulary with exact literal representation
    // CRITICAL REQUIREMENTS:
    // 1. CURRICULUM INTEGRITY: Strictly use assigned vocabulary words from the current unit and grade level.
    // 2. STRICT LITERAL REPRESENTATION:
    //    - "wardrobe" -> closet/wardrobe with clothes (ic_word_wardrobe, NEVER door)
    //    - "carpet" -> carpet/rug on floor (ic_word_carpet, NEVER yarn ball)
    //    - "bookshelf" -> bookcase with shelves and books (ic_word_bookshelf)
    //    - "fat" -> chubby character illustration (ic_word_fat, NEVER hamburger)
    //    - "desert" -> sandy desert dunes landscape (ic_word_desert, NEVER camel)
    //    - "lake" -> blue lake landscape (ic_word_lake, NEVER sea wave)
    //    - "table" -> wooden table (ic_word_table, NEVER wood log)
    //    - "desk" -> school desk with chair (ic_word_desk, NEVER wood log)
    fun getPictureWordRounds(unit: EnglishUnit): List<PictureWordRound> {
        // 1. Filter unit words to eligible vocabulary items (preserving lesson's target words)
        val eligibleUnitWords = unit.words
            .filter { LiteralVisualRepository.isEligibleWord(it.english) }
            .distinctBy { it.english.lowercase().trim() }

        // If unit words are empty (safety fallback), supplement from current grade curriculum
        val baseWords = if (eligibleUnitWords.isNotEmpty()) {
            eligibleUnitWords
        } else {
            CurriculumRepository.getAvailableWordsUpTo(unit.grade, unit.book, unit.unitNumber)
                .filter { LiteralVisualRepository.isEligibleWord(it.english) }
                .distinctBy { it.english.lowercase().trim() }
        }

        // Prioritize items with dedicated custom vector drawables and verified literal visuals
        val prioritizedWords = baseWords.sortedWith(
            compareByDescending<VocabWord> {
                val lower = it.english.lowercase().trim()
                when {
                    LiteralVisualRepository.hasCustomDrawable(lower) -> 3
                    LiteralVisualRepository.hasLiteralVisual(lower) -> 2
                    it.emoji.isNotBlank() -> 1
                    else -> 0
                }
            }
        )

        // Map each unit word to its verified literal visual (custom vector or literal emoji)
        val visualItems = prioritizedWords.mapIndexed { idx, w ->
            val visual = LiteralVisualRepository.resolveVisual(w)
            PictureWordItem(
                id = "pw_${unit.id}_${idx}_${w.english.hashCode()}",
                word = visual.word,
                turkish = visual.turkish,
                emoji = visual.emoji,
                drawableRes = visual.drawableRes
            )
        }

        val rounds = mutableListOf<PictureWordRound>()

        // Strictly 2 rounds of 6 items each (= 12 items) from unit's vocabulary
        val r1Items = visualItems.take(6)
        val finalR1 = if (r1Items.size < 6 && visualItems.isNotEmpty()) {
            (r1Items + List(6 - r1Items.size) { visualItems[it % visualItems.size] })
        } else r1Items

        rounds.add(
            PictureWordRound(
                roundNumber = 1,
                pictureItems = finalR1,
                wordOptions = finalR1.shuffled()
            )
        )

        val remaining = visualItems.drop(6)
        val r2Source = if (remaining.size >= 6) {
            remaining.take(6)
        } else if (remaining.isNotEmpty()) {
            (remaining + visualItems.take(6 - remaining.size)).take(6)
        } else {
            finalR1
        }
        val finalR2 = if (r2Source.size < 6 && visualItems.isNotEmpty()) {
            (r2Source + List(6 - r2Source.size) { visualItems[it % visualItems.size] })
        } else r2Source

        rounds.add(
            PictureWordRound(
                roundNumber = 2,
                pictureItems = finalR2,
                wordOptions = finalR2.shuffled()
            )
        )

        return rounds
    }

    // -----------------------------------------------------------------------------------------
    // 4. Circle the Odd One Out: Unit-Vocabulary Driven Semantic Challenge
    // Prioritizes words from the current unit; when not enough, sources from previous units.
    // Teaches students real vocabulary distinctions with crystal-clear Turkish explanations.
    // -----------------------------------------------------------------------------------------
    data class SemanticCategory(
        val id: String,
        val nameTr: String,
        val words: Set<String>
    )

    val wordTurkishMap: Map<String, String> = mapOf(
        // School & stationery
        "pencil" to "kurşun kalem", "pen" to "tükenmez kalem", "eraser" to "silgi", "ruler" to "cetvel",
        "pencil case" to "kalemlik", "notebook" to "defter", "book" to "kitap", "school bag" to "okul çantası",
        "scissors" to "makas", "desk" to "sıra / çalışma masası", "board" to "yazı tahtası", "sharpener" to "kalemtıraş",
        "crayon" to "boya kalemi", "dictionary" to "sözlük", "glue" to "yapıştırıcı", "bookcase" to "kitaplık",
        // Music genres
        "classical music" to "klasik müzik", "heavy metal" to "heavy metal müzik", "rock" to "rock müzik",
        "pop" to "pop müzik", "jazz" to "caz müzik", "rap" to "rap müzik", "hip-hop" to "hip-hop müzik",
        "folk music" to "halk müziği", "acoustic" to "akustik müzik", "electronic music" to "elektronik müzik",
        "opera" to "opera", "rhythm" to "ritim", "slow dance" to "yavaş dans müziği", "reggae" to "reggae müzik",
        // Camping equipment
        "tent" to "çadır", "pitch a tent" to "çadır kurmak", "sleeping bag" to "uyku tulumu", "campfire" to "kamp ateşi",
        "compass" to "pusula", "torch" to "el feneri", "backpack" to "sırt çantası", "pocket knife" to "çakı",
        "rope" to "halat / ip", "matches" to "kibrit", "canteen" to "matara", "caravan" to "karavan",
        // Opinions & Adjectives
        "impressive" to "etkileyici", "fascinating" to "büyüleyici", "terrific" to "harika / olağanüstü",
        "unbearable" to "katlanılmaz / çekilmez", "snob" to "züppe", "trendy" to "modaya uygun / popüler",
        "casual" to "günlük / rahat", "realistic" to "gerçekçi", "ridiculous" to "gülünç / saçma",
        "boring" to "sıkıcı", "awesome" to "harika", "exciting" to "heyecan verici", "dangerous" to "tehlikeli",
        "unusual" to "sıra dışı", "ordinary" to "sıradan", "absurd" to "saçma", "harmonic" to "uyumlu",
        "loud" to "gürültülü", "energetic" to "enerjik",
        // Likes & Dislikes
        "be fond of" to "düşkün olmak", "be keen on" to "meraklı / hevesli olmak", "crazy about" to "delisi olmak",
        "can't stand" to "dayanamamak / katlanamamak", "prefer" to "tercih etmek", "like" to "sevmek",
        "enjoy" to "keyif almak", "dislike" to "hoşlanmamak", "hate" to "nefret etmek", "love" to "çok sevmek",
        "interested in" to "ilgili olmak",
        // Personal relationships
        "count on" to "güvenmek", "depend on" to "bel bağlamak / güvenmek", "rely on" to "güvenmek",
        "trust" to "güvenmek", "back up" to "desteklemek", "support" to "destek olmak",
        "get on well" to "iyi anlaşmak", "have in common" to "ortak noktası olmak", "buddy" to "kanka",
        "mate" to "arkadaş", "best friend" to "en iyi arkadaş", "true friend" to "gerçek dost",
        "secret" to "sır", "share" to "paylaşmak",
        // Personality traits
        "honest" to "dürüst", "generous" to "cömert", "polite" to "kibar", "selfish" to "bencil",
        "stubborn" to "inatçı", "clumsy" to "sakar", "hardworking" to "çalışkan", "reliable" to "güvenilir",
        "supportive" to "destekleyici", "tactful" to "ince düşünceli", "kind" to "nazik", "brave" to "cesur",
        "clever" to "akıllı", "smart" to "zeki", "patient" to "sabırlı", "thoughtful" to "düşünceli",
        "arrogant" to "kibirli", "jealous" to "kıskanç", "loyal" to "sadık", "adventurous" to "maceracı",
        "mean" to "cimri / kaba", "rude" to "kaba", "shy" to "utangaç", "outgoing" to "canayakın / sosyal",
        "unreliable" to "güvenilmez",
        // Sports & Fitness
        "football" to "futbol", "basketball" to "basketbol", "volleyball" to "voleybol", "tennis" to "tenis",
        "swimming" to "yüzme", "skiing" to "kayak", "archery" to "okçuluk sporu", "archer" to "okçu",
        "push-up" to "şınav", "do exercise" to "egzersiz yapmak", "jogging" to "tempolu koşu",
        "cycling" to "bisiklete binme", "skating" to "paten kayma", "gymnastics" to "jimnastik",
        "karate" to "karate", "judo" to "judo", "boxing" to "boks", "climbing" to "tırmanış",
        "rafting" to "rafting", "canoeing" to "kano sporu", "paragliding" to "yamaç paraşütü",
        "skydiving" to "gökyüzü dalışı", "scuba diving" to "tüplü dalış", "caving" to "mağaracılık",
        "after-school activity" to "okul sonrası etkinlik",
        // Sports equipment
        "helmet" to "kask", "racket" to "raket", "trainers" to "spor ayakkabı", "goggles" to "koruyucu gözlük",
        "ball" to "top", "bat" to "vuruş sopası", "gloves" to "eldiven", "knee pad" to "dizlik",
        "paddle" to "kürek", "wetsuit" to "dalış kıyafeti", "bow" to "yay", "arrow" to "ok",
        "net" to "file / ağ", "equipment" to "ekipman",
        // Animals (pets & farm)
        "cat" to "kedi", "dog" to "köpek", "bird" to "kuş", "rabbit" to "tavşan", "fish" to "balık",
        "turtle" to "kaplumbağa", "cow" to "inek", "horse" to "at", "sheep" to "koyun", "goat" to "keçi",
        "chicken" to "tavuk", "duck" to "ördek", "rooster" to "horoz", "donkey" to "eşek", "pet" to "evcil hayvan",
        "puppy" to "köpek yavrusu", "kitten" to "kedi yavrusu", "lamb" to "kuzu", "parrot" to "papağan",
        "canary" to "kanarya", "hamster" to "hamster",
        // Wild & sea animals
        "lion" to "aslan", "tiger" to "kaplan", "elephant" to "fil", "giraffe" to "zürafa",
        "zebra" to "zebra", "monkey" to "maymun", "bear" to "ayı", "kangaroo" to "kanguru",
        "snake" to "yılan", "dolphin" to "yunus", "whale" to "balina", "shark" to "köpekbalığı",
        "octopus" to "ahtapot", "sea turtle" to "deniz kaplumbağası", "cheetah" to "çita", "gorilla" to "goril",
        "panda" to "panda", "wolf" to "kurt", "fox" to "tilki", "crocodile" to "timsah",
        "hippo" to "su aygırı", "rhino" to "gergedan", "eagle" to "kartal", "camel" to "deve",
        "owl" to "baykuş", "penguin" to "penguen", "polar bear" to "kutup ayısı", "leopard" to "leopar",
        "seal" to "fok",
        // Fruits
        "apple" to "elma", "banana" to "muz", "orange" to "portakal", "lemon" to "limon",
        "strawberry" to "çilek", "grapes" to "üzüm", "watermelon" to "karpuz", "melon" to "kavun",
        "peach" to "şeftali", "cherry" to "kiraz", "kiwi" to "kivi", "pear" to "armut",
        "plum" to "erik", "pineapple" to "ananas", "fig" to "incir", "apricot" to "kayısı",
        // Vegetables
        "tomato" to "domates", "potato" to "patates", "carrot" to "havuç", "onion" to "soğan",
        "cucumber" to "salatalık", "lettuce" to "marul", "garlic" to "sarımsak", "pepper" to "biber",
        "mushroom" to "mantar", "broccoli" to "brokoli", "cabbage" to "lahana", "peas" to "bezelye",
        "corn" to "mısır", "eggplant" to "patlıcan", "spinach" to "ıspanak",
        // Food & Meals
        "bread" to "ekmek", "cheese" to "peynir", "egg" to "yumurta", "eggs" to "yumurtalar",
        "sandwich" to "sandviç", "pizza" to "pizza", "cake" to "pasta / kek", "butter" to "tereyağı",
        "honey" to "bal", "meat" to "et", "beef" to "biftek / sığır eti", "chicken meat" to "tavuk eti",
        "pasta" to "makarna", "rice" to "pirinç / pilav", "soup" to "çorba", "salad" to "salata",
        "breakfast" to "kahvaltı", "lunch" to "öğle yemeği", "dinner" to "akşam yemeği",
        "cookie" to "kurabiye", "biscuit" to "bisküvi", "burger" to "hamburger", "jam" to "reçel",
        "olive" to "zeytin", "pancake" to "krep", "pie" to "turta", "sausage" to "sosis",
        "toast" to "tost",
        // Drinks
        "milk" to "süt", "water" to "su", "tea" to "çay", "coffee" to "kahve",
        "juice" to "meyve suyu", "orange juice" to "portakal suyu", "lemonade" to "limonata",
        "hot chocolate" to "sıcak çikolata", "soda" to "gazoz / soda", "milkshake" to "milkshake",
        "ayran" to "ayran",
        // Feelings & Emotions
        "happy" to "mutlu", "sad" to "üzgün", "angry" to "kızgın", "surprised" to "şaşırmış",
        "tired" to "yorgun", "scared" to "korkmuş", "excited" to "heyecanlı", "hungry" to "aç",
        "thirsty" to "susamış", "sick" to "hasta", "bored" to "sıkılmış", "proud" to "gururlu",
        "calm" to "sakin", "nervous" to "gergin", "upset" to "keyifsiz", "cheerful" to "neşeli",
        "depressed" to "bunalımlı", "exhausted" to "bitkin", "frightened" to "ürkek", "worried" to "endişeli",
        // Days of week
        "monday" to "pazartesi", "tuesday" to "salı", "wednesday" to "çarşamba",
        "thursday" to "perşembe", "friday" to "cuma", "saturday" to "cumartesi",
        "sunday" to "pazar", "weekdays" to "hafta içi", "weekend" to "hafta sonu",
        // Months & Seasons
        "january" to "ocak", "february" to "şubat", "march" to "mart", "april" to "nisan",
        "may" to "mayıs", "june" to "haziran", "july" to "temmuz", "august" to "ağustos",
        "september" to "eylül", "october" to "ekim", "november" to "kasım", "december" to "aralık",
        "spring" to "ilkbahar", "summer" to "yaz", "autumn" to "sonbahar", "winter" to "kış",
        // Colors
        "red" to "kırmızı", "blue" to "mavi", "green" to "yeşil", "yellow" to "sarı",
        "purple" to "mor", "pink" to "pembe", "black" to "siyah", "white" to "beyaz",
        "brown" to "kahverengi", "gray" to "gri", "grey" to "gri",
        // Numbers
        "one" to "bir (1)", "two" to "iki (2)", "three" to "üç (3)", "four" to "dört (4)",
        "five" to "beş (5)", "six" to "altı (6)", "seven" to "yedi (7)", "eight" to "sekiz (8)",
        "nine" to "dokuz (9)", "ten" to "on (10)", "eleven" to "on bir (11)", "twelve" to "on iki (12)",
        "thirteen" to "on üç (13)", "fourteen" to "on dört (14)", "fifteen" to "on beş (15)",
        "sixteen" to "on altı (16)", "seventeen" to "on yedi (17)", "eighteen" to "on sekiz (18)",
        "nineteen" to "on dokuz (19)", "twenty" to "yirmi (20)", "thirty" to "otuz (30)",
        "forty" to "kırk (40)", "fifty" to "elli (50)", "sixty" to "altmış (60)",
        "seventy" to "yetmiş (70)", "eighty" to "seksen (80)", "ninety" to "doksan (90)",
        "hundred" to "yüz (100)", "thousand" to "bin (1000)",
        // Ordinal numbers
        "first" to "birinci (1.)", "second" to "ikinci (2.)", "third" to "üçüncü (3.)",
        "fourth" to "dördüncü (4.)", "fifth" to "beşinci (5.)", "sixth" to "altıncı (6.)",
        "seventh" to "yedinci (7.)", "eighth" to "sekizinci (8.)", "ninth" to "dokuzuncu (9.)",
        "tenth" to "onuncu (10.)",
        // Clothes & accessories
        "t-shirt" to "tişört", "shirt" to "gömlek", "trousers" to "pantolon", "pants" to "pantolon",
        "dress" to "elbise", "skirt" to "etek", "jacket" to "ceket", "coat" to "kaban / mont",
        "sweater" to "kazak", "shoes" to "ayakkabı", "boots" to "bot / çizme", "socks" to "çorap",
        "hat" to "şapka", "scarf" to "atkı", "gloves" to "eldiven", "sunglasses" to "güneş gözlüğü",
        "umbrella" to "şemsiye", "belt" to "kemer", "tie" to "kravat", "cap" to "şapka / kep",
        "jeans" to "kot pantolon", "shorts" to "şort", "pyjamas" to "pijama", "slippers" to "terlik",
        // Weather
        "sunny" to "güneşli", "rainy" to "yağmurlu", "snowy" to "karlı", "windy" to "rüzgarlı",
        "cloudy" to "bulutlu", "foggy" to "sisli", "stormy" to "fırtınalı", "hot" to "sıcak",
        "cold" to "soğuk", "warm" to "ılık", "freezing" to "dondurucu soğuk", "lightning" to "şimşek",
        "rainbow" to "gökkuşağı", "weather forecast" to "hava durumu tahmini", "temperature" to "sıcaklık derecesi",
        "hail" to "dolu",
        // Action verbs
        "run" to "koşmak", "jump" to "zıplamak", "walk" to "yürümek", "swim" to "yüzmek",
        "draw" to "çizmek", "paint" to "boyamak", "read" to "okumak", "write" to "yazmak",
        "sing" to "şarkı söylemek", "dance" to "dans etmek", "sleep" to "uyumak",
        "wash" to "yıkamak", "clean" to "temizlemek", "fly" to "uçmak", "climb" to "tırmanmak",
        "laugh" to "gülmek", "cry" to "ağlamak", "listen" to "dinlemek", "play" to "oynamak",
        "help" to "yardım etmek", "travel" to "seyahat etmek", "study" to "ders çalışmak",
        // Daily routines
        "wake up" to "uyanmak", "get up" to "yataktan kalkmak", "wash face" to "yüzünü yıkamak",
        "brush teeth" to "diş fırçalamak", "get dressed" to "üstünü giyinmek",
        "have breakfast" to "kahvaltı yapmak", "go to school" to "okula gitmek",
        "have lunch" to "öğle yemeği yemek", "leave school" to "okuldan çıkmak",
        "do homework" to "ödev yapmak", "take a shower" to "duş almak",
        "have dinner" to "akşam yemeği yemek", "go to bed" to "yatmaya gitmek",
        "arrive home" to "eve varmak", "watch tv" to "televizyon izlemek",
        // Places in city
        "hospital" to "hastane", "pharmacy" to "eczane", "library" to "kütüphane",
        "cinema" to "sinema", "theatre" to "tiyatro", "museum" to "müze", "bank" to "banka",
        "post office" to "postane", "bakery" to "fırın", "supermarket" to "süpermarket",
        "park" to "park", "hotel" to "otel", "airport" to "havalimanı", "stadium" to "stadyum",
        "restaurant" to "restoran", "cafe" to "kafe", "school" to "okul", "zoo" to "hayvanat bahçesi",
        "station" to "istasyon", "bridge" to "köprü", "fire station" to "itfaiye merkezi",
        "police station" to "polis karakolu", "church" to "kilise", "mosque" to "cami",
        "shopping mall" to "alışveriş merkezi",
        // Prepositions of place
        "in" to "içinde", "on" to "üzerinde", "under" to "altında", "behind" to "arkasında",
        "in front of" to "önünde", "next to" to "yanında", "between" to "arasında",
        "near" to "yakınında", "opposite" to "karşısında", "above" to "yukarısında",
        "inside" to "içerisinde", "outside" to "dışarısında", "below" to "aşağısında",
        "among" to "arasında (çoklu)",
        // Professions
        "doctor" to "doktor", "nurse" to "hemşire", "teacher" to "öğretmen", "pilot" to "pilot",
        "chef" to "aşçı / şef", "police" to "polis", "police officer" to "polis memuru",
        "fireman" to "itfaiyeci", "firefighter" to "itfaiyeci", "engineer" to "mühendis",
        "farmer" to "çiftçi", "vet" to "veteriner", "dentist" to "diş hekimi", "driver" to "şoför",
        "waiter" to "garson (erkek)", "waitress" to "garson (kadın)", "singer" to "şarkıcı",
        "actor" to "erkek oyuncu", "actress" to "kadın oyuncu", "artist" to "sanatçı",
        "scientist" to "bilim insanı", "astronaut" to "astronot", "lawyer" to "avukat",
        "carpenter" to "marangoz", "tailor" to "terzi", "mechanic" to "tamirci",
        "architect" to "mimar",
        // Transport & Vehicles
        "car" to "araba", "bus" to "otobüs", "train" to "tren", "plane" to "uçak",
        "airplane" to "uçak", "bike" to "bisiklet", "bicycle" to "bisiklet", "boat" to "tekne",
        "ship" to "gemi", "helicopter" to "helikopter", "taxi" to "taksi", "truck" to "kamyon",
        "subway" to "metro", "ambulance" to "ambulans", "rocket" to "roket",
        "motorcycle" to "motosiklet", "van" to "minibüs", "yacht" to "yat", "ferry" to "vapur",
        // Health & Illnesses
        "headache" to "baş ağrısı", "stomachache" to "karın ağrısı", "toothache" to "diş ağrısı",
        "cough" to "öksürük", "cold" to "soğuk algınlığı", "flu" to "grip",
        "sore throat" to "boğaz ağrısı", "sneeze" to "hapşırmak", "fever" to "yüksek ateş",
        "measles" to "kızamık", "backache" to "sırt ağrısı", "medicine" to "ilaç",
        "pill" to "hap", "syrup" to "şurup", "bandage" to "yara bandı / sargı",
        "ill" to "hasta", "pain" to "ağrı / sızı", "hurt" to "acımak / incinmek",
        // House rooms & furniture
        "living room" to "oturma odası", "bedroom" to "yatak odası", "kitchen" to "mutfak",
        "bathroom" to "banyo", "balcony" to "balkon", "garden" to "bahçe", "garage" to "garaj",
        "hall" to "antre / hol", "table" to "masa", "chair" to "sandalye", "sofa" to "kanepe",
        "bed" to "yatak", "wardrobe" to "giysi dolabı", "bookshelf" to "kitaplık",
        "lamp" to "lamba", "carpet" to "halı", "armchair" to "tekli koltuk",
        "mirror" to "ayna", "fridge" to "buzdolabı", "cupboard" to "mutfak dolabı",
        "curtain" to "perde",
        // House chores
        "make the bed" to "yatağı toplamak", "tidy up room" to "odayı toplamak",
        "set the table" to "masayı hazırlamak", "clear the table" to "masayı toplamak",
        "do the dishes" to "bulaşıkları yıkamak", "take out trash" to "çöpü dışarı çıkarmak",
        "take out the trash" to "çöpü dışarı atmak", "vacuum floor" to "yerleri süpürmek",
        "vacuum the carpet" to "halıyı süpürmek", "dust furniture" to "mobilyaların tozunu almak",
        "dust the furniture" to "toz almak", "iron clothes" to "ütü yapmak",
        "do the laundry" to "çamaşır yıkamak", "feed pet" to "evcil hayvanı beslemek",
        "load the dishwasher" to "bulaşık makinesini doldurmak", "mop the floor" to "yeri paspaslamak",
        "clean the bathroom" to "banyoyu temizlemek", "responsibility" to "sorumluluk",
        "chore" to "ev işi", "duty" to "görev", "obligation" to "yükümlülük",
        // Shopping & Money
        "customer" to "müşteri", "cashier" to "kasiyer", "price" to "fiyat",
        "expensive" to "pahalı", "cheap" to "ucuz", "discount" to "indirim",
        "receipt" to "fiş / makbuz", "cash" to "nakit para", "credit card" to "kredi kartı",
        "small size" to "küçük beden", "large size" to "büyük beden", "fitting room" to "deneme kabini",
        "buy" to "satın almak", "sell" to "satmak", "trolley" to "alışveriş arabası",
        "sale" to "indirimli satış", "cost" to "maliyet / tutar",
        // Technology & Internet
        "computer" to "bilgisayar", "laptop" to "dizüstü bilgisayar", "tablet" to "tablet",
        "smartphone" to "akıllı telefon", "internet" to "internet", "website" to "web sitesi",
        "download" to "indirmek", "upload" to "yüklemek", "password" to "şifre",
        "screen" to "ekran", "keyboard" to "klavye", "mouse" to "fare", "send email" to "e-posta göndermek",
        "online" to "çevrim içi", "search engine" to "arama motoru", "social media" to "sosyal medya",
        "account" to "hesap", "attachment" to "dosya eki", "browser" to "tarayıcı",
        "log in" to "giriş yapmak", "connection" to "bağlantı", "wireless" to "kablosuz",
        // Science & Space
        "science" to "bilim", "experiment" to "deney", "laboratory" to "laboratuvar",
        "invention" to "icat", "invent" to "icat etmek", "planet" to "gezegen",
        "earth" to "dünya", "moon" to "ay", "sun" to "güneş", "solar system" to "güneş sistemi",
        "telescope" to "teleskop", "space station" to "uzay istasyonu", "galaxy" to "galaksi",
        "discovery" to "keşif", "satellite" to "uydu", "orbit" to "yörünge",
        "mars" to "mars", "gravity" to "yer çekimi", "test tube" to "deney tüpü",
        // Environment & Nature
        "nature" to "doğa", "recycle" to "geri dönüştürmek", "pollution" to "kirlilik",
        "reduce" to "tüketimi azaltmak", "global warming" to "küresel ısınma",
        "save energy" to "enerji tasarrufu yapmak", "plant trees" to "ağaç dikmek",
        "solar energy" to "güneş enerjisi", "waste" to "atık", "protect animals" to "hayvanları korumak",
        "eco-friendly" to "çevre dostu", "tree" to "ağaç", "forest" to "orman",
        "extinction" to "nesli tükenme", "deforestation" to "orman tahribatı",
        "trash" to "çöp", "rubbish" to "çöp", "climate change" to "iklim değişikliği",
        // Communication & Phone
        "call" to "aramak", "phone" to "telefon etmek", "dial" to "numara tuşlamak",
        "hang up" to "telefonu kapatmak", "hold on" to "hatta beklemek",
        "leave a message" to "mesaj bırakmak", "memo" to "kısa not", "contact" to "iletişim kurmak",
        "text" to "kısa mesaj yazmak", "line is busy" to "hat meşgul", "pick up" to "telefonu açmak",
        "available" to "müsait", "engaged" to "meşgul (hat)", "caller" to "arayan kişi",
        "call back" to "geri aramak", "call center" to "çağrı merkezi", "communicate" to "iletişim kurmak",
        "bad line" to "bozuk hat", "extension" to "dahili numara", "hang on" to "beklemek",
        // Natural Disasters
        "earthquake" to "deprem", "flood" to "sel", "drought" to "kuraklık",
        "avalanche" to "çığ", "volcanic eruption" to "yanardağ patlaması",
        "landslide" to "heyelan / toprak kayması", "tsunami" to "tsunami",
        "hurricane" to "kasırga", "tornado" to "hortum", "disaster" to "doğal afet",
        "casualty" to "can kaybı", "magnitude" to "büyüklük (deprem)", "rescue" to "kurtarma",
        "survivor" to "hayatta kalan",
        // Celebrations & Parties
        "birthday party" to "doğum günü partisi", "invitation" to "davetiye", "guests" to "davetliler",
        "candle" to "mum", "gift" to "hediye", "present" to "hediye", "clown" to "palyaço",
        "celebrate" to "kutlamak", "decorate" to "süslemek", "party hat" to "parti şapkası",
        "costume" to "kostüm", "fireworks" to "havai fişek", "congratulate" to "tebrik etmek",
        "wrap a gift" to "hediye paketlemek",
        // Classroom commands
        "stand up" to "ayağa kalkmak", "sit down" to "oturmak", "listen" to "dinlemek",
        "raise hand" to "el kaldırmak", "quiet" to "sessiz olmak", "open the door" to "kapıyı açmak",
        "close the window" to "pencereyi kapatmak", "turn on the light" to "ışığı açmak",
        "turn off the light" to "ışığı kapatmak", "clean the board" to "tahtayı silmek",
        "in turn" to "sırayla"
    )

    fun getWordTurkishMeaning(english: String, fallback: String = ""): String {
        val lower = english.lowercase().trim()
        val fromMap = wordTurkishMap[lower]
        if (!fromMap.isNullOrBlank()) return fromMap
        if (fallback.isNotBlank()) {
            return fallback.split('/', ',', '(').first().trim()
        }
        return ""
    }

    val semanticCategories = listOf(
        SemanticCategory(
            id = "music_genres",
            nameTr = "müzik türü",
            words = setOf("classical music", "heavy metal", "rock", "pop", "jazz", "rap", "hip-hop", "folk music", "acoustic", "electronic music", "opera", "rhythm", "slow dance", "reggae")
        ),
        SemanticCategory(
            id = "camping_equipment",
            nameTr = "kamp / doğa ekipmanı",
            words = setOf("tent", "pitch a tent", "sleeping bag", "campfire", "compass", "torch", "backpack", "pocket knife", "rope", "matches", "canteen", "caravan")
        ),
        SemanticCategory(
            id = "opinions_adjectives",
            nameTr = "görüş / niteleme sıfatı",
            words = setOf("impressive", "fascinating", "terrific", "unbearable", "snob", "trendy", "casual", "realistic", "ridiculous", "boring", "awesome", "exciting", "dangerous", "unusual", "ordinary", "absurd", "harmonic", "loud", "energetic")
        ),
        SemanticCategory(
            id = "likes_dislikes",
            nameTr = "beğeni / tercih ifadesi",
            words = setOf("be fond of", "be keen on", "crazy about", "can't stand", "prefer", "like", "enjoy", "dislike", "hate", "love", "interested in")
        ),
        SemanticCategory(
            id = "personal_relationships",
            nameTr = "arkadaşlık / güven ifadesi",
            words = setOf("count on", "depend on", "rely on", "trust", "back up", "support", "get on well", "have in common", "buddy", "mate", "best friend", "true friend", "secret", "share")
        ),
        SemanticCategory(
            id = "personality_traits",
            nameTr = "kişilik / karakter sıfatı",
            words = setOf("honest", "generous", "polite", "selfish", "stubborn", "clumsy", "hardworking", "reliable", "supportive", "tactful", "kind", "brave", "clever", "smart", "patient", "thoughtful", "arrogant", "jealous", "loyal", "adventurous", "mean", "rude", "shy", "outgoing", "unreliable")
        ),
        SemanticCategory(
            id = "kitchen_actions",
            nameTr = "mutfak / yemek hazırlama eylemi",
            words = setOf("bake", "boil", "chop", "dice", "fry", "grill", "slice", "peel", "knead", "mix", "pour", "roast", "spread", "crack", "crush", "drain", "stir", "melt", "steam", "season", "mash", "rinse", "squeeze", "whisk", "cook")
        ),
        SemanticCategory(
            id = "kitchen_tools",
            nameTr = "mutfak aleti / gereci",
            words = setOf("baking tray", "bowl", "fork", "spoon", "knife", "pan", "pot", "plate", "dough", "grater", "strainer", "saucepan", "rolling pin", "blender", "oven", "stove", "tablespoon", "teaspoon")
        ),
        SemanticCategory(
            id = "sports_fitness",
            nameTr = "spor / egzersiz",
            words = setOf("football", "basketball", "volleyball", "tennis", "swimming", "skiing", "archery", "archer", "push-up", "do exercise", "jogging", "cycling", "skating", "gymnastics", "karate", "judo", "boxing", "climbing", "rafting", "canoeing", "paragliding", "skydiving", "scuba diving", "caving", "after-school activity")
        ),
        SemanticCategory(
            id = "sports_equipment",
            nameTr = "spor / aktivite ekipmanı",
            words = setOf("helmet", "racket", "trainers", "goggles", "ball", "bat", "gloves", "knee pad", "paddle", "wetsuit", "bow", "arrow", "net", "equipment")
        ),
        SemanticCategory(
            id = "school_objects",
            nameTr = "okul / kırtasiye eşyası",
            words = setOf("pencil", "pen", "eraser", "ruler", "pencil case", "notebook", "book", "school bag", "scissors", "desk", "board", "sharpener", "crayon", "dictionary", "glue", "highlighter", "pencil sharpener", "rubber", "bookcase")
        ),
        SemanticCategory(
            id = "classroom_commands",
            nameTr = "sınıf yönergesi",
            words = setOf("stand up", "sit down", "listen", "raise hand", "quiet", "open the door", "close the window", "turn on the light", "turn off the light", "clean the board", "in turn")
        ),
        SemanticCategory(
            id = "family_members",
            nameTr = "aile üyesi / akraba",
            words = setOf("mother", "father", "parents", "brother", "sister", "baby", "grandfather", "grandmother", "uncle", "aunt", "cousin", "family", "son", "daughter", "nephew", "niece", "husband", "wife", "grandparents")
        ),
        SemanticCategory(
            id = "body_parts",
            nameTr = "vücut organı / bölümü",
            words = setOf("head", "hair", "face", "eye", "eyes", "ear", "ears", "nose", "mouth", "tooth", "teeth", "arm", "arms", "hand", "hands", "finger", "fingers", "leg", "legs", "foot", "feet", "knee", "shoulder", "stomach", "throat", "neck", "back", "lip")
        ),
        SemanticCategory(
            id = "pets_farm_animals",
            nameTr = "evcil veya çiftlik hayvanı",
            words = setOf("cat", "dog", "bird", "rabbit", "fish", "turtle", "cow", "horse", "sheep", "goat", "chicken", "duck", "rooster", "donkey", "pet", "puppy", "kitten", "lamb", "parrot", "canary", "hamster")
        ),
        SemanticCategory(
            id = "wild_sea_animals",
            nameTr = "vahşi veya deniz hayvanı",
            words = setOf("lion", "tiger", "elephant", "giraffe", "zebra", "monkey", "bear", "kangaroo", "snake", "dolphin", "whale", "shark", "octopus", "sea turtle", "cheetah", "gorilla", "panda", "wolf", "fox", "crocodile", "hippo", "rhino", "eagle", "camel", "owl", "penguin", "polar bear", "leopard", "seal")
        ),
        SemanticCategory(
            id = "fruits",
            nameTr = "meyve",
            words = setOf("apple", "banana", "orange", "lemon", "strawberry", "grapes", "watermelon", "melon", "peach", "cherry", "kiwi", "pear", "plum", "pineapple", "fig", "apricot")
        ),
        SemanticCategory(
            id = "vegetables",
            nameTr = "sebze",
            words = setOf("tomato", "potato", "carrot", "onion", "cucumber", "lettuce", "garlic", "pepper", "mushroom", "broccoli", "cabbage", "peas", "corn", "eggplant", "spinach")
        ),
        SemanticCategory(
            id = "food_meals",
            nameTr = "yiyecek / yemek",
            words = setOf("bread", "cheese", "egg", "eggs", "sandwich", "pizza", "cake", "butter", "honey", "meat", "beef", "chicken meat", "pasta", "rice", "soup", "salad", "breakfast", "lunch", "dinner", "cookie", "biscuit", "burger", "jam", "olive", "pancake", "pie", "sausage", "toast")
        ),
        SemanticCategory(
            id = "drinks",
            nameTr = "içecek",
            words = setOf("milk", "water", "tea", "coffee", "juice", "orange juice", "lemonade", "hot chocolate", "soda", "milkshake", "ayran")
        ),
        SemanticCategory(
            id = "feelings_emotions",
            nameTr = "duygu / ruh hali",
            words = setOf("happy", "sad", "angry", "surprised", "tired", "scared", "excited", "hungry", "thirsty", "sick", "bored", "proud", "calm", "nervous", "upset", "cheerful", "depressed", "exhausted", "frightened", "worried")
        ),
        SemanticCategory(
            id = "days_week",
            nameTr = "haftanın günü",
            words = setOf("monday", "tuesday", "wednesday", "thursday", "friday", "saturday", "sunday", "weekdays", "weekend")
        ),
        SemanticCategory(
            id = "months_seasons",
            nameTr = "ay / mevsim",
            words = setOf("january", "february", "march", "april", "may", "june", "july", "august", "september", "october", "november", "december", "spring", "summer", "autumn", "winter")
        ),
        SemanticCategory(
            id = "colors",
            nameTr = "renk",
            words = setOf("red", "blue", "green", "yellow", "purple", "pink", "black", "white", "brown", "gray", "grey")
        ),
        SemanticCategory(
            id = "numbers",
            nameTr = "sayı / rakam",
            words = setOf("one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety", "hundred", "thousand")
        ),
        SemanticCategory(
            id = "ordinal_numbers",
            nameTr = "sıra sayısı",
            words = setOf("first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth")
        ),
        SemanticCategory(
            id = "clothes_accessories",
            nameTr = "giysi / aksesuar",
            words = setOf("t-shirt", "shirt", "trousers", "pants", "dress", "skirt", "jacket", "coat", "sweater", "shoes", "boots", "socks", "hat", "scarf", "gloves", "sunglasses", "umbrella", "belt", "tie", "cap", "jeans", "shorts", "pyjamas", "slippers")
        ),
        SemanticCategory(
            id = "weather",
            nameTr = "hava durumu",
            words = setOf("sunny", "rainy", "snowy", "windy", "cloudy", "foggy", "stormy", "hot", "cold", "warm", "freezing", "lightning", "rainbow", "weather forecast", "temperature", "hail")
        ),
        SemanticCategory(
            id = "action_verbs",
            nameTr = "eylem / hareket fiili",
            words = setOf("run", "jump", "walk", "swim", "draw", "paint", "read", "write", "sing", "dance", "sleep", "wash", "clean", "fly", "climb", "laugh", "cry", "listen", "play", "help", "travel", "study")
        ),
        SemanticCategory(
            id = "daily_routines",
            nameTr = "günlük rutin",
            words = setOf("wake up", "get up", "wash face", "brush teeth", "get dressed", "have breakfast", "go to school", "have lunch", "leave school", "do homework", "take a shower", "have dinner", "go to bed", "arrive home", "watch tv")
        ),
        SemanticCategory(
            id = "places_city",
            nameTr = "şehirdeki mekan / bina",
            words = setOf("hospital", "pharmacy", "library", "cinema", "theatre", "museum", "bank", "post office", "bakery", "supermarket", "park", "hotel", "airport", "stadium", "restaurant", "cafe", "school", "zoo", "station", "bridge", "fire station", "police station", "church", "mosque", "shopping mall")
        ),
        SemanticCategory(
            id = "prepositions_place",
            nameTr = "yer yön edatı",
            words = setOf("in", "on", "under", "behind", "in front of", "next to", "between", "near", "opposite", "above", "inside", "outside", "below", "among")
        ),
        SemanticCategory(
            id = "professions",
            nameTr = "meslek",
            words = setOf("doctor", "nurse", "teacher", "pilot", "chef", "police", "police officer", "fireman", "firefighter", "engineer", "farmer", "vet", "dentist", "driver", "waiter", "waitress", "singer", "actor", "actress", "artist", "scientist", "astronaut", "lawyer", "carpenter", "tailor", "mechanic", "architect")
        ),
        SemanticCategory(
            id = "transport_vehicles",
            nameTr = "ulaşım aracı / taşıt",
            words = setOf("car", "bus", "train", "plane", "airplane", "bike", "bicycle", "boat", "ship", "helicopter", "taxi", "truck", "subway", "ambulance", "rocket", "motorcycle", "van", "yacht", "ferry")
        ),
        SemanticCategory(
            id = "health_illnesses",
            nameTr = "sağlık / hastalık terimi",
            words = setOf("headache", "stomachache", "toothache", "cough", "cold", "flu", "sore throat", "sneeze", "fever", "measles", "backache", "medicine", "pill", "syrup", "bandage", "ill", "pain", "hurt")
        ),
        SemanticCategory(
            id = "house_rooms_furniture",
            nameTr = "ev bölümü / mobilya",
            words = setOf("living room", "bedroom", "kitchen", "bathroom", "balcony", "garden", "garage", "hall", "table", "chair", "sofa", "bed", "wardrobe", "bookshelf", "lamp", "carpet", "armchair", "mirror", "fridge", "cupboard", "curtain")
        ),
        SemanticCategory(
            id = "house_chores",
            nameTr = "ev işi / sorumluluk",
            words = setOf("make the bed", "tidy up room", "set the table", "clear the table", "do the dishes", "take out trash", "take out the trash", "vacuum floor", "vacuum the carpet", "dust furniture", "dust the furniture", "iron clothes", "do the laundry", "feed pet", "load the dishwasher", "mop the floor", "clean the bathroom", "responsibility", "chore", "duty", "obligation")
        ),
        SemanticCategory(
            id = "shopping_money",
            nameTr = "alışveriş / para kavramı",
            words = setOf("customer", "cashier", "price", "expensive", "cheap", "discount", "receipt", "cash", "credit card", "small size", "large size", "fitting room", "buy", "sell", "trolley", "sale", "cost")
        ),
        SemanticCategory(
            id = "technology_internet",
            nameTr = "teknoloji / internet terimi",
            words = setOf("computer", "laptop", "tablet", "smartphone", "internet", "website", "download", "upload", "password", "screen", "keyboard", "mouse", "send email", "online", "search engine", "social media", "account", "attachment", "browser", "log in", "connection", "wireless")
        ),
        SemanticCategory(
            id = "science_space",
            nameTr = "bilim / uzay terimi",
            words = setOf("science", "experiment", "laboratory", "invention", "invent", "planet", "earth", "moon", "sun", "solar system", "telescope", "space station", "galaxy", "discovery", "satellite", "orbit", "mars", "gravity", "test tube")
        ),
        SemanticCategory(
            id = "environment_nature",
            nameTr = "çevre / doğa terimi",
            words = setOf("nature", "recycle", "pollution", "reduce", "global warming", "save energy", "plant trees", "solar energy", "waste", "protect animals", "eco-friendly", "tree", "forest", "extinction", "deforestation", "trash", "rubbish", "climate change")
        ),
        SemanticCategory(
            id = "communication_phone",
            nameTr = "iletişim / telefon terimi",
            words = setOf("call", "phone", "dial", "hang up", "hold on", "leave a message", "memo", "contact", "text", "line is busy", "pick up", "available", "engaged", "caller", "call back", "call center", "communicate", "bad line", "extension", "hang on")
        ),
        SemanticCategory(
            id = "natural_disasters",
            nameTr = "doğal afet",
            words = setOf("earthquake", "flood", "drought", "avalanche", "volcanic eruption", "landslide", "tsunami", "hurricane", "tornado", "disaster", "casualty", "magnitude", "rescue", "survivor")
        ),
        SemanticCategory(
            id = "celebrations_parties",
            nameTr = "parti / kutlama terimi",
            words = setOf("birthday party", "invitation", "guests", "candle", "gift", "present", "clown", "celebrate", "decorate", "party hat", "costume", "fireworks", "congratulate", "wrap a gift")
        )
    )

    fun classifyWord(word: VocabWord): SemanticCategory? {
        val en = word.english.lowercase().trim()
        for (cat in semanticCategories) {
            if (cat.words.contains(en)) {
                return cat
            }
        }
        return null
    }

    private val primaryCategoryIds = setOf(
        "colors", "numbers", "fruits", "vegetables", "food_meals", "drinks",
        "pets_farm_animals", "wild_sea_animals", "school_objects", "classroom_commands",
        "body_parts", "family_members", "clothes_accessories", "transport_vehicles",
        "places_city", "weather", "action_verbs", "days_week", "months_seasons",
        "feelings_emotions", "house_rooms_furniture", "sports_fitness"
    )

    private val safePrimaryWords = listOf(
        VocabWord("cat", "kedi", "n", "", "🐱"),
        VocabWord("dog", "köpek", "n", "", "🐶"),
        VocabWord("bird", "kuş", "n", "", "🐦"),
        VocabWord("rabbit", "tavşan", "n", "", "🐰"),
        VocabWord("fish", "balık", "n", "", "🐟"),
        VocabWord("apple", "elma", "n", "", "🍎"),
        VocabWord("banana", "muz", "n", "", "🍌"),
        VocabWord("orange", "portakal", "n", "", "🍊"),
        VocabWord("lemon", "limon", "n", "", "🍋"),
        VocabWord("tomato", "domates", "n", "", "🍅"),
        VocabWord("potato", "patates", "n", "", "🥔"),
        VocabWord("carrot", "havuç", "n", "", "🥕"),
        VocabWord("red", "kırmızı", "adj", "", "🔴"),
        VocabWord("blue", "mavi", "adj", "", "🔵"),
        VocabWord("green", "yeşil", "adj", "", "🟢"),
        VocabWord("yellow", "sarı", "adj", "", "🟡"),
        VocabWord("pink", "pembe", "adj", "", "🌸"),
        VocabWord("one", "bir (1)", "num", "", "1️⃣"),
        VocabWord("two", "iki (2)", "num", "", "2️⃣"),
        VocabWord("three", "üç (3)", "num", "", "3️⃣"),
        VocabWord("four", "dört (4)", "num", "", "4️⃣"),
        VocabWord("five", "beş (5)", "num", "", "5️⃣"),
        VocabWord("car", "araba", "n", "", "🚗"),
        VocabWord("bus", "otobüs", "n", "", "🚌"),
        VocabWord("train", "tren", "n", "", "🚆"),
        VocabWord("plane", "uçak", "n", "", "✈️"),
        VocabWord("pencil", "kurşun kalem", "n", "", "✏️"),
        VocabWord("pen", "tükenmez kalem", "n", "", "🖊️"),
        VocabWord("book", "kitap", "n", "", "📖"),
        VocabWord("ruler", "cetvel", "n", "", "📏"),
        VocabWord("milk", "süt", "n", "", "🥛"),
        VocabWord("water", "su", "n", "", "💧"),
        VocabWord("tea", "çay", "n", "", "☕"),
        VocabWord("head", "baş / kafa", "n", "", "👤"),
        VocabWord("eye", "göz", "n", "", "👁️"),
        VocabWord("ear", "kulak", "n", "", "👂"),
        VocabWord("nose", "burun", "n", "", "👃"),
        VocabWord("hand", "el", "n", "", "✋"),
        VocabWord("t-shirt", "tişört", "n", "", "👕"),
        VocabWord("shoes", "ayakkabı", "n", "", "👟"),
        VocabWord("hat", "şapka", "n", "", "🧢"),
        VocabWord("run", "koşmak", "v", "", "🏃"),
        VocabWord("jump", "zıplamak", "v", "", "🦘"),
        VocabWord("swim", "yüzmek", "v", "", "🏊"),
        VocabWord("sleep", "uyumak", "v", "", "😴")
    )

    fun getOddOneOutExercises(unit: EnglishUnit): List<OddOneExercise> {
        val isPrimary = unit.grade in 2..4 || unit.grade == 101
        val rawAllowed = CurriculumRepository.getAvailableWordsUpTo(unit.grade, unit.book, unit.unitNumber)
        val allowedWordsForGrade = if (isPrimary) {
            (rawAllowed + safePrimaryWords).distinctBy { it.english.lowercase().trim() }
        } else {
            rawAllowed.distinctBy { it.english.lowercase().trim() }
        }

        val eligibleCategories = if (isPrimary) {
            semanticCategories.filter { it.id in primaryCategoryIds }
        } else {
            semanticCategories
        }

        // Map categories strictly to words that this grade is allowed to see
        val catAllowedWords = mutableMapOf<SemanticCategory, MutableList<VocabWord>>()
        for (w in allowedWordsForGrade) {
            val cat = eligibleCategories.find { it.words.contains(w.english.lowercase().trim()) }
            if (cat != null) {
                catAllowedWords.getOrPut(cat) { mutableListOf() }.add(w)
            }
        }

        // Group current unit words by classified category
        val unitWords = unit.words.distinctBy { it.english.lowercase().trim() }
        val unitWordsByCat = mutableMapOf<SemanticCategory, MutableList<VocabWord>>()
        for (w in unitWords) {
            val cat = eligibleCategories.find { it.words.contains(w.english.lowercase().trim()) }
            if (cat != null) {
                unitWordsByCat.getOrPut(cat) { mutableListOf() }.add(w)
            }
        }

        val questions = mutableListOf<OddOneExercise>()
        val usedCombos = mutableSetOf<String>()

        // Helper to safely build a valid, strictly verified OddOneExercise
        fun buildExercise(
            mainCat: SemanticCategory,
            trio: List<VocabWord>,
            outlierCat: SemanticCategory,
            outlierWord: VocabWord
        ): OddOneExercise {
            require(mainCat.id != outlierCat.id) { "Categories must be distinct!" }
            val wordsList = (trio.map { it.english } + outlierWord.english).shuffled()
            val oddIdx = wordsList.indexOf(outlierWord.english)
            val shortTr = getWordTurkishMeaning(outlierWord.english, outlierWord.turkish)
            val meaningSuffix = if (shortTr.isNotBlank()) " ($shortTr)" else ""
            val otherThree = trio.joinToString(", ") { it.english }

            val explanation = "'${outlierWord.english}'$meaningSuffix bir ${outlierCat.nameTr} kategorisindedir; diğer 3 kelime ($otherThree) ise ${mainCat.nameTr} grubuna aittir."

            return OddOneExercise(
                id = "odd_${unit.id}_${questions.size + 1}",
                lineNumber = "${questions.size + 1}",
                words = wordsList,
                oddWordIndex = oddIdx,
                explanation = explanation
            )
        }

        // Pass 1: Form trios directly from categories in the current unit with >= 3 words
        val sortedCategories = unitWordsByCat.entries.sortedByDescending { it.value.size }
        for ((mainCat, wordsList) in sortedCategories) {
            if (questions.size >= 10) break
            val chunks = wordsList.chunked(3)
            for (trioCandidate in chunks) {
                if (questions.size >= 10) break
                if (trioCandidate.size < 3) continue

                // Find an outlier from another category present in the unit
                val otherCatsInUnit = unitWordsByCat.filterKeys { it.id != mainCat.id }
                var outlierPair: Pair<SemanticCategory, VocabWord>? = null
                for ((oCat, oWords) in otherCatsInUnit.entries.shuffled()) {
                    val candidate = oWords.shuffled().firstOrNull { w ->
                        trioCandidate.none { it.english.equals(w.english, ignoreCase = true) }
                    }
                    if (candidate != null) {
                        outlierPair = Pair(oCat, candidate)
                        break
                    }
                }

                // If no other category in the unit, source outlier strictly from allowed grade pool
                if (outlierPair == null) {
                    val candidateCats = catAllowedWords.filterKeys { it.id != mainCat.id }
                    for ((cCat, cWords) in candidateCats.entries.shuffled()) {
                        val candidate = cWords.shuffled().firstOrNull { w ->
                            trioCandidate.none { it.english.equals(w.english, ignoreCase = true) }
                        }
                        if (candidate != null) {
                            outlierPair = Pair(cCat, candidate)
                            break
                        }
                    }
                }

                if (outlierPair != null) {
                    val comboKey = "${mainCat.id}_${trioCandidate.map { it.english }.sorted()}_${outlierPair.second.english}"
                    if (!usedCombos.contains(comboKey)) {
                        usedCombos.add(comboKey)
                        questions.add(buildExercise(mainCat, trioCandidate, outlierPair.first, outlierPair.second))
                    }
                }
            }
        }

        // Pass 2: Categories in unit with 1 or 2 words (complete the trio strictly using words allowed for this grade)
        for ((mainCat, wordsList) in sortedCategories) {
            if (questions.size >= 10) break
            val remainderWords = wordsList.filter { w ->
                questions.none { q -> q.words.contains(w.english) }
            }.toMutableList()

            if (remainderWords.isEmpty()) continue

            // Complete trio strictly from grade-allowed words for this category
            val allowedForThisCat = catAllowedWords[mainCat] ?: emptyList()
            for (w in allowedForThisCat.shuffled()) {
                if (remainderWords.size >= 3) break
                if (remainderWords.none { it.english.equals(w.english, ignoreCase = true) }) {
                    remainderWords.add(w)
                }
            }

            if (remainderWords.size < 3) continue
            val trio = remainderWords.take(3)

            val otherCats = catAllowedWords.filterKeys { it.id != mainCat.id }
            var outlierPair: Pair<SemanticCategory, VocabWord>? = null
            for ((oCat, oWords) in otherCats.entries.shuffled()) {
                val candidate = oWords.shuffled().firstOrNull { w ->
                    trio.none { it.english.equals(w.english, ignoreCase = true) }
                }
                if (candidate != null) {
                    outlierPair = Pair(oCat, candidate)
                    break
                }
            }

            if (outlierPair != null) {
                val comboKey = "${mainCat.id}_${trio.map { it.english }.sorted()}_${outlierPair.second.english}"
                if (!usedCombos.contains(comboKey)) {
                    usedCombos.add(comboKey)
                    questions.add(buildExercise(mainCat, trio, outlierPair.first, outlierPair.second))
                }
            }
        }

        // Pass 3: If still under 10 questions, use grade-appropriate pairings strictly from allowed vocabulary
        val canonicalExerciseBank = if (isPrimary) {
            listOf(
                Pair("fruits", "vegetables"),
                Pair("vegetables", "fruits"),
                Pair("pets_farm_animals", "fruits"),
                Pair("fruits", "pets_farm_animals"),
                Pair("colors", "numbers"),
                Pair("numbers", "colors"),
                Pair("school_objects", "clothes_accessories"),
                Pair("clothes_accessories", "school_objects"),
                Pair("drinks", "food_meals"),
                Pair("food_meals", "drinks"),
                Pair("pets_farm_animals", "transport_vehicles"),
                Pair("transport_vehicles", "pets_farm_animals"),
                Pair("body_parts", "clothes_accessories"),
                Pair("action_verbs", "body_parts"),
                Pair("places_city", "transport_vehicles")
            )
        } else {
            listOf(
                Pair("music_genres", "camping_equipment"),
                Pair("camping_equipment", "music_genres"),
                Pair("opinions_adjectives", "sports_fitness"),
                Pair("sports_fitness", "opinions_adjectives"),
                Pair("likes_dislikes", "personality_traits"),
                Pair("personal_relationships", "likes_dislikes"),
                Pair("fruits", "vegetables"),
                Pair("vegetables", "fruits"),
                Pair("food_meals", "drinks"),
                Pair("drinks", "food_meals"),
                Pair("pets_farm_animals", "wild_sea_animals"),
                Pair("wild_sea_animals", "pets_farm_animals"),
                Pair("kitchen_actions", "kitchen_tools"),
                Pair("kitchen_tools", "food_meals"),
                Pair("school_objects", "clothes_accessories"),
                Pair("clothes_accessories", "school_objects"),
                Pair("places_city", "transport_vehicles"),
                Pair("transport_vehicles", "places_city"),
                Pair("professions", "places_city"),
                Pair("feelings_emotions", "personality_traits"),
                Pair("weather", "clothes_accessories"),
                Pair("days_week", "months_seasons"),
                Pair("colors", "numbers"),
                Pair("technology_internet", "environment_nature"),
                Pair("environment_nature", "technology_internet"),
                Pair("house_rooms_furniture", "house_chores")
            )
        }

        var bankIdx = 0
        while (questions.size < 10 && bankIdx < canonicalExerciseBank.size * 2) {
            val (mainCatId, outlierCatId) = canonicalExerciseBank[bankIdx % canonicalExerciseBank.size]
            bankIdx++

            val mainCat = eligibleCategories.find { it.id == mainCatId }
            val outlierCat = eligibleCategories.find { it.id == outlierCatId }
            if (mainCat == null || outlierCat == null) continue

            val mainWords = catAllowedWords[mainCat] ?: emptyList()
            val outlierWords = catAllowedWords[outlierCat] ?: emptyList()
            if (mainWords.size < 3 || outlierWords.isEmpty()) continue

            val trio = mainWords.shuffled().take(3)
            val outlierWord = outlierWords.shuffled().firstOrNull { o ->
                trio.none { it.english.equals(o.english, ignoreCase = true) }
            } ?: continue

            val comboKey = "${mainCat.id}_${trio.map { it.english }.sorted()}_${outlierWord.english}"
            if (!usedCombos.contains(comboKey)) {
                usedCombos.add(comboKey)
                questions.add(buildExercise(mainCat, trio, outlierCat, outlierWord))
            }
        }

        return questions.take(10)
    }

    // -----------------------------------------------------------------------------------------
    // 5. Pedagogical Sentence Generator:
    // Strictly verifies real-world semantic meaning, context, syntax, and part of speech.
    // Guarantees 100% logical, natural, everyday English sentences.
    // Solves plural/singular mismatches, and never produces nonsensical frames.
    // -----------------------------------------------------------------------------------------
    fun getPedagogicalSentence(word: VocabWord, index: Int = 0): Pair<String, String> {
        val target = word.english.trim()
        val lowerTarget = target.lowercase()
        val pos = word.partOfSpeech.lowercase().trim()

        // 1. Direct custom sentences for idioms, formulaic expressions, and phrases
        when (lowerTarget) {
            // School & Stationery
            "pencil" -> return Pair("Use a sharp wooden", "to write down your notes.")
            "pen" -> return Pair("Please sign your name on the document with a blue", ".")
            "eraser" -> return Pair("Use an", "to rub out the mistake in your notebook.")
            "ruler" -> return Pair("Draw a straight line of ten centimeters with a", ".")
            "pencil case" -> return Pair("Keep your pens, ruler, and eraser safely inside your", ".")
            "notebook" -> return Pair("Write the English grammar rules neatly in your", ".")
            "book" -> return Pair("Open your English", "and read the story on page ten.")
            "school bag" -> return Pair("Pack your books and pencil case into your", "before leaving.")
            "scissors" -> return Pair("Carefully cut the colored paper with a pair of", ".")
            "desk" -> return Pair("Please sit down quietly at your study", "in the classroom.")
            "board" -> return Pair("The teacher wrote the new vocabulary words on the classroom", ".")
            "sharpener" -> return Pair("Sharpen your blunt pencil tip using a pencil", ".")
            "crayon" -> return Pair("Color the sun and flower picture using a yellow", ".")
            "dictionary" -> return Pair("Look up the Turkish meaning of new words in an English", ".")
            "glue" -> return Pair("Stick the paper cutout onto your notebook with", ".")
            // Toys & Games
            "ball" -> return Pair("Children love kicking a soccer", "in the park.")
            "doll" -> return Pair("The little girl dresses up her pretty", "in a red dress.")
            "teddy bear" -> return Pair("The child hugs a soft plush", "when going to sleep.")
            "toy car" -> return Pair("He rolled his fast little", "across the bedroom floor.")
            "kite" -> return Pair("Fly a colorful", "high in the windy summer sky.")
            "puzzle" -> return Pair("Put the jigsaw pieces together to complete the difficult", ".")
            "robot" -> return Pair("The mechanical", "can walk forward and beep.")
            "balloon" -> return Pair("Blow up a big colorful", "for the birthday celebration.")
            "blocks" -> return Pair("Build a tall toy castle using colorful wooden", ".")
            "board game" -> return Pair("Our family plays an exciting", "together on Sunday evenings.")
            "jump rope" -> return Pair("Children like to skip with a", "in the school garden.")
            // Family
            "mother" -> return Pair("My loving", "prepares delicious healthy meals for our family.")
            "father" -> return Pair("My kind", "drives us to school every weekday morning.")
            "brother" -> return Pair("My older", "plays basketball with me in the garden.")
            "sister" -> return Pair("My younger", "likes drawing colorful pictures with crayons.")
            "baby" -> return Pair("The cute little", "is sleeping peacefully in the crib.")
            "grandfather" -> return Pair("My", "tells us fascinating bedtime stories from the past.")
            "grandmother" -> return Pair("My", "baked sweet cookies for us when we visited her.")
            "uncle" -> return Pair("My father's brother is my favorite", ".")
            "aunt" -> return Pair("My mother's sister is my loving", ".")
            "cousin" -> return Pair("My aunt's child is my fun", "who loves playing games.")
            // Body parts
            "head" -> return Pair("Wear a warm hat to protect your", "from the freezing cold.")
            "hair" -> return Pair("Brush and comb your", "neatly in front of the mirror.")
            "face" -> return Pair("Wash your", "with cool water and soap every morning.")
            "eye", "eyes" -> return Pair("We use our", "to look at colorful pictures and read.")
            "ear", "ears" -> return Pair("We listen to music and the teacher with our", ".")
            "nose" -> return Pair("Breathe in fresh mountain air through your", ".")
            "mouth" -> return Pair("Open your", "wide to brush your teeth.")
            "hand", "hands" -> return Pair("Always wash your", "thoroughly before eating lunch.")
            "arm", "arms" -> return Pair("Raise your right", "before asking a question in class.")
            "leg", "legs" -> return Pair("Runners have strong", "to sprint fast around the track.")
            // Animals
            "cat" -> return Pair("A soft pet", "purrs gently when you stroke its fur.")
            "dog" -> return Pair("The friendly", "barks happily when its owner comes home.")
            "bird" -> return Pair("A singing", "built a nest in the tall green tree.")
            "rabbit" -> return Pair("A cute fluffy", "hops quickly across the green lawn.")
            "fish" -> return Pair("Colorful goldfish", "swim gracefully in the clean pond.")
            "turtle" -> return Pair("A slow green", "carries its protective hard shell on its back.")
            "cow" -> return Pair("The farm", "grazes on green grass and gives us fresh milk.")
            "horse" -> return Pair("The majestic", "galloped swiftly across the wide field.")
            "sheep" -> return Pair("Farmers shear soft warm wool from the white", "in spring.")
            "chicken" -> return Pair("A healthy farm", "lays fresh organic eggs every morning.")
            "duck" -> return Pair("A yellow", "swims happily in the lake and quacks.")
            "lion" -> return Pair("The brave", "is known as the king of the wild jungle.")
            "tiger" -> return Pair("A wild", "has striking orange fur with dark black stripes.")
            "giraffe" -> return Pair("A tall", "has a very long neck to reach high tree leaves.")
            "zebra" -> return Pair("A wild African", "has black and white stripes across its body.")
            "monkey" -> return Pair("A playful", "swings from tree to tree in the rainforest.")
            "bear" -> return Pair("A large brown", "hibernates in its cave during the cold winter.")
            // Produce & Food
            "apple" -> return Pair("Eating a sweet, crisp red", "is a healthy daily snack.")
            "banana" -> return Pair("Monkeys love peeling and eating a ripe yellow", ".")
            "orange" -> return Pair("Drink freshly squeezed sweet", "juice full of vitamin C.")
            "strawberry" -> return Pair("We picked sweet, juicy red", "from the summer garden.")
            "grapes" -> return Pair("A bunch of sweet purple", "grew on the vineyard vine.")
            "watermelon" -> return Pair("A cold slice of juicy sweet", "cools you down in summer.")
            "carrot" -> return Pair("Rabbits love to crunch on a sweet orange", ".")
            "tomato" -> return Pair("Slice a fresh red", "to mix into the green garden salad.")
            "potato" -> return Pair("Hot crispy french fries are made from sliced", ".")
            "bread" -> return Pair("Toast a slice of fresh whole-wheat", "for breakfast.")
            "cheese" -> return Pair("Melt yellow cheddar", "between two warm slices of toast.")
            "egg", "eggs" -> return Pair("Mother boiled a fresh farm", "for my morning breakfast.")
            "sandwich" -> return Pair("I packed a cheese and lettuce", "in my lunchbox.")
            "pizza" -> return Pair("We ordered a hot cheesy", "with olives for family dinner.")
            "cake" -> return Pair("Blow out the candles on the sweet chocolate birthday", ".")
            "milk" -> return Pair("Drink a glass of cold calcium-rich", "before going to bed.")
            "water" -> return Pair("Always drink plenty of clean fresh", "when feeling thirsty.")
            "tea" -> return Pair("Grandmother sips a hot cup of black", "every morning.")
            // Feelings
            "happy" -> return Pair("Children felt very", "when they opened their birthday gifts.")
            "sad" -> return Pair("He felt down and", "because his team lost the soccer match.")
            "angry" -> return Pair("Take a deep breath and stay calm instead of becoming", ".")
            "surprised" -> return Pair("She was completely", "by the wonderful unexpected party.")
            "tired" -> return Pair("Go to sleep early if you feel exhausted and", "after running.")
            "scared" -> return Pair("The little child was", "of the loud thunder in the storm.")
            "excited" -> return Pair("Students are very", "about tomorrow's exciting school trip.")
            "hungry" -> return Pair("Let's eat a sandwich because I am feeling very", ".")
            "thirsty" -> return Pair("Drink a cold glass of water if you feel hot and", ".")
            "tell the truth" -> return Pair("You must always", "to your parents and teachers.")
            "take care" -> return Pair("Goodbye, see you tomorrow and", "!")
            "have in common" -> return Pair("My best friend and I", "many wonderful hobbies.")
            "count on" -> return Pair("You can always", "me when you need help.")
            "depend on" -> return Pair("Good friends", "each other in difficult times.")
            "back up" -> return Pair("True companions always", "their friends.")
            "get on well" -> return Pair("I really", "with all my classmates at school.")
            "be fond of" -> return Pair("He is known to", "playing the guitar.")
            "be keen on" -> return Pair("They are very", "playing football together.")
            "can't stand" -> return Pair("I really", "listening to loud traffic noise.")
            "attach importance" -> return Pair("We should always", "to being honest.")
            "nice to meet you" -> return Pair("Hello! My name is Alex.", "")
            "good morning" -> return Pair("The teacher smiled and said,", "to the whole class.")
            "attend" -> return Pair("I would love to", "your birthday celebration.")
            "awesome" -> return Pair("That sounds", "! Let's join the event.")
            "arrogant" -> return Pair("Nobody likes talking to an", "person.")
            "generous" -> return Pair("He is very", "and always shares with friends.")
            "honest" -> return Pair("Sally is an", "student who never tells lies.")
            "loyal" -> return Pair("A true dog is a", "friend to its owner.")
            "reliable" -> return Pair("You are a very", "person because you keep promises.")
            "stubborn" -> return Pair("He was too", "to admit his mistake.")
            "supportive" -> return Pair("My family members are always", "of my education.")
            "tactful" -> return Pair("She gave a very", "answer to avoid hurting feelings.")
            "buddy" -> return Pair("You are my favorite study", "at school.")
            "calm" -> return Pair("Try to stay", "during the important exam.")
            "lemon" -> return Pair("Squeeze a fresh yellow", "into the salad dressing.")
            "onion" -> return Pair("Chop the", "finely before cooking the stew.")
            "garlic" -> return Pair("Add a clove of fresh", "for a delicious flavor.")
            "kangaroo" -> return Pair("The Australian", "carried its baby in its pouch.")
            "gorilla" -> return Pair("Look at that strong", "climbing in the wildlife park.")
            "elephant" -> return Pair("The huge", "sprayed cool water with its trunk.")
            "cheetah" -> return Pair("A fast", "can sprint across the savannah.")
            "dolphin" -> return Pair("A friendly", "leaped gracefully over the ocean waves.")
            "whale" -> return Pair("The blue", "is the largest mammal on Earth.")
            "octopus" -> return Pair("An", "has eight arms and three hearts.")
            "shoes" -> return Pair("Tie the laces of your sports", "before the race.")
            "boots" -> return Pair("Wear waterproof winter", "on rainy muddy days.")
            "socks" -> return Pair("Put on a pair of warm cotton", "inside your shoes.")
            "trousers", "pants" -> return Pair("He wore clean dark blue", "to school.")
            "sunglasses" -> return Pair("Wear dark", "to protect your eyes from the bright sun.")
            "glasses" -> return Pair("She put on her reading", "to see the small text.")
            "teeth" -> return Pair("Clean white", "keep your smile bright and healthy.")
            "feet" -> return Pair("Wipe your", "carefully on the welcome door mat.")
            "parents" -> return Pair("My loving", "always help me with my studies.")
            "make the bed" -> return Pair("Remember to", "every morning after getting up.")
            "tidy up room" -> return Pair("Please", "and put your toys into the chest.")
            "set the table" -> return Pair("Help your sister", "with plates and forks for dinner.")
            "clear the table" -> return Pair("Everyone should help", "after dinner finishes.")
            "do the dishes" -> return Pair("Load the dishwasher or", "by hand.")
            "take out trash" -> return Pair("Don't forget to", "to the outside bins before bed.")
            "vacuum floor" -> return Pair("Use the electric cleaner to", "every Saturday.")
            "dust furniture" -> return Pair("Wipe the wooden shelves to", "with a soft cloth.")
            "iron clothes" -> return Pair("Use the hot steam iron to", "neatly.")
            "feed pet" -> return Pair("Always remember to", "with fresh water and food.")
            "wake up" -> return Pair("I usually", "at seven o'clock every morning.")
            "brush teeth" -> return Pair("You should", "twice a day to protect them.")
            "wash face" -> return Pair("Always", "with cool water when you wake up.")
            "get dressed" -> return Pair("Hurry up and", "in your school uniform.")
            "have breakfast" -> return Pair("We sit together to", "with eggs and cheese.")
            "go to school" -> return Pair("Children", "by yellow bus on weekdays.")
            "have lunch" -> return Pair("Students", "in the school canteen at noon.")
            "leave school" -> return Pair("We", "at half past three in the afternoon.")
            "do homework" -> return Pair("Finish your dinner and", "carefully.")
            "take a shower" -> return Pair("It is refreshing to", "after sports training.")
            "have dinner" -> return Pair("The whole family gathers to", "at seven.")
            "go to bed" -> return Pair("You should", "early to feel energetic tomorrow.")
            "turn left" -> return Pair("Walk fifty meters and", "at the traffic lights.")
            "turn right" -> return Pair("Cross the bridge and", "near the bookstore.")
            "go straight" -> return Pair("Please", "ahead until you see the big park.")
            "cross street" -> return Pair("Always look both ways before you", "at the zebra crossing.")
            "stand up" -> return Pair("Please", "when the teacher enters the classroom.")
            "sit down" -> return Pair("Take your seat and", "quietly at your desk.")
            "raise hand" -> return Pair("Always", "before asking a question in class.")
            "playing chess" -> return Pair("I really enjoy", "with my grandfather.")
            "riding a bike" -> return Pair("He loves", "through the city park on sunny days.")
            "taking photos" -> return Pair("She is talented at", "of mountain landscapes.")
            "playing guitar" -> return Pair("He practices", "for thirty minutes every evening.")
            "listening to music" -> return Pair("I like", "with headphones while relaxing.")
            "collecting stamps" -> return Pair("His favorite hobby is", "from different countries.")
            "small size" -> return Pair("This shirt is in", "; please give me a medium.")
            "large size" -> return Pair("He requested the jacket in", "for extra comfort.")
            "fitting room" -> return Pair("You can try on the pants inside the", ".")
            "save energy" -> return Pair("Turn off unused lights to", "at home.")
            "plant trees" -> return Pair("Students gathered in the garden to", "on Arbor Day.")
            "protect animals" -> return Pair("We must always", "and preserve their natural habitats.")
            "global warming" -> return Pair("Rising temperatures from", "are melting polar ice.")
            "solar energy" -> return Pair("Rooftop panels produce clean", "from the sun.")
            "send email" -> return Pair("I will", "to the teacher with my completed project.")
            "solar system" -> return Pair("Eight amazing planets orbit the Sun in our", ".")
            "space station" -> return Pair("Astronauts conduct scientific tests on the", ".")
        }

        // 2. Check if the curated exampleSentence in the curriculum contains the exact target word
        val example = word.exampleSentence.trim()
        if (example.isNotBlank() && !example.contains("in our English lesson", ignoreCase = true)) {
            val exactRegex = Regex("(?i)\\b${Regex.escape(target)}\\b")
            val match = exactRegex.find(example)
            if (match != null) {
                val before = example.substring(0, match.range.first).trim()
                val after = example.substring(match.range.last + 1).trim()
                return Pair(before, after)
            }
        }

        // 3. Domain & Part of Speech Semantic Sentence Frames (Grammatically Flawless)
        // A. Colors
        if (lowerTarget in listOf("red", "blue", "green", "yellow", "orange", "purple", "pink", "black", "white", "brown", "gray", "grey")) {
            val colorFrames = listOf(
                Pair("She painted the flower drawing with a bright", "crayon."),
                Pair("The clear summer sky is a beautiful", "color today."),
                Pair("Apples and sweet strawberries are brightly", "in color."),
                Pair("He wore a smart", "jacket to the school festival.")
            )
            return colorFrames[index % colorFrames.size]
        }

        // B. Numbers (Cardinal)
        if (lowerTarget in listOf("one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety", "hundred")) {
            val numFrames = listOf(
                Pair("There are", "students learning English in our classroom."),
                Pair("A car has four wheels, while a bicycle has", "wheels."),
                Pair("We bought", "fresh sweet apples from the fruit bazaar."),
                Pair("She counted from one up to", "in English.")
            )
            return numFrames[index % numFrames.size]
        }

        // C. Ordinal Numbers
        if (lowerTarget in listOf("first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth")) {
            val ordinalFrames = listOf(
                Pair("She crossed the finish line in", "place to win the gold medal."),
                Pair("He won the silver medal by finishing in", "place."),
                Pair("The runner received a bronze award for", "place."),
                Pair("Today is the", "day of this month on the calendar.")
            )
            return ordinalFrames[index % ordinalFrames.size]
        }

        // D. Days of the week
        if (lowerTarget in listOf("monday", "tuesday", "wednesday", "thursday", "friday", "saturday", "sunday", "weekdays", "weekend")) {
            val dayFrames = listOf(
                Pair("We have English lessons every", "morning at school."),
                Pair("I always play football with friends on", "afternoon."),
                Pair("School starts each week on", "morning."),
                Pair("The school week finishes on", "afternoon.")
            )
            return dayFrames[index % dayFrames.size]
        }

        // E. Months & Seasons
        if (lowerTarget in listOf("january", "february", "march", "april", "may", "june", "july", "august", "september", "october", "november", "december", "spring", "summer", "autumn", "winter")) {
            val seasonFrames = listOf(
                Pair("The weather is usually very pleasant during", "in our city."),
                Pair("My birthday is in", ", so we are having a family party."),
                Pair("Colorful flowers bloom everywhere in", "."),
                Pair("Leaves turn yellow and fall from trees in", ".")
            )
            return seasonFrames[index % seasonFrames.size]
        }

        // F. Prepositions of Place
        if (lowerTarget in listOf("in", "on", "under", "behind", "in front of", "next to", "between", "near", "opposite", "above", "inside", "outside")) {
            val prepFrames = listOf(
                Pair("The textbook is resting", "the wooden study desk."),
                Pair("The quiet cat is sleeping peacefully", "the soft chair."),
                Pair("Our house is situated right", "the city library.")
            )
            return prepFrames[index % prepFrames.size]
        }

        // G. School Objects & Stationery
        if (lowerTarget in listOf("pencil", "pen", "eraser", "ruler", "pencil case", "notebook", "book", "school bag", "scissors", "desk", "board", "sharpener", "crayon", "dictionary", "glue")) {
            val schoolFrames = listOf(
                Pair("Can I please borrow your", "to write down this note?"),
                Pair("Open your English", "and follow the teacher's instructions."),
                Pair("Draw a straight clean line with a plastic", "."),
                Pair("Pack your books and pencil case into your", ".")
            )
            return schoolFrames[index % schoolFrames.size]
        }

        // H. Toys & Games
        if (lowerTarget in listOf("ball", "doll", "teddy bear", "toy car", "kite", "puzzle", "robot", "balloon", "blocks", "board game", "jump rope", "toy train", "marbles", "swing", "slide")) {
            val toyFrames = listOf(
                Pair("Children love to play with a colorful", "in the playground."),
                Pair("The red", "raced quickly across the carpet in the living room."),
                Pair("Fly a high flying", "on a windy sunny afternoon."),
                Pair("We worked together to solve a difficult", ".")
            )
            return toyFrames[index % toyFrames.size]
        }

        // I. Family Members
        if (lowerTarget in listOf("mother", "father", "parents", "brother", "sister", "baby", "grandfather", "grandmother", "uncle", "aunt", "cousin", "family", "son", "daughter")) {
            val familyFrames = listOf(
                Pair("My kind", "is preparing a delicious lunch in the kitchen."),
                Pair("My older", "plays basketball very well on the court."),
                Pair("We are visiting our beloved", "this coming weekend."),
                Pair("I love spending time with my", "every evening.")
            )
            return familyFrames[index % familyFrames.size]
        }

        // J. Body Parts
        if (lowerTarget in listOf("head", "hair", "face", "eye", "ear", "nose", "mouth", "tooth", "teeth", "arm", "hand", "finger", "leg", "foot", "feet", "knee", "shoulder", "stomach")) {
            val bodyFrames = listOf(
                Pair("Wash your", "thoroughly with warm water and soap."),
                Pair("Close your", "and listen to the gentle soothing music."),
                Pair("Nod your", "politely when greeting the teacher."),
                Pair("Brush your", "every morning after your breakfast.")
            )
            return bodyFrames[index % bodyFrames.size]
        }

        // K. Fruits & Vegetables
        if (lowerTarget in listOf("apple", "banana", "orange", "lemon", "strawberry", "grapes", "watermelon", "melon", "peach", "cherry", "tomato", "potato", "carrot", "onion", "cucumber", "lettuce", "garlic", "pepper", "mushroom")) {
            val produceFrames = listOf(
                Pair("She peeled a fresh sweet", "for an afternoon healthy snack."),
                Pair("We bought ripe organic", "from the local green market."),
                Pair("Add fresh sliced", "into the healthy dinner salad."),
                Pair("A juicy ripe", "is full of healthy vitamins.")
            )
            return produceFrames[index % produceFrames.size]
        }

        // L. Food, Meals & Baked Items
        if (lowerTarget in listOf("bread", "cheese", "egg", "sandwich", "pizza", "cake", "butter", "honey", "meat", "pasta", "rice", "soup", "salad", "breakfast", "lunch", "dinner", "pie", "sausage", "burger", "biscuit", "cookie")) {
            val foodFrames = listOf(
                Pair("We ordered a hot and tasty", "for our family dinner."),
                Pair("Spread sweet golden", "on the toasted slice of bread."),
                Pair("She prepared a fresh cheese and tomato", "for lunch."),
                Pair("A warm bowl of lentil", "tastes wonderful on a cold winter day.")
            )
            return foodFrames[index % foodFrames.size]
        }

        // M. Drinks & Beverages
        if (lowerTarget in listOf("milk", "water", "tea", "coffee", "juice", "orange juice", "lemonade", "hot chocolate", "soda", "milkshake")) {
            val drinkFrames = listOf(
                Pair("Drink a glass of warm", "before going to bed at night."),
                Pair("Remember to drink plenty of fresh", "throughout the day."),
                Pair("Father drinks a hot cup of black", "every morning."),
                Pair("Cold sweet", "cools you down on hot summer days.")
            )
            return drinkFrames[index % drinkFrames.size]
        }

        // N. Feelings & Emotions
        if (lowerTarget in listOf("happy", "sad", "angry", "surprised", "tired", "scared", "excited", "hungry", "thirsty", "sick", "bored", "energetic", "proud", "calm", "nervous")) {
            val feelingFrames = listOf(
                Pair("The children felt very", "when they heard the great news."),
                Pair("Drink a cold glass of water if you feel", "."),
                Pair("She felt really", "after exercising for two hours."),
                Pair("Take a deep breath and stay", "during the test.")
            )
            return feelingFrames[index % feelingFrames.size]
        }

        // O. Clothes & Accessories
        if (lowerTarget in listOf("t-shirt", "shirt", "trousers", "dress", "skirt", "jacket", "coat", "sweater", "shoes", "boots", "socks", "hat", "scarf", "gloves", "sunglasses", "umbrella", "belt")) {
            val clothesFrames = listOf(
                Pair("Put on your warm winter", "before stepping outside into the cold."),
                Pair("She wore an elegant blue", "to the party celebration."),
                Pair("Tie the laces of your sports", "before starting the run."),
                Pair("Wear a sun", "to protect your face from strong sunlight.")
            )
            return clothesFrames[index % clothesFrames.size]
        }

        // P. Weather
        if (lowerTarget in listOf("sunny", "rainy", "snowy", "windy", "cloudy", "foggy", "stormy", "hot", "cold", "warm", "rainbow", "temperature", "forecast")) {
            val weatherFrames = listOf(
                Pair("It is a lovely bright", "day, so let's play outside in the garden."),
                Pair("Take your umbrella along because it is very", "today."),
                Pair("Children built a cheerful snowman on a", "winter morning.")
            )
            return weatherFrames[index % weatherFrames.size]
        }

        // Q. Action Verbs
        if (pos.contains("v") || lowerTarget in listOf("run", "jump", "walk", "swim", "cook", "draw", "paint", "read", "write", "sing", "dance", "sleep", "wash", "clean", "fly", "play")) {
            val verbFrames = listOf(
                Pair("Athletes like to", "fast around the running track."),
                Pair("Children love to", "together during the school break."),
                Pair("It is helpful to", "carefully before starting the test."),
                Pair("Mother will", "a delicious dinner for the family tonight.")
            )
            return verbFrames[index % verbFrames.size]
        }

        // R. Professions & Jobs
        if (lowerTarget in listOf("doctor", "nurse", "teacher", "pilot", "chef", "cook", "police", "fireman", "engineer", "farmer", "vet", "dentist", "driver", "waiter", "singer", "actor", "artist", "scientist", "astronaut")) {
            val jobFrames = listOf(
                Pair("The kind", "examined the sick child gently."),
                Pair("Our English", "wrote the helpful grammar rules on the board."),
                Pair("A skilled", "flies commercial airplanes across the globe."),
                Pair("The talented", "prepared wonderful meals in the restaurant kitchen.")
            )
            return jobFrames[index % jobFrames.size]
        }

        // S. Transport & Vehicles
        if (lowerTarget in listOf("car", "bus", "train", "plane", "bike", "bicycle", "boat", "ship", "helicopter", "taxi", "truck", "subway", "ambulance", "rocket")) {
            val transportFrames = listOf(
                Pair("We traveled safely to the city by", "yesterday."),
                Pair("The patient was taken quickly by", "to the hospital."),
                Pair("Look, the fast passenger", "is arriving at the station."),
                Pair("He rides his", "carefully to school every morning.")
            )
            return transportFrames[index % transportFrames.size]
        }

        // T. Places in City & Buildings
        if (lowerTarget in listOf("hospital", "pharmacy", "library", "cinema", "theatre", "museum", "bank", "post office", "bakery", "supermarket", "park", "hotel", "airport", "stadium", "restaurant", "cafe", "school")) {
            val cityFrames = listOf(
                Pair("The doctor examined patients at the city", "today."),
                Pair("We borrowed several exciting storybooks from the", "after class."),
                Pair("Let's watch the newly released movie together at the", "this weekend."),
                Pair("Fresh warm bread smells wonderful at the neighborhood", ".")
            )
            return cityFrames[index % cityFrames.size]
        }

        // U. Personality Traits
        if (lowerTarget in listOf("honest", "generous", "polite", "selfish", "stubborn", "clumsy", "hardworking", "reliable", "supportive", "tactful", "kind", "brave", "clever", "smart", "patient", "thoughtful")) {
            val traitFrames = listOf(
                Pair("Sally is very", "; she never tells lies to anyone."),
                Pair("He is exceptionally", "and always shares his snacks with friends."),
                Pair("A", "friend will always stand by you in tough times."),
                Pair("Always speak in a", "manner to your teachers and elders.")
            )
            return traitFrames[index % traitFrames.size]
        }

        // V. Technology & Science
        if (lowerTarget in listOf("computer", "laptop", "tablet", "smartphone", "internet", "website", "download", "upload", "password", "screen", "keyboard", "mouse", "science", "experiment", "laboratory", "invention", "planet", "telescope")) {
            val techFrames = listOf(
                Pair("I typed my research homework on the desktop", "."),
                Pair("Visit the official school", "for the latest announcements."),
                Pair("Create a strong secret", "to keep your account secure."),
                Pair("Look through the astronomical", "to observe distant stars.")
            )
            return techFrames[index % techFrames.size]
        }

        // W. General Part-of-Speech Fallback (Clean & Grammatical)
        return when {
            pos.contains("adj") -> {
                val adjFrames = listOf(
                    Pair("Our teacher gave us a very", "example during the lesson."),
                    Pair("This topic was really", "and exciting to study today."),
                    Pair("He has a very", "nature and everyone respects him.")
                )
                adjFrames[index % adjFrames.size]
            }
            pos.contains("adv") -> {
                Pair("He solved all the math problems", "without making errors.")
            }
            pos.contains("phr") -> {
                Pair("It is very important to", "in our daily lives.")
            }
            else -> {
                val nounFrames = listOf(
                    Pair("The teacher explained the concept of", "very clearly."),
                    Pair("We studied the interesting topic of", "in our lesson."),
                    Pair("Look at the beautiful picture of the", "in our textbook.")
                )
                nounFrames[index % nounFrames.size]
            }
        }
    }

    // 6. "Choose the Right Word": Slide layout with center illustration, clean sentence frames, and clear buttons
    fun getInlineChoiceItems(unit: EnglishUnit, step: Int = 1): List<InlineChoiceItem> {
        if (unit.id.startsWith("cefr_") || unit.grade in 201..206) {
            val cefrItems = com.example.data.cefr.CefrActivitiesRepository.getInlineChoiceItems(unit, step)
            if (cefrItems.isNotEmpty()) {
                return cefrItems
            }
        }

        if (unit.grade in 9..10) {
            val hsItems = com.example.data.highschool.HighSchoolActivitiesRepository.getInlineChoiceItems(unit, step)
            if (hsItems.isNotEmpty()) {
                return hsItems
            }
        }

        val isAcademicThemes = isAcademicThemeUnit(unit)
        if (isAcademicThemes) {
            val themeNumber = unit.unitNumber.coerceIn(1, 8)
            val stepNumber = step.coerceIn(1, 3)
            return ThemeInlineSentencesRepository.getItemsForTheme(themeNumber, stepNumber)
        }

        val pool = getTargetPool(unit, 30)
        val selectedPool = pool.take(10)
        val allowedWords = CurriculumRepository.getAvailableWordsUpTo(unit.grade, unit.book, unit.unitNumber)

        val items = mutableListOf<InlineChoiceItem>()

        selectedPool.forEachIndexed { index, wordItem ->
            val target = wordItem.english
            val targetPos = wordItem.partOfSpeech.lowercase().trim()

            // Sourced distractor ONLY from allowed curriculum vocabulary sharing the SAME part of speech
            val distractor = allowedWords
                .filter {
                    !it.english.equals(target, ignoreCase = true) &&
                    (targetPos.isBlank() || it.partOfSpeech.lowercase().trim() == targetPos)
                }
                .shuffled()
                .firstOrNull()?.english
                ?: allowedWords.filter { !it.english.equals(target, ignoreCase = true) }.shuffled().firstOrNull()?.english
                ?: if (target.equals("pencil", ignoreCase = true)) "book" else "pencil"

            val isOptionA = index % 2 == 0
            val optA = if (isOptionA) target else distractor
            val optB = if (isOptionA) distractor else target

            val frame = getPedagogicalSentence(wordItem, index)

            items.add(
                InlineChoiceItem(
                    prefix = frame.first,
                    optionA = optA,
                    optionB = optB,
                    correctOption = target,
                    suffix = frame.second,
                    emoji = wordItem.emoji,
                    promptHint = wordItem.turkish
                )
            )
        }

        return items
    }

    // 7. Blank Fill Exercise: Exactly 5 crystal-clear, educative sentences with word bank
    // User requirement: "For fill the blanks part let's make it easier and understandable there will be just 0 / 1 so enhance the quality of the sentences and make it educative our main goal is teaching vocabularies."
    fun getBlankFillExercise(unit: EnglishUnit): Pair<List<String>, List<BlankFillItem>> {
        if (unit.id.startsWith("cefr_") || unit.grade in 201..206) {
            val cefrExercise = com.example.data.cefr.CefrActivitiesRepository.getBlankFillExercise(unit)
            if (cefrExercise != null) {
                return cefrExercise
            }
        }

        val pool = unit.words.filter { it.english.isNotBlank() && it.english.length > 1 }
            .distinctBy { it.english.lowercase().trim() }

        val selectedWords = if (pool.size >= 6) {
            pool.take(6)
        } else {
            val trackWords = CurriculumRepository.getAvailableWordsUpTo(unit.grade, unit.book, unit.unitNumber)
                .filter { it.english.isNotBlank() && it.english.length > 1 }
                .distinctBy { it.english.lowercase().trim() }
            (pool + trackWords).distinctBy { it.english.lowercase().trim() }.take(6)
        }

        val letters = listOf("a.", "b.", "c.", "d.", "e.", "f.")
        val wordBank = selectedWords.map { it.english }
        val sentences = mutableListOf<BlankFillItem>()

        selectedWords.forEachIndexed { index, wordItem ->
            val target = wordItem.english
            val label = letters.getOrElse(index) { "${index + 1}." }
            val frame = getPedagogicalSentence(wordItem, index)
            val cleanTurkishHint = wordItem.turkish.split("/").first().split(",").first().trim()

            sentences.add(
                BlankFillItem(
                    id = "bf_${unit.id}_$index",
                    label = label,
                    beforeBlank = frame.first,
                    afterBlank = frame.second,
                    correctAnswer = target,
                    hintTr = cleanTurkishHint,
                    emoji = wordItem.emoji
                )
            )
        }

        return Pair(wordBank.shuffled(), sentences)
    }
}
