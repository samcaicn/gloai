package com.yunke.helper.ui.voice;
final class VoiceSheetDialogsKt$RemarkCardBody$3$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.runtime.MutableState a;

    VoiceSheetDialogsKt$RemarkCardBody$3$1$1$1(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        if (p3.length() <= 16) {
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$RemarkCardBody$lambda$7(this.a, p3);
        }
        return;
    }
}
