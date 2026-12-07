package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity a;

    NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$6(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p8, androidx.compose.runtime.Composer p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$this$item");
        if (((p10 & 81) == 16) && (p9.getSkipping())) {
            p9.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(888263925, p10, -1, "com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.ComposeInputSection.<anonymous>.<anonymous>.<anonymous> (NewAddWeworkGroupTaskActivity.kt:168)");
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.Xe()), p9, 6);
            com.yunke.helper.compose.components.AddWeworkGroupScreenKt.TaskSwitch(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).getNotEditGroupName(), "禁止修改群名", new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$6$1(this.a), 0, p9, 48, 8);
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
