package com.yunke.tts;
final class VolcanTTSWebSocketClient$synthesize$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.tts.ITTSClient$TTSConfig $config;
    final synthetic String $text;
    int label;
    final synthetic com.yunke.tts.VolcanTTSWebSocketClient this$0;

    public VolcanTTSWebSocketClient$synthesize$3(com.yunke.tts.VolcanTTSWebSocketClient p1, String p2, com.yunke.tts.ITTSClient$TTSConfig p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$text = p2;
        this.$config = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.tts.VolcanTTSWebSocketClient$synthesize$3(this.this$0, this.$text, this.$config, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.VolcanTTSWebSocketClient$synthesize$3) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p7);
                com.yunke.tts.ITTSClient$a v7_1 = new com.yunke.tts.VolcanTTSWebSocketClient$synthesize$3$1(this.this$0, this.$text, this.$config, 0);
                this.label = 1;
                p7 = kotlinx.coroutines.TimeoutKt.c(120000, v7_1, this);
                if (p7 == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    Exception v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (Exception v6_2) {
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.f(v6_2, "TTS WebSocket合成失败", v0_2);
            throw v6_2;
        }
        return ((com.yunke.tts.ITTSClient$a) p7);
    }
}
