package com.example.ui.translation

enum class AppLanguage {
    AR, EN
}

object Translation {
    private val translations = mapOf(
        AppLanguage.AR to mapOf(
            "app_name" to "سكولبت آي",
            "tagline" to "بنيتك الجسدية، محسنة بالكامل",
            "bulk_phase" to "مرحلة التضخيم (اليوم ٢٥)",
            "cutting_phase" to "مرحلة التنشيف (اليوم ٢٥)",
            "dashboard" to "الرئيسية",
            "analysis" to "التحليل ٣D",
            "workouts" to "التمارين",
            "nutrition" to "التغذية",
            "scan_now" to "ابدأ المسح الآن (٣D ذكاء اصطناعي)",
            "avatar_title" to "مجسم حراري ثلاثي الأبعاد لجسدك",
            "avatar_desc" to "اسحب لتدوير المجسم العضلي",
            "lagging_muscles_title" to "تم اكتشاف عضلات متأخرة بالمسح",
            "lagging_muscles_desc" to "حجم عضلات الكتف الجانبية وأعلى الصدر أقل من المستوى المستهدف.",
            "delt_deficit" to "-١٥٪ حجم الدالية الجانبية",
            "chest_deficit" to "-١٠٪ الجزء العلوي للصدر",
            "quad_dev" to "+١٢٪ عضلات فخذ أمامية متطورة",
            "lat_dev" to "+٥٪ عضلات مجنحة متطورة",
            "tricep_deficit" to "-٥٪ عجز الرأس الطويل للتراي",
            "biometrics_header" to "التحليل العضلي ثلاثي الأبعاد",
            "biometrics_subtitle" to "قياسات الحجم الحيوي ومتابعة دقيقة لأهدافك العضلية",
            "drag_to_rotate" to "اسحب لتدوير الهيكل العضلي",
            "physique_goal" to "ضبط هدف البنية الجسدية",
            "bulking_phase_btn" to "مرحلة التضخيم",
            "cutting_phase_btn" to "مرحلة التنشيف",
            "isolated_stats_header" to "إحصائيات التحليل العضلي المنفصل",
            "workout_integration" to "دمج التمارين: ",
            "routine_label" to "الروتين الموصى به: ",
            "deficit_text" to "عجز",
            "developed_text" to "متطورة",
            "training_header" to "خطة التدريب الديناميكية",
            "training_subtitle" to "تمارين تصحيحية للمناطق المتأخرة المستهدفة",
            "workout_focus" to "تركيز التمرين: ",
            "hide_form" to "إخفاء مدرب الحركة",
            "show_form" to "عرض محاكاة الحركة ثلاثية الأبعاد",
            "live_motion" to "تتبع مباشر للحركة",
            "elbow_angle" to "زاوية المرفق: ",
            "shoulder_range" to "مدى حركة الكتف: ",
            "knee_depth" to "عمق الركبة: ",
            "lat_contraction" to "انقباض اللاتس: ",
            "nutrition_header" to "الاستراتيجية الغذائية",
            "nutrition_subtitle" to "أرقام المغذيات الكبرى المستهدفة بدقة",
            "metabolic_phase" to "المرحلة الحالية لعمليات الأيض",
            "kcal_logged" to "السعرات المسجلة",
            "macro_wheel_title" to "عجلة المغذيات الكبرى المباشرة",
            "macro_wheel_subtitle" to "تتبع تقدم المغذيات مقابل احتياجك اليومي",
            "suggested_meal" to "الوجبة المقترحة لتحسين البنية",
            "post_workout" to "استشفاء ما بعد التمرين",
            "chicken_quinoa_title" to "طبق الدجاج الصحي الفاخر مع الكينوا",
            "chicken_quinoa_desc" to "كربوهيدرات نظيفة مخصصة للتعبئة وبروتين سريع الامتصاص مصمم خصيصاً لتغذية ألياف الكتف الجانبي وأعلى الصدر بعد مجهود التمرين.",
            "protein" to "البروتين",
            "carbs" to "الكربوهيدرات",
            "fats" to "الدهون",
            "camera_access_required" to "مطلوب إذن الوصول للكاميرا",
            "scan_desc" to "يستخدم سكولبت آي المسح الضوئي البصري ثلاثي الأبعاد لقياس حجم العضلات بدقة وحساب نسب العجز.",
            "grant_permission" to "منح إذن الكاميرا",
            "hud_instruction" to "ضع جسمك كاملاً داخل إطار التوجيه الأخضر واضغط مسح",
            "start_physique_scan" to "بدء مسح الجسم بالذكاء الاصطناعي ثلاثي الأبعاد",
            "scanning_in_progress" to "جاري مسح الجسم ثلاثي الأبعاد",
            "complete" to "مكتمل",
            "days_mon" to "الإثنين",
            "days_tue" to "الثلاثاء",
            "days_wed" to "الأربعاء",
            "days_thu" to "الخميس",
            "days_fri" to "الجمعة",
            "days_sat" to "السبت",
            "days_sun" to "الأحد"
        ),
        AppLanguage.EN to mapOf(
            "app_name" to "SculptAI",
            "tagline" to "Your Physique, Optimized",
            "bulk_phase" to "Bulk Phase (Day 25)",
            "cutting_phase" to "Cutting Phase (Day 25)",
            "dashboard" to "Dashboard",
            "analysis" to "3D Analysis",
            "workouts" to "Workouts",
            "nutrition" to "Nutrition",
            "scan_now" to "SCAN NOW (3D AI PHOTO)",
            "avatar_title" to "3D HEATMAP AVATAR",
            "avatar_desc" to "Drag to rotate avatar",
            "lagging_muscles_title" to "LAGGING MUSCLES DETECTED",
            "lagging_muscles_desc" to "Your lateral shoulders & upper chest volume are below target.",
            "delt_deficit" to "-15% Volume Lateral Delts",
            "chest_deficit" to "-10% Chest Upper",
            "quad_dev" to "+12% Developed Quads",
            "lat_dev" to "+5% Developed Lats",
            "tricep_deficit" to "-5% Triceps Long-Head",
            "biometrics_header" to "3D MUSCLE ANALYSIS",
            "biometrics_subtitle" to "Biometric volume measurements & target tracking",
            "drag_to_rotate" to "DRAG TO ROTATE 3D PHYSIQUE MODEL",
            "physique_goal" to "PHYSIQUE GOAL TUNING",
            "bulking_phase_btn" to "BULKING PHASE",
            "cutting_phase_btn" to "CUTTING PHASE",
            "isolated_stats_header" to "ISOLATED MUSCLE ANALYSIS STATS",
            "workout_integration" to "Workout Integration: ",
            "routine_label" to "Routine: ",
            "deficit_text" to "DEFICIT",
            "developed_text" to "DEVELOPED",
            "training_header" to "DYNAMIC TRAINING PLAN",
            "training_subtitle" to "Targeted deficit corrective workouts",
            "workout_focus" to "Workout Focus: ",
            "hide_form" to "HIDE FORM TRAINER",
            "show_form" to "SHOW 3D MOTION FORM PREVIEW",
            "live_motion" to "LIVE MOTION TRACKING",
            "elbow_angle" to "ELBOW ANGLE: ",
            "shoulder_range" to "SHOULDER RANGE: ",
            "knee_depth" to "KNEE DEPTH: ",
            "lat_contraction" to "LAT CONTRACTION: ",
            "nutrition_header" to "NUTRITIONAL STRATEGY",
            "nutrition_subtitle" to "Biometric fueled metabolic target counts",
            "metabolic_phase" to "CURRENT METABOLIC PHASE",
            "kcal_logged" to "KCAL LOGGED",
            "macro_wheel_title" to "LIVE MACRO TARGETS WHEEL",
            "macro_wheel_subtitle" to "Track intake progression against daily needs",
            "suggested_meal" to "SUGGESTED OPTIMIZATION MEAL",
            "post_workout" to "POST-WORKOUT RECOVERY",
            "chicken_quinoa_title" to "Gourmet Chicken & Quinoa Plate",
            "chicken_quinoa_desc" to "Clean carb-loading and fast-absorbing protein block formulated specifically to replenish muscle fibers in Lateral Delts and Upper Chest after push day strain.",
            "protein" to "Protein",
            "carbs" to "Carbs",
            "fats" to "Fats",
            "camera_access_required" to "CAMERA ACCESS REQUIRED",
            "scan_desc" to "SculptAI uses 3D visual photo scanning to measure muscle volumes and calculate precise physique deficits.",
            "grant_permission" to "GRANT CAMERA PERMISSION",
            "hud_instruction" to "ALIGN FULL BODY IN THE GREEN HUD FRAME AND TAP SCAN",
            "start_physique_scan" to "START 3D AI PHYSIQUE SCAN",
            "scanning_in_progress" to "3D SCANNING IN PROGRESS",
            "complete" to "COMPLETE",
            "days_mon" to "MON",
            "days_tue" to "TUE",
            "days_wed" to "WED",
            "days_thu" to "THU",
            "days_fri" to "FRI",
            "days_sat" to "SAT",
            "days_sun" to "SUN"
        )
    )

