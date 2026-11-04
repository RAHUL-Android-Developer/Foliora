package com.example.pdfreader.presentation.screen.reader.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pdfreader.presentation.screen.reader.model.PageTurnEffect
import com.example.pdfreader.presentation.screen.reader.model.ReaderTheme

private val Accent = Color(0xFFD6A45D)
private val Background = Color(0xFF17191C)
private val Surface = Color(0xFF24272B)
private val Muted = Color(0xFF92979E)

private const val ZOOM_MIN = 1f
private const val ZOOM_MAX = 4f
private const val ZOOM_STEP = 0.25f

@Composable
fun ReadingSettingsSheet(
    selectedTheme: ReaderTheme,
    onThemeChange: (ReaderTheme) -> Unit,
    selectedEffect: PageTurnEffect,
    onEffectChange: (PageTurnEffect) -> Unit,
    zoomScale: Float,
    onZoomChange: (Float) -> Unit,
    showPageNumber: Boolean,
    onShowPageNumberChange: (Boolean) -> Unit,
    keepScreenAwake: Boolean,
    onKeepScreenAwakeChange: (Boolean) -> Unit,
    onReset: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 620.dp)
            .background(Background)
    ) {

        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "Reading settings",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Make reading comfortable for you", color = Muted, fontSize = 12.sp
                )
            }

            IconButton(
                onClick = onReset,
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(Surface)
            ) {
                Icon(
                    Icons.Default.RestartAlt, contentDescription = "Reset settings", tint = Accent
                )
            }
        }

        HorizontalDivider(color = Color.White.copy(alpha = 0.08f))

        // Scrollable content
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f, fill = false)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            // Theme section
            SettingsSection(
                title = "Appearance", subtitle = "Choose your reading background"
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ReaderTheme.entries.forEach { theme ->
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    if (selectedTheme == theme) Accent.copy(alpha = 0.13f)
                                    else Surface
                                )
                                .clickable { onThemeChange(theme) }
                                .padding(10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(65.dp)
                                    .clip(RoundedCornerShape(9.dp))
                                    .background(theme.background),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    "Aa",
                                    color = theme.textColor,
                                    fontSize = 23.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                if (selectedTheme == theme) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(5.dp)
                                            .size(19.dp)
                                            .clip(CircleShape)
                                            .background(Accent),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            Icons.Default.Check,
                                            contentDescription = "Selected",
                                            tint = Color.Black,
                                            modifier = Modifier.size(13.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(Modifier.height(9.dp))

                            Text(
                                theme.title,
                                color = if (selectedTheme == theme) Accent else Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            // Zoom section
            SettingsSection(
                title = "Reading zoom", subtitle = "Pinch karke bhi zoom kar sakte ho"
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Surface)
                        .padding(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "Page magnification",
                                color = Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                "Chhote letters ko bada karo", color = Muted, fontSize = 11.sp
                            )
                        }

                        Text(
                            "${(zoomScale * 100).toInt()}%",
                            color = Accent,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    Slider(
                        value = zoomScale.coerceIn(ZOOM_MIN, ZOOM_MAX),
                        onValueChange = onZoomChange,
                        valueRange = ZOOM_MIN..ZOOM_MAX,
                        colors = SliderDefaults.colors(
                            thumbColor = Accent,
                            activeTrackColor = Accent,
                            inactiveTrackColor = Color(0xFF45494F)
                        )
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("100%", color = Muted, fontSize = 11.sp)

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            ZoomButton(
                                icon = "minus",
                                onClick = {
                                    onZoomChange((zoomScale - ZOOM_STEP).coerceAtLeast(ZOOM_MIN))
                                }
                            )

                            Spacer(Modifier.width(12.dp))

                            ZoomButton(
                                icon = "plus",
                                onClick = {
                                    onZoomChange((zoomScale + ZOOM_STEP).coerceAtMost(ZOOM_MAX))
                                }
                            )
                        }

                        Text("400%", color = Muted, fontSize = 11.sp)
                    }
                }
            }

            // Animation section
            SettingsSection(
                title = "Page transition", subtitle = "Choose how pages turn"
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                    PageTurnEffect.entries.forEach { effect ->
                        val description = when (effect) {
                            PageTurnEffect.CURL -> "Realistic book page curl"
                            PageTurnEffect.SLIDE -> "Smooth horizontal movement"
                            PageTurnEffect.FLIP -> "Card-style page flip"
                            PageTurnEffect.NONE -> "No transition animation"
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    if (selectedEffect == effect) Accent.copy(alpha = 0.12f)
                                    else Surface
                                )
                                .clickable { onEffectChange(effect) }
                                .padding(15.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        if (selectedEffect == effect) Accent.copy(alpha = 0.2f)
                                        else Color(0xFF34383E)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    when (effect) {
                                        PageTurnEffect.CURL -> "↪"
                                        PageTurnEffect.SLIDE -> "⇄"
                                        PageTurnEffect.FLIP -> "↻"
                                        PageTurnEffect.NONE -> "—"
                                    },
                                    color = Accent,
                                    fontSize = 20.sp
                                )
                            }

                            Spacer(Modifier.width(13.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    effect.title,
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(description, color = Muted, fontSize = 11.sp)
                            }

                            RadioButton(
                                selected = selectedEffect == effect,
                                onClick = { onEffectChange(effect) },
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = Accent, unselectedColor = Muted
                                )
                            )
                        }
                    }
                }
            }

            // Preferences
            SettingsSection(
                title = "Reading preferences", subtitle = "Manage your reading experience"
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Surface)
                ) {
                    PreferenceRow(
                        title = "Show page number",
                        subtitle = "Display current page information",
                        checked = showPageNumber,
                        onCheckedChange = onShowPageNumberChange
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 15.dp),
                        color = Color.White.copy(alpha = 0.08f)
                    )

                    PreferenceRow(
                        title = "Keep screen awake",
                        subtitle = "Prevent screen from turning off",
                        checked = keepScreenAwake,
                        onCheckedChange = onKeepScreenAwakeChange
                    )
                }
            }
        }

        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun SettingsSection(
    title: String, subtitle: String, content: @Composable ColumnScope.() -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(title, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Muted, fontSize = 11.sp)
        }
        content()
    }
}

@Composable
private fun PreferenceRow(
    title: String, subtitle: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(horizontal = 15.dp, vertical = 15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Spacer(Modifier.height(4.dp))
            Text(subtitle, color = Muted, fontSize = 11.sp)
        }

        Switch(
            checked = checked,
            onCheckedChange = null,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Accent,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Color(0xFF45494F),
                uncheckedBorderColor = Color.Transparent
            )
        )
    }
}

@Composable
private fun ZoomButton(icon: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(34.dp)
            .clip(RoundedCornerShape(9.dp))
            .background(Color(0xFF3A3E44))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = if (icon == "plus") Icons.Default.Add else Icons.Default.Remove,
            contentDescription = icon,
            tint = Color.White,
            modifier = Modifier.size(17.dp)
        )
    }
}