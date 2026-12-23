package com.example.ios9launcher.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.ios9launcher.AppModel
import com.example.ios9launcher.launchApp

private const val COLS = 4
private const val ROWS = 6
private const val PER_PAGE = COLS * ROWS

@Composable
fun HomeScreen(apps: List<AppModel>) {
    val context = LocalContext.current
    val dockApps = apps.take(4)                 // первые 4 — в док (упрощённо)
    val gridApps = apps.drop(4)
    val pages = gridApps.chunked(PER_PAGE)
    val pagerState = rememberPagerState { pages.size.coerceAtLeast(1) }

    Column(Modifier.fillMaxSize()) {
        // Сетка со страницами
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f)
        ) { page ->
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                pages.getOrElse(page) { emptyList() }
                    .chunked(COLS)
                    .forEach { row ->
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            row.forEach { app ->
                                IosIcon(app.label, app.icon) {
                                    launchApp(context, app.packageName)
                                }
                            }
                            repeat(COLS - row.size) { Spacer(Modifier.width(76.dp)) }
                        }
                    }
            }
        }

        // Точки-индикаторы страниц
        Row(
            Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(pages.size) { i ->
                Box(
                    Modifier
                        .padding(horizontal = 4.dp)
                        .size(7.dp)
                        .clip(CircleShape)
                        .background(
                            if (i == pagerState.currentPage) Color.White
                            else Color.White.copy(alpha = 0.4f)
                        )
                )
            }
        }

        // Док — полупрозрачная "морозная" подложка, как в iOS 9
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(Color.White.copy(alpha = 0.22f))
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            dockApps.forEach { app ->
                IosIcon(app.label, app.icon, showLabel = false) {
                    launchApp(context, app.packageName)
                }
            }
        }
    }
}
