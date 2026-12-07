package com.yunke.helper.ui.newMain.material.components;
final class MaterialOverlayKt$MaterialOverlay$4$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic long a;
    final synthetic boolean b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic int d;

    MaterialOverlayKt$MaterialOverlay$4$1(long p1, boolean p3, kotlin.jvm.functions.Function0 p4, int p5)
    {
        this.a = p1;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.compose.animation.AnimatedVisibilityScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.animation.AnimatedVisibilityScope p9, androidx.compose.runtime.Composer p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$this$AnimatedVisibility");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1427005896, p11, -1, "com.yunke.helper.ui.newMain.material.components.MaterialOverlay.<anonymous>.<anonymous> (MaterialOverlay.kt:89)");
        }
        boolean v9_2 = androidx.compose.ui.Modifier.Companion;
        int v11_2 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v9_2, 0, 1, 0), this.a, 0, 2, 0);
        p10.startReplaceableGroup(-1570121438);
        if (this.b) {
            v9_2 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v9_2, this.c, p10, ((this.d & 112) | 6));
        }
        p10.endReplaceableGroup();
        androidx.compose.foundation.layout.BoxKt.Box(v11_2.then(v9_2), p10, 0);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
