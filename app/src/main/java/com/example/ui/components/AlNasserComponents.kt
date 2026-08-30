package com.example.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.RequestStatus
import com.example.data.model.UserRole
import com.example.ui.theme.*

@Composable
fun AtmosphericBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF071C42), // Deepest midnight
                        Color(0xFF0B2E6B), // Royal Al-Nasser Navy
                        Color(0xFF0A2658),
                        Color(0xFF041026)
                    )
                )
            )
    ) {
        // Ambient golden glow in top corner (matching HTML: bg-[#F4B51B]/10 blur-[100px])
        Box(
            modifier = Modifier
                .size(340.dp)
                .offset(x = (-80).dp, y = (-70).dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            AlNasserGold.copy(alpha = 0.16f),
                            AlNasserGold.copy(alpha = 0.05f),
                            Color.Transparent
                        )
                    ),
                    shape = CircleShape
                )
        )

        // Subtle secondary deep blue ambient glow
        Box(
            modifier = Modifier
                .size(320.dp)
                .align(Alignment.BottomStart)
                .offset(x = (-60).dp, y = 100.dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            Color(0xFF1E4F91).copy(alpha = 0.25f),
                            Color.Transparent
                        )
                    ),
                    shape = CircleShape
                )
        )

        // Mid-right golden ambient shimmer
        Box(
            modifier = Modifier
                .size(260.dp)
                .align(Alignment.CenterEnd)
                .offset(x = 90.dp, y = (-40).dp)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            AlNasserGold.copy(alpha = 0.10f),
                            Color.Transparent
                        )
                    ),
                    shape = CircleShape
                )
        )

        content()
    }
}

@Composable
fun SectionHeaderWithGoldBar(
    titleAr: String,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(18.dp)
                    .background(AlNasserGold, RoundedCornerShape(2.dp))
            )
            Text(
                text = titleAr,
                style = Typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = AlNasserWhite
            )
        }

        if (actionText != null && onActionClick != null) {
            TextButton(
                onClick = onActionClick,
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Text(
                    text = actionText,
                    style = Typography.labelMedium,
                    color = AlNasserGold,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun AlNasserTopHeader(
    titleAr: String,
    subtitleAr: String? = null,
    showBackButton: Boolean = false,
    onBackClick: () -> Unit = {},
    unreadNotificationCount: Int = 0,
    onNotificationClick: () -> Unit = {},
    role: UserRole = UserRole.STUDENT,
    onRoleBadgeClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            if (showBackButton) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color(0x1AFFFFFF))
                        .border(1.dp, Color(0x33FFFFFF), RoundedCornerShape(14.dp))
                        .testTag("btn_back")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "الرجوع",
                        tint = AlNasserWhite
                    )
                }
            } else {
                // Logo with 2px Gold ring border (matching HTML: border-2 border-[#F4B51B] p-0.5)
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .border(2.dp, AlNasserGold, CircleShape)
                        .padding(2.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_alnasser_logo),
                        contentDescription = "شعار جامعة الناصر",
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                    )
                }
            }

            Column {
                Text(
                    text = "جامعة الناصر",
                    style = Typography.labelSmall,
                    color = AlNasserGold.copy(alpha = 0.95f),
                    fontWeight = FontWeight.Medium,
                    fontSize = 11.sp
                )
                Text(
                    text = subtitleAr ?: titleAr,
                    style = Typography.titleMedium,
                    color = AlNasserWhite,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Notification button in white/10 backdrop-blur
            Box {
                IconButton(
                    onClick = onNotificationClick,
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0x1AFFFFFF))
                        .border(1.dp, Color(0x26FFFFFF), RoundedCornerShape(12.dp))
                        .testTag("btn_notifications")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Notifications,
                        contentDescription = "الإشعارات",
                        tint = AlNasserWhite,
                        modifier = Modifier.size(20.dp)
                    )
                }
                if (unreadNotificationCount > 0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = 3.dp, y = (-3).dp)
                            .size(18.dp)
                            .background(AlNasserGold, CircleShape)
                            .border(1.5.dp, Color(0xFF071C42), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = unreadNotificationCount.toString(),
                            style = Typography.labelSmall,
                            color = AlNasserMidnight,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                    }
                }
            }

            // Elegant Gold Role Avatar Pill (matching HTML: bg-[#F4B51B] w-10 h-10 rounded-xl)
            Surface(
                onClick = onRoleBadgeClick,
                shape = RoundedCornerShape(12.dp),
                color = AlNasserGold,
                border = androidx.compose.foundation.BorderStroke(1.dp, AlNasserLightGold),
                shadowElevation = 6.dp,
                modifier = Modifier
                    .size(42.dp)
                    .testTag("badge_role_switch")
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = when (role) {
                            UserRole.STUDENT -> Icons.Filled.Person
                            UserRole.STAFF -> Icons.Filled.Badge
                            UserRole.ADMIN -> Icons.Filled.AdminPanelSettings
                        },
                        contentDescription = role.labelAr,
                        tint = AlNasserMidnight,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun FloatingGlassBottomBar(
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val tabs = listOf(
        Pair("الرئيسية", Icons.Outlined.Home to Icons.Filled.Home),
        Pair("المقررات", Icons.Outlined.MenuBook to Icons.Filled.MenuBook),
        Pair("الجدول", Icons.Outlined.CalendarMonth to Icons.Filled.CalendarMonth),
        Pair("المعاملات", Icons.Outlined.Assignment to Icons.Filled.Assignment),
        Pair("الملف", Icons.Outlined.Person to Icons.Filled.Person)
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
                .glassNavbar(),
            shape = RoundedCornerShape(34.dp),
            color = Color.Transparent
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 6.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                tabs.forEachIndexed { index, item ->
                    val isSelected = selectedIndex == index
                    val icon = if (isSelected) item.second.second else item.second.first

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = ripple(bounded = true, color = AlNasserGold),
                                onClick = { onTabSelected(index) }
                            )
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                            .testTag("nav_item_$index")
                    ) {
                        AnimatedVisibility(
                            visible = isSelected,
                            enter = fadeIn() + expandVertically(),
                            exit = fadeOut() + shrinkVertically()
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(bottom = 2.dp)
                                    .width(16.dp)
                                    .height(3.dp)
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(AlNasserLightGold, AlNasserGold)
                                        ),
                                        RoundedCornerShape(2.dp)
                                    )
                            )
                        }

                        Icon(
                            imageVector = icon,
                            contentDescription = item.first,
                            tint = if (isSelected) AlNasserGold else AlNasserWhite.copy(alpha = 0.65f),
                            modifier = Modifier.size(24.dp)
                        )

                        Text(
                            text = item.first,
                            style = Typography.labelSmall,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) AlNasserGold else AlNasserWhite.copy(alpha = 0.65f),
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GlassCardContainer(
    modifier: Modifier = Modifier,
    isDark: Boolean = true,
    hasGoldBorder: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .liquidGlassCard(
                isDark = isDark,
                hasGoldBorder = hasGoldBorder
            )
            .padding(16.dp),
        content = content
    )
}

