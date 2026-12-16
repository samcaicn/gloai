package com.bytedance.android.live.core.setting;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.widget.Toast;
import com.bytedance.android.live.core.setting.v2.SettingCacheV2;
import com.bytedance.android.live.core.setting.v2.tools.SettingReportMonitor;
import com.bytedance.android.live.core.setting.v2.tools.VerifyTools;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SettingCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    private static SharedPreferences f3572b;

    /* renamed from: c, reason: collision with root package name */
    private static SharedPreferences f3573c;

    /* renamed from: a, reason: collision with root package name */
    public static PublishSubject<Boolean> f3571a = PublishSubject.create();
    private static List<String> d = new CopyOnWriteArrayList();
    private static Map<String, JSONObject> e = new HashMap();
    private static Map<String, Map<String, Object>> f = new HashMap();
    private static Map<String, Map<String, Object>> g = new ConcurrentHashMap();

    static {
        l.a("Setting Cache static block init start");
        a();
        f3571a.observeOn(Schedulers.io()).map(new Function() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$j$eLxI5DG4qqcHP1Zb4lFhRTMzgcI
            public final Object apply(Object obj) {
                JSONObject a2;
                a2 = j.a((Boolean) obj);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$j$cEsUOiXLMxbUhhALzbez_ai6AZo
            public final void accept(Object obj) {
                j.a((JSONObject) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$j$2zb-Yx25XhwZ1Cw0-CT6gvZ_9Ew
            public final void accept(Object obj) {
                l.b("SettingCache update settings subscribe exception", (Throwable) obj);
            }
        });
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        f.clear();
        f.put("key_ttlive_sdk_setting", hashMap);
        f.put("TT_APP_SETTING", hashMap2);
        f.put("TT_USER_SETTING", hashMap3);
        l.a("Setting Cache static block init finish");
    }

    private static SharedPreferences a() {
        SharedPreferences sharedPreferences = f3572b;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        l.a("getOrInitLocalSettingPref called, LOCAL_SETTING_PREF is null");
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            l.b("getOrInitLocalSettingPref - context is null", new Exception("getOrInitLocalSettingPref - context is null"));
            return null;
        }
        f3572b = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences("ttlive_sdk_shared_pref_cache", 0);
        try {
            JSONObject jSONObject = new JSONObject(f3572b.getString("key_ttlive_sdk_setting", "{}"));
            e.put("key_ttlive_sdk_setting", jSONObject);
            l.a("init_and_put_in_cache_success", null, Collections.singletonMap("local_setting_key_count", Integer.valueOf(jSONObject.length())));
        } catch (Exception e2) {
            l.b("getOrInitLocalSettingPref - key_ttlive_sdk_setting failed", e2);
            e.put("key_ttlive_sdk_setting", new JSONObject());
        }
        try {
            e.put("TT_APP_SETTING", new JSONObject(f3572b.getString("TT_APP_SETTING", "{}")));
        } catch (Exception e3) {
            l.a("getOrInitLocalSettingPref called, KEY_TT_APP_SETTING load failed, use default", e3);
            e.put("TT_APP_SETTING", new JSONObject());
        }
        try {
            e.put("TT_USER_SETTING", new JSONObject(f3572b.getString("TT_USER_SETTING", "{}")));
        } catch (Exception e4) {
            l.a("getOrInitLocalSettingPref called, KEY_TT_USER_SETTING load failed, use default", e4);
            e.put("TT_USER_SETTING", new JSONObject());
        }
        return f3572b;
    }

    private static SharedPreferences b() {
        if (f3573c == null) {
            if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                return null;
            }
            f3573c = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences("ttlive_sdk_shared_pref_cache_local_test", 0);
        }
        return f3573c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONObject a(Boolean bool) throws Exception {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        l.a("receive_update_signal", Collections.singletonMap("update", String.valueOf(bool)), null);
        if (bool.booleanValue()) {
            try {
                jSONObject = new JSONObject(a().getString("key_ttlive_sdk_setting", ""));
            } catch (Exception e2) {
                e = e2;
            }
            try {
                LiveSettingOldContext.c("SettingDiagnose", "SettingCache update singal received; and update is true; load from local finished");
                return jSONObject;
            } catch (Exception e3) {
                e = e3;
                jSONObject2 = jSONObject;
                l.b("SettingCache update settings failed", e);
                return jSONObject2;
            }
        }
        l.b("SettingCache update singal received; but update is false", null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(JSONObject jSONObject) throws Exception {
        if (jSONObject != null) {
            a("key_ttlive_sdk_setting", jSONObject);
            l.a("receive_update_signal_and_success", null, null);
        } else {
            l.b("SettingCache subscribe receive empty json", null);
        }
    }

    private static void a(final String str, final JSONObject jSONObject) {
        if (jSONObject != null) {
            e.put(str, jSONObject);
            l.a("start updateABTest, key=" + str);
            f.clear();
            if (f.get(str) != null) {
                ((Map) ZeusTransformUtils.preCheckCast(f.get(str), Map.class, "com.byted.broadcast.lite")).clear();
            }
            Observable.just(1).observeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$j$RxIcggUkZrvvJKnJ7_vxRo3wq30
                public final void accept(Object obj) {
                    j.a(str, jSONObject, (Integer) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.core.setting.-$$Lambda$j$QFpOgOkoiFMnCnt0ro60X6ZK6qQ
                public final void accept(Object obj) {
                    l.b("updateABTest subscribe exception", (Throwable) obj);
                }
            });
            return;
        }
        l.b("updateABTest; jsonObject=null, key=" + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, JSONObject jSONObject, Integer num) throws Exception {
        ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences("ttlive_sdk_shared_pref_cache", 0).edit().putString(str, jSONObject.toString()).apply();
    }

    private static boolean a(String str, String str2, boolean z) {
        Object opt;
        if (c() && b() != null && b().contains(str2)) {
            return b().getBoolean(str2, z);
        }
        JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(e.get(str), JSONObject.class, "com.byted.broadcast.lite");
        if (jSONObject != null && (opt = jSONObject.opt(str2)) != null) {
            Boolean a2 = a(opt);
            if (a2 != null) {
                return a2.booleanValue();
            }
            Integer b2 = b(opt);
            if (b2 != null) {
                return b2.intValue() != 0;
            }
        }
        return z;
    }

    private static Boolean a(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            return (Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite");
        }
        if (!ZeusTransformUtils.instanceOf(obj, String.class)) {
            return null;
        }
        String str = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
        if ("true".equalsIgnoreCase(str)) {
            return true;
        }
        return "false".equalsIgnoreCase(str) ? false : null;
    }

    private static Integer b(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
            return (Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite");
        }
        if (ZeusTransformUtils.instanceOf(obj, Number.class)) {
            return Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
        }
        if (!ZeusTransformUtils.instanceOf(obj, String.class)) {
            return null;
        }
        try {
            return Integer.valueOf((int) Double.parseDouble((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite")));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static int a(String str, String str2, int i) {
        if (c() && b() != null && b().contains(str2)) {
            return b().getInt(str2, i);
        }
        return e.get(str) == null ? i : ((JSONObject) ZeusTransformUtils.preCheckCast(e.get(str), JSONObject.class, "com.byted.broadcast.lite")).optInt(str2, i);
    }

    private static long a(String str, String str2, long j) {
        if (c() && b() != null && b().contains(str2)) {
            return b().getLong(str2, j);
        }
        return e.get(str) == null ? j : ((JSONObject) ZeusTransformUtils.preCheckCast(e.get(str), JSONObject.class, "com.byted.broadcast.lite")).optLong(str2, j);
    }

    private static String a(String str, String str2, String str3) {
        if (c() && b() != null && b().contains(str2)) {
            return b().getString(str2, str3);
        }
        return e.get(str) == null ? str3 : ((JSONObject) ZeusTransformUtils.preCheckCast(e.get(str), JSONObject.class, "com.byted.broadcast.lite")).optString(str2, str3);
    }

    private static float a(String str, String str2, float f2) {
        if (c() && b() != null && b().contains(str2)) {
            return b().getFloat(str2, f2);
        }
        return e.get(str) == null ? f2 : (float) ((JSONObject) ZeusTransformUtils.preCheckCast(e.get(str), JSONObject.class, "com.byted.broadcast.lite")).optDouble(str2, f2);
    }

    private static double a(String str, String str2, double d2) {
        if (!c() || b() == null || !b().contains(str2)) {
            return e.get(str) == null ? d2 : ((JSONObject) ZeusTransformUtils.preCheckCast(e.get(str), JSONObject.class, "com.byted.broadcast.lite")).optDouble(str2, d2);
        }
        try {
            return Double.parseDouble(b().getString(str2, String.valueOf(d2)));
        } catch (Exception e2) {
            e2.printStackTrace();
            return d2;
        }
    }

    private static <T> T a(String str, String str2, Type type, T t) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        try {
            if (f.get(str) == null) {
                f.put(str, new HashMap());
            }
            if (((Map) ZeusTransformUtils.preCheckCast(f.get(str), Map.class, "com.byted.broadcast.lite")).containsKey(str2)) {
                try {
                    T t2 = (T) ((Map) ZeusTransformUtils.preCheckCast(f.get(str), Map.class, "com.byted.broadcast.lite")).get(str2);
                    return t2 != null ? t2 : t;
                } catch (Exception unused) {
                }
            }
            String optString = e.get(str) != null ? ((JSONObject) ZeusTransformUtils.preCheckCast(e.get(str), JSONObject.class, "com.byted.broadcast.lite")).optString(str2, "") : "";
            if (c() && b() != null && b().contains(str2)) {
                optString = b().getString(str2, optString);
            }
            T t3 = (T) n.c().fromJson(optString, type2);
            if (t3 == null) {
                ((Map) ZeusTransformUtils.preCheckCast(f.get(str), Map.class, "com.byted.broadcast.lite")).remove(str2);
                return t;
            }
            ((Map) ZeusTransformUtils.preCheckCast(f.get(str), Map.class, "com.byted.broadcast.lite")).put(str2, t3);
            return t3;
        } catch (Exception e2) {
            LiveSettingOldContext.a("SettingCache", "getObject", e2);
            if (f.get(str) != null) {
                ((Map) ZeusTransformUtils.preCheckCast(f.get(str), Map.class, "com.byted.broadcast.lite")).remove(str2);
            }
            return t;
        }
    }

    private static Object a(Object obj, String str) {
        try {
            Object a2 = SettingCacheV2.f3515a.a("__origin_Type__" + str);
            if (ZeusTransformUtils.instanceOf(a2, Integer.class) && ZeusTransformUtils.instanceOf(obj, String.class)) {
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(a2, Integer.class, "com.byted.broadcast.lite")).intValue();
                if (intValue == 0) {
                    return new JSONObject(String.valueOf(obj));
                }
                if (intValue == 1) {
                    return new JSONArray(String.valueOf(obj));
                }
            }
            return obj;
        } catch (Exception e2) {
            LiveSettingOldContext.a("SettingCache", e2);
            return obj;
        }
    }

    public static Object a(String str, String str2) {
        if (c()) {
            if (SettingIncStrategy.f3547a.b()) {
                if (SettingCacheV2.f3515a.c(str2)) {
                    return a(SettingCacheV2.f3515a.b(str2), str2);
                }
            } else if (b() != null && b().contains(str2)) {
                return b().getAll().get(str2);
            }
        }
        if (SettingIncStrategy.f3547a.b()) {
            return a(SettingCacheV2.f3515a.a(str2), str2);
        }
        JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(e.get(str), JSONObject.class, "com.byted.broadcast.lite");
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.get(str2);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static <T> T a(String str, String str2, Type type, T t, boolean z) {
        return (T) a(str, str2, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), t, null, z, false);
    }

    public static <T> T a(String str, String str2, Type type, T t, T t2, boolean z, boolean z2) {
        T t3;
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        if (SettingIncStrategy.f3547a.b()) {
            if (z2) {
                return (T) SettingCacheV2.f3515a.a(str2, type2, LiveSettingOldContext.b());
            }
            return (T) SettingCacheV2.f3515a.a(str2, t, type2, z, LiveSettingOldContext.b());
        }
        if (z && g.get(str) != null && ((Map) ZeusTransformUtils.preCheckCast(g.get(str), Map.class, "com.byted.broadcast.lite")).containsKey(str2)) {
            try {
                return (T) ((Map) ZeusTransformUtils.preCheckCast(g.get(str), Map.class, "com.byted.broadcast.lite")).get(str2);
            } catch (Exception unused) {
            }
        }
        a();
        if (type2 == Boolean.class) {
            t3 = (T) Boolean.valueOf(a(str, str2, ((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, "com.byted.broadcast.lite")).booleanValue()));
        } else if (type2 == Integer.class || type2 == Short.class) {
            t3 = (T) Integer.valueOf(a(str, str2, ((Integer) ZeusTransformUtils.preCheckCast(t, Integer.class, "com.byted.broadcast.lite")).intValue()));
        } else if (type2 == Float.class) {
            t3 = (T) Float.valueOf(a(str, str2, ((Float) ZeusTransformUtils.preCheckCast(t, Float.class, "com.byted.broadcast.lite")).floatValue()));
        } else if (type2 == Long.class) {
            t3 = (T) Long.valueOf(a(str, str2, ((Long) ZeusTransformUtils.preCheckCast(t, Long.class, "com.byted.broadcast.lite")).longValue()));
        } else if (type2 == Double.class) {
            t3 = (T) Double.valueOf(a(str, str2, ((Double) ZeusTransformUtils.preCheckCast(t, Double.class, "com.byted.broadcast.lite")).doubleValue()));
        } else if (type2 == String.class) {
            t3 = (T) a(str, str2, (String) ZeusTransformUtils.preCheckCast(t, String.class, "com.byted.broadcast.lite"));
        } else {
            t3 = (T) a(str, str2, type2, t);
        }
        if (z && t3 != null) {
            if (g.get(str) == null) {
                g.put(str, new ConcurrentHashMap());
            }
            ((Map) ZeusTransformUtils.preCheckCast(g.get(str), Map.class, "com.byted.broadcast.lite")).put(str2, t3);
        }
        a(str, str2, t3);
        VerifyTools.f3546a.a(t3, str2, t, type2, z);
        return t3;
    }

    private static <T> void a(String str, String str2, T t) {
        if (f.f3560b) {
            try {
                if (d.contains(str2)) {
                    return;
                }
                d.add(str2);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", str);
                jSONObject.put("name", str2);
                jSONObject.put("value", t);
                LiveSettingOldContext.a("ttlive_setting_monitor", null, null, jSONObject);
            } catch (Throwable th) {
                LiveSettingOldContext.a("setting_send_monitor", th);
            }
        }
    }

    private static boolean c() {
        return n.a();
    }

    public static Context getContext() {
        if (((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveSettingOldContext.c(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")) == null) {
            return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(d(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        }
        return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveSettingOldContext.c(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
    }

    private static Application d() {
        try {
            return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("android.app.ActivityThread", "com.byted.broadcast.lite").getMethod("currentApplication", new Class[0]).invoke(null, (Object[]) null), Application.class, "com.byted.broadcast.lite");
        } catch (Exception e2) {
            l.b("reflection application failed", e2);
            return null;
        }
    }

    public static boolean a(SettingKey settingKey, String str) {
        try {
            if (SettingIncStrategy.f3547a.b()) {
                return SettingCacheV2.f3515a.a(settingKey.getName(), str, settingKey.getType());
            }
            if (str != null && !TextUtils.isEmpty(str)) {
                if (settingKey.getType() == Boolean.class) {
                    b().edit().putBoolean(settingKey.getName(), Boolean.valueOf(Boolean.parseBoolean(str)).booleanValue()).apply();
                } else if (settingKey.getType() == Integer.class) {
                    b().edit().putInt(settingKey.getName(), Integer.parseInt(str)).apply();
                } else if (settingKey.getType() == Long.class) {
                    b().edit().putLong(settingKey.getName(), Long.parseLong(str)).apply();
                } else if (settingKey.getType() == Float.class) {
                    b().edit().putFloat(settingKey.getName(), Float.parseFloat(str)).apply();
                } else if (settingKey.getType() == Double.class) {
                    b().edit().putString(settingKey.getName(), String.valueOf(Long.parseLong(str))).apply();
                } else if (settingKey.getType() == String.class) {
                    b().edit().putString(settingKey.getName(), str).apply();
                } else {
                    b().edit().putString(settingKey.getName(), str).apply();
                    if (f.get("key_ttlive_sdk_setting") != null) {
                        ((Map) ZeusTransformUtils.preCheckCast(f.get("key_ttlive_sdk_setting"), Map.class, "com.byted.broadcast.lite")).remove(settingKey.getName());
                    }
                }
                return true;
            }
            b().edit().remove(settingKey.getName()).apply();
            if (f.get("key_ttlive_sdk_setting") != null) {
                ((Map) ZeusTransformUtils.preCheckCast(f.get("key_ttlive_sdk_setting"), Map.class, "com.byted.broadcast.lite")).remove(settingKey.getName());
            }
            return true;
        } catch (NumberFormatException unused) {
            Toast.makeText((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), String.format(Locale.US, "Illegal value of %s : %s", settingKey.getName(), String.valueOf(str)), 0).show();
            return false;
        }
    }

    public static String a(String str, SettingKey settingKey) {
        if (SettingIncStrategy.f3547a.b()) {
            return i.a().toJson(SettingCacheV2.f3515a.a(settingKey.getName(), settingKey.getDefaultValue(), settingKey.getType(), settingKey.isSticky(), false));
        }
        if (!e.containsKey(str) || ((JSONObject) ZeusTransformUtils.preCheckCast(e.get(str), JSONObject.class, "com.byted.broadcast.lite")).isNull(settingKey.getName())) {
            return null;
        }
        try {
            return String.valueOf(((JSONObject) ZeusTransformUtils.preCheckCast(e.get(str), JSONObject.class, "com.byted.broadcast.lite")).get(settingKey.getName()));
        } catch (JSONException e2) {
            SettingReportMonitor.f3543a.a(e2);
            return null;
        }
    }

    public static String a(SettingKey settingKey) {
        if (SettingIncStrategy.f3547a.b()) {
            Object a2 = SettingCacheV2.f3515a.a(settingKey.getName(), (String) settingKey.getDefaultValue(), settingKey.getType());
            if (a2 != null) {
                return i.a().toJson(a2);
            }
            return null;
        }
        if (b() == null || !b().contains(settingKey.getName()) || b().getAll() == null || b().getAll().get(settingKey.getName()) == null) {
            return null;
        }
        return b().getAll().get(settingKey.getName()).toString();
    }
}
