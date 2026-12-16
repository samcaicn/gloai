package com.bytedance.android.livesdk.config;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.sp.TTOpenLiveSettingUtil;
import com.bytedance.android.livesdk.performance.LiveSdkInitHelper;
import com.bytedance.android.livesdk.performance.PerformanceSetting;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveInitSettingKeys {
    public static final String CJ_SCHEMA_RISK_INFO_HOSTS = "cj_schema_risk_info_hosts";
    public static final String DNS_OPT_FREE_FLOW_ENABLE = "dns_opt_free_flow_enable";
    public static final String DNS_OPT_METHOD = "dns_opt_method";
    public static final String LIVE_ALLOW_DOWNLOAD_GECKO_RESOURCE = "live_allow_download_gecko_resource_v2";
    public static final String LIVE_ALLOW_RESGITER_GECKO_RESOURCE = "live_allow_resgiter_gecko_resource";
    public static final String LIVE_CERT_CAMERA_EXPLAIN = "live_cert_camera_explain";
    public static final String LIVE_CERT_ENABLE_SHOW_MASK = "live_cert_enable_show_mask";
    public static final String LIVE_CERT_MICROPHONE_EXPLAIN = "live_cert_microphone_explain";
    public static final String LIVE_CERT_STORAGW_EXPLAIN = "live_cert_storagw_explain";
    public static final String LIVE_DRAWER_ENTRANCE_REDESIGN = "live_drawer_entrance_redesign_config";
    public static final String LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO = "live_equal_talk_room_top_margin_ratio";
    public static final String LIVE_GIFT_PANEL_STYLE = "live_gift_panel_style";
    public static final String LIVE_LOGSDK_CONFIG = "live_logsdk_config";
    public static final String LIVE_NEW_COMMON_SLOT = "live_new_common_slot";
    public static final String LIVE_ONLINE_EMOJI_ENABLE = "live_online_emoji_enable";
    public static final String LIVE_PERFORMANCE_SAMPLE_RATE = "live_performance_sample_rate";
    public static final String LIVE_PERFORMANCE_SETTING = "live_performance_setting";
    public static final String LIVE_PLAYER_MONITOR_LOG = "live_player_monitor_log";
    public static final String LIVE_PLAYER_SHARE_CONFIG = "live_player_share_config";
    public static final String LIVE_REDIRECT_CONFIG_URL = "webcast_redirect_config_url";
    public static final String LIVE_WEBVIEW_MONITOR_CONFIG = "saas_webcast_monitor_config";
    public static final String PLAYER_INNER_DRAW_CONFIG = "live_inner_draw_player_config";
    public static final String ROOM_INJECT_FRAMEWORK_DEBUG = "enable_room_inject_framework_debug";
    public static final String SCHEMA_ENTRY = "schema_entry";
    public static final String WEBVIEW_MONITOR_SLARDAR_SWITCH_SET = "tt_live_saas_webview_monitor_config_slardar_android";
    public static boolean canReadPerformanceSettings = false;
    private static PerformanceSetting performanceSetting;

    public static float get_LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO() {
        if (isSettingOpt()) {
            return getFloatValue(LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO, 0.2019f);
        }
        return ((Float) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
    }

    public static String get_WEBVIEW_MONITOR_SLARDAR_SWITCH_SET() {
        if (isSettingOpt()) {
            return getStringValue(WEBVIEW_MONITOR_SLARDAR_SWITCH_SET, "");
        }
        return (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.WEBVIEW_MONITOR_SLARDAR_SWITCH_SET.getValue(), String.class, "com.byted.broadcast.lite");
    }

    public static DrawerGuideConfig get_LIVE_DRAWER_ENTRANCE_REDESIGN() {
        if (isSettingOpt()) {
            return (DrawerGuideConfig) ZeusTransformUtils.preCheckCast(getJsonConfig(LIVE_DRAWER_ENTRANCE_REDESIGN, (Class<Object>) DrawerGuideConfig.class, (Object) null), DrawerGuideConfig.class, "com.byted.broadcast.lite");
        }
        return (DrawerGuideConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_DRAWER_ENTRANCE_REDESIGN.getValue(), DrawerGuideConfig.class, "com.byted.broadcast.lite");
    }

    public static List<String> get_CJ_SCHEMA_RISK_INFO_HOSTS() {
        if (isSettingOpt()) {
            return (List) ZeusTransformUtils.preCheckCast(getJsonConfig(CJ_SCHEMA_RISK_INFO_HOSTS, (Class<ArrayList>) ArrayList.class, new ArrayList()), List.class, "com.byted.broadcast.lite");
        }
        return (List) ZeusTransformUtils.preCheckCast(LiveSettingKeys.CJ_SCHEMA_RISK_INFO_HOSTS.getValue(), List.class, "com.byted.broadcast.lite");
    }

    public static PlayerMonitorConfig get_LIVE_PLAYER_MONITOR_LOG() {
        if (isSettingOpt()) {
            return (PlayerMonitorConfig) ZeusTransformUtils.preCheckCast(getJsonConfig(LIVE_PLAYER_MONITOR_LOG, (Class<PlayerMonitorConfig>) PlayerMonitorConfig.class, new PlayerMonitorConfig()), PlayerMonitorConfig.class, "com.byted.broadcast.lite");
        }
        return (PlayerMonitorConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PLAYER_MONITOR_LOG.getValue(), PlayerMonitorConfig.class, "com.byted.broadcast.lite");
    }

    public static boolean get_ROOM_INJECT_FRAMEWORK_DEBUG() {
        if (isSettingOpt()) {
            return getBooleanValue(ROOM_INJECT_FRAMEWORK_DEBUG, true);
        }
        return ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ROOM_INJECT_FRAMEWORK_DEBUG.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public static int get_LIVE_PERFORMANCE_SAMPLE_RATE() {
        if (isSettingOpt()) {
            return getIntValue(LIVE_PERFORMANCE_SAMPLE_RATE, 300);
        }
        return ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PERFORMANCE_SAMPLE_RATE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
    }

    public static int get_DNS_OPT_METHOD() {
        if (isSettingOpt()) {
            return getIntValue(DNS_OPT_METHOD, 0);
        }
        return ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.DNS_OPT_METHOD.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
    }

    public static boolean get_DNS_OPT_FREE_FLOW_ENABLE() {
        if (isSettingOpt()) {
            return getBooleanValue(DNS_OPT_FREE_FLOW_ENABLE, false);
        }
        return ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.DNS_OPT_FREE_FLOW_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public static PlayerShareConfig get_LIVE_PLAYER_SHARE_CONFIG() {
        if (isSettingOpt()) {
            return (PlayerShareConfig) ZeusTransformUtils.preCheckCast(getJsonConfig(LIVE_PLAYER_SHARE_CONFIG, (Class<PlayerShareConfig>) PlayerShareConfig.class, new PlayerShareConfig()), PlayerShareConfig.class, "com.byted.broadcast.lite");
        }
        return (PlayerShareConfig) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PLAYER_SHARE_CONFIG.getValue(), PlayerShareConfig.class, "com.byted.broadcast.lite");
    }

    public static PerformanceSetting get_LIVE_PERFORMANCE_SETTING() {
        if (canReadPerformanceSettings) {
            if (isSettingOpt()) {
                return (PerformanceSetting) ZeusTransformUtils.preCheckCast(getJsonConfig(LIVE_PERFORMANCE_SETTING, (Class<PerformanceSetting>) PerformanceSetting.class, new PerformanceSetting()), PerformanceSetting.class, "com.byted.broadcast.lite");
            }
            return (PerformanceSetting) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PERFORMANCE_SETTING.getValue(), PerformanceSetting.class, "com.byted.broadcast.lite");
        }
        if (performanceSetting == null) {
            PerformanceSetting performanceSetting2 = new PerformanceSetting();
            performanceSetting = performanceSetting2;
            performanceSetting2.enableReportV1 = false;
        }
        return performanceSetting;
    }

    public static com.bytedance.android.livesdk.u.c.q get_LIVE_LOGSDK_CONFIG() {
        if (isSettingOpt()) {
            return (com.bytedance.android.livesdk.u.c.q) ZeusTransformUtils.preCheckCast(getJsonConfig(LIVE_LOGSDK_CONFIG, (Class<com.bytedance.android.livesdk.u.c.q>) com.bytedance.android.livesdk.u.c.q.class, new com.bytedance.android.livesdk.u.c.q()), com.bytedance.android.livesdk.u.c.q.class, "com.byted.broadcast.lite");
        }
        return (com.bytedance.android.livesdk.u.c.q) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_LOGSDK_CONFIG.getValue(), com.bytedance.android.livesdk.u.c.q.class, "com.byted.broadcast.lite");
    }

    public static Boolean enableInitSettingOpt() {
        return Boolean.valueOf(((ar) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_SDK_INIT_DURATION_OPT.getValue(), ar.class, "com.byted.broadcast.lite")).a);
    }

    public static Boolean enableInitLauncherOpt() {
        return Boolean.valueOf(((ar) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_SDK_INIT_DURATION_OPT.getValue(), ar.class, "com.byted.broadcast.lite")).b);
    }

    public static Boolean enableInitServiceOpt() {
        return Boolean.valueOf(((ar) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_SDK_INIT_DURATION_OPT.getValue(), ar.class, "com.byted.broadcast.lite")).c);
    }

    private static boolean isSettingOpt() {
        return LiveSdkInitHelper.isEnableSettingOpt();
    }

    private static <T> T getJsonConfig(String str, Class<T> cls, T t) {
        String string;
        try {
            if (containLocalKey(str)) {
                string = LiveSdkInitHelper.getLocalSharedPreferences().getString(str, "");
            } else {
                string = LiveSdkInitHelper.getInitSharedPreferences().getString(str, "");
            }
            T t2 = (T) GsonHelper.get().fromJson(string, cls);
            return t2 != null ? t2 : t;
        } catch (Exception e) {
            e.printStackTrace();
            return t;
        }
    }

    private static <T> T getJsonConfig(String str, Type type, T t) {
        String string;
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        try {
            if (containLocalKey(str)) {
                string = LiveSdkInitHelper.getLocalSharedPreferences().getString(str, "");
            } else {
                string = LiveSdkInitHelper.getInitSharedPreferences().getString(str, "");
            }
            T t2 = (T) GsonHelper.get().fromJson(string, type2);
            return t2 != null ? t2 : t;
        } catch (Exception e) {
            e.printStackTrace();
            return t;
        }
    }

    private static float getFloatValue(String str, float f) {
        try {
            if (containLocalKey(str)) {
                return LiveSdkInitHelper.getLocalSharedPreferences().getFloat(str, f);
            }
            return LiveSdkInitHelper.getInitSharedPreferences().getFloat(str, f);
        } catch (Exception e) {
            e.printStackTrace();
            return f;
        }
    }

    private static int getIntValue(String str, int i) {
        try {
            if (containLocalKey(str)) {
                return LiveSdkInitHelper.getLocalSharedPreferences().getInt(str, i);
            }
            return LiveSdkInitHelper.getInitSharedPreferences().getInt(str, i);
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        }
    }

    private static boolean getBooleanValue(String str, boolean z) {
        try {
            if (containLocalKey(str)) {
                return LiveSdkInitHelper.getLocalSharedPreferences().getBoolean(str, z);
            }
            return LiveSdkInitHelper.getInitSharedPreferences().getBoolean(str, z);
        } catch (Exception e) {
            e.printStackTrace();
            return z;
        }
    }

    private static String getStringValue(String str, String str2) {
        try {
            if (containLocalKey(str)) {
                return LiveSdkInitHelper.getLocalSharedPreferences().getString(str, str2);
            }
            return LiveSdkInitHelper.getInitSharedPreferences().getString(str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    private static boolean containLocalKey(String str) {
        return com.bytedance.android.live.core.setting.n.a() && LiveSdkInitHelper.getLocalSharedPreferences().contains(str);
    }

    static {
        TTOpenLiveSettingUtil.update.observeOn(Schedulers.io()).map(new Function() { // from class: com.bytedance.android.livesdk.config.-$$Lambda$LiveInitSettingKeys$72GeYmbQVZD_yRwQk-hvyQ6d8Y8
            public final Object apply(Object obj) {
                return LiveInitSettingKeys.lambda$static$0((Boolean) obj);
            }
        }).map(new Function() { // from class: com.bytedance.android.livesdk.config.-$$Lambda$LiveInitSettingKeys$tH3_uSU5HsoIX2s3-wcnu9Pqxrc
            public final Object apply(Object obj) {
                return LiveInitSettingKeys.lambda$static$1((JsonObject) obj);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.config.-$$Lambda$LiveInitSettingKeys$Y8VEO7hnefRjcnIUEdmuye6v8Jk
            public final void accept(Object obj) {
                TTOpenLiveSettingUtil.settingUpdateFinish.onNext(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ JsonObject lambda$static$0(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            try {
                return (JsonObject) ZeusTransformUtils.preCheckCast(new Gson().fromJson(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveSdkInitHelper.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences("ttlive_open_sdk_shared_pref_cache", 0).getString("key_ttlive_open_sdk_setting", "{}"), JsonObject.class), JsonObject.class, "com.byted.broadcast.lite");
            } catch (Exception e) {
                Log.e("LiveInitSettingKeys", "Gson error", e);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Boolean lambda$static$1(JsonObject jsonObject) throws Exception {
        try {
            return Boolean.valueOf(putSettings(jsonObject));
        } catch (Exception e) {
            Log.e("LiveInitSettingKeys", "putSettings error", e);
            return false;
        }
    }

    private static boolean putSettings(JsonObject jsonObject) {
        if (jsonObject == null) {
            return false;
        }
        SharedPreferences.Editor edit = LiveSdkInitHelper.getInitSharedPreferences().edit();
        if (jsonObject.get("live_sdk_init_duration_opt") != null) {
            edit.putString("live_sdk_init_duration_opt", jsonObject.get("live_sdk_init_duration_opt").toString());
        }
        if (jsonObject.get(LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO) != null) {
            edit.putFloat(LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO, jsonObject.get(LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO).getAsFloat());
        }
        if (jsonObject.get(LIVE_WEBVIEW_MONITOR_CONFIG) != null) {
            edit.putString(LIVE_WEBVIEW_MONITOR_CONFIG, jsonObject.get(LIVE_WEBVIEW_MONITOR_CONFIG).toString());
        }
        if (jsonObject.get(WEBVIEW_MONITOR_SLARDAR_SWITCH_SET) != null) {
            edit.putString(WEBVIEW_MONITOR_SLARDAR_SWITCH_SET, jsonObject.get(WEBVIEW_MONITOR_SLARDAR_SWITCH_SET).toString());
        }
        if (jsonObject.get(LIVE_DRAWER_ENTRANCE_REDESIGN) != null) {
            edit.putString(LIVE_DRAWER_ENTRANCE_REDESIGN, jsonObject.get(LIVE_DRAWER_ENTRANCE_REDESIGN).toString());
        }
        if (jsonObject.get(CJ_SCHEMA_RISK_INFO_HOSTS) != null) {
            edit.putString(CJ_SCHEMA_RISK_INFO_HOSTS, jsonObject.get(CJ_SCHEMA_RISK_INFO_HOSTS).toString());
        }
        if (jsonObject.get(LIVE_GIFT_PANEL_STYLE) != null) {
            edit.putInt(LIVE_GIFT_PANEL_STYLE, jsonObject.get(LIVE_GIFT_PANEL_STYLE).getAsInt());
        }
        if (jsonObject.get(PLAYER_INNER_DRAW_CONFIG) != null) {
            edit.putString(PLAYER_INNER_DRAW_CONFIG, jsonObject.get(PLAYER_INNER_DRAW_CONFIG).toString());
        }
        if (jsonObject.get(LIVE_PLAYER_MONITOR_LOG) != null) {
            edit.putString(LIVE_PLAYER_MONITOR_LOG, jsonObject.get(LIVE_PLAYER_MONITOR_LOG).toString());
        }
        if (jsonObject.get(ROOM_INJECT_FRAMEWORK_DEBUG) != null) {
            edit.putBoolean(ROOM_INJECT_FRAMEWORK_DEBUG, jsonObject.get(ROOM_INJECT_FRAMEWORK_DEBUG).getAsBoolean());
        }
        if (jsonObject.get(LIVE_CERT_ENABLE_SHOW_MASK) != null) {
            edit.putBoolean(LIVE_CERT_ENABLE_SHOW_MASK, jsonObject.get(LIVE_CERT_ENABLE_SHOW_MASK).getAsBoolean());
        }
        if (jsonObject.get(LIVE_CERT_CAMERA_EXPLAIN) != null) {
            edit.putString(LIVE_CERT_CAMERA_EXPLAIN, jsonObject.get(LIVE_CERT_CAMERA_EXPLAIN).getAsString());
        }
        if (jsonObject.get(LIVE_CERT_MICROPHONE_EXPLAIN) != null) {
            edit.putString(LIVE_CERT_MICROPHONE_EXPLAIN, jsonObject.get(LIVE_CERT_MICROPHONE_EXPLAIN).getAsString());
        }
        if (jsonObject.get(LIVE_CERT_STORAGW_EXPLAIN) != null) {
            edit.putString(LIVE_CERT_STORAGW_EXPLAIN, jsonObject.get(LIVE_CERT_STORAGW_EXPLAIN).getAsString());
        }
        if (jsonObject.get(LIVE_REDIRECT_CONFIG_URL) != null) {
            edit.putString(LIVE_REDIRECT_CONFIG_URL, jsonObject.get(LIVE_REDIRECT_CONFIG_URL).getAsString());
        }
        if (jsonObject.get(LIVE_ALLOW_DOWNLOAD_GECKO_RESOURCE) != null) {
            edit.putBoolean(LIVE_ALLOW_DOWNLOAD_GECKO_RESOURCE, jsonObject.get(LIVE_ALLOW_DOWNLOAD_GECKO_RESOURCE).getAsBoolean());
        }
        if (jsonObject.get(SCHEMA_ENTRY) != null) {
            edit.putString(SCHEMA_ENTRY, jsonObject.get(SCHEMA_ENTRY).toString());
        }
        if (jsonObject.get(LIVE_ONLINE_EMOJI_ENABLE) != null) {
            edit.putBoolean(LIVE_ONLINE_EMOJI_ENABLE, jsonObject.get(LIVE_ONLINE_EMOJI_ENABLE).getAsBoolean());
        }
        if (jsonObject.get(LIVE_PERFORMANCE_SAMPLE_RATE) != null) {
            edit.putInt(LIVE_PERFORMANCE_SAMPLE_RATE, jsonObject.get(LIVE_PERFORMANCE_SAMPLE_RATE).getAsInt());
        }
        if (jsonObject.get(LIVE_ALLOW_RESGITER_GECKO_RESOURCE) != null) {
            edit.putBoolean(LIVE_ALLOW_RESGITER_GECKO_RESOURCE, jsonObject.get(LIVE_ALLOW_RESGITER_GECKO_RESOURCE).getAsBoolean());
        }
        if (jsonObject.get(DNS_OPT_METHOD) != null) {
            edit.putInt(DNS_OPT_METHOD, jsonObject.get(DNS_OPT_METHOD).getAsInt());
        }
        if (jsonObject.get(DNS_OPT_FREE_FLOW_ENABLE) != null) {
            edit.putBoolean(DNS_OPT_FREE_FLOW_ENABLE, jsonObject.get(DNS_OPT_FREE_FLOW_ENABLE).getAsBoolean());
        }
        if (jsonObject.get(LIVE_PLAYER_SHARE_CONFIG) != null) {
            edit.putString(LIVE_PLAYER_SHARE_CONFIG, jsonObject.get(LIVE_PLAYER_SHARE_CONFIG).toString());
        }
        if (jsonObject.get(LIVE_NEW_COMMON_SLOT) != null) {
            edit.putBoolean(LIVE_NEW_COMMON_SLOT, jsonObject.get(LIVE_NEW_COMMON_SLOT).getAsBoolean());
        }
        if (jsonObject.get(LIVE_PERFORMANCE_SETTING) != null) {
            edit.putString(LIVE_PERFORMANCE_SETTING, jsonObject.get(LIVE_PERFORMANCE_SETTING).toString());
        }
        if (jsonObject.get(LIVE_LOGSDK_CONFIG) != null) {
            edit.putString(LIVE_LOGSDK_CONFIG, jsonObject.get(LIVE_LOGSDK_CONFIG).toString());
        }
        return edit.commit();
    }

    public static int get_LIVE_GIFT_PANEL_STYLE() {
        return ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_GIFT_PANEL_STYLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
    }
}
