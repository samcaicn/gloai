package com.yunke.live.business.director.lanso.player.video;
final class ExoDynamicAudioListPlayer$listenHookState$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer this$0;

    public ExoDynamicAudioListPlayer$listenHookState$1(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$1$a v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p5);
            String v5_3 = com.yunke.live.business.HeadsetDetectionManager.a.c();
            com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$1$a v1_0 = new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$1$a(this.this$0);
            this.label = 1;
            if (v5_3.collect(v1_0, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p5);
            } else {
                kotlin.KotlinNothingValueException v4_3 = new IllegalStateException;
                v4_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_3;
            }
        }
        kotlin.KotlinNothingValueException v4_2 = new kotlin.KotlinNothingValueException;
        v4_2();
        throw v4_2;
    }
}
