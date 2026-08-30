package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.*
import com.example.ui.components.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.AlNasserViewModel
import com.example.ui.viewmodel.MainScreen

@Composable
fun HomeScreen(
    viewModel: AlNasserViewModel,
    onNavigateTo: (MainScreen) -> Unit,
    modifier: Modifier = Modifier
) {
    val currentUser by viewModel.currentUser.collectAsState()
    val todayLectures = viewModel.todayLectures
    val announcements = viewModel.announcements
    val notifications by viewModel.notifications.collectAsState()
    val unreadNotifications = notifications.count { !it.isRead }

    var showRoleDialog by remember { mutableStateOf(false) }

    AtmosphericBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // Header
            AlNasserTopHeader(
                titleAr = "جامعة الناصر",
                subtitleAr = "مرحباً بك، ${currentUser.fullNameAr.split(" ").firstOrNull() ?: "زياد"}",
                unreadNotificationCount = unreadNotifications,
                onNotificationClick = { onNavigateTo(MainScreen.NOTIFICATIONS) },
                role = currentUser.role,
                onRoleBadgeClick = { showRoleDialog = true }
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 100.dp, top = 4.dp)
            ) {
                // 1. Academic Hero Card
                item {
                    AcademicHeroCard(
                        profile = currentUser,
                        onCardClick = { onNavigateTo(MainScreen.PROFILE) }
                    )
                }

                // 2. Quick Metrics Row (GPA, Attendance, Credits)
                item {
                    SectionHeaderWithGoldBar(
                        titleAr = "المؤشرات الأكاديمية",
                        actionText = "التفاصيل",
                        onActionClick = { onNavigateTo(MainScreen.GRADES) }
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        MetricStatCard(
                            titleAr = "المعدل التراكمي",
                            value = "${currentUser.gpa}",
                            subValue = "ممتاز (GPA)",
                            icon = Icons.Outlined.Star,
                            accentColor = AlNasserGold,
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onNavigateTo(MainScreen.GRADES) }
                        )
                        MetricStatCard(
                            titleAr = "نسبة الحضور",
                            value = "${currentUser.attendanceRate}%",
                            subValue = "حضور منتظم",
                            icon = Icons.Outlined.Verified,
                            accentColor = StateSuccess,
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onNavigateTo(MainScreen.ATTENDANCE) }
                        )
                        MetricStatCard(
                            titleAr = "الساعات المنجزة",
                            value = "${currentUser.completedCredits}",
                            subValue = "متبقي ${currentUser.totalRequiredCredits - currentUser.completedCredits} س",
                            icon = Icons.Outlined.School,
                            accentColor = AlNasserLightGold,
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onNavigateTo(MainScreen.COURSES) }
                        )
                    }
                }

                // 3. Quick Actions Grid
                item {
                    SectionHeaderWithGoldBar(
                        titleAr = "الخدمات والعمليات السريعة"
                    )
                    Spacer(modifier = Modifier.height(4.dp))

                    QuickActionsGrid(
                        onNavigateTo = onNavigateTo
                    )
                }

                // 4. Today's Lectures Timeline
                item {
                    SectionHeaderWithGoldBar(
                        titleAr = "جدول محاضرات اليوم (الأحد)",
                        actionText = "عرض الأسبوعي",
                        onActionClick = { onNavigateTo(MainScreen.SCHEDULE) }
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Column(
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        todayLectures.forEach { lecture ->
                            TodayLectureTimelineCard(
                                lecture = lecture,
                                onClick = { onNavigateTo(MainScreen.SCHEDULE) }
                            )
                        }
                    }
                }

                // 5. University Announcements
                item {
                    SectionHeaderWithGoldBar(
                        titleAr = "إعلانات وأخبار الجامعة"
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Column(
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        announcements.forEach { ann ->
                            AnnouncementCard(announcement = ann)
                        }
                    }
                }
            }
        }

        // Role Switcher Dialog
        if (showRoleDialog) {
            RoleSwitcherDialog(
                currentRole = currentUser.role,
                onRoleSelected = {
                    viewModel.switchRole(it)
                    showRoleDialog = false
                },
                onDismiss = { showRoleDialog = false }
            )
        }
    }
}

