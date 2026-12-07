package com.yunke.helper.ui;
final class VoiceGroupActivity$setContentId$view$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.VoiceGroupActivity a;

    VoiceGroupActivity$setContentId$view$1$1(com.yunke.helper.ui.VoiceGroupActivity p1)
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

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        if (((p5 & 11) == 2) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(915428158, p5, -1, "com.yunke.helper.ui.VoiceGroupActivity.setContentId.<anonymous>.<anonymous> (VoiceGroupActivity.kt:33)");
            }
            androidx.compose.runtime.EffectsKt.LaunchedEffect(kotlin.Unit.INSTANCE, new com.yunke.helper.ui.VoiceGroupActivity$setContentId$view$1$1$1(this.a, 0), p4, 70);
            com.yunke.helper.ui.voice.VoiceGroupScreenKt.VoiceGroupScreen(com.yunke.helper.ui.VoiceGroupActivity.K(this.a), new com.yunke.helper.ui.VoiceGroupActivity$setContentId$view$1$1$2(this.a), new com.yunke.helper.ui.VoiceGroupActivity$setContentId$view$1$1$3(this.a), p4, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
