package com.solarview.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.solarview.app.ui.theme.OlivePrimary
import com.solarview.app.ui.theme.TextDark
import com.solarview.app.ui.theme.TextMuted
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun PowerGauge(
    currentKw: Double,
    maxKw: Double,
    modifier: Modifier = Modifier
) {
    val progress = (currentKw / maxKw).toFloat().coerceIn(0f, 1f)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(220.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(horizontal = 24.dp)
        ) {
            val strokeWidth = 18.dp.toPx()
            val diameter = size.width.coerceAtMost(size.height * 2f) - strokeWidth
            val topLeft = Offset(
                (size.width - diameter) / 2f,
                size.height - diameter / 2f - 8.dp.toPx()
            )
            val arcSize = Size(diameter, diameter)

            // Track
            drawArc(
                color = Color(0xFFE8E9E3),
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )

            // Progress
            drawArc(
                color = OlivePrimary,
                startAngle = 180f,
                sweepAngle = 180f * progress,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )

            // Tick marks
            val cx = size.width / 2f
            val cy = topLeft.y + diameter / 2f
            val radius = diameter / 2f
            for (i in 0..10) {
                val angle = Math.toRadians(180.0 + i * 18.0)
                val inner = radius - strokeWidth / 2f - 8.dp.toPx()
                val outer = radius - strokeWidth / 2f - 18.dp.toPx()
                drawLine(
                    color = Color(0xFFB8BCA8),
                    start = Offset(
                        cx + (cos(angle) * inner).toFloat(),
                        cy + (sin(angle) * inner).toFloat()
                    ),
                    end = Offset(
                        cx + (cos(angle) * outer).toFloat(),
                        cy + (sin(angle) * outer).toFloat()
                    ),
                    strokeWidth = 2.dp.toPx()
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 48.dp)
        ) {
            Text(
                text = String.format("%.2f kW", currentKw),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )
            Text(
                text = "Current Power",
                fontSize = 14.sp,
                color = TextMuted
            )
        }

        // Scale labels
        Text(
            text = "0 kW",
            fontSize = 11.sp,
            color = TextMuted,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 40.dp, bottom = 8.dp)
        )
        Text(
            text = "${maxKw.toInt()} kW",
            fontSize = 11.sp,
            color = TextMuted,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 40.dp, bottom = 8.dp)
        )
    }
}
