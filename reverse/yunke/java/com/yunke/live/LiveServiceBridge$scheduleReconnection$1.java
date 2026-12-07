package com.yunke.live;
final class LiveServiceBridge$scheduleReconnection$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.LiveServiceBridge this$0;

    public LiveServiceBridge$scheduleReconnection$1(com.yunke.live.LiveServiceBridge p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.LiveServiceBridge$scheduleReconnection$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.LiveServiceBridge$scheduleReconnection$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        long v1_3 = this.label;
        if (v1_3 == 0) {
            kotlin.e.b(p6);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(1000, this) != v0) {
                long v1_2 = new Object[0];
                timber.log.Timber.a.v("LiveServiceBridge").a("Reconnecting LiveService", v1_2);
                com.yunke.live.LiveServiceBridge.b(this.this$0);
                this.label = 2;
                if (kotlinx.coroutines.DelayKt.b(2000, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_3 == 1) {
                kotlin.e.b(p6);
            } else {
                if (v1_3 != 2) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        }
        if (this.this$0.c() == null) {
            com.yunke.live.LiveServiceBridge.a(this.this$0);
        }
        return kotlin.l.a;
    }
}
