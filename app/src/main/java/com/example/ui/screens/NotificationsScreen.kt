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
import com.example.data.model.NotificationModel
import com.example.data.model.NotificationType
import com.example.ui.components.AlNasserTopHeader
import com.example.ui.components.AtmosphericBackground
import com.example.ui.theme.*
import com.example.ui.viewmodel.AlNasserViewModel

@Composable
fun NotificationsScreen(
    viewModel: AlNasserViewModel,
    modifier: Modifier = Modifier
) {
    val notifications by viewModel.notifications.collectAsState()
    val unreadCount = notifications.count { !it.isRead }

    AtmosphericBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            AlNasserTopHeader(
                titleAr = "مركز التنبيهات والإشعارات",
                subtitleAr = "لديك $unreadCount إشعار غير مقروء",
                showBackButton = false,
                role = viewModel.currentUser.collectAsState().value.role
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "جميع التنبيهات الأكاديمية",
                    style = Typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = AlNasserWhite
                )
                TextButton(
                    onClick = { viewModel.markNotificationsRead() },
                    modifier = Modifier.testTag("btn_mark_all_read")
                ) {
                    Text("تحديد الكل كمقروء", color = AlNasserGold, style = Typography.labelMedium, fontWeight = FontWeight.Bold)
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(top = 4.dp, bottom = 100.dp)
            ) {
                items(notifications) { notif ->
                    NotificationItemCard(notification = notif)
                }
            }
        }
    }
}

@Composable
fun NotificationItemCard(
    notification: NotificationModel,
    modifier: Modifier = Modifier
) {
    val (icon, color) = when (notification.type) {
        NotificationType.ACADEMIC -> Icons.Outlined.School to AlNasserGold
        NotificationType.SCHEDULE -> Icons.Outlined.CalendarMonth to Color(0xFF38BDF8)
        NotificationType.FINANCIAL -> Icons.Outlined.AccountBalanceWallet to Color(0xFFA855F7)
        NotificationType.ADMINISTRATIVE -> Icons.Outlined.Assignment to StateSuccess
    }

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = if (notification.isRead) Color(0xD90A295E) else Color(0xD90E3577),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (notification.isRead) Color(0x26FFFFFF) else AlNasserGold.copy(alpha = 0.5f)
        ),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(color.copy(alpha = 0.2f), CircleShape)
                    .border(1.dp, color.copy(alpha = 0.4f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = notification.titleAr,
                        style = Typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = AlNasserWhite
                    )
                    Text(
                        text = notification.timeAgoAr,
                        style = Typography.labelSmall,
                        color = AlNasserWhite.copy(alpha = 0.5f),
                        fontSize = 10.sp
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = notification.messageAr,
                    style = Typography.bodySmall,
                    color = AlNasserWhite.copy(alpha = 0.85f),
                    lineHeight = 18.sp
                )
            }

            if (!notification.isRead) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(AlNasserGold, CircleShape)
                )
            }
        }
    }
}
