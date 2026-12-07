package com.yunke.tts;
final class TTSAudioPlayer$play$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic j4.a $onCompletion;
    int label;

    public TTSAudioPlayer$play$1$1(j4.a p1, kotlin.coroutines.c p2)
    {
        this.$onCompletion = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.tts.TTSAudioPlayer$play$1$1(this.$onCompletion, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.TTSAudioPlayer$play$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            int v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            int v1_4 = this.$onCompletion;
            if (v1_4 == 0) {
                return 0;
            } else {
                v1_4.invoke();
                return kotlin.l.a;
            }
        }
    }
}
