package com.yunke.rpa.business.scripts.facebook;
public final class c implements n3.c {
    public static final java.util.List c;
    public final java.util.concurrent.atomic.AtomicBoolean a;
    public long b;

    static c()
    {
        com.yunke.rpa.business.scripts.facebook.c.c = kotlin.collections.n.e("com.facebook.inspiration.activity.InspirationCameraActivity");
        return;
    }

    public c(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveTaskId");
        this.a = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public final void a(android.accessibilityservice.AccessibilityService p10, android.view.accessibility.AccessibilityEvent p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "event");
        Object[] v10_8 = p11.getEventType();
        String v1 = 0;
        if (v10_8 == 32) {
            timber.log.Timber$b v9_3 = p11.getClassName();
            if (v9_3 != null) {
                v9_3.toString();
            }
            timber.log.Timber$b v9_4 = timber.log.Timber.a;
            Object[] v10_3 = v9_4.v("FacebookListener");
            int v0_1 = p11.getClassName();
            int v4_1 = new StringBuilder();
            v4_1.append("TYPE_WINDOW_STATE_CHANGED: ");
            v4_1.append(v0_1);
            int v4_2 = new Object[0];
            v10_3.a(v4_1.toString(), v4_2);
            if (kotlin.collections.CollectionsKt___CollectionsKt.T(com.yunke.rpa.business.scripts.facebook.c.c, p11.getClassName())) {
                Object[] v10_7 = new Object[0];
                v9_4.v("FacebookListener").a("进入直播页面", v10_7);
            }
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.facebook.FacebookListener$onAccessibilityEvent$1(0), 3, 0);
            return;
        } else {
            if (v10_8 == 2048) {
                if ((System.currentTimeMillis() - this.b) >= 1000) {
                    Object[] v10_10 = p11.getSource();
                    if (v10_10 != null) {
                        v1 = v10_10.getViewIdResourceName();
                    }
                    if (v1 == null) {
                        v1 = "";
                    }
                    if (kotlin.text.StringsKt__StringsKt.I(v1, "comment", 1)) {
                        this.b = System.currentTimeMillis();
                        Object[] v10_14 = new Object[0];
                        timber.log.Timber.a.v("FacebookListener").p("评论内容变化", v10_14);
                    }
                }
            } else {
                if ((v10_8 == 4096) && (kotlin.jvm.internal.Intrinsics.areEqual(p11.getClassName(), "androidx.recyclerview.widget.RecyclerView"))) {
                    Object[] v10_17 = p11.getSource();
                    if (v10_17 != null) {
                        Object[] v10_18 = v10_17.getContentDescription();
                        if ((v10_18 != null) && (kotlin.text.StringsKt__StringsKt.K(v10_18, "Comments will appear here.", 0, 2, 0) == 1)) {
                            this.a.set(1);
                            this.b = System.currentTimeMillis();
                            Object[] v10_2 = new Object[0];
                            timber.log.Timber.a.v("FacebookListener").p("评论列表滚动", v10_2);
                            return;
                        }
                    }
                }
            }
            return;
        }
    }

    public final boolean b()
    {
        return 0;
    }
}
