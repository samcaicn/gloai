package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$10 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity a;
    final synthetic androidx.compose.runtime.MutableState b;
    final synthetic androidx.compose.runtime.MutableState c;

    NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$10(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p1, androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p9, androidx.compose.runtime.Composer p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$this$item");
        if (((p11 & 81) == 16) && (p10.getSkipping())) {
            p10.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-436409390, p11, -1, "com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.ComposeInputSection.<anonymous>.<anonymous>.<anonymous> (NewAddWeworkGroupTaskActivity.kt:199)");
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.Xe()), p10, 6);
            String v0_2 = com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).getStartTime();
            String v1_1 = com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).getEndTime();
            boolean v9_10 = this.b;
            p10.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function0 v2_0 = p10.changed(v9_10);
            kotlin.jvm.functions.Function0 v3_0 = p10.rememberedValue();
            if ((v2_0 != null) || (v3_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_0 = new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$10$1$1(v9_10);
                p10.updateRememberedValue(v3_0);
            }
            p10.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v2_4 = ((kotlin.jvm.functions.Function0) v3_0);
            boolean v9_11 = this.c;
            p10.startReplaceableGroup(1157296644);
            Object v11_5 = p10.changed(v9_11);
            kotlin.jvm.functions.Function0 v3_2 = p10.rememberedValue();
            if ((v11_5 != null) || (v3_2 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_2 = new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$10$2$1(v9_11);
                p10.updateRememberedValue(v3_2);
            }
            p10.endReplaceableGroup();
            com.yunke.helper.compose.components.AddWeworkGroupScreenKt.TaskTimeSelection(v0_2, v1_1, v2_4, ((kotlin.jvm.functions.Function0) v3_2), 0, p10, 0, 16);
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
