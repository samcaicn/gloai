package com.yunke.helper.ui.newMain;
final class NewMainActivity$initBottomBar$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.NewMainActivity a;

    NewMainActivity$initBottomBar$1(com.yunke.helper.ui.newMain.NewMainActivity p1)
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

    public final void invoke(androidx.compose.runtime.Composer p9, int p10)
    {
        if (((p10 & 11) == 2) && (p9.getSkipping())) {
            p9.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1199173656, p10, -1, "com.yunke.helper.ui.newMain.NewMainActivity.initBottomBar.<anonymous> (NewMainActivity.kt:537)");
            }
            Boolean v10_1 = this.a;
            p9.startReplaceableGroup(-492369756);
            kotlin.reflect.KFunction v0_3 = p9.rememberedValue();
            if (v0_3 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v0_3 = new com.yunke.helper.ui.newMain.NewMainActivity$initBottomBar$1$onTabClick$1$1(v10_1);
                p9.updateRememberedValue(v0_3);
            }
            p9.endReplaceableGroup();
            com.yunke.helper.ui.newMain.screen.NewBottomBarKt.NewBottomBar(com.yunke.helper.ui.newMain.NewMainActivity.P(this.a), ((kotlin.jvm.functions.Function1) ((kotlin.reflect.KFunction) v0_3)), kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState) androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(com.yunke.helper.ui.newMain.NewMainActivity.L(this.a).q(), 0, 0, 0, p9, 8, 7).getValue()).o(), Boolean.TRUE), p9, 48, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
