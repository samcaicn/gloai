package com.lvmu.livematting

/**
 * 合成模式（背景被「去除」后露出的内容）。
 *
 * 「原景」是调试对照档：不做任何合成，用来确认输入画面与时序重建没有引入偏差。
 */
enum class CompositeMode(val label: String) {
    /** 直通相机画面（调试对照） */
    ORIGINAL("原景"),

    /** 透明棋盘格：检验 alpha 边缘质量的标准视图 */
    TRANSPARENT("透明"),

    /** 纯色背景（直播常用，颜色可调） */
    SOLID("纯色"),

    /** 背景板高斯模糊（隐私/虚化模式） */
    BLUR("虚化"),
}

/** 合成参数（渲染器 uniform 的镜像，UI 可实时调整）。 */
data class MattingParams(
    val mode: CompositeMode = CompositeMode.TRANSPARENT,

    /** 纯色模式背景色 */
    val bgColor: Int = 0xFF101010.toInt(),

    /**
     * alpha 过渡带半宽：把 mask 的 0.5 判决面向外/向内平移，>0 更羽化、<0 更收紧。
     * 0.08 ≈ 边缘 1 像素左右的柔化（256 分辨率坐标）。
     */
    val feather: Float = 0.08f,

    /** 背景重建时间窗（帧）——修改后重建器会重置，见 CameraController.setWindow。 */
    val window: Int = 24,
) {
    val bgRgb: FloatArray
        get() = floatArrayOf(
            ((bgColor shr 16) and 0xFF) / 255f,
            ((bgColor shr 8) and 0xFF) / 255f,
            (bgColor and 0xFF) / 255f,
        )

    companion object {
        /** 支持的窗口档位（UI 提供 12/24/36 三档）。 */
        val WINDOW_CHOICES = listOf(12, 24, 36)
    }
}
