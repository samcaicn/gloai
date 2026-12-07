package com.yunke.rpa.accessibilty;
public final class StellarDumpBridge extends m3.a {
    public static final com.yunke.rpa.accessibilty.StellarDumpBridge$Companion c = None;
    private static final String d = "StellarDumpBridge";
    private final com.yunke.rpa.activity.ActivityInfoProvider a;
    private volatile android.view.accessibility.AccessibilityNodeInfo b;

    static StellarDumpBridge()
    {
        com.yunke.rpa.accessibilty.StellarDumpBridge.c = new com.yunke.rpa.accessibilty.StellarDumpBridge$Companion(0);
        return;
    }

    public StellarDumpBridge(com.yunke.rpa.activity.ActivityInfoProvider p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fallbackProvider");
        this.a = p2;
        return;
    }

    public com.yunke.rpa.activity.ActivityInfoProvider a()
    {
        return this.a;
    }

    public com.dianming.phoneapp.MyAccessibilityService b()
    {
        return 0;
    }

    public java.util.List c()
    {
        java.util.List v0_0 = this.b;
        if (v0_0 != null) {
            return kotlin.collections.CollectionsKt.listOf(v0_0);
        } else {
            com.yunke.util.LogUtils.a.j("StellarDumpBridge 无dump快照，windowRoot返回空");
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public boolean d()
    {
        if (this.b == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public java.util.List e()
    {
        return this.c();
    }

    public final boolean f()
    {
        if (this.b == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean g(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "xml");
        int v2_2 = com.yunke.rpa.accessibilty.UiDumpNodeParser.a.d(p2);
        if (v2_2 != 0) {
            this.h(v2_2);
            return 1;
        } else {
            com.yunke.util.LogUtils.a.c("StellarDumpBridge setDumpXml 解析失败，保留旧快照");
            return 0;
        }
    }

    public final declared_synchronized void h(android.view.accessibility.AccessibilityNodeInfo p4)
    {
        this.b = p4;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("StellarDumpBridge setRoot 快照已更新: root=");
        v1_1.append(p4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        return;
    }
}
