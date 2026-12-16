package com.bytedance.android.live.core.setting;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SettingGuard.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private static String f3579a = "ttlive_setting_guard_log_type";

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LiveSettingOldContext.b("SettingGuard", str);
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LiveSettingOldContext.a("SettingGuard", str);
    }

    public static void a(String str, Throwable th) {
        if (th == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = " ";
        }
        LiveSettingOldContext.a("SettingGuard", str, th);
    }

    public static void b(String str, Throwable th) {
        if (str == null) {
            str = " ";
        }
        if (th == null) {
            try {
                th = new Throwable(str);
            } catch (Throwable th2) {
                LiveSettingOldContext.a("ensureNotReachHereTest", "error occur!", th2);
                return;
            }
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingConfig.LIVE_ENABLE_SETTING_MONITOR.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            LiveSettingOldContext.a(f3579a, th, "[SettingGuard]" + str);
            return;
        }
        LiveSettingOldContext.a("SettingGuard", str, th);
    }

    public static void a(String str, Map<String, String> map, Map<String, Number> map2) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        LiveSettingOldContext.b("SettingGuard", "setting_step: " + str);
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingConfig.LIVE_ENABLE_SETTING_MONITOR.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            try {
                if (map3 == null) {
                    map3 = Collections.emptyMap();
                }
                JSONObject jSONObject = new JSONObject(map3);
                if (map4 == null) {
                    map4 = Collections.emptyMap();
                }
                JSONObject jSONObject2 = new JSONObject(map4);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject.put("step", str);
                LiveSettingOldContext.a("ttlive_setting_diagnose", jSONObject, jSONObject2, jSONObject3);
            } catch (JSONException e) {
                LiveSettingOldContext.a("SettingGuard", "sendSettingInitStep format json failed", e);
            }
        }
    }
}
