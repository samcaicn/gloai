package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupManageSheetKt$GroupRowCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function3 a;
    final synthetic int b;

    MaterialGroupManageSheetKt$GroupRowCard$1(kotlin.jvm.functions.Function3 p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$GroupRowCard(this.a, p2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.b | 1)));
        return;
    }
}
