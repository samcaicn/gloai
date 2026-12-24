package com.tuptup.speech.data

/**
 * 直播平台与开播配置基线（对齐 soundlive-v317「直播设置」页）。
 *
 * 与 [Platforms] 的分工：
 *  - [Platforms] 是运行时采集配置（登录页 / 直播页 URL + 评论节点选择器），沿用旧链路；
 *  - 这里只负责「直播设置」页的展示与配置项（原版 14 个平台名 + 5 个功能开关与间隔），
 *    并给出每个平台对应的采集引擎名（[Item.engine]），保存时回写 platformTag。
 */
object LiveBroadcast {

    data class Item(
        val name: String,
        /** 列表卡片上的一个字图标 */
        val mark: String,
        /** 对应 Platforms.ALL 里的采集配置名；空则用通用评论选择器 */
        val engine: String = "",
    )

    /** 原版平台入口（取自反编译壳 X2/i.1、z2.1/i 的平台枚举） */
    val PLATFORMS: List<Item> = listOf(
        Item("抖音直播", "抖", "抖音"),
        Item("快手直播", "快", "快手"),
        Item("淘宝直播", "淘", "淘宝直播"),
        Item("拼多多普通版", "拼", "拼多多"),
        Item("抖音团购", "团", "抖音"),
        Item("巨量百应", "巨", "抖音"),
        Item("小红书直播", "红", "小红书"),
        Item("视频号直播", "视", "视频号"),
        Item("小红书买手", "买", "小红书"),
        Item("淘宝直播中控", "淘", "淘宝直播"),
        Item("多多直播中控", "多", "拼多多"),
        Item("京东直播中控", "京", "京东直播"),
        Item("快手本地生活", "本", "快手"),
        Item("平台直播通用版", "通"),
    )

    fun byName(name: String): Item? = PLATFORMS.firstOrNull { it.name == name }

    /** 该平台在采集侧的配置名，空则退回通用选择器 */
    fun engineOf(name: String): String = byName(name)?.engine ?: ""

    /**
     * 功能配置项（原版「功能配置」区）：开关 + 触发间隔秒数范围。
     * 间隔为 0 或开关关闭表示不触发该功能。
     */
    data class Feature(
        val key: String,
        val label: String,
        /** 原版校验文案里的短名（场控/智能回复/欢迎回复/报时/插话） */
        val shortLabel: String,
        val defOn: Boolean,
        val defInterval: Int,
        val min: Int,
        val max: Int,
        val intervalLabel: String,
    )

    val FEATURES: List<Feature> = listOf(
        Feature("sceneControl", "场控发送", "场控", true, 300, 60, 3600, "场控间隔（秒）"),
        Feature("smartReply", "智能回复", "智能回复", true, 30, 5, 3600, "智能回复间隔（秒）"),
        Feature("welcomeReply", "欢迎回复", "欢迎回复", true, 30, 5, 3600, "欢迎回复间隔（秒）"),
        Feature("timedReport", "定点报时", "报时", false, 1800, 60, 3600, "报时间隔（秒）"),
        Feature("realtimeTalk", "实时插话", "插话", false, 600, 30, 3600, "插话间隔（秒）"),
    )
}
