package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CourseAssignment
import com.example.data.model.CourseItem
import com.example.data.model.CourseMaterial
import com.example.ui.components.AlNasserTopHeader
import com.example.ui.components.AtmosphericBackground
import com.example.ui.components.GoldButton
import com.example.ui.theme.*
import com.example.ui.viewmodel.AlNasserViewModel

@Composable
fun CoursesScreen(
    viewModel: AlNasserViewModel,
    onBackClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val courses = viewModel.courses
    val searchQuery by viewModel.courseSearchQuery.collectAsState()
    val categoryFilter by viewModel.courseCategoryFilter.collectAsState()
    val selectedCourse by viewModel.selectedCourse.collectAsState()

    val categories = listOf("الكل", "متطلب تخصص إجباري", "متطلب تخصص اختياري", "متطلب كلية")

    val filteredCourses = courses.filter { course ->
        val matchesSearch = course.titleAr.contains(searchQuery, ignoreCase = true) ||
                course.code.contains(searchQuery, ignoreCase = true) ||
                course.instructorAr.contains(searchQuery, ignoreCase = true)

        val matchesCategory = categoryFilter == "الكل" || course.categoryAr == categoryFilter

        matchesSearch && matchesCategory
    }

    AtmosphericBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            AlNasserTopHeader(
                titleAr = "المقررات الدراسية",
                subtitleAr = "الفصل الأول 2026-2027 • 5 مقررات",
                showBackButton = false,
                role = viewModel.currentUser.collectAsState().value.role
            )

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.setCourseSearch(it) },
                placeholder = { Text("ابحث باسم المقرر، الرمز أو اسم الدكتور...", color = AlNasserWhite.copy(alpha = 0.6f), fontSize = 13.sp) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = "بحث",
                        tint = AlNasserGold
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { viewModel.setCourseSearch("") }) {
                            Icon(Icons.Default.Clear, contentDescription = "مسح", tint = AlNasserWhite)
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = AlNasserWhite,
                    unfocusedTextColor = AlNasserWhite,
                    focusedBorderColor = AlNasserGold,
                    unfocusedBorderColor = Color(0x33FFFFFF),
                    focusedContainerColor = Color(0x1A000000),
                    unfocusedContainerColor = Color(0x1A000000)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
                    .testTag("input_courses_search")
            )

            // Category filter chips
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { cat ->
                    val isSelected = categoryFilter == cat
                    Surface(
                        onClick = { viewModel.setCourseCategory(cat) },
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) AlNasserGold else Color(0x26FFFFFF),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isSelected) AlNasserLightGold else Color(0x33FFFFFF)
                        )
                    ) {
                        Text(
                            text = cat,
                            style = Typography.labelMedium,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) AlNasserMidnight else AlNasserWhite,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            // Courses List
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(top = 8.dp, bottom = 100.dp)
            ) {
                items(filteredCourses) { course ->
                    CourseCardItem(
                        course = course,
                        onClick = { viewModel.selectCourse(course) }
                    )
                }
            }
        }

        // Course Detail Dialog
        selectedCourse?.let { course ->
            CourseDetailBottomSheet(
                course = course,
                onDismiss = { viewModel.selectCourse(null) }
            )
        }
    }
}

