package com.yunke.util;
public class e {

    public e()
    {
        return;
    }

    public static synthetic void a(android.view.View p1)
    {
        int v1_2;
        int v1_1 = p1.getRootWindowInsets();
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            int v1_3 = androidx.core.view.d1.a(v1_1);
            if (v1_3 == 0) {
            } else {
                com.yunke.common.utils.b0.q("key_notch_height", androidx.window.d.a(v1_3));
                v1_2 = 1;
            }
        }
        com.yunke.common.utils.b0.p("key_has_notch", v1_2);
        return;
    }

    public static void b(android.view.Window p1)
    {
        android.view.View v1_1 = p1.getDecorView();
        v1_1.post(new com.yunke.util.d(v1_1));
        return;
    }

    public static void c(android.content.Context p2)
    {
        int v2_1;
        boolean v0_0 = com.yunke.util.a.a();
        if (!v0_0.d()) {
            if (!v0_0.c()) {
                if (!v0_0.g()) {
                    if (!v0_0.e()) {
                        v2_1 = 0;
                    } else {
                        v2_1 = com.yunke.util.e.e(p2);
                    }
                } else {
                    v2_1 = com.yunke.util.e.f(p2);
                }
            } else {
                v2_1 = com.yunke.util.e.g();
            }
        } else {
            v2_1 = com.yunke.util.e.d(p2);
        }
        com.yunke.common.utils.b0.p("key_has_notch", v2_1);
        return;
    }

    public static boolean d(android.content.Context p3)
    {
        try {
            boolean v3_5 = p3.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            Object[] v2_1 = new Class[0];
            Object[] v2_0 = new Object[0];
            return ((Boolean) v3_5.getMethod("hasNotchInScreen", v2_1).invoke(v3_5, v2_0)).booleanValue();
        } catch (Throwable) {
            return 0;
        }
    }

    public static boolean e(android.content.Context p1)
    {
        return p1.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    public static boolean f(android.content.Context p2)
    {
        try {
            int v2_6 = p2.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) v2_6.getMethod("isFeatureSupport", new Class[] {Integer.TYPE})).invoke(v2_6, new Object[] {Integer.valueOf(32)}))).booleanValue();
        } catch (Throwable) {
            return 0;
        }
    }

    private static boolean g()
    {
        try {
            if (((Integer) Class.forName("android.os.SystemProperties").getMethod("getInt", new Class[] {String, Integer.TYPE})).invoke(0, new Object[] {"ro.miui.notch", Integer.valueOf(0)}))).intValue() != 1) {
                return 0;
            } else {
                return 1;
            }
        } catch (Throwable) {
            return 0;
        }
    }
}
