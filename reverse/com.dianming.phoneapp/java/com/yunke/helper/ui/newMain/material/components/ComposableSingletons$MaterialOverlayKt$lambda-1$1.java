package com.yunke.helper.ui.newMain.material.components;
final class ComposableSingletons$MaterialOverlayKt$lambda-1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.ui.newMain.material.components.ComposableSingletons$MaterialOverlayKt$lambda-1$1 a;

    static ComposableSingletons$MaterialOverlayKt$lambda-1$1()
    {
        com.yunke.helper.ui.newMain.material.components.ComposableSingletons$MaterialOverlayKt$lambda-1$1.a = new com.yunke.helper.ui.newMain.material.components.ComposableSingletons$MaterialOverlayKt$lambda-1$1();
        return;
    }

    ComposableSingletons$MaterialOverlayKt$lambda-1$1()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p8, int p9)
    {
        if (((p9 & 11) == 2) && (p8.getSkipping())) {
            p8.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(681220558, p9, -1, "com.yunke.helper.ui.newMain.material.components.ComposableSingletons$MaterialOverlayKt.lambda-1.<anonymous> (MaterialOverlay.kt:128)");
            }
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)), 0, 2, 0), 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 220))), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)), 0, 0, 12, 0)), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), p8, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
