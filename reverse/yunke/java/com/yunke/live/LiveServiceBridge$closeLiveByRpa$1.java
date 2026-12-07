package com.yunke.live;
final class LiveServiceBridge$closeLiveByRpa$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic String $liveTaskId;
    final synthetic long $taskId;
    final synthetic com.yunke.live.LiveServiceBridge this$0;

    public LiveServiceBridge$closeLiveByRpa$1(com.yunke.live.LiveServiceBridge p1, long p2, String p4)
    {
        this.this$0 = p1;
        this.$taskId = p2;
        this.$liveTaskId = p4;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        k3.b v0_1 = this.this$0.c();
        if (v0_1 != null) {
            v0_1.d(this.$taskId, this.$liveTaskId);
        }
        return;
    }
}
