package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$1 a;

    static MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$1()
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$1.a = new com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$1();
        return;
    }

    MaterialGroupManageSheetKt$MaterialGroupManageSheet$5$3$1()
    {
        super(2);
        return;
    }

    public final Object a(int p1, com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "group");
        return Integer.valueOf(p2.g());
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((Number) p1).intValue(), ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) p2));
    }
}
