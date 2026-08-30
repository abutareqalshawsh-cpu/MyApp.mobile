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
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.SpecializationInfo
import com.example.ui.components.AlNasserTopHeader
import com.example.ui.components.AtmosphericBackground
import com.example.ui.components.GlassCardContainer
import com.example.ui.components.GoldButton
import com.example.ui.theme.*
import com.example.ui.viewmodel.AlNasserViewModel

@Composable
fun TuitionCalculatorScreen(
    viewModel: AlNasserViewModel,
    modifier: Modifier = Modifier
) {
    val specializations = viewModel.specializations
    val selectedSpec by viewModel.selectedSpec.collectAsState()
    val highSchoolRateStr by viewModel.highSchoolPercentage.collectAsState()
    val hasHonorsDiscount by viewModel.hasHonorsDiscount.collectAsState()
    val hasSiblingDiscount by viewModel.hasSiblingDiscount.collectAsState()

    var useUSD by remember { mutableStateOf(false) }

    val spec = selectedSpec ?: specializations.first()
    val studentRate = highSchoolRateStr.toDoubleOrNull() ?: 80.0
    val isEligible = studentRate >= spec.minHighSchoolRate

    // Tuition Calculations
    val baseTuition = if (useUSD) spec.annualTuitionUSD else spec.annualTuitionYER
    val discountPercent = (if (hasHonorsDiscount && studentRate >= 85) 10 else 0) + (if (hasSiblingDiscount) 10 else 0)
    val discountAmount = baseTuition * (discountPercent / 100.0)
    val netTuition = baseTuition - discountAmount
    val regFee = if (useUSD) spec.registrationFeeYER / 530.0 else spec.registrationFeeYER

    AtmosphericBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            AlNasserTopHeader(
                titleAr = "حاسبة الرسوم ودليل القبول",
                subtitleAr = "استكشاف التخصصات وحساب الأقساط",
                showBackButton = false,
                role = viewModel.currentUser.collectAsState().value.role
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(top = 4.dp, bottom = 100.dp)
            ) {
                // Specialization Selector
                item {
                    Text(
                        text = "اختر التخصص الجامعي:",
                        style = Typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserWhite
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(specializations) { s ->
                            val isSelected = s.id == spec.id
                            Surface(
                                onClick = { viewModel.selectSpecialization(s) },
                                shape = RoundedCornerShape(14.dp),
                                color = if (isSelected) AlNasserGold else Color(0x26FFFFFF),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    if (isSelected) AlNasserLightGold else Color(0x33FFFFFF)
                                )
                            ) {
                                Text(
                                    text = s.nameAr,
                                    style = Typography.labelMedium,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) AlNasserMidnight else AlNasserWhite,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }

                // High School Rate input & Eligibility check
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color(0xD90E3577),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = spec.nameAr,
                                        style = Typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = AlNasserWhite
                                    )
                                    Text(
                                        text = "${spec.collegeAr} • ${spec.studyYears} سنوات (${spec.totalCredits} ساعة)",
                                        style = Typography.bodySmall,
                                        color = AlNasserGold
                                    )
                                }

                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (isEligible) StateSuccessBg else StateErrorBg,
                                    border = androidx.compose.foundation.BorderStroke(1.dp, if (isEligible) StateSuccess else StateError)
                                ) {
                                    Text(
                                        text = if (isEligible) "مؤهل للقبول ✓" else "المعدل أقل من المطلوب",
                                        style = Typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isEligible) StateSuccess else StateError,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OutlinedTextField(
                                    value = highSchoolRateStr,
                                    onValueChange = { viewModel.setHighSchoolRate(it) },
                                    label = { Text("معدلك في الثانوية العامة (%)", color = AlNasserWhite.copy(alpha = 0.8f)) },
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    singleLine = true,
                                    shape = RoundedCornerShape(14.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedTextColor = AlNasserWhite,
                                        unfocusedTextColor = AlNasserWhite,
                                        focusedBorderColor = AlNasserGold,
                                        unfocusedBorderColor = Color(0x33FFFFFF),
                                        focusedContainerColor = Color(0x1A000000),
                                        unfocusedContainerColor = Color(0x1A000000)
                                    ),
                                    modifier = Modifier.weight(1f)
                                )

                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = Color(0x26000000),
                                    modifier = Modifier.padding(top = 6.dp)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text("الحد الأدنى", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f), fontSize = 10.sp)
                                        Text("${spec.minHighSchoolRate}%", style = Typography.titleMedium, fontWeight = FontWeight.Bold, color = AlNasserGold)
                                    }
                                }
                            }
                        }
                    }
                }

                // Calculator Settings (Currency & Discounts)
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color(0xD90A295E),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("العملة المعتمدة للحساب:", style = Typography.labelMedium, color = AlNasserWhite)
                                Row {
                                    TextButton(onClick = { useUSD = false }) {
                                        Text("ريال يمني (YER)", color = if (!useUSD) AlNasserGold else AlNasserWhite.copy(alpha = 0.5f), fontWeight = FontWeight.Bold)
                                    }
                                    TextButton(onClick = { useUSD = true }) {
                                        Text("دولار (USD)", color = if (useUSD) AlNasserGold else AlNasserWhite.copy(alpha = 0.5f), fontWeight = FontWeight.Bold)
                                    }
                                }
                            }

                            HorizontalDivider(color = Color(0x1FFFFFFF), thickness = 1.dp)
                            Spacer(modifier = Modifier.height(10.dp))

                            Text("المنح والخصومات المستحقة:", style = Typography.labelMedium, color = AlNasserGold, fontWeight = FontWeight.Bold)

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("خصم التفوق الأكاديمي (10% لمعدل ≥ 85%)", style = Typography.bodySmall, color = AlNasserWhite)
                                Switch(
                                    checked = hasHonorsDiscount,
                                    onCheckedChange = { viewModel.toggleHonorsDiscount(it) },
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = AlNasserMidnight,
                                        checkedTrackColor = AlNasserGold
                                    )
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("خصم الأخوة المسجلين بالجامعة (10%)", style = Typography.bodySmall, color = AlNasserWhite)
                                Switch(
                                    checked = hasSiblingDiscount,
                                    onCheckedChange = { viewModel.toggleSiblingDiscount(it) },
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = AlNasserMidnight,
                                        checkedTrackColor = AlNasserGold
                                    )
                                )
                            }
                        }
                    }
                }

                // Final Cost & Installment Plan Hero
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .glassHeroCard(),
                        shape = RoundedCornerShape(24.dp),
                        color = Color.Transparent
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text("خطة الرسوم والأقساط السنوية المقترحة", style = Typography.titleMedium, fontWeight = FontWeight.Bold, color = AlNasserWhite)

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text("صافي الرسوم بعد الخصم ($discountPercent%):", style = Typography.bodySmall, color = AlNasserWhite.copy(alpha = 0.8f))
                                    Text(
                                        text = if (useUSD) "$${netTuition.toInt()}" else "${String.format("%,d", netTuition.toLong())} ريال",
                                        style = Typography.displayMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = AlNasserGold
                                    )
                                }

                                Column(horizontalAlignment = Alignment.End) {
                                    Text("رسوم التسجيل وفتح الملف:", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.7f))
                                    Text(
                                        text = if (useUSD) "$${regFee.toInt()}" else "${String.format("%,d", regFee.toLong())} ريال",
                                        style = Typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = AlNasserWhite
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))
                            HorizontalDivider(color = Color(0x26FFFFFF), thickness = 1.dp)
                            Spacer(modifier = Modifier.height(12.dp))

                            Text("توزيع الأقساط الدراسية (3 دفعات):", style = Typography.labelMedium, fontWeight = FontWeight.Bold, color = AlNasserWhite)
                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0x33071C42))
                                    .padding(10.dp),
                                horizontalArrangement = Arrangement.SpaceAround
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("الدفعة 1 (30%)", style = Typography.labelSmall, color = AlNasserGold, fontWeight = FontWeight.Bold)
                                    Text(if (useUSD) "$${(netTuition * 0.3).toInt()}" else "${String.format("%,d", (netTuition * 0.3).toLong())}", style = Typography.bodySmall, color = AlNasserWhite)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("الدفعة 2 (30%)", style = Typography.labelSmall, color = AlNasserGold, fontWeight = FontWeight.Bold)
                                    Text(if (useUSD) "$${(netTuition * 0.3).toInt()}" else "${String.format("%,d", (netTuition * 0.3).toLong())}", style = Typography.bodySmall, color = AlNasserWhite)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("الدفعة 3 (40%)", style = Typography.labelSmall, color = AlNasserGold, fontWeight = FontWeight.Bold)
                                    Text(if (useUSD) "$${(netTuition * 0.4).toInt()}" else "${String.format("%,d", (netTuition * 0.4).toLong())}", style = Typography.bodySmall, color = AlNasserWhite)
                                }
                            }
                        }
                    }
                }

                // Required Documents List
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color(0xD90D3375),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("الوثائق المطلوبة لاستكمال القبول:", style = Typography.titleSmall, fontWeight = FontWeight.Bold, color = AlNasserGold)
                            Spacer(modifier = Modifier.height(8.dp))
                            spec.requiredDocuments.forEach { doc ->
                                Row(
                                    modifier = Modifier.padding(vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = StateSuccess, modifier = Modifier.size(16.dp))
                                    Text(doc, style = Typography.bodySmall, color = AlNasserWhite.copy(alpha = 0.9f))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
