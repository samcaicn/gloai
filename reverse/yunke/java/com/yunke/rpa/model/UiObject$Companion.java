package com.yunke.rpa.model;
public final class UiObject$Companion {

    private UiObject$Companion()
    {
        return;
    }

    public synthetic UiObject$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.rpa.model.UiObject findByIdOneInActiveWindow$default(com.yunke.rpa.model.UiObject$Companion p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.findByIdOneInActiveWindow(p1, p2);
    }

    public final com.yunke.rpa.model.UiObject createRoot(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "root");
        com.yunke.rpa.model.UiObject v2_1 = new com.yunke.rpa.model.UiObject;
        v2_1(p3, 0, -1);
        return v2_1;
    }

    public final java.util.List findByIdInActiveWindow(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        android.view.accessibility.AccessibilityNodeInfo v0_2 = n3.d.c().d();
        if (v0_2 != null) {
            return this.createRoot(v0_2).findById(p2);
        } else {
            return kotlin.collections.o.j();
        }
    }

    public final com.yunke.rpa.model.UiObject findByIdOneInActiveWindow(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        return com.yunke.rpa.model.UiObject$Companion.findByIdOneInActiveWindow$default(this, p4, 0, 2, 0);
    }

    public final com.yunke.rpa.model.UiObject findByIdOneInActiveWindow(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        android.view.accessibility.AccessibilityNodeInfo v0_2 = n3.d.c().d();
        if (v0_2 != null) {
            return this.createRoot(v0_2).findByIdOne(p2, p3);
        } else {
            return 0;
        }
    }
}
