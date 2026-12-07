package com.yunke.helper.ui.notificationAuto;
public final class WindowReplyPeriodicTimer {
    public static final com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer a;
    private static final kotlinx.coroutines.CoroutineScope b;
    private static volatile kotlinx.coroutines.Job c;
    public static final int d;

    static WindowReplyPeriodicTimer()
    {
        com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer.a = new com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer();
        com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer.b = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getIO()));
        com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer.d = 8;
        return;
    }

    private WindowReplyPeriodicTimer()
    {
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer p2, long p3, long p5, kotlin.jvm.functions.Function1 p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p3 = 60000;
        }
        if ((p8 & 2) != 0) {
            p5 = 60000;
        }
        p2.b(p3, p5, p7);
        return;
    }

    public final boolean a()
    {
        boolean v0_0 = com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer.c;
        if ((!v0_0) || (v0_0.isActive() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void b(long p9, long p11, kotlin.jvm.functions.Function1 p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "task");
        try {
            kotlinx.coroutines.CoroutineScope v0_1 = com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer.c;
        } catch (kotlinx.coroutines.CoroutineScope v0_2) {
            throw v0_2;
        }
        if ((v0_1 == null) || (v0_1.isActive() != 1)) {
            com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer.c = kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer.b, 0, 0, new com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer$start$1$1(p11, p13, p9, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void d()
    {
        kotlin.Unit v0_0 = com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer.c;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        com.yunke.helper.ui.notificationAuto.WindowReplyPeriodicTimer.c = 0;
        return;
    }
}
