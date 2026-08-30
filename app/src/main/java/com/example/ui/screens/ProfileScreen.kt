package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.UserProfile
import com.example.ui.components.AlNasserTopHeader
import com.example.ui.components.AtmosphericBackground
import com.example.ui.components.GlassOutlineButton
import com.example.ui.theme.*
import com.example.ui.viewmodel.AlNasserViewModel
import com.example.ui.viewmodel.MainScreen

@Composable
fun ProfileScreen(
    viewModel: AlNasserViewModel,
    onNavigateTo: (MainScreen) -> Unit,
    modifier: Modifier = Modifier
) {
    val currentUser by viewModel.currentUser.collectAsState()
    var biometricEnabled by remember { mutableStateOf(true) }
    var notificationsEnabled by remember { mutableStateOf(true) }
    var showProjectCreditsDialog by remember { mutableStateOf(false) }

    AtmosphericBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            AlNasserTopHeader(
                titleAr = "الملف الجامعي الرقمي",
                subtitleAr = "البطاقة الجامعية والإعدادات",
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
                // Digital Student ID Card
                item {
                    DigitalIdCard(profile = currentUser)
                }

                // Project & Graduation System Info
                item {
                    Surface(
                        onClick = { showProjectCreditsDialog = true },
                        shape = RoundedCornerShape(20.dp),
                        color = Color(0xD90E3577),
                        border = androidx.compose.foundation.BorderStroke(1.dp, AlNasserGold.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth().testTag("card_project_credits")
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .background(AlNasserGold, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.School, contentDescription = null, tint = AlNasserMidnight, modifier = Modifier.size(24.dp))
                            }

                            Column(modifier = Modifier.weight(1f)) {
                                Text("مشروع التخرج: المساعد الجامعي الذكي", style = Typography.titleSmall, fontWeight = FontWeight.Bold, color = AlNasserWhite)
                                Text("فريق البحث والتطوير: زياد الشاوش وزملاؤه • إشراف كلية الهندسة", style = Typography.bodySmall, color = AlNasserGold, fontSize = 11.sp)
                            }

                            Icon(Icons.Default.ChevronLeft, contentDescription = null, tint = AlNasserGold)
                        }
                    }
                }

                // Settings List
                item {
                    Text(
                        text = "إعدادات الحساب والأمان",
                        style = Typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserWhite,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                    )
                }

                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color(0xD90A295E),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            SettingToggleRow(
                                title = "تسجيل الدخول بالبصمة / FaceID",
                                subtitle = "حماية الوصول للبيانات الأكاديمية",
                                icon = Icons.Outlined.Fingerprint,
                                checked = biometricEnabled,
                                onCheckedChange = { biometricEnabled = it }
                            )

                            HorizontalDivider(color = Color(0x1AFFFFFF), thickness = 1.dp, modifier = Modifier.padding(vertical = 10.dp))

                            SettingToggleRow(
                                title = "الإشعارات والتنبيهات المباشرة",
                                subtitle = "تنبيهات المحاضرات والنتائج الفورية",
                                icon = Icons.Outlined.NotificationsActive,
                                checked = notificationsEnabled,
                                onCheckedChange = { notificationsEnabled = it }
                            )

                            HorizontalDivider(color = Color(0x1AFFFFFF), thickness = 1.dp, modifier = Modifier.padding(vertical = 10.dp))

                            SettingActionRow(
                                title = "لغة التطبيق",
                                value = "العربية (اليمن)",
                                icon = Icons.Outlined.Language,
                                onClick = {}
                            )

                            HorizontalDivider(color = Color(0x1AFFFFFF), thickness = 1.dp, modifier = Modifier.padding(vertical = 10.dp))

                            SettingActionRow(
                                title = "الشروط واللوائح الأكاديمية",
                                value = "دليل الطالب 2026",
                                icon = Icons.Outlined.MenuBook,
                                onClick = {}
                            )
                        }
                    }
                }

                // Logout Button
                item {
                    Spacer(modifier = Modifier.height(6.dp))
                    GlassOutlineButton(
                        text = "تسجيل الخروج من الحساب",
                        icon = Icons.Default.Logout,
                        onClick = {
                            viewModel.navigateTo(MainScreen.LOGIN)
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        // Project Team Dialog
        if (showProjectCreditsDialog) {
            AlertDialog(
                onDismissRequest = { showProjectCreditsDialog = false },
                title = {
                    Text("مشروع نظام المساعد الجامعي الذكي", style = Typography.titleLarge, fontWeight = FontWeight.Bold, color = AlNasserWhite)
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("جامعة الناصر - الجمهورية اليمنية", style = Typography.labelMedium, color = AlNasserGold, fontWeight = FontWeight.Bold)
                        Text("كلية الهندسة وعلوم الحاسوب - قسم تقنية المعلومات (IT)", style = Typography.bodySmall, color = AlNasserWhite.copy(alpha = 0.8f))
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("فريق إعداد وتطوير المنظومة:", style = Typography.titleSmall, color = AlNasserWhite, fontWeight = FontWeight.Bold)
                        Text("1. زياد راجح أحمد علي الشاوش (رقم أكاديمي: 202310452)", style = Typography.bodySmall, color = AlNasserWhite)
                        Text("2. هشام محمد علي الجعفري", style = Typography.bodySmall, color = AlNasserWhite)
                        Text("3. عمار ياسر أحمد الحمادي", style = Typography.bodySmall, color = AlNasserWhite)
                        Text("4. مجاهد عبدالرحمن حمود الشامي", style = Typography.bodySmall, color = AlNasserWhite)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("الإصدار: 2.6.0 (2026 Liquid Glass Architecture)", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.5f))
                    }
                },
                confirmButton = {
                    TextButton(onClick = { showProjectCreditsDialog = false }) {
                        Text("حسناً", color = AlNasserGold, fontWeight = FontWeight.Bold)
                    }
                },
                containerColor = AlNasserDarkBlue,
                shape = RoundedCornerShape(22.dp)
            )
        }
    }
}