@Composable
fun AcademicHeroCard(
    profile: UserProfile,
    onCardClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onCardClick)
            .testTag("hero_profile_card"),
        shape = RoundedCornerShape(26.dp),
        color = Color(0x1F1E3A8A), // Translucent dark royal blue backdrop
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
        shadowElevation = 10.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .border(2.dp, AlNasserGold, CircleShape)
                            .padding(2.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_alnasser_logo),
                            contentDescription = "الصورة الشخصية",
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape)
                        )
                    }

                    Column {
                        Text(
                            text = profile.fullNameAr,
                            style = Typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = AlNasserWhite
                        )
                        Text(
                            text = "الرقم الجامعي: ${profile.studentId}",
                            style = Typography.bodySmall,
                            color = AlNasserGold,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                // Bold Gold Active Status pill (matching HTML: bg-[#F4B51B] text-[#0B2E6B] px-3 py-1 rounded-full text-[10px] font-black)
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = AlNasserGold,
                    border = androidx.compose.foundation.BorderStroke(1.dp, AlNasserLightGold)
                ) {
                    Text(
                        text = "طالب منتظم • نشط",
                        style = Typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserMidnight,
                        fontSize = 10.sp,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = Color(0x1FFFFFFF), thickness = 1.dp)
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1.2f)) {
                    Text(
                        text = "الكلية والتخصص",
                        style = Typography.labelSmall,
                        color = AlNasserWhite.copy(alpha = 0.65f),
                        fontSize = 11.sp
                    )
                    Text(
                        text = "${profile.collegeAr} • ${profile.majorAr}",
                        style = Typography.bodySmall,
                        color = AlNasserWhite,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Column(modifier = Modifier.weight(0.8f), horizontalAlignment = Alignment.End) {
                    Text(
                        text = "المستوى الأكاديمي",
                        style = Typography.labelSmall,
                        color = AlNasserWhite.copy(alpha = 0.65f),
                        fontSize = 11.sp
                    )
                    Text(
                        text = "${profile.academicLevel} • ${profile.currentSemester}",
                        style = Typography.bodySmall,
                        color = AlNasserGold,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
fun QuickActionsGrid(
    onNavigateTo: (MainScreen) -> Unit,
    modifier: Modifier = Modifier
) {
    val actions = listOf(
        QuickActionItem("المقررات", "5 مواد نشطة", Icons.Outlined.MenuBook, AlNasserGold, MainScreen.COURSES),
        QuickActionItem("الجدول الأكاديمي", "الأسبوع الحالي", Icons.Outlined.CalendarMonth, AlNasserLightGold, MainScreen.SCHEDULE),
        QuickActionItem("السجل والدرجات", "GPA 3.88", Icons.Outlined.Assessment, StateSuccess, MainScreen.GRADES),
        QuickActionItem("سجل الحضور", "نسبة 94%", Icons.Outlined.HowToReg, StateInfo, MainScreen.ATTENDANCE),
        QuickActionItem("المعاملات والتظلمات", "متابعة الطلبات", Icons.Outlined.Assignment, Color(0xFFF97316), MainScreen.ADMIN_REQUESTS),
        QuickActionItem("حاسبة الرسوم", "القبول والتسجيل", Icons.Outlined.Calculate, Color(0xFFA855F7), MainScreen.TUITION_CALCULATOR),
        QuickActionItem("دليل المرافق", "خريطة الحرم", Icons.Outlined.LocationCity, Color(0xFF06B6D4), MainScreen.CAMPUS_GUIDE),
        QuickActionItem("المساعد الذكي", "استفسارات فورية", Icons.Outlined.SmartToy, AlNasserGold, MainScreen.AI_CHATBOT)
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        for (i in actions.indices step 4) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                for (j in 0 until 4) {
                    if (i + j < actions.size) {
                        val item = actions[i + j]
                        QuickActionCard(
                            item = item,
                            onClick = { onNavigateTo(item.targetScreen) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

data class QuickActionItem(
    val titleAr: String,
    val subtitleAr: String,
    val icon: ImageVector,
    val color: Color,
    val targetScreen: MainScreen
)

@Composable
fun QuickActionCard(
    item: QuickActionItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        color = Color(0x14FFFFFF), // Translucent dark glass
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x26FFFFFF)),
        modifier = modifier
            .height(105.dp)
            .testTag("btn_action_${item.titleAr}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(item.color.copy(alpha = 0.18f), CircleShape)
                    .border(1.dp, item.color.copy(alpha = 0.35f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = item.titleAr,
                    tint = item.color,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = item.titleAr,
                style = Typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = AlNasserWhite,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = item.subtitleAr,
                style = Typography.labelSmall,
                color = AlNasserWhite.copy(alpha = 0.6f),
                fontSize = 9.sp,
                maxLines = 1
            )
        }
    }
}

@Composable
fun TodayLectureTimelineCard(
    lecture: ScheduleLecture,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isLive = lecture.status == LectureStatus.LIVE_NOW

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        color = if (isLive) Color(0x2E1E3A8A) else Color(0x14FFFFFF),
        border = androidx.compose.foundation.BorderStroke(
            width = if (isLive) 1.5.dp else 1.dp,
            color = if (isLive) AlNasserGold.copy(alpha = 0.9f) else Color(0x26FFFFFF)
        ),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                // Time box with gold accent
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isLive) AlNasserGold else Color(0x1FFFFFFF))
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = lecture.startTime,
                            style = Typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (isLive) AlNasserMidnight else AlNasserWhite
                        )
                        Text(
                            text = lecture.endTime,
                            style = Typography.labelSmall,
                            fontSize = 10.sp,
                            color = if (isLive) AlNasserMidnight.copy(alpha = 0.8f) else AlNasserWhite.copy(alpha = 0.7f)
                        )
                    }
                }

                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = lecture.courseNameAr,
                            style = Typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = AlNasserWhite
                        )
                        if (isLive) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = AlNasserGold
                            ) {
                                Text(
                                    text = "جارية الآن",
                                    style = Typography.labelSmall,
                                    color = AlNasserMidnight,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 9.sp,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "المدرس: ${lecture.instructorAr} • ${lecture.roomAr}",
                        style = Typography.bodySmall,
                        color = AlNasserWhite.copy(alpha = 0.75f),
                        fontSize = 11.sp
                    )
                }
            }

            Icon(
                imageVector = Icons.Outlined.ChevronLeft,
                contentDescription = null,
                tint = if (isLive) AlNasserGold else AlNasserWhite.copy(alpha = 0.5f)
            )
        }
    }
}

