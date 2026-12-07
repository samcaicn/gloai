package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$3$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic boolean a;
    final synthetic androidx.compose.runtime.MutableState b;

    MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$3$1$1(boolean p1, androidx.compose.runtime.MutableState p2)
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

    public final void invoke(androidx.compose.ui.graphics.GraphicsLayerScope p2)
    {
        int v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$this$graphicsLayer");
        if (!this.a) {
            v0_2 = 0;
        } else {
            v0_2 = com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$MaterialGroupManageSheet$lambda$4(this.b);
        }
        p2.setTranslationY(v0_2);
        return;
    }
}
