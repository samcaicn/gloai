package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$MediaImageViewer$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;

    MediaViewerKt$MediaImageViewer$1(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p1, kotlin.jvm.functions.Function0 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p3, androidx.compose.runtime.Composer p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$this$ViewerDialog");
        if (((p5 & 81) == 16) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1047394453, p5, -1, "com.yunke.helper.ui.newMain.material.components.MediaImageViewer.<anonymous> (MediaViewer.kt:74)");
            }
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$ZoomableImage(this.a, this.b, p4, (this.c & 126));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.layout.BoxScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
