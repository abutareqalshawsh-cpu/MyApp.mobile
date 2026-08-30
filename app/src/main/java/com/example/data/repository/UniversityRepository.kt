package com.example.data.repository

import com.example.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class UniversityRepository {

    val studentUser = UserProfile(
        studentId = "202310452",
        fullNameAr = "زياد راجح أحمد علي الشاوش",
        fullNameEn = "Ziyad Rajeh Al-Shawsh",
        collegeAr = "كلية الهندسة وعلوم الحاسوب",
        majorAr = "الحوسبة وتقنية المعلومات (IT)",
        academicLevel = "المستوى الرابع",
        currentSemester = "الفصل الأول 2026 - 2027",
        gpa = 3.88,
        attendanceRate = 94,
        completedCredits = 118,
        totalRequiredCredits = 136,
        email = "z.alshawsh@alnasser.edu.ye",
        phone = "+967 771 234 567",
        role = UserRole.STUDENT
    )

    val staffUser = UserProfile(
        studentId = "STAFF-9021",
        fullNameAr = "أ.م.د. محمد ناصر الخولاني",
        fullNameEn = "Dr. Mohammed Al-Khowlani",
        collegeAr = "كلية الهندسة وعلوم الحاسوب",
        majorAr = "رئاسة قسم الحوسبة وتقنية المعلومات",
        academicLevel = "أستاذ مشارك",
        currentSemester = "العام الجامعي 2026 - 2027",
        gpa = 4.0,
        attendanceRate = 100,
        completedCredits = 0,
        totalRequiredCredits = 0,
        email = "m.alkhowlani@alnasser.edu.ye",
        phone = "+967 770 987 654",
        role = UserRole.STAFF
    )

    val adminUser = UserProfile(
        studentId = "ADM-001",
        fullNameAr = "إدارة النظام المركزي - جامعة الناصر",
        fullNameEn = "Central System Administrator",
        collegeAr = "رئاسة الجامعة",
        majorAr = "مركز تقنية المعلومات",
        academicLevel = "مدير المنصة",
        currentSemester = "2026 - 2027",
        gpa = 4.0,
        attendanceRate = 100,
        completedCredits = 0,
        totalRequiredCredits = 0,
        email = "admin.portal@alnasser.edu.ye",
        phone = "+967 1 500 000",
        role = UserRole.ADMIN
    )

    private val _currentUser = MutableStateFlow(studentUser)
    val currentUser: StateFlow<UserProfile> = _currentUser.asStateFlow()

    fun switchUserRole(role: UserRole) {
        _currentUser.value = when (role) {
            UserRole.STUDENT -> studentUser
            UserRole.STAFF -> staffUser
            UserRole.ADMIN -> adminUser
        }
    }

    val coursesList = listOf(
        CourseItem(
            code = "IT490",
            titleAr = "مشروع التخرج 1 (المساعد الجامعي الذكي)",
            titleEn = "Graduation Project I",
            instructorAr = "أ.م.د. محمد الخولاني & د. قيس النزيلي",
            credits = 3,
            scheduleSummary = "الأحد والثلاثاء | 10:00 - 12:00",
            room = "معمل مشاريع التخرج - مبنى C",
            attendancePercentage = 98,
            currentGradeLetter = "A+",
            currentGradeNumeric = 96.0,
            progressPercentage = 85,
            categoryAr = "متطلب تخصص إجباري",
            descriptionAr = "تطوير نظام المساعد الجامعي الذكي لجامعة الناصر وفق أحدث معايير تصميم النظم وتطبيقات الهواتف الذكية مع الذكاء الاصطناعي.",
            materials = listOf(
                CourseMaterial("m1", "وثيقة المتطلبات والمخططات الفنية (SRS)", "PDF", "4.2 MB", "2026-08-15"),
                CourseMaterial("m2", "دليل تصميم الواجهات Glassmorphism UI", "PDF", "8.1 MB", "2026-08-20"),
                CourseMaterial("m3", "خطة المناقشة المرحلية لمشاريع التخرج", "Slide", "2.5 MB", "2026-08-28")
            ),
            assignments = listOf(
                CourseAssignment("a1", "تسليم مخططات الـ UML و DFD", "2026-09-05", 20, true, "20/20"),
                CourseAssignment("a2", "النموذج الأولي للواجهات التفاعلية", "2026-09-20", 25, false)
            )
        ),
        CourseItem(
            code = "CS401",
            titleAr = "هندسة البرمجيات المتقدمة",
            titleEn = "Advanced Software Engineering",
            instructorAr = "د. قيس علي النزيلي",
            credits = 3,
            scheduleSummary = "السبت والاثنين | 08:00 - 10:00",
            room = "قاعة الخوارزمي - الطابق الثاني",
            attendancePercentage = 95,
            currentGradeLetter = "A",
            currentGradeNumeric = 92.0,
            progressPercentage = 75,
            categoryAr = "متطلب تخصص إجباري",
            descriptionAr = "دراسة منهجيات التطوير الرشيق (Agile & Scrum)، الأنماط المعمارية للبرمجيات، وضمان الجودة والاختبارات.",
            materials = listOf(
                CourseMaterial("m4", "المحاضرة 1: Microservices Architecture", "PDF", "3.4 MB", "2026-08-10"),
                CourseMaterial("m5", "المحاضرة 2: Design Patterns in Kotlin", "PDF", "5.1 MB", "2026-08-18")
            ),
            assignments = listOf(
                CourseAssignment("a3", "تحليل نظام دراسة حالة بنكي", "2026-09-12", 15, true, "14/15")
            )
        ),
        CourseItem(
            code = "IT412",
            titleAr = "أمن النظم والمعلومات",
            titleEn = "Information & System Security",
            instructorAr = "د. عبدالحكيم الشميري",
            credits = 3,
            scheduleSummary = "السبت والأربعاء | 10:00 - 12:00",
            room = "معمل أمن المعلومات 2",
            attendancePercentage = 92,
            currentGradeLetter = "A-",
            currentGradeNumeric = 89.0,
            progressPercentage = 70,
            categoryAr = "متطلب تخصص إجباري",
            descriptionAr = "مبادئ التشفير، المصادقة الآمنة، حماية قواعد البيانات وتطبيقات الهاتف من الثغرات الأمنية الشائعة.",
            materials = listOf(
                CourseMaterial("m6", "تطبيقات التشفير غير المتناظر RSA & AES", "PDF", "4.8 MB", "2026-08-12")
            ),
            assignments = listOf(
                CourseAssignment("a4", "اختبار اختراق تطبيقي لمعمل رقم 3", "2026-09-18", 20, false)
            )
        ),
        CourseItem(
            code = "IT420",
            titleAr = "الحوسبة السحابية",
            titleEn = "Cloud Computing Architecture",
            instructorAr = "أ.د. عصام المجاهد",
            credits = 3,
            scheduleSummary = "الاثنين والأربعاء | 12:00 - 02:00",
            room = "قاعة الرازي - الطابق الثالث",
            attendancePercentage = 90,
            currentGradeLetter = "B+",
            currentGradeNumeric = 87.0,
            progressPercentage = 65,
            categoryAr = "متطلب تخصص اختياري",
            descriptionAr = "نظرة متعمقة في البنى السحابية AWS و Google Cloud و Kubernetes وتقنيات الحاويات Docker.",
            materials = listOf(
                CourseMaterial("m7", "مقدمة في الحاويات ونشر الخدمات", "PDF", "6.2 MB", "2026-08-14")
            ),
            assignments = listOf(
                CourseAssignment("a5", "نشر تطبيق REST API على السحابة", "2026-09-25", 20, false)
            )
        ),
        CourseItem(
            code = "CS380",
            titleAr = "إدارة وتوزيع قواعد البيانات",
            titleEn = "Distributed Database Systems",
            instructorAr = "د. منير الصبري",
            credits = 3,
            scheduleSummary = "الأحد والخميس | 08:00 - 10:00",
            room = "معمل قواعد البيانات 1",
            attendancePercentage = 96,
            currentGradeLetter = "A",
            currentGradeNumeric = 94.0,
            progressPercentage = 80,
            categoryAr = "متطلب كلية",
            descriptionAr = "تجزئة البيانات، النسخ المتماثل، معاملات ACID في النظم الموزعة ونظم NoSQL الحديثة.",
            materials = listOf(
                CourseMaterial("m8", "الاستعلامات المتقدمة وتحسين الأداء", "PDF", "3.9 MB", "2026-08-16")
            ),
            assignments = listOf(
                CourseAssignment("a6", "تصميم قاعدة بيانات موزعة لجامعة", "2026-09-14", 15, true, "15/15")
            )
        )
    )

    val todaySchedule = listOf(
        ScheduleLecture(
            id = "lec-1",
            courseCode = "IT490",
            courseNameAr = "مشروع التخرج 1 (المساعد الذكي)",
            instructorAr = "أ.م.د. محمد الخولاني",
            roomAr = "معمل تخرج IT (مبنى C - دور 3)",
            dayOfWeekAr = "الأحد",
            startTime = "10:00 ص",
            endTime = "12:00 م",
            status = LectureStatus.LIVE_NOW
        ),
        ScheduleLecture(
            id = "lec-2",
            courseCode = "CS401",
            courseNameAr = "هندسة البرمجيات المتقدمة",
            instructorAr = "د. قيس النزيلي",
            roomAr = "قاعة الخوارزمي (مبنى A)",
            dayOfWeekAr = "الأحد",
            startTime = "12:30 م",
            endTime = "02:30 م",
            status = LectureStatus.UPCOMING
        ),
        ScheduleLecture(
            id = "lec-3",
            courseCode = "CS380",
            courseNameAr = "إدارة قواعد البيانات المتقدمة",
            instructorAr = "د. منير الصبري",
            roomAr = "معمل 1 (مبنى B)",
            dayOfWeekAr = "الأحد",
            startTime = "08:00 ص",
            endTime = "10:00 ص",
            status = LectureStatus.COMPLETED
        )
    )

    val weeklySchedule = mapOf(
        "السبت" to listOf(
            ScheduleLecture("w1", "CS401", "هندسة البرمجيات المتقدمة", "د. قيس النزيلي", "قاعة الخوارزمي", "السبت", "08:00 ص", "10:00 ص"),
            ScheduleLecture("w2", "IT412", "أمن النظم والمعلومات", "د. عبدالحكيم الشميري", "معمل أمن 2", "السبت", "10:00 ص", "12:00 م")
        ),
        "الأحد" to listOf(
            ScheduleLecture("w3", "CS380", "إدارة وتوزيع قواعد البيانات", "د. منير الصبري", "معمل 1", "الأحد", "08:00 ص", "10:00 ص"),
            ScheduleLecture("w4", "IT490", "مشروع التخرج 1", "أ.م.د. محمد الخولاني", "معمل التخرج", "الأحد", "10:00 ص", "12:00 م"),
            ScheduleLecture("w5", "CS401", "هندسة البرمجيات (مناقشة)", "د. قيس النزيلي", "قاعة الخوارزمي", "الأحد", "12:30 م", "02:30 م")
        ),
        "الاثنين" to listOf(
            ScheduleLecture("w6", "CS401", "هندسة البرمجيات المتقدمة", "د. قيس النزيلي", "قاعة الخوارزمي", "الاثنين", "08:00 ص", "10:00 ص"),
            ScheduleLecture("w7", "IT420", "الحوسبة السحابية", "أ.د. عصام المجاهد", "قاعة الرازي", "الاثنين", "12:00 م", "02:00 م")
        ),
        "الثلاثاء" to listOf(
            ScheduleLecture("w8", "IT490", "مشروع التخرج 1 (متابعة وإشراف)", "أ.م.د. محمد الخولاني", "معمل التخرج", "الثلاثاء", "10:00 ص", "12:00 م")
        ),
        "الأربعاء" to listOf(
            ScheduleLecture("w9", "IT412", "أمن النظم والمعلومات", "د. عبدالحكيم الشميري", "معمل أمن 2", "الأربعاء", "10:00 ص", "12:00 م"),
            ScheduleLecture("w10", "IT420", "الحوسبة السحابية (عملي)", "أ.د. عصام المجاهد", "قاعة الرازي", "الأربعاء", "12:00 م", "02:00 م")
        ),
        "الخميس" to listOf(
            ScheduleLecture("w11", "CS380", "إدارة قواعد البيانات (تطبيقات عملية)", "د. منير الصبري", "معمل 1", "الخميس", "08:00 ص", "10:00 ص")
        )
    )

    val semesterGrades = listOf(
        SemesterGrade("IT490", "مشروع التخرج 1", 3, 20.0, 20.0, 56.0, 96.0, "A+", 4.0),
        SemesterGrade("CS401", "هندسة البرمجيات المتقدمة", 3, 18.0, 19.0, 55.0, 92.0, "A", 3.9),
        SemesterGrade("CS380", "إدارة وتوزيع قواعد البيانات", 3, 19.0, 19.0, 56.0, 94.0, "A", 3.95),
        SemesterGrade("IT412", "أمن النظم والمعلومات", 3, 17.5, 18.5, 53.0, 89.0, "A-", 3.75),
        SemesterGrade("IT420", "الحوسبة السحابية", 3, 16.5, 18.0, 52.5, 87.0, "B+", 3.5)
    )

    private val _requestsList = MutableStateFlow(
        listOf(
            AdminRequestItem(
                id = "REQ-2026-081",
                studentId = "202310452",
                studentName = "زياد راجح أحمد علي الشاوش",
                type = RequestType.GRIEVANCE,
                title = "تظلم على نتيجة الاختبار الفصلي - مادة أمن النظم",
                description = "أرجو التكرم بإعادة تدقيق ورقة إجابة السؤال الثالث الخاص بخوارزمية التشفير RSA حيث تم إغفال نصف الدرجة المخصصة للمعادلة الرياضية.",
                submissionDate = "2026-08-25",
                status = RequestStatus.IN_PROGRESS,
                staffNote = "تم تحويل الطلب إلى أستاذ المادة د. عبدالحكيم الشميري للمراجعة.",
                attachedFileName = "exam_answer_sheet.pdf"
            ),
            AdminRequestItem(
                id = "REQ-2026-042",
                studentId = "202310452",
                studentName = "زياد راجح أحمد علي الشاوش",
                type = RequestType.INSTALLMENT,
                title = "طلب تقسيط الرسوم الدراسية للفصل الأول",
                description = "أطلب الموافقة على سداد القسط الثاني من الرسوم بعد منتصف الفصل بتاريخ 2026-10-15 بدلاً من الموعد المحدد نظراً لظروف التحويل البنكي.",
                submissionDate = "2026-08-10",
                status = RequestStatus.APPROVED,
                staffNote = "تمت الموافقة من قبل الإدارة المالية وقسم الحسابات. يرجى مراجعة الصندوق في الموعد المعتمد.",
                attachedFileName = "bank_transfer_receipt.jpg"
            ),
            AdminRequestItem(
                id = "REQ-2026-015",
                studentId = "202310452",
                studentName = "زياد راجح أحمد علي الشاوش",
                type = RequestType.DOCUMENT,
                title = "طلب إفادة قيد وسجل أكاديمي رسمي مصدق",
                description = "يرجى استخراج كشف درجات أكاديمي مصدق موجه إلى وزارة التربية والتعليم والبحث العلمي لتقديمه لمنحة التدريب المهني.",
                submissionDate = "2026-08-02",
                status = RequestStatus.APPROVED,
                staffNote = "الوثيقة جاهزة للاستلام من مكتب شؤون الطلاب (نافذة 4).",
                attachedFileName = null
            )
        )
    )
    val requestsList: StateFlow<List<AdminRequestItem>> = _requestsList.asStateFlow()

    fun submitNewRequest(type: RequestType, title: String, description: String, attachedFile: String? = null) {
        val newReq = AdminRequestItem(
            id = "REQ-2026-${(100..999).random()}",
            studentId = _currentUser.value.studentId,
            studentName = _currentUser.value.fullNameAr,
            type = type,
            title = title,
            description = description,
            submissionDate = "2026-08-30",
            status = RequestStatus.PENDING,
            staffNote = "تم تسجيل طلبكم بنجاح وهو قيد الفحص الأولي.",
            attachedFileName = attachedFile
        )
        _requestsList.value = listOf(newReq) + _requestsList.value
    }

    fun updateRequestStatus(reqId: String, newStatus: RequestStatus, note: String) {
        _requestsList.value = _requestsList.value.map { item ->
            if (item.id == reqId) {
                item.copy(status = newStatus, staffNote = note)
            } else {
                item
            }
        }
    }

    val specializations = listOf(
        SpecializationInfo(
            id = "spec-it",
            nameAr = "الحوسبة وتقنية المعلومات (IT)",
            nameEn = "Information Technology",
            collegeAr = "كلية الهندسة وعلوم الحاسوب",
            minHighSchoolRate = 75.0,
            annualTuitionUSD = 1200.0,
            annualTuitionYER = 650000.0,
            registrationFeeYER = 25000.0,
            studyYears = 4,
            totalCredits = 136,
            requiredDocuments = listOf(
                "أصل شهادة الثانوية العامة مع نسختين معمدتين",
                "صورة من البطاقة الشخصية أو جواز السفر",
                "عدد 6 صور شخصية خلفية بيضاء (4×6)",
                "سند سداد رسوم التسجيل وفتح الملف"
            ),
            overviewAr = "برنامج أكاديمي متميز يركز على بنية الحوسبة الحديثة، تطوير البرمجيات والأنظمة الذكية، البنى السحابية، وإدارة الشبكات وقواعد البيانات.",
            careerOpportunities = listOf("مهندس برمجيات ونظم", "مسؤول بنية تحتية سحابية", "مطور تطبيقات الهاتف والويب", "مدير نظم معلومات مؤسسية")
        ),
        SpecializationInfo(
            id = "spec-cyber",
            nameAr = "الأمن السيبراني والتحري الرقمي",
            nameEn = "Cybersecurity & Digital Forensics",
            collegeAr = "كلية الهندسة وعلوم الحاسوب",
            minHighSchoolRate = 78.0,
            annualTuitionUSD = 1350.0,
            annualTuitionYER = 720000.0,
            registrationFeeYER = 25000.0,
            studyYears = 4,
            totalCredits = 138,
            requiredDocuments = listOf(
                "أصل شهادة الثانوية العامة (علمي)",
                "إثبات الهوية الشخصية",
                "6 صور شخصية حديثة",
                "استمارة التسجيل الإلكترونية"
            ),
            overviewAr = "يهدف البرنامج إلى تأهيل كوادر متخصصة في حماية الفضاء السيبراني، تحليل الثغرات، والتحقيق في الجرائم الإلكترونية وتأمين البنى الحيوية.",
            careerOpportunities = listOf("محلل أمن معلومات (SOC Analyst)", "مختبر اختراق أخلاقي", "خبير تحري جنائي رقمي", "استشاري حوكمة وأمن سحابي")
        ),
        SpecializationInfo(
            id = "spec-ai",
            nameAr = "الذكاء الاصطناعي وعلم البيانات",
            nameEn = "Artificial Intelligence & Data Science",
            collegeAr = "كلية الهندسة وعلوم الحاسوب",
            minHighSchoolRate = 80.0,
            annualTuitionUSD = 1400.0,
            annualTuitionYER = 750000.0,
            registrationFeeYER = 25000.0,
            studyYears = 4,
            totalCredits = 140,
            requiredDocuments = listOf(
                "أصل شهادة الثانوية العامة (علمي)",
                "نسخة الهوية الوطنية",
                "6 صور شخصية ملونة"
            ),
            overviewAr = "إعداد مهندسين رواد في مجالات تعلم الآلة، معالجة اللغات الطبيعية، الرؤية الحاسوبية، وتحليل البيانات الضخمة لاتخاذ القرارات الذكية.",
            careerOpportunities = listOf("مهندس ذكاء اصطناعي (AI Engineer)", "عالم بيانات (Data Scientist)", "مطور نماذج التعلم العميق", "مهندس نظم أتمتة ذكية")
        ),
        SpecializationInfo(
            id = "spec-pharmacy",
            nameAr = "دكتور صيدلة (Pharm.D)",
            nameEn = "Doctor of Pharmacy",
            collegeAr = "كلية العلوم الطبية",
            minHighSchoolRate = 85.0,
            annualTuitionUSD = 2200.0,
            annualTuitionYER = 1200000.0,
            registrationFeeYER = 30000.0,
            studyYears = 5,
            totalCredits = 175,
            requiredDocuments = listOf(
                "شهادة الثانوية العامة (علمي) بمعدل لا يقل عن 85%",
                "الفحص الطبي المعتمد",
                "نسخة من البطاقة أو الجواز",
                "6 صور شخصية"
            ),
            overviewAr = "برنامج إكلينيكي رائد لتأهيل صيادلة ممارسين في الرعاية الصحية السريرية وتصنيع الدواء ومراقبة الجودة.",
            careerOpportunities = listOf("صيدلي سريري في المستشفيات", "أخصائي رقابة دوائية", "مدير مصانع أدوية ومختبرات", "صيدلي مجتمع وباحث إكلينيكي")
        ),
        SpecializationInfo(
            id = "spec-dentistry",
            nameAr = "طب وجراحة الفم والأسنان",
            nameEn = "Dentistry & Oral Surgery",
            collegeAr = "كلية العلوم الطبية",
            minHighSchoolRate = 88.0,
            annualTuitionUSD = 2800.0,
            annualTuitionYER = 1500000.0,
            registrationFeeYER = 35000.0,
            studyYears = 5,
            totalCredits = 185,
            requiredDocuments = listOf(
                "أصل الثانوية العامة (علمي) بمعدل 88% فما فوق",
                "تقرير اللياقة الطبية",
                "صورة الهوية الوطنية"
            ),
            overviewAr = "تأهيل أطباء أسنان متميزين بالمهارات الجراحية والوقائية والتعويضية باستخدام أحدث العيادات والمعدات السريرية.",
            careerOpportunities = listOf("طبيب أسنان عام", "أخصائي جراحة الفم والوجه والفكين", "أخصائي تقويم وزراعة الأسنان")
        ),
        SpecializationInfo(
            id = "spec-business",
            nameAr = "المحاسبة ونظم المعلومات الإدارية",
            nameEn = "Accounting & MIS",
            collegeAr = "كلية العلوم الإدارية والمالية",
            minHighSchoolRate = 65.0,
            annualTuitionUSD = 900.0,
            annualTuitionYER = 480000.0,
            registrationFeeYER = 20000.0,
            studyYears = 4,
            totalCredits = 130,
            requiredDocuments = listOf(
                "أصل شهادة الثانوية العامة (علمي أو أدبي)",
                "صورة الهوية",
                "4 صور شخصية"
            ),
            overviewAr = "الجمع بين المفاهيم المحاسبية والمالية المتقدمة واستخدام الأنظمة الرقمية ERP لتحليل البيانات وتخطيط الموارد المؤسسية.",
            careerOpportunities = listOf("محاسب قانوني ومراجع حسابات", "محلل نظم مالية وإدارية", "مدير مالي ومستشار ضريبي")
        )
    )

    val campusFacilities = listOf(
        CampusFacilityItem(
            id = "fac-1",
            nameAr = "المكتبة المركزية وقاعة المطالعة الإلكترونية",
            categoryAr = "مرافق أكاديمية وثقافية",
            buildingAr = "المبنى الرئيسي (A)",
            floorAr = "الطابق الأرضي + الميزانين",
            roomNumber = "A-102",
            workingHoursAr = "السبت – الخميس: 8:00 ص – 4:00 م",
            phoneExt = "1104",
            descriptionAr = "تضم آلاف المراجع العلمية، الدوريات المحكمة، وقاعة بحث إلكتروني مزودة بأحدث الحواسيب والاتصال المباشر بقواعد البيانات العالمية مثل IEEE و ScienceDirect.",
            primaryServices = listOf("استعارة الكتب والمراجع الورقية", "الوصول للمكتبة الرقمية وقواعد البيانات", "غرف دراسة جماعية هادئة", "خدمات الطباعة والتصوير الأكاديمي")
        ),
        CampusFacilityItem(
            id = "fac-2",
            nameAr = "عمادة القبول والتسجيل وشؤون الطلاب",
            categoryAr = "شؤون إدارية وخدمات الطلاب",
            buildingAr = "مبنى الخدمات الطلابية (B)",
            floorAr = "الطابق الأول",
            roomNumber = "B-201",
            workingHoursAr = "السبت – الأربعاء: 8:30 ص – 3:30 م",
            phoneExt = "1201",
            descriptionAr = "الجهة المسؤولة عن تسجيل الطلاب الجدد، إصدار البطاقات الجامعية، كشوف الدرجات، إفادات القيد، ومعادلة المواد.",
            primaryServices = listOf("استكمال ملفات القبول والتسجيل", "إصدار البطاقة الجامعية الذكية", "استخراج إفادات القيد وكشوف الدرجات", "تنسيق التحويل وتعديل التخصص")
        ),
        CampusFacilityItem(
            id = "fac-3",
            nameAr = "رئاسة قسم الحوسبة وتقنية المعلومات",
            categoryAr = "إدارة أكاديمية",
            buildingAr = "مبنى كلية الهندسة (C)",
            floorAr = "الطابق الثاني",
            roomNumber = "C-205",
            workingHoursAr = "السبت – الخميس: 8:00 ص – 2:30 م",
            phoneExt = "1305",
            descriptionAr = "مكتب رئيس القسم (أ.م.د. محمد الخولاني) والمرشدين الأكاديميين لمتابعة الخطط الدراسية، مشاريع التخرج، والجداول الأكاديمية.",
            primaryServices = listOf("الإرشاد الأكاديمي والخطط الدراسية", "متابعة مشاريع التخرج والتدريب الميداني", "البت في طلبات التظلم الأكاديمي", "اعتماد الساعات المعتمدة")
        ),
        CampusFacilityItem(
            id = "fac-4",
            nameAr = "الإدارة المالية والصندوق المركزي",
            categoryAr = "الشؤون المالية",
            buildingAr = "المبنى الرئيسي (A)",
            floorAr = "الطابق الأول",
            roomNumber = "A-110",
            workingHoursAr = "السبت – الخميس: 8:30 ص – 3:00 م",
            phoneExt = "1115",
            descriptionAr = "متابعة الرسوم الدراسية، تسليم سندات القبض، دراسة طلبات التقسيط، وتطبيق الخصومات والمنح الأكاديمية للمتفوقين.",
            primaryServices = listOf("سداد الأقساط والرسوم الجامعية", "تقديم ومعالجة طلبات التقسيط", "تفعيل خصومات التفوق والأخوة", "استخراج براءة الذمة المالية")
        ),
        CampusFacilityItem(
            id = "fac-5",
            nameAr = "مجمع المعامل المركزية ومختبرات الذكاء الاصطناعي",
            categoryAr = "مختبرات تطبيقية",
            buildingAr = "مبنى الهندسة والتكنولوجيا (C)",
            floorAr = "الطوابق: الثاني والثالث",
            roomNumber = "C-301 إلى C-308",
            workingHoursAr = "السبت – الخميس: 8:00 ص – 5:00 م",
            phoneExt = "1350",
            descriptionAr = "معامل مجهزة بأحدث محطات العمل، خوادم GPU لتدريب نماذج الذكاء الاصطناعي، ومختبرات أمن سيبراني وشبكات Cisco متقدمة.",
            primaryServices = listOf("التطبيق العملي لمقررات البرمجة والذكاء الاصطناعي", "معمل مشاريع التخرج والابتكار", "اختبارات الشهادات المهنية الدولية", "بيئة المحاكاة السحابية والشبكية")
        )
    )

    val announcements = listOf(
        AnnouncementItem(
            id = "ann-1",
            titleAr = "بدء التسجيل الإلكتروني واستقبال طلبات الالتحاق للعام الجامعي 2026-2027",
            categoryAr = "القبول والتسجيل",
            dateAr = "28 أغسطس 2026",
            summaryAr = "تعلن جامعة الناصر عن فتح باب القبول والتسجيل في مختلف كليات وأقسام الجامعة مع خصومات خاصة للمتفوقين.",
            fullTextAr = "تعلن نيابة شؤون الطلاب بجامعة الناصر عن فتح باب القبول والتسجيل للعام الجامعي 2026-2027 في كليات: الهندسة وعلوم الحاسوب، العلوم الطبية، والعلوم الإدارية والمالية. يتم التقديم عبر البوابة الإلكترونية أو بزيارة مقر الجامعة مصطحبين الوثائق المطلوبة.",
            isUrgent = true
        ),
        AnnouncementItem(
            id = "ann-2",
            titleAr = "جدول مناقشات المشاريع المرحلية لقسم الحوسبة وتقنية المعلومات",
            categoryAr = "أكاديمي",
            dateAr = "26 أغسطس 2026",
            summaryAr = "تقرر بدء الجلسات التقييمية لمشاريع التخرج للفصل الدراسي الأول في الفترة من 15 إلى 20 سبتمبر القادم.",
            fullTextAr = "تهيب رئاسة قسم الحوسبة وتقنية المعلومات بجميع طلبة المستوى الرابع تقديم النماذج الأولية للمشاريع وتجهيز العروض التقديمية في المواعيد المحددة.",
            isUrgent = false
        ),
        AnnouncementItem(
            id = "ann-3",
            titleAr = "إطلاق النسخة الحديثة لمنصة المساعد الجامعي الذكي لجامعة الناصر",
            categoryAr = "التحول الرقمي",
            dateAr = "20 أغسطس 2026",
            summaryAr = "تدشين تطبيق الهاتف الذكي الجديد لخدمة طلاب الجامعة وتسهيل المعاملات الإدارية والأكاديمية.",
            fullTextAr = "ضمن رؤية الجامعة في تعزيز التحول الرقمي وتطبيق مخرجات مشروع التخرج الطلابي المتميز، تم إطلاق المنصة الموحدة لتشمل التظلمات، حاسبة الرسوم، المساعد الذكي، ودليل المرافق.",
            isUrgent = false
        )
    )

    private val _notifications = MutableStateFlow(
        listOf(
            NotificationModel(
                id = "n-1",
                titleAr = "تحديث على طلب التظلم (REQ-2026-081)",
                messageAr = "تم تحويل طلبك لمدرس المادة للمراجعة الفنية وجارِ رصد الدرجات المعدلة.",
                timeAgoAr = "منذ ساعة",
                type = NotificationType.ADMINISTRATIVE,
                isRead = false
            ),
            NotificationModel(
                id = "n-2",
                titleAr = "تذكير بموعد المحاضرة القادمة",
                messageAr = "محاضرة هندسة البرمجيات المتقدمة تبدأ في تمام الساعة 12:30 م بقاعة الخوارزمي.",
                timeAgoAr = "منذ 3 ساعات",
                type = NotificationType.SCHEDULE,
                isRead = false
            ),
            NotificationModel(
                id = "n-3",
                titleAr = "الموافقة على خطة التقسيط المالي",
                messageAr = "تم اعتماد طلب تأجيل سداد القسط الثاني إلى تاريخ 15 أكتوبر بنجاح.",
                timeAgoAr = "منذ يومين",
                type = NotificationType.FINANCIAL,
                isRead = true
            ),
            NotificationModel(
                id = "n-4",
                titleAr = "رصد درجات الواجب الأول لمقرر CS401",
                messageAr = "حصلت على 20/20 في تكليف هندسة البرمجيات المتقدمة.",
                timeAgoAr = "منذ 4 أيام",
                type = NotificationType.ACADEMIC,
                isRead = true
            )
        )
    )
    val notifications: StateFlow<List<NotificationModel>> = _notifications.asStateFlow()

    fun markAllNotificationsRead() {
        _notifications.value = _notifications.value.map { it.copy(isRead = true) }
    }

    private val _chatMessages = MutableStateFlow(
        listOf(
            ChatMessageModel(
                id = "msg-1",
                text = "أهلاً بك يا زياد في المساعد الذكي لجامعة الناصر! 🎓\nأنا هنا لإرشادك في كل ما يتعلق باللوائح الجامعية، الخطة الدراسية لقسم تقنية المعلومات، مواعيد وإجراءات التظلمات والتقسيط، أو تعريفك بمرافق الجامعة.",
                isUser = false,
                timestamp = "الآن",
                suggestionPills = listOf(
                    "كيف أقدم طلب تظلم؟",
                    "ما هي شروط تقسيط الرسوم؟",
                    "أين أجد معمل مشاريع التخرج؟",
                    "ما هو معدل التخرج المطلوب لمرتبة الشرف؟",
                    "احسب لي رسوم تخصص الأمن السيبراني"
                )
            )
        )
    )
    val chatMessages: StateFlow<List<ChatMessageModel>> = _chatMessages.asStateFlow()

    fun sendChatMessage(userText: String) {
        val userMsg = ChatMessageModel(
            id = UUID.randomUUID().toString(),
            text = userText,
            isUser = true,
            timestamp = "الآن"
        )

        // Generate intelligent university advising response
        val botReplyText = generateAdvisingResponse(userText)
        val botMsg = ChatMessageModel(
            id = UUID.randomUUID().toString(),
            text = botReplyText.first,
            isUser = false,
            timestamp = "الآن",
            suggestionPills = botReplyText.second
        )

        _chatMessages.value = _chatMessages.value + userMsg + botMsg
    }

    private fun generateAdvisingResponse(query: String): Pair<String, List<String>> {
        val q = query.lowercase()
        return when {
            q.contains("تظلم") || q.contains("نتيجة") || q.contains("درجة") -> {
                Pair(
                    "📌 **إجراءات تقديم التظلم الأكاديمي في جامعة الناصر:**\n\n" +
                            "1. يحق للطالب التظلم خلال 15 يوماً من إعلان النتائج الرسمية.\n" +
                            "2. يمكنك رفع الطلب مباشرة من خلال شاشة **(المعاملات والطلبات الإدارية)** في هذا التطبيق.\n" +
                            "3. يقوم رئيس القسم (أ.م.د. محمد الخولاني) بمراجعة ورقة الإجابة مع أستاذ المقرر.\n" +
                            "4. يتم إشعارك بالنتيجة إلكترونياً وتعديل الدرجة في السجل الأكاديمي مباشرة في حال ثبوت الاستحقاق.",
                    listOf("رفع طلب تظلم الآن", "عرض طلباتي الحالية", "استفسار آخر")
                )
            }
            q.contains("تقسيط") || q.contains("رسوم") || q.contains("مالي") || q.contains("فلوس") -> {
                Pair(
                    "💳 **نظام تقسيط الرسوم واللوائح المالية بجامعة الناصر:**\n\n" +
                            "• يتم تسديد الرسوم على 3 إلى 4 أقساط متساوية خلال العام الجامعي.\n" +
                            "• يُسدد القسط الأول (30%) عند تسجيل الفصل، والقسط الثاني (30%) قبل امتحانات منتصف الفصل.\n" +
                            "• يمكنك تقديم طلب تمديد أو إعادة جدولة من تبويب **المعاملات الإدارية** مع إرفاق السندات التوضيحية.\n" +
                            "• تمنح الجامعة خصماً قدره 10% للطلاب المتفوقين الحاصلين على GPA أعلى من 3.75.",
                    listOf("فتح حاسبة الرسوم", "تقديم طلب تقسيط", "الاستعلام عن الحسابات")
                )
            }
            q.contains("معمل") || q.contains("قاعة") || q.contains("مكتبة") || q.contains("مبنى") || q.contains("مكان") -> {
                Pair(
                    "🏛️ **دليل مرافق الحرم الجامعي:**\n\n" +
                            "• **معمل مشاريع التخرج:** مبنى الهندسة (C) - الطابق الثالث (قاعة C-302).\n" +
                            "• **المكتبة المركزية:** المبنى الرئيسي (A) - الطابق الأرضي (A-102).\n" +
                            "• **شؤون الطلاب والتسجيل:** مبنى الخدمات (B) - الطابق الأول.\n" +
                            "• **مكتب رئيس قسم الـ IT:** مبنى C - الطابق الثاني (C-205).\n\nيمكنك استعراض الدليل التفاعلي الكامل مع الخريطة وأرقام التحويلات من قائمة (دليل المرافق).",
                    listOf("فتح دليل المرافق", "مواعيد دوام المكتبة", "التواصل مع شؤون الطلاب")
                )
            }
            q.contains("شرف") || q.contains("تخرج") || q.contains("معدل") || q.contains("gpa") -> {
                Pair(
                    "⭐ **متطلبات التخرج ومرتبة الشرف:**\n\n" +
                            "• إجمالي الساعات المطلوبة لدرجة البكالوريوس في تقنية المعلومات: 136 ساعة معتمدة.\n" +
                            "• مرتبة الشرف الأولى: الحصول على معدل تراكمي (GPA) لا يقل عن 3.85 من 4.0 دون رسوب في أي مقرر.\n" +
                            "• مرتبة الشرف الثانية: الحصول على معدل بين 3.65 و 3.84.\n" +
                            "• معدلك الحالي هو **3.88 (ممتاز مع مرتبة الشرف الأولى)**، تهانينا على تفوقك!",
                    listOf("عرض السجل الأكاديمي", "حاسبة المعدل التراكمي", "خطة التخرج")
                )
            }
            else -> {
                Pair(
                    "مرحباً بك! يسعدني جداً الإجابة على كافة تساؤلاتك الجامعية. هل تود معرفة تفاصيل حول:\n" +
                            "• اللوائح الأكاديمية والخطط الدراسية\n" +
                            "• حاسبة الرسوم والدفعات المالية\n" +
                            "• تتبع المعاملات الإدارية والتظلمات\n" +
                            "• مرافق وقاعات الحرم الجامعي",
                    listOf("الخطة الدراسية لـ IT", "حاسبة الرسوم", "المعاملات الإدارية", "دليل المرافق")
                )
            }
        }
    }
}
