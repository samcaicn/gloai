package com.yunke.helper.ui.voice;
final class VoiceSheetDialogsKt$VoiceDeleteConfirmDialog$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic int b;
    final synthetic kotlin.jvm.functions.Function0 c;

    VoiceSheetDialogsKt$VoiceDeleteConfirmDialog$1(kotlin.jvm.functions.Function0 p1, int p2, kotlin.jvm.functions.Function0 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p12, int p13)
    {
        if (((p13 & 11) == 2) && (p12.getSkipping())) {
            p12.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-164588253, p13, -1, "com.yunke.helper.ui.voice.VoiceDeleteConfirmDialog.<anonymous> (VoiceSheetDialogs.kt:219)");
            }
            int v13_1 = this.a;
            p12.startReplaceableGroup(1157296644);
            int v0_3 = p12.changed(v13_1);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceDeleteConfirmDialog$1$1$1 v1_2 = p12.rememberedValue();
            if ((v0_3 != 0) || (v1_2 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v1_2 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceDeleteConfirmDialog$1$1$1(v13_1);
                p12.updateRememberedValue(v1_2);
            }
            p12.endReplaceableGroup();
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.access$RemarkCardBody("是否删除本条语音？", "确定", 0, 0, ((kotlin.jvm.functions.Function1) v1_2), this.c, p12, (((this.b << 12) & 458752) | 54), 12);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
