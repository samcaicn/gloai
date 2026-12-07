package com.yunke.rpa.business.scripts.pinduoduo;
public final class a implements n3.c {
    public final long a;
    public final String b;

    public a(long p2, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "liveTaskId");
        this.a = p2;
        this.b = p4;
        return;
    }

    public final void a(android.accessibilityservice.AccessibilityService p9, android.view.accessibility.AccessibilityEvent p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "event");
        if (p10.getEventType() != 2048) {
            if (p10.getEventType() != 4096) {
                if ((p10.getEventType() == 32) && (kotlin.jvm.internal.Intrinsics.areEqual(p10.getClassName(), "com.xunmeng.pinduoduo.activity.NewPageActivity"))) {
                    com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.scripts.pinduoduo.PddListener$onAccessibilityEvent$4(this));
                }
            } else {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p10.getClassName(), "android.support.v7.widget.RecyclerView")) {
                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.pinduoduo.PddListener$onAccessibilityEvent$3(0), 3, 0);
                    return;
                }
            }
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getClassName(), "android.support.v7.widget.RecyclerView")) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p10.getClassName(), "android.widget.FrameLayout")) {
                    com.yunke.rpa.business.scripts.f.c(com.yunke.rpa.business.scripts.pinduoduo.PddListener$onAccessibilityEvent$2.INSTANCE);
                    return;
                }
            } else {
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.pinduoduo.PddListener$onAccessibilityEvent$1(0), 3, 0);
                return;
            }
        }
        return;
    }

    public final boolean b()
    {
        return 1;
    }
}
