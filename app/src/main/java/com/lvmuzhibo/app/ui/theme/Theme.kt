package com.lvmuzhibo.app.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// 「LvMuZhibo」品牌色板（对齐 design/prototype.html + DESIGN.md v1）
// 保留旧变量名以兼容所有页面引用，色值统一替换为原型 token。
val Accent = Color(0xFFFF5A2C)          // brand 主色：开播/激活/强调
val AccentDeep = Color(0xFFE8431A)      // brand-700：按下态、深色文字
val AccentSoft = Color(0xFFFFF1EB)      // brand-050：选中浅底
val Bg = Color(0xFFF4F5F7)              // bg 页面背景
val Card = Color(0xFFFFFFFF)            // surface 卡片白
val Card2 = Color(0xFFFAFAFB)           // surface-2 次级面板
val Line = Color(0xFFECEEF1)            // line 描边
val LineStrong = Color(0xFFE2E5EA)      // line-strong 强描边
val Muted = Color(0xFF6B7280)           // ink-2 次级文字
val Ink3 = Color(0xFF9CA3AF)            // ink-3 辅助文字
val TextMain = Color(0xFF181A1F)        // ink 主文字
val Success = Color(0xFF16A34A)         // ok 成功/已登录
val Danger = Color(0xFFDC2626)          // err 错误/结束
val Gold = Color(0xFFFFB020)            // accent 辅助强调
val AiPurple = Color(0xFF7C5CFC)        // AI 回复专属色

@Composable
fun LvmuTheme(content: @Composable () -> Unit) {
    val colors = lightColorScheme(
        primary = Accent,
        onPrimary = Color.White,
        primaryContainer = AccentSoft,
        onPrimaryContainer = AccentDeep,
        secondary = Success,
        onSecondary = Color.White,
        surface = Card,
        onSurface = TextMain,
        surfaceVariant = Card2,
        onSurfaceVariant = Muted,
        background = Bg,
        onBackground = TextMain,
        error = Danger,
        outline = Line
    )
    MaterialTheme(colorScheme = colors, content = content)
}
