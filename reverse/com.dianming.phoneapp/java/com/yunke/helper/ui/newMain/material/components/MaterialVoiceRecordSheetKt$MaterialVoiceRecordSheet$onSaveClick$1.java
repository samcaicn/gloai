package com.yunke.helper.ui.newMain.material.components;
final class MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onSaveClick$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic kotlin.jvm.functions.Function2 a;
    final synthetic java.io.File b;
    final synthetic androidx.compose.runtime.MutableState c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic androidx.compose.runtime.MutableState e;
    final synthetic androidx.compose.runtime.MutableState f;

    MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$onSaveClick$1(kotlin.jvm.functions.Function2 p1, java.io.File p2, androidx.compose.runtime.MutableState p3, androidx.compose.runtime.MutableState p4, androidx.compose.runtime.MutableState p5, androidx.compose.runtime.MutableState p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        if ((com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$4(this.c) == com.yunke.helper.ui.newMain.material.components.VoicePhase.c) && (!com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$10(this.d))) {
            com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$20(this.e, 1);
            kotlin.jvm.functions.Function2 v0_1 = this.a;
            String v1_2 = this.b.getAbsolutePath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "recordFile.absolutePath");
            v0_1.invoke(v1_2, com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$formatMmSs(com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt.access$MaterialVoiceRecordSheet$lambda$7(this.f)));
        }
        return;
    }
}
