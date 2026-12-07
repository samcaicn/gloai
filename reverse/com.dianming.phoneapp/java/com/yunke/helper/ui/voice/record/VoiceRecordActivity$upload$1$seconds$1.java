package com.yunke.helper.ui.voice.record;
final class VoiceRecordActivity$upload$1$seconds$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.voice.record.VoiceRecordActivity b;

    VoiceRecordActivity$upload$1$seconds$1(com.yunke.helper.ui.voice.record.VoiceRecordActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.voice.record.VoiceRecordActivity$upload$1$seconds$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.record.VoiceRecordActivity$upload$1$seconds$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            Integer v2_1 = com.yunke.helper.ui.voice.record.VoiceRecordActivity.M(this.b);
            if (v2_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
                v2_1 = 0;
            }
            Integer v2_6;
            Integer v2_4 = com.yunke.helper.ui.VoiceUtils.p(v2_1.getAbsolutePath());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "voiceLength(recordedFile.absolutePath)");
            Integer v2_5 = kotlin.text.StringsKt.toIntOrNull(v2_4);
            if (v2_5 == null) {
                v2_6 = 0;
            } else {
                v2_6 = v2_5.intValue();
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(v2_6);
        }
    }
}
