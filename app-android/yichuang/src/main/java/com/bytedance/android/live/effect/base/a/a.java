package com.bytedance.android.live.effect.base.a;

import com.bytedance.android.livesdk.ao.c;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LivePluginProperties.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface a {

    /* renamed from: a, reason: collision with root package name */
    public static final c<Integer> f3844a = new c<>("live_filter_id", -1);

    /* renamed from: b, reason: collision with root package name */
    public static final c<Map<String, Double>> f3845b = new c<>("live_filter_level_map", new HashMap());

    /* renamed from: c, reason: collision with root package name */
    public static final c<Long> f3846c = new c<>("live_filter_change_time", -1L);
    public static final c<Map<String, Boolean>> d = new c<>("gesture_magic_guide_v2", new HashMap());
    public static final c<Map<String, String>> e = new c<>("gesture_magic_old_select_composer_path_map", new HashMap());
    public static final c<Boolean> f = new c<>("gesture_magic_switch", true);
    public static final c<Boolean> g = new c<>("gesture_magic_switch_v2", false);
    public static final c<Boolean> h = new c<>("live_enable_beauty", true);
    public static final c<Boolean> i = new c<>("gesture_magic_guide_flag", true);
    public static final c<Integer> j = new c<>("current_sticker_page_position", 0);
    public static final c<String> k = new c<>("live_effect_resource_current_version", "");
    public static final c<Map<String, Long>> l = new c<>("force_insert_sticker_time_record", new HashMap());
    public static final c<Boolean> m = new c<>("live_beauty_share_data_enable", true);
    public static final c<Boolean> n = new c<>("live_preview_beauty_show_state", false);
    public static final c<Boolean> o = new c<>("live_preview_makeup_show_state", false);
    public static final c<Boolean> p = new c<>("live_preview_filter_show_state", false);
    public static final c<Integer> q = new c<>("live_preview_filter_intensity", 0);
    public static final c<Integer> r = new c<>("live_preview_filter_default_intensity", 0);
    public static final c<Long> s = new c<>("live_sound_effect_selected_id", 0L);
    public static final c<Boolean> t = new c<>("live_sound_effect_show_audition_popup", true);
    public static final c<Boolean> u = new c<>("live_sound_effect_show_guide_popup", true);
}
