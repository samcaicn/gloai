package com.yunke.helper.ui.newMain.screen;
final class TaskStatListScreenKt$TaskStatList$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic com.yunke.helper.ui.newMain.model.TaskStatSection a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;

    TaskStatListScreenKt$TaskStatList$1$2(com.yunke.helper.ui.newMain.model.TaskStatSection p1, kotlin.jvm.functions.Function1 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(4);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p11, com.yunke.helper.ui.newMain.model.TaskCardUiModel p12, androidx.compose.runtime.Composer p13, int p14)
    {
        boolean v11_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$this$items");
        if ((p14 & 112) != 0) {
            v11_1 = p14;
        } else {
            boolean v11_15;
            if (!p13.changed(p12)) {
                v11_15 = 16;
            } else {
                v11_15 = 32;
            }
            v11_1 = (v11_15 | p14);
        }
        if (((v11_1 & 721) == 144) && (p13.getSkipping())) {
            p13.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1367317330, p14, -1, "com.yunke.helper.ui.newMain.screen.TaskStatList.<anonymous>.<anonymous> (TaskStatListScreen.kt:201)");
            }
            if (p12 != null) {
                com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskCard(p12, this.a.d(), this.a.c(), this.b, 0, 0, 0, p13, (((this.c << 3) & 7168) | 24576), 96);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                    return;
                }
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.a(((androidx.compose.foundation.lazy.LazyItemScope) p1), ((com.yunke.helper.ui.newMain.model.TaskCardUiModel) p2), ((androidx.compose.runtime.Composer) p3), ((Number) p4).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
