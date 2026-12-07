package com.yunke.rpa.business.websocket;
final class KSWebsocket$startHeartTimer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.websocket.i this$0;

    public KSWebsocket$startHeartTimer$1(com.yunke.rpa.business.websocket.i p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.rpa.business.websocket.KSWebsocket$startHeartTimer$1 v0_1 = new com.yunke.rpa.business.websocket.KSWebsocket$startHeartTimer$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.websocket.KSWebsocket$startHeartTimer$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlinx.coroutines.m0 v1_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.m0 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p11);
            v1_1 = ((kotlinx.coroutines.m0) this.L$0);
        } else {
            if (v1_2 != 1) {
                kotlin.l v10_1 = new IllegalStateException;
                v10_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_1;
            } else {
                v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                kotlin.e.b(p11);
            }
        }
        while (kotlinx.coroutines.n0.e(v1_1)) {
            Object v11_9 = AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SocketMessage.newBuilder().setPayloadType(AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$PayloadType.CS_HEARTBEAT).setPayload(((AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$CSHeartbeat) AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$CSHeartbeat.newBuilder().setTimestamp(System.currentTimeMillis()).build()).toByteString()).build();
            long v3_4 = this.this$0.c;
            if (v3_4 != 0) {
                byte[] v5 = ((AiobsBarrageIdea.Platform.Kwai.Webview.Protobuf.Kwai$Kuaishou$SocketMessage) v11_9).toByteArray();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "toByteArray(...)");
                d4.a.a(v3_4.send(okio.ByteString$Companion.of$default(okio.ByteString.Companion, v5, 0, 0, 3, 0)));
            }
            this.L$0 = v1_1;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(20000, this) == v0) {
                return v0;
            }
        }
        return kotlin.l.a;
    }
}
