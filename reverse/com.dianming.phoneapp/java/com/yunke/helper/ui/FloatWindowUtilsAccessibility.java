package com.yunke.helper.ui;
public final class FloatWindowUtilsAccessibility {
    public static final com.yunke.helper.ui.FloatWindowUtilsAccessibility a;
    private static android.view.View b;
    private static boolean c;
    public static final int d;

    static FloatWindowUtilsAccessibility()
    {
        com.yunke.helper.ui.FloatWindowUtilsAccessibility.a = new com.yunke.helper.ui.FloatWindowUtilsAccessibility();
        com.yunke.helper.ui.FloatWindowUtilsAccessibility.d = 8;
        return;
    }

    private FloatWindowUtilsAccessibility()
    {
        return;
    }

    public static final void c()
    {
        StringBuilder v1_12;
        String v0_0 = com.dianming.phoneapp.MyAccessibilityService.Companion;
        String v2_0 = 1;
        if (v0_0.b() == null) {
            v1_12 = 0;
        } else {
            v1_12 = 1;
        }
        String v4_2 = new StringBuilder();
        v4_2.append("------------test hideJD ");
        v4_2.append(v1_12);
        com.yunke.util.j.d(v4_2.toString());
        if (v0_0.b() != null) {
            String v0_1 = v0_0.b();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            String v0_2 = v0_1.getSystemService("window");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2, "null cannot be cast to non-null type android.view.WindowManager");
            String v0_3 = ((android.view.WindowManager) v0_2);
            if (com.yunke.helper.ui.FloatWindowUtilsAccessibility.b == null) {
                v2_0 = 0;
            }
            StringBuilder v1_7 = new StringBuilder();
            v1_7.append("------------test hideJD jd_view=");
            v1_7.append(v2_0);
            com.yunke.util.j.d(v1_7.toString());
            StringBuilder v1_9 = com.yunke.helper.ui.FloatWindowUtilsAccessibility.b;
            if (v1_9 != null) {
                try {
                    v0_3.removeView(v1_9);
                    com.yunke.helper.ui.FloatWindowUtilsAccessibility.c = 0;
                    com.yunke.util.j.d("----wm.removeView(jd_view);----成功关闭");
                    return;
                } catch (String v0_5) {
                    v0_5.getMessage();
                    String v0_6 = v0_5.getMessage();
                    StringBuilder v1_11 = new StringBuilder();
                    v1_11.append("------------test hideJD Exception=");
                    v1_11.append(v0_6);
                    com.yunke.util.j.d(v1_11.toString());
                }
            }
        }
        return;
    }

    public static final void d(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        if (com.dianming.phoneapp.MyAccessibilityService.Companion.b() != null) {
            android.widget.TextView v0_5 = com.yunke.helper.ui.FloatWindowUtilsAccessibility.b;
            if (v0_5 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
                ((android.widget.TextView) v0_5.findViewById(2131366070)).setText(p2);
            }
        }
        return;
    }

    public static final void e(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "text");
        return;
    }

    public static final void h()
    {
        android.view.WindowManager$LayoutParams v0_0 = com.dianming.phoneapp.MyAccessibilityService.Companion;
        if (v0_0.b() != null) {
            android.view.WindowManager v1_2 = v0_0.b();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            android.view.WindowManager v1_3 = v1_2.getSystemService("window");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3, "null cannot be cast to non-null type android.view.WindowManager");
            android.view.WindowManager v1_0 = ((android.view.WindowManager) v1_3);
            if (com.yunke.helper.ui.FloatWindowUtilsAccessibility.b == null) {
                android.view.WindowManager$LayoutParams v0_1 = v0_0.b();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                android.view.WindowManager$LayoutParams v0_3 = android.view.LayoutInflater.from(v0_1).inflate(2131560531, 0);
                com.yunke.helper.ui.FloatWindowUtilsAccessibility.b = v0_3;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                android.view.WindowManager$LayoutParams v0_4 = v0_3.findViewById(2131363768);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "jd_view!!.findViewById(R.id.iv_start_image)");
                ((android.widget.ImageView) v0_4).setImageResource(2131231975);
            }
            android.view.WindowManager$LayoutParams v0_6 = com.yunke.helper.ui.FloatWindowUtilsAccessibility.b;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
            ((android.widget.TextView) v0_6.findViewById(2131366070)).setText("添加微信中，请勿操作");
            android.view.WindowManager$LayoutParams v0_10 = new android.view.WindowManager$LayoutParams();
            int v2_8 = android.os.Build$VERSION.SDK_INT;
            if (v2_8 < 31) {
                if (v2_8 <= 26) {
                    v0_10.type = 2002;
                } else {
                    v0_10.type = 2038;
                }
            } else {
                v0_10.type = 2032;
            }
            v0_10.flags = 2040;
            v0_10.format = 1;
            v0_10.windowAnimations = 0;
            v0_10.gravity = 8388659;
            v0_10.width = (com.blankj.utilcode.util.g1.i() - com.blankj.utilcode.util.k1.b(1112014848));
            v0_10.height = com.blankj.utilcode.util.g1.g();
            com.blankj.utilcode.util.g1.i();
            com.blankj.utilcode.util.g1.g();
            if (!com.yunke.helper.ui.FloatWindowUtilsAccessibility.c) {
                v1_0.addView(com.yunke.helper.ui.FloatWindowUtilsAccessibility.b, v0_10);
                com.yunke.helper.ui.FloatWindowUtilsAccessibility.c = 1;
            }
        }
        return;
    }

    public final boolean a()
    {
        return com.yunke.helper.ui.FloatWindowUtilsAccessibility.c;
    }

    public final android.view.View b()
    {
        return com.yunke.helper.ui.FloatWindowUtilsAccessibility.b;
    }

    public final void f(boolean p1)
    {
        com.yunke.helper.ui.FloatWindowUtilsAccessibility.c = p1;
        return;
    }

    public final void g(android.view.View p1)
    {
        com.yunke.helper.ui.FloatWindowUtilsAccessibility.b = p1;
        return;
    }
}
