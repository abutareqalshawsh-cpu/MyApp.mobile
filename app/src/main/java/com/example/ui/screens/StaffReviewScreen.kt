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
import com.example.data.model.AdminRequestItem
import com.example.data.model.RequestStatus
import com.example.ui.components.AlNasserTopHeader
import com.example.ui.components.AtmosphericBackground
import com.example.ui.components.GoldButton
import com.example.ui.components.StatusPill
import com.example.ui.theme.*
import com.example.ui.viewmodel.AlNasserViewModel

@Composable
fun StaffReviewScreen(
    viewModel: AlNasserViewModel,
    modifier: Modifier = Modifier
) {
    val requests by viewModel.adminRequests.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()
    var selectedRequestForDecision by remember { mutableStateOf<AdminRequestItem?>(null) }

    AtmosphericBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            AlNasserTopHeader(
                titleAr = "لوحة الموظف وشؤون الطلاب",
                subtitleAr = "مراجعة واعتماد طلبات الطلاب والتظلمات",
                showBackButton = false,
                role = currentUser.role
            )

            // Staff Stats Banner
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
                    .glassHeroCard(),
                shape = RoundedCornerShape(20.dp),
                color = Color.Transparent
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("إجمالي الطلبات", style = Typography.labelSmall, color = AlNasserWhite.copy(alpha = 0.7f))
                        Text("${requests.size}", style = Typography.titleLarge, fontWeight = FontWeight.Bold, color = AlNasserWhite)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("قيد الانتظار", style = Typography.labelSmall, color = StateWarning)
                        Text("${requests.count { it.status == RequestStatus.PENDING }}", style = Typography.titleLarge, fontWeight = FontWeight.Bold, color = StateWarning)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("تمت المعالجة", style = Typography.labelSmall, color = StateSuccess)
                        Text("${requests.count { it.status == RequestStatus.APPROVED }}", style = Typography.titleLarge, fontWeight = FontWeight.Bold, color = StateSuccess)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(top = 4.dp, bottom = 100.dp)
            ) {
                items(requests) { req ->
                    StaffRequestCard(
                        request = req,
                        onActionClick = { selectedRequestForDecision = req }
                    )
                }
            }
        }

        // Staff Decision Dialog
        selectedRequestForDecision?.let { req ->
            StaffDecisionDialog(
                request = req,
                onConfirm = { status, note ->
                    viewModel.updateStaffRequestDecision(req.id, status, note)
                    selectedRequestForDecision = null
                },
                onDismiss = { selectedRequestForDecision = null }
            )
        }
    }
}

@Composable
fun StaffRequestCard(
    request: AdminRequestItem,
    onActionClick: () -> Unit,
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
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "طلب رقم: ${request.id}",
                        style = Typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserGold
                    )
                    Text(
                        text = "• ${request.type.titleAr}",
                        style = Typography.labelSmall,
                        color = AlNasserWhite.copy(alpha = 0.7f)
                    )
                }

                StatusPill(text = request.status.titleAr, status = request.status)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(request.title, style = Typography.titleSmall, fontWeight = FontWeight.Bold, color = AlNasserWhite)
            Spacer(modifier = Modifier.height(4.dp))
            Text(request.description, style = Typography.bodySmall, color = AlNasserWhite.copy(alpha = 0.8f))

            if (request.staffNote != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "التوجيه السابق: ${request.staffNote}",
                    style = Typography.labelSmall,
                    color = AlNasserGold,
                    fontSize = 11.sp
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = onActionClick,
                colors = ButtonDefaults.buttonColors(containerColor = AlNasserGold),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().height(42.dp)
            ) {
                Text("اتخاذ إجراء ومراجعة المعاملة", color = AlNasserMidnight, fontWeight = FontWeight.Bold, style = Typography.labelMedium)
            }
        }
    }
}

@Composable
fun StaffDecisionDialog(
    request: AdminRequestItem,
    onConfirm: (RequestStatus, String) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedStatus by remember { mutableStateOf(RequestStatus.APPROVED) }
    var note by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("قرار الموظف المسؤول عن المعاملة", style = Typography.titleMedium, fontWeight = FontWeight.Bold, color = AlNasserWhite)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("المعاملة: ${request.title}", style = Typography.bodySmall, color = AlNasserGold)

                Text("تحديد الحالة الأكاديمية الجديدة:", style = Typography.labelSmall, color = AlNasserWhite)

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(RequestStatus.APPROVED, RequestStatus.IN_PROGRESS, RequestStatus.REJECTED).forEach { s ->
                        val isSelected = selectedStatus == s
                        Surface(
                            onClick = { selectedStatus = s },
                            shape = RoundedCornerShape(10.dp),
                            color = if (isSelected) AlNasserGold else Color(0x26FFFFFF),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = s.titleAr,
                                style = Typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) AlNasserMidnight else AlNasserWhite,
                                modifier = Modifier.padding(vertical = 8.dp),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("الملاحظة والتوجيه الموجه للطالب", color = AlNasserWhite.copy(alpha = 0.8f)) },
                    placeholder = { Text("مثال: تم قبول التظلم ومراجعة كراسة الإجابة وتعديل الدرجة.", color = AlNasserWhite.copy(alpha = 0.4f)) },
                    maxLines = 3,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = AlNasserWhite,
                        unfocusedTextColor = AlNasserWhite,
                        focusedBorderColor = AlNasserGold,
                        unfocusedBorderColor = Color(0x33FFFFFF)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val finalNote = if (note.isBlank()) "تم اعتماد المعاملة من قِبل إدارة شؤون الطلاب." else note
                    onConfirm(selectedStatus, finalNote)
                },
                colors = ButtonDefaults.buttonColors(containerColor = AlNasserGold)
            ) {
                Text("حفظ القرار وإشعار الطالب", color = AlNasserMidnight, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("إلغاء", color = AlNasserWhite.copy(alpha = 0.7f))
            }
        },
        containerColor = AlNasserDarkBlue,
        shape = RoundedCornerShape(22.dp)
    )
}
