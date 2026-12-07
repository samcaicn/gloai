package com.yunke.live.business.director.lanso.player.video;
final class CustomExoVideoPlayer$handleAudioTrackNotFoundError$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer this$0;

    public CustomExoVideoPlayer$handleAudioTrackNotFoundError$1(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$handleAudioTrackNotFoundError$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$handleAudioTrackNotFoundError$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p6);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(1000, this) == v0) {
                return v0;
            }
        } else {
            if (v1 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer.f0(this.this$0, 0, 1, 0);
        return kotlin.l.a;
    }
}
