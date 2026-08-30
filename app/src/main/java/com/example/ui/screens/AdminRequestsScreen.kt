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
import com.example.data.model.RequestType
import com.example.ui.components.AlNasserTopHeader
import com.example.ui.components.AtmosphericBackground
import com.example.ui.components.GoldButton
import com.example.ui.components.StatusPill
import com.example.ui.theme.*
import com.example.ui.viewmodel.AlNasserViewModel

@Composable
fun AdminRequestsScreen(
    viewModel: AlNasserViewModel,
    modifier: Modifier = Modifier
) {
    val requests by viewModel.adminRequests.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()
    var showNewRequestDialog by remember { mutableStateOf(false) }
    var filterType by remember { mutableStateOf<RequestType?>(null) }

    val filteredRequests = if (filterType == null) requests else requests.filter { it.type == filterType }

    AtmosphericBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            AlNasserTopHeader(
                titleAr = "المعاملات والطلبات الإدارية",
                subtitleAr = "متابعة التظلمات، التقسيط، والشكاوى",
                showBackButton = false,
                role = currentUser.role
            )

            // Submit New Request Hero Action Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                GoldButton(
                    text = "تقديم معاملة أو تظلم جديد +",
                    icon = Icons.Default.AddCircleOutline,
                    onClick = { showNewRequestDialog = true },
                    modifier = Modifier.fillMaxWidth().testTag("btn_new_request")
                )
            }

            // Filter Tabs
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = filterType == null,
                    onClick = { filterType = null },
                    label = { Text("الكل (${requests.size})") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = AlNasserGold,
                        selectedLabelColor = AlNasserMidnight,
                        containerColor = Color(0x26FFFFFF),
                        labelColor = AlNasserWhite
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                FilterChip(
                    selected = filterType == RequestType.GRIEVANCE,
                    onClick = { filterType = RequestType.GRIEVANCE },
                    label = { Text("تظلمات") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = AlNasserGold,
                        selectedLabelColor = AlNasserMidnight,
                        containerColor = Color(0x26FFFFFF),
                        labelColor = AlNasserWhite
                    ),
                    shape = RoundedCornerShape(12.dp)
                )

                FilterChip(
                    selected = filterType == RequestType.INSTALLMENT,
                    onClick = { filterType = RequestType.INSTALLMENT },
                    label = { Text("تقسيط رسوم") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = AlNasserGold,
                        selectedLabelColor = AlNasserMidnight,
                        containerColor = Color(0x26FFFFFF),
                        labelColor = AlNasserWhite
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
            }

            // Requests List
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(top = 4.dp, bottom = 100.dp)
            ) {
                items(filteredRequests) { item ->
                    RequestItemCard(item = item)
                }
            }
        }

        // New Request Form Dialog
        if (showNewRequestDialog) {
            NewRequestDialog(
                onSubmit = { type, title, desc, file ->
                    viewModel.submitRequest(type, title, desc, file)
                    showNewRequestDialog = false
                },
                onDismiss = { showNewRequestDialog = false }
            )
        }
    }
}

