package com.tuptup.speech.ui

import android.app.Activity
import android.content.Context
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowInsetsCompat

/**
 * 全屏 Dialog 的窗口 insets 不全：实测 ColorOS（Android 15）上
 * decorFitsSystemWindows=false 的 Dialog 导航栏 inset 报 0（或不可靠），
 * 导致 systemBarsPadding()/navigationBarsPadding() 在 Dialog 里底部等于没加，
 * 底部按钮被手势条/导航栏压住裁切。
 *
 * 兜底：从 Activity 主窗口（edge-to-edge，insets 真实）取 navigationBars 高度，
 * 由各全屏 Dialog 显式加到底部。竖屏锁定场景下 insets 不会中途变化，取一次即可。
 * 真机实测（OnePlus PGZ110 / ColorOS / Android 15）：手势条 inset=48px=16dp。
 * Activity 读不到时调用方自行兜底 16.dp。
 */
fun dialogNavBarBottom(ctx: Context, density: Density): Dp = with(density) {
    val px = runCatching {
        val decor = (ctx as? Activity)?.window?.decorView ?: return@runCatching 0
        WindowInsetsCompat.toWindowInsetsCompat(decor.rootWindowInsets)
            .getInsets(WindowInsetsCompat.Type.navigationBars()).bottom
    }.getOrDefault(0)
    px.toDp()
}
