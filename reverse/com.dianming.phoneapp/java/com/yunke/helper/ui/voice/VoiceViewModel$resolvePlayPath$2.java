package com.yunke.helper.ui.voice;
final class VoiceViewModel$resolvePlayPath$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.voice.VoiceUiModel b;

    VoiceViewModel$resolvePlayPath$2(com.yunke.helper.ui.voice.VoiceUiModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.voice.VoiceViewModel$resolvePlayPath$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.VoiceViewModel$resolvePlayPath$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            if (this.b.v()) {
                if (new java.io.File(this.b.q()).exists()) {
                    String v0_4 = this.b.q();
                    StringBuilder v1_1 = new StringBuilder();
                    v1_1.append(v0_4);
                    v1_1.append(".mp3");
                    if (!new java.io.File(v1_1.toString()).exists()) {
                        String v4_10 = this.b.q();
                        StringBuilder v1_4 = this.b.q();
                        StringBuilder v2_1 = new StringBuilder();
                        v2_1.append(v1_4);
                        v2_1.append(".mp3");
                        com.fulongbin.decoder.Silk.c(v4_10, v2_1.toString());
                    }
                    String v4_13 = this.b.q();
                    StringBuilder v1_7 = new StringBuilder();
                    v1_7.append(v4_13);
                    v1_7.append(".mp3");
                    return v1_7.toString();
                } else {
                    return 0;
                }
            } else {
                return this.b.q();
            }
        }
    }
}
