package com.class5english.engine

import com.class5english.domain.model.EngineMode
import com.class5english.domain.model.EnglishLessonItem
import com.class5english.domain.model.EnglishLessonType

object EnglishLessonBank {

    val essayReads: List<EnglishLessonItem> = listOf(
        read(101, "My school is Green Valley Public School. It has a big playground, a science lab, and a friendly library. I love my teachers because they make learning fun.", "Meri school Green Valley Public School hai. Bada playground, science lab aur achhi library hai. Teachers learning ko mazedaar banate hain.", "Naa school Green Valley Public School. Pedda playground, science lab mariyu friendly library undi. Teachers learning ni fun ga chestaru.", "En palli Green Valley Public School. Periya playground, science lab, nalla library irukku. Teachers learning ah fun ah seyyaranga.", "Nanna school Green Valley Public School. Dodd playground, science lab mattu friendly library ide. Teachers learning fun madtare.", "Ente school Green Valley Public School aanu. Valiya playground, science lab, friendly library undu. Teachers learning fun aakkunnu.", "🏫"),
        read(102, "My hobby is painting. Every weekend I mix colours on my palette and draw landscapes. Painting helps me relax after a busy week at school.", "Mera shauk painting hai. Har weekend main rang milata hoon aur landscape banata hoon. Painting school ke busy hafte ke baad aaram deti hai.", "Naa hobby painting. Prati weekend rangulu kalipi landscapes vestatanu. Painting busy week tarvata relax chestundi.", "En hobby painting. Oru weekend rangalai kalanthu landscape varaiyiren. Painting busy week kazhinthu relax seyyum.", "Nanna hobby painting. Prati weekend rangagalu mix madkondu landscape bareyuttene. Painting busy week nantara relax maduttade.", "Ente hobby painting aanu. Oru weekend rangal kalarnnu landscape varayunnu. Painting busy week kazhinju relax cheyyum.", "🎨"),
        read(103, "My school celebrates many festivals. During Diwali we decorate classrooms with lamps. On Sports Day everyone cheers for their house teams.", "Meri school kai tyohaar manati hai. Diwali par hum classroom mein diye lagate hain. Sports Day par sab apni house team ke liye cheer karte hain.", "Maa school chala pandugalu jarupukuntundi. Diwali roju classrooms lo deepalu pettukuntam. Sports Day roju andaru house teams ki cheer chestaru.", "En palli palveru vazhthukalai kondadugirathu. Deepavali il classroomgalil deepam. Sports Day il ellarum house teams ku cheer seyyaranga.", "Nanna school hechhu habbagala kondaduttade. Deepavali dina classrooms ge deepa. Sports Day yalli ellaru house teams ge cheer madtare.", "Ente school palatharam festivalukal aghoshikkunnu. Deepavaliyil classroomsil deepam. Sports Dayil ellarum house teamsinu cheer cheyyunnu.", "🎊"),
        read(104, "My hobby is reading mystery books. I borrow two novels every month from the school library. My favourite detective always solves the case before the last page.", "Mera shauk mystery books padhna hai. Har mahine school library se do novels leta hoon. Mera pasandida detective aakhri page se pehle case solve karta hai.", "Naa hobby mystery books chadavadam. Prati nela school library nundi rendu novels teesukuntanu. Naa favourite detective last page mundu case solve chestadu.", "En hobby mystery puthakangal padithal. Oru maasam palli library il irandu novels edukiren. En favourite detective kadasi page mun case solve seyyum.", "Nanna hobby mystery pustakagalu ododu. Prati tingalu school library inda eradu novels togondu bartene. Nanna favourite detective kadime page mundu case solve maduttane.", "Ente hobby mystery pusthakangal vayikkuka. Oru masam school library il ninnu randu novels edukkunnu. Ente favourite detective avasanam page mun case solve cheyyunnu.", "🔍")
    )

