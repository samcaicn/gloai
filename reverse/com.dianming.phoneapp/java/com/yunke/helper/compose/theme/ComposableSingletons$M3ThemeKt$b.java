package com.yunke.helper.compose.theme;
final class ComposableSingletons$M3ThemeKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.compose.theme.ComposableSingletons$M3ThemeKt$b a;

    static ComposableSingletons$M3ThemeKt$b()
    {
        com.yunke.helper.compose.theme.ComposableSingletons$M3ThemeKt$b.a = new com.yunke.helper.compose.theme.ComposableSingletons$M3ThemeKt$b();
        return;
    }

    ComposableSingletons$M3ThemeKt$b()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p14, int p15)
    {
        if (((p15 & 11) == 2) && (p14.getSkipping())) {
            p14.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-68585675, p15, -1, "com.yunke.helper.compose.theme.ComposableSingletons$M3ThemeKt.lambda-2.<anonymous> (M3Theme.kt:56)");
            }
            androidx.compose.material3.SurfaceKt.Surface-T9BRK9s(0, 0, androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(p14, androidx.compose.material3.MaterialTheme.$stable).getPrimary-0d7_KjU(), 0, 0, 0, 0, com.yunke.helper.compose.theme.ComposableSingletons$M3ThemeKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), p14, 12582912, 123);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