    fun getString(key: String, language: AppLanguage): String {
        return translations[language]?.get(key) ?: key
    }

    // Days translation list
    fun getDaysList(language: AppLanguage): List<String> {
        return listOf(
            getString("days_mon", language),
            getString("days_tue", language),
            getString("days_wed", language),
            getString("days_thu", language),
            getString("days_fri", language),
            getString("days_sat", language),
            getString("days_sun", language)
        )
    }

    // Muscle name translations
    fun getMuscleName(englishName: String, language: AppLanguage): String {
        if (language == AppLanguage.EN) return englishName
        return when (englishName) {
            "Lateral Deltoids" -> "العضلات الدالية الجانبية"
            "Upper Pectorals" -> "عضلات الصدر العلوية"
            "Triceps Long-Head" -> "الرأس الطويل للترايسبس"
            "Latissimus Dorsi" -> "العضلات المجنحة (اللاتس)"
            "Quadriceps" -> "العضلات الرباعية (الفخذ الأمامي)"
            else -> englishName
        }
    }

    // Exercises and focused days translation
    fun getExerciseName(englishName: String, language: AppLanguage): String {
        if (language == AppLanguage.EN) return englishName
        return when (englishName) {
            "Incline Dumbbell Press" -> "تجميع دمبل مائل لأعلى"
            "Lateral Dumbbell Raises" -> "رفرفة جانبي بالدمبل"
            "Overhead Cable Extensions" -> "تبادل ترايسبس حبل خلف الرأس"
            "Machine Pec Flyes" -> "فراشة صدر على الجهاز"
            "Wide-Grip Lat Pulldowns" -> "سحب لأسفل واسع للظهر"
            "Incline Dumbbell Rows" -> "منشار دمبل مائل"
            "Face Pulls" -> "سحب حبل للوجه خلفي"
            "Barbell Back Squats" -> "سكوات بالبار الخلفي"
            "Leg Extensions" -> "رفرفة أرجل أمامية"
            "Seated Calf Raises" -> "سمانة جالس على الجهاز"
            "Myofascial Foam Rolling" -> "استشفاء بالفوم رولر"
            "Dynamic Chest Stretch" -> "إطالات ديناميكية للصدر"
            "Incline Barbell Press" -> "بنش بار مائل لأعلى"
            "Arnold Press" -> "كتف أرنولد بالدمبل"
            "Weighted Chest Dips" -> "غطس متوازي بوزن"
            "Cable Lateral Raises" -> "رفرفة كتف جانبي كابل"
            "Skull Crushers" -> "ترايسبس بار زجزاج نائم"
            "Incline Bicep Curls" -> "بايسبس مائل دمبل"
            "Low-Intensity Steady State" -> "كارديو منخفض الشدة مستمر"
            "Elliptical Steady Burn" -> "كارديو الأبتيكال المستمر"
            "Treadmill Intervals (HIIT)" -> "جري متقطع عالي الشدة (HIIT)"
            "Goblet Squats (Tempo)" -> "سكوات غوبلت بالدمبل"
            "Dumbbell Walking Lunges" -> "طعن مشي بالدمبل"
            "Low Incline Flyes (Cables)" -> "رفرفة كابل مائل منخفض"
            "Machine Shoulder Press" -> "تجميع كتف جهاز"
            "Incline Dumbbell Press (High Reps)" -> "تجميع دمبل مائل تكرارات عالية"
            "Leaning Cable Lateral Raise" -> "رفرفة جانبي كابل مائل"
            "Tricep Overhead Rope Press" -> "ترايسبس حبل خلف الرأس"
            "Close Grip Underhand Pulldowns" -> "سحب لأسفل ضيق مقلوب"
            "Cable Seated Rows" -> "سحب كابل جالس واسع"
            "Dumbbell Lateral Raise (Giant Sets)" -> "رفرفة جانبي مجموعات عملاقة"
            "Bench Dips (Bodyweight)" -> "غطس ديسك بوزن الجسم"
            else -> englishName
        }
    }