    val essayQuiz: List<EnglishLessonItem> = listOf(
        quiz(151, "What does the writer love about school?", "Lekhak ko school mein kya pasand hai?", "🏫", listOf("Friendly teachers", "Only the playground", "No homework", "Long holidays"), 0),
        quiz(152, "When does the writer paint?", "Lekhak kab paint karta hai?", "🎨", listOf("Every weekend", "Only on Monday", "Never", "At midnight"), 0),
        quiz(153, "How does the school celebrate Diwali?", "School Diwali kaise manati hai?", "🪔", listOf("Decorates with lamps", "Goes on a trip", "Closes for a month", "Plays cricket only"), 0),
        quiz(154, "Where does the writer get mystery books?", "Mystery books kahan se milti hain?", "📚", listOf("School library", "A toy shop", "The canteen", "A bus stop"), 0)
    )

    val advancedTenseFlashcards: List<EnglishLessonItem> = listOf(
        wordFlash(201, "has been reading", "Padh raha hai (lamba)", "Chaduvutunnadu", "Padikkirathu", "Oduttiddane", "Vayikkunnu", "📖", "She has been reading for two hours."),
        wordFlash(202, "had finished", "Khatam kar chuka tha", "Purisindi", "Mudiththu", "Mugisi", "Kazhinju", "✅", "They had finished before the bell rang."),
        wordFlash(203, "will have gone", "Ja chuka hoga", "Vellipoyuntadu", "Sendru iruppan", "Hogiruttade", "Poyi irum", "🚶", "By noon, he will have gone home."),
        wordFlash(204, "was playing", "Khel raha tha", "Aadutunnadu", "Vilaiyadinan", "Aaduttidda", "Kalichu", "⚽", "I was playing when it started raining."),
        wordFlash(205, "have visited", "Ja chuke hain", "Vellaru", "Sendru irukkirom", "Hogiddare", "Poyi", "🗺️", "We have visited three cities this year."),
        wordFlash(206, "had been waiting", "Intezar kar raha tha", "Eduruchustunnadu", "Kaathirundhan", "Kaididda", "Kathirunnu", "⏳", "She had been waiting since morning.")
    )

    val advancedTenseQuiz: List<EnglishLessonItem> = listOf(
        quiz(251, "She ___ for the bus since 8 a.m.", "Woh subah 8 baje se bus ka ___.", "🚌", listOf("has been waiting", "waits", "waited", "will wait"), 0),
        quiz(252, "By next week, I ___ the project.", "Agle hafte tak main project ___.", "📋", listOf("will have completed", "complete", "completed", "completing"), 0),
        quiz(253, "They ___ dinner when we arrived.", "Hum aaye jab woh dinner ___.", "🍽️", listOf("were having", "have", "had", "will have"), 0),
        quiz(254, "He ___ the book before the test.", "Test se pehle woh kitab ___.", "📚", listOf("had read", "reads", "is reading", "will read"), 0),
        quiz(255, "We ___ this museum twice.", "Hum is museum mein do baar ___.", "🏛️", listOf("have visited", "visit", "visited", "visiting"), 0),
        quiz(256, "It ___ all night yesterday.", "Kal raat bhar ___ .", "🌧️", listOf("was raining", "rains", "rained", "will rain"), 0)
    )

    val directIndirectFlashcards: List<EnglishLessonItem> = listOf(
        wordFlash(301, "Direct: \"I am happy.\"", "Seedha: \"Main khush hoon.\"", "Direct: \"Nenu santosham.\"", "Direct: \"Naan santhosham.\"", "Direct: \"Naanu santosha.\"", "Direct: \"Njan santhosham.\"", "💬", "Indirect: She said that she was happy."),
        wordFlash(302, "Direct: \"We will come.\"", "Seedha: \"Hum aayenge.\"", "Direct: \"Memu vastam.\"", "Direct: \"Naanga varuvom.\"", "Direct: \"Navu bartivi.\"", "Direct: \"Njangal varum.\"", "🚶", "Indirect: They said that they would come."),
        wordFlash(303, "Direct: \"Do you like tea?\"", "Seedha: \"Kya tumhe chai pasand hai?\"", "Direct: \"Neeeku tea istama?\"", "Direct: \"Unakku tea pidikkuma?\"", "Direct: \"Ninage tea ishta aa?\"", "Direct: \"Ninakku tea ishtama?\"", "🍵", "Indirect: He asked if I liked tea."),
        wordFlash(304, "Direct: \"Close the door.\"", "Seedha: \"Darwaza band karo.\"", "Direct: \"Door mooyi.\"", "Direct: \"Kathavai moodu.\"", "Direct: \"Bere muchu.\"", "Direct: \"Vathil adachu.\"", "🚪", "Indirect: She told me to close the door.")
    )

