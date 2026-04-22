package com.hazrat.feature.recordscreen.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * @author hazratummar
 * Created on 19/03/26
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecordScreen(
    modifier: Modifier = Modifier,
    recordScreenState: RecordScreenState,
    recordScreenAction: (RecordScreenAction) -> Unit
) {
    Scaffold(
        modifier = modifier,
        containerColor = Color(0xFF090D18),
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
                title = {
                    Text(
                        text = "MONOLITH",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            letterSpacing = 2.sp,
                            color = Color(0xFFC7CDFF)
                        )
                    )
                },
                windowInsets = WindowInsets(top = 30.dp)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(0.5f))
            
            Text(
                text = "RECORDING SESSION",
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 3.sp,
                color = Color(0xFF898FB7)
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = "00:42:15",
                fontWeight = FontWeight.Bold,
                fontSize = 72.sp,
                color = Color(0xFFE2E6FF),
                letterSpacing = 1.sp
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(color = if (recordScreenState.isRecording) Color(0xFFF44336) else Color(0xFF676DF8), shape = CircleShape)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "LIVE CAPTURE",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp,
                    color = Color(0xFFA1A7C9)
                )
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            AnimatedWaveform(isRecording = recordScreenState.isRecording, amplitude = recordScreenState.amplitude)
            
            Spacer(modifier = Modifier.weight(1f))
            
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clickable { 
                        if (recordScreenState.isRecording) {
                            recordScreenAction(RecordScreenAction.StopRecord)
                        } else {
                            recordScreenAction(RecordScreenAction.StartRecord)
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                        .background(Color(0xFF101524))
                )
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFF8C90FE),
                                    Color(0xFF676DF8)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Mic,
                        contentDescription = "Mic",
                        tint = Color(0xFF262C85),
                        modifier = Modifier.size(40.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text(
                text = "Midnight Session #42",
                fontSize = 18.sp,
                color = Color(0xFF5A6082)
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .height(1.dp)
                    .background(Color(0xFF1E2338))
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "TAP TO RENAME CURRENT FILE",
                fontSize = 10.sp,
                letterSpacing = 1.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4C5272)
            )
            
            Spacer(modifier = Modifier.weight(0.5f))
        }
    }
}

@Composable
fun AnimatedWaveform(isRecording: Boolean, amplitude: Int) {
    val infiniteTransition = rememberInfiniteTransition()
    
    val animatedAmplitude by animateFloatAsState(
        targetValue = if (isRecording) (amplitude / 32767f).coerceIn(0f, 1f) else 0f,
        animationSpec = tween(50, easing = LinearEasing),
        label = "amplitude"
    )

    val animationProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 2f * kotlin.math.PI.toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(if (isRecording) 800 else 2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "waveProgress"
    )

    val barCount = 27
    val baseHeights = List(barCount) { index ->
        val x = (index - barCount / 2f) / (barCount / 2f)
        val arch = kotlin.math.exp(-x * x * 5)
        (10f + arch * 160f)
    }
    
    Row(
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.height(180.dp)
    ) {
        baseHeights.forEachIndexed { index, maxHeight ->
            val phase = index * 0.4f
            val sineValue = kotlin.math.sin((animationProgress + phase).toDouble()).toFloat()
            // If recording, animate wildly based on volume. Else, just slight breathing.
            val depth = if (isRecording) (0.2f + animatedAmplitude * 0.8f) else 0.2f
            val baseScale = if (isRecording) (0.3f + animatedAmplitude * 0.5f) else 0.8f
            val scale = baseScale + depth * sineValue
            
            val centerDist = kotlin.math.abs(index - barCount / 2f) / (barCount / 2f)
            val barColor = blendColors(Color(0xFFC7CDFF), Color(0xFF1F254B), centerDist)
            
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height((maxHeight * scale).dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(barColor)
            )
        }
    }
}

