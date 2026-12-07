package com.yunke.live.business.director.lanso.player.video;
public final class ExoDynamicAudioListPlayer$listenHookState$3$invokeSuspend$$inlined$filter$1$2 implements kotlinx.coroutines.flow.d {
    final synthetic kotlinx.coroutines.flow.d $this_unsafeFlow;

    public ExoDynamicAudioListPlayer$listenHookState$3$invokeSuspend$$inlined$filter$1$2(kotlinx.coroutines.flow.d p1)
    {
        this.$this_unsafeFlow = p1;
        return;
    }

    public final Object emit(Object p5, kotlin.coroutines.c p6)
    {
        com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$3$invokeSuspend$$inlined$filter$1$2$1 v0_2;
        if (!(p6 instanceof com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$3$invokeSuspend$$inlined$filter$1$2$1)) {
            v0_2 = new com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$3$invokeSuspend$$inlined$filter$1$2$1(this, p6);
        } else {
            v0_2 = ((com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$3$invokeSuspend$$inlined$filter$1$2$1) p6);
            Object v1_2 = ((com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$3$invokeSuspend$$inlined$filter$1$2$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer$listenHookState$3$invokeSuspend$$inlined$filter$1$2$1) p6).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.api.live.model.AudioInfo v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v6_1);
            kotlin.l v4_1 = this.$this_unsafeFlow;
            if (((com.yunke.api.live.model.AudioInfo) p5) != null) {
                v0_2.label = 1;
                if (v4_1.emit(p5, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v4_3 = new IllegalStateException;
                v4_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_3;
            } else {
                kotlin.e.b(v6_1);
            }
        }
        return kotlin.l.a;
    }
}
