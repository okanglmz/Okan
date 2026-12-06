package com.example.data.repository

import com.example.data.model.Grade8Test
import com.example.data.model.Grade8TestQuestion

/**
 * ExtracurricularLevel5Tests holds the 12 comprehensive tests for Level 5:
 * - Tests 1 - 5: Antonyms & Opposites (Zıt Anlamlılar)
 * - Test 6: Present Continuous Tense (Cümle Tamamlama 1)
 * - Test 7: Word Definitions 1 (Kelime Tanımları 1)
 * - Test 8: Present Continuous Tense (Cümle Tamamlama 2)
 * - Test 9: Past Simple Tense (Geçmiş Zaman Cümle Tamamlama)
 * - Tests 10 - 12: Word Definitions 2, 3, 4 (Kelime Tanımları)
 * Total: 12 tests x 10 questions = 120 questions.
 */
object ExtracurricularLevel5Tests {

    // =========================================================================
    // TEST 1: Antonyms 1 (10 Questions - 3 options)
    // =========================================================================
    private val test1Questions = listOf(
        Grade8TestQuestion(
            id = "lvl5_t1_q1",
            unitTitle = "Antonyms & Opposites",
            questionText = "1. HAPPY",
            optionA = "glad",
            optionB = "sad",
            optionC = "calm",
            optionD = "",
            correctOption = "B",
            explanation = "'Happy' (mutlu) sözcüğünün zıt anlamlısı 'sad' (üzgün) sözcüğüdür.",
            illustrationEmoji = "😊"
        ),
        Grade8TestQuestion(
            id = "lvl5_t1_q2",
            unitTitle = "Antonyms & Opposites",
            questionText = "2. FAST",
            optionA = "quick",
            optionB = "slow",
            optionC = "early",
            optionD = "",
            correctOption = "B",
            explanation = "'Fast' (hızlı) sözcüğünün zıt anlamlısı 'slow' (yavaş) sözcüğüdür.",
            illustrationEmoji = "⚡"
        ),
        Grade8TestQuestion(
            id = "lvl5_t1_q3",
            unitTitle = "Antonyms & Opposites",
            questionText = "3. HOT",
            optionA = "warm",
            optionB = "dry",
            optionC = "cold",
            optionD = "",
            correctOption = "C",
            explanation = "'Hot' (sıcak) sözcüğünün zıt anlamlısı 'cold' (soğuk) sözcüğüdür.",
            illustrationEmoji = "🔥"
        ),
        Grade8TestQuestion(
            id = "lvl5_t1_q4",
            unitTitle = "Antonyms & Opposites",
            questionText = "4. BIG",
            optionA = "small",
            optionB = "heavy",
            optionC = "tall",
            optionD = "",
            correctOption = "A",
            explanation = "'Big' (büyük) sözcüğünün zıt anlamlısı 'small' (küçük) sözcüğüdür.",
            illustrationEmoji = "🐘"
        ),
        Grade8TestQuestion(
            id = "lvl5_t1_q5",
            unitTitle = "Antonyms & Opposites",
            questionText = "5. WIN",
            optionA = "play",
            optionB = "lose",
            optionC = "score",
            optionD = "",
            correctOption = "B",
            explanation = "'Win' (kazanmak) fiilinin zıt anlamlısı 'lose' (kaybetmek) fiilidir.",
            illustrationEmoji = "🏆"
        ),
        Grade8TestQuestion(
            id = "lvl5_t1_q6",
            unitTitle = "Antonyms & Opposites",
            questionText = "6. CLEAN",
            optionA = "dirty",
            optionB = "fresh",
            optionC = "neat",
            optionD = "",
            correctOption = "A",
            explanation = "'Clean' (temiz) sözcüğünün zıt anlamlısı 'dirty' (kirli) sözcüğüdür.",
            illustrationEmoji = "✨"
        ),
        Grade8TestQuestion(
            id = "lvl5_t1_q7",
            unitTitle = "Antonyms & Opposites",
            questionText = "7. EASY",
            optionA = "soft",
            optionB = "simple",
            optionC = "hard",
            optionD = "",
            correctOption = "C",
            explanation = "'Easy' (kolay) sözcüğünün zıt anlamlısı 'hard' (zor) sözcüğüdür.",
            illustrationEmoji = "👌"
        ),
        Grade8TestQuestion(
            id = "lvl5_t1_q8",
            unitTitle = "Antonyms & Opposites",
            questionText = "8. OPEN",
            optionA = "lock",
            optionB = "shut",
            optionC = "push",
            optionD = "",
            correctOption = "B",
            explanation = "'Open' (açık / açmak) sözcüğünün zıt anlamlısı 'shut' (kapalı / kapatmak) sözcüğüdür.",
            illustrationEmoji = "🚪"
        ),
        Grade8TestQuestion(
            id = "lvl5_t1_q9",
            unitTitle = "Antonyms & Opposites",
            questionText = "9. SAFE",
            optionA = "dangerous",
            optionB = "quiet",
            optionC = "strong",
            optionD = "",
            correctOption = "A",
            explanation = "'Safe' (güvenli) sözcüğünün zıt anlamlısı 'dangerous' (tehlikeli) sözcüğüdür.",
            illustrationEmoji = "🛡️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t1_q10",
            unitTitle = "Antonyms & Opposites",
            questionText = "10. RICH",
            optionA = "cheap",
            optionB = "poor",
            optionC = "weak",
            optionD = "",
            correctOption = "B",
            explanation = "'Rich' (zengin) sözcüğünün zıt anlamlısı 'poor' (yoksul / fakir) sözcüğüdür.",
            illustrationEmoji = "💰"
        )
    )

