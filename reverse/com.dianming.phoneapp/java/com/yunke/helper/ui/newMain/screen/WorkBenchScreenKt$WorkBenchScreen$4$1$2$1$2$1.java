package com.yunke.helper.ui.newMain.screen;
final class WorkBenchScreenKt$WorkBenchScreen$4$1$2$1$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic java.util.List a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;
    final synthetic java.util.List d;
    final synthetic int e;

    WorkBenchScreenKt$WorkBenchScreen$4$1$2$1$2$1(java.util.List p1, kotlin.jvm.functions.Function1 p2, int p3, java.util.List p4, int p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.lazy.LazyItemScope p3, androidx.compose.runtime.Composer p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$this$item");
        if (((p5 & 81) == 16) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(577939805, p5, -1, "com.yunke.helper.ui.newMain.screen.WorkBenchScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WorkBenchScreen.kt:158)");
            }
            int v0_3;
            if (this.c != kotlin.collections.CollectionsKt.getLastIndex(this.d)) {
                v0_3 = 0;
            } else {
                v0_3 = 1;
            }
            com.yunke.helper.ui.newMain.screen.WorkBenchScreenKt.access$WorkSectionRow(this.a, this.b, v0_3, p4, ((this.e & 112) | 8));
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
