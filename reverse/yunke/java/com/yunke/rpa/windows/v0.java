package com.yunke.rpa.windows;
public final class v0 {
    public static e1.g a;
    public static android.media.MediaPlayer b;
    public static kotlinx.coroutines.u1 c;
    public static String d;

    static v0()
    {
        return;
    }

    public v0()
    {
        return;
    }

    public static void a()
    {
        timber.log.Timber$a v1_0 = com.yunke.rpa.windows.v0.c;
        if (v1_0 != null) {
            kotlinx.coroutines.u1$a.b(v1_0, 0, 1, 0);
        }
        com.yunke.rpa.windows.v0.c = 0;
        try {
            timber.log.Timber$a v1_3 = com.yunke.rpa.windows.v0.a;
        } catch (Throwable v0_2) {
            timber.log.Timber.a.s(v0_2);
            com.yunke.rpa.windows.v0.a = 0;
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.windows.LivingWarningWindow$stopTuringLiveDetectGuidePlayer$1(0), 3, 0);
            return;
        } catch (Throwable v0_3) {
            com.yunke.rpa.windows.v0.a = 0;
            throw v0_3;
        }
        if (v1_3 != null) {
            v1_3.h();
        }
        try {
            e1.g.i("live_warning");
            e1.g.E("live_warning");
        } catch (Throwable v0_1) {
            timber.log.Timber.a.s(v0_1);
        }
        com.yunke.rpa.windows.v0.a = 0;
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.windows.LivingWarningWindow$stopTuringLiveDetectGuidePlayer$1(0), 3, 0);
        return;
    }

    public static void b(android.content.Context p7, String p8, long p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "pkg");
        com.yunke.rpa.windows.v0.d = p8;
        if (com.yunke.rpa.windows.v0.a == null) {
            e1.g v7_1 = e1.g.a0(p7.getApplicationContext());
            v7_1.H(com.yunke.live.R$layout.live_warning);
            v7_1.S("live_warning");
            v7_1.L(17);
            v7_1.N(1);
            v7_1.O(com.yunke.live.R$id.tv_suspend_closed, new com.yunke.rpa.windows.u0());
            com.yunke.rpa.windows.v0.a = v7_1;
        }
        e1.g v7_2 = com.yunke.rpa.windows.v0.a;
        if ((v7_2 == null) || (v7_2.t() != 1)) {
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.windows.LivingWarningWindow$onHandleTuringLiveDetectGuide$1(0), 3, 0);
            kotlinx.coroutines.u1 v8_5 = com.yunke.rpa.windows.v0.c;
            if (v8_5 != null) {
                kotlinx.coroutines.u1$a.b(v8_5, 0, 1, 0);
            }
            com.yunke.rpa.windows.v0.c = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.windows.LivingWarningWindow$stopLiveWhenTimeout$1(p9, 0), 3, 0);
            e1.g v7_6 = com.yunke.rpa.windows.v0.a;
            if (v7_6 != null) {
                v7_6.Y();
            }
        }
        return;
    }

    public static final void c(e1.g p1, android.widget.TextView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "easyWindow");
        int v2_2 = new Object[0];
        timber.log.Timber.a.a("点击 我知道了", v2_2);
        kotlinx.coroutines.u1 v1_2 = com.yunke.rpa.windows.v0.c;
        if (v1_2 != null) {
            kotlinx.coroutines.u1$a.b(v1_2, 0, 1, 0);
        }
        com.yunke.rpa.windows.v0.a();
        return;
    }
}
