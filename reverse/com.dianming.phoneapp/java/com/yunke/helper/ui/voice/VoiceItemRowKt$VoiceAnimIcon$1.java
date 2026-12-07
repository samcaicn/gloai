package com.yunke.helper.ui.voice;
final class VoiceItemRowKt$VoiceAnimIcon$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.util.List b;
    final synthetic androidx.compose.runtime.MutableState c;

    VoiceItemRowKt$VoiceAnimIcon$1(java.util.List p1, androidx.compose.runtime.MutableState p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceAnimIcon$1(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceAnimIcon$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_3 = this.a;
        if (v1_3 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
        } else {
            if (v1_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
                androidx.compose.runtime.MutableState v6_1 = this.c;
                com.yunke.helper.ui.voice.VoiceItemRowKt.access$VoiceAnimIcon$lambda$21(v6_1, ((com.yunke.helper.ui.voice.VoiceItemRowKt.access$VoiceAnimIcon$lambda$20(v6_1) + 1) % this.b.size()));
            }
        }
        this.a = 1;
        if (kotlinx.coroutines.DelayKt.delay(500, this) != v0_0) {
        } else {
            return v0_0;
        }
    }
}
