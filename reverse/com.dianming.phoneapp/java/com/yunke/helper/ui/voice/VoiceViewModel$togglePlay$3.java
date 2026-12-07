package com.yunke.helper.ui.voice;
final class VoiceViewModel$togglePlay$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.voice.VoiceViewModel b;
    final synthetic com.yunke.helper.ui.voice.VoiceUiModel c;
    final synthetic com.yunke.common.utils.u d;
    final synthetic android.content.Context e;

    VoiceViewModel$togglePlay$3(com.yunke.helper.ui.voice.VoiceViewModel p1, com.yunke.helper.ui.voice.VoiceUiModel p2, com.yunke.common.utils.u p3, android.content.Context p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.ui.voice.VoiceViewModel$togglePlay$3(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.VoiceViewModel$togglePlay$3) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        com.yunke.helper.ui.voice.VoiceViewModel$togglePlay$3$2 v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p12);
            Object v12_13 = this.b;
            com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast v1_6 = this.c;
            this.a = 1;
            p12 = com.yunke.helper.ui.voice.VoiceViewModel.n(v12_13, v1_6, this);
            if (p12 != v0_0) {
                if (((String) p12) != null) {
                    this.d.j(this.e, ((String) p12));
                    this.d.p(new com.yunke.helper.ui.voice.VoiceViewModel$togglePlay$3$2(this.b, this.c));
                    return kotlin.Unit.INSTANCE;
                } else {
                    com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast v1_3 = com.yunke.helper.ui.voice.VoiceViewModel.g(this.b);
                    do {
                        Object v12_5 = v1_3.getValue();
                    } while(!v1_3.compareAndSet(v12_5, com.yunke.helper.ui.voice.VoiceViewModel$UiState.g(((com.yunke.helper.ui.voice.VoiceViewModel$UiState) v12_5), 0, 0, 0, 0, 0, 27, 0)));
                    Object v12_8 = com.yunke.helper.ui.voice.VoiceViewModel.f(this.b);
                    com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast v1_5 = new com.yunke.helper.ui.voice.VoiceUiEvent$ShowToast("文件异常，请重新录制");
                    this.a = 2;
                    if (v12_8.send(v1_5, this) == v0_0) {
                        return v0_0;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(p12);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p12);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