    val directIndirectQuiz: List<EnglishLessonItem> = listOf(
        quiz(351, "Indirect of: He said, \"I am tired.\"", "Indirect banao.", "😴", listOf("He said that he was tired.", "He says I am tired.", "He said I am tired.", "He told tired."), 0),
        quiz(352, "Indirect of: She asked, \"Are you ready?\"", "Indirect banao.", "✅", listOf("She asked if I was ready.", "She said I am ready.", "She asked are you ready.", "She told ready."), 0),
        quiz(353, "Indirect of: They said, \"We will help.\"", "Indirect banao.", "🤝", listOf("They said that they would help.", "They say we will help.", "They said we help.", "They told help."), 0),
        quiz(354, "Indirect of: Mother said, \"Finish homework.\"", "Indirect banao.", "📚", listOf("Mother told me to finish homework.", "Mother said finish homework.", "Mother asked homework.", "Mother told homework."), 0),
        quiz(355, "Indirect of: He asked, \"Where is the park?\"", "Indirect banao.", "🌳", listOf("He asked where the park was.", "He said where is park.", "He told park.", "He asked park."), 0),
        quiz(356, "Indirect of: She said, \"I have finished.\"", "Indirect banao.", "✅", listOf("She said that she had finished.", "She says I have finished.", "She told finished.", "She said finish."), 0)
    )

    val homophoneFlashcards: List<EnglishLessonItem> = listOf(
        wordFlash(401, "their / there / they're", "unka / wahan / ve hain", "valla / akkada / vallu", "avanga / anga / avanga", "avara / alli / avaru", "avare / avide / avar", "📍", "Their bag is over there. They're coming."),
        wordFlash(402, "to / too / two", "ko / bhi / do", "ki / kuda / rendu", "ku / um / irandu", "ge / kooda / eradu", "ilekku / um / randu", "2️⃣", "I want to go too. I have two pens."),
        wordFlash(403, "hear / here", "sunna / yahan", "vinu / ikkada", "kekku / inge", "kelu / illi", "kettu / ivide", "👂", "Come here. Can you hear the music?"),
        wordFlash(404, "write / right", "likhna / sahi", "rayi / correct", "ezhuthu / sari", "barey / sari", "ezhuthu / sheriyaya", "✏️", "Write the right answer on the line."),
        wordFlash(405, "flower / flour", "phool / aata", "poovu / pindi", "poo / maavu", "hoovu / hittu", "poovu / podi", "🌸", "She picked a flower. Mother used flour for bread."),
        wordFlash(406, "sea / see", "samundar / dekhna", "samudram / chudu", "kadal / paar", "samudra / nodu", "kadal / kaanuka", "🌊", "We can see the sea from the hill.")
    )

