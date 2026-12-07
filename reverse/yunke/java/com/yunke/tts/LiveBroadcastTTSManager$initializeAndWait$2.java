package com.yunke.tts;
final class LiveBroadcastTTSManager$initializeAndWait$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.tts.LiveBroadcastTTSManager this$0;

    public LiveBroadcastTTSManager$initializeAndWait$2(com.yunke.tts.LiveBroadcastTTSManager p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.tts.LiveBroadcastTTSManager$initializeAndWait$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.LiveBroadcastTTSManager$initializeAndWait$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p23)
    {
        Object v6 = kotlin.coroutines.intrinsics.a.e();
        kotlin.l v0_4 = this.label;
        try {
            if (v0_4 == null) {
                kotlin.e.b(p23);
                kotlin.l v0_0 = com.yunke.tts.LiveBroadcastTTSManager.b(this.this$0);
                this.label = 1;
                if (v0_0.x(this) != v6) {
                    kotlin.l v0_3 = com.yunke.tts.LiveBroadcastTTSManager.b(this.this$0);
                    String v2_1 = com.yunke.tts.LiveBroadcastTTSManager.d(this.this$0);
                    com.yunke.tts.ITTSClient v3_1 = com.yunke.tts.LiveBroadcastTTSManager.e(this.this$0);
                    com.yunke.tts.ITTSClient$TTSConfig v4_1 = com.yunke.tts.LiveBroadcastTTSManager.f(this.this$0);
                    com.yunke.tts.ITTSClient$TTSConfig v7_2 = com.yunke.tts.ITTSClient$TTSConfig.copy$default(com.yunke.tts.LiveBroadcastTTSManager.a(this.this$0), com.yunke.tts.LiveBroadcastTTSManager.d(this.this$0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2046, 0);
                    this.label = 2;
                    if (v0_3.D(v2_1, v3_1, v4_1, v7_2, this) == v6) {
                        return v6;
                    }
                } else {
                    return v6;
                }
            } else {
                if (v0_4 == 1) {
                    kotlin.e.b(p23);
                } else {
                    if (v0_4 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.e.b(p23);
                    }
                }
            }
        } catch (kotlin.l v0_8) {
            String v2_5 = new Object[0];
            timber.log.Timber.a.f(v0_8, "TTS初始化失败", v2_5);
        }
        return kotlin.l.a;
    }
}
