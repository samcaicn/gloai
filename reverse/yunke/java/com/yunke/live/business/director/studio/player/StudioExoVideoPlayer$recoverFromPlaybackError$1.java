package com.yunke.live.business.director.studio.player;
final class StudioExoVideoPlayer$recoverFromPlaybackError$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic androidx.media3.common.PlaybackException $error;
    int label;
    final synthetic com.yunke.live.business.director.studio.player.StudioExoVideoPlayer this$0;

    public StudioExoVideoPlayer$recoverFromPlaybackError$1(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p1, androidx.media3.common.PlaybackException p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$error = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$recoverFromPlaybackError$1(this.this$0, this.$error, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$recoverFromPlaybackError$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        int v2 = 1;
        if (v1_0 == null) {
            kotlin.e.b(p6);
            com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.L(this.this$0);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(300, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        if (com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.I(this.this$0)) {
            androidx.media3.exoplayer.ExoPlayer v6_5 = this.$error;
            if ((v6_5 == null) || (v6_5.errorCode != 4001)) {
                v2 = 0;
            }
            if (v2 != 0) {
                Object[] v0_2 = new Object[0];
                timber.log.Timber.a.v("VideoPlayer").k("检测到解码器初始化失败，将使用软件解码器重试", v0_2);
            }
            com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.x(this.this$0, v2);
            androidx.media3.exoplayer.ExoPlayer v6_11 = com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.C(this.this$0);
            if (v6_11 != null) {
                v6_11.setShuffleModeEnabled(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.B(this.this$0));
            }
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }
}