@Composable
fun DigitalIdCard(
    profile: UserProfile,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .glassHeroCard(),
        shape = RoundedCornerShape(26.dp),
        color = Color.Transparent
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            // Top card bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_alnasser_logo),
                        contentDescription = null,
                        modifier = Modifier.size(34.dp).clip(CircleShape)
                    )
                    Column {
                        Text("جامعة الناصر", style = Typography.labelMedium, fontWeight = FontWeight.Bold, color = AlNasserWhite)
                        Text("AL-NASSER UNIVERSITY", style = Typography.labelSmall, color = AlNasserGold, fontSize = 9.sp)
                    }
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0x33F4B51B),
                    border = androidx.compose.foundation.BorderStroke(1.dp, AlNasserGold.copy(alpha = 0.6f))
                ) {
                    Text(
                        text = "بطاقة طالب جامعي",
                        style = Typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserGold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Student Photo & Info
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0x33071C42))
                        .border(1.5.dp, AlNasserGold, RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_alnasser_logo),
                        contentDescription = profile.fullNameAr,
                        modifier = Modifier.size(68.dp).clip(RoundedCornerShape(14.dp))
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = profile.fullNameAr,
                        style = Typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserWhite
                    )
                    Text(
                        text = "الرقم الجامعي: ${profile.studentId}",
                        style = Typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = AlNasserGold
                    )
                    Text(
                        text = "${profile.collegeAr} • ${profile.majorAr}",
                        style = Typography.labelSmall,
                        color = AlNasserWhite.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "المستوى: ${profile.academicLevel}",
                        style = Typography.labelSmall,
                        color = AlNasserWhite.copy(alpha = 0.6f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = Color(0x26FFFFFF), thickness = 1.dp)
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("الرقم القومي: 01010349281", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f), fontSize = 10.sp)
                    Text("صالحة حتى: نهاية 2027", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f), fontSize = 10.sp)
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0x33FFFFFF),
                    modifier = Modifier.padding(2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Outlined.QrCode, contentDescription = null, tint = AlNasserGold, modifier = Modifier.size(16.dp))
                        Text("QR مفعّل", style = Typography.labelSmall, color = AlNasserWhite, fontSize = 10.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun SettingToggleRow(
    title: String,
    subtitle: String,
    icon: ImageVector,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = AlNasserGold, modifier = Modifier.size(22.dp))
            Column {
                Text(title, style = Typography.titleSmall, color = AlNasserWhite, fontWeight = FontWeight.SemiBold)
                Text(subtitle, style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f))
            }
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = AlNasserMidnight,
                checkedTrackColor = AlNasserGold
            )
        )
    }
}

@Composable
fun SettingActionRow(
    title: String,
    value: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = AlNasserGold, modifier = Modifier.size(22.dp))
            Text(title, style = Typography.titleSmall, color = AlNasserWhite, fontWeight = FontWeight.SemiBold)
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(value, style = Typography.labelMedium, color = AlNasserGold)
            Icon(Icons.Default.ChevronLeft, contentDescription = null, tint = AlNasserWhite.copy(alpha = 0.5f))
        }
    }
}
