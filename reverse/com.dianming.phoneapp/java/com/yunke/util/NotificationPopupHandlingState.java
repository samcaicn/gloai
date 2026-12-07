package com.yunke.util;
public final class NotificationPopupHandlingState {
    public static final com.yunke.util.NotificationPopupHandlingState a;
    private static volatile long b;

    static NotificationPopupHandlingState()
    {
        com.yunke.util.NotificationPopupHandlingState.a = new com.yunke.util.NotificationPopupHandlingState();
        return;
    }

    private NotificationPopupHandlingState()
    {
        return;
    }

    public static final void a()
    {
        com.yunke.util.NotificationPopupHandlingState.b = 0;
        return;
    }

    public static final boolean c()
    {
        if (System.currentTimeMillis() >= com.yunke.util.NotificationPopupHandlingState.b) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final void e(long p2)
    {
        com.yunke.util.NotificationPopupHandlingState.b = (System.currentTimeMillis() + p2);
        return;
    }

    public final long b()
    {
        return com.yunke.util.NotificationPopupHandlingState.b;
    }

    public final void d(long p1)
    {
        com.yunke.util.NotificationPopupHandlingState.b = p1;
        return;
    }
}
