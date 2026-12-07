package com.yunke.home.ui.voicebank.player;
final class SimpleAudioPlayer$pause$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer this$0;

    public SimpleAudioPlayer$pause$1(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$pause$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$pause$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            if (com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(this.this$0).isPlaying()) {
                com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.a(this.this$0).removeCallbacksAndMessages(0);
                com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(this.this$0).pause();
                kotlin.l v1_2 = com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.c(this.this$0);
                if (v1_2 != null) {
                    v1_2.onStop();
                }
            }
            return kotlin.l.a;
        }
    }
}
