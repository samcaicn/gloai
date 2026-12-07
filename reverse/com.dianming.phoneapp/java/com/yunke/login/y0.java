package com.yunke.login;
public class y0 {
    private static final String a = "ro.miui.ui.version.code";

    public y0()
    {
        return;
    }

    public static boolean a(android.app.Activity p6, boolean p7)
    {
        boolean v0_0 = p6.getWindow();
        int v1 = 0;
        try {
            if (v0_0) {
                reflect.Method v2_1 = v0_0.getClass();
                Object[] v3_6 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                Object[] v3_0 = v3_6.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(v3_6);
                reflect.Method v2_0 = v2_1.getMethod("setExtraFlags", new Class[] {Integer.TYPE, Integer.TYPE}));
                if (p7 == 0) {
                    v2_0.invoke(v0_0, new Object[] {Integer.valueOf(0), Integer.valueOf(v3_0)}));
                } else {
                    v2_0.invoke(v0_0, new Object[] {Integer.valueOf(v3_0), Integer.valueOf(v3_0)}));
                }
                v1 = 1;
                if (com.yunke.login.y0.f()) {
                    if (p7 == 0) {
                        p6.getWindow().getDecorView().setSystemUiVisibility(1280);
                    } else {
                        p6.getWindow().getDecorView().setSystemUiVisibility(9216);
                        return 1;
                    }
                }
            }
        } catch (Exception) {
        }
        return v1;
    }

    public static int b()
    {
        if (!com.yunke.login.y0.f()) {
            if (!com.yunke.login.y0.e()) {
                if (!com.yunke.login.y0.d()) {
                    if (!com.yunke.login.y0.c()) {
                        return 4;
                    } else {
                        return 3;
                    }
                } else {
                    return 2;
                }
            } else {
                return 1;
            }
        } else {
            return 3;
        }
    }

    private static boolean c()
    {
        return 1;
    }

    private static boolean d()
    {
        int v0_0 = android.os.Build.DISPLAY;
        if ((!android.text.TextUtils.isEmpty(v0_0)) && (v0_0.contains("Flyme"))) {
            int v0_1 = v0_0.split(" ");
            int v3 = 0;
            while (v3 < v0_1.length) {
                if (!v0_1[v3].matches("^[4-9]\\.(\\d+\\.)+\\S*")) {
                    v3++;
                } else {
                    return 1;
                }
            }
        }
        return 0;
    }

    private static boolean e()
    {
        int v0 = 0;
        try {
            int v1_3 = new java.util.Properties();
            v1_3.load(new java.io.FileInputStream(new java.io.File(android.os.Environment.getRootDirectory(), "build.prop")));
            int v1_1 = v1_3.getProperty("ro.miui.ui.version.code", 0);
        } catch (Exception) {
            return v0;
        }
        if ((v1_1 == 0) || (Integer.parseInt(v1_1) < 4)) {
            return v0;
        } else {
            v0 = 1;
            return v0;
        }
    }

    public static boolean f()
    {
        int v0 = 0;
        try {
            int v1_3 = new java.util.Properties();
            v1_3.load(new java.io.FileInputStream(new java.io.File(android.os.Environment.getRootDirectory(), "build.prop")));
            int v1_1 = v1_3.getProperty("ro.miui.ui.version.code", 0);
        } catch (Exception) {
            return v0;
        }
        if ((v1_1 == 0) || (Integer.parseInt(v1_1) < 5)) {
            return v0;
        } else {
            v0 = 1;
            return v0;
        }
    }

    public static void g(android.app.Activity p0, boolean p1)
    {
        android.view.View v0_2 = p0.getWindow().getDecorView();
        if (p1 == 0) {
            v0_2.setSystemUiVisibility(1280);
            return;
        } else {
            v0_2.setSystemUiVisibility(9216);
            return;
        }
    }

    public static boolean h(android.app.Activity p5, boolean p6)
    {
        try {
            if (p5 == null) {
                return 0;
            } else {
                int v6_2;
                android.view.WindowManager$LayoutParams v1_1 = p5.getWindow().getAttributes();
                int v2_2 = android.view.WindowManager$LayoutParams.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                reflect.Field v0_1 = android.view.WindowManager$LayoutParams.getDeclaredField("meizuFlags");
                v2_2.setAccessible(1);
                v0_1.setAccessible(1);
                int v2_0 = v2_2.getInt(0);
                int v4_1 = v0_1.getInt(v1_1);
                if (p6 == 0) {
                    v6_2 = ((~ v2_0) & v4_1);
                } else {
                    v6_2 = (v4_1 | v2_0);
                }
                v0_1.setInt(v1_1, v6_2);
                p5.getWindow().setAttributes(v1_1);
                return 1;
            }
        } catch (Exception) {
            return 0;
        }
    }
}
