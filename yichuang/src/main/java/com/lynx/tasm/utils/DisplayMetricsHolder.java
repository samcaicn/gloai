package com.lynx.tasm.utils;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.lynx.tasm.LynxEnv;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DisplayMetricsHolder {
    private static DisplayMetrics a = null;
    private static DisplayMetrics b = null;

    @Deprecated
    private static int c = -1;

    /* renamed from: d, reason: collision with root package name */
    @Deprecated
    private static float f122d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f123e = false;

    static native void nativeUpdateDevice(int i, int i2, float f2, String str);

    private static void a(DisplayMetrics displayMetrics) {
        if (a == null) {
            a = new DisplayMetrics();
        }
        a.setTo(displayMetrics);
    }

    public static void a(int i, int i2) {
        DisplayMetrics displayMetrics = a;
        if (displayMetrics != null) {
            displayMetrics.widthPixels = i;
            a.heightPixels = i2;
        }
        DisplayMetrics displayMetrics2 = b;
        if (displayMetrics2 != null) {
            displayMetrics2.widthPixels = i;
            b.heightPixels = i2;
        }
    }

    public static boolean a(Context context, Float f2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        DisplayMetrics displayMetrics = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDisplayMetrics();
        boolean z = (b == null || (displayMetrics.widthPixels == b.widthPixels && displayMetrics.heightPixels == b.heightPixels)) ? false : true;
        if (f2 != null) {
            displayMetrics.density = f2.floatValue();
        }
        a(displayMetrics);
        int i = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getConfiguration().orientation;
        boolean z2 = c != i;
        c = i;
        boolean z3 = f122d != displayMetrics.scaledDensity;
        f122d = displayMetrics.scaledDensity;
        if (b() != null && !z2 && !z3 && !z && f123e) {
            return false;
        }
        DisplayMetrics a2 = a(context2);
        if (f2 != null) {
            a2.density = f2.floatValue();
        }
        b(a2);
        return true;
    }

    public static DisplayMetrics a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayMetrics.setTo(a);
        WindowManager windowManager = (WindowManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("window"), WindowManager.class, "com.byted.broadcast.lite");
        com.lynx.tasm.base.b.a(windowManager, "WindowManager is null!");
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealMetrics(displayMetrics);
        } else {
            try {
                Method method = Display.class.getMethod("getRawHeight", new Class[0]);
                displayMetrics.widthPixels = ((Integer) ZeusTransformUtils.preCheckCast(Display.class.getMethod("getRawWidth", new Class[0]).invoke(defaultDisplay, new Object[0]), Integer.class, "com.byted.broadcast.lite")).intValue();
                displayMetrics.heightPixels = ((Integer) ZeusTransformUtils.preCheckCast(method.invoke(defaultDisplay, new Object[0]), Integer.class, "com.byted.broadcast.lite")).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                throw new RuntimeException("Error getting real dimensions for API level < 17", e2);
            }
        }
        return displayMetrics;
    }

    @Deprecated
    public static DisplayMetrics a() {
        return a;
    }

    private static void b(DisplayMetrics displayMetrics) {
        boolean u = LynxEnv.e().u();
        synchronized (DisplayMetricsHolder.class) {
            b = displayMetrics;
            if (u) {
                f123e = true;
                nativeUpdateDevice(displayMetrics.widthPixels, displayMetrics.heightPixels, displayMetrics.density, String.valueOf(Build.VERSION.SDK_INT));
            }
        }
    }

    @Deprecated
    public static synchronized DisplayMetrics b() {
        DisplayMetrics displayMetrics;
        synchronized (DisplayMetricsHolder.class) {
            displayMetrics = b;
        }
        return displayMetrics;
    }
}
