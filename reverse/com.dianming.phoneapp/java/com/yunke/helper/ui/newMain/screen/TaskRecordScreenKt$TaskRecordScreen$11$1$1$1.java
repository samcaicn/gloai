package com.yunke.helper.ui.newMain.screen;
final class TaskRecordScreenKt$TaskRecordScreen$11$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState a;
    final synthetic kotlinx.coroutines.CoroutineScope b;
    final synthetic androidx.compose.foundation.lazy.LazyListState c;

    TaskRecordScreenKt$TaskRecordScreen$11$1$1$1(com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState p1, kotlinx.coroutines.CoroutineScope p2, androidx.compose.foundation.lazy.LazyListState p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.screen.TaskSection p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "section");
        int v0_5 = this.a.q().isEmpty();
        int v10_1 = com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$1$1$WhenMappings.a[p10.ordinal()];
        int v2 = 2;
        if (v10_1 == 1) {
            if (v0_5 == 0) {
                kotlinx.coroutines.BuildersKt.launch$default(this.b, 0, 0, new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1$1$1$1(this.c, v2, 0), 3, 0);
            }
        } else {
            if (v10_1 == 2) {
                int v10_2;
                if (v0_5 != 0) {
                    v10_2 = 0;
                } else {
                    v10_2 = (this.a.q().size() + 1);
                }
                v2 = (2 + v10_2);
            } else {
                if (v10_1 != 3) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.screen.TaskSection) p1));
        return kotlin.Unit.INSTANCE;
    }
}
