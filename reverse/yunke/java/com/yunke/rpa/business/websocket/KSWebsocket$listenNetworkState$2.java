package com.yunke.rpa.business.websocket;
final class KSWebsocket$listenNetworkState$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.websocket.i this$0;

    public KSWebsocket$listenNetworkState$2(com.yunke.rpa.business.websocket.i p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.websocket.KSWebsocket$listenNetworkState$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.websocket.KSWebsocket$listenNetworkState$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p10);
        } else {
            if (v1_0 != 1) {
                kotlin.l v9_2 = new IllegalStateException;
                v9_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_2;
            } else {
                kotlin.e.b(p10);
                long v5 = this.this$0.i;
                if ((System.currentTimeMillis() - v5) >= 120000) {
                    String v1_2 = new StringBuilder();
                    v1_2.append("长时间没有响应，重连：");
                    v1_2.append(v5);
                    v1_2.append(" ");
                    Object[] v3_5 = new Object[0];
                    timber.log.Timber.a.r(v1_2.toString(), v3_5);
                    this.this$0.i(1);
                }
            }
        }
        if (!this.this$0.b) {
            return kotlin.l.a;
        } else {
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(60000, this) != v0) {
            } else {
                return v0;
            }
        }
    }
}
