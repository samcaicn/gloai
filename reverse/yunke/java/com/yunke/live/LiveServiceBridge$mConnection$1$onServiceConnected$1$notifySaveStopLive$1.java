package com.yunke.live;
final class LiveServiceBridge$mConnection$1$onServiceConnected$1$notifySaveStopLive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $taskId;
    int label;

    public LiveServiceBridge$mConnection$1$onServiceConnected$1$notifySaveStopLive$1(long p1, kotlin.coroutines.c p3)
    {
        this.$taskId = p1;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.live.LiveServiceBridge$mConnection$1$onServiceConnected$1$notifySaveStopLive$1(this.$taskId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.LiveServiceBridge$mConnection$1$onServiceConnected$1$notifySaveStopLive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_3 = new IllegalStateException;
            v2_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_3;
        } else {
            kotlin.e.b(p3);
            try {
                com.yunke.base.YKAppContext.Companion.getContext().getHomeUIService().d(this.$taskId);
            } catch (kotlin.l v2_1) {
                Object[] v0_4 = new Object[0];
                timber.log.Timber.a.v("LiveServiceBridge").t(v2_1, "notifySaveStopLive", v0_4);
            }
            return kotlin.l.a;
        }
    }
}
