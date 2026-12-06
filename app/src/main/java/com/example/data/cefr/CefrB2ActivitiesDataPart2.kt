package com.example.data.cefr

import com.example.data.model.BlankFillItem
import com.example.data.model.Grade8TestQuestion
import com.example.data.model.InlineChoiceItem

/**
 * CEFR B2 Activities Data Part 2:
 * Topic 3: News and media (cefr_b2_t03)
 */

// ============================================================================
// TOPIC 3: News and media (cefr_b2_t03)
// ============================================================================

val b2Topic3BlankFill1WordBank = listOf(
    "anchor", "breaking news", "censorship", "correspondent", "editorial", "headlines", "live coverage", "sensationalist", "small ads", "viewers"
)

val b2Topic3BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b2_t03_bf1_1",
        label = "Cümle 1",
        beforeBlank = "The main studio ",
        afterBlank = " read the lead story before turning to the correspondent in Madrid.",
        correctAnswer = "anchor",
        hintTr = "ana haber sunucusu / haber spikeri",
        emoji = "🎙️"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf1_2",
        label = "Cümle 2",
        beforeBlank = "Millions of international ",
        afterBlank = " tuned in via satellite to watch the opening ceremony of the Olympics.",
        correctAnswer = "viewers",
        hintTr = "televizyon izleyicileri",
        emoji = "📺"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf1_3",
        label = "Cümle 3",
        beforeBlank = "News channels immediately flashed the red ",
        afterBlank = " banner across the lower third of the screen.",
        correctAnswer = "breaking news",
        hintTr = "son dakika haberi",
        emoji = "🚨"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf1_4",
        label = "Cümle 4",
        beforeBlank = "The front-page ",
        afterBlank = " announced a historic peace accord signed by both heads of state.",
        correctAnswer = "headlines",
        hintTr = "manşetler / gazete başlıkları",
        emoji = "📰"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf1_5",
        label = "Cümle 5",
        beforeBlank = "The daily paper’s lead ",
        afterBlank = " criticized municipal spending on decorative fountains instead of public schools.",
        correctAnswer = "editorial",
        hintTr = "başyazı / editör yazısı",
        emoji = "✍️"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf1_6",
        label = "Cümle 6",
        beforeBlank = "He scanned the classified section of the regional journal to browse the ",
        afterBlank = " for second-hand furniture.",
        correctAnswer = "small ads",
        hintTr = "küçük ilanlar / seri ilanlar",
        emoji = "🏷️"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf1_7",
        label = "Cümle 7",
        beforeBlank = "Authoritarian regimes often enforce strict press ",
        afterBlank = " to prevent citizens from learning about civil unrest.",
        correctAnswer = "censorship",
        hintTr = "sansür / yayın yasağı",
        emoji = "🚫"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf1_8",
        label = "Cümle 8",
        beforeBlank = "The tabloid was condemned by the press council for publishing ",
        afterBlank = " claims without forensic backing.",
        correctAnswer = "sensationalist",
        hintTr = "sansasyonel / kışkırtıcı / abartılı",
        emoji = "💥"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf1_9",
        label = "Cümle 9",
        beforeBlank = "Cable television crews provided uninterrupted ",
        afterBlank = " from the scene of the refinery fire.",
        correctAnswer = "live coverage",
        hintTr = "canlı yayın akışı",
        emoji = "🔴"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf1_10",
        label = "Cümle 10",
        beforeBlank = "The senior diplomatic ",
        afterBlank = " reported live from outside the United Nations headquarters in New York.",
        correctAnswer = "correspondent",
        hintTr = "muhabir (özel bir bölgeden bildiren)",
        emoji = "📹"
    )
)

val b2Topic3BlankFill2WordBank = listOf(
    "broadcast", "column", "current affairs", "feature", "front page", "media outlets", "press release", "ratings", "talk show", "unbiased"
)

val b2Topic3BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b2_t03_bf2_1",
        label = "Cümle 1",
        beforeBlank = "National stations agreed to ",
        afterBlank = " the prime minister's annual address across all public channels.",
        correctAnswer = "broadcast",
        hintTr = "yayınlamak / ekranlara getirmek",
        emoji = "📡"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf2_2",
        label = "Cümle 2",
        beforeBlank = "The veteran celebrity interviewer welcomed two Hollywood directors onto his weekly ",
        afterBlank = ".",
        correctAnswer = "talk show",
        hintTr = "sohbet programı / mülakat programı",
        emoji = "🛋️"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf2_3",
        label = "Cümle 3",
        beforeBlank = "The detective drama earned record-breaking ",
        afterBlank = " during its thrilling season finale.",
        correctAnswer = "ratings",
        hintTr = "izlenme oranları / reytingler",
        emoji = "📊"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf2_4",
        label = "Cümle 4",
        beforeBlank = "University professors regularly appear on the ",
        afterBlank = " programme to debate diplomatic disputes.",
        correctAnswer = "current affairs",
        hintTr = "güncel olaylar / gündem (programı)",
        emoji = "🌐"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf2_5",
        label = "Cümle 5",
        beforeBlank = "The palace distributed an urgent ",
        afterBlank = " denying the speculative rumors published in morning tabloids.",
        correctAnswer = "press release",
        hintTr = "basın bülteni / resmî basın açıklaması",
        emoji = "📜"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf2_6",
        label = "Cümle 6",
        beforeBlank = "He writes a witty cultural ",
        afterBlank = " that appears in every Sunday issue of the magazine.",
        correctAnswer = "column",
        hintTr = "köşe yazısı",
        emoji = "📑"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf2_7",
        label = "Cümle 7",
        beforeBlank = "The investigative team published an eight-page ",
        afterBlank = " tracing the environmental recovery of the wetland delta.",
        correctAnswer = "feature",
        hintTr = "özel dosya / kapsamlı inceleme yazısı",
        emoji = "🔍"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf2_8",
        label = "Cümle 8",
        beforeBlank = "A photograph of the rescued miners occupied the entire ",
        afterBlank = " of every national newspaper.",
        correctAnswer = "front page",
        hintTr = "birinci sayfa / gazetenin ilk sayfası",
        emoji = "🗞️"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf2_9",
        label = "Cümle 9",
        beforeBlank = "Major ",
        afterBlank = " across five continents shared satellite links to cover the international climate summit.",
        correctAnswer = "media outlets",
        hintTr = "medya kuruluşları / yayın organları",
        emoji = "🏢"
    ),
    BlankFillItem(
        id = "cefr_b2_t03_bf2_10",
        label = "Cümle 10",
        beforeBlank = "Public broadcasting charters require state reporters to maintain an ",
        afterBlank = " perspective when covering general elections.",
        correctAnswer = "unbiased",
        hintTr = "tarafsız / objektif",
        emoji = "🔍"
    )
)

