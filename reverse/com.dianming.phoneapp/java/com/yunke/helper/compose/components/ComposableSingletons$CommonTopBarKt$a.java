package com.yunke.helper.compose.components;
final class ComposableSingletons$CommonTopBarKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.compose.components.ComposableSingletons$CommonTopBarKt$a a;

    static ComposableSingletons$CommonTopBarKt$a()
    {
        com.yunke.helper.compose.components.ComposableSingletons$CommonTopBarKt$a.a = new com.yunke.helper.compose.components.ComposableSingletons$CommonTopBarKt$a();
        return;
    }

    ComposableSingletons$CommonTopBarKt$a()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p27, int p28)
    {
        if (((p28 & 11) == 2) && (p27.getSkipping())) {
            p27.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1705855641, p28, -1, "com.yunke.helper.compose.components.ComposableSingletons$CommonTopBarKt.lambda-1.<anonymous> (CommonTopBar.kt:102)");
            }
            androidx.compose.material.TextKt.Text--4IGK_g("动作", 0, com.yunke.helper.compose.theme.AppColors.a.I0(), com.yunke.helper.compose.theme.AppDimensions.a.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p27, 3462, 0, 131058);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