    val homophoneQuiz: List<EnglishLessonItem> = listOf(
        quiz(451, "___ going to the park. (they are)", "___ park ja rahe hain.", "🚶", listOf("They're", "Their", "There", "Theyre"), 0),
        quiz(452, "Put the book over ___. (that place)", "Kitab ___ rakho.", "📍", listOf("there", "their", "they're", "ther"), 0),
        quiz(453, "I have ___ brothers. (number)", "Mere ___ bhai hain.", "👦", listOf("two", "to", "too", "tow"), 0),
        quiz(454, "Can you ___ me? (listen)", "Kya tum mujhe ___ sakte ho?", "👂", listOf("hear", "here", "heer", "hare"), 0),
        quiz(455, "Please ___ your name. (put on paper)", "Apna naam ___ .", "✏️", listOf("write", "right", "rite", "wright"), 0),
        quiz(456, "The ___ is very salty. (ocean)", "___ bahut namkeen hai.", "🌊", listOf("sea", "see", "cee", "sie"), 0)
    )

    val idiomFlashcards: List<EnglishLessonItem> = listOf(
        wordFlash(501, "piece of cake", "bahut aasaan", "chala easy", "romba easy", "thumba easy", "valare easy", "🍰", "The test was a piece of cake."),
        wordFlash(502, "break the ice", "shuruat karna", "modalu pettadam", "thodanguthal", "aarambhisi", "aarambhikkuka", "🧊", "He told a joke to break the ice."),
        wordFlash(503, "under the weather", "tabiyat kharab", "fever", "sari illai", "fever", "fever", "🤒", "She stayed home because she was under the weather."),
        wordFlash(504, "hit the books", "padhai karna", "chaduvukovadam", "padippu", "odabeku", "padikkuka", "📚", "Exam is near, so I must hit the books."),
        wordFlash(505, "once in a blue moon", "bahut kam", "chala takkuva", "romba rare", "thumba rare", "valare rare", "🌙", "We eat out once in a blue moon."),
        wordFlash(506, "cost an arm and a leg", "bahut mehnga", "chala costly", "romba costly", "thumba costly", "valare costly", "💰", "That bicycle cost an arm and a leg.")
    )

    val idiomQuiz: List<EnglishLessonItem> = listOf(
        quiz(551, "'Piece of cake' means ___", "'Piece of cake' ka matlab ___", "🍰", listOf("very easy", "a dessert", "a big cake", "a puzzle"), 0),
        quiz(552, "'Break the ice' means ___", "'Break the ice' ka matlab ___", "🧊", listOf("start a conversation", "freeze water", "break glass", "stop talking"), 0),
        quiz(553, "'Under the weather' means ___", "'Under the weather' ka matlab ___", "🤒", listOf("feeling ill", "standing outside", "watching clouds", "playing in rain"), 0),
        quiz(554, "'Hit the books' means ___", "'Hit the books' ka matlab ___", "📚", listOf("study hard", "throw books", "buy books", "hide books"), 0)
    )

