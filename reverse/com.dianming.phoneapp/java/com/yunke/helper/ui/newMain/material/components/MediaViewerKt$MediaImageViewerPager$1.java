package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$MediaImageViewerPager$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic int a;
    final synthetic int b;
    final synthetic java.util.List c;
    final synthetic kotlin.jvm.functions.Function0 d;

    MediaViewerKt$MediaImageViewerPager$1(int p1, int p2, java.util.List p3, kotlin.jvm.functions.Function0 p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p20, androidx.compose.runtime.Composer p21, int p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "$this$ViewerDialog");
        if (((p22 & 81) == 16) && (p21.getSkipping())) {
            p21.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2110655563, p22, -1, "com.yunke.helper.ui.newMain.material.components.MediaImageViewerPager.<anonymous> (MediaViewer.kt:98)");
            }
            androidx.compose.foundation.pager.PagerKt.HorizontalPager-AlbwjTQ(this.c.size(), androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.foundation.pager.PagerStateKt.rememberPagerState(this.a, 0, p21, ((this.b >> 6) & 14), 2), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p21, 306579636, 1, new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$MediaImageViewerPager$1$1(this.c, this.d, this.b)), p21, 48, 3072, 8184);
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
