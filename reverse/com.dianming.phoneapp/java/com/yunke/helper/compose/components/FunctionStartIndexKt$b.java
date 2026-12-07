package com.yunke.helper.compose.components;
final class FunctionStartIndexKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.runtime.MutableState a;

    FunctionStartIndexKt$b(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.layout.LayoutCoordinates) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.layout.LayoutCoordinates p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "coordinates");
        com.yunke.helper.compose.components.FunctionStartIndexKt.access$FunctionStartIndex$lambda$3(this.a, androidx.compose.ui.layout.LayoutCoordinatesKt.boundsInParent(p2).getTop());
        return;
    }
}
