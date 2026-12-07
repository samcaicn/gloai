package com.yunke.helper.ui.newMain.material.components;
final class MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.utils.AudioRecorderHelper a;
    final synthetic androidx.compose.runtime.MutableState b;
    final synthetic androidx.compose.runtime.MutableState c;
    final synthetic androidx.compose.runtime.MutableState d;

    MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$1(com.yunke.helper.utils.AudioRecorderHelper p1, androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3, androidx.compose.runtime.MutableState p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(1);
        return;
    }

    public final androidx.compose.runtime.DisposableEffectResult invoke(androidx.compose.runtime.DisposableEffectScope p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$this$DisposableEffect");
        this.a.setOnRecordingListener(new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$1$1(this.b, this.c, this.d));
        return new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$1$invoke$$inlined$onDispose$1();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((androidx.compose.runtime.DisposableEffectScope) p1));
    }
}
