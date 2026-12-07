package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$MediaVideoViewer$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel a;
    final synthetic int b;

    MediaViewerKt$MediaVideoViewer$1(com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p1, int p2)
    {
        this.a = p1;
        this.b = p2;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-449746293, p5, -1, "com.yunke.helper.ui.newMain.material.components.MediaVideoViewer.<anonymous> (MediaViewer.kt:85)");
            }
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent(this.a, p4, (this.b & 14));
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
