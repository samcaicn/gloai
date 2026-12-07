package com.yunke.helper.assistreply.screen;
final class ComposableSingletons$AssistSuggestionCardKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$a a;

    static ComposableSingletons$AssistSuggestionCardKt$a()
    {
        com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$a.a = new com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt$a();
        return;
    }

    ComposableSingletons$AssistSuggestionCardKt$a()
    {
        super(3);
        return;
    }

    public final void a(String p12, androidx.compose.runtime.Composer p13, int p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "it");
        if (((p14 & 81) == 16) && (p13.getSkipping())) {
            p13.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1677049550, p14, -1, "com.yunke.helper.assistreply.screen.ComposableSingletons$AssistSuggestionCardKt.lambda-1.<anonymous> (AssistSuggestionCard.kt:332)");
            }
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231339, p13, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 16))), 0, 0, 0, 0, p13, 440, 120);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((String) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