@Composable
fun AnnouncementCard(
    announcement: AnnouncementItem,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = Color(0x14FFFFFF),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x26FFFFFF)),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (announcement.isUrgent) StateWarningBg else Color(0x26FFFFFF),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (announcement.isUrgent) StateWarning else Color(0x33FFFFFF)
                    )
                ) {
                    Text(
                        text = announcement.categoryAr,
                        style = Typography.labelSmall,
                        color = if (announcement.isUrgent) StateWarning else AlNasserGold,
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                Text(
                    text = announcement.dateAr,
                    style = Typography.labelSmall,
                    color = AlNasserWhite.copy(alpha = 0.6f)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = announcement.titleAr,
                style = Typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = AlNasserWhite
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = announcement.summaryAr,
                style = Typography.bodySmall,
                color = AlNasserWhite.copy(alpha = 0.8f),
                lineHeight = 18.sp
            )
        }
    }
}

@Composable
fun RoleSwitcherDialog(
    currentRole: UserRole,
    onRoleSelected: (UserRole) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "تبديل دور المستخدم (عرض تجريبي)",
                style = Typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = AlNasserWhite
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "يدعم تطبيق المساعد الجامعي 3 أدوار رئيسية مطابقة لمخططات متطلبات مشروع التخرج (طالب، موظف/تسجيل، مدير النظام):",
                    style = Typography.bodySmall,
                    color = AlNasserWhite.copy(alpha = 0.8f)
                )

                UserRole.values().forEach { role ->
                    val isSelected = currentRole == role
                    Surface(
                        onClick = { onRoleSelected(role) },
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) Color(0x33F4B51B) else Color(0x26FFFFFF),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isSelected) AlNasserGold else Color(0x33FFFFFF)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = role.labelAr,
                                    style = Typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) AlNasserGold else AlNasserWhite
                                )
                                Text(
                                    text = when (role) {
                                        UserRole.STUDENT -> "الوصول لكافة الخدمات الطلابية والمعاملات"
                                        UserRole.STAFF -> "مراجعة واعتماد طلبات التظلم والتقسيط"
                                        UserRole.ADMIN -> "مراقبة إحصائيات النظام وقاعدة البيانات"
                                    },
                                    style = Typography.labelSmall,
                                    color = AlNasserWhite.copy(alpha = 0.65f)
                                )
                            }
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = AlNasserGold
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("إغلاق", color = AlNasserGold, fontWeight = FontWeight.Bold)
            }
        },
        containerColor = AlNasserDarkBlue,
        shape = RoundedCornerShape(22.dp)
    )
}
