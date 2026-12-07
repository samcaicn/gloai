package com.yunke.rpa.util;
public final class b {
    public static final com.yunke.rpa.util.b a;

    static b()
    {
        com.yunke.rpa.util.b.a = new com.yunke.rpa.util.b();
        return;
    }

    private b()
    {
        return;
    }

    public final android.graphics.Rect a(androidx.core.view.accessibility.AccessibilityNodeInfoCompat p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "nodeInfo");
        android.graphics.Rect v0_1 = new android.graphics.Rect;
        v0_1();
        p1.getBoundsInScreen(v0_1);
        return v0_1;
    }
}
