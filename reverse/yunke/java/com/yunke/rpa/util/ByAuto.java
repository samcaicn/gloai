package com.yunke.rpa.util;
public final class ByAuto {
    public static final com.yunke.rpa.util.ByAuto a;
    public static final kotlin.c b;

    static ByAuto()
    {
        com.yunke.rpa.util.ByAuto.a = new com.yunke.rpa.util.ByAuto();
        com.yunke.rpa.util.ByAuto.b = kotlin.d.a(com.yunke.rpa.util.ByAuto$isMoto$2.INSTANCE);
        return;
    }

    private ByAuto()
    {
        return;
    }

    public final boolean a()
    {
        return n3.d.c().b().c().performGlobalAction(1);
    }

    public final com.yunke.rpa.util.BySelector b(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "clazz");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.g(p1);
    }

    public final boolean c(android.view.accessibility.AccessibilityNodeInfo p9)
    {
        if (p9 != null) {
            int v0_3 = new android.graphics.Rect();
            p9.getBoundsInScreen(v0_3);
            if (!this.g()) {
                if ((v0_3.centerX() > 0) && (v0_3.centerY() > 0)) {
                    boolean v8_2 = new android.accessibilityservice.GestureDescription$Builder;
                    v8_2();
                    android.graphics.Path v3_1 = new android.graphics.Path();
                    v3_1.moveTo(((float) v0_3.centerX()), ((float) v0_3.centerY()));
                    v8_2.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v3_1, 80, 200));
                    return n3.d.c().b().c().dispatchGesture(v8_2.build(), 0, 0);
                }
            } else {
                return com.yunke.rpa.util.c.a.o(v0_3.centerX(), v0_3.centerY());
            }
        }
        return 0;
    }

    public final void d(float p7, float p8)
    {
        if (!this.g()) {
            android.accessibilityservice.GestureDescription v6_4 = new android.accessibilityservice.GestureDescription$Builder;
            v6_4();
            android.graphics.Path v1_1 = new android.graphics.Path();
            v1_1.moveTo(p7, p8);
            v6_4.addStroke(new android.accessibilityservice.GestureDescription$StrokeDescription(v1_1, 0, 100));
            n3.d.c().b().c().dispatchGesture(v6_4.build(), 0, 0);
            return;
        } else {
            com.yunke.rpa.util.c.a.k(p7, p8);
            return;
        }
    }

    public final com.yunke.rpa.util.BySelector e(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "desc");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.i(p1);
    }

    public final com.yunke.rpa.util.BySelector f(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.y(p1);
    }

    public final boolean g()
    {
        return ((Boolean) com.yunke.rpa.util.ByAuto.b.getValue()).booleanValue();
    }

    public final void h(long p2)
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

    public final com.yunke.rpa.util.BySelector i(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "text");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.F(p1);
    }

    public final com.yunke.rpa.util.BySelector j(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "text");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.G(p1);
    }

    public final com.yunke.rpa.util.BySelector k(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "text");
        com.yunke.rpa.util.BySelector v0_1 = new com.yunke.rpa.util.BySelector;
        v0_1();
        return v0_1.K(p1);
    }
}
