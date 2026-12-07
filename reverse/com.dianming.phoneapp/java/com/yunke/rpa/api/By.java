package com.yunke.rpa.api;
public final class By {
    public static final com.yunke.rpa.api.By a;

    static By()
    {
        com.yunke.rpa.api.By.a = new com.yunke.rpa.api.By();
        return;
    }

    private By()
    {
        return;
    }

    public static final com.yunke.rpa.uni.UiObject E(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        return com.yunke.rpa.api.By.G(p3, 0, 2, 0);
    }

    private final android.graphics.Path E0(int[][] p6)
    {
        android.graphics.Path v0_1 = new android.graphics.Path();
        float v2_0 = p6[0];
        v0_1.moveTo(((float) v2_0[0]), ((float) v2_0[1]));
        float v6_1 = p6[1];
        v0_1.lineTo(((float) v6_1[0]), ((float) v6_1[1]));
        return v0_1;
    }

    public static final com.yunke.rpa.uni.UiObject F(String p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        try {
            com.yunke.rpa.uni.UiObject$Companion v0_6 = m3.b.b().d();
        } catch (com.yunke.rpa.uni.UiObject v1_1) {
            String v2_2 = new StringBuilder();
            v2_2.append("findByIdOne error: ");
            v2_2.append(v1_1);
            com.yunke.util.j.c("By", v2_2.toString());
            return 0;
        }
        if (v0_6 == null) {
            return 0;
        } else {
            com.yunke.rpa.uni.UiObject v1_7 = v0_6.findAccessibilityNodeInfosByViewId(p1);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_7, "null cannot be cast to non-null type kotlin.collections.List<android.view.accessibility.AccessibilityNodeInfo>");
            java.util.Objects.toString(v1_7);
            if ((v1_7.isEmpty()) || (p2 >= v1_7.size())) {
                return 0;
            } else {
                return com.yunke.rpa.uni.UiObject.c.a(((android.view.accessibility.AccessibilityNodeInfo) v1_7.get(p2)));
            }
        }
    }

    public static synthetic com.yunke.rpa.uni.UiObject G(String p0, int p1, int p2, Object p3)
    {
        if ((p2 & 2) != 0) {
            p1 = 0;
        }
        return com.yunke.rpa.api.By.F(p0, p1);
    }

    public static synthetic boolean I0(com.yunke.rpa.api.By p10, int p11, int p12, int p13, int p14, long p15, boolean p17, boolean p18, int p19, Object p20)
    {
        boolean v8;
        if ((p19 & 32) == 0) {
            v8 = p17;
        } else {
            v8 = 1;
        }
        boolean v9;
        if ((p19 & 64) == 0) {
            v9 = p18;
        } else {
            v9 = 0;
        }
        return p10.H0(p11, p12, p13, p14, p15, v8, v9);
    }

    public static synthetic com.yunke.rpa.uni.UiObject J(com.yunke.rpa.api.By p0, String p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 5;
        }
        return p0.I(p1, p2, p3);
    }

    public static synthetic boolean K0(com.yunke.rpa.api.By p0, boolean p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.J0(p1, p2);
    }

    public static synthetic com.yunke.rpa.uni.UiObject L(com.yunke.rpa.api.By p0, String p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 5;
        }
        return p0.K(p1, p2, p3);
    }

    public static synthetic boolean M0(com.yunke.rpa.api.By p0, boolean p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.L0(p1, p2);
    }

    public static synthetic com.yunke.rpa.uni.UiObject N(com.yunke.rpa.api.By p0, String p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 5;
        }
        return p0.M(p1, p2, p3);
    }

    private final varargs boolean O(long p7, long p9, int[][] p11)
    {
        try {
            return this.T(new android.accessibilityservice.GestureDescription$StrokeDescription[] {new android.accessibilityservice.GestureDescription$StrokeDescription(this.E0(p11), p7, p9)}));
        } catch (Exception v0_0) {
            int v7_1 = v0_0;
            String v8_1 = new StringBuilder();
            v8_1.append("gesture error: ");
            v8_1.append(v7_1);
            com.yunke.util.j.c("By", v8_1.toString());
            return 0;
        }
    }

    public static synthetic void Q0(com.yunke.rpa.api.By p0, long p1, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 500;
        }
        p0.P0(p1);
        return;
    }

    public static synthetic Object R(com.yunke.rpa.api.By p6, int p7, int p8, boolean p9, boolean p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p9 = 1;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.Q(p7, p8, p9, p10, p11);
    }

    private final varargs boolean T(android.accessibilityservice.GestureDescription$StrokeDescription[] p9)
    {
        android.os.Handler v1_0 = 0;
        if (android.os.Looper.myLooper() != null) {
            String v2_4 = android.os.Looper.myLooper();
            String v3_0 = new kotlin.jvm.internal.Ref$BooleanRef();
            android.accessibilityservice.GestureDescription v4_1 = new android.accessibilityservice.GestureDescription$Builder();
            com.yunke.rpa.api.By$gestures$1 v5_0 = p9.length;
            int v6 = 0;
            while (v6 < v5_0) {
                v4_1.addStroke(p9[v6]);
                v6++;
            }
            if (v2_4 != null) {
                v1_0 = new android.os.Handler(v2_4);
            }
            m3.b.b().a().b().dispatchGesture(v4_1.build(), new com.yunke.rpa.api.By$gestures$1(v3_0, v2_4), v1_0);
            if ((v2_4 != null) && (v2_4.getThread().isAlive())) {
                android.os.Looper.loop();
            }
            return v3_0.element;
        } else {
            android.os.Looper.prepare();
        }
        String v2_2 = new StringBuilder();
        v2_2.append("gesture error: ");
        v2_2.append(boolean v9_7);
        com.yunke.util.j.c("By", v2_2.toString());
        if (v1_0 != null) {
            try {
                if (kotlin.jvm.internal.Intrinsics.areEqual(v1_0, android.os.Looper.myLooper())) {
                    if (v1_0.getThread().isAlive()) {
                        v1_0.quitSafely();
                    }
                }
            } catch (boolean v9_13) {
                android.os.Handler v1_3 = new StringBuilder();
                v1_3.append("quit looper error: ");
                v1_3.append(v9_13);
                com.yunke.util.j.c("By", v1_3.toString());
            }
        }
        return 0;
    }

    public static synthetic boolean W(com.yunke.rpa.api.By p0, boolean p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.V(p1, p2);
    }

    public static synthetic void a(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.api.By.l0(p0, p1);
        return;
    }

    public static synthetic void b(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.api.By.j0(p0, p1);
        return;
    }

    public static synthetic void c(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.api.By.q0(p0, p1);
        return;
    }

    public static synthetic void d(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.api.By.h0(p0, p1);
        return;
    }

    public static synthetic void e(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.api.By.n0(p0, p1);
        return;
    }

    public static synthetic boolean h(com.yunke.rpa.api.By p0, boolean p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.g(p1, p2);
    }

    private static final void h0(String p2, com.yunke.util.InjectSdkHelper$InjectActionResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "p1");
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append("p0--");
        v0_4.append(p2);
        v0_4.append("---p1--");
        v0_4.append(v3_2);
        com.yunke.util.j.c("脚本执行----motoBack", v0_4.toString());
        return;
    }

    private static final void j0(String p2, com.yunke.util.InjectSdkHelper$InjectActionResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "p1");
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append("p0--");
        v0_4.append(p2);
        v0_4.append("---p1--");
        v0_4.append(v3_2);
        com.yunke.util.j.c("脚本执行---motoClick", v0_4.toString());
        return;
    }

    private static final void l0(String p2, com.yunke.util.InjectSdkHelper$InjectActionResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "p1");
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append("p0--");
        v0_4.append(p2);
        v0_4.append("---p1--");
        v0_4.append(v3_2);
        com.yunke.util.j.c("脚本执行----motoBack", v0_4.toString());
        return;
    }

    private static final void n0(String p2, com.yunke.util.InjectSdkHelper$InjectActionResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "p1");
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append("p0--");
        v0_4.append(p2);
        v0_4.append("---p1--");
        v0_4.append(v3_2);
        com.yunke.util.j.c("脚本执行---motoLongClick", v0_4.toString());
        return;
    }

    public static synthetic void p0(com.yunke.rpa.api.By p7, int p8, int p9, int p10, int p11, long p12, int p14, Object p15)
    {
        if ((p14 & 16) != 0) {
            p12 = 1300;
        }
        p7.o0(p8, p9, p10, p11, p12);
        return;
    }

    private static final void q0(String p2, com.yunke.util.InjectSdkHelper$InjectActionResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "p1");
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append("p0--");
        v0_4.append(p2);
        v0_4.append("---p1--");
        v0_4.append(v3_2);
        com.yunke.util.j.c("脚本执行----motoSwipe", v0_4.toString());
        return;
    }

    public static synthetic void t0(com.yunke.rpa.api.By p0, int p1, int p2, boolean p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 1;
        }
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.s0(p1, p2, p3, p4);
        return;
    }

    public static synthetic void w0(com.yunke.rpa.api.By p7, int p8, int p9, long p10, boolean p12, boolean p13, int p14, Object p15)
    {
        if ((p14 & 8) != 0) {
            p12 = 1;
        }
        if ((p14 & 16) != 0) {
            p13 = 0;
        }
        p7.v0(p8, p9, p10, p12, p13);
        return;
    }

    public static synthetic boolean x(com.yunke.rpa.api.By p0, android.view.accessibility.AccessibilityNodeInfo p1, boolean p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.w(p1, p2, p3);
    }

    public final com.yunke.rpa.uni.BySelector A(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "desc");
        return new com.yunke.rpa.uni.BySelector().w(p2);
    }

    public final com.yunke.rpa.uni.BySelector A0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        return new com.yunke.rpa.uni.BySelector().g0(p2);
    }

    public final com.yunke.rpa.uni.BySelector B(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "desc");
        return new com.yunke.rpa.uni.BySelector().x(p2);
    }

    public final com.yunke.rpa.uni.BySelector B0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        return new com.yunke.rpa.uni.BySelector().h0(p2);
    }

    public final com.yunke.rpa.uni.BySelector C(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "desc");
        return new com.yunke.rpa.uni.BySelector().y(p2);
    }

    public final void C0(int p7, int p8)
    {
        try {
            com.dianming.phoneapp.MyAccessibilityService v1_3;
            com.dianming.phoneapp.MyAccessibilityService v1_1 = new android.graphics.Path();
            v1_1.moveTo(((float) p7), ((float) p8));
            android.accessibilityservice.GestureDescription v7_4 = new android.accessibilityservice.GestureDescription$Builder().addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v1_1, 0, kotlin.random.Random.Default.nextLong(80, 121))).build();
            com.dianming.phoneapp.MyAccessibilityService v8_1 = m3.b.b();
        } catch (Exception) {
            return;
        }
        if (v8_1 == null) {
            v1_3 = 0;
        } else {
            com.dianming.phoneapp.MyAccessibilityService v1_2 = v8_1.a();
            if (v1_2 == null) {
            } else {
                v1_3 = v1_2.b();
            }
        }
        if (v1_3 == null) {
            return;
        } else {
            v8_1.a().b().dispatchGesture(v7_4, 0, 0);
            return;
        }
    }

    public final com.yunke.rpa.uni.BySelector D(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "desc");
        return new com.yunke.rpa.uni.BySelector().z(p2);
    }

    public final void D0(int p7, int p8, long p9)
    {
        try {
            com.dianming.phoneapp.MyAccessibilityService v10_1;
            android.graphics.Path v1_1 = new android.graphics.Path();
            v1_1.moveTo(((float) p7), ((float) p8));
            android.accessibilityservice.GestureDescription v7_2 = new android.accessibilityservice.GestureDescription$Builder().addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v1_1, 0, p9)).build();
            com.dianming.phoneapp.MyAccessibilityService v8_1 = m3.b.b();
        } catch (Exception) {
            return;
        }
        if (v8_1 == null) {
            v10_1 = 0;
        } else {
            com.dianming.phoneapp.MyAccessibilityService v10_0 = v8_1.a();
            if (v10_0 == null) {
            } else {
                v10_1 = v10_0.b();
            }
        }
        if (v10_1 == null) {
            return;
        } else {
            v8_1.a().b().dispatchGesture(v7_2, 0, 0);
            return;
        }
    }

    public final boolean F0()
    {
        if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
            return m3.b.b().a().d();
        } else {
            com.yunke.util.InjectSdkHelper.l();
            return 1;
        }
    }

    public final boolean G0(int p12, int p13, int p14, int p15, long p16)
    {
        return com.yunke.rpa.api.By.I0(this, p12, p13, p14, p15, p16, 1, 0, 64, 0);
    }

    public final com.yunke.rpa.uni.BySelector H()
    {
        return new com.yunke.rpa.uni.BySelector().u0(1);
    }

    public final boolean H0(int p18, int p19, int p20, int p21, long p22, boolean p24, boolean p25)
    {
        if ((p24) && (!p25)) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                return this.O(0, p22, new int[][] {new int[] {p18, p19}), new int[] {p20, p21})}));
            } else {
                if (com.yunke.util.InjectSdkHelper.l()) {
                    com.yunke.rpa.api.By.p0(this, p18, p19, p20, p21, 0, 16, 0);
                }
                return 1;
            }
        } else {
            return this.O(0, p22, new int[][] {new int[] {p18, p19}), new int[] {p20, p21})}));
        }
    }

    public final com.yunke.rpa.uni.UiObject I(String p9, String p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "className");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "text");
        String v0_1 = 0;
        Boolean v1_1 = 0;
        int v3 = 0;
        com.yunke.rpa.uni.UiObject v2 = 0;
        while ((v2 == null) && (v3 < p11)) {
            Thread.sleep(2000);
            v2 = this.q(p9).n0(p10).P(50);
            if (v2 == null) {
                v2 = this.q(p9).v(p10).P(50);
            }
            Thread.sleep(500);
            v3++;
        }
        if (v2 != null) {
            v0_1 = 1;
        }
        String v9_1;
        if (v2 == null) {
            v9_1 = 0;
        } else {
            v9_1 = v2.r();
        }
        int v10_1;
        if (v2 == null) {
            v10_1 = 0;
        } else {
            v10_1 = v2.Q0();
        }
        int v11_1;
        if (v2 == null) {
            v11_1 = 0;
        } else {
            v11_1 = v2.F();
        }
        if (v2 != null) {
            v1_1 = Boolean.valueOf(v2.y());
        }
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("findNode--------- uiNode=");
        v5_1.append(v0_1);
        v5_1.append(" class=");
        v5_1.append(v9_1);
        v5_1.append(" text=");
        v5_1.append(v10_1);
        v5_1.append(" desc=");
        v5_1.append(v11_1);
        v5_1.append(" click=");
        v5_1.append(v1_1);
        v5_1.append(" findCount=");
        v5_1.append(v3);
        v5_1.append(" ");
        com.yunke.util.j.c("By", v5_1.toString());
        return v2;
    }

    public final boolean J0(boolean p12, boolean p13)
    {
        int v0_1 = (com.blankj.utilcode.util.g1.c() / 10);
        int v3 = (com.blankj.utilcode.util.g1.d() / 2);
        return com.yunke.rpa.api.By.a.H0(v3, (v0_1 * 3), v3, (v0_1 * 7), 1300, p12, p13);
    }

    public final com.yunke.rpa.uni.UiObject K(String p9, String p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "className");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "desc");
        String v0_1 = 0;
        Boolean v1_1 = 0;
        int v3 = 0;
        com.yunke.rpa.uni.UiObject v2 = 0;
        while ((v2 == null) && (v3 < p11)) {
            Thread.sleep(2000);
            v2 = this.q(p9).v(p10).P(50);
            Thread.sleep(500);
            v3++;
        }
        if (v2 != null) {
            v0_1 = 1;
        }
        String v9_1;
        if (v2 == null) {
            v9_1 = 0;
        } else {
            v9_1 = v2.r();
        }
        int v10_1;
        if (v2 == null) {
            v10_1 = 0;
        } else {
            v10_1 = v2.Q0();
        }
        int v11_1;
        if (v2 == null) {
            v11_1 = 0;
        } else {
            v11_1 = v2.F();
        }
        if (v2 != null) {
            v1_1 = Boolean.valueOf(v2.y());
        }
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("findNodeDesc--------- uiNode=");
        v5_1.append(v0_1);
        v5_1.append(" class=");
        v5_1.append(v9_1);
        v5_1.append(" text=");
        v5_1.append(v10_1);
        v5_1.append(" desc=");
        v5_1.append(v11_1);
        v5_1.append(" click=");
        v5_1.append(v1_1);
        v5_1.append(" findCount=");
        v5_1.append(v3);
        v5_1.append(" ");
        com.yunke.util.j.c("By", v5_1.toString());
        return v2;
    }

    public final boolean L0(boolean p12, boolean p13)
    {
        int v0_1 = (com.blankj.utilcode.util.g1.c() / 10);
        int v3 = (com.blankj.utilcode.util.g1.d() / 2);
        return com.yunke.rpa.api.By.a.H0(v3, (v0_1 * 7), v3, (v0_1 * 3), 1300, p12, p13);
    }

    public final com.yunke.rpa.uni.UiObject M(String p9, String p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "className");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "text");
        String v0_1 = 0;
        Boolean v1_1 = 0;
        int v3 = 0;
        com.yunke.rpa.uni.UiObject v2 = 0;
        while ((v2 == null) && (v3 < p11)) {
            Thread.sleep(2000);
            v2 = this.q(p9).n0(p10).P(50);
            Thread.sleep(500);
            v3++;
        }
        if (v2 != null) {
            v0_1 = 1;
        }
        String v9_1;
        if (v2 == null) {
            v9_1 = 0;
        } else {
            v9_1 = v2.r();
        }
        int v10_1;
        if (v2 == null) {
            v10_1 = 0;
        } else {
            v10_1 = v2.Q0();
        }
        int v11_1;
        if (v2 == null) {
            v11_1 = 0;
        } else {
            v11_1 = v2.F();
        }
        if (v2 != null) {
            v1_1 = Boolean.valueOf(v2.y());
        }
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("findNodeText--------- uiNode=");
        v5_1.append(v0_1);
        v5_1.append(" class=");
        v5_1.append(v9_1);
        v5_1.append(" text=");
        v5_1.append(v10_1);
        v5_1.append(" desc=");
        v5_1.append(v11_1);
        v5_1.append(" click=");
        v5_1.append(v1_1);
        v5_1.append(" findCount=");
        v5_1.append(v3);
        v5_1.append(" ");
        com.yunke.util.j.c("By", v5_1.toString());
        return v2;
    }

    public final void N0()
    {
        int v3 = ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4602678819172646912));
        double v0_3 = ((double) ((int) (((double) com.blankj.utilcode.util.g1.d()) * 4605380978949069210)));
        com.yunke.rpa.api.By.a.G0(v3, ((int) (4605380978949069210 * v0_3)), v3, ((int) (v0_3 * 4596373779694328218)), 1500);
        return;
    }

    public final com.yunke.rpa.uni.BySelector O0(boolean p2)
    {
        return new com.yunke.rpa.uni.BySelector().j0(p2);
    }

    public final Object P(int p9, int p10, kotlin.coroutines.Continuation p11)
    {
        kotlin.Unit v9_2 = com.yunke.rpa.api.By.R(this, p9, p10, 1, 0, p11, 8, 0);
        if (v9_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v9_2;
        }
    }

    public final void P0(long p2)
    {
        try {
            Thread.sleep(p2);
            return;
        } catch (InterruptedException v2_1) {
            String v3_1 = new StringBuilder();
            v3_1.append("sleep ");
            v3_1.append(v2_1);
            com.yunke.util.j.b("BY", v3_1.toString(), v2_1);
            return;
        }
    }

    public final Object Q(int p5, int p6, boolean p7, boolean p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.rpa.api.By$a v0_2;
        if (!(p9 instanceof com.yunke.rpa.api.By$a)) {
            v0_2 = new com.yunke.rpa.api.By$a(this, p9);
        } else {
            v0_2 = ((com.yunke.rpa.api.By$a) p9);
            Object v1_2 = ((com.yunke.rpa.api.By$a) p9).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.api.By$a) p9).f = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.api.By v7_6;
        String v9_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            String v9_3 = new StringBuilder();
            v9_3.append("isWx");
            v9_3.append(p7);
            v9_3.append("---isQW");
            v9_3.append(p8);
            com.yunke.util.j.c("执行操作", v9_3.toString());
            if ((p7 != null) && (!p8)) {
                if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                    this.C0(p5, p6);
                    return kotlin.Unit.INSTANCE;
                } else {
                    if (com.yunke.util.NotificationPopupHandlingState.c()) {
                        v0_2.a = this;
                        v0_2.b = p5;
                        v0_2.c = p6;
                        v0_2.f = 1;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                            return v1_1;
                        }
                    }
                    v7_6 = this;
                }
            } else {
                this.C0(p5, p6);
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p6 = v0_2.c;
                p5 = v0_2.b;
                v7_6 = ((com.yunke.rpa.api.By) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            }
        }
        v7_6.i0(p5, p6);
        return kotlin.Unit.INSTANCE;
    }

    public final com.yunke.rpa.uni.BySelector R0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        return new com.yunke.rpa.uni.BySelector().n0(p2);
    }

    public final Object S(int p5, int p6, long p7, kotlin.coroutines.Continuation p9)
    {
        com.yunke.rpa.api.By v0_2;
        if (!(p9 instanceof com.yunke.rpa.api.By$b)) {
            v0_2 = new com.yunke.rpa.api.By$b(this, p9);
        } else {
            v0_2 = ((com.yunke.rpa.api.By$b) p9);
            Object v1_2 = ((com.yunke.rpa.api.By$b) p9).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.api.By$b) p9).g = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.api.By v0_3;
        Object v9_1 = v0_2.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.g;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                this.D0(p5, p6, p7);
                return kotlin.Unit.INSTANCE;
            } else {
                if (com.yunke.util.NotificationPopupHandlingState.c()) {
                    v0_2.a = this;
                    v0_2.b = p5;
                    v0_2.c = p6;
                    v0_2.d = p7;
                    v0_2.g = 1;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                        return v1_1;
                    }
                }
                v0_3 = this;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p7 = v0_2.d;
                p6 = v0_2.c;
                p5 = v0_2.b;
                v0_3 = ((com.yunke.rpa.api.By) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            }
        }
        v0_3.m0(p5, p6, p7);
        return kotlin.Unit.INSTANCE;
    }

    public final com.yunke.rpa.uni.BySelector S0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        return new com.yunke.rpa.uni.BySelector().o0(p2);
    }

    public final com.yunke.rpa.uni.BySelector T0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        return new com.yunke.rpa.uni.BySelector().p0(p2);
    }

    public final boolean U()
    {
        return this.V(1, 0);
    }

    public final com.yunke.rpa.uni.BySelector U0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "regex");
        return new com.yunke.rpa.uni.BySelector().q0(p2);
    }

    public final boolean V(boolean p1, boolean p2)
    {
        if (p1 != 0) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                return m3.b.b().a().b().performGlobalAction(2);
            } else {
                if (com.yunke.util.InjectSdkHelper.l()) {
                    this.k0();
                }
                return 1;
            }
        } else {
            return m3.b.b().a().b().performGlobalAction(2);
        }
    }

    public final com.yunke.rpa.uni.BySelector V0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        return new com.yunke.rpa.uni.BySelector().r0(p2);
    }

    public final com.yunke.rpa.uni.BySelector X(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        return new com.yunke.rpa.uni.BySelector().V(p2);
    }

    public final com.yunke.rpa.uni.BySelector Y(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        return new com.yunke.rpa.uni.BySelector().W(p2);
    }

    public final com.yunke.rpa.uni.BySelector Z(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        return new com.yunke.rpa.uni.BySelector().X(p2);
    }

    public final com.yunke.rpa.uni.BySelector a0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        return new com.yunke.rpa.uni.BySelector().Y(p2);
    }

    public final com.yunke.rpa.uni.BySelector b0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        return new com.yunke.rpa.uni.BySelector().Z(p2);
    }

    public final String c0()
    {
        return m3.b.b().a().a().c();
    }

    public final String d0()
    {
        return m3.b.b().a().a().d();
    }

    public final boolean e0(com.yunke.rpa.uni.UiObject p12, long p13)
    {
        if (p12) {
            android.os.Handler v2_0 = 0;
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                if (android.os.Looper.myLooper() == null) {
                    android.os.Looper.prepare();
                }
                android.os.Looper v3 = android.os.Looper.myLooper();
                boolean v12_1 = p12.l();
                Exception v0_1 = new kotlin.jvm.internal.Ref$BooleanRef();
                android.accessibilityservice.GestureDescription$Builder v4_1 = new android.accessibilityservice.GestureDescription$Builder();
                android.graphics.Path v6_1 = new android.graphics.Path();
                v6_1.moveTo(((float) v12_1.centerX()), ((float) v12_1.centerY()));
                v4_1.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v6_1, 0, p13));
                if (v3 != null) {
                    v2_0 = new android.os.Handler(v3);
                }
                m3.b.b().a().b().dispatchGesture(v4_1.build(), new com.yunke.rpa.api.By$longClick$1(v0_1, v3), v2_0);
                if ((v3 != null) && (v3.getThread().isAlive())) {
                    android.os.Looper.loop();
                }
                return v0_1.element;
            } else {
                if (com.yunke.util.InjectSdkHelper.l()) {
                    p12.k0();
                }
                return 1;
            }
            android.accessibilityservice.GestureDescription v13_4 = new StringBuilder();
            v13_4.append("gesture error: ");
            v13_4.append(boolean v12_9);
            com.yunke.util.j.c("By", v13_4.toString());
            if (v2_0 != null) {
                try {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v2_0, android.os.Looper.myLooper())) {
                        if (v2_0.getThread().isAlive()) {
                            v2_0.quitSafely();
                        }
                    }
                } catch (Exception v0_7) {
                    boolean v12_17 = v0_7;
                    com.yunke.rpa.api.By$longClick$1 v14_4 = new StringBuilder();
                    v14_4.append("quit looper error: ");
                    v14_4.append(v12_17);
                    com.yunke.util.j.c("By", v14_4.toString());
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final boolean f()
    {
        return com.yunke.rpa.api.By.h(this, 1, 0, 2, 0);
    }

    public final com.yunke.rpa.uni.BySelector f0(boolean p2)
    {
        return new com.yunke.rpa.uni.BySelector().b0(p2);
    }

    public final boolean g(boolean p2, boolean p3)
    {
        if ((p2) && (!p3)) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                return m3.b.b().a().b().performGlobalAction(1);
            } else {
                if (com.yunke.util.InjectSdkHelper.l()) {
                    this.g0();
                }
                return 1;
            }
        } else {
            return m3.b.b().a().b().performGlobalAction(1);
        }
    }

    public final boolean g0()
    {
        if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
            com.yunke.rpa.api.By.a.f();
            return 1;
        } else {
            if (com.yunke.util.InjectSdkHelper.l()) {
                com.yunke.util.InjectSdkHelper.x("motoBack", 4, new com.yunke.rpa.api.b());
            }
            return 1;
        }
    }

    public final com.yunke.rpa.uni.BySelector i(int p2, int p3, int p4, int p5)
    {
        return new com.yunke.rpa.uni.BySelector().c(p2, p3, p4, p5);
    }

    public final void i0(int p5, int p6)
    {
        if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
            com.yunke.util.j.c("motoClick", "---无权限---");
            return;
        } else {
            if (!com.yunke.util.InjectSdkHelper.l()) {
                StringBuilder v0_2 = new StringBuilder();
                v0_2.append("注入权限未开启，跳过坐标点击 x=");
                v0_2.append(p5);
                v0_2.append(", y=");
                v0_2.append(p6);
                com.yunke.util.j.c("motoClick", v0_2.toString());
                return;
            } else {
                StringBuilder v0_5 = new StringBuilder();
                v0_5.append("执行微信注入坐标点击 x=");
                v0_5.append(p5);
                v0_5.append(", y=");
                v0_5.append(p6);
                com.yunke.util.j.c("motoClick", v0_5.toString());
                com.yunke.util.InjectSdkHelper.c("motoClick", p5, p6, new com.yunke.rpa.api.e());
                return;
            }
        }
    }

    public final com.yunke.rpa.uni.BySelector j(android.graphics.Rect p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "rect");
        return new com.yunke.rpa.uni.BySelector().d(p2);
    }

    public final com.yunke.rpa.uni.BySelector k(int p2, int p3, int p4, int p5)
    {
        return new com.yunke.rpa.uni.BySelector().e(p2, p3, p4, p5);
    }

    public final boolean k0()
    {
        if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
            com.yunke.rpa.api.By.a.f();
            return 1;
        } else {
            if (com.yunke.util.InjectSdkHelper.l()) {
                com.yunke.util.InjectSdkHelper.x("motoBack", 3, new com.yunke.rpa.api.d());
            }
            return 1;
        }
    }

    public final com.yunke.rpa.uni.BySelector l(android.graphics.Rect p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "rect");
        return new com.yunke.rpa.uni.BySelector().f(p2);
    }

    public final com.yunke.rpa.uni.BySelector m(android.graphics.Rect p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "rect");
        return new com.yunke.rpa.uni.BySelector().g(p2);
    }

    public final void m0(int p8, int p9, long p10)
    {
        if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
            com.yunke.util.j.c("motoLongClick", "---无权限---");
            return;
        } else {
            if (com.yunke.util.InjectSdkHelper.l()) {
                com.yunke.util.InjectSdkHelper.s("motoLongClick", p8, p9, p10, new com.yunke.rpa.api.c());
                return;
            }
        }
        return;
    }

    public final com.yunke.rpa.uni.BySelector n(int p2, int p3, int p4, int p5)
    {
        return new com.yunke.rpa.uni.BySelector().h(p2, p3, p4, p5);
    }

    public final com.yunke.rpa.uni.BySelector o(android.graphics.Rect p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "rect");
        return new com.yunke.rpa.uni.BySelector().i(p2);
    }

    public final void o0(int p11, int p12, int p13, int p14, long p15)
    {
        if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
            com.yunke.util.j.c("motoSwipe", "---无权限---");
            return;
        } else {
            if (com.yunke.util.InjectSdkHelper.l()) {
                com.yunke.util.InjectSdkHelper.B("motoClick", p11, p12, p13, p14, p15, new com.yunke.rpa.api.a());
                return;
            }
        }
        return;
    }

    public final com.yunke.rpa.uni.BySelector p(android.graphics.Rect p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "rect");
        return new com.yunke.rpa.uni.BySelector().j(p2);
    }

    public final com.yunke.rpa.uni.BySelector q(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "clazz");
        return new com.yunke.rpa.uni.BySelector().m(p2);
    }

    public final com.yunke.rpa.uni.BySelector r(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "clazz");
        return new com.yunke.rpa.uni.BySelector().n(p2);
    }

    public final void r0(int p8, int p9)
    {
        com.yunke.rpa.api.By.t0(this, p8, p9, 1, 0, 8, 0);
        return;
    }

    public final com.yunke.rpa.uni.BySelector s(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "clazz");
        return new com.yunke.rpa.uni.BySelector().o(p2);
    }

    public final void s0(int p3, int p4, boolean p5, boolean p6)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("isWx");
        v0_1.append(p5);
        v0_1.append("---isQW");
        v0_1.append(p6);
        com.yunke.util.j.c("执行操作", v0_1.toString());
        if ((p5 != 0) && (!p6)) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                this.C0(p3, p4);
                return;
            } else {
                if (com.yunke.util.NotificationPopupHandlingState.c()) {
                    this.P0(2000);
                }
                this.i0(p3, p4);
                return;
            }
        } else {
            this.C0(p3, p4);
            return;
        }
    }

    public final com.yunke.rpa.uni.BySelector t(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "clazz");
        return new com.yunke.rpa.uni.BySelector().p(p2);
    }

    public final com.yunke.rpa.uni.BySelector u(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "clazz");
        return new com.yunke.rpa.uni.BySelector().q(p2);
    }

    public final void u0(int p10, int p11, long p12)
    {
        com.yunke.rpa.api.By.w0(this, p10, p11, p12, 1, 0, 16, 0);
        return;
    }

    public final boolean v(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        return this.w(p3, 1, 0);
    }

    public final void v0(int p3, int p4, long p5, boolean p7, boolean p8)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("isWx");
        v0_1.append(p7);
        v0_1.append("---isQW");
        v0_1.append(p8);
        com.yunke.util.j.c("执行操作", v0_1.toString());
        if ((p7 != 0) && (!p8)) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                this.D0(p3, p4, p5);
                return;
            } else {
                if (com.yunke.util.NotificationPopupHandlingState.c()) {
                    this.P0(2000);
                }
                this.m0(p3, p4, p5);
                return;
            }
        } else {
            this.D0(p3, p4, p5);
            return;
        }
    }

    public final boolean w(android.view.accessibility.AccessibilityNodeInfo p10, boolean p11, boolean p12)
    {
        android.graphics.Rect v1_3;
        if (p10 == 0) {
            v1_3 = 0;
        } else {
            v1_3 = 1;
        }
        String v2_2 = new StringBuilder();
        v2_2.append("clickGesture--------------node=");
        v2_2.append(v1_3);
        com.yunke.util.j.c("By", v2_2.toString());
        if (p10 != 0) {
            android.graphics.Rect v1_2 = new android.graphics.Rect();
            p10.getBoundsInScreen(v1_2);
            int v10_1 = com.blankj.utilcode.util.k0.v(v1_2);
            android.accessibilityservice.GestureDescription$StrokeDescription v3_1 = new StringBuilder();
            v3_1.append("clickGesture--------------nodeRect=");
            v3_1.append(v10_1);
            com.yunke.util.j.c("By", v3_1.toString());
            if ((v1_2.centerX() > 0) && (v1_2.centerY() > 0)) {
                if ((p11 == 0) || (!com.yunke.common.net.PrivateDomainAddress.a.s())) {
                    int v10_8 = new android.accessibilityservice.GestureDescription$Builder();
                    android.graphics.Path v4_2 = new android.graphics.Path();
                    v4_2.moveTo(((float) v1_2.centerX()), ((float) v1_2.centerY()));
                    v10_8.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v4_2, 80, 200));
                    return m3.b.b().a().b().dispatchGesture(v10_8.build(), 0, 0);
                } else {
                    if (!com.yunke.util.InjectSdkHelper.l()) {
                        return 1;
                    } else {
                        int v10_13 = new android.graphics.Rect();
                        this.i0(v10_13.centerX(), v10_13.centerY());
                        return 1;
                    }
                }
            }
        }
        return 0;
    }

    public final com.yunke.rpa.uni.BySelector x0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        return new com.yunke.rpa.uni.BySelector().d0(p2);
    }

    public final com.yunke.rpa.uni.UiObject y(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (p2 == 0) {
            return 0;
        } else {
            return com.yunke.rpa.uni.UiObject.c.a(p2);
        }
    }

    public final com.yunke.rpa.uni.BySelector y0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        return new com.yunke.rpa.uni.BySelector().e0(p2);
    }

    public final com.yunke.rpa.uni.BySelector z(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "desc");
        return new com.yunke.rpa.uni.BySelector().v(p2);
    }

    public final com.yunke.rpa.uni.BySelector z0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "packageName");
        return new com.yunke.rpa.uni.BySelector().f0(p2);
    }
}
