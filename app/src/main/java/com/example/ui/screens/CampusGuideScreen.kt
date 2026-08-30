package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import com.example.data.model.CampusFacilityItem
import com.example.ui.components.AlNasserTopHeader
import com.example.ui.components.AtmosphericBackground
import com.example.ui.components.GoldButton
import com.example.ui.theme.*
import com.example.ui.viewmodel.AlNasserViewModel

@Composable
fun CampusGuideScreen(
    viewModel: AlNasserViewModel,
    modifier: Modifier = Modifier
) {
    val facilities = viewModel.facilities
    val selectedFacility by viewModel.selectedFacility.collectAsState()

    AtmosphericBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            AlNasserTopHeader(
                titleAr = "دليل مرافق الحرم الجامعي",
                subtitleAr = "المعامل، القاعات، والمكاتب الخدمية",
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
                item {
                    // Campus map notice hero
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .glassHeroCard(),
                        shape = RoundedCornerShape(22.dp),
                        color = Color.Transparent
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .background(AlNasserGold, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Outlined.Apartment, contentDescription = null, tint = AlNasserMidnight, modifier = Modifier.size(28.dp))
                            }
                            Column {
                                Text("المقر الرئيسي - صنعاء، شارع الستين", style = Typography.titleSmall, fontWeight = FontWeight.Bold, color = AlNasserWhite)
                                Text("يضم الحرم 3 مبانٍ رئيسية مزودة بأحدث التجهيزات التقنية والمختبرات الطبية والهندسية المعتمدة.", style = Typography.bodySmall, color = AlNasserWhite.copy(alpha = 0.8f), fontSize = 11.sp)
                            }
                        }
                    }
                }

                items(facilities) { facility ->
                    FacilityCardItem(
                        facility = facility,
                        onClick = { viewModel.selectFacility(facility) }
                    )
                }
            }
        }

        // Facility Detail Dialog
        selectedFacility?.let { fac ->
            FacilityDetailBottomSheet(
                facility = fac,
                onDismiss = { viewModel.selectFacility(null) }
            )
        }
    }
}

@Composable
fun FacilityCardItem(
    facility: CampusFacilityItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = Color(0xD90E3577),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
        modifier = modifier.fillMaxWidth().testTag("facility_${facility.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = facility.nameAr,
                    style = Typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = AlNasserWhite
                )

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0x33F4B51B),
                    border = androidx.compose.foundation.BorderStroke(1.dp, AlNasserGold.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = "${facility.buildingAr} • ${facility.floorAr}",
                        style = Typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserGold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = facility.descriptionAr,
                style = Typography.bodySmall,
                color = AlNasserWhite.copy(alpha = 0.8f),
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(Icons.Outlined.AccessTime, contentDescription = null, tint = AlNasserGold, modifier = Modifier.size(16.dp))
                    Text(facility.workingHoursAr, style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.7f))
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text("عرض الخدمات", style = Typography.labelSmall, color = AlNasserGold, fontWeight = FontWeight.Bold)
                    Icon(Icons.Default.ChevronLeft, contentDescription = null, tint = AlNasserGold, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FacilityDetailBottomSheet(
    facility: CampusFacilityItem,
    onDismiss: () -> Unit
) {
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
            Text(facility.nameAr, style = Typography.titleLarge, fontWeight = FontWeight.Bold, color = AlNasserWhite)
            Text("${facility.buildingAr} • ${facility.floorAr} • غرفة ${facility.roomNumber}", style = Typography.bodySmall, color = AlNasserGold)

            Spacer(modifier = Modifier.height(12.dp))

            Text(facility.descriptionAr, style = Typography.bodyMedium, color = AlNasserWhite.copy(alpha = 0.9f))

            Spacer(modifier = Modifier.height(14.dp))

            Text("الخدمات المتاحة والتجهيزات:", style = Typography.titleSmall, fontWeight = FontWeight.Bold, color = AlNasserGold)
            Spacer(modifier = Modifier.height(6.dp))

            facility.primaryServices.forEach { s ->
                Row(
                    modifier = Modifier.padding(vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.Check, contentDescription = null, tint = StateSuccess, modifier = Modifier.size(16.dp))
                    Text(s, style = Typography.bodySmall, color = AlNasserWhite)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0x26FFFFFF),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Outlined.Phone, contentDescription = null, tint = AlNasserGold)
                    Column {
                        Text("التحويلة الهاتفية الداخلية:", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.6f))
                        Text("تحويلة: ${facility.phoneExt}", style = Typography.bodySmall, color = AlNasserWhite, fontWeight = FontWeight.Bold)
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