    fun getExerciseFocus(focus: String, language: AppLanguage): String {
        if (language == AppLanguage.EN) return focus
        return when {
            focus.contains("Lateral Delts Deficit") -> "التركيز: عجز الأكتاف الجانبية (-١٥٪)"
            focus.contains("Upper Chest Deficit") -> "التركيز: عجز أعلى الصدر (-١٠٪)"
            focus.contains("Triceps Long-Head") -> "التركيز: عجز الرأس الطويل للتراي (-٥٪)"
            focus.contains("Lat Volume") -> "التركيز: حجم عضلات اللاتس (+٥٪)"
            focus.contains("Quads Volume") -> "التركيز: حجم عضلات الفخذ الأمامية (+١٢٪)"
            focus.contains("Upper Mid-Back") -> "التركيز: الجزء العلوي ومنتصف الظهر"
            focus.contains("Rear Deltoids") -> "التركيز: الأكتاف الخلفية"
            focus.contains("Quad Tear-Drop") -> "التركيز: عضلات الفخذ الأمامية التمزيقية"
            focus.contains("Soleus Stretch") -> "التركيز: إطالة عضلات السمانة"
            focus.contains("Total Body Circulation") -> "التركيز: دوران الدم بكامل الجسم"
            focus.contains("Shoulder Mobility") -> "التركيز: مرونة مفصل الكتف"
            focus.contains("Upper Chest Angle") -> "التركيز: زاوية عضلات الصدر العلوية"
            focus.contains("Front & Lateral Delts") -> "التركيز: الكتف الأمامي والجانبي"
            focus.contains("Lower Chest & Triceps") -> "التركيز: أسفل الصدر والترايسبس"
            focus.contains("Continuous Tension Lateral Delts") -> "التركيز: شد مستمر للكتف الجانبي"
            focus.contains("Triceps Long-Head Mass") -> "التركيز: كتلة الرأس الطويل للتراي"
            focus.contains("Long Head Peak") -> "التركيز: ذروة الرأس الطويل للباي"
            focus.contains("Aerobic Base") -> "التركيز: قاعدة اللياقة الهوائية"
            focus.contains("Deficit Core Sweep") -> "التركيز: مسح العجز الأساسي"
            focus.contains("Side Delt Shred") -> "التركيز: تقسيم الكتف الجانبي"
            focus.contains("Tricep Definition") -> "التركيز: تحديد وتفصيل التراي"
            focus.contains("Lower Lats & Biceps") -> "التركيز: أسفل اللاتس والبايسبس"
            focus.contains("Mid Back Detail") -> "التركيز: تفاصيل منتصف الظهر"
            focus.contains("Constant Quad Load") -> "التركيز: حمل مستمر على الفخذ"
            focus.contains("Posterior Conditioning") -> "التركيز: تهيئة السلسلة الخلفية"
            focus.contains("Caloric Burn") -> "التركيز: حرق السعرات الحرارية"
            focus.contains("Upper Chest Separation") -> "التركيز: عزل الصدر العلوي"
            focus.contains("Shoulder Roundness") -> "التركيز: تدوير وتكوير الكتف"
            focus.contains("Delt Separation") -> "التركيز: فصل عضلات الكتف"
            focus.contains("Tricep Burnout") -> "التركيز: حرق عضلات الترايسبس"
            focus.contains("Active Lipolysis") -> "التركيز: إذابة الدهون النشطة"
            else -> focus
        }
    }

