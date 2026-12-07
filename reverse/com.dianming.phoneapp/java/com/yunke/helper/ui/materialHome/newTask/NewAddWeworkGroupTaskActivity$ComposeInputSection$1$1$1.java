package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity a;

    NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$1(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p14, androidx.compose.runtime.Composer p15, int p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "$this$item");
        if (((p16 & 81) == 16) && (p15.getSkipping())) {
            p15.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1849109009, p16, -1, "com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.ComposeInputSection.<anonymous>.<anonymous>.<anonymous> (NewAddWeworkGroupTaskActivity.kt:119)");
            }
            com.yunke.helper.compose.components.AddWeworkGroupScreenKt.TaskEditView-K-sg0BM("新建群名称", "建议群名称九个字以内，过长的群名无法匹配成功哦~", com.yunke.helper.compose.theme.AppColors.a.B3(), 1, com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).getGroupNameText(), "请输入群名称", new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$1$1(this.a), com.yunke.helper.compose.theme.AppDimensions.a.mf(), 0, p15, 12783030, 256);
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
