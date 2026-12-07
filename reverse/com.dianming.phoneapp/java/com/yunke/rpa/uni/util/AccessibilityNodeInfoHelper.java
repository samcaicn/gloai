package com.yunke.rpa.uni.util;
public final class AccessibilityNodeInfoHelper {
    public static final com.yunke.rpa.uni.util.AccessibilityNodeInfoHelper a;

    static AccessibilityNodeInfoHelper()
    {
        com.yunke.rpa.uni.util.AccessibilityNodeInfoHelper.a = new com.yunke.rpa.uni.util.AccessibilityNodeInfoHelper();
        return;
    }

    private AccessibilityNodeInfoHelper()
    {
        return;
    }

    public final android.graphics.Rect a(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nodeInfo");
        android.graphics.Rect v0_2 = new android.graphics.Rect();
        p2.getBoundsInScreen(v0_2);
        return v0_2;
    }

    public final android.graphics.Rect b(androidx.core.view.accessibility.AccessibilityNodeInfoCompat p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nodeInfo");
        android.graphics.Rect v0_2 = new android.graphics.Rect();
        p2.getBoundsInScreen(v0_2);
        return v0_2;
    }

    public final android.graphics.Rect c(android.view.accessibility.AccessibilityNodeInfo p4, int p5, int p6)
    {
        if (p4 != null) {
            android.graphics.Rect v0_1 = new android.graphics.Rect();
            p4.getBoundsInScreen(v0_1);
            android.graphics.Rect v1_1 = new android.graphics.Rect();
            v1_1.top = 0;
            v1_1.left = 0;
            v1_1.right = p5;
            v1_1.bottom = p6;
            v0_1.intersect(v1_1);
            android.graphics.Rect v5_2 = new android.graphics.Rect();
            if (p4.getWindow() != null) {
                p4.getWindow().getBoundsInScreen(v5_2);
                v0_1.intersect(v5_2);
            }
            return v0_1;
        } else {
            return 0;
        }
    }
}