    val readingPassages: List<EnglishLessonItem> = listOf(
        read(601, "The old lighthouse stood on a rocky cliff above the crashing waves. Every evening, its bright beam swept across the dark sea, guiding fishermen safely home. One stormy night, young Priya noticed the light had stopped turning. Without waiting, she climbed the narrow stairs, found a tangled rope, and fixed the lamp just in time for the returning boats.", "Purana lighthouse chattaan par khada tha. Har shaam uski roshni samundar par phailti thi. Ek toofani raat Priya ne dekha roshni ruk gayi. Woh seedhiyon par chadhi aur samay par lamp theek kar di.", "Pazhaya lighthouse rock meeda undedi. Prati evening velugu samudram meeda padedi. Oka stormy night Priya light aagipoyindi ani gamaninchindi. Aame narrow steps ekkindi mariyu lamp repair chesindi.", "Pazhaya lighthouse kal malai mele nindru. Oru maalai velicham kadalil paranthathu. Oru stormy iravu Priya light nindraathu kandu. Avar narrow steps eeri lamp repair seythaar.", "Hale lighthouse rock mele ninditu. Prati sanje belaku samudradalli haraditu. Ondu stormy ratri Priya light nintitu nodida. Avaru steps eeri lamp repair madidaru.", "Pazhaya lighthouse kal parathil ninnu. Oru sanja velicham kadalil vyapichu. Oru stormy rathri Priya light ninnathu kandu. Aval narrow steps kayari lamp repair cheythu.", "🗼"),
        read(602, "Climate change is affecting forests around the world. In our state, scientists planted thousands of native trees to bring back birds and cool the air. Students joined the green drive, measuring saplings and writing reports. Their teacher explained that small actions, like saving water and planting one tree, can protect the planet for future generations.", "Climate change jangalon ko prabhavit kar raha hai. Hamare rajya mein scientists ne hazaron ped lagaye. Students ne green drive mein hissa liya. Chhote kadam bhi planet ko bacha sakte hain.", "Climate change forests ni affect chestondi. Mana state lo scientists vela chettulu nattaru. Students green drive lo join ayyaru. Chinna panulu kuda planet ni rakshistayi.", "Climate change kaadugalai prabhavitam seyyugirathu. Nammal state il scientists palai maram nattinar. Students green drive il join seythar. Siru seyalgalum planet ai kaappathum.", "Climate change forestgalannu prabhavitam maduttide. Namma state nalli scientists saavira maragalu nattidaru. Students green drive nalli join madidaru.", "Climate change kavukale prabhavikkunnu. Nammude state il scientists aayiram maram nattu. Students green drive il join cheythu. Cheriya prayathnangalum planet rakshikkum.", "🌳"),
        read(603, "When the museum opened a new space wing, our class received special passes. We touched a model of the Moon, learned how rockets escape gravity, and asked the guide why stars twinkle. Back in class, we wrote essays comparing Earth and Mars, using facts from the visit to support our ideas.", "Museum ne naya space wing khola. Hamari class ko special passes mile. Humne Moon ka model chhua aur rockets ke baare mein seekha. Wapas class mein humne Earth aur Mars par essay likha.", "Museum kotta space wing open chesindi. Maa class ki special passes icharu. Moon model touch chesi rockets gurinchi telusukunnam. Class lo Earth Mars essays rayam.", "Museum puthiya space wing thirandhadhu. Nangalukku special passes kidaithana. Nila model touch seithu rockets patri kathukkonam. Class il Earth Mars essays ezhuthinom.", "Museum hosa space wing open maditu. Namma class ge special passes sigitu. Moon model touch madidaru rockets bagge kalitukondaru. Class nalli Earth Mars essays bareyidaru.", "Museum puthiya space wing thurannu. Nammude classinu special passes labhichu. Moon model touch cheythu rockets pati padichu. Class il Earth Mars essays ezhuthi.", "🚀"),
        read(604, "The town fair returned after two quiet years. Stalls sold handmade toys, spicy snacks, and colourful kites. A storytelling tent gathered the longest queue because the narrator mixed jokes with folktales. At sunset, families released lanterns into the sky, wishing for peace and good harvest.", "Do saal baad town fair lauta. Stalls par toys, snacks aur patang bikay. Storytelling tent par sabse lambi line thi. Suraj dhalte hi parivar ne lanterns chhode.", "Rendu samvatsala tarvata town fair vacchindi. Stalls lo toys, snacks, kites ammuthunnayi. Storytelling tent lo longest queue undedi. Sunset ayyaka lanterns release chesaru.", "Irandu varudam kazhinthu town fair thirumbi vandhadhu. Stalls il toys, snacks, kites. Storytelling tent il neenda queue. Sooriyan astamanaththudan lanterns release seythar.", "Eradu varsha nantara town fair banditu. Stalls nalli toys, snacks, kites. Storytelling tent nalli dodd queue. Sooryana astamanadalli lanterns release madidaru.", "Randu varsham kazhinju town fair thirichu vannu. Stalls il toys, snacks, kites. Storytelling tent il nereya queue. Sooryan astamanichappol lanterns release cheythu.", "🎪")
    )

