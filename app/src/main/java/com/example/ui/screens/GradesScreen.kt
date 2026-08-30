package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.SemesterGrade
import com.example.ui.components.AlNasserTopHeader
import com.example.ui.components.AtmosphericBackground
import com.example.ui.components.GlassCardContainer
import com.example.ui.theme.*
import com.example.ui.viewmodel.AlNasserViewModel

@Composable
fun GradesScreen(
    viewModel: AlNasserViewModel,
    modifier: Modifier = Modifier
) {
    val currentUser by viewModel.currentUser.collectAsState()
    val grades = viewModel.semesterGrades

    AtmosphericBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            AlNasserTopHeader(
                titleAr = "السجل الأكاديمي والدرجات",
                subtitleAr = "كلية الهندسة وعلوم الحاسوب • IT",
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
                // GPA Summary Hero Card
                item {
                    GpaHeroCard(
                        cumulativeGpa = currentUser.gpa,
                        semesterGpa = 3.92,
                        completedCredits = currentUser.completedCredits,
                        totalCredits = currentUser.totalRequiredCredits
                    )
                }

                // Course Grades Breakdown
                item {
                    Text(
                        text = "تفصيل درجات الفصل الحالي",
                        style = Typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserWhite,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                    )
                }

                items(grades) { grade ->
                    GradeItemCard(grade = grade)
                }

                // Academic Honors Badge info
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color(0x33F4B51B),
                        border = androidx.compose.foundation.BorderStroke(1.dp, AlNasserGold.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .background(AlNasserGold, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.MilitaryTech, contentDescription = null, tint = AlNasserMidnight)
                            }
                            Column {
                                Text(
                                    text = "مرتبة الشرف الأكاديمية الأولى",
                                    style = Typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = AlNasserGold
                                )
                                Text(
                                    text = "معدلك التراكمي (3.88) يؤهلك لمرتبة الشرف والمنحة الجزئية للتفوق الأكاديمي.",
                                    style = Typography.bodySmall,
                                    color = AlNasserWhite.copy(alpha = 0.85f),
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GpaHeroCard(
    cumulativeGpa: Double,
    semesterGpa: Double,
    completedCredits: Int,
    totalCredits: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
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
                    Text(
                        text = "المعدل التراكمي العام (CGPA)",
                        style = Typography.bodySmall,
                        color = AlNasserWhite.copy(alpha = 0.75f)
                    )
                    Row(
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = String.format("%.2f", cumulativeGpa),
                            style = Typography.displayMedium,
                            fontWeight = FontWeight.Bold,
                            color = AlNasserGold
                        )
                        Text(
                            text = "/ 4.00",
                            style = Typography.titleMedium,
                            color = AlNasserWhite.copy(alpha = 0.7f),
                            modifier = Modifier.padding(bottom = 6.dp)
                        )
                    }
                    Text(
                        text = "التقدير العام: مـمـتـاز مع مرتبة الشرف",
                        style = Typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = StateSuccess
                    )
                }

                // Semester GPA circle
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(0x33071C42))
                        .border(1.dp, Color(0x33FFFFFF), RoundedCornerShape(18.dp))
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = "معدل الفصل",
                        style = Typography.labelSmall,
                        color = AlNasserWhite.copy(alpha = 0.7f),
                        fontSize = 10.sp
                    )
                    Text(
                        text = "$semesterGpa",
                        style = Typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserWhite
                    )
                    Text(
                        text = "A+",
                        style = Typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserGold
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))
            HorizontalDivider(color = Color(0x26FFFFFF), thickness = 1.dp)
            Spacer(modifier = Modifier.height(14.dp))

            // Progress towards graduation
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "إنجاز متطلبات التخرج",
                    style = Typography.labelSmall,
                    color = AlNasserWhite.copy(alpha = 0.8f)
                )
                Text(
                    text = "$completedCredits من $totalCredits ساعة معتمدة (${(completedCredits * 100) / totalCredits}%)",
                    style = Typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = AlNasserGold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            LinearProgressIndicator(
                progress = { completedCredits.toFloat() / totalCredits.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = AlNasserGold,
                trackColor = Color(0x33FFFFFF)
            )
        }
    }
}

@Composable
fun GradeItemCard(
    grade: SemesterGrade,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0x33F4B51B)
                    ) {
                        Text(
                            text = grade.courseCode,
                            style = Typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = AlNasserGold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Text(
                        text = grade.courseTitle,
                        style = Typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserWhite
                    )
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = when (grade.letterGrade) {
                        "A+", "A" -> StateSuccessBg
                        "A-", "B+" -> Color(0x333B82F6)
                        else -> StateWarningBg
                    },
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        when (grade.letterGrade) {
                            "A+", "A" -> StateSuccess.copy(alpha = 0.5f)
                            "A-", "B+" -> StateInfo.copy(alpha = 0.5f)
                            else -> StateWarning.copy(alpha = 0.5f)
                        }
                    )
                ) {
                    Text(
                        text = "${grade.letterGrade} (${grade.totalScore.toInt()}%)",
                        style = Typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = when (grade.letterGrade) {
                            "A+", "A" -> StateSuccess
                            "A-", "B+" -> StateInfo
                            else -> StateWarning
                        },
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Breakdown (Midterm, Coursework, Final)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0x26000000))
                    .padding(10.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("النصفي (20)", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f), fontSize = 10.sp)
                    Text("${grade.midExam}", style = Typography.labelMedium, fontWeight = FontWeight.Bold, color = AlNasserWhite)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("أعمال السنة (20)", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f), fontSize = 10.sp)
                    Text("${grade.coursework}", style = Typography.labelMedium, fontWeight = FontWeight.Bold, color = AlNasserWhite)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("النهائي (60)", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f), fontSize = 10.sp)
                    Text("${grade.finalExam}", style = Typography.labelMedium, fontWeight = FontWeight.Bold, color = AlNasserWhite)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("النقاط (4.0)", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f), fontSize = 10.sp)
                    Text("${grade.gradePoints}", style = Typography.labelMedium, fontWeight = FontWeight.Bold, color = AlNasserGold)
                }
            }
        }
    }
}
