package com.yunke.tts;
final class TTSAudioPlayer$play$1$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic Exception $e;
    final synthetic j4.a $onCompletion;
    int label;
    final synthetic com.yunke.tts.TTSAudioPlayer this$0;

    public TTSAudioPlayer$play$1$2(com.yunke.tts.TTSAudioPlayer p1, Exception p2, j4.a p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$e = p2;
        this.$onCompletion = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.tts.TTSAudioPlayer$play$1$2(this.this$0, this.$e, this.$onCompletion, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.TTSAudioPlayer$play$1$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            int v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            com.yunke.tts.TTSAudioPlayer.e(this.this$0);
            int v1_1 = this.$onCompletion;
            if (v1_1 == 0) {
                return 0;
            } else {
                v1_1.invoke();
                return kotlin.l.a;
            }
        }
    }
}
