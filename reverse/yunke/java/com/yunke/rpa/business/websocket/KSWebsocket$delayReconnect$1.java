package com.yunke.rpa.business.websocket;
final class KSWebsocket$delayReconnect$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.websocket.i this$0;

    public KSWebsocket$delayReconnect$1(com.yunke.rpa.business.websocket.i p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.websocket.KSWebsocket$delayReconnect$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.websocket.KSWebsocket$delayReconnect$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p8);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(1000, this) != v0_0) {
                if (com.android.sdk.net.NetContext.Companion.get().isConnected()) {
                    this.label = 2;
                    if (kotlinx.coroutines.DelayKt.b(5000, this) == v0_0) {
                        return v0_0;
                    }
                } else {
                    kotlinx.coroutines.u1 v8_6 = new Object[0];
                    timber.log.Timber.a.r("Network.isConnected = false ", v8_6);
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1 == 1) {
                kotlin.e.b(p8);
            } else {
                if (v1 != 2) {
                    kotlin.l v7_3 = new IllegalStateException;
                    v7_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_3;
                } else {
                    kotlin.e.b(p8);
                }
            }
        }
        kotlin.l v7_4 = this.this$0;
        kotlinx.coroutines.u1 v8_8 = v7_4.g;
        if (v8_8 != null) {
            kotlinx.coroutines.u1$a.b(v8_8, 0, 1, 0);
        }
        v7_4.i(0);
        return kotlin.l.a;
    }
}
