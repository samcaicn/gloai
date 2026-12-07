package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$createGroup$1$2$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic int a;
    final synthetic String b;

    MaterialLibraryViewModel$createGroup$1$2$2(int p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((java.util.List) p1));
    }

    public final java.util.List invoke(java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "it");
        return kotlin.collections.CollectionsKt.plus(p8, new com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel(this.a, this.b, 0, 4, 0));
    }
}
