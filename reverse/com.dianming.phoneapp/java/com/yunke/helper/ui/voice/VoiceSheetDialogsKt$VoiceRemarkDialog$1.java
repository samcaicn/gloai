package com.yunke.helper.ui.voice;
final class VoiceSheetDialogsKt$VoiceRemarkDialog$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic int d;

    VoiceSheetDialogsKt$VoiceRemarkDialog$1(String p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function0 p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p13, int p14)
    {
        if (((p14 & 11) == 2) && (p13.getSkipping())) {
            p13.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1637956690, p14, -1, "com.yunke.helper.ui.voice.VoiceRemarkDialog.<anonymous> (VoiceSheetDialogs.kt:203)");
            }
            int v14_1 = this.d;
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$RemarkCardBody(0, 0, this.a, 1, this.b, this.c, p13, (((((v14_1 << 6) & 896) | 3072) | ((v14_1 << 9) & 57344)) | ((v14_1 << 9) & 458752)), 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
