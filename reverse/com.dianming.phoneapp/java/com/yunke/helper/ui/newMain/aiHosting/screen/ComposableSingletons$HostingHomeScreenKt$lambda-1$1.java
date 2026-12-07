package com.yunke.helper.ui.newMain.aiHosting.screen;
final class ComposableSingletons$HostingHomeScreenKt$lambda-1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingHomeScreenKt$lambda-1$1 a;

    static ComposableSingletons$HostingHomeScreenKt$lambda-1$1()
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingHomeScreenKt$lambda-1$1.a = new com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingHomeScreenKt$lambda-1$1();
        return;
    }

    ComposableSingletons$HostingHomeScreenKt$lambda-1$1()
    {
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p3, androidx.compose.runtime.Composer p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$this$item");
        if (((p5 & 81) == 16) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-131340528, p5, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.ComposableSingletons$HostingHomeScreenKt.lambda-1.<anonymous> (HostingHomeScreen.kt:139)");
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.a2()), p4, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
