package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$ZoomableImage$3$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.runtime.MutableState a;
    final synthetic androidx.compose.runtime.MutableState b;

    MediaViewerKt$ZoomableImage$3$1$1(androidx.compose.runtime.MutableState p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.GraphicsLayerScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.GraphicsLayerScope p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$this$graphicsLayer");
        p3.setScaleX(com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$ZoomableImage$lambda$1(this.a));
        p3.setScaleY(com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$ZoomableImage$lambda$1(this.a));
        p3.setTranslationX(androidx.compose.ui.geometry.Offset.getX-impl(com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$ZoomableImage$lambda$4(this.b)));
        p3.setTranslationY(androidx.compose.ui.geometry.Offset.getY-impl(com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$ZoomableImage$lambda$4(this.b)));
        return;
    }
}
