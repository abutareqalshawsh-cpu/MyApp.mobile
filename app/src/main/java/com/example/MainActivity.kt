package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.ui.components.FloatingGlassBottomBar
import com.example.ui.screens.*
import com.example.ui.theme.AlNasserGold
import com.example.ui.theme.AlNasserMidnight
import com.example.ui.theme.AlNasserTheme
import com.example.ui.theme.Typography
import com.example.ui.viewmodel.AlNasserViewModel
import com.example.ui.viewmodel.MainScreen

class MainActivity : ComponentActivity() {

    private val viewModel: AlNasserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AlNasserTheme {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    AlNasserApp(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun AlNasserApp(
    viewModel: AlNasserViewModel,
    modifier: Modifier = Modifier
) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val bottomNavIndex by viewModel.currentBottomNavIndex.collectAsState()
    val snackbarMessage by viewModel.snackbarMessage.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearSnackbar()
        }
    }

    val showBottomBar = currentScreen in listOf(
        MainScreen.HOME,
        MainScreen.COURSES,
        MainScreen.SCHEDULE,
        MainScreen.ADMIN_REQUESTS,
        MainScreen.PROFILE
    )

    // Handle back button behavior
    BackHandler(enabled = currentScreen != MainScreen.HOME && currentScreen != MainScreen.LOGIN && currentScreen != MainScreen.SPLASH) {
        viewModel.navigateTo(MainScreen.HOME)
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = AlNasserMidnight,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = AlNasserGold,
                    shadowElevation = 8.dp,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = data.visuals.message,
                        style = Typography.bodyMedium,
                        color = AlNasserMidnight,
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp)
                    )
                }
            }
        },
        bottomBar = {
            if (showBottomBar) {
                FloatingGlassBottomBar(
                    selectedIndex = bottomNavIndex,
                    onTabSelected = { viewModel.onBottomNavSelected(it) }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    bottom = if (showBottomBar) 0.dp else innerPadding.calculateBottomPadding()
                )
        ) {
            AnimatedContent(
                targetState = currentScreen,
                transitionSpec = {
                    fadeIn(animationSpec = tween(300)) togetherWith fadeOut(animationSpec = tween(300))
                },
                label = "screen_transition"
            ) { screen ->
                when (screen) {
                    MainScreen.SPLASH -> {
                        SplashScreen(
                            onSplashComplete = { viewModel.navigateTo(MainScreen.LOGIN) }
                        )
                    }
                    MainScreen.LOGIN -> {
                        LoginScreen(
                            onLoginSuccess = { role ->
                                viewModel.switchRole(role)
                            }
                        )
                    }
                    MainScreen.HOME -> {
                        HomeScreen(
                            viewModel = viewModel,
                            onNavigateTo = { target -> viewModel.navigateTo(target) }
                        )
                    }
                    MainScreen.COURSES -> {
                        CoursesScreen(
                            viewModel = viewModel,
                            onBackClick = { viewModel.navigateTo(MainScreen.HOME) }
                        )
                    }
                    MainScreen.SCHEDULE -> {
                        ScheduleScreen(
                            viewModel = viewModel
                        )
                    }
                    MainScreen.GRADES -> {
                        GradesScreen(
                            viewModel = viewModel
                        )
                    }
                    MainScreen.ATTENDANCE -> {
                        AttendanceScreen(
                            viewModel = viewModel
                        )
                    }
                    MainScreen.ADMIN_REQUESTS -> {
                        AdminRequestsScreen(
                            viewModel = viewModel
                        )
                    }
                    MainScreen.TUITION_CALCULATOR -> {
                        TuitionCalculatorScreen(
                            viewModel = viewModel
                        )
                    }
                    MainScreen.CAMPUS_GUIDE -> {
                        CampusGuideScreen(
                            viewModel = viewModel
                        )
                    }
                    MainScreen.AI_CHATBOT -> {
                        AiChatbotScreen(
                            viewModel = viewModel
                        )
                    }
                    MainScreen.NOTIFICATIONS -> {
                        NotificationsScreen(
                            viewModel = viewModel
                        )
                    }
                    MainScreen.PROFILE -> {
                        ProfileScreen(
                            viewModel = viewModel,
                            onNavigateTo = { target -> viewModel.navigateTo(target) }
                        )
                    }
                    MainScreen.STAFF_REVIEW -> {
                        StaffReviewScreen(
                            viewModel = viewModel
                        )
                    }
                    MainScreen.ADMIN_STATS -> {
                        AdminStatsScreen(
                            viewModel = viewModel
                        )
                    }
                }
            }
        }
    }
}