@Composable
fun CourseCardItem(
    course: CourseItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        color = Color(0xD90E3577),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
        modifier = modifier.fillMaxWidth().testTag("course_item_${course.code}")
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0x33F4B51B),
                    border = androidx.compose.foundation.BorderStroke(1.dp, AlNasserGold.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = course.code,
                        style = Typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserGold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = StateSuccessBg,
                    border = androidx.compose.foundation.BorderStroke(1.dp, StateSuccess.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = "${course.credits} ساعات معتمدة",
                        style = Typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = StateSuccess,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = course.titleAr,
                style = Typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = AlNasserWhite
            )

            Text(
                text = course.titleEn,
                style = Typography.labelSmall,
                color = AlNasserWhite.copy(alpha = 0.6f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Person,
                    contentDescription = null,
                    tint = AlNasserGold,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = course.instructorAr,
                    style = Typography.bodySmall,
                    color = AlNasserWhite.copy(alpha = 0.8f)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = null,
                    tint = AlNasserGold,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = "${course.scheduleSummary} • ${course.room}",
                    style = Typography.bodySmall,
                    color = AlNasserWhite.copy(alpha = 0.75f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = Color(0x1FFFFFFF), thickness = 1.dp)
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Column {
                        Text("التقدير المتوقع", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f), fontSize = 10.sp)
                        Text(course.currentGradeLetter, style = Typography.titleMedium, fontWeight = FontWeight.Bold, color = AlNasserGold)
                    }

                    Column {
                        Text("نسبة الحضور", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f), fontSize = 10.sp)
                        Text("${course.attendancePercentage}%", style = Typography.titleMedium, fontWeight = FontWeight.Bold, color = StateSuccess)
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "التفاصيل والملفات",
                        style = Typography.labelSmall,
                        color = AlNasserGold,
                        fontWeight = FontWeight.Bold
                    )
                    Icon(
                        imageVector = Icons.Default.ChevronLeft,
                        contentDescription = null,
                        tint = AlNasserGold,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseDetailBottomSheet(
    course: CourseItem,
    onDismiss: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("نظرة عامة", "المحاضرات والملفات", "الواجبات والتكاليف")

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = AlNasserDarkBlue,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp)
                .navigationBarsPadding()
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = course.titleAr,
                        style = Typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserWhite
                    )
                    Text(
                        text = "${course.code} • ${course.instructorAr}",
                        style = Typography.bodySmall,
                        color = AlNasserGold
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Tabs
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                tabs.forEachIndexed { index, title ->
                    val isSelected = selectedTab == index
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isSelected) AlNasserGold else Color(0x26FFFFFF))
                            .clickable { selectedTab = index }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = title,
                            style = Typography.labelSmall,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) AlNasserMidnight else AlNasserWhite
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            when (selectedTab) {
                0 -> { // Overview
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("وصف المقرر والأهداف:", style = Typography.titleSmall, color = AlNasserWhite, fontWeight = FontWeight.Bold)
                        Text(course.descriptionAr, style = Typography.bodyMedium, color = AlNasserWhite.copy(alpha = 0.85f), lineHeight = 20.sp)

                        Spacer(modifier = Modifier.height(6.dp))
                        Text("معلومات القاعة والمواعيد:", style = Typography.titleSmall, color = AlNasserWhite, fontWeight = FontWeight.Bold)
                        Text("• التوقيت: ${course.scheduleSummary}", style = Typography.bodySmall, color = AlNasserWhite.copy(alpha = 0.8f))
                        Text("• القاعة: ${course.room}", style = Typography.bodySmall, color = AlNasserWhite.copy(alpha = 0.8f))
                        Text("• نوع المقرر: ${course.categoryAr}", style = Typography.bodySmall, color = AlNasserWhite.copy(alpha = 0.8f))
                    }
                }
                1 -> { // Materials
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        course.materials.forEach { mat ->
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = Color(0x33FFFFFF),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Icon(Icons.Outlined.Description, contentDescription = null, tint = AlNasserGold)
                                        Column {
                                            Text(mat.title, style = Typography.bodySmall, color = AlNasserWhite, fontWeight = FontWeight.Bold)
                                            Text("${mat.type} • ${mat.size} • ${mat.uploadDate}", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f))
                                        }
                                    }
                                    IconButton(onClick = {}) {
                                        Icon(Icons.Outlined.Download, contentDescription = "تحميل", tint = AlNasserGold)
                                    }
                                }
                            }
                        }
                    }
                }
                2 -> { // Assignments
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        course.assignments.forEach { ass ->
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = Color(0x33FFFFFF),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text(ass.title, style = Typography.bodySmall, color = AlNasserWhite, fontWeight = FontWeight.Bold)
                                        Text("تاريخ التسليم: ${ass.dueDate} • الدرجة: ${ass.maxPoints}", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f))
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (ass.submitted) StateSuccessBg else StateWarningBg
                                    ) {
                                        Text(
                                            text = if (ass.submitted) "تم التسليم (${ass.grade ?: ""})" else "قيد الانتظار",
                                            style = Typography.labelSmall,
                                            color = if (ass.submitted) StateSuccess else StateWarning,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            GoldButton(
                text = "إغلاق",
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
