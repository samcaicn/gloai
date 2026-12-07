package com.yunke.helper.ui.voice;
final class VoiceListScreenKt$VoiceListScreen$5 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.voice.VoiceListState b;
    final synthetic boolean c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic androidx.compose.runtime.State e;

    VoiceListScreenKt$VoiceListScreen$5(com.yunke.helper.ui.voice.VoiceListState p1, boolean p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.State p4, kotlin.coroutines.Continuation p5)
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
        return new com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$5(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$5) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            if ((com.yunke.helper.ui.voice.VoiceListScreenKt.access$VoiceListScreen$lambda$8(this.e)) && ((!((com.yunke.helper.ui.voice.VoiceListState$Content) this.b).e()) && (!this.c))) {
                this.d.invoke();
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
