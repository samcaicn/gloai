package com.yunke.live.business.director.studio.player;
final class StudioExoVideoPlayer$handlePlaybackStateChange$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.studio.player.StudioExoVideoPlayer this$0;

    public StudioExoVideoPlayer$handlePlaybackStateChange$1$1(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$handlePlaybackStateChange$1$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.studio.player.StudioExoVideoPlayer$handlePlaybackStateChange$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_6 = new IllegalStateException;
            v1_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_6;
        } else {
            kotlin.e.b(p2);
            String v2_1 = com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.C(this.this$0);
            if (v2_1 != null) {
                kotlin.l v1_2 = com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.C(this.this$0);
                if (v1_2 == null) {
                    return kotlin.l.a;
                } else {
                    v2_1.seekToDefaultPosition(v1_2.getCurrentMediaItemIndex());
                }
            }
            return kotlin.l.a;
        }
    }
}