@Composable
fun RequestItemCard(
    item: AdminRequestItem,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = Color(0xD90E3577),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0x33F4B51B),
                        border = androidx.compose.foundation.BorderStroke(1.dp, AlNasserGold.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = item.id,
                            style = Typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = AlNasserGold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }

                    Text(
                        text = item.type.category,
                        style = Typography.labelSmall,
                        color = AlNasserWhite.copy(alpha = 0.65f)
                    )
                }

                StatusPill(text = item.status.titleAr, status = item.status)
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = item.title,
                style = Typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = AlNasserWhite
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = item.description,
                style = Typography.bodySmall,
                color = AlNasserWhite.copy(alpha = 0.8f),
                lineHeight = 18.sp
            )

            // Timeline Steps visualization
            Spacer(modifier = Modifier.height(14.dp))
            RequestProgressStepper(currentStatus = item.status)

            if (item.staffNote != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0x26000000),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x1FFFFFFF)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Outlined.Forum, contentDescription = null, tint = AlNasserGold, modifier = Modifier.size(18.dp))
                        Column {
                            Text("ملاحظة وتوجيه الموظف المختص:", style = Typography.labelSmall, color = AlNasserGold, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                            Text(item.staffNote, style = Typography.bodySmall, color = AlNasserWhite, fontSize = 11.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "تاريخ التقديم: ${item.submissionDate}",
                    style = Typography.labelSmall,
                    color = AlNasserWhite.copy(alpha = 0.5f),
                    fontSize = 10.sp
                )

                if (item.attachedFileName != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Outlined.AttachFile, contentDescription = null, tint = AlNasserGold, modifier = Modifier.size(14.dp))
                        Text(
                            text = item.attachedFileName,
                            style = Typography.labelSmall,
                            color = AlNasserGold,
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RequestProgressStepper(
    currentStatus: RequestStatus,
    modifier: Modifier = Modifier
) {
    val steps = listOf("التقديم", "قيد المراجعة", "قرار الموظف")
    val activeStep = currentStatus.stepIndex

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0x1AFFFFFF))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        steps.forEachIndexed { index, stepName ->
            val isDone = index + 1 <= activeStep
            val isCurrent = index + 1 == activeStep

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(18.dp)
                        .background(
                            if (isDone) AlNasserGold else Color(0x33FFFFFF),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (isDone) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = AlNasserMidnight,
                            modifier = Modifier.size(12.dp)
                        )
                    } else {
                        Text(
                            text = "${index + 1}",
                            style = Typography.labelSmall,
                            color = AlNasserWhite,
                            fontSize = 9.sp
                        )
                    }
                }

                Text(
                    text = stepName,
                    style = Typography.labelSmall,
                    fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal,
                    color = if (isDone) AlNasserGold else AlNasserWhite.copy(alpha = 0.5f),
                    fontSize = 10.sp
                )
            }

            if (index < steps.size - 1) {
                Box(
                    modifier = Modifier
                        .width(20.dp)
                        .height(1.dp)
                        .background(if (index + 1 < activeStep) AlNasserGold else Color(0x26FFFFFF))
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewRequestDialog(
    onSubmit: (RequestType, String, String, String?) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedType by remember { mutableStateOf(RequestType.GRIEVANCE) }
    var title by remember { mutableStateOf("") }
    var details by remember { mutableStateOf("") }
    var attachedFile by remember { mutableStateOf<String?>("answer_sheet_v1.pdf") }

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
            Text(
                text = "تقديم معاملة أو تظلم إداري جديد",
                style = Typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = AlNasserWhite
            )

            Text(
                text = "اختر نوع المعاملة وقم بتعبئة التفاصيل للمتابعة الرسمية",
                style = Typography.bodySmall,
                color = AlNasserWhite.copy(alpha = 0.7f),
                modifier = Modifier.padding(top = 2.dp, bottom = 14.dp)
            )

            // Request Type selector
            Text("نوع المعاملة:", style = Typography.labelMedium, color = AlNasserGold, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))

            RequestType.values().forEach { type ->
                val isSelected = selectedType == type
                Surface(
                    onClick = { selectedType = type },
                    shape = RoundedCornerShape(12.dp),
                    color = if (isSelected) Color(0x33F4B51B) else Color(0x1AFFFFFF),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (isSelected) AlNasserGold else Color(0x26FFFFFF)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = type.titleAr,
                            style = Typography.bodySmall,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) AlNasserGold else AlNasserWhite
                        )
                        if (isSelected) {
                            Icon(Icons.Default.RadioButtonChecked, contentDescription = null, tint = AlNasserGold, modifier = Modifier.size(18.dp))
                        } else {
                            Icon(Icons.Default.RadioButtonUnchecked, contentDescription = null, tint = AlNasserWhite.copy(alpha = 0.5f), modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Title
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("عنوان الطلب / المادة المعنية", color = AlNasserWhite.copy(alpha = 0.8f)) },
                placeholder = { Text("مثال: تظلم على اختبار مادة هندسة البرمجيات", color = AlNasserWhite.copy(alpha = 0.5f)) },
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
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Details
            OutlinedTextField(
                value = details,
                onValueChange = { details = it },
                label = { Text("الشرح والتفاصيل والأسباب", color = AlNasserWhite.copy(alpha = 0.8f)) },
                placeholder = { Text("وضح مبررات الطلب بدقة لتسهيل مراجعة القسم...", color = AlNasserWhite.copy(alpha = 0.5f)) },
                maxLines = 4,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = AlNasserWhite,
                    unfocusedTextColor = AlNasserWhite,
                    focusedBorderColor = AlNasserGold,
                    unfocusedBorderColor = Color(0x33FFFFFF),
                    focusedContainerColor = Color(0x1A000000),
                    unfocusedContainerColor = Color(0x1A000000)
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Attachments mockup
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0x1AFFFFFF),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x33FFFFFF)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Outlined.CloudUpload, contentDescription = null, tint = AlNasserGold)
                        Text(
                            text = if (attachedFile != null) "المرفق: $attachedFile" else "إرفاق مستند أو صورة إثبات",
                            style = Typography.bodySmall,
                            color = AlNasserWhite
                        )
                    }
                    TextButton(onClick = { attachedFile = "receipt_doc_2026.pdf" }) {
                        Text("تغيير", color = AlNasserGold, style = Typography.labelSmall)
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            GoldButton(
                text = "إرسال المعاملة واعتمادها",
                icon = Icons.Default.Send,
                onClick = {
                    val finalTitle = if (title.isBlank()) "معاملة ${selectedType.titleAr}" else title
                    val finalDesc = if (details.isBlank()) "يرجى التكرم بالنظر في المعاملة واتخاذ الإجراء المناسب وفق اللائحة." else details
                    onSubmit(selectedType, finalTitle, finalDesc, attachedFile)
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
