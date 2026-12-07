package com.yunke.rpa.business.websocket;
final class KSWebsocket$realStartConnect$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.websocket.i this$0;

    public KSWebsocket$realStartConnect$1(com.yunke.rpa.business.websocket.i p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.websocket.KSWebsocket$realStartConnect$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.websocket.KSWebsocket$realStartConnect$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p6);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(20000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        if (com.yunke.rpa.business.websocket.k.d.c != 2) {
            kotlin.l v5_2 = this.this$0;
            int v6_4 = v5_2.g;
            if (v6_4 != 0) {
                kotlinx.coroutines.u1$a.b(v6_4, 0, 1, 0);
            }
            v5_2.i(0);
        }
        return kotlin.l.a;
    }
}