    // =========================================================================
    // TEST 2: Antonyms 2 (10 Questions - 3 options)
    // =========================================================================
    private val test2Questions = listOf(
        Grade8TestQuestion(
            id = "lvl5_t2_q1",
            unitTitle = "Antonyms & Opposites",
            questionText = "1. EXCITING",
            optionA = "boring",
            optionB = "uncommon",
            optionC = "lively",
            optionD = "",
            correctOption = "A",
            explanation = "'Exciting' (heyecan verici) kelimesinin zıttı 'boring' (sıkıcı) sözcüğüdür.",
            illustrationEmoji = "🎢"
        ),
        Grade8TestQuestion(
            id = "lvl5_t2_q2",
            unitTitle = "Antonyms & Opposites",
            questionText = "2. DIFFICULT",
            optionA = "simple",
            optionB = "complex",
            optionC = "challenging",
            optionD = "",
            correctOption = "A",
            explanation = "'Difficult' (zor) kelimesinin zıttı 'simple' (basit / kolay) sözcüğüdür.",
            illustrationEmoji = "🧩"
        ),
        Grade8TestQuestion(
            id = "lvl5_t2_q3",
            unitTitle = "Antonyms & Opposites",
            questionText = "3. PLAYFUL",
            optionA = "horrible",
            optionB = "funny",
            optionC = "serious",
            optionD = "",
            correctOption = "C",
            explanation = "'Playful' (oyuncu / neşeli) kelimesinin zıttı 'serious' (ciddi) sözcüğüdür.",
            illustrationEmoji = "🐱"
        ),
        Grade8TestQuestion(
            id = "lvl5_t2_q4",
            unitTitle = "Antonyms & Opposites",
            questionText = "4. DELIGHT",
            optionA = "please",
            optionB = "upset",
            optionC = "blame",
            optionD = "",
            correctOption = "B",
            explanation = "'Delight' (sevindirmek / zevk vermek) fiilinin zıttı 'upset' (üzmek) fiilidir.",
            illustrationEmoji = "🧁"
        ),
        Grade8TestQuestion(
            id = "lvl5_t2_q5",
            unitTitle = "Antonyms & Opposites",
            questionText = "5. BLAND",
            optionA = "raw",
            optionB = "flavorless",
            optionC = "tasty",
            optionD = "",
            correctOption = "C",
            explanation = "'Bland' (tatsız / yavan) sıfatının zıt anlamlısı 'tasty' (lezzetli / tatlı) sıfatıdır.",
            illustrationEmoji = "🥣"
        ),
        Grade8TestQuestion(
            id = "lvl5_t2_q6",
            unitTitle = "Antonyms & Opposites",
            questionText = "6. ALWAYS",
            optionA = "sometimes",
            optionB = "never",
            optionC = "rarely",
            optionD = "",
            correctOption = "B",
            explanation = "'Always' (her zaman / daima) sıklık zarfının zıttı 'never' (asla / hiçbir zaman) sözcüğüdür.",
            illustrationEmoji = "🔄"
        ),
        Grade8TestQuestion(
            id = "lvl5_t2_q7",
            unitTitle = "Antonyms & Opposites",
            questionText = "7. HANDSOME",
            optionA = "ugly",
            optionB = "pretty",
            optionC = "gorgeous",
            optionD = "",
            correctOption = "A",
            explanation = "'Handsome' (yakışıklı) kelimesinin zıttı 'ugly' (çirkin) sözcüğüdür.",
            illustrationEmoji = "🤵"
        ),
        Grade8TestQuestion(
            id = "lvl5_t2_q8",
            unitTitle = "Antonyms & Opposites",
            questionText = "8. ENORMOUS",
            optionA = "tiny",
            optionB = "heavy",
            optionC = "tall",
            optionD = "",
            correctOption = "A",
            explanation = "'Enormous' (kocaman / devasa) kelimesinin zıttı 'tiny' (küçücük / minik) sözcüğüdür.",
            illustrationEmoji = "🐋"
        ),
        Grade8TestQuestion(
            id = "lvl5_t2_q9",
            unitTitle = "Antonyms & Opposites",
            questionText = "9. STIFF",
            optionA = "hard",
            optionB = "flexible",
            optionC = "frozen",
            optionD = "",
            correctOption = "B",
            explanation = "'Stiff' (sert / bükülmez) kelimesinin zıttı 'flexible' (esnek) sözcüğüdür.",
            illustrationEmoji = "🤸"
        ),
        Grade8TestQuestion(
            id = "lvl5_t2_q10",
            unitTitle = "Antonyms & Opposites",
            questionText = "10. ARRIVE",
            optionA = "enter",
            optionB = "welcome",
            optionC = "depart",
            optionD = "",
            correctOption = "C",
            explanation = "'Arrive' (varmak / ulaşmak) fiilinin zıttı 'depart' (ayrılmak / hareket etmek) fiilidir.",
            illustrationEmoji = "🛫"
        )
    )

    // =========================================================================
    // TEST 3: Antonyms 3 (10 Questions - 3 options)
    // =========================================================================
    private val test3Questions = listOf(
        Grade8TestQuestion(
            id = "lvl5_t3_q1",
            unitTitle = "Antonyms & Opposites",
            questionText = "1. DARK",
            optionA = "bright",
            optionB = "black",
            optionC = "deep",
            optionD = "",
            correctOption = "A",
            explanation = "'Dark' (karanlık) kelimesinin zıt anlamlısı 'bright' (aydınlık / parlak) sözcüğüdür.",
            illustrationEmoji = "☀️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t3_q2",
            unitTitle = "Antonyms & Opposites",
            questionText = "2. HEAVY",
            optionA = "wide",
            optionB = "light",
            optionC = "soft",
            optionD = "",
            correctOption = "B",
            explanation = "'Heavy' (ağır) kelimesinin zıt anlamlısı 'light' (hafif) sözcüğüdür.",
            illustrationEmoji = "🪶"
        ),
        Grade8TestQuestion(
            id = "lvl5_t3_q3",
            unitTitle = "Antonyms & Opposites",
            questionText = "3. CHEAP",
            optionA = "fresh",
            optionB = "poor",
            optionC = "expensive",
            optionD = "",
            correctOption = "C",
            explanation = "'Cheap' (ucuz) kelimesinin zıt anlamlısı 'expensive' (pahalı) sözcüğüdür.",
            illustrationEmoji = "💎"
        ),
        Grade8TestQuestion(
            id = "lvl5_t3_q4",
            unitTitle = "Antonyms & Opposites",
            questionText = "4. STRONG",
            optionA = "weak",
            optionB = "lazy",
            optionC = "tiny",
            optionD = "",
            correctOption = "A",
            explanation = "'Strong' (güçlü) kelimesinin zıt anlamlısı 'weak' (güçsüz / zayıf) sözcüğüdür.",
            illustrationEmoji = "🦁"
        ),
        Grade8TestQuestion(
            id = "lvl5_t3_q5",
            unitTitle = "Antonyms & Opposites",
            questionText = "5. WET",
            optionA = "dry",
            optionB = "cold",
            optionC = "clean",
            optionD = "",
            correctOption = "A",
            explanation = "'Wet' (ıslak) kelimesinin zıt anlamlısı 'dry' (kuru) sözcüğüdür.",
            illustrationEmoji = "🏜️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t3_q6",
            unitTitle = "Antonyms & Opposites",
            questionText = "6. EMPTY",
            optionA = "round",
            optionB = "full",
            optionC = "crowded",
            optionD = "",
            correctOption = "B",
            explanation = "'Empty' (boş) kelimesinin zıt anlamlısı 'full' (dolu) sözcüğüdür.",
            illustrationEmoji = "🥛"
        ),
        Grade8TestQuestion(
            id = "lvl5_t3_q7",
            unitTitle = "Antonyms & Opposites",
            questionText = "7. EARLY",
            optionA = "fast",
            optionB = "late",
            optionC = "short",
            optionD = "",
            correctOption = "B",
            explanation = "'Early' (erken) kelimesinin zıt anlamlısı 'late' (geç) sözcüğüdür.",
            illustrationEmoji = "⏰"
        ),
        Grade8TestQuestion(
            id = "lvl5_t3_q8",
            unitTitle = "Antonyms & Opposites",
            questionText = "8. TALL",
            optionA = "short",
            optionB = "small",
            optionC = "slim",
            optionD = "",
            correctOption = "A",
            explanation = "'Tall' (uzun boylu) kelimesinin zıt anlamlısı 'short' (kısa boylu) sözcüğüdür.",
            illustrationEmoji = "🦒"
        ),
        Grade8TestQuestion(
            id = "lvl5_t3_q9",
            unitTitle = "Antonyms & Opposites",
            questionText = "9. NOISY",
            optionA = "calm",
            optionB = "quiet",
            optionC = "slow",
            optionD = "",
            correctOption = "B",
            explanation = "'Noisy' (gürültülü) kelimesinin zıt anlamlısı 'quiet' (sessiz / sakin) sözcüğüdür.",
            illustrationEmoji = "🤫"
        ),
        Grade8TestQuestion(
            id = "lvl5_t3_q10",
            unitTitle = "Antonyms & Opposites",
            questionText = "10. TIGHT",
            optionA = "loose",
            optionB = "thick",
            optionC = "long",
            optionD = "",
            correctOption = "A",
            explanation = "'Tight' (dar / sıkı) kelimesinin zıt anlamlısı 'loose' (bol / gevşek) sözcüğüdür.",
            illustrationEmoji = "👕"
        )
    )

