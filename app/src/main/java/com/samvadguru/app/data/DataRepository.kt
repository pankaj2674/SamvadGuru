package com.samvadguru.app.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.SelfImprovement
import com.samvadguru.app.model.Category
import com.samvadguru.app.model.TipItem

object DataRepository {

    val categories: List<Category> = listOf(
        Category(
            id = "starters",
            title = "संभाषण सुरुवात",
            subtitle = "नैसर्गिकपणे बोलणे कसे सुरू करावे",
            icon = Icons.Rounded.ChatBubbleOutline,
            accentHex = 0xFFFF4B72
        ),
        Category(
            id = "attraction",
            title = "ती स्वतःहून कशी बोलेल?",
            subtitle = "आकर्षण आणि कुतूहल निर्माण करा",
            icon = Icons.Rounded.AutoAwesome,
            accentHex = 0xFF8A56AC
        ),
        Category(
            id = "formulas",
            title = "१००% वर्किंग फॉर्म्युले",
            subtitle = "सिद्ध मानसशास्त्रीय तंत्रे",
            icon = Icons.Rounded.Psychology,
            accentHex = 0xFFFF4B72
        ),
        Category(
            id = "chatting",
            title = "चॅटिंग ट्रिक्स",
            subtitle = "WhatsApp आणि Instagram टिप्स",
            icon = Icons.Rounded.Forum,
            accentHex = 0xFF8A56AC
        ),
        Category(
            id = "body_language",
            title = "बॉडी लँग्वेज आणि आत्मविश्वास",
            subtitle = "देहबोली आणि ग्रूमिंग चेकलिस्ट",
            icon = Icons.Rounded.SelfImprovement,
            accentHex = 0xFFFF4B72
        )
    )

