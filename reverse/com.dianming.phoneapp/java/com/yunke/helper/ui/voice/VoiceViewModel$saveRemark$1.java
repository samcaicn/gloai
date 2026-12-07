package com.yunke.helper.ui.voice;
final class VoiceViewModel$saveRemark$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.voice.VoiceUiModel b;
    final synthetic String c;
    final synthetic com.yunke.helper.ui.voice.VoiceViewModel d;

    VoiceViewModel$saveRemark$1(com.yunke.helper.ui.voice.VoiceUiModel p1, String p2, com.yunke.helper.ui.voice.VoiceViewModel p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.voice.VoiceViewModel$saveRemark$1(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.VoiceViewModel$saveRemark$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast v1_2 = this.a;
        String v2_0 = 0;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(p9);
                com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast v1_1 = com.yunke.helper.ui.voice.VoiceViewModelKt.toBody$default(this.b, this.c, 0, 2, 0);
                this.a = 1;
                p9 = com.yunke.helper.ui.voice.VoiceApi.a.g(v1_1, this);
                if (p9 != v0_0) {
                    if (((com.yunke.entity.YunkeDataEntity) p9) != null) {
                        v2_0 = ((com.yunke.entity.YunkeDataEntity) p9).getCode();
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "10000")) {
                        Object v9_5 = com.yunke.helper.ui.voice.VoiceViewModel.f(this.d);
                        com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast v1_4 = new com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast("保存失败");
                        this.a = 2;
                        if (v9_5.send(v1_4, this) == v0_0) {
                            return v0_0;
                        }
                    } else {
                        com.yunke.helper.ui.voice.VoiceViewModel.p(this.d, this.b.q(), new com.yunke.helper.ui.voice.VoiceViewModel$saveRemark$1$1(this.c));
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 == 1) {
                    kotlin.ResultKt.throwOnFailure(p9);
                } else {
                    if (v1_2 == 2) {
                        kotlin.ResultKt.throwOnFailure(p9);
                    } else {
                        if (v1_2 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(p9);
                        }
                    }
                }
            }
        } catch (Exception) {
            Object v9_9 = com.yunke.helper.ui.voice.VoiceViewModel.f(this.d);
            com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast v1_8 = new com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast("当前网络异常");
            this.a = 3;
            if (v9_9.send(v1_8, this) == v0_0) {
                return v0_0;
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