    // =========================================================================
    // TEST 4: Antonyms 4 (10 Questions - 3 options)
    // =========================================================================
    private val test4Questions = listOf(
        Grade8TestQuestion(
            id = "lvl5_t4_q1",
            unitTitle = "Antonyms & Opposites",
            questionText = "1. CLOSED",
            optionA = "empty",
            optionB = "fastened",
            optionC = "open",
            optionD = "",
            correctOption = "C",
            explanation = "'Closed' (kapalı) kelimesinin zıttı 'open' (açık) sözcüğüdür.",
            illustrationEmoji = "🚪"
        ),
        Grade8TestQuestion(
            id = "lvl5_t4_q2",
            unitTitle = "Antonyms & Opposites",
            questionText = "2. BEGIN",
            optionA = "start",
            optionB = "finish",
            optionC = "avoid",
            optionD = "",
            correctOption = "B",
            explanation = "'Begin' (başlamak) fiilinin zıttı 'finish' (bitirmek) fiilidir.",
            illustrationEmoji = "🏁"
        ),
        Grade8TestQuestion(
            id = "lvl5_t4_q3",
            unitTitle = "Antonyms & Opposites",
            questionText = "3. TERRIBLE",
            optionA = "wonderful",
            optionB = "awful",
            optionC = "beautiful",
            optionD = "",
            correctOption = "A",
            explanation = "'Terrible' (korkunç / berbat) kelimesinin zıttı 'wonderful' (harika) sözcüğüdür.",
            illustrationEmoji = "🌟"
        ),
        Grade8TestQuestion(
            id = "lvl5_t4_q4",
            unitTitle = "Antonyms & Opposites",
            questionText = "4. SHORT",
            optionA = "little",
            optionB = "brief",
            optionC = "long",
            optionD = "",
            correctOption = "C",
            explanation = "'Short' (kısa) kelimesinin zıttı 'long' (uzun) sözcüğüdür.",
            illustrationEmoji = "📏"
        ),
        Grade8TestQuestion(
            id = "lvl5_t4_q5",
            unitTitle = "Antonyms & Opposites",
            questionText = "5. FIX",
            optionA = "break",
            optionB = "repair",
            optionC = "mend",
            optionD = "",
            correctOption = "A",
            explanation = "'Fix' (tamir etmek / onarmak) fiilinin zıttı 'break' (kırmak / bozmak) fiilidir.",
            illustrationEmoji = "🔨"
        ),
        Grade8TestQuestion(
            id = "lvl5_t4_q6",
            unitTitle = "Antonyms & Opposites",
            questionText = "6. GUEST",
            optionA = "visitor",
            optionB = "host",
            optionC = "traveler",
            optionD = "",
            correctOption = "B",
            explanation = "'Guest' (misafir / konuk) kelimesinin zıttı 'host' (ev sahibi) sözcüğüdür.",
            illustrationEmoji = "🏡"
        ),
        Grade8TestQuestion(
            id = "lvl5_t4_q7",
            unitTitle = "Antonyms & Opposites",
            questionText = "7. BUY",
            optionA = "sell",
            optionB = "give",
            optionC = "purchase",
            optionD = "",
            correctOption = "A",
            explanation = "'Buy' (satın almak) fiilinin zıttı 'sell' (satmak) fiilidir.",
            illustrationEmoji = "🛍️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t4_q8",
            unitTitle = "Antonyms & Opposites",
            questionText = "8. ANNOY",
            optionA = "irritate",
            optionB = "confuse",
            optionC = "calm",
            optionD = "",
            correctOption = "C",
            explanation = "'Annoy' (rahatsız etmek / kızdırmak) fiilinin zıttı 'calm' (sakinleştirmek) fiilidir.",
            illustrationEmoji = "🧘"
        ),
        Grade8TestQuestion(
            id = "lvl5_t4_q9",
            unitTitle = "Antonyms & Opposites",
            questionText = "9. IMPORTANT",
            optionA = "grand",
            optionB = "weighty",
            optionC = "worthless",
            optionD = "",
            correctOption = "C",
            explanation = "'Important' (önemli / değerli) kelimesinin zıttı 'worthless' (değersiz / önemsiz) sözcüğüdür.",
            illustrationEmoji = "⭐"
        ),
        Grade8TestQuestion(
            id = "lvl5_t4_q10",
            unitTitle = "Antonyms & Opposites",
            questionText = "10. CATCH",
            optionA = "drop",
            optionB = "capture",
            optionC = "receive",
            optionD = "",
            correctOption = "A",
            explanation = "'Catch' (tutmak / yakalamak) fiilinin zıttı 'drop' (elinden bırakmak / düşürmek) fiilidir.",
            illustrationEmoji = "🤲"
        )
    )

