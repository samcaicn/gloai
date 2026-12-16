package com.bytedance.android.annie.service.setting;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.alog.ALogger;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AnnieSettingCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static Map<String, JSONObject> f1884a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    private static Map<String, Map<String, Object>> f1885b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    private static String f1886c = "annie_setting_from_server_key";
    private static SharedPreferences d;
    private static SharedPreferences e;

    static {
        b();
        AnnieSettingService.f1890a.a().observeOn(Schedulers.io()).map(new Function() { // from class: com.bytedance.android.annie.service.r.-$$Lambda$c$tPDC1LwMXt6B9HcJjQU2CbByb7c
            public final Object apply(Object obj) {
                JSONObject a2;
                a2 = c.a((Boolean) obj);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.annie.service.r.-$$Lambda$c$KBUpXSj3fdnp3TLBXR5dczHzky8
            public final void accept(Object obj) {
                c.a((JSONObject) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.annie.service.r.-$$Lambda$c$Xa2y1hnljfJ8_lkHW7YpNSytmDY
            public final void accept(Object obj) {
                c.a((Throwable) obj);
            }
        });
    }

    public static <T> T a(String str, String str2, Type type, T t) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        b();
        if (type2 == Boolean.class) {
            return (T) Boolean.valueOf(a(str, str2, ((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, "com.byted.broadcast.lite")).booleanValue()));
        }
        if (type2 == Integer.class || type2 == Short.class) {
            return (T) Integer.valueOf(a(str, str2, ((Integer) ZeusTransformUtils.preCheckCast(t, Integer.class, "com.byted.broadcast.lite")).intValue()));
        }
        if (type2 == Float.class) {
            return (T) Float.valueOf(a(str, str2, ((Float) ZeusTransformUtils.preCheckCast(t, Float.class, "com.byted.broadcast.lite")).floatValue()));
        }
        if (type2 == Long.class) {
            return (T) Long.valueOf(a(str, str2, ((Long) ZeusTransformUtils.preCheckCast(t, Long.class, "com.byted.broadcast.lite")).longValue()));
        }
        if (type2 == Double.class) {
            return (T) Double.valueOf(a(str, str2, ((Double) ZeusTransformUtils.preCheckCast(t, Double.class, "com.byted.broadcast.lite")).doubleValue()));
        }
        if (type2 == String.class) {
            return (T) a(str, str2, (String) ZeusTransformUtils.preCheckCast(t, String.class, "com.byted.broadcast.lite"));
        }
        return (T) b(str, str2, type2, t);
    }

    private static SharedPreferences a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (e == null) {
            if (context2 != null) {
                e = context2.getSharedPreferences("annie_setting_sp_local_test", 0);
            } else {
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                    return null;
                }
                e = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences("annie_setting_sp_local_test", 0);
            }
        }
        return e;
    }

    private static SharedPreferences a() {
        return a((Context) null);
    }

    private static Boolean a(String str) {
        return Boolean.valueOf(AnnieEnv.f1249c.j() && AnnieEnv.f1247a.getF977b() && a() != null && a().contains(str));
    }

    private static SharedPreferences b() {
        SharedPreferences sharedPreferences = d;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        d = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences("annie_setting_sp", 0);
        try {
            f1884a.put(f1886c, new JSONObject(d.getString(f1886c, "")));
        } catch (JSONException e2) {
            e2.printStackTrace();
            ALogger.f1693a.a("AnnieSettingCache", "init e: " + e2);
            f1884a.put(f1886c, new JSONObject());
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONObject a(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            try {
                return new JSONObject(b().getString(f1886c, ""));
            } catch (Exception e2) {
                ALogger.f1693a.a("AnnieSettingCache", "update settings failed " + e2);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(JSONObject jSONObject) throws Exception {
        if (jSONObject != null) {
            f1884a.put(f1886c, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        th.printStackTrace();
        ALogger.f1693a.a("AnnieSettingCache", "update settings subscribe exception " + th);
    }

    private static Context getContext() {
        if (AnnieEnv.f1249c.j()) {
            return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieEnv.f1247a.getF976a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    private static boolean a(String str, String str2, boolean z) {
        SharedPreferences sharedPreferences;
        if (a(str2).booleanValue() && (sharedPreferences = e) != null) {
            return sharedPreferences.getBoolean(str2, z);
        }
        JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(f1884a.get(str), JSONObject.class, "com.byted.broadcast.lite");
        if (jSONObject != null) {
            try {
                try {
                    return jSONObject.getBoolean(str2);
                } catch (Exception unused) {
                    return jSONObject.getInt(str2) != 0;
                }
            } catch (Exception unused2) {
            }
        }
        return z;
    }

    private static int a(String str, String str2, int i) {
        SharedPreferences sharedPreferences;
        if (!a(str2).booleanValue() || (sharedPreferences = e) == null) {
            return f1884a.get(str) == null ? i : ((JSONObject) ZeusTransformUtils.preCheckCast(f1884a.get(str), JSONObject.class, "com.byted.broadcast.lite")).optInt(str2, i);
        }
        return sharedPreferences.getInt(str2, i);
    }

    private static long a(String str, String str2, long j) {
        SharedPreferences sharedPreferences;
        if (!a(str2).booleanValue() || (sharedPreferences = e) == null) {
            return f1884a.get(str) == null ? j : ((JSONObject) ZeusTransformUtils.preCheckCast(f1884a.get(str), JSONObject.class, "com.byted.broadcast.lite")).optLong(str2, j);
        }
        return sharedPreferences.getLong(str2, j);
    }

    private static String a(String str, String str2, String str3) {
        SharedPreferences sharedPreferences;
        if (!a(str2).booleanValue() || (sharedPreferences = e) == null) {
            return f1884a.get(str) == null ? str3 : ((JSONObject) ZeusTransformUtils.preCheckCast(f1884a.get(str), JSONObject.class, "com.byted.broadcast.lite")).optString(str2, str3);
        }
        return sharedPreferences.getString(str2, str3);
    }

    private static float a(String str, String str2, float f) {
        SharedPreferences sharedPreferences;
        if (!a(str2).booleanValue() || (sharedPreferences = e) == null) {
            return f1884a.get(str) == null ? f : (float) ((JSONObject) ZeusTransformUtils.preCheckCast(f1884a.get(str), JSONObject.class, "com.byted.broadcast.lite")).optDouble(str2, f);
        }
        return sharedPreferences.getFloat(str2, f);
    }

    private static double a(String str, String str2, double d2) {
        SharedPreferences sharedPreferences;
        if (!a(str2).booleanValue() || (sharedPreferences = e) == null) {
            return f1884a.get(str) == null ? d2 : ((JSONObject) ZeusTransformUtils.preCheckCast(f1884a.get(str), JSONObject.class, "com.byted.broadcast.lite")).optDouble(str2, d2);
        }
        try {
            return Double.parseDouble(sharedPreferences.getString(str2, String.valueOf(d2)));
        } catch (Exception e2) {
            e2.printStackTrace();
            return d2;
        }
    }

    private static <T> T b(String str, String str2, Type type, T t) {
        SharedPreferences sharedPreferences;
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        try {
            if (f1885b.get(str) == null) {
                f1885b.put(str, new ConcurrentHashMap());
            }
            if (((Map) ZeusTransformUtils.preCheckCast(f1885b.get(str), Map.class, "com.byted.broadcast.lite")).containsKey(str2)) {
                try {
                    T t2 = (T) ((Map) ZeusTransformUtils.preCheckCast(f1885b.get(str), Map.class, "com.byted.broadcast.lite")).get(str2);
                    return t2 == null ? t : t2;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            String optString = f1884a.get(str) != null ? ((JSONObject) ZeusTransformUtils.preCheckCast(f1884a.get(str), JSONObject.class, "com.byted.broadcast.lite")).optString(str2, "") : "";
            if (a(str2).booleanValue() && (sharedPreferences = e) != null) {
                optString = sharedPreferences.getString(str2, optString);
            }
            T t3 = (T) new GsonBuilder().create().fromJson(optString, type2);
            if (t3 == null) {
                ((Map) ZeusTransformUtils.preCheckCast(f1885b.get(str), Map.class, "com.byted.broadcast.lite")).remove(str2);
                return t;
            }
            ((Map) ZeusTransformUtils.preCheckCast(f1885b.get(str), Map.class, "com.byted.broadcast.lite")).put(str2, t3);
            return t3;
        } catch (JsonSyntaxException e3) {
            e3.printStackTrace();
            return t;
        }
    }
}
