package com.yunke.helper.ui.newMain;
final class TaskStatListActivity$setContentId$view$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.TaskStatListActivity a;

    TaskStatListActivity$setContentId$view$1$1(com.yunke.helper.ui.newMain.TaskStatListActivity p1)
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

    public final void invoke(androidx.compose.runtime.Composer p5, int p6)
    {
        if (((p6 & 11) == 2) && (p5.getSkipping())) {
            p5.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-203046465, p6, -1, "com.yunke.helper.ui.newMain.TaskStatListActivity.setContentId.<anonymous>.<anonymous> (TaskStatListActivity.kt:49)");
            }
            com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel v6_1 = this.a;
            p5.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v1_2 = p5.rememberedValue();
            int v2_1 = androidx.compose.runtime.Composer.Companion;
            if (v1_2 == v2_1.getEmpty()) {
                v1_2 = new com.yunke.helper.ui.newMain.TaskStatListActivity$setContentId$view$1$1$onBack$1$1(v6_1);
                p5.updateRememberedValue(v1_2);
            }
            p5.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v1_4 = ((kotlin.jvm.functions.Function0) v1_2);
            com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel v6_2 = this.a;
            p5.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v0_3 = p5.rememberedValue();
            if (v0_3 == v2_1.getEmpty()) {
                v0_3 = new com.yunke.helper.ui.newMain.TaskStatListActivity$setContentId$view$1$1$onTaskAction$1$1(v6_2);
                p5.updateRememberedValue(v0_3);
            }
            p5.endReplaceableGroup();
            com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt.TaskStatListScreen(com.yunke.helper.ui.newMain.TaskStatListActivity.K(this.a), v1_4, ((kotlin.jvm.functions.Function1) v0_3), p5, 440);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