    fun getExerciseInstructions(instr: String, language: AppLanguage): String {
        if (language == AppLanguage.EN) return instr
        return when {
            instr.contains("Set bench to 30-degree incline") -> "اضبط المقعد لزاوية ٣٠ درجة مائلة. أنزل الدمبل بحركة متحكم بها لأعلى الصدر، ثم ادفع للأعلى رأسياً مع ثبات الكتف."
            instr.contains("Slight torso lean forward. Raise arms") -> "انحنِ بجذعك للأمام قليلاً. ارفع ذراعيك بقوس واسع للخارج، مع قيادة الحركة بالمرفقين لاستهداف الكتف الجانبي. تجنب الأرجحة."
            instr.contains("Hold rope attachment overhead") -> "أمسك بالحبل خلف الرأس. حافظ على كوعك متجهاً للأمام مع ثباته، واضغط للخارج عند قمة الحركة لاستهداف الرأس الطويل للترايسبس."
            instr.contains("Keep elbows bent in a fixed position") -> "حافظ على ثبات انحناء الكوع. اسحب ذراعيك معاً للأمام، مع تركيز القوة بالكامل على جلب عظام الترقوة لبعضها لعصر الصدر."
            instr.contains("Grip pulldown bar wide") -> "أمسك بقبضة واسعة. اسحب البار لأسفل موجهاً بمرفقيك إلى الجزء العلوي من الصدر مع سحب لوحي الكتف للخلف للحصول على انقباض كامل للاتس."
            instr.contains("Lie face down on a 45-degree") -> "استلقِ ووجهك لأسفل على المقعد المائل ٤٥ درجة. اسحب الدمبل للأعلى باتجاه الوركين، مع عصر لوحي الكتف معاً بشدة."
            instr.contains("Pull rope toward nose") -> "اسحب الحبل باتجاه الأنف مع توجيه الكوعين للخارج. اعصر الكتف الخلفي بشدة عند قمة الحركة."
            instr.contains("Descend with hips back") -> "انزل بمؤخرتك للخلف ولأسفل. حافظ على صدرك مرفوعاً وركبتيك متوازيتين مع أصابع القدمين. ادفع للأعلى من خلال الكعب."
            instr.contains("Extend legs fully") -> "افرد رجليك بالكامل مع عصر عضلات الفخذ الأمامية لثانية كاملة عند قمة الحركة ثم انزل ببطء."
            instr.contains("Lower heels down fully") -> "أنزل كعبيك لأسفل تماماً لتشعر بإطالة عضلة السمانة، ثم اضغط عالياً على مشط القدم. اثبت لثانية."
            instr.contains("Roll out lateral delts") -> "استخدم الفوم رولر لتدليك الأكتاف الجانبية، الفخذ الأمامي، وأعلى الظهر. اقضِ ٩٠ ثانية في المناطق المشدودة مع التنفس ببطء."
            instr.contains("Hold a resistance band") -> "أمسك برباط المقاومة وقم بلفه ببطء فوق رأسك للخلف لإطالة عضلات الصدر وتثبيت مفصل الكتف."
            instr.contains("Controlled press. Bring bar down") -> "دفع متحكم به. أنزل البار حتى مسافة ٢ بوصة أسفل عظمة الترقوة، ثم ادفع للأعلى بقوة."
            instr.contains("Start with palms facing you") -> "ابدأ براحتيك مواجهتين لك. اضغط للأعلى مع تدوير المعصمين لكي تواجه راحتا اليدين للأمام عند القمة."
            instr.contains("Lean torso forward slightly. Dip down") -> "انحنِ بجذعك للأمام قليلاً. انزل لأسفل بمرونة وادفع للأعلى مع التركيز على انقباض الترايسبس والصدر."
            instr.contains("Set cable height to bottom") -> "اضبط الكابل للأسفل تماماً. ارفع يدك جانبياً، مع الحفاظ على حمل مستمر على الكتف الجانبي دون أرجحة الجسد."
            instr.contains("Lie on flat bench. Lower EZ bar") -> "استلقِ على بنش مسطح. أنزل البار باتجاه الجبهة عبر ثني المرفقين، ثم ادفع للأعلى مع تثبيت الكوع."
            instr.contains("Lie on incline bench, arms hanging") -> "استلقِ على المقعد المائل مع تدلي الذراعين. اعصر البايسبس للأعلى دون تحريك كوعك للأمام."
            instr.contains("Cardio session on treadmill") -> "كارديو على المشاية بميل ١٢٪ وسرعة ٣.٠ ميل في الساعة. حافظ على نبضات قلبك حول ١٣٠ نبضة في الدقيقة."
            instr.contains("Focused high volume. Squeeze upper") -> "تكرارات عالية بتركيز عالي. اعصر عضلات الصدر العلوية مع الثبات لثانيتين عند القمة."
            instr.contains("Lean away from cable machine") -> "انحنِ بعيداً عن جهاز الكابل. اسحب الكابل جانباً لارتفاع الكتف مع الحفاظ على الشد المستمر."
            instr.contains("Pull outward at the end") -> "اسحب الحبل للخارج عند قمة الحركة لتفصيل وتقسيم الرأس الطويل للتراي."
            instr.contains("Pull down towards bottom chest") -> "اسحب لأسفل باتجاه أسفل الصدر مع عصر عضلات اللاتس للأسفل باتجاه الخصر."
            instr.contains("Using V-bar. Pull back") -> "باستخدام قبضة V. اسحب للخلف باتجاه أسفل البطن، واثبت مع تدوير لوحي الكتف للخلف."
            instr.contains("Hold heavy dumbbell at chest") -> "أمسك دمبل ثقيل عند صدرك. انزل في ٣ ثوان، اثبت لثانية بالأسفل، ثم ادفع للأعلى بقوة."
            instr.contains("Step forward, lowering knee") -> "خطوة للأمام مع إنزال الركبة الخلفية حتى مسافة ١ بوصة من الأرض، ثم ادفع للأعلى بالرجل الأمامية."
            instr.contains("Sprint 30 seconds at 10 mph") -> "اجرِ بأقصى سرعة لـ ٣٠ ثانية بسرعة ١٠ ميل/ساعة، ثم امشِ لـ ٦٠ ثانية بسرعة ٣ ميل/ساعة. كرر."
            instr.contains("Cables pull inward and up") -> "اسحب الكابل للداخل ولأعلى. حافظ على صدرك مرفوعاً وركز تماماً على انقباض ألياف الصدر."
            instr.contains("Press vertically, focusing effort") -> "اضغط رأسياً مع توجيه الحمل بالكامل للكتف الجانبي والعلوي لتجنب سيطرة الترايسبس."
            instr.contains("Perform lateral raises, drop") -> "قم بأداء الرفرفة الجانبية، ثم قلل الوزن مباشرة وقم بأداء ١٠ تكرارات إضافية بدون راحة."
            instr.contains("Keep back close to bench") -> "حافظ على قرب ظهرك من البنش. انزل بعمق وادفع للأعلى بقوة حتى فرد الذراعين."
            instr.contains("Steady fat-burning pace on Elliptical") -> "وتيرة معتدلة لحرق الدهون على جهاز الأبتيكال. حافظ على نبضات القلب حول ١٢٥ نبضة في الدقيقة."
            else -> instr
        }
    }

