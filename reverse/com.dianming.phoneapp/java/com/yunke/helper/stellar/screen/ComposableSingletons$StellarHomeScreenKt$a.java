package com.yunke.helper.stellar.screen;
final class ComposableSingletons$StellarHomeScreenKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.stellar.screen.ComposableSingletons$StellarHomeScreenKt$a a;

    static ComposableSingletons$StellarHomeScreenKt$a()
    {
        com.yunke.helper.stellar.screen.ComposableSingletons$StellarHomeScreenKt$a.a = new com.yunke.helper.stellar.screen.ComposableSingletons$StellarHomeScreenKt$a();
        return;
    }

    ComposableSingletons$StellarHomeScreenKt$a()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-2075381982, p15, -1, "com.yunke.helper.stellar.screen.ComposableSingletons$StellarHomeScreenKt.lambda-1.<anonymous> (StellarHomeScreen.kt:281)");
            }
            com.yunke.helper.stellar.screen.StellarHomeScreenKt.StellarHomeScreen(new com.yunke.helper.stellar.StellarViewModel(), com.yunke.helper.stellar.screen.ComposableSingletons$StellarHomeScreenKt$a$a.a, com.yunke.helper.stellar.screen.ComposableSingletons$StellarHomeScreenKt$a$b.a, com.yunke.helper.stellar.screen.ComposableSingletons$StellarHomeScreenKt$a$c.a, com.yunke.helper.stellar.screen.ComposableSingletons$StellarHomeScreenKt$a$d.a, com.yunke.helper.stellar.screen.ComposableSingletons$StellarHomeScreenKt$a$e.a, 0, p14, 224696, 64);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
