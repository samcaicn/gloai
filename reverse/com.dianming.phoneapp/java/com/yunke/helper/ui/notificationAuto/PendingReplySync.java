package com.yunke.helper.ui.notificationAuto;
public final class PendingReplySync {
    public static final com.yunke.helper.ui.notificationAuto.PendingReplySync a;
    private static final java.util.concurrent.atomic.AtomicBoolean b;
    public static final int c;

    static PendingReplySync()
    {
        com.yunke.helper.ui.notificationAuto.PendingReplySync.a = new com.yunke.helper.ui.notificationAuto.PendingReplySync();
        com.yunke.helper.ui.notificationAuto.PendingReplySync.b = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.helper.ui.notificationAuto.PendingReplySync.c = 8;
        return;
    }

    private PendingReplySync()
    {
        return;
    }

    public final boolean a()
    {
        return com.yunke.helper.ui.notificationAuto.PendingReplySync.b.get();
    }

    public final void b()
    {
        com.yunke.helper.ui.notificationAuto.PendingReplySync.b.set(1);
        return;
    }

    public final void c()
    {
        com.yunke.helper.ui.notificationAuto.PendingReplySync.b.set(0);
        return;
    }
}
