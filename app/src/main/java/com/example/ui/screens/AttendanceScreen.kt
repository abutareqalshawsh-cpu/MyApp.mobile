package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.data.model.CourseItem
import com.example.ui.components.AlNasserTopHeader
import com.example.ui.components.AtmosphericBackground
import com.example.ui.theme.*
import com.example.ui.viewmodel.AlNasserViewModel

@Composable
fun AttendanceScreen(
    viewModel: AlNasserViewModel,
    modifier: Modifier = Modifier
) {
    val courses = viewModel.courses
    val currentUser by viewModel.currentUser.collectAsState()

    AtmosphericBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            AlNasserTopHeader(
                titleAr = "سجل الحضور والغياب",
                subtitleAr = "نسبة الحضور الإجمالية: ${currentUser.attendanceRate}%",
                showBackButton = false,
                role = currentUser.role
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(top = 4.dp, bottom = 100.dp)
            ) {
                // Summary Stat Card
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .glassHeroCard(),
                        shape = RoundedCornerShape(24.dp),
                        color = Color.Transparent
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text("مؤشر الالتزام الدراسي", style = Typography.bodySmall, color = AlNasserWhite.copy(alpha = 0.75f))
                                    Text(
                                        text = "${currentUser.attendanceRate}%",
                                        style = Typography.displayMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = StateSuccess
                                    )
                                    Text("حالة الطالب: منتظم ومستوفي النصاب", style = Typography.labelMedium, color = AlNasserWhite)
                                }

                                Box(
                                    modifier = Modifier
                                        .size(60.dp)
                                        .background(StateSuccess.copy(alpha = 0.2f), CircleShape)
                                        .border(2.dp, StateSuccess, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.VerifiedUser, contentDescription = null, tint = StateSuccess, modifier = Modifier.size(32.dp))
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(Color(0x33071C42))
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceAround
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("المحاضرات المنعقدة", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f))
                                    Text("92", style = Typography.titleMedium, fontWeight = FontWeight.Bold, color = AlNasserWhite)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("الحضور الفعلي", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f))
                                    Text("86", style = Typography.titleMedium, fontWeight = FontWeight.Bold, color = StateSuccess)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("مرات الغياب", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f))
                                    Text("4", style = Typography.titleMedium, fontWeight = FontWeight.Bold, color = StateWarning)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("الغياب بعذر", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f))
                                    Text("2", style = Typography.titleMedium, fontWeight = FontWeight.Bold, color = StateInfo)
                                }
                            }
                        }
                    }
                }

                // Attendance per course
                item {
                    Text(
                        text = "تفصيل الحضور حسب المقررات",
                        style = Typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserWhite,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                    )
                }

                items(courses) { course ->
                    AttendanceCourseCard(course = course)
                }

                // Regulation Warning Note
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color(0x330E3577),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Outlined.Info, contentDescription = null, tint = AlNasserGold, modifier = Modifier.size(24.dp))
                            Text(
                                text = "تنبيه اللائحة الأكاديمية: يتم توجيه إنذار الحرمان الأول في حال تجاوز نسبة الغياب 15%، والحرمان النهائي من دخول الاختبار عند بلوغ 25%.",
                                style = Typography.bodySmall,
                                color = AlNasserWhite.copy(alpha = 0.8f),
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AttendanceCourseCard(
    course: CourseItem,
    modifier: Modifier = Modifier
) {
    val rate = course.attendancePercentage
    val rateColor = if (rate >= 90) StateSuccess else if (rate >= 80) AlNasserGold else StateError

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = Color(0xD90E3577),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = course.titleAr,
                        style = Typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserWhite
                    )
                    Text(
                        text = "${course.code} • ${course.instructorAr}",
                        style = Typography.labelSmall,
                        color = AlNasserWhite.copy(alpha = 0.6f)
                    )
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = rateColor.copy(alpha = 0.15f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, rateColor.copy(alpha = 0.4f))
                ) {
                    Text(
                        text = "$rate%",
                        style = Typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = rateColor,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            LinearProgressIndicator(
                progress = { rate.toFloat() / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = rateColor,
                trackColor = Color(0x26FFFFFF)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "الحالة: مستمر بدون إنذارات",
                    style = Typography.labelSmall,
                    color = AlNasserWhite.copy(alpha = 0.7f),
                    fontSize = 11.sp
                )
                Text(
                    text = "السماح المتبقي: 4 محاضرات",
                    style = Typography.labelSmall,
                    color = AlNasserGold,
                    fontSize = 11.sp
                )
            }
        }
    }
}