    // =========================================================================
    // TEST 5: Antonyms 5 (10 Questions - 3 options)
    // =========================================================================
    private val test5Questions = listOf(
        Grade8TestQuestion(
            id = "lvl5_t5_q1",
            unitTitle = "Antonyms & Opposites",
            questionText = "1. TRUST",
            optionA = "suppose",
            optionB = "know",
            optionC = "doubt",
            optionD = "",
            correctOption = "C",
            explanation = "'Trust' (güvenmek) kelimesinin zıttı 'doubt' (şüphe duymak) sözcüğüdür.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "lvl5_t5_q2",
            unitTitle = "Antonyms & Opposites",
            questionText = "2. AGREE",
            optionA = "differ",
            optionB = "discuss",
            optionC = "attack",
            optionD = "",
            correctOption = "A",
            explanation = "'Agree' (aynı fikirde olmak) fiilinin zıttı 'differ' (farklı düşünmek) fiilidir.",
            illustrationEmoji = "👍"
        ),
        Grade8TestQuestion(
            id = "lvl5_t5_q3",
            unitTitle = "Antonyms & Opposites",
            questionText = "3. ACCOMPLISH",
            optionA = "surrender",
            optionB = "fail",
            optionC = "overcome",
            optionD = "",
            correctOption = "B",
            explanation = "'Accomplish' (başarmak) fiilinin zıttı 'fail' (başarısız olmak) fiilidir.",
            illustrationEmoji = "🎯"
        ),
        Grade8TestQuestion(
            id = "lvl5_t5_q4",
            unitTitle = "Antonyms & Opposites",
            questionText = "4. SHY",
            optionA = "meek",
            optionB = "quiet",
            optionC = "outgoing",
            optionD = "",
            correctOption = "C",
            explanation = "'Shy' (çekingen / utangaç) kelimesinin zıttı 'outgoing' (canayakın / dışadönük) sözcüğüdür.",
            illustrationEmoji = "🌟"
        ),
        Grade8TestQuestion(
            id = "lvl5_t5_q5",
            unitTitle = "Antonyms & Opposites",
            questionText = "5. SOFT",
            optionA = "unkind",
            optionB = "limp",
            optionC = "firm",
            optionD = "",
            correctOption = "C",
            explanation = "'Soft' (yumuşak) kelimesinin zıttı 'firm' (katı / sert / sağlam) sözcüğüdür.",
            illustrationEmoji = "🪵"
        ),
        Grade8TestQuestion(
            id = "lvl5_t5_q6",
            unitTitle = "Antonyms & Opposites",
            questionText = "6. AFRAID",
            optionA = "scared",
            optionB = "fearless",
            optionC = "peaceful",
            optionD = "",
            correctOption = "B",
            explanation = "'Afraid' (korkmuş) kelimesinin zıttı 'fearless' (korkusuz / cesur) sözcüğüdür.",
            illustrationEmoji = "🦸"
        ),
        Grade8TestQuestion(
            id = "lvl5_t5_q7",
            unitTitle = "Antonyms & Opposites",
            questionText = "7. PLEASURE",
            optionA = "boredom",
            optionB = "pain",
            optionC = "comfort",
            optionD = "",
            correctOption = "B",
            explanation = "'Pleasure' (zevk / haz) kelimesinin zıttı 'pain' (acı / keder) sözcüğüdür.",
            illustrationEmoji = "✨"
        ),
        Grade8TestQuestion(
            id = "lvl5_t5_q8",
            unitTitle = "Antonyms & Opposites",
            questionText = "8. INJURE",
            optionA = "heal",
            optionB = "harm",
            optionC = "hate",
            optionD = "",
            correctOption = "A",
            explanation = "'Injure' (yaralamak / incitmek) fiilinin zıttı 'heal' (iyileştirmek) fiilidir.",
            illustrationEmoji = "🩺"
        ),
        Grade8TestQuestion(
            id = "lvl5_t5_q9",
            unitTitle = "Antonyms & Opposites",
            questionText = "9. ENJOY",
            optionA = "disrupt",
            optionB = "dislike",
            optionC = "dispute",
            optionD = "",
            correctOption = "B",
            explanation = "'Enjoy' (zevk almak / sevmek) fiilinin zıttı 'dislike' (hoşlanmamak / sevmemek) fiilidir.",
            illustrationEmoji = "🎶"
        ),
        Grade8TestQuestion(
            id = "lvl5_t5_q10",
            unitTitle = "Antonyms & Opposites",
            questionText = "10. PLAIN",
            optionA = "fancy",
            optionB = "simple",
            optionC = "basic",
            optionD = "",
            correctOption = "A",
            explanation = "'Plain' (sade / gösterişsiz) kelimesinin zıttı 'fancy' (süslü / gösterişli) sözcüğüdür.",
            illustrationEmoji = "🎩"
        )
    )

    // =========================================================================
    // TEST 6: Sentence Completion - Present Continuous 1 (10 Questions - 4 options)
    // =========================================================================
    private val test6Questions = listOf(
        Grade8TestQuestion(
            id = "lvl5_t6_q1",
            unitTitle = "Present Continuous Tense",
            questionText = "1. Right now, James ______ dinner.",
            optionA = "is talking",
            optionB = "is cooking",
            optionC = "is helping",
            optionD = "is doing",
            correctOption = "B",
            explanation = "Akşam yemeği pişirmek ifadesi 'is cooking dinner' şeklinde ifade edilir.",
            illustrationEmoji = "🍳"
        ),
        Grade8TestQuestion(
            id = "lvl5_t6_q2",
            unitTitle = "Present Continuous Tense",
            questionText = "2. Right now, she ______ on the phone.",
            optionA = "is talking",
            optionB = "is wearing",
            optionC = "is having",
            optionD = "is doing",
            correctOption = "A",
            explanation = "Telefonda konuşmak için 'is talking on the phone' kullanılır.",
            illustrationEmoji = "📞"
        ),
        Grade8TestQuestion(
            id = "lvl5_t6_q3",
            unitTitle = "Present Continuous Tense",
            questionText = "3. Right now, I ______ how to drive.",
            optionA = "am being",
            optionB = "am watching",
            optionC = "am turning",
            optionD = "am learning",
            correctOption = "D",
            explanation = "Araba sürmeyi öğrenmek için 'am learning how to drive' kalıbı kullanılır.",
            illustrationEmoji = "🚗"
        ),
        Grade8TestQuestion(
            id = "lvl5_t6_q4",
            unitTitle = "Present Continuous Tense",
            questionText = "4. Right now, you ______ English.",
            optionA = "are studying",
            optionB = "are listening",
            optionC = "are watching",
            optionD = "are eating",
            correctOption = "A",
            explanation = "İngilizce çalışmak 'are studying English' şeklindedir.",
            illustrationEmoji = "📚"
        ),
        Grade8TestQuestion(
            id = "lvl5_t6_q5",
            unitTitle = "Present Continuous Tense",
            questionText = "5. Right now, it ______ outside.",
            optionA = "is warming",
            optionB = "is raining",
            optionC = "is talking",
            optionD = "is making",
            correctOption = "B",
            explanation = "Dışarıda hava durumu için 'it is raining outside' (yağmur yağıyor) denir.",
            illustrationEmoji = "🌧️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t6_q6",
            unitTitle = "Present Continuous Tense",
            questionText = "6. Oscar ______ the laundry right now.",
            optionA = "is making",
            optionB = "is being",
            optionC = "is doing",
            optionD = "is having",
            correctOption = "C",
            explanation = "Çamaşır yıkamak 'do the laundry' kalıbıdır: 'is doing the laundry'.",
            illustrationEmoji = "🧺"
        ),
        Grade8TestQuestion(
            id = "lvl5_t6_q7",
            unitTitle = "Present Continuous Tense",
            questionText = "7. Emily ______ me with my homework right now.",
            optionA = "is thinking",
            optionB = "is helping",
            optionC = "is working",
            optionD = "is making",
            correctOption = "B",
            explanation = "Ödeve yardım etmek 'is helping me with my homework' ile ifade edilir.",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "lvl5_t6_q8",
            unitTitle = "Present Continuous Tense",
            questionText = "8. Right now, Dad ______ a movie.",
            optionA = "is watching",
            optionB = "is helping",
            optionC = "is speaking",
            optionD = "is having",
            correctOption = "A",
            explanation = "Film izlemek 'is watching a movie' fiiliyle söylenir.",
            illustrationEmoji = "🎬"
        ),
        Grade8TestQuestion(
            id = "lvl5_t6_q9",
            unitTitle = "Present Continuous Tense",
            questionText = "9. Mark ______ to India right now.",
            optionA = "is buying",
            optionB = "is making",
            optionC = "is doing",
            optionD = "is traveling",
            correctOption = "D",
            explanation = "Bir ülkeye seyahat etmek 'is traveling to India' şeklinde kullanılır.",
            illustrationEmoji = "✈️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t6_q10",
            unitTitle = "Present Continuous Tense",
            questionText = "10. Henry ______ a picture right now.",
            optionA = "is drawing",
            optionB = "is thinking",
            optionC = "is writing",
            optionD = "is having",
            correctOption = "A",
            explanation = "Resim çizmek 'is drawing a picture' ifadesidir.",
            illustrationEmoji = "🎨"
        )
    )

