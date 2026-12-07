package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$MediaImageViewerPager$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic java.util.List a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;

    MediaViewerKt$MediaImageViewerPager$1$1(java.util.List p1, kotlin.jvm.functions.Function0 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((Number) p1).intValue(), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(int p4, androidx.compose.runtime.Composer p5, int p6)
    {
        int v0_3;
        if ((p6 & 14) != 0) {
            v0_3 = p6;
        } else {
            int v0_8;
            if (!p5.changed(p4)) {
                v0_8 = 2;
            } else {
                v0_8 = 4;
            }
            v0_3 = (v0_8 | p6);
        }
        if (((v0_3 & 91) == 18) && (p5.getSkipping())) {
            p5.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(306579636, p6, -1, "com.yunke.helper.ui.newMain.material.components.MediaImageViewerPager.<anonymous>.<anonymous> (MediaViewer.kt:105)");
            }
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$ZoomableImage(((com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel) this.a.get(p4)), this.b, p5, (this.c & 112));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
