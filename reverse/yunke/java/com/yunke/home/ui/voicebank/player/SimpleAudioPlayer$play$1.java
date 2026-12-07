package com.yunke.home.ui.voicebank.player;
final class SimpleAudioPlayer$play$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic Integer $percent;
    final synthetic String $url;
    int label;
    final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer this$0;

    public SimpleAudioPlayer$play$1(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p1, String p2, Integer p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$url = p2;
        this.$percent = p3;
        super(2, p4);
        return;
    }

    public static synthetic void a(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p0, Integer p1, String p2, android.media.MediaPlayer p3)
    {
        com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$play$1.invokeSuspend$lambda$2(p0, p1, p2, p3);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p0, android.media.MediaPlayer p1)
    {
        com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$play$1.invokeSuspend$lambda$3(p0, p1);
        return;
    }

    private static final void invokeSuspend$lambda$2(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p1, Integer p2, String p3, android.media.MediaPlayer p4)
    {
        com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.g(p1, 1);
        p4.start();
        if (p2 != 0) {
            p1.m(p3, p2.intValue());
        }
        int v2_3 = com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.c(p1);
        if (v2_3 != 0) {
            v2_3.onStart();
            com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.a(p1).sendEmptyMessage(0);
        }
        return;
    }

    private static final void invokeSuspend$lambda$3(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p0, android.media.MediaPlayer p1)
    {
        int v1_0 = com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.c(p0);
        if (v1_0 != 0) {
            v1_0.onComplete();
        }
        com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.g(p0, 0);
        com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.a(p0).removeCallbacksAndMessages(0);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$play$1(this.this$0, this.$url, this.$percent, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.voicebank.player.SimpleAudioPlayer$play$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v4_1 = new IllegalStateException;
            v4_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_1;
        } else {
            kotlin.e.b(p5);
            com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(this.this$0).reset();
            com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(this.this$0).setOnPreparedListener(new com.yunke.home.ui.voicebank.player.a(this.this$0, this.$percent, this.$url));
            Exception v5_5 = com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.c(this.this$0);
            if (v5_5 != null) {
                v5_5.b();
            }
            com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(this.this$0).setOnCompletionListener(new com.yunke.home.ui.voicebank.player.b(this.this$0));
            try {
                com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(this.this$0).setDataSource(this.$url);
                com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(this.this$0).prepareAsync();
            } catch (Exception v5_13) {
                timber.log.Timber.a.b(v5_13);
                kotlin.l v4_3 = com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.c(this.this$0);
                if (v4_3 == null) {
                } else {
                    v4_3.c(v5_13);
                }
            }
            return kotlin.l.a;
        }
    }
}
