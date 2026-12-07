package com.yunke.helper.ui.voice;
final class VoiceViewModel$toggleCollect$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.voice.VoiceUiModel b;
    final synthetic int c;
    final synthetic com.yunke.helper.ui.voice.VoiceViewModel d;

    VoiceViewModel$toggleCollect$1(com.yunke.helper.ui.voice.VoiceUiModel p1, int p2, com.yunke.helper.ui.voice.VoiceViewModel p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.voice.VoiceViewModel$toggleCollect$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.VoiceViewModel$toggleCollect$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.voice.VoiceViewModel$toggleCollect$1$2 v1_1 = this.a;
        int v2_0 = 0;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(p14);
                com.yunke.helper.ui.voice.VoiceViewModel$toggleCollect$1$2 v1_0 = com.yunke.helper.ui.voice.VoiceViewModelKt.toBody$default(this.b, 0, this.c, 1, 0);
                this.a = 1;
                p14 = com.yunke.helper.ui.voice.VoiceApi.a.g(v1_0, this);
                if (p14 != v0_0) {
                    if (((com.yunke.entity.YunkeDataEntity) p14) != null) {
                        v2_0 = ((com.yunke.entity.YunkeDataEntity) p14).getCode();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "10000")) {
                        if (this.c != 2) {
                            com.yunke.helper.ui.voice.VoiceViewModel.p(this.d, this.b.q(), com.yunke.helper.ui.voice.VoiceViewModel$toggleCollect$1$2.a);
                            com.yunke.helper.ui.voice.VoiceViewModel.m(this.d, this.b.q());
                        } else {
                            com.yunke.helper.ui.voice.VoiceViewModel.p(this.d, this.b.q(), com.yunke.helper.ui.voice.VoiceViewModel$toggleCollect$1$1.a);
                            com.yunke.helper.ui.voice.VoiceViewModel.h(this.d, com.yunke.helper.ui.voice.VoiceUiModel.l(this.b, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 887, 0));
                        }
                    } else {
                        com.yunke.helper.ui.voice.VoiceViewModel v14_10 = com.yunke.helper.ui.voice.VoiceViewModel.f(this.d);
                        com.yunke.helper.ui.voice.VoiceViewModel$toggleCollect$1$2 v1_6 = new com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast("操作失败，请重试");
                        this.a = 2;
                        if (v14_10.send(v1_6, this) != v0_0) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            return v0_0;
                        }
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.ResultKt.throwOnFailure(p14);
                } else {
                    if (v1_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p14);
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }
}
