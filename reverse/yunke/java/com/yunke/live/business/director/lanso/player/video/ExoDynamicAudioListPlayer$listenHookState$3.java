package com.yunke.live.business.director.lanso.player.video;
final class ExoDynamicAudioListPlayer$listenHookState$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer this$0;

    public ExoDynamicAudioListPlayer$listenHookState$3(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$3(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$3) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$3$invokeSuspend$$inlined$filter$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p5);
            com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$3$invokeSuspend$$inlined$filter$1 v1_0 = new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$3$invokeSuspend$$inlined$filter$1(com.yunke.live.business.c.a.b());
            String v5_2 = new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$3$a(this.this$0);
            this.label = 1;
            if (v1_0.collect(v5_2, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
            }
        }
        return kotlin.l.a;
    }
}
