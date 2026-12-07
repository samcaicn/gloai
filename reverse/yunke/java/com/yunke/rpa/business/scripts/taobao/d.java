package com.yunke.rpa.business.scripts.taobao;
public final class d implements n3.c {
    public final long a;
    public final String b;

    public d(long p2, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "liveTaskId");
        this.a = p2;
        this.b = p4;
        return;
    }

    public final void a(android.accessibilityservice.AccessibilityService p10, android.view.accessibility.AccessibilityEvent p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "event");
        if (p11.getEventType() != 2048) {
            if (p11.getEventType() != 4096) {
                if (p11.getEventType() == 32) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p11.getClassName(), "com.taobao.live4anchor.browser.BrowserActivity")) {
                        boolean v9_1 = p11.getClassName();
                        if ((v9_1) && (kotlin.text.StringsKt__StringsKt.F0(v9_1, "com.taobao.live4anchor.TBLiveActivity", 0, 2, 0) == 1)) {
                            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.taobao.TaoBaoListener$onAccessibilityEvent$4(0), 3, 0);
                        }
                    } else {
                        com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.scripts.taobao.TaoBaoListener$onAccessibilityEvent$3(this));
                        return;
                    }
                }
            } else {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p11.getClassName(), "android.support.v7.widget.RecyclerView")) {
                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.taobao.TaoBaoListener$onAccessibilityEvent$2(0), 3, 0);
                    return;
                }
            }
        } else {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p11.getClassName(), "android.support.v7.widget.RecyclerView")) {
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.taobao.TaoBaoListener$onAccessibilityEvent$1(0), 3, 0);
                return;
            }
        }
        return;
    }

    public final boolean b()
    {
        return 0;
    }
}
