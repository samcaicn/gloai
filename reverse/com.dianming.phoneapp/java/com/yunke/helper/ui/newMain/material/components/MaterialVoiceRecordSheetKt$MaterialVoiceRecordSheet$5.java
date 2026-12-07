package com.yunke.helper.ui.newMain.material.components;
final class MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$5 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    int b;
    private synthetic Object c;
    final synthetic com.yunke.helper.utils.AudioRecorderHelper d;
    final synthetic androidx.compose.runtime.MutableState e;
    final synthetic androidx.compose.runtime.MutableState f;
    final synthetic androidx.compose.runtime.MutableState g;
    final synthetic androidx.compose.runtime.MutableState h;

    MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$5(com.yunke.helper.utils.AudioRecorderHelper p1, androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3, androidx.compose.runtime.MutableState p4, androidx.compose.runtime.MutableState p5, kotlin.coroutines.Continuation p6)
    {
        this.d = p1;
        this.e = p2;
        this.f = p3;
        this.g = p4;
        this.h = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$5 v0_1 = new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$5(this.d, this.e, this.f, this.g, this.h, p9);
        v0_1.c = p8;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$5) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        int v1_1;
        IllegalStateException v3_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_2 = this.b;
        if (v1_2 == 0) {
            kotlin.ResultKt.throwOnFailure(p7);
            if (com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$4(this.e) != com.yunke.helper.ui.newMain.material.components.VoicePhase.b) {
                v1_1 = 0;
            } else {
                v1_1 = 1;
            }
            v3_1 = ((kotlinx.coroutines.CoroutineScope) this.c);
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_1 = this.a;
                v3_1 = ((kotlinx.coroutines.CoroutineScope) this.c);
                kotlin.ResultKt.throwOnFailure(p7);
            }
        }
        while (((v1_1 != 0) || (com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$10(this.f))) && (kotlinx.coroutines.CoroutineScopeKt.isActive(v3_1))) {
            long v4_0;
            Object v7_8;
            if (v1_1 == 0) {
                v7_8 = com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$13(this.g);
                v4_0 = 1077936128;
            } else {
                v7_8 = this.d.d();
                v4_0 = 1073741824;
            }
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$17(this.h, com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$randomBars((v7_8 * v4_0)));
            this.c = v3_1;
            this.a = v1_1;
            this.b = 1;
            if (kotlinx.coroutines.DelayKt.delay(100, this) == v0_0) {
                return v0_0;
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
