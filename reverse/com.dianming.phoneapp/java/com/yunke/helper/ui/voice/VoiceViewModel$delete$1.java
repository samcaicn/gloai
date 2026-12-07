package com.yunke.helper.ui.voice;
final class VoiceViewModel$delete$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.voice.VoiceUiModel b;
    final synthetic com.yunke.helper.ui.voice.VoiceViewModel c;

    VoiceViewModel$delete$1(com.yunke.helper.ui.voice.VoiceUiModel p1, com.yunke.helper.ui.voice.VoiceViewModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.voice.VoiceViewModel$delete$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.VoiceViewModel$delete$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v0_2 = this.a;
        if (!v0_2) {
            kotlin.ResultKt.throwOnFailure(p12);
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.b.t(), "2")) || (this.b.u())) {
                boolean v0_4 = this.b.m();
                this.a = 1;
                p12 = com.yunke.helper.ui.voice.VoiceApi.a.b(v0_4, this);
                if (p12 != v1) {
                    if (((com.yunke.entity.YunkeStatusEntity) p12) == null) {
                        kotlinx.coroutines.flow.MutableStateFlow v12_14 = com.yunke.helper.ui.voice.VoiceViewModel.f(this.c);
                        boolean v0_8 = new com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast("删除失败，请重试");
                        this.a = 2;
                        if (v12_14.send(v0_8, this) == v1) {
                            return v1;
                        }
                    } else {
                        com.yunke.helper.ui.voice.VoiceViewModel.l(this.c, this.b.q());
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) com.yunke.helper.ui.voice.VoiceViewModel.g(this.c).getValue()).k(), this.b.q())) {
                            com.yunke.common.utils.u.g().r();
                            kotlinx.coroutines.flow.MutableStateFlow v12_25 = com.yunke.helper.ui.voice.VoiceViewModel.g(this.c);
                            do {
                                boolean v0_13 = v12_25.getValue();
                            } while(!v12_25.compareAndSet(v0_13, com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v0_13), 0, 0, 0, 0, 0, 27, 0)));
                        }
                    }
                } else {
                    return v1;
                }
            } else {
                com.yunke.helper.ui.voice.VoiceViewModel.l(this.c, this.b.q());
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v0_2 == 1) {
                kotlin.ResultKt.throwOnFailure(p12);
            } else {
                if (v0_2 == 2) {
                    kotlin.ResultKt.throwOnFailure(p12);
                } else {
                    if (v0_2 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p12);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
