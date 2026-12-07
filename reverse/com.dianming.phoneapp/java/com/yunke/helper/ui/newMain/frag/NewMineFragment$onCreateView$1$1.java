package com.yunke.helper.ui.newMain.frag;
final class NewMineFragment$onCreateView$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.frag.NewMineFragment a;

    NewMineFragment$onCreateView$1$1(com.yunke.helper.ui.newMain.frag.NewMineFragment p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    private static final com.yunke.helper.ui.newMain.MineUiState a(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.newMain.MineUiState) p0.getValue());
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p8, int p9)
    {
        if (((p9 & 11) == 2) && (p8.getSkipping())) {
            p8.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2132879004, p9, -1, "com.yunke.helper.ui.newMain.frag.NewMineFragment.onCreateView.<anonymous>.<anonymous> (NewMineFragment.kt:59)");
            }
            boolean v8_1 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(com.yunke.helper.ui.newMain.frag.NewMineFragment.o(this.a).e(), 0, 0, 0, p8, 8, 7);
            com.yunke.helper.ui.newMain.frag.NewMineFragment v9_3 = this.a;
            p8.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v1_3 = p8.rememberedValue();
            kotlin.jvm.functions.Function0 v2_2 = androidx.compose.runtime.Composer.Companion;
            if (v1_3 == v2_2.getEmpty()) {
                v1_3 = new com.yunke.helper.ui.newMain.frag.NewMineFragment$onCreateView$1$1$onEditProfile$1$1(v9_3);
                p8.updateRememberedValue(v1_3);
            }
            p8.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v1_5 = ((kotlin.reflect.KFunction) v1_3);
            com.yunke.helper.ui.newMain.frag.NewMineFragment v9_4 = this.a;
            p8.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v3_2 = p8.rememberedValue();
            if (v3_2 == v2_2.getEmpty()) {
                v3_2 = new com.yunke.helper.ui.newMain.frag.NewMineFragment$onCreateView$1$1$onVipCardClick$1$1(v9_4);
                p8.updateRememberedValue(v3_2);
            }
            p8.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v3_4 = ((kotlin.reflect.KFunction) v3_2);
            com.yunke.helper.ui.newMain.frag.NewMineFragment v9_5 = this.a;
            p8.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.MineUiState v0_5 = p8.rememberedValue();
            if (v0_5 == v2_2.getEmpty()) {
                v0_5 = new com.yunke.helper.ui.newMain.frag.NewMineFragment$onCreateView$1$1$onFunctionClick$1$1(v9_5);
                p8.updateRememberedValue(v0_5);
            }
            p8.endReplaceableGroup();
            com.yunke.helper.ui.newMain.screen.MineScreenKt.MineScreen(com.yunke.helper.ui.newMain.frag.NewMineFragment$onCreateView$1$1.a(v8_1), ((kotlin.jvm.functions.Function0) v1_5), ((kotlin.jvm.functions.Function0) v3_4), ((kotlin.jvm.functions.Function1) ((kotlin.reflect.KFunction) v0_5)), p8, 3504);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
