package com.yunke.tts;
final class ExoPlayerAudioPlayer$playAndAwait$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic byte[] $audioData;
    final synthetic String $format;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final synthetic com.yunke.tts.ExoPlayerAudioPlayer this$0;

    public ExoPlayerAudioPlayer$playAndAwait$2(com.yunke.tts.ExoPlayerAudioPlayer p1, byte[] p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$audioData = p2;
        this.$format = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.tts.ExoPlayerAudioPlayer$playAndAwait$2(this.this$0, this.$audioData, this.$format, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.ExoPlayerAudioPlayer$playAndAwait$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        byte[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p7);
            String v7_3 = this.this$0;
            Object v1_4 = this.$audioData;
            String v3 = this.$format;
            this.L$0 = v7_3;
            this.L$1 = v1_4;
            this.L$2 = v3;
            this.label = 1;
            kotlinx.coroutines.n v4_1 = new kotlinx.coroutines.n(kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.c(this), 1);
            v4_1.initCancellability();
            com.yunke.tts.ExoPlayerAudioPlayer.l(v7_3, v1_4, v3, new com.yunke.tts.ExoPlayerAudioPlayer$playAndAwait$2$1$1(v4_1));
            v4_1.invokeOnCancellation(new com.yunke.tts.ExoPlayerAudioPlayer$playAndAwait$2$1$2(v7_3));
            String v7_1 = v4_1.getResult();
            if (v7_1 == kotlin.coroutines.intrinsics.a.e()) {
                d4.f.c(this);
            }
            if (v7_1 != v0_0) {
                return v7_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                IllegalStateException v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                byte[] v0 = ((byte[]) this.L$1);
                kotlin.e.b(p7);
                return p7;
            }
        }
    }
}
