package com.yunke.rpa.business.scripts.lazada;
public final class c implements n3.c {
    public static final java.util.List a;

    static c()
    {
        com.yunke.rpa.business.scripts.lazada.c.a = kotlin.collections.n.e("com.lazada.live.anchor.AnchorLiveActivity");
        return;
    }

    public c(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveTaskId");
        new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public final void a(android.accessibilityservice.AccessibilityService p8, android.view.accessibility.AccessibilityEvent p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "event");
        String v0 = 0;
        if (p9.getEventType() != 32) {
            if (p9.getEventType() != 4096) {
                p9.getEventType();
                return;
            } else {
                boolean v7_3 = timber.log.Timber.a.v("lazada");
                String v8_3 = p9.getClassName();
                kotlinx.coroutines.m0 v1_0 = p9.getText();
                Object[] v9_1 = p9.getSource();
                if (v9_1 != null) {
                    v0 = v9_1.getViewIdResourceName();
                }
                Object[] v9_3 = new StringBuilder();
                v9_3.append("TYPE_VIEW_SCROLLED ");
                v9_3.append(v8_3);
                v9_3.append(", ");
                v9_3.append(v1_0);
                v9_3.append(", ");
                v9_3.append(v0);
                Object[] v9_5 = new Object[0];
                v7_3.a(v9_3.toString(), v9_5);
                return;
            }
        } else {
            boolean v7_5 = p9.getClassName();
            if (v7_5) {
                v7_5.toString();
            }
            if ((!kotlin.collections.CollectionsKt___CollectionsKt.T(com.yunke.rpa.business.scripts.lazada.c.a, p9.getClassName())) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p9.getClassName(), "android.app.Dialog")) && (kotlin.jvm.internal.Intrinsics.areEqual(p9.getClassName(), "com.lazada.android.lazadarocket.activity.LazadaRocketWebActivity")))) {
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.lazada.LazadaListener$onAccessibilityEvent$1(0), 3, 0);
            }
            return;
        }
    }

    public final boolean b()
    {
        return 0;
    }
}
