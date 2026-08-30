package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.UserRole
import com.example.ui.components.AtmosphericBackground
import com.example.ui.components.GlassCardContainer
import com.example.ui.components.GoldButton
import com.example.ui.theme.*

@Composable
fun LoginScreen(
    onLoginSuccess: (UserRole) -> Unit,
    modifier: Modifier = Modifier
) {
    var studentId by remember { mutableStateOf("202310452") }
    var password by remember { mutableStateOf("••••••••") }
    var passwordVisible by remember { mutableStateOf(false) }
    var rememberMe by remember { mutableStateOf(true) }
    var selectedRole by remember { mutableStateOf(UserRole.STUDENT) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    AtmosphericBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Header Logo & University Identity
            Box(
                modifier = Modifier
                    .size(86.dp)
                    .clip(CircleShape)
                    .background(Color(0xD90B2E6B))
                    .border(2.dp, AlNasserGold, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_alnasser_logo),
                    contentDescription = "شعار جامعة الناصر",
                    modifier = Modifier
                        .size(76.dp)
                        .clip(CircleShape)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "جـامـعـة الـنـاصـر",
                style = Typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = AlNasserWhite
            )

            Text(
                text = "بوابة المساعد الجامعي والخدمات الإلكترونية",
                style = Typography.bodySmall,
                color = AlNasserWhite.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Role Selector Segmented Control
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color(0xD9071C42),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    UserRole.values().forEach { role ->
                        val isSelected = selectedRole == role
                        val backgroundMod = if (isSelected) {
                            Modifier.background(
                                Brush.horizontalGradient(
                                    listOf(AlNasserDarkBlue, AlNasserPrimaryBlue)
                                ),
                                RoundedCornerShape(14.dp)
                            )
                        } else {
                            Modifier.background(Color.Transparent, RoundedCornerShape(14.dp))
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .then(backgroundMod)
                                .border(
                                    width = if (isSelected) 1.dp else 0.dp,
                                    color = if (isSelected) AlNasserGold else Color.Transparent,
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .clickable {
                                    selectedRole = role
                                    studentId = when (role) {
                                        UserRole.STUDENT -> "202310452"
                                        UserRole.STAFF -> "STAFF-9021"
                                        UserRole.ADMIN -> "ADM-001"
                                    }
                                }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = role.labelAr,
                                style = Typography.labelMedium,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) AlNasserGold else AlNasserWhite.copy(alpha = 0.6f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Translucent Glass Login Card
            GlassCardContainer(
                modifier = Modifier.fillMaxWidth(),
                hasGoldBorder = true
            ) {
                Text(
                    text = "تسجيل الدخول للمنظومة",
                    style = Typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = AlNasserWhite
                )

                Text(
                    text = when (selectedRole) {
                        UserRole.STUDENT -> "أدخل الرقم الأكاديمي وكلمة المرور الخاصة بالطالب"
                        UserRole.STAFF -> "تسجيل دخول أعضاء هيئة التدريس وشؤون القبول"
                        UserRole.ADMIN -> "لوحة التحكم وإدارة النظام الأكاديمي"
                    },
                    style = Typography.bodySmall,
                    color = AlNasserWhite.copy(alpha = 0.7f),
                    modifier = Modifier.padding(top = 4.dp, bottom = 18.dp)
                )

                // ID input
                OutlinedTextField(
                    value = studentId,
                    onValueChange = { studentId = it },
                    label = {
                        Text(
                            text = if (selectedRole == UserRole.STUDENT) "الرقم الجامعي / اسم المستخدم" else "المعرف الوظيفي",
                            color = AlNasserWhite.copy(alpha = 0.8f)
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Badge,
                            contentDescription = null,
                            tint = AlNasserGold
                        )
                    },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = AlNasserWhite,
                        unfocusedTextColor = AlNasserWhite,
                        focusedBorderColor = AlNasserGold,
                        unfocusedBorderColor = Color(0x40FFFFFF),
                        focusedContainerColor = Color(0x1A000000),
                        unfocusedContainerColor = Color(0x1A000000)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_student_id")
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Password input
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("كلمة المرور", color = AlNasserWhite.copy(alpha = 0.8f)) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Lock,
                            contentDescription = null,
                            tint = AlNasserGold
                        )
                    },
                    trailingIcon = {
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(
                                imageVector = if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                contentDescription = null,
                                tint = AlNasserWhite.copy(alpha = 0.7f)
                            )
                        }
                    },
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = AlNasserWhite,
                        unfocusedTextColor = AlNasserWhite,
                        focusedBorderColor = AlNasserGold,
                        unfocusedBorderColor = Color(0x40FFFFFF),
                        focusedContainerColor = Color(0x1A000000),
                        unfocusedContainerColor = Color(0x1A000000)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_password")
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Remember Me & Forgot Password Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = rememberMe,
                            onCheckedChange = { rememberMe = it },
                            colors = CheckboxDefaults.colors(
                                checkedColor = AlNasserGold,
                                checkmarkColor = AlNasserMidnight,
                                uncheckedColor = Color(0x80FFFFFF)
                            )
                        )
                        Text(
                            text = "تذكر بياناتي",
                            style = Typography.bodySmall,
                            color = AlNasserWhite.copy(alpha = 0.85f)
                        )
                    }

                    TextButton(onClick = { /* Demo handler */ }) {
                        Text(
                            text = "نسيت كلمة المرور؟",
                            style = Typography.bodySmall,
                            color = AlNasserGold,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                if (errorMessage != null) {
                    Text(
                        text = errorMessage ?: "",
                        style = Typography.bodySmall,
                        color = StateError,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Submit Button
                GoldButton(
                    text = "دخول إلى الحساب الجامعي",
                    icon = Icons.Default.Login,
                    onClick = {
                        if (studentId.isNotBlank()) {
                            onLoginSuccess(selectedRole)
                        } else {
                            errorMessage = "يرجى إدخال الرقم الجامعي بشكل صحيح"
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("btn_login_submit")
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Quick Info & Contact Footer
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color(0x26000000),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x1FFFFFFF)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.HelpOutline,
                        contentDescription = null,
                        tint = AlNasserGold,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = "للمساعدة الأكاديمية أو الدعم الفني: تواصل مع شؤون الطلاب أو عبر الرقم الموحد 8000022",
                        style = Typography.bodySmall,
                        color = AlNasserWhite.copy(alpha = 0.75f),
                        fontSize = 11.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
