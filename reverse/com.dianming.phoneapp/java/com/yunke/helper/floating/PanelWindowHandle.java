package com.yunke.helper.floating;
public final class PanelWindowHandle {
    private static final com.yunke.helper.floating.PanelWindowHandle$a k = None;
    public static final int l = 0;
    public static final long m = 200;
    private com.petterp.floatingx.system.container.FxWindowContainer a;
    private androidx.compose.ui.platform.ComposeView b;
    private com.petterp.floatingx.core.FxControl c;
    private boolean d;
    private final android.os.Handler e;
    private volatile java.util.List f;
    private volatile Float g;
    private volatile boolean h;
    private final Runnable i;
    private final android.view.ViewTreeObserver$OnWindowFocusChangeListener j;

    static PanelWindowHandle()
    {
        com.yunke.helper.floating.PanelWindowHandle.k = new com.yunke.helper.floating.PanelWindowHandle$a(0);
        com.yunke.helper.floating.PanelWindowHandle.l = 8;
        return;
    }

    public PanelWindowHandle()
    {
        this.e = new android.os.Handler(android.os.Looper.getMainLooper());
        this.i = new com.yunke.helper.floating.b(this);
        this.j = new com.yunke.helper.floating.c(this);
        return;
    }

    private static final void C(com.yunke.helper.floating.PanelWindowHandle p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        int v0_2 = p2.b;
        if (v0_2 != 0) {
            if ((!p3) || (!p2.d)) {
                if ((!p3) && (p2.d)) {
                    p2.g();
                }
            } else {
                v0_2.requestFocus();
                boolean v3_1 = v0_2.findFocus();
                if (v3_1) {
                    int v0_1 = v0_2.getContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "view.context");
                    android.view.inputmethod.InputMethodManager v2_1 = p2.m(v0_1);
                    if (v2_1 != null) {
                        v2_1.showSoftInput(v3_1, 0);
                        return;
                    }
                }
            }
        }
        return;
    }

    public static synthetic void a(com.yunke.helper.floating.PanelWindowHandle p0)
    {
        com.yunke.helper.floating.PanelWindowHandle.r(p0);
        return;
    }

    public static synthetic void b(com.yunke.helper.floating.PanelWindowHandle p0, boolean p1)
    {
        com.yunke.helper.floating.PanelWindowHandle.C(p0, p1);
        return;
    }

    public static final synthetic boolean c(com.yunke.helper.floating.PanelWindowHandle p0)
    {
        return p0.d;
    }

    private final void d(boolean p2)
    {
        if (!p2) {
            com.petterp.floatingx.system.container.FxWindowContainer v0_0 = this.b;
            if (v0_0 != null) {
                v0_0.clearFocus();
            }
        }
        com.petterp.floatingx.system.container.FxWindowContainer v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.setWindowFocusable(p2);
        }
        return;
    }

    private final android.view.inputmethod.InputMethodManager m(android.content.Context p2)
    {
        int v2_1 = p2.getSystemService("input_method");
        if (!(v2_1 instanceof android.view.inputmethod.InputMethodManager)) {
            return 0;
        } else {
            return ((android.view.inputmethod.InputMethodManager) v2_1);
        }
    }

    public static synthetic void p(com.yunke.helper.floating.PanelWindowHandle p1, Float p2, Float p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        p1.o(p2, p3, p4);
        return;
    }

    private static final void r(com.yunke.helper.floating.PanelWindowHandle p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (!p1.d) {
            p1.d(0);
        }
        return;
    }

    public final void A(boolean p4)
    {
        this.d = p4;
        this.e.removeCallbacks(this.i);
        if (p4 == null) {
            this.e.postDelayed(this.i, 200);
            return;
        } else {
            this.d(1);
            return;
        }
    }

    public final void B(Integer p3)
    {
        kotlin.Result$Companion v0 = this.a;
        if (v0 != null) {
            Object v3_6;
            if (p3 == null) {
                v3_6 = -2;
            } else {
                v3_6 = p3.intValue();
            }
            if (v0.getWindowParams().width != v3_6) {
                v0.getWindowParams().width = v3_6;
                if (v0.l()) {
                    Object v3_3 = v0.getContext().getSystemService("window");
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3, "null cannot be cast to non-null type android.view.WindowManager");
                    try {
                        ((android.view.WindowManager) v3_3).updateViewLayout(v0, v0.getWindowParams());
                        Object v3_7 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } catch (Object v3_8) {
                        v3_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_8));
                    }
                    kotlin.Result.exceptionOrNull-impl(v3_7);
                }
            }
        }
        return;
    }

    public final void e(com.petterp.floatingx.system.container.FxWindowContainer p2, androidx.compose.ui.platform.ComposeView p3, com.petterp.floatingx.core.FxControl p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "container");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "composeView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "control");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        p2.getViewTreeObserver().addOnWindowFocusChangeListener(this.j);
        p2.setOnOutsideTouch(new com.yunke.helper.floating.PanelWindowHandle$b(this));
        p2.setOnImeBack(new com.yunke.helper.floating.PanelWindowHandle$c(this));
        return;
    }

    public final boolean f(float p5, float p6, float p7, float p8)
    {
        java.util.Iterator v0_0 = this.f;
        if (v0_0 != null) {
            java.util.Iterator v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                com.yunke.helper.floating.PanelWindowHandle$DragScrollExclusion v2_0 = v0_1.next();
                if (((com.yunke.helper.floating.PanelWindowHandle$DragScrollExclusion) v2_0).b().contains(p5, p6)) {
                }
                com.yunke.helper.floating.PanelWindowHandle$DragScrollExclusion v2_1 = ((com.yunke.helper.floating.PanelWindowHandle$DragScrollExclusion) v2_0);
                if (v2_1 != null) {
                    return (((Boolean) v2_1.a().invoke(Float.valueOf(p7), Float.valueOf(p8))).booleanValue() ^ 1);
                } else {
                    return 1;
                }
            }
            v2_0 = 0;
        } else {
            return 1;
        }
    }

    public final void g()
    {
        this.e.removeCallbacks(this.i);
        this.d = 0;
        this.d(0);
        android.os.IBinder v1_2 = this.b;
        if (v1_2 != null) {
            android.view.inputmethod.InputMethodManager v2_1 = v1_2.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "it.context");
            android.view.inputmethod.InputMethodManager v2_0 = this.m(v2_1);
            if (v2_0 != null) {
                v2_0.hideSoftInputFromWindow(v1_2.getWindowToken(), 0);
            }
        }
        return;
    }

    public final androidx.compose.ui.platform.ComposeView h()
    {
        return this.b;
    }

    public final com.petterp.floatingx.system.container.FxWindowContainer i()
    {
        return this.a;
    }

    public final com.petterp.floatingx.core.FxControl j()
    {
        return this.c;
    }

    public final Float k()
    {
        return this.g;
    }

    public final boolean l()
    {
        return this.h;
    }

    public final boolean n(float p4, float p5)
    {
        java.util.Iterator v0_0 = this.f;
        if ((v0_0 != null) && (!v0_0.isEmpty())) {
            java.util.Iterator v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                if (((com.yunke.helper.floating.PanelWindowHandle$DragScrollExclusion) v0_1.next()).b().contains(p4, p5)) {
                    return 1;
                }
            }
        }
        return 0;
    }

    public final void o(Float p3, Float p4, boolean p5)
    {
        com.petterp.floatingx.core.FxControl v0 = this.c;
        if (v0 != null) {
            float v3_1;
            com.petterp.floatingx.core.layout.FxPoint v1 = v0.getPosition();
            if (p3 == 0) {
                v3_1 = v1.e();
            } else {
                v3_1 = p3.floatValue();
            }
            float v4_1;
            if (p4 == 0) {
                v4_1 = v1.f();
            } else {
                v4_1 = p4.floatValue();
            }
            v0.B(v3_1, v4_1, p5);
            return;
        } else {
            return;
        }
    }

    public final void q()
    {
        this.e.removeCallbacks(this.i);
        com.petterp.floatingx.system.container.FxWindowContainer v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.getViewTreeObserver().removeOnWindowFocusChangeListener(this.j);
            v0_1.setOnOutsideTouch(0);
            v0_1.setOnImeBack(0);
        }
        this.a = 0;
        this.b = 0;
        this.c = 0;
        return;
    }

    public final void s(androidx.compose.ui.platform.ComposeView p1)
    {
        this.b = p1;
        return;
    }

    public final void t(com.petterp.floatingx.system.container.FxWindowContainer p1)
    {
        this.a = p1;
        return;
    }

    public final void u(com.petterp.floatingx.core.FxControl p1)
    {
        this.c = p1;
        return;
    }

    public final void v(Float p1)
    {
        this.g = p1;
        return;
    }

    public final void w(boolean p1)
    {
        this.h = p1;
        return;
    }

    public final void x(java.util.List p3)
    {
        if ((p3 == 0) || (p3.isEmpty())) {
            p3 = 0;
        }
        this.f = p3;
        return;
    }

    public final void y(Float p1)
    {
        this.g = p1;
        return;
    }

    public final void z(boolean p1)
    {
        this.h = p1;
        return;
    }
}
