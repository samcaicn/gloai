package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$renameGroup$1$2$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic int a;
    final synthetic String b;

    MaterialLibraryViewModel$renameGroup$1$2$2(int p1, String p2)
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

    public final java.util.List invoke(java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "list");
        int v0_1 = this.a;
        String v3 = this.b;
        java.util.ArrayList v7_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p9, 10));
        java.util.Iterator v9_1 = p9.iterator();
        while (v9_1.hasNext()) {
            com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel v1_2 = ((com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel) v9_1.next());
            if (v1_2.g() == v0_1) {
                v1_2 = com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel.e(v1_2, 0, v3, 0, 5, 0);
            }
            v7_1.add(v1_2);
        }
        return v7_1;
    }
}
