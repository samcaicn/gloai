package com.yunke.tts;
final class VolcanTTSWebSocketClient$synthesize$3$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.tts.ITTSClient$TTSConfig $config;
    final synthetic String $text;
    int label;
    final synthetic com.yunke.tts.VolcanTTSWebSocketClient this$0;

    public VolcanTTSWebSocketClient$synthesize$3$1(com.yunke.tts.VolcanTTSWebSocketClient p1, String p2, com.yunke.tts.ITTSClient$TTSConfig p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$text = p2;
        this.$config = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.tts.VolcanTTSWebSocketClient$synthesize$3$1(this.this$0, this.$text, this.$config, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.VolcanTTSWebSocketClient$synthesize$3$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            String v5_2 = this.this$0;
            String v1_1 = this.$text;
            com.yunke.tts.ITTSClient$TTSConfig v3 = this.$config;
            this.label = 1;
            IllegalStateException v4_1 = com.yunke.tts.VolcanTTSWebSocketClient.p(v5_2, v1_1, v3, this);
            if (v4_1 != v0) {
                return v4_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                IllegalStateException v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
                return p5;
            }
        }
    }
}
