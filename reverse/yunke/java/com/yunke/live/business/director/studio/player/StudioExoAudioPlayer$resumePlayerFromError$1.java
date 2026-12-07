package com.yunke.live.business.director.studio.player;
final class StudioExoAudioPlayer$resumePlayerFromError$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.studio.player.StudioExoAudioPlayer this$0;

    public StudioExoAudioPlayer$resumePlayerFromError$1(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$resumePlayerFromError$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.player.StudioExoAudioPlayer$resumePlayerFromError$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_1 = new IllegalStateException;
            v2_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_1;
        } else {
            kotlin.e.b(p3);
            String v3_1 = com.yunke.live.business.director.studio.player.StudioExoAudioPlayer.y(this.this$0);
            try {
                com.yunke.live.business.director.studio.player.StudioExoAudioPlayer v0_2 = com.yunke.live.business.director.studio.player.StudioExoAudioPlayer.z(this.this$0);
            } catch (com.yunke.live.business.director.studio.player.StudioExoAudioPlayer v0_3) {
                timber.log.Timber.a.s(v0_3);
                try {
                    com.yunke.live.business.director.studio.player.StudioExoAudioPlayer v0_5 = com.yunke.live.business.director.studio.player.StudioExoAudioPlayer.z(this.this$0);
                } catch (com.yunke.live.business.director.studio.player.StudioExoAudioPlayer v0_6) {
                    timber.log.Timber.a.s(v0_6);
                    com.yunke.live.business.director.studio.player.StudioExoAudioPlayer.G(this.this$0, 0);
                    com.yunke.live.business.director.studio.player.StudioExoAudioPlayer.w(this.this$0);
                    kotlin.l v2_3 = com.yunke.live.business.director.studio.player.StudioExoAudioPlayer.z(this.this$0);
                    if (v2_3 != null) {
                        v2_3.setShuffleModeEnabled(v3_1);
                    }
                    return kotlin.l.a;
                }
                if (v0_5 == null) {
                } else {
                    v0_5.release();
                }
            }
            if (v0_2 == null) {
            } else {
                v0_2.stop();
            }
        }
    }
}
