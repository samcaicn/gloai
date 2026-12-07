package com.yunke.helper.ui.newMain.material.components;
final class MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.utils.AudioRecorderHelper a;
    final synthetic com.yunke.helper.utils.AudioPlayerHelper b;
    final synthetic java.io.File c;
    final synthetic androidx.compose.runtime.MutableState d;

    MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$3(com.yunke.helper.utils.AudioRecorderHelper p1, com.yunke.helper.utils.AudioPlayerHelper p2, java.io.File p3, androidx.compose.runtime.MutableState p4)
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
        return new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$3$invoke$$inlined$onDispose$1(this.a, this.b, this.c, this.d);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((androidx.compose.runtime.DisposableEffectScope) p1));
    }
}
