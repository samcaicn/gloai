package com.yunke.rpa.business.scripts.mt;
public final class a implements n3.c {
    public final long a;
    public final String b;
    public String c;
    public long d;
    public String e;
    public long f;

    public a(long p2, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "liveTaskId");
        this.a = p2;
        this.b = p4;
        this.c = "";
        return;
    }

    public final void a(android.accessibilityservice.AccessibilityService p11, android.view.accessibility.AccessibilityEvent p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "event");
        Object[] v11_13 = p12.getEventType();
        if (v11_13 == 32) {
            if ((p12.getEventTime() - this.d) < 1000) {
                Throwable v0_2;
                Object[] v11_5 = this.c;
                Throwable v0_1 = p12.getClassName();
                if (v0_1 == null) {
                    v0_2 = 0;
                } else {
                    v0_2 = v0_1.toString();
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(v11_5, v0_2)) {
                    return;
                }
            }
            Object[] v11_9;
            this.d = p12.getEventTime();
            Object[] v11_8 = p12.getClassName();
            if (v11_8 == null) {
                v11_9 = 0;
            } else {
                v11_9 = v11_8.toString();
            }
            this.c = v11_9;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p12.getClassName(), "com.meituan.mliveanchor.base.tiansx.activity.CommonWebActivity")) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p12.getClassName(), "com.dianping.live.live.mrn.MLiveMRNActivity")) {
                    try {
                        Object[] v11_14 = new Object[0];
                        timber.log.Timber.a.a("findMessage", v11_14);
                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.mt.MTListener$onAccessibilityEvent$3$1(0), 3, 0);
                        return;
                    } catch (Throwable v0_5) {
                        timber.log.Timber.a.s(v0_5);
                    }
                }
            } else {
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.scripts.mt.MTListener$onAccessibilityEvent$2(this));
                return;
            }
        } else {
            if ((v11_13 == 2048) && (p12.getSource() != null)) {
                if ((p12.getEventTime() - this.f) < 500) {
                    Throwable v0_8;
                    Object[] v11_20 = this.e;
                    Throwable v0_7 = p12.getClassName();
                    if (v0_7 == null) {
                        v0_8 = 0;
                    } else {
                        v0_8 = v0_7.toString();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v11_20, v0_8)) {
                        return;
                    }
                }
                Object[] v11_1;
                this.f = p12.getEventTime();
                Object[] v11_22 = p12.getClassName();
                if (v11_22 == null) {
                    v11_1 = 0;
                } else {
                    v11_1 = v11_22.toString();
                }
                this.e = v11_1;
                if ((kotlin.jvm.internal.Intrinsics.areEqual(p12.getClassName(), "android.widget.ScrollView")) && ((!com.yunke.rpa.business.scripts.mt.b.d) && (!com.yunke.rpa.business.scripts.mt.b.c))) {
                    Object[] v11_3 = new Object[0];
                    timber.log.Timber.a.a("findMessage", v11_3);
                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.mt.MTListener$onAccessibilityEvent$1(0), 3, 0);
                    return;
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
