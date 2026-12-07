package com.yunke.rpa.business.scripts.shopee;
public final class d implements n3.c {
    public static final java.util.List d;
    public final java.util.concurrent.atomic.AtomicBoolean a;
    public long b;
    public final com.yunke.rpa.business.scripts.shopee.b c;

    static d()
    {
        com.yunke.rpa.business.scripts.shopee.d.d = kotlin.collections.o.m(new String[] {"com.shopee.live.livestreaming.anchor.LiveStreamingAnchorActivity", "com.shopee.live.livestreaming.anchor.LiveStreamingAnchorActivityV2", "com.shopee.sz.mediasdk.ui.activity.SSZMediaActivity"}));
        return;
    }

    public d(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveTaskId");
        this.a = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.c = new com.yunke.rpa.business.scripts.shopee.b();
        return;
    }

    public final void a(android.accessibilityservice.AccessibilityService p12, android.view.accessibility.AccessibilityEvent p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "event");
        if (p13.getEventType() != 32) {
            if (p13.getEventType() != 4096) {
                if ((p13.getEventType() == 2048) && (kotlin.jvm.internal.Intrinsics.areEqual(p13.getClassName(), "androidx.recyclerview.widget.RecyclerView"))) {
                    kotlin.Result$Companion v12_23 = p13.getSource();
                    if (v12_23 != null) {
                        kotlin.Result$Companion v12_24 = v12_23.getViewIdResourceName();
                        if ((v12_24 != null) && ((kotlin.text.t.t(v12_24, "id/danmaku_view", 0, 2, 0) == 1) && ((System.currentTimeMillis() - this.b) >= 2000))) {
                            this.b = System.currentTimeMillis();
                            try {
                                kotlin.Result.constructor-impl(kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.shopee.ShopeeListener$onAccessibilityEvent$3$1(p13, 0), 3, 0));
                                return;
                            } catch (Throwable v0_6) {
                                kotlin.Result.constructor-impl(kotlin.e.a(v0_6));
                            }
                        }
                    }
                }
            } else {
                int v8_2;
                kotlin.Result$Companion v12_29 = timber.log.Timber.a.v("shopee");
                Throwable v0_9 = p13.getClassName();
                int v7_5 = p13.getText();
                int v8_1 = p13.getSource();
                if (v8_1 == 0) {
                    v8_2 = 0;
                } else {
                    v8_2 = v8_1.getViewIdResourceName();
                }
                int v9_2 = new StringBuilder();
                v9_2.append("TYPE_VIEW_SCROLLED ");
                v9_2.append(v0_9);
                v9_2.append(", ");
                v9_2.append(v7_5);
                v9_2.append(", ");
                v9_2.append(v8_2);
                int v7_6 = new Object[0];
                v12_29.a(v9_2.toString(), v7_6);
                if (kotlin.jvm.internal.Intrinsics.areEqual(p13.getClassName(), "androidx.recyclerview.widget.RecyclerView")) {
                    kotlin.Result$Companion v12_32 = p13.getSource();
                    if (v12_32 != null) {
                        kotlin.Result$Companion v12_2 = v12_32.getViewIdResourceName();
                        if ((v12_2 != null) && ((kotlin.text.t.t(v12_2, "id/danmaku_view", 0, 2, 0) == 1) && (p13.getSource() != null))) {
                            this.a.set(1);
                            this.b = System.currentTimeMillis();
                            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.shopee.ShopeeListener$onAccessibilityEvent$2(p13, 0), 3, 0);
                            return;
                        }
                    }
                }
            }
        } else {
            kotlin.Result$Companion v12_6 = p13.getClassName();
            if (v12_6 != null) {
                v12_6.toString();
            }
            if (!kotlin.collections.CollectionsKt___CollectionsKt.T(com.yunke.rpa.business.scripts.shopee.d.d, p13.getClassName())) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p13.getClassName(), "android.app.Dialog")) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p13.getClassName(), "com.shopee.app.react.ReactActivity_")) {
                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.shopee.ShopeeListener$onAccessibilityEvent$1(0), 3, 0);
                        return;
                    }
                } else {
                    kotlin.Result$Companion v12_14;
                    kotlin.Result$Companion v12_12 = p13.getSource();
                    if (v12_12 == null) {
                        v12_14 = 0;
                    } else {
                        kotlin.Result$Companion v12_13 = v12_12.getText();
                        if (v12_13 == null) {
                        } else {
                            v12_14 = v12_13.toString();
                        }
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v12_14, "[Peringatan pelanggaran]")) {
                        kotlin.Result$Companion v12_18;
                        Object v11_3 = this.c;
                        kotlin.Result$Companion v12_16 = p13.getSource();
                        if (v12_16 == null) {
                            v12_18 = "";
                        } else {
                            kotlin.Result$Companion v12_17 = v12_16.getText();
                            if (v12_17 == null) {
                            } else {
                                v12_18 = v12_17.toString();
                                if (v12_18 == null) {
                                }
                            }
                        }
                        v11_3.getClass();
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_18, "text");
                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.scripts.shopee.ShopeeErrorHandler$foundViolationDialog$1(v12_18, 0), 3, 0);
                        return;
                    }
                }
            }
        }
        return;
    }

    public final boolean b()
    {
        return 1;
    }
}
