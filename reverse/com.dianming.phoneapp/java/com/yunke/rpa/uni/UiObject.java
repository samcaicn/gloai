package com.yunke.rpa.uni;
public final class UiObject extends androidx.core.view.accessibility.AccessibilityNodeInfoCompat {
    public static final com.yunke.rpa.uni.UiObject$Companion c;
    private final int a;
    private int b;

    static UiObject()
    {
        com.yunke.rpa.uni.UiObject.c = new com.yunke.rpa.uni.UiObject$Companion(0);
        return;
    }

    public UiObject(android.view.accessibility.AccessibilityNodeInfo p4)
    {
        this(p4, 0, 2, 0);
        return;
    }

    public UiObject(android.view.accessibility.AccessibilityNodeInfo p2, int p3)
    {
        this(p2, 0, p3);
        return;
    }

    public UiObject(android.view.accessibility.AccessibilityNodeInfo p1, int p2, int p3)
    {
        super(p1);
        super.a = p3;
        super.b = p2;
        return;
    }

    public synthetic UiObject(android.view.accessibility.AccessibilityNodeInfo p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = -1;
        }
        this(p1, p2);
        return;
    }

    public static synthetic Object B(com.yunke.rpa.uni.UiObject p0, boolean p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 1;
        }
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.z(p1, p2, p3);
    }

    public static synthetic boolean B0(com.yunke.rpa.uni.UiObject p0, boolean p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.A0(p1, p2);
    }

    public static synthetic Object C(com.yunke.rpa.uni.UiObject p1, boolean p2, boolean p3, boolean p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 1;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.A(p2, p3, p4, p5);
    }

    public static synthetic boolean E0(com.yunke.rpa.uni.UiObject p0, boolean p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.D0(p1, p2);
    }

    public static synthetic com.yunke.rpa.uni.UiObject M(com.yunke.rpa.uni.UiObject p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.L(p1, p2);
    }

    public static synthetic boolean M0(com.yunke.rpa.uni.UiObject p0, String p1, boolean p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.L0(p1, p2, p3);
    }

    public static synthetic Object P0(com.yunke.rpa.uni.UiObject p0, String p1, boolean p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 1;
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.O0(p1, p2, p3, p4);
    }

    private static final void W(String p2, com.yunke.util.InjectSdkHelper$InjectActionResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "p1");
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append("p0--");
        v0_4.append(p2);
        v0_4.append("---p1--");
        v0_4.append(v3_2);
        com.yunke.util.j.c("motoBack", v0_4.toString());
        return;
    }

    private static final void Y(String p1, com.yunke.util.InjectSdkHelper$InjectActionResult p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "injectResult");
        if (!p2.j()) {
            String v1_5 = com.yunke.util.GsonUtils.a.d(p2);
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("脚本执行---motoClearInputTextAt--");
            v2_2.append(v1_5);
            com.yunke.util.j.d(v2_2.toString());
        }
        return;
    }

    public static synthetic void a(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.uni.UiObject.Y(p0, p1);
        return;
    }

    public static synthetic void a0(com.yunke.rpa.uni.UiObject p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.Z(p1);
        return;
    }

    public static synthetic void b(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.uni.UiObject.l0(p0, p1);
        return;
    }

    private static final void b0(String p2, com.yunke.util.InjectSdkHelper$InjectActionResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "p1");
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append("p0--");
        v0_4.append(p2);
        v0_4.append("---p1--");
        v0_4.append(v3_2);
        com.yunke.util.j.c("脚本执行injectClick", v0_4.toString());
        return;
    }

    public static synthetic void c(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.uni.UiObject.o0(p0, p1);
        return;
    }

    public static synthetic void d(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.uni.UiObject.d0(p0, p1);
        return;
    }

    private static final void d0(String p2, com.yunke.util.InjectSdkHelper$InjectActionResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "p1");
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append("p0--");
        v0_4.append(p2);
        v0_4.append("---p1--");
        v0_4.append(v3_2);
        com.yunke.util.j.c("脚本执行---motoDeleteAndInputText", v0_4.toString());
        return;
    }

    public static synthetic void e(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.uni.UiObject.j0(p0, p1);
        return;
    }

    public static synthetic void f(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.uni.UiObject.W(p0, p1);
        return;
    }

    private static final void f0(String p2, com.yunke.util.InjectSdkHelper$InjectActionResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "p1");
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append("p0--");
        v0_4.append(p2);
        v0_4.append("---p1--");
        v0_4.append(v3_2);
        com.yunke.util.j.c("motoDeleteText", v0_4.toString());
        return;
    }

    public static synthetic void g(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.uni.UiObject.h0(p0, p1);
        return;
    }

    public static synthetic void h(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.uni.UiObject.b0(p0, p1);
        return;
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
        com.yunke.util.j.c("motoDoubleClickClick", v0_4.toString());
        return;
    }

    public static synthetic void i(String p0, com.yunke.util.InjectSdkHelper$InjectActionResult p1)
    {
        com.yunke.rpa.uni.UiObject.f0(p0, p1);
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
        com.yunke.util.j.c("脚本执行---motoInputTextAt", v0_4.toString());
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
        com.yunke.util.j.c("脚本执行---injectLongClick", v0_4.toString());
        return;
    }

    public static synthetic void n0(com.yunke.rpa.uni.UiObject p7, int p8, int p9, int p10, int p11, long p12, int p14, Object p15)
    {
        if ((p14 & 16) != 0) {
            p12 = 1300;
        }
        p7.m0(p8, p9, p10, p11, p12);
        return;
    }

    private static final void o0(String p2, com.yunke.util.InjectSdkHelper$InjectActionResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "p1");
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_4 = new StringBuilder();
        v0_4.append("p0--");
        v0_4.append(p2);
        v0_4.append("---p1--");
        v0_4.append(v3_2);
        com.yunke.util.j.c("脚本执行--motoSwipe", v0_4.toString());
        return;
    }

    public static synthetic void s0(com.yunke.rpa.uni.UiObject p0, boolean p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.r0(p1, p2);
        return;
    }

    public static synthetic boolean u(com.yunke.rpa.uni.UiObject p0, boolean p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.t(p1, p2);
    }

    public static synthetic Object w(com.yunke.rpa.uni.UiObject p0, boolean p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 1;
        }
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.v(p1, p2, p3);
    }

    private final void x()
    {
        try {
            if (!this.performAction(16)) {
                this.x0();
                return;
            }
        } catch (Exception v0_2) {
            v0_2.toString();
        }
        return;
    }

    private final void x0()
    {
        int v0_5;
        int v0_0 = this.getInfo();
        if (!(v0_0 instanceof android.view.accessibility.AccessibilityNodeInfo)) {
            v0_5 = 0;
        } else {
            v0_5 = ((android.view.accessibility.AccessibilityNodeInfo) v0_0);
        }
        if (v0_5 != 0) {
            com.yunke.rpa.api.By v1_3 = new android.graphics.Rect();
            v0_5.getBoundsInScreen(v1_3);
            int v0_1 = this.y0(v1_3);
            if (v0_1 != 0) {
                com.yunke.rpa.api.By.a.C0(((Number) v0_1.getFirst()).intValue(), ((Number) v0_1.getSecond()).intValue());
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    private final kotlin.Pair y0(android.graphics.Rect p11)
    {
        int v2_5;
        Integer v1_4;
        Integer v1_0 = p11.width();
        int v2_4 = p11.height();
        if ((v1_0 <= null) || ((v2_4 <= 0) || (p11.left < 0))) {
            p11.toString();
            v2_5 = kotlin.ranges.RangesKt.coerceAtLeast(p11.centerX(), 1);
            v1_4 = kotlin.ranges.RangesKt.coerceAtLeast(p11.centerY(), 1);
        } else {
            if (p11.top >= 0) {
                int v3_0 = kotlin.random.Random.Default;
                int v2_0 = ((int) (((v3_0.nextDouble() - 4602678819172646912) * ((double) v2_4)) * 4596373779694328218));
                int v3_6 = (p11.centerX() + ((int) (((v3_0.nextDouble() - 4602678819172646912) * ((double) v1_0)) * 4596373779694328218)));
                Integer v1_3 = (p11.centerY() + v2_0);
                v2_5 = kotlin.ranges.RangesKt.coerceIn(v3_6, kotlin.ranges.RangesKt.coerceAtLeast((p11.left + 2), 1), (p11.right - 2));
                v1_4 = kotlin.ranges.RangesKt.coerceIn(v1_3, kotlin.ranges.RangesKt.coerceAtLeast((p11.top + 2), 1), (p11.bottom - 2));
                p11.centerX();
                p11.centerY();
            } else {
            }
        }
        if ((v2_5 > 0) && (v1_4 > null)) {
            return new kotlin.Pair(Integer.valueOf(v2_5), Integer.valueOf(v1_4));
        } else {
            return 0;
        }
    }

    public final Object A(boolean p5, boolean p6, boolean p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.rpa.uni.UiObject$b v0_2;
        if (!(p8 instanceof com.yunke.rpa.uni.UiObject$b)) {
            v0_2 = new com.yunke.rpa.uni.UiObject$b(this, p8);
        } else {
            v0_2 = ((com.yunke.rpa.uni.UiObject$b) p8);
            Object v1_2 = ((com.yunke.rpa.uni.UiObject$b) p8).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.uni.UiObject$b) p8).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v5_7;
        String v8_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            String v8_3 = new StringBuilder();
            v8_3.append("isWx");
            v8_3.append(p5);
            v8_3.append("---isQW");
            v8_3.append(p6);
            com.yunke.util.j.c("执行操作", v8_3.toString());
            if ((p5 != null) && (p6 == null)) {
                if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                    this.x();
                    return kotlin.Unit.INSTANCE;
                } else {
                    if (com.yunke.util.NotificationPopupHandlingState.c()) {
                        v0_2.a = this;
                        v0_2.b = p7;
                        v0_2.e = 1;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                            return v1_1;
                        }
                    }
                    v5_7 = this;
                }
            } else {
                this.x();
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p7 = v0_2.b;
                v5_7 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        v5_7.Z(p7);
        return kotlin.Unit.INSTANCE;
    }

    public final boolean A0(boolean p11, boolean p12)
    {
        if (p11 == 0) {
            return this.performAction(8192);
        } else {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                return this.performAction(8192);
            } else {
                int v11_2 = this.l();
                if ((v11_2.width() <= 0) || (v11_2.height() <= 0)) {
                    return this.performAction(8192);
                } else {
                    int v2 = v11_2.centerX();
                    com.yunke.rpa.uni.UiObject.n0(this, v2, ((int) (((double) v11_2.top) + (((double) v11_2.height()) * 4599075939470750515))), v2, ((int) (((float) v11_2.top) + (((float) v11_2.height()) * 1060320051))), 0, 16, 0);
                    return 1;
                }
            }
            int v0_2.toString();
            return 0;
        }
    }

    public final boolean C0()
    {
        try {
            return com.yunke.rpa.uni.UiObject.E0(this, 1, 0, 2, 0);
        } catch (Exception v0_2) {
            v0_2.toString();
            return 0;
        }
    }

    public final void D()
    {
        if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
            this.x();
            return;
        } else {
            com.yunke.rpa.uni.UiObject.a0(this, 0, 1, 0);
            return;
        }
    }

    public final boolean D0(boolean p11, boolean p12)
    {
        com.yunke.rpa.uni.UiObject v1_1 = new StringBuilder();
        v1_1.append("isWx");
        v1_1.append(p11);
        v1_1.append("---isQW");
        v1_1.append(p12);
        com.yunke.util.j.c("执行操作", v1_1.toString());
        if (p11 == 0) {
            return this.performAction(4096);
        } else {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                return this.performAction(4096);
            } else {
                int v11_5 = this.l();
                if ((v11_5.width() <= 0) || (v11_5.height() <= 0)) {
                    return this.performAction(4096);
                } else {
                    int v2_1 = v11_5.centerX();
                    com.yunke.rpa.uni.UiObject.n0(this, v2_1, ((int) (((float) v11_5.top) + (((float) v11_5.height()) * 1060320051))), v2_1, ((int) (((float) v11_5.top) + (((float) v11_5.height()) * 1050253722))), 0, 16, 0);
                    return 1;
                }
            }
        }
    }

    public final int E()
    {
        return this.b;
    }

    public String F()
    {
        try {
            Exception v1_0 = this.getContentDescription();
        } catch (Exception v1_1) {
            v1_1.toString();
            return 0;
        }
        if (v1_0 == null) {
            return 0;
        } else {
            return v1_0.toString();
        }
    }

    public final boolean F0()
    {
        return this.isScrollable();
    }

    public int G()
    {
        return this.getDrawingOrder();
    }

    public final boolean G0()
    {
        return this.isSelected();
    }

    public final boolean H()
    {
        return this.isEnabled();
    }

    public boolean H0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
            android.os.Bundle v0_5 = new android.os.Bundle();
            v0_5.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", p3);
            return this.performAction(2097152, v0_5);
        } else {
            if (com.yunke.util.InjectSdkHelper.l()) {
                this.X(p3);
            }
            return 1;
        }
    }

    public final java.util.List I(com.yunke.rpa.uni.BySelector p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "selector");
        return p2.K(this);
    }

    public boolean I0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
            android.os.Bundle v0_5 = new android.os.Bundle();
            v0_5.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", p3);
            return this.performAction(2097152, v0_5);
        } else {
            if (com.yunke.util.InjectSdkHelper.l()) {
                this.i0(p3);
            }
            return 1;
        }
    }

    public final java.util.List J(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        com.yunke.rpa.uni.UiObject$Companion v2_1;
        Exception v1_8 = m3.b.b();
        if (v1_8 == null) {
            v2_1 = 0;
        } else {
            v2_1 = v1_8.a();
        }
        if (v2_1 != null) {
            Exception v1_0 = v1_8.d();
            if (v1_0 == null) {
                return v0_2;
            } else {
                java.util.Iterator v4_1 = v1_0.findAccessibilityNodeInfosByViewId(p4);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1, "null cannot be cast to non-null type kotlin.collections.List<android.view.accessibility.AccessibilityNodeInfo>");
                java.util.Objects.toString(v4_1);
                if (v4_1.isEmpty()) {
                    return v0_2;
                } else {
                    java.util.Iterator v4_2 = v4_1.iterator();
                    while (v4_2.hasNext()) {
                        Exception v1_5 = ((android.view.accessibility.AccessibilityNodeInfo) v4_2.next());
                        if (v1_5 != null) {
                            try {
                                v0_2.add(com.yunke.rpa.uni.UiObject.c.a(v1_5));
                            } catch (Exception v1_7) {
                                v1_7.toString();
                            }
                        }
                    }
                    return v0_2;
                }
            }
        } else {
            return v0_2;
        }
    }

    public boolean J0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        return this.K0(p2, 1);
    }

    public final com.yunke.rpa.uni.UiObject K(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        return com.yunke.rpa.uni.UiObject.M(this, p4, 0, 2, 0);
    }

    public boolean K0(String p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        return this.L0(p2, p3, 0);
    }

    public final com.yunke.rpa.uni.UiObject L(String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        int v2;
        com.yunke.rpa.uni.UiObject$Companion v1_6 = m3.b.b();
        if (v1_6 == null) {
            v2 = 0;
        } else {
            v2 = v1_6.a();
        }
        if (v2 != 0) {
            com.yunke.rpa.uni.UiObject$Companion v1_0 = v1_6.d();
            if (v1_0 == null) {
                return 0;
            } else {
                com.yunke.rpa.uni.UiObject v4_1 = v1_0.findAccessibilityNodeInfosByViewId(p4);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1, "null cannot be cast to non-null type kotlin.collections.List<android.view.accessibility.AccessibilityNodeInfo>");
                java.util.Objects.toString(v4_1);
                if ((v4_1.isEmpty()) || ((p5 >= v4_1.size()) || (v4_1.get(p5) == null))) {
                    return 0;
                } else {
                    return com.yunke.rpa.uni.UiObject.c.a(((android.view.accessibility.AccessibilityNodeInfo) v4_1.get(p5)));
                }
            }
        } else {
            return 0;
        }
    }

    public boolean L0(String p5, boolean p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "text");
        int v0_4 = new StringBuilder();
        v0_4.append("isWx");
        v0_4.append(p6);
        v0_4.append("---isQW");
        v0_4.append(p7);
        com.yunke.util.j.c("执行操作", v0_4.toString());
        if (p6 == 0) {
            int v6_2 = new android.os.Bundle();
            v6_2.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", p5);
            return this.performAction(2097152, v6_2);
        } else {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                int v6_6 = new android.os.Bundle();
                v6_6.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", p5);
                return this.performAction(2097152, v6_6);
            } else {
                if (com.yunke.util.InjectSdkHelper.l()) {
                    com.yunke.rpa.uni.UiObject.a0(this, 0, 1, 0);
                    Thread.sleep(1300);
                    this.X(p5);
                }
                return 1;
            }
        }
    }

    public final com.yunke.rpa.uni.UiObject N(com.yunke.rpa.uni.BySelector p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "selector");
        return p2.R(this);
    }

    public Object N0(String p3, kotlin.coroutines.Continuation p4)
    {
        return this.O0(p3, 1, 0, p4);
    }

    public final boolean O()
    {
        try {
            return this.performAction(1);
        } catch (int v0_2) {
            v0_2.toString();
            return 0;
        }
    }

    public Object O0(String p8, boolean p9, boolean p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.rpa.uni.UiObject$c v0_2;
        if (!(p11 instanceof com.yunke.rpa.uni.UiObject$c)) {
            v0_2 = new com.yunke.rpa.uni.UiObject$c(this, p11);
        } else {
            v0_2 = ((com.yunke.rpa.uni.UiObject$c) p11);
            Object v1_2 = ((com.yunke.rpa.uni.UiObject$c) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.uni.UiObject$c) p11).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v9_8;
        String v11_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.e;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v11_1);
                String v11_3 = new StringBuilder();
                v11_3.append("isWx");
                v11_3.append(p9);
                v11_3.append("---isQW");
                v11_3.append(p10);
                com.yunke.util.j.c("执行操作", v11_3.toString());
                if (p9 == null) {
                    com.yunke.rpa.uni.UiObject v9_2 = new android.os.Bundle();
                    v9_2.putCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE", p8);
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.performAction(2097152, v9_2));
                } else {
                    if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        if (com.yunke.util.InjectSdkHelper.l()) {
                            com.yunke.rpa.uni.UiObject.a0(this, 0, 1, 0);
                            v0_2.a = this;
                            v0_2.b = p8;
                            v0_2.e = 1;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                                v9_8 = this;
                                v9_8.X(p8);
                                v0_2.a = 0;
                                v0_2.b = 0;
                                v0_2.e = 2;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                                    return v1_1;
                                }
                            } else {
                                return v1_1;
                            }
                        }
                    }
                }
            } else {
                if (v2_0 == 1) {
                    p8 = ((String) v0_2.b);
                    v9_8 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        } catch (Boolean v8_10) {
            v8_10.toString();
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final boolean P()
    {
        return this.isFocusable();
    }

    public final boolean Q()
    {
        return this.isFocused();
    }

    public String Q0()
    {
        try {
            String v1_0 = this.getText();
        } catch (String v1_1) {
            v1_1.toString();
            return "";
        }
        if (v1_0 != null) {
            String v1_2 = v1_0.toString();
            if (v1_2 != null) {
                return v1_2;
            }
        }
        return "";
    }

    public String R()
    {
        return this.getViewIdResourceName();
    }

    public final boolean R0()
    {
        return this.isVisibleToUser();
    }

    public final int S()
    {
        return this.a;
    }

    public final boolean T()
    {
        if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
            return this.performAction(32);
        } else {
            this.k0();
            return 1;
        }
    }

    public final boolean U()
    {
        return this.isLongClickable();
    }

    public final void V()
    {
        if (com.yunke.common.net.PrivateDomainAddress.a.s()) {
            if (!com.yunke.util.InjectSdkHelper.l()) {
                com.yunke.rpa.api.By.a.f();
                return;
            } else {
                com.yunke.util.InjectSdkHelper.x("motoBack", 4, new com.yunke.rpa.uni.e());
                return;
            }
        }
        return;
    }

    public final void X(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "string");
        if (com.yunke.common.net.PrivateDomainAddress.a.s()) {
            if (!com.yunke.util.InjectSdkHelper.l()) {
                com.yunke.util.j.d("---motoClearInputTextAt---当前无权限");
                return;
            } else {
                String v1_2;
                String v1_1 = this.getInfo();
                if (!(v1_1 instanceof android.view.accessibility.AccessibilityNodeInfo)) {
                    v1_2 = 0;
                } else {
                    v1_2 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1);
                }
                if (v1_2 != null) {
                    com.yunke.util.InjectSdkHelper.b("motoClearInputTextAt", p4, new com.yunke.rpa.uni.h());
                    com.yunke.util.j.c("motoInputTextAt", "执行输入设置");
                    return;
                } else {
                    com.yunke.util.j.c("motoInputTextAt", "节点信息为空，无法执行手势点击");
                    return;
                }
            }
        }
        return;
    }

    public final void Z(boolean p8)
    {
        try {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                com.yunke.util.j.c("motoClick", "未启用注入模式(isWorkInject=false)，motoClick 静默返回");
                return;
            } else {
                if (!com.yunke.util.InjectSdkHelper.l()) {
                    com.yunke.util.j.d("---点击错误---当前无权限");
                    return;
                } else {
                    int v0_2;
                    int v0_1 = this.getInfo();
                    if (!(v0_1 instanceof android.view.accessibility.AccessibilityNodeInfo)) {
                        v0_2 = 0;
                    } else {
                        v0_2 = ((android.view.accessibility.AccessibilityNodeInfo) v0_1);
                    }
                    if (v0_2 != 0) {
                        int v0_5;
                        android.graphics.Rect v3_1 = new android.graphics.Rect();
                        v0_2.getBoundsInScreen(v3_1);
                        if (p8 == 0) {
                            int v0_4 = v3_1.top;
                            v0_5 = (v0_4 + ((v3_1.bottom - v0_4) / 5));
                        } else {
                            v0_5 = v3_1.centerY();
                        }
                        int v4_3 = v3_1.centerX();
                        StringBuilder v5_1 = new StringBuilder();
                        v5_1.append("执行微信注入点击 isCenter=");
                        v5_1.append(p8);
                        v5_1.append(", x=");
                        v5_1.append(v4_3);
                        v5_1.append(", y=");
                        v5_1.append(v0_5);
                        v5_1.append(", bounds=");
                        v5_1.append(v3_1);
                        com.yunke.util.j.c("motoClick", v5_1.toString());
                        com.yunke.util.InjectSdkHelper.c("injectClick", v3_1.centerX(), v0_5, new com.yunke.rpa.uni.b());
                        return;
                    } else {
                        com.yunke.util.j.c("injectClick", "节点信息为空，无法执行手势点击");
                        return;
                    }
                }
            }
        } catch (int v8_9) {
            int v8_10 = v8_9.getMessage();
            int v0_7 = new StringBuilder();
            v0_7.append("---点击错误---");
            v0_7.append(v8_10);
            com.yunke.util.j.d(v0_7.toString());
            return;
        }
    }

    public final void c0(int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        if (com.yunke.common.net.PrivateDomainAddress.a.s()) {
            if (!com.yunke.util.InjectSdkHelper.l()) {
                com.yunke.util.j.d("---motoDeleteAndInputText---当前无权限");
                return;
            } else {
                com.yunke.util.InjectSdkHelper.e("motoDeleteAndInputText", p3, p4, new com.yunke.rpa.uni.d());
                return;
            }
        }
        return;
    }

    public final void e0(int p4)
    {
        if (com.yunke.common.net.PrivateDomainAddress.a.s()) {
            if (!com.yunke.util.InjectSdkHelper.l()) {
                com.yunke.util.j.d("---motoDeleteText---当前无权限");
                return;
            } else {
                com.yunke.util.InjectSdkHelper.f("motoDeleteText", p4, new com.yunke.rpa.uni.f());
                return;
            }
        }
        return;
    }

    public java.util.List findAccessibilityNodeInfosByText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        if (p2.length() != 0) {
            java.util.List v2_4 = super.findAccessibilityNodeInfosByText(p2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "{\n            if (text.i…fosByText(text)\n        }");
            return v2_4;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final void g0()
    {
        if (com.yunke.common.net.PrivateDomainAddress.a.s()) {
            if (!com.yunke.util.InjectSdkHelper.l()) {
                com.yunke.util.j.d("---点击错误---当前无权限");
                return;
            } else {
                String v0_2;
                String v0_1 = this.getInfo();
                if (!(v0_1 instanceof android.view.accessibility.AccessibilityNodeInfo)) {
                    v0_2 = 0;
                } else {
                    v0_2 = ((android.view.accessibility.AccessibilityNodeInfo) v0_1);
                }
                if (v0_2 != null) {
                    com.yunke.rpa.uni.a v1_2 = new android.graphics.Rect();
                    v0_2.getBoundsInScreen(v1_2);
                    int v3_0 = v1_2.top;
                    com.yunke.util.InjectSdkHelper.g("motoClick", v1_2.centerX(), (v3_0 + ((v1_2.bottom - v3_0) / 2)), new com.yunke.rpa.uni.a());
                    return;
                } else {
                    com.yunke.util.j.c("motoDoubleClickClick", "节点信息为空，无法执行手势点击");
                    return;
                }
            }
        }
        return;
    }

    public int getChildCount()
    {
        int v0_5;
        int v0_0 = this.getInfo();
        if (!(v0_0 instanceof android.view.accessibility.AccessibilityNodeInfo)) {
            v0_5 = 0;
        } else {
            v0_5 = ((android.view.accessibility.AccessibilityNodeInfo) v0_0);
        }
        if (v0_5 != 0) {
            com.yunke.rpa.accessibilty.SyntheticNodeRegistry v1_1 = com.yunke.rpa.accessibilty.SyntheticNodeRegistry.a;
            if (v1_1.c(v0_5)) {
                int v0_2 = v1_1.a(v0_5);
                if (v0_2 == 0) {
                    return 0;
                } else {
                    return v0_2.size();
                }
            }
        }
        return super.getChildCount();
    }

    public CharSequence getText()
    {
        if (!this.isPassword()) {
            return super.getText();
        } else {
            return "";
        }
    }

    public final void i0(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "string");
        if (com.yunke.common.net.PrivateDomainAddress.a.s()) {
            if (!com.yunke.util.InjectSdkHelper.l()) {
                com.yunke.util.j.d("---motoInputTextAt---当前无权限");
                return;
            } else {
                int v1_2;
                int v1_1 = this.getInfo();
                if (!(v1_1 instanceof android.view.accessibility.AccessibilityNodeInfo)) {
                    v1_2 = 0;
                } else {
                    v1_2 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1);
                }
                if (v1_2 != 0) {
                    int v2_2 = new android.graphics.Rect();
                    v1_2.getBoundsInScreen(v2_2);
                    com.yunke.util.InjectSdkHelper.o("motoInputTextAt", v2_2.centerX(), v2_2.centerY(), p5, new com.yunke.rpa.uni.i());
                    return;
                } else {
                    com.yunke.util.j.c("motoInputTextAt", "节点信息为空，无法执行手势点击");
                    return;
                }
            }
        }
        return;
    }

    public final boolean j()
    {
        return this.isAccessibilityFocused();
    }

    public boolean k(String p9, android.content.Context p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "context");
        if (p9.length() != 0) {
            int v10_2;
            int v10_1 = p10.getSystemService("clipboard");
            if (!(v10_1 instanceof android.content.ClipboardManager)) {
                v10_2 = 0;
            } else {
                v10_2 = ((android.content.ClipboardManager) v10_1);
            }
            if (v10_2 != 0) {
                int v0_2 = p9.length();
                int v3 = 0;
                int v4_0 = 1;
                while (v3 < v0_2) {
                    v10_2.setPrimaryClip(android.content.ClipData.newPlainText("label", String.valueOf(p9.charAt(v3))));
                    if ((v4_0 == 0) || (!this.performAction(32768))) {
                        v4_0 = 0;
                    } else {
                        v4_0 = 1;
                    }
                    if (v4_0 != 0) {
                        com.yunke.rpa.api.By.a.P0(50);
                        v3++;
                    } else {
                        return 0;
                    }
                }
                return v4_0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void k0()
    {
        if (com.yunke.common.net.PrivateDomainAddress.a.s()) {
            if (!com.yunke.util.InjectSdkHelper.l()) {
                com.yunke.util.j.d("---injectLongClick---当前无权限");
                return;
            } else {
                int v1_2;
                int v1_1 = this.getInfo();
                if (!(v1_1 instanceof android.view.accessibility.AccessibilityNodeInfo)) {
                    v1_2 = 0;
                } else {
                    v1_2 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1);
                }
                if (v1_2 != 0) {
                    com.yunke.rpa.uni.g v2_2 = new android.graphics.Rect();
                    v1_2.getBoundsInScreen(v2_2);
                    int v3_0 = v2_2.top;
                    com.yunke.util.InjectSdkHelper.t("injectLongClick", v2_2.centerX(), (v3_0 + ((v2_2.bottom - v3_0) / 5)), new com.yunke.rpa.uni.g());
                    return;
                } else {
                    com.yunke.util.j.c("injectLongClick", "节点信息为空，无法执行手势点击");
                    return;
                }
            }
        }
        return;
    }

    public android.graphics.Rect l()
    {
        try {
            return com.yunke.rpa.uni.util.AccessibilityNodeInfoHelper.a.b(this);
        } catch (android.graphics.Rect v0_2) {
            v0_2.toString();
            return new android.graphics.Rect();
        }
    }

    public final boolean m()
    {
        return this.isCheckable();
    }

    public final void m0(int p11, int p12, int p13, int p14, long p15)
    {
        if (com.yunke.common.net.PrivateDomainAddress.a.s()) {
            if (!com.yunke.util.InjectSdkHelper.l()) {
                com.yunke.util.j.c("motoSwipe", "---无权限---");
                return;
            } else {
                com.yunke.util.InjectSdkHelper.B("motoClick", p11, p12, p13, p14, p15, new com.yunke.rpa.uni.c());
                return;
            }
        }
        return;
    }

    public final boolean n()
    {
        return this.isChecked();
    }

    public final com.yunke.rpa.uni.UiObject o(int p5)
    {
        try {
            android.view.accessibility.AccessibilityNodeInfo v1_6;
            android.view.accessibility.AccessibilityNodeInfo v1_2 = this.getInfo();
        } catch (IllegalStateException) {
            return 0;
        }
        if (!(v1_2 instanceof android.view.accessibility.AccessibilityNodeInfo)) {
            v1_6 = 0;
        } else {
            v1_6 = ((android.view.accessibility.AccessibilityNodeInfo) v1_2);
        }
        if (v1_6 != null) {
            com.yunke.rpa.uni.UiObject v2_5 = com.yunke.rpa.accessibilty.SyntheticNodeRegistry.a;
            if (v2_5.c(v1_6)) {
                android.view.accessibility.AccessibilityNodeInfo v1_3 = v2_5.a(v1_6);
                if (v1_3 == null) {
                    v1_3 = kotlin.collections.CollectionsKt.emptyList();
                }
                android.view.accessibility.AccessibilityNodeInfo v1_5 = ((android.view.accessibility.AccessibilityNodeInfo) kotlin.collections.CollectionsKt.getOrNull(v1_3, p5));
                if (v1_5 != null) {
                    return new com.yunke.rpa.uni.UiObject(v1_5, (this.b + 1), p5);
                } else {
                    return 0;
                }
            }
        }
        android.view.accessibility.AccessibilityNodeInfo v1_0 = super.getChild(p5);
        if (v1_0 != null) {
            android.view.accessibility.AccessibilityNodeInfo v1_1 = v1_0.unwrap();
            if (v1_1 != null) {
                return new com.yunke.rpa.uni.UiObject(v1_1, (this.b + 1), p5);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public int p()
    {
        return this.getChildCount();
    }

    public final void p0()
    {
        if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
            this.x();
            return;
        } else {
            if (com.yunke.util.NotificationPopupHandlingState.c()) {
                com.yunke.rpa.api.By.a.P0(2000);
            }
            this.Z(1);
            return;
        }
    }

    public boolean performAction(int p1)
    {
        try {
            return super.performAction(p1);
        } catch (IllegalStateException) {
            return 0;
        }
    }

    public boolean performAction(int p1, android.os.Bundle p2)
    {
        try {
            return super.performAction(p1, p2);
        } catch (IllegalStateException) {
            return 0;
        }
    }

    public final java.util.ArrayList q()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList(this.getChildCount());
        int v1_1 = this.getChildCount();
        int v2 = 0;
        while (v2 < v1_1) {
            v0_1.add(this.o(v2));
            v2++;
        }
        return v0_1;
    }

    public final void q0()
    {
        com.yunke.rpa.uni.UiObject.s0(this, 1, 0, 2, 0);
        return;
    }

    public String r()
    {
        try {
            Exception v1_0 = this.getClassName();
        } catch (Exception v1_1) {
            v1_1.toString();
            return 0;
        }
        if (v1_0 == null) {
            return 0;
        } else {
            return v1_0.toString();
        }
    }

    public final void r0(boolean p3, boolean p4)
    {
        int v0_1 = new StringBuilder();
        v0_1.append("isWx");
        v0_1.append(p3);
        v0_1.append("---isQW");
        v0_1.append(p4);
        com.yunke.util.j.c("执行操作", v0_1.toString());
        if ((p3 != 0) && (p4 == 0)) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                this.x();
                return;
            } else {
                if (com.yunke.util.NotificationPopupHandlingState.c()) {
                    com.yunke.rpa.api.By.a.P0(2000);
                }
                com.yunke.rpa.uni.UiObject.a0(this, 0, 1, 0);
                return;
            }
        } else {
            this.x();
            return;
        }
    }

    public void recycle()
    {
        try {
            super.recycle();
        } catch (Exception) {
        }
        return;
    }

    public final boolean s()
    {
        try {
            return com.yunke.rpa.uni.UiObject.u(this, 1, 0, 2, 0);
        } catch (Exception v0_2) {
            v0_2.toString();
            return 0;
        }
    }

    public final boolean t(boolean p3, boolean p4)
    {
        int v0_1 = new StringBuilder();
        v0_1.append("isWx");
        v0_1.append(p3);
        v0_1.append("---isQW");
        v0_1.append(p4);
        com.yunke.util.j.c("执行操作", v0_1.toString());
        if ((p3) && (p4 == 0)) {
            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                return this.performAction(16);
            } else {
                com.yunke.rpa.uni.UiObject.a0(this, 0, 1, 0);
                return 1;
            }
        } else {
            return this.performAction(16);
        }
    }

    public final String t0()
    {
        try {
            Exception v1_0 = this.getPackageName();
        } catch (Exception v1_1) {
            v1_1.toString();
            return 0;
        }
        if (v1_0 == null) {
            return 0;
        } else {
            return v1_0.toString();
        }
    }

    public com.yunke.rpa.uni.UiObject u0()
    {
        try {
            int v1_5;
            int v1_2 = this.getInfo();
        } catch (IllegalStateException) {
            return 0;
        }
        if (!(v1_2 instanceof android.view.accessibility.AccessibilityNodeInfo)) {
            v1_5 = 0;
        } else {
            v1_5 = ((android.view.accessibility.AccessibilityNodeInfo) v1_2);
        }
        if (v1_5 != 0) {
            com.yunke.rpa.uni.UiObject v3_5 = com.yunke.rpa.accessibilty.SyntheticNodeRegistry.a;
            if (v3_5.c(v1_5)) {
                int v1_4 = v3_5.d(v1_5);
                if (v1_4 != 0) {
                    return new com.yunke.rpa.uni.UiObject(v1_4, (this.b - 1), -1);
                } else {
                    return 0;
                }
            }
        }
        int v1_0 = super.getParent();
        if (v1_0 != 0) {
            int v1_3;
            int v1_1 = v1_0.getInfo();
            if (!(v1_1 instanceof android.view.accessibility.AccessibilityNodeInfo)) {
                v1_3 = 0;
            } else {
                v1_3 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1);
            }
            if (v1_3 != 0) {
                return new com.yunke.rpa.uni.UiObject(v1_3, (this.b - 1), -1);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final Object v(boolean p6, boolean p7, kotlin.coroutines.Continuation p8)
    {
        String v7_2;
        if (!(p8 instanceof com.yunke.rpa.uni.UiObject$a)) {
            v7_2 = new com.yunke.rpa.uni.UiObject$a(this, p8);
        } else {
            v7_2 = ((com.yunke.rpa.uni.UiObject$a) p8);
            Object v0_2 = ((com.yunke.rpa.uni.UiObject$a) p8).d;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.uni.UiObject$a) p8).d = (v0_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v6_6;
        Object v8_1 = v7_2.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = v7_2.d;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if ((p6 == null) || (!com.yunke.common.net.PrivateDomainAddress.a.s())) {
                this.x();
                return kotlin.Unit.INSTANCE;
            } else {
                if (com.yunke.util.NotificationPopupHandlingState.c()) {
                    v7_2.a = this;
                    v7_2.d = 1;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v7_2) == v0_1) {
                        return v0_1;
                    }
                }
                v6_6 = this;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v6_6 = ((com.yunke.rpa.uni.UiObject) v7_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        v6_6.Z(1);
        return kotlin.Unit.INSTANCE;
    }

    public final boolean v0()
    {
        return this.isPassword();
    }

    public final boolean w0()
    {
        try {
            this.performAction(1);
            return this.performAction(32768);
        } catch (int v0_3) {
            v0_3.toString();
            return 0;
        }
    }

    public final boolean y()
    {
        return this.isClickable();
    }

    public final Object z(boolean p2, boolean p3, kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v2_1 = this.A(p2, 0, p3, p4);
        if (v2_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v2_1;
        }
    }

    public final boolean z0()
    {
        try {
            return com.yunke.rpa.uni.UiObject.B0(this, 1, 0, 2, 0);
        } catch (Exception v0_2) {
            v0_2.toString();
            return 0;
        }
    }
}
