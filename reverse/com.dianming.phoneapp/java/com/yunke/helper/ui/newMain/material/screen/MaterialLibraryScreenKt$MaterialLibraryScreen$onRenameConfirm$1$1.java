package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryScreen$onRenameConfirm$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel a;

    MaterialLibraryScreenKt$MaterialLibraryScreen$onRenameConfirm$1$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(int p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.a.J(p2, p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((Number) p1).intValue(), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }
}
