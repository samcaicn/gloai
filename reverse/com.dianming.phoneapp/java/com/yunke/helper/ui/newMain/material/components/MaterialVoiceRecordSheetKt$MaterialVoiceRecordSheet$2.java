package com.yunke.helper.ui.newMain.material.components;
final class MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.utils.AudioPlayerHelper a;
    final synthetic androidx.compose.runtime.MutableState b;

    MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$2(com.yunke.helper.utils.AudioPlayerHelper p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final androidx.compose.runtime.DisposableEffectResult invoke(androidx.compose.runtime.DisposableEffectScope p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$this$DisposableEffect");
        this.a.r(new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$2$1(this.b));
        return new com.yunke.helper.ui.newMain.material.components.MaterialVoiceRecordSheetKt$MaterialVoiceRecordSheet$2$invoke$$inlined$onDispose$1();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((androidx.compose.runtime.DisposableEffectScope) p1));
    }
}
