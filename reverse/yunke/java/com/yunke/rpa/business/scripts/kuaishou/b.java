package com.yunke.rpa.business.scripts.kuaishou;
public final class b implements n3.c {
    public final long a;
    public final String b;
    public String c;
    public long d;
    public final kotlin.c e;

    public b(long p2, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "liveTaskId");
        this.a = p2;
        this.b = p4;
        this.e = kotlin.d.a(new com.yunke.rpa.business.scripts.kuaishou.KSListener$errorHandler$2(this));
        return;
    }

    public final void a(android.accessibilityservice.AccessibilityService p8, android.view.accessibility.AccessibilityEvent p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "event");
        if (p9.getEventType() == 32) {
            long v8_1;
            long v8_14 = p9.getClassName();
            if (v8_14 == 0) {
                v8_1 = 0;
            } else {
                v8_1 = v8_14.toString();
            }
            this.c = v8_1;
            long v8_2 = p9.getClassName();
            if ((v8_2 == 0) || (kotlin.text.StringsKt__StringsKt.M(v8_2, "LivePushActivity", 0, 2, 0) != 1)) {
                if ((kotlin.jvm.internal.Intrinsics.areEqual(p9.getClassName(), "com.android.launcher.Launcher")) && ((System.currentTimeMillis() - this.d) > 10000)) {
                    this.d = System.currentTimeMillis();
                    com.yunke.rpa.business.scripts.kuaishou.a v7_3 = ((com.yunke.rpa.business.scripts.kuaishou.a) this.e.getValue());
                    v7_3.getClass();
                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.kuaishou.KSErrorHandler$onFoundBackToLauncher$1(v7_3, 0), 3, 0);
                }
            } else {
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.scripts.kuaishou.KSListener$onAccessibilityEvent$1(this));
                return;
            }
        }
        return;
    }

    public final boolean b()
    {
        return n3.c$a.a(this);
    }
}
