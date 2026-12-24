package com.tuptup.speech.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp
import com.tuptup.speech.ui.theme.Muted

/**
 * 通用小组件。
 *
 * 从原 MainScreen.kt 抽出：登录浮层（LoginSheet）需要 [Hint]，
 * MainScreen / HomePage / LiveScreen 这套自造直播 UI 已按反编译复刻要求废弃，
 * 这里只保留仍在用的公共件，避免把登录页一起删掉。
 */
@Composable
fun Hint(text: String) {
    Text(text, color = Muted, fontSize = 12.sp)
}
