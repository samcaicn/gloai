package com.yunke.rpa.uni.action;
public final class ActionGesture {
    private final kotlin.jvm.functions.Function0 a;

    public ActionGesture(kotlin.jvm.functions.Function0 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "serviceProvider");
        this.a = p2;
        return;
    }

    private final varargs void b(long p7, long p9, int[][] p11)
    {
        this.c(new android.accessibilityservice.GestureDescription$StrokeDescription[] {new android.accessibilityservice.GestureDescription$StrokeDescription(this.f(p11), p7, p9)}));
        return;
    }

    private final android.accessibilityservice.AccessibilityService d()
    {
        return ((android.accessibilityservice.AccessibilityService) this.a.invoke());
    }

    private final android.graphics.Path f(int[][] p8)
    {
        android.graphics.Path v0_1 = new android.graphics.Path();
        int v2_1 = p8[0];
        v0_1.moveTo(((float) v2_1[0]), ((float) v2_1[1]));
        int v2_0 = p8.length;
        int v3_0 = 1;
        while (v3_0 < v2_0) {
            float v5_0 = p8[v3_0];
            v0_1.lineTo(((float) v5_0[0]), ((float) v5_0[1]));
            v3_0++;
        }
        return v0_1;
    }

    private final void g(int p7, int p8, int p9)
    {
        this.b(0, ((long) p9), new int[][] {new int[] {p7, p8})}));
        return;
    }

    public final void a(int p2, int p3)
    {
        this.g(p2, p3, (android.view.ViewConfiguration.getTapTimeout() + 50));
        return;
    }

    public final varargs void c(android.accessibilityservice.GestureDescription$StrokeDescription[] p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "strokes");
        android.accessibilityservice.GestureDescription v0_3 = new android.accessibilityservice.GestureDescription$Builder();
        int v1_1 = p5.length;
        int v2 = 0;
        while (v2 < v1_1) {
            v0_3.addStroke(p5[v2]);
            v2++;
        }
        this.d().dispatchGesture(v0_3.build(), 0, 0);
        return;
    }

    public final void e(int p8, int p9)
    {
        this.b(0, ((long) (android.view.ViewConfiguration.getLongPressTimeout() + 200)), new int[][] {new int[] {p8, p9})}));
        return;
    }

    public final void h(int p7, int p8, int p9, int p10, long p11)
    {
        this.b(0, p11, new int[][] {new int[] {p7, p8}), new int[] {p9, p10})}));
        return;
    }
}