    val readingQuiz: List<EnglishLessonItem> = listOf(
        quiz(651, "What did Priya fix in the lighthouse?", "Priya ne lighthouse mein kya theek kiya?", "🗼", listOf("The lamp", "The boat", "The cliff", "The rope only"), 0),
        quiz(652, "Why did students join the green drive?", "Students green drive mein kyun shamil hue?", "🌳", listOf("To plant and measure saplings", "To cut trees", "To watch TV", "To sell toys"), 0),
        quiz(653, "What did the class compare in essays?", "Class ne essays mein kya compare kiya?", "🚀", listOf("Earth and Mars", "Sun and Moon only", "Cats and dogs", "Cars and buses"), 0),
        quiz(654, "Which stall had the longest queue?", "Kis stall par sabse lambi line thi?", "🎪", listOf("Storytelling tent", "Snack stall", "Toy stall", "Kite stall"), 0),
        quiz(655, "When did families release lanterns?", "Parivar ne lanterns kab chhode?", "🏮", listOf("At sunset", "At midnight", "In the morning", "Never"), 0),
        quiz(656, "What guides fishermen in the first story?", "Pehli kahani mein machhuaron ko kya guide karta hai?", "🌊", listOf("The lighthouse beam", "A compass only", "A map in a book", "A radio song"), 0)
    )

    val letterWritingReads: List<EnglishLessonItem> = listOf(
        read(701, "Write an informal letter to your cousin inviting them to your birthday party. Mention the date, time, games, and what food you will serve.", "Apne cousin ko birthday party ke liye informal letter likho. Date, time, games aur khana likho.", "Mee cousin ki birthday party ki informal letter rayandi. Date, time, games mariyu food cheppandi.", "Ungal cousin ku birthday party ku informal letter ezhudungal. Date, time, games, food mention seyyungal.", "Nimma cousin ge birthday party ge informal letter bareyiri. Date, time, games, food helri.", "Ninte cousininu birthday partyilekku informal letter ezhuthuka. Date, time, games, food mention cheyyuka.", "🎂"),
        read(702, "Write a letter to your friend describing a school trip you enjoyed. Include where you went, what you learned, and your favourite moment.", "School trip ke baare mein dost ko letter likho. Kahan gaye, kya seekha, pasandida pal likho.", "School trip gurinchi friend ki letter rayandi. Ekkadiki vellaru, emi nerchukunnaru, best moment cheppandi.", "School trip patri nanbanukku letter ezhudungal. Enga sendrineergal, enna kathukkonineergal.", "School trip bagge friend ge letter bareyiri. Elli hogidri, enu kalitukondri, best moment helri.", "School trip pati snehathinu letter ezhuthuka. Evide poyi, enthu padichu, best moment mention cheyyuka.", "🚌"),
        read(703, "Write a thank-you letter to your neighbour who helped you during a power cut. Explain how they helped and why you are grateful.", "Bijli jaane par madad karne wale padosi ko thank-you letter likho.", "Power cut appudu sahayam chesina pakka inti vaariki thank-you letter rayandi.", "Power cut il udhavi seitha padosisukku thank-you letter ezhudungal.", "Power cut nalli sahaya madida padosharige thank-you letter bareyiri.", "Power cut il sahayichcha padoshikkaranu thank-you letter ezhuthuka.", "💡"),
        read(704, "Write a letter to your grandparents telling them about your new hobby. Describe what you need, how often you practise, and what you hope to learn.", "Dada-dadi ko naye hobby ke baare mein letter likho.", "Kotta hobby gurinchi grandparents ki letter rayandi.", "Pudhiya hobby patri paattiyavargalukku letter ezhudungal.", "Hosa hobby bagge ajjajjannige letter bareyiri.", "Puthiya hobby pati grandparentsinu letter ezhuthuka.", "👴")
    )

