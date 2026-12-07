package com.yunke.tts;
final class ExoPlayerAudioPlayer$playWithResult$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic byte[] $audioData;
    final synthetic j4.l $onCompletion;
    int label;
    final synthetic com.yunke.tts.ExoPlayerAudioPlayer this$0;

    public ExoPlayerAudioPlayer$playWithResult$1(com.yunke.tts.ExoPlayerAudioPlayer p1, byte[] p2, j4.l p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$audioData = p2;
        this.$onCompletion = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.tts.ExoPlayerAudioPlayer$playWithResult$1(this.this$0, this.$audioData, this.$onCompletion, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.ExoPlayerAudioPlayer$playWithResult$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        byte[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        try {
            if (v1 == 0) {
                kotlin.e.b(p4);
                Boolean v4_7 = this.this$0;
                this.label = 1;
                if (com.yunke.tts.ExoPlayerAudioPlayer.e(v4_7, this) != v0_0) {
                    com.yunke.tts.ExoPlayerAudioPlayer.k(this.this$0, this.$audioData);
                } else {
                    return v0_0;
                }
            } else {
                if (v1 != 1) {
                    kotlin.l v3_1 = new IllegalStateException;
                    v3_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v3_1;
                } else {
                    kotlin.e.b(p4);
                }
            }
        } catch (Exception) {
            com.yunke.tts.ExoPlayerAudioPlayer.n(this.this$0, com.yunke.tts.ITTSAudioPlayer$PlayerState.ERROR);
            com.yunke.tts.ExoPlayerAudioPlayer.f(this.this$0);
            kotlin.l v3_2 = this.$onCompletion;
            if (v3_2 != null) {
                v3_2.invoke(d4.a.a(0));
            }
        }
        return kotlin.l.a;
    }
}
