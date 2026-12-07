package com.yunke.live;
final class LiveServiceBridge$mConnection$1$onServiceConnected$1$notifySaveStartLive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $liveInfoJson;
    int label;

    public LiveServiceBridge$mConnection$1$onServiceConnected$1$notifySaveStartLive$1(String p1, kotlin.coroutines.c p2)
    {
        this.$liveInfoJson = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.LiveServiceBridge$mConnection$1$onServiceConnected$1$notifySaveStartLive$1(this.$liveInfoJson, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.LiveServiceBridge$mConnection$1$onServiceConnected$1$notifySaveStartLive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_4 = new IllegalStateException;
            v2_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_4;
        } else {
            kotlin.e.b(p3);
            try {
                com.yunke.base.YKAppContext.Companion.getContext().getHomeUIService().c(this.$liveInfoJson);
            } catch (kotlin.l v2_2) {
                Object[] v0_3 = new Object[0];
                timber.log.Timber.a.v("LiveServiceBridge").t(v2_2, "notifySaveStartLive", v0_3);
            }
            return kotlin.l.a;
        }
    }
}
