package com.bytedance.android.live.browser.utils;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.android.live.core.utils.c.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: LiveImmersedStatusBarUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static Field f2494a;

    /* renamed from: b, reason: collision with root package name */
    private static Field f2495b;

    /* renamed from: c, reason: collision with root package name */
    private static Field f2496c;
    private static Method d;

    public static void a(Window window) {
        if (window == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        window.clearFlags(67108864);
        window.setStatusBarColor(0);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | b());
    }

    private static int b() {
        if (a()) {
            return 1280;
        }
        return Build.VERSION.SDK_INT >= 16 ? 256 : 0;
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 21;
    }

    public static void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        b(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"));
    }

    public static void b(Window window) {
        if (Build.VERSION.SDK_INT < 23 || window == null || window.getDecorView() == null) {
            return;
        }
        f.a(window, 9216);
        b(window, true);
        a(window, true);
    }

    public static void b(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        c(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"));
    }

    public static void c(Window window) {
        if (Build.VERSION.SDK_INT < 23 || window == null || window.getDecorView() == null) {
            return;
        }
        f.b(window, 8192);
        b(window, false);
        a(window, false);
    }

    public static void c(Activity activity) {
        Window window;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || (window = ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite")) == null || !d(activity2)) {
            return;
        }
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(c.b(decorView.getSystemUiVisibility(), 1024));
    }

    public static boolean d(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        return activity2 != null && Build.VERSION.SDK_INT >= 16 && c.a(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").getDecorView().getSystemUiVisibility(), 1024);
    }

    private static boolean a(Window window, boolean z) {
        if (window != null && b.e()) {
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (f2495b == null) {
                    Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                    f2495b = declaredField;
                    declaredField.setAccessible(true);
                }
                if (f2494a == null) {
                    Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                    f2494a = declaredField2;
                    declaredField2.setAccessible(true);
                }
                int i = f2495b.getInt(null);
                int i2 = f2494a.getInt(attributes);
                f2494a.setInt(attributes, z ? i2 | i : (~i) & i2);
                window.setAttributes(attributes);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    private static boolean b(Window window, boolean z) {
        if (window == null) {
            return false;
        }
        try {
            if (!b.d()) {
                return false;
            }
            Class<?> cls = window.getClass();
            Class forName = ZeusTransformUtils.forName("android.view.MiuiWindowManager$LayoutParams", "com.byted.broadcast.lite");
            if (f2496c == null || d == null) {
                Field field = forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE");
                f2496c = field;
                field.setAccessible(true);
                Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
                d = method;
                method.setAccessible(true);
            }
            int i = f2496c.getInt(forName);
            Method method2 = d;
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(z ? i : 0);
            objArr[1] = Integer.valueOf(i);
            method2.invoke(window, objArr);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void a(Window window, int i) {
        if (window == null || Build.VERSION.SDK_INT < 21 || window.getStatusBarColor() == i) {
            return;
        }
        window.setStatusBarColor(i);
    }
}
