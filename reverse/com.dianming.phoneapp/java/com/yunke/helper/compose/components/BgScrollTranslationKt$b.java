package com.yunke.helper.compose.components;
final class BgScrollTranslationKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.runtime.State a;

    BgScrollTranslationKt$b(androidx.compose.runtime.State p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.GraphicsLayerScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.GraphicsLayerScope p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$this$graphicsLayer");
        p4.setTranslationY((- kotlin.ranges.RangesKt.coerceIn(((float) com.yunke.helper.compose.components.BgScrollTranslationKt.access$bgScrollWithList$lambda$3(this.a)), 0, androidx.compose.ui.geometry.Size.getHeight-impl(p4.getSize-NH-jbRc()))));
        return;
    }
}
