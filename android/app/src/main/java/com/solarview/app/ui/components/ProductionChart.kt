package com.solarview.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.OpenInFull
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.solarview.app.data.model.HourlyProduction
import com.solarview.app.ui.theme.CardWhite
import com.solarview.app.ui.theme.OlivePrimary
import com.solarview.app.ui.theme.TextDark
import com.solarview.app.ui.theme.TextMuted

@Composable
fun ProductionChart(
    data: List<HourlyProduction>,
    maxKw: Double = 10.0,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(CardWhite)
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Energy Production Trend",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextDark
            )
            IconButton(onClick = {}) {
                Icon(
                    imageVector = Icons.Outlined.OpenInFull,
                    contentDescription = "Expand",
                    tint = TextMuted
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        ) {
            // Y-axis labels
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .align(Alignment.CenterStart),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("10 kW", "5 kW", "0 kW").forEach { label ->
                    Text(text = label, fontSize = 10.sp, color = TextMuted)
                }
            }

            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 40.dp, bottom = 24.dp)
            ) {
                // Grid lines
                for (i in 0..2) {
                    val y = size.height * i / 2f
                    drawLine(
                        color = Color(0xFFEDEEE8),
                        start = Offset(0f, y),
                        end = Offset(size.width, y),
                        strokeWidth = 1.dp.toPx()
                    )
                }

                val barCount = data.size
                val gap = 6.dp.toPx()
                val barWidth = (size.width - gap * (barCount - 1)) / barCount

                data.forEachIndexed { index, point ->
                    val barHeight = ((point.powerKw / maxKw).toFloat() * size.height)
                        .coerceAtLeast(2.dp.toPx())
                    val x = index * (barWidth + gap)
                    val y = size.height - barHeight
                    drawRoundRect(
                        color = OlivePrimary.copy(alpha = 0.85f),
                        topLeft = Offset(x, y),
                        size = Size(barWidth, barHeight),
                        cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
                    )
                }
            }

            // X-axis labels
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomStart)
                    .padding(start = 40.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("12 AM", "6 AM", "12 PM", "6 PM", "12 AM").forEach { label ->
                    Text(text = label, fontSize = 10.sp, color = TextMuted)
                }
            }
        }
    }
}

@Composable
fun WeeklyDayCards(
    days: List<com.solarview.app.data.model.DailyProduction>,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        days.forEach { day ->
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(if (day.isToday) OlivePrimary else Color(0xFFEDEEE8))
                    .padding(vertical = 14.dp, horizontal = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = day.day,
                    fontSize = 12.sp,
                    color = if (day.isToday) Color.White.copy(alpha = 0.85f) else TextMuted
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = String.format("%.1f", day.powerKw),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (day.isToday) Color.White else TextDark
                )
                Text(
                    text = "kW",
                    fontSize = 10.sp,
                    color = if (day.isToday) Color.White.copy(alpha = 0.75f) else TextMuted
                )
            }
        }
    }
}
