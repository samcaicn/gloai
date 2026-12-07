package com.yunke.helper.ui.wxMessageReceiver;
final class CtripSendTaskQueue$TypeSlot {
    private final java.util.LinkedList a;
    private volatile boolean b;
    private com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper c;

    public CtripSendTaskQueue$TypeSlot()
    {
        this.a = new java.util.LinkedList();
        return;
    }

    public final com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper a()
    {
        return this.c;
    }

    public final java.util.LinkedList b()
    {
        return this.a;
    }

    public final boolean c()
    {
        return this.b;
    }

    public final void d(com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TaskWrapper p1)
    {
        this.c = p1;
        return;
    }

    public final void e(boolean p1)
    {
        this.b = p1;
        return;
    }
}
