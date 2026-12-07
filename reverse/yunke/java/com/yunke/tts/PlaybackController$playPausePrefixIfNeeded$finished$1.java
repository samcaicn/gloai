package com.yunke.tts;
final class PlaybackController$playPausePrefixIfNeeded$finished$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $prefixText;
    int label;
    final synthetic com.yunke.tts.PlaybackController this$0;

    public PlaybackController$playPausePrefixIfNeeded$finished$1(com.yunke.tts.PlaybackController p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$prefixText = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$finished$1(this.this$0, this.$prefixText, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$finished$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        com.yunke.tts.PlaybackController$playPausePrefixIfNeeded$finished$1 v9;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p13);
            com.yunke.tts.TTSSynthesisScheduler v4 = com.yunke.tts.PlaybackController.i(this.this$0);
            String v5 = this.$prefixText;
            String v6 = com.yunke.tts.PlaybackController.f(this.this$0);
            String v7 = com.yunke.tts.PlaybackController.g(this.this$0);
            this.label = 1;
            v9 = this;
            p13 = com.yunke.tts.TTSSynthesisScheduler.t(v4, v5, v6, v7, 0, this, 8, 0);
            if (p13 != v0) {
                Boolean v12_2 = com.yunke.tts.PlaybackController.h(v9.this$0);
                String v13_4 = ((com.yunke.tts.TTSSynthesisScheduler$c) p13).a();
                String v1_2 = com.yunke.tts.PlaybackController.e(v9.this$0);
                v9.label = 2;
                if (v12_2.c(v13_4, v1_2, v9) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_0 == 1) {
                kotlin.e.b(p13);
                v9 = this;
            } else {
                if (v1_0 != 2) {
                    Boolean v12_4 = new IllegalStateException;
                    v12_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_4;
                } else {
                    kotlin.e.b(p13);
                }
            }
        }
        return d4.a.a(1);
    }
}
