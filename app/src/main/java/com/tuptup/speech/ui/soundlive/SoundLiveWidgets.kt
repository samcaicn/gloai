package com.tuptup.speech.ui.soundlive

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tuptup.speech.ui.theme.*

/** 快直播橙红视觉 token，与 reverse/apks/yingling/prototype/index.html 一致 */
object SlColors {
    val BrandLine = Color(0xFFFFE1D5)
    val HeroStart = Color(0xFFFF7A4D)
    val HeroEnd = Color(0xFFE8431A)
    val LogoStart = Color(0xFFFF8A5B)
    val LogoEnd = Color(0xFFE8431A)
    val OkSoft = Color(0xFFE8F8EE)
    val LiveSoft = Color(0xFFFFEEEE)
}

@Composable
fun SlBrandLogo(size: Dp = 72.dp) {
    Box(
        modifier = Modifier.size(size).clip(RoundedCornerShape(size * 0.28f))
            .background(Brush.linearGradient(listOf(SlColors.LogoStart, SlColors.LogoEnd))),
        contentAlignment = Alignment.Center
    ) {
        Icon(Icons.Default.FlashOn, contentDescription = "快直播", tint = Color.White,
            modifier = Modifier.size(size * 0.56f))
    }
}

@Composable
fun SlTopBar(title: String, onBack: (() -> Unit)? = null, right: (@Composable () -> Unit)? = null) {
    Row(
        modifier = Modifier.fillMaxWidth().height(56.dp).background(Card)
            .border(0.5.dp, Line).padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            Text("‹", fontSize = 28.sp, color = TextMain,
                modifier = Modifier.size(40.dp).clip(RoundedCornerShape(10.dp))
                    .clickable(onClick = onBack).wrapContentSize(Alignment.Center))
            Spacer(Modifier.width(4.dp))
        }
        Text(title, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, color = TextMain,
            modifier = Modifier.weight(1f))
        right?.invoke()
    }
}

@Composable
fun SlSectionTitle(text: String, modifier: Modifier = Modifier) {
    Row(modifier = modifier.padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(width = 3.dp, height = 14.dp).clip(RoundedCornerShape(2.dp)).background(Accent))
        Spacer(Modifier.width(7.dp))
        Text(text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextMain)
    }
}

@Composable
fun SlCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
            .background(Card).border(BorderStroke(0.5.dp, Line), RoundedCornerShape(14.dp))
            .padding(14.dp),
        content = content,
    )
}

@Composable
fun SlPrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true) {
    Button(onClick = onClick, enabled = enabled, modifier = modifier.fillMaxWidth().height(48.dp),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Color.White)
    ) { Text(text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold) }
}

@Composable
fun SlGhostButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(onClick = onClick, modifier = modifier.height(44.dp), shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(containerColor = AccentSoft, contentColor = AccentDeep)
    ) { Text(text, fontSize = 13.sp, fontWeight = FontWeight.Medium) }
}

@Composable
fun SlChip(text: String, onClick: (() -> Unit)? = null, active: Boolean = false, modifier: Modifier = Modifier) {
    val bg = if (active) Accent else AccentSoft
    val fg = if (active) Color.White else AccentDeep
    Box(
        modifier = modifier.clip(RoundedCornerShape(14.dp)).background(bg)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(horizontal = 10.dp, vertical = 5.dp),
        contentAlignment = Alignment.Center
    ) { Text(text, fontSize = 11.sp, color = fg, fontWeight = FontWeight.Medium) }
}

@Composable
fun SlAvatar(char: String, gold: Boolean = false, size: Dp = 44.dp) {
    val start = if (gold) Color(0xFFFFB020) else SlColors.LogoStart
    val end = if (gold) Color(0xFFFF7A4D) else SlColors.LogoEnd
    Box(modifier = Modifier.size(size).clip(RoundedCornerShape(size / 2))
        .background(Brush.linearGradient(listOf(start, end))),
        contentAlignment = Alignment.Center
    ) { Text(char.take(1).ifBlank { "快" }, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }
}

@Composable
fun SlKeyValue(label: String, value: String, valueColor: Color = Muted, onClick: (() -> Unit)? = null) {
    Row(modifier = Modifier.fillMaxWidth()
        .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
        .padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, fontSize = 13.sp, color = TextMain)
        Spacer(Modifier.weight(1f))
        Text(value, fontSize = 12.sp, color = valueColor, maxLines = 1, overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(start = 8.dp))
    }
}

@Composable
fun SlHero(title: String, subtitle: String) {
    Column(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp))
        .background(Brush.linearGradient(listOf(SlColors.HeroStart, SlColors.HeroEnd))).padding(18.dp)
    ) {
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
        Spacer(Modifier.height(6.dp))
        Text(subtitle, fontSize = 12.sp, color = Color.White.copy(alpha = 0.92f), lineHeight = 19.sp)
    }
}

@Composable
fun SlField(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true,
    minHeight: Dp = 46.dp,
    mono: Boolean = false,
) {
    OutlinedTextField(
        value = value, onValueChange = onValueChange,
        placeholder = { Text(hint, fontSize = 12.sp, color = Ink3) },
        singleLine = singleLine,
        modifier = modifier.fillMaxWidth().heightIn(min = minHeight),
        shape = RoundedCornerShape(10.dp),
        textStyle = androidx.compose.ui.text.TextStyle(
            fontSize = 13.sp, color = TextMain,
            fontFamily = if (mono) androidx.compose.ui.text.font.FontFamily.Monospace else null,
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Accent, unfocusedBorderColor = Line,
            focusedContainerColor = Card2, unfocusedContainerColor = Card2, cursorColor = Accent,
        ),
    )
}
