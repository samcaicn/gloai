package com.yunke.home.ui.voicebank.player;
final class SimpleAudioPlayer$seekToAndPlay$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $percent;
    final synthetic String $url;
    int label;
    final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer this$0;

    public SimpleAudioPlayer$seekToAndPlay$1(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p1, String p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$url = p2;
        this.$percent = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$seekToAndPlay$1(this.this$0, this.$url, this.$percent, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$seekToAndPlay$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Throwable v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            if ((!com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.e(this.this$0)) || (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.d(this.this$0), this.$url))) {
                this.this$0.k(this.$url, d4.a.c(this.$percent));
            } else {
                Throwable v1_4 = this.this$0;
                try {
                    com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(v1_4).seekTo(((int) (((float) (com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(this.this$0).getDuration() * this.$percent)) / 1120403456)));
                    com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(v1_4).start();
                } catch (Throwable v1_6) {
                    timber.log.Timber.a.s(v1_6);
                }
            }
            return kotlin.l.a;
        }
    }
}
