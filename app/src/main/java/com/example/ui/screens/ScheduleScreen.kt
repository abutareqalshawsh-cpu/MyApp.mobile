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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ScheduleLecture
import com.example.ui.components.AlNasserTopHeader
import com.example.ui.components.AtmosphericBackground
import com.example.ui.theme.*
import com.example.ui.viewmodel.AlNasserViewModel

@Composable
fun ScheduleScreen(
    viewModel: AlNasserViewModel,
    modifier: Modifier = Modifier
) {
    val days = listOf("السبت", "الأحد", "الاثنين", "الثلاثاء", "الأربعاء", "الخميس")
    val selectedDay by viewModel.selectedScheduleDay.collectAsState()
    val weeklySchedule = viewModel.weeklySchedule
    val lecturesForDay = weeklySchedule[selectedDay] ?: emptyList()

    AtmosphericBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            AlNasserTopHeader(
                titleAr = "الجدول الدراسي الأسبوعي",
                subtitleAr = "الفصل الأول 2026-2027 • قسم IT",
                showBackButton = false,
                role = viewModel.currentUser.collectAsState().value.role
            )

            // Day Selector Row
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(days) { day ->
                    val isSelected = selectedDay == day
                    val isToday = day == "الأحد"
                    Surface(
                        onClick = { viewModel.setScheduleDay(day) },
                        shape = RoundedCornerShape(16.dp),
                        color = if (isSelected) AlNasserGold else if (isToday) Color(0x33F4B51B) else Color(0x26FFFFFF),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isSelected) AlNasserLightGold else if (isToday) AlNasserGold.copy(alpha = 0.6f) else Color(0x33FFFFFF)
                        ),
                        modifier = Modifier.testTag("tab_day_$day")
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = day,
                                style = Typography.labelMedium,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) AlNasserMidnight else AlNasserWhite
                            )
                            if (isToday) {
                                Text(
                                    text = "اليوم",
                                    style = Typography.labelSmall,
                                    color = if (isSelected) AlNasserMidnight.copy(alpha = 0.8f) else AlNasserGold,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Timetable Content
            if (lecturesForDay.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Outlined.EventBusy,
                            contentDescription = null,
                            tint = AlNasserWhite.copy(alpha = 0.5f),
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "لا توجد محاضرات مجدولة لهذا اليوم",
                            style = Typography.titleMedium,
                            color = AlNasserWhite.copy(alpha = 0.8f)
                        )
                        Text(
                            text = "يوم راحة أو مخصص للدراسة الذاتية ومشاريع التخرج",
                            style = Typography.bodySmall,
                            color = AlNasserWhite.copy(alpha = 0.5f)
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(top = 8.dp, bottom = 100.dp)
                ) {
                    items(lecturesForDay) { lecture ->
                        ScheduleTimelineItem(lecture = lecture, isToday = selectedDay == "الأحد")
                    }
                }
            }
        }
    }
}

@Composable
fun ScheduleTimelineItem(
    lecture: ScheduleLecture,
    isToday: Boolean,
    modifier: Modifier = Modifier
) {
    val isLive = isToday && lecture.courseCode == "IT490"

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = if (isLive) Color(0xE6123B83) else Color(0xD90D3375),
        border = androidx.compose.foundation.BorderStroke(
            width = if (isLive) 1.5.dp else 1.dp,
            color = if (isLive) AlNasserGold else Color(0x33FFFFFF)
        ),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Time Badge
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (isLive) AlNasserGold else Color(0x26FFFFFF))
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = lecture.startTime,
                    style = Typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isLive) AlNasserMidnight else AlNasserWhite
                )
                Icon(
                    imageVector = Icons.Default.ArrowDownward,
                    contentDescription = null,
                    tint = if (isLive) AlNasserMidnight else AlNasserGold,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = lecture.endTime,
                    style = Typography.labelSmall,
                    color = if (isLive) AlNasserMidnight else AlNasserWhite.copy(alpha = 0.8f)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = lecture.courseNameAr,
                        style = Typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserWhite
                    )
                    if (isLive) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = AlNasserGold
                        ) {
                            Text(
                                text = "مباشر الآن",
                                style = Typography.labelSmall,
                                color = AlNasserMidnight,
                                fontWeight = FontWeight.Bold,
                                fontSize = 9.sp,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Person,
                        contentDescription = null,
                        tint = AlNasserGold,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = lecture.instructorAr,
                        style = Typography.bodySmall,
                        color = AlNasserWhite.copy(alpha = 0.8f),
                        fontSize = 11.sp
                    )
                }

                Spacer(modifier = Modifier.height(2.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.LocationOn,
                        contentDescription = null,
                        tint = AlNasserGold,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = lecture.roomAr,
                        style = Typography.bodySmall,
                        color = AlNasserWhite.copy(alpha = 0.7f),
                        fontSize = 11.sp
                    )
                }
            }
        }
    }
}
