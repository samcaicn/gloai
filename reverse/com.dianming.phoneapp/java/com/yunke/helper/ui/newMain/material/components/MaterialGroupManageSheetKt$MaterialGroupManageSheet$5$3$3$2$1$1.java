package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$3$2$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function2 a;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel b;

    MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$3$2$1$1(kotlin.jvm.functions.Function2 p1, com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.a.invoke(Integer.valueOf(this.b.g()), p3);
        return;
    }
}
