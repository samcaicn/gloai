package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$PanelListFlow$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlinx.coroutines.flow.Flow a;
    final synthetic String b;
    final synthetic boolean c;
    final synthetic boolean d;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel e;
    final synthetic Integer f;
    final synthetic kotlin.jvm.functions.Function0 g;
    final synthetic int h;

    MaterialPanelContentKt$PanelListFlow$2(kotlinx.coroutines.flow.Flow p1, String p2, boolean p3, boolean p4, com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p5, Integer p6, kotlin.jvm.functions.Function0 p7, int p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p10, int p11)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$PanelListFlow(this.a, this.b, this.c, this.d, this.e, this.f, this.g, p10, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.h | 1)));
        return;
    }
}