val b2Topic3InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "The studio ",
        optionA = "anchor",
        optionB = "listener",
        correctOption = "anchor",
        suffix = " introduced the evening bulletin and handed over to reporters on location.",
        emoji = "🎙️",
        promptHint = "ana haber bülteni sunucusu / haber spikeri",
        translation = "Stüdyo haber spikeri akşam bültenini sundu ve sözü olay yerindeki muhabirlere devretti."
    ),
    InlineChoiceItem(
        prefix = "Foreign ",
        optionA = "correspondents",
        optionB = "tabloids",
        correctOption = "correspondents",
        suffix = " stationed in the capital provided real-time reports about the peaceful protests.",
        emoji = "📹",
        promptHint = "muhabirler (özel bölgeden bildiren)",
        translation = "Başkentte konuşlu yabancı muhabirler barışçıl protestolar hakkında anlık haberler aktardılar."
    ),
    InlineChoiceItem(
        prefix = "More than two million television ",
        optionA = "viewers",
        optionB = "listeners",
        correctOption = "viewers",
        suffix = " tuned in to watch the live presidential debate.",
        emoji = "📺",
        promptHint = "televizyon izleyicileri",
        translation = "İki milyondan fazla televizyon izleyicisi canlı başkanlık münazarasını izlemek için ekran başına geçti."
    ),
    InlineChoiceItem(
        prefix = "Broadcasting networks interrupted scheduled programming to announce alarming ",
        optionA = "breaking news",
        optionB = "small ads",
        correctOption = "breaking news",
        suffix = " about the earthquake.",
        emoji = "🚨",
        promptHint = "son dakika haberi",
        translation = "Yayın ağları, depremle ilgili endişe verici son dakika haberlerini duyurmak için yayın akışını kesti."
    ),
    InlineChoiceItem(
        prefix = "Television channels survive financially by selling advertising slots for commercial ",
        optionA = "commercials",
        optionB = "headlines",
        correctOption = "commercials",
        suffix = " between popular shows.",
        emoji = "📢",
        promptHint = "televizyon reklamları",
        translation = "Televizyon kanalları, popüler programlar arasında ticari reklam kuşakları satarak finansal varlıklarını sürdürürler."
    ),
    InlineChoiceItem(
        prefix = "The controversial political scandal made the main ",
        optionA = "headlines",
        optionB = "ratings",
        correctOption = "headlines",
        suffix = " in every national newspaper this morning.",
        emoji = "📰",
        promptHint = "manşetler / ana başlıklar",
        translation = "Tartışmalı siyasi skandal bu sabah her ulusal gazetenin ana manşetlerinde yer aldı."
    ),
    InlineChoiceItem(
        prefix = "The national daily published a signed ",
        optionA = "editorial",
        optionB = "small ad",
        correctOption = "editorial",
        suffix = " representing the collective stance of the newspaper's board.",
        emoji = "✍️",
        promptHint = "başyazı / editör yazısı",
        translation = "Ulusal günlük gazete, gazete kurulunun ortak duruşunu temsil eden imzalı bir başyazı yayımladı."
    ),
    InlineChoiceItem(
        prefix = "He checked the back pages of the weekly gazette to read the ",
        optionA = "small ads",
        optionB = "editorials",
        correctOption = "small ads",
        suffix = " for cheap used cars.",
        emoji = "🏷️",
        promptHint = "küçük ilanlar / seri ilanlar",
        translation = "Ucuz ikinci el arabalara yönelik küçük ilanları okumak için haftalık gazetenin arka sayfalarını kontrol etti."
    ),
    InlineChoiceItem(
        prefix = "The government imposed strict communication ",
        optionA = "censorship",
        optionB = "ratings",
        correctOption = "censorship",
        suffix = " to prevent independent media outlets from broadcasting uncensored footage.",
        emoji = "🚫",
        promptHint = "sansür / yayın kısıtlaması",
        translation = "Hükümet, bağımsız medya organlarının sansürsüz görüntüler yayımlamasını engellemek için sıkı iletişim sansürü uyguladı."
    ),
    InlineChoiceItem(
        prefix = "Celebrity gossip magazines love publishing ",
        optionA = "sensationalist",
        optionB = "unbiased",
        correctOption = "sensationalist",
        suffix = " headlines designed to provoke shock rather than state pure facts.",
        emoji = "💥",
        promptHint = "sansasyonel / kışkırtıcı / abartılı",
        translation = "Ünlü dedikodu dergileri, saf gerçekleri aktarmaktan ziyade şok yaratmak için tasarlanmış sansasyonel manşetler yayımlamaya bayılır."
    )
)

val b2Topic3InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "Our regional radio station broadcasts programs tailored specifically to keep the morning ",
        optionA = "listeners",
        optionB = "viewers",
        correctOption = "listeners",
        suffix = " engaged during their commute.",
        emoji = "📻",
        promptHint = "radyo dinleyicileri",
        translation = "Bölgesel radyo istasyonumuz sabah dinleyicilerini işe gidiş-geliş sırasında meşgul tutmak için özel olarak tasarlanmış programlar yayımlar."
    ),
    InlineChoiceItem(
        prefix = "Sports channels provided continuous ",
        optionA = "live coverage",
        optionB = "small ads",
        correctOption = "live coverage",
        suffix = " of the final tennis match directly from Centre Court.",
        emoji = "🔴",
        promptHint = "canlı yayın akışı",
        translation = "Spor kanalları doğrudan Merkez Kort'tan final tenis maçının kesintisiz canlı yayınını sundu."
    ),
    InlineChoiceItem(
        prefix = "The prime minister appeared as a guest on a late-night ",
        optionA = "talk show",
        optionB = "weather forecast",
        correctOption = "talk show",
        suffix = " to discuss his personal hobbies.",
        emoji = "🛋️",
        promptHint = "sohbet programı / mülakat programı",
        translation = "Başbakan, kişisel hobilerini tartışmak üzere gece geç saatlerdeki bir sohbet programına konuk olarak katıldı."
    ),
    InlineChoiceItem(
        prefix = "The television network canceled the weekly sitcom because of plummeting viewer ",
        optionA = "ratings",
        optionB = "censorship",
        correctOption = "ratings",
        suffix = ".",
        emoji = "📊",
        promptHint = "izlenme oranları / reytingler",
        translation = "Televizyon ağı, düşen izleyici reytingleri nedeniyle haftalık durum komedisini yayından kaldırdı."
    ),
    InlineChoiceItem(
        prefix = "We tuned into a weekly ",
        optionA = "current affairs programme",
        optionB = "small ad",
        correctOption = "current affairs programme",
        suffix = " to hear analysts examine rising fuel prices and international treaties.",
        emoji = "🌐",
        promptHint = "güncel olaylar/gündem programı",
        translation = "Analistlerin artan akaryakıt fiyatlarını ve uluslararası anlaşmaları incelemesini dinlemek için haftalık bir güncel olaylar programını açtık."
    ),
    InlineChoiceItem(
        prefix = "According to the evening ",
        optionA = "weather forecast",
        optionB = "press release",
        correctOption = "weather forecast",
        suffix = ", heavy snow and sub-zero temperatures are expected throughout Sunday.",
        emoji = "⛅",
        promptHint = "hava durumu tahmini",
        translation = "Akşam hava durumu tahminine göre Pazar günü boyunca yoğun kar yağışı ve sıfırın altında sıcaklıklar bekleniyor."
    ),
    InlineChoiceItem(
        prefix = "The minister’s private office issued an official ",
        optionA = "press release",
        optionB = "column",
        correctOption = "press release",
        suffix = " confirming the bilateral trade agreement.",
        emoji = "📜",
        promptHint = "basın bülteni / resmî açıklama",
        translation = "Bakanın özel kalemi ikili ticaret anlaşmasını onaylayan resmî bir basın açıklaması yayımladı."
    ),
    InlineChoiceItem(
        prefix = "Every Tuesday, she writes an insightful economic ",
        optionA = "column",
        optionB = "tabloid",
        correctOption = "column",
        suffix = " in the national paper discussing financial markets.",
        emoji = "📑",
        promptHint = "köşe yazısı",
        translation = "Her Salı ulusal gazetede finansal piyasaları ele alan aydınlatıcı bir ekonomi köşe yazısı yazıyor."
    ),
    InlineChoiceItem(
        prefix = "The Sunday magazine included a six-page in-depth ",
        optionA = "feature",
        optionB = "breaking news",
        correctOption = "feature",
        suffix = " exploring renewable solar energy projects.",
        emoji = "🔍",
        promptHint = "özel dosya / kapsamlı inceleme yazısı",
        translation = "Pazar dergisi yenilenebilir güneş enerjisi projelerini derinlemesine araştıran altı sayfalık özel bir inceleme yazısına yer verdi."
    ),
    InlineChoiceItem(
        prefix = "Responsible journalists strive to deliver ",
        optionA = "unbiased",
        optionB = "biased",
        correctOption = "unbiased",
        suffix = " reports that remain entirely neutral and objective.",
        emoji = "🔍",
        promptHint = "tarafsız / objektif",
        translation = "Sorumlu gazeteciler tamamen tarafsız ve objektif kalan dengeli haberler sunmak için çaba gösterirler."
    )
)