    fun getWorkoutTitle(title: String, language: AppLanguage): String {
        if (language == AppLanguage.EN) return title
        return when {
            title.contains("Monday") -> "الإثنين - يوم الدفع"
            title.contains("Tuesday") -> "الثلاثاء - يوم السحب"
            title.contains("Wednesday") -> "الأربعاء - يوم الأرجل"
            title.contains("Thursday") -> "الخميس - راحة واستشفاء"
            title.contains("Friday") -> "الجمعة - تركيز الجزء العلوي"
            title.contains("Saturday") -> "السبت - ضخ الأذرع والأكتاف"
            title.contains("Sunday") -> "الأحد - كارديو وراحة"
            else -> title
        }
    }

    fun getWorkoutFocusGeneral(focus: String, language: AppLanguage): String {
        if (language == AppLanguage.EN) return focus
        return when (focus) {
            "Upper Chest & Lateral Angles" -> "أعلى الصدر والزوايا الجانبية للأكتاف"
            "Lat Width & Back Thickness" -> "عرض عضلات الظهر وسمك العضلات"
            "Quad Sweep & Deep Depth" -> "تكوير الفخذ الأمامي والعمق الكامل"
            "Active Recovery & Mobility" -> "الاستشفاء النشط ومرونة المفاصل"
            "Pectoral & Deltoid Deficit Sweeps" -> "تحسين عجز عضلات الصدر والأكتاف"
            "Maximum Density Side-Delts" -> "أقصى كثافة عضلية للأكتاف الجانبية"
            "Hypertrophic Recovery" -> "الاستشفاء وتضخيم الألياف"
            "Sculpting Chest & Lateral Delts" -> "نحت الصدر والأكتاف الجانبية"
            "Lat Striations & Core" -> "تفاصيل اللاتس وعضلات البطن"
            "Caloric Expenditure Leg Day" -> "يوم الأرجل لزيادة حرق السعرات"
            "Fat Oxidation" -> "أكسدة وحرق الدهون"
            "Upper Pec & Shoulder Conditioning" -> "تهيئة أعلى الصدر والكتف"
            "Arm Striations & Side Delts" -> "تحديد الأذرع والأكتاف الجانبية"
            "Steady Cardio" -> "كارديو ثابت الشدة مستمر"
            "Active Recovery Recovery" -> "استشفاء نشط واستعادة الحيوية"
            else -> focus
        }
    }

    fun getStatusMessage(msg: String, language: AppLanguage): String {
        if (language == AppLanguage.EN) return msg
        return when (msg) {
            "Initializing Camera & 3D Sensor..." -> "جاري تهيئة الكاميرا ومستشعر الأبعاد ثلاثي الأبعاد..."
            "Position your full body in the frame..." -> "يرجى وضع جسمك كاملاً داخل الإطار المعين..."
            "Capturing Front Pose [Keep Still]..." -> "جاري التقاط الوضعية الأمامية [يرجى الثبات]..."
            "Capturing Lateral Side Angle..." -> "جاري التقاط زاوية الميل الجانبية..."
            "Analyzing Volume Mesh against Normalized Model..." -> "جاري تحليل الهيكل العضلي مقابل النموذج القياسي..."
            "Generating 3D Heatmap Deficit Report..." -> "جاري حساب وإنشاء تقرير العجز الحراري العضلي..."
            "Scan Completed! 3D Heatmap Generated." -> "اكتمل المسح بنجاح! تم توليد المجسم ثلاثي الأبعاد."
            else -> msg
        }
    }
}
