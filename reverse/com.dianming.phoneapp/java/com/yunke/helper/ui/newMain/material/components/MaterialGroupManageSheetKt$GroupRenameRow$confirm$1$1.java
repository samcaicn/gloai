package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupManageSheetKt$GroupRenameRow$confirm$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.ui.focus.FocusManager a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic androidx.compose.runtime.MutableState c;

    MaterialGroupManageSheetKt$GroupRenameRow$confirm$1$1(androidx.compose.ui.focus.FocusManager p1, kotlin.jvm.functions.Function1 p2, androidx.compose.runtime.MutableState p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        if (!kotlin.text.StringsKt.isBlank(com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$GroupRenameRow$lambda$13(this.c))) {
            androidx.compose.ui.focus.FocusManager.clearFocus$default(this.a, 0, 1, 0);
            this.b.invoke(kotlin.text.StringsKt.trim(com.yunke.helper.ui.newMain.material.components.MaterialGroupManageSheetKt.access$GroupRenameRow$lambda$13(this.c)).toString());
        }
        return;
    }
}
