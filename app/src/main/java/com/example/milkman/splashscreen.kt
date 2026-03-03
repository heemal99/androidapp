//package com.milkman.milkman
//
//import androidx.compose.animation.core.*
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.draw.scale
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.graphics.graphicsLayer
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.navigation.NavController
//import com.milkman.milkman.R
//import com.example.thedairy.navigation.Screen
//import kotlinx.coroutines.delay
//
//@Composable
//fun SplashScreen(navController: NavController) {
//    var startAnimation by remember { mutableStateOf(false) }
//    var firebaseStatus by remember { mutableStateOf("Testing Firebase...") }
//
//    val scale by animateFloatAsState(
//        targetValue = if (startAnimation) 1f else 0f,
//        animationSpec = tween(durationMillis = 1000),
//        label = "scale"
//    )
//
//    val alpha by animateFloatAsState(
//        targetValue = if (startAnimation) 1f else 0f,
//        animationSpec = tween(durationMillis = 1000),
//        label = "alpha"
//    )
//
//    LaunchedEffect(key1 = true) {
//        startAnimation = true
//
//        // Test Firebase connection
//        firebaseStatus = "Testing Firebase connection..."
//        val firebaseService = FirebaseService()
//        val isConnected = firebaseService.testConnection()
//
//        firebaseStatus = if (isConnected) "Firebase connected!" else "Firebase connection failed!"
//
//        delay(2000L)
//
//        // Navigate to login screen
//        navController.navigate(Screen.Login.route) {
//            popUpTo(Screen.Splash.route) { inclusive = true }
//        }
//    }
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Blue),
//        contentAlignment = Alignment.Center
//    ) {
//        Column(
//            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.Center
//        ) {
//            // Logo/Icon
//            Box(
//                modifier = Modifier
//                    .size(120.dp)
//                    .scale(scale)
//                    .clip(CircleShape)
//                    .background(White),
//                contentAlignment = Alignment.Center
//            ) {
//                Text(
//                    text = "🥛",
//                    fontSize = 60.sp
//                )
//            }
//
//            Spacer(modifier = Modifier.height(24.dp))
//
//            // App Name
//            Text(
//                text = "The Dairy",
//                fontSize = 32.sp,
//                fontWeight = FontWeight.Bold,
//                color = White,
//                modifier = Modifier.graphicsLayer(alpha = alpha)
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//
//            // Tagline
//            Text(
//                text = "Fresh Dairy Products at Your Doorstep",
//                fontSize = 16.sp,
//                color = White.copy(alpha = 0.8f),
//                modifier = Modifier.graphicsLayer(alpha = alpha)
//            )
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            // Firebase Status
//            Text(
//                text = firebaseStatus,
//                fontSize = 14.sp,
//                color = White.copy(alpha = 0.9f),
//                modifier = Modifier.graphicsLayer(alpha = alpha)
//            )
//
//            Spacer(modifier = Modifier.height(32.dp))
//
//            // Loading indicator
//            CircularProgressIndicator(
//                color = White,
//                modifier = Modifier.graphicsLayer(alpha = alpha)
//            )
//        }
//    }
//}

package com.milkman.milkman

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen() {

    var startAnimation by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(1000),
        label = "scale"
    )

    val alpha by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(1000),
        label = "alpha"
    )

    LaunchedEffect(Unit) {
        startAnimation = true
        delay(2500)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Blue),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier
                    .size(120.dp)
                    .scale(scale)
                    .clip(CircleShape)
                    .background(White),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🛒",
                    fontSize = 60.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "DailyMart",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = White,
                modifier = Modifier.graphicsLayer(alpha = alpha)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Fresh Essentials Delivered",
                fontSize = 16.sp,
                color = White.copy(alpha = 0.8f),
                modifier = Modifier.graphicsLayer(alpha = alpha)
            )

            Spacer(modifier = Modifier.height(32.dp))

            CircularProgressIndicator(
                color = White,
                modifier = Modifier.graphicsLayer(alpha = alpha)
            )
        }
    }
}
