package com.yunke.helper.ui.newMain.material.components;
final class MaterialChgTagChipKt$MaterialChgTagChip$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialChgTag a;
    final synthetic long b;
    final synthetic int c;
    final synthetic int d;

    MaterialChgTagChipKt$MaterialChgTagChip$1(com.yunke.helper.ui.newMain.material.model.MaterialChgTag p1, long p2, int p4, int p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p4;
        this.d = p5;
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
        com.yunke.helper.ui.newMain.material.components.MaterialChgTagChipKt.MaterialChgTagChip-KmRG4DE(this.a, this.b, p7, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.c | 1)), this.d);
        return;
    }
}
