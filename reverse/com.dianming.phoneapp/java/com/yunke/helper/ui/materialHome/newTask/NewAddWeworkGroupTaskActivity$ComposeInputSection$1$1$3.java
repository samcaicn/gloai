package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity a;

    NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$3(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p17, androidx.compose.runtime.Composer p18, int p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "$this$item");
        if (((p19 & 81) == 16) && (p18.getSkipping())) {
            p18.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(339723703, p19, -1, "com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.ComposeInputSection.<anonymous>.<anonymous>.<anonymous> (NewAddWeworkGroupTaskActivity.kt:140)");
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.Xe()), p18, 6);
            com.yunke.helper.compose.components.AddWeworkGroupScreenKt.TaskEditView-K-sg0BM("企微内部员工", 0, 0, 0, com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).getInternalStaffFriendText(), "请输入企业内部员工，多个以顿号分隔", new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$3$1(this.a), 0, 0, p18, 196614, 398);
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
