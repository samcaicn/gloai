package com.yunke.helper.compose.components;
final class FunctionStartIndexKt$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.ui.unit.Density a;
    final synthetic androidx.compose.runtime.MutableState b;

    FunctionStartIndexKt$c(androidx.compose.ui.unit.Density p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.layout.LayoutCoordinates) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.layout.LayoutCoordinates p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "coordinates");
        com.yunke.helper.compose.components.FunctionStartIndexKt.access$FunctionStartIndex$lambda$21$lambda$20$lambda$19$lambda$18$lambda$14(this.b, ((androidx.compose.ui.unit.Dp) kotlin.ranges.RangesKt.coerceAtLeast(androidx.compose.ui.unit.Dp.box-impl(androidx.compose.ui.unit.Dp.constructor-impl((this.a.toDp-u2uoSUM(androidx.compose.ui.unit.IntSize.getWidth-impl(p5.getSize-YbymL2g())) + androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))))), androidx.compose.ui.unit.Dp.box-impl(com.yunke.helper.compose.theme.AppDimensions.a.Se()))).unbox-impl());
        return;
    }
}
