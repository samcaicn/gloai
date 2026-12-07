package com.yunke.live.business.director.lanso.player.video;
final class CustomExoVideoPlayer$startPlay$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer this$0;

    public CustomExoVideoPlayer$startPlay$1(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$startPlay$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer$startPlay$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_2 = new IllegalStateException;
            v2_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_2;
        } else {
            kotlin.e.b(p3);
            com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer.R(this.this$0, 0, 1, 0);
            return kotlin.l.a;
        }
    }
}
