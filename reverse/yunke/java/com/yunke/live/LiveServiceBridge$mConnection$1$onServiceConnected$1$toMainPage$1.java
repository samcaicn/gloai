package com.yunke.live;
final class LiveServiceBridge$mConnection$1$onServiceConnected$1$toMainPage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public LiveServiceBridge$mConnection$1$onServiceConnected$1$toMainPage$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.live.LiveServiceBridge$mConnection$1$onServiceConnected$1$toMainPage$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.LiveServiceBridge$mConnection$1$onServiceConnected$1$toMainPage$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        timber.log.Timber$b v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p6);
            try {
                timber.log.Timber$b v6_10 = com.yunke.base.YKAppContext.Companion;
                v6_10.getContext().getHomeUIService().f(v6_10.getContext());
            } catch (timber.log.Timber$b v6_2) {
                timber.log.Timber.a.v("LiveServiceBridge").s(v6_2);
                com.yunke.base.YKAppContext.Companion.getContext().startMainProcess();
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(2000, this) != v0) {
                    try {
                        Exception v5_3 = com.yunke.base.YKAppContext.Companion;
                        v5_3.getContext().getHomeUIService().f(v5_3.getContext());
                    } catch (Exception v5_5) {
                        timber.log.Timber.a.v("LiveServiceBridge").s(v5_5);
                    }
                } else {
                    return v0;
                }
            }
        } else {
            if (v1_3 != 1) {
                Exception v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        return kotlin.l.a;
    }
}
