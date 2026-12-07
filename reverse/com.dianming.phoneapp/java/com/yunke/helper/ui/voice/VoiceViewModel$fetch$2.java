package com.yunke.helper.ui.voice;
final class VoiceViewModel$fetch$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.voice.VoiceTab b;
    final synthetic int c;
    final synthetic com.yunke.helper.ui.voice.VoiceViewModel d;

    VoiceViewModel$fetch$2(com.yunke.helper.ui.voice.VoiceTab p1, int p2, com.yunke.helper.ui.voice.VoiceViewModel p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.voice.VoiceViewModel$fetch$2(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.VoiceViewModel$fetch$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p5);
            com.yunke.entity.YunkeDataEntity v5_2 = com.yunke.helper.ui.voice.VoiceViewModel$fetch$2$WhenMappings.a[this.b.ordinal()];
            if (v5_2 == 1) {
                int v1_0 = this.c;
                int v2_1 = com.yunke.helper.ui.voice.VoiceViewModel.e(this.d);
                this.a = 1;
                p5 = com.yunke.helper.ui.voice.VoiceApi.a.e(v1_0, v2_1, this);
                if (p5 != v0_0) {
                    return ((com.yunke.entity.YunkeDataEntity) p5);
                }
            } else {
                if (v5_2 != 2) {
                    throw new kotlin.NoWhenBranchMatchedException();
                } else {
                    int v1_2 = this.c;
                    int v3_1 = com.yunke.helper.ui.voice.VoiceViewModel.e(this.d);
                    this.a = 2;
                    p5 = com.yunke.helper.ui.voice.VoiceApi.a.c(v1_2, v3_1, this);
                    if (p5 != v0_0) {
                        return ((com.yunke.entity.YunkeDataEntity) p5);
                    }
                }
            }
            return v0_0;
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p5);
                return ((com.yunke.entity.YunkeDataEntity) p5);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p5);
                }
            }
        }
        return ((com.yunke.entity.YunkeDataEntity) p5);
    }
}
