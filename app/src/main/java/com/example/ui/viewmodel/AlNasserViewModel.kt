package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.*
import com.example.data.repository.UniversityRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class MainScreen {
    SPLASH,
    LOGIN,
    HOME,
    COURSES,
    SCHEDULE,
    GRADES,
    ATTENDANCE,
    ADMIN_REQUESTS,
    TUITION_CALCULATOR,
    CAMPUS_GUIDE,
    AI_CHATBOT,
    NOTIFICATIONS,
    PROFILE,
    STAFF_REVIEW,
    ADMIN_STATS
}

class AlNasserViewModel(
    private val repository: UniversityRepository = UniversityRepository()
) : ViewModel() {

    private val _currentScreen = MutableStateFlow(MainScreen.SPLASH)
    val currentScreen: StateFlow<MainScreen> = _currentScreen.asStateFlow()

    val currentUser: StateFlow<UserProfile> = repository.currentUser
    val courses: List<CourseItem> = repository.coursesList
    val todayLectures: List<ScheduleLecture> = repository.todaySchedule
    val weeklySchedule: Map<String, List<ScheduleLecture>> = repository.weeklySchedule
    val semesterGrades: List<SemesterGrade> = repository.semesterGrades
    val adminRequests: StateFlow<List<AdminRequestItem>> = repository.requestsList
    val specializations: List<SpecializationInfo> = repository.specializations
    val facilities: List<CampusFacilityItem> = repository.campusFacilities
    val announcements: List<AnnouncementItem> = repository.announcements
    val notifications: StateFlow<List<NotificationModel>> = repository.notifications
    val chatMessages: StateFlow<List<ChatMessageModel>> = repository.chatMessages

    // Selected Course for detail popup / bottom sheet
    private val _selectedCourse = MutableStateFlow<CourseItem?>(null)
    val selectedCourse: StateFlow<CourseItem?> = _selectedCourse.asStateFlow()

    // Selected Facility for detail
    private val _selectedFacility = MutableStateFlow<CampusFacilityItem?>(null)
    val selectedFacility: StateFlow<CampusFacilityItem?> = _selectedFacility.asStateFlow()

    // Selected Specialization for calculator / details
    private val _selectedSpec = MutableStateFlow<SpecializationInfo?>(repository.specializations.firstOrNull())
    val selectedSpec: StateFlow<SpecializationInfo?> = _selectedSpec.asStateFlow()

    // Search and filter queries
    private val _courseSearchQuery = MutableStateFlow("")
    val courseSearchQuery: StateFlow<String> = _courseSearchQuery.asStateFlow()

    private val _courseCategoryFilter = MutableStateFlow("الكل")
    val courseCategoryFilter: StateFlow<String> = _courseCategoryFilter.asStateFlow()

    // Tuition Calculator State
    private val _highSchoolPercentage = MutableStateFlow("88.5")
    val highSchoolPercentage: StateFlow<String> = _highSchoolPercentage.asStateFlow()

    private val _hasSiblingDiscount = MutableStateFlow(false)
    val hasSiblingDiscount: StateFlow<Boolean> = _hasSiblingDiscount.asStateFlow()

    private val _hasHonorsDiscount = MutableStateFlow(true)
    val hasHonorsDiscount: StateFlow<Boolean> = _hasHonorsDiscount.asStateFlow()

    // Active bottom navigation tab index (0: Home, 1: Courses, 2: Schedule, 3: Requests, 4: Profile)
    private val _currentBottomNavIndex = MutableStateFlow(0)
    val currentBottomNavIndex: StateFlow<Int> = _currentBottomNavIndex.asStateFlow()

    // Selected Schedule Day
    private val _selectedScheduleDay = MutableStateFlow("الأحد")
    val selectedScheduleDay: StateFlow<String> = _selectedScheduleDay.asStateFlow()

    // Feedback Toast / Snack state
    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    fun navigateTo(screen: MainScreen) {
        _currentScreen.value = screen
        when (screen) {
            MainScreen.HOME -> _currentBottomNavIndex.value = 0
            MainScreen.COURSES -> _currentBottomNavIndex.value = 1
            MainScreen.SCHEDULE -> _currentBottomNavIndex.value = 2
            MainScreen.ADMIN_REQUESTS -> _currentBottomNavIndex.value = 3
            MainScreen.PROFILE -> _currentBottomNavIndex.value = 4
            else -> {}
        }
    }

    fun onBottomNavSelected(index: Int) {
        _currentBottomNavIndex.value = index
        when (index) {
            0 -> _currentScreen.value = MainScreen.HOME
            1 -> _currentScreen.value = MainScreen.COURSES
            2 -> _currentScreen.value = MainScreen.SCHEDULE
            3 -> _currentScreen.value = MainScreen.ADMIN_REQUESTS
            4 -> _currentScreen.value = MainScreen.PROFILE
        }
    }

    fun switchRole(role: UserRole) {
        repository.switchUserRole(role)
        showSnackbar("تم التبديل إلى: ${role.labelAr}")
        if (role == UserRole.STAFF) {
            _currentScreen.value = MainScreen.STAFF_REVIEW
        } else if (role == UserRole.ADMIN) {
            _currentScreen.value = MainScreen.ADMIN_STATS
        } else {
            _currentScreen.value = MainScreen.HOME
        }
    }

    fun selectCourse(course: CourseItem?) {
        _selectedCourse.value = course
    }

    fun selectFacility(facility: CampusFacilityItem?) {
        _selectedFacility.value = facility
    }

    fun selectSpecialization(spec: SpecializationInfo) {
        _selectedSpec.value = spec
    }

    fun setCourseSearch(query: String) {
        _courseSearchQuery.value = query
    }

    fun setCourseCategory(category: String) {
        _courseCategoryFilter.value = category
    }

    fun setScheduleDay(day: String) {
        _selectedScheduleDay.value = day
    }

    fun setHighSchoolRate(rate: String) {
        _highSchoolPercentage.value = rate
    }

    fun toggleSiblingDiscount(enabled: Boolean) {
        _hasSiblingDiscount.value = enabled
    }

    fun toggleHonorsDiscount(enabled: Boolean) {
        _hasHonorsDiscount.value = enabled
    }

    fun submitRequest(type: RequestType, title: String, description: String, attachedFile: String? = null) {
        repository.submitNewRequest(type, title, description, attachedFile)
        showSnackbar("تم تقديم الطلب بنجاح وهو قيد المراجعة")
    }

    fun updateStaffRequestDecision(reqId: String, newStatus: RequestStatus, note: String) {
        repository.updateRequestStatus(reqId, newStatus, note)
        showSnackbar("تم تحديث حالة المعاملة وإشعار الطالب")
    }

    fun markNotificationsRead() {
        repository.markAllNotificationsRead()
    }

    fun sendChatQuery(text: String) {
        if (text.isNotBlank()) {
            repository.sendChatMessage(text)
        }
    }

    fun showSnackbar(msg: String) {
        _snackbarMessage.value = msg
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }
}
