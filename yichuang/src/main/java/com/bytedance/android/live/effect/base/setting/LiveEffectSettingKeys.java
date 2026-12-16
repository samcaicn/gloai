package com.bytedance.android.live.effect.base.setting;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface LiveEffectSettingKeys {
    public static final SettingKey<Boolean> ENABLE_EFFECT_TOOL_DIALOG = new SettingKey<>("live_enable_migrated_beauty", false, "是否启动工具线面板");
    public static final SettingKey<Integer> START_LIVE_STYLE = new SettingKey<>("start_live_style_v2", 1, "开播页样式", "0:旧样式", "1:新样式");
    public static final SettingKey<Boolean> LIVE_STICKER_FAVORITE_ENABLE = new SettingKey<>("live_sticker_favorite_enable", "道具面板收藏功能开关", false, true, "true:开启", "false:关闭");
    public static final SettingKey<Boolean> LIVE_ENABLE_BEAUTY_SWITCH_BUTTON = new SettingKey<>("live_enable_beauty_switch", "是否开启美颜开关", false, true);
    public static final SettingKey<Boolean> LIVE_ENABLE_VCD_EFFECT = new SettingKey<>("live_enable_vcd_effect", "VCD特效", true, true);
    public static final HookSettingKey<Integer> LIVE_SMALL_BEAUTY_AB_GROUP = new HookSettingKey<>("live_small_beauty_ab_group", 0, "直播小项AB分组");
    public static final SettingKey<Long> LIVE_FACE_STICKER_EFFECTIVELY_USE_TIME = new SettingKey<>("live_face_sticker_effectively_use_time", 30L, "贴纸使用行为的统计时长");
    public static final SettingKey<Long> LIVE_FILTER_EFFECTIVELY_USE_TIME = new SettingKey<>("live_filter_effectively_use_time", 30L, "滤镜使用行为的统计时长");
    public static final SettingKey<Boolean> LIVE_SOUND_EFFECT_REMEMBER = new SettingKey<>("live_sound_effect_remember", "是否开启声效选中记忆", false, false);
}