val b2Topic3TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq1_1",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "The chief newscaster who anchors a television news bulletin from the central broadcast desk is the _____.",
        optionA = "anchor",
        optionB = "correspondent",
        optionC = "listener",
        optionD = "editor",
        correctOption = "A",
        explanation = "\"Anchor\", stüdyodaki ana bülteni sunan ve diğer muhabirlere bağlanan baş haber spikeridir.",
        illustrationEmoji = "🎙️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq1_2",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "A journalist based in a foreign country or specialized beat who sends news dispatches back to the studio is a _____.",
        optionA = "correspondent",
        optionB = "viewer",
        optionC = "tabloid",
        optionD = "headline",
        correctOption = "A",
        explanation = "\"Correspondent\", belirli bir ülkeden veya özel bir alandan stüdyoya haber geçen muhabirdir.",
        illustrationEmoji = "📹"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq1_3",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "Urgent, unexpected reports delivered by news media immediately as crucial events unfold are designated as _____.",
        optionA = "breaking news",
        optionB = "small ads",
        optionC = "talk shows",
        optionD = "weather forecasts",
        correctOption = "A",
        explanation = "\"Breaking news\", beklenmedik ve çok önemli olaylar cereyan ederken anında geçilen son dakika haberidir.",
        illustrationEmoji = "🚨"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq1_4",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "The large banner title printed in prominent typeface across the foremost top of an article is the _____.",
        optionA = "headline",
        optionB = "column",
        optionC = "commercial",
        optionD = "rating",
        correctOption = "A",
        explanation = "\"Headline\", gazete ve dergilerde bir haberin veya yazının en tepesinde büyük harflerle basılan manşettir.",
        illustrationEmoji = "📰"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq1_5",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "An article published in a newspaper presenting the official institutional perspective of the editorial committee is an _____.",
        optionA = "editorial",
        optionB = "small ad",
        optionC = "talk show",
        optionD = "anchor",
        correctOption = "A",
        explanation = "\"Editorial\", gazetenin yayın kurulunun kurumsal görüş ve duruşunu yansıtan başyazıdır.",
        illustrationEmoji = "✍️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq1_6",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "A compact, photo-heavy newspaper that relies on shocking, emotive, and celebrity-oriented stories is a _____.",
        optionA = "tabloid",
        optionB = "current affairs programme",
        optionC = "press release",
        optionD = "broadcast",
        correctOption = "A",
        explanation = "\"Tabloid\", bol fotoğraflı, magazin ve sansasyonel haberlere ağırlık veren küçük boyutlu bulvar gazetesidir.",
        illustrationEmoji = "🗞️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq1_7",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "Official institutional suppression or excision of texts, broadcasts, or news considered unacceptable is _____.",
        optionA = "censorship",
        optionB = "live coverage",
        optionC = "rating",
        optionD = "feature",
        correctOption = "A",
        explanation = "\"Censorship\", siyasi veya ahlaki gerekçelerle yayınların engellenmesi ya da kesilmesidir (sansür).",
        illustrationEmoji = "🚫"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq1_8",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "A journalistic report characterized by personal favoritism, partiality, or ideological preconceptions is _____.",
        optionA = "biased",
        optionB = "unbiased",
        optionC = "live",
        optionD = "breaking",
        correctOption = "A",
        explanation = "\"Biased\", tarafsızlıktan uzak, yazarın kendi kişisel veya ideolojik ön yargılarını yansıtan taraflı haberdir.",
        illustrationEmoji = "⚖️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq1_9",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "A public information dispatch or declaration formally prepared and distributed to press agencies is a _____.",
        optionA = "press release",
        optionB = "small ad",
        optionC = "headline",
        optionD = "rating",
        correctOption = "A",
        explanation = "\"Press release\", resmî kurum veya kuruluşların basına dağıttığı resmî basın bildirisi/bültenidir.",
        illustrationEmoji = "📜"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq1_10",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "A recurring newspaper section dedicated to a specific commentator who routinely shares personal perspectives is a _____.",
        optionA = "column",
        optionB = "editorial",
        optionC = "tabloid",
        optionD = "anchor",
        correctOption = "A",
        explanation = "\"Column\", belirli bir yazarın düzenli olarak yayımlanan kişisel köşe yazısıdır.",
        illustrationEmoji = "📑"
    )
)