@Composable
fun MetricStatCard(
    titleAr: String,
    value: String,
    subValue: String,
    icon: ImageVector,
    accentColor: Color = AlNasserGold,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Color(0x1AFFFFFF))
            .border(1.dp, Color(0x26FFFFFF), RoundedCornerShape(18.dp))
            .padding(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = titleAr,
                style = Typography.labelSmall,
                color = AlNasserWhite.copy(alpha = 0.7f),
                fontSize = 11.sp
            )
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .background(accentColor.copy(alpha = 0.2f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(15.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = value,
            style = Typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = AlNasserGold
        )

        Text(
            text = subValue,
            style = Typography.labelSmall,
            color = AlNasserWhite.copy(alpha = 0.6f),
            fontWeight = FontWeight.Normal,
            fontSize = 10.sp
        )
    }
}

@Composable
fun GoldButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(GlassTokens.ButtonRadius),
        colors = ButtonDefaults.buttonColors(
            containerColor = AlNasserGold,
            contentColor = AlNasserMidnight,
            disabledContainerColor = AlNasserGold.copy(alpha = 0.4f),
            disabledContentColor = AlNasserMidnight.copy(alpha = 0.6f)
        ),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp, pressedElevation = 2.dp),
        modifier = modifier
            .height(52.dp)
            .border(1.dp, AlNasserLightGold.copy(alpha = 0.8f), RoundedCornerShape(GlassTokens.ButtonRadius))
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 8.dp)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = AlNasserMidnight,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = text,
                style = Typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = AlNasserMidnight
            )
        }
    }
}

@Composable
fun GlassOutlineButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null
) {
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(GlassTokens.ButtonRadius),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = AlNasserWhite,
            containerColor = Color(0x26FFFFFF)
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0x40FFFFFF)),
        modifier = modifier.height(50.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = AlNasserWhite,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
            }
            Text(
                text = text,
                style = Typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = AlNasserWhite
            )
        }
    }
}

@Composable
fun StatusPill(
    text: String,
    status: RequestStatus,
    modifier: Modifier = Modifier
) {
    val (bgColor, textColor, borderColor) = when (status) {
        RequestStatus.PENDING -> Triple(StateWarningBg, StateWarning, StateWarning.copy(alpha = 0.5f))
        RequestStatus.IN_PROGRESS -> Triple(StateInfoBg, StateInfo, StateInfo.copy(alpha = 0.5f))
        RequestStatus.APPROVED -> Triple(StateSuccessBg, StateSuccess, StateSuccess.copy(alpha = 0.5f))
        RequestStatus.REJECTED -> Triple(StateErrorBg, StateError, StateError.copy(alpha = 0.5f))
    }

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = bgColor,
        border = androidx.compose.foundation.BorderStroke(1.dp, borderColor),
        modifier = modifier
    ) {
        Text(
            text = text,
            style = Typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = textColor,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}
