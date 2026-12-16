package com.bytedance.android.livesdk.ao;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdkapi.depend.prefs.Property;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PluginPropertyCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d {
    protected static final SharedPreferences a = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences("live_sdk_core", 0);
    protected static Map<String, Object> b = new HashMap();
    protected static Gson c = GsonHelper.get();

    public static <T> T a(Property<T> property) {
        if (property == null) {
            return null;
        }
        if (b.containsKey(property.getName())) {
            return (T) b.get(property.getName());
        }
        if (property.getType() == Boolean.class) {
            T t = (T) Boolean.valueOf(a(property.getName(), ((Boolean) ZeusTransformUtils.preCheckCast(property.getDefaultValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()));
            b.put(property.getName(), t);
            return t;
        }
        if (property.getType() == Integer.class || property.getType() == Short.class) {
            T t2 = (T) Integer.valueOf(a(property.getName(), ((Integer) ZeusTransformUtils.preCheckCast(property.getDefaultValue(), Integer.class, "com.byted.broadcast.lite")).intValue()));
            b.put(property.getName(), t2);
            return t2;
        }
        if (property.getType() == Float.class) {
            T t3 = (T) Float.valueOf(a(property.getName(), ((Float) ZeusTransformUtils.preCheckCast(property.getDefaultValue(), Float.class, "com.byted.broadcast.lite")).floatValue()));
            b.put(property.getName(), t3);
            return t3;
        }
        if (property.getType() == Long.class) {
            T t4 = (T) Long.valueOf(a(property.getName(), ((Long) ZeusTransformUtils.preCheckCast(property.getDefaultValue(), Long.class, "com.byted.broadcast.lite")).longValue()));
            b.put(property.getName(), t4);
            return t4;
        }
        if (property.getType() == Double.class) {
            T t5 = (T) Double.valueOf(a(property.getName(), ((Double) ZeusTransformUtils.preCheckCast(property.getDefaultValue(), Double.class, "com.byted.broadcast.lite")).doubleValue()));
            b.put(property.getName(), t5);
            return t5;
        }
        if (property.getType() == String.class) {
            T t6 = (T) a(property.getName(), (String) ZeusTransformUtils.preCheckCast(property.getDefaultValue(), String.class, "com.byted.broadcast.lite"));
            if (t6 == null) {
                b.remove(property.getName());
            } else {
                b.put(property.getName(), t6);
            }
            return t6;
        }
        return (T) a(property.getName(), property.getType(), property.getDefaultValue());
    }

    public static <T> T a(String str, Class<T> cls, T t) {
        try {
            if (b.containsKey(str)) {
                return (T) b.get(str);
            }
            T t2 = (T) c.fromJson(a.getString(str, ""), cls);
            if (t2 == null) {
                b.remove(str);
            } else {
                b.put(str, t2);
            }
            return t2;
        } catch (Exception e) {
            e.printStackTrace();
            b.remove(str);
            return t;
        }
    }

    public static boolean a(String str, boolean z) {
        return a.getBoolean(str, z);
    }

    public static int a(String str, int i) {
        return a.getInt(str, i);
    }

    public static long a(String str, long j) {
        return a.getLong(str, j);
    }

    public static String a(String str, String str2) {
        return a.getString(str, str2);
    }

    public static float a(String str, float f) {
        return a.getFloat(str, f);
    }

    public static double a(String str, double d) {
        try {
            return Double.parseDouble(a.getString(str, String.valueOf(d)));
        } catch (Exception e) {
            e.printStackTrace();
            return d;
        }
    }

    public static <T> void a(Property property, T t) {
        if (property == null) {
            return;
        }
        if (t == null) {
            b.remove(property.getName());
            a.edit().remove(property.getName()).apply();
            return;
        }
        b.put(property.getName(), t);
        if (property.getType() == Boolean.class) {
            a.edit().putBoolean(property.getName(), ((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, "com.byted.broadcast.lite")).booleanValue()).apply();
            return;
        }
        if (property.getType() == Integer.class) {
            a.edit().putInt(property.getName(), ((Integer) ZeusTransformUtils.preCheckCast(t, Integer.class, "com.byted.broadcast.lite")).intValue()).apply();
            return;
        }
        if (property.getType() == Float.class) {
            a.edit().putFloat(property.getName(), ((Float) ZeusTransformUtils.preCheckCast(t, Float.class, "com.byted.broadcast.lite")).floatValue()).apply();
            return;
        }
        if (property.getType() == Long.class) {
            a.edit().putLong(property.getName(), ((Long) ZeusTransformUtils.preCheckCast(t, Long.class, "com.byted.broadcast.lite")).longValue()).apply();
            return;
        }
        if (property.getType() == Double.class) {
            a.edit().putString(property.getName(), t.toString()).apply();
        } else if (property.getType() == String.class) {
            a.edit().putString(property.getName(), (String) ZeusTransformUtils.preCheckCast(t, String.class, "com.byted.broadcast.lite")).apply();
        } else {
            a.edit().putString(property.getName(), c.toJson(t)).apply();
        }
    }

    public static Context getContext() {
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
    }
}
