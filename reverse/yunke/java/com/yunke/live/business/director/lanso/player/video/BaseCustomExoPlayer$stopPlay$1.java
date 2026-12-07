package com.yunke.live.business.director.lanso.player.video;
final class BaseCustomExoPlayer$stopPlay$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer this$0;

    public BaseCustomExoPlayer$stopPlay$1(com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$stopPlay$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer$stopPlay$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            try {
                Throwable v2_1 = this.this$0.k();
            } catch (Throwable v2_2) {
                timber.log.Timber.a.s(v2_2);
                com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer.a(this.this$0);
                return kotlin.l.a;
            }
            if (v2_1 == null) {
                com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer.a(this.this$0);
                return kotlin.l.a;
            } else {
                v2_1.stop();
                com.yunke.live.business.director.lanso.player.video.BaseCustomExoPlayer.a(this.this$0);
                return kotlin.l.a;
            }
        }
    }
}
