package com.yunke.helper.ui.newMain.frag;
final class NewToolFragment$onCreateView$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.frag.NewToolFragment a;

    NewToolFragment$onCreateView$1$1(com.yunke.helper.ui.newMain.frag.NewToolFragment p1)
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

    public final void invoke(androidx.compose.runtime.Composer p8, int p9)
    {
        if (((p9 & 11) == 2) && (p8.getSkipping())) {
            p8.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1439821018, p9, -1, "com.yunke.helper.ui.newMain.frag.NewToolFragment.onCreateView.<anonymous>.<anonymous> (NewToolFragment.kt:44)");
            }
            java.util.List v0_4 = ((java.util.List) androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(com.yunke.helper.ui.newMain.frag.NewToolFragment.m(this.a).e(), 0, 0, 0, p8, 8, 7).getValue());
            boolean v8_3 = this.a;
            p8.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v1_3 = p8.rememberedValue();
            kotlin.jvm.functions.Function0 v2_2 = androidx.compose.runtime.Composer.Companion;
            if (v1_3 == v2_2.getEmpty()) {
                v1_3 = new com.yunke.helper.ui.newMain.frag.NewToolFragment$onCreateView$1$1$onToolClick$1$1(v8_3);
                p8.updateRememberedValue(v1_3);
            }
            p8.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v1_5 = ((kotlin.reflect.KFunction) v1_3);
            boolean v8_4 = this.a;
            p8.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v3_2 = p8.rememberedValue();
            if (v3_2 == v2_2.getEmpty()) {
                v3_2 = new com.yunke.helper.ui.newMain.frag.NewToolFragment$onCreateView$1$1$onFloatSettingClick$1$1(v8_4);
                p8.updateRememberedValue(v3_2);
            }
            p8.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v3_4 = ((kotlin.jvm.functions.Function0) v3_2);
            boolean v8_5 = this.a;
            p8.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v9_4 = p8.rememberedValue();
            if (v9_4 == v2_2.getEmpty()) {
                v9_4 = new com.yunke.helper.ui.newMain.frag.NewToolFragment$onCreateView$1$1$onGuideClick$1$1(v8_5);
                p8.updateRememberedValue(v9_4);
            }
            p8.endReplaceableGroup();
            com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.WorkBenchScreen(v0_4, ((kotlin.jvm.functions.Function1) v1_5), v3_4, ((kotlin.jvm.functions.Function0) v9_4), p8, 3512, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
