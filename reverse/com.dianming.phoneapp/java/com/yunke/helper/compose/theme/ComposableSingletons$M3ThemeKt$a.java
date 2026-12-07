package com.yunke.helper.compose.theme;
final class ComposableSingletons$M3ThemeKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.compose.theme.ComposableSingletons$M3ThemeKt$a a;

    static ComposableSingletons$M3ThemeKt$a()
    {
        com.yunke.helper.compose.theme.ComposableSingletons$M3ThemeKt$a.a = new com.yunke.helper.compose.theme.ComposableSingletons$M3ThemeKt$a();
        return;
    }

    ComposableSingletons$M3ThemeKt$a()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p28, int p29)
    {
        if (((p29 & 11) == 2) && (p28.getSkipping())) {
            p28.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1559724678, p29, -1, "com.yunke.helper.compose.theme.ComposableSingletons$M3ThemeKt.lambda-1.<anonymous> (M3Theme.kt:57)");
            }
            androidx.compose.material3.TextKt.Text--4IGK_g("微小助 M3 主题预览", androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 16))), androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(p28, androidx.compose.material3.MaterialTheme.$stable).getOnPrimary-0d7_KjU(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p28, 54, 0, 131064);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