fun blendColors(startColor: Color, endColor: Color, ratio: Float): Color {
    val r = startColor.red + (endColor.red - startColor.red) * ratio
    val g = startColor.green + (endColor.green - startColor.green) * ratio
    val b = startColor.blue + (endColor.blue - startColor.blue) * ratio
    val a = startColor.alpha + (endColor.alpha - startColor.alpha) * ratio
    return Color(red = r, green = g, blue = b, alpha = a)
}

@Composable
fun BottomNavBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .background(
                color = Color(0xFF0C111F),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
            )
            .padding(horizontal = 40.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        NavItem(icon = Icons.Default.Mic, label = "HOME", isSelected = true, isCustomIcon = false)
        NavItem(icon = Icons.Default.Mic, label = "LIBRARY", isSelected = false, isCustomIcon = true)
        NavItem(icon = Icons.Default.Settings, label = "SETTINGS", isSelected = false, isCustomIcon = false)
    }
}

@Composable
fun NavItem(icon: ImageVector, label: String, isSelected: Boolean, isCustomIcon: Boolean) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.clickable { }
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(if (isSelected) Color(0xFF1F2447) else Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            if (isCustomIcon) {
                LibraryIcon(isSelected = isSelected)
            } else {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = if (isSelected) Color(0xFFC7CDFF) else Color(0xFF898FB7),
                    modifier = Modifier.size(24.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color(0xFFC7CDFF) else Color(0xFF898FB7),
            letterSpacing = 1.sp
        )
    }
}

@Composable
fun DrawerMenuIcon() {
    Canvas(modifier = Modifier.size(24.dp)) {
        val width = size.width
        val height = size.height
        val stroke = 2.dp.toPx()
        val color = Color(0xFFE2E6FF)
        
        drawLine(color = color, start = Offset(width * 0.4f, height * 0.25f), end = Offset(width, height * 0.25f), strokeWidth = stroke, cap = StrokeCap.Round)
        drawLine(color = color, start = Offset(0f, height * 0.5f), end = Offset(width, height * 0.5f), strokeWidth = stroke, cap = StrokeCap.Round)
        drawLine(color = color, start = Offset(0f, height * 0.5f), end = Offset(width * 0.3f, height * 0.25f), strokeWidth = stroke, cap = StrokeCap.Round)
        drawLine(color = color, start = Offset(0f, height * 0.5f), end = Offset(width * 0.3f, height * 0.75f), strokeWidth = stroke, cap = StrokeCap.Round)
        drawLine(color = color, start = Offset(width * 0.4f, height * 0.75f), end = Offset(width * 0.8f, height * 0.75f), strokeWidth = stroke, cap = StrokeCap.Round)
    }
}

@Composable
fun ProfileIcon() {
    Box(
        modifier = Modifier
            .size(32.dp)
            .background(Color(0xFFFDEBDB), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .background(Color(0xFFE5CCBA), RoundedCornerShape(2.dp))
        )
    }
}

@Composable
fun LibraryIcon(isSelected: Boolean) {
    Canvas(modifier = Modifier.size(24.dp)) {
        val color = if (isSelected) Color(0xFFC7CDFF) else Color(0xFF898FB7)
        val stroke = 2.dp.toPx()
        
        drawRoundRect(
            color = color,
            topLeft = Offset(size.width * 0.15f, size.height * 0.15f),
            size = Size(size.width * 0.7f, size.height * 0.7f),
            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
            style = Stroke(width = stroke)
        )
        drawCircle(
            color = color,
            radius = 2.dp.toPx(),
            center = Offset(size.width * 0.45f, size.height * 0.65f)
        )
        drawLine(
            color = color,
            start = Offset(size.width * 0.5f, size.height * 0.65f),
            end = Offset(size.width * 0.5f, size.height * 0.35f),
            strokeWidth = stroke * 0.8f,
            cap = StrokeCap.Round
        )
        drawLine(
            color = color,
            start = Offset(size.width * 0.5f, size.height * 0.35f),
            end = Offset(size.width * 0.7f, size.height * 0.45f),
            strokeWidth = stroke * 0.8f,
            cap = StrokeCap.Round
        )
    }
}