package com.yunke.live.business.director.lanso.player.video;
final class BaseCustomExoPlayer$applyPlaybackParameters$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic androidx.media3.exoplayer.ExoPlayer $player;
    int label;
    final synthetic com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer this$0;

    public BaseCustomExoPlayer$applyPlaybackParameters$1(com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer p1, androidx.media3.exoplayer.ExoPlayer p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$player = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$applyPlaybackParameters$1(this.this$0, this.$player, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$applyPlaybackParameters$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v5_4 = new IllegalStateException;
            v5_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_4;
        } else {
            kotlin.e.b(p6);
            try {
                this.$player.setPlaybackParameters(new androidx.media3.common.PlaybackParameters(this.this$0.g(), this.this$0.f()));
                String v1_4 = timber.log.Timber.a.v("BaseCustomExoPlayer");
                Object[] v2_4 = this.this$0.g();
                kotlin.l v5_2 = this.this$0.f();
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("应用播放参数成功 - 速度: ");
                v3_3.append(v2_4);
                v3_3.append("x, 音调: ");
                v3_3.append(v5_2);
                v3_3.append("x");
                Object[] v2_6 = new Object[0];
                v1_4.a(v3_3.toString(), v2_6);
            } catch (kotlin.l v5_6) {
                Object[] v6_1 = new Object[0];
                timber.log.Timber.a.v("BaseCustomExoPlayer").f(v5_6, "应用播放参数失败", v6_1);
            }
            return kotlin.l.a;
        }
    }
}
