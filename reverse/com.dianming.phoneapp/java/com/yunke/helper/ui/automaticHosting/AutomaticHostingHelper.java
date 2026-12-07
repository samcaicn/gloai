package com.yunke.helper.ui.automaticHosting;
public final class AutomaticHostingHelper {
    public static final com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper a;
    public static final int b;

    static AutomaticHostingHelper()
    {
        com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a = new com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper();
        return;
    }

    private AutomaticHostingHelper()
    {
        return;
    }

    public final boolean a(String p8)
    {
        long v4_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "key");
        long v0_1 = com.yunke.rpa.api.By.a;
        int v8_1 = v0_1.R0(p8).m("TextView").P(50);
        if (v8_1 == 0) {
            v4_0 = 0;
        } else {
            v4_0 = 1;
        }
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("找得到吗： ");
        v5_1.append(v4_0);
        com.yunke.util.LogUtils.a.c(v5_1.toString());
        if (v8_1 == 0) {
            return 0;
        } else {
            int v8_2 = v8_1.l();
            v0_1.u0(v8_2.centerX(), v8_2.centerY(), 300);
            com.yunke.helper.w0.h(500);
            return 1;
        }
    }

    public final int b(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        int v4_7 = p4.registerReceiver(0, new android.content.IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (v4_7 != 0) {
            float v0_1 = v4_7.getIntExtra("level", -1);
            int v4_1 = v4_7.getIntExtra("scale", -1);
            if ((v0_1 != -1) && (v4_1 != -1)) {
                return ((int) ((((float) v0_1) / ((float) v4_1)) * ((float) 100)));
            }
        }
        return 0;
    }

    public final com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity c()
    {
        int v0_3 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (android.text.TextUtils.isEmpty(v0_3)) {
            return 0;
        } else {
            return ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_3, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
        }
    }

    public final String d()
    {
        String v0_3 = com.yunke.common.utils.b0.h("key_custody_time", "");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v2_1 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            String v0_1 = com.yunke.util.GsonUtils.a.a(v0_3, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            v2_1 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v0_1);
        }
        String v0_2 = v2_1.b();
        if (v0_2 != null) {
            return v0_2;
        } else {
            return "";
        }
    }

    public final boolean e(android.content.Context p7)
    {
        if (new com.yunke.rpa.api.Device(p7).g()) {
            int v7_6 = this.c();
            if (v7_6 == 0) {
                com.yunke.util.j.d("---hostingSetting ====== null-----");
                return 0;
            } else {
                int v7_4;
                int v2_2 = com.yunke.common.utils.e.b(com.yunke.common.utils.b0.f("key_play_last_time", System.currentTimeMillis()), System.currentTimeMillis());
                String v3_1 = com.yunke.util.LogUtils.a;
                String v4_2 = new StringBuilder();
                v4_2.append("---当前闲置时间");
                v4_2.append(v2_2);
                v3_1.c(v4_2.toString());
                int v7_3 = v7_6.f();
                if (v7_3 == 0) {
                    v7_4 = 5;
                } else {
                    v7_4 = v7_3.getIdleTime();
                }
                String v4_5 = new StringBuilder();
                v4_5.append("---设置的限制时间");
                v4_5.append(v7_4);
                v3_1.c(v4_5.toString());
                String v3_3 = new StringBuilder();
                v3_3.append("---间隔闲置时间----");
                v3_3.append(v2_2);
                v3_3.append("---设置的限制时间");
                v3_3.append(v7_4);
                com.yunke.util.j.d(v3_3.toString());
                if ((v2_2 + 1) < v7_4) {
                    return 0;
                } else {
                    return 1;
                }
            }
        } else {
            com.yunke.util.j.d("---当前锁屏状态，直接是闲置-----");
            return 1;
        }
    }

    public final boolean f(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        if (i3.c.b(p2)) {
            i3.c.a(p2);
            return 1;
        } else {
            return 0;
        }
    }

    public final void g()
    {
        int v0_0 = com.blankj.utilcode.util.g1.g();
        int v1_1 = (com.blankj.utilcode.util.g1.i() / 2);
        int v0_1 = (v0_0 - 500);
        long v3_4 = new StringBuilder();
        v3_4.append("x: ");
        v3_4.append(v1_1);
        v3_4.append("--y: ");
        v3_4.append(v0_1);
        v3_4.append("---y1: ");
        v3_4.append(500);
        com.yunke.util.j.d(v3_4.toString());
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("x: ");
        v7_1.append(v1_1);
        v7_1.append("--y: ");
        v7_1.append(v0_1);
        v7_1.append("---y1: ");
        v7_1.append(500);
        com.yunke.util.LogUtils.a.c(v7_1.toString());
        com.yunke.helper.accessibility.n.j1(v1_1, v0_1, 500, 400);
        return;
    }

    public final boolean h(android.content.Context p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "context");
        com.yunke.util.j.d("---ssssssssss---scrollUnlockDevice");
        try {
            int v3_5 = new com.yunke.rpa.api.Device(p10);
            int v10_3 = com.yunke.util.LogUtils.a;
            v10_3.c("---ssssssssss111111");
            Thread.sleep(1000);
            v3_5.l();
            Thread.sleep(2000);
            int v3_0 = com.blankj.utilcode.util.g1.g();
            int v6_2 = (com.blankj.utilcode.util.g1.i() / 2);
            int v3_1 = (v3_0 - 500);
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append("x: ");
            v8_1.append(v6_2);
            v8_1.append("--y: ");
            v8_1.append(v3_1);
            v8_1.append("---y1: ");
            v8_1.append(500);
            com.yunke.util.j.d(v8_1.toString());
            StringBuilder v8_4 = new StringBuilder();
            v8_4.append("x: ");
            v8_4.append(v6_2);
            v8_4.append("--y: ");
            v8_4.append(v3_1);
            v8_4.append("---y1: ");
            v8_4.append(500);
            v10_3.c(v8_4.toString());
            com.yunke.helper.accessibility.n.j1(v6_2, v3_1, 500, 400);
            Thread.sleep(1000);
            com.yunke.helper.accessibility.n.j1(v6_2, v3_1, 500, 400);
            return 1;
        } catch (Exception) {
            return 0;
        }
    }

    public final void i(android.app.Activity p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "activity");
        if (com.hjq.permissions.g0.j(p4, new String[] {"android.permission.WRITE_SETTINGS"}))) {
            android.provider.Settings$System.putInt(p4.getContentResolver(), "screen_brightness", 255);
            android.view.WindowManager$LayoutParams v5_1 = p4.getContentResolver();
            if (android.provider.Settings$System.getInt(v5_1, "screen_brightness_mode", 1) == 1) {
                android.provider.Settings$System.putInt(v5_1, "screen_brightness_mode", 0);
            }
            android.view.WindowManager$LayoutParams v5_4 = p4.getWindow().getAttributes();
            v5_4.screenBrightness = 1065353216;
            p4.getWindow().setAttributes(v5_4);
        }
        return;
    }

    public final boolean j(android.content.Context p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "password");
        com.yunke.util.LogUtils v3_2 = com.yunke.util.LogUtils.a;
        int v4_9 = new StringBuilder();
        v4_9.append("---ssssssssss---password");
        v4_9.append(p11);
        v3_2.c(v4_9.toString());
        int v4_2 = new StringBuilder();
        v4_2.append("---ssssssssss---password");
        v4_2.append(p11);
        com.yunke.util.j.d(v4_2.toString());
        int v4_5 = new com.yunke.rpa.api.Device(p10);
        com.yunke.helper.w0.h(1000);
        if (!v4_5.g()) {
            v3_2.c("---ssssssssss111111");
            com.yunke.util.j.d("---ssssssssss111111");
            v4_5.l();
            com.yunke.helper.w0.h(2000);
        }
        try {
            int v10_3 = com.blankj.utilcode.util.g1.g();
            int v4_7 = (com.blankj.utilcode.util.g1.i() / 2);
            int v10_4 = (v10_3 - 500);
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append("x: ");
            v8_1.append(v4_7);
            v8_1.append("--y: ");
            v8_1.append(v10_4);
            v8_1.append("---y1: ");
            v8_1.append(500);
            com.yunke.util.j.d(v8_1.toString());
            StringBuilder v8_4 = new StringBuilder();
            v8_4.append("x: ");
            v8_4.append(v4_7);
            v8_4.append("--y: ");
            v8_4.append(v10_4);
            v8_4.append("---y1: ");
            v8_4.append(500);
            v3_2.c(v8_4.toString());
            com.yunke.helper.accessibility.n.i1(v4_7, v10_4, 500);
            com.yunke.helper.w0.h(1000);
        } catch (int v10_5) {
            int v10_6 = v10_5.getMessage();
            int v0_4 = new StringBuilder();
            v0_4.append("---unlockDevice--");
            v0_4.append(v10_6);
            com.yunke.util.j.d(v0_4.toString());
        }
        if (!android.text.TextUtils.isEmpty(p11)) {
            int v0_1 = 0;
            while (v0_1 < p11.length()) {
                if (com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a.a(String.valueOf(p11.charAt(v0_1)))) {
                    v0_1++;
                } else {
                    return 0;
                }
            }
        }
        com.yunke.helper.w0.h(500);
        int v10_11 = com.blankj.utilcode.util.g1.r();
        StringBuilder v11_2 = new StringBuilder();
        v11_2.append("--ScreenUtils.isScreenLock()---");
        v11_2.append(v10_11);
        com.yunke.util.j.d(v11_2.toString());
        return 1;
    }

    public final void k(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        StringBuilder v0_3 = com.yunke.util.LogUtils.a;
        v0_3.c("---wakeUp--111111");
        com.yunke.util.j.d("---wakeUp--111111");
        try {
            String v1_3 = new com.yunke.rpa.api.Device(p3);
            v1_3.l();
            com.yunke.util.j.d("---wakeUp--22222");
        } catch (String v3_2) {
            String v3_3 = v3_2.getMessage();
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("--wakeUp--44444");
            v0_2.append(v3_3);
            com.yunke.util.j.d(v0_2.toString());
            return;
        }
        if (v1_3.g()) {
            return;
        } else {
            v0_3.c("---wakeUpssssssssss111111");
            com.yunke.util.j.d("--wakeUp--33333");
            v1_3.l();
            return;
        }
    }
}
