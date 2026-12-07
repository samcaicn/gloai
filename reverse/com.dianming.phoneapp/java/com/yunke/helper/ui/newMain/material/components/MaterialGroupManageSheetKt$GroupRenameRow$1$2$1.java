package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupManageSheetKt$GroupRenameRow$1$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.runtime.MutableState a;

    MaterialGroupManageSheetKt$GroupRenameRow$1$2$1(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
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
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        if (p3.length() <= 10) {
            com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$GroupRenameRow$lambda$14(this.a, p3);
        }
        return;
    }
}
