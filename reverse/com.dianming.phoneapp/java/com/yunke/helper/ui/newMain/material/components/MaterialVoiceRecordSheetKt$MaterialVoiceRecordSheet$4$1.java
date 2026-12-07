package com.yunke.helper.ui.newMain.material.components;
final class MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$4$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic androidx.compose.runtime.MutableState c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic androidx.compose.runtime.MutableState e;

    MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$4$1(androidx.compose.runtime.MutableState p1, androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3, kotlin.coroutines.Continuation p4)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$4$1 v0_1 = new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$4$1(this.c, this.d, this.e, p6);
        v0_1.b = p5;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$4$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlinx.coroutines.CoroutineScope v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.CoroutineScope v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p8);
            v1_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_1 = ((kotlinx.coroutines.CoroutineScope) this.b);
                kotlin.ResultKt.throwOnFailure(p8);
            }
        }
        while ((com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$4(this.c) == com.yunke.helper.ui.newMain.material.components.VoicePhase.b) && (kotlinx.coroutines.CoroutineScopeKt.isActive(v1_1))) {
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$8(this.e, (System.currentTimeMillis() - com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$22(this.d)));
            this.b = v1_1;
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(50, this) == v0_0) {
                return v0_0;
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