    // =========================================================================
    // TEST 7: Word Definitions 1 (10 Questions - 3 options)
    // =========================================================================
    private val test7Questions = listOf(
        Grade8TestQuestion(
            id = "lvl5_t7_q1",
            unitTitle = "Word Definitions",
            questionText = "1. LIBRARY",
            optionA = "a place to sleep",
            optionB = "a place to borrow books",
            optionC = "a place to swim",
            optionD = "",
            correctOption = "B",
            explanation = "Library (kütüphane), kitap ödünç alınan yerdir (a place to borrow books).",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "lvl5_t7_q2",
            unitTitle = "Word Definitions",
            questionText = "2. LEMON",
            optionA = "a sour fruit",
            optionB = "a sweet drink",
            optionC = "a red vegetable",
            optionD = "",
            correctOption = "A",
            explanation = "Lemon (limon), sarı renkli ekşi bir meyvedir (a sour fruit).",
            illustrationEmoji = "🍋"
        ),
        Grade8TestQuestion(
            id = "lvl5_t7_q3",
            unitTitle = "Word Definitions",
            questionText = "3. SPRINT",
            optionA = "to walk slowly",
            optionB = "to run fast",
            optionC = "to stand still",
            optionD = "",
            correctOption = "B",
            explanation = "Sprint, kısa mesafede çok hızlı koşmak anlamına gelir (to run fast).",
            illustrationEmoji = "🏃"
        ),
        Grade8TestQuestion(
            id = "lvl5_t7_q4",
            unitTitle = "Word Definitions",
            questionText = "4. KITCHEN",
            optionA = "where you wash a car",
            optionB = "where you buy clothes",
            optionC = "where you cook food",
            optionD = "",
            correctOption = "C",
            explanation = "Kitchen (mutfak), yemek pişirilen yerdir (where you cook food).",
            illustrationEmoji = "🍳"
        ),
        Grade8TestQuestion(
            id = "lvl5_t7_q5",
            unitTitle = "Word Definitions",
            questionText = "5. SUNDAY",
            optionA = "a month",
            optionB = "a day of the week",
            optionC = "a season",
            optionD = "",
            correctOption = "B",
            explanation = "Sunday (Pazar), haftanın bir günüdür (a day of the week).",
            illustrationEmoji = "📅"
        ),
        Grade8TestQuestion(
            id = "lvl5_t7_q6",
            unitTitle = "Word Definitions",
            questionText = "6. WHISPER",
            optionA = "to speak very quietly",
            optionB = "to shout loudly",
            optionC = "to sing happily",
            optionD = "",
            correctOption = "A",
            explanation = "Whisper (fısıldamak), çok alçak bir sesle konuşmaktır (to speak very quietly).",
            illustrationEmoji = "🤫"
        ),
        Grade8TestQuestion(
            id = "lvl5_t7_q7",
            unitTitle = "Word Definitions",
            questionText = "7. BEHIND",
            optionA = "at the back of something",
            optionB = "at the front of something",
            optionC = "inside something",
            optionD = "",
            correctOption = "A",
            explanation = "Behind (arkasında), bir nesnenin arkasında olmayı belirtir (at the back of something).",
            illustrationEmoji = "🔙"
        ),
        Grade8TestQuestion(
            id = "lvl5_t7_q8",
            unitTitle = "Word Definitions",
            questionText = "8. BLANKET",
            optionA = "what keeps you warm in bed",
            optionB = "what you wear on your feet",
            optionC = "what you use to eat soup",
            optionD = "",
            correctOption = "A",
            explanation = "Blanket (battaniye), yatakta sizi sıcak tutan eşyadır (what keeps you warm in bed).",
            illustrationEmoji = "🛏️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t7_q9",
            unitTitle = "Word Definitions",
            questionText = "9. CARPENTER",
            optionA = "a person who flies a plane",
            optionB = "a person who builds with wood",
            optionC = "a person who paints pictures",
            optionD = "",
            correctOption = "B",
            explanation = "Carpenter (marangoz), ahşapla çalışan ustadır (a person who builds with wood).",
            illustrationEmoji = "🪵"
        ),
        Grade8TestQuestion(
            id = "lvl5_t7_q10",
            unitTitle = "Word Definitions",
            questionText = "10. LEAF",
            optionA = "a part of a plant",
            optionB = "a type of rock",
            optionC = "a piece of metal",
            optionD = "",
            correctOption = "A",
            explanation = "Leaf (yaprak), bitkinin fotosentez yapan bir parçasıdır (a part of a plant).",
            illustrationEmoji = "🍃"
        )
    )

    // =========================================================================
    // TEST 8: Sentence Completion - Present Continuous 2 (10 Questions - 4 options)
    // =========================================================================
    private val test8Questions = listOf(
        Grade8TestQuestion(
            id = "lvl5_t8_q1",
            unitTitle = "Present Continuous Tense",
            questionText = "1. Andrew ______ right now. He wants to pass his test tomorrow.",
            optionA = "is sleeping",
            optionB = "is teaching",
            optionC = "is studying",
            optionD = "is eating",
            correctOption = "C",
            explanation = "Yarınki sınavı geçmek istediği için ders çalışıyor olmalıdır: 'is studying'.",
            illustrationEmoji = "📖"
        ),
        Grade8TestQuestion(
            id = "lvl5_t8_q2",
            unitTitle = "Present Continuous Tense",
            questionText = "2. Kline ______ a letter to his parents right now.",
            optionA = "is studying",
            optionB = "is writing",
            optionC = "is speaking",
            optionD = "is singing",
            correctOption = "B",
            explanation = "Aileye mektup yazmak: 'is writing a letter'.",
            illustrationEmoji = "✉️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t8_q3",
            unitTitle = "Present Continuous Tense",
            questionText = "3. Right now, William ______ dinner for his family.",
            optionA = "is reading",
            optionB = "is talking",
            optionC = "is doing",
            optionD = "is cooking",
            correctOption = "D",
            explanation = "Ailesi için akşam yemeği pişirmek: 'is cooking dinner'.",
            illustrationEmoji = "🍳"
        ),
        Grade8TestQuestion(
            id = "lvl5_t8_q4",
            unitTitle = "Present Continuous Tense",
            questionText = "4. Teresa and Jon ______ soccer right now.",
            optionA = "are talking",
            optionB = "are writing",
            optionC = "are playing",
            optionD = "are making",
            correctOption = "C",
            explanation = "Futbol oynamak: 'are playing soccer'.",
            illustrationEmoji = "⚽"
        ),
        Grade8TestQuestion(
            id = "lvl5_t8_q5",
            unitTitle = "Present Continuous Tense",
            questionText = "5. Right now, Marion ______ a new car.",
            optionA = "is running",
            optionB = "is sleeping",
            optionC = "is buying",
            optionD = "is watching",
            correctOption = "C",
            explanation = "Yeni bir araba satın almak: 'is buying a new car'.",
            illustrationEmoji = "🚗"
        ),
        Grade8TestQuestion(
            id = "lvl5_t8_q6",
            unitTitle = "Present Continuous Tense",
            questionText = "6. Right now, Natasha and I ______. The water feels good!",
            optionA = "are running",
            optionB = "are studying",
            optionC = "are helping",
            optionD = "are swimming",
            correctOption = "D",
            explanation = "Suyun iyi hissettirdiği ortamda yüzülür: 'are swimming'.",
            illustrationEmoji = "🏊"
        ),
        Grade8TestQuestion(
            id = "lvl5_t8_q7",
            unitTitle = "Present Continuous Tense",
            questionText = "7. Right now, Marcel ______ with his dog.",
            optionA = "is trying",
            optionB = "is playing",
            optionC = "is making",
            optionD = "is having",
            correctOption = "B",
            explanation = "Köpeğiyle oynamak: 'is playing with his dog'.",
            illustrationEmoji = "🐕"
        ),
        Grade8TestQuestion(
            id = "lvl5_t8_q8",
            unitTitle = "Present Continuous Tense",
            questionText = "8. Tommy and I ______ to a party on Saturday.",
            optionA = "are dancing",
            optionB = "are having",
            optionC = "are going",
            optionD = "are making",
            correctOption = "C",
            explanation = "Cumartesi günü partiye gitmek: 'are going to a party'.",
            illustrationEmoji = "🎉"
        ),
        Grade8TestQuestion(
            id = "lvl5_t8_q9",
            unitTitle = "Present Continuous Tense",
            questionText = "9. The baby ______ right now. Don’t wake her up!",
            optionA = "is sleeping",
            optionB = "is walking",
            optionC = "is speaking",
            optionD = "is crying",
            correctOption = "A",
            explanation = "'Don't wake her up' (onu uyandırma) uyarısı bebeğin uyuduğunu gösterir: 'is sleeping'.",
            illustrationEmoji = "😴"
        ),
        Grade8TestQuestion(
            id = "lvl5_t8_q10",
            unitTitle = "Present Continuous Tense",
            questionText = "10. You ______ English now.",
            optionA = "are drawing",
            optionB = "are studying",
            optionC = "are eating",
            optionD = "are having",
            correctOption = "B",
            explanation = "İngilizce çalışmak: 'are studying English now'.",
            illustrationEmoji = "📚"
        )
    )

