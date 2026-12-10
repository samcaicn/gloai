package com.tuptup.speech.ui

import android.app.Activity
import android.content.Context
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Density
import androidx.core.view.WindowInsetsCompat

/**
 * 全屏 Dialog 的窗口 insets 不全：实测 ColorOS（Android 15）上
 * decorFitsSystemWindows=false 的 Dialog 只报状态栏 inset，底部导航栏 inset 报 0，
 * 导致 systemBarsPadding()/navigationBarsPadding() 在 Dialog 里底部等于没加，
 * 底部按钮被手势条/导航栏压住裁切。
 *
 * 兜底：从 Activity 主窗口（edge-to-edge，insets 真实）取 navigationBars 高度，
 * 由各全屏 Dialog 显式加到底部。竖屏锁定场景下 insets 不会中途变化，取一次即可。
 */
fun dialogNavBarBottom(ctx: Context, density: Density): Dp = with(density) {
    runCatching {
        val decor = (ctx as? Activity)?.window?.decorView ?: return@runCatching 0.dp
        val bottom = WindowInsetsCompat.toWindowInsetsCompat(decor.rootWindowInsets)
            .getInsets(WindowInsetsCompat.Type.navigationBars()).bottom
        bottom.toDp()
    }.getOrDefault(0.dp)
}
