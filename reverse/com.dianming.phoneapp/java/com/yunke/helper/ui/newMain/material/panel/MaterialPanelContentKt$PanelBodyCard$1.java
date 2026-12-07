package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$PanelBodyCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic float a;
    final synthetic float b;
    final synthetic androidx.compose.ui.graphics.Brush c;
    final synthetic kotlin.jvm.functions.Function3 d;
    final synthetic int e;

    MaterialPanelContentKt$PanelBodyCard$1(float p1, float p2, androidx.compose.ui.graphics.Brush p3, kotlin.jvm.functions.Function3 p4, int p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p7, int p8)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$PanelBodyCard-if577FI(this.a, this.b, this.c, this.d, p7, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.e | 1)));
        return;
    }
}