    // =========================================================================
    // TEST 9: Past Simple Tense (10 Questions - 4 options)
    // =========================================================================
    private val test9Questions = listOf(
        Grade8TestQuestion(
            id = "lvl5_t9_q1",
            unitTitle = "Past Simple Tense",
            questionText = "1. Esteban ______ to the playground yesterday.",
            optionA = "went",
            optionB = "had",
            optionC = "made",
            optionD = "cried",
            correctOption = "A",
            explanation = "Dün oyun alanına gitti (go fiilinin geçmiş hali 'went').",
            illustrationEmoji = "🛝"
        ),
        Grade8TestQuestion(
            id = "lvl5_t9_q2",
            unitTitle = "Past Simple Tense",
            questionText = "2. Rachel ______ a new computer yesterday.",
            optionA = "taught",
            optionB = "learned",
            optionC = "bought",
            optionD = "worked",
            correctOption = "C",
            explanation = "Dün yeni bir bilgisayar satın aldı (buy fiilinin geçmiş hali 'bought').",
            illustrationEmoji = "💻"
        ),
        Grade8TestQuestion(
            id = "lvl5_t9_q3",
            unitTitle = "Past Simple Tense",
            questionText = "3. Molly ______ waffles for breakfast yesterday.",
            optionA = "read",
            optionB = "ate",
            optionC = "took",
            optionD = "talked",
            correctOption = "B",
            explanation = "Kahvaltıda waffle yedi (eat fiilinin geçmiş hali 'ate').",
            illustrationEmoji = "🧇"
        ),
        Grade8TestQuestion(
            id = "lvl5_t9_q4",
            unitTitle = "Past Simple Tense",
            questionText = "4. Yesterday, Connor ______ a new word.",
            optionA = "bought",
            optionB = "took",
            optionC = "learned",
            optionD = "ate",
            correctOption = "C",
            explanation = "Yeni bir kelime öğrendi (learn fiilinin geçmiş hali 'learned').",
            illustrationEmoji = "🧠"
        ),
        Grade8TestQuestion(
            id = "lvl5_t9_q5",
            unitTitle = "Past Simple Tense",
            questionText = "5. Last week, Kerry ______ pasta for dinner.",
            optionA = "cooked",
            optionB = "spoke",
            optionC = "learned",
            optionD = "took",
            correctOption = "A",
            explanation = "Akşam yemeğinde makarna pişirdi (cook fiilinin geçmiş hali 'cooked').",
            illustrationEmoji = "🍝"
        ),
        Grade8TestQuestion(
            id = "lvl5_t9_q6",
            unitTitle = "Past Simple Tense",
            questionText = "6. Casey ______ a dog when he was a little boy.",
            optionA = "ate",
            optionB = "was",
            optionC = "made",
            optionD = "had",
            correctOption = "D",
            explanation = "Küçük bir çocukken köpeği vardı (have fiilinin geçmiş hali 'had').",
            illustrationEmoji = "🐕"
        ),
        Grade8TestQuestion(
            id = "lvl5_t9_q7",
            unitTitle = "Past Simple Tense",
            questionText = "7. I ______ to go to the beach yesterday.",
            optionA = "was",
            optionB = "watched",
            optionC = "wanted",
            optionD = "listened",
            correctOption = "C",
            explanation = "Plaja gitmek istedim (want fiilinin geçmiş hali 'wanted').",
            illustrationEmoji = "🏖️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t9_q8",
            unitTitle = "Past Simple Tense",
            questionText = "8. Emily’s cat ______ away last month.",
            optionA = "had",
            optionB = "studied",
            optionC = "ran",
            optionD = "talked",
            correctOption = "C",
            explanation = "Geçen ay evden kaçtı ('ran away').",
            illustrationEmoji = "🐈"
        ),
        Grade8TestQuestion(
            id = "lvl5_t9_q9",
            unitTitle = "Past Simple Tense",
            questionText = "9. It ______ a lot during last week’s storm.",
            optionA = "rained",
            optionB = "talked",
            optionC = "learned",
            optionD = "took",
            correctOption = "A",
            explanation = "Fırtına boyunca çok yağmur yağdı (rain fiilinin geçmiş hali 'rained').",
            illustrationEmoji = "⛈️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t9_q10",
            unitTitle = "Past Simple Tense",
            questionText = "10. Yesterday, Will ______ to his mother on the telephone.",
            optionA = "was",
            optionB = "had",
            optionC = "walked",
            optionD = "talked",
            correctOption = "D",
            explanation = "Annesiyle telefonda konuştu (talk fiilinin geçmiş hali 'talked').",
            illustrationEmoji = "📱"
        )
    )

