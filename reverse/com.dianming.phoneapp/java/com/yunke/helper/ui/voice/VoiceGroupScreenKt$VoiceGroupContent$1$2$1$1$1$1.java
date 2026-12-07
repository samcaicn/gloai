package com.yunke.helper.ui.voice;
final class VoiceGroupScreenKt$VoiceGroupContent$1$2$1$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic androidx.compose.foundation.pager.PagerState b;
    final synthetic int c;

    VoiceGroupScreenKt$VoiceGroupContent$1$2$1$1$1$1(androidx.compose.foundation.pager.PagerState p1, int p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$2$1$1$1$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$2$1$1$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        androidx.compose.foundation.pager.PagerState v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p9);
            androidx.compose.foundation.pager.PagerState v1_1 = this.b;
            int v2_1 = this.c;
            this.a = 1;
            if (androidx.compose.foundation.pager.PagerState.animateScrollToPage$default(v1_1, v2_1, 0, 0, this, 6, 0) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p9);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