val b2Topic3TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq2_1",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "An individual following and listening to spoken audio broadcasts over the radio is a _____.",
        optionA = "listener",
        optionB = "viewer",
        optionC = "anchor",
        optionD = "editor",
        correctOption = "A",
        explanation = "Radyo yayınlarını takip eden kimse için \"listener\" (dinleyici) kelimesi kullanılır.",
        illustrationEmoji = "📻"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq2_2",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "Transmitting signals, sound, or video programming through electromagnetic airwaves or internet pipelines to the public is to _____ it.",
        optionA = "broadcast",
        optionB = "censor",
        optionC = "write off",
        optionD = "interview",
        correctOption = "A",
        explanation = "\"Broadcast\", ses ve görüntü sinyallerini radyo, televizyon veya internet üzerinden kitlelere yayınlamaktır.",
        illustrationEmoji = "📡"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq2_3",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "An unedited audiovisual transmission delivered to television sets in real time as the event happens is _____.",
        optionA = "live coverage",
        optionB = "a small ad",
        optionC = "a headline",
        optionD = "an editorial",
        correctOption = "A",
        explanation = "\"Live coverage\", bir olayın gerçekleştiği anda kesintisiz ve eşzamanlı olarak ekrana getirilmesi (canlı yayın) demektir.",
        illustrationEmoji = "🔴"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq2_4",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "Statistical indicators and audience metrics evaluating how many individuals watched a particular program are _____.",
        optionA = "ratings",
        optionB = "editorials",
        optionC = "releases",
        optionD = "columns",
        correctOption = "A",
        explanation = "\"Ratings\", televizyon ve radyo programlarının ne kadar izlendiğini/dinlendiğini ölçen reyting oranlarıdır.",
        illustrationEmoji = "📊"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq2_5",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "A factual, neutral piece of journalism that provides balanced information without subjective emotional spin is _____.",
        optionA = "unbiased",
        optionB = "biased",
        optionC = "sensationalist",
        optionD = "breaking",
        correctOption = "A",
        explanation = "\"Unbiased\", hiçbir tarafı tutmayan, nesnel gerçeklere dayalı ve tarafsız/objektif habercilik tutumudur.",
        illustrationEmoji = "🔍"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq2_6",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "An exhaustive, elongated investigative piece in a periodical covering a cultural phenomenon from multiple angles is a _____.",
        optionA = "feature",
        optionB = "small ad",
        optionC = "headline",
        optionD = "weather forecast",
        correctOption = "A",
        explanation = "\"Feature\", bir konuyu sıradan bir haberden çok daha kapsamlı ve derinlemesine ele alan özel dosya/inceleme yazısıdır.",
        illustrationEmoji = "🔍"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq2_7",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "A professional editor tasked with reviewing, fact-checking, polishing, and sanctioning articles for publication is an _____.",
        optionA = "editor",
        optionB = "anchor",
        optionC = "listener",
        optionD = "actor",
        correctOption = "A",
        explanation = "\"Editor\", makaleleri kontrol edip düzelten ve yayına onay veren genel yayın yönetmeni veya editördür.",
        illustrationEmoji = "🧐"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq2_8",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "Brief paid promotional listings grouped in the classified sections of regional print journals are _____.",
        optionA = "small ads",
        optionB = "breaking news",
        optionC = "editorials",
        optionD = "columns",
        correctOption = "A",
        explanation = "\"Small ads\", gazetelerin seri ilanlar kısmında yer alan kısa tanıtım ve satış duyurularıdır.",
        illustrationEmoji = "🏷️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq2_9",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "Headlines crafted using deliberate hyperbole and melodrama to bait attention at the cost of truth are _____.",
        optionA = "sensationalist",
        optionB = "unbiased",
        optionC = "editorial",
        optionD = "neutral",
        correctOption = "A",
        explanation = "\"Sensationalist\", dikkat çekmek ve tiraj artırmak amacıyla abartılmış ve kışkırtıcı başlıkları tanımlar.",
        illustrationEmoji = "💥"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq2_10",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "Any commercial publishing network, television channel, or online news organization distributing journalistic content is a media _____.",
        optionA = "outlet",
        optionB = "anchor",
        optionC = "headline",
        optionD = "forecast",
        correctOption = "A",
        explanation = "\"Media outlet\", haber ve bilgi dağıtan gazete, radyo, televizyon veya internet gibi medya kuruluşları için kullanılan terimdir.",
        illustrationEmoji = "🏢"
    )
)

val b2Topic3TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq3_1",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "I read a fascinating four-page _____ on cloning in a scientific magazine last week.",
        optionA = "forecast",
        optionB = "headline",
        optionC = "feature",
        optionD = "editor",
        correctOption = "C",
        explanation = "Dört sayfalık kapsamlı bir dergi inceleme/araştırma yazısı için \"feature\" kelimesi kullanılır.",
        illustrationEmoji = "🔍"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq3_2",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "OK News has several _____, including two television channels and radio stations, and a website.",
        optionA = "media outlets",
        optionB = "articles",
        optionC = "anchors",
        optionD = "broadcasts",
        correctOption = "A",
        explanation = "Televizyon kanalları, radyo istasyonları ve web sitelerini kapsayan yayın organları \"media outlets\" olarak adlandırılır.",
        illustrationEmoji = "🏢"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq3_3",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "My uncle is a _____; he writes for the New Town Mirror.",
        optionA = "editor",
        optionB = "journalist",
        optionC = "feature",
        optionD = "biased",
        correctOption = "B",
        explanation = "Gazete için haber ve yazı yazan meslek erbabı \"journalist\" (gazeteci) kelimesidir.",
        illustrationEmoji = "📝"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq3_4",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "The shocking scandal involving the famous actor made the _____ in every major news outlet.",
        optionA = "broadcasts",
        optionB = "headlines",
        optionC = "commercials",
        optionD = "viewers",
        correctOption = "B",
        explanation = "\"Make the headlines\", haber manşetlerinde ilk sıraya yerleşmek anlamına gelen kalıp bir deyimdir.",
        illustrationEmoji = "📰"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq3_5",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "I turned to the radio to listen to the _____ on this morning’s earthquake.",
        optionA = "breaking news",
        optionB = "column",
        optionC = "article",
        optionD = "media outlets",
        correctOption = "A",
        explanation = "Sabah meydana gelen depreme dair anlık ve acil gelişmeleri dinlemek \"breaking news\" (son dakika haberleri) ile ifade edilir.",
        illustrationEmoji = "🚨"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq3_6",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "After his latest movie release, the actor appeared on a popular _____ to discuss his career and upcoming projects.",
        optionA = "tabloid",
        optionB = "editor",
        optionC = "talk show",
        optionD = "column",
        correctOption = "C",
        explanation = "Ünlülerin konuk olup projelerini anlattığı televizyon/radyo mülakat programı \"talk show\"dur.",
        illustrationEmoji = "🛋️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq3_7",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "The political article was heavily _____, clearly favoring one side of the argument and lacking objectivity.",
        optionA = "sensationalist",
        optionB = "biased",
        optionC = "censorship",
        optionD = "tabloid",
        correctOption = "B",
        explanation = "Tek bir tarafı açıkça tutan ve nesnellikten yoksun olan yazı \"biased\" (taraflı) olarak nitelendirilir.",
        illustrationEmoji = "⚖️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq3_8",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "The show was first _____ on television in 1986.",
        optionA = "forecast",
        optionB = "live coverage",
        optionC = "broadcast",
        optionD = "biased",
        correctOption = "C",
        explanation = "Programın televizyonda ilk kez yayımlanması \"broadcast\" fiili ile anlatılır.",
        illustrationEmoji = "📡"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq3_9",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "There were a lot of _____ during the programme, many of which were advertising beer.",
        optionA = "commercials",
        optionB = "features",
        optionC = "viewers",
        optionD = "press releases",
        correctOption = "A",
        explanation = "Program aralarında yayımlanan televizyon reklamları \"commercials\" olarak adlandırılır.",
        illustrationEmoji = "📢"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t03_tq3_10",
        unitTitle = "B2 Topic 3: News and media",
        questionText = "I read an interesting _____ on AI in a technology magazine.",
        optionA = "editor",
        optionB = "broadcast",
        optionC = "article",
        optionD = "tabloid",
        correctOption = "C",
        explanation = "Bir dergide yapay zekâ üzerine yayımlanan yazı veya makale \"article\" kelimesidir.",
        illustrationEmoji = "📄"
    )
)

// ============================================================================
// TOPIC 4: War and peace (cefr_b2_t04)
// ============================================================================

