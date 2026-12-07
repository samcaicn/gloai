package com.yunke.helper.ui.newMain.screen;
final class MaterialRecommendSectionKt$materialRecommendSection$14 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic int a;

    MaterialRecommendSectionKt$materialRecommendSection$14(int p1)
    {
        this.a = p1;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(1334352486, p5, -1, "com.yunke.helper.ui.newMain.screen.materialRecommendSection.<anonymous> (MaterialRecommendSection.kt:264)");
            }
            if (this.a > 0) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, ((androidx.compose.ui.unit.Density) p4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity())).toDp-u2uoSUM(this.a)), p4, 0);
            }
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
