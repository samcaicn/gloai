package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingOverlayKt$HostingOverlay$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic kotlin.jvm.functions.Function0 a;

    HostingOverlayKt$HostingOverlay$1$1(kotlin.jvm.functions.Function0 p1)
    {
        this.a = p1;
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
            androidx.compose.runtime.ComposerKt.traceEventStart(1531696687, p11, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlay.<anonymous>.<anonymous> (HostingOverlay.kt:66)");
        }
        androidx.compose.foundation.layout.BoxKt.Box(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.m0(), 0, 2, 0), this.a, p10, 48), p10, 0);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