    val letterWritingQuiz: List<EnglishLessonItem> = listOf(
        quiz(751, "How do you start an informal letter to a friend?", "Dost ko informal letter kaise shuru karein?", "✉️", listOf("Dear [Name],", "To Whom It May Concern,", "Respected Sir,", "Subject:"), 0),
        quiz(752, "What should an invitation letter include?", "Invitation letter mein kya hona chahiye?", "🎉", listOf("Date and time", "Only your name", "A maths sum", "A map of India"), 0),
        quiz(753, "How do you end an informal letter?", "Informal letter kaise khatam karein?", "📝", listOf("Yours lovingly,", "Yours faithfully,", "Officially yours,", "Regards only"), 0),
        quiz(754, "A thank-you letter should express ___", "Thank-you letter mein ___ hona chahiye.", "🙏", listOf("Gratitude", "Anger", "A complaint", "A riddle"), 0)
    )

    fun itemsFor(
        lessonType: EnglishLessonType,
        mode: EngineMode
    ): List<EnglishLessonItem> = when (lessonType) {
        EnglishLessonType.ESSAYS -> when (mode) {
            EngineMode.READ, EngineMode.FLASHCARD -> essayReads
            else -> essayQuiz
        }
        EnglishLessonType.ADVANCED_TENSES -> when (mode) {
            EngineMode.FLASHCARD, EngineMode.READ -> advancedTenseFlashcards
            else -> advancedTenseQuiz
        }
        EnglishLessonType.DIRECT_INDIRECT -> when (mode) {
            EngineMode.FLASHCARD, EngineMode.READ -> directIndirectFlashcards
            else -> directIndirectQuiz
        }
        EnglishLessonType.HOMOPHONES -> when (mode) {
            EngineMode.FLASHCARD, EngineMode.READ -> homophoneFlashcards
            else -> homophoneQuiz
        }
        EnglishLessonType.IDIOMS -> when (mode) {
            EngineMode.FLASHCARD, EngineMode.READ -> idiomFlashcards
            else -> idiomQuiz
        }
        EnglishLessonType.READING -> when (mode) {
            EngineMode.READ, EngineMode.FLASHCARD -> readingPassages
            else -> readingQuiz
        }
        EnglishLessonType.LETTER_WRITING -> when (mode) {
            EngineMode.READ, EngineMode.FLASHCARD -> letterWritingReads
            else -> letterWritingQuiz
        }
    }

    fun allItems(): List<EnglishLessonItem> =
        essayReads + essayQuiz + advancedTenseFlashcards + advancedTenseQuiz +
            directIndirectFlashcards + directIndirectQuiz + homophoneFlashcards + homophoneQuiz +
            idiomFlashcards + idiomQuiz + readingPassages + readingQuiz +
            letterWritingReads + letterWritingQuiz

    fun byId(id: Int): EnglishLessonItem? = allItems().find { it.id == id }

    private fun wordFlash(
        id: Int, word: String, hi: String, te: String, ta: String, kn: String, ml: String,
        emoji: String, sentence: String
    ): EnglishLessonItem = EnglishLessonItem(
        id = id, promptEn = word, promptHi = hi, promptTe = te, promptTa = ta,
        promptKn = kn, promptMl = ml, hindiLabel = hi, teluguLabel = te, tamilLabel = ta,
        kannadaLabel = kn, malayalamLabel = ml, emoji = emoji, word = word, sentence = sentence
    )

    private fun read(
        id: Int, en: String, hi: String, te: String, ta: String, kn: String, ml: String, emoji: String
    ): EnglishLessonItem = EnglishLessonItem(
        id = id, promptEn = en, promptHi = hi, promptTe = te, promptTa = ta,
        promptKn = kn, promptMl = ml, hindiLabel = hi, teluguLabel = te, tamilLabel = ta,
        kannadaLabel = kn, malayalamLabel = ml, emoji = emoji, sentence = en
    )

    private fun quiz(
        id: Int, en: String, hi: String, emoji: String, options: List<String>, correctIndex: Int
    ): EnglishLessonItem = EnglishLessonItem(
        id = id, promptEn = en, promptHi = hi, promptTe = hi, promptTa = hi,
        promptKn = hi, promptMl = hi, emoji = emoji, options = options, correctIndex = correctIndex
    )
}