val b2Topic4BlankFill1WordBank = listOf(
    "ceasefire", "civilian casualties", "disarmament", "humanitarian aid", "humanitarian crisis", "insurgency", "peace treaty", "peacekeeping mission", "refugees", "war crimes"
)

val b2Topic4BlankFillSentences1 = listOf(
    BlankFillItem(
        id = "cefr_b2_t04_bf1_1",
        label = "Cümle 1",
        beforeBlank = "The border guards welcomed thousands of exhausted ",
        afterBlank = " who had walked through the mountains for days.",
        correctAnswer = "refugees",
        hintTr = "mülteciler / sığınmacılar",
        emoji = "🚶"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf1_2",
        label = "Cümle 2",
        beforeBlank = "Both armies respected the twenty-four-hour ",
        afterBlank = " so that relief agencies could deliver essential supplies.",
        correctAnswer = "ceasefire",
        hintTr = "ateşkes",
        emoji = "🕊️"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf1_3",
        label = "Cümle 3",
        beforeBlank = "Famine and broken sanitation infrastructure led to a devastating ",
        afterBlank = " in the besieged province.",
        correctAnswer = "humanitarian crisis",
        hintTr = "insani kriz",
        emoji = "🆘"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf1_4",
        label = "Cümle 4",
        beforeBlank = "Air-dropped packages containing vital ",
        afterBlank = " landed near the makeshift field hospital.",
        correctAnswer = "humanitarian aid",
        hintTr = "insani yardım",
        emoji = "📦"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf1_5",
        label = "Cümle 5",
        beforeBlank = "The signing of the bilateral ",
        afterBlank = " permanently redrew the borders between the neighboring nations.",
        correctAnswer = "peace treaty",
        hintTr = "barış antlaşması",
        emoji = "📜"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf1_6",
        label = "Cümle 6",
        beforeBlank = "Military tribunals gathered extensive documentary proof to prosecute the commanders for heinous ",
        afterBlank = ".",
        correctAnswer = "war crimes",
        hintTr = "savaş suçları",
        emoji = "⚖️"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf1_7",
        label = "Cümle 7",
        beforeBlank = "A mortar attack striking the central vegetable market resulted in forty horrific ",
        afterBlank = ".",
        correctAnswer = "civilian casualties",
        hintTr = "sivil kayıplar",
        emoji = "🕯️"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf1_8",
        label = "Cümle 8",
        beforeBlank = "Soldiers assigned to the international ",
        afterBlank = " wore blue helmets and manned checkpoints along the green line.",
        correctAnswer = "peacekeeping mission",
        hintTr = "barış gücü görevi / barışı koruma misyonu",
        emoji = "🇺🇳"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf1_9",
        label = "Cümle 9",
        beforeBlank = "Diplomats drafted an extensive framework for mutual nuclear ",
        afterBlank = " across the subcontinent.",
        correctAnswer = "disarmament",
        hintTr = "silahsızlanma",
        emoji = "🛡️"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf1_10",
        label = "Cümle 10",
        beforeBlank = "The mountainous territory became a breeding ground for an active armed ",
        afterBlank = " against the regime.",
        correctAnswer = "insurgency",
        hintTr = "silahlı isyan / ayaklanma",
        emoji = "🔥"
    )
)

val b2Topic4BlankFill2WordBank = listOf(
    "ambushed", "blew up", "broke out", "captured", "escalated", "overthrow", "pull out", "put down", "surrendered", "retreated"
)

val b2Topic4BlankFillSentences2 = listOf(
    BlankFillItem(
        id = "cefr_b2_t04_bf2_1",
        label = "Cümle 1",
        beforeBlank = "Fighting suddenly ",
        afterBlank = " along the disputed riverline early on Tuesday morning.",
        correctAnswer = "broke out",
        hintTr = "patlak verdi / aniden başladı",
        emoji = "💥"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf2_2",
        label = "Cümle 2",
        beforeBlank = "Border skirmishes quickly ",
        afterBlank = " into full-scale tank battles within seventy-two hours.",
        correctAnswer = "escalated",
        hintTr = "tırmandı / şiddetlendi",
        emoji = "📈"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf2_3",
        label = "Cümle 3",
        beforeBlank = "Rebel divisions joined forces to storm the presidential palace and ",
        afterBlank = " the dictator.",
        correctAnswer = "overthrow",
        hintTr = "devirmek / alaşağı etmek",
        emoji = "👑"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf2_4",
        label = "Cümle 4",
        beforeBlank = "The advancing battalion was ",
        afterBlank = " by concealed sniper units hiding inside the ruined warehouses.",
        correctAnswer = "ambushed",
        hintTr = "pusuya düşürüldü",
        emoji = "🌲"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf2_5",
        label = "Cümle 5",
        beforeBlank = "Special forces ",
        afterBlank = " thirty enemy officers and transferred them behind friendly lines for questioning.",
        correctAnswer = "captured",
        hintTr = "esir aldı / ele geçirdi",
        emoji = "⛓️"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf2_6",
        label = "Cümle 6",
        beforeBlank = "Cut off from water and ammunition, the remaining defending garrison finally raised a white flag and ",
        afterBlank = ".",
        correctAnswer = "surrendered",
        hintTr = "teslim oldu",
        emoji = "🏳️"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf2_7",
        label = "Cümle 7",
        beforeBlank = "Outnumbered infantry platoons ",
        afterBlank = " across the suspension bridge to establish defensive perimeter lines.",
        correctAnswer = "retreated",
        hintTr = "geri çekildi",
        emoji = "🏃"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf2_8",
        label = "Cümle 8",
        beforeBlank = "Saboteurs crept into the munitions depot and ",
        afterBlank = " three fuel storage tanks at midnight.",
        correctAnswer = "blew up",
        hintTr = "havaya uçurdu / patlattı",
        emoji = "💣"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf2_9",
        label = "Cümle 9",
        beforeBlank = "Paramilitary police battalions were deployed to the streets to ",
        afterBlank = " the violent prison uprising.",
        correctAnswer = "put down",
        hintTr = "bastırmak",
        emoji = "🛡️"
    ),
    BlankFillItem(
        id = "cefr_b2_t04_bf2_10",
        label = "Cümle 10",
        beforeBlank = "Public pressure forced the government to ",
        afterBlank = " its military personnel completely from the overseas campaign.",
        correctAnswer = "pull out",
        hintTr = "askerlerini geri çekmek",
        emoji = "🚚"
    )
)

