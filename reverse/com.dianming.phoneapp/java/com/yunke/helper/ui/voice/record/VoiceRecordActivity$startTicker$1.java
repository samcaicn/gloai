package com.yunke.helper.ui.voice.record;
final class VoiceRecordActivity$startTicker$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.voice.record.VoiceRecordActivity c;

    VoiceRecordActivity$startTicker$1(com.yunke.helper.ui.voice.record.VoiceRecordActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.voice.record.VoiceRecordActivity$startTicker$1 v0_1 = new com.yunke.helper.ui.voice.record.VoiceRecordActivity$startTicker$1(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.record.VoiceRecordActivity$startTicker$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        kotlinx.coroutines.CoroutineScope v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.CoroutineScope v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            v1_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
                kotlin.ResultKt.throwOnFailure(p10);
            }
        }
        while (kotlinx.coroutines.CoroutineScopeKt.isActive(v1_1)) {
            Object v10_6 = com.yunke.helper.ui.voice.record.VoiceRecordActivity.K(this.c);
            long v3_1 = com.yunke.helper.ui.voice.record.VoiceRecordActivity.N(this.c);
            if (v3_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recorder");
                v3_1 = 0;
            }
            v10_6.setValue(kotlin.coroutines.jvm.internal.Boxing.boxFloat(kotlin.ranges.RangesKt.coerceIn((v3_1.d() * 1073741824), 0, 1065353216)));
            long v3_9 = ((System.currentTimeMillis() - com.yunke.helper.ui.voice.record.VoiceRecordActivity.L(this.c)) / ((long) 1000));
            Object v10_10 = com.yunke.helper.ui.voice.record.VoiceRecordActivity.J(this.c);
            long v3_14 = String.format("%02d:%02d", java.util.Arrays.copyOf(new Object[] {kotlin.coroutines.jvm.internal.Boxing.boxLong((v3_9 / ((long) 60))), kotlin.coroutines.jvm.internal.Boxing.boxLong((v3_9 % ((long) 60)))}), 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_14, "format(format, *args)");
            v10_10.setValue(v3_14);
            this.b = v1_1;
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(100, this) == v0_0) {
                return v0_0;
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
