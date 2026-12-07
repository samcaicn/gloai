package com.yunke.helper.ui.newMain.screen;
final class WorkBenchScreenKt$WorkBenchScreen$4$1$2$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.model.WorkSection a;
    final synthetic int b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic int d;

    WorkBenchScreenKt$WorkBenchScreen$4$1$2$1$1(com.yunke.helper.ui.newMain.model.WorkSection p1, int p2, kotlin.jvm.functions.Function0 p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-612055708, p11, -1, "com.yunke.helper.ui.newMain.screen.WorkBenchScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WorkBenchScreen.kt:148)");
            }
            boolean v9_5;
            if (this.b != 0) {
                v9_5 = 0;
            } else {
                v9_5 = 1;
            }
            com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.access$WorkSectionHeader(this.a, v9_5, this.c, p10, ((this.d >> 3) & 896), 0);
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
