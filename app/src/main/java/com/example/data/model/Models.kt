package com.example.data.model

enum class UserRole(val labelAr: String, val labelEn: String) {
    STUDENT("طالب", "Student"),
    STAFF("موظف / قبول وتسجيل", "Staff / Admission"),
    ADMIN("مدير النظام", "System Admin")
}

data class UserProfile(
    val studentId: String,
    val fullNameAr: String,
    val fullNameEn: String,
    val collegeAr: String,
    val majorAr: String,
    val academicLevel: String,
    val currentSemester: String,
    val gpa: Double,
    val attendanceRate: Int,
    val completedCredits: Int,
    val totalRequiredCredits: Int,
    val email: String,
    val phone: String,
    val role: UserRole = UserRole.STUDENT,
    val nationalId: String = "1002348912"
)

enum class LectureStatus {
    LIVE_NOW,
    UPCOMING,
    COMPLETED
}

data class ScheduleLecture(
    val id: String,
    val courseCode: String,
    val courseNameAr: String,
    val instructorAr: String,
    val roomAr: String,
    val dayOfWeekAr: String, // السبت، الأحد، ...
    val startTime: String,
    val endTime: String,
    val status: LectureStatus = LectureStatus.UPCOMING
)

data class CourseMaterial(
    val id: String,
    val title: String,
    val type: String, // PDF, Lecture Video, Slide
    val size: String,
    val uploadDate: String
)

data class CourseAssignment(
    val id: String,
    val title: String,
    val dueDate: String,
    val maxPoints: Int,
    val submitted: Boolean,
    val grade: String? = null
)

data class CourseItem(
    val code: String,
    val titleAr: String,
    val titleEn: String,
    val instructorAr: String,
    val credits: Int,
    val scheduleSummary: String,
    val room: String,
    val attendancePercentage: Int,
    val currentGradeLetter: String,
    val currentGradeNumeric: Double,
    val progressPercentage: Int,
    val categoryAr: String, // إجباري تخصص، متطلب جامعة، اختياري
    val descriptionAr: String,
    val materials: List<CourseMaterial> = emptyList(),
    val assignments: List<CourseAssignment> = emptyList()
)

data class SemesterGrade(
    val courseCode: String,
    val courseTitle: String,
    val credits: Int,
    val midExam: Double,
    val coursework: Double,
    val finalExam: Double,
    val totalScore: Double,
    val letterGrade: String,
    val gradePoints: Double
)

enum class RequestType(val titleAr: String, val category: String) {
    GRIEVANCE("طلب تظلّم على نتيجة / درجة", "أكاديمي"),
    INSTALLMENT("طلب تقسيط الرسوم الدراسية", "مالي"),
    COMPLAINT("تقديم شكوى أو مقترح إداري", "شؤون الطلاب"),
    DOCUMENT("طلب وثيقة / كشف درجات مصدق", "القبول والتسجيل")
}

enum class RequestStatus(val titleAr: String, val stepIndex: Int) {
    PENDING("قيد المراجعة والتدقيق", 1),
    IN_PROGRESS("محال للقسم المختص", 2),
    APPROVED("تمت الموافقة والاعتماد", 3),
    REJECTED("مرفوض مع التوضيح", 3)
}

data class AdminRequestItem(
    val id: String,
    val studentId: String,
    val studentName: String,
    val type: RequestType,
    val title: String,
    val description: String,
    val submissionDate: String,
    val status: RequestStatus,
    val staffNote: String? = null,
    val semester: String = "الفصل الأول 2026-2027",
    val attachedFileName: String? = null
)

data class SpecializationInfo(
    val id: String,
    val nameAr: String,
    val nameEn: String,
    val collegeAr: String,
    val minHighSchoolRate: Double,
    val annualTuitionUSD: Double,
    val annualTuitionYER: Double,
    val registrationFeeYER: Double,
    val studyYears: Int,
    val totalCredits: Int,
    val requiredDocuments: List<String>,
    val overviewAr: String,
    val careerOpportunities: List<String>
)

data class CampusFacilityItem(
    val id: String,
    val nameAr: String,
    val categoryAr: String,
    val buildingAr: String,
    val floorAr: String,
    val roomNumber: String,
    val workingHoursAr: String,
    val phoneExt: String,
    val descriptionAr: String,
    val primaryServices: List<String>
)

data class AnnouncementItem(
    val id: String,
    val titleAr: String,
    val categoryAr: String,
    val dateAr: String,
    val summaryAr: String,
    val fullTextAr: String,
    val isUrgent: Boolean = false
)

enum class NotificationType {
    ACADEMIC,
    SCHEDULE,
    FINANCIAL,
    ADMINISTRATIVE
}

data class NotificationModel(
    val id: String,
    val titleAr: String,
    val messageAr: String,
    val timeAgoAr: String,
    val type: NotificationType,
    val isRead: Boolean = false
)

data class ChatMessageModel(
    val id: String,
    val text: String,
    val isUser: Boolean,
    val timestamp: String,
    val suggestionPills: List<String> = emptyList()
)