    val tips: List<TipItem> = listOf(
        // 1. संभाषण सुरुवात (Conversation Starters)
        TipItem(
            id = "st_1",
            categoryId = "starters",
            title = "परिसराचे निरीक्षण (Observational Opener)",
            explanation = "कॅफे, कॉलेज किंवा इव्हेंटमध्ये असताना तिच्या किंवा तुमच्या दोघांच्या आजूबाजूच्या गोष्टींवरून बोलणे सुरू करा. यामुळे बोलणे खूप नैसर्गिक वाटते आणि कोणताही बनावटपणा जाणवत नाही.",
            example = "कॅफेमध्ये: \"इथली कोल्ड कॉफी खरंच चांगली असते का, की फक्त दिसायला भारी आहे? मी पहिल्यांदाच आलोय.\""
        ),
        TipItem(
            id = "st_2",
            categoryId = "starters",
            title = "छोटा सल्ला मागा (Opinion Opener)",
            explanation = "मुलींना आपले मत किंवा सल्ला द्यायला आवडते. एखाद्या साध्या गोष्टीवर तिचा छोटा सल्ला मागितल्यास ती सहज संवाद साधते आणि तुम्हाला मान देते.",
            example = "\"एक मिनिट, मला माझ्या बहिणीसाठी गिफ्ट घ्यायचं आहे. मुलींना या दोन रंगांपैकी कोणता रंग जास्त आवडेल?\""
        ),
        TipItem(
            id = "st_3",
            categoryId = "starters",
            title = "प्रामाणिक आणि वेगळी स्तुती (Genuine Compliment)",
            explanation = "तिच्या दिसण्यापेक्षा तिच्या निवडीचे, स्टाईलचे किंवा एखाद्या छोट्या गोष्टीचे कौतुक करा. याने तुम्ही इतर मुलांपेक्षा वेगळे आणि समजूतदार ठरता.",
            example = "\"तुझी ही बॅग किंवा घड्याळ खूप युनिक आहे, तुझी चॉईस खरंच छान आहे.\""
        ),
        TipItem(
            id = "st_4",
            categoryId = "starters",
            title = "सिच्युएशनल ह्युमर (Situational Humor)",
            explanation = "सध्याच्या परिस्थितीवर हलकाफुलका आणि सकारात्मक विनोद करा. हसऱ्या चेहऱ्याने केलेली सुरुवात समोरच्याचा ताण कमी करते.",
            example = "लांब रांगेत उभे असताना: \"या रांगेचा वेग बघून वाटतंय, आपण इथेच नवीन वर्ष साजरं करणार आहोत!\""
        ),
        TipItem(
            id = "st_5",
            categoryId = "starters",
            title = "पहिल्या भेटीत काय टाळावे?",
            explanation = "नुसते 'Hi', 'Hello', 'कशी आहेस?' असे कंटाळवाणे प्रश्न टाळा. तसेच तिच्या वैयक्तिक आयुष्याबद्दल लगेच जास्त प्रश्न विचारू नका.",
            example = "चूक: \"Hi, नाव काय? कुठे राहतेस?\" \nबरोबर: \"अरे, तू पण हेच पुस्तक वाचतेस का? मलाही हा लेखक खूप आवडतो.\""
        ),
        TipItem(
            id = "st_6",
            categoryId = "starters",
            title = "पुस्तक किंवा म्युझिकवरून सुरुवात",
            explanation = "जर तिच्या हातात एखादे पुस्तक असेल किंवा ती हेडफोन्स लावून गाणी ऐकत असेल, तर त्यावरून उत्सुकतेने प्रश्न विचारा.",
            example = "\"हे पुस्तक खूप प्रसिद्ध आहे ना? तुला याचा शेवट कसा वाटला? (स्पॉयलर नको बरं का!)\""
        ),

        // 2. ती स्वतःहून कशी बोलेल? (Attraction & Curiosity)
        TipItem(
            id = "at_1",
            categoryId = "attraction",
            title = "३-सेकंद आय कॉन्टॅक्ट आणि स्मितहास्य",
            explanation = "जेव्हा ती तुमच्याकडे पाहते, तेव्हा लगेच नजर चोरू नका. ३ सेकंद शांतपणे नजरेला नजर भिडवा आणि एक आत्मविश्वासपूर्ण हलके स्मितहास्य द्या.",
            example = "नजर मिळाल्यावर घाई न करता हळूच स्माईल द्या आणि नंतर तुमच्या कामाकडे लक्ष द्या. यामुळे तिच्या मनात कुतूहल निर्माण होते."
        ),
        TipItem(
            id = "at_2",
            categoryId = "attraction",
            title = "स्वतःच्या जगात मग्न राहा (High-Value Vibe)",
            explanation = "सतत तिच्याकडेच पाहत राहण्याऐवजी तुमच्या कामात, मित्रांमध्ये किंवा छंदामध्ये आनंदी राहा. आनंदी आणि व्यस्त व्यक्तीकडे लोक आपोआप आकर्षित होतात.",
            example = "तुम्ही तुमच्या ध्येयावर किंवा छंदावर लक्ष केंद्रित करता, तेव्हा ती स्वतःहून विचारते: \"तू नेहमी इतका बिझी आणि आनंदी कसा असतोस?\""
        ),
        TipItem(
            id = "at_3",
            categoryId = "attraction",
            title = "सोशल प्रूफ आणि स्टोरी हुक्स",
            explanation = "Instagram किंवा WhatsApp वर अशा स्टोरीज ठेवा ज्यावर तिला रिप्लाय देण्याची इच्छा होईल—जसे की एखादा सुंदर प्रवास, कॉफी, पाळीव प्राणी किंवा गमतीशीर पोल.",
            example = "स्टोरीवर दोन पर्याय द्या: \"पुणेकर: चहा की कॉफी?\" किंवा एखाद्या सुंदर ठिकाणाचा फोटो टाकून लिहा: \"ओळखा पाहू ही जागा कोणती?\""
        ),
        TipItem(
            id = "at_4",
            categoryId = "attraction",
            title = "रहस्यमयता (The Mystery Formula)",
            explanation = "पहिल्याच भेटीत स्वतःबद्दलची सगळी माहिती देऊन टाकू नका. कमी बोला आणि तिला जास्त बोलू द्या. थोडे रहस्य ठेवल्यास ती तुमच्याबद्दल अधिक जाणून घेण्याचा प्रयत्न करेल.",
            example = "ती: \"तू वीकेंडला काय केलंस?\" \nतुम्ही: \"एक छोटासा सरप्राईज प्लॅन होता, नंतर कधीतरी निवांत सांगेन.\""
        ),
        TipItem(
            id = "at_5",
            categoryId = "attraction",
            title = "सकारात्मक ऊर्जा (Approachable Body Language)",
            explanation = "तुमच्या चेहऱ्यावर शांत आणि प्रसन्न भाव ठेवा. हात बांधून बसण्याऐवजी मोकळेपणाने उभे राहा, ज्यामुळे तिला तुमच्याशी बोलायला सुरक्षित आणि सोपे वाटेल.",
            example = "कोणीही जवळ आल्यास मोबाईल बाजूला ठेवून लक्ष देणे, यामुळे समोरच्याला महत्त्वाचे वाटते."
        ),
        TipItem(
            id = "at_6",
            categoryId = "attraction",
            title = "लहानशी मदत आणि आभार",
            explanation = "प्रसंगावधान राखून छोटी मदत करा (उदा. दार उघडणे किंवा पडलेली वस्तू उचलणे) आणि त्या बदल्यात कोणत्याही अपेक्षेशिवाय फक्त एक स्माईल द्या.",
            example = "\"काही हरकत नाही, इट्स ओके!\" असे म्हणून पुढे निघून जाणे तिला तुमच्याबद्दल विचार करायला लावते."
        ),

        // 3. १००% वर्किंग फॉर्म्युले (Conversation Formulas)
        TipItem(
            id = "fm_1",
            categoryId = "formulas",
            title = "F.O.R.D. फॉर्म्युला",
            explanation = "संभाषण कधीच थांबू नये म्हणून हा फॉर्म्युला वापरा: F (Family - कुटुंब), O (Occupation - काम/शिक्षण), R (Recreation - छंद), D (Dreams - स्वप्ने).",
            example = "\"तुला वीकेंडला काय करायला आवडतं? (Recreation) मला तर नवीन ठिकाणी फिरायला खूप आवडतं.\""
        ),
        TipItem(
            id = "fm_2",
            categoryId = "formulas",
            title = "Push-Pull टेक्निक",
            explanation = "यामध्ये थोडी गोड मस्करी (Push) आणि लगेचच एक खरी स्तुती (Pull) असते. यामुळे संभाषणात मजा आणि आकर्षण टिकून राहते.",
            example = "\"तू दिसायला खूप शांत वाटतेस (Pull), पण मला खात्री आहे तू ग्रुपमधली सर्वात खोडकर मुलगी असशील! (Push)\""
        ),
        TipItem(
            id = "fm_3",
            categoryId = "formulas",
            title = "Open-Ended प्रश्न",
            explanation = "'हो' किंवा 'नाही' मध्ये उत्तर येणारे प्रश्न विचारू नका. 'कसे', 'का', 'काय वाटते' असे प्रश्न विचारा जेणेकरून ती सविस्तर बोलेल.",
            example = "चूक: \"तुला फिरायला आवडतं का?\" \nबरोबर: \"तुझी आतापर्यंतची सर्वात आवडती ट्रिप कोणती होती आणि का?\""
        ),
        TipItem(
            id = "fm_4",
            categoryId = "formulas",
            title = "Conversational Threading",
            explanation = "ती बोलत असताना तिच्या वाक्यातील एखादा महत्त्वाचा शब्द पकडा आणि त्यावर पुढचा प्रश्न किंवा तुमचा अनुभव जोडा.",
            example = "ती: \"मी आज खूप थकलेय, ऑफिसमधून आल्यावर कॉफी प्यायले.\" \nतुम्ही: \"अरे वा, तू कोणती कॉफी पितेस? ब्लॅक की कोल्ड?\""
        ),
        TipItem(
            id = "fm_5",
            categoryId = "formulas",
            title = "योग्य वेळी निरोप घेणे (High-Point Exit)",
            explanation = "संभाषण खूप रंगात आलेले असतानाच स्वतःहून निरोप घ्या. यामुळे तिला तुमच्याशी अजून बोलावेसे वाटेल आणि ती पुढच्या भेटीची वाट पाहील.",
            example = "\"तुझ्याशी बोलून खूप छान वाटलं, पण मला आता एका कामासाठी निघावं लागेल. आपण नक्कीच पुढे बोलू!\""
        ),
        TipItem(
            id = "fm_6",
            categoryId = "formulas",
            title = "Statement of Empathy",
            explanation = "प्रश्न विचारण्याऐवजी तिच्या भावना समजून घेणारे वाक्य बोला. यामुळे ती तुमच्याशी भावनिकदृष्ट्या जोडली जाते.",
            example = "\"मला वाटतं हे काम पूर्ण करताना तुझी खूप धावपळ झाली असेल ना?\""
        ),

        // 4. चॅटिंग ट्रिक्स (WhatsApp & Instagram)
        TipItem(
            id = "ch_1",
            categoryId = "chatting",
            title = "पहिल्या मेसेजचे बेस्ट पर्याय (Best DM Openers)",
            explanation = "नुसता 'Hi' पाठवण्यापेक्षा तिच्या प्रोफाइल, बायो किंवा स्टोरीशी संबंधित काहीतरी मजेशीर किंवा कुतूहलजनक मेसेज करा.",
            example = "\"तुझ्या स्टोरीमधली ती जागा खूप भारी आहे! हे पुण्याजवळ आहे का?\""
        ),
        TipItem(
            id = "ch_2",
            categoryId = "chatting",
            title = "ड्राय टेक्स्टिंग (Dry Texting) कसे टाळावे?",
            explanation = "'Hmm', 'Ok', 'K' असे छोटे रिप्लाय देऊ नका. त्याऐवजी तुमच्या उत्तरामध्ये थोडी भावना किंवा पुढचा विषय जोडा.",
            example = "चूक: \"Ok\" \nबरोबर: \"चालेल, पण उद्या नक्की सांग काय झालं ते!\""
        ),
        TipItem(
            id = "ch_3",
            categoryId = "chatting",
            title = "व्हॉइस नोट्स आणि इमोजींचा योग्य वापर",
            explanation = "मोठ्या पॅराग्राफऐवजी कधीकधी १५-२० सेकंदांची शांत व्हॉइस नोट पाठवा. आवाजामुळे तुमचा आत्मविश्वास आणि आपलेपणा जाणवतो. मोजकेच इमोजी वापरा.",
            example = "\"हे टाईप करायला खूप मोठं होईल, म्हणून व्हॉइस नोट पाठवलीये...\" (हसऱ्या स्वरात बोला)."
        ),
        TipItem(
            id = "ch_4",
            categoryId = "chatting",
            title = "रिप्लाय टायमिंग आणि बॅलन्स",
            explanation = "ती रिप्लाय द्यायला वेळ घेत असेल तर तुम्हीही लगेच सेकंदात रिप्लाय देऊ नका. स्वतःच्या कामात व्यस्त राहा आणि नैसर्गिक गतीने रिप्लाय द्या.",
            example = "स्वतःचा स्वाभिमान आणि वेळ जपा; यामुळे समोरच्याला तुमच्या वेळेची किंमत कळते."
        ),
        TipItem(
            id = "ch_5",
            categoryId = "chatting",
            title = "कॉलवर किंवा भेटण्यावर बोलणे कसे न्यावे?",
            explanation = "फक्त चॅटिंगवर अडकून राहू नका. जेव्हा चॅटिंगमध्ये चांगला मूड असेल, तेव्हा सहज कॉल किंवा कॉफीसाठी विचारा.",
            example = "\"हे सगळं चॅटवर बोलण्यापेक्षा उद्या संध्याकाळी कॉफी पिताना बोलूया का?\""
        ),
        TipItem(
            id = "ch_6",
            categoryId = "chatting",
            title = "मीम्स (Memes) आणि रील्सचा वापर",
            explanation = "दिवसभर रील्सचा भडिमार करू नका. दिवसातून एखादे असे रील किंवा मीम पाठवा जे तुमच्या दोघांच्या संभाषणाशी जोडलेले असेल.",
            example = "\"हे रील बघून मला लगेच तुझी आठवण आली, तू पण अशीच करतेस ना? 😂\""
        ),

        // 5. बॉडी लँग्वेज आणि आत्मविश्वास (Body Language & Grooming)
        TipItem(
            id = "bl_1",
            categoryId = "body_language",
            title = "खांदे ताठ आणि शांत चाल (Confident Posture)",
            explanation = "चालताना किंवा बसताना खांदे झुकवू नका. पाठ सरळ ठेवा, मान वर ठेवा आणि घाई न करता शांतपणे चाला.",
            example = "खोलीत प्रवेश करताना घाई न करता शांतपणे आजूबाजूला पाहून चाला; यामुळे तुमचा आत्मविश्वास दिसतो."
        ),
        TipItem(
            id = "bl_2",
            categoryId = "body_language",
            title = "आवाजाचा टोन आणि वेग",
            explanation = "घाईघाईत आणि खूप मोठ्याने बोलू नका. तुमचा आवाज स्पष्ट, शांत आणि थोडा खालच्या पट्टीत (Calm & Deep) ठेवा.",
            example = "बोलताना प्रत्येक शब्दावर घाई करण्याऐवजी थोडा पॉझ (Pause) घ्या, याने तुमच्या बोलण्याला वजन येते."
        ),
        TipItem(
            id = "bl_3",
            categoryId = "body_language",
            title = "पर्सनल स्पेसचा आदर",
            explanation = "बोलताना समोरच्या व्यक्तीच्या खूप जवळ उभे राहू नका. योग्य अंतर (सुमारे २-३ फूट) राखल्यास समोरची मुलगी सुरक्षित आणि आरामदायी वाटते.",
            example = "तिच्या डोळ्यांत पाहून बोला, पण तिची वैयक्तिक जागा (Personal Space) जपा."
        ),
        TipItem(
            id = "bl_4",
            categoryId = "body_language",
            title = "नीटनेटकेपणा आणि ग्रूमिंग चेकलिस्ट",
            explanation = "महागड्या कपड्यांपेक्षा स्वच्छ, इस्त्री केलेले आणि तुमच्या अंगावर नीट बसणारे (Well-fitted) कपडे महत्त्वाचे असतात. स्वच्छ बूट आणि सौम्य परफ्यूम वापरा.",
            example = "बाहेर पडण्यापूर्वी: स्वच्छ नखे, नीटनेटके केस/दाढी, फ्रेश श्वास आणि हलकासा चांगला परफ्यूम."
        ),
        TipItem(
            id = "bl_5",
            categoryId = "body_language",
            title = "मोकळे हात आणि हावभाव (Open Gestures)",
            explanation = "खिशात हात घालून किंवा हातांची घडी घालून बोलण्याऐवजी बोलताना हातांचा नैसर्गिक वापर करा. यामुळे तुम्ही प्रामाणिक आणि आत्मविश्वासू दिसता.",
            example = "बोलताना तळहात समोरच्याला दिसतील असे ठेवा, ते विश्वास निर्माण करतात."
        ),
        TipItem(
            id = "bl_6",
            categoryId = "body_language",
            title = "सक्रिय ऐकणे (Active Listening)",
            explanation = "ती बोलत असताना मधूनच मोबाईल पाहू नका. तिच्या बोलण्याकडे पूर्ण लक्ष द्या आणि मान हलवून प्रतिसाद द्या.",
            example = "तिच्या डोळ्यांकडे पाहून ऐका आणि तिचे बोलणे पूर्ण झाल्यावरच तुमचे मत मांडा."
        )
    )

    fun getTipsByCategory(categoryId: String): List<TipItem> {
        return tips.filter { it.categoryId == categoryId }
    }

    fun getCategoryById(categoryId: String): Category? {
        return categories.find { it.id == categoryId }
    }

    fun searchTips(query: String): List<TipItem> {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) return emptyList()
        return tips.filter {
            it.title.contains(trimmed, ignoreCase = true) ||
                it.explanation.contains(trimmed, ignoreCase = true) ||
                it.example.contains(trimmed, ignoreCase = true)
        }
    }
}