    // =========================================================================
    // TEST 10: Word Definitions 2 (10 Questions - 3 options)
    // =========================================================================
    private val test10Questions = listOf(
        Grade8TestQuestion(
            id = "lvl5_t10_q1",
            unitTitle = "Word Definitions",
            questionText = "1. NECKLACE",
            optionA = "a type of jewelry",
            optionB = "a type of clothing",
            optionC = "a type of food",
            optionD = "",
            correctOption = "A",
            explanation = "Necklace (kolye), boyna takılan bir mücevher / takı türüdür (a type of jewelry).",
            illustrationEmoji = "📿"
        ),
        Grade8TestQuestion(
            id = "lvl5_t10_q2",
            unitTitle = "Word Definitions",
            questionText = "2. GLASSES",
            optionA = "help you walk",
            optionB = "help you see",
            optionC = "help you talk",
            optionD = "",
            correctOption = "B",
            explanation = "Glasses (gözlük), daha iyi görmenize yardımcı olur (help you see).",
            illustrationEmoji = "👓"
        ),
        Grade8TestQuestion(
            id = "lvl5_t10_q3",
            unitTitle = "Word Definitions",
            questionText = "3. FLOWER",
            optionA = "a type of book",
            optionB = "a type of food",
            optionC = "a type of plant",
            optionD = "",
            correctOption = "C",
            explanation = "Flower (çiçek), renkli ve kokulu bir bitki türüdür (a type of plant).",
            illustrationEmoji = "🌹"
        ),
        Grade8TestQuestion(
            id = "lvl5_t10_q4",
            unitTitle = "Word Definitions",
            questionText = "4. ENGLISH",
            optionA = "is a language",
            optionB = "is a country",
            optionC = "is a food",
            optionD = "",
            correctOption = "A",
            explanation = "English (İngilizce), dünya çapında konuşulan bir dildir (is a language).",
            illustrationEmoji = "🗣️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t10_q5",
            unitTitle = "Word Definitions",
            questionText = "5. AGREE",
            optionA = "to say no",
            optionB = "to say yes",
            optionC = "to be unsure",
            optionD = "",
            correctOption = "B",
            explanation = "Agree (aynı fikirde olmak), onaylamak / evet demektir (to say yes).",
            illustrationEmoji = "👍"
        ),
        Grade8TestQuestion(
            id = "lvl5_t10_q6",
            unitTitle = "Word Definitions",
            questionText = "6. CENTER",
            optionA = "the end",
            optionB = "the start",
            optionC = "the middle",
            optionD = "",
            correctOption = "C",
            explanation = "Center (merkez), orta nokta / merkez demektir (the middle).",
            illustrationEmoji = "🎯"
        ),
        Grade8TestQuestion(
            id = "lvl5_t10_q7",
            unitTitle = "Word Definitions",
            questionText = "7. EQUAL",
            optionA = "a large amount",
            optionB = "the same amount",
            optionC = "a small amount",
            optionD = "",
            correctOption = "B",
            explanation = "Equal (eşit), birbiriyle aynı miktarda / ölçüde olandır (the same amount).",
            illustrationEmoji = "⚖️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t10_q8",
            unitTitle = "Word Definitions",
            questionText = "8. AID",
            optionA = "to help",
            optionB = "to go",
            optionC = "to see",
            optionD = "",
            correctOption = "A",
            explanation = "Aid (yardım etmek), birine destek sağlamaktır (to help).",
            illustrationEmoji = "🤝"
        ),
        Grade8TestQuestion(
            id = "lvl5_t10_q9",
            unitTitle = "Word Definitions",
            questionText = "9. COFFEE",
            optionA = "a candy",
            optionB = "an evening meal",
            optionC = "a warm drink",
            optionD = "",
            correctOption = "C",
            explanation = "Coffee (kahve), sevilen sıcak bir içecektir (a warm drink).",
            illustrationEmoji = "☕"
        ),
        Grade8TestQuestion(
            id = "lvl5_t10_q10",
            unitTitle = "Word Definitions",
            questionText = "10. BIND",
            optionA = "to make new",
            optionB = "to cook",
            optionC = "to tie up",
            optionD = "",
            correctOption = "C",
            explanation = "Bind (bağlamak / tutturmak), sıkıca bağlamaktır (to tie up).",
            illustrationEmoji = "🪢"
        )
    )

    // =========================================================================
    // TEST 11: Word Definitions 3 (10 Questions - 3 options)
    // =========================================================================
    private val test11Questions = listOf(
        Grade8TestQuestion(
            id = "lvl5_t11_q1",
            unitTitle = "Word Definitions",
            questionText = "1. BREAD",
            optionA = "a kind of food",
            optionB = "a kind of drink",
            optionC = "a kind of meal",
            optionD = "",
            correctOption = "A",
            explanation = "Bread (ekmek), temel bir unlu yiyecek çeşididir (a kind of food).",
            illustrationEmoji = "🍞"
        ),
        Grade8TestQuestion(
            id = "lvl5_t11_q2",
            unitTitle = "Word Definitions",
            questionText = "2. CLEAR",
            optionA = "something dirty",
            optionB = "something see through",
            optionC = "something old",
            optionD = "",
            correctOption = "B",
            explanation = "Clear (şeffaf / saydam), arkası rahatça görülebilendir (something see through).",
            illustrationEmoji = "🪟"
        ),
        Grade8TestQuestion(
            id = "lvl5_t11_q3",
            unitTitle = "Word Definitions",
            questionText = "3. GIANT",
            optionA = "very small",
            optionB = "very large",
            optionC = "very clean",
            optionD = "",
            correctOption = "B",
            explanation = "Giant (dev / devasa), çok büyük boyuttadır (very large).",
            illustrationEmoji = "🌲"
        ),
        Grade8TestQuestion(
            id = "lvl5_t11_q4",
            unitTitle = "Word Definitions",
            questionText = "4. CHINESE",
            optionA = "is a state",
            optionB = "is a flag",
            optionC = "is a language",
            optionD = "",
            correctOption = "C",
            explanation = "Chinese (Çince), dünya çapında konuşulan bir dildir (is a language).",
            illustrationEmoji = "🇨🇳"
        ),
        Grade8TestQuestion(
            id = "lvl5_t11_q5",
            unitTitle = "Word Definitions",
            questionText = "5. JANUARY",
            optionA = "a month",
            optionB = "a year",
            optionC = "a week",
            optionD = "",
            correctOption = "A",
            explanation = "January (Ocak), takvim yılının ilk ayıdır (a month).",
            illustrationEmoji = "📅"
        ),
        Grade8TestQuestion(
            id = "lvl5_t11_q6",
            unitTitle = "Word Definitions",
            questionText = "6. HEAVY",
            optionA = "not strong",
            optionB = "not big",
            optionC = "not light",
            optionD = "",
            correctOption = "C",
            explanation = "Heavy (ağır), hafif olmayan nesnedir (not light).",
            illustrationEmoji = "🏋️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t11_q7",
            unitTitle = "Word Definitions",
            questionText = "7. TINY",
            optionA = "very big",
            optionB = "very heavy",
            optionC = "very small",
            optionD = "",
            correctOption = "C",
            explanation = "Tiny (minik / küçücük), çok küçük boyuttadır (very small).",
            illustrationEmoji = "🐞"
        ),
        Grade8TestQuestion(
            id = "lvl5_t11_q8",
            unitTitle = "Word Definitions",
            questionText = "8. REMOVE",
            optionA = "to begin",
            optionB = "to take away",
            optionC = "to end",
            optionD = "",
            correctOption = "B",
            explanation = "Remove (kaldırmak / çıkarmak), bir şeyi uzaklaştırmaktır (to take away).",
            illustrationEmoji = "🧹"
        ),
        Grade8TestQuestion(
            id = "lvl5_t11_q9",
            unitTitle = "Word Definitions",
            questionText = "9. MALL",
            optionA = "a place to shop",
            optionB = "a place to pray",
            optionC = "a place to play",
            optionD = "",
            correctOption = "A",
            explanation = "Mall (alışveriş merkezi), alışveriş yapılan büyük alandır (a place to shop).",
            illustrationEmoji = "🛍️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t11_q10",
            unitTitle = "Word Definitions",
            questionText = "10. CHEF",
            optionA = "someone who drives",
            optionB = "someone who teaches",
            optionC = "someone who cooks",
            optionD = "",
            correctOption = "C",
            explanation = "Chef (şef / aşçı), profesyonelce yemek pişiren kişidir (someone who cooks).",
            illustrationEmoji = "👨‍🍳"
        )
    )

