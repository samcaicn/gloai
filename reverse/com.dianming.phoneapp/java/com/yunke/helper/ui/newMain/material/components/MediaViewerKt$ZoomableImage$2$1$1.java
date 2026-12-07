package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$ZoomableImage$2$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic androidx.compose.runtime.MutableState a;
    final synthetic androidx.compose.runtime.MutableState b;

    MediaViewerKt$ZoomableImage$2$1$1(androidx.compose.runtime.MutableState p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
        super(4);
        return;
    }

    public final void a(long p3, long p5, float p7, float p8)
    {
        androidx.compose.runtime.MutableState v3_6 = kotlin.ranges.RangesKt.coerceIn((com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$ZoomableImage$lambda$1(this.a) * p7), 1065353216, 1084227584);
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$ZoomableImage$lambda$2(this.a, v3_6);
        long v4_0 = this.b;
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$ZoomableImage$lambda$5(v4_0, androidx.compose.ui.geometry.Offset.plus-MK-Hz9U(com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$ZoomableImage$lambda$4(v4_0), p5));
        if (v3_6 <= 1065353216) {
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$ZoomableImage$lambda$2(this.a, 1065353216);
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$ZoomableImage$lambda$5(this.b, androidx.compose.ui.geometry.Offset.Companion.getZero-F1C5BW0());
        }
        return;
    }

    public bridge synthetic Object invoke(Object p8, Object p9, Object p10, Object p11)
    {
        this.a(((androidx.compose.ui.geometry.Offset) p8).unbox-impl(), ((androidx.compose.ui.geometry.Offset) p9).unbox-impl(), ((Number) p10).floatValue(), ((Number) p11).floatValue());
        return kotlin.Unit.INSTANCE;
    }
}
