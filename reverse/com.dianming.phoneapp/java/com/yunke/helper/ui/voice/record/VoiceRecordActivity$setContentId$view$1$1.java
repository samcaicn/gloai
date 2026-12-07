package com.yunke.helper.ui.voice.record;
final class VoiceRecordActivity$setContentId$view$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.voice.record.VoiceRecordActivity a;

    VoiceRecordActivity$setContentId$view$1$1(com.yunke.helper.ui.voice.record.VoiceRecordActivity p1)
    {
        this.a = p1;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(1214926245, p14, -1, "com.yunke.helper.ui.voice.record.VoiceRecordActivity.setContentId.<anonymous>.<anonymous> (VoiceRecordActivity.kt:61)");
            }
            com.yunke.helper.ui.voice.record.VoiceRecordScreenKt.VoiceRecordScreen(((com.yunke.helper.ui.voice.record.RecordState) com.yunke.helper.ui.voice.record.VoiceRecordActivity.O(this.a).getValue()), ((String) com.yunke.helper.ui.voice.record.VoiceRecordActivity.J(this.a).getValue()), ((Number) com.yunke.helper.ui.voice.record.VoiceRecordActivity.K(this.a).getValue()).floatValue(), ((Boolean) com.yunke.helper.ui.voice.record.VoiceRecordActivity.Q(this.a).getValue()).booleanValue(), 55, new com.yunke.helper.ui.voice.record.VoiceRecordActivity$setContentId$view$1$1$1(this.a), new com.yunke.helper.ui.voice.record.VoiceRecordActivity$setContentId$view$1$1$2(this.a), new com.yunke.helper.ui.voice.record.VoiceRecordActivity$setContentId$view$1$1$3(this.a), new com.yunke.helper.ui.voice.record.VoiceRecordActivity$setContentId$view$1$1$4(this.a), new com.yunke.helper.ui.voice.record.VoiceRecordActivity$setContentId$view$1$1$5(this.a), p13, 24576);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