    // =========================================================================
    // TEST 12: Word Definitions 4 (10 Questions - 3 options)
    // =========================================================================
    private val test12Questions = listOf(
        Grade8TestQuestion(
            id = "lvl5_t12_q1",
            unitTitle = "Word Definitions",
            questionText = "1. THEATER",
            optionA = "a place to watch movies",
            optionB = "a place to read",
            optionC = "a place to shop",
            optionD = "",
            correctOption = "A",
            explanation = "Theater (sinema / tiyatro), film ve oyun izlenen yerdir (a place to watch movies).",
            illustrationEmoji = "🎭"
        ),
        Grade8TestQuestion(
            id = "lvl5_t12_q2",
            unitTitle = "Word Definitions",
            questionText = "2. VANILLA",
            optionA = "a drink",
            optionB = "a flavor",
            optionC = "a game",
            optionD = "",
            correctOption = "B",
            explanation = "Vanilla (vanilya), tatlılara katılan lezzetli bir aromadır (a flavor).",
            illustrationEmoji = "🍦"
        ),
        Grade8TestQuestion(
            id = "lvl5_t12_q3",
            unitTitle = "Word Definitions",
            questionText = "3. TOSS",
            optionA = "to drive",
            optionB = "to go",
            optionC = "to throw",
            optionD = "",
            correctOption = "C",
            explanation = "Toss (fırlatmak / hafifçe atmak), havaya atmaktır (to throw).",
            illustrationEmoji = "🎾"
        ),
        Grade8TestQuestion(
            id = "lvl5_t12_q4",
            unitTitle = "Word Definitions",
            questionText = "4. SOUR",
            optionA = "a taste",
            optionB = "a smell",
            optionC = "a food",
            optionD = "",
            correctOption = "A",
            explanation = "Sour (ekşi), limon gibi gıdaların sahip olduğu tattır (a taste).",
            illustrationEmoji = "🍏"
        ),
        Grade8TestQuestion(
            id = "lvl5_t12_q5",
            unitTitle = "Word Definitions",
            questionText = "5. DECEMBER",
            optionA = "a week",
            optionB = "a day",
            optionC = "a month",
            optionD = "",
            correctOption = "C",
            explanation = "December (Aralık), kış mevsiminin ilk ayıdır (a month).",
            illustrationEmoji = "❄️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t12_q6",
            unitTitle = "Word Definitions",
            questionText = "6. STREET",
            optionA = "where you drive",
            optionB = "where you cook",
            optionC = "where you teach",
            optionD = "",
            correctOption = "A",
            explanation = "Street (sokak / cadde), araçların sürüldüğü yoldur (where you drive).",
            illustrationEmoji = "🛣️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t12_q7",
            unitTitle = "Word Definitions",
            questionText = "7. ABOVE",
            optionA = "in a lower place",
            optionB = "in a higher place",
            optionC = "in the middle",
            optionD = "",
            correctOption = "B",
            explanation = "Above (üstünde / yukarıda), daha yüksek bir konumda olandır (in a higher place).",
            illustrationEmoji = "⬆️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t12_q8",
            unitTitle = "Word Definitions",
            questionText = "8. BELOW",
            optionA = "in a lower place",
            optionB = "in a higher place",
            optionC = "in the middle",
            optionD = "",
            correctOption = "A",
            explanation = "Below (altında / aşağıda), daha alçak bir konumda olandır (in a lower place).",
            illustrationEmoji = "⬇️"
        ),
        Grade8TestQuestion(
            id = "lvl5_t12_q9",
            unitTitle = "Word Definitions",
            questionText = "9. BARN",
            optionA = "where animals live",
            optionB = "where plants grow",
            optionC = "where people live",
            optionD = "",
            correctOption = "A",
            explanation = "Barn (ahır / samanlık), çiftlik hayvanlarının barındığı yerdir (where animals live).",
            illustrationEmoji = "🚜"
        ),
        Grade8TestQuestion(
            id = "lvl5_t12_q10",
            unitTitle = "Word Definitions",
            questionText = "10. STICK",
            optionA = "a piece of a flower",
            optionB = "a piece of a tree",
            optionC = "a piece of food",
            optionD = "",
            correctOption = "B",
            explanation = "Stick (çubuk / dal parçası), ağaçtan düşen odun parçasıdır (a piece of a tree).",
            illustrationEmoji = "🪵"
        )
    )

    val tests: List<Grade8Test> = listOf(
        Grade8Test(
            testNumber = 1,
            title = "Test 1: Antonyms (Zıt Anlamlılar 1)",
            description = "Temel Sıfatlar ve Durumlar (10 Soru)",
            questions = test1Questions
        ),
        Grade8Test(
            testNumber = 2,
            title = "Test 2: Antonyms (Zıt Anlamlılar 2)",
            description = "Niteleme ve Karşıtlık Sıfatları (10 Soru)",
            questions = test2Questions
        ),
        Grade8Test(
            testNumber = 3,
            title = "Test 3: Antonyms (Zıt Anlamlılar 3)",
            description = "Fiziksel Özellikler ve Ölçüler (10 Soru)",
            questions = test3Questions
        ),
        Grade8Test(
            testNumber = 4,
            title = "Test 4: Antonyms (Zıt Anlamlılar 4)",
            description = "Eylemler ve Kavramsal Zıtlıklar (10 Soru)",
            questions = test4Questions
        ),
        Grade8Test(
            testNumber = 5,
            title = "Test 5: Antonyms (Zıt Anlamlılar 5)",
            description = "Kişilik, Güven ve Sosyal İfadeler (10 Soru)",
            questions = test5Questions
        ),
        Grade8Test(
            testNumber = 6,
            title = "Test 6: Present Continuous (Cümle Tamamlama 1)",
            description = "Şimdiki Zaman Günlük Eylemler (10 Soru)",
            questions = test6Questions
        ),
        Grade8Test(
            testNumber = 7,
            title = "Test 7: Word Definitions (Kelime Tanımları 1)",
            description = "Mekânlar, Meslekler ve Eşyalar (10 Soru)",
            questions = test7Questions
        ),
        Grade8Test(
            testNumber = 8,
            title = "Test 8: Present Continuous (Cümle Tamamlama 2)",
            description = "Aktiviteler ve Anlık Fiiller (10 Soru)",
            questions = test8Questions
        ),
        Grade8Test(
            testNumber = 9,
            title = "Test 9: Past Simple (Geçmiş Zaman)",
            description = "Geçmiş Eylemler ve Anılar (10 Soru)",
            questions = test9Questions
        ),
        Grade8Test(
            testNumber = 10,
            title = "Test 10: Word Definitions (Kelime Tanımları 2)",
            description = "Aksesuarlar, Kavramlar ve İçecekler (10 Soru)",
            questions = test10Questions
        ),
        Grade8Test(
            testNumber = 11,
            title = "Test 11: Word Definitions (Kelime Tanımları 3)",
            description = "Gıdalar, Aylar ve Mekânlar (10 Soru)",
            questions = test11Questions
        ),
        Grade8Test(
            testNumber = 12,
            title = "Test 12: Word Definitions (Kelime Tanımları 4)",
            description = "Yönler, Tatlar ve Günlük Nesneler (10 Soru)",
            questions = test12Questions
        )
    )
}