val b2Topic4InlineChoicesStep1 = listOf(
    InlineChoiceItem(
        prefix = "Both warring parties agreed to a temporary 48-hour ",
        optionA = "ceasefire",
        optionB = "civil war",
        correctOption = "ceasefire",
        suffix = " to allow medical teams to evacuate the wounded.",
        emoji = "🕊️",
        promptHint = "ateşkes",
        translation = "Savaşan her iki taraf da sağlık ekiplerinin yaralıları tahliye edebilmesi için 48 saatlik geçici bir ateşkes üzerinde anlaştı."
    ),
    InlineChoiceItem(
        prefix = "Underground members of ",
        optionA = "the resistance",
        optionB = "the peacemaker",
        correctOption = "the resistance",
        suffix = " printed clandestine newspapers and sabotaged the occupying army's supply lines.",
        emoji = "✊",
        promptHint = "direniş örgütü / direnişçiler",
        translation = "Direnişin yeraltı üyeleri gizli gazeteler bastı ve işgalci ordunun ikmal hatlarına sabotaj düzenledi."
    ),
    InlineChoiceItem(
        prefix = "Internal ethnic tensions between the two factions exploded into a brutal five-year ",
        optionA = "civil war",
        optionB = "peace treaty",
        correctOption = "civil war",
        suffix = ".",
        emoji = "⚔️",
        promptHint = "iç savaş",
        translation = "İki grup arasındaki iç etnik gerilimler beş yıllık kanlı ve acımasız bir iç savaşa dönüştü."
    ),
    InlineChoiceItem(
        prefix = "The United Nations voted to impose strict economic ",
        optionA = "sanctions",
        optionB = "refugees",
        correctOption = "sanctions",
        suffix = " on the regime to cut off its weapons funding.",
        emoji = "🚫",
        promptHint = "yaptırımlar / ambargo",
        translation = "Birleşmiş Milletler, silah finansmanını kesmek amacıyla rejime sıkı ekonomik yaptırımlar uygulama kararı aldı."
    ),
    InlineChoiceItem(
        prefix = "International summits urged global superpowers to commit to nuclear ",
        optionA = "disarmament",
        optionB = "insurgency",
        correctOption = "disarmament",
        suffix = " to reduce the risk of annihilation.",
        emoji = "🛡️",
        promptHint = "silahsızlanma",
        translation = "Uluslararası zirveler, yok olma riskini azaltmak için küresel süper güçleri nükleer silahsızlanmaya taahhüt vermeye çağırdı."
    ),
    InlineChoiceItem(
        prefix = "Convoys carrying emergency ",
        optionA = "humanitarian aid",
        optionB = "military intervention",
        correctOption = "humanitarian aid",
        suffix = " delivered clean water, wheat flour, and medicine to the besieged city.",
        emoji = "📦",
        promptHint = "insani yardım",
        translation = "Acil insani yardım taşıyan konvoylar kuşatma altındaki kente temiz su, buğday unu ve tıbbi malzeme ulaştırdı."
    ),
    InlineChoiceItem(
        prefix = "Thousands of displaced ",
        optionA = "refugees",
        optionB = "peacemakers",
        correctOption = "refugees",
        suffix = " crossed the border on foot to seek asylum from the aerial bombardments.",
        emoji = "🚶",
        promptHint = "mülteciler / sığınmacılar",
        translation = "Yerinden edilmiş binlerce mülteci, hava bombardımanından sığınacak bir yer bulmak amacıyla sınırı yürüyerek geçti."
    ),
    InlineChoiceItem(
        prefix = "A neutral Scandinavian diplomat acted as a trusted ",
        optionA = "peacemaker",
        optionB = "refugee",
        correctOption = "peacemaker",
        suffix = " to broker dialogue between the hostile states.",
        emoji = "🤝",
        promptHint = "arabulucu / barış elçisi",
        translation = "Tarafsız bir İskandinav diplomat, düşman devletler arasında diyalog kurmak için güvenilir bir arabulucu olarak görev yaptı."
    ),
    InlineChoiceItem(
        prefix = "Neighboring allied nations authorized a targeted ",
        optionA = "military intervention",
        optionB = "peace treaty",
        correctOption = "military intervention",
        suffix = " to stop the massacre of civilians.",
        emoji = "🪖",
        promptHint = "askerî müdahale",
        translation = "Komşu müttefik ülkeler sivillerin katledilmesini durdurmak amacıyla hedefli bir askerî müdahaleye onay verdi."
    ),
    InlineChoiceItem(
        prefix = "Severe droughts combined with the ongoing blockade created an unprecedented ",
        optionA = "humanitarian crisis",
        optionB = "disarmament",
        correctOption = "humanitarian crisis",
        suffix = " affecting millions of children.",
        emoji = "🆘",
        promptHint = "insani kriz",
        translation = "Şiddetli kuraklık devam eden abluka ile birleşerek milyonlarca çocuğu etkileyen eşi benzeri görülmemiş bir insani kriz yarattı."
    )
)

val b2Topic4InlineChoicesStep2 = listOf(
    InlineChoiceItem(
        prefix = "Delegates met in Geneva to initiate direct ",
        optionA = "peace negotiations",
        optionB = "civilian casualties",
        correctOption = "peace negotiations",
        suffix = " aimed at resolving the territorial dispute.",
        emoji = "🕊️",
        promptHint = "barış görüşmeleri / müzakereleri",
        translation = "Temsilciler, toprak anlaşmazlığını çözmeyi amaçlayan doğrudan barış müzakerelerini başlatmak için Cenevre'de bir araya geldi."
    ),
    InlineChoiceItem(
        prefix = "The general was extradited to the International Criminal Court to stand trial for alleged ",
        optionA = "war crimes",
        optionB = "peace treaties",
        correctOption = "war crimes",
        suffix = ".",
        emoji = "⚖️",
        promptHint = "savaş suçları",
        translation = "General, iddia edilen savaş suçlarından ötürü yargılanmak üzere Uluslararası Ceza Mahkemesi'ne iade edildi."
    ),
    InlineChoiceItem(
        prefix = "Heavy artillery shelling in the densely populated suburb caused hundreds of tragic ",
        optionA = "civilian casualties",
        optionB = "peacekeeping missions",
        correctOption = "civilian casualties",
        suffix = ".",
        emoji = "🕯️",
        promptHint = "sivil kayıplar",
        translation = "Yoğun nüfuslu banliyöye yönelik ağır topçu bombardımanı yüzlerce trajik sivil kayba yol açtı."
    ),
    InlineChoiceItem(
        prefix = "Blue-helmeted soldiers were deployed along the border on a UN ",
        optionA = "peacekeeping mission",
        optionB = "military intervention",
        correctOption = "peacekeeping mission",
        suffix = " to monitor the buffer zone.",
        emoji = "🇺🇳",
        promptHint = "barış gücü görevi",
        translation = "Mavi miğferli askerler, tampon bölgeyi izlemek üzere bir BM barışı koruma misyonu kapsamında sınır boyunca konuşlandırıldı."
    ),
    InlineChoiceItem(
        prefix = "The foreign ministers signed a historic ",
        optionA = "peace treaty",
        optionB = "sanction",
        correctOption = "peace treaty",
        suffix = " that officially brought the decade-long conflict to an end.",
        emoji = "📜",
        promptHint = "barış antlaşması",
        translation = "Dışişleri bakanları, on yıllık çatışmayı resmen sona erdiren tarihi bir barış antlaşması imzaladılar."
    ),
    InlineChoiceItem(
        prefix = "The dictator increased secret police patrols because he was terrified of a popular armed ",
        optionA = "insurgency",
        optionB = "ceasefire",
        correctOption = "insurgency",
        suffix = ".",
        emoji = "🔥",
        promptHint = "silahlı isyan / ayaklanma",
        translation = "Diktatör, halk tabanlı silahlı bir isyan ve ayaklanmadan ölesiye korktuğu için gizli polis devriyelerini artırdı."
    ),
    InlineChoiceItem(
        prefix = "Rebel soldiers marched on the capital to ",
        optionA = "overthrow",
        optionB = "retreat",
        correctOption = "overthrow",
        suffix = " the authoritarian president.",
        emoji = "👑",
        promptHint = "devirmek / alaşağı etmek",
        translation = "İsyancı askerler otoriter devlet başkanını devirmek için başkente doğru yürüdüler."
    ),
    InlineChoiceItem(
        prefix = "Historians documented the exact diplomatic events that occurred before the war ",
        optionA = "broke out",
        optionB = "surrendered",
        correctOption = "broke out",
        suffix = " in 1939.",
        emoji = "💥",
        promptHint = "patlak vermek / aniden başlamak",
        translation = "Tarihçiler, 1939'da savaş patlak vermeden önce meydana gelen diplomatik olayları eksiksiz bir şekilde belgelediler."
    ),
    InlineChoiceItem(
        prefix = "Skirmishes around the border began to ",
        optionA = "escalate",
        optionB = "stand down",
        correctOption = "escalate",
        suffix = " rapidly after heavy rocket strikes were launched.",
        emoji = "📈",
        promptHint = "tırmanmak / şiddetlenmek",
        translation = "Sınır çevresindeki çatışmalar ağır roket saldırıları başlatıldıktan sonra hızla tırmanmaya başladı."
    ),
    InlineChoiceItem(
        prefix = "Guerrilla fighters hid in the dense pine trees to ",
        optionA = "ambush",
        optionB = "release",
        correctOption = "ambush",
        suffix = " the armored military convoy.",
        emoji = "🌲",
        promptHint = "pusuya düşürmek",
        translation = "Gerilla savaşçıları zırhlı askerî konvoyu pusuya düşürmek için sık çam ağaçlarının arasına gizlendiler."
    )
)

