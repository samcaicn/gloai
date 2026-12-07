package com.yunke.rpa.business.websocket;
final class DYWebsocket$delayReconnect$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.websocket.e this$0;

    public DYWebsocket$delayReconnect$1(com.yunke.rpa.business.websocket.e p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.websocket.DYWebsocket$delayReconnect$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.websocket.DYWebsocket$delayReconnect$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p7);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(1000, this) != v0_0) {
                if (com.android.sdk.net.NetContext.Companion.get().isConnected()) {
                    this.label = 2;
                    if (kotlinx.coroutines.DelayKt.b(5000, this) == v0_0) {
                        return v0_0;
                    }
                } else {
                    com.yunke.rpa.business.interaction.dataengine.d0 v7_6 = new Object[0];
                    timber.log.Timber.a.r("Network.isConnected = false ", v7_6);
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1 == 1) {
                kotlin.e.b(p7);
            } else {
                if (v1 != 2) {
                    kotlin.l v6_3 = new IllegalStateException;
                    v6_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_3;
                } else {
                    kotlin.e.b(p7);
                }
            }
        }
        kotlin.l v6_4 = this.this$0;
        com.yunke.rpa.business.interaction.dataengine.d0 v7_8 = v6_4.l;
        if (v7_8 == null) {
            v6_4.i(0);
        } else {
            v7_8.c();
        }
        return kotlin.l.a;
    }
}
