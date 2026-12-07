package com.yunke.rpa.util;
public final class By {
    public static final com.yunke.rpa.util.By a;
    public static final kotlin.c b;

    static By()
    {
        com.yunke.rpa.util.By.a = new com.yunke.rpa.util.By();
        com.yunke.rpa.util.By.b = kotlin.d.a(com.yunke.rpa.util.By$isMoto$2.INSTANCE);
        return;
    }

    private By()
    {
        return;
    }

    public static synthetic com.yunke.rpa.model.UiObject k(com.yunke.rpa.util.By p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 5;
        }
        return p0.i(p1, p2);
    }

    public static synthetic com.yunke.rpa.model.UiObject l(com.yunke.rpa.util.By p0, String p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 5;
        }
        return p0.j(p1, p2, p3);
    }

    public static synthetic void w(com.yunke.rpa.util.By p0, long p1, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 500;
        }
        p0.v(p1);
        return;
    }

    public final com.yunke.rpa.util.BySelector A(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "text");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.K(p1);
    }

    public final com.yunke.rpa.util.BySelector a(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "algorithm");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.a(p1);
    }

    public final boolean b()
    {
        boolean v1_4;
        boolean v1_3 = n3.d.c().b();
        if (!v1_3) {
            v1_4 = 0;
        } else {
            v1_4 = v1_3.c();
        }
        if (v1_4) {
            return v1_4.performGlobalAction(1);
        } else {
            return 0;
        }
    }

    public final com.yunke.rpa.util.BySelector c(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "clazz");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.g(p1);
    }

    public final boolean d(android.view.accessibility.AccessibilityNodeInfo p10)
    {
        if (p10 != null) {
            timber.log.Timber$a v0_0;
            timber.log.Timber$a v0_4 = n3.d.c().b();
            if (v0_4 == null) {
                v0_0 = 0;
            } else {
                v0_0 = v0_4.c();
            }
            if (v0_0 != null) {
                try {
                    float v2_1 = new android.graphics.Rect();
                    p10.getBoundsInScreen(v2_1);
                } catch (timber.log.Timber$a v0_1) {
                    float v2_2 = new Object[0];
                    timber.log.Timber.a.t(v0_1, "clickGesture", v2_2);
                    return 0;
                }
                if ((v2_1.centerX() <= 0) || (v2_1.centerY() <= 0)) {
                    return 0;
                } else {
                    android.accessibilityservice.GestureDescription v10_5 = new android.accessibilityservice.GestureDescription$Builder();
                    android.graphics.Path v4_1 = new android.graphics.Path();
                    v4_1.moveTo(((float) v2_1.centerX()), ((float) v2_1.centerY()));
                    v10_5.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v4_1, 80, 200));
                    return v0_0.dispatchGesture(v10_5.build(), 0, 0);
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void e(float p9, float p10)
    {
        int v8_2;
        int v8_1 = n3.d.c().b();
        if (v8_1 == 0) {
            v8_2 = 0;
        } else {
            v8_2 = v8_1.c();
        }
        if (v8_2 != 0) {
            android.accessibilityservice.GestureDescription$Builder v1_1 = new android.accessibilityservice.GestureDescription$Builder();
            android.graphics.Path v3_1 = new android.graphics.Path();
            v3_1.moveTo(p9, p10);
            v1_1.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v3_1, 0, 100));
            v8_2.dispatchGesture(v1_1.build(), 0, 0);
            return;
        } else {
            return;
        }
    }

    public final com.yunke.rpa.util.BySelector f(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "desc");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.i(p1);
    }

    public final com.yunke.rpa.util.BySelector g(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "desc");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.j(p1);
    }

    public final com.yunke.rpa.util.BySelector h(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "desc");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.m(p1);
    }

    public final com.yunke.rpa.model.UiObject i(String p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "text");
        int v1 = 0;
        com.yunke.rpa.model.UiObject v2_0 = 0;
        while (v1 < p15) {
            long v3_8;
            Thread.sleep(1000);
            long v3_7 = n3.d.c().b();
            if (v3_7 == 0) {
                v3_8 = 0;
            } else {
                v3_8 = v3_7.f();
            }
            if ((v3_8 != 0) && (!v3_8.isEmpty())) {
                long v3_9 = v3_8.iterator();
                while (v3_9.hasNext()) {
                    java.util.ArrayList v4_3 = ((android.view.accessibility.AccessibilityNodeInfo) v3_9.next());
                    if (v4_3 != null) {
                        java.util.ArrayList v4_4 = com.yunke.rpa.search.SearchAlgorithm$a.a(com.yunke.rpa.search.a.a, com.yunke.rpa.model.UiObject.Companion.createRoot(v4_3), new com.yunke.rpa.util.By$a(p14), 1, 0, 8, 0);
                        if (!v4_4.isEmpty()) {
                            v2_0 = ((com.yunke.rpa.model.UiObject) v4_4.get(0));
                            break;
                        }
                    }
                }
            }
            if (v2_0 == null) {
                Thread.sleep(500);
                v1++;
            } else {
                return v2_0;
            }
        }
        String v15_3 = new StringBuilder();
        v15_3.append("findNode--------- uiNode=");
        v15_3.append(0);
        v15_3.append(" class=");
        v15_3.append(0);
        v15_3.append(" text=");
        v15_3.append(0);
        v15_3.append(" desc=");
        v15_3.append(0);
        v15_3.append(" click=");
        v15_3.append(0);
        v15_3.append(" findCount=");
        v15_3.append(v1);
        v15_3.append(" ");
        Object[] v13_2 = new Object[0];
        timber.log.Timber.a.a(v15_3.toString(), v13_2);
        return v2_0;
    }

    public final com.yunke.rpa.model.UiObject j(String p18, String p19, int p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "className");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "text");
        int v5 = 0;
        com.yunke.rpa.model.UiObject v6_0 = 0;
        while (v5 < p20) {
            long v7_3;
            Thread.sleep(2000);
            long v7_2 = n3.d.c().b();
            if (v7_2 == 0) {
                v7_3 = 0;
            } else {
                v7_3 = v7_2.f();
            }
            if ((v7_3 != 0) && (!v7_3.isEmpty())) {
                long v7_4 = v7_3.iterator();
                while (v7_4.hasNext()) {
                    java.util.ArrayList v8_3 = ((android.view.accessibility.AccessibilityNodeInfo) v7_4.next());
                    if (v8_3 != null) {
                        java.util.ArrayList v8_4 = com.yunke.rpa.search.SearchAlgorithm$a.a(com.yunke.rpa.search.a.a, com.yunke.rpa.model.UiObject.Companion.createRoot(v8_3), new com.yunke.rpa.util.By$b(p18, p19), 1, 0, 8, 0);
                        if (!v8_4.isEmpty()) {
                            v6_0 = ((com.yunke.rpa.model.UiObject) v8_4.get(0));
                            break;
                        }
                    }
                }
            }
            if (v6_0 == null) {
                Thread.sleep(500);
                v5++;
            } else {
                return v6_0;
            }
        }
        String v1_2 = new StringBuilder();
        v1_2.append("findNode--------- uiNode=");
        v1_2.append(0);
        v1_2.append(" class=");
        v1_2.append(0);
        v1_2.append(" text=");
        v1_2.append(0);
        v1_2.append(" desc=");
        v1_2.append(0);
        v1_2.append(" click=");
        v1_2.append(0);
        v1_2.append(" findCount=");
        v1_2.append(v5);
        v1_2.append(" ");
        Object[] v2_1 = new Object[0];
        timber.log.Timber.a.a(v1_2.toString(), v2_1);
        return v6_0;
    }

    public final varargs boolean m(long p7, long p9, int[][] p11)
    {
        return this.n(new android.accessibilityservice.GestureDescription$StrokeDescription[] {new android.accessibilityservice.GestureDescription$StrokeDescription(this.t(p11), p7, p9)}));
    }

    public final varargs boolean n(android.accessibilityservice.GestureDescription$StrokeDescription[] p7)
    {
        boolean v6_4;
        boolean v6_3 = n3.d.c().b();
        if (!v6_3) {
            v6_4 = 0;
        } else {
            v6_4 = v6_3.c();
        }
        int v1 = 0;
        if (v6_4) {
            kotlin.jvm.internal.Ref$BooleanRef v2_1 = new kotlin.jvm.internal.Ref$BooleanRef();
            android.accessibilityservice.GestureDescription$Builder v3_1 = new android.accessibilityservice.GestureDescription$Builder();
            int v4 = p7.length;
            while (v1 < v4) {
                v3_1.addStroke(p7[v1]);
                v1++;
            }
            kotlinx.coroutines.g.d(0, new com.yunke.rpa.util.By$gestures$1(v2_1, v6_4, v3_1, 0), 1, 0);
            return v2_1.element;
        } else {
            return 0;
        }
    }

    public final com.yunke.rpa.util.BySelector o(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.y(p1);
    }

    public final com.yunke.rpa.util.BySelector p(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.A(p1);
    }

    public final com.yunke.rpa.util.BySelector q(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.B(p1);
    }

    public final boolean r()
    {
        return ((Boolean) com.yunke.rpa.util.By.b.getValue()).booleanValue();
    }

    public final com.yunke.rpa.util.BySelector s(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "packageName");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.D(p1);
    }

    public final android.graphics.Path t(int[][] p5)
    {
        this = new android.graphics.Path;
        this();
        float v1_0 = p5[0];
        this.moveTo(((float) v1_0[0]), ((float) v1_0[1]));
        float v5_1 = p5[1];
        this.lineTo(((float) v5_1[0]), ((float) v5_1[1]));
        return this;
    }

    public final boolean u(int p7, int p8, int p9, int p10, long p11)
    {
        return this.m(0, p11, new int[][] {new int[] {p7, p8}), new int[] {p9, p10})}));
    }

    public final void v(long p2)
    {
        try {
            Thread.sleep(p2);
            return;
        } catch (InterruptedException v1) {
            String v3_2 = new StringBuilder();
            v3_2.append("sleep ");
            v3_2.append(this);
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.t(this, v3_2.toString(), v0_1);
            return;
        }
    }

    public final com.yunke.rpa.util.BySelector x(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "text");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.F(p1);
    }

    public final com.yunke.rpa.util.BySelector y(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "text");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.G(p1);
    }

    public final com.yunke.rpa.util.BySelector z(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "text");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.H(p1);
    }
}
