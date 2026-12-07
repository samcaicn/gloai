package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$9 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic androidx.compose.runtime.MutableState a;
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity b;

    NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$9(androidx.compose.runtime.MutableState p1, com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p2)
    {
        this.a = p1;
        this.b = p2;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p7, androidx.compose.runtime.Composer p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "$this$item");
        if (((p9 & 81) == 16) && (p8.getSkipping())) {
            p8.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1726923101, p9, -1, "com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.ComposeInputSection.<anonymous>.<anonymous>.<anonymous> (NewAddWeworkGroupTaskActivity.kt:187)");
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.Xe()), p8, 6);
            com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivityKt.TaskPersonnelSelection(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.V(this.a), new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$9$1(this.b, this.a), 0, p8, 0, 4);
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
