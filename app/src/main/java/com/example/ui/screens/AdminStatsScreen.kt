package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.AlNasserTopHeader
import com.example.ui.components.AtmosphericBackground
import com.example.ui.components.MetricStatCard
import com.example.ui.theme.*
import com.example.ui.viewmodel.AlNasserViewModel

@Composable
fun AdminStatsScreen(
    viewModel: AlNasserViewModel,
    modifier: Modifier = Modifier
) {
    val currentUser by viewModel.currentUser.collectAsState()

    AtmosphericBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            AlNasserTopHeader(
                titleAr = "لوحة إدارة النظام والبيانات",
                subtitleAr = "إحصائيات المنظومة الجامعية والمستخدمين",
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
                // Main Server Status Card
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .glassHeroCard(),
                        shape = RoundedCornerShape(22.dp),
                        color = Color.Transparent
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(12.dp)
                                            .background(StateSuccess, CircleShape)
                                    )
                                    Text("خوادم جامعة الناصر متصلة", style = Typography.titleSmall, fontWeight = FontWeight.Bold, color = AlNasserWhite)
                                }

                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = StateSuccessBg
                                ) {
                                    Text("Uptime 99.98%", style = Typography.labelSmall, color = StateSuccess, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                MetricStatCard(
                                    titleAr = "الطلاب النشطين",
                                    value = "4,820",
                                    subValue = "+140 اليوم",
                                    icon = Icons.Outlined.People,
                                    accentColor = AlNasserGold,
                                    modifier = Modifier.weight(1f)
                                )
                                MetricStatCard(
                                    titleAr = "طلبات المعاملات",
                                    value = "186",
                                    subValue = "88% معالجة",
                                    icon = Icons.Outlined.Assignment,
                                    accentColor = StateSuccess,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }

                // College Enrollments Breakdown
                item {
                    Text(
                        text = "إحصائيات التسجيل حسب الكليات",
                        style = Typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserWhite,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                    )
                }

                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color(0xD90E3577),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            CollegeStatRow(name = "كلية الهندسة وعلوم الحاسوب", count = "1,640 طالب", percent = 0.35f, color = AlNasserGold)
                            CollegeStatRow(name = "كلية العلوم الطبية والصيدلة", count = "1,820 طالب", percent = 0.40f, color = StateSuccess)
                            CollegeStatRow(name = "كلية العلوم الإدارية والمالية", count = "980 طالب", percent = 0.20f, color = Color(0xFF38BDF8))
                            CollegeStatRow(name = "كلية العلوم الإنسانية واللغات", count = "380 طالب", percent = 0.05f, color = Color(0xFFA855F7))
                        }
                    }
                }

                // Security & Audit Log Summary
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color(0xD90A295E),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("سجل النشاط والأمان الأكاديمي:", style = Typography.titleSmall, fontWeight = FontWeight.Bold, color = AlNasserGold)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("• تم إجراء النسخ الاحتياطي لقاعدة بيانات الطلاب بنجاح (اليوم 04:00 ص)", style = Typography.bodySmall, color = AlNasserWhite.copy(alpha = 0.8f))
                            Text("• تم اعتماد درجات الفصل الأول لقسم IT بواسطة المشرف الأكاديمي", style = Typography.bodySmall, color = AlNasserWhite.copy(alpha = 0.8f))
                            Text("• معدل زمن استجابة الذكاء الاصطناعي الأكاديمي: 420ms", style = Typography.bodySmall, color = AlNasserWhite.copy(alpha = 0.8f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CollegeStatRow(
    name: String,
    count: String,
    percent: Float,
    color: Color
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(name, style = Typography.bodySmall, color = AlNasserWhite, fontWeight = FontWeight.Medium)
            Text(count, style = Typography.labelSmall, color = color, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { percent },
            modifier = Modifier.fillMaxWidth().height(6.dp),
            color = color,
            trackColor = Color(0x26FFFFFF)
        )
    }
}
