package com.bytedance.android.annie.util;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: ImmersedStatusBarUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    private static Field f1582a;

    /* renamed from: b, reason: collision with root package name */
    private static Field f1583b;

    /* renamed from: c, reason: collision with root package name */
    private static Field f1584c;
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
        a(ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"), (Boolean) true);
    }

    public static void a(Activity activity, Boolean bool) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null) {
            return;
        }
        a(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"), bool);
    }

    public static void a(Window window, Boolean bool) {
        if (Build.VERSION.SDK_INT < 23 || window == null || window.getDecorView() == null) {
            return;
        }
        if (bool.booleanValue()) {
            q.a(window, 9216);
        } else {
            q.a(window, 8192);
        }
        b(window, true);
        a(window, true);
    }

    public static void b(Activity activity) {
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
        q.b(window, 8192);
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
        if (window != null && RomUtils.b()) {
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (f1583b == null) {
                    Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                    f1583b = declaredField;
                    declaredField.setAccessible(true);
                }
                if (f1582a == null) {
                    Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                    f1582a = declaredField2;
                    declaredField2.setAccessible(true);
                }
                int i = f1583b.getInt(null);
                int i2 = f1582a.getInt(attributes);
                f1582a.setInt(attributes, z ? i2 | i : (~i) & i2);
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
            if (!RomUtils.a()) {
                return false;
            }
            Class<?> cls = window.getClass();
            Class forName = ZeusTransformUtils.forName("android.view.MiuiWindowManager$LayoutParams", "com.byted.broadcast.lite");
            if (f1584c == null || d == null) {
                Field field = forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE");
                f1584c = field;
                field.setAccessible(true);
                Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
                d = method;
                method.setAccessible(true);
            }
            int i = f1584c.getInt(forName);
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
