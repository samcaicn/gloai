package com.bytedance.ugc.glue;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UGCTools {
    public static final Handler mainHandler = new Handler(Looper.getMainLooper());

    public static int round(double d) {
        return (int) (d + 0.5d);
    }

    public static boolean isEmpty(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return charSequence2 == null || charSequence2.length() == 0;
    }

    public static boolean notEmpty(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return charSequence2 != null && charSequence2.length() > 0;
    }

    public static boolean equal(CharSequence charSequence, CharSequence charSequence2) {
        CharSequence charSequence3 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        CharSequence charSequence4 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (isEmpty(charSequence3) && isEmpty(charSequence4)) || (charSequence3 != null && charSequence3.equals(charSequence4));
    }

    public static int mergeFlag(int... iArr) {
        if (iArr == null) {
            return 0;
        }
        int i = 0;
        for (int i2 : iArr) {
            i |= i2;
        }
        return i;
    }

    public static String firstNotEmptyString(String... strArr) {
        for (String str : strArr) {
            if (notEmpty(str)) {
                return str;
            }
        }
        return null;
    }

    public static boolean isTest() {
        return a.b();
    }

    public static int getPxByDp(float f) {
        return round(getPxFByDp(f));
    }

    public static float getPxFByDp(float f) {
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return application != null ? ZeusTransformUtils.getResources(application, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().density * f : f * 2.0f;
    }

    public static int getPxBySp(float f) {
        return round(getPxFBySp(f));
    }

    public static float getPxFBySp(float f) {
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return application != null ? ZeusTransformUtils.getResources(application, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDisplayMetrics().scaledDensity * f : f * 2.0f;
    }

    @Deprecated
    public static int getPixelByDp(int i) {
        return (int) (getPixelByDp(i) + 0.5f);
    }

    @Deprecated
    public static float getPixelByDp(float f) {
        return getPxFByDp(f);
    }

    @Deprecated
    public static int getPixelBySp(int i) {
        return (int) (getPixelBySp(i) + 0.5f);
    }

    @Deprecated
    public static float getPixelBySp(float f) {
        return getPxFBySp(f);
    }

    public static String getString(int i, Object... objArr) {
        return getString((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, objArr);
    }

    public static String getString(Context context, int i, Object... objArr) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return context2 != null ? context2.getString(i, objArr) : "";
    }

    public static int getColor(int i) {
        return getColor((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
    }

    public static int getColor(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null) {
            return ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getColor(i);
        }
        return 0;
    }

    public static Drawable getDrawable(int i) {
        return getDrawable((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
    }

    public static Drawable getDrawable(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 != null) {
            return ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDrawable(i);
        }
        return null;
    }

    public static double parseDouble(String str) {
        return parseDouble(str, 0.0d);
    }

    public static double parseDouble(String str, double d) {
        try {
            return Double.parseDouble(str);
        } catch (Throwable unused) {
            return d;
        }
    }

    public static int parseInt(String str) {
        return parseInt(str, 0);
    }

    public static int parseInt(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return round(parseDouble(str, i));
        }
    }

    public static long parseLong(String str) {
        return parseLong(str, 0L);
    }

    public static long parseLong(String str, long j) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return round(parseDouble(str, j));
        }
    }

    public static boolean parseBoolean(String str) {
        return "1".equals(str) || "true".equalsIgnoreCase(str);
    }

    public static byte[] getBytes(String str) {
        if (str != null) {
            try {
                return str.getBytes("UTF-8");
            } catch (Throwable unused) {
            }
        }
        return new byte[0];
    }

    public static <T> T getDefaultValue(Class<T> cls) {
        if (cls == null || cls.isAssignableFrom(String.class)) {
            return "";
        }
        if (cls.isAssignableFrom(Integer.class) || cls.isAssignableFrom(Integer.TYPE) || cls.isAssignableFrom(Short.class) || cls.isAssignableFrom(Short.TYPE)) {
            return (T) 0;
        }
        if (cls.isAssignableFrom(Long.class) || cls.isAssignableFrom(Long.TYPE)) {
            return (T) 0L;
        }
        if (cls.isAssignableFrom(Float.class) || cls.isAssignableFrom(Float.TYPE)) {
            return (T) Float.valueOf(0.0f);
        }
        if (cls.isAssignableFrom(Double.class) || cls.isAssignableFrom(Double.TYPE)) {
            return (T) Double.valueOf(0.0d);
        }
        return cls.isAssignableFrom(Boolean.class) ? (T) false : "";
    }

    public static <T> T get(Activity activity, String str, Class<T> cls) {
        return (T) get((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, getDefaultValue(cls));
    }

    public static <T> T get(Intent intent, String str, Class<T> cls) {
        return (T) get(intent, str, getDefaultValue(cls));
    }

    public static <T> T get(Bundle bundle, String str, Class<T> cls) {
        return (T) get(bundle, str, getDefaultValue(cls));
    }

    public static <T> T get(Activity activity, String str, T t) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return activity2 == null ? t : (T) get(activity2.getIntent(), str, t);
    }

    public static <T> T get(Intent intent, String str, T t) {
        return intent == null ? t : (T) get(intent.getExtras(), str, t);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
    public static <T> T get(Bundle bundle, String str, T t) {
        Object obj;
        if (bundle == null || (obj = bundle.get(str)) == null) {
            return t;
        }
        var r1 = (T) String.valueOf(obj);
        if (ZeusTransformUtils.instanceOf(t, String.class)) {
            return r1;
        }
        if (ZeusTransformUtils.instanceOf(t, Integer.class)) {
            return (T) Integer.valueOf(parseInt(r1, ((Integer) ZeusTransformUtils.preCheckCast(t, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()));
        }
        if (ZeusTransformUtils.instanceOf(t, Short.class)) {
            return (T) Integer.valueOf(parseInt(r1, ((Short) ZeusTransformUtils.preCheckCast(t, Short.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).shortValue()));
        }
        if (ZeusTransformUtils.instanceOf(t, Long.class)) {
            return (T) Long.valueOf(parseLong(r1, ((Long) ZeusTransformUtils.preCheckCast(t, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue()));
        }
        if (ZeusTransformUtils.instanceOf(t, Double.class)) {
            return (T) Double.valueOf(parseDouble(r1, ((Double) ZeusTransformUtils.preCheckCast(t, Double.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doubleValue()));
        }
        return ZeusTransformUtils.instanceOf(t, Float.class) ? (T) Double.valueOf(parseDouble(r1, ((Float) ZeusTransformUtils.preCheckCast(t, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue())) : r1;
    }
}
