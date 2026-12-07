package com.yunke.rpa.accessibilty;
public final class SyntheticNodeRegistry {
    public static final com.yunke.rpa.accessibilty.SyntheticNodeRegistry a;
    private static final java.util.IdentityHashMap b;
    private static final java.util.IdentityHashMap c;

    static SyntheticNodeRegistry()
    {
        com.yunke.rpa.accessibilty.SyntheticNodeRegistry.a = new com.yunke.rpa.accessibilty.SyntheticNodeRegistry();
        com.yunke.rpa.accessibilty.SyntheticNodeRegistry.b = new java.util.IdentityHashMap();
        com.yunke.rpa.accessibilty.SyntheticNodeRegistry.c = new java.util.IdentityHashMap();
        return;
    }

    private SyntheticNodeRegistry()
    {
        return;
    }

    public final declared_synchronized java.util.List a(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "info");
        return ((java.util.List) com.yunke.rpa.accessibilty.SyntheticNodeRegistry.b.get(p2));
    }

    public final declared_synchronized void b()
    {
        com.yunke.rpa.accessibilty.SyntheticNodeRegistry.b.clear();
        com.yunke.rpa.accessibilty.SyntheticNodeRegistry.c.clear();
        return;
    }

    public final declared_synchronized boolean c(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "info");
        return com.yunke.rpa.accessibilty.SyntheticNodeRegistry.b.containsKey(p2);
    }

    public final declared_synchronized android.view.accessibility.AccessibilityNodeInfo d(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "info");
        return ((android.view.accessibility.AccessibilityNodeInfo) com.yunke.rpa.accessibilty.SyntheticNodeRegistry.c.get(p2));
    }

    public final declared_synchronized void e(android.view.accessibility.AccessibilityNodeInfo p2, android.view.accessibility.AccessibilityNodeInfo p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "info");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "children");
        com.yunke.rpa.accessibilty.SyntheticNodeRegistry.b.put(p2, p4);
        if (p3 != null) {
            com.yunke.rpa.accessibilty.SyntheticNodeRegistry.c.put(p2, p3);
        }
        return;
    }
}