val b2Topic4TestQuestions1 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq1_1",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "A formal mutual pact between warring sides to suspend hostile operations for a specified timeframe is a _____.",
        optionA = "ceasefire",
        optionB = "civil war",
        optionC = "war crime",
        optionD = "civilian casualty",
        correctOption = "A",
        explanation = "\"Ceasefire\", çatışan tarafların silahlı eylemleri geçici bir süreliğine durdurması anlamına gelen ateşkestir.",
        illustrationEmoji = "🕊️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq1_2",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "A clandestine domestic network that covertly opposes foreign invaders or an oppressive regime is _____.",
        optionA = "the resistance",
        optionB = "disarmament",
        optionC = "humanitarian aid",
        optionD = "sanctions",
        correctOption = "A",
        explanation = "\"The resistance\", işgalci güçlere veya baskıcı yönetime gizlice karşı koyan yeraltı direniş örgütüdür.",
        illustrationEmoji = "✊"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq1_3",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "Coercive political and financial measures enacted by sovereign states against an offending nation are _____.",
        optionA = "sanctions",
        optionB = "refugees",
        optionC = "treaties",
        optionD = "negotiations",
        correctOption = "A",
        explanation = "\"Sanctions\", uluslararası kuralları ihlal eden ülkelere uygulanan siyasi veya ekonomik yaptırımlardır.",
        illustrationEmoji = "🚫"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq1_4",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "The progressive reduction and elimination of standing armed stockpiles and atomic warheads is _____.",
        optionA = "disarmament",
        optionB = "insurgency",
        optionC = "military intervention",
        optionD = "civil war",
        correctOption = "A",
        explanation = "\"Disarmament\", ülkelerin silah ve nükleer cephaneliklerini kademeli olarak azaltması veya tasfiye etmesidir (silahsızlanma).",
        illustrationEmoji = "🛡️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq1_5",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "An individual who flees their native land under imminent peril of persecution or violence is a _____.",
        optionA = "refugee",
        optionB = "peacemaker",
        optionC = "casualty",
        optionD = "rebel",
        correctOption = "A",
        explanation = "\"Refugee\", savaş, zulüm ya da şiddetten kaçarak başka bir ülkeye sığınan mülteci/sığınmacıdır.",
        illustrationEmoji = "🚶"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq1_6",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "Gross atrocities violating international conventions of armed conflict, including torture and genocide, are _____.",
        optionA = "war crimes",
        optionB = "peace treaties",
        optionC = "sanctions",
        optionD = "ceasefires",
        correctOption = "A",
        explanation = "\"War crimes\", savaş hukukunu ihlal eden işkence, soykırım ve sivillere yönelik saldırılar gibi savaş suçlarıdır.",
        illustrationEmoji = "⚖️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq1_7",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "Innocent non-combatant inhabitants maimed or killed by explosive munitions in an active combat sector are _____.",
        optionA = "civilian casualties",
        optionB = "peacemakers",
        optionC = "refugees",
        optionD = "resistance fighters",
        correctOption = "A",
        explanation = "\"Civilian casualties\", savaşta ölen veya yaralanan sivil halk kayıplarını ifade eder.",
        illustrationEmoji = "🕯️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq1_8",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "A definitive written concordat ratifying the formal cessation of military conflict between belligerents is a _____.",
        optionA = "peace treaty",
        optionB = "ceasefire",
        optionC = "sanction",
        optionD = "crisis",
        correctOption = "A",
        explanation = "\"Peace treaty\", iki veya daha fazla taraf arasındaki savaşı resmen sona erdiren yazılı barış antlaşmasıdır.",
        illustrationEmoji = "📜"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq1_9",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "To forcibly topple and unseat a sitting government through coordinated military or revolutionary force is to _____ it.",
        optionA = "overthrow",
        optionB = "surrender",
        optionC = "retreat",
        optionD = "ambush",
        correctOption = "A",
        explanation = "\"Overthrow\", mevcut bir hükûmeti veya lideri zor kullanarak iktidardan indirmek, devirmektir.",
        illustrationEmoji = "👑"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq1_10",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "When an armed conflict or epidemic begins with sudden and violent abruptness, it _____.",
        optionA = "breaks out",
        optionB = "pulls out",
        optionC = "stands down",
        optionD = "blows up",
        correctOption = "A",
        explanation = "\"Break out\", bir savaşın veya krizin aniden patlak vermesi, başlaması demektir.",
        illustrationEmoji = "💥"
    )
)

