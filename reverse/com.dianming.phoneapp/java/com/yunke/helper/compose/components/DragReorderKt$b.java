package com.yunke.helper.compose.components;
final class DragReorderKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.compose.components.DragReorderState a;
    final synthetic int b;

    DragReorderKt$b(com.yunke.helper.compose.components.DragReorderState p1, int p2)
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
        int v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$this$graphicsLayer");
        if (this.a.a() != this.b) {
            v0_1 = 0;
        } else {
            v0_1 = this.a.b();
        }
        p3.setTranslationY(v0_1);
        return;
    }
}