val b2Topic4TestQuestions2 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq2_1",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "To yield entirely to enemy forces and acknowledge unconditional defeat is to _____.",
        optionA = "surrender",
        optionB = "ambush",
        optionC = "escalate",
        optionD = "capture",
        correctOption = "A",
        explanation = "\"Surrender\", yenilgiyi kabul ederek teslim olmak, silah bırakmaktır.",
        illustrationEmoji = "🏳️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq2_2",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "To withdraw troops systematically backward to avoid encirclement and annihilation by enemy fire is to _____.",
        optionA = "retreat",
        optionB = "overthrow",
        optionC = "break out",
        optionD = "blow up",
        correctOption = "A",
        explanation = "\"Retreat\", kuşatılmaktan kaçınmak veya stratejik nedenlerle geriye doğru çekilmek demektir.",
        illustrationEmoji = "🏃"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq2_3",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "To lay in concealed positions and stage a surprise assault upon an advancing adversary is to _____ them.",
        optionA = "ambush",
        optionB = "release",
        optionC = "stand down",
        optionD = "negotiate",
        correctOption = "A",
        explanation = "\"Ambush\", gizlenerek düşmanı beklenmedik bir anda pusuya düşürmektir.",
        illustrationEmoji = "🌲"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq2_4",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "To seize hostile soldiers or combat vehicles by force in a battle theater is to _____ them.",
        optionA = "capture",
        optionB = "retreat",
        optionC = "surrender",
        optionD = "pull out",
        correctOption = "A",
        explanation = "\"Capture\", çatışmada düşman askerlerini esir almak veya araç/bölgeyi ele geçirmektir.",
        illustrationEmoji = "⛓️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq2_5",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "To grant liberty to detained prisoners of war or abducted hostages following negotiations is to _____ them.",
        optionA = "release",
        optionB = "ambush",
        optionC = "escalate",
        optionD = "put down",
        correctOption = "A",
        explanation = "\"Release\", tutulan esir veya rehineleri serbest bırakmak, salıvermektir.",
        illustrationEmoji = "🔓"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq2_6",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "When military forces withdraw entirely from a combat deployment and head home, they _____.",
        optionA = "pull out",
        optionB = "break out",
        optionC = "blow up",
        optionD = "take over",
        correctOption = "A",
        explanation = "\"Pull out\", askerlerin veya bir devletin çatışma bölgesinden tamamen geri çekilmesidir.",
        illustrationEmoji = "🚚"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq2_7",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "When law enforcement personnel forcefully terminate and scatter an unlawful crowd gathering, they _____ the protest.",
        optionA = "break up",
        optionB = "capture",
        optionC = "surrender",
        optionD = "negotiate",
        correctOption = "A",
        explanation = "\"Break up\", toplanan gösterici veya protestocu kalabalığı zor kullanarak dağıtmaktır.",
        illustrationEmoji = "📢"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq2_8",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "To crush, suppress, and extinguish an active armed insurrection utilizing superior firepower is to _____ it.",
        optionA = "put down",
        optionB = "break out",
        optionC = "fall for",
        optionD = "turn out",
        correctOption = "A",
        explanation = "\"Put down\", silahlı bir ayaklanmayı veya isyanı zor kullanarak bastırmaktır.",
        illustrationEmoji = "🛡️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq2_9",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "To detonate explosives beneath a railway bridge or fortress to reduce it to rubble is to _____ it.",
        optionA = "blow up",
        optionB = "back down",
        optionC = "stand down",
        optionD = "surrender",
        correctOption = "A",
        explanation = "\"Blow up\", bomba veya patlayıcı ile bir hedefi havaya uçurmak, infilak ettirmektir.",
        illustrationEmoji = "💣"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq2_10",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "When defensive combatants de-escalate readiness protocols and return to barracks on command, they _____.",
        optionA = "stand down",
        optionB = "blow up",
        optionC = "break out",
        optionD = "ambush",
        correctOption = "A",
        explanation = "\"Stand down\", alarm durumunu sonlandırıp operasyonu durdurmak ve geri çekilip bekleme konumuna geçmektir.",
        illustrationEmoji = "🛑"
    )
)

val b2Topic4TestQuestions3 = listOf(
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq3_1",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "We were all afraid when we heard that war had ______ in the region.",
        optionA = "broken up",
        optionB = "carried out",
        optionC = "broken out",
        optionD = "overthrown",
        correctOption = "C",
        explanation = "Savaşın bölgede aniden patlak vermesi için \"break out\" fiilinin geçmiş zaman kipi \"broken out\" kullanılır.",
        illustrationEmoji = "💥"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq3_2",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "The Duke of Wellington _____ Napoleon at the Battle of Waterloo.",
        optionA = "released",
        optionB = "defeated",
        optionC = "escalated",
        optionD = "stood down",
        correctOption = "B",
        explanation = "Bir muharebede rakip orduyu yenilgiye uğratmak \"defeat\" fiili ile anlatılır.",
        illustrationEmoji = "🏆"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq3_3",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "Terrorists tried to _____ the train by planting a bomb under a seat.",
        optionA = "blow up",
        optionB = "carry out",
        optionC = "put down",
        optionD = "retreat",
        correctOption = "A",
        explanation = "Koltuk altına bomba yerleştirerek treni patlatmak ve havaya uçurmak \"blow up\" ifadesidir.",
        illustrationEmoji = "💣"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq3_4",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "Both parties agreed to a two-day _____, to evacuate civilians from the city.",
        optionA = "disarmament",
        optionB = "ceasefire",
        optionC = "peace treaty",
        optionD = "insurgency",
        correctOption = "B",
        explanation = "Sivillerin tahliyesi için iki gün süreyle çatışmayı durdurma anlaşması \"ceasefire\" (ateşkes) adını alır.",
        illustrationEmoji = "🕊️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq3_5",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "The hostage was _____ after three years’ incarceration.",
        optionA = "defeated",
        optionB = "pulled out",
        optionC = "overthrown",
        optionD = "released",
        correctOption = "D",
        explanation = "Esir veya rehinenin tutsaklıktan sonra serbest bırakılması \"release\" fiili ile ifade edilir.",
        illustrationEmoji = "🔓"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq3_6",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "The _____ in the country aimed to overthrow the government and establish a new leadership.",
        optionA = "ceasefire",
        optionB = "insurgency",
        optionC = "peace negotiations",
        optionD = "refugees",
        correctOption = "B",
        explanation = "Hükûmeti devirmeyi ve yeni bir liderlik kurmayı hedefleyen silahlı ayaklanma hareketi \"insurgency\"dir.",
        illustrationEmoji = "🔥"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq3_7",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "The United Nations sent troops on a _____ to the war-torn region.",
        optionA = "peace treaty",
        optionB = "sanction",
        optionC = "peacemaker",
        optionD = "peacekeeping mission",
        correctOption = "D",
        explanation = "BM'nin çatışma bölgesine daha fazla şiddeti önlemek için asker göndermesi \"peacekeeping mission\" (barış gücü görevi) olarak tanımlanır.",
        illustrationEmoji = "🇺🇳"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq3_8",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "We hope that the leaders will come to an agreement during this week’s _____.",
        optionA = "peace negotiations",
        optionB = "peace treaty",
        optionC = "peacemaker",
        optionD = "disarmament",
        correctOption = "A",
        explanation = "Liderlerin bir anlaşmaya varmak için katıldıkları barış müzakereleri ve görüşmeleri \"peace negotiations\"dır.",
        illustrationEmoji = "🕊️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq3_9",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "Several leaders refused to agree to the _____ of their missiles.",
        optionA = "disarmament",
        optionB = "ceasefire",
        optionC = "humanitarian aid",
        optionD = "insurgency",
        correctOption = "A",
        explanation = "Füzelerin veya silahların tasfiye edilmesi ve azaltılması \"disarmament\" (silahsızlanma) ile ifade edilir.",
        illustrationEmoji = "🛡️"
    ),
    Grade8TestQuestion(
        id = "cefr_b2_t04_tq3_10",
        unitTitle = "B2 Topic 4: War and peace",
        questionText = "Many attempts have been made to _____ the oppressive dictator.",
        optionA = "release",
        optionB = "put out",
        optionC = "overthrow",
        optionD = "retreat",
        correctOption = "C",
        explanation = "Baskıcı diktatörü zorla iktidardan indirmek ve alaşağı etmek \"overthrow\" fiilidir.",
        illustrationEmoji = "👑"
    )
)

